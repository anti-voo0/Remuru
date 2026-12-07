package com.hivemq.client.internal.mqtt.handler.websocket;

import com.hivemq.client.internal.shaded.io.netty.channel.ChannelDuplexHandler;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerContext;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelPromise;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpRequest;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import java.util.Map;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes5.dex */
public class MqttWebSocketHttpHeaders extends ChannelDuplexHandler {
    public static final String HTTP_HEADERS = "http.headers";

    @NotNull
    private final Map<String, String> httpHeaders;

    public MqttWebSocketHttpHeaders(@NotNull Map<String, String> map) {
        this.httpHeaders = map;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelDuplexHandler, com.hivemq.client.internal.shaded.io.netty.channel.ChannelOutboundHandler
    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) throws Exception {
        if (obj instanceof HttpRequest) {
            final HttpRequest httpRequest = (HttpRequest) obj;
            this.httpHeaders.forEach(new BiConsumer() { // from class: com.hivemq.client.internal.mqtt.handler.websocket.a
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj2, Object obj3) {
                    httpRequest.headers().set((String) obj2, (Object) ((String) obj3));
                }
            });
        }
        super.write(channelHandlerContext, obj, channelPromise);
    }
}