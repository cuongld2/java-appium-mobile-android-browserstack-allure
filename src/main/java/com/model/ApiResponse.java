
package com.model;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public class ApiResponse {
    private final int statusCode;
    private final String responseBody;

    public ApiResponse(int statusCode, String responseBody) {
        this.statusCode = statusCode;
        this.responseBody = responseBody;
    }
}
