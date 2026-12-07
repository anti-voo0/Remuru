package com.hivemq.client.internal.mqtt.handler.websocket;

import com.hivemq.client.internal.shaded.dagger.internal.Factory;
import com.hivemq.client.internal.shaded.javax.inject.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class MqttWebSocketInitializer_Factory implements Factory<MqttWebSocketInitializer> {
    private final Provider<MqttWebSocketCodec> mqttWebSocketCodecProvider;

    public MqttWebSocketInitializer_Factory(Provider<MqttWebSocketCodec> provider) {
        this.mqttWebSocketCodecProvider = provider;
    }

    public static MqttWebSocketInitializer_Factory create(Provider<MqttWebSocketCodec> provider) {
        return new MqttWebSocketInitializer_Factory(provider);
    }

    public static MqttWebSocketInitializer newInstance(MqttWebSocketCodec mqttWebSocketCodec) {
        return new MqttWebSocketInitializer(mqttWebSocketCodec);
    }

    @Override // com.hivemq.client.internal.shaded.javax.inject.Provider
    public MqttWebSocketInitializer get() {
        return newInstance(this.mqttWebSocketCodecProvider.get());
    }
}