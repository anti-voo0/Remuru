package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WindowInsets.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/layout/l2;", "Landroidx/compose/foundation/layout/qa;", "included", "excluded", "<init>", "(Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/qa;)V", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "layoutDirection", "", "d", "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;)I", "a", "(Landroidx/compose/ui/unit/e;)I", "b", "c", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/foundation/layout/qa;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class l2 implements qa {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final qa f10203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final qa f10204c;

    public l2(@qd.l qa qaVar, @qd.l qa qaVar2) {
        this.f10203b = qaVar;
        this.f10204c = qaVar2;
    }

    @Override // androidx.compose.foundation.layout.qa
    public int a(@qd.l androidx.compose.ui.unit.e eVar) {
        int iA = this.f10203b.a(eVar) - this.f10204c.a(eVar);
        if (iA < 0) {
            return 0;
        }
        return iA;
    }

    @Override // androidx.compose.foundation.layout.qa
    public int b(@qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar) {
        int iB = this.f10203b.b(eVar, xVar) - this.f10204c.b(eVar, xVar);
        if (iB < 0) {
            return 0;
        }
        return iB;
    }

    @Override // androidx.compose.foundation.layout.qa
    public int c(@qd.l androidx.compose.ui.unit.e eVar) {
        int iC = this.f10203b.c(eVar) - this.f10204c.c(eVar);
        if (iC < 0) {
            return 0;
        }
        return iC;
    }

    @Override // androidx.compose.foundation.layout.qa
    public int d(@qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar) {
        int iD = this.f10203b.d(eVar, xVar) - this.f10204c.d(eVar, xVar);
        if (iD < 0) {
            return 0;
        }
        return iD;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l2)) {
            return false;
        }
        l2 l2Var = (l2) obj;
        return Intrinsics.g(l2Var.f10203b, this.f10203b) && Intrinsics.g(l2Var.f10204c, this.f10204c);
    }

    public int hashCode() {
        return this.f10204c.hashCode() + (this.f10203b.hashCode() * 31);
    }

    @qd.l
    public String toString() {
        return "(" + this.f10203b + " - " + this.f10204c + ')';
    }
}