package com.open.backend.baseline.domain.profile.domain;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProfileDomainService {

    public void addProfileSection(Profile profile, List<CreateProfileSectionSpec> sectionSpecs) {
        for (CreateProfileSectionSpec sectionSpec : sectionSpecs) {
            profile.addSection(new ProfileSection(sectionSpec));
        }
    }

    public void addProfileItem(ProfileSection section, List<CreateProfileItemSpec> itemSpecs) {
        for (CreateProfileItemSpec itemSpec : itemSpecs) {
            section.addItem(new ProfileItem(itemSpec));
        }
    }

}
