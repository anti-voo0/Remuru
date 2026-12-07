package com.hivemq.client.mqtt;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.MqttClientExecutorConfigBuilderBase;
import io.reactivex.j0;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttClientExecutorConfigBuilderBase<B extends MqttClientExecutorConfigBuilderBase<B>> {
    @CheckReturnValue
    @NotNull
    B applicationScheduler(@NotNull j0 j0Var);

    @CheckReturnValue
    @NotNull
    B nettyExecutor(@Nullable Executor executor);

    @CheckReturnValue
    @NotNull
    B nettyThreads(int i10);
}