package androidx.compose.ui;

import androidx.compose.ui.g0;
import androidx.compose.ui.platform.l2;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: ComposedModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aJ\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0019\b\u0002\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u00042\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0001¢\u0006\u0002\b\u0006¢\u0006\u0002\b\u0004¢\u0006\u0004\b\b\u0010\t\u001a\\\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0019\b\u0002\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u00042\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0001¢\u0006\u0002\b\u0006¢\u0006\u0002\b\u0004¢\u0006\u0004\b\u000e\u0010\u000f\u001af\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0019\b\u0002\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u00042\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0001¢\u0006\u0002\b\u0006¢\u0006\u0002\b\u0004¢\u0006\u0004\b\u0011\u0010\u0012\u001ap\u0010\u0014\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0019\b\u0002\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u00042\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0001¢\u0006\u0002\b\u0006¢\u0006\u0002\b\u0004¢\u0006\u0004\b\u0014\u0010\u0015\u001aj\u0010\u0018\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0016\u0010\u0017\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\f0\u0016\"\u0004\u0018\u00010\f2\u0019\b\u0002\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u00042\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0001¢\u0006\u0002\b\u0006¢\u0006\u0002\b\u0004¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001b\u0010\u001c\u001a\u00020\u0000*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001b\u0010\u001e\u001a\u00020\u0000*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001e\u0010\u001d\u001a\u001b\u0010\u001f\u001a\u00020\u0000*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u001f\u0010\u001d\u001a\u001b\u0010 \u001a\u00020\u0000*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b \u0010\u001d¨\u0006!"}, d2 = {"Landroidx/compose/ui/g0;", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/n2;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "Landroidx/compose/runtime/q;", "factory", "f", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/g0;", "", "fullyQualifiedName", "", "key1", "d", "(Landroidx/compose/ui/g0;Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/g0;", "key2", "c", "(Landroidx/compose/ui/g0;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/g0;", "key3", "b", "(Landroidx/compose/ui/g0;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/g0;", "", "keys", "e", "(Landroidx/compose/ui/g0;Ljava/lang/String;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/g0;", "Landroidx/compose/runtime/h0;", "modifier", "n", "(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;", "m", "l", "o", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class n {

    /* JADX INFO: compiled from: ComposedModifier.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/g0$c;", "it", "", "d", "(Landroidx/compose/ui/g0$c;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<g0.c, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f34483b = new a(1);

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(g0.c cVar) {
            return Boolean.valueOf(!(cVar instanceof m));
        }
    }

    /* JADX INFO: compiled from: ComposedModifier.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/g0;", "acc", "Landroidx/compose/ui/g0$c;", "element", "d", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/g0$c;)Landroidx/compose/ui/g0;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function2<g0, g0.c, g0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.h0 f34484b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.runtime.h0 h0Var) {
            super(2);
            this.f34484b = h0Var;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final g0 invoke(g0 g0Var, g0.c cVar) {
            boolean z10 = cVar instanceof m;
            g0 g0VarM = cVar;
            if (z10) {
                Function3<g0, androidx.compose.runtime.h0, Integer, g0> function3D = ((m) cVar).d();
                Intrinsics.n(function3D, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, kotlin.Int, androidx.compose.ui.Modifier>");
                TypeIntrinsics.q(function3D, 3);
                g0VarM = n.m(this.f34484b, function3D.r(g0.O, this.f34484b, 0));
            }
            return g0Var.w3(g0VarM);
        }
    }

    @qd.l
    public static final g0 b(@qd.l g0 g0Var, @qd.l String str, @qd.m Object obj, @qd.m Object obj2, @qd.m Object obj3, @qd.l Function1<? super n2, Unit> function1, @qd.l Function3<? super g0, ? super androidx.compose.runtime.h0, ? super Integer, ? extends g0> function3) {
        return g0Var.w3(new d0(str, obj, obj2, obj3, function1, function3));
    }

    @qd.l
    public static final g0 c(@qd.l g0 g0Var, @qd.l String str, @qd.m Object obj, @qd.m Object obj2, @qd.l Function1<? super n2, Unit> function1, @qd.l Function3<? super g0, ? super androidx.compose.runtime.h0, ? super Integer, ? extends g0> function3) {
        return g0Var.w3(new c0(str, obj, obj2, function1, function3));
    }

    @qd.l
    public static final g0 d(@qd.l g0 g0Var, @qd.l String str, @qd.m Object obj, @qd.l Function1<? super n2, Unit> function1, @qd.l Function3<? super g0, ? super androidx.compose.runtime.h0, ? super Integer, ? extends g0> function3) {
        return g0Var.w3(new b0(str, obj, function1, function3));
    }

    @qd.l
    public static final g0 e(@qd.l g0 g0Var, @qd.l String str, @qd.l Object[] objArr, @qd.l Function1<? super n2, Unit> function1, @qd.l Function3<? super g0, ? super androidx.compose.runtime.h0, ? super Integer, ? extends g0> function3) {
        return g0Var.w3(new e0(str, objArr, function1, function3));
    }

    @qd.l
    public static final g0 f(@qd.l g0 g0Var, @qd.l Function1<? super n2, Unit> function1, @qd.l Function3<? super g0, ? super androidx.compose.runtime.h0, ? super Integer, ? extends g0> function3) {
        return g0Var.w3(new m(function1, function3));
    }

    public static /* synthetic */ g0 g(g0 g0Var, String str, Object obj, Object obj2, Object obj3, Function1 function1, Function3 function3, int i10, Object obj4) {
        if ((i10 & 16) != 0) {
            function1 = l2.b();
        }
        return b(g0Var, str, obj, obj2, obj3, function1, function3);
    }

    public static /* synthetic */ g0 h(g0 g0Var, String str, Object obj, Object obj2, Function1 function1, Function3 function3, int i10, Object obj3) {
        if ((i10 & 8) != 0) {
            function1 = l2.b();
        }
        return c(g0Var, str, obj, obj2, function1, function3);
    }

    public static /* synthetic */ g0 i(g0 g0Var, String str, Object obj, Function1 function1, Function3 function3, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            function1 = l2.b();
        }
        return d(g0Var, str, obj, function1, function3);
    }

    public static /* synthetic */ g0 j(g0 g0Var, String str, Object[] objArr, Function1 function1, Function3 function3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function1 = l2.b();
        }
        return e(g0Var, str, objArr, function1, function3);
    }

    public static /* synthetic */ g0 k(g0 g0Var, Function1 function1, Function3 function3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = l2.b();
        }
        return f(g0Var, function1, function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g0 m(androidx.compose.runtime.h0 h0Var, g0 g0Var) {
        if (g0Var.P(a.f34483b)) {
            return g0Var;
        }
        h0Var.q0(1219399079);
        g0 g0Var2 = (g0) g0Var.M(g0.O, new b(h0Var));
        h0Var.F0();
        return g0Var2;
    }

    @qd.l
    @JvmName(name = "materializeModifier")
    public static final g0 n(@qd.l androidx.compose.runtime.h0 h0Var, @qd.l g0 g0Var) {
        h0Var.N(439770924);
        g0 g0VarM = m(h0Var, g0Var);
        h0Var.J();
        return g0VarM;
    }

    @qd.l
    public static final g0 o(@qd.l androidx.compose.runtime.h0 h0Var, @qd.l g0 g0Var) {
        return g0Var == g0.O ? g0Var : n(h0Var, new o(h0Var.u()).w3(g0Var));
    }
}