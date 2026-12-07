package com.hivemq.client.internal.mqtt.codec.decoder.mqtt5;

import android.support.v4.media.a;
import com.hivemq.client.internal.mqtt.codec.decoder.MqttDecoderContext;
import com.hivemq.client.internal.mqtt.codec.decoder.MqttDecoderException;
import com.hivemq.client.internal.mqtt.codec.decoder.MqttMessageDecoder;
import com.hivemq.client.internal.mqtt.codec.decoder.MqttMessageDecoderUtil;
import com.hivemq.client.internal.mqtt.datatypes.MqttBinaryData;
import com.hivemq.client.internal.mqtt.datatypes.MqttTopicImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertyImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttUtf8StringImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttVariableByteInteger;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublish;
import com.hivemq.client.internal.mqtt.message.publish.MqttStatefulPublish;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.javax.inject.Inject;
import com.hivemq.client.internal.shaded.javax.inject.Singleton;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.ByteBufferUtil;
import com.hivemq.client.internal.util.Utf8Util;
import com.hivemq.client.internal.util.collections.ImmutableIntList;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import com.hivemq.client.mqtt.mqtt5.message.disconnect.Mqtt5DisconnectReasonCode;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PayloadFormatIndicator;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@Singleton
public class Mqtt5PublishDecoder implements MqttMessageDecoder {
    private static final int MIN_REMAINING_LENGTH = 3;

