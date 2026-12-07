package com.hivemq.client.internal.mqtt.codec.encoder;

import com.hivemq.client.internal.shaded.dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class MqttPingReqEncoder_Factory implements Factory<MqttPingReqEncoder> {

    private static final class InstanceHolder {
        private static final MqttPingReqEncoder_Factory INSTANCE = new MqttPingReqEncoder_Factory();

        private InstanceHolder() {
        }
    }

    public static MqttPingReqEncoder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MqttPingReqEncoder newInstance() {
        return new MqttPingReqEncoder();
    }

    @Override // com.hivemq.client.internal.shaded.javax.inject.Provider
    public MqttPingReqEncoder get() {
        return newInstance();
    }
}