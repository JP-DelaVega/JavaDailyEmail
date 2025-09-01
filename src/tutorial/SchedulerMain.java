package tutorial;

import org.quartz.JobBuilder;
import org.quartz.JobDetail;
import org.quartz.Scheduler;
import org.quartz.SimpleScheduleBuilder;
import org.quartz.Trigger;
import org.quartz.TriggerBuilder;
import org.quartz.impl.StdSchedulerFactory;

public class SchedulerMain {
	public static void main(String[] args) throws Exception {
		// Create scheduler
		Scheduler scheduler = StdSchedulerFactory.getDefaultScheduler();
		scheduler.start();

		// Define the job
		JobDetail job = JobBuilder.newJob(EmailJob.class).withIdentity("emailJob", "group1").build();

		// Run every day at 12:00 noon
		Trigger trigger = TriggerBuilder.newTrigger().withIdentity("dailyTrigger", "group1")
				.withSchedule(SimpleScheduleBuilder.simpleSchedule().withIntervalInSeconds(10).repeatForever()).build();

		// Schedule job
		scheduler.scheduleJob(job, trigger);

		System.out.println("✅ Scheduler started... job will run daily at 12:00 noon.");
	}
}
