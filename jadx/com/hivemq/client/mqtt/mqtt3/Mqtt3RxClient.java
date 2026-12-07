package com.hivemq.client.mqtt.mqtt3;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.MqttGlobalPublishFilter;
import com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3Connect;
import com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectBuilder;
import com.hivemq.client.mqtt.mqtt3.message.connect.connack.Mqtt3ConnAck;
import com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3Publish;
import com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3PublishResult;
import com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3Subscribe;
import com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3SubscribeBuilder;
import com.hivemq.client.mqtt.mqtt3.message.subscribe.suback.Mqtt3SubAck;
import com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3Unsubscribe;
import com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilder;
import com.hivemq.client.rx.FlowableWithSingle;
import io.reactivex.c;
import io.reactivex.k0;
import io.reactivex.l;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt3RxClient extends Mqtt3Client {
    @CheckReturnValue
    @NotNull
    k0<Mqtt3ConnAck> connect();

    @CheckReturnValue
    @NotNull
    k0<Mqtt3ConnAck> connect(@NotNull Mqtt3Connect mqtt3Connect);

    @CheckReturnValue
    Mqtt3ConnectBuilder.Nested<k0<Mqtt3ConnAck>> connectWith();

    @CheckReturnValue
    @NotNull
    c disconnect();

    @CheckReturnValue
    @NotNull
    l<Mqtt3PublishResult> publish(@NotNull l<Mqtt3Publish> lVar);

    @CheckReturnValue
    @NotNull
    l<Mqtt3Publish> publishes(@NotNull MqttGlobalPublishFilter mqttGlobalPublishFilter);

    @CheckReturnValue
    @NotNull
    l<Mqtt3Publish> publishes(@NotNull MqttGlobalPublishFilter mqttGlobalPublishFilter, boolean z10);

    @CheckReturnValue
    @NotNull
    k0<Mqtt3SubAck> subscribe(@NotNull Mqtt3Subscribe mqtt3Subscribe);

    @CheckReturnValue
    @NotNull
    FlowableWithSingle<Mqtt3Publish, Mqtt3SubAck> subscribePublishes(@NotNull Mqtt3Subscribe mqtt3Subscribe);

    @CheckReturnValue
    @NotNull
    FlowableWithSingle<Mqtt3Publish, Mqtt3SubAck> subscribePublishes(@NotNull Mqtt3Subscribe mqtt3Subscribe, boolean z10);

    @CheckReturnValue
    Mqtt3SubscribeBuilder.Publishes.Start<FlowableWithSingle<Mqtt3Publish, Mqtt3SubAck>> subscribePublishesWith();

    @NotNull
    @Deprecated
    FlowableWithSingle<Mqtt3Publish, Mqtt3SubAck> subscribeStream(@NotNull Mqtt3Subscribe mqtt3Subscribe);

    @Deprecated
    Mqtt3SubscribeBuilder.Nested.Start<FlowableWithSingle<Mqtt3Publish, Mqtt3SubAck>> subscribeStreamWith();

    @CheckReturnValue
    Mqtt3SubscribeBuilder.Nested.Start<k0<Mqtt3SubAck>> subscribeWith();

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3Client
    @CheckReturnValue
    @NotNull
    default Mqtt3RxClient toRx() {
        return this;
    }

    @CheckReturnValue
    @NotNull
    c unsubscribe(@NotNull Mqtt3Unsubscribe mqtt3Unsubscribe);

    @CheckReturnValue
    Mqtt3UnsubscribeBuilder.Nested.Start<c> unsubscribeWith();
}