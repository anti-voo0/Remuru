package com.google.android.libraries.places.internal;

import android.graphics.Color;
import android.net.Uri;
import androidx.annotation.q0;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.libraries.places.api.model.AccessibilityOptions;
import com.google.android.libraries.places.api.model.AddressComponent;
import com.google.android.libraries.places.api.model.AddressComponents;
import com.google.android.libraries.places.api.model.AuthorAttribution;
import com.google.android.libraries.places.api.model.AuthorAttributions;
import com.google.android.libraries.places.api.model.ConnectorAggregation;
import com.google.android.libraries.places.api.model.ConsumerAlert;
import com.google.android.libraries.places.api.model.ConsumerAlertDetails;
import com.google.android.libraries.places.api.model.ContentBlock;
import com.google.android.libraries.places.api.model.DayOfWeek;
import com.google.android.libraries.places.api.model.EVChargeOptions;
import com.google.android.libraries.places.api.model.EVConnectorType;
import com.google.android.libraries.places.api.model.EvChargeAmenitySummary;
import com.google.android.libraries.places.api.model.FuelOptions;
import com.google.android.libraries.places.api.model.FuelPrice;
import com.google.android.libraries.places.api.model.GenerativeSummary;
import com.google.android.libraries.places.api.model.LocalDate;
import com.google.android.libraries.places.api.model.LocalTime;
import com.google.android.libraries.places.api.model.Money;
import com.google.android.libraries.places.api.model.NeighborhoodSummary;
import com.google.android.libraries.places.api.model.OpeningHours;
import com.google.android.libraries.places.api.model.ParkingOptions;
import com.google.android.libraries.places.api.model.PaymentOptions;
import com.google.android.libraries.places.api.model.Period;
import com.google.android.libraries.places.api.model.PhotoMetadata;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.PlusCode;
import com.google.android.libraries.places.api.model.Review;
import com.google.android.libraries.places.api.model.ReviewSummary;
import com.google.android.libraries.places.api.model.SpecialDay;
import com.google.android.libraries.places.api.model.SubDestination;
import com.google.android.libraries.places.api.model.TimeOfWeek;
import com.google.common.base.o0;
import com.google.common.collect.k6;
import com.google.common.collect.m6;
import com.google.common.collect.n7;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzje {
    private final m6 zza;
    private final m6 zzb;
    private final m6 zzc;
    private final m6 zzd;

    zzje() {
        m6.b bVar = new m6.b();
        bVar.i(zzayu.OPERATIONAL, Place.BusinessStatus.OPERATIONAL);
        bVar.i(zzayu.CLOSED_TEMPORARILY, Place.BusinessStatus.CLOSED_TEMPORARILY);
        bVar.i(zzayu.CLOSED_PERMANENTLY, Place.BusinessStatus.CLOSED_PERMANENTLY);
        this.zza = bVar.d();
        m6.b bVar2 = new m6.b();
        bVar2.i(zzazq.ACCESS, OpeningHours.HoursType.ACCESS);
        bVar2.i(zzazq.BREAKFAST, OpeningHours.HoursType.BREAKFAST);
        bVar2.i(zzazq.BRUNCH, OpeningHours.HoursType.BRUNCH);
        bVar2.i(zzazq.DELIVERY, OpeningHours.HoursType.DELIVERY);
        bVar2.i(zzazq.DINNER, OpeningHours.HoursType.DINNER);
        bVar2.i(zzazq.DRIVE_THROUGH, OpeningHours.HoursType.DRIVE_THROUGH);
        bVar2.i(zzazq.HAPPY_HOUR, OpeningHours.HoursType.HAPPY_HOUR);
        bVar2.i(zzazq.KITCHEN, OpeningHours.HoursType.KITCHEN);
        bVar2.i(zzazq.LUNCH, OpeningHours.HoursType.LUNCH);
        bVar2.i(zzazq.ONLINE_SERVICE_HOURS, OpeningHours.HoursType.ONLINE_SERVICE_HOURS);
        bVar2.i(zzazq.PICKUP, OpeningHours.HoursType.PICKUP);
        bVar2.i(zzazq.SENIOR_HOURS, OpeningHours.HoursType.SENIOR_HOURS);
        bVar2.i(zzazq.TAKEOUT, OpeningHours.HoursType.TAKEOUT);
        this.zzb = bVar2.d();
        m6.b bVar3 = new m6.b();
        bVar3.i(zzaxv.EV_CONNECTOR_TYPE_UNSPECIFIED, EVConnectorType.EV_CONNECTOR_TYPE_UNSPECIFIED);
        bVar3.i(zzaxv.EV_CONNECTOR_TYPE_OTHER, EVConnectorType.EV_CONNECTOR_TYPE_OTHER);
        bVar3.i(zzaxv.EV_CONNECTOR_TYPE_J1772, EVConnectorType.EV_CONNECTOR_TYPE_J1772);
        bVar3.i(zzaxv.EV_CONNECTOR_TYPE_TYPE_2, EVConnectorType.EV_CONNECTOR_TYPE_TYPE_2);
        bVar3.i(zzaxv.EV_CONNECTOR_TYPE_CHADEMO, EVConnectorType.EV_CONNECTOR_TYPE_CHADEMO);
        bVar3.i(zzaxv.EV_CONNECTOR_TYPE_CCS_COMBO_1, EVConnectorType.EV_CONNECTOR_TYPE_CCS_COMBO_1);
        bVar3.i(zzaxv.EV_CONNECTOR_TYPE_CCS_COMBO_2, EVConnectorType.EV_CONNECTOR_TYPE_CCS_COMBO_2);
        bVar3.i(zzaxv.EV_CONNECTOR_TYPE_TESLA, EVConnectorType.EV_CONNECTOR_TYPE_TESLA);
        bVar3.i(zzaxv.EV_CONNECTOR_TYPE_UNSPECIFIED_GB_T, EVConnectorType.EV_CONNECTOR_TYPE_UNSPECIFIED_GB_T);
        bVar3.i(zzaxv.EV_CONNECTOR_TYPE_UNSPECIFIED_WALL_OUTLET, EVConnectorType.EV_CONNECTOR_TYPE_UNSPECIFIED_WALL_OUTLET);
        this.zzc = bVar3.d();
        m6.b bVar4 = new m6.b();
        bVar4.i(zzaxy.FUEL_TYPE_UNSPECIFIED, FuelPrice.FuelType.FUEL_TYPE_UNSPECIFIED);
        bVar4.i(zzaxy.DIESEL, FuelPrice.FuelType.DIESEL);
        bVar4.i(zzaxy.REGULAR_UNLEADED, FuelPrice.FuelType.REGULAR_UNLEADED);
        bVar4.i(zzaxy.MIDGRADE, FuelPrice.FuelType.MIDGRADE);
        bVar4.i(zzaxy.PREMIUM, FuelPrice.FuelType.PREMIUM);
        bVar4.i(zzaxy.SP91, FuelPrice.FuelType.SP91);
        bVar4.i(zzaxy.SP91_E10, FuelPrice.FuelType.SP91_E10);
        bVar4.i(zzaxy.SP92, FuelPrice.FuelType.SP92);
        bVar4.i(zzaxy.SP95, FuelPrice.FuelType.SP95);
        bVar4.i(zzaxy.SP95_E10, FuelPrice.FuelType.SP95_E10);
        bVar4.i(zzaxy.SP98, FuelPrice.FuelType.SP98);
        bVar4.i(zzaxy.SP99, FuelPrice.FuelType.SP99);
        bVar4.i(zzaxy.SP100, FuelPrice.FuelType.SP100);
        bVar4.i(zzaxy.LPG, FuelPrice.FuelType.LPG);
        bVar4.i(zzaxy.E80, FuelPrice.FuelType.E80);
        bVar4.i(zzaxy.E85, FuelPrice.FuelType.E85);
        bVar4.i(zzaxy.METHANE, FuelPrice.FuelType.METHANE);
        bVar4.i(zzaxy.BIO_DIESEL, FuelPrice.FuelType.BIO_DIESEL);
        bVar4.i(zzaxy.TRUCK_DIESEL, FuelPrice.FuelType.TRUCK_DIESEL);
        this.zzd = bVar4.d();
    }

    @q0
    private final List zzf(List list) throws ApiException {
        if (list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(zzg((zzazt) it.next()));
        }
        return arrayList;
    }

    private final OpeningHours zzg(zzazt zzaztVar) throws ApiException {
        OpeningHours.Builder builder = OpeningHours.builder();
        List listZzd = zzaztVar.zzd();
        ArrayList arrayList = new ArrayList();
        Iterator it = listZzd.iterator();
        while (true) {
            TimeOfWeek timeOfWeekZzu = null;
            if (!it.hasNext()) {
                break;
            }
            zzazp zzazpVar = (zzazp) it.next();
            Period.Builder builder2 = Period.builder();
            builder2.setOpen(zzazpVar.zza() ? zzu(zzazpVar.zzc()) : null);
            if (zzazpVar.zzd()) {
                timeOfWeekZzu = zzu(zzazpVar.zze());
            }
            builder2.setClose(timeOfWeekZzu);
            arrayList.add(builder2.build());
        }
        builder.setPeriods(arrayList);
        builder.setWeekdayText(zzaztVar.zze());
        Object obj = this.zzb.get(zzaztVar.zzf());
        if (obj == null) {
            obj = null;
        }
        builder.setHoursType((OpeningHours.HoursType) obj);
        List listZzg = zzaztVar.zzg();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listZzg.iterator();
        while (it2.hasNext()) {
            try {
                SpecialDay.Builder builder3 = SpecialDay.builder(zzo(((zzazs) it2.next()).zza()));
                builder3.setExceptional(true);
                arrayList2.add(builder3.build());
            } catch (IllegalArgumentException e10) {
                throw zzh(String.format("Special day is not properly defined: %s", e10.getMessage()));
            }
        }
        builder.setSpecialDays(arrayList2);
        builder.zza(zzaztVar.zza() ? Boolean.valueOf(zzaztVar.zzc()) : null);
        builder.zzb(zzaztVar.zzh() ? zzj(zzaztVar.zzi()) : null);
        builder.zzc(zzaztVar.zzj() ? zzj(zzaztVar.zzk()) : null);
        return builder.build();
    }

    private static final ApiException zzh(String str) {
        return new ApiException(new Status(8, "Unexpected server error: ".concat(String.valueOf(str))));
    }

    @q0
    private static final String zzi(String str) {
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    private static final Instant zzj(zzbfs zzbfsVar) {
        return Instant.ofEpochSecond(zzbfsVar.zzc(), zzbfsVar.zze());
    }

    private static final Place.BooleanPlaceAttributeValue zzk(boolean z10, boolean z11) {
        return !z10 ? Place.BooleanPlaceAttributeValue.UNKNOWN : z11 ? Place.BooleanPlaceAttributeValue.TRUE : Place.BooleanPlaceAttributeValue.FALSE;
    }

    private static final String zzl(String str) {
        return str.startsWith("//") ? "https:".concat(str) : str;
    }

    private static final Instant zzm(zzbfs zzbfsVar) {
        return Instant.ofEpochSecond(zzbfsVar.zzc(), zzbfsVar.zze());
    }

    private static final LatLng zzn(zzbhp zzbhpVar) {
        return new LatLng(zzbhpVar.zzc(), zzbhpVar.zze());
    }

    private static final LocalDate zzo(zzbhn zzbhnVar) {
        return LocalDate.newInstance(zzbhnVar.zzc(), zzbhnVar.zze(), zzbhnVar.zzf());
    }

    private static final Money zzp(zzbht zzbhtVar) {
        return Money.newInstance(zzbhtVar.zzc(), Long.valueOf(zzbhtVar.zze()), Integer.valueOf(zzbhtVar.zzf()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String zzq(String str, String str2) {
        zzxf zzxfVar = new zzxf("a");
        int i10 = zzxi.zza;
        zzxfVar.zza(zzxi.zza(str, zzxh.zza));
        zzxfVar.zzb(str2);
        return zzxfVar.zzc().zza();
    }

    @q0
    private static final Uri zzr(String str) {
        if (str.isEmpty()) {
            return null;
        }
        return Uri.parse(str);
    }

    private static final AuthorAttribution zzs(zzawc zzawcVar) throws ApiException {
        String strZza = zzawcVar.zza();
        if (strZza.isEmpty()) {
            throw zzh("Author name not provided for an AuthorAttribution result.");
        }
        AuthorAttribution.Builder builder = AuthorAttribution.builder(strZza);
        builder.setUri(zzi(zzawcVar.zzc()));
        builder.setPhotoUri(zzi(zzawcVar.zzd()));
        return builder.build();
    }

    private static final ContentBlock zzt(zzaxa zzaxaVar) {
        ContentBlock.Builder builder = ContentBlock.builder();
        builder.setContent(zzi(zzaxaVar.zza().zzc()));
        builder.setContentLanguageCode(zzi(zzaxaVar.zza().zze()));
        builder.setReferencedPlaceResourceNames(zzaxaVar.zzc().isEmpty() ? null : zzaxaVar.zzc());
        builder.setReferencedPlaceIds(zzaxaVar.zzc().isEmpty() ? null : (k6) zzaxaVar.zzc().stream().map(zzjd.zza).collect(k6.m0()));
        return builder.build();
    }

    private static final TimeOfWeek zzu(zzazo zzazoVar) throws ApiException {
        DayOfWeek dayOfWeek;
        int iZza = zzazoVar.zza();
        LocalTime localTimeNewInstance = LocalTime.newInstance(zzazoVar.zzc(), zzazoVar.zzd());
        LocalDate localDateZzo = zzazoVar.zze() ? zzo(zzazoVar.zzf()) : null;
        switch (iZza) {
            case 0:
                dayOfWeek = DayOfWeek.SUNDAY;
                break;
            case 1:
                dayOfWeek = DayOfWeek.MONDAY;
                break;
            case 2:
                dayOfWeek = DayOfWeek.TUESDAY;
                break;
            case 3:
                dayOfWeek = DayOfWeek.WEDNESDAY;
                break;
            case 4:
                dayOfWeek = DayOfWeek.THURSDAY;
                break;
            case 5:
                dayOfWeek = DayOfWeek.FRIDAY;
                break;
            case 6:
                dayOfWeek = DayOfWeek.SATURDAY;
                break;
            default:
                throw zzh("Day of week must an integer between 0 and 6");
        }
        TimeOfWeek.Builder builder = TimeOfWeek.builder(dayOfWeek, localTimeNewInstance);
        builder.setDate(localDateZzo);
        builder.setTruncated(zzazoVar.zzg());
        return builder.build();
    }

    final Place zza(zzbae zzbaeVar) throws ApiException {
        AddressComponents addressComponentsNewInstance;
        ConsumerAlert consumerAlertBuild;
        EvChargeAmenitySummary evChargeAmenitySummaryBuild;
        EVChargeOptions eVChargeOptionsNewInstance;
        GenerativeSummary generativeSummaryBuild;
        Integer numValueOf;
        NeighborhoodSummary neighborhoodSummaryBuild;
        ArrayList arrayList;
        AuthorAttributions authorAttributionsNewInstance;
        PlusCode plusCodeBuild;
        com.google.android.libraries.places.api.model.zzga zzgaVarZzc;
        ReviewSummary reviewSummaryBuild;
        ArrayList arrayList2;
        ArrayList arrayList3;
        LatLngBounds latLngBounds;
        ConsumerAlertDetails consumerAlertDetailsBuild;
        Place.Builder builder = Place.builder();
        zzaym zzaymVarZzaO = zzbaeVar.zzaO();
        AccessibilityOptions.Builder builder2 = AccessibilityOptions.builder();
        builder2.setWheelchairAccessibleParking(zzk(zzaymVarZzaO.zza(), zzaymVarZzaO.zzc()));
        builder2.setWheelchairAccessibleEntrance(zzk(zzaymVarZzaO.zzd(), zzaymVarZzaO.zze()));
        builder2.setWheelchairAccessibleRestroom(zzk(zzaymVarZzaO.zzf(), zzaymVarZzaO.zzg()));
        builder2.setWheelchairAccessibleSeating(zzk(zzaymVarZzaO.zzh(), zzaymVarZzaO.zzi()));
        builder.setAccessibilityOptions(builder2.build());
        List<zzayo> listZzn = zzbaeVar.zzn();
        if (listZzn.isEmpty()) {
            addressComponentsNewInstance = null;
        } else {
            ArrayList arrayList4 = new ArrayList();
            for (zzayo zzayoVar : listZzn) {
                try {
                    AddressComponent.Builder builder3 = AddressComponent.builder(zzayoVar.zza(), zzayoVar.zzd());
                    builder3.setShortName(zzi(zzayoVar.zzc()));
                    arrayList4.add(builder3.build());
                } catch (IllegalArgumentException e10) {
                    throw zzh(String.format("AddressComponent is not properly defined: %s.", e10.getMessage()));
                }
            }
            addressComponentsNewInstance = AddressComponents.newInstance(arrayList4);
        }
        builder.setAddressComponents(addressComponentsNewInstance);
        String strZzD = zzbaeVar.zzD();
        builder.setAdrFormatAddress(strZzD.isEmpty() ? null : zzxg.zza(strZzD).zza());
        builder.setAllowsDogs(zzk(zzbaeVar.zzaD(), zzbaeVar.zzaE()));
        List listZzG = zzbaeVar.zzG();
        builder.setAttributions(listZzG.isEmpty() ? null : (List) listZzG.stream().map(new Function(this) { // from class: com.google.android.libraries.places.internal.zzja
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                zzays zzaysVar = (zzays) obj;
                return zzje.zzq(zzje.zzl(zzaysVar.zzc()), zzaysVar.zza());
            }
        }).collect(k6.m0()));
        Object obj = this.zza.get(zzbaeVar.zzE());
        if (obj == null) {
            obj = null;
        }
        builder.setBusinessStatus((Place.BusinessStatus) obj);
        if (zzbaeVar.zzbe()) {
            zzaza zzazaVarZzbf = zzbaeVar.zzbf();
            ConsumerAlert.Builder builder4 = ConsumerAlert.builder();
            builder4.setOverview(zzi(zzazaVarZzbf.zza()));
            if (zzazaVarZzbf.zzc()) {
                zzayz zzayzVarZzd = zzazaVarZzbf.zzd();
                ConsumerAlertDetails.Builder builder5 = ConsumerAlertDetails.builder();
                builder5.setTitle(zzi(zzayzVarZzd.zza()));
                builder5.setDescription(zzi(zzayzVarZzd.zzc()));
                builder5.setAboutLinkTitle(zzi(zzayzVarZzd.zzd().zza()));
                builder5.setAboutLinkUri(zzr(zzayzVarZzd.zzd().zzc()));
                consumerAlertDetailsBuild = builder5.build();
            } else {
                consumerAlertDetailsBuild = null;
            }
            builder4.setDetails(consumerAlertDetailsBuild);
            builder4.setLanguageCode(zzi(zzazaVarZzbf.zze()));
            consumerAlertBuild = builder4.build();
        } else {
            consumerAlertBuild = null;
        }
        builder.setConsumerAlert(consumerAlertBuild);
        builder.setCurbsidePickup(zzk(zzbaeVar.zzR(), zzbaeVar.zzS()));
        builder.setCurrentOpeningHours(zzbaeVar.zzaj() ? zzg(zzbaeVar.zzak()) : null);
        builder.setCurrentSecondaryOpeningHours(zzf(zzbaeVar.zzal()));
        builder.setDelivery(zzk(zzbaeVar.zzN(), zzbaeVar.zzO()));
        builder.setDineIn(zzk(zzbaeVar.zzP(), zzbaeVar.zzQ()));
        builder.setDisplayName(zzbaeVar.zzd() ? zzi(zzbaeVar.zze().zzc()) : null);
        builder.setDisplayNameLanguageCode(zzbaeVar.zzd() ? zzi(zzbaeVar.zze().zze()) : null);
        builder.setEditorialSummary(zzbaeVar.zzan() ? zzi(zzbaeVar.zzao().zzc()) : null);
        builder.setEditorialSummaryLanguageCode(zzbaeVar.zzan() ? zzi(zzbaeVar.zzao().zze()) : null);
        if (zzbaeVar.zzba()) {
            zzaze zzazeVarZzbb = zzbaeVar.zzbb();
            EvChargeAmenitySummary.Builder builder6 = EvChargeAmenitySummary.builder(zzt(zzazeVarZzbb.zza()));
            builder6.setCoffee(zzazeVarZzbb.zzc() ? zzt(zzazeVarZzbb.zzd()) : null);
            builder6.setRestaurant(zzazeVarZzbb.zze() ? zzt(zzazeVarZzbb.zzf()) : null);
            builder6.setStore(zzazeVarZzbb.zzg() ? zzt(zzazeVarZzbb.zzh()) : null);
            builder6.setFlagContentUri(zzr(zzazeVarZzbb.zzi()));
            builder6.setDisclosureText(zzi(zzazeVarZzbb.zzj().zzc()));
            builder6.setDisclosureTextLanguageCode(zzi(zzazeVarZzbb.zzj().zze()));
            evChargeAmenitySummaryBuild = builder6.build();
        } else {
            evChargeAmenitySummaryBuild = null;
        }
        builder.setEvChargeAmenitySummary(evChargeAmenitySummaryBuild);
        if (zzbaeVar.zzaR()) {
            zzaxu zzaxuVarZzaS = zzbaeVar.zzaS();
            eVChargeOptionsNewInstance = EVChargeOptions.newInstance(Integer.valueOf(zzaxuVarZzaS.zza()), (k6) zzaxuVarZzaS.zzc().stream().map(new Function() { // from class: com.google.android.libraries.places.internal.zzjc
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj2) {
                    return this.zza.zzc((zzaxr) obj2);
                }
            }).collect(k6.m0()));
        } else {
            eVChargeOptionsNewInstance = null;
        }
        builder.setEvChargeOptions(eVChargeOptionsNewInstance);
        builder.setFormattedAddress(zzi(zzbaeVar.zzl()));
        builder.setFuelOptions(zzbaeVar.zzaP() ? FuelOptions.newInstance((k6) zzbaeVar.zzaQ().zza().stream().map(new Function() { // from class: com.google.android.libraries.places.internal.zzjb
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj2) {
                return this.zza.zzb((zzaxz) obj2);
            }
        }).collect(k6.m0())) : null);
        if (zzbaeVar.zzaT()) {
            zzazg zzazgVarZzaU = zzbaeVar.zzaU();
            GenerativeSummary.Builder builder7 = GenerativeSummary.builder();
            builder7.setOverview(zzazgVarZzaU.zza() ? zzi(zzazgVarZzaU.zzc().zzc()) : null);
            builder7.setOverviewLanguageCode(zzazgVarZzaU.zza() ? zzi(zzazgVarZzaU.zzc().zze()) : null);
            builder7.setFlagContentUri(zzr(zzazgVarZzaU.zzd()));
            builder7.setDisclosureText(zzazgVarZzaU.zze() ? zzi(zzazgVarZzaU.zzf().zzc()) : null);
            builder7.setDisclosureTextLanguageCode(zzazgVarZzaU.zze() ? zzi(zzazgVarZzaU.zzf().zze()) : null);
            generativeSummaryBuild = builder7.build();
        } else {
            generativeSummaryBuild = null;
        }
        builder.setGenerativeSummary(generativeSummaryBuild);
        builder.setGoodForChildren(zzk(zzbaeVar.zzaB(), zzbaeVar.zzaC()));
        builder.setGoodForGroups(zzk(zzbaeVar.zzaH(), zzbaeVar.zzaI()));
        builder.setGoodForWatchingSports(zzk(zzbaeVar.zzaJ(), zzbaeVar.zzaK()));
        builder.setGoogleMapsUri(zzr(zzbaeVar.zzv()));
        String strZzK = zzbaeVar.zzK();
        if (strZzK.isEmpty()) {
            numValueOf = null;
        } else {
            try {
                numValueOf = Integer.valueOf(Color.parseColor(strZzK));
            } catch (IllegalArgumentException unused) {
                numValueOf = null;
            }
        }
        builder.setIconBackgroundColor(numValueOf);
        String strZzJ = zzbaeVar.zzJ();
        builder.setIconMaskUrl(!strZzJ.isEmpty() ? strZzJ.concat(".png") : null);
        builder.setId(zzi(zzbaeVar.zzc()));
        builder.setInternationalPhoneNumber(zzi(zzbaeVar.zzk()));
        builder.setLiveMusic(zzk(zzbaeVar.zzar(), zzbaeVar.zzas()));
        builder.setLocation(zzbaeVar.zzq() ? zzn(zzbaeVar.zzr()) : null);
        builder.setMenuForChildren(zzk(zzbaeVar.zzat(), zzbaeVar.zzau()));
        builder.setNationalPhoneNumber(zzi(zzbaeVar.zzj()));
        if (zzbaeVar.zzbc()) {
            zzazk zzazkVarZzbd = zzbaeVar.zzbd();
            NeighborhoodSummary.Builder builder8 = NeighborhoodSummary.builder();
            builder8.setOverview(zzazkVarZzbd.zza() ? zzt(zzazkVarZzbd.zzc()) : null);
            builder8.setDescription(zzazkVarZzbd.zzd() ? zzt(zzazkVarZzbd.zze()) : null);
            builder8.setFlagContentUri(zzr(zzazkVarZzbd.zzf()));
            builder8.setDisclosureText(zzi(zzazkVarZzbd.zzg().zzc()));
            builder8.setDisclosureTextLanguageCode(zzi(zzazkVarZzbd.zzg().zze()));
            neighborhoodSummaryBuild = builder8.build();
        } else {
            neighborhoodSummaryBuild = null;
        }
        builder.setNeighborhoodSummary(neighborhoodSummaryBuild);
        builder.setOpeningHours(zzbaeVar.zzy() ? zzg(zzbaeVar.zzz()) : null);
        builder.setOutdoorSeating(zzk(zzbaeVar.zzap(), zzbaeVar.zzaq()));
        zzazv zzazvVarZzaM = zzbaeVar.zzaM();
        ParkingOptions.Builder builder9 = ParkingOptions.builder();
        builder9.setFreeParkingLot(zzk(zzazvVarZzaM.zza(), zzazvVarZzaM.zzc()));
        builder9.setPaidParkingLot(zzk(zzazvVarZzaM.zzd(), zzazvVarZzaM.zze()));
        builder9.setFreeStreetParking(zzk(zzazvVarZzaM.zzf(), zzazvVarZzaM.zzg()));
        builder9.setPaidStreetParking(zzk(zzazvVarZzaM.zzh(), zzazvVarZzaM.zzi()));
        builder9.setValetParking(zzk(zzazvVarZzaM.zzj(), zzazvVarZzaM.zzk()));
        builder9.setFreeGarageParking(zzk(zzazvVarZzaM.zzl(), zzazvVarZzaM.zzm()));
        builder9.setPaidGarageParking(zzk(zzazvVarZzaM.zzn(), zzazvVarZzaM.zzo()));
        builder.setParkingOptions(builder9.build());
        zzazx zzazxVarZzaL = zzbaeVar.zzaL();
        PaymentOptions.Builder builder10 = PaymentOptions.builder();
        builder10.setAcceptsCreditCards(zzk(zzazxVarZzaL.zza(), zzazxVarZzaL.zzc()));
        builder10.setAcceptsDebitCards(zzk(zzazxVarZzaL.zzd(), zzazxVarZzaL.zze()));
        builder10.setAcceptsCashOnly(zzk(zzazxVarZzaL.zzf(), zzazxVarZzaL.zzg()));
        builder10.setAcceptsNfc(zzk(zzazxVarZzaL.zzh(), zzazxVarZzaL.zzi()));
        builder.setPaymentOptions(builder10.build());
        List<zzayi> listZzC = zzbaeVar.zzC();
        if (listZzC.isEmpty()) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (zzayi zzayiVar : listZzC) {
                String strZza = zzayiVar.zza();
                if (strZza.isEmpty() || strZza.split("/").length != 4) {
                    throw zzh("Photo reference not provided for a PhotoMetadata result.");
                }
                PhotoMetadata.Builder builder11 = PhotoMetadata.builder((String) n7.t(o0.h('/').n(strZza), 3));
                builder11.zzb(zzayiVar.zza());
                builder11.setAttributions((String) zzayiVar.zze().stream().map(new Function(this) { // from class: com.google.android.libraries.places.internal.zziz
                    @Override // java.util.function.Function
                    public final /* synthetic */ Object apply(Object obj2) {
                        zzawc zzawcVar = (zzawc) obj2;
                        return zzje.zzq(zzje.zzl(zzawcVar.zzc()), zzawcVar.zza());
                    }
                }).collect(Collectors.joining(", ")));
                builder11.setHeight(zzayiVar.zzd());
                builder11.setWidth(zzayiVar.zzc());
                List listZze = zzayiVar.zze();
                if (listZze.isEmpty()) {
                    authorAttributionsNewInstance = null;
                } else {
                    k6.a aVarS = k6.s();
                    Iterator it = listZze.iterator();
                    while (it.hasNext()) {
                        aVarS.j(zzs((zzawc) it.next()));
                    }
                    authorAttributionsNewInstance = AuthorAttributions.newInstance(aVarS.e());
                }
                builder11.setAuthorAttributions(authorAttributionsNewInstance);
                builder11.zzc(zzr(zzayiVar.zzf()));
                arrayList.add(builder11.build());
            }
        }
        builder.setPhotoMetadatas(arrayList);
        builder.setPlaceTypes(zzbaeVar.zzf().isEmpty() ? null : zzbaeVar.zzf());
        if (zzbaeVar.zzo()) {
            zzazz zzazzVarZzp = zzbaeVar.zzp();
            PlusCode.Builder builder12 = PlusCode.builder();
            builder12.setCompoundCode(zzi(zzazzVarZzp.zzc()));
            builder12.setGlobalCode(zzi(zzazzVarZzp.zza()));
            plusCodeBuild = builder12.build();
        } else {
            plusCodeBuild = null;
        }
        builder.setPlusCode(plusCodeBuild);
        int iOrdinal = zzbaeVar.zzF().ordinal();
        builder.setPriceLevel(iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 5 ? null : 4 : 3 : 2 : 1 : 0);
        if (zzbaeVar.zzaX().zza()) {
            com.google.android.libraries.places.api.model.zzfz zzfzVarZzc = com.google.android.libraries.places.api.model.zzga.zzc();
            zzfzVarZzc.zza(zzp(zzbaeVar.zzaX().zzc()));
            if (zzbaeVar.zzaX().zzd()) {
                zzfzVarZzc.zzb(zzp(zzbaeVar.zzaX().zze()));
            }
            zzgaVarZzc = zzfzVarZzc.zzc();
        } else {
            zzgaVarZzc = null;
        }
        builder.zza(zzgaVarZzc);
        builder.setPrimaryType(zzi(zzbaeVar.zzg()));
        builder.setPrimaryTypeDisplayName(zzbaeVar.zzh() ? zzi(zzbaeVar.zzi().zzc()) : null);
        builder.setPrimaryTypeDisplayNameLanguageCode(zzbaeVar.zzh() ? zzi(zzbaeVar.zzi().zze()) : null);
        builder.setPureServiceAreaBusiness(zzk(zzbaeVar.zzaV(), zzbaeVar.zzaW()));
        double dZzu = zzbaeVar.zzu();
        builder.setRating(dZzu < 1.0d ? null : Double.valueOf(dZzu));
        builder.setReservable(zzk(zzbaeVar.zzT(), zzbaeVar.zzU()));
        builder.setResourceName(zzi(zzbaeVar.zza()));
        builder.setRestroom(zzk(zzbaeVar.zzaF(), zzbaeVar.zzaG()));
        if (zzbaeVar.zzaY()) {
            zzbab zzbabVarZzaZ = zzbaeVar.zzaZ();
            ReviewSummary.Builder builder13 = ReviewSummary.builder();
            builder13.setText(zzi(zzbabVarZzaZ.zza().zzc()));
            builder13.setTextLanguageCode(zzi(zzbabVarZzaZ.zza().zze()));
            builder13.setFlagContentUri(zzr(zzbabVarZzaZ.zzc()));
            builder13.setDisclosureText(zzi(zzbabVarZzaZ.zzd().zzc()));
            builder13.setDisclosureTextLanguageCode(zzi(zzbabVarZzaZ.zzd().zze()));
            builder13.setReviewsUri(zzr(zzbabVarZzaZ.zze()));
            reviewSummaryBuild = builder13.build();
        } else {
            reviewSummaryBuild = null;
        }
        builder.setReviewSummary(reviewSummaryBuild);
        List<zzbaq> listZzx = zzbaeVar.zzx();
        if (listZzx.isEmpty()) {
            arrayList2 = null;
        } else {
            arrayList2 = new ArrayList();
            for (zzbaq zzbaqVar : listZzx) {
                double dZzg = zzbaqVar.zzg();
                if (dZzg == 0.0d) {
                    throw zzh("Review rating not provided for a Review result.");
                }
                if (!zzbaqVar.zzh()) {
                    throw zzh("Author attribution not provided for a Review result.");
                }
                String strZza2 = zzbaqVar.zzj() ? zzbgm.zza(zzbaqVar.zzk()) : null;
                String strZzi = zzbaqVar.zzc() ? zzi(zzbaqVar.zzd().zzc()) : null;
                String strZzi2 = zzbaqVar.zzc() ? zzi(zzbaqVar.zzd().zze()) : null;
                String strZzi3 = zzbaqVar.zze() ? zzi(zzbaqVar.zzf().zzc()) : null;
                String strZzi4 = zzbaqVar.zze() ? zzi(zzbaqVar.zzf().zze()) : null;
                String strZzi5 = zzi(zzbaqVar.zza());
                LocalDate localDateNewInstance = zzbaqVar.zzm() ? LocalDate.newInstance(zzbaqVar.zzn().zzc(), zzbaqVar.zzn().zze(), 1) : null;
                Review.Builder builder14 = Review.builder(Double.valueOf(dZzg), zzs(zzbaqVar.zzi()));
                builder14.setPublishTime(strZza2);
                builder14.setText(strZzi);
                builder14.setTextLanguageCode(strZzi2);
                builder14.setOriginalText(strZzi3);
                builder14.setOriginalTextLanguageCode(strZzi4);
                builder14.setRelativePublishTimeDescription(strZzi5);
                builder14.setFlagContentUri(zzr(zzbaqVar.zzl()));
                builder14.setVisitDate(localDateNewInstance);
                arrayList2.add(builder14.build());
            }
        }
        builder.setReviews(arrayList2);
        builder.setSecondaryOpeningHours(zzf(zzbaeVar.zzam()));
        builder.setServesBeer(zzk(zzbaeVar.zzab(), zzbaeVar.zzac()));
        builder.setServesBreakfast(zzk(zzbaeVar.zzV(), zzbaeVar.zzW()));
        builder.setServesBrunch(zzk(zzbaeVar.zzaf(), zzbaeVar.zzag()));
        builder.setServesCocktails(zzk(zzbaeVar.zzav(), zzbaeVar.zzaw()));
        builder.setServesCoffee(zzk(zzbaeVar.zzaz(), zzbaeVar.zzaA()));
        builder.setServesDessert(zzk(zzbaeVar.zzax(), zzbaeVar.zzay()));
        builder.setServesDinner(zzk(zzbaeVar.zzZ(), zzbaeVar.zzaa()));
        builder.setServesLunch(zzk(zzbaeVar.zzX(), zzbaeVar.zzY()));
        builder.setServesVegetarianFood(zzk(zzbaeVar.zzah(), zzbaeVar.zzai()));
        builder.setServesWine(zzk(zzbaeVar.zzad(), zzbaeVar.zzae()));
        builder.setShortFormattedAddress(zzi(zzbaeVar.zzm()));
        List<zzbad> listZzaN = zzbaeVar.zzaN();
        if (listZzaN.isEmpty()) {
            arrayList3 = null;
        } else {
            arrayList3 = new ArrayList();
            for (zzbad zzbadVar : listZzaN) {
                arrayList3.add(SubDestination.newInstance(zzbadVar.zzc(), zzbadVar.zza()));
            }
        }
        builder.setSubDestinations(arrayList3);
        builder.setTakeout(zzk(zzbaeVar.zzL(), zzbaeVar.zzM()));
        builder.setUserRatingCount(zzbaeVar.zzH() ? Integer.valueOf(zzbaeVar.zzI()) : null);
        builder.setUtcOffsetMinutes(zzbaeVar.zzA() ? Integer.valueOf(zzbaeVar.zzB()) : null);
        if (zzbaeVar.zzs()) {
            zzatw zzatwVarZzt = zzbaeVar.zzt();
            latLngBounds = new LatLngBounds(zzn(zzatwVarZzt.zza()), zzn(zzatwVarZzt.zzc()));
        } else {
            latLngBounds = null;
        }
        builder.setViewport(latLngBounds);
        builder.setWebsiteUri(zzr(zzbaeVar.zzw()));
        return builder.build();
    }

    final FuelPrice zzb(zzaxz zzaxzVar) {
        m6 m6Var = this.zzd;
        zzaxy zzaxyVarZza = zzaxzVar.zza();
        Object obj = FuelPrice.FuelType.FUEL_TYPE_UNSPECIFIED;
        Object obj2 = m6Var.get(zzaxyVarZza);
        if (obj2 != null) {
            obj = obj2;
        }
        return FuelPrice.newInstance((FuelPrice.FuelType) obj, zzp(zzaxzVar.zzc()), zzm(zzaxzVar.zzd()));
    }

    final ConnectorAggregation zzc(zzaxr zzaxrVar) {
        m6 m6Var = this.zzc;
        zzaxv zzaxvVarZza = zzaxrVar.zza();
        Object obj = EVConnectorType.EV_CONNECTOR_TYPE_UNSPECIFIED;
        Object obj2 = m6Var.get(zzaxvVarZza);
        if (obj2 != null) {
            obj = obj2;
        }
        ConnectorAggregation.Builder builder = ConnectorAggregation.builder((EVConnectorType) obj, Double.valueOf(zzaxrVar.zzc()), Integer.valueOf(zzaxrVar.zzd()));
        builder.setAvailableCount(zzaxrVar.zze() ? Integer.valueOf(zzaxrVar.zzf()) : null);
        builder.setOutOfServiceCount(zzaxrVar.zzg() ? Integer.valueOf(zzaxrVar.zzh()) : null);
        builder.setAvailabilityLastUpdateTime(zzaxrVar.zzi() ? zzm(zzaxrVar.zzj()) : null);
        return builder.build();
    }
}