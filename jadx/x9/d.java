package x9;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.compose.foundation.shape.n;
import androidx.compose.foundation.shape.o;
import androidx.compose.material3.bx;
import androidx.compose.material3.o6;
import androidx.compose.material3.r6;
import androidx.compose.material3.wj;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q;
import androidx.compose.runtime.r;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.j2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import com.sand.airdroidkid.common.extension.g;
import com.sand.airdroidkid.common.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\\\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\"\u0017\u0010\u0015\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/compose/material3/o6;", "f", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;", "Landroidx/compose/material3/bx;", "customShapes", "Landroidx/compose/ui/graphics/h2;", "statusBarColor", "", "isStatusBarLight", "navigationBarColor", "isNavigationBarLight", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "c", "(Landroidx/compose/material3/bx;Landroidx/compose/ui/graphics/h2;Ljava/lang/Boolean;Landroidx/compose/ui/graphics/h2;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "a", "Landroidx/compose/material3/bx;", "g", "()Landroidx/compose/material3/bx;", "shapes", "common_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Theme.kt\ncom/sand/airdroidkid/common/ui/theme/ThemeKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,101:1\n75#2:102\n1047#3,6:103\n118#4:109\n118#4:110\n118#4:111\n118#4:112\n118#4:113\n*S KotlinDebug\n*F\n+ 1 Theme.kt\ncom/sand/airdroidkid/common/ui/theme/ThemeKt\n*L\n71#1:102\n73#1:103,6\n22#1:109\n23#1:110\n24#1:111\n25#1:112\n26#1:113\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private static final bx f119709a;

    static {
        n nVarH = o.h(30);
        n nVarH2 = o.h(24);
        f119709a = new bx(o.h(4), o.h(10), o.h(16), nVarH2, nVarH);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ca  */
    @k0(endOffset = 4009, key = 1942137194, startOffset = 2717)
    @r(scheme = "[0[0]]")
    @q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(@m bx bxVar, @m h2 h2Var, @m Boolean bool, @m h2 h2Var2, @m Boolean bool2, @l final Function2<? super h0, ? super Integer, Unit> content, @m h0 h0Var, final int i10, final int i11) {
        bx bxVar2;
        int i12;
        h2 h2Var3;
        int i13;
        Boolean bool3;
        int i14;
        h2 h2Var4;
        int i15;
        Boolean bool4;
        final bx bxVar3;
        h0 h0Var2;
        final h2 h2Var5;
        final Boolean bool5;
        final Boolean bool6;
        final h2 h2Var6;
        o7 o7VarC0;
        Intrinsics.p(content, "content");
        h0 h0VarA0 = h0Var.a0(1942137194);
        int i16 = i11 & 1;
        if (i16 != 0) {
            i12 = i10 | 6;
            bxVar2 = bxVar;
        } else if ((i10 & 6) == 0) {
            bxVar2 = bxVar;
            i12 = (h0VarA0.M(bxVar2) ? 4 : 2) | i10;
        } else {
            bxVar2 = bxVar;
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                h2Var3 = h2Var;
                i12 |= h0VarA0.M(h2Var3) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= i5.R0;
            } else {
                if ((i10 & i5.R0) == 0) {
                    bool3 = bool;
                    i12 |= h0VarA0.M(bool3) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        h2Var4 = h2Var2;
                        i12 |= h0VarA0.M(h2Var4) ? 2048 : 1024;
                    }
                    i15 = i11 & 16;
                    if (i15 != 0) {
                        if ((i10 & 24576) == 0) {
                            bool4 = bool2;
                            i12 |= h0VarA0.M(bool4) ? 16384 : 8192;
                        }
                        if ((i10 & n.c.f61245m) == 0) {
                            i12 |= h0VarA0.t0(content) ? 131072 : 65536;
                        }
                        if (h0VarA0.r((i12 & 74899) != 74898, i12 & 1)) {
                            bxVar3 = i16 != 0 ? f119709a : bxVar2;
                            final h2 h2Var7 = i17 != 0 ? null : h2Var3;
                            final Boolean bool7 = i13 != 0 ? null : bool3;
                            final h2 h2Var8 = i14 != 0 ? null : h2Var4;
                            final Boolean bool8 = i15 != 0 ? null : bool4;
                            if (j0.G()) {
                                j0.Q(1942137194, i12, -1, "com.sand.airdroidkid.common.ui.theme.AirDroidKidTheme (Theme.kt:69)");
                            }
                            final View view = (View) h0VarA0.f0(AndroidCompositionLocals_androidKt.i());
                            if (view.isInEditMode()) {
                                h0VarA0.N(702005784);
                            } else {
                                h0VarA0.N(705038607);
                                boolean zT0 = h0VarA0.t0(view) | ((i12 & 112) == 32) | ((i12 & 896) == 256) | ((i12 & 7168) == 2048) | ((57344 & i12) == 16384);
                                Object objR0 = h0VarA0.r0();
                                if (zT0 || objR0 == h0.f30440a.a()) {
                                    objR0 = new Function0() { // from class: x9.b
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return d.d(view, h2Var7, bool7, h2Var8, bool8);
                                        }
                                    };
                                    h0VarA0.h0(objR0);
                                }
                                y1.m((Function0) objR0, h0VarA0, 0);
                            }
                            h0VarA0.J();
                            wj.j(f(h0VarA0, 0), bxVar3, e.a(h0VarA0, 0), content, h0VarA0, ((i12 >> 6) & 7168) | ((i12 << 3) & 112), 0);
                            if (j0.G()) {
                                j0.P();
                            }
                            h0Var2 = h0VarA0;
                            h2Var5 = h2Var7;
                            bool5 = bool7;
                            h2Var6 = h2Var8;
                            bool6 = bool8;
                        } else {
                            h0VarA0.E();
                            bxVar3 = bxVar2;
                            h0Var2 = h0VarA0;
                            h2Var5 = h2Var3;
                            bool5 = bool3;
                            bool6 = bool4;
                            h2Var6 = h2Var4;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new Function2() { // from class: x9.c
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return d.e(bxVar3, h2Var5, bool5, h2Var6, bool6, content, i10, i11, (h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 24576;
                    bool4 = bool2;
                    if ((i10 & n.c.f61245m) == 0) {
                    }
                    if (h0VarA0.r((i12 & 74899) != 74898, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                h2Var4 = h2Var2;
                i15 = i11 & 16;
                if (i15 != 0) {
                }
                bool4 = bool2;
                if ((i10 & n.c.f61245m) == 0) {
                }
                if (h0VarA0.r((i12 & 74899) != 74898, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            bool3 = bool;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            h2Var4 = h2Var2;
            i15 = i11 & 16;
            if (i15 != 0) {
            }
            bool4 = bool2;
            if ((i10 & n.c.f61245m) == 0) {
            }
            if (h0VarA0.r((i12 & 74899) != 74898, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        h2Var3 = h2Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        bool3 = bool;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        h2Var4 = h2Var2;
        i15 = i11 & 16;
        if (i15 != 0) {
        }
        bool4 = bool2;
        if ((i10 & n.c.f61245m) == 0) {
        }
        if (h0VarA0.r((i12 & 74899) != 74898, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(View view, h2 h2Var, Boolean bool, h2 h2Var2, Boolean bool2) {
        Context context = view.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (h2Var != null) {
            if (activity != null) {
                g.v(activity, h2Var.M(), bool != null ? bool.booleanValue() : true);
            }
        } else if (bool != null && activity != null) {
            g.s(activity, view, bool.booleanValue());
        }
        if (h2Var2 == null || bool2 == null) {
            if (bool2 != null && activity != null) {
                g.r(activity, view, bool2.booleanValue());
            }
        } else if (activity != null) {
            g.t(activity, j2.t(h2Var2.M()), bool2.booleanValue());
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(bx bxVar, h2 h2Var, Boolean bool, h2 h2Var2, Boolean bool2, Function2 function2, int i10, int i11, h0 h0Var, int i12) {
        c(bxVar, h2Var, bool, h2Var2, bool2, function2, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @k0(endOffset = 2587, key = 1987996434, startOffset = 1121)
    @l
    @q
    public static final o6 f(@m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(1987996434, i10, -1, "com.sand.airdroidkid.common.ui.theme.createColorScheme (Theme.kt:29)");
        }
        long jA = w0.a.a(f.f.z1, h0Var, 0);
        long jA2 = w0.a.a(f.f.Gy, h0Var, 0);
        long jA3 = w0.a.a(f.f.f8, h0Var, 0);
        long jA4 = w0.a.a(f.f.c8, h0Var, 0);
        long jA5 = w0.a.a(f.f.X0, h0Var, 0);
        long jA6 = w0.a.a(f.f.e1, h0Var, 0);
        long jA7 = w0.a.a(f.f.p8, h0Var, 0);
        long jA8 = w0.a.a(f.f.W7, h0Var, 0);
        long jA9 = w0.a.a(f.f.Gy, h0Var, 0);
        long jA10 = w0.a.a(f.f.h8, h0Var, 0);
        long jA11 = w0.a.a(f.f.F0, h0Var, 0);
        long jA12 = w0.a.a(f.f.Gy, h0Var, 0);
        long jA13 = w0.a.a(f.f.j0, h0Var, 0);
        long jA14 = w0.a.a(f.f.l8, h0Var, 0);
        long jA15 = w0.a.a(f.f.h8, h0Var, 0);
        long jA16 = w0.a.a(f.f.G0, h0Var, 0);
        long jA17 = w0.a.a(f.f.A8, h0Var, 0);
        long jA18 = w0.a.a(f.f.S, h0Var, 0);
        long jA19 = w0.a.a(f.f.Rx, h0Var, 0);
        long jA20 = w0.a.a(f.f.Qx, h0Var, 0);
        long jA21 = w0.a.a(f.f.Wx, h0Var, 0);
        o6 o6VarX = r6.x(jA, jA2, jA5, jA6, 0L, 0L, jA3, 0L, 0L, 0L, jA4, w0.a.a(f.f.Cy, h0Var, 0), w0.a.a(f.f.j8, h0Var, 0), jA7, jA8, jA10, jA11, 0L, 0L, w0.a.a(f.f.m8, h0Var, 0), 0L, 0L, jA18, jA20, jA19, jA21, w0.a.a(f.f.w0, h0Var, 0), 0L, 0L, jA9, jA14, jA13, jA12, jA15, jA16, jA17, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 406193072, 65520, null);
        if (j0.G()) {
            j0.P();
        }
        return o6VarX;
    }

    @l
    public static final bx g() {
        return f119709a;
    }
}