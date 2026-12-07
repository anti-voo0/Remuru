package com.hivemq.client.internal.mqtt.codec.decoder.mqtt3;

import com.hivemq.client.internal.shaded.dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class Mqtt3ConnAckDecoder_Factory implements Factory<Mqtt3ConnAckDecoder> {

    private static final class InstanceHolder {
        private static final Mqtt3ConnAckDecoder_Factory INSTANCE = new Mqtt3ConnAckDecoder_Factory();

        private InstanceHolder() {
        }
    }

    public static Mqtt3ConnAckDecoder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Mqtt3ConnAckDecoder newInstance() {
        return new Mqtt3ConnAckDecoder();
    }

    @Override // com.hivemq.client.internal.shaded.javax.inject.Provider
    public Mqtt3ConnAckDecoder get() {
        return newInstance();
    }
}