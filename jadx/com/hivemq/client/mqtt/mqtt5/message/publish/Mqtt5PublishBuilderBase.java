package com.hivemq.client.mqtt.mqtt5.message.publish;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import com.hivemq.client.mqtt.datatypes.MqttTopic;
import com.hivemq.client.mqtt.datatypes.MqttTopicBuilder;
import com.hivemq.client.mqtt.datatypes.MqttUtf8String;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperties;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilder;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilderBase.Complete;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5PublishBuilderBase<C extends Complete<C>> {

    @DoNotImplement
    public interface Complete<C extends Complete<C>> extends Mqtt5PublishBuilderBase<C> {
        @CheckReturnValue
        @NotNull
        C contentType(@Nullable MqttUtf8String mqttUtf8String);

        @CheckReturnValue
        @NotNull
        C contentType(@Nullable String str);

        @CheckReturnValue
        @NotNull
        C correlationData(@Nullable ByteBuffer byteBuffer);

        @CheckReturnValue
        @NotNull
        C correlationData(byte[] bArr);

        @CheckReturnValue
        @NotNull
        C messageExpiryInterval(long j10);

        @CheckReturnValue
        @NotNull
        C noMessageExpiry();

        @CheckReturnValue
        @NotNull
        C payload(@Nullable ByteBuffer byteBuffer);

        @CheckReturnValue
        @NotNull
        C payload(byte[] bArr);

        @CheckReturnValue
        @NotNull
        C payloadFormatIndicator(@Nullable Mqtt5PayloadFormatIndicator mqtt5PayloadFormatIndicator);

        @CheckReturnValue
        @NotNull
        C qos(@NotNull MqttQos mqttQos);

        @CheckReturnValue
        MqttTopicBuilder.Nested<? extends C> responseTopic();

        @CheckReturnValue
        @NotNull
        C responseTopic(@Nullable MqttTopic mqttTopic);

        @CheckReturnValue
        @NotNull
        C responseTopic(@Nullable String str);

        @CheckReturnValue
        @NotNull
        C retain(boolean z10);

        @CheckReturnValue
        Mqtt5UserPropertiesBuilder.Nested<? extends C> userProperties();

        @CheckReturnValue
        @NotNull
        C userProperties(@NotNull Mqtt5UserProperties mqtt5UserProperties);
    }

    @DoNotImplement
    public interface WillBase<C extends Complete<C>> extends Mqtt5PublishBuilderBase<C> {

        @DoNotImplement
        public interface Complete<C extends Complete<C>> extends Complete<C>, WillBase<C> {
            @CheckReturnValue
            @NotNull
            C delayInterval(long j10);
        }
    }

    @CheckReturnValue
    MqttTopicBuilder.Nested<? extends C> topic();

    @CheckReturnValue
    @NotNull
    C topic(@NotNull MqttTopic mqttTopic);

    @CheckReturnValue
    @NotNull
    C topic(@NotNull String str);
}