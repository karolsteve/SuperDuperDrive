package com.udacity.jwdnd.course1.cloudstorage.model;

import lombok.Builder;
import lombok.Data;

import java.beans.Transient;

/**
 * @author Steve Tchatchouang
 */
@Data
@Builder(toBuilder = true)
public class Credential {
    private Integer credentialId;
    private String url;
    private String username;
    private String password;
    private String credentialKey;
    private Integer userId;
}
