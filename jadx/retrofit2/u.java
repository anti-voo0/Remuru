package retrofit2;

import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: ServiceMethod.java */
/* JADX INFO: loaded from: classes8.dex */
abstract class u<T> {
    u() {
    }

    static <T> u<T> b(t tVar, Method method) {
        r rVarB = r.b(tVar, method);
        Type genericReturnType = method.getGenericReturnType();
        if (x.j(genericReturnType)) {
            throw x.n(method, null, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
        }
        if (genericReturnType != Void.TYPE) {
            return j.f(tVar, method, rVarB);
        }
        throw x.n(method, null, "Service methods cannot return void.", new Object[0]);
    }

    @tb.h
    abstract T a(Object[] objArr);
}