package androidx.compose.material3;

import androidx.compose.material3.qs;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AlertDialog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0017¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/material3/sb;", "Landroidx/compose/material3/n2;", "<init>", "()V", "Landroidx/compose/material3/o2;", "", "a", "(Landroidx/compose/material3/o2;Landroidx/compose/runtime/h0;I)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class sb implements n2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final sb f27121a = new sb();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f27122b = 0;

    /* JADX INFO: compiled from: AlertDialog.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/DefaultBasicAlertDialogOverride$BasicAlertDialog$1\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,513:1\n63#2:514\n1282#3,6:515\n70#4:521\n67#4,9:522\n77#4:561\n79#5,6:531\n86#5,3:546\n89#5,2:555\n93#5:560\n347#6,9:537\n356#6,3:557\n4206#7,6:549\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/DefaultBasicAlertDialogOverride$BasicAlertDialog$1\n*L\n166#1:514\n171#1:515,6\n167#1:521\n167#1:522,9\n167#1:561\n167#1:531,6\n167#1:546,3\n167#1:555,2\n167#1:560\n167#1:537,9\n167#1:557,3\n167#1:549,6\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o2 f27123a;

        a(o2 o2Var) {
            this.f27123a = o2Var;
        }

        public static Unit d(String str, androidx.compose.ui.semantics.k0 k0Var) {
            androidx.compose.ui.semantics.h0.Q1(k0Var, str);
            return Unit.f107790a;
        }

        private static final Unit h(String str, androidx.compose.ui.semantics.k0 k0Var) {
            androidx.compose.ui.semantics.h0.Q1(k0Var, str);
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1163527043, i10, -1, "androidx.compose.material3.DefaultBasicAlertDialogOverride.BasicAlertDialog.<anonymous> (AlertDialog.kt:165)");
            }
            final String strB = androidx.compose.material3.internal.m3.b(qs.b.K, h0Var, 0);
            androidx.compose.ui.g0 g0VarA = androidx.compose.foundation.layout.u9.A(this.f27123a.b(), i.y(), 0.0f, i.x(), 0.0f, 10, null);
            g0.a aVar = androidx.compose.ui.g0.O;
            boolean zM = h0Var.M(strB);
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.rb
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.semantics.h0.Q1((androidx.compose.ui.semantics.k0) obj, strB);
                        return Unit.f107790a;
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarW3 = g0VarA.w3(androidx.compose.ui.semantics.y.f(aVar, false, (Function1) objR0, 1, null));
            o2 o2Var = this.f27123a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), true);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarW3);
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
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar2.g());
            if (androidx.compose.foundation.r0.a(0, o2Var.a(), h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    private sb() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(sb sbVar, o2 o2Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        sbVar.a(o2Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @Override // androidx.compose.material3.n2
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public void a(@qd.l final o2 o2Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1565826668);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(o2Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1565826668, i11, -1, "androidx.compose.material3.DefaultBasicAlertDialogOverride.BasicAlertDialog (AlertDialog.kt:163)");
            }
            androidx.compose.ui.window.b.a(o2Var.c(), o2Var.d(), androidx.compose.runtime.internal.a0.e(1163527043, true, new a(o2Var), h0VarA0, 54), h0VarA0, androidx.media3.exoplayer.i5.R0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.qb
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return sb.c(this.f26410a, o2Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}