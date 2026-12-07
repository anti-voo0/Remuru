package com.hivemq.client.internal.mqtt.codec.decoder;

import com.hivemq.client.internal.shaded.dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class MqttPingRespDecoder_Factory implements Factory<MqttPingRespDecoder> {

    private static final class InstanceHolder {
        private static final MqttPingRespDecoder_Factory INSTANCE = new MqttPingRespDecoder_Factory();

        private InstanceHolder() {
        }
    }

    public static MqttPingRespDecoder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MqttPingRespDecoder newInstance() {
        return new MqttPingRespDecoder();
    }

    @Override // com.hivemq.client.internal.shaded.javax.inject.Provider
    public MqttPingRespDecoder get() {
        return newInstance();
    }
}