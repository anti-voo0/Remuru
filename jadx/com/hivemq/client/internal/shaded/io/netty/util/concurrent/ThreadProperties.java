package com.hivemq.client.internal.shaded.io.netty.util.concurrent;

import java.lang.Thread;

/* JADX INFO: loaded from: classes5.dex */
public interface ThreadProperties {
    long id();

    boolean isAlive();

    boolean isDaemon();

    boolean isInterrupted();

    String name();

    int priority();

    StackTraceElement[] stackTrace();

    Thread.State state();
}