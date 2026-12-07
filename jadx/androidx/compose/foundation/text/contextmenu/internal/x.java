package androidx.compose.foundation.text.contextmenu.internal;

import androidx.media3.exoplayer.i5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: DefaultTextContextMenuDropdownProvider.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final x f13352a = new x();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static Function5<a0.h, androidx.compose.foundation.text.contextmenu.provider.k, Function0<? extends androidx.compose.ui.layout.j0>, androidx.compose.runtime.h0, Integer, Unit> f13353b = new androidx.compose.runtime.internal.z(129995601, false, new u());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static Function5<a0.h, androidx.compose.foundation.text.contextmenu.provider.k, Function0<? extends androidx.compose.ui.layout.j0>, androidx.compose.runtime.h0, Integer, Unit> f13354c = new androidx.compose.runtime.internal.z(636288403, false, new v());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static Function5<a0.h, androidx.compose.foundation.text.contextmenu.provider.k, Function0<? extends androidx.compose.ui.layout.j0>, androidx.compose.runtime.h0, Integer, Unit> f13355d = new androidx.compose.runtime.internal.z(-1357803046, false, new w());

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 4015, key = 129995601, startOffset = 3878)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit g(a0.h hVar, androidx.compose.foundation.text.contextmenu.provider.k kVar, Function0 function0, androidx.compose.runtime.h0 h0Var, int i10) {
        int i11;
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? h0Var.M(hVar) : h0Var.t0(hVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? h0Var.M(kVar) : h0Var.t0(kVar) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i11 |= h0Var.t0(function0) ? 256 : 128;
        }
        if (h0Var.r((i11 & 1171) != 1170, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(129995601, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$129995601.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:75)");
            }
            k0.F(hVar, kVar, function0, h0Var, i11 & androidx.media3.exoplayer.analytics.b.f50371b0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 4478, key = 636288403, startOffset = 4341)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit h(a0.h hVar, androidx.compose.foundation.text.contextmenu.provider.k kVar, Function0 function0, androidx.compose.runtime.h0 h0Var, int i10) {
        int i11;
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? h0Var.M(hVar) : h0Var.t0(hVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? h0Var.M(kVar) : h0Var.t0(kVar) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i11 |= h0Var.t0(function0) ? 256 : 128;
        }
        if (h0Var.r((i11 & 1171) != 1170, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(636288403, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$636288403.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:90)");
            }
            k0.F(hVar, kVar, function0, h0Var, i11 & androidx.media3.exoplayer.analytics.b.f50371b0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 4768, key = -1357803046, startOffset = 4639)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit i(a0.h hVar, androidx.compose.foundation.text.contextmenu.provider.k kVar, Function0 function0, androidx.compose.runtime.h0 h0Var, int i10) {
        int i11;
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? h0Var.M(hVar) : h0Var.t0(hVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? h0Var.M(kVar) : h0Var.t0(kVar) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i11 |= h0Var.t0(function0) ? 256 : 128;
        }
        if (h0Var.r((i11 & 1171) != 1170, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1357803046, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$-1357803046.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:99)");
            }
            k0.F(hVar, kVar, function0, h0Var, i11 & androidx.media3.exoplayer.analytics.b.f50371b0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    @qd.l
    public final Function5<a0.h, androidx.compose.foundation.text.contextmenu.provider.k, Function0<? extends androidx.compose.ui.layout.j0>, androidx.compose.runtime.h0, Integer, Unit> d() {
        return f13355d;
    }

    @qd.l
    public final Function5<a0.h, androidx.compose.foundation.text.contextmenu.provider.k, Function0<? extends androidx.compose.ui.layout.j0>, androidx.compose.runtime.h0, Integer, Unit> e() {
        return f13353b;
    }

    @qd.l
    public final Function5<a0.h, androidx.compose.foundation.text.contextmenu.provider.k, Function0<? extends androidx.compose.ui.layout.j0>, androidx.compose.runtime.h0, Integer, Unit> f() {
        return f13354c;
    }
}