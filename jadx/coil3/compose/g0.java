package coil3.compose;

import androidx.compose.foundation.layout.m0;
import androidx.compose.foundation.layout.n0;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.t8;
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
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SubcomposeAsyncImage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aÉ\u0002\u0010%\u001a\u00020\u000e2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2&\b\u0002\u0010\u0011\u001a \u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u00102&\b\u0002\u0010\u0013\u001a \u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u00102&\b\u0002\u0010\u0015\u001a \u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u00102\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\b2\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e\u0018\u00010\b2\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000e\u0018\u00010\b2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b%\u0010&\u001a¿\u0001\u0010)\u001a\u00020\u000e2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0016\b\u0002\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0018\u00010\b2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#2\u001c\u0010(\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b)\u0010*\u001a¥\u0001\u0010-\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020+2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0018\u00010\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u001c\u0010(\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0003¢\u0006\u0004\b-\u0010.\u001ag\u00101\u001a\u00020\u000e*\u00020\f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u00100\u001a\u00020/2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b1\u00102\u001a\u0097\u0001\u00103\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u00102$\u0010\u0011\u001a \u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u00102$\u0010\u0013\u001a \u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u00102$\u0010\u0015\u001a \u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0003¢\u0006\u0004\b3\u00104¨\u00065"}, d2 = {"", "model", "", "contentDescription", "Lcoil3/t;", "imageLoader", "Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function1;", "Lcoil3/compose/g$c;", "transform", "Lkotlin/Function2;", "Lcoil3/compose/i0;", "Lcoil3/compose/g$c$c;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/runtime/q;", "loading", "Lcoil3/compose/g$c$d;", "success", "Lcoil3/compose/g$c$b;", "error", "onLoading", "onSuccess", "onError", "Landroidx/compose/ui/e;", "alignment", "Landroidx/compose/ui/layout/n;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "Landroidx/compose/ui/graphics/c3;", "filterQuality", "", "clipToBounds", "c", "(Ljava/lang/Object;Ljava/lang/String;Lcoil3/t;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;IZLandroidx/compose/runtime/h0;III)V", "onState", "content", "d", "(Ljava/lang/Object;Ljava/lang/String;Lcoil3/t;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;IZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V", "Lcoil3/compose/internal/a;", "state", "e", "(Lcoil3/compose/internal/a;Ljava/lang/String;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;IZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V", "Landroidx/compose/ui/graphics/painter/e;", "painter", "f", "(Lcoil3/compose/i0;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/painter/e;Ljava/lang/String;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;ZLandroidx/compose/runtime/h0;II)V", "i", "(Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function4;)Lkotlin/jvm/functions/Function3;", "coil-compose-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSubcomposeAsyncImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeAsyncImage.kt\ncoil3/compose/SubcomposeAsyncImageKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,329:1\n71#2,3:330\n74#2:361\n78#2:365\n78#3,6:333\n85#3,4:348\n89#3,2:358\n93#3:364\n124#3,6:373\n131#3,5:388\n136#3:399\n138#3:402\n368#4,9:339\n377#4:360\n378#4,2:362\n289#4,9:379\n298#4,2:400\n4032#5,6:352\n4032#5,6:393\n1#6:366\n1225#7,6:367\n*S KotlinDebug\n*F\n+ 1 SubcomposeAsyncImage.kt\ncoil3/compose/SubcomposeAsyncImageKt\n*L\n190#1:330,3\n190#1:361\n190#1:365\n190#1:333,6\n190#1:348,4\n190#1:358,2\n190#1:364\n278#1:373,6\n278#1:388,5\n278#1:399\n278#1:402\n190#1:339,9\n190#1:360\n190#1:362,2\n278#1:379,9\n278#1:400,2\n190#1:352,6\n278#1:393,6\n291#1:367,6\n*E\n"})
public final class g0 {

