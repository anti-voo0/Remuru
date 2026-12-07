package coil3.util;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LruCache.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0004\b\u0010\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u000e\u0010\rJ)\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u00012\b\u0010\u0010\u001a\u0004\u0018\u00018\u0001H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u0018\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u0007J\r\u0010\u001b\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\tR \u0010!\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010 R$\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00048F@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u001d\u001a\u0004\b\"\u0010\tR\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000#8F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcoil3/util/y;", "", "K", "V", "", "maxSize", "<init>", "(J)V", "h", "()J", "key", "value", "j", "(Ljava/lang/Object;Ljava/lang/Object;)J", "k", "oldValue", "newValue", "", "b", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "g", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "c", "(Ljava/lang/Object;)Ljava/lang/Object;", "i", "size", "l", "a", "()V", "J", "e", "", "Ljava/util/Map;", "map", "f", "", "d", "()Ljava/util/Set;", "keys", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LruCache.kt\ncoil3/util/LruCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1#2:98\n*E\n"})
public class y<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f69668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Map<K, V> f69669b = e.b(0, 0.0f, 3, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f69670c;

    public y(long j10) {
        this.f69668a = j10;
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long h() {
        Iterator<T> it = this.f69669b.entrySet().iterator();
        long j10 = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            j10 += j(entry.getKey(), entry.getValue());
        }
        return j10;
    }

    private final long j(K k10, V v10) throws Exception {
        try {
            long jK = k(k10, v10);
            if (jK >= 0) {
                return jK;
            }
            throw new IllegalStateException(("sizeOf(" + k10 + ", " + v10 + ") returned a negative value: " + jK).toString());
        } catch (Exception e10) {
            this.f69670c = -1L;
            throw e10;
        }
    }

    public final void a() {
        l(-1L);
    }

    public void b(@qd.l K k10, @qd.l V v10, @qd.m V v11) {
    }

    @qd.m
    public final V c(@qd.l K k10) {
        return this.f69669b.get(k10);
    }

    @qd.l
    public final Set<K> d() {
        return CollectionsKt.f6(this.f69669b.keySet());
    }

    public final long e() {
        return this.f69668a;
    }

    public final long f() {
        if (this.f69670c == -1) {
            this.f69670c = h();
        }
        return this.f69670c;
    }

    @qd.m
    public final V g(@qd.l K k10, @qd.l V v10) {
        V vPut = this.f69669b.put(k10, v10);
        this.f69670c = f() + j(k10, v10);
        if (vPut != null) {
            this.f69670c = f() - j(k10, vPut);
            b(k10, vPut, v10);
        }
        l(this.f69668a);
        return vPut;
    }

    @qd.m
    public final V i(@qd.l K k10) {
        V vRemove = this.f69669b.remove(k10);
        if (vRemove != null) {
            this.f69670c = f() - j(k10, vRemove);
            b(k10, vRemove, null);
        }
        return vRemove;
    }

    public long k(@qd.l K k10, @qd.l V v10) {
        return 1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(long j10) {
        while (f() > j10) {
            if (this.f69669b.isEmpty()) {
                if (f() != 0) {
                    throw new IllegalStateException("sizeOf() is returning inconsistent values");
                }
                return;
            }
            Map.Entry entry = (Map.Entry) CollectionsKt.E2(this.f69669b.entrySet());
            Object key = entry.getKey();
            Object value = entry.getValue();
            this.f69669b.remove(key);
            this.f69670c = f() - j(key, value);
            b(key, value, null);
        }
    }
}