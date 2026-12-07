package androidx.compose.ui.platform;

import android.content.Context;
import android.os.IBinder;
import android.os.Trace;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.w6;
import androidx.compose.ui.i0;
import androidx.compose.ui.platform.h5;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ComposeView.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\fJ\u0017\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\nH'¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\n¢\u0006\u0004\b%\u0010\fJ\u0017\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u0013H\u0007¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\n¢\u0006\u0004\b)\u0010\fJ\u000f\u0010*\u001a\u00020\nH\u0014¢\u0006\u0004\b*\u0010\fJ\u001f\u0010-\u001a\u00020\n2\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0006H\u0004¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\n2\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0006H\u0010¢\u0006\u0004\b/\u0010.J7\u00106\u001a\u00020\n2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u0006H\u0004¢\u0006\u0004\b6\u00107J7\u00108\u001a\u00020\n2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u0006H\u0010¢\u0006\u0004\b8\u00107J\u0017\u0010:\u001a\u00020\n2\u0006\u00109\u001a\u00020\u0006H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u000200H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\n2\u0006\u0010<\u001a\u000200H\u0016¢\u0006\u0004\b>\u0010?J\u0019\u0010A\u001a\u00020\n2\b\u0010@\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\bA\u0010BJ!\u0010A\u001a\u00020\n2\b\u0010@\u001a\u0004\u0018\u00010\u00162\u0006\u0010C\u001a\u00020\u0006H\u0016¢\u0006\u0004\bA\u0010DJ)\u0010A\u001a\u00020\n2\b\u0010@\u001a\u0004\u0018\u00010\u00162\u0006\u0010E\u001a\u00020\u00062\u0006\u0010F\u001a\u00020\u0006H\u0016¢\u0006\u0004\bA\u0010GJ#\u0010A\u001a\u00020\n2\b\u0010@\u001a\u0004\u0018\u00010\u00162\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bA\u0010JJ+\u0010A\u001a\u00020\n2\b\u0010@\u001a\u0004\u0018\u00010\u00162\u0006\u0010C\u001a\u00020\u00062\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bA\u0010KJ+\u0010L\u001a\u0002002\b\u0010@\u001a\u0004\u0018\u00010\u00162\u0006\u0010C\u001a\u00020\u00062\b\u0010I\u001a\u0004\u0018\u00010HH\u0014¢\u0006\u0004\bL\u0010MJ3\u0010L\u001a\u0002002\b\u0010@\u001a\u0004\u0018\u00010\u00162\u0006\u0010C\u001a\u00020\u00062\b\u0010I\u001a\u0004\u0018\u00010H2\u0006\u0010N\u001a\u000200H\u0014¢\u0006\u0004\bL\u0010OJ\u000f\u0010P\u001a\u000200H\u0016¢\u0006\u0004\bP\u0010=R\u001e\u0010T\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR(\u0010[\u001a\u0004\u0018\u00010U2\b\u0010V\u001a\u0004\u0018\u00010U8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R(\u0010c\u001a\u0004\u0018\u00010\r2\b\u0010V\u001a\u0004\u0018\u00010\r8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b`\u0010a\"\u0004\bb\u0010\u001eR4\u0010&\u001a\u0004\u0018\u00010\u00132\b\u0010V\u001a\u0004\u0018\u00010\u00138\u0000@@X\u0081\u000e¢\u0006\u0018\n\u0004\bd\u0010e\u0012\u0004\bh\u0010\f\u001a\u0004\bf\u0010\u0015\"\u0004\bg\u0010(R$\u0010l\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b#\u0010j\u0012\u0004\bk\u0010\fR0\u0010q\u001a\u0002002\u0006\u0010V\u001a\u0002008\u0006@FX\u0087\u000e¢\u0006\u0018\n\u0004\b\u001b\u0010m\u0012\u0004\bp\u0010\f\u001a\u0004\bn\u0010=\"\u0004\bo\u0010?R\u0016\u0010r\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010mR\u0016\u0010s\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010mR\u0018\u0010v\u001a\u000200*\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bt\u0010uR\u0014\u0010x\u001a\u0002008TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bw\u0010=R$\u0010}\u001a\u00020y2\u0006\u0010V\u001a\u00020y8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bz\u0010{\"\u0004\b|\u0010;R\u0011\u0010\u007f\u001a\u0002008F¢\u0006\u0006\u001a\u0004\b~\u0010=¨\u0006\u0080\u0001"}, d2 = {"Landroidx/compose/ui/platform/AbstractComposeView;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "i", "()V", "Landroidx/compose/runtime/m0;", "h", "(Landroidx/compose/runtime/m0;)Landroidx/compose/runtime/m0;", "A", "()Landroidx/compose/runtime/m0;", "m", "Landroidx/compose/ui/platform/l1;", "z", "()Landroidx/compose/ui/platform/l1;", "Landroid/view/View;", "contextView", "existingContext", "I", "(Landroid/view/View;Landroidx/compose/ui/platform/l1;)Landroidx/compose/ui/platform/l1;", "g", "parent", "D", "(Landroidx/compose/runtime/m0;)V", "Landroidx/compose/ui/platform/h5;", "strategy", "H", "(Landroidx/compose/ui/platform/h5;)V", "f", "(Landroidx/compose/runtime/h0;I)V", "j", "composeViewContext", "k", "(Landroidx/compose/ui/platform/l1;)V", "l", "onAttachedToWindow", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "w", "", "changed", "left", "top", "right", "bottom", "onLayout", "(ZIIII)V", "v", "layoutDirection", "onRtlPropertiesChanged", "(I)V", "isTransitionGroup", "()Z", "setTransitionGroup", "(Z)V", "child", "addView", "(Landroid/view/View;)V", "index", "(Landroid/view/View;I)V", "width", "height", "(Landroid/view/View;II)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "addViewInLayout", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)Z", "preventRequestLayout", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z", "shouldDelayChildPressedState", "Ljava/lang/ref/WeakReference;", "a", "Ljava/lang/ref/WeakReference;", "cachedViewTreeCompositionContext", "Landroid/os/IBinder;", "value", "b", "Landroid/os/IBinder;", "F", "(Landroid/os/IBinder;)V", "previousAttachedWindowToken", "Landroidx/compose/runtime/l0;", "c", "Landroidx/compose/runtime/l0;", "composition", "d", "Landroidx/compose/runtime/m0;", "E", "parentContext", "e", "Landroidx/compose/ui/platform/l1;", "o", "C", "p", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "q", "disposeViewCompositionStrategy", "Z", "t", "G", "u", "showLayoutBounds", "creatingComposition", "isTransitionGroupSet", "x", "(Landroidx/compose/runtime/m0;)Z", "isAlive", "s", "shouldCreateCompositionOnAttachedToWindow", "Landroidx/compose/ui/platform/y0;", "n", "()I", "B", "autoClearFocusBehavior", "r", "hasComposition", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nComposeView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeView.android.kt\nandroidx/compose/ui/platform/AbstractComposeView\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,768:1\n50#2:769\n47#2:776\n47#2:777\n1#3:770\n27#4,5:771\n*S KotlinDebug\n*F\n+ 1 ComposeView.android.kt\nandroidx/compose/ui/platform/AbstractComposeView\n*L\n139#1:769\n351#1:776\n458#1:777\n339#1:771,5\n*E\n"})
public abstract class AbstractComposeView extends ViewGroup {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f34944j = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private WeakReference<androidx.compose.runtime.m0> f34945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private IBinder f34946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private androidx.compose.runtime.l0 f34947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private androidx.compose.runtime.m0 f34948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private l1 f34949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private Function0<Unit> f34950f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f34951g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f34952h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f34953i;

