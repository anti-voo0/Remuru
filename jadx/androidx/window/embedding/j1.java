package androidx.window.embedding;

import android.app.Activity;
import androidx.annotation.c1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OverlayInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0086\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/window/embedding/j1;", "", "", "overlayTag", "Landroidx/window/embedding/y0;", "currentOverlayAttributes", "Landroidx/window/embedding/h;", "activityStack", "<init>", "(Ljava/lang/String;Landroidx/window/embedding/y0;Landroidx/window/embedding/h;)V", "Landroid/app/Activity;", "activity", "", "a", "(Landroid/app/Activity;)Z", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "d", "b", "Landroidx/window/embedding/y0;", "c", "()Landroidx/window/embedding/y0;", "Landroidx/window/embedding/h;", "()Landroidx/window/embedding/h;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f64480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final y0 f64481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final h f64482c;

    public j1(@qd.l String overlayTag, @qd.m y0 y0Var, @qd.m h hVar) {
        Intrinsics.p(overlayTag, "overlayTag");
        this.f64480a = overlayTag;
        this.f64481b = y0Var;
        this.f64482c = hVar;
    }

    public final boolean a(@qd.l Activity activity) {
        Intrinsics.p(activity, "activity");
        h hVar = this.f64482c;
        if (hVar != null) {
            return hVar.a(activity);
        }
        return false;
    }

    @qd.m
    public final h b() {
        return this.f64482c;
    }

    @qd.m
    public final y0 c() {
        return this.f64481b;
    }

    @qd.l
    public final String d() {
        return this.f64480a;
    }

    @qd.l
    public String toString() {
        return j1.class.getSimpleName() + ": {tag=" + this.f64480a + ", currentOverlayAttrs=" + this.f64481b + ", activityStack=" + this.f64482c + '}';
    }
}