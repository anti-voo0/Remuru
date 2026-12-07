package androidx.compose.material3.pulltorefresh;

import androidx.compose.animation.f1;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.h0;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.u9;
import androidx.compose.material3.af;
import androidx.compose.material3.internal.o2;
import androidx.compose.material3.jm;
import androidx.compose.material3.ps;
import androidx.compose.material3.qj;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.a0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.y;
import androidx.compose.runtime.z0;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.g2;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.j3;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.layout.e1;
import androidx.compose.ui.layout.g1;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.layout.v0;
import androidx.compose.ui.node.g;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import c0.e0;
import c0.h1;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: PullToRefresh.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b#\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jo\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\n2\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018JG\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0019\u001a\u00020\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b \u0010\u0003\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010#\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u001fR\u0017\u0010(\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010+\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010'R\u0017\u0010.\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b-\u0010'R\u0017\u00100\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001a\u0010%\u001a\u0004\b/\u0010'R\u001a\u0010\u000f\u001a\u00020\u000e8GX\u0087\u0004¢\u0006\f\u0012\u0004\b3\u0010\u0003\u001a\u0004\b1\u00102R\u0011\u00105\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b4\u00102R\u0011\u00107\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b6\u00102¨\u00068"}, d2 = {"Landroidx/compose/material3/pulltorefresh/i;", "", "<init>", "()V", "Landroidx/compose/material3/pulltorefresh/s;", "state", "", "isRefreshing", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/unit/i;", "maxDistance", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/h2;", "containerColor", "elevation", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/h0;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "h", "(Landroidx/compose/material3/pulltorefresh/s;ZLandroidx/compose/ui/g0;FLandroidx/compose/ui/graphics/j5;JFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "color", "g", "(Landroidx/compose/material3/pulltorefresh/s;ZLandroidx/compose/ui/g0;JJFLandroidx/compose/runtime/h0;II)V", "b", "Landroidx/compose/ui/graphics/j5;", "x", "()Landroidx/compose/ui/graphics/j5;", "y", "c", "u", "indicatorShape", "d", "F", "w", "()F", "PositionalThreshold", "e", "t", "IndicatorMaxDistance", "f", "q", "Elevation", "v", "LoadingIndicatorElevation", "o", "(Landroidx/compose/runtime/h0;I)J", "p", "s", "indicatorContainerColor", "r", "indicatorColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nPullToRefresh.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,755:1\n1282#2,6:756\n1282#2,6:762\n70#3:768\n68#3,8:769\n77#3:807\n79#4,6:777\n86#4,3:792\n89#4,2:801\n93#4:806\n347#5,9:783\n356#5,3:803\n4206#6,6:795\n202#7,8:808\n249#7,14:816\n61#8:830\n70#9:831\n22#10:832\n113#11:833\n*S KotlinDebug\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshDefaults\n*L\n462#1:756,6\n472#1:762,6\n458#1:768\n458#1:769,8\n458#1:807\n458#1:777,6\n458#1:792,3\n458#1:801,2\n458#1:806\n458#1:783,9\n458#1:803,3\n458#1:795,6\n463#1:808,8\n463#1:816,14\n482#1:830\n482#1:831\n482#1:832\n417#1:833\n*E\n"})
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final i f26154a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final j5 f26155b = androidx.compose.foundation.shape.o.k();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final j5 f26156c = androidx.compose.foundation.shape.o.k();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f26157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f26158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f26159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f26160g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f26161h = 0;

    /* JADX INFO: compiled from: PullToRefresh.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<h0, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f26162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f26163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ s f26164c;

        /* JADX INFO: renamed from: androidx.compose.material3.pulltorefresh.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PullToRefresh.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nPullToRefresh.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshDefaults$Indicator$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,755:1\n1282#2,6:756\n*S KotlinDebug\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshDefaults$Indicator$1$1\n*L\n537#1:756,6\n*E\n"})
        static final class C0196a implements Function3<Boolean, androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ long f26165a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ s f26166b;

            C0196a(long j10, s sVar) {
                this.f26165a = j10;
                this.f26166b = sVar;
            }

            public static float d(s sVar) {
                return sVar.a();
            }

            private static final float h(s sVar) {
                return sVar.a();
            }

            @androidx.compose.runtime.q
            @y(applier = "androidx.compose.ui.UiComposable")
            public final void e(boolean z10, androidx.compose.runtime.h0 h0Var, int i10) {
                if ((i10 & 6) == 0) {
                    i10 |= h0Var.P(z10) ? 4 : 2;
                }
                if (!h0Var.r((i10 & 19) != 18, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (j0.G()) {
                    j0.Q(-2064098104, i10, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator.<anonymous>.<anonymous> (PullToRefresh.kt:528)");
                }
                if (z10) {
                    h0Var.N(-499784343);
                    ps.F(u9.w(g0.O, q.v()), this.f26165a, q.f26192b, 0L, 0, 0.0f, h0Var, 390, 56);
                    h0Var.J();
                } else {
                    h0Var.N(-499540745);
                    boolean zM = h0Var.M(this.f26166b);
                    final s sVar = this.f26166b;
                    Object objR0 = h0Var.r0();
                    if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR0 = new o2() { // from class: androidx.compose.material3.pulltorefresh.h
                            @Override // androidx.compose.material3.internal.o2
                            public final float invoke() {
                                return sVar.a();
                            }
                        };
                        h0Var.h0(objR0);
                    }
                    q.h((o2) objR0, this.f26165a, h0Var, 0);
                    h0Var.J();
                }
                if (j0.G()) {
                    j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit r(Boolean bool, androidx.compose.runtime.h0 h0Var, Integer num) {
                e(bool.booleanValue(), h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        a(boolean z10, long j10, s sVar) {
            this.f26162a = z10;
            this.f26163b = j10;
            this.f26164c = sVar;
        }

        @androidx.compose.runtime.q
        @y(applier = "androidx.compose.ui.UiComposable")
        public final void d(h0 h0Var, androidx.compose.runtime.h0 h0Var2, int i10) {
            if (!h0Var2.r((i10 & 17) != 16, i10 & 1)) {
                h0Var2.E();
                return;
            }
            if (j0.G()) {
                j0.Q(298232649, i10, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator.<anonymous> (PullToRefresh.kt:524)");
            }
            androidx.compose.animation.g0.b(Boolean.valueOf(this.f26162a), null, jm.b(h1.DefaultEffects, h0Var2, 6), null, a0.e(-2064098104, true, new C0196a(this.f26163b, this.f26164c), h0Var2, 54), h0Var2, 24576, 10);
            if (j0.G()) {
                j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(h0 h0Var, androidx.compose.runtime.h0 h0Var2, Integer num) {
            d(h0Var, h0Var2, num.intValue());
            return Unit.f107790a;
        }
    }

    static {
        float f10 = 80;
        f26157d = f10;
        f26158e = f10;
        e0 e0Var = e0.f67017a;
        f26159f = e0Var.c();
        f26160g = e0Var.a();
    }

    private i() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(androidx.compose.ui.graphics.drawscope.c cVar) {
        g2.f32486b.getClass();
        int i10 = g2.f32488d;
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = cVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().b(-3.4028235E38f, 0.0f, Float.MAX_VALUE, Float.MAX_VALUE, i10);
            cVar.d6();
            f1.a(dVarJ5, jE);
            return Unit.f107790a;
        } catch (Throwable th) {
            f1.a(dVarJ5, jE);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g1 j(final s sVar, final boolean z10, final float f10, final float f11, final j5 j5Var, androidx.compose.ui.layout.h1 h1Var, e1 e1Var, androidx.compose.ui.unit.c cVar) {
        final t2 t2VarZ0 = e1Var.Z0(cVar.x());
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.material3.pulltorefresh.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i.k(t2VarZ0, sVar, z10, f10, f11, j5Var, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(t2 t2Var, final s sVar, final boolean z10, final float f10, final float f11, final j5 j5Var, t2.a aVar) {
        t2.a.F0(aVar, t2Var, 0, 0, 0.0f, new Function1() { // from class: androidx.compose.material3.pulltorefresh.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i.l(sVar, z10, f10, f11, j5Var, (j3) obj);
            }
        }, 4, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(s sVar, boolean z10, float f10, float f11, j5 j5Var, j3 j3Var) {
        boolean z11 = sVar.a() > 0.0f || z10;
        j3Var.n((sVar.a() * j3Var.f8(f10)) - Float.intBitsToFloat((int) (j3Var.e() & 4294967295L)));
        j3Var.U(z11 ? j3Var.va(f11) : 0.0f);
        j3Var.Y4(j5Var);
        j3Var.Q(true);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(i iVar, s sVar, boolean z10, g0 g0Var, float f10, j5 j5Var, long j10, float f11, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        iVar.h(sVar, z10, g0Var, f10, j5Var, j10, f11, function3, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(i iVar, s sVar, boolean z10, g0 g0Var, long j10, long j11, float f10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        iVar.g(sVar, z10, g0Var, j10, j11, f10, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @Deprecated(message = "Use indicatorContainerColor instead", replaceWith = @ReplaceWith(expression = "indicatorContainerColor", imports = {}))
    @af
    public static /* synthetic */ void p() {
    }

    @Deprecated(message = "Use indicatorShape instead", replaceWith = @ReplaceWith(expression = "indicatorShape", imports = {}))
    @af
    public static /* synthetic */ void y() {
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d7  */
    @androidx.compose.runtime.q
    @y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(@qd.l final s sVar, final boolean z10, @qd.m g0 g0Var, long j10, long j11, float f10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        g0 g0Var2;
        long j12;
        long jR;
        final float f11;
        final g0 g0Var3;
        final long j13;
        final long j14;
        o7 o7VarC0;
        g0 g0Var4;
        long jS;
        int i13;
        float f12;
        long j15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1076870256);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(sVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.P(z10) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 == 0) {
            if ((i10 & i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            if ((i10 & 3072) != 0) {
                if ((i11 & 8) == 0) {
                    j12 = j10;
                    int i15 = h0VarA0.U(j12) ? 2048 : 1024;
                    i12 |= i15;
                } else {
                    j12 = j10;
                }
                i12 |= i15;
            } else {
                j12 = j10;
            }
            if ((i10 & 24576) != 0) {
                jR = j11;
                i12 |= ((i11 & 16) == 0 && h0VarA0.U(jR)) ? 16384 : 8192;
            } else {
                jR = j11;
            }
            if ((196608 & i10) != 0) {
                if ((i11 & 32) == 0) {
                    f11 = f10;
                    int i16 = h0VarA0.R(f11) ? 131072 : 65536;
                    i12 |= i16;
                } else {
                    f11 = f10;
                }
                i12 |= i16;
            } else {
                f11 = f10;
            }
            if ((i11 & 64) == 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                i12 |= h0VarA0.M(this) ? 1048576 : 524288;
            }
            if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
                j13 = j12;
                j14 = jR;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    g0Var4 = i14 != 0 ? g0.O : g0Var2;
                    if ((i11 & 8) != 0) {
                        jS = s(h0VarA0, (i12 >> 18) & 14);
                        i12 &= -7169;
                    } else {
                        jS = j12;
                    }
                    if ((i11 & 16) != 0) {
                        jR = r(h0VarA0, (i12 >> 18) & 14);
                        i12 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        i13 = i12 & (-458753);
                        f12 = f26158e;
                    } else {
                        i13 = i12;
                        f12 = f11;
                    }
                    j15 = jR;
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
                    g0Var4 = g0Var2;
                    jS = j12;
                    j15 = jR;
                    i13 = i12;
                    f12 = f11;
                }
                h0VarA0.i0();
                if (j0.G()) {
                    j0.Q(-1076870256, i13, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator (PullToRefresh.kt:515)");
                }
                androidx.compose.runtime.internal.g gVarE = a0.e(298232649, true, new a(z10, j15, sVar), h0VarA0, 54);
                int i17 = (i13 & 14) | 12582912 | (i13 & w.Y1) | (i13 & 896) | ((i13 >> 6) & 7168);
                int i18 = i13 << 6;
                int i19 = i17 | (458752 & i18) | (i18 & 234881024);
                g0 g0Var5 = g0Var4;
                h(sVar, z10, g0Var5, f12, null, jS, 0.0f, gVarE, h0VarA0, i19, 80);
                if (j0.G()) {
                    j0.P();
                }
                f11 = f12;
                j13 = jS;
                j14 = j15;
                g0Var3 = g0Var5;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.pulltorefresh.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return i.n(this.f26117a, sVar, z10, g0Var3, j13, j14, f11, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= i5.R0;
        g0Var2 = g0Var;
        if ((i10 & 3072) != 0) {
        }
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        if ((i11 & 64) == 0) {
        }
        if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f8  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(@qd.l final s sVar, final boolean z10, @qd.m g0 g0Var, float f10, @qd.m j5 j5Var, long j10, float f11, @qd.l final Function3<? super h0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        int i13;
        g0 g0Var2;
        float f12;
        int i14;
        long j11;
        float f13;
        final j5 j5Var2;
        o7 o7VarC0;
        j5 j5Var3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1341144489);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(sVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.P(z10) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= i5.R0;
            } else {
                if ((i10 & i5.R0) == 0) {
                    g0Var2 = g0Var;
                    i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        f12 = f10;
                        int i15 = h0VarA0.R(f12) ? 2048 : 1024;
                        i12 |= i15;
                    } else {
                        f12 = f10;
                    }
                    i12 |= i15;
                } else {
                    f12 = f10;
                }
                if ((i10 & 24576) == 0) {
                    i12 |= ((i11 & 16) == 0 && h0VarA0.M(j5Var)) ? 16384 : 8192;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                    j11 = j10;
                } else {
                    j11 = j10;
                    if ((i10 & n.c.f61245m) == 0) {
                        i12 |= h0VarA0.U(j11) ? 131072 : 65536;
                    }
                }
                if ((i10 & 1572864) == 0) {
                    f13 = f11;
                    i12 |= ((i11 & 64) == 0 && h0VarA0.R(f13)) ? 1048576 : 524288;
                } else {
                    f13 = f11;
                }
                if ((i11 & 128) != 0) {
                    i12 |= 12582912;
                } else if ((i10 & 12582912) == 0) {
                    i12 |= h0VarA0.t0(function3) ? 8388608 : 4194304;
                }
                if ((i11 & 256) == 0) {
                    if ((i10 & 100663296) == 0) {
                        i12 |= h0VarA0.M(this) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    boolean z11 = true;
                    if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
                        h0VarA0.E();
                        j5Var2 = j5Var;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            if (i13 != 0) {
                                g0Var2 = g0.O;
                            }
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                                f12 = f26158e;
                            }
                            if ((i11 & 16) != 0) {
                                j5Var3 = f26156c;
                                i12 &= -57345;
                            } else {
                                j5Var3 = j5Var;
                            }
                            if (i14 != 0) {
                                h2.f32494b.getClass();
                                j11 = h2.f32507o;
                            }
                            if ((i11 & 64) != 0) {
                                i12 &= -3670017;
                                f13 = f26159f;
                            }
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
                            j5Var3 = j5Var;
                        }
                        h0VarA0.i0();
                        if (j0.G()) {
                            j0.Q(-1341144489, i12, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.IndicatorBox (PullToRefresh.kt:456)");
                        }
                        g0 g0VarW = u9.w(g0Var2, q.u());
                        Object objR0 = h0VarA0.r0();
                        h0.a aVar = androidx.compose.runtime.h0.f30440a;
                        if (objR0 == aVar.a()) {
                            objR0 = new d();
                            h0VarA0.h0(objR0);
                        }
                        g0 g0VarD = androidx.compose.ui.draw.q.d(g0VarW, (Function1) objR0);
                        boolean z12 = ((i12 & 14) == 4) | ((i12 & w.Y1) == 32) | ((((i12 & 7168) ^ 3072) > 2048 && h0VarA0.R(f12)) || (i12 & 3072) == 2048) | ((((3670016 & i12) ^ 1572864) > 1048576 && h0VarA0.R(f13)) || (i12 & 1572864) == 1048576);
                        if ((((57344 & i12) ^ 24576) <= 16384 || !h0VarA0.M(j5Var3)) && (i12 & 24576) != 16384) {
                            z11 = false;
                        }
                        boolean z13 = z12 | z11;
                        Object objR02 = h0VarA0.r0();
                        if (z13 || objR02 == aVar.a()) {
                            final j5 j5Var4 = j5Var3;
                            final float f14 = f12;
                            final float f15 = f13;
                            objR02 = new Function3() { // from class: androidx.compose.material3.pulltorefresh.e
                                @Override // kotlin.jvm.functions.Function3
                                public final Object r(Object obj, Object obj2, Object obj3) {
                                    return i.j(sVar, z10, f14, f15, j5Var4, (androidx.compose.ui.layout.h1) obj, (e1) obj2, (androidx.compose.ui.unit.c) obj3);
                                }
                            };
                            h0VarA0.h0(objR02);
                        }
                        g0 g0VarC = androidx.compose.foundation.y.c(v0.a(g0VarD, (Function3) objR02), j11, j5Var3);
                        int i16 = ((i12 >> 12) & 7168) | 48;
                        androidx.compose.ui.layout.f1 f1VarK = c0.k(androidx.compose.ui.e.f31990a.i(), false);
                        int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                        z0 z0VarU = h0VarA0.u();
                        g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarC);
                        j5 j5Var5 = j5Var3;
                        g.a aVar2 = androidx.compose.ui.node.g.S;
                        Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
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
                        Function2 function2A = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK, h0VarA0, z0VarU);
                        if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                            androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                        }
                        q9.o(h0VarA0, g0VarN, aVar2.g());
                        function3.r(i0.f10045a, h0VarA0, Integer.valueOf(((i16 >> 6) & w.Y1) | 6));
                        h0VarA0.y();
                        if (j0.G()) {
                            j0.P();
                        }
                        j5Var2 = j5Var5;
                    }
                    final g0 g0Var3 = g0Var2;
                    final float f16 = f12;
                    final long j12 = j11;
                    final float f17 = f13;
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.pulltorefresh.f
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return i.m(this.f26136a, sVar, z10, g0Var3, f16, j5Var2, j12, f17, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 100663296;
                boolean z112 = true;
                if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
                }
                final g0 g0Var32 = g0Var2;
                final float f162 = f12;
                final long j122 = j11;
                final float f172 = f13;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            g0Var2 = g0Var;
            if ((i10 & 3072) == 0) {
            }
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            if ((i11 & 128) != 0) {
            }
            if ((i11 & 256) == 0) {
            }
            boolean z1122 = true;
            if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
            }
            final g0 g0Var322 = g0Var2;
            final float f1622 = f12;
            final long j1222 = j11;
            final float f1722 = f13;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        g0Var2 = g0Var;
        if ((i10 & 3072) == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        if ((i11 & 128) != 0) {
        }
        if ((i11 & 256) == 0) {
        }
        boolean z11222 = true;
        if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
        }
        final g0 g0Var3222 = g0Var2;
        final float f16222 = f12;
        final long j12222 = j11;
        final float f17222 = f13;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getContainerColor")
    public final long o(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(1066257972, i10, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.<get-containerColor> (PullToRefresh.kt:405)");
        }
        long jP0 = qj.f26453a.a(h0Var, 6).P0();
        if (j0.G()) {
            j0.P();
        }
        return jP0;
    }

    public final float q() {
        return f26159f;
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getIndicatorColor")
    public final long r(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-1441334156, i10, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.<get-indicatorColor> (PullToRefresh.kt:413)");
        }
        long jW0 = qj.f26453a.a(h0Var, 6).w0();
        if (j0.G()) {
            j0.P();
        }
        return jW0;
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getIndicatorContainerColor")
    public final long s(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-80510850, i10, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.<get-indicatorContainerColor> (PullToRefresh.kt:409)");
        }
        long jP0 = qj.f26453a.a(h0Var, 6).P0();
        if (j0.G()) {
            j0.P();
        }
        return jP0;
    }

    public final float t() {
        return f26158e;
    }

    @qd.l
    public final j5 u() {
        return f26156c;
    }

    public final float v() {
        return f26160g;
    }

    public final float w() {
        return f26157d;
    }

    @qd.l
    public final j5 x() {
        return f26155b;
    }
}