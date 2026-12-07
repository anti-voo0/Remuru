package androidx.window.layout.util;

import android.app.Activity;
import androidx.annotation.x0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityCompatHelperApi24.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/window/layout/util/a;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "a", "(Landroid/app/Activity;)Z", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@x0(24)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f64837a = new a();

    private a() {
    }

    public final boolean a(@qd.l Activity activity) {
        Intrinsics.p(activity, "activity");
        return activity.isInMultiWindowMode();
    }
}