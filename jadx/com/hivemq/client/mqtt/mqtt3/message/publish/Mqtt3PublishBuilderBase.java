package com.hivemq.client.mqtt.mqtt3.message.publish;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import com.hivemq.client.mqtt.datatypes.MqttTopic;
import com.hivemq.client.mqtt.datatypes.MqttTopicBuilder;
import com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishBuilderBase.Complete;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt3PublishBuilderBase<C extends Complete<C>> {

    @DoNotImplement
    public interface Complete<C extends Complete<C>> extends Mqtt3PublishBuilderBase<C> {
        @CheckReturnValue
        @NotNull
        C payload(@Nullable ByteBuffer byteBuffer);

        @CheckReturnValue
        @NotNull
        C payload(byte[] bArr);

        @CheckReturnValue
        @NotNull
        C qos(@NotNull MqttQos mqttQos);

        @CheckReturnValue
        @NotNull
        C retain(boolean z10);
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