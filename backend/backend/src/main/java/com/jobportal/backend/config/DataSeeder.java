package com.jobportal.backend.config;

import com.jobportal.backend.entity.Job;
import com.jobportal.backend.repository.JobRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final JobRepository jobRepository;

    public DataSeeder(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Override
    public void run(String... args) {
        if (jobRepository.count() > 0) {
            return;
        }

        jobRepository.save(createJob(
                "Frontend Developer",
                "PixelForge Labs",
                "Bengaluru",
                "Full-time",
                "Rs 6 LPA - Rs 10 LPA",
                "React, JavaScript, CSS, HTML",
                "UI Design, Web Apps, Product Engineering",
                "Build responsive job discovery screens and reusable frontend components.",
                "Develop React interfaces, integrate REST APIs, improve accessibility, and collaborate with backend developers.",
                "Strong React basics, JavaScript knowledge, CSS layout skills, and comfort with API integration."
        ));

        jobRepository.save(createJob(
                "Java Spring Boot Developer",
                "CoreStack Systems",
                "Hyderabad",
                "Full-time",
                "Rs 7 LPA - Rs 12 LPA",
                "Java, Spring Boot, REST API, PostgreSQL",
                "Backend Development, Microservices, Databases",
                "Create backend APIs for job posting, application submission, and status tracking.",
                "Design REST controllers, connect PostgreSQL through JPA, and maintain clean API contracts.",
                "Java fundamentals, Spring Boot, JPA repositories, SQL, and API testing knowledge."
        ));

        jobRepository.save(createJob(
                "Data Analyst Intern",
                "InsightNest Analytics",
                "Remote",
                "Internship",
                "Rs 20,000 / month",
                "SQL, Excel, Python, Dashboarding",
                "Analytics, Reports, Business Intelligence",
                "Analyze job market trends and prepare dashboards for recruiter decision making.",
                "Clean datasets, write SQL queries, build reports, and present actionable insights.",
                "Basic SQL, spreadsheet skills, Python basics, and interest in data storytelling."
        ));
    }

    private Job createJob(String title,
                          String company,
                          String location,
                          String jobType,
                          String salaryRange,
                          String skills,
                          String interests,
                          String description,
                          String responsibilities,
                          String requirements) {

        Job job = new Job();
        job.setTitle(title);
        job.setCompany(company);
        job.setLocation(location);
        job.setJobType(jobType);
        job.setSalaryRange(salaryRange);
        job.setSkills(skills);
        job.setInterests(interests);
        job.setDescription(description);
        job.setResponsibilities(responsibilities);
        job.setRequirements(requirements);
        job.setPostedDate(java.time.LocalDate.now().toString());

        return job;
    }
}
