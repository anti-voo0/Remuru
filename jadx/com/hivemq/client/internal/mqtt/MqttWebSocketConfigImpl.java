package com.hivemq.client.internal.mqtt;

import androidx.compose.animation.core.r1;
import androidx.compose.foundation.text.modifiers.k0;
import com.hivemq.client.internal.mqtt.MqttWebSocketConfigImplBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.MqttWebSocketConfig;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class MqttWebSocketConfigImpl implements MqttWebSocketConfig {

    @NotNull
    static final MqttWebSocketConfigImpl DEFAULT = new MqttWebSocketConfigImpl("", "", "mqtt", 10000, MqttWebSocketConfig.DEFAULT_HTTP_HEADERS);
    private final int handshakeTimeoutMs;
    private final Map<String, String> httpHeaders;

    @NotNull
    private final String queryString;

    @NotNull
    private final String serverPath;

    @NotNull
    private final String subprotocol;

    MqttWebSocketConfigImpl(@NotNull String str, @NotNull String str2, @NotNull String str3, int i10, @NotNull Map<String, String> map) {
        this.serverPath = str;
        this.queryString = str2;
        this.subprotocol = str3;
        this.handshakeTimeoutMs = i10;
        this.httpHeaders = map;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MqttWebSocketConfigImpl)) {
            return false;
        }
        MqttWebSocketConfigImpl mqttWebSocketConfigImpl = (MqttWebSocketConfigImpl) obj;
        return this.serverPath.equals(mqttWebSocketConfigImpl.serverPath) && this.queryString.equals(mqttWebSocketConfigImpl.queryString) && this.subprotocol.equals(mqttWebSocketConfigImpl.subprotocol) && this.handshakeTimeoutMs == mqttWebSocketConfigImpl.handshakeTimeoutMs && Objects.equals(this.httpHeaders, mqttWebSocketConfigImpl.httpHeaders);
    }

    @Override // com.hivemq.client.mqtt.MqttWebSocketConfig
    public int getHandshakeTimeoutMs() {
        return this.handshakeTimeoutMs;
    }

    @Override // com.hivemq.client.mqtt.MqttWebSocketConfig
    @NotNull
    public Map<String, String> getHttpHeaders() {
        return this.httpHeaders;
    }

    @Override // com.hivemq.client.mqtt.MqttWebSocketConfig
    @NotNull
    public String getQueryString() {
        return this.queryString;
    }

    @Override // com.hivemq.client.mqtt.MqttWebSocketConfig
    @NotNull
    public String getServerPath() {
        return this.serverPath;
    }

    @Override // com.hivemq.client.mqtt.MqttWebSocketConfig
    @NotNull
    public String getSubprotocol() {
        return this.subprotocol;
    }

    public int hashCode() {
        return this.httpHeaders.hashCode() + r1.a(this.handshakeTimeoutMs, k0.a(this.subprotocol, k0.a(this.queryString, this.serverPath.hashCode() * 31, 31), 31), 31);
    }

    @Override // com.hivemq.client.mqtt.MqttWebSocketConfig
    public MqttWebSocketConfigImplBuilder.Default extend() {
        return new MqttWebSocketConfigImplBuilder.Default(this);
    }
}