package androidx.window.core;

import android.content.ComponentName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityComponentInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u0016"}, d2 = {"Landroidx/window/core/a;", "", "", "packageName", "className", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/ComponentName;", "componentName", "(Landroid/content/ComponentName;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f64273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f64274b;

    public a(@qd.l String packageName, @qd.l String className) {
        Intrinsics.p(packageName, "packageName");
        Intrinsics.p(className, "className");
        this.f64273a = packageName;
        this.f64274b = className;
    }

    @qd.l
    public final String a() {
        return this.f64274b;
    }

    @qd.l
    public final String b() {
        return this.f64273a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!a.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.n(obj, "null cannot be cast to non-null type androidx.window.core.ActivityComponentInfo");
        a aVar = (a) obj;
        return Intrinsics.g(this.f64273a, aVar.f64273a) && Intrinsics.g(this.f64274b, aVar.f64274b);
    }

    public int hashCode() {
        return this.f64274b.hashCode() + (this.f64273a.hashCode() * 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ClassInfo { packageName: ");
        sb2.append(this.f64273a);
        sb2.append(", className: ");
        return android.support.v4.media.c.a(sb2, this.f64274b, " }");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(@qd.l ComponentName componentName) {
        Intrinsics.p(componentName, "componentName");
        String packageName = componentName.getPackageName();
        Intrinsics.o(packageName, "getPackageName(...)");
        String className = componentName.getClassName();
        Intrinsics.o(className, "getClassName(...)");
        this(packageName, className);
    }
}