package com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx;

/* JADX INFO: loaded from: classes5.dex */
public enum SocksVersion {
    SOCKS4a((byte) 4),
    SOCKS5((byte) 5),
    UNKNOWN((byte) -1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte f91426b;

    SocksVersion(byte b10) {
        this.f91426b = b10;
    }

    public byte byteValue() {
        return this.f91426b;
    }

    public static SocksVersion valueOf(byte b10) {
        SocksVersion socksVersion = SOCKS4a;
        if (b10 == socksVersion.byteValue()) {
            return socksVersion;
        }
        SocksVersion socksVersion2 = SOCKS5;
        return b10 == socksVersion2.byteValue() ? socksVersion2 : UNKNOWN;
    }
}