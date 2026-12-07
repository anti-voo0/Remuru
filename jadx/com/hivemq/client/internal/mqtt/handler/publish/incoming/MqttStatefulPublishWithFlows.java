package com.hivemq.client.internal.mqtt.handler.publish.incoming;

import com.hivemq.client.internal.annotations.NotThreadSafe;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublish;
import com.hivemq.client.internal.mqtt.message.publish.MqttStatefulPublish;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.collections.HandleList;
import com.hivemq.client.mqtt.datatypes.MqttQos;

/* JADX INFO: loaded from: classes5.dex */
@NotThreadSafe
class MqttStatefulPublishWithFlows extends HandleList<MqttIncomingPublishFlow> {
    long connectionIndex;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    long f91329id;
    private int missingAcknowledgements;

    @NotNull
    final MqttStatefulPublish publish;
    boolean subscriptionFound;

    MqttStatefulPublishWithFlows(@NotNull MqttStatefulPublish mqttStatefulPublish) {
        this.publish = mqttStatefulPublish;
    }

    void acknowledge(@NotNull MqttIncomingPublishFlow mqttIncomingPublishFlow) {
        int i10 = this.missingAcknowledgements - 1;
        this.missingAcknowledgements = i10;
        mqttIncomingPublishFlow.acknowledge(i10 == 0);
    }

    boolean areAcknowledged() {
        return this.missingAcknowledgements == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.hivemq.client.internal.util.collections.HandleList
    @NotNull
    public HandleList.Handle<MqttIncomingPublishFlow> add(@NotNull MqttIncomingPublishFlow mqttIncomingPublishFlow) {
        if (((MqttPublish) this.publish.stateless()).getQos() != MqttQos.AT_MOST_ONCE && mqttIncomingPublishFlow.manualAcknowledgement) {
            this.missingAcknowledgements++;
            mqttIncomingPublishFlow.increaseMissingAcknowledgements();
        }
        return super.add(mqttIncomingPublishFlow);
    }
}