package androidx.compose.material3;

import androidx.compose.material3.qs;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SheetDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a&\u0010\u0005\u001a\u00020\u0002*\u00020\u00002\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0002\b\u0003H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001aB\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00020\u000bH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001aW\u0010\u001d\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00140\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00142\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001d\u0010\u001e\"\u0014\u0010!\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 \"\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\f0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Landroidx/compose/foundation/layout/s0;", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "g", "(Landroidx/compose/foundation/layout/s0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/material3/sx;", "sheetState", "Landroidx/compose/foundation/gestures/u3;", "orientation", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "velocity", "onFling", "Landroidx/compose/ui/input/nestedscroll/a;", "f", "(Landroidx/compose/material3/sx;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/input/nestedscroll/a;", "", "skipPartiallyExpanded", "Landroidx/compose/material3/ux;", "confirmValueChange", "initialValue", "skipHiddenState", "Landroidx/compose/ui/unit/i;", "positionalThreshold", "velocityThreshold", "k", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/material3/ux;ZFFLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/sx;", "a", "F", "DragHandleVerticalPadding", "Landroidx/compose/animation/core/n;", "b", "Landroidx/compose/animation/core/n;", "BottomSheetAnimationSpec", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSheetDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SheetDefaults.kt\nandroidx/compose/material3/SheetDefaultsKt\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,548:1\n189#2:549\n70#3:550\n67#3,9:551\n77#3:590\n79#4,6:560\n86#4,3:575\n89#4,2:584\n93#4:589\n347#5,9:566\n356#5,3:586\n4206#6,6:578\n1282#7,6:591\n1282#7,6:598\n1282#7,6:604\n1282#7,6:610\n75#8:597\n1#9:616\n113#10:617\n*S KotlinDebug\n*F\n+ 1 SheetDefaults.kt\nandroidx/compose/material3/SheetDefaultsKt\n*L\n434#1:549\n436#1:550\n436#1:551,9\n436#1:590\n436#1:560,6\n436#1:575,3\n436#1:584,2\n436#1:589\n436#1:566,9\n436#1:586,3\n436#1:578,6\n510#1:591,6\n517#1:598,6\n518#1:604,6\n531#1:610,6\n516#1:597\n543#1:617\n*E\n"})
public final class jx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f23991a = 22;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.n<Float> f23992b = androidx.compose.animation.core.o.t(300, 0, androidx.compose.animation.core.v0.d(), 2, null);

    /* JADX INFO: compiled from: SheetDefaults.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0002*\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0002*\u00020\u0003H\u0003¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"androidx/compose/material3/jx$a", "Landroidx/compose/ui/input/nestedscroll/a;", "", "Lo0/g;", "b", "(F)J", "Landroidx/compose/ui/unit/d0;", "c", "(J)F", "a", "available", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "ja", "(JI)J", "consumed", "L2", "(JJI)J", "k5", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M0", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSheetDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SheetDefaults.kt\nandroidx/compose/material3/SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,548:1\n30#2:549\n53#3,3:550\n60#3:554\n70#3:557\n65#4:553\n69#4:556\n22#5:555\n*S KotlinDebug\n*F\n+ 1 SheetDefaults.kt\nandroidx/compose/material3/SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1\n*L\n494#1:549\n494#1:550,3\n503#1:554\n503#1:557\n503#1:553\n503#1:556\n503#1:555\n*E\n"})
    public static final class a implements androidx.compose.ui.input.nestedscroll.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ sx f23993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Float, Unit> f23994b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.gestures.u3 f23995c;

        /* JADX WARN: Multi-variable type inference failed */
        a(sx sxVar, Function1<? super Float, Unit> function1, androidx.compose.foundation.gestures.u3 u3Var) {
            this.f23993a = sxVar;
            this.f23994b = function1;
            this.f23995c = u3Var;
        }

        @JvmName(name = "offsetToFloat")
        private final float a(long j10) {
            return Float.intBitsToFloat((int) (this.f23995c == androidx.compose.foundation.gestures.u3.Horizontal ? j10 >> 32 : j10 & 4294967295L));
        }

        private final long b(float f10) {
            androidx.compose.foundation.gestures.u3 u3Var = this.f23995c;
            float f11 = u3Var == androidx.compose.foundation.gestures.u3.Horizontal ? f10 : 0.0f;
            if (u3Var != androidx.compose.foundation.gestures.u3.Vertical) {
                f10 = 0.0f;
            }
            return (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L);
        }

        @JvmName(name = "velocityToFloat")
        private final float c(long j10) {
            return this.f23995c == androidx.compose.foundation.gestures.u3.Horizontal ? androidx.compose.ui.unit.d0.l(j10) : androidx.compose.ui.unit.d0.n(j10);
        }

        @Override // androidx.compose.ui.input.nestedscroll.a
        public long L2(long j10, long j11, int i10) {
            androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
            if (i10 == androidx.compose.ui.input.nestedscroll.g.f33760c) {
                return b(this.f23993a.q().t(a(j11)));
            }
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }

        @Override // androidx.compose.ui.input.nestedscroll.a
        public Object M0(long j10, long j11, Continuation<? super androidx.compose.ui.unit.d0> continuation) {
            this.f23994b.invoke(new Float(c(j11)));
            return androidx.compose.ui.unit.d0.b(j11);
        }

        @Override // androidx.compose.ui.input.nestedscroll.a
        public long ja(long j10, int i10) {
            float fA = a(j10);
            if (fA < 0.0f) {
                androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
                if (i10 == androidx.compose.ui.input.nestedscroll.g.f33760c) {
                    return b(this.f23993a.q().t(fA));
                }
            }
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }

        @Override // androidx.compose.ui.input.nestedscroll.a
        public Object k5(long j10, Continuation<? super androidx.compose.ui.unit.d0> continuation) {
            float fC = c(j10);
            float F = this.f23993a.F();
            float fE = this.f23993a.q().u().e();
            if (fC >= 0.0f || F <= fE) {
                androidx.compose.ui.unit.d0.f37227b.getClass();
                j10 = androidx.compose.ui.unit.d0.f37228c;
            } else {
                this.f23994b.invoke(new Float(fC));
            }
            return androidx.compose.ui.unit.d0.b(j10);
        }
    }

    /* JADX INFO: compiled from: SheetDefaults.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<l90, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23996a;

        /* JADX INFO: compiled from: SheetDefaults.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f23997a;

            a(String str) {
                this.f23997a = str;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-999924215, i10, -1, "androidx.compose.material3.DragHandleWithTooltip.<anonymous>.<anonymous>.<anonymous> (SheetDefaults.kt:439)");
                }
                q50.t(this.f23997a, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 262142);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                d(h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        b(String str) {
            this.f23996a = str;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(l90 l90Var, androidx.compose.runtime.h0 h0Var, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = i10 | ((i10 & 8) == 0 ? h0Var.M(l90Var) : h0Var.t0(l90Var) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if (!h0Var.r((i11 & 19) != 18, i11 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2059851063, i11, -1, "androidx.compose.material3.DragHandleWithTooltip.<anonymous>.<anonymous> (SheetDefaults.kt:439)");
            }
            i90.m(l90Var, null, null, 0.0f, null, 0L, 0L, 0.0f, 0.0f, androidx.compose.runtime.internal.a0.e(-999924215, true, new a(this.f23996a), h0Var, 54), h0Var, (i11 & 14) | 805306368, 255);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(l90 l90Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(l90Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    public static float a(androidx.compose.ui.unit.e eVar, float f10) {
        return eVar.va(f10);
    }

    public static /* synthetic */ boolean b(ux uxVar) {
        return true;
    }

    public static sx c(boolean z10, Function0 function0, Function0 function02, ux uxVar, Function1 function1, boolean z11) {
        return new sx(z10, function0, function02, uxVar, function1, z11);
    }

    public static float e(androidx.compose.ui.unit.e eVar, float f10) {
        return eVar.va(f10);
    }

    @qd.l
    public static final androidx.compose.ui.input.nestedscroll.a f(@qd.l sx sxVar, @qd.l androidx.compose.foundation.gestures.u3 u3Var, @qd.l Function1<? super Float, Unit> function1) {
        return new a(sxVar, function1, u3Var);
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void g(@qd.l final androidx.compose.foundation.layout.s0 s0Var, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1033612924);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(s0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        int i12 = i11;
        if (h0VarA0.r((i12 & 19) != 18, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1033612924, i12, -1, "androidx.compose.material3.DragHandleWithTooltip (SheetDefaults.kt:432)");
            }
            String strB = androidx.compose.material3.internal.m3.b(qs.b.f26519c, h0VarA0, 0);
            g0.a aVar = androidx.compose.ui.g0.O;
            e.a aVar2 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.g0 g0VarP = s0Var.p(aVar, aVar2.m());
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarP);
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
            Function2 function2A = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarK, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar3.g());
            v80 v80Var = v80.f28161a;
            t80.f27559b.getClass();
            i90.x(v80Var.o(t80.f27560c, 0.0f, h0VarA0, 390, 2), androidx.compose.runtime.internal.a0.e(2059851063, true, new b(strB), h0VarA0, 54), i90.S(false, false, null, h0VarA0, 0, 7), null, null, false, false, false, function2, h0VarA0, ((i12 << 21) & 234881024) | 48, 248);
            h0VarA0 = h0VarA0;
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ix
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return jx.h(s0Var, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(androidx.compose.foundation.layout.s0 s0Var, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        g(s0Var, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @qd.l
    @androidx.compose.runtime.q
    @af
    public static final sx k(boolean z10, @qd.m Function1<? super ux, Boolean> function1, @qd.m ux uxVar, boolean z11, float f10, float f11, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        final Function1<? super ux, Boolean> function12;
        final boolean z12 = (i11 & 1) != 0 ? false : z10;
        if ((i11 & 2) != 0) {
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new ex();
                h0Var.h0(objR0);
            }
            function12 = (Function1) objR0;
        } else {
            function12 = function1;
        }
        final ux uxVar2 = (i11 & 4) != 0 ? ux.Hidden : uxVar;
        final boolean z13 = (i11 & 8) != 0 ? false : z11;
        final float fJ = (i11 & 16) != 0 ? y2.f29020a.j() : f10;
        final float fN = (i11 & 32) != 0 ? y2.f29020a.n() : f11;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-20307384, i10, -1, "androidx.compose.material3.rememberSheetState (SheetDefaults.kt:514)");
        }
        final androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
        boolean z14 = true;
        boolean zM = h0Var.M(eVar) | ((((57344 & i10) ^ 24576) > 16384 && h0Var.R(fJ)) || (i10 & 24576) == 16384);
        Object objR02 = h0Var.r0();
        if (zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new Function0() { // from class: androidx.compose.material3.fx
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Float.valueOf(jx.a(eVar, fJ));
                }
            };
            h0Var.h0(objR02);
        }
        final Function0<Float> function0 = (Function0) objR02;
        boolean zM2 = h0Var.M(eVar) | ((((458752 & i10) ^ n.c.f61245m) > 131072 && h0Var.R(fN)) || (i10 & n.c.f61245m) == 131072);
        Object objR03 = h0Var.r0();
        if (zM2 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
            objR03 = new Function0() { // from class: androidx.compose.material3.gx
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Float.valueOf(jx.e(eVar, fN));
                }
            };
            h0Var.h0(objR03);
        }
        final Function0<Float> function02 = (Function0) objR03;
        Object[] objArr = {Boolean.valueOf(z12), function12, Boolean.valueOf(z13)};
        androidx.compose.runtime.saveable.d0<sx, ux> d0VarE = sx.f27273h.e(z12, function0, function02, function12, z13);
        boolean zM3 = ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(function12)) || (i10 & 48) == 32) | ((((i10 & 14) ^ 6) > 4 && h0Var.P(z12)) || (i10 & 6) == 4) | h0Var.M(function0) | h0Var.M(function02) | ((((i10 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0Var.T(uxVar2.ordinal())) || (i10 & androidx.media3.exoplayer.i5.R0) == 256);
        if ((((i10 & 7168) ^ 3072) <= 2048 || !h0Var.P(z13)) && (i10 & 3072) != 2048) {
            z14 = false;
        }
        boolean z15 = zM3 | z14;
        Object objR04 = h0Var.r0();
        if (z15 || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
            objR04 = new Function0() { // from class: androidx.compose.material3.hx
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return jx.c(z12, function0, function02, uxVar2, function12, z13);
                }
            };
            h0Var.h0(objR04);
        }
        sx sxVar = (sx) androidx.compose.runtime.saveable.j.l(objArr, d0VarE, (Function0) objR04, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return sxVar;
    }

    private static final sx l(boolean z10, Function0 function0, Function0 function02, ux uxVar, Function1 function1, boolean z11) {
        return new sx(z10, function0, function02, uxVar, function1, z11);
    }

    private static final boolean m(ux uxVar) {
        return true;
    }

    private static final float n(androidx.compose.ui.unit.e eVar, float f10) {
        return eVar.va(f10);
    }

    private static final float o(androidx.compose.ui.unit.e eVar, float f10) {
        return eVar.va(f10);
    }
}