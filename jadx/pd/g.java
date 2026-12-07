package pd;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: compiled from: HandshakedataImpl1.java */
/* JADX INFO: loaded from: classes7.dex */
public class g implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f118159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TreeMap<String, String> f118160b = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    @Override // pd.c
    public void a(String str, String str2) {
        this.f118160b.put(str, str2);
    }

    @Override // pd.c
    public void f(byte[] bArr) {
        this.f118159a = bArr;
    }

    @Override // pd.f
    public String g(String str) {
        String str2 = this.f118160b.get(str);
        return str2 == null ? "" : str2;
    }

    @Override // pd.f
    public byte[] getContent() {
        return this.f118159a;
    }

    @Override // pd.f
    public boolean i(String str) {
        return this.f118160b.containsKey(str);
    }

    @Override // pd.f
    public Iterator<String> j() {
        return Collections.unmodifiableSet(this.f118160b.keySet()).iterator();
    }
}