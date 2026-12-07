package com.hivemq.client.internal.mqtt.codec.decoder.mqtt5;

import com.hivemq.client.internal.shaded.dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class Mqtt5PubCompDecoder_Factory implements Factory<Mqtt5PubCompDecoder> {

    private static final class InstanceHolder {
        private static final Mqtt5PubCompDecoder_Factory INSTANCE = new Mqtt5PubCompDecoder_Factory();

        private InstanceHolder() {
        }
    }

    public static Mqtt5PubCompDecoder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Mqtt5PubCompDecoder newInstance() {
        return new Mqtt5PubCompDecoder();
    }

    @Override // com.hivemq.client.internal.shaded.javax.inject.Provider
    public Mqtt5PubCompDecoder get() {
        return newInstance();
    }
}