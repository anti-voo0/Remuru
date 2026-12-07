package com.hivemq.client.internal.mqtt.mqtt3;

import com.hivemq.client.internal.mqtt.util.MqttChecks;
import com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3Publish;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class r implements qb.o {
    @Override // qb.o
    public final Object apply(Object obj) {
        return MqttChecks.publish((Mqtt3Publish) obj);
    }
}