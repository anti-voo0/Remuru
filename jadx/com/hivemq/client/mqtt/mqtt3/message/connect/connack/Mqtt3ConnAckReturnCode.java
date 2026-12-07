package com.hivemq.client.mqtt.mqtt3.message.connect.connack;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.mqtt3.message.Mqtt3ReturnCode;

/* JADX INFO: loaded from: classes5.dex */
public enum Mqtt3ConnAckReturnCode implements Mqtt3ReturnCode {
    SUCCESS,
    UNSUPPORTED_PROTOCOL_VERSION,
    IDENTIFIER_REJECTED,
    SERVER_UNAVAILABLE,
    BAD_USER_NAME_OR_PASSWORD,
    NOT_AUTHORIZED;


    @NotNull
    private static final Mqtt3ConnAckReturnCode[] VALUES = values();

    @Nullable
    public static Mqtt3ConnAckReturnCode fromCode(int i10) {
        if (i10 < 0) {
            return null;
        }
        Mqtt3ConnAckReturnCode[] mqtt3ConnAckReturnCodeArr = VALUES;
        if (i10 >= mqtt3ConnAckReturnCodeArr.length) {
            return null;
        }
        return mqtt3ConnAckReturnCodeArr[i10];
    }

    @Override // com.hivemq.client.mqtt.mqtt3.message.Mqtt3ReturnCode
    public int getCode() {
        return ordinal();
    }

    @Override // com.hivemq.client.mqtt.mqtt3.message.Mqtt3ReturnCode
    public boolean isError() {
        return this != SUCCESS;
    }
}