package com.google.android.libraries.places.widget.internal.placedetails;

import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.compose.f;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.k2;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.EVChargeOptions;
import com.google.android.libraries.places.api.model.FuelOptions;
import com.google.android.libraries.places.api.model.FuelPrice;
import com.google.android.libraries.places.api.model.OpeningHours;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.PlusCode;
import com.google.android.libraries.places.internal.zzed;
import com.google.android.libraries.places.internal.zzol;
import com.google.android.libraries.places.internal.zzph;
import com.google.android.libraries.places.internal.zzpp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzao extends Fragment {
    static final /* synthetic */ KProperty[] zza = {f.a(zzao.class, "themeResId", "getThemeResId()I", 0), f.a(zzao.class, "openingHoursRequested", "getOpeningHoursRequested()Z", 0)};
    private zzbj zzb;

    @l
    private final ReadWriteProperty zzc;

    @l
    private final ReadWriteProperty zzd;
    private zzr zze;
    private RecyclerView zzf;
    private TextView zzg;
    private RecyclerView zzh;
    private TextView zzi;
    private View zzj;
    private TextView zzk;
    private ImageView zzl;
    private TextView zzm;
    private TextView zzn;
    private TextView zzo;
    private ImageView zzp;
    private RecyclerView zzq;
    private ImageView zzr;
    private TextView zzs;
    private ImageView zzt;
    private TextView zzu;
    private ImageView zzv;
    private TextView zzw;
    private ImageView zzx;
    private boolean zzy;

    public zzao() {
        Delegates delegates = Delegates.f108397a;
        this.zzc = delegates.a();
        this.zzd = delegates.a();
    }

    static /* synthetic */ void zze(zzao zzaoVar, View view) {
        if (zzaoVar.zzy) {
            ImageView imageView = zzaoVar.zzp;
            if (imageView == null) {
                Intrinsics.S("expandOpenHours");
                throw null;
            }
            imageView.setContentDescription(zzaoVar.requireContext().getString(R.string.show_weekly_hours_content_description));
            RecyclerView recyclerView = zzaoVar.zzq;
            if (recyclerView == null) {
                Intrinsics.S("expandedOpenHours");
                throw null;
            }
            recyclerView.setVisibility(8);
        } else {
            ImageView imageView2 = zzaoVar.zzp;
            if (imageView2 == null) {
                Intrinsics.S("expandOpenHours");
                throw null;
            }
            imageView2.setContentDescription(zzaoVar.requireContext().getString(R.string.hide_weekly_hours_content_description));
            RecyclerView recyclerView2 = zzaoVar.zzq;
            if (recyclerView2 == null) {
                Intrinsics.S("expandedOpenHours");
                throw null;
            }
            recyclerView2.setVisibility(0);
        }
        zzaoVar.zzy = !zzaoVar.zzy;
        zzaoVar.zzj();
    }

    private final int zzf() {
        return ((Number) this.zzc.a(this, zza[0])).intValue();
    }

    private final boolean zzg() {
        return ((Boolean) this.zzd.a(this, zza[1])).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0178  */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31, types: [java.time.Instant] */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzh(final Place place) throws Throwable {
        List listZ5;
        Throwable th;
        RecyclerView recyclerView;
        boolean z10;
        TextView textView;
        zzed zzedVarZzb;
        ?? Zzc;
        ?? Zzb;
        zzed zzedVarZzb2;
        zzed zzedVarZzb3;
        List fuelPrices;
        zzr zzrVar = this.zze;
        if (zzrVar == null) {
            Intrinsics.S("consumerAlertViewController");
            throw null;
        }
        zzrVar.zza(place);
        EVChargeOptions evChargeOptions = place.getEvChargeOptions();
        List connectorAggregations = evChargeOptions != null ? evChargeOptions.getConnectorAggregations() : null;
        FuelOptions fuelOptions = place.getFuelOptions();
        if (fuelOptions == null || (fuelPrices = fuelOptions.getFuelPrices()) == null) {
            listZ5 = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : fuelPrices) {
                FuelPrice.FuelType type = ((FuelPrice) obj).getType();
                Intrinsics.o(type, "getType(...)");
                if (zzz.zza(type)) {
                    arrayList.add(obj);
                }
            }
            listZ5 = CollectionsKt.z5(arrayList, new zzan());
        }
        if (connectorAggregations != null && !connectorAggregations.isEmpty()) {
            RecyclerView recyclerView2 = this.zzf;
            if (recyclerView2 == null) {
                Intrinsics.S("evChargingOptions");
                throw null;
            }
            recyclerView2.p2(new LinearLayoutManager(requireContext()));
            RecyclerView recyclerView3 = this.zzf;
            if (recyclerView3 == null) {
                Intrinsics.S("evChargingOptions");
                throw null;
            }
            recyclerView3.f2(new zzt(connectorAggregations, zzf()));
            TextView textView2 = this.zzg;
            if (textView2 == null) {
                Intrinsics.S("evChargersAvailabilityLastUpdated");
                throw null;
            }
            Context contextRequireContext = requireContext();
            Intrinsics.o(contextRequireContext, "requireContext(...)");
            zzbj zzbjVar = this.zzb;
            if (zzbjVar == null) {
                Intrinsics.S("viewModel");
                throw null;
            }
            zzpp zzppVarZze = zzbjVar.zze();
            zzl(textView2, zzu.zza(connectorAggregations, contextRequireContext, (zzppVarZze == null || (zzedVarZzb3 = zzppVarZze.zzb()) == null) ? null : zzedVarZzb3.zza()));
            RecyclerView recyclerView4 = this.zzf;
            if (recyclerView4 == null) {
                Intrinsics.S("evChargingOptions");
                throw null;
            }
            recyclerView4.setVisibility(0);
            RecyclerView recyclerView5 = this.zzh;
            if (recyclerView5 == null) {
                Intrinsics.S("fuelOptions");
                throw null;
            }
            recyclerView5.setVisibility(8);
            TextView textView3 = this.zzi;
            if (textView3 == null) {
                Intrinsics.S("staleFuelOptions");
                throw null;
            }
            textView3.setVisibility(8);
            View view = this.zzj;
            if (view == null) {
                Intrinsics.S("typeSpecificInfoDivider");
                throw null;
            }
            view.setVisibility(0);
            recyclerView = this.zzf;
            if (recyclerView == null) {
                Intrinsics.S("evChargingOptions");
                throw null;
            }
            th = null;
        } else if (listZ5 == null || listZ5.isEmpty()) {
            th = null;
            RecyclerView recyclerView6 = this.zzf;
            if (recyclerView6 == null) {
                Intrinsics.S("evChargingOptions");
                throw null;
            }
            recyclerView6.setVisibility(8);
            RecyclerView recyclerView7 = this.zzh;
            if (recyclerView7 == null) {
                Intrinsics.S("fuelOptions");
                throw null;
            }
            recyclerView7.setVisibility(8);
            TextView textView4 = this.zzi;
            if (textView4 == null) {
                Intrinsics.S("staleFuelOptions");
                throw null;
            }
            textView4.setVisibility(8);
            TextView textView5 = this.zzg;
            if (textView5 == null) {
                Intrinsics.S("evChargersAvailabilityLastUpdated");
                throw null;
            }
            textView5.setVisibility(8);
            View view2 = this.zzj;
            if (view2 == null) {
                Intrinsics.S("typeSpecificInfoDivider");
                throw null;
            }
            view2.setVisibility(8);
            recyclerView = null;
        } else {
            GridLayoutManager gridLayoutManager = new GridLayoutManager(requireContext(), listZ5.size());
            zzbj zzbjVar2 = this.zzb;
            if (zzbjVar2 == null) {
                Intrinsics.S("viewModel");
                throw null;
            }
            zzpp zzppVarZze2 = zzbjVar2.zze();
            Instant instantZza = (zzppVarZze2 == null || (zzedVarZzb = zzppVarZze2.zzb()) == null) ? null : zzedVarZzb.zza();
            RecyclerView recyclerView8 = this.zzh;
            if (recyclerView8 == null) {
                Intrinsics.S("fuelOptions");
                throw null;
            }
            th = null;
            recyclerView8.f2(new zzy(listZ5, instantZza));
            RecyclerView recyclerView9 = this.zzh;
            if (recyclerView9 == null) {
                Intrinsics.S("fuelOptions");
                throw null;
            }
            recyclerView9.p2(gridLayoutManager);
            List<FuelPrice> list = listZ5;
            if ((list instanceof Collection) && list.isEmpty()) {
                z10 = false;
                textView = this.zzi;
                if (textView != null) {
                }
            } else {
                for (FuelPrice fuelPrice : list) {
                    Intrinsics.m(fuelPrice);
                    if (zzz.zzb(fuelPrice, instantZza)) {
                        z10 = true;
                        break;
                    }
                }
                z10 = false;
                textView = this.zzi;
                if (textView != null) {
                    Intrinsics.S("staleFuelOptions");
                    throw null;
                }
                zzl(textView, z10 ? requireContext().getString(R.string.fuel_price_updated_over_24_hours_ago) : null);
                RecyclerView recyclerView10 = this.zzf;
                if (recyclerView10 == null) {
                    Intrinsics.S("evChargingOptions");
                    throw null;
                }
                recyclerView10.setVisibility(8);
                TextView textView6 = this.zzg;
                if (textView6 == null) {
                    Intrinsics.S("evChargersAvailabilityLastUpdated");
                    throw null;
                }
                textView6.setVisibility(8);
                RecyclerView recyclerView11 = this.zzh;
                if (recyclerView11 == null) {
                    Intrinsics.S("fuelOptions");
                    throw null;
                }
                recyclerView11.setVisibility(0);
                View view3 = this.zzj;
                if (view3 == null) {
                    Intrinsics.S("typeSpecificInfoDivider");
                    throw null;
                }
                view3.setVisibility(0);
                recyclerView = this.zzh;
                if (recyclerView == null) {
                    Intrinsics.S("fuelOptions");
                    throw null;
                }
            }
        }
        TextView textView7 = this.zzk;
        if (textView7 == null) {
            Intrinsics.S("addressText");
            throw th;
        }
        zzl(textView7, place.getFormattedAddress());
        ImageView imageView = this.zzl;
        if (imageView == null) {
            Intrinsics.S("addressIcon");
            throw th;
        }
        zzl(imageView, place.getFormattedAddress());
        if (zzg()) {
            Context contextRequireContext2 = requireContext();
            Intrinsics.o(contextRequireContext2, "requireContext(...)");
            Zzc = zzag.zzc(place, contextRequireContext2);
        } else {
            Zzc = th;
        }
        if (zzg()) {
            zzbj zzbjVar3 = this.zzb;
            if (zzbjVar3 == null) {
                Intrinsics.S("viewModel");
                throw th;
            }
            zzpp zzppVarZze3 = zzbjVar3.zze();
            ?? Zza = (zzppVarZze3 == null || (zzedVarZzb2 = zzppVarZze3.zzb()) == null) ? th : zzedVarZzb2.zza();
            Context contextRequireContext3 = requireContext();
            Intrinsics.o(contextRequireContext3, "requireContext(...)");
            Zzb = zzag.zzb(place, Zza, contextRequireContext3);
        } else {
            Zzb = th;
        }
        TextView textView8 = this.zzm;
        if (textView8 == null) {
            Intrinsics.S("openStatus");
            throw th;
        }
        zzl(textView8, Zzc);
        TextView textView9 = this.zzm;
        if (textView9 == null) {
            Intrinsics.S("openStatus");
            throw th;
        }
        Context contextRequireContext4 = requireContext();
        Intrinsics.o(contextRequireContext4, "requireContext(...)");
        textView9.setTextColor(zzag.zza(place, contextRequireContext4, zzf()));
        TextView textView10 = this.zzo;
        if (textView10 == null) {
            Intrinsics.S("nextOpenCloseTime");
            throw th;
        }
        zzl(textView10, Zzb);
        TextView textView11 = this.zzm;
        if (textView11 == null) {
            Intrinsics.S("openStatus");
            throw th;
        }
        if (textView11.getVisibility() != 0) {
            TextView textView12 = this.zzn;
            if (textView12 == null) {
                Intrinsics.S("openStatusAndTimeSpacer");
                throw th;
            }
            textView12.setVisibility(8);
        } else {
            TextView textView13 = this.zzo;
            if (textView13 == null) {
                Intrinsics.S("nextOpenCloseTime");
                throw th;
            }
            if (textView13.getVisibility() == 0) {
                TextView textView14 = this.zzn;
                if (textView14 == null) {
                    Intrinsics.S("openStatusAndTimeSpacer");
                    throw th;
                }
                textView14.setVisibility(0);
            }
        }
        ImageView imageView2 = this.zzr;
        if (imageView2 == null) {
            Intrinsics.S("openHoursIcon");
            throw th;
        }
        zzl(imageView2, Zzc);
        OpeningHours currentOpeningHours = place.getCurrentOpeningHours();
        ?? weekdayText = currentOpeningHours != null ? currentOpeningHours.getWeekdayText() : th;
        Collection collection = (Collection) weekdayText;
        if (collection == null || collection.isEmpty() || Zzc == 0 || Zzc.length() == 0) {
            ImageView imageView3 = this.zzp;
            if (imageView3 == null) {
                Intrinsics.S("expandOpenHours");
                throw th;
            }
            imageView3.setVisibility(8);
        } else {
            ImageView imageView4 = this.zzp;
            if (imageView4 == null) {
                Intrinsics.S("expandOpenHours");
                throw th;
            }
            imageView4.setVisibility(0);
            RecyclerView recyclerView12 = this.zzq;
            if (recyclerView12 == null) {
                Intrinsics.S("expandedOpenHours");
                throw th;
            }
            recyclerView12.p2(new LinearLayoutManager(requireContext()));
            RecyclerView recyclerView13 = this.zzq;
            if (recyclerView13 == null) {
                Intrinsics.S("expandedOpenHours");
                throw th;
            }
            recyclerView13.f2(new zzw(weekdayText));
            ImageView imageView5 = this.zzp;
            if (imageView5 == null) {
                Intrinsics.S("expandOpenHours");
                throw th;
            }
            imageView5.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzaj
                @Override // android.view.View.OnClickListener
                public final /* synthetic */ void onClick(View view4) {
                    zzao.zze(this.zza, view4);
                }
            });
        }
        TextView textView15 = this.zzu;
        if (textView15 == null) {
            Intrinsics.S("phoneText");
            throw th;
        }
        zzl(textView15, place.getInternationalPhoneNumber());
        ImageView imageView6 = this.zzv;
        if (imageView6 == null) {
            Intrinsics.S("phoneIcon");
            throw th;
        }
        zzl(imageView6, place.getInternationalPhoneNumber());
        TextView textView16 = this.zzu;
        if (textView16 == null) {
            Intrinsics.S("phoneText");
            throw th;
        }
        if (textView16.getVisibility() == 0) {
            TextView textView17 = this.zzu;
            if (textView17 == null) {
                Intrinsics.S("phoneText");
                throw th;
            }
            textView17.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzak
                @Override // android.view.View.OnClickListener
                public final /* synthetic */ void onClick(View view4) {
                    zzao.zzk(place, this, view4);
                }
            });
            TextView textView18 = this.zzu;
            if (textView18 == null) {
                Intrinsics.S("phoneText");
                throw th;
            }
            zzol.zzb(textView18);
        }
        TextView textView19 = this.zzs;
        if (textView19 == null) {
            Intrinsics.S("websiteText");
            throw th;
        }
        Uri websiteUri = place.getWebsiteUri();
        zzl(textView19, websiteUri != null ? websiteUri.getHost() : th);
        ImageView imageView7 = this.zzt;
        if (imageView7 == null) {
            Intrinsics.S("websiteIcon");
            throw th;
        }
        Uri websiteUri2 = place.getWebsiteUri();
        zzl(imageView7, websiteUri2 != null ? websiteUri2.toString() : th);
        TextView textView20 = this.zzs;
        if (textView20 == null) {
            Intrinsics.S("websiteText");
            throw th;
        }
        textView20.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzah
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view4) {
                this.zza.zzi(place.getWebsiteUri());
            }
        });
        TextView textView21 = this.zzs;
        if (textView21 == null) {
            Intrinsics.S("websiteText");
            throw th;
        }
        zzol.zzb(textView21);
        TextView textView22 = this.zzw;
        if (textView22 == null) {
            Intrinsics.S("plusCodeText");
            throw th;
        }
        PlusCode plusCode = place.getPlusCode();
        zzl(textView22, plusCode != null ? plusCode.getCompoundCode() : th);
        ImageView imageView8 = this.zzx;
        if (imageView8 == null) {
            Intrinsics.S("plusCodeIcon");
            throw th;
        }
        PlusCode plusCode2 = place.getPlusCode();
        zzl(imageView8, plusCode2 != null ? plusCode2.getCompoundCode() : th);
        if (recyclerView != null) {
            recyclerView.post(new Runnable() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzai
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzj();
                }
            });
        } else {
            zzj();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzi(Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        try {
            requireContext().startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Context contextRequireContext = requireContext();
            Intrinsics.o(contextRequireContext, "requireContext(...)");
            new zzph(contextRequireContext, zzf()).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzj() {
        zzbj zzbjVar = this.zzb;
        if (zzbjVar != null) {
            zzbjVar.zzh();
        } else {
            Intrinsics.S("viewModel");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzk(Place place, zzao zzaoVar, View view) {
        try {
            zzaoVar.startActivity(new Intent("android.intent.action.DIAL", Uri.parse("tel:".concat(String.valueOf(place.getInternationalPhoneNumber())))));
        } catch (ActivityNotFoundException unused) {
        }
    }

    private static final void zzl(View view, CharSequence charSequence) {
        if (charSequence == null || StringsKt.O3(charSequence)) {
            view.setVisibility(8);
            return;
        }
        if (view instanceof TextView) {
            ((TextView) view).setText(charSequence);
        }
        view.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(@m Bundle bundle) {
        super.onCreate(bundle);
        Fragment fragmentRequireParentFragment = requireParentFragment();
        Intrinsics.o(fragmentRequireParentFragment, "requireParentFragment(...)");
        Application application = requireActivity().getApplication();
        Intrinsics.o(application, "getApplication(...)");
        this.zzb = (zzbj) new k2(fragmentRequireParentFragment, zzau.zza(application)).c(zzbj.class);
    }

    @Override // androidx.fragment.app.Fragment
    @l
    public final View onCreateView(@l LayoutInflater inflater, @m ViewGroup viewGroup, @m Bundle bundle) {
        Intrinsics.p(inflater, "inflater");
        boolean z10 = requireArguments().getBoolean("arg-opening-hours-requested");
        KProperty<?>[] kPropertyArr = zza;
        this.zzd.b(this, kPropertyArr[1], Boolean.valueOf(z10));
        int i10 = requireArguments().getInt("arg-theme-res-id");
        this.zzc.b(this, kPropertyArr[0], Integer.valueOf(i10));
        View viewInflate = inflater.cloneInContext(new ContextThemeWrapper(getContext(), zzf())).inflate(R.layout.place_details_overview_fragment, viewGroup, false);
        Intrinsics.o(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(@l View view, @m Bundle bundle) {
        Intrinsics.p(view, "view");
        super.onViewCreated(view, bundle);
        this.zzf = (RecyclerView) view.findViewById(R.id.ev_charging_options);
        this.zzg = (TextView) view.findViewById(R.id.ev_chargers_availability_last_updated);
        this.zzh = (RecyclerView) view.findViewById(R.id.fuel_options);
        this.zzi = (TextView) view.findViewById(R.id.stale_fuel_prices_message);
        this.zzj = view.findViewById(R.id.type_specific_info_divider);
        this.zzk = (TextView) view.findViewById(R.id.address_text);
        this.zzl = (ImageView) view.findViewById(R.id.address_icon);
        this.zzu = (TextView) view.findViewById(R.id.phone_text);
        this.zzv = (ImageView) view.findViewById(R.id.phone_icon);
        this.zzs = (TextView) view.findViewById(R.id.website_text);
        this.zzt = (ImageView) view.findViewById(R.id.website_icon);
        this.zzw = (TextView) view.findViewById(R.id.plus_code_text);
        this.zzx = (ImageView) view.findViewById(R.id.plus_code_icon);
        this.zzm = (TextView) view.findViewById(R.id.open_status);
        this.zzn = (TextView) view.findViewById(R.id.open_status_and_time_spacer);
        this.zzo = (TextView) view.findViewById(R.id.next_open_or_close_time);
        this.zzp = (ImageView) view.findViewById(R.id.expand_open_hours);
        this.zzq = (RecyclerView) view.findViewById(R.id.expanded_open_hours);
        this.zzr = (ImageView) view.findViewById(R.id.open_hours_icon);
        Context contextRequireContext = requireContext();
        Intrinsics.o(contextRequireContext, "requireContext(...)");
        this.zze = new zzr(contextRequireContext, zzf(), view);
        zzbj zzbjVar = this.zzb;
        if (zzbjVar != null) {
            zzbjVar.zza().k(getViewLifecycleOwner(), new zzam(new zzal(this)));
        } else {
            Intrinsics.S("viewModel");
            throw null;
        }
    }
}