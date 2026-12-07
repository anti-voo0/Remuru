package com.hivemq.client.internal.mqtt.codec.encoder.mqtt5;

import com.hivemq.client.internal.shaded.dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class Mqtt5PubCompEncoder_Factory implements Factory<Mqtt5PubCompEncoder> {

    private static final class InstanceHolder {
        private static final Mqtt5PubCompEncoder_Factory INSTANCE = new Mqtt5PubCompEncoder_Factory();

        private InstanceHolder() {
        }
    }

    public static Mqtt5PubCompEncoder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Mqtt5PubCompEncoder newInstance() {
        return new Mqtt5PubCompEncoder();
    }

    @Override // com.hivemq.client.internal.shaded.javax.inject.Provider
    public Mqtt5PubCompEncoder get() {
        return newInstance();
    }
}