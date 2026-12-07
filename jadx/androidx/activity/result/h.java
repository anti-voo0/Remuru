package androidx.activity.result;

import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityResult.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/activity/result/ActivityResult;", "", "a", "(Landroidx/activity/result/ActivityResult;)I", "Landroid/content/Intent;", "b", "(Landroidx/activity/result/ActivityResult;)Landroid/content/Intent;", "activity"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class h {
    public static final int a(@qd.l ActivityResult activityResult) {
        Intrinsics.p(activityResult, "<this>");
        return activityResult.b();
    }

    @qd.m
    public static final Intent b(@qd.l ActivityResult activityResult) {
        Intrinsics.p(activityResult, "<this>");
        return activityResult.a();
    }
}