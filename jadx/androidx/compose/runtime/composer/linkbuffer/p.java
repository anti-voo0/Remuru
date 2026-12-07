package androidx.compose.runtime.composer.linkbuffer;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\n\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0011¨\u0006\u0017"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/p;", "Landroidx/compose/runtime/composer/linkbuffer/i0;", "parent", "", "index", "<init>", "(Landroidx/compose/runtime/composer/linkbuffer/i0;I)V", "Landroidx/compose/runtime/composer/linkbuffer/t;", "addressSpace", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/t;)Ljava/lang/Object;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/runtime/composer/linkbuffer/i0;", "c", "()Landroidx/compose/runtime/composer/linkbuffer/i0;", "b", "I", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class p extends i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final i0 f30103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f30104b;

    public p(@qd.l i0 i0Var, int i10) {
        super(null);
        this.f30103a = i0Var;
        this.f30104b = i10;
    }

    @Override // androidx.compose.runtime.composer.linkbuffer.i0
    @qd.l
    public Object a(@qd.l t tVar) {
        return new k0(this.f30103a.a(tVar), this.f30104b);
    }

    public final int b() {
        return this.f30104b;
    }

    @qd.l
    public final i0 c() {
        return this.f30103a;
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.g(pVar.f30103a, this.f30103a) && pVar.f30104b == this.f30104b;
    }

    public int hashCode() {
        return this.f30103a.hashCode() + (this.f30104b * 31);
    }
}