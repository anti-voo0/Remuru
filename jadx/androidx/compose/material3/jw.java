package androidx.compose.material3;

import androidx.compose.material3.internal.p2;
import androidx.compose.ui.graphics.h2;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SegmentedButton.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0087\u0001\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b\u001f\u0010 JC\u0010'\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!2\u0013\b\u0002\u0010%\u001a\r\u0012\u0004\u0012\u00020\u001e0#¢\u0006\u0002\b$2\u0015\b\u0002\u0010&\u001a\u000f\u0012\u0004\u0012\u00020\u001e\u0018\u00010#¢\u0006\u0002\b$H\u0007¢\u0006\u0004\b'\u0010(J\u001f\u0010-\u001a\u00020,2\u0006\u0010)\u001a\u00020\u00072\b\b\u0002\u0010+\u001a\u00020*¢\u0006\u0004\b-\u0010.R\u0017\u00103\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u00105\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b\u001f\u00100\u001a\u0004\b4\u00102R\u0017\u0010;\u001a\u0002068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0018\u0010?\u001a\u00020\u0004*\u00020<8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0011\u0010\u001a\u001a\u00020\u00198G¢\u0006\u0006\u001a\u0004\b@\u0010A¨\u0006B"}, d2 = {"Landroidx/compose/material3/jw;", "", "<init>", "()V", "Landroidx/compose/material3/ew;", "i", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/ew;", "Landroidx/compose/ui/graphics/h2;", "activeContainerColor", "activeContentColor", "activeBorderColor", "inactiveContainerColor", "inactiveContentColor", "inactiveBorderColor", "disabledActiveContainerColor", "disabledActiveContentColor", "disabledActiveBorderColor", "disabledInactiveContainerColor", "disabledInactiveContentColor", "disabledInactiveBorderColor", "j", "(JJJJJJJJJJJJLandroidx/compose/runtime/h0;III)Landroidx/compose/material3/ew;", "", "index", "count", "Landroidx/compose/foundation/shape/e;", "baseShape", "Landroidx/compose/ui/graphics/j5;", "p", "(IILandroidx/compose/foundation/shape/e;Landroidx/compose/runtime/h0;II)Landroidx/compose/ui/graphics/j5;", "", "c", "(Landroidx/compose/runtime/h0;I)V", "", "active", "Lkotlin/Function0;", "Landroidx/compose/runtime/q;", "activeContent", "inactiveContent", "e", "(ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "color", "Landroidx/compose/ui/unit/i;", "width", "Landroidx/compose/foundation/l1;", "g", "(JF)Landroidx/compose/foundation/l1;", "b", "F", "l", "()F", "BorderWidth", "o", "IconSize", "Landroidx/compose/foundation/layout/g8;", "d", "Landroidx/compose/foundation/layout/g8;", "m", "()Landroidx/compose/foundation/layout/g8;", "ContentPadding", "Landroidx/compose/material3/o6;", "n", "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/ew;", "defaultSegmentedButtonColors", "k", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/shape/e;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSegmentedButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedButton.kt\nandroidx/compose/material3/SegmentedButtonDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,848:1\n1#2:849\n*E\n"})
public final class jw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final jw f23983a = new jw();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f23984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f23985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f23986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f23987e = 0;

    /* JADX INFO: compiled from: SegmentedButton.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<androidx.compose.animation.q, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23988a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f23988a = function2;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.animation.q qVar, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2059591811, i10, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:649)");
            }
            if (androidx.compose.foundation.s0.a(0, this.f23988a, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(androidx.compose.animation.q qVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(qVar, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SegmentedButton.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<Boolean, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23990b;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
            this.f23989a = function2;
            this.f23990b = function22;
        }

        @androidx.compose.runtime.q
        public final void d(boolean z10, androidx.compose.runtime.h0 h0Var, int i10) {
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2;
            if ((i10 & 6) == 0) {
                i10 |= h0Var.P(z10) ? 4 : 2;
            }
            if (!h0Var.r((i10 & 19) != 18, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1785818285, i10, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:657)");
            }
            if (z10) {
                h0Var.N(1815547362);
                function2 = this.f23989a;
            } else {
                h0Var.N(1815548036);
                function2 = this.f23990b;
            }
            function2.invoke(h0Var, 0);
            h0Var.J();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(Boolean bool, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(bool.booleanValue(), h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    static {
        c0.x1 x1Var = c0.x1.f68254a;
        f23984b = x1Var.k();
        f23985c = x1Var.h();
        f23986d = t3.f27369a.z();
    }

    private jw() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(jw jwVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        jwVar.c(h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(jw jwVar, boolean z10, Function2 function2, Function2 function22, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        jwVar.e(z10, function2, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    public static androidx.compose.foundation.l1 h(jw jwVar, long j10, float f10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = f23984b;
        }
        jwVar.getClass();
        return androidx.compose.foundation.m1.a(f10, j10);
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public final void c(@qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1273041460);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1273041460, i11, -1, "androidx.compose.material3.SegmentedButtonDefaults.ActiveIcon (SegmentedButton.kt:614)");
            }
            ni.p(p2.b.f23388a.b(), null, androidx.compose.foundation.layout.u9.w(androidx.compose.ui.g0.O, f23985c), 0L, h0VarA0, 48, 8);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.hw
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return jw.d(this.f22592a, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.r(scheme = "[0[0][0]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(final boolean z10, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        boolean z11;
        int i12;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2A;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-657462570);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            z11 = z10;
        } else {
            z11 = z10;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.P(z11) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                function23 = function2;
                i12 |= h0VarA0.t0(function23) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    function24 = function22;
                    i12 |= h0VarA0.t0(function24) ? 256 : 128;
                }
                if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
                    function2A = i14 != 0 ? z6.f29361a.a() : function23;
                    Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26 = i13 != 0 ? null : function24;
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(-657462570, i12, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon (SegmentedButton.kt:635)");
                    }
                    if (function26 == null) {
                        h0VarA0.N(-1416314439);
                        androidx.compose.animation.p0.f7554a.getClass();
                        androidx.compose.animation.p.j(z11, null, androidx.compose.animation.l0.p(jm.b(c0.h1.DefaultEffects, h0VarA0, 6), 0.0f, 2, null).c(androidx.compose.animation.l0.u(jm.b(c0.h1.FastSpatial, h0VarA0, 6), 0.0f, androidx.compose.ui.graphics.t5.a(0.0f, 1.0f))), androidx.compose.animation.p0.b(), null, androidx.compose.runtime.internal.a0.e(2059591811, true, new a(function2A), h0VarA0, 54), h0VarA0, (i12 & 14) | n.c.f61245m, 18);
                        h0VarA0 = h0VarA0;
                        h0VarA0.J();
                    } else {
                        h0VarA0.N(-1415695803);
                        androidx.compose.animation.g0.b(Boolean.valueOf(z10), null, jm.b(c0.h1.DefaultEffects, h0VarA0, 6), null, androidx.compose.runtime.internal.a0.e(-1785818285, true, new b(function2A, function26), h0VarA0, 54), h0VarA0, (i12 & 14) | 24576, 10);
                        h0VarA0.J();
                    }
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    function25 = function26;
                } else {
                    h0VarA0.E();
                    function2A = function23;
                    function25 = function24;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.iw
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return jw.f(this.f23647a, z10, function2A, function25, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= androidx.media3.exoplayer.i5.R0;
            function24 = function22;
            if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        function23 = function2;
        i13 = i11 & 4;
        if (i13 != 0) {
        }
        function24 = function22;
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    @qd.l
    public final androidx.compose.foundation.l1 g(long j10, float f10) {
        return androidx.compose.foundation.m1.a(f10, j10);
    }

    @qd.l
    @androidx.compose.runtime.q
    public final ew i(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(679457321, i10, -1, "androidx.compose.material3.SegmentedButtonDefaults.colors (SegmentedButton.kt:494)");
        }
        ew ewVarN = n(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return ewVarN;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final ew j(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12) {
        long j22;
        long j23;
        long j24;
        long j25;
        long j26;
        long j27;
        long j28;
        long j29;
        long j30;
        long j31;
        long j32;
        long j33;
        long j34;
        long j35;
        if ((i12 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j22 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j22 = j10;
        }
        if ((i12 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j23 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j23 = j11;
        }
        if ((i12 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j24 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j24 = j12;
        }
        if ((i12 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j25 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j25 = j13;
        }
        if ((i12 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j26 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j26 = j14;
        }
        if ((i12 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j27 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j27 = j15;
        }
        if ((i12 & 64) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j28 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j28 = j16;
        }
        if ((i12 & 128) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j29 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j29 = j17;
        }
        long j36 = j22;
        if ((i12 & 256) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j30 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j30 = j18;
        }
        long j37 = j30;
        if ((i12 & 512) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j31 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j31 = j19;
        }
        long j38 = j31;
        if ((i12 & 1024) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j32 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j32 = j20;
        }
        if ((i12 & 2048) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j33 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j33 = j21;
        }
        if (androidx.compose.runtime.j0.G()) {
            j34 = j32;
            j35 = j23;
            androidx.compose.runtime.j0.Q(132526205, i10, i11, "androidx.compose.material3.SegmentedButtonDefaults.colors (SegmentedButton.kt:530)");
        } else {
            j34 = j32;
            j35 = j23;
        }
        long j39 = j35;
        ew ewVarD = n(qj.f26453a.a(h0Var, 6)).d(j36, j39, j24, j25, j26, j27, j28, j29, j37, j38, j34, j33);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return ewVarD;
    }

    @qd.l
    @JvmName(name = "getBaseShape")
    @androidx.compose.runtime.j6
    @androidx.compose.runtime.q
    public final androidx.compose.foundation.shape.e k(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1264240381, i10, -1, "androidx.compose.material3.SegmentedButtonDefaults.<get-baseShape> (SegmentedButton.kt:578)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.x1.f68254a.u(), h0Var, 6);
        Intrinsics.n(j5VarI, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
        androidx.compose.foundation.shape.e eVar = (androidx.compose.foundation.shape.e) j5VarI;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return eVar;
    }

    public final float l() {
        return f23984b;
    }

    @qd.l
    public final androidx.compose.foundation.layout.g8 m() {
        return f23986d;
    }

    @qd.l
    public final ew n(@qd.l o6 o6Var) {
        ew ewVarR = o6Var.R();
        if (ewVarR != null) {
            return ewVarR;
        }
        c0.x1 x1Var = c0.x1.f68254a;
        long jO = r6.o(o6Var, x1Var.l());
        long jO2 = r6.o(o6Var, x1Var.r());
        long jO3 = r6.o(o6Var, x1Var.j());
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        aVar.getClass();
        long j10 = androidx.compose.ui.graphics.h2.f32506n;
        long jO4 = r6.o(o6Var, x1Var.A());
        long jO5 = r6.o(o6Var, x1Var.j());
        long jO6 = r6.o(o6Var, x1Var.l());
        long jW = androidx.compose.ui.graphics.h2.w(r6.o(o6Var, x1Var.d()), x1Var.e(), 0.0f, 0.0f, 0.0f, 14, null);
        long jW2 = androidx.compose.ui.graphics.h2.w(r6.o(o6Var, x1Var.j()), x1Var.g(), 0.0f, 0.0f, 0.0f, 14, null);
        aVar.getClass();
        ew ewVar = new ew(jO, jO2, jO3, j10, jO4, jO5, jO6, jW, jW2, androidx.compose.ui.graphics.h2.f32506n, androidx.compose.ui.graphics.h2.w(r6.o(o6Var, x1Var.d()), x1Var.e(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, x1Var.j()), x1Var.g(), 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.I1(ewVar);
        return ewVar;
    }

    public final float o() {
        return f23985c;
    }

    @androidx.compose.runtime.j6
    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.ui.graphics.j5 p(int i10, int i11, @qd.m androidx.compose.foundation.shape.e eVar, @qd.m androidx.compose.runtime.h0 h0Var, int i12, int i13) {
        if ((i13 & 4) != 0) {
            eVar = k(h0Var, (i12 >> 9) & 14);
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-942072063, i12, -1, "androidx.compose.material3.SegmentedButtonDefaults.itemShape (SegmentedButton.kt:594)");
        }
        if (i11 == 1) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            return eVar;
        }
        androidx.compose.ui.graphics.j5 j5VarK = i10 == 0 ? dx.k(eVar, null, 1, null) : i10 == i11 - 1 ? dx.f(eVar, null, 1, null) : androidx.compose.ui.graphics.w4.a();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarK;
    }
}