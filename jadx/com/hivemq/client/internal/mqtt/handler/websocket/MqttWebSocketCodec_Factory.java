package com.hivemq.client.internal.mqtt.handler.websocket;

import com.hivemq.client.internal.shaded.dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class MqttWebSocketCodec_Factory implements Factory<MqttWebSocketCodec> {

    private static final class InstanceHolder {
        private static final MqttWebSocketCodec_Factory INSTANCE = new MqttWebSocketCodec_Factory();

        private InstanceHolder() {
        }
    }

    public static MqttWebSocketCodec_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MqttWebSocketCodec newInstance() {
        return new MqttWebSocketCodec();
    }

    @Override // com.hivemq.client.internal.shaded.javax.inject.Provider
    public MqttWebSocketCodec get() {
        return newInstance();
    }
}