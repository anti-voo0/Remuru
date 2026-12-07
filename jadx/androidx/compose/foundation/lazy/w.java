package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.w2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyListIntervalContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B \u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tJ\u0094\u0001\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2#\u0010\u0010\u001a\u001f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00042#\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000421\u0010\u0015\u001a-\u0012\u0004\u0012\u00020\u0013\u0012\u0013\u0012\u00110\n¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017JA\u0010\u0018\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019JG\u0010\u001a\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR \u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0011\u0010(\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Landroidx/compose/foundation/lazy/w;", "Landroidx/compose/foundation/lazy/layout/d0;", "Landroidx/compose/foundation/lazy/s;", "Landroidx/compose/foundation/lazy/b1;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "content", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "count", "Lkotlin/ParameterName;", "name", "index", "", "key", "contentType", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/i;", "Landroidx/compose/runtime/q;", "itemContent", "n", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "b", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "a", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function4;)V", "Landroidx/compose/foundation/lazy/layout/w2;", "Landroidx/compose/foundation/lazy/layout/w2;", "R", "()Landroidx/compose/foundation/lazy/layout/w2;", "intervals", "Landroidx/collection/y1;", "c", "Landroidx/collection/y1;", "_headerIndexes", "Landroidx/collection/m0;", "Q", "()Landroidx/collection/m0;", "headerIndexes", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyListIntervalContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListIntervalContent.kt\nandroidx/compose/foundation/lazy/LazyListIntervalContent\n+ 2 IntList.kt\nandroidx/collection/IntListKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n905#2:81\n1#3:82\n*S KotlinDebug\n*F\n+ 1 LazyListIntervalContent.kt\nandroidx/compose/foundation/lazy/LazyListIntervalContent\n*L\n67#1:81\n*E\n"})
public final class w extends androidx.compose.foundation.lazy.layout.d0<s> implements b1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f12198d = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final w2<s> f12199b = new w2<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private androidx.collection.y1 f12200c;

    public w(@qd.l Function1<? super b1, Unit> function1) {
        function1.invoke(this);
    }

    public static Object N(Object obj, int i10) {
        return obj;
    }

    public static Object P(Object obj, int i10) {
        return obj;
    }

    private static final Object S(Object obj, int i10) {
        return obj;
    }

    private static final Object T(Object obj, int i10) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 2085, key = -857469575, startOffset = 2072)
    @androidx.compose.runtime.q
    public static final Unit U(Function3 function3, i iVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        if ((i11 & 6) == 0) {
            i11 |= h0Var.M(iVar) ? 4 : 2;
        }
        if (h0Var.r((i11 & 131) != 130, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-857469575, i11, -1, "androidx.compose.foundation.lazy.LazyListIntervalContent.item.<anonymous> (LazyListIntervalContent.kt:56)");
            }
            function3.r(iVar, h0Var, Integer.valueOf(i11 & 14));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 2497, key = -1588696110, startOffset = 2473)
    @androidx.compose.runtime.q
    public static final Unit V(Function4 function4, int i10, i iVar, androidx.compose.runtime.h0 h0Var, int i11) {
        if ((i11 & 6) == 0) {
            i11 |= h0Var.M(iVar) ? 4 : 2;
        }
        if (h0Var.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1588696110, i11, -1, "androidx.compose.foundation.lazy.LazyListIntervalContent.stickyHeader.<anonymous> (LazyListIntervalContent.kt:70)");
            }
            function4.H(iVar, Integer.valueOf(i10), h0Var, Integer.valueOf(i11 & 14));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    @Override // androidx.compose.foundation.lazy.layout.d0
    public androidx.compose.foundation.lazy.layout.p I() {
        return this.f12199b;
    }

    @qd.l
    public final androidx.collection.m0 Q() {
        androidx.collection.y1 y1Var = this.f12200c;
        return y1Var != null ? y1Var : androidx.collection.n0.c();
    }

    @qd.l
    public w2<s> R() {
        return this.f12199b;
    }

    @Override // androidx.compose.foundation.lazy.b1
    public void a(@qd.m Object obj, @qd.m Object obj2, @qd.l final Function4<? super i, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        androidx.collection.y1 y1Var = this.f12200c;
        if (y1Var == null) {
            y1Var = new androidx.collection.y1(0, 1, null);
            this.f12200c = y1Var;
        }
        y1Var.b0(this.f12199b.m());
        final int iM = this.f12199b.m();
        b(obj, obj2, new androidx.compose.runtime.internal.z(-1588696110, true, new Function3() { // from class: androidx.compose.foundation.lazy.v
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj3, Object obj4, Object obj5) {
                return w.V(function4, iM, (i) obj3, (androidx.compose.runtime.h0) obj4, ((Integer) obj5).intValue());
            }
        }));
    }

    @Override // androidx.compose.foundation.lazy.b1
    public void b(@qd.m Object obj, @qd.m Object obj2, @qd.l final Function3<? super i, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
        this.f12199b.c(1, new s(obj != null ? new t(obj) : null, new t(obj2), new androidx.compose.runtime.internal.z(-857469575, true, new Function4() { // from class: androidx.compose.foundation.lazy.u
            @Override // kotlin.jvm.functions.Function4
            public final Object H(Object obj3, Object obj4, Object obj5, Object obj6) {
                return w.U(function3, (i) obj3, ((Integer) obj4).intValue(), (androidx.compose.runtime.h0) obj5, ((Integer) obj6).intValue());
            }
        })));
    }

    @Override // androidx.compose.foundation.lazy.b1
    public void n(int i10, @qd.m Function1<? super Integer, ? extends Object> function1, @qd.l Function1<? super Integer, ? extends Object> function12, @qd.l Function4<? super i, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        this.f12199b.c(i10, new s(function1, function12, function4));
    }
}