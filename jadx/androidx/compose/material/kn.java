package androidx.compose.material;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TabRow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\fJ\u0019\u0010\u0011\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001a\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001d\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010\u001f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u001e\u0010\u0019¨\u0006\"²\u0006\f\u0010 \u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010!\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material/kn;", "", "<init>", "()V", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/unit/i;", "thickness", "Landroidx/compose/ui/graphics/h2;", "color", "", "e", "(Landroidx/compose/ui/g0;FJLandroidx/compose/runtime/h0;II)V", "height", "g", "Landroidx/compose/material/fn;", "currentTabPosition", "l", "(Landroidx/compose/ui/g0;Landroidx/compose/material/fn;)Landroidx/compose/ui/g0;", "", "b", "F", "DividerOpacity", "c", "i", "()F", "DividerThickness", "d", "j", "IndicatorHeight", "k", "ScrollableTabRowPadding", "currentTabWidth", "indicatorOffset", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabRowDefaults\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,491:1\n75#2:492\n75#2:493\n110#3:494\n32#4:495\n80#5:496\n85#6:497\n85#6:498\n1047#7,6:499\n113#8:505\n113#8:506\n113#8:507\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabRowDefaults\n*L\n357#1:492\n374#1:493\n389#1:494\n406#1:495\n406#1:496\n395#1:497\n400#1:498\n406#1:499,6\n414#1:505\n417#1:506\n420#1:507\n*E\n"})
public final class kn {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f17953b = 0.12f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f17957f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final kn f17952a = new kn();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f17954c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f17955d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f17956e = 52;

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 TabRow.kt\nandroidx/compose/material/TabRowDefaults\n*L\n1#1,110:1\n390#2,3:111\n*E\n"})
    public static final class a extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ fn f17958b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(fn fnVar) {
            super(1);
            this.f17958b = fnVar;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("tabIndicatorOffset");
            n2Var.e(this.f17958b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    private kn() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(kn knVar, androidx.compose.ui.g0 g0Var, float f10, long j10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        knVar.e(g0Var, f10, j10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(kn knVar, androidx.compose.ui.g0 g0Var, float f10, long j10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        knVar.g(g0Var, f10, j10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 18533, key = -398757863, startOffset = 17838)
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.g0 m(fn fnVar, androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-398757863);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-398757863, i10, -1, "androidx.compose.material.TabRowDefaults.tabIndicatorOffset.<anonymous> (TabRow.kt:393)");
        }
        androidx.compose.runtime.d9 d9VarD = androidx.compose.animation.core.f.d(fnVar.c(), androidx.compose.animation.core.o.t(250, 0, androidx.compose.animation.core.v0.d(), 2, null), null, null, h0Var, 0, 12);
        final androidx.compose.runtime.d9 d9VarD2 = androidx.compose.animation.core.f.d(fnVar.a(), androidx.compose.animation.core.o.t(250, 0, androidx.compose.animation.core.v0.d(), 2, null), null, null, h0Var, 0, 12);
        androidx.compose.ui.g0 g0VarH = androidx.compose.foundation.layout.u9.H(androidx.compose.foundation.layout.u9.h(g0Var, 0.0f, 1, null), androidx.compose.ui.e.f31990a.g(), false, 2, null);
        boolean zM = h0Var.M(d9VarD2);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new Function1() { // from class: androidx.compose.material.in
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return kn.p(d9VarD2, (androidx.compose.ui.unit.e) obj);
                }
            };
            h0Var.h0(objR0);
        }
        androidx.compose.ui.g0 g0VarB = androidx.compose.foundation.layout.u9.B(androidx.compose.foundation.layout.q7.j(g0VarH, (Function1) objR0), n(d9VarD));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return g0VarB;
    }

    private static final float n(androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9Var) {
        return d9Var.getValue().u();
    }

