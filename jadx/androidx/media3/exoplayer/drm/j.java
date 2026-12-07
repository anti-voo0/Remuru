package androidx.media3.exoplayer.drm;

import android.net.Uri;
import androidx.media3.common.util.h1;
import androidx.media3.common.z0;
import androidx.media3.datasource.o;
import androidx.media3.datasource.z;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import com.google.common.collect.mb;
import java.util.Map;

/* JADX INFO: compiled from: DefaultDrmSessionManagerProvider.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class j implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f51704a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private z0.f f51705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private r f51706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private o.a f51707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    private String f51708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.exoplayer.upstream.m f51709f;

    private r b(z0.f fVar) {
        o.a aVar = this.f51707d;
        o.a aVar2 = aVar;
        if (aVar == null) {
            z.b bVar = new z.b();
            bVar.l(this.f51708e);
            aVar2 = bVar;
        }
        Uri uri = fVar.f49397c;
        m0 m0Var = new m0(uri == null ? null : uri.toString(), fVar.f49402h, aVar2);
        mb it = fVar.f49399e.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            m0Var.e((String) entry.getKey(), (String) entry.getValue());
        }
        DefaultDrmSessionManager.b bVar2 = new DefaultDrmSessionManager.b();
        bVar2.h(fVar.f49395a, l0.f51716k);
        bVar2.d(fVar.f49400f);
        bVar2.e(fVar.f49401g);
        bVar2.g(com.google.common.primitives.l.E(fVar.f49404j));
        androidx.media3.exoplayer.upstream.m mVar = this.f51709f;
        if (mVar != null) {
            bVar2.c(mVar);
        }
        DefaultDrmSessionManager defaultDrmSessionManagerA = bVar2.a(m0Var);
        defaultDrmSessionManagerA.E(0, fVar.d());
        return defaultDrmSessionManagerA;
    }

    @Override // androidx.media3.exoplayer.drm.t
    public r a(z0 z0Var) {
        r rVar;
        z0Var.f49337b.getClass();
        z0.f fVar = z0Var.f49337b.f49440c;
        if (fVar == null) {
            return r.f51755a;
        }
        synchronized (this.f51704a) {
            try {
                if (!fVar.equals(this.f51705b)) {
                    this.f51705b = fVar;
                    this.f51706c = b(fVar);
                }
                rVar = this.f51706c;
                rVar.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
        return rVar;
    }

    public void c(@androidx.annotation.q0 o.a aVar) {
        this.f51707d = aVar;
    }

    public void d(androidx.media3.exoplayer.upstream.m mVar) {
        this.f51709f = mVar;
    }

    @Deprecated
    public void e(@androidx.annotation.q0 String str) {
        this.f51708e = str;
    }
}