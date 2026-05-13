package JobTrack.Jobtracker.Repository;

import JobTrack.Jobtracker.Entity.JobEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobAppRepository extends JpaRepository<JobEntity,Long> {

    public List<JobEntity> findJobBySkills(String skills);
    public List<JobEntity> findJobByRole(String role);
}