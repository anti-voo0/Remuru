package coil3;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Extras.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0003\t\u0010\u000bB!\b\u0002\u0012\u0016\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J&\u0010\t\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0086\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcoil3/l;", "", "", "Lcoil3/l$c;", "data", "<init>", "(Ljava/util/Map;)V", "T", "key", "c", "(Lcoil3/l$c;)Ljava/lang/Object;", "b", "()Ljava/util/Map;", "Lcoil3/l$a;", "d", "()Lcoil3/l$a;", "a", "Ljava/util/Map;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final b f69235b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final l f69236c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Map<c<?>, Object> f69237a;

    /* JADX INFO: compiled from: Extras.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcoil3/l$b;", "", "<init>", "()V", "Lcoil3/l;", "EMPTY", "Lcoil3/l;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: Extras.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\u0018\u0000 \t*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\n"}, d2 = {"Lcoil3/l$c;", "T", "", "default", "<init>", "(Ljava/lang/Object;)V", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "b", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final a f69239b = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f69240a;

        /* JADX INFO: compiled from: Extras.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcoil3/l$c$a;", "", "<init>", "()V", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public c(T t10) {
            this.f69240a = t10;
        }

        public final T a() {
            return this.f69240a;
        }
    }

    public /* synthetic */ l(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    @qd.l
    public final Map<c<?>, Object> b() {
        return this.f69237a;
    }

    @qd.m
    public final <T> T c(@qd.l c<T> cVar) {
        return (T) this.f69237a.get(cVar);
    }

    @qd.l
    public final a d() {
        return new a(this);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && Intrinsics.g(this.f69237a, ((l) obj).f69237a);
    }

    public int hashCode() {
        return this.f69237a.hashCode();
    }

    @qd.l
    public String toString() {
        return "Extras(data=" + this.f69237a + ')';
    }

    /* JADX INFO: compiled from: Extras.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B!\b\u0016\u0012\u0016\u0010\u0006\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u0002\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0002\u0010\nJ.\u0010\u000e\u001a\u00020\u0000\"\u0004\b\u0000\u0010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0010\r\u001a\u0004\u0018\u00018\u0000H\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0016\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcoil3/l$a;", "", "<init>", "()V", "", "Lcoil3/l$c;", "map", "(Ljava/util/Map;)V", "Lcoil3/l;", "extras", "(Lcoil3/l;)V", "T", "key", "value", "b", "(Lcoil3/l$c;Ljava/lang/Object;)Lcoil3/l$a;", "c", "(Lcoil3/l;)Lcoil3/l$a;", "a", "()Lcoil3/l;", "", "Ljava/util/Map;", "data", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Map<c<?>, Object> f69238a;

        public a() {
            this.f69238a = new LinkedHashMap();
        }

        @qd.l
        public final l a() {
            return new l(coil3.util.e.d(this.f69238a), null);
        }

        @qd.l
        public final <T> a b(@qd.l c<T> cVar, @qd.m T t10) {
            if (t10 != null) {
                this.f69238a.put(cVar, t10);
                return this;
            }
            this.f69238a.remove(cVar);
            return this;
        }

        @qd.l
        public final a c(@qd.l l lVar) {
            for (Map.Entry entry : lVar.f69237a.entrySet()) {
                c cVar = (c) entry.getKey();
                Object value = entry.getValue();
                Intrinsics.n(cVar, "null cannot be cast to non-null type coil3.Extras.Key<kotlin.Any>");
                b(cVar, value);
            }
            return this;
        }

        public a(@qd.l Map<c<?>, ? extends Object> map) {
            this.f69238a = MapsKt.J0(map);
        }

        public a(@qd.l l lVar) {
            this.f69238a = MapsKt.J0(lVar.f69237a);
        }
    }

    private l(Map<c<?>, ? extends Object> map) {
        this.f69237a = map;
    }
}