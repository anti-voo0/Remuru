package androidx.media3.exoplayer.dash;

import android.net.Uri;
import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.datasource.v;
import androidx.media3.exoplayer.upstream.p;
import androidx.media3.extractor.text.q;
import com.google.common.collect.m6;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DashUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class i {
    private i() {
    }

    @Deprecated
    public static v a(androidx.media3.exoplayer.dash.manifest.j jVar, androidx.media3.exoplayer.dash.manifest.i iVar, int i10) {
        return c(jVar, jVar.f51546d.get(0).f51488a, iVar, i10, m6.r());
    }

    @Deprecated
    public static v b(androidx.media3.exoplayer.dash.manifest.j jVar, String str, androidx.media3.exoplayer.dash.manifest.i iVar, int i10) {
        return c(jVar, str, iVar, i10, m6.r());
    }

    public static v c(androidx.media3.exoplayer.dash.manifest.j jVar, String str, androidx.media3.exoplayer.dash.manifest.i iVar, int i10, Map<String, String> map) {
        v.b bVar = new v.b();
        bVar.j(iVar.b(str));
        bVar.i(iVar.f51539a);
        bVar.h(iVar.f51540b);
        bVar.g(o(jVar, iVar));
        bVar.c(i10);
        bVar.f(map);
        return bVar.a();
    }

    @q0
    private static androidx.media3.exoplayer.dash.manifest.j d(androidx.media3.exoplayer.dash.manifest.g gVar, int i10) {
        int iA = gVar.a(i10);
        if (iA == -1) {
            return null;
        }
        List<androidx.media3.exoplayer.dash.manifest.j> list = gVar.f51531c.get(iA).f51481c;
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @q0
    public static androidx.media3.extractor.g e(androidx.media3.datasource.o oVar, int i10, androidx.media3.exoplayer.dash.manifest.j jVar) throws IOException {
        return f(oVar, i10, jVar, 0);
    }

    @q0
    public static androidx.media3.extractor.g f(androidx.media3.datasource.o oVar, int i10, androidx.media3.exoplayer.dash.manifest.j jVar, int i11) throws IOException {
        if (jVar.n() == null) {
            return null;
        }
        androidx.media3.exoplayer.source.chunk.g gVarN = n(i10, jVar.f51545c);
        try {
            i(gVarN, oVar, jVar, i11, true);
            androidx.media3.exoplayer.source.chunk.d dVar = (androidx.media3.exoplayer.source.chunk.d) gVarN;
            dVar.release();
            return dVar.c();
        } catch (Throwable th) {
            ((androidx.media3.exoplayer.source.chunk.d) gVarN).release();
            throw th;
        }
    }

    @q0
    public static m0 g(androidx.media3.datasource.o oVar, androidx.media3.exoplayer.dash.manifest.g gVar) throws IOException {
        int i10 = 2;
        androidx.media3.exoplayer.dash.manifest.j jVarD = d(gVar, 2);
        if (jVarD == null) {
            i10 = 1;
            jVarD = d(gVar, 1);
            if (jVarD == null) {
                return null;
            }
        }
        m0 m0Var = jVarD.f51545c;
        m0 m0VarM = m(oVar, i10, jVarD, 0);
        return m0VarM == null ? m0Var : m0VarM.m(m0Var);
    }

    private static void h(androidx.media3.datasource.o oVar, androidx.media3.exoplayer.dash.manifest.j jVar, int i10, androidx.media3.exoplayer.source.chunk.g gVar, androidx.media3.exoplayer.dash.manifest.i iVar) throws IOException {
        new androidx.media3.exoplayer.source.chunk.m(oVar, c(jVar, jVar.f51546d.get(i10).f51488a, iVar, 0, m6.r()), jVar.f51545c, 0, null, gVar).a();
    }

    private static void i(androidx.media3.exoplayer.source.chunk.g gVar, androidx.media3.datasource.o oVar, androidx.media3.exoplayer.dash.manifest.j jVar, int i10, boolean z10) throws IOException {
        androidx.media3.exoplayer.dash.manifest.i iVarN = jVar.n();
        iVarN.getClass();
        if (z10) {
            androidx.media3.exoplayer.dash.manifest.i iVarM = jVar.m();
            if (iVarM == null) {
                return;
            }
            androidx.media3.exoplayer.dash.manifest.i iVarA = iVarN.a(iVarM, jVar.f51546d.get(i10).f51488a);
            if (iVarA == null) {
                h(oVar, jVar, i10, gVar, iVarN);
                iVarN = iVarM;
            } else {
                iVarN = iVarA;
            }
        }
        h(oVar, jVar, i10, gVar, iVarN);
    }

    public static void j(androidx.media3.exoplayer.source.chunk.g gVar, androidx.media3.datasource.o oVar, androidx.media3.exoplayer.dash.manifest.j jVar, boolean z10) throws IOException {
        i(gVar, oVar, jVar, 0, z10);
    }

    public static androidx.media3.exoplayer.dash.manifest.c k(androidx.media3.datasource.o oVar, Uri uri) throws IOException {
        return (androidx.media3.exoplayer.dash.manifest.c) p.g(oVar, new androidx.media3.exoplayer.dash.manifest.d(), uri, 4);
    }

    @q0
    public static m0 l(androidx.media3.datasource.o oVar, int i10, androidx.media3.exoplayer.dash.manifest.j jVar) throws IOException {
        return m(oVar, i10, jVar, 0);
    }

    @q0
    public static m0 m(androidx.media3.datasource.o oVar, int i10, androidx.media3.exoplayer.dash.manifest.j jVar, int i11) throws IOException {
        if (jVar.n() == null) {
            return null;
        }
        androidx.media3.exoplayer.source.chunk.g gVarN = n(i10, jVar.f51545c);
        try {
            i(gVarN, oVar, jVar, i11, false);
            androidx.media3.exoplayer.source.chunk.d dVar = (androidx.media3.exoplayer.source.chunk.d) gVarN;
            dVar.release();
            m0[] m0VarArrE = dVar.e();
            m0VarArrE.getClass();
            return m0VarArrE[0];
        } catch (Throwable th) {
            ((androidx.media3.exoplayer.source.chunk.d) gVarN).release();
            throw th;
        }
    }

    private static androidx.media3.exoplayer.source.chunk.g n(int i10, m0 m0Var) {
        String str = m0Var.f48327o;
        return new androidx.media3.exoplayer.source.chunk.d((str == null || !(str.startsWith("video/webm") || str.startsWith("audio/webm"))) ? new androidx.media3.extractor.mp4.i(q.a.f56755a, 32) : new androidx.media3.extractor.mkv.f(q.a.f56755a, 2), i10, m0Var);
    }

    public static String o(androidx.media3.exoplayer.dash.manifest.j jVar, androidx.media3.exoplayer.dash.manifest.i iVar) {
        String strK = jVar.k();
        return strK != null ? strK : iVar.b(jVar.f51546d.get(0).f51488a).toString();
    }
}