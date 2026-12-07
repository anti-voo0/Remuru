package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.d4;
import androidx.compose.foundation.layout.p4;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FlowLayoutOverflow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0081\b\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u001a\u001a\u00020\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ3\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0014\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001f\u0010 JY\u0010'\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u001728\u0010&\u001a4\u0012\u0013\u0012\u00110\t¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(%\u0012\u0006\u0012\u0004\u0018\u00010\u001e0!H\u0000¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÀ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0004HÀ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0004HÀ\u0003¢\u0006\u0004\b-\u0010,J.\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00101\u001a\u000200HÖ\u0001¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b3\u0010,J\u001a\u00105\u001a\u00020\t2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b5\u00106R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010*R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010,R\u001a\u0010\u0006\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010;\u001a\u0004\b=\u0010,R\u001a\u0010@\u001a\u0002008\u0000X\u0080D¢\u0006\f\n\u0004\b+\u0010>\u001a\u0004\b?\u00102R\"\u0010D\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b-\u0010;\u001a\u0004\bA\u0010,\"\u0004\bB\u0010CR\"\u0010G\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b.\u0010;\u001a\u0004\bE\u0010,\"\u0004\bF\u0010CR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010KR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010NRJ\u0010&\u001a6\u0012\u0013\u0012\u00110\t¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(Q\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010RR\u0014\u0010T\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bS\u0010,¨\u0006U"}, d2 = {"Landroidx/compose/foundation/layout/t4;", "", "Landroidx/compose/foundation/layout/p4$a;", "type", "", "minLinesToShowCollapse", "minCrossAxisSizeToShowCollapse", "<init>", "(Landroidx/compose/foundation/layout/p4$a;II)V", "", "hasNext", "lineIndex", "totalCrossAxisSize", "Landroidx/collection/k0;", "i", "(ZII)Landroidx/collection/k0;", "Landroidx/compose/foundation/layout/d4$a;", "h", "(ZII)Landroidx/compose/foundation/layout/d4$a;", "Landroidx/compose/ui/layout/a0;", "seeMoreMeasurable", "collapseMeasurable", "isHorizontal", "Landroidx/compose/ui/unit/c;", "constraints", "", "t", "(Landroidx/compose/ui/layout/a0;Landroidx/compose/ui/layout/a0;ZJ)V", "Landroidx/compose/foundation/layout/w4;", "measurePolicy", "Landroidx/compose/ui/layout/e1;", "s", "(Landroidx/compose/foundation/layout/w4;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/layout/e1;J)V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "isExpandable", "numberOfItemsShown", "getOverflowMeasurable", "u", "(Landroidx/compose/foundation/layout/w4;JLkotlin/jvm/functions/Function2;)V", "c", "()Landroidx/compose/foundation/layout/p4$a;", "d", "()I", "e", "f", "(Landroidx/compose/foundation/layout/p4$a;II)Landroidx/compose/foundation/layout/t4;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/foundation/layout/p4$a;", "p", "b", "I", "m", "l", "Ljava/lang/String;", "o", "shownItemLazyErrorMessage", "k", "r", "(I)V", "itemShown", "j", "q", "itemCount", "g", "Landroidx/compose/ui/layout/e1;", "Landroidx/compose/ui/layout/t2;", "Landroidx/compose/ui/layout/t2;", "seeMorePlaceable", "collapsePlaceable", "Landroidx/collection/k0;", "seeMoreSize", "collapseSize", "noOfItemsShown", "Lkotlin/jvm/functions/Function2;", "n", "shownItemCount", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nFlowLayoutOverflow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayoutOverflow.kt\nandroidx/compose/foundation/layout/FlowLayoutOverflowState\n+ 2 RowColumnImpl.kt\nandroidx/compose/foundation/layout/OrientationIndependentConstraints\n*L\n1#1,851:1\n175#2:852\n175#2:853\n*S KotlinDebug\n*F\n+ 1 FlowLayoutOverflow.kt\nandroidx/compose/foundation/layout/FlowLayoutOverflowState\n*L\n776#1:852\n784#1:853\n*E\n"})
public final class t4 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f10450n = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final p4.a f10451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final String f10454d = "Accessing shownItemCount before it is set. Are you calling this in the Composition phase, rather than in the draw phase? Consider our samples on how to use it during the draw phase or consider using ContextualFlowRow/ContextualFlowColumn which initializes this method in the composition phase.";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10455e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.layout.e1 f10457g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.layout.t2 f10458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.layout.e1 f10459i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.layout.t2 f10460j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private androidx.collection.k0 f10461k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private androidx.collection.k0 f10462l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private Function2<? super Boolean, ? super Integer, ? extends androidx.compose.ui.layout.e1> f10463m;

    /* JADX INFO: compiled from: FlowLayoutOverflow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10464a;

        static {
            int[] iArr = new int[p4.a.values().length];
            try {
                iArr[p4.a.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p4.a.Clip.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p4.a.ExpandIndicator.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p4.a.ExpandOrCollapseIndicator.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f10464a = iArr;
        }
    }

    public t4(@qd.l p4.a aVar, int i10, int i11) {
        this.f10451a = aVar;
        this.f10452b = i10;
        this.f10453c = i11;
    }

    public static t4 g(t4 t4Var, p4.a aVar, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            aVar = t4Var.f10451a;
        }
        if ((i12 & 2) != 0) {
            i10 = t4Var.f10452b;
        }
        if ((i12 & 4) != 0) {
            i11 = t4Var.f10453c;
        }
        t4Var.getClass();
        return new t4(aVar, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(t4 t4Var, w4 w4Var, androidx.compose.ui.layout.t2 t2Var) {
        int iK;
        int iH;
        if (t2Var != null) {
            iK = w4Var.k(t2Var);
            iH = w4Var.h(t2Var);
        } else {
            iK = 0;
            iH = 0;
        }
        t4Var.f10461k = androidx.collection.k0.a(androidx.collection.k0.d(iK, iH));
        t4Var.f10458h = t2Var;
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(t4 t4Var, w4 w4Var, androidx.compose.ui.layout.t2 t2Var) {
        int iK;
        int iH;
        if (t2Var != null) {
            iK = w4Var.k(t2Var);
            iH = w4Var.h(t2Var);
        } else {
            iK = 0;
            iH = 0;
        }
        t4Var.f10462l = androidx.collection.k0.a(androidx.collection.k0.d(iK, iH));
        t4Var.f10460j = t2Var;
        return Unit.f107790a;
    }

    @qd.l
    public final p4.a c() {
        return this.f10451a;
    }

    public final int d() {
        return this.f10452b;
    }

    public final int e() {
        return this.f10453c;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t4)) {
            return false;
        }
        t4 t4Var = (t4) obj;
        return this.f10451a == t4Var.f10451a && this.f10452b == t4Var.f10452b && this.f10453c == t4Var.f10453c;
    }

    @qd.l
    public final t4 f(@qd.l p4.a aVar, int i10, int i11) {
        return new t4(aVar, i10, i11);
    }

    @qd.m
    public final d4.a h(boolean z10, int i10, int i11) {
        androidx.compose.ui.layout.e1 e1VarInvoke;
        androidx.collection.k0 k0Var;
        androidx.compose.ui.layout.t2 t2Var;
        androidx.compose.ui.layout.e1 e1Var;
        androidx.compose.ui.layout.t2 t2Var2;
        int i12 = a.f10464a[this.f10451a.ordinal()];
        if (i12 == 1 || i12 == 2) {
            return null;
        }
        if (i12 != 3 && i12 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        if (z10) {
            Function2<? super Boolean, ? super Integer, ? extends androidx.compose.ui.layout.e1> function2 = this.f10463m;
            if (function2 == null || (e1VarInvoke = function2.invoke(Boolean.TRUE, Integer.valueOf(n()))) == null) {
                e1VarInvoke = this.f10457g;
            }
            k0Var = this.f10461k;
            if (this.f10463m == null) {
                t2Var = this.f10458h;
                e1Var = e1VarInvoke;
                t2Var2 = t2Var;
            }
            e1Var = e1VarInvoke;
            t2Var2 = null;
        } else {
            if (i10 < this.f10452b - 1 || i11 < this.f10453c) {
                e1VarInvoke = null;
            } else {
                Function2<? super Boolean, ? super Integer, ? extends androidx.compose.ui.layout.e1> function22 = this.f10463m;
                if (function22 == null || (e1VarInvoke = function22.invoke(Boolean.FALSE, Integer.valueOf(n()))) == null) {
                    e1VarInvoke = this.f10459i;
                }
            }
            k0Var = this.f10462l;
            if (this.f10463m == null) {
                t2Var = this.f10460j;
                e1Var = e1VarInvoke;
                t2Var2 = t2Var;
            }
            e1Var = e1VarInvoke;
            t2Var2 = null;
        }
        if (e1Var == null) {
            return null;
        }
        Intrinsics.m(k0Var);
        return new d4.a(e1Var, t2Var2, k0Var.f6037a, false, 8, null);
    }

    public int hashCode() {
        return Integer.hashCode(this.f10453c) + androidx.compose.animation.core.r1.a(this.f10452b, this.f10451a.hashCode() * 31, 31);
    }

    @qd.m
    public final androidx.collection.k0 i(boolean z10, int i10, int i11) {
        int i12 = a.f10464a[this.f10451a.ordinal()];
        if (i12 != 1 && i12 != 2) {
            if (i12 != 3) {
                if (i12 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                if (z10) {
                    return this.f10461k;
                }
                if (i10 + 1 < this.f10452b || i11 < this.f10453c) {
                    return null;
                }
                return this.f10462l;
            }
            if (z10) {
                return this.f10461k;
            }
        }
        return null;
    }

    public final int j() {
        return this.f10456f;
    }

    public final int k() {
        return this.f10455e;
    }

    public final int l() {
        return this.f10453c;
    }

    public final int m() {
        return this.f10452b;
    }

    public final int n() {
        int i10 = this.f10455e;
        if (i10 != -1) {
            return i10;
        }
        throw new IllegalStateException(this.f10454d);
    }

    @qd.l
    public final String o() {
        return this.f10454d;
    }

    @qd.l
    public final p4.a p() {
        return this.f10451a;
    }

    public final void q(int i10) {
        this.f10456f = i10;
    }

    public final void r(int i10) {
        this.f10455e = i10;
    }

    public final void s(@qd.l final w4 w4Var, @qd.m androidx.compose.ui.layout.e1 e1Var, @qd.m androidx.compose.ui.layout.e1 e1Var2, long j10) {
        e7 e7Var = w4Var.i() ? e7.Horizontal : e7.Vertical;
        long jQ = w7.q(w7.f(w7.d(j10, e7Var), 0, 0, 0, 0, 10, null), e7Var);
        if (e1Var != null) {
            o4.G(e1Var, w4Var, jQ, new Function1() { // from class: androidx.compose.foundation.layout.r4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return t4.v(this.f10376a, w4Var, (androidx.compose.ui.layout.t2) obj);
                }
            });
            this.f10457g = e1Var;
        }
        if (e1Var2 != null) {
            o4.G(e1Var2, w4Var, jQ, new Function1() { // from class: androidx.compose.foundation.layout.s4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return t4.w(this.f10400a, w4Var, (androidx.compose.ui.layout.t2) obj);
                }
            });
            this.f10459i = e1Var2;
        }
    }

    public final void t(@qd.m androidx.compose.ui.layout.a0 a0Var, @qd.m androidx.compose.ui.layout.a0 a0Var2, boolean z10, long j10) {
        long jD = w7.d(j10, z10 ? e7.Horizontal : e7.Vertical);
        if (a0Var != null) {
            int iE = o4.E(a0Var, z10, androidx.compose.ui.unit.c.o(jD));
            this.f10461k = androidx.collection.k0.a(androidx.collection.k0.d(iE, z10 ? a0Var.K0(iE) : a0Var.U0(iE)));
            this.f10457g = a0Var instanceof androidx.compose.ui.layout.e1 ? (androidx.compose.ui.layout.e1) a0Var : null;
            this.f10458h = null;
        }
        if (a0Var2 != null) {
            int iE2 = o4.E(a0Var2, z10, androidx.compose.ui.unit.c.o(jD));
            this.f10462l = androidx.collection.k0.a(androidx.collection.k0.d(iE2, z10 ? a0Var2.K0(iE2) : a0Var2.U0(iE2)));
            this.f10459i = a0Var2 instanceof androidx.compose.ui.layout.e1 ? (androidx.compose.ui.layout.e1) a0Var2 : null;
            this.f10460j = null;
        }
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("FlowLayoutOverflowState(type=");
        sb2.append(this.f10451a);
        sb2.append(", minLinesToShowCollapse=");
        sb2.append(this.f10452b);
        sb2.append(", minCrossAxisSizeToShowCollapse=");
        return androidx.collection.j0.a(sb2, this.f10453c, ')');
    }

    public final void u(@qd.l w4 w4Var, long j10, @qd.l Function2<? super Boolean, ? super Integer, ? extends androidx.compose.ui.layout.e1> function2) {
        this.f10455e = 0;
        this.f10463m = function2;
        s(w4Var, function2.invoke(Boolean.TRUE, 0), function2.invoke(Boolean.FALSE, 0), j10);
    }
}