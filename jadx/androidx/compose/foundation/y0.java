package androidx.compose.foundation;

import androidx.compose.runtime.o7;
import androidx.profileinstaller.n;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: BasicTooltip.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u001ac\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\u0011\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/window/v;", "positionProvider", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "tooltip", "Landroidx/compose/foundation/u0;", "state", "Landroidx/compose/ui/g0;", "modifier", "", "focusable", "enableUserInput", "content", "b", "(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/u0;Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class y0 {
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 2952, key = -1368136524, startOffset = 2415)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @w2
    @JvmName(name = "BasicTooltipBox")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility.")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void b(final androidx.compose.ui.window.v vVar, final Function2 function2, final u0 u0Var, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, final Function2 function22, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        final androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z12;
        int i14;
        androidx.compose.runtime.h0 h0Var2;
        final boolean z13;
        final boolean z14;
        o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1368136524);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(vVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.M(u0Var) ? 256 : 128;
        }
        int i15 = i11 & 8;
        if (i15 != 0) {
            i12 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
            }
            i13 = i11 & 16;
            if (i13 == 0) {
                i12 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    z12 = z10;
                    i12 |= h0VarA0.P(z12) ? 16384 : 8192;
                }
                i14 = i11 & 32;
                if (i14 == 0) {
                    if ((196608 & i10) == 0) {
                        i12 |= h0VarA0.P(z11) ? 131072 : 65536;
                    }
                    if ((1572864 & i10) == 0) {
                        i12 |= h0VarA0.t0(function22) ? 1048576 : 524288;
                    }
                    if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        z13 = z12;
                        z14 = z11;
                    } else {
                        androidx.compose.ui.g0 g0Var3 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        boolean z15 = i13 != 0 ? true : z12;
                        boolean z16 = i14 != 0 ? true : z11;
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-1368136524, i12, -1, "androidx.compose.foundation.BasicTooltipBoxAndroid (BasicTooltip.android.kt:61)");
                        }
                        h0Var2 = h0VarA0;
                        t0.m(vVar, function2, u0Var, g0Var3, z15, z16, false, function22, h0Var2, (524286 & i12) | ((i12 << 3) & 29360128), 64);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var2 = g0Var3;
                        z13 = z15;
                        z14 = z16;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.x0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return y0.c(vVar, function2, u0Var, g0Var2, z13, z14, function22, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= n.c.f61245m;
                if ((1572864 & i10) == 0) {
                }
                if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z12 = z10;
            i14 = i11 & 32;
            if (i14 == 0) {
            }
            if ((1572864 & i10) == 0) {
            }
            if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 16;
        if (i13 == 0) {
        }
        z12 = z10;
        i14 = i11 & 32;
        if (i14 == 0) {
        }
        if ((1572864 & i10) == 0) {
        }
        if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(androidx.compose.ui.window.v vVar, Function2 function2, u0 u0Var, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, Function2 function22, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        b(vVar, function2, u0Var, g0Var, z10, z11, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}