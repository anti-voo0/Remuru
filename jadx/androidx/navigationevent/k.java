package androidx.navigationevent;

import android.annotation.SuppressLint;
import android.os.Build;
import android.window.BackEvent;
import androidx.annotation.x0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationEvent.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroid/window/BackEvent;", "backEvent", "Landroidx/navigationevent/b;", "a", "(Landroid/window/BackEvent;)Landroidx/navigationevent/b;", "navigationevent"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class k {
    @qd.l
    @SuppressLint({"WrongConstant"})
    @x0(34)
    public static final b a(@qd.l BackEvent backEvent) {
        Intrinsics.p(backEvent, "backEvent");
        float fA = androidx.activity.d.a(backEvent);
        float fA2 = androidx.activity.e.a(backEvent);
        return new b(androidx.activity.g.a(backEvent), androidx.activity.f.a(backEvent), fA, fA2, Build.VERSION.SDK_INT >= 36 ? androidx.activity.h.a(backEvent) : 0L);
    }
}