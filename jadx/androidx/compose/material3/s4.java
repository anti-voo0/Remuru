package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Checkbox.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0085\u0001\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u001f\u0010\u001eJ\u001a\u0010!\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010&\u001a\u0004\b)\u0010(R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010&\u001a\u0004\b*\u0010(R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010&\u001a\u0004\b+\u0010(R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010&\u001a\u0004\b,\u0010(R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010&\u001a\u0004\b.\u0010(R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010&\u001a\u0004\b0\u0010(R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b/\u0010(R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010&\u001a\u0004\b1\u0010(R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010&\u001a\u0004\b2\u0010(R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b3\u0010(R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010&\u001a\u0004\b4\u0010(¨\u00065"}, d2 = {"Landroidx/compose/material3/s4;", "", "Landroidx/compose/ui/graphics/h2;", "checkedCheckmarkColor", "uncheckedCheckmarkColor", "checkedBoxColor", "uncheckedBoxColor", "disabledCheckedBoxColor", "disabledUncheckedBoxColor", "disabledIndeterminateBoxColor", "checkedBorderColor", "uncheckedBorderColor", "disabledBorderColor", "disabledUncheckedBorderColor", "disabledIndeterminateBorderColor", "<init>", "(JJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lx0/a;", "state", "Landroidx/compose/animation/core/n;", "d", "(Lx0/a;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/n;", "e", "(JJJJJJJJJJJJ)Landroidx/compose/material3/s4;", "Landroidx/compose/runtime/d9;", "c", "(Lx0/a;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "", "enabled", "b", "(ZLx0/a;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "a", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "i", "()J", "r", "h", "q", "k", "f", "o", "g", "m", "p", "j", "n", "l", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,739:1\n646#2:740\n635#2:741\n646#2:742\n635#2:743\n646#2:744\n635#2:745\n646#2:746\n635#2:747\n646#2:748\n635#2:749\n646#2:750\n635#2:751\n646#2:752\n635#2:753\n646#2:754\n635#2:755\n646#2:756\n635#2:757\n646#2:758\n635#2:759\n646#2:760\n635#2:761\n646#2:762\n635#2:763\n*S KotlinDebug\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxColors\n*L\n587#1:740\n587#1:741\n588#1:742\n588#1:743\n589#1:744\n589#1:745\n590#1:746\n590#1:747\n591#1:748\n591#1:749\n592#1:750\n592#1:751\n593#1:752\n593#1:753\n594#1:754\n594#1:755\n595#1:756\n595#1:757\n596#1:758\n596#1:759\n597#1:760\n597#1:761\n598#1:762\n598#1:763\n*E\n"})
public final class s4 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f26962m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f26963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f26964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f26965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f26966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f26967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f26968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f26969g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f26970h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f26971i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f26972j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f26973k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f26974l;

    /* JADX INFO: compiled from: Checkbox.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26975a;

        static {
            int[] iArr = new int[x0.a.values().length];
            try {
                iArr[x0.a.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[x0.a.Indeterminate.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[x0.a.Off.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f26975a = iArr;
        }
    }

    public /* synthetic */ s4(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21);
    }

    @androidx.compose.runtime.q
    private final androidx.compose.animation.core.n<androidx.compose.ui.graphics.h2> d(x0.a aVar, androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.animation.core.z0 z0VarB;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1075456245, i10, -1, "androidx.compose.material3.CheckboxColors.colorAnimationSpecForState (Checkbox.kt:684)");
        }
        if (aVar == x0.a.Off) {
            h0Var.N(1539262271);
            z0VarB = jm.b(c0.h1.FastEffects, h0Var, 6);
            h0Var.J();
        } else {
            h0Var.N(1539355581);
            z0VarB = jm.b(c0.h1.DefaultEffects, h0Var, 6);
            h0Var.J();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return z0VarB;
    }

    public static /* synthetic */ s4 f(s4 s4Var, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, int i10, Object obj) {
        long j22;
        long j23;
        long j24 = (i10 & 1) != 0 ? s4Var.f26963a : j10;
        long j25 = (i10 & 2) != 0 ? s4Var.f26964b : j11;
        long j26 = (i10 & 4) != 0 ? s4Var.f26965c : j12;
        long j27 = (i10 & 8) != 0 ? s4Var.f26966d : j13;
        long j28 = (i10 & 16) != 0 ? s4Var.f26967e : j14;
        long j29 = (i10 & 32) != 0 ? s4Var.f26968f : j15;
        long j30 = (i10 & 64) != 0 ? s4Var.f26969g : j16;
        long j31 = j24;
        long j32 = (i10 & 128) != 0 ? s4Var.f26970h : j17;
        long j33 = (i10 & 256) != 0 ? s4Var.f26971i : j18;
        long j34 = (i10 & 512) != 0 ? s4Var.f26972j : j19;
        long j35 = (i10 & 1024) != 0 ? s4Var.f26973k : j20;
        if ((i10 & 2048) != 0) {
            j23 = j35;
            j22 = s4Var.f26974l;
        } else {
            j22 = j21;
            j23 = j35;
        }
        return s4Var.e(j31, j25, j26, j27, j28, j29, j30, j32, j33, j34, j23, j22);
    }

    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> a(boolean z10, @qd.l x0.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        long j10;
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1009643462, i10, -1, "androidx.compose.material3.CheckboxColors.borderColor (Checkbox.kt:657)");
        }
        if (z10) {
            int i11 = a.f26975a[aVar.ordinal()];
            if (i11 == 1 || i11 == 2) {
                j10 = this.f26970h;
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j10 = this.f26971i;
            }
        } else {
            int i12 = a.f26975a[aVar.ordinal()];
            if (i12 == 1) {
                j10 = this.f26972j;
            } else if (i12 == 2) {
                j10 = this.f26974l;
            } else {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j10 = this.f26973k;
            }
        }
        long j11 = j10;
        if (z10) {
            h0Var.N(633231558);
            d9VarW = androidx.compose.animation.i2.c(j11, d(aVar, h0Var, (i10 >> 3) & 126), null, null, h0Var, 0, 12);
            h0Var.J();
        } else {
            h0Var.N(633321768);
            d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(j11), h0Var, 0);
            h0Var.J();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarW;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> b(boolean z10, @qd.l x0.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        long j10;
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(360729865, i10, -1, "androidx.compose.material3.CheckboxColors.boxColor (Checkbox.kt:625)");
        }
        if (z10) {
            int i11 = a.f26975a[aVar.ordinal()];
            if (i11 == 1 || i11 == 2) {
                j10 = this.f26965c;
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j10 = this.f26966d;
            }
        } else {
            int i12 = a.f26975a[aVar.ordinal()];
            if (i12 == 1) {
                j10 = this.f26967e;
            } else if (i12 == 2) {
                j10 = this.f26969g;
            } else {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j10 = this.f26968f;
            }
        }
        long j11 = j10;
        if (z10) {
            h0Var.N(496051715);
            d9VarW = androidx.compose.animation.i2.c(j11, d(aVar, h0Var, (i10 >> 3) & 126), null, null, h0Var, 0, 12);
            h0Var.J();
        } else {
            h0Var.N(496141925);
            d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(j11), h0Var, 0);
            h0Var.J();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarW;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> c(@qd.l x0.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-507585681, i10, -1, "androidx.compose.material3.CheckboxColors.checkmarkColor (Checkbox.kt:606)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarC = androidx.compose.animation.i2.c(aVar == x0.a.Off ? this.f26964b : this.f26963a, d(aVar, h0Var, i10 & 126), null, null, h0Var, 0, 12);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarC;
    }

    @qd.l
    public final s4 e(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21) {
        return new s4(j10 != 16 ? j10 : this.f26963a, j11 != 16 ? j11 : this.f26964b, j12 != 16 ? j12 : this.f26965c, j13 != 16 ? j13 : this.f26966d, j14 != 16 ? j14 : this.f26967e, j15 != 16 ? j15 : this.f26968f, j16 != 16 ? j16 : this.f26969g, j17 != 16 ? j17 : this.f26970h, j18 != 16 ? j18 : this.f26971i, j19 != 16 ? j19 : this.f26972j, j20 != 16 ? j20 : this.f26973k, j21 != 16 ? j21 : this.f26974l);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof s4)) {
            return false;
        }
        s4 s4Var = (s4) obj;
        return androidx.compose.ui.graphics.h2.y(this.f26963a, s4Var.f26963a) && ULong.o(this.f26964b, s4Var.f26964b) && ULong.o(this.f26965c, s4Var.f26965c) && ULong.o(this.f26966d, s4Var.f26966d) && ULong.o(this.f26967e, s4Var.f26967e) && ULong.o(this.f26968f, s4Var.f26968f) && ULong.o(this.f26969g, s4Var.f26969g) && ULong.o(this.f26970h, s4Var.f26970h) && ULong.o(this.f26971i, s4Var.f26971i) && ULong.o(this.f26972j, s4Var.f26972j) && ULong.o(this.f26973k, s4Var.f26973k) && ULong.o(this.f26974l, s4Var.f26974l);
    }

    public final long g() {
        return this.f26970h;
    }

    public final long h() {
        return this.f26965c;
    }

    public int hashCode() {
        return ULong.u(this.f26974l) + androidx.compose.animation.d1.a(this.f26973k, androidx.compose.animation.d1.a(this.f26972j, androidx.compose.animation.d1.a(this.f26971i, androidx.compose.animation.d1.a(this.f26970h, androidx.compose.animation.d1.a(this.f26969g, androidx.compose.animation.d1.a(this.f26968f, androidx.compose.animation.d1.a(this.f26967e, androidx.compose.animation.d1.a(this.f26966d, androidx.compose.animation.d1.a(this.f26965c, androidx.compose.animation.d1.a(this.f26964b, androidx.compose.ui.graphics.h2.K(this.f26963a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final long i() {
        return this.f26963a;
    }

    public final long j() {
        return this.f26972j;
    }

    public final long k() {
        return this.f26967e;
    }

    public final long l() {
        return this.f26974l;
    }

    public final long m() {
        return this.f26969g;
    }

    public final long n() {
        return this.f26973k;
    }

    public final long o() {
        return this.f26968f;
    }

    public final long p() {
        return this.f26971i;
    }

    public final long q() {
        return this.f26966d;
    }

    public final long r() {
        return this.f26964b;
    }

    private s4(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21) {
        this.f26963a = j10;
        this.f26964b = j11;
        this.f26965c = j12;
        this.f26966d = j13;
        this.f26967e = j14;
        this.f26968f = j15;
        this.f26969g = j16;
        this.f26970h = j17;
        this.f26971i = j18;
        this.f26972j = j19;
        this.f26973k = j20;
        this.f26974l = j21;
    }
}