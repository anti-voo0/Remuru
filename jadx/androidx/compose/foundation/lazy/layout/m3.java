package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LazyLayoutItemContentFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0083@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00028\u0000¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/lazy/layout/m3;", "T", "", "value", "b", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "e", "()Ljava/lang/Object;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
final class m3<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f11567a;

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ m3(Object obj) {
        this.f11567a = obj;
    }

    public static final /* synthetic */ m3 a(Object obj) {
        return new m3(obj);
    }

    @qd.l
    public static <T> Object b(T t10) {
        return t10;
    }

    public static boolean c(Object obj, Object obj2) {
        return (obj2 instanceof m3) && Intrinsics.g(obj, ((m3) obj2).f11567a);
    }

    public static final boolean d(Object obj, Object obj2) {
        return Intrinsics.g(obj, obj2);
    }

    public static int f(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static String g(Object obj) {
        return l3.a("StableValue(value=", obj, ')');
    }

    public final T e() {
        return this.f11567a;
    }

    public boolean equals(Object obj) {
        return c(this.f11567a, obj);
    }

    public final /* synthetic */ Object h() {
        return this.f11567a;
    }

    public int hashCode() {
        return f(this.f11567a);
    }

    public String toString() {
        return g(this.f11567a);
    }
}