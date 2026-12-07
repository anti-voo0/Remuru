package com.hivemq.client.internal.shaded.io.netty.util.internal.logging;

import org.apache.logging.log4j.LogManager;

/* JADX INFO: loaded from: classes5.dex */
public final class Log4J2LoggerFactory extends InternalLoggerFactory {
    public static final InternalLoggerFactory INSTANCE = new Log4J2LoggerFactory();

    @Deprecated
    public Log4J2LoggerFactory() {
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.internal.logging.InternalLoggerFactory
    public InternalLogger newInstance(String str) {
        return new Log4J2Logger(LogManager.getLogger(str));
    }
}