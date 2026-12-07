package com.hivemq.client.internal.mqtt.codec.encoder.mqtt5;

import com.hivemq.client.internal.shaded.dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class Mqtt5AuthEncoder_Factory implements Factory<Mqtt5AuthEncoder> {

    private static final class InstanceHolder {
        private static final Mqtt5AuthEncoder_Factory INSTANCE = new Mqtt5AuthEncoder_Factory();

        private InstanceHolder() {
        }
    }

    public static Mqtt5AuthEncoder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Mqtt5AuthEncoder newInstance() {
        return new Mqtt5AuthEncoder();
    }

    @Override // com.hivemq.client.internal.shaded.javax.inject.Provider
    public Mqtt5AuthEncoder get() {
        return newInstance();
    }
}