package androidx.compose.material3;

import android.R;
import android.graphics.Outline;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.Window;
import androidx.compose.material3.qs;
import androidx.compose.ui.i0;
import androidx.compose.ui.platform.AbstractComposeView;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WideNavigationRail.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002Bo\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00040\u0010\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ(\u0010$\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\u0011\u0010#\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\"¢\u0006\u0004\b$\u0010%J+\u0010&\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0004¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00162\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010)R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006A"}, d2 = {"Landroidx/compose/material3/zl;", "Landroidx/activity/i0;", "Landroidx/compose/ui/platform/o5;", "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/material3/cm;", "properties", "Landroid/view/View;", "composeView", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/e;", "density", "Ljava/util/UUID;", "dialogId", "Lkotlin/Function1;", "", "onPredictiveBack", "onPredictiveBackCancelled", "Landroidx/compose/material3/ws;", "predictiveBackState", "", "darkThemeEnabled", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/cm;Landroid/view/View;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Ljava/util/UUID;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/ws;Z)V", "s", "(Landroidx/compose/ui/unit/x;)V", "Landroidx/compose/ui/window/x;", "securePolicy", "t", "(Landroidx/compose/ui/window/x;)V", "Landroidx/compose/runtime/m0;", "parentComposition", "Landroidx/compose/runtime/q;", "children", "r", "(Landroidx/compose/runtime/m0;Lkotlin/jvm/functions/Function2;)V", "u", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/cm;Landroidx/compose/ui/unit/x;)V", "q", "()V", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "cancel", "e", "Lkotlin/jvm/functions/Function0;", "f", "Landroidx/compose/material3/cm;", "g", "Landroid/view/View;", "Landroidx/compose/material3/xl;", "h", "Landroidx/compose/material3/xl;", "dialogLayout", "Landroidx/compose/ui/unit/i;", "i", "F", "maxSupportedElevation", "Landroidx/compose/ui/platform/AbstractComposeView;", "c", "()Landroidx/compose/ui/platform/AbstractComposeView;", "subCompositionView", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWideNavigationRail.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WideNavigationRail.android.kt\nandroidx/compose/material3/ModalWideNavigationRailDialogWrapper\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,487:1\n113#2:488\n1#3:489\n*S KotlinDebug\n*F\n+ 1 WideNavigationRail.android.kt\nandroidx/compose/material3/ModalWideNavigationRailDialogWrapper\n*L\n343#1:488\n*E\n"})
final class zl extends androidx.activity.i0 implements androidx.compose.ui.platform.o5 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private Function0<Unit> f29461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private cm f29462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final View f29463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final xl f29464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f29465i;

    /* JADX INFO: compiled from: WideNavigationRail.android.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/material3/zl$a", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "result", "", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRect(0, 0, view.getWidth(), view.getHeight());
            outline.setAlpha(0.0f);
        }
    }

    /* JADX INFO: compiled from: WideNavigationRail.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29466a;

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
            f29466a = iArr;
        }
    }

    public zl(@qd.l Function0<Unit> function0, @qd.l cm cmVar, @qd.l View view, @qd.l androidx.compose.ui.unit.x xVar, @qd.l androidx.compose.ui.unit.e eVar, @qd.l UUID uuid, @qd.l Function1<? super Float, Unit> function1, @qd.l Function0<Unit> function02, @qd.l ws wsVar, boolean z10) {
        super(new ContextThemeWrapper(view.getContext(), qs.c.f26556b), 0, 2, null);
        this.f29461e = function0;
        this.f29462f = cmVar;
        this.f29463g = view;
        float f10 = 8;
        this.f29465i = f10;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(R.color.transparent);
        androidx.core.view.q2.c(window, false);
        xl xlVar = new xl(getContext(), window, this.f29462f.b(), this.f29461e, function1, function02, wsVar, xVar);
        xlVar.setTag(i0.b.J, "Dialog:" + uuid);
        xlVar.setClipChildren(false);
        xlVar.setElevation(eVar.va(f10));
        xlVar.setOutlineProvider(new a());
        this.f29464h = xlVar;
        setContentView(xlVar);
        androidx.lifecycle.q2.b(xlVar, androidx.lifecycle.q2.a(view));
        androidx.lifecycle.s2.b(xlVar, androidx.lifecycle.s2.a(view));
        androidx.savedstate.r.b(xlVar, androidx.savedstate.r.a(view));
        u(this.f29461e, this.f29462f, xVar);
        androidx.core.view.r4 r4Var = new androidx.core.view.r4(window, window.getDecorView());
        r4Var.i(!z10);
        r4Var.h(!z10);
        androidx.activity.k1.b(getOnBackPressedDispatcher(), this, false, new Function1() { // from class: androidx.compose.material3.yl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return zl.p(this.f29203a, (androidx.activity.f1) obj);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(zl zlVar, androidx.activity.f1 f1Var) {
        if (zlVar.f29462f.b()) {
            zlVar.f29461e.invoke();
        }
        return Unit.f107790a;
    }

    private final void s(androidx.compose.ui.unit.x xVar) {
        xl xlVar = this.f29464h;
        int i10 = b.f29466a[xVar.ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            i11 = 0;
        } else if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        xlVar.setLayoutDirection(i11);
    }

    private final void t(androidx.compose.ui.window.x xVar) {
        boolean zP = androidx.compose.material3.internal.s0.p(xVar, tl.p(this.f29463g));
        Window window = getWindow();
        Intrinsics.m(window);
        window.setFlags(zP ? 8192 : -8193, 8192);
    }

    @Override // androidx.compose.ui.platform.o5
    @qd.l
    public AbstractComposeView c() {
        return this.f29464h;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(@qd.l MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zOnTouchEvent) {
            this.f29461e.invoke();
        }
        return zOnTouchEvent;
    }

    public final void q() {
        this.f29464h.l();
    }

    public final void r(@qd.l androidx.compose.runtime.m0 m0Var, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
        this.f29464h.P(m0Var, function2);
    }

    public final void u(@qd.l Function0<Unit> function0, @qd.l cm cmVar, @qd.l androidx.compose.ui.unit.x xVar) {
        this.f29461e = function0;
        this.f29462f = cmVar;
        t(cmVar.a());
        s(xVar);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(Build.VERSION.SDK_INT >= 30 ? 48 : 16);
        }
    }
}