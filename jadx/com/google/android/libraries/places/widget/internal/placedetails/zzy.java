package com.google.android.libraries.places.widget.internal.placedetails;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.FuelPrice;
import java.time.Instant;
import java.util.Arrays;
import java.util.Currency;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzy extends RecyclerView.h {

    @l
    private final List zza;

    @m
    private final Instant zzb;

    public zzy(@l List items, @m Instant instant) {
        Intrinsics.p(items, "items");
        this.zza = items;
        this.zzb = instant;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final int getItemCount() {
        return this.zza.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.e0 e0Var, int i10) {
        String string;
        String string2;
        zzx viewHolder = (zzx) e0Var;
        Intrinsics.p(viewHolder, "viewHolder");
        FuelPrice fuelPrice = (FuelPrice) this.zza.get(i10);
        Context context = viewHolder.itemView.getContext();
        TextView textViewZza = viewHolder.zza();
        FuelPrice.FuelType type = fuelPrice.getType();
        Intrinsics.o(type, "getType(...)");
        Intrinsics.m(context);
        FuelPrice.FuelType fuelType = FuelPrice.FuelType.FUEL_TYPE_UNSPECIFIED;
        int iOrdinal = type.ordinal();
        if (iOrdinal == 1) {
            string = context.getString(R.string.fuel_type_diesel);
            Intrinsics.o(string, "getString(...)");
        } else if (iOrdinal == 2) {
            string = context.getString(R.string.fuel_type_regular);
            Intrinsics.o(string, "getString(...)");
        } else if (iOrdinal == 3) {
            string = context.getString(R.string.fuel_type_midgrade);
            Intrinsics.o(string, "getString(...)");
        } else if (iOrdinal != 4) {
            string = "";
        } else {
            string = context.getString(R.string.fuel_type_premium);
            Intrinsics.o(string, "getString(...)");
        }
        textViewZza.setText(string);
        TextView textViewZzb = viewHolder.zzb();
        Instant instant = this.zzb;
        Locale locale = Locale.getDefault();
        Intrinsics.o(locale, "getDefault(...)");
        Currency currency = Currency.getInstance(fuelPrice.getPrice().getCurrencyCode());
        Intrinsics.o(currency, "getInstance(...)");
        String symbol = currency.getSymbol(locale);
        Intrinsics.o(symbol, "getSymbol(...)");
        double dLongValue = fuelPrice.getPrice().getUnits().longValue();
        double dIntValue = fuelPrice.getPrice().getNanos().intValue();
        StringCompanionObject stringCompanionObject = StringCompanionObject.f108349a;
        String str = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf((dIntValue / 1.0E9d) + dLongValue)}, 1));
        if (zzz.zzb(fuelPrice, instant)) {
            string2 = context.getString(R.string.stale_fuel_price, symbol, str);
            Intrinsics.m(string2);
        } else {
            string2 = context.getString(R.string.fuel_price, symbol, str);
            Intrinsics.m(string2);
        }
        textViewZzb.setText(string2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final /* bridge */ /* synthetic */ RecyclerView.e0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        Intrinsics.p(viewGroup, "viewGroup");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.fuel_option_item, viewGroup, false);
        Intrinsics.m(viewInflate);
        return new zzx(viewInflate);
    }
}