package androidx.compose.material3;

import androidx.compose.runtime.h0;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Scaffold.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a®\u0001\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0013\b\u0002\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0013\b\u0002\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0013\b\u0002\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0013\b\u0002\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u0010¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0084\u0001\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\t2\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u0010¢\u0006\u0002\b\u00042\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "topBar", "bottomBar", "snackbarHost", "floatingActionButton", "Landroidx/compose/material3/ig;", "floatingActionButtonPosition", "Landroidx/compose/ui/graphics/h2;", "containerColor", "contentColor", "Landroidx/compose/foundation/layout/qa;", "contentWindowInsets", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/g8;", "content", "f", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IJJLandroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "fabPosition", "snackbar", "fab", "g", "(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/unit/i;", "a", "F", "FabSpacing", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,364:1\n1282#2,6:365\n1282#2,6:371\n1282#2,6:377\n1282#2,6:383\n1282#2,6:389\n1282#2,6:395\n1282#2,6:401\n1282#2,6:407\n1282#2,6:413\n1#3:419\n113#4:420\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt\n*L\n95#1:365,6\n98#1:371,6\n143#1:377,6\n159#1:383,6\n160#1:389,6\n161#1:395,6\n163#1:401,6\n164#1:407,6\n165#1:413,6\n355#1:420\n*E\n"})
public final class qt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f26557a = 16;

    /* JADX INFO: compiled from: Scaffold.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f26558a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f26559b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.g8, androidx.compose.runtime.h0, Integer, Unit> f26560c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f26561d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f26562e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.b3 f26563f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f26564g;

        /* JADX WARN: Multi-variable type inference failed */
        a(int i10, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function3<? super androidx.compose.foundation.layout.g8, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, androidx.compose.material3.internal.b3 b3Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24) {
            this.f26558a = i10;
            this.f26559b = function2;
            this.f26560c = function3;
            this.f26561d = function22;
            this.f26562e = function23;
            this.f26563f = b3Var;
            this.f26564g = function24;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(848889571, i10, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:104)");
            }
            qt.g(this.f26558a, this.f26559b, this.f26560c, this.f26561d, this.f26562e, this.f26563f, this.f26564g, h0Var, 0);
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

    /* JADX INFO: compiled from: Scaffold.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$bodyContent$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,364:1\n70#2:365\n66#2,10:366\n77#2:406\n79#3,6:376\n86#3,3:391\n89#3,2:400\n93#3:405\n347#4,9:382\n356#4,3:402\n4206#5,6:394\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$bodyContent$1$1\n*L\n163#1:365\n163#1:366,10\n163#1:406\n163#1:376,6\n163#1:391,3\n163#1:400,2\n163#1:405\n163#1:382,9\n163#1:402,3\n163#1:394,6\n*E\n"})
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.g8, androidx.compose.runtime.h0, Integer, Unit> f26565a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f26566b;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function3<? super androidx.compose.foundation.layout.g8, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, d dVar) {
            this.f26565a = function3;
            this.f26566b = dVar;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1776388365, i10, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous> (Scaffold.kt:162)");
            }
            Function3<androidx.compose.foundation.layout.g8, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f26565a;
            d dVar = this.f26566b;
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar);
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
            function3.r(dVar, h0Var, androidx.compose.material.j.a(aVar2, h0Var, g0VarN, 6));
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

    /* JADX INFO: compiled from: Scaffold.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$bottomBarContent$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,364:1\n70#2:365\n66#2,10:366\n77#2:406\n79#3,6:376\n86#3,3:391\n89#3,2:400\n93#3:405\n347#4,9:382\n356#4,3:402\n4206#5,6:394\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$bottomBarContent$1$1\n*L\n164#1:365\n164#1:366,10\n164#1:406\n164#1:376,6\n164#1:391,3\n164#1:400,2\n164#1:405\n164#1:382,9\n164#1:402,3\n164#1:394,6\n*E\n"})
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f26567a;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f26567a = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1731662488, i10, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous> (Scaffold.kt:163)");
            }
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f26567a;
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar);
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

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Scaffold.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\bR+\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00018F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"androidx/compose/material3/qt$d", "Landroidx/compose/foundation/layout/g8;", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/i;", "b", "(Landroidx/compose/ui/unit/x;)F", "d", "()F", "c", "a", "<set-?>", "Landroidx/compose/runtime/e5;", "e", "()Landroidx/compose/foundation/layout/g8;", "f", "(Landroidx/compose/foundation/layout/g8;)V", "paddingHolder", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$contentPadding$1$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,364:1\n113#2:365\n85#3:366\n117#3,2:367\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$contentPadding$1$1\n*L\n145#1:365\n145#1:366\n145#1:367,2\n*E\n"})
    public static final class d implements androidx.compose.foundation.layout.g8 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.compose.runtime.e5 f26568b = androidx.compose.runtime.y8.g(androidx.compose.foundation.layout.d8.f(0), null, 2, null);

        d() {
        }

        @Override // androidx.compose.foundation.layout.g8
        public float a() {
            return e().a();
        }

        @Override // androidx.compose.foundation.layout.g8
        public float b(androidx.compose.ui.unit.x xVar) {
            return e().b(xVar);
        }

        @Override // androidx.compose.foundation.layout.g8
        public float c(androidx.compose.ui.unit.x xVar) {
            return e().c(xVar);
        }

        @Override // androidx.compose.foundation.layout.g8
        public float d() {
            return e().d();
        }

        public final androidx.compose.foundation.layout.g8 e() {
            return (androidx.compose.foundation.layout.g8) this.f26568b.getValue();
        }

        public final void f(androidx.compose.foundation.layout.g8 g8Var) {
            this.f26568b.setValue(g8Var);
        }
    }

    /* JADX INFO: compiled from: Scaffold.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$fabContent$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,364:1\n70#2:365\n66#2,10:366\n77#2:406\n79#3,6:376\n86#3,3:391\n89#3,2:400\n93#3:405\n347#4,9:382\n356#4,3:402\n4206#5,6:394\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$fabContent$1$1\n*L\n161#1:365\n161#1:366,10\n161#1:406\n161#1:376,6\n161#1:391,3\n161#1:400,2\n161#1:405\n161#1:382,9\n161#1:402,3\n161#1:394,6\n*E\n"})
    static final class e implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f26569a;

        /* JADX WARN: Multi-variable type inference failed */
        e(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f26569a = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(338600263, i10, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous> (Scaffold.kt:160)");
            }
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f26569a;
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar);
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

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Scaffold.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$snackbarContent$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,364:1\n70#2:365\n66#2,10:366\n77#2:406\n79#3,6:376\n86#3,3:391\n89#3,2:400\n93#3:405\n347#4,9:382\n356#4,3:402\n4206#5,6:394\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$snackbarContent$1$1\n*L\n160#1:365\n160#1:366,10\n160#1:406\n160#1:376,6\n160#1:391,3\n160#1:400,2\n160#1:405\n160#1:382,9\n160#1:402,3\n160#1:394,6\n*E\n"})
    static final class f implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f26570a;

        /* JADX WARN: Multi-variable type inference failed */
        f(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f26570a = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(418899191, i10, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous> (Scaffold.kt:159)");
            }
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f26570a;
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar);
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

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Scaffold.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$topBarContent$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,364:1\n70#2:365\n66#2,10:366\n77#2:406\n79#3,6:376\n86#3,3:391\n89#3,2:400\n93#3:405\n347#4,9:382\n356#4,3:402\n4206#5,6:394\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$topBarContent$1$1\n*L\n159#1:365\n159#1:366,10\n159#1:406\n159#1:376,6\n159#1:391,3\n159#1:400,2\n159#1:405\n159#1:382,9\n159#1:402,3\n159#1:394,6\n*E\n"})
    static final class g implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f26571a;

        /* JADX WARN: Multi-variable type inference failed */
        g(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f26571a = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(605195056, i10, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous> (Scaffold.kt:158)");
            }
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f26571a;
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar);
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

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010e  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(@qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, int i10, long j10, long j11, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.l final Function3<? super androidx.compose.foundation.layout.g8, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        int i14;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        int i15;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        int i16;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        int i17;
        int i18;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final androidx.compose.foundation.layout.qa qaVarA;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212;
        final int i19;
        final long j12;
        final long j13;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2B;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2C;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2D;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2A;
        int iB;
        int i20;
        int i21;
        long jG;
        long jG2;
        int i22;
        long j14;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1211482744);
        int i23 = i12 & 1;
        if (i23 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (h0VarA0.M(g0Var) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i24 = i12 & 2;
        if (i24 != 0) {
            i13 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                function25 = function2;
                i13 |= h0VarA0.t0(function25) ? 32 : 16;
            }
            i14 = i12 & 4;
            if (i14 == 0) {
                i13 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                    function26 = function22;
                    i13 |= h0VarA0.t0(function26) ? 256 : 128;
                }
                i15 = i12 & 8;
                if (i15 != 0) {
                    i13 |= 3072;
                } else {
                    if ((i11 & 3072) == 0) {
                        function27 = function23;
                        i13 |= h0VarA0.t0(function27) ? 2048 : 1024;
                    }
                    i16 = i12 & 16;
                    if (i16 == 0) {
                        i13 |= 24576;
                    } else {
                        if ((i11 & 24576) == 0) {
                            function28 = function24;
                            i13 |= h0VarA0.t0(function28) ? 16384 : 8192;
                        }
                        i17 = i12 & 32;
                        if (i17 != 0) {
                            i13 |= n.c.f61245m;
                        } else if ((i11 & n.c.f61245m) == 0) {
                            i13 |= h0VarA0.T(i10) ? 131072 : 65536;
                        }
                        if ((i11 & 1572864) == 0) {
                            i18 = i23;
                            i13 |= ((i12 & 64) == 0 && h0VarA0.U(j10)) ? 1048576 : 524288;
                        } else {
                            i18 = i23;
                        }
                        if ((i11 & 12582912) == 0) {
                            i13 |= ((i12 & 128) == 0 && h0VarA0.U(j11)) ? 8388608 : 4194304;
                        }
                        if ((i11 & 100663296) == 0) {
                            i13 |= ((i12 & 256) == 0 && h0VarA0.M(qaVar)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if ((i12 & 512) == 0) {
                            if ((i11 & 805306368) == 0) {
                                i13 |= h0VarA0.t0(function3) ? 536870912 : 268435456;
                            }
                            if (h0VarA0.r((i13 & 306783379) == 306783378, i13 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                g0Var2 = g0Var;
                                qaVarA = qaVar;
                                function29 = function25;
                                function210 = function26;
                                function211 = function27;
                                function212 = function28;
                                i19 = i10;
                                j12 = j10;
                                j13 = j11;
                            } else {
                                h0VarA0.u0();
                                if ((i11 & 1) == 0 || h0VarA0.H()) {
                                    g0Var3 = i18 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                    function2B = i24 != 0 ? x6.f28808a.b() : function25;
                                    function2C = i14 != 0 ? x6.f28808a.c() : function26;
                                    function2D = i15 != 0 ? x6.f28808a.d() : function27;
                                    function2A = i16 != 0 ? x6.f28808a.a() : function28;
                                    if (i17 != 0) {
                                        ig.f22928b.getClass();
                                        iB = ig.b();
                                    } else {
                                        iB = i10;
                                    }
                                    if ((i12 & 64) != 0) {
                                        i20 = -234881025;
                                        i21 = i13 & (-3670017);
                                        jG = qj.f26453a.a(h0VarA0, 6).g();
                                    } else {
                                        i20 = -234881025;
                                        i21 = i13;
                                        jG = j10;
                                    }
                                    if ((i12 & 128) != 0) {
                                        jG2 = r6.g(jG, h0VarA0, (i21 >> 18) & 14);
                                        i21 &= -29360129;
                                    } else {
                                        jG2 = j11;
                                    }
                                    if ((i12 & 256) != 0) {
                                        qaVarA = kt.f24418a.a(h0VarA0, 6);
                                        i21 &= i20;
                                    } else {
                                        qaVarA = qaVar;
                                    }
                                    i22 = 100663296;
                                    j14 = jG2;
                                } else {
                                    h0VarA0.E();
                                    if ((i12 & 64) != 0) {
                                        i13 &= -3670017;
                                    }
                                    if ((i12 & 128) != 0) {
                                        i13 &= -29360129;
                                    }
                                    if ((i12 & 256) != 0) {
                                        i13 &= -234881025;
                                    }
                                    g0Var3 = g0Var;
                                    iB = i10;
                                    qaVarA = qaVar;
                                    function2B = function25;
                                    function2C = function26;
                                    function2D = function27;
                                    function2A = function28;
                                    i22 = 100663296;
                                    j14 = j11;
                                    i21 = i13;
                                    jG = j10;
                                }
                                h0VarA0.i0();
                                int i25 = i22;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-1211482744, i21, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                                }
                                int i26 = (234881024 & i21) ^ i25;
                                boolean z10 = (i26 > 67108864 && h0VarA0.M(qaVarA)) || (i21 & i25) == 67108864;
                                Object objR0 = h0VarA0.r0();
                                if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = new androidx.compose.material3.internal.b3(qaVarA);
                                    h0VarA0.h0(objR0);
                                }
                                final androidx.compose.material3.internal.b3 b3Var = (androidx.compose.material3.internal.b3) objR0;
                                long j15 = jG;
                                boolean zM = ((i26 > 67108864 && h0VarA0.M(qaVarA)) || (i21 & i25) == 67108864) | h0VarA0.M(b3Var);
                                Object objR02 = h0VarA0.r0();
                                if (zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR02 = new Function1() { // from class: androidx.compose.material3.lt
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return qt.k(b3Var, qaVarA, (androidx.compose.foundation.layout.qa) obj);
                                        }
                                    };
                                    h0VarA0.h0(objR02);
                                }
                                int i27 = i21 >> 12;
                                h0Var2 = h0VarA0;
                                t10.c(androidx.compose.foundation.layout.nb.c(g0Var3, (Function1) objR02), null, j15, j14, 0.0f, 0.0f, null, androidx.compose.runtime.internal.a0.e(848889571, true, new a(iB, function2B, function3, function2D, function2A, b3Var, function2C), h0VarA0, 54), h0Var2, (i27 & 896) | 12582912 | (i27 & 7168), org.objectweb.asm.w.f117640a2);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var2 = g0Var3;
                                function29 = function2B;
                                function210 = function2C;
                                function211 = function2D;
                                function212 = function2A;
                                i19 = iB;
                                j12 = j15;
                                j13 = j14;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.mt
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return qt.l(g0Var2, function29, function210, function211, function212, i19, j12, j13, qaVarA, function3, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i13 |= 805306368;
                        if (h0VarA0.r((i13 & 306783379) == 306783378, i13 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    function28 = function24;
                    i17 = i12 & 32;
                    if (i17 != 0) {
                    }
                    if ((i11 & 1572864) == 0) {
                    }
                    if ((i11 & 12582912) == 0) {
                    }
                    if ((i11 & 100663296) == 0) {
                    }
                    if ((i12 & 512) == 0) {
                    }
                    if (h0VarA0.r((i13 & 306783379) == 306783378, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                function27 = function23;
                i16 = i12 & 16;
                if (i16 == 0) {
                }
                function28 = function24;
                i17 = i12 & 32;
                if (i17 != 0) {
                }
                if ((i11 & 1572864) == 0) {
                }
                if ((i11 & 12582912) == 0) {
                }
                if ((i11 & 100663296) == 0) {
                }
                if ((i12 & 512) == 0) {
                }
                if (h0VarA0.r((i13 & 306783379) == 306783378, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            function26 = function22;
            i15 = i12 & 8;
            if (i15 != 0) {
            }
            function27 = function23;
            i16 = i12 & 16;
            if (i16 == 0) {
            }
            function28 = function24;
            i17 = i12 & 32;
            if (i17 != 0) {
            }
            if ((i11 & 1572864) == 0) {
            }
            if ((i11 & 12582912) == 0) {
            }
            if ((i11 & 100663296) == 0) {
            }
            if ((i12 & 512) == 0) {
            }
            if (h0VarA0.r((i13 & 306783379) == 306783378, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        function25 = function2;
        i14 = i12 & 4;
        if (i14 == 0) {
        }
        function26 = function22;
        i15 = i12 & 8;
        if (i15 != 0) {
        }
        function27 = function23;
        i16 = i12 & 16;
        if (i16 == 0) {
        }
        function28 = function24;
        i17 = i12 & 32;
        if (i17 != 0) {
        }
        if ((i11 & 1572864) == 0) {
        }
        if ((i11 & 12582912) == 0) {
        }
        if ((i11 & 100663296) == 0) {
        }
        if ((i12 & 512) == 0) {
        }
        if (h0VarA0.r((i13 & 306783379) == 306783378, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void g(final int i10, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function3<? super androidx.compose.foundation.layout.g8, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, final androidx.compose.foundation.layout.qa qaVar, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, androidx.compose.runtime.h0 h0Var, final int i11) {
        int i12;
        d dVar;
        int i13;
        int i14;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-280287501);
        if ((i11 & 6) == 0) {
            i12 = (h0VarA0.T(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.t0(function3) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= h0VarA0.t0(function22) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= h0VarA0.t0(function23) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= h0VarA0.M(qaVar) ? 131072 : 65536;
        }
        if ((i11 & 1572864) == 0) {
            i12 |= h0VarA0.t0(function24) ? 1048576 : 524288;
        }
        if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-280287501, i12, -1, "androidx.compose.material3.ScaffoldLayout (Scaffold.kt:137)");
            }
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = new d();
                h0VarA0.h0(objR0);
            }
            d dVar2 = (d) objR0;
            boolean z10 = (i12 & org.objectweb.asm.w.Y1) == 32;
            Object objR02 = h0VarA0.r0();
            if (z10 || objR02 == aVar.a()) {
                objR02 = new androidx.compose.runtime.internal.z(605195056, true, new g(function2));
                h0VarA0.h0(objR02);
            }
            final Function2 function25 = (Function2) objR02;
            boolean z11 = (i12 & 7168) == 2048;
            Object objR03 = h0VarA0.r0();
            if (z11 || objR03 == aVar.a()) {
                objR03 = new androidx.compose.runtime.internal.z(418899191, true, new f(function22));
                h0VarA0.h0(objR03);
            }
            final Function2 function26 = (Function2) objR03;
            boolean z12 = (57344 & i12) == 16384;
            Object objR04 = h0VarA0.r0();
            if (z12 || objR04 == aVar.a()) {
                objR04 = new androidx.compose.runtime.internal.z(338600263, true, new e(function23));
                h0VarA0.h0(objR04);
            }
            final Function2 function27 = (Function2) objR04;
            boolean z13 = (i12 & 896) == 256;
            Object objR05 = h0VarA0.r0();
            if (z13 || objR05 == aVar.a()) {
                dVar = dVar2;
                objR05 = new androidx.compose.runtime.internal.z(-1776388365, true, new b(function3, dVar2));
                h0VarA0.h0(objR05);
            } else {
                dVar = dVar2;
            }
            final Function2 function28 = (Function2) objR05;
            boolean z14 = (3670016 & i12) == 1048576;
            Object objR06 = h0VarA0.r0();
            if (z14 || objR06 == aVar.a()) {
                objR06 = new androidx.compose.runtime.internal.z(-1731662488, true, new c(function24));
                h0VarA0.h0(objR06);
            }
            final Function2 function29 = (Function2) objR06;
            boolean zM = ((458752 & i12) == 131072) | h0VarA0.M(function25) | h0VarA0.M(function26) | h0VarA0.M(function27) | ((i12 & 14) == 4) | h0VarA0.M(function29) | h0VarA0.M(function28);
            Object objR07 = h0VarA0.r0();
            if (zM || objR07 == aVar.a()) {
                i13 = 1;
                final d dVar3 = dVar;
                i14 = 0;
                Function2 function210 = new Function2() { // from class: androidx.compose.material3.nt
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return qt.h(qaVar, function25, function26, function27, i10, function29, dVar3, function28, (androidx.compose.ui.layout.n3) obj, (androidx.compose.ui.unit.c) obj2);
                    }
                };
                h0VarA0.h0(function210);
                objR07 = function210;
            } else {
                i13 = 1;
                i14 = 0;
            }
            androidx.compose.ui.layout.k3.a(null, (Function2) objR07, h0VarA0, i14, i13);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ot
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return qt.j(i10, function2, function3, function22, function23, qaVar, function24, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final androidx.compose.ui.layout.g1 h(final androidx.compose.foundation.layout.qa qaVar, Function2 function2, Function2 function22, Function2 function23, int i10, Function2 function24, d dVar, Function2 function25, final androidx.compose.ui.layout.n3 n3Var, androidx.compose.ui.unit.c cVar) {
        int iF8;
        int iF82;
        int i11;
        hg hgVar;
        Integer numValueOf;
        int iIntValue;
        int iF83;
        int iC;
        final int iP = androidx.compose.ui.unit.c.p(cVar.x());
        final int iO = androidx.compose.ui.unit.c.o(cVar.x());
        long jD = androidx.compose.ui.unit.c.d(cVar.x(), 0, 0, 0, 0, 10, null);
        int iD = qaVar.d(n3Var, n3Var.getLayoutDirection());
        int iB = qaVar.b(n3Var, n3Var.getLayoutDirection());
        int iC2 = qaVar.c(n3Var);
        final androidx.compose.ui.layout.t2 t2VarZ0 = ((androidx.compose.ui.layout.e1) CollectionsKt.G2(n3Var.w6(rt.TopBar, function2))).Z0(jD);
        int i12 = (-iD) - iB;
        int i13 = -iC2;
        final androidx.compose.ui.layout.t2 t2VarZ02 = ((androidx.compose.ui.layout.e1) CollectionsKt.G2(n3Var.w6(rt.Snackbar, function22))).Z0(androidx.compose.ui.unit.d.q(jD, i12, i13));
        final androidx.compose.ui.layout.t2 t2VarZ03 = ((androidx.compose.ui.layout.e1) CollectionsKt.G2(n3Var.w6(rt.Fab, function23))).Z0(androidx.compose.ui.unit.d.q(jD, i12, i13));
        if (t2VarZ03.w1() == 0 && t2VarZ03.t1() == 0) {
            hgVar = null;
        } else {
            int iW1 = t2VarZ03.w1();
            int iT1 = t2VarZ03.t1();
            ig.f22928b.getClass();
            if (i10 == ig.d()) {
                if (n3Var.getLayoutDirection() == androidx.compose.ui.unit.x.Ltr) {
                    iF8 = n3Var.f8(f26557a);
                    i11 = iF8 + iD;
                } else {
                    iF82 = n3Var.f8(f26557a);
                    i11 = ((iP - iF82) - iW1) - iB;
                }
            } else if (i10 != ig.b() && i10 != ig.c()) {
                i11 = (((iP - iW1) + iD) - iB) / 2;
            } else if (n3Var.getLayoutDirection() == androidx.compose.ui.unit.x.Ltr) {
                iF82 = n3Var.f8(f26557a);
                i11 = ((iP - iF82) - iW1) - iB;
            } else {
                iF8 = n3Var.f8(f26557a);
                i11 = iF8 + iD;
            }
            hgVar = new hg(i11, iW1, iT1);
        }
        final androidx.compose.ui.layout.t2 t2VarZ04 = ((androidx.compose.ui.layout.e1) CollectionsKt.G2(n3Var.w6(rt.BottomBar, function24))).Z0(jD);
        int i14 = 0;
        boolean z10 = t2VarZ04.w1() == 0 && t2VarZ04.t1() == 0;
        if (hgVar == null) {
            numValueOf = null;
        } else if (!z10) {
            ig.f22928b.getClass();
            if (i10 == ig.c()) {
                iF83 = n3Var.f8(f26557a) + hgVar.a();
                iC = qaVar.c(n3Var);
            } else {
                iF83 = hgVar.a() + t2VarZ04.t1();
                iC = n3Var.f8(f26557a);
            }
            numValueOf = Integer.valueOf(iC + iF83);
        }
        int iT12 = t2VarZ02.t1();
        if (iT12 != 0) {
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                Integer numValueOf2 = Integer.valueOf(t2VarZ04.t1());
                if (z10) {
                    numValueOf2 = null;
                }
                iIntValue = numValueOf2 != null ? numValueOf2.intValue() : qaVar.c(n3Var);
            }
            i14 = iIntValue + iT12;
        }
        androidx.compose.foundation.layout.g8 g8VarI = androidx.compose.foundation.layout.ya.i(qaVar, n3Var);
        final Integer num = numValueOf;
        final hg hgVar2 = hgVar;
        dVar.f(androidx.compose.foundation.layout.d8.i(androidx.compose.foundation.layout.d8.o(g8VarI, n3Var.getLayoutDirection()), (t2VarZ0.w1() == 0 && t2VarZ0.t1() == 0) ? g8VarI.d() : n3Var.I4(t2VarZ0.t1()), androidx.compose.foundation.layout.d8.n(g8VarI, n3Var.getLayoutDirection()), z10 ? g8VarI.a() : n3Var.I4(t2VarZ04.t1())));
        final androidx.compose.ui.layout.t2 t2VarZ05 = ((androidx.compose.ui.layout.e1) CollectionsKt.G2(n3Var.w6(rt.MainContent, function25))).Z0(jD);
        final int i15 = i14;
        return androidx.compose.ui.layout.h1.h8(n3Var, iP, iO, null, new Function1() { // from class: androidx.compose.material3.pt
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qt.i(t2VarZ05, t2VarZ0, t2VarZ02, iP, qaVar, n3Var, iO, i15, t2VarZ04, hgVar2, t2VarZ03, num, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.t2 t2Var2, androidx.compose.ui.layout.t2 t2Var3, int i10, androidx.compose.foundation.layout.qa qaVar, androidx.compose.ui.layout.n3 n3Var, int i11, int i12, androidx.compose.ui.layout.t2 t2Var4, hg hgVar, androidx.compose.ui.layout.t2 t2Var5, Integer num, t2.a aVar) {
        t2.a.P(aVar, t2Var, 0, 0, 0.0f, 4, null);
        t2.a.P(aVar, t2Var2, 0, 0, 0.0f, 4, null);
        t2.a.P(aVar, t2Var3, ((qaVar.d(n3Var, n3Var.getLayoutDirection()) + (i10 - t2Var3.w1())) - qaVar.b(n3Var, n3Var.getLayoutDirection())) / 2, i11 - i12, 0.0f, 4, null);
        t2.a.P(aVar, t2Var4, 0, i11 - t2Var4.t1(), 0.0f, 4, null);
        if (hgVar != null) {
            int iB = hgVar.b();
            Intrinsics.m(num);
            t2.a.P(aVar, t2Var5, iB, i11 - num.intValue(), 0.0f, 4, null);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(int i10, Function2 function2, Function3 function3, Function2 function22, Function2 function23, androidx.compose.foundation.layout.qa qaVar, Function2 function24, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        g(i10, function2, function3, function22, function23, qaVar, function24, h0Var, androidx.compose.runtime.n6.a(i11 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(androidx.compose.material3.internal.b3 b3Var, androidx.compose.foundation.layout.qa qaVar, androidx.compose.foundation.layout.qa qaVar2) {
        b3Var.f(androidx.compose.foundation.layout.ya.j(qaVar, qaVar2));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(androidx.compose.ui.g0 g0Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, int i10, long j10, long j11, androidx.compose.foundation.layout.qa qaVar, Function3 function3, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        f(g0Var, function2, function22, function23, function24, i10, j10, j11, qaVar, function3, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }
}