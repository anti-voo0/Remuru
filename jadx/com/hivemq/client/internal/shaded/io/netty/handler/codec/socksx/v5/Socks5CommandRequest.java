package com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.v5;

/* JADX INFO: loaded from: classes5.dex */
public interface Socks5CommandRequest extends Socks5Message {
    String dstAddr();

    Socks5AddressType dstAddrType();

    int dstPort();

    Socks5CommandType type();
}