    /* JADX INFO: compiled from: ComposeView.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "(Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {
        a() {
            super(2);
        }

        @androidx.compose.runtime.internal.k0(endOffset = 15426, key = 1003123809, startOffset = 15413)
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1003123809, i10, -1, "androidx.compose.ui.platform.AbstractComposeView.ensureCompositionCreated.<anonymous>.<anonymous> (ComposeView.android.kt:340)");
            }
            AbstractComposeView.this.f(h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    @JvmOverloads
    public AbstractComposeView(@qd.l Context context) {
        this(context, null, 0, 6, null);
    }

    private final androidx.compose.runtime.m0 A() {
        androidx.compose.runtime.m0 m0Var;
        androidx.compose.runtime.m0 m0VarE = this.f34948d;
        if (m0VarE == null) {
            m0VarE = x5.e(this);
            androidx.compose.runtime.m0 m0Var2 = null;
            if (m0VarE != null) {
                h(m0VarE);
            } else {
                m0VarE = null;
            }
            if (m0VarE == null) {
                WeakReference<androidx.compose.runtime.m0> weakReference = this.f34945a;
                if (weakReference != null && (m0Var = weakReference.get()) != null && x(m0Var)) {
                    m0Var2 = m0Var;
                }
                if (m0Var2 != null) {
                    return m0Var2;
                }
                w6 w6VarI = x5.i(this);
                h(w6VarI);
                return w6VarI;
            }
        }
        return m0VarE;
    }

    private final void E(androidx.compose.runtime.m0 m0Var) {
        if (this.f34948d != m0Var) {
            this.f34948d = m0Var;
            if (m0Var != null) {
                this.f34945a = null;
            }
            androidx.compose.runtime.l0 l0Var = this.f34947c;
            if (l0Var != null) {
                l0Var.dispose();
                this.f34947c = null;
                if (isAttachedToWindow()) {
                    m();
                }
            }
        }
    }

    private final void F(IBinder iBinder) {
        if (this.f34946b != iBinder) {
            this.f34946b = iBinder;
            this.f34945a = null;
        }
    }

    private final l1 I(View view, l1 l1Var) {
        androidx.compose.runtime.m0 m0VarA = A();
        androidx.lifecycle.o0 o0VarA = androidx.lifecycle.q2.a(view);
        androidx.lifecycle.o2 o2VarA = androidx.lifecycle.s2.a(view);
        androidx.savedstate.m mVarA = androidx.savedstate.r.a(view);
        if (m0VarA == l1Var.i() && o0VarA == l1Var.p() && o2VarA == l1Var.y() && mVarA == l1Var.r()) {
            return l1Var;
        }
        if (m0VarA.k() != l1Var.i().k()) {
            l();
        }
        if (o0VarA == null) {
            o0VarA = l1Var.p();
        }
        androidx.lifecycle.o0 o0Var = o0VarA;
        if (mVarA == null) {
            mVarA = l1Var.r();
        }
        l1 l1VarB = l1Var.b(view, m0VarA, o0Var, mVarA, o2VarA);
        n1.j(view, l1VarB);
        return l1VarB;
    }

    public static void e(AbstractComposeView abstractComposeView) {
        abstractComposeView.g();
    }

    private final void g() {
        if (isAttachedToWindow()) {
            F(getWindowToken());
            if (this.f34949e == null) {
                AndroidComposeView androidComposeView = null;
                if (getChildCount() != 0) {
                    View childAt = getChildAt(0);
                    if (childAt instanceof AndroidComposeView) {
                        androidComposeView = (AndroidComposeView) childAt;
                    }
                }
                if (androidComposeView != null) {
                    androidComposeView.V2(I(n1.e(this), androidComposeView.M1()));
                }
            }
            if (s()) {
                m();
            }
        }
    }

    private final androidx.compose.runtime.m0 h(androidx.compose.runtime.m0 m0Var) {
        androidx.compose.runtime.m0 m0Var2 = x(m0Var) ? m0Var : null;
        if (m0Var2 != null) {
            this.f34945a = new WeakReference<>(m0Var2);
        }
        return m0Var;
    }

    private final void i() {
        if (this.f34952h) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    private final void m() {
        if (this.f34947c == null) {
            try {
                this.f34952h = true;
                Trace.beginSection("Compose:initializeView");
                try {
                    l1 l1VarZ = this.f34949e;
                    if (l1VarZ == null) {
                        l1VarZ = z();
                    }
                    this.f34947c = b6.b(this, l1VarZ, new androidx.compose.runtime.internal.z(1003123809, true, new a()));
                    Unit unit = Unit.f107790a;
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } finally {
                this.f34952h = false;
            }
        }
    }

    @a2
    public static /* synthetic */ void p() {
    }

