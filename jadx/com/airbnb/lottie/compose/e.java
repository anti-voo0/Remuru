package com.airbnb.lottie.compose;

import android.graphics.Matrix;
import android.graphics.Typeface;
import androidx.annotation.x;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.u9;
import androidx.compose.foundation.q1;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.z1;
import androidx.compose.ui.layout.h3;
import androidx.compose.ui.unit.w;
import com.airbnb.lottie.j1;
import com.airbnb.lottie.w0;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: LottieAnimation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a¯\u0001\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00072\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00152\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0093\u0001\u0010\u001e\u001a\u00020\u001b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0001\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001aß\u0001\u0010(\u001a\u00020\u001b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u00072\b\b\u0002\u0010!\u001a\u00020\u00072\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010$\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00072\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00152\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b(\u0010)\u001a\"\u0010.\u001a\u00020-*\u00020*2\u0006\u0010,\u001a\u00020+H\u0082\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b.\u0010/\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u00060"}, d2 = {"Lcom/airbnb/lottie/k;", "composition", "Lkotlin/Function0;", "", "progress", "Landroidx/compose/ui/g0;", "modifier", "", "outlineMasksAndMattes", "applyOpacityToLayers", "enableMergePaths", "Lcom/airbnb/lottie/j1;", "renderMode", "maintainOriginalImageBounds", "Lcom/airbnb/lottie/compose/n;", "dynamicProperties", "Landroidx/compose/ui/e;", "alignment", "Landroidx/compose/ui/layout/n;", "contentScale", "clipToCompositionBounds", "", "", "Landroid/graphics/Typeface;", "fontMap", "Lcom/airbnb/lottie/a;", "asyncUpdates", "", "c", "(Lcom/airbnb/lottie/k;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZZZLcom/airbnb/lottie/j1;ZLcom/airbnb/lottie/compose/n;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;ZLjava/util/Map;Lcom/airbnb/lottie/a;Landroidx/compose/runtime/h0;III)V", "a", "(Lcom/airbnb/lottie/k;FLandroidx/compose/ui/g0;ZZZLcom/airbnb/lottie/j1;ZLcom/airbnb/lottie/compose/n;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;ZLcom/airbnb/lottie/a;Landroidx/compose/runtime/h0;III)V", "isPlaying", "restartOnPlay", "Lcom/airbnb/lottie/compose/h;", "clipSpec", "speed", "", "iterations", "reverseOnRepeat", "b", "(Lcom/airbnb/lottie/k;Landroidx/compose/ui/g0;ZZLcom/airbnb/lottie/compose/h;FIZZZLcom/airbnb/lottie/j1;ZZLcom/airbnb/lottie/compose/n;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;ZLjava/util/Map;Lcom/airbnb/lottie/a;Landroidx/compose/runtime/h0;III)V", "Lo0/n;", "Landroidx/compose/ui/layout/h3;", "scale", "Landroidx/compose/ui/unit/v;", "k", "(JJ)J", "lottie-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLottieAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LottieAnimation.kt\ncom/airbnb/lottie/compose/LottieAnimationKt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,233:1\n25#2:234\n25#2:241\n36#2:248\n36#2:256\n36#2:263\n1114#3,6:235\n1114#3,6:242\n1114#3,6:249\n1114#3,6:257\n1114#3,6:264\n174#4:255\n76#5:270\n102#5,2:271\n76#5:273\n*S KotlinDebug\n*F\n+ 1 LottieAnimation.kt\ncom/airbnb/lottie/compose/LottieAnimationKt\n*L\n92#1:234\n93#1:241\n94#1:248\n158#1:256\n214#1:263\n92#1:235,6\n93#1:242,6\n94#1:249,6\n158#1:257,6\n214#1:264,6\n101#1:255\n94#1:270\n94#1:271,2\n203#1:273\n*E\n"})
public final class e {

