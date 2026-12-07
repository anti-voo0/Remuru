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
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishBuilder;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishResult;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5Subscribe;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscribeBuilder;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.suback.Mqtt5SubAck;
import com.hivemq.client.mqtt.mqtt5.message.unsubscribe.Mqtt5Unsubscribe;
import com.hivemq.client.mqtt.mqtt5.message.unsubscribe.Mqtt5UnsubscribeBuilder;
import com.hivemq.client.mqtt.mqtt5.message.unsubscribe.unsuback.Mqtt5UnsubAck;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5BlockingClient extends Mqtt5Client {

    @DoNotImplement
    public interface Mqtt5Publishes extends AutoCloseable {
        @Override // java.lang.AutoCloseable
        void close();

        @NotNull
        Mqtt5Publish receive() throws InterruptedException;

        @NotNull
        Optional<Mqtt5Publish> receive(long j10, @NotNull TimeUnit timeUnit) throws InterruptedException;

        @NotNull
        Optional<Mqtt5Publish> receiveNow();
    }

    @NotNull
    Mqtt5ConnAck connect();

    @NotNull
    Mqtt5ConnAck connect(@NotNull Mqtt5Connect mqtt5Connect);

    @CheckReturnValue
    Mqtt5ConnectBuilder.Send<Mqtt5ConnAck> connectWith();

    void disconnect();

    void disconnect(@NotNull Mqtt5Disconnect mqtt5Disconnect);

    @CheckReturnValue
    Mqtt5DisconnectBuilder.SendVoid disconnectWith();

    @NotNull
    Mqtt5PublishResult publish(@NotNull Mqtt5Publish mqtt5Publish);

    @CheckReturnValue
    Mqtt5PublishBuilder.Send<Mqtt5PublishResult> publishWith();

    @NotNull
    Mqtt5Publishes publishes(@NotNull MqttGlobalPublishFilter mqttGlobalPublishFilter);

    @NotNull
    Mqtt5Publishes publishes(@NotNull MqttGlobalPublishFilter mqttGlobalPublishFilter, boolean z10);

    void reauth();

    @NotNull
    Mqtt5SubAck subscribe(@NotNull Mqtt5Subscribe mqtt5Subscribe);

    @CheckReturnValue
    Mqtt5SubscribeBuilder.Send.Start<Mqtt5SubAck> subscribeWith();

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5Client
    @CheckReturnValue
    @NotNull
    default Mqtt5BlockingClient toBlocking() {
        return this;
    }

    @NotNull
    Mqtt5UnsubAck unsubscribe(@NotNull Mqtt5Unsubscribe mqtt5Unsubscribe);

    @CheckReturnValue
    Mqtt5UnsubscribeBuilder.Send.Start<Mqtt5UnsubAck> unsubscribeWith();
}