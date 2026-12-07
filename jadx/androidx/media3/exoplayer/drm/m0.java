package androidx.media3.exoplayer.drm;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.util.h1;
import androidx.media3.datasource.o;
import androidx.media3.datasource.v;
import androidx.media3.exoplayer.drm.p0;
import androidx.media3.exoplayer.drm.x;
import com.google.common.collect.m6;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: HttpMediaDrmCallback.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class m0 implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o.a f51726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    private final String f51727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f51728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, String> f51729d;

    public m0(@androidx.annotation.q0 String str, o.a aVar) {
        this(str, false, aVar);
    }

    @Override // androidx.media3.exoplayer.drm.p0
    public p0.b a(UUID uuid, x.b bVar) throws MediaDrmCallbackException {
        String strB = bVar.b();
        if (this.f51728c || TextUtils.isEmpty(strB)) {
            strB = this.f51727b;
        }
        if (TextUtils.isEmpty(strB)) {
            v.b bVar2 = new v.b();
            Uri uri = Uri.EMPTY;
            bVar2.j(uri);
            throw new MediaDrmCallbackException(bVar2.a(), uri, m6.r(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = androidx.media3.common.z.f49311w2;
        map.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : androidx.media3.common.z.f49301u2.equals(uuid) ? "application/json" : "application/octet-stream");
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f51729d) {
            map.putAll(this.f51729d);
        }
        return u.a(this.f51726a.a(), strB, bVar.a(), map);
    }

    @Override // androidx.media3.exoplayer.drm.p0
    public p0.b b(UUID uuid, x.h hVar) throws MediaDrmCallbackException {
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArrE = com.google.common.primitives.b.e("{\"signedRequest\":\"".getBytes(charset), hVar.a(), "\"}".getBytes(charset));
        return u.a(this.f51726a.a(), hVar.b(), bArrE, m6.t("Content-Type", com.google.common.net.i.L0.toString(), "Content-Length", String.valueOf(bArrE.length)));
    }

    public void c() {
        synchronized (this.f51729d) {
            this.f51729d.clear();
        }
    }

    public void d(String str) {
        str.getClass();
        synchronized (this.f51729d) {
            this.f51729d.remove(str);
        }
    }

    public void e(String str, String str2) {
        str.getClass();
        str2.getClass();
        synchronized (this.f51729d) {
            this.f51729d.put(str, str2);
        }
    }

    public m0(@androidx.annotation.q0 String str, boolean z10, o.a aVar) {
        com.google.common.base.j0.d((z10 && TextUtils.isEmpty(str)) ? false : true);
        this.f51726a = aVar;
        this.f51727b = str;
        this.f51728c = z10;
        this.f51729d = new HashMap();
    }
}