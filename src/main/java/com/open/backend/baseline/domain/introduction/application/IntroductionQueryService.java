package com.open.backend.baseline.domain.introduction.application;

import com.open.backend.baseline.common.exception.NotFoundException;
import com.open.backend.baseline.domain.introduction.domain.Introduction;
import com.open.backend.baseline.domain.introduction.infra.IntroductionRepository;
import com.open.backend.baseline.domain.shared.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class IntroductionQueryService {

    private final IntroductionRepository introductionRepository;

    public PageResponse<IntroductionListViewDto> getIntroductionList(Long memberId, Pageable pageable) {
        Page<Introduction> page = introductionRepository.searchIntroductions(memberId, pageable);

        List<IntroductionListViewDto> dtos = page.getContent().stream()
                .map(IntroductionListViewDto::from)
                .toList();

        return PageResponse.of(page, dtos);
    }

    public IntroductionDto getIntroduction(Long introductionId) {
        Introduction introduction = introductionRepository.findById(introductionId)
                .orElseThrow(() -> new NotFoundException("Introduction not found with id: " + introductionId));
        return IntroductionDto.from(introduction);
    }

}
