package androidx.compose.ui.text.input;

import android.graphics.Matrix;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.ui.graphics.v3;
import androidx.compose.ui.text.m4;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: CursorAnchorInfoController.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Only exists to support the legacy TextInputService APIs. It is not used by any Compose code. A copy of this class in foundation is used by the legacy BasicTextField.")
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ=\u0010\u0012\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013JI\u0010 \u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\b0\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\b¢\u0006\u0004\b\"\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010$R\u0014\u0010&\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R\u0016\u0010(\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010'R\u0016\u0010*\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010'R\u0016\u0010\u000f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010'R\u0016\u0010\u0010\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010'R\u0016\u0010\u0011\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010'R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\"\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\b0\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010@\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006E"}, d2 = {"Landroidx/compose/ui/text/input/f;", "", "Landroidx/compose/ui/input/pointer/i;", "rootPositionCalculator", "Landroidx/compose/ui/text/input/x;", "inputMethodManager", "<init>", "(Landroidx/compose/ui/input/pointer/i;Landroidx/compose/ui/text/input/x;)V", "", "c", "()V", "", "immediate", "monitor", "includeInsertionMarker", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", "b", "(ZZZZZZ)V", "Landroidx/compose/ui/text/input/y0;", "textFieldValue", "Landroidx/compose/ui/text/input/m0;", "offsetMapping", "Landroidx/compose/ui/text/m4;", "textLayoutResult", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/v3;", "textFieldToRootTransform", "Lo0/j;", "innerTextFieldBounds", "decorationBoxBounds", "d", "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m0;Landroidx/compose/ui/text/m4;Lkotlin/jvm/functions/Function1;Lo0/j;Lo0/j;)V", "a", "Landroidx/compose/ui/input/pointer/i;", "Landroidx/compose/ui/text/input/x;", "Ljava/lang/Object;", "lock", "Z", "monitorEnabled", "e", "hasPendingImmediateRequest", "f", "g", "h", "i", "j", "Landroidx/compose/ui/text/input/y0;", "k", "Landroidx/compose/ui/text/m4;", "l", "Landroidx/compose/ui/text/input/m0;", "m", "Lkotlin/jvm/functions/Function1;", "n", "Lo0/j;", "o", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "p", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "builder", "q", "[F", "matrix", "Landroid/graphics/Matrix;", "r", "Landroid/graphics/Matrix;", "androidMatrix", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f36672s = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.input.pointer.i f36673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final x f36674b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f36676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f36677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f36678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f36679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f36680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f36681i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private y0 f36682j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private m4 f36683k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private m0 f36684l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private o0.j f36686n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.m
    private o0.j f36687o;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Object f36675c = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private Function1<? super v3, Unit> f36685m = b.f36692b;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final CursorAnchorInfo.Builder f36688p = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final float[] f36689q = v3.c(null, 1, null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final Matrix f36690r = new Matrix();

    /* JADX INFO: compiled from: CursorAnchorInfoController.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/graphics/v3;", "it", "", "d", "([F)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<v3, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f36691b = new a(1);

        a() {
            super(1);
        }

        public final void d(float[] fArr) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(v3 v3Var) {
            v3Var.A();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: CursorAnchorInfoController.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/graphics/v3;", "it", "", "d", "([F)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<v3, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f36692b = new b(1);

        b() {
            super(1);
        }

        public final void d(float[] fArr) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(v3 v3Var) {
            v3Var.A();
            return Unit.f107790a;
        }
    }

    public f(@qd.l androidx.compose.ui.input.pointer.i iVar, @qd.l x xVar) {
        this.f36673a = iVar;
        this.f36674b = xVar;
    }

    private final void c() {
        if (this.f36674b.isActive()) {
            this.f36685m.invoke(v3.a(this.f36689q));
            this.f36673a.t(this.f36689q);
            androidx.compose.ui.graphics.s0.a(this.f36690r, this.f36689q);
            x xVar = this.f36674b;
            CursorAnchorInfo.Builder builder = this.f36688p;
            y0 y0Var = this.f36682j;
            Intrinsics.m(y0Var);
            m0 m0Var = this.f36684l;
            Intrinsics.m(m0Var);
            m4 m4Var = this.f36683k;
            Intrinsics.m(m4Var);
            Matrix matrix = this.f36690r;
            o0.j jVar = this.f36686n;
            Intrinsics.m(jVar);
            o0.j jVar2 = this.f36687o;
            Intrinsics.m(jVar2);
            xVar.d(e.b(builder, y0Var, m0Var, m4Var, matrix, jVar, jVar2, this.f36678f, this.f36679g, this.f36680h, this.f36681i));
            this.f36677e = false;
        }
    }

    public final void a() {
        synchronized (this.f36675c) {
            this.f36682j = null;
            this.f36684l = null;
            this.f36683k = null;
            this.f36685m = a.f36691b;
            this.f36686n = null;
            this.f36687o = null;
            Unit unit = Unit.f107790a;
        }
    }

    public final void b(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        synchronized (this.f36675c) {
            try {
                this.f36678f = z12;
                this.f36679g = z13;
                this.f36680h = z14;
                this.f36681i = z15;
                if (z10) {
                    this.f36677e = true;
                    if (this.f36682j != null) {
                        c();
                    }
                }
                this.f36676d = z11;
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(@qd.l y0 y0Var, @qd.l m0 m0Var, @qd.l m4 m4Var, @qd.l Function1<? super v3, Unit> function1, @qd.l o0.j jVar, @qd.l o0.j jVar2) {
        synchronized (this.f36675c) {
            try {
                this.f36682j = y0Var;
                this.f36684l = m0Var;
                this.f36683k = m4Var;
                this.f36685m = function1;
                this.f36686n = jVar;
                this.f36687o = jVar2;
                if (this.f36677e || this.f36676d) {
                    c();
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}