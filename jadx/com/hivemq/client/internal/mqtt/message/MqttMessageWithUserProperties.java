package com.hivemq.client.internal.mqtt.message;

import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttUtf8StringImpl;
import com.hivemq.client.internal.mqtt.message.MqttMessage;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.StringUtil;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.datatypes.MqttUtf8String;
import com.hivemq.client.mqtt.mqtt5.message.Mqtt5ReasonCode;
import java.util.Objects;
import java.util.Optional;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MqttMessageWithUserProperties implements MqttMessage.WithUserProperties {

    @NotNull
    private final MqttUserPropertiesImpl userProperties;

    public static abstract class WithReason extends MqttMessageWithUserProperties {

        @Nullable
        private final MqttUtf8StringImpl reasonString;

        public static abstract class WithCode<R extends Mqtt5ReasonCode> extends WithReason {

            @NotNull
            private final R reasonCode;

            public static abstract class WithId<R extends Mqtt5ReasonCode> extends WithCode<R> implements MqttMessage.WithId {
                private final int packetIdentifier;

                protected WithId(int i10, @NotNull R r10, @Nullable MqttUtf8StringImpl mqttUtf8StringImpl, @NotNull MqttUserPropertiesImpl mqttUserPropertiesImpl) {
                    super(r10, mqttUtf8StringImpl, mqttUserPropertiesImpl);
                    this.packetIdentifier = i10;
                }

                @Override // com.hivemq.client.internal.mqtt.message.MqttMessage.WithId
                public int getPacketIdentifier() {
                    return this.packetIdentifier;
                }

                @Override // com.hivemq.client.internal.mqtt.message.MqttMessageWithUserProperties.WithReason, com.hivemq.client.internal.mqtt.message.MqttMessageWithUserProperties
                @NotNull
                protected String toAttributeString() {
                    return "packetIdentifier=" + this.packetIdentifier + StringUtil.prepend(", ", super.toAttributeString());
                }
            }

            protected WithCode(@NotNull R r10, @Nullable MqttUtf8StringImpl mqttUtf8StringImpl, @NotNull MqttUserPropertiesImpl mqttUserPropertiesImpl) {
                super(mqttUtf8StringImpl, mqttUserPropertiesImpl);
                this.reasonCode = r10;
            }

            @NotNull
            public R getReasonCode() {
                return this.reasonCode;
            }

            protected boolean partialEquals(@NotNull WithCode<R> withCode) {
                return super.partialEquals((WithReason) withCode) && this.reasonCode.equals(withCode.reasonCode);
            }

            @Override // com.hivemq.client.internal.mqtt.message.MqttMessageWithUserProperties.WithReason, com.hivemq.client.internal.mqtt.message.MqttMessageWithUserProperties
            protected int partialHashCode() {
                return this.reasonCode.hashCode() + (super.partialHashCode() * 31);
            }
        }

        public static abstract class WithCodesAndId<R extends Mqtt5ReasonCode> extends WithReason implements MqttMessage.WithId {
            private final int packetIdentifier;

            @NotNull
            private final ImmutableList<R> reasonCodes;

            protected WithCodesAndId(int i10, @NotNull ImmutableList<R> immutableList, @Nullable MqttUtf8StringImpl mqttUtf8StringImpl, @NotNull MqttUserPropertiesImpl mqttUserPropertiesImpl) {
                super(mqttUtf8StringImpl, mqttUserPropertiesImpl);
                this.packetIdentifier = i10;
                this.reasonCodes = immutableList;
            }

            @Override // com.hivemq.client.internal.mqtt.message.MqttMessage.WithId
            public int getPacketIdentifier() {
                return this.packetIdentifier;
            }

            @NotNull
            public ImmutableList<R> getReasonCodes() {
                return this.reasonCodes;
            }

            protected boolean partialEquals(@NotNull WithCodesAndId<R> withCodesAndId) {
                return super.partialEquals((WithReason) withCodesAndId) && this.reasonCodes.equals(withCodesAndId.reasonCodes);
            }

            @Override // com.hivemq.client.internal.mqtt.message.MqttMessageWithUserProperties.WithReason, com.hivemq.client.internal.mqtt.message.MqttMessageWithUserProperties
            protected int partialHashCode() {
                return this.reasonCodes.hashCode() + (super.partialHashCode() * 31);
            }

            @Override // com.hivemq.client.internal.mqtt.message.MqttMessageWithUserProperties.WithReason, com.hivemq.client.internal.mqtt.message.MqttMessageWithUserProperties
            @NotNull
            protected String toAttributeString() {
                return "packetIdentifier=" + this.packetIdentifier + StringUtil.prepend(", ", super.toAttributeString());
            }
        }

        WithReason(@Nullable MqttUtf8StringImpl mqttUtf8StringImpl, @NotNull MqttUserPropertiesImpl mqttUserPropertiesImpl) {
            super(mqttUserPropertiesImpl);
            this.reasonString = mqttUtf8StringImpl;
        }

        @Nullable
        public MqttUtf8StringImpl getRawReasonString() {
            return this.reasonString;
        }

        @NotNull
        public Optional<MqttUtf8String> getReasonString() {
            return Optional.ofNullable(this.reasonString);
        }

        protected boolean partialEquals(@NotNull WithReason withReason) {
            return super.partialEquals((MqttMessageWithUserProperties) withReason) && Objects.equals(this.reasonString, withReason.reasonString);
        }

        @Override // com.hivemq.client.internal.mqtt.message.MqttMessageWithUserProperties
        protected int partialHashCode() {
            return Objects.hashCode(this.reasonString) + (super.partialHashCode() * 31);
        }

        @Override // com.hivemq.client.internal.mqtt.message.MqttMessageWithUserProperties
        @NotNull
        protected String toAttributeString() {
            if (this.reasonString == null) {
                return super.toAttributeString();
            }
            return "reasonString=" + this.reasonString + StringUtil.prepend(", ", super.toAttributeString());
        }
    }

    protected MqttMessageWithUserProperties(@NotNull MqttUserPropertiesImpl mqttUserPropertiesImpl) {
        this.userProperties = mqttUserPropertiesImpl;
    }

    @Override // com.hivemq.client.internal.mqtt.message.MqttMessage.WithUserProperties
    @NotNull
    public MqttUserPropertiesImpl getUserProperties() {
        return this.userProperties;
    }

    protected boolean partialEquals(@NotNull MqttMessageWithUserProperties mqttMessageWithUserProperties) {
        return this.userProperties.equals(mqttMessageWithUserProperties.userProperties);
    }

    protected int partialHashCode() {
        return this.userProperties.hashCode();
    }

    @NotNull
    protected String toAttributeString() {
        if (this.userProperties.asList().isEmpty()) {
            return "";
        }
        return "userProperties=" + this.userProperties;
    }
}