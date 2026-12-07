package retrofit2;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Invocation.java */
/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f118343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<?> f118344b;

    k(Method method, List<?> list) {
        this.f118343a = method;
        this.f118344b = Collections.unmodifiableList(list);
    }

    public static k c(Method method, List<?> list) {
        Objects.requireNonNull(method, "method == null");
        Objects.requireNonNull(list, "arguments == null");
        return new k(method, new ArrayList(list));
    }

    public List<?> a() {
        return this.f118344b;
    }

    public Method b() {
        return this.f118343a;
    }

    public String toString() {
        return String.format("%s.%s() %s", this.f118343a.getDeclaringClass().getName(), this.f118343a.getName(), this.f118344b);
    }
}