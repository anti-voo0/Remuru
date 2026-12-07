package com.google.android.libraries.places.internal;

import android.graphics.Color;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.m1;
import androidx.annotation.q0;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.libraries.places.api.model.AddressComponent;
import com.google.android.libraries.places.api.model.AddressComponents;
import com.google.android.libraries.places.api.model.DayOfWeek;
import com.google.android.libraries.places.api.model.LocalDate;
import com.google.android.libraries.places.api.model.LocalTime;
import com.google.android.libraries.places.api.model.OpeningHours;
import com.google.android.libraries.places.api.model.Period;
import com.google.android.libraries.places.api.model.PhotoMetadata;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.PlusCode;
import com.google.android.libraries.places.api.model.SpecialDay;
import com.google.android.libraries.places.api.model.TimeOfWeek;
import com.google.android.libraries.places.internal.zzlp;
import com.google.common.base.a0;
import com.google.common.base.j0;
import com.google.common.collect.k6;
import com.google.common.collect.m6;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzlm {
    private static final m6 zza;
    private static final m6 zzb;

    static {
        m6.b bVar = new m6.b();
        bVar.i("OPERATIONAL", Place.BusinessStatus.OPERATIONAL);
        bVar.i("CLOSED_TEMPORARILY", Place.BusinessStatus.CLOSED_TEMPORARILY);
        bVar.i("CLOSED_PERMANENTLY", Place.BusinessStatus.CLOSED_PERMANENTLY);
        zza = bVar.d();
        m6.b bVar2 = new m6.b();
        bVar2.i("ACCESS", OpeningHours.HoursType.ACCESS);
        bVar2.i("BREAKFAST", OpeningHours.HoursType.BREAKFAST);
        bVar2.i("BRUNCH", OpeningHours.HoursType.BRUNCH);
        bVar2.i("DELIVERY", OpeningHours.HoursType.DELIVERY);
        bVar2.i("DINNER", OpeningHours.HoursType.DINNER);
        bVar2.i("DRIVE_THROUGH", OpeningHours.HoursType.DRIVE_THROUGH);
        bVar2.i("HAPPY_HOUR", OpeningHours.HoursType.HAPPY_HOUR);
        bVar2.i("KITCHEN", OpeningHours.HoursType.KITCHEN);
        bVar2.i("LUNCH", OpeningHours.HoursType.LUNCH);
        bVar2.i("ONLINE_SERVICE_HOURS", OpeningHours.HoursType.ONLINE_SERVICE_HOURS);
        bVar2.i("PICKUP", OpeningHours.HoursType.PICKUP);
        bVar2.i("SENIOR_HOURS", OpeningHours.HoursType.SENIOR_HOURS);
        bVar2.i("TAKEOUT", OpeningHours.HoursType.TAKEOUT);
        zzb = bVar2.d();
    }

    zzlm() {
    }

    @q0
    @m1
    static TimeOfWeek zza(@q0 zzlp.zzd.zzc zzcVar) {
        DayOfWeek dayOfWeek;
        LocalDate localDateZzb = null;
        if (zzcVar == null) {
            return null;
        }
        try {
            Integer numZza = zzcVar.zza();
            j0.F(numZza, "Unable to convert Pablo response to TimeOfWeek: The \"day\" field is missing.");
            String strZzb = zzcVar.zzb();
            j0.F(strZzb, "Unable to convert Pablo response to TimeOfWeek: The \"time\" field is missing.");
            String str = String.format("Unable to convert %s to LocalTime, must be of format \"hhmm\".", strZzb);
            j0.e(strZzb.length() == 4, str);
            try {
                LocalTime localTimeNewInstance = LocalTime.newInstance(Integer.parseInt(strZzb.substring(0, 2)), Integer.parseInt(strZzb.substring(2, 4)));
                localTimeNewInstance.getClass();
                try {
                    localDateZzb = zzb(zzcVar.zzc());
                } catch (IllegalArgumentException unused) {
                }
                switch (numZza.intValue()) {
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
                        throw new IllegalArgumentException("pabloDayOfWeek can only be an integer between 0 and 6");
                }
                TimeOfWeek.Builder builder = TimeOfWeek.builder(dayOfWeek, localTimeNewInstance);
                builder.setDate(localDateZzb);
                builder.setTruncated(Objects.equals(zzcVar.zzd(), Boolean.TRUE));
                return builder.build();
            } catch (NumberFormatException e10) {
                throw new IllegalArgumentException(str, e10);
            }
        } catch (NullPointerException e11) {
            throw new IllegalArgumentException(e11.getMessage(), e11);
        }
    }

    @q0
    @m1
    static LocalDate zzb(@q0 String str) {
        if (str == null) {
            return null;
        }
        try {
            return LocalDate.newInstance(Integer.parseInt(str.substring(0, 4)), Integer.parseInt(str.substring(5, 7)), Integer.parseInt(str.substring(8, 10)));
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException(String.format("Unable to convert %s to LocalDate; date should be in format YYYY-MM-DD.", str), e10);
        }
    }

    @q0
    static List zzc(List list) {
        if (list.isEmpty()) {
            return null;
        }
        return list;
    }

    static Place.BooleanPlaceAttributeValue zzd(@q0 Boolean bool) {
        return bool == null ? Place.BooleanPlaceAttributeValue.UNKNOWN : bool.booleanValue() ? Place.BooleanPlaceAttributeValue.TRUE : Place.BooleanPlaceAttributeValue.FALSE;
    }

    static List zze(@q0 List list) {
        return list != null ? list : new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0229  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static final Place zzf(@q0 zzlp zzlpVar, @q0 List list) throws ApiException {
        AddressComponents addressComponentsNewInstance;
        AddressComponent addressComponentBuild;
        LatLng latLngZzh;
        LatLngBounds latLngBounds;
        Integer numValueOf;
        Object obj;
        k6 k6VarZzo;
        ArrayList arrayList;
        zzlp.zzf zzfVarZzq;
        PlusCode plusCodeBuild;
        k6 k6VarZzu;
        String strM;
        PhotoMetadata photoMetadataBuild;
        Place.Builder builder = Place.builder();
        builder.setAttributions(list);
        if (zzlpVar != null) {
            k6 k6VarZza = zzlpVar.zza();
            int i10 = 0;
            ArrayList arrayList2 = null;
            if (k6VarZza.isEmpty()) {
                addressComponentsNewInstance = null;
            } else {
                ArrayList arrayList3 = new ArrayList();
                int size = k6VarZza.size();
                int i11 = 0;
                while (i11 < size) {
                    E e10 = k6VarZza.get(i11);
                    i11++;
                    zzlp.zza zzaVar = (zzlp.zza) e10;
                    if (zzaVar == null) {
                        addressComponentBuild = null;
                    } else {
                        try {
                            String strZza = zzaVar.zza();
                            try {
                                strZza.getClass();
                                AddressComponent.Builder builder2 = AddressComponent.builder(strZza, zzaVar.zzc());
                                builder2.setShortName(zzaVar.zzb());
                                addressComponentBuild = builder2.build();
                            } catch (NullPointerException e11) {
                                e = e11;
                                throw zzi(String.format("AddressComponent not properly defined (%s).", e.getMessage()));
                            }
                        } catch (IllegalStateException | NullPointerException e12) {
                            e = e12;
                        }
                    }
                    zzj(arrayList3, addressComponentBuild);
                }
                addressComponentsNewInstance = AddressComponents.newInstance(arrayList3);
            }
            zzlp.zzc zzcVarZzi = zzlpVar.zzi();
            if (zzcVarZzi != null) {
                latLngZzh = zzh(zzcVarZzi.zza());
                zzlp.zzc.zzb zzbVarZzb = zzcVarZzi.zzb();
                if (zzbVarZzb == null) {
                    latLngBounds = null;
                } else {
                    LatLng latLngZzh2 = zzh(zzbVarZzb.zzb());
                    LatLng latLngZzh3 = zzh(zzbVarZzb.zza());
                    if (latLngZzh2 != null && latLngZzh3 != null) {
                        latLngBounds = new LatLngBounds(latLngZzh2, latLngZzh3);
                    }
                }
            } else {
                latLngZzh = null;
                latLngBounds = null;
            }
            String strZzF = zzlpVar.zzF();
            Uri uri = strZzF != null ? Uri.parse(strZzF) : null;
            String strZzk = zzlpVar.zzk();
            String strConcat = strZzk != null ? strZzk.concat(".png") : null;
            String strZzj = zzlpVar.zzj();
            if (strZzj != null) {
                try {
                    numValueOf = Integer.valueOf(Color.parseColor(strZzj));
                } catch (IllegalArgumentException unused) {
                    numValueOf = null;
                }
                builder.setAddressComponents(addressComponentsNewInstance);
                obj = zza.get(zzlpVar.zzb());
                if (obj == null) {
                    obj = null;
                }
                builder.setBusinessStatus((Place.BusinessStatus) obj);
                builder.setCurbsidePickup(zzd(zzlpVar.zzc()));
                builder.setCurrentOpeningHours(zzg(zzlpVar.zzd()));
                builder.setDelivery(zzd(zzlpVar.zze()));
                builder.setDineIn(zzd(zzlpVar.zzf()));
                builder.setDisplayName(zzlpVar.zzm());
                zzlp.zzb zzbVarZzg = zzlpVar.zzg();
                builder.setEditorialSummary(zzbVarZzg != null ? null : zzbVarZzg.zzb());
                zzlp.zzb zzbVarZzg2 = zzlpVar.zzg();
                builder.setEditorialSummaryLanguageCode(zzbVarZzg2 != null ? null : zzbVarZzg2.zza());
                builder.setFormattedAddress(zzlpVar.zzh());
                builder.setIconBackgroundColor(numValueOf);
                builder.setIconMaskUrl(strConcat);
                builder.setId(zzlpVar.zzp());
                builder.setInternationalPhoneNumber(zzlpVar.zzl());
                builder.setLocation(latLngZzh);
                builder.setOpeningHours(zzg(zzlpVar.zzn()));
                k6VarZzo = zzlpVar.zzo();
                if (k6VarZzo.isEmpty()) {
                    arrayList = new ArrayList();
                    int size2 = k6VarZzo.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        E e13 = k6VarZzo.get(i12);
                        i12++;
                        zzlp.zze zzeVar = (zzlp.zze) e13;
                        if (zzeVar == null) {
                            photoMetadataBuild = null;
                        } else {
                            String strZzc = zzeVar.zzc();
                            if (TextUtils.isEmpty(strZzc)) {
                                throw zzi("Photo reference not provided for a PhotoMetadata result.");
                            }
                            Integer numZza = zzeVar.zza();
                            Integer numZzb = zzeVar.zzb();
                            PhotoMetadata.Builder builder3 = PhotoMetadata.builder(strZzc);
                            k6 k6VarZzd = zzeVar.zzd();
                            if (k6VarZzd.isEmpty()) {
                                strM = "";
                            } else {
                                a0 a0VarQ = a0.p(", ").q();
                                a0VarQ.getClass();
                                strM = a0VarQ.m(k6VarZzd.iterator());
                            }
                            builder3.setAttributions(strM);
                            builder3.setHeight(numZza == null ? 0 : numZza.intValue());
                            builder3.setWidth(numZzb == null ? 0 : numZzb.intValue());
                            photoMetadataBuild = builder3.build();
                        }
                        zzj(arrayList, photoMetadataBuild);
                    }
                } else {
                    arrayList = null;
                }
                builder.setPhotoMetadatas(arrayList);
                builder.setPlaceTypes(zzc(zzlpVar.zzC()));
                zzfVarZzq = zzlpVar.zzq();
                if (zzfVarZzq != null) {
                    plusCodeBuild = null;
                } else {
                    PlusCode.Builder builder4 = PlusCode.builder();
                    builder4.setCompoundCode(zzfVarZzq.zza());
                    builder4.setGlobalCode(zzfVarZzq.zzb());
                    plusCodeBuild = builder4.build();
                }
                builder.setPlusCode(plusCodeBuild);
                builder.setPriceLevel(zzlpVar.zzr());
                builder.setRating(zzlpVar.zzs());
                builder.setReservable(zzd(zzlpVar.zzt()));
                k6VarZzu = zzlpVar.zzu();
                if (!k6VarZzu.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    int size3 = k6VarZzu.size();
                    while (i10 < size3) {
                        E e14 = k6VarZzu.get(i10);
                        i10++;
                        zzj(arrayList4, zzg((zzlp.zzd) e14));
                    }
                    if (!arrayList4.isEmpty()) {
                        arrayList2 = arrayList4;
                    }
                }
                builder.setSecondaryOpeningHours(arrayList2);
                builder.setServesBeer(zzd(zzlpVar.zzv()));
                builder.setServesBreakfast(zzd(zzlpVar.zzw()));
                builder.setServesBrunch(zzd(zzlpVar.zzw()));
                builder.setServesDinner(zzd(zzlpVar.zzx()));
                builder.setServesLunch(zzd(zzlpVar.zzy()));
                builder.setServesVegetarianFood(zzd(zzlpVar.zzz()));
                builder.setServesWine(zzd(zzlpVar.zzA()));
                builder.setTakeout(zzd(zzlpVar.zzB()));
                builder.setUserRatingCount(zzlpVar.zzD());
                builder.setUtcOffsetMinutes(zzlpVar.zzE());
                builder.setViewport(latLngBounds);
                builder.setWebsiteUri(uri);
            } else {
                numValueOf = null;
                builder.setAddressComponents(addressComponentsNewInstance);
                obj = zza.get(zzlpVar.zzb());
                if (obj == null) {
                }
                builder.setBusinessStatus((Place.BusinessStatus) obj);
                builder.setCurbsidePickup(zzd(zzlpVar.zzc()));
                builder.setCurrentOpeningHours(zzg(zzlpVar.zzd()));
                builder.setDelivery(zzd(zzlpVar.zze()));
                builder.setDineIn(zzd(zzlpVar.zzf()));
                builder.setDisplayName(zzlpVar.zzm());
                zzlp.zzb zzbVarZzg3 = zzlpVar.zzg();
                builder.setEditorialSummary(zzbVarZzg3 != null ? null : zzbVarZzg3.zzb());
                zzlp.zzb zzbVarZzg22 = zzlpVar.zzg();
                builder.setEditorialSummaryLanguageCode(zzbVarZzg22 != null ? null : zzbVarZzg22.zza());
                builder.setFormattedAddress(zzlpVar.zzh());
                builder.setIconBackgroundColor(numValueOf);
                builder.setIconMaskUrl(strConcat);
                builder.setId(zzlpVar.zzp());
                builder.setInternationalPhoneNumber(zzlpVar.zzl());
                builder.setLocation(latLngZzh);
                builder.setOpeningHours(zzg(zzlpVar.zzn()));
                k6VarZzo = zzlpVar.zzo();
                if (k6VarZzo.isEmpty()) {
                }
                builder.setPhotoMetadatas(arrayList);
                builder.setPlaceTypes(zzc(zzlpVar.zzC()));
                zzfVarZzq = zzlpVar.zzq();
                if (zzfVarZzq != null) {
                }
                builder.setPlusCode(plusCodeBuild);
                builder.setPriceLevel(zzlpVar.zzr());
                builder.setRating(zzlpVar.zzs());
                builder.setReservable(zzd(zzlpVar.zzt()));
                k6VarZzu = zzlpVar.zzu();
                if (!k6VarZzu.isEmpty()) {
                }
                builder.setSecondaryOpeningHours(arrayList2);
                builder.setServesBeer(zzd(zzlpVar.zzv()));
                builder.setServesBreakfast(zzd(zzlpVar.zzw()));
                builder.setServesBrunch(zzd(zzlpVar.zzw()));
                builder.setServesDinner(zzd(zzlpVar.zzx()));
                builder.setServesLunch(zzd(zzlpVar.zzy()));
                builder.setServesVegetarianFood(zzd(zzlpVar.zzz()));
                builder.setServesWine(zzd(zzlpVar.zzA()));
                builder.setTakeout(zzd(zzlpVar.zzB()));
                builder.setUserRatingCount(zzlpVar.zzD());
                builder.setUtcOffsetMinutes(zzlpVar.zzE());
                builder.setViewport(latLngBounds);
                builder.setWebsiteUri(uri);
            }
        }
        return builder.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @q0
    private static OpeningHours zzg(@q0 zzlp.zzd zzdVar) {
        ArrayList arrayList;
        SpecialDay specialDayBuild;
        Period periodBuild;
        if (zzdVar == null) {
            return null;
        }
        OpeningHours.Builder builder = OpeningHours.builder();
        k6 k6VarZza = zzdVar.zza();
        int i10 = 0;
        if (k6VarZza.isEmpty()) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            int size = k6VarZza.size();
            int i11 = 0;
            while (i11 < size) {
                E e10 = k6VarZza.get(i11);
                i11++;
                zzlp.zzd.zza zzaVar = (zzlp.zzd.zza) e10;
                if (zzaVar != null) {
                    Period.Builder builder2 = Period.builder();
                    builder2.setOpen(zza(zzaVar.zzb()));
                    builder2.setClose(zza(zzaVar.zza()));
                    periodBuild = builder2.build();
                } else {
                    periodBuild = null;
                }
                zzj(arrayList, periodBuild);
            }
        }
        builder.setPeriods(zze(arrayList));
        builder.setWeekdayText(zzdVar.zzb());
        Object obj = zzb.get(zzdVar.zzc());
        if (obj == null) {
            obj = null;
        }
        builder.setHoursType((OpeningHours.HoursType) obj);
        k6 k6VarZzd = zzdVar.zzd();
        ArrayList arrayList2 = new ArrayList();
        if (!k6VarZzd.isEmpty()) {
            int size2 = k6VarZzd.size();
            while (i10 < size2) {
                E e11 = k6VarZzd.get(i10);
                i10++;
                zzlp.zzd.zzb zzbVar = (zzlp.zzd.zzb) e11;
                if (zzbVar == null) {
                    specialDayBuild = null;
                } else {
                    try {
                        LocalDate localDateZzb = zzb(zzbVar.zza());
                        localDateZzb.getClass();
                        SpecialDay.Builder builder3 = SpecialDay.builder(localDateZzb);
                        builder3.setExceptional(Objects.equals(zzbVar.zzb(), Boolean.TRUE));
                        specialDayBuild = builder3.build();
                    } catch (IllegalArgumentException | NullPointerException unused) {
                        specialDayBuild = null;
                    }
                }
                zzj(arrayList2, specialDayBuild);
            }
        }
        builder.setSpecialDays(arrayList2);
        return builder.build();
    }

    @q0
    private static LatLng zzh(@q0 zzlp.zzc.zza zzaVar) {
        if (zzaVar == null) {
            return null;
        }
        Double dZza = zzaVar.zza();
        Double dZzb = zzaVar.zzb();
        if (dZza == null || dZzb == null) {
            return null;
        }
        return new LatLng(dZza.doubleValue(), dZzb.doubleValue());
    }

    private static ApiException zzi(String str) {
        return new ApiException(new Status(8, "Unexpected server error: ".concat(String.valueOf(str))));
    }

    private static boolean zzj(Collection collection, @q0 Object obj) {
        if (obj != null) {
            return collection.add(obj);
        }
        return false;
    }
}