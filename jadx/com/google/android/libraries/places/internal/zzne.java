package com.google.android.libraries.places.internal;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.h1;
import androidx.annotation.j0;
import androidx.annotation.q0;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.widget.internal.autocomplete.ui.BaseAutocompleteImplFragment;
import com.google.android.libraries.places.widget.model.AutocompleteUiCustomization;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class zzne extends AppCompatActivity {

    @q0
    public BaseAutocompleteImplFragment zza;

    @j0
    private int zzb;

    @h1
    private int zzc;

    public zzne() {
        super(R.layout.autocomplete_activity);
        this.zzc = R.style.PlacesMaterialTheme;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onCreate(@q0 Bundle bundle) throws Throwable {
        Integer numTheme;
        try {
            com.google.common.base.j0.h0(Places.isInitialized(), "Places must be initialized.");
            com.google.common.base.j0.h0(getCallingActivity() != null, "Cannot find caller. startActivityForResult should be used.");
            zznm zznmVarZzd = zznp.zzd(getIntent());
            AutocompleteUiCustomization autocompleteUiCustomizationZzo = zznmVarZzd.zzo();
            if (autocompleteUiCustomizationZzo != null && (numTheme = autocompleteUiCustomizationZzo.theme()) != null) {
                this.zzc = numTheme.intValue();
            }
            this.zzb = R.layout.autocomplete_fullscreen;
            setTheme(this.zzc);
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            int i10 = this.zzb;
            zzpo zzpoVarZza = zzpn.zza();
            zzpoVarZza.zzc(this);
            zzpoVarZza.zzb(zznmVarZzd.zza() == zzos.JWT_AND_ONE_PLATFORM ? zzmu.PLACES_UI_KIT : zzmu.ONE_PLATFORM_AUTOCOMPLETE_WIDGET);
            supportFragmentManager.Y1(new com.google.android.libraries.places.widget.internal.autocomplete.ui.zzab(i10, zzpoVarZza.zza(), zznmVarZzd, this.zzc));
            super.onCreate(bundle);
            BaseAutocompleteImplFragment baseAutocompleteImplFragment = (BaseAutocompleteImplFragment) getSupportFragmentManager().v0(R.id.autocomplete_content);
            this.zza = baseAutocompleteImplFragment;
            com.google.common.base.j0.g0(baseAutocompleteImplFragment != null);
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

    public final void zza(int i10, @q0 Place place, Status status) throws Throwable {
        try {
            Intent intent = new Intent();
            if (place != null) {
                intent.putExtra("places/selected_place", place);
            }
            intent.putExtra("places/status", status);
            setResult(i10, intent);
            BaseAutocompleteImplFragment baseAutocompleteImplFragment = this.zza;
            if (baseAutocompleteImplFragment != null) {
                baseAutocompleteImplFragment.zza();
            }
            finish();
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

    public final void zzb(int i10, @q0 AutocompletePrediction autocompletePrediction, @q0 AutocompleteSessionToken autocompleteSessionToken, Status status) throws Throwable {
        try {
            Intent intent = new Intent();
            if (autocompletePrediction != null && autocompleteSessionToken != null) {
                intent.putExtra("places/selected_prediction", autocompletePrediction);
                intent.putExtra("places/session_token", autocompleteSessionToken);
            }
            intent.putExtra("places/status", status);
            setResult(i10, intent);
            BaseAutocompleteImplFragment baseAutocompleteImplFragment = this.zza;
            if (baseAutocompleteImplFragment != null) {
                baseAutocompleteImplFragment.zza();
            }
            finish();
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

    public final void zzc(int i10, Status status) {
        try {
            Intent intent = new Intent();
            intent.putExtra("places/status", status);
            setResult(i10, intent);
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }
}