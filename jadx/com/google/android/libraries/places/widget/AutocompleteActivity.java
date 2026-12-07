package com.google.android.libraries.places.widget;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.h1;
import androidx.annotation.j0;
import androidx.annotation.q0;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.internal.zzmu;
import com.google.android.libraries.places.internal.zzmx;
import com.google.android.libraries.places.internal.zznm;
import com.google.android.libraries.places.internal.zznp;
import com.google.android.libraries.places.internal.zzpn;
import com.google.android.libraries.places.internal.zzpo;
import com.google.android.libraries.places.widget.internal.autocomplete.ui.AutocompleteImplFragment;
import com.google.android.libraries.places.widget.listener.PlaceSelectionListener;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class AutocompleteActivity extends AppCompatActivity implements PlaceSelectionListener {
    public static final int RESULT_ERROR = 2;

    @j0
    private int zza;

    @h1
    private int zzb;
    private boolean zzc;

    public AutocompleteActivity() {
        super(R.layout.places_autocomplete_activity);
        this.zzc = false;
    }

    private final void zzc(int i10, @q0 Place place, Status status) throws Throwable {
        try {
            Intent intent = new Intent();
            if (place != null) {
                intent.putExtra("places/selected_place", place);
            }
            intent.putExtra("places/status", status);
            setResult(i10, intent);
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

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onCreate(@q0 Bundle bundle) throws Throwable {
        try {
            com.google.common.base.j0.h0(Places.isInitialized(), "Places must be initialized.");
            com.google.common.base.j0.h0(getCallingActivity() != null, "Cannot find caller. startActivityForResult should be used.");
            zznm zznmVarZzd = zznp.zzd(getIntent());
            AutocompleteActivityMode autocompleteActivityMode = AutocompleteActivityMode.FULLSCREEN;
            int iOrdinal = zznmVarZzd.zzb().ordinal();
            if (iOrdinal == 0) {
                this.zza = R.layout.places_autocomplete_impl_fragment_fullscreen;
                this.zzb = R.style.PlacesAutocompleteFullscreen;
            } else if (iOrdinal == 1) {
                this.zza = R.layout.places_autocomplete_impl_fragment_overlay;
                this.zzb = R.style.PlacesAutocompleteOverlay;
            }
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            int i10 = this.zza;
            zzpo zzpoVarZza = zzpn.zza();
            zzpoVarZza.zzc(this);
            zzpoVarZza.zzb(zzmu.AUTOCOMPLETE_WIDGET);
            supportFragmentManager.Y1(new com.google.android.libraries.places.widget.internal.autocomplete.ui.zzj(i10, zzpoVarZza.zza(), zznmVarZzd));
            setTheme(this.zzb);
            super.onCreate(bundle);
            final AutocompleteImplFragment autocompleteImplFragment = (AutocompleteImplFragment) getSupportFragmentManager().v0(R.id.places_autocomplete_content);
            com.google.common.base.j0.g0(autocompleteImplFragment != null);
            autocompleteImplFragment.zza(this);
            final View viewFindViewById = findViewById(android.R.id.content);
            viewFindViewById.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.libraries.places.widget.zzb
                @Override // android.view.View.OnTouchListener
                public final /* synthetic */ boolean onTouch(View view, MotionEvent motionEvent) {
                    return this.zza.zza(autocompleteImplFragment, viewFindViewById, view, motionEvent);
                }
            });
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.zza
                @Override // android.view.View.OnClickListener
                public final /* synthetic */ void onClick(View view) throws Throwable {
                    this.zza.zzb(view);
                }
            });
            if (zznmVarZzd.zzc().isEmpty()) {
                zzc(2, null, new Status(9012, "Place Fields must not be empty."));
            }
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

    @Override // com.google.android.libraries.places.widget.listener.PlaceSelectionListener
    public void onError(@RecentlyNonNull Status status) throws Throwable {
        zzc(true != status.isCanceled() ? 2 : 0, null, status);
    }

    @Override // com.google.android.libraries.places.widget.listener.PlaceSelectionListener
    public void onPlaceSelected(@RecentlyNonNull Place place) throws Throwable {
        zzc(-1, place, Status.RESULT_SUCCESS);
    }

    final /* synthetic */ boolean zza(AutocompleteImplFragment autocompleteImplFragment, View view, View view2, MotionEvent motionEvent) {
        this.zzc = false;
        if (autocompleteImplFragment.getView() == null || motionEvent.getY() <= r1.getBottom()) {
            return false;
        }
        this.zzc = true;
        view.performClick();
        return true;
    }

    final /* synthetic */ void zzb(View view) throws Throwable {
        if (this.zzc) {
            zzc(0, null, new Status(16));
        }
    }
}