package com.hivemq.client.mqtt;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.mqtt.MqttClientExecutorConfigImplBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import io.reactivex.j0;
import io.reactivex.schedulers.b;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttClientExecutorConfig {

    @NotNull
    public static final j0 DEFAULT_APPLICATION_SCHEDULER = b.a();

    @NotNull
    static MqttClientExecutorConfigBuilder builder() {
        return new MqttClientExecutorConfigImplBuilder.Default();
    }

    @NotNull
    MqttClientExecutorConfigBuilder extend();

    @NotNull
    j0 getApplicationScheduler();

    @NotNull
    Optional<Executor> getNettyExecutor();

    @NotNull
    OptionalInt getNettyThreads();
}