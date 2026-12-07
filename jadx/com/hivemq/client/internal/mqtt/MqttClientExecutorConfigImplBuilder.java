package com.hivemq.client.internal.mqtt;

import com.hivemq.client.internal.mqtt.MqttClientExecutorConfigImplBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.mqtt.MqttClientExecutorConfig;
import com.hivemq.client.mqtt.MqttClientExecutorConfigBuilder;
import com.hivemq.client.mqtt.MqttClientExecutorConfigBuilderBase;
import io.reactivex.j0;
import java.util.concurrent.Executor;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MqttClientExecutorConfigImplBuilder<B extends MqttClientExecutorConfigImplBuilder<B>> {

    @NotNull
    private j0 applicationScheduler;

    @Nullable
    private Executor nettyExecutor;
    private int nettyThreads;

    public static class Default extends MqttClientExecutorConfigImplBuilder<Default> implements MqttClientExecutorConfigBuilder {
        public Default() {
        }

        @Override // com.hivemq.client.mqtt.MqttClientExecutorConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientExecutorConfigBuilderBase applicationScheduler(@Nullable j0 j0Var) {
            return (MqttClientExecutorConfigBuilderBase) super.applicationScheduler(j0Var);
        }

        @Override // com.hivemq.client.mqtt.MqttClientExecutorConfigBuilder
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientExecutorConfig build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.MqttClientExecutorConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientExecutorConfigBuilderBase nettyExecutor(@Nullable Executor executor) {
            return (MqttClientExecutorConfigBuilderBase) super.nettyExecutor(executor);
        }

        @Override // com.hivemq.client.mqtt.MqttClientExecutorConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientExecutorConfigBuilderBase nettyThreads(int i10) {
            return (MqttClientExecutorConfigBuilderBase) super.nettyThreads(i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.MqttClientExecutorConfigImplBuilder
        @NotNull
        public Default self() {
            return this;
        }

        Default(@NotNull MqttClientExecutorConfigImpl mqttClientExecutorConfigImpl) {
            super(mqttClientExecutorConfigImpl);
        }
    }

    public static class Nested<P> extends MqttClientExecutorConfigImplBuilder<Nested<P>> implements MqttClientExecutorConfigBuilder.Nested<P> {

        @NotNull
        private final Function<? super MqttClientExecutorConfigImpl, P> parentConsumer;

        Nested(@NotNull MqttClientExecutorConfigImpl mqttClientExecutorConfigImpl, @NotNull Function<? super MqttClientExecutorConfigImpl, P> function) {
            super(mqttClientExecutorConfigImpl);
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.MqttClientExecutorConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientExecutorConfigBuilderBase applicationScheduler(@Nullable j0 j0Var) {
            return (MqttClientExecutorConfigBuilderBase) super.applicationScheduler(j0Var);
        }

        @Override // com.hivemq.client.mqtt.MqttClientExecutorConfigBuilder.Nested
        @NotNull
        public P applyExecutorConfig() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.mqtt.MqttClientExecutorConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientExecutorConfigBuilderBase nettyExecutor(@Nullable Executor executor) {
            return (MqttClientExecutorConfigBuilderBase) super.nettyExecutor(executor);
        }

        @Override // com.hivemq.client.mqtt.MqttClientExecutorConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientExecutorConfigBuilderBase nettyThreads(int i10) {
            return (MqttClientExecutorConfigBuilderBase) super.nettyThreads(i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.MqttClientExecutorConfigImplBuilder
        @NotNull
        public Nested<P> self() {
            return this;
        }
    }

    MqttClientExecutorConfigImplBuilder() {
        this.nettyThreads = 0;
        this.applicationScheduler = MqttClientExecutorConfig.DEFAULT_APPLICATION_SCHEDULER;
    }

    @NotNull
    public B applicationScheduler(@Nullable j0 j0Var) {
        this.applicationScheduler = (j0) Checks.notNull(j0Var, "Application scheduler");
        return (B) self();
    }

    @NotNull
    public MqttClientExecutorConfigImpl build() {
        return new MqttClientExecutorConfigImpl(this.nettyExecutor, this.nettyThreads, this.applicationScheduler);
    }

    @NotNull
    public B nettyExecutor(@Nullable Executor executor) {
        this.nettyExecutor = executor;
        return (B) self();
    }

    @NotNull
    public B nettyThreads(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Number of Netty threads must be greater than 0. Found: ", i10));
        }
        this.nettyThreads = i10;
        return (B) self();
    }

    @NotNull
    abstract B self();

    MqttClientExecutorConfigImplBuilder(@NotNull MqttClientExecutorConfigImpl mqttClientExecutorConfigImpl) {
        this.nettyThreads = 0;
        this.applicationScheduler = MqttClientExecutorConfig.DEFAULT_APPLICATION_SCHEDULER;
        this.nettyExecutor = mqttClientExecutorConfigImpl.getRawNettyExecutor();
        this.nettyThreads = mqttClientExecutorConfigImpl.getRawNettyThreads();
        this.applicationScheduler = mqttClientExecutorConfigImpl.getApplicationScheduler();
    }
}