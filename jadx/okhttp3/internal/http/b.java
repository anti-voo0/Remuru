package okhttp3.internal.http;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.f0;
import okhttp3.g0;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.w;
import okio.m;
import okio.m0;
import okio.v0;
import qd.l;

/* JADX INFO: compiled from: CallServerInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000f¨\u0006\u0010"}, d2 = {"Lokhttp3/internal/http/b;", "Lokhttp3/w;", "", "forWebSocket", "<init>", "(Z)V", "", "code", "b", "(I)Z", "Lokhttp3/w$a;", "chain", "Lokhttp3/f0;", "a", "(Lokhttp3/w$a;)Lokhttp3/f0;", "Z", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b implements w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f115069b;

    public b(boolean z10) {
        this.f115069b = z10;
    }

    private final boolean b(int i10) {
        if (i10 == 100) {
            return true;
        }
        return 102 <= i10 && i10 < 200;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x018c  */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object, okhttp3.f0$a] */
    /* JADX WARN: Type inference failed for: r10v5, types: [okhttp3.f0$a] */
    @Override // okhttp3.w
    @l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public f0 a(@l w.a chain) throws Throwable {
        f0.a aVarR;
        boolean z10;
        ?? r10;
        ?? R;
        f0 f0VarC;
        f0.a aVar;
        Intrinsics.p(chain, "chain");
        g gVar = (g) chain;
        okhttp3.internal.connection.c cVarL = gVar.l();
        Intrinsics.m(cVarL);
        d0 d0VarN = gVar.n();
        e0 e0VarF = d0VarN.f();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            cVarL.x(d0VarN);
            ?? B = f.b(d0VarN.m());
            try {
                if (B == 0 || e0VarF == null) {
                    cVarL.p();
                    B = 0;
                    z10 = true;
                } else {
                    if (StringsKt.c2("100-continue", d0VarN.i("Expect"), true)) {
                        cVarL.f();
                        aVarR = cVarL.r(true);
                        try {
                            cVarL.t();
                            z10 = false;
                            aVar = aVarR;
                        } catch (IOException e10) {
                            e = e10;
                            z10 = true;
                            r10 = aVarR;
                            if (!(e instanceof ConnectionShutdownException)) {
                            }
                        }
                    } else {
                        aVar = null;
                        z10 = true;
                    }
                    if (aVar == null) {
                        m mVarD = m0.d(cVarL.c(d0VarN, false));
                        e0VarF.r(mVarD);
                        ((v0) mVarD).close();
                        B = aVar;
                    } else {
                        cVarL.p();
                        B = aVar;
                        if (!cVarL.h().z()) {
                            cVarL.o();
                            B = aVar;
                        }
                    }
                }
                cVarL.e();
                e = null;
                R = B;
            } catch (IOException e11) {
                e = e11;
                r10 = B;
                if (!(e instanceof ConnectionShutdownException)) {
                    throw e;
                }
                R = r10;
                if (!cVarL.k()) {
                    throw e;
                }
            }
        } catch (IOException e12) {
            e = e12;
            aVarR = null;
        }
        if (R == 0) {
            try {
                R = cVarL.r(false);
                Intrinsics.m(R);
                if (z10) {
                    cVarL.t();
                    z10 = false;
                }
            } catch (IOException e13) {
                if (e == null) {
                    throw e13;
                }
                ExceptionsKt.a(e, e13);
                throw e;
            }
        }
        f0 f0VarC2 = R.E(d0VarN).u(cVarL.h().b()).F(jCurrentTimeMillis).C(System.currentTimeMillis()).c();
        int iY = f0VarC2.y();
        if (b(iY)) {
            f0.a aVarR2 = cVarL.r(false);
            Intrinsics.m(aVarR2);
            if (z10) {
                cVarL.t();
            }
            f0VarC2 = aVarR2.E(d0VarN).u(cVarL.h().b()).F(jCurrentTimeMillis).C(System.currentTimeMillis()).c();
            iY = f0VarC2.y();
        }
        cVarL.s(f0VarC2);
        if (this.f115069b && iY == 101) {
            f0.a aVar2 = new f0.a(f0VarC2);
            aVar2.b(gc.f.f98156c);
            f0VarC = aVar2.c();
        } else {
            f0.a aVar3 = new f0.a(f0VarC2);
            aVar3.b(cVarL.q(f0VarC2));
            f0VarC = aVar3.c();
        }
        if (StringsKt.c2("close", f0VarC.a0().i("Connection"), true) || StringsKt.c2("close", f0VarC.D("Connection", null), true)) {
            cVarL.o();
        }
        if (iY == 204 || iY == 205) {
            g0 g0VarT = f0VarC.t();
            if ((g0VarT != null ? g0VarT.g() : -1L) > 0) {
                StringBuilder sb2 = new StringBuilder("HTTP ");
                sb2.append(iY);
                sb2.append(" had non-zero Content-Length: ");
                g0 g0VarT2 = f0VarC.t();
                sb2.append(g0VarT2 != null ? Long.valueOf(g0VarT2.g()) : null);
                throw new ProtocolException(sb2.toString());
            }
        }
        return f0VarC;
    }
}