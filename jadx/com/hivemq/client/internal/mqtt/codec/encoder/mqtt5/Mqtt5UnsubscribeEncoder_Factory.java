package com.hivemq.client.internal.mqtt.codec.encoder.mqtt5;

import com.hivemq.client.internal.shaded.dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class Mqtt5UnsubscribeEncoder_Factory implements Factory<Mqtt5UnsubscribeEncoder> {

    private static final class InstanceHolder {
        private static final Mqtt5UnsubscribeEncoder_Factory INSTANCE = new Mqtt5UnsubscribeEncoder_Factory();

        private InstanceHolder() {
        }
    }

    public static Mqtt5UnsubscribeEncoder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Mqtt5UnsubscribeEncoder newInstance() {
        return new Mqtt5UnsubscribeEncoder();
    }

    @Override // com.hivemq.client.internal.shaded.javax.inject.Provider
    public Mqtt5UnsubscribeEncoder get() {
        return newInstance();
    }
}