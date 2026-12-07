package com.hivemq.client.internal.mqtt.handler.auth;

import com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerContext;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class n implements BiConsumer {
    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        MqttConnectAuthHandler.l((ChannelHandlerContext) obj, (Throwable) obj2);
    }
}