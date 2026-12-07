package androidx.compose.material3.carousel;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Strategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u0000 82\u00020\u0001:\u0001\u001bBM\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rB1\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000eJ)\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b#\u0010'R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010&\u001a\u0004\b(\u0010'R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b\u001f\u0010'R\u0014\u0010*\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010&R\u0014\u0010+\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010&R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010.R\u0017\u00104\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R\u001e\u00106\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010 R\u0011\u00107\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b)\u0010'¨\u00069"}, d2 = {"Landroidx/compose/material3/carousel/y0;", "", "Landroidx/compose/material3/carousel/p0;", "defaultKeylines", "", "startKeylineSteps", "endKeylineSteps", "", "availableSpace", "itemSpacing", "beforeContentPadding", "afterContentPadding", "<init>", "(Landroidx/compose/material3/carousel/p0;Ljava/util/List;Ljava/util/List;FFFF)V", "(Landroidx/compose/material3/carousel/p0;FFFF)V", "scrollOffset", "maxScrollOffset", "", "roundToNearestStep", "i", "(FFZ)Landroidx/compose/material3/carousel/p0;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Landroidx/compose/material3/carousel/p0;", "e", "()Landroidx/compose/material3/carousel/p0;", "b", "Ljava/util/List;", "k", "()Ljava/util/List;", "c", "f", "d", "F", "()F", "h", "g", "startShiftDistance", "endShiftDistance", "Landroidx/collection/w;", "j", "Landroidx/collection/w;", "startShiftPoints", "endShiftPoints", "l", "Z", "()Z", "isValid", "m", "lastStartAndEndKeylineListSteps", "itemMainAxisSize", "n", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class y0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    public static final a f21015n = new a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f21016o = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private static final y0 f21017p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final p0 f21018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final List<p0> f21019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final List<p0> f21020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f21021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f21022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f21023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f21024g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f21025h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f21026i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final androidx.collection.w f21027j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.collection.w f21028k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f21029l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private List<p0> f21030m;

    /* JADX INFO: compiled from: Strategy.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/material3/carousel/y0$a;", "", "<init>", "()V", "Landroidx/compose/material3/carousel/y0;", "Empty", "Landroidx/compose/material3/carousel/y0;", "a", "()Landroidx/compose/material3/carousel/y0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final y0 a() {
            return y0.f21017p;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        p0 p0VarA = q0.a();
        EmptyList emptyList = EmptyList.f107855a;
        f21017p = new y0(p0VarA, emptyList, emptyList, 0.0f, 0.0f, 0.0f, 0.0f);
    }

    private y0(p0 p0Var, List<p0> list, List<p0> list2, float f10, float f11, float f12, float f13) {
        this.f21018a = p0Var;
        this.f21019b = list;
        this.f21020c = list2;
        this.f21021d = f10;
        this.f21022e = f11;
        this.f21023f = f12;
        this.f21024g = f13;
        float fP = b1.p(list, f12);
        this.f21025h = fP;
        float fM = b1.m(list2, f13);
        this.f21026i = fM;
        this.f21027j = b1.q(fP, list, true);
        this.f21028k = b1.q(fM, list2, false);
        this.f21029l = (p0Var.isEmpty() || f10 == 0.0f || g() == 0.0f) ? false : true;
    }

    public static /* synthetic */ p0 j(y0 y0Var, float f10, float f11, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return y0Var.i(f10, f11, z10);
    }

    public final float b() {
        return this.f21024g;
    }

    public final float c() {
        return this.f21021d;
    }

    public final float d() {
        return this.f21023f;
    }

    @qd.l
    public final p0 e() {
        return this.f21018a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        boolean z10 = this.f21029l;
        if (!z10 && !((y0) obj).f21029l) {
            return true;
        }
        y0 y0Var = (y0) obj;
        return z10 == y0Var.f21029l && this.f21021d == y0Var.f21021d && this.f21022e == y0Var.f21022e && this.f21023f == y0Var.f21023f && this.f21024g == y0Var.f21024g && g() == y0Var.g() && this.f21025h == y0Var.f21025h && this.f21026i == y0Var.f21026i && Intrinsics.g(this.f21027j, y0Var.f21027j) && Intrinsics.g(this.f21028k, y0Var.f21028k) && Intrinsics.g(this.f21018a, y0Var.f21018a);
    }

    @qd.l
    public final List<p0> f() {
        return this.f21020c;
    }

    public final float g() {
        return this.f21018a.o().l();
    }

    public final float h() {
        return this.f21022e;
    }

    public int hashCode() {
        boolean z10 = this.f21029l;
        if (!z10) {
            return Boolean.hashCode(z10);
        }
        return this.f21018a.hashCode() + ((this.f21028k.hashCode() + ((this.f21027j.hashCode() + androidx.compose.animation.v0.a(this.f21026i, androidx.compose.animation.v0.a(this.f21025h, (Float.hashCode(g()) + androidx.compose.animation.v0.a(this.f21024g, androidx.compose.animation.v0.a(this.f21023f, androidx.compose.animation.v0.a(this.f21022e, androidx.compose.animation.v0.a(this.f21021d, Boolean.hashCode(z10) * 31, 31), 31), 31), 31)) * 31, 31), 31)) * 31)) * 31);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final p0 i(float f10, float f11, boolean z10) {
        float fMax = Math.max(0.0f, f10);
        float f12 = this.f21025h;
        float fMax2 = Math.max(0.0f, f11 - this.f21026i);
        if (f12 <= fMax && fMax <= fMax2) {
            return this.f21018a;
        }
        float fR = b1.r(1.0f, 0.0f, 0.0f, f12, fMax);
        androidx.collection.w wVar = this.f21027j;
        List<p0> list = this.f21019b;
        if (fMax > fMax2) {
            fR = b1.r(0.0f, 1.0f, fMax2, f11, fMax);
            wVar = this.f21028k;
            list = this.f21020c;
            if (fMax2 < 0.01f && this.f21019b.size() == 2 && this.f21020c.size() == 2) {
                if (this.f21030m == null) {
                    this.f21030m = CollectionsKt.Q(CollectionsKt.u3(this.f21019b), CollectionsKt.u3(this.f21020c));
                }
                list = this.f21030m;
                Intrinsics.m(list);
            }
        }
        x0 x0VarN = b1.n(list.size(), wVar, fR);
        if (z10) {
            return list.get(MathKt.L0(x0VarN.g()) == 0 ? x0VarN.f() : x0VarN.h());
        }
        return q0.e(list.get(x0VarN.f()), list.get(x0VarN.h()), x0VarN.g());
    }

    @qd.l
    public final List<p0> k() {
        return this.f21019b;
    }

    public final boolean l() {
        return this.f21029l;
    }

    public y0(@qd.l p0 p0Var, float f10, float f11, float f12, float f13) {
        this(p0Var, b1.o(p0Var, f10, f11, f12), b1.l(p0Var, f10, f11, f13), f10, f11, f12, f13);
    }
}