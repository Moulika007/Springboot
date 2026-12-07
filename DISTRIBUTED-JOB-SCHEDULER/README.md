# Distributed Job Scheduler

A React dashboard and Spring Boot worker backend demonstrating distributed job scheduling with PostgreSQL coordination.

## Start both
1. Start PostgreSQL: in `backend`, run `docker compose up -d`.
2. Open `backend/scheduler-service` in IntelliJ IDEA Community, load Maven, set JDK 21 and run `SchedulerApplication`.
3. In `frontend`, run `npm install` then `npm run dev`.
4. Open http://localhost:5173.

See backend/README.md for running multiple worker instances and troubleshooting.
