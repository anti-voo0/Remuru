package com.hivemq.client.internal.mqtt.message.publish;

import androidx.compose.foundation.layout.bc;
import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.mqtt.datatypes.MqttTopicImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttUtf8StringImpl;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublishBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PayloadFormatIndicator;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5WillPublish;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class MqttWillPublish extends MqttPublish implements Mqtt5WillPublish {
    private final long delayInterval;

    public MqttWillPublish(@NotNull MqttTopicImpl mqttTopicImpl, @Nullable ByteBuffer byteBuffer, @NotNull MqttQos mqttQos, boolean z10, long j10, @Nullable Mqtt5PayloadFormatIndicator mqtt5PayloadFormatIndicator, @Nullable MqttUtf8StringImpl mqttUtf8StringImpl, @Nullable MqttTopicImpl mqttTopicImpl2, @Nullable ByteBuffer byteBuffer2, @NotNull MqttUserPropertiesImpl mqttUserPropertiesImpl, long j11) {
        super(mqttTopicImpl, byteBuffer, mqttQos, z10, j10, mqtt5PayloadFormatIndicator, mqttUtf8StringImpl, mqttTopicImpl2, byteBuffer2, mqttUserPropertiesImpl, null);
        this.delayInterval = j11;
    }

    @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublish, com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish
    @NotNull
    public MqttWillPublish asWill() {
        return this;
    }

    @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublish
    protected boolean canEqual(@Nullable Object obj) {
        return obj instanceof MqttWillPublish;
    }

    @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublish
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MqttWillPublish) && super.equals(obj) && this.delayInterval == ((MqttWillPublish) obj).delayInterval;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5WillPublish
    public long getDelayInterval() {
        return this.delayInterval;
    }

    @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublish
    public int hashCode() {
        return Long.hashCode(this.delayInterval) + (super.hashCode() * 31);
    }

    @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublish, com.hivemq.client.internal.mqtt.message.MqttMessageWithUserProperties
    @NotNull
    protected String toAttributeString() {
        return super.toAttributeString() + ", delayInterval=" + this.delayInterval;
    }

    @Override // com.hivemq.client.internal.mqtt.message.publish.MqttPublish
    @NotNull
    public String toString() {
        return bc.a(new StringBuilder("MqttWillPublish{"), toAttributeString(), '}');
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5WillPublish
    public MqttPublishBuilder.WillDefault extendAsWill() {
        return new MqttPublishBuilder.WillDefault(this);
    }
}