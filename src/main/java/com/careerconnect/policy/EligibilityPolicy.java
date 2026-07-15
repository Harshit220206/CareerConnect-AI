package com.careerconnect.policy;

import com.careerconnect.entity.EligibilityResult;
import com.careerconnect.entity.PlacementDrive;
import com.careerconnect.entity.Student;

public interface EligibilityPolicy {

    EligibilityResult checkEligibility(Student student, PlacementDrive drive);

}