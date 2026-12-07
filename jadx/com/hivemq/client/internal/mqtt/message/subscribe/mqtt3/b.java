package com.hivemq.client.internal.mqtt.message.subscribe.mqtt3;

import com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3Subscription;
import java.util.function.Consumer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Mqtt3SubscribeViewBuilder f91374a;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f91374a.addSubscription((Mqtt3Subscription) obj);
    }
}