package com.hivemq.client.internal.mqtt.codec.decoder.mqtt3;

import com.hivemq.client.internal.shaded.dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class Mqtt3PubAckDecoder_Factory implements Factory<Mqtt3PubAckDecoder> {

    private static final class InstanceHolder {
        private static final Mqtt3PubAckDecoder_Factory INSTANCE = new Mqtt3PubAckDecoder_Factory();

        private InstanceHolder() {
        }
    }

    public static Mqtt3PubAckDecoder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Mqtt3PubAckDecoder newInstance() {
        return new Mqtt3PubAckDecoder();
    }

    @Override // com.hivemq.client.internal.shaded.javax.inject.Provider
    public Mqtt3PubAckDecoder get() {
        return newInstance();
    }
}