package com.google.android.libraries.places.widget.internal.placedetails;

import android.content.Context;
import android.net.Uri;
import com.google.android.libraries.places.api.model.AccessibilityOptions;
import com.google.android.libraries.places.api.model.EVChargeOptions;
import com.google.android.libraries.places.api.model.FuelOptions;
import com.google.android.libraries.places.api.model.FuelPrice;
import com.google.android.libraries.places.api.model.ParkingOptions;
import com.google.android.libraries.places.api.model.PaymentOptions;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.PlusCode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcj {
    public static final boolean zza(@l Place place) {
        Intrinsics.p(place, "<this>");
        Place.BooleanPlaceAttributeValue dineIn = place.getDineIn();
        Intrinsics.o(dineIn, "getDineIn(...)");
        if (zzm(dineIn)) {
            return true;
        }
        Place.BooleanPlaceAttributeValue outdoorSeating = place.getOutdoorSeating();
        Intrinsics.o(outdoorSeating, "getOutdoorSeating(...)");
        if (zzm(outdoorSeating)) {
            return true;
        }
        Place.BooleanPlaceAttributeValue reservable = place.getReservable();
        Intrinsics.o(reservable, "getReservable(...)");
        if (zzm(reservable)) {
            return true;
        }
        Place.BooleanPlaceAttributeValue takeout = place.getTakeout();
        Intrinsics.o(takeout, "getTakeout(...)");
        if (zzm(takeout)) {
            return true;
        }
        Place.BooleanPlaceAttributeValue delivery = place.getDelivery();
        Intrinsics.o(delivery, "getDelivery(...)");
        if (zzm(delivery)) {
            return true;
        }
        Place.BooleanPlaceAttributeValue curbsidePickup = place.getCurbsidePickup();
        Intrinsics.o(curbsidePickup, "getCurbsidePickup(...)");
        return zzm(curbsidePickup);
    }

    public static final boolean zzb(@l Place place) {
        Intrinsics.p(place, "<this>");
        Place.BooleanPlaceAttributeValue servesBreakfast = place.getServesBreakfast();
        Intrinsics.o(servesBreakfast, "getServesBreakfast(...)");
        if (zzm(servesBreakfast)) {
            return true;
        }
        Place.BooleanPlaceAttributeValue servesLunch = place.getServesLunch();
        Intrinsics.o(servesLunch, "getServesLunch(...)");
        if (zzm(servesLunch)) {
            return true;
        }
        Place.BooleanPlaceAttributeValue servesBrunch = place.getServesBrunch();
        Intrinsics.o(servesBrunch, "getServesBrunch(...)");
        if (zzm(servesBrunch)) {
            return true;
        }
        Place.BooleanPlaceAttributeValue servesDinner = place.getServesDinner();
        Intrinsics.o(servesDinner, "getServesDinner(...)");
        if (zzm(servesDinner)) {
            return true;
        }
        Place.BooleanPlaceAttributeValue servesDessert = place.getServesDessert();
        Intrinsics.o(servesDessert, "getServesDessert(...)");
        return zzm(servesDessert);
    }

    public static final boolean zzc(@l Place place) {
        Intrinsics.p(place, "<this>");
        AccessibilityOptions accessibilityOptions = place.getAccessibilityOptions();
        if (accessibilityOptions == null) {
            return false;
        }
        Place.BooleanPlaceAttributeValue wheelchairAccessibleEntrance = accessibilityOptions.getWheelchairAccessibleEntrance();
        Intrinsics.o(wheelchairAccessibleEntrance, "getWheelchairAccessibleEntrance(...)");
        if (!zzm(wheelchairAccessibleEntrance)) {
            Place.BooleanPlaceAttributeValue wheelchairAccessibleParking = accessibilityOptions.getWheelchairAccessibleParking();
            Intrinsics.o(wheelchairAccessibleParking, "getWheelchairAccessibleParking(...)");
            if (!zzm(wheelchairAccessibleParking)) {
                Place.BooleanPlaceAttributeValue wheelchairAccessibleSeating = accessibilityOptions.getWheelchairAccessibleSeating();
                Intrinsics.o(wheelchairAccessibleSeating, "getWheelchairAccessibleSeating(...)");
                if (!zzm(wheelchairAccessibleSeating)) {
                    Place.BooleanPlaceAttributeValue wheelchairAccessibleRestroom = accessibilityOptions.getWheelchairAccessibleRestroom();
                    Intrinsics.o(wheelchairAccessibleRestroom, "getWheelchairAccessibleRestroom(...)");
                    return zzm(wheelchairAccessibleRestroom);
                }
            }
        }
        return true;
    }

    public static final boolean zzd(@l Place place) {
        Intrinsics.p(place, "<this>");
        Place.BooleanPlaceAttributeValue servesBeer = place.getServesBeer();
        Intrinsics.o(servesBeer, "getServesBeer(...)");
        if (zzm(servesBeer)) {
            return true;
        }
        Place.BooleanPlaceAttributeValue servesWine = place.getServesWine();
        Intrinsics.o(servesWine, "getServesWine(...)");
        if (zzm(servesWine)) {
            return true;
        }
        Place.BooleanPlaceAttributeValue servesCoffee = place.getServesCoffee();
        Intrinsics.o(servesCoffee, "getServesCoffee(...)");
        if (zzm(servesCoffee)) {
            return true;
        }
        Place.BooleanPlaceAttributeValue servesCocktails = place.getServesCocktails();
        Intrinsics.o(servesCocktails, "getServesCocktails(...)");
        if (zzm(servesCocktails)) {
            return true;
        }
        Place.BooleanPlaceAttributeValue servesVegetarianFood = place.getServesVegetarianFood();
        Intrinsics.o(servesVegetarianFood, "getServesVegetarianFood(...)");
        return zzm(servesVegetarianFood);
    }

    public static final boolean zze(@l Place place) {
        Intrinsics.p(place, "<this>");
        Place.BooleanPlaceAttributeValue restroom = place.getRestroom();
        Intrinsics.o(restroom, "getRestroom(...)");
        return zzm(restroom);
    }

    public static final boolean zzf(@l Place place) {
        Intrinsics.p(place, "<this>");
        Place.BooleanPlaceAttributeValue goodForGroups = place.getGoodForGroups();
        Intrinsics.o(goodForGroups, "getGoodForGroups(...)");
        if (zzm(goodForGroups)) {
            return true;
        }
        Place.BooleanPlaceAttributeValue goodForWatchingSports = place.getGoodForWatchingSports();
        Intrinsics.o(goodForWatchingSports, "getGoodForWatchingSports(...)");
        if (zzm(goodForWatchingSports)) {
            return true;
        }
        Place.BooleanPlaceAttributeValue liveMusic = place.getLiveMusic();
        Intrinsics.o(liveMusic, "getLiveMusic(...)");
        return zzm(liveMusic);
    }

    public static final boolean zzg(@l Place place) {
        Intrinsics.p(place, "<this>");
        PaymentOptions paymentOptions = place.getPaymentOptions();
        if (paymentOptions == null) {
            return false;
        }
        Place.BooleanPlaceAttributeValue acceptsCreditCards = paymentOptions.getAcceptsCreditCards();
        Intrinsics.o(acceptsCreditCards, "getAcceptsCreditCards(...)");
        if (!zzm(acceptsCreditCards)) {
            Place.BooleanPlaceAttributeValue acceptsCashOnly = paymentOptions.getAcceptsCashOnly();
            Intrinsics.o(acceptsCashOnly, "getAcceptsCashOnly(...)");
            if (!zzm(acceptsCashOnly)) {
                Place.BooleanPlaceAttributeValue acceptsDebitCards = paymentOptions.getAcceptsDebitCards();
                Intrinsics.o(acceptsDebitCards, "getAcceptsDebitCards(...)");
                if (!zzm(acceptsDebitCards)) {
                    Place.BooleanPlaceAttributeValue acceptsNfc = paymentOptions.getAcceptsNfc();
                    Intrinsics.o(acceptsNfc, "getAcceptsNfc(...)");
                    return zzm(acceptsNfc);
                }
            }
        }
        return true;
    }

    public static final boolean zzh(@l Place place) {
        Intrinsics.p(place, "<this>");
        Place.BooleanPlaceAttributeValue goodForChildren = place.getGoodForChildren();
        Intrinsics.o(goodForChildren, "getGoodForChildren(...)");
        if (zzm(goodForChildren)) {
            return true;
        }
        Place.BooleanPlaceAttributeValue menuForChildren = place.getMenuForChildren();
        Intrinsics.o(menuForChildren, "getMenuForChildren(...)");
        return zzm(menuForChildren);
    }

    public static final boolean zzi(@l Place place) {
        Intrinsics.p(place, "<this>");
        Place.BooleanPlaceAttributeValue allowsDogs = place.getAllowsDogs();
        Intrinsics.o(allowsDogs, "getAllowsDogs(...)");
        return zzm(allowsDogs);
    }

    public static final boolean zzj(@l Place place) {
        Intrinsics.p(place, "<this>");
        ParkingOptions parkingOptions = place.getParkingOptions();
        if (parkingOptions == null) {
            return false;
        }
        Place.BooleanPlaceAttributeValue freeParkingLot = parkingOptions.getFreeParkingLot();
        Intrinsics.o(freeParkingLot, "getFreeParkingLot(...)");
        if (!zzm(freeParkingLot)) {
            Place.BooleanPlaceAttributeValue paidParkingLot = parkingOptions.getPaidParkingLot();
            Intrinsics.o(paidParkingLot, "getPaidParkingLot(...)");
            if (!zzm(paidParkingLot)) {
                Place.BooleanPlaceAttributeValue freeStreetParking = parkingOptions.getFreeStreetParking();
                Intrinsics.o(freeStreetParking, "getFreeStreetParking(...)");
                if (!zzm(freeStreetParking)) {
                    Place.BooleanPlaceAttributeValue paidStreetParking = parkingOptions.getPaidStreetParking();
                    Intrinsics.o(paidStreetParking, "getPaidStreetParking(...)");
                    if (!zzm(paidStreetParking)) {
                        Place.BooleanPlaceAttributeValue valetParking = parkingOptions.getValetParking();
                        Intrinsics.o(valetParking, "getValetParking(...)");
                        if (!zzm(valetParking)) {
                            Place.BooleanPlaceAttributeValue freeGarageParking = parkingOptions.getFreeGarageParking();
                            Intrinsics.o(freeGarageParking, "getFreeGarageParking(...)");
                            if (!zzm(freeGarageParking)) {
                                Place.BooleanPlaceAttributeValue paidGarageParking = parkingOptions.getPaidGarageParking();
                                Intrinsics.o(paidGarageParking, "getPaidGarageParking(...)");
                                return zzm(paidGarageParking);
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    public static final boolean zzk(@l Place place, @l Context context, boolean z10) {
        ArrayList arrayList;
        String formattedAddress;
        String internationalPhoneNumber;
        String strZzc;
        List fuelPrices;
        Intrinsics.p(place, "<this>");
        Intrinsics.p(context, "context");
        EVChargeOptions evChargeOptions = place.getEvChargeOptions();
        List connectorAggregations = evChargeOptions != null ? evChargeOptions.getConnectorAggregations() : null;
        boolean z11 = (connectorAggregations == null || connectorAggregations.isEmpty()) ? false : true;
        FuelOptions fuelOptions = place.getFuelOptions();
        if (fuelOptions == null || (fuelPrices = fuelOptions.getFuelPrices()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : fuelPrices) {
                FuelPrice.FuelType type = ((FuelPrice) obj).getType();
                Intrinsics.o(type, "getType(...)");
                if (zzz.zza(type)) {
                    arrayList.add(obj);
                }
            }
        }
        boolean z12 = (arrayList == null || arrayList.isEmpty()) ? false : true;
        boolean z13 = (!z10 || (strZzc = zzag.zzc(place, context)) == null || StringsKt.O3(strZzc)) ? false : true;
        if (!z11 && !z12 && (((formattedAddress = place.getFormattedAddress()) == null || StringsKt.O3(formattedAddress)) && !z13 && (((internationalPhoneNumber = place.getInternationalPhoneNumber()) == null || StringsKt.O3(internationalPhoneNumber)) && zzl(place.getWebsiteUri())))) {
            PlusCode plusCode = place.getPlusCode();
            String compoundCode = plusCode != null ? plusCode.getCompoundCode() : null;
            if ((compoundCode == null || StringsKt.O3(compoundCode)) && place.getConsumerAlert() == null) {
                return false;
            }
        }
        return true;
    }

    private static final boolean zzl(Uri uri) {
        if (uri == null) {
            return true;
        }
        String string = uri.toString();
        Intrinsics.o(string, "toString(...)");
        return StringsKt.O3(string);
    }

    private static final boolean zzm(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        return booleanPlaceAttributeValue == Place.BooleanPlaceAttributeValue.TRUE;
    }
}