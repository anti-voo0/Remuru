package androidx.compose.material;

import androidx.compose.runtime.h0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.node.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ExposedDropdownMenu.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u001aS\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\b¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\u0010\u001a\u00020\u0005*\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a=\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001d²\u0006\u000e\u0010\u001b\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001c\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002"}, d2 = {"", "expanded", "Lkotlin/Function1;", "", "onExpandedChange", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/material/ka;", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "j", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Lkotlin/Function0;", "", "menuLabel", "x", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/unit/t;", "windowBounds", "Landroidx/compose/ui/layout/j0;", "coordinates", "", "verticalMarginInPx", "onHeightUpdate", "A", "(Landroidx/compose/ui/unit/t;Landroidx/compose/ui/layout/j0;ILkotlin/jvm/functions/Function1;)V", "width", "menuHeight", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "ExposedDropdownMenu_androidKt")
@SourceDebugExtension({"SMAP\nExposedDropdownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material/ExposedDropdownMenu_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n*L\n1#1,671:1\n75#2:672\n1047#3,6:673\n1047#3,6:679\n1047#3,6:686\n1047#3,6:692\n1047#3,6:698\n1047#3,6:704\n1047#3,6:710\n1047#3,6:757\n1047#3,6:763\n1#4:685\n70#5:716\n67#5,9:717\n77#5:756\n79#6,6:726\n86#6,3:741\n89#6,2:750\n93#6:755\n347#7,9:732\n356#7,3:752\n4206#8,6:744\n54#9:769\n85#10:770\n78#11:771\n111#11,2:772\n78#11:774\n111#11,2:775\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material/ExposedDropdownMenu_androidKt\n*L\n96#1:672\n98#1:673,6\n99#1:679,6\n101#1:686,6\n104#1:692,6\n117#1:698,6\n121#1:704,6\n133#1:710,6\n141#1:757,6\n143#1:763,6\n119#1:716\n119#1:717,9\n119#1:756\n119#1:726,6\n119#1:741,3\n119#1:750,2\n119#1:755\n119#1:732,9\n119#1:752,3\n119#1:744,6\n122#1:769\n122#1:770\n98#1:771\n98#1:772,2\n99#1:774\n99#1:775,2\n*E\n"})
public final class cb {

    /* JADX INFO: compiled from: ExposedDropdownMenu.kt */
    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/material/cb$a", "Landroidx/compose/material/ka;", "Landroidx/compose/ui/g0;", "", "matchTextFieldWidth", "h", "(Landroidx/compose/ui/g0;Z)Landroidx/compose/ui/g0;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends ka {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.unit.e f16494b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.c5 f16495c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.c5 f16496d;

        a(androidx.compose.ui.unit.e eVar, androidx.compose.runtime.c5 c5Var, androidx.compose.runtime.c5 c5Var2) {
            this.f16494b = eVar;
            this.f16495c = c5Var;
            this.f16496d = c5Var2;
        }

        @Override // androidx.compose.material.ka
        public androidx.compose.ui.g0 h(androidx.compose.ui.g0 g0Var, boolean z10) {
            androidx.compose.ui.unit.e eVar = this.f16494b;
            androidx.compose.runtime.c5 c5Var = this.f16495c;
            androidx.compose.runtime.c5 c5Var2 = this.f16496d;
            androidx.compose.ui.g0 g0VarK = androidx.compose.foundation.layout.u9.k(g0Var, 0.0f, eVar.I4(c5Var.h()), 1, null);
            return z10 ? androidx.compose.foundation.layout.u9.B(g0VarK, eVar.I4(c5Var2.h())) : g0VarK;
        }
    }

