package androidx.compose.ui.autofill;

import android.view.View;
import android.view.autofill.AutofillManager;
import androidx.annotation.x0;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutofillDebugUtils.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/autofill/t;", "Landroid/view/autofill/AutofillManager$AutofillCallback;", "<init>", "()V", "Landroid/view/View;", "view", "", "virtualId", "event", "", "onAutofillEvent", "(Landroid/view/View;II)V", "Landroidx/compose/ui/autofill/c;", "androidAutofillManager", "a", "(Landroidx/compose/ui/autofill/c;)V", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@x0(26)
@y0(parameters = 0)
public final class t extends AutofillManager.AutofillCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final t f31747a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f31748b = 8;

    private t() {
    }

    public final void a(@qd.l c cVar) {
        d0 d0VarF = cVar.f();
        Intrinsics.n(d0VarF, "null cannot be cast to non-null type androidx.compose.ui.autofill.PlatformAutofillManagerImpl");
        ((e0) d0VarF).f().registerCallback(this);
    }

    public final void b(@qd.l c cVar) {
        d0 d0VarF = cVar.f();
        Intrinsics.n(d0VarF, "null cannot be cast to non-null type androidx.compose.ui.autofill.PlatformAutofillManagerImpl");
        ((e0) d0VarF).f().unregisterCallback(this);
    }

    @Override // android.view.autofill.AutofillManager.AutofillCallback
    public void onAutofillEvent(@qd.l View view, int i10, int i11) {
        super.onAutofillEvent(view, i10, i11);
    }
}