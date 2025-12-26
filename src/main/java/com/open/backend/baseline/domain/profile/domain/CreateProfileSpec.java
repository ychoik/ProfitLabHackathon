package com.open.backend.baseline.domain.profile.domain;

import com.open.backend.baseline.domain.member.domain.Member;
import org.springframework.util.Assert;

public record CreateProfileSpec(Member member, String title, String publicEmail) {

    public CreateProfileSpec {
        Assert.notNull(member, "member cannot be null");
        Assert.hasText(title, "title cannot be null");
    }

}