    @Inject
    Mqtt5PublishDecoder() {
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x017b  */
    @Override // com.hivemq.client.internal.mqtt.codec.decoder.MqttMessageDecoder
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MqttStatefulPublish decode(int i10, @NotNull ByteBuf byteBuf, @NotNull MqttDecoderContext mqttDecoderContext) throws MqttDecoderException {
        MqttTopicImpl mqttTopicImpl;
        int i11;
        int i12;
        ByteBuffer byteBufferAllocate;
        int i13 = 1;
        boolean z10 = (i10 & 8) != 0;
        MqttQos mqttQosDecodePublishQos = MqttMessageDecoderUtil.decodePublishQos(i10, z10);
        boolean z11 = (i10 & 1) != 0;
        if (byteBuf.readableBytes() < 3) {
            throw MqttMessageDecoderUtil.remainingLengthTooShort();
        }
        byte[] bArrDecode = MqttBinaryData.decode(byteBuf);
        if (bArrDecode == null) {
            throw MqttMessageDecoderUtil.malformedTopic();
        }
        if (bArrDecode.length != 0) {
            MqttTopicImpl mqttTopicImplOf = MqttTopicImpl.of(bArrDecode);
            if (mqttTopicImplOf == null) {
                throw MqttMessageDecoderUtil.malformedTopic();
            }
            mqttTopicImpl = mqttTopicImplOf;
        } else {
            mqttTopicImpl = null;
        }
        int iDecodePublishPacketIdentifier = MqttMessageDecoderUtil.decodePublishPacketIdentifier(mqttQosDecodePublishQos, byteBuf);
        int iDecodePropertyLength = Mqtt5MessageDecoderUtil.decodePropertyLength(byteBuf);
        int i14 = byteBuf.readerIndex();
        long jUnsignedIntOnlyOnce = Long.MAX_VALUE;
        int iUnsignedShortOnlyOnce = 0;
        ImmutableList.Builder<MqttUserPropertyImpl> builderDecodeUserProperty = null;
        MqttUtf8StringImpl mqttUtf8StringImplDecodeUTF8StringOnlyOnce = null;
        ByteBuffer byteBufferDecodeBinaryDataOnlyOnce = null;
        Mqtt5PayloadFormatIndicator mqtt5PayloadFormatIndicator = null;
        MqttTopicImpl mqttTopicImplDecode = null;
        ImmutableIntList.Builder builder = null;
        while (true) {
            int i15 = byteBuf.readerIndex() - i14;
            if (i15 >= iDecodePropertyLength) {
                int i16 = iUnsignedShortOnlyOnce;
                MqttUtf8StringImpl mqttUtf8StringImpl = mqttUtf8StringImplDecodeUTF8StringOnlyOnce;
                Mqtt5PayloadFormatIndicator mqtt5PayloadFormatIndicator2 = mqtt5PayloadFormatIndicator;
                ImmutableList.Builder<MqttUserPropertyImpl> builder2 = builderDecodeUserProperty;
                if (i15 != iDecodePropertyLength) {
                    throw Mqtt5MessageDecoderUtil.malformedPropertyLength();
                }
                if (i16 != 0) {
                    MqttTopicImpl[] topicAliasMapping = mqttDecoderContext.getTopicAliasMapping();
                    if (topicAliasMapping == null || i16 > topicAliasMapping.length) {
                        throw new MqttDecoderException(Mqtt5DisconnectReasonCode.TOPIC_ALIAS_INVALID, "topic alias must not exceed topic alias maximum");
                    }
                    if (mqttTopicImpl != null) {
                        topicAliasMapping[i16 - 1] = mqttTopicImpl;
                        i11 = 65536 | i16;
                        i12 = byteBuf.readableBytes();
                        if (i12 <= 0) {
                            byteBufferAllocate = ByteBufferUtil.allocate(i12, mqttDecoderContext.useDirectBufferPayload());
                            byteBuf.readBytes(byteBufferAllocate);
                            byteBufferAllocate.position(0);
                            if (mqtt5PayloadFormatIndicator2 == Mqtt5PayloadFormatIndicator.UTF_8 && mqttDecoderContext.validatePayloadFormat() && Utf8Util.isWellFormed(ByteBufferUtil.getBytes(byteBufferAllocate)) != 0) {
                                throw new MqttDecoderException(Mqtt5DisconnectReasonCode.PAYLOAD_FORMAT_INVALID, "payload is not valid UTF-8");
                            }
                        } else {
                            byteBufferAllocate = null;
                        }
                        return new MqttPublish(mqttTopicImpl, byteBufferAllocate, mqttQosDecodePublishQos, z11, jUnsignedIntOnlyOnce, mqtt5PayloadFormatIndicator2, mqttUtf8StringImpl, mqttTopicImplDecode, byteBufferDecodeBinaryDataOnlyOnce, MqttUserPropertiesImpl.build(builder2), null).createStateful(iDecodePublishPacketIdentifier, z10, i11, builder != null ? MqttStatefulPublish.DEFAULT_NO_SUBSCRIPTION_IDENTIFIERS : builder.build());
                    }
                    mqttTopicImpl = topicAliasMapping[i16 - 1];
                    if (mqttTopicImpl == null) {
                        throw new MqttDecoderException(Mqtt5DisconnectReasonCode.TOPIC_ALIAS_INVALID, "topic alias has no mapping");
                    }
                } else if (mqttTopicImpl == null) {
                    throw new MqttDecoderException(Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, "topic alias must be present if topic name is zero length");
                }
                i11 = i16;
                i12 = byteBuf.readableBytes();
                if (i12 <= 0) {
                }
                return new MqttPublish(mqttTopicImpl, byteBufferAllocate, mqttQosDecodePublishQos, z11, jUnsignedIntOnlyOnce, mqtt5PayloadFormatIndicator2, mqttUtf8StringImpl, mqttTopicImplDecode, byteBufferDecodeBinaryDataOnlyOnce, MqttUserPropertiesImpl.build(builder2), null).createStateful(iDecodePublishPacketIdentifier, z10, i11, builder != null ? MqttStatefulPublish.DEFAULT_NO_SUBSCRIPTION_IDENTIFIERS : builder.build());
            }
            int iDecodePropertyIdentifier = Mqtt5MessageDecoderUtil.decodePropertyIdentifier(byteBuf);
            if (iDecodePropertyIdentifier == i13) {
                int i17 = iUnsignedShortOnlyOnce;
                MqttUtf8StringImpl mqttUtf8StringImpl2 = mqttUtf8StringImplDecodeUTF8StringOnlyOnce;
                Mqtt5PayloadFormatIndicator mqtt5PayloadFormatIndicator3 = mqtt5PayloadFormatIndicator;
                ImmutableList.Builder<MqttUserPropertyImpl> builder3 = builderDecodeUserProperty;
                short sUnsignedByteOnlyOnce = Mqtt5MessageDecoderUtil.unsignedByteOnlyOnce(mqtt5PayloadFormatIndicator3 != null, "payload format indicator", byteBuf);
                Mqtt5PayloadFormatIndicator mqtt5PayloadFormatIndicatorFromCode = Mqtt5PayloadFormatIndicator.fromCode(sUnsignedByteOnlyOnce);
                if (mqtt5PayloadFormatIndicatorFromCode == null) {
                    throw new MqttDecoderException(a.a("wrong payload format indicator: ", sUnsignedByteOnlyOnce));
                }
                mqtt5PayloadFormatIndicator = mqtt5PayloadFormatIndicatorFromCode;
                builderDecodeUserProperty = builder3;
                iUnsignedShortOnlyOnce = i17;
                mqttUtf8StringImplDecodeUTF8StringOnlyOnce = mqttUtf8StringImpl2;
            } else if (iDecodePropertyIdentifier == 2) {
                jUnsignedIntOnlyOnce = Mqtt5MessageDecoderUtil.unsignedIntOnlyOnce(jUnsignedIntOnlyOnce, Long.MAX_VALUE, "message expiry interval", byteBuf);
                iUnsignedShortOnlyOnce = iUnsignedShortOnlyOnce;
                builderDecodeUserProperty = builderDecodeUserProperty;
                mqttUtf8StringImplDecodeUTF8StringOnlyOnce = mqttUtf8StringImplDecodeUTF8StringOnlyOnce;
                mqtt5PayloadFormatIndicator = mqtt5PayloadFormatIndicator;
            } else if (iDecodePropertyIdentifier == 3) {
                mqttUtf8StringImplDecodeUTF8StringOnlyOnce = Mqtt5MessageDecoderUtil.decodeUTF8StringOnlyOnce(mqttUtf8StringImplDecodeUTF8StringOnlyOnce, "content type", byteBuf);
            } else if (iDecodePropertyIdentifier != 8) {
                if (iDecodePropertyIdentifier == 9) {
                    byteBufferDecodeBinaryDataOnlyOnce = Mqtt5MessageDecoderUtil.decodeBinaryDataOnlyOnce(byteBufferDecodeBinaryDataOnlyOnce, "correlation data", byteBuf, mqttDecoderContext.useDirectBufferCorrelationData());
                } else if (iDecodePropertyIdentifier == 11) {
                    if (builder == null) {
                        builder = ImmutableIntList.builder();
                    }
                    ImmutableIntList.Builder builder4 = builder;
                    int iDecode = MqttVariableByteInteger.decode(byteBuf);
                    if (iDecode < 0) {
                        throw new MqttDecoderException("malformed subscription identifier");
                    }
                    if (iDecode == 0) {
                        throw new MqttDecoderException(Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, "subscription identifier must not be 0");
                    }
                    builder4.add(iDecode);
                    builder = builder4;
                } else if (iDecodePropertyIdentifier == 35) {
                    iUnsignedShortOnlyOnce = Mqtt5MessageDecoderUtil.unsignedShortOnlyOnce(iUnsignedShortOnlyOnce, 0, "topic alias", byteBuf);
                    if (iUnsignedShortOnlyOnce == 0) {
                        throw new MqttDecoderException(Mqtt5DisconnectReasonCode.TOPIC_ALIAS_INVALID, "topic alias must not be 0");
                    }
                } else {
                    if (iDecodePropertyIdentifier != 38) {
                        throw Mqtt5MessageDecoderUtil.wrongProperty(iDecodePropertyIdentifier);
                    }
                    builderDecodeUserProperty = Mqtt5MessageDecoderUtil.decodeUserProperty(builderDecodeUserProperty, byteBuf);
                }
            } else {
                if (mqttTopicImplDecode != null) {
                    throw Mqtt5MessageDecoderUtil.moreThanOnce("response topic");
                }
                mqttTopicImplDecode = MqttTopicImpl.decode(byteBuf);
                if (mqttTopicImplDecode == null) {
                    throw new MqttDecoderException(Mqtt5DisconnectReasonCode.TOPIC_NAME_INVALID, "malformed response topic");
                }
            }
            i13 = 1;
        }
    }
}