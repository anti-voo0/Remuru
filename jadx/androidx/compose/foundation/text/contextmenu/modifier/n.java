package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.ui.g0;
import androidx.compose.ui.node.r2;
import androidx.compose.ui.node.s2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: TextContextMenuModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a*\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0001¢\u0006\u0004\b\u000b\u0010\u0007\u001aX\u0010\u000f\u001a\u00020\u0003*\u00020\f2\u001e\u0010\r\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0001\u0012\u0004\u0012\u00020\u00030\u00012#\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004\u0012\u0004\u0012\u00020\u00030\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0016\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/g0;", "Lkotlin/Function1;", "Lz/a;", "", "Lkotlin/ExtensionFunctionType;", "builder", "c", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "La0/b;", "", "filter", "f", "Landroidx/compose/ui/node/j;", "filterBlock", "builderBlock", "g", "(Landroidx/compose/ui/node/j;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "La0/d;", "d", "(Landroidx/compose/ui/node/j;)La0/d;", "a", "Z", "continueTraversal", "", "b", "Ljava/lang/String;", "wrongNodeTypeErrorMessage", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f13388a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f13389b = "TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode.";

    /* JADX INFO: compiled from: TextContextMenuModifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Function1<? super a0.b, ? extends Boolean>, Unit> {
        a(Object obj) {
            super(1, obj, z.a.class, "addFilter", "addFilter$foundation(Lkotlin/jvm/functions/Function1;)V", 0);
        }

        public final void i(Function1<? super a0.b, Boolean> function1) {
            ((z.a) this.receiver).b(function1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Function1<? super a0.b, ? extends Boolean> function1) {
            i(function1);
            return Unit.f107790a;
        }
    }

    public static /* synthetic */ boolean a(Function1 function1, Function1 function12, r2 r2Var) {
        h(function1, function12, r2Var);
        return true;
    }

    public static Unit b(z.a aVar, Function1 function1) {
        function1.invoke(aVar);
        return Unit.f107790a;
    }

    @qd.l
    public static final g0 c(@qd.l g0 g0Var, @qd.l Function1<? super z.a, Unit> function1) {
        return g0Var.w3(new androidx.compose.foundation.text.contextmenu.modifier.a(function1));
    }

    @qd.l
    public static final a0.d d(@qd.l androidx.compose.ui.node.j jVar) {
        final z.a aVar = new z.a();
        g(jVar, new a(aVar), new Function1() { // from class: androidx.compose.foundation.text.contextmenu.modifier.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((Function1) obj).invoke(aVar);
                return Unit.f107790a;
            }
        });
        return aVar.c();
    }

    private static final Unit e(z.a aVar, Function1 function1) {
        function1.invoke(aVar);
        return Unit.f107790a;
    }

    @qd.l
    public static final g0 f(@qd.l g0 g0Var, @qd.l Function1<? super a0.b, Boolean> function1) {
        return g0Var.w3(new f(function1));
    }

    private static final void g(androidx.compose.ui.node.j jVar, final Function1<? super Function1<? super a0.b, Boolean>, Unit> function1, final Function1<? super Function1<? super z.a, Unit>, Unit> function12) {
        s2.c(jVar, h.f13371a, new Function1() { // from class: androidx.compose.foundation.text.contextmenu.modifier.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                n.a(function12, function1, (r2) obj);
                return Boolean.TRUE;
            }
        });
    }

    private static final boolean h(Function1 function1, Function1 function12, r2 r2Var) {
        if (r2Var instanceof b) {
            function1.invoke(((b) r2Var).gc());
            return true;
        }
        if (!(r2Var instanceof g)) {
            throw new IllegalStateException("TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode.");
        }
        function12.invoke(((g) r2Var).gc());
        return true;
    }
}