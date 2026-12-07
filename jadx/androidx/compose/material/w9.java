package androidx.compose.material;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Drawer.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0007\u0018\u0000 62\u00020\u0001:\u0001\u001bB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u000eJ&\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0087@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0018\u0010\u0019R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR$\u0010%\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000b\"\u0004\b#\u0010$R\u001a\u0010\u0010\u001a\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b(\u0010)\u001a\u0004\b&\u0010'R\u001a\u0010,\u001a\u00020\u00128FX\u0087\u0004¢\u0006\f\u0012\u0004\b+\u0010)\u001a\u0004\b*\u0010\u0019R\u0011\u0010/\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0011\u00101\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b0\u0010.R\u0011\u00103\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b2\u0010'R\u0011\u00105\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b4\u0010.¨\u00067"}, d2 = {"Landroidx/compose/material/w9;", "", "Landroidx/compose/material/x9;", "initialValue", "Lkotlin/Function1;", "", "confirmStateChange", "<init>", "(Landroidx/compose/material/x9;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/unit/e;", "t", "()Landroidx/compose/ui/unit/e;", "", "s", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "targetValue", "Landroidx/compose/animation/core/n;", "", "anim", "g", "(Landroidx/compose/material/x9;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "w", "(Landroidx/compose/material/x9;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "()F", "Landroidx/compose/material/z;", "a", "Landroidx/compose/material/z;", "i", "()Landroidx/compose/material/z;", "anchoredDraggableState", "b", "Landroidx/compose/ui/unit/e;", "k", "v", "(Landroidx/compose/ui/unit/e;)V", "density", "n", "()Landroidx/compose/material/x9;", "o", "()V", "l", "m", "offset", "r", "()Z", "isOpen", "q", "isClosed", "j", "currentValue", "p", "isAnimationRunning", "c", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Drawer.kt\nandroidx/compose/material/DrawerState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,838:1\n1#2:839\n*E\n"})
public final class w9 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f19685c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f19686d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final z<x9> f19687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.e f19688b;

    /* JADX INFO: compiled from: Drawer.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/material/w9$a;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/material/x9;", "", "confirmStateChange", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material/w9;", "c", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static w9 a(Function1 function1, x9 x9Var) {
            return new w9(x9Var, function1);
        }

        public static x9 b(androidx.compose.runtime.saveable.h0 h0Var, w9 w9Var) {
            return w9Var.j();
        }

        private static final x9 d(androidx.compose.runtime.saveable.h0 h0Var, w9 w9Var) {
            return w9Var.j();
        }

        private static final w9 e(Function1 function1, x9 x9Var) {
            return new w9(x9Var, function1);
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<w9, x9> c(@qd.l final Function1<? super x9, Boolean> function1) {
            return androidx.compose.runtime.saveable.g0.e(new u9(), new Function1() { // from class: androidx.compose.material.v9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return new w9((x9) obj, function1);
                }
            });
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public w9(@qd.l x9 x9Var, @qd.l Function1<? super x9, Boolean> function1) {
        this.f19687a = new z<>(x9Var, new Function1() { // from class: androidx.compose.material.s9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(w9.e(this.f19292a, ((Float) obj).floatValue()));
            }
        }, new Function0() { // from class: androidx.compose.material.t9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(w9.f(this.f19389a));
            }
        }, o9.f18368d, function1);
    }

    public static /* synthetic */ boolean c(x9 x9Var) {
        return true;
    }

    private static final boolean d(x9 x9Var) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float e(w9 w9Var, float f10) {
        return w9Var.t().va(o9.f18366b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float f(w9 w9Var) {
        return w9Var.t().va(o9.f18367c);
    }

    @ga
    public static /* synthetic */ void m() {
    }

    @ga
    public static /* synthetic */ void o() {
    }

    private final androidx.compose.ui.unit.e t() {
        androidx.compose.ui.unit.e eVar = this.f19688b;
        if (eVar != null) {
            return eVar;
        }
        throw new IllegalArgumentException(("The density on DrawerState (" + this + ") was not set. Did you use DrawerState with the Drawer composable?").toString());
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "This method has been replaced by the open and close methods. The animation spec is now an implementation detail of ModalDrawer.")
    @qd.m
    @ga
    public final Object g(@qd.l x9 x9Var, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l Continuation<? super Unit> continuation) {
        Object objG = r.g(this.f19687a, x9Var, 0.0f, continuation, 2, null);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    @qd.m
    public final Object h(@qd.l Continuation<? super Unit> continuation) {
        Object objG = r.g(this.f19687a, x9.Closed, 0.0f, continuation, 2, null);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    @qd.l
    public final z<x9> i() {
        return this.f19687a;
    }

    @qd.l
    public final x9 j() {
        return this.f19687a.y();
    }

    @qd.m
    public final androidx.compose.ui.unit.e k() {
        return this.f19688b;
    }

    public final float l() {
        return this.f19687a.C();
    }

    @qd.l
    public final x9 n() {
        return this.f19687a.F();
    }

    public final boolean p() {
        return this.f19687a.H();
    }

    public final boolean q() {
        return j() == x9.Closed;
    }

    public final boolean r() {
        return j() == x9.Open;
    }

    @qd.m
    public final Object s(@qd.l Continuation<? super Unit> continuation) {
        Object objG = r.g(this.f19687a, x9.Open, 0.0f, continuation, 2, null);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    public final float u() {
        return this.f19687a.K();
    }

    public final void v(@qd.m androidx.compose.ui.unit.e eVar) {
        this.f19688b = eVar;
    }

    @qd.m
    public final Object w(@qd.l x9 x9Var, @qd.l Continuation<? super Unit> continuation) {
        Object objK = r.k(this.f19687a, x9Var, continuation);
        return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Unit.f107790a;
    }

    public /* synthetic */ w9(x9 x9Var, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(x9Var, (i10 & 2) != 0 ? new r9() : function1);
    }
}