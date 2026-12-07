package androidx.window.core;

import android.annotation.SuppressLint;
import android.util.Pair;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KClasses;

/* JADX INFO: compiled from: PredicateAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0003\u0016\t\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\t\u0010\bJ9\u0010\u0010\u001a\u00020\u0001\"\b\b\u0000\u0010\n*\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011JW\u0010\u0016\u001a\u00020\u0001\"\b\b\u0000\u0010\n*\u00020\u0001\"\b\b\u0001\u0010\u0012*\u00020\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u000e0\u0015¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/window/core/k;", "", "Ljava/lang/ClassLoader;", "loader", "<init>", "(Ljava/lang/ClassLoader;)V", "Ljava/lang/Class;", "d", "()Ljava/lang/Class;", "c", "T", "Lkotlin/reflect/KClass;", "clazz", "Lkotlin/Function1;", "", "predicate", "b", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "U", "firstClazz", "secondClazz", "Lkotlin/Function2;", "a", "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "Ljava/lang/ClassLoader;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SuppressLint({"BanUncheckedReflection"})
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ClassLoader f64305a;

    /* JADX INFO: compiled from: PredicateAdapter.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\b\"\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\r\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\u0010\u0010\f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00028\u0000H&¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0014\u001a\u00020\u0010*\u00020\t2\u0010\u0010\u0013\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u000bH\u0004¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0016\u001a\u00020\u0010*\u00020\t2\u0010\u0010\u0013\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u000bH\u0004¢\u0006\u0004\b\u0016\u0010\u0015J%\u0010\u0017\u001a\u00020\u0010*\u00020\t2\u0010\u0010\u0013\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u000bH\u0004¢\u0006\u0004\b\u0017\u0010\u0015J%\u0010\u0018\u001a\u00020\u0010*\u00020\t2\u0010\u0010\u0013\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u000bH\u0004¢\u0006\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/window/core/k$a;", "", "T", "Ljava/lang/reflect/InvocationHandler;", "Lkotlin/reflect/KClass;", "clazz", "<init>", "(Lkotlin/reflect/KClass;)V", "obj", "Ljava/lang/reflect/Method;", "method", "", "parameters", "invoke", "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;", "parameter", "", "a", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "args", "b", "(Ljava/lang/reflect/Method;[Ljava/lang/Object;)Z", "c", "d", "e", "Lkotlin/reflect/KClass;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static abstract class a<T> implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final KClass<T> f64306a;

        public a(@qd.l KClass<T> clazz) {
            Intrinsics.p(clazz, "clazz");
            this.f64306a = clazz;
        }

        public abstract boolean a(@qd.l Object obj, @qd.l T t10);

        protected final boolean b(@qd.l Method method, @qd.m Object[] objArr) {
            Intrinsics.p(method, "<this>");
            return Intrinsics.g(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1;
        }

        protected final boolean c(@qd.l Method method, @qd.m Object[] objArr) {
            Intrinsics.p(method, "<this>");
            return Intrinsics.g(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null;
        }

        protected final boolean d(@qd.l Method method, @qd.m Object[] objArr) {
            Intrinsics.p(method, "<this>");
            return Intrinsics.g(method.getName(), "test") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1;
        }

        protected final boolean e(@qd.l Method method, @qd.m Object[] objArr) {
            Intrinsics.p(method, "<this>");
            return Intrinsics.g(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.reflect.InvocationHandler
        @qd.l
        public Object invoke(@qd.l Object obj, @qd.l Method method, @qd.m Object[] objArr) {
            Object obj2;
            Intrinsics.p(obj, "obj");
            Intrinsics.p(method, "method");
            if (d(method, objArr)) {
                KClass<T> kClass = this.f64306a;
                obj2 = objArr != null ? objArr[0] : null;
                KClasses.a(kClass, obj2);
                return Boolean.valueOf(a(obj, obj2));
            }
            if (b(method, objArr)) {
                obj2 = objArr != null ? objArr[0] : null;
                Intrinsics.m(obj2);
                return Boolean.valueOf(obj == obj2);
            }
            if (c(method, objArr)) {
                return Integer.valueOf(hashCode());
            }
            if (e(method, objArr)) {
                return toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }
    }

    /* JADX INFO: compiled from: PredicateAdapter.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0004B=\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00012\u000e\u0010\u000f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R&\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/window/core/k$b;", "", "T", "U", "Landroidx/window/core/k$a;", "Landroid/util/Pair;", "Lkotlin/reflect/KClass;", "clazzT", "clazzU", "Lkotlin/Function2;", "", "predicate", "<init>", "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function2;)V", "obj", "parameter", "f", "(Ljava/lang/Object;Landroid/util/Pair;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "b", "Lkotlin/reflect/KClass;", "c", "d", "Lkotlin/jvm/functions/Function2;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b<T, U> extends a<Pair<?, ?>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final KClass<T> f64307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final KClass<U> f64308c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final Function2<T, U, Boolean> f64309d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(@qd.l KClass<T> clazzT, @qd.l KClass<U> clazzU, @qd.l Function2<? super T, ? super U, Boolean> predicate) {
            super(Reflection.d(Pair.class));
            Intrinsics.p(clazzT, "clazzT");
            Intrinsics.p(clazzU, "clazzU");
            Intrinsics.p(predicate, "predicate");
            this.f64307b = clazzT;
            this.f64308c = clazzU;
            this.f64309d = predicate;
        }

        @Override // androidx.window.core.k.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public boolean a(@qd.l Object obj, @qd.l Pair<?, ?> parameter) {
            Intrinsics.p(obj, "obj");
            Intrinsics.p(parameter, "parameter");
            KClass<T> kClass = this.f64307b;
            Object obj2 = parameter.first;
            KClasses.a(kClass, obj2);
            KClass<U> kClass2 = this.f64308c;
            Object obj3 = parameter.second;
            KClasses.a(kClass2, obj3);
            return this.f64309d.invoke((T) obj2, (U) obj3).booleanValue();
        }

        public int hashCode() {
            return this.f64309d.hashCode();
        }

        @qd.l
        public String toString() {
            return this.f64309d.toString();
        }
    }

    /* JADX INFO: compiled from: PredicateAdapter.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B)\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/window/core/k$c;", "", "T", "Landroidx/window/core/k$a;", "Lkotlin/reflect/KClass;", "clazzT", "Lkotlin/Function1;", "", "predicate", "<init>", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)V", "obj", "parameter", "a", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "b", "Lkotlin/jvm/functions/Function1;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class c<T> extends a<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final Function1<T, Boolean> f64310b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(@qd.l KClass<T> clazzT, @qd.l Function1<? super T, Boolean> predicate) {
            super(clazzT);
            Intrinsics.p(clazzT, "clazzT");
            Intrinsics.p(predicate, "predicate");
            this.f64310b = predicate;
        }

        @Override // androidx.window.core.k.a
        public boolean a(@qd.l Object obj, @qd.l T parameter) {
            Intrinsics.p(obj, "obj");
            Intrinsics.p(parameter, "parameter");
            return this.f64310b.invoke(parameter).booleanValue();
        }

        public int hashCode() {
            return this.f64310b.hashCode();
        }

        @qd.l
        public String toString() {
            return this.f64310b.toString();
        }
    }

    public k(@qd.l ClassLoader loader) {
        Intrinsics.p(loader, "loader");
        this.f64305a = loader;
    }

    private final Class<?> d() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f64305a.loadClass("java.util.function.Predicate");
        Intrinsics.o(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }

    @qd.l
    public final <T, U> Object a(@qd.l KClass<T> firstClazz, @qd.l KClass<U> secondClazz, @qd.l Function2<? super T, ? super U, Boolean> predicate) {
        Intrinsics.p(firstClazz, "firstClazz");
        Intrinsics.p(secondClazz, "secondClazz");
        Intrinsics.p(predicate, "predicate");
        Object objNewProxyInstance = Proxy.newProxyInstance(this.f64305a, new Class[]{d()}, new b(firstClazz, secondClazz, predicate));
        Intrinsics.o(objNewProxyInstance, "newProxyInstance(...)");
        return objNewProxyInstance;
    }

    @qd.l
    public final <T> Object b(@qd.l KClass<T> clazz, @qd.l Function1<? super T, Boolean> predicate) {
        Intrinsics.p(clazz, "clazz");
        Intrinsics.p(predicate, "predicate");
        Object objNewProxyInstance = Proxy.newProxyInstance(this.f64305a, new Class[]{d()}, new c(clazz, predicate));
        Intrinsics.o(objNewProxyInstance, "newProxyInstance(...)");
        return objNewProxyInstance;
    }

    @qd.m
    public final Class<?> c() {
        try {
            return d();
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}