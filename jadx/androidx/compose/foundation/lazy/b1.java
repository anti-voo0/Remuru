package androidx.compose.foundation.lazy;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: LazyDsl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bg\u0018\u00002\u00020\u0001JE\u0010\n\u001a\u00020\u00062\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u001c\u0010\t\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u001c\u0010\t\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0002\b\bH\u0017¢\u0006\u0004\b\f\u0010\rJ\u0098\u0001\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2%\b\u0002\u0010\u0002\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00042%\b\u0002\u0010\u0003\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000421\u0010\u0014\u001a-\u0012\u0004\u0012\u00020\u0005\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\u0002\b\u0007¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016Jq\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2%\b\u0002\u0010\u0002\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000421\u0010\u0014\u001a-\u0012\u0004\u0012\u00020\u0005\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\u0002\b\u0007¢\u0006\u0002\b\bH\u0017¢\u0006\u0004\b\u0017\u0010\u0018JE\u0010\u0019\u001a\u00020\u00062\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u001c\u0010\t\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0002\b\bH\u0017¢\u0006\u0004\b\u0019\u0010\u000bJK\u0010\u001a\u001a\u00020\u00062\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00012\"\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\u0002\b\u0007¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/b1;", "", "key", "contentType", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/i;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "b", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "D", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "", "count", "Lkotlin/ParameterName;", "name", "index", "Lkotlin/Function2;", "itemContent", "n", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "A", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "y", "a", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function4;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@v1
public interface b1 {

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static void a(@qd.l b1 b1Var, @qd.m Object obj, @qd.m Object obj2, @qd.l Function3<? super i, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            b1.t(b1Var, obj, obj2, function3);
            throw null;
        }

        @Deprecated
        public static void e(@qd.l b1 b1Var, int i10, @qd.m Function1<? super Integer, ? extends Object> function1, @qd.l Function1<? super Integer, ? extends Object> function12, @qd.l Function4<? super i, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
            b1.u(b1Var, i10, function1, function12, function4);
            throw null;
        }

        @Deprecated
        public static void j(@qd.l b1 b1Var, @qd.m Object obj, @qd.m Object obj2, @qd.l Function4<? super i, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
            b1.super.a(obj, obj2, function4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f10775a = new b();

        b() {
        }

        public final Void d(int i10) {
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            ((Number) obj).intValue();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 5856, key = -764088514, startOffset = 5838)
    @androidx.compose.runtime.q
    static Unit B(Function3 function3, i iVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        if ((i11 & 6) == 0) {
            i11 |= h0Var.M(iVar) ? 4 : 2;
        }
        if (h0Var.r((i11 & 131) != 130, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-764088514, i11, -1, "androidx.compose.foundation.lazy.LazyListScope.stickyHeader.<anonymous> (LazyDsl.kt:122)");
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

    static /* synthetic */ void F(b1 b1Var, Object obj, Object obj2, Function4 function4, int i10, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stickyHeader");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        if ((i10 & 2) != 0) {
            obj2 = null;
        }
        b1Var.a(obj, obj2, function4);
    }

    private static Object c(int i10) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 7440, key = 1691919627, startOffset = 7413)
    @androidx.compose.runtime.q
    static Unit e(Function4 function4, i iVar, androidx.compose.runtime.h0 h0Var, int i10) {
        if ((i10 & 6) == 0) {
            i10 |= h0Var.M(iVar) ? 4 : 2;
        }
        if (h0Var.r((i10 & 19) != 18, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1691919627, i10, -1, "androidx.compose.foundation.lazy.LazyListScope.stickyHeader.<anonymous> (LazyDsl.kt:148)");
            }
            function4.H(iVar, 0, h0Var, Integer.valueOf((i10 & 14) | 48));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    static /* synthetic */ void g(b1 b1Var, Object obj, Object obj2, Function3 function3, int i10, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stickyHeader");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        if ((i10 & 2) != 0) {
            obj2 = null;
        }
        b1Var.y(obj, obj2, function3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void h(b1 b1Var, int i10, Function1 function1, Function1 function12, Function4 function4, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        if ((i11 & 2) != 0) {
            function1 = null;
        }
        if ((i11 & 4) != 0) {
            function12 = b.f10775a;
        }
        b1Var.n(i10, function1, function12, function4);
    }

    static /* synthetic */ void i(b1 b1Var, Object obj, Object obj2, Function3 function3, int i10, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        if ((i10 & 2) != 0) {
            obj2 = null;
        }
        b1Var.b(obj, obj2, function3);
    }

    static /* synthetic */ void q(b1 b1Var, Object obj, Function3 function3, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        b1Var.D(obj, function3);
    }

    static /* synthetic */ Object r(int i10) {
        return null;
    }

    static /* synthetic */ void t(b1 b1Var, Object obj, Object obj2, Function3 function3) {
        super.b(obj, obj2, function3);
        throw null;
    }

    static /* synthetic */ void u(b1 b1Var, int i10, Function1 function1, Function1 function12, Function4 function4) {
        super.n(i10, function1, function12, function4);
        throw null;
    }

    static /* synthetic */ void x(b1 b1Var, int i10, Function1 function1, Function4 function4, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        if ((i11 & 2) != 0) {
            function1 = null;
        }
        b1Var.A(i10, function1, function4);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    /* synthetic */ default void A(int i10, Function1 function1, Function4 function4) {
        n(i10, function1, new z0(), function4);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    /* synthetic */ default void D(Object obj, Function3 function3) {
        b(obj, null, function3);
    }

    default void a(@qd.m Object obj, @qd.m Object obj2, @qd.l final Function4<? super i, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        b(obj, obj2, new androidx.compose.runtime.internal.z(1691919627, true, new Function3() { // from class: androidx.compose.foundation.lazy.a1
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj3, Object obj4, Object obj5) {
                return b1.e(function4, (i) obj3, (androidx.compose.runtime.h0) obj4, ((Integer) obj5).intValue());
            }
        }));
    }

    default void b(@qd.m Object obj, @qd.m Object obj2, @qd.l Function3<? super i, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
        throw new IllegalStateException("The method is not implemented");
    }

    default void n(int i10, @qd.m Function1<? super Integer, ? extends Object> function1, @qd.l Function1<? super Integer, ? extends Object> function12, @qd.l Function4<? super i, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        throw new IllegalStateException("The method is not implemented");
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Please use the overload with indexing capabilities.", replaceWith = @ReplaceWith(expression = "stickyHeader(key, contentType, { _ -> content() })", imports = {}))
    default void y(Object obj, Object obj2, final Function3 function3) {
        a(obj, obj2, new androidx.compose.runtime.internal.z(-764088514, true, new Function4() { // from class: androidx.compose.foundation.lazy.y0
            @Override // kotlin.jvm.functions.Function4
            public final Object H(Object obj3, Object obj4, Object obj5, Object obj6) {
                return b1.B(function3, (i) obj3, ((Integer) obj4).intValue(), (androidx.compose.runtime.h0) obj5, ((Integer) obj6).intValue());
            }
        }));
    }
}