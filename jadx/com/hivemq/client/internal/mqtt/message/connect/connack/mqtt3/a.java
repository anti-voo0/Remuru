package com.hivemq.client.internal.mqtt.message.connect.connack.mqtt3;

import com.hivemq.client.mqtt.mqtt5.message.connect.connack.Mqtt5ConnAck;
import qb.o;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements o {
    @Override // qb.o
    public final Object apply(Object obj) {
        return Mqtt3ConnAckView.of((Mqtt5ConnAck) obj);
    }
}