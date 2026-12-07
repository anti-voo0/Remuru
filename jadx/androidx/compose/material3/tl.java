package androidx.compose.material3;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.runtime.h0;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.profileinstaller.n;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ModalBottomSheet.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a¶\u0001\u0010\u001a\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\u0015\b\u0002\u0010\u0011\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u001c\u0010\u0019\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001aT\u0010 \u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001c2\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0010H\u0001¢\u0006\u0004\b \u0010!\u001a\u0013\u0010$\u001a\u00020#*\u00020\"H\u0000¢\u0006\u0004\b$\u0010%\u001a\u0013\u0010&\u001a\u00020#*\u00020\u000bH\u0000¢\u0006\u0004\b&\u0010'¨\u0006)²\u0006\u0017\u0010(\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00108\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/material3/sx;", "sheetState", "Landroidx/compose/ui/unit/i;", "sheetMaxWidth", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/h2;", "containerColor", "contentColor", "tonalElevation", "scrimColor", "Landroidx/compose/runtime/q;", "dragHandle", "Landroidx/compose/foundation/layout/qa;", "windowInsets", "Landroidx/compose/material3/nl;", "properties", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s0;", "Lkotlin/ExtensionFunctionType;", "content", "f", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V", "Landroidx/compose/animation/core/c;", "", "Landroidx/compose/animation/core/r;", "predictiveBackProgress", "g", "(Lkotlin/jvm/functions/Function0;JLandroidx/compose/material3/nl;Landroidx/compose/animation/core/c;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroid/view/View;", "", "p", "(Landroid/view/View;)Z", "o", "(J)Z", "currentContent", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModalBottomSheet.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheet_androidKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,655:1\n113#2:656\n75#3:657\n75#3:658\n75#3:659\n1282#4,6:660\n1282#4,3:673\n1285#4,3:677\n1282#4,6:680\n1282#4,6:686\n1282#4,6:692\n607#5:666\n604#5,6:667\n605#6:676\n85#7:698\n66#8,5:699\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheet_androidKt\n*L\n337#1:656\n371#1:657\n372#1:658\n373#1:659\n376#1:660,6\n377#1:673,3\n377#1:677,3\n379#1:680,6\n398#1:686,6\n407#1:692,6\n377#1:666\n377#1:667,6\n377#1:676\n375#1:698\n401#1:699,5\n*E\n"})
public final class tl {

