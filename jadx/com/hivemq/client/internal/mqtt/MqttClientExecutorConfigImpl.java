package com.hivemq.client.internal.mqtt;

import com.hivemq.client.internal.mqtt.MqttClientExecutorConfigImplBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.MqttClientExecutorConfig;
import io.reactivex.j0;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public class MqttClientExecutorConfigImpl implements MqttClientExecutorConfig {

    @NotNull
    public static final MqttClientExecutorConfigImpl DEFAULT = new MqttClientExecutorConfigImpl(null, 0, MqttClientExecutorConfig.DEFAULT_APPLICATION_SCHEDULER);
    public static final int DEFAULT_NETTY_THREADS = 0;

    @NotNull
    private final j0 applicationScheduler;

    @Nullable
    private final Executor nettyExecutor;
    private final int nettyThreads;

    MqttClientExecutorConfigImpl(@Nullable Executor executor, int i10, @NotNull j0 j0Var) {
        this.nettyExecutor = executor;
        this.nettyThreads = i10;
        this.applicationScheduler = j0Var;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MqttClientExecutorConfigImpl)) {
            return false;
        }
        MqttClientExecutorConfigImpl mqttClientExecutorConfigImpl = (MqttClientExecutorConfigImpl) obj;
        return Objects.equals(this.nettyExecutor, mqttClientExecutorConfigImpl.nettyExecutor) && this.nettyThreads == mqttClientExecutorConfigImpl.nettyThreads && this.applicationScheduler.equals(mqttClientExecutorConfigImpl.applicationScheduler);
    }

    @Override // com.hivemq.client.mqtt.MqttClientExecutorConfig
    @NotNull
    public j0 getApplicationScheduler() {
        return this.applicationScheduler;
    }

    @Override // com.hivemq.client.mqtt.MqttClientExecutorConfig
    @NotNull
    public Optional<Executor> getNettyExecutor() {
        return Optional.ofNullable(this.nettyExecutor);
    }

    @Override // com.hivemq.client.mqtt.MqttClientExecutorConfig
    @NotNull
    public OptionalInt getNettyThreads() {
        int i10 = this.nettyThreads;
        return i10 == 0 ? OptionalInt.empty() : OptionalInt.of(i10);
    }

    @Nullable
    public Executor getRawNettyExecutor() {
        return this.nettyExecutor;
    }

    public int getRawNettyThreads() {
        return this.nettyThreads;
    }

    public int hashCode() {
        return this.applicationScheduler.hashCode() + (((Objects.hashCode(this.nettyExecutor) * 31) + this.nettyThreads) * 31);
    }

    @Override // com.hivemq.client.mqtt.MqttClientExecutorConfig
    public MqttClientExecutorConfigImplBuilder.Default extend() {
        return new MqttClientExecutorConfigImplBuilder.Default(this);
    }
}