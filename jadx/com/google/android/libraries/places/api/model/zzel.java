package com.google.android.libraries.places.api.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.q0;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.libraries.places.api.model.Place;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzel extends zzbd {
    public static final Parcelable.Creator<zzel> CREATOR = new zzek();

    zzel(@q0 String str, @q0 String str2, @q0 String str3, @q0 AddressComponents addressComponents, @q0 List list, @q0 Place.BusinessStatus businessStatus, @q0 ConsumerAlert consumerAlert, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue, @q0 OpeningHours openingHours, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue2, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue3, @q0 String str4, @q0 String str5, @q0 Integer num, @q0 String str6, @q0 String str7, @q0 LatLng latLng, @q0 String str8, @q0 String str9, @q0 String str10, @q0 OpeningHours openingHours2, @q0 String str11, @q0 String str12, @q0 List list2, @q0 List list3, @q0 List list4, @q0 PlusCode plusCode, @q0 Integer num2, @q0 zzga zzgaVar, @q0 String str13, @q0 String str14, @q0 String str15, @q0 Double d10, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue4, @q0 List list5, @q0 List list6, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue5, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue6, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue7, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue8, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue9, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue10, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue11, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue12, @q0 Integer num3, @q0 Integer num4, @q0 LatLngBounds latLngBounds, @q0 Uri uri, @q0 Uri uri2, @q0 AccessibilityOptions accessibilityOptions, @q0 ParkingOptions parkingOptions, @q0 PaymentOptions paymentOptions, @q0 EVChargeOptions eVChargeOptions, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue13, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue14, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue15, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue16, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue17, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue18, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue19, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue20, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue21, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue22, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue23, @q0 List list7, @q0 FuelOptions fuelOptions, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue24, @q0 GenerativeSummary generativeSummary, @q0 EvChargeAmenitySummary evChargeAmenitySummary, @q0 NeighborhoodSummary neighborhoodSummary, @q0 ReviewSummary reviewSummary) {
        super(str, str2, str3, addressComponents, list, businessStatus, consumerAlert, booleanPlaceAttributeValue, openingHours, booleanPlaceAttributeValue2, booleanPlaceAttributeValue3, str4, str5, num, str6, str7, latLng, str8, str9, str10, openingHours2, str11, str12, list2, list3, list4, plusCode, num2, zzgaVar, str13, str14, str15, d10, booleanPlaceAttributeValue4, list5, list6, booleanPlaceAttributeValue5, booleanPlaceAttributeValue6, booleanPlaceAttributeValue7, booleanPlaceAttributeValue8, booleanPlaceAttributeValue9, booleanPlaceAttributeValue10, booleanPlaceAttributeValue11, booleanPlaceAttributeValue12, num3, num4, latLngBounds, uri, uri2, accessibilityOptions, parkingOptions, paymentOptions, eVChargeOptions, booleanPlaceAttributeValue13, booleanPlaceAttributeValue14, booleanPlaceAttributeValue15, booleanPlaceAttributeValue16, booleanPlaceAttributeValue17, booleanPlaceAttributeValue18, booleanPlaceAttributeValue19, booleanPlaceAttributeValue20, booleanPlaceAttributeValue21, booleanPlaceAttributeValue22, booleanPlaceAttributeValue23, list7, fuelOptions, booleanPlaceAttributeValue24, generativeSummary, evChargeAmenitySummary, neighborhoodSummary, reviewSummary);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        if (getFormattedAddress() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(getFormattedAddress());
        }
        if (getShortFormattedAddress() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(getShortFormattedAddress());
        }
        if (getAdrFormatAddress() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(getAdrFormatAddress());
        }
        parcel.writeParcelable(getAddressComponents(), i10);
        parcel.writeList(getAttributions());
        parcel.writeParcelable(getBusinessStatus(), i10);
        parcel.writeParcelable(getConsumerAlert(), i10);
        parcel.writeParcelable(getCurbsidePickup(), i10);
        parcel.writeParcelable(getCurrentOpeningHours(), i10);
        parcel.writeParcelable(getDelivery(), i10);
        parcel.writeParcelable(getDineIn(), i10);
        if (getEditorialSummary() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(getEditorialSummary());
        }
        if (getEditorialSummaryLanguageCode() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(getEditorialSummaryLanguageCode());
        }
        if (getIconBackgroundColor() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeInt(getIconBackgroundColor().intValue());
        }
        if (getIconMaskUrl() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(getIconMaskUrl());
        }
        if (getId() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(getId());
        }
        parcel.writeParcelable(getLocation(), i10);
        if (getDisplayName() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(getDisplayName());
        }
        if (getDisplayNameLanguageCode() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(getDisplayNameLanguageCode());
        }
        if (getResourceName() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(getResourceName());
        }
        parcel.writeParcelable(getOpeningHours(), i10);
        if (getInternationalPhoneNumber() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(getInternationalPhoneNumber());
        }
        if (getNationalPhoneNumber() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(getNationalPhoneNumber());
        }
        parcel.writeList(getPhotoMetadatas());
        parcel.writeList(getReviews());
        parcel.writeList(getPlaceTypes());
        parcel.writeParcelable(getPlusCode(), i10);
        if (getPriceLevel() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeInt(getPriceLevel().intValue());
        }
        parcel.writeParcelable(zza(), i10);
        if (getPrimaryType() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(getPrimaryType());
        }
        if (getPrimaryTypeDisplayName() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(getPrimaryTypeDisplayName());
        }
        if (getPrimaryTypeDisplayNameLanguageCode() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(getPrimaryTypeDisplayNameLanguageCode());
        }
        if (getRating() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeDouble(getRating().doubleValue());
        }
        parcel.writeParcelable(getReservable(), i10);
        parcel.writeList(getSecondaryOpeningHours());
        parcel.writeList(getCurrentSecondaryOpeningHours());
        parcel.writeParcelable(getServesBeer(), i10);
        parcel.writeParcelable(getServesBreakfast(), i10);
        parcel.writeParcelable(getServesBrunch(), i10);
        parcel.writeParcelable(getServesDinner(), i10);
        parcel.writeParcelable(getServesLunch(), i10);
        parcel.writeParcelable(getServesVegetarianFood(), i10);
        parcel.writeParcelable(getServesWine(), i10);
        parcel.writeParcelable(getTakeout(), i10);
        if (getUserRatingCount() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeInt(getUserRatingCount().intValue());
        }
        if (getUtcOffsetMinutes() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeInt(getUtcOffsetMinutes().intValue());
        }
        parcel.writeParcelable(getViewport(), i10);
        parcel.writeParcelable(getWebsiteUri(), i10);
        parcel.writeParcelable(getGoogleMapsUri(), i10);
        parcel.writeParcelable(getAccessibilityOptions(), i10);
        parcel.writeParcelable(getParkingOptions(), i10);
        parcel.writeParcelable(getPaymentOptions(), i10);
        parcel.writeParcelable(getEvChargeOptions(), i10);
        parcel.writeParcelable(getOutdoorSeating(), i10);
        parcel.writeParcelable(getLiveMusic(), i10);
        parcel.writeParcelable(getMenuForChildren(), i10);
        parcel.writeParcelable(getServesCocktails(), i10);
        parcel.writeParcelable(getServesDessert(), i10);
        parcel.writeParcelable(getServesCoffee(), i10);
        parcel.writeParcelable(getGoodForChildren(), i10);
        parcel.writeParcelable(getAllowsDogs(), i10);
        parcel.writeParcelable(getRestroom(), i10);
        parcel.writeParcelable(getGoodForGroups(), i10);
        parcel.writeParcelable(getGoodForWatchingSports(), i10);
        parcel.writeList(getSubDestinations());
        parcel.writeParcelable(getFuelOptions(), i10);
        parcel.writeParcelable(getPureServiceAreaBusiness(), i10);
        parcel.writeParcelable(getGenerativeSummary(), i10);
        parcel.writeParcelable(getEvChargeAmenitySummary(), i10);
        parcel.writeParcelable(getNeighborhoodSummary(), i10);
        parcel.writeParcelable(getReviewSummary(), i10);
    }
}