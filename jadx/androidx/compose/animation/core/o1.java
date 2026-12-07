package androidx.compose.animation.core;

import androidx.compose.animation.core.j1;
import androidx.compose.animation.core.j1.a;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.h0;
import androidx.profileinstaller.n;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: InfiniteTransition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001ae\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u0005\"\b\b\u0001\u0010\u0007*\u00020\u0006*\u00020\u00022\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aA\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e*\u00020\u00022\u0006\u0010\b\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00112\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u000f\u0010\u0014\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a[\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u0005\"\b\b\u0001\u0010\u0007*\u00020\u0006*\u00020\u00022\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a7\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e*\u00020\u00022\u0006\u0010\b\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00112\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00110\fH\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"", "label", "Landroidx/compose/animation/core/j1;", "j", "(Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/j1;", "T", "Landroidx/compose/animation/core/v;", "V", "initialValue", "targetValue", "Landroidx/compose/animation/core/b4;", "typeConverter", "Landroidx/compose/animation/core/h1;", "animationSpec", "Landroidx/compose/runtime/d9;", "f", "(Landroidx/compose/animation/core/j1;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/b4;Landroidx/compose/animation/core/h1;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "", "d", "(Landroidx/compose/animation/core/j1;FFLandroidx/compose/animation/core/h1;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "i", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/j1;", "e", "(Landroidx/compose/animation/core/j1;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/b4;Landroidx/compose/animation/core/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "c", "(Landroidx/compose/animation/core/j1;FFLandroidx/compose/animation/core/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "animation-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInfiniteTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransitionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,345:1\n1047#2,6:346\n1047#2,6:352\n1047#2,6:358\n1047#2,6:364\n68#3,5:370\n*S KotlinDebug\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransitionKt\n*L\n46#1:346,6\n247#1:352,6\n251#1:358,6\n264#1:364,6\n266#1:370,5\n*E\n"})
public final class o1 {

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransitionKt\n*L\n1#1,629:1\n266#2:630\n*E\n"})
    public static final class a implements androidx.compose.runtime.r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j1 f6876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j1.a f6877b;

        public a(j1 j1Var, j1.a aVar) {
            this.f6876a = j1Var;
            this.f6877b = aVar;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f6876a.m(this.f6877b);
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animateFloat APIs now have a new label parameter added.")
    @androidx.compose.runtime.internal.k0(endOffset = 13759, key = 469472752, startOffset = 13428)
    @androidx.compose.runtime.q
    public static final /* synthetic */ d9 c(j1 j1Var, float f10, float f11, h1 h1Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(469472752, i10, -1, "androidx.compose.animation.core.animateFloat (InfiniteTransition.kt:336)");
        }
        d9<Float> d9VarD = d(j1Var, f10, f11, h1Var, "FloatAnimation", h0Var, (i10 & 14) | 24576 | (i10 & org.objectweb.asm.w.Y1) | (i10 & 896) | (i10 & 7168), 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarD;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 12469, key = -644770905, startOffset = 12189)
    @qd.l
    @androidx.compose.runtime.q
    public static final d9<Float> d(@qd.l j1 j1Var, float f10, float f11, @qd.l h1<Float> h1Var, @qd.m String str, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-644770905, i10, -1, "androidx.compose.animation.core.animateFloat (InfiniteTransition.kt:296)");
        }
        int i12 = i10 << 3;
        d9<Float> d9VarF = f(j1Var, Float.valueOf(f10), Float.valueOf(f11), v4.P(FloatCompanionObject.f108300a), h1Var, str2, h0Var, (i10 & androidx.media3.exoplayer.analytics.b.f50371b0) | (57344 & i12) | (i12 & org.objectweb.asm.w.f117652d), 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarF;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animateValue APIs now have a new label parameter added.")
    @androidx.compose.runtime.internal.k0(endOffset = 13292, key = -1695411770, startOffset = 12871)
    @androidx.compose.runtime.q
    public static final /* synthetic */ d9 e(j1 j1Var, Object obj, Object obj2, b4 b4Var, h1 h1Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1695411770, i10, -1, "androidx.compose.animation.core.animateValue (InfiniteTransition.kt:317)");
        }
        int i11 = (i10 >> 3) & 8;
        d9 d9VarF = f(j1Var, obj, obj2, b4Var, h1Var, "ValueAnimation", h0Var, (i10 & 14) | n.c.f61245m | (i11 << 3) | (i10 & org.objectweb.asm.w.Y1) | (i11 << 6) | (i10 & 896) | (i10 & 7168) | (i10 & 57344), 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarF;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 11254, key = -1062847727, startOffset = 10302)
    @qd.l
    @androidx.compose.runtime.q
    public static final <T, V extends v> d9<T> f(@qd.l j1 j1Var, T t10, T t11, @qd.l b4<T, V> b4Var, @qd.l h1<T> h1Var, @qd.m String str, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        final j1 j1Var2;
        final Object obj;
        final Object obj2;
        final h1<T> h1Var2;
        if ((i11 & 16) != 0) {
            str = "ValueAnimation";
        }
        String str2 = str;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1062847727, i10, -1, "androidx.compose.animation.core.animateValue (InfiniteTransition.kt:245)");
        }
        Object objR0 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR0 == aVar.a()) {
            j1Var2 = j1Var;
            obj = t10;
            obj2 = t11;
            h1Var2 = h1Var;
            j1.a aVar2 = j1Var2.new a(obj, obj2, b4Var, h1Var2, str2);
            h0Var.h0(aVar2);
            objR0 = aVar2;
        } else {
            j1Var2 = j1Var;
            obj = t10;
            obj2 = t11;
            h1Var2 = h1Var;
        }
        final j1.a aVar3 = (j1.a) objR0;
        boolean z10 = true;
        boolean z11 = ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.t0(obj)) || (i10 & 48) == 32) | ((((i10 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0Var.t0(obj2)) || (i10 & androidx.media3.exoplayer.i5.R0) == 256);
        if ((((57344 & i10) ^ 24576) <= 16384 || !h0Var.t0(h1Var2)) && (i10 & 24576) != 16384) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objR02 = h0Var.r0();
        if (z12 || objR02 == aVar.a()) {
            objR02 = new Function0() { // from class: androidx.compose.animation.core.m1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return o1.g(obj, aVar3, obj2, h1Var2);
                }
            };
            h0Var.h0(objR02);
        }
        androidx.compose.runtime.y1.m((Function0) objR02, h0Var, 0);
        boolean zT0 = h0Var.t0(j1Var2);
        Object objR03 = h0Var.r0();
        if (zT0 || objR03 == aVar.a()) {
            objR03 = new Function1() { // from class: androidx.compose.animation.core.n1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return o1.h(j1Var2, aVar3, (androidx.compose.runtime.s1) obj3);
                }
            };
            h0Var.h0(objR03);
        }
        androidx.compose.runtime.y1.d(aVar3, (Function1) objR03, h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return aVar3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Object obj, j1.a aVar, Object obj2, h1 h1Var) {
        if (!Intrinsics.g(obj, aVar.z()) || !Intrinsics.g(obj2, aVar.Q())) {
            aVar.h0(obj, obj2, h1Var);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.r1 h(j1 j1Var, j1.a aVar, androidx.compose.runtime.s1 s1Var) {
        j1Var.g(aVar);
        return new a(j1Var, aVar);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "rememberInfiniteTransition APIs now have a new label parameter added.")
    @androidx.compose.runtime.internal.k0(endOffset = 12735, key = -840193660, startOffset = 12619)
    @androidx.compose.runtime.q
    public static final /* synthetic */ j1 i(androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-840193660, i10, -1, "androidx.compose.animation.core.rememberInfiniteTransition (InfiniteTransition.kt:303)");
        }
        j1 j1VarJ = j("InfiniteTransition", h0Var, 6, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j1VarJ;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 2087, key = 1013651573, startOffset = 1868)
    @qd.l
    @androidx.compose.runtime.q
    public static final j1 j(@qd.m String str, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            str = "InfiniteTransition";
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1013651573, i10, -1, "androidx.compose.animation.core.rememberInfiniteTransition (InfiniteTransition.kt:44)");
        }
        Object objR0 = h0Var.r0();
        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new j1(str);
            h0Var.h0(objR0);
        }
        j1 j1Var = (j1) objR0;
        j1Var.n(h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j1Var;
    }
}