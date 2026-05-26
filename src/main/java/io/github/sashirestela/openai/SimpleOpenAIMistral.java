package io.github.sashirestela.openai;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.sashirestela.cleverclient.client.HttpClientAdapter;
import io.github.sashirestela.cleverclient.http.HttpRequestData;
import io.github.sashirestela.cleverclient.retry.RetryConfig;
import io.github.sashirestela.cleverclient.support.ContentType;
import io.github.sashirestela.openai.OpenAI.ChatCompletions;
import io.github.sashirestela.openai.OpenAI.Embeddings;
import io.github.sashirestela.openai.OpenAI.Models;
import io.github.sashirestela.openai.base.ClientConfig;
import io.github.sashirestela.openai.base.OpenAIConfigurator;
import io.github.sashirestela.openai.base.OpenAIProvider;
import io.github.sashirestela.openai.service.ChatCompletionServices;
import io.github.sashirestela.openai.service.EmbeddingServices;
import io.github.sashirestela.openai.service.ModelServices;
import io.github.sashirestela.openai.support.Constant;
import lombok.Builder;
import lombok.NonNull;
import lombok.experimental.SuperBuilder;
import java.net.http.HttpClient;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.UnaryOperator;

/**
 * The Mistral OpenAI provider which implements a subset of the standard services.
 */
public class SimpleOpenAIMistral extends OpenAIProvider implements ChatCompletionServices, EmbeddingServices, ModelServices {

    /**
     * Constructor used to generate a builder.
     *
     * @param apiKey        Identifier to be used for authentication. Mandatory.
     * @param baseUrl       Host's url. Optional.
     * @param httpClient    A {@link java.net.http.HttpClient HttpClient} object. One is created by
     *                      default if not provided. Optional.
     * @param clientAdapter Component to make http services. If none is passed the JavaHttpClientAdapter
     *                      will be used. Optional.
     * @param retryConfig   Configuration for request retrying. If not provided, default values will be
     *                      used. Optional.
     * @param objectMapper  Provides Json conversions either to and from objects. Optional.
     */
    @Builder
    public SimpleOpenAIMistral(@NonNull String apiKey, String baseUrl, HttpClient httpClient, HttpClientAdapter clientAdapter, RetryConfig retryConfig, ObjectMapper objectMapper) {
        super(MistralConfigurator.builder().apiKey(apiKey).baseUrl(baseUrl).httpClient(httpClient).clientAdapter(clientAdapter).retryConfig(retryConfig).objectMapper(objectMapper).build());
    }

    @Override
    public ChatCompletions chatCompletions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Embeddings embeddings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Models models() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuperBuilder
    static class MistralConfigurator extends OpenAIConfigurator {

        @Override
        public ClientConfig buildConfig() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private UnaryOperator<HttpRequestData> makeRequestInterceptor() {
            return request -> {
                var contentType = request.getContentType();
                if (contentType != null && contentType.equals(ContentType.APPLICATION_JSON)) {
                    var body = makeNewBody(request);
                    request.setBody(body);
                }
                return request;
            };
        }

        private String makeNewBody(HttpRequestData request) {
            Map<String, String> mapRegexReplace = new HashMap<>();
            // Remove "stream_options"
            mapRegexReplace.put(",\\s*\"stream_options\"\\s*:\\s*\\{[^{}]*\\}", "");
            // Remove "additionalProperties"
            mapRegexReplace.put(",?\\s*\"additionalProperties\"\\s*:\\s*false\\s*", "");
            // Remove "strict"
            mapRegexReplace.put(",?\\s*\"strict\"\\s*:\\s*true\\s*", "");
            // Replace double commas by one comma
            mapRegexReplace.put(",\\s*,", ",");
            // Replace trailing comma by closing brace
            mapRegexReplace.put(",\\s*}", "}");
            // Remove "index: null"
            mapRegexReplace.put("\"index\"\\s*:\\s*null\\s*,\\s*", "");
            // Remove "refusal: null"
            mapRegexReplace.put(",\\s*\"refusal\"\\s*:\\s*null", "");
            // Remove "audio: null"
            mapRegexReplace.put(",\\s*\"audio\"\\s*:\\s*null", "");
            var body = (String) request.getBody();
            for (var entry : mapRegexReplace.entrySet()) {
                body = body.replaceAll(entry.getKey(), entry.getValue());
            }
            return body;
        }
    }
}
