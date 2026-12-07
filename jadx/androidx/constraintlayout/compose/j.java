package androidx.constraintlayout.compose;

import androidx.camera.core.impl.r3;
import kotlin.Metadata;

/* JADX INFO: compiled from: MotionCarousel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012JB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000fJ\u001a\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\r\"\u0004\b\u001f\u0010 R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010!\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010$R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010!\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010$R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010'\u001a\u0004\b(\u0010\u0012\"\u0004\b)\u0010*R\"\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010'\u001a\u0004\b+\u0010\u0012\"\u0004\b,\u0010*¨\u0006-"}, d2 = {"Landroidx/constraintlayout/compose/j;", "", "Landroidx/constraintlayout/compose/u1;", "direction", "", "index", "targetIndex", "", "snapping", "animating", "<init>", "(Landroidx/constraintlayout/compose/u1;IIZZ)V", "a", "()Landroidx/constraintlayout/compose/u1;", "b", "()I", "c", "d", "()Z", "e", "f", "(Landroidx/constraintlayout/compose/u1;IIZZ)Landroidx/constraintlayout/compose/j;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/constraintlayout/compose/u1;", "i", "n", "(Landroidx/constraintlayout/compose/u1;)V", "I", "j", "o", "(I)V", "l", "q", "Z", "k", "p", "(Z)V", "h", "m", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private u1 f38085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f38086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f38087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f38088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f38089e;

    public j(@qd.l u1 u1Var, int i10, int i11, boolean z10, boolean z11) {
        this.f38085a = u1Var;
        this.f38086b = i10;
        this.f38087c = i11;
        this.f38088d = z10;
        this.f38089e = z11;
    }

    public static j g(j jVar, u1 u1Var, int i10, int i11, boolean z10, boolean z11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            u1Var = jVar.f38085a;
        }
        if ((i12 & 2) != 0) {
            i10 = jVar.f38086b;
        }
        if ((i12 & 4) != 0) {
            i11 = jVar.f38087c;
        }
        if ((i12 & 8) != 0) {
            z10 = jVar.f38088d;
        }
        if ((i12 & 16) != 0) {
            z11 = jVar.f38089e;
        }
        boolean z12 = z11;
        jVar.getClass();
        int i13 = i11;
        return new j(u1Var, i10, i13, z10, z12);
    }

    @qd.l
    public final u1 a() {
        return this.f38085a;
    }

    public final int b() {
        return this.f38086b;
    }

    public final int c() {
        return this.f38087c;
    }

    public final boolean d() {
        return this.f38088d;
    }

    public final boolean e() {
        return this.f38089e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f38085a == jVar.f38085a && this.f38086b == jVar.f38086b && this.f38087c == jVar.f38087c && this.f38088d == jVar.f38088d && this.f38089e == jVar.f38089e;
    }

    @qd.l
    public final j f(@qd.l u1 u1Var, int i10, int i11, boolean z10, boolean z11) {
        return new j(u1Var, i10, i11, z10, z11);
    }

    public final boolean h() {
        return this.f38089e;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f38089e) + androidx.compose.animation.y2.a(this.f38088d, androidx.compose.animation.core.r1.a(this.f38087c, androidx.compose.animation.core.r1.a(this.f38086b, this.f38085a.hashCode() * 31, 31), 31), 31);
    }

    @qd.l
    public final u1 i() {
        return this.f38085a;
    }

    public final int j() {
        return this.f38086b;
    }

    public final boolean k() {
        return this.f38088d;
    }

    public final int l() {
        return this.f38087c;
    }

    public final void m(boolean z10) {
        this.f38089e = z10;
    }

    public final void n(@qd.l u1 u1Var) {
        this.f38085a = u1Var;
    }

    public final void o(int i10) {
        this.f38086b = i10;
    }

    public final void p(boolean z10) {
        this.f38088d = z10;
    }

    public final void q(int i10) {
        this.f38087c = i10;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CarouselState(direction=");
        sb2.append(this.f38085a);
        sb2.append(", index=");
        sb2.append(this.f38086b);
        sb2.append(", targetIndex=");
        sb2.append(this.f38087c);
        sb2.append(", snapping=");
        sb2.append(this.f38088d);
        sb2.append(", animating=");
        return r3.a(sb2, this.f38089e, ')');
    }
}