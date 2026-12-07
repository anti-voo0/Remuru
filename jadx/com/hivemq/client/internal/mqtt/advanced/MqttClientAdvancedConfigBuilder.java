package com.hivemq.client.internal.mqtt.advanced;

import com.hivemq.client.internal.mqtt.advanced.MqttClientAdvancedConfigBuilder;
import com.hivemq.client.internal.mqtt.advanced.interceptor.MqttClientInterceptors;
import com.hivemq.client.internal.mqtt.advanced.interceptor.MqttClientInterceptorsBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.mqtt.mqtt5.advanced.Mqtt5ClientAdvancedConfig;
import com.hivemq.client.mqtt.mqtt5.advanced.Mqtt5ClientAdvancedConfigBuilder;
import com.hivemq.client.mqtt.mqtt5.advanced.Mqtt5ClientAdvancedConfigBuilderBase;
import com.hivemq.client.mqtt.mqtt5.advanced.interceptor.Mqtt5ClientInterceptors;
import com.hivemq.client.mqtt.mqtt5.advanced.interceptor.Mqtt5ClientInterceptorsBuilder;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MqttClientAdvancedConfigBuilder<B extends MqttClientAdvancedConfigBuilder<B>> {
    private boolean allowServerReAuth;

    @Nullable
    private MqttClientInterceptors interceptors;
    private boolean validatePayloadFormat;

    public static class Default extends MqttClientAdvancedConfigBuilder<Default> implements Mqtt5ClientAdvancedConfigBuilder {
        public Default() {
        }

        @Override // com.hivemq.client.mqtt.mqtt5.advanced.Mqtt5ClientAdvancedConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ClientAdvancedConfigBuilderBase allowServerReAuth(boolean z10) {
            return (Mqtt5ClientAdvancedConfigBuilderBase) super.allowServerReAuth(z10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.advanced.Mqtt5ClientAdvancedConfigBuilder
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ClientAdvancedConfig build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.advanced.Mqtt5ClientAdvancedConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ClientAdvancedConfigBuilderBase interceptors(@Nullable Mqtt5ClientInterceptors mqtt5ClientInterceptors) {
            return (Mqtt5ClientAdvancedConfigBuilderBase) super.interceptors(mqtt5ClientInterceptors);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.advanced.MqttClientAdvancedConfigBuilder
        @NotNull
        public Default self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.advanced.Mqtt5ClientAdvancedConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ClientAdvancedConfigBuilderBase validatePayloadFormat(boolean z10) {
            return (Mqtt5ClientAdvancedConfigBuilderBase) super.validatePayloadFormat(z10);
        }

        Default(@NotNull MqttClientAdvancedConfig mqttClientAdvancedConfig) {
            super(mqttClientAdvancedConfig);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.advanced.Mqtt5ClientAdvancedConfigBuilderBase
        public /* bridge */ /* synthetic */ Mqtt5ClientInterceptorsBuilder.Nested interceptors() {
            return super.interceptors();
        }
    }

    public static class Nested<P> extends MqttClientAdvancedConfigBuilder<Nested<P>> implements Mqtt5ClientAdvancedConfigBuilder.Nested<P> {

        @NotNull
        private final Function<? super MqttClientAdvancedConfig, P> parentConsumer;

        public Nested(@NotNull MqttClientAdvancedConfig mqttClientAdvancedConfig, @NotNull Function<? super MqttClientAdvancedConfig, P> function) {
            super(mqttClientAdvancedConfig);
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.advanced.Mqtt5ClientAdvancedConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ClientAdvancedConfigBuilderBase allowServerReAuth(boolean z10) {
            return (Mqtt5ClientAdvancedConfigBuilderBase) super.allowServerReAuth(z10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.advanced.Mqtt5ClientAdvancedConfigBuilder.Nested
        @NotNull
        public P applyAdvancedConfig() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.mqtt.mqtt5.advanced.Mqtt5ClientAdvancedConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ClientAdvancedConfigBuilderBase interceptors(@Nullable Mqtt5ClientInterceptors mqtt5ClientInterceptors) {
            return (Mqtt5ClientAdvancedConfigBuilderBase) super.interceptors(mqtt5ClientInterceptors);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.advanced.MqttClientAdvancedConfigBuilder
        @NotNull
        public Nested<P> self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.advanced.Mqtt5ClientAdvancedConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ClientAdvancedConfigBuilderBase validatePayloadFormat(boolean z10) {
            return (Mqtt5ClientAdvancedConfigBuilderBase) super.validatePayloadFormat(z10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.advanced.Mqtt5ClientAdvancedConfigBuilderBase
        public /* bridge */ /* synthetic */ Mqtt5ClientInterceptorsBuilder.Nested interceptors() {
            return super.interceptors();
        }
    }

    MqttClientAdvancedConfigBuilder() {
    }

    @NotNull
    public B allowServerReAuth(boolean z10) {
        this.allowServerReAuth = z10;
        return (B) self();
    }

    @NotNull
    public MqttClientAdvancedConfig build() {
        return new MqttClientAdvancedConfig(this.allowServerReAuth, this.validatePayloadFormat, this.interceptors);
    }

    @NotNull
    public B interceptors(@Nullable Mqtt5ClientInterceptors mqtt5ClientInterceptors) {
        this.interceptors = (MqttClientInterceptors) Checks.notImplementedOrNull(mqtt5ClientInterceptors, MqttClientInterceptors.class, "Interceptors");
        return (B) self();
    }

    @NotNull
    abstract B self();

    @NotNull
    public B validatePayloadFormat(boolean z10) {
        this.validatePayloadFormat = z10;
        return (B) self();
    }

    MqttClientAdvancedConfigBuilder(@NotNull MqttClientAdvancedConfig mqttClientAdvancedConfig) {
        this.allowServerReAuth = mqttClientAdvancedConfig.isAllowServerReAuth();
        this.validatePayloadFormat = mqttClientAdvancedConfig.isValidatePayloadFormat();
        this.interceptors = mqttClientAdvancedConfig.getInterceptors();
    }

    public MqttClientInterceptorsBuilder.Nested<B> interceptors() {
        return new MqttClientInterceptorsBuilder.Nested<>(this.interceptors, new Function() { // from class: com.hivemq.client.internal.mqtt.advanced.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91212a.interceptors((MqttClientInterceptors) obj);
            }
        });
    }
}