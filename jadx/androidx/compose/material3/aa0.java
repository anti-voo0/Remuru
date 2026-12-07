package androidx.compose.material3;

import androidx.compose.foundation.layout.cc;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006JK\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJA\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u0006JA\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0006JA\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0015\u0010\u0011J\u000f\u0010\u0016\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0006JA\u0010\u0017\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0017\u0010\u0011J)\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJM\u0010%\u001a\u00020\u001d2\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010#H\u0007¢\u0006\u0004\b%\u0010&JW\u0010(\u001a\u00020\u001d2\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010#2\b\b\u0002\u0010'\u001a\u00020\u001bH\u0007¢\u0006\u0004\b(\u0010)JM\u0010*\u001a\u00020\u001d2\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010#H\u0007¢\u0006\u0004\b*\u0010&R\u0017\u0010/\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010\u0010\u001a\u0004\b-\u0010.R\u0017\u00102\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b0\u0010\u0010\u001a\u0004\b1\u0010.R\u0017\u00105\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b3\u0010\u0010\u001a\u0004\b4\u0010.R\u0017\u00107\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b6\u0010.R\u0017\u00109\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b8\u0010.R\u0017\u0010;\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b%\u0010\u0010\u001a\u0004\b:\u0010.R\u0017\u0010=\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b(\u0010\u0010\u001a\u0004\b<\u0010.R\u0017\u0010@\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b>\u0010\u0010\u001a\u0004\b?\u0010.R\u0017\u0010C\u001a\u00020+8\u0006¢\u0006\f\n\u0004\bA\u0010\u0010\u001a\u0004\bB\u0010.R\u0018\u0010G\u001a\u00020\u0004*\u00020D8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0011\u0010K\u001a\u00020H8G¢\u0006\u0006\u001a\u0004\bI\u0010J¨\u0006L"}, d2 = {"Landroidx/compose/material3/aa0;", "", "<init>", "()V", "Landroidx/compose/material3/v90;", "D", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/v90;", "Landroidx/compose/ui/graphics/h2;", "containerColor", "scrolledContainerColor", "navigationIconContentColor", "titleContentColor", "actionIconContentColor", "subtitleContentColor", "E", "(JJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/v90;", "F", "(JJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/v90;", "e", "f", "z", "A", "x", "y", "Landroidx/compose/material3/ga0;", "state", "Lkotlin/Function0;", "", "canScroll", "Landroidx/compose/material3/da0;", "B", "(Landroidx/compose/material3/ga0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/da0;", "Landroidx/compose/animation/core/n;", "", "snapAnimationSpec", "Landroidx/compose/animation/core/g0;", "flingAnimationSpec", "g", "(Landroidx/compose/material3/ga0;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/da0;", "reverseLayout", "h", "(Landroidx/compose/material3/ga0;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;ZLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/da0;", "k", "Landroidx/compose/ui/unit/i;", "b", "v", "()F", "TopAppBarExpandedHeight", "c", "r", "MediumAppBarCollapsedHeight", "d", "s", "MediumAppBarExpandedHeight", "u", "MediumFlexibleAppBarWithoutSubtitleExpandedHeight", "t", "MediumFlexibleAppBarWithSubtitleExpandedHeight", "n", "LargeAppBarCollapsedHeight", "o", "LargeAppBarExpandedHeight", "i", "q", "LargeFlexibleAppBarWithoutSubtitleExpandedHeight", "j", "p", "LargeFlexibleAppBarWithSubtitleExpandedHeight", "Landroidx/compose/material3/o6;", "m", "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/v90;", "defaultTopAppBarColors", "Landroidx/compose/foundation/layout/qa;", "w", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;", "windowInsets", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/TopAppBarDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,3517:1\n1#2:3518\n1282#3,6:3519\n1282#3,6:3525\n1282#3,6:3531\n1282#3,6:3537\n1282#3,6:3543\n1282#3,6:3549\n1282#3,6:3555\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/TopAppBarDefaults\n*L\n1694#1:3519,6\n1696#1:3525,6\n1720#1:3531,6\n1757#1:3537,6\n1763#1:3543,6\n1797#1:3549,6\n1802#1:3555,6\n*E\n"})
public final class aa0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final aa0 f20216a = new aa0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f20217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f20218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f20219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f20220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f20221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f20222g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f20223h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f20224i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f20225j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f20226k = 0;

    static {
        c0.e eVar = c0.e.f67012a;
        f20217b = eVar.a();
        f20218c = eVar.a();
        f20219d = c0.d.f66867a.a();
        c0.c cVar = c0.c.f66789a;
        f20220e = cVar.a();
        f20221f = cVar.b();
        f20222g = eVar.a();
        f20223h = c0.b.f66696a.a();
        c0.a aVar = c0.a.f66617a;
        f20224i = aVar.a();
        f20225j = aVar.b();
    }

    private aa0() {
    }

    private static final boolean C() {
        return true;
    }

    public static /* synthetic */ boolean a() {
        return true;
    }

    public static /* synthetic */ boolean b() {
        return true;
    }

    public static /* synthetic */ boolean c() {
        return true;
    }

    public static /* synthetic */ boolean d() {
        return true;
    }

    private static final boolean i() {
        return true;
    }

    private static final boolean j() {
        return true;
    }

    private static final boolean l() {
        return true;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use topAppBarColors instead", replaceWith = @ReplaceWith(expression = "topAppBarColors(containerColor, scrolledContainerColor, navigationIconContentColor, titleContentColor, actionIconContentColor)", imports = {}))
    @qd.l
    @androidx.compose.runtime.q
    public final v90 A(long j10, long j11, long j12, long j13, long j14, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j15;
        long j16;
        long j17;
        long j18;
        long j19;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j15 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j15 = j10;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j16 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j16 = j11;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j17 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j17 = j12;
        }
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j18 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j18 = j13;
        }
        if ((i11 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j19 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j19 = j14;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-582474442, i10, -1, "androidx.compose.material3.TopAppBarDefaults.mediumTopAppBarColors (AppBar.kt:1620)");
        }
        v90 v90VarC = v90.c(m(qj.f26453a.a(h0Var, 6)), j15, j16, j17, j18, j19, 0L, 32, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return v90VarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    @af
    public final da0 B(@qd.m ga0 ga0Var, @qd.m Function0<Boolean> function0, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        androidx.compose.runtime.h0 h0Var2;
        if ((i11 & 1) != 0) {
            h0Var2 = h0Var;
            ga0Var = p1.e1(0.0f, 0.0f, 0.0f, h0Var2, 0, 7);
        } else {
            h0Var2 = h0Var;
        }
        if ((i11 & 2) != 0) {
            Object objR0 = h0Var2.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new y90();
                h0Var2.h0(objR0);
            }
            function0 = (Function0) objR0;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(286497075, i10, -1, "androidx.compose.material3.TopAppBarDefaults.pinnedScrollBehavior (AppBar.kt:1695)");
        }
        boolean z10 = true;
        boolean z11 = (((i10 & 14) ^ 6) > 4 && h0Var2.M(ga0Var)) || (i10 & 6) == 4;
        if ((((i10 & org.objectweb.asm.w.Y1) ^ 48) <= 32 || !h0Var2.M(function0)) && (i10 & 48) != 32) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objR02 = h0Var2.r0();
        if (z12 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new ir(ga0Var, function0);
            h0Var2.h0(objR02);
        }
        ir irVar = (ir) objR02;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return irVar;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final v90 D(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1388520854, i10, -1, "androidx.compose.material3.TopAppBarDefaults.topAppBarColors (AppBar.kt:1444)");
        }
        v90 v90VarM = m(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return v90VarM;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final v90 E(long j10, long j11, long j12, long j13, long j14, long j15, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j16;
        long j17;
        long j18;
        long j19;
        long j20;
        long j21;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j16 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j16 = j10;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j17 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j17 = j11;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j18 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j18 = j12;
        }
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j19 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j19 = j13;
        }
        if ((i11 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j20 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j20 = j14;
        }
        if ((i11 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j21 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j21 = j15;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1325733438, i10, -1, "androidx.compose.material3.TopAppBarDefaults.topAppBarColors (AppBar.kt:1467)");
        }
        v90 v90VarB = m(qj.f26453a.a(h0Var, 6)).b(j16, j17, j18, j19, j20, j21);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return v90VarB;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility in favor of topAppBarColors with subtitleContentColor")
    @androidx.compose.runtime.q
    public final v90 F(long j10, long j11, long j12, long j13, long j14, androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j15;
        long j16;
        long j17;
        long j18;
        long j19;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j15 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j15 = j10;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j16 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j16 = j11;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j17 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j17 = j12;
        }
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j18 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j18 = j13;
        }
        if ((i11 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j19 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j19 = j14;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(2142919275, i10, -1, "androidx.compose.material3.TopAppBarDefaults.topAppBarColors (AppBar.kt:1499)");
        }
        v90 v90VarE = E(j15, j16, j17, j18, j19, j18, h0Var, (65534 & i10) | ((i10 << 6) & org.objectweb.asm.w.f117652d) | ((i10 << 3) & 3670016), 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return v90VarE;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use topAppBarColors instead", replaceWith = @ReplaceWith(expression = "topAppBarColors()", imports = {}))
    @qd.l
    @androidx.compose.runtime.q
    public final v90 e(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(513940029, i10, -1, "androidx.compose.material3.TopAppBarDefaults.centerAlignedTopAppBarColors (AppBar.kt:1540)");
        }
        v90 v90VarM = m(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return v90VarM;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use topAppBarColors instead", replaceWith = @ReplaceWith(expression = "topAppBarColors(containerColor, scrolledContainerColor, navigationIconContentColor, titleContentColor, actionIconContentColor)", imports = {}))
    @qd.l
    @androidx.compose.runtime.q
    public final v90 f(long j10, long j11, long j12, long j13, long j14, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j15;
        long j16;
        long j17;
        long j18;
        long j19;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j15 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j15 = j10;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j16 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j16 = j11;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j17 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j17 = j12;
        }
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j18 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j18 = j13;
        }
        if ((i11 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j19 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j19 = j14;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1896017784, i10, -1, "androidx.compose.material3.TopAppBarDefaults.centerAlignedTopAppBarColors (AppBar.kt:1570)");
        }
        v90 v90VarC = v90.c(m(qj.f26453a.a(h0Var, 6)), j15, j16, j17, j18, j19, 0L, 32, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return v90VarC;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    @af
    public final /* synthetic */ da0 g(ga0 ga0Var, Function0 function0, androidx.compose.animation.core.n nVar, androidx.compose.animation.core.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            ga0Var = p1.e1(0.0f, 0.0f, 0.0f, h0Var, 0, 7);
        }
        ga0 ga0Var2 = ga0Var;
        if ((i11 & 2) != 0) {
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new z90();
                h0Var.h0(objR0);
            }
            function0 = (Function0) objR0;
        }
        Function0 function02 = function0;
        if ((i11 & 4) != 0) {
            nVar = jm.b(c0.h1.DefaultEffects, h0Var, 6);
        }
        androidx.compose.animation.core.n nVar2 = nVar;
        if ((i11 & 8) != 0) {
            g0Var = androidx.compose.animation.v2.b(h0Var, 0);
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(959086674, i10, -1, "androidx.compose.material3.TopAppBarDefaults.enterAlwaysScrollBehavior (AppBar.kt:1723)");
        }
        da0 da0VarH = h(ga0Var2, function02, nVar2, g0Var, false, h0Var, (i10 & 14) | 24576 | (i10 & org.objectweb.asm.w.Y1) | (i10 & 896) | (i10 & 7168) | ((i10 << 3) & org.objectweb.asm.w.f117652d), 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return da0VarH;
    }

    @qd.l
    @androidx.compose.runtime.q
    @af
    public final da0 h(@qd.m ga0 ga0Var, @qd.m Function0<Boolean> function0, @qd.m androidx.compose.animation.core.n<Float> nVar, @qd.m androidx.compose.animation.core.g0<Float> g0Var, boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        androidx.compose.runtime.h0 h0Var2;
        if ((i11 & 1) != 0) {
            h0Var2 = h0Var;
            ga0Var = p1.e1(0.0f, 0.0f, 0.0f, h0Var2, 0, 7);
        } else {
            h0Var2 = h0Var;
        }
        if ((i11 & 2) != 0) {
            Object objR0 = h0Var2.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new x90();
                h0Var2.h0(objR0);
            }
            function0 = (Function0) objR0;
        }
        Function0<Boolean> function02 = function0;
        if ((i11 & 4) != 0) {
            nVar = jm.b(c0.h1.DefaultEffects, h0Var2, 6);
        }
        if ((i11 & 8) != 0) {
            g0Var = androidx.compose.animation.v2.b(h0Var2, 0);
        }
        if ((i11 & 16) != 0) {
            z10 = false;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(53729710, i10, -1, "androidx.compose.material3.TopAppBarDefaults.enterAlwaysScrollBehavior (AppBar.kt:1762)");
        }
        boolean zM = ((((i10 & 14) ^ 6) > 4 && h0Var2.M(ga0Var)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var2.M(function02)) || (i10 & 48) == 32) | h0Var2.M(nVar) | h0Var2.M(g0Var) | ((((57344 & i10) ^ 24576) > 16384 && h0Var2.P(z10)) || (i10 & 24576) == 16384);
        Object objR02 = h0Var2.r0();
        if (zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            le leVar = new le(ga0Var, nVar, g0Var, function02, z10);
            h0Var2.h0(leVar);
            objR02 = leVar;
        }
        le leVar2 = (le) objR02;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return leVar2;
    }

    @qd.l
    @androidx.compose.runtime.q
    @af
    public final da0 k(@qd.m ga0 ga0Var, @qd.m Function0<Boolean> function0, @qd.m androidx.compose.animation.core.n<Float> nVar, @qd.m androidx.compose.animation.core.g0<Float> g0Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        androidx.compose.runtime.h0 h0Var2;
        if ((i11 & 1) != 0) {
            h0Var2 = h0Var;
            ga0Var = p1.e1(0.0f, 0.0f, 0.0f, h0Var2, 0, 7);
        } else {
            h0Var2 = h0Var;
        }
        if ((i11 & 2) != 0) {
            Object objR0 = h0Var2.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new w90();
                h0Var2.h0(objR0);
            }
            function0 = (Function0) objR0;
        }
        if ((i11 & 4) != 0) {
            nVar = jm.b(c0.h1.DefaultEffects, h0Var2, 6);
        }
        if ((i11 & 8) != 0) {
            g0Var = androidx.compose.animation.v2.b(h0Var2, 0);
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1757023234, i10, -1, "androidx.compose.material3.TopAppBarDefaults.exitUntilCollapsedScrollBehavior (AppBar.kt:1801)");
        }
        boolean zM = ((((i10 & 14) ^ 6) > 4 && h0Var2.M(ga0Var)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var2.M(function0)) || (i10 & 48) == 32) | h0Var2.M(nVar) | h0Var2.M(g0Var);
        Object objR02 = h0Var2.r0();
        if (zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new ze(ga0Var, nVar, g0Var, function0);
            h0Var2.h0(objR02);
        }
        ze zeVar = (ze) objR02;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return zeVar;
    }

    @qd.l
    public final v90 m(@qd.l o6 o6Var) {
        v90 v90VarA0 = o6Var.a0();
        if (v90VarA0 != null) {
            return v90VarA0;
        }
        c0.f fVar = c0.f.f67055a;
        v90 v90Var = new v90(r6.o(o6Var, fVar.b()), r6.o(o6Var, fVar.i()), r6.o(o6Var, fVar.g()), r6.o(o6Var, fVar.l()), r6.o(o6Var, fVar.m()), r6.o(o6Var, fVar.k()), null);
        o6Var.Q1(v90Var);
        return v90Var;
    }

    public final float n() {
        return f20222g;
    }

    public final float o() {
        return f20223h;
    }

    public final float p() {
        return f20225j;
    }

    public final float q() {
        return f20224i;
    }

    public final float r() {
        return f20218c;
    }

    public final float s() {
        return f20219d;
    }

    public final float t() {
        return f20221f;
    }

    public final float u() {
        return f20220e;
    }

    public final float v() {
        return f20217b;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getWindowInsets")
    public final androidx.compose.foundation.layout.qa w(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(2143182847, i10, -1, "androidx.compose.material3.TopAppBarDefaults.<get-windowInsets> (AppBar.kt:1526)");
        }
        androidx.compose.foundation.layout.qa qaVarA = androidx.compose.material3.internal.o3.a(androidx.compose.foundation.layout.qa.f10358a, h0Var, 6);
        cc.a aVar = androidx.compose.foundation.layout.cc.f9823b;
        aVar.getClass();
        int iG = androidx.compose.foundation.layout.cc.g();
        aVar.getClass();
        androidx.compose.foundation.layout.qa qaVarK = androidx.compose.foundation.layout.ya.k(qaVarA, androidx.compose.foundation.layout.cc.k() | iG);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return qaVarK;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use topAppBarColors instead", replaceWith = @ReplaceWith(expression = "topAppBarColors()", imports = {}))
    @qd.l
    @androidx.compose.runtime.q
    public final v90 x(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1744932393, i10, -1, "androidx.compose.material3.TopAppBarDefaults.largeTopAppBarColors (AppBar.kt:1639)");
        }
        v90 v90VarM = m(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return v90VarM;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use topAppBarColors instead", replaceWith = @ReplaceWith(expression = "topAppBarColors(containerColor, scrolledContainerColor, navigationIconContentColor, titleContentColor, actionIconContentColor)", imports = {}))
    @qd.l
    @androidx.compose.runtime.q
    public final v90 y(long j10, long j11, long j12, long j13, long j14, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j15;
        long j16;
        long j17;
        long j18;
        long j19;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j15 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j15 = j10;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j16 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j16 = j11;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j17 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j17 = j12;
        }
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j18 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j18 = j13;
        }
        if ((i11 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j19 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j19 = j14;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1471507700, i10, -1, "androidx.compose.material3.TopAppBarDefaults.largeTopAppBarColors (AppBar.kt:1670)");
        }
        v90 v90VarC = v90.c(m(qj.f26453a.a(h0Var, 6)), j15, j16, j17, j18, j19, 0L, 32, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return v90VarC;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use topAppBarColors instead", replaceWith = @ReplaceWith(expression = "topAppBarColors()", imports = {}))
    @qd.l
    @androidx.compose.runtime.q
    public final v90 z(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1268886463, i10, -1, "androidx.compose.material3.TopAppBarDefaults.mediumTopAppBarColors (AppBar.kt:1589)");
        }
        v90 v90VarM = m(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return v90VarM;
    }
}