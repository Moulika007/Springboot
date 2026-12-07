CREATE TABLE IF NOT EXISTS scheduled_jobs (
 id BIGSERIAL PRIMARY KEY,
 name VARCHAR(120) NOT NULL,
 task_type VARCHAR(30) NOT NULL,
 payload TEXT NOT NULL,
 status VARCHAR(20) NOT NULL,
 run_at TIMESTAMPTZ NOT NULL,
 next_run_at TIMESTAMPTZ,
 interval_seconds INTEGER,
 attempts INTEGER NOT NULL DEFAULT 0,
 worker_id VARCHAR(100),
 last_result TEXT,
 last_run_at TIMESTAMPTZ,
 created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
 updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE INDEX IF NOT EXISTS idx_scheduled_jobs_due ON scheduled_jobs(status, next_run_at);
CREATE TABLE IF NOT EXISTS job_executions (
 id BIGSERIAL PRIMARY KEY,
 job_id BIGINT NOT NULL REFERENCES scheduled_jobs(id) ON DELETE CASCADE,
 worker_id VARCHAR(100) NOT NULL,
 started_at TIMESTAMPTZ NOT NULL,
 finished_at TIMESTAMPTZ,
 outcome VARCHAR(20) NOT NULL,
 result TEXT
);
CREATE INDEX IF NOT EXISTS idx_job_executions_job ON job_executions(job_id, started_at DESC);
