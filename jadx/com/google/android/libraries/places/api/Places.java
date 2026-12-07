package com.google.android.libraries.places.api;

import android.content.Context;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.q0;
import com.google.android.libraries.places.api.auth.PlacesAppCheckTokenProvider;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.google.android.libraries.places.internal.zzem;
import com.google.android.libraries.places.internal.zzma;
import com.google.android.libraries.places.internal.zzmi;
import com.google.android.libraries.places.internal.zzmj;
import com.google.android.libraries.places.internal.zzml;
import com.google.android.libraries.places.internal.zzmv;
import com.google.android.libraries.places.internal.zzmx;
import com.google.common.base.j0;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class Places {
    private static final zzml zza = new zzml();

    @q0
    private static volatile zzmj zzb;

    private Places() {
    }

    public static void addInternalUsageAttributionId(@RecentlyNonNull String str) {
        zzem.zza(str);
    }

    @RecentlyNonNull
    public static synchronized PlacesClient createClient(@RecentlyNonNull Context context) {
        try {
            j0.F(context, "Context must not be null.");
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
        return zzb(context, zzmv.zzd(context).zze());
    }

    public static synchronized void deinitialize() {
        zza.zze();
    }

    @Deprecated
    public static void initialize(@RecentlyNonNull Context context, @RecentlyNonNull String str) {
        try {
            zza(context, str, null, false);
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    public static void initializeWithNewPlacesApiEnabled(@RecentlyNonNull Context context, @RecentlyNonNull String str) {
        try {
            zza(context, str, null, true);
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    public static synchronized boolean isInitialized() {
        try {
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
        return zza.zzc();
    }

    public static void setPlacesAppCheckTokenProvider(@RecentlyNonNull PlacesAppCheckTokenProvider placesAppCheckTokenProvider) {
        zza.zzd(placesAppCheckTokenProvider);
    }

    public static synchronized void zza(@RecentlyNonNull Context context, @RecentlyNonNull String str, @q0 Locale locale, boolean z10) {
        try {
            j0.F(context, "Application context must not be null.");
            j0.F(str, "API Key must not be null.");
            j0.e(!str.isEmpty(), "API Key must not be empty.");
            zzmx.zza(context.getApplicationContext());
            if (z10) {
                zza.zzb(str, locale);
            } else {
                zza.zza(str, locale);
            }
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    public static synchronized PlacesClient zzb(Context context, zzmv zzmvVar) {
        zzmi zzmiVarZza;
        try {
            j0.F(context, "Context must not be null.");
            j0.F(zzmvVar, "ClientProfile must not be null.");
            j0.h0(isInitialized(), "Places must be initialized first.");
            zzmiVarZza = zzma.zza();
            zzmiVarZza.zzd(context);
            zzmiVarZza.zzc(zza);
            zzmiVarZza.zzb(zzmvVar);
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
        return zzmiVarZza.zza().zzc();
    }

    public static synchronized zzml zzc() {
        return zza;
    }

    @Deprecated
    public static void initialize(@RecentlyNonNull Context context, @RecentlyNonNull String str, @q0 Locale locale) {
        try {
            zza(context, str, locale, false);
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    public static void initializeWithNewPlacesApiEnabled(@RecentlyNonNull Context context, @RecentlyNonNull String str, @q0 Locale locale) {
        try {
            zza(context, str, locale, true);
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }
}