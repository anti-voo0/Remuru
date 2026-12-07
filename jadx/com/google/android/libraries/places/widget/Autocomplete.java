package com.google.android.libraries.places.widget;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.util.TypedValue;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.q0;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.internal.zzmx;
import com.google.android.libraries.places.internal.zznl;
import com.google.android.libraries.places.internal.zznm;
import com.google.android.libraries.places.internal.zznp;
import com.google.android.libraries.places.internal.zzon;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class Autocomplete {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @Deprecated
    public static class IntentBuilder {
        private final zznl zza;

        public IntentBuilder(zznm zznmVar) {
            this.zza = zznmVar.zzr();
        }

        @RecentlyNonNull
        public Intent build(@RecentlyNonNull Context context) throws Throwable {
            try {
                Intent intent = new Intent(context, (Class<?>) AutocompleteActivity.class);
                zznl zznlVar = this.zza;
                Resources.Theme theme = context.getTheme();
                TypedValue typedValue = new TypedValue();
                if (theme.resolveAttribute(R.attr.colorPrimary, typedValue, true)) {
                    zznlVar.zzl(typedValue.data);
                }
                TypedValue typedValue2 = new TypedValue();
                if (theme.resolveAttribute(R.attr.colorPrimaryDark, typedValue2, true)) {
                    zznlVar.zzm(typedValue2.data);
                }
                intent.putExtra("places/AutocompleteOptions", zznlVar.zzr());
                return intent;
            } catch (Error e10) {
                e = e10;
                zzmx.zzb(e);
                throw e;
            } catch (RuntimeException e11) {
                e = e11;
                zzmx.zzb(e);
                throw e;
            }
        }

        @RecentlyNonNull
        public IntentBuilder setCountries(@RecentlyNonNull List<String> list) {
            this.zza.zzj(list);
            return this;
        }

        @RecentlyNonNull
        public IntentBuilder setHint(@q0 String str) {
            this.zza.zzg(str);
            return this;
        }

        @RecentlyNonNull
        public IntentBuilder setInitialQuery(@q0 String str) {
            this.zza.zzf(str);
            return this;
        }

        @RecentlyNonNull
        public IntentBuilder setLocationBias(@q0 LocationBias locationBias) {
            this.zza.zzh(locationBias);
            return this;
        }

        @RecentlyNonNull
        public IntentBuilder setLocationRestriction(@q0 LocationRestriction locationRestriction) {
            this.zza.zzi(locationRestriction);
            return this;
        }

        @RecentlyNonNull
        public IntentBuilder setRegionCode(@q0 String str) {
            this.zza.zzn(str);
            return this;
        }

        @RecentlyNonNull
        public IntentBuilder setTypesFilter(@RecentlyNonNull List<String> list) {
            this.zza.zzk(list);
            return this;
        }

        public IntentBuilder(@RecentlyNonNull AutocompleteActivityMode autocompleteActivityMode, @RecentlyNonNull List<Place.Field> list) {
            this.zza = zznm.zzs(autocompleteActivityMode, list, zzon.INTENT);
        }
    }

    private Autocomplete() {
    }

    @RecentlyNonNull
    public static Place getPlaceFromIntent(@RecentlyNonNull Intent intent) {
        return zznp.zza(intent);
    }

    @RecentlyNonNull
    public static Status getStatusFromIntent(@RecentlyNonNull Intent intent) {
        return zznp.zzb(intent);
    }
}