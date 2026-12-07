package androidx.compose.ui.draw;

import androidx.compose.animation.c1;
import androidx.compose.animation.y2;
import androidx.compose.foundation.g4;
import androidx.compose.foundation.j1;
import androidx.compose.foundation.s1;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.j3;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Shadow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ \u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u0010*\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b$\u0010#JB\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b/\u00100R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001a\u00101\u001a\u0004\b2\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u00106\u001a\u0004\b7\u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u00108\u001a\u0004\b9\u0010#R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b \u00108\u001a\u0004\b:\u0010#¨\u0006;"}, d2 = {"Landroidx/compose/ui/draw/e0;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/graphics/v1;", "Landroidx/compose/ui/unit/i;", "elevation", "Landroidx/compose/ui/graphics/j5;", "shape", "", "clip", "Landroidx/compose/ui/graphics/h2;", "ambientColor", "spotColor", "<init>", "(FLandroidx/compose/ui/graphics/j5;ZJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/j3;", "", "Lkotlin/ExtensionFunctionType;", "n", "()Lkotlin/jvm/functions/Function1;", "m", "()Landroidx/compose/ui/graphics/v1;", "node", "u", "(Landroidx/compose/ui/graphics/v1;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "e", "()F", "f", "()Landroidx/compose/ui/graphics/j5;", "g", "()Z", "h", "()J", "j", "k", "(FLandroidx/compose/ui/graphics/j5;ZJJ)Landroidx/compose/ui/draw/e0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "F", "r", "d", "Landroidx/compose/ui/graphics/j5;", "s", "Z", "q", "J", "p", "t", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class e0 extends g1<v1> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f31923h = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f31924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final j5 f31925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f31926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f31927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f31928g;

    /* JADX INFO: compiled from: Shadow.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/j3;", "", "d", "(Landroidx/compose/ui/graphics/j3;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<j3, Unit> {
        a() {
            super(1);
        }

        public final void d(j3 j3Var) {
            j3Var.U(j3Var.va(e0.this.r()));
            j3Var.Y4(e0.this.s());
            j3Var.Q(e0.this.q());
            j3Var.m0(e0.this.p());
            j3Var.o0(e0.this.t());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(j3 j3Var) {
            d(j3Var);
            return Unit.f107790a;
        }
    }

    public /* synthetic */ e0(float f10, j5 j5Var, boolean z10, long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, j5Var, z10, j10, j11);
    }

    public static e0 l(e0 e0Var, float f10, j5 j5Var, boolean z10, long j10, long j11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = e0Var.f31924c;
        }
        if ((i10 & 2) != 0) {
            j5Var = e0Var.f31925d;
        }
        if ((i10 & 4) != 0) {
            z10 = e0Var.f31926e;
        }
        if ((i10 & 8) != 0) {
            j10 = e0Var.f31927f;
        }
        if ((i10 & 16) != 0) {
            j11 = e0Var.f31928g;
        }
        long j12 = j11;
        e0Var.getClass();
        boolean z11 = z10;
        return new e0(f10, j5Var, z11, j10, j12);
    }

    private final Function1<j3, Unit> n() {
        return new a();
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        n2Var.d("shadow");
        g4.a(this.f31924c, n2Var.b(), "elevation", n2Var).c("shape", this.f31925d);
        s1.a(this.f31926e, n2Var.b(), "clip", n2Var).c("ambientColor", h2.n(this.f31927f));
        n2Var.b().c("spotColor", h2.n(this.f31928g));
    }

    public final float e() {
        return this.f31924c;
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return androidx.compose.ui.unit.i.l(this.f31924c, e0Var.f31924c) && Intrinsics.g(this.f31925d, e0Var.f31925d) && this.f31926e == e0Var.f31926e && h2.y(this.f31927f, e0Var.f31927f) && ULong.o(this.f31928g, e0Var.f31928g);
    }

    @qd.l
    public final j5 f() {
        return this.f31925d;
    }

    public final boolean g() {
        return this.f31926e;
    }

    public final long h() {
        return this.f31927f;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return ULong.u(this.f31928g) + ((h2.K(this.f31927f) + y2.a(this.f31926e, (this.f31925d.hashCode() + (Float.hashCode(this.f31924c) * 31)) * 31, 31)) * 31);
    }

    public final long j() {
        return this.f31928g;
    }

    @qd.l
    public final e0 k(float f10, @qd.l j5 j5Var, boolean z10, long j10, long j11) {
        return new e0(f10, j5Var, z10, j10, j11);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public v1 a() {
        return new v1(new a());
    }

    public final long p() {
        return this.f31927f;
    }

    public final boolean q() {
        return this.f31926e;
    }

    public final float r() {
        return this.f31924c;
    }

    @qd.l
    public final j5 s() {
        return this.f31925d;
    }

    public final long t() {
        return this.f31928g;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        j1.a(this.f31924c, sb2, ", shape=");
        sb2.append(this.f31925d);
        sb2.append(", clip=");
        sb2.append(this.f31926e);
        sb2.append(", ambientColor=");
        c1.a(this.f31927f, sb2, ", spotColor=");
        sb2.append((Object) h2.L(this.f31928g));
        sb2.append(')');
        return sb2.toString();
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l v1 v1Var) throws Throwable {
        v1Var.ic(new a());
        v1Var.hc();
    }

    private e0(float f10, j5 j5Var, boolean z10, long j10, long j11) {
        this.f31924c = f10;
        this.f31925d = j5Var;
        this.f31926e = z10;
        this.f31927f = j10;
        this.f31928g = j11;
    }
}