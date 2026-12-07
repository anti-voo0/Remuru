package androidx.compose.ui.graphics.shadow;

import androidx.annotation.x;
import androidx.compose.animation.c1;
import androidx.compose.animation.core.r1;
import androidx.compose.animation.v0;
import androidx.compose.foundation.h4;
import androidx.compose.foundation.j1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.l5;
import androidx.compose.ui.graphics.n1;
import androidx.compose.ui.graphics.x1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Shadow.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BE\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010BA\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0003\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0011BC\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0003\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001f\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b%\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b+\u0010(R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b'\u0010,\u001a\u0004\b)\u0010-R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b#\u0010\"¨\u0006."}, d2 = {"Landroidx/compose/ui/graphics/shadow/l;", "", "Landroidx/compose/ui/unit/i;", "radius", "spread", "Landroidx/compose/ui/unit/k;", "offset", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/ui/graphics/x1;", "brush", "", "alpha", "Landroidx/compose/ui/graphics/n1;", "blendMode", "<init>", "(FFJJLandroidx/compose/ui/graphics/x1;FILkotlin/jvm/internal/DefaultConstructorMarker;)V", "(FLandroidx/compose/ui/graphics/x1;FJFILkotlin/jvm/internal/DefaultConstructorMarker;)V", "(FJFJFILkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "()Landroidx/compose/ui/graphics/shadow/l;", "i", "F", "g", "()F", "b", "h", "c", "J", "f", "()J", "d", "I", "e", "Landroidx/compose/ui/graphics/x1;", "()Landroidx/compose/ui/graphics/x1;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShadow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Shadow.kt\nandroidx/compose/ui/graphics/shadow/Shadow\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,214:1\n118#2:215\n118#2:217\n635#3:216\n*S KotlinDebug\n*F\n+ 1 Shadow.kt\nandroidx/compose/ui/graphics/shadow/Shadow\n*L\n96#1:215\n125#1:217\n133#1:216\n*E\n"})
public final class l {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f32947h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f32948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f32949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f32950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f32951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f32952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final x1 f32953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f32954g;

    public /* synthetic */ l(float f10, float f11, long j10, long j11, x1 x1Var, @x(from = 0.0d, to = 1.0d) float f12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, j10, j11, x1Var, f12, i10);
    }

    @qd.l
    public final l a() {
        float f10 = this.f32948a;
        float f11 = this.f32949b;
        androidx.compose.ui.unit.k.f37240b.getClass();
        return new l(f10, f11, androidx.compose.ui.unit.k.f37241c, this.f32952e, this.f32953f, this.f32954g, this.f32951d);
    }

    public final float b() {
        return this.f32954g;
    }

    public final int c() {
        return this.f32951d;
    }

    @qd.m
    public final x1 d() {
        return this.f32953f;
    }

    public final long e() {
        return this.f32952e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return androidx.compose.ui.unit.i.l(this.f32948a, lVar.f32948a) && androidx.compose.ui.unit.i.l(this.f32949b, lVar.f32949b) && androidx.compose.ui.unit.k.h(this.f32950c, lVar.f32950c) && this.f32954g == lVar.f32954g && this.f32951d == lVar.f32951d && h2.y(this.f32952e, lVar.f32952e) && Intrinsics.g(this.f32953f, lVar.f32953f);
    }

    public final long f() {
        return this.f32950c;
    }

    public final float g() {
        return this.f32948a;
    }

    public final float h() {
        return this.f32949b;
    }

    public int hashCode() {
        int iK = (h2.K(this.f32952e) + r1.a(this.f32951d, v0.a(this.f32954g, h4.a(this.f32950c, v0.a(this.f32949b, Float.hashCode(this.f32948a) * 31, 31), 31), 31), 31)) * 31;
        x1 x1Var = this.f32953f;
        return iK + (x1Var != null ? x1Var.hashCode() : 0);
    }

    @qd.l
    public final l i() {
        float f10 = this.f32948a;
        h2.f32494b.getClass();
        return new l(f10, h2.f32506n, this.f32949b, this.f32950c, this.f32954g, this.f32951d);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("Shadow(radius=");
        j1.a(this.f32948a, sb2, ", spread=");
        j1.a(this.f32949b, sb2, ", offset=");
        sb2.append((Object) androidx.compose.ui.unit.k.q(this.f32950c));
        sb2.append(", alpha=");
        sb2.append(this.f32954g);
        sb2.append(", blendMode=");
        sb2.append((Object) n1.I(this.f32951d));
        sb2.append(", color=");
        c1.a(this.f32952e, sb2, ", brush=");
        sb2.append(this.f32953f);
        sb2.append(')');
        return sb2.toString();
    }

    public /* synthetic */ l(float f10, long j10, float f11, long j11, @x(from = 0.0d, to = 1.0d) float f12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, j10, f11, j11, f12, i10);
    }

    public /* synthetic */ l(float f10, x1 x1Var, float f11, long j10, @x(from = 0.0d, to = 1.0d) float f12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, x1Var, f11, j10, f12, i10);
    }

    private l(float f10, float f11, long j10, long j11, x1 x1Var, float f12, int i10) {
        this.f32948a = f10;
        this.f32949b = f11;
        this.f32950c = j10;
        this.f32951d = i10;
        if (x1Var instanceof l5) {
            this.f32952e = ((l5) x1Var).d();
            this.f32953f = null;
        } else {
            this.f32952e = j11;
            this.f32953f = x1Var;
        }
        this.f32954g = RangesKt.H(f12, 0.0f, 1.0f);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public l(float f10, x1 x1Var, float f11, long j10, float f12, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        float f13 = (i11 & 4) != 0 ? 0 : f11;
        if ((i11 & 8) != 0) {
            androidx.compose.ui.unit.k.f37240b.getClass();
            j10 = androidx.compose.ui.unit.k.f37241c;
        }
        this(f10, x1Var, f13, j10, (i11 & 16) != 0 ? 1.0f : f12, (i11 & 32) != 0 ? androidx.compose.ui.graphics.drawscope.f.R.a() : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private l(float f10, x1 x1Var, float f11, long j10, float f12, int i10) {
        this(f10, f11, j10, h2.f32495c, x1Var, f12, i10);
        h2.f32494b.getClass();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public l(float f10, long j10, float f11, long j11, float f12, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        long j12;
        long j13;
        if ((i11 & 2) != 0) {
            h2.f32494b.getClass();
            j12 = h2.f32495c;
        } else {
            j12 = j10;
        }
        float f13 = (i11 & 4) != 0 ? 0 : f11;
        if ((i11 & 8) != 0) {
            androidx.compose.ui.unit.k.f37240b.getClass();
            j13 = androidx.compose.ui.unit.k.f37241c;
        } else {
            j13 = j11;
        }
        this(f10, j12, f13, j13, (i11 & 16) != 0 ? 1.0f : f12, (i11 & 32) != 0 ? androidx.compose.ui.graphics.drawscope.f.R.a() : i10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private l(float f10, long j10, float f11, long j11, float f12, int i10) {
        if (j10 == 16) {
            h2.f32494b.getClass();
            j10 = h2.f32495c;
        }
        this(f10, f11, j11, j10, (x1) null, f12, i10);
    }
}