package com.google.android.libraries.places.internal;

import android.location.Location;
import androidx.annotation.q0;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.RectangularBounds;
import com.google.common.base.a0;
import com.google.common.collect.k6;
import com.google.common.collect.m6;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzlr {
    private static final m6 zza;

    static {
        m6.b bVar = new m6.b();
        bVar.i(zzfl.NONE, "NONE");
        bVar.i(zzfl.PSK, "WPA_PSK");
        bVar.i(zzfl.EAP, "WPA_EAP");
        bVar.i(zzfl.OTHER, "SECURED_NONE");
        zza = bVar.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String zza(k6 k6Var, int i10) {
        StringBuilder sb2 = new StringBuilder();
        int size = k6Var.size();
        for (int i11 = 0; i11 < size; i11++) {
            zzfm zzfmVar = (zzfm) k6Var.get(i11);
            int length = sb2.length();
            m6.b bVar = new m6.b();
            bVar.i("mac", zzfmVar.zza());
            bVar.i("strength_dbm", Integer.valueOf(zzfmVar.zzb()));
            bVar.i("wifi_auth_type", zza.get(zzfmVar.zzc()));
            bVar.i("is_connected", Boolean.valueOf(zzfmVar.zzd()));
            bVar.i("frequency_mhz", Integer.valueOf(zzfmVar.zze()));
            String strValueOf = String.valueOf(a0.p(",").u("=").i(bVar.d()));
            int length2 = sb2.length();
            String strConcat = (length > 0 ? "|" : "").concat(strValueOf);
            if (strConcat.length() + length2 > 4000) {
                break;
            }
            sb2.append(strConcat);
        }
        return sb2.toString();
    }

    @q0
    public static String zzb(@q0 Location location) {
        if (location == null) {
            return null;
        }
        return zzf(location.getLatitude(), location.getLongitude());
    }

    @q0
    public static String zzc(@q0 LatLng latLng) {
        if (latLng == null) {
            return null;
        }
        return zzf(latLng.latitude, latLng.longitude);
    }

    @q0
    public static String zzd(@q0 LocationBias locationBias) {
        if (locationBias == null) {
            return null;
        }
        if (locationBias instanceof RectangularBounds) {
            return zzg((RectangularBounds) locationBias);
        }
        throw new AssertionError("Unknown LocationBias type.");
    }

    @q0
    public static String zze(@q0 LocationRestriction locationRestriction) {
        if (locationRestriction == null) {
            return null;
        }
        if (locationRestriction instanceof RectangularBounds) {
            return zzg((RectangularBounds) locationRestriction);
        }
        throw new AssertionError("Unknown LocationRestriction type.");
    }

    private static String zzf(double d10, double d11) {
        return String.format(Locale.US, "%.15f,%.15f", Double.valueOf(d10), Double.valueOf(d11));
    }

    private static String zzg(RectangularBounds rectangularBounds) {
        LatLng southwest = rectangularBounds.getSouthwest();
        double d10 = southwest.latitude;
        double d11 = southwest.longitude;
        LatLng northeast = rectangularBounds.getNortheast();
        return String.format(Locale.US, "rectangle:%.15f,%.15f|%.15f,%.15f", Double.valueOf(d10), Double.valueOf(d11), Double.valueOf(northeast.latitude), Double.valueOf(northeast.longitude));
    }
}