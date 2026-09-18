package com.saint.benjamin.authentication.user.entity;

import jakarta.persistence.EntityListeners;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;

@EntityListeners(AuditingEntityListener.class)
@Setter
@ToString
@RequiredArgsConstructor
@SuperBuilder
@MappedSuperclass
@Getter
public class Audit {
    //todo save datetime in utc
    @CreatedDate
    private Instant createdDate;

    @LastModifiedDate
    private Instant lastModifiedDate;

    @CreatedBy
    @JoinColumn(name = "created_by")
    private String createdBy;

    @LastModifiedBy
    @JoinColumn(name = "last_modified_by")
    private String lastModifiedBy;

    @Version
    private Integer version;
}
