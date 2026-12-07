package com.hivemq.client.internal.mqtt.codec.encoder.mqtt3;

import com.hivemq.client.internal.shaded.dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class Mqtt3PubCompEncoder_Factory implements Factory<Mqtt3PubCompEncoder> {

    private static final class InstanceHolder {
        private static final Mqtt3PubCompEncoder_Factory INSTANCE = new Mqtt3PubCompEncoder_Factory();

        private InstanceHolder() {
        }
    }

    public static Mqtt3PubCompEncoder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Mqtt3PubCompEncoder newInstance() {
        return new Mqtt3PubCompEncoder();
    }

    @Override // com.hivemq.client.internal.shaded.javax.inject.Provider
    public Mqtt3PubCompEncoder get() {
        return newInstance();
    }
}