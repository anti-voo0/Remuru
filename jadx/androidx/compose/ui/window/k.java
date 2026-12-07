package androidx.compose.ui.window;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.foundation.s0;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.t8;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.core.view.d1;
import androidx.core.view.o3;
import androidx.core.view.r2;
import androidx.core.view.y1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: AndroidDialog.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0080\u0001\u0010\u0018\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u000f\u001a\u00028\u00002`\u0010\u0017\u001a\\\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00028\u00000\u0010H\u0082\b¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\nH\u0010¢\u0006\u0004\b\"\u0010#J7\u0010%\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH\u0010¢\u0006\u0004\b%\u0010&J(\u0010,\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020'2\u0011\u0010+\u001a\r\u0012\u0004\u0012\u00020\u001d0)¢\u0006\u0002\b*¢\u0006\u0004\b,\u0010-J\u001f\u00101\u001a\u00020/2\u0006\u0010%\u001a\u00020.2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\u001a2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u001dH\u0017¢\u0006\u0004\b7\u00108R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<RA\u0010+\u001a\r\u0012\u0004\u0012\u00020\u001d0)¢\u0006\u0002\b*2\u0011\u0010=\u001a\r\u0012\u0004\u0012\u00020\u001d0)¢\u0006\u0002\b*8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010ER\u0016\u0010H\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010ER$\u0010M\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020\u001a8\u0014@RX\u0094\u000e¢\u0006\f\n\u0004\bJ\u0010E\u001a\u0004\bK\u0010L¨\u0006N"}, d2 = {"Landroidx/compose/ui/window/k;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroidx/compose/ui/window/m;", "Landroidx/core/view/d1;", "Landroid/content/Context;", "context", "Landroid/view/Window;", "window", "<init>", "(Landroid/content/Context;Landroid/view/Window;)V", "", "height", "L", "(Landroid/view/Window;I)I", "T", "unchangedValue", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "left", "top", "right", "bottom", "block", "M", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function4;)Ljava/lang/Object;", "", "usePlatformDefaultWidth", "decorFitsSystemWindows", "", "Q", "(ZZ)V", "widthMeasureSpec", "heightMeasureSpec", "w", "(II)V", "changed", "v", "(ZIIII)V", "Landroidx/compose/runtime/m0;", "parent", "Lkotlin/Function0;", "Landroidx/compose/runtime/q;", "content", "O", "(Landroidx/compose/runtime/m0;Lkotlin/jvm/functions/Function2;)V", "Landroid/view/View;", "Landroidx/core/view/o3;", "insets", "onApplyWindowInsets", "(Landroid/view/View;Landroidx/core/view/o3;)Landroidx/core/view/o3;", "Landroid/view/MotionEvent;", "event", "N", "(Landroid/view/MotionEvent;)Z", "f", "(Landroidx/compose/runtime/h0;I)V", "k", "Landroid/view/Window;", "getWindow", "()Landroid/view/Window;", "<set-?>", "l", "Landroidx/compose/runtime/e5;", "K", "()Lkotlin/jvm/functions/Function2;", "P", "(Lkotlin/jvm/functions/Function2;)V", "m", "Z", "n", "o", "hasCalledSetLayout", "value", "p", "s", "()Z", "shouldCreateCompositionOnAttachedToWindow", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/DialogLayout\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,831:1\n481#1,12:837\n85#2:832\n117#2,2:833\n105#3:835\n105#3:836\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/DialogLayout\n*L\n475#1:837,12\n302#1:832\n302#1:833,2\n386#1:835\n387#1:836\n*E\n"})
final class k extends AbstractComposeView implements m, d1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final Window f37528k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final e5 f37529l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f37530m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f37531n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f37532o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f37533p;

    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"androidx/compose/ui/window/k$a", "Landroidx/core/view/r2$b;", "Landroidx/core/view/r2;", "animation", "Landroidx/core/view/r2$a;", "bounds", "e", "(Landroidx/core/view/r2;Landroidx/core/view/r2$a;)Landroidx/core/view/r2$a;", "Landroidx/core/view/o3;", "insets", "", "runningAnimations", "d", "(Landroidx/core/view/o3;Ljava/util/List;)Landroidx/core/view/o3;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/DialogLayout$1\n+ 2 AndroidDialog.android.kt\nandroidx/compose/ui/window/DialogLayout\n*L\n1#1,831:1\n481#2,12:832\n481#2,12:844\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/DialogLayout$1\n*L\n320#1:832,12\n326#1:844,12\n*E\n"})
    public static final class a extends r2.b {
        a() {
            super(1);
        }

        @Override // androidx.core.view.r2.b
        public o3 d(o3 o3Var, List<r2> list) {
            k kVar = k.this;
            if (!kVar.f37531n) {
                View childAt = kVar.getChildAt(0);
                int iMax = Math.max(0, childAt.getLeft());
                int iMax2 = Math.max(0, childAt.getTop());
                int iMax3 = Math.max(0, kVar.getWidth() - childAt.getRight());
                int iMax4 = Math.max(0, kVar.getHeight() - childAt.getBottom());
                if (iMax != 0 || iMax2 != 0 || iMax3 != 0 || iMax4 != 0) {
                    return o3Var.x(iMax, iMax2, iMax3, iMax4);
                }
            }
            return o3Var;
        }

        @Override // androidx.core.view.r2.b
        public r2.a e(r2 r2Var, r2.a aVar) {
            k kVar = k.this;
            if (!kVar.f37531n) {
                View childAt = kVar.getChildAt(0);
                int iMax = Math.max(0, childAt.getLeft());
                int iMax2 = Math.max(0, childAt.getTop());
                int iMax3 = Math.max(0, kVar.getWidth() - childAt.getRight());
                int iMax4 = Math.max(0, kVar.getHeight() - childAt.getBottom());
                if (iMax != 0 || iMax2 != 0 || iMax3 != 0 || iMax4 != 0) {
                    return aVar.c(androidx.core.graphics.m.d(iMax, iMax2, iMax3, iMax4));
                }
            }
            return aVar;
        }
    }

    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b extends Lambda implements Function2<h0, Integer, Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f37536c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i10) {
            super(2);
            this.f37536c = i10;
        }

        public final void d(h0 h0Var, int i10) {
            k.this.f(h0Var, n6.a(this.f37536c | 1));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    public k(@qd.l Context context, @qd.l Window window) {
        super(context, null, 0, 6, null);
        this.f37528k = window;
        this.f37529l = t8.l(i.f37522a.a(), null, 2, null);
        y1.l2(this, this);
        y1.I2(this, new a());
    }

    private final Function2<h0, Integer, Unit> K() {
        return (Function2) this.f37529l.getValue();
    }

    private final int L(Window window, int i10) {
        int i11 = Build.VERSION.SDK_INT;
        return i11 < 30 ? d.f37517a.a(window) : i11 < 32 ? f.f37519a.a(window) : i10;
    }

    private final <T> T M(T t10, Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? extends T> function4) {
        if (!this.f37531n) {
            View childAt = getChildAt(0);
            int iMax = Math.max(0, childAt.getLeft());
            int iMax2 = Math.max(0, childAt.getTop());
            int iMax3 = Math.max(0, getWidth() - childAt.getRight());
            int iMax4 = Math.max(0, getHeight() - childAt.getBottom());
            if (iMax != 0 || iMax2 != 0 || iMax3 != 0 || iMax4 != 0) {
                return function4.H(Integer.valueOf(iMax), Integer.valueOf(iMax2), Integer.valueOf(iMax3), Integer.valueOf(iMax4));
            }
        }
        return t10;
    }

    private final void P(Function2<? super h0, ? super Integer, Unit> function2) {
        this.f37529l.setValue(function2);
    }

    public final boolean N(@qd.l MotionEvent motionEvent) {
        View childAt;
        int iL0;
        if (Math.abs(motionEvent.getX()) > Float.MAX_VALUE || Math.abs(motionEvent.getY()) > Float.MAX_VALUE || (childAt = getChildAt(0)) == null) {
            return false;
        }
        int left = childAt.getLeft() + getLeft();
        int width = childAt.getWidth() + left;
        int top = childAt.getTop() + getTop();
        int height = childAt.getHeight() + top;
        int iL02 = MathKt.L0(motionEvent.getX());
        return left <= iL02 && iL02 <= width && top <= (iL0 = MathKt.L0(motionEvent.getY())) && iL0 <= height;
    }

    public final void O(@qd.l m0 m0Var, @qd.l Function2<? super h0, ? super Integer, Unit> function2) {
        D(m0Var);
        P(function2);
        this.f37533p = true;
        j();
    }

    public final void Q(boolean z10, boolean z11) {
        boolean z12 = (this.f37532o && z10 == this.f37530m && z11 == this.f37531n) ? false : true;
        this.f37530m = z10;
        this.f37531n = z11;
        if (z12) {
            WindowManager.LayoutParams attributes = this.f37528k.getAttributes();
            int i10 = z10 ? -2 : -1;
            if (i10 == attributes.width && this.f37532o) {
                return;
            }
            this.f37528k.setLayout(i10, -2);
            this.f37532o = true;
        }
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    @k0(endOffset = 22352, key = 1735448596, startOffset = 22313)
    @androidx.compose.runtime.q
    public void f(@qd.m h0 h0Var, int i10) {
        int i11;
        h0 h0VarA0 = h0Var.a0(1735448596);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (j0.G()) {
                j0.Q(1735448596, i11, -1, "androidx.compose.ui.window.DialogLayout.Content (AndroidDialog.android.kt:506)");
            }
            if (s0.a(0, K(), h0VarA0)) {
                j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new b(i10));
        }
    }

    @Override // androidx.compose.ui.window.m
    @qd.l
    public Window getWindow() {
        return this.f37528k;
    }

    @Override // androidx.core.view.d1
    @qd.l
    public o3 onApplyWindowInsets(@qd.l View view, @qd.l o3 o3Var) {
        if (!this.f37531n) {
            View childAt = getChildAt(0);
            int iMax = Math.max(0, childAt.getLeft());
            int iMax2 = Math.max(0, childAt.getTop());
            int iMax3 = Math.max(0, getWidth() - childAt.getRight());
            int iMax4 = Math.max(0, getHeight() - childAt.getBottom());
            if (iMax != 0 || iMax2 != 0 || iMax3 != 0 || iMax4 != 0) {
                return o3Var.x(iMax, iMax2, iMax3, iMax4);
            }
        }
        return o3Var;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    protected boolean s() {
        return this.f37533p;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void v(boolean z10, int i10, int i11, int i12, int i13) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int paddingLeft = (((i14 - measuredWidth) - paddingRight) / 2) + getPaddingLeft();
        int paddingTop = (((i15 - measuredHeight) - paddingBottom) / 2) + getPaddingTop();
        childAt.layout(paddingLeft, paddingTop, measuredWidth + paddingLeft, measuredHeight + paddingTop);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void w(int i10, int i11) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.w(i10, i11);
            return;
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i11);
        int iL = (mode == Integer.MIN_VALUE && !this.f37530m && this.f37528k.getAttributes().height == -2) ? this.f37531n ? L(this.f37528k, size2) : size2 + 1 : size2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i12 = size - paddingRight;
        if (i12 < 0) {
            i12 = 0;
        }
        int i13 = iL - paddingBottom;
        int i14 = i13 >= 0 ? i13 : 0;
        int mode2 = View.MeasureSpec.getMode(i10);
        if (mode2 != 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
        }
        if (mode != 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE);
        }
        childAt.measure(i10, i11);
        if (mode2 == Integer.MIN_VALUE) {
            size = Math.min(size, childAt.getMeasuredWidth() + paddingRight);
        } else if (mode2 != 1073741824) {
            size = childAt.getMeasuredWidth() + paddingRight;
        }
        setMeasuredDimension(size, mode != Integer.MIN_VALUE ? mode != 1073741824 ? childAt.getMeasuredHeight() + paddingBottom : size2 : Math.min(size2, childAt.getMeasuredHeight() + paddingBottom));
        if (this.f37531n || childAt.getMeasuredHeight() + paddingBottom <= size2 || this.f37528k.getAttributes().height != -2) {
            return;
        }
        this.f37528k.addFlags(Integer.MIN_VALUE);
        if (this.f37530m) {
            return;
        }
        this.f37528k.setLayout(-1, -1);
    }
}