package service;

import dao.ResumeDAO;
import Model.Resume;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ResumeService {

    private static final Logger logger = LogManager.getLogger(ResumeService.class);
    private final ResumeDAO dao = new ResumeDAO();

    // ================= CREATE OR UPDATE FULL PROFILE =================
    public int saveOrUpdateResume(Resume resume) {

        if (resume == null || resume.getSeekerId() <= 0) {
            logger.error("Invalid resume data received");
            System.out.println("❌ Invalid resume data!");
            return -1;
        }

        if (dao.resumeExists(resume.getSeekerId())) {
            logger.info("Updating existing resume | seekerId={}", resume.getSeekerId());
            dao.updateResume(resume);
            return dao.getResumeId(resume.getSeekerId());
        } else {
            logger.info("Creating new resume | seekerId={}", resume.getSeekerId());
            return dao.insertResume(resume);
        }
    }

    // ================= VIEW PROFILE =================
    public Resume getProfile(int seekerId) {
        logger.info("Fetching resume profile | seekerId={}", seekerId);
        return dao.getResume(seekerId);
    }

    // ================= UPDATE SKILLS ONLY =================
    public void updateSkills(int seekerId, String newSkills) {
        Resume r = dao.getResume(seekerId);
        if (r == null) {
            System.out.println("❌ Resume not found!");
            return;
        }

        Resume updated = new Resume(
                seekerId,
                r.getObjective(),
                r.getEducation(),
                r.getExperience(),
                newSkills,
                r.getProjects()
        );

        dao.updateResume(updated);
        logger.info("Skills updated | seekerId={}", seekerId);
    }

    // ================= UPDATE EDUCATION ONLY =================
    public void updateEducation(int seekerId, String education) {
        Resume r = dao.getResume(seekerId);
        if (r == null) {
            System.out.println("❌ Resume not found!");
            return;
        }

        Resume updated = new Resume(
                seekerId,
                r.getObjective(),
                education,
                r.getExperience(),
                r.getSkills(),
                r.getProjects()
        );

        dao.updateResume(updated);
        logger.info("Education updated | seekerId={}", seekerId);
    }
}
