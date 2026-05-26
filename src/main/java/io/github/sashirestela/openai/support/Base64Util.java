package io.github.sashirestela.openai.support;

import io.github.sashirestela.openai.exception.SimpleOpenAIException;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;

public class Base64Util {

    private Base64Util() {
    }

    public static String encode(String filePath, MediaType mediaType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("java:S6300")
    public static void decode(String base64String, String filePath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String value(MediaType mediaType) {
        return mediaType.name().toLowerCase();
    }

    public enum MediaType {

        IMAGE, AUDIO
    }
}
