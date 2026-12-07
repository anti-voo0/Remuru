package com.hivemq.client.internal.mqtt.handler.subscribe;

import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.handler.util.FlowWithEventLoop;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import io.reactivex.n0;

/* JADX INFO: loaded from: classes5.dex */
class MqttSubOrUnsubAckFlow<T> extends FlowWithEventLoop implements MqttSubscriptionFlow<T>, io.reactivex.disposables.c {

    @NotNull
    private final n0<? super T> observer;

    MqttSubOrUnsubAckFlow(@NotNull n0<? super T> n0Var, @NotNull MqttClientConfig mqttClientConfig) {
        super(mqttClientConfig);
        this.observer = n0Var;
    }

    @Override // com.hivemq.client.internal.mqtt.handler.subscribe.MqttSubscriptionFlow
    public void onError(@NotNull Throwable th) {
        if (setDone()) {
            this.observer.onError(th);
        }
    }

    @Override // com.hivemq.client.internal.mqtt.handler.subscribe.MqttSubscriptionFlow
    public void onSuccess(@NotNull T t10) {
        if (setDone()) {
            this.observer.onSuccess(t10);
        }
    }
}