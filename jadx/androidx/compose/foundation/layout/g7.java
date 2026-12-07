package androidx.compose.foundation.layout;

import kotlin.Metadata;

/* JADX INFO: compiled from: RowColumnImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\f*\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/compose/foundation/layout/g7;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/layout/h7;", "", "weight", "", "fill", "<init>", "(FZ)V", "e", "()Landroidx/compose/foundation/layout/h7;", "node", "", "h", "(Landroidx/compose/foundation/layout/h7;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "F", "g", "()F", "d", "Z", "f", "()Z", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class g7 extends androidx.compose.ui.node.g1<h7> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f9991e = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f9992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f9993d;

    public g7(float f10, boolean z10) {
        this.f9992c = f10;
        this.f9993d = z10;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("weight");
        n2Var.e(Float.valueOf(this.f9992c));
        n2Var.b().c("weight", Float.valueOf(this.f9992c));
        n2Var.b().c("fill", Boolean.valueOf(this.f9993d));
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public h7 a() {
        return new h7(this.f9992c, this.f9993d);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        g7 g7Var = obj instanceof g7 ? (g7) obj : null;
        return g7Var != null && this.f9992c == g7Var.f9992c && this.f9993d == g7Var.f9993d;
    }

    public final boolean f() {
        return this.f9993d;
    }

    public final float g() {
        return this.f9992c;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l h7 h7Var) {
        h7Var.kc(this.f9992c);
        h7Var.jc(this.f9993d);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return Boolean.hashCode(this.f9993d) + (Float.hashCode(this.f9992c) * 31);
    }
}