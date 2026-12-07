package com.hivemq.client.internal.mqtt.handler.publish.incoming;

import com.hivemq.client.internal.checkpoint.Confirmable;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
class MqttIncomingPublishConfirmable implements Confirmable, Runnable {

    @NotNull
    private final AtomicBoolean confirmed = new AtomicBoolean(false);

    @NotNull
    private final MqttIncomingPublishFlow flow;

    @NotNull
    private final MqttStatefulPublishWithFlows publishWithFlows;

    static class Qos0 implements Confirmable {

        @NotNull
        private final AtomicBoolean confirmed = new AtomicBoolean(false);

        Qos0() {
        }

        @Override // com.hivemq.client.internal.checkpoint.Confirmable
        public boolean confirm() {
            return this.confirmed.compareAndSet(false, true);
        }

        @Override // com.hivemq.client.internal.checkpoint.Confirmable
        public long getId() {
            return 0L;
        }
    }

    MqttIncomingPublishConfirmable(@NotNull MqttIncomingPublishFlow mqttIncomingPublishFlow, @NotNull MqttStatefulPublishWithFlows mqttStatefulPublishWithFlows) {
        this.flow = mqttIncomingPublishFlow;
        this.publishWithFlows = mqttStatefulPublishWithFlows;
    }

    @Override // com.hivemq.client.internal.checkpoint.Confirmable
    public boolean confirm() {
        if (!this.confirmed.compareAndSet(false, true)) {
            return false;
        }
        this.flow.getEventLoop().execute(this);
        return true;
    }

    @Override // com.hivemq.client.internal.checkpoint.Confirmable
    public long getId() {
        return this.publishWithFlows.f91329id;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.publishWithFlows.acknowledge(this.flow);
    }
}