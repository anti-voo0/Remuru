package com.google.android.libraries.places.widget.internal.autocomplete.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.h1;
import androidx.annotation.q0;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c1;
import androidx.lifecycle.k2;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.google.android.libraries.places.internal.zzaow;
import com.google.android.libraries.places.internal.zzed;
import com.google.android.libraries.places.internal.zzmu;
import com.google.android.libraries.places.internal.zzmx;
import com.google.android.libraries.places.internal.zznm;
import com.google.android.libraries.places.internal.zzno;
import com.google.android.libraries.places.internal.zznp;
import com.google.android.libraries.places.internal.zznz;
import com.google.android.libraries.places.internal.zzod;
import com.google.android.libraries.places.internal.zzoe;
import com.google.android.libraries.places.internal.zzog;
import com.google.android.libraries.places.internal.zzoi;
import com.google.android.libraries.places.internal.zzoo;
import com.google.android.libraries.places.internal.zzop;
import com.google.android.libraries.places.internal.zzos;
import com.google.android.libraries.places.internal.zzot;
import com.google.android.libraries.places.internal.zzpf;
import com.google.android.libraries.places.internal.zzpq;
import com.google.android.libraries.places.widget.listener.PlaceSelectionListener;
import com.google.android.libraries.places.widget.listener.PredictionSelectionListener;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import com.google.android.libraries.places.widget.model.AutocompleteUiCustomization;
import com.google.common.base.j0;
import com.google.common.collect.k6;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ValidFragment"})
public final class BaseAutocompleteImplFragment extends Fragment {
    public static final /* synthetic */ int zza = 0;
    private final PlacesClient zzb;
    private final zznm zzc;
    private final zzpq zzd;
    private final zzed zze;
    private String zzf;
    private zzoe zzg;
    private PlaceSelectionListener zzh;
    private PredictionSelectionListener zzi;
    private EditText zzj;
    private RecyclerView zzk;
    private View zzl;
    private View zzm;
    private View zzn;
    private LinearLayout zzo;
    private LinearLayout zzp;
    private TextView zzq;
    private ImageButton zzr;
    private zzn zzs;
    private final zzac zzt;
    private boolean zzu;

    @h1
    private final int zzv;

