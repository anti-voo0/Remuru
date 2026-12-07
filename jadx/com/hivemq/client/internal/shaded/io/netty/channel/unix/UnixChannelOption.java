package com.hivemq.client.internal.shaded.io.netty.channel.unix;

import com.hivemq.client.internal.shaded.io.netty.channel.ChannelOption;

/* JADX INFO: loaded from: classes5.dex */
public class UnixChannelOption<T> extends ChannelOption<T> {
    public static final ChannelOption<Boolean> SO_REUSEPORT = ChannelOption.valueOf(UnixChannelOption.class, "SO_REUSEPORT");
    public static final ChannelOption<DomainSocketReadMode> DOMAIN_SOCKET_READ_MODE = ChannelOption.valueOf(UnixChannelOption.class, "DOMAIN_SOCKET_READ_MODE");

    protected UnixChannelOption() {
        super(null);
    }

    UnixChannelOption(String str) {
        super(str);
    }
}