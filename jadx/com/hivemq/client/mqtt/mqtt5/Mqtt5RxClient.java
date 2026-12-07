package com.hivemq.client.mqtt.mqtt5;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.MqttGlobalPublishFilter;
import com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5Connect;
import com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilder;
import com.hivemq.client.mqtt.mqtt5.message.connect.connack.Mqtt5ConnAck;
import com.hivemq.client.mqtt.mqtt5.message.disconnect.Mqtt5Disconnect;
import com.hivemq.client.mqtt.mqtt5.message.disconnect.Mqtt5DisconnectBuilder;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishResult;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5Subscribe;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscribeBuilder;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.suback.Mqtt5SubAck;
import com.hivemq.client.mqtt.mqtt5.message.unsubscribe.Mqtt5Unsubscribe;
import com.hivemq.client.mqtt.mqtt5.message.unsubscribe.Mqtt5UnsubscribeBuilder;
import com.hivemq.client.mqtt.mqtt5.message.unsubscribe.unsuback.Mqtt5UnsubAck;
import com.hivemq.client.rx.FlowableWithSingle;
import io.reactivex.c;
import io.reactivex.k0;
import io.reactivex.l;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5RxClient extends Mqtt5Client {
    @CheckReturnValue
    @NotNull
    k0<Mqtt5ConnAck> connect();

    @CheckReturnValue
    @NotNull
    k0<Mqtt5ConnAck> connect(@NotNull Mqtt5Connect mqtt5Connect);

    @CheckReturnValue
    Mqtt5ConnectBuilder.Nested<k0<Mqtt5ConnAck>> connectWith();

    @CheckReturnValue
    @NotNull
    c disconnect();

    @CheckReturnValue
    @NotNull
    c disconnect(@NotNull Mqtt5Disconnect mqtt5Disconnect);

    @CheckReturnValue
    Mqtt5DisconnectBuilder.Nested<c> disconnectWith();

    @CheckReturnValue
    @NotNull
    l<Mqtt5PublishResult> publish(@NotNull l<Mqtt5Publish> lVar);

    @CheckReturnValue
    @NotNull
    l<Mqtt5Publish> publishes(@NotNull MqttGlobalPublishFilter mqttGlobalPublishFilter);

    @CheckReturnValue
    @NotNull
    l<Mqtt5Publish> publishes(@NotNull MqttGlobalPublishFilter mqttGlobalPublishFilter, boolean z10);

    @CheckReturnValue
    @NotNull
    c reauth();

    @CheckReturnValue
    @NotNull
    k0<Mqtt5SubAck> subscribe(@NotNull Mqtt5Subscribe mqtt5Subscribe);

    @CheckReturnValue
    @NotNull
    FlowableWithSingle<Mqtt5Publish, Mqtt5SubAck> subscribePublishes(@NotNull Mqtt5Subscribe mqtt5Subscribe);

    @CheckReturnValue
    @NotNull
    FlowableWithSingle<Mqtt5Publish, Mqtt5SubAck> subscribePublishes(@NotNull Mqtt5Subscribe mqtt5Subscribe, boolean z10);

    @CheckReturnValue
    Mqtt5SubscribeBuilder.Publishes.Start<FlowableWithSingle<Mqtt5Publish, Mqtt5SubAck>> subscribePublishesWith();

    @NotNull
    @Deprecated
    FlowableWithSingle<Mqtt5Publish, Mqtt5SubAck> subscribeStream(@NotNull Mqtt5Subscribe mqtt5Subscribe);

    @Deprecated
    Mqtt5SubscribeBuilder.Nested.Start<FlowableWithSingle<Mqtt5Publish, Mqtt5SubAck>> subscribeStreamWith();

    @CheckReturnValue
    Mqtt5SubscribeBuilder.Nested.Start<k0<Mqtt5SubAck>> subscribeWith();

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5Client
    @CheckReturnValue
    @NotNull
    default Mqtt5RxClient toRx() {
        return this;
    }

    @CheckReturnValue
    @NotNull
    k0<Mqtt5UnsubAck> unsubscribe(@NotNull Mqtt5Unsubscribe mqtt5Unsubscribe);

    @CheckReturnValue
    Mqtt5UnsubscribeBuilder.Nested.Start<k0<Mqtt5UnsubAck>> unsubscribeWith();
}