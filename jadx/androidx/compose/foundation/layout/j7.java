package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WindowInsets.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b \u0010\u0018¨\u0006!"}, d2 = {"Landroidx/compose/foundation/layout/j7;", "Landroidx/compose/foundation/layout/qa;", "insets", "Landroidx/compose/foundation/layout/cc;", "sides", "<init>", "(Landroidx/compose/foundation/layout/qa;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "layoutDirection", "", "d", "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;)I", "a", "(Landroidx/compose/ui/unit/e;)I", "b", "c", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/foundation/layout/qa;", "e", "()Landroidx/compose/foundation/layout/qa;", "I", "f", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class j7 implements qa {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final qa f10091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10092c;

    public /* synthetic */ j7(qa qaVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(qaVar, i10);
    }

    @Override // androidx.compose.foundation.layout.qa
    public int a(@qd.l androidx.compose.ui.unit.e eVar) {
        int i10 = this.f10092c;
        cc.f9823b.getClass();
        if (cc.q(i10, cc.k())) {
            return this.f10091b.a(eVar);
        }
        return 0;
    }

    @Override // androidx.compose.foundation.layout.qa
    public int b(@qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar) {
        int iD;
        if (xVar == androidx.compose.ui.unit.x.Ltr) {
            cc.f9823b.getClass();
            iD = cc.c();
        } else {
            cc.f9823b.getClass();
            iD = cc.d();
        }
        if (cc.q(this.f10092c, iD)) {
            return this.f10091b.b(eVar, xVar);
        }
        return 0;
    }

    @Override // androidx.compose.foundation.layout.qa
    public int c(@qd.l androidx.compose.ui.unit.e eVar) {
        int i10 = this.f10092c;
        cc.f9823b.getClass();
        if (cc.q(i10, cc.e())) {
            return this.f10091b.c(eVar);
        }
        return 0;
    }

    @Override // androidx.compose.foundation.layout.qa
    public int d(@qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar) {
        int iB;
        if (xVar == androidx.compose.ui.unit.x.Ltr) {
            cc.f9823b.getClass();
            iB = cc.a();
        } else {
            cc.f9823b.getClass();
            iB = cc.b();
        }
        if (cc.q(this.f10092c, iB)) {
            return this.f10091b.d(eVar, xVar);
        }
        return 0;
    }

    @qd.l
    public final qa e() {
        return this.f10091b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j7)) {
            return false;
        }
        j7 j7Var = (j7) obj;
        return Intrinsics.g(this.f10091b, j7Var.f10091b) && this.f10092c == j7Var.f10092c;
    }

    public final int f() {
        return this.f10092c;
    }

    public int hashCode() {
        return Integer.hashCode(this.f10092c) + (this.f10091b.hashCode() * 31);
    }

    @qd.l
    public String toString() {
        return "(" + this.f10091b + " only " + ((Object) cc.t(this.f10092c)) + ')';
    }

    private j7(qa qaVar, int i10) {
        this.f10091b = qaVar;
        this.f10092c = i10;
    }
}