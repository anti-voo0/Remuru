package com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.v4;

/* JADX INFO: loaded from: classes5.dex */
public interface Socks4CommandResponse extends Socks4Message {
    String dstAddr();

    int dstPort();

    Socks4CommandStatus status();
}