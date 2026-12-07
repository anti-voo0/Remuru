package androidx.compose.foundation.content.internal;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.view.View;
import androidx.compose.ui.node.j;
import androidx.core.view.a0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: DragAndDropRequestPermission.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/node/j;", "Landroidx/compose/ui/draganddrop/c;", "event", "", "b", "(Landroidx/compose/ui/node/j;Landroidx/compose/ui/draganddrop/c;)V", "Landroid/content/ClipData;", "", "a", "(Landroid/content/ClipData;)Z", "Landroid/view/View;", "view", "Landroid/app/Activity;", "c", "(Landroid/view/View;)Landroid/app/Activity;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a {
    private static final boolean a(ClipData clipData) {
        int itemCount = clipData.getItemCount();
        for (int i10 = 0; i10 < itemCount; i10++) {
            Uri uri = clipData.getItemAt(i10).getUri();
            if (uri != null && Intrinsics.g(uri.getScheme(), "content")) {
                return true;
            }
        }
        return false;
    }

    public static final void b(@l j jVar, @l androidx.compose.ui.draganddrop.c cVar) {
        Activity activityC;
        if (a(cVar.a().getClipData()) && jVar.z().Lb() && (activityC = c(androidx.compose.ui.node.l.a(jVar))) != null) {
            a0.b(activityC, cVar.a());
        }
    }

    private static final Activity c(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }
}