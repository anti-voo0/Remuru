package com.hivemq.client.internal.mqtt.handler.publish.outgoing;

import java.util.function.ToIntFunction;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements ToIntFunction {
    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        return MqttOutgoingQosHandler.a((MqttPubOrRelWithFlow) obj);
    }
}