package com.hivemq.client.internal.mqtt.codec.decoder.mqtt3;

import com.hivemq.client.internal.shaded.dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class Mqtt3PublishDecoder_Factory implements Factory<Mqtt3PublishDecoder> {

    private static final class InstanceHolder {
        private static final Mqtt3PublishDecoder_Factory INSTANCE = new Mqtt3PublishDecoder_Factory();

        private InstanceHolder() {
        }
    }

    public static Mqtt3PublishDecoder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Mqtt3PublishDecoder newInstance() {
        return new Mqtt3PublishDecoder();
    }

    @Override // com.hivemq.client.internal.shaded.javax.inject.Provider
    public Mqtt3PublishDecoder get() {
        return newInstance();
    }
}