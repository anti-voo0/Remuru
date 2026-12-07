package androidx.compose.foundation.text.contextmenu.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.view.textclassifier.TextClassification;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextContextMenuTextClassificationHelper.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/internal/z0;", "", "<init>", "()V", "Landroid/app/PendingIntent;", "pendingIntent", "", "b", "(Landroid/app/PendingIntent;)V", "Landroid/content/Context;", "context", "Landroid/view/textclassifier/TextClassification;", "textClassification", "a", "(Landroid/content/Context;Landroid/view/textclassifier/TextClassification;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(28)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final z0 f13361a = new z0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f13362b = 0;

    private z0() {
    }

    public final void a(@qd.l Context context, @qd.l TextClassification textClassification) {
        String text = textClassification.getText();
        b(PendingIntent.getActivity(context, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592));
    }

    public final void b(@qd.l PendingIntent pendingIntent) {
        if (Build.VERSION.SDK_INT >= 34) {
            y0.f13358a.a(pendingIntent);
        } else {
            pendingIntent.send();
        }
    }
}