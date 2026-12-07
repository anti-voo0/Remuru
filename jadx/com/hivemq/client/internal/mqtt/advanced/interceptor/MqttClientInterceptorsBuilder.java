package com.hivemq.client.internal.mqtt.advanced.interceptor;

import com.hivemq.client.internal.mqtt.advanced.interceptor.MqttClientInterceptorsBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.mqtt5.advanced.interceptor.Mqtt5ClientInterceptors;
import com.hivemq.client.mqtt.mqtt5.advanced.interceptor.Mqtt5ClientInterceptorsBuilder;
import com.hivemq.client.mqtt.mqtt5.advanced.interceptor.Mqtt5ClientInterceptorsBuilderBase;
import com.hivemq.client.mqtt.mqtt5.advanced.interceptor.qos1.Mqtt5IncomingQos1Interceptor;
import com.hivemq.client.mqtt.mqtt5.advanced.interceptor.qos1.Mqtt5OutgoingQos1Interceptor;
import com.hivemq.client.mqtt.mqtt5.advanced.interceptor.qos2.Mqtt5IncomingQos2Interceptor;
import com.hivemq.client.mqtt.mqtt5.advanced.interceptor.qos2.Mqtt5OutgoingQos2Interceptor;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MqttClientInterceptorsBuilder<B extends MqttClientInterceptorsBuilder<B>> {

    @Nullable
    private Mqtt5IncomingQos1Interceptor incomingQos1Interceptor;

    @Nullable
    private Mqtt5IncomingQos2Interceptor incomingQos2Interceptor;

    @Nullable
    private Mqtt5OutgoingQos1Interceptor outgoingQos1Interceptor;

    @Nullable
    private Mqtt5OutgoingQos2Interceptor outgoingQos2Interceptor;

    public static class Default extends MqttClientInterceptorsBuilder<Default> implements Mqtt5ClientInterceptorsBuilder {
        public Default() {
        }

        @Override // com.hivemq.client.mqtt.mqtt5.advanced.interceptor.Mqtt5ClientInterceptorsBuilder
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ClientInterceptors build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.advanced.interceptor.Mqtt5ClientInterceptorsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ClientInterceptorsBuilderBase incomingQos1Interceptor(@Nullable Mqtt5IncomingQos1Interceptor mqtt5IncomingQos1Interceptor) {
            return (Mqtt5ClientInterceptorsBuilderBase) super.incomingQos1Interceptor(mqtt5IncomingQos1Interceptor);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.advanced.interceptor.Mqtt5ClientInterceptorsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ClientInterceptorsBuilderBase incomingQos2Interceptor(@Nullable Mqtt5IncomingQos2Interceptor mqtt5IncomingQos2Interceptor) {
            return (Mqtt5ClientInterceptorsBuilderBase) super.incomingQos2Interceptor(mqtt5IncomingQos2Interceptor);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.advanced.interceptor.Mqtt5ClientInterceptorsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ClientInterceptorsBuilderBase outgoingQos1Interceptor(@Nullable Mqtt5OutgoingQos1Interceptor mqtt5OutgoingQos1Interceptor) {
            return (Mqtt5ClientInterceptorsBuilderBase) super.outgoingQos1Interceptor(mqtt5OutgoingQos1Interceptor);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.advanced.interceptor.Mqtt5ClientInterceptorsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ClientInterceptorsBuilderBase outgoingQos2Interceptor(@Nullable Mqtt5OutgoingQos2Interceptor mqtt5OutgoingQos2Interceptor) {
            return (Mqtt5ClientInterceptorsBuilderBase) super.outgoingQos2Interceptor(mqtt5OutgoingQos2Interceptor);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.advanced.interceptor.MqttClientInterceptorsBuilder
        @NotNull
        public Default self() {
            return this;
        }

        Default(@Nullable MqttClientInterceptors mqttClientInterceptors) {
            super(mqttClientInterceptors);
        }
    }

    public static class Nested<P> extends MqttClientInterceptorsBuilder<Nested<P>> implements Mqtt5ClientInterceptorsBuilder.Nested<P> {

        @NotNull
        private final Function<? super MqttClientInterceptors, P> parentConsumer;

        public Nested(@Nullable MqttClientInterceptors mqttClientInterceptors, @NotNull Function<? super MqttClientInterceptors, P> function) {
            super(mqttClientInterceptors);
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.advanced.interceptor.Mqtt5ClientInterceptorsBuilder.Nested
        @NotNull
        public P applyInterceptors() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.mqtt.mqtt5.advanced.interceptor.Mqtt5ClientInterceptorsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ClientInterceptorsBuilderBase incomingQos1Interceptor(@Nullable Mqtt5IncomingQos1Interceptor mqtt5IncomingQos1Interceptor) {
            return (Mqtt5ClientInterceptorsBuilderBase) super.incomingQos1Interceptor(mqtt5IncomingQos1Interceptor);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.advanced.interceptor.Mqtt5ClientInterceptorsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ClientInterceptorsBuilderBase incomingQos2Interceptor(@Nullable Mqtt5IncomingQos2Interceptor mqtt5IncomingQos2Interceptor) {
            return (Mqtt5ClientInterceptorsBuilderBase) super.incomingQos2Interceptor(mqtt5IncomingQos2Interceptor);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.advanced.interceptor.Mqtt5ClientInterceptorsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ClientInterceptorsBuilderBase outgoingQos1Interceptor(@Nullable Mqtt5OutgoingQos1Interceptor mqtt5OutgoingQos1Interceptor) {
            return (Mqtt5ClientInterceptorsBuilderBase) super.outgoingQos1Interceptor(mqtt5OutgoingQos1Interceptor);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.advanced.interceptor.Mqtt5ClientInterceptorsBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5ClientInterceptorsBuilderBase outgoingQos2Interceptor(@Nullable Mqtt5OutgoingQos2Interceptor mqtt5OutgoingQos2Interceptor) {
            return (Mqtt5ClientInterceptorsBuilderBase) super.outgoingQos2Interceptor(mqtt5OutgoingQos2Interceptor);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.advanced.interceptor.MqttClientInterceptorsBuilder
        @NotNull
        public Nested<P> self() {
            return this;
        }
    }

    MqttClientInterceptorsBuilder() {
    }

    @NotNull
    public MqttClientInterceptors build() {
        return new MqttClientInterceptors(this.incomingQos1Interceptor, this.outgoingQos1Interceptor, this.incomingQos2Interceptor, this.outgoingQos2Interceptor);
    }

    @NotNull
    public B incomingQos1Interceptor(@Nullable Mqtt5IncomingQos1Interceptor mqtt5IncomingQos1Interceptor) {
        this.incomingQos1Interceptor = mqtt5IncomingQos1Interceptor;
        return (B) self();
    }

    @NotNull
    public B incomingQos2Interceptor(@Nullable Mqtt5IncomingQos2Interceptor mqtt5IncomingQos2Interceptor) {
        this.incomingQos2Interceptor = mqtt5IncomingQos2Interceptor;
        return (B) self();
    }

    @NotNull
    public B outgoingQos1Interceptor(@Nullable Mqtt5OutgoingQos1Interceptor mqtt5OutgoingQos1Interceptor) {
        this.outgoingQos1Interceptor = mqtt5OutgoingQos1Interceptor;
        return (B) self();
    }

    @NotNull
    public B outgoingQos2Interceptor(@Nullable Mqtt5OutgoingQos2Interceptor mqtt5OutgoingQos2Interceptor) {
        this.outgoingQos2Interceptor = mqtt5OutgoingQos2Interceptor;
        return (B) self();
    }

    @NotNull
    abstract B self();

    MqttClientInterceptorsBuilder(@Nullable MqttClientInterceptors mqttClientInterceptors) {
        if (mqttClientInterceptors != null) {
            this.incomingQos1Interceptor = mqttClientInterceptors.getIncomingQos1Interceptor();
            this.outgoingQos1Interceptor = mqttClientInterceptors.getOutgoingQos1Interceptor();
            this.incomingQos2Interceptor = mqttClientInterceptors.getIncomingQos2Interceptor();
            this.outgoingQos2Interceptor = mqttClientInterceptors.getOutgoingQos2Interceptor();
        }
    }
}