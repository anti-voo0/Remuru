package androidx.compose.material3;

import androidx.compose.foundation.layout.t;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Button.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0091\u0001\u0010\u0018\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u001c\u0010\u0017\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0091\u0001\u0010\u001a\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u001c\u0010\u0017\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u0016H\u0007¢\u0006\u0004\b\u001a\u0010\u0019\u001a\u0091\u0001\u0010\u001b\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u001c\u0010\u0017\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u0016H\u0007¢\u0006\u0004\b\u001b\u0010\u0019\u001a\u0091\u0001\u0010\u001c\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u001c\u0010\u0017\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u0016H\u0007¢\u0006\u0004\b\u001c\u0010\u0019\u001a\u0091\u0001\u0010\u001d\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u001c\u0010\u0017\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u0016H\u0007¢\u0006\u0004\b\u001d\u0010\u0019¨\u0006\u001e"}, d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/g0;", "modifier", "", "enabled", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/material3/s3;", "colors", "Landroidx/compose/material3/u3;", "elevation", "Landroidx/compose/foundation/l1;", "border", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f9;", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "g", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/s3;Landroidx/compose/material3/u3;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "j", "l", "n", "p", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Button.kt\nandroidx/compose/material3/ButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1117:1\n1282#2,6:1118\n1282#2,6:1125\n113#3:1124\n*S KotlinDebug\n*F\n+ 1 Button.kt\nandroidx/compose/material3/ButtonKt\n*L\n124#1:1118,6\n130#1:1125,6\n127#1:1124\n*E\n"})
public final class b4 {

