package com.hivemq.client.internal.mqtt.ioc;

import com.hivemq.client.internal.mqtt.handler.MqttChannelInitializer;
import com.hivemq.client.internal.shaded.dagger.internal.Factory;
import com.hivemq.client.internal.shaded.dagger.internal.Preconditions;
import com.hivemq.client.internal.shaded.io.netty.bootstrap.Bootstrap;
import com.hivemq.client.internal.shaded.javax.inject.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ConnectionModule_ProvideBootstrapFactory implements Factory<Bootstrap> {
    private final Provider<MqttChannelInitializer> channelInitializerProvider;

    public ConnectionModule_ProvideBootstrapFactory(Provider<MqttChannelInitializer> provider) {
        this.channelInitializerProvider = provider;
    }

    public static ConnectionModule_ProvideBootstrapFactory create(Provider<MqttChannelInitializer> provider) {
        return new ConnectionModule_ProvideBootstrapFactory(provider);
    }

    public static Bootstrap provideBootstrap(MqttChannelInitializer mqttChannelInitializer) {
        return (Bootstrap) Preconditions.checkNotNull(ConnectionModule.provideBootstrap(mqttChannelInitializer), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // com.hivemq.client.internal.shaded.javax.inject.Provider
    public Bootstrap get() {
        return provideBootstrap(this.channelInitializerProvider.get());
    }
}