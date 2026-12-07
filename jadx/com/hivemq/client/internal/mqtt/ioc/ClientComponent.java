package com.hivemq.client.internal.mqtt.ioc;

import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.handler.publish.incoming.MqttIncomingQosHandler;
import com.hivemq.client.internal.mqtt.handler.publish.outgoing.MqttOutgoingQosHandler;
import com.hivemq.client.internal.mqtt.handler.subscribe.MqttSubscriptionHandler;
import com.hivemq.client.internal.mqtt.ioc.ConnectionComponent;
import com.hivemq.client.internal.shaded.dagger.BindsInstance;
import com.hivemq.client.internal.shaded.dagger.Subcomponent;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@ClientScope
@Subcomponent(modules = {ClientModule.class})
public interface ClientComponent {

    @Subcomponent.Builder
    public interface Builder {
        @NotNull
        ClientComponent build();

        @BindsInstance
        @NotNull
        Builder clientConfig(@NotNull MqttClientConfig mqttClientConfig);
    }

    ConnectionComponent.Builder connectionComponentBuilder();

    @NotNull
    MqttIncomingQosHandler incomingQosHandler();

    @NotNull
    MqttOutgoingQosHandler outgoingQosHandler();

    @NotNull
    MqttSubscriptionHandler subscriptionHandler();
}