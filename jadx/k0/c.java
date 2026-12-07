package k0;

import androidx.compose.runtime.h0;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.apache.commons.io.j;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ComposableMethod.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\r\u001a\u0004\u0018\u00010\f*\u0006\u0012\u0002\b\u00030\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a*\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014\"\u0006\b\u0000\u0010\u0012\u0018\u0001*\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0000H\u0082\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a9\u0010\u001a\u001a\u00020\u000f*\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u001a\u0010\u0019\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u000b0\u0014\"\u0006\u0012\u0002\b\u00030\u000b¢\u0006\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001e\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"", "realValueParams", "thisParams", "c", "(II)I", "d", "(I)I", "Ljava/lang/reflect/Method;", "Lk0/a;", "f", "(Ljava/lang/reflect/Method;)Lk0/a;", "Ljava/lang/Class;", "", "h", "(Ljava/lang/Class;)Ljava/lang/Object;", "Lk0/b;", "b", "(Ljava/lang/reflect/Method;)Lk0/b;", "T", "count", "", "e", "(Ljava/lang/Object;I)[Ljava/lang/Object;", "", "methodName", "args", "g", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Lk0/b;", "a", "I", "BITS_PER_INT", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "ComposableMethodKt")
@SourceDebugExtension({"SMAP\nComposableMethod.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposableMethod.jvmAndAndroid.kt\nandroidx/compose/runtime/reflect/ComposableMethodKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,206:1\n170#1:221\n170#1:230\n170#1:239\n1790#2,6:207\n1563#3:213\n1634#3,3:214\n1563#3:222\n1634#3,3:223\n1563#3:231\n1634#3,3:232\n1563#3:240\n1634#3,3:241\n37#4:217\n36#4,3:218\n37#4:226\n36#4,3:227\n37#4:235\n36#4,3:236\n37#4:244\n36#4,3:245\n*S KotlinDebug\n*F\n+ 1 ComposableMethod.jvmAndAndroid.kt\nandroidx/compose/runtime/reflect/ComposableMethodKt\n*L\n187#1:221\n196#1:230\n197#1:239\n53#1:207,6\n170#1:213\n170#1:214,3\n187#1:222\n187#1:223,3\n196#1:231\n196#1:232,3\n197#1:240\n197#1:241,3\n170#1:217\n170#1:218,3\n187#1:226\n187#1:227,3\n196#1:235\n196#1:236,3\n197#1:244\n197#1:245,3\n*E\n"})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f104189a = 31;

    @m
    public static final b b(@l Method method) {
        a aVarF = f(method);
        if (aVarF.j()) {
            return new b(method, aVarF);
        }
        return null;
    }

    private static final int c(int i10, int i11) {
        if (i10 == 0) {
            return 1;
        }
        return (int) Math.ceil(((double) (i10 + i11)) / 10.0d);
    }

    private static final int d(int i10) {
        return (int) Math.ceil(((double) i10) / 31.0d);
    }

    private static final <T> T[] e(T t10, int i10) {
        IntRange intRangeW1 = RangesKt.W1(0, i10);
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(intRangeW1, 10));
        Iterator<Integer> it = intRangeW1.iterator();
        while (it.hasNext()) {
            ((IntIterator) it).b();
            arrayList.add(t10);
        }
        Intrinsics.P();
        throw null;
    }

    private static final a f(Method method) {
        Class<?>[] parameterTypes = method.getParameterTypes();
        int length = parameterTypes.length - 1;
        if (length >= 0) {
            while (true) {
                int i10 = length - 1;
                if (Intrinsics.g(parameterTypes[length], h0.class)) {
                    break;
                }
                if (i10 < 0) {
                    break;
                }
                length = i10;
            }
            length = -1;
        } else {
            length = -1;
        }
        if (length == -1) {
            return new a(false, method.getParameterTypes().length, 0, 0);
        }
        int iC = c(length, !Modifier.isStatic(method.getModifiers()) ? 1 : 0);
        int i11 = length + 1 + iC;
        int length2 = method.getParameterTypes().length;
        int iD = length2 != i11 ? d(length) : 0;
        return new a(i11 + iD == length2, length, iC, iD);
    }

    @l
    public static final b g(@l Class<?> cls, @l String str, @l Class<?>... clsArr) throws NoSuchMethodException {
        Method declaredMethod;
        Class cls2 = Integer.TYPE;
        int iC = c(clsArr.length, 0);
        try {
            SpreadBuilder spreadBuilder = new SpreadBuilder(3);
            spreadBuilder.b(clsArr);
            spreadBuilder.a(h0.class);
            IntRange intRangeW1 = RangesKt.W1(0, iC);
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(intRangeW1, 10));
            Iterator<Integer> it = intRangeW1.iterator();
            while (it.hasNext()) {
                ((IntIterator) it).b();
                arrayList.add(cls2);
            }
            spreadBuilder.b(arrayList.toArray(new Class[0]));
            declaredMethod = cls.getDeclaredMethod(str, (Class[]) spreadBuilder.d(new Class[spreadBuilder.c()]));
        } catch (ReflectiveOperationException unused) {
            int iD = d(clsArr.length);
            try {
                SpreadBuilder spreadBuilder2 = new SpreadBuilder(4);
                spreadBuilder2.b(clsArr);
                spreadBuilder2.a(h0.class);
                IntRange intRangeW12 = RangesKt.W1(0, iC);
                ArrayList arrayList2 = new ArrayList(CollectionsKt.d0(intRangeW12, 10));
                Iterator<Integer> it2 = intRangeW12.iterator();
                while (it2.hasNext()) {
                    ((IntIterator) it2).b();
                    arrayList2.add(cls2);
                }
                spreadBuilder2.b(arrayList2.toArray(new Class[0]));
                IntRange intRangeW13 = RangesKt.W1(0, iD);
                ArrayList arrayList3 = new ArrayList(CollectionsKt.d0(intRangeW13, 10));
                Iterator<Integer> it3 = intRangeW13.iterator();
                while (it3.hasNext()) {
                    ((IntIterator) it3).b();
                    arrayList3.add(cls2);
                }
                spreadBuilder2.b(arrayList3.toArray(new Class[0]));
                declaredMethod = cls.getDeclaredMethod(str, (Class[]) spreadBuilder2.d(new Class[spreadBuilder2.c()]));
            } catch (ReflectiveOperationException unused2) {
                declaredMethod = null;
            }
        }
        if (declaredMethod != null) {
            b bVarB = b(declaredMethod);
            Intrinsics.m(bVarB);
            return bVarB;
        }
        throw new NoSuchMethodException(cls.getName() + j.f116242a + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Object h(Class<?> cls) {
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    return Double.valueOf(0.0d);
                }
                return null;
            case 104431:
                return !name.equals("int") ? null : 0;
            case 3039496:
                return !name.equals("byte") ? null : (byte) 0;
            case 3052374:
                return !name.equals("char") ? null : (char) 0;
            case 3327612:
                return !name.equals("long") ? null : 0L;
            case 64711720:
                if (name.equals("boolean")) {
                    return Boolean.FALSE;
                }
                return null;
            case 97526364:
                if (name.equals("float")) {
                    return Float.valueOf(0.0f);
                }
                return null;
            case 109413500:
                return !name.equals("short") ? null : (short) 0;
            default:
                return null;
        }
    }
}