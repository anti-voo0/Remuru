package androidx.compose.animation;

import androidx.compose.animation.core.b4;
import androidx.compose.animation.core.n3;
import androidx.compose.animation.core.y3;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.runtime.t8;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Transition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0084\u0001\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012*\b\n\u0010\b\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002¢\u0006\u0002\b\u0006¢\u0006\u0002\b\u00072\b\b\u0002\u0010\n\u001a\u00020\t2&\u0010\u000e\u001a\"\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0002\b\u0006H\u0087\b¢\u0006\u0004\b\u0010\u0010\u0011\u001aA\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00152\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a7\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"S", "Landroidx/compose/animation/core/n3;", "Lkotlin/Function1;", "Landroidx/compose/animation/core/n3$b;", "Landroidx/compose/animation/core/z0;", "Landroidx/compose/ui/graphics/h2;", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "transitionSpec", "", "label", "Lkotlin/ParameterName;", "name", "state", "targetValueByState", "Landroidx/compose/runtime/d9;", "a", "(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "Landroidx/compose/animation/core/j1;", "initialValue", "targetValue", "Landroidx/compose/animation/core/h1;", "animationSpec", "b", "(Landroidx/compose/animation/core/j1;JJLandroidx/compose/animation/core/h1;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "c", "(Landroidx/compose/animation/core/j1;JJLandroidx/compose/animation/core/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "animation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/TransitionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,119:1\n1047#2,6:120\n1047#2,3:133\n1050#2,3:143\n1047#2,6:157\n1047#2,6:166\n1859#3,7:126\n1866#3,11:146\n1877#3,3:163\n614#4,7:136\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/TransitionKt\n*L\n69#1:120,6\n71#1:133,3\n71#1:143,3\n71#1:157,6\n99#1:166,6\n71#1:126,7\n71#1:146,11\n71#1:163,3\n71#1:136,7\n*E\n"})
public final class c3 {

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateValue$targetValue$1$1\n*L\n1#1,2188:1\n*E\n"})
    public static final class a<S> implements Function0<S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n3 f6392a;

