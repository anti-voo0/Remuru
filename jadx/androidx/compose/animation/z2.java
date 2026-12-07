package androidx.compose.animation;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnterExitTransition.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0081\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u0018\b\u0002\u0010\u0011\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010 \u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\u0004\u0012\u00020\u00100\u000eHÆ\u0003¢\u0006\u0004\b \u0010!Jp\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0018\b\u0002\u0010\u0011\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\u0004\u0012\u00020\u00100\u000eHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010+\u001a\u00020\f2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010-\u001a\u0004\b.\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010/\u001a\u0004\b0\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u00101\u001a\u0004\b2\u0010\u0019R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001a\u00103\u001a\u0004\b4\u0010\u001bR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001c\u00105\u001a\u0004\b6\u0010\u001dR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001e\u00107\u001a\u0004\b8\u0010\u001fR'\u0010\u0011\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\u0004\u0012\u00020\u00100\u000e8\u0006¢\u0006\f\n\u0004\b \u00109\u001a\u0004\b:\u0010!¨\u0006;"}, d2 = {"Landroidx/compose/animation/z2;", "", "Landroidx/compose/animation/u0;", "fade", "Landroidx/compose/animation/q2;", "slide", "Landroidx/compose/animation/b0;", "changeSize", "Landroidx/compose/animation/p1;", "scale", "Landroidx/compose/animation/d3;", "veil", "", "hold", "", "Landroidx/compose/animation/b3;", "Landroidx/compose/animation/a3;", "effectsMap", "<init>", "(Landroidx/compose/animation/u0;Landroidx/compose/animation/q2;Landroidx/compose/animation/b0;Landroidx/compose/animation/p1;Landroidx/compose/animation/d3;ZLjava/util/Map;)V", "a", "()Landroidx/compose/animation/u0;", "b", "()Landroidx/compose/animation/q2;", "c", "()Landroidx/compose/animation/b0;", "d", "()Landroidx/compose/animation/p1;", "e", "()Landroidx/compose/animation/d3;", "f", "()Z", "g", "()Ljava/util/Map;", "h", "(Landroidx/compose/animation/u0;Landroidx/compose/animation/q2;Landroidx/compose/animation/b0;Landroidx/compose/animation/p1;Landroidx/compose/animation/d3;ZLjava/util/Map;)Landroidx/compose/animation/z2;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/animation/u0;", "l", "Landroidx/compose/animation/q2;", "o", "Landroidx/compose/animation/b0;", "j", "Landroidx/compose/animation/p1;", "n", "Landroidx/compose/animation/d3;", "p", "Z", "m", "Ljava/util/Map;", "k", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class z2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f7720h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final u0 f7721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final q2 f7722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final b0 f7723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final p1 f7724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final d3 f7725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f7726f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Map<b3<?>, a3> f7727g;

    public z2() {
        this(null, null, null, null, null, false, null, 127, null);
    }

    public static z2 i(z2 z2Var, u0 u0Var, q2 q2Var, b0 b0Var, p1 p1Var, d3 d3Var, boolean z10, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            u0Var = z2Var.f7721a;
        }
        if ((i10 & 2) != 0) {
            q2Var = z2Var.f7722b;
        }
        if ((i10 & 4) != 0) {
            b0Var = z2Var.f7723c;
        }
        if ((i10 & 8) != 0) {
            p1Var = z2Var.f7724d;
        }
        if ((i10 & 16) != 0) {
            d3Var = z2Var.f7725e;
        }
        if ((i10 & 32) != 0) {
            z10 = z2Var.f7726f;
        }
        if ((i10 & 64) != 0) {
            map = z2Var.f7727g;
        }
        Map map2 = map;
        z2Var.getClass();
        boolean z11 = z10;
        d3 d3Var2 = d3Var;
        b0 b0Var2 = b0Var;
        return new z2(u0Var, q2Var, b0Var2, p1Var, d3Var2, z11, map2);
    }

    @qd.m
    public final u0 a() {
        return this.f7721a;
    }

    @qd.m
    public final q2 b() {
        return this.f7722b;
    }

    @qd.m
    public final b0 c() {
        return this.f7723c;
    }

    @qd.m
    public final p1 d() {
        return this.f7724d;
    }

    @qd.m
    public final d3 e() {
        return this.f7725e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z2)) {
            return false;
        }
        z2 z2Var = (z2) obj;
        return Intrinsics.g(this.f7721a, z2Var.f7721a) && Intrinsics.g(this.f7722b, z2Var.f7722b) && Intrinsics.g(this.f7723c, z2Var.f7723c) && Intrinsics.g(this.f7724d, z2Var.f7724d) && Intrinsics.g(this.f7725e, z2Var.f7725e) && this.f7726f == z2Var.f7726f && Intrinsics.g(this.f7727g, z2Var.f7727g);
    }

    public final boolean f() {
        return this.f7726f;
    }

    @qd.l
    public final Map<b3<?>, a3> g() {
        return this.f7727g;
    }

    @qd.l
    public final z2 h(@qd.m u0 u0Var, @qd.m q2 q2Var, @qd.m b0 b0Var, @qd.m p1 p1Var, @qd.m d3 d3Var, boolean z10, @qd.l Map<b3<?>, ? extends a3> map) {
        return new z2(u0Var, q2Var, b0Var, p1Var, d3Var, z10, map);
    }

    public int hashCode() {
        u0 u0Var = this.f7721a;
        int iHashCode = (u0Var == null ? 0 : u0Var.hashCode()) * 31;
        q2 q2Var = this.f7722b;
        int iHashCode2 = (iHashCode + (q2Var == null ? 0 : q2Var.hashCode())) * 31;
        b0 b0Var = this.f7723c;
        int iHashCode3 = (iHashCode2 + (b0Var == null ? 0 : b0Var.hashCode())) * 31;
        p1 p1Var = this.f7724d;
        int iHashCode4 = (iHashCode3 + (p1Var == null ? 0 : p1Var.hashCode())) * 31;
        d3 d3Var = this.f7725e;
        return this.f7727g.hashCode() + y2.a(this.f7726f, (iHashCode4 + (d3Var != null ? d3Var.hashCode() : 0)) * 31, 31);
    }

    @qd.m
    public final b0 j() {
        return this.f7723c;
    }

    @qd.l
    public final Map<b3<?>, a3> k() {
        return this.f7727g;
    }

    @qd.m
    public final u0 l() {
        return this.f7721a;
    }

    public final boolean m() {
        return this.f7726f;
    }

    @qd.m
    public final p1 n() {
        return this.f7724d;
    }

    @qd.m
    public final q2 o() {
        return this.f7722b;
    }

    @qd.m
    public final d3 p() {
        return this.f7725e;
    }

    @qd.l
    public String toString() {
        return "TransitionData(fade=" + this.f7721a + ", slide=" + this.f7722b + ", changeSize=" + this.f7723c + ", scale=" + this.f7724d + ", veil=" + this.f7725e + ", hold=" + this.f7726f + ", effectsMap=" + this.f7727g + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public z2(@qd.m u0 u0Var, @qd.m q2 q2Var, @qd.m b0 b0Var, @qd.m p1 p1Var, @qd.m d3 d3Var, boolean z10, @qd.l Map<b3<?>, ? extends a3> map) {
        this.f7721a = u0Var;
        this.f7722b = q2Var;
        this.f7723c = b0Var;
        this.f7724d = p1Var;
        this.f7725e = d3Var;
        this.f7726f = z10;
        this.f7727g = map;
    }

    public /* synthetic */ z2(u0 u0Var, q2 q2Var, b0 b0Var, p1 p1Var, d3 d3Var, boolean z10, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : u0Var, (i10 & 2) != 0 ? null : q2Var, (i10 & 4) != 0 ? null : b0Var, (i10 & 8) != 0 ? null : p1Var, (i10 & 16) != 0 ? null : d3Var, (i10 & 32) != 0 ? false : z10, (i10 & 64) != 0 ? MapsKt.z() : map);
    }
}