package com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.v4;

import com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.AbstractSocksMessage;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.SocksVersion;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractSocks4Message extends AbstractSocksMessage implements Socks4Message {
    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.SocksMessage
    public final SocksVersion version() {
        return SocksVersion.SOCKS4a;
    }
}