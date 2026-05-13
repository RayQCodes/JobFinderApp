package JobTrack.Jobtracker.Service;

import JobTrack.Jobtracker.DTO.JobDTO;
import JobTrack.Jobtracker.Entity.JobEntity;
import JobTrack.Jobtracker.Repository.JobAppRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobService {

    //DI Repo
    final JobAppRepository newRepo;


    //Adding a Job (posting a job)
    public JobEntity addNewJob(JobDTO jobdto) {

        if((jobdto.getSkills() == null) || (jobdto.getSkills().isBlank())){
            return null;
        }
        if((jobdto.getRole() == null) || (jobdto.getRole().isBlank())){
            return null;
        }

        JobEntity newJob = new JobEntity();
        newJob.setRole(jobdto.getRole());
        newJob.setTimePosted(jobdto.getTimePosted());
        newJob.setStatus(jobdto.getStatus());
        newJob.setSkills(jobdto.getSkills());
       return newRepo.save(newJob);
    }

    //find all jobs
    public List<JobEntity> findAllJobs(){
        return newRepo.findAll();
    }

    //find job by id
    public JobEntity findJobByID(long id){
       return newRepo.findById(id).orElseThrow(null);
    }

    //find job by role
    public List<JobEntity> findJobByRole(String role){
        return newRepo.findJobByRole(role);
    }

    //find jobs by skills:
    public List<JobEntity> findJobBySkills(String skills){
        return newRepo.findJobBySkills(skills);
    }

    //update status of job
    public JobEntity updateJob(JobDTO currjob, long id){
        JobEntity pastjob = newRepo.findById(id).orElseThrow();
        pastjob.setRole(currjob.getRole());
        pastjob.setTimePosted(currjob.getTimePosted());
        pastjob.setStatus(currjob.getStatus());
        pastjob.setSkills(currjob.getSkills());
        return pastjob;
    }


}
