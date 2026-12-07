package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import com.google.common.base.e0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzip {
    private static volatile e0<Boolean> zza = e0.a();
    private static final Object zzb = new Object();

    private static boolean zza(Context context) {
        return (context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0;
    }

    public static boolean zza(Context context, Uri uri) {
        boolean z10 = false;
        if (!"com.google.android.gms.phenotype".equals(uri.getAuthority())) {
            return false;
        }
        if (zza.e()) {
            return zza.d().booleanValue();
        }
        synchronized (zzb) {
            try {
                if (zza.e()) {
                    return zza.d().booleanValue();
                }
                if (!"com.google.android.gms".equals(context.getPackageName())) {
                    ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", Build.VERSION.SDK_INT < 29 ? 0 : 268435456);
                    if (providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                    }
                    zza = e0.f(Boolean.valueOf(z10));
                    return zza.d().booleanValue();
                }
                if (zza(context)) {
                    z10 = true;
                }
                zza = e0.f(Boolean.valueOf(z10));
                return zza.d().booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}