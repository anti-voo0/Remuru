package androidx.media3.exoplayer.drm;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.os.Build;
import android.os.SystemClock;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.datasource.k1;
import androidx.media3.datasource.v;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.p0;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DrmUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f51767a = 5;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f51768b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f51769c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f51770d = 3;

    /* JADX INFO: compiled from: DrmUtil.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    private u() {
    }

    public static p0.b a(androidx.media3.datasource.o oVar, String str, @androidx.annotation.q0 byte[] bArr, Map<String, String> map) throws Throwable {
        androidx.media3.datasource.v vVar;
        androidx.media3.datasource.t tVar;
        byte[] bArrU;
        k1 k1Var = new k1(oVar);
        v.b bVar = new v.b();
        bVar.k(str);
        bVar.f(map);
        bVar.e(2);
        bVar.d(bArr);
        bVar.c(1);
        androidx.media3.datasource.v vVarA = bVar.a();
        int i10 = 0;
        androidx.media3.datasource.v vVarA2 = vVarA;
        while (true) {
            try {
                androidx.media3.datasource.t tVar2 = new androidx.media3.datasource.t(k1Var, vVarA2);
                try {
                    bArrU = com.google.common.io.h.u(tVar2);
                } catch (HttpDataSource.InvalidResponseCodeException e10) {
                    e = e10;
                    tVar = tVar2;
                    vVar = vVarA;
                } catch (Throwable th) {
                    th = th;
                    tVar = tVar2;
                }
                try {
                    vVar = vVarA;
                    tVar = tVar2;
                    try {
                        androidx.media3.exoplayer.source.c0 c0Var = new androidx.media3.exoplayer.source.c0(-1L, vVar, k1Var.v(), k1Var.w(), SystemClock.elapsedRealtime(), 0L, bArrU.length);
                        p0.b.a aVar = new p0.b.a(bArrU);
                        aVar.d(c0Var);
                        p0.b bVarC = aVar.c();
                        r1.t(tVar);
                        return bVarC;
                    } catch (HttpDataSource.InvalidResponseCodeException e11) {
                        e = e11;
                        try {
                            String strC = c(e, i10);
                            if (strC == null) {
                                throw e;
                            }
                            i10++;
                            v.b bVarA = vVarA2.a();
                            bVarA.k(strC);
                            vVarA2 = bVarA.a();
                            try {
                                r1.t(tVar);
                                vVarA = vVar;
                            } catch (Exception e12) {
                                e = e12;
                                throw new MediaDrmCallbackException(vVar, k1Var.v(), k1Var.b(), k1Var.u(), e);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r1.t(tVar);
                            throw th;
                        }
                    }
                } catch (HttpDataSource.InvalidResponseCodeException e13) {
                    e = e13;
                    vVar = vVarA;
                    tVar = tVar2;
                } catch (Throwable th3) {
                    th = th3;
                    tVar = tVar2;
                    r1.t(tVar);
                    throw th;
                }
                vVarA = vVar;
            } catch (Exception e14) {
                e = e14;
                vVar = vVarA;
            }
        }
    }

    public static int b(Throwable th, int i10) {
        if (th instanceof MediaDrm.MediaDrmStateException) {
            return r1.y0(r1.z0(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        }
        if (th instanceof MediaDrmResetException) {
            return 6006;
        }
        if ((th instanceof NotProvisionedException) || d(th)) {
            return 6002;
        }
        if (th instanceof DeniedByServerException) {
            return 6007;
        }
        if (th instanceof UnsupportedDrmException) {
            return 6001;
        }
        if (th instanceof DefaultDrmSessionManager.MissingSchemeDataException) {
            return 6003;
        }
        if (th instanceof KeysExpiredException) {
            return 6008;
        }
        if (i10 == 1) {
            return 6006;
        }
        if (i10 == 2) {
            return 6004;
        }
        if (i10 == 3) {
            return 6002;
        }
        throw new IllegalArgumentException();
    }

    @androidx.annotation.q0
    private static String c(HttpDataSource.InvalidResponseCodeException invalidResponseCodeException, int i10) {
        Map map;
        List list;
        int i11 = invalidResponseCodeException.f49801h;
        if ((i11 != 307 && i11 != 308) || i10 >= 5 || (map = invalidResponseCodeException.f49803j) == null || (list = (List) map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return (String) list.get(0);
    }

    public static boolean d(@androidx.annotation.q0 Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(");
    }

    public static boolean e(@androidx.annotation.q0 Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(");
    }
}