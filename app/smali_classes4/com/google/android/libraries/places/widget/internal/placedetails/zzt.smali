.class public final Lcom/google/android/libraries/places/widget/internal/placedetails/zzt;
.super Landroidx/recyclerview/widget/RecyclerView$h;
.source "com.google.android.libraries.places:places@@5.0.0"


# instance fields
.field private final zza:Ljava/util/List;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzb:I


# direct methods
.method public constructor <init>(Ljava/util/List;I)V
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/h1;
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
    iput-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzt;->zza:Ljava/util/List;

    .line 11
    iput p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzt;->zzb:I

    .line 13
    return-void
.end method


# virtual methods
.method public final getItemCount()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzt;->zza:Ljava/util/List;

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
    .locals 9

    .prologue
    .line 1
    check-cast p1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzs;

    .line 3
    const-string v0, "viewHolder"

    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzt;->zza:Ljava/util/List;

    .line 10
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    move-result-object p2

    .line 14
    check-cast p2, Lcom/google/android/libraries/places/api/model/ConnectorAggregation;

    .line 16
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 18
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzs;->zza()Landroid/widget/TextView;

    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/ConnectorAggregation;->getType()Lcom/google/android/libraries/places/api/model/EVConnectorType;

    .line 29
    move-result-object v2

    .line 30
    const-string v3, "getType(...)"

    .line 32
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 38
    sget-object v3, Lcom/google/android/libraries/places/api/model/EVConnectorType;->EV_CONNECTOR_TYPE_UNSPECIFIED:Lcom/google/android/libraries/places/api/model/EVConnectorType;

    .line 40
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 43
    move-result v2

    .line 44
    packed-switch v2, :pswitch_data_0

    .line 47
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 49
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 52
    throw p1

    .line 53
    :pswitch_0
    sget v2, Lcom/google/android/libraries/places/R$string;->wall_outlet_ev_connector_type:I

    .line 55
    goto :goto_0

    .line 56
    :pswitch_1
    sget v2, Lcom/google/android/libraries/places/R$string;->gb_t_ev_connector_type:I

    .line 58
    goto :goto_0

    .line 59
    :pswitch_2
    sget v2, Lcom/google/android/libraries/places/R$string;->tesla_ev_connector_type:I

    .line 61
    goto :goto_0

    .line 62
    :pswitch_3
    sget v2, Lcom/google/android/libraries/places/R$string;->ccs_combo_2_ev_connector_type:I

    .line 64
    goto :goto_0

    .line 65
    :pswitch_4
    sget v2, Lcom/google/android/libraries/places/R$string;->ccs_combo_1_ev_connector_type:I

    .line 67
    goto :goto_0

    .line 68
    :pswitch_5
    sget v2, Lcom/google/android/libraries/places/R$string;->chademo_ev_connector_type:I

    .line 70
    goto :goto_0

    .line 71
    :pswitch_6
    sget v2, Lcom/google/android/libraries/places/R$string;->type_2_ev_connector_type:I

    .line 73
    goto :goto_0

    .line 74
    :pswitch_7
    sget v2, Lcom/google/android/libraries/places/R$string;->j1772_ev_connector_type:I

    .line 76
    goto :goto_0

    .line 77
    :pswitch_8
    sget v2, Lcom/google/android/libraries/places/R$string;->unknown_ev_connector_type:I

    .line 79
    :goto_0
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 82
    move-result-object v2

    .line 83
    const-string v3, "getString(...)"

    .line 85
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 91
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzs;->zzb()Landroid/widget/TextView;

    .line 94
    move-result-object v1

    .line 95
    sget v2, Lcom/google/android/libraries/places/R$string;->ev_charger_max_charge_rate_kw:I

    .line 97
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/ConnectorAggregation;->getMaxChargeRateKw()Ljava/lang/Double;

    .line 100
    move-result-object v3

    .line 101
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 104
    move-result-wide v3

    .line 105
    double-to-int v3, v3

    .line 106
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 109
    move-result-object v3

    .line 110
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 113
    move-result-object v3

    .line 114
    invoke-virtual {v0, v2, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 117
    move-result-object v2

    .line 118
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 121
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/ConnectorAggregation;->getAvailableCount()Ljava/lang/Integer;

    .line 124
    move-result-object v1

    .line 125
    if-eqz v1, :cond_4

    .line 127
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzs;->zzc()Landroidx/cardview/widget/CardView;

    .line 130
    move-result-object v1

    .line 131
    iget v2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzt;->zzb:I

    .line 133
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/ConnectorAggregation;->getAvailableCount()Ljava/lang/Integer;

    .line 136
    move-result-object v3

    .line 137
    const/4 v4, 0x1

    .line 138
    const/4 v5, 0x0

    .line 139
    if-eqz v3, :cond_0

    .line 141
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 144
    move-result v3

    .line 145
    if-eqz v3, :cond_0

    .line 147
    move v3, v4

    .line 148
    goto :goto_1

    .line 149
    :cond_0
    move v3, v5

    .line 150
    :goto_1
    sget v6, Lcom/google/android/libraries/places/R$color;->places_color_neutral_container:I

    .line 152
    invoke-virtual {v0, v6}, Landroid/content/Context;->getColor(I)I

    .line 155
    move-result v6

    .line 156
    sget-object v7, Lcom/google/android/libraries/places/R$styleable;->PlacesMaterialThemeAttrs:[I

    .line 158
    const-string v8, "PlacesMaterialThemeAttrs"

    .line 160
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 163
    invoke-virtual {v0, v2, v7}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 166
    move-result-object v7

    .line 167
    if-eqz v3, :cond_1

    .line 169
    sget v3, Lcom/google/android/libraries/places/R$styleable;->PlacesMaterialThemeAttrs_placesColorPositiveContainer:I

    .line 171
    goto :goto_2

    .line 172
    :cond_1
    sget v3, Lcom/google/android/libraries/places/R$styleable;->PlacesMaterialThemeAttrs_placesColorNeutralContainer:I

    .line 174
    :goto_2
    invoke-virtual {v7, v3, v6}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 177
    move-result v3

    .line 178
    invoke-virtual {v7}, Landroid/content/res/TypedArray;->recycle()V

    .line 181
    invoke-virtual {v1, v3}, Landroidx/cardview/widget/CardView;->F(I)V

    .line 184
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzs;->zzc()Landroidx/cardview/widget/CardView;

    .line 187
    move-result-object v1

    .line 188
    invoke-virtual {v1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 191
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzs;->zzd()Landroid/widget/TextView;

    .line 194
    move-result-object v1

    .line 195
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/ConnectorAggregation;->getAvailableCount()Ljava/lang/Integer;

    .line 198
    move-result-object v3

    .line 199
    if-eqz v3, :cond_2

    .line 201
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 204
    move-result v3

    .line 205
    if-eqz v3, :cond_2

    .line 207
    goto :goto_3

    .line 208
    :cond_2
    move v4, v5

    .line 209
    :goto_3
    sget v3, Lcom/google/android/libraries/places/R$color;->places_color_on_neutral_container:I

    .line 211
    invoke-virtual {v0, v3}, Landroid/content/Context;->getColor(I)I

    .line 214
    move-result v3

    .line 215
    sget-object v5, Lcom/google/android/libraries/places/R$styleable;->PlacesMaterialThemeAttrs:[I

    .line 217
    invoke-static {v5, v8}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 220
    invoke-virtual {v0, v2, v5}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 223
    move-result-object v2

    .line 224
    if-eqz v4, :cond_3

    .line 226
    sget v4, Lcom/google/android/libraries/places/R$styleable;->PlacesMaterialThemeAttrs_placesColorOnPositiveContainer:I

    .line 228
    goto :goto_4

    .line 229
    :cond_3
    sget v4, Lcom/google/android/libraries/places/R$styleable;->PlacesMaterialThemeAttrs_placesColorOnNeutralContainer:I

    .line 231
    :goto_4
    invoke-virtual {v2, v4, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 234
    move-result v3

    .line 235
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 238
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 241
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzs;->zzd()Landroid/widget/TextView;

    .line 244
    move-result-object v1

    .line 245
    sget v2, Lcom/google/android/libraries/places/R$string;->ev_charger_connectors_available:I

    .line 247
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/ConnectorAggregation;->getAvailableCount()Ljava/lang/Integer;

    .line 250
    move-result-object v3

    .line 251
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/ConnectorAggregation;->getCount()Ljava/lang/Integer;

    .line 254
    move-result-object v4

    .line 255
    filled-new-array {v3, v4}, [Ljava/lang/Object;

    .line 258
    move-result-object v3

    .line 259
    invoke-virtual {v0, v2, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 262
    move-result-object v2

    .line 263
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 266
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzs;->zzc()Landroidx/cardview/widget/CardView;

    .line 269
    move-result-object p1

    .line 270
    sget v1, Lcom/google/android/libraries/places/R$string;->ev_charger_connectors_available_content_description:I

    .line 272
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/ConnectorAggregation;->getAvailableCount()Ljava/lang/Integer;

    .line 275
    move-result-object v2

    .line 276
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/ConnectorAggregation;->getCount()Ljava/lang/Integer;

    .line 279
    move-result-object p2

    .line 280
    filled-new-array {v2, p2}, [Ljava/lang/Object;

    .line 283
    move-result-object p2

    .line 284
    invoke-virtual {v0, v1, p2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 287
    move-result-object p2

    .line 288
    invoke-virtual {p1, p2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 291
    return-void

    .line 292
    :cond_4
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzs;->zzc()Landroidx/cardview/widget/CardView;

    .line 295
    move-result-object p1

    .line 296
    const/16 p2, 0x8

    .line 298
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 301
    return-void

    .line 44
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
    sget v0, Lcom/google/android/libraries/places/R$layout;->ev_charging_option_item:I

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 20
    move-result-object p1

    .line 21
    new-instance p2, Lcom/google/android/libraries/places/widget/internal/placedetails/zzs;

    .line 23
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 26
    invoke-direct {p2, p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzs;-><init>(Landroid/view/View;)V

    .line 29
    return-object p2
.end method
