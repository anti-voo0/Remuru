package com.hivemq.client.internal.mqtt.handler.publish.outgoing;

import com.hivemq.client.internal.mqtt.message.publish.MqttPublish;
import com.hivemq.client.internal.mqtt.message.publish.pubrec.MqttPubRec;
import com.hivemq.client.internal.mqtt.message.publish.pubrel.MqttPubRel;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import java.util.function.BooleanSupplier;

/* JADX INFO: loaded from: classes5.dex */
abstract class MqttPubRelWithFlow extends MqttPubOrRelWithFlow {

    @NotNull
    private final MqttPubRel pubRel;

    static class MqttQos2CompleteWithFlow extends MqttPubRelWithFlow {

        @NotNull
        private final MqttPubRec pubRec;

        @NotNull
        private final MqttPublish publish;

        MqttQos2CompleteWithFlow(@NotNull MqttPublish mqttPublish, @NotNull MqttPubRec mqttPubRec, @NotNull MqttPubRel mqttPubRel, @NotNull MqttAckFlow mqttAckFlow) {
            super(mqttPubRel, mqttAckFlow);
            this.publish = mqttPublish;
            this.pubRec = mqttPubRec;
        }

        @NotNull
        MqttPubRec getPubRec() {
            return this.pubRec;
        }

        @NotNull
        MqttPublish getPublish() {
            return this.publish;
        }
    }

    static class MqttQos2IntermediateWithFlow extends MqttPubRelWithFlow implements BooleanSupplier {
        private int state;

        MqttQos2IntermediateWithFlow(@NotNull MqttPubRel mqttPubRel, @NotNull MqttAckFlow mqttAckFlow) {
            super(mqttPubRel, mqttAckFlow);
        }

        @Override // java.util.function.BooleanSupplier
        public boolean getAsBoolean() {
            int i10 = this.state + 1;
            this.state = i10;
            return i10 == 2;
        }
    }

    MqttPubRelWithFlow(@NotNull MqttPubRel mqttPubRel, @NotNull MqttAckFlow mqttAckFlow) {
        super(mqttAckFlow);
        this.pubRel = mqttPubRel;
    }

    @NotNull
    MqttPubRel getPubRel() {
        return this.pubRel;
    }
}