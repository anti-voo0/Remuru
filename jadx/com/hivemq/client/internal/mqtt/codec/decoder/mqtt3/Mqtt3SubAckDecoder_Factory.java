package com.hivemq.client.internal.mqtt.codec.decoder.mqtt3;

import com.hivemq.client.internal.shaded.dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class Mqtt3SubAckDecoder_Factory implements Factory<Mqtt3SubAckDecoder> {

    private static final class InstanceHolder {
        private static final Mqtt3SubAckDecoder_Factory INSTANCE = new Mqtt3SubAckDecoder_Factory();

        private InstanceHolder() {
        }
    }

    public static Mqtt3SubAckDecoder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Mqtt3SubAckDecoder newInstance() {
        return new Mqtt3SubAckDecoder();
    }

    @Override // com.hivemq.client.internal.shaded.javax.inject.Provider
    public Mqtt3SubAckDecoder get() {
        return newInstance();
    }
}