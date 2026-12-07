package androidx.compose.foundation.lazy;

import androidx.compose.runtime.d9;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LazyItemScopeImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u0010*\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b$\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Landroidx/compose/foundation/lazy/w1;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/lazy/y1;", "", "fraction", "Landroidx/compose/runtime/d9;", "", "widthState", "heightState", "", "inspectorName", "<init>", "(FLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Ljava/lang/String;)V", "e", "()Landroidx/compose/foundation/lazy/y1;", "node", "", "k", "(Landroidx/compose/foundation/lazy/y1;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "F", "f", "()F", "d", "Landroidx/compose/runtime/d9;", "j", "()Landroidx/compose/runtime/d9;", "g", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class w1 extends androidx.compose.ui.node.g1<y1> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f12201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final d9<Integer> f12202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final d9<Integer> f12203e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final String f12204f;

    public w1(float f10, @qd.m d9<Integer> d9Var, @qd.m d9<Integer> d9Var2, @qd.l String str) {
        this.f12201c = f10;
        this.f12202d = d9Var;
        this.f12203e = d9Var2;
        this.f12204f = str;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        n2Var.d(this.f12204f);
        n2Var.e(Float.valueOf(this.f12201c));
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public y1 a() {
        return new y1(this.f12201c, this.f12202d, this.f12203e);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w1)) {
            return false;
        }
        w1 w1Var = (w1) obj;
        return this.f12201c == w1Var.f12201c && Intrinsics.g(this.f12202d, w1Var.f12202d) && Intrinsics.g(this.f12203e, w1Var.f12203e);
    }

    public final float f() {
        return this.f12201c;
    }

    @qd.m
    public final d9<Integer> g() {
        return this.f12203e;
    }

    @qd.l
    public final String h() {
        return this.f12204f;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        d9<Integer> d9Var = this.f12202d;
        int iHashCode = (d9Var != null ? d9Var.hashCode() : 0) * 31;
        d9<Integer> d9Var2 = this.f12203e;
        return Float.hashCode(this.f12201c) + ((iHashCode + (d9Var2 != null ? d9Var2.hashCode() : 0)) * 31);
    }

    @qd.m
    public final d9<Integer> j() {
        return this.f12202d;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l y1 y1Var) {
        y1Var.lc(this.f12201c);
        y1Var.nc(this.f12202d);
        y1Var.mc(this.f12203e);
    }

    public /* synthetic */ w1(float f10, d9 d9Var, d9 d9Var2, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, (i10 & 2) != 0 ? null : d9Var, (i10 & 4) != 0 ? null : d9Var2, str);
    }
}