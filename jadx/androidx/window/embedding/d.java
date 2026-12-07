package androidx.window.embedding;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.c1;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityEmbeddingOptions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroid/os/Bundle;", "Landroid/content/Context;", "context", "Landroidx/window/embedding/h;", "activityStack", "a", "(Landroid/os/Bundle;Landroid/content/Context;Landroidx/window/embedding/h;)Landroid/os/Bundle;", "Landroid/app/Activity;", "activity", "Landroidx/window/embedding/i1;", "overlayCreateParams", "b", "(Landroid/os/Bundle;Landroid/app/Activity;Landroidx/window/embedding/i1;)Landroid/os/Bundle;", "window_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "ActivityEmbeddingOptions")
public final class d {
    @androidx.window.c(version = 5)
    @qd.l
    public static final Bundle a(@qd.l Bundle bundle, @qd.l Context context, @qd.l h activityStack) {
        Intrinsics.p(bundle, "<this>");
        Intrinsics.p(context, "context");
        Intrinsics.p(activityStack, "activityStack");
        return a.f64330b.a(context).i(bundle, activityStack);
    }

    @androidx.window.c(version = 8)
    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final Bundle b(@qd.l Bundle bundle, @qd.l Activity activity, @qd.l i1 overlayCreateParams) {
        Intrinsics.p(bundle, "<this>");
        Intrinsics.p(activity, "activity");
        Intrinsics.p(overlayCreateParams, "overlayCreateParams");
        return a1.f64338b.a(activity).f(bundle, overlayCreateParams);
    }
}