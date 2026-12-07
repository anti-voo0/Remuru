package androidx.core.os;

import android.os.Bundle;
import android.os.CancellationSignal;
import androidx.annotation.c1;
import androidx.annotation.x0;
import androidx.core.os.n0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Profiling.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002B\t\b\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H%¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00028\u0000H%¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H%¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/core/os/n0;", "T", "", "<init>", "()V", "", "tag", "f", "(Ljava/lang/String;)Landroidx/core/os/n0;", "Landroid/os/CancellationSignal;", "cancellationSignal", "e", "(Landroid/os/CancellationSignal;)Landroidx/core/os/n0;", "Landroidx/core/os/m0;", "a", "()Landroidx/core/os/m0;", "", "c", "()I", "d", "()Landroidx/core/os/n0;", "Landroid/os/Bundle;", "b", "()Landroid/os/Bundle;", "Ljava/lang/String;", "mTag", "Landroid/os/CancellationSignal;", "mCancellationSignal", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@x0(api = 35)
public abstract class n0<T extends n0<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private String f43251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private CancellationSignal f43252b;

    @qd.l
    public final m0 a() {
        return new m0(c(), b(), this.f43251a, this.f43252b);
    }

    @qd.l
    @c1({c1.a.SUBCLASSES})
    protected abstract Bundle b();

    @c1({c1.a.SUBCLASSES})
    protected abstract int c();

    @qd.l
    @c1({c1.a.SUBCLASSES})
    protected abstract T d();

    @qd.l
    public final T e(@qd.l CancellationSignal cancellationSignal) {
        Intrinsics.p(cancellationSignal, "cancellationSignal");
        this.f43252b = cancellationSignal;
        return (T) d();
    }

    @qd.l
    public final T f(@qd.l String tag) {
        Intrinsics.p(tag, "tag");
        this.f43251a = tag;
        return (T) d();
    }
}