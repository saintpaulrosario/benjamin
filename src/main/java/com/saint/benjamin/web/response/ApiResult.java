package com.saint.benjamin.web.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ApiResult<T> {

    public String message;

    @Builder.Default
    private boolean success = true;

    private T payload;
}