    private static /* synthetic */ void q() {
    }

    @androidx.compose.ui.x
    public static /* synthetic */ void u() {
    }

    private final boolean x(androidx.compose.runtime.m0 m0Var) {
        return !(m0Var instanceof w6) || ((w6) m0Var).H0().getValue().compareTo(w6.e.ShuttingDown) > 0;
    }

    private static final void y(AbstractComposeView abstractComposeView) {
        abstractComposeView.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0007  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final l1 z() {
        l1 l1VarM1;
        androidx.lifecycle.o2 o2VarY;
        if (getChildCount() == 0) {
            l1VarM1 = null;
        } else {
            View childAt = getChildAt(0);
            AndroidComposeView androidComposeView = childAt instanceof AndroidComposeView ? (AndroidComposeView) childAt : null;
            if (androidComposeView != null) {
                l1VarM1 = androidComposeView.M1();
            }
        }
        View viewE = n1.e(this);
        l1 l1VarG = n1.g(viewE);
        if (l1VarG != null) {
            return I(viewE, l1VarG);
        }
        androidx.compose.runtime.m0 m0VarA = A();
        androidx.lifecycle.o0 o0VarA = androidx.lifecycle.q2.a(viewE);
        if (o0VarA == null) {
            o0VarA = l1VarM1 != null ? l1VarM1.p() : null;
            if (o0VarA == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
        }
        androidx.lifecycle.o0 o0Var = o0VarA;
        androidx.savedstate.m mVarA = androidx.savedstate.r.a(viewE);
        if (mVarA == null) {
            mVarA = l1VarM1 != null ? l1VarM1.r() : null;
            if (mVarA == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeSavedStateRegistryOwner!");
            }
        }
        androidx.savedstate.m mVar = mVarA;
        androidx.lifecycle.o2 o2VarA = androidx.lifecycle.s2.a(viewE);
        if (o2VarA == null) {
            o2VarY = l1VarM1 != null ? l1VarM1.y() : null;
        } else {
            o2VarY = o2VarA;
        }
        l1 l1Var = new l1(viewE, m0VarA, o0Var, mVar, o2VarY);
        n1.j(viewE, l1Var);
        return l1Var;
    }

    public final void B(int i10) {
        setTag(i0.b.I, y0.c(i10));
    }

    public final void C(@qd.m l1 l1Var) {
        if (this.f34949e != l1Var) {
            if (l1Var == null) {
                l();
            } else if (getChildCount() != 0) {
                View childAt = getChildAt(0);
                AndroidComposeView androidComposeView = childAt instanceof AndroidComposeView ? (AndroidComposeView) childAt : null;
                if (androidComposeView != null) {
                    if (androidComposeView.getCoroutineContext() != l1Var.i().k()) {
                        l();
                    }
                    androidComposeView.V2(l1Var);
                }
            }
            this.f34949e = l1Var;
        }
    }

    public final void D(@qd.m androidx.compose.runtime.m0 m0Var) {
        E(m0Var);
    }

    public final void G(boolean z10) {
        this.f34951g = z10;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((androidx.compose.ui.node.z1) childAt).i0(z10);
        }
    }

    public final void H(@qd.l h5 h5Var) {
        Function0<Unit> function0 = this.f34950f;
        if (function0 != null) {
            function0.invoke();
        }
        this.f34950f = h5Var.a(this);
    }

    @Override // android.view.ViewGroup
    public void addView(@qd.m View view) {
        i();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    protected boolean addViewInLayout(@qd.m View view, int i10, @qd.m ViewGroup.LayoutParams layoutParams) {
        i();
        return super.addViewInLayout(view, i10, layoutParams);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 9557, key = -403971428, startOffset = 9544)
    @androidx.compose.runtime.q
    @androidx.compose.ui.n0
    public abstract void f(@qd.m androidx.compose.runtime.h0 h0Var, int i10);

    @Override // android.view.ViewGroup
    public boolean isTransitionGroup() {
        return !this.f34953i || super.isTransitionGroup();
    }

    public final void j() {
        l1 l1Var;
        View viewV;
        if (this.f34948d == null && !isAttachedToWindow() && ((l1Var = this.f34949e) == null || l1Var == null || (viewV = l1Var.v()) == null || !viewV.isAttachedToWindow())) {
            throw new IllegalStateException("createComposition requires a previous call to createComposition(ComposeViewContext), a parent reference, or the View to be attached to a window. Attach the View or call setParentCompositionReference.");
        }
        m();
    }

    @a2
    public final void k(@qd.l l1 l1Var) {
        if (!l1Var.v().isAttachedToWindow()) {
            throw new IllegalStateException("createComposition requires the ComposeViewContext's view to be attached to a window.");
        }
        C(l1Var);
        m();
    }

    public final void l() {
        View childAt = getChildAt(0);
        AndroidComposeView androidComposeView = childAt instanceof AndroidComposeView ? (AndroidComposeView) childAt : null;
        if (androidComposeView != null) {
            androidComposeView.J2();
        }
        androidx.compose.runtime.l0 l0Var = this.f34947c;
        if (l0Var != null) {
            l0Var.dispose();
        }
        this.f34947c = null;
        requestLayout();
    }

    public final int n() {
        Object tag = getTag(i0.b.I);
        y0 y0Var = tag instanceof y0 ? (y0) tag : null;
        if (y0Var != null) {
            return y0Var.i();
        }
        y0.f35793b.getClass();
        return y0.f35795d;
    }

    @qd.m
    public final l1 o() {
        return this.f34949e;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (x5.h(this).getParent() == null) {
            getHandler().postAtFrontOfQueue(new Runnable() { // from class: androidx.compose.ui.platform.a
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractComposeView.e(this.f35112a);
                }
            });
        } else {
            g();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        v(z10, i10, i11, i12, i13);
    }

    @Override // android.view.View
    protected final void onMeasure(int i10, int i11) {
        m();
        w(i10, i11);
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i10);
        }
    }

