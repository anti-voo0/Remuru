package com.hivemq.client.internal.mqtt.codec.encoder.mqtt5;

import com.hivemq.client.internal.shaded.dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class Mqtt5PubRelEncoder_Factory implements Factory<Mqtt5PubRelEncoder> {

    private static final class InstanceHolder {
        private static final Mqtt5PubRelEncoder_Factory INSTANCE = new Mqtt5PubRelEncoder_Factory();

        private InstanceHolder() {
        }
    }

    public static Mqtt5PubRelEncoder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Mqtt5PubRelEncoder newInstance() {
        return new Mqtt5PubRelEncoder();
    }

    @Override // com.hivemq.client.internal.shaded.javax.inject.Provider
    public Mqtt5PubRelEncoder get() {
        return newInstance();
    }
}