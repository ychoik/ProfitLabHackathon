package com.open.backend.baseline.domain.member.domain;

import com.open.backend.baseline.domain.shared.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.util.Assert;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "member")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class Member extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", length = 128, nullable = false, unique = true)
    private String name;

    @OneToMany(mappedBy = "member", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MemberCredential> credentials = new ArrayList<>();

    public Member(@NonNull String name) {
        Assert.notNull(name, "Member name must not be null");

        this.name = name;
    }

    public void modifyName(String name) {
        this.name = name;
    }

    public void addCredential(MemberCredential credential) {
        credentials.add(credential);
    }

}
