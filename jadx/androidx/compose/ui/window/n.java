package androidx.compose.ui.window;

import android.R;
import android.graphics.Outline;
import android.os.Build;
import android.os.IBinder;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.Window;
import android.view.WindowManager;
import androidx.activity.f1;
import androidx.activity.i0;
import androidx.activity.k1;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.m0;
import androidx.compose.ui.i0;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.platform.o5;
import androidx.core.view.q2;
import androidx.lifecycle.s2;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidDialog.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B=\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J(\u0010%\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0011\u0010$\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b#¢\u0006\u0004\b%\u0010&J+\u0010'\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0004¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010*R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010?\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006D"}, d2 = {"Landroidx/compose/ui/window/n;", "Landroidx/activity/i0;", "Landroidx/compose/ui/platform/o5;", "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/window/l;", "properties", "Landroid/view/View;", "composeView", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/e;", "density", "Ljava/util/UUID;", "dialogId", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/l;Landroid/view/View;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Ljava/util/UUID;)V", "r", "(Landroidx/compose/ui/window/l;)V", "u", "(Landroidx/compose/ui/unit/x;)V", "Landroidx/compose/ui/window/x;", "securePolicy", "v", "(Landroidx/compose/ui/window/x;)V", "", "keyCode", "Landroid/view/KeyEvent;", "event", "", "onKeyUp", "(ILandroid/view/KeyEvent;)Z", "Landroidx/compose/runtime/m0;", "parentComposition", "Landroidx/compose/runtime/q;", "children", "t", "(Landroidx/compose/runtime/m0;Lkotlin/jvm/functions/Function2;)V", "w", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/l;Landroidx/compose/ui/unit/x;)V", "s", "()V", "Landroid/view/MotionEvent;", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "cancel", "e", "Lkotlin/jvm/functions/Function0;", "f", "Landroidx/compose/ui/window/l;", "g", "Landroid/view/View;", "Landroidx/compose/ui/window/k;", "h", "Landroidx/compose/ui/window/k;", "dialogLayout", "Landroidx/compose/ui/unit/i;", "i", "F", "maxSupportedElevation", "j", "Z", "isPressOutside", "Landroidx/compose/ui/platform/AbstractComposeView;", "c", "()Landroidx/compose/ui/platform/AbstractComposeView;", "subCompositionView", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/DialogWrapper\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,831:1\n118#2:832\n1#3:833\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/DialogWrapper\n*L\n540#1:832\n*E\n"})
final class n extends i0 implements o5 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private Function0<Unit> f37546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private l f37547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final View f37548g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final k f37549h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f37550i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f37551j;

    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/ui/window/n$a", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "result", "", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRect(0, 0, view.getWidth(), view.getHeight());
            outline.setAlpha(0.0f);
        }
    }

    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/activity/f1;", "", "d", "(Landroidx/activity/f1;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<f1, Unit> {
        b() {
            super(1);
        }

        public final void d(f1 f1Var) {
            if (n.this.f37547f.b()) {
                n.this.f37546e.invoke();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(f1 f1Var) {
            d(f1Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37553a;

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
            f37553a = iArr;
        }
    }

    public n(@qd.l Function0<Unit> function0, @qd.l l lVar, @qd.l View view, @qd.l androidx.compose.ui.unit.x xVar, @qd.l androidx.compose.ui.unit.e eVar, @qd.l UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), lVar.a() ? i0.d.f33557a : i0.d.f33558b), 0, 2, null);
        this.f37546e = function0;
        this.f37547f = lVar;
        this.f37548g = view;
        float f10 = 8;
        this.f37550i = f10;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        r(this.f37547f);
        window.requestFeature(1);
        window.setBackgroundDrawableResource(R.color.transparent);
        q2.c(window, this.f37547f.a());
        window.setGravity(17);
        if (!this.f37547f.a()) {
            window.addFlags(65792);
            WindowManager.LayoutParams attributes = window.getAttributes();
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 28) {
                e.f37518a.a(attributes);
            }
            if (i10 >= 30) {
                f fVar = f.f37519a;
                fVar.b(attributes, 0);
                fVar.c(attributes, 0);
            }
            window.setAttributes(attributes);
        }
        k kVar = new k(getContext(), window);
        setTitle(this.f37547f.f());
        kVar.setTag(i0.b.J, "Dialog:" + uuid);
        kVar.setClipChildren(false);
        kVar.setElevation(eVar.va(f10));
        kVar.setOutlineProvider(new a());
        this.f37549h = kVar;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            o(viewGroup);
        }
        setContentView(kVar);
        androidx.lifecycle.q2.b(kVar, androidx.lifecycle.q2.a(view));
        s2.b(kVar, s2.a(view));
        androidx.savedstate.r.b(kVar, androidx.savedstate.r.a(view));
        w(this.f37546e, this.f37547f, xVar);
        k1.b(getOnBackPressedDispatcher(), this, false, new b(), 2, null);
    }

    private static final void o(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof k) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                o(viewGroup2);
            }
        }
    }

    private final void r(l lVar) {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.type = lVar.h();
            IBinder iBinderG = lVar.g();
            if (iBinderG != null) {
                attributes.token = iBinderG;
            }
            window.setAttributes(attributes);
        }
    }

    private final void u(androidx.compose.ui.unit.x xVar) {
        k kVar = this.f37549h;
        int i10 = c.f37553a[xVar.ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            i11 = 0;
        } else if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        kVar.setLayoutDirection(i11);
    }

    private final void v(x xVar) {
        boolean zA = y.a(xVar, androidx.compose.ui.window.c.n(this.f37548g));
        Window window = getWindow();
        Intrinsics.m(window);
        window.setFlags(zA ? 8192 : -8193, 8192);
    }

    @Override // androidx.compose.ui.platform.o5
    @qd.l
    public AbstractComposeView c() {
        return this.f37549h;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, @qd.l KeyEvent keyEvent) {
        if (!this.f37547f.b() || !keyEvent.isTracking() || keyEvent.isCanceled() || i10 != 111) {
            return super.onKeyUp(i10, keyEvent);
        }
        this.f37546e.invoke();
        return true;
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(@qd.l MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (!this.f37547f.c() || this.f37549h.N(motionEvent)) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0 || actionMasked == 1 || actionMasked == 3) {
                this.f37551j = false;
                return zOnTouchEvent;
            }
        } else {
            int actionMasked2 = motionEvent.getActionMasked();
            if (actionMasked2 == 0) {
                this.f37551j = true;
                return true;
            }
            if (actionMasked2 != 1) {
                if (actionMasked2 == 3) {
                    this.f37551j = false;
                    return zOnTouchEvent;
                }
            } else if (this.f37551j) {
                this.f37546e.invoke();
                this.f37551j = false;
                return true;
            }
        }
        return zOnTouchEvent;
    }

    public final void s() {
        this.f37549h.l();
    }

    public final void t(@qd.l m0 m0Var, @qd.l Function2<? super h0, ? super Integer, Unit> function2) {
        this.f37549h.O(m0Var, function2);
    }

    public final void w(@qd.l Function0<Unit> function0, @qd.l l lVar, @qd.l androidx.compose.ui.unit.x xVar) {
        this.f37546e = function0;
        this.f37547f = lVar;
        v(lVar.d());
        u(xVar);
        boolean zA = lVar.a();
        this.f37549h.Q(lVar.e(), zA);
        setCanceledOnTouchOutside(lVar.c());
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(zA ? 0 : Build.VERSION.SDK_INT < 31 ? 16 : 48);
        }
    }
}