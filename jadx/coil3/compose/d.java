package coil3.compose;

import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.z0;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.layout.e1;
import androidx.compose.ui.layout.f1;
import androidx.compose.ui.layout.g1;
import androidx.compose.ui.layout.h1;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import coil3.compose.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AsyncImage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aß\u0001\u0010 \u001a\u00020\u000e2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b \u0010!\u001a¡\u0001\u0010%\u001a\u00020\u000e2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0\f2\u0016\b\u0002\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b%\u0010&\u001a\u0085\u0001\u0010)\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0\f2\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b)\u0010*\u001aS\u0010-\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010,\u001a\u00020+2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b-\u0010.¨\u0006/"}, d2 = {"", "model", "", "contentDescription", "Lcoil3/t;", "imageLoader", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/painter/e;", "placeholder", "error", "fallback", "Lkotlin/Function1;", "Lcoil3/compose/g$c$c;", "", "onLoading", "Lcoil3/compose/g$c$d;", "onSuccess", "Lcoil3/compose/g$c$b;", "onError", "Landroidx/compose/ui/e;", "alignment", "Landroidx/compose/ui/layout/n;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "Landroidx/compose/ui/graphics/c3;", "filterQuality", "", "clipToBounds", "d", "(Ljava/lang/Object;Ljava/lang/String;Lcoil3/t;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/graphics/painter/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;IZLandroidx/compose/runtime/h0;III)V", "Lcoil3/compose/g$c;", "transform", "onState", "e", "(Ljava/lang/Object;Ljava/lang/String;Lcoil3/t;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;IZLandroidx/compose/runtime/h0;III)V", "Lcoil3/compose/internal/a;", "state", "c", "(Lcoil3/compose/internal/a;Ljava/lang/String;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;IZLandroidx/compose/runtime/h0;II)V", "Lcoil3/compose/g;", "painter", "g", "(Landroidx/compose/ui/g0;Lcoil3/compose/g;Ljava/lang/String;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;ZLandroidx/compose/runtime/h0;I)V", "coil-compose-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAsyncImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncImage.kt\ncoil3/compose/AsyncImageKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,214:1\n1#2:215\n1225#3,6:216\n124#4,6:222\n131#4,5:237\n136#4:248\n138#4:251\n289#5,9:228\n298#5,2:249\n4032#6,6:242\n*S KotlinDebug\n*F\n+ 1 AsyncImage.kt\ncoil3/compose/AsyncImageKt\n*L\n210#1:216,6\n197#1:222,6\n197#1:237,5\n197#1:248\n197#1:251\n197#1:228,9\n197#1:249,2\n197#1:242,6\n*E\n"})
public final class d {

