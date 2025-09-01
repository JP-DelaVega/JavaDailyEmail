package tutorial;

import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;

public class EmailJob implements Job {
    @Override
    public void execute(JobExecutionContext context) throws JobExecutionException {
        System.out.println("📧 Running Email Job at: " + java.time.LocalDateTime.now());
		EmailUtil.sendEmail("jayplought@gmail.com", "Test with Attachment",
				"This is a scheduled test email!" + java.time.LocalDateTime.now(),
				"C:/Users/acer-pc/Downloads/empty-box.png");
    }
}