    /* JADX INFO: compiled from: LottieAnimation.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class a extends Lambda implements Function2<h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.k f70057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<Float> f70058c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g0 f70059d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f70060e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f70061f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f70062g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ j1 f70063h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f70064i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ n f70065j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f70066k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.n f70067l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f70068m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Map<String, Typeface> f70069n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.a f70070o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ int f70071p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f70072q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f70073r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(com.airbnb.lottie.k kVar, Function0<Float> function0, g0 g0Var, boolean z10, boolean z11, boolean z12, j1 j1Var, boolean z13, n nVar, androidx.compose.ui.e eVar, androidx.compose.ui.layout.n nVar2, boolean z14, Map<String, ? extends Typeface> map, com.airbnb.lottie.a aVar, int i10, int i11, int i12) {
            super(2);
            this.f70057b = kVar;
            this.f70058c = function0;
            this.f70059d = g0Var;
            this.f70060e = z10;
            this.f70061f = z11;
            this.f70062g = z12;
            this.f70063h = j1Var;
            this.f70064i = z13;
            this.f70065j = nVar;
            this.f70066k = eVar;
            this.f70067l = nVar2;
            this.f70068m = z14;
            this.f70069n = map;
            this.f70070o = aVar;
            this.f70071p = i10;
            this.f70072q = i11;
            this.f70073r = i12;
        }

        public final void d(@qd.m h0 h0Var, int i10) {
            e.c(this.f70057b, this.f70058c, this.f70059d, this.f70060e, this.f70061f, this.f70062g, this.f70063h, this.f70064i, this.f70065j, this.f70066k, this.f70067l, this.f70068m, this.f70069n, this.f70070o, h0Var, n6.a(this.f70071p | 1), n6.a(this.f70072q), this.f70073r);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: LottieAnimation.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLottieAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LottieAnimation.kt\ncom/airbnb/lottie/compose/LottieAnimationKt$LottieAnimation$2\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,233:1\n245#2:234\n*S KotlinDebug\n*F\n+ 1 LottieAnimation.kt\ncom/airbnb/lottie/compose/LottieAnimationKt$LottieAnimation$2\n*L\n103#1:234\n*E\n"})
    static final class b extends Lambda implements Function1<androidx.compose.ui.graphics.drawscope.f, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.k f70074b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.n f70075c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f70076d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Matrix f70077e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ w0 f70078f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f70079g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ j1 f70080h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.a f70081i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Map<String, Typeface> f70082j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ n f70083k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f70084l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f70085m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ boolean f70086n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ boolean f70087o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function0<Float> f70088p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ e5<n> f70089q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(com.airbnb.lottie.k kVar, androidx.compose.ui.layout.n nVar, androidx.compose.ui.e eVar, Matrix matrix, w0 w0Var, boolean z10, j1 j1Var, com.airbnb.lottie.a aVar, Map<String, ? extends Typeface> map, n nVar2, boolean z11, boolean z12, boolean z13, boolean z14, Function0<Float> function0, e5<n> e5Var) {
            super(1);
            this.f70074b = kVar;
            this.f70075c = nVar;
            this.f70076d = eVar;
            this.f70077e = matrix;
            this.f70078f = w0Var;
            this.f70079g = z10;
            this.f70080h = j1Var;
            this.f70081i = aVar;
            this.f70082j = map;
            this.f70083k = nVar2;
            this.f70084l = z11;
            this.f70085m = z12;
            this.f70086n = z13;
            this.f70087o = z14;
            this.f70088p = function0;
            this.f70089q = e5Var;
        }

        public final void d(@qd.l androidx.compose.ui.graphics.drawscope.f Canvas) {
            Intrinsics.p(Canvas, "$this$Canvas");
            com.airbnb.lottie.k kVar = this.f70074b;
            androidx.compose.ui.layout.n nVar = this.f70075c;
            androidx.compose.ui.e eVar = this.f70076d;
            Matrix matrix = this.f70077e;
            w0 w0Var = this.f70078f;
            boolean z10 = this.f70079g;
            j1 j1Var = this.f70080h;
            com.airbnb.lottie.a aVar = this.f70081i;
            Map<String, Typeface> map = this.f70082j;
            n nVar2 = this.f70083k;
            boolean z11 = this.f70084l;
            boolean z12 = this.f70085m;
            boolean z13 = this.f70086n;
            boolean z14 = this.f70087o;
            Function0<Float> function0 = this.f70088p;
            e5<n> e5Var = this.f70089q;
            z1 z1VarG = Canvas.j5().g();
            long jA = o0.o.a(kVar.b().width(), kVar.b().height());
            long jA2 = w.a(MathKt.L0(o0.n.t(Canvas.e())), MathKt.L0(o0.n.m(Canvas.e())));
            long jA3 = nVar.a(jA, Canvas.e());
            long jA4 = eVar.a(e.k(jA, jA3), jA2, Canvas.getLayoutDirection());
            matrix.reset();
            matrix.preTranslate((int) (jA4 >> 32), (int) (jA4 & 4294967295L));
            matrix.preScale(h3.m(jA3), h3.o(jA3));
            w0Var.J(z10);
            w0Var.f1(j1Var);
            w0Var.H0(aVar);
            w0Var.J0(kVar);
            w0Var.M0(map);
            if (nVar2 != ((n) e5Var.getValue())) {
                n nVar3 = (n) e5Var.getValue();
                if (nVar3 != null) {
                    nVar3.b(w0Var);
                }
                if (nVar2 != null) {
                    nVar2.a(w0Var);
                }
                e5Var.setValue(nVar2);
            }
            w0Var.c1(z11);
            w0Var.G0(z12);
            w0Var.R0(z13);
            w0Var.I0(z14);
            w0Var.e1(function0.invoke().floatValue());
            w0Var.setBounds(0, 0, kVar.b().width(), kVar.b().height());
            w0Var.H(androidx.compose.ui.graphics.h0.e(z1VarG), matrix);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.graphics.drawscope.f fVar) {
            d(fVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: LottieAnimation.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class c extends Lambda implements Function2<h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.k f70090b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<Float> f70091c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g0 f70092d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f70093e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f70094f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f70095g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ j1 f70096h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f70097i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ n f70098j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f70099k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.n f70100l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f70101m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Map<String, Typeface> f70102n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.a f70103o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ int f70104p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f70105q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f70106r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(com.airbnb.lottie.k kVar, Function0<Float> function0, g0 g0Var, boolean z10, boolean z11, boolean z12, j1 j1Var, boolean z13, n nVar, androidx.compose.ui.e eVar, androidx.compose.ui.layout.n nVar2, boolean z14, Map<String, ? extends Typeface> map, com.airbnb.lottie.a aVar, int i10, int i11, int i12) {
            super(2);
            this.f70090b = kVar;
            this.f70091c = function0;
            this.f70092d = g0Var;
            this.f70093e = z10;
            this.f70094f = z11;
            this.f70095g = z12;
            this.f70096h = j1Var;
            this.f70097i = z13;
            this.f70098j = nVar;
            this.f70099k = eVar;
            this.f70100l = nVar2;
            this.f70101m = z14;
            this.f70102n = map;
            this.f70103o = aVar;
            this.f70104p = i10;
            this.f70105q = i11;
            this.f70106r = i12;
        }

        public final void d(@qd.m h0 h0Var, int i10) {
            e.c(this.f70090b, this.f70091c, this.f70092d, this.f70093e, this.f70094f, this.f70095g, this.f70096h, this.f70097i, this.f70098j, this.f70099k, this.f70100l, this.f70101m, this.f70102n, this.f70103o, h0Var, n6.a(this.f70104p | 1), n6.a(this.f70105q), this.f70106r);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: LottieAnimation.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class d extends Lambda implements Function0<Float> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f70107b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(float f10) {
            super(0);
            this.f70107b = f10;
        }

        @qd.l
        public final Float d() {
            return Float.valueOf(this.f70107b);
        }

        @Override // kotlin.jvm.functions.Function0
        public Float invoke() {
            return Float.valueOf(this.f70107b);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.compose.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LottieAnimation.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class C0710e extends Lambda implements Function2<h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.k f70108b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f70109c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g0 f70110d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f70111e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f70112f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f70113g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ j1 f70114h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f70115i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ n f70116j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f70117k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.n f70118l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f70119m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.a f70120n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ int f70121o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ int f70122p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f70123q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0710e(com.airbnb.lottie.k kVar, float f10, g0 g0Var, boolean z10, boolean z11, boolean z12, j1 j1Var, boolean z13, n nVar, androidx.compose.ui.e eVar, androidx.compose.ui.layout.n nVar2, boolean z14, com.airbnb.lottie.a aVar, int i10, int i11, int i12) {
            super(2);
            this.f70108b = kVar;
            this.f70109c = f10;
            this.f70110d = g0Var;
            this.f70111e = z10;
            this.f70112f = z11;
            this.f70113g = z12;
            this.f70114h = j1Var;
            this.f70115i = z13;
            this.f70116j = nVar;
            this.f70117k = eVar;
            this.f70118l = nVar2;
            this.f70119m = z14;
            this.f70120n = aVar;
            this.f70121o = i10;
            this.f70122p = i11;
            this.f70123q = i12;
        }

        public final void d(@qd.m h0 h0Var, int i10) {
            e.a(this.f70108b, this.f70109c, this.f70110d, this.f70111e, this.f70112f, this.f70113g, this.f70114h, this.f70115i, this.f70116j, this.f70117k, this.f70118l, this.f70119m, this.f70120n, h0Var, n6.a(this.f70121o | 1), n6.a(this.f70122p), this.f70123q);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: LottieAnimation.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class f extends Lambda implements Function0<Float> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.compose.f f70124b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(com.airbnb.lottie.compose.f fVar) {
            super(0);
            this.f70124b = fVar;
        }

        @Override // kotlin.jvm.functions.Function0
        @qd.l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Float invoke() {
            return Float.valueOf(e.f(this.f70124b));
        }
    }

    /* JADX INFO: compiled from: LottieAnimation.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class g extends Lambda implements Function2<h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.k f70125b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g0 f70126c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f70127d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f70128e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ h f70129f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ float f70130g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f70131h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f70132i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f70133j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f70134k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ j1 f70135l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f70136m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ boolean f70137n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ n f70138o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f70139p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.n f70140q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ boolean f70141r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Map<String, Typeface> f70142s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.a f70143t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f70144u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f70145v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ int f70146w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(com.airbnb.lottie.k kVar, g0 g0Var, boolean z10, boolean z11, h hVar, float f10, int i10, boolean z12, boolean z13, boolean z14, j1 j1Var, boolean z15, boolean z16, n nVar, androidx.compose.ui.e eVar, androidx.compose.ui.layout.n nVar2, boolean z17, Map<String, ? extends Typeface> map, com.airbnb.lottie.a aVar, int i11, int i12, int i13) {
            super(2);
            this.f70125b = kVar;
            this.f70126c = g0Var;
            this.f70127d = z10;
            this.f70128e = z11;
            this.f70129f = hVar;
            this.f70130g = f10;
            this.f70131h = i10;
            this.f70132i = z12;
            this.f70133j = z13;
            this.f70134k = z14;
            this.f70135l = j1Var;
            this.f70136m = z15;
            this.f70137n = z16;
            this.f70138o = nVar;
            this.f70139p = eVar;
            this.f70140q = nVar2;
            this.f70141r = z17;
            this.f70142s = map;
            this.f70143t = aVar;
            this.f70144u = i11;
            this.f70145v = i12;
            this.f70146w = i13;
        }

        public final void d(@qd.m h0 h0Var, int i10) {
            e.b(this.f70125b, this.f70126c, this.f70127d, this.f70128e, this.f70129f, this.f70130g, this.f70131h, this.f70132i, this.f70133j, this.f70134k, this.f70135l, this.f70136m, this.f70137n, this.f70138o, this.f70139p, this.f70140q, this.f70141r, this.f70142s, this.f70143t, h0Var, n6.a(this.f70144u | 1), n6.a(this.f70145v), this.f70146w);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    @Deprecated(message = "Pass progress as a lambda instead of a float. This overload will be removed in the next release.")
    @androidx.compose.runtime.q
    @y(applier = "androidx.compose.ui.UiComposable")
    public static final void a(@qd.m com.airbnb.lottie.k kVar, @x(from = 0.0d, to = 1.0d) float f10, @qd.m g0 g0Var, boolean z10, boolean z11, boolean z12, @qd.m j1 j1Var, boolean z13, @qd.m n nVar, @qd.m androidx.compose.ui.e eVar, @qd.m androidx.compose.ui.layout.n nVar2, boolean z14, @qd.m com.airbnb.lottie.a aVar, @qd.m h0 h0Var, int i10, int i11, int i12) {
        float f11;
        h0 h0VarA0 = h0Var.a0(627485782);
        g0 g0Var2 = (i12 & 4) != 0 ? g0.O : g0Var;
        boolean z15 = (i12 & 8) != 0 ? false : z10;
        boolean z16 = (i12 & 16) != 0 ? false : z11;
        boolean z17 = (i12 & 32) != 0 ? false : z12;
        j1 j1Var2 = (i12 & 64) != 0 ? j1.AUTOMATIC : j1Var;
        boolean z18 = (i12 & 128) != 0 ? false : z13;
        n nVar3 = (i12 & 256) != 0 ? null : nVar;
        androidx.compose.ui.e eVarI = (i12 & 512) != 0 ? androidx.compose.ui.e.f31990a.i() : eVar;
        androidx.compose.ui.layout.n nVarI = (i12 & 1024) != 0 ? androidx.compose.ui.layout.n.f34236a.i() : nVar2;
        boolean z19 = (i12 & 2048) != 0 ? true : z14;
        com.airbnb.lottie.a aVar2 = (i12 & 4096) != 0 ? com.airbnb.lottie.a.AUTOMATIC : aVar;
        if (j0.G()) {
            j0.Q(627485782, i10, i11, "com.airbnb.lottie.compose.LottieAnimation (LottieAnimation.kt:140)");
        }
        Float fValueOf = Float.valueOf(f10);
        h0VarA0.q0(1157296644);
        boolean zM = h0VarA0.M(fValueOf);
        Object objR0 = h0VarA0.r0();
        if (zM || objR0 == h0.f30440a.a()) {
            f11 = f10;
            objR0 = new d(f11);
            h0VarA0.h0(objR0);
        } else {
            f11 = f10;
        }
        h0VarA0.F0();
        c(kVar, (Function0) objR0, g0Var2, z15, z16, z17, j1Var2, z18, nVar3, eVarI, nVarI, z19, null, aVar2, h0VarA0, (i10 & 896) | 134217736 | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | (29360128 & i10) | (1879048192 & i10), (i11 & 126) | ((i11 << 3) & 7168), 4096);
        if (j0.G()) {
            j0.P();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
            return;
        }
        ((m6) o7VarC0).a(new C0710e(kVar, f11, g0Var2, z15, z16, z17, j1Var2, z18, nVar3, eVarI, nVarI, z19, aVar2, i10, i11, i12));
    }

    @JvmOverloads
    @androidx.compose.runtime.q
    @y(applier = "androidx.compose.ui.UiComposable")
    public static final void b(@qd.m com.airbnb.lottie.k kVar, @qd.m g0 g0Var, boolean z10, boolean z11, @qd.m h hVar, float f10, int i10, boolean z12, boolean z13, boolean z14, @qd.m j1 j1Var, boolean z15, boolean z16, @qd.m n nVar, @qd.m androidx.compose.ui.e eVar, @qd.m androidx.compose.ui.layout.n nVar2, boolean z17, @qd.m Map<String, ? extends Typeface> map, @qd.m com.airbnb.lottie.a aVar, @qd.m h0 h0Var, int i11, int i12, int i13) {
        androidx.compose.ui.e eVar2;
        h0 h0VarA0 = h0Var.a0(1541656025);
        g0 g0Var2 = (i13 & 2) != 0 ? g0.O : g0Var;
        boolean z18 = (i13 & 4) != 0 ? true : z10;
        boolean z19 = (i13 & 8) != 0 ? true : z11;
        h hVar2 = (i13 & 16) != 0 ? null : hVar;
        float f11 = (i13 & 32) != 0 ? 1.0f : f10;
        int i14 = (i13 & 64) != 0 ? 1 : i10;
        boolean z20 = (i13 & 128) != 0 ? false : z12;
        boolean z21 = (i13 & 256) != 0 ? false : z13;
        boolean z22 = (i13 & 512) != 0 ? false : z14;
        j1 j1Var2 = (i13 & 1024) != 0 ? j1.AUTOMATIC : j1Var;
        boolean z23 = (i13 & 2048) != 0 ? false : z15;
        boolean z24 = (i13 & 4096) != 0 ? false : z16;
        n nVar3 = (i13 & 8192) != 0 ? null : nVar;
        androidx.compose.ui.e eVarI = (i13 & 16384) != 0 ? androidx.compose.ui.e.f31990a.i() : eVar;
        androidx.compose.ui.layout.n nVarI = (i13 & 32768) != 0 ? androidx.compose.ui.layout.n.f34236a.i() : nVar2;
        boolean z25 = (i13 & 65536) != 0 ? true : z17;
        Map<String, ? extends Typeface> map2 = (i13 & 131072) != 0 ? null : map;
        com.airbnb.lottie.a aVar2 = (i13 & 262144) != 0 ? com.airbnb.lottie.a.AUTOMATIC : aVar;
        if (j0.G()) {
            eVar2 = eVarI;
            j0.Q(1541656025, i11, i12, "com.airbnb.lottie.compose.LottieAnimation (LottieAnimation.kt:181)");
        } else {
            eVar2 = eVarI;
        }
        int i15 = i11 >> 3;
        boolean z26 = z18;
        boolean z27 = z19;
        h hVar3 = hVar2;
        int i16 = i14;
        boolean z28 = z23;
        com.airbnb.lottie.compose.f fVarC = com.airbnb.lottie.compose.a.c(kVar, z26, z27, z28, hVar3, f11, i16, null, false, false, h0VarA0, (i15 & 896) | (i15 & org.objectweb.asm.w.Y1) | 8 | ((i12 << 6) & 7168) | (i11 & 57344) | (i11 & org.objectweb.asm.w.f117652d) | (i11 & 3670016), 896);
        g0 g0Var3 = g0Var2;
        boolean z29 = z22;
        h0VarA0.q0(1157296644);
        boolean zM = h0VarA0.M(fVarC);
        Object objR0 = h0VarA0.r0();
        if (zM || objR0 == h0.f30440a.a()) {
            objR0 = new f(fVarC);
            h0VarA0.h0(objR0);
        }
        h0VarA0.F0();
        Function0 function0 = (Function0) objR0;
        int i17 = i11 >> 12;
        int i18 = i12 << 15;
        int i19 = (i17 & 7168) | ((i11 << 3) & 896) | 134217736 | (i17 & 57344) | (i17 & org.objectweb.asm.w.f117652d) | ((i12 << 18) & 3670016) | (29360128 & i18) | (i18 & 1879048192);
        int i20 = i12 >> 15;
        androidx.compose.ui.e eVar3 = eVar2;
        j1 j1Var3 = j1Var2;
        boolean z30 = z20;
        boolean z31 = z21;
        androidx.compose.ui.layout.n nVar4 = nVarI;
        boolean z32 = z25;
        Map<String, ? extends Typeface> map3 = map2;
        com.airbnb.lottie.a aVar3 = aVar2;
        c(kVar, function0, g0Var3, z30, z31, z29, j1Var3, z24, nVar3, eVar3, nVar4, z32, map3, aVar3, h0VarA0, i19, (i20 & 7168) | (i20 & 14) | 512 | (i20 & org.objectweb.asm.w.Y1), 0);
        float f12 = f11;
        if (j0.G()) {
            j0.P();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
            return;
        }
        ((m6) o7VarC0).a(new g(kVar, g0Var3, z26, z27, hVar3, f12, i16, z30, z31, z29, j1Var3, z28, z24, nVar3, eVar3, nVar4, z32, map3, aVar3, i11, i12, i13));
    }

    @JvmOverloads
    @androidx.compose.runtime.q
    @y(applier = "androidx.compose.ui.UiComposable")
    public static final void c(@qd.m com.airbnb.lottie.k kVar, @qd.l Function0<Float> progress, @qd.m g0 g0Var, boolean z10, boolean z11, boolean z12, @qd.m j1 j1Var, boolean z13, @qd.m n nVar, @qd.m androidx.compose.ui.e eVar, @qd.m androidx.compose.ui.layout.n nVar2, boolean z14, @qd.m Map<String, ? extends Typeface> map, @qd.m com.airbnb.lottie.a aVar, @qd.m h0 h0Var, int i10, int i11, int i12) {
        com.airbnb.lottie.a aVar2;
        boolean z15;
        h0 h0Var2;
        Intrinsics.p(progress, "progress");
        h0 h0VarA0 = h0Var.a0(-1070242582);
        g0 g0Var2 = (i12 & 4) != 0 ? g0.O : g0Var;
        boolean z16 = (i12 & 8) != 0 ? false : z10;
        boolean z17 = (i12 & 16) != 0 ? false : z11;
        boolean z18 = (i12 & 32) != 0 ? false : z12;
        j1 j1Var2 = (i12 & 64) != 0 ? j1.AUTOMATIC : j1Var;
        boolean z19 = (i12 & 128) != 0 ? false : z13;
        n nVar3 = (i12 & 256) != 0 ? null : nVar;
        androidx.compose.ui.e eVarI = (i12 & 512) != 0 ? androidx.compose.ui.e.f31990a.i() : eVar;
        androidx.compose.ui.layout.n nVarI = (i12 & 1024) != 0 ? androidx.compose.ui.layout.n.f34236a.i() : nVar2;
        boolean z20 = (i12 & 2048) != 0 ? true : z14;
        Map<String, ? extends Typeface> map2 = (i12 & 4096) != 0 ? null : map;
        com.airbnb.lottie.a aVar3 = (i12 & 8192) != 0 ? com.airbnb.lottie.a.AUTOMATIC : aVar;
        if (j0.G()) {
            aVar2 = aVar3;
            z15 = z18;
            j0.Q(-1070242582, i10, i11, "com.airbnb.lottie.compose.LottieAnimation (LottieAnimation.kt:75)");
        } else {
            aVar2 = aVar3;
            z15 = z18;
        }
        h0VarA0.q0(-492369756);
        Object objR0 = h0VarA0.r0();
        h0.a aVar4 = h0.f30440a;
        if (objR0 == aVar4.a()) {
            objR0 = new w0();
            h0VarA0.h0(objR0);
        }
        h0VarA0.F0();
        w0 w0Var = (w0) objR0;
        h0VarA0.q0(-492369756);
        Object objR02 = h0VarA0.r0();
        if (objR02 == aVar4.a()) {
            objR02 = new Matrix();
            h0VarA0.h0(objR02);
        }
        h0VarA0.F0();
        Matrix matrix = (Matrix) objR02;
        h0VarA0.q0(1157296644);
        boolean zM = h0VarA0.M(kVar);
        Object objR03 = h0VarA0.r0();
        if (zM || objR03 == aVar4.a()) {
            objR03 = t8.l(null, null, 2, null);
            h0VarA0.h0(objR03);
        }
        h0VarA0.F0();
        e5 e5Var = (e5) objR03;
        h0VarA0.q0(185151773);
        if (kVar == null || kVar.d() == 0.0f) {
            boolean z21 = z15;
            g0 g0Var3 = g0Var2;
            boolean z22 = z16;
            boolean z23 = z17;
            androidx.compose.ui.layout.n nVar4 = nVarI;
            j1 j1Var3 = j1Var2;
            boolean z24 = z20;
            boolean z25 = z19;
            androidx.compose.ui.e eVar2 = eVarI;
            com.airbnb.lottie.a aVar5 = aVar2;
            h0VarA0.F0();
            if (j0.G()) {
                j0.P();
            }
            o7 o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                h0Var2 = h0VarA0;
            } else {
                h0Var2 = h0VarA0;
                ((m6) o7VarC0).a(new a(kVar, progress, g0Var3, z22, z23, z21, j1Var3, z25, nVar3, eVar2, nVar4, z24, map2, aVar5, i10, i11, i12));
            }
            c0.b(g0Var3, h0Var2, (i10 >> 6) & 14);
            return;
        }
        h0VarA0.F0();
        float fE = com.airbnb.lottie.utils.j.e();
        g0 g0VarY = u9.y(g0Var2, kVar.b().width() / fE, kVar.b().height() / fE);
        g0 g0Var4 = g0Var2;
        androidx.compose.ui.e eVar3 = eVarI;
        boolean z26 = z15;
        androidx.compose.ui.layout.n nVar5 = nVarI;
        j1 j1Var4 = j1Var2;
        boolean z27 = z20;
        com.airbnb.lottie.a aVar6 = aVar2;
        n nVar6 = nVar3;
        b bVar = new b(kVar, nVar5, eVar3, matrix, w0Var, z26, j1Var4, aVar6, map2, nVar6, z16, z17, z19, z27, progress, e5Var);
        boolean z28 = z16;
        boolean z29 = z17;
        boolean z30 = z19;
        q1.e(g0VarY, bVar, h0VarA0, 0);
        if (j0.G()) {
            j0.P();
        }
        o7 o7VarC02 = h0VarA0.c0();
        if (o7VarC02 == null) {
            return;
        }
        ((m6) o7VarC02).a(new c(kVar, progress, g0Var4, z28, z29, z26, j1Var4, z30, nVar6, eVar3, nVar5, z27, map2, aVar6, i10, i11, i12));
    }

    private static final n d(e5<n> e5Var) {
        return (n) e5Var.getValue();
    }

    private static final void e(e5<n> e5Var, n nVar) {
        e5Var.setValue(nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float f(com.airbnb.lottie.compose.f fVar) {
        return ((Number) fVar.getValue()).floatValue();
    }

    public static final n g(e5 e5Var) {
        return (n) e5Var.getValue();
    }

    public static final void h(e5 e5Var, n nVar) {
        e5Var.setValue(nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long k(long j10, long j11) {
        return w.a((int) (h3.m(j11) * o0.n.t(j10)), (int) (h3.o(j11) * o0.n.m(j10)));
    }
}