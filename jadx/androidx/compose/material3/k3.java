package androidx.compose.material3;

import androidx.compose.material3.k3;
import androidx.compose.material3.qs;
import androidx.compose.runtime.h0;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: BottomSheetScaffold.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\b\u001a\u0087\u0002\u0010\u001f\u001a\u00020\u00022\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0002\b\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\n2\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0014¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u0015\b\u0002\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0014¢\u0006\u0002\b\u00032\u0019\b\u0002\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u000f2\b\b\u0002\u0010\u001c\u001a\u00020\u000f2\u0017\u0010\u001e\u001a\u0013\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a#\u0010$\u001a\u00020\b2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020\u0019H\u0007¢\u0006\u0004\b$\u0010%\u001a9\u0010*\u001a\u00020!2\b\b\u0002\u0010'\u001a\u00020&2\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00160\u00002\b\b\u0002\u0010)\u001a\u00020\u0016H\u0007¢\u0006\u0004\b*\u0010+\u001a\u008a\u0001\u00102\u001a\u00020\u00022\u0006\u0010,\u001a\u00020!2\u0006\u0010-\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\n2\u0006\u00100\u001a\u00020\n2\u0013\u00101\u001a\u000f\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0014¢\u0006\u0002\b\u00032\u001c\u0010\u001e\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0002\b\u0004H\u0003¢\u0006\u0004\b2\u00103\u001as\u00109\u001a\u00020\u00022\u0013\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0014¢\u0006\u0002\b\u00032\u0011\u00104\u001a\r\u0012\u0004\u0012\u00020\u00020\u0014¢\u0006\u0002\b\u00032\u0011\u00105\u001a\r\u0012\u0004\u0012\u00020\u00020\u0014¢\u0006\u0002\b\u00032\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\u00020\u0014¢\u0006\u0002\b\u00032\f\u00107\u001a\b\u0012\u0004\u0012\u0002060\u00142\u0006\u00108\u001a\u00020!H\u0003¢\u0006\u0004\b9\u0010:\u001a\u001b\u0010;\u001a\u00020\u0006*\u00020\u00062\u0006\u0010,\u001a\u00020!H\u0000¢\u0006\u0004\b;\u0010<\u001a\u001b\u0010=\u001a\u00020\u0006*\u00020\u00062\u0006\u0010,\u001a\u00020!H\u0000¢\u0006\u0004\b=\u0010<¨\u0006>"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s0;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "sheetContent", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/material3/r3;", "scaffoldState", "Landroidx/compose/ui/unit/i;", "sheetPeekHeight", "sheetMaxWidth", "Landroidx/compose/ui/graphics/j5;", "sheetShape", "Landroidx/compose/ui/graphics/h2;", "sheetContainerColor", "sheetContentColor", "sheetTonalElevation", "sheetShadowElevation", "Lkotlin/Function0;", "sheetDragHandle", "", "sheetSwipeEnabled", "topBar", "Landroidx/compose/material3/e10;", "snackbarHost", "containerColor", "contentColor", "Landroidx/compose/foundation/layout/g8;", "content", "k", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Landroidx/compose/material3/r3;FFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V", "Landroidx/compose/material3/sx;", "bottomSheetState", "snackbarHostState", "w", "(Landroidx/compose/material3/sx;Landroidx/compose/material3/e10;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/r3;", "Landroidx/compose/material3/ux;", "initialValue", "confirmValueChange", "skipHiddenState", "x", "(Landroidx/compose/material3/ux;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/sx;", "state", "peekHeight", "shape", "tonalElevation", "shadowElevation", "dragHandle", "o", "(Landroidx/compose/material3/sx;FFZLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "body", "bottomSheet", "", "sheetOffset", "sheetState", "l", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/sx;Landroidx/compose/runtime/h0;I)V", "B", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;)Landroidx/compose/ui/g0;", "z", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBottomSheetScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material3/BottomSheetScaffoldKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 9 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 13 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 14 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 15 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,495:1\n113#2:496\n70#3:497\n67#3,9:498\n77#3:537\n79#4,6:507\n86#4,3:522\n89#4,2:531\n93#4:536\n165#4:596\n163#4,7:597\n79#4,6:610\n86#4,3:625\n89#4,2:634\n93#4:639\n171#4:640\n347#5,9:513\n356#5,3:533\n347#5,9:616\n356#5,3:636\n4206#6,6:525\n4206#6,6:628\n1282#7,6:538\n1282#7,6:544\n1282#7,6:550\n1282#7,6:556\n1282#7,3:569\n1285#7,3:573\n1282#7,6:578\n1282#7,6:584\n1282#7,6:590\n1247#7,6:604\n607#8:562\n604#8,6:563\n605#9:572\n75#10:576\n1#11:577\n59#12:641\n90#13:642\n70#13:644\n70#13:647\n61#14:643\n61#14:646\n22#15:645\n22#15:648\n*S KotlinDebug\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material3/BottomSheetScaffoldKt\n*L\n127#1:496\n137#1:497\n137#1:498,9\n137#1:537\n137#1:507,6\n137#1:522,3\n137#1:531,2\n137#1:536\n415#1:596\n415#1:597,7\n415#1:610,6\n415#1:625,3\n415#1:634,2\n415#1:639\n415#1:640\n137#1:513,9\n137#1:533,3\n415#1:616,9\n415#1:636,3\n137#1:525,6\n415#1:628,6\n191#1:538,6\n193#1:544,6\n213#1:550,6\n243#1:556,6\n249#1:569,3\n249#1:573,3\n255#1:578,6\n272#1:584,6\n417#1:590,6\n415#1:604,6\n249#1:562\n249#1:563,6\n249#1:572\n251#1:576\n276#1:641\n276#1:642\n474#1:644\n492#1:647\n474#1:643\n492#1:646\n474#1:645\n492#1:648\n*E\n"})
public final class k3 {

