package androidx.lifecycle;

import android.os.Bundle;
import androidx.annotation.c1;
import androidx.savedstate.j;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SavedStateHandle.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0002,0B\u001f\b\u0016\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J3\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0003H\u0087\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\f\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\f\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\f\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u001fH\u0007¢\u0006\u0004\b \u0010!J \u0010\"\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00020\u0003H\u0087\u0002¢\u0006\u0004\b\"\u0010#J(\u0010&\u001a\u00020%\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00018\u0000H\u0087\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00020\u0003H\u0007¢\u0006\u0004\b(\u0010#J\u001f\u0010*\u001a\u00020%2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u0010H\u0007¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020%2\u0006\u0010\t\u001a\u00020\u0003H\u0007¢\u0006\u0004\b,\u0010-R$\u00102\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u00104¨\u00066"}, d2 = {"Landroidx/lifecycle/m1;", "", "", "", "initialState", "<init>", "(Ljava/util/Map;)V", "()V", "T", "key", "", "hasInitialValue", "initialValue", "Landroidx/lifecycle/b1;", "h", "(Ljava/lang/String;ZLjava/lang/Object;)Landroidx/lifecycle/b1;", "Landroidx/savedstate/j$b;", "m", "()Landroidx/savedstate/j$b;", "c", "(Ljava/lang/String;)Z", "f", "(Ljava/lang/String;)Landroidx/lifecycle/b1;", "g", "(Ljava/lang/String;Ljava/lang/Object;)Landroidx/lifecycle/b1;", "Lkotlinx/coroutines/flow/x0;", "j", "(Ljava/lang/String;Ljava/lang/Object;)Lkotlinx/coroutines/flow/x0;", "Lkotlinx/coroutines/flow/i0;", "i", "(Ljava/lang/String;Ljava/lang/Object;)Lkotlinx/coroutines/flow/i0;", "", "k", "()Ljava/util/Set;", "e", "(Ljava/lang/String;)Ljava/lang/Object;", "value", "", "n", "(Ljava/lang/String;Ljava/lang/Object;)V", "l", "provider", "o", "(Ljava/lang/String;Landroidx/savedstate/j$b;)V", "b", "(Ljava/lang/String;)V", "", "Landroidx/lifecycle/m1$b;", "a", "Ljava/util/Map;", "liveDatas", "Lj2/c;", "Lj2/c;", "impl", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSavedStateHandle.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandle.android.kt\nandroidx/lifecycle/SavedStateHandle\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,229:1\n1#2:230\n381#3,7:231\n*S KotlinDebug\n*F\n+ 1 SavedStateHandle.android.kt\nandroidx/lifecycle/SavedStateHandle\n*L\n115#1:231,7\n*E\n"})
public final class m1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f46876c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Map<String, b<?>> f46877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private j2.c f46878b;

    /* JADX INFO: compiled from: SavedStateHandle.android.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\t\u001a\u00020\b2\u000e\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00052\u000e\u0010\u0007\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/lifecycle/m1$a;", "", "<init>", "()V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "restoredState", "defaultState", "Landroidx/lifecycle/m1;", "a", "(Landroid/os/Bundle;Landroid/os/Bundle;)Landroidx/lifecycle/m1;", "value", "", "b", "(Ljava/lang/Object;)Z", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSavedStateHandle.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandle.android.kt\nandroidx/lifecycle/SavedStateHandle$Companion\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n*L\n1#1,229:1\n90#2:230\n*S KotlinDebug\n*F\n+ 1 SavedStateHandle.android.kt\nandroidx/lifecycle/SavedStateHandle$Companion\n*L\n217#1:230\n*E\n"})
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @qd.l
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public final m1 a(@qd.m Bundle bundle, @qd.m Bundle bundle2) {
            if (bundle == null) {
                bundle = bundle2;
            }
            if (bundle == null) {
                return new m1();
            }
            ClassLoader classLoader = m1.class.getClassLoader();
            Intrinsics.m(classLoader);
            bundle.setClassLoader(classLoader);
            return new m1(androidx.savedstate.f.E0(bundle));
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public final boolean b(@qd.m Object obj) {
            return j2.d.a(obj);
        }

        private a() {
        }
    }

    public m1(@qd.l Map<String, ? extends Object> initialState) {
        Intrinsics.p(initialState, "initialState");
        this.f46877a = new LinkedHashMap();
        this.f46878b = new j2.c(initialState);
    }

    @JvmStatic
    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final m1 d(@qd.m Bundle bundle, @qd.m Bundle bundle2) {
        return f46876c.a(bundle, bundle2);
    }

    private final <T> b1<T> h(String str, boolean z10, T t10) {
        b<?> bVar;
        if (this.f46878b.e().containsKey(str)) {
            throw new IllegalArgumentException(q1.b(str).toString());
        }
        Map<String, b<?>> map = this.f46877a;
        b<?> bVar2 = map.get(str);
        if (bVar2 == null) {
            if (this.f46878b.g().containsKey(str)) {
                bVar = new b<>(this, str, this.f46878b.g().get(str));
            } else if (z10) {
                this.f46878b.g().put(str, t10);
                bVar = new b<>(this, str, t10);
            } else {
                bVar = new b<>(this, str);
            }
            bVar2 = bVar;
            map.put(str, bVar2);
        }
        return bVar2;
    }

    @androidx.annotation.l0
    public final void b(@qd.l String key) {
        Intrinsics.p(key, "key");
        this.f46878b.b(key);
    }

    @androidx.annotation.l0
    public final boolean c(@qd.l String key) {
        Intrinsics.p(key, "key");
        return this.f46878b.c(key);
    }

    @qd.m
    @androidx.annotation.l0
    public final <T> T e(@qd.l String key) {
        Intrinsics.p(key, "key");
        return (T) this.f46878b.d(key);
    }

    @qd.l
    @androidx.annotation.l0
    public final <T> b1<T> f(@qd.l String key) {
        Intrinsics.p(key, "key");
        return h(key, false, null);
    }

    @qd.l
    @androidx.annotation.l0
    public final <T> b1<T> g(@qd.l String key, T t10) {
        Intrinsics.p(key, "key");
        return h(key, true, t10);
    }

    @qd.l
    @androidx.annotation.l0
    public final <T> kotlinx.coroutines.flow.i0<T> i(@qd.l String key, T t10) {
        Intrinsics.p(key, "key");
        if (this.f46877a.containsKey(key)) {
            throw new IllegalArgumentException(q1.b(key).toString());
        }
        return this.f46878b.f(key, t10);
    }

    @qd.l
    @androidx.annotation.l0
    public final <T> kotlinx.coroutines.flow.x0<T> j(@qd.l String key, T t10) {
        Intrinsics.p(key, "key");
        return this.f46878b.e().containsKey(key) ? kotlinx.coroutines.flow.k.l(this.f46878b.f(key, t10)) : this.f46878b.i(key, t10);
    }

    @qd.l
    @androidx.annotation.l0
    public final Set<String> k() {
        return SetsKt.C(this.f46878b.j(), this.f46877a.keySet());
    }

    @qd.m
    @androidx.annotation.l0
    public final <T> T l(@qd.l String key) {
        Intrinsics.p(key, "key");
        T t10 = (T) this.f46878b.k(key);
        b<?> bVarRemove = this.f46877a.remove(key);
        if (bVarRemove != null) {
            bVarRemove.s();
        }
        return t10;
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final j.b m() {
        return this.f46878b.h();
    }

    @androidx.annotation.l0
    public final <T> void n(@qd.l String key, @qd.m T t10) {
        Intrinsics.p(key, "key");
        f46876c.getClass();
        if (!j2.d.a(t10)) {
            StringBuilder sb2 = new StringBuilder("Can't put value with type ");
            Intrinsics.m(t10);
            sb2.append(t10.getClass());
            sb2.append(" into saved state");
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        b<?> bVar = this.f46877a.get(key);
        b<?> bVar2 = bVar instanceof b1 ? bVar : null;
        if (bVar2 != null) {
            bVar2.r(t10);
        }
        this.f46878b.n(key, t10);
    }

    @androidx.annotation.l0
    public final void o(@qd.l String key, @qd.l j.b provider) {
        Intrinsics.p(key, "key");
        Intrinsics.p(provider, "provider");
        this.f46878b.o(key, provider);
    }

    /* JADX INFO: compiled from: SavedStateHandle.android.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B#\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/lifecycle/m1$b;", "T", "Landroidx/lifecycle/b1;", "Landroidx/lifecycle/m1;", "handle", "", "key", "value", "<init>", "(Landroidx/lifecycle/m1;Ljava/lang/String;Ljava/lang/Object;)V", "(Landroidx/lifecycle/m1;Ljava/lang/String;)V", "", "r", "(Ljava/lang/Object;)V", "s", "()V", "m", "Ljava/lang/String;", "n", "Landroidx/lifecycle/m1;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b<T> extends b1<T> {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @qd.l
        private String f46879m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @qd.m
        private m1 f46880n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@qd.m m1 m1Var, @qd.l String key, T t10) {
            super(t10);
            Intrinsics.p(key, "key");
            this.f46879m = key;
            this.f46880n = m1Var;
        }

        @Override // androidx.lifecycle.b1, androidx.lifecycle.v0
        public void r(T t10) {
            j2.c cVar;
            m1 m1Var = this.f46880n;
            if (m1Var != null && (cVar = m1Var.f46878b) != null) {
                cVar.n(this.f46879m, t10);
            }
            super.r(t10);
        }

        public final void s() {
            this.f46880n = null;
        }

        public b(@qd.m m1 m1Var, @qd.l String key) {
            Intrinsics.p(key, "key");
            this.f46879m = key;
            this.f46880n = m1Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m1() {
        this.f46877a = new LinkedHashMap();
        this.f46878b = new j2.c(null, 1, 0 == true ? 1 : 0);
    }
}