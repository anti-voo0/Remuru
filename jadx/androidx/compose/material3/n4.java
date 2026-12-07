package androidx.compose.material3;

import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Card.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001aa\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0085\u0001\u0010\u0018\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001aU\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001ay\u0010\u001c\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a_\u0010\u001e\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001e\u0010\u0011\u001a\u0083\u0001\u0010\u001f\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001f\u0010\u0019¨\u0006 "}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/material3/e4;", "colors", "Landroidx/compose/material3/g4;", "elevation", "Landroidx/compose/foundation/l1;", "border", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s0;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "g", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/e4;Landroidx/compose/material3/g4;Landroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Lkotlin/Function0;", "onClick", "", "enabled", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "h", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/e4;Landroidx/compose/material3/g4;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "k", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/e4;Landroidx/compose/material3/g4;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "l", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/e4;Landroidx/compose/material3/g4;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "o", "p", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,847:1\n1282#2,6:848\n*S KotlinDebug\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardKt\n*L\n148#1:848,6\n*E\n"})
public final class n4 {

    /* JADX INFO: compiled from: Card.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardKt$Card$1\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,847:1\n87#2:848\n83#2,10:849\n94#2:889\n79#3,6:859\n86#3,3:874\n89#3,2:883\n93#3:888\n347#4,9:865\n356#4,3:885\n4206#5,6:877\n*S KotlinDebug\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardKt$Card$1\n*L\n96#1:848\n96#1:849,10\n96#1:889\n96#1:859,6\n96#1:874,3\n96#1:883,2\n96#1:888\n96#1:865,9\n96#1:885,3\n96#1:877,6\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f25084a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f25084a = function3;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-97109725, i10, -1, "androidx.compose.material3.Card.<anonymous> (Card.kt:95)");
            }
            Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f25084a;
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.y(), androidx.compose.ui.e.f31990a.u(), h0Var, 0);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar);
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
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarB, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar2.g());
            if (androidx.compose.foundation.contextmenu.e0.a(6, function3, androidx.compose.foundation.layout.u0.f10483a, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Card.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardKt$Card$3\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,847:1\n87#2:848\n83#2,10:849\n94#2:889\n79#3,6:859\n86#3,3:874\n89#3,2:883\n93#3:888\n347#4,9:865\n356#4,3:885\n4206#5,6:877\n*S KotlinDebug\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardKt$Card$3\n*L\n160#1:848\n160#1:849,10\n160#1:889\n160#1:859,6\n160#1:874,3\n160#1:883,2\n160#1:888\n160#1:865,9\n160#1:885,3\n160#1:877,6\n*E\n"})
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f25085a;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f25085a = function3;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1347531112, i10, -1, "androidx.compose.material3.Card.<anonymous> (Card.kt:159)");
            }
            Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f25085a;
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.y(), androidx.compose.ui.e.f31990a.u(), h0Var, 0);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar);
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
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarB, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar2.g());
            if (androidx.compose.foundation.contextmenu.e0.a(6, function3, androidx.compose.foundation.layout.u0.f10483a, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c4  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(@qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m e4 e4Var, @qd.m g4 g4Var, @qd.m androidx.compose.foundation.l1 l1Var, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        androidx.compose.ui.graphics.j5 j5Var2;
        e4 e4Var2;
        g4 g4VarC;
        androidx.compose.foundation.l1 l1Var2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final e4 e4Var3;
        final g4 g4Var2;
        final androidx.compose.foundation.l1 l1Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarL;
        e4 e4VarA;
        boolean z10;
        androidx.compose.ui.g0 g0Var4;
        g4 g4Var3;
        androidx.compose.foundation.l1 l1Var4;
        androidx.compose.ui.graphics.j5 j5Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1359693790);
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
                j5Var2 = j5Var;
                int i14 = h0VarA0.M(j5Var2) ? 32 : 16;
                i12 |= i14;
            } else {
                j5Var2 = j5Var;
            }
            i12 |= i14;
        } else {
            j5Var2 = j5Var;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            if ((i11 & 4) == 0) {
                e4Var2 = e4Var;
                int i15 = h0VarA0.M(e4Var2) ? 256 : 128;
                i12 |= i15;
            } else {
                e4Var2 = e4Var;
            }
            i12 |= i15;
        } else {
            e4Var2 = e4Var;
        }
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                g4VarC = g4Var;
                int i16 = h0VarA0.M(g4VarC) ? 2048 : 1024;
                i12 |= i16;
            } else {
                g4VarC = g4Var;
            }
            i12 |= i16;
        } else {
            g4VarC = g4Var;
        }
        int i17 = i11 & 16;
        if (i17 == 0) {
            if ((i10 & 24576) == 0) {
                l1Var2 = l1Var;
                i12 |= h0VarA0.M(l1Var2) ? 16384 : 8192;
            }
            if ((i11 & 32) == 0) {
                i12 |= n.c.f61245m;
            } else if ((i10 & n.c.f61245m) == 0) {
                i12 |= h0VarA0.t0(function3) ? 131072 : 65536;
            }
            if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
                j5Var3 = j5Var2;
                e4Var3 = e4Var2;
                g4Var2 = g4VarC;
                l1Var3 = l1Var;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    androidx.compose.ui.g0 g0Var5 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if ((i11 & 2) != 0) {
                        j5VarL = f4.f21888a.l(h0VarA0, 6);
                        i12 &= -113;
                    } else {
                        j5VarL = j5Var2;
                    }
                    if ((i11 & 4) != 0) {
                        e4VarA = f4.f21888a.a(h0VarA0, 6);
                        i12 &= -897;
                    } else {
                        e4VarA = e4Var2;
                    }
                    if ((i11 & 8) != 0) {
                        z10 = true;
                        g4VarC = f4.f21888a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, 1572864, 63);
                        i12 &= -7169;
                    } else {
                        z10 = true;
                    }
                    g4 g4Var4 = g4VarC;
                    g0Var4 = g0Var5;
                    g4Var3 = g4Var4;
                    if (i17 != 0) {
                        j5Var4 = j5VarL;
                        l1Var4 = null;
                    } else {
                        l1Var4 = l1Var;
                        j5Var4 = j5VarL;
                    }
                } else {
                    h0VarA0.E();
                    if ((i11 & 2) != 0) {
                        i12 &= -113;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                    }
                    g4Var3 = g4VarC;
                    l1Var4 = l1Var2;
                    g0Var4 = g0Var2;
                    j5Var4 = j5Var2;
                    e4VarA = e4Var2;
                    z10 = true;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1359693790, i12, -1, "androidx.compose.material3.Card (Card.kt:86)");
                }
                t10.c(g0Var4, j5Var4, e4VarA.a(z10), e4VarA.b(z10), 0.0f, ((androidx.compose.ui.unit.i) g4Var3.f(z10, null, h0VarA0, ((i12 >> 3) & 896) | 54).getValue()).u(), l1Var4, androidx.compose.runtime.internal.a0.e(-97109725, z10, new a(function3), h0VarA0, 54), h0VarA0, (i12 & 14) | 12582912 | (i12 & org.objectweb.asm.w.Y1) | (3670016 & (i12 << 6)), 16);
                h0VarA0 = h0VarA0;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                e4Var3 = e4VarA;
                j5Var3 = j5Var4;
                l1Var3 = l1Var4;
                g4Var2 = g4Var3;
                g0Var3 = g0Var4;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.j4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return n4.i(g0Var3, j5Var3, e4Var3, g4Var2, l1Var3, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 24576;
        l1Var2 = l1Var;
        if ((i11 & 32) == 0) {
        }
        if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f7  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m e4 e4Var, @qd.m g4 g4Var, @qd.m androidx.compose.foundation.l1 l1Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        androidx.compose.ui.graphics.j5 j5VarL;
        e4 e4Var2;
        int i14;
        androidx.compose.foundation.l1 l1Var2;
        int i15;
        androidx.compose.runtime.h0 h0Var2;
        final g4 g4Var2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final e4 e4Var3;
        final androidx.compose.foundation.l1 l1Var3;
        final androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.o7 o7VarC0;
        e4 e4VarA;
        androidx.compose.runtime.h0 h0Var3;
        boolean z13;
        int i16;
        g4 g4VarC;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.ui.graphics.j5 j5Var3;
        androidx.compose.foundation.l1 l1Var4;
        int i17;
        boolean z14;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2136075085);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i18 = i11 & 2;
        if (i18 != 0) {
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
                        j5VarL = j5Var;
                        int i19 = h0VarA0.M(j5VarL) ? 2048 : 1024;
                        i12 |= i19;
                    } else {
                        j5VarL = j5Var;
                    }
                    i12 |= i19;
                } else {
                    j5VarL = j5Var;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        e4Var2 = e4Var;
                        int i20 = h0VarA0.M(e4Var2) ? 16384 : 8192;
                        i12 |= i20;
                    } else {
                        e4Var2 = e4Var;
                    }
                    i12 |= i20;
                } else {
                    e4Var2 = e4Var;
                }
                if ((196608 & i10) == 0) {
                    i12 |= ((i11 & 32) == 0 && h0VarA0.M(g4Var)) ? 131072 : 65536;
                }
                i14 = i11 & 64;
                if (i14 == 0) {
                    if ((1572864 & i10) == 0) {
                        l1Var2 = l1Var;
                        i12 |= h0VarA0.M(l1Var2) ? 1048576 : 524288;
                    }
                    i15 = i11 & 128;
                    if (i15 == 0) {
                        i12 |= 12582912;
                    } else if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.M(jVar) ? 8388608 : 4194304;
                    }
                    if ((i11 & 256) == 0) {
                        i12 |= 100663296;
                    } else if ((i10 & 100663296) == 0) {
                        i12 |= h0VarA0.t0(function3) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    if (h0VarA0.r((38347923 & i12) == 38347922, i12 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        g4Var2 = g4Var;
                        g0Var3 = g0Var2;
                        z12 = z11;
                        j5Var2 = j5VarL;
                        e4Var3 = e4Var2;
                        l1Var3 = l1Var;
                        jVar2 = jVar;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            if (i18 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                                j5VarL = f4.f21888a.l(h0VarA0, 6);
                            }
                            if ((i11 & 16) != 0) {
                                e4VarA = f4.f21888a.a(h0VarA0, 6);
                                i12 &= -57345;
                            } else {
                                e4VarA = e4Var2;
                            }
                            if ((i11 & 32) != 0) {
                                z13 = true;
                                i16 = i15;
                                g4VarC = f4.f21888a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, 1572864, 63);
                                h0Var3 = h0VarA0;
                                i12 &= -458753;
                            } else {
                                h0Var3 = h0VarA0;
                                z13 = true;
                                i16 = i15;
                                g4VarC = g4Var;
                            }
                            androidx.compose.foundation.l1 l1Var5 = i14 != 0 ? null : l1Var;
                            if (i16 != 0) {
                                androidx.compose.ui.g0 g0Var5 = g0Var2;
                                i17 = i12;
                                jVar3 = null;
                                g0Var4 = g0Var5;
                                j5Var3 = j5VarL;
                                l1Var4 = l1Var5;
                                z14 = z11;
                                h0Var3.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(2136075085, i17, -1, "androidx.compose.material3.Card (Card.kt:145)");
                                }
                                if (jVar3 != null) {
                                    h0Var3.N(1577885006);
                                    Object objR0 = h0Var3.r0();
                                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR0 = androidx.compose.foundation.interaction.i.a();
                                        h0Var3.h0(objR0);
                                    }
                                    jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                    h0Var3.J();
                                } else {
                                    h0Var3.N(-226195799);
                                    h0Var3.J();
                                    jVar4 = jVar3;
                                }
                                h0Var2 = h0Var3;
                                t10.f(function0, g0Var4, z14, j5Var3, e4VarA.a(z14), e4VarA.b(z14), 0.0f, ((androidx.compose.ui.unit.i) g4VarC.f(z14, jVar4, h0Var3, ((i17 >> 6) & 14) | ((i17 >> 9) & 896)).getValue()).u(), l1Var4, jVar4, androidx.compose.runtime.internal.a0.e(-1347531112, z13, new b(function3), h0Var3, 54), h0Var2, (i17 & 8190) | (234881024 & (i17 << 6)), 6, 64);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                e4Var3 = e4VarA;
                                g4Var2 = g4VarC;
                                jVar2 = jVar3;
                                g0Var3 = g0Var4;
                                z12 = z14;
                                j5Var2 = j5Var3;
                                l1Var3 = l1Var4;
                            } else {
                                g0Var4 = g0Var2;
                                j5Var3 = j5VarL;
                                l1Var4 = l1Var5;
                                i17 = i12;
                                z14 = z11;
                            }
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
                            j5Var3 = j5VarL;
                            e4VarA = e4Var2;
                            z13 = true;
                            l1Var4 = l1Var2;
                            h0Var3 = h0VarA0;
                            g0Var4 = g0Var2;
                            z14 = z11;
                            g4VarC = g4Var;
                            i17 = i12;
                        }
                        jVar3 = jVar;
                        h0Var3.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        if (jVar3 != null) {
                        }
                        h0Var2 = h0Var3;
                        t10.f(function0, g0Var4, z14, j5Var3, e4VarA.a(z14), e4VarA.b(z14), 0.0f, ((androidx.compose.ui.unit.i) g4VarC.f(z14, jVar4, h0Var3, ((i17 >> 6) & 14) | ((i17 >> 9) & 896)).getValue()).u(), l1Var4, jVar4, androidx.compose.runtime.internal.a0.e(-1347531112, z13, new b(function3), h0Var3, 54), h0Var2, (i17 & 8190) | (234881024 & (i17 << 6)), 6, 64);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        e4Var3 = e4VarA;
                        g4Var2 = g4VarC;
                        jVar2 = jVar3;
                        g0Var3 = g0Var4;
                        z12 = z14;
                        j5Var2 = j5Var3;
                        l1Var3 = l1Var4;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.h4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return n4.j(function0, g0Var3, z12, j5Var2, e4Var3, g4Var2, l1Var3, jVar2, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 1572864;
                l1Var2 = l1Var;
                i15 = i11 & 128;
                if (i15 == 0) {
                }
                if ((i11 & 256) == 0) {
                }
                if (h0VarA0.r((38347923 & i12) == 38347922, i12 & 1)) {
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
            if (i14 == 0) {
            }
            l1Var2 = l1Var;
            i15 = i11 & 128;
            if (i15 == 0) {
            }
            if ((i11 & 256) == 0) {
            }
            if (h0VarA0.r((38347923 & i12) == 38347922, i12 & 1)) {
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
        if (i14 == 0) {
        }
        l1Var2 = l1Var;
        i15 = i11 & 128;
        if (i15 == 0) {
        }
        if ((i11 & 256) == 0) {
        }
        if (h0VarA0.r((38347923 & i12) == 38347922, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, e4 e4Var, g4 g4Var, androidx.compose.foundation.l1 l1Var, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        g(g0Var, j5Var, e4Var, g4Var, l1Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Function0 function0, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, e4 e4Var, g4 g4Var, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.interaction.j jVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        h(function0, g0Var, z10, j5Var, e4Var, g4Var, l1Var, jVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a6  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k(@qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m e4 e4Var, @qd.m g4 g4Var, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        androidx.compose.ui.graphics.j5 j5Var2;
        e4 e4Var2;
        g4 g4Var2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final e4 e4Var3;
        final g4 g4Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarJ;
        e4 e4VarD;
        androidx.compose.runtime.h0 h0Var3;
        androidx.compose.ui.graphics.j5 j5Var4;
        e4 e4Var4;
        g4 g4VarF;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1464672362);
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
                j5Var2 = j5Var;
                int i14 = h0VarA0.M(j5Var2) ? 32 : 16;
                i12 |= i14;
            } else {
                j5Var2 = j5Var;
            }
            i12 |= i14;
        } else {
            j5Var2 = j5Var;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            if ((i11 & 4) == 0) {
                e4Var2 = e4Var;
                int i15 = h0VarA0.M(e4Var2) ? 256 : 128;
                i12 |= i15;
            } else {
                e4Var2 = e4Var;
            }
            i12 |= i15;
        } else {
            e4Var2 = e4Var;
        }
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                g4Var2 = g4Var;
                int i16 = h0VarA0.M(g4Var2) ? 2048 : 1024;
                i12 |= i16;
            } else {
                g4Var2 = g4Var;
            }
            i12 |= i16;
        } else {
            g4Var2 = g4Var;
        }
        if ((i11 & 16) == 0) {
            if ((i10 & 24576) == 0) {
                i12 |= h0VarA0.t0(function3) ? 16384 : 8192;
            }
            if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
                h0Var2 = h0VarA0;
                h0Var2.E();
                g0Var3 = g0Var2;
                j5Var3 = j5Var2;
                e4Var3 = e4Var2;
                g4Var3 = g4Var2;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    androidx.compose.ui.g0 g0Var5 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if ((i11 & 2) != 0) {
                        j5VarJ = f4.f21888a.j(h0VarA0, 6);
                        i12 &= -113;
                    } else {
                        j5VarJ = j5Var2;
                    }
                    if ((i11 & 4) != 0) {
                        e4VarD = f4.f21888a.d(h0VarA0, 6);
                        i12 &= -897;
                    } else {
                        e4VarD = e4Var2;
                    }
                    if ((i11 & 8) != 0) {
                        h0Var3 = h0VarA0;
                        i12 &= -7169;
                        g0Var4 = g0Var5;
                        j5Var4 = j5VarJ;
                        e4Var4 = e4VarD;
                        g4VarF = f4.f21888a.f(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, h0Var3, 1572864, 63);
                    } else {
                        h0Var3 = h0VarA0;
                        j5Var4 = j5VarJ;
                        e4Var4 = e4VarD;
                        g4VarF = g4Var2;
                        g0Var4 = g0Var5;
                    }
                } else {
                    h0VarA0.E();
                    if ((i11 & 2) != 0) {
                        i12 &= -113;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                    }
                    j5Var4 = j5Var2;
                    e4Var4 = e4Var2;
                    g4VarF = g4Var2;
                    h0Var3 = h0VarA0;
                    g0Var4 = g0Var2;
                }
                h0Var3.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1464672362, i12, -1, "androidx.compose.material3.ElevatedCard (Card.kt:197)");
                }
                androidx.compose.runtime.h0 h0Var4 = h0Var3;
                g(g0Var4, j5Var4, e4Var4, g4VarF, null, function3, h0Var4, (i12 & 14) | 24576 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168) | ((i12 << 3) & org.objectweb.asm.w.f117652d), 0);
                h0Var2 = h0Var4;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                g0Var3 = g0Var4;
                j5Var3 = j5Var4;
                e4Var3 = e4Var4;
                g4Var3 = g4VarF;
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.l4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return n4.m(g0Var3, j5Var3, e4Var3, g4Var3, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 24576;
        if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0103  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m e4 e4Var, @qd.m g4 g4Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0<Unit> function02;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        androidx.compose.ui.graphics.j5 j5VarJ;
        e4 e4Var2;
        g4 g4VarF;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final e4 e4Var3;
        final g4 g4Var2;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        e4 e4VarD;
        androidx.compose.runtime.h0 h0Var3;
        e4 e4Var4;
        boolean z13;
        androidx.compose.ui.graphics.j5 j5Var3;
        g4 g4Var3;
        androidx.compose.runtime.h0 h0Var4;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-129138571);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function02 = function0;
        } else if ((i10 & 6) == 0) {
            function02 = function0;
            i12 = (h0VarA0.t0(function02) ? 4 : 2) | i10;
        } else {
            function02 = function0;
            i12 = i10;
        }
        int i15 = i11 & 2;
        if (i15 != 0) {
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
                        j5VarJ = j5Var;
                        int i16 = h0VarA0.M(j5VarJ) ? 2048 : 1024;
                        i12 |= i16;
                    } else {
                        j5VarJ = j5Var;
                    }
                    i12 |= i16;
                } else {
                    j5VarJ = j5Var;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        e4Var2 = e4Var;
                        int i17 = h0VarA0.M(e4Var2) ? 16384 : 8192;
                        i12 |= i17;
                    } else {
                        e4Var2 = e4Var;
                    }
                    i12 |= i17;
                } else {
                    e4Var2 = e4Var;
                }
                if ((196608 & i10) == 0) {
                    if ((i11 & 32) == 0) {
                        g4VarF = g4Var;
                        int i18 = h0VarA0.M(g4VarF) ? 131072 : 65536;
                        i12 |= i18;
                    } else {
                        g4VarF = g4Var;
                    }
                    i12 |= i18;
                } else {
                    g4VarF = g4Var;
                }
                i14 = i11 & 64;
                if (i14 != 0) {
                    i12 |= 1572864;
                } else {
                    if ((i10 & 1572864) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 1048576 : 524288;
                    }
                    if ((i11 & 128) != 0) {
                        if ((i10 & 12582912) == 0) {
                            i12 |= h0VarA0.t0(function3) ? 8388608 : 4194304;
                        }
                        if (h0VarA0.r((4793491 & i12) != 4793490, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                if (i15 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if ((i11 & 8) != 0) {
                                    i12 &= -7169;
                                    j5VarJ = f4.f21888a.j(h0VarA0, 6);
                                }
                                if ((i11 & 16) != 0) {
                                    e4VarD = f4.f21888a.d(h0VarA0, 6);
                                    i12 &= -57345;
                                } else {
                                    e4VarD = e4Var2;
                                }
                                if ((i11 & 32) != 0) {
                                    h0Var3 = h0VarA0;
                                    i12 &= -458753;
                                    g4VarF = f4.f21888a.f(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, h0Var3, 1572864, 63);
                                } else {
                                    h0Var3 = h0VarA0;
                                }
                                if (i14 != 0) {
                                    e4Var4 = e4VarD;
                                    z13 = z11;
                                    j5Var3 = j5VarJ;
                                    g4Var3 = g4VarF;
                                    h0Var4 = h0Var3;
                                    jVar4 = null;
                                } else {
                                    e4Var4 = e4VarD;
                                    z13 = z11;
                                    j5Var3 = j5VarJ;
                                    g4Var3 = g4VarF;
                                    h0Var4 = h0Var3;
                                    jVar4 = jVar;
                                }
                                g0Var4 = g0Var2;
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
                                h0Var4 = h0VarA0;
                                j5Var3 = j5VarJ;
                                e4Var4 = e4Var2;
                                g4Var3 = g4VarF;
                                jVar4 = jVar2;
                                g0Var4 = g0Var2;
                                z13 = z11;
                            }
                            h0Var4.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-129138571, i12, -1, "androidx.compose.material3.ElevatedCard (Card.kt:250)");
                            }
                            int i19 = i12 << 3;
                            h(function02, g0Var4, z13, j5Var3, e4Var4, g4Var3, null, jVar4, function3, h0Var4, (i12 & 14) | 1572864 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (29360128 & i19) | (i19 & 234881024), 0);
                            androidx.compose.foundation.interaction.j jVar5 = jVar4;
                            h0Var2 = h0Var4;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            jVar3 = jVar5;
                            g0Var3 = g0Var4;
                            z12 = z13;
                            j5Var2 = j5Var3;
                            e4Var3 = e4Var4;
                            g4Var2 = g4Var3;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var3 = g0Var2;
                            z12 = z11;
                            j5Var2 = j5VarJ;
                            e4Var3 = e4Var2;
                            g4Var2 = g4VarF;
                            jVar3 = jVar;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.k4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return n4.n(function0, g0Var3, z12, j5Var2, e4Var3, g4Var2, jVar3, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 12582912;
                    if (h0VarA0.r((4793491 & i12) != 4793490, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                jVar2 = jVar;
                if ((i11 & 128) != 0) {
                }
                if (h0VarA0.r((4793491 & i12) != 4793490, i12 & 1)) {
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
            jVar2 = jVar;
            if ((i11 & 128) != 0) {
            }
            if (h0VarA0.r((4793491 & i12) != 4793490, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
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
        jVar2 = jVar;
        if ((i11 & 128) != 0) {
        }
        if (h0VarA0.r((4793491 & i12) != 4793490, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, e4 e4Var, g4 g4Var, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        k(g0Var, j5Var, e4Var, g4Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Function0 function0, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, e4 e4Var, g4 g4Var, androidx.compose.foundation.interaction.j jVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        l(function0, g0Var, z10, j5Var, e4Var, g4Var, jVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c7  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o(@qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m e4 e4Var, @qd.m g4 g4Var, @qd.m androidx.compose.foundation.l1 l1Var, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        androidx.compose.ui.graphics.j5 j5Var2;
        e4 e4Var2;
        g4 g4VarP;
        androidx.compose.foundation.l1 l1Var2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final e4 e4Var3;
        final g4 g4Var2;
        final androidx.compose.foundation.l1 l1Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarK;
        e4 e4VarN;
        int i13;
        boolean z10;
        androidx.compose.runtime.h0 h0Var3;
        androidx.compose.foundation.l1 l1Var4;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.ui.graphics.j5 j5Var4;
        e4 e4Var4;
        g4 g4Var3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1945643296);
        int i14 = i11 & 1;
        if (i14 != 0) {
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
                j5Var2 = j5Var;
                int i15 = h0VarA0.M(j5Var2) ? 32 : 16;
                i12 |= i15;
            } else {
                j5Var2 = j5Var;
            }
            i12 |= i15;
        } else {
            j5Var2 = j5Var;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            if ((i11 & 4) == 0) {
                e4Var2 = e4Var;
                int i16 = h0VarA0.M(e4Var2) ? 256 : 128;
                i12 |= i16;
            } else {
                e4Var2 = e4Var;
            }
            i12 |= i16;
        } else {
            e4Var2 = e4Var;
        }
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                g4VarP = g4Var;
                int i17 = h0VarA0.M(g4VarP) ? 2048 : 1024;
                i12 |= i17;
            } else {
                g4VarP = g4Var;
            }
            i12 |= i17;
        } else {
            g4VarP = g4Var;
        }
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                l1Var2 = l1Var;
                int i18 = h0VarA0.M(l1Var2) ? 16384 : 8192;
                i12 |= i18;
            } else {
                l1Var2 = l1Var;
            }
            i12 |= i18;
        } else {
            l1Var2 = l1Var;
        }
        if ((i11 & 32) == 0) {
            if ((i10 & n.c.f61245m) == 0) {
                i12 |= h0VarA0.t0(function3) ? 131072 : 65536;
            }
            if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                h0Var2 = h0VarA0;
                h0Var2.E();
                g0Var3 = g0Var2;
                j5Var3 = j5Var2;
                e4Var3 = e4Var2;
                g4Var2 = g4VarP;
                l1Var3 = l1Var;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    androidx.compose.ui.g0 g0Var5 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if ((i11 & 2) != 0) {
                        j5VarK = f4.f21888a.k(h0VarA0, 6);
                        i12 &= -113;
                    } else {
                        j5VarK = j5Var2;
                    }
                    if ((i11 & 4) != 0) {
                        e4VarN = f4.f21888a.n(h0VarA0, 6);
                        i12 &= -897;
                    } else {
                        e4VarN = e4Var2;
                    }
                    if ((i11 & 8) != 0) {
                        h0Var3 = h0VarA0;
                        i13 = 1;
                        i12 &= -7169;
                        z10 = false;
                        g4VarP = f4.f21888a.p(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, h0Var3, 1572864, 63);
                    } else {
                        i13 = 1;
                        z10 = false;
                        h0Var3 = h0VarA0;
                    }
                    if ((i11 & 16) != 0) {
                        androidx.compose.foundation.l1 l1VarM = f4.f21888a.m(z10, h0Var3, 48, i13);
                        i12 &= -57345;
                        g0Var4 = g0Var5;
                        j5Var4 = j5VarK;
                        e4Var4 = e4VarN;
                        l1Var4 = l1VarM;
                    } else {
                        l1Var4 = l1Var;
                        g0Var4 = g0Var5;
                        j5Var4 = j5VarK;
                        e4Var4 = e4VarN;
                    }
                    g4Var3 = g4VarP;
                } else {
                    h0VarA0.E();
                    if ((i11 & 2) != 0) {
                        i12 &= -113;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                    }
                    j5Var4 = j5Var2;
                    e4Var4 = e4Var2;
                    g4Var3 = g4VarP;
                    l1Var4 = l1Var2;
                    h0Var3 = h0VarA0;
                    g0Var4 = g0Var2;
                }
                h0Var3.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1945643296, i12, -1, "androidx.compose.material3.OutlinedCard (Card.kt:298)");
                }
                androidx.compose.runtime.h0 h0Var4 = h0Var3;
                g(g0Var4, j5Var4, e4Var4, g4Var3, l1Var4, function3, h0Var4, 524286 & i12, 0);
                h0Var2 = h0Var4;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                g0Var3 = g0Var4;
                j5Var3 = j5Var4;
                e4Var3 = e4Var4;
                g4Var2 = g4Var3;
                l1Var3 = l1Var4;
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.i4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return n4.q(g0Var3, j5Var3, e4Var3, g4Var2, l1Var3, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= n.c.f61245m;
        if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00f6  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void p(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m e4 e4Var, @qd.m g4 g4Var, @qd.m androidx.compose.foundation.l1 l1Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        androidx.compose.ui.graphics.j5 j5VarK;
        e4 e4VarN;
        g4 g4VarP;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final e4 e4Var2;
        final g4 g4Var2;
        final androidx.compose.foundation.l1 l1Var2;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0Var3;
        int i15;
        int i16;
        androidx.compose.foundation.l1 l1VarM;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.foundation.l1 l1Var3;
        androidx.compose.ui.g0 g0Var4;
        boolean z13;
        androidx.compose.ui.graphics.j5 j5Var3;
        e4 e4Var3;
        g4 g4Var3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1401605899);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 != 0) {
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
                        j5VarK = j5Var;
                        int i18 = h0VarA0.M(j5VarK) ? 2048 : 1024;
                        i12 |= i18;
                    } else {
                        j5VarK = j5Var;
                    }
                    i12 |= i18;
                } else {
                    j5VarK = j5Var;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        e4VarN = e4Var;
                        int i19 = h0VarA0.M(e4VarN) ? 16384 : 8192;
                        i12 |= i19;
                    } else {
                        e4VarN = e4Var;
                    }
                    i12 |= i19;
                } else {
                    e4VarN = e4Var;
                }
                if ((196608 & i10) == 0) {
                    if ((i11 & 32) == 0) {
                        g4VarP = g4Var;
                        int i20 = h0VarA0.M(g4VarP) ? 131072 : 65536;
                        i12 |= i20;
                    } else {
                        g4VarP = g4Var;
                    }
                    i12 |= i20;
                } else {
                    g4VarP = g4Var;
                }
                if ((1572864 & i10) == 0) {
                    i12 |= ((i11 & 64) == 0 && h0VarA0.M(l1Var)) ? 1048576 : 524288;
                }
                i14 = i11 & 128;
                if (i14 != 0) {
                    i12 |= 12582912;
                } else {
                    if ((12582912 & i10) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 8388608 : 4194304;
                    }
                    if ((i11 & 256) != 0) {
                        if ((i10 & 100663296) == 0) {
                            i12 |= h0VarA0.t0(function3) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                if (i17 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if ((i11 & 8) != 0) {
                                    i12 &= -7169;
                                    j5VarK = f4.f21888a.k(h0VarA0, 6);
                                }
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                    e4VarN = f4.f21888a.n(h0VarA0, 6);
                                }
                                if ((i11 & 32) != 0) {
                                    i15 = 0;
                                    i16 = i14;
                                    h0Var3 = h0VarA0;
                                    i12 &= -458753;
                                    g4VarP = f4.f21888a.p(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, 1572864, 63);
                                } else {
                                    h0Var3 = h0VarA0;
                                    i15 = 0;
                                    i16 = i14;
                                }
                                if ((i11 & 64) != 0) {
                                    l1VarM = f4.f21888a.m(z11, h0Var3, ((i12 >> 6) & 14) | 48, i15);
                                    i12 &= -3670017;
                                } else {
                                    l1VarM = l1Var;
                                }
                                if (i16 != 0) {
                                    l1Var3 = l1VarM;
                                    jVar4 = null;
                                } else {
                                    jVar4 = jVar;
                                    l1Var3 = l1VarM;
                                }
                                g0Var4 = g0Var2;
                                z13 = z11;
                                j5Var3 = j5VarK;
                                e4Var3 = e4VarN;
                                g4Var3 = g4VarP;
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
                                if ((i11 & 64) != 0) {
                                    i12 &= -3670017;
                                }
                                l1Var3 = l1Var;
                                h0Var3 = h0VarA0;
                                g0Var4 = g0Var2;
                                z13 = z11;
                                e4Var3 = e4VarN;
                                g4Var3 = g4VarP;
                                jVar4 = jVar2;
                                j5Var3 = j5VarK;
                            }
                            h0Var3.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1401605899, i12, -1, "androidx.compose.material3.OutlinedCard (Card.kt:353)");
                            }
                            h0Var2 = h0Var3;
                            h(function0, g0Var4, z13, j5Var3, e4Var3, g4Var3, l1Var3, jVar4, function3, h0Var2, i12 & 268435454, 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var4;
                            z12 = z13;
                            j5Var2 = j5Var3;
                            e4Var2 = e4Var3;
                            g4Var2 = g4Var3;
                            l1Var2 = l1Var3;
                            jVar3 = jVar4;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var3 = g0Var2;
                            z12 = z11;
                            j5Var2 = j5VarK;
                            e4Var2 = e4VarN;
                            g4Var2 = g4VarP;
                            l1Var2 = l1Var;
                            jVar3 = jVar;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.m4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return n4.r(function0, g0Var3, z12, j5Var2, e4Var2, g4Var2, l1Var2, jVar3, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 100663296;
                    if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                jVar2 = jVar;
                if ((i11 & 256) != 0) {
                }
                if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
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
            if ((1572864 & i10) == 0) {
            }
            i14 = i11 & 128;
            if (i14 != 0) {
            }
            jVar2 = jVar;
            if ((i11 & 256) != 0) {
            }
            if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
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
        if ((1572864 & i10) == 0) {
        }
        i14 = i11 & 128;
        if (i14 != 0) {
        }
        jVar2 = jVar;
        if ((i11 & 256) != 0) {
        }
        if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, e4 e4Var, g4 g4Var, androidx.compose.foundation.l1 l1Var, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        o(g0Var, j5Var, e4Var, g4Var, l1Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(Function0 function0, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, e4 e4Var, g4 g4Var, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.interaction.j jVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        p(function0, g0Var, z10, j5Var, e4Var, g4Var, l1Var, jVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}