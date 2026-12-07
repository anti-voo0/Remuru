package com.hivemq.client.internal.mqtt.codec.encoder.mqtt5;

import com.hivemq.client.internal.mqtt.codec.encoder.MqttEncoderContext;
import com.hivemq.client.internal.mqtt.codec.encoder.MqttMessageEncoder;
import com.hivemq.client.internal.mqtt.codec.encoder.MqttMessageEncoderUtil;
import com.hivemq.client.internal.mqtt.datatypes.MqttVariableByteInteger;
import com.hivemq.client.internal.mqtt.message.MqttMessage;
import com.hivemq.client.internal.mqtt.message.MqttMessage.WithUserProperties;
import com.hivemq.client.internal.mqtt.message.MqttMessageWithUserProperties;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt5.message.Mqtt5ReasonCode;

/* JADX INFO: loaded from: classes5.dex */
abstract class Mqtt5MessageWithUserPropertiesEncoder<M extends MqttMessage.WithUserProperties> extends MqttMessageEncoder<M> {

    static abstract class WithReason<M extends MqttMessageWithUserProperties.WithReason> extends Mqtt5MessageWithUserPropertiesEncoder<M> {

        static abstract class WithOmissibleCode<M extends MqttMessageWithUserProperties.WithReason.WithCode<R>, R extends Mqtt5ReasonCode> extends WithReason<M> {

