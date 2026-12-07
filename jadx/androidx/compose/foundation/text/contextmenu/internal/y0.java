package androidx.compose.foundation.text.contextmenu.internal;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import java.util.Objects;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextContextMenuTextClassificationHelper.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/internal/y0;", "", "<init>", "()V", "Landroid/app/PendingIntent;", "pendingIntent", "", "a", "(Landroid/app/PendingIntent;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(34)
final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final y0 f13358a = new y0();

    private y0() {
    }

    public final void a(@qd.l PendingIntent pendingIntent) {
        try {
            x0.a(pendingIntent, w0.a(ActivityOptions.makeBasic(), 1).toBundle());
        } catch (PendingIntent.CanceledException e10) {
            Objects.toString(pendingIntent);
            e10.toString();
        }
    }
}