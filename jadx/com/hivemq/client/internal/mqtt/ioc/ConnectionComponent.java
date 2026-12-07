package com.hivemq.client.internal.mqtt.ioc;

import com.hivemq.client.internal.mqtt.codec.MqttCodecModule;
import com.hivemq.client.internal.mqtt.handler.connect.MqttConnAckFlow;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnect;
import com.hivemq.client.internal.shaded.dagger.BindsInstance;
import com.hivemq.client.internal.shaded.dagger.Subcomponent;
import com.hivemq.client.internal.shaded.io.netty.bootstrap.Bootstrap;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@ConnectionScope
@Subcomponent(modules = {ConnectionModule.class, MqttCodecModule.class})
public interface ConnectionComponent {

    @Subcomponent.Builder
    public interface Builder {
        @NotNull
        ConnectionComponent build();

        @BindsInstance
        @NotNull
        Builder connAckFlow(@NotNull MqttConnAckFlow mqttConnAckFlow);

        @BindsInstance
        @NotNull
        Builder connect(@NotNull MqttConnect mqttConnect);
    }

    @NotNull
    Bootstrap bootstrap();
}