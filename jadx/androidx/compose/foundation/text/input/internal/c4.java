package androidx.compose.foundation.text.input.internal;

import android.graphics.Matrix;
import android.view.inputmethod.CursorAnchorInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LegacyCursorAnchorInfoController.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ=\u0010\u0013\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J5\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0004¢\u0006\u0004\b \u0010\u000bR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\"R\u0014\u0010$\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010#R\u0016\u0010&\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010%R\u0016\u0010(\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010%R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010%R\u0016\u0010\u0010\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010%R\u0016\u0010\u0011\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010%R\u0016\u0010\u0012\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010%R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010<\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, d2 = {"Landroidx/compose/foundation/text/input/internal/c4;", "", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/v3;", "", "localToScreen", "Landroidx/compose/foundation/text/input/internal/t3;", "inputMethodManager", "<init>", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/internal/t3;)V", "c", "()V", "", "immediate", "monitor", "includeInsertionMarker", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", "b", "(ZZZZZZ)V", "Landroidx/compose/ui/text/input/y0;", "textFieldValue", "Landroidx/compose/ui/text/input/m0;", "offsetMapping", "Landroidx/compose/ui/text/m4;", "textLayoutResult", "Lo0/j;", "innerTextFieldBounds", "decorationBoxBounds", "d", "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m0;Landroidx/compose/ui/text/m4;Lo0/j;Lo0/j;)V", "a", "Lkotlin/jvm/functions/Function1;", "Landroidx/compose/foundation/text/input/internal/t3;", "Ljava/lang/Object;", "lock", "Z", "monitorEnabled", "e", "hasPendingImmediateRequest", "f", "g", "h", "i", "j", "Landroidx/compose/ui/text/input/y0;", "k", "Landroidx/compose/ui/text/m4;", "l", "Landroidx/compose/ui/text/input/m0;", "m", "Lo0/j;", "n", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "o", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "builder", "p", "[F", "matrix", "Landroid/graphics/Matrix;", "q", "Landroid/graphics/Matrix;", "androidMatrix", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class c4 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f13801r = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.graphics.v3, Unit> f13802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final t3 f13803b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f13805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f13806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f13807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f13808g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f13809h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f13810i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.text.input.y0 f13811j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.text.m4 f13812k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.text.input.m0 f13813l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private o0.j f13814m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private o0.j f13815n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Object f13804c = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final CursorAnchorInfo.Builder f13816o = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final float[] f13817p = androidx.compose.ui.graphics.v3.c(null, 1, null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final Matrix f13818q = new Matrix();

    /* JADX WARN: Multi-variable type inference failed */
    public c4(@qd.l Function1<? super androidx.compose.ui.graphics.v3, Unit> function1, @qd.l t3 t3Var) {
        this.f13802a = function1;
        this.f13803b = t3Var;
    }

    private final void c() {
        if (!this.f13803b.isActive() || this.f13811j == null || this.f13813l == null || this.f13812k == null || this.f13814m == null || this.f13815n == null) {
            return;
        }
        androidx.compose.ui.graphics.v3.m(this.f13817p);
        this.f13802a.invoke(androidx.compose.ui.graphics.v3.a(this.f13817p));
        float[] fArr = this.f13817p;
        o0.j jVar = this.f13815n;
        Intrinsics.m(jVar);
        float f10 = -jVar.t();
        o0.j jVar2 = this.f13815n;
        Intrinsics.m(jVar2);
        androidx.compose.ui.graphics.v3.y(fArr, f10, -jVar2.B(), 0.0f);
        androidx.compose.ui.graphics.s0.a(this.f13818q, this.f13817p);
        t3 t3Var = this.f13803b;
        CursorAnchorInfo.Builder builder = this.f13816o;
        androidx.compose.ui.text.input.y0 y0Var = this.f13811j;
        Intrinsics.m(y0Var);
        androidx.compose.ui.text.input.m0 m0Var = this.f13813l;
        Intrinsics.m(m0Var);
        androidx.compose.ui.text.m4 m4Var = this.f13812k;
        Intrinsics.m(m4Var);
        Matrix matrix = this.f13818q;
        o0.j jVar3 = this.f13814m;
        Intrinsics.m(jVar3);
        o0.j jVar4 = this.f13815n;
        Intrinsics.m(jVar4);
        t3Var.d(b4.b(builder, y0Var, m0Var, m4Var, matrix, jVar3, jVar4, this.f13807f, this.f13808g, this.f13809h, this.f13810i));
        this.f13806e = false;
    }

    public final void a() {
        synchronized (this.f13804c) {
            this.f13811j = null;
            this.f13813l = null;
            this.f13812k = null;
            this.f13814m = null;
            this.f13815n = null;
            Unit unit = Unit.f107790a;
        }
    }

    public final void b(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        synchronized (this.f13804c) {
            try {
                this.f13807f = z12;
                this.f13808g = z13;
                this.f13809h = z14;
                this.f13810i = z15;
                if (z10) {
                    this.f13806e = true;
                    if (this.f13811j != null) {
                        c();
                    }
                }
                this.f13805d = z11;
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(@qd.l androidx.compose.ui.text.input.y0 y0Var, @qd.l androidx.compose.ui.text.input.m0 m0Var, @qd.l androidx.compose.ui.text.m4 m4Var, @qd.l o0.j jVar, @qd.l o0.j jVar2) {
        synchronized (this.f13804c) {
            try {
                this.f13811j = y0Var;
                this.f13813l = m0Var;
                this.f13812k = m4Var;
                this.f13814m = jVar;
                this.f13815n = jVar2;
                if (this.f13806e || this.f13805d) {
                    c();
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}