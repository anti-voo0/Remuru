package androidx.core.provider;

import android.util.Base64;
import androidx.annotation.c1;
import androidx.core.util.t;
import java.util.List;

/* JADX INFO: compiled from: FontRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f43293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f43294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f43295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<List<byte[]>> f43296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f43297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f43298f;

    public f(String str, String str2, String str3, List<List<byte[]>> list) {
        str.getClass();
        this.f43293a = str;
        str2.getClass();
        this.f43294b = str2;
        str3.getClass();
        this.f43295c = str3;
        list.getClass();
        this.f43296d = list;
        this.f43297e = 0;
        this.f43298f = a(str, str2, str3);
    }

    private String a(String str, String str2, String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    public List<List<byte[]>> b() {
        return this.f43296d;
    }

    @androidx.annotation.e
    public int c() {
        return this.f43297e;
    }

    @c1({c1.a.LIBRARY})
    String d() {
        return this.f43298f;
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public String e() {
        return this.f43298f;
    }

    public String f() {
        return this.f43293a;
    }

    public String g() {
        return this.f43294b;
    }

    public String h() {
        return this.f43295c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f43293a + ", mProviderPackage: " + this.f43294b + ", mQuery: " + this.f43295c + ", mCertificates:");
        for (int i10 = 0; i10 < this.f43296d.size(); i10++) {
            sb2.append(" [");
            List<byte[]> list = this.f43296d.get(i10);
            for (int i11 = 0; i11 < list.size(); i11++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString(list.get(i11), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
        }
        sb2.append("}");
        sb2.append("mCertificatesArray: " + this.f43297e);
        return sb2.toString();
    }

    public f(String str, String str2, String str3, @androidx.annotation.e int i10) {
        str.getClass();
        this.f43293a = str;
        str2.getClass();
        this.f43294b = str2;
        str3.getClass();
        this.f43295c = str3;
        this.f43296d = null;
        t.a(i10 != 0);
        this.f43297e = i10;
        this.f43298f = a(str, str2, str3);
    }
}