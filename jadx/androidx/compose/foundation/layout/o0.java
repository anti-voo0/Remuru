package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BoxWithConstraints.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u001c\u0010\u001d\u001a\u00020\u001a*\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001bH\u0097\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020\u001a*\u00020\u001aH\u0097\u0001¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010#\u001a\u0004\b$\u0010\fR\u0014\u0010(\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010'R\u0014\u0010,\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010'R\u0014\u0010.\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010'¨\u0006/"}, d2 = {"Landroidx/compose/foundation/layout/o0;", "Landroidx/compose/foundation/layout/n0;", "Landroidx/compose/foundation/layout/h0;", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/c;", "constraints", "<init>", "(Landroidx/compose/ui/unit/e;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "h", "()Landroidx/compose/ui/unit/e;", "i", "()J", "o", "(Landroidx/compose/ui/unit/e;J)Landroidx/compose/foundation/layout/o0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/g0;", "Landroidx/compose/ui/e;", "alignment", "c", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/e;)Landroidx/compose/ui/g0;", "f", "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;", "b", "Landroidx/compose/ui/unit/e;", "J", "j", "Landroidx/compose/ui/unit/i;", "m", "()F", "minWidth", "k", "maxWidth", "n", "minHeight", "l", "maxHeight", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBoxWithConstraints.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoxWithConstraints.kt\nandroidx/compose/foundation/layout/BoxWithConstraintsScopeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n1#2:130\n*E\n"})
final class o0 implements n0, h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ i0 f10291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.e f10292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f10293c;

    public /* synthetic */ o0(androidx.compose.ui.unit.e eVar, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, j10);
    }

    private final androidx.compose.ui.unit.e h() {
        return this.f10292b;
    }

    public static o0 p(o0 o0Var, androidx.compose.ui.unit.e eVar, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = o0Var.f10292b;
        }
        if ((i10 & 2) != 0) {
            j10 = o0Var.f10293c;
        }
        o0Var.getClass();
        return new o0(eVar, j10);
    }

    @Override // androidx.compose.foundation.layout.h0
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 c(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.ui.e eVar) {
        return this.f10291a.c(g0Var, eVar);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return Intrinsics.g(this.f10292b, o0Var.f10292b) && androidx.compose.ui.unit.c.g(this.f10293c, o0Var.f10293c);
    }

    @Override // androidx.compose.foundation.layout.h0
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 f(@qd.l androidx.compose.ui.g0 g0Var) {
        return this.f10291a.f(g0Var);
    }

    public int hashCode() {
        return Long.hashCode(this.f10293c) + (this.f10292b.hashCode() * 31);
    }

    public final long i() {
        return this.f10293c;
    }

    @Override // androidx.compose.foundation.layout.n0
    public long j() {
        return this.f10293c;
    }

    @Override // androidx.compose.foundation.layout.n0
    public float k() {
        androidx.compose.ui.unit.e eVar = this.f10292b;
        if (androidx.compose.ui.unit.c.j(this.f10293c)) {
            return eVar.I4(androidx.compose.ui.unit.c.p(this.f10293c));
        }
        androidx.compose.ui.unit.i.f37235b.getClass();
        return androidx.compose.ui.unit.i.f37237d;
    }

    @Override // androidx.compose.foundation.layout.n0
    public float l() {
        androidx.compose.ui.unit.e eVar = this.f10292b;
        if (androidx.compose.ui.unit.c.i(this.f10293c)) {
            return eVar.I4(androidx.compose.ui.unit.c.o(this.f10293c));
        }
        androidx.compose.ui.unit.i.f37235b.getClass();
        return androidx.compose.ui.unit.i.f37237d;
    }

    @Override // androidx.compose.foundation.layout.n0
    public float m() {
        return this.f10292b.I4(androidx.compose.ui.unit.c.r(this.f10293c));
    }

    @Override // androidx.compose.foundation.layout.n0
    public float n() {
        return this.f10292b.I4(androidx.compose.ui.unit.c.q(this.f10293c));
    }

    @qd.l
    public final o0 o(@qd.l androidx.compose.ui.unit.e eVar, long j10) {
        return new o0(eVar, j10);
    }

    @qd.l
    public String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.f10292b + ", constraints=" + ((Object) androidx.compose.ui.unit.c.w(this.f10293c)) + ')';
    }

    private o0(androidx.compose.ui.unit.e eVar, long j10) {
        this.f10291a = i0.f10045a;
        this.f10292b = eVar;
        this.f10293c = j10;
    }
}