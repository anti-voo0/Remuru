package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: LinkComposer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0011\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/runtime/y3;", "Landroidx/compose/runtime/g7;", "Landroidx/compose/runtime/f7;", "wrapped", "Landroidx/compose/runtime/composer/linkbuffer/k;", "after", "<init>", "(Landroidx/compose/runtime/f7;Landroidx/compose/runtime/composer/linkbuffer/k;)V", "a", "Landroidx/compose/runtime/f7;", "()Landroidx/compose/runtime/f7;", "b", "(Landroidx/compose/runtime/f7;)V", "Landroidx/compose/runtime/composer/linkbuffer/k;", "c", "()Landroidx/compose/runtime/composer/linkbuffer/k;", "d", "(Landroidx/compose/runtime/composer/linkbuffer/k;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public class y3 implements g7 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f31633c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private f7 f31634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private androidx.compose.runtime.composer.linkbuffer.k f31635b;

    public y3(@qd.l f7 f7Var, @qd.l androidx.compose.runtime.composer.linkbuffer.k kVar) {
        this.f31634a = f7Var;
        this.f31635b = kVar;
    }

    @Override // androidx.compose.runtime.g7
    @qd.l
    public f7 a() {
        return this.f31634a;
    }

    @Override // androidx.compose.runtime.g7
    public void b(@qd.l f7 f7Var) {
        this.f31634a = f7Var;
    }

    @qd.l
    public final androidx.compose.runtime.composer.linkbuffer.k c() {
        return this.f31635b;
    }

    public final void d(@qd.l androidx.compose.runtime.composer.linkbuffer.k kVar) {
        this.f31635b = kVar;
    }
}