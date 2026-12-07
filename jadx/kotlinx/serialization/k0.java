package kotlinx.serialization;

import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"kotlinx/serialization/l0", "kotlinx/serialization/o0"}, d2 = {}, k = 4, mv = {2, 0, 0}, xi = 48)
public final class k0 {
    @qd.l
    @PublishedApi
    public static final j<?> a(@qd.l kotlinx.serialization.modules.f fVar, @qd.l KClass<?> kClass) {
        return o0.e(fVar, kClass);
    }

    @qd.l
    @PublishedApi
    public static final j<?> b(@qd.l kotlinx.serialization.modules.f fVar, @qd.l KClass<?> kClass, @qd.l j<?>[] jVarArr) {
        return o0.f(fVar, kClass, jVarArr);
    }

    @qd.l
    @PublishedApi
    public static final j<?> c(@qd.l String str) {
        o0.g(str);
        throw null;
    }

    @qd.l
    @PublishedApi
    public static final j<?> d(@qd.l kotlinx.serialization.modules.f fVar, @qd.l KClass<?> kClass) {
        return o0.h(fVar, kClass);
    }

    @qd.l
    @PublishedApi
    public static final j<?> e(@qd.l kotlinx.serialization.modules.f fVar, @qd.l KClass<?> kClass, @qd.l j<?>[] jVarArr) {
        return o0.i(fVar, kClass, jVarArr);
    }

    @qd.m
    public static final j<? extends Object> f(@qd.l KClass<Object> kClass, @qd.l List<? extends j<Object>> list, @qd.l Function0<? extends KClassifier> function0) {
        return o0.k(kClass, list, function0);
    }

    public static final <T> j<T> g() {
        Intrinsics.P();
        throw null;
    }

    @qd.l
    public static final j<Object> h(@qd.l Type type) {
        return l0.d(type);
    }

    @i
    @qd.l
    public static final <T> j<T> i(@qd.l KClass<T> kClass) {
        return o0.m(kClass);
    }

    @qd.l
    @g
    public static final j<Object> j(@qd.l KClass<?> kClass, @qd.l List<? extends j<?>> list, boolean z10) {
        return o0.n(kClass, list, z10);
    }

    @qd.l
    public static final j<Object> k(@qd.l KType kType) {
        return o0.o(kType);
    }

    public static final <T> j<T> l(kotlinx.serialization.modules.f fVar) {
        Intrinsics.P();
        throw null;
    }

    @qd.l
    public static final j<Object> m(@qd.l kotlinx.serialization.modules.f fVar, @qd.l Type type) {
        return l0.e(fVar, type);
    }

    @qd.l
    @g
    public static final j<Object> n(@qd.l kotlinx.serialization.modules.f fVar, @qd.l KClass<?> kClass, @qd.l List<? extends j<?>> list, boolean z10) {
        return o0.q(fVar, kClass, list, z10);
    }

    @qd.l
    public static final j<Object> o(@qd.l kotlinx.serialization.modules.f fVar, @qd.l KType kType) {
        return o0.r(fVar, kType);
    }

    @qd.m
    public static final j<Object> p(@qd.l Type type) {
        return l0.h(type);
    }

    @qd.m
    @i
    public static final <T> j<T> q(@qd.l KClass<T> kClass) {
        return o0.w(kClass);
    }

    @qd.m
    public static final j<Object> r(@qd.l KType kType) {
        return o0.x(kType);
    }

    @qd.m
    public static final j<Object> s(@qd.l kotlinx.serialization.modules.f fVar, @qd.l Type type) {
        return l0.i(fVar, type);
    }

    @qd.m
    public static final j<Object> t(@qd.l kotlinx.serialization.modules.f fVar, @qd.l KType kType) {
        return o0.y(fVar, kType);
    }

    @qd.m
    public static final List<j<Object>> u(@qd.l kotlinx.serialization.modules.f fVar, @qd.l List<? extends KType> list, boolean z10) {
        return o0.z(fVar, list, z10);
    }
}