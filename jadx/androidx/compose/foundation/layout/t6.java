package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WindowInsets.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/compose/foundation/layout/t6;", "Landroidx/compose/foundation/layout/g8;", "Landroidx/compose/foundation/layout/qa;", "insets", "Landroidx/compose/ui/unit/e;", "density", "<init>", "(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/unit/e;)V", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/i;", "b", "(Landroidx/compose/ui/unit/x;)F", "d", "()F", "c", "a", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/foundation/layout/qa;", "e", "()Landroidx/compose/foundation/layout/qa;", "Landroidx/compose/ui/unit/e;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsets.kt\nandroidx/compose/foundation/layout/InsetsPaddingValues\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,720:1\n1#2:721\n*E\n"})
final class t6 implements g8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final qa f10468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.e f10469c;

    public t6(@qd.l qa qaVar, @qd.l androidx.compose.ui.unit.e eVar) {
        this.f10468b = qaVar;
        this.f10469c = eVar;
    }

    @Override // androidx.compose.foundation.layout.g8
    public float a() {
        androidx.compose.ui.unit.e eVar = this.f10469c;
        return eVar.I4(this.f10468b.c(eVar));
    }

    @Override // androidx.compose.foundation.layout.g8
    public float b(@qd.l androidx.compose.ui.unit.x xVar) {
        androidx.compose.ui.unit.e eVar = this.f10469c;
        return eVar.I4(this.f10468b.d(eVar, xVar));
    }

    @Override // androidx.compose.foundation.layout.g8
    public float c(@qd.l androidx.compose.ui.unit.x xVar) {
        androidx.compose.ui.unit.e eVar = this.f10469c;
        return eVar.I4(this.f10468b.b(eVar, xVar));
    }

    @Override // androidx.compose.foundation.layout.g8
    public float d() {
        androidx.compose.ui.unit.e eVar = this.f10469c;
        return eVar.I4(this.f10468b.a(eVar));
    }

    @qd.l
    public final qa e() {
        return this.f10468b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t6)) {
            return false;
        }
        t6 t6Var = (t6) obj;
        return Intrinsics.g(this.f10468b, t6Var.f10468b) && Intrinsics.g(this.f10469c, t6Var.f10469c);
    }

    public int hashCode() {
        return this.f10469c.hashCode() + (this.f10468b.hashCode() * 31);
    }

    @qd.l
    public String toString() {
        return "InsetsPaddingValues(insets=" + this.f10468b + ", density=" + this.f10469c + ')';
    }
}