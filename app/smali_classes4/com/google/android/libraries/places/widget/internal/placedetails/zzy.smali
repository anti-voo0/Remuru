.class public final Lcom/google/android/libraries/places/widget/internal/placedetails/zzy;
.super Landroidx/recyclerview/widget/RecyclerView$h;
.source "com.google.android.libraries.places:places@@5.0.0"


# instance fields
.field private final zza:Ljava/util/List;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzb:Ljava/time/Instant;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/time/Instant;)V
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/time/Instant;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "items"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$h;-><init>()V

    .line 9
    iput-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzy;->zza:Ljava/util/List;

    .line 11
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzy;->zzb:Ljava/time/Instant;

    .line 13
    return-void
.end method


# virtual methods
.method public final getItemCount()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzy;->zza:Ljava/util/List;

    .line 3
    check-cast v0, Ljava/util/Collection;

    .line 5
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final bridge synthetic onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$e0;I)V
    .locals 11

    .prologue
    .line 1
    check-cast p1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzx;

    .line 3
    const-string v0, "viewHolder"

    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzy;->zza:Ljava/util/List;

    .line 10
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    move-result-object p2

    .line 14
    check-cast p2, Lcom/google/android/libraries/places/api/model/FuelPrice;

    .line 16
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 18
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzx;->zza()Landroid/widget/TextView;

    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/FuelPrice;->getType()Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 29
    move-result-object v2

    .line 30
    const-string v3, "getType(...)"

    .line 32
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 38
    sget-object v3, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->FUEL_TYPE_UNSPECIFIED:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 40
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 43
    move-result v2

    .line 44
    const/4 v3, 0x1

    .line 45
    const-string v4, "getString(...)"

    .line 47
    if-eq v2, v3, :cond_3

    .line 49
    const/4 v5, 0x2

    .line 50
    if-eq v2, v5, :cond_2

    .line 52
    const/4 v5, 0x3

    .line 53
    if-eq v2, v5, :cond_1

    .line 55
    const/4 v5, 0x4

    .line 56
    if-eq v2, v5, :cond_0

    .line 58
    const-string v2, ""

    .line 60
    goto :goto_0

    .line 61
    :cond_0
    sget v2, Lcom/google/android/libraries/places/R$string;->fuel_type_premium:I

    .line 63
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 66
    move-result-object v2

    .line 67
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    goto :goto_0

    .line 71
    :cond_1
    sget v2, Lcom/google/android/libraries/places/R$string;->fuel_type_midgrade:I

    .line 73
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 76
    move-result-object v2

    .line 77
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    goto :goto_0

    .line 81
    :cond_2
    sget v2, Lcom/google/android/libraries/places/R$string;->fuel_type_regular:I

    .line 83
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 86
    move-result-object v2

    .line 87
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    goto :goto_0

    .line 91
    :cond_3
    sget v2, Lcom/google/android/libraries/places/R$string;->fuel_type_diesel:I

    .line 93
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 96
    move-result-object v2

    .line 97
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    :goto_0
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 103
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzx;->zzb()Landroid/widget/TextView;

    .line 106
    move-result-object p1

    .line 107
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzy;->zzb:Ljava/time/Instant;

    .line 109
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 112
    move-result-object v2

    .line 113
    const-string v4, "getDefault(...)"

    .line 115
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 118
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/FuelPrice;->getPrice()Lcom/google/android/libraries/places/api/model/Money;

    .line 121
    move-result-object v4

    .line 122
    invoke-virtual {v4}, Lcom/google/android/libraries/places/api/model/Money;->getCurrencyCode()Ljava/lang/String;

    .line 125
    move-result-object v4

    .line 126
    invoke-static {v4}, Ljava/util/Currency;->getInstance(Ljava/lang/String;)Ljava/util/Currency;

    .line 129
    move-result-object v4

    .line 130
    const-string v5, "getInstance(...)"

    .line 132
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    invoke-virtual {v4, v2}, Ljava/util/Currency;->getSymbol(Ljava/util/Locale;)Ljava/lang/String;

    .line 138
    move-result-object v4

    .line 139
    const-string v5, "getSymbol(...)"

    .line 141
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 144
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/FuelPrice;->getPrice()Lcom/google/android/libraries/places/api/model/Money;

    .line 147
    move-result-object v5

    .line 148
    invoke-virtual {v5}, Lcom/google/android/libraries/places/api/model/Money;->getUnits()Ljava/lang/Long;

    .line 151
    move-result-object v5

    .line 152
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 155
    move-result-wide v5

    .line 156
    long-to-double v5, v5

    .line 157
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/FuelPrice;->getPrice()Lcom/google/android/libraries/places/api/model/Money;

    .line 160
    move-result-object v7

    .line 161
    invoke-virtual {v7}, Lcom/google/android/libraries/places/api/model/Money;->getNanos()Ljava/lang/Integer;

    .line 164
    move-result-object v7

    .line 165
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 168
    move-result v7

    .line 169
    int-to-double v7, v7

    .line 170
    sget-object v9, Lkotlin/jvm/internal/StringCompanionObject;->a:Lkotlin/jvm/internal/StringCompanionObject;

    .line 172
    const-wide v9, 0x41cdcd6500000000L    # 1.0E9

    .line 177
    div-double/2addr v7, v9

    .line 178
    add-double/2addr v7, v5

    .line 179
    invoke-static {v7, v8}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 182
    move-result-object v5

    .line 183
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 186
    move-result-object v5

    .line 187
    invoke-static {v5, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 190
    move-result-object v3

    .line 191
    const-string v5, "%.2f"

    .line 193
    invoke-static {v2, v5, v3}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 196
    move-result-object v2

    .line 197
    invoke-static {p2, v1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzz;->zzb(Lcom/google/android/libraries/places/api/model/FuelPrice;Ljava/time/Instant;)Z

    .line 200
    move-result p2

    .line 201
    if-eqz p2, :cond_4

    .line 203
    sget p2, Lcom/google/android/libraries/places/R$string;->stale_fuel_price:I

    .line 205
    filled-new-array {v4, v2}, [Ljava/lang/Object;

    .line 208
    move-result-object v1

    .line 209
    invoke-virtual {v0, p2, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 212
    move-result-object p2

    .line 213
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 216
    goto :goto_1

    .line 217
    :cond_4
    sget p2, Lcom/google/android/libraries/places/R$string;->fuel_price:I

    .line 219
    filled-new-array {v4, v2}, [Ljava/lang/Object;

    .line 222
    move-result-object v1

    .line 223
    invoke-virtual {v0, p2, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 226
    move-result-object p2

    .line 227
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 230
    :goto_1
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 233
    return-void
.end method

.method public final bridge synthetic onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$e0;
    .locals 2

    .prologue
    .line 1
    const-string p2, "viewGroup"

    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 9
    move-result-object p2

    .line 10
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 13
    move-result-object p2

    .line 14
    sget v0, Lcom/google/android/libraries/places/R$layout;->fuel_option_item:I

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 20
    move-result-object p1

    .line 21
    new-instance p2, Lcom/google/android/libraries/places/widget/internal/placedetails/zzx;

    .line 23
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 26
    invoke-direct {p2, p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzx;-><init>(Landroid/view/View;)V

    .line 29
    return-object p2
.end method
