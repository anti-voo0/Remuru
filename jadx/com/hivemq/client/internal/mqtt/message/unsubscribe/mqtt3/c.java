package com.hivemq.client.internal.mqtt.message.unsubscribe.mqtt3;

import com.hivemq.client.mqtt.datatypes.MqttTopicFilter;
import java.util.function.Consumer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Mqtt3UnsubscribeViewBuilder f91383a;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f91383a.addTopicFilter((MqttTopicFilter) obj);
    }
}