    /* JADX INFO: compiled from: Button.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f20441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.g8 f20442b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> f20443c;

        /* JADX INFO: renamed from: androidx.compose.material3.b4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Button.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Button.kt\nandroidx/compose/material3/ButtonKt$Button$2$1\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1117:1\n99#2,6:1118\n106#2:1154\n79#3,6:1124\n86#3,3:1139\n89#3,2:1148\n93#3:1153\n347#4,9:1130\n356#4,3:1150\n4206#5,6:1142\n*S KotlinDebug\n*F\n+ 1 Button.kt\nandroidx/compose/material3/ButtonKt$Button$2$1\n*L\n143#1:1118,6\n143#1:1154\n143#1:1124,6\n143#1:1139,3\n143#1:1148,2\n143#1:1153\n143#1:1130,9\n143#1:1150,3\n143#1:1142,6\n*E\n"})
        static final class C0153a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.layout.g8 f20444a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> f20445b;

            /* JADX WARN: Multi-variable type inference failed */
            C0153a(androidx.compose.foundation.layout.g8 g8Var, Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
                this.f20444a = g8Var;
                this.f20445b = function3;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(417635459, i10, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:142)");
                }
                g0.a aVar = androidx.compose.ui.g0.O;
                t3 t3Var = t3.f27369a;
                androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.d8.q(androidx.compose.foundation.layout.u9.a(aVar, t3Var.v(), t3Var.u()), this.f20444a);
                t.f fVarM = androidx.compose.foundation.layout.t.f10416a.m();
                e.c cVarQ = androidx.compose.ui.e.f31990a.q();
                Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f20445b;
                androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(fVarM, cVarQ, h0Var, 54);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarQ);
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
                Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarE, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar2.g());
                function3.r(androidx.compose.foundation.layout.h9.f10034a, h0Var, 6);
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

        /* JADX WARN: Multi-variable type inference failed */
        a(long j10, androidx.compose.foundation.layout.g8 g8Var, Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f20441a = j10;
            this.f20442b = g8Var;
            this.f20443c = function3;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-535639973, i10, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:138)");
            }
            androidx.compose.material3.internal.k3.b(this.f20441a, qj.f26453a.e(h0Var, 6).w(), androidx.compose.runtime.internal.a0.e(417635459, true, new C0153a(this.f20442b, this.f20443c), h0Var, 54), h0Var, androidx.media3.exoplayer.i5.R0);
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

    /* JADX WARN: Removed duplicated region for block: B:102:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fd  */
    /* JADX WARN: Type inference failed for: r0v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v32 */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m s3 s3Var, @qd.m u3 u3Var, @qd.m androidx.compose.foundation.l1 l1Var, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0<Unit> function02;
        int i12;
        int i13;
        boolean z11;
        androidx.compose.ui.graphics.j5 j5Var2;
        s3 s3Var2;
        u3 u3VarC;
        int i14;
        androidx.compose.foundation.l1 l1Var2;
        int i15;
        int i16;
        int i17;
        int i18;
        final androidx.compose.ui.g0 g0Var2;
        final boolean z12;
        final androidx.compose.ui.graphics.j5 j5Var3;
        androidx.compose.runtime.h0 h0Var2;
        final s3 s3Var3;
        final u3 u3Var2;
        final androidx.compose.foundation.l1 l1Var3;
        final androidx.compose.foundation.layout.g8 g8Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarY;
        s3 s3VarA;
        androidx.compose.ui.g0 g0Var3;
        boolean z13;
        int i19;
        androidx.compose.foundation.layout.g8 g8VarK;
        androidx.compose.foundation.l1 l1Var4;
        boolean z14;
        androidx.compose.foundation.interaction.j jVar3;
        int i20;
        androidx.compose.ui.graphics.j5 j5Var4;
        int i21;
        androidx.compose.ui.g0 g0Var4;
        ?? r02;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9VarE;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1310015664);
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
        int i22 = i11 & 2;
        if (i22 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.M(g0Var) ? 32 : 16;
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
                        j5Var2 = j5Var;
                        int i23 = h0VarA0.M(j5Var2) ? 2048 : 1024;
                        i12 |= i23;
                    } else {
                        j5Var2 = j5Var;
                    }
                    i12 |= i23;
                } else {
                    j5Var2 = j5Var;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        s3Var2 = s3Var;
                        int i24 = h0VarA0.M(s3Var2) ? 16384 : 8192;
                        i12 |= i24;
                    } else {
                        s3Var2 = s3Var;
                    }
                    i12 |= i24;
                } else {
                    s3Var2 = s3Var;
                }
                if ((196608 & i10) == 0) {
                    if ((i11 & 32) == 0) {
                        u3VarC = u3Var;
                        int i25 = h0VarA0.M(u3VarC) ? 131072 : 65536;
                        i12 |= i25;
                    } else {
                        u3VarC = u3Var;
                    }
                    i12 |= i25;
                } else {
                    u3VarC = u3Var;
                }
                i14 = i11 & 64;
                if (i14 != 0) {
                    i12 |= 1572864;
                } else {
                    if ((1572864 & i10) == 0) {
                        l1Var2 = l1Var;
                        i12 |= h0VarA0.M(l1Var2) ? 1048576 : 524288;
                    }
                    i15 = i11 & 128;
                    if (i15 == 0) {
                        i12 |= 12582912;
                        i16 = i22;
                    } else {
                        i16 = i22;
                        if ((i10 & 12582912) == 0) {
                            i12 |= h0VarA0.M(g8Var) ? 8388608 : 4194304;
                        }
                    }
                    i17 = i11 & 256;
                    if (i17 != 0) {
                        if ((i10 & 100663296) == 0) {
                            i18 = i17;
                            i12 |= h0VarA0.M(jVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if ((i11 & 512) != 0) {
                            i12 |= 805306368;
                        } else if ((i10 & 805306368) == 0) {
                            i12 |= h0VarA0.t0(function3) ? 536870912 : 268435456;
                        }
                        if (h0VarA0.r((306783379 & i12) != 306783378, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                boolean z15 = i13 != 0 ? true : z11;
                                if ((i11 & 8) != 0) {
                                    i12 &= -7169;
                                    j5VarY = t3.f27369a.y(h0VarA0, 6);
                                } else {
                                    j5VarY = j5Var2;
                                }
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                    s3VarA = t3.f27369a.a(h0VarA0, 6);
                                } else {
                                    s3VarA = s3Var2;
                                }
                                int i26 = i12;
                                if ((i11 & 32) != 0) {
                                    g0Var3 = g0Var5;
                                    z13 = false;
                                    u3VarC = t3.f27369a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, n.c.f61245m, 31);
                                    i19 = i26 & (-458753);
                                } else {
                                    g0Var3 = g0Var5;
                                    z13 = false;
                                    i19 = i26;
                                }
                                if (i14 != 0) {
                                    l1Var2 = null;
                                }
                                g8VarK = i15 != 0 ? t3.f27369a.k() : g8Var;
                                boolean z16 = z15;
                                l1Var4 = l1Var2;
                                z14 = z16;
                                if (i18 != 0) {
                                    i20 = i19;
                                    s3Var2 = s3VarA;
                                    j5Var4 = j5VarY;
                                    jVar3 = null;
                                } else {
                                    jVar3 = jVar;
                                    i20 = i19;
                                    s3Var2 = s3VarA;
                                    j5Var4 = j5VarY;
                                }
                                i21 = -1310015664;
                                g0Var4 = g0Var3;
                                r02 = z13;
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
                                jVar3 = jVar;
                                i20 = i12;
                                j5Var4 = j5Var2;
                                l1Var4 = l1Var2;
                                r02 = 0;
                                g0Var4 = g0Var;
                                g8VarK = g8Var;
                                z14 = z11;
                                i21 = -1310015664;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(i21, i20, -1, "androidx.compose.material3.Button (Button.kt:121)");
                            }
                            if (jVar3 == null) {
                                h0VarA0.N(1691738187);
                                Object objR0 = h0VarA0.r0();
                                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = androidx.compose.foundation.interaction.i.a();
                                    h0VarA0.h0(objR0);
                                }
                                jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                h0VarA0.J();
                            } else {
                                h0VarA0.N(-499617780);
                                h0VarA0.J();
                                jVar4 = jVar3;
                            }
                            long jA = s3Var2.a(z14);
                            long jB = s3Var2.b(z14);
                            if (u3VarC == null) {
                                h0VarA0.N(1691921830);
                                h0VarA0.J();
                                d9VarE = null;
                            } else {
                                h0VarA0.N(-499611205);
                                d9VarE = u3VarC.e(z14, jVar4, h0VarA0, ((i20 >> 6) & 14) | ((i20 >> 9) & 896));
                                h0VarA0.J();
                            }
                            float fU = d9VarE != null ? ((androidx.compose.ui.unit.i) ((androidx.compose.animation.core.p) d9VarE).getValue()).u() : (float) r02;
                            Object objR02 = h0VarA0.r0();
                            if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR02 = new w3();
                                h0VarA0.h0(objR02);
                            }
                            androidx.compose.foundation.interaction.j jVar5 = jVar3;
                            t10.f(function02, androidx.compose.ui.semantics.y.f(g0Var4, r02, (Function1) objR02, 1, null), z14, j5Var4, jA, jB, 0.0f, fU, l1Var4, jVar4, androidx.compose.runtime.internal.a0.e(-535639973, true, new a(jB, g8VarK, function3), h0VarA0, 54), h0VarA0, (i20 & 8078) | (234881024 & (i20 << 6)), 6, 64);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            h0Var2 = h0VarA0;
                            s3Var3 = s3Var2;
                            u3Var2 = u3VarC;
                            z12 = z14;
                            j5Var3 = j5Var4;
                            l1Var3 = l1Var4;
                            jVar2 = jVar5;
                            g8Var2 = g8VarK;
                            g0Var2 = g0Var4;
                        } else {
                            h0VarA0.E();
                            g0Var2 = g0Var;
                            z12 = z11;
                            j5Var3 = j5Var2;
                            h0Var2 = h0VarA0;
                            s3Var3 = s3Var2;
                            u3Var2 = u3VarC;
                            l1Var3 = l1Var2;
                            g8Var2 = g8Var;
                            jVar2 = jVar;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.x3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return b4.i(function0, g0Var2, z12, j5Var3, s3Var3, u3Var2, l1Var3, g8Var2, jVar2, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 100663296;
                    i18 = i17;
                    if ((i11 & 512) != 0) {
                    }
                    if (h0VarA0.r((306783379 & i12) != 306783378, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                l1Var2 = l1Var;
                i15 = i11 & 128;
                if (i15 == 0) {
                }
                i17 = i11 & 256;
                if (i17 != 0) {
                }
                i18 = i17;
                if ((i11 & 512) != 0) {
                }
                if (h0VarA0.r((306783379 & i12) != 306783378, i12 & 1)) {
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
            l1Var2 = l1Var;
            i15 = i11 & 128;
            if (i15 == 0) {
            }
            i17 = i11 & 256;
            if (i17 != 0) {
            }
            i18 = i17;
            if ((i11 & 512) != 0) {
            }
            if (h0VarA0.r((306783379 & i12) != 306783378, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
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
        l1Var2 = l1Var;
        i15 = i11 & 128;
        if (i15 == 0) {
        }
        i17 = i11 & 256;
        if (i17 != 0) {
        }
        i18 = i17;
        if ((i11 & 512) != 0) {
        }
        if (h0VarA0.r((306783379 & i12) != 306783378, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.n.f35988b.getClass();
        androidx.compose.ui.semantics.h0.U1(k0Var, androidx.compose.ui.semantics.n.f35989c);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Function0 function0, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, s3 s3Var, u3 u3Var, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.interaction.j jVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        g(function0, g0Var, z10, j5Var, s3Var, u3Var, l1Var, g8Var, jVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:174:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f8  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m s3 s3Var, @qd.m u3 u3Var, @qd.m androidx.compose.foundation.l1 l1Var, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0<Unit> function02;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        androidx.compose.ui.graphics.j5 j5Var2;
        s3 s3Var2;
        u3 u3VarF;
        int i14;
        androidx.compose.foundation.l1 l1Var2;
        int i15;
        int i16;
        int i17;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final androidx.compose.ui.graphics.j5 j5Var3;
        androidx.compose.runtime.h0 h0Var2;
        final s3 s3Var3;
        final u3 u3Var2;
        final androidx.compose.foundation.l1 l1Var3;
        final androidx.compose.foundation.layout.g8 g8Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarQ;
        s3 s3VarD;
        androidx.compose.foundation.l1 l1Var4;
        boolean z13;
        androidx.compose.ui.graphics.j5 j5Var4;
        s3 s3Var4;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.foundation.layout.g8 g8Var3;
        u3 u3Var3;
        int i18;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1943994298);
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
        int i19 = i11 & 2;
        if (i19 != 0) {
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
                        j5Var2 = j5Var;
                        int i20 = h0VarA0.M(j5Var2) ? 2048 : 1024;
                        i12 |= i20;
                    } else {
                        j5Var2 = j5Var;
                    }
                    i12 |= i20;
                } else {
                    j5Var2 = j5Var;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        s3Var2 = s3Var;
                        int i21 = h0VarA0.M(s3Var2) ? 16384 : 8192;
                        i12 |= i21;
                    } else {
                        s3Var2 = s3Var;
                    }
                    i12 |= i21;
                } else {
                    s3Var2 = s3Var;
                }
                if ((196608 & i10) == 0) {
                    if ((i11 & 32) == 0) {
                        u3VarF = u3Var;
                        int i22 = h0VarA0.M(u3VarF) ? 131072 : 65536;
                        i12 |= i22;
                    } else {
                        u3VarF = u3Var;
                    }
                    i12 |= i22;
                } else {
                    u3VarF = u3Var;
                }
                i14 = i11 & 64;
                if (i14 != 0) {
                    i12 |= 1572864;
                } else {
                    if ((1572864 & i10) == 0) {
                        l1Var2 = l1Var;
                        i12 |= h0VarA0.M(l1Var2) ? 1048576 : 524288;
                    }
                    i15 = i11 & 128;
                    if (i15 == 0) {
                        i12 |= 12582912;
                    } else if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.M(g8Var) ? 8388608 : 4194304;
                    }
                    i16 = i11 & 256;
                    if (i16 == 0) {
                        i12 |= 100663296;
                    } else {
                        if ((i10 & 100663296) == 0) {
                            i17 = i16;
                            i12 |= h0VarA0.M(jVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if ((i11 & 512) == 0) {
                            if ((i10 & 805306368) == 0) {
                                i12 |= h0VarA0.t0(function3) ? 536870912 : 268435456;
                            }
                            if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                                h0VarA0.E();
                                g0Var3 = g0Var2;
                                z12 = z11;
                                j5Var3 = j5Var2;
                                h0Var2 = h0VarA0;
                                s3Var3 = s3Var2;
                                u3Var2 = u3VarF;
                                l1Var3 = l1Var2;
                                g8Var2 = g8Var;
                                jVar2 = jVar;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    androidx.compose.ui.g0 g0Var5 = i19 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    boolean z14 = i13 == 0 ? z11 : true;
                                    if ((i11 & 8) != 0) {
                                        i12 &= -7169;
                                        j5VarQ = t3.f27369a.q(h0VarA0, 6);
                                    } else {
                                        j5VarQ = j5Var2;
                                    }
                                    if ((i11 & 16) != 0) {
                                        i12 &= -57345;
                                        s3VarD = t3.f27369a.d(h0VarA0, 6);
                                    } else {
                                        s3VarD = s3Var2;
                                    }
                                    int i23 = i12;
                                    if ((i11 & 32) != 0) {
                                        u3VarF = t3.f27369a.f(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, n.c.f61245m, 31);
                                        i12 = i23 & (-458753);
                                    } else {
                                        i12 = i23;
                                    }
                                    if (i14 != 0) {
                                        l1Var2 = null;
                                    }
                                    androidx.compose.foundation.layout.g8 g8VarK = i15 != 0 ? t3.f27369a.k() : g8Var;
                                    l1Var4 = l1Var2;
                                    z13 = z14;
                                    j5Var4 = j5VarQ;
                                    if (i17 != 0) {
                                        s3Var4 = s3VarD;
                                        g0Var4 = g0Var5;
                                        jVar3 = null;
                                    } else {
                                        s3Var4 = s3VarD;
                                        jVar3 = jVar;
                                        g0Var4 = g0Var5;
                                    }
                                    g8Var3 = g8VarK;
                                    u3Var3 = u3VarF;
                                    i18 = -1943994298;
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
                                    g8Var3 = g8Var;
                                    jVar3 = jVar;
                                    z13 = z11;
                                    j5Var4 = j5Var2;
                                    s3Var4 = s3Var2;
                                    u3Var3 = u3VarF;
                                    l1Var4 = l1Var2;
                                    i18 = -1943994298;
                                    g0Var4 = g0Var2;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(i18, i12, -1, "androidx.compose.material3.ElevatedButton (Button.kt:215)");
                                }
                                g(function02, g0Var4, z13, j5Var4, s3Var4, u3Var3, l1Var4, g8Var3, jVar3, function3, h0VarA0, i12 & 2147483646, 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                h0Var2 = h0VarA0;
                                g0Var3 = g0Var4;
                                z12 = z13;
                                j5Var3 = j5Var4;
                                s3Var3 = s3Var4;
                                u3Var2 = u3Var3;
                                l1Var3 = l1Var4;
                                g8Var2 = g8Var3;
                                jVar2 = jVar3;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.y3
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return b4.k(function0, g0Var3, z12, j5Var3, s3Var3, u3Var2, l1Var3, g8Var2, jVar2, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 805306368;
                        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i17 = i16;
                    if ((i11 & 512) == 0) {
                    }
                    if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                l1Var2 = l1Var;
                i15 = i11 & 128;
                if (i15 == 0) {
                }
                i16 = i11 & 256;
                if (i16 == 0) {
                }
                i17 = i16;
                if ((i11 & 512) == 0) {
                }
                if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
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
            l1Var2 = l1Var;
            i15 = i11 & 128;
            if (i15 == 0) {
            }
            i16 = i11 & 256;
            if (i16 == 0) {
            }
            i17 = i16;
            if ((i11 & 512) == 0) {
            }
            if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
            }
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
        if ((i10 & 24576) == 0) {
        }
        if ((196608 & i10) == 0) {
        }
        i14 = i11 & 64;
        if (i14 != 0) {
        }
        l1Var2 = l1Var;
        i15 = i11 & 128;
        if (i15 == 0) {
        }
        i16 = i11 & 256;
        if (i16 == 0) {
        }
        i17 = i16;
        if ((i11 & 512) == 0) {
        }
        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(Function0 function0, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, s3 s3Var, u3 u3Var, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.interaction.j jVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        j(function0, g0Var, z10, j5Var, s3Var, u3Var, l1Var, g8Var, jVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:174:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f8  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m s3 s3Var, @qd.m u3 u3Var, @qd.m androidx.compose.foundation.l1 l1Var, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0<Unit> function02;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        androidx.compose.ui.graphics.j5 j5Var2;
        s3 s3Var2;
        u3 u3VarI;
        int i14;
        androidx.compose.foundation.l1 l1Var2;
        int i15;
        int i16;
        int i17;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final androidx.compose.ui.graphics.j5 j5Var3;
        androidx.compose.runtime.h0 h0Var2;
        final s3 s3Var3;
        final u3 u3Var2;
        final androidx.compose.foundation.l1 l1Var3;
        final androidx.compose.foundation.layout.g8 g8Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarR;
        s3 s3VarG;
        androidx.compose.foundation.l1 l1Var4;
        boolean z13;
        androidx.compose.ui.graphics.j5 j5Var4;
        s3 s3Var4;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.foundation.layout.g8 g8Var3;
        u3 u3Var3;
        int i18;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-102343472);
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
        int i19 = i11 & 2;
        if (i19 != 0) {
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
                        j5Var2 = j5Var;
                        int i20 = h0VarA0.M(j5Var2) ? 2048 : 1024;
                        i12 |= i20;
                    } else {
                        j5Var2 = j5Var;
                    }
                    i12 |= i20;
                } else {
                    j5Var2 = j5Var;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        s3Var2 = s3Var;
                        int i21 = h0VarA0.M(s3Var2) ? 16384 : 8192;
                        i12 |= i21;
                    } else {
                        s3Var2 = s3Var;
                    }
                    i12 |= i21;
                } else {
                    s3Var2 = s3Var;
                }
                if ((196608 & i10) == 0) {
                    if ((i11 & 32) == 0) {
                        u3VarI = u3Var;
                        int i22 = h0VarA0.M(u3VarI) ? 131072 : 65536;
                        i12 |= i22;
                    } else {
                        u3VarI = u3Var;
                    }
                    i12 |= i22;
                } else {
                    u3VarI = u3Var;
                }
                i14 = i11 & 64;
                if (i14 != 0) {
                    i12 |= 1572864;
                } else {
                    if ((1572864 & i10) == 0) {
                        l1Var2 = l1Var;
                        i12 |= h0VarA0.M(l1Var2) ? 1048576 : 524288;
                    }
                    i15 = i11 & 128;
                    if (i15 == 0) {
                        i12 |= 12582912;
                    } else if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.M(g8Var) ? 8388608 : 4194304;
                    }
                    i16 = i11 & 256;
                    if (i16 == 0) {
                        i12 |= 100663296;
                    } else {
                        if ((i10 & 100663296) == 0) {
                            i17 = i16;
                            i12 |= h0VarA0.M(jVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if ((i11 & 512) == 0) {
                            if ((i10 & 805306368) == 0) {
                                i12 |= h0VarA0.t0(function3) ? 536870912 : 268435456;
                            }
                            if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                                h0VarA0.E();
                                g0Var3 = g0Var2;
                                z12 = z11;
                                j5Var3 = j5Var2;
                                h0Var2 = h0VarA0;
                                s3Var3 = s3Var2;
                                u3Var2 = u3VarI;
                                l1Var3 = l1Var2;
                                g8Var2 = g8Var;
                                jVar2 = jVar;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    androidx.compose.ui.g0 g0Var5 = i19 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    boolean z14 = i13 == 0 ? z11 : true;
                                    if ((i11 & 8) != 0) {
                                        i12 &= -7169;
                                        j5VarR = t3.f27369a.r(h0VarA0, 6);
                                    } else {
                                        j5VarR = j5Var2;
                                    }
                                    if ((i11 & 16) != 0) {
                                        i12 &= -57345;
                                        s3VarG = t3.f27369a.g(h0VarA0, 6);
                                    } else {
                                        s3VarG = s3Var2;
                                    }
                                    int i23 = i12;
                                    if ((i11 & 32) != 0) {
                                        u3VarI = t3.f27369a.i(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, n.c.f61245m, 31);
                                        i12 = i23 & (-458753);
                                    } else {
                                        i12 = i23;
                                    }
                                    if (i14 != 0) {
                                        l1Var2 = null;
                                    }
                                    androidx.compose.foundation.layout.g8 g8VarK = i15 != 0 ? t3.f27369a.k() : g8Var;
                                    l1Var4 = l1Var2;
                                    z13 = z14;
                                    j5Var4 = j5VarR;
                                    if (i17 != 0) {
                                        s3Var4 = s3VarG;
                                        g0Var4 = g0Var5;
                                        jVar3 = null;
                                    } else {
                                        s3Var4 = s3VarG;
                                        jVar3 = jVar;
                                        g0Var4 = g0Var5;
                                    }
                                    g8Var3 = g8VarK;
                                    u3Var3 = u3VarI;
                                    i18 = -102343472;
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
                                    g8Var3 = g8Var;
                                    jVar3 = jVar;
                                    z13 = z11;
                                    j5Var4 = j5Var2;
                                    s3Var4 = s3Var2;
                                    u3Var3 = u3VarI;
                                    l1Var4 = l1Var2;
                                    i18 = -102343472;
                                    g0Var4 = g0Var2;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(i18, i12, -1, "androidx.compose.material3.FilledTonalButton (Button.kt:288)");
                                }
                                g(function02, g0Var4, z13, j5Var4, s3Var4, u3Var3, l1Var4, g8Var3, jVar3, function3, h0VarA0, i12 & 2147483646, 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                h0Var2 = h0VarA0;
                                g0Var3 = g0Var4;
                                z12 = z13;
                                j5Var3 = j5Var4;
                                s3Var3 = s3Var4;
                                u3Var2 = u3Var3;
                                l1Var3 = l1Var4;
                                g8Var2 = g8Var3;
                                jVar2 = jVar3;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.a4
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return b4.m(function0, g0Var3, z12, j5Var3, s3Var3, u3Var2, l1Var3, g8Var2, jVar2, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 805306368;
                        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i17 = i16;
                    if ((i11 & 512) == 0) {
                    }
                    if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                l1Var2 = l1Var;
                i15 = i11 & 128;
                if (i15 == 0) {
                }
                i16 = i11 & 256;
                if (i16 == 0) {
                }
                i17 = i16;
                if ((i11 & 512) == 0) {
                }
                if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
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
            l1Var2 = l1Var;
            i15 = i11 & 128;
            if (i15 == 0) {
            }
            i16 = i11 & 256;
            if (i16 == 0) {
            }
            i17 = i16;
            if ((i11 & 512) == 0) {
            }
            if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
            }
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
        if ((i10 & 24576) == 0) {
        }
        if ((196608 & i10) == 0) {
        }
        i14 = i11 & 64;
        if (i14 != 0) {
        }
        l1Var2 = l1Var;
        i15 = i11 & 128;
        if (i15 == 0) {
        }
        i16 = i11 & 256;
        if (i16 == 0) {
        }
        i17 = i16;
        if ((i11 & 512) == 0) {
        }
        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Function0 function0, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, s3 s3Var, u3 u3Var, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.interaction.j jVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        l(function0, g0Var, z10, j5Var, s3Var, u3Var, l1Var, g8Var, jVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f6  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m s3 s3Var, @qd.m u3 u3Var, @qd.m androidx.compose.foundation.l1 l1Var, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0<Unit> function02;
        int i12;
        int i13;
        boolean z11;
        androidx.compose.ui.graphics.j5 j5Var2;
        s3 s3Var2;
        int i14;
        u3 u3Var2;
        androidx.compose.foundation.l1 l1Var2;
        int i15;
        int i16;
        int i17;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        final boolean z12;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final s3 s3Var3;
        final u3 u3Var3;
        final androidx.compose.foundation.l1 l1Var3;
        final androidx.compose.foundation.layout.g8 g8Var2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarX;
        s3 s3VarD;
        androidx.compose.foundation.l1 l1VarC;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.ui.g0 g0Var3;
        s3 s3Var4;
        androidx.compose.foundation.l1 l1Var4;
        androidx.compose.ui.graphics.j5 j5Var4;
        boolean z13;
        androidx.compose.foundation.layout.g8 g8Var3;
        u3 u3Var4;
        int i18;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(399974542);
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
        int i19 = i11 & 2;
        if (i19 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.M(g0Var) ? 32 : 16;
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
                        j5Var2 = j5Var;
                        int i20 = h0VarA0.M(j5Var2) ? 2048 : 1024;
                        i12 |= i20;
                    } else {
                        j5Var2 = j5Var;
                    }
                    i12 |= i20;
                } else {
                    j5Var2 = j5Var;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        s3Var2 = s3Var;
                        int i21 = h0VarA0.M(s3Var2) ? 16384 : 8192;
                        i12 |= i21;
                    } else {
                        s3Var2 = s3Var;
                    }
                    i12 |= i21;
                } else {
                    s3Var2 = s3Var;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((196608 & i10) == 0) {
                        u3Var2 = u3Var;
                        i12 |= h0VarA0.M(u3Var2) ? 131072 : 65536;
                    }
                    if ((1572864 & i10) != 0) {
                        if ((i11 & 64) == 0) {
                            l1Var2 = l1Var;
                            int i22 = h0VarA0.M(l1Var2) ? 1048576 : 524288;
                            i12 |= i22;
                        } else {
                            l1Var2 = l1Var;
                        }
                        i12 |= i22;
                    } else {
                        l1Var2 = l1Var;
                    }
                    i15 = i11 & 128;
                    if (i15 == 0) {
                        i12 |= 12582912;
                    } else if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.M(g8Var) ? 8388608 : 4194304;
                    }
                    i16 = i11 & 256;
                    if (i16 == 0) {
                        i12 |= 100663296;
                    } else {
                        if ((i10 & 100663296) == 0) {
                            i17 = i16;
                            i12 |= h0VarA0.M(jVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if ((i11 & 512) == 0) {
                            if ((i10 & 805306368) == 0) {
                                i12 |= h0VarA0.t0(function3) ? 536870912 : 268435456;
                            }
                            if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                g0Var2 = g0Var;
                                jVar2 = jVar;
                                z12 = z11;
                                j5Var3 = j5Var2;
                                s3Var3 = s3Var2;
                                u3Var3 = u3Var2;
                                l1Var3 = l1Var2;
                                g8Var2 = g8Var;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    androidx.compose.ui.g0 g0Var4 = i19 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if ((i11 & 8) != 0) {
                                        j5VarX = t3.f27369a.x(h0VarA0, 6);
                                        i12 &= -7169;
                                    } else {
                                        j5VarX = j5Var2;
                                    }
                                    if ((i11 & 16) != 0) {
                                        s3VarD = t3.f27369a.D(h0VarA0, 6);
                                        i12 &= -57345;
                                    } else {
                                        s3VarD = s3Var2;
                                    }
                                    if (i14 != 0) {
                                        u3Var2 = null;
                                    }
                                    if ((i11 & 64) != 0) {
                                        l1VarC = t3.f27369a.C(z11, h0VarA0, ((i12 >> 6) & 14) | 48, 0);
                                        i12 &= -3670017;
                                    } else {
                                        l1VarC = l1Var2;
                                    }
                                    androidx.compose.foundation.layout.g8 g8VarK = i15 != 0 ? t3.f27369a.k() : g8Var;
                                    if (i17 != 0) {
                                        g0Var3 = g0Var4;
                                        s3Var4 = s3VarD;
                                        l1Var4 = l1VarC;
                                        j5Var4 = j5VarX;
                                        z13 = z11;
                                        jVar3 = null;
                                    } else {
                                        jVar3 = jVar;
                                        g0Var3 = g0Var4;
                                        s3Var4 = s3VarD;
                                        l1Var4 = l1VarC;
                                        j5Var4 = j5VarX;
                                        z13 = z11;
                                    }
                                    g8Var3 = g8VarK;
                                    u3Var4 = u3Var2;
                                    i18 = 399974542;
                                } else {
                                    h0VarA0.E();
                                    if ((i11 & 8) != 0) {
                                        i12 &= -7169;
                                    }
                                    if ((i11 & 16) != 0) {
                                        i12 &= -57345;
                                    }
                                    if ((i11 & 64) != 0) {
                                        i12 &= -3670017;
                                    }
                                    g8Var3 = g8Var;
                                    jVar3 = jVar;
                                    z13 = z11;
                                    j5Var4 = j5Var2;
                                    s3Var4 = s3Var2;
                                    u3Var4 = u3Var2;
                                    l1Var4 = l1Var2;
                                    i18 = 399974542;
                                    g0Var3 = g0Var;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(i18, i12, -1, "androidx.compose.material3.OutlinedButton (Button.kt:360)");
                                }
                                h0Var2 = h0VarA0;
                                g(function02, g0Var3, z13, j5Var4, s3Var4, u3Var4, l1Var4, g8Var3, jVar3, function3, h0Var2, i12 & 2147483646, 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var2 = g0Var3;
                                z12 = z13;
                                j5Var3 = j5Var4;
                                s3Var3 = s3Var4;
                                u3Var3 = u3Var4;
                                l1Var3 = l1Var4;
                                g8Var2 = g8Var3;
                                jVar2 = jVar3;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.v3
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return b4.o(function0, g0Var2, z12, j5Var3, s3Var3, u3Var3, l1Var3, g8Var2, jVar2, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 805306368;
                        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i17 = i16;
                    if ((i11 & 512) == 0) {
                    }
                    if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                u3Var2 = u3Var;
                if ((1572864 & i10) != 0) {
                }
                i15 = i11 & 128;
                if (i15 == 0) {
                }
                i16 = i11 & 256;
                if (i16 == 0) {
                }
                i17 = i16;
                if ((i11 & 512) == 0) {
                }
                if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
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
            u3Var2 = u3Var;
            if ((1572864 & i10) != 0) {
            }
            i15 = i11 & 128;
            if (i15 == 0) {
            }
            i16 = i11 & 256;
            if (i16 == 0) {
            }
            i17 = i16;
            if ((i11 & 512) == 0) {
            }
            if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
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
        u3Var2 = u3Var;
        if ((1572864 & i10) != 0) {
        }
        i15 = i11 & 128;
        if (i15 == 0) {
        }
        i16 = i11 & 256;
        if (i16 == 0) {
        }
        i17 = i16;
        if ((i11 & 512) == 0) {
        }
        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(Function0 function0, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, s3 s3Var, u3 u3Var, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.interaction.j jVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        n(function0, g0Var, z10, j5Var, s3Var, u3Var, l1Var, g8Var, jVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fa  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void p(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m s3 s3Var, @qd.m u3 u3Var, @qd.m androidx.compose.foundation.l1 l1Var, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0<Unit> function02;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        androidx.compose.ui.graphics.j5 j5VarB;
        s3 s3VarF;
        int i14;
        u3 u3Var2;
        int i15;
        androidx.compose.foundation.l1 l1Var2;
        int i16;
        int i17;
        int i18;
        int i19;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final s3 s3Var2;
        final u3 u3Var3;
        final androidx.compose.foundation.l1 l1Var3;
        final androidx.compose.foundation.layout.g8 g8Var2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.l1 l1Var4;
        boolean z13;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.foundation.layout.g8 g8Var3;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.ui.graphics.j5 j5Var3;
        s3 s3Var3;
        u3 u3Var4;
        int i20;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1061374109);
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
        int i21 = i11 & 2;
        if (i21 != 0) {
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
                        j5VarB = j5Var;
                        int i22 = h0VarA0.M(j5VarB) ? 2048 : 1024;
                        i12 |= i22;
                    } else {
                        j5VarB = j5Var;
                    }
                    i12 |= i22;
                } else {
                    j5VarB = j5Var;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        s3VarF = s3Var;
                        int i23 = h0VarA0.M(s3VarF) ? 16384 : 8192;
                        i12 |= i23;
                    } else {
                        s3VarF = s3Var;
                    }
                    i12 |= i23;
                } else {
                    s3VarF = s3Var;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((196608 & i10) == 0) {
                        u3Var2 = u3Var;
                        i12 |= h0VarA0.M(u3Var2) ? 131072 : 65536;
                    }
                    i15 = i11 & 64;
                    if (i15 == 0) {
                        i12 |= 1572864;
                    } else {
                        if ((1572864 & i10) == 0) {
                            l1Var2 = l1Var;
                            i12 |= h0VarA0.M(l1Var2) ? 1048576 : 524288;
                        }
                        i16 = i11 & 128;
                        if (i16 != 0) {
                            i12 |= 12582912;
                        } else {
                            if ((i10 & 12582912) == 0) {
                                i17 = i16;
                                i12 |= h0VarA0.M(g8Var) ? 8388608 : 4194304;
                            }
                            i18 = i11 & 256;
                            if (i18 == 0) {
                                i12 |= 100663296;
                            } else {
                                if ((i10 & 100663296) == 0) {
                                    i19 = i18;
                                    i12 |= h0VarA0.M(jVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                                }
                                if ((i11 & 512) == 0) {
                                    if ((i10 & 805306368) == 0) {
                                        i12 |= h0VarA0.t0(function3) ? 536870912 : 268435456;
                                    }
                                    if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                                        h0Var2 = h0VarA0;
                                        h0Var2.E();
                                        jVar2 = jVar;
                                        g0Var3 = g0Var2;
                                        z12 = z11;
                                        j5Var2 = j5VarB;
                                        s3Var2 = s3VarF;
                                        u3Var3 = u3Var2;
                                        l1Var3 = l1Var2;
                                        g8Var2 = g8Var;
                                    } else {
                                        h0VarA0.u0();
                                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                                            if (i21 != 0) {
                                                g0Var2 = androidx.compose.ui.g0.O;
                                            }
                                            boolean z14 = i13 == 0 ? z11 : true;
                                            if ((i11 & 8) != 0) {
                                                i12 &= -7169;
                                                j5VarB = t3.f27369a.B(h0VarA0, 6);
                                            }
                                            if ((i11 & 16) != 0) {
                                                i12 &= -57345;
                                                s3VarF = t3.f27369a.F(h0VarA0, 6);
                                            }
                                            if (i14 != 0) {
                                                u3Var2 = null;
                                            }
                                            if (i15 != 0) {
                                                l1Var2 = null;
                                            }
                                            androidx.compose.foundation.layout.g8 g8VarZ = i17 != 0 ? t3.f27369a.z() : g8Var;
                                            if (i19 != 0) {
                                                boolean z15 = z14;
                                                l1Var4 = l1Var2;
                                                z13 = z15;
                                                jVar3 = null;
                                            } else {
                                                boolean z16 = z14;
                                                l1Var4 = l1Var2;
                                                z13 = z16;
                                                jVar3 = jVar;
                                            }
                                            g8Var3 = g8VarZ;
                                            g0Var4 = g0Var2;
                                            j5Var3 = j5VarB;
                                            s3Var3 = s3VarF;
                                            u3Var4 = u3Var2;
                                            i20 = -1061374109;
                                        } else {
                                            h0VarA0.E();
                                            if ((i11 & 8) != 0) {
                                                i12 &= -7169;
                                            }
                                            if ((i11 & 16) != 0) {
                                                i12 &= -57345;
                                            }
                                            g8Var3 = g8Var;
                                            jVar3 = jVar;
                                            g0Var4 = g0Var2;
                                            j5Var3 = j5VarB;
                                            s3Var3 = s3VarF;
                                            u3Var4 = u3Var2;
                                            l1Var4 = l1Var2;
                                            i20 = -1061374109;
                                            z13 = z11;
                                        }
                                        h0VarA0.i0();
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.Q(i20, i12, -1, "androidx.compose.material3.TextButton (Button.kt:429)");
                                        }
                                        h0Var2 = h0VarA0;
                                        g(function02, g0Var4, z13, j5Var3, s3Var3, u3Var4, l1Var4, g8Var3, jVar3, function3, h0Var2, i12 & 2147483646, 0);
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.P();
                                        }
                                        g0Var3 = g0Var4;
                                        z12 = z13;
                                        j5Var2 = j5Var3;
                                        s3Var2 = s3Var3;
                                        u3Var3 = u3Var4;
                                        l1Var3 = l1Var4;
                                        g8Var2 = g8Var3;
                                        jVar2 = jVar3;
                                    }
                                    o7VarC0 = h0Var2.c0();
                                    if (o7VarC0 == null) {
                                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.z3
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) {
                                                return b4.q(function0, g0Var3, z12, j5Var2, s3Var2, u3Var3, l1Var3, g8Var2, jVar2, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                i12 |= 805306368;
                                if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 == null) {
                                }
                            }
                            i19 = i18;
                            if ((i11 & 512) == 0) {
                            }
                            if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                            }
                        }
                        i17 = i16;
                        i18 = i11 & 256;
                        if (i18 == 0) {
                        }
                        i19 = i18;
                        if ((i11 & 512) == 0) {
                        }
                        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    l1Var2 = l1Var;
                    i16 = i11 & 128;
                    if (i16 != 0) {
                    }
                    i17 = i16;
                    i18 = i11 & 256;
                    if (i18 == 0) {
                    }
                    i19 = i18;
                    if ((i11 & 512) == 0) {
                    }
                    if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                u3Var2 = u3Var;
                i15 = i11 & 64;
                if (i15 == 0) {
                }
                l1Var2 = l1Var;
                i16 = i11 & 128;
                if (i16 != 0) {
                }
                i17 = i16;
                i18 = i11 & 256;
                if (i18 == 0) {
                }
                i19 = i18;
                if ((i11 & 512) == 0) {
                }
                if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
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
            u3Var2 = u3Var;
            i15 = i11 & 64;
            if (i15 == 0) {
            }
            l1Var2 = l1Var;
            i16 = i11 & 128;
            if (i16 != 0) {
            }
            i17 = i16;
            i18 = i11 & 256;
            if (i18 == 0) {
            }
            i19 = i18;
            if ((i11 & 512) == 0) {
            }
            if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
            }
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
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        u3Var2 = u3Var;
        i15 = i11 & 64;
        if (i15 == 0) {
        }
        l1Var2 = l1Var;
        i16 = i11 & 128;
        if (i16 != 0) {
        }
        i17 = i16;
        i18 = i11 & 256;
        if (i18 == 0) {
        }
        i19 = i18;
        if ((i11 & 512) == 0) {
        }
        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Function0 function0, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, s3 s3Var, u3 u3Var, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.interaction.j jVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        p(function0, g0Var, z10, j5Var, s3Var, u3Var, l1Var, g8Var, jVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}