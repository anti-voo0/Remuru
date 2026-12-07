package androidx.compose.foundation.text;

import androidx.compose.foundation.text.b8;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldScroll.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a;\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a=\u0010\u001e\u001a\u00020\u001d*\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/text/h8;", "scrollerPosition", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "", "enabled", "Landroidx/compose/foundation/f5;", "overscrollEffect", "f", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/h8;Landroidx/compose/foundation/interaction/j;ZLandroidx/compose/foundation/f5;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/text/input/y0;", "textFieldValue", "Landroidx/compose/ui/text/input/j1;", "visualTransformation", "Lkotlin/Function0;", "Landroidx/compose/foundation/text/r8;", "textLayoutResultProvider", "d", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/h8;Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/j1;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/unit/e;", "", "cursorOffset", "Landroidx/compose/ui/text/input/h1;", "transformedText", "Landroidx/compose/ui/text/m4;", "textLayoutResult", "rtl", "textFieldWidth", "Lo0/j;", "e", "(Landroidx/compose/ui/unit/e;ILandroidx/compose/ui/text/input/h1;Landroidx/compose/ui/text/m4;ZI)Lo0/j;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,399:1\n110#2:400\n75#3:401\n1047#4,6:402\n1047#4,6:408\n*S KotlinDebug\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt\n*L\n69#1:400\n77#1:401\n79#1:402,6\n94#1:408,6\n*E\n"})
public final class b8 {

    /* JADX INFO: compiled from: TextFieldScroll.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13186a;

        static {
            int[] iArr = new int[androidx.compose.foundation.gestures.u3.values().length];
            try {
                iArr[androidx.compose.foundation.gestures.u3.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.foundation.gestures.u3.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13186a = iArr;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt\n*L\n1#1,156:1\n70#2,5:157\n*E\n"})
    public static final class b extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h8 f13187b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f13188c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f13189d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(h8 h8Var, androidx.compose.foundation.interaction.j jVar, boolean z10) {
            super(1);
            this.f13187b = h8Var;
            this.f13188c = jVar;
            this.f13189d = z10;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("textFieldScrollable");
            n2Var.b().c("scrollerPosition", this.f13187b);
            n2Var.b().c("interactionSource", this.f13188c);
            n2Var.b().c("enabled", Boolean.valueOf(this.f13189d));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextFieldScroll.kt */
    @Metadata(d1 = {"\u0000C\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JA\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\tH\u0096A¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0015\u001a\u00020\u00118VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0017\u001a\u00020\u00118VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00118\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0014R\u0014\u0010\u001b\u001a\u00020\u00118VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0014R\u0014\u0010\u001d\u001a\u00020\u00118VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0014R\u0016\u0010!\u001a\u0004\u0018\u00010\u001e8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"androidx/compose/foundation/text/b8$c", "Landroidx/compose/foundation/gestures/b5;", "Landroidx/compose/foundation/z4;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/d4;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "c", "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "delta", "b", "(F)F", "", "Landroidx/compose/runtime/d9;", "g", "()Z", "canScrollForward", "l", "canScrollBackward", "a", "isScrollInProgress", "k", "lastScrolledForward", "h", "lastScrolledBackward", "Landroidx/compose/foundation/z5;", "n", "()Landroidx/compose/foundation/z5;", "scrollIndicatorState", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,399:1\n85#2:400\n85#2:401\n*S KotlinDebug\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1\n*L\n96#1:400\n99#1:401\n*E\n"})
    public static final class c implements androidx.compose.foundation.gestures.b5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ androidx.compose.foundation.gestures.b5 f13190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.compose.runtime.d9 f13191b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.compose.runtime.d9 f13192c;

