package com.google.common.util.concurrent;

import java.lang.Thread;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: ThreadFactoryBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
public final class y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @tb.a
    private String f85181a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @tb.a
    private Boolean f85182b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @tb.a
    private Integer f85183c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @tb.a
    private Thread.UncaughtExceptionHandler f85184d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @tb.a
    private ThreadFactory f85185e = null;

    /* JADX INFO: compiled from: ThreadFactoryBuilder.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThreadFactory f85186a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f85187b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AtomicLong f85188c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Boolean f85189d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Integer f85190e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Thread.UncaughtExceptionHandler f85191f;

        a(final ThreadFactory val$backingThreadFactory, final String val$nameFormat, final AtomicLong val$count, final Boolean val$daemon, final Integer val$priority, final Thread.UncaughtExceptionHandler val$uncaughtExceptionHandler) {
            this.f85186a = val$backingThreadFactory;
            this.f85187b = val$nameFormat;
            this.f85188c = val$count;
            this.f85189d = val$daemon;
            this.f85190e = val$priority;
            this.f85191f = val$uncaughtExceptionHandler;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.f85186a.newThread(runnable);
            Objects.requireNonNull(threadNewThread);
            String str = this.f85187b;
            if (str != null) {
                AtomicLong atomicLong = this.f85188c;
                Objects.requireNonNull(atomicLong);
                threadNewThread.setName(String.format(Locale.ROOT, str, Long.valueOf(atomicLong.getAndIncrement())));
            }
            Boolean bool = this.f85189d;
            if (bool != null) {
                threadNewThread.setDaemon(bool.booleanValue());
            }
            Integer num = this.f85190e;
            if (num != null) {
                threadNewThread.setPriority(num.intValue());
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f85191f;
            if (uncaughtExceptionHandler != null) {
                threadNewThread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
            }
            return threadNewThread;
        }
    }

    static String a(String str, Object[] objArr) {
        return String.format(Locale.ROOT, str, objArr);
    }

    private static ThreadFactory c(y2 builder) {
        String str = builder.f85181a;
        Boolean bool = builder.f85182b;
        Integer num = builder.f85183c;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = builder.f85184d;
        ThreadFactory threadFactoryDefaultThreadFactory = builder.f85185e;
        if (threadFactoryDefaultThreadFactory == null) {
            threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        }
        return new a(threadFactoryDefaultThreadFactory, str, str != null ? new AtomicLong(0L) : null, bool, num, uncaughtExceptionHandler);
    }

    private static String d(String format, Object... args) {
        return String.format(Locale.ROOT, format, args);
    }

    public ThreadFactory b() {
        return c(this);
    }

    @y5.a
    public y2 e(boolean daemon) {
        this.f85182b = Boolean.valueOf(daemon);
        return this;
    }

    @y5.a
    public y2 f(String nameFormat) {
        d(nameFormat, 0);
        this.f85181a = nameFormat;
        return this;
    }

    @y5.a
    public y2 g(int priority) {
        com.google.common.base.j0.m(priority >= 1, "Thread priority (%s) must be >= %s", priority, 1);
        com.google.common.base.j0.m(priority <= 10, "Thread priority (%s) must be <= %s", priority, 10);
        this.f85183c = Integer.valueOf(priority);
        return this;
    }

    @y5.a
    public y2 h(ThreadFactory backingThreadFactory) {
        backingThreadFactory.getClass();
        this.f85185e = backingThreadFactory;
        return this;
    }

    @y5.a
    public y2 i(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        uncaughtExceptionHandler.getClass();
        this.f85184d = uncaughtExceptionHandler;
        return this;
    }
}