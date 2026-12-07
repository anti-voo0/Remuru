package com.google.android.libraries.places.widget.internal.autocomplete.ui;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.q0;
import androidx.core.content.e;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.c1;
import androidx.lifecycle.k2;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.google.android.libraries.places.internal.zzed;
import com.google.android.libraries.places.internal.zzmu;
import com.google.android.libraries.places.internal.zzmx;
import com.google.android.libraries.places.internal.zznm;
import com.google.android.libraries.places.internal.zzno;
import com.google.android.libraries.places.internal.zznp;
import com.google.android.libraries.places.internal.zznq;
import com.google.android.libraries.places.internal.zznz;
import com.google.android.libraries.places.internal.zzod;
import com.google.android.libraries.places.internal.zzoe;
import com.google.android.libraries.places.internal.zzoi;
import com.google.android.libraries.places.internal.zzpq;
import com.google.android.libraries.places.widget.listener.PlaceSelectionListener;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import com.google.common.base.j0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ValidFragment"})
public final class AutocompleteImplFragment extends Fragment {
    public static final /* synthetic */ int zza = 0;
    private final PlacesClient zzb;
    private final zznm zzc;
    private final zzpq zzd;
    private final zzed zze;
    private zzoe zzf;
    private PlaceSelectionListener zzg;
    private EditText zzh;
    private RecyclerView zzi;
    private View zzj;
    private View zzk;
    private View zzl;
    private View zzm;
    private View zzn;
    private View zzo;
    private View zzp;
    private View zzq;
    private TextView zzr;
    private TextView zzs;
    private zzah zzt;
    private final zzk zzu;