    /* JADX INFO: compiled from: SubcomposeAsyncImage.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<n0, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ coil3.size.k f68783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3<i0, androidx.compose.runtime.h0, Integer, Unit> f68784b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g f68785c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f68786d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f68787e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.n f68788f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ float f68789g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ i2 f68790h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f68791i;

        /* JADX WARN: Multi-variable type inference failed */
        a(coil3.size.k kVar, Function3<? super i0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, g gVar, String str, androidx.compose.ui.e eVar, androidx.compose.ui.layout.n nVar, float f10, i2 i2Var, boolean z10) {
            this.f68783a = kVar;
            this.f68784b = function3;
            this.f68785c = gVar;
            this.f68786d = str;
            this.f68787e = eVar;
            this.f68788f = nVar;
            this.f68789g = f10;
            this.f68790h = i2Var;
            this.f68791i = z10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(n0 n0Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if ((i10 & 6) == 0) {
                i10 |= h0Var.M(n0Var) ? 4 : 2;
            }
            if ((i10 & 19) == 18 && h0Var.n()) {
                h0Var.E();
                return;
            }
            if (j0.G()) {
                j0.Q(-374957172, i10, -1, "coil3.compose.SubcomposeAsyncImage.<anonymous> (SubcomposeAsyncImage.kt:216)");
            }
            ((m) this.f68783a).l(n0Var.j());
            this.f68784b.r(new y(n0Var, this.f68785c, this.f68786d, this.f68787e, this.f68788f, this.f68789g, this.f68790h, this.f68791i), h0Var, 0);
            if (j0.G()) {
                j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(n0 n0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(n0Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SubcomposeAsyncImage.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f68792a = new b();

        b() {
        }

        public static Unit f(t2.a aVar) {
            return Unit.f107790a;
        }

        private static final Unit g(t2.a aVar) {
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final g1 a(h1 h1Var, List<? extends e1> list, long j10) {
            return h1.h8(h1Var, androidx.compose.ui.unit.c.r(j10), androidx.compose.ui.unit.c.q(j10), null, new h0(), 4, null);
        }
    }

    /* JADX INFO: compiled from: SubcomposeAsyncImage.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSubcomposeAsyncImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeAsyncImage.kt\ncoil3/compose/SubcomposeAsyncImageKt$contentOf$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,329:1\n1#2:330\n*E\n"})
    static final class c implements Function3<i0, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function4<i0, g.c.C0683c, androidx.compose.runtime.h0, Integer, Unit> f68793a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function4<i0, g.c.d, androidx.compose.runtime.h0, Integer, Unit> f68794b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function4<i0, g.c.b, androidx.compose.runtime.h0, Integer, Unit> f68795c;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function4<? super i0, ? super g.c.C0683c, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, Function4<? super i0, ? super g.c.d, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function42, Function4<? super i0, ? super g.c.b, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function43) {
            this.f68793a = function4;
            this.f68794b = function42;
            this.f68795c = function43;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(i0 i0Var, androidx.compose.runtime.h0 h0Var, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = (h0Var.M(i0Var) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if ((i11 & 19) == 18 && h0Var.n()) {
                h0Var.E();
                return;
            }
            if (j0.G()) {
                j0.Q(-1106738291, i11, -1, "coil3.compose.contentOf.<anonymous> (SubcomposeAsyncImage.kt:303)");
            }
            g.c cVar = (g.c) t8.b(i0Var.a().E(), null, h0Var, 0, 1).getValue();
            if (cVar instanceof g.c.C0683c) {
                if (this.f68793a != null) {
                    h0Var.N(1362365438);
                    this.f68793a.H(i0Var, (g.c.C0683c) cVar, h0Var, Integer.valueOf(i11 & 14));
                    Unit unit = Unit.f107790a;
                    h0Var.J();
                    h0Var.N(-715997831);
                } else {
                    h0Var.N(-716324199);
                    h0Var.J();
                    h0Var.N(1362375718);
                    g0.f(i0Var, null, null, null, null, null, 0.0f, null, false, h0Var, i11 & 14, 255);
                }
            } else if (!(cVar instanceof g.c.d)) {
                if (cVar instanceof g.c.b) {
                    if (this.f68795c != null) {
                        h0Var.N(1362371262);
                        this.f68795c.H(i0Var, (g.c.b) cVar, h0Var, Integer.valueOf(i11 & 14));
                        Unit unit2 = Unit.f107790a;
                        h0Var.J();
                        h0Var.N(-715997831);
                    } else {
                        h0Var.N(-716143655);
                        h0Var.J();
                    }
                } else if (!(cVar instanceof g.c.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                h0Var.N(1362375718);
                g0.f(i0Var, null, null, null, null, null, 0.0f, null, false, h0Var, i11 & 14, 255);
            } else if (this.f68794b != null) {
                h0Var.N(1362368446);
                this.f68794b.H(i0Var, (g.c.d) cVar, h0Var, Integer.valueOf(i11 & 14));
                Unit unit3 = Unit.f107790a;
                h0Var.J();
                h0Var.N(-715997831);
            } else {
                h0Var.N(-716230951);
                h0Var.J();
                h0Var.N(1362375718);
                g0.f(i0Var, null, null, null, null, null, 0.0f, null, false, h0Var, i11 & 14, 255);
            }
            h0Var.J();
            if (j0.G()) {
                j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(i0 i0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(i0Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    @androidx.compose.runtime.q
    public static final void c(@qd.m Object obj, @qd.m String str, @qd.l coil3.t tVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function1<? super g.c, ? extends g.c> function1, @qd.m Function4<? super i0, ? super g.c.C0683c, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, @qd.m Function4<? super i0, ? super g.c.d, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function42, @qd.m Function4<? super i0, ? super g.c.b, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function43, @qd.m Function1<? super g.c.C0683c, Unit> function12, @qd.m Function1<? super g.c.d, Unit> function13, @qd.m Function1<? super g.c.b, Unit> function14, @qd.m androidx.compose.ui.e eVar, @qd.m androidx.compose.ui.layout.n nVar, float f10, @qd.m i2 i2Var, int i10, boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12, int i13) {
        Function1<? super g.c, ? extends g.c> function15;
        i2 i2Var2;
        androidx.compose.ui.g0 g0Var2 = (i13 & 8) != 0 ? androidx.compose.ui.g0.O : g0Var;
        if ((i13 & 16) != 0) {
            g.f68726x.getClass();
            function15 = g.f68728z;
        } else {
            function15 = function1;
        }
        Function4<? super i0, ? super g.c.C0683c, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function44 = (i13 & 32) != 0 ? null : function4;
        Function4<? super i0, ? super g.c.d, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function45 = (i13 & 64) != 0 ? null : function42;
        Function4<? super i0, ? super g.c.b, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function46 = (i13 & 128) != 0 ? null : function43;
        Function1<? super g.c.C0683c, Unit> function16 = (i13 & 256) != 0 ? null : function12;
        Function1<? super g.c.d, Unit> function17 = (i13 & 512) != 0 ? null : function13;
        Function1<? super g.c.b, Unit> function18 = (i13 & 1024) != 0 ? null : function14;
        androidx.compose.ui.e eVarI = (i13 & 2048) != 0 ? androidx.compose.ui.e.f31990a.i() : eVar;
        androidx.compose.ui.layout.n nVarI = (i13 & 4096) != 0 ? androidx.compose.ui.layout.n.f34236a.i() : nVar;
        float f11 = (i13 & 8192) != 0 ? 1.0f : f10;
        i2 i2Var3 = (i13 & 16384) == 0 ? i2Var : null;
        int iB = (32768 & i13) != 0 ? androidx.compose.ui.graphics.drawscope.f.R.b() : i10;
        boolean z11 = (i13 & 65536) != 0 ? true : z10;
        if (j0.G()) {
            i2Var2 = i2Var3;
            j0.Q(831032125, i11, i12, "coil3.compose.SubcomposeAsyncImage (SubcomposeAsyncImage.kt:82)");
        } else {
            i2Var2 = i2Var3;
        }
        int i14 = i11 >> 3;
        coil3.compose.internal.a aVarD = coil3.compose.internal.i.d(obj, tVar, h0Var, (i11 & 14) | (i14 & org.objectweb.asm.w.Y1));
        Function1<g.c, Unit> function1K = coil3.compose.internal.i.k(function16, function17, function18);
        Function3<i0, androidx.compose.runtime.h0, Integer, Unit> function3I = i(function44, function45, function46);
        int i15 = (i11 & org.objectweb.asm.w.Y1) | (i14 & 896) | (i14 & 7168);
        int i16 = i12 << 12;
        e(aVarD, str, g0Var2, function15, function1K, eVarI, nVarI, f11, i2Var2, iB, z11, function3I, h0Var, i15 | (458752 & i16) | (3670016 & i16) | (29360128 & i16) | (234881024 & i16) | (i16 & 1879048192), (i12 >> 18) & 14, 0);
        if (j0.G()) {
            j0.P();
        }
    }

    @androidx.compose.runtime.q
    public static final void d(@qd.m Object obj, @qd.m String str, @qd.l coil3.t tVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function1<? super g.c, ? extends g.c> function1, @qd.m Function1<? super g.c, Unit> function12, @qd.m androidx.compose.ui.e eVar, @qd.m androidx.compose.ui.layout.n nVar, float f10, @qd.m i2 i2Var, int i10, boolean z10, @qd.l Function3<? super i0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12, int i13) {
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
            j0.Q(-734720902, i11, i12, "coil3.compose.SubcomposeAsyncImage (SubcomposeAsyncImage.kt:141)");
        }
        int i14 = i11 >> 3;
        e(coil3.compose.internal.i.d(obj, tVar, h0Var, (i11 & 14) | (i14 & org.objectweb.asm.w.Y1)), str, g0Var2, function13, function14, eVarI, nVarI, f11, i2Var2, iB, z11, function3, h0Var, (i11 & org.objectweb.asm.w.Y1) | (i14 & 896) | (i14 & 7168) | (57344 & i14) | (458752 & i14) | (3670016 & i14) | (29360128 & i14) | (234881024 & i14) | ((i12 << 27) & 1879048192), (i12 >> 3) & 126, 0);
        if (j0.G()) {
            j0.P();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fa  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void e(final coil3.compose.internal.a aVar, final String str, androidx.compose.ui.g0 g0Var, final Function1<? super g.c, ? extends g.c> function1, final Function1<? super g.c, Unit> function12, final androidx.compose.ui.e eVar, final androidx.compose.ui.layout.n nVar, final float f10, final i2 i2Var, final int i10, final boolean z10, final Function3<? super i0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
        coil3.compose.internal.a aVar2;
        int i14;
        String str2;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        coil3.size.k kVarA;
        androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.g0 g0Var4;
        o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-205779950);
        if ((i13 & 1) != 0) {
            i14 = i11 | 6;
            aVar2 = aVar;
        } else {
            aVar2 = aVar;
            if ((i11 & 6) == 0) {
                i14 = (h0VarA0.M(aVar2) ? 4 : 2) | i11;
            } else {
                i14 = i11;
            }
        }
        if ((i13 & 2) != 0) {
            i14 |= 48;
            str2 = str;
        } else {
            str2 = str;
            if ((i11 & 48) == 0) {
                i14 |= h0VarA0.M(str2) ? 32 : 16;
            }
        }
        int i16 = i13 & 4;
        if (i16 != 0) {
            i14 |= 384;
        } else {
            if ((i11 & 384) == 0) {
                g0Var2 = g0Var;
                i14 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            if ((i13 & 8) == 0) {
                i14 |= 3072;
            } else {
                if ((i11 & 3072) == 0) {
                    i14 |= h0VarA0.t0(function1) ? 2048 : 1024;
                }
                if ((i13 & 16) != 0) {
                    i14 |= 24576;
                } else {
                    if ((i11 & 24576) == 0) {
                        i14 |= h0VarA0.t0(function12) ? 16384 : 8192;
                    }
                    if ((i13 & 32) == 0) {
                        i14 |= 196608;
                    } else if ((i11 & 196608) == 0) {
                        i14 |= h0VarA0.M(eVar) ? 131072 : 65536;
                    }
                    if ((i13 & 64) == 0) {
                        i14 |= 1572864;
                    } else if ((i11 & 1572864) == 0) {
                        i14 |= h0VarA0.M(nVar) ? 1048576 : 524288;
                    }
                    if ((i13 & 128) == 0) {
                        i14 |= 12582912;
                    } else {
                        if ((i11 & 12582912) == 0) {
                            i14 |= h0VarA0.R(f10) ? 8388608 : 4194304;
                        }
                        if ((i13 & 256) != 0) {
                            i14 |= 100663296;
                        } else {
                            if ((i11 & 100663296) == 0) {
                                i14 |= h0VarA0.M(i2Var) ? 67108864 : 33554432;
                            }
                            if ((i13 & 512) != 0) {
                                if ((i11 & 805306368) == 0) {
                                    i14 |= h0VarA0.T(i10) ? 536870912 : 268435456;
                                }
                                if ((i13 & 1024) != 0) {
                                    i15 = i12 | 6;
                                } else if ((i12 & 6) == 0) {
                                    i15 = i12 | (h0VarA0.P(z10) ? 4 : 2);
                                } else {
                                    i15 = i12;
                                }
                                if ((i13 & 2048) != 0) {
                                    i15 |= 48;
                                } else if ((i12 & 48) == 0) {
                                    i15 |= h0VarA0.t0(function3) ? 32 : 16;
                                }
                                int i17 = i15;
                                if ((i14 & 306783379) == 306783378 && (i17 & 19) == 18 && h0VarA0.n()) {
                                    h0VarA0.E();
                                    g0Var4 = g0Var2;
                                } else {
                                    androidx.compose.ui.g0 g0Var5 = i16 == 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    if (j0.G()) {
                                        j0.Q(-205779950, i14, i17, "coil3.compose.SubcomposeAsyncImage (SubcomposeAsyncImage.kt:170)");
                                    }
                                    coil3.request.f fVarN = coil3.compose.internal.i.n(aVar2.b(), nVar, h0VarA0, (i14 >> 15) & org.objectweb.asm.w.Y1);
                                    androidx.compose.ui.g0 g0Var6 = g0Var5;
                                    int i18 = i14 >> 6;
                                    int i19 = i14 >> 12;
                                    g gVarC = h.c(fVarN, aVar2.a(), function1, function12, nVar, i10, h0VarA0, (i19 & org.objectweb.asm.w.f117652d) | ((i14 >> 3) & 8064) | (i18 & 57344), 0);
                                    kVarA = fVarN.A();
                                    if (kVarA instanceof m) {
                                        h0VarA0.N(-637501818);
                                        f1 f1VarK = androidx.compose.foundation.layout.c0.k(eVar, true);
                                        int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                                        z0 z0VarU = h0VarA0.u();
                                        androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var6);
                                        g.a aVar3 = androidx.compose.ui.node.g.S;
                                        Function0 function0B = aVar3.b();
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
                                        Function2 function2A = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarK, h0VarA0, z0VarU);
                                        if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                                            androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                                        }
                                        q9.o(h0VarA0, g0VarN, aVar3.g());
                                        function3.r(new y(androidx.compose.foundation.layout.i0.f10045a, gVarC, str2, eVar, nVar, f10, i2Var, z10), h0VarA0, Integer.valueOf(i17 & org.objectweb.asm.w.Y1));
                                        h0VarA0.y();
                                        h0VarA0.J();
                                        h0VarA0 = h0VarA0;
                                        g0Var3 = g0Var6;
                                    } else {
                                        h0VarA0.N(-636813091);
                                        h0VarA0 = h0VarA0;
                                        g0Var3 = g0Var6;
                                        m0.d(g0Var3, eVar, true, androidx.compose.runtime.internal.a0.e(-374957172, true, new a(kVarA, function3, gVarC, str, eVar, nVar, f10, i2Var, z10), h0VarA0, 54), h0VarA0, (i18 & 14) | 3456 | (i19 & org.objectweb.asm.w.Y1), 0);
                                        h0VarA0.J();
                                    }
                                    if (j0.G()) {
                                        j0.P();
                                    }
                                    g0Var4 = g0Var3;
                                }
                                o7VarC0 = h0VarA0.c0();
                                if (o7VarC0 != null) {
                                    ((m6) o7VarC0).a(new Function2() { // from class: coil3.compose.e0
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return g0.h(aVar, str, g0Var4, function1, function12, eVar, nVar, f10, i2Var, i10, z10, function3, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i14 |= 805306368;
                            if ((i13 & 1024) != 0) {
                            }
                            if ((i13 & 2048) != 0) {
                            }
                            int i172 = i15;
                            if ((i14 & 306783379) == 306783378) {
                                if (i16 == 0) {
                                }
                                if (j0.G()) {
                                }
                                coil3.request.f fVarN2 = coil3.compose.internal.i.n(aVar2.b(), nVar, h0VarA0, (i14 >> 15) & org.objectweb.asm.w.Y1);
                                androidx.compose.ui.g0 g0Var62 = g0Var5;
                                int i182 = i14 >> 6;
                                int i192 = i14 >> 12;
                                g gVarC2 = h.c(fVarN2, aVar2.a(), function1, function12, nVar, i10, h0VarA0, (i192 & org.objectweb.asm.w.f117652d) | ((i14 >> 3) & 8064) | (i182 & 57344), 0);
                                kVarA = fVarN2.A();
                                if (kVarA instanceof m) {
                                }
                                if (j0.G()) {
                                }
                                g0Var4 = g0Var3;
                            }
                            o7VarC0 = h0VarA0.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        if ((i13 & 512) != 0) {
                        }
                        if ((i13 & 1024) != 0) {
                        }
                        if ((i13 & 2048) != 0) {
                        }
                        int i1722 = i15;
                        if ((i14 & 306783379) == 306783378) {
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    if ((i13 & 256) != 0) {
                    }
                    if ((i13 & 512) != 0) {
                    }
                    if ((i13 & 1024) != 0) {
                    }
                    if ((i13 & 2048) != 0) {
                    }
                    int i17222 = i15;
                    if ((i14 & 306783379) == 306783378) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                if ((i13 & 32) == 0) {
                }
                if ((i13 & 64) == 0) {
                }
                if ((i13 & 128) == 0) {
                }
                if ((i13 & 256) != 0) {
                }
                if ((i13 & 512) != 0) {
                }
                if ((i13 & 1024) != 0) {
                }
                if ((i13 & 2048) != 0) {
                }
                int i172222 = i15;
                if ((i14 & 306783379) == 306783378) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            if ((i13 & 16) != 0) {
            }
            if ((i13 & 32) == 0) {
            }
            if ((i13 & 64) == 0) {
            }
            if ((i13 & 128) == 0) {
            }
            if ((i13 & 256) != 0) {
            }
            if ((i13 & 512) != 0) {
            }
            if ((i13 & 1024) != 0) {
            }
            if ((i13 & 2048) != 0) {
            }
            int i1722222 = i15;
            if ((i14 & 306783379) == 306783378) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i13 & 8) == 0) {
        }
        if ((i13 & 16) != 0) {
        }
        if ((i13 & 32) == 0) {
        }
        if ((i13 & 64) == 0) {
        }
        if ((i13 & 128) == 0) {
        }
        if ((i13 & 256) != 0) {
        }
        if ((i13 & 512) != 0) {
        }
        if ((i13 & 1024) != 0) {
        }
        if ((i13 & 2048) != 0) {
        }
        int i17222222 = i15;
        if ((i14 & 306783379) == 306783378) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:186:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f1  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(@qd.l final i0 i0Var, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.painter.e eVar, @qd.m String str, @qd.m androidx.compose.ui.e eVar2, @qd.m androidx.compose.ui.layout.n nVar, float f10, @qd.m i2 i2Var, boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        i0 i0Var2;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.ui.graphics.painter.e eVarA;
        String contentDescription;
        androidx.compose.ui.e eVarE;
        androidx.compose.ui.layout.n nVarB;
        float alpha;
        i2 i2VarG;
        boolean zD;
        Object objR0;
        o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1375825518);
        if ((Integer.MIN_VALUE & i11) != 0) {
            i12 = i10 | 6;
            i0Var2 = i0Var;
        } else if ((i10 & 6) == 0) {
            i0Var2 = i0Var;
            i12 = (h0VarA0.M(i0Var2) ? 4 : 2) | i10;
        } else {
            i0Var2 = i0Var;
            i12 = i10;
        }
        int i13 = i11 & 1;
        if (i13 == 0) {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & 384) != 0) {
                if ((i11 & 2) == 0) {
                    eVarA = eVar;
                    int i14 = h0VarA0.t0(eVarA) ? 256 : 128;
                    i12 |= i14;
                } else {
                    eVarA = eVar;
                }
                i12 |= i14;
            } else {
                eVarA = eVar;
            }
            if ((i10 & 3072) != 0) {
                if ((i11 & 4) == 0) {
                    contentDescription = str;
                    int i15 = h0VarA0.M(contentDescription) ? 2048 : 1024;
                    i12 |= i15;
                } else {
                    contentDescription = str;
                }
                i12 |= i15;
            } else {
                contentDescription = str;
            }
            if ((i10 & 24576) != 0) {
                if ((i11 & 8) == 0) {
                    eVarE = eVar2;
                    int i16 = h0VarA0.M(eVarE) ? 16384 : 8192;
                    i12 |= i16;
                } else {
                    eVarE = eVar2;
                }
                i12 |= i16;
            } else {
                eVarE = eVar2;
            }
            if ((196608 & i10) != 0) {
                if ((i11 & 16) == 0) {
                    nVarB = nVar;
                    int i17 = h0VarA0.M(nVarB) ? 131072 : 65536;
                    i12 |= i17;
                } else {
                    nVarB = nVar;
                }
                i12 |= i17;
            } else {
                nVarB = nVar;
            }
            if ((1572864 & i10) != 0) {
                if ((i11 & 32) == 0) {
                    alpha = f10;
                    int i18 = h0VarA0.R(alpha) ? 1048576 : 524288;
                    i12 |= i18;
                } else {
                    alpha = f10;
                }
                i12 |= i18;
            } else {
                alpha = f10;
            }
            if ((12582912 & i10) != 0) {
                if ((i11 & 64) == 0) {
                    i2VarG = i2Var;
                    int i19 = h0VarA0.M(i2VarG) ? 8388608 : 4194304;
                    i12 |= i19;
                } else {
                    i2VarG = i2Var;
                }
                i12 |= i19;
            } else {
                i2VarG = i2Var;
            }
            if ((100663296 & i10) != 0) {
                if ((i11 & 128) == 0) {
                    zD = z10;
                    int i20 = h0VarA0.P(zD) ? 67108864 : 33554432;
                    i12 |= i20;
                } else {
                    zD = z10;
                }
                i12 |= i20;
            } else {
                zD = z10;
            }
            if ((38347923 & i12) == 38347922 || !h0VarA0.n()) {
                h0VarA0.u0();
                if ((i10 & 1) != 0 || h0VarA0.H()) {
                    if (i13 != 0) {
                        g0Var2 = androidx.compose.ui.g0.O;
                    }
                    if ((i11 & 2) != 0) {
                        i12 &= -897;
                        eVarA = i0Var2.a();
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -7169;
                        contentDescription = i0Var2.getContentDescription();
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -57345;
                        eVarE = i0Var2.e();
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -458753;
                        nVarB = i0Var2.b();
                    }
                    if ((i11 & 32) != 0) {
                        i12 &= -3670017;
                        alpha = i0Var2.getAlpha();
                    }
                    if ((i11 & 64) != 0) {
                        i12 &= -29360129;
                        i2VarG = i0Var2.g();
                    }
                    if ((i11 & 128) != 0) {
                        i12 &= -234881025;
                        zD = i0Var2.d();
                    }
                } else {
                    h0VarA0.E();
                    if ((i11 & 2) != 0) {
                        i12 &= -897;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -7169;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -57345;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -458753;
                    }
                    if ((i11 & 32) != 0) {
                        i12 &= -3670017;
                    }
                    if ((i11 & 64) != 0) {
                        i12 &= -29360129;
                    }
                    if ((i11 & 128) != 0) {
                        i12 &= -234881025;
                    }
                }
                h0VarA0.i0();
                if (j0.G()) {
                    j0.Q(-1375825518, i12, -1, "coil3.compose.SubcomposeAsyncImageContent (SubcomposeAsyncImage.kt:277)");
                }
                androidx.compose.ui.g0 g0VarG = coil3.compose.internal.i.g(g0Var2, contentDescription);
                if (zD) {
                    g0VarG = androidx.compose.ui.draw.l.b(g0VarG);
                }
                androidx.compose.ui.g0 g0VarW3 = g0VarG.w3(new coil3.compose.internal.b(eVarA, eVarE, nVarB, alpha, i2VarG));
                objR0 = h0VarA0.r0();
                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = b.f68792a;
                    h0VarA0.h0(objR0);
                }
                f1 f1Var = (f1) objR0;
                int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarW3);
                z0 z0VarU = h0VarA0.u();
                g.a aVar = androidx.compose.ui.node.g.S;
                Function0 function0B = aVar.b();
                if (h0VarA0.b0() != null) {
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
            } else {
                h0VarA0.E();
            }
            final androidx.compose.ui.g0 g0Var3 = g0Var2;
            final androidx.compose.ui.graphics.painter.e eVar3 = eVarA;
            final String str2 = contentDescription;
            final androidx.compose.ui.e eVar4 = eVarE;
            final androidx.compose.ui.layout.n nVar2 = nVarB;
            final float f11 = alpha;
            final i2 i2Var2 = i2VarG;
            final boolean z11 = zD;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((m6) o7VarC0).a(new Function2() { // from class: coil3.compose.f0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return g0.g(i0Var, g0Var3, eVar3, str2, eVar4, nVar2, f11, i2Var2, z11, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 48;
        g0Var2 = g0Var;
        if ((i10 & 384) != 0) {
        }
        if ((i10 & 3072) != 0) {
        }
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        if ((1572864 & i10) != 0) {
        }
        if ((12582912 & i10) != 0) {
        }
        if ((100663296 & i10) != 0) {
        }
        if ((38347923 & i12) == 38347922) {
            h0VarA0.u0();
            if ((i10 & 1) != 0) {
                if (i13 != 0) {
                }
                if ((i11 & 2) != 0) {
                }
                if ((i11 & 4) != 0) {
                }
                if ((i11 & 8) != 0) {
                }
                if ((i11 & 16) != 0) {
                }
                if ((i11 & 32) != 0) {
                }
                if ((i11 & 64) != 0) {
                }
                if ((i11 & 128) != 0) {
                }
                h0VarA0.i0();
                if (j0.G()) {
                }
                androidx.compose.ui.g0 g0VarG2 = coil3.compose.internal.i.g(g0Var2, contentDescription);
                if (zD) {
                }
                androidx.compose.ui.g0 g0VarW32 = g0VarG2.w3(new coil3.compose.internal.b(eVarA, eVarE, nVarB, alpha, i2VarG));
                objR0 = h0VarA0.r0();
                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                }
                f1 f1Var2 = (f1) objR0;
                int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarW32);
                z0 z0VarU2 = h0VarA0.u();
                g.a aVar2 = androidx.compose.ui.node.g.S;
                Function0 function0B2 = aVar2.b();
                if (h0VarA0.b0() != null) {
                }
            }
        }
        final androidx.compose.ui.g0 g0Var32 = g0Var2;
        final androidx.compose.ui.graphics.painter.e eVar32 = eVarA;
        final String str22 = contentDescription;
        final androidx.compose.ui.e eVar42 = eVarE;
        final androidx.compose.ui.layout.n nVar22 = nVarB;
        final float f112 = alpha;
        final i2 i2Var22 = i2VarG;
        final boolean z112 = zD;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(i0 i0Var, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.painter.e eVar, String str, androidx.compose.ui.e eVar2, androidx.compose.ui.layout.n nVar, float f10, i2 i2Var, boolean z10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        f(i0Var, g0Var, eVar, str, eVar2, nVar, f10, i2Var, z10, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(coil3.compose.internal.a aVar, String str, androidx.compose.ui.g0 g0Var, Function1 function1, Function1 function12, androidx.compose.ui.e eVar, androidx.compose.ui.layout.n nVar, float f10, i2 i2Var, int i10, boolean z10, Function3 function3, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        e(aVar, str, g0Var, function1, function12, eVar, nVar, f10, i2Var, i10, z10, function3, h0Var, n6.a(i11 | 1), n6.a(i12), i13);
        return Unit.f107790a;
    }

    @a9
    @androidx.compose.runtime.r(scheme = "[_[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]:[_]]")
    private static final Function3<i0, androidx.compose.runtime.h0, Integer, Unit> i(Function4<? super i0, ? super g.c.C0683c, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, Function4<? super i0, ? super g.c.d, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function42, Function4<? super i0, ? super g.c.b, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function43) {
        if (function4 != null || function42 != null || function43 != null) {
            return new androidx.compose.runtime.internal.z(-1106738291, true, new c(function4, function42, function43));
        }
        k.f68842a.getClass();
        return k.f68843b;
    }
}