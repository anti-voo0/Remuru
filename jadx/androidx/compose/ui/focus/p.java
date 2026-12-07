package androidx.compose.ui.focus;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.focus.h;
import androidx.compose.ui.input.key.b;
import androidx.compose.ui.platform.AndroidComposeView;
import kotlin.Metadata;

/* JADX INFO: compiled from: FocusInteropUtils.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0000*\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0002*\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u0011\u001a\u00020\u0010*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0017\u001a\u00020\u0016*\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001a\"\u0014\u0010\u001d\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001c¨\u0006\u001e"}, d2 = {"", "androidDirection", "Landroidx/compose/ui/focus/h;", "d", "(I)Landroidx/compose/ui/focus/h;", "c", "(I)Ljava/lang/Integer;", "Landroidx/compose/ui/input/key/c;", "e", "(Landroid/view/KeyEvent;)Landroidx/compose/ui/focus/h;", "androidLayoutDirection", "Landroidx/compose/ui/unit/x;", "f", "(I)Landroidx/compose/ui/unit/x;", "Landroid/view/View;", "view", "Lo0/j;", "a", "(Landroid/view/View;Landroid/view/View;)Lo0/j;", "direction", "Landroid/graphics/Rect;", "rect", "", "b", "(Landroid/view/View;Ljava/lang/Integer;Landroid/graphics/Rect;)Z", "", "[I", "tempCoordinates", "Landroid/graphics/Rect;", "tempRect", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final int[] f32109a = new int[2];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final Rect f32110b = new Rect();

    @qd.l
    public static final o0.j a(@qd.l View view, @qd.l View view2) {
        int[] iArr = f32109a;
        view.getLocationInWindow(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        view2.getLocationInWindow(iArr);
        float f10 = i10 - iArr[0];
        float f11 = i11 - iArr[1];
        Rect rect = f32110b;
        view.getFocusedRect(rect);
        int i12 = rect.left;
        return new o0.j(i12 + f10, rect.top + f11, f10 + i12 + rect.width(), f11 + rect.top + rect.height());
    }

    public static final boolean b(@qd.l View view, @qd.m Integer num, @qd.m Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if (viewGroup.isFocusable() && !viewGroup.hasFocus()) {
            return viewGroup.requestFocus(num.intValue(), rect);
        }
        if (view instanceof AndroidComposeView) {
            return ((AndroidComposeView) view).requestFocus(num.intValue(), rect);
        }
        if (rect != null) {
            View viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
            return viewFindNextFocusFromRect != null ? viewFindNextFocusFromRect.requestFocus(num.intValue(), rect) : viewGroup.requestFocus(num.intValue(), rect);
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, viewGroup.hasFocus() ? viewGroup.findFocus() : null, num.intValue());
        return viewFindNextFocus != null ? viewFindNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
    }

    @qd.m
    public static final Integer c(int i10) {
        h.a aVar = h.f32076b;
        aVar.getClass();
        if (i10 == h.h()) {
            return 33;
        }
        aVar.getClass();
        if (i10 == h.a()) {
            return 130;
        }
        aVar.getClass();
        if (i10 == h.d()) {
            return 17;
        }
        aVar.getClass();
        if (i10 == h.g()) {
            return 66;
        }
        aVar.getClass();
        if (i10 == h.e()) {
            return 2;
        }
        aVar.getClass();
        return i10 == h.f() ? 1 : null;
    }

    @qd.m
    public static final h d(int i10) {
        if (i10 == 1) {
            h.f32076b.getClass();
            return h.i(h.f());
        }
        if (i10 == 2) {
            h.f32076b.getClass();
            return h.i(h.e());
        }
        if (i10 == 17) {
            h.f32076b.getClass();
            return h.i(h.d());
        }
        if (i10 == 33) {
            h.f32076b.getClass();
            return h.i(h.h());
        }
        if (i10 == 66) {
            h.f32076b.getClass();
            return h.i(h.g());
        }
        if (i10 != 130) {
            return null;
        }
        h.f32076b.getClass();
        return h.i(h.a());
    }

    @qd.m
    public static final h e(@qd.l KeyEvent keyEvent) {
        int iE;
        long jA = androidx.compose.ui.input.key.e.a(keyEvent);
        b.a aVar = androidx.compose.ui.input.key.b.f33566b;
        aVar.getClass();
        if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33614j)) {
            h.f32076b.getClass();
            return h.i(h.f());
        }
        aVar.getClass();
        if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33620k)) {
            h.f32076b.getClass();
            return h.i(h.e());
        }
        aVar.getClass();
        if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.C0)) {
            if (keyEvent.isShiftPressed()) {
                h.f32076b.getClass();
                iE = h.f();
            } else {
                h.f32076b.getClass();
                iE = h.e();
            }
            return h.i(iE);
        }
        aVar.getClass();
        if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33692w)) {
            h.f32076b.getClass();
            return h.i(h.g());
        }
        aVar.getClass();
        if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33686v)) {
            h.f32076b.getClass();
            return h.i(h.d());
        }
        aVar.getClass();
        if (!androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33674t)) {
            aVar.getClass();
            if (!androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33646o1)) {
                aVar.getClass();
                if (!androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33680u)) {
                    aVar.getClass();
                    if (!androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33652p1)) {
                        aVar.getClass();
                        if (!androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33698x)) {
                            aVar.getClass();
                            if (!androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.H0)) {
                                aVar.getClass();
                                if (!androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.B2)) {
                                    aVar.getClass();
                                    if (!androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33602h)) {
                                        aVar.getClass();
                                        if (!androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.K0)) {
                                            return null;
                                        }
                                    }
                                    h.f32076b.getClass();
                                    return h.i(h.c());
                                }
                            }
                        }
                        h.f32076b.getClass();
                        return h.i(h.b());
                    }
                }
                h.f32076b.getClass();
                return h.i(h.a());
            }
        }
        h.f32076b.getClass();
        return h.i(h.h());
    }

    @qd.m
    public static final androidx.compose.ui.unit.x f(int i10) {
        if (i10 == 0) {
            return androidx.compose.ui.unit.x.Ltr;
        }
        if (i10 != 1) {
            return null;
        }
        return androidx.compose.ui.unit.x.Rtl;
    }
}