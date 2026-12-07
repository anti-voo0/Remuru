package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: GapComposer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\f\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/f3;", "", "Landroidx/compose/runtime/m6;", "scope", "", "location", "instances", "<init>", "(Landroidx/compose/runtime/m6;ILjava/lang/Object;)V", "", "d", "()Z", "a", "Landroidx/compose/runtime/m6;", "c", "()Landroidx/compose/runtime/m6;", "b", "I", "()I", "f", "(I)V", "Ljava/lang/Object;", "()Ljava/lang/Object;", "e", "(Ljava/lang/Object;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final m6 f30415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private Object f30417c;

    public f3(@qd.l m6 m6Var, int i10, @qd.m Object obj) {
        this.f30415a = m6Var;
        this.f30416b = i10;
        this.f30417c = obj;
    }

    @qd.m
    public final Object a() {
        return this.f30417c;
    }

    public final int b() {
        return this.f30416b;
    }

    @qd.l
    public final m6 c() {
        return this.f30415a;
    }

    public final boolean d() {
        return this.f30415a.B(this.f30417c);
    }

    public final void e(@qd.m Object obj) {
        this.f30417c = obj;
    }

    public final void f(int i10) {
        this.f30416b = i10;
    }
}