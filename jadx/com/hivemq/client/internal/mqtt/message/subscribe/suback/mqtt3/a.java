package com.hivemq.client.internal.mqtt.message.subscribe.suback.mqtt3;

import com.hivemq.client.mqtt.mqtt5.message.subscribe.suback.Mqtt5SubAck;
import qb.o;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements o {
    @Override // qb.o
    public final Object apply(Object obj) {
        return Mqtt3SubAckView.of((Mqtt5SubAck) obj);
    }
}