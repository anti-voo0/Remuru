package androidx.compose.material;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Checkbox.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0003\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0019\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001aR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001aR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001a¨\u0006#"}, d2 = {"Landroidx/compose/material/g7;", "Landroidx/compose/material/d5;", "Landroidx/compose/ui/graphics/h2;", "checkedCheckmarkColor", "uncheckedCheckmarkColor", "checkedBoxColor", "uncheckedBoxColor", "disabledCheckedBoxColor", "disabledUncheckedBoxColor", "disabledIndeterminateBoxColor", "checkedBorderColor", "uncheckedBorderColor", "disabledBorderColor", "disabledIndeterminateBorderColor", "<init>", "(JJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lx0/a;", "state", "Landroidx/compose/runtime/d9;", "b", "(Lx0/a;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "", "enabled", "a", "(ZLx0/a;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "c", "J", "d", "e", "f", "g", "h", "i", "j", "k", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class g7 implements d5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f17276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f17277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f17278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f17279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f17280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f17281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f17282g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f17283h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f17284i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f17285j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f17286k;

    /* JADX INFO: compiled from: Checkbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f17287a;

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
            f17287a = iArr;
        }
    }

    public /* synthetic */ g7(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20);
    }

    @Override // androidx.compose.material.d5
    @androidx.compose.runtime.internal.k0(endOffset = 17564, key = 840901029, startOffset = 16523)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> a(boolean z10, @qd.l x0.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        long j10;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW;
        h0Var.N(840901029);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(840901029, i10, -1, "androidx.compose.material.DefaultCheckboxColors.boxColor (Checkbox.kt:418)");
        }
        if (z10) {
            int i11 = a.f17287a[aVar.ordinal()];
            if (i11 == 1 || i11 == 2) {
                j10 = this.f17278c;
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j10 = this.f17279d;
            }
        } else {
            int i12 = a.f17287a[aVar.ordinal()];
            if (i12 == 1) {
                j10 = this.f17280e;
            } else if (i12 == 2) {
                j10 = this.f17282g;
            } else {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j10 = this.f17281f;
            }
        }
        long j11 = j10;
        if (z10) {
            h0Var.N(-1260886423);
            h0Var2 = h0Var;
            d9VarW = androidx.compose.animation.i2.c(j11, androidx.compose.animation.core.o.t(aVar == x0.a.Off ? 100 : 50, 0, null, 6, null), null, null, h0Var2, 0, 12);
            h0Var2.J();
        } else {
            h0Var2 = h0Var;
            h0Var2.N(-1260705879);
            d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(j11), h0Var2, 0);
            h0Var2.J();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var2.J();
        return d9VarW;
    }

    @Override // androidx.compose.material.d5
    @androidx.compose.runtime.internal.k0(endOffset = 16492, key = 544656267, startOffset = 16077)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> b(@qd.l x0.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(544656267);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(544656267, i10, -1, "androidx.compose.material.DefaultCheckboxColors.checkmarkColor (Checkbox.kt:405)");
        }
        x0.a aVar2 = x0.a.Off;
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarC = androidx.compose.animation.i2.c(aVar == aVar2 ? this.f17277b : this.f17276a, androidx.compose.animation.core.o.t(aVar == aVar2 ? 100 : 50, 0, null, 6, null), null, null, h0Var, 0, 12);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarC;
    }

    @Override // androidx.compose.material.d5
    @androidx.compose.runtime.internal.k0(endOffset = 18616, key = -1568341342, startOffset = 17595)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> c(boolean z10, @qd.l x0.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        long j10;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW;
        h0Var.N(-1568341342);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1568341342, i10, -1, "androidx.compose.material.DefaultCheckboxColors.borderColor (Checkbox.kt:445)");
        }
        if (z10) {
            int i11 = a.f17287a[aVar.ordinal()];
            if (i11 == 1 || i11 == 2) {
                j10 = this.f17283h;
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j10 = this.f17284i;
            }
        } else {
            int i12 = a.f17287a[aVar.ordinal()];
            if (i12 == 1) {
                j10 = this.f17285j;
            } else if (i12 != 2) {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j10 = this.f17285j;
            } else {
                j10 = this.f17286k;
            }
        }
        long j11 = j10;
        if (z10) {
            h0Var.N(-1801897268);
            h0Var2 = h0Var;
            d9VarW = androidx.compose.animation.i2.c(j11, androidx.compose.animation.core.o.t(aVar == x0.a.Off ? 100 : 50, 0, null, 6, null), null, null, h0Var2, 0, 12);
            h0Var2.J();
        } else {
            h0Var2 = h0Var;
            h0Var2.N(-1801716724);
            d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(j11), h0Var2, 0);
            h0Var2.J();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var2.J();
        return d9VarW;
    }

    private g7(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20) {
        this.f17276a = j10;
        this.f17277b = j11;
        this.f17278c = j12;
        this.f17279d = j13;
        this.f17280e = j14;
        this.f17281f = j15;
        this.f17282g = j16;
        this.f17283h = j17;
        this.f17284i = j18;
        this.f17285j = j19;
        this.f17286k = j20;
    }
}