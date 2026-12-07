package com.loc;

import android.text.TextUtils;
import java.lang.Thread;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: BasicThreadFactory.java */
/* JADX INFO: loaded from: classes5.dex */
public final class cs implements ThreadFactory {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f91890k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f91891l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f91892m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicLong f91893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThreadFactory f91894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f91895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f91896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f91897e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Boolean f91898f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f91899g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f91900h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final BlockingQueue<Runnable> f91901i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f91902j;

    /* JADX INFO: compiled from: BasicThreadFactory.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ThreadFactory f91905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Thread.UncaughtExceptionHandler f91906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f91907c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f91908d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Boolean f91909e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f91910f = cs.f91891l;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f91911g = cs.f91892m;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f91912h = 30;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private BlockingQueue<Runnable> f91913i;

        public final a a(String str) {
            this.f91907c = str;
            return this;
        }

        private void b() {
            this.f91905a = null;
            this.f91906b = null;
            this.f91907c = null;
            this.f91908d = null;
            this.f91909e = null;
        }

        public final a a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            if (uncaughtExceptionHandler == null) {
                throw new NullPointerException("Uncaught exception handler must not be null!");
            }
            this.f91906b = uncaughtExceptionHandler;
            return this;
        }

        public final cs a() {
            cs csVar = new cs(this, (byte) 0);
            b();
            return csVar;
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f91890k = iAvailableProcessors;
        f91891l = Math.max(2, Math.min(iAvailableProcessors - 1, 4));
        f91892m = (iAvailableProcessors * 2) + 1;
    }

    private cs(a aVar) {
        this.f91894b = aVar.f91905a == null ? Executors.defaultThreadFactory() : aVar.f91905a;
        int i10 = aVar.f91910f;
        this.f91899g = i10;
        int i11 = f91892m;
        this.f91900h = i11;
        if (i11 < i10) {
            throw new NullPointerException("maxPoolSize must > corePoolSize!");
        }
        this.f91902j = aVar.f91912h;
        this.f91901i = aVar.f91913i == null ? new LinkedBlockingQueue<>(256) : aVar.f91913i;
        this.f91896d = TextUtils.isEmpty(aVar.f91907c) ? "amap-threadpool" : aVar.f91907c;
        this.f91897e = aVar.f91908d;
        this.f91898f = aVar.f91909e;
        this.f91895c = aVar.f91906b;
        this.f91893a = new AtomicLong();
    }

    private ThreadFactory g() {
        return this.f91894b;
    }

    private String h() {
        return this.f91896d;
    }

    private Boolean i() {
        return this.f91898f;
    }

    private Integer j() {
        return this.f91897e;
    }

    private Thread.UncaughtExceptionHandler k() {
        return this.f91895c;
    }

    public final int a() {
        return this.f91899g;
    }

    public final int b() {
        return this.f91900h;
    }

    public final BlockingQueue<Runnable> c() {
        return this.f91901i;
    }

    public final int d() {
        return this.f91902j;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(final Runnable runnable) {
        new Runnable() { // from class: com.loc.cs.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    runnable.run();
                } catch (Throwable unused) {
                }
            }
        };
        Thread threadNewThread = g().newThread(runnable);
        if (h() != null) {
            threadNewThread.setName(String.format(android.support.v4.media.c.a(new StringBuilder(), h(), "-%d"), Long.valueOf(this.f91893a.incrementAndGet())));
        }
        if (k() != null) {
            threadNewThread.setUncaughtExceptionHandler(k());
        }
        if (j() != null) {
            threadNewThread.setPriority(j().intValue());
        }
        if (i() != null) {
            threadNewThread.setDaemon(i().booleanValue());
        }
        return threadNewThread;
    }

    /* synthetic */ cs(a aVar, byte b10) {
        this(aVar);
    }
}