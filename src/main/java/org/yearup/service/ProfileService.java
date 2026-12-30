package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.Profile;
import org.yearup.repository.ProfileRepository;

@Service
public class ProfileService
{
    // Repository used to access profile data
    private final ProfileRepository profileRepository;

    // Constructor injection
    public ProfileService(ProfileRepository profileRepository)
    {
        this.profileRepository = profileRepository;
    }

    // Create a new user profile
    public Profile create(Profile profile)
    {
        // Check if the profile is null
        if (profile == null)
        {
            throw new IllegalArgumentException(
                    "Profile cannot be null"
            );
        }

        // Save the profile to the database
        return profileRepository.save(profile);
    }
}
