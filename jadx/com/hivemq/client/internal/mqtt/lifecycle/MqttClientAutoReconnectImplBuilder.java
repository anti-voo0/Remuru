package com.hivemq.client.internal.mqtt.lifecycle;

import com.hivemq.client.internal.mqtt.lifecycle.MqttClientAutoReconnectImplBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.mqtt.lifecycle.MqttClientAutoReconnect;
import com.hivemq.client.mqtt.lifecycle.MqttClientAutoReconnectBuilder;
import com.hivemq.client.mqtt.lifecycle.MqttClientAutoReconnectBuilderBase;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MqttClientAutoReconnectImplBuilder<B extends MqttClientAutoReconnectImplBuilder<B>> {
    private long initialDelayNanos;
    private long maxDelayNanos;

    public static class Default extends MqttClientAutoReconnectImplBuilder<Default> implements MqttClientAutoReconnectBuilder {
        public Default() {
        }

        @Override // com.hivemq.client.mqtt.lifecycle.MqttClientAutoReconnectBuilder
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientAutoReconnect build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.lifecycle.MqttClientAutoReconnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientAutoReconnectBuilderBase initialDelay(long j10, @Nullable TimeUnit timeUnit) {
            return (MqttClientAutoReconnectBuilderBase) super.initialDelay(j10, timeUnit);
        }

        @Override // com.hivemq.client.mqtt.lifecycle.MqttClientAutoReconnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientAutoReconnectBuilderBase maxDelay(long j10, @Nullable TimeUnit timeUnit) {
            return (MqttClientAutoReconnectBuilderBase) super.maxDelay(j10, timeUnit);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.lifecycle.MqttClientAutoReconnectImplBuilder
        @NotNull
        public Default self() {
            return this;
        }

        Default(@Nullable MqttClientAutoReconnectImpl mqttClientAutoReconnectImpl) {
            super(mqttClientAutoReconnectImpl);
        }
    }

    public static class Nested<P> extends MqttClientAutoReconnectImplBuilder<Nested<P>> implements MqttClientAutoReconnectBuilder.Nested<P> {

        @NotNull
        private final Function<? super MqttClientAutoReconnectImpl, P> parentConsumer;

        public Nested(@Nullable MqttClientAutoReconnectImpl mqttClientAutoReconnectImpl, @NotNull Function<? super MqttClientAutoReconnectImpl, P> function) {
            super(mqttClientAutoReconnectImpl);
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.lifecycle.MqttClientAutoReconnectBuilder.Nested
        @NotNull
        public P applyAutomaticReconnect() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.mqtt.lifecycle.MqttClientAutoReconnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientAutoReconnectBuilderBase initialDelay(long j10, @Nullable TimeUnit timeUnit) {
            return (MqttClientAutoReconnectBuilderBase) super.initialDelay(j10, timeUnit);
        }

        @Override // com.hivemq.client.mqtt.lifecycle.MqttClientAutoReconnectBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientAutoReconnectBuilderBase maxDelay(long j10, @Nullable TimeUnit timeUnit) {
            return (MqttClientAutoReconnectBuilderBase) super.maxDelay(j10, timeUnit);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.lifecycle.MqttClientAutoReconnectImplBuilder
        @NotNull
        public Nested<P> self() {
            return this;
        }
    }

    MqttClientAutoReconnectImplBuilder() {
        this.initialDelayNanos = MqttClientAutoReconnectImpl.DEFAULT_START_DELAY_NANOS;
        this.maxDelayNanos = MqttClientAutoReconnectImpl.DEFAULT_MAX_DELAY_NANOS;
    }

    @NotNull
    public MqttClientAutoReconnectImpl build() {
        return new MqttClientAutoReconnectImpl(this.initialDelayNanos, this.maxDelayNanos);
    }

    @NotNull
    public B initialDelay(long j10, @Nullable TimeUnit timeUnit) {
        if (j10 <= 0) {
            throw new IllegalArgumentException("Initial delay must be positive.");
        }
        Checks.notNull(timeUnit, "Time unit");
        this.initialDelayNanos = timeUnit.toNanos(j10);
        return (B) self();
    }

    @NotNull
    public B maxDelay(long j10, @Nullable TimeUnit timeUnit) {
        if (j10 < 0) {
            throw new IllegalArgumentException("Maximum delay must be positive or zero.");
        }
        Checks.notNull(timeUnit, "Time unit");
        this.maxDelayNanos = timeUnit.toNanos(j10);
        return (B) self();
    }

    @NotNull
    abstract B self();

    MqttClientAutoReconnectImplBuilder(@Nullable MqttClientAutoReconnectImpl mqttClientAutoReconnectImpl) {
        this.initialDelayNanos = MqttClientAutoReconnectImpl.DEFAULT_START_DELAY_NANOS;
        this.maxDelayNanos = MqttClientAutoReconnectImpl.DEFAULT_MAX_DELAY_NANOS;
        if (mqttClientAutoReconnectImpl != null) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            this.initialDelayNanos = mqttClientAutoReconnectImpl.getInitialDelay(timeUnit);
            this.maxDelayNanos = mqttClientAutoReconnectImpl.getMaxDelay(timeUnit);
        }
    }
}