package androidx.compose.foundation.text.input.internal;

import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ComposeInputMethodManager.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0012\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Landroidx/compose/foundation/text/input/internal/w;", "Landroidx/compose/foundation/text/input/internal/v;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Landroid/view/KeyEvent;", "event", "", "sendKeyEvent", "(Landroid/view/KeyEvent;)V", "Landroid/view/inputmethod/BaseInputConnection;", "d", "Landroid/view/inputmethod/BaseInputConnection;", "baseInputConnection", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposeInputMethodManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeInputMethodManager.android.kt\nandroidx/compose/foundation/text/input/internal/ComposeInputMethodManagerImplApi21\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,204:1\n1#2:205\n*E\n"})
class w extends v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private BaseInputConnection f14530d;

    public w(@qd.l View view) {
        super(view);
    }

    @Override // androidx.compose.foundation.text.input.internal.u
    public void sendKeyEvent(@qd.l KeyEvent keyEvent) {
        BaseInputConnection baseInputConnection = this.f14530d;
        if (baseInputConnection == null) {
            baseInputConnection = new BaseInputConnection(k(), false);
            this.f14530d = baseInputConnection;
        }
        baseInputConnection.sendKeyEvent(keyEvent);
    }
}