package io.github.sashirestela.openai;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.sashirestela.cleverclient.client.HttpClientAdapter;
import io.github.sashirestela.cleverclient.retry.RetryConfig;
import io.github.sashirestela.openai.OpenAI.ChatCompletions;
import io.github.sashirestela.openai.OpenAI.Models;
import io.github.sashirestela.openai.base.ClientConfig;
import io.github.sashirestela.openai.base.OpenAIConfigurator;
import io.github.sashirestela.openai.base.OpenAIProvider;
import io.github.sashirestela.openai.service.ChatCompletionServices;
import io.github.sashirestela.openai.service.ModelServices;
import io.github.sashirestela.openai.support.Constant;
import lombok.Builder;
import lombok.NonNull;
import lombok.experimental.SuperBuilder;
import java.util.Map;
import java.util.Optional;

public class SimpleOpenAIDeepseek extends OpenAIProvider implements ChatCompletionServices, ModelServices {

    /**
     * Constructor used to generate a builder.
     *
     * @param apiKey        Identifier to be used for authentication. Mandatory.
     * @param baseUrl       Host's url. Optional.
     * @param clientAdapter Component to make http services. If none is passed the JavaHttpClientAdapter
     *                      will be used. Optional.
     * @param retryConfig   Configuration for request retrying. If not provided, default values will be
     *                      used. Optional.
     * @param objectMapper  Provides Json conversions either to and from objects. Optional.
     */
    @Builder
    public SimpleOpenAIDeepseek(@NonNull String apiKey, String baseUrl, HttpClientAdapter clientAdapter, RetryConfig retryConfig, ObjectMapper objectMapper) {
        super(DeepseekConfigurator.builder().apiKey(apiKey).baseUrl(baseUrl).clientAdapter(clientAdapter).retryConfig(retryConfig).objectMapper(objectMapper).build());
    }

    @Override
    public ChatCompletions chatCompletions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Models models() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuperBuilder
    static class DeepseekConfigurator extends OpenAIConfigurator {

        @Override
        public ClientConfig buildConfig() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
