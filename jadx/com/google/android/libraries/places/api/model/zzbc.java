package com.google.android.libraries.places.api.model;

import android.net.Uri;
import androidx.annotation.q0;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.libraries.places.api.model.Place;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbc extends Place.Builder {
    private PlusCode zzA;
    private Integer zzB;
    private zzga zzC;
    private String zzD;
    private String zzE;
    private String zzF;
    private Double zzG;
    private Place.BooleanPlaceAttributeValue zzH;
    private List zzI;
    private List zzJ;
    private Place.BooleanPlaceAttributeValue zzK;
    private Place.BooleanPlaceAttributeValue zzL;
    private Place.BooleanPlaceAttributeValue zzM;
    private Place.BooleanPlaceAttributeValue zzN;
    private Place.BooleanPlaceAttributeValue zzO;
    private Place.BooleanPlaceAttributeValue zzP;
    private Place.BooleanPlaceAttributeValue zzQ;
    private Place.BooleanPlaceAttributeValue zzR;
    private Integer zzS;
    private Integer zzT;
    private LatLngBounds zzU;
    private Uri zzV;
    private Uri zzW;
    private AccessibilityOptions zzX;
    private ParkingOptions zzY;
    private PaymentOptions zzZ;
    private String zza;
    private EVChargeOptions zzaa;
    private Place.BooleanPlaceAttributeValue zzab;
    private Place.BooleanPlaceAttributeValue zzac;
    private Place.BooleanPlaceAttributeValue zzad;
    private Place.BooleanPlaceAttributeValue zzae;
    private Place.BooleanPlaceAttributeValue zzaf;
    private Place.BooleanPlaceAttributeValue zzag;
    private Place.BooleanPlaceAttributeValue zzah;
    private Place.BooleanPlaceAttributeValue zzai;
    private Place.BooleanPlaceAttributeValue zzaj;
    private Place.BooleanPlaceAttributeValue zzak;
    private Place.BooleanPlaceAttributeValue zzal;
    private List zzam;
    private FuelOptions zzan;
    private Place.BooleanPlaceAttributeValue zzao;
    private GenerativeSummary zzap;
    private EvChargeAmenitySummary zzaq;
    private NeighborhoodSummary zzar;
    private ReviewSummary zzas;
    private String zzb;
    private String zzc;
    private AddressComponents zzd;
    private List zze;
    private Place.BusinessStatus zzf;
    private ConsumerAlert zzg;
    private Place.BooleanPlaceAttributeValue zzh;
    private OpeningHours zzi;
    private Place.BooleanPlaceAttributeValue zzj;
    private Place.BooleanPlaceAttributeValue zzk;
    private String zzl;
    private String zzm;
    private Integer zzn;
    private String zzo;
    private String zzp;
    private LatLng zzq;
    private String zzr;
    private String zzs;
    private String zzt;
    private OpeningHours zzu;
    private String zzv;
    private String zzw;
    private List zzx;
    private List zzy;
    private List zzz;

    zzbc() {
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final AccessibilityOptions getAccessibilityOptions() {
        return this.zzX;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final AddressComponents getAddressComponents() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final String getAdrFormatAddress() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getAllowsDogs() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzai;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"allowsDogs\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final List<String> getAttributions() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final Place.BusinessStatus getBusinessStatus() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final ConsumerAlert getConsumerAlert() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getCurbsidePickup() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzh;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"curbsidePickup\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final OpeningHours getCurrentOpeningHours() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final List<OpeningHours> getCurrentSecondaryOpeningHours() {
        return this.zzJ;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getDelivery() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzj;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"delivery\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getDineIn() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzk;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"dineIn\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final String getDisplayName() {
        return this.zzr;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final String getDisplayNameLanguageCode() {
        return this.zzs;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final String getEditorialSummary() {
        return this.zzl;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final String getEditorialSummaryLanguageCode() {
        return this.zzm;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final EvChargeAmenitySummary getEvChargeAmenitySummary() {
        return this.zzaq;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final EVChargeOptions getEvChargeOptions() {
        return this.zzaa;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final String getFormattedAddress() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final FuelOptions getFuelOptions() {
        return this.zzan;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final GenerativeSummary getGenerativeSummary() {
        return this.zzap;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getGoodForChildren() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzah;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"goodForChildren\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getGoodForGroups() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzak;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"goodForGroups\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getGoodForWatchingSports() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzal;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"goodForWatchingSports\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final Uri getGoogleMapsUri() {
        return this.zzW;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final Integer getIconBackgroundColor() {
        return this.zzn;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final String getIconMaskUrl() {
        return this.zzo;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final String getId() {
        return this.zzp;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final String getInternationalPhoneNumber() {
        return this.zzv;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getLiveMusic() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzac;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"liveMusic\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final LatLng getLocation() {
        return this.zzq;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getMenuForChildren() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzad;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"menuForChildren\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final String getNationalPhoneNumber() {
        return this.zzw;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final NeighborhoodSummary getNeighborhoodSummary() {
        return this.zzar;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final OpeningHours getOpeningHours() {
        return this.zzu;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getOutdoorSeating() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzab;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"outdoorSeating\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final ParkingOptions getParkingOptions() {
        return this.zzY;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final PaymentOptions getPaymentOptions() {
        return this.zzZ;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final List<PhotoMetadata> getPhotoMetadatas() {
        return this.zzx;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final List<String> getPlaceTypes() {
        return this.zzz;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final PlusCode getPlusCode() {
        return this.zzA;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final Integer getPriceLevel() {
        return this.zzB;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final String getPrimaryType() {
        return this.zzD;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final String getPrimaryTypeDisplayName() {
        return this.zzE;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final String getPrimaryTypeDisplayNameLanguageCode() {
        return this.zzF;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getPureServiceAreaBusiness() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzao;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"pureServiceAreaBusiness\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final Double getRating() {
        return this.zzG;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getReservable() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzH;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"reservable\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final String getResourceName() {
        return this.zzt;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getRestroom() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzaj;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"restroom\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final ReviewSummary getReviewSummary() {
        return this.zzas;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final List<Review> getReviews() {
        return this.zzy;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final List<OpeningHours> getSecondaryOpeningHours() {
        return this.zzI;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getServesBeer() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzK;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"servesBeer\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getServesBreakfast() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzL;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"servesBreakfast\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getServesBrunch() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzM;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"servesBrunch\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getServesCocktails() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzae;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"servesCocktails\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getServesCoffee() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzag;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"servesCoffee\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getServesDessert() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzaf;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"servesDessert\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getServesDinner() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzN;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"servesDinner\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getServesLunch() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzO;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"servesLunch\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getServesVegetarianFood() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzP;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"servesVegetarianFood\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getServesWine() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzQ;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"servesWine\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final String getShortFormattedAddress() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final List<SubDestination> getSubDestinations() {
        return this.zzam;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getTakeout() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzR;
        if (booleanPlaceAttributeValue != null) {
            return booleanPlaceAttributeValue;
        }
        throw new IllegalStateException("Property \"takeout\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final Integer getUserRatingCount() {
        return this.zzS;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final Integer getUtcOffsetMinutes() {
        return this.zzT;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final LatLngBounds getViewport() {
        return this.zzU;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @q0
    public final Uri getWebsiteUri() {
        return this.zzV;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setAccessibilityOptions(@q0 AccessibilityOptions accessibilityOptions) {
        this.zzX = accessibilityOptions;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setAddressComponents(@q0 AddressComponents addressComponents) {
        this.zzd = addressComponents;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setAdrFormatAddress(@q0 String str) {
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setAllowsDogs(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null allowsDogs");
        }
        this.zzai = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setAttributions(@q0 List<String> list) {
        this.zze = list;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setBusinessStatus(@q0 Place.BusinessStatus businessStatus) {
        this.zzf = businessStatus;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setConsumerAlert(@q0 ConsumerAlert consumerAlert) {
        this.zzg = consumerAlert;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setCurbsidePickup(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null curbsidePickup");
        }
        this.zzh = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setCurrentOpeningHours(@q0 OpeningHours openingHours) {
        this.zzi = openingHours;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setCurrentSecondaryOpeningHours(@q0 List<OpeningHours> list) {
        this.zzJ = list;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setDelivery(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null delivery");
        }
        this.zzj = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setDineIn(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null dineIn");
        }
        this.zzk = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setDisplayName(@q0 String str) {
        this.zzr = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setDisplayNameLanguageCode(@q0 String str) {
        this.zzs = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setEditorialSummary(@q0 String str) {
        this.zzl = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setEditorialSummaryLanguageCode(@q0 String str) {
        this.zzm = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setEvChargeAmenitySummary(@q0 EvChargeAmenitySummary evChargeAmenitySummary) {
        this.zzaq = evChargeAmenitySummary;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setEvChargeOptions(@q0 EVChargeOptions eVChargeOptions) {
        this.zzaa = eVChargeOptions;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setFormattedAddress(@q0 String str) {
        this.zza = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setFuelOptions(@q0 FuelOptions fuelOptions) {
        this.zzan = fuelOptions;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setGenerativeSummary(@q0 GenerativeSummary generativeSummary) {
        this.zzap = generativeSummary;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setGoodForChildren(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null goodForChildren");
        }
        this.zzah = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setGoodForGroups(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null goodForGroups");
        }
        this.zzak = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setGoodForWatchingSports(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null goodForWatchingSports");
        }
        this.zzal = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setGoogleMapsUri(@q0 Uri uri) {
        this.zzW = uri;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setIconBackgroundColor(@q0 Integer num) {
        this.zzn = num;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setIconMaskUrl(@q0 String str) {
        this.zzo = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setId(@q0 String str) {
        this.zzp = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setInternationalPhoneNumber(@q0 String str) {
        this.zzv = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setLiveMusic(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null liveMusic");
        }
        this.zzac = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setLocation(@q0 LatLng latLng) {
        this.zzq = latLng;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setMenuForChildren(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null menuForChildren");
        }
        this.zzad = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setNationalPhoneNumber(@q0 String str) {
        this.zzw = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setNeighborhoodSummary(@q0 NeighborhoodSummary neighborhoodSummary) {
        this.zzar = neighborhoodSummary;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setOpeningHours(@q0 OpeningHours openingHours) {
        this.zzu = openingHours;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setOutdoorSeating(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null outdoorSeating");
        }
        this.zzab = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setParkingOptions(@q0 ParkingOptions parkingOptions) {
        this.zzY = parkingOptions;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setPaymentOptions(@q0 PaymentOptions paymentOptions) {
        this.zzZ = paymentOptions;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setPhotoMetadatas(@q0 List<PhotoMetadata> list) {
        this.zzx = list;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setPlaceTypes(@q0 List<String> list) {
        this.zzz = list;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setPlusCode(@q0 PlusCode plusCode) {
        this.zzA = plusCode;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setPriceLevel(@q0 Integer num) {
        this.zzB = num;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setPrimaryType(@q0 String str) {
        this.zzD = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setPrimaryTypeDisplayName(@q0 String str) {
        this.zzE = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setPrimaryTypeDisplayNameLanguageCode(@q0 String str) {
        this.zzF = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setPureServiceAreaBusiness(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null pureServiceAreaBusiness");
        }
        this.zzao = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setRating(@q0 Double d10) {
        this.zzG = d10;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setReservable(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null reservable");
        }
        this.zzH = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setResourceName(@q0 String str) {
        this.zzt = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setRestroom(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null restroom");
        }
        this.zzaj = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setReviewSummary(@q0 ReviewSummary reviewSummary) {
        this.zzas = reviewSummary;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setReviews(@q0 List<Review> list) {
        this.zzy = list;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setSecondaryOpeningHours(@q0 List<OpeningHours> list) {
        this.zzI = list;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setServesBeer(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null servesBeer");
        }
        this.zzK = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setServesBreakfast(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null servesBreakfast");
        }
        this.zzL = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setServesBrunch(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null servesBrunch");
        }
        this.zzM = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setServesCocktails(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null servesCocktails");
        }
        this.zzae = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setServesCoffee(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null servesCoffee");
        }
        this.zzag = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setServesDessert(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null servesDessert");
        }
        this.zzaf = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setServesDinner(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null servesDinner");
        }
        this.zzN = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setServesLunch(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null servesLunch");
        }
        this.zzO = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setServesVegetarianFood(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null servesVegetarianFood");
        }
        this.zzP = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setServesWine(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null servesWine");
        }
        this.zzQ = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setShortFormattedAddress(@q0 String str) {
        this.zzb = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setSubDestinations(@q0 List<SubDestination> list) {
        this.zzam = list;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setTakeout(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null takeout");
        }
        this.zzR = booleanPlaceAttributeValue;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setUserRatingCount(@q0 Integer num) {
        this.zzS = num;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setUtcOffsetMinutes(@q0 Integer num) {
        this.zzT = num;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setViewport(@q0 LatLngBounds latLngBounds) {
        this.zzU = latLngBounds;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setWebsiteUri(@q0 Uri uri) {
        this.zzV = uri;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder zza(@q0 zzga zzgaVar) {
        this.zzC = zzgaVar;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    final Place zzb() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue2;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue3;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue4;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue5;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue6;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue7;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue8;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue9;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue10;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue11;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue12;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue13;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue14;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue15;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue16;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue17;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue18;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue19;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue20;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue21;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue22;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue23;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue24 = this.zzh;
        if (booleanPlaceAttributeValue24 != null && (booleanPlaceAttributeValue = this.zzj) != null && (booleanPlaceAttributeValue2 = this.zzk) != null && (booleanPlaceAttributeValue3 = this.zzH) != null && (booleanPlaceAttributeValue4 = this.zzK) != null && (booleanPlaceAttributeValue5 = this.zzL) != null && (booleanPlaceAttributeValue6 = this.zzM) != null && (booleanPlaceAttributeValue7 = this.zzN) != null && (booleanPlaceAttributeValue8 = this.zzO) != null && (booleanPlaceAttributeValue9 = this.zzP) != null && (booleanPlaceAttributeValue10 = this.zzQ) != null && (booleanPlaceAttributeValue11 = this.zzR) != null && (booleanPlaceAttributeValue12 = this.zzab) != null && (booleanPlaceAttributeValue13 = this.zzac) != null && (booleanPlaceAttributeValue14 = this.zzad) != null && (booleanPlaceAttributeValue15 = this.zzae) != null && (booleanPlaceAttributeValue16 = this.zzaf) != null && (booleanPlaceAttributeValue17 = this.zzag) != null && (booleanPlaceAttributeValue18 = this.zzah) != null && (booleanPlaceAttributeValue19 = this.zzai) != null && (booleanPlaceAttributeValue20 = this.zzaj) != null && (booleanPlaceAttributeValue21 = this.zzak) != null && (booleanPlaceAttributeValue22 = this.zzal) != null && (booleanPlaceAttributeValue23 = this.zzao) != null) {
            return new zzel(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, booleanPlaceAttributeValue24, this.zzi, booleanPlaceAttributeValue, booleanPlaceAttributeValue2, this.zzl, this.zzm, this.zzn, this.zzo, this.zzp, this.zzq, this.zzr, this.zzs, this.zzt, this.zzu, this.zzv, this.zzw, this.zzx, this.zzy, this.zzz, this.zzA, this.zzB, this.zzC, this.zzD, this.zzE, this.zzF, this.zzG, booleanPlaceAttributeValue3, this.zzI, this.zzJ, booleanPlaceAttributeValue4, booleanPlaceAttributeValue5, booleanPlaceAttributeValue6, booleanPlaceAttributeValue7, booleanPlaceAttributeValue8, booleanPlaceAttributeValue9, booleanPlaceAttributeValue10, booleanPlaceAttributeValue11, this.zzS, this.zzT, this.zzU, this.zzV, this.zzW, this.zzX, this.zzY, this.zzZ, this.zzaa, booleanPlaceAttributeValue12, booleanPlaceAttributeValue13, booleanPlaceAttributeValue14, booleanPlaceAttributeValue15, booleanPlaceAttributeValue16, booleanPlaceAttributeValue17, booleanPlaceAttributeValue18, booleanPlaceAttributeValue19, booleanPlaceAttributeValue20, booleanPlaceAttributeValue21, booleanPlaceAttributeValue22, this.zzam, this.zzan, booleanPlaceAttributeValue23, this.zzap, this.zzaq, this.zzar, this.zzas);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.zzh == null) {
            sb2.append(" curbsidePickup");
        }
        if (this.zzj == null) {
            sb2.append(" delivery");
        }
        if (this.zzk == null) {
            sb2.append(" dineIn");
        }
        if (this.zzH == null) {
            sb2.append(" reservable");
        }
        if (this.zzK == null) {
            sb2.append(" servesBeer");
        }
        if (this.zzL == null) {
            sb2.append(" servesBreakfast");
        }
        if (this.zzM == null) {
            sb2.append(" servesBrunch");
        }
        if (this.zzN == null) {
            sb2.append(" servesDinner");
        }
        if (this.zzO == null) {
            sb2.append(" servesLunch");
        }
        if (this.zzP == null) {
            sb2.append(" servesVegetarianFood");
        }
        if (this.zzQ == null) {
            sb2.append(" servesWine");
        }
        if (this.zzR == null) {
            sb2.append(" takeout");
        }
        if (this.zzab == null) {
            sb2.append(" outdoorSeating");
        }
        if (this.zzac == null) {
            sb2.append(" liveMusic");
        }
        if (this.zzad == null) {
            sb2.append(" menuForChildren");
        }
        if (this.zzae == null) {
            sb2.append(" servesCocktails");
        }
        if (this.zzaf == null) {
            sb2.append(" servesDessert");
        }
        if (this.zzag == null) {
            sb2.append(" servesCoffee");
        }
        if (this.zzah == null) {
            sb2.append(" goodForChildren");
        }
        if (this.zzai == null) {
            sb2.append(" allowsDogs");
        }
        if (this.zzaj == null) {
            sb2.append(" restroom");
        }
        if (this.zzak == null) {
            sb2.append(" goodForGroups");
        }
        if (this.zzal == null) {
            sb2.append(" goodForWatchingSports");
        }
        if (this.zzao == null) {
            sb2.append(" pureServiceAreaBusiness");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}