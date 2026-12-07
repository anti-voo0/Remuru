package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.p4;
import androidx.compose.foundation.layout.t;
import androidx.compose.ui.layout.t2;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextualFlowLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0082\b\u0018\u00002\u00020\u0001B\u00ad\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0017\u0010\u0017\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0002\b\u00160\u0013\u0012;\u0010\u001e\u001a7\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00150\u0018¢\u0006\u0002\b\u0016¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010%\u001a\u00020$*\u00020!2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\bHÂ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\bHÂ\u0003¢\u0006\u0004\b)\u0010(J\u0010\u0010*\u001a\u00020\rHÂ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\rHÂ\u0003¢\u0006\u0004\b,\u0010+J\u0010\u0010-\u001a\u00020\rHÂ\u0003¢\u0006\u0004\b-\u0010+J\u0010\u0010.\u001a\u00020\u0011HÂ\u0003¢\u0006\u0004\b.\u0010/J!\u00100\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0002\b\u00160\u0013HÂ\u0003¢\u0006\u0004\b0\u00101JE\u00102\u001a7\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00150\u0018¢\u0006\u0002\b\u0016HÂ\u0003¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020$0\u0018¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b:\u0010;J\u0010\u0010<\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b<\u0010=JÎ\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0019\b\u0002\u0010\u0017\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0002\b\u00160\u00132=\b\u0002\u0010\u001e\u001a7\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00150\u0018¢\u0006\u0002\b\u0016HÆ\u0001¢\u0006\u0004\b>\u0010?J\u0010\u0010A\u001a\u00020@HÖ\u0001¢\u0006\u0004\bA\u0010BJ\u0010\u0010C\u001a\u00020\rHÖ\u0001¢\u0006\u0004\bC\u0010+J\u001a\u0010F\u001a\u00020\u00022\b\u0010E\u001a\u0004\u0018\u00010DHÖ\u0003¢\u0006\u0004\bF\u0010GR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u00107R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u00109R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010;R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010=R\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010RR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010%R\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010%R\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010%R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR%\u0010\u0017\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0002\b\u00160\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\RI\u0010\u001e\u001a7\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00150\u0018¢\u0006\u0002\b\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010]¨\u0006^"}, d2 = {"Landroidx/compose/foundation/layout/d5;", "Landroidx/compose/foundation/layout/w4;", "", "isHorizontal", "Landroidx/compose/foundation/layout/t$e;", "horizontalArrangement", "Landroidx/compose/foundation/layout/t$n;", "verticalArrangement", "Landroidx/compose/ui/unit/i;", "mainAxisSpacing", "Landroidx/compose/foundation/layout/a2;", "crossAxisAlignment", "crossAxisArrangementSpacing", "", "itemCount", "maxLines", "maxItemsInMainAxis", "Landroidx/compose/foundation/layout/t4;", "overflow", "", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "overflowComposables", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "index", "Landroidx/compose/foundation/layout/u4;", "info", "getComposable", "<init>", "(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIIILandroidx/compose/foundation/layout/t4;Ljava/util/List;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/n3;", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "I", "(Landroidx/compose/ui/layout/n3;J)Landroidx/compose/ui/layout/g1;", "y", "()F", "A", "B", "()I", "C", "D", "o", "()Landroidx/compose/foundation/layout/t4;", "s", "()Ljava/util/List;", "v", "()Lkotlin/jvm/functions/Function4;", "G", "()Lkotlin/jvm/functions/Function2;", "m", "()Z", "w", "()Landroidx/compose/foundation/layout/t$e;", "x", "()Landroidx/compose/foundation/layout/t$n;", "z", "()Landroidx/compose/foundation/layout/a2;", "E", "(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIIILandroidx/compose/foundation/layout/t4;Ljava/util/List;Lkotlin/jvm/functions/Function4;)Landroidx/compose/foundation/layout/d5;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "i", "b", "Landroidx/compose/foundation/layout/t$e;", "u", "c", "Landroidx/compose/foundation/layout/t$n;", "q", "d", "F", "e", "Landroidx/compose/foundation/layout/a2;", "l", "f", "g", "h", "j", "Landroidx/compose/foundation/layout/t4;", "k", "Ljava/util/List;", "Lkotlin/jvm/functions/Function4;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class d5 implements w4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f9859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final t.e f9860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final t.n f9861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f9862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final a2 f9863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f9864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f9865g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f9866h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f9867i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final t4 f9868j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final List<Function2<androidx.compose.runtime.h0, Integer, Unit>> f9869k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final Function4<Integer, u4, androidx.compose.runtime.h0, Integer, Unit> f9870l;

    public /* synthetic */ d5(boolean z10, t.e eVar, t.n nVar, float f10, a2 a2Var, float f11, int i10, int i11, int i12, t4 t4Var, List list, Function4 function4, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, eVar, nVar, f10, a2Var, f11, i10, i11, i12, t4Var, list, function4);
    }

    private final float A() {
        return this.f9864f;
    }

    private final int B() {
        return this.f9865g;
    }

    private final int C() {
        return this.f9866h;
    }

    private final int D() {
        return this.f9867i;
    }

    public static d5 F(d5 d5Var, boolean z10, t.e eVar, t.n nVar, float f10, a2 a2Var, float f11, int i10, int i11, int i12, t4 t4Var, List list, Function4 function4, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            z10 = d5Var.f9859a;
        }
        if ((i13 & 2) != 0) {
            eVar = d5Var.f9860b;
        }
        if ((i13 & 4) != 0) {
            nVar = d5Var.f9861c;
        }
        if ((i13 & 8) != 0) {
            f10 = d5Var.f9862d;
        }
        if ((i13 & 16) != 0) {
            a2Var = d5Var.f9863e;
        }
        if ((i13 & 32) != 0) {
            f11 = d5Var.f9864f;
        }
        if ((i13 & 64) != 0) {
            i10 = d5Var.f9865g;
        }
        if ((i13 & 128) != 0) {
            i11 = d5Var.f9866h;
        }
        if ((i13 & 256) != 0) {
            i12 = d5Var.f9867i;
        }
        if ((i13 & 512) != 0) {
            t4Var = d5Var.f9868j;
        }
        if ((i13 & 1024) != 0) {
            list = d5Var.f9869k;
        }
        if ((i13 & 2048) != 0) {
            function4 = d5Var.f9870l;
        }
        Function4 function42 = function4;
        d5Var.getClass();
        t4 t4Var2 = t4Var;
        int i14 = i11;
        float f12 = f11;
        List list2 = list;
        int i15 = i12;
        int i16 = i10;
        a2 a2Var2 = a2Var;
        t.n nVar2 = nVar;
        return new d5(z10, eVar, nVar2, f10, a2Var2, f12, i16, i14, i15, t4Var2, list2, function42);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 H(d5 d5Var, androidx.compose.ui.layout.n3 n3Var, androidx.compose.ui.unit.c cVar) {
        return d5Var.I(n3Var, cVar.x());
    }

    private final androidx.compose.ui.layout.g1 I(final androidx.compose.ui.layout.n3 n3Var, long j10) {
        if (this.f9865g <= 0 || this.f9866h == 0 || this.f9867i == 0 || (androidx.compose.ui.unit.c.o(j10) == 0 && this.f9868j.p() != p4.a.Visible)) {
            return androidx.compose.ui.layout.h1.h8(n3Var, 0, 0, null, new z4(), 4, null);
        }
        j1 j1Var = new j1(this.f9865g, new Function2() { // from class: androidx.compose.foundation.layout.a5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return d5.K(n3Var, this, ((Integer) obj).intValue(), (u4) obj2);
            }
        });
        this.f9868j.q(this.f9865g);
        this.f9868j.u(this, j10, new Function2() { // from class: androidx.compose.foundation.layout.b5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return d5.M(this.f9784a, n3Var, ((Boolean) obj).booleanValue(), ((Integer) obj2).intValue());
            }
        });
        return o4.u(n3Var, this, j1Var, this.f9862d, this.f9864f, w7.d(j10, this.f9859a ? e7.Horizontal : e7.Vertical), this.f9867i, this.f9866h, this.f9868j);
    }

    private static final Unit J(t2.a aVar) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List K(androidx.compose.ui.layout.n3 n3Var, final d5 d5Var, final int i10, final u4 u4Var) {
        return n3Var.w6(Integer.valueOf(i10), new androidx.compose.runtime.internal.z(-195060736, true, new Function2() { // from class: androidx.compose.foundation.layout.x4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return d5.L(this.f10654a, i10, u4Var, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 20683, key = -195060736, startOffset = 20653)
    @androidx.compose.runtime.q
    public static final Unit L(d5 d5Var, int i10, u4 u4Var, androidx.compose.runtime.h0 h0Var, int i11) {
        if (h0Var.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-195060736, i11, -1, "androidx.compose.foundation.layout.FlowMeasureLazyPolicy.measure.<anonymous>.<anonymous> (ContextualFlowLayout.kt:486)");
            }
            d5Var.f9870l.H(Integer.valueOf(i10), u4Var, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.e1 M(d5 d5Var, androidx.compose.ui.layout.n3 n3Var, boolean z10, int i10) {
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2 = (Function2) CollectionsKt.b3(d5Var.f9869k, !z10 ? 1 : 0);
        if (function2 == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z10);
        sb2.append(d5Var.f9865g);
        sb2.append(i10);
        return (androidx.compose.ui.layout.e1) CollectionsKt.b3(n3Var.w6(sb2.toString(), function2), 0);
    }

    public static Unit d(t2.a aVar) {
        return Unit.f107790a;
    }

    private final t4 o() {
        return this.f9868j;
    }

    private final List<Function2<androidx.compose.runtime.h0, Integer, Unit>> s() {
        return this.f9869k;
    }

    private final Function4<Integer, u4, androidx.compose.runtime.h0, Integer, Unit> v() {
        return this.f9870l;
    }

    private final float y() {
        return this.f9862d;
    }

    @qd.l
    public final d5 E(boolean z10, @qd.l t.e eVar, @qd.l t.n nVar, float f10, @qd.l a2 a2Var, float f11, int i10, int i11, int i12, @qd.l t4 t4Var, @qd.l List<? extends Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>> list, @qd.l Function4<? super Integer, ? super u4, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        return new d5(z10, eVar, nVar, f10, a2Var, f11, i10, i11, i12, t4Var, list, function4);
    }

    @qd.l
    public final Function2<androidx.compose.ui.layout.n3, androidx.compose.ui.unit.c, androidx.compose.ui.layout.g1> G() {
        return new y4(this);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d5)) {
            return false;
        }
        d5 d5Var = (d5) obj;
        return this.f9859a == d5Var.f9859a && Intrinsics.g(this.f9860b, d5Var.f9860b) && Intrinsics.g(this.f9861c, d5Var.f9861c) && androidx.compose.ui.unit.i.l(this.f9862d, d5Var.f9862d) && Intrinsics.g(this.f9863e, d5Var.f9863e) && androidx.compose.ui.unit.i.l(this.f9864f, d5Var.f9864f) && this.f9865g == d5Var.f9865g && this.f9866h == d5Var.f9866h && this.f9867i == d5Var.f9867i && Intrinsics.g(this.f9868j, d5Var.f9868j) && Intrinsics.g(this.f9869k, d5Var.f9869k) && Intrinsics.g(this.f9870l, d5Var.f9870l);
    }

    public int hashCode() {
        return this.f9870l.hashCode() + c5.a(this.f9869k, (this.f9868j.hashCode() + androidx.compose.animation.core.r1.a(this.f9867i, androidx.compose.animation.core.r1.a(this.f9866h, androidx.compose.animation.core.r1.a(this.f9865g, androidx.compose.animation.v0.a(this.f9864f, (this.f9863e.hashCode() + androidx.compose.animation.v0.a(this.f9862d, (this.f9861c.hashCode() + ((this.f9860b.hashCode() + (Boolean.hashCode(this.f9859a) * 31)) * 31)) * 31, 31)) * 31, 31), 31), 31), 31)) * 31, 31);
    }

    @Override // androidx.compose.foundation.layout.w4
    public boolean i() {
        return this.f9859a;
    }

    @Override // androidx.compose.foundation.layout.w4
    @qd.l
    public a2 l() {
        return this.f9863e;
    }

    public final boolean m() {
        return this.f9859a;
    }

    @Override // androidx.compose.foundation.layout.w4
    @qd.l
    public t.n q() {
        return this.f9861c;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("FlowMeasureLazyPolicy(isHorizontal=");
        sb2.append(this.f9859a);
        sb2.append(", horizontalArrangement=");
        sb2.append(this.f9860b);
        sb2.append(", verticalArrangement=");
        sb2.append(this.f9861c);
        sb2.append(", mainAxisSpacing=");
        androidx.compose.foundation.j1.a(this.f9862d, sb2, ", crossAxisAlignment=");
        sb2.append(this.f9863e);
        sb2.append(", crossAxisArrangementSpacing=");
        androidx.compose.foundation.j1.a(this.f9864f, sb2, ", itemCount=");
        sb2.append(this.f9865g);
        sb2.append(", maxLines=");
        sb2.append(this.f9866h);
        sb2.append(", maxItemsInMainAxis=");
        sb2.append(this.f9867i);
        sb2.append(", overflow=");
        sb2.append(this.f9868j);
        sb2.append(", overflowComposables=");
        sb2.append(this.f9869k);
        sb2.append(", getComposable=");
        sb2.append(this.f9870l);
        sb2.append(')');
        return sb2.toString();
    }

    @Override // androidx.compose.foundation.layout.w4
    @qd.l
    public t.e u() {
        return this.f9860b;
    }

    @qd.l
    public final t.e w() {
        return this.f9860b;
    }

    @qd.l
    public final t.n x() {
        return this.f9861c;
    }

    @qd.l
    public final a2 z() {
        return this.f9863e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private d5(boolean z10, t.e eVar, t.n nVar, float f10, a2 a2Var, float f11, int i10, int i11, int i12, t4 t4Var, List<? extends Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>> list, Function4<? super Integer, ? super u4, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        this.f9859a = z10;
        this.f9860b = eVar;
        this.f9861c = nVar;
        this.f9862d = f10;
        this.f9863e = a2Var;
        this.f9864f = f11;
        this.f9865g = i10;
        this.f9866h = i11;
        this.f9867i = i12;
        this.f9868j = t4Var;
        this.f9869k = list;
        this.f9870l = function4;
    }
}