package androidx.compose.material3;

import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SwipeToDismissBox.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a>\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002#\b\u0002\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001aT\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\u00022#\b\u0002\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0091\u0001\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\b2\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0002¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00110\u00022\u001c\u0010\u001b\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0002¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a{\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\b2\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0002¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\u001c\u0010\u001b\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0002¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\"\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Landroidx/compose/material3/n20;", "initialValue", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "totalDistance", "positionalThreshold", "Landroidx/compose/material3/m20;", "s", "(Landroidx/compose/material3/n20;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/m20;", "", "confirmValueChange", "t", "(Landroidx/compose/material3/n20;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/m20;", "state", "Landroidx/compose/foundation/layout/f9;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "backgroundContent", "Landroidx/compose/ui/g0;", "modifier", "enableDismissFromStartToEnd", "enableDismissFromEndToStart", "gesturesEnabled", "onDismiss", "content", "j", "(Landroidx/compose/material3/m20;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "k", "(Landroidx/compose/material3/m20;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/unit/i;", "a", "F", "DismissVelocityThreshold", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSwipeToDismissBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SwipeToDismissBox.kt\nandroidx/compose/material3/SwipeToDismissBoxKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,394:1\n1282#2,6:395\n1282#2,6:401\n1282#2,6:408\n1282#2,6:414\n1282#2,6:498\n1282#2,6:549\n1282#2,6:555\n75#3:407\n70#4:420\n67#4,9:421\n77#4:548\n79#5,6:430\n86#5,3:445\n89#5,2:454\n79#5,6:467\n86#5,3:482\n89#5,2:491\n93#5:496\n79#5,6:514\n86#5,3:529\n89#5,2:538\n93#5:543\n93#5:547\n347#6,9:436\n356#6:456\n347#6,9:473\n356#6,3:493\n347#6,9:520\n356#6,3:540\n357#6,2:545\n4206#7,6:448\n4206#7,6:485\n4206#7,6:532\n99#8:457\n96#8,9:458\n106#8:497\n99#8:504\n96#8,9:505\n106#8:544\n54#9:561\n85#10:562\n113#11:563\n*S KotlinDebug\n*F\n+ 1 SwipeToDismissBox.kt\nandroidx/compose/material3/SwipeToDismissBoxKt\n*L\n247#1:395,6\n271#1:401,6\n283#1:408,6\n312#1:414,6\n335#1:498,6\n351#1:549,6\n389#1:555,6\n275#1:407\n315#1:420\n315#1:421,9\n315#1:548\n315#1:430,6\n315#1:445,3\n315#1:454,2\n331#1:467,6\n331#1:482,3\n331#1:491,2\n331#1:496\n332#1:514,6\n332#1:529,3\n332#1:538,2\n332#1:543\n315#1:547\n315#1:436,9\n315#1:456\n331#1:473,9\n331#1:493,3\n332#1:520,9\n332#1:540,3\n315#1:545,2\n315#1:448,6\n331#1:485,6\n332#1:532,6\n331#1:457\n331#1:458,9\n331#1:497\n332#1:504\n332#1:505,9\n332#1:544\n339#1:561\n339#1:562\n393#1:563\n*E\n"})
public final class f20 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f21880a = 125;

    /* JADX INFO: compiled from: SwipeToDismissBox.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$3$1", f = "SwipeToDismissBox.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m20 f21882b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<n20, Unit> f21883c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(m20 m20Var, Function1<? super n20, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f21882b = m20Var;
            this.f21883c = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f21882b, this.f21883c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f21881a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            if (this.f21882b.m() != n20.Settled) {
                this.f21883c.invoke(this.f21882b.h());
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public static /* synthetic */ boolean a(n20 n20Var) {
        return true;
    }

    public static Unit d(n20 n20Var) {
        return Unit.f107790a;
    }

    public static m20 f(n20 n20Var, Function1 function1) {
        return new m20(n20Var, function1);
    }

    public static Unit g(n20 n20Var) {
        return Unit.f107790a;
    }

    public static m20 h(n20 n20Var, androidx.compose.ui.unit.e eVar, Function1 function1, Function1 function12) {
        return new m20(n20Var, eVar, function1, function12);
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fe  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(@qd.l final m20 m20Var, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, boolean z12, @qd.m Function1<? super n20, Unit> function1, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z13;
        int i14;
        int i15;
        boolean z14;
        int i16;
        final Function1<? super n20, Unit> function12;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z15;
        final boolean z16;
        final boolean z17;
        androidx.compose.runtime.o7 o7VarC0;
        boolean z18;
        androidx.compose.foundation.gestures.l5 l5Var;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-741495334);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(m20Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function3) ? 32 : 16;
        }
        int i17 = i11 & 4;
        if (i17 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z13 = z10;
                    i12 |= h0VarA0.P(z13) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 == 0) {
                    if ((i10 & 24576) == 0) {
                        i12 |= h0VarA0.P(z11) ? 16384 : 8192;
                    }
                    i15 = i11 & 32;
                    if (i15 == 0) {
                        i12 |= n.c.f61245m;
                        z14 = z12;
                    } else {
                        z14 = z12;
                        if ((i10 & n.c.f61245m) == 0) {
                            i12 |= h0VarA0.P(z14) ? 131072 : 65536;
                        }
                    }
                    i16 = i11 & 64;
                    if (i16 == 0) {
                        i12 |= 1572864;
                        function12 = function1;
                    } else {
                        function12 = function1;
                        if ((i10 & 1572864) == 0) {
                            i12 |= h0VarA0.t0(function12) ? 1048576 : 524288;
                        }
                    }
                    if ((i11 & 128) == 0) {
                        i12 |= 12582912;
                    } else if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.t0(function32) ? 8388608 : 4194304;
                    }
                    if (h0VarA0.r((4793491 & i12) == 4793490, i12 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        z15 = z13;
                        z16 = z14;
                        z17 = z11;
                    } else {
                        androidx.compose.ui.g0 g0Var4 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        final boolean z19 = i13 != 0 ? true : z13;
                        z17 = i14 != 0 ? true : z11;
                        boolean z20 = i15 != 0 ? true : z14;
                        if (i16 != 0) {
                            Object objR0 = h0VarA0.r0();
                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = new a20();
                                h0VarA0.h0(objR0);
                            }
                            function12 = (Function1) objR0;
                        }
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-741495334, i12, -1, "androidx.compose.material3.SwipeToDismissBox (SwipeToDismissBox.kt:313)");
                        }
                        androidx.compose.foundation.gestures.y<n20> yVarF = m20Var.f();
                        androidx.compose.foundation.gestures.u3 u3Var = androidx.compose.foundation.gestures.u3.Horizontal;
                        boolean z21 = z20 && m20Var.m() == n20.Settled;
                        if (m20Var.o()) {
                            h0VarA0.N(387581105);
                            z18 = true;
                            androidx.compose.foundation.gestures.l5 l5VarC = androidx.compose.foundation.gestures.c.f8354a.c(m20Var.f(), m20Var.j(), null, h0VarA0, androidx.compose.foundation.gestures.c.f8358e << 9, 4);
                            h0VarA0.J();
                            l5Var = l5VarC;
                        } else {
                            z18 = true;
                            h0VarA0.N(-869685853);
                            h0VarA0.J();
                            l5Var = null;
                        }
                        androidx.compose.ui.g0 g0VarB = androidx.compose.foundation.gestures.k.B(g0Var4, yVarF, u3Var, z21, null, null, l5Var, 24, null);
                        e.a aVar = androidx.compose.ui.e.f31990a;
                        androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar.C(), z18);
                        boolean z22 = z20;
                        int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                        androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                        androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarB);
                        g.a aVar2 = androidx.compose.ui.node.g.S;
                        Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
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
                        Function2 function2A = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK, h0VarA0, z0VarU);
                        if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                            androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                        }
                        androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar2.g());
                        androidx.compose.foundation.layout.i0 i0Var = androidx.compose.foundation.layout.i0.f10045a;
                        g0.a aVar3 = androidx.compose.ui.g0.O;
                        androidx.compose.ui.g0 g0VarF = i0Var.f(aVar3);
                        int i18 = (i12 << 6) & 7168;
                        androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.f10416a;
                        androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(tVar.w(), aVar.w(), h0VarA0, 0);
                        int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                        androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
                        androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarF);
                        Function0<androidx.compose.ui.node.g> function0B2 = aVar2.b();
                        if (h0VarA0.b0() == null) {
                            androidx.compose.runtime.a0.r();
                            throw null;
                        }
                        h0VarA0.A();
                        if (h0VarA0.Y()) {
                            h0VarA0.z0(function0B2);
                        } else {
                            h0VarA0.v();
                        }
                        Function2 function2A2 = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarE, h0VarA0, z0VarU2);
                        if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                            androidx.compose.material.o.a(iJ2, h0VarA0, iJ2, function2A2);
                        }
                        androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar2.g());
                        androidx.compose.foundation.layout.h9 h9Var = androidx.compose.foundation.layout.h9.f10034a;
                        function3.r(h9Var, h0VarA0, Integer.valueOf(((i18 >> 6) & org.objectweb.asm.w.Y1) | 6));
                        h0VarA0.y();
                        androidx.compose.foundation.gestures.y<n20> yVarF2 = m20Var.f();
                        boolean zT0 = ((57344 & i12) == 16384) | ((i12 & 7168) == 2048) | h0VarA0.t0(m20Var);
                        Object objR02 = h0VarA0.r0();
                        if (zT0 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                            objR02 = new Function2() { // from class: androidx.compose.material3.b20
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return f20.l(m20Var, z19, z17, (androidx.compose.ui.unit.v) obj, (androidx.compose.ui.unit.c) obj2);
                                }
                            };
                            h0VarA0.h0(objR02);
                        }
                        androidx.compose.ui.g0 g0VarA = androidx.compose.material3.internal.d2.a(aVar3, yVarF2, u3Var, (Function2) objR02);
                        int i19 = (i12 >> 12) & 7168;
                        androidx.compose.ui.layout.f1 f1VarE2 = androidx.compose.foundation.layout.c9.e(tVar.w(), aVar.w(), h0VarA0, 0);
                        int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                        androidx.compose.runtime.z0 z0VarU3 = h0VarA0.u();
                        androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarA);
                        Function0<androidx.compose.ui.node.g> function0B3 = aVar2.b();
                        if (h0VarA0.b0() == null) {
                            androidx.compose.runtime.a0.r();
                            throw null;
                        }
                        h0VarA0.A();
                        if (h0VarA0.Y()) {
                            h0VarA0.z0(function0B3);
                        } else {
                            h0VarA0.v();
                        }
                        Function2 function2A3 = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarE2, h0VarA0, z0VarU3);
                        if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ3))) {
                            androidx.compose.material.o.a(iJ3, h0VarA0, iJ3, function2A3);
                        }
                        androidx.compose.runtime.q9.o(h0VarA0, g0VarN3, aVar2.g());
                        function32.r(h9Var, h0VarA0, Integer.valueOf(((i19 >> 6) & org.objectweb.asm.w.Y1) | 6));
                        h0VarA0.y();
                        h0VarA0.y();
                        n20 n20VarM = m20Var.m();
                        boolean zT02 = h0VarA0.t0(m20Var) | ((3670016 & i12) == 1048576);
                        Object objR03 = h0VarA0.r0();
                        if (zT02 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                            objR03 = new a(m20Var, function12, null);
                            h0VarA0.h0(objR03);
                        }
                        androidx.compose.runtime.y1.h(n20VarM, function12, (Function2) objR03, h0VarA0, (i12 >> 15) & org.objectweb.asm.w.Y1);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        z16 = z22;
                        z15 = z19;
                        g0Var3 = g0Var4;
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.c20
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return f20.n(m20Var, function3, g0Var3, z15, z17, z16, function12, function32, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 24576;
                i15 = i11 & 32;
                if (i15 == 0) {
                }
                i16 = i11 & 64;
                if (i16 == 0) {
                }
                if ((i11 & 128) == 0) {
                }
                if (h0VarA0.r((4793491 & i12) == 4793490, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            z13 = z10;
            i14 = i11 & 16;
            if (i14 == 0) {
            }
            i15 = i11 & 32;
            if (i15 == 0) {
            }
            i16 = i11 & 64;
            if (i16 == 0) {
            }
            if ((i11 & 128) == 0) {
            }
            if (h0VarA0.r((4793491 & i12) == 4793490, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z13 = z10;
        i14 = i11 & 16;
        if (i14 == 0) {
        }
        i15 = i11 & 32;
        if (i15 == 0) {
        }
        i16 = i11 & 64;
        if (i16 == 0) {
        }
        if ((i11 & 128) == 0) {
        }
        if (h0VarA0.r((4793491 & i12) == 4793490, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e4  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use updated signature with onDismissed parameter.")
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void k(final m20 m20Var, final Function3 function3, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, boolean z12, final Function3 function32, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        m20 m20Var2;
        int i12;
        Function3 function33;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z13;
        int i14;
        int i15;
        androidx.compose.runtime.h0 h0Var2;
        final boolean z14;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z15;
        final boolean z16;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1807005299);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            m20Var2 = m20Var;
        } else {
            m20Var2 = m20Var;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(m20Var2) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            function33 = function3;
        } else {
            function33 = function3;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function33) ? 32 : 16;
            }
        }
        int i16 = i11 & 4;
        if (i16 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z13 = z10;
                    i12 |= h0VarA0.P(z13) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        i12 |= h0VarA0.P(z11) ? 16384 : 8192;
                    }
                    i15 = i11 & 32;
                    if (i15 == 0) {
                        i12 |= n.c.f61245m;
                    } else {
                        if ((196608 & i10) == 0) {
                            i12 |= h0VarA0.P(z12) ? 131072 : 65536;
                        }
                        if ((i11 & 64) == 0) {
                            if ((i10 & 1572864) == 0) {
                                i12 |= h0VarA0.t0(function32) ? 1048576 : 524288;
                            }
                            if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                z14 = z11;
                                g0Var3 = g0Var2;
                                z15 = z13;
                                z16 = z12;
                            } else {
                                androidx.compose.ui.g0 g0Var4 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                boolean z17 = i13 != 0 ? true : z13;
                                boolean z18 = i14 != 0 ? true : z11;
                                boolean z19 = i15 != 0 ? true : z12;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-1807005299, i12, -1, "androidx.compose.material3.SwipeToDismissBox (SwipeToDismissBox.kt:381)");
                                }
                                Object objR0 = h0VarA0.r0();
                                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = new y10();
                                    h0VarA0.h0(objR0);
                                }
                                h0Var2 = h0VarA0;
                                j(m20Var2, function33, g0Var4, z17, z18, z19, (Function1) objR0, function32, h0Var2, (i12 & 14) | 1572864 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | ((i12 << 3) & 29360128), 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var3 = g0Var4;
                                z15 = z17;
                                z14 = z18;
                                z16 = z19;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.z10
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return f20.p(m20Var, function3, g0Var3, z15, z14, z16, function32, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 1572864;
                        if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    if ((i11 & 64) == 0) {
                    }
                    if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                i15 = i11 & 32;
                if (i15 == 0) {
                }
                if ((i11 & 64) == 0) {
                }
                if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z13 = z10;
            i14 = i11 & 16;
            if (i14 != 0) {
            }
            i15 = i11 & 32;
            if (i15 == 0) {
            }
            if ((i11 & 64) == 0) {
            }
            if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z13 = z10;
        i14 = i11 & 16;
        if (i14 != 0) {
        }
        i15 = i11 & 32;
        if (i15 == 0) {
        }
        if ((i11 & 64) == 0) {
        }
        if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair l(m20 m20Var, final boolean z10, final boolean z11, final androidx.compose.ui.unit.v vVar, androidx.compose.ui.unit.c cVar) {
        return new Pair(androidx.compose.foundation.gestures.k.o(new Function1() { // from class: androidx.compose.material3.d20
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return f20.m(vVar, z10, z11, (androidx.compose.foundation.gestures.q2) obj);
            }
        }), m20Var.n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(androidx.compose.ui.unit.v vVar, boolean z10, boolean z11, androidx.compose.foundation.gestures.q2 q2Var) {
        float fQ = (int) (vVar.q() >> 32);
        q2Var.a(n20.Settled, 0.0f);
        if (z10) {
            q2Var.a(n20.StartToEnd, fQ);
        }
        if (z11) {
            q2Var.a(n20.EndToStart, -fQ);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(m20 m20Var, Function3 function3, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, boolean z12, Function1 function1, Function3 function32, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        j(m20Var, function3, g0Var, z10, z11, z12, function1, function32, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final Unit o(n20 n20Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(m20 m20Var, Function3 function3, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, boolean z12, Function3 function32, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        k(m20Var, function3, g0Var, z10, z11, z12, function32, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final Unit q(n20 n20Var) {
        return Unit.f107790a;
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final m20 s(@qd.m final n20 n20Var, @qd.m final Function1<? super Float, Float> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            n20Var = n20.Settled;
        }
        if ((i11 & 2) != 0) {
            function1 = v10.f28071a.c(h0Var, 6);
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-470572556, i10, -1, "androidx.compose.material3.rememberSwipeToDismissBoxState (SwipeToDismissBox.kt:243)");
        }
        Object[] objArr = new Object[0];
        androidx.compose.runtime.saveable.d0<m20, n20> d0VarE = m20.f24829c.e(function1);
        boolean z10 = true;
        boolean z11 = ((6 ^ (i10 & 14)) > 4 && h0Var.T(n20Var.ordinal())) || (i10 & 6) == 4;
        if ((((i10 & org.objectweb.asm.w.Y1) ^ 48) <= 32 || !h0Var.M(function1)) && (i10 & 48) != 32) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new Function0() { // from class: androidx.compose.material3.e20
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return f20.f(n20Var, function1);
                }
            };
            h0Var.h0(objR0);
        }
        m20 m20Var = (m20) androidx.compose.runtime.saveable.j.l(objArr, d0VarE, (Function0) objR0, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return m20Var;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "confirmValueChange is deprecated without replacement. Rather than relying on a callback to veto state changes, the anchor set should not include disallowed anchors. See androidx.compose.foundation.samples.AnchoredDraggableDynamicAnchorsSample for an example of using dynamic anchors over confirmValueChange.", replaceWith = @ReplaceWith(expression = "rememberSwipeToDismissBoxState(initialValue, positionalThreshold)", imports = {}))
    @qd.l
    @androidx.compose.runtime.q
    public static final m20 t(@qd.m final n20 n20Var, @qd.m final Function1<? super n20, Boolean> function1, @qd.m final Function1<? super Float, Float> function12, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            n20Var = n20.Settled;
        }
        if ((i11 & 2) != 0) {
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new w10();
                h0Var.h0(objR0);
            }
            function1 = (Function1) objR0;
        }
        if ((i11 & 4) != 0) {
            function12 = v10.f28071a.c(h0Var, 6);
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-246335487, i10, -1, "androidx.compose.material3.rememberSwipeToDismissBoxState (SwipeToDismissBox.kt:273)");
        }
        final androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
        Object[] objArr = new Object[0];
        androidx.compose.runtime.saveable.d0<m20, n20> d0VarF = m20.f24829c.f(function1, function12, eVar);
        boolean z10 = true;
        boolean zM = (((6 ^ (i10 & 14)) > 4 && h0Var.T(n20Var.ordinal())) || (i10 & 6) == 4) | h0Var.M(eVar) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(function1)) || (i10 & 48) == 32);
        if ((((i10 & 896) ^ androidx.media3.exoplayer.i5.R0) <= 256 || !h0Var.M(function12)) && (i10 & androidx.media3.exoplayer.i5.R0) != 256) {
            z10 = false;
        }
        boolean z11 = zM | z10;
        Object objR02 = h0Var.r0();
        if (z11 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new Function0() { // from class: androidx.compose.material3.x10
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return f20.h(n20Var, eVar, function1, function12);
                }
            };
            h0Var.h0(objR02);
        }
        m20 m20Var = (m20) androidx.compose.runtime.saveable.j.l(objArr, d0VarF, (Function0) objR02, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return m20Var;
    }

    private static final m20 u(n20 n20Var, Function1 function1) {
        return new m20(n20Var, function1);
    }

    private static final boolean v(n20 n20Var) {
        return true;
    }

    private static final m20 w(n20 n20Var, androidx.compose.ui.unit.e eVar, Function1 function1, Function1 function12) {
        return new m20(n20Var, eVar, function1, function12);
    }
}