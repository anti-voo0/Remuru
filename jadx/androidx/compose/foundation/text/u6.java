package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldCursor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a;\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/text/s5;", "state", "Landroidx/compose/ui/text/input/y0;", "value", "Landroidx/compose/ui/text/input/m0;", "offsetMapping", "Landroidx/compose/ui/graphics/x1;", "cursorBrush", "", "enabled", "c", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m0;Landroidx/compose/ui/graphics/x1;Z)Landroidx/compose/ui/g0;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldCursor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldCursor.kt\nandroidx/compose/foundation/text/TextFieldCursorKt\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,103:1\n57#2:104\n60#3:105\n53#3,3:108\n53#3,3:112\n23#4:106\n30#5:107\n30#5:111\n75#6:115\n75#6:123\n1047#7,6:116\n1047#7,6:124\n1047#7,6:130\n640#8:122\n*S KotlinDebug\n*F\n+ 1 TextFieldCursor.kt\nandroidx/compose/foundation/text/TextFieldCursorKt\n*L\n77#1:104\n77#1:105\n89#1:108,3\n90#1:112,3\n77#1:106\n89#1:107\n90#1:111\n47#1:115\n55#1:123\n48#1:116,6\n59#1:124,6\n62#1:130,6\n50#1:122\n*E\n"})
public final class u6 {

    /* JADX INFO: compiled from: TextFieldCursor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.TextFieldCursorKt$cursor$1$1$1", f = "TextFieldCursor.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.internal.d1 f15889b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.foundation.text.input.internal.d1 d1Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f15889b = d1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f15889b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15888a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.text.input.internal.d1 d1Var = this.f15889b;
                this.f15888a = 1;
                if (d1Var.g(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @qd.l
    public static final androidx.compose.ui.g0 c(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final s5 s5Var, @qd.l final androidx.compose.ui.text.input.y0 y0Var, @qd.l final androidx.compose.ui.text.input.m0 m0Var, @qd.l final androidx.compose.ui.graphics.x1 x1Var, boolean z10) {
        return z10 ? androidx.compose.ui.n.k(g0Var, null, new Function3() { // from class: androidx.compose.foundation.text.t6
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return u6.d(x1Var, s5Var, y0Var, m0Var, (androidx.compose.ui.g0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null) : g0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 4589, key = -84507373, startOffset = 1677)
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.g0 d(final androidx.compose.ui.graphics.x1 x1Var, final s5 s5Var, final androidx.compose.ui.text.input.y0 y0Var, final androidx.compose.ui.text.input.m0 m0Var, androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.ui.g0 g0VarD;
        h0Var.N(-84507373);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-84507373, i10, -1, "androidx.compose.foundation.text.cursor.<anonymous> (TextFieldCursor.kt:46)");
        }
        boolean zBooleanValue = ((Boolean) h0Var.f0(androidx.compose.ui.platform.o1.l())).booleanValue();
        boolean zP = h0Var.P(zBooleanValue);
        Object objR0 = h0Var.r0();
        if (zP || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new androidx.compose.foundation.text.input.internal.d1(zBooleanValue);
            h0Var.h0(objR0);
        }
        final androidx.compose.foundation.text.input.internal.d1 d1Var = (androidx.compose.foundation.text.input.internal.d1) objR0;
        boolean z10 = ((x1Var instanceof androidx.compose.ui.graphics.l5) && ((androidx.compose.ui.graphics.l5) x1Var).d() == 16) ? false : true;
        if (((androidx.compose.ui.platform.s5) h0Var.f0(androidx.compose.ui.platform.o1.H())).d() && s5Var.h() && androidx.compose.ui.text.t4.h(y0Var.l()) && z10) {
            h0Var.N(-707487962);
            androidx.compose.ui.text.f fVarJ = y0Var.j();
            androidx.compose.ui.text.t4 t4VarB = androidx.compose.ui.text.t4.b(y0Var.l());
            boolean zT0 = h0Var.t0(d1Var);
            Object objR02 = h0Var.r0();
            if (zT0 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new a(d1Var, null);
                h0Var.h0(objR02);
            }
            androidx.compose.runtime.y1.h(fVarJ, t4VarB, (Function2) objR02, h0Var, 0);
            boolean zT02 = h0Var.t0(d1Var) | h0Var.t0(m0Var) | h0Var.M(y0Var) | h0Var.t0(s5Var) | h0Var.M(x1Var);
            Object objR03 = h0Var.r0();
            if (zT02 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                Object obj = new Function1() { // from class: androidx.compose.foundation.text.s6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return u6.e(d1Var, m0Var, y0Var, s5Var, x1Var, (androidx.compose.ui.graphics.drawscope.c) obj2);
                    }
                };
                h0Var.h0(obj);
                objR03 = obj;
            }
            g0VarD = androidx.compose.ui.draw.q.d(g0Var, (Function1) objR03);
            h0Var.J();
        } else {
            h0Var.N(-705473241);
            h0Var.J();
            g0VarD = androidx.compose.ui.g0.O;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return g0VarD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(androidx.compose.foundation.text.input.internal.d1 d1Var, androidx.compose.ui.text.input.m0 m0Var, androidx.compose.ui.text.input.y0 y0Var, s5 s5Var, androidx.compose.ui.graphics.x1 x1Var, androidx.compose.ui.graphics.drawscope.c cVar) {
        androidx.compose.ui.text.m4 m4VarI;
        cVar.d6();
        float fE = d1Var.e();
        if (fE != 0.0f) {
            int iB = m0Var.b(androidx.compose.ui.text.t4.n(y0Var.l()));
            r8 r8VarN = s5Var.n();
            o0.j jVar = (r8VarN == null || (m4VarI = r8VarN.i()) == null) ? new o0.j(0.0f, 0.0f, 0.0f, 0.0f) : m4VarI.e(iB);
            float fFloor = (float) Math.floor(cVar.va(v6.a()));
            float f10 = fFloor < 1.0f ? 1.0f : fFloor;
            float f11 = f10 / 2;
            float fT = jVar.t() + f11;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (cVar.e() >> 32)) - f11;
            if (fT > fIntBitsToFloat) {
                fT = fIntBitsToFloat;
            }
            if (fT >= f11) {
                f11 = fT;
            }
            float fFloor2 = ((int) f10) % 2 == 1 ? ((float) Math.floor(f11)) + 0.5f : (float) Math.rint(f11);
            androidx.compose.ui.graphics.drawscope.f.nb(cVar, x1Var, (((long) Float.floatToRawIntBits(jVar.B())) & 4294967295L) | (((long) Float.floatToRawIntBits(fFloor2)) << 32), (((long) Float.floatToRawIntBits(jVar.j())) & 4294967295L) | (((long) Float.floatToRawIntBits(fFloor2)) << 32), f10, 0, null, fE, null, 0, 432, null);
        }
        return Unit.f107790a;
    }
}