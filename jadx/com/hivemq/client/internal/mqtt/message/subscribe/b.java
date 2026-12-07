package com.hivemq.client.internal.mqtt.message.subscribe;

import com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5Subscription;
import java.util.function.Consumer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MqttSubscribeBuilder f91369a;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f91369a.addSubscription((Mqtt5Subscription) obj);
    }
}