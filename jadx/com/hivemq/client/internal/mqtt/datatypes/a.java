package com.hivemq.client.internal.mqtt.datatypes;

import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperty;
import java.util.function.Consumer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MqttUserPropertiesImplBuilder f91216a;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f91216a.add((Mqtt5UserProperty) obj);
    }
}