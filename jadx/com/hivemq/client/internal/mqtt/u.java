package com.hivemq.client.internal.mqtt;

import com.hivemq.client.internal.mqtt.util.MqttChecks;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class u implements qb.o {
    @Override // qb.o
    public final Object apply(Object obj) {
        return MqttChecks.publish((Mqtt5Publish) obj);
    }
}