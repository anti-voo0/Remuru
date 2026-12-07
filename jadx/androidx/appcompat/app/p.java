package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.i0;
import androidx.annotation.c1;
import androidx.annotation.d0;
import androidx.annotation.j0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.view.b;
import androidx.core.view.i0;
import d.a;

/* JADX INFO: compiled from: AppCompatDialog.java */
/* JADX INFO: loaded from: classes.dex */
public class p extends i0 implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f1781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i0.a f1782f;

    public p(@o0 Context context) {
        this(context, 0);
    }

    private static int q(Context context, int i10) {
        if (i10 != 0) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(a.b.Z0, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // androidx.activity.i0, android.app.Dialog
    public void addContentView(@o0 View view, ViewGroup.LayoutParams layoutParams) {
        k();
        o().f(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        o().L();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return androidx.core.view.i0.e(this.f1782f, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    @q0
    public <T extends View> T findViewById(@d0 int i10) {
        return (T) o().s(i10);
    }

    @Override // android.app.Dialog
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void invalidateOptionsMenu() {
        o().F();
    }

    @o0
    public f o() {
        if (this.f1781e == null) {
            this.f1781e = f.o(this, this);
        }
        return this.f1781e;
    }

    @Override // androidx.activity.i0, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        o().E();
        super.onCreate(bundle);
        o().K(bundle);
    }

    @Override // androidx.activity.i0, android.app.Dialog
    protected void onStop() {
        super.onStop();
        o().Q();
    }

    @Override // androidx.appcompat.app.c
    public void onSupportActionModeFinished(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.c
    public void onSupportActionModeStarted(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.c
    @q0
    public androidx.appcompat.view.b onWindowStartingSupportActionMode(b.a aVar) {
        return null;
    }

    public ActionBar p() {
        return o().C();
    }

    boolean r(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean s(int i10) {
        return o().T(i10);
    }

    @Override // androidx.activity.i0, android.app.Dialog
    public void setContentView(@j0 int i10) {
        k();
        o().X(i10);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        o().h0(charSequence);
    }

    public p(@o0 Context context, int i10) {
        super(context, q(context, i10));
        this.f1782f = new i0.a() { // from class: androidx.appcompat.app.o
            @Override // androidx.core.view.i0.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f1780a.r(keyEvent);
            }
        };
        f fVarO = o();
        fVarO.g0(q(context, i10));
        fVarO.K(null);
    }

    @Override // androidx.activity.i0, android.app.Dialog
    public void setContentView(@o0 View view) {
        k();
        o().Y(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i10) {
        super.setTitle(i10);
        o().h0(getContext().getString(i10));
    }

    @Override // androidx.activity.i0, android.app.Dialog
    public void setContentView(@o0 View view, ViewGroup.LayoutParams layoutParams) {
        k();
        o().Z(view, layoutParams);
    }

    protected p(@o0 Context context, boolean z10, @q0 DialogInterface.OnCancelListener onCancelListener) {
        super(context);
        this.f1782f = new i0.a() { // from class: androidx.appcompat.app.o
            @Override // androidx.core.view.i0.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f1780a.r(keyEvent);
            }
        };
        setCancelable(z10);
        setOnCancelListener(onCancelListener);
    }
}