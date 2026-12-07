package androidx.compose.foundation.contextmenu;

import androidx.compose.foundation.layout.d8;
import androidx.compose.foundation.layout.u9;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.h2;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function8;

/* JADX INFO: compiled from: ContextMenuUi.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final c f7876a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static Function8<androidx.compose.ui.g0, String, Boolean, j, Function3<? super h2, ? super h0, ? super Integer, Unit>, Function0<Unit>, h0, Integer, Unit> f7877b = new androidx.compose.runtime.internal.z(-1571120048, false, new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static Function3<j, h0, Integer, Unit> f7878c = new androidx.compose.runtime.internal.z(-1455401925, false, new b());

    /* JADX INFO: Access modifiers changed from: private */
    @k0(endOffset = 11626, key = -1455401925, startOffset = 11302)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit e(j jVar, h0 h0Var, int i10) {
        if ((i10 & 6) == 0) {
            i10 |= h0Var.M(jVar) ? 4 : 2;
        }
        if (h0Var.r((i10 & 19) != 18, i10 & 1)) {
            if (j0.G()) {
                j0.Q(-1455401925, i10, -1, "androidx.compose.foundation.contextmenu.ComposableSingletons$ContextMenuUiKt.lambda$-1455401925.<anonymous> (ContextMenuUi.kt:305)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            t tVar = t.f7940a;
            androidx.compose.foundation.layout.c0.b(androidx.compose.foundation.y.d(u9.i(u9.h(d8.u(aVar, 0.0f, tVar.e(), 1, null), 0.0f, 1, null), tVar.d()), jVar.d(), null, 2, null), h0Var, 0);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @k0(endOffset = 5087, key = -1571120048, startOffset = 4926)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final Unit f(androidx.compose.ui.g0 g0Var, String str, boolean z10, j jVar, Function3 function3, Function0 function0, h0 h0Var, int i10) {
        int i11;
        if ((i10 & 6) == 0) {
            i11 = (h0Var.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0Var.M(str) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i11 |= h0Var.P(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0Var.M(jVar) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0Var.t0(function3) ? 16384 : 8192;
        }
        if ((i10 & n.c.f61245m) == 0) {
            i11 |= h0Var.t0(function0) ? 131072 : 65536;
        }
        if (h0Var.r((599187 & i11) != 599186, i11 & 1)) {
            if (j0.G()) {
                j0.Q(-1571120048, i11, -1, "androidx.compose.foundation.contextmenu.ComposableSingletons$ContextMenuUiKt.lambda$-1571120048.<anonymous> (ContextMenuUi.kt:136)");
            }
            f0.n(str, z10, jVar, g0Var, function3, function0, h0Var, ((i11 >> 3) & androidx.media3.exoplayer.analytics.b.f50371b0) | ((i11 << 9) & 7168) | (57344 & i11) | (i11 & org.objectweb.asm.w.f117652d), 0);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    @qd.l
    public final Function3<j, h0, Integer, Unit> c() {
        return f7878c;
    }

    @qd.l
    public final Function8<androidx.compose.ui.g0, String, Boolean, j, Function3<? super h2, ? super h0, ? super Integer, Unit>, Function0<Unit>, h0, Integer, Unit> d() {
        return f7877b;
    }
}