package androidx.media3.datasource.cache;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: DefaultContentMetadata.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class n implements l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n f50023f = new n(Collections.EMPTY_MAP);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f50024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, byte[]> f50025e;

    public n() {
        this(Collections.EMPTY_MAP);
    }

    private static void f(HashMap<String, byte[]> map, Map<String, Object> map2) {
        for (Map.Entry<String, Object> entry : map2.entrySet()) {
            map.put(entry.getKey(), j(entry.getValue()));
        }
    }

    private static Map<String, byte[]> g(Map<String, byte[]> map, m mVar) {
        HashMap map2 = new HashMap(map);
        l(map2, mVar.c());
        f(map2, mVar.b());
        return map2;
    }

    private static byte[] j(Object obj) {
        if (obj instanceof Long) {
            return ByteBuffer.allocate(8).putLong(((Long) obj).longValue()).array();
        }
        if (obj instanceof String) {
            return ((String) obj).getBytes(StandardCharsets.UTF_8);
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        throw new IllegalArgumentException();
    }

    private static boolean k(Map<String, byte[]> map, Map<String, byte[]> map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<String, byte[]> entry : map.entrySet()) {
            if (!Arrays.equals(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    private static void l(HashMap<String, byte[]> map, List<String> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            map.remove(list.get(i10));
        }
    }

    @Override // androidx.media3.datasource.cache.l
    public final long a(String str, long j10) {
        byte[] bArr = this.f50025e.get(str);
        return bArr != null ? ByteBuffer.wrap(bArr).getLong() : j10;
    }

    @Override // androidx.media3.datasource.cache.l
    @q0
    public final String b(String str, @q0 String str2) {
        byte[] bArr = this.f50025e.get(str);
        return bArr != null ? new String(bArr, StandardCharsets.UTF_8) : str2;
    }

    @Override // androidx.media3.datasource.cache.l
    public final boolean contains(String str) {
        return this.f50025e.containsKey(str);
    }

    @Override // androidx.media3.datasource.cache.l
    @q0
    public final byte[] d(String str, @q0 byte[] bArr) {
        byte[] bArr2 = this.f50025e.get(str);
        return bArr2 != null ? Arrays.copyOf(bArr2, bArr2.length) : bArr;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        return k(this.f50025e, ((n) obj).f50025e);
    }

    public n h(m mVar) {
        Map<String, byte[]> mapG = g(this.f50025e, mVar);
        return k(this.f50025e, mapG) ? this : new n(mapG);
    }

    public int hashCode() {
        if (this.f50024d == 0) {
            int iHashCode = 0;
            for (Map.Entry<String, byte[]> entry : this.f50025e.entrySet()) {
                iHashCode += Arrays.hashCode(entry.getValue()) ^ entry.getKey().hashCode();
            }
            this.f50024d = iHashCode;
        }
        return this.f50024d;
    }

    public Set<Map.Entry<String, byte[]>> i() {
        return this.f50025e.entrySet();
    }

    public n(Map<String, byte[]> map) {
        this.f50025e = Collections.unmodifiableMap(map);
    }
}