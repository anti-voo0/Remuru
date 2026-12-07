package androidx.core.util;

import android.annotation.SuppressLint;
import java.util.Objects;

/* JADX INFO: compiled from: Predicate.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"UnknownNullness"})
public interface z<T> {
    static /* synthetic */ boolean a(z zVar, Object obj) {
        return !zVar.test(obj);
    }

    static /* synthetic */ boolean b(z zVar, z zVar2, Object obj) {
        return zVar.test(obj) && zVar2.test(obj);
    }

    @SuppressLint({"MissingNullability"})
    static <T> z<T> c(@SuppressLint({"MissingNullability"}) z<? super T> zVar) {
        Objects.requireNonNull(zVar);
        return zVar.negate();
    }

    static /* synthetic */ boolean e(z zVar, z zVar2, Object obj) {
        return zVar.test(obj) || zVar2.test(obj);
    }

    @SuppressLint({"MissingNullability"})
    static <T> z<T> isEqual(@SuppressLint({"MissingNullability"}) final Object obj) {
        return obj == null ? new v() : new z() { // from class: androidx.core.util.w
            @Override // androidx.core.util.z
            public final boolean test(Object obj2) {
                return obj.equals(obj2);
            }
        };
    }

    @SuppressLint({"MissingNullability"})
    default z<T> g(@SuppressLint({"MissingNullability"}) final z<? super T> zVar) {
        Objects.requireNonNull(zVar);
        return new z() { // from class: androidx.core.util.x
            @Override // androidx.core.util.z
            public final boolean test(Object obj) {
                return z.b(this.f43695a, zVar, obj);
            }
        };
    }

    @SuppressLint({"MissingNullability"})
    default z<T> h(@SuppressLint({"MissingNullability"}) final z<? super T> zVar) {
        Objects.requireNonNull(zVar);
        return new z() { // from class: androidx.core.util.u
            @Override // androidx.core.util.z
            public final boolean test(Object obj) {
                return z.e(this.f43692a, zVar, obj);
            }
        };
    }

    @SuppressLint({"MissingNullability"})
    default z<T> negate() {
        return new z() { // from class: androidx.core.util.y
            @Override // androidx.core.util.z
            public final boolean test(Object obj) {
                return z.a(this.f43697a, obj);
            }
        };
    }

    boolean test(T t10);
}