package io.reactivex.internal.schedulers;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: RxThreadFactory.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k extends AtomicLong implements ThreadFactory {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f103152d = -7789753024099756196L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f103153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f103154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f103155c;

    /* JADX INFO: compiled from: RxThreadFactory.java */
    static final class a extends Thread implements j {
        a(Runnable runnable, String str) {
            super(runnable, str);
        }
    }

    public k(String str) {
        this(str, 5, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str = this.f103153a + org.objectweb.asm.signature.b.f117578c + incrementAndGet();
        Thread aVar = this.f103155c ? new a(runnable, str) : new Thread(runnable, str);
        aVar.setPriority(this.f103154b);
        aVar.setDaemon(true);
        return aVar;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public String toString() {
        return android.support.v4.media.c.a(new StringBuilder("RxThreadFactory["), this.f103153a, "]");
    }

    public k(String str, int i10) {
        this(str, i10, false);
    }

    public k(String str, int i10, boolean z10) {
        this.f103153a = str;
        this.f103154b = i10;
        this.f103155c = z10;
    }
}