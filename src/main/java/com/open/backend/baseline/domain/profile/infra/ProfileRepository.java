package com.open.backend.baseline.domain.profile.infra;

import com.open.backend.baseline.domain.profile.domain.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProfileRepository extends JpaRepository<Profile, Long> {

    Optional<Profile> findByMember_Id(Long memberId);

}
