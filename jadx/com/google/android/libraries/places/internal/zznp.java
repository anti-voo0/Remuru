package com.google.android.libraries.places.internal;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import androidx.annotation.g1;
import androidx.annotation.q0;
import androidx.core.os.g;
import androidx.core.os.p;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.model.Place;
import com.google.common.base.j0;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zznp {
    public static Place zza(Intent intent) {
        try {
            j0.F(intent, "Intent must not be null.");
            Place place = (Place) intent.getParcelableExtra("places/selected_place");
            j0.F(place, "Intent expected to contain a Place, but doesn't.");
            return place;
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    public static Status zzb(Intent intent) {
        try {
            j0.F(intent, "Intent must not be null.");
            Status status = (Status) intent.getParcelableExtra("places/status");
            j0.F(status, "Intent expected to contain a Status, but doesn't.");
            return status;
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    @q0
    public static Status zzc(Intent intent) {
        return (Status) intent.getParcelableExtra("places/status");
    }

    public static zznm zzd(Intent intent) {
        zznm zznmVar = (zznm) intent.getParcelableExtra("places/AutocompleteOptions");
        zznmVar.getClass();
        return zznmVar;
    }

    public static String zze(Context context, @g1 int i10) {
        Object objD = g.a(context.getResources().getConfiguration()).d(0);
        if (objD == null) {
            objD = Locale.getDefault();
        }
        Locale localeZzg = Places.isInitialized() ? Places.zzc().zzg() : objD;
        if (localeZzg.equals(objD)) {
            return context.getString(i10);
        }
        p pVarC = p.c(localeZzg.toLanguageTag());
        Configuration configuration = context.getResources().getConfiguration();
        g.b(configuration, pVarC);
        return context.createConfigurationContext(configuration).getString(i10);
    }
}