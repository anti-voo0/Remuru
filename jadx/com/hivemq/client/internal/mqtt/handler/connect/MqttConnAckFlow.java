package com.hivemq.client.internal.mqtt.handler.connect;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.mqtt5.message.connect.connack.Mqtt5ConnAck;
import io.reactivex.n0;

/* JADX INFO: loaded from: classes5.dex */
public class MqttConnAckFlow {
    private final int attempts;

    @NotNull
    private final io.reactivex.disposables.c disposable;
    private boolean done;

    @Nullable
    private final n0<? super Mqtt5ConnAck> observer;

    private static class MqttConnAckDisposable implements io.reactivex.disposables.c {
        private volatile boolean disposed;

        private MqttConnAckDisposable() {
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.disposed = true;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.disposed;
        }
    }

    MqttConnAckFlow(@NotNull n0<? super Mqtt5ConnAck> n0Var) {
        this.observer = n0Var;
        this.disposable = new MqttConnAckDisposable();
        this.attempts = 0;
    }

    int getAttempts() {
        return this.attempts;
    }

    @NotNull
    io.reactivex.disposables.c getDisposable() {
        return this.disposable;
    }

    void onError(@NotNull Throwable th) {
        n0<? super Mqtt5ConnAck> n0Var = this.observer;
        if (n0Var != null) {
            n0Var.onError(th);
        }
    }

    void onSuccess(@NotNull Mqtt5ConnAck mqtt5ConnAck) {
        n0<? super Mqtt5ConnAck> n0Var = this.observer;
        if (n0Var != null) {
            n0Var.onSuccess(mqtt5ConnAck);
        }
    }

    boolean setDone() {
        if (this.done) {
            return false;
        }
        this.done = true;
        return true;
    }

    MqttConnAckFlow(@Nullable MqttConnAckFlow mqttConnAckFlow) {
        if (mqttConnAckFlow == null) {
            this.observer = null;
            this.disposable = new MqttConnAckDisposable();
            this.attempts = 0;
        } else {
            this.observer = mqttConnAckFlow.observer;
            this.disposable = mqttConnAckFlow.disposable;
            this.attempts = mqttConnAckFlow.attempts + 1;
        }
    }
}