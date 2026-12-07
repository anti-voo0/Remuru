package androidx.compose.ui.autofill;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import androidx.annotation.x0;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: PlatformAutofillManager.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ'\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/compose/ui/autofill/e0;", "Landroidx/compose/ui/autofill/d0;", "Landroid/view/autofill/AutofillManager;", "platformAndroidManager", "<init>", "(Landroid/view/autofill/AutofillManager;)V", "Landroid/view/View;", "view", "", "semanticsId", "Landroid/graphics/Rect;", "bounds", "", "b", "(Landroid/view/View;ILandroid/graphics/Rect;)V", "c", "(Landroid/view/View;I)V", "Landroid/view/autofill/AutofillValue;", "autofillValue", "a", "(Landroid/view/View;ILandroid/view/autofill/AutofillValue;)V", "", "isVisible", "e", "(Landroid/view/View;IZ)V", "commit", "()V", "cancel", "d", "Landroid/view/autofill/AutofillManager;", "f", "()Landroid/view/autofill/AutofillManager;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@x0(26)
@y0(parameters = 0)
public final class e0 implements d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f31724b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final AutofillManager f31725a;

    public e0(@qd.l AutofillManager autofillManager) {
        this.f31725a = autofillManager;
    }

    @Override // androidx.compose.ui.autofill.d0
    public void a(@qd.l View view, int i10, @qd.l AutofillValue autofillValue) {
        this.f31725a.notifyValueChanged(view, i10, autofillValue);
    }

    @Override // androidx.compose.ui.autofill.d0
    public void b(@qd.l View view, int i10, @qd.l Rect rect) {
        this.f31725a.notifyViewEntered(view, i10, rect);
    }

    @Override // androidx.compose.ui.autofill.d0
    public void c(@qd.l View view, int i10) {
        this.f31725a.notifyViewExited(view, i10);
    }

    @Override // androidx.compose.ui.autofill.d0
    public void cancel() {
        this.f31725a.cancel();
    }

    @Override // androidx.compose.ui.autofill.d0
    public void commit() {
        this.f31725a.commit();
    }

    @Override // androidx.compose.ui.autofill.d0
    public void d(@qd.l View view, int i10, @qd.l Rect rect) {
        this.f31725a.requestAutofill(view, i10, rect);
    }

    @Override // androidx.compose.ui.autofill.d0
    public void e(@qd.l View view, int i10, boolean z10) {
        if (Build.VERSION.SDK_INT >= 27) {
            m mVar = m.f31734a;
            AutofillManager autofillManager = this.f31725a;
            mVar.getClass();
            autofillManager.notifyViewVisibilityChanged(view, i10, z10);
        }
    }

    @qd.l
    public final AutofillManager f() {
        return this.f31725a;
    }
}