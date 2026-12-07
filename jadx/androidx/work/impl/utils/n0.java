package androidx.work.impl.utils;

import androidx.annotation.c1;
import androidx.work.z0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopWorkRunnable.kt */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/work/impl/utils/n0;", "Ljava/lang/Runnable;", "Landroidx/work/impl/t;", "processor", "Landroidx/work/impl/z;", "token", "", "stopInForeground", "", "reason", "<init>", "(Landroidx/work/impl/t;Landroidx/work/impl/z;ZI)V", "(Landroidx/work/impl/t;Landroidx/work/impl/z;Z)V", "", "run", "()V", "a", "Landroidx/work/impl/t;", "b", "Landroidx/work/impl/z;", "c", "Z", "d", "I", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class n0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.work.impl.t f65795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.work.impl.z f65796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f65797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f65798d;

    public n0(@qd.l androidx.work.impl.t processor, @qd.l androidx.work.impl.z token, boolean z10, int i10) {
        Intrinsics.p(processor, "processor");
        Intrinsics.p(token, "token");
        this.f65795a = processor;
        this.f65796b = token;
        this.f65797c = z10;
        this.f65798d = i10;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f65797c) {
            this.f65795a.t(this.f65796b, this.f65798d);
        } else {
            this.f65795a.u(this.f65796b, this.f65798d);
        }
        androidx.work.d0 d0VarE = androidx.work.d0.e();
        androidx.work.d0.i("StopWorkRunnable");
        this.f65796b.a().f();
        d0VarE.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n0(@qd.l androidx.work.impl.t processor, @qd.l androidx.work.impl.z token, boolean z10) {
        this(processor, token, z10, z0.f65978p);
        Intrinsics.p(processor, "processor");
        Intrinsics.p(token, "token");
    }
}