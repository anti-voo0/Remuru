package androidx.compose.material3.internal;

import android.view.View;
import androidx.compose.material3.f7;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.t8;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BasicEdgeToEdgeDialog.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a^\u0010\u000e\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0002\b\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0012\u001a\u00020\u0007*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0017²\u0006\u001d\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0002\b\f8\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\nX\u008a\u0084\u0002²\u0006\f\u0010\u0016\u001a\u00020\u00078\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/window/l;", "properties", "", "lightStatusBars", "lightNavigationBars", "Lkotlin/Function1;", "Landroidx/compose/material3/internal/h3;", "Landroidx/compose/runtime/q;", "content", "e", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/ui/window/l;ZZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/window/x;", "isSecureFlagSetOnParent", "p", "(Landroidx/compose/ui/window/x;Z)Z", "currentContent", "currentOnDismissRequest", "currentDismissOnBackPress", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicEdgeToEdgeDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicEdgeToEdgeDialog.android.kt\nandroidx/compose/material3/internal/BasicEdgeToEdgeDialog_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,343:1\n75#2:344\n75#2:345\n75#2:346\n75#2:347\n75#2:348\n1282#3,6:349\n1282#3,6:355\n1282#3,6:361\n1282#3,6:367\n85#4:373\n85#4:374\n85#4:375\n66#5,5:376\n*S KotlinDebug\n*F\n+ 1 BasicEdgeToEdgeDialog.android.kt\nandroidx/compose/material3/internal/BasicEdgeToEdgeDialog_androidKt\n*L\n38#1:344\n40#1:345\n92#1:346\n93#1:347\n94#1:348\n96#1:349,6\n103#1:355,6\n129#1:361,6\n138#1:367,6\n98#1:373\n99#1:374\n100#1:375\n132#1:376,5\n*E\n"})
public final class s0 {

