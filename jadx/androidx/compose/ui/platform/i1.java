package androidx.compose.ui.platform;

import android.net.Uri;
import kotlin.Metadata;

/* JADX INFO: compiled from: ClipboardExtensions.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/f1;", "Landroid/net/Uri;", "a", "(Landroidx/compose/ui/platform/f1;)Landroid/net/Uri;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class i1 {
    @qd.m
    @androidx.compose.ui.q
    public static final Uri a(@qd.l f1 f1Var) {
        int itemCount = f1Var.a().getItemCount();
        for (int i10 = 0; i10 < itemCount; i10++) {
            Uri uri = f1Var.a().getItemAt(i10).getUri();
            if (uri != null) {
                return uri;
            }
        }
        return null;
    }
}