        c(androidx.compose.foundation.gestures.b5 b5Var, final h8 h8Var) {
            this.f13190a = b5Var;
            this.f13191b = androidx.compose.runtime.t8.e(new Function0() { // from class: androidx.compose.foundation.text.c8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(b8.c.r(h8Var));
                }
            });
            this.f13192c = androidx.compose.runtime.t8.e(new Function0() { // from class: androidx.compose.foundation.text.d8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(b8.c.q(h8Var));
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean q(h8 h8Var) {
            return h8Var.h() > 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean r(h8 h8Var) {
            return h8Var.h() < h8Var.g();
        }

        @Override // androidx.compose.foundation.gestures.b5
        public boolean a() {
            return this.f13190a.a();
        }

        @Override // androidx.compose.foundation.gestures.b5
        public float b(float f10) {
            return this.f13190a.b(f10);
        }

        @Override // androidx.compose.foundation.gestures.b5
        public Object c(androidx.compose.foundation.z4 z4Var, Function2<? super androidx.compose.foundation.gestures.d4, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
            return this.f13190a.c(z4Var, function2, continuation);
        }

        @Override // androidx.compose.foundation.gestures.b5
        public boolean g() {
            return ((Boolean) this.f13191b.getValue()).booleanValue();
        }

        @Override // androidx.compose.foundation.gestures.b5
        public boolean h() {
            return this.f13190a.h();
        }

        @Override // androidx.compose.foundation.gestures.b5
        public boolean k() {
            return this.f13190a.k();
        }

        @Override // androidx.compose.foundation.gestures.b5
        public boolean l() {
            return ((Boolean) this.f13192c.getValue()).booleanValue();
        }

        @Override // androidx.compose.foundation.gestures.b5
        public androidx.compose.foundation.z5 n() {
            return this.f13190a.n();
        }
    }

    @qd.l
    public static final androidx.compose.ui.g0 d(@qd.l androidx.compose.ui.g0 g0Var, @qd.l h8 h8Var, @qd.l androidx.compose.ui.text.input.y0 y0Var, @qd.l androidx.compose.ui.text.input.j1 j1Var, @qd.l Function0<r8> function0) {
        androidx.compose.ui.g0 w9Var;
        androidx.compose.foundation.gestures.u3 u3VarJ = h8Var.j();
        int i10 = h8Var.i(y0Var.l());
        h8Var.p(y0Var.l());
        androidx.compose.ui.text.input.h1 h1VarC = u9.c(j1Var, y0Var.j());
        int i11 = a.f13186a[u3VarJ.ordinal()];
        if (i11 == 1) {
            w9Var = new w9(h8Var, i10, h1VarC, function0);
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            w9Var = new x4(h8Var, i10, h1VarC, function0);
        }
        return androidx.compose.ui.draw.l.b(g0Var).w3(w9Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.j e(androidx.compose.ui.unit.e eVar, int i10, androidx.compose.ui.text.input.h1 h1Var, androidx.compose.ui.text.m4 m4Var, boolean z10, int i11) {
        o0.j jVarE;
        if (m4Var != null) {
            jVarE = m4Var.e(h1Var.a().b(i10));
        } else {
            o0.j.f114495e.getClass();
            jVarE = o0.j.f114497g;
        }
        o0.j jVar = jVarE;
        int iF8 = eVar.f8(v6.a());
        return o0.j.h(jVar, z10 ? (i11 - jVar.t()) - iF8 : jVar.t(), 0.0f, z10 ? i11 - jVar.t() : iF8 + jVar.t(), 0.0f, 10, null);
    }

    @qd.l
    public static final androidx.compose.ui.g0 f(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final h8 h8Var, @qd.m final androidx.compose.foundation.interaction.j jVar, final boolean z10, @qd.m final androidx.compose.foundation.f5 f5Var) {
        return androidx.compose.ui.n.f(g0Var, androidx.compose.ui.platform.l2.e() ? new b(h8Var, jVar, z10) : androidx.compose.ui.platform.l2.b(), new Function3() { // from class: androidx.compose.foundation.text.a8
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return b8.h(h8Var, z10, f5Var, jVar, (androidx.compose.ui.g0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
            }
        });
    }

    public static /* synthetic */ androidx.compose.ui.g0 g(androidx.compose.ui.g0 g0Var, h8 h8Var, androidx.compose.foundation.interaction.j jVar, boolean z10, androidx.compose.foundation.f5 f5Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            jVar = null;
        }
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return f(g0Var, h8Var, jVar, z10, f5Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 4961, key = -2137546592, startOffset = 3142)
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.g0 h(final h8 h8Var, boolean z10, androidx.compose.foundation.f5 f5Var, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-2137546592);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2137546592, i10, -1, "androidx.compose.foundation.text.textFieldScrollable.<anonymous> (TextFieldScroll.kt:76)");
        }
        boolean z11 = h8Var.j() == androidx.compose.foundation.gestures.u3.Vertical || !(h0Var.f0(androidx.compose.ui.platform.o1.u()) == androidx.compose.ui.unit.x.Rtl);
        boolean zM = h0Var.M(h8Var);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new Function1() { // from class: androidx.compose.foundation.text.z7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Float.valueOf(b8.i(h8Var, ((Float) obj).floatValue()));
                }
            };
            h0Var.h0(objR0);
        }
        androidx.compose.foundation.gestures.b5 b5VarC = androidx.compose.foundation.gestures.d5.c((Function1) objR0, h0Var, 0);
        boolean zM2 = h0Var.M(b5VarC) | h0Var.M(h8Var);
        Object objR02 = h0Var.r0();
        if (zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new c(b5VarC, h8Var);
            h0Var.h0(objR02);
        }
        androidx.compose.ui.g0 g0VarL = androidx.compose.foundation.gestures.t4.l(androidx.compose.ui.g0.O, (c) objR02, h8Var.j(), f5Var, z10 && h8Var.g() != 0.0f, z11, null, jVar, null, 160, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return g0VarL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float i(h8 h8Var, float f10) {
        float fH = h8Var.h() + f10;
        if (fH > h8Var.g()) {
            f10 = h8Var.g() - h8Var.h();
        } else if (fH < 0.0f) {
            f10 = -h8Var.h();
        }
        h8Var.n(h8Var.h() + f10);
        return f10;
    }
}