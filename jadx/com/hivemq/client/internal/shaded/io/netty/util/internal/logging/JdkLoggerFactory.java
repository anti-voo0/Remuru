package com.hivemq.client.internal.shaded.io.netty.util.internal.logging;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class JdkLoggerFactory extends InternalLoggerFactory {
    public static final InternalLoggerFactory INSTANCE = new JdkLoggerFactory();

    @Deprecated
    public JdkLoggerFactory() {
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.internal.logging.InternalLoggerFactory
    public InternalLogger newInstance(String str) {
        return new JdkLogger(Logger.getLogger(str));
    }
}