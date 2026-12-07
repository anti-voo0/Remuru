package com.google.android.libraries.places.api.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import androidx.annotation.g0;
import androidx.annotation.l;
import androidx.annotation.q0;
import androidx.annotation.x;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.common.base.j0;
import com.google.common.collect.e9;
import com.google.common.collect.k6;
import java.util.Iterator;
import java.util.List;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class Place implements Parcelable {
    public static final int PRICE_LEVEL_MAX_VALUE = 4;
    public static final int PRICE_LEVEL_MIN_VALUE = 0;
    public static final double RATING_MAX_VALUE = 5.0d;
    public static final double RATING_MIN_VALUE = 1.0d;

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    public enum BooleanPlaceAttributeValue implements Parcelable {
        UNKNOWN,
        TRUE,
        FALSE;


        @RecentlyNonNull
        public static final Parcelable.Creator<BooleanPlaceAttributeValue> CREATOR = new zzfw();

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@RecentlyNonNull Parcel parcel, int i10) {
            parcel.writeString(name());
        }
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @c.a
    public static abstract class Builder {
        @RecentlyNonNull
        public Place build() {
            Place placeZzb = zzb();
            List<String> attributions = placeZzb.getAttributions();
            if (attributions != null) {
                Iterator<String> it = attributions.iterator();
                while (it.hasNext()) {
                    j0.e(!TextUtils.isEmpty(it.next()), "Attributions must not contain null or empty values.");
                }
            }
            Integer priceLevel = placeZzb.getPriceLevel();
            if (priceLevel != null) {
                j0.z(e9.f(0, 4).i(priceLevel), "Price Level must not be out-of-range: %s to %s, but was: %s.", 0, 4, priceLevel);
            }
            Double rating = placeZzb.getRating();
            if (rating != null) {
                Double dValueOf = Double.valueOf(1.0d);
                Double dValueOf2 = Double.valueOf(5.0d);
                j0.z(e9.f(dValueOf, dValueOf2).i(rating), "Rating must not be out-of-range: %s to %s, but was: %s.", dValueOf, dValueOf2, rating);
            }
            Integer userRatingCount = placeZzb.getUserRatingCount();
            if (userRatingCount != null) {
                j0.u(e9.c(0).i(userRatingCount), "User Ratings Total must not be < 0, but was: %s.", userRatingCount);
            }
            if (attributions != null) {
                setAttributions(k6.z(attributions));
            }
            List<PhotoMetadata> photoMetadatas = placeZzb.getPhotoMetadatas();
            if (photoMetadatas != null) {
                setPhotoMetadatas(k6.z(photoMetadatas));
            }
            List<String> placeTypes = placeZzb.getPlaceTypes();
            if (placeTypes != null) {
                setPlaceTypes(k6.z(placeTypes));
            }
            List<OpeningHours> secondaryOpeningHours = placeZzb.getSecondaryOpeningHours();
            if (secondaryOpeningHours != null) {
                setSecondaryOpeningHours(k6.z(secondaryOpeningHours));
            }
            List<Review> reviews = placeZzb.getReviews();
            if (reviews != null) {
                setReviews(k6.z(reviews));
            }
            return zzb();
        }

        @RecentlyNullable
        public abstract AccessibilityOptions getAccessibilityOptions();

        @RecentlyNullable
        public abstract AddressComponents getAddressComponents();

        @RecentlyNullable
        public abstract String getAdrFormatAddress();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getAllowsDogs();

        @RecentlyNullable
        public abstract List<String> getAttributions();

        @RecentlyNullable
        public abstract BusinessStatus getBusinessStatus();

        @RecentlyNullable
        public abstract ConsumerAlert getConsumerAlert();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getCurbsidePickup();

        @RecentlyNullable
        public abstract OpeningHours getCurrentOpeningHours();

        @RecentlyNullable
        public abstract List<OpeningHours> getCurrentSecondaryOpeningHours();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getDelivery();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getDineIn();

        @RecentlyNullable
        public abstract String getDisplayName();

        @RecentlyNullable
        public abstract String getDisplayNameLanguageCode();

        @RecentlyNullable
        public abstract String getEditorialSummary();

        @RecentlyNullable
        public abstract String getEditorialSummaryLanguageCode();

        @RecentlyNullable
        public abstract EvChargeAmenitySummary getEvChargeAmenitySummary();

        @RecentlyNullable
        public abstract EVChargeOptions getEvChargeOptions();

        @RecentlyNullable
        public abstract String getFormattedAddress();

        @RecentlyNullable
        public abstract FuelOptions getFuelOptions();

        @RecentlyNullable
        public abstract GenerativeSummary getGenerativeSummary();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getGoodForChildren();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getGoodForGroups();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getGoodForWatchingSports();

        @RecentlyNullable
        public abstract Uri getGoogleMapsUri();

        @RecentlyNullable
        @l
        public abstract Integer getIconBackgroundColor();

        @RecentlyNullable
        public abstract String getIconMaskUrl();

        @RecentlyNullable
        public abstract String getId();

        @RecentlyNullable
        public abstract String getInternationalPhoneNumber();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getLiveMusic();

        @RecentlyNullable
        public abstract LatLng getLocation();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getMenuForChildren();

        @RecentlyNullable
        public abstract String getNationalPhoneNumber();

        @RecentlyNullable
        public abstract NeighborhoodSummary getNeighborhoodSummary();

        @RecentlyNullable
        public abstract OpeningHours getOpeningHours();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getOutdoorSeating();

        @RecentlyNullable
        public abstract ParkingOptions getParkingOptions();

        @RecentlyNullable
        public abstract PaymentOptions getPaymentOptions();

        @RecentlyNullable
        public abstract List<PhotoMetadata> getPhotoMetadatas();

        @RecentlyNullable
        public abstract List<String> getPlaceTypes();

        @RecentlyNullable
        public abstract PlusCode getPlusCode();

        @RecentlyNullable
        @g0(from = 0, to = 4)
        public abstract Integer getPriceLevel();

        @RecentlyNullable
        public abstract String getPrimaryType();

        @RecentlyNullable
        public abstract String getPrimaryTypeDisplayName();

        @RecentlyNullable
        public abstract String getPrimaryTypeDisplayNameLanguageCode();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getPureServiceAreaBusiness();

        @RecentlyNullable
        @x(from = 1.0d, to = Place.RATING_MAX_VALUE)
        public abstract Double getRating();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getReservable();

        @RecentlyNullable
        public abstract String getResourceName();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getRestroom();

        @RecentlyNullable
        public abstract ReviewSummary getReviewSummary();

        @RecentlyNullable
        public abstract List<Review> getReviews();

        @RecentlyNullable
        public abstract List<OpeningHours> getSecondaryOpeningHours();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getServesBeer();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getServesBreakfast();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getServesBrunch();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getServesCocktails();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getServesCoffee();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getServesDessert();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getServesDinner();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getServesLunch();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getServesVegetarianFood();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getServesWine();

        @RecentlyNullable
        public abstract String getShortFormattedAddress();

        @RecentlyNullable
        public abstract List<SubDestination> getSubDestinations();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getTakeout();

        @RecentlyNullable
        @g0(from = 0)
        public abstract Integer getUserRatingCount();

        @RecentlyNullable
        public abstract Integer getUtcOffsetMinutes();

        @RecentlyNullable
        public abstract LatLngBounds getViewport();

        @RecentlyNullable
        public abstract Uri getWebsiteUri();

        @RecentlyNonNull
        public abstract Builder setAccessibilityOptions(@q0 AccessibilityOptions accessibilityOptions);

        @RecentlyNonNull
        public abstract Builder setAddressComponents(@q0 AddressComponents addressComponents);

        @RecentlyNonNull
        public abstract Builder setAdrFormatAddress(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setAllowsDogs(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setAttributions(@q0 List<String> list);

        @RecentlyNonNull
        public abstract Builder setBusinessStatus(@q0 BusinessStatus businessStatus);

        @RecentlyNonNull
        public abstract Builder setConsumerAlert(@q0 ConsumerAlert consumerAlert);

        @RecentlyNonNull
        public abstract Builder setCurbsidePickup(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setCurrentOpeningHours(@q0 OpeningHours openingHours);

        @RecentlyNonNull
        public abstract Builder setCurrentSecondaryOpeningHours(@q0 List<OpeningHours> list);

        @RecentlyNonNull
        public abstract Builder setDelivery(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setDineIn(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setDisplayName(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setDisplayNameLanguageCode(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setEditorialSummary(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setEditorialSummaryLanguageCode(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setEvChargeAmenitySummary(@q0 EvChargeAmenitySummary evChargeAmenitySummary);

        @RecentlyNonNull
        public abstract Builder setEvChargeOptions(@q0 EVChargeOptions eVChargeOptions);

        @RecentlyNonNull
        public abstract Builder setFormattedAddress(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setFuelOptions(@q0 FuelOptions fuelOptions);

        @RecentlyNonNull
        public abstract Builder setGenerativeSummary(@q0 GenerativeSummary generativeSummary);

        @RecentlyNonNull
        public abstract Builder setGoodForChildren(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setGoodForGroups(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setGoodForWatchingSports(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setGoogleMapsUri(@q0 Uri uri);

        @RecentlyNonNull
        public abstract Builder setIconBackgroundColor(@q0 Integer num);

        @RecentlyNonNull
        public abstract Builder setIconMaskUrl(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setId(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setInternationalPhoneNumber(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setLiveMusic(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setLocation(@q0 LatLng latLng);

        @RecentlyNonNull
        public abstract Builder setMenuForChildren(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setNationalPhoneNumber(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setNeighborhoodSummary(@q0 NeighborhoodSummary neighborhoodSummary);

        @RecentlyNonNull
        public abstract Builder setOpeningHours(@q0 OpeningHours openingHours);

        @RecentlyNonNull
        public abstract Builder setOutdoorSeating(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setParkingOptions(@q0 ParkingOptions parkingOptions);

        @RecentlyNonNull
        public abstract Builder setPaymentOptions(@q0 PaymentOptions paymentOptions);

        @RecentlyNonNull
        public abstract Builder setPhotoMetadatas(@q0 List<PhotoMetadata> list);

        @RecentlyNonNull
        public abstract Builder setPlaceTypes(@q0 List<String> list);

        @RecentlyNonNull
        public abstract Builder setPlusCode(@q0 PlusCode plusCode);

        @RecentlyNonNull
        public abstract Builder setPriceLevel(@q0 @g0(from = 0, to = 4) Integer num);

        @RecentlyNonNull
        public abstract Builder setPrimaryType(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setPrimaryTypeDisplayName(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setPrimaryTypeDisplayNameLanguageCode(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setPureServiceAreaBusiness(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setRating(@q0 @x(from = 1.0d, to = Place.RATING_MAX_VALUE) Double d10);

        @RecentlyNonNull
        public abstract Builder setReservable(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setResourceName(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setRestroom(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setReviewSummary(@q0 ReviewSummary reviewSummary);

        @RecentlyNonNull
        public abstract Builder setReviews(@q0 List<Review> list);

        @RecentlyNonNull
        public abstract Builder setSecondaryOpeningHours(@q0 List<OpeningHours> list);

        @RecentlyNonNull
        public abstract Builder setServesBeer(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setServesBreakfast(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setServesBrunch(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setServesCocktails(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setServesCoffee(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setServesDessert(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setServesDinner(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setServesLunch(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setServesVegetarianFood(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setServesWine(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setShortFormattedAddress(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setSubDestinations(@q0 List<SubDestination> list);

        @RecentlyNonNull
        public abstract Builder setTakeout(@RecentlyNonNull BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setUserRatingCount(@q0 @g0(from = 0) Integer num);

        @RecentlyNonNull
        public abstract Builder setUtcOffsetMinutes(@q0 Integer num);

        @RecentlyNonNull
        public abstract Builder setViewport(@q0 LatLngBounds latLngBounds);

        @RecentlyNonNull
        public abstract Builder setWebsiteUri(@q0 Uri uri);

        public abstract Builder zza(@q0 zzga zzgaVar);

        abstract Place zzb();
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    public enum BusinessStatus implements Parcelable {
        OPERATIONAL,
        CLOSED_TEMPORARILY,
        CLOSED_PERMANENTLY;


        @RecentlyNonNull
        public static final Parcelable.Creator<BusinessStatus> CREATOR = new zzfx();

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@RecentlyNonNull Parcel parcel, int i10) {
            parcel.writeString(name());
        }
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    public enum Field implements Parcelable {
        ACCESSIBILITY_OPTIONS,
        ADDRESS_COMPONENTS,
        ADR_FORMAT_ADDRESS,
        ALLOWS_DOGS,
        BUSINESS_STATUS,
        CONSUMER_ALERT,
        CURBSIDE_PICKUP,
        CURRENT_OPENING_HOURS,
        CURRENT_SECONDARY_OPENING_HOURS,
        DELIVERY,
        DINE_IN,
        DISPLAY_NAME,
        EDITORIAL_SUMMARY,
        EV_CHARGE_AMENITY_SUMMARY,
        EV_CHARGE_OPTIONS,
        FORMATTED_ADDRESS,
        FUEL_OPTIONS,
        GENERATIVE_SUMMARY,
        GOOD_FOR_CHILDREN,
        GOOD_FOR_GROUPS,
        GOOD_FOR_WATCHING_SPORTS,
        GOOGLE_MAPS_URI,
        ICON_BACKGROUND_COLOR,
        ICON_MASK_URL,
        ID,
        INTERNATIONAL_PHONE_NUMBER,
        LIVE_MUSIC,
        LOCATION,
        MENU_FOR_CHILDREN,
        NATIONAL_PHONE_NUMBER,
        NEIGHBORHOOD_SUMMARY,
        OPENING_HOURS,
        OUTDOOR_SEATING,
        PARKING_OPTIONS,
        PAYMENT_OPTIONS,
        PHOTO_METADATAS,
        PLUS_CODE,
        PRICE_LEVEL,
        PRIMARY_TYPE,
        PRIMARY_TYPE_DISPLAY_NAME,
        PURE_SERVICE_AREA_BUSINESS,
        RATING,
        RESERVABLE,
        RESOURCE_NAME,
        RESTROOM,
        REVIEWS,
        REVIEW_SUMMARY,
        SECONDARY_OPENING_HOURS,
        SERVES_BEER,
        SERVES_BREAKFAST,
        SERVES_BRUNCH,
        SERVES_COCKTAILS,
        SERVES_COFFEE,
        SERVES_DESSERT,
        SERVES_DINNER,
        SERVES_LUNCH,
        SERVES_VEGETARIAN_FOOD,
        SERVES_WINE,
        SHORT_FORMATTED_ADDRESS,
        SUB_DESTINATIONS,
        TAKEOUT,
        TYPES,
        USER_RATING_COUNT,
        UTC_OFFSET,
        VIEWPORT,
        WEBSITE_URI,
        PRICE_RANGE;


        @RecentlyNonNull
        public static final Parcelable.Creator<Field> CREATOR = new zzfy();

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@RecentlyNonNull Parcel parcel, int i10) {
            parcel.writeString(name());
        }
    }

    @RecentlyNonNull
    public static Builder builder() {
        zzbc zzbcVar = new zzbc();
        BooleanPlaceAttributeValue booleanPlaceAttributeValue = BooleanPlaceAttributeValue.UNKNOWN;
        zzbcVar.setCurbsidePickup(booleanPlaceAttributeValue);
        zzbcVar.setDelivery(booleanPlaceAttributeValue);
        zzbcVar.setDineIn(booleanPlaceAttributeValue);
        zzbcVar.setReservable(booleanPlaceAttributeValue);
        zzbcVar.setServesBeer(booleanPlaceAttributeValue);
        zzbcVar.setServesBreakfast(booleanPlaceAttributeValue);
        zzbcVar.setServesBrunch(booleanPlaceAttributeValue);
        zzbcVar.setServesDinner(booleanPlaceAttributeValue);
        zzbcVar.setServesLunch(booleanPlaceAttributeValue);
        zzbcVar.setServesVegetarianFood(booleanPlaceAttributeValue);
        zzbcVar.setServesWine(booleanPlaceAttributeValue);
        zzbcVar.setTakeout(booleanPlaceAttributeValue);
        zzbcVar.setOutdoorSeating(booleanPlaceAttributeValue);
        zzbcVar.setLiveMusic(booleanPlaceAttributeValue);
        zzbcVar.setMenuForChildren(booleanPlaceAttributeValue);
        zzbcVar.setServesCocktails(booleanPlaceAttributeValue);
        zzbcVar.setServesDessert(booleanPlaceAttributeValue);
        zzbcVar.setServesCoffee(booleanPlaceAttributeValue);
        zzbcVar.setGoodForChildren(booleanPlaceAttributeValue);
        zzbcVar.setAllowsDogs(booleanPlaceAttributeValue);
        zzbcVar.setRestroom(booleanPlaceAttributeValue);
        zzbcVar.setGoodForGroups(booleanPlaceAttributeValue);
        zzbcVar.setGoodForWatchingSports(booleanPlaceAttributeValue);
        zzbcVar.setPureServiceAreaBusiness(booleanPlaceAttributeValue);
        return zzbcVar;
    }

    @RecentlyNullable
    public abstract AccessibilityOptions getAccessibilityOptions();

    @RecentlyNullable
    public abstract AddressComponents getAddressComponents();

    @RecentlyNullable
    public abstract String getAdrFormatAddress();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getAllowsDogs();

    @RecentlyNullable
    public abstract List<String> getAttributions();

    @RecentlyNullable
    public abstract BusinessStatus getBusinessStatus();

    @RecentlyNullable
    public abstract ConsumerAlert getConsumerAlert();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getCurbsidePickup();

    @RecentlyNullable
    public abstract OpeningHours getCurrentOpeningHours();

    @RecentlyNullable
    public abstract List<OpeningHours> getCurrentSecondaryOpeningHours();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getDelivery();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getDineIn();

    @RecentlyNullable
    public abstract String getDisplayName();

    @RecentlyNullable
    public abstract String getDisplayNameLanguageCode();

    @RecentlyNullable
    public abstract String getEditorialSummary();

    @RecentlyNullable
    public abstract String getEditorialSummaryLanguageCode();

    @RecentlyNullable
    public abstract EvChargeAmenitySummary getEvChargeAmenitySummary();

    @RecentlyNullable
    public abstract EVChargeOptions getEvChargeOptions();

    @RecentlyNullable
    public abstract String getFormattedAddress();

    @RecentlyNullable
    public abstract FuelOptions getFuelOptions();

    @RecentlyNullable
    public abstract GenerativeSummary getGenerativeSummary();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getGoodForChildren();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getGoodForGroups();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getGoodForWatchingSports();

    @RecentlyNullable
    public abstract Uri getGoogleMapsUri();

    @RecentlyNullable
    @l
    public abstract Integer getIconBackgroundColor();

    @RecentlyNullable
    public abstract String getIconMaskUrl();

    @RecentlyNullable
    public abstract String getId();

    @RecentlyNullable
    public abstract String getInternationalPhoneNumber();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getLiveMusic();

    @RecentlyNullable
    public abstract LatLng getLocation();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getMenuForChildren();

    @RecentlyNullable
    public abstract String getNationalPhoneNumber();

    @RecentlyNullable
    public abstract NeighborhoodSummary getNeighborhoodSummary();

    @RecentlyNullable
    public abstract OpeningHours getOpeningHours();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getOutdoorSeating();

    @RecentlyNullable
    public abstract ParkingOptions getParkingOptions();

    @RecentlyNullable
    public abstract PaymentOptions getPaymentOptions();

    @RecentlyNullable
    public abstract List<PhotoMetadata> getPhotoMetadatas();

    @RecentlyNullable
    public abstract List<String> getPlaceTypes();

    @RecentlyNullable
    public abstract PlusCode getPlusCode();

    @RecentlyNullable
    @g0(from = 0, to = 4)
    public abstract Integer getPriceLevel();

    @RecentlyNullable
    public abstract String getPrimaryType();

    @RecentlyNullable
    public abstract String getPrimaryTypeDisplayName();

    @RecentlyNullable
    public abstract String getPrimaryTypeDisplayNameLanguageCode();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getPureServiceAreaBusiness();

    @RecentlyNullable
    @x(from = 1.0d, to = RATING_MAX_VALUE)
    public abstract Double getRating();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getReservable();

    @RecentlyNullable
    public abstract String getResourceName();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getRestroom();

    @RecentlyNullable
    public abstract ReviewSummary getReviewSummary();

    @RecentlyNullable
    public abstract List<Review> getReviews();

    @RecentlyNullable
    public abstract List<OpeningHours> getSecondaryOpeningHours();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getServesBeer();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getServesBreakfast();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getServesBrunch();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getServesCocktails();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getServesCoffee();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getServesDessert();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getServesDinner();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getServesLunch();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getServesVegetarianFood();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getServesWine();

    @RecentlyNullable
    public abstract String getShortFormattedAddress();

    @RecentlyNullable
    public abstract List<SubDestination> getSubDestinations();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getTakeout();

    @RecentlyNullable
    @g0(from = 0)
    public abstract Integer getUserRatingCount();

    @RecentlyNullable
    public abstract Integer getUtcOffsetMinutes();

    @RecentlyNullable
    public abstract LatLngBounds getViewport();

    @RecentlyNullable
    public abstract Uri getWebsiteUri();

    @q0
    public abstract zzga zza();
}