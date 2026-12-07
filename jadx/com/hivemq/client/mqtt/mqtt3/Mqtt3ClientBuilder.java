package com.hivemq.client.mqtt.mqtt3;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.MqttClientBuilderBase;
import com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuth;
import com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuthBuilder;
import com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3Publish;
import com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3WillPublishBuilder;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt3ClientBuilder extends MqttClientBuilderBase<Mqtt3ClientBuilder> {
    @CheckReturnValue
    @NotNull
    Mqtt3Client build();

    @CheckReturnValue
    @NotNull
    Mqtt3AsyncClient buildAsync();

    @CheckReturnValue
    @NotNull
    Mqtt3BlockingClient buildBlocking();

    @CheckReturnValue
    @NotNull
    Mqtt3RxClient buildRx();

    @CheckReturnValue
    @NotNull
    Mqtt3ClientBuilder simpleAuth(@Nullable Mqtt3SimpleAuth mqtt3SimpleAuth);

    @CheckReturnValue
    Mqtt3SimpleAuthBuilder.Nested<? extends Mqtt3ClientBuilder> simpleAuth();

    @CheckReturnValue
    @NotNull
    Mqtt3ClientBuilder willPublish(@Nullable Mqtt3Publish mqtt3Publish);

    @CheckReturnValue
    Mqtt3WillPublishBuilder.Nested<? extends Mqtt3ClientBuilder> willPublish();
}