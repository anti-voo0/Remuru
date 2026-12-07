package com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.v5;

import com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.AbstractSocksMessage;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.SocksVersion;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractSocks5Message extends AbstractSocksMessage implements Socks5Message {
    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.SocksMessage
    public final SocksVersion version() {
        return SocksVersion.SOCKS5;
    }
}