package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.i2;
import androidx.datastore.preferences.protobuf.u4;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: compiled from: MapEntryLite.java */
/* JADX INFO: loaded from: classes2.dex */
public class b2<K, V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f44809d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f44810e = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<K, V> f44811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final K f44812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final V f44813c;

    /* JADX INFO: compiled from: MapEntryLite.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44814a;

        static {
            int[] iArr = new int[u4.b.values().length];
            f44814a = iArr;
            try {
                iArr[u4.b.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44814a[u4.b.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44814a[u4.b.GROUP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: MapEntryLite.java */
    static class b<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u4.b f44815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f44816b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final u4.b f44817c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final V f44818d;

        public b(u4.b bVar, K k10, u4.b bVar2, V v10) {
            this.f44815a = bVar;
            this.f44816b = k10;
            this.f44817c = bVar2;
            this.f44818d = v10;
        }
    }

    private b2(u4.b bVar, K k10, u4.b bVar2, V v10) {
        this.f44811a = new b<>(bVar, k10, bVar2, v10);
        this.f44812b = k10;
        this.f44813c = v10;
    }

    static <K, V> int b(b<K, V> bVar, K k10, V v10) {
        return c1.o(bVar.f44815a, 1, k10) + c1.o(bVar.f44817c, 2, v10);
    }

    public static <K, V> b2<K, V> f(u4.b bVar, K k10, u4.b bVar2, V v10) {
        return new b2<>(bVar, k10, bVar2, v10);
    }

    static <K, V> Map.Entry<K, V> h(z zVar, b<K, V> bVar, s0 s0Var) throws IOException {
        Object objI = bVar.f44816b;
        Object objI2 = bVar.f44818d;
        while (true) {
            int iY = zVar.Y();
            if (iY == 0) {
                break;
            }
            if (iY == (bVar.f44815a.b() | 8)) {
                objI = i(zVar, s0Var, bVar.f44815a, objI);
            } else if (iY == (bVar.f44817c.b() | 16)) {
                objI2 = i(zVar, s0Var, bVar.f44817c, objI2);
            } else if (!zVar.g0(iY)) {
                break;
            }
        }
        return new AbstractMap.SimpleImmutableEntry(objI, objI2);
    }

    static <T> T i(z zVar, s0 s0Var, u4.b bVar, T t10) throws IOException {
        int i10 = a.f44814a[bVar.ordinal()];
        if (i10 == 1) {
            i2.a aVarU1 = ((i2) t10).u1();
            zVar.I(aVarU1, s0Var);
            return (T) aVarU1.J1();
        }
        if (i10 == 2) {
            return (T) Integer.valueOf(zVar.z());
        }
        if (i10 != 3) {
            return (T) c1.N(zVar, bVar, true);
        }
        throw new RuntimeException("Groups are not allowed in maps.");
    }

    static <K, V> void l(CodedOutputStream codedOutputStream, b<K, V> bVar, K k10, V v10) throws IOException {
        c1.R(codedOutputStream, bVar.f44815a, 1, k10);
        c1.R(codedOutputStream, bVar.f44817c, 2, v10);
    }

    public int a(int i10, K k10, V v10) {
        int iX0 = CodedOutputStream.X0(i10);
        int iB = b(this.f44811a, k10, v10);
        return CodedOutputStream.Z0(iB) + iB + iX0;
    }

    public K c() {
        return this.f44812b;
    }

    b<K, V> d() {
        return this.f44811a;
    }

    public V e() {
        return this.f44813c;
    }

    public Map.Entry<K, V> g(w wVar, s0 s0Var) throws IOException {
        return h(wVar.U(), this.f44811a, s0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j(c2<K, V> c2Var, z zVar, s0 s0Var) throws IOException {
        int iT = zVar.t(zVar.N());
        b<K, V> bVar = this.f44811a;
        Object objI = bVar.f44816b;
        Object objI2 = bVar.f44818d;
        while (true) {
            int iY = zVar.Y();
            if (iY == 0) {
                break;
            }
            if (iY == (this.f44811a.f44815a.b() | 8)) {
                objI = i(zVar, s0Var, this.f44811a.f44815a, objI);
            } else if (iY == (this.f44811a.f44817c.b() | 16)) {
                objI2 = i(zVar, s0Var, this.f44811a.f44817c, objI2);
            } else if (!zVar.g0(iY)) {
                break;
            }
        }
        zVar.a(0);
        zVar.s(iT);
        c2Var.put(objI, objI2);
    }

    public void k(CodedOutputStream codedOutputStream, int i10, K k10, V v10) throws IOException {
        codedOutputStream.g2(i10, 2);
        codedOutputStream.h2(b(this.f44811a, k10, v10));
        l(codedOutputStream, this.f44811a, k10, v10);
    }

    private b2(b<K, V> bVar, K k10, V v10) {
        this.f44811a = bVar;
        this.f44812b = k10;
        this.f44813c = v10;
    }
}