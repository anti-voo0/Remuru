package androidx.compose.animation;

import androidx.camera.core.impl.r3;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnterExitTransition.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0081\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J>\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001f\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b!\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\"\u001a\u0004\b#\u0010\u0011¨\u0006$"}, d2 = {"Landroidx/compose/animation/d3;", "", "Landroidx/compose/ui/graphics/h2;", "initialColor", "targetColor", "Landroidx/compose/animation/core/z0;", "animationSpec", "", "matchParentSize", "<init>", "(JJLandroidx/compose/animation/core/z0;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()J", "b", "c", "()Landroidx/compose/animation/core/z0;", "d", "()Z", "e", "(JJLandroidx/compose/animation/core/z0;Z)Landroidx/compose/animation/d3;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "J", "h", "j", "Landroidx/compose/animation/core/z0;", "g", "Z", "i", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f7085e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f7086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f7087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> f7088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f7089d;

    public /* synthetic */ d3(long j10, long j11, androidx.compose.animation.core.z0 z0Var, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, z0Var, z10);
    }

    public static d3 f(d3 d3Var, long j10, long j11, androidx.compose.animation.core.z0 z0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = d3Var.f7086a;
        }
        long j12 = j10;
        if ((i10 & 2) != 0) {
            j11 = d3Var.f7087b;
        }
        long j13 = j11;
        if ((i10 & 4) != 0) {
            z0Var = d3Var.f7088c;
        }
        androidx.compose.animation.core.z0 z0Var2 = z0Var;
        if ((i10 & 8) != 0) {
            z10 = d3Var.f7089d;
        }
        d3Var.getClass();
        return new d3(j12, j13, z0Var2, z10);
    }

    public final long a() {
        return this.f7086a;
    }

    public final long b() {
        return this.f7087b;
    }

    @qd.l
    public final androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> c() {
        return this.f7088c;
    }

    public final boolean d() {
        return this.f7089d;
    }

    @qd.l
    public final d3 e(long j10, long j11, @qd.l androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> z0Var, boolean z10) {
        return new d3(j10, j11, z0Var, z10);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d3)) {
            return false;
        }
        d3 d3Var = (d3) obj;
        return androidx.compose.ui.graphics.h2.y(this.f7086a, d3Var.f7086a) && ULong.o(this.f7087b, d3Var.f7087b) && Intrinsics.g(this.f7088c, d3Var.f7088c) && this.f7089d == d3Var.f7089d;
    }

    @qd.l
    public final androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> g() {
        return this.f7088c;
    }

    public final long h() {
        return this.f7086a;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f7089d) + ((this.f7088c.hashCode() + d1.a(this.f7087b, androidx.compose.ui.graphics.h2.K(this.f7086a) * 31, 31)) * 31);
    }

    public final boolean i() {
        return this.f7089d;
    }

    public final long j() {
        return this.f7087b;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("Veil(initialColor=");
        c1.a(this.f7086a, sb2, ", targetColor=");
        c1.a(this.f7087b, sb2, ", animationSpec=");
        sb2.append(this.f7088c);
        sb2.append(", matchParentSize=");
        return r3.a(sb2, this.f7089d, ')');
    }

    private d3(long j10, long j11, androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> z0Var, boolean z10) {
        this.f7086a = j10;
        this.f7087b = j11;
        this.f7088c = z0Var;
        this.f7089d = z10;
    }
}