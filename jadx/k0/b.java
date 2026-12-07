package k0;

import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.y0;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ComposableMethod.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ<\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00012\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\r\"\u0004\u0018\u00010\u0001H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\r8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010#\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030 0\r8F¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lk0/b;", "", "Ljava/lang/reflect/Method;", "method", "Lk0/a;", "composableInfo", "<init>", "(Ljava/lang/reflect/Method;Lk0/a;)V", "a", "()Ljava/lang/reflect/Method;", "Landroidx/compose/runtime/h0;", "composer", "instance", "", "args", "e", "(Landroidx/compose/runtime/h0;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Ljava/lang/reflect/Method;", "b", "Lk0/a;", "parameterCount", "Ljava/lang/reflect/Parameter;", "d", "()[Ljava/lang/reflect/Parameter;", "parameters", "Ljava/lang/Class;", "c", "()[Ljava/lang/Class;", "parameterTypes", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nComposableMethod.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposableMethod.jvmAndAndroid.kt\nandroidx/compose/runtime/reflect/ComposableMethod\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,206:1\n1563#2:207\n1634#2,3:208\n1818#2,4:211\n1#3:215\n*S KotlinDebug\n*F\n+ 1 ComposableMethod.jvmAndAndroid.kt\nandroidx/compose/runtime/reflect/ComposableMethod\n*L\n126#1:207\n126#1:208,3\n127#1:211,4\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f104186c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Method f104187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final a f104188b;

    public b(@l Method method, @l a aVar) {
        this.f104187a = method;
        this.f104188b = aVar;
    }

    @l
    public final Method a() {
        return this.f104187a;
    }

    public final int b() {
        return this.f104188b.i();
    }

    @l
    public final Class<?>[] c() {
        return (Class[]) ArraysKt.l1(this.f104187a.getParameterTypes(), 0, this.f104188b.i());
    }

    @l
    public final Parameter[] d() {
        return (Parameter[]) ArraysKt.l1(this.f104187a.getParameters(), 0, this.f104188b.i());
    }

    @m
    public final Object e(@l h0 h0Var, @m Object obj, @l Object... objArr) {
        Object objH;
        a aVar = this.f104188b;
        int iB = aVar.b();
        int iC = aVar.c();
        int iD = aVar.d();
        int length = this.f104187a.getParameterTypes().length;
        int i10 = iB + 1;
        int i11 = iC + i10;
        Object[] objArr2 = new Integer[iD];
        int i12 = 0;
        for (int i13 = 0; i13 < iD; i13++) {
            int i14 = i13 * 31;
            IntRange intRangeW1 = RangesKt.W1(i14, Math.min(i14 + 31, iB));
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(intRangeW1, 10));
            Iterator<Integer> it = intRangeW1.iterator();
            while (it.hasNext()) {
                int iB2 = ((IntIterator) it).b();
                arrayList.add(Integer.valueOf((iB2 >= objArr.length || objArr[iB2] == null) ? 1 : 0));
            }
            int size = arrayList.size();
            int iIntValue = 0;
            int i15 = 0;
            int i16 = 0;
            while (i16 < size) {
                Object obj2 = arrayList.get(i16);
                i16++;
                int i17 = i15 + 1;
                if (i15 < 0) {
                    CollectionsKt.b0();
                    throw null;
                }
                iIntValue |= ((Number) obj2).intValue() << i15;
                i15 = i17;
            }
            objArr2[i13] = Integer.valueOf(iIntValue);
        }
        Object[] objArr3 = new Object[length];
        while (i12 < length) {
            if (i12 >= 0 && i12 < iB) {
                objH = (i12 < 0 || i12 >= objArr.length) ? c.h(this.f104187a.getParameterTypes()[i12]) : objArr[i12];
            } else if (i12 == iB) {
                objH = h0Var;
            } else if (i12 == i10 || (iB + 2 <= i12 && i12 < i11)) {
                objH = 0;
            } else {
                if (i11 > i12 || i12 >= length) {
                    throw new IllegalStateException("Unexpected index");
                }
                objH = objArr2[i12 - i11];
            }
            objArr3[i12] = objH;
            i12++;
        }
        return this.f104187a.invoke(obj, Arrays.copyOf(objArr3, length));
    }

    public boolean equals(@m Object obj) {
        if (obj instanceof b) {
            return Intrinsics.g(this.f104187a, ((b) obj).f104187a);
        }
        return false;
    }

    public int hashCode() {
        return this.f104187a.hashCode();
    }
}