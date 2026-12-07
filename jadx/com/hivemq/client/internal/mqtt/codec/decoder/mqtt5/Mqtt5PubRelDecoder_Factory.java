package com.hivemq.client.internal.mqtt.codec.decoder.mqtt5;

import com.hivemq.client.internal.shaded.dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class Mqtt5PubRelDecoder_Factory implements Factory<Mqtt5PubRelDecoder> {

    private static final class InstanceHolder {
        private static final Mqtt5PubRelDecoder_Factory INSTANCE = new Mqtt5PubRelDecoder_Factory();

        private InstanceHolder() {
        }
    }

    public static Mqtt5PubRelDecoder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Mqtt5PubRelDecoder newInstance() {
        return new Mqtt5PubRelDecoder();
    }

    @Override // com.hivemq.client.internal.shaded.javax.inject.Provider
    public Mqtt5PubRelDecoder get() {
        return newInstance();
    }
}