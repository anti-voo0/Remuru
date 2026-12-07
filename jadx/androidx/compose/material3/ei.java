package androidx.compose.material3;

import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IconButton.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\u001aZ\u0010\r\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001ad\u0010\u0011\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aZ\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000bH\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001ah\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00162\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00182\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001ar\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00162\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00182\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001ar\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00162\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00182\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000bH\u0003¢\u0006\u0004\b\u001d\u0010\u001c\u001ad\u0010\u001e\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001ar\u0010 \u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00162\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\b\u001a\u00020\u00182\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b \u0010!\u001ad\u0010\"\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\"\u0010\u001f\u001ar\u0010#\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00162\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\b\u001a\u00020\u00182\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b#\u0010!\u001ap\u0010&\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b&\u0010'\u001a~\u0010(\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00162\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\b\u001a\u00020\u00182\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b(\u0010)\u001ad\u0010*\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000bH\u0003¢\u0006\u0004\b*\u0010+\u001ar\u0010,\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00162\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00182\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000bH\u0003¢\u0006\u0004\b,\u0010-¨\u0006."}, d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/g0;", "modifier", "", "enabled", "Landroidx/compose/material3/jh;", "colors", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/runtime/q;", "content", "E", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/graphics/j5;", "shape", "D", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "H", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "checked", "Lkotlin/Function1;", "onCheckedChange", "Landroidx/compose/material3/oi;", "K", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "J", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "N", "t", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "v", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "y", "A", "Landroidx/compose/foundation/l1;", "border", "P", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "R", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "U", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "X", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIconButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IconButton.kt\nandroidx/compose/material3/IconButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,935:1\n1282#2,6:936\n1282#2,6:982\n1282#2,6:1028\n1282#2,6:1034\n1282#2,6:1040\n1282#2,6:1046\n1282#2,6:1052\n70#3:942\n68#3,8:943\n77#3:981\n70#3:988\n68#3,8:989\n77#3:1027\n79#4,6:951\n86#4,3:966\n89#4,2:975\n93#4:980\n79#4,6:997\n86#4,3:1012\n89#4,2:1021\n93#4:1026\n347#5,9:957\n356#5,3:977\n347#5,9:1003\n356#5,3:1023\n4206#6,6:969\n4206#6,6:1015\n*S KotlinDebug\n*F\n+ 1 IconButton.kt\nandroidx/compose/material3/IconButtonKt\n*L\n174#1:936,6\n323#1:982,6\n442#1:1028,6\n558#1:1034,6\n678#1:1040,6\n701#1:1046,6\n733#1:1052,6\n175#1:942\n175#1:943,8\n175#1:981\n324#1:988\n324#1:989,8\n324#1:1027\n175#1:951,6\n175#1:966,3\n175#1:975,2\n175#1:980\n324#1:997,6\n324#1:1012,3\n324#1:1021,2\n324#1:1026\n175#1:957,9\n175#1:977,3\n324#1:1003,9\n324#1:1023,3\n175#1:969,6\n324#1:1015,6\n*E\n"})
public final class ei {

