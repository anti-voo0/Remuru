package com.hivemq.client.internal.mqtt.message;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.mqtt5.message.Mqtt5ReasonCode;
import org.objectweb.asm.w;

/* JADX INFO: loaded from: classes5.dex */
public enum MqttCommonReasonCode implements Mqtt5ReasonCode {
    SUCCESS(0),
    NO_MATCHING_SUBSCRIBERS(16),
    UNSPECIFIED_ERROR(128),
    MALFORMED_PACKET(129),
    PROTOCOL_ERROR(130),
    IMPLEMENTATION_SPECIFIC_ERROR(131),
    NOT_AUTHORIZED(135),
    SERVER_BUSY(w.f117755x2),
    BAD_AUTHENTICATION_METHOD(140),
    TOPIC_FILTER_INVALID(w.D2),
    TOPIC_NAME_INVALID(144),
    PACKET_IDENTIFIER_IN_USE(w.F2),
    PACKET_IDENTIFIER_NOT_FOUND(w.G2),
    PACKET_TOO_LARGE(w.J2),
    QUOTA_EXCEEDED(w.L2),
    PAYLOAD_FORMAT_INVALID(153),
    RETAIN_NOT_SUPPORTED(w.O2),
    QOS_NOT_SUPPORTED(w.P2),
    USE_ANOTHER_SERVER(w.Q2),
    SERVER_MOVED(w.R2),
    SHARED_SUBSCRIPTIONS_NOT_SUPPORTED(w.S2),
    CONNECTION_RATE_EXCEEDED(w.T2),
    SUBSCRIPTION_IDENTIFIERS_NOT_SUPPORTED(w.V2),
    WILDCARD_SUBSCRIPTIONS_NOT_SUPPORTED(w.W2);

    private final int code;

    MqttCommonReasonCode(int i10) {
        this.code = i10;
    }

    public static boolean allErrors(@NotNull ImmutableList<? extends Mqtt5ReasonCode> immutableList) {
        for (int i10 = 0; i10 < immutableList.size(); i10++) {
            if (!immutableList.get(i10).isError()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.Mqtt5ReasonCode
    public int getCode() {
        return this.code;
    }
}