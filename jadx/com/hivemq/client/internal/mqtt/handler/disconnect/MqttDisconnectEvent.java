package com.hivemq.client.internal.mqtt.handler.disconnect;

import com.hivemq.client.internal.mqtt.message.disconnect.MqttDisconnect;
import com.hivemq.client.internal.rx.CompletableFlow;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.lifecycle.MqttDisconnectSource;
import com.hivemq.client.mqtt.mqtt5.exceptions.Mqtt5DisconnectException;
import com.hivemq.client.mqtt.mqtt5.message.disconnect.Mqtt5Disconnect;

/* JADX INFO: loaded from: classes5.dex */
public class MqttDisconnectEvent {

    @NotNull
    private final Throwable cause;

    @NotNull
    private final MqttDisconnectSource source;

    static class ByUser extends MqttDisconnectEvent {

        @NotNull
        private final CompletableFlow flow;

        ByUser(@NotNull MqttDisconnect mqttDisconnect, @NotNull CompletableFlow completableFlow) {
            super(new Mqtt5DisconnectException(mqttDisconnect, "Client sent DISCONNECT"), MqttDisconnectSource.USER);
            this.flow = completableFlow;
        }

        @NotNull
        public CompletableFlow getFlow() {
            return this.flow;
        }
    }

    MqttDisconnectEvent(@NotNull Throwable th, @NotNull MqttDisconnectSource mqttDisconnectSource) {
        this.cause = th;
        this.source = mqttDisconnectSource;
    }

    @NotNull
    public Throwable getCause() {
        return this.cause;
    }

    @Nullable
    MqttDisconnect getDisconnect() {
        Throwable th = this.cause;
        if (!(th instanceof Mqtt5DisconnectException)) {
            return null;
        }
        Mqtt5Disconnect mqttMessage = ((Mqtt5DisconnectException) th).getMqttMessage();
        if (mqttMessage instanceof MqttDisconnect) {
            return (MqttDisconnect) mqttMessage;
        }
        return null;
    }

    @NotNull
    public MqttDisconnectSource getSource() {
        return this.source;
    }
}