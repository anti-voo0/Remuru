package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: GapComposer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0011\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/runtime/s2;", "Landroidx/compose/runtime/g7;", "Landroidx/compose/runtime/f7;", "wrapped", "", "afterGroupIndex", "<init>", "(Landroidx/compose/runtime/f7;I)V", "a", "Landroidx/compose/runtime/f7;", "()Landroidx/compose/runtime/f7;", "b", "(Landroidx/compose/runtime/f7;)V", "I", "c", "()I", "d", "(I)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public class s2 implements g7 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f31094c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private f7 f31095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f31096b;

    public s2(@qd.l f7 f7Var, int i10) {
        this.f31095a = f7Var;
        this.f31096b = i10;
    }

    @Override // androidx.compose.runtime.g7
    @qd.l
    public f7 a() {
        return this.f31095a;
    }

    @Override // androidx.compose.runtime.g7
    public void b(@qd.l f7 f7Var) {
        this.f31095a = f7Var;
    }

    public final int c() {
        return this.f31096b;
    }

    public final void d(int i10) {
        this.f31096b = i10;
    }
}