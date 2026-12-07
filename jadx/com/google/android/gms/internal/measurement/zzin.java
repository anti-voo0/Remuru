package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import androidx.annotation.m1;
import androidx.collection.o3;
import com.google.common.base.e0;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzin {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
    public static class zza {
        private static volatile e0<zzil> zza;

        private zza() {
        }

        public static e0<zzil> zza(Context context) {
            e0<zzil> e0Var;
            e0<zzil> e0VarZza;
            e0<zzil> e0Var2 = zza;
            if (e0Var2 != null) {
                return e0Var2;
            }
            synchronized (zza.class) {
                try {
                    e0Var = zza;
                    if (e0Var == null) {
                        new zzin();
                        if (zzio.zza(Build.TYPE, Build.TAGS)) {
                            if (zzia.zza() && !context.isDeviceProtectedStorage()) {
                                context = context.createDeviceProtectedStorageContext();
                            }
                            e0VarZza = zzin.zza(context);
                        } else {
                            e0VarZza = e0.a();
                        }
                        e0Var = e0VarZza;
                        zza = e0Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return e0Var;
        }
    }

    private static zzil zza(Context context, File file) {
        BufferedReader bufferedReader;
        o3 o3Var;
        HashMap map;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            try {
                o3Var = new o3();
                map = new HashMap();
            } finally {
            }
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                String.valueOf(file);
                context.getPackageName();
                zzig zzigVar = new zzig(o3Var);
                bufferedReader.close();
                return zzigVar;
            }
            String[] strArrSplit = line.split(" ", 3);
            if (strArrSplit.length == 3) {
                String strZza = zza(strArrSplit[0]);
                String strDecode = Uri.decode(zza(strArrSplit[1]));
                String strDecode2 = (String) map.get(strArrSplit[2]);
                if (strDecode2 == null) {
                    String strZza2 = zza(strArrSplit[2]);
                    strDecode2 = Uri.decode(strZza2);
                    if (strDecode2.length() < 1024 || strDecode2 == strZza2) {
                        map.put(strZza2, strDecode2);
                    }
                }
                o3 o3Var2 = (o3) o3Var.get(strZza);
                if (o3Var2 == null) {
                    o3Var2 = new o3();
                    o3Var.put(strZza, o3Var2);
                }
                o3Var2.put(strDecode, strDecode2);
            }
            throw new RuntimeException(e10);
        }
    }

    private static e0<File> zzb(Context context) {
        try {
            File file = new File(context.getDir("phenotype_hermetic", 0), "overrides.txt");
            return file.exists() ? e0.f(file) : e0.a();
        } catch (RuntimeException unused) {
            return e0.a();
        }
    }

    @m1
    static e0<zzil> zza(Context context) {
        e0<zzil> e0VarA;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            StrictMode.allowThreadDiskWrites();
            e0<File> e0VarZzb = zzb(context);
            if (e0VarZzb.e()) {
                e0VarA = e0.f(zza(context, e0VarZzb.d()));
            } else {
                e0VarA = e0.a();
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return e0VarA;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }

    private static final String zza(String str) {
        return new String(str);
    }
}