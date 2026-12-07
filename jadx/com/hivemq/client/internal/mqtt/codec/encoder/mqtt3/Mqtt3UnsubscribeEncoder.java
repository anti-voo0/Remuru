package com.hivemq.client.internal.mqtt.codec.encoder.mqtt3;

import com.hivemq.client.internal.mqtt.datatypes.MqttTopicFilterImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttVariableByteInteger;
import com.hivemq.client.internal.mqtt.message.unsubscribe.MqttStatefulUnsubscribe;
import com.hivemq.client.internal.mqtt.message.unsubscribe.MqttUnsubscribe;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.javax.inject.Inject;
import com.hivemq.client.internal.shaded.javax.inject.Singleton;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.mqtt3.message.Mqtt3MessageType;

/* JADX INFO: loaded from: classes5.dex */
@Singleton
public class Mqtt3UnsubscribeEncoder extends Mqtt3MessageEncoder<MqttStatefulUnsubscribe> {
    private static final int FIXED_HEADER = (Mqtt3MessageType.UNSUBSCRIBE.getCode() << 4) | 2;
    private static final int VARIABLE_HEADER_FIXED_LENGTH = 2;

    @Inject
    Mqtt3UnsubscribeEncoder() {
    }

    private void encodeFixedHeader(@NotNull ByteBuf byteBuf, int i10) {
        byteBuf.writeByte(FIXED_HEADER);
        MqttVariableByteInteger.encode(i10, byteBuf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void encodePayload(@NotNull MqttStatefulUnsubscribe mqttStatefulUnsubscribe, @NotNull ByteBuf byteBuf) {
        ImmutableList<MqttTopicFilterImpl> topicFilters = ((MqttUnsubscribe) mqttStatefulUnsubscribe.stateless()).getTopicFilters();
        for (int i10 = 0; i10 < topicFilters.size(); i10++) {
            topicFilters.get(i10).encode(byteBuf);
        }
    }

    private void encodeVariableHeader(@NotNull MqttStatefulUnsubscribe mqttStatefulUnsubscribe, @NotNull ByteBuf byteBuf) {
        byteBuf.writeShort(mqttStatefulUnsubscribe.getPacketIdentifier());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt3.Mqtt3MessageEncoder
    public void encode(@NotNull MqttStatefulUnsubscribe mqttStatefulUnsubscribe, @NotNull ByteBuf byteBuf, int i10) {
        encodeFixedHeader(byteBuf, i10);
        encodeVariableHeader(mqttStatefulUnsubscribe, byteBuf);
        encodePayload(mqttStatefulUnsubscribe, byteBuf);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt3.Mqtt3MessageEncoder
    public int remainingLength(@NotNull MqttStatefulUnsubscribe mqttStatefulUnsubscribe) {
        ImmutableList<MqttTopicFilterImpl> topicFilters = ((MqttUnsubscribe) mqttStatefulUnsubscribe.stateless()).getTopicFilters();
        int iEncodedLength = 2;
        for (int i10 = 0; i10 < topicFilters.size(); i10++) {
            iEncodedLength += topicFilters.get(i10).encodedLength();
        }
        return iEncodedLength;
    }
}