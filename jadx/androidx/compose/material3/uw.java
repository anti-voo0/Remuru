package androidx.compose.material3;

import androidx.compose.foundation.interaction.c;
import androidx.compose.foundation.interaction.l;
import androidx.compose.runtime.h0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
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

/* JADX INFO: compiled from: SegmentedButton.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\u001a\u009d\u0001\u0010\u0017\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0013\b\u0002\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00040\u0013¢\u0006\u0002\b\u00142\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00040\u0013¢\u0006\u0002\b\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0097\u0001\u0010\u001c\u001a\u00020\u0004*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00132\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0013\b\u0002\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00040\u0013¢\u0006\u0002\b\u00142\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00040\u0013¢\u0006\u0002\b\u0014H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0093\u0001\u0010\u001e\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0013\b\u0002\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00040\u0013¢\u0006\u0002\b\u00142\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00040\u0013¢\u0006\u0002\b\u0014H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u008d\u0001\u0010 \u001a\u00020\u0004*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00132\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0013\b\u0002\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00040\u0013¢\u0006\u0002\b\u00142\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00040\u0013¢\u0006\u0002\b\u0014H\u0007¢\u0006\u0004\b \u0010!\u001aA\u0010&\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010#\u001a\u00020\"2\u001c\u0010%\u001a\u0018\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0014¢\u0006\u0002\b$H\u0007¢\u0006\u0004\b&\u0010'\u001aA\u0010(\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010#\u001a\u00020\"2\u001c\u0010%\u001a\u0018\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0014¢\u0006\u0002\b$H\u0007¢\u0006\u0004\b(\u0010'\u001a=\u0010)\u001a\u00020\u00042\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00040\u0013¢\u0006\u0002\b\u00142\u0011\u0010%\u001a\r\u0012\u0004\u0012\u00020\u00040\u0013¢\u0006\u0002\b\u00142\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b)\u0010*\u001a\u0019\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,*\u00020+H\u0003¢\u0006\u0004\b.\u0010/\u001a)\u00101\u001a\u00020\b*\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00012\f\u00100\u001a\b\u0012\u0004\u0012\u00020-0,H\u0002¢\u0006\u0004\b1\u00102\"\u0014\u00106\u001a\u0002038\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u00105\"\u0014\u00108\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00105¨\u00069"}, d2 = {"Landroidx/compose/material3/km;", "", "checked", "Lkotlin/Function1;", "", "onCheckedChange", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/g0;", "modifier", "enabled", "Landroidx/compose/material3/ew;", "colors", "Landroidx/compose/foundation/l1;", "border", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Lkotlin/Function0;", "Landroidx/compose/runtime/q;", "icon", "label", "n", "(Landroidx/compose/material3/km;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V", "Landroidx/compose/material3/fy;", "selected", "onClick", "p", "(Landroidx/compose/material3/fy;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V", "m", "(Landroidx/compose/material3/km;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V", "o", "(Landroidx/compose/material3/fy;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V", "Landroidx/compose/ui/unit/i;", "space", "Lkotlin/ExtensionFunctionType;", "content", "x", "(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "k", "v", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/foundation/interaction/h;", "Landroidx/compose/runtime/d9;", "", "B", "(Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "interactionCount", "C", "(Landroidx/compose/ui/g0;ZLandroidx/compose/runtime/d9;)Landroidx/compose/ui/g0;", "", "a", "F", "CheckedZIndexFactor", "b", "IconSpacing", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSegmentedButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedButton.kt\nandroidx/compose/material3/SegmentedButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,848:1\n1282#2,6:849\n1282#2,6:855\n1282#2,6:861\n1282#2,6:901\n1282#2,6:945\n1282#2,6:995\n1282#2,6:1001\n55#3:867\n55#3:911\n99#4,6:868\n106#4:910\n99#4,6:912\n106#4:954\n79#5,6:874\n86#5,3:889\n89#5,2:898\n93#5:909\n79#5,6:918\n86#5,3:933\n89#5,2:942\n93#5:953\n79#5,6:964\n86#5,3:979\n89#5,2:988\n93#5:993\n347#6,9:880\n356#6:900\n357#6,2:907\n347#6,9:924\n356#6:944\n357#6,2:951\n347#6,9:970\n356#6,3:990\n4206#7,6:892\n4206#7,6:936\n4206#7,6:982\n70#8:955\n68#8,8:956\n77#8:994\n113#9:1007\n*S KotlinDebug\n*F\n+ 1 SegmentedButton.kt\nandroidx/compose/material3/SegmentedButtonKt\n*L\n145#1:849,6\n225#1:855,6\n239#1:861,6\n342#1:901,6\n377#1:945,6\n461#1:995,6\n462#1:1001,6\n339#1:867\n374#1:911\n333#1:868,6\n333#1:910\n369#1:912,6\n369#1:954\n333#1:874,6\n333#1:889,3\n333#1:898,2\n333#1:909\n369#1:918,6\n369#1:933,3\n369#1:942,2\n369#1:953\n388#1:964,6\n388#1:979,3\n388#1:988,2\n388#1:993\n333#1:880,9\n333#1:900\n333#1:907,2\n369#1:924,9\n369#1:944\n369#1:951,2\n388#1:970,9\n388#1:990,3\n333#1:892,6\n369#1:936,6\n388#1:982,6\n388#1:955\n388#1:956,8\n388#1:994\n841#1:1007\n*E\n"})
public final class uw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f28031a = 5.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f28032b = 8;

    /* JADX INFO: compiled from: SegmentedButton.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f28033a;

        a(boolean z10) {
            this.f28033a = z10;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(61121126, i10, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:294)");
            }
            jw.f23983a.e(this.f28033a, null, null, h0Var, 3072, 6);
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

    /* JADX INFO: compiled from: SegmentedButton.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f28034a;

        b(boolean z10) {
            this.f28034a = z10;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1181873313, i10, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:140)");
            }
            jw.f23983a.e(this.f28034a, null, null, h0Var, 3072, 6);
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

    /* JADX INFO: compiled from: SegmentedButton.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28036b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.g8 f28037c;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, androidx.compose.foundation.layout.g8 g8Var) {
            this.f28035a = function2;
            this.f28036b = function22;
            this.f28037c = g8Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1717860164, i10, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:167)");
            }
            uw.v(this.f28035a, this.f28036b, this.f28037c, h0Var, 0);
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

    /* JADX INFO: compiled from: SegmentedButton.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f28038a;

        d(boolean z10) {
            this.f28038a = z10;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-643804033, i10, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:220)");
            }
            jw.f23983a.e(this.f28038a, null, null, h0Var, 3072, 6);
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

    /* JADX INFO: compiled from: SegmentedButton.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28039a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28040b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.g8 f28041c;

        /* JADX WARN: Multi-variable type inference failed */
        e(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, androidx.compose.foundation.layout.g8 g8Var) {
            this.f28039a = function2;
            this.f28040b = function22;
            this.f28041c = g8Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1208080836, i10, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:248)");
            }
            uw.v(this.f28039a, this.f28040b, this.f28041c, h0Var, 0);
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

    /* JADX INFO: compiled from: SegmentedButton.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class f implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f28042a;

        f(boolean z10) {
            this.f28042a = z10;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1867102712, i10, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:264)");
            }
            jw.f23983a.e(this.f28042a, null, null, h0Var, 3072, 6);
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

    /* JADX INFO: compiled from: SegmentedButton.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSegmentedButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedButton.kt\nandroidx/compose/material3/SegmentedButtonKt$SegmentedButtonContent$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,848:1\n607#2:849\n604#2,6:850\n1282#3,3:856\n1285#3,3:860\n1282#3,6:863\n1247#3,6:874\n605#4:859\n165#5,5:869\n79#5,6:880\n86#5,3:895\n89#5,2:904\n93#5:909\n171#5:910\n347#6,9:886\n356#6,3:906\n4206#7,6:898\n*S KotlinDebug\n*F\n+ 1 SegmentedButton.kt\nandroidx/compose/material3/SegmentedButtonKt$SegmentedButtonContent$1$1\n*L\n393#1:849\n393#1:850,6\n393#1:856,3\n393#1:860,3\n394#1:863,6\n398#1:874,6\n393#1:859\n398#1:869,5\n398#1:880,6\n398#1:895,3\n398#1:904,2\n398#1:909\n398#1:910\n398#1:886,9\n398#1:906,3\n398#1:898,6\n*E\n"})
    static final class g implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28044b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.z0<Integer> f28045c;

        /* JADX WARN: Multi-variable type inference failed */
        g(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, androidx.compose.animation.core.z0<Integer> z0Var) {
            this.f28043a = function2;
            this.f28044b = function22;
            this.f28045c = z0Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1372614088, i10, -1, "androidx.compose.material3.SegmentedButtonContent.<anonymous>.<anonymous> (SegmentedButton.kt:392)");
            }
            Object objR0 = h0Var.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0Var);
                h0Var.h0(objR0);
            }
            kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR0;
            androidx.compose.animation.core.z0<Integer> z0Var = this.f28045c;
            Object objR02 = h0Var.r0();
            if (objR02 == aVar.a()) {
                objR02 = new gw(r0Var, z0Var);
                h0Var.h0(objR02);
            }
            gw gwVar = (gw) objR02;
            androidx.compose.ui.g0 g0VarA = androidx.compose.foundation.layout.x6.a(androidx.compose.ui.g0.O, androidx.compose.foundation.layout.z6.Min);
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2E = androidx.compose.ui.layout.s0.e(CollectionsKt.Q(this.f28043a, this.f28044b));
            Object objR03 = h0Var.r0();
            if (objR03 == aVar.a()) {
                objR03 = new androidx.compose.ui.layout.n1(gwVar);
                h0Var.h0(objR03);
            }
            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR03;
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarA);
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
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1Var, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            ((androidx.compose.runtime.internal.z) function2E).invoke(h0Var, androidx.compose.material.j.a(aVar2, h0Var, g0VarN, 0));
            h0Var.y();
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

    /* JADX INFO: compiled from: SegmentedButton.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SegmentedButtonKt$interactionCountAsState$1$1", f = "SegmentedButton.kt", i = {}, l = {463}, m = "invokeSuspend", n = {}, s = {})
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.h f28047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.c5 f28048c;

        /* JADX INFO: compiled from: SegmentedButton.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.c5 f28049a;

            a(androidx.compose.runtime.c5 c5Var) {
                this.f28049a = c5Var;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.compose.foundation.interaction.g gVar, Continuation<? super Unit> continuation) {
                if ((gVar instanceof l.b) || (gVar instanceof c.a)) {
                    androidx.compose.runtime.c5 c5Var = this.f28049a;
                    c5Var.o(c5Var.h() + 1);
                } else if ((gVar instanceof l.c) || (gVar instanceof c.b) || (gVar instanceof l.a)) {
                    this.f28049a.o(r1.h() - 1);
                }
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(androidx.compose.foundation.interaction.h hVar, androidx.compose.runtime.c5 c5Var, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f28047b = hVar;
            this.f28048c = c5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f28047b, this.f28048c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f28046a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.i iVarC = this.f28047b.c();
                a aVar = new a(this.f28048c);
                this.f28046a = 1;
                if (iVarC.collect(aVar, this) == coroutineSingletons) {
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
            return ((h) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @androidx.compose.runtime.q
    private static final androidx.compose.runtime.d9<Integer> B(androidx.compose.foundation.interaction.h hVar, androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(281890131, i10, -1, "androidx.compose.material3.interactionCountAsState (SegmentedButton.kt:459)");
        }
        Object objR0 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR0 == aVar.a()) {
            objR0 = androidx.compose.runtime.b8.b(0);
            h0Var.h0(objR0);
        }
        androidx.compose.runtime.c5 c5Var = (androidx.compose.runtime.c5) objR0;
        int i11 = i10 & 14;
        boolean z10 = ((i11 ^ 6) > 4 && h0Var.M(hVar)) || (i10 & 6) == 4;
        Object objR02 = h0Var.r0();
        if (z10 || objR02 == aVar.a()) {
            objR02 = new h(hVar, c5Var, null);
            h0Var.h0(objR02);
        }
        androidx.compose.runtime.y1.i(hVar, (Function2) objR02, h0Var, i11);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return c5Var;
    }

    private static final androidx.compose.ui.g0 C(androidx.compose.ui.g0 g0Var, final boolean z10, final androidx.compose.runtime.d9<Integer> d9Var) {
        return androidx.compose.ui.layout.v0.a(g0Var, new Function3() { // from class: androidx.compose.material3.qw
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return uw.D(d9Var, z10, (androidx.compose.ui.layout.h1) obj, (androidx.compose.ui.layout.e1) obj2, (androidx.compose.ui.unit.c) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 D(final androidx.compose.runtime.d9 d9Var, final boolean z10, androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(cVar.x());
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.material3.rw
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return uw.E(d9Var, z10, t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(androidx.compose.runtime.d9 d9Var, boolean z10, androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        aVar.O(t2Var, 0, 0, ((Number) d9Var.getValue()).floatValue() + (z10 ? f28031a : 0.0f));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void k(@qd.m androidx.compose.ui.g0 g0Var, float f10, @qd.l final Function3<? super km, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1844783038);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.R(f10) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.t0(function3) ? 256 : 128;
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            if (i14 != 0) {
                f10 = jw.f23983a.l();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1844783038, i12, -1, "androidx.compose.material3.MultiChoiceSegmentedButtonRow (SegmentedButton.kt:367)");
            }
            androidx.compose.ui.g0 g0VarD = androidx.compose.foundation.layout.x6.d(androidx.compose.foundation.layout.u9.b(g0Var, 0.0f, c0.x1.f68254a.a(), 1, null), androidx.compose.foundation.layout.z6.Min);
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.G(-f10), androidx.compose.ui.e.f31990a.q(), h0VarA0, 48);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarD);
            g.a aVar = androidx.compose.ui.node.g.S;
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
            Function2 function2A = androidx.compose.material.n.a(aVar, h0VarA0, f1VarE, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
            androidx.compose.foundation.layout.h9 h9Var = androidx.compose.foundation.layout.h9.f10034a;
            Object objR0 = h0VarA0.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new lm(h9Var);
                h0VarA0.h0(objR0);
            }
            function3.r((lm) objR0, h0VarA0, Integer.valueOf(((i12 >> 3) & org.objectweb.asm.w.Y1) | 6));
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        final androidx.compose.ui.g0 g0Var2 = g0Var;
        final float f11 = f10;
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.nw
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return uw.l(g0Var2, f11, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(androidx.compose.ui.g0 g0Var, float f10, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        k(g0Var, f10, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f5  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "kept for binary compatibility")
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void m(final km kmVar, final boolean z10, final Function1 function1, final androidx.compose.ui.graphics.j5 j5Var, androidx.compose.ui.g0 g0Var, boolean z11, ew ewVar, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.interaction.j jVar, Function2 function2, final Function2 function22, androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        Function1 function12;
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        boolean z12;
        ew ewVar2;
        androidx.compose.foundation.l1 l1VarH;
        int i16;
        androidx.compose.foundation.interaction.j jVar2;
        int i17;
        int i18;
        int i19;
        final Function2 function2E;
        final androidx.compose.foundation.l1 l1Var2;
        final androidx.compose.foundation.interaction.j jVar3;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z13;
        final ew ewVar3;
        androidx.compose.runtime.o7 o7VarC0;
        ew ewVarI;
        androidx.compose.ui.g0 g0Var4;
        int i20;
        ew ewVar4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2065856961);
        if ((Integer.MIN_VALUE & i12) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.M(kmVar) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 1) != 0) {
            i13 |= 48;
        } else if ((i10 & 48) == 0) {
            i13 |= h0VarA0.P(z10) ? 32 : 16;
        }
        if ((i12 & 2) != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                function12 = function1;
                i13 |= h0VarA0.t0(function12) ? 256 : 128;
            }
            if ((i12 & 4) == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    i13 |= h0VarA0.M(j5Var) ? 2048 : 1024;
                }
                i14 = i12 & 8;
                if (i14 != 0) {
                    i13 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        g0Var2 = g0Var;
                        i13 |= h0VarA0.M(g0Var2) ? 16384 : 8192;
                    }
                    i15 = i12 & 16;
                    if (i15 == 0) {
                        i13 |= n.c.f61245m;
                    } else {
                        if ((196608 & i10) == 0) {
                            z12 = z11;
                            i13 |= h0VarA0.P(z12) ? 131072 : 65536;
                        }
                        if ((1572864 & i10) == 0) {
                            if ((i12 & 32) == 0) {
                                ewVar2 = ewVar;
                                int i21 = h0VarA0.M(ewVar2) ? 1048576 : 524288;
                                i13 |= i21;
                            } else {
                                ewVar2 = ewVar;
                            }
                            i13 |= i21;
                        } else {
                            ewVar2 = ewVar;
                        }
                        if ((i10 & 12582912) == 0) {
                            l1VarH = l1Var;
                            i13 |= ((i12 & 64) == 0 && h0VarA0.M(l1VarH)) ? 8388608 : 4194304;
                        } else {
                            l1VarH = l1Var;
                        }
                        i16 = i12 & 128;
                        if (i16 != 0) {
                            i13 |= 100663296;
                            jVar2 = jVar;
                        } else {
                            jVar2 = jVar;
                            if ((i10 & 100663296) == 0) {
                                i13 |= h0VarA0.M(jVar2) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                        }
                        i17 = i12 & 256;
                        if (i17 == 0) {
                            if ((i10 & 805306368) == 0) {
                                i18 = i17;
                                i13 |= h0VarA0.t0(function2) ? 536870912 : 268435456;
                            }
                            if ((i12 & 512) == 0) {
                                i19 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                i19 = i11 | (h0VarA0.t0(function22) ? 4 : 2);
                            } else {
                                i19 = i11;
                            }
                            if (h0VarA0.r((i13 & 306783379) == 306783378 || (i19 & 3) != 2, i13 & 1)) {
                                h0VarA0.E();
                                function2E = function2;
                                l1Var2 = l1VarH;
                                jVar3 = jVar2;
                                g0Var3 = g0Var2;
                                z13 = z12;
                                ewVar3 = ewVar2;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    androidx.compose.ui.g0 g0Var5 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    if (i15 != 0) {
                                        z12 = true;
                                    }
                                    if ((i12 & 32) != 0) {
                                        ewVarI = jw.f23983a.i(h0VarA0, 6);
                                        i13 &= -3670017;
                                    } else {
                                        ewVarI = ewVar2;
                                    }
                                    if ((i12 & 64) != 0) {
                                        l1VarH = jw.h(jw.f23983a, ewVarI.a(z12, z10), 0.0f, 2, null);
                                        i13 = (-29360129) & i13;
                                    }
                                    androidx.compose.foundation.interaction.j jVar4 = i16 != 0 ? null : jVar2;
                                    if (i18 != 0) {
                                        jVar3 = jVar4;
                                        ewVar4 = ewVarI;
                                        function2E = androidx.compose.runtime.internal.a0.e(-1867102712, true, new f(z10), h0VarA0, 54);
                                        g0Var4 = g0Var5;
                                        i20 = i13;
                                    } else {
                                        g0Var4 = g0Var5;
                                        jVar3 = jVar4;
                                        i20 = i13;
                                        ewVar4 = ewVarI;
                                        function2E = function2;
                                    }
                                } else {
                                    h0VarA0.E();
                                    if ((i12 & 32) != 0) {
                                        i13 &= -3670017;
                                    }
                                    if ((i12 & 64) != 0) {
                                        i13 &= -29360129;
                                    }
                                    function2E = function2;
                                    jVar3 = jVar2;
                                    i20 = i13;
                                    g0Var4 = g0Var2;
                                    ewVar4 = ewVar2;
                                }
                                androidx.compose.foundation.l1 l1Var3 = l1VarH;
                                boolean z14 = z12;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(2065856961, i20, i19, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:266)");
                                }
                                n(kmVar, z10, function12, j5Var, g0Var4, z14, ewVar4, l1Var3, jw.f23983a.m(), jVar3, function2E, function22, h0VarA0, ((i20 << 3) & androidx.media3.common.z.J) | (i20 & 14) | 100663296 | (i20 & org.objectweb.asm.w.Y1) | (i20 & 896) | (i20 & 7168) | (57344 & i20) | (458752 & i20) | (3670016 & i20) | (29360128 & i20), ((i20 >> 27) & 14) | ((i19 << 3) & org.objectweb.asm.w.Y1), 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                l1Var2 = l1Var3;
                                ewVar3 = ewVar4;
                                z13 = z14;
                                g0Var3 = g0Var4;
                            }
                            o7VarC0 = h0VarA0.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.sw
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return uw.t(kmVar, z10, function1, j5Var, g0Var3, z13, ewVar3, l1Var2, jVar3, function2E, function22, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i13 |= 805306368;
                        i18 = i17;
                        if ((i12 & 512) == 0) {
                        }
                        if (h0VarA0.r((i13 & 306783379) == 306783378 || (i19 & 3) != 2, i13 & 1)) {
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    z12 = z11;
                    if ((1572864 & i10) == 0) {
                    }
                    if ((i10 & 12582912) == 0) {
                    }
                    i16 = i12 & 128;
                    if (i16 != 0) {
                    }
                    i17 = i12 & 256;
                    if (i17 == 0) {
                    }
                    i18 = i17;
                    if ((i12 & 512) == 0) {
                    }
                    if (h0VarA0.r((i13 & 306783379) == 306783378 || (i19 & 3) != 2, i13 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                    }
                }
                g0Var2 = g0Var;
                i15 = i12 & 16;
                if (i15 == 0) {
                }
                z12 = z11;
                if ((1572864 & i10) == 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                i16 = i12 & 128;
                if (i16 != 0) {
                }
                i17 = i12 & 256;
                if (i17 == 0) {
                }
                i18 = i17;
                if ((i12 & 512) == 0) {
                }
                if (h0VarA0.r((i13 & 306783379) == 306783378 || (i19 & 3) != 2, i13 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            i14 = i12 & 8;
            if (i14 != 0) {
            }
            g0Var2 = g0Var;
            i15 = i12 & 16;
            if (i15 == 0) {
            }
            z12 = z11;
            if ((1572864 & i10) == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            i16 = i12 & 128;
            if (i16 != 0) {
            }
            i17 = i12 & 256;
            if (i17 == 0) {
            }
            i18 = i17;
            if ((i12 & 512) == 0) {
            }
            if (h0VarA0.r((i13 & 306783379) == 306783378 || (i19 & 3) != 2, i13 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        function12 = function1;
        if ((i12 & 4) == 0) {
        }
        i14 = i12 & 8;
        if (i14 != 0) {
        }
        g0Var2 = g0Var;
        i15 = i12 & 16;
        if (i15 == 0) {
        }
        z12 = z11;
        if ((1572864 & i10) == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        i16 = i12 & 128;
        if (i16 != 0) {
        }
        i17 = i12 & 256;
        if (i17 == 0) {
        }
        i18 = i17;
        if ((i12 & 512) == 0) {
        }
        if (h0VarA0.r((i13 & 306783379) == 306783378 || (i19 & 3) != 2, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0113  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(@qd.l final km kmVar, final boolean z10, @qd.l final Function1<? super Boolean, Unit> function1, @qd.l final androidx.compose.ui.graphics.j5 j5Var, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m ew ewVar, @qd.m androidx.compose.foundation.l1 l1Var, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        final boolean z12;
        final ew ewVarI;
        androidx.compose.foundation.l1 l1VarH;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        final androidx.compose.foundation.layout.g8 g8Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        final androidx.compose.foundation.l1 l1Var2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.o7 o7VarC0;
        boolean z13;
        ew ewVar2;
        androidx.compose.foundation.layout.g8 g8Var3;
        androidx.compose.foundation.interaction.j jVar3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2E;
        androidx.compose.foundation.l1 l1Var3;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(697872538);
        if ((Integer.MIN_VALUE & i12) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.M(kmVar) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 1) != 0) {
            i13 |= 48;
        } else if ((i10 & 48) == 0) {
            i13 |= h0VarA0.P(z10) ? 32 : 16;
        }
        if ((i12 & 2) != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i13 |= h0VarA0.t0(function1) ? 256 : 128;
            }
            if ((i12 & 4) == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    i13 |= h0VarA0.M(j5Var) ? 2048 : 1024;
                }
                i14 = i12 & 8;
                if (i14 != 0) {
                    i13 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        g0Var2 = g0Var;
                        i13 |= h0VarA0.M(g0Var2) ? 16384 : 8192;
                    }
                    i15 = i12 & 16;
                    if (i15 == 0) {
                        i13 |= n.c.f61245m;
                        z12 = z11;
                    } else {
                        z12 = z11;
                        if ((i10 & n.c.f61245m) == 0) {
                            i13 |= h0VarA0.P(z12) ? 131072 : 65536;
                        }
                    }
                    if ((i10 & 1572864) != 0) {
                        ewVarI = ewVar;
                        i13 |= ((i12 & 32) == 0 && h0VarA0.M(ewVarI)) ? 1048576 : 524288;
                    } else {
                        ewVarI = ewVar;
                    }
                    if ((i10 & 12582912) != 0) {
                        l1VarH = l1Var;
                        i13 |= ((i12 & 64) == 0 && h0VarA0.M(l1VarH)) ? 8388608 : 4194304;
                    } else {
                        l1VarH = l1Var;
                    }
                    i16 = i12 & 128;
                    if (i16 == 0) {
                        i13 |= 100663296;
                    } else if ((i10 & 100663296) == 0) {
                        i13 |= h0VarA0.M(g8Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    i17 = i12 & 256;
                    if (i17 != 0) {
                        if ((i10 & 805306368) == 0) {
                            i18 = i17;
                            i13 |= h0VarA0.M(jVar) ? 536870912 : 268435456;
                        }
                        i19 = i12 & 512;
                        if (i19 != 0) {
                            i21 = i11 | 6;
                            i20 = i19;
                        } else if ((i11 & 6) == 0) {
                            i20 = i19;
                            i21 = i11 | (h0VarA0.t0(function2) ? 4 : 2);
                        } else {
                            i20 = i19;
                            i21 = i11;
                        }
                        if ((i12 & 1024) != 0) {
                            i21 |= 48;
                        } else if ((i11 & 48) == 0) {
                            i21 |= h0VarA0.t0(function22) ? 32 : 16;
                        }
                        i22 = i21;
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i22 & 19) == 18) ? false : true, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var4 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i15 != 0) {
                                    z12 = true;
                                }
                                if ((i12 & 32) != 0) {
                                    ewVarI = jw.f23983a.i(h0VarA0, 6);
                                    i13 &= -3670017;
                                }
                                if ((i12 & 64) != 0) {
                                    l1VarH = jw.h(jw.f23983a, ewVarI.a(z12, z10), 0.0f, 2, null);
                                    i13 &= -29360129;
                                }
                                androidx.compose.foundation.layout.g8 g8VarM = i16 != 0 ? jw.f23983a.m() : g8Var;
                                androidx.compose.foundation.interaction.j jVar5 = i18 != 0 ? null : jVar;
                                if (i20 != 0) {
                                    androidx.compose.ui.g0 g0Var5 = g0Var4;
                                    ew ewVar3 = ewVarI;
                                    function2E = androidx.compose.runtime.internal.a0.e(1181873313, true, new b(z10), h0VarA0, 54);
                                    ewVar2 = ewVar3;
                                    g0Var2 = g0Var5;
                                    z13 = z12;
                                    g8Var3 = g8VarM;
                                    jVar3 = jVar5;
                                } else {
                                    g0Var2 = g0Var4;
                                    z13 = z12;
                                    ewVar2 = ewVarI;
                                    g8Var3 = g8VarM;
                                    jVar3 = jVar5;
                                    function2E = function2;
                                }
                                l1Var3 = l1VarH;
                            } else {
                                h0VarA0.E();
                                if ((i12 & 32) != 0) {
                                    i13 &= -3670017;
                                }
                                if ((i12 & 64) != 0) {
                                    i13 &= -29360129;
                                }
                                jVar3 = jVar;
                                z13 = z12;
                                ewVar2 = ewVarI;
                                l1Var3 = l1VarH;
                                g8Var3 = g8Var;
                                function2E = function2;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(697872538, i13, i22, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:142)");
                            }
                            if (jVar3 == null) {
                                h0VarA0.N(-1615180959);
                                Object objR0 = h0VarA0.r0();
                                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = androidx.compose.foundation.interaction.i.a();
                                    h0VarA0.h0(objR0);
                                }
                                jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                h0VarA0.J();
                            } else {
                                h0VarA0.N(640633398);
                                h0VarA0.J();
                                jVar4 = jVar3;
                            }
                            long jB = ewVar2.b(z13, z10);
                            long jC = ewVar2.c(z13, z10);
                            androidx.compose.ui.g0 g0Var6 = g0Var2;
                            androidx.compose.ui.g0 g0VarC = C(androidx.compose.foundation.layout.f9.q(kmVar, g0Var6, 1.0f, false, 2, null), z10, B(jVar4, h0VarA0, 0));
                            t3 t3Var = t3.f27369a;
                            androidx.compose.foundation.layout.g8 g8Var4 = g8Var3;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24 = function2E;
                            ew ewVar4 = ewVar2;
                            t10.e(z10, function1, androidx.compose.foundation.layout.u9.a(g0VarC, t3Var.v(), t3Var.u()), z13, j5Var, jB, jC, 0.0f, 0.0f, l1Var3, jVar4, androidx.compose.runtime.internal.a0.e(1717860164, true, new c(function2E, function22, g8Var3), h0VarA0, 54), h0VarA0, ((i13 >> 3) & 126) | ((i13 >> 6) & 7168) | ((i13 << 3) & 57344) | (1879048192 & (i13 << 6)), 48, androidx.media3.exoplayer.i5.R0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            z12 = z13;
                            l1Var2 = l1Var3;
                            jVar2 = jVar3;
                            ewVarI = ewVar4;
                            g8Var2 = g8Var4;
                            function23 = function24;
                            g0Var3 = g0Var6;
                        } else {
                            h0VarA0.E();
                            g8Var2 = g8Var;
                            function23 = function2;
                            l1Var2 = l1VarH;
                            g0Var3 = g0Var2;
                            jVar2 = jVar;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.lw
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return uw.q(kmVar, z10, function1, j5Var, g0Var3, z12, ewVarI, l1Var2, g8Var2, jVar2, function23, function22, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 805306368;
                    i18 = i17;
                    i19 = i12 & 512;
                    if (i19 != 0) {
                    }
                    if ((i12 & 1024) != 0) {
                    }
                    i22 = i21;
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i22 & 19) == 18) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                g0Var2 = g0Var;
                i15 = i12 & 16;
                if (i15 == 0) {
                }
                if ((i10 & 1572864) != 0) {
                }
                if ((i10 & 12582912) != 0) {
                }
                i16 = i12 & 128;
                if (i16 == 0) {
                }
                i17 = i12 & 256;
                if (i17 != 0) {
                }
                i18 = i17;
                i19 = i12 & 512;
                if (i19 != 0) {
                }
                if ((i12 & 1024) != 0) {
                }
                i22 = i21;
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i22 & 19) == 18) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            i14 = i12 & 8;
            if (i14 != 0) {
            }
            g0Var2 = g0Var;
            i15 = i12 & 16;
            if (i15 == 0) {
            }
            if ((i10 & 1572864) != 0) {
            }
            if ((i10 & 12582912) != 0) {
            }
            i16 = i12 & 128;
            if (i16 == 0) {
            }
            i17 = i12 & 256;
            if (i17 != 0) {
            }
            i18 = i17;
            i19 = i12 & 512;
            if (i19 != 0) {
            }
            if ((i12 & 1024) != 0) {
            }
            i22 = i21;
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i22 & 19) == 18) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        if ((i12 & 4) == 0) {
        }
        i14 = i12 & 8;
        if (i14 != 0) {
        }
        g0Var2 = g0Var;
        i15 = i12 & 16;
        if (i15 == 0) {
        }
        if ((i10 & 1572864) != 0) {
        }
        if ((i10 & 12582912) != 0) {
        }
        i16 = i12 & 128;
        if (i16 == 0) {
        }
        i17 = i12 & 256;
        if (i17 != 0) {
        }
        i18 = i17;
        i19 = i12 & 512;
        if (i19 != 0) {
        }
        if ((i12 & 1024) != 0) {
        }
        i22 = i21;
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i22 & 19) == 18) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f5  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "kept for binary compatibility")
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void o(final fy fyVar, final boolean z10, final Function0 function0, final androidx.compose.ui.graphics.j5 j5Var, androidx.compose.ui.g0 g0Var, boolean z11, ew ewVar, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.interaction.j jVar, Function2 function2, final Function2 function22, androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        Function0 function02;
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        boolean z12;
        ew ewVar2;
        androidx.compose.foundation.l1 l1VarH;
        int i16;
        androidx.compose.foundation.interaction.j jVar2;
        int i17;
        int i18;
        int i19;
        final Function2 function2E;
        final androidx.compose.foundation.l1 l1Var2;
        final androidx.compose.foundation.interaction.j jVar3;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z13;
        final ew ewVar3;
        androidx.compose.runtime.o7 o7VarC0;
        ew ewVarI;
        androidx.compose.ui.g0 g0Var4;
        int i20;
        ew ewVar4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1723786701);
        if ((Integer.MIN_VALUE & i12) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.M(fyVar) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 1) != 0) {
            i13 |= 48;
        } else if ((i10 & 48) == 0) {
            i13 |= h0VarA0.P(z10) ? 32 : 16;
        }
        if ((i12 & 2) != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                function02 = function0;
                i13 |= h0VarA0.t0(function02) ? 256 : 128;
            }
            if ((i12 & 4) == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    i13 |= h0VarA0.M(j5Var) ? 2048 : 1024;
                }
                i14 = i12 & 8;
                if (i14 != 0) {
                    i13 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        g0Var2 = g0Var;
                        i13 |= h0VarA0.M(g0Var2) ? 16384 : 8192;
                    }
                    i15 = i12 & 16;
                    if (i15 == 0) {
                        i13 |= n.c.f61245m;
                    } else {
                        if ((196608 & i10) == 0) {
                            z12 = z11;
                            i13 |= h0VarA0.P(z12) ? 131072 : 65536;
                        }
                        if ((1572864 & i10) == 0) {
                            if ((i12 & 32) == 0) {
                                ewVar2 = ewVar;
                                int i21 = h0VarA0.M(ewVar2) ? 1048576 : 524288;
                                i13 |= i21;
                            } else {
                                ewVar2 = ewVar;
                            }
                            i13 |= i21;
                        } else {
                            ewVar2 = ewVar;
                        }
                        if ((i10 & 12582912) == 0) {
                            l1VarH = l1Var;
                            i13 |= ((i12 & 64) == 0 && h0VarA0.M(l1VarH)) ? 8388608 : 4194304;
                        } else {
                            l1VarH = l1Var;
                        }
                        i16 = i12 & 128;
                        if (i16 != 0) {
                            i13 |= 100663296;
                            jVar2 = jVar;
                        } else {
                            jVar2 = jVar;
                            if ((i10 & 100663296) == 0) {
                                i13 |= h0VarA0.M(jVar2) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                        }
                        i17 = i12 & 256;
                        if (i17 == 0) {
                            if ((i10 & 805306368) == 0) {
                                i18 = i17;
                                i13 |= h0VarA0.t0(function2) ? 536870912 : 268435456;
                            }
                            if ((i12 & 512) == 0) {
                                i19 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                i19 = i11 | (h0VarA0.t0(function22) ? 4 : 2);
                            } else {
                                i19 = i11;
                            }
                            if (h0VarA0.r((i13 & 306783379) == 306783378 || (i19 & 3) != 2, i13 & 1)) {
                                h0VarA0.E();
                                function2E = function2;
                                l1Var2 = l1VarH;
                                jVar3 = jVar2;
                                g0Var3 = g0Var2;
                                z13 = z12;
                                ewVar3 = ewVar2;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    androidx.compose.ui.g0 g0Var5 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    if (i15 != 0) {
                                        z12 = true;
                                    }
                                    if ((i12 & 32) != 0) {
                                        ewVarI = jw.f23983a.i(h0VarA0, 6);
                                        i13 &= -3670017;
                                    } else {
                                        ewVarI = ewVar2;
                                    }
                                    if ((i12 & 64) != 0) {
                                        l1VarH = jw.h(jw.f23983a, ewVarI.a(z12, z10), 0.0f, 2, null);
                                        i13 = (-29360129) & i13;
                                    }
                                    androidx.compose.foundation.interaction.j jVar4 = i16 != 0 ? null : jVar2;
                                    if (i18 != 0) {
                                        jVar3 = jVar4;
                                        ewVar4 = ewVarI;
                                        function2E = androidx.compose.runtime.internal.a0.e(61121126, true, new a(z10), h0VarA0, 54);
                                        g0Var4 = g0Var5;
                                        i20 = i13;
                                    } else {
                                        g0Var4 = g0Var5;
                                        jVar3 = jVar4;
                                        i20 = i13;
                                        ewVar4 = ewVarI;
                                        function2E = function2;
                                    }
                                } else {
                                    h0VarA0.E();
                                    if ((i12 & 32) != 0) {
                                        i13 &= -3670017;
                                    }
                                    if ((i12 & 64) != 0) {
                                        i13 &= -29360129;
                                    }
                                    function2E = function2;
                                    jVar3 = jVar2;
                                    i20 = i13;
                                    g0Var4 = g0Var2;
                                    ewVar4 = ewVar2;
                                }
                                androidx.compose.foundation.l1 l1Var3 = l1VarH;
                                boolean z14 = z12;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(1723786701, i20, i19, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:296)");
                                }
                                p(fyVar, z10, function02, j5Var, g0Var4, z14, ewVar4, l1Var3, jw.f23983a.m(), jVar3, function2E, function22, h0VarA0, ((i20 << 3) & androidx.media3.common.z.J) | (i20 & 14) | 100663296 | (i20 & org.objectweb.asm.w.Y1) | (i20 & 896) | (i20 & 7168) | (57344 & i20) | (458752 & i20) | (3670016 & i20) | (29360128 & i20), ((i20 >> 27) & 14) | ((i19 << 3) & org.objectweb.asm.w.Y1), 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                l1Var2 = l1Var3;
                                ewVar3 = ewVar4;
                                z13 = z14;
                                g0Var3 = g0Var4;
                            }
                            o7VarC0 = h0VarA0.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.mw
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return uw.u(fyVar, z10, function0, j5Var, g0Var3, z13, ewVar3, l1Var2, jVar3, function2E, function22, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i13 |= 805306368;
                        i18 = i17;
                        if ((i12 & 512) == 0) {
                        }
                        if (h0VarA0.r((i13 & 306783379) == 306783378 || (i19 & 3) != 2, i13 & 1)) {
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    z12 = z11;
                    if ((1572864 & i10) == 0) {
                    }
                    if ((i10 & 12582912) == 0) {
                    }
                    i16 = i12 & 128;
                    if (i16 != 0) {
                    }
                    i17 = i12 & 256;
                    if (i17 == 0) {
                    }
                    i18 = i17;
                    if ((i12 & 512) == 0) {
                    }
                    if (h0VarA0.r((i13 & 306783379) == 306783378 || (i19 & 3) != 2, i13 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                    }
                }
                g0Var2 = g0Var;
                i15 = i12 & 16;
                if (i15 == 0) {
                }
                z12 = z11;
                if ((1572864 & i10) == 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                i16 = i12 & 128;
                if (i16 != 0) {
                }
                i17 = i12 & 256;
                if (i17 == 0) {
                }
                i18 = i17;
                if ((i12 & 512) == 0) {
                }
                if (h0VarA0.r((i13 & 306783379) == 306783378 || (i19 & 3) != 2, i13 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            i14 = i12 & 8;
            if (i14 != 0) {
            }
            g0Var2 = g0Var;
            i15 = i12 & 16;
            if (i15 == 0) {
            }
            z12 = z11;
            if ((1572864 & i10) == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            i16 = i12 & 128;
            if (i16 != 0) {
            }
            i17 = i12 & 256;
            if (i17 == 0) {
            }
            i18 = i17;
            if ((i12 & 512) == 0) {
            }
            if (h0VarA0.r((i13 & 306783379) == 306783378 || (i19 & 3) != 2, i13 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        function02 = function0;
        if ((i12 & 4) == 0) {
        }
        i14 = i12 & 8;
        if (i14 != 0) {
        }
        g0Var2 = g0Var;
        i15 = i12 & 16;
        if (i15 == 0) {
        }
        z12 = z11;
        if ((1572864 & i10) == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        i16 = i12 & 128;
        if (i16 != 0) {
        }
        i17 = i12 & 256;
        if (i17 == 0) {
        }
        i18 = i17;
        if ((i12 & 512) == 0) {
        }
        if (h0VarA0.r((i13 & 306783379) == 306783378 || (i19 & 3) != 2, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0113  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void p(@qd.l final fy fyVar, final boolean z10, @qd.l final Function0<Unit> function0, @qd.l final androidx.compose.ui.graphics.j5 j5Var, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m ew ewVar, @qd.m androidx.compose.foundation.l1 l1Var, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        final boolean z12;
        final ew ewVarI;
        androidx.compose.foundation.l1 l1VarH;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        final androidx.compose.foundation.layout.g8 g8Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        final androidx.compose.foundation.l1 l1Var2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.o7 o7VarC0;
        boolean z13;
        ew ewVar2;
        androidx.compose.foundation.layout.g8 g8Var3;
        androidx.compose.foundation.interaction.j jVar3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2E;
        androidx.compose.foundation.l1 l1Var3;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1532041126);
        if ((Integer.MIN_VALUE & i12) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.M(fyVar) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 1) != 0) {
            i13 |= 48;
        } else if ((i10 & 48) == 0) {
            i13 |= h0VarA0.P(z10) ? 32 : 16;
        }
        if ((i12 & 2) != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i13 |= h0VarA0.t0(function0) ? 256 : 128;
            }
            if ((i12 & 4) == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    i13 |= h0VarA0.M(j5Var) ? 2048 : 1024;
                }
                i14 = i12 & 8;
                if (i14 != 0) {
                    i13 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        g0Var2 = g0Var;
                        i13 |= h0VarA0.M(g0Var2) ? 16384 : 8192;
                    }
                    i15 = i12 & 16;
                    if (i15 == 0) {
                        i13 |= n.c.f61245m;
                        z12 = z11;
                    } else {
                        z12 = z11;
                        if ((i10 & n.c.f61245m) == 0) {
                            i13 |= h0VarA0.P(z12) ? 131072 : 65536;
                        }
                    }
                    if ((i10 & 1572864) != 0) {
                        ewVarI = ewVar;
                        i13 |= ((i12 & 32) == 0 && h0VarA0.M(ewVarI)) ? 1048576 : 524288;
                    } else {
                        ewVarI = ewVar;
                    }
                    if ((i10 & 12582912) != 0) {
                        l1VarH = l1Var;
                        i13 |= ((i12 & 64) == 0 && h0VarA0.M(l1VarH)) ? 8388608 : 4194304;
                    } else {
                        l1VarH = l1Var;
                    }
                    i16 = i12 & 128;
                    if (i16 == 0) {
                        i13 |= 100663296;
                    } else if ((i10 & 100663296) == 0) {
                        i13 |= h0VarA0.M(g8Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    i17 = i12 & 256;
                    if (i17 != 0) {
                        if ((i10 & 805306368) == 0) {
                            i18 = i17;
                            i13 |= h0VarA0.M(jVar) ? 536870912 : 268435456;
                        }
                        i19 = i12 & 512;
                        if (i19 != 0) {
                            i21 = i11 | 6;
                            i20 = i19;
                        } else if ((i11 & 6) == 0) {
                            i20 = i19;
                            i21 = i11 | (h0VarA0.t0(function2) ? 4 : 2);
                        } else {
                            i20 = i19;
                            i21 = i11;
                        }
                        if ((i12 & 1024) != 0) {
                            i21 |= 48;
                        } else if ((i11 & 48) == 0) {
                            i21 |= h0VarA0.t0(function22) ? 32 : 16;
                        }
                        i22 = i21;
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i22 & 19) == 18) ? false : true, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var4 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i15 != 0) {
                                    z12 = true;
                                }
                                if ((i12 & 32) != 0) {
                                    ewVarI = jw.f23983a.i(h0VarA0, 6);
                                    i13 &= -3670017;
                                }
                                if ((i12 & 64) != 0) {
                                    l1VarH = jw.h(jw.f23983a, ewVarI.a(z12, z10), 0.0f, 2, null);
                                    i13 &= -29360129;
                                }
                                androidx.compose.foundation.layout.g8 g8VarM = i16 != 0 ? jw.f23983a.m() : g8Var;
                                androidx.compose.foundation.interaction.j jVar5 = i18 != 0 ? null : jVar;
                                if (i20 != 0) {
                                    g0Var2 = g0Var4;
                                    z13 = z12;
                                    ewVar2 = ewVarI;
                                    jVar3 = jVar5;
                                    function2E = androidx.compose.runtime.internal.a0.e(-643804033, true, new d(z10), h0VarA0, 54);
                                    g8Var3 = g8VarM;
                                } else {
                                    g0Var2 = g0Var4;
                                    z13 = z12;
                                    ewVar2 = ewVarI;
                                    g8Var3 = g8VarM;
                                    jVar3 = jVar5;
                                    function2E = function2;
                                }
                                l1Var3 = l1VarH;
                            } else {
                                h0VarA0.E();
                                if ((i12 & 32) != 0) {
                                    i13 &= -3670017;
                                }
                                if ((i12 & 64) != 0) {
                                    i13 &= -29360129;
                                }
                                jVar3 = jVar;
                                z13 = z12;
                                ewVar2 = ewVarI;
                                l1Var3 = l1VarH;
                                g8Var3 = g8Var;
                                function2E = function2;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1532041126, i13, i22, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:222)");
                            }
                            if (jVar3 == null) {
                                h0VarA0.N(-1579561419);
                                Object objR0 = h0VarA0.r0();
                                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = androidx.compose.foundation.interaction.i.a();
                                    h0VarA0.h0(objR0);
                                }
                                jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                h0VarA0.J();
                            } else {
                                h0VarA0.N(-882238238);
                                h0VarA0.J();
                                jVar4 = jVar3;
                            }
                            long jB = ewVar2.b(z13, z10);
                            int i23 = i13;
                            long jC = ewVar2.c(z13, z10);
                            boolean z14 = z13;
                            androidx.compose.ui.g0 g0Var5 = g0Var2;
                            androidx.compose.ui.g0 g0VarC = C(androidx.compose.foundation.layout.f9.q(fyVar, g0Var5, 1.0f, false, 2, null), z10, B(jVar4, h0VarA0, 0));
                            t3 t3Var = t3.f27369a;
                            androidx.compose.ui.g0 g0VarA = androidx.compose.foundation.layout.u9.a(g0VarC, t3Var.v(), t3Var.u());
                            Object objR02 = h0VarA0.r0();
                            if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR02 = new ow();
                                h0VarA0.h0(objR02);
                            }
                            ew ewVar3 = ewVar2;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24 = function2E;
                            androidx.compose.foundation.layout.g8 g8Var4 = g8Var3;
                            t10.d(z10, function0, androidx.compose.ui.semantics.y.f(g0VarA, false, (Function1) objR02, 1, null), z14, j5Var, jB, jC, 0.0f, 0.0f, l1Var3, jVar4, androidx.compose.runtime.internal.a0.e(-1208080836, true, new e(function2E, function22, g8Var3), h0VarA0, 54), h0VarA0, ((i23 >> 3) & 126) | ((i23 >> 6) & 7168) | ((i23 << 3) & 57344) | (1879048192 & (i23 << 6)), 48, androidx.media3.exoplayer.i5.R0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            z12 = z14;
                            l1Var2 = l1Var3;
                            ewVarI = ewVar3;
                            function23 = function24;
                            g8Var2 = g8Var4;
                            jVar2 = jVar3;
                            g0Var3 = g0Var5;
                        } else {
                            h0VarA0.E();
                            g8Var2 = g8Var;
                            function23 = function2;
                            l1Var2 = l1VarH;
                            g0Var3 = g0Var2;
                            jVar2 = jVar;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.pw
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return uw.s(fyVar, z10, function0, j5Var, g0Var3, z12, ewVarI, l1Var2, g8Var2, jVar2, function23, function22, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 805306368;
                    i18 = i17;
                    i19 = i12 & 512;
                    if (i19 != 0) {
                    }
                    if ((i12 & 1024) != 0) {
                    }
                    i22 = i21;
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i22 & 19) == 18) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                g0Var2 = g0Var;
                i15 = i12 & 16;
                if (i15 == 0) {
                }
                if ((i10 & 1572864) != 0) {
                }
                if ((i10 & 12582912) != 0) {
                }
                i16 = i12 & 128;
                if (i16 == 0) {
                }
                i17 = i12 & 256;
                if (i17 != 0) {
                }
                i18 = i17;
                i19 = i12 & 512;
                if (i19 != 0) {
                }
                if ((i12 & 1024) != 0) {
                }
                i22 = i21;
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i22 & 19) == 18) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            i14 = i12 & 8;
            if (i14 != 0) {
            }
            g0Var2 = g0Var;
            i15 = i12 & 16;
            if (i15 == 0) {
            }
            if ((i10 & 1572864) != 0) {
            }
            if ((i10 & 12582912) != 0) {
            }
            i16 = i12 & 128;
            if (i16 == 0) {
            }
            i17 = i12 & 256;
            if (i17 != 0) {
            }
            i18 = i17;
            i19 = i12 & 512;
            if (i19 != 0) {
            }
            if ((i12 & 1024) != 0) {
            }
            i22 = i21;
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i22 & 19) == 18) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        if ((i12 & 4) == 0) {
        }
        i14 = i12 & 8;
        if (i14 != 0) {
        }
        g0Var2 = g0Var;
        i15 = i12 & 16;
        if (i15 == 0) {
        }
        if ((i10 & 1572864) != 0) {
        }
        if ((i10 & 12582912) != 0) {
        }
        i16 = i12 & 128;
        if (i16 == 0) {
        }
        i17 = i12 & 256;
        if (i17 != 0) {
        }
        i18 = i17;
        i19 = i12 & 512;
        if (i19 != 0) {
        }
        if ((i12 & 1024) != 0) {
        }
        i22 = i21;
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i22 & 19) == 18) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(km kmVar, boolean z10, Function1 function1, androidx.compose.ui.graphics.j5 j5Var, androidx.compose.ui.g0 g0Var, boolean z11, ew ewVar, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.interaction.j jVar, Function2 function2, Function2 function22, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        n(kmVar, z10, function1, j5Var, g0Var, z11, ewVar, l1Var, g8Var, jVar, function2, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.n.f35988b.getClass();
        androidx.compose.ui.semantics.h0.U1(k0Var, androidx.compose.ui.semantics.n.f35992f);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(fy fyVar, boolean z10, Function0 function0, androidx.compose.ui.graphics.j5 j5Var, androidx.compose.ui.g0 g0Var, boolean z11, ew ewVar, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.interaction.j jVar, Function2 function2, Function2 function22, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        p(fyVar, z10, function0, j5Var, g0Var, z11, ewVar, l1Var, g8Var, jVar, function2, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(km kmVar, boolean z10, Function1 function1, androidx.compose.ui.graphics.j5 j5Var, androidx.compose.ui.g0 g0Var, boolean z11, ew ewVar, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.interaction.j jVar, Function2 function2, Function2 function22, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        m(kmVar, z10, function1, j5Var, g0Var, z11, ewVar, l1Var, jVar, function2, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(fy fyVar, boolean z10, Function0 function0, androidx.compose.ui.graphics.j5 j5Var, androidx.compose.ui.g0 g0Var, boolean z11, ew ewVar, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.interaction.j jVar, Function2 function2, Function2 function22, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        o(fyVar, z10, function0, j5Var, g0Var, z11, ewVar, l1Var, jVar, function2, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][_]]")
    @androidx.compose.runtime.q
    public static final void v(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final androidx.compose.foundation.layout.g8 g8Var, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1069265073);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function22) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.M(g8Var) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1069265073, i11, -1, "androidx.compose.material3.SegmentedButtonContent (SegmentedButton.kt:386)");
            }
            androidx.compose.ui.e eVarI = androidx.compose.ui.e.f31990a.i();
            androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.d8.q(androidx.compose.ui.g0.O, g8Var);
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(eVarI, false);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarQ);
            g.a aVar = androidx.compose.ui.node.g.S;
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
            q50.o(ma0.e(c0.x1.f68254a.i(), h0VarA0, 6), androidx.compose.runtime.internal.a0.e(-1372614088, true, new g(function2, function22, jm.b(c0.h1.FastSpatial, h0VarA0, 6)), h0VarA0, 54), h0VarA0, 48);
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.tw
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return uw.w(function2, function22, g8Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(Function2 function2, Function2 function22, androidx.compose.foundation.layout.g8 g8Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        v(function2, function22, g8Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void x(@qd.m androidx.compose.ui.g0 g0Var, float f10, @qd.l final Function3<? super fy, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2041406825);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.R(f10) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.t0(function3) ? 256 : 128;
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            if (i14 != 0) {
                f10 = jw.f23983a.l();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2041406825, i12, -1, "androidx.compose.material3.SingleChoiceSegmentedButtonRow (SegmentedButton.kt:331)");
            }
            androidx.compose.ui.g0 g0VarD = androidx.compose.foundation.layout.x6.d(androidx.compose.foundation.layout.u9.b(androidx.compose.foundation.selection.c.b(g0Var), 0.0f, c0.x1.f68254a.a(), 1, null), androidx.compose.foundation.layout.z6.Min);
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.G(-f10), androidx.compose.ui.e.f31990a.q(), h0VarA0, 48);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarD);
            g.a aVar = androidx.compose.ui.node.g.S;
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
            Function2 function2A = androidx.compose.material.n.a(aVar, h0VarA0, f1VarE, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
            androidx.compose.foundation.layout.h9 h9Var = androidx.compose.foundation.layout.h9.f10034a;
            Object objR0 = h0VarA0.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new gy(h9Var);
                h0VarA0.h0(objR0);
            }
            function3.r((gy) objR0, h0VarA0, Integer.valueOf(((i12 >> 3) & org.objectweb.asm.w.Y1) | 6));
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        final androidx.compose.ui.g0 g0Var2 = g0Var;
        final float f11 = f10;
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.kw
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return uw.y(g0Var2, f11, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(androidx.compose.ui.g0 g0Var, float f10, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        x(g0Var, f10, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}