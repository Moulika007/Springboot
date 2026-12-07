package com.nova.scheduler.repository;
import com.nova.scheduler.model.Job;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
@Repository
public class JobRepository {
 private final JdbcTemplate jdbc;
 public JobRepository(JdbcTemplate jdbc){this.jdbc=jdbc;}
 private final RowMapper<Job> mapper=(rs,n)->new Job(rs.getLong("id"),rs.getString("name"),rs.getString("task_type"),rs.getString("payload"),rs.getString("status"),rs.getTimestamp("run_at").toInstant(),(Integer)rs.getObject("interval_seconds"),rs.getTimestamp("next_run_at")==null?null:rs.getTimestamp("next_run_at").toInstant(),rs.getTimestamp("last_run_at")==null?null:rs.getTimestamp("last_run_at").toInstant(),rs.getString("last_result"),rs.getString("worker_id"),rs.getInt("attempts"),rs.getTimestamp("created_at").toInstant());
 public List<Job> findAll(){return jdbc.query("SELECT * FROM scheduled_jobs ORDER BY created_at DESC",mapper);}
 public Optional<Job> findById(long id){return jdbc.query("SELECT * FROM scheduled_jobs WHERE id=?",mapper,id).stream().findFirst();}
 public Job create(String name,String type,String payload,Instant runAt,Integer interval){long id=jdbc.queryForObject("INSERT INTO scheduled_jobs(name,task_type,payload,status,run_at,next_run_at,interval_seconds) VALUES(?,?,?,'SCHEDULED',?,?,?) RETURNING id",Long.class,name,type,payload,Timestamp.from(runAt),Timestamp.from(runAt),interval!=null&&interval==0?null:interval);return findById(id).orElseThrow();}
 public int pause(long id){return jdbc.update("UPDATE scheduled_jobs SET status='PAUSED',updated_at=NOW() WHERE id=? AND status='SCHEDULED'",id);}
 public int resume(long id){return jdbc.update("UPDATE scheduled_jobs SET status='SCHEDULED',next_run_at=GREATEST(COALESCE(next_run_at,NOW()),NOW()),updated_at=NOW() WHERE id=? AND status='PAUSED'",id);}
 public int runNow(long id){return jdbc.update("UPDATE scheduled_jobs SET status='SCHEDULED',next_run_at=NOW(),updated_at=NOW() WHERE id=? AND status IN ('SCHEDULED','PAUSED','SUCCEEDED','FAILED')",id);}
 public int delete(long id){return jdbc.update("DELETE FROM scheduled_jobs WHERE id=? AND status<>'RUNNING'",id);}
 public Optional<Job> claim(String worker){return jdbc.query("UPDATE scheduled_jobs SET status='RUNNING',worker_id=?,attempts=attempts+1,last_run_at=NOW(),updated_at=NOW() WHERE id=(SELECT id FROM scheduled_jobs WHERE status='SCHEDULED' AND next_run_at<=NOW() ORDER BY next_run_at,id LIMIT 1 FOR UPDATE SKIP LOCKED) RETURNING *",mapper,worker).stream().findFirst();}
 public void finish(Job j,String result,boolean success){if(success&&j.intervalSeconds()!=null){jdbc.update("UPDATE scheduled_jobs SET status='SCHEDULED',last_result=?,next_run_at=NOW()+(? * INTERVAL '1 second'),updated_at=NOW() WHERE id=?",result,j.intervalSeconds(),j.id());}else{jdbc.update("UPDATE scheduled_jobs SET status=?,last_result=?,next_run_at=NULL,updated_at=NOW() WHERE id=?",success?"SUCCEEDED":"FAILED",result,j.id());}}
 public void logStart(long jobId,String worker){jdbc.update("INSERT INTO job_executions(job_id,worker_id,started_at,outcome) VALUES(?,?,NOW(),'RUNNING')",jobId,worker);}
 public void logFinish(long jobId,String worker,String result,boolean ok){jdbc.update("UPDATE job_executions SET finished_at=NOW(),outcome=?,result=? WHERE id=(SELECT id FROM job_executions WHERE job_id=? AND worker_id=? AND outcome='RUNNING' ORDER BY started_at DESC LIMIT 1)",ok?"SUCCEEDED":"FAILED",result,jobId,worker);}
}
