package com.google.android.libraries.places.widget;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.q0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.b1;
import androidx.lifecycle.c1;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.internal.zzmx;
import com.google.android.libraries.places.internal.zznl;
import com.google.android.libraries.places.internal.zznm;
import com.google.android.libraries.places.internal.zznp;
import com.google.android.libraries.places.internal.zzon;
import com.google.android.libraries.places.widget.Autocomplete;
import com.google.android.libraries.places.widget.listener.PlaceSelectionListener;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import com.google.common.collect.k6;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class AutocompleteSupportFragment extends Fragment {
    private final b1 zza;
    private final b1 zzb;
    private zznl zzc;

    @q0
    private PlaceSelectionListener zzd;

    public AutocompleteSupportFragment() {
        super(R.layout.places_autocomplete_fragment);
        this.zza = new b1();
        this.zzb = new b1();
        this.zzc = zznm.zzs(AutocompleteActivityMode.OVERLAY, k6.I(), zzon.FRAGMENT);
    }

    @RecentlyNonNull
    public static AutocompleteSupportFragment newInstance() {
        return new AutocompleteSupportFragment();
    }

    private final void zze(View view) {
        view.setVisibility(true != TextUtils.isEmpty((CharSequence) this.zza.f()) ? 0 : 8);
    }

    private final void zzf() throws Throwable {
        Intent intentBuild = new Autocomplete.IntentBuilder(this.zzc.zzr()).build(requireContext());
        if (requireView().isEnabled()) {
            requireView().setEnabled(false);
            startActivityForResult(intentBuild, 30421);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void zzg(EditText editText, View view, CharSequence charSequence) {
        try {
            editText.setHint(charSequence);
            view.setContentDescription(charSequence);
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzh, reason: merged with bridge method [inline-methods] */
    public final /* synthetic */ void zzc(EditText editText, View view, CharSequence charSequence) {
        try {
            editText.setText(charSequence);
            zze(view);
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i10, int i11, @q0 Intent intent) throws Throwable {
        if (i10 == 30421) {
            try {
                PlaceSelectionListener placeSelectionListener = this.zzd;
                if (placeSelectionListener == null) {
                    Log.isLoggable("Places", 5);
                    return;
                }
                if (intent == null) {
                    Log.isLoggable("Places", 6);
                } else {
                    if (i11 != -1) {
                        placeSelectionListener.onError(Autocomplete.getStatusFromIntent(intent));
                        return;
                    }
                    Place placeFromIntent = Autocomplete.getPlaceFromIntent(intent);
                    placeSelectionListener.onPlaceSelected(placeFromIntent);
                    setText(placeFromIntent.getDisplayName());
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
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(@q0 Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        if (bundle != null) {
            try {
                zznm zznmVar = (zznm) bundle.getParcelable("options");
                if (zznmVar == null) {
                    return;
                }
                b1 b1Var = this.zza;
                if (b1Var.f() == null) {
                    b1Var.o(zznmVar.zzf());
                }
                b1 b1Var2 = this.zzb;
                if (b1Var2.f() == null) {
                    b1Var2.o(zznmVar.zzg());
                }
                this.zzc = zznmVar.zzr();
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
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        requireView().setEnabled(true);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(@RecentlyNonNull Bundle bundle) {
        bundle.putParcelable("options", this.zzc.zzr());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(@RecentlyNonNull View view, @q0 Bundle bundle) {
        final View viewFindViewById = view.findViewById(R.id.places_autocomplete_search_button);
        final View viewFindViewById2 = view.findViewById(R.id.places_autocomplete_clear_button);
        final EditText editText = (EditText) view.findViewById(R.id.places_autocomplete_search_input);
        editText.setHint(zznp.zze(requireContext(), R.string.places_autocomplete_search_hint));
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.zzg
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view2) throws Throwable {
                this.zza.zza(view2);
            }
        });
        editText.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.zzc
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view2) throws Throwable {
                this.zza.zzb(view2);
            }
        });
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.zzd
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view2) {
                this.zza.setText(null);
            }
        });
        zze(viewFindViewById2);
        this.zza.k(getViewLifecycleOwner(), new c1() { // from class: com.google.android.libraries.places.widget.zze
            @Override // androidx.lifecycle.c1
            public final /* synthetic */ void onChanged(Object obj) {
                this.zza.zzc(editText, viewFindViewById2, (CharSequence) obj);
            }
        });
        this.zzb.k(getViewLifecycleOwner(), new c1() { // from class: com.google.android.libraries.places.widget.zzf
            @Override // androidx.lifecycle.c1
            public final /* synthetic */ void onChanged(Object obj) {
                AutocompleteSupportFragment.zzg(editText, viewFindViewById, (CharSequence) obj);
            }
        });
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setActivityMode(@RecentlyNonNull AutocompleteActivityMode autocompleteActivityMode) {
        this.zzc.zzb(autocompleteActivityMode);
        return this;
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setCountries(@RecentlyNonNull List<String> list) {
        this.zzc.zzj(list);
        return this;
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setHint(@q0 CharSequence charSequence) throws Throwable {
        try {
            if (charSequence != null) {
                this.zzc.zzg(charSequence.toString());
                this.zzb.o(charSequence);
                return this;
            }
            String string = getString(R.string.places_autocomplete_search_hint);
            this.zzc.zzg(string);
            this.zzb.o(string);
            return this;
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
    public AutocompleteSupportFragment setLocationBias(@q0 LocationBias locationBias) {
        this.zzc.zzh(locationBias);
        return this;
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setLocationRestriction(@q0 LocationRestriction locationRestriction) {
        this.zzc.zzi(locationRestriction);
        return this;
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setOnPlaceSelectedListener(@q0 PlaceSelectionListener placeSelectionListener) {
        this.zzd = placeSelectionListener;
        return this;
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setPlaceFields(@RecentlyNonNull List<Place.Field> list) {
        this.zzc.zzc(list);
        return this;
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setRegionCode(@q0 String str) {
        this.zzc.zzn(str);
        return this;
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setText(@q0 CharSequence charSequence) {
        try {
            this.zzc.zzf(TextUtils.isEmpty(charSequence) ? null : charSequence.toString());
            this.zza.o(charSequence);
            return this;
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setTypesFilter(@RecentlyNonNull List<String> list) {
        this.zzc.zzk(list);
        return this;
    }

    final /* synthetic */ void zza(View view) throws Throwable {
        zzf();
    }

    final /* synthetic */ void zzb(View view) throws Throwable {
        zzf();
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setCountries(@RecentlyNonNull String... strArr) {
        this.zzc.zzj(k6.E(strArr));
        return this;
    }
}