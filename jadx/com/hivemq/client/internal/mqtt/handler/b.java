package com.hivemq.client.internal.mqtt.handler;

import com.hivemq.client.internal.shaded.io.netty.channel.Channel;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MqttChannelInitializer f91282a;

    public /* synthetic */ b(MqttChannelInitializer mqttChannelInitializer) {
        this.f91282a = mqttChannelInitializer;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        this.f91282a.onError((Channel) obj, (Throwable) obj2);
    }
}