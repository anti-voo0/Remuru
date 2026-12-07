.class public final Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;
.super Landroidx/fragment/app/Fragment;
.source "com.google.android.libraries.places:places@@5.0.0"


# static fields
.field static final synthetic zza:[Lkotlin/reflect/KProperty;


# instance fields
.field private zzb:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

.field private final zzc:Lkotlin/properties/ReadWriteProperty;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzd:Lkotlin/properties/ReadWriteProperty;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private zze:Lcom/google/android/libraries/places/widget/internal/placedetails/zzr;

.field private zzf:Landroidx/recyclerview/widget/RecyclerView;

.field private zzg:Landroid/widget/TextView;

.field private zzh:Landroidx/recyclerview/widget/RecyclerView;

.field private zzi:Landroid/widget/TextView;

.field private zzj:Landroid/view/View;

.field private zzk:Landroid/widget/TextView;

.field private zzl:Landroid/widget/ImageView;

.field private zzm:Landroid/widget/TextView;

.field private zzn:Landroid/widget/TextView;

.field private zzo:Landroid/widget/TextView;

.field private zzp:Landroid/widget/ImageView;

.field private zzq:Landroidx/recyclerview/widget/RecyclerView;

.field private zzr:Landroid/widget/ImageView;

.field private zzs:Landroid/widget/TextView;

.field private zzt:Landroid/widget/ImageView;

.field private zzu:Landroid/widget/TextView;

.field private zzv:Landroid/widget/ImageView;

.field private zzw:Landroid/widget/TextView;

.field private zzx:Landroid/widget/ImageView;

.field private zzy:Z


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .prologue
    .line 1
    const-class v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;

    .line 3
    const-string v1, "themeResId"

    .line 5
    const-string v2, "getThemeResId()I"

    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-static {v0, v1, v2, v3}, Landroidx/constraintlayout/compose/f;->a(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)Lkotlin/reflect/KMutableProperty1;

    .line 11
    move-result-object v1

    .line 12
    const-string v2, "openingHoursRequested"

    .line 14
    const-string v4, "getOpeningHoursRequested()Z"

    .line 16
    invoke-static {v0, v2, v4, v3}, Landroidx/constraintlayout/compose/f;->a(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)Lkotlin/reflect/KMutableProperty1;

    .line 19
    move-result-object v0

    .line 20
    const/4 v2, 0x2

    .line 21
    new-array v2, v2, [Lkotlin/reflect/KProperty;

    .line 23
    aput-object v1, v2, v3

    .line 25
    const/4 v1, 0x1

    .line 26
    aput-object v0, v2, v1

    .line 28
    sput-object v2, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zza:[Lkotlin/reflect/KProperty;

    .line 30
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 4
    sget-object v0, Lkotlin/properties/Delegates;->a:Lkotlin/properties/Delegates;

    .line 6
    invoke-virtual {v0}, Lkotlin/properties/Delegates;->a()Lkotlin/properties/ReadWriteProperty;

    .line 9
    move-result-object v1

    .line 10
    iput-object v1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzc:Lkotlin/properties/ReadWriteProperty;

    .line 12
    invoke-virtual {v0}, Lkotlin/properties/Delegates;->a()Lkotlin/properties/ReadWriteProperty;

    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzd:Lkotlin/properties/ReadWriteProperty;

    .line 18
    return-void
.end method

.method public static final synthetic zza(Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;Lcom/google/android/libraries/places/api/model/Place;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzh(Lcom/google/android/libraries/places/api/model/Place;)V

    .line 4
    return-void
.end method

.method static synthetic zzb(Lcom/google/android/libraries/places/api/model/Place;Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzk(Lcom/google/android/libraries/places/api/model/Place;Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;Landroid/view/View;)V

    .line 4
    return-void
.end method

.method static synthetic zzc(Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;Lcom/google/android/libraries/places/api/model/Place;Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/model/Place;->getWebsiteUri()Landroid/net/Uri;

    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzi(Landroid/net/Uri;)V

    .line 8
    return-void
.end method

.method static synthetic zzd(Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzj()V

    .line 4
    return-void
.end method

.method static synthetic zze(Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;Landroid/view/View;)V
    .locals 4

    .prologue
    .line 1
    iget-boolean p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzy:Z

    .line 3
    const-string v0, "expandedOpenHours"

    .line 5
    const-string v1, "expandOpenHours"

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz p1, :cond_2

    .line 10
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzp:Landroid/widget/ImageView;

    .line 12
    if-eqz p1, :cond_1

    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 17
    move-result-object v1

    .line 18
    sget v3, Lcom/google/android/libraries/places/R$string;->show_weekly_hours_content_description:I

    .line 20
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {p1, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 27
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzq:Landroidx/recyclerview/widget/RecyclerView;

    .line 29
    if-eqz p1, :cond_0

    .line 31
    const/16 v0, 0x8

    .line 33
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 40
    throw v2

    .line 41
    :cond_1
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 44
    throw v2

    .line 45
    :cond_2
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzp:Landroid/widget/ImageView;

    .line 47
    if-eqz p1, :cond_4

    .line 49
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 52
    move-result-object v1

    .line 53
    sget v3, Lcom/google/android/libraries/places/R$string;->hide_weekly_hours_content_description:I

    .line 55
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {p1, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 62
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzq:Landroidx/recyclerview/widget/RecyclerView;

    .line 64
    if-eqz p1, :cond_3

    .line 66
    const/4 v0, 0x0

    .line 67
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 70
    :goto_0
    iget-boolean p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzy:Z

    .line 72
    xor-int/lit8 p1, p1, 0x1

    .line 74
    iput-boolean p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzy:Z

    .line 76
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzj()V

    .line 79
    return-void

    .line 80
    :cond_3
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 83
    throw v2

    .line 84
    :cond_4
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 87
    throw v2
.end method

.method private final zzf()I
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zza:[Lkotlin/reflect/KProperty;

    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 6
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzc:Lkotlin/properties/ReadWriteProperty;

    .line 8
    invoke-interface {v1, p0, v0}, Lkotlin/properties/ReadWriteProperty;->a(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/Number;

    .line 14
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 17
    move-result v0

    .line 18
    return v0
.end method

.method private final zzg()Z
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zza:[Lkotlin/reflect/KProperty;

    .line 3
    const/4 v1, 0x1

    .line 4
    aget-object v0, v0, v1

    .line 6
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzd:Lkotlin/properties/ReadWriteProperty;

    .line 8
    invoke-interface {v1, p0, v0}, Lkotlin/properties/ReadWriteProperty;->a(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/Boolean;

    .line 14
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 17
    move-result v0

    .line 18
    return v0
.end method

.method private final zzh(Lcom/google/android/libraries/places/api/model/Place;)V
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    iget-object v2, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zze:Lcom/google/android/libraries/places/widget/internal/placedetails/zzr;

    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz v2, :cond_4b

    .line 10
    invoke-virtual {v2, v1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzr;->zza(Lcom/google/android/libraries/places/api/model/Place;)V

    .line 13
    invoke-virtual {v1}, Lcom/google/android/libraries/places/api/model/Place;->getEvChargeOptions()Lcom/google/android/libraries/places/api/model/EVChargeOptions;

    .line 16
    move-result-object v2

    .line 17
    if-eqz v2, :cond_0

    .line 19
    invoke-virtual {v2}, Lcom/google/android/libraries/places/api/model/EVChargeOptions;->getConnectorAggregations()Ljava/util/List;

    .line 22
    move-result-object v2

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object v2, v3

    .line 25
    :goto_0
    invoke-virtual {v1}, Lcom/google/android/libraries/places/api/model/Place;->getFuelOptions()Lcom/google/android/libraries/places/api/model/FuelOptions;

    .line 28
    move-result-object v4

    .line 29
    if-eqz v4, :cond_3

    .line 31
    invoke-virtual {v4}, Lcom/google/android/libraries/places/api/model/FuelOptions;->getFuelPrices()Ljava/util/List;

    .line 34
    move-result-object v4

    .line 35
    if-eqz v4, :cond_3

    .line 37
    check-cast v4, Ljava/lang/Iterable;

    .line 39
    new-instance v5, Ljava/util/ArrayList;

    .line 41
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 44
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 47
    move-result-object v4

    .line 48
    :cond_1
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    move-result v6

    .line 52
    if-eqz v6, :cond_2

    .line 54
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    move-result-object v6

    .line 58
    move-object v7, v6

    .line 59
    check-cast v7, Lcom/google/android/libraries/places/api/model/FuelPrice;

    .line 61
    invoke-virtual {v7}, Lcom/google/android/libraries/places/api/model/FuelPrice;->getType()Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 64
    move-result-object v7

    .line 65
    const-string v8, "getType(...)"

    .line 67
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    invoke-static {v7}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzz;->zza(Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;)Z

    .line 73
    move-result v7

    .line 74
    if-eqz v7, :cond_1

    .line 76
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 79
    goto :goto_1

    .line 80
    :cond_2
    new-instance v4, Lcom/google/android/libraries/places/widget/internal/placedetails/zzan;

    .line 82
    invoke-direct {v4}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzan;-><init>()V

    .line 85
    invoke-static {v5, v4}, Lkotlin/collections/CollectionsKt;->z5(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 88
    move-result-object v4

    .line 89
    goto :goto_2

    .line 90
    :cond_3
    move-object v4, v3

    .line 91
    :goto_2
    const-string v5, "typeSpecificInfoDivider"

    .line 93
    const-string v6, "staleFuelOptions"

    .line 95
    const-string v7, "viewModel"

    .line 97
    const-string v8, "evChargersAvailabilityLastUpdated"

    .line 99
    const-string v9, "requireContext(...)"

    .line 101
    const-string v10, "fuelOptions"

    .line 103
    const-string v11, "evChargingOptions"

    .line 105
    const/4 v12, 0x0

    .line 106
    const/16 v13, 0x8

    .line 108
    if-eqz v2, :cond_e

    .line 110
    move-object v14, v2

    .line 111
    check-cast v14, Ljava/util/Collection;

    .line 113
    invoke-interface {v14}, Ljava/util/Collection;->isEmpty()Z

    .line 116
    move-result v14

    .line 117
    if-nez v14, :cond_e

    .line 119
    iget-object v4, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzf:Landroidx/recyclerview/widget/RecyclerView;

    .line 121
    if-eqz v4, :cond_d

    .line 123
    new-instance v14, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 125
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 128
    move-result-object v15

    .line 129
    invoke-direct {v14, v15}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 132
    invoke-virtual {v4, v14}, Landroidx/recyclerview/widget/RecyclerView;->p2(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    .line 135
    iget-object v4, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzf:Landroidx/recyclerview/widget/RecyclerView;

    .line 137
    if-eqz v4, :cond_c

    .line 139
    new-instance v14, Lcom/google/android/libraries/places/widget/internal/placedetails/zzt;

    .line 141
    invoke-direct {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzf()I

    .line 144
    move-result v15

    .line 145
    invoke-direct {v14, v2, v15}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzt;-><init>(Ljava/util/List;I)V

    .line 148
    invoke-virtual {v4, v14}, Landroidx/recyclerview/widget/RecyclerView;->f2(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 151
    iget-object v4, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzg:Landroid/widget/TextView;

    .line 153
    if-eqz v4, :cond_b

    .line 155
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 158
    move-result-object v8

    .line 159
    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 162
    iget-object v14, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzb:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 164
    if-eqz v14, :cond_a

    .line 166
    invoke-virtual {v14}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zze()Lcom/google/android/libraries/places/internal/zzpp;

    .line 169
    move-result-object v14

    .line 170
    if-eqz v14, :cond_4

    .line 172
    invoke-interface {v14}, Lcom/google/android/libraries/places/internal/zzpp;->zzb()Lcom/google/android/libraries/places/internal/zzed;

    .line 175
    move-result-object v14

    .line 176
    if-eqz v14, :cond_4

    .line 178
    invoke-interface {v14}, Lcom/google/android/libraries/places/internal/zzed;->zza()Ljava/time/Instant;

    .line 181
    move-result-object v14

    .line 182
    goto :goto_3

    .line 183
    :cond_4
    move-object v14, v3

    .line 184
    :goto_3
    invoke-static {v2, v8, v14}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzu;->zza(Ljava/util/List;Landroid/content/Context;Ljava/time/Instant;)Ljava/lang/String;

    .line 187
    move-result-object v2

    .line 188
    invoke-static {v4, v2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzl(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 191
    iget-object v2, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzf:Landroidx/recyclerview/widget/RecyclerView;

    .line 193
    if-eqz v2, :cond_9

    .line 195
    invoke-virtual {v2, v12}, Landroid/view/View;->setVisibility(I)V

    .line 198
    iget-object v2, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzh:Landroidx/recyclerview/widget/RecyclerView;

    .line 200
    if-eqz v2, :cond_8

    .line 202
    invoke-virtual {v2, v13}, Landroid/view/View;->setVisibility(I)V

    .line 205
    iget-object v2, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzi:Landroid/widget/TextView;

    .line 207
    if-eqz v2, :cond_7

    .line 209
    invoke-virtual {v2, v13}, Landroid/view/View;->setVisibility(I)V

    .line 212
    iget-object v2, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzj:Landroid/view/View;

    .line 214
    if-eqz v2, :cond_6

    .line 216
    invoke-virtual {v2, v12}, Landroid/view/View;->setVisibility(I)V

    .line 219
    iget-object v2, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzf:Landroidx/recyclerview/widget/RecyclerView;

    .line 221
    if-eqz v2, :cond_5

    .line 223
    move-object/from16 v16, v3

    .line 225
    goto/16 :goto_7

    .line 227
    :cond_5
    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 230
    throw v3

    .line 231
    :cond_6
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 234
    throw v3

    .line 235
    :cond_7
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 238
    throw v3

    .line 239
    :cond_8
    invoke-static {v10}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 242
    throw v3

    .line 243
    :cond_9
    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 246
    throw v3

    .line 247
    :cond_a
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 250
    throw v3

    .line 251
    :cond_b
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 254
    throw v3

    .line 255
    :cond_c
    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 258
    throw v3

    .line 259
    :cond_d
    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 262
    throw v3

    .line 263
    :cond_e
    if-eqz v4, :cond_1d

    .line 265
    move-object v2, v4

    .line 266
    check-cast v2, Ljava/util/Collection;

    .line 268
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 271
    move-result v2

    .line 272
    if-nez v2, :cond_1d

    .line 274
    new-instance v2, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 276
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 279
    move-result-object v14

    .line 280
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 283
    move-result v15

    .line 284
    invoke-direct {v2, v14, v15}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 287
    iget-object v14, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzb:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 289
    if-eqz v14, :cond_1c

    .line 291
    invoke-virtual {v14}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zze()Lcom/google/android/libraries/places/internal/zzpp;

    .line 294
    move-result-object v14

    .line 295
    if-eqz v14, :cond_f

    .line 297
    invoke-interface {v14}, Lcom/google/android/libraries/places/internal/zzpp;->zzb()Lcom/google/android/libraries/places/internal/zzed;

    .line 300
    move-result-object v14

    .line 301
    if-eqz v14, :cond_f

    .line 303
    invoke-interface {v14}, Lcom/google/android/libraries/places/internal/zzed;->zza()Ljava/time/Instant;

    .line 306
    move-result-object v14

    .line 307
    goto :goto_4

    .line 308
    :cond_f
    move-object v14, v3

    .line 309
    :goto_4
    iget-object v15, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzh:Landroidx/recyclerview/widget/RecyclerView;

    .line 311
    if-eqz v15, :cond_1b

    .line 313
    move-object/from16 v16, v3

    .line 315
    new-instance v3, Lcom/google/android/libraries/places/widget/internal/placedetails/zzy;

    .line 317
    invoke-direct {v3, v4, v14}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzy;-><init>(Ljava/util/List;Ljava/time/Instant;)V

    .line 320
    invoke-virtual {v15, v3}, Landroidx/recyclerview/widget/RecyclerView;->f2(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 323
    iget-object v3, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzh:Landroidx/recyclerview/widget/RecyclerView;

    .line 325
    if-eqz v3, :cond_1a

    .line 327
    invoke-virtual {v3, v2}, Landroidx/recyclerview/widget/RecyclerView;->p2(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    .line 330
    check-cast v4, Ljava/lang/Iterable;

    .line 332
    instance-of v2, v4, Ljava/util/Collection;

    .line 334
    if-eqz v2, :cond_11

    .line 336
    move-object v2, v4

    .line 337
    check-cast v2, Ljava/util/Collection;

    .line 339
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 342
    move-result v2

    .line 343
    if-eqz v2, :cond_11

    .line 345
    :cond_10
    move v2, v12

    .line 346
    goto :goto_5

    .line 347
    :cond_11
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 350
    move-result-object v2

    .line 351
    :cond_12
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 354
    move-result v3

    .line 355
    if-eqz v3, :cond_10

    .line 357
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 360
    move-result-object v3

    .line 361
    check-cast v3, Lcom/google/android/libraries/places/api/model/FuelPrice;

    .line 363
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 366
    invoke-static {v3, v14}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzz;->zzb(Lcom/google/android/libraries/places/api/model/FuelPrice;Ljava/time/Instant;)Z

    .line 369
    move-result v3

    .line 370
    if-eqz v3, :cond_12

    .line 372
    const/4 v2, 0x1

    .line 373
    :goto_5
    iget-object v3, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzi:Landroid/widget/TextView;

    .line 375
    if-eqz v3, :cond_19

    .line 377
    if-eqz v2, :cond_13

    .line 379
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 382
    move-result-object v2

    .line 383
    sget v4, Lcom/google/android/libraries/places/R$string;->fuel_price_updated_over_24_hours_ago:I

    .line 385
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 388
    move-result-object v2

    .line 389
    goto :goto_6

    .line 390
    :cond_13
    move-object/from16 v2, v16

    .line 392
    :goto_6
    invoke-static {v3, v2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzl(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 395
    iget-object v2, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzf:Landroidx/recyclerview/widget/RecyclerView;

    .line 397
    if-eqz v2, :cond_18

    .line 399
    invoke-virtual {v2, v13}, Landroid/view/View;->setVisibility(I)V

    .line 402
    iget-object v2, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzg:Landroid/widget/TextView;

    .line 404
    if-eqz v2, :cond_17

    .line 406
    invoke-virtual {v2, v13}, Landroid/view/View;->setVisibility(I)V

    .line 409
    iget-object v2, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzh:Landroidx/recyclerview/widget/RecyclerView;

    .line 411
    if-eqz v2, :cond_16

    .line 413
    invoke-virtual {v2, v12}, Landroid/view/View;->setVisibility(I)V

    .line 416
    iget-object v2, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzj:Landroid/view/View;

    .line 418
    if-eqz v2, :cond_15

    .line 420
    invoke-virtual {v2, v12}, Landroid/view/View;->setVisibility(I)V

    .line 423
    iget-object v2, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzh:Landroidx/recyclerview/widget/RecyclerView;

    .line 425
    if-eqz v2, :cond_14

    .line 427
    goto :goto_7

    .line 428
    :cond_14
    invoke-static {v10}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 431
    throw v16

    .line 432
    :cond_15
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 435
    throw v16

    .line 436
    :cond_16
    invoke-static {v10}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 439
    throw v16

    .line 440
    :cond_17
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 443
    throw v16

    .line 444
    :cond_18
    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 447
    throw v16

    .line 448
    :cond_19
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 451
    throw v16

    .line 452
    :cond_1a
    invoke-static {v10}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 455
    throw v16

    .line 456
    :cond_1b
    move-object/from16 v16, v3

    .line 458
    invoke-static {v10}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 461
    throw v16

    .line 462
    :cond_1c
    move-object/from16 v16, v3

    .line 464
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 467
    throw v16

    .line 468
    :cond_1d
    move-object/from16 v16, v3

    .line 470
    iget-object v2, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzf:Landroidx/recyclerview/widget/RecyclerView;

    .line 472
    if-eqz v2, :cond_4a

    .line 474
    invoke-virtual {v2, v13}, Landroid/view/View;->setVisibility(I)V

    .line 477
    iget-object v2, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzh:Landroidx/recyclerview/widget/RecyclerView;

    .line 479
    if-eqz v2, :cond_49

    .line 481
    invoke-virtual {v2, v13}, Landroid/view/View;->setVisibility(I)V

    .line 484
    iget-object v2, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzi:Landroid/widget/TextView;

    .line 486
    if-eqz v2, :cond_48

    .line 488
    invoke-virtual {v2, v13}, Landroid/view/View;->setVisibility(I)V

    .line 491
    iget-object v2, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzg:Landroid/widget/TextView;

    .line 493
    if-eqz v2, :cond_47

    .line 495
    invoke-virtual {v2, v13}, Landroid/view/View;->setVisibility(I)V

    .line 498
    iget-object v2, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzj:Landroid/view/View;

    .line 500
    if-eqz v2, :cond_46

    .line 502
    invoke-virtual {v2, v13}, Landroid/view/View;->setVisibility(I)V

    .line 505
    move-object/from16 v2, v16

    .line 507
    :goto_7
    iget-object v3, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzk:Landroid/widget/TextView;

    .line 509
    if-eqz v3, :cond_45

    .line 511
    invoke-virtual {v1}, Lcom/google/android/libraries/places/api/model/Place;->getFormattedAddress()Ljava/lang/String;

    .line 514
    move-result-object v4

    .line 515
    invoke-static {v3, v4}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzl(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 518
    iget-object v3, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzl:Landroid/widget/ImageView;

    .line 520
    if-eqz v3, :cond_44

    .line 522
    invoke-virtual {v1}, Lcom/google/android/libraries/places/api/model/Place;->getFormattedAddress()Ljava/lang/String;

    .line 525
    move-result-object v4

    .line 526
    invoke-static {v3, v4}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzl(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 529
    invoke-direct {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzg()Z

    .line 532
    move-result v3

    .line 533
    if-eqz v3, :cond_1e

    .line 535
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 538
    move-result-object v3

    .line 539
    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 542
    invoke-static {v1, v3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;->zzc(Lcom/google/android/libraries/places/api/model/Place;Landroid/content/Context;)Ljava/lang/String;

    .line 545
    move-result-object v3

    .line 546
    goto :goto_8

    .line 547
    :cond_1e
    move-object/from16 v3, v16

    .line 549
    :goto_8
    invoke-direct {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzg()Z

    .line 552
    move-result v4

    .line 553
    if-eqz v4, :cond_21

    .line 555
    iget-object v4, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzb:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 557
    if-eqz v4, :cond_20

    .line 559
    invoke-virtual {v4}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zze()Lcom/google/android/libraries/places/internal/zzpp;

    .line 562
    move-result-object v4

    .line 563
    if-eqz v4, :cond_1f

    .line 565
    invoke-interface {v4}, Lcom/google/android/libraries/places/internal/zzpp;->zzb()Lcom/google/android/libraries/places/internal/zzed;

    .line 568
    move-result-object v4

    .line 569
    if-eqz v4, :cond_1f

    .line 571
    invoke-interface {v4}, Lcom/google/android/libraries/places/internal/zzed;->zza()Ljava/time/Instant;

    .line 574
    move-result-object v4

    .line 575
    goto :goto_9

    .line 576
    :cond_1f
    move-object/from16 v4, v16

    .line 578
    :goto_9
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 581
    move-result-object v5

    .line 582
    invoke-static {v5, v9}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 585
    invoke-static {v1, v4, v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;->zzb(Lcom/google/android/libraries/places/api/model/Place;Ljava/time/Instant;Landroid/content/Context;)Ljava/lang/String;

    .line 588
    move-result-object v4

    .line 589
    goto :goto_a

    .line 590
    :cond_20
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 593
    throw v16

    .line 594
    :cond_21
    move-object/from16 v4, v16

    .line 596
    :goto_a
    iget-object v5, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzm:Landroid/widget/TextView;

    .line 598
    const-string v6, "openStatus"

    .line 600
    if-eqz v5, :cond_43

    .line 602
    invoke-static {v5, v3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzl(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 605
    iget-object v5, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzm:Landroid/widget/TextView;

    .line 607
    if-eqz v5, :cond_42

    .line 609
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 612
    move-result-object v7

    .line 613
    invoke-static {v7, v9}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 616
    invoke-direct {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzf()I

    .line 619
    move-result v8

    .line 620
    invoke-static {v1, v7, v8}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;->zza(Lcom/google/android/libraries/places/api/model/Place;Landroid/content/Context;I)I

    .line 623
    move-result v7

    .line 624
    invoke-virtual {v5, v7}, Landroid/widget/TextView;->setTextColor(I)V

    .line 627
    iget-object v5, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzo:Landroid/widget/TextView;

    .line 629
    const-string v7, "nextOpenCloseTime"

    .line 631
    if-eqz v5, :cond_41

    .line 633
    invoke-static {v5, v4}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzl(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 636
    iget-object v4, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzm:Landroid/widget/TextView;

    .line 638
    if-eqz v4, :cond_40

    .line 640
    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    .line 643
    move-result v4

    .line 644
    const-string v5, "openStatusAndTimeSpacer"

    .line 646
    if-nez v4, :cond_24

    .line 648
    iget-object v4, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzo:Landroid/widget/TextView;

    .line 650
    if-eqz v4, :cond_23

    .line 652
    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    .line 655
    move-result v4

    .line 656
    if-nez v4, :cond_24

    .line 658
    iget-object v4, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzn:Landroid/widget/TextView;

    .line 660
    if-eqz v4, :cond_22

    .line 662
    invoke-virtual {v4, v12}, Landroid/view/View;->setVisibility(I)V

    .line 665
    goto :goto_b

    .line 666
    :cond_22
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 669
    throw v16

    .line 670
    :cond_23
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 673
    throw v16

    .line 674
    :cond_24
    iget-object v4, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzn:Landroid/widget/TextView;

    .line 676
    if-eqz v4, :cond_3f

    .line 678
    invoke-virtual {v4, v13}, Landroid/view/View;->setVisibility(I)V

    .line 681
    :goto_b
    iget-object v4, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzr:Landroid/widget/ImageView;

    .line 683
    if-eqz v4, :cond_3e

    .line 685
    invoke-static {v4, v3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzl(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 688
    invoke-virtual {v1}, Lcom/google/android/libraries/places/api/model/Place;->getCurrentOpeningHours()Lcom/google/android/libraries/places/api/model/OpeningHours;

    .line 691
    move-result-object v4

    .line 692
    if-eqz v4, :cond_25

    .line 694
    invoke-virtual {v4}, Lcom/google/android/libraries/places/api/model/OpeningHours;->getWeekdayText()Ljava/util/List;

    .line 697
    move-result-object v4

    .line 698
    goto :goto_c

    .line 699
    :cond_25
    move-object/from16 v4, v16

    .line 701
    :goto_c
    move-object v5, v4

    .line 702
    check-cast v5, Ljava/util/Collection;

    .line 704
    const-string v6, "expandOpenHours"

    .line 706
    if-eqz v5, :cond_2b

    .line 708
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 711
    move-result v5

    .line 712
    if-eqz v5, :cond_26

    .line 714
    goto :goto_d

    .line 715
    :cond_26
    if-eqz v3, :cond_2b

    .line 717
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 720
    move-result v3

    .line 721
    if-eqz v3, :cond_2b

    .line 723
    iget-object v3, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzp:Landroid/widget/ImageView;

    .line 725
    if-eqz v3, :cond_2a

    .line 727
    invoke-virtual {v3, v12}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 730
    iget-object v3, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzq:Landroidx/recyclerview/widget/RecyclerView;

    .line 732
    const-string v5, "expandedOpenHours"

    .line 734
    if-eqz v3, :cond_29

    .line 736
    new-instance v7, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 738
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 741
    move-result-object v8

    .line 742
    invoke-direct {v7, v8}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 745
    invoke-virtual {v3, v7}, Landroidx/recyclerview/widget/RecyclerView;->p2(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    .line 748
    iget-object v3, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzq:Landroidx/recyclerview/widget/RecyclerView;

    .line 750
    if-eqz v3, :cond_28

    .line 752
    new-instance v5, Lcom/google/android/libraries/places/widget/internal/placedetails/zzw;

    .line 754
    invoke-direct {v5, v4}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzw;-><init>(Ljava/util/List;)V

    .line 757
    invoke-virtual {v3, v5}, Landroidx/recyclerview/widget/RecyclerView;->f2(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 760
    iget-object v3, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzp:Landroid/widget/ImageView;

    .line 762
    if-eqz v3, :cond_27

    .line 764
    new-instance v4, Lcom/google/android/libraries/places/widget/internal/placedetails/zzaj;

    .line 766
    invoke-direct {v4, v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzaj;-><init>(Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;)V

    .line 769
    invoke-virtual {v3, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 772
    goto :goto_e

    .line 773
    :cond_27
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 776
    throw v16

    .line 777
    :cond_28
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 780
    throw v16

    .line 781
    :cond_29
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 784
    throw v16

    .line 785
    :cond_2a
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 788
    throw v16

    .line 789
    :cond_2b
    :goto_d
    iget-object v3, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzp:Landroid/widget/ImageView;

    .line 791
    if-eqz v3, :cond_3d

    .line 793
    invoke-virtual {v3, v13}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 796
    :goto_e
    iget-object v3, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzu:Landroid/widget/TextView;

    .line 798
    const-string v4, "phoneText"

    .line 800
    if-eqz v3, :cond_3c

    .line 802
    invoke-virtual {v1}, Lcom/google/android/libraries/places/api/model/Place;->getInternationalPhoneNumber()Ljava/lang/String;

    .line 805
    move-result-object v5

    .line 806
    invoke-static {v3, v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzl(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 809
    iget-object v3, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzv:Landroid/widget/ImageView;

    .line 811
    if-eqz v3, :cond_3b

    .line 813
    invoke-virtual {v1}, Lcom/google/android/libraries/places/api/model/Place;->getInternationalPhoneNumber()Ljava/lang/String;

    .line 816
    move-result-object v5

    .line 817
    invoke-static {v3, v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzl(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 820
    iget-object v3, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzu:Landroid/widget/TextView;

    .line 822
    if-eqz v3, :cond_3a

    .line 824
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 827
    move-result v3

    .line 828
    if-nez v3, :cond_2e

    .line 830
    iget-object v3, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzu:Landroid/widget/TextView;

    .line 832
    if-eqz v3, :cond_2d

    .line 834
    new-instance v5, Lcom/google/android/libraries/places/widget/internal/placedetails/zzak;

    .line 836
    invoke-direct {v5, v1, v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzak;-><init>(Lcom/google/android/libraries/places/api/model/Place;Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;)V

    .line 839
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 842
    iget-object v3, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzu:Landroid/widget/TextView;

    .line 844
    if-eqz v3, :cond_2c

    .line 846
    invoke-static {v3}, Lcom/google/android/libraries/places/internal/zzol;->zzb(Landroid/view/View;)V

    .line 849
    goto :goto_f

    .line 850
    :cond_2c
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 853
    throw v16

    .line 854
    :cond_2d
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 857
    throw v16

    .line 858
    :cond_2e
    :goto_f
    iget-object v3, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzs:Landroid/widget/TextView;

    .line 860
    const-string v4, "websiteText"

    .line 862
    if-eqz v3, :cond_39

    .line 864
    invoke-virtual {v1}, Lcom/google/android/libraries/places/api/model/Place;->getWebsiteUri()Landroid/net/Uri;

    .line 867
    move-result-object v5

    .line 868
    if-eqz v5, :cond_2f

    .line 870
    invoke-virtual {v5}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    .line 873
    move-result-object v5

    .line 874
    goto :goto_10

    .line 875
    :cond_2f
    move-object/from16 v5, v16

    .line 877
    :goto_10
    invoke-static {v3, v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzl(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 880
    iget-object v3, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzt:Landroid/widget/ImageView;

    .line 882
    if-eqz v3, :cond_38

    .line 884
    invoke-virtual {v1}, Lcom/google/android/libraries/places/api/model/Place;->getWebsiteUri()Landroid/net/Uri;

    .line 887
    move-result-object v5

    .line 888
    if-eqz v5, :cond_30

    .line 890
    invoke-virtual {v5}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 893
    move-result-object v5

    .line 894
    goto :goto_11

    .line 895
    :cond_30
    move-object/from16 v5, v16

    .line 897
    :goto_11
    invoke-static {v3, v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzl(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 900
    iget-object v3, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzs:Landroid/widget/TextView;

    .line 902
    if-eqz v3, :cond_37

    .line 904
    new-instance v5, Lcom/google/android/libraries/places/widget/internal/placedetails/zzah;

    .line 906
    invoke-direct {v5, v0, v1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzah;-><init>(Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;Lcom/google/android/libraries/places/api/model/Place;)V

    .line 909
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 912
    iget-object v3, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzs:Landroid/widget/TextView;

    .line 914
    if-eqz v3, :cond_36

    .line 916
    invoke-static {v3}, Lcom/google/android/libraries/places/internal/zzol;->zzb(Landroid/view/View;)V

    .line 919
    iget-object v3, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzw:Landroid/widget/TextView;

    .line 921
    if-eqz v3, :cond_35

    .line 923
    invoke-virtual {v1}, Lcom/google/android/libraries/places/api/model/Place;->getPlusCode()Lcom/google/android/libraries/places/api/model/PlusCode;

    .line 926
    move-result-object v4

    .line 927
    if-eqz v4, :cond_31

    .line 929
    invoke-virtual {v4}, Lcom/google/android/libraries/places/api/model/PlusCode;->getCompoundCode()Ljava/lang/String;

    .line 932
    move-result-object v4

    .line 933
    goto :goto_12

    .line 934
    :cond_31
    move-object/from16 v4, v16

    .line 936
    :goto_12
    invoke-static {v3, v4}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzl(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 939
    iget-object v3, v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzx:Landroid/widget/ImageView;

    .line 941
    if-eqz v3, :cond_34

    .line 943
    invoke-virtual {v1}, Lcom/google/android/libraries/places/api/model/Place;->getPlusCode()Lcom/google/android/libraries/places/api/model/PlusCode;

    .line 946
    move-result-object v1

    .line 947
    if-eqz v1, :cond_32

    .line 949
    invoke-virtual {v1}, Lcom/google/android/libraries/places/api/model/PlusCode;->getCompoundCode()Ljava/lang/String;

    .line 952
    move-result-object v1

    .line 953
    goto :goto_13

    .line 954
    :cond_32
    move-object/from16 v1, v16

    .line 956
    :goto_13
    invoke-static {v3, v1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzl(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 959
    if-eqz v2, :cond_33

    .line 961
    new-instance v1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzai;

    .line 963
    invoke-direct {v1, v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzai;-><init>(Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;)V

    .line 966
    invoke-virtual {v2, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 969
    return-void

    .line 970
    :cond_33
    invoke-direct {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzj()V

    .line 973
    return-void

    .line 974
    :cond_34
    const-string v1, "plusCodeIcon"

    .line 976
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 979
    throw v16

    .line 980
    :cond_35
    const-string v1, "plusCodeText"

    .line 982
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 985
    throw v16

    .line 986
    :cond_36
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 989
    throw v16

    .line 990
    :cond_37
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 993
    throw v16

    .line 994
    :cond_38
    const-string v1, "websiteIcon"

    .line 996
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 999
    throw v16

    .line 1000
    :cond_39
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 1003
    throw v16

    .line 1004
    :cond_3a
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 1007
    throw v16

    .line 1008
    :cond_3b
    const-string v1, "phoneIcon"

    .line 1010
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 1013
    throw v16

    .line 1014
    :cond_3c
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 1017
    throw v16

    .line 1018
    :cond_3d
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 1021
    throw v16

    .line 1022
    :cond_3e
    const-string v1, "openHoursIcon"

    .line 1024
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 1027
    throw v16

    .line 1028
    :cond_3f
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 1031
    throw v16

    .line 1032
    :cond_40
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 1035
    throw v16

    .line 1036
    :cond_41
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 1039
    throw v16

    .line 1040
    :cond_42
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 1043
    throw v16

    .line 1044
    :cond_43
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 1047
    throw v16

    .line 1048
    :cond_44
    const-string v1, "addressIcon"

    .line 1050
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 1053
    throw v16

    .line 1054
    :cond_45
    const-string v1, "addressText"

    .line 1056
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 1059
    throw v16

    .line 1060
    :cond_46
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 1063
    throw v16

    .line 1064
    :cond_47
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 1067
    throw v16

    .line 1068
    :cond_48
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 1071
    throw v16

    .line 1072
    :cond_49
    invoke-static {v10}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 1075
    throw v16

    .line 1076
    :cond_4a
    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 1079
    throw v16

    .line 1080
    :cond_4b
    move-object/from16 v16, v3

    .line 1082
    const-string v1, "consumerAlertViewController"

    .line 1084
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 1087
    throw v16
.end method

.method private final zzi(Landroid/net/Uri;)V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 3
    const-string v1, "android.intent.action.VIEW"

    .line 5
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {v0, p1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 11
    :try_start_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    return-void

    .line 19
    :catch_0
    new-instance p1, Lcom/google/android/libraries/places/internal/zzph;

    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 24
    move-result-object v0

    .line 25
    const-string v1, "requireContext(...)"

    .line 27
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzf()I

    .line 33
    move-result v1

    .line 34
    invoke-direct {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzph;-><init>(Landroid/content/Context;I)V

    .line 37
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 40
    return-void
.end method

.method private final zzj()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzb:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zzh()V

    .line 8
    return-void

    .line 9
    :cond_0
    const-string v0, "viewModel"

    .line 11
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 14
    const/4 v0, 0x0

    .line 15
    throw v0
.end method

.method private static final zzk(Lcom/google/android/libraries/places/api/model/Place;Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;Landroid/view/View;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Place;->getInternationalPhoneNumber()Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    move-result-object p0

    .line 9
    const-string p2, "tel:"

    .line 11
    invoke-virtual {p2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 18
    move-result-object p0

    .line 19
    new-instance p2, Landroid/content/Intent;

    .line 21
    const-string v0, "android.intent.action.DIAL"

    .line 23
    invoke-direct {p2, v0, p0}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 26
    :try_start_0
    invoke-virtual {p1, p2}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    :catch_0
    return-void
.end method

.method private static final zzl(Landroid/view/View;Ljava/lang/CharSequence;)V
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_2

    .line 3
    invoke-static {p1}, Lkotlin/text/StringsKt;->O3(Ljava/lang/CharSequence;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    instance-of v0, p0, Landroid/widget/TextView;

    .line 12
    if-eqz v0, :cond_1

    .line 14
    move-object v0, p0

    .line 15
    check-cast v0, Landroid/widget/TextView;

    .line 17
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 20
    :cond_1
    const/4 p1, 0x0

    .line 21
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 24
    return-void

    .line 25
    :cond_2
    :goto_0
    const/16 p1, 0x8

    .line 27
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 30
    return-void
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 3
    .param p1    # Landroid/os/Bundle;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 4
    new-instance p1, Landroidx/lifecycle/k2;

    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireParentFragment()Landroidx/fragment/app/Fragment;

    .line 9
    move-result-object v0

    .line 10
    const-string v1, "requireParentFragment(...)"

    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireActivity()Landroidx/fragment/app/FragmentActivity;

    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 22
    move-result-object v1

    .line 23
    const-string v2, "getApplication(...)"

    .line 25
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    invoke-static {v1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzau;->zza(Landroid/app/Application;)Landroidx/lifecycle/k2$c;

    .line 31
    move-result-object v1

    .line 32
    invoke-direct {p1, v0, v1}, Landroidx/lifecycle/k2;-><init>(Landroidx/lifecycle/o2;Landroidx/lifecycle/k2$c;)V

    .line 35
    const-class v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 37
    invoke-virtual {p1, v0}, Landroidx/lifecycle/k2;->c(Ljava/lang/Class;)Landroidx/lifecycle/g2;

    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 43
    iput-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzb:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 45
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 3
    .param p1    # Landroid/view/LayoutInflater;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string p3, "inflater"

    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireArguments()Landroid/os/Bundle;

    .line 9
    move-result-object p3

    .line 10
    const-string v0, "arg-opening-hours-requested"

    .line 12
    invoke-virtual {p3, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 15
    move-result p3

    .line 16
    sget-object v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zza:[Lkotlin/reflect/KProperty;

    .line 18
    const/4 v1, 0x1

    .line 19
    aget-object v1, v0, v1

    .line 21
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 24
    move-result-object p3

    .line 25
    iget-object v2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzd:Lkotlin/properties/ReadWriteProperty;

    .line 27
    invoke-interface {v2, p0, v1, p3}, Lkotlin/properties/ReadWriteProperty;->b(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V

    .line 30
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireArguments()Landroid/os/Bundle;

    .line 33
    move-result-object p3

    .line 34
    const-string v1, "arg-theme-res-id"

    .line 36
    invoke-virtual {p3, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 39
    move-result p3

    .line 40
    const/4 v1, 0x0

    .line 41
    aget-object v0, v0, v1

    .line 43
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    move-result-object p3

    .line 47
    iget-object v2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzc:Lkotlin/properties/ReadWriteProperty;

    .line 49
    invoke-interface {v2, p0, v0, p3}, Lkotlin/properties/ReadWriteProperty;->b(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V

    .line 52
    new-instance p3, Landroid/view/ContextThemeWrapper;

    .line 54
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 57
    move-result-object v0

    .line 58
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzf()I

    .line 61
    move-result v2

    .line 62
    invoke-direct {p3, v0, v2}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 65
    invoke-virtual {p1, p3}, Landroid/view/LayoutInflater;->cloneInContext(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 68
    move-result-object p1

    .line 69
    sget p3, Lcom/google/android/libraries/places/R$layout;->place_details_overview_fragment:I

    .line 71
    invoke-virtual {p1, p3, p2, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 74
    move-result-object p1

    .line 75
    const-string p2, "inflate(...)"

    .line 77
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    return-object p1
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "view"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/Fragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 9
    sget p2, Lcom/google/android/libraries/places/R$id;->ev_charging_options:I

    .line 11
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 17
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzf:Landroidx/recyclerview/widget/RecyclerView;

    .line 19
    sget p2, Lcom/google/android/libraries/places/R$id;->ev_chargers_availability_last_updated:I

    .line 21
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 24
    move-result-object p2

    .line 25
    check-cast p2, Landroid/widget/TextView;

    .line 27
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzg:Landroid/widget/TextView;

    .line 29
    sget p2, Lcom/google/android/libraries/places/R$id;->fuel_options:I

    .line 31
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 34
    move-result-object p2

    .line 35
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 37
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzh:Landroidx/recyclerview/widget/RecyclerView;

    .line 39
    sget p2, Lcom/google/android/libraries/places/R$id;->stale_fuel_prices_message:I

    .line 41
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 44
    move-result-object p2

    .line 45
    check-cast p2, Landroid/widget/TextView;

    .line 47
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzi:Landroid/widget/TextView;

    .line 49
    sget p2, Lcom/google/android/libraries/places/R$id;->type_specific_info_divider:I

    .line 51
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 54
    move-result-object p2

    .line 55
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzj:Landroid/view/View;

    .line 57
    sget p2, Lcom/google/android/libraries/places/R$id;->address_text:I

    .line 59
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 62
    move-result-object p2

    .line 63
    check-cast p2, Landroid/widget/TextView;

    .line 65
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzk:Landroid/widget/TextView;

    .line 67
    sget p2, Lcom/google/android/libraries/places/R$id;->address_icon:I

    .line 69
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 72
    move-result-object p2

    .line 73
    check-cast p2, Landroid/widget/ImageView;

    .line 75
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzl:Landroid/widget/ImageView;

    .line 77
    sget p2, Lcom/google/android/libraries/places/R$id;->phone_text:I

    .line 79
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 82
    move-result-object p2

    .line 83
    check-cast p2, Landroid/widget/TextView;

    .line 85
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzu:Landroid/widget/TextView;

    .line 87
    sget p2, Lcom/google/android/libraries/places/R$id;->phone_icon:I

    .line 89
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 92
    move-result-object p2

    .line 93
    check-cast p2, Landroid/widget/ImageView;

    .line 95
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzv:Landroid/widget/ImageView;

    .line 97
    sget p2, Lcom/google/android/libraries/places/R$id;->website_text:I

    .line 99
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 102
    move-result-object p2

    .line 103
    check-cast p2, Landroid/widget/TextView;

    .line 105
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzs:Landroid/widget/TextView;

    .line 107
    sget p2, Lcom/google/android/libraries/places/R$id;->website_icon:I

    .line 109
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 112
    move-result-object p2

    .line 113
    check-cast p2, Landroid/widget/ImageView;

    .line 115
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzt:Landroid/widget/ImageView;

    .line 117
    sget p2, Lcom/google/android/libraries/places/R$id;->plus_code_text:I

    .line 119
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 122
    move-result-object p2

    .line 123
    check-cast p2, Landroid/widget/TextView;

    .line 125
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzw:Landroid/widget/TextView;

    .line 127
    sget p2, Lcom/google/android/libraries/places/R$id;->plus_code_icon:I

    .line 129
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 132
    move-result-object p2

    .line 133
    check-cast p2, Landroid/widget/ImageView;

    .line 135
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzx:Landroid/widget/ImageView;

    .line 137
    sget p2, Lcom/google/android/libraries/places/R$id;->open_status:I

    .line 139
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 142
    move-result-object p2

    .line 143
    check-cast p2, Landroid/widget/TextView;

    .line 145
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzm:Landroid/widget/TextView;

    .line 147
    sget p2, Lcom/google/android/libraries/places/R$id;->open_status_and_time_spacer:I

    .line 149
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 152
    move-result-object p2

    .line 153
    check-cast p2, Landroid/widget/TextView;

    .line 155
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzn:Landroid/widget/TextView;

    .line 157
    sget p2, Lcom/google/android/libraries/places/R$id;->next_open_or_close_time:I

    .line 159
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 162
    move-result-object p2

    .line 163
    check-cast p2, Landroid/widget/TextView;

    .line 165
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzo:Landroid/widget/TextView;

    .line 167
    sget p2, Lcom/google/android/libraries/places/R$id;->expand_open_hours:I

    .line 169
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 172
    move-result-object p2

    .line 173
    check-cast p2, Landroid/widget/ImageView;

    .line 175
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzp:Landroid/widget/ImageView;

    .line 177
    sget p2, Lcom/google/android/libraries/places/R$id;->expanded_open_hours:I

    .line 179
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 182
    move-result-object p2

    .line 183
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 185
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzq:Landroidx/recyclerview/widget/RecyclerView;

    .line 187
    sget p2, Lcom/google/android/libraries/places/R$id;->open_hours_icon:I

    .line 189
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 192
    move-result-object p2

    .line 193
    check-cast p2, Landroid/widget/ImageView;

    .line 195
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzr:Landroid/widget/ImageView;

    .line 197
    new-instance p2, Lcom/google/android/libraries/places/widget/internal/placedetails/zzr;

    .line 199
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 202
    move-result-object v0

    .line 203
    const-string v1, "requireContext(...)"

    .line 205
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 208
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzf()I

    .line 211
    move-result v1

    .line 212
    invoke-direct {p2, v0, v1, p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzr;-><init>(Landroid/content/Context;ILandroid/view/View;)V

    .line 215
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zze:Lcom/google/android/libraries/places/widget/internal/placedetails/zzr;

    .line 217
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;->zzb:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 219
    if-eqz p1, :cond_0

    .line 221
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zza()Landroidx/lifecycle/v0;

    .line 224
    move-result-object p1

    .line 225
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/o0;

    .line 228
    move-result-object p2

    .line 229
    new-instance v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzal;

    .line 231
    invoke-direct {v0, p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzal;-><init>(Ljava/lang/Object;)V

    .line 234
    new-instance v1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzam;

    .line 236
    invoke-direct {v1, v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzam;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 239
    invoke-virtual {p1, p2, v1}, Landroidx/lifecycle/v0;->k(Landroidx/lifecycle/o0;Landroidx/lifecycle/c1;)V

    .line 242
    return-void

    .line 243
    :cond_0
    const-string p1, "viewModel"

    .line 245
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 248
    const/4 p1, 0x0

    .line 249
    throw p1
.end method
