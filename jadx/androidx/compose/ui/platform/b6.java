package androidx.compose.ui.platform;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.i0;
import androidx.compose.ui.platform.u2;
import java.util.Collections;
import java.util.WeakHashMap;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Wrapper.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a.\u0010\r\u001a\u00020\f*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0011\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\nH\u0001¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/node/l0;", "container", "Landroidx/compose/runtime/a;", "a", "(Landroidx/compose/ui/node/l0;)Landroidx/compose/runtime/a;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroidx/compose/ui/platform/l1;", "composeViewContext", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "Landroidx/compose/runtime/l0;", "b", "(Landroidx/compose/ui/platform/AbstractComposeView;Landroidx/compose/ui/platform/l1;Lkotlin/jvm/functions/Function2;)Landroidx/compose/runtime/l0;", "Landroid/view/ViewGroup$LayoutParams;", "Landroid/view/ViewGroup$LayoutParams;", "DefaultLayoutParams", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWrapper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Wrapper.android.kt\nandroidx/compose/ui/platform/Wrapper_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,169:1\n1#2:170\n*E\n"})
public final class b6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final ViewGroup.LayoutParams f35175a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX INFO: compiled from: Wrapper.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class a implements u2.a, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.m0 f35176a;

        a(androidx.compose.runtime.m0 m0Var) {
            this.f35176a = m0Var;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof u2.a) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.g(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(1, this.f35176a, androidx.compose.runtime.m0.class, "scheduleFrameEndCallback", "scheduleFrameEndCallback(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/CancellationHandle;", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.compose.ui.platform.u2.a
        public final androidx.compose.runtime.m j(Function0<Unit> function0) {
            return this.f35176a.y(function0);
        }
    }

    @qd.l
    public static final androidx.compose.runtime.a<androidx.compose.ui.node.l0> a(@qd.l androidx.compose.ui.node.l0 l0Var) {
        return new androidx.compose.ui.node.t2((Object) l0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final androidx.compose.runtime.l0 b(@qd.l AbstractComposeView abstractComposeView, @qd.l l1 l1Var, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
        AndroidComposeView androidComposeView;
        z5 z5Var;
        b2.f35150a.b();
        if (abstractComposeView.getChildCount() > 0) {
            View childAt = abstractComposeView.getChildAt(0);
            androidComposeView = childAt instanceof AndroidComposeView ? (AndroidComposeView) childAt : null;
            if (androidComposeView != null) {
                androidComposeView.V2(l1Var);
            }
            if (androidComposeView == null) {
                androidComposeView = new AndroidComposeView(abstractComposeView.getContext(), l1Var);
                abstractComposeView.addView(androidComposeView, f35175a);
            }
            androidComposeView.V2(l1Var);
            if (abstractComposeView.o() != null) {
                l1Var.A();
                androidComposeView.W2(true);
            }
            if (l2.e() && androidComposeView.getTag(i0.b.M) == null) {
                androidComposeView.setTag(i0.b.M, Collections.newSetFromMap(new WeakHashMap()));
            }
            Object tag = androidComposeView.getTag(i0.b.N);
            z5Var = tag instanceof z5 ? (z5) tag : null;
            if (z5Var == null) {
                z5Var = new z5(androidComposeView, new androidx.compose.runtime.p0(l1Var.i(), new androidx.compose.ui.node.t2((Object) androidComposeView.getRoot())));
                androidComposeView.setTag(i0.b.N, z5Var);
            }
            z5Var.c(function2);
            androidComposeView.c3(new a(l1Var.i()));
            return z5Var;
        }
        abstractComposeView.removeAllViews();
        androidComposeView = null;
        if (androidComposeView == null) {
        }
        androidComposeView.V2(l1Var);
        if (abstractComposeView.o() != null) {
        }
        if (l2.e()) {
            androidComposeView.setTag(i0.b.M, Collections.newSetFromMap(new WeakHashMap()));
        }
        Object tag2 = androidComposeView.getTag(i0.b.N);
        if (tag2 instanceof z5) {
        }
        if (z5Var == null) {
        }
        z5Var.c(function2);
        androidComposeView.c3(new a(l1Var.i()));
        return z5Var;
    }
}