    /* JADX INFO: compiled from: ModalBottomSheet.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, androidx.compose.foundation.layout.qa> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.qa f27619a;

        a(androidx.compose.foundation.layout.qa qaVar) {
            this.f27619a = qaVar;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final androidx.compose.foundation.layout.qa d(androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(-677688734);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-677688734, i10, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.android.kt:354)");
            }
            androidx.compose.foundation.layout.qa qaVar = this.f27619a;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return qaVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ androidx.compose.foundation.layout.qa invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: ModalBottomSheet.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nModalBottomSheet.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheet_androidKt$ModalBottomSheetDialog$dialog$1$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,655:1\n1282#2,6:656\n70#3:662\n67#3,9:663\n77#3:702\n79#4,6:672\n86#4,3:687\n89#4,2:696\n93#4:701\n347#5,9:678\n356#5,3:698\n4206#6,6:690\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheet_androidKt$ModalBottomSheetDialog$dialog$1$1$1\n*L\n393#1:656,6\n393#1:662\n393#1:663,9\n393#1:702\n393#1:672,6\n393#1:687,3\n393#1:696,2\n393#1:701\n393#1:678,9\n393#1:698,3\n393#1:690,6\n*E\n"})
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<Function2<androidx.compose.runtime.h0, Integer, Unit>> f27620a;

        /* JADX WARN: Multi-variable type inference failed */
        b(androidx.compose.runtime.d9<? extends Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>> d9Var) {
            this.f27620a = d9Var;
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
                androidx.compose.runtime.j0.Q(-1051373467, i10, -1, "androidx.compose.material3.ModalBottomSheetDialog.<anonymous>.<anonymous>.<anonymous> (ModalBottomSheet.android.kt:392)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new ul();
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(aVar, false, (Function1) objR0, 1, null);
            androidx.compose.runtime.d9<Function2<androidx.compose.runtime.h0, Integer, Unit>> d9Var = this.f27620a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarF);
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
            if (androidx.compose.foundation.r0.a(0, d9Var.getValue(), h0Var)) {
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
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheet_androidKt\n*L\n1#1,69:1\n402#2,3:70\n*E\n"})
    public static final class c implements androidx.compose.runtime.r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kk f27621a;

        public c(kk kkVar) {
            this.f27621a = kkVar;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f27621a.dismiss();
            this.f27621a.q();
        }
    }

    public static UUID a() {
        return UUID.randomUUID();
    }

    public static Unit c(kk kkVar, Function0 function0, nl nlVar, long j10, androidx.compose.ui.unit.x xVar) {
        kkVar.u(function0, nlVar, j10, xVar);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0113  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @af
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use constructor with contentWindowInsets parameter.", replaceWith = @ReplaceWith(expression = "ModalBottomSheet(onDismissRequest,modifier,sheetState,sheetMaxWidth,shape,containerColor,contentColor,tonalElevation,scrimColor,dragHandle,{ windowInsets },properties,content,)", imports = {}))
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(final Function0 function0, androidx.compose.ui.g0 g0Var, sx sxVar, float f10, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f11, long j12, Function2 function2, androidx.compose.foundation.layout.qa qaVar, nl nlVar, final Function3 function3, androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        sx sxVarW;
        int i14;
        androidx.compose.ui.graphics.j5 j5VarH;
        long j13;
        long jG;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        androidx.compose.runtime.h0 h0Var2;
        final float f12;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final long j14;
        final androidx.compose.ui.g0 g0Var3;
        final sx sxVar2;
        final long j15;
        final float f13;
        final long j16;
        final Function2 function22;
        final androidx.compose.foundation.layout.qa qaVar2;
        final nl nlVar2;
        androidx.compose.runtime.o7 o7VarC0;
        long jF;
        long jK;
        androidx.compose.foundation.layout.qa qaVarO;
        nl nlVarA;
        androidx.compose.ui.graphics.j5 j5Var3;
        float f14;
        char c10;
        float f15;
        androidx.compose.ui.g0 g0Var4;
        long j17;
        Function2 function23;
        sx sxVar3;
        long j18;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1342054200);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        int i22 = i12 & 2;
        if (i22 != 0) {
            i13 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i12 & 4) == 0) {
                    sxVarW = sxVar;
                    int i23 = h0VarA0.M(sxVarW) ? 256 : 128;
                    i13 |= i23;
                } else {
                    sxVarW = sxVar;
                }
                i13 |= i23;
            } else {
                sxVarW = sxVar;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    i13 |= h0VarA0.R(f10) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i12 & 16) == 0) {
                        j5VarH = j5Var;
                        int i24 = h0VarA0.M(j5VarH) ? 16384 : 8192;
                        i13 |= i24;
                    } else {
                        j5VarH = j5Var;
                    }
                    i13 |= i24;
                } else {
                    j5VarH = j5Var;
                }
                if ((i10 & n.c.f61245m) == 0) {
                    j13 = j10;
                    i13 |= ((i12 & 32) == 0 && h0VarA0.U(j13)) ? 131072 : 65536;
                } else {
                    j13 = j10;
                }
                if ((i10 & 1572864) == 0) {
                    jG = j11;
                    i13 |= ((i12 & 64) == 0 && h0VarA0.U(jG)) ? 1048576 : 524288;
                } else {
                    jG = j11;
                }
                i15 = i12 & 128;
                if (i15 != 0) {
                    i13 |= 12582912;
                } else if ((i10 & 12582912) == 0) {
                    i13 |= h0VarA0.R(f11) ? 8388608 : 4194304;
                }
                if ((i10 & 100663296) == 0) {
                    i13 |= ((i12 & 256) == 0 && h0VarA0.U(j12)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                }
                i16 = i12 & 512;
                if (i16 != 0) {
                    i13 |= 805306368;
                } else {
                    if ((i10 & 805306368) == 0) {
                        i17 = i16;
                        i13 |= h0VarA0.t0(function2) ? 536870912 : 268435456;
                    }
                    if ((i11 & 6) != 0) {
                        i18 = i11 | (((i12 & 1024) == 0 && h0VarA0.M(qaVar)) ? 4 : 2);
                    } else {
                        i18 = i11;
                    }
                    i19 = i12 & 2048;
                    if (i19 == 0) {
                        i18 |= 48;
                        i20 = i19;
                    } else if ((i11 & 48) == 0) {
                        i20 = i19;
                        i18 |= h0VarA0.M(nlVar) ? 32 : 16;
                    } else {
                        i20 = i19;
                    }
                    i21 = i18;
                    if ((i12 & 4096) != 0) {
                        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                            i21 |= h0VarA0.t0(function3) ? 256 : 128;
                        }
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & org.objectweb.asm.w.H2) == 146) ? false : true, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                if (i22 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if ((i12 & 4) != 0) {
                                    i13 &= -897;
                                    sxVarW = el.W(false, null, h0VarA0, 0, 3);
                                }
                                float fL = i14 != 0 ? y2.f29020a.l() : f10;
                                if ((i12 & 16) != 0) {
                                    j5VarH = y2.f29020a.h(h0VarA0, 6);
                                    i13 &= -57345;
                                }
                                if ((i12 & 32) != 0) {
                                    jF = y2.f29020a.f(h0VarA0, 6);
                                    i13 &= -458753;
                                } else {
                                    jF = j13;
                                }
                                if ((i12 & 64) != 0) {
                                    jG = r6.g(jF, h0VarA0, (i13 >> 15) & 14);
                                    i13 &= -3670017;
                                }
                                float f16 = i15 != 0 ? 0 : f11;
                                if ((i12 & 256) != 0) {
                                    jK = y2.f29020a.k(h0VarA0, 6);
                                    i13 &= -234881025;
                                } else {
                                    jK = j12;
                                }
                                Function2 function2A = i17 != 0 ? w6.f28390a.a() : function2;
                                if ((i12 & 1024) != 0) {
                                    qaVarO = y2.f29020a.o(h0VarA0, 6);
                                    i21 &= -15;
                                } else {
                                    qaVarO = qaVar;
                                }
                                nlVarA = i20 != 0 ? gk.f22241a.a() : nlVar;
                                j13 = jF;
                                j5Var3 = j5VarH;
                                f14 = fL;
                                c10 = 3;
                                long j19 = jG;
                                f15 = f16;
                                g0Var4 = g0Var2;
                                j17 = jK;
                                function23 = function2A;
                                sxVar3 = sxVarW;
                                j18 = j19;
                            } else {
                                h0VarA0.E();
                                if ((i12 & 4) != 0) {
                                    i13 &= -897;
                                }
                                if ((i12 & 16) != 0) {
                                    i13 &= -57345;
                                }
                                if ((i12 & 32) != 0) {
                                    i13 &= -458753;
                                }
                                if ((i12 & 64) != 0) {
                                    i13 &= -3670017;
                                }
                                if ((i12 & 256) != 0) {
                                    i13 &= -234881025;
                                }
                                if ((i12 & 1024) != 0) {
                                    i21 &= -15;
                                }
                                function23 = function2;
                                nlVarA = nlVar;
                                c10 = 3;
                                j5Var3 = j5VarH;
                                g0Var4 = g0Var2;
                                sxVar3 = sxVarW;
                                j18 = jG;
                                f14 = f10;
                                f15 = f11;
                                j17 = j12;
                                qaVarO = qaVar;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1342054200, i13, i21, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.android.kt:343)");
                            }
                            int i25 = i13 << 3;
                            int i26 = i21 << 3;
                            h0Var2 = h0VarA0;
                            el.t(function0, g0Var4, sxVar3, f14, false, j5Var3, j13, j18, f15, j17, function23, new a(qaVarO), nlVarA, function3, h0Var2, (i13 & 8190) | (i25 & org.objectweb.asm.w.f117652d) | (i25 & 3670016) | (i25 & 29360128) | (i25 & 234881024) | (i25 & androidx.media3.common.z.J), ((i13 >> 27) & 14) | (i26 & 896) | (i26 & 7168), 16);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var4;
                            f12 = f14;
                            j5Var2 = j5Var3;
                            j15 = j18;
                            function22 = function23;
                            float f17 = f15;
                            qaVar2 = qaVarO;
                            sxVar2 = sxVar3;
                            j14 = j13;
                            f13 = f17;
                            j16 = j17;
                            nlVar2 = nlVarA;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            f12 = f10;
                            j5Var2 = j5VarH;
                            j14 = j13;
                            g0Var3 = g0Var2;
                            sxVar2 = sxVarW;
                            j15 = jG;
                            f13 = f11;
                            j16 = j12;
                            function22 = function2;
                            qaVar2 = qaVar;
                            nlVar2 = nlVar;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.sl
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return tl.m(function0, g0Var3, sxVar2, f12, j5Var2, j14, j15, f13, j16, function22, qaVar2, nlVar2, function3, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i21 |= androidx.media3.exoplayer.i5.R0;
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & org.objectweb.asm.w.H2) == 146) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i17 = i16;
                if ((i11 & 6) != 0) {
                }
                i19 = i12 & 2048;
                if (i19 == 0) {
                }
                i21 = i18;
                if ((i12 & 4096) != 0) {
                }
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & org.objectweb.asm.w.H2) == 146) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            if ((i10 & 24576) == 0) {
            }
            if ((i10 & n.c.f61245m) == 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            i15 = i12 & 128;
            if (i15 != 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            i16 = i12 & 512;
            if (i16 != 0) {
            }
            i17 = i16;
            if ((i11 & 6) != 0) {
            }
            i19 = i12 & 2048;
            if (i19 == 0) {
            }
            i21 = i18;
            if ((i12 & 4096) != 0) {
            }
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & org.objectweb.asm.w.H2) == 146) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        if ((i10 & n.c.f61245m) == 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        i15 = i12 & 128;
        if (i15 != 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        i16 = i12 & 512;
        if (i16 != 0) {
        }
        i17 = i16;
        if ((i11 & 6) != 0) {
        }
        i19 = i12 & 2048;
        if (i19 == 0) {
        }
        i21 = i18;
        if ((i12 & 4096) != 0) {
        }
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & org.objectweb.asm.w.H2) == 146) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void g(@qd.l final Function0<Unit> function0, final long j10, @qd.l final nl nlVar, @qd.l final androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        Function0<Unit> function02;
        int i11;
        nl nlVar2;
        int i12;
        final androidx.compose.ui.unit.x xVar;
        boolean z10;
        Object obj;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(766784632);
        if ((i10 & 6) == 0) {
            function02 = function0;
            i11 = (h0VarA0.t0(function02) ? 4 : 2) | i10;
        } else {
            function02 = function0;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.U(j10) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            nlVar2 = nlVar;
            i11 |= h0VarA0.M(nlVar2) ? 256 : 128;
        } else {
            nlVar2 = nlVar;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? h0VarA0.M(cVar) : h0VarA0.t0(cVar) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.t0(function2) ? 16384 : 8192;
        }
        if (h0VarA0.r((i11 & 9363) != 9362, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(766784632, i11, -1, "androidx.compose.material3.ModalBottomSheetDialog (ModalBottomSheet.android.kt:369)");
            }
            View view = (View) h0VarA0.f0(AndroidCompositionLocals_androidKt.i());
            androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
            androidx.compose.ui.unit.x xVar2 = (androidx.compose.ui.unit.x) h0VarA0.f0(androidx.compose.ui.platform.o1.u());
            androidx.compose.runtime.m0 m0VarY = androidx.compose.runtime.a0.y(h0VarA0, 0);
            androidx.compose.runtime.d9 d9VarW = androidx.compose.runtime.t8.w(function2, h0VarA0, (i11 >> 12) & 14);
            Object[] objArr = new Object[0];
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = new ol();
                h0VarA0.h0(objR0);
            }
            UUID uuid = (UUID) androidx.compose.runtime.saveable.j.m(objArr, (Function0) objR0, h0VarA0, 48);
            Object objR02 = h0VarA0.r0();
            if (objR02 == aVar.a()) {
                objR02 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                h0VarA0.h0(objR02);
            }
            kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR02;
            boolean zM = h0VarA0.M(view) | h0VarA0.M(eVar);
            Object objR03 = h0VarA0.r0();
            if (zM || objR03 == aVar.a()) {
                i12 = i11;
                kk kkVar = new kk(function02, nlVar2, j10, view, xVar2, eVar, uuid, cVar, r0Var, null);
                xVar = xVar2;
                b bVar = new b(d9VarW);
                z10 = true;
                kkVar.r(m0VarY, new androidx.compose.runtime.internal.z(-1051373467, true, bVar));
                h0VarA0.h0(kkVar);
                obj = kkVar;
            } else {
                i12 = i11;
                xVar = xVar2;
                z10 = true;
                obj = objR03;
            }
            final kk kkVar2 = (kk) obj;
            boolean zT0 = h0VarA0.t0(kkVar2);
            Object objR04 = h0VarA0.r0();
            if (zT0 || objR04 == aVar.a()) {
                objR04 = new Function1() { // from class: androidx.compose.material3.pl
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return tl.l(kkVar2, (androidx.compose.runtime.s1) obj2);
                    }
                };
                h0VarA0.h0(objR04);
            }
            androidx.compose.runtime.y1.d(kkVar2, (Function1) objR04, h0VarA0, 0);
            int i13 = i12;
            boolean zT02 = h0VarA0.t0(kkVar2) | ((i13 & 14) == 4 ? z10 : false) | ((i13 & 896) == 256 ? z10 : false) | ((i13 & org.objectweb.asm.w.Y1) == 32 ? z10 : false) | h0VarA0.T(xVar.ordinal());
            Object objR05 = h0VarA0.r0();
            if (zT02 || objR05 == aVar.a()) {
                Function0 function03 = new Function0() { // from class: androidx.compose.material3.ql
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        kkVar2.u(function0, nlVar, j10, xVar);
                        return Unit.f107790a;
                    }
                };
                h0VarA0.h0(function03);
                objR05 = function03;
            }
            androidx.compose.runtime.y1.m((Function0) objR05, h0VarA0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.rl
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return tl.j(function0, j10, nlVar, cVar, function2, i10, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final Function2<androidx.compose.runtime.h0, Integer, Unit> h(androidx.compose.runtime.d9<? extends Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>> d9Var) {
        return (Function2) d9Var.getValue();
    }

    private static final Unit i(kk kkVar, Function0 function0, nl nlVar, long j10, androidx.compose.ui.unit.x xVar) {
        kkVar.u(function0, nlVar, j10, xVar);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Function0 function0, long j10, nl nlVar, androidx.compose.animation.core.c cVar, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        g(function0, j10, nlVar, cVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private static final UUID k() {
        return UUID.randomUUID();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.r1 l(kk kkVar, androidx.compose.runtime.s1 s1Var) {
        kkVar.show();
        return new c(kkVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Function0 function0, androidx.compose.ui.g0 g0Var, sx sxVar, float f10, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f11, long j12, Function2 function2, androidx.compose.foundation.layout.qa qaVar, nl nlVar, Function3 function3, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        f(function0, g0Var, sxVar, f10, j5Var, j10, j11, f11, j12, function2, qaVar, nlVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    public static final Function2 n(androidx.compose.runtime.d9 d9Var) {
        return (Function2) d9Var.getValue();
    }

    public static final boolean o(long j10) {
        androidx.compose.ui.graphics.h2.f32494b.getClass();
        return !ULong.o(j10, androidx.compose.ui.graphics.h2.f32506n) && ((double) androidx.compose.ui.graphics.j2.r(j10)) <= 0.5d;
    }

    public static final boolean p(@qd.l View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}