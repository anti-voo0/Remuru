package com.hivemq.client.internal.mqtt.codec.decoder.mqtt5;

import com.hivemq.client.internal.mqtt.codec.decoder.MqttDecoderContext;
import com.hivemq.client.internal.mqtt.codec.decoder.MqttDecoderException;
import com.hivemq.client.internal.mqtt.codec.decoder.MqttMessageDecoder;
import com.hivemq.client.internal.mqtt.codec.decoder.MqttMessageDecoderUtil;
import com.hivemq.client.internal.mqtt.datatypes.MqttClientIdentifierImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertyImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttUtf8StringImpl;
import com.hivemq.client.internal.mqtt.message.auth.MqttEnhancedAuth;
import com.hivemq.client.internal.mqtt.message.connect.connack.MqttConnAck;
import com.hivemq.client.internal.mqtt.message.connect.connack.MqttConnAckRestrictions;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.javax.inject.Inject;
import com.hivemq.client.internal.shaded.javax.inject.Singleton;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import com.hivemq.client.mqtt.mqtt3.message.connect.connack.Mqtt3ConnAckReturnCode;
import com.hivemq.client.mqtt.mqtt5.message.connect.connack.Mqtt5ConnAckReasonCode;
import com.hivemq.client.mqtt.mqtt5.message.connect.connack.Mqtt5ConnAckRestrictions;
import com.hivemq.client.mqtt.mqtt5.message.disconnect.Mqtt5DisconnectReasonCode;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@Singleton
public class Mqtt5ConnAckDecoder implements MqttMessageDecoder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int FLAGS = 0;
    private static final int MIN_REMAINING_LENGTH = 3;

    @Inject
    Mqtt5ConnAckDecoder() {
    }

    @NotNull
    public MqttConnAck tryDecodeMqtt3(@NotNull ByteBuf byteBuf) throws MqttDecoderException {
        if (byteBuf.readableBytes() == 2) {
            byteBuf.readUnsignedByte();
            if (Mqtt3ConnAckReturnCode.fromCode(byteBuf.readUnsignedByte()) == Mqtt3ConnAckReturnCode.UNSUPPORTED_PROTOCOL_VERSION) {
                return new MqttConnAck(Mqtt5ConnAckReasonCode.UNSUPPORTED_PROTOCOL_VERSION, false, -1L, -1, null, null, MqttConnAckRestrictions.DEFAULT, null, null, null, MqttUserPropertiesImpl.NO_USER_PROPERTIES);
            }
        }
        throw MqttMessageDecoderUtil.remainingLengthTooShort();
    }

    @Override // com.hivemq.client.internal.mqtt.codec.decoder.MqttMessageDecoder
    @NotNull
    public MqttConnAck decode(int i10, @NotNull ByteBuf byteBuf, @NotNull MqttDecoderContext mqttDecoderContext) throws MqttDecoderException {
        MqttEnhancedAuth mqttEnhancedAuth;
        MqttUtf8StringImpl mqttUtf8StringImpl;
        MqttConnAckRestrictions mqttConnAckRestrictions;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        MqttUtf8StringImpl mqttUtf8StringImpl2;
        MqttUtf8StringImpl mqttUtf8StringImpl3;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        MqttMessageDecoderUtil.checkFixedHeaderFlags(0, i10);
        if (byteBuf.readableBytes() < 3) {
            return tryDecodeMqtt3(byteBuf);
        }
        short unsignedByte = byteBuf.readUnsignedByte();
        if ((unsignedByte & 254) != 0) {
            throw new MqttDecoderException("wrong CONNACK flags, bits 7-1 must be 0");
        }
        boolean z25 = (unsignedByte & 1) != 0;
        Mqtt5ConnAckReasonCode mqtt5ConnAckReasonCodeFromCode = Mqtt5ConnAckReasonCode.fromCode(byteBuf.readUnsignedByte());
        if (mqtt5ConnAckReasonCodeFromCode == null) {
            throw Mqtt5MessageDecoderUtil.wrongReasonCode();
        }
        if (mqtt5ConnAckReasonCodeFromCode != Mqtt5ConnAckReasonCode.SUCCESS && z25) {
            throw new MqttDecoderException("session present must be 0 if reason code is not SUCCESS");
        }
        Mqtt5MessageDecoderUtil.checkPropertyLengthNoPayload(byteBuf);
        long jDecodeSessionExpiryInterval = -1;
        boolean z26 = false;
        boolean z27 = false;
        boolean z28 = false;
        boolean z29 = false;
        boolean z30 = false;
        boolean z31 = false;
        boolean z32 = false;
        boolean z33 = false;
        int iUnsignedShortOnlyOnce = 0;
        MqttQos mqttQos = Mqtt5ConnAckRestrictions.DEFAULT_MAXIMUM_QOS;
        boolean z34 = true;
        boolean z35 = true;
        boolean z36 = true;
        boolean z37 = true;
        int i11 = 268435460;
        MqttUtf8StringImpl mqttUtf8StringImplDecodeUTF8StringOnlyOnce = null;
        MqttUtf8StringImpl mqttUtf8StringImplDecodeAuthMethod = null;
        ByteBuffer byteBufferDecodeAuthData = null;
        int iUnsignedShortOnlyOnce2 = -1;
        MqttUtf8StringImpl mqttUtf8StringImplDecodeServerReference = null;
        MqttClientIdentifierImpl mqttClientIdentifierImplDecode = null;
        ImmutableList.Builder<MqttUserPropertyImpl> builderDecodeUserProperty = null;
        int i12 = 65535;
        boolean z38 = false;
        MqttUtf8StringImpl mqttUtf8StringImplDecodeReasonString = null;
        while (byteBuf.isReadable()) {
            int iDecodePropertyIdentifier = Mqtt5MessageDecoderUtil.decodePropertyIdentifier(byteBuf);
            Mqtt5ConnAckReasonCode mqtt5ConnAckReasonCode = mqtt5ConnAckReasonCodeFromCode;
            switch (iDecodePropertyIdentifier) {
                case 17:
                    z10 = z38;
                    z11 = z25;
                    z12 = z30;
                    z13 = z31;
                    z14 = z32;
                    mqttUtf8StringImpl2 = mqttUtf8StringImplDecodeReasonString;
                    mqttUtf8StringImpl3 = mqttUtf8StringImplDecodeUTF8StringOnlyOnce;
                    jDecodeSessionExpiryInterval = Mqtt5MessageDecoderUtil.decodeSessionExpiryInterval(jDecodeSessionExpiryInterval, byteBuf);
                    boolean z39 = z14;
                    z31 = z13;
                    z15 = z39;
                    mqttUtf8StringImplDecodeReasonString = mqttUtf8StringImpl2;
                    z30 = z12;
                    z38 = z10;
                    mqttUtf8StringImplDecodeUTF8StringOnlyOnce = mqttUtf8StringImpl3;
                    mqtt5ConnAckReasonCodeFromCode = mqtt5ConnAckReasonCode;
                    z32 = z15;
                    z25 = z11;
                    break;
                case 18:
                    z10 = z38;
                    z11 = z25;
                    z12 = z30;
                    z13 = z31;
                    z14 = z32;
                    mqttUtf8StringImpl2 = mqttUtf8StringImplDecodeReasonString;
                    mqttUtf8StringImpl3 = mqttUtf8StringImplDecodeUTF8StringOnlyOnce;
                    if (mqttClientIdentifierImplDecode != null) {
                        throw Mqtt5MessageDecoderUtil.moreThanOnce("client identifier");
                    }
                    mqttClientIdentifierImplDecode = MqttClientIdentifierImpl.decode(byteBuf);
                    if (mqttClientIdentifierImplDecode == null) {
                        throw MqttMessageDecoderUtil.malformedUTF8String("client identifier");
                    }
                    boolean z392 = z14;
                    z31 = z13;
                    z15 = z392;
                    mqttUtf8StringImplDecodeReasonString = mqttUtf8StringImpl2;
                    z30 = z12;
                    z38 = z10;
                    mqttUtf8StringImplDecodeUTF8StringOnlyOnce = mqttUtf8StringImpl3;
                    mqtt5ConnAckReasonCodeFromCode = mqtt5ConnAckReasonCode;
                    z32 = z15;
                    z25 = z11;
                    break;
                    break;
                case 19:
                    z10 = z38;
                    z11 = z25;
                    z12 = z30;
                    z13 = z31;
                    z14 = z32;
                    mqttUtf8StringImpl2 = mqttUtf8StringImplDecodeReasonString;
                    mqttUtf8StringImpl3 = mqttUtf8StringImplDecodeUTF8StringOnlyOnce;
                    iUnsignedShortOnlyOnce2 = Mqtt5MessageDecoderUtil.unsignedShortOnlyOnce(iUnsignedShortOnlyOnce2, -1, "server keep alive", byteBuf);
                    boolean z3922 = z14;
                    z31 = z13;
                    z15 = z3922;
                    mqttUtf8StringImplDecodeReasonString = mqttUtf8StringImpl2;
                    z30 = z12;
                    z38 = z10;
                    mqttUtf8StringImplDecodeUTF8StringOnlyOnce = mqttUtf8StringImpl3;
                    mqtt5ConnAckReasonCodeFromCode = mqtt5ConnAckReasonCode;
                    z32 = z15;
                    z25 = z11;
                    break;
                case 20:
                case 23:
                case 24:
                case 25:
                case 27:
                case 29:
                case 30:
                case 32:
                case 35:
                default:
                    throw Mqtt5MessageDecoderUtil.wrongProperty(iDecodePropertyIdentifier);
                case 21:
                    z16 = z38;
                    z11 = z25;
                    z17 = z30;
                    z18 = z31;
                    z19 = z32;
                    mqttUtf8StringImplDecodeAuthMethod = Mqtt5MessageDecoderUtil.decodeAuthMethod(mqttUtf8StringImplDecodeAuthMethod, byteBuf);
                    boolean z40 = z19;
                    z31 = z18;
                    z15 = z40;
                    mqttUtf8StringImpl3 = mqttUtf8StringImplDecodeUTF8StringOnlyOnce;
                    z30 = z17;
                    z38 = z16;
                    mqttUtf8StringImplDecodeUTF8StringOnlyOnce = mqttUtf8StringImpl3;
                    mqtt5ConnAckReasonCodeFromCode = mqtt5ConnAckReasonCode;
                    z32 = z15;
                    z25 = z11;
                    break;
                case 22:
                    z16 = z38;
                    z11 = z25;
                    z17 = z30;
                    z18 = z31;
                    z19 = z32;
                    byteBufferDecodeAuthData = Mqtt5MessageDecoderUtil.decodeAuthData(byteBufferDecodeAuthData, byteBuf, mqttDecoderContext);
                    boolean z402 = z19;
                    z31 = z18;
                    z15 = z402;
                    mqttUtf8StringImpl3 = mqttUtf8StringImplDecodeUTF8StringOnlyOnce;
                    z30 = z17;
                    z38 = z16;
                    mqttUtf8StringImplDecodeUTF8StringOnlyOnce = mqttUtf8StringImpl3;
                    mqtt5ConnAckReasonCodeFromCode = mqtt5ConnAckReasonCode;
                    z32 = z15;
                    z25 = z11;
                    break;
                case 26:
                    z16 = z38;
                    z11 = z25;
                    z17 = z30;
                    boolean z41 = z31;
                    boolean z42 = z32;
                    if (!mqttDecoderContext.isResponseInformationRequested()) {
                        throw new MqttDecoderException(Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, "response information must not be included if it was not requested");
                    }
                    mqttUtf8StringImplDecodeUTF8StringOnlyOnce = Mqtt5MessageDecoderUtil.decodeUTF8StringOnlyOnce(mqttUtf8StringImplDecodeUTF8StringOnlyOnce, "response information", byteBuf);
                    z31 = z41;
                    z15 = z42;
                    mqttUtf8StringImpl3 = mqttUtf8StringImplDecodeUTF8StringOnlyOnce;
                    z30 = z17;
                    z38 = z16;
                    mqttUtf8StringImplDecodeUTF8StringOnlyOnce = mqttUtf8StringImpl3;
                    mqtt5ConnAckReasonCodeFromCode = mqtt5ConnAckReasonCode;
                    z32 = z15;
                    z25 = z11;
                    break;
                    break;
                case 28:
                    z16 = z38;
                    z11 = z25;
                    z20 = z31;
                    z21 = z32;
                    mqttUtf8StringImplDecodeServerReference = Mqtt5MessageDecoderUtil.decodeServerReference(mqttUtf8StringImplDecodeServerReference, byteBuf);
                    boolean z43 = z21;
                    z31 = z20;
                    z15 = z43;
                    mqttUtf8StringImpl3 = mqttUtf8StringImplDecodeUTF8StringOnlyOnce;
                    z38 = z16;
                    mqttUtf8StringImplDecodeUTF8StringOnlyOnce = mqttUtf8StringImpl3;
                    mqtt5ConnAckReasonCodeFromCode = mqtt5ConnAckReasonCode;
                    z32 = z15;
                    z25 = z11;
                    break;
                case 31:
                    z16 = z38;
                    z11 = z25;
                    z20 = z31;
                    z21 = z32;
                    mqttUtf8StringImplDecodeReasonString = Mqtt5MessageDecoderUtil.decodeReasonString(mqttUtf8StringImplDecodeReasonString, byteBuf);
                    boolean z432 = z21;
                    z31 = z20;
                    z15 = z432;
                    mqttUtf8StringImpl3 = mqttUtf8StringImplDecodeUTF8StringOnlyOnce;
                    z38 = z16;
                    mqttUtf8StringImplDecodeUTF8StringOnlyOnce = mqttUtf8StringImpl3;
                    mqtt5ConnAckReasonCodeFromCode = mqtt5ConnAckReasonCode;
                    z32 = z15;
                    z25 = z11;
                    break;
                case 33:
                    boolean z44 = z38;
                    z11 = z25;
                    boolean z45 = z30;
                    boolean z46 = z31;
                    boolean z47 = z32;
                    int iUnsignedShortOnlyOnce3 = Mqtt5MessageDecoderUtil.unsignedShortOnlyOnce(z28, "receive maximum", byteBuf);
                    if (iUnsignedShortOnlyOnce3 == 0) {
                        throw new MqttDecoderException(Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, "receive maximum must not be 0");
                    }
                    z29 |= iUnsignedShortOnlyOnce3 != 65535;
                    z31 = z46;
                    z15 = z47;
                    mqttUtf8StringImpl3 = mqttUtf8StringImplDecodeUTF8StringOnlyOnce;
                    z30 = z45;
                    i12 = iUnsignedShortOnlyOnce3;
                    z38 = z44;
                    z28 = true;
                    mqttUtf8StringImplDecodeUTF8StringOnlyOnce = mqttUtf8StringImpl3;
                    mqtt5ConnAckReasonCodeFromCode = mqtt5ConnAckReasonCode;
                    z32 = z15;
                    z25 = z11;
                    break;
                    break;
                case 34:
                    boolean z48 = z38;
                    z11 = z25;
                    boolean z49 = z30;
                    boolean z50 = z31;
                    boolean z51 = z32;
                    iUnsignedShortOnlyOnce = Mqtt5MessageDecoderUtil.unsignedShortOnlyOnce(z27, "receive maximum", byteBuf);
                    z29 |= iUnsignedShortOnlyOnce != 0;
                    z31 = z50;
                    z15 = z51;
                    mqttUtf8StringImpl3 = mqttUtf8StringImplDecodeUTF8StringOnlyOnce;
                    z30 = z49;
                    z38 = z48;
                    z27 = true;
                    mqttUtf8StringImplDecodeUTF8StringOnlyOnce = mqttUtf8StringImpl3;
                    mqtt5ConnAckReasonCodeFromCode = mqtt5ConnAckReasonCode;
                    z32 = z15;
                    z25 = z11;
                    break;
                case 36:
                    boolean z52 = z38;
                    z11 = z25;
                    boolean z53 = z30;
                    z22 = z31;
                    boolean z54 = z32;
                    short sUnsignedByteOnlyOnce = Mqtt5MessageDecoderUtil.unsignedByteOnlyOnce(z26, "maximum Qos", byteBuf);
                    if (sUnsignedByteOnlyOnce != 0 && sUnsignedByteOnlyOnce != 1) {
                        throw new MqttDecoderException(Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, "wrong maximum Qos");
                    }
                    MqttQos mqttQosFromCode = MqttQos.fromCode(sUnsignedByteOnlyOnce);
                    z29 |= mqttQosFromCode != Mqtt5ConnAckRestrictions.DEFAULT_MAXIMUM_QOS;
                    mqttUtf8StringImpl3 = mqttUtf8StringImplDecodeUTF8StringOnlyOnce;
                    z30 = z53;
                    mqttQos = mqttQosFromCode;
                    z15 = z54;
                    z38 = z52;
                    z26 = true;
                    z31 = z22;
                    mqttUtf8StringImplDecodeUTF8StringOnlyOnce = mqttUtf8StringImpl3;
                    mqtt5ConnAckReasonCodeFromCode = mqtt5ConnAckReasonCode;
                    z32 = z15;
                    z25 = z11;
                    break;
                    break;
                case 37:
                    z23 = z38;
                    z11 = z25;
                    z22 = z31;
                    z24 = z32;
                    boolean zBooleanOnlyOnce = Mqtt5MessageDecoderUtil.booleanOnlyOnce(z30, "retain available", byteBuf);
                    z29 |= !zBooleanOnlyOnce;
                    mqttUtf8StringImpl3 = mqttUtf8StringImplDecodeUTF8StringOnlyOnce;
                    z34 = zBooleanOnlyOnce;
                    z30 = true;
                    z15 = z24;
                    z38 = z23;
                    z31 = z22;
                    mqttUtf8StringImplDecodeUTF8StringOnlyOnce = mqttUtf8StringImpl3;
                    mqtt5ConnAckReasonCodeFromCode = mqtt5ConnAckReasonCode;
                    z32 = z15;
                    z25 = z11;
                    break;
                case 38:
                    z23 = z38;
                    z11 = z25;
                    z22 = z31;
                    z24 = z32;
                    builderDecodeUserProperty = Mqtt5MessageDecoderUtil.decodeUserProperty(builderDecodeUserProperty, byteBuf);
                    mqttUtf8StringImpl3 = mqttUtf8StringImplDecodeUTF8StringOnlyOnce;
                    z15 = z24;
                    z38 = z23;
                    z31 = z22;
                    mqttUtf8StringImplDecodeUTF8StringOnlyOnce = mqttUtf8StringImpl3;
                    mqtt5ConnAckReasonCodeFromCode = mqtt5ConnAckReasonCode;
                    z32 = z15;
                    z25 = z11;
                    break;
                case 39:
                    boolean z55 = z38;
                    z11 = z25;
                    boolean z56 = z32;
                    long jUnsignedIntOnlyOnce = Mqtt5MessageDecoderUtil.unsignedIntOnlyOnce(z31, "maximum packet size", byteBuf);
                    if (jUnsignedIntOnlyOnce == 0) {
                        throw new MqttDecoderException(Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, "maximum packet size must not be 0");
                    }
                    if (jUnsignedIntOnlyOnce < 268435460) {
                        mqttUtf8StringImpl3 = mqttUtf8StringImplDecodeUTF8StringOnlyOnce;
                        i11 = (int) jUnsignedIntOnlyOnce;
                        z15 = z56;
                        z38 = z55;
                        z29 = true;
                    } else {
                        mqttUtf8StringImpl3 = mqttUtf8StringImplDecodeUTF8StringOnlyOnce;
                        z15 = z56;
                        z38 = z55;
                    }
                    z31 = true;
                    mqttUtf8StringImplDecodeUTF8StringOnlyOnce = mqttUtf8StringImpl3;
                    mqtt5ConnAckReasonCodeFromCode = mqtt5ConnAckReasonCode;
                    z32 = z15;
                    z25 = z11;
                    break;
                    break;
                case 40:
                    boolean z57 = z38;
                    z11 = z25;
                    boolean zBooleanOnlyOnce2 = Mqtt5MessageDecoderUtil.booleanOnlyOnce(z32, "wildcard subscription available", byteBuf);
                    z29 |= !zBooleanOnlyOnce2;
                    mqttUtf8StringImpl3 = mqttUtf8StringImplDecodeUTF8StringOnlyOnce;
                    z35 = zBooleanOnlyOnce2;
                    z38 = z57;
                    z15 = true;
                    mqttUtf8StringImplDecodeUTF8StringOnlyOnce = mqttUtf8StringImpl3;
                    mqtt5ConnAckReasonCodeFromCode = mqtt5ConnAckReasonCode;
                    z32 = z15;
                    z25 = z11;
                    break;
                case 41:
                    boolean z58 = z38;
                    z11 = z25;
                    boolean zBooleanOnlyOnce3 = Mqtt5MessageDecoderUtil.booleanOnlyOnce(z33, "subscription identifier available", byteBuf);
                    z29 |= !zBooleanOnlyOnce3;
                    z37 = zBooleanOnlyOnce3;
                    z33 = true;
                    z15 = z32;
                    z38 = z58;
                    mqttUtf8StringImpl3 = mqttUtf8StringImplDecodeUTF8StringOnlyOnce;
                    mqttUtf8StringImplDecodeUTF8StringOnlyOnce = mqttUtf8StringImpl3;
                    mqtt5ConnAckReasonCodeFromCode = mqtt5ConnAckReasonCode;
                    z32 = z15;
                    z25 = z11;
                    break;
                case 42:
                    boolean zBooleanOnlyOnce4 = Mqtt5MessageDecoderUtil.booleanOnlyOnce(z38, "shared subscription available", byteBuf);
                    z29 |= !zBooleanOnlyOnce4;
                    z36 = zBooleanOnlyOnce4;
                    z38 = true;
                    z11 = z25;
                    z15 = z32;
                    mqttUtf8StringImpl3 = mqttUtf8StringImplDecodeUTF8StringOnlyOnce;
                    mqttUtf8StringImplDecodeUTF8StringOnlyOnce = mqttUtf8StringImpl3;
                    mqtt5ConnAckReasonCodeFromCode = mqtt5ConnAckReasonCode;
                    z32 = z15;
                    z25 = z11;
                    break;
            }
        }
        MqttUtf8StringImpl mqttUtf8StringImpl4 = mqttUtf8StringImplDecodeReasonString;
        MqttUtf8StringImpl mqttUtf8StringImpl5 = mqttUtf8StringImplDecodeUTF8StringOnlyOnce;
        Mqtt5ConnAckReasonCode mqtt5ConnAckReasonCode2 = mqtt5ConnAckReasonCodeFromCode;
        boolean z59 = z25;
        if (mqttUtf8StringImplDecodeAuthMethod != null) {
            mqttEnhancedAuth = new MqttEnhancedAuth(mqttUtf8StringImplDecodeAuthMethod, byteBufferDecodeAuthData);
        } else {
            if (byteBufferDecodeAuthData != null) {
                throw new MqttDecoderException(Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, "auth data must not be included if auth method is absent");
            }
            mqttEnhancedAuth = null;
        }
        MqttConnAckRestrictions mqttConnAckRestrictions2 = MqttConnAckRestrictions.DEFAULT;
        int i13 = iUnsignedShortOnlyOnce2;
        if (z29) {
            mqttUtf8StringImpl = mqttUtf8StringImplDecodeServerReference;
            mqttConnAckRestrictions = new MqttConnAckRestrictions(i12, i11, iUnsignedShortOnlyOnce, mqttQos, z34, z35, z36, z37);
        } else {
            mqttUtf8StringImpl = mqttUtf8StringImplDecodeServerReference;
            mqttConnAckRestrictions = mqttConnAckRestrictions2;
        }
        return new MqttConnAck(mqtt5ConnAckReasonCode2, z59, jDecodeSessionExpiryInterval, i13, mqttClientIdentifierImplDecode, mqttEnhancedAuth, mqttConnAckRestrictions, mqttUtf8StringImpl5, mqttUtf8StringImpl, mqttUtf8StringImpl4, MqttUserPropertiesImpl.build(builderDecodeUserProperty));
    }
}