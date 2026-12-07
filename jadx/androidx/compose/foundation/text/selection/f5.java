package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.a6;
import androidx.compose.foundation.text.b6;
import androidx.compose.foundation.text.o6;
import androidx.compose.foundation.text.p6;
import androidx.compose.foundation.text.r6;
import androidx.compose.foundation.text.r8;
import androidx.compose.foundation.text.s2;
import androidx.compose.foundation.text.selection.s4.g;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.ui.g0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TextFieldSelectionManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a:\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00060\u0015¢\u0006\u0002\b\u0017*\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"", "isStartHandle", "Landroidx/compose/ui/text/style/k;", "direction", "Landroidx/compose/foundation/text/selection/s4;", "manager", "", "h", "(ZLandroidx/compose/ui/text/style/k;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/runtime/h0;I)V", "s", "(Landroidx/compose/foundation/text/selection/s4;Z)Z", "Landroidx/compose/ui/unit/v;", "magnifierSize", "Lo0/g;", "j", "(Landroidx/compose/foundation/text/selection/s4;J)J", "Landroidx/compose/foundation/contextmenu/u;", "contextMenuState", "Landroidx/compose/runtime/d9;", "Landroidx/compose/foundation/text/b6;", "itemsAvailability", "Lkotlin/Function1;", "Landroidx/compose/foundation/contextmenu/s;", "Lkotlin/ExtensionFunctionType;", "k", "(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/foundation/contextmenu/u;Landroidx/compose/runtime/d9;)Lkotlin/jvm/functions/Function1;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManagerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 CommonContextMenuArea.kt\nandroidx/compose/foundation/text/CommonContextMenuAreaKt\n*L\n1#1,1496:1\n1047#2,6:1497\n1047#2,6:1503\n1047#2,6:1509\n65#3:1515\n60#4:1516\n85#4:1519\n53#4,3:1521\n23#5:1517\n54#6:1518\n30#7:1520\n190#8,7:1524\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManagerKt\n*L\n1367#1:1497,6\n1370#1:1503,6\n1376#1:1509,6\n1428#1:1515\n1428#1:1516\n1448#1:1519\n1458#1:1521,3\n1428#1:1517\n1448#1:1518\n1458#1:1520\n1471#1:1524,7\n*E\n"})
public final class f5 {

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s4 f15414a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f15415b;

        a(s4 s4Var, boolean z10) {
            this.f15414a = s4Var;
            this.f15415b = z10;
        }

