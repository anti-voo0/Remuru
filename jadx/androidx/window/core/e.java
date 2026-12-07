package androidx.window.core;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KClasses;

/* JADX INFO: compiled from: ConsumerAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001:\u0002\u000f\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ;\u0010\u000f\u001a\u00020\u0001\"\b\b\u0000\u0010\t*\u00020\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\u0011\u0010\bJI\u0010\u0015\u001a\u00020\r\"\b\b\u0000\u0010\t*\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0015\u0010\u0016J[\u0010\u001c\u001a\u00020\u001b\"\b\b\u0000\u0010\t*\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJS\u0010\u001e\u001a\u00020\u001b\"\b\b\u0000\u0010\t*\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00132\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ[\u0010\"\u001a\u00020\u001b\"\b\b\u0000\u0010\t*\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\"\u0010#JQ\u0010$\u001a\u00020\r\"\b\b\u0000\u0010\t*\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010&¨\u0006'"}, d2 = {"Landroidx/window/core/e;", "", "Ljava/lang/ClassLoader;", "loader", "<init>", "(Ljava/lang/ClassLoader;)V", "Ljava/lang/Class;", "h", "()Ljava/lang/Class;", "T", "Lkotlin/reflect/KClass;", "clazz", "Lkotlin/Function1;", "", "consumer", "b", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "c", "obj", "", "methodName", "a", "(Ljava/lang/Object;Lkotlin/reflect/KClass;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "addMethodName", "removeMethodName", "Landroid/app/Activity;", "activity", "Landroidx/window/core/e$b;", "e", "(Ljava/lang/Object;Lkotlin/reflect/KClass;Ljava/lang/String;Ljava/lang/String;Landroid/app/Activity;Lkotlin/jvm/functions/Function1;)Landroidx/window/core/e$b;", "g", "(Ljava/lang/Object;Lkotlin/reflect/KClass;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Landroidx/window/core/e$b;", "Landroid/content/Context;", "context", "f", "(Ljava/lang/Object;Lkotlin/reflect/KClass;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lkotlin/jvm/functions/Function1;)Landroidx/window/core/e$b;", "d", "(Ljava/lang/Object;Lkotlin/reflect/KClass;Ljava/lang/String;Landroid/app/Activity;Lkotlin/jvm/functions/Function1;)V", "Ljava/lang/ClassLoader;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SuppressLint({"BanUncheckedReflection"})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ClassLoader f64284a;

    /* JADX INFO: compiled from: ConsumerAdapter.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B)\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0011\u001a\u00020\u000e*\u00020\u000b2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J%\u0010\u0012\u001a\u00020\u000e*\u00020\u000b2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J%\u0010\u0013\u001a\u00020\u000e*\u00020\u000b2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0010J2\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u000b2\u0010\u0010\u0016\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00028\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001cR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/window/core/e$a;", "", "T", "Ljava/lang/reflect/InvocationHandler;", "Lkotlin/reflect/KClass;", "clazz", "Lkotlin/Function1;", "", "consumer", "<init>", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)V", "Ljava/lang/reflect/Method;", "", "args", "", "c", "(Ljava/lang/reflect/Method;[Ljava/lang/Object;)Z", "d", "b", "e", "obj", "method", "parameters", "invoke", "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;", "parameter", "a", "(Ljava/lang/Object;)V", "Lkotlin/reflect/KClass;", "Lkotlin/jvm/functions/Function1;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a<T> implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final KClass<T> f64285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final Function1<T, Unit> f64286b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@qd.l KClass<T> clazz, @qd.l Function1<? super T, Unit> consumer) {
            Intrinsics.p(clazz, "clazz");
            Intrinsics.p(consumer, "consumer");
            this.f64285a = clazz;
            this.f64286b = consumer;
        }

        private final boolean b(Method method, Object[] objArr) {
            return Intrinsics.g(method.getName(), "accept") && objArr != null && objArr.length == 1;
        }

        private final boolean c(Method method, Object[] objArr) {
            return Intrinsics.g(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1;
        }

        private final boolean d(Method method, Object[] objArr) {
            return Intrinsics.g(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null;
        }

        private final boolean e(Method method, Object[] objArr) {
            return Intrinsics.g(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null;
        }

        public final void a(@qd.l T parameter) {
            Intrinsics.p(parameter, "parameter");
            this.f64286b.invoke(parameter);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.reflect.InvocationHandler
        @qd.l
        public Object invoke(@qd.l Object obj, @qd.l Method method, @qd.m Object[] objArr) {
            Intrinsics.p(obj, "obj");
            Intrinsics.p(method, "method");
            if (b(method, objArr)) {
                KClass<T> kClass = this.f64285a;
                Object obj2 = objArr != null ? objArr[0] : null;
                KClasses.a(kClass, obj2);
                a(obj2);
                return Unit.f107790a;
            }
            if (c(method, objArr)) {
                return Boolean.valueOf(obj == (objArr != null ? objArr[0] : null));
            }
            if (d(method, objArr)) {
                return Integer.valueOf(this.f64286b.hashCode());
            }
            if (e(method, objArr)) {
                return this.f64286b.toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }
    }

    /* JADX INFO: compiled from: ConsumerAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Landroidx/window/core/e$b;", "", "", "dispose", "()V", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface b {
        void dispose();
    }

    /* JADX INFO: compiled from: ConsumerAdapter.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/window/core/e$c", "Landroidx/window/core/e$b;", "", "dispose", "()V", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f64287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f64288b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f64289c;

        c(Method method, Object obj, Object obj2) {
            this.f64287a = method;
            this.f64288b = obj;
            this.f64289c = obj2;
        }

        @Override // androidx.window.core.e.b
        public void dispose() throws IllegalAccessException, InvocationTargetException {
            this.f64287a.invoke(this.f64288b, this.f64289c);
        }
    }

    /* JADX INFO: compiled from: ConsumerAdapter.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/window/core/e$d", "Landroidx/window/core/e$b;", "", "dispose", "()V", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f64290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f64291b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f64292c;

        d(Method method, Object obj, Object obj2) {
            this.f64290a = method;
            this.f64291b = obj;
            this.f64292c = obj2;
        }

        @Override // androidx.window.core.e.b
        public void dispose() throws IllegalAccessException, InvocationTargetException {
            this.f64290a.invoke(this.f64291b, this.f64292c);
        }
    }

    /* JADX INFO: renamed from: androidx.window.core.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConsumerAdapter.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/window/core/e$e", "Landroidx/window/core/e$b;", "", "dispose", "()V", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0627e implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f64293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f64294b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f64295c;

        C0627e(Method method, Object obj, Object obj2) {
            this.f64293a = method;
            this.f64294b = obj;
            this.f64295c = obj2;
        }

        @Override // androidx.window.core.e.b
        public void dispose() throws IllegalAccessException, InvocationTargetException {
            this.f64293a.invoke(this.f64294b, this.f64295c);
        }
    }

    public e(@qd.l ClassLoader loader) {
        Intrinsics.p(loader, "loader");
        this.f64284a = loader;
    }

    private final <T> Object b(KClass<T> kClass, Function1<? super T, Unit> function1) {
        Object objNewProxyInstance = Proxy.newProxyInstance(this.f64284a, new Class[]{h()}, new a(kClass, function1));
        Intrinsics.o(objNewProxyInstance, "newProxyInstance(...)");
        return objNewProxyInstance;
    }

    private final Class<?> h() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f64284a.loadClass("java.util.function.Consumer");
        Intrinsics.o(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }

    public final <T> void a(@qd.l Object obj, @qd.l KClass<T> clazz, @qd.l String methodName, @qd.l Function1<? super T, Unit> consumer) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.p(obj, "obj");
        Intrinsics.p(clazz, "clazz");
        Intrinsics.p(methodName, "methodName");
        Intrinsics.p(consumer, "consumer");
        obj.getClass().getMethod(methodName, h()).invoke(obj, b(clazz, consumer));
    }

    @qd.m
    public final Class<?> c() {
        try {
            return h();
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public final <T> void d(@qd.l Object obj, @qd.l KClass<T> clazz, @qd.l String addMethodName, @qd.l Activity activity, @qd.l Function1<? super T, Unit> consumer) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.p(obj, "obj");
        Intrinsics.p(clazz, "clazz");
        Intrinsics.p(addMethodName, "addMethodName");
        Intrinsics.p(activity, "activity");
        Intrinsics.p(consumer, "consumer");
        obj.getClass().getMethod(addMethodName, Activity.class, h()).invoke(obj, activity, b(clazz, consumer));
    }

    @qd.l
    @androidx.annotation.j
    public final <T> b e(@qd.l Object obj, @qd.l KClass<T> clazz, @qd.l String addMethodName, @qd.l String removeMethodName, @qd.l Activity activity, @qd.l Function1<? super T, Unit> consumer) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.p(obj, "obj");
        Intrinsics.p(clazz, "clazz");
        Intrinsics.p(addMethodName, "addMethodName");
        Intrinsics.p(removeMethodName, "removeMethodName");
        Intrinsics.p(activity, "activity");
        Intrinsics.p(consumer, "consumer");
        Object objB = b(clazz, consumer);
        obj.getClass().getMethod(addMethodName, Activity.class, h()).invoke(obj, activity, objB);
        return new c(obj.getClass().getMethod(removeMethodName, h()), obj, objB);
    }

    @qd.l
    @androidx.annotation.j
    public final <T> b f(@qd.l Object obj, @qd.l KClass<T> clazz, @qd.l String addMethodName, @qd.l String removeMethodName, @qd.l Context context, @qd.l Function1<? super T, Unit> consumer) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.p(obj, "obj");
        Intrinsics.p(clazz, "clazz");
        Intrinsics.p(addMethodName, "addMethodName");
        Intrinsics.p(removeMethodName, "removeMethodName");
        Intrinsics.p(context, "context");
        Intrinsics.p(consumer, "consumer");
        Object objB = b(clazz, consumer);
        obj.getClass().getMethod(addMethodName, Context.class, h()).invoke(obj, context, objB);
        return new d(obj.getClass().getMethod(removeMethodName, h()), obj, objB);
    }

    @qd.l
    @androidx.annotation.j
    public final <T> b g(@qd.l Object obj, @qd.l KClass<T> clazz, @qd.l String addMethodName, @qd.l String removeMethodName, @qd.l Function1<? super T, Unit> consumer) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.p(obj, "obj");
        Intrinsics.p(clazz, "clazz");
        Intrinsics.p(addMethodName, "addMethodName");
        Intrinsics.p(removeMethodName, "removeMethodName");
        Intrinsics.p(consumer, "consumer");
        Object objB = b(clazz, consumer);
        obj.getClass().getMethod(addMethodName, h()).invoke(obj, objB);
        return new C0627e(obj.getClass().getMethod(removeMethodName, h()), obj, objB);
    }
}