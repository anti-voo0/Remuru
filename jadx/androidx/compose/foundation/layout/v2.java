package androidx.compose.foundation.layout;

import kotlin.Metadata;

/* JADX INFO: compiled from: WindowInsets.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/layout/v2;", "Landroidx/compose/foundation/layout/qa;", "", "leftVal", "topVal", "rightVal", "bottomVal", "<init>", "(IIII)V", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "layoutDirection", "d", "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;)I", "a", "(Landroidx/compose/ui/unit/e;)I", "b", "c", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "I", "e", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class v2 implements qa {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f10573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f10574e;

    public v2(int i10, int i11, int i12, int i13) {
        this.f10571b = i10;
        this.f10572c = i11;
        this.f10573d = i12;
        this.f10574e = i13;
    }

    @Override // androidx.compose.foundation.layout.qa
    public int a(@qd.l androidx.compose.ui.unit.e eVar) {
        return this.f10572c;
    }

    @Override // androidx.compose.foundation.layout.qa
    public int b(@qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar) {
        return this.f10573d;
    }

    @Override // androidx.compose.foundation.layout.qa
    public int c(@qd.l androidx.compose.ui.unit.e eVar) {
        return this.f10574e;
    }

    @Override // androidx.compose.foundation.layout.qa
    public int d(@qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar) {
        return this.f10571b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v2)) {
            return false;
        }
        v2 v2Var = (v2) obj;
        return this.f10571b == v2Var.f10571b && this.f10572c == v2Var.f10572c && this.f10573d == v2Var.f10573d && this.f10574e == v2Var.f10574e;
    }

    public int hashCode() {
        return (((((this.f10571b * 31) + this.f10572c) * 31) + this.f10573d) * 31) + this.f10574e;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("Insets(left=");
        sb2.append(this.f10571b);
        sb2.append(", top=");
        sb2.append(this.f10572c);
        sb2.append(", right=");
        sb2.append(this.f10573d);
        sb2.append(", bottom=");
        return androidx.collection.j0.a(sb2, this.f10574e, ')');
    }
}