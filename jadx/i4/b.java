package i4;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import qd.l;

/* JADX INFO: compiled from: ReflectionUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\u00072\u0010\u0010\f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\u0006H\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u0007*\u00020\u000f2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u0007*\u00020\u000f2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\u00020\u00072\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u000b2\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0000¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001d\u001a\u00020\u0007*\u0006\u0012\u0002\b\u00030\u001a8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001d\u001a\u00020\u0007*\u00020\u000f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\u001d\u001a\u00020\u0007*\u00020 8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Li4/b;", "", "<init>", "()V", "", "errorMessage", "Lkotlin/Function0;", "", "block", "j", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z", "Ljava/lang/Class;", "classLoader", "b", "(Lkotlin/jvm/functions/Function0;)Z", "Ljava/lang/reflect/Method;", "Lkotlin/reflect/KClass;", "clazz", "d", "(Ljava/lang/reflect/Method;Lkotlin/reflect/KClass;)Z", "c", "(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z", "implementation", "requirements", "i", "(Ljava/lang/Class;Ljava/lang/Class;)Z", "Ljava/lang/reflect/Constructor;", "e", "(Ljava/lang/reflect/Constructor;)Z", "isPublic", "g", "(Ljava/lang/reflect/Method;)Z", "Ljava/lang/reflect/Field;", "f", "(Ljava/lang/reflect/Field;)Z", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReflectionUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectionUtils.kt\nandroidx/window/reflection/ReflectionUtils\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,102:1\n12371#2,2:103\n*S KotlinDebug\n*F\n+ 1 ReflectionUtils.kt\nandroidx/window/reflection/ReflectionUtils\n*L\n94#1:103,2\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final b f98540a = new b();

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(Class cls, Method method) throws NoSuchMethodException {
        String name = method.getName();
        Class<?>[] parameterTypes = method.getParameterTypes();
        Method method2 = cls.getMethod(name, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
        b bVar = f98540a;
        Intrinsics.m(method2);
        if (!bVar.g(method2)) {
            return false;
        }
        Class<?> returnType = method.getReturnType();
        Intrinsics.o(returnType, "getReturnType(...)");
        return bVar.c(method2, returnType);
    }

    @JvmStatic
    public static final boolean j(@l String errorMessage, @l Function0<Boolean> block) {
        Intrinsics.p(errorMessage, "errorMessage");
        Intrinsics.p(block, "block");
        try {
            return block.invoke().booleanValue();
        } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused) {
            return false;
        }
    }

    public final boolean b(@l Function0<? extends Class<?>> classLoader) {
        Intrinsics.p(classLoader, "classLoader");
        try {
            classLoader.invoke();
            return true;
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
            return false;
        }
    }

    public final boolean c(@l Method method, @l Class<?> clazz) {
        Intrinsics.p(method, "<this>");
        Intrinsics.p(clazz, "clazz");
        return method.getReturnType().equals(clazz);
    }

    public final boolean d(@l Method method, @l KClass<?> clazz) {
        Intrinsics.p(method, "<this>");
        Intrinsics.p(clazz, "clazz");
        return c(method, JvmClassMappingKt.e(clazz));
    }

    public final boolean e(@l Constructor<?> constructor) {
        Intrinsics.p(constructor, "<this>");
        return Modifier.isPublic(constructor.getModifiers());
    }

    public final boolean f(@l Field field) {
        Intrinsics.p(field, "<this>");
        return Modifier.isPublic(field.getModifiers());
    }

    public final boolean g(@l Method method) {
        Intrinsics.p(method, "<this>");
        return Modifier.isPublic(method.getModifiers());
    }

    public final boolean i(@l final Class<?> implementation, @l Class<?> requirements) {
        Intrinsics.p(implementation, "implementation");
        Intrinsics.p(requirements, "requirements");
        Method[] methods = requirements.getMethods();
        Intrinsics.o(methods, "getMethods(...)");
        for (final Method method : methods) {
            if (!j(implementation.getName() + '#' + method.getName() + " is not valid", new Function0() { // from class: i4.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(b.h(implementation, method));
                }
            })) {
                return false;
            }
        }
        return true;
    }
}