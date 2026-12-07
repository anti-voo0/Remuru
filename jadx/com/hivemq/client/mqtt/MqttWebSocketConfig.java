package com.hivemq.client.mqtt;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.mqtt.MqttWebSocketConfigImplBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttWebSocketConfig {
    public static final int DEFAULT_HANDSHAKE_TIMEOUT_MS = 10000;

    @NotNull
    public static final String DEFAULT_QUERY_STRING = "";

    @NotNull
    public static final String DEFAULT_MQTT_SUBPROTOCOL = "mqtt";

    @NotNull
    public static final String DEFAULT_SERVER_PATH = "";

    @NotNull
    public static final Map<String, String> DEFAULT_HTTP_HEADERS = new LinkedHashMap();

    @NotNull
    static MqttWebSocketConfigBuilder builder() {
        return new MqttWebSocketConfigImplBuilder.Default();
    }

    @NotNull
    MqttWebSocketConfigBuilder extend();

    int getHandshakeTimeoutMs();

    @NotNull
    Map<String, String> getHttpHeaders();

    @NotNull
    String getQueryString();

    @NotNull
    String getServerPath();

    @NotNull
    String getSubprotocol();
}