            static abstract class WithId<M extends MqttMessageWithUserProperties.WithReason.WithCode.WithId<R>, R extends Mqtt5ReasonCode> extends WithOmissibleCode<M, R> {
                WithId() {
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder.WithReason.WithOmissibleCode
                public int additionalRemainingLength(@NotNull M m10) {
                    return 2;
                }

                @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder.WithReason.WithOmissibleCode, com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder.WithReason, com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder, com.hivemq.client.internal.mqtt.codec.encoder.MqttMessageEncoder
                @NotNull
                protected /* bridge */ /* synthetic */ ByteBuf encode(@NotNull MqttMessage mqttMessage, @NotNull MqttEncoderContext mqttEncoderContext) {
                    return super.encode((MqttMessageWithUserProperties.WithReason.WithCode.WithId) mqttMessage, mqttEncoderContext);
                }

                @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder.WithReason.WithOmissibleCode, com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder.WithReason, com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder
                /* bridge */ /* synthetic */ void encodeOmissibleProperties(@NotNull MqttMessage.WithUserProperties withUserProperties, @NotNull ByteBuf byteBuf, int i10) {
                    super.encodeOmissibleProperties((MqttMessageWithUserProperties.WithReason.WithCode.WithId) withUserProperties, byteBuf, i10);
                }

                @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder.WithReason.WithOmissibleCode, com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder.WithReason, com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder
                /* bridge */ /* synthetic */ int omissiblePropertyLength(@NotNull MqttMessage.WithUserProperties withUserProperties) {
                    return omissiblePropertyLength((MqttMessageWithUserProperties.WithReason.WithCode.WithId) withUserProperties);
                }

                @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder.WithReason.WithOmissibleCode, com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder
                /* bridge */ /* synthetic */ int propertyLength(@NotNull MqttMessage.WithUserProperties withUserProperties) {
                    return propertyLength((MqttMessageWithUserProperties.WithReason.WithCode.WithId) withUserProperties);
                }

                @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder.WithReason.WithOmissibleCode, com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder
                /* bridge */ /* synthetic */ int propertyLengthWithHeader(@NotNull MqttMessage.WithUserProperties withUserProperties, int i10) {
                    return propertyLengthWithHeader((MqttMessageWithUserProperties.WithReason.WithCode.WithId) withUserProperties, i10);
                }

                @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder.WithReason.WithOmissibleCode, com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder
                /* bridge */ /* synthetic */ int remainingLengthWithoutProperties(@NotNull MqttMessage.WithUserProperties withUserProperties) {
                    return remainingLengthWithoutProperties((MqttMessageWithUserProperties.WithReason.WithCode.WithId) withUserProperties);
                }

                @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder.WithReason.WithOmissibleCode, com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder
                protected /* bridge */ /* synthetic */ void encode(@NotNull MqttMessage.WithUserProperties withUserProperties, @NotNull ByteBuf byteBuf, int i10, int i11, int i12) {
                    super.encode((MqttMessageWithUserProperties.WithReason.WithCode.WithId) withUserProperties, byteBuf, i10, i11, i12);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder.WithReason.WithOmissibleCode
                public void encodeAdditionalVariableHeader(@NotNull M m10, @NotNull ByteBuf byteBuf) {
                    byteBuf.writeShort(m10.getPacketIdentifier());
                }

                @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder.WithReason.WithOmissibleCode, com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder.WithReason, com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder
                /* bridge */ /* synthetic */ int propertyLength(@NotNull MqttMessage.WithUserProperties withUserProperties, int i10, int i11) {
                    return super.propertyLength((MqttMessageWithUserProperties.WithReason.WithCode.WithId) withUserProperties, i10, i11);
                }
            }

            WithOmissibleCode() {
            }

            private void encodeFixedHeader(@NotNull ByteBuf byteBuf, int i10) {
                byteBuf.writeByte(getFixedHeader());
                MqttVariableByteInteger.encode(i10, byteBuf);
            }

            private void encodeVariableHeader(@NotNull M m10, @NotNull ByteBuf byteBuf, int i10, int i11) {
                encodeAdditionalVariableHeader(m10, byteBuf);
                Mqtt5ReasonCode reasonCode = m10.getReasonCode();
                if (i10 == 0) {
                    if (reasonCode != getDefaultReasonCode()) {
                        byteBuf.writeByte(reasonCode.getCode());
                    }
                } else {
                    byteBuf.writeByte(reasonCode.getCode());
                    MqttVariableByteInteger.encode(i10, byteBuf);
                    encodeAdditionalProperties(m10, byteBuf);
                    encodeOmissibleProperties(m10, byteBuf, i11);
                }
            }

            int additionalPropertyLength(@NotNull M m10) {
                return 0;
            }

            int additionalRemainingLength(@NotNull M m10) {
                return 0;
            }

            @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder.WithReason, com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder, com.hivemq.client.internal.mqtt.codec.encoder.MqttMessageEncoder
            @NotNull
            protected /* bridge */ /* synthetic */ ByteBuf encode(@NotNull MqttMessage mqttMessage, @NotNull MqttEncoderContext mqttEncoderContext) {
                return super.encode((MqttMessageWithUserProperties.WithReason.WithCode) mqttMessage, mqttEncoderContext);
            }

            void encodeAdditionalProperties(@NotNull M m10, @NotNull ByteBuf byteBuf) {
            }

            void encodeAdditionalVariableHeader(@NotNull M m10, @NotNull ByteBuf byteBuf) {
            }

            @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder.WithReason, com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder
            /* bridge */ /* synthetic */ void encodeOmissibleProperties(@NotNull MqttMessage.WithUserProperties withUserProperties, @NotNull ByteBuf byteBuf, int i10) {
                super.encodeOmissibleProperties((MqttMessageWithUserProperties.WithReason.WithCode) withUserProperties, byteBuf, i10);
            }

            @NotNull
            abstract R getDefaultReasonCode();

            abstract int getFixedHeader();

            @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder.WithReason, com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder
            /* bridge */ /* synthetic */ int omissiblePropertyLength(@NotNull MqttMessage.WithUserProperties withUserProperties) {
                return omissiblePropertyLength((MqttMessageWithUserProperties.WithReason.WithCode) withUserProperties);
            }

            @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder.WithReason, com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder
            /* bridge */ /* synthetic */ int propertyLength(@NotNull MqttMessage.WithUserProperties withUserProperties, int i10, int i11) {
                return super.propertyLength((MqttMessageWithUserProperties.WithReason.WithCode) withUserProperties, i10, i11);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder
            public final int propertyLengthWithHeader(@NotNull M m10, int i10) {
                return i10 == 0 ? m10.getReasonCode() == getDefaultReasonCode() ? -1 : 0 : super.propertyLengthWithHeader(m10, i10);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder
            public final int remainingLengthWithoutProperties(@NotNull M m10) {
                return additionalRemainingLength(m10) + 1;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder
            public void encode(@NotNull M m10, @NotNull ByteBuf byteBuf, int i10, int i11, int i12) {
                encodeFixedHeader(byteBuf, i10);
                encodeVariableHeader(m10, byteBuf, i11, i12);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder
            public final int propertyLength(@NotNull M m10) {
                return omissiblePropertyLength(m10) + additionalPropertyLength(m10);
            }
        }

        WithReason() {
        }

        private int reasonStringLength(@NotNull M m10) {
            return Mqtt5MessageEncoderUtil.nullablePropertyEncodedLength(m10.getRawReasonString());
        }

        @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder, com.hivemq.client.internal.mqtt.codec.encoder.MqttMessageEncoder
        @NotNull
        protected /* bridge */ /* synthetic */ ByteBuf encode(@NotNull MqttMessage mqttMessage, @NotNull MqttEncoderContext mqttEncoderContext) {
            return super.encode((MqttMessageWithUserProperties.WithReason) mqttMessage, mqttEncoderContext);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder
        public void encodeOmissibleProperties(@NotNull M m10, @NotNull ByteBuf byteBuf, int i10) {
            if (i10 == 0) {
                Mqtt5MessageEncoderUtil.encodeNullableProperty(31, m10.getRawReasonString(), byteBuf);
            }
            if (i10 <= 1) {
                m10.getUserProperties().encode(byteBuf);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder
        public final int omissiblePropertyLength(@NotNull M m10) {
            return m10.getUserProperties().encodedLength() + reasonStringLength(m10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder
        public int propertyLength(@NotNull M m10, int i10, int i11) {
            int iReasonStringLength;
            if (i11 == 0) {
                return i10;
            }
            if (i11 == 1) {
                iReasonStringLength = reasonStringLength(m10);
            } else {
                if (i11 != 2) {
                    return -1;
                }
                iReasonStringLength = m10.getUserProperties().encodedLength();
            }
            return i10 - iReasonStringLength;
        }
    }

    Mqtt5MessageWithUserPropertiesEncoder() {
    }

    private int remainingLength(@NotNull M m10, int i10, int i11) {
        return i10 + propertyLengthWithHeader(m10, i11);
    }

    abstract void encode(@NotNull M m10, @NotNull ByteBuf byteBuf, int i10, int i11, int i12);

    void encodeOmissibleProperties(@NotNull M m10, @NotNull ByteBuf byteBuf, int i10) {
        if (i10 == 0) {
            m10.getUserProperties().encode(byteBuf);
        }
    }

    int omissiblePropertyLength(@NotNull M m10) {
        return m10.getUserProperties().encodedLength();
    }

    abstract int propertyLength(@NotNull M m10);

    int propertyLength(@NotNull M m10, int i10, int i11) {
        if (i11 == 0) {
            return i10;
        }
        if (i11 != 1) {
            return -1;
        }
        return i10 - m10.getUserProperties().encodedLength();
    }

    int propertyLengthWithHeader(@NotNull M m10, int i10) {
        return MqttMessageEncoderUtil.encodedLengthWithHeader(i10);
    }

    abstract int remainingLengthWithoutProperties(@NotNull M m10);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.hivemq.client.internal.mqtt.codec.encoder.MqttMessageEncoder
    @NotNull
    public ByteBuf encode(@NotNull M m10, @NotNull MqttEncoderContext mqttEncoderContext) {
        int iPropertyLength = propertyLength(m10);
        int iRemainingLengthWithoutProperties = remainingLengthWithoutProperties(m10);
        int iRemainingLength = remainingLength(m10, iRemainingLengthWithoutProperties, iPropertyLength);
        int iPropertyLength2 = iPropertyLength;
        int iRemainingLength2 = iRemainingLength;
        int iEncodedPacketLength = MqttMessageEncoderUtil.encodedPacketLength(iRemainingLength);
        int i10 = 0;
        while (iEncodedPacketLength > mqttEncoderContext.getMaximumPacketSize()) {
            i10++;
            iPropertyLength2 = propertyLength(m10, iPropertyLength2, i10);
            if (iPropertyLength2 < 0) {
                throw MqttMessageEncoderUtil.maximumPacketSizeExceeded(m10, iEncodedPacketLength, mqttEncoderContext.getMaximumPacketSize());
            }
            iRemainingLength2 = remainingLength(m10, iRemainingLengthWithoutProperties, iPropertyLength2);
            iEncodedPacketLength = MqttMessageEncoderUtil.encodedPacketLength(iRemainingLength2);
        }
        return encode(m10, mqttEncoderContext, iEncodedPacketLength, iRemainingLength2, iPropertyLength2, i10);
    }

    @NotNull
    ByteBuf encode(@NotNull M m10, @NotNull MqttEncoderContext mqttEncoderContext, int i10, int i11, int i12, int i13) {
        ByteBuf byteBufIoBuffer = mqttEncoderContext.getAllocator().ioBuffer(i10, i10);
        encode(m10, byteBufIoBuffer, i11, i12, i13);
        return byteBufIoBuffer;
    }
}