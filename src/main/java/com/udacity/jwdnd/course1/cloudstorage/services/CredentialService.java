package com.udacity.jwdnd.course1.cloudstorage.services;

import com.udacity.jwdnd.course1.cloudstorage.mapper.CredentialMapper;
import com.udacity.jwdnd.course1.cloudstorage.model.Credential;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Steve Tchatchouang
 */
@Service
@RequiredArgsConstructor
public class CredentialService {
    private final UserService userService;
    private final EncryptionService encryptionService;
    private final CredentialMapper credentialMapper;

    public void createOrUpdateCredential(Credential credential, Authentication authentication) {
        var user = userService.getUser(authentication.getName()).get();
        credential.setUserId(user.getUserId());
        credential.setCredentialKey(user.getSalt());
        credential.setPassword(encryptionService.encryptValue(credential.getPassword(), credential.getCredentialKey()));
        if(credential.getCredentialId() == null) {
            credentialMapper.addCredential(credential);
        } else {
            credentialMapper.update(credential);
        }
    }

    public void deleteCredential(Integer credentialId) {
        credentialMapper.delete(credentialId);
    }

    public List<Credential> getUserCredentials(Authentication authentication) {
        return credentialMapper.getUserCredentials(userService.getUserId(authentication.getName()));
    }
}
