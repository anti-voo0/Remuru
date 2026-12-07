package io.reactivex.internal.schedulers;

import io.reactivex.j0;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: NewThreadScheduler.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h extends j0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ThreadFactory f103149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f103146d = "RxNewThreadScheduler";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f103148f = "rx2.newthread-priority";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final k f103147e = new k("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())), false);

    public h() {
        this(f103147e);
    }

    @Override // io.reactivex.j0
    @pb.f
    public j0.c d() {
        return new i(this.f103149c);
    }

    public h(ThreadFactory threadFactory) {
        this.f103149c = threadFactory;
    }
}