package androidx.compose.material3.internal;

import android.graphics.Outline;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.Window;
import androidx.compose.material3.qs;
import androidx.compose.material3.tl;
import androidx.compose.ui.i0;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.platform.o5;
import androidx.core.view.r4;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BasicEdgeToEdgeDialog.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002BM\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J(\u0010%\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0011\u0010$\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b#¢\u0006\u0004\b%\u0010&J;\u0010'\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0004¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010*R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006A"}, d2 = {"Landroidx/compose/material3/internal/x1;", "Landroidx/activity/i0;", "Landroidx/compose/ui/platform/o5;", "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/window/l;", "properties", "Landroid/view/View;", "composeView", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/e;", "density", "Ljava/util/UUID;", "dialogId", "", "lightStatusBars", "lightNavigationBars", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/l;Landroid/view/View;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Ljava/util/UUID;ZZ)V", "q", "(Landroidx/compose/ui/unit/x;)V", "Landroidx/compose/ui/window/x;", "securePolicy", "r", "(Landroidx/compose/ui/window/x;)V", "", "keyCode", "Landroid/view/KeyEvent;", "event", "onKeyUp", "(ILandroid/view/KeyEvent;)Z", "Landroidx/compose/runtime/m0;", "parentComposition", "Landroidx/compose/runtime/q;", "children", "p", "(Landroidx/compose/runtime/m0;Lkotlin/jvm/functions/Function2;)V", "s", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/l;Landroidx/compose/ui/unit/x;ZZ)V", "o", "()V", "Landroid/view/MotionEvent;", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "cancel", "e", "Lkotlin/jvm/functions/Function0;", "f", "Landroidx/compose/ui/window/l;", "g", "Landroid/view/View;", "Landroidx/compose/material3/internal/w1;", "h", "Landroidx/compose/material3/internal/w1;", "dialogLayout", "Landroidx/compose/ui/unit/i;", "i", "F", "maxSupportedElevation", "Landroidx/compose/ui/platform/AbstractComposeView;", "c", "()Landroidx/compose/ui/platform/AbstractComposeView;", "subCompositionView", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicEdgeToEdgeDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicEdgeToEdgeDialog.android.kt\nandroidx/compose/material3/internal/DialogWrapper\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,343:1\n113#2:344\n1#3:345\n*S KotlinDebug\n*F\n+ 1 BasicEdgeToEdgeDialog.android.kt\nandroidx/compose/material3/internal/DialogWrapper\n*L\n170#1:344\n*E\n"})
final class x1 extends androidx.activity.i0 implements o5 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private Function0<Unit> f23563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.window.l f23564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final View f23565g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final w1 f23566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f23567i;

    /* JADX INFO: compiled from: BasicEdgeToEdgeDialog.android.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/material3/internal/x1$a", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "result", "", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRect(0, 0, view.getWidth(), view.getHeight());
            outline.setAlpha(0.0f);
        }
    }

    /* JADX INFO: compiled from: BasicEdgeToEdgeDialog.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23568a;

        static {
            int[] iArr = new int[androidx.compose.ui.unit.x.values().length];
            try {
                iArr[androidx.compose.ui.unit.x.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.ui.unit.x.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f23568a = iArr;
        }
    }

    public x1(@qd.l Function0<Unit> function0, @qd.l androidx.compose.ui.window.l lVar, @qd.l View view, @qd.l androidx.compose.ui.unit.x xVar, @qd.l androidx.compose.ui.unit.e eVar, @qd.l UUID uuid, boolean z10, boolean z11) {
        super(new ContextThemeWrapper(view.getContext(), qs.c.f26556b), 0, 2, null);
        this.f23563e = function0;
        this.f23564f = lVar;
        this.f23565g = view;
        float f10 = 8;
        this.f23567i = f10;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        androidx.core.view.q2.c(window, false);
        w1 w1Var = new w1(getContext(), window);
        w1Var.setTag(i0.b.J, "Dialog:" + uuid);
        w1Var.setClipChildren(false);
        w1Var.setElevation(eVar.va(f10));
        w1Var.setOutlineProvider(new a());
        this.f23566h = w1Var;
        setContentView(w1Var);
        androidx.lifecycle.q2.b(w1Var, androidx.lifecycle.q2.a(view));
        androidx.lifecycle.s2.b(w1Var, androidx.lifecycle.s2.a(view));
        androidx.savedstate.r.b(w1Var, androidx.savedstate.r.a(view));
        s(this.f23563e, this.f23564f, xVar, z10, z11);
    }

    private final void q(androidx.compose.ui.unit.x xVar) {
        w1 w1Var = this.f23566h;
        int i10 = b.f23568a[xVar.ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            i11 = 0;
        } else if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        w1Var.setLayoutDirection(i11);
    }

    private final void r(androidx.compose.ui.window.x xVar) {
        boolean zP = s0.p(xVar, tl.p(this.f23565g));
        Window window = getWindow();
        Intrinsics.m(window);
        window.setFlags(zP ? 8192 : -8193, 8192);
    }

    @Override // androidx.compose.ui.platform.o5
    @qd.l
    public AbstractComposeView c() {
        return this.f23566h;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
    }

    public final void o() {
        this.f23566h.l();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, @qd.l KeyEvent keyEvent) {
        if (!this.f23564f.b() || !keyEvent.isTracking() || keyEvent.isCanceled() || i10 != 111) {
            return super.onKeyUp(i10, keyEvent);
        }
        this.f23563e.invoke();
        return true;
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(@qd.l MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zOnTouchEvent) {
            this.f23563e.invoke();
        }
        return zOnTouchEvent;
    }

    public final void p(@qd.l androidx.compose.runtime.m0 m0Var, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
        this.f23566h.M(m0Var, function2);
    }

    public final void s(@qd.l Function0<Unit> function0, @qd.l androidx.compose.ui.window.l lVar, @qd.l androidx.compose.ui.unit.x xVar, boolean z10, boolean z11) {
        this.f23563e = function0;
        this.f23564f = lVar;
        r(lVar.d());
        q(xVar);
        Window window = getWindow();
        if (window != null) {
            r4 r4Var = new r4(window, window.getDecorView());
            r4Var.i(z10);
            r4Var.h(z11);
            window.setLayout(-1, -1);
            window.setSoftInputMode(Build.VERSION.SDK_INT >= 30 ? 48 : 16);
        }
    }
}