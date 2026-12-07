package com.hivemq.client.internal.mqtt.advanced;

import androidx.compose.animation.y2;
import com.hivemq.client.internal.mqtt.advanced.MqttClientAdvancedConfigBuilder;
import com.hivemq.client.internal.mqtt.advanced.interceptor.MqttClientInterceptors;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.mqtt5.advanced.Mqtt5ClientAdvancedConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class MqttClientAdvancedConfig implements Mqtt5ClientAdvancedConfig {

    @NotNull
    public static final MqttClientAdvancedConfig DEFAULT = new MqttClientAdvancedConfig(false, false, null);
    private final boolean allowServerReAuth;

    @Nullable
    private final MqttClientInterceptors interceptors;
    private final boolean validatePayloadFormat;

    MqttClientAdvancedConfig(boolean z10, boolean z11, @Nullable MqttClientInterceptors mqttClientInterceptors) {
        this.allowServerReAuth = z10;
        this.validatePayloadFormat = z11;
        this.interceptors = mqttClientInterceptors;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MqttClientAdvancedConfig)) {
            return false;
        }
        MqttClientAdvancedConfig mqttClientAdvancedConfig = (MqttClientAdvancedConfig) obj;
        return this.allowServerReAuth == mqttClientAdvancedConfig.allowServerReAuth && this.validatePayloadFormat == mqttClientAdvancedConfig.validatePayloadFormat && Objects.equals(this.interceptors, mqttClientAdvancedConfig.interceptors);
    }

    public int hashCode() {
        return Objects.hashCode(this.interceptors) + y2.a(this.validatePayloadFormat, Boolean.hashCode(this.allowServerReAuth) * 31, 31);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.advanced.Mqtt5ClientAdvancedConfig
    public boolean isAllowServerReAuth() {
        return this.allowServerReAuth;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.advanced.Mqtt5ClientAdvancedConfig
    public boolean isValidatePayloadFormat() {
        return this.validatePayloadFormat;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.advanced.Mqtt5ClientAdvancedConfig
    public MqttClientAdvancedConfigBuilder.Default extend() {
        return new MqttClientAdvancedConfigBuilder.Default(this);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.advanced.Mqtt5ClientAdvancedConfig
    @Nullable
    public MqttClientInterceptors getInterceptors() {
        return this.interceptors;
    }
}