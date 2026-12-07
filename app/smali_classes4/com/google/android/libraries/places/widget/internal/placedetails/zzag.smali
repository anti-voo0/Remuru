.class public final Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# static fields
.field public static final zza:Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;-><init>()V

    .line 6
    sput-object v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;->zza:Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static final zza(Lcom/google/android/libraries/places/api/model/Place;Landroid/content/Context;I)I
    .locals 3
    .param p0    # Lcom/google/android/libraries/places/api/model/Place;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "context"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 14
    move-result-object v0

    .line 15
    sget v1, Lcom/google/android/libraries/places/R$color;->places_color_on_surface_variant:I

    .line 17
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v0, v1, v2}, Landroid/content/res/Resources;->getColor(ILandroid/content/res/Resources$Theme;)I

    .line 24
    move-result v0

    .line 25
    sget-object v1, Lcom/google/android/libraries/places/R$styleable;->PlacesMaterialThemeAttrs:[I

    .line 27
    const-string v2, "PlacesMaterialThemeAttrs"

    .line 29
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    invoke-virtual {p1, p2, v1}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 35
    move-result-object p1

    .line 36
    invoke-static {p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;->zzi(Lcom/google/android/libraries/places/api/model/Place;)Lcom/google/android/libraries/places/widget/internal/placedetails/zzae;

    .line 39
    move-result-object p0

    .line 40
    sget-object p2, Lcom/google/android/libraries/places/widget/internal/placedetails/zzaf;->zza:[I

    .line 42
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 45
    move-result p0

    .line 46
    aget p0, p2, p0

    .line 48
    packed-switch p0, :pswitch_data_0

    .line 51
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 53
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 56
    throw p0

    .line 57
    :pswitch_0
    sget p0, Lcom/google/android/libraries/places/R$styleable;->PlacesMaterialThemeAttrs_placesColorOnSurfaceVariant:I

    .line 59
    goto :goto_0

    .line 60
    :pswitch_1
    sget p0, Lcom/google/android/libraries/places/R$styleable;->PlacesMaterialThemeAttrs_placesColorNegative:I

    .line 62
    goto :goto_0

    .line 63
    :pswitch_2
    sget p0, Lcom/google/android/libraries/places/R$styleable;->PlacesMaterialThemeAttrs_placesColorPositive:I

    .line 65
    :goto_0
    invoke-virtual {p1, p0, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 68
    move-result p0

    .line 69
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 72
    return p0

    .line 48
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2
        :pswitch_1
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final zzb(Lcom/google/android/libraries/places/api/model/Place;Ljava/time/Instant;Landroid/content/Context;)Ljava/lang/String;
    .locals 5
    .param p0    # Lcom/google/android/libraries/places/api/model/Place;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/time/Instant;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "context"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Place;->getCurrentOpeningHours()Lcom/google/android/libraries/places/api/model/OpeningHours;

    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 18
    invoke-virtual {v0}, Lcom/google/android/libraries/places/api/model/OpeningHours;->zzc()Ljava/time/Instant;

    .line 21
    move-result-object v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v0, v1

    .line 24
    :goto_0
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Place;->getCurrentOpeningHours()Lcom/google/android/libraries/places/api/model/OpeningHours;

    .line 27
    move-result-object v2

    .line 28
    if-eqz v2, :cond_1

    .line 30
    invoke-virtual {v2}, Lcom/google/android/libraries/places/api/model/OpeningHours;->zzb()Ljava/time/Instant;

    .line 33
    move-result-object v2

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move-object v2, v1

    .line 36
    :goto_1
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Place;->getUtcOffsetMinutes()Ljava/lang/Integer;

    .line 39
    move-result-object v3

    .line 40
    if-eqz v3, :cond_6

    .line 42
    if-nez p1, :cond_2

    .line 44
    return-object v1

    .line 45
    :cond_2
    invoke-static {p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;->zzi(Lcom/google/android/libraries/places/api/model/Place;)Lcom/google/android/libraries/places/widget/internal/placedetails/zzae;

    .line 48
    move-result-object v3

    .line 49
    sget-object v4, Lcom/google/android/libraries/places/widget/internal/placedetails/zzae;->zzb:Lcom/google/android/libraries/places/widget/internal/placedetails/zzae;

    .line 51
    if-ne v3, v4, :cond_4

    .line 53
    if-eqz v0, :cond_4

    .line 55
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Place;->getUtcOffsetMinutes()Ljava/lang/Integer;

    .line 58
    move-result-object v1

    .line 59
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 62
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 65
    move-result v1

    .line 66
    invoke-static {v0, v1, p1, p2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;->zzg(Ljava/time/Instant;ILjava/time/Instant;Landroid/content/Context;)Ljava/lang/String;

    .line 69
    move-result-object p1

    .line 70
    if-nez p1, :cond_3

    .line 72
    sget p1, Lcom/google/android/libraries/places/R$string;->place_details_next_close_time:I

    .line 74
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Place;->getUtcOffsetMinutes()Ljava/lang/Integer;

    .line 77
    move-result-object p0

    .line 78
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 81
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 84
    move-result p0

    .line 85
    invoke-static {v0, p0, p2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;->zzh(Ljava/time/Instant;ILandroid/content/Context;)Ljava/lang/String;

    .line 88
    move-result-object p0

    .line 89
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 92
    move-result-object p0

    .line 93
    invoke-virtual {p2, p1, p0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 96
    move-result-object p0

    .line 97
    return-object p0

    .line 98
    :cond_3
    sget v1, Lcom/google/android/libraries/places/R$string;->place_details_next_close_time_and_day:I

    .line 100
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Place;->getUtcOffsetMinutes()Ljava/lang/Integer;

    .line 103
    move-result-object p0

    .line 104
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 107
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 110
    move-result p0

    .line 111
    invoke-static {v0, p0, p2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;->zzh(Ljava/time/Instant;ILandroid/content/Context;)Ljava/lang/String;

    .line 114
    move-result-object p0

    .line 115
    filled-new-array {p0, p1}, [Ljava/lang/Object;

    .line 118
    move-result-object p0

    .line 119
    invoke-virtual {p2, v1, p0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 122
    move-result-object p0

    .line 123
    return-object p0

    .line 124
    :cond_4
    invoke-static {p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;->zzi(Lcom/google/android/libraries/places/api/model/Place;)Lcom/google/android/libraries/places/widget/internal/placedetails/zzae;

    .line 127
    move-result-object v0

    .line 128
    sget-object v3, Lcom/google/android/libraries/places/widget/internal/placedetails/zzae;->zzd:Lcom/google/android/libraries/places/widget/internal/placedetails/zzae;

    .line 130
    if-ne v0, v3, :cond_6

    .line 132
    if-eqz v2, :cond_6

    .line 134
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Place;->getUtcOffsetMinutes()Ljava/lang/Integer;

    .line 137
    move-result-object v0

    .line 138
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 141
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 144
    move-result v0

    .line 145
    invoke-static {v2, v0, p1, p2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;->zzg(Ljava/time/Instant;ILjava/time/Instant;Landroid/content/Context;)Ljava/lang/String;

    .line 148
    move-result-object p1

    .line 149
    if-nez p1, :cond_5

    .line 151
    sget p1, Lcom/google/android/libraries/places/R$string;->place_details_next_open_time:I

    .line 153
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Place;->getUtcOffsetMinutes()Ljava/lang/Integer;

    .line 156
    move-result-object p0

    .line 157
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 160
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 163
    move-result p0

    .line 164
    invoke-static {v2, p0, p2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;->zzh(Ljava/time/Instant;ILandroid/content/Context;)Ljava/lang/String;

    .line 167
    move-result-object p0

    .line 168
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 171
    move-result-object p0

    .line 172
    invoke-virtual {p2, p1, p0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 175
    move-result-object p0

    .line 176
    return-object p0

    .line 177
    :cond_5
    sget v0, Lcom/google/android/libraries/places/R$string;->place_details_next_open_time_and_day:I

    .line 179
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Place;->getUtcOffsetMinutes()Ljava/lang/Integer;

    .line 182
    move-result-object p0

    .line 183
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 186
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 189
    move-result p0

    .line 190
    invoke-static {v2, p0, p2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;->zzh(Ljava/time/Instant;ILandroid/content/Context;)Ljava/lang/String;

    .line 193
    move-result-object p0

    .line 194
    filled-new-array {p0, p1}, [Ljava/lang/Object;

    .line 197
    move-result-object p0

    .line 198
    invoke-virtual {p2, v0, p0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 201
    move-result-object p0

    .line 202
    return-object p0

    .line 203
    :cond_6
    return-object v1
.end method

.method public static final zzc(Lcom/google/android/libraries/places/api/model/Place;Landroid/content/Context;)Ljava/lang/String;
    .locals 1
    .param p0    # Lcom/google/android/libraries/places/api/model/Place;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "context"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-static {p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;->zzi(Lcom/google/android/libraries/places/api/model/Place;)Lcom/google/android/libraries/places/widget/internal/placedetails/zzae;

    .line 14
    move-result-object p0

    .line 15
    sget-object v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzaf;->zza:[I

    .line 17
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 20
    move-result p0

    .line 21
    aget p0, v0, p0

    .line 23
    const/4 v0, 0x1

    .line 24
    if-eq p0, v0, :cond_4

    .line 26
    const/4 v0, 0x2

    .line 27
    if-eq p0, v0, :cond_3

    .line 29
    const/4 v0, 0x3

    .line 30
    if-eq p0, v0, :cond_2

    .line 32
    const/4 v0, 0x4

    .line 33
    if-eq p0, v0, :cond_1

    .line 35
    const/4 v0, 0x5

    .line 36
    if-eq p0, v0, :cond_0

    .line 38
    const/4 p0, 0x0

    .line 39
    return-object p0

    .line 40
    :cond_0
    sget p0, Lcom/google/android/libraries/places/R$string;->place_details_opening_status_open_permanently_closed:I

    .line 42
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 45
    move-result-object p0

    .line 46
    return-object p0

    .line 47
    :cond_1
    sget p0, Lcom/google/android/libraries/places/R$string;->place_details_opening_status_open_temporarily_closed:I

    .line 49
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 52
    move-result-object p0

    .line 53
    return-object p0

    .line 54
    :cond_2
    sget p0, Lcom/google/android/libraries/places/R$string;->place_details_opening_status_open_24_hours:I

    .line 56
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    move-result-object p0

    .line 60
    return-object p0

    .line 61
    :cond_3
    sget p0, Lcom/google/android/libraries/places/R$string;->place_details_opening_status_closed:I

    .line 63
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 66
    move-result-object p0

    .line 67
    return-object p0

    .line 68
    :cond_4
    sget p0, Lcom/google/android/libraries/places/R$string;->place_details_opening_status_open:I

    .line 70
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 73
    move-result-object p0

    .line 74
    return-object p0
.end method

.method private static final zzd(Lcom/google/android/libraries/places/api/model/Place;)Z
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Place;->getCurrentOpeningHours()Lcom/google/android/libraries/places/api/model/OpeningHours;

    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_0

    .line 8
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/OpeningHours;->getPeriods()Ljava/util/List;

    .line 11
    move-result-object p0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p0, v0

    .line 14
    :goto_0
    if-eqz p0, :cond_1

    .line 16
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->p5(Ljava/util/List;)Ljava/lang/Object;

    .line 19
    move-result-object p0

    .line 20
    check-cast p0, Lcom/google/android/libraries/places/api/model/Period;

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move-object p0, v0

    .line 24
    :goto_1
    const/4 v1, 0x1

    .line 25
    const/4 v2, 0x0

    .line 26
    if-eqz p0, :cond_2

    .line 28
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Period;->getOpen()Lcom/google/android/libraries/places/api/model/TimeOfWeek;

    .line 31
    move-result-object v3

    .line 32
    if-eqz v3, :cond_2

    .line 34
    invoke-virtual {v3}, Lcom/google/android/libraries/places/api/model/TimeOfWeek;->getTime()Lcom/google/android/libraries/places/api/model/LocalTime;

    .line 37
    move-result-object v3

    .line 38
    if-eqz v3, :cond_2

    .line 40
    invoke-virtual {v3}, Lcom/google/android/libraries/places/api/model/LocalTime;->getHours()I

    .line 43
    move-result v3

    .line 44
    if-nez v3, :cond_2

    .line 46
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Period;->getOpen()Lcom/google/android/libraries/places/api/model/TimeOfWeek;

    .line 49
    move-result-object v3

    .line 50
    if-eqz v3, :cond_2

    .line 52
    invoke-virtual {v3}, Lcom/google/android/libraries/places/api/model/TimeOfWeek;->getTime()Lcom/google/android/libraries/places/api/model/LocalTime;

    .line 55
    move-result-object v3

    .line 56
    if-eqz v3, :cond_2

    .line 58
    invoke-virtual {v3}, Lcom/google/android/libraries/places/api/model/LocalTime;->getMinutes()I

    .line 61
    move-result v3

    .line 62
    if-nez v3, :cond_2

    .line 64
    move v3, v1

    .line 65
    goto :goto_2

    .line 66
    :cond_2
    move v3, v2

    .line 67
    :goto_2
    if-eqz p0, :cond_3

    .line 69
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Period;->getClose()Lcom/google/android/libraries/places/api/model/TimeOfWeek;

    .line 72
    move-result-object v0

    .line 73
    :cond_3
    if-eqz v0, :cond_4

    .line 75
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Period;->getClose()Lcom/google/android/libraries/places/api/model/TimeOfWeek;

    .line 78
    move-result-object v0

    .line 79
    if-eqz v0, :cond_5

    .line 81
    invoke-virtual {v0}, Lcom/google/android/libraries/places/api/model/TimeOfWeek;->getTime()Lcom/google/android/libraries/places/api/model/LocalTime;

    .line 84
    move-result-object v0

    .line 85
    if-eqz v0, :cond_5

    .line 87
    invoke-virtual {v0}, Lcom/google/android/libraries/places/api/model/LocalTime;->getHours()I

    .line 90
    move-result v0

    .line 91
    const/16 v4, 0x17

    .line 93
    if-ne v0, v4, :cond_5

    .line 95
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Period;->getClose()Lcom/google/android/libraries/places/api/model/TimeOfWeek;

    .line 98
    move-result-object p0

    .line 99
    if-eqz p0, :cond_5

    .line 101
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/TimeOfWeek;->getTime()Lcom/google/android/libraries/places/api/model/LocalTime;

    .line 104
    move-result-object p0

    .line 105
    if-eqz p0, :cond_5

    .line 107
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/LocalTime;->getMinutes()I

    .line 110
    move-result p0

    .line 111
    const/16 v0, 0x3b

    .line 113
    if-ne p0, v0, :cond_5

    .line 115
    :cond_4
    move p0, v1

    .line 116
    goto :goto_3

    .line 117
    :cond_5
    move p0, v2

    .line 118
    :goto_3
    if-eqz v3, :cond_6

    .line 120
    if-eqz p0, :cond_6

    .line 122
    return v1

    .line 123
    :cond_6
    return v2
.end method

.method private static final zze(Ljava/time/OffsetDateTime;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/time/OffsetDateTime;->getHour()I

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Ljava/time/OffsetDateTime;->getMinute()I

    .line 10
    move-result p0

    .line 11
    if-nez p0, :cond_0

    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method private static final zzf(Ljava/time/Instant;I)Ljava/time/OffsetDateTime;
    .locals 1

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x3c

    .line 3
    invoke-static {p1}, Ljava/time/ZoneOffset;->ofTotalSeconds(I)Ljava/time/ZoneOffset;

    .line 6
    move-result-object p1

    .line 7
    const-string v0, "ofTotalSeconds(...)"

    .line 9
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    invoke-virtual {p0, p1}, Ljava/time/Instant;->atOffset(Ljava/time/ZoneOffset;)Ljava/time/OffsetDateTime;

    .line 15
    move-result-object p0

    .line 16
    const-string p1, "atOffset(...)"

    .line 18
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    return-object p0
.end method

.method private static final zzg(Ljava/time/Instant;ILjava/time/Instant;Landroid/content/Context;)Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;->zzf(Ljava/time/Instant;I)Ljava/time/OffsetDateTime;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p2, p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;->zzf(Ljava/time/Instant;I)Ljava/time/OffsetDateTime;

    .line 8
    move-result-object p1

    .line 9
    invoke-static {p0, p2}, Ljava/time/Duration;->between(Ljava/time/temporal/Temporal;Ljava/time/temporal/Temporal;)Ljava/time/Duration;

    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Ljava/time/Duration;->abs()Ljava/time/Duration;

    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, Ljava/time/Duration;->toHours()J

    .line 20
    move-result-wide v1

    .line 21
    invoke-virtual {v0}, Ljava/time/OffsetDateTime;->getYear()I

    .line 24
    move-result p0

    .line 25
    invoke-virtual {p1}, Ljava/time/OffsetDateTime;->getYear()I

    .line 28
    move-result p2

    .line 29
    const/4 v3, 0x0

    .line 30
    if-ne p0, p2, :cond_1

    .line 32
    invoke-virtual {v0}, Ljava/time/OffsetDateTime;->getDayOfYear()I

    .line 35
    move-result p0

    .line 36
    invoke-virtual {p1}, Ljava/time/OffsetDateTime;->getDayOfYear()I

    .line 39
    move-result p1

    .line 40
    if-eq p0, p1, :cond_0

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    return-object v3

    .line 44
    :cond_1
    :goto_0
    invoke-static {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;->zze(Ljava/time/OffsetDateTime;)Z

    .line 47
    move-result p0

    .line 48
    if-eqz p0, :cond_2

    .line 50
    const-wide/16 p0, 0x18

    .line 52
    cmp-long p0, v1, p0

    .line 54
    if-gez p0, :cond_2

    .line 56
    return-object v3

    .line 57
    :cond_2
    invoke-virtual {v0}, Ljava/time/OffsetDateTime;->getDayOfWeek()Ljava/time/DayOfWeek;

    .line 60
    move-result-object p0

    .line 61
    sget-object p1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzaf;->zzb:[I

    .line 63
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 66
    move-result p0

    .line 67
    aget p0, p1, p0

    .line 69
    packed-switch p0, :pswitch_data_0

    .line 72
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 74
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 77
    throw p0

    .line 78
    :pswitch_0
    sget p0, Lcom/google/android/libraries/places/R$string;->place_details_day_of_week_sunday:I

    .line 80
    invoke-virtual {p3, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 83
    move-result-object p0

    .line 84
    return-object p0

    .line 85
    :pswitch_1
    sget p0, Lcom/google/android/libraries/places/R$string;->place_details_day_of_week_saturday:I

    .line 87
    invoke-virtual {p3, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 90
    move-result-object p0

    .line 91
    return-object p0

    .line 92
    :pswitch_2
    sget p0, Lcom/google/android/libraries/places/R$string;->place_details_day_of_week_friday:I

    .line 94
    invoke-virtual {p3, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 97
    move-result-object p0

    .line 98
    return-object p0

    .line 99
    :pswitch_3
    sget p0, Lcom/google/android/libraries/places/R$string;->place_details_day_of_week_thursday:I

    .line 101
    invoke-virtual {p3, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 104
    move-result-object p0

    .line 105
    return-object p0

    .line 106
    :pswitch_4
    sget p0, Lcom/google/android/libraries/places/R$string;->place_details_day_of_week_wednesday:I

    .line 108
    invoke-virtual {p3, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 111
    move-result-object p0

    .line 112
    return-object p0

    .line 113
    :pswitch_5
    sget p0, Lcom/google/android/libraries/places/R$string;->place_details_day_of_week_tuesday:I

    .line 115
    invoke-virtual {p3, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 118
    move-result-object p0

    .line 119
    return-object p0

    .line 120
    :pswitch_6
    sget p0, Lcom/google/android/libraries/places/R$string;->place_details_day_of_week_monday:I

    .line 122
    invoke-virtual {p3, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 125
    move-result-object p0

    .line 126
    return-object p0

    .line 69
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static final zzh(Ljava/time/Instant;ILandroid/content/Context;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;->zzf(Ljava/time/Instant;I)Ljava/time/OffsetDateTime;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 12
    move-result-object p1

    .line 13
    iget-object p1, p1, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 15
    invoke-static {p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;->zze(Ljava/time/OffsetDateTime;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    sget p0, Lcom/google/android/libraries/places/R$string;->place_details_time_midnight:I

    .line 23
    invoke-virtual {p2, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 30
    return-object p0

    .line 31
    :cond_0
    invoke-virtual {p0}, Ljava/time/OffsetDateTime;->getHour()I

    .line 34
    move-result v0

    .line 35
    const/16 v1, 0xc

    .line 37
    if-ne v0, v1, :cond_1

    .line 39
    invoke-virtual {p0}, Ljava/time/OffsetDateTime;->getMinute()I

    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_1

    .line 45
    sget p0, Lcom/google/android/libraries/places/R$string;->place_details_time_noon:I

    .line 47
    invoke-virtual {p2, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    move-result-object p0

    .line 51
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 54
    return-object p0

    .line 55
    :cond_1
    invoke-static {p2}, Landroid/text/format/DateFormat;->is24HourFormat(Landroid/content/Context;)Z

    .line 58
    move-result p2

    .line 59
    if-eqz p2, :cond_2

    .line 61
    const-string p2, "H:mm"

    .line 63
    invoke-static {p1, p2}, Landroid/text/format/DateFormat;->getBestDateTimePattern(Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    .line 66
    move-result-object p1

    .line 67
    invoke-static {p1}, Ljava/time/format/DateTimeFormatter;->ofPattern(Ljava/lang/String;)Ljava/time/format/DateTimeFormatter;

    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p0, p1}, Ljava/time/OffsetDateTime;->format(Ljava/time/format/DateTimeFormatter;)Ljava/lang/String;

    .line 74
    move-result-object p0

    .line 75
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 78
    return-object p0

    .line 79
    :cond_2
    invoke-virtual {p0}, Ljava/time/OffsetDateTime;->getMinute()I

    .line 82
    move-result p2

    .line 83
    if-nez p2, :cond_3

    .line 85
    const-string p2, "h a"

    .line 87
    invoke-static {p1, p2}, Landroid/text/format/DateFormat;->getBestDateTimePattern(Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    .line 90
    move-result-object p1

    .line 91
    goto :goto_0

    .line 92
    :cond_3
    const-string p2, "h:mm a"

    .line 94
    invoke-static {p1, p2}, Landroid/text/format/DateFormat;->getBestDateTimePattern(Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    .line 97
    move-result-object p1

    .line 98
    :goto_0
    invoke-static {p1}, Ljava/time/format/DateTimeFormatter;->ofPattern(Ljava/lang/String;)Ljava/time/format/DateTimeFormatter;

    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {p0, p1}, Ljava/time/OffsetDateTime;->format(Ljava/time/format/DateTimeFormatter;)Ljava/lang/String;

    .line 105
    move-result-object p0

    .line 106
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 109
    return-object p0
.end method

.method private static final zzi(Lcom/google/android/libraries/places/api/model/Place;)Lcom/google/android/libraries/places/widget/internal/placedetails/zzae;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Place;->getBusinessStatus()Lcom/google/android/libraries/places/api/model/Place$BusinessStatus;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/google/android/libraries/places/api/model/Place$BusinessStatus;->CLOSED_PERMANENTLY:Lcom/google/android/libraries/places/api/model/Place$BusinessStatus;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    sget-object p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzae;->zzf:Lcom/google/android/libraries/places/widget/internal/placedetails/zzae;

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Place;->getBusinessStatus()Lcom/google/android/libraries/places/api/model/Place$BusinessStatus;

    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Lcom/google/android/libraries/places/api/model/Place$BusinessStatus;->CLOSED_TEMPORARILY:Lcom/google/android/libraries/places/api/model/Place$BusinessStatus;

    .line 18
    if-ne v0, v1, :cond_1

    .line 20
    sget-object p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzae;->zze:Lcom/google/android/libraries/places/widget/internal/placedetails/zzae;

    .line 22
    return-object p0

    .line 23
    :cond_1
    invoke-static {p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;->zzd(Lcom/google/android/libraries/places/api/model/Place;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 29
    sget-object p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzae;->zzc:Lcom/google/android/libraries/places/widget/internal/placedetails/zzae;

    .line 31
    return-object p0

    .line 32
    :cond_2
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Place;->getCurrentOpeningHours()Lcom/google/android/libraries/places/api/model/OpeningHours;

    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_3

    .line 38
    invoke-virtual {v0}, Lcom/google/android/libraries/places/api/model/OpeningHours;->zza()Ljava/lang/Boolean;

    .line 41
    move-result-object v0

    .line 42
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 44
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_3

    .line 50
    sget-object p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzae;->zzb:Lcom/google/android/libraries/places/widget/internal/placedetails/zzae;

    .line 52
    return-object p0

    .line 53
    :cond_3
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Place;->getCurrentOpeningHours()Lcom/google/android/libraries/places/api/model/OpeningHours;

    .line 56
    move-result-object p0

    .line 57
    if-eqz p0, :cond_4

    .line 59
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/OpeningHours;->zza()Ljava/lang/Boolean;

    .line 62
    move-result-object p0

    .line 63
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 65
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    move-result p0

    .line 69
    if-eqz p0, :cond_4

    .line 71
    sget-object p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzae;->zzd:Lcom/google/android/libraries/places/widget/internal/placedetails/zzae;

    .line 73
    return-object p0

    .line 74
    :cond_4
    sget-object p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzae;->zza:Lcom/google/android/libraries/places/widget/internal/placedetails/zzae;

    .line 76
    return-object p0
.end method