    /* synthetic */ AutocompleteImplFragment(int i10, PlacesClient placesClient, zznm zznmVar, zzpq zzpqVar, zzed zzedVar, byte[] bArr) {
        this(i10, placesClient, zznmVar, zzpqVar, zzedVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzi, reason: merged with bridge method [inline-methods] */
    public final /* synthetic */ void zzf(View view) {
        try {
            this.zzf.zzg(this.zzh.getText().toString(), this.zzh.getSelectionEnd());
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzj, reason: merged with bridge method [inline-methods] */
    public final /* synthetic */ void zze(AutocompletePrediction autocompletePrediction, int i10) {
        try {
            this.zzf.zzd(autocompletePrediction, i10);
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzk, reason: merged with bridge method [inline-methods] */
    public final /* synthetic */ void zzd(View view) {
        try {
            this.zzf.zzf();
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzl, reason: merged with bridge method [inline-methods] */
    public final void zzb(zzno zznoVar) throws Throwable {
        try {
            this.zzk.setVisibility(0);
            this.zzl.setVisibility(0);
            this.zzm.setVisibility(8);
            this.zzn.setVisibility(8);
            this.zzo.setVisibility(0);
            this.zzp.setVisibility(8);
            this.zzq.setVisibility(8);
            this.zzr.setVisibility(8);
            this.zzs.setVisibility(8);
            AutocompleteActivityMode autocompleteActivityMode = AutocompleteActivityMode.FULLSCREEN;
            switch (zznoVar.zzg() - 1) {
                case 0:
                    zznm zznmVar = this.zzc;
                    if (TextUtils.isEmpty(zznmVar.zzf())) {
                        this.zzk.setVisibility(8);
                    }
                    this.zzh.requestFocus();
                    this.zzh.setText(zznmVar.zzf());
                    EditText editText = this.zzh;
                    editText.setSelection(editText.getText().length());
                    return;
                case 1:
                    this.zzt.submitList(null);
                    this.zzk.setVisibility(8);
                    this.zzh.getText().clear();
                    return;
                case 2:
                    this.zzm.setVisibility(0);
                    return;
                case 3:
                    this.zzs.setVisibility(8);
                    this.zzn.setVisibility(0);
                    this.zzo.setVisibility(8);
                    this.zzq.setVisibility(0);
                    this.zzr.setVisibility(0);
                    return;
                case 4:
                    this.zzt.submitList(zznoVar.zzb());
                    this.zzp.setVisibility(0);
                    return;
                case 5:
                    this.zzt.submitList(null);
                    this.zzo.setVisibility(8);
                    this.zzq.setVisibility(0);
                    this.zzs.setVisibility(4);
                    this.zzr.setText(getString(R.string.places_autocomplete_no_results_for_query, zznoVar.zza()));
                    this.zzr.setVisibility(0);
                    return;
                case 6:
                    break;
                case 7:
                default:
                    PlaceSelectionListener placeSelectionListener = this.zzg;
                    Place placeZzc = zznoVar.zzc();
                    placeZzc.getClass();
                    placeSelectionListener.onPlaceSelected(placeZzc);
                    return;
                case 8:
                    AutocompletePrediction autocompletePredictionZzd = zznoVar.zzd();
                    j0.F(autocompletePredictionZzd, "Prediction should not be null.");
                    this.zzh.clearFocus();
                    EditText editText2 = this.zzh;
                    zzk zzkVar = this.zzu;
                    editText2.removeTextChangedListener(zzkVar);
                    this.zzh.setText(autocompletePredictionZzd.getPrimaryText(null));
                    this.zzh.addTextChangedListener(zzkVar);
                    break;
                case 9:
                    PlaceSelectionListener placeSelectionListener2 = this.zzg;
                    Status statusZzf = zznoVar.zzf();
                    statusZzf.getClass();
                    placeSelectionListener2.onError(statusZzf);
                    return;
            }
            this.zzt.submitList(null);
            this.zzo.setVisibility(8);
            this.zzq.setVisibility(0);
            this.zzs.setVisibility(0);
            this.zzr.setText(getString(R.string.places_search_error));
            this.zzr.setVisibility(0);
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
    public final void onCreate(@q0 Bundle bundle) {
        super.onCreate(bundle);
        try {
            zznm zznmVar = this.zzc;
            zzoi zzoiVar = new zzoi(zznmVar.zza(), null, zznmVar.zzd(), zznmVar.zzb(), zznmVar.zzf(), zznmVar.zzq(), this.zze);
            zzoe zzoeVar = (zzoe) new k2(this, new zzod(new zznz(this.zzb, zznmVar, zzoiVar.zzg(), zzmu.AUTOCOMPLETE_WIDGET), zzoiVar, this.zzd)).c(zzoe.class);
            this.zzf = zzoeVar;
            zzoeVar.zzb(bundle);
            requireActivity().getOnBackPressedDispatcher().f(this, new zza(this, true));
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.zzf.zzk();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.zzf.zzi();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.zzf.zzh();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(@RecentlyNonNull final View view, @q0 Bundle bundle) throws Throwable {
        try {
            this.zzh = (EditText) view.findViewById(R.id.places_autocomplete_search_bar);
            this.zzi = (RecyclerView) view.findViewById(R.id.places_autocomplete_list);
            this.zzj = view.findViewById(R.id.places_autocomplete_back_button);
            this.zzk = view.findViewById(R.id.places_autocomplete_clear_button);
            this.zzl = view.findViewById(R.id.places_autocomplete_search_bar_separator);
            this.zzm = view.findViewById(R.id.places_autocomplete_progress);
            this.zzn = view.findViewById(R.id.places_autocomplete_try_again_progress);
            this.zzo = view.findViewById(R.id.places_autocomplete_powered_by_google);
            this.zzp = view.findViewById(R.id.places_autocomplete_powered_by_google_separator);
            this.zzq = view.findViewById(R.id.places_autocomplete_sad_cloud);
            this.zzr = (TextView) view.findViewById(R.id.places_autocomplete_error_message);
            this.zzs = (TextView) view.findViewById(R.id.places_autocomplete_try_again);
            this.zzh.addTextChangedListener(this.zzu);
            this.zzh.setOnFocusChangeListener(new zzl(null));
            EditText editText = this.zzh;
            zznm zznmVar = this.zzc;
            editText.setHint(TextUtils.isEmpty(zznmVar.zzg()) ? zznp.zze(requireContext(), R.string.places_autocomplete_search_hint) : zznmVar.zzg());
            AutocompleteActivityMode autocompleteActivityMode = AutocompleteActivityMode.FULLSCREEN;
            int iOrdinal = zznmVar.zzb().ordinal();
            if (iOrdinal == 0) {
                view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.google.android.libraries.places.widget.internal.autocomplete.ui.zzc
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
                int iZzl = zznmVar.zzl();
                int iZzm = zznmVar.zzm();
                if (Color.alpha(iZzl) < 255) {
                    iZzl = 0;
                }
                if (iZzl != 0 && iZzm != 0) {
                    int iZza = zznq.zza(iZzl, e.getColor(requireContext(), R.color.places_text_white_alpha_87), e.getColor(requireContext(), R.color.places_text_black_alpha_87));
                    int iZza2 = zznq.zza(iZzl, e.getColor(requireContext(), R.color.places_text_white_alpha_60), e.getColor(requireContext(), R.color.places_text_black_alpha_60));
                    view.findViewById(R.id.places_autocomplete_search_bar_container).setBackgroundColor(iZzl);
                    Window window = requireActivity().getWindow();
                    window.setStatusBarColor(iZzm);
                    if (zznq.zzb(iZzm, -1, -16777216)) {
                        window.getDecorView().setSystemUiVisibility(8192);
                    }
                    this.zzh.setTextColor(iZza);
                    this.zzh.setHintTextColor(iZza2);
                    zznq.zzc((ImageView) this.zzj, iZza);
                    zznq.zzc((ImageView) this.zzk, iZza);
                }
            } else if (iOrdinal == 1) {
                requireActivity().getWindow().addFlags(67108864);
                view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.google.android.libraries.places.widget.internal.autocomplete.ui.zzd
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public final /* synthetic */ WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                        View view3 = view;
                        view3.setPaddingRelative(view3.getPaddingStart(), windowInsets.getSystemWindowInsetTop(), view3.getPaddingEnd(), view3.getPaddingBottom());
                        return windowInsets;
                    }
                });
            }
            this.zzj.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.autocomplete.ui.zze
                @Override // android.view.View.OnClickListener
                public final /* synthetic */ void onClick(View view2) {
                    this.zza.zzc(view2);
                }
            });
            this.zzk.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.autocomplete.ui.zzf
                @Override // android.view.View.OnClickListener
                public final /* synthetic */ void onClick(View view2) {
                    this.zza.zzd(view2);
                }
            });
            this.zzs.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.autocomplete.ui.zzh
                @Override // android.view.View.OnClickListener
                public final /* synthetic */ void onClick(View view2) {
                    this.zza.zzf(view2);
                }
            });
            this.zzt = new zzah(new zzai() { // from class: com.google.android.libraries.places.widget.internal.autocomplete.ui.zzg
                @Override // com.google.android.libraries.places.widget.internal.autocomplete.ui.zzai
                public final /* synthetic */ void zza(AutocompletePrediction autocompletePrediction, int i10) {
                    this.zza.zze(autocompletePrediction, i10);
                }
            });
            this.zzi.p2(new LinearLayoutManager(requireContext()));
            this.zzi.m2(new zzaf(getResources()));
            this.zzi.f2(this.zzt);
            this.zzi.u(new zzb(this));
            this.zzf.zza().k(getViewLifecycleOwner(), new c1() { // from class: com.google.android.libraries.places.widget.internal.autocomplete.ui.zzi
                @Override // androidx.lifecycle.c1
                public final /* synthetic */ void onChanged(Object obj) throws Throwable {
                    this.zza.zzb((zzno) obj);
                }
            });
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

    public final void zza(@RecentlyNonNull PlaceSelectionListener placeSelectionListener) {
        this.zzg = placeSelectionListener;
    }

    final /* synthetic */ void zzc(View view) {
        this.zzf.zzj();
    }

    final /* synthetic */ zzoe zzg() {
        return this.zzf;
    }

    final /* synthetic */ EditText zzh() {
        return this.zzh;
    }

    private AutocompleteImplFragment(@androidx.annotation.j0 int i10, PlacesClient placesClient, zznm zznmVar, zzpq zzpqVar, zzed zzedVar) {
        super(i10);
        this.zzu = new zzk(this, null);
        this.zzb = placesClient;
        this.zzc = zznmVar;
        this.zzd = zzpqVar;
        this.zze = zzedVar;
    }
}