    /* JADX INFO: compiled from: AsyncImage.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f68695a = new a();

        a() {
        }

        public static Unit f(t2.a aVar) {
            return Unit.f107790a;
        }

        private static final Unit g(t2.a aVar) {
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final g1 a(h1 h1Var, List<? extends e1> list, long j10) {
            return h1.h8(h1Var, androidx.compose.ui.unit.c.r(j10), androidx.compose.ui.unit.c.q(j10), null, new c(), 4, null);
        }
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void c(coil3.compose.internal.a aVar, final String str, final androidx.compose.ui.g0 g0Var, final Function1<? super g.c, ? extends g.c> function1, final Function1<? super g.c, Unit> function12, final androidx.compose.ui.e eVar, final androidx.compose.ui.layout.n nVar, final float f10, final i2 i2Var, final int i10, final boolean z10, androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        coil3.compose.internal.a aVar2;
        int i13;
        Function1<? super g.c, ? extends g.c> function13;
        Function1<? super g.c, Unit> function14;
        int i14;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1236588022);
        if ((i11 & 6) == 0) {
            aVar2 = aVar;
            i13 = (h0VarA0.M(aVar2) ? 4 : 2) | i11;
        } else {
            aVar2 = aVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= h0VarA0.M(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= h0VarA0.M(g0Var) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            function13 = function1;
            i13 |= h0VarA0.t0(function13) ? 2048 : 1024;
        } else {
            function13 = function1;
        }
        if ((i11 & 24576) == 0) {
            function14 = function12;
            i13 |= h0VarA0.t0(function14) ? 16384 : 8192;
        } else {
            function14 = function12;
        }
        if ((196608 & i11) == 0) {
            i13 |= h0VarA0.M(eVar) ? 131072 : 65536;
        }
        if ((1572864 & i11) == 0) {
            i13 |= h0VarA0.M(nVar) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i13 |= h0VarA0.R(f10) ? 8388608 : 4194304;
        }
        if ((100663296 & i11) == 0) {
            i13 |= h0VarA0.M(i2Var) ? 67108864 : 33554432;
        }
        if ((805306368 & i11) == 0) {
            i13 |= h0VarA0.T(i10) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i14 = i12 | (h0VarA0.P(z10) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if ((i13 & 306783379) == 306783378 && (i14 & 3) == 2 && h0VarA0.n()) {
            h0VarA0.E();
        } else {
            if (j0.G()) {
                j0.Q(1236588022, i13, i14, "coil3.compose.AsyncImage (AsyncImage.kt:151)");
            }
            coil3.request.f fVarN = coil3.compose.internal.i.n(aVar2.b(), nVar, h0VarA0, (i13 >> 15) & org.objectweb.asm.w.Y1);
            int i15 = i13 >> 6;
            int i16 = i15 & 57344;
            int i17 = i14;
            int i18 = i13;
            g gVarC = h.c(fVarN, aVar2.a(), function13, function14, nVar, i10, h0VarA0, ((i13 >> 3) & 8064) | i16 | ((i13 >> 12) & org.objectweb.asm.w.f117652d), 0);
            coil3.size.k kVarA = fVarN.A();
            g(kVarA instanceof m ? g0Var.w3((androidx.compose.ui.g0) kVarA) : g0Var, gVarC, str, eVar, nVar, f10, i2Var, z10, h0VarA0, (i15 & 3670016) | ((i18 << 3) & 896) | (i15 & 7168) | i16 | (i15 & org.objectweb.asm.w.f117652d) | ((i17 << 21) & 29360128));
            h0VarA0 = h0VarA0;
            if (j0.G()) {
                j0.P();
            }
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            final coil3.compose.internal.a aVar3 = aVar2;
            ((m6) o7VarC0).a(new Function2() { // from class: coil3.compose.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return d.f(aVar3, str, g0Var, function1, function12, eVar, nVar, f10, i2Var, i10, z10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @androidx.compose.runtime.q
    public static final void d(@qd.m Object obj, @qd.m String str, @qd.l coil3.t tVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.painter.e eVar, @qd.m androidx.compose.ui.graphics.painter.e eVar2, @qd.m androidx.compose.ui.graphics.painter.e eVar3, @qd.m Function1<? super g.c.C0683c, Unit> function1, @qd.m Function1<? super g.c.d, Unit> function12, @qd.m Function1<? super g.c.b, Unit> function13, @qd.m androidx.compose.ui.e eVar4, @qd.m androidx.compose.ui.layout.n nVar, float f10, @qd.m i2 i2Var, int i10, boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12, int i13) {
        boolean z11;
        androidx.compose.ui.g0 g0Var2 = (i13 & 8) != 0 ? androidx.compose.ui.g0.O : g0Var;
        androidx.compose.ui.graphics.painter.e eVar5 = (i13 & 16) != 0 ? null : eVar;
        androidx.compose.ui.graphics.painter.e eVar6 = (i13 & 32) != 0 ? null : eVar2;
        androidx.compose.ui.graphics.painter.e eVar7 = (i13 & 64) != 0 ? eVar6 : eVar3;
        Function1<? super g.c.C0683c, Unit> function14 = (i13 & 128) != 0 ? null : function1;
        Function1<? super g.c.d, Unit> function15 = (i13 & 256) != 0 ? null : function12;
        Function1<? super g.c.b, Unit> function16 = (i13 & 512) != 0 ? null : function13;
        androidx.compose.ui.e eVarI = (i13 & 1024) != 0 ? androidx.compose.ui.e.f31990a.i() : eVar4;
        androidx.compose.ui.layout.n nVarI = (i13 & 2048) != 0 ? androidx.compose.ui.layout.n.f34236a.i() : nVar;
        float f11 = (i13 & 4096) != 0 ? 1.0f : f10;
        i2 i2Var2 = (i13 & 8192) == 0 ? i2Var : null;
        int iB = (i13 & 16384) != 0 ? androidx.compose.ui.graphics.drawscope.f.R.b() : i10;
        boolean z12 = (i13 & 32768) != 0 ? true : z10;
        if (j0.G()) {
            z11 = z12;
            j0.Q(-1128374444, i11, i12, "coil3.compose.AsyncImage (AsyncImage.kt:71)");
        } else {
            z11 = z12;
        }
        int i14 = i11 >> 3;
        int i15 = i12 << 15;
        c(coil3.compose.internal.i.d(obj, tVar, h0Var, (i11 & 14) | (i14 & org.objectweb.asm.w.Y1)), str, g0Var2, coil3.compose.internal.i.v(eVar5, eVar6, eVar7), coil3.compose.internal.i.k(function14, function15, function16), eVarI, nVarI, f11, i2Var2, iB, z11, h0Var, (i11 & org.objectweb.asm.w.Y1) | (i14 & 896) | (458752 & i15) | (3670016 & i15) | (29360128 & i15) | (234881024 & i15) | (i15 & 1879048192), (i12 >> 15) & 14);
        if (j0.G()) {
            j0.P();
        }
    }

    @androidx.compose.runtime.q
    public static final void e(@qd.m Object obj, @qd.m String str, @qd.l coil3.t tVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function1<? super g.c, ? extends g.c> function1, @qd.m Function1<? super g.c, Unit> function12, @qd.m androidx.compose.ui.e eVar, @qd.m androidx.compose.ui.layout.n nVar, float f10, @qd.m i2 i2Var, int i10, boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12, int i13) {
        Function1<? super g.c, ? extends g.c> function13;
        androidx.compose.ui.g0 g0Var2 = (i13 & 8) != 0 ? androidx.compose.ui.g0.O : g0Var;
        if ((i13 & 16) != 0) {
            g.f68726x.getClass();
            function13 = g.f68728z;
        } else {
            function13 = function1;
        }
        Function1<? super g.c, Unit> function14 = (i13 & 32) != 0 ? null : function12;
        androidx.compose.ui.e eVarI = (i13 & 64) != 0 ? androidx.compose.ui.e.f31990a.i() : eVar;
        androidx.compose.ui.layout.n nVarI = (i13 & 128) != 0 ? androidx.compose.ui.layout.n.f34236a.i() : nVar;
        float f11 = (i13 & 256) != 0 ? 1.0f : f10;
        i2 i2Var2 = (i13 & 512) != 0 ? null : i2Var;
        int iB = (i13 & 1024) != 0 ? androidx.compose.ui.graphics.drawscope.f.R.b() : i10;
        boolean z11 = (i13 & 2048) != 0 ? true : z10;
        if (j0.G()) {
            j0.Q(40041566, i11, i12, "coil3.compose.AsyncImage (AsyncImage.kt:124)");
        }
        int i14 = i11 >> 3;
        c(coil3.compose.internal.i.d(obj, tVar, h0Var, (i11 & 14) | (i14 & org.objectweb.asm.w.Y1)), str, g0Var2, function13, function14, eVarI, nVarI, f11, i2Var2, iB, z11, h0Var, (i11 & org.objectweb.asm.w.Y1) | (i14 & 896) | (i14 & 7168) | (57344 & i14) | (458752 & i14) | (3670016 & i14) | (29360128 & i14) | (234881024 & i14) | ((i12 << 27) & 1879048192), (i12 >> 3) & 14);
        if (j0.G()) {
            j0.P();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(coil3.compose.internal.a aVar, String str, androidx.compose.ui.g0 g0Var, Function1 function1, Function1 function12, androidx.compose.ui.e eVar, androidx.compose.ui.layout.n nVar, float f10, i2 i2Var, int i10, boolean z10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        c(aVar, str, g0Var, function1, function12, eVar, nVar, f10, i2Var, i10, z10, h0Var, n6.a(i11 | 1), n6.a(i12));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void g(final androidx.compose.ui.g0 g0Var, final g gVar, final String str, final androidx.compose.ui.e eVar, final androidx.compose.ui.layout.n nVar, final float f10, final i2 i2Var, final boolean z10, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-237738007);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(gVar) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= h0VarA0.M(str) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.M(eVar) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.M(nVar) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.R(f10) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.M(i2Var) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= h0VarA0.P(z10) ? 8388608 : 4194304;
        }
        if ((4793491 & i11) == 4793490 && h0VarA0.n()) {
            h0VarA0.E();
        } else {
            if (j0.G()) {
                j0.Q(-237738007, i11, -1, "coil3.compose.Content (AsyncImage.kt:196)");
            }
            androidx.compose.ui.g0 g0VarG = coil3.compose.internal.i.g(g0Var, str);
            if (z10) {
                g0VarG = androidx.compose.ui.draw.l.b(g0VarG);
            }
            androidx.compose.ui.g0 g0VarW3 = g0VarG.w3(new coil3.compose.internal.b(gVar, eVar, nVar, f10, i2Var));
            Object objR0 = h0VarA0.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = a.f68695a;
                h0VarA0.h0(objR0);
            }
            f1 f1Var = (f1) objR0;
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarW3);
            z0 z0VarU = h0VarA0.u();
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0 function0B = aVar.b();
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
            q9.o(h0VarA0, f1Var, aVar.f());
            q9.o(h0VarA0, z0VarU, aVar.h());
            q9.o(h0VarA0, g0VarN, aVar.g());
            Function2 function2C = aVar.c();
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2C);
            }
            h0VarA0.y();
            if (j0.G()) {
                j0.P();
            }
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: coil3.compose.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return d.h(g0Var, gVar, str, eVar, nVar, f10, i2Var, z10, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(androidx.compose.ui.g0 g0Var, g gVar, String str, androidx.compose.ui.e eVar, androidx.compose.ui.layout.n nVar, float f10, i2 i2Var, boolean z10, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        g(g0Var, gVar, str, eVar, nVar, f10, i2Var, z10, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }
}