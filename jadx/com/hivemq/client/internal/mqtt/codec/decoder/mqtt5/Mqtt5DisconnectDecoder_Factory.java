package com.hivemq.client.internal.mqtt.codec.decoder.mqtt5;

import com.hivemq.client.internal.shaded.dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class Mqtt5DisconnectDecoder_Factory implements Factory<Mqtt5DisconnectDecoder> {

    private static final class InstanceHolder {
        private static final Mqtt5DisconnectDecoder_Factory INSTANCE = new Mqtt5DisconnectDecoder_Factory();

        private InstanceHolder() {
        }
    }

    public static Mqtt5DisconnectDecoder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Mqtt5DisconnectDecoder newInstance() {
        return new Mqtt5DisconnectDecoder();
    }

    @Override // com.hivemq.client.internal.shaded.javax.inject.Provider
    public Mqtt5DisconnectDecoder get() {
        return newInstance();
    }
}