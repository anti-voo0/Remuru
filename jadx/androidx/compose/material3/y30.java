package androidx.compose.material3;

import androidx.compose.material3.y30;
import androidx.compose.runtime.h0;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TabRow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a}\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u001e\b\u0002\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b2\u0013\b\u0002\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\n2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a}\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u001e\b\u0002\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b2\u0013\b\u0002\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\n2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u0012\u0010\u0011\u001a\u009b\u0001\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u001e\b\u0002\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b2\u0013\b\u0002\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\n2\b\b\u0002\u0010\u0017\u001a\u00020\u00152\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u009b\u0001\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u001e\b\u0002\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b2\u0013\b\u0002\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\n2\b\b\u0002\u0010\u0017\u001a\u00020\u00152\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u001a\u0010\u0019\u001ak\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\n2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\nH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u008b\u0001\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\n2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\nH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a{\u0010$\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042,\u0010\f\u001a(\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020 0\u001f¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\n2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\nH\u0003¢\u0006\u0004\b$\u0010\u001c\u001a\u009d\u0001\u0010%\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002,\u0010\f\u001a(\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020 0\u001f¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0013\b\u0002\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\n2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b%\u0010&\u001a\u0091\u0001\u0010'\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u001e\b\u0002\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b2\u0013\b\u0002\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\n2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b'\u0010(\u001a\u0091\u0001\u0010)\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u001e\b\u0002\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b2\u0013\b\u0002\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\n2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b)\u0010(\u001a\u008d\u0001\u0010*\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042.\b\u0002\u0010\f\u001a(\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020 0\u001f¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n2\u0013\b\u0002\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\n2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b*\u0010\u0011\u001a\u0097\u0001\u0010+\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00152.\b\u0002\u0010\f\u001a(\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020 0\u001f¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n2\u0013\b\u0002\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\n2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"", "selectedTabIndex", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/h2;", "containerColor", "contentColor", "Lkotlin/Function1;", "Landroidx/compose/material3/x20;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "indicator", "Lkotlin/Function0;", "divider", "tabs", "q", "(ILandroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "C", "Landroidx/compose/foundation/m6;", "scrollState", "Landroidx/compose/ui/unit/i;", "edgePadding", "minTabWidth", "m", "(ILandroidx/compose/ui/g0;Landroidx/compose/foundation/m6;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "y", "F", "(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "t", "(ILandroidx/compose/ui/g0;JJFFLandroidx/compose/foundation/m6;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "", "Landroidx/compose/material3/f30;", "Lkotlin/ParameterName;", "name", "tabPositions", "H", "v", "(ILkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/m6;Landroidx/compose/runtime/h0;II)V", "n", "(ILandroidx/compose/ui/g0;Landroidx/compose/foundation/m6;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "z", "E", "s", "(ILandroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class y30 {

    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<x20, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f29051a;

        a(int i10) {
            this.f29051a = i10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(x20 x20Var, androidx.compose.runtime.h0 h0Var, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = ((i10 & 8) == 0 ? h0Var.M(x20Var) : h0Var.t0(x20Var) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if (!h0Var.r((i11 & 19) != 18, i11 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(835301263, i11, -1, "androidx.compose.material3.PrimaryScrollableTabRow.<anonymous> (TabRow.kt:261)");
            }
            k30 k30Var = k30.f24185a;
            androidx.compose.ui.g0 g0VarB = x20Var.b(androidx.compose.ui.g0.O, this.f29051a, true);
            androidx.compose.ui.unit.i.f37235b.getClass();
            k30Var.f(g0VarB, androidx.compose.ui.unit.i.f37238e, 0.0f, 0L, null, h0Var, 196656, 28);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(x20 x20Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(x20Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<x20, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f29052a;

        b(int i10) {
            this.f29052a = i10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(x20 x20Var, androidx.compose.runtime.h0 h0Var, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = ((i10 & 8) == 0 ? h0Var.M(x20Var) : h0Var.t0(x20Var) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if (!h0Var.r((i11 & 19) != 18, i11 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1872002465, i11, -1, "androidx.compose.material3.PrimaryScrollableTabRow.<anonymous> (TabRow.kt:1197)");
            }
            k30 k30Var = k30.f24185a;
            androidx.compose.ui.g0 g0VarB = x20Var.b(androidx.compose.ui.g0.O, this.f29052a, true);
            androidx.compose.ui.unit.i.f37235b.getClass();
            k30Var.f(g0VarB, androidx.compose.ui.unit.i.f37238e, 0.0f, 0L, null, h0Var, 196656, 28);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(x20 x20Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(x20Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function3<x20, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f29053a;

        c(int i10) {
            this.f29053a = i10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(x20 x20Var, androidx.compose.runtime.h0 h0Var, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = ((i10 & 8) == 0 ? h0Var.M(x20Var) : h0Var.t0(x20Var) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if (!h0Var.r((i11 & 19) != 18, i11 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1338273762, i11, -1, "androidx.compose.material3.PrimaryTabRow.<anonymous> (TabRow.kt:155)");
            }
            k30 k30Var = k30.f24185a;
            androidx.compose.ui.g0 g0VarB = x20Var.b(androidx.compose.ui.g0.O, this.f29053a, true);
            androidx.compose.ui.unit.i.f37235b.getClass();
            k30Var.f(g0VarB, androidx.compose.ui.unit.i.f37238e, 0.0f, 0L, null, h0Var, 196656, 28);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(x20 x20Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(x20Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function3<List<? extends f30>, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f29054a;

        d(int i10) {
            this.f29054a = i10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(List<f30> list, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-720441215, i10, -1, "androidx.compose.material3.ScrollableTabRow.<anonymous> (TabRow.kt:1407)");
            }
            k30 k30Var = k30.f24185a;
            k30Var.h(k30Var.t(androidx.compose.ui.g0.O, list.get(this.f29054a)), 0.0f, 0L, h0Var, 3072, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(List<? extends f30> list, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(list, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowKt$ScrollableTabRowImpl$1\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1427:1\n607#2:1428\n604#2,6:1429\n1282#3,3:1435\n1285#3,3:1439\n1282#3,6:1442\n1282#3,6:1448\n1282#3,6:1492\n1247#3,6:1503\n605#4:1438\n70#5:1454\n66#5,10:1455\n77#5:1543\n79#6,6:1465\n86#6,3:1480\n89#6,2:1489\n165#6,5:1498\n79#6,6:1509\n86#6,3:1524\n89#6,2:1533\n93#6:1538\n171#6:1539\n93#6:1542\n347#7,9:1471\n356#7:1491\n347#7,9:1515\n356#7,3:1535\n357#7,2:1540\n4206#8,6:1483\n4206#8,6:1527\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowKt$ScrollableTabRowImpl$1\n*L\n524#1:1428\n524#1:1429,6\n524#1:1435,3\n524#1:1439,3\n530#1:1442,6\n538#1:1448,6\n579#1:1492,6\n571#1:1503,6\n524#1:1438\n569#1:1454\n569#1:1455,10\n569#1:1543\n569#1:1465,6\n569#1:1480,3\n569#1:1489,2\n571#1:1498,5\n571#1:1509,6\n571#1:1524,3\n571#1:1533,2\n571#1:1538\n571#1:1539\n569#1:1542\n569#1:1471,9\n569#1:1491\n571#1:1515,9\n571#1:1535,3\n569#1:1540,2\n569#1:1483,6\n571#1:1527,6\n*E\n"})
    static final class e implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.m6 f29055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f29056b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f29057c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f29058d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f29059e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f29060f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function3<x20, androidx.compose.runtime.h0, Integer, Unit> f29061g;

        /* JADX INFO: compiled from: TabRow.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function3<x20, androidx.compose.runtime.h0, Integer, Unit> f29062a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f29063b;

            /* JADX WARN: Multi-variable type inference failed */
            a(Function3<? super x20, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, c cVar) {
                this.f29062a = function3;
                this.f29063b = cVar;
            }

            @androidx.compose.runtime.q
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(509386037, i10, -1, "androidx.compose.material3.ScrollableTabRowImpl.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:571)");
                }
                this.f29062a.r(this.f29063b, h0Var, 6);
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

        /* JADX INFO: compiled from: TabRow.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowKt$ScrollableTabRowImpl$1$1$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntList.kt\nandroidx/collection/IntListKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1427:1\n269#2,3:1428\n34#2,6:1431\n272#2:1437\n150#2,3:1438\n34#2,6:1441\n153#2:1447\n34#2,6:1449\n150#2,3:1459\n34#2,6:1462\n153#2:1468\n70#2,4:1469\n75#2:1474\n34#2,6:1475\n905#3:1448\n68#4:1455\n52#4:1456\n49#4:1458\n49#4:1473\n113#5:1457\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowKt$ScrollableTabRowImpl$1$1$2$1\n*L\n583#1:1428,3\n583#1:1431,6\n583#1:1437\n595#1:1438,3\n595#1:1441,6\n595#1:1447\n599#1:1449,6\n618#1:1459,3\n618#1:1462,6\n618#1:1468\n631#1:1469,4\n631#1:1474\n636#1:1475,6\n598#1:1448\n609#1:1455\n609#1:1456\n612#1:1458\n633#1:1473\n609#1:1457\n*E\n"})
        static final class b implements androidx.compose.ui.layout.m1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ float f29064a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ float f29065b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ c f29066c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f29067d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ st f29068e;

            b(float f10, float f11, c cVar, int i10, st stVar) {
                this.f29064a = f10;
                this.f29065b = f11;
                this.f29066c = cVar;
                this.f29067d = i10;
                this.f29068e = stVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit g(Ref.FloatRef floatRef, float f10, List list, List list2, st stVar, androidx.compose.ui.layout.h1 h1Var, int i10, List list3, int i11, int i12, t2.a aVar) {
                floatRef.f108333a = f10;
                int size = list.size();
                for (int i13 = 0; i13 < size; i13++) {
                    t2.a.e0(aVar, (androidx.compose.ui.layout.t2) list.get(i13), h1Var.f8(floatRef.f108333a), 0, 0.0f, 4, null);
                    floatRef.f108333a = ((f30) list3.get(i13)).d() + floatRef.f108333a;
                }
                int size2 = list2.size();
                for (int i14 = 0; i14 < size2; i14++) {
                    androidx.compose.ui.layout.t2 t2Var = (androidx.compose.ui.layout.t2) list2.get(i14);
                    t2.a.e0(aVar, t2Var, Math.max(0, (h1Var.f8(((f30) list3.get(i11)).d()) - t2Var.w1()) / 2), i12 - t2Var.t1(), 0.0f, 4, null);
                }
                stVar.d(h1Var, i10, list3, i11);
                return Unit.f107790a;
            }

            @Override // androidx.compose.ui.layout.m1
            public final androidx.compose.ui.layout.g1 a(final androidx.compose.ui.layout.h1 h1Var, List<? extends List<? extends androidx.compose.ui.layout.e1>> list, long j10) {
                List<? extends androidx.compose.ui.layout.e1> list2 = list.get(0);
                List<? extends androidx.compose.ui.layout.e1> list3 = list.get(1);
                final int iF8 = h1Var.f8(this.f29064a);
                int size = list2.size();
                Integer numValueOf = 0;
                List<? extends androidx.compose.ui.layout.e1> list4 = list2;
                int size2 = list4.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    numValueOf = Integer.valueOf(Math.max(numValueOf.intValue(), list2.get(i10).r0(Integer.MAX_VALUE)));
                }
                final int iIntValue = numValueOf.intValue();
                int i11 = iF8 * 2;
                long jD = androidx.compose.ui.unit.c.d(j10, h1Var.f8(this.f29065b), 0, iIntValue, iIntValue, 2, null);
                final Ref.FloatRef floatRef = new Ref.FloatRef();
                floatRef.f108333a = this.f29064a;
                final ArrayList arrayList = new ArrayList(list2.size());
                int size3 = list4.size();
                for (int iA = 0; iA < size3; iA = androidx.compose.foundation.lazy.layout.h1.a(list2.get(iA), jD, arrayList, iA, 1)) {
                }
                androidx.collection.y1 y1Var = new androidx.collection.y1(0, 1, null);
                int size4 = list4.size();
                for (int i12 = 0; i12 < size4; i12++) {
                    y1Var.b0(list2.get(i12).Y0(Integer.MAX_VALUE));
                }
                float f10 = this.f29065b;
                final ArrayList arrayList2 = new ArrayList(size);
                int iF82 = i11;
                for (int i13 = 0; i13 < size; i13++) {
                    float fU = ((androidx.compose.ui.unit.i) ComparisonsKt.X(androidx.compose.ui.unit.i.d(f10), androidx.compose.ui.unit.i.d(h1Var.I4(((androidx.compose.ui.layout.t2) arrayList.get(i13)).w1())))).u();
                    iF82 = h1Var.f8(fU) + iF82;
                    float fU2 = ((androidx.compose.ui.unit.i) ComparisonsKt.X(androidx.compose.ui.unit.i.d(h1Var.I4(y1Var.w(i13)) - (d30.x() * 2)), androidx.compose.ui.unit.i.d(24))).u();
                    float f11 = floatRef.f108333a;
                    f30 f30Var = new f30(f11, fU, fU2, null);
                    floatRef.f108333a = f11 + fU;
                    arrayList2.add(f30Var);
                }
                this.f29066c.c(arrayList2);
                int i14 = this.f29067d;
                final ArrayList arrayList3 = new ArrayList(list3.size());
                int size5 = list3.size();
                int iA2 = 0;
                while (iA2 < size5) {
                    iA2 = androidx.compose.foundation.lazy.layout.h1.a(list3.get(iA2), androidx.compose.ui.unit.c.c(j10, 0, h1Var.f8(((f30) arrayList2.get(i14)).a()), 0, iIntValue), arrayList3, iA2, 1);
                }
                final float f12 = this.f29064a;
                final st stVar = this.f29068e;
                final int i15 = this.f29067d;
                return androidx.compose.ui.layout.h1.h8(h1Var, iF82, iIntValue, null, new Function1() { // from class: androidx.compose.material3.z30
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return y30.e.b.g(floatRef, f12, arrayList, arrayList3, stVar, h1Var, iF8, arrayList2, i15, iIntValue, (t2.a) obj);
                    }
                }, 4, null);
            }
        }

        /* JADX INFO: compiled from: TabRow.kt */
        @Metadata(d1 = {"\u0000S\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002JD\u0010\r\u001a\u00020\u0003*\u00020\u00032/\u0010\f\u001a+\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\u0002\b\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R#\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00198\u0006¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"androidx/compose/material3/y30$e$c", "Landroidx/compose/material3/x20;", "Landroidx/compose/material3/g30;", "Landroidx/compose/ui/g0;", "Lkotlin/Function4;", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "Landroidx/compose/ui/unit/c;", "", "Landroidx/compose/material3/f30;", "Landroidx/compose/ui/layout/g1;", "Lkotlin/ExtensionFunctionType;", "measure", "a", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function4;)Landroidx/compose/ui/g0;", "", "selectedTabIndex", "", "matchContentSize", "b", "(Landroidx/compose/ui/g0;IZ)Landroidx/compose/ui/g0;", "positions", "", "c", "(Ljava/util/List;)V", "Landroidx/compose/runtime/e5;", "Landroidx/compose/runtime/e5;", "f", "()Landroidx/compose/runtime/e5;", "tabPositions", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class c implements x20, g30 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final androidx.compose.runtime.e5<List<f30>> f29069a = androidx.compose.runtime.y8.g(EmptyList.f107855a, null, 2, null);

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.animation.core.z0<androidx.compose.ui.unit.i> f29070b;

            c(androidx.compose.animation.core.z0<androidx.compose.ui.unit.i> z0Var) {
                this.f29070b = z0Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final androidx.compose.ui.layout.g1 g(Function4 function4, c cVar, androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar2) {
                return (androidx.compose.ui.layout.g1) function4.H(h1Var, e1Var, cVar2, cVar.f29069a.getValue());
            }

            @Override // androidx.compose.material3.x20
            public androidx.compose.ui.g0 a(androidx.compose.ui.g0 g0Var, final Function4<? super androidx.compose.ui.layout.h1, ? super androidx.compose.ui.layout.e1, ? super androidx.compose.ui.unit.c, ? super List<f30>, ? extends androidx.compose.ui.layout.g1> function4) {
                return androidx.compose.ui.layout.v0.a(g0Var, new Function3() { // from class: androidx.compose.material3.a40
                    @Override // kotlin.jvm.functions.Function3
                    public final Object r(Object obj, Object obj2, Object obj3) {
                        return y30.e.c.g(function4, this, (androidx.compose.ui.layout.h1) obj, (androidx.compose.ui.layout.e1) obj2, (androidx.compose.ui.unit.c) obj3);
                    }
                });
            }

            @Override // androidx.compose.material3.x20
            public androidx.compose.ui.g0 b(androidx.compose.ui.g0 g0Var, int i10, boolean z10) {
                return g0Var.w3(new t20(this.f29069a, i10, z10, this.f29070b));
            }

            @Override // androidx.compose.material3.g30
            public void c(List<f30> list) {
                this.f29069a.setValue(list);
            }

            public final androidx.compose.runtime.e5<List<f30>> f() {
                return this.f29069a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        e(androidx.compose.foundation.m6 m6Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, float f10, float f11, int i10, Function3<? super x20, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f29055a = m6Var;
            this.f29056b = function2;
            this.f29057c = function22;
            this.f29058d = f10;
            this.f29059e = f11;
            this.f29060f = i10;
            this.f29061g = function3;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1878374785, i10, -1, "androidx.compose.material3.ScrollableTabRowImpl.<anonymous> (TabRow.kt:523)");
            }
            Object objR0 = h0Var.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0Var);
                h0Var.h0(objR0);
            }
            kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR0;
            c0.h1 h1Var = c0.h1.DefaultSpatial;
            androidx.compose.animation.core.z0 z0VarB = jm.b(h1Var, h0Var, 6);
            androidx.compose.animation.core.z0 z0VarB2 = jm.b(h1Var, h0Var, 6);
            boolean zM = h0Var.M(this.f29055a) | h0Var.M(r0Var);
            androidx.compose.foundation.m6 m6Var = this.f29055a;
            Object objR02 = h0Var.r0();
            if (zM || objR02 == aVar.a()) {
                objR02 = new st(m6Var, r0Var, z0VarB);
                h0Var.h0(objR02);
            }
            st stVar = (st) objR02;
            Object objR03 = h0Var.r0();
            if (objR03 == aVar.a()) {
                objR03 = new c(z0VarB2);
                h0Var.h0(objR03);
            }
            c cVar = (c) objR03;
            e.a aVar2 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.e eVarG = aVar2.g();
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f29056b;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f29057c;
            androidx.compose.foundation.m6 m6Var2 = this.f29055a;
            float f10 = this.f29058d;
            float f11 = this.f29059e;
            int i11 = this.f29060f;
            Function3<x20, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f29061g;
            g0.a aVar3 = androidx.compose.ui.g0.O;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(eVarG, false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar3);
            g.a aVar4 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar4.b();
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
            Function2 function2A = androidx.compose.material.n.a(aVar4, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar4.g());
            function2.invoke(h0Var, 0);
            List listQ = CollectionsKt.Q(function22, androidx.compose.runtime.internal.a0.e(509386037, true, new a(function3, cVar), h0Var, 54));
            androidx.compose.ui.g0 g0VarB = androidx.compose.ui.draw.l.b(androidx.compose.foundation.selection.c.b(androidx.compose.foundation.b6.e(androidx.compose.foundation.layout.u9.H(androidx.compose.foundation.layout.u9.h(aVar3, 0.0f, 1, null), aVar2.o(), false, 2, null), m6Var2, false, null, false, 14, null)));
            boolean zR = h0Var.R(f10) | h0Var.R(f11) | h0Var.T(i11) | h0Var.t0(stVar);
            Object objR04 = h0Var.r0();
            if (zR || objR04 == aVar.a()) {
                Object bVar = new b(f10, f11, cVar, i11, stVar);
                h0Var.h0(bVar);
                objR04 = bVar;
            }
            androidx.compose.ui.layout.m1 m1Var = (androidx.compose.ui.layout.m1) objR04;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2E = androidx.compose.ui.layout.s0.e(listQ);
            boolean zM2 = h0Var.M(m1Var);
            Object objR05 = h0Var.r0();
            if (zM2 || objR05 == aVar.a()) {
                objR05 = new androidx.compose.ui.layout.n1(m1Var);
                h0Var.h0(objR05);
            }
            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR05;
            int iJ2 = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU2 = h0Var.u();
            androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0Var, g0VarB);
            Function0<androidx.compose.ui.node.g> function0B2 = aVar4.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B2);
            } else {
                h0Var.v();
            }
            Function2 function2A2 = androidx.compose.material.n.a(aVar4, h0Var, f1Var, h0Var, z0VarU2);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ2))) {
                androidx.compose.material.o.a(iJ2, h0Var, iJ2, function2A2);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN2, aVar4.g());
            ((androidx.compose.runtime.internal.z) function2E).invoke(h0Var, 0);
            h0Var.y();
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

    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowKt$ScrollableTabRowWithSubcomposeImpl$1\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,1427:1\n607#2:1428\n604#2,6:1429\n1282#3,3:1435\n1285#3,3:1439\n1282#3,6:1442\n1282#3,6:1448\n605#4:1438\n70#5,6:1454\n34#5,6:1460\n34#5,6:1466\n269#5,3:1472\n34#5,6:1475\n272#5:1481\n34#5,4:1482\n39#5:1488\n269#5,3:1489\n34#5,6:1492\n272#5:1498\n68#6:1486\n52#6:1487\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowKt$ScrollableTabRowWithSubcomposeImpl$1\n*L\n837#1:1428\n837#1:1429,6\n837#1:1435,3\n837#1:1439,3\n841#1:1442,6\n854#1:1448,6\n837#1:1438\n893#1:1454,6\n907#1:1460,6\n922#1:1466,6\n861#1:1472,3\n861#1:1475,6\n861#1:1481\n874#1:1482,4\n874#1:1488\n884#1:1489,3\n884#1:1492,6\n884#1:1498\n878#1:1486\n878#1:1487\n*E\n"})
    static final class f implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.m6 f29071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f29072b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f29073c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f29074d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function3<List<f30>, androidx.compose.runtime.h0, Integer, Unit> f29075e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f29076f;

        /* JADX INFO: compiled from: TabRow.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function3<List<f30>, androidx.compose.runtime.h0, Integer, Unit> f29077a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ List<f30> f29078b;

            /* JADX WARN: Multi-variable type inference failed */
            a(Function3<? super List<f30>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, List<f30> list) {
                this.f29077a = function3;
                this.f29078b = list;
            }

            @androidx.compose.runtime.q
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(2125766411, i10, -1, "androidx.compose.material3.ScrollableTabRowWithSubcomposeImpl.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:920)");
                }
                this.f29077a.r(this.f29078b, h0Var, 0);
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
        f(androidx.compose.foundation.m6 m6Var, float f10, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function3<? super List<f30>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, int i10) {
            this.f29071a = m6Var;
            this.f29072b = f10;
            this.f29073c = function2;
            this.f29074d = function22;
            this.f29075e = function3;
            this.f29076f = i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final androidx.compose.ui.layout.g1 i(float f10, Function2 function2, final Function2 function22, final st stVar, final int i10, final Function3 function3, final androidx.compose.ui.layout.n3 n3Var, final androidx.compose.ui.unit.c cVar) {
            int iF8 = n3Var.f8(k30.f24185a.q());
            final int iF82 = n3Var.f8(f10);
            List<androidx.compose.ui.layout.e1> listW6 = n3Var.w6(h40.Tabs, function2);
            Integer numValueOf = 0;
            List<androidx.compose.ui.layout.e1> list = listW6;
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                numValueOf = Integer.valueOf(Math.max(numValueOf.intValue(), listW6.get(i11).r0(Integer.MAX_VALUE)));
            }
            final int iIntValue = numValueOf.intValue();
            long jD = androidx.compose.ui.unit.c.d(cVar.x(), iF8, 0, iIntValue, iIntValue, 2, null);
            final ArrayList arrayList = new ArrayList();
            final ArrayList arrayList2 = new ArrayList();
            int size2 = list.size();
            for (int i12 = 0; i12 < size2; i12++) {
                androidx.compose.ui.layout.e1 e1Var = listW6.get(i12);
                androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(jD);
                float fI4 = n3Var.I4(Math.min(e1Var.Y0(t2VarZ0.t1()), t2VarZ0.w1())) - (d30.x() * 2);
                arrayList.add(t2VarZ0);
                arrayList2.add(androidx.compose.ui.unit.i.d(fI4));
            }
            Integer numValueOf2 = Integer.valueOf(iF82 * 2);
            int size3 = arrayList.size();
            for (int i13 = 0; i13 < size3; i13++) {
                numValueOf2 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList.get(i13)).w1() + numValueOf2.intValue());
            }
            final int iIntValue2 = numValueOf2.intValue();
            return androidx.compose.ui.layout.h1.h8(n3Var, iIntValue2, iIntValue, null, new Function1() { // from class: androidx.compose.material3.b40
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return y30.f.j(iF82, arrayList, n3Var, function22, stVar, i10, arrayList2, cVar, iIntValue2, iIntValue, function3, (t2.a) obj);
                }
            }, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit j(int i10, List list, androidx.compose.ui.layout.n3 n3Var, Function2 function2, st stVar, int i11, List list2, androidx.compose.ui.unit.c cVar, int i12, int i13, Function3 function3, t2.a aVar) {
            ArrayList arrayList = new ArrayList();
            int size = list.size();
            int iW1 = i10;
            for (int i14 = 0; i14 < size; i14++) {
                androidx.compose.ui.layout.t2 t2Var = (androidx.compose.ui.layout.t2) list.get(i14);
                t2.a.e0(aVar, t2Var, iW1, 0, 0.0f, 4, null);
                arrayList.add(new f30(n3Var.I4(iW1), n3Var.I4(t2Var.w1()), ((androidx.compose.ui.unit.i) list2.get(i14)).u(), null));
                iW1 += t2Var.w1();
            }
            List<androidx.compose.ui.layout.e1> listW6 = n3Var.w6(h40.Divider, function2);
            int size2 = listW6.size();
            for (int i15 = 0; i15 < size2; i15++) {
                androidx.compose.ui.layout.t2 t2VarZ0 = listW6.get(i15).Z0(androidx.compose.ui.unit.c.d(cVar.x(), i12, i12, 0, 0, 8, null));
                t2.a.e0(aVar, t2VarZ0, 0, i13 - t2VarZ0.t1(), 0.0f, 4, null);
            }
            List<androidx.compose.ui.layout.e1> listW62 = n3Var.w6(h40.Indicator, new androidx.compose.runtime.internal.z(2125766411, true, new a(function3, arrayList)));
            int size3 = listW62.size();
            for (int i16 = 0; i16 < size3; i16++) {
                t2.a.e0(aVar, listW62.get(i16).Z0(androidx.compose.ui.unit.c.f37204b.c(i12, i13)), 0, 0, 0.0f, 4, null);
            }
            stVar.d(n3Var, i10, arrayList, i11);
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void h(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2077251399, i10, -1, "androidx.compose.material3.ScrollableTabRowWithSubcomposeImpl.<anonymous> (TabRow.kt:836)");
            }
            Object objR0 = h0Var.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0Var);
                h0Var.h0(objR0);
            }
            kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR0;
            androidx.compose.animation.core.z0 z0VarB = jm.b(c0.h1.DefaultSpatial, h0Var, 6);
            boolean zM = h0Var.M(this.f29071a) | h0Var.M(r0Var);
            androidx.compose.foundation.m6 m6Var = this.f29071a;
            Object objR02 = h0Var.r0();
            if (zM || objR02 == aVar.a()) {
                objR02 = new st(m6Var, r0Var, z0VarB);
                h0Var.h0(objR02);
            }
            final st stVar = (st) objR02;
            androidx.compose.ui.g0 g0VarB = androidx.compose.ui.draw.l.b(androidx.compose.foundation.selection.c.b(androidx.compose.foundation.b6.e(androidx.compose.foundation.layout.u9.H(androidx.compose.foundation.layout.u9.h(androidx.compose.ui.g0.O, 0.0f, 1, null), androidx.compose.ui.e.f31990a.o(), false, 2, null), this.f29071a, false, null, false, 14, null)));
            boolean zR = h0Var.R(this.f29072b) | h0Var.M(this.f29073c) | h0Var.M(this.f29074d) | h0Var.M(this.f29075e) | h0Var.t0(stVar) | h0Var.T(this.f29076f);
            final float f10 = this.f29072b;
            final Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f29073c;
            final Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f29074d;
            final int i11 = this.f29076f;
            final Function3<List<f30>, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f29075e;
            Object objR03 = h0Var.r0();
            if (zR || objR03 == aVar.a()) {
                Object obj = new Function2() { // from class: androidx.compose.material3.c40
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return y30.f.i(f10, function2, function22, stVar, i11, function3, (androidx.compose.ui.layout.n3) obj2, (androidx.compose.ui.unit.c) obj3);
                    }
                };
                h0Var.h0(obj);
                objR03 = obj;
            }
            androidx.compose.ui.layout.k3.a(g0VarB, (Function2) objR03, h0Var, 0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            h(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class g implements Function3<x20, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f29079a;

        g(int i10) {
            this.f29079a = i10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(x20 x20Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if ((i10 & 6) == 0) {
                i10 |= (i10 & 8) == 0 ? h0Var.M(x20Var) : h0Var.t0(x20Var) ? 4 : 2;
            }
            if (!h0Var.r((i10 & 19) != 18, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(610355265, i10, -1, "androidx.compose.material3.SecondaryScrollableTabRow.<anonymous> (TabRow.kt:332)");
            }
            k30.f24185a.h(x20Var.b(androidx.compose.ui.g0.O, this.f29079a, false), 0.0f, 0L, h0Var, 3072, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(x20 x20Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(x20Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class h implements Function3<x20, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f29080a;

        h(int i10) {
            this.f29080a = i10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(x20 x20Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if ((i10 & 6) == 0) {
                i10 |= (i10 & 8) == 0 ? h0Var.M(x20Var) : h0Var.t0(x20Var) ? 4 : 2;
            }
            if (!h0Var.r((i10 & 19) != 18, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(407893741, i10, -1, "androidx.compose.material3.SecondaryScrollableTabRow.<anonymous> (TabRow.kt:1229)");
            }
            k30.f24185a.h(x20Var.b(androidx.compose.ui.g0.O, this.f29080a, false), 0.0f, 0L, h0Var, 3072, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(x20 x20Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(x20Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class i implements Function3<x20, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f29081a;

        i(int i10) {
            this.f29081a = i10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(x20 x20Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if ((i10 & 6) == 0) {
                i10 |= (i10 & 8) == 0 ? h0Var.M(x20Var) : h0Var.t0(x20Var) ? 4 : 2;
            }
            if (!h0Var.r((i10 & 19) != 18, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(959948692, i10, -1, "androidx.compose.material3.SecondaryTabRow.<anonymous> (TabRow.kt:207)");
            }
            k30.f24185a.h(x20Var.b(androidx.compose.ui.g0.O, this.f29081a, false), 0.0f, 0L, h0Var, 3072, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(x20 x20Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(x20Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class j implements Function3<List<? extends f30>, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f29082a;

        j(int i10) {
            this.f29082a = i10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(List<f30> list, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(906699528, i10, -1, "androidx.compose.material3.TabRow.<anonymous> (TabRow.kt:1340)");
            }
            if (this.f29082a < list.size()) {
                h0Var.N(436390614);
                k30 k30Var = k30.f24185a;
                k30Var.h(k30Var.t(androidx.compose.ui.g0.O, list.get(this.f29082a)), 0.0f, 0L, h0Var, 3072, 6);
                h0Var.J();
            } else {
                h0Var.N(436548218);
                h0Var.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(List<? extends f30> list, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(list, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowKt$TabRowImpl$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1427:1\n1282#2,6:1428\n1282#2,6:1434\n1247#2,6:1445\n165#3,5:1440\n79#3,6:1451\n86#3,3:1466\n89#3,2:1475\n93#3:1480\n171#3:1481\n347#4,9:1457\n356#4,3:1477\n4206#5,6:1469\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowKt$TabRowImpl$1\n*L\n407#1:1428,6\n442#1:1434,6\n439#1:1445,6\n439#1:1440,5\n439#1:1451,6\n439#1:1466,3\n439#1:1475,2\n439#1:1480\n439#1:1481\n439#1:1457,9\n439#1:1477,3\n439#1:1469,6\n*E\n"})
    static final class k implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f29083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f29084b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<x20, androidx.compose.runtime.h0, Integer, Unit> f29085c;

        /* JADX INFO: compiled from: TabRow.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function3<x20, androidx.compose.runtime.h0, Integer, Unit> f29086a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f29087b;

            /* JADX WARN: Multi-variable type inference failed */
            a(Function3<? super x20, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, c cVar) {
                this.f29086a = function3;
                this.f29087b = cVar;
            }

            @androidx.compose.runtime.q
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1333331860, i10, -1, "androidx.compose.material3.TabRowImpl.<anonymous>.<anonymous> (TabRow.kt:440)");
                }
                this.f29086a.r(this.f29087b, h0Var, 6);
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

        /* JADX INFO: compiled from: TabRow.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowKt$TabRowImpl$1$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1427:1\n269#2,3:1428\n34#2,6:1431\n272#2:1437\n150#2,3:1442\n34#2,6:1445\n153#2:1451\n150#2,3:1452\n34#2,6:1455\n153#2:1461\n150#2,3:1462\n34#2,6:1465\n153#2:1471\n70#2,6:1472\n34#2,6:1478\n34#2,6:1484\n68#3:1438\n52#3:1439\n68#3:1441\n113#4:1440\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowKt$TabRowImpl$1$2$1\n*L\n450#1:1428,3\n450#1:1431,6\n450#1:1437\n468#1:1442,3\n468#1:1445,6\n468#1:1451\n480#1:1452,3\n480#1:1455,6\n480#1:1461\n483#1:1462,3\n483#1:1465,6\n483#1:1471\n495#1:1472,6\n499#1:1478,6\n503#1:1484,6\n459#1:1438\n459#1:1439\n463#1:1441\n461#1:1440\n*E\n"})
        static final class b implements androidx.compose.ui.layout.m1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c f29088a;

            b(c cVar) {
                this.f29088a = cVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit g(List list, List list2, List list3, Ref.IntRef intRef, int i10, t2.a aVar) {
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    t2.a.e0(aVar, (androidx.compose.ui.layout.t2) list.get(i11), i11 * intRef.f108334a, 0, 0.0f, 4, null);
                }
                int size2 = list2.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    androidx.compose.ui.layout.t2 t2Var = (androidx.compose.ui.layout.t2) list2.get(i12);
                    t2.a.e0(aVar, t2Var, 0, i10 - t2Var.t1(), 0.0f, 4, null);
                }
                int size3 = list3.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    androidx.compose.ui.layout.t2 t2Var2 = (androidx.compose.ui.layout.t2) list3.get(i13);
                    t2.a.e0(aVar, t2Var2, 0, i10 - t2Var2.t1(), 0.0f, 4, null);
                }
                return Unit.f107790a;
            }

            @Override // androidx.compose.ui.layout.m1
            public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends List<? extends androidx.compose.ui.layout.e1>> list, long j10) {
                androidx.compose.ui.layout.h1 h1Var2 = h1Var;
                List<? extends androidx.compose.ui.layout.e1> list2 = list.get(0);
                List<? extends androidx.compose.ui.layout.e1> list3 = list.get(1);
                int i10 = 2;
                List<? extends androidx.compose.ui.layout.e1> list4 = list.get(2);
                int iP = androidx.compose.ui.unit.c.p(j10);
                int size = list2.size();
                final Ref.IntRef intRef = new Ref.IntRef();
                if (size > 0) {
                    intRef.f108334a = iP / size;
                }
                Integer numValueOf = 0;
                List<? extends androidx.compose.ui.layout.e1> list5 = list2;
                int size2 = list5.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    numValueOf = Integer.valueOf(Math.max(list2.get(i11).r0(intRef.f108334a), numValueOf.intValue()));
                }
                final int iIntValue = numValueOf.intValue();
                c cVar = this.f29088a;
                ArrayList arrayList = new ArrayList(size);
                int i12 = 0;
                while (i12 < size) {
                    arrayList.add(new f30(i12 * h1Var2.I4(intRef.f108334a), h1Var2.I4(intRef.f108334a), ((androidx.compose.ui.unit.i) ComparisonsKt.X(androidx.compose.ui.unit.i.d(h1Var2.I4(Math.min(list2.get(i12).Y0(iIntValue), intRef.f108334a)) - (d30.x() * i10)), androidx.compose.ui.unit.i.d(24))).u(), null));
                    i12++;
                    h1Var2 = h1Var;
                    iP = iP;
                    i10 = 2;
                }
                int i13 = iP;
                cVar.c(arrayList);
                final ArrayList arrayList2 = new ArrayList(list2.size());
                int size3 = list5.size();
                int iA = 0;
                while (iA < size3) {
                    androidx.compose.ui.layout.e1 e1Var = list2.get(iA);
                    int i14 = intRef.f108334a;
                    int i15 = iIntValue;
                    long jC = androidx.compose.ui.unit.c.c(j10, i14, i14, i15, iIntValue);
                    iIntValue = i15;
                    iA = androidx.compose.foundation.lazy.layout.h1.a(e1Var, jC, arrayList2, iA, 1);
                }
                final ArrayList arrayList3 = new ArrayList(list3.size());
                int size4 = list3.size();
                int iA2 = 0;
                while (iA2 < size4) {
                    iA2 = androidx.compose.foundation.lazy.layout.h1.a(list3.get(iA2), androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 11, null), arrayList3, iA2, 1);
                }
                final ArrayList arrayList4 = new ArrayList(list4.size());
                int size5 = list4.size();
                int iA3 = 0;
                while (iA3 < size5) {
                    androidx.compose.ui.layout.e1 e1Var2 = list4.get(iA3);
                    int i16 = intRef.f108334a;
                    int i17 = iIntValue;
                    iIntValue = i17;
                    iA3 = androidx.compose.foundation.lazy.layout.h1.a(e1Var2, androidx.compose.ui.unit.c.c(j10, i16, i16, 0, i17), arrayList4, iA3, 1);
                }
                return androidx.compose.ui.layout.h1.h8(h1Var, i13, iIntValue, null, new Function1() { // from class: androidx.compose.material3.d40
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return y30.k.b.g(arrayList2, arrayList3, arrayList4, intRef, iIntValue, (t2.a) obj);
                    }
                }, 4, null);
            }
        }

        /* JADX INFO: compiled from: TabRow.kt */
        @Metadata(d1 = {"\u0000S\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002JD\u0010\r\u001a\u00020\u0003*\u00020\u00032/\u0010\f\u001a+\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\u0002\b\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R#\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00198\u0006¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"androidx/compose/material3/y30$k$c", "Landroidx/compose/material3/x20;", "Landroidx/compose/material3/g30;", "Landroidx/compose/ui/g0;", "Lkotlin/Function4;", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "Landroidx/compose/ui/unit/c;", "", "Landroidx/compose/material3/f30;", "Landroidx/compose/ui/layout/g1;", "Lkotlin/ExtensionFunctionType;", "measure", "a", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function4;)Landroidx/compose/ui/g0;", "", "selectedTabIndex", "", "matchContentSize", "b", "(Landroidx/compose/ui/g0;IZ)Landroidx/compose/ui/g0;", "positions", "", "c", "(Ljava/util/List;)V", "Landroidx/compose/runtime/e5;", "Landroidx/compose/runtime/e5;", "f", "()Landroidx/compose/runtime/e5;", "tabPositions", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class c implements x20, g30 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final androidx.compose.runtime.e5<List<f30>> f29089a = androidx.compose.runtime.y8.g(EmptyList.f107855a, null, 2, null);

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.animation.core.z0<androidx.compose.ui.unit.i> f29090b;

            c(androidx.compose.animation.core.z0<androidx.compose.ui.unit.i> z0Var) {
                this.f29090b = z0Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final androidx.compose.ui.layout.g1 g(Function4 function4, c cVar, androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar2) {
                return (androidx.compose.ui.layout.g1) function4.H(h1Var, e1Var, cVar2, cVar.f29089a.getValue());
            }

            @Override // androidx.compose.material3.x20
            public androidx.compose.ui.g0 a(androidx.compose.ui.g0 g0Var, final Function4<? super androidx.compose.ui.layout.h1, ? super androidx.compose.ui.layout.e1, ? super androidx.compose.ui.unit.c, ? super List<f30>, ? extends androidx.compose.ui.layout.g1> function4) {
                return androidx.compose.ui.layout.v0.a(g0Var, new Function3() { // from class: androidx.compose.material3.e40
                    @Override // kotlin.jvm.functions.Function3
                    public final Object r(Object obj, Object obj2, Object obj3) {
                        return y30.k.c.g(function4, this, (androidx.compose.ui.layout.h1) obj, (androidx.compose.ui.layout.e1) obj2, (androidx.compose.ui.unit.c) obj3);
                    }
                });
            }

            @Override // androidx.compose.material3.x20
            public androidx.compose.ui.g0 b(androidx.compose.ui.g0 g0Var, int i10, boolean z10) {
                return g0Var.w3(new t20(this.f29089a, i10, z10, this.f29090b));
            }

            @Override // androidx.compose.material3.g30
            public void c(List<f30> list) {
                this.f29089a.setValue(list);
            }

            public final androidx.compose.runtime.e5<List<f30>> f() {
                return this.f29089a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        k(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function3<? super x20, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f29083a = function2;
            this.f29084b = function22;
            this.f29085c = function3;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(830280655, i10, -1, "androidx.compose.material3.TabRowImpl.<anonymous> (TabRow.kt:405)");
            }
            androidx.compose.animation.core.z0 z0VarB = jm.b(c0.h1.DefaultSpatial, h0Var, 6);
            Object objR0 = h0Var.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = new c(z0VarB);
                h0Var.h0(objR0);
            }
            c cVar = (c) objR0;
            androidx.compose.ui.g0 g0VarH = androidx.compose.foundation.layout.u9.h(androidx.compose.ui.g0.O, 0.0f, 1, null);
            List listQ = CollectionsKt.Q(this.f29083a, this.f29084b, androidx.compose.runtime.internal.a0.e(-1333331860, true, new a(this.f29085c, cVar), h0Var, 54));
            Object objR02 = h0Var.r0();
            if (objR02 == aVar.a()) {
                objR02 = new b(cVar);
                h0Var.h0(objR02);
            }
            androidx.compose.ui.layout.m1 m1Var = (androidx.compose.ui.layout.m1) objR02;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2E = androidx.compose.ui.layout.s0.e(listQ);
            Object objR03 = h0Var.r0();
            if (objR03 == aVar.a()) {
                objR03 = new androidx.compose.ui.layout.n1(m1Var);
                h0Var.h0(objR03);
            }
            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR03;
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarH);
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

    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowKt$TabRowWithSubcomposeImpl$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1427:1\n1282#2,6:1428\n70#3,6:1434\n34#3,6:1440\n34#3,6:1446\n269#3,3:1452\n34#3,6:1455\n272#3:1461\n150#3,3:1462\n34#3,6:1465\n153#3:1471\n68#4:1472\n52#4:1473\n68#4:1475\n113#5:1474\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowKt$TabRowWithSubcomposeImpl$1\n*L\n769#1:1428,6\n806#1:1434,6\n810#1:1440,6\n816#1:1446,6\n778#1:1452,3\n778#1:1455,6\n778#1:1461\n783#1:1462,3\n783#1:1465,6\n783#1:1471\n799#1:1472\n799#1:1473\n802#1:1475\n801#1:1474\n*E\n"})
    static final class l implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f29091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f29092b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<List<f30>, androidx.compose.runtime.h0, Integer, Unit> f29093c;

        /* JADX INFO: compiled from: TabRow.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function3<List<f30>, androidx.compose.runtime.h0, Integer, Unit> f29094a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ List<f30> f29095b;

            /* JADX WARN: Multi-variable type inference failed */
            a(Function3<? super List<f30>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, List<f30> list) {
                this.f29094a = function3;
                this.f29095b = list;
            }

            @androidx.compose.runtime.q
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1918742627, i10, -1, "androidx.compose.material3.TabRowWithSubcomposeImpl.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:814)");
                }
                this.f29094a.r(this.f29095b, h0Var, 0);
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
        l(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function3<? super List<f30>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f29091a = function2;
            this.f29092b = function22;
            this.f29093c = function3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final androidx.compose.ui.layout.g1 i(Function2 function2, final Function2 function22, final Function3 function3, final androidx.compose.ui.layout.n3 n3Var, final androidx.compose.ui.unit.c cVar) {
            final int iP = androidx.compose.ui.unit.c.p(cVar.x());
            List<androidx.compose.ui.layout.e1> listW6 = n3Var.w6(h40.Tabs, function2);
            int size = listW6.size();
            final Ref.IntRef intRef = new Ref.IntRef();
            if (size > 0) {
                intRef.f108334a = iP / size;
            }
            Integer numValueOf = 0;
            List<androidx.compose.ui.layout.e1> list = listW6;
            int size2 = list.size();
            for (int i10 = 0; i10 < size2; i10++) {
                numValueOf = Integer.valueOf(Math.max(listW6.get(i10).r0(intRef.f108334a), numValueOf.intValue()));
            }
            final int iIntValue = numValueOf.intValue();
            final ArrayList arrayList = new ArrayList(listW6.size());
            int size3 = list.size();
            int iA = 0;
            while (iA < size3) {
                androidx.compose.ui.layout.e1 e1Var = listW6.get(iA);
                long jX = cVar.x();
                int i11 = intRef.f108334a;
                iA = androidx.compose.foundation.lazy.layout.h1.a(e1Var, androidx.compose.ui.unit.c.c(jX, i11, i11, iIntValue, iIntValue), arrayList, iA, 1);
            }
            final ArrayList arrayList2 = new ArrayList(size);
            for (int i12 = 0; i12 < size; i12++) {
                arrayList2.add(new f30(n3Var.I4(intRef.f108334a) * i12, n3Var.I4(intRef.f108334a), ((androidx.compose.ui.unit.i) ComparisonsKt.X(androidx.compose.ui.unit.i.d(n3Var.I4(Math.min(listW6.get(i12).Y0(iIntValue), intRef.f108334a)) - (d30.x() * 2)), androidx.compose.ui.unit.i.d(24))).u(), null));
            }
            return androidx.compose.ui.layout.h1.h8(n3Var, iP, iIntValue, null, new Function1() { // from class: androidx.compose.material3.f40
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return y30.l.j(arrayList, n3Var, function22, intRef, cVar, iIntValue, function3, arrayList2, iP, (t2.a) obj);
                }
            }, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit j(List list, androidx.compose.ui.layout.n3 n3Var, Function2 function2, Ref.IntRef intRef, androidx.compose.ui.unit.c cVar, int i10, Function3 function3, List list2, int i11, t2.a aVar) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                t2.a.e0(aVar, (androidx.compose.ui.layout.t2) list.get(i12), i12 * intRef.f108334a, 0, 0.0f, 4, null);
            }
            List<androidx.compose.ui.layout.e1> listW6 = n3Var.w6(h40.Divider, function2);
            int size2 = listW6.size();
            for (int i13 = 0; i13 < size2; i13++) {
                androidx.compose.ui.layout.t2 t2VarZ0 = listW6.get(i13).Z0(androidx.compose.ui.unit.c.d(cVar.x(), 0, 0, 0, 0, 11, null));
                t2.a.e0(aVar, t2VarZ0, 0, i10 - t2VarZ0.t1(), 0.0f, 4, null);
            }
            List<androidx.compose.ui.layout.e1> listW62 = n3Var.w6(h40.Indicator, new androidx.compose.runtime.internal.z(1918742627, true, new a(function3, list2)));
            int size3 = listW62.size();
            for (int i14 = 0; i14 < size3; i14++) {
                t2.a.e0(aVar, listW62.get(i14).Z0(androidx.compose.ui.unit.c.f37204b.c(i11, i10)), 0, 0, 0.0f, 4, null);
            }
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void h(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1815327065, i10, -1, "androidx.compose.material3.TabRowWithSubcomposeImpl.<anonymous> (TabRow.kt:768)");
            }
            androidx.compose.ui.g0 g0VarH = androidx.compose.foundation.layout.u9.h(androidx.compose.ui.g0.O, 0.0f, 1, null);
            boolean zM = h0Var.M(this.f29091a) | h0Var.M(this.f29092b) | h0Var.M(this.f29093c);
            final Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f29091a;
            final Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f29092b;
            final Function3<List<f30>, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f29093c;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function2() { // from class: androidx.compose.material3.g40
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return y30.l.i(function2, function22, function3, (androidx.compose.ui.layout.n3) obj, (androidx.compose.ui.unit.c) obj2);
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.ui.layout.k3.a(g0VarH, (Function2) objR0, h0Var, 6, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            h(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(int i10, androidx.compose.ui.g0 g0Var, androidx.compose.foundation.m6 m6Var, long j10, long j11, float f10, Function3 function3, Function2 function2, float f11, Function2 function22, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        y(i10, g0Var, m6Var, j10, j11, f10, function3, function2, f11, function22, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(int i10, androidx.compose.ui.g0 g0Var, androidx.compose.foundation.m6 m6Var, long j10, long j11, float f10, Function3 function3, Function2 function2, Function2 function22, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        z(i10, g0Var, m6Var, j10, j11, f10, function3, function2, function22, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e0  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][_][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void C(final int i10, @qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, @qd.m Function3<? super x20, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        long jR;
        long j12;
        int i14;
        Function3<? super x20, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        int i15;
        Function2 function23;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final long j13;
        final long j14;
        final Function3<? super x20, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        final Function2 function24;
        androidx.compose.runtime.o7 o7VarC0;
        long jS;
        androidx.compose.ui.g0 g0Var3;
        long j15;
        Function3<? super x20, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        Function2 function2E;
        int i16;
        long j16;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(563434725);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (h0VarA0.T(i10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i17 = i12 & 2;
        if (i17 != 0) {
            i13 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                i13 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i12 & 4) == 0) {
                    jR = j10;
                    int i18 = h0VarA0.U(jR) ? 256 : 128;
                    i13 |= i18;
                } else {
                    jR = j10;
                }
                i13 |= i18;
            } else {
                jR = j10;
            }
            if ((i11 & 3072) != 0) {
                if ((i12 & 8) == 0) {
                    j12 = j11;
                    int i19 = h0VarA0.U(j12) ? 2048 : 1024;
                    i13 |= i19;
                } else {
                    j12 = j11;
                }
                i13 |= i19;
            } else {
                j12 = j11;
            }
            i14 = i12 & 16;
            if (i14 == 0) {
                i13 |= 24576;
            } else {
                if ((i11 & 24576) == 0) {
                    function32 = function3;
                    i13 |= h0VarA0.t0(function32) ? 16384 : 8192;
                }
                i15 = i12 & 32;
                if (i15 != 0) {
                    i13 |= n.c.f61245m;
                } else {
                    if ((196608 & i11) == 0) {
                        function23 = function2;
                        i13 |= h0VarA0.t0(function23) ? 131072 : 65536;
                    }
                    if ((i12 & 64) != 0) {
                        if ((i11 & 1572864) == 0) {
                            i13 |= h0VarA0.t0(function22) ? 1048576 : 524288;
                        }
                        if (h0VarA0.r((i13 & 599187) != 599186, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i11 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var4 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                if ((i12 & 4) != 0) {
                                    jR = k30.f24185a.r(h0VarA0, 6);
                                    i13 &= -897;
                                }
                                if ((i12 & 8) != 0) {
                                    jS = k30.f24185a.s(h0VarA0, 6);
                                    i13 &= -7169;
                                } else {
                                    jS = j12;
                                }
                                Function3<? super x20, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3E = i14 != 0 ? androidx.compose.runtime.internal.a0.e(959948692, true, new i(i10), h0VarA0, 54) : function32;
                                if (i15 != 0) {
                                    g0Var3 = g0Var4;
                                    j16 = jS;
                                    j15 = jR;
                                    function34 = function3E;
                                    function2E = c7.f20767a.e();
                                    i16 = 563434725;
                                } else {
                                    g0Var3 = g0Var4;
                                    j15 = jR;
                                    function34 = function3E;
                                    function2E = function23;
                                    i16 = 563434725;
                                    j16 = jS;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i12 & 4) != 0) {
                                    i13 &= -897;
                                }
                                if ((i12 & 8) != 0) {
                                    i13 &= -7169;
                                }
                                g0Var3 = g0Var;
                                function34 = function32;
                                function2E = function23;
                                i16 = 563434725;
                                j15 = jR;
                                j16 = j12;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(i16, i13, -1, "androidx.compose.material3.SecondaryTabRow (TabRow.kt:213)");
                            }
                            h0Var2 = h0VarA0;
                            F(g0Var3, j15, j16, function34, function2E, function22, h0Var2, (i13 >> 3) & 524286);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var2 = g0Var3;
                            j13 = j15;
                            j14 = j16;
                            function33 = function34;
                            function24 = function2E;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var2 = g0Var;
                            j13 = jR;
                            j14 = j12;
                            function33 = function32;
                            function24 = function23;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.x30
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return y30.D(i10, g0Var2, j13, j14, function33, function24, function22, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 1572864;
                    if (h0VarA0.r((i13 & 599187) != 599186, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function23 = function2;
                if ((i12 & 64) != 0) {
                }
                if (h0VarA0.r((i13 & 599187) != 599186, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            function32 = function3;
            i15 = i12 & 32;
            if (i15 != 0) {
            }
            function23 = function2;
            if ((i12 & 64) != 0) {
            }
            if (h0VarA0.r((i13 & 599187) != 599186, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i11 & 3072) != 0) {
        }
        i14 = i12 & 16;
        if (i14 == 0) {
        }
        function32 = function3;
        i15 = i12 & 32;
        if (i15 != 0) {
        }
        function23 = function2;
        if ((i12 & 64) != 0) {
        }
        if (h0VarA0.r((i13 & 599187) != 599186, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(int i10, androidx.compose.ui.g0 g0Var, long j10, long j11, Function3 function3, Function2 function2, Function2 function22, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        C(i10, g0Var, j10, j11, function3, function2, function22, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e0  */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Replaced with PrimaryTabRow and SecondaryTabRow.", replaceWith = @ReplaceWith(expression = "SecondaryTabRow(selectedTabIndex, modifier, containerColor, contentColor, indicator, divider, tabs)", imports = {}))
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][_][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void E(final int i10, @qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, @qd.m Function3<? super List<f30>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        long jN;
        long j12;
        int i14;
        Function3<? super List<f30>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        int i15;
        Function2 function23;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final long j13;
        final long j14;
        final Function3<? super List<f30>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        final Function2 function24;
        androidx.compose.runtime.o7 o7VarC0;
        long jO;
        androidx.compose.ui.g0 g0Var3;
        long j15;
        Function3<? super List<f30>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        Function2 function2A;
        int i16;
        long j16;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1445190381);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (h0VarA0.T(i10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i17 = i12 & 2;
        if (i17 != 0) {
            i13 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                i13 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i12 & 4) == 0) {
                    jN = j10;
                    int i18 = h0VarA0.U(jN) ? 256 : 128;
                    i13 |= i18;
                } else {
                    jN = j10;
                }
                i13 |= i18;
            } else {
                jN = j10;
            }
            if ((i11 & 3072) != 0) {
                if ((i12 & 8) == 0) {
                    j12 = j11;
                    int i19 = h0VarA0.U(j12) ? 2048 : 1024;
                    i13 |= i19;
                } else {
                    j12 = j11;
                }
                i13 |= i19;
            } else {
                j12 = j11;
            }
            i14 = i12 & 16;
            if (i14 == 0) {
                i13 |= 24576;
            } else {
                if ((i11 & 24576) == 0) {
                    function32 = function3;
                    i13 |= h0VarA0.t0(function32) ? 16384 : 8192;
                }
                i15 = i12 & 32;
                if (i15 != 0) {
                    i13 |= n.c.f61245m;
                } else {
                    if ((196608 & i11) == 0) {
                        function23 = function2;
                        i13 |= h0VarA0.t0(function23) ? 131072 : 65536;
                    }
                    if ((i12 & 64) != 0) {
                        if ((i11 & 1572864) == 0) {
                            i13 |= h0VarA0.t0(function22) ? 1048576 : 524288;
                        }
                        if (h0VarA0.r((i13 & 599187) != 599186, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i11 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var4 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                if ((i12 & 4) != 0) {
                                    jN = k30.f24185a.n(h0VarA0, 6);
                                    i13 &= -897;
                                }
                                if ((i12 & 8) != 0) {
                                    jO = k30.f24185a.o(h0VarA0, 6);
                                    i13 &= -7169;
                                } else {
                                    jO = j12;
                                }
                                Function3<? super List<f30>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3E = i14 != 0 ? androidx.compose.runtime.internal.a0.e(906699528, true, new j(i10), h0VarA0, 54) : function32;
                                if (i15 != 0) {
                                    g0Var3 = g0Var4;
                                    j16 = jO;
                                    j15 = jN;
                                    function34 = function3E;
                                    function2A = c7.f20767a.a();
                                    i16 = 1445190381;
                                } else {
                                    g0Var3 = g0Var4;
                                    j15 = jN;
                                    function34 = function3E;
                                    function2A = function23;
                                    i16 = 1445190381;
                                    j16 = jO;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i12 & 4) != 0) {
                                    i13 &= -897;
                                }
                                if ((i12 & 8) != 0) {
                                    i13 &= -7169;
                                }
                                g0Var3 = g0Var;
                                function34 = function32;
                                function2A = function23;
                                i16 = 1445190381;
                                j15 = jN;
                                j16 = j12;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(i16, i13, -1, "androidx.compose.material3.TabRow (TabRow.kt:1348)");
                            }
                            h0Var2 = h0VarA0;
                            H(g0Var3, j15, j16, function34, function2A, function22, h0Var2, (i13 >> 3) & 524286);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var2 = g0Var3;
                            j13 = j15;
                            j14 = j16;
                            function33 = function34;
                            function24 = function2A;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var2 = g0Var;
                            j13 = jN;
                            j14 = j12;
                            function33 = function32;
                            function24 = function23;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.w30
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return y30.J(i10, g0Var2, j13, j14, function33, function24, function22, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 1572864;
                    if (h0VarA0.r((i13 & 599187) != 599186, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function23 = function2;
                if ((i12 & 64) != 0) {
                }
                if (h0VarA0.r((i13 & 599187) != 599186, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            function32 = function3;
            i15 = i12 & 32;
            if (i15 != 0) {
            }
            function23 = function2;
            if ((i12 & 64) != 0) {
            }
            if (h0VarA0.r((i13 & 599187) != 599186, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i11 & 3072) != 0) {
        }
        i14 = i12 & 16;
        if (i14 == 0) {
        }
        function32 = function3;
        i15 = i12 & 32;
        if (i15 != 0) {
        }
        function23 = function2;
        if ((i12 & 64) != 0) {
        }
        if (h0VarA0.r((i13 & 599187) != 599186, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][_][_]]")
    @androidx.compose.runtime.q
    private static final void F(androidx.compose.ui.g0 g0Var, final long j10, final long j11, final Function3<? super x20, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, androidx.compose.runtime.h0 h0Var, final int i10) {
        androidx.compose.ui.g0 g0Var2;
        int i11;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1955286154);
        if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i11 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.U(j10) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.U(j11) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.t0(function3) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.t0(function2) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.t0(function22) ? 131072 : 65536;
        }
        if (h0VarA0.r((74899 & i11) != 74898, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1955286154, i11, -1, "androidx.compose.material3.TabRowImpl (TabRow.kt:398)");
            }
            int i12 = i11 << 3;
            h0Var2 = h0VarA0;
            t10.c(androidx.compose.foundation.selection.c.b(g0Var2), null, j10, j11, 0.0f, 0.0f, null, androidx.compose.runtime.internal.a0.e(830280655, true, new k(function22, function2, function3), h0VarA0, 54), h0Var2, (i12 & 896) | 12582912 | (i12 & 7168), org.objectweb.asm.w.f117640a2);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            final androidx.compose.ui.g0 g0Var3 = g0Var2;
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.s30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return y30.G(g0Var3, j10, j11, function3, function2, function22, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(androidx.compose.ui.g0 g0Var, long j10, long j11, Function3 function3, Function2 function2, Function2 function22, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        F(g0Var, j10, j11, function3, function2, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][_][_]]")
    @androidx.compose.runtime.q
    private static final void H(androidx.compose.ui.g0 g0Var, final long j10, final long j11, final Function3<? super List<f30>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, androidx.compose.runtime.h0 h0Var, final int i10) {
        androidx.compose.ui.g0 g0Var2;
        int i11;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(148841506);
        if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i11 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.U(j10) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.U(j11) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.t0(function3) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.t0(function2) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.t0(function22) ? 131072 : 65536;
        }
        if (h0VarA0.r((74899 & i11) != 74898, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(148841506, i11, -1, "androidx.compose.material3.TabRowWithSubcomposeImpl (TabRow.kt:762)");
            }
            int i12 = i11 << 3;
            h0Var2 = h0VarA0;
            t10.c(androidx.compose.foundation.selection.c.b(g0Var2), null, j10, j11, 0.0f, 0.0f, null, androidx.compose.runtime.internal.a0.e(-1815327065, true, new l(function22, function2, function3), h0VarA0, 54), h0Var2, (i12 & 896) | 12582912 | (i12 & 7168), org.objectweb.asm.w.f117640a2);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            final androidx.compose.ui.g0 g0Var3 = g0Var2;
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.n30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return y30.I(g0Var3, j10, j11, function3, function2, function22, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(androidx.compose.ui.g0 g0Var, long j10, long j11, Function3 function3, Function2 function2, Function2 function22, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        H(g0Var, j10, j11, function3, function2, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(int i10, androidx.compose.ui.g0 g0Var, long j10, long j11, Function3 function3, Function2 function2, Function2 function22, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        E(i10, g0Var, j10, j11, function3, function2, function22, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fa  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][androidx.compose.ui.UiComposable][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(final int i10, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.foundation.m6 m6Var, long j10, long j11, float f10, @qd.m Function3<? super x20, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, float f11, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        androidx.compose.foundation.m6 m6Var2;
        long jN;
        long jO;
        int i14;
        float f12;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        final androidx.compose.ui.g0 g0Var2;
        final Function2 function2F;
        final androidx.compose.foundation.m6 m6Var3;
        final long j12;
        final long j13;
        final float f13;
        final Function3<? super x20, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        final float f14;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var3;
        androidx.compose.foundation.m6 m6VarF;
        int i20;
        float fQ;
        float f15;
        long j14;
        androidx.compose.foundation.m6 m6Var4;
        long j15;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(450849184);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (h0VarA0.T(i10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i21 = i12 & 2;
        if (i21 != 0) {
            i13 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                i13 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i12 & 4) == 0) {
                    m6Var2 = m6Var;
                    int i22 = h0VarA0.M(m6Var2) ? 256 : 128;
                    i13 |= i22;
                } else {
                    m6Var2 = m6Var;
                }
                i13 |= i22;
            } else {
                m6Var2 = m6Var;
            }
            if ((i11 & 3072) != 0) {
                if ((i12 & 8) == 0) {
                    jN = j10;
                    int i23 = h0VarA0.U(jN) ? 2048 : 1024;
                    i13 |= i23;
                } else {
                    jN = j10;
                }
                i13 |= i23;
            } else {
                jN = j10;
            }
            if ((i11 & 24576) != 0) {
                if ((i12 & 16) == 0) {
                    jO = j11;
                    int i24 = h0VarA0.U(jO) ? 16384 : 8192;
                    i13 |= i24;
                } else {
                    jO = j11;
                }
                i13 |= i24;
            } else {
                jO = j11;
            }
            i14 = i12 & 32;
            if (i14 == 0) {
                i13 |= n.c.f61245m;
            } else {
                if ((196608 & i11) == 0) {
                    f12 = f10;
                    i13 |= h0VarA0.R(f12) ? 131072 : 65536;
                }
                i15 = i12 & 64;
                if (i15 != 0) {
                    i13 |= 1572864;
                } else if ((i11 & 1572864) == 0) {
                    i13 |= h0VarA0.t0(function3) ? 1048576 : 524288;
                }
                i16 = i12 & 128;
                if (i16 != 0) {
                    i13 |= 12582912;
                } else {
                    if ((i11 & 12582912) == 0) {
                        i17 = i16;
                        i13 |= h0VarA0.t0(function2) ? 8388608 : 4194304;
                    }
                    i18 = i12 & 256;
                    if (i18 == 0) {
                        i13 |= 100663296;
                    } else {
                        if ((i11 & 100663296) == 0) {
                            i19 = i18;
                            i13 |= h0VarA0.R(f11) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if ((i12 & 512) == 0) {
                            if ((i11 & 805306368) == 0) {
                                i13 |= h0VarA0.t0(function22) ? 536870912 : 268435456;
                            }
                            if (h0VarA0.r((i13 & 306783379) == 306783378, i13 & 1)) {
                                h0VarA0.E();
                                g0Var2 = g0Var;
                                function2F = function2;
                                m6Var3 = m6Var2;
                                j12 = jN;
                                j13 = jO;
                                f13 = f12;
                                function32 = function3;
                                f14 = f11;
                            } else {
                                h0VarA0.u0();
                                if ((i11 & 1) == 0 || h0VarA0.H()) {
                                    g0Var3 = i21 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                    if ((i12 & 4) != 0) {
                                        m6VarF = androidx.compose.foundation.b6.f(0, h0VarA0, 0, 1);
                                        i13 &= -897;
                                    } else {
                                        m6VarF = m6Var2;
                                    }
                                    if ((i12 & 8) != 0) {
                                        jN = k30.f24185a.n(h0VarA0, 6);
                                        i13 &= -7169;
                                    }
                                    if ((i12 & 16) != 0) {
                                        jO = k30.f24185a.o(h0VarA0, 6);
                                        i13 &= -57345;
                                    }
                                    float fP = i14 != 0 ? k30.f24185a.p() : f12;
                                    Function3<? super x20, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3E = i15 != 0 ? androidx.compose.runtime.internal.a0.e(835301263, true, new a(i10), h0VarA0, 54) : function3;
                                    function2F = i17 != 0 ? c7.f20767a.f() : function2;
                                    if (i19 != 0) {
                                        i20 = i13;
                                        long j16 = jN;
                                        f15 = fP;
                                        j14 = j16;
                                        fQ = k30.f24185a.q();
                                    } else {
                                        i20 = i13;
                                        long j17 = jN;
                                        fQ = f11;
                                        f15 = fP;
                                        j14 = j17;
                                    }
                                    long j18 = jO;
                                    m6Var4 = m6VarF;
                                    function32 = function3E;
                                    j15 = j18;
                                } else {
                                    h0VarA0.E();
                                    if ((i12 & 4) != 0) {
                                        i13 &= -897;
                                    }
                                    if ((i12 & 8) != 0) {
                                        i13 &= -7169;
                                    }
                                    if ((i12 & 16) != 0) {
                                        i13 &= -57345;
                                    }
                                    long j19 = jO;
                                    m6Var4 = m6Var2;
                                    j15 = j19;
                                    float f16 = f12;
                                    i20 = i13;
                                    j14 = jN;
                                    f15 = f16;
                                    g0Var3 = g0Var;
                                    function32 = function3;
                                    function2F = function2;
                                    fQ = f11;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    g0Var4 = g0Var3;
                                    androidx.compose.runtime.j0.Q(450849184, i20, -1, "androidx.compose.material3.PrimaryScrollableTabRow (TabRow.kt:269)");
                                } else {
                                    g0Var4 = g0Var3;
                                }
                                int i25 = i20 >> 3;
                                int i26 = (i20 & 126) | (i25 & 896) | (i25 & 7168) | (i25 & 57344) | ((i20 >> 9) & org.objectweb.asm.w.f117652d) | ((i20 << 12) & 3670016);
                                int i27 = i20 << 3;
                                int i28 = i26 | (29360128 & i27) | (i27 & 234881024) | (1879048192 & i20);
                                androidx.compose.ui.g0 g0Var5 = g0Var4;
                                t(i10, g0Var5, j14, j15, f15, fQ, m6Var4, function32, function2F, function22, h0VarA0, i28);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                f14 = fQ;
                                long j20 = j14;
                                g0Var2 = g0Var5;
                                m6Var3 = m6Var4;
                                f13 = f15;
                                j13 = j15;
                                j12 = j20;
                            }
                            o7VarC0 = h0VarA0.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.p30
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return y30.o(i10, g0Var2, m6Var3, j12, j13, f13, function32, function2F, f14, function22, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i13 |= 805306368;
                        if (h0VarA0.r((i13 & 306783379) == 306783378, i13 & 1)) {
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i19 = i18;
                    if ((i12 & 512) == 0) {
                    }
                    if (h0VarA0.r((i13 & 306783379) == 306783378, i13 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                    }
                }
                i17 = i16;
                i18 = i12 & 256;
                if (i18 == 0) {
                }
                i19 = i18;
                if ((i12 & 512) == 0) {
                }
                if (h0VarA0.r((i13 & 306783379) == 306783378, i13 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            f12 = f10;
            i15 = i12 & 64;
            if (i15 != 0) {
            }
            i16 = i12 & 128;
            if (i16 != 0) {
            }
            i17 = i16;
            i18 = i12 & 256;
            if (i18 == 0) {
            }
            i19 = i18;
            if ((i12 & 512) == 0) {
            }
            if (h0VarA0.r((i13 & 306783379) == 306783378, i13 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i11 & 3072) != 0) {
        }
        if ((i11 & 24576) != 0) {
        }
        i14 = i12 & 32;
        if (i14 == 0) {
        }
        f12 = f10;
        i15 = i12 & 64;
        if (i15 != 0) {
        }
        i16 = i12 & 128;
        if (i16 != 0) {
        }
        i17 = i16;
        i18 = i12 & 256;
        if (i18 == 0) {
        }
        i19 = i18;
        if ((i12 & 512) == 0) {
        }
        if (h0VarA0.r((i13 & 306783379) == 306783378, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f8  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for Binary Compatibility.")
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][androidx.compose.ui.UiComposable][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void n(final int i10, androidx.compose.ui.g0 g0Var, androidx.compose.foundation.m6 m6Var, long j10, long j11, float f10, Function3 function3, Function2 function2, final Function2 function22, androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.foundation.m6 m6Var2;
        long jN;
        long jO;
        int i14;
        float fP;
        int i15;
        int i16;
        int i17;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.foundation.m6 m6Var3;
        final long j12;
        final long j13;
        final float f11;
        final Function3 function32;
        final Function2 function23;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.m6 m6VarF;
        androidx.compose.foundation.m6 m6Var4;
        Function2 function2C;
        int i18;
        long j14;
        float f12;
        Function3 function33;
        androidx.compose.ui.g0 g0Var4;
        long j15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1501129198);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (h0VarA0.T(i10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i19 = i12 & 2;
        if (i19 != 0) {
            i13 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i12 & 4) == 0) {
                    m6Var2 = m6Var;
                    int i20 = h0VarA0.M(m6Var2) ? 256 : 128;
                    i13 |= i20;
                } else {
                    m6Var2 = m6Var;
                }
                i13 |= i20;
            } else {
                m6Var2 = m6Var;
            }
            if ((i11 & 3072) != 0) {
                if ((i12 & 8) == 0) {
                    jN = j10;
                    int i21 = h0VarA0.U(jN) ? 2048 : 1024;
                    i13 |= i21;
                } else {
                    jN = j10;
                }
                i13 |= i21;
            } else {
                jN = j10;
            }
            if ((i11 & 24576) != 0) {
                if ((i12 & 16) == 0) {
                    jO = j11;
                    int i22 = h0VarA0.U(jO) ? 16384 : 8192;
                    i13 |= i22;
                } else {
                    jO = j11;
                }
                i13 |= i22;
            } else {
                jO = j11;
            }
            i14 = i12 & 32;
            if (i14 == 0) {
                i13 |= n.c.f61245m;
            } else {
                if ((196608 & i11) == 0) {
                    fP = f10;
                    i13 |= h0VarA0.R(fP) ? 131072 : 65536;
                }
                i15 = i12 & 64;
                if (i15 != 0) {
                    i13 |= 1572864;
                } else if ((i11 & 1572864) == 0) {
                    i13 |= h0VarA0.t0(function3) ? 1048576 : 524288;
                }
                i16 = i12 & 128;
                if (i16 != 0) {
                    i13 |= 12582912;
                } else {
                    if ((i11 & 12582912) == 0) {
                        i17 = i16;
                        i13 |= h0VarA0.t0(function2) ? 8388608 : 4194304;
                    }
                    if ((i12 & 256) != 0) {
                        if ((i11 & 100663296) == 0) {
                            i13 |= h0VarA0.t0(function22) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if (h0VarA0.r((i13 & 38347923) != 38347922, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i11 & 1) == 0 || h0VarA0.H()) {
                                if (i19 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if ((i12 & 4) != 0) {
                                    m6VarF = androidx.compose.foundation.b6.f(0, h0VarA0, 0, 1);
                                    i13 &= -897;
                                } else {
                                    m6VarF = m6Var2;
                                }
                                if ((i12 & 8) != 0) {
                                    jN = k30.f24185a.n(h0VarA0, 6);
                                    i13 &= -7169;
                                }
                                if ((i12 & 16) != 0) {
                                    jO = k30.f24185a.o(h0VarA0, 6);
                                    i13 &= -57345;
                                }
                                if (i14 != 0) {
                                    fP = k30.f24185a.p();
                                }
                                Function3 function3E = i15 != 0 ? androidx.compose.runtime.internal.a0.e(-1872002465, true, new b(i10), h0VarA0, 54) : function3;
                                if (i17 != 0) {
                                    long j16 = jN;
                                    function33 = function3E;
                                    g0Var4 = g0Var2;
                                    j15 = jO;
                                    f12 = fP;
                                    function2C = c7.f20767a.c();
                                    i18 = i13;
                                    m6Var4 = m6VarF;
                                    j14 = j16;
                                } else {
                                    m6Var4 = m6VarF;
                                    long j17 = jO;
                                    function2C = function2;
                                    i18 = i13;
                                    j14 = jN;
                                    f12 = fP;
                                    function33 = function3E;
                                    g0Var4 = g0Var2;
                                    j15 = j17;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i12 & 4) != 0) {
                                    i13 &= -897;
                                }
                                if ((i12 & 8) != 0) {
                                    i13 &= -7169;
                                }
                                if ((i12 & 16) != 0) {
                                    i13 &= -57345;
                                }
                                g0Var4 = g0Var2;
                                m6Var4 = m6Var2;
                                j15 = jO;
                                function2C = function2;
                                i18 = i13;
                                j14 = jN;
                                f12 = fP;
                                function33 = function3;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1501129198, i18, -1, "androidx.compose.material3.PrimaryScrollableTabRow (TabRow.kt:1205)");
                            }
                            m(i10, g0Var4, m6Var4, j14, j15, f12, function33, function2C, k30.f24185a.q(), function22, h0VarA0, (i18 & 14) | 100663296 | (i18 & org.objectweb.asm.w.Y1) | (i18 & 896) | (i18 & 7168) | (57344 & i18) | (458752 & i18) | (3670016 & i18) | (29360128 & i18) | ((i18 << 3) & androidx.media3.common.z.J), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            function23 = function2C;
                            function32 = function33;
                            f11 = f12;
                            j13 = j15;
                            j12 = j14;
                            m6Var3 = m6Var4;
                            g0Var3 = g0Var4;
                        } else {
                            h0VarA0.E();
                            g0Var3 = g0Var2;
                            m6Var3 = m6Var2;
                            j12 = jN;
                            j13 = jO;
                            f11 = fP;
                            function32 = function3;
                            function23 = function2;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.t30
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return y30.p(i10, g0Var3, m6Var3, j12, j13, f11, function32, function23, function22, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 100663296;
                    if (h0VarA0.r((i13 & 38347923) != 38347922, i13 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i17 = i16;
                if ((i12 & 256) != 0) {
                }
                if (h0VarA0.r((i13 & 38347923) != 38347922, i13 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            fP = f10;
            i15 = i12 & 64;
            if (i15 != 0) {
            }
            i16 = i12 & 128;
            if (i16 != 0) {
            }
            i17 = i16;
            if ((i12 & 256) != 0) {
            }
            if (h0VarA0.r((i13 & 38347923) != 38347922, i13 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i11 & 3072) != 0) {
        }
        if ((i11 & 24576) != 0) {
        }
        i14 = i12 & 32;
        if (i14 == 0) {
        }
        fP = f10;
        i15 = i12 & 64;
        if (i15 != 0) {
        }
        i16 = i12 & 128;
        if (i16 != 0) {
        }
        i17 = i16;
        if ((i12 & 256) != 0) {
        }
        if (h0VarA0.r((i13 & 38347923) != 38347922, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(int i10, androidx.compose.ui.g0 g0Var, androidx.compose.foundation.m6 m6Var, long j10, long j11, float f10, Function3 function3, Function2 function2, float f11, Function2 function22, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        m(i10, g0Var, m6Var, j10, j11, f10, function3, function2, f11, function22, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(int i10, androidx.compose.ui.g0 g0Var, androidx.compose.foundation.m6 m6Var, long j10, long j11, float f10, Function3 function3, Function2 function2, Function2 function22, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        n(i10, g0Var, m6Var, j10, j11, f10, function3, function2, function22, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e0  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][_][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void q(final int i10, @qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, @qd.m Function3<? super x20, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        long jN;
        long j12;
        int i14;
        Function3<? super x20, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        int i15;
        Function2 function23;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final long j13;
        final long j14;
        final Function3<? super x20, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        final Function2 function24;
        androidx.compose.runtime.o7 o7VarC0;
        long jO;
        androidx.compose.ui.g0 g0Var3;
        long j15;
        Function3<? super x20, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        Function2 function2B;
        int i16;
        long j16;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1012974221);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (h0VarA0.T(i10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i17 = i12 & 2;
        if (i17 != 0) {
            i13 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                i13 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i12 & 4) == 0) {
                    jN = j10;
                    int i18 = h0VarA0.U(jN) ? 256 : 128;
                    i13 |= i18;
                } else {
                    jN = j10;
                }
                i13 |= i18;
            } else {
                jN = j10;
            }
            if ((i11 & 3072) != 0) {
                if ((i12 & 8) == 0) {
                    j12 = j11;
                    int i19 = h0VarA0.U(j12) ? 2048 : 1024;
                    i13 |= i19;
                } else {
                    j12 = j11;
                }
                i13 |= i19;
            } else {
                j12 = j11;
            }
            i14 = i12 & 16;
            if (i14 == 0) {
                i13 |= 24576;
            } else {
                if ((i11 & 24576) == 0) {
                    function32 = function3;
                    i13 |= h0VarA0.t0(function32) ? 16384 : 8192;
                }
                i15 = i12 & 32;
                if (i15 != 0) {
                    i13 |= n.c.f61245m;
                } else {
                    if ((196608 & i11) == 0) {
                        function23 = function2;
                        i13 |= h0VarA0.t0(function23) ? 131072 : 65536;
                    }
                    if ((i12 & 64) != 0) {
                        if ((i11 & 1572864) == 0) {
                            i13 |= h0VarA0.t0(function22) ? 1048576 : 524288;
                        }
                        if (h0VarA0.r((i13 & 599187) != 599186, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i11 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var4 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                if ((i12 & 4) != 0) {
                                    jN = k30.f24185a.n(h0VarA0, 6);
                                    i13 &= -897;
                                }
                                if ((i12 & 8) != 0) {
                                    jO = k30.f24185a.o(h0VarA0, 6);
                                    i13 &= -7169;
                                } else {
                                    jO = j12;
                                }
                                Function3<? super x20, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3E = i14 != 0 ? androidx.compose.runtime.internal.a0.e(1338273762, true, new c(i10), h0VarA0, 54) : function32;
                                if (i15 != 0) {
                                    g0Var3 = g0Var4;
                                    j16 = jO;
                                    j15 = jN;
                                    function34 = function3E;
                                    function2B = c7.f20767a.b();
                                    i16 = -1012974221;
                                } else {
                                    g0Var3 = g0Var4;
                                    j15 = jN;
                                    function34 = function3E;
                                    function2B = function23;
                                    i16 = -1012974221;
                                    j16 = jO;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i12 & 4) != 0) {
                                    i13 &= -897;
                                }
                                if ((i12 & 8) != 0) {
                                    i13 &= -7169;
                                }
                                g0Var3 = g0Var;
                                function34 = function32;
                                function2B = function23;
                                i16 = -1012974221;
                                j15 = jN;
                                j16 = j12;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(i16, i13, -1, "androidx.compose.material3.PrimaryTabRow (TabRow.kt:162)");
                            }
                            h0Var2 = h0VarA0;
                            F(g0Var3, j15, j16, function34, function2B, function22, h0Var2, (i13 >> 3) & 524286);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var2 = g0Var3;
                            j13 = j15;
                            j14 = j16;
                            function33 = function34;
                            function24 = function2B;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var2 = g0Var;
                            j13 = jN;
                            j14 = j12;
                            function33 = function32;
                            function24 = function23;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.v30
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return y30.r(i10, g0Var2, j13, j14, function33, function24, function22, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 1572864;
                    if (h0VarA0.r((i13 & 599187) != 599186, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function23 = function2;
                if ((i12 & 64) != 0) {
                }
                if (h0VarA0.r((i13 & 599187) != 599186, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            function32 = function3;
            i15 = i12 & 32;
            if (i15 != 0) {
            }
            function23 = function2;
            if ((i12 & 64) != 0) {
            }
            if (h0VarA0.r((i13 & 599187) != 599186, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i11 & 3072) != 0) {
        }
        i14 = i12 & 16;
        if (i14 == 0) {
        }
        function32 = function3;
        i15 = i12 & 32;
        if (i15 != 0) {
        }
        function23 = function2;
        if ((i12 & 64) != 0) {
        }
        if (h0VarA0.r((i13 & 599187) != 599186, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(int i10, androidx.compose.ui.g0 g0Var, long j10, long j11, Function3 function3, Function2 function2, Function2 function22, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        q(i10, g0Var, j10, j11, function3, function2, function22, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0101  */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Replaced with PrimaryScrollableTabRow and SecondaryScrollableTabRow tab variants.", replaceWith = @ReplaceWith(expression = "SecondaryScrollableTabRow(selectedTabIndex, modifier, containerColor, contentColor, edgePadding, indicator, divider, tabs)", imports = {}))
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][_][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void s(final int i10, @qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, @qd.m Function3<? super List<f30>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        long jN;
        long j12;
        int i14;
        float f11;
        int i15;
        Function3<? super List<f30>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        int i16;
        final androidx.compose.ui.g0 g0Var2;
        final Function2 function23;
        final long j13;
        final long j14;
        final float fP;
        final Function3<? super List<f30>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        androidx.compose.runtime.o7 o7VarC0;
        long jO;
        int i17;
        Function3<? super List<f30>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        Function2 function2D;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(847049916);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (h0VarA0.T(i10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i18 = i12 & 2;
        if (i18 != 0) {
            i13 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                i13 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i12 & 4) == 0) {
                    jN = j10;
                    int i19 = h0VarA0.U(jN) ? 256 : 128;
                    i13 |= i19;
                } else {
                    jN = j10;
                }
                i13 |= i19;
            } else {
                jN = j10;
            }
            if ((i11 & 3072) != 0) {
                if ((i12 & 8) == 0) {
                    j12 = j11;
                    int i20 = h0VarA0.U(j12) ? 2048 : 1024;
                    i13 |= i20;
                } else {
                    j12 = j11;
                }
                i13 |= i20;
            } else {
                j12 = j11;
            }
            i14 = i12 & 16;
            if (i14 == 0) {
                i13 |= 24576;
            } else {
                if ((i11 & 24576) == 0) {
                    f11 = f10;
                    i13 |= h0VarA0.R(f11) ? 16384 : 8192;
                }
                i15 = i12 & 32;
                if (i15 != 0) {
                    i13 |= n.c.f61245m;
                } else {
                    if ((196608 & i11) == 0) {
                        function32 = function3;
                        i13 |= h0VarA0.t0(function32) ? 131072 : 65536;
                    }
                    i16 = i12 & 64;
                    if (i16 == 0) {
                        i13 |= 1572864;
                    } else if ((i11 & 1572864) == 0) {
                        i13 |= h0VarA0.t0(function2) ? 1048576 : 524288;
                    }
                    if ((i12 & 128) != 0) {
                        if ((i11 & 12582912) == 0) {
                            i13 |= h0VarA0.t0(function22) ? 8388608 : 4194304;
                        }
                        if (h0VarA0.r((i13 & 4793491) != 4793490, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i11 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var3 = i18 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                if ((i12 & 4) != 0) {
                                    jN = k30.f24185a.n(h0VarA0, 6);
                                    i13 &= -897;
                                }
                                if ((i12 & 8) != 0) {
                                    jO = k30.f24185a.o(h0VarA0, 6);
                                    i13 &= -7169;
                                } else {
                                    jO = j12;
                                }
                                fP = i14 != 0 ? k30.f24185a.p() : f11;
                                Function3<? super List<f30>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3E = i15 != 0 ? androidx.compose.runtime.internal.a0.e(-720441215, true, new d(i10), h0VarA0, 54) : function32;
                                if (i16 != 0) {
                                    int i21 = i13;
                                    g0Var2 = g0Var3;
                                    function34 = function3E;
                                    function2D = c7.f20767a.d();
                                    i17 = i21;
                                    long j15 = jN;
                                    j14 = jO;
                                    j13 = j15;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(847049916, i17, -1, "androidx.compose.material3.ScrollableTabRow (TabRow.kt:1413)");
                                    }
                                    int i22 = i17 << 3;
                                    v(i10, function34, g0Var2, j13, j14, fP, function2D, function22, androidx.compose.foundation.b6.f(0, h0VarA0, 0, 1), h0VarA0, (i22 & 896) | (i17 & 14) | ((i17 >> 12) & org.objectweb.asm.w.Y1) | (i22 & 7168) | (57344 & i22) | (458752 & i22) | (3670016 & i17) | (i17 & 29360128), 0);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    function23 = function2D;
                                    function33 = function34;
                                } else {
                                    long j16 = jN;
                                    j14 = jO;
                                    j13 = j16;
                                    i17 = i13;
                                    g0Var2 = g0Var3;
                                    function34 = function3E;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i12 & 4) != 0) {
                                    i13 &= -897;
                                }
                                if ((i12 & 8) != 0) {
                                    i13 &= -7169;
                                }
                                i17 = i13;
                                j13 = jN;
                                j14 = j12;
                                fP = f11;
                                function34 = function32;
                                g0Var2 = g0Var;
                            }
                            function2D = function2;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            int i222 = i17 << 3;
                            v(i10, function34, g0Var2, j13, j14, fP, function2D, function22, androidx.compose.foundation.b6.f(0, h0VarA0, 0, 1), h0VarA0, (i222 & 896) | (i17 & 14) | ((i17 >> 12) & org.objectweb.asm.w.Y1) | (i222 & 7168) | (57344 & i222) | (458752 & i222) | (3670016 & i17) | (i17 & 29360128), 0);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            function23 = function2D;
                            function33 = function34;
                        } else {
                            h0VarA0.E();
                            g0Var2 = g0Var;
                            function23 = function2;
                            j13 = jN;
                            j14 = j12;
                            fP = f11;
                            function33 = function32;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.o30
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return y30.x(i10, g0Var2, j13, j14, fP, function33, function23, function22, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 12582912;
                    if (h0VarA0.r((i13 & 4793491) != 4793490, i13 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function32 = function3;
                i16 = i12 & 64;
                if (i16 == 0) {
                }
                if ((i12 & 128) != 0) {
                }
                if (h0VarA0.r((i13 & 4793491) != 4793490, i13 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            f11 = f10;
            i15 = i12 & 32;
            if (i15 != 0) {
            }
            function32 = function3;
            i16 = i12 & 64;
            if (i16 == 0) {
            }
            if ((i12 & 128) != 0) {
            }
            if (h0VarA0.r((i13 & 4793491) != 4793490, i13 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i11 & 3072) != 0) {
        }
        i14 = i12 & 16;
        if (i14 == 0) {
        }
        f11 = f10;
        i15 = i12 & 32;
        if (i15 != 0) {
        }
        function32 = function3;
        i16 = i12 & 64;
        if (i16 == 0) {
        }
        if ((i12 & 128) != 0) {
        }
        if (h0VarA0.r((i13 & 4793491) != 4793490, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][androidx.compose.ui.UiComposable][_]]")
    @androidx.compose.runtime.q
    private static final void t(final int i10, final androidx.compose.ui.g0 g0Var, final long j10, final long j11, final float f10, final float f11, final androidx.compose.foundation.m6 m6Var, final Function3<? super x20, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, androidx.compose.runtime.h0 h0Var, final int i11) {
        int i12;
        androidx.compose.foundation.m6 m6Var2;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(414860860);
        if ((i11 & 6) == 0) {
            i12 = (h0VarA0.T(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= h0VarA0.M(g0Var) ? 32 : 16;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.U(j10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= h0VarA0.U(j11) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= h0VarA0.R(f10) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= h0VarA0.R(f11) ? 131072 : 65536;
        }
        if ((1572864 & i11) == 0) {
            m6Var2 = m6Var;
            i12 |= h0VarA0.M(m6Var2) ? 1048576 : 524288;
        } else {
            m6Var2 = m6Var;
        }
        if ((i11 & 12582912) == 0) {
            i12 |= h0VarA0.t0(function3) ? 8388608 : 4194304;
        }
        if ((100663296 & i11) == 0) {
            function23 = function2;
            i12 |= h0VarA0.t0(function23) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        } else {
            function23 = function2;
        }
        if ((i11 & 805306368) == 0) {
            i12 |= h0VarA0.t0(function22) ? 536870912 : 268435456;
        }
        if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(414860860, i12, -1, "androidx.compose.material3.ScrollableTabRowImpl (TabRow.kt:521)");
            }
            h0Var2 = h0VarA0;
            t10.c(g0Var, null, j10, j11, 0.0f, 0.0f, null, androidx.compose.runtime.internal.a0.e(1878374785, true, new e(m6Var2, function23, function22, f10, f11, i10, function3), h0VarA0, 54), h0Var2, ((i12 >> 3) & 14) | 12582912 | (i12 & 896) | (i12 & 7168), org.objectweb.asm.w.f117640a2);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.u30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return y30.u(i10, g0Var, j10, j11, f10, f11, m6Var, function3, function2, function22, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(int i10, androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, float f11, androidx.compose.foundation.m6 m6Var, Function3 function3, Function2 function2, Function2 function22, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        t(i10, g0Var, j10, j11, f10, f11, m6Var, function3, function2, function22, h0Var, androidx.compose.runtime.n6.a(i11 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f9  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][_][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void v(final int i10, final Function3<? super List<f30>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final androidx.compose.foundation.m6 m6Var, androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        int i14;
        androidx.compose.ui.g0 g0Var2;
        long jN;
        long jO;
        int i15;
        float fP;
        int i16;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final long j12;
        final long j13;
        final float f11;
        final Function2 function23;
        androidx.compose.runtime.o7 o7VarC0;
        Function2 function2H;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(901781420);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (h0VarA0.T(i10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                i13 |= h0VarA0.t0(function3) ? 32 : 16;
            }
            i14 = i12 & 4;
            if (i14 == 0) {
                i13 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                    g0Var2 = g0Var;
                    i13 |= h0VarA0.M(g0Var2) ? 256 : 128;
                }
                if ((i11 & 3072) == 0) {
                    if ((i12 & 8) == 0) {
                        jN = j10;
                        int i17 = h0VarA0.U(jN) ? 2048 : 1024;
                        i13 |= i17;
                    } else {
                        jN = j10;
                    }
                    i13 |= i17;
                } else {
                    jN = j10;
                }
                if ((i11 & 24576) == 0) {
                    if ((i12 & 16) == 0) {
                        jO = j11;
                        int i18 = h0VarA0.U(jO) ? 16384 : 8192;
                        i13 |= i18;
                    } else {
                        jO = j11;
                    }
                    i13 |= i18;
                } else {
                    jO = j11;
                }
                i15 = i12 & 32;
                if (i15 != 0) {
                    i13 |= n.c.f61245m;
                } else {
                    if ((196608 & i11) == 0) {
                        fP = f10;
                        i13 |= h0VarA0.R(fP) ? 131072 : 65536;
                    }
                    i16 = i12 & 64;
                    if (i16 == 0) {
                        i13 |= 1572864;
                    } else if ((i11 & 1572864) == 0) {
                        i13 |= h0VarA0.t0(function2) ? 1048576 : 524288;
                    }
                    if ((i12 & 128) == 0) {
                        i13 |= 12582912;
                    } else {
                        if ((i11 & 12582912) == 0) {
                            i13 |= h0VarA0.t0(function22) ? 8388608 : 4194304;
                        }
                        if ((i12 & 256) == 0) {
                            if ((i11 & 100663296) == 0) {
                                i13 |= h0VarA0.M(m6Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            if (h0VarA0.r((i13 & 38347923) == 38347922, i13 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                g0Var3 = g0Var2;
                                j12 = jN;
                                j13 = jO;
                                f11 = fP;
                                function23 = function2;
                            } else {
                                h0VarA0.u0();
                                if ((i11 & 1) == 0 || h0VarA0.H()) {
                                    if (i14 != 0) {
                                        g0Var2 = androidx.compose.ui.g0.O;
                                    }
                                    if ((i12 & 8) != 0) {
                                        jN = k30.f24185a.n(h0VarA0, 6);
                                        i13 &= -7169;
                                    }
                                    if ((i12 & 16) != 0) {
                                        jO = k30.f24185a.o(h0VarA0, 6);
                                        i13 &= -57345;
                                    }
                                    if (i15 != 0) {
                                        fP = k30.f24185a.p();
                                    }
                                    if (i16 != 0) {
                                        function2H = c7.f20767a.h();
                                    }
                                    long j14 = jO;
                                    float f12 = fP;
                                    androidx.compose.ui.g0 g0Var4 = g0Var2;
                                    long j15 = jN;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(901781420, i13, -1, "androidx.compose.material3.ScrollableTabRowWithSubcomposeImpl (TabRow.kt:834)");
                                    }
                                    int i19 = ((i13 >> 6) & 14) | 12582912;
                                    int i20 = i13 >> 3;
                                    h0Var2 = h0VarA0;
                                    t10.c(g0Var4, null, j15, j14, 0.0f, 0.0f, null, androidx.compose.runtime.internal.a0.e(2077251399, true, new f(m6Var, f12, function22, function2H, function3, i10), h0VarA0, 54), h0Var2, i19 | (i20 & 896) | (i20 & 7168), org.objectweb.asm.w.f117640a2);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    f11 = f12;
                                    function23 = function2H;
                                    g0Var3 = g0Var4;
                                    j12 = j15;
                                    j13 = j14;
                                } else {
                                    h0VarA0.E();
                                    if ((i12 & 8) != 0) {
                                        i13 &= -7169;
                                    }
                                    if ((i12 & 16) != 0) {
                                        i13 &= -57345;
                                    }
                                }
                                function2H = function2;
                                long j142 = jO;
                                float f122 = fP;
                                androidx.compose.ui.g0 g0Var42 = g0Var2;
                                long j152 = jN;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                int i192 = ((i13 >> 6) & 14) | 12582912;
                                int i202 = i13 >> 3;
                                h0Var2 = h0VarA0;
                                t10.c(g0Var42, null, j152, j142, 0.0f, 0.0f, null, androidx.compose.runtime.internal.a0.e(2077251399, true, new f(m6Var, f122, function22, function2H, function3, i10), h0VarA0, 54), h0Var2, i192 | (i202 & 896) | (i202 & 7168), org.objectweb.asm.w.f117640a2);
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                f11 = f122;
                                function23 = function2H;
                                g0Var3 = g0Var42;
                                j12 = j152;
                                j13 = j142;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.r30
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return y30.w(i10, function3, g0Var3, j12, j13, f11, function23, function22, m6Var, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i13 |= 100663296;
                        if (h0VarA0.r((i13 & 38347923) == 38347922, i13 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    if ((i12 & 256) == 0) {
                    }
                    if (h0VarA0.r((i13 & 38347923) == 38347922, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                fP = f10;
                i16 = i12 & 64;
                if (i16 == 0) {
                }
                if ((i12 & 128) == 0) {
                }
                if ((i12 & 256) == 0) {
                }
                if (h0VarA0.r((i13 & 38347923) == 38347922, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            g0Var2 = g0Var;
            if ((i11 & 3072) == 0) {
            }
            if ((i11 & 24576) == 0) {
            }
            i15 = i12 & 32;
            if (i15 != 0) {
            }
            fP = f10;
            i16 = i12 & 64;
            if (i16 == 0) {
            }
            if ((i12 & 128) == 0) {
            }
            if ((i12 & 256) == 0) {
            }
            if (h0VarA0.r((i13 & 38347923) == 38347922, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        i14 = i12 & 4;
        if (i14 == 0) {
        }
        g0Var2 = g0Var;
        if ((i11 & 3072) == 0) {
        }
        if ((i11 & 24576) == 0) {
        }
        i15 = i12 & 32;
        if (i15 != 0) {
        }
        fP = f10;
        i16 = i12 & 64;
        if (i16 == 0) {
        }
        if ((i12 & 128) == 0) {
        }
        if ((i12 & 256) == 0) {
        }
        if (h0VarA0.r((i13 & 38347923) == 38347922, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(int i10, Function3 function3, androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, Function2 function2, Function2 function22, androidx.compose.foundation.m6 m6Var, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        v(i10, function3, g0Var, j10, j11, f10, function2, function22, m6Var, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(int i10, androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, Function3 function3, Function2 function2, Function2 function22, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        s(i10, g0Var, j10, j11, f10, function3, function2, function22, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fa  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][androidx.compose.ui.UiComposable][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void y(final int i10, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.foundation.m6 m6Var, long j10, long j11, float f10, @qd.m Function3<? super x20, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, float f11, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        androidx.compose.foundation.m6 m6Var2;
        long jR;
        long jS;
        int i14;
        float f12;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        final androidx.compose.ui.g0 g0Var2;
        final Function2 function2I;
        final androidx.compose.foundation.m6 m6Var3;
        final long j12;
        final long j13;
        final float f13;
        final Function3<? super x20, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        final float f14;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var3;
        androidx.compose.foundation.m6 m6VarF;
        int i20;
        float fQ;
        float f15;
        long j14;
        androidx.compose.foundation.m6 m6Var4;
        long j15;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(519094802);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (h0VarA0.T(i10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i21 = i12 & 2;
        if (i21 != 0) {
            i13 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                i13 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i12 & 4) == 0) {
                    m6Var2 = m6Var;
                    int i22 = h0VarA0.M(m6Var2) ? 256 : 128;
                    i13 |= i22;
                } else {
                    m6Var2 = m6Var;
                }
                i13 |= i22;
            } else {
                m6Var2 = m6Var;
            }
            if ((i11 & 3072) != 0) {
                if ((i12 & 8) == 0) {
                    jR = j10;
                    int i23 = h0VarA0.U(jR) ? 2048 : 1024;
                    i13 |= i23;
                } else {
                    jR = j10;
                }
                i13 |= i23;
            } else {
                jR = j10;
            }
            if ((i11 & 24576) != 0) {
                if ((i12 & 16) == 0) {
                    jS = j11;
                    int i24 = h0VarA0.U(jS) ? 16384 : 8192;
                    i13 |= i24;
                } else {
                    jS = j11;
                }
                i13 |= i24;
            } else {
                jS = j11;
            }
            i14 = i12 & 32;
            if (i14 == 0) {
                i13 |= n.c.f61245m;
            } else {
                if ((196608 & i11) == 0) {
                    f12 = f10;
                    i13 |= h0VarA0.R(f12) ? 131072 : 65536;
                }
                i15 = i12 & 64;
                if (i15 != 0) {
                    i13 |= 1572864;
                } else if ((i11 & 1572864) == 0) {
                    i13 |= h0VarA0.t0(function3) ? 1048576 : 524288;
                }
                i16 = i12 & 128;
                if (i16 != 0) {
                    i13 |= 12582912;
                } else {
                    if ((i11 & 12582912) == 0) {
                        i17 = i16;
                        i13 |= h0VarA0.t0(function2) ? 8388608 : 4194304;
                    }
                    i18 = i12 & 256;
                    if (i18 == 0) {
                        i13 |= 100663296;
                    } else {
                        if ((i11 & 100663296) == 0) {
                            i19 = i18;
                            i13 |= h0VarA0.R(f11) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if ((i12 & 512) == 0) {
                            if ((i11 & 805306368) == 0) {
                                i13 |= h0VarA0.t0(function22) ? 536870912 : 268435456;
                            }
                            if (h0VarA0.r((i13 & 306783379) == 306783378, i13 & 1)) {
                                h0VarA0.E();
                                g0Var2 = g0Var;
                                function2I = function2;
                                m6Var3 = m6Var2;
                                j12 = jR;
                                j13 = jS;
                                f13 = f12;
                                function32 = function3;
                                f14 = f11;
                            } else {
                                h0VarA0.u0();
                                if ((i11 & 1) == 0 || h0VarA0.H()) {
                                    g0Var3 = i21 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                    if ((i12 & 4) != 0) {
                                        m6VarF = androidx.compose.foundation.b6.f(0, h0VarA0, 0, 1);
                                        i13 &= -897;
                                    } else {
                                        m6VarF = m6Var2;
                                    }
                                    if ((i12 & 8) != 0) {
                                        jR = k30.f24185a.r(h0VarA0, 6);
                                        i13 &= -7169;
                                    }
                                    if ((i12 & 16) != 0) {
                                        jS = k30.f24185a.s(h0VarA0, 6);
                                        i13 &= -57345;
                                    }
                                    float fP = i14 != 0 ? k30.f24185a.p() : f12;
                                    Function3<? super x20, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3E = i15 != 0 ? androidx.compose.runtime.internal.a0.e(610355265, true, new g(i10), h0VarA0, 54) : function3;
                                    function2I = i17 != 0 ? c7.f20767a.i() : function2;
                                    if (i19 != 0) {
                                        i20 = i13;
                                        long j16 = jR;
                                        f15 = fP;
                                        j14 = j16;
                                        fQ = k30.f24185a.q();
                                    } else {
                                        i20 = i13;
                                        long j17 = jR;
                                        fQ = f11;
                                        f15 = fP;
                                        j14 = j17;
                                    }
                                    long j18 = jS;
                                    m6Var4 = m6VarF;
                                    function32 = function3E;
                                    j15 = j18;
                                } else {
                                    h0VarA0.E();
                                    if ((i12 & 4) != 0) {
                                        i13 &= -897;
                                    }
                                    if ((i12 & 8) != 0) {
                                        i13 &= -7169;
                                    }
                                    if ((i12 & 16) != 0) {
                                        i13 &= -57345;
                                    }
                                    long j19 = jS;
                                    m6Var4 = m6Var2;
                                    j15 = j19;
                                    float f16 = f12;
                                    i20 = i13;
                                    j14 = jR;
                                    f15 = f16;
                                    g0Var3 = g0Var;
                                    function32 = function3;
                                    function2I = function2;
                                    fQ = f11;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    g0Var4 = g0Var3;
                                    androidx.compose.runtime.j0.Q(519094802, i20, -1, "androidx.compose.material3.SecondaryScrollableTabRow (TabRow.kt:339)");
                                } else {
                                    g0Var4 = g0Var3;
                                }
                                int i25 = i20 >> 3;
                                int i26 = (i20 & 126) | (i25 & 896) | (i25 & 7168) | (i25 & 57344) | ((i20 >> 9) & org.objectweb.asm.w.f117652d) | ((i20 << 12) & 3670016);
                                int i27 = i20 << 3;
                                int i28 = i26 | (29360128 & i27) | (i27 & 234881024) | (1879048192 & i20);
                                androidx.compose.ui.g0 g0Var5 = g0Var4;
                                t(i10, g0Var5, j14, j15, f15, fQ, m6Var4, function32, function2I, function22, h0VarA0, i28);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                f14 = fQ;
                                long j20 = j14;
                                g0Var2 = g0Var5;
                                m6Var3 = m6Var4;
                                f13 = f15;
                                j13 = j15;
                                j12 = j20;
                            }
                            o7VarC0 = h0VarA0.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.q30
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return y30.A(i10, g0Var2, m6Var3, j12, j13, f13, function32, function2I, f14, function22, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i13 |= 805306368;
                        if (h0VarA0.r((i13 & 306783379) == 306783378, i13 & 1)) {
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i19 = i18;
                    if ((i12 & 512) == 0) {
                    }
                    if (h0VarA0.r((i13 & 306783379) == 306783378, i13 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                    }
                }
                i17 = i16;
                i18 = i12 & 256;
                if (i18 == 0) {
                }
                i19 = i18;
                if ((i12 & 512) == 0) {
                }
                if (h0VarA0.r((i13 & 306783379) == 306783378, i13 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            f12 = f10;
            i15 = i12 & 64;
            if (i15 != 0) {
            }
            i16 = i12 & 128;
            if (i16 != 0) {
            }
            i17 = i16;
            i18 = i12 & 256;
            if (i18 == 0) {
            }
            i19 = i18;
            if ((i12 & 512) == 0) {
            }
            if (h0VarA0.r((i13 & 306783379) == 306783378, i13 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i11 & 3072) != 0) {
        }
        if ((i11 & 24576) != 0) {
        }
        i14 = i12 & 32;
        if (i14 == 0) {
        }
        f12 = f10;
        i15 = i12 & 64;
        if (i15 != 0) {
        }
        i16 = i12 & 128;
        if (i16 != 0) {
        }
        i17 = i16;
        i18 = i12 & 256;
        if (i18 == 0) {
        }
        i19 = i18;
        if ((i12 & 512) == 0) {
        }
        if (h0VarA0.r((i13 & 306783379) == 306783378, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f8  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for Binary Compatibility.")
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][androidx.compose.ui.UiComposable][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void z(final int i10, androidx.compose.ui.g0 g0Var, androidx.compose.foundation.m6 m6Var, long j10, long j11, float f10, Function3 function3, Function2 function2, final Function2 function22, androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.foundation.m6 m6Var2;
        long jR;
        long jS;
        int i14;
        float fP;
        int i15;
        int i16;
        int i17;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.foundation.m6 m6Var3;
        final long j12;
        final long j13;
        final float f11;
        final Function3 function32;
        final Function2 function23;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.m6 m6VarF;
        androidx.compose.foundation.m6 m6Var4;
        Function2 function2G;
        int i18;
        long j14;
        float f12;
        Function3 function33;
        androidx.compose.ui.g0 g0Var4;
        long j15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-712886596);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (h0VarA0.T(i10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i19 = i12 & 2;
        if (i19 != 0) {
            i13 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i12 & 4) == 0) {
                    m6Var2 = m6Var;
                    int i20 = h0VarA0.M(m6Var2) ? 256 : 128;
                    i13 |= i20;
                } else {
                    m6Var2 = m6Var;
                }
                i13 |= i20;
            } else {
                m6Var2 = m6Var;
            }
            if ((i11 & 3072) != 0) {
                if ((i12 & 8) == 0) {
                    jR = j10;
                    int i21 = h0VarA0.U(jR) ? 2048 : 1024;
                    i13 |= i21;
                } else {
                    jR = j10;
                }
                i13 |= i21;
            } else {
                jR = j10;
            }
            if ((i11 & 24576) != 0) {
                if ((i12 & 16) == 0) {
                    jS = j11;
                    int i22 = h0VarA0.U(jS) ? 16384 : 8192;
                    i13 |= i22;
                } else {
                    jS = j11;
                }
                i13 |= i22;
            } else {
                jS = j11;
            }
            i14 = i12 & 32;
            if (i14 == 0) {
                i13 |= n.c.f61245m;
            } else {
                if ((196608 & i11) == 0) {
                    fP = f10;
                    i13 |= h0VarA0.R(fP) ? 131072 : 65536;
                }
                i15 = i12 & 64;
                if (i15 != 0) {
                    i13 |= 1572864;
                } else if ((i11 & 1572864) == 0) {
                    i13 |= h0VarA0.t0(function3) ? 1048576 : 524288;
                }
                i16 = i12 & 128;
                if (i16 != 0) {
                    i13 |= 12582912;
                } else {
                    if ((i11 & 12582912) == 0) {
                        i17 = i16;
                        i13 |= h0VarA0.t0(function2) ? 8388608 : 4194304;
                    }
                    if ((i12 & 256) != 0) {
                        if ((i11 & 100663296) == 0) {
                            i13 |= h0VarA0.t0(function22) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if (h0VarA0.r((i13 & 38347923) != 38347922, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i11 & 1) == 0 || h0VarA0.H()) {
                                if (i19 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if ((i12 & 4) != 0) {
                                    m6VarF = androidx.compose.foundation.b6.f(0, h0VarA0, 0, 1);
                                    i13 &= -897;
                                } else {
                                    m6VarF = m6Var2;
                                }
                                if ((i12 & 8) != 0) {
                                    jR = k30.f24185a.r(h0VarA0, 6);
                                    i13 &= -7169;
                                }
                                if ((i12 & 16) != 0) {
                                    jS = k30.f24185a.s(h0VarA0, 6);
                                    i13 &= -57345;
                                }
                                if (i14 != 0) {
                                    fP = k30.f24185a.p();
                                }
                                Function3 function3E = i15 != 0 ? androidx.compose.runtime.internal.a0.e(407893741, true, new h(i10), h0VarA0, 54) : function3;
                                if (i17 != 0) {
                                    long j16 = jR;
                                    function33 = function3E;
                                    g0Var4 = g0Var2;
                                    j15 = jS;
                                    f12 = fP;
                                    function2G = c7.f20767a.g();
                                    i18 = i13;
                                    m6Var4 = m6VarF;
                                    j14 = j16;
                                } else {
                                    m6Var4 = m6VarF;
                                    long j17 = jS;
                                    function2G = function2;
                                    i18 = i13;
                                    j14 = jR;
                                    f12 = fP;
                                    function33 = function3E;
                                    g0Var4 = g0Var2;
                                    j15 = j17;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i12 & 4) != 0) {
                                    i13 &= -897;
                                }
                                if ((i12 & 8) != 0) {
                                    i13 &= -7169;
                                }
                                if ((i12 & 16) != 0) {
                                    i13 &= -57345;
                                }
                                g0Var4 = g0Var2;
                                m6Var4 = m6Var2;
                                j15 = jS;
                                function2G = function2;
                                i18 = i13;
                                j14 = jR;
                                f12 = fP;
                                function33 = function3;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-712886596, i18, -1, "androidx.compose.material3.SecondaryScrollableTabRow (TabRow.kt:1236)");
                            }
                            y(i10, g0Var4, m6Var4, j14, j15, f12, function33, function2G, k30.f24185a.q(), function22, h0VarA0, (i18 & 14) | 100663296 | (i18 & org.objectweb.asm.w.Y1) | (i18 & 896) | (i18 & 7168) | (57344 & i18) | (458752 & i18) | (3670016 & i18) | (29360128 & i18) | ((i18 << 3) & androidx.media3.common.z.J), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            function23 = function2G;
                            function32 = function33;
                            f11 = f12;
                            j13 = j15;
                            j12 = j14;
                            m6Var3 = m6Var4;
                            g0Var3 = g0Var4;
                        } else {
                            h0VarA0.E();
                            g0Var3 = g0Var2;
                            m6Var3 = m6Var2;
                            j12 = jR;
                            j13 = jS;
                            f11 = fP;
                            function32 = function3;
                            function23 = function2;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.m30
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return y30.B(i10, g0Var3, m6Var3, j12, j13, f11, function32, function23, function22, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 100663296;
                    if (h0VarA0.r((i13 & 38347923) != 38347922, i13 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i17 = i16;
                if ((i12 & 256) != 0) {
                }
                if (h0VarA0.r((i13 & 38347923) != 38347922, i13 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            fP = f10;
            i15 = i12 & 64;
            if (i15 != 0) {
            }
            i16 = i12 & 128;
            if (i16 != 0) {
            }
            i17 = i16;
            if ((i12 & 256) != 0) {
            }
            if (h0VarA0.r((i13 & 38347923) != 38347922, i13 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i11 & 3072) != 0) {
        }
        if ((i11 & 24576) != 0) {
        }
        i14 = i12 & 32;
        if (i14 == 0) {
        }
        fP = f10;
        i15 = i12 & 64;
        if (i15 != 0) {
        }
        i16 = i12 & 128;
        if (i16 != 0) {
        }
        i17 = i16;
        if ((i12 & 256) != 0) {
        }
        if (h0VarA0.r((i13 & 38347923) != 38347922, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }
}