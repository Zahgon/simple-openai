package io.github.sashirestela.openai.domain.realtime;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

public abstract class ClientEvent {

    private ClientEvent() {
    }

    @Getter
    @ToString(callSuper = true)
    @NoArgsConstructor
    @JsonInclude(Include.NON_EMPTY)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class SessionUpdate extends BaseEvent {

        private RealtimeSession session;

        private SessionUpdate(String eventId, RealtimeSession session) {
            this.type = Realtime.SESSION_UPDATE;
            this.eventId = eventId;
            this.session = session;
        }

        public static SessionUpdate of(RealtimeSession session) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static SessionUpdate of(String eventId, RealtimeSession session) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Getter
    @ToString(callSuper = true)
    @NoArgsConstructor
    @JsonInclude(Include.NON_EMPTY)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class InputAudioBufferAppend extends BaseEvent {

        private String audio;

        private InputAudioBufferAppend(String eventId, String audio) {
            this.type = Realtime.INPUT_AUDIO_BUFFER_APPEND;
            this.eventId = eventId;
            this.audio = audio;
        }

        public static InputAudioBufferAppend of(String audio) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static InputAudioBufferAppend of(String eventId, String audio) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Getter
    @ToString(callSuper = true)
    @NoArgsConstructor
    @JsonInclude(Include.NON_EMPTY)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class InputAudioBufferCommit extends BaseEvent {

        private InputAudioBufferCommit(String eventId) {
            this.type = Realtime.INPUT_AUDIO_BUFFER_COMMIT;
            this.eventId = eventId;
        }

        public static InputAudioBufferCommit of() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static InputAudioBufferCommit of(String eventId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Getter
    @ToString(callSuper = true)
    @NoArgsConstructor
    @JsonInclude(Include.NON_EMPTY)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class InputAudioBufferClear extends BaseEvent {

        private InputAudioBufferClear(String eventId) {
            this.type = Realtime.INPUT_AUDIO_BUFFER_CLEAR;
            this.eventId = eventId;
        }

        public static InputAudioBufferClear of() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static InputAudioBufferClear of(String eventId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Getter
    @ToString(callSuper = true)
    @NoArgsConstructor
    @JsonInclude(Include.NON_EMPTY)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class ConversationItemCreate extends BaseEvent {

        private String previousItemId;

        private Item item;

        private ConversationItemCreate(String eventId, String previousItemId, Item item) {
            this.type = Realtime.CONVERSATION_ITEM_CREATE;
            this.eventId = eventId;
            this.previousItemId = previousItemId;
            this.item = item;
        }

        public static ConversationItemCreate of(Item item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ConversationItemCreate of(String previousItemId, Item item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ConversationItemCreate of(String eventId, String previousItemId, Item item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Getter
    @ToString(callSuper = true)
    @NoArgsConstructor
    @JsonInclude(Include.NON_EMPTY)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class ConversationItemRetrieve extends BaseEvent {

        private String itemId;

        private ConversationItemRetrieve(String eventId, String itemId) {
            this.type = Realtime.CONVERSATION_ITEM_RETRIEVE;
            this.eventId = eventId;
            this.itemId = itemId;
        }

        public static ConversationItemRetrieve of(String itemId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ConversationItemRetrieve of(String eventId, String itemId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Getter
    @ToString(callSuper = true)
    @NoArgsConstructor
    @JsonInclude(Include.NON_EMPTY)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class ConversationItemTruncate extends BaseEvent {

        private String itemId;

        private Integer contentIndex;

        private Integer audioEndMs;

        private ConversationItemTruncate(String eventId, String itemId, Integer contentIndex, Integer audioEndMs) {
            this.type = Realtime.CONVERSATION_ITEM_TRUNCATE;
            this.eventId = eventId;
            this.itemId = itemId;
            this.contentIndex = contentIndex;
            this.audioEndMs = audioEndMs;
        }

        public static ConversationItemTruncate of(String itemId, Integer contentIndex, Integer audioEndMs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ConversationItemTruncate of(String eventId, String itemId, Integer contentIndex, Integer audioEndMs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Getter
    @ToString(callSuper = true)
    @NoArgsConstructor
    @JsonInclude(Include.NON_EMPTY)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class ConversationItemDelete extends BaseEvent {

        private String itemId;

        private ConversationItemDelete(String eventId, String itemId) {
            this.type = Realtime.CONVERSATION_ITEM_DELETE;
            this.eventId = eventId;
            this.itemId = itemId;
        }

        public static ConversationItemDelete of(String itemId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ConversationItemDelete of(String eventId, String itemId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Getter
    @ToString(callSuper = true)
    @NoArgsConstructor
    @JsonInclude(Include.NON_EMPTY)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class ResponseCreate extends BaseEvent {

        private RealtimeResponse response;

        private ResponseCreate(String eventId, RealtimeResponse response) {
            this.type = Realtime.RESPONSE_CREATE;
            this.eventId = eventId;
            this.response = response;
        }

        public static ResponseCreate of(RealtimeResponse response) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ResponseCreate of(String eventId, RealtimeResponse response) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Getter
    @ToString(callSuper = true)
    @NoArgsConstructor
    @JsonInclude(Include.NON_EMPTY)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class ResponseCancel extends BaseEvent {

        private String responseId;

        private ResponseCancel(String eventId, String responseId) {
            this.type = Realtime.RESPONSE_CANCEL;
            this.eventId = eventId;
            this.responseId = responseId;
        }

        public static ResponseCancel of(String responseId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ResponseCancel of(String eventId, String responseId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Getter
    @ToString(callSuper = true)
    @NoArgsConstructor
    @JsonInclude(Include.NON_EMPTY)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class TranscriptionSessionUpdate extends BaseEvent {

        private RealtimeTranscriptionSession session;

        private TranscriptionSessionUpdate(String eventId, RealtimeTranscriptionSession session) {
            this.type = Realtime.TRANSCRIPTION_SESSION_UPDATE;
            this.eventId = eventId;
            this.session = session;
        }

        public static TranscriptionSessionUpdate of(RealtimeTranscriptionSession session) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static TranscriptionSessionUpdate of(String eventId, RealtimeTranscriptionSession session) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
