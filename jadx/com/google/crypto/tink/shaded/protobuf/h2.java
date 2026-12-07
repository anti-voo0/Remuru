package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.o2;
import com.google.crypto.tink.shaded.protobuf.w4;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: compiled from: MapEntryLite.java */
/* JADX INFO: loaded from: classes5.dex */
public class h2<K, V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f86840d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f86841e = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<K, V> f86842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final K f86843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final V f86844c;

    /* JADX INFO: compiled from: MapEntryLite.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86845a;

        static {
            int[] iArr = new int[w4.b.values().length];
            f86845a = iArr;
            try {
                iArr[w4.b.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86845a[w4.b.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86845a[w4.b.GROUP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: MapEntryLite.java */
    static class b<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final w4.b f86846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f86847b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final w4.b f86848c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final V f86849d;

        public b(w4.b keyType, K defaultKey, w4.b valueType, V defaultValue) {
            this.f86846a = keyType;
            this.f86847b = defaultKey;
            this.f86848c = valueType;
            this.f86849d = defaultValue;
        }
    }

    private h2(w4.b keyType, K defaultKey, w4.b valueType, V defaultValue) {
        this.f86842a = new b<>(keyType, defaultKey, valueType, defaultValue);
        this.f86843b = defaultKey;
        this.f86844c = defaultValue;
    }

    static <K, V> int b(b<K, V> metadata, K key, V value) {
        return e1.o(metadata.f86846a, 1, key) + e1.o(metadata.f86848c, 2, value);
    }

    public static <K, V> h2<K, V> f(w4.b keyType, K defaultKey, w4.b valueType, V defaultValue) {
        return new h2<>(keyType, defaultKey, valueType, defaultValue);
    }

    static <K, V> Map.Entry<K, V> h(z input, b<K, V> metadata, u0 extensionRegistry) throws IOException {
        Object objI = metadata.f86847b;
        Object objI2 = metadata.f86849d;
        while (true) {
            int iZ = input.Z();
            if (iZ == 0) {
                break;
            }
            if (iZ == (metadata.f86846a.b() | 8)) {
                objI = i(input, extensionRegistry, metadata.f86846a, objI);
            } else if (iZ == (metadata.f86848c.b() | 16)) {
                objI2 = i(input, extensionRegistry, metadata.f86848c, objI2);
            } else if (!input.h0(iZ)) {
                break;
            }
        }
        return new AbstractMap.SimpleImmutableEntry(objI, objI2);
    }

    static <T> T i(z zVar, u0 u0Var, w4.b bVar, T t10) throws IOException {
        int i10 = a.f86845a[bVar.ordinal()];
        if (i10 == 1) {
            o2.a aVarU1 = ((o2) t10).u1();
            zVar.J(aVarU1, u0Var);
            return (T) aVarU1.J1();
        }
        if (i10 == 2) {
            return (T) Integer.valueOf(zVar.A());
        }
        if (i10 != 3) {
            return (T) e1.O(zVar, bVar, true);
        }
        throw new RuntimeException("Groups are not allowed in maps.");
    }

    static <K, V> void l(CodedOutputStream output, b<K, V> metadata, K key, V value) throws IOException {
        e1.S(output, metadata.f86846a, 1, key);
        e1.S(output, metadata.f86848c, 2, value);
    }

    public int a(int fieldNumber, K key, V value) {
        int iX0 = CodedOutputStream.X0(fieldNumber);
        int iB = b(this.f86842a, key, value);
        return CodedOutputStream.Z0(iB) + iB + iX0;
    }

    public K c() {
        return this.f86843b;
    }

    b<K, V> d() {
        return this.f86842a;
    }

    public V e() {
        return this.f86844c;
    }

    public Map.Entry<K, V> g(u bytes, u0 extensionRegistry) throws IOException {
        return h(bytes.c0(), this.f86842a, extensionRegistry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j(i2<K, V> map, z input, u0 extensionRegistry) throws IOException {
        int iU = input.u(input.O());
        b<K, V> bVar = this.f86842a;
        Object objI = bVar.f86847b;
        Object objI2 = bVar.f86849d;
        while (true) {
            int iZ = input.Z();
            if (iZ == 0) {
                break;
            }
            if (iZ == (this.f86842a.f86846a.b() | 8)) {
                objI = i(input, extensionRegistry, this.f86842a.f86846a, objI);
            } else if (iZ == (this.f86842a.f86848c.b() | 16)) {
                objI2 = i(input, extensionRegistry, this.f86842a.f86848c, objI2);
            } else if (!input.h0(iZ)) {
                break;
            }
        }
        input.a(0);
        input.t(iU);
        map.put(objI, objI2);
    }

    public void k(CodedOutputStream output, int fieldNumber, K key, V value) throws IOException {
        output.g2(fieldNumber, 2);
        output.h2(b(this.f86842a, key, value));
        l(output, this.f86842a, key, value);
    }

    private h2(b<K, V> metadata, K key, V value) {
        this.f86842a = metadata;
        this.f86843b = key;
        this.f86844c = value;
    }
}