package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WindowInsets.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/layout/l8;", "Landroidx/compose/foundation/layout/qa;", "Landroidx/compose/foundation/layout/g8;", "paddingValues", "<init>", "(Landroidx/compose/foundation/layout/g8;)V", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "layoutDirection", "", "d", "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;)I", "a", "(Landroidx/compose/ui/unit/e;)I", "b", "c", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/foundation/layout/g8;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsets.kt\nandroidx/compose/foundation/layout/PaddingValuesInsets\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,720:1\n1#2:721\n*E\n"})
final class l8 implements qa {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final g8 f10212b;

    public l8(@qd.l g8 g8Var) {
        this.f10212b = g8Var;
    }

    @Override // androidx.compose.foundation.layout.qa
    public int a(@qd.l androidx.compose.ui.unit.e eVar) {
        return eVar.f8(this.f10212b.d());
    }

    @Override // androidx.compose.foundation.layout.qa
    public int b(@qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar) {
        return eVar.f8(this.f10212b.c(xVar));
    }

    @Override // androidx.compose.foundation.layout.qa
    public int c(@qd.l androidx.compose.ui.unit.e eVar) {
        return eVar.f8(this.f10212b.a());
    }

    @Override // androidx.compose.foundation.layout.qa
    public int d(@qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar) {
        return eVar.f8(this.f10212b.b(xVar));
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l8) {
            return Intrinsics.g(((l8) obj).f10212b, this.f10212b);
        }
        return false;
    }

    public int hashCode() {
        return this.f10212b.hashCode();
    }

    @qd.l
    public String toString() {
        androidx.compose.ui.unit.x xVar = androidx.compose.ui.unit.x.Ltr;
        return "PaddingValues(" + ((Object) androidx.compose.ui.unit.i.s(this.f10212b.b(xVar))) + ", " + ((Object) androidx.compose.ui.unit.i.s(this.f10212b.d())) + ", " + ((Object) androidx.compose.ui.unit.i.s(this.f10212b.c(xVar))) + ", " + ((Object) androidx.compose.ui.unit.i.s(this.f10212b.a())) + ')';
    }
}