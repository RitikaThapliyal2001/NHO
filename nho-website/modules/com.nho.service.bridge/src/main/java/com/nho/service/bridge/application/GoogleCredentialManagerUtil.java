package com.nho.service.bridge.application;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.auth.oauth2.ServiceAccountCredentials;

import java.io.IOException;
import java.io.InputStream;

public class GoogleCredentialManagerUtil {
    public static GoogleCredentials getCredential() throws IOException {
        GoogleCredentials credentials = null;

        try (InputStream is = ShowActiveUserCount.class.getClassLoader().getResourceAsStream("genuine-axe-385204-9b38615f4838.json")) {
            credentials = ServiceAccountCredentials.fromStream(is);
        } catch (IOException e) {
            e.printStackTrace();
            throw new IOException("Error loading service account credentials");
        }
        return credentials;
    }
}
