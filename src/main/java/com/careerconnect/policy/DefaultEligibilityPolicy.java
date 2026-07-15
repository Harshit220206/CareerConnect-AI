package com.careerconnect.policy;

import com.careerconnect.entity.EligibilityResult;
import com.careerconnect.entity.PlacementDrive;
import com.careerconnect.entity.Student;

import java.util.ArrayList;
import java.util.List;

public class DefaultEligibilityPolicy implements EligibilityPolicy {

    @Override
    public EligibilityResult checkEligibility(Student student, PlacementDrive drive) {

        List<String> reasons = new ArrayList<>();

        if (student.getCgpa() < drive.getMinimumCgpa()) {
            reasons.add("CGPA is below required minimum.");
        }

        if (student.getActiveBacklogs() > drive.getMaximumBacklogs()) {
            reasons.add("Too many active backlogs.");
        }

        for (String skill : drive.getRequiredSkills()) {
            if (!student.getSkills().contains(skill)) {
                reasons.add("Missing skill: " + skill);
            }
        }

        boolean eligible = reasons.isEmpty();

        return new EligibilityResult(eligible, reasons);
    }
}