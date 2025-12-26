package com.open.backend.baseline.domain.introduction.infra;

import com.open.backend.baseline.domain.introduction.domain.Introduction;
import com.open.backend.baseline.domain.introduction.domain.IntroductionStatus;
import com.open.backend.baseline.domain.introduction.domain.IntroductionVisibility;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface IntroductionRepository extends JpaRepository<Introduction, Long>, IntroductionCustomRepository {

    List<Introduction> findByMember_Id(Long memberId);

    List<Introduction> findByMember_IdAndStatus(Long memberId, IntroductionStatus status);

    List<Introduction> findByMember_IdAndVisibility(Long memberId, IntroductionVisibility visibility);

    Page<Introduction> findByMember_Id(Long memberId, Pageable pageable);

    Optional<Introduction> findByIntroductionIdAndMember_Id(Long introductionId, Long memberId);

    @Query("SELECT i FROM Introduction i WHERE i.status = :status AND i.visibility = :visibility")
    List<Introduction> findByStatusAndVisibility(
            @Param("status") IntroductionStatus status,
            @Param("visibility") IntroductionVisibility visibility
    );

    long countByMember_Id(Long memberId);

}