    /* synthetic */ BaseAutocompleteImplFragment(int i10, PlacesClient placesClient, zznm zznmVar, zzpq zzpqVar, zzed zzedVar, int i11, byte[] bArr) {
        this(i10, placesClient, zznmVar, zzpqVar, zzedVar, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzl, reason: merged with bridge method [inline-methods] */
    public final void zzi() {
        this.zzu = true;
        zzpf zzpfVar = new zzpf(requireContext(), this.zzv, k6.I());
        zzpfVar.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.google.android.libraries.places.widget.internal.autocomplete.ui.zzz
            @Override // android.content.DialogInterface.OnDismissListener
            public final /* synthetic */ void onDismiss(DialogInterface dialogInterface) {
                this.zza.zzh(dialogInterface);
            }
        });
        zzpfVar.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzm, reason: merged with bridge method [inline-methods] */
    public final /* synthetic */ void zzg(AutocompletePrediction autocompletePrediction, int i10) {
        try {
            this.zzg.zzd(autocompletePrediction, i10);
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzn, reason: merged with bridge method [inline-methods] */
    public final /* synthetic */ void zzf(View view) {
        try {
            this.zzg.zzf();
            this.zzj.requestFocus();
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzo, reason: merged with bridge method [inline-methods] */
    public final void zzd(zzno zznoVar) throws Throwable {
        try {
            this.zzm.setVisibility(0);
            this.zzp.setVisibility(8);
            AutocompleteActivityMode autocompleteActivityMode = AutocompleteActivityMode.FULLSCREEN;
            int iZzg = zznoVar.zzg() - 1;
            if (iZzg == 0) {
                zznm zznmVar = this.zzc;
                if (TextUtils.isEmpty(zznmVar.zzf())) {
                    this.zzm.setVisibility(8);
                    this.zzo.setVisibility(8);
                }
                this.zzj.requestFocus();
                this.zzj.setText(zznmVar.zzf());
                EditText editText = this.zzj;
                editText.setSelection(editText.getText().length());
                return;
            }
            if (iZzg == 1) {
                this.zzs.submitList(null);
                this.zzm.setVisibility(8);
                this.zzj.getText().clear();
                this.zzo.setVisibility(8);
                return;
            }
            switch (iZzg) {
                case 4:
                    this.zzs.submitList(zznoVar.zzb());
                    this.zzo.setVisibility(0);
                    return;
                case 5:
                    this.zzs.submitList(null);
                    this.zzq.setText(this.zzf);
                    this.zzp.setVisibility(0);
                    this.zzo.setVisibility(0);
                    return;
                case 6:
                    break;
                case 7:
                    PlaceSelectionListener placeSelectionListener = this.zzh;
                    if (placeSelectionListener != null) {
                        Place placeZzc = zznoVar.zzc();
                        placeZzc.getClass();
                        placeSelectionListener.onPlaceSelected(placeZzc);
                    }
                    PredictionSelectionListener predictionSelectionListener = this.zzi;
                    if (predictionSelectionListener != null) {
                        AutocompletePrediction autocompletePredictionZzd = zznoVar.zzd();
                        autocompletePredictionZzd.getClass();
                        AutocompleteSessionToken autocompleteSessionTokenZze = zznoVar.zze();
                        autocompleteSessionTokenZze.getClass();
                        predictionSelectionListener.onPredictionSelected(autocompletePredictionZzd, autocompleteSessionTokenZze);
                        return;
                    }
                    return;
                case 8:
                    AutocompletePrediction autocompletePredictionZzd2 = zznoVar.zzd();
                    j0.F(autocompletePredictionZzd2, "Prediction should not be null.");
                    this.zzj.clearFocus();
                    EditText editText2 = this.zzj;
                    zzac zzacVar = this.zzt;
                    editText2.removeTextChangedListener(zzacVar);
                    this.zzj.setText(autocompletePredictionZzd2.getPrimaryText(null));
                    this.zzj.addTextChangedListener(zzacVar);
                    break;
                case 9:
                    PlaceSelectionListener placeSelectionListener2 = this.zzh;
                    if (placeSelectionListener2 != null) {
                        Status statusZzf = zznoVar.zzf();
                        statusZzf.getClass();
                        placeSelectionListener2.onError(statusZzf);
                    }
                    PredictionSelectionListener predictionSelectionListener2 = this.zzi;
                    if (predictionSelectionListener2 != null) {
                        Status statusZzf2 = zznoVar.zzf();
                        statusZzf2.getClass();
                        predictionSelectionListener2.onError(statusZzf2);
                    }
                    Status statusZzf3 = zznoVar.zzf();
                    if (statusZzf3 != null && !statusZzf3.equals(Status.RESULT_CANCELED)) {
                        this.zzq.setText(zznp.zze(requireContext(), R.string.autocomplete_error_loading_results_message));
                        this.zzp.setVisibility(0);
                    }
                    this.zzo.setVisibility(8);
                    return;
                default:
                    return;
            }
            this.zzs.submitList(null);
            PlaceSelectionListener placeSelectionListener3 = this.zzh;
            if (placeSelectionListener3 != null) {
                Status statusZzf4 = zznoVar.zzf();
                statusZzf4.getClass();
                placeSelectionListener3.onError(statusZzf4);
            }
            PredictionSelectionListener predictionSelectionListener3 = this.zzi;
            if (predictionSelectionListener3 != null) {
                Status statusZzf5 = zznoVar.zzf();
                statusZzf5.getClass();
                predictionSelectionListener3.onError(statusZzf5);
            }
            this.zzq.setText(zznp.zze(requireContext(), R.string.autocomplete_error_loading_results_message));
            this.zzp.setVisibility(0);
            this.zzo.setVisibility(8);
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

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(@q0 Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        try {
            zznm zznmVar = this.zzc;
            zzoi zzoiVar = new zzoi(zznmVar.zza(), zznmVar.zzo(), zznmVar.zzd(), zznmVar.zzb(), zznmVar.zzf(), zznmVar.zzq(), this.zze);
            zzaow zzaowVarZza = zzot.zza(requireContext(), this.zzv);
            zzoiVar.zzd(new zzog(zzaowVarZza.zza(), zzaowVarZza.zzc(), zzaowVarZza.zzd(), zzaowVarZza.zze(), zzaowVarZza.zzf()));
            zzoe zzoeVar = (zzoe) new k2(this, new zzod(new zznz(this.zzb, zznmVar, zzoiVar.zzg(), zznmVar.zza() == zzos.JWT_AND_ONE_PLATFORM ? zzmu.PLACES_UI_KIT : zzmu.ONE_PLATFORM_AUTOCOMPLETE_WIDGET), zzoiVar, this.zzd)).c(zzoe.class);
            this.zzg = zzoeVar;
            zzoeVar.zzb(bundle);
            requireActivity().getOnBackPressedDispatcher().f(this, new zzr(this, true));
        } catch (Error e10) {
            e = e10;
            Throwable th = e;
            zzmx.zzb(th);
            throw th;
        } catch (RuntimeException e11) {
            e = e11;
            Throwable th2 = e;
            zzmx.zzb(th2);
            throw th2;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.zzg.zzi();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.zzg.zzh();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(@RecentlyNonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("arg-show-legal-disclosures", this.zzu);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(@RecentlyNonNull final View view, @q0 Bundle bundle) throws Throwable {
        ActionBar supportActionBar;
        try {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Window window = fragmentActivityRequireActivity.getWindow();
            if ((fragmentActivityRequireActivity instanceof AppCompatActivity) && (supportActionBar = ((AppCompatActivity) fragmentActivityRequireActivity).getSupportActionBar()) != null) {
                supportActionBar.C();
            }
            int i10 = this.zzv;
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(fragmentActivityRequireActivity, i10);
            TypedValue typedValue = new TypedValue();
            if (contextThemeWrapper.getTheme().resolveAttribute(R.attr.placesColorSurface, typedValue, true)) {
                window.setBackgroundDrawable(new ColorDrawable(typedValue.data));
            }
            this.zzj = (EditText) view.findViewById(R.id.autocomplete_search_bar_edit_text);
            this.zzk = (RecyclerView) view.findViewById(R.id.autocomplete_prediction_list);
            this.zzl = view.findViewById(R.id.autocomplete_back_image_button);
            this.zzm = view.findViewById(R.id.autocomplete_clear_image_button);
            this.zzn = view.findViewById(R.id.autocomplete_google_maps_attribution_image_separator);
            this.zzo = (LinearLayout) view.findViewById(R.id.autocomplete_google_maps_attribution_image_container);
            this.zzp = (LinearLayout) view.findViewById(R.id.autocomplete_message_container);
            this.zzq = (TextView) view.findViewById(R.id.autocomplete_message_text_view);
            ImageButton imageButton = (ImageButton) view.findViewById(R.id.autocomplete_disclosure_icon);
            this.zzr = imageButton;
            imageButton.setOnClickListener(new zzs(this));
            this.zzf = zznp.zze(requireContext(), R.string.autocomplete_no_matching_results_for_query);
            this.zzj.addTextChangedListener(this.zzt);
            this.zzj.setOnFocusChangeListener(new zzad(null));
            AutocompleteActivityMode autocompleteActivityMode = AutocompleteActivityMode.FULLSCREEN;
            zznm zznmVar = this.zzc;
            int iOrdinal = zznmVar.zzb().ordinal();
            if (iOrdinal == 0) {
                view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.google.android.libraries.places.widget.internal.autocomplete.ui.zzu
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public final /* synthetic */ WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                        View view3 = view;
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
                        if (marginLayoutParams != null) {
                            marginLayoutParams.setMargins(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
                            view3.setLayoutParams(marginLayoutParams);
                        }
                        return windowInsets;
                    }
                });
            } else if (iOrdinal == 1) {
                requireActivity().getWindow().addFlags(67108864);
                view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.google.android.libraries.places.widget.internal.autocomplete.ui.zzv
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public final /* synthetic */ WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                        View view3 = view;
                        view3.setPaddingRelative(view3.getPaddingStart(), windowInsets.getSystemWindowInsetTop(), view3.getPaddingEnd(), view3.getPaddingBottom());
                        return windowInsets;
                    }
                });
                this.zzn.setVisibility(8);
            }
            this.zzl.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.autocomplete.ui.zzw
                @Override // android.view.View.OnClickListener
                public final /* synthetic */ void onClick(View view2) {
                    this.zza.zze(view2);
                }
            });
            this.zzm.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.autocomplete.ui.zzx
                @Override // android.view.View.OnClickListener
                public final /* synthetic */ void onClick(View view2) {
                    this.zza.zzf(view2);
                }
            });
            this.zzs = new zzn(new zzp() { // from class: com.google.android.libraries.places.widget.internal.autocomplete.ui.zzy
                @Override // com.google.android.libraries.places.widget.internal.autocomplete.ui.zzp
                public final /* synthetic */ void zza(AutocompletePrediction autocompletePrediction, int i11) {
                    this.zza.zzg(autocompletePrediction, i11);
                }
            }, zznmVar, i10);
            this.zzk.p2(new LinearLayoutManager(requireContext()));
            this.zzk.m2(new zzaf(getResources()));
            this.zzk.f2(this.zzs);
            this.zzk.u(new zzt(this));
            AutocompleteUiCustomization autocompleteUiCustomizationZzo = zznmVar.zzo();
            if (autocompleteUiCustomizationZzo != null) {
                String strZzb = autocompleteUiCustomizationZzo.zzb();
                if (strZzb == null) {
                    strZzb = zznp.zze(requireContext(), R.string.autocomplete_search_hint);
                }
                this.zzj.setHint(strZzb);
                String strZza = autocompleteUiCustomizationZzo.zza();
                if (strZza != null) {
                    this.zzf = strZza;
                }
            }
            Context context = getContext();
            if (context != null) {
                zzop zzopVar = zzop.zza;
                int iZza = zzoo.zza(context, i10);
                ((ImageView) requireView().findViewById(R.id.autocomplete_google_maps_attribution_image)).setColorFilter(iZza);
                ((ImageButton) requireView().findViewById(R.id.autocomplete_disclosure_icon)).setColorFilter(iZza);
            }
            this.zzg.zza().k(getViewLifecycleOwner(), new c1() { // from class: com.google.android.libraries.places.widget.internal.autocomplete.ui.zzaa
                @Override // androidx.lifecycle.c1
                public final /* synthetic */ void onChanged(Object obj) throws Throwable {
                    this.zza.zzd((zzno) obj);
                }
            });
            if (bundle != null) {
                boolean z10 = bundle.getBoolean("arg-show-legal-disclosures");
                this.zzu = z10;
                if (z10) {
                    zzi();
                }
            }
            this.zzg.zzl();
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

    public final void zza() {
        this.zzg.zzk();
    }

    public final void zzb(@RecentlyNonNull PlaceSelectionListener placeSelectionListener) {
        this.zzh = placeSelectionListener;
    }

    public final void zzc(@RecentlyNonNull PredictionSelectionListener predictionSelectionListener) {
        this.zzi = predictionSelectionListener;
    }

    final /* synthetic */ void zze(View view) {
        this.zzg.zzj();
    }

    final /* synthetic */ void zzh(DialogInterface dialogInterface) {
        this.zzu = false;
    }

    final /* synthetic */ zzoe zzj() {
        return this.zzg;
    }

    final /* synthetic */ EditText zzk() {
        return this.zzj;
    }

    private BaseAutocompleteImplFragment(@androidx.annotation.j0 int i10, PlacesClient placesClient, zznm zznmVar, zzpq zzpqVar, zzed zzedVar, @h1 int i11) {
        super(i10);
        this.zzt = new zzac(this, null);
        this.zzu = false;
        this.zzb = placesClient;
        this.zzc = zznmVar;
        this.zzd = zzpqVar;
        this.zze = zzedVar;
        this.zzv = i11;
    }
}