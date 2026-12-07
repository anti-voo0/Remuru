package androidx.compose.runtime.saveable;

import androidx.collection.i3;
import androidx.collection.r2;
import androidx.compose.runtime.saveable.w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SaveableStateRegistry.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B9\u0012\u001c\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0018\u00010\u0002\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00032\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019R*\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR2\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00120\u001c\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001b¨\u0006\u001e"}, d2 = {"Landroidx/compose/runtime/saveable/x;", "Landroidx/compose/runtime/saveable/w;", "", "", "", "", "restored", "Lkotlin/Function1;", "", "canBeSaved", "<init>", "(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "value", "a", "(Ljava/lang/Object;)Z", "key", "f", "(Ljava/lang/String;)Ljava/lang/Object;", "Lkotlin/Function0;", "valueProvider", "Landroidx/compose/runtime/saveable/w$a;", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/saveable/w$a;", "c", "()Ljava/util/Map;", "Lkotlin/jvm/functions/Function1;", "Landroidx/collection/r2;", "Landroidx/collection/r2;", "", "valueProviders", "runtime-saveable"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSaveableStateRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveableStateRegistry.kt\nandroidx/compose/runtime/saveable/SaveableStateRegistryImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,186:1\n1#2:187\n1#2:189\n683#3:188\n357#4,4:190\n329#4,6:194\n339#4,3:201\n342#4,9:205\n361#4:214\n357#4,4:215\n329#4,6:219\n339#4,3:226\n342#4,9:230\n361#4:239\n1399#5:200\n1270#5:204\n1399#5:225\n1270#5:229\n*S KotlinDebug\n*F\n+ 1 SaveableStateRegistry.kt\nandroidx/compose/runtime/saveable/SaveableStateRegistryImpl\n*L\n136#1:189\n136#1:188\n158#1:190,4\n158#1:194,6\n158#1:201,3\n158#1:205,9\n158#1:214\n160#1:215,4\n160#1:219,6\n160#1:226,3\n160#1:230,9\n160#1:239\n158#1:200\n158#1:204\n160#1:225\n160#1:229\n*E\n"})
final class x implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<Object, Boolean> f31153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final r2<String, List<Object>> f31154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private r2<String, List<Function0<Object>>> f31155c;

    /* JADX INFO: compiled from: SaveableStateRegistry.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/runtime/saveable/x$a", "Landroidx/compose/runtime/saveable/w$a;", "", "a", "()V", "runtime-saveable"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements w.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r2<String, List<Function0<Object>>> f31156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f31157b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<Object> f31158c;

        a(r2<String, List<Function0<Object>>> r2Var, String str, Function0<? extends Object> function0) {
            this.f31156a = r2Var;
            this.f31157b = str;
            this.f31158c = function0;
        }

        @Override // androidx.compose.runtime.saveable.w.a
        public void a() {
            List list = (List) this.f31156a.l0(this.f31157b);
            if (list != null) {
                list.remove(this.f31158c);
            }
            List list2 = list;
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            this.f31156a.q0(this.f31157b, list);
        }
    }

    public x(@qd.m Map<String, ? extends List<? extends Object>> map, @qd.l Function1<Object, Boolean> function1) {
        this.f31153a = function1;
        this.f31154b = (map == null || map.isEmpty()) ? null : z.h(map);
    }

    @Override // androidx.compose.runtime.saveable.w
    public boolean a(@qd.l Object obj) {
        return this.f31153a.invoke(obj).booleanValue();
    }

    @Override // androidx.compose.runtime.saveable.w
    @qd.l
    public w.a b(@qd.l String str, @qd.l Function0<? extends Object> function0) {
        if (z.f(str)) {
            throw new IllegalArgumentException("Registered key is empty or blank");
        }
        r2<String, List<Function0<Object>>> r2VarU = this.f31155c;
        if (r2VarU == null) {
            r2VarU = i3.u();
            this.f31155c = r2VarU;
        }
        Object objP = r2VarU.p(str);
        if (objP == null) {
            objP = new ArrayList();
            r2VarU.q0(str, objP);
        }
        ((List) objP).add(function0);
        return new a(r2VarU, str, function0);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0092  */
    @Override // androidx.compose.runtime.saveable.w
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map<String, List<Object>> c() {
        char c10;
        long j10;
        long j11;
        long j12;
        long[] jArr;
        int i10;
        long[] jArr2;
        int i11;
        char c11;
        long j13;
        r2<String, List<Object>> r2Var = this.f31154b;
        if (r2Var == null && this.f31155c == null) {
            return MapsKt.z();
        }
        int i12 = 0;
        int i13 = r2Var != null ? r2Var.f6004e : 0;
        r2<String, List<Function0<Object>>> r2Var2 = this.f31155c;
        HashMap map = new HashMap(i13 + (r2Var2 != null ? r2Var2.f6004e : 0));
        r2<String, List<Object>> r2Var3 = this.f31154b;
        char c12 = 7;
        long j14 = -9187201950435737472L;
        int i14 = 8;
        if (r2Var3 != null) {
            Object[] objArr = r2Var3.f6001b;
            Object[] objArr2 = r2Var3.f6002c;
            long[] jArr3 = r2Var3.f6000a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i15 = 0;
                j11 = 128;
                while (true) {
                    long j15 = jArr3[i15];
                    j12 = 255;
                    if ((((~j15) << c12) & j15 & j14) != j14) {
                        int i16 = 8 - ((~(i15 - length)) >>> 31);
                        int i17 = 0;
                        while (i17 < i16) {
                            if ((j15 & 255) < 128) {
                                int i18 = (i15 << 3) + i17;
                                c11 = c12;
                                j13 = j14;
                                map.put((String) objArr[i18], (List) objArr2[i18]);
                            } else {
                                c11 = c12;
                                j13 = j14;
                            }
                            j15 >>= 8;
                            i17++;
                            c12 = c11;
                            j14 = j13;
                        }
                        c10 = c12;
                        j10 = j14;
                        if (i16 != 8) {
                            break;
                        }
                    } else {
                        c10 = c12;
                        j10 = j14;
                    }
                    if (i15 == length) {
                        break;
                    }
                    i15++;
                    c12 = c10;
                    j14 = j10;
                }
            } else {
                c10 = 7;
                j10 = -9187201950435737472L;
                j11 = 128;
                j12 = 255;
            }
        }
        r2<String, List<Function0<Object>>> r2Var4 = this.f31155c;
        if (r2Var4 != null) {
            Object[] objArr3 = r2Var4.f6001b;
            Object[] objArr4 = r2Var4.f6002c;
            long[] jArr4 = r2Var4.f6000a;
            int length2 = jArr4.length - 2;
            if (length2 >= 0) {
                int i19 = 0;
                while (true) {
                    long j16 = jArr4[i19];
                    if ((((~j16) << c10) & j16 & j10) != j10) {
                        int i20 = 8 - ((~(i19 - length2)) >>> 31);
                        int i21 = i12;
                        while (i21 < i20) {
                            if ((j16 & j12) < j11) {
                                int i22 = (i19 << 3) + i21;
                                Object obj = objArr3[i22];
                                List list = (List) objArr4[i22];
                                String str = (String) obj;
                                i11 = i14;
                                if (list.size() == 1) {
                                    Object objInvoke = ((Function0) list.get(i12)).invoke();
                                    if (objInvoke != null) {
                                        if (!a(objInvoke)) {
                                            throw new IllegalStateException(j.e(objInvoke).toString());
                                        }
                                        map.put(str, CollectionsKt.t(objInvoke));
                                    }
                                    jArr2 = jArr4;
                                } else {
                                    int size = list.size();
                                    ArrayList arrayList = new ArrayList(size);
                                    while (i12 < size) {
                                        long[] jArr5 = jArr4;
                                        Object objInvoke2 = ((Function0) list.get(i12)).invoke();
                                        if (objInvoke2 != null && !a(objInvoke2)) {
                                            throw new IllegalStateException(j.e(objInvoke2).toString());
                                        }
                                        arrayList.add(objInvoke2);
                                        i12++;
                                        jArr4 = jArr5;
                                    }
                                    jArr2 = jArr4;
                                    map.put(str, arrayList);
                                }
                            } else {
                                jArr2 = jArr4;
                                i11 = i14;
                            }
                            j16 >>= i11;
                            i21++;
                            i14 = i11;
                            jArr4 = jArr2;
                            i12 = 0;
                        }
                        jArr = jArr4;
                        i10 = i14;
                        if (i20 != i10) {
                            break;
                        }
                    } else {
                        jArr = jArr4;
                        i10 = i14;
                    }
                    if (i19 == length2) {
                        break;
                    }
                    i19++;
                    i14 = i10;
                    jArr4 = jArr;
                    i12 = 0;
                }
            }
        }
        return map;
    }

    @Override // androidx.compose.runtime.saveable.w
    @qd.m
    public Object f(@qd.l String str) {
        r2<String, List<Object>> r2Var;
        r2<String, List<Object>> r2Var2 = this.f31154b;
        List list = r2Var2 != null ? (List) r2Var2.l0(str) : null;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        if (list.size() > 1 && (r2Var = this.f31154b) != null) {
        }
        return list.get(0);
    }
}