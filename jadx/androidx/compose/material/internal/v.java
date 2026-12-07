package androidx.compose.material.internal;

import android.R;
import android.annotation.SuppressLint;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.compose.foundation.s0;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y8;
import androidx.compose.ui.i0;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.platform.o5;
import androidx.compose.ui.unit.x;
import androidx.lifecycle.q2;
import androidx.lifecycle.s2;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ExposedDropdownMenuPopup.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B?\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0005¢\u0006\u0004\b\u001e\u0010\u001fJ(\u0010$\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 2\u0011\u0010#\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\"¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0005H\u0017¢\u0006\u0004\b&\u0010'J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b+\u0010,J-\u0010-\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u0005¢\u0006\u0004\b/\u0010\u001fJ\r\u00100\u001a\u00020\u0005¢\u0006\u0004\b0\u0010\u001fJ\u0019\u00102\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0005H\u0016¢\u0006\u0004\b7\u0010\u001fR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010H\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\"\u0010O\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010U\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010\u0016R/\u0010]\u001a\u0004\u0018\u00010\u001b2\b\u0010V\u001a\u0004\u0018\u00010\u001b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R/\u0010d\u001a\u0004\u0018\u00010^2\b\u0010V\u001a\u0004\u0018\u00010^8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b_\u0010X\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u001b\u0010i\u001a\u00020*8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u0014\u0010m\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010p\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010r\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010oR(\u0010w\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010t\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020*0s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vRA\u0010#\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\"2\u0011\u0010V\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\"8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bx\u0010X\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R$\u0010\u007f\u001a\u00020*2\u0006\u0010}\u001a\u00020*8\u0014@RX\u0094\u000e¢\u0006\f\n\u0004\b~\u0010{\u001a\u0004\b_\u0010hR\u0017\u0010\u0082\u0001\u001a\u00020\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001¨\u0006\u0083\u0001"}, d2 = {"Landroidx/compose/material/internal/v;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroidx/compose/ui/platform/o5;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lkotlin/Function0;", "", "onDismissRequest", "", "testTag", "Landroid/view/View;", "composeView", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/window/v;", "initialPositionProvider", "Ljava/util/UUID;", "popupId", "<init>", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroid/view/View;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/window/v;Ljava/util/UUID;)V", "Landroidx/compose/ui/unit/x;", "layoutDirection", "g0", "(Landroidx/compose/ui/unit/x;)V", "Landroid/view/WindowManager$LayoutParams;", "O", "()Landroid/view/WindowManager$LayoutParams;", "Landroid/graphics/Rect;", "Landroidx/compose/ui/unit/t;", "h0", "(Landroid/graphics/Rect;)Landroidx/compose/ui/unit/t;", "f0", "()V", "Landroidx/compose/runtime/m0;", "parent", "Landroidx/compose/runtime/q;", "content", "Y", "(Landroidx/compose/runtime/m0;Lkotlin/jvm/functions/Function2;)V", "f", "(Landroidx/compose/runtime/h0;I)V", "Landroid/view/KeyEvent;", "event", "", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "i0", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/unit/x;)V", "j0", "P", "Landroid/view/MotionEvent;", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "", "setLayoutDirection", "(I)V", "onGlobalLayout", "k", "Lkotlin/jvm/functions/Function0;", "l", "Ljava/lang/String;", "X", "()Ljava/lang/String;", "e0", "(Ljava/lang/String;)V", "m", "Landroid/view/View;", "Landroid/view/WindowManager;", "n", "Landroid/view/WindowManager;", "windowManager", "o", "Landroid/view/WindowManager$LayoutParams;", "params", "p", "Landroidx/compose/ui/window/v;", "W", "()Landroidx/compose/ui/window/v;", "d0", "(Landroidx/compose/ui/window/v;)V", "positionProvider", "q", "Landroidx/compose/ui/unit/x;", "U", "()Landroidx/compose/ui/unit/x;", "b0", "parentLayoutDirection", "<set-?>", "r", "Landroidx/compose/runtime/e5;", "T", "()Landroidx/compose/ui/unit/t;", "a0", "(Landroidx/compose/ui/unit/t;)V", "parentBounds", "Landroidx/compose/ui/unit/v;", "s", "V", "()Landroidx/compose/ui/unit/v;", "c0", "(Landroidx/compose/ui/unit/v;)V", "popupContentSize", "t", "Landroidx/compose/runtime/d9;", "R", "()Z", "canCalculatePosition", "Landroidx/compose/ui/unit/i;", "u", "F", "maxSupportedElevation", "v", "Landroid/graphics/Rect;", "previousWindowVisibleFrame", "w", "tmpWindowVisibleFrame", "Lkotlin/Function2;", "Lo0/g;", "x", "Lkotlin/jvm/functions/Function2;", "dismissOnOutsideClick", "y", "S", "()Lkotlin/jvm/functions/Function2;", "Z", "(Lkotlin/jvm/functions/Function2;)V", "value", "z", "shouldCreateCompositionOnAttachedToWindow", "c", "()Landroidx/compose/ui/platform/AbstractComposeView;", "subCompositionView", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension({"SMAP\nExposedDropdownMenuPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenuPopup.android.kt\nandroidx/compose/material/internal/PopupLayout\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 9 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,460:1\n113#2:461\n1#3:462\n85#4:463\n117#4,2:464\n85#4:466\n117#4,2:467\n85#4:469\n85#4:470\n117#4,2:471\n30#5:473\n80#6:474\n53#6,3:476\n60#6:480\n60#6:483\n70#6:486\n70#6:489\n30#7:475\n65#8:479\n65#8:482\n69#8:485\n69#8:488\n22#9:481\n22#9:484\n22#9:487\n22#9:490\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenuPopup.android.kt\nandroidx/compose/material/internal/PopupLayout\n*L\n237#1:461\n229#1:463\n229#1:464,2\n230#1:466\n230#1:467,2\n233#1:469\n288#1:470\n288#1:471,2\n344#1:473\n344#1:474\n392#1:476,3\n250#1:480\n251#1:483\n252#1:486\n253#1:489\n392#1:475\n250#1:479\n251#1:482\n252#1:485\n253#1:488\n250#1:481\n251#1:484\n252#1:487\n253#1:490\n*E\n"})
final class v extends AbstractComposeView implements o5, ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private Function0<Unit> f17704k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private String f17705l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final View f17706m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final WindowManager f17707n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final WindowManager.LayoutParams f17708o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.window.v f17709p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private x f17710q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final e5 f17711r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final e5 f17712s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final d9 f17713t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final float f17714u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final Rect f17715v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private final Rect f17716w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private final Function2<o0.g, androidx.compose.ui.unit.t, Boolean> f17717x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private final e5 f17718y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f17719z;

    /* JADX INFO: compiled from: ExposedDropdownMenuPopup.android.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/material/internal/v$a", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "result", "", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRect(0, 0, view.getWidth(), view.getHeight());
            outline.setAlpha(0.0f);
        }
    }

    /* JADX INFO: compiled from: ExposedDropdownMenuPopup.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f17720a;

        static {
            int[] iArr = new int[x.values().length];
            try {
                iArr[x.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[x.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f17720a = iArr;
        }
    }

    public v(@qd.m Function0<Unit> function0, @qd.l String str, @qd.l View view, @qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.window.v vVar, @qd.l UUID uuid) {
        super(view.getContext(), null, 0, 6, null);
        this.f17704k = function0;
        this.f17705l = str;
        this.f17706m = view;
        Object systemService = view.getContext().getSystemService("window");
        Intrinsics.n(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f17707n = (WindowManager) systemService;
        this.f17708o = O();
        this.f17709p = vVar;
        this.f17710q = x.Ltr;
        this.f17711r = y8.g(null, null, 2, null);
        this.f17712s = y8.g(null, null, 2, null);
        this.f17713t = t8.e(new Function0() { // from class: androidx.compose.material.internal.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(v.N(this.f17703a));
            }
        });
        float f10 = 8;
        this.f17714u = f10;
        this.f17715v = new Rect();
        this.f17716w = new Rect();
        this.f17717x = new u();
        setId(R.id.content);
        q2.b(this, q2.a(view));
        s2.b(this, s2.a(view));
        androidx.savedstate.r.b(this, androidx.savedstate.r.a(view));
        view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        setTag(i0.b.J, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(eVar.va(f10));
        setOutlineProvider(new a());
        this.f17718y = y8.g(androidx.compose.material.internal.b.f17665a.b(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(v vVar, int i10, h0 h0Var, int i11) {
        vVar.f(h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean N(v vVar) {
        return (vVar.T() == null || vVar.V() == null) ? false : true;
    }

    private final WindowManager.LayoutParams O() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        layoutParams.flags = 393248;
        layoutParams.softInputMode = 1;
        layoutParams.type = 1000;
        layoutParams.token = this.f17706m.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(this.f17706m.getContext().getResources().getString(i0.c.f33541e));
        return layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Q(o0.g gVar, androidx.compose.ui.unit.t tVar) {
        if (gVar == null) {
            return false;
        }
        return Float.intBitsToFloat((int) (gVar.B() >> 32)) < ((float) tVar.t()) || Float.intBitsToFloat((int) (gVar.B() >> 32)) > ((float) tVar.x()) || Float.intBitsToFloat((int) (gVar.B() & 4294967295L)) < ((float) tVar.B()) || Float.intBitsToFloat((int) (gVar.B() & 4294967295L)) > ((float) tVar.j());
    }

    private final Function2<h0, Integer, Unit> S() {
        return (Function2) this.f17718y.getValue();
    }

    private final void Z(Function2<? super h0, ? super Integer, Unit> function2) {
        this.f17718y.setValue(function2);
    }

    private final void g0(x xVar) {
        int i10 = b.f17720a[xVar.ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            i11 = 0;
        } else if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        super.setLayoutDirection(i11);
    }

    private final androidx.compose.ui.unit.t h0(Rect rect) {
        return new androidx.compose.ui.unit.t(rect.left, rect.top, rect.right, rect.bottom);
    }

    public final void P() {
        q2.b(this, null);
        this.f17706m.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.f17707n.removeViewImmediate(this);
    }

    public final boolean R() {
        return ((Boolean) this.f17713t.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.m
    public final androidx.compose.ui.unit.t T() {
        return (androidx.compose.ui.unit.t) this.f17711r.getValue();
    }

    @qd.l
    public final x U() {
        return this.f17710q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.m
    public final androidx.compose.ui.unit.v V() {
        return (androidx.compose.ui.unit.v) this.f17712s.getValue();
    }

    @qd.l
    public final androidx.compose.ui.window.v W() {
        return this.f17709p;
    }

    @qd.l
    public final String X() {
        return this.f17705l;
    }

    public final void Y(@qd.l m0 m0Var, @qd.l Function2<? super h0, ? super Integer, Unit> function2) {
        D(m0Var);
        Z(function2);
        this.f17719z = true;
    }

    public final void a0(@qd.m androidx.compose.ui.unit.t tVar) {
        this.f17711r.setValue(tVar);
    }

    public final void b0(@qd.l x xVar) {
        this.f17710q = xVar;
    }

    @Override // androidx.compose.ui.platform.o5
    @qd.l
    public AbstractComposeView c() {
        return this;
    }

    public final void c0(@qd.m androidx.compose.ui.unit.v vVar) {
        this.f17712s.setValue(vVar);
    }

    public final void d0(@qd.l androidx.compose.ui.window.v vVar) {
        this.f17709p = vVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(@qd.l KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 || keyEvent.getKeyCode() == 111) {
            KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
            if (keyDispatcherState == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                keyDispatcherState.startTracking(keyEvent, this);
                return true;
            }
            if (keyEvent.getAction() == 1 && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                Function0<Unit> function0 = this.f17704k;
                if (function0 != null) {
                    function0.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final void e0(@qd.l String str) {
        this.f17705l = str;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    @k0(endOffset = 11970, key = -864350873, startOffset = 11931)
    @androidx.compose.runtime.q
    public void f(@qd.m h0 h0Var, final int i10) {
        int i11;
        h0 h0VarA0 = h0Var.a0(-864350873);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (j0.G()) {
                j0.Q(-864350873, i11, -1, "androidx.compose.material.internal.PopupLayout.Content (ExposedDropdownMenuPopup.android.kt:303)");
            }
            if (s0.a(0, S(), h0VarA0)) {
                j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.internal.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return v.M(this.f17701a, i10, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void f0() {
        this.f17707n.addView(this, this.f17708o);
    }

    public final void i0(@qd.m Function0<Unit> function0, @qd.l String str, @qd.l x xVar) {
        this.f17704k = function0;
        this.f17705l = str;
        g0(xVar);
    }

    public final void j0() {
        androidx.compose.ui.unit.v vVarV;
        androidx.compose.ui.unit.t tVarT = T();
        if (tVarT == null || (vVarV = V()) == null) {
            return;
        }
        long jQ = vVarV.q();
        Rect rect = this.f17715v;
        this.f17706m.getWindowVisibleDisplayFrame(rect);
        androidx.compose.ui.unit.t tVarH0 = h0(rect);
        long jA = this.f17709p.a(tVarT, (((long) tVarH0.G()) << 32) | (((long) tVarH0.r()) & 4294967295L), this.f17710q, jQ);
        WindowManager.LayoutParams layoutParams = this.f17708o;
        layoutParams.x = (int) (jA >> 32);
        layoutParams.y = (int) (jA & 4294967295L);
        this.f17707n.updateViewLayout(this, layoutParams);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f17706m.getWindowVisibleDisplayFrame(this.f17716w);
        if (Intrinsics.g(this.f17716w, this.f17715v)) {
            return;
        }
        j0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0086, code lost:
    
        if (r2.invoke(r1, r0).booleanValue() != false) goto L28;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(@qd.m MotionEvent motionEvent) {
        o0.g gVarD;
        if (motionEvent == null) {
            return super.onTouchEvent(motionEvent);
        }
        if ((motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) || motionEvent.getAction() == 4) {
            androidx.compose.ui.unit.t tVarT = T();
            if (tVarT != null) {
                Function2<o0.g, androidx.compose.ui.unit.t, Boolean> function2 = this.f17717x;
                if (motionEvent.getRawX() == 0.0f || motionEvent.getRawY() == 0.0f) {
                    gVarD = null;
                } else {
                    gVarD = o0.g.d((((long) Float.floatToRawIntBits(motionEvent.getRawX())) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getRawY())) & 4294967295L));
                }
            }
            Function0<Unit> function0 = this.f17704k;
            if (function0 == null) {
                return true;
            }
            function0.invoke();
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    protected boolean s() {
        return this.f17719z;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
    }
}