    /* JADX INFO: compiled from: BasicEdgeToEdgeDialog.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicEdgeToEdgeDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicEdgeToEdgeDialog.android.kt\nandroidx/compose/material3/internal/BasicEdgeToEdgeDialog_androidKt$BasicEdgeToEdgeDialog$dialog$1$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,343:1\n1282#2,6:344\n70#3:350\n67#3,9:351\n77#3:390\n79#4,6:360\n86#4,3:375\n89#4,2:384\n93#4:389\n347#5,9:366\n356#5,3:386\n4206#6,6:378\n*S KotlinDebug\n*F\n+ 1 BasicEdgeToEdgeDialog.android.kt\nandroidx/compose/material3/internal/BasicEdgeToEdgeDialog_androidKt$BasicEdgeToEdgeDialog$dialog$1$1$1\n*L\n124#1:344,6\n124#1:350\n124#1:351,9\n124#1:390\n124#1:360,6\n124#1:375,3\n124#1:384,2\n124#1:389\n124#1:366,9\n124#1:386,3\n124#1:378,6\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f23454a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d9<Boolean> f23455b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d9<Function0<Unit>> f23456c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d9<Function3<h3, androidx.compose.runtime.h0, Integer, Unit>> f23457d;

        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.ui.g0 g0Var, d9<Boolean> d9Var, d9<? extends Function0<Unit>> d9Var2, d9<? extends Function3<? super h3, ? super androidx.compose.runtime.h0, ? super Integer, Unit>> d9Var3) {
            this.f23454a = g0Var;
            this.f23455b = d9Var;
            this.f23456c = d9Var2;
            this.f23457d = d9Var3;
        }

        public static Unit d(androidx.compose.ui.semantics.k0 k0Var) {
            androidx.compose.ui.semantics.h0.m(k0Var);
            return Unit.f107790a;
        }

        private static final Unit h(androidx.compose.ui.semantics.k0 k0Var) {
            androidx.compose.ui.semantics.h0.m(k0Var);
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
                androidx.compose.runtime.j0.Q(-635938462, i10, -1, "androidx.compose.material3.internal.BasicEdgeToEdgeDialog.<anonymous>.<anonymous>.<anonymous> (BasicEdgeToEdgeDialog.android.kt:115)");
            }
            h3 h3VarF = m0.f(h0Var, 0);
            m0.b(h3VarF, s0.k(this.f23455b), this.f23456c.getValue(), h0Var, 0, 0);
            androidx.compose.ui.g0 g0Var = this.f23454a;
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new r0();
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(g0Var, false, (Function1) objR0, 1, null);
            d9<Function3<h3, androidx.compose.runtime.h0, Integer, Unit>> d9Var = this.f23457d;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarF);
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
            q9.o(h0Var, g0VarN, aVar.g());
            d9Var.getValue().r(h3VarF, h0Var, 0);
            h0Var.y();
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

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 BasicEdgeToEdgeDialog.android.kt\nandroidx/compose/material3/internal/BasicEdgeToEdgeDialog_androidKt\n*L\n1#1,69:1\n133#2,3:70\n*E\n"})
    public static final class b implements androidx.compose.runtime.r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x1 f23458a;

        public b(x1 x1Var) {
            this.f23458a = x1Var;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f23458a.dismiss();
            this.f23458a.o();
        }
    }

    /* JADX INFO: compiled from: BasicEdgeToEdgeDialog.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23459a;

        static {
            int[] iArr = new int[androidx.compose.ui.window.x.values().length];
            try {
                iArr[androidx.compose.ui.window.x.SecureOff.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.ui.window.x.SecureOn.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.compose.ui.window.x.Inherit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f23459a = iArr;
        }
    }

    public static UUID a() {
        return UUID.randomUUID();
    }

    public static Unit d(x1 x1Var, Function0 function0, androidx.compose.ui.window.l lVar, androidx.compose.ui.unit.x xVar, boolean z10, boolean z11) {
        x1Var.s(function0, lVar, xVar, z10, z11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c3  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.window.l lVar, boolean z10, boolean z11, @qd.l final Function3<? super h3, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        androidx.compose.ui.window.l lVar2;
        boolean z12;
        boolean z13;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.window.l lVar3;
        o7 o7VarC0;
        int i14;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.ui.window.l lVar4;
        int i15;
        boolean z14;
        Object obj;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(814581409);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i12 = i10;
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
            if (i13 != 0) {
                if ((i10 & i5.R0) == 0) {
                    lVar2 = lVar;
                    i12 |= h0VarA0.M(lVar2) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        z12 = z10;
                        int i17 = h0VarA0.P(z12) ? 2048 : 1024;
                        i12 |= i17;
                    } else {
                        z12 = z10;
                    }
                    i12 |= i17;
                } else {
                    z12 = z10;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        z13 = z11;
                        int i18 = h0VarA0.P(z13) ? 16384 : 8192;
                        i12 |= i18;
                    } else {
                        z13 = z11;
                    }
                    i12 |= i18;
                } else {
                    z13 = z11;
                }
                if ((i11 & 32) != 0) {
                    i12 |= n.c.f61245m;
                } else if ((i10 & n.c.f61245m) == 0) {
                    i12 |= h0VarA0.t0(function3) ? 131072 : 65536;
                }
                if (h0VarA0.r((i12 & 74899) != 74898, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        androidx.compose.ui.g0 g0Var5 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        androidx.compose.ui.window.l lVar5 = i13 != 0 ? new androidx.compose.ui.window.l(false, false, false, 7, (DefaultConstructorMarker) null) : lVar2;
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                            z12 = androidx.compose.ui.graphics.j2.r(((androidx.compose.ui.graphics.h2) h0VarA0.f0(f7.a())).M()) < 0.5f;
                        }
                        if ((i11 & 16) != 0) {
                            i14 = i12 & (-57345);
                            g0Var4 = g0Var5;
                            z13 = androidx.compose.ui.graphics.j2.r(((androidx.compose.ui.graphics.h2) h0VarA0.f0(f7.a())).M()) < 0.5f;
                        } else {
                            i14 = i12;
                            g0Var4 = g0Var5;
                        }
                        lVar4 = lVar5;
                    } else {
                        h0VarA0.E();
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                        }
                        i14 = i12;
                        g0Var4 = g0Var2;
                        lVar4 = lVar2;
                    }
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(814581409, i14, -1, "androidx.compose.material3.internal.BasicEdgeToEdgeDialog (BasicEdgeToEdgeDialog.android.kt:90)");
                    }
                    View view = (View) h0VarA0.f0(AndroidCompositionLocals_androidKt.i());
                    androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
                    final androidx.compose.ui.unit.x xVar = (androidx.compose.ui.unit.x) h0VarA0.f0(androidx.compose.ui.platform.o1.u());
                    androidx.compose.runtime.m0 m0VarY = androidx.compose.runtime.a0.y(h0VarA0, 0);
                    Object[] objArr = new Object[0];
                    Object objR0 = h0VarA0.r0();
                    h0.a aVar = androidx.compose.runtime.h0.f30440a;
                    if (objR0 == aVar.a()) {
                        objR0 = new n0();
                        h0VarA0.h0(objR0);
                    }
                    UUID uuid = (UUID) androidx.compose.runtime.saveable.j.m(objArr, (Function0) objR0, h0VarA0, 48);
                    d9 d9VarW = t8.w(function3, h0VarA0, (i14 >> 15) & 14);
                    int i19 = i14 & 14;
                    d9 d9VarW2 = t8.w(function0, h0VarA0, i19);
                    d9 d9VarW3 = t8.w(Boolean.valueOf(lVar4.b()), h0VarA0, 0);
                    boolean zM = h0VarA0.M(view) | h0VarA0.M(eVar);
                    Object objR02 = h0VarA0.r0();
                    if (zM || objR02 == aVar.a()) {
                        i15 = i14;
                        x1 x1Var = new x1(function0, lVar4, view, xVar, eVar, uuid, z12, z13);
                        z14 = true;
                        x1Var.p(m0VarY, new androidx.compose.runtime.internal.z(-635938462, true, new a(g0Var4, d9VarW3, d9VarW2, d9VarW)));
                        h0VarA0.h0(x1Var);
                        obj = x1Var;
                    } else {
                        i15 = i14;
                        z14 = true;
                        obj = objR02;
                    }
                    final x1 x1Var2 = (x1) obj;
                    boolean zT0 = h0VarA0.t0(x1Var2);
                    Object objR03 = h0VarA0.r0();
                    if (zT0 || objR03 == aVar.a()) {
                        objR03 = new Function1() { // from class: androidx.compose.material3.internal.o0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return s0.l(x1Var2, (androidx.compose.runtime.s1) obj2);
                            }
                        };
                        h0VarA0.h0(objR03);
                    }
                    androidx.compose.runtime.y1.d(x1Var2, (Function1) objR03, h0VarA0, 0);
                    int i20 = i15;
                    boolean zT02 = h0VarA0.t0(x1Var2) | (i19 == 4 ? z14 : false) | ((i20 & 896) == 256 ? z14 : false) | h0VarA0.T(xVar.ordinal()) | (((((i20 & 7168) ^ 3072) <= 2048 || !h0VarA0.P(z12)) && (i20 & 3072) != 2048) ? false : z14) | (((((57344 & i20) ^ 24576) <= 16384 || !h0VarA0.P(z13)) && (i20 & 24576) != 16384) ? false : z14);
                    Object objR04 = h0VarA0.r0();
                    if (zT02 || objR04 == aVar.a()) {
                        final androidx.compose.ui.window.l lVar6 = lVar4;
                        final boolean z15 = z12;
                        final boolean z16 = z13;
                        Function0 function02 = new Function0() { // from class: androidx.compose.material3.internal.p0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                x1Var2.s(function0, lVar6, xVar, z15, z16);
                                return Unit.f107790a;
                            }
                        };
                        lVar4 = lVar6;
                        h0VarA0.h0(function02);
                        objR04 = function02;
                    }
                    androidx.compose.runtime.y1.m((Function0) objR04, h0VarA0, 0);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    lVar3 = lVar4;
                    g0Var3 = g0Var4;
                } else {
                    h0VarA0.E();
                    g0Var3 = g0Var2;
                    lVar3 = lVar2;
                }
                final boolean z17 = z12;
                final boolean z18 = z13;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.internal.q0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return s0.h(function0, g0Var3, lVar3, z17, z18, function3, i10, i11, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= i5.R0;
            lVar2 = lVar;
            if ((i10 & 3072) == 0) {
            }
            if ((i10 & 24576) == 0) {
            }
            if ((i11 & 32) != 0) {
            }
            if (h0VarA0.r((i12 & 74899) != 74898, i12 & 1)) {
            }
            final boolean z172 = z12;
            final boolean z182 = z13;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 != 0) {
        }
        lVar2 = lVar;
        if ((i10 & 3072) == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        if ((i11 & 32) != 0) {
        }
        if (h0VarA0.r((i12 & 74899) != 74898, i12 & 1)) {
        }
        final boolean z1722 = z12;
        final boolean z1822 = z13;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    private static final UUID f() {
        return UUID.randomUUID();
    }

    private static final Unit g(x1 x1Var, Function0 function0, androidx.compose.ui.window.l lVar, androidx.compose.ui.unit.x xVar, boolean z10, boolean z11) {
        x1Var.s(function0, lVar, xVar, z10, z11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function0 function0, androidx.compose.ui.g0 g0Var, androidx.compose.ui.window.l lVar, boolean z10, boolean z11, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        e(function0, g0Var, lVar, z10, z11, function3, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final Function3<h3, androidx.compose.runtime.h0, Integer, Unit> i(d9<? extends Function3<? super h3, ? super androidx.compose.runtime.h0, ? super Integer, Unit>> d9Var) {
        return (Function3) d9Var.getValue();
    }

    private static final Function0<Unit> j(d9<? extends Function0<Unit>> d9Var) {
        return d9Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.r1 l(x1 x1Var, androidx.compose.runtime.s1 s1Var) {
        x1Var.show();
        return new b(x1Var);
    }

    public static final Function3 m(d9 d9Var) {
        return (Function3) d9Var.getValue();
    }

    public static final Function0 n(d9 d9Var) {
        return (Function0) d9Var.getValue();
    }

    public static final boolean p(@qd.l androidx.compose.ui.window.x xVar, boolean z10) {
        int i10 = c.f23459a[xVar.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            return true;
        }
        if (i10 == 3) {
            return z10;
        }
        throw new NoWhenBranchMatchedException();
    }
}