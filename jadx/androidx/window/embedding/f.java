package androidx.window.embedding;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import androidx.compose.foundation.layout.bc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityFilter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u001b\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u001bR\u0011\u0010\t\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\"¨\u0006#"}, d2 = {"Landroidx/window/embedding/f;", "", "Landroidx/window/core/a;", "activityComponentInfo", "", "intentAction", "<init>", "(Landroidx/window/core/a;Ljava/lang/String;)V", "Landroid/content/ComponentName;", "componentName", "(Landroid/content/ComponentName;Ljava/lang/String;)V", "Landroid/content/Intent;", "intent", "", "e", "(Landroid/content/Intent;)Z", "Landroid/app/Activity;", "activity", "d", "(Landroid/app/Activity;)Z", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Landroidx/window/core/a;", "()Landroidx/window/core/a;", "b", "Ljava/lang/String;", "c", "()Landroid/content/ComponentName;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.window.core.a f64396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final String f64397b;

    public f(@qd.l androidx.window.core.a activityComponentInfo, @qd.m String str) {
        Intrinsics.p(activityComponentInfo, "activityComponentInfo");
        this.f64396a = activityComponentInfo;
        this.f64397b = str;
        x0.f64668a.d(activityComponentInfo.b(), activityComponentInfo.a());
    }

    @qd.l
    public final androidx.window.core.a a() {
        return this.f64396a;
    }

    @qd.l
    public final ComponentName b() {
        return new ComponentName(this.f64396a.b(), this.f64396a.a());
    }

    @qd.m
    public final String c() {
        return this.f64397b;
    }

    public final boolean d(@qd.l Activity activity) {
        Intrinsics.p(activity, "activity");
        if (!x0.f64668a.b(activity, this.f64396a)) {
            return false;
        }
        String str = this.f64397b;
        if (str == null) {
            return true;
        }
        Intent intent = activity.getIntent();
        return Intrinsics.g(str, intent != null ? intent.getAction() : null);
    }

    public final boolean e(@qd.l Intent intent) {
        Intrinsics.p(intent, "intent");
        if (!x0.f64668a.c(intent, this.f64396a)) {
            return false;
        }
        String str = this.f64397b;
        return str == null || Intrinsics.g(str, intent.getAction());
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.g(this.f64396a, fVar.f64396a) && Intrinsics.g(this.f64397b, fVar.f64397b);
    }

    public int hashCode() {
        int iHashCode = this.f64396a.hashCode() * 31;
        String str = this.f64397b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ActivityFilter(componentName=");
        sb2.append(this.f64396a);
        sb2.append(", intentAction=");
        return bc.a(sb2, this.f64397b, ')');
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(@qd.l ComponentName componentName, @qd.m String str) {
        this(new androidx.window.core.a(componentName), str);
        Intrinsics.p(componentName, "componentName");
    }
}