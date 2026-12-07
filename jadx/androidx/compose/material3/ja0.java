package androidx.compose.material3;

import androidx.compose.ui.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\b\u0001\u0018\u00002\u00020\u0001Bì\u0001\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0011\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0013\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u0006\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0013\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u0006\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006\u0012\u001c\u0010\u0018\u001a\u0018\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\u0002\b\u0006¢\u0006\u0002\b\u0017\u0012\u0006\u0010\u0019\u001a\u00020\n\u0012\u0006\u0010\u001a\u001a\u00020\n\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\"\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\"\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u00068\u0006¢\u0006\f\n\u0004\b%\u0010(\u001a\u0004\b3\u0010*R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b4\u0010,\u001a\u0004\b5\u0010.R$\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00068\u0006¢\u0006\f\n\u0004\b6\u0010(\u001a\u0004\b7\u0010*R\u0017\u0010\u000f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b8\u0010,\u001a\u0004\b9\u0010.R$\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00068\u0006¢\u0006\f\n\u0004\b:\u0010(\u001a\u0004\b8\u0010*R\u0017\u0010\u0011\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b3\u0010,\u001a\u0004\b:\u0010.R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b5\u0010;\u001a\u0004\b<\u0010=R\"\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u00068\u0006¢\u0006\f\n\u0004\b7\u0010(\u001a\u0004\b4\u0010*R-\u0010\u0018\u001a\u0018\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\u0002\b\u0006¢\u0006\u0002\b\u00178\u0006¢\u0006\f\n\u0004\b9\u0010>\u001a\u0004\b#\u0010?R\u0017\u0010\u0019\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b)\u00100\u001a\u0004\b'\u00102R\u0017\u0010\u001a\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b1\u00100\u001a\u0004\b/\u00102R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b<\u0010@\u001a\u0004\bA\u0010BR\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b-\u0010C\u001a\u0004\b+\u0010DR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\bA\u0010E\u001a\u0004\b6\u0010F¨\u0006G"}, d2 = {"Landroidx/compose/material3/ja0;", "", "Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "title", "Landroidx/compose/ui/text/v4;", "titleTextStyle", "Landroidx/compose/ui/unit/i;", "titleBottomPadding", "smallTitle", "smallTitleTextStyle", "subtitle", "subtitleTextStyle", "smallSubtitle", "smallSubtitleTextStyle", "Landroidx/compose/ui/e$b;", "titleHorizontalAlignment", "navigationIcon", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f9;", "Lkotlin/ExtensionFunctionType;", "actions", "collapsedHeight", "expandedHeight", "Landroidx/compose/foundation/layout/qa;", "windowInsets", "Landroidx/compose/material3/v90;", "colors", "Landroidx/compose/material3/da0;", "scrollBehavior", "<init>", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;FLkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/e$b;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFLandroidx/compose/foundation/layout/qa;Landroidx/compose/material3/v90;Landroidx/compose/material3/da0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "Landroidx/compose/ui/g0;", "e", "()Landroidx/compose/ui/g0;", "b", "Lkotlin/jvm/functions/Function2;", "n", "()Lkotlin/jvm/functions/Function2;", "c", "Landroidx/compose/ui/text/v4;", "q", "()Landroidx/compose/ui/text/v4;", "d", "F", "o", "()F", "j", "f", "k", "g", "l", "h", "m", "i", "Landroidx/compose/ui/e$b;", "p", "()Landroidx/compose/ui/e$b;", "Lkotlin/jvm/functions/Function3;", "()Lkotlin/jvm/functions/Function3;", "Landroidx/compose/foundation/layout/qa;", "r", "()Landroidx/compose/foundation/layout/qa;", "Landroidx/compose/material3/v90;", "()Landroidx/compose/material3/v90;", "Landroidx/compose/material3/da0;", "()Landroidx/compose/material3/da0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class ja0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f23781s = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.g0 f23782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function2<androidx.compose.runtime.h0, Integer, Unit> f23783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f23784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f23785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Function2<androidx.compose.runtime.h0, Integer, Unit> f23786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f23787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final Function2<androidx.compose.runtime.h0, Integer, Unit> f23788g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f23789h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private final Function2<androidx.compose.runtime.h0, Integer, Unit> f23790i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f23791j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final e.b f23792k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final Function2<androidx.compose.runtime.h0, Integer, Unit> f23793l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> f23794m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final float f23795n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final float f23796o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.layout.qa f23797p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final v90 f23798q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private final da0 f23799r;

    public /* synthetic */ ja0(androidx.compose.ui.g0 g0Var, Function2 function2, androidx.compose.ui.text.v4 v4Var, float f10, Function2 function22, androidx.compose.ui.text.v4 v4Var2, Function2 function23, androidx.compose.ui.text.v4 v4Var3, Function2 function24, androidx.compose.ui.text.v4 v4Var4, e.b bVar, Function2 function25, Function3 function3, float f11, float f12, androidx.compose.foundation.layout.qa qaVar, v90 v90Var, da0 da0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(g0Var, function2, v4Var, f10, function22, v4Var2, function23, v4Var3, function24, v4Var4, bVar, function25, function3, f11, f12, qaVar, v90Var, da0Var);
    }

    @qd.l
    public final Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> a() {
        return this.f23794m;
    }

    public final float b() {
        return this.f23795n;
    }

    @qd.l
    public final v90 c() {
        return this.f23798q;
    }

    public final float d() {
        return this.f23796o;
    }

    @qd.l
    public final androidx.compose.ui.g0 e() {
        return this.f23782a;
    }

    @qd.l
    public final Function2<androidx.compose.runtime.h0, Integer, Unit> f() {
        return this.f23793l;
    }

    @qd.m
    public final da0 g() {
        return this.f23799r;
    }

    @qd.m
    public final Function2<androidx.compose.runtime.h0, Integer, Unit> h() {
        return this.f23790i;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 i() {
        return this.f23791j;
    }

    @qd.l
    public final Function2<androidx.compose.runtime.h0, Integer, Unit> j() {
        return this.f23786e;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 k() {
        return this.f23787f;
    }

    @qd.m
    public final Function2<androidx.compose.runtime.h0, Integer, Unit> l() {
        return this.f23788g;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 m() {
        return this.f23789h;
    }

    @qd.l
    public final Function2<androidx.compose.runtime.h0, Integer, Unit> n() {
        return this.f23783b;
    }

    public final float o() {
        return this.f23785d;
    }

    @qd.l
    public final e.b p() {
        return this.f23792k;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 q() {
        return this.f23784c;
    }

    @qd.l
    public final androidx.compose.foundation.layout.qa r() {
        return this.f23797p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ja0(androidx.compose.ui.g0 g0Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.ui.text.v4 v4Var, float f10, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, androidx.compose.ui.text.v4 v4Var2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, androidx.compose.ui.text.v4 v4Var3, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, androidx.compose.ui.text.v4 v4Var4, e.b bVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, float f11, float f12, androidx.compose.foundation.layout.qa qaVar, v90 v90Var, da0 da0Var) {
        this.f23782a = g0Var;
        this.f23783b = function2;
        this.f23784c = v4Var;
        this.f23785d = f10;
        this.f23786e = function22;
        this.f23787f = v4Var2;
        this.f23788g = function23;
        this.f23789h = v4Var3;
        this.f23790i = function24;
        this.f23791j = v4Var4;
        this.f23792k = bVar;
        this.f23793l = function25;
        this.f23794m = function3;
        this.f23795n = f11;
        this.f23796o = f12;
        this.f23797p = qaVar;
        this.f23798q = v90Var;
        this.f23799r = da0Var;
    }
}