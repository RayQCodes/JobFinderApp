package JobTrack.Jobtracker.Controller;

import JobTrack.Jobtracker.DTO.JobDTO;
import JobTrack.Jobtracker.Entity.JobEntity;
import JobTrack.Jobtracker.Service.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class JobController {
//DI Service
   final JobService jobservice;

    @GetMapping("/All")
    public List<JobEntity> ViewALljobs(){
        return jobservice.findAllJobs();
    }

    @GetMapping("/FindJob/role/{role}")
    public List<JobEntity> findJobByRole(@PathVariable String role){
        return jobservice.findJobByRole(role);
    }


    @GetMapping("/FindJob/id/{id}")
    public JobEntity findJobById(@PathVariable long id){
        return jobservice.findJobByID(id);
    }

    @GetMapping("/FindJob/skills/{skills}")
    public List<JobEntity> findJobBySKills(@PathVariable String skills){
        return jobservice.findJobBySkills(skills);
    }

    @PostMapping("/postjob")
    public JobEntity postJob(@RequestBody JobDTO newDTO) {
        return jobservice.addNewJob(newDTO);
    }

    @PutMapping("/updateJob/id/{id}")
    public JobEntity updateJob(@RequestBody JobDTO pendingJob, @PathVariable long id){
        return jobservice.updateJob(pendingJob, id);
    }

}
