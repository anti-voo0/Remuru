package com.hivemq.client.mqtt.mqtt5.message.publish.pubrel;

import com.hivemq.client.internal.mqtt.message.MqttCommonReasonCode;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.mqtt5.message.Mqtt5ReasonCode;

/* JADX INFO: loaded from: classes5.dex */
public enum Mqtt5PubRelReasonCode implements Mqtt5ReasonCode {
    SUCCESS(MqttCommonReasonCode.SUCCESS),
    PACKET_IDENTIFIER_NOT_FOUND(MqttCommonReasonCode.PACKET_IDENTIFIER_NOT_FOUND);

    private final int code;

    Mqtt5PubRelReasonCode(int i10) {
        this.code = i10;
    }

    @Nullable
    public static Mqtt5PubRelReasonCode fromCode(int i10) {
        Mqtt5PubRelReasonCode mqtt5PubRelReasonCode = SUCCESS;
        if (i10 == mqtt5PubRelReasonCode.code) {
            return mqtt5PubRelReasonCode;
        }
        Mqtt5PubRelReasonCode mqtt5PubRelReasonCode2 = PACKET_IDENTIFIER_NOT_FOUND;
        if (i10 == mqtt5PubRelReasonCode2.code) {
            return mqtt5PubRelReasonCode2;
        }
        return null;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.Mqtt5ReasonCode
    public boolean canBeSentByClient() {
        return true;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.Mqtt5ReasonCode
    public int getCode() {
        return this.code;
    }

    Mqtt5PubRelReasonCode(@NotNull MqttCommonReasonCode mqttCommonReasonCode) {
        this(mqttCommonReasonCode.getCode());
    }
}