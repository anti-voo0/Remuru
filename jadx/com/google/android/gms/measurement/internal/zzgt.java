package com.google.android.gms.measurement.internal;

import androidx.annotation.n1;
import com.google.android.gms.common.internal.Preconditions;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
@n1
final class zzgt implements Runnable {
    private final URL zza;
    private final byte[] zzb;
    private final zzgo zzc;
    private final String zzd;
    private final Map<String, String> zze;
    private final /* synthetic */ zzgp zzf;

    public zzgt(zzgp zzgpVar, String str, URL url, byte[] bArr, Map<String, String> map, zzgo zzgoVar) {
        this.zzf = zzgpVar;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(url);
        Preconditions.checkNotNull(zzgoVar);
        this.zza = url;
        this.zzb = bArr;
        this.zzc = zzgoVar;
        this.zzd = str;
        this.zze = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0100 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v6 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws Throwable {
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        IOException iOException;
        Map<String, List<String>> map;
        OutputStream outputStream2;
        int i10;
        ?? r13;
        int i11;
        Map<String, List<String>> headerFields;
        this.zzf.zzr();
        OutputStream outputStream3 = null;
        try {
            URLConnection uRLConnectionZza = com.google.android.gms.internal.measurement.zzcv.zza().zza(this.zza, "client-measurement");
            if (!(uRLConnectionZza instanceof HttpURLConnection)) {
                throw new IOException("Failed to obtain HTTP connection");
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionZza;
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.setReadTimeout(61000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setDoInput(true);
            try {
                Map<String, String> map2 = this.zze;
                if (map2 != null) {
                    for (Map.Entry<String, String> entry : map2.entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                if (this.zzb != null) {
                    byte[] bArrZzb = this.zzf.g_().zzb(this.zzb);
                    this.zzf.zzj().zzp().zza("Uploading data. size", Integer.valueOf(bArrZzb.length));
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
                    httpURLConnection.setFixedLengthStreamingMode(bArrZzb.length);
                    httpURLConnection.connect();
                    outputStream = httpURLConnection.getOutputStream();
                    try {
                        outputStream.write(bArrZzb);
                        outputStream.close();
                    } catch (IOException e10) {
                        iOException = e10;
                        map = null;
                        i10 = 0;
                        outputStream3 = outputStream;
                        if (outputStream3 != null) {
                            try {
                                outputStream3.close();
                            } catch (IOException e11) {
                                this.zzf.zzj().zzg().zza("Error closing HTTP compressed POST connection output stream. appId", zzgi.zza(this.zzd), e11);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        this.zzf.zzl().zzb(new zzgr(this.zzd, this.zzc, i10, iOException, null, map, null));
                    } catch (Throwable th) {
                        th = th;
                        outputStream2 = null;
                        i11 = 0;
                        r13 = outputStream2;
                        Throwable th2 = th;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e12) {
                                this.zzf.zzj().zzg().zza("Error closing HTTP compressed POST connection output stream. appId", zzgi.zza(this.zzd), e12);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        this.zzf.zzl().zzb(new zzgr(this.zzd, this.zzc, i11, null, null, r13, null));
                        throw th2;
                    }
                }
                int responseCode = httpURLConnection.getResponseCode();
                try {
                    headerFields = httpURLConnection.getHeaderFields();
                } catch (IOException e13) {
                    e = e13;
                    map = null;
                    i10 = responseCode;
                } catch (Throwable th3) {
                    th = th3;
                    outputStream = null;
                    r13 = 0;
                    i11 = responseCode;
                }
                try {
                    byte[] bArrZza = zzgp.zza(this.zzf, httpURLConnection);
                    httpURLConnection.disconnect();
                    this.zzf.zzl().zzb(new zzgr(this.zzd, this.zzc, responseCode, null, bArrZza, headerFields, null));
                } catch (IOException e14) {
                    e = e14;
                    i10 = responseCode;
                    map = headerFields;
                    iOException = e;
                    if (outputStream3 != null) {
                    }
                    if (httpURLConnection != null) {
                    }
                    this.zzf.zzl().zzb(new zzgr(this.zzd, this.zzc, i10, iOException, null, map, null));
                } catch (Throwable th4) {
                    th = th4;
                    outputStream = null;
                    i11 = responseCode;
                    r13 = headerFields;
                    Throwable th22 = th;
                    if (outputStream != null) {
                    }
                    if (httpURLConnection != null) {
                    }
                    this.zzf.zzl().zzb(new zzgr(this.zzd, this.zzc, i11, null, null, r13, null));
                    throw th22;
                }
            } catch (IOException e15) {
                iOException = e15;
                map = null;
                i10 = 0;
                if (outputStream3 != null) {
                }
                if (httpURLConnection != null) {
                }
                this.zzf.zzl().zzb(new zzgr(this.zzd, this.zzc, i10, iOException, null, map, null));
            } catch (Throwable th5) {
                th = th5;
                outputStream = null;
                outputStream2 = outputStream;
                i11 = 0;
                r13 = outputStream2;
                Throwable th222 = th;
                if (outputStream != null) {
                }
                if (httpURLConnection != null) {
                }
                this.zzf.zzl().zzb(new zzgr(this.zzd, this.zzc, i11, null, null, r13, null));
                throw th222;
            }
        } catch (IOException e16) {
            iOException = e16;
            httpURLConnection = null;
            map = null;
        } catch (Throwable th6) {
            th = th6;
            httpURLConnection = null;
            outputStream = null;
        }
    }
}