    public final boolean r() {
        return this.f34947c != null;
    }

    protected boolean s() {
        return true;
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z10) {
        super.setTransitionGroup(z10);
        this.f34953i = true;
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public final boolean t() {
        return this.f34951g;
    }

    public void v(boolean z10, int i10, int i11, int i12, int i13) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i12 - i10) - getPaddingRight(), (i13 - i11) - getPaddingBottom());
        }
    }

    public void w(int i10, int i11) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i10, i11);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i10)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i11) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i11)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    @JvmOverloads
    public AbstractComposeView(@qd.l Context context, @qd.m AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    @JvmOverloads
    public AbstractComposeView(@qd.l Context context, @qd.m AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        h5.f35322a.getClass();
        this.f34950f = h5.c.f35329b.a(this);
    }

    @Override // android.view.ViewGroup
    public void addView(@qd.m View view, int i10) {
        i();
        super.addView(view, i10);
    }

    @Override // android.view.ViewGroup
    protected boolean addViewInLayout(@qd.m View view, int i10, @qd.m ViewGroup.LayoutParams layoutParams, boolean z10) {
        i();
        return super.addViewInLayout(view, i10, layoutParams, z10);
    }

    @Override // android.view.ViewGroup
    public void addView(@qd.m View view, int i10, int i11) {
        i();
        super.addView(view, i10, i11);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(@qd.m View view, @qd.m ViewGroup.LayoutParams layoutParams) {
        i();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public void addView(@qd.m View view, int i10, @qd.m ViewGroup.LayoutParams layoutParams) {
        i();
        super.addView(view, i10, layoutParams);
    }

    public /* synthetic */ AbstractComposeView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}