    private static final float o(androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9Var) {
        return d9Var.getValue().u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.unit.r p(androidx.compose.runtime.d9 d9Var, androidx.compose.ui.unit.e eVar) {
        return androidx.compose.ui.unit.r.c((((long) eVar.f8(o(d9Var))) << 32) | (((long) 0) & 4294967295L));
    }

    @androidx.compose.runtime.internal.k0(endOffset = 16610, key = 910934799, startOffset = 16323)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public final void e(@qd.m androidx.compose.ui.g0 g0Var, float f10, long j10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        final androidx.compose.ui.g0 g0Var2;
        int i12;
        float f11;
        long jW;
        final float f12;
        final long j11;
        float f13;
        float f14;
        long j12;
        androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(910934799);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            g0Var2 = g0Var;
        } else if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i12 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                f11 = f10;
                int i14 = h0VarA0.R(f11) ? 32 : 16;
                i12 |= i14;
            } else {
                f11 = f10;
            }
            i12 |= i14;
        } else {
            f11 = f10;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            jW = j10;
            i12 |= ((i11 & 4) == 0 && h0VarA0.U(jW)) ? 256 : 128;
        } else {
            jW = j10;
        }
        if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.M(this) ? 2048 : 1024;
        }
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            h0VarA0.u0();
            if ((i10 & 1) == 0 || h0VarA0.H()) {
                androidx.compose.ui.g0 g0Var4 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                if ((i11 & 2) != 0) {
                    f13 = f17954c;
                    i12 &= -113;
                } else {
                    f13 = f11;
                }
                if ((i11 & 4) != 0) {
                    jW = androidx.compose.ui.graphics.h2.w(((androidx.compose.ui.graphics.h2) h0VarA0.f0(d7.a())).M(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                    i12 &= -897;
                }
                f14 = f13;
                j12 = jW;
                g0Var3 = g0Var4;
            } else {
                h0VarA0.E();
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
                f14 = f11;
                j12 = jW;
                g0Var3 = g0Var2;
            }
            h0VarA0.i0();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(910934799, i12, -1, "androidx.compose.material.TabRowDefaults.Divider (TabRow.kt:357)");
            }
            b8.b(g0Var3, j12, f14, 0.0f, h0VarA0, (i12 & 14) | ((i12 >> 3) & org.objectweb.asm.w.Y1) | ((i12 << 3) & 896), 8);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            g0Var2 = g0Var3;
            j11 = j12;
            f12 = f14;
        } else {
            h0VarA0.E();
            f12 = f11;
            j11 = jW;
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.gn
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return kn.f(this.f17348a, g0Var2, f12, j11, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 17147, key = 1499002201, startOffset = 16914)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public final void g(@qd.m androidx.compose.ui.g0 g0Var, float f10, long j10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        float f11;
        long jM;
        kn knVar;
        final androidx.compose.ui.g0 g0Var3;
        final float f12;
        final long j11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1499002201);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            g0Var2 = g0Var;
        } else if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i12 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                f11 = f10;
                int i14 = h0VarA0.R(f11) ? 32 : 16;
                i12 |= i14;
            } else {
                f11 = f10;
            }
            i12 |= i14;
        } else {
            f11 = f10;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            if ((i11 & 4) == 0) {
                jM = j10;
                int i15 = h0VarA0.U(jM) ? 256 : 128;
                i12 |= i15;
            } else {
                jM = j10;
            }
            i12 |= i15;
        } else {
            jM = j10;
        }
        if ((i10 & 3072) == 0) {
            knVar = this;
            i12 |= h0VarA0.M(knVar) ? 2048 : 1024;
        } else {
            knVar = this;
        }
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            h0VarA0.u0();
            if ((i10 & 1) == 0 || h0VarA0.H()) {
                g0Var3 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                if ((i11 & 2) != 0) {
                    f12 = f17955d;
                    i12 &= -113;
                } else {
                    f12 = f11;
                }
                if ((i11 & 4) != 0) {
                    jM = ((androidx.compose.ui.graphics.h2) h0VarA0.f0(d7.a())).M();
                    i12 &= -897;
                }
            } else {
                h0VarA0.E();
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
                g0Var3 = g0Var2;
                f12 = f11;
            }
            long j12 = jM;
            h0VarA0.i0();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1499002201, i12, -1, "androidx.compose.material.TabRowDefaults.Indicator (TabRow.kt:374)");
            }
            androidx.compose.foundation.layout.c0.b(androidx.compose.foundation.y.d(androidx.compose.foundation.layout.u9.i(androidx.compose.foundation.layout.u9.h(g0Var3, 0.0f, 1, null), f12), j12, null, 2, null), h0VarA0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            j11 = j12;
        } else {
            h0VarA0.E();
            g0Var3 = g0Var2;
            f12 = f11;
            j11 = jM;
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            final kn knVar2 = knVar;
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.hn
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return kn.h(this.f17490a, g0Var3, f12, j11, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final float i() {
        return f17954c;
    }

    public final float j() {
        return f17955d;
    }

    public final float k() {
        return f17956e;
    }

    @qd.l
    public final androidx.compose.ui.g0 l(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final fn fnVar) {
        return androidx.compose.ui.n.f(g0Var, androidx.compose.ui.platform.l2.e() ? new a(fnVar) : androidx.compose.ui.platform.l2.b(), new Function3() { // from class: androidx.compose.material.jn
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return kn.m(fnVar, (androidx.compose.ui.g0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
            }
        });
    }
}