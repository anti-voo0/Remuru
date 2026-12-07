package com.google.android.libraries.places.api.model;

import android.net.Uri;
import androidx.annotation.g0;
import androidx.annotation.l;
import androidx.annotation.q0;
import androidx.annotation.x;
import androidx.constraintlayout.core.dsl.p;
import androidx.fragment.app.v0;
import androidx.media3.ui.a;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.libraries.places.api.model.Place;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzbd extends Place {

    @q0
    private final PlusCode zzA;

    @q0
    private final Integer zzB;

    @q0
    private final zzga zzC;

    @q0
    private final String zzD;

    @q0
    private final String zzE;

    @q0
    private final String zzF;

    @q0
    private final Double zzG;
    private final Place.BooleanPlaceAttributeValue zzH;

    @q0
    private final List zzI;

    @q0
    private final List zzJ;
    private final Place.BooleanPlaceAttributeValue zzK;
    private final Place.BooleanPlaceAttributeValue zzL;
    private final Place.BooleanPlaceAttributeValue zzM;
    private final Place.BooleanPlaceAttributeValue zzN;
    private final Place.BooleanPlaceAttributeValue zzO;
    private final Place.BooleanPlaceAttributeValue zzP;
    private final Place.BooleanPlaceAttributeValue zzQ;
    private final Place.BooleanPlaceAttributeValue zzR;

    @q0
    private final Integer zzS;

    @q0
    private final Integer zzT;

    @q0
    private final LatLngBounds zzU;

    @q0
    private final Uri zzV;

    @q0
    private final Uri zzW;

    @q0
    private final AccessibilityOptions zzX;

    @q0
    private final ParkingOptions zzY;

    @q0
    private final PaymentOptions zzZ;

    @q0
    private final String zza;

    @q0
    private final EVChargeOptions zzaa;
    private final Place.BooleanPlaceAttributeValue zzab;
    private final Place.BooleanPlaceAttributeValue zzac;
    private final Place.BooleanPlaceAttributeValue zzad;
    private final Place.BooleanPlaceAttributeValue zzae;
    private final Place.BooleanPlaceAttributeValue zzaf;
    private final Place.BooleanPlaceAttributeValue zzag;
    private final Place.BooleanPlaceAttributeValue zzah;
    private final Place.BooleanPlaceAttributeValue zzai;
    private final Place.BooleanPlaceAttributeValue zzaj;
    private final Place.BooleanPlaceAttributeValue zzak;
    private final Place.BooleanPlaceAttributeValue zzal;

    @q0
    private final List zzam;

    @q0
    private final FuelOptions zzan;
    private final Place.BooleanPlaceAttributeValue zzao;

    @q0
    private final GenerativeSummary zzap;

    @q0
    private final EvChargeAmenitySummary zzaq;

    @q0
    private final NeighborhoodSummary zzar;

    @q0
    private final ReviewSummary zzas;

    @q0
    private final String zzb;

    @q0
    private final String zzc;

    @q0
    private final AddressComponents zzd;

    @q0
    private final List zze;

    @q0
    private final Place.BusinessStatus zzf;

    @q0
    private final ConsumerAlert zzg;
    private final Place.BooleanPlaceAttributeValue zzh;

    @q0
    private final OpeningHours zzi;
    private final Place.BooleanPlaceAttributeValue zzj;
    private final Place.BooleanPlaceAttributeValue zzk;

    @q0
    private final String zzl;

    @q0
    private final String zzm;

    @q0
    private final Integer zzn;

    @q0
    private final String zzo;

    @q0
    private final String zzp;

    @q0
    private final LatLng zzq;

    @q0
    private final String zzr;

    @q0
    private final String zzs;

    @q0
    private final String zzt;

    @q0
    private final OpeningHours zzu;

    @q0
    private final String zzv;

    @q0
    private final String zzw;

    @q0
    private final List zzx;

    @q0
    private final List zzy;

    @q0
    private final List zzz;

    zzbd(@q0 String str, @q0 String str2, @q0 String str3, @q0 AddressComponents addressComponents, @q0 List list, @q0 Place.BusinessStatus businessStatus, @q0 ConsumerAlert consumerAlert, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue, @q0 OpeningHours openingHours, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue2, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue3, @q0 String str4, @q0 String str5, @q0 Integer num, @q0 String str6, @q0 String str7, @q0 LatLng latLng, @q0 String str8, @q0 String str9, @q0 String str10, @q0 OpeningHours openingHours2, @q0 String str11, @q0 String str12, @q0 List list2, @q0 List list3, @q0 List list4, @q0 PlusCode plusCode, @q0 Integer num2, @q0 zzga zzgaVar, @q0 String str13, @q0 String str14, @q0 String str15, @q0 Double d10, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue4, @q0 List list5, @q0 List list6, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue5, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue6, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue7, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue8, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue9, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue10, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue11, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue12, @q0 Integer num3, @q0 Integer num4, @q0 LatLngBounds latLngBounds, @q0 Uri uri, @q0 Uri uri2, @q0 AccessibilityOptions accessibilityOptions, @q0 ParkingOptions parkingOptions, @q0 PaymentOptions paymentOptions, @q0 EVChargeOptions eVChargeOptions, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue13, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue14, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue15, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue16, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue17, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue18, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue19, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue20, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue21, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue22, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue23, @q0 List list7, @q0 FuelOptions fuelOptions, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue24, @q0 GenerativeSummary generativeSummary, @q0 EvChargeAmenitySummary evChargeAmenitySummary, @q0 NeighborhoodSummary neighborhoodSummary, @q0 ReviewSummary reviewSummary) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = addressComponents;
        this.zze = list;
        this.zzf = businessStatus;
        this.zzg = consumerAlert;
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null curbsidePickup");
        }
        this.zzh = booleanPlaceAttributeValue;
        this.zzi = openingHours;
        if (booleanPlaceAttributeValue2 == null) {
            throw new NullPointerException("Null delivery");
        }
        this.zzj = booleanPlaceAttributeValue2;
        if (booleanPlaceAttributeValue3 == null) {
            throw new NullPointerException("Null dineIn");
        }
        this.zzk = booleanPlaceAttributeValue3;
        this.zzl = str4;
        this.zzm = str5;
        this.zzn = num;
        this.zzo = str6;
        this.zzp = str7;
        this.zzq = latLng;
        this.zzr = str8;
        this.zzs = str9;
        this.zzt = str10;
        this.zzu = openingHours2;
        this.zzv = str11;
        this.zzw = str12;
        this.zzx = list2;
        this.zzy = list3;
        this.zzz = list4;
        this.zzA = plusCode;
        this.zzB = num2;
        this.zzC = zzgaVar;
        this.zzD = str13;
        this.zzE = str14;
        this.zzF = str15;
        this.zzG = d10;
        if (booleanPlaceAttributeValue4 == null) {
            throw new NullPointerException("Null reservable");
        }
        this.zzH = booleanPlaceAttributeValue4;
        this.zzI = list5;
        this.zzJ = list6;
        if (booleanPlaceAttributeValue5 == null) {
            throw new NullPointerException("Null servesBeer");
        }
        this.zzK = booleanPlaceAttributeValue5;
        if (booleanPlaceAttributeValue6 == null) {
            throw new NullPointerException("Null servesBreakfast");
        }
        this.zzL = booleanPlaceAttributeValue6;
        if (booleanPlaceAttributeValue7 == null) {
            throw new NullPointerException("Null servesBrunch");
        }
        this.zzM = booleanPlaceAttributeValue7;
        if (booleanPlaceAttributeValue8 == null) {
            throw new NullPointerException("Null servesDinner");
        }
        this.zzN = booleanPlaceAttributeValue8;
        if (booleanPlaceAttributeValue9 == null) {
            throw new NullPointerException("Null servesLunch");
        }
        this.zzO = booleanPlaceAttributeValue9;
        if (booleanPlaceAttributeValue10 == null) {
            throw new NullPointerException("Null servesVegetarianFood");
        }
        this.zzP = booleanPlaceAttributeValue10;
        if (booleanPlaceAttributeValue11 == null) {
            throw new NullPointerException("Null servesWine");
        }
        this.zzQ = booleanPlaceAttributeValue11;
        if (booleanPlaceAttributeValue12 == null) {
            throw new NullPointerException("Null takeout");
        }
        this.zzR = booleanPlaceAttributeValue12;
        this.zzS = num3;
        this.zzT = num4;
        this.zzU = latLngBounds;
        this.zzV = uri;
        this.zzW = uri2;
        this.zzX = accessibilityOptions;
        this.zzY = parkingOptions;
        this.zzZ = paymentOptions;
        this.zzaa = eVChargeOptions;
        if (booleanPlaceAttributeValue13 == null) {
            throw new NullPointerException("Null outdoorSeating");
        }
        this.zzab = booleanPlaceAttributeValue13;
        if (booleanPlaceAttributeValue14 == null) {
            throw new NullPointerException("Null liveMusic");
        }
        this.zzac = booleanPlaceAttributeValue14;
        if (booleanPlaceAttributeValue15 == null) {
            throw new NullPointerException("Null menuForChildren");
        }
        this.zzad = booleanPlaceAttributeValue15;
        if (booleanPlaceAttributeValue16 == null) {
            throw new NullPointerException("Null servesCocktails");
        }
        this.zzae = booleanPlaceAttributeValue16;
        if (booleanPlaceAttributeValue17 == null) {
            throw new NullPointerException("Null servesDessert");
        }
        this.zzaf = booleanPlaceAttributeValue17;
        if (booleanPlaceAttributeValue18 == null) {
            throw new NullPointerException("Null servesCoffee");
        }
        this.zzag = booleanPlaceAttributeValue18;
        if (booleanPlaceAttributeValue19 == null) {
            throw new NullPointerException("Null goodForChildren");
        }
        this.zzah = booleanPlaceAttributeValue19;
        if (booleanPlaceAttributeValue20 == null) {
            throw new NullPointerException("Null allowsDogs");
        }
        this.zzai = booleanPlaceAttributeValue20;
        if (booleanPlaceAttributeValue21 == null) {
            throw new NullPointerException("Null restroom");
        }
        this.zzaj = booleanPlaceAttributeValue21;
        if (booleanPlaceAttributeValue22 == null) {
            throw new NullPointerException("Null goodForGroups");
        }
        this.zzak = booleanPlaceAttributeValue22;
        if (booleanPlaceAttributeValue23 == null) {
            throw new NullPointerException("Null goodForWatchingSports");
        }
        this.zzal = booleanPlaceAttributeValue23;
        this.zzam = list7;
        this.zzan = fuelOptions;
        if (booleanPlaceAttributeValue24 == null) {
            throw new NullPointerException("Null pureServiceAreaBusiness");
        }
        this.zzao = booleanPlaceAttributeValue24;
        this.zzap = generativeSummary;
        this.zzaq = evChargeAmenitySummary;
        this.zzar = neighborhoodSummary;
        this.zzas = reviewSummary;
    }

    public final boolean equals(Object obj) {
        OpeningHours openingHours;
        String str;
        String str2;
        Integer num;
        String str3;
        String str4;
        LatLng latLng;
        String str5;
        String str6;
        String str7;
        OpeningHours openingHours2;
        String str8;
        String str9;
        List list;
        List list2;
        List list3;
        PlusCode plusCode;
        Integer num2;
        zzga zzgaVar;
        String str10;
        String str11;
        String str12;
        Double d10;
        List list4;
        List list5;
        Integer num3;
        Integer num4;
        LatLngBounds latLngBounds;
        Uri uri;
        Uri uri2;
        AccessibilityOptions accessibilityOptions;
        ParkingOptions parkingOptions;
        PaymentOptions paymentOptions;
        EVChargeOptions eVChargeOptions;
        List list6;
        FuelOptions fuelOptions;
        GenerativeSummary generativeSummary;
        EvChargeAmenitySummary evChargeAmenitySummary;
        NeighborhoodSummary neighborhoodSummary;
        ReviewSummary reviewSummary;
        if (obj == this) {
            return true;
        }
        if (obj instanceof Place) {
            Place place = (Place) obj;
            String str13 = this.zza;
            if (str13 != null ? str13.equals(place.getFormattedAddress()) : place.getFormattedAddress() == null) {
                String str14 = this.zzb;
                if (str14 != null ? str14.equals(place.getShortFormattedAddress()) : place.getShortFormattedAddress() == null) {
                    String str15 = this.zzc;
                    if (str15 != null ? str15.equals(place.getAdrFormatAddress()) : place.getAdrFormatAddress() == null) {
                        AddressComponents addressComponents = this.zzd;
                        if (addressComponents != null ? addressComponents.equals(place.getAddressComponents()) : place.getAddressComponents() == null) {
                            List list7 = this.zze;
                            if (list7 != null ? list7.equals(place.getAttributions()) : place.getAttributions() == null) {
                                Place.BusinessStatus businessStatus = this.zzf;
                                if (businessStatus != null ? businessStatus.equals(place.getBusinessStatus()) : place.getBusinessStatus() == null) {
                                    ConsumerAlert consumerAlert = this.zzg;
                                    if (consumerAlert != null ? consumerAlert.equals(place.getConsumerAlert()) : place.getConsumerAlert() == null) {
                                        if (this.zzh.equals(place.getCurbsidePickup()) && ((openingHours = this.zzi) != null ? openingHours.equals(place.getCurrentOpeningHours()) : place.getCurrentOpeningHours() == null) && this.zzj.equals(place.getDelivery()) && this.zzk.equals(place.getDineIn()) && ((str = this.zzl) != null ? str.equals(place.getEditorialSummary()) : place.getEditorialSummary() == null) && ((str2 = this.zzm) != null ? str2.equals(place.getEditorialSummaryLanguageCode()) : place.getEditorialSummaryLanguageCode() == null) && ((num = this.zzn) != null ? num.equals(place.getIconBackgroundColor()) : place.getIconBackgroundColor() == null) && ((str3 = this.zzo) != null ? str3.equals(place.getIconMaskUrl()) : place.getIconMaskUrl() == null) && ((str4 = this.zzp) != null ? str4.equals(place.getId()) : place.getId() == null) && ((latLng = this.zzq) != null ? latLng.equals(place.getLocation()) : place.getLocation() == null) && ((str5 = this.zzr) != null ? str5.equals(place.getDisplayName()) : place.getDisplayName() == null) && ((str6 = this.zzs) != null ? str6.equals(place.getDisplayNameLanguageCode()) : place.getDisplayNameLanguageCode() == null) && ((str7 = this.zzt) != null ? str7.equals(place.getResourceName()) : place.getResourceName() == null) && ((openingHours2 = this.zzu) != null ? openingHours2.equals(place.getOpeningHours()) : place.getOpeningHours() == null) && ((str8 = this.zzv) != null ? str8.equals(place.getInternationalPhoneNumber()) : place.getInternationalPhoneNumber() == null) && ((str9 = this.zzw) != null ? str9.equals(place.getNationalPhoneNumber()) : place.getNationalPhoneNumber() == null) && ((list = this.zzx) != null ? list.equals(place.getPhotoMetadatas()) : place.getPhotoMetadatas() == null) && ((list2 = this.zzy) != null ? list2.equals(place.getReviews()) : place.getReviews() == null) && ((list3 = this.zzz) != null ? list3.equals(place.getPlaceTypes()) : place.getPlaceTypes() == null) && ((plusCode = this.zzA) != null ? plusCode.equals(place.getPlusCode()) : place.getPlusCode() == null) && ((num2 = this.zzB) != null ? num2.equals(place.getPriceLevel()) : place.getPriceLevel() == null) && ((zzgaVar = this.zzC) != null ? zzgaVar.equals(place.zza()) : place.zza() == null) && ((str10 = this.zzD) != null ? str10.equals(place.getPrimaryType()) : place.getPrimaryType() == null) && ((str11 = this.zzE) != null ? str11.equals(place.getPrimaryTypeDisplayName()) : place.getPrimaryTypeDisplayName() == null) && ((str12 = this.zzF) != null ? str12.equals(place.getPrimaryTypeDisplayNameLanguageCode()) : place.getPrimaryTypeDisplayNameLanguageCode() == null) && ((d10 = this.zzG) != null ? d10.equals(place.getRating()) : place.getRating() == null) && this.zzH.equals(place.getReservable()) && ((list4 = this.zzI) != null ? list4.equals(place.getSecondaryOpeningHours()) : place.getSecondaryOpeningHours() == null) && ((list5 = this.zzJ) != null ? list5.equals(place.getCurrentSecondaryOpeningHours()) : place.getCurrentSecondaryOpeningHours() == null) && this.zzK.equals(place.getServesBeer()) && this.zzL.equals(place.getServesBreakfast()) && this.zzM.equals(place.getServesBrunch()) && this.zzN.equals(place.getServesDinner()) && this.zzO.equals(place.getServesLunch()) && this.zzP.equals(place.getServesVegetarianFood()) && this.zzQ.equals(place.getServesWine()) && this.zzR.equals(place.getTakeout()) && ((num3 = this.zzS) != null ? num3.equals(place.getUserRatingCount()) : place.getUserRatingCount() == null) && ((num4 = this.zzT) != null ? num4.equals(place.getUtcOffsetMinutes()) : place.getUtcOffsetMinutes() == null) && ((latLngBounds = this.zzU) != null ? latLngBounds.equals(place.getViewport()) : place.getViewport() == null) && ((uri = this.zzV) != null ? uri.equals(place.getWebsiteUri()) : place.getWebsiteUri() == null) && ((uri2 = this.zzW) != null ? uri2.equals(place.getGoogleMapsUri()) : place.getGoogleMapsUri() == null) && ((accessibilityOptions = this.zzX) != null ? accessibilityOptions.equals(place.getAccessibilityOptions()) : place.getAccessibilityOptions() == null) && ((parkingOptions = this.zzY) != null ? parkingOptions.equals(place.getParkingOptions()) : place.getParkingOptions() == null) && ((paymentOptions = this.zzZ) != null ? paymentOptions.equals(place.getPaymentOptions()) : place.getPaymentOptions() == null) && ((eVChargeOptions = this.zzaa) != null ? eVChargeOptions.equals(place.getEvChargeOptions()) : place.getEvChargeOptions() == null) && this.zzab.equals(place.getOutdoorSeating()) && this.zzac.equals(place.getLiveMusic()) && this.zzad.equals(place.getMenuForChildren()) && this.zzae.equals(place.getServesCocktails()) && this.zzaf.equals(place.getServesDessert()) && this.zzag.equals(place.getServesCoffee()) && this.zzah.equals(place.getGoodForChildren()) && this.zzai.equals(place.getAllowsDogs()) && this.zzaj.equals(place.getRestroom()) && this.zzak.equals(place.getGoodForGroups()) && this.zzal.equals(place.getGoodForWatchingSports()) && ((list6 = this.zzam) != null ? list6.equals(place.getSubDestinations()) : place.getSubDestinations() == null) && ((fuelOptions = this.zzan) != null ? fuelOptions.equals(place.getFuelOptions()) : place.getFuelOptions() == null) && this.zzao.equals(place.getPureServiceAreaBusiness()) && ((generativeSummary = this.zzap) != null ? generativeSummary.equals(place.getGenerativeSummary()) : place.getGenerativeSummary() == null) && ((evChargeAmenitySummary = this.zzaq) != null ? evChargeAmenitySummary.equals(place.getEvChargeAmenitySummary()) : place.getEvChargeAmenitySummary() == null) && ((neighborhoodSummary = this.zzar) != null ? neighborhoodSummary.equals(place.getNeighborhoodSummary()) : place.getNeighborhoodSummary() == null) && ((reviewSummary = this.zzas) != null ? reviewSummary.equals(place.getReviewSummary()) : place.getReviewSummary() == null)) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public AccessibilityOptions getAccessibilityOptions() {
        return this.zzX;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public AddressComponents getAddressComponents() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public String getAdrFormatAddress() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getAllowsDogs() {
        return this.zzai;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public List<String> getAttributions() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public Place.BusinessStatus getBusinessStatus() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public ConsumerAlert getConsumerAlert() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getCurbsidePickup() {
        return this.zzh;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public OpeningHours getCurrentOpeningHours() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public List<OpeningHours> getCurrentSecondaryOpeningHours() {
        return this.zzJ;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getDelivery() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getDineIn() {
        return this.zzk;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public String getDisplayName() {
        return this.zzr;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public String getDisplayNameLanguageCode() {
        return this.zzs;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public String getEditorialSummary() {
        return this.zzl;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public String getEditorialSummaryLanguageCode() {
        return this.zzm;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public EvChargeAmenitySummary getEvChargeAmenitySummary() {
        return this.zzaq;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public EVChargeOptions getEvChargeOptions() {
        return this.zzaa;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public String getFormattedAddress() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public FuelOptions getFuelOptions() {
        return this.zzan;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public GenerativeSummary getGenerativeSummary() {
        return this.zzap;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getGoodForChildren() {
        return this.zzah;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getGoodForGroups() {
        return this.zzak;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getGoodForWatchingSports() {
        return this.zzal;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public Uri getGoogleMapsUri() {
        return this.zzW;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @l
    @q0
    public Integer getIconBackgroundColor() {
        return this.zzn;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public String getIconMaskUrl() {
        return this.zzo;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public String getId() {
        return this.zzp;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public String getInternationalPhoneNumber() {
        return this.zzv;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getLiveMusic() {
        return this.zzac;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public LatLng getLocation() {
        return this.zzq;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getMenuForChildren() {
        return this.zzad;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public String getNationalPhoneNumber() {
        return this.zzw;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public NeighborhoodSummary getNeighborhoodSummary() {
        return this.zzar;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public OpeningHours getOpeningHours() {
        return this.zzu;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getOutdoorSeating() {
        return this.zzab;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public ParkingOptions getParkingOptions() {
        return this.zzY;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public PaymentOptions getPaymentOptions() {
        return this.zzZ;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public List<PhotoMetadata> getPhotoMetadatas() {
        return this.zzx;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public List<String> getPlaceTypes() {
        return this.zzz;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public PlusCode getPlusCode() {
        return this.zzA;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    @g0(from = 0, to = 4)
    public Integer getPriceLevel() {
        return this.zzB;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public String getPrimaryType() {
        return this.zzD;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public String getPrimaryTypeDisplayName() {
        return this.zzE;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public String getPrimaryTypeDisplayNameLanguageCode() {
        return this.zzF;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getPureServiceAreaBusiness() {
        return this.zzao;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    @x(from = 1.0d, to = 5.0d)
    public Double getRating() {
        return this.zzG;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getReservable() {
        return this.zzH;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public String getResourceName() {
        return this.zzt;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getRestroom() {
        return this.zzaj;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public ReviewSummary getReviewSummary() {
        return this.zzas;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public List<Review> getReviews() {
        return this.zzy;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public List<OpeningHours> getSecondaryOpeningHours() {
        return this.zzI;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesBeer() {
        return this.zzK;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesBreakfast() {
        return this.zzL;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesBrunch() {
        return this.zzM;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesCocktails() {
        return this.zzae;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesCoffee() {
        return this.zzag;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesDessert() {
        return this.zzaf;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesDinner() {
        return this.zzN;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesLunch() {
        return this.zzO;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesVegetarianFood() {
        return this.zzP;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesWine() {
        return this.zzQ;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public String getShortFormattedAddress() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public List<SubDestination> getSubDestinations() {
        return this.zzam;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getTakeout() {
        return this.zzR;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    @g0(from = 0)
    public Integer getUserRatingCount() {
        return this.zzS;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public Integer getUtcOffsetMinutes() {
        return this.zzT;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public LatLngBounds getViewport() {
        return this.zzU;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public Uri getWebsiteUri() {
        return this.zzV;
    }

    public final int hashCode() {
        String str = this.zza;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.zzb;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        int i10 = iHashCode ^ 1000003;
        String str3 = this.zzc;
        int iHashCode3 = ((((i10 * 1000003) ^ iHashCode2) * 1000003) ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        AddressComponents addressComponents = this.zzd;
        int iHashCode4 = (iHashCode3 ^ (addressComponents == null ? 0 : addressComponents.hashCode())) * 1000003;
        List list = this.zze;
        int iHashCode5 = (iHashCode4 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        Place.BusinessStatus businessStatus = this.zzf;
        int iHashCode6 = (iHashCode5 ^ (businessStatus == null ? 0 : businessStatus.hashCode())) * 1000003;
        ConsumerAlert consumerAlert = this.zzg;
        int iHashCode7 = (((iHashCode6 ^ (consumerAlert == null ? 0 : consumerAlert.hashCode())) * 1000003) ^ this.zzh.hashCode()) * 1000003;
        OpeningHours openingHours = this.zzi;
        int iHashCode8 = (((((iHashCode7 ^ (openingHours == null ? 0 : openingHours.hashCode())) * 1000003) ^ this.zzj.hashCode()) * 1000003) ^ this.zzk.hashCode()) * 1000003;
        String str4 = this.zzl;
        int iHashCode9 = (iHashCode8 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.zzm;
        int iHashCode10 = (iHashCode9 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        Integer num = this.zzn;
        int iHashCode11 = (iHashCode10 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str6 = this.zzo;
        int iHashCode12 = (iHashCode11 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.zzp;
        int iHashCode13 = (iHashCode12 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        LatLng latLng = this.zzq;
        int iHashCode14 = (iHashCode13 ^ (latLng == null ? 0 : latLng.hashCode())) * 1000003;
        String str8 = this.zzr;
        int iHashCode15 = (iHashCode14 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.zzs;
        int iHashCode16 = (iHashCode15 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.zzt;
        int iHashCode17 = (iHashCode16 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        OpeningHours openingHours2 = this.zzu;
        int iHashCode18 = (iHashCode17 ^ (openingHours2 == null ? 0 : openingHours2.hashCode())) * 1000003;
        String str11 = this.zzv;
        int iHashCode19 = (iHashCode18 ^ (str11 == null ? 0 : str11.hashCode())) * 1000003;
        String str12 = this.zzw;
        int iHashCode20 = (iHashCode19 ^ (str12 == null ? 0 : str12.hashCode())) * 1000003;
        List list2 = this.zzx;
        int iHashCode21 = (iHashCode20 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        List list3 = this.zzy;
        int iHashCode22 = (iHashCode21 ^ (list3 == null ? 0 : list3.hashCode())) * 1000003;
        List list4 = this.zzz;
        int iHashCode23 = (iHashCode22 ^ (list4 == null ? 0 : list4.hashCode())) * 1000003;
        PlusCode plusCode = this.zzA;
        int iHashCode24 = (iHashCode23 ^ (plusCode == null ? 0 : plusCode.hashCode())) * 1000003;
        Integer num2 = this.zzB;
        int iHashCode25 = (iHashCode24 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        zzga zzgaVar = this.zzC;
        int iHashCode26 = (iHashCode25 ^ (zzgaVar == null ? 0 : zzgaVar.hashCode())) * 1000003;
        String str13 = this.zzD;
        int iHashCode27 = (iHashCode26 ^ (str13 == null ? 0 : str13.hashCode())) * 1000003;
        String str14 = this.zzE;
        int iHashCode28 = (iHashCode27 ^ (str14 == null ? 0 : str14.hashCode())) * 1000003;
        String str15 = this.zzF;
        int iHashCode29 = (iHashCode28 ^ (str15 == null ? 0 : str15.hashCode())) * 1000003;
        Double d10 = this.zzG;
        int iHashCode30 = (((iHashCode29 ^ (d10 == null ? 0 : d10.hashCode())) * 1000003) ^ this.zzH.hashCode()) * 1000003;
        List list5 = this.zzI;
        int iHashCode31 = (iHashCode30 ^ (list5 == null ? 0 : list5.hashCode())) * 1000003;
        List list6 = this.zzJ;
        int iHashCode32 = (((((((((((((((((iHashCode31 ^ (list6 == null ? 0 : list6.hashCode())) * 1000003) ^ this.zzK.hashCode()) * 1000003) ^ this.zzL.hashCode()) * 1000003) ^ this.zzM.hashCode()) * 1000003) ^ this.zzN.hashCode()) * 1000003) ^ this.zzO.hashCode()) * 1000003) ^ this.zzP.hashCode()) * 1000003) ^ this.zzQ.hashCode()) * 1000003) ^ this.zzR.hashCode()) * 1000003;
        Integer num3 = this.zzS;
        int iHashCode33 = (iHashCode32 ^ (num3 == null ? 0 : num3.hashCode())) * 1000003;
        Integer num4 = this.zzT;
        int iHashCode34 = (iHashCode33 ^ (num4 == null ? 0 : num4.hashCode())) * 1000003;
        LatLngBounds latLngBounds = this.zzU;
        int iHashCode35 = (iHashCode34 ^ (latLngBounds == null ? 0 : latLngBounds.hashCode())) * 1000003;
        Uri uri = this.zzV;
        int iHashCode36 = (iHashCode35 ^ (uri == null ? 0 : uri.hashCode())) * 1000003;
        Uri uri2 = this.zzW;
        int iHashCode37 = (iHashCode36 ^ (uri2 == null ? 0 : uri2.hashCode())) * 1000003;
        AccessibilityOptions accessibilityOptions = this.zzX;
        int iHashCode38 = (iHashCode37 ^ (accessibilityOptions == null ? 0 : accessibilityOptions.hashCode())) * 1000003;
        ParkingOptions parkingOptions = this.zzY;
        int iHashCode39 = (iHashCode38 ^ (parkingOptions == null ? 0 : parkingOptions.hashCode())) * 1000003;
        PaymentOptions paymentOptions = this.zzZ;
        int iHashCode40 = (iHashCode39 ^ (paymentOptions == null ? 0 : paymentOptions.hashCode())) * 1000003;
        EVChargeOptions eVChargeOptions = this.zzaa;
        int iHashCode41 = (((((((((((((((((((((((iHashCode40 ^ (eVChargeOptions == null ? 0 : eVChargeOptions.hashCode())) * 1000003) ^ this.zzab.hashCode()) * 1000003) ^ this.zzac.hashCode()) * 1000003) ^ this.zzad.hashCode()) * 1000003) ^ this.zzae.hashCode()) * 1000003) ^ this.zzaf.hashCode()) * 1000003) ^ this.zzag.hashCode()) * 1000003) ^ this.zzah.hashCode()) * 1000003) ^ this.zzai.hashCode()) * 1000003) ^ this.zzaj.hashCode()) * 1000003) ^ this.zzak.hashCode()) * 1000003) ^ this.zzal.hashCode()) * 1000003;
        List list7 = this.zzam;
        int iHashCode42 = (iHashCode41 ^ (list7 == null ? 0 : list7.hashCode())) * 1000003;
        FuelOptions fuelOptions = this.zzan;
        int iHashCode43 = (((iHashCode42 ^ (fuelOptions == null ? 0 : fuelOptions.hashCode())) * 1000003) ^ this.zzao.hashCode()) * 1000003;
        GenerativeSummary generativeSummary = this.zzap;
        int iHashCode44 = (iHashCode43 ^ (generativeSummary == null ? 0 : generativeSummary.hashCode())) * 1000003;
        EvChargeAmenitySummary evChargeAmenitySummary = this.zzaq;
        int iHashCode45 = (iHashCode44 ^ (evChargeAmenitySummary == null ? 0 : evChargeAmenitySummary.hashCode())) * 1000003;
        NeighborhoodSummary neighborhoodSummary = this.zzar;
        int iHashCode46 = (iHashCode45 ^ (neighborhoodSummary == null ? 0 : neighborhoodSummary.hashCode())) * 1000003;
        ReviewSummary reviewSummary = this.zzas;
        return iHashCode46 ^ (reviewSummary != null ? reviewSummary.hashCode() : 0);
    }

    public final String toString() {
        List list = this.zzJ;
        List list2 = this.zzI;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzH;
        zzga zzgaVar = this.zzC;
        PlusCode plusCode = this.zzA;
        List list3 = this.zzz;
        List list4 = this.zzy;
        List list5 = this.zzx;
        OpeningHours openingHours = this.zzu;
        LatLng latLng = this.zzq;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue2 = this.zzk;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue3 = this.zzj;
        OpeningHours openingHours2 = this.zzi;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue4 = this.zzh;
        ConsumerAlert consumerAlert = this.zzg;
        Place.BusinessStatus businessStatus = this.zzf;
        String strValueOf = String.valueOf(this.zzd);
        String strValueOf2 = String.valueOf(this.zze);
        String strValueOf3 = String.valueOf(businessStatus);
        String strValueOf4 = String.valueOf(consumerAlert);
        String string = booleanPlaceAttributeValue4.toString();
        String strValueOf5 = String.valueOf(openingHours2);
        String string2 = booleanPlaceAttributeValue3.toString();
        String string3 = booleanPlaceAttributeValue2.toString();
        String strValueOf6 = String.valueOf(latLng);
        String strValueOf7 = String.valueOf(openingHours);
        String strValueOf8 = String.valueOf(list5);
        String strValueOf9 = String.valueOf(list4);
        String strValueOf10 = String.valueOf(list3);
        String strValueOf11 = String.valueOf(plusCode);
        String strValueOf12 = String.valueOf(zzgaVar);
        String string4 = booleanPlaceAttributeValue.toString();
        String strValueOf13 = String.valueOf(list2);
        String strValueOf14 = String.valueOf(list);
        String string5 = this.zzK.toString();
        ReviewSummary reviewSummary = this.zzas;
        NeighborhoodSummary neighborhoodSummary = this.zzar;
        EvChargeAmenitySummary evChargeAmenitySummary = this.zzaq;
        GenerativeSummary generativeSummary = this.zzap;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue5 = this.zzao;
        FuelOptions fuelOptions = this.zzan;
        List list6 = this.zzam;
        String str = this.zza;
        String str2 = this.zzb;
        String str3 = this.zzc;
        String str4 = this.zzl;
        String str5 = this.zzm;
        Integer num = this.zzn;
        String str6 = this.zzo;
        String str7 = this.zzp;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue6 = this.zzL;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue7 = this.zzM;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue8 = this.zzN;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue9 = this.zzO;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue10 = this.zzP;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue11 = this.zzQ;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue12 = this.zzR;
        LatLngBounds latLngBounds = this.zzU;
        Uri uri = this.zzV;
        Uri uri2 = this.zzW;
        AccessibilityOptions accessibilityOptions = this.zzX;
        ParkingOptions parkingOptions = this.zzY;
        PaymentOptions paymentOptions = this.zzZ;
        EVChargeOptions eVChargeOptions = this.zzaa;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue13 = this.zzab;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue14 = this.zzac;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue15 = this.zzad;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue16 = this.zzae;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue17 = this.zzaf;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue18 = this.zzag;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue19 = this.zzah;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue20 = this.zzai;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue21 = this.zzaj;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue22 = this.zzak;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue23 = this.zzal;
        String string6 = booleanPlaceAttributeValue6.toString();
        String string7 = booleanPlaceAttributeValue7.toString();
        String string8 = booleanPlaceAttributeValue8.toString();
        String string9 = booleanPlaceAttributeValue9.toString();
        String string10 = booleanPlaceAttributeValue10.toString();
        String string11 = booleanPlaceAttributeValue11.toString();
        String string12 = booleanPlaceAttributeValue12.toString();
        String strValueOf15 = String.valueOf(latLngBounds);
        String strValueOf16 = String.valueOf(uri);
        String strValueOf17 = String.valueOf(uri2);
        String strValueOf18 = String.valueOf(accessibilityOptions);
        String strValueOf19 = String.valueOf(parkingOptions);
        String strValueOf20 = String.valueOf(paymentOptions);
        String strValueOf21 = String.valueOf(eVChargeOptions);
        String string13 = booleanPlaceAttributeValue13.toString();
        String string14 = booleanPlaceAttributeValue14.toString();
        String string15 = booleanPlaceAttributeValue15.toString();
        String string16 = booleanPlaceAttributeValue16.toString();
        String string17 = booleanPlaceAttributeValue17.toString();
        String string18 = booleanPlaceAttributeValue18.toString();
        String string19 = booleanPlaceAttributeValue19.toString();
        String string20 = booleanPlaceAttributeValue20.toString();
        String string21 = booleanPlaceAttributeValue21.toString();
        String string22 = booleanPlaceAttributeValue22.toString();
        String string23 = booleanPlaceAttributeValue23.toString();
        String strValueOf22 = String.valueOf(list6);
        String strValueOf23 = String.valueOf(fuelOptions);
        String string24 = booleanPlaceAttributeValue5.toString();
        String strValueOf24 = String.valueOf(generativeSummary);
        String strValueOf25 = String.valueOf(evChargeAmenitySummary);
        String strValueOf26 = String.valueOf(neighborhoodSummary);
        String strValueOf27 = String.valueOf(reviewSummary);
        int length = String.valueOf(str).length();
        int length2 = String.valueOf(str2).length();
        int length3 = String.valueOf(str3).length();
        int length4 = strValueOf.length();
        int length5 = strValueOf2.length();
        int length6 = strValueOf3.length();
        int length7 = strValueOf4.length();
        int length8 = string.length();
        int length9 = strValueOf5.length();
        int length10 = string2.length();
        int length11 = string3.length();
        int length12 = String.valueOf(str4).length();
        int length13 = String.valueOf(str5).length();
        int length14 = String.valueOf(num).length();
        int length15 = String.valueOf(str6).length();
        int length16 = String.valueOf(str7).length();
        Double d10 = this.zzG;
        String str8 = this.zzF;
        String str9 = this.zzE;
        String str10 = this.zzD;
        Integer num2 = this.zzB;
        String str11 = this.zzw;
        String str12 = this.zzv;
        String str13 = this.zzt;
        String str14 = this.zzs;
        String str15 = this.zzr;
        int i10 = length + 47 + length2 + 19 + length3 + 20 + length4 + 15 + length5 + 17 + length6 + 16 + length7 + 17 + length8 + 22 + length9 + 11 + length10 + 9 + length11 + 19 + length12 + 31 + length13 + 22 + length14 + 14 + length15 + 5 + length16;
        int length17 = strValueOf6.length();
        int length18 = String.valueOf(str15).length();
        int length19 = String.valueOf(str14).length();
        int length20 = String.valueOf(str13).length();
        int length21 = strValueOf7.length();
        int length22 = String.valueOf(str12).length();
        int length23 = String.valueOf(str11).length();
        int length24 = strValueOf8.length();
        int length25 = strValueOf9.length();
        int length26 = strValueOf10.length();
        int length27 = strValueOf11.length();
        int length28 = String.valueOf(num2).length();
        int length29 = strValueOf12.length();
        int length30 = String.valueOf(str10).length();
        int length31 = String.valueOf(str9).length();
        int length32 = String.valueOf(str8).length();
        int length33 = String.valueOf(d10).length();
        int length34 = string4.length();
        int length35 = strValueOf13.length();
        int length36 = strValueOf14.length();
        int length37 = string5.length();
        int length38 = string6.length();
        int length39 = string7.length();
        int length40 = string8.length();
        int length41 = string9.length();
        int length42 = string10.length();
        int length43 = string11.length();
        int length44 = string12.length();
        Integer num3 = this.zzT;
        Integer num4 = this.zzS;
        StringBuilder sb2 = new StringBuilder(strValueOf27.length() + a.a(strValueOf26, a.a(strValueOf25, a.a(strValueOf24, a.a(string24, a.a(strValueOf23, a.a(strValueOf22, a.a(string23, a.a(string22, a.a(string21, a.a(string20, a.a(string19, a.a(string18, a.a(string17, a.a(string16, a.a(string15, a.a(string14, a.a(string13, a.a(strValueOf21, a.a(strValueOf20, a.a(strValueOf19, a.a(strValueOf18, a.a(strValueOf17, a.a(strValueOf16, a.a(strValueOf15, String.valueOf(num3).length() + a.a(String.valueOf(num4), i10 + 11 + length17 + 14 + length18 + 26 + length19 + 15 + length20 + 15 + length21 + 27 + length22 + 22 + length23 + 17 + length24 + 10 + length25 + 13 + length26 + 11 + length27 + 13 + length28 + 13 + length29 + 14 + length30 + 25 + length31 + 37 + length32 + 9 + length33 + 13 + length34 + 24 + length35 + 31 + length36 + 13 + length37 + 18 + length38 + 15 + length39 + 15 + length40 + 14 + length41 + 23 + length42 + 13 + length43 + 10 + length44 + 18, 19) + 11, 13), 16), 23), 17), 17), 18), 17), 12), 18), 18), 16), 15), 18), 13), 11), 16), 24), 18), 14), 26), 20), 25), 22), 16) + 1);
        p.a(sb2, "Place{formattedAddress=", str, ", shortFormattedAddress=", str2);
        p.a(sb2, ", adrFormatAddress=", str3, ", addressComponents=", strValueOf);
        p.a(sb2, ", attributions=", strValueOf2, ", businessStatus=", strValueOf3);
        p.a(sb2, ", consumerAlert=", strValueOf4, ", curbsidePickup=", string);
        p.a(sb2, ", currentOpeningHours=", strValueOf5, ", delivery=", string2);
        p.a(sb2, ", dineIn=", string3, ", editorialSummary=", str4);
        sb2.append(", editorialSummaryLanguageCode=");
        sb2.append(str5);
        sb2.append(", iconBackgroundColor=");
        sb2.append(num);
        p.a(sb2, ", iconMaskUrl=", str6, ", id=", str7);
        p.a(sb2, ", location=", strValueOf6, ", displayName=", str15);
        p.a(sb2, ", displayNameLanguageCode=", str14, ", resourceName=", str13);
        p.a(sb2, ", openingHours=", strValueOf7, ", internationalPhoneNumber=", str12);
        p.a(sb2, ", nationalPhoneNumber=", str11, ", photoMetadatas=", strValueOf8);
        p.a(sb2, ", reviews=", strValueOf9, ", placeTypes=", strValueOf10);
        sb2.append(", plusCode=");
        sb2.append(strValueOf11);
        sb2.append(", priceLevel=");
        sb2.append(num2);
        p.a(sb2, ", priceRange=", strValueOf12, ", primaryType=", str10);
        p.a(sb2, ", primaryTypeDisplayName=", str9, ", primaryTypeDisplayNameLanguageCode=", str8);
        sb2.append(", rating=");
        sb2.append(d10);
        sb2.append(", reservable=");
        sb2.append(string4);
        p.a(sb2, ", secondaryOpeningHours=", strValueOf13, ", currentSecondaryOpeningHours=", strValueOf14);
        p.a(sb2, ", servesBeer=", string5, ", servesBreakfast=", string6);
        p.a(sb2, ", servesBrunch=", string7, ", servesDinner=", string8);
        p.a(sb2, ", servesLunch=", string9, ", servesVegetarianFood=", string10);
        p.a(sb2, ", servesWine=", string11, ", takeout=", string12);
        sb2.append(", userRatingCount=");
        sb2.append(num4);
        sb2.append(", utcOffsetMinutes=");
        sb2.append(num3);
        p.a(sb2, ", viewport=", strValueOf15, ", websiteUri=", strValueOf16);
        p.a(sb2, ", googleMapsUri=", strValueOf17, ", accessibilityOptions=", strValueOf18);
        p.a(sb2, ", parkingOptions=", strValueOf19, ", paymentOptions=", strValueOf20);
        p.a(sb2, ", evChargeOptions=", strValueOf21, ", outdoorSeating=", string13);
        p.a(sb2, ", liveMusic=", string14, ", menuForChildren=", string15);
        p.a(sb2, ", servesCocktails=", string16, ", servesDessert=", string17);
        p.a(sb2, ", servesCoffee=", string18, ", goodForChildren=", string19);
        p.a(sb2, ", allowsDogs=", string20, ", restroom=", string21);
        p.a(sb2, ", goodForGroups=", string22, ", goodForWatchingSports=", string23);
        p.a(sb2, ", subDestinations=", strValueOf22, ", fuelOptions=", strValueOf23);
        p.a(sb2, ", pureServiceAreaBusiness=", string24, ", generativeSummary=", strValueOf24);
        p.a(sb2, ", evChargeAmenitySummary=", strValueOf25, ", neighborhoodSummary=", strValueOf26);
        return v0.a(sb2, ", reviewSummary=", strValueOf27, "}");
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @q0
    public final zzga zza() {
        return this.zzC;
    }
}