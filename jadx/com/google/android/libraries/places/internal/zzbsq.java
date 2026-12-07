package com.google.android.libraries.places.internal;

import androidx.fragment.app.v0;
import com.google.common.base.j0;
import com.google.common.base.o0;
import com.google.common.base.r0;
import com.google.common.base.s0;
import com.google.common.util.concurrent.y2;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbsq {
    public static final zzblw zza;
    public static final zzblw zzb;
    public static final zzblw zzc;
    public static final zzblw zzd;
    public static final zzblw zze;
    static final zzblw zzf;
    public static final zzblw zzg;
    public static final zzblw zzh;
    public static final zzblw zzi;
    public static final long zzj;
    public static final zzbmy zzk;
    public static final zzbin zzl;
    public static final zzbzo zzm;
    public static final zzbzo zzn;
    public static final s0 zzo;
    private static final Logger zzp = Logger.getLogger(zzbsq.class.getName());
    private static final Set zzq = Collections.unmodifiableSet(EnumSet.of(zzbnd.OK, zzbnd.INVALID_ARGUMENT, zzbnd.NOT_FOUND, zzbnd.ALREADY_EXISTS, zzbnd.FAILED_PRECONDITION, zzbnd.ABORTED, zzbnd.OUT_OF_RANGE, zzbnd.DATA_LOSS));
    private static final zzbja zzr;

    static {
        Charset.forName("US-ASCII");
        zza = zzblw.zzc("grpc-timeout", new zzbsp());
        zzblv zzblvVar = zzbma.zza;
        zzb = zzblw.zzc("grpc-encoding", zzblvVar);
        byte[] bArr = null;
        zzc = zzbks.zza("grpc-accept-encoding", new zzbsn(bArr));
        zzd = zzblw.zzc("content-encoding", zzblvVar);
        zze = zzbks.zza("accept-encoding", new zzbsn(bArr));
        zzf = zzblw.zzc("content-length", zzblvVar);
        zzg = zzblw.zzc("content-type", zzblvVar);
        zzh = zzblw.zzc("te", zzblvVar);
        zzi = zzblw.zzc("user-agent", zzblvVar);
        o0.h(StringUtil.COMMA).q();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        zzj = timeUnit.toNanos(20L);
        TimeUnit.HOURS.toNanos(2L);
        timeUnit.toNanos(20L);
        zzk = new zzbxe();
        zzl = zzbin.zza("io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER");
        zzr = new zzbsj();
        zzm = new zzbsk();
        zzn = new zzbsl();
        zzo = new zzbsm();
    }

    private zzbsq() {
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzbng zza(int i10) {
        zzbnd zzbndVar;
        if ((i10 < 100 || i10 >= 200) && i10 != 400) {
            if (i10 == 401) {
                zzbndVar = zzbnd.UNAUTHENTICATED;
            } else if (i10 == 403) {
                zzbndVar = zzbnd.PERMISSION_DENIED;
            } else if (i10 == 404) {
                zzbndVar = zzbnd.UNIMPLEMENTED;
            } else if (i10 == 429) {
                zzbndVar = zzbnd.UNAVAILABLE;
            } else if (i10 != 431) {
                switch (i10) {
                    case 502:
                    case 503:
                    case 504:
                        break;
                    default:
                        zzbndVar = zzbnd.UNKNOWN;
                        break;
                }
            } else {
                zzbndVar = zzbnd.INTERNAL;
            }
        }
        zzbng zzbngVarZzb = zzbndVar.zzb();
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 17);
        sb2.append("HTTP status code ");
        sb2.append(i10);
        return zzbngVarZzb.zze(sb2.toString());
    }

    public static URI zzb(String str) {
        String str2;
        j0.F(str, "authority");
        try {
            str2 = str;
            try {
                return new URI(null, str2, null, null, null);
            } catch (URISyntaxException e10) {
                e = e10;
                throw new IllegalArgumentException("Invalid authority: ".concat(str2), e);
            }
        } catch (URISyntaxException e11) {
            e = e11;
            str2 = str;
        }
    }

    public static String zzc(String str, int i10) {
        String str2;
        try {
            str2 = str;
            try {
                return new URI(null, null, str2, 443, null, null, null).getAuthority();
            } catch (URISyntaxException e10) {
                e = e10;
                throw new IllegalArgumentException(v0.a(new StringBuilder(str2.length() + 26), "Invalid host or port: ", str2, " 443"), e);
            }
        } catch (URISyntaxException e11) {
            e = e11;
            str2 = str;
        }
    }

    public static ThreadFactory zzd(String str, boolean z10) {
        y2 y2Var = new y2();
        y2Var.e(true);
        y2Var.f(str);
        return y2Var.b();
    }

    @h
    static zzbpf zze(zzble zzbleVar, boolean z10) {
        zzbli zzbliVarZze = zzbleVar.zze();
        zzbpf zzbpfVarZza = zzbliVarZze != null ? ((zzbzx) zzbliVarZze.zze()).zza() : null;
        if (zzbpfVarZza != null) {
            return zzbpfVarZza;
        }
        if (!zzbleVar.zzf().zzj()) {
            if (zzbleVar.zzg()) {
                return new zzbsa(zzi(zzbleVar.zzf()), zzbpd.DROPPED);
            }
            if (!z10) {
                return new zzbsa(zzi(zzbleVar.zzf()), zzbpd.PROCESSED);
            }
        }
        return null;
    }

    public static zzbja[] zzf(zzbio zzbioVar, zzbma zzbmaVar, int i10, boolean z10) {
        List listZzg = zzbioVar.zzg();
        int size = listZzg.size();
        zzbja[] zzbjaVarArr = new zzbja[size + 1];
        zzbiy zzbiyVarZza = zzbiz.zza();
        zzbiyVarZza.zza(zzbioVar);
        zzbiyVarZza.zzb(i10);
        zzbiyVarZza.zzc(z10);
        zzbiz zzbizVarZzd = zzbiyVarZza.zzd();
        for (int i11 = 0; i11 < listZzg.size(); i11++) {
            zzbjaVarArr[i11] = ((zzbix) listZzg.get(i11)).zza(zzbizVarZzd, zzbmaVar);
        }
        zzbjaVarArr[size] = zzr;
        return zzbjaVarArr;
    }

    static void zzg(zzbzt zzbztVar) {
        while (true) {
            InputStream inputStreamZza = zzbztVar.zza();
            if (inputStreamZza == null) {
                return;
            } else {
                zzh(inputStreamZza);
            }
        }
    }

    public static void zzh(@h Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e10) {
            zzp.logp(Level.WARNING, "io.grpc.internal.GrpcUtil", "closeQuietly", "exception caught in closeQuietly", (Throwable) e10);
        }
    }

    public static zzbng zzi(zzbng zzbngVar) {
        j0.d(zzbngVar != null);
        if (!zzq.contains(zzbngVar.zzg())) {
            return zzbngVar;
        }
        zzbng zzbngVar2 = zzbng.zzh;
        String strValueOf = String.valueOf(zzbngVar.zzg());
        String strZzh = zzbngVar.zzh();
        return zzbngVar2.zze(androidx.fragment.app.c.a(new StringBuilder(strValueOf.length() + 47 + String.valueOf(strZzh).length()), "Inappropriate status code from control plane: ", strValueOf, " ", strZzh)).zzd(zzbngVar.zzi());
    }

    public static boolean zzj(String str, boolean z10) {
        String strTrim = System.getenv(str);
        if (strTrim == null) {
            strTrim = System.getProperty(str);
        }
        if (strTrim != null) {
            strTrim = strTrim.trim();
        }
        return z10 ? r0.d(strTrim) || Boolean.parseBoolean(strTrim) : !r0.d(strTrim) && Boolean.parseBoolean(strTrim);
    }
}