package com.nova.scheduler.controller;
import com.nova.scheduler.dto.CreateJobRequest;
import com.nova.scheduler.model.Job;
import com.nova.scheduler.repository.JobRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins="http://localhost:5173")
public class JobController {
 private final JobRepository repository;
 public JobController(JobRepository repository){this.repository=repository;}
 @GetMapping public List<Job> all(){return repository.findAll();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Job create(@Valid @RequestBody CreateJobRequest r){return repository.create(r.name(),r.taskType(),r.payload(),r.runAt(),r.intervalSeconds());}
 @PostMapping("/{id}/pause") public void pause(@PathVariable long id){if(repository.pause(id)==0)throw new ResponseStatusException(HttpStatus.CONFLICT,"Only scheduled jobs can be paused");}
 @PostMapping("/{id}/resume") public void resume(@PathVariable long id){if(repository.resume(id)==0)throw new ResponseStatusException(HttpStatus.CONFLICT,"Only paused jobs can be resumed");}
 @PostMapping("/{id}/run-now") public void runNow(@PathVariable long id){if(repository.runNow(id)==0)throw new ResponseStatusException(HttpStatus.CONFLICT,"Job cannot be started now");}
 @DeleteMapping("/{id}") public void delete(@PathVariable long id){if(repository.delete(id)==0)throw new ResponseStatusException(HttpStatus.CONFLICT,"Job not found or currently running");}
}
