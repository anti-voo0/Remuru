package androidx.compose.runtime.internal;

import androidx.compose.runtime.external.kotlinx.collections.immutable.h;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.u;
import androidx.compose.runtime.r9;
import androidx.compose.runtime.y5;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PersistentCompositionLocalMap.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\b\u0006\b\u0001\u0018\u0000 \u001b2\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00040\u00012\u00020\u0005:\u0002\u000e\u001cB3\u0012\"\u0010\u0007\u001a\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00040\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0011\u001a\u00020\u00052\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R6\u0010\u001a\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00040\u00170\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Landroidx/compose/runtime/internal/s0;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/d;", "Landroidx/compose/runtime/r0;", "", "Landroidx/compose/runtime/r9;", "Landroidx/compose/runtime/y5;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "node", "", "size", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;I)V", "T", "key", "a", "(Landroidx/compose/runtime/r0;)Ljava/lang/Object;", "value", "K0", "(Landroidx/compose/runtime/r0;Landroidx/compose/runtime/r9;)Landroidx/compose/runtime/y5;", "Landroidx/compose/runtime/internal/s0$a;", "y", "()Landroidx/compose/runtime/internal/s0$a;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/e;", "", "q4", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/e;", "entries", "i", "b", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class s0 extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.d<androidx.compose.runtime.r0<Object>, r9<Object>> implements y5 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final b f30699i = new b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f30700j = 8;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final s0 f30701k;

    /* JADX INFO: compiled from: PersistentCompositionLocalMap.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00040\u00012\u00020\u0005B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0007\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/internal/s0$a;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/f;", "Landroidx/compose/runtime/r0;", "", "Landroidx/compose/runtime/r9;", "Landroidx/compose/runtime/y5$a;", "Landroidx/compose/runtime/internal/s0;", "map", "<init>", "(Landroidx/compose/runtime/internal/s0;)V", "q", "()Landroidx/compose/runtime/internal/s0;", "h", "Landroidx/compose/runtime/internal/s0;", "v", "A", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 0)
    public static final class a extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.f<androidx.compose.runtime.r0<Object>, r9<Object>> implements y5.a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f30702i = 8;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        private s0 f30703h;

        public a(@qd.l s0 s0Var) {
            super(s0Var);
            this.f30703h = s0Var;
        }

        public final void A(@qd.l s0 s0Var) {
            this.f30703h = s0Var;
        }

        @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof androidx.compose.runtime.r0) {
                return super.containsKey((androidx.compose.runtime.r0) obj);
            }
            return false;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof r9) {
                return super.containsValue((r9) obj);
            }
            return false;
        }

        @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Object get(Object obj) {
            if (obj instanceof androidx.compose.runtime.r0) {
                return (r9) super.get((androidx.compose.runtime.r0) obj);
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof androidx.compose.runtime.r0) ? obj2 : (r9) super.getOrDefault((androidx.compose.runtime.r0) obj, (r9) obj2);
        }

        @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.f
        @qd.l
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public s0 build() {
            s0 s0Var;
            if (h() == this.f30703h.r()) {
                s0Var = this.f30703h;
            } else {
                o(new i0.f());
                s0Var = new s0(h(), c());
            }
            this.f30703h = s0Var;
            return s0Var;
        }

        public /* bridge */ boolean r(androidx.compose.runtime.r0<Object> r0Var) {
            return super.containsKey(r0Var);
        }

        @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Object remove(Object obj) {
            if (obj instanceof androidx.compose.runtime.r0) {
                return (r9) super.remove((androidx.compose.runtime.r0) obj);
            }
            return null;
        }

        public /* bridge */ boolean s(r9<Object> r9Var) {
            return super.containsValue(r9Var);
        }

        public /* bridge */ r9<Object> t(androidx.compose.runtime.r0<Object> r0Var) {
            return (r9) super.get(r0Var);
        }

        public final /* bridge */ r9<Object> u(Object obj) {
            if (obj instanceof androidx.compose.runtime.r0) {
                return (r9) super.get((androidx.compose.runtime.r0) obj);
            }
            return null;
        }

        @qd.l
        public final s0 v() {
            return this.f30703h;
        }

        public /* bridge */ r9<Object> w(androidx.compose.runtime.r0<Object> r0Var, r9<Object> r9Var) {
            return (r9) super.getOrDefault(r0Var, r9Var);
        }

        public final /* bridge */ r9<Object> x(Object obj, r9<Object> r9Var) {
            return !(obj instanceof androidx.compose.runtime.r0) ? r9Var : (r9) super.getOrDefault((androidx.compose.runtime.r0) obj, r9Var);
        }

        public /* bridge */ r9<Object> y(androidx.compose.runtime.r0<Object> r0Var) {
            return (r9) super.remove(r0Var);
        }

        public final /* bridge */ r9<Object> z(Object obj) {
            if (obj instanceof androidx.compose.runtime.r0) {
                return (r9) super.remove((androidx.compose.runtime.r0) obj);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: PersistentCompositionLocalMap.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/compose/runtime/internal/s0$b;", "", "<init>", "()V", "Landroidx/compose/runtime/internal/s0;", "Empty", "Landroidx/compose/runtime/internal/s0;", "a", "()Landroidx/compose/runtime/internal/s0;", "b", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public static /* synthetic */ void b() {
        }

        @qd.l
        public final s0 a() {
            return s0.f30701k;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.u.f30302e.getClass();
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.u uVar = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.u.f30304g;
        Intrinsics.n(uVar, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.ValueHolder<kotlin.Any?>>");
        f30701k = new s0(uVar, 0);
    }

    public s0(@qd.l androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.u<androidx.compose.runtime.r0<Object>, r9<Object>> uVar, int i10) {
        super(uVar, i10);
    }

    public /* bridge */ boolean A(r9<Object> r9Var) {
        return super.containsValue(r9Var);
    }

    public /* bridge */ r9<Object> B(androidx.compose.runtime.r0<Object> r0Var) {
        return (r9) super.get(r0Var);
    }

    public final /* bridge */ r9<Object> C(Object obj) {
        if (obj instanceof androidx.compose.runtime.r0) {
            return (r9) super.get((androidx.compose.runtime.r0) obj);
        }
        return null;
    }

    public /* bridge */ r9<Object> D(androidx.compose.runtime.r0<Object> r0Var, r9<Object> r9Var) {
        return (r9) super.getOrDefault(r0Var, r9Var);
    }

    public final /* bridge */ r9<Object> E(Object obj, r9<Object> r9Var) {
        return !(obj instanceof androidx.compose.runtime.r0) ? r9Var : (r9) super.getOrDefault((androidx.compose.runtime.r0) obj, r9Var);
    }

    @Override // androidx.compose.runtime.y5
    @qd.l
    public y5 K0(@qd.l androidx.compose.runtime.r0<Object> r0Var, @qd.l r9<Object> r9Var) {
        u.b<androidx.compose.runtime.r0<Object>, r9<Object>> bVarS = r().S(r0Var.hashCode(), r0Var, r9Var, 0);
        if (bVarS == null) {
            return this;
        }
        return new s0(bVarS.a(), bVarS.b() + g());
    }

    @Override // androidx.compose.runtime.z0
    public <T> T a(@qd.l androidx.compose.runtime.r0<T> r0Var) {
        return (T) androidx.compose.runtime.a1.c(this, r0Var);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.d, androidx.compose.runtime.external.kotlinx.collections.immutable.h
    /* JADX INFO: renamed from: builder, reason: avoid collision after fix types in other method */
    public h.a<androidx.compose.runtime.r0<Object>, r9<Object>> builder2() {
        return new a(this);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.d, kotlin.collections.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof androidx.compose.runtime.r0) {
            return super.containsKey((androidx.compose.runtime.r0) obj);
        }
        return false;
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof r9) {
            return super.containsValue((r9) obj);
        }
        return false;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.d, kotlin.collections.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof androidx.compose.runtime.r0) {
            return (r9) super.get((androidx.compose.runtime.r0) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof androidx.compose.runtime.r0) ? obj2 : (r9) super.getOrDefault((androidx.compose.runtime.r0) obj, (r9) obj2);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.d
    /* JADX INFO: renamed from: o */
    public androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.f<androidx.compose.runtime.r0<Object>, r9<Object>> builder() {
        return new a(this);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.d, androidx.compose.runtime.external.kotlinx.collections.immutable.d
    @qd.l
    public androidx.compose.runtime.external.kotlinx.collections.immutable.e<Map.Entry<androidx.compose.runtime.r0<Object>, r9<Object>>> q4() {
        return new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.o(this);
    }

    @qd.l
    public a y() {
        return new a(this);
    }

    public /* bridge */ boolean z(androidx.compose.runtime.r0<Object> r0Var) {
        return super.containsKey(r0Var);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.d, androidx.compose.runtime.external.kotlinx.collections.immutable.h
    public h.a<androidx.compose.runtime.r0<Object>, r9<Object>> builder() {
        return new a(this);
    }
}