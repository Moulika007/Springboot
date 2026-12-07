package com.nova.scheduler.service;
import com.nova.scheduler.model.Job;
import com.nova.scheduler.repository.JobRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
@Service
public class WorkerService {
 private static final Logger log=LoggerFactory.getLogger(WorkerService.class);
 private final JobRepository repository;
 @Value("${scheduler.worker-id}") private String workerId;
 public WorkerService(JobRepository repository){this.repository=repository;}
 @Scheduled(fixedDelayString="${scheduler.poll-delay-ms:1500}")
 public void poll(){try{repository.claim(workerId).ifPresent(this::execute);}catch(Exception e){log.error("Worker poll failed",e);}}
 private void execute(Job job){repository.logStart(job.id(),workerId);boolean ok=false;String result;
  try { if(!"DEMO".equals(job.taskType())) throw new IllegalArgumentException("Unsupported task type: "+job.taskType());
   Thread.sleep(800); result="Completed demo task: "+job.payload(); ok=true; log.info("Job {} completed by {}",job.id(),workerId);
  } catch(Exception ex){result="Execution failed: "+ex.getMessage();log.error("Job {} failed",job.id(),ex);}
  repository.finish(job,result,ok);repository.logFinish(job.id(),workerId,result,ok);
 }
}
