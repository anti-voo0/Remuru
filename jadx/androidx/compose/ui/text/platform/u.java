package androidx.compose.ui.text.platform;

import android.text.style.ClickableSpan;
import android.view.View;
import kotlin.Metadata;

/* JADX INFO: compiled from: URLSpanCache.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/text/platform/u;", "Landroid/text/style/ClickableSpan;", "Landroidx/compose/ui/text/c0;", "link", "<init>", "(Landroidx/compose/ui/text/c0;)V", "Landroid/view/View;", "widget", "", "onClick", "(Landroid/view/View;)V", "a", "Landroidx/compose/ui/text/c0;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class u extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.c0 f36962a;

    public u(@qd.l androidx.compose.ui.text.c0 c0Var) {
        this.f36962a = c0Var;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@qd.l View view) {
        androidx.compose.ui.text.d0 d0VarA = this.f36962a.a();
        if (d0VarA != null) {
            d0VarA.a(this.f36962a);
        }
    }
}