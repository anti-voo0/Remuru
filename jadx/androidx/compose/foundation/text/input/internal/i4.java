package androidx.compose.foundation.text.input.internal;

import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import androidx.compose.foundation.text.input.internal.d4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJU\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0018\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u000e2\u0006\u0010!\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J5\u0010/\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020$2\u0006\u0010.\u001a\u00020$¢\u0006\u0004\b/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R(\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0004\u0012\u00020\u00060\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\"\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00060\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR$\u0010J\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\"\u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0N0M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u001b\u0010V\u001a\u00020R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010S\u001a\u0004\bT\u0010UR$\u0010]\u001a\u0004\u0018\u00010W8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bT\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u0014\u0010`\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010_¨\u0006a"}, d2 = {"Landroidx/compose/foundation/text/input/internal/i4;", "Landroidx/compose/ui/platform/e3;", "Landroid/view/View;", "view", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/v3;", "", "localToScreen", "Landroidx/compose/foundation/text/input/internal/t3;", "inputMethodManager", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/internal/t3;)V", "s", "()V", "Landroidx/compose/ui/text/input/y0;", "value", "Landroidx/compose/foundation/text/input/internal/d4$a;", "textInputNode", "Landroidx/compose/ui/text/input/u;", "imeOptions", "", "Landroidx/compose/ui/text/input/j;", "onEditCommand", "Landroidx/compose/ui/text/input/t;", "onImeActionPerformed", "u", "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/input/internal/d4$a;Landroidx/compose/ui/text/input/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/inputmethod/EditorInfo;", "outAttributes", "Landroidx/compose/foundation/text/input/internal/s4;", "k", "(Landroid/view/inputmethod/EditorInfo;)Landroidx/compose/foundation/text/input/internal/s4;", "oldValue", "newValue", "v", "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/y0;)V", "Lo0/j;", "rect", "p", "(Lo0/j;)V", "textFieldValue", "Landroidx/compose/ui/text/input/m0;", "offsetMapping", "Landroidx/compose/ui/text/m4;", "textLayoutResult", "innerTextFieldBounds", "decorationBoxBounds", "w", "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m0;Landroidx/compose/ui/text/m4;Lo0/j;Lo0/j;)V", "a", "Landroid/view/View;", "o", "()Landroid/view/View;", "b", "Landroidx/compose/foundation/text/input/internal/t3;", "c", "Lkotlin/jvm/functions/Function1;", "d", "Landroidx/compose/foundation/text/s5;", "e", "Landroidx/compose/foundation/text/s5;", "legacyTextFieldState", "Landroidx/compose/foundation/text/selection/s4;", "f", "Landroidx/compose/foundation/text/selection/s4;", "textFieldSelectionManager", "Landroidx/compose/ui/platform/l5;", "g", "Landroidx/compose/ui/platform/l5;", "viewConfiguration", "h", "Landroidx/compose/ui/text/input/y0;", "n", "()Landroidx/compose/ui/text/input/y0;", "state", "i", "Landroidx/compose/ui/text/input/u;", "", "Ljava/lang/ref/WeakReference;", "j", "Ljava/util/List;", "ics", "Landroid/view/inputmethod/BaseInputConnection;", "Lkotlin/Lazy;", "l", "()Landroid/view/inputmethod/BaseInputConnection;", "baseInputConnection", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "m", "()Landroid/graphics/Rect;", "t", "(Landroid/graphics/Rect;)V", "focusedRect", "Landroidx/compose/foundation/text/input/internal/c4;", "Landroidx/compose/foundation/text/input/internal/c4;", "cursorAnchorInfoController", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class i4 implements androidx.compose.ui.platform.e3 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f13989n = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final View f13990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final t3 f13991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private Function1<? super List<? extends androidx.compose.ui.text.input.j>, Unit> f13992c = new f4();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private Function1<? super androidx.compose.ui.text.input.t, Unit> f13993d = new g4();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private androidx.compose.foundation.text.s5 f13994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private androidx.compose.foundation.text.selection.s4 f13995f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.platform.l5 f13996g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.text.input.y0 f13997h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.text.input.u f13998i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private List<WeakReference<s4>> f13999j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final Lazy f14000k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private Rect f14001l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final c4 f14002m;

    /* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
    @Metadata(d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"androidx/compose/foundation/text/input/internal/i4$a", "Landroidx/compose/foundation/text/input/internal/s3;", "", "Landroidx/compose/ui/text/input/j;", "editCommands", "", "b", "(Ljava/util/List;)V", "Landroidx/compose/ui/text/input/t;", "imeAction", "a", "(I)V", "Landroid/view/KeyEvent;", "event", "c", "(Landroid/view/KeyEvent;)V", "", "immediate", "monitor", "includeInsertionMarker", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", "d", "(ZZZZZZ)V", "Landroidx/compose/foundation/text/input/internal/s4;", "inputConnection", "e", "(Landroidx/compose/foundation/text/input/internal/s4;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements s3 {
        a() {
        }

        @Override // androidx.compose.foundation.text.input.internal.s3
        public void a(int i10) {
            i4.this.f13993d.invoke(androidx.compose.ui.text.input.t.j(i10));
        }

        @Override // androidx.compose.foundation.text.input.internal.s3
        public void b(List<? extends androidx.compose.ui.text.input.j> list) {
            i4.this.f13992c.invoke(list);
        }

        @Override // androidx.compose.foundation.text.input.internal.s3
        public void c(KeyEvent keyEvent) {
            i4.this.l().sendKeyEvent(keyEvent);
        }

        @Override // androidx.compose.foundation.text.input.internal.s3
        public void d(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
            i4.this.f14002m.b(z10, z11, z12, z13, z14, z15);
        }

        @Override // androidx.compose.foundation.text.input.internal.s3
        public void e(s4 s4Var) {
            int size = i4.this.f13999j.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (Intrinsics.g(((WeakReference) i4.this.f13999j.get(i10)).get(), s4Var)) {
                    i4.this.f13999j.remove(i10);
                    return;
                }
            }
        }
    }

    public i4(@qd.l View view, @qd.l Function1<? super androidx.compose.ui.graphics.v3, Unit> function1, @qd.l t3 t3Var) {
        this.f13990a = view;
        this.f13991b = t3Var;
        androidx.compose.ui.text.t4.f37106b.getClass();
        this.f13997h = new androidx.compose.ui.text.input.y0("", androidx.compose.ui.text.t4.f37107c, (androidx.compose.ui.text.t4) null, 4, (DefaultConstructorMarker) null);
        androidx.compose.ui.text.input.u.f36772h.getClass();
        this.f13998i = androidx.compose.ui.text.input.u.f36774j;
        this.f13999j = new ArrayList();
        this.f14000k = LazyKt.b(LazyThreadSafetyMode.NONE, new Function0() { // from class: androidx.compose.foundation.text.input.internal.h4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return i4.j(this.f13978a);
            }
        });
        this.f14002m = new c4(function1, t3Var);
    }

    public static Unit c(androidx.compose.ui.text.input.t tVar) {
        return Unit.f107790a;
    }

    public static Unit d(List list) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BaseInputConnection j(i4 i4Var) {
        return new BaseInputConnection(i4Var.f13990a, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BaseInputConnection l() {
        return (BaseInputConnection) this.f14000k.getValue();
    }

    private static final Unit q(List list) {
        return Unit.f107790a;
    }

    private static final Unit r(androidx.compose.ui.text.input.t tVar) {
        return Unit.f107790a;
    }

    private final void s() {
        this.f13991b.b();
    }

    @Override // androidx.compose.ui.platform.e3
    @qd.l
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public s4 a(@qd.l EditorInfo editorInfo) {
        v1.c(editorInfo, this.f13997h.m(), this.f13997h.l(), this.f13998i, null, 8, null);
        e4.f(editorInfo);
        s4 s4Var = new s4(this.f13997h, new a(), this.f13998i.h(), this.f13994e, this.f13995f, this.f13996g);
        this.f13999j.add(new WeakReference<>(s4Var));
        return s4Var;
    }

    @qd.m
    public final Rect m() {
        return this.f14001l;
    }

    @qd.l
    public final androidx.compose.ui.text.input.y0 n() {
        return this.f13997h;
    }

    @qd.l
    public final View o() {
        return this.f13990a;
    }

    public final void p(@qd.l o0.j jVar) {
        Rect rect;
        this.f14001l = new Rect(MathKt.L0(jVar.t()), MathKt.L0(jVar.B()), MathKt.L0(jVar.x()), MathKt.L0(jVar.j()));
        if (!this.f13999j.isEmpty() || (rect = this.f14001l) == null) {
            return;
        }
        this.f13990a.requestRectangleOnScreen(new Rect(rect));
    }

    public final void t(@qd.m Rect rect) {
        this.f14001l = rect;
    }

    public final void u(@qd.l androidx.compose.ui.text.input.y0 y0Var, @qd.m d4.a aVar, @qd.l androidx.compose.ui.text.input.u uVar, @qd.l Function1<? super List<? extends androidx.compose.ui.text.input.j>, Unit> function1, @qd.l Function1<? super androidx.compose.ui.text.input.t, Unit> function12) {
        this.f13997h = y0Var;
        this.f13998i = uVar;
        this.f13992c = function1;
        this.f13993d = function12;
        this.f13994e = aVar != null ? aVar.Q5() : null;
        this.f13995f = aVar != null ? aVar.r4() : null;
        this.f13996g = aVar != null ? aVar.c() : null;
    }

    public final void v(@qd.m androidx.compose.ui.text.input.y0 y0Var, @qd.l androidx.compose.ui.text.input.y0 y0Var2) {
        boolean z10 = (androidx.compose.ui.text.t4.g(this.f13997h.l(), y0Var2.l()) && Intrinsics.g(this.f13997h.k(), y0Var2.k())) ? false : true;
        this.f13997h = y0Var2;
        int size = this.f13999j.size();
        for (int i10 = 0; i10 < size; i10++) {
            s4 s4Var = this.f13999j.get(i10).get();
            if (s4Var != null) {
                s4Var.p(y0Var2);
            }
        }
        this.f14002m.a();
        if (Intrinsics.g(y0Var, y0Var2)) {
            if (z10) {
                t3 t3Var = this.f13991b;
                int iL = androidx.compose.ui.text.t4.l(y0Var2.l());
                int iK = androidx.compose.ui.text.t4.k(y0Var2.l());
                androidx.compose.ui.text.t4 t4VarK = this.f13997h.k();
                int iL2 = t4VarK != null ? androidx.compose.ui.text.t4.l(t4VarK.r()) : -1;
                androidx.compose.ui.text.t4 t4VarK2 = this.f13997h.k();
                t3Var.a(iL, iK, iL2, t4VarK2 != null ? androidx.compose.ui.text.t4.k(t4VarK2.r()) : -1);
                return;
            }
            return;
        }
        if (y0Var != null && (!Intrinsics.g(y0Var.m(), y0Var2.m()) || (androidx.compose.ui.text.t4.g(y0Var.l(), y0Var2.l()) && !Intrinsics.g(y0Var.k(), y0Var2.k())))) {
            s();
            return;
        }
        int size2 = this.f13999j.size();
        for (int i11 = 0; i11 < size2; i11++) {
            s4 s4Var2 = this.f13999j.get(i11).get();
            if (s4Var2 != null) {
                s4Var2.q(this.f13997h, this.f13991b);
            }
        }
    }

    public final void w(@qd.l androidx.compose.ui.text.input.y0 y0Var, @qd.l androidx.compose.ui.text.input.m0 m0Var, @qd.l androidx.compose.ui.text.m4 m4Var, @qd.l o0.j jVar, @qd.l o0.j jVar2) {
        this.f14002m.d(y0Var, m0Var, m4Var, jVar, jVar2);
    }
}