    /* JADX INFO: compiled from: ExposedDropdownMenu.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f16497a;

        /* JADX INFO: compiled from: ExposedDropdownMenu.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.material.ExposedDropdownMenu_androidKt$expandable$1$1", f = "ExposedDropdownMenu.kt", i = {0}, l = {450, 451}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"}, v = 1)
        static final class a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f16498b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private /* synthetic */ Object f16499c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function0<Unit> f16500d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Function0<Unit> function0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f16500d = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f16500d, continuation);
                aVar.f16499c = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
            
                if (r11 == r0) goto L16;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                a aVar;
                androidx.compose.ui.input.pointer.c cVar;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f16498b;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.ui.input.pointer.c cVar2 = (androidx.compose.ui.input.pointer.c) this.f16499c;
                    androidx.compose.ui.input.pointer.u uVar = androidx.compose.ui.input.pointer.u.Initial;
                    this.f16499c = cVar2;
                    this.f16498b = 1;
                    aVar = this;
                    if (androidx.compose.foundation.gestures.j5.f(cVar2, false, uVar, aVar, 1, null) != coroutineSingletons) {
                        cVar = cVar2;
                    }
                    return coroutineSingletons;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    aVar = this;
                    if (((androidx.compose.ui.input.pointer.f0) obj) != null) {
                        aVar.f16500d.invoke();
                    }
                    return Unit.f107790a;
                }
                cVar = (androidx.compose.ui.input.pointer.c) this.f16499c;
                ResultKt.n(obj);
                aVar = this;
                androidx.compose.ui.input.pointer.u uVar2 = androidx.compose.ui.input.pointer.u.Initial;
                aVar.f16499c = null;
                aVar.f16498b = 2;
                obj = androidx.compose.foundation.gestures.j5.w(cVar, uVar2, this);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
                return ((a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        b(Function0<Unit> function0) {
            this.f16497a = function0;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            Object objE = androidx.compose.foundation.gestures.z2.e(n0Var, new a(this.f16497a, null), continuation);
            return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
        }
    }

    private static final void A(androidx.compose.ui.unit.t tVar, androidx.compose.ui.layout.j0 j0Var, int i10, Function1<? super Integer, Unit> function1) {
        if (j0Var == null) {
            return;
        }
        function1.invoke(Integer.valueOf(((int) Math.max(androidx.compose.ui.layout.k0.d(j0Var, true).B() - tVar.B(), (tVar.j() - tVar.B()) - androidx.compose.ui.layout.k0.d(j0Var, true).j())) - i10));
    }

    public static Unit c(androidx.compose.runtime.c5 c5Var, int i10) {
        c5Var.o(i10);
        return Unit.f107790a;
    }

    public static Unit f(androidx.compose.runtime.c5 c5Var, int i10) {
        c5Var.o(i10);
        return Unit.f107790a;
    }

    public static boolean g(Function0 function0) {
        function0.invoke();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    @androidx.compose.runtime.internal.k0(endOffset = 6106, key = -1337700255, startOffset = 3837)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @ga
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(final boolean z10, @qd.l final Function1<? super Boolean, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, @qd.l final Function3<? super ka, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.runtime.o7 o7VarC0;
        Object obj;
        final uq uqVar;
        final int i13;
        final androidx.compose.runtime.c5 c5Var;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1337700255);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 == 0) {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            if ((i10 & 3072) == 0) {
                i12 |= h0VarA0.t0(function3) ? 2048 : 1024;
            }
            if (h0VarA0.r((i12 & 1171) == 1170, i12 & 1)) {
                h0VarA0.E();
            } else {
                if (i14 != 0) {
                    g0Var2 = androidx.compose.ui.g0.O;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1337700255, i12, -1, "androidx.compose.material.ExposedDropdownMenuBox (ExposedDropdownMenu.kt:94)");
                }
                androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
                final uq uqVarH = sa.h(h0VarA0, 0);
                Object objR0 = h0VarA0.r0();
                h0.a aVar = androidx.compose.runtime.h0.f30440a;
                if (objR0 == aVar.a()) {
                    objR0 = androidx.compose.runtime.b8.b(0);
                    h0VarA0.h0(objR0);
                }
                final androidx.compose.runtime.c5 c5Var2 = (androidx.compose.runtime.c5) objR0;
                Object objR02 = h0VarA0.r0();
                if (objR02 == aVar.a()) {
                    objR02 = androidx.compose.runtime.b8.b(0);
                    h0VarA0.h0(objR02);
                }
                final androidx.compose.runtime.c5 c5Var3 = (androidx.compose.runtime.c5) objR02;
                final int iF8 = eVar.f8(id.x());
                Object objR03 = h0VarA0.r0();
                if (objR03 == aVar.a()) {
                    objR03 = new androidx.compose.ui.node.h2();
                    h0VarA0.h0(objR03);
                }
                final androidx.compose.ui.node.h2 h2Var = (androidx.compose.ui.node.h2) objR03;
                boolean zM = h0VarA0.M(eVar) | h0VarA0.T(c5Var3.h()) | h0VarA0.T(c5Var2.h());
                Object objR04 = h0VarA0.r0();
                if (zM || objR04 == aVar.a()) {
                    objR04 = new a(eVar, c5Var3, c5Var2);
                    h0VarA0.h0(objR04);
                }
                a aVar2 = (a) objR04;
                Object objR05 = h0VarA0.r0();
                if (objR05 == aVar.a()) {
                    objR05 = new androidx.compose.ui.focus.k0();
                    h0VarA0.h0(objR05);
                }
                final androidx.compose.ui.focus.k0 k0Var = (androidx.compose.ui.focus.k0) objR05;
                boolean zT0 = h0VarA0.t0(h2Var) | h0VarA0.t0(uqVarH) | h0VarA0.T(iF8);
                Object objR06 = h0VarA0.r0();
                if (zT0 || objR06 == aVar.a()) {
                    obj = new Function1() { // from class: androidx.compose.material.wa
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return cb.l(h2Var, uqVarH, iF8, c5Var2, c5Var3, (androidx.compose.ui.layout.j0) obj2);
                        }
                    };
                    uqVar = uqVarH;
                    i13 = iF8;
                    c5Var = c5Var3;
                    h0VarA0.h0(obj);
                } else {
                    c5Var = c5Var3;
                    obj = objR06;
                    uqVar = uqVarH;
                    i13 = iF8;
                }
                androidx.compose.ui.g0 g0VarA = androidx.compose.ui.layout.x1.a(g0Var2, (Function1) obj);
                int i15 = i12 & 14;
                int i16 = i12;
                boolean z11 = (i15 == 4) | ((i12 & org.objectweb.asm.w.Y1) == 32);
                Object objR07 = h0VarA0.r0();
                if (z11 || objR07 == aVar.a()) {
                    objR07 = new Function0() { // from class: androidx.compose.material.xa
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return cb.n(function1, z10);
                        }
                    };
                    h0VarA0.h0(objR07);
                }
                xk.f19830b.getClass();
                androidx.compose.ui.g0 g0VarA2 = androidx.compose.ui.focus.o0.a(x(g0VarA, (Function0) objR07, yk.a(xk.f19835g, h0VarA0, 6)), k0Var);
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarA2);
                androidx.compose.ui.g0 g0Var3 = g0Var2;
                g.a aVar3 = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B);
                } else {
                    h0VarA0.v();
                }
                Function2 function2A = n.a(aVar3, h0VarA0, f1VarK, h0VarA0, z0VarU);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                    o.a(iJ, h0VarA0, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar3.g());
                function3.r(aVar2, h0VarA0, Integer.valueOf((i16 >> 6) & org.objectweb.asm.w.Y1));
                h0VarA0.y();
                boolean z12 = i15 == 4;
                Object objR08 = h0VarA0.r0();
                if (z12 || objR08 == aVar.a()) {
                    objR08 = new Function0() { // from class: androidx.compose.material.ya
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return cb.o(z10, k0Var);
                        }
                    };
                    h0VarA0.h0(objR08);
                }
                androidx.compose.runtime.y1.m((Function0) objR08, h0VarA0, 0);
                boolean zT02 = h0VarA0.t0(uqVar) | h0VarA0.t0(h2Var) | h0VarA0.T(i13);
                Object objR09 = h0VarA0.r0();
                if (zT02 || objR09 == aVar.a()) {
                    objR09 = new Function0() { // from class: androidx.compose.material.za
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return cb.p(uqVar, h2Var, i13, c5Var);
                        }
                    };
                    h0VarA0.h0(objR09);
                }
                sa.c((Function0) objR09, h0VarA0, 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                g0Var2 = g0Var3;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                final androidx.compose.ui.g0 g0Var4 = g0Var2;
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.ab
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return cb.r(z10, function1, g0Var4, function3, i10, i11, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= androidx.media3.exoplayer.i5.R0;
        g0Var2 = g0Var;
        if ((i10 & 3072) == 0) {
        }
        if (h0VarA0.r((i12 & 1171) == 1170, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    private static final int k(androidx.compose.runtime.c5 c5Var) {
        return c5Var.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(androidx.compose.ui.node.h2 h2Var, uq uqVar, int i10, androidx.compose.runtime.c5 c5Var, final androidx.compose.runtime.c5 c5Var2, androidx.compose.ui.layout.j0 j0Var) {
        c5Var.o((int) (j0Var.b() >> 32));
        h2Var.b(j0Var);
        A(uqVar.a(), (androidx.compose.ui.layout.j0) h2Var.a(), i10, new Function1() { // from class: androidx.compose.material.va
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                c5Var2.o(((Integer) obj).intValue());
                return Unit.f107790a;
            }
        });
        return Unit.f107790a;
    }

    private static final Unit m(androidx.compose.runtime.c5 c5Var, int i10) {
        c5Var.o(i10);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Function1 function1, boolean z10) {
        function1.invoke(Boolean.valueOf(!z10));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(boolean z10, androidx.compose.ui.focus.k0 k0Var) {
        if (z10) {
            androidx.compose.ui.focus.k0.j(k0Var, 0, 1, null);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(uq uqVar, androidx.compose.ui.node.h2 h2Var, int i10, final androidx.compose.runtime.c5 c5Var) {
        A(uqVar.a(), (androidx.compose.ui.layout.j0) h2Var.a(), i10, new Function1() { // from class: androidx.compose.material.ua
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                c5Var.o(((Integer) obj).intValue());
                return Unit.f107790a;
            }
        });
        return Unit.f107790a;
    }

    private static final Unit q(androidx.compose.runtime.c5 c5Var, int i10) {
        c5Var.o(i10);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(boolean z10, Function1 function1, androidx.compose.ui.g0 g0Var, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        j(z10, function1, g0Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final void s(androidx.compose.runtime.c5 c5Var, int i10) {
        c5Var.o(i10);
    }

    private static final int t(androidx.compose.runtime.c5 c5Var) {
        return c5Var.h();
    }

    private static final void u(androidx.compose.runtime.c5 c5Var, int i10) {
        c5Var.o(i10);
    }

    public static final int v(androidx.compose.runtime.c5 c5Var) {
        return c5Var.h();
    }

    public static final int w(androidx.compose.runtime.c5 c5Var) {
        return c5Var.h();
    }

    private static final androidx.compose.ui.g0 x(androidx.compose.ui.g0 g0Var, final Function0<Unit> function0, final String str) {
        return androidx.compose.ui.semantics.y.f(androidx.compose.ui.input.pointer.a1.e(g0Var, function0, new b(function0)), false, new Function1() { // from class: androidx.compose.material.bb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return cb.y(str, function0, (androidx.compose.ui.semantics.k0) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(String str, final Function0 function0, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        androidx.compose.ui.semantics.h0.W0(k0Var, null, new Function0() { // from class: androidx.compose.material.ta
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                function0.invoke();
                return Boolean.TRUE;
            }
        }, 1, null);
        return Unit.f107790a;
    }

    private static final boolean z(Function0 function0) {
        function0.invoke();
        return true;
    }
}