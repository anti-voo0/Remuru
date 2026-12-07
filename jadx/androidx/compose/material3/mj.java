package androidx.compose.material3;

import androidx.compose.material3.oj;
import androidx.compose.runtime.h0;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ListItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001f\u001a¦\u0001\u0010\u000f\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0015\b\u0002\u0010\u0006\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00022\u0015\b\u0002\u0010\u0007\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00022\u0015\b\u0002\u0010\b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00022\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001av\u0010\u0016\u001a\u00020\u00012\u0013\u0010\u0011\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00022\u0013\u0010\u0012\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00022\u0011\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u0013\u0010\u0014\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00022\u0013\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u0002H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001aK\u0010\"\u001a\u00020\u0019*\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#\u001aS\u0010,\u001a\u00020\u0019*\u00020\u00182\u0006\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u00192\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u00192\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b,\u0010-\u001au\u0010=\u001a\u00020<*\u00020.2\u0006\u0010/\u001a\u00020\u00192\u0006\u00100\u001a\u00020\u00192\b\u00102\u001a\u0004\u0018\u0001012\b\u00103\u001a\u0004\u0018\u0001012\b\u00104\u001a\u0004\u0018\u0001012\b\u00105\u001a\u0004\u0018\u0001012\b\u00106\u001a\u0004\u0018\u0001012\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\u00192\u0006\u0010;\u001a\u00020\u0019H\u0002¢\u0006\u0004\b=\u0010>\u001a2\u0010D\u001a\u00020\u00012\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020A2\u0011\u0010C\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0002H\u0003¢\u0006\u0004\bD\u0010E\u001a\u001b\u0010H\u001a\u000207*\u00020F2\u0006\u0010G\u001a\u00020\u0019H\u0002¢\u0006\u0004\bH\u0010I\u001a\u0017\u0010J\u001a\u00020\f2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\bJ\u0010K\" \u0010R\u001a\u00020\f8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bL\u0010M\u0012\u0004\bP\u0010Q\u001a\u0004\bN\u0010O\" \u0010V\u001a\u00020\f8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bS\u0010M\u0012\u0004\bU\u0010Q\u001a\u0004\bT\u0010O\" \u0010Z\u001a\u00020\f8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bW\u0010M\u0012\u0004\bY\u0010Q\u001a\u0004\bX\u0010O\" \u0010^\u001a\u00020\f8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b[\u0010M\u0012\u0004\b]\u0010Q\u001a\u0004\b\\\u0010O\" \u0010b\u001a\u00020\f8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b_\u0010M\u0012\u0004\ba\u0010Q\u001a\u0004\b`\u0010O\" \u0010d\u001a\u00020\f8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010M\u0012\u0004\bc\u0010Q\u001a\u0004\bM\u0010O¨\u0006e"}, d2 = {"Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "headlineContent", "Landroidx/compose/ui/g0;", "modifier", "overlineContent", "supportingContent", "leadingContent", "trailingContent", "Landroidx/compose/material3/fj;", "colors", "Landroidx/compose/ui/unit/i;", "tonalElevation", "shadowElevation", "f", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/fj;FFLandroidx/compose/runtime/h0;II)V", "leading", "trailing", "headline", "overline", "supporting", "g", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/layout/b0;", "", "leadingWidth", "trailingWidth", "headlineWidth", "overlineWidth", "supportingWidth", "horizontalPadding", "Landroidx/compose/ui/unit/c;", "constraints", "u", "(Landroidx/compose/ui/layout/b0;IIIIIIJ)I", "leadingHeight", "trailingHeight", "headlineHeight", "overlineHeight", "supportingHeight", "Landroidx/compose/material3/oj;", "listItemType", "verticalPadding", "t", "(Landroidx/compose/ui/layout/b0;IIIIIIIJ)I", "Landroidx/compose/ui/layout/h1;", "width", "height", "Landroidx/compose/ui/layout/t2;", "leadingPlaceable", "trailingPlaceable", "headlinePlaceable", "overlinePlaceable", "supportingPlaceable", "", "isThreeLine", "startPadding", "endPadding", "topPadding", "Landroidx/compose/ui/layout/g1;", "I", "(Landroidx/compose/ui/layout/h1;IILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;ZIII)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/graphics/h2;", "color", "Lc0/f3;", "textToken", "content", "k", "(JLc0/f3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/unit/e;", "estimatedSupportingHeight", "H", "(Landroidx/compose/ui/unit/e;I)Z", "K", "(I)F", "a", "F", "D", "()F", "E", "()V", "ListItemVerticalPadding", "b", "B", "C", "ListItemThreeLineVerticalPadding", "c", "z", "A", "ListItemStartPadding", "d", "x", "y", "ListItemEndPadding", "e", "v", "w", "LeadingContentEndPadding", "G", "TrailingContentStartPadding", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nListItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItem.kt\nandroidx/compose/material3/ListItemKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,769:1\n1282#2,6:770\n1282#2,6:776\n1247#2,6:790\n165#3:782\n163#3,7:783\n79#3,6:796\n86#3,3:811\n89#3,2:820\n93#3:825\n171#3:826\n347#4,9:802\n356#4,3:822\n4206#5,6:814\n113#6:827\n113#6:828\n113#6:829\n113#6:830\n113#6:831\n113#6:832\n*S KotlinDebug\n*F\n+ 1 ListItem.kt\nandroidx/compose/material3/ListItemKt\n*L\n158#1:770,6\n183#1:776,6\n184#1:790,6\n184#1:782\n184#1:783,7\n184#1:796,6\n184#1:811,3\n184#1:820,2\n184#1:825\n184#1:826\n184#1:802,9\n184#1:822,3\n184#1:814,6\n743#1:827\n745#1:828\n747#1:829\n749#1:830\n753#1:831\n757#1:832\n*E\n"})
public final class mj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f24956a = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f24957b = 12;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f24958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f24959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f24960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f24961f;

    /* JADX INFO: compiled from: ListItem.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24964c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24965d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24966e;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25) {
            this.f24962a = function2;
            this.f24963b = function22;
            this.f24964c = function23;
            this.f24965d = function24;
            this.f24966e = function25;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1192488737, i10, -1, "androidx.compose.material3.ListItem.<anonymous> (ListItem.kt:164)");
            }
            mj.g(this.f24962a, this.f24963b, this.f24964c, this.f24965d, this.f24966e, h0Var, androidx.media3.exoplayer.i5.R0);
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

    /* JADX INFO: compiled from: ListItem.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ fj f24967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24968b;

        /* JADX WARN: Multi-variable type inference failed */
        b(fj fjVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f24967a = fjVar;
            this.f24968b = function2;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(629852750, i10, -1, "androidx.compose.material3.ListItem.<anonymous> (ListItem.kt:106)");
            }
            mj.k(this.f24967a.m(true), c0.d1.f66886a.x(), this.f24968b, h0Var, 48);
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

    /* JADX INFO: compiled from: ListItem.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nListItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItem.kt\nandroidx/compose/material3/ListItemKt$ListItem$decoratedLeadingContent$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,769:1\n70#2:770\n67#2,9:771\n77#2:810\n79#3,6:780\n86#3,3:795\n89#3,2:804\n93#3:809\n347#4,9:786\n356#4,3:806\n4206#5,6:798\n*S KotlinDebug\n*F\n+ 1 ListItem.kt\nandroidx/compose/material3/ListItemKt$ListItem$decoratedLeadingContent$1$1\n*L\n136#1:770\n136#1:771,9\n136#1:810\n136#1:780,6\n136#1:795,3\n136#1:804,2\n136#1:809\n136#1:786,9\n136#1:806,3\n136#1:798,6\n*E\n"})
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ fj f24969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24970b;

        /* JADX WARN: Multi-variable type inference failed */
        c(fj fjVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f24969a = fjVar;
            this.f24970b = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(449548451, i10, -1, "androidx.compose.material3.ListItem.<anonymous>.<anonymous> (ListItem.kt:135)");
            }
            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.ui.g0.O, 0.0f, 0.0f, mj.v(), 0.0f, 11, null);
            fj fjVar = this.f24969a;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f24970b;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarW);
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
            Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
            androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(fjVar.n(true))), function2, h0Var, androidx.compose.runtime.h6.f30453i);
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

    /* JADX INFO: compiled from: ListItem.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ fj f24971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24972b;

        /* JADX WARN: Multi-variable type inference failed */
        d(fj fjVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f24971a = fjVar;
            this.f24972b = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(372414991, i10, -1, "androidx.compose.material3.ListItem.<anonymous>.<anonymous> (ListItem.kt:125)");
            }
            mj.k(this.f24971a.o(), c0.d1.f66886a.O(), this.f24972b, h0Var, 48);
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

    /* JADX INFO: compiled from: ListItem.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ fj f24973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24974b;

        /* JADX WARN: Multi-variable type inference failed */
        e(fj fjVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f24973a = fjVar;
            this.f24974b = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1291211644, i10, -1, "androidx.compose.material3.ListItem.<anonymous>.<anonymous> (ListItem.kt:115)");
            }
            mj.k(this.f24973a.p(), c0.d1.f66886a.V(), this.f24974b, h0Var, 48);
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

    /* JADX INFO: compiled from: ListItem.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nListItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItem.kt\nandroidx/compose/material3/ListItemKt$ListItem$decoratedTrailingContent$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,769:1\n70#2:770\n67#2,9:771\n77#2:810\n79#3,6:780\n86#3,3:795\n89#3,2:804\n93#3:809\n347#4,9:786\n356#4,3:806\n4206#5,6:798\n*S KotlinDebug\n*F\n+ 1 ListItem.kt\nandroidx/compose/material3/ListItemKt$ListItem$decoratedTrailingContent$1$1\n*L\n147#1:770\n147#1:771,9\n147#1:810\n147#1:780,6\n147#1:795,3\n147#1:804,2\n147#1:809\n147#1:786,9\n147#1:806,3\n147#1:798,6\n*E\n"})
    static final class f implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ fj f24975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24976b;

        /* JADX WARN: Multi-variable type inference failed */
        f(fj fjVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f24975a = fjVar;
            this.f24976b = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1946411067, i10, -1, "androidx.compose.material3.ListItem.<anonymous>.<anonymous> (ListItem.kt:146)");
            }
            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.ui.g0.O, mj.F(), 0.0f, 0.0f, 0.0f, 14, null);
            fj fjVar = this.f24975a;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f24976b;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarW);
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
            Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
            mj.k(fjVar.q(true), c0.d1.f66886a.b0(), function2, h0Var, 48);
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

    static {
        float f10 = 16;
        f24958c = f10;
        f24959d = f10;
        f24960e = f10;
        f24961f = f10;
    }

    @androidx.annotation.m1
    public static /* synthetic */ void A() {
    }

    public static final float B() {
        return f24957b;
    }

    @androidx.annotation.m1
    public static /* synthetic */ void C() {
    }

    public static final float D() {
        return f24956a;
    }

    @androidx.annotation.m1
    public static /* synthetic */ void E() {
    }

    public static final float F() {
        return f24961f;
    }

    @androidx.annotation.m1
    public static /* synthetic */ void G() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean H(androidx.compose.ui.unit.e eVar, int i10) {
        return i10 > eVar.Ha(androidx.compose.ui.unit.b0.m(30));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 I(androidx.compose.ui.layout.h1 h1Var, final int i10, final int i11, final androidx.compose.ui.layout.t2 t2Var, final androidx.compose.ui.layout.t2 t2Var2, final androidx.compose.ui.layout.t2 t2Var3, final androidx.compose.ui.layout.t2 t2Var4, final androidx.compose.ui.layout.t2 t2Var5, final boolean z10, final int i12, final int i13, final int i14) {
        return androidx.compose.ui.layout.h1.h8(h1Var, i10, i11, null, new Function1() { // from class: androidx.compose.material3.hj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return mj.J(t2Var, i12, z10, i14, t2Var3, t2Var4, t2Var5, i11, t2Var2, i10, i13, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(androidx.compose.ui.layout.t2 t2Var, int i10, boolean z10, int i11, androidx.compose.ui.layout.t2 t2Var2, androidx.compose.ui.layout.t2 t2Var3, androidx.compose.ui.layout.t2 t2Var4, int i12, androidx.compose.ui.layout.t2 t2Var5, int i13, int i14, t2.a aVar) {
        if (t2Var != null) {
            t2.a.e0(aVar, t2Var, i10, z10 ? i11 : androidx.compose.ui.e.f31990a.q().a(t2Var.t1(), i12), 0.0f, 4, null);
        }
        int iC = androidx.compose.material3.internal.u2.c(t2Var) + i10;
        int iA = z10 ? i11 : androidx.compose.ui.e.f31990a.q().a(androidx.compose.material3.internal.u2.a(t2Var4) + androidx.compose.material3.internal.u2.a(t2Var3) + androidx.compose.material3.internal.u2.a(t2Var2), i12);
        if (t2Var3 != null) {
            t2.a.e0(aVar, t2Var3, iC, iA, 0.0f, 4, null);
        }
        int iA2 = iA + androidx.compose.material3.internal.u2.a(t2Var3);
        if (t2Var2 != null) {
            t2.a.e0(aVar, t2Var2, iC, iA2, 0.0f, 4, null);
        }
        int iA3 = iA2 + androidx.compose.material3.internal.u2.a(t2Var2);
        if (t2Var4 != null) {
            t2.a.e0(aVar, t2Var4, iC, iA3, 0.0f, 4, null);
        }
        if (t2Var5 != null) {
            int iW1 = (i13 - i14) - t2Var5.w1();
            if (!z10) {
                i11 = androidx.compose.ui.e.f31990a.q().a(t2Var5.t1(), i12);
            }
            t2.a.e0(aVar, t2Var5, iW1, i11, 0.0f, 4, null);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float K(int i10) {
        oj.f25658b.getClass();
        return i10 == oj.f25661e ? f24957b : f24956a;
    }

    public static Unit a(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f9  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.m fj fjVar, float f10, float f11, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        int i14;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        int i15;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        int i16;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        androidx.compose.runtime.h0 h0Var2;
        final float f12;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213;
        final fj fjVar2;
        final float f13;
        androidx.compose.runtime.o7 o7VarC0;
        fj fjVarA;
        int i22;
        float f14;
        int i23;
        float f15;
        fj fjVar3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function214;
        androidx.compose.runtime.internal.g gVarE;
        androidx.compose.runtime.internal.g gVarE2;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function215;
        androidx.compose.runtime.internal.g gVarE3;
        androidx.compose.runtime.internal.g gVar;
        Object objR0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(487133126);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i24 = i11 & 2;
        if (i24 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    function26 = function22;
                    i12 |= h0VarA0.t0(function26) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        function27 = function23;
                        i12 |= h0VarA0.t0(function27) ? 2048 : 1024;
                    }
                    i15 = i11 & 16;
                    if (i15 == 0) {
                        i12 |= 24576;
                    } else {
                        if ((i10 & 24576) == 0) {
                            function28 = function24;
                            i12 |= h0VarA0.t0(function28) ? 16384 : 8192;
                        }
                        i16 = i11 & 32;
                        if (i16 != 0) {
                            i12 |= n.c.f61245m;
                        } else {
                            if ((196608 & i10) == 0) {
                                function29 = function25;
                                i12 |= h0VarA0.t0(function29) ? 131072 : 65536;
                            }
                            if ((i10 & 1572864) == 0) {
                                i12 |= ((i11 & 64) == 0 && h0VarA0.M(fjVar)) ? 1048576 : 524288;
                            }
                            i17 = i11 & 128;
                            if (i17 == 0) {
                                i12 |= 12582912;
                            } else {
                                if ((i10 & 12582912) == 0) {
                                    i18 = i17;
                                    i12 |= h0VarA0.R(f10) ? 8388608 : 4194304;
                                }
                                i19 = i11 & 256;
                                if (i19 == 0) {
                                    if ((i10 & 100663296) == 0) {
                                        i20 = i19;
                                        i12 |= h0VarA0.R(f11) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                                    }
                                    i21 = i12;
                                    if (h0VarA0.r((i12 & 38347923) == 38347922, i21 & 1)) {
                                        h0Var2 = h0VarA0;
                                        h0Var2.E();
                                        f12 = f10;
                                        g0Var3 = g0Var2;
                                        function210 = function26;
                                        function211 = function27;
                                        function212 = function28;
                                        function213 = function29;
                                        fjVar2 = fjVar;
                                        f13 = f11;
                                    } else {
                                        h0VarA0.u0();
                                        androidx.compose.runtime.internal.g gVarE4 = null;
                                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                                            if (i24 != 0) {
                                                g0Var2 = androidx.compose.ui.g0.O;
                                            }
                                            if (i13 != 0) {
                                                function26 = null;
                                            }
                                            if (i14 != 0) {
                                                function27 = null;
                                            }
                                            if (i15 != 0) {
                                                function28 = null;
                                            }
                                            if (i16 != 0) {
                                                function29 = null;
                                            }
                                            if ((i11 & 64) != 0) {
                                                fjVarA = gj.f22238a.a(h0VarA0, 6);
                                                i22 = i21 & (-3670017);
                                            } else {
                                                fjVarA = fjVar;
                                                i22 = i21;
                                            }
                                            float f16 = i18 != 0 ? gj.f22238a.f() : f10;
                                            if (i20 != 0) {
                                                f15 = f16;
                                                f14 = gj.f22238a.f();
                                                fjVar3 = fjVarA;
                                                i23 = i22;
                                            } else {
                                                f14 = f11;
                                                i23 = i22;
                                                f15 = f16;
                                                function213 = function29;
                                                fjVar3 = fjVarA;
                                                function214 = function28;
                                                h0VarA0.i0();
                                                if (androidx.compose.runtime.j0.G()) {
                                                    androidx.compose.runtime.j0.Q(487133126, i23, -1, "androidx.compose.material3.ListItem (ListItem.kt:104)");
                                                }
                                                androidx.compose.runtime.internal.g gVarE5 = androidx.compose.runtime.internal.a0.e(629852750, true, new b(fjVar3, function2), h0VarA0, 54);
                                                if (function27 != null) {
                                                    h0VarA0.N(-510713870);
                                                    h0VarA0.J();
                                                    gVarE = null;
                                                } else {
                                                    h0VarA0.N(-510713869);
                                                    gVarE = androidx.compose.runtime.internal.a0.e(-1291211644, true, new e(fjVar3, function27), h0VarA0, 54);
                                                    h0VarA0.J();
                                                }
                                                if (function26 != null) {
                                                    h0VarA0.N(-510395686);
                                                    h0VarA0.J();
                                                    gVarE2 = null;
                                                } else {
                                                    h0VarA0.N(-510395685);
                                                    gVarE2 = androidx.compose.runtime.internal.a0.e(372414991, true, new d(fjVar3, function26), h0VarA0, 54);
                                                    h0VarA0.J();
                                                }
                                                if (function214 != null) {
                                                    h0VarA0.N(-510083888);
                                                    h0VarA0.J();
                                                    function215 = function214;
                                                    gVarE3 = null;
                                                } else {
                                                    h0VarA0.N(-510083887);
                                                    function215 = function214;
                                                    gVarE3 = androidx.compose.runtime.internal.a0.e(449548451, true, new c(fjVar3, function214), h0VarA0, 54);
                                                    h0VarA0.J();
                                                }
                                                if (function213 != null) {
                                                    h0VarA0.N(-509666659);
                                                    h0VarA0.J();
                                                    gVar = gVarE3;
                                                } else {
                                                    h0VarA0.N(-509666658);
                                                    gVar = gVarE3;
                                                    gVarE4 = androidx.compose.runtime.internal.a0.e(1946411067, true, new f(fjVar3, function213), h0VarA0, 54);
                                                    h0VarA0.J();
                                                }
                                                g0.a aVar = androidx.compose.ui.g0.O;
                                                objR0 = h0VarA0.r0();
                                                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                                    objR0 = new jj();
                                                    h0VarA0.h0(objR0);
                                                }
                                                androidx.compose.runtime.internal.g gVar2 = gVarE4;
                                                int i25 = i23 >> 9;
                                                h0Var2 = h0VarA0;
                                                t10.c(androidx.compose.ui.semantics.y.e(aVar, true, (Function1) objR0).w3(g0Var2), gj.f22238a.g(h0VarA0, 6), fjVar3.a(), fjVar3.m(true), f15, f14, null, androidx.compose.runtime.internal.a0.e(1192488737, true, new a(gVar, gVar2, gVarE5, gVarE2, gVarE), h0VarA0, 54), h0Var2, (57344 & i25) | 12582912 | (i25 & org.objectweb.asm.w.f117652d), 64);
                                                if (androidx.compose.runtime.j0.G()) {
                                                    androidx.compose.runtime.j0.P();
                                                }
                                                g0Var3 = g0Var2;
                                                function210 = function26;
                                                fjVar2 = fjVar3;
                                                function211 = function27;
                                                f12 = f15;
                                                f13 = f14;
                                                function212 = function215;
                                            }
                                        } else {
                                            h0VarA0.E();
                                            if ((i11 & 64) != 0) {
                                                fjVar3 = fjVar;
                                                f15 = f10;
                                                f14 = f11;
                                                i23 = i21 & (-3670017);
                                            } else {
                                                fjVar3 = fjVar;
                                                f15 = f10;
                                                f14 = f11;
                                                i23 = i21;
                                            }
                                        }
                                        function214 = function28;
                                        function213 = function29;
                                        h0VarA0.i0();
                                        if (androidx.compose.runtime.j0.G()) {
                                        }
                                        androidx.compose.runtime.internal.g gVarE52 = androidx.compose.runtime.internal.a0.e(629852750, true, new b(fjVar3, function2), h0VarA0, 54);
                                        if (function27 != null) {
                                        }
                                        if (function26 != null) {
                                        }
                                        if (function214 != null) {
                                        }
                                        if (function213 != null) {
                                        }
                                        g0.a aVar2 = androidx.compose.ui.g0.O;
                                        objR0 = h0VarA0.r0();
                                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        }
                                        androidx.compose.runtime.internal.g gVar22 = gVarE4;
                                        int i252 = i23 >> 9;
                                        h0Var2 = h0VarA0;
                                        t10.c(androidx.compose.ui.semantics.y.e(aVar2, true, (Function1) objR0).w3(g0Var2), gj.f22238a.g(h0VarA0, 6), fjVar3.a(), fjVar3.m(true), f15, f14, null, androidx.compose.runtime.internal.a0.e(1192488737, true, new a(gVar, gVar22, gVarE52, gVarE2, gVarE), h0VarA0, 54), h0Var2, (57344 & i252) | 12582912 | (i252 & org.objectweb.asm.w.f117652d), 64);
                                        if (androidx.compose.runtime.j0.G()) {
                                        }
                                        g0Var3 = g0Var2;
                                        function210 = function26;
                                        fjVar2 = fjVar3;
                                        function211 = function27;
                                        f12 = f15;
                                        f13 = f14;
                                        function212 = function215;
                                    }
                                    o7VarC0 = h0Var2.c0();
                                    if (o7VarC0 == null) {
                                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.kj
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) {
                                                return mj.j(function2, g0Var3, function210, function211, function212, function213, fjVar2, f12, f13, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                i12 |= 100663296;
                                i20 = i19;
                                i21 = i12;
                                if (h0VarA0.r((i12 & 38347923) == 38347922, i21 & 1)) {
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 == null) {
                                }
                            }
                            i18 = i17;
                            i19 = i11 & 256;
                            if (i19 == 0) {
                            }
                            i20 = i19;
                            i21 = i12;
                            if (h0VarA0.r((i12 & 38347923) == 38347922, i21 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                            }
                        }
                        function29 = function25;
                        if ((i10 & 1572864) == 0) {
                        }
                        i17 = i11 & 128;
                        if (i17 == 0) {
                        }
                        i18 = i17;
                        i19 = i11 & 256;
                        if (i19 == 0) {
                        }
                        i20 = i19;
                        i21 = i12;
                        if (h0VarA0.r((i12 & 38347923) == 38347922, i21 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    function28 = function24;
                    i16 = i11 & 32;
                    if (i16 != 0) {
                    }
                    function29 = function25;
                    if ((i10 & 1572864) == 0) {
                    }
                    i17 = i11 & 128;
                    if (i17 == 0) {
                    }
                    i18 = i17;
                    i19 = i11 & 256;
                    if (i19 == 0) {
                    }
                    i20 = i19;
                    i21 = i12;
                    if (h0VarA0.r((i12 & 38347923) == 38347922, i21 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                function27 = function23;
                i15 = i11 & 16;
                if (i15 == 0) {
                }
                function28 = function24;
                i16 = i11 & 32;
                if (i16 != 0) {
                }
                function29 = function25;
                if ((i10 & 1572864) == 0) {
                }
                i17 = i11 & 128;
                if (i17 == 0) {
                }
                i18 = i17;
                i19 = i11 & 256;
                if (i19 == 0) {
                }
                i20 = i19;
                i21 = i12;
                if (h0VarA0.r((i12 & 38347923) == 38347922, i21 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            function26 = function22;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            function27 = function23;
            i15 = i11 & 16;
            if (i15 == 0) {
            }
            function28 = function24;
            i16 = i11 & 32;
            if (i16 != 0) {
            }
            function29 = function25;
            if ((i10 & 1572864) == 0) {
            }
            i17 = i11 & 128;
            if (i17 == 0) {
            }
            i18 = i17;
            i19 = i11 & 256;
            if (i19 == 0) {
            }
            i20 = i19;
            i21 = i12;
            if (h0VarA0.r((i12 & 38347923) == 38347922, i21 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        function26 = function22;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        function27 = function23;
        i15 = i11 & 16;
        if (i15 == 0) {
        }
        function28 = function24;
        i16 = i11 & 32;
        if (i16 != 0) {
        }
        function29 = function25;
        if ((i10 & 1572864) == 0) {
        }
        i17 = i11 & 128;
        if (i17 == 0) {
        }
        i18 = i17;
        i19 = i11 & 256;
        if (i19 == 0) {
        }
        i20 = i19;
        i21 = i12;
        if (h0VarA0.r((i12 & 38347923) == 38347922, i21 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][_][_][_][_]]")
    @androidx.compose.runtime.q
    public static final void g(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-61277522);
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
            i11 |= h0VarA0.t0(function25) ? 16384 : 8192;
        }
        if (h0VarA0.r((i11 & 9363) != 9362, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-61277522, i11, -1, "androidx.compose.material3.ListItemLayout (ListItem.kt:181)");
            }
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = new nj();
                h0VarA0.h0(objR0);
            }
            nj njVar = (nj) objR0;
            List listQ = CollectionsKt.Q(function23, function24 == null ? u6.f27840a.a() : function24, function25 == null ? u6.f27840a.d() : function25, function2 == null ? u6.f27840a.b() : function2, function22 == null ? u6.f27840a.c() : function22);
            g0.a aVar2 = androidx.compose.ui.g0.O;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2E = androidx.compose.ui.layout.s0.e(listQ);
            Object objR02 = h0VarA0.r0();
            if (objR02 == aVar.a()) {
                objR02 = new androidx.compose.ui.layout.n1(njVar);
                h0VarA0.h0(objR02);
            }
            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR02;
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, aVar2);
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
            Function2 function2A = androidx.compose.material.n.a(aVar3, h0VarA0, f1Var, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            ((androidx.compose.runtime.internal.z) function2E).invoke(h0VarA0, androidx.compose.material.j.a(aVar3, h0VarA0, g0VarN, 0));
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ij
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return mj.h(function2, function22, function23, function24, function25, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        g(function2, function22, function23, function24, function25, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private static final Unit i(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, Function2 function23, Function2 function24, Function2 function25, fj fjVar, float f10, float f11, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        f(function2, g0Var, function22, function23, function24, function25, fjVar, f10, f11, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    public static final void k(long j10, final c0.f3 f3Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        long j11;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-285397024);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.U(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.T(f3Var.ordinal()) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-285397024, i11, -1, "androidx.compose.material3.ProvideTextStyleFromToken (ListItem.kt:703)");
            }
            j11 = j10;
            androidx.compose.material3.internal.k3.b(j11, ma0.e(f3Var, h0VarA0, (i11 >> 3) & 14), function2, h0VarA0, i11 & 910);
            function22 = function2;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            j11 = j10;
            function22 = function2;
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            final long j12 = j11;
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.lj
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return mj.l(j12, f3Var, function22, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(long j10, c0.f3 f3Var, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        k(j10, f3Var, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int t(androidx.compose.ui.layout.b0 b0Var, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10) {
        float fC0;
        oj.a aVar = oj.f25658b;
        aVar.getClass();
        if (i15 == oj.f25659c) {
            fC0 = c0.d1.f66886a.M();
        } else {
            aVar.getClass();
            fC0 = i15 == oj.f25660d ? c0.d1.f66886a.c0() : c0.d1.f66886a.W();
        }
        int iMax = Math.max(Math.max(androidx.compose.ui.unit.c.q(j10), b0Var.f8(fC0)), Math.max(i10, Math.max(i12 + i13 + i14, i11)) + i16);
        int iO = androidx.compose.ui.unit.c.o(j10);
        return iMax > iO ? iO : iMax;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int u(androidx.compose.ui.layout.b0 b0Var, int i10, int i11, int i12, int i13, int i14, int i15, long j10) {
        if (androidx.compose.ui.unit.c.j(j10)) {
            return androidx.compose.ui.unit.c.p(j10);
        }
        return i15 + i10 + Math.max(i12, Math.max(i13, i14)) + i11;
    }

    public static final float v() {
        return f24960e;
    }

    @androidx.annotation.m1
    public static /* synthetic */ void w() {
    }

    public static final float x() {
        return f24959d;
    }

    @androidx.annotation.m1
    public static /* synthetic */ void y() {
    }

    public static final float z() {
        return f24958c;
    }
}