package j2;

import android.os.Bundle;
import androidx.annotation.l0;
import androidx.core.os.e;
import androidx.savedstate.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.i0;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.flow.m0;
import kotlinx.coroutines.flow.x0;
import kotlinx.coroutines.flow.z0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SavedStateHandleImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0087\u0002¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0016H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u0019\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\n\u001a\u00020\u0003H\u0087\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ(\u0010\u001d\u001a\u00020\u001c\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\n\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00018\u0000H\u0087\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\n\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u001f\u0010\u001aJ\u001f\u0010!\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0007H\u0007¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u0003H\u0007¢\u0006\u0004\b#\u0010$R%\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010'R(\u0010,\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00130%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010'R+\u0010.\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00130%8\u0006¢\u0006\f\n\u0004\b\u0019\u0010'\u001a\u0004\b-\u0010)R\u0017\u00101\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b0\u0010\t¨\u00062"}, d2 = {"Lj2/c;", "", "", "", "initialState", "<init>", "(Ljava/util/Map;)V", "Landroidx/savedstate/j$b;", "l", "()Landroidx/savedstate/j$b;", "key", "", "c", "(Ljava/lang/String;)Z", "T", "initialValue", "Lkotlinx/coroutines/flow/x0;", "i", "(Ljava/lang/String;Ljava/lang/Object;)Lkotlinx/coroutines/flow/x0;", "Lkotlinx/coroutines/flow/i0;", "f", "(Ljava/lang/String;Ljava/lang/Object;)Lkotlinx/coroutines/flow/i0;", "", "j", "()Ljava/util/Set;", "d", "(Ljava/lang/String;)Ljava/lang/Object;", "value", "", "n", "(Ljava/lang/String;Ljava/lang/Object;)V", "k", "provider", "o", "(Ljava/lang/String;Landroidx/savedstate/j$b;)V", "b", "(Ljava/lang/String;)V", "", "a", "Ljava/util/Map;", "g", "()Ljava/util/Map;", "regular", "providers", "flows", "e", "mutableFlows", "Landroidx/savedstate/j$b;", "h", "savedStateProvider", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSavedStateHandleImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandleImpl.kt\nandroidx/lifecycle/internal/SavedStateHandleImpl\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 8 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,129:1\n381#2,7:130\n381#2,7:137\n27#3:144\n46#3:145\n32#3,4:146\n31#3,7:156\n126#4:150\n153#4,3:151\n37#5,2:154\n1#6:163\n106#7:164\n46#8:165\n*S KotlinDebug\n*F\n+ 1 SavedStateHandleImpl.kt\nandroidx/lifecycle/internal/SavedStateHandleImpl\n*L\n60#1:130,7\n76#1:137,7\n47#1:144\n47#1:145\n47#1:146,4\n47#1:156,7\n47#1:150\n47#1:151,3\n47#1:154,2\n47#1:163\n47#1:164\n47#1:165\n*E\n"})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Map<String, Object> f103978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final Map<String, j.b> f103979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final Map<String, i0<Object>> f103980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final Map<String, i0<Object>> f103981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final j.b f103982e;

    /* JADX WARN: Multi-variable type inference failed */
    public c() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle m(c cVar) {
        Pair[] pairArr;
        for (Map.Entry entry : MapsKt.D0(cVar.f103981d).entrySet()) {
            cVar.n((String) entry.getKey(), ((i0) entry.getValue()).getValue());
        }
        for (Map.Entry entry2 : MapsKt.D0(cVar.f103979b).entrySet()) {
            cVar.n((String) entry2.getKey(), ((j.b) entry2.getValue()).saveState());
        }
        Map<String, Object> map = cVar.f103978a;
        if (map.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<String, Object> entry3 : map.entrySet()) {
                arrayList.add(new Pair(entry3.getKey(), entry3.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        return e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
    }

    @l0
    public final void b(@l String key) {
        Intrinsics.p(key, "key");
        this.f103979b.remove(key);
    }

    @l0
    public final boolean c(@l String key) {
        Intrinsics.p(key, "key");
        return this.f103978a.containsKey(key);
    }

    @m
    @l0
    public final <T> T d(@l String key) {
        T t10;
        Intrinsics.p(key, "key");
        try {
            i0<Object> i0Var = this.f103981d.get(key);
            if (i0Var != null && (t10 = (T) i0Var.getValue()) != null) {
                return t10;
            }
            return (T) this.f103978a.get(key);
        } catch (ClassCastException unused) {
            k(key);
            return null;
        }
    }

    @l
    public final Map<String, i0<Object>> e() {
        return this.f103981d;
    }

    @l
    @l0
    public final <T> i0<T> f(@l String key, T t10) {
        Intrinsics.p(key, "key");
        Map<String, i0<Object>> map = this.f103981d;
        m0 m0VarA = map.get(key);
        if (m0VarA == null) {
            if (!this.f103978a.containsKey(key)) {
                this.f103978a.put(key, t10);
            }
            m0VarA = z0.a(this.f103978a.get(key));
            map.put(key, (i0<Object>) m0VarA);
        }
        return (i0) m0VarA;
    }

    @l
    public final Map<String, Object> g() {
        return this.f103978a;
    }

    @l
    public final j.b h() {
        return this.f103982e;
    }

    @l
    @l0
    public final <T> x0<T> i(@l String key, T t10) {
        Intrinsics.p(key, "key");
        Map<String, i0<Object>> map = this.f103980c;
        i0<Object> i0VarA = map.get(key);
        if (i0VarA == null) {
            if (!this.f103978a.containsKey(key)) {
                this.f103978a.put(key, t10);
            }
            i0VarA = z0.a(this.f103978a.get(key));
            map.put(key, i0VarA);
        }
        return k.l(i0VarA);
    }

    @l
    @l0
    public final Set<String> j() {
        return SetsKt.C(this.f103978a.keySet(), this.f103979b.keySet());
    }

    @m
    @l0
    public final <T> T k(@l String key) {
        Intrinsics.p(key, "key");
        T t10 = (T) this.f103978a.remove(key);
        this.f103980c.remove(key);
        this.f103981d.remove(key);
        return t10;
    }

    @l
    public final j.b l() {
        return this.f103982e;
    }

    @l0
    public final <T> void n(@l String key, @m T t10) {
        Intrinsics.p(key, "key");
        this.f103978a.put(key, t10);
        i0<Object> i0Var = this.f103980c.get(key);
        if (i0Var != null) {
            i0Var.setValue(t10);
        }
        i0<Object> i0Var2 = this.f103981d.get(key);
        if (i0Var2 != null) {
            i0Var2.setValue(t10);
        }
    }

    @l0
    public final void o(@l String key, @l j.b provider) {
        Intrinsics.p(key, "key");
        Intrinsics.p(provider, "provider");
        this.f103979b.put(key, provider);
    }

    public c(@l Map<String, ? extends Object> initialState) {
        Intrinsics.p(initialState, "initialState");
        this.f103978a = MapsKt.J0(initialState);
        this.f103979b = new LinkedHashMap();
        this.f103980c = new LinkedHashMap();
        this.f103981d = new LinkedHashMap();
        this.f103982e = new j.b() { // from class: j2.b
            @Override // androidx.savedstate.j.b
            public final Bundle saveState() {
                return c.m(this.f103977a);
            }
        };
    }

    public /* synthetic */ c(Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? MapsKt.z() : map);
    }
}