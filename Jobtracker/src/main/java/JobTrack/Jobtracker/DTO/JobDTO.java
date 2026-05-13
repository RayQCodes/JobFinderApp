package JobTrack.Jobtracker.DTO;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Data
public class JobDTO {
    private String role;
    private long timePosted;
    private String status;
    private String skills;
}
