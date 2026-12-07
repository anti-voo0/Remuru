package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HeightInLinesModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\r*\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/text/o4;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/text/v4;", "Landroidx/compose/ui/text/v4;", "textStyle", "", "minLines", "maxLines", "<init>", "(Landroidx/compose/ui/text/v4;II)V", "e", "()Landroidx/compose/foundation/text/v4;", "node", "", "f", "(Landroidx/compose/foundation/text/v4;)V", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "Landroidx/compose/ui/text/v4;", "d", "I", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class o4 extends androidx.compose.ui.node.g1<v4> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f15064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f15066e;

    public o4(@qd.l androidx.compose.ui.text.v4 v4Var, int i10, int i11) {
        this.f15064c = v4Var;
        this.f15065d = i10;
        this.f15066e = i11;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("heightInLines");
        n2Var.b().c("minLines", Integer.valueOf(this.f15065d));
        n2Var.b().c("maxLines", Integer.valueOf(this.f15066e));
        n2Var.b().c("textStyle", this.f15064c);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public v4 a() {
        return new v4(this.f15064c, this.f15065d, this.f15066e);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o4)) {
            return false;
        }
        o4 o4Var = (o4) obj;
        return Intrinsics.g(this.f15064c, o4Var.f15064c) && this.f15065d == o4Var.f15065d && this.f15066e == o4Var.f15066e;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l v4 v4Var) {
        v4Var.qc(this.f15064c, this.f15065d, this.f15066e);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return (((this.f15064c.hashCode() * 31) + this.f15065d) * 31) + this.f15066e;
    }
}