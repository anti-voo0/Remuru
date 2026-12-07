package com.hivemq.client.internal.mqtt.codec.encoder.mqtt3;

import com.hivemq.client.internal.shaded.dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class Mqtt3UnsubscribeEncoder_Factory implements Factory<Mqtt3UnsubscribeEncoder> {

    private static final class InstanceHolder {
        private static final Mqtt3UnsubscribeEncoder_Factory INSTANCE = new Mqtt3UnsubscribeEncoder_Factory();

        private InstanceHolder() {
        }
    }

    public static Mqtt3UnsubscribeEncoder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Mqtt3UnsubscribeEncoder newInstance() {
        return new Mqtt3UnsubscribeEncoder();
    }

    @Override // com.hivemq.client.internal.shaded.javax.inject.Provider
    public Mqtt3UnsubscribeEncoder get() {
        return newInstance();
    }
}