    /* JADX INFO: compiled from: BottomSheetScaffold.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBottomSheetScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material3/BottomSheetScaffoldKt$BottomSheetScaffold$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,495:1\n1282#2,6:496\n*S KotlinDebug\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material3/BottomSheetScaffoldKt$BottomSheetScaffold$1$1\n*L\n145#1:496,6\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r3 f24124a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24125b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.g8, androidx.compose.runtime.h0, Integer, Unit> f24126c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f24127d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f24128e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f24129f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f24130g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ long f24131h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ long f24132i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ float f24133j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ float f24134k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24135l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f24136m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Function3<e10, androidx.compose.runtime.h0, Integer, Unit> f24137n;

        /* JADX INFO: renamed from: androidx.compose.material3.k3$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BottomSheetScaffold.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0185a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function3<androidx.compose.foundation.layout.g8, androidx.compose.runtime.h0, Integer, Unit> f24138a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ float f24139b;

            /* JADX WARN: Multi-variable type inference failed */
            C0185a(Function3<? super androidx.compose.foundation.layout.g8, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, float f10) {
                this.f24138a = function3;
                this.f24139b = f10;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-519581786, i10, -1, "androidx.compose.material3.BottomSheetScaffold.<anonymous>.<anonymous>.<anonymous> (BottomSheetScaffold.kt:142)");
                }
                this.f24138a.r(androidx.compose.foundation.layout.d8.j(0.0f, 0.0f, 0.0f, this.f24139b, 7, null), h0Var, 0);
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

        /* JADX INFO: compiled from: BottomSheetScaffold.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ r3 f24140a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ float f24141b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ float f24142c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f24143d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.graphics.j5 f24144e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ long f24145f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ long f24146g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ float f24147h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ float f24148i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24149j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f24150k;

            /* JADX WARN: Multi-variable type inference failed */
            b(r3 r3Var, float f10, float f11, boolean z10, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f12, float f13, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
                this.f24140a = r3Var;
                this.f24141b = f10;
                this.f24142c = f11;
                this.f24143d = z10;
                this.f24144e = j5Var;
                this.f24145f = j10;
                this.f24146g = j11;
                this.f24147h = f12;
                this.f24148i = f13;
                this.f24149j = function2;
                this.f24150k = function3;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-815624571, i10, -1, "androidx.compose.material3.BottomSheetScaffold.<anonymous>.<anonymous>.<anonymous> (BottomSheetScaffold.kt:147)");
                }
                k3.o(this.f24140a.a(), this.f24141b, this.f24142c, this.f24143d, this.f24144e, this.f24145f, this.f24146g, this.f24147h, this.f24148i, this.f24149j, this.f24150k, h0Var, 0, 0);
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

        /* JADX INFO: compiled from: BottomSheetScaffold.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function3<e10, androidx.compose.runtime.h0, Integer, Unit> f24151a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ r3 f24152b;

            /* JADX WARN: Multi-variable type inference failed */
            c(Function3<? super e10, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, r3 r3Var) {
                this.f24151a = function3;
                this.f24152b = r3Var;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1111667356, i10, -1, "androidx.compose.material3.BottomSheetScaffold.<anonymous>.<anonymous>.<anonymous> (BottomSheetScaffold.kt:143)");
                }
                this.f24151a.r(this.f24152b.b(), h0Var, 0);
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

        /* JADX WARN: Multi-variable type inference failed */
        a(r3 r3Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function3<? super androidx.compose.foundation.layout.g8, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, float f10, float f11, boolean z10, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f12, float f13, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32, Function3<? super e10, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33) {
            this.f24124a = r3Var;
            this.f24125b = function2;
            this.f24126c = function3;
            this.f24127d = f10;
            this.f24128e = f11;
            this.f24129f = z10;
            this.f24130g = j5Var;
            this.f24131h = j10;
            this.f24132i = j11;
            this.f24133j = f12;
            this.f24134k = f13;
            this.f24135l = function22;
            this.f24136m = function32;
            this.f24137n = function33;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float h(r3 r3Var) {
            return r3Var.a().F();
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(999829022, i10, -1, "androidx.compose.material3.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:140)");
            }
            sx sxVarA = this.f24124a.a();
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f24125b;
            androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(-519581786, true, new C0185a(this.f24126c, this.f24127d), h0Var, 54);
            androidx.compose.runtime.internal.g gVarE2 = androidx.compose.runtime.internal.a0.e(-815624571, true, new b(this.f24124a, this.f24127d, this.f24128e, this.f24129f, this.f24130g, this.f24131h, this.f24132i, this.f24133j, this.f24134k, this.f24135l, this.f24136m), h0Var, 54);
            androidx.compose.runtime.internal.g gVarE3 = androidx.compose.runtime.internal.a0.e(-1111667356, true, new c(this.f24137n, this.f24124a), h0Var, 54);
            boolean zM = h0Var.M(this.f24124a);
            final r3 r3Var = this.f24124a;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function0() { // from class: androidx.compose.material3.j3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(k3.a.h(r3Var));
                    }
                };
                h0Var.h0(objR0);
            }
            k3.l(function2, gVarE, gVarE2, gVarE3, (Function0) objR0, sxVarA, h0Var, 3504);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: BottomSheetScaffold.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBottomSheetScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material3/BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,495:1\n150#2,3:496\n34#2,6:499\n153#2:505\n150#2,3:506\n34#2,6:509\n153#2:515\n320#2,8:516\n150#2,3:524\n34#2,6:527\n153#2:533\n150#2,3:534\n34#2,6:537\n153#2:543\n320#2,8:544\n320#2,8:552\n320#2,8:560\n34#2,6:568\n34#2,6:574\n34#2,6:580\n34#2,6:586\n*S KotlinDebug\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material3/BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1\n*L\n424#1:496,3\n424#1:499,6\n424#1:505\n426#1:506,3\n426#1:509,6\n426#1:515\n427#1:516,8\n430#1:524,3\n430#1:527,6\n430#1:533\n432#1:534,3\n432#1:537,6\n432#1:543\n435#1:544,8\n438#1:552,8\n439#1:560,8\n449#1:568,6\n450#1:574,6\n451#1:580,6\n452#1:586,6\n*E\n"})
    static final class b implements androidx.compose.ui.layout.m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ sx f24153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Float> f24154b;

        /* JADX INFO: compiled from: BottomSheetScaffold.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f24155a;

            static {
                int[] iArr = new int[ux.values().length];
                try {
                    iArr[ux.PartiallyExpanded.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ux.Expanded.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ux.Hidden.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f24155a = iArr;
            }
        }

        b(sx sxVar, Function0<Float> function0) {
            this.f24153a = sxVar;
            this.f24154b = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(List list, int i10, List list2, sx sxVar, Function0 function0, int i11, List list3, List list4, int i12, t2.a aVar) {
            Integer numValueOf;
            Integer numValueOf2;
            int iL0;
            Integer numValueOf3 = null;
            if (list.isEmpty()) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(((androidx.compose.ui.layout.t2) list.get(0)).w1());
                int iL = CollectionsKt.L(list);
                if (1 <= iL) {
                    int i13 = 1;
                    while (true) {
                        Integer numValueOf4 = Integer.valueOf(((androidx.compose.ui.layout.t2) list.get(i13)).w1());
                        if (numValueOf4.compareTo(numValueOf) > 0) {
                            numValueOf = numValueOf4;
                        }
                        if (i13 == iL) {
                            break;
                        }
                        i13++;
                    }
                }
            }
            int iMax = Math.max(0, (i10 - (numValueOf != null ? numValueOf.intValue() : 0)) / 2);
            if (list2.isEmpty()) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(((androidx.compose.ui.layout.t2) list2.get(0)).w1());
                int iL2 = CollectionsKt.L(list2);
                if (1 <= iL2) {
                    int i14 = 1;
                    while (true) {
                        Integer numValueOf5 = Integer.valueOf(((androidx.compose.ui.layout.t2) list2.get(i14)).w1());
                        if (numValueOf5.compareTo(numValueOf2) > 0) {
                            numValueOf2 = numValueOf5;
                        }
                        if (i14 == iL2) {
                            break;
                        }
                        i14++;
                    }
                }
            }
            int iIntValue = numValueOf2 != null ? numValueOf2.intValue() : 0;
            if (!list2.isEmpty()) {
                numValueOf3 = Integer.valueOf(((androidx.compose.ui.layout.t2) list2.get(0)).t1());
                int iL3 = CollectionsKt.L(list2);
                if (1 <= iL3) {
                    int i15 = 1;
                    while (true) {
                        Integer numValueOf6 = Integer.valueOf(((androidx.compose.ui.layout.t2) list2.get(i15)).t1());
                        if (numValueOf6.compareTo(numValueOf3) > 0) {
                            numValueOf3 = numValueOf6;
                        }
                        if (i15 == iL3) {
                            break;
                        }
                        i15++;
                    }
                }
            }
            int iIntValue2 = numValueOf3 != null ? numValueOf3.intValue() : 0;
            int i16 = (i10 - iIntValue) / 2;
            int i17 = a.f24155a[sxVar.s().ordinal()];
            if (i17 == 1) {
                iL0 = MathKt.L0(((Number) function0.invoke()).floatValue()) - iIntValue2;
            } else {
                if (i17 != 2 && i17 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                iL0 = i11 - iIntValue2;
            }
            int size = list3.size();
            for (int i18 = 0; i18 < size; i18++) {
                t2.a.e0(aVar, (androidx.compose.ui.layout.t2) list3.get(i18), 0, i12, 0.0f, 4, null);
            }
            int size2 = list4.size();
            for (int i19 = 0; i19 < size2; i19++) {
                t2.a.e0(aVar, (androidx.compose.ui.layout.t2) list4.get(i19), 0, 0, 0.0f, 4, null);
            }
            int size3 = list.size();
            for (int i20 = 0; i20 < size3; i20++) {
                t2.a.e0(aVar, (androidx.compose.ui.layout.t2) list.get(i20), iMax, 0, 0.0f, 4, null);
            }
            int size4 = list2.size();
            for (int i21 = 0; i21 < size4; i21++) {
                t2.a.e0(aVar, (androidx.compose.ui.layout.t2) list2.get(i21), i16, iL0, 0.0f, 4, null);
            }
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.m1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends List<? extends androidx.compose.ui.layout.e1>> list, long j10) {
            Integer numValueOf;
            List<? extends androidx.compose.ui.layout.e1> list2 = list.get(0);
            int i10 = 1;
            List<? extends androidx.compose.ui.layout.e1> list3 = list.get(1);
            List<? extends androidx.compose.ui.layout.e1> list4 = list.get(2);
            List<? extends androidx.compose.ui.layout.e1> list5 = list.get(3);
            final int iP = androidx.compose.ui.unit.c.p(j10);
            final int iO = androidx.compose.ui.unit.c.o(j10);
            long jD = androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 10, null);
            ArrayList arrayList = new ArrayList(list4.size());
            int size = list4.size();
            int iA = 0;
            while (iA < size) {
                ArrayList arrayList2 = arrayList;
                iA = androidx.compose.foundation.lazy.layout.h1.a(list4.get(iA), jD, arrayList2, iA, 1);
                size = size;
                arrayList = arrayList2;
            }
            final ArrayList arrayList3 = arrayList;
            final ArrayList arrayList4 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int iA2 = 0; iA2 < size2; iA2 = androidx.compose.foundation.lazy.layout.h1.a(list2.get(iA2), jD, arrayList4, iA2, 1)) {
            }
            if (arrayList4.isEmpty()) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList4.get(0)).t1());
                int iL = CollectionsKt.L(arrayList4);
                if (1 <= iL) {
                    while (true) {
                        Integer numValueOf2 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList4.get(i10)).t1());
                        if (numValueOf2.compareTo(numValueOf) > 0) {
                            numValueOf = numValueOf2;
                        }
                        if (i10 == iL) {
                            break;
                        }
                        i10++;
                    }
                }
            }
            final int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
            long jD2 = androidx.compose.ui.unit.c.d(jD, 0, 0, 0, iO - iIntValue, 7, null);
            final ArrayList arrayList5 = new ArrayList(list3.size());
            int size3 = list3.size();
            for (int iA3 = 0; iA3 < size3; iA3 = androidx.compose.foundation.lazy.layout.h1.a(list3.get(iA3), jD2, arrayList5, iA3, 1)) {
            }
            final ArrayList arrayList6 = new ArrayList(list5.size());
            int size4 = list5.size();
            for (int iA4 = 0; iA4 < size4; iA4 = androidx.compose.foundation.lazy.layout.h1.a(list5.get(iA4), jD, arrayList6, iA4, 1)) {
            }
            final sx sxVar = this.f24153a;
            final Function0<Float> function0 = this.f24154b;
            return androidx.compose.ui.layout.h1.h8(h1Var, iP, iO, null, new Function1() { // from class: androidx.compose.material3.l3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return k3.b.g(arrayList3, iP, arrayList6, sxVar, function0, iO, arrayList5, arrayList4, iIntValue, (t2.a) obj);
                }
            }, 4, null);
        }
    }

    /* JADX INFO: compiled from: BottomSheetScaffold.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBottomSheetScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material3/BottomSheetScaffoldKt$StandardBottomSheet$3\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,495:1\n87#2:496\n84#2,9:497\n94#2:539\n79#3,6:506\n86#3,3:521\n89#3,2:530\n93#3:538\n347#4,9:512\n356#4:532\n357#4,2:536\n4206#5,6:524\n192#6:533\n195#6:534\n198#6:535\n*S KotlinDebug\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material3/BottomSheetScaffoldKt$StandardBottomSheet$3\n*L\n324#1:496\n324#1:497,9\n324#1:539\n324#1:506,6\n324#1:521,3\n324#1:530,2\n324#1:538\n324#1:512,9\n324#1:532\n324#1:536,2\n324#1:524,6\n333#1:533\n334#1:534\n335#1:535\n*E\n"})
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ sx f24156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24157b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f24158c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.r0 f24159d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f24160e;

        /* JADX INFO: compiled from: BottomSheetScaffold.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nBottomSheetScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material3/BottomSheetScaffoldKt$StandardBottomSheet$3$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,495:1\n1282#2,6:496\n1282#2,6:502\n70#3:508\n67#3,9:509\n77#3:548\n79#4,6:518\n86#4,3:533\n89#4,2:542\n93#4:547\n347#5,9:524\n356#5,3:544\n4206#6,6:536\n*S KotlinDebug\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material3/BottomSheetScaffoldKt$StandardBottomSheet$3$1$1\n*L\n339#1:496,6\n354#1:502,6\n337#1:508\n337#1:509,9\n337#1:548\n337#1:518,6\n337#1:533,3\n337#1:542,2\n337#1:547\n337#1:524,9\n337#1:544,3\n337#1:536,6\n*E\n"})
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ sx f24161a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.r0 f24162b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f24163c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f24164d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f24165e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f24166f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24167g;

            /* JADX INFO: renamed from: androidx.compose.material3.k3$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BottomSheetScaffold.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.BottomSheetScaffoldKt$StandardBottomSheet$3$1$1$1$1$1", f = "BottomSheetScaffold.kt", i = {}, l = {344, 346}, m = "invokeSuspend", n = {}, s = {})
            static final class C0186a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f24168a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ sx f24169b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0186a(sx sxVar, Continuation<? super C0186a> continuation) {
                    super(2, continuation);
                    this.f24169b = sxVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0186a(this.f24169b, continuation);
                }

                /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
                
                    if (r5.B(r4) == r0) goto L17;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:16:0x0037, code lost:
                
                    if (r5.E(r4) == r0) goto L17;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
                
                    return r0;
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f24168a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        if (this.f24169b.y()) {
                            sx sxVar = this.f24169b;
                            this.f24168a = 2;
                        } else {
                            sx sxVar2 = this.f24169b;
                            this.f24168a = 1;
                        }
                    } else {
                        if (i10 != 1 && i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    return Unit.f107790a;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((C0186a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: compiled from: BottomSheetScaffold.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.BottomSheetScaffoldKt$StandardBottomSheet$3$1$1$1$1$2", f = "BottomSheetScaffold.kt", i = {}, l = {350}, m = "invokeSuspend", n = {}, s = {})
            static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f24170a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ sx f24171b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(sx sxVar, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f24171b = sxVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f24171b, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f24170a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        sx sxVar = this.f24171b;
                        this.f24170a = 1;
                        if (sxVar.o(this) == coroutineSingletons) {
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
                    return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.material3.k3$c$a$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BottomSheetScaffold.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.BottomSheetScaffoldKt$StandardBottomSheet$3$1$1$1$1$3", f = "BottomSheetScaffold.kt", i = {}, l = {351}, m = "invokeSuspend", n = {}, s = {})
            static final class C0187c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f24172a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ sx f24173b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0187c(sx sxVar, Continuation<? super C0187c> continuation) {
                    super(2, continuation);
                    this.f24173b = sxVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0187c(this.f24173b, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f24172a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        sx sxVar = this.f24173b;
                        this.f24172a = 1;
                        if (sxVar.L(this) == coroutineSingletons) {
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
                    return ((C0187c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: compiled from: BottomSheetScaffold.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.BottomSheetScaffoldKt$StandardBottomSheet$3$1$1$2$1$1$1$1", f = "BottomSheetScaffold.kt", i = {}, l = {370}, m = "invokeSuspend", n = {}, s = {})
            static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f24174a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ sx f24175b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                d(sx sxVar, Continuation<? super d> continuation) {
                    super(2, continuation);
                    this.f24175b = sxVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new d(this.f24175b, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f24174a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        sx sxVar = this.f24175b;
                        this.f24174a = 1;
                        if (sxVar.o(this) == coroutineSingletons) {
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
                    return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: compiled from: BottomSheetScaffold.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.BottomSheetScaffoldKt$StandardBottomSheet$3$1$1$2$1$1$2$1", f = "BottomSheetScaffold.kt", i = {}, l = {381}, m = "invokeSuspend", n = {}, s = {})
            static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f24176a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ sx f24177b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                e(sx sxVar, Continuation<? super e> continuation) {
                    super(2, continuation);
                    this.f24177b = sxVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new e(this.f24177b, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f24176a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        sx sxVar = this.f24177b;
                        this.f24176a = 1;
                        if (sxVar.E(this) == coroutineSingletons) {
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
                    return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: compiled from: BottomSheetScaffold.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.BottomSheetScaffoldKt$StandardBottomSheet$3$1$1$2$1$1$3$1", f = "BottomSheetScaffold.kt", i = {}, l = {388}, m = "invokeSuspend", n = {}, s = {})
            static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f24178a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ sx f24179b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                f(sx sxVar, Continuation<? super f> continuation) {
                    super(2, continuation);
                    this.f24179b = sxVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new f(this.f24179b, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f24178a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        sx sxVar = this.f24179b;
                        this.f24178a = 1;
                        if (sxVar.B(this) == coroutineSingletons) {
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
                    return ((f) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: compiled from: BottomSheetScaffold.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public /* synthetic */ class g {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f24180a;

                static {
                    int[] iArr = new int[ux.values().length];
                    try {
                        iArr[ux.Expanded.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[ux.PartiallyExpanded.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f24180a = iArr;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(sx sxVar, kotlinx.coroutines.r0 r0Var, boolean z10, String str, String str2, String str3, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
                this.f24161a = sxVar;
                this.f24162b = r0Var;
                this.f24163c = z10;
                this.f24164d = str;
                this.f24165e = str2;
                this.f24166f = str3;
                this.f24167g = function2;
            }

            public static /* synthetic */ boolean h(kotlinx.coroutines.r0 r0Var, sx sxVar) {
                z(r0Var, sxVar);
                return true;
            }

            public static /* synthetic */ boolean i(kotlinx.coroutines.r0 r0Var, sx sxVar) {
                q(r0Var, sxVar);
                return true;
            }

            public static /* synthetic */ boolean j(kotlinx.coroutines.r0 r0Var, sx sxVar) {
                w(r0Var, sxVar);
                return true;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit n(sx sxVar, kotlinx.coroutines.r0 r0Var) {
                int i10 = g.f24180a[sxVar.s().ordinal()];
                if (i10 == 1) {
                    kotlinx.coroutines.k.f(r0Var, null, null, new C0186a(sxVar, null), 3, null);
                } else if (i10 != 2) {
                    kotlinx.coroutines.k.f(r0Var, null, null, new C0187c(sxVar, null), 3, null);
                } else {
                    kotlinx.coroutines.k.f(r0Var, null, null, new b(sxVar, null), 3, null);
                }
                return Unit.f107790a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit o(final sx sxVar, boolean z10, String str, String str2, String str3, final kotlinx.coroutines.r0 r0Var, androidx.compose.ui.semantics.k0 k0Var) {
                if (sxVar.q().u().m() > 1 && z10) {
                    ux uxVarS = sxVar.s();
                    ux uxVar = ux.PartiallyExpanded;
                    if (uxVarS == uxVar) {
                        if (sxVar.q().x().invoke(ux.Expanded).booleanValue()) {
                            androidx.compose.ui.semantics.h0.r(k0Var, str, new Function0() { // from class: androidx.compose.material3.m3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    k3.c.a.i(r0Var, sxVar);
                                    return Boolean.TRUE;
                                }
                            });
                        }
                    } else if (sxVar.q().x().invoke(uxVar).booleanValue()) {
                        androidx.compose.ui.semantics.h0.g(k0Var, str2, new Function0() { // from class: androidx.compose.material3.n3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                k3.c.a.j(r0Var, sxVar);
                                return Boolean.TRUE;
                            }
                        });
                    }
                    if (!sxVar.y()) {
                        androidx.compose.ui.semantics.h0.o(k0Var, str3, new Function0() { // from class: androidx.compose.material3.o3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                k3.c.a.h(r0Var, sxVar);
                                return Boolean.TRUE;
                            }
                        });
                    }
                }
                return Unit.f107790a;
            }

            private static final boolean q(kotlinx.coroutines.r0 r0Var, sx sxVar) {
                kotlinx.coroutines.k.f(r0Var, null, null, new d(sxVar, null), 3, null);
                return true;
            }

            private static final boolean w(kotlinx.coroutines.r0 r0Var, sx sxVar) {
                kotlinx.coroutines.k.f(r0Var, null, null, new e(sxVar, null), 3, null);
                return true;
            }

            private static final boolean z(kotlinx.coroutines.r0 r0Var, sx sxVar) {
                kotlinx.coroutines.k.f(r0Var, null, null, new f(sxVar, null), 3, null);
                return true;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                l(h0Var, num.intValue());
                return Unit.f107790a;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void l(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-511691176, i10, -1, "androidx.compose.material3.StandardBottomSheet.<anonymous>.<anonymous>.<anonymous> (BottomSheetScaffold.kt:336)");
                }
                g0.a aVar = androidx.compose.ui.g0.O;
                boolean zM = h0Var.M(this.f24161a) | h0Var.t0(this.f24162b);
                final sx sxVar = this.f24161a;
                final kotlinx.coroutines.r0 r0Var = this.f24162b;
                Object objR0 = h0Var.r0();
                if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new Function0() { // from class: androidx.compose.material3.p3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return k3.c.a.n(sxVar, r0Var);
                        }
                    };
                    h0Var.h0(objR0);
                }
                androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.a2.q(aVar, false, null, null, (Function0) objR0, 7, null);
                boolean zM2 = h0Var.M(this.f24161a) | h0Var.P(this.f24163c) | h0Var.M(this.f24164d) | h0Var.t0(this.f24162b) | h0Var.M(this.f24165e) | h0Var.M(this.f24166f);
                final sx sxVar2 = this.f24161a;
                final boolean z10 = this.f24163c;
                final String str = this.f24164d;
                final String str2 = this.f24165e;
                final String str3 = this.f24166f;
                final kotlinx.coroutines.r0 r0Var2 = this.f24162b;
                Object objR02 = h0Var.r0();
                if (zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                    Function1 function1 = new Function1() { // from class: androidx.compose.material3.q3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return k3.c.a.o(sxVar2, z10, str, str2, str3, r0Var2, (androidx.compose.ui.semantics.k0) obj);
                        }
                    };
                    h0Var.h0(function1);
                    objR02 = function1;
                }
                androidx.compose.ui.g0 g0VarE = androidx.compose.ui.semantics.y.e(g0VarQ, true, (Function1) objR02);
                Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f24167g;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarE);
                g.a aVar2 = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
                if (h0Var.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var.A();
                if (h0Var.Y()) {
                    h0Var.z0(function0B);
                } else {
                    h0Var.v();
                }
                Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarK, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar2, h0Var, g0VarN, 0))) {
                    androidx.compose.runtime.j0.P();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        c(sx sxVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, kotlinx.coroutines.r0 r0Var, boolean z10) {
            this.f24156a = sxVar;
            this.f24157b = function2;
            this.f24158c = function3;
            this.f24159d = r0Var;
            this.f24160e = z10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1508311921, i10, -1, "androidx.compose.material3.StandardBottomSheet.<anonymous> (BottomSheetScaffold.kt:323)");
            }
            androidx.compose.ui.g0 g0VarZ = k3.z(androidx.compose.foundation.layout.u9.h(androidx.compose.ui.g0.O, 0.0f, 1, null), this.f24156a);
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f24157b;
            Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f24158c;
            sx sxVar = this.f24156a;
            kotlinx.coroutines.r0 r0Var = this.f24159d;
            boolean z10 = this.f24160e;
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.y(), androidx.compose.ui.e.f31990a.u(), h0Var, 0);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarZ);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarB, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
            androidx.compose.foundation.layout.u0 u0Var = androidx.compose.foundation.layout.u0.f10483a;
            if (function2 != null) {
                h0Var.N(-1044068159);
                jx.g(u0Var, androidx.compose.runtime.internal.a0.e(-511691176, true, new a(sxVar, r0Var, z10, androidx.compose.material3.internal.m3.b(qs.b.f26521d, h0Var, 0), androidx.compose.material3.internal.m3.b(qs.b.f26515a, h0Var, 0), androidx.compose.material3.internal.m3.b(qs.b.f26517b, h0Var, 0), function2), h0Var, 54), h0Var, 54);
                h0Var.J();
            } else {
                h0Var.N(-1040260677);
                h0Var.J();
            }
            if (androidx.compose.foundation.contextmenu.e0.a(6, function3, u0Var, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: BottomSheetScaffold.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.BottomSheetScaffoldKt$StandardBottomSheet$nestedScroll$1$1$1", f = "BottomSheetScaffold.kt", i = {}, l = {259}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ sx f24182b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f24183c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(sx sxVar, float f10, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f24182b = sxVar;
            this.f24183c = f10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f24182b, this.f24183c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f24181a;
            if (i10 == 0) {
                ResultKt.n(obj);
                sx sxVar = this.f24182b;
                float f10 = this.f24183c;
                this.f24181a = 1;
                if (sxVar.K(f10, this) == coroutineSingletons) {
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
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: BottomSheetScaffold.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24184a;

        static {
            int[] iArr = new int[ux.values().length];
            try {
                iArr[ux.Hidden.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ux.PartiallyExpanded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ux.Expanded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f24184a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(sx sxVar, androidx.compose.ui.graphics.j3 j3Var) {
        float fC = sxVar.q().C();
        float fE = sxVar.q().u().e();
        float f10 = fC < fE ? fE - fC : 0.0f;
        j3Var.D(f10 > 0.0f ? 1 / ((Float.intBitsToFloat((int) (j3Var.e() & 4294967295L)) + f10) / Float.intBitsToFloat((int) (j3Var.e() & 4294967295L))) : 1.0f);
        j3Var.D2(androidx.compose.ui.graphics.t5.a(0.5f, 0.0f));
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.ui.g0 B(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final sx sxVar) {
        return androidx.compose.ui.graphics.i3.c(g0Var, new Function1() { // from class: androidx.compose.material3.e3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return k3.C(sxVar, (androidx.compose.ui.graphics.j3) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(sx sxVar, androidx.compose.ui.graphics.j3 j3Var) {
        float fC = sxVar.q().C();
        float fE = sxVar.q().u().e();
        float f10 = fC < fE ? fE - fC : 0.0f;
        j3Var.D(f10 > 0.0f ? (Float.intBitsToFloat((int) (j3Var.e() & 4294967295L)) + f10) / Float.intBitsToFloat((int) (4294967295L & j3Var.e())) : 1.0f);
        j3Var.D2(androidx.compose.ui.graphics.t5.a(0.5f, 0.0f));
        return Unit.f107790a;
    }

    public static /* synthetic */ boolean g(ux uxVar) {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:287:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0121  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][_][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k(@qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.ui.g0 g0Var, @qd.m r3 r3Var, float f10, float f11, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f12, float f13, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, boolean z10, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function3<? super e10, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32, long j12, long j13, @qd.l final Function3<? super androidx.compose.foundation.layout.g8, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        r3 r3Var2;
        int i14;
        int i15;
        float fL;
        androidx.compose.ui.graphics.j5 j5VarH;
        long jF;
        long jG;
        int i16;
        float f14;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final long j14;
        final androidx.compose.ui.g0 g0Var2;
        final boolean z11;
        final Function3<? super e10, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        final long j15;
        final long j16;
        androidx.compose.runtime.h0 h0Var2;
        final float f15;
        final long j17;
        final r3 r3Var3;
        final float f16;
        final float f17;
        final float f18;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        androidx.compose.runtime.o7 o7VarC0;
        r3 r3VarW;
        float fM;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2B;
        boolean z12;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        Function3<? super e10, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3C;
        androidx.compose.ui.g0 g0Var3;
        float f19;
        long jM0;
        androidx.compose.ui.g0 g0Var4;
        long j18;
        float f20;
        long jG2;
        int i27;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(920075480);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.t0(function3) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        int i28 = i12 & 2;
        if (i28 != 0) {
            i13 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i13 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i12 & 4) == 0) {
                    r3Var2 = r3Var;
                    int i29 = h0VarA0.M(r3Var2) ? 256 : 128;
                    i13 |= i29;
                } else {
                    r3Var2 = r3Var;
                }
                i13 |= i29;
            } else {
                r3Var2 = r3Var;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    i13 |= h0VarA0.R(f10) ? 2048 : 1024;
                }
                i15 = i12 & 16;
                int i30 = 8192;
                if (i15 != 0) {
                    i13 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        fL = f11;
                        i13 |= h0VarA0.R(fL) ? 16384 : 8192;
                    }
                    if ((i10 & n.c.f61245m) != 0) {
                        j5VarH = j5Var;
                        i13 |= ((i12 & 32) == 0 && h0VarA0.M(j5VarH)) ? 131072 : 65536;
                    } else {
                        j5VarH = j5Var;
                    }
                    if ((i10 & 1572864) != 0) {
                        jF = j10;
                        i13 |= ((i12 & 64) == 0 && h0VarA0.U(jF)) ? 1048576 : 524288;
                    } else {
                        jF = j10;
                    }
                    if ((i10 & 12582912) != 0) {
                        jG = j11;
                        i13 |= ((i12 & 128) == 0 && h0VarA0.U(jG)) ? 8388608 : 4194304;
                    } else {
                        jG = j11;
                    }
                    i16 = i12 & 256;
                    if (i16 == 0) {
                        i13 |= 100663296;
                        f14 = f12;
                    } else {
                        f14 = f12;
                        if ((i10 & 100663296) == 0) {
                            i13 |= h0VarA0.R(f14) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                    }
                    i17 = i12 & 512;
                    if (i17 == 0) {
                        i13 |= 805306368;
                    } else if ((i10 & 805306368) == 0) {
                        i13 |= h0VarA0.R(f13) ? 536870912 : 268435456;
                    }
                    i18 = i12 & 1024;
                    if (i18 == 0) {
                        i20 = i11 | 6;
                        i19 = i18;
                    } else if ((i11 & 6) == 0) {
                        i19 = i18;
                        i20 = i11 | (h0VarA0.t0(function2) ? 4 : 2);
                    } else {
                        i19 = i18;
                        i20 = i11;
                    }
                    i21 = i12 & 2048;
                    if (i21 == 0) {
                        i20 |= 48;
                        i22 = i21;
                    } else if ((i11 & 48) == 0) {
                        i22 = i21;
                        i20 |= h0VarA0.P(z10) ? 32 : 16;
                    } else {
                        i22 = i21;
                    }
                    int i31 = i20;
                    i23 = i12 & 4096;
                    if (i23 == 0) {
                        i24 = i31 | androidx.media3.exoplayer.i5.R0;
                    } else {
                        int i32 = i31;
                        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                            i32 |= h0VarA0.t0(function22) ? 256 : 128;
                        }
                        i24 = i32;
                    }
                    i25 = i12 & 8192;
                    if (i25 != 0) {
                        i26 = i24;
                        if ((i11 & 3072) == 0) {
                            i26 |= h0VarA0.t0(function32) ? 2048 : 1024;
                        }
                        if ((i11 & 24576) == 0) {
                            if ((i12 & 16384) == 0 && h0VarA0.U(j12)) {
                                i30 = 16384;
                            }
                            i26 |= i30;
                        }
                        if ((i11 & n.c.f61245m) == 0) {
                            i26 |= ((i12 & 32768) == 0 && h0VarA0.U(j13)) ? 131072 : 65536;
                        }
                        if ((i12 & 65536) != 0) {
                            i26 |= 1572864;
                        } else if ((i11 & 1572864) == 0) {
                            i26 |= h0VarA0.t0(function33) ? 1048576 : 524288;
                        }
                        if (h0VarA0.r(((306783379 & i13) == 306783378 && (i26 & 599187) == 599186) ? false : true, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i28 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                if ((i12 & 4) != 0) {
                                    r3VarW = w(null, null, h0VarA0, 0, 3);
                                    i13 &= -897;
                                } else {
                                    r3VarW = r3Var2;
                                }
                                fM = i14 != 0 ? y2.f29020a.m() : f10;
                                if (i15 != 0) {
                                    fL = y2.f29020a.l();
                                }
                                if ((i12 & 32) != 0) {
                                    j5VarH = y2.f29020a.h(h0VarA0, 6);
                                    i13 &= -458753;
                                }
                                if ((i12 & 64) != 0) {
                                    jF = y2.f29020a.f(h0VarA0, 6);
                                    i13 &= -3670017;
                                }
                                if ((i12 & 128) != 0) {
                                    jG = r6.g(jF, h0VarA0, (i13 >> 18) & 14);
                                    i13 = (-29360129) & i13;
                                }
                                if (i16 != 0) {
                                    f14 = 0;
                                }
                                float fG = i17 != 0 ? y2.f29020a.g() : f13;
                                function2B = i19 != 0 ? t6.f27459a.b() : function2;
                                z12 = i22 != 0 ? true : z10;
                                function25 = i23 != 0 ? null : function22;
                                function3C = i25 != 0 ? t6.f27459a.c() : function32;
                                if ((i12 & 16384) != 0) {
                                    g0Var3 = g0Var5;
                                    i26 &= -57345;
                                    f19 = fG;
                                    jM0 = qj.f26453a.a(h0VarA0, 6).M0();
                                } else {
                                    g0Var3 = g0Var5;
                                    f19 = fG;
                                    jM0 = j12;
                                }
                                if ((i12 & 32768) != 0) {
                                    jG2 = r6.g(jM0, h0VarA0, (i26 >> 12) & 14);
                                    i27 = i26 & (-458753);
                                    long j19 = jM0;
                                    f20 = f19;
                                    g0Var4 = g0Var3;
                                    j18 = j19;
                                } else {
                                    long j20 = jM0;
                                    g0Var4 = g0Var3;
                                    j18 = j20;
                                    f20 = f19;
                                    jG2 = j13;
                                    i27 = i26;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i12 & 4) != 0) {
                                    i13 &= -897;
                                }
                                if ((i12 & 32) != 0) {
                                    i13 &= -458753;
                                }
                                if ((i12 & 64) != 0) {
                                    i13 &= -3670017;
                                }
                                if ((i12 & 128) != 0) {
                                    i13 &= -29360129;
                                }
                                if ((i12 & 16384) != 0) {
                                    i26 &= -57345;
                                }
                                if ((i12 & 32768) != 0) {
                                    i26 &= -458753;
                                }
                                g0Var4 = g0Var;
                                f20 = f13;
                                function2B = function2;
                                z12 = z10;
                                function25 = function22;
                                function3C = function32;
                                j18 = j12;
                                jG2 = j13;
                                r3VarW = r3Var2;
                                i27 = i26;
                                fM = f10;
                            }
                            h0VarA0.i0();
                            float f21 = f20;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(920075480, i13, i27, "androidx.compose.material3.BottomSheetScaffold (BottomSheetScaffold.kt:135)");
                            }
                            long j21 = j18;
                            androidx.compose.ui.g0 g0VarD = androidx.compose.foundation.y.d(androidx.compose.foundation.layout.u9.f(g0Var4, 0.0f, 1, null), j21, null, 2, null);
                            androidx.compose.ui.g0 g0Var6 = g0Var4;
                            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarD);
                            g.a aVar = androidx.compose.ui.node.g.S;
                            long j22 = jG;
                            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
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
                            Function2 function2A = androidx.compose.material.n.a(aVar, h0VarA0, f1VarK, h0VarA0, z0VarU);
                            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                            }
                            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
                            androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(jG2)), androidx.compose.runtime.internal.a0.e(999829022, true, new a(r3VarW, function25, function33, fM, fL, z12, j5VarH, jF, j22, f14, f21, function2B, function3, function3C), h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
                            h0VarA0.y();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            h0Var2 = h0VarA0;
                            r3Var3 = r3VarW;
                            f17 = fM;
                            function23 = function2B;
                            z11 = z12;
                            function34 = function3C;
                            g0Var2 = g0Var6;
                            j16 = jG2;
                            j15 = j21;
                            long j23 = jF;
                            f18 = f21;
                            f16 = f14;
                            function24 = function25;
                            f15 = fL;
                            j5Var2 = j5VarH;
                            j17 = j23;
                            j14 = j22;
                        } else {
                            h0VarA0.E();
                            j5Var2 = j5VarH;
                            j14 = jG;
                            g0Var2 = g0Var;
                            z11 = z10;
                            function34 = function32;
                            j15 = j12;
                            j16 = j13;
                            h0Var2 = h0VarA0;
                            f15 = fL;
                            j17 = jF;
                            r3Var3 = r3Var2;
                            f16 = f14;
                            f17 = f10;
                            f18 = f13;
                            function23 = function2;
                            function24 = function22;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.g3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return k3.n(function3, g0Var2, r3Var3, f17, f15, j5Var2, j17, j14, f16, f18, function23, z11, function24, function34, j15, j16, function33, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i26 = i24 | 3072;
                    if ((i11 & 24576) == 0) {
                    }
                    if ((i11 & n.c.f61245m) == 0) {
                    }
                    if ((i12 & 65536) != 0) {
                    }
                    if (h0VarA0.r(((306783379 & i13) == 306783378 && (i26 & 599187) == 599186) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                fL = f11;
                if ((i10 & n.c.f61245m) != 0) {
                }
                if ((i10 & 1572864) != 0) {
                }
                if ((i10 & 12582912) != 0) {
                }
                i16 = i12 & 256;
                if (i16 == 0) {
                }
                i17 = i12 & 512;
                if (i17 == 0) {
                }
                i18 = i12 & 1024;
                if (i18 == 0) {
                }
                i21 = i12 & 2048;
                if (i21 == 0) {
                }
                int i312 = i20;
                i23 = i12 & 4096;
                if (i23 == 0) {
                }
                i25 = i12 & 8192;
                if (i25 != 0) {
                }
                if ((i11 & 24576) == 0) {
                }
                if ((i11 & n.c.f61245m) == 0) {
                }
                if ((i12 & 65536) != 0) {
                }
                if (h0VarA0.r(((306783379 & i13) == 306783378 && (i26 & 599187) == 599186) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            i15 = i12 & 16;
            int i302 = 8192;
            if (i15 != 0) {
            }
            fL = f11;
            if ((i10 & n.c.f61245m) != 0) {
            }
            if ((i10 & 1572864) != 0) {
            }
            if ((i10 & 12582912) != 0) {
            }
            i16 = i12 & 256;
            if (i16 == 0) {
            }
            i17 = i12 & 512;
            if (i17 == 0) {
            }
            i18 = i12 & 1024;
            if (i18 == 0) {
            }
            i21 = i12 & 2048;
            if (i21 == 0) {
            }
            int i3122 = i20;
            i23 = i12 & 4096;
            if (i23 == 0) {
            }
            i25 = i12 & 8192;
            if (i25 != 0) {
            }
            if ((i11 & 24576) == 0) {
            }
            if ((i11 & n.c.f61245m) == 0) {
            }
            if ((i12 & 65536) != 0) {
            }
            if (h0VarA0.r(((306783379 & i13) == 306783378 && (i26 & 599187) == 599186) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        i15 = i12 & 16;
        int i3022 = 8192;
        if (i15 != 0) {
        }
        fL = f11;
        if ((i10 & n.c.f61245m) != 0) {
        }
        if ((i10 & 1572864) != 0) {
        }
        if ((i10 & 12582912) != 0) {
        }
        i16 = i12 & 256;
        if (i16 == 0) {
        }
        i17 = i12 & 512;
        if (i17 == 0) {
        }
        i18 = i12 & 1024;
        if (i18 == 0) {
        }
        i21 = i12 & 2048;
        if (i21 == 0) {
        }
        int i31222 = i20;
        i23 = i12 & 4096;
        if (i23 == 0) {
        }
        i25 = i12 & 8192;
        if (i25 != 0) {
        }
        if ((i11 & 24576) == 0) {
        }
        if ((i11 & n.c.f61245m) == 0) {
        }
        if ((i12 & 65536) != 0) {
        }
        if (h0VarA0.r(((306783379 & i13) == 306783378 && (i26 & 599187) == 599186) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][_][_][_]]")
    @androidx.compose.runtime.q
    public static final void l(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, final Function0<Float> function0, final sx sxVar, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1217723575);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function22) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(function23) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.t0(function24) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.t0(function0) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.M(sxVar) ? 131072 : 65536;
        }
        if (h0VarA0.r((74899 & i11) != 74898, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1217723575, i11, -1, "androidx.compose.material3.BottomSheetScaffoldLayout (BottomSheetScaffold.kt:413)");
            }
            List listQ = CollectionsKt.Q(function2 == null ? t6.f27459a.a() : function2, function22, function23, function24);
            boolean z10 = ((458752 & i11) == 131072) | ((57344 & i11) == 16384);
            Object objR0 = h0VarA0.r0();
            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new b(sxVar, function0);
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.layout.m1 m1Var = (androidx.compose.ui.layout.m1) objR0;
            g0.a aVar = androidx.compose.ui.g0.O;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2E = androidx.compose.ui.layout.s0.e(listQ);
            boolean zM = h0VarA0.M(m1Var);
            Object objR02 = h0VarA0.r0();
            if (zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new androidx.compose.ui.layout.n1(m1Var);
                h0VarA0.h0(objR02);
            }
            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR02;
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, aVar);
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
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0VarA0, f1Var, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            ((androidx.compose.runtime.internal.z) function2E).invoke(h0VarA0, androidx.compose.material.j.a(aVar2, h0VarA0, g0VarN, 0));
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.i3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k3.m(function2, function22, function23, function24, function0, sxVar, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function0 function0, sx sxVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        l(function2, function22, function23, function24, function0, sxVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Function3 function3, androidx.compose.ui.g0 g0Var, r3 r3Var, float f10, float f11, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f12, float f13, Function2 function2, boolean z10, Function2 function22, Function3 function32, long j12, long j13, Function3 function33, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        k(function3, g0Var, r3Var, f10, f11, j5Var, j10, j11, f12, f13, function2, z10, function22, function32, j12, j13, function33, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void o(final sx sxVar, final float f10, final float f11, final boolean z10, final androidx.compose.ui.graphics.j5 j5Var, final long j10, final long j11, final float f12, final float f13, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        int i13;
        androidx.compose.runtime.h0 h0Var2;
        kotlinx.coroutines.r0 r0Var;
        h0.a aVar;
        Object obj;
        androidx.compose.ui.g0 g0VarB;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2108849428);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(sxVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.R(f10) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.R(f11) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.P(z10) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= h0VarA0.M(j5Var) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i12 |= h0VarA0.U(j10) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i12 |= h0VarA0.U(j11) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= h0VarA0.R(f12) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= h0VarA0.R(f13) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((805306368 & i10) == 0) {
            i12 |= h0VarA0.t0(function2) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (h0VarA0.t0(function3) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if (h0VarA0.r(((i12 & 306783379) == 306783378 && (i13 & 3) == 2) ? false : true, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-2108849428, i12, i13, "androidx.compose.material3.StandardBottomSheet (BottomSheetScaffold.kt:235)");
            }
            c0.h1 h1Var = c0.h1.DefaultSpatial;
            final androidx.compose.animation.core.z0 z0VarB = jm.b(h1Var, h0VarA0, 6);
            final androidx.compose.animation.core.z0 z0VarB2 = jm.b(h1Var, h0VarA0, 6);
            final androidx.compose.animation.core.z0 z0VarB3 = jm.b(c0.h1.FastEffects, h0VarA0, 6);
            int i14 = i12 & 14;
            boolean zT0 = (i14 == 4) | h0VarA0.t0(z0VarB2) | h0VarA0.t0(z0VarB3) | h0VarA0.t0(z0VarB);
            Object objR0 = h0VarA0.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function0() { // from class: androidx.compose.material3.a3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return k3.t(sxVar, z0VarB2, z0VarB3, z0VarB);
                    }
                };
                h0VarA0.h0(objR0);
            }
            androidx.compose.runtime.y1.m((Function0) objR0, h0VarA0, 0);
            Object objR02 = h0VarA0.r0();
            h0.a aVar2 = androidx.compose.runtime.h0.f30440a;
            if (objR02 == aVar2.a()) {
                objR02 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                h0VarA0.h0(objR02);
            }
            final kotlinx.coroutines.r0 r0Var2 = (kotlinx.coroutines.r0) objR02;
            androidx.compose.foundation.gestures.u3 u3Var = androidx.compose.foundation.gestures.u3.Vertical;
            final float fVa = ((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(f10);
            if (z10) {
                h0VarA0.N(2049456610);
                g0.a aVar3 = androidx.compose.ui.g0.O;
                boolean zM = h0VarA0.M(sxVar.q());
                aVar = aVar2;
                Object objR03 = h0VarA0.r0();
                if (zM || objR03 == aVar.a()) {
                    objR03 = jx.f(sxVar, u3Var, new Function1() { // from class: androidx.compose.material3.b3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return k3.p(r0Var2, sxVar, ((Float) obj2).floatValue());
                        }
                    });
                    h0VarA0.h0(objR03);
                }
                r0Var = r0Var2;
                obj = null;
                g0VarB = androidx.compose.ui.input.nestedscroll.d.b(aVar3, (androidx.compose.ui.input.nestedscroll.a) objR03, null, 2, null);
                h0VarA0.J();
            } else {
                r0Var = r0Var2;
                aVar = aVar2;
                obj = null;
                h0VarA0.N(2049851798);
                h0VarA0.J();
                g0VarB = androidx.compose.ui.g0.O;
            }
            int i15 = i12;
            androidx.compose.ui.g0 g0VarW3 = androidx.compose.foundation.layout.u9.n(androidx.compose.foundation.layout.u9.h(androidx.compose.foundation.layout.u9.D(androidx.compose.ui.g0.O, 0.0f, f11, 1, obj), 0.0f, 1, obj), f10, 0.0f, 2, obj).w3(g0VarB);
            androidx.compose.material3.internal.a0<ux> a0VarQ = sxVar.q();
            boolean zR = h0VarA0.R(fVa) | (i14 == 4);
            Object objR04 = h0VarA0.r0();
            if (zR || objR04 == aVar.a()) {
                objR04 = new Function2() { // from class: androidx.compose.material3.c3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return k3.q(sxVar, fVa, (androidx.compose.ui.unit.v) obj2, (androidx.compose.ui.unit.c) obj3);
                    }
                };
                h0VarA0.h0(objR04);
            }
            int i16 = i15 >> 9;
            h0Var2 = h0VarA0;
            t10.c(B(androidx.compose.material3.internal.s.e(androidx.compose.material3.internal.s.h(g0VarW3, a0VarQ, u3Var, (Function2) objR04), sxVar.q(), u3Var, z10, false, null, 24, null), sxVar), j5Var, j10, j11, f12, f13, null, androidx.compose.runtime.internal.a0.e(1508311921, true, new c(sxVar, function2, function3, r0Var, z10), h0VarA0, 54), h0Var2, (i16 & org.objectweb.asm.w.Y1) | 12582912 | (i16 & 896) | (i16 & 7168) | (57344 & i16) | (i16 & org.objectweb.asm.w.f117652d), 64);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.d3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return k3.s(sxVar, f10, f11, z10, j5Var, j10, j11, f12, f13, function2, function3, i10, i11, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(kotlinx.coroutines.r0 r0Var, sx sxVar, float f10) {
        kotlinx.coroutines.k.f(r0Var, null, null, new d(sxVar, f10, null), 3, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0041 A[PHI: r6
      0x0041: PHI (r6v7 androidx.compose.material3.ux) = 
      (r6v5 androidx.compose.material3.ux)
      (r6v8 androidx.compose.material3.ux)
      (r6v9 androidx.compose.material3.ux)
      (r6v10 androidx.compose.material3.ux)
      (r6v11 androidx.compose.material3.ux)
      (r6v12 androidx.compose.material3.ux)
      (r6v13 androidx.compose.material3.ux)
     binds: [B:29:0x007c, B:20:0x0061, B:23:0x006a, B:26:0x0073, B:9:0x003f, B:12:0x0049, B:15:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Pair q(final sx sxVar, final float f10, androidx.compose.ui.unit.v vVar, androidx.compose.ui.unit.c cVar) {
        ux uxVar;
        final float fO = androidx.compose.ui.unit.c.o(cVar.x());
        final float fQ = (int) (vVar.q() & 4294967295L);
        androidx.compose.material3.internal.z1 z1VarA = androidx.compose.material3.internal.s.a(new Function1() { // from class: androidx.compose.material3.h3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return k3.r(sxVar, fO, f10, fQ, (androidx.compose.material3.internal.a2) obj);
            }
        });
        ux uxVarF = sxVar.q().F();
        int i10 = e.f24184a[uxVarF.ordinal()];
        if (i10 == 1) {
            uxVar = ux.Hidden;
            if (z1VarA.d(uxVar)) {
            }
        } else if (i10 == 2) {
            uxVar = ux.PartiallyExpanded;
            if (!z1VarA.d(uxVar)) {
                uxVar = ux.Expanded;
                if (!z1VarA.d(uxVar)) {
                    uxVar = ux.Hidden;
                    if (z1VarA.d(uxVar)) {
                    }
                }
            }
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            uxVar = ux.Expanded;
            if (z1VarA.d(uxVar)) {
                uxVarF = uxVar;
            } else {
                uxVar = ux.PartiallyExpanded;
                if (!z1VarA.d(uxVar)) {
                    uxVar = ux.Hidden;
                    if (z1VarA.d(uxVar)) {
                    }
                }
            }
        }
        return new Pair(z1VarA, uxVarF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(sx sxVar, float f10, float f11, float f12, androidx.compose.material3.internal.a2 a2Var) {
        if (!sxVar.z()) {
            a2Var.a(ux.PartiallyExpanded, f10 - f11);
        }
        if (f12 != f11) {
            a2Var.a(ux.Expanded, Math.max(f10 - f12, 0.0f));
        }
        if (!sxVar.y()) {
            a2Var.a(ux.Hidden, f10);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(sx sxVar, float f10, float f11, boolean z10, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f12, float f13, Function2 function2, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        o(sxVar, f10, f11, z10, j5Var, j10, j11, f12, f13, function2, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(sx sxVar, androidx.compose.animation.core.z0 z0Var, androidx.compose.animation.core.z0 z0Var2, androidx.compose.animation.core.z0 z0Var3) {
        sxVar.J(z0Var);
        sxVar.I(z0Var2);
        sxVar.G(z0Var3);
        return Unit.f107790a;
    }

    @qd.l
    @androidx.compose.runtime.q
    @af
    public static final r3 w(@qd.m sx sxVar, @qd.m e10 e10Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        androidx.compose.runtime.h0 h0Var2;
        if ((i11 & 1) != 0) {
            h0Var2 = h0Var;
            sxVar = x(null, null, false, h0Var2, 0, 7);
        } else {
            h0Var2 = h0Var;
        }
        if ((i11 & 2) != 0) {
            Object objR0 = h0Var2.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new e10();
                h0Var2.h0(objR0);
            }
            e10Var = (e10) objR0;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1474606134, i10, -1, "androidx.compose.material3.rememberBottomSheetScaffoldState (BottomSheetScaffold.kt:191)");
        }
        boolean z10 = true;
        boolean z11 = (((i10 & 14) ^ 6) > 4 && h0Var2.M(sxVar)) || (i10 & 6) == 4;
        if ((((i10 & org.objectweb.asm.w.Y1) ^ 48) <= 32 || !h0Var2.M(e10Var)) && (i10 & 48) != 32) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objR02 = h0Var2.r0();
        if (z12 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new r3(sxVar, e10Var);
            h0Var2.h0(objR02);
        }
        r3 r3Var = (r3) objR02;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return r3Var;
    }

    @qd.l
    @androidx.compose.runtime.q
    @af
    public static final sx x(@qd.m ux uxVar, @qd.m Function1<? super ux, Boolean> function1, boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            uxVar = ux.PartiallyExpanded;
        }
        ux uxVar2 = uxVar;
        if ((i11 & 2) != 0) {
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new f3();
                h0Var.h0(objR0);
            }
            function1 = (Function1) objR0;
        }
        Function1<? super ux, Boolean> function12 = function1;
        if ((i11 & 4) != 0) {
            z10 = true;
        }
        boolean z11 = z10;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(678511581, i10, -1, "androidx.compose.material3.rememberStandardBottomSheetState (BottomSheetScaffold.kt:215)");
        }
        sx sxVarK = jx.k(false, function12, uxVar2, z11, 0.0f, 0.0f, h0Var, (i10 & org.objectweb.asm.w.Y1) | ((i10 << 6) & 896) | ((i10 << 3) & 7168), 49);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return sxVarK;
    }

    private static final boolean y(ux uxVar) {
        return true;
    }

    @qd.l
    public static final androidx.compose.ui.g0 z(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final sx sxVar) {
        return androidx.compose.ui.graphics.i3.c(g0Var, new Function1() { // from class: androidx.compose.material3.z2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return k3.A(sxVar, (androidx.compose.ui.graphics.j3) obj);
            }
        });
    }
}