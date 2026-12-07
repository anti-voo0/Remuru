package androidx.compose.material3;

import androidx.compose.ui.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\b\u0001\u0018\u00002\u00020\u0001B¤\u0001\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0011\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0013\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u0006\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006\u0012\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u000f¢\u0006\u0002\b\u0006¢\u0006\u0002\b\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\"\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R$\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\"\u001a\u0004\b)\u0010$R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010(R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\"\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u00068\u0006¢\u0006\f\n\u0004\b)\u0010\"\u001a\u0004\b*\u0010$R-\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u000f¢\u0006\u0002\b\u0006¢\u0006\u0002\b\u00118\u0006¢\u0006\f\n\u0004\b+\u00100\u001a\u0004\b\u001d\u00101R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b#\u00102\u001a\u0004\b%\u00103R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b.\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b'\u00107\u001a\u0004\b!\u00108R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b5\u00109\u001a\u0004\b,\u0010:¨\u0006;"}, d2 = {"Landroidx/compose/material3/iy;", "", "Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "title", "Landroidx/compose/ui/text/v4;", "titleTextStyle", "subtitle", "subtitleTextStyle", "Landroidx/compose/ui/e$b;", "titleHorizontalAlignment", "navigationIcon", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f9;", "Lkotlin/ExtensionFunctionType;", "actions", "Landroidx/compose/ui/unit/i;", "expandedHeight", "Landroidx/compose/foundation/layout/qa;", "windowInsets", "Landroidx/compose/material3/v90;", "colors", "Landroidx/compose/material3/da0;", "scrollBehavior", "<init>", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/e$b;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FLandroidx/compose/foundation/layout/qa;Landroidx/compose/material3/v90;Landroidx/compose/material3/da0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "Landroidx/compose/ui/g0;", "d", "()Landroidx/compose/ui/g0;", "b", "Lkotlin/jvm/functions/Function2;", "i", "()Lkotlin/jvm/functions/Function2;", "c", "Landroidx/compose/ui/text/v4;", "k", "()Landroidx/compose/ui/text/v4;", "g", "e", "h", "f", "Landroidx/compose/ui/e$b;", "j", "()Landroidx/compose/ui/e$b;", "Lkotlin/jvm/functions/Function3;", "()Lkotlin/jvm/functions/Function3;", "F", "()F", "Landroidx/compose/foundation/layout/qa;", "l", "()Landroidx/compose/foundation/layout/qa;", "Landroidx/compose/material3/v90;", "()Landroidx/compose/material3/v90;", "Landroidx/compose/material3/da0;", "()Landroidx/compose/material3/da0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class iy {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f23656m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.g0 f23657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function2<androidx.compose.runtime.h0, Integer, Unit> f23658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f23659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final Function2<androidx.compose.runtime.h0, Integer, Unit> f23660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f23661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final e.b f23662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Function2<androidx.compose.runtime.h0, Integer, Unit> f23663g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> f23664h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f23665i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.layout.qa f23666j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final v90 f23667k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private final da0 f23668l;

    public /* synthetic */ iy(androidx.compose.ui.g0 g0Var, Function2 function2, androidx.compose.ui.text.v4 v4Var, Function2 function22, androidx.compose.ui.text.v4 v4Var2, e.b bVar, Function2 function23, Function3 function3, float f10, androidx.compose.foundation.layout.qa qaVar, v90 v90Var, da0 da0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(g0Var, function2, v4Var, function22, v4Var2, bVar, function23, function3, f10, qaVar, v90Var, da0Var);
    }

    @qd.l
    public final Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> a() {
        return this.f23664h;
    }

    @qd.l
    public final v90 b() {
        return this.f23667k;
    }

    public final float c() {
        return this.f23665i;
    }

    @qd.l
    public final androidx.compose.ui.g0 d() {
        return this.f23657a;
    }

    @qd.l
    public final Function2<androidx.compose.runtime.h0, Integer, Unit> e() {
        return this.f23663g;
    }

    @qd.m
    public final da0 f() {
        return this.f23668l;
    }

    @qd.m
    public final Function2<androidx.compose.runtime.h0, Integer, Unit> g() {
        return this.f23660d;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 h() {
        return this.f23661e;
    }

    @qd.l
    public final Function2<androidx.compose.runtime.h0, Integer, Unit> i() {
        return this.f23658b;
    }

    @qd.l
    public final e.b j() {
        return this.f23662f;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 k() {
        return this.f23659c;
    }

    @qd.l
    public final androidx.compose.foundation.layout.qa l() {
        return this.f23666j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private iy(androidx.compose.ui.g0 g0Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.ui.text.v4 v4Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, androidx.compose.ui.text.v4 v4Var2, e.b bVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, float f10, androidx.compose.foundation.layout.qa qaVar, v90 v90Var, da0 da0Var) {
        this.f23657a = g0Var;
        this.f23658b = function2;
        this.f23659c = v4Var;
        this.f23660d = function22;
        this.f23661e = v4Var2;
        this.f23662f = bVar;
        this.f23663g = function23;
        this.f23664h = function3;
        this.f23665i = f10;
        this.f23666j = qaVar;
        this.f23667k = v90Var;
        this.f23668l = da0Var;
    }
}