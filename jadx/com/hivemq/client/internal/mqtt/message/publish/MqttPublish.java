package com.hivemq.client.internal.mqtt.message.publish;

import androidx.compose.animation.y2;
import androidx.compose.foundation.h4;
import androidx.compose.foundation.layout.bc;
import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.checkpoint.Confirmable;
import com.hivemq.client.internal.mqtt.datatypes.MqttTopicImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttUtf8StringImpl;
import com.hivemq.client.internal.mqtt.handler.publish.outgoing.MqttTopicAliasMapping;
import com.hivemq.client.internal.mqtt.message.MqttMessageWithUserProperties;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublishBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.ByteBufferUtil;
import com.hivemq.client.internal.util.StringUtil;
import com.hivemq.client.internal.util.collections.ImmutableIntList;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import com.hivemq.client.mqtt.datatypes.MqttTopic;
import com.hivemq.client.mqtt.datatypes.MqttUtf8String;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperties;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PayloadFormatIndicator;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalLong;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class MqttPublish extends MqttMessageWithUserProperties implements Mqtt5Publish {
    public static final long NO_MESSAGE_EXPIRY = Long.MAX_VALUE;

    @Nullable
    private final Confirmable confirmable;

    @Nullable
    private final MqttUtf8StringImpl contentType;

    @Nullable
    private final ByteBuffer correlationData;
    private final long messageExpiryInterval;

    @Nullable
    private final ByteBuffer payload;

    @Nullable
    private final Mqtt5PayloadFormatIndicator payloadFormatIndicator;

    @NotNull
    private final MqttQos qos;

    @Nullable
    private final MqttTopicImpl responseTopic;
    private final boolean retain;

    @NotNull
    private final MqttTopicImpl topic;

    public MqttPublish(@NotNull MqttTopicImpl mqttTopicImpl, @Nullable ByteBuffer byteBuffer, @NotNull MqttQos mqttQos, boolean z10, long j10, @Nullable Mqtt5PayloadFormatIndicator mqtt5PayloadFormatIndicator, @Nullable MqttUtf8StringImpl mqttUtf8StringImpl, @Nullable MqttTopicImpl mqttTopicImpl2, @Nullable ByteBuffer byteBuffer2, @NotNull MqttUserPropertiesImpl mqttUserPropertiesImpl, @Nullable Confirmable confirmable) {
        super(mqttUserPropertiesImpl);
        this.topic = mqttTopicImpl;
        this.payload = byteBuffer;
        this.qos = mqttQos;
        this.retain = z10;
        this.messageExpiryInterval = j10;
        this.payloadFormatIndicator = mqtt5PayloadFormatIndicator;
        this.contentType = mqttUtf8StringImpl;
        this.responseTopic = mqttTopicImpl2;
        this.correlationData = byteBuffer2;
        this.confirmable = confirmable;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish
    public void acknowledge() {
        Confirmable confirmable = this.confirmable;
        if (confirmable == null) {
            throw new UnsupportedOperationException("A publish must not be acknowledged if manual acknowledgement is not enabled");
        }
        if (!confirmable.confirm()) {
            throw new IllegalStateException("A publish must not be acknowledged more than once");
        }
    }

    protected boolean canEqual(@Nullable Object obj) {
        return obj instanceof MqttPublish;
    }

    @NotNull
    public MqttStatefulPublish createStateful(int i10, boolean z10, int i11, @NotNull ImmutableIntList immutableIntList) {
        return new MqttStatefulPublish(this, i10, z10, i11, immutableIntList);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MqttPublish)) {
            return false;
        }
        MqttPublish mqttPublish = (MqttPublish) obj;
        return mqttPublish.canEqual(this) && partialEquals(mqttPublish) && this.topic.equals(mqttPublish.topic) && Objects.equals(this.payload, mqttPublish.payload) && this.qos == mqttPublish.qos && this.retain == mqttPublish.retain && this.messageExpiryInterval == mqttPublish.messageExpiryInterval && this.payloadFormatIndicator == mqttPublish.payloadFormatIndicator && Objects.equals(this.contentType, mqttPublish.contentType) && Objects.equals(this.responseTopic, mqttPublish.responseTopic) && Objects.equals(this.correlationData, mqttPublish.correlationData);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish
    @NotNull
    public Optional<MqttUtf8String> getContentType() {
        return Optional.ofNullable(this.contentType);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish
    @NotNull
    public Optional<ByteBuffer> getCorrelationData() {
        return ByteBufferUtil.optionalReadOnly(this.correlationData);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish
    @NotNull
    public OptionalLong getMessageExpiryInterval() {
        long j10 = this.messageExpiryInterval;
        return j10 == Long.MAX_VALUE ? OptionalLong.empty() : OptionalLong.of(j10);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish
    @NotNull
    public Optional<ByteBuffer> getPayload() {
        return ByteBufferUtil.optionalReadOnly(this.payload);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish
    public byte[] getPayloadAsBytes() {
        return ByteBufferUtil.copyBytes(this.payload);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish
    @NotNull
    public Optional<Mqtt5PayloadFormatIndicator> getPayloadFormatIndicator() {
        return Optional.ofNullable(this.payloadFormatIndicator);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish
    @NotNull
    public MqttQos getQos() {
        return this.qos;
    }

    @Nullable
    public MqttUtf8StringImpl getRawContentType() {
        return this.contentType;
    }

    @Nullable
    public ByteBuffer getRawCorrelationData() {
        return this.correlationData;
    }

    public long getRawMessageExpiryInterval() {
        return this.messageExpiryInterval;
    }

    @Nullable
    public ByteBuffer getRawPayload() {
        return this.payload;
    }

    @Nullable
    public Mqtt5PayloadFormatIndicator getRawPayloadFormatIndicator() {
        return this.payloadFormatIndicator;
    }

    @Nullable
    public MqttTopicImpl getRawResponseTopic() {
        return this.responseTopic;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish
    @NotNull
    public Optional<MqttTopic> getResponseTopic() {
        return Optional.ofNullable(this.responseTopic);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish
    @NotNull
    public /* bridge */ /* synthetic */ Mqtt5UserProperties getUserProperties() {
        return super.getUserProperties();
    }

    public int hashCode() {
        return Objects.hashCode(this.correlationData) + ((Objects.hashCode(this.responseTopic) + ((Objects.hashCode(this.contentType) + ((Objects.hashCode(this.payloadFormatIndicator) + h4.a(this.messageExpiryInterval, y2.a(this.retain, (this.qos.hashCode() + ((Objects.hashCode(this.payload) + ((this.topic.hashCode() + (partialHashCode() * 31)) * 31)) * 31)) * 31, 31), 31)) * 31)) * 31)) * 31);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish
    public boolean isRetain() {
        return this.retain;
    }

    @Override // com.hivemq.client.internal.mqtt.message.MqttMessageWithUserProperties
    @NotNull
    protected String toAttributeString() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        StringBuilder sb2 = new StringBuilder("topic=");
        sb2.append(this.topic);
        String str6 = "";
        if (this.payload == null) {
            str = "";
        } else {
            str = ", payload=" + this.payload.remaining() + "byte";
        }
        sb2.append(str);
        sb2.append(", qos=");
        sb2.append(this.qos);
        sb2.append(", retain=");
        sb2.append(this.retain);
        if (this.messageExpiryInterval == Long.MAX_VALUE) {
            str2 = "";
        } else {
            str2 = ", messageExpiryInterval=" + this.messageExpiryInterval;
        }
        sb2.append(str2);
        if (this.payloadFormatIndicator == null) {
            str3 = "";
        } else {
            str3 = ", payloadFormatIndicator=" + this.payloadFormatIndicator;
        }
        sb2.append(str3);
        if (this.contentType == null) {
            str4 = "";
        } else {
            str4 = ", contentType=" + this.contentType;
        }
        sb2.append(str4);
        if (this.responseTopic == null) {
            str5 = "";
        } else {
            str5 = ", responseTopic=" + this.responseTopic;
        }
        sb2.append(str5);
        if (this.correlationData != null) {
            str6 = ", correlationData=" + this.correlationData.remaining() + "byte";
        }
        sb2.append(str6);
        sb2.append(StringUtil.prepend(", ", super.toAttributeString()));
        return sb2.toString();
    }

    @NotNull
    public String toString() {
        return bc.a(new StringBuilder("MqttPublish{"), toAttributeString(), '}');
    }

    @NotNull
    public MqttPublish withConfirmable(@NotNull Confirmable confirmable) {
        return new MqttPublish(this.topic, this.payload, this.qos, this.retain, this.messageExpiryInterval, this.payloadFormatIndicator, this.contentType, this.responseTopic, this.correlationData, getUserProperties(), confirmable);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish
    @NotNull
    public MqttWillPublish asWill() {
        return new MqttPublishBuilder.WillDefault(this).build();
    }

    @NotNull
    public MqttStatefulPublish createStateful(int i10, boolean z10, @Nullable MqttTopicAliasMapping mqttTopicAliasMapping) {
        return createStateful(i10, z10, mqttTopicAliasMapping == null ? 0 : mqttTopicAliasMapping.onPublish(this.topic), MqttStatefulPublish.DEFAULT_NO_SUBSCRIPTION_IDENTIFIERS);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish
    public MqttPublishBuilder.Default extend() {
        return new MqttPublishBuilder.Default(this);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish
    @NotNull
    public MqttTopicImpl getTopic() {
        return this.topic;
    }
}