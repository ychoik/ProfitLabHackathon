package com.open.backend.baseline.domain.introduction.domain;

import com.open.backend.baseline.domain.member.domain.Member;
import org.springframework.util.Assert;

public record CreateIntroductionSpec(
        Member member
//        ,
//        String title,
//        String content,
//        IntroductionVisibility visibility,
//        IntroductionStatus status,
//        List<String> tags
) {
    public CreateIntroductionSpec {
        Assert.notNull(member, "member cannot be null");
//        Assert.hasText(title, "title cannot be null or empty");
//        Assert.notNull(visibility, "visibility cannot be null");
//        Assert.notNull(status, "status cannot be null");
    }
}