        @Override // androidx.compose.foundation.text.selection.a0
        public final long a() {
            return this.f15414a.b0(this.f15415b);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r6 f15416a;

        b(r6 r6Var) {
            this.f15416a = r6Var;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            Object objG = a6.g(n0Var, this.f15416a, continuation);
            return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15417a;

        static {
            int[] iArr = new int[androidx.compose.foundation.text.m4.values().length];
            try {
                iArr[androidx.compose.foundation.text.m4.Cursor.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.foundation.text.m4.SelectionStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.compose.foundation.text.m4.SelectionEnd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f15417a = iArr;
        }
    }

    public static Unit b(s4 s4Var) {
        s4Var.v();
        return Unit.f107790a;
    }

    public static Unit d(s4 s4Var) {
        s4Var.I0();
        return Unit.f107790a;
    }

    public static Unit e(s4 s4Var) {
        s4Var.G0();
        return Unit.f107790a;
    }

    public static Unit f(s4 s4Var) {
        s4Var.I();
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 58570, key = -1344558920, startOffset = 57922)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void h(final boolean z10, @qd.l final androidx.compose.ui.text.style.k kVar, @qd.l final s4 s4Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1344558920);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.T(kVar.ordinal()) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(s4Var) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1344558920, i11, -1, "androidx.compose.foundation.text.selection.TextFieldSelectionHandle (TextFieldSelectionManager.kt:1365)");
            }
            int i12 = i11 & 14;
            boolean zM = (i12 == 4) | h0VarA0.M(s4Var);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                s4Var.getClass();
                objR0 = s4Var.new g(z10);
                h0VarA0.h0(objR0);
            }
            r6 r6Var = (r6) objR0;
            boolean zT0 = h0VarA0.t0(s4Var) | (i12 == 4);
            Object objR02 = h0VarA0.r0();
            if (zT0 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new a(s4Var, z10);
                h0VarA0.h0(objR02);
            }
            a0 a0Var = (a0) objR02;
            boolean zM2 = androidx.compose.ui.text.t4.m(s4Var.v0().l());
            float fA0 = s4Var.a0(z10);
            g0.a aVar = androidx.compose.ui.g0.O;
            boolean zT02 = h0VarA0.t0(r6Var);
            Object objR03 = h0VarA0.r0();
            if (zT02 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                objR03 = new b(r6Var);
                h0VarA0.h0(objR03);
            }
            l.n(a0Var, z10, kVar, zM2, 0L, fA0, androidx.compose.ui.input.pointer.a1.e(aVar, r6Var, (PointerInputEventHandler) objR03), h0VarA0, (i11 << 3) & 1008, 16);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.selection.z4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return f5.i(z10, kVar, s4Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(boolean z10, androidx.compose.ui.text.style.k kVar, s4 s4Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        h(z10, kVar, s4Var, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    public static final long j(@qd.l s4 s4Var, long j10) {
        int iN;
        r8 r8VarN;
        p6 p6VarA;
        androidx.compose.ui.text.f fVarN;
        o0.g gVarU = s4Var.U();
        if (gVarU == null) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        long jB = gVarU.B();
        androidx.compose.ui.text.f fVarT0 = s4Var.t0();
        if (fVarT0 == null || fVarT0.length() == 0) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        androidx.compose.foundation.text.m4 m4VarW = s4Var.W();
        int i10 = m4VarW == null ? -1 : c.f15417a[m4VarW.ordinal()];
        if (i10 == -1) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        if (i10 == 1 || i10 == 2) {
            iN = androidx.compose.ui.text.t4.n(s4Var.v0().l());
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            iN = androidx.compose.ui.text.t4.i(s4Var.v0().l());
        }
        androidx.compose.foundation.text.s5 s5VarL0 = s4Var.l0();
        if (s5VarL0 == null || (r8VarN = s5VarL0.n()) == null) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        androidx.compose.foundation.text.s5 s5VarL02 = s4Var.l0();
        if (s5VarL02 == null || (p6VarA = s5VarL02.A()) == null || (fVarN = p6VarA.n()) == null) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        int I = RangesKt.I(s4Var.h0().b(iN), 0, fVarN.length());
        float fIntBitsToFloat = Float.intBitsToFloat((int) (r8VarN.m(jB) >> 32));
        androidx.compose.ui.text.m4 m4VarI = r8VarN.i();
        int iR = m4VarI.r(I);
        float fT = m4VarI.t(iR);
        float fU = m4VarI.u(iR);
        float fH = RangesKt.H(fIntBitsToFloat, Math.min(fT, fU), Math.max(fT, fU));
        if (androidx.compose.foundation.h.a(androidx.compose.ui.unit.v.f37266b, j10) || Math.abs(fIntBitsToFloat - fH) <= ((int) (j10 >> 32)) / 2) {
            float fW = m4VarI.w(iR);
            return (((long) Float.floatToRawIntBits(fH)) << 32) | (((long) Float.floatToRawIntBits(((m4VarI.n(iR) - fW) / 2) + fW)) & 4294967295L);
        }
        o0.g.f114490b.getClass();
        return o0.g.f114493e;
    }

    @qd.l
    public static final Function1<androidx.compose.foundation.contextmenu.s, Unit> k(@qd.l s4 s4Var, @qd.l androidx.compose.foundation.contextmenu.u uVar, @qd.l d9<b6> d9Var) {
        return new y4(d9Var, s4Var, uVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(d9 d9Var, final s4 s4Var, androidx.compose.foundation.contextmenu.u uVar, androidx.compose.foundation.contextmenu.s sVar) {
        int iO = ((b6) d9Var.getValue()).o();
        r(sVar, uVar, o6.Cut, b6.i(iO), new Function0() { // from class: androidx.compose.foundation.text.selection.a5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                s4Var.I();
                return Unit.f107790a;
            }
        });
        r(sVar, uVar, o6.Copy, b6.h(iO), new Function0() { // from class: androidx.compose.foundation.text.selection.b5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return f5.n(s4Var);
            }
        });
        r(sVar, uVar, o6.Paste, b6.j(iO), new Function0() { // from class: androidx.compose.foundation.text.selection.c5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                s4Var.G0();
                return Unit.f107790a;
            }
        });
        r(sVar, uVar, o6.SelectAll, b6.k(iO), new Function0() { // from class: androidx.compose.foundation.text.selection.d5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                s4Var.I0();
                return Unit.f107790a;
            }
        });
        r(sVar, uVar, o6.Autofill, b6.g(iO), new Function0() { // from class: androidx.compose.foundation.text.selection.e5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                s4Var.v();
                return Unit.f107790a;
            }
        });
        return Unit.f107790a;
    }

    private static final Unit m(s4 s4Var) {
        s4Var.I();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(s4 s4Var) {
        s4Var.C(false);
        return Unit.f107790a;
    }

    private static final Unit o(s4 s4Var) {
        s4Var.G0();
        return Unit.f107790a;
    }

    private static final Unit p(s4 s4Var) {
        s4Var.I0();
        return Unit.f107790a;
    }

    private static final Unit q(s4 s4Var) {
        s4Var.v();
        return Unit.f107790a;
    }

    private static final void r(androidx.compose.foundation.contextmenu.s sVar, androidx.compose.foundation.contextmenu.u uVar, o6 o6Var, boolean z10, Function0<Unit> function0) {
        if (z10) {
            androidx.compose.foundation.contextmenu.s.g(sVar, new s2.e(o6Var), null, false, null, new s2.f(function0, uVar), 14, null);
        }
    }

    public static final boolean s(@qd.l s4 s4Var, boolean z10) {
        androidx.compose.ui.layout.j0 j0VarM;
        androidx.compose.foundation.text.s5 s5VarL0 = s4Var.l0();
        if (s5VarL0 == null || (j0VarM = s5VarL0.m()) == null) {
            return false;
        }
        return i3.g(i3.q(j0VarM), s4Var.b0(z10));
    }
}