package com.google.android.libraries.places.widget.internal.placedetails;

import android.content.Context;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.AccessibilityOptions;
import com.google.android.libraries.places.api.model.ParkingOptions;
import com.google.android.libraries.places.api.model.PaymentOptions;
import com.google.android.libraries.places.api.model.Place;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzm {
    @l
    public static final List zza(@l Place place, @l Context context) {
        Intrinsics.p(place, "<this>");
        Intrinsics.p(context, "context");
        ArrayList arrayList = new ArrayList();
        if (zzcj.zza(place)) {
            String string = context.getString(R.string.place_details_about_service_options);
            Intrinsics.o(string, "getString(...)");
            arrayList.add(new zzh(string));
            Place.BooleanPlaceAttributeValue dineIn = place.getDineIn();
            Intrinsics.o(dineIn, "getDineIn(...)");
            if (zzb(dineIn)) {
                String string2 = context.getString(R.string.place_details_dine_in_service_option);
                Intrinsics.o(string2, "getString(...)");
                arrayList.add(new zzg(string2));
            }
            Place.BooleanPlaceAttributeValue outdoorSeating = place.getOutdoorSeating();
            Intrinsics.o(outdoorSeating, "getOutdoorSeating(...)");
            if (zzb(outdoorSeating)) {
                String string3 = context.getString(R.string.place_details_outdoor_seating_service_option);
                Intrinsics.o(string3, "getString(...)");
                arrayList.add(new zzg(string3));
            }
            Place.BooleanPlaceAttributeValue reservable = place.getReservable();
            Intrinsics.o(reservable, "getReservable(...)");
            if (zzb(reservable)) {
                String string4 = context.getString(R.string.place_details_takes_reservations_service_option);
                Intrinsics.o(string4, "getString(...)");
                arrayList.add(new zzg(string4));
            }
            Place.BooleanPlaceAttributeValue takeout = place.getTakeout();
            Intrinsics.o(takeout, "getTakeout(...)");
            if (zzb(takeout)) {
                String string5 = context.getString(R.string.place_details_takeout_service_option);
                Intrinsics.o(string5, "getString(...)");
                arrayList.add(new zzg(string5));
            }
            Place.BooleanPlaceAttributeValue delivery = place.getDelivery();
            Intrinsics.o(delivery, "getDelivery(...)");
            if (zzb(delivery)) {
                String string6 = context.getString(R.string.place_details_delivery_service_option);
                Intrinsics.o(string6, "getString(...)");
                arrayList.add(new zzg(string6));
            }
            Place.BooleanPlaceAttributeValue curbsidePickup = place.getCurbsidePickup();
            Intrinsics.o(curbsidePickup, "getCurbsidePickup(...)");
            if (zzb(curbsidePickup)) {
                String string7 = context.getString(R.string.place_details_curbside_pickup_service_option);
                Intrinsics.o(string7, "getString(...)");
                arrayList.add(new zzg(string7));
            }
        }
        if (zzcj.zzb(place)) {
            String string8 = context.getString(R.string.place_details_about_popular_for);
            Intrinsics.o(string8, "getString(...)");
            arrayList.add(new zzh(string8));
            Place.BooleanPlaceAttributeValue servesBreakfast = place.getServesBreakfast();
            Intrinsics.o(servesBreakfast, "getServesBreakfast(...)");
            if (zzb(servesBreakfast)) {
                String string9 = context.getString(R.string.place_details_popular_for_breakfast);
                Intrinsics.o(string9, "getString(...)");
                arrayList.add(new zzg(string9));
            }
            Place.BooleanPlaceAttributeValue servesLunch = place.getServesLunch();
            Intrinsics.o(servesLunch, "getServesLunch(...)");
            if (zzb(servesLunch)) {
                String string10 = context.getString(R.string.place_details_popular_for_lunch);
                Intrinsics.o(string10, "getString(...)");
                arrayList.add(new zzg(string10));
            }
            Place.BooleanPlaceAttributeValue servesBrunch = place.getServesBrunch();
            Intrinsics.o(servesBrunch, "getServesBrunch(...)");
            if (zzb(servesBrunch)) {
                String string11 = context.getString(R.string.place_details_popular_for_brunch);
                Intrinsics.o(string11, "getString(...)");
                arrayList.add(new zzg(string11));
            }
            Place.BooleanPlaceAttributeValue servesDinner = place.getServesDinner();
            Intrinsics.o(servesDinner, "getServesDinner(...)");
            if (zzb(servesDinner)) {
                String string12 = context.getString(R.string.place_details_popular_for_dinner);
                Intrinsics.o(string12, "getString(...)");
                arrayList.add(new zzg(string12));
            }
            Place.BooleanPlaceAttributeValue servesDessert = place.getServesDessert();
            Intrinsics.o(servesDessert, "getServesDessert(...)");
            if (zzb(servesDessert)) {
                String string13 = context.getString(R.string.place_details_popular_for_dessert);
                Intrinsics.o(string13, "getString(...)");
                arrayList.add(new zzg(string13));
            }
        }
        AccessibilityOptions accessibilityOptions = place.getAccessibilityOptions();
        if (zzcj.zzc(place) && accessibilityOptions != null) {
            String string14 = context.getString(R.string.place_details_about_accessibility);
            Intrinsics.o(string14, "getString(...)");
            arrayList.add(new zzh(string14));
            Place.BooleanPlaceAttributeValue wheelchairAccessibleEntrance = accessibilityOptions.getWheelchairAccessibleEntrance();
            Intrinsics.o(wheelchairAccessibleEntrance, "getWheelchairAccessibleEntrance(...)");
            if (zzb(wheelchairAccessibleEntrance)) {
                String string15 = context.getString(R.string.place_details_accessibility_entrance);
                Intrinsics.o(string15, "getString(...)");
                arrayList.add(new zzg(string15));
            }
            Place.BooleanPlaceAttributeValue wheelchairAccessibleParking = accessibilityOptions.getWheelchairAccessibleParking();
            Intrinsics.o(wheelchairAccessibleParking, "getWheelchairAccessibleParking(...)");
            if (zzb(wheelchairAccessibleParking)) {
                String string16 = context.getString(R.string.place_details_accessibility_parking_lot);
                Intrinsics.o(string16, "getString(...)");
                arrayList.add(new zzg(string16));
            }
            Place.BooleanPlaceAttributeValue wheelchairAccessibleSeating = accessibilityOptions.getWheelchairAccessibleSeating();
            Intrinsics.o(wheelchairAccessibleSeating, "getWheelchairAccessibleSeating(...)");
            if (zzb(wheelchairAccessibleSeating)) {
                String string17 = context.getString(R.string.place_details_accessibility_seating);
                Intrinsics.o(string17, "getString(...)");
                arrayList.add(new zzg(string17));
            }
            Place.BooleanPlaceAttributeValue wheelchairAccessibleRestroom = accessibilityOptions.getWheelchairAccessibleRestroom();
            Intrinsics.o(wheelchairAccessibleRestroom, "getWheelchairAccessibleRestroom(...)");
            if (zzb(wheelchairAccessibleRestroom)) {
                String string18 = context.getString(R.string.place_details_accessibility_restroom);
                Intrinsics.o(string18, "getString(...)");
                arrayList.add(new zzg(string18));
            }
        }
        if (zzcj.zzd(place)) {
            String string19 = context.getString(R.string.place_details_about_offerings);
            Intrinsics.o(string19, "getString(...)");
            arrayList.add(new zzh(string19));
            Place.BooleanPlaceAttributeValue servesBeer = place.getServesBeer();
            Intrinsics.o(servesBeer, "getServesBeer(...)");
            if (zzb(servesBeer)) {
                String string20 = context.getString(R.string.place_details_offerings_beer);
                Intrinsics.o(string20, "getString(...)");
                arrayList.add(new zzg(string20));
            }
            Place.BooleanPlaceAttributeValue servesWine = place.getServesWine();
            Intrinsics.o(servesWine, "getServesWine(...)");
            if (zzb(servesWine)) {
                String string21 = context.getString(R.string.place_details_offerings_wine);
                Intrinsics.o(string21, "getString(...)");
                arrayList.add(new zzg(string21));
            }
            Place.BooleanPlaceAttributeValue servesCoffee = place.getServesCoffee();
            Intrinsics.o(servesCoffee, "getServesCoffee(...)");
            if (zzb(servesCoffee)) {
                String string22 = context.getString(R.string.place_details_offerings_coffee);
                Intrinsics.o(string22, "getString(...)");
                arrayList.add(new zzg(string22));
            }
            Place.BooleanPlaceAttributeValue servesCocktails = place.getServesCocktails();
            Intrinsics.o(servesCocktails, "getServesCocktails(...)");
            if (zzb(servesCocktails)) {
                String string23 = context.getString(R.string.place_details_offerings_cocktails);
                Intrinsics.o(string23, "getString(...)");
                arrayList.add(new zzg(string23));
            }
            Place.BooleanPlaceAttributeValue servesVegetarianFood = place.getServesVegetarianFood();
            Intrinsics.o(servesVegetarianFood, "getServesVegetarianFood(...)");
            if (zzb(servesVegetarianFood)) {
                String string24 = context.getString(R.string.place_details_offerings_vegetarian_options);
                Intrinsics.o(string24, "getString(...)");
                arrayList.add(new zzg(string24));
            }
        }
        if (zzcj.zze(place)) {
            String string25 = context.getString(R.string.place_details_about_amenities);
            Intrinsics.o(string25, "getString(...)");
            arrayList.add(new zzh(string25));
            Place.BooleanPlaceAttributeValue restroom = place.getRestroom();
            Intrinsics.o(restroom, "getRestroom(...)");
            if (zzb(restroom)) {
                String string26 = context.getString(R.string.place_details_amenities_restroom);
                Intrinsics.o(string26, "getString(...)");
                arrayList.add(new zzg(string26));
            }
        }
        if (zzcj.zzf(place)) {
            String string27 = context.getString(R.string.place_details_about_known_for);
            Intrinsics.o(string27, "getString(...)");
            arrayList.add(new zzh(string27));
            Place.BooleanPlaceAttributeValue goodForGroups = place.getGoodForGroups();
            Intrinsics.o(goodForGroups, "getGoodForGroups(...)");
            if (zzb(goodForGroups)) {
                String string28 = context.getString(R.string.place_details_known_for_groups);
                Intrinsics.o(string28, "getString(...)");
                arrayList.add(new zzg(string28));
            }
            Place.BooleanPlaceAttributeValue goodForWatchingSports = place.getGoodForWatchingSports();
            Intrinsics.o(goodForWatchingSports, "getGoodForWatchingSports(...)");
            if (zzb(goodForWatchingSports)) {
                String string29 = context.getString(R.string.place_details_known_for_sports);
                Intrinsics.o(string29, "getString(...)");
                arrayList.add(new zzg(string29));
            }
            Place.BooleanPlaceAttributeValue liveMusic = place.getLiveMusic();
            Intrinsics.o(liveMusic, "getLiveMusic(...)");
            if (zzb(liveMusic)) {
                String string30 = context.getString(R.string.place_details_known_for_live_music);
                Intrinsics.o(string30, "getString(...)");
                arrayList.add(new zzg(string30));
            }
        }
        PaymentOptions paymentOptions = place.getPaymentOptions();
        if (zzcj.zzg(place) && paymentOptions != null) {
            String string31 = context.getString(R.string.place_details_about_payments);
            Intrinsics.o(string31, "getString(...)");
            arrayList.add(new zzh(string31));
            Place.BooleanPlaceAttributeValue acceptsCreditCards = paymentOptions.getAcceptsCreditCards();
            Intrinsics.o(acceptsCreditCards, "getAcceptsCreditCards(...)");
            if (zzb(acceptsCreditCards)) {
                String string32 = context.getString(R.string.place_details_payments_credit_cards);
                Intrinsics.o(string32, "getString(...)");
                arrayList.add(new zzg(string32));
            }
            Place.BooleanPlaceAttributeValue acceptsDebitCards = paymentOptions.getAcceptsDebitCards();
            Intrinsics.o(acceptsDebitCards, "getAcceptsDebitCards(...)");
            if (zzb(acceptsDebitCards)) {
                String string33 = context.getString(R.string.place_details_payments_debit_cards);
                Intrinsics.o(string33, "getString(...)");
                arrayList.add(new zzg(string33));
            }
            Place.BooleanPlaceAttributeValue acceptsNfc = paymentOptions.getAcceptsNfc();
            Intrinsics.o(acceptsNfc, "getAcceptsNfc(...)");
            if (zzb(acceptsNfc)) {
                String string34 = context.getString(R.string.place_details_payments_nfc);
                Intrinsics.o(string34, "getString(...)");
                arrayList.add(new zzg(string34));
            }
            Place.BooleanPlaceAttributeValue acceptsCashOnly = paymentOptions.getAcceptsCashOnly();
            Intrinsics.o(acceptsCashOnly, "getAcceptsCashOnly(...)");
            if (zzb(acceptsCashOnly)) {
                String string35 = context.getString(R.string.place_details_payments_cash_only);
                Intrinsics.o(string35, "getString(...)");
                arrayList.add(new zzg(string35));
            }
        }
        if (zzcj.zzh(place)) {
            String string36 = context.getString(R.string.place_details_about_children);
            Intrinsics.o(string36, "getString(...)");
            arrayList.add(new zzh(string36));
            Place.BooleanPlaceAttributeValue goodForChildren = place.getGoodForChildren();
            Intrinsics.o(goodForChildren, "getGoodForChildren(...)");
            if (zzb(goodForChildren)) {
                String string37 = context.getString(R.string.place_details_children_good_for_kids);
                Intrinsics.o(string37, "getString(...)");
                arrayList.add(new zzg(string37));
            }
            Place.BooleanPlaceAttributeValue menuForChildren = place.getMenuForChildren();
            Intrinsics.o(menuForChildren, "getMenuForChildren(...)");
            if (zzb(menuForChildren)) {
                String string38 = context.getString(R.string.place_details_children_kids_menu);
                Intrinsics.o(string38, "getString(...)");
                arrayList.add(new zzg(string38));
            }
        }
        if (zzcj.zzi(place)) {
            String string39 = context.getString(R.string.place_details_about_pets);
            Intrinsics.o(string39, "getString(...)");
            arrayList.add(new zzh(string39));
            Place.BooleanPlaceAttributeValue allowsDogs = place.getAllowsDogs();
            Intrinsics.o(allowsDogs, "getAllowsDogs(...)");
            if (zzb(allowsDogs)) {
                String string40 = context.getString(R.string.place_details_pets_dogs);
                Intrinsics.o(string40, "getString(...)");
                arrayList.add(new zzg(string40));
            }
        }
        ParkingOptions parkingOptions = place.getParkingOptions();
        if (zzcj.zzj(place) && parkingOptions != null) {
            String string41 = context.getString(R.string.place_details_about_parking);
            Intrinsics.o(string41, "getString(...)");
            arrayList.add(new zzh(string41));
            Place.BooleanPlaceAttributeValue freeParkingLot = parkingOptions.getFreeParkingLot();
            Intrinsics.o(freeParkingLot, "getFreeParkingLot(...)");
            if (zzb(freeParkingLot)) {
                String string42 = context.getString(R.string.place_details_parking_free_parking_lot);
                Intrinsics.o(string42, "getString(...)");
                arrayList.add(new zzg(string42));
            }
            Place.BooleanPlaceAttributeValue paidParkingLot = parkingOptions.getPaidParkingLot();
            Intrinsics.o(paidParkingLot, "getPaidParkingLot(...)");
            if (zzb(paidParkingLot)) {
                String string43 = context.getString(R.string.place_details_parking_paid_parking_lot);
                Intrinsics.o(string43, "getString(...)");
                arrayList.add(new zzg(string43));
            }
            Place.BooleanPlaceAttributeValue freeStreetParking = parkingOptions.getFreeStreetParking();
            Intrinsics.o(freeStreetParking, "getFreeStreetParking(...)");
            if (zzb(freeStreetParking)) {
                String string44 = context.getString(R.string.place_details_parking_free_street_parking);
                Intrinsics.o(string44, "getString(...)");
                arrayList.add(new zzg(string44));
            }
            Place.BooleanPlaceAttributeValue paidStreetParking = parkingOptions.getPaidStreetParking();
            Intrinsics.o(paidStreetParking, "getPaidStreetParking(...)");
            if (zzb(paidStreetParking)) {
                String string45 = context.getString(R.string.place_details_parking_paid_street_parking);
                Intrinsics.o(string45, "getString(...)");
                arrayList.add(new zzg(string45));
            }
            Place.BooleanPlaceAttributeValue valetParking = parkingOptions.getValetParking();
            Intrinsics.o(valetParking, "getValetParking(...)");
            if (zzb(valetParking)) {
                String string46 = context.getString(R.string.place_details_parking_valet);
                Intrinsics.o(string46, "getString(...)");
                arrayList.add(new zzg(string46));
            }
            Place.BooleanPlaceAttributeValue freeGarageParking = parkingOptions.getFreeGarageParking();
            Intrinsics.o(freeGarageParking, "getFreeGarageParking(...)");
            if (zzb(freeGarageParking)) {
                String string47 = context.getString(R.string.place_details_parking_free_garage_parking);
                Intrinsics.o(string47, "getString(...)");
                arrayList.add(new zzg(string47));
            }
            Place.BooleanPlaceAttributeValue paidGarageParking = parkingOptions.getPaidGarageParking();
            Intrinsics.o(paidGarageParking, "getPaidGarageParking(...)");
            if (zzb(paidGarageParking)) {
                String string48 = context.getString(R.string.place_details_parking_paid_garage_parking);
                Intrinsics.o(string48, "getString(...)");
                arrayList.add(new zzg(string48));
            }
        }
        return arrayList;
    }

    private static final boolean zzb(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue) {
        return booleanPlaceAttributeValue == Place.BooleanPlaceAttributeValue.TRUE;
    }
}