package com.hivemq.client.internal.mqtt.codec.encoder.mqtt5;

import com.hivemq.client.internal.shaded.dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class Mqtt5PubRecEncoder_Factory implements Factory<Mqtt5PubRecEncoder> {

    private static final class InstanceHolder {
        private static final Mqtt5PubRecEncoder_Factory INSTANCE = new Mqtt5PubRecEncoder_Factory();

        private InstanceHolder() {
        }
    }

    public static Mqtt5PubRecEncoder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Mqtt5PubRecEncoder newInstance() {
        return new Mqtt5PubRecEncoder();
    }

    @Override // com.hivemq.client.internal.shaded.javax.inject.Provider
    public Mqtt5PubRecEncoder get() {
        return newInstance();
    }
}