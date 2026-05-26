package io.github.sashirestela.openai;

import io.github.sashirestela.cleverclient.CleverClient;
import io.github.sashirestela.cleverclient.util.JsonUtil;
import io.github.sashirestela.cleverclient.websocket.Action;
import io.github.sashirestela.cleverclient.websocket.JavaHttpWebSocketAdapter;
import io.github.sashirestela.openai.base.RealtimeConfig;
import io.github.sashirestela.openai.domain.realtime.BaseEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class OpenAIRealtime {

    private static final Logger logger = LoggerFactory.getLogger(OpenAIRealtime.class);

    private final CleverClient.WebSocket webSocket;

    private Map<Class<?>, Consumer<Object>> eventHandlers = new HashMap<>();

    public OpenAIRealtime(RealtimeConfig realtimeConfig) {
        webSocket = CleverClient.WebSocket.builder().baseUrl(realtimeConfig.getEndpointUrl()).queryParams(realtimeConfig.getQueryParams()).headers(realtimeConfig.getHeaders()).webSockewAdapter(Optional.ofNullable(realtimeConfig.getWebSocketAdapter()).// Lazy evaluation to not fail on devices without support for HttpClient
        orElseGet(() -> new JavaHttpWebSocketAdapter())).build();
        webSocket.onMessage(message -> {
            logger.debug("Response Event : {}", message);
            try {
                var event = JsonUtil.jsonToObject(message, BaseEvent.class);
                Consumer<Object> handler = eventHandlers.get(event.getClass());
                if (handler != null) {
                    handler.accept(event);
                }
            } catch (Exception e) {
                logger.error("Cannot handle the Response Event: " + message, e);
            }
        });
    }

    public <T> void onEvent(Class<T> eventClass, Consumer<T> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void onOpen(Action openHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void onClose(BiConsumer<Integer, String> closeHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void onError(Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<Void> connect() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void disconnect() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<Void> send(BaseEvent clientEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
