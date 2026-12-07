package okhttp3.internal.http;

import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.f0;
import okhttp3.g0;
import okhttp3.m;
import okhttp3.n;
import okhttp3.u;
import okhttp3.w;
import okhttp3.x;
import okio.b0;
import okio.m0;
import qd.l;

/* JADX INFO: compiled from: BridgeInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011¨\u0006\u0012"}, d2 = {"Lokhttp3/internal/http/a;", "Lokhttp3/w;", "Lokhttp3/n;", "cookieJar", "<init>", "(Lokhttp3/n;)V", "", "Lokhttp3/m;", "cookies", "", "b", "(Ljava/util/List;)Ljava/lang/String;", "Lokhttp3/w$a;", "chain", "Lokhttp3/f0;", "a", "(Lokhttp3/w$a;)Lokhttp3/f0;", "Lokhttp3/n;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBridgeInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BridgeInterceptor.kt\nokhttp3/internal/http/BridgeInterceptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,117:1\n1864#2,3:118\n*S KotlinDebug\n*F\n+ 1 BridgeInterceptor.kt\nokhttp3/internal/http/BridgeInterceptor\n*L\n111#1:118,3\n*E\n"})
public final class a implements w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final n f115068b;

    public a(@l n cookieJar) {
        Intrinsics.p(cookieJar, "cookieJar");
        this.f115068b = cookieJar;
    }

    private final String b(List<m> list) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.b0();
                throw null;
            }
            m mVar = (m) obj;
            if (i10 > 0) {
                sb2.append("; ");
            }
            sb2.append(mVar.s());
            sb2.append(org.objectweb.asm.signature.b.f117579d);
            sb2.append(mVar.z());
            i10 = i11;
        }
        String string = sb2.toString();
        Intrinsics.o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @Override // okhttp3.w
    @l
    public f0 a(@l w.a chain) throws IOException {
        g0 g0VarT;
        Intrinsics.p(chain, "chain");
        d0 d0VarZ = chain.z();
        d0VarZ.getClass();
        d0.a aVar = new d0.a(d0VarZ);
        e0 e0VarF = d0VarZ.f();
        if (e0VarF != null) {
            x xVarB = e0VarF.b();
            if (xVarB != null) {
                aVar.n("Content-Type", xVarB.toString());
            }
            long jA = e0VarF.a();
            if (jA != -1) {
                aVar.n("Content-Length", String.valueOf(jA));
                aVar.t("Transfer-Encoding");
            } else {
                aVar.n("Transfer-Encoding", "chunked");
                aVar.t("Content-Length");
            }
        }
        boolean z10 = false;
        if (d0VarZ.i("Host") == null) {
            aVar.n("Host", gc.f.g0(d0VarZ.q(), false, 1, null));
        }
        if (d0VarZ.i("Connection") == null) {
            aVar.n("Connection", "Keep-Alive");
        }
        if (d0VarZ.i("Accept-Encoding") == null && d0VarZ.i("Range") == null) {
            aVar.n("Accept-Encoding", "gzip");
            z10 = true;
        }
        this.f115068b.a(d0VarZ.q()).isEmpty();
        if (d0VarZ.i("User-Agent") == null) {
            aVar.n("User-Agent", "okhttp/4.12.0");
        }
        f0 f0VarC = chain.c(aVar.b());
        e.g(this.f115068b, d0VarZ.q(), f0VarC.L());
        f0.a aVar2 = new f0.a(f0VarC);
        aVar2.E(d0VarZ);
        if (z10 && StringsKt.c2("gzip", f0VarC.D("Content-Encoding", null), true) && e.c(f0VarC) && (g0VarT = f0VarC.t()) != null) {
            b0 b0Var = new b0(g0VarT.source());
            u.a aVarM = f0VarC.L().m();
            aVarM.l("Content-Encoding");
            aVarM.l("Content-Length");
            aVar2.w(aVarM.i());
            aVar2.b(new h(f0VarC.D("Content-Type", null), -1L, m0.e(b0Var)));
        }
        return aVar2.c();
    }
}