        public a(n3 n3Var) {
            this.f6392a = n3Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final S invoke() {
            return (S) this.f6392a.y();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateValue$animationSpec$1$1\n*L\n1#1,2188:1\n*E\n"})
    public static final class b<S> implements Function0<n3.b<S>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n3 f6393a;

        public b(n3 n3Var) {
            this.f6393a = n3Var;
        }

        public final n3.b<S> d() {
            return this.f6393a.w();
        }

        @Override // kotlin.jvm.functions.Function0
        public Object invoke() {
            return this.f6393a.w();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"S", "Landroidx/compose/animation/core/n3$b;", "Landroidx/compose/animation/core/s2;", "Landroidx/compose/ui/graphics/h2;", "d", "(Landroidx/compose/animation/core/n3$b;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/s2;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/TransitionKt$animateColor$1\n*L\n1#1,119:1\n*E\n"})
    public static final class c<S> extends Lambda implements Function3<n3.b<S>, androidx.compose.runtime.h0, Integer, androidx.compose.animation.core.s2<androidx.compose.ui.graphics.h2>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f6394b = new c(3);

        public c() {
            super(3);
        }

        @androidx.compose.runtime.internal.k0(endOffset = 3092, key = -781456724, startOffset = 3068)
        @androidx.compose.runtime.q
        public final androidx.compose.animation.core.s2<androidx.compose.ui.graphics.h2> d(n3.b<S> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(-781456724);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-781456724, i10, -1, "androidx.compose.animation.animateColor.<anonymous> (Transition.kt:62)");
            }
            androidx.compose.animation.core.s2<androidx.compose.ui.graphics.h2> s2VarR = androidx.compose.animation.core.o.r(0.0f, 0.0f, null, 7, null);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return s2VarR;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.animation.core.s2<androidx.compose.ui.graphics.h2> r(Object obj, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d((n3.b) obj, h0Var, num.intValue());
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 3440, key = -64433887, startOffset = 2934)
    @androidx.compose.runtime.r(scheme = "[0[0][0]]")
    @qd.l
    @androidx.compose.runtime.q
    public static final <S> d9<androidx.compose.ui.graphics.h2> a(@qd.l n3<S> n3Var, @qd.m Function3<? super n3.b<S>, ? super androidx.compose.runtime.h0, ? super Integer, ? extends androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2>> function3, @qd.m String str, @qd.l Function3<? super S, ? super androidx.compose.runtime.h0, ? super Integer, androidx.compose.ui.graphics.h2> function32, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        Object objP;
        if ((i11 & 1) != 0) {
            function3 = c.f6394b;
        }
        if ((i11 & 2) != 0) {
            str = "ColorAnimation";
        }
        String str2 = str;
        androidx.compose.ui.graphics.colorspace.c cVarE = androidx.compose.ui.graphics.h2.E(function32.r(n3Var.y(), h0Var, Integer.valueOf((i10 >> 6) & org.objectweb.asm.w.Y1)).M());
        boolean zM = h0Var.M(cVarE);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = (b4) c0.a(androidx.compose.ui.graphics.h2.f32494b).invoke(cVarE);
            h0Var.h0(objR0);
        }
        b4 b4Var = (b4) objR0;
        int i12 = i10 & 14;
        int i13 = i10 << 3;
        int i14 = i12 | (i13 & 896) | (i13 & 7168) | (i13 & 57344);
        boolean z10 = true;
        if (n3Var.E()) {
            h0Var.N(1666827533);
            h0Var.J();
            objP = n3Var.p();
        } else {
            h0Var.N(1666573488);
            boolean z11 = (((i14 & 14) ^ 6) > 4 && h0Var.M(n3Var)) || (i14 & 6) == 4;
            objP = h0Var.r0();
            if (z11 || objP == androidx.compose.runtime.h0.f30440a.a()) {
                m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
                androidx.compose.runtime.snapshots.m mVarG = aVar.g();
                Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
                androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
                try {
                    S sP = n3Var.p();
                    aVar.z(mVarG, mVarM, function1L);
                    h0Var.h0(sP);
                    objP = sP;
                } catch (Throwable th) {
                    aVar.z(mVarG, mVarM, function1L);
                    throw th;
                }
            }
            h0Var.J();
        }
        int i15 = (i14 >> 9) & org.objectweb.asm.w.Y1;
        androidx.compose.ui.graphics.h2 h2VarR = function32.r(objP, h0Var, Integer.valueOf(i15));
        int i16 = i14 & 14;
        int i17 = i16 ^ 6;
        boolean z12 = (i17 > 4 && h0Var.M(n3Var)) || (i14 & 6) == 4;
        Object objR02 = h0Var.r0();
        if (z12 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = t8.e(new a(n3Var));
            h0Var.h0(objR02);
        }
        androidx.compose.ui.graphics.h2 h2VarR2 = function32.r((Object) ((d9) objR02).getValue(), h0Var, Integer.valueOf(i15));
        if ((i17 <= 4 || !h0Var.M(n3Var)) && (i14 & 6) != 4) {
            z10 = false;
        }
        Object objR03 = h0Var.r0();
        if (z10 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
            objR03 = t8.e(new b(n3Var));
            h0Var.h0(objR03);
        }
        return y3.B(n3Var, h2VarR, h2VarR2, function3.r((Object) ((d9) objR03).getValue(), h0Var, Integer.valueOf((i14 >> 3) & org.objectweb.asm.w.Y1)), b4Var, str2, h0Var, i16 | ((i14 << 6) & org.objectweb.asm.w.f117652d));
    }

    @androidx.compose.runtime.internal.k0(endOffset = 4745, key = 1901963533, startOffset = 4387)
    @qd.l
    @androidx.compose.runtime.q
    public static final d9<androidx.compose.ui.graphics.h2> b(@qd.l androidx.compose.animation.core.j1 j1Var, long j10, long j11, @qd.l androidx.compose.animation.core.h1<androidx.compose.ui.graphics.h2> h1Var, @qd.m String str, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        androidx.compose.runtime.h0 h0Var2;
        String str2 = (i11 & 8) != 0 ? "ColorAnimation" : str;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1901963533, i10, -1, "androidx.compose.animation.animateColor (Transition.kt:97)");
        }
        Object objR0 = h0Var.r0();
        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = (b4) c0.a(androidx.compose.ui.graphics.h2.f32494b).invoke(androidx.compose.ui.graphics.h2.E(j11));
            h0Var2 = h0Var;
            h0Var2.h0(objR0);
        } else {
            h0Var2 = h0Var;
        }
        int i12 = i10 << 3;
        d9<androidx.compose.ui.graphics.h2> d9VarF = androidx.compose.animation.core.o1.f(j1Var, androidx.compose.ui.graphics.h2.n(j10), androidx.compose.ui.graphics.h2.n(j11), (b4) objR0, h1Var, str2, h0Var2, androidx.compose.animation.core.j1.f6673f | (i10 & 14) | (i10 & org.objectweb.asm.w.Y1) | (i10 & 896) | (androidx.compose.animation.core.h1.f6627d << 12) | (57344 & i12) | (i12 & org.objectweb.asm.w.f117652d), 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarF;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animateColor APIs now have a new label parameter added.")
    @androidx.compose.runtime.internal.k0(endOffset = 5208, key = 1400583834, startOffset = 4881)
    @androidx.compose.runtime.q
    public static final /* synthetic */ d9 c(androidx.compose.animation.core.j1 j1Var, long j10, long j11, androidx.compose.animation.core.h1 h1Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1400583834, i10, -1, "androidx.compose.animation.animateColor (Transition.kt:112)");
        }
        d9<androidx.compose.ui.graphics.h2> d9VarB = b(j1Var, j10, j11, h1Var, "ColorAnimation", h0Var, androidx.compose.animation.core.j1.f6673f | 24576 | (i10 & 14) | (i10 & org.objectweb.asm.w.Y1) | (i10 & 896) | (androidx.compose.animation.core.h1.f6627d << 9) | (i10 & 7168), 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarB;
    }
}