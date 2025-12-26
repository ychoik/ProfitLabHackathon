package com.open.backend.baseline.domain.introduction.infra;

import com.open.backend.baseline.domain.introduction.domain.Introduction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IntroductionCustomRepository {

    Page<Introduction> searchIntroductions(Long memberId, Pageable pageable);

}
