package com.hivemq.client.internal.mqtt.codec.encoder.mqtt3;

import com.hivemq.client.internal.shaded.dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class Mqtt3PubRelEncoder_Factory implements Factory<Mqtt3PubRelEncoder> {

    private static final class InstanceHolder {
        private static final Mqtt3PubRelEncoder_Factory INSTANCE = new Mqtt3PubRelEncoder_Factory();

        private InstanceHolder() {
        }
    }

    public static Mqtt3PubRelEncoder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Mqtt3PubRelEncoder newInstance() {
        return new Mqtt3PubRelEncoder();
    }

    @Override // com.hivemq.client.internal.shaded.javax.inject.Provider
    public Mqtt3PubRelEncoder get() {
        return newInstance();
    }
}