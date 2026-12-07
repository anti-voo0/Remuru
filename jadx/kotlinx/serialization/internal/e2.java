package kotlinx.serialization.internal;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.BooleanCompanionObject;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.ShortCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.uuid.Uuid;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: Platform.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000f\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a(\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\b\u001a\u00020\u0007*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\f\u001a\u00020\u0007\"\b\b\u0000\u0010\u0000*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0000¢\u0006\u0004\b\f\u0010\r\u001a+\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e\"\b\b\u0000\u0010\u0000*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001aM\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\b\b\u0000\u0010\u0000*\u00020\n\"\n\b\u0001\u0010\u0011*\u0004\u0018\u00018\u0000*\u0012\u0012\u0004\u0012\u00028\u00010\u0012j\b\u0012\u0004\u0012\u00028\u0001`\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u00020\u0017*\u0006\u0012\u0002\b\u00030\u000bH\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001b\u001a\u00020\u0017*\u0006\u0012\u0002\b\u00030\u001aH\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001aO\u0010\u001e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e\"\b\b\u0000\u0010\u0000*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\u000b2\"\u0010\u001d\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000e0\u0001\"\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000eH\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001aO\u0010 \u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e\"\b\b\u0000\u0010\u0000*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\u001a2\"\u0010\u001d\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000e0\u0001\"\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000eH\u0000¢\u0006\u0004\b \u0010!\u001aO\u0010\"\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e\"\b\b\u0000\u0010\u0000*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\u001a2\"\u0010\u001d\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000e0\u0001\"\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000eH\u0002¢\u0006\u0004\b\"\u0010!\u001a%\u0010#\u001a\u0004\u0018\u00010\n\"\b\b\u0000\u0010\u0000*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0002¢\u0006\u0004\b#\u0010$\u001a#\u0010%\u001a\u00020\u0007\"\b\b\u0000\u0010\u0000*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0002¢\u0006\u0004\b%\u0010&\u001a#\u0010'\u001a\u00020\u0007\"\b\b\u0000\u0010\u0000*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0002¢\u0006\u0004\b'\u0010&\u001aQ\u0010)\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e\"\b\b\u0000\u0010\u0000*\u00020\n2\n\u0010(\u001a\u0006\u0012\u0002\b\u00030\u001a2\"\u0010\u001d\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000e0\u0001\"\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000eH\u0002¢\u0006\u0004\b)\u0010!\u001aM\u0010+\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e\"\b\b\u0000\u0010\u0000*\u00020\n2\u0006\u0010*\u001a\u00020\n2\"\u0010\u001d\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000e0\u0001\"\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000eH\u0002¢\u0006\u0004\b+\u0010,\u001a!\u0010/\u001a\u0004\u0018\u00010\n*\u0006\u0012\u0002\b\u00030\u001a2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100\u001a)\u00101\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\b\b\u0000\u0010\u0000*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0002¢\u0006\u0004\b1\u00102\u001a+\u00103\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e\"\b\b\u0000\u0010\u0000*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0002¢\u0006\u0004\b3\u00102\u001a\u001d\u00105\u001a\u00020\u00072\f\u00104\u001a\b\u0012\u0004\u0012\u00020\n0\u000bH\u0000¢\u0006\u0004\b5\u0010\r\u001a#\u00107\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e06H\u0000¢\u0006\u0004\b7\u00108\u001a\u001e\u0010<\u001a\u00020:2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020:09H\u0082\b¢\u0006\u0004\b<\u0010=¨\u0006>"}, d2 = {"T", "", "", "index", "i", "([Ljava/lang/Object;I)Ljava/lang/Object;", "", "", "j", "([ZI)Z", "", "Lkotlin/reflect/KClass;", "n", "(Lkotlin/reflect/KClass;)Z", "Lkotlinx/serialization/j;", "b", "(Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;", "E", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "eClass", "u", "(Ljava/util/ArrayList;Lkotlin/reflect/KClass;)[Ljava/lang/Object;", "", "s", "(Lkotlin/reflect/KClass;)Ljava/lang/Void;", "Ljava/lang/Class;", "t", "(Ljava/lang/Class;)Ljava/lang/Void;", "args", "d", "(Lkotlin/reflect/KClass;[Lkotlinx/serialization/j;)Lkotlinx/serialization/j;", "c", "(Ljava/lang/Class;[Lkotlinx/serialization/j;)Lkotlinx/serialization/j;", "f", "g", "(Ljava/lang/Class;)Ljava/lang/Object;", "o", "(Ljava/lang/Class;)Z", "p", "jClass", "m", "companion", "l", "(Ljava/lang/Object;[Lkotlinx/serialization/j;)Lkotlinx/serialization/j;", "", "companionName", "a", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;", "e", "(Ljava/lang/Class;)Lkotlinx/serialization/j;", "h", "rootClass", "q", "", "k", "()Ljava/util/Map;", "Lkotlin/Function0;", "", "block", "r", "(Lkotlin/jvm/functions/Function0;)V", "kotlinx-serialization-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlatform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Platform.kt\nkotlinx/serialization/internal/PlatformKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,214:1\n208#1,6:251\n208#1,6:257\n208#1,6:263\n208#1,6:269\n208#1,6:275\n208#1,6:281\n1#2:215\n3170#3,11:216\n1310#3,2:227\n3170#3,11:229\n3170#3,11:240\n*S KotlinDebug\n*F\n+ 1 Platform.kt\nkotlinx/serialization/internal/PlatformKt\n*L\n193#1:251,6\n197#1:257,6\n198#1:263,6\n199#1:269,6\n200#1:275,6\n203#1:281,6\n73#1:216,11\n81#1:227,2\n151#1:229,11\n156#1:240,11\n*E\n"})
public final class e2 {
    private static final Object a(Class<?> cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    @qd.m
    public static final <T> kotlinx.serialization.j<T> b(@qd.l KClass<T> kClass) {
        Intrinsics.p(kClass, "<this>");
        return d(kClass, new kotlinx.serialization.j[0]);
    }

    @qd.m
    public static final <T> kotlinx.serialization.j<T> c(@qd.l Class<T> cls, @qd.l kotlinx.serialization.j<Object>... args) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.p(cls, "<this>");
        Intrinsics.p(args, "args");
        if (cls.isEnum() && o(cls)) {
            return e(cls);
        }
        kotlinx.serialization.j<T> jVarM = m(cls, (kotlinx.serialization.j[]) Arrays.copyOf(args, args.length));
        if (jVarM != null) {
            return jVarM;
        }
        kotlinx.serialization.j<T> jVarH = h(cls);
        if (jVarH != null) {
            return jVarH;
        }
        kotlinx.serialization.j<T> jVarF = f(cls, (kotlinx.serialization.j[]) Arrays.copyOf(args, args.length));
        if (jVarF != null) {
            return jVarF;
        }
        if (p(cls)) {
            return new kotlinx.serialization.p(Reflection.d(cls));
        }
        return null;
    }

    @qd.m
    public static final <T> kotlinx.serialization.j<T> d(@qd.l KClass<T> kClass, @qd.l kotlinx.serialization.j<Object>... args) {
        Intrinsics.p(kClass, "<this>");
        Intrinsics.p(args, "args");
        return c(JvmClassMappingKt.e(kClass), (kotlinx.serialization.j[]) Arrays.copyOf(args, args.length));
    }

    private static final <T> kotlinx.serialization.j<T> e(Class<T> cls) {
        T[] enumConstants = cls.getEnumConstants();
        String canonicalName = cls.getCanonicalName();
        Intrinsics.o(canonicalName, "getCanonicalName(...)");
        Intrinsics.n(enumConstants, "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>");
        return new k0(canonicalName, (Enum[]) enumConstants);
    }

    private static final <T> kotlinx.serialization.j<T> f(Class<T> cls, kotlinx.serialization.j<Object>... jVarArr) {
        Field field;
        kotlinx.serialization.j<T> jVarL;
        Object objG = g(cls);
        if (objG != null && (jVarL = l(objG, (kotlinx.serialization.j[]) Arrays.copyOf(jVarArr, jVarArr.length))) != null) {
            return jVarL;
        }
        try {
            Class<?>[] declaredClasses = cls.getDeclaredClasses();
            Intrinsics.o(declaredClasses, "getDeclaredClasses(...)");
            int length = declaredClasses.length;
            int i10 = 0;
            Class<?> cls2 = null;
            boolean z10 = false;
            while (true) {
                if (i10 < length) {
                    Class<?> cls3 = declaredClasses[i10];
                    if (cls3.getSimpleName().equals("$serializer")) {
                        if (z10) {
                            break;
                        }
                        z10 = true;
                        cls2 = cls3;
                    }
                    i10++;
                } else if (!z10) {
                }
            }
            cls2 = null;
            Object obj = (cls2 == null || (field = cls2.getField("INSTANCE")) == null) ? null : field.get(null);
            if (obj instanceof kotlinx.serialization.j) {
                return (kotlinx.serialization.j) obj;
            }
        } catch (NoSuchFieldException unused) {
        }
        return null;
    }

    private static final <T> Object g(Class<T> cls) {
        Class<?> cls2;
        Class<?>[] declaredClasses = cls.getDeclaredClasses();
        Intrinsics.o(declaredClasses, "getDeclaredClasses(...)");
        int length = declaredClasses.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                cls2 = null;
                break;
            }
            cls2 = declaredClasses[i10];
            if (cls2.getAnnotation(q1.class) != null) {
                break;
            }
            i10++;
        }
        if (cls2 == null) {
            return null;
        }
        return a(cls, cls2.getSimpleName());
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0096, code lost:
    
        r5 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final <T> kotlinx.serialization.j<T> h(Class<T> cls) throws IllegalAccessException, InvocationTargetException {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            int i10 = 0;
            if (!StringsKt.J2(canonicalName, "java.", false, 2, null) && !StringsKt.J2(canonicalName, "kotlin.", false, 2, null)) {
                Field[] declaredFields = cls.getDeclaredFields();
                Intrinsics.o(declaredFields, "getDeclaredFields(...)");
                int length = declaredFields.length;
                Field field = null;
                int i11 = 0;
                boolean z10 = false;
                while (true) {
                    if (i11 >= length) {
                        if (!z10) {
                            break;
                        }
                    } else {
                        Field field2 = declaredFields[i11];
                        if (Intrinsics.g(field2.getName(), "INSTANCE") && Intrinsics.g(field2.getType(), cls) && Modifier.isStatic(field2.getModifiers())) {
                            if (z10) {
                                break;
                            }
                            z10 = true;
                            field = field2;
                        }
                        i11++;
                    }
                }
                field = null;
                if (field == null) {
                    return null;
                }
                Object obj = field.get(null);
                Method[] methods = cls.getMethods();
                Intrinsics.o(methods, "getMethods(...)");
                int length2 = methods.length;
                Method method = null;
                boolean z11 = false;
                while (true) {
                    if (i10 >= length2) {
                        if (!z11) {
                            break;
                        }
                    } else {
                        Method method2 = methods[i10];
                        if (Intrinsics.g(method2.getName(), "serializer")) {
                            Class<?>[] parameterTypes = method2.getParameterTypes();
                            Intrinsics.o(parameterTypes, "getParameterTypes(...)");
                            if (parameterTypes.length == 0 && Intrinsics.g(method2.getReturnType(), kotlinx.serialization.j.class)) {
                                if (z11) {
                                    break;
                                }
                                method = method2;
                                z11 = true;
                            }
                        }
                        i10++;
                    }
                }
                if (method == null) {
                    return null;
                }
                Object objInvoke = method.invoke(obj, null);
                if (objInvoke instanceof kotlinx.serialization.j) {
                    return (kotlinx.serialization.j) objInvoke;
                }
            }
        }
        return null;
    }

    public static final <T> T i(@qd.l T[] tArr, int i10) {
        Intrinsics.p(tArr, "<this>");
        return tArr[i10];
    }

    public static final boolean j(@qd.l boolean[] zArr, int i10) {
        Intrinsics.p(zArr, "<this>");
        return zArr[i10];
    }

    @qd.l
    public static final Map<KClass<?>, kotlinx.serialization.j<?>> k() {
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put(Reflection.d(String.class), cc.a.K(StringCompanionObject.f108349a));
        mapBuilder.put(Reflection.d(Character.TYPE), cc.a.E(CharCompanionObject.f108273a));
        mapBuilder.put(Reflection.d(char[].class), q.f111045c);
        mapBuilder.put(Reflection.d(Double.TYPE), cc.a.F(DoubleCompanionObject.f108290a));
        mapBuilder.put(Reflection.d(double[].class), d0.f110940c);
        mapBuilder.put(Reflection.d(Float.TYPE), cc.a.G(FloatCompanionObject.f108300a));
        mapBuilder.put(Reflection.d(float[].class), n0.f111025c);
        mapBuilder.put(Reflection.d(Long.TYPE), cc.a.I(LongCompanionObject.f108317a));
        mapBuilder.put(Reflection.d(long[].class), j1.f110985c);
        mapBuilder.put(Reflection.d(ULong.class), cc.a.z(ULong.f107771b));
        mapBuilder.put(Reflection.d(Integer.TYPE), cc.a.H(IntCompanionObject.f108310a));
        mapBuilder.put(Reflection.d(int[].class), x0.f111099c);
        mapBuilder.put(Reflection.d(UInt.class), cc.a.y(UInt.f107762b));
        mapBuilder.put(Reflection.d(Short.TYPE), cc.a.J(ShortCompanionObject.f108342a));
        mapBuilder.put(Reflection.d(short[].class), a3.f110928c);
        mapBuilder.put(Reflection.d(UShort.class), cc.a.A(UShort.f107781b));
        mapBuilder.put(Reflection.d(Byte.TYPE), cc.a.D(ByteCompanionObject.f108266a));
        mapBuilder.put(Reflection.d(byte[].class), k.f110991c);
        mapBuilder.put(Reflection.d(UByte.class), cc.a.x(UByte.f107753b));
        mapBuilder.put(Reflection.d(Boolean.TYPE), cc.a.C(BooleanCompanionObject.f108264a));
        mapBuilder.put(Reflection.d(boolean[].class), h.f110965c);
        mapBuilder.put(Reflection.d(Unit.class), cc.a.B(Unit.f107790a));
        mapBuilder.put(Reflection.d(Void.class), v1.f111080a);
        try {
            mapBuilder.put(Reflection.d(Duration.class), cc.a.L(Duration.f108853b));
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        try {
            mapBuilder.put(Reflection.d(ULongArray.class), s3.f111057c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused2) {
        }
        try {
            mapBuilder.put(Reflection.d(UIntArray.class), p3.f111044c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused3) {
        }
        try {
            mapBuilder.put(Reflection.d(UShortArray.class), v3.f111085c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused4) {
        }
        try {
            mapBuilder.put(Reflection.d(UByteArray.class), m3.f111024c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused5) {
        }
        try {
            mapBuilder.put(Reflection.d(Uuid.class), cc.a.M(Uuid.f108917c));
        } catch (ClassNotFoundException | NoClassDefFoundError unused6) {
        }
        return MapsKt.d(mapBuilder);
    }

    private static final <T> kotlinx.serialization.j<T> l(Object obj, kotlinx.serialization.j<Object>... jVarArr) throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        try {
            if (jVarArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = jVarArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i10 = 0; i10 < length; i10++) {
                    clsArr2[i10] = kotlinx.serialization.j.class;
                }
                clsArr = clsArr2;
            }
            Object objInvoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(jVarArr, jVarArr.length));
            if (objInvoke instanceof kotlinx.serialization.j) {
                return (kotlinx.serialization.j) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                throw e10;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e10.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    private static final <T> kotlinx.serialization.j<T> m(Class<?> cls, kotlinx.serialization.j<Object>... jVarArr) {
        Object objA = a(cls, "Companion");
        if (objA == null) {
            return null;
        }
        return l(objA, (kotlinx.serialization.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
    }

    public static final <T> boolean n(@qd.l KClass<T> kClass) {
        Intrinsics.p(kClass, "<this>");
        return JvmClassMappingKt.e(kClass).isInterface();
    }

    private static final <T> boolean o(Class<T> cls) {
        return cls.getAnnotation(kotlinx.serialization.a0.class) == null && cls.getAnnotation(kotlinx.serialization.m.class) == null;
    }

    private static final <T> boolean p(Class<T> cls) {
        if (cls.getAnnotation(kotlinx.serialization.m.class) != null) {
            return true;
        }
        kotlinx.serialization.a0 a0Var = (kotlinx.serialization.a0) cls.getAnnotation(kotlinx.serialization.a0.class);
        return a0Var != null && Reflection.d(a0Var.with()).equals(Reflection.d(kotlinx.serialization.p.class));
    }

    public static final boolean q(@qd.l KClass<Object> rootClass) {
        Intrinsics.p(rootClass, "rootClass");
        return JvmClassMappingKt.e(rootClass).isArray();
    }

    private static final void r(Function0<Unit> function0) {
        try {
            function0.invoke();
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
    }

    @qd.l
    public static final Void s(@qd.l KClass<?> kClass) {
        Intrinsics.p(kClass, "<this>");
        f2.j(kClass);
        throw null;
    }

    @qd.l
    public static final Void t(@qd.l Class<?> cls) {
        Intrinsics.p(cls, "<this>");
        throw new SerializationException(f2.i(Reflection.d(cls)));
    }

    @qd.l
    public static final <T, E extends T> E[] u(@qd.l ArrayList<E> arrayList, @qd.l KClass<T> eClass) {
        Intrinsics.p(arrayList, "<this>");
        Intrinsics.p(eClass, "eClass");
        Object objNewInstance = Array.newInstance((Class<?>) JvmClassMappingKt.e(eClass), arrayList.size());
        Intrinsics.n(objNewInstance, "null cannot be cast to non-null type kotlin.Array<E of kotlinx.serialization.internal.PlatformKt.toNativeArrayImpl>");
        E[] eArr = (E[]) arrayList.toArray((Object[]) objNewInstance);
        Intrinsics.o(eArr, "toArray(...)");
        return eArr;
    }
}