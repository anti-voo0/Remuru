package coil3.memory;

import android.content.Context;
import coil3.memory.e;
import coil3.n;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.m;

/* JADX INFO: compiled from: MemoryCache.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\f\u0005\u0016J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦\u0002¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H¦\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH&¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u000f\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001cÀ\u0006\u0001"}, d2 = {"Lcoil3/memory/e;", "", "Lcoil3/memory/e$b;", "key", "Lcoil3/memory/e$c;", "c", "(Lcoil3/memory/e$b;)Lcoil3/memory/e$c;", "value", "", "g", "(Lcoil3/memory/e$b;Lcoil3/memory/e$c;)V", "", "b", "(Lcoil3/memory/e$b;)Z", "", "size", "e", "(J)V", "clear", "()V", "m", "()J", "a", "maxSize", "", "f", "()Ljava/util/Set;", "keys", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface e {

    /* JADX INFO: compiled from: MemoryCache.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\t\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0010\u001a\u00020\u00002\n\u0010\r\u001a\u00060\u000bj\u0002`\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0015J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001e¨\u0006!"}, d2 = {"Lcoil3/memory/e$a;", "", "<init>", "()V", "", "size", "d", "(J)Lcoil3/memory/e$a;", "Lkotlin/Function0;", "e", "(Lkotlin/jvm/functions/Function0;)Lcoil3/memory/e$a;", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "", "percent", "g", "(Landroid/content/Context;D)Lcoil3/memory/e$a;", "", "enable", "j", "(Z)Lcoil3/memory/e$a;", "k", "Lcoil3/memory/e;", "c", "()Lcoil3/memory/e;", "a", "Lkotlin/jvm/functions/Function0;", "maxSizeBytesFactory", "b", "Z", "strongReferencesEnabled", "weakReferencesEnabled", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMemoryCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemoryCache.kt\ncoil3/memory/MemoryCache$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,189:1\n1#2:190\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @m
        private Function0<Long> f69252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f69253b = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f69254c = true;

        public static long b(long j10) {
            return j10;
        }

        private static final long f(long j10) {
            return j10;
        }

        public static /* synthetic */ a h(a aVar, Context context, double d10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                d10 = coil3.util.f.a(context);
            }
            aVar.g(context, d10);
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long i(double d10, Context context) {
            return (long) (d10 * coil3.util.f.g(context));
        }

        @qd.l
        public final e c() {
            k aVar;
            l jVar = this.f69254c ? new j() : new coil3.memory.b();
            if (this.f69253b) {
                Function0<Long> function0 = this.f69252a;
                if (function0 == null) {
                    throw new IllegalStateException("maxSizeBytesFactory == null");
                }
                long jLongValue = function0.invoke().longValue();
                aVar = jLongValue > 0 ? new i(jLongValue, jVar) : new coil3.memory.a(jVar);
            } else {
                aVar = new coil3.memory.a(jVar);
            }
            return new h(aVar, jVar);
        }

        @qd.l
        public final a d(final long j10) {
            this.f69252a = new Function0() { // from class: coil3.memory.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Long.valueOf(j10);
                }
            };
            return this;
        }

        @qd.l
        public final a e(@qd.l Function0<Long> function0) {
            this.f69252a = function0;
            return this;
        }

        @qd.l
        public final a g(@qd.l final Context context, final double d10) {
            if (0.0d > d10 || d10 > 1.0d) {
                throw new IllegalArgumentException("percent must be in the range [0.0, 1.0].");
            }
            this.f69252a = new Function0() { // from class: coil3.memory.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Long.valueOf(e.a.i(d10, context));
                }
            };
            return this;
        }

        @qd.l
        public final a j(boolean z10) {
            this.f69253b = z10;
            return this;
        }

        @qd.l
        public final a k(boolean z10) {
            this.f69254c = z10;
            return this;
        }
    }

    /* JADX INFO: compiled from: MemoryCache.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcoil3/memory/e$b;", "", "", "key", "", "extras", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "a", "(Ljava/lang/String;Ljava/util/Map;)Lcoil3/memory/e$b;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "d", "b", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f69255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final Map<String, String> f69256b;

        /* JADX WARN: Multi-variable type inference failed */
        @JvmOverloads
        public b(@qd.l String str) {
            this(str, null, 2, 0 == true ? 1 : 0);
        }

        public static b b(b bVar, String str, Map map, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = bVar.f69255a;
            }
            if ((i10 & 2) != 0) {
                map = bVar.f69256b;
            }
            bVar.getClass();
            return new b(str, map);
        }

        @qd.l
        public final b a(@qd.l String str, @qd.l Map<String, String> map) {
            return new b(str, map);
        }

        @qd.l
        public final Map<String, String> c() {
            return this.f69256b;
        }

        @qd.l
        public final String d() {
            return this.f69255a;
        }

        public boolean equals(@m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.g(this.f69255a, bVar.f69255a) && Intrinsics.g(this.f69256b, bVar.f69256b);
        }

        public int hashCode() {
            return this.f69256b.hashCode() + (this.f69255a.hashCode() * 31);
        }

        @qd.l
        public String toString() {
            return "Key(key=" + this.f69255a + ", extras=" + this.f69256b + ')';
        }

        @JvmOverloads
        public b(@qd.l String str, @qd.l Map<String, String> map) {
            this.f69255a = str;
            this.f69256b = coil3.util.e.d(map);
        }

        public /* synthetic */ b(String str, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? MapsKt.z() : map);
        }
    }

    /* JADX INFO: compiled from: MemoryCache.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcoil3/memory/e$c;", "", "Lcoil3/n;", "image", "", "", "extras", "<init>", "(Lcoil3/n;Ljava/util/Map;)V", "a", "(Lcoil3/n;Ljava/util/Map;)Lcoil3/memory/e$c;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Lcoil3/n;", "d", "()Lcoil3/n;", "b", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final n f69257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final Map<String, Object> f69258b;

        /* JADX WARN: Multi-variable type inference failed */
        @JvmOverloads
        public c(@qd.l n nVar) {
            this(nVar, null, 2, 0 == true ? 1 : 0);
        }

        public static c b(c cVar, n nVar, Map map, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                nVar = cVar.f69257a;
            }
            if ((i10 & 2) != 0) {
                map = cVar.f69258b;
            }
            cVar.getClass();
            return new c(nVar, map);
        }

        @qd.l
        public final c a(@qd.l n nVar, @qd.l Map<String, ? extends Object> map) {
            return new c(nVar, map);
        }

        @qd.l
        public final Map<String, Object> c() {
            return this.f69258b;
        }

        @qd.l
        public final n d() {
            return this.f69257a;
        }

        public boolean equals(@m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.g(this.f69257a, cVar.f69257a) && Intrinsics.g(this.f69258b, cVar.f69258b);
        }

        public int hashCode() {
            return this.f69258b.hashCode() + (this.f69257a.hashCode() * 31);
        }

        @qd.l
        public String toString() {
            return "Value(image=" + this.f69257a + ", extras=" + this.f69258b + ')';
        }

        @JvmOverloads
        public c(@qd.l n nVar, @qd.l Map<String, ? extends Object> map) {
            this.f69257a = nVar;
            this.f69258b = coil3.util.e.d(map);
        }

        public /* synthetic */ c(n nVar, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(nVar, (i10 & 2) != 0 ? MapsKt.z() : map);
        }
    }

    long a();

    boolean b(@qd.l b bVar);

    @m
    c c(@qd.l b bVar);

    void clear();

    void e(long j10);

    @qd.l
    Set<b> f();

    void g(@qd.l b bVar, @qd.l c cVar);

    long m();
}