    /* JADX INFO: compiled from: IconButton.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nIconButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IconButton.kt\nandroidx/compose/material3/IconButtonKt$SurfaceIconButton$2\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,935:1\n70#2:936\n68#2,8:937\n77#2:975\n79#3,6:945\n86#3,3:960\n89#3,2:969\n93#3:974\n347#4,9:951\n356#4,3:971\n4206#5,6:963\n*S KotlinDebug\n*F\n+ 1 IconButton.kt\nandroidx/compose/material3/IconButtonKt$SurfaceIconButton$2\n*L\n709#1:936\n709#1:937,8\n709#1:975\n709#1:945,6\n709#1:960,3\n709#1:969,2\n709#1:974\n709#1:951,9\n709#1:971,3\n709#1:963,6\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21704a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f21704a = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(669231714, i10, -1, "androidx.compose.material3.SurfaceIconButton.<anonymous> (IconButton.kt:708)");
            }
            androidx.compose.ui.g0 g0VarX = androidx.compose.foundation.layout.u9.x(androidx.compose.ui.g0.O, kh.S(kh.f24333a, 0, 1, null));
            androidx.compose.ui.e eVarI = androidx.compose.ui.e.f31990a.i();
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f21704a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(eVarI, false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarX);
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
            if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar, h0Var, g0VarN, 0))) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: IconButton.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nIconButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IconButton.kt\nandroidx/compose/material3/IconButtonKt$SurfaceIconToggleButton$2\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,935:1\n70#2:936\n68#2,8:937\n77#2:975\n79#3,6:945\n86#3,3:960\n89#3,2:969\n93#3:974\n347#4,9:951\n356#4,3:971\n4206#5,6:963\n*S KotlinDebug\n*F\n+ 1 IconButton.kt\nandroidx/compose/material3/IconButtonKt$SurfaceIconToggleButton$2\n*L\n741#1:936\n741#1:937,8\n741#1:975\n741#1:945,6\n741#1:960,3\n741#1:969,2\n741#1:974\n741#1:951,9\n741#1:971,3\n741#1:963,6\n*E\n"})
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21705a;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f21705a = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1492028158, i10, -1, "androidx.compose.material3.SurfaceIconToggleButton.<anonymous> (IconButton.kt:740)");
            }
            androidx.compose.ui.g0 g0VarX = androidx.compose.foundation.layout.u9.x(androidx.compose.ui.g0.O, kh.S(kh.f24333a, 0, 1, null));
            androidx.compose.ui.e eVarI = androidx.compose.ui.e.f31990a.i();
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f21705a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(eVarI, false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarX);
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
            if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar, h0Var, g0VarN, 0))) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0107  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A(final boolean z10, @qd.l final Function1<? super Boolean, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m oi oiVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        boolean z12;
        int i12;
        Function1<? super Boolean, Unit> function12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z13;
        androidx.compose.ui.graphics.j5 j5VarU;
        oi oiVarO;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        int i15;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z14;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final oi oiVar2;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        int i16;
        androidx.compose.foundation.interaction.j jVar4;
        boolean z15;
        androidx.compose.ui.graphics.j5 j5Var3;
        oi oiVar3;
        int i17;
        Object objR0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-436409269);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            z12 = z10;
        } else {
            z12 = z10;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.P(z12) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            function12 = function1;
        } else {
            function12 = function1;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function12) ? 32 : 16;
            }
        }
        int i18 = i11 & 4;
        if (i18 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z13 = z11;
                    i12 |= h0VarA0.P(z13) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        j5VarU = j5Var;
                        int i19 = h0VarA0.M(j5VarU) ? 16384 : 8192;
                        i12 |= i19;
                    } else {
                        j5VarU = j5Var;
                    }
                    i12 |= i19;
                } else {
                    j5VarU = j5Var;
                }
                if ((196608 & i10) == 0) {
                    if ((i11 & 32) == 0) {
                        oiVarO = oiVar;
                        int i20 = h0VarA0.M(oiVarO) ? 131072 : 65536;
                        i12 |= i20;
                    } else {
                        oiVarO = oiVar;
                    }
                    i12 |= i20;
                } else {
                    oiVarO = oiVar;
                }
                i14 = i11 & 64;
                if (i14 != 0) {
                    i12 |= 1572864;
                } else {
                    if ((i10 & 1572864) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 1048576 : 524288;
                    }
                    if ((i11 & 128) != 0) {
                        if ((i10 & 12582912) == 0) {
                            i12 |= h0VarA0.t0(function2) ? 8388608 : 4194304;
                        }
                        i15 = i12;
                        if (h0VarA0.r((i12 & 4793491) != 4793490, i15 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                g0Var4 = i18 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i13 != 0) {
                                    z13 = true;
                                }
                                if ((i11 & 16) != 0) {
                                    i15 &= -57345;
                                    j5VarU = kh.f24333a.u(h0VarA0, 6);
                                }
                                if ((i11 & 32) != 0) {
                                    i16 = i15 & (-458753);
                                    oiVarO = kh.f24333a.o(h0VarA0, 6);
                                } else {
                                    i16 = i15;
                                }
                                if (i14 != 0) {
                                    jVar4 = null;
                                    z15 = z13;
                                    j5Var3 = j5VarU;
                                    oiVar3 = oiVarO;
                                    i17 = 1;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-436409269, i16, -1, "androidx.compose.material3.FilledTonalIconToggleButton (IconButton.kt:554)");
                                }
                                objR0 = h0VarA0.r0();
                                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = new vh();
                                    h0VarA0.h0(objR0);
                                }
                                int i21 = i16 << 3;
                                h0Var2 = h0VarA0;
                                X(z12, function12, androidx.compose.ui.semantics.y.f(g0Var4, false, (Function1) objR0, i17, null), z15, j5Var3, oiVar3, null, jVar4, function2, h0Var2, (i16 & 14) | 1572864 | (i16 & org.objectweb.asm.w.Y1) | (i16 & 7168) | (57344 & i16) | (458752 & i16) | (29360128 & i21) | (i21 & 234881024));
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var3 = g0Var4;
                                z14 = z15;
                                j5Var2 = j5Var3;
                                oiVar2 = oiVar3;
                                jVar3 = jVar4;
                            } else {
                                h0VarA0.E();
                                int i22 = (i11 & 16) != 0 ? i15 & (-57345) : i15;
                                if ((i11 & 32) != 0) {
                                    i22 &= -458753;
                                }
                                i16 = i22;
                                g0Var4 = g0Var2;
                            }
                            z15 = z13;
                            oiVar3 = oiVarO;
                            jVar4 = jVar2;
                            i17 = 1;
                            j5Var3 = j5VarU;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            objR0 = h0VarA0.r0();
                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                            }
                            int i212 = i16 << 3;
                            h0Var2 = h0VarA0;
                            X(z12, function12, androidx.compose.ui.semantics.y.f(g0Var4, false, (Function1) objR0, i17, null), z15, j5Var3, oiVar3, null, jVar4, function2, h0Var2, (i16 & 14) | 1572864 | (i16 & org.objectweb.asm.w.Y1) | (i16 & 7168) | (57344 & i16) | (458752 & i16) | (29360128 & i212) | (i212 & 234881024));
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            g0Var3 = g0Var4;
                            z14 = z15;
                            j5Var2 = j5Var3;
                            oiVar2 = oiVar3;
                            jVar3 = jVar4;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var3 = g0Var2;
                            z14 = z13;
                            j5Var2 = j5VarU;
                            oiVar2 = oiVarO;
                            jVar3 = jVar2;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.wh
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ei.C(z10, function1, g0Var3, z14, j5Var2, oiVar2, jVar3, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 12582912;
                    i15 = i12;
                    if (h0VarA0.r((i12 & 4793491) != 4793490, i15 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                jVar2 = jVar;
                if ((i11 & 128) != 0) {
                }
                i15 = i12;
                if (h0VarA0.r((i12 & 4793491) != 4793490, i15 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z13 = z11;
            if ((i10 & 24576) == 0) {
            }
            if ((196608 & i10) == 0) {
            }
            i14 = i11 & 64;
            if (i14 != 0) {
            }
            jVar2 = jVar;
            if ((i11 & 128) != 0) {
            }
            i15 = i12;
            if (h0VarA0.r((i12 & 4793491) != 4793490, i15 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z13 = z11;
        if ((i10 & 24576) == 0) {
        }
        if ((196608 & i10) == 0) {
        }
        i14 = i11 & 64;
        if (i14 != 0) {
        }
        jVar2 = jVar;
        if ((i11 & 128) != 0) {
        }
        i15 = i12;
        if (h0VarA0.r((i12 & 4793491) != 4793490, i15 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.n.f35988b.getClass();
        androidx.compose.ui.semantics.h0.U1(k0Var, androidx.compose.ui.semantics.n.f35990d);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(boolean z10, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z11, androidx.compose.ui.graphics.j5 j5Var, oi oiVar, androidx.compose.foundation.interaction.j jVar, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        A(z10, function1, g0Var, z11, j5Var, oiVar, jVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e1  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void D(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m jh jhVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0<Unit> function02;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        jh jhVarX;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.ui.graphics.j5 j5VarW;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final jh jhVar2;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1413012038);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function02) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i15 = i11 & 2;
        if (i15 != 0) {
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
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        jhVarX = jhVar;
                        int i16 = h0VarA0.M(jhVarX) ? 2048 : 1024;
                        i12 |= i16;
                    } else {
                        jhVarX = jhVar;
                    }
                    i12 |= i16;
                } else {
                    jhVarX = jhVar;
                }
                i14 = i11 & 16;
                if (i14 == 0) {
                    if ((i10 & 24576) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 16384 : 8192;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            j5VarW = j5Var;
                            int i17 = h0VarA0.M(j5VarW) ? 131072 : 65536;
                            i12 |= i17;
                        } else {
                            j5VarW = j5Var;
                        }
                        i12 |= i17;
                    } else {
                        j5VarW = j5Var;
                    }
                    if ((i11 & 64) == 0) {
                        i12 |= 1572864;
                        function22 = function2;
                    } else {
                        function22 = function2;
                        if ((i10 & 1572864) == 0) {
                            i12 |= h0VarA0.t0(function22) ? 1048576 : 524288;
                        }
                    }
                    if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        g0Var3 = g0Var2;
                        z12 = z11;
                        jhVar2 = jhVarX;
                        jVar3 = jVar2;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var5 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                                jhVarX = kh.f24333a.x(h0VarA0, 6);
                            }
                            if (i14 != 0) {
                                jVar2 = null;
                            }
                            if ((i11 & 32) != 0) {
                                i12 &= -458753;
                                g0Var4 = g0Var5;
                                j5VarW = kh.f24333a.w(h0VarA0, 6);
                            } else {
                                g0Var4 = g0Var5;
                            }
                        } else {
                            h0VarA0.E();
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                            }
                            if ((i11 & 32) != 0) {
                                i12 &= -458753;
                            }
                            g0Var4 = g0Var2;
                        }
                        jh jhVar3 = jhVarX;
                        androidx.compose.foundation.interaction.j jVar4 = jVar2;
                        boolean z13 = z11;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(1413012038, i12, -1, "androidx.compose.material3.IconButton (IconButton.kt:151)");
                        }
                        int i18 = i12 << 3;
                        h0Var2 = h0VarA0;
                        H(g0Var4, function02, z13, j5VarW, jhVar3, jVar4, function22, h0Var2, ((i12 >> 3) & 14) | (i18 & org.objectweb.asm.w.Y1) | (i12 & 896) | ((i12 >> 6) & 7168) | (57344 & i18) | (i18 & org.objectweb.asm.w.f117652d) | (i12 & 3670016));
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var4;
                        z12 = z13;
                        jhVar2 = jhVar3;
                        jVar3 = jVar4;
                    }
                    final androidx.compose.ui.graphics.j5 j5Var2 = j5VarW;
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.zh
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ei.G(function0, g0Var3, z12, jhVar2, jVar3, j5Var2, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 24576;
                jVar2 = jVar;
                if ((196608 & i10) != 0) {
                }
                if ((i11 & 64) == 0) {
                }
                if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
                }
                final androidx.compose.ui.graphics.j5 j5Var22 = j5VarW;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            if ((i10 & 3072) == 0) {
            }
            i14 = i11 & 16;
            if (i14 == 0) {
            }
            jVar2 = jVar;
            if ((196608 & i10) != 0) {
            }
            if ((i11 & 64) == 0) {
            }
            if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
            }
            final androidx.compose.ui.graphics.j5 j5Var222 = j5VarW;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        z11 = z10;
        if ((i10 & 3072) == 0) {
        }
        i14 = i11 & 16;
        if (i14 == 0) {
        }
        jVar2 = jVar;
        if ((196608 & i10) != 0) {
        }
        if ((i11 & 64) == 0) {
        }
        if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
        }
        final androidx.compose.ui.graphics.j5 j5Var2222 = j5VarW;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c3  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use overload with `shape`", replaceWith = @ReplaceWith(expression = "IconButton(onClick, modifier, enabled, colors, interactionSource, shape, content)", imports = {}))
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void E(final Function0 function0, androidx.compose.ui.g0 g0Var, boolean z10, jh jhVar, androidx.compose.foundation.interaction.j jVar, final Function2 function2, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0 function02;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        jh jhVar2;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        Function2 function22;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final jh jhVar3;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        jh jhVarX;
        androidx.compose.ui.g0 g0Var4;
        jh jhVar4;
        androidx.compose.foundation.interaction.j jVar4;
        boolean z13;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2096213317);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function02) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i15 = i11 & 2;
        if (i15 != 0) {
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
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        jhVar2 = jhVar;
                        int i16 = h0VarA0.M(jhVar2) ? 2048 : 1024;
                        i12 |= i16;
                    } else {
                        jhVar2 = jhVar;
                    }
                    i12 |= i16;
                } else {
                    jhVar2 = jhVar;
                }
                i14 = i11 & 16;
                if (i14 == 0) {
                    if ((i10 & 24576) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 16384 : 8192;
                    }
                    if ((i11 & 32) == 0) {
                        i12 |= n.c.f61245m;
                        function22 = function2;
                    } else {
                        function22 = function2;
                        if ((i10 & n.c.f61245m) == 0) {
                            i12 |= h0VarA0.t0(function22) ? 131072 : 65536;
                        }
                    }
                    if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        z12 = z11;
                        jhVar3 = jhVar2;
                        jVar3 = jVar2;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var5 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            boolean z14 = i13 == 0 ? z11 : true;
                            if ((i11 & 8) != 0) {
                                jhVarX = kh.f24333a.x(h0VarA0, 6);
                                i12 &= -7169;
                            } else {
                                jhVarX = jhVar2;
                            }
                            if (i14 != 0) {
                                jVar4 = null;
                                g0Var4 = g0Var5;
                                jhVar4 = jhVarX;
                            } else {
                                g0Var4 = g0Var5;
                                jhVar4 = jhVarX;
                                jVar4 = jVar2;
                            }
                            z13 = z14;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                            }
                            g0Var4 = g0Var2;
                            jhVar4 = jhVar2;
                            jVar4 = jVar2;
                            z13 = z11;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-2096213317, i12, -1, "androidx.compose.material3.IconButton (IconButton.kt:93)");
                        }
                        androidx.compose.foundation.interaction.j jVar5 = jVar4;
                        D(function02, g0Var4, z13, jhVar4, jVar5, kh.f24333a.w(h0VarA0, 6), function22, h0VarA0, (65534 & i12) | ((i12 << 3) & 3670016), 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var4;
                        z12 = z13;
                        jhVar3 = jhVar4;
                        jVar3 = jVar5;
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.di
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ei.F(function0, g0Var3, z12, jhVar3, jVar3, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 24576;
                jVar2 = jVar;
                if ((i11 & 32) == 0) {
                }
                if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            if ((i10 & 3072) == 0) {
            }
            i14 = i11 & 16;
            if (i14 == 0) {
            }
            jVar2 = jVar;
            if ((i11 & 32) == 0) {
            }
            if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        z11 = z10;
        if ((i10 & 3072) == 0) {
        }
        i14 = i11 & 16;
        if (i14 == 0) {
        }
        jVar2 = jVar;
        if ((i11 & 32) == 0) {
        }
        if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(Function0 function0, androidx.compose.ui.g0 g0Var, boolean z10, jh jhVar, androidx.compose.foundation.interaction.j jVar, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        E(function0, g0Var, z10, jhVar, jVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(Function0 function0, androidx.compose.ui.g0 g0Var, boolean z10, jh jhVar, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        D(function0, g0Var, z10, jhVar, jVar, j5Var, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void H(final androidx.compose.ui.g0 g0Var, final Function0<Unit> function0, final boolean z10, final androidx.compose.ui.graphics.j5 j5Var, final jh jhVar, final androidx.compose.foundation.interaction.j jVar, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1134296466);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function0) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.P(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.M(j5Var) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.M(jhVar) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.M(jVar) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.t0(function2) ? 1048576 : 524288;
        }
        if (h0VarA0.r((599187 & i11) != 599186, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1134296466, i11, -1, "androidx.compose.material3.IconButtonImpl (IconButton.kt:171)");
            }
            if (jVar == null) {
                h0VarA0.N(977045485);
                Object objR0 = h0VarA0.r0();
                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = androidx.compose.foundation.interaction.i.a();
                    h0VarA0.h0(objR0);
                }
                jVar2 = (androidx.compose.foundation.interaction.j) objR0;
                h0VarA0.J();
            } else {
                h0VarA0.N(862800938);
                h0VarA0.J();
                jVar2 = jVar;
            }
            androidx.compose.foundation.interaction.j jVar3 = jVar2;
            int i12 = i11;
            androidx.compose.ui.g0 g0VarC = androidx.compose.foundation.y.c(androidx.compose.ui.draw.l.a(androidx.compose.foundation.layout.u9.x(xi.j(g0Var), kh.S(kh.f24333a, 0, 1, null)), j5Var), jhVar.a(z10), j5Var);
            androidx.compose.ui.semantics.n.f35988b.getClass();
            androidx.compose.ui.g0 g0VarC2 = androidx.compose.material3.internal.n1.c(androidx.compose.foundation.a2.o(g0VarC, jVar3, ht.e(false, 0.0f, 0L, 7, null), z10, null, androidx.compose.ui.semantics.n.j(androidx.compose.ui.semantics.n.f35989c), function0, 8, null), null, 1, null);
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), false);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarC2);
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
            androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(jhVar.b(z10))), function2, h0VarA0, androidx.compose.runtime.h6.f30453i | ((i12 >> 15) & org.objectweb.asm.w.Y1));
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.lh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ei.I(g0Var, function0, z10, j5Var, jhVar, jVar, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(androidx.compose.ui.g0 g0Var, Function0 function0, boolean z10, androidx.compose.ui.graphics.j5 j5Var, jh jhVar, androidx.compose.foundation.interaction.j jVar, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        H(g0Var, function0, z10, j5Var, jhVar, jVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0103  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void J(final boolean z10, @qd.l final Function1<? super Boolean, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m oi oiVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        boolean z12;
        int i12;
        Function1<? super Boolean, Unit> function12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z13;
        oi oiVarB;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.ui.graphics.j5 j5Var2;
        int i15;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z14;
        final oi oiVar2;
        final androidx.compose.foundation.interaction.j jVar3;
        final androidx.compose.ui.graphics.j5 j5Var3;
        androidx.compose.runtime.o7 o7VarC0;
        int i16;
        oi oiVar3;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.ui.graphics.j5 j5VarW;
        int i17;
        androidx.compose.ui.g0 g0Var4;
        int i18;
        boolean z15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1031402037);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            z12 = z10;
        } else {
            z12 = z10;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.P(z12) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            function12 = function1;
        } else {
            function12 = function1;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function12) ? 32 : 16;
            }
        }
        int i19 = i11 & 4;
        if (i19 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z13 = z11;
                    i12 |= h0VarA0.P(z13) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        oiVarB = oiVar;
                        int i20 = h0VarA0.M(oiVarB) ? 16384 : 8192;
                        i12 |= i20;
                    } else {
                        oiVarB = oiVar;
                    }
                    i12 |= i20;
                } else {
                    oiVarB = oiVar;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((196608 & i10) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 131072 : 65536;
                    }
                    if ((1572864 & i10) != 0) {
                        if ((i11 & 64) == 0) {
                            j5Var2 = j5Var;
                            int i21 = h0VarA0.M(j5Var2) ? 1048576 : 524288;
                            i12 |= i21;
                        } else {
                            j5Var2 = j5Var;
                        }
                        i12 |= i21;
                    } else {
                        j5Var2 = j5Var;
                    }
                    if ((i11 & 128) != 0) {
                        if ((i10 & 12582912) == 0) {
                            i12 |= h0VarA0.t0(function2) ? 8388608 : 4194304;
                        }
                        i15 = i12;
                        if (h0VarA0.r((i12 & 4793491) != 4793490, i15 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i19 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i13 != 0) {
                                    z13 = true;
                                }
                                if ((i11 & 16) != 0) {
                                    i16 = i15 & (-57345);
                                    oiVarB = kh.f24333a.B(h0VarA0, 6);
                                } else {
                                    i16 = i15;
                                }
                                if (i14 != 0) {
                                    jVar2 = null;
                                }
                                if ((i11 & 64) != 0) {
                                    j5VarW = kh.f24333a.w(h0VarA0, 6);
                                    z15 = z13;
                                    oiVar3 = oiVarB;
                                    jVar4 = jVar2;
                                    g0Var4 = g0Var5;
                                    i18 = (-3670017) & i16;
                                    i17 = -1031402037;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(i17, i18, -1, "androidx.compose.material3.IconToggleButton (IconButton.kt:299)");
                                    }
                                    h0Var2 = h0VarA0;
                                    N(z12, function12, g0Var4, z15, oiVar3, jVar4, j5VarW, function2, h0Var2, i18 & 33554430, 0);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var3 = g0Var4;
                                    z14 = z15;
                                    oiVar2 = oiVar3;
                                    jVar3 = jVar4;
                                    j5Var3 = j5VarW;
                                } else {
                                    oiVar3 = oiVarB;
                                    jVar4 = jVar2;
                                    j5VarW = j5Var2;
                                    i17 = -1031402037;
                                    g0Var4 = g0Var5;
                                    i18 = i16;
                                }
                            } else {
                                h0VarA0.E();
                                i18 = (i11 & 16) != 0 ? i15 & (-57345) : i15;
                                if ((i11 & 64) != 0) {
                                    i18 &= -3670017;
                                }
                                oiVar3 = oiVarB;
                                jVar4 = jVar2;
                                j5VarW = j5Var2;
                                i17 = -1031402037;
                                g0Var4 = g0Var2;
                            }
                            z15 = z13;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            h0Var2 = h0VarA0;
                            N(z12, function12, g0Var4, z15, oiVar3, jVar4, j5VarW, function2, h0Var2, i18 & 33554430, 0);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            g0Var3 = g0Var4;
                            z14 = z15;
                            oiVar2 = oiVar3;
                            jVar3 = jVar4;
                            j5Var3 = j5VarW;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var3 = g0Var2;
                            z14 = z13;
                            oiVar2 = oiVarB;
                            jVar3 = jVar2;
                            j5Var3 = j5Var2;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.rh
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ei.M(z10, function1, g0Var3, z14, oiVar2, jVar3, j5Var3, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 12582912;
                    i15 = i12;
                    if (h0VarA0.r((i12 & 4793491) != 4793490, i15 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                jVar2 = jVar;
                if ((1572864 & i10) != 0) {
                }
                if ((i11 & 128) != 0) {
                }
                i15 = i12;
                if (h0VarA0.r((i12 & 4793491) != 4793490, i15 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z13 = z11;
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            jVar2 = jVar;
            if ((1572864 & i10) != 0) {
            }
            if ((i11 & 128) != 0) {
            }
            i15 = i12;
            if (h0VarA0.r((i12 & 4793491) != 4793490, i15 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z13 = z11;
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        jVar2 = jVar;
        if ((1572864 & i10) != 0) {
        }
        if ((i11 & 128) != 0) {
        }
        i15 = i12;
        if (h0VarA0.r((i12 & 4793491) != 4793490, i15 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e0  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use overload with `shape`", replaceWith = @ReplaceWith(expression = "IconToggleButton(checked, onCheckedChange, modifier, enabled, colors, interactionSource, shape, content)", imports = {}))
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void K(final boolean z10, final Function1 function1, androidx.compose.ui.g0 g0Var, boolean z11, oi oiVar, androidx.compose.foundation.interaction.j jVar, final Function2 function2, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        boolean z12;
        int i12;
        Function1 function12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z13;
        oi oiVarB;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z14;
        final oi oiVar2;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.foundation.interaction.j jVar4;
        boolean z15;
        oi oiVar3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1307193856);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            z12 = z10;
        } else {
            z12 = z10;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.P(z12) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            function12 = function1;
        } else {
            function12 = function1;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function12) ? 32 : 16;
            }
        }
        int i15 = i11 & 4;
        if (i15 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z13 = z11;
                    i12 |= h0VarA0.P(z13) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        oiVarB = oiVar;
                        int i16 = h0VarA0.M(oiVarB) ? 16384 : 8192;
                        i12 |= i16;
                    } else {
                        oiVarB = oiVar;
                    }
                    i12 |= i16;
                } else {
                    oiVarB = oiVar;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((196608 & i10) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 131072 : 65536;
                    }
                    if ((i11 & 64) != 0) {
                        if ((i10 & 1572864) == 0) {
                            i12 |= h0VarA0.t0(function2) ? 1048576 : 524288;
                        }
                        if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i13 != 0) {
                                    z13 = true;
                                }
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                    oiVarB = kh.f24333a.B(h0VarA0, 6);
                                }
                                if (i14 != 0) {
                                    g0Var4 = g0Var5;
                                    jVar4 = null;
                                    z15 = z13;
                                    oiVar3 = oiVarB;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(-1307193856, i12, -1, "androidx.compose.material3.IconToggleButton (IconButton.kt:243)");
                                    }
                                    h0Var2 = h0VarA0;
                                    J(z12, function12, g0Var4, z15, oiVar3, jVar4, kh.f24333a.w(h0VarA0, 6), function2, h0Var2, (524286 & i12) | ((i12 << 3) & 29360128), 0);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var3 = g0Var4;
                                    z14 = z15;
                                    oiVar2 = oiVar3;
                                    jVar3 = jVar4;
                                } else {
                                    g0Var4 = g0Var5;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                }
                                g0Var4 = g0Var2;
                            }
                            oiVar3 = oiVarB;
                            jVar4 = jVar2;
                            z15 = z13;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            h0Var2 = h0VarA0;
                            J(z12, function12, g0Var4, z15, oiVar3, jVar4, kh.f24333a.w(h0VarA0, 6), function2, h0Var2, (524286 & i12) | ((i12 << 3) & 29360128), 0);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            g0Var3 = g0Var4;
                            z14 = z15;
                            oiVar2 = oiVar3;
                            jVar3 = jVar4;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var3 = g0Var2;
                            z14 = z13;
                            oiVar2 = oiVarB;
                            jVar3 = jVar2;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.sh
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ei.L(z10, function1, g0Var3, z14, oiVar2, jVar3, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 1572864;
                    if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                jVar2 = jVar;
                if ((i11 & 64) != 0) {
                }
                if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z13 = z11;
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            jVar2 = jVar;
            if ((i11 & 64) != 0) {
            }
            if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z13 = z11;
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        jVar2 = jVar;
        if ((i11 & 64) != 0) {
        }
        if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L(boolean z10, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z11, oi oiVar, androidx.compose.foundation.interaction.j jVar, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        K(z10, function1, g0Var, z11, oiVar, jVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(boolean z10, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z11, oi oiVar, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        J(z10, function1, g0Var, z11, oiVar, jVar, j5Var, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fc  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void N(final boolean z10, final Function1<? super Boolean, Unit> function1, androidx.compose.ui.g0 g0Var, boolean z11, oi oiVar, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z12;
        oi oiVarD;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.ui.graphics.j5 j5VarW;
        int i15;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z13;
        androidx.compose.runtime.o7 o7VarC0;
        int i16;
        int i17;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1724745099);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i18 = i11 & 4;
        if (i18 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z12 = z11;
                    i12 |= h0VarA0.P(z12) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        oiVarD = oiVar;
                        int i19 = h0VarA0.M(oiVarD) ? 16384 : 8192;
                        i12 |= i19;
                    } else {
                        oiVarD = oiVar;
                    }
                    i12 |= i19;
                } else {
                    oiVarD = oiVar;
                }
                i14 = i11 & 32;
                if (i14 == 0) {
                    if ((196608 & i10) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 131072 : 65536;
                    }
                    if ((1572864 & i10) != 0) {
                        if ((i11 & 64) == 0) {
                            j5VarW = j5Var;
                            int i20 = h0VarA0.M(j5VarW) ? 1048576 : 524288;
                            i12 |= i20;
                        } else {
                            j5VarW = j5Var;
                        }
                        i12 |= i20;
                    } else {
                        j5VarW = j5Var;
                    }
                    if ((i11 & 128) == 0) {
                        i12 |= 12582912;
                    } else if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.t0(function2) ? 8388608 : 4194304;
                    }
                    i15 = i12;
                    if (h0VarA0.r((4793491 & i12) == 4793490, i15 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        z13 = z12;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var5 = i18 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if (i13 != 0) {
                                z12 = true;
                            }
                            if ((i11 & 16) != 0) {
                                i16 = i15 & (-57345);
                                oiVarD = kh.f24333a.D(h0VarA0, 6);
                            } else {
                                i16 = i15;
                            }
                            if (i14 != 0) {
                                jVar2 = null;
                            }
                            if ((i11 & 64) != 0) {
                                j5VarW = kh.f24333a.w(h0VarA0, 6);
                                i17 = i16 & (-3670017);
                            } else {
                                i17 = i16;
                            }
                            z13 = z12;
                            g0Var4 = g0Var5;
                        } else {
                            h0VarA0.E();
                            int i21 = (i11 & 16) != 0 ? i15 & (-57345) : i15;
                            if ((i11 & 64) != 0) {
                                i21 &= -3670017;
                            }
                            boolean z14 = z12;
                            g0Var4 = g0Var2;
                            z13 = z14;
                            i17 = i21;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(1724745099, i17, -1, "androidx.compose.material3.IconToggleButtonImpl (IconButton.kt:320)");
                        }
                        if (jVar2 == null) {
                            h0VarA0.N(1187972528);
                            Object objR0 = h0VarA0.r0();
                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = androidx.compose.foundation.interaction.i.a();
                                h0VarA0.h0(objR0);
                            }
                            jVar3 = (androidx.compose.foundation.interaction.j) objR0;
                            h0VarA0.J();
                        } else {
                            h0VarA0.N(-377320953);
                            h0VarA0.J();
                            jVar3 = jVar2;
                        }
                        androidx.compose.foundation.interaction.j jVar4 = jVar3;
                        androidx.compose.ui.g0 g0VarA = androidx.compose.ui.draw.l.a(androidx.compose.foundation.layout.u9.x(xi.j(g0Var4), kh.S(kh.f24333a, 0, 1, null)), j5VarW);
                        int i22 = ((i17 >> 9) & 14) | ((i17 << 3) & org.objectweb.asm.w.Y1) | ((i17 >> 6) & 896);
                        androidx.compose.ui.g0 g0VarD = androidx.compose.foundation.y.d(g0VarA, oiVarD.a(z13, z10, h0VarA0, i22).getValue().M(), null, 2, null);
                        androidx.compose.ui.semantics.n.f35988b.getClass();
                        androidx.compose.ui.g0 g0VarC = androidx.compose.foundation.selection.j.c(g0VarD, z10, jVar4, ht.e(false, 0.0f, 0L, 7, null), z13, androidx.compose.ui.semantics.n.j(androidx.compose.ui.semantics.n.f35990d), function1);
                        androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), false);
                        int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                        androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                        androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarC);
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
                        androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(oiVarD.b(z13, z10, h0VarA0, i22).getValue().M())), function2, h0VarA0, androidx.compose.runtime.h6.f30453i | ((i17 >> 18) & org.objectweb.asm.w.Y1));
                        h0VarA0.y();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var4;
                    }
                    final oi oiVar2 = oiVarD;
                    final androidx.compose.foundation.interaction.j jVar5 = jVar2;
                    final androidx.compose.ui.graphics.j5 j5Var2 = j5VarW;
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.bi
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ei.O(z10, function1, g0Var3, z13, oiVar2, jVar5, j5Var2, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= n.c.f61245m;
                jVar2 = jVar;
                if ((1572864 & i10) != 0) {
                }
                if ((i11 & 128) == 0) {
                }
                i15 = i12;
                if (h0VarA0.r((4793491 & i12) == 4793490, i15 & 1)) {
                }
                final oi oiVar22 = oiVarD;
                final androidx.compose.foundation.interaction.j jVar52 = jVar2;
                final androidx.compose.ui.graphics.j5 j5Var22 = j5VarW;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            z12 = z11;
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 == 0) {
            }
            jVar2 = jVar;
            if ((1572864 & i10) != 0) {
            }
            if ((i11 & 128) == 0) {
            }
            i15 = i12;
            if (h0VarA0.r((4793491 & i12) == 4793490, i15 & 1)) {
            }
            final oi oiVar222 = oiVarD;
            final androidx.compose.foundation.interaction.j jVar522 = jVar2;
            final androidx.compose.ui.graphics.j5 j5Var222 = j5VarW;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z12 = z11;
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 == 0) {
        }
        jVar2 = jVar;
        if ((1572864 & i10) != 0) {
        }
        if ((i11 & 128) == 0) {
        }
        i15 = i12;
        if (h0VarA0.r((4793491 & i12) == 4793490, i15 & 1)) {
        }
        final oi oiVar2222 = oiVarD;
        final androidx.compose.foundation.interaction.j jVar5222 = jVar2;
        final androidx.compose.ui.graphics.j5 j5Var2222 = j5VarW;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(boolean z10, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z11, oi oiVar, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        N(z10, function1, g0Var, z11, oiVar, jVar, j5Var, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0103  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void P(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m jh jhVar, @qd.m androidx.compose.foundation.l1 l1Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0<Unit> function02;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        androidx.compose.ui.graphics.j5 j5VarV;
        jh jhVarG;
        androidx.compose.foundation.l1 l1Var2;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final jh jhVar2;
        final androidx.compose.foundation.l1 l1Var3;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        boolean z13;
        jh jhVar3;
        androidx.compose.foundation.l1 l1Var4;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.ui.graphics.j5 j5Var3;
        int i15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1481353380);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function02) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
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
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        j5VarV = j5Var;
                        int i17 = h0VarA0.M(j5VarV) ? 2048 : 1024;
                        i12 |= i17;
                    } else {
                        j5VarV = j5Var;
                    }
                    i12 |= i17;
                } else {
                    j5VarV = j5Var;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        jhVarG = jhVar;
                        int i18 = h0VarA0.M(jhVarG) ? 16384 : 8192;
                        i12 |= i18;
                    } else {
                        jhVarG = jhVar;
                    }
                    i12 |= i18;
                } else {
                    jhVarG = jhVar;
                }
                if ((196608 & i10) == 0) {
                    if ((i11 & 32) == 0) {
                        l1Var2 = l1Var;
                        int i19 = h0VarA0.M(l1Var2) ? 131072 : 65536;
                        i12 |= i19;
                    } else {
                        l1Var2 = l1Var;
                    }
                    i12 |= i19;
                } else {
                    l1Var2 = l1Var;
                }
                i14 = i11 & 64;
                if (i14 != 0) {
                    i12 |= 1572864;
                } else {
                    if ((1572864 & i10) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 1048576 : 524288;
                    }
                    if ((i11 & 128) != 0) {
                        if ((i10 & 12582912) == 0) {
                            i12 |= h0VarA0.t0(function2) ? 8388608 : 4194304;
                        }
                        if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if ((i11 & 8) != 0) {
                                    i12 &= -7169;
                                    j5VarV = kh.f24333a.v(h0VarA0, 6);
                                }
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                    jhVarG = kh.f24333a.G(h0VarA0, 6);
                                }
                                if ((i11 & 32) != 0) {
                                    androidx.compose.foundation.l1 l1VarF = kh.f24333a.F(z11, h0VarA0, ((i12 >> 6) & 14) | 48);
                                    i12 &= -458753;
                                    l1Var2 = l1VarF;
                                }
                                if (i14 != 0) {
                                    jVar4 = null;
                                    z13 = z11;
                                    j5Var3 = j5VarV;
                                    jhVar3 = jhVarG;
                                    l1Var4 = l1Var2;
                                    g0Var4 = g0Var5;
                                } else {
                                    z13 = z11;
                                    jhVar3 = jhVarG;
                                    l1Var4 = l1Var2;
                                    jVar4 = jVar2;
                                    g0Var4 = g0Var5;
                                    j5Var3 = j5VarV;
                                }
                                i15 = -1481353380;
                            } else {
                                h0VarA0.E();
                                if ((i11 & 8) != 0) {
                                    i12 &= -7169;
                                }
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    i12 &= -458753;
                                }
                                z13 = z11;
                                jhVar3 = jhVarG;
                                l1Var4 = l1Var2;
                                jVar4 = jVar2;
                                i15 = -1481353380;
                                g0Var4 = g0Var2;
                                j5Var3 = j5VarV;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(i15, i12, -1, "androidx.compose.material3.OutlinedIconButton (IconButton.kt:616)");
                            }
                            h0Var2 = h0VarA0;
                            U(function02, g0Var4, z13, j5Var3, jhVar3, l1Var4, jVar4, function2, h0Var2, i12 & 33554430);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var4;
                            z12 = z13;
                            j5Var2 = j5Var3;
                            jhVar2 = jhVar3;
                            l1Var3 = l1Var4;
                            jVar3 = jVar4;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var3 = g0Var2;
                            z12 = z11;
                            j5Var2 = j5VarV;
                            jhVar2 = jhVarG;
                            l1Var3 = l1Var2;
                            jVar3 = jVar2;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.mh
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ei.Q(function0, g0Var3, z12, j5Var2, jhVar2, l1Var3, jVar3, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 12582912;
                    if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                jVar2 = jVar;
                if ((i11 & 128) != 0) {
                }
                if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z11 = z10;
            if ((i10 & 3072) == 0) {
            }
            if ((i10 & 24576) == 0) {
            }
            if ((196608 & i10) == 0) {
            }
            i14 = i11 & 64;
            if (i14 != 0) {
            }
            jVar2 = jVar;
            if ((i11 & 128) != 0) {
            }
            if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        z11 = z10;
        if ((i10 & 3072) == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        if ((196608 & i10) == 0) {
        }
        i14 = i11 & 64;
        if (i14 != 0) {
        }
        jVar2 = jVar;
        if ((i11 & 128) != 0) {
        }
        if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q(Function0 function0, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, jh jhVar, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.interaction.j jVar, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        P(function0, g0Var, z10, j5Var, jhVar, l1Var, jVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00f1  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void R(final boolean z10, @qd.l final Function1<? super Boolean, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m oi oiVar, @qd.m androidx.compose.foundation.l1 l1Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        boolean z12;
        androidx.compose.ui.graphics.j5 j5VarV;
        oi oiVarM;
        androidx.compose.foundation.l1 l1VarL;
        int i15;
        androidx.compose.foundation.interaction.j jVar2;
        int i16;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z13;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final oi oiVar2;
        final androidx.compose.foundation.l1 l1Var2;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        int i17;
        int i18;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1703707081);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function1) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    g0Var2 = g0Var;
                    i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        z12 = z11;
                        i12 |= h0VarA0.P(z12) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        if ((i11 & 16) == 0) {
                            j5VarV = j5Var;
                            int i19 = h0VarA0.M(j5VarV) ? 16384 : 8192;
                            i12 |= i19;
                        } else {
                            j5VarV = j5Var;
                        }
                        i12 |= i19;
                    } else {
                        j5VarV = j5Var;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            oiVarM = oiVar;
                            int i20 = h0VarA0.M(oiVarM) ? 131072 : 65536;
                            i12 |= i20;
                        } else {
                            oiVarM = oiVar;
                        }
                        i12 |= i20;
                    } else {
                        oiVarM = oiVar;
                    }
                    if ((1572864 & i10) != 0) {
                        if ((i11 & 64) == 0) {
                            l1VarL = l1Var;
                            int i21 = h0VarA0.M(l1VarL) ? 1048576 : 524288;
                            i12 |= i21;
                        } else {
                            l1VarL = l1Var;
                        }
                        i12 |= i21;
                    } else {
                        l1VarL = l1Var;
                    }
                    i15 = i11 & 128;
                    if (i15 == 0) {
                        i12 |= 12582912;
                    } else {
                        if ((12582912 & i10) == 0) {
                            jVar2 = jVar;
                            i12 |= h0VarA0.M(jVar2) ? 8388608 : 4194304;
                        }
                        if ((i11 & 256) == 0) {
                            if ((i10 & 100663296) == 0) {
                                i12 |= h0VarA0.t0(function2) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            i16 = i12;
                            if (h0VarA0.r((i12 & 38347923) == 38347922, i16 & 1)) {
                                h0VarA0.E();
                                g0Var3 = g0Var2;
                                z13 = z12;
                                j5Var2 = j5VarV;
                                oiVar2 = oiVarM;
                                l1Var2 = l1VarL;
                                jVar3 = jVar2;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    if (i13 != 0) {
                                        g0Var2 = androidx.compose.ui.g0.O;
                                    }
                                    if (i14 != 0) {
                                        z12 = true;
                                    }
                                    if ((i11 & 16) != 0) {
                                        i17 = i16 & (-57345);
                                        j5VarV = kh.f24333a.v(h0VarA0, 6);
                                    } else {
                                        i17 = i16;
                                    }
                                    if ((i11 & 32) != 0) {
                                        i17 &= -458753;
                                        oiVarM = kh.f24333a.M(h0VarA0, 6);
                                    }
                                    if ((i11 & 64) != 0) {
                                        l1VarL = kh.f24333a.L(z12, z10, h0VarA0, ((i17 >> 9) & 14) | androidx.media3.exoplayer.i5.R0 | ((i17 << 3) & org.objectweb.asm.w.Y1));
                                        i18 = i17 & (-3670017);
                                    } else {
                                        i18 = i17;
                                    }
                                    if (i15 != 0) {
                                        jVar2 = null;
                                    }
                                } else {
                                    h0VarA0.E();
                                    i18 = (i11 & 16) != 0 ? i16 & (-57345) : i16;
                                    if ((i11 & 32) != 0) {
                                        i18 &= -458753;
                                    }
                                    if ((i11 & 64) != 0) {
                                        i18 &= -3670017;
                                    }
                                }
                                androidx.compose.ui.graphics.j5 j5Var3 = j5VarV;
                                androidx.compose.foundation.l1 l1Var3 = l1VarL;
                                androidx.compose.ui.g0 g0Var4 = g0Var2;
                                oi oiVar3 = oiVarM;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-1703707081, i18, -1, "androidx.compose.material3.OutlinedIconToggleButton (IconButton.kt:674)");
                                }
                                Object objR0 = h0VarA0.r0();
                                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = new ph();
                                    h0VarA0.h0(objR0);
                                }
                                boolean z14 = z12;
                                androidx.compose.foundation.interaction.j jVar4 = jVar2;
                                X(z10, function1, androidx.compose.ui.semantics.y.f(g0Var4, false, (Function1) objR0, 1, null), z14, j5Var3, oiVar3, l1Var3, jVar4, function2, h0VarA0, i18 & 268434558);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                jVar3 = jVar4;
                                l1Var2 = l1Var3;
                                oiVar2 = oiVar3;
                                j5Var2 = j5Var3;
                                z13 = z14;
                                g0Var3 = g0Var4;
                            }
                            o7VarC0 = h0VarA0.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.qh
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return ei.T(z10, function1, g0Var3, z13, j5Var2, oiVar2, l1Var2, jVar3, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 100663296;
                        i16 = i12;
                        if (h0VarA0.r((i12 & 38347923) == 38347922, i16 & 1)) {
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    jVar2 = jVar;
                    if ((i11 & 256) == 0) {
                    }
                    i16 = i12;
                    if (h0VarA0.r((i12 & 38347923) == 38347922, i16 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                    }
                }
                z12 = z11;
                if ((i10 & 24576) != 0) {
                }
                if ((196608 & i10) != 0) {
                }
                if ((1572864 & i10) != 0) {
                }
                i15 = i11 & 128;
                if (i15 == 0) {
                }
                jVar2 = jVar;
                if ((i11 & 256) == 0) {
                }
                i16 = i12;
                if (h0VarA0.r((i12 & 38347923) == 38347922, i16 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            g0Var2 = g0Var;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            z12 = z11;
            if ((i10 & 24576) != 0) {
            }
            if ((196608 & i10) != 0) {
            }
            if ((1572864 & i10) != 0) {
            }
            i15 = i11 & 128;
            if (i15 == 0) {
            }
            jVar2 = jVar;
            if ((i11 & 256) == 0) {
            }
            i16 = i12;
            if (h0VarA0.r((i12 & 38347923) == 38347922, i16 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        g0Var2 = g0Var;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        z12 = z11;
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        if ((1572864 & i10) != 0) {
        }
        i15 = i11 & 128;
        if (i15 == 0) {
        }
        jVar2 = jVar;
        if ((i11 & 256) == 0) {
        }
        i16 = i12;
        if (h0VarA0.r((i12 & 38347923) == 38347922, i16 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.n.f35988b.getClass();
        androidx.compose.ui.semantics.h0.U1(k0Var, androidx.compose.ui.semantics.n.f35990d);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(boolean z10, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z11, androidx.compose.ui.graphics.j5 j5Var, oi oiVar, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.interaction.j jVar, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        R(z10, function1, g0Var, z11, j5Var, oiVar, l1Var, jVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void U(final Function0<Unit> function0, final androidx.compose.ui.g0 g0Var, final boolean z10, final androidx.compose.ui.graphics.j5 j5Var, final jh jhVar, final androidx.compose.foundation.l1 l1Var, final androidx.compose.foundation.interaction.j jVar, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10) {
        Function0<Unit> function02;
        int i11;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-171935091);
        if ((i10 & 6) == 0) {
            function02 = function0;
            i11 = (h0VarA0.t0(function02) ? 4 : 2) | i10;
        } else {
            function02 = function0;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(g0Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.P(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.M(j5Var) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.M(jhVar) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.M(l1Var) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.M(jVar) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= h0VarA0.t0(function2) ? 8388608 : 4194304;
        }
        if (h0VarA0.r((4793491 & i11) != 4793490, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-171935091, i11, -1, "androidx.compose.material3.SurfaceIconButton (IconButton.kt:698)");
            }
            Object objR0 = h0VarA0.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new xh();
                h0VarA0.h0(objR0);
            }
            int i12 = i11 & 8078;
            int i13 = i11 << 9;
            h0Var2 = h0VarA0;
            t10.f(function02, androidx.compose.ui.semantics.y.f(g0Var, false, (Function1) objR0, 1, null), z10, j5Var, jhVar.a(z10), jhVar.b(z10), 0.0f, 0.0f, l1Var, jVar, androidx.compose.runtime.internal.a0.e(669231714, true, new a(function2), h0VarA0, 54), h0Var2, i12 | (234881024 & i13) | (i13 & androidx.media3.common.z.J), 6, 192);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.yh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ei.W(function0, g0Var, z10, j5Var, jhVar, l1Var, jVar, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.n.f35988b.getClass();
        androidx.compose.ui.semantics.h0.U1(k0Var, androidx.compose.ui.semantics.n.f35989c);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W(Function0 function0, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, jh jhVar, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.interaction.j jVar, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        U(function0, g0Var, z10, j5Var, jhVar, l1Var, jVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void X(final boolean z10, final Function1<? super Boolean, Unit> function1, final androidx.compose.ui.g0 g0Var, final boolean z11, final androidx.compose.ui.graphics.j5 j5Var, final oi oiVar, final androidx.compose.foundation.l1 l1Var, final androidx.compose.foundation.interaction.j jVar, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1118363928);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.M(g0Var) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.P(z11) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.M(j5Var) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.M(oiVar) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.M(l1Var) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= h0VarA0.M(jVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= h0VarA0.t0(function2) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if (h0VarA0.r((38347923 & i11) != 38347922, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1118363928, i11, -1, "androidx.compose.material3.SurfaceIconToggleButton (IconButton.kt:728)");
            }
            Object objR0 = h0VarA0.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new nh();
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(g0Var, false, (Function1) objR0, 1, null);
            int i12 = i11 >> 9;
            int i13 = (i12 & 896) | (i12 & 14) | ((i11 << 3) & org.objectweb.asm.w.Y1);
            t10.e(z10, function1, g0VarF, z11, j5Var, oiVar.a(z11, z10, h0VarA0, i13).getValue().M(), oiVar.b(z11, z10, h0VarA0, i13).getValue().M(), 0.0f, 0.0f, l1Var, jVar, androidx.compose.runtime.internal.a0.e(1492028158, true, new b(function2), h0VarA0, 54), h0VarA0, (64638 & i11) | (1879048192 & (i11 << 9)), ((i11 >> 21) & 14) | 48, androidx.media3.exoplayer.i5.R0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.oh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ei.Z(z10, function1, g0Var, z11, j5Var, oiVar, l1Var, jVar, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.n.f35988b.getClass();
        androidx.compose.ui.semantics.h0.U1(k0Var, androidx.compose.ui.semantics.n.f35990d);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(boolean z10, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z11, androidx.compose.ui.graphics.j5 j5Var, oi oiVar, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.interaction.j jVar, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        X(z10, function1, g0Var, z11, j5Var, oiVar, l1Var, jVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e3  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void t(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m jh jhVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0<Unit> function02;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        androidx.compose.ui.graphics.j5 j5VarU;
        jh jhVarI;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final jh jhVar2;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        boolean z13;
        androidx.compose.ui.graphics.j5 j5Var3;
        androidx.compose.foundation.interaction.j jVar4;
        jh jhVar3;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(947208840);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function02) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i15 = i11 & 2;
        if (i15 != 0) {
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
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        j5VarU = j5Var;
                        int i16 = h0VarA0.M(j5VarU) ? 2048 : 1024;
                        i12 |= i16;
                    } else {
                        j5VarU = j5Var;
                    }
                    i12 |= i16;
                } else {
                    j5VarU = j5Var;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        jhVarI = jhVar;
                        int i17 = h0VarA0.M(jhVarI) ? 16384 : 8192;
                        i12 |= i17;
                    } else {
                        jhVarI = jhVar;
                    }
                    i12 |= i17;
                } else {
                    jhVarI = jhVar;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((i10 & n.c.f61245m) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 131072 : 65536;
                    }
                    if ((i11 & 64) != 0) {
                        if ((i10 & 1572864) == 0) {
                            i12 |= h0VarA0.t0(function2) ? 1048576 : 524288;
                        }
                        if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if ((i11 & 8) != 0) {
                                    i12 &= -7169;
                                    j5VarU = kh.f24333a.u(h0VarA0, 6);
                                }
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                    jhVarI = kh.f24333a.i(h0VarA0, 6);
                                }
                                if (i14 != 0) {
                                    jVar4 = null;
                                    z13 = z11;
                                    j5Var3 = j5VarU;
                                } else {
                                    z13 = z11;
                                    j5Var3 = j5VarU;
                                    jVar4 = jVar2;
                                }
                                jhVar3 = jhVarI;
                                g0Var4 = g0Var5;
                            } else {
                                h0VarA0.E();
                                if ((i11 & 8) != 0) {
                                    i12 &= -7169;
                                }
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                }
                                z13 = z11;
                                j5Var3 = j5VarU;
                                jVar4 = jVar2;
                                jhVar3 = jhVarI;
                                g0Var4 = g0Var2;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(947208840, i12, -1, "androidx.compose.material3.FilledIconButton (IconButton.kt:385)");
                            }
                            int i18 = (i12 & 14) | n.c.f61245m | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168) | (57344 & i12);
                            int i19 = i12 << 3;
                            h0Var2 = h0VarA0;
                            U(function02, g0Var4, z13, j5Var3, jhVar3, null, jVar4, function2, h0Var2, i18 | (3670016 & i19) | (i19 & 29360128));
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var4;
                            z12 = z13;
                            j5Var2 = j5Var3;
                            jhVar2 = jhVar3;
                            jVar3 = jVar4;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var3 = g0Var2;
                            z12 = z11;
                            j5Var2 = j5VarU;
                            jhVar2 = jhVarI;
                            jVar3 = jVar2;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ai
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ei.u(function0, g0Var3, z12, j5Var2, jhVar2, jVar3, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 1572864;
                    if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                jVar2 = jVar;
                if ((i11 & 64) != 0) {
                }
                if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z11 = z10;
            if ((i10 & 3072) == 0) {
            }
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            jVar2 = jVar;
            if ((i11 & 64) != 0) {
            }
            if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        z11 = z10;
        if ((i10 & 3072) == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        jVar2 = jVar;
        if ((i11 & 64) != 0) {
        }
        if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(Function0 function0, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, jh jhVar, androidx.compose.foundation.interaction.j jVar, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        t(function0, g0Var, z10, j5Var, jhVar, jVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0107  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void v(final boolean z10, @qd.l final Function1<? super Boolean, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m oi oiVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        boolean z12;
        int i12;
        Function1<? super Boolean, Unit> function12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z13;
        androidx.compose.ui.graphics.j5 j5VarU;
        oi oiVarK;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        int i15;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z14;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final oi oiVar2;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        int i16;
        androidx.compose.foundation.interaction.j jVar4;
        boolean z15;
        androidx.compose.ui.graphics.j5 j5Var3;
        oi oiVar3;
        int i17;
        Object objR0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-713829427);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            z12 = z10;
        } else {
            z12 = z10;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.P(z12) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            function12 = function1;
        } else {
            function12 = function1;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function12) ? 32 : 16;
            }
        }
        int i18 = i11 & 4;
        if (i18 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z13 = z11;
                    i12 |= h0VarA0.P(z13) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        j5VarU = j5Var;
                        int i19 = h0VarA0.M(j5VarU) ? 16384 : 8192;
                        i12 |= i19;
                    } else {
                        j5VarU = j5Var;
                    }
                    i12 |= i19;
                } else {
                    j5VarU = j5Var;
                }
                if ((196608 & i10) == 0) {
                    if ((i11 & 32) == 0) {
                        oiVarK = oiVar;
                        int i20 = h0VarA0.M(oiVarK) ? 131072 : 65536;
                        i12 |= i20;
                    } else {
                        oiVarK = oiVar;
                    }
                    i12 |= i20;
                } else {
                    oiVarK = oiVar;
                }
                i14 = i11 & 64;
                if (i14 != 0) {
                    i12 |= 1572864;
                } else {
                    if ((i10 & 1572864) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 1048576 : 524288;
                    }
                    if ((i11 & 128) != 0) {
                        if ((i10 & 12582912) == 0) {
                            i12 |= h0VarA0.t0(function2) ? 8388608 : 4194304;
                        }
                        i15 = i12;
                        if (h0VarA0.r((i12 & 4793491) != 4793490, i15 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                g0Var4 = i18 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i13 != 0) {
                                    z13 = true;
                                }
                                if ((i11 & 16) != 0) {
                                    i15 &= -57345;
                                    j5VarU = kh.f24333a.u(h0VarA0, 6);
                                }
                                if ((i11 & 32) != 0) {
                                    i16 = i15 & (-458753);
                                    oiVarK = kh.f24333a.k(h0VarA0, 6);
                                } else {
                                    i16 = i15;
                                }
                                if (i14 != 0) {
                                    jVar4 = null;
                                    z15 = z13;
                                    j5Var3 = j5VarU;
                                    oiVar3 = oiVarK;
                                    i17 = 1;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-713829427, i16, -1, "androidx.compose.material3.FilledIconToggleButton (IconButton.kt:438)");
                                }
                                objR0 = h0VarA0.r0();
                                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = new th();
                                    h0VarA0.h0(objR0);
                                }
                                int i21 = i16 << 3;
                                h0Var2 = h0VarA0;
                                X(z12, function12, androidx.compose.ui.semantics.y.f(g0Var4, false, (Function1) objR0, i17, null), z15, j5Var3, oiVar3, null, jVar4, function2, h0Var2, (i16 & 14) | 1572864 | (i16 & org.objectweb.asm.w.Y1) | (i16 & 7168) | (57344 & i16) | (458752 & i16) | (29360128 & i21) | (i21 & 234881024));
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var3 = g0Var4;
                                z14 = z15;
                                j5Var2 = j5Var3;
                                oiVar2 = oiVar3;
                                jVar3 = jVar4;
                            } else {
                                h0VarA0.E();
                                int i22 = (i11 & 16) != 0 ? i15 & (-57345) : i15;
                                if ((i11 & 32) != 0) {
                                    i22 &= -458753;
                                }
                                i16 = i22;
                                g0Var4 = g0Var2;
                            }
                            z15 = z13;
                            oiVar3 = oiVarK;
                            jVar4 = jVar2;
                            i17 = 1;
                            j5Var3 = j5VarU;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            objR0 = h0VarA0.r0();
                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                            }
                            int i212 = i16 << 3;
                            h0Var2 = h0VarA0;
                            X(z12, function12, androidx.compose.ui.semantics.y.f(g0Var4, false, (Function1) objR0, i17, null), z15, j5Var3, oiVar3, null, jVar4, function2, h0Var2, (i16 & 14) | 1572864 | (i16 & org.objectweb.asm.w.Y1) | (i16 & 7168) | (57344 & i16) | (458752 & i16) | (29360128 & i212) | (i212 & 234881024));
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            g0Var3 = g0Var4;
                            z14 = z15;
                            j5Var2 = j5Var3;
                            oiVar2 = oiVar3;
                            jVar3 = jVar4;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var3 = g0Var2;
                            z14 = z13;
                            j5Var2 = j5VarU;
                            oiVar2 = oiVarK;
                            jVar3 = jVar2;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.uh
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ei.x(z10, function1, g0Var3, z14, j5Var2, oiVar2, jVar3, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 12582912;
                    i15 = i12;
                    if (h0VarA0.r((i12 & 4793491) != 4793490, i15 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                jVar2 = jVar;
                if ((i11 & 128) != 0) {
                }
                i15 = i12;
                if (h0VarA0.r((i12 & 4793491) != 4793490, i15 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z13 = z11;
            if ((i10 & 24576) == 0) {
            }
            if ((196608 & i10) == 0) {
            }
            i14 = i11 & 64;
            if (i14 != 0) {
            }
            jVar2 = jVar;
            if ((i11 & 128) != 0) {
            }
            i15 = i12;
            if (h0VarA0.r((i12 & 4793491) != 4793490, i15 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z13 = z11;
        if ((i10 & 24576) == 0) {
        }
        if ((196608 & i10) == 0) {
        }
        i14 = i11 & 64;
        if (i14 != 0) {
        }
        jVar2 = jVar;
        if ((i11 & 128) != 0) {
        }
        i15 = i12;
        if (h0VarA0.r((i12 & 4793491) != 4793490, i15 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.n.f35988b.getClass();
        androidx.compose.ui.semantics.h0.U1(k0Var, androidx.compose.ui.semantics.n.f35990d);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(boolean z10, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z11, androidx.compose.ui.graphics.j5 j5Var, oi oiVar, androidx.compose.foundation.interaction.j jVar, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        v(z10, function1, g0Var, z11, j5Var, oiVar, jVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e3  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void y(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m jh jhVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0<Unit> function02;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        androidx.compose.ui.graphics.j5 j5VarU;
        jh jhVarM;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final jh jhVar2;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        boolean z13;
        androidx.compose.ui.graphics.j5 j5Var3;
        androidx.compose.foundation.interaction.j jVar4;
        jh jhVar3;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-399178234);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function02) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i15 = i11 & 2;
        if (i15 != 0) {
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
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        j5VarU = j5Var;
                        int i16 = h0VarA0.M(j5VarU) ? 2048 : 1024;
                        i12 |= i16;
                    } else {
                        j5VarU = j5Var;
                    }
                    i12 |= i16;
                } else {
                    j5VarU = j5Var;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        jhVarM = jhVar;
                        int i17 = h0VarA0.M(jhVarM) ? 16384 : 8192;
                        i12 |= i17;
                    } else {
                        jhVarM = jhVar;
                    }
                    i12 |= i17;
                } else {
                    jhVarM = jhVar;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((i10 & n.c.f61245m) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 131072 : 65536;
                    }
                    if ((i11 & 64) != 0) {
                        if ((i10 & 1572864) == 0) {
                            i12 |= h0VarA0.t0(function2) ? 1048576 : 524288;
                        }
                        if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if ((i11 & 8) != 0) {
                                    i12 &= -7169;
                                    j5VarU = kh.f24333a.u(h0VarA0, 6);
                                }
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                    jhVarM = kh.f24333a.m(h0VarA0, 6);
                                }
                                if (i14 != 0) {
                                    jVar4 = null;
                                    z13 = z11;
                                    j5Var3 = j5VarU;
                                } else {
                                    z13 = z11;
                                    j5Var3 = j5VarU;
                                    jVar4 = jVar2;
                                }
                                jhVar3 = jhVarM;
                                g0Var4 = g0Var5;
                            } else {
                                h0VarA0.E();
                                if ((i11 & 8) != 0) {
                                    i12 &= -7169;
                                }
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                }
                                z13 = z11;
                                j5Var3 = j5VarU;
                                jVar4 = jVar2;
                                jhVar3 = jhVarM;
                                g0Var4 = g0Var2;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-399178234, i12, -1, "androidx.compose.material3.FilledTonalIconButton (IconButton.kt:495)");
                            }
                            int i18 = (i12 & 14) | n.c.f61245m | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168) | (57344 & i12);
                            int i19 = i12 << 3;
                            h0Var2 = h0VarA0;
                            U(function02, g0Var4, z13, j5Var3, jhVar3, null, jVar4, function2, h0Var2, i18 | (3670016 & i19) | (i19 & 29360128));
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var4;
                            z12 = z13;
                            j5Var2 = j5Var3;
                            jhVar2 = jhVar3;
                            jVar3 = jVar4;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var3 = g0Var2;
                            z12 = z11;
                            j5Var2 = j5VarU;
                            jhVar2 = jhVarM;
                            jVar3 = jVar2;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ci
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ei.z(function0, g0Var3, z12, j5Var2, jhVar2, jVar3, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 1572864;
                    if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                jVar2 = jVar;
                if ((i11 & 64) != 0) {
                }
                if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z11 = z10;
            if ((i10 & 3072) == 0) {
            }
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            jVar2 = jVar;
            if ((i11 & 64) != 0) {
            }
            if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        z11 = z10;
        if ((i10 & 3072) == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        jVar2 = jVar;
        if ((i11 & 64) != 0) {
        }
        if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(Function0 function0, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, jh jhVar, androidx.compose.foundation.interaction.j jVar, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        y(function0, g0Var, z10, j5Var, jhVar, jVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}