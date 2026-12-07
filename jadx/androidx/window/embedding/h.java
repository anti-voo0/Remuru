package androidx.window.embedding;

import android.app.Activity;
import androidx.annotation.c1;
import androidx.window.extensions.embedding.ActivityStack;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityStack.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B)\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB\u001f\b\u0017\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010 ¨\u0006!"}, d2 = {"Landroidx/window/embedding/h;", "", "", "Landroid/app/Activity;", "activitiesInProcess", "", "isEmpty", "Landroidx/window/extensions/embedding/ActivityStack$Token;", "token", "<init>", "(Ljava/util/List;ZLandroidx/window/extensions/embedding/ActivityStack$Token;)V", "(Ljava/util/List;Z)V", "c", "()Landroidx/window/extensions/embedding/ActivityStack$Token;", "activity", "a", "(Landroid/app/Activity;)Z", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "b", "()Ljava/util/List;", "Z", "d", "()Z", "Landroidx/window/extensions/embedding/ActivityStack$Token;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<Activity> f64433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f64434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final ActivityStack.Token f64435c;

    /* JADX WARN: Multi-variable type inference failed */
    public h(@qd.l List<? extends Activity> activitiesInProcess, boolean z10, @qd.m ActivityStack.Token token) {
        Intrinsics.p(activitiesInProcess, "activitiesInProcess");
        this.f64433a = activitiesInProcess;
        this.f64434b = z10;
        this.f64435c = token;
    }

    public final boolean a(@qd.l Activity activity) {
        Intrinsics.p(activity, "activity");
        return this.f64433a.contains(activity);
    }

    @qd.l
    public final List<Activity> b() {
        return this.f64433a;
    }

    @androidx.window.c(version = 5)
    @qd.l
    public final ActivityStack.Token c() {
        androidx.window.h.f64717b.a().e(5);
        ActivityStack.Token token = this.f64435c;
        Intrinsics.m(token);
        return token;
    }

    public final boolean d() {
        return this.f64434b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.g(this.f64433a, hVar.f64433a) && this.f64434b == hVar.f64434b && Intrinsics.g(this.f64435c, hVar.f64435c);
    }

    public int hashCode() {
        int iA = androidx.compose.animation.y2.a(this.f64434b, this.f64433a.hashCode() * 31, 31);
        ActivityStack.Token token = this.f64435c;
        return iA + (token != null ? token.hashCode() : 0);
    }

    @qd.l
    public String toString() {
        return "ActivityStack{activitiesInProcess=" + this.f64433a + ", isEmpty=" + this.f64434b + ", token=" + this.f64435c + '}';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public h(@qd.l List<? extends Activity> activitiesInProcess, boolean z10) {
        this(activitiesInProcess, z10, null);
        Intrinsics.p(activitiesInProcess, "activitiesInProcess");
    }
}