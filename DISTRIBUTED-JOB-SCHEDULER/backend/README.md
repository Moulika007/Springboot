# Distributed Job Scheduler — Backend

Spring Boot 3.4.5 / Java 21 / Maven / PostgreSQL. The worker uses PostgreSQL `FOR UPDATE SKIP LOCKED` to atomically claim due jobs. Run two backend instances against the same PostgreSQL database to demonstrate competing distributed workers without both claiming the same job.

## Prerequisites
- JDK 21
- Docker Desktop (for PostgreSQL)
- IntelliJ IDEA Community Edition
- Internet for Maven dependency downloads

## Start database
From the `backend` folder:
```powershell
docker compose up -d
```
Wait until PostgreSQL is healthy.

## Run backend in IntelliJ Community
1. Open `backend/scheduler-service` (the folder containing `pom.xml`) in IntelliJ.
2. If prompted, choose **Load Maven Project**. If not, right-click `pom.xml` → **Add as Maven Project**.
3. Set Project SDK to JDK 21 (File → Project Structure → Project SDK).
4. Wait for dependencies to download.
5. Run `SchedulerApplication.java`.

Backend: http://localhost:8080
Health: http://localhost:8080/api/health
Jobs API: http://localhost:8080/api/jobs

## Run a second worker instance (distributed demo)
Keep the first instance running. Start another run configuration with environment variables:
- `SERVER_PORT=8081`
- `WORKER_ID=worker-node-2`

Both instances share PostgreSQL and compete safely for jobs. The UI currently talks to the first instance at port 8080; the second node is an additional worker.

## Supported job behavior
- Create a DEMO job with a scheduled start time.
- Set repeat interval seconds (0 = one-time).
- Pause, resume, run now, and delete jobs.
- Worker claims due jobs using PostgreSQL row locking with `SKIP LOCKED`.
- Job state, attempts, worker ID and last result are persisted in PostgreSQL.

This is an educational runnable foundation. It deliberately supports a safe `DEMO` task only; it does not execute arbitrary shell commands or user-provided code. It does not yet include authentication, retry/backoff policies, cron expressions, a separate execution-history screen, or production-grade lease recovery.
