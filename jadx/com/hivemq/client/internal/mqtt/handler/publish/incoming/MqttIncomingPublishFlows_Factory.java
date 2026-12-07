package com.hivemq.client.internal.mqtt.handler.publish.incoming;

import com.hivemq.client.internal.shaded.dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class MqttIncomingPublishFlows_Factory implements Factory<MqttIncomingPublishFlows> {

    private static final class InstanceHolder {
        private static final MqttIncomingPublishFlows_Factory INSTANCE = new MqttIncomingPublishFlows_Factory();

        private InstanceHolder() {
        }
    }

    public static MqttIncomingPublishFlows_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MqttIncomingPublishFlows newInstance() {
        return new MqttIncomingPublishFlows();
    }

    @Override // com.hivemq.client.internal.shaded.javax.inject.Provider
    public MqttIncomingPublishFlows get() {
        return newInstance();
    }
}