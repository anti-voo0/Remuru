.class public final Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# instance fields
.field private final zza:Landroid/view/View;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzb:Landroid/content/Context;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzc:I

.field private final zzd:Lcom/google/android/libraries/places/internal/zzed;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final zze:Lcom/google/android/libraries/places/widget/internal/placedetails/zzab;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzf:Landroid/widget/TextView;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzg:Landroid/view/View;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzh:Landroid/widget/LinearLayout;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzi:Landroid/widget/TextView;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzj:Landroid/widget/TextView;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzk:Landroid/widget/TextView;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzl:Landroid/widget/ImageView;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzm:Landroid/widget/TextView;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzn:Landroid/widget/TextView;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzo:Landroid/widget/TextView;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzp:Landroid/widget/TextView;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzq:Landroid/widget/TextView;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzr:Landroid/widget/TextView;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzs:Landroid/view/View;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/view/View;Landroid/content/Context;ILcom/google/android/libraries/places/internal/zzed;Lcom/google/android/libraries/places/widget/internal/placedetails/zzab;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param
    .param p4    # Lcom/google/android/libraries/places/internal/zzed;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lcom/google/android/libraries/places/widget/internal/placedetails/zzab;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "view"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "context"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "widget"

    .line 13
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    iput-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zza:Landroid/view/View;

    .line 21
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzb:Landroid/content/Context;

    .line 23
    iput p3, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzc:I

    .line 25
    iput-object p4, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzd:Lcom/google/android/libraries/places/internal/zzed;

    .line 27
    iput-object p5, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zze:Lcom/google/android/libraries/places/widget/internal/placedetails/zzab;

    .line 29
    sget p2, Lcom/google/android/libraries/places/R$id;->place_rating:I

    .line 31
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 34
    move-result-object p2

    .line 35
    const-string p3, "findViewById(...)"

    .line 37
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    check-cast p2, Landroid/widget/TextView;

    .line 42
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzf:Landroid/widget/TextView;

    .line 44
    sget p2, Lcom/google/android/libraries/places/R$id;->rating_stars:I

    .line 46
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    move-result-object p2

    .line 50
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzg:Landroid/view/View;

    .line 55
    sget p2, Lcom/google/android/libraries/places/R$id;->place_rating_container:I

    .line 57
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 60
    move-result-object p2

    .line 61
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    check-cast p2, Landroid/widget/LinearLayout;

    .line 66
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzh:Landroid/widget/LinearLayout;

    .line 68
    sget p2, Lcom/google/android/libraries/places/R$id;->place_rating_count:I

    .line 70
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 73
    move-result-object p2

    .line 74
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    check-cast p2, Landroid/widget/TextView;

    .line 79
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzi:Landroid/widget/TextView;

    .line 81
    sget p2, Lcom/google/android/libraries/places/R$id;->place_type:I

    .line 83
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 86
    move-result-object p2

    .line 87
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    check-cast p2, Landroid/widget/TextView;

    .line 92
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzj:Landroid/widget/TextView;

    .line 94
    sget p2, Lcom/google/android/libraries/places/R$id;->place_price:I

    .line 96
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 99
    move-result-object p2

    .line 100
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    check-cast p2, Landroid/widget/TextView;

    .line 105
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzk:Landroid/widget/TextView;

    .line 107
    sget p2, Lcom/google/android/libraries/places/R$id;->wheelchair_accessibility_icon:I

    .line 109
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 112
    move-result-object p2

    .line 113
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 116
    check-cast p2, Landroid/widget/ImageView;

    .line 118
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzl:Landroid/widget/ImageView;

    .line 120
    sget p2, Lcom/google/android/libraries/places/R$id;->place_wheelchair_icon_label:I

    .line 122
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 125
    move-result-object p2

    .line 126
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 129
    check-cast p2, Landroid/widget/TextView;

    .line 131
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzm:Landroid/widget/TextView;

    .line 133
    sget p2, Lcom/google/android/libraries/places/R$id;->place_type_price_spacer:I

    .line 135
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 138
    move-result-object p2

    .line 139
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 142
    check-cast p2, Landroid/widget/TextView;

    .line 144
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzn:Landroid/widget/TextView;

    .line 146
    sget p2, Lcom/google/android/libraries/places/R$id;->place_price_a11y_spacer:I

    .line 148
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 151
    move-result-object p2

    .line 152
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 155
    check-cast p2, Landroid/widget/TextView;

    .line 157
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzo:Landroid/widget/TextView;

    .line 159
    sget p2, Lcom/google/android/libraries/places/R$id;->place_open_status:I

    .line 161
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 164
    move-result-object p2

    .line 165
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 168
    check-cast p2, Landroid/widget/TextView;

    .line 170
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzp:Landroid/widget/TextView;

    .line 172
    sget p2, Lcom/google/android/libraries/places/R$id;->place_open_status_and_time_spacer:I

    .line 174
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 177
    move-result-object p2

    .line 178
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 181
    check-cast p2, Landroid/widget/TextView;

    .line 183
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzq:Landroid/widget/TextView;

    .line 185
    sget p2, Lcom/google/android/libraries/places/R$id;->place_next_open_or_close_time:I

    .line 187
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 190
    move-result-object p2

    .line 191
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 194
    check-cast p2, Landroid/widget/TextView;

    .line 196
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzr:Landroid/widget/TextView;

    .line 198
    sget p2, Lcom/google/android/libraries/places/R$id;->open_in_maps:I

    .line 200
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 203
    move-result-object p1

    .line 204
    invoke-static {p1, p3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 207
    iput-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzs:Landroid/view/View;

    .line 209
    return-void
.end method

.method public static final synthetic zzd(Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;Landroid/content/Intent;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzh(Landroid/content/Intent;)V

    .line 4
    return-void
.end method

.method public static final synthetic zze(Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;Lcom/google/android/libraries/places/api/model/Place;)Landroid/content/Intent;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzi(Lcom/google/android/libraries/places/api/model/Place;)Landroid/content/Intent;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic zzf(Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;)Landroid/content/Context;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzb:Landroid/content/Context;

    .line 3
    return-object p0
.end method

.method static synthetic zzg(Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;Lcom/google/android/libraries/places/api/model/Place;Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzi(Lcom/google/android/libraries/places/api/model/Place;)Landroid/content/Intent;

    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzh(Landroid/content/Intent;)V

    .line 8
    if-eqz p2, :cond_0

    .line 10
    iget-object p0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzb:Landroid/content/Context;

    .line 12
    invoke-virtual {p2, p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;->zze(Landroid/content/Context;)V

    .line 15
    :cond_0
    return-void
.end method

.method private final zzh(Landroid/content/Intent;)V
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzb:Landroid/content/Context;

    .line 3
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    return-void

    .line 7
    :catch_0
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzb:Landroid/content/Context;

    .line 9
    iget v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzc:I

    .line 11
    new-instance v1, Lcom/google/android/libraries/places/internal/zzph;

    .line 13
    invoke-direct {v1, p1, v0}, Lcom/google/android/libraries/places/internal/zzph;-><init>(Landroid/content/Context;I)V

    .line 16
    invoke-virtual {v1}, Landroid/app/Dialog;->show()V

    .line 19
    return-void
.end method

.method private static final zzi(Lcom/google/android/libraries/places/api/model/Place;)Landroid/content/Intent;
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Place;->getGoogleMapsUri()Landroid/net/Uri;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Place;->getFormattedAddress()Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Place;->getId()Ljava/lang/String;

    .line 14
    move-result-object p0

    .line 15
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 22
    move-result v1

    .line 23
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 26
    move-result-object v2

    .line 27
    add-int/lit8 v1, v1, 0x40

    .line 29
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 32
    move-result v2

    .line 33
    new-instance v3, Ljava/lang/StringBuilder;

    .line 35
    add-int/2addr v1, v2

    .line 36
    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 39
    const-string v1, "https://www.google.com/maps/search/?api=1&query="

    .line 41
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    const-string v0, "&query_place_id="

    .line 49
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    move-result-object p0

    .line 59
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 62
    move-result-object v0

    .line 63
    :cond_0
    new-instance p0, Landroid/content/Intent;

    .line 65
    const-string v1, "android.intent.action.VIEW"

    .line 67
    invoke-direct {p0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 70
    invoke-virtual {p0, v0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 73
    return-object p0
.end method

.method private static final zzj(Landroid/view/View;Ljava/lang/CharSequence;Z)V
    .locals 0

    .prologue
    .line 1
    if-eqz p2, :cond_2

    .line 3
    if-eqz p1, :cond_2

    .line 5
    invoke-static {p1}, Lkotlin/text/StringsKt;->O3(Ljava/lang/CharSequence;)Z

    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    instance-of p2, p0, Landroid/widget/TextView;

    .line 14
    if-eqz p2, :cond_1

    .line 16
    move-object p2, p0

    .line 17
    check-cast p2, Landroid/widget/TextView;

    .line 19
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 22
    :cond_1
    const/4 p1, 0x0

    .line 23
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 26
    return-void

    .line 27
    :cond_2
    :goto_0
    const/16 p1, 0x8

    .line 29
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 32
    return-void
.end method


# virtual methods
.method public final zza(Lcom/google/android/libraries/places/api/model/Place;ZZZZZLcom/google/android/libraries/places/widget/internal/placedetails/zzo;)V
    .locals 11
    .param p1    # Lcom/google/android/libraries/places/api/model/Place;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    move/from16 v0, p6

    .line 3
    const-string v1, "place"

    .line 5
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/model/Place;->getConsumerAlert()Lcom/google/android/libraries/places/api/model/ConsumerAlert;

    .line 11
    move-result-object v1

    .line 12
    const/4 v2, 0x1

    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    const/16 v5, 0x8

    .line 17
    if-eqz v1, :cond_1

    .line 19
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zze:Lcom/google/android/libraries/places/widget/internal/placedetails/zzab;

    .line 21
    sget-object v6, Lcom/google/android/libraries/places/widget/internal/placedetails/zzab;->zza:Lcom/google/android/libraries/places/widget/internal/placedetails/zzab;

    .line 23
    if-eq v1, v6, :cond_0

    .line 25
    sget-object v6, Lcom/google/android/libraries/places/widget/internal/placedetails/zzab;->zzc:Lcom/google/android/libraries/places/widget/internal/placedetails/zzab;

    .line 27
    if-ne v1, v6, :cond_1

    .line 29
    :cond_0
    iget-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzf:Landroid/widget/TextView;

    .line 31
    invoke-virtual {p2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 34
    iget-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzg:Landroid/view/View;

    .line 36
    invoke-virtual {p2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 39
    iget-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzi:Landroid/widget/TextView;

    .line 41
    invoke-virtual {p2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 44
    goto/16 :goto_6

    .line 46
    :cond_1
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/model/Place;->getRating()Ljava/lang/Double;

    .line 49
    move-result-object v1

    .line 50
    if-eqz v1, :cond_8

    .line 52
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/model/Place;->getUserRatingCount()Ljava/lang/Integer;

    .line 55
    move-result-object v6

    .line 56
    if-eqz v6, :cond_8

    .line 58
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/model/Place;->getUserRatingCount()Ljava/lang/Integer;

    .line 61
    move-result-object v6

    .line 62
    if-nez v6, :cond_2

    .line 64
    goto :goto_0

    .line 65
    :cond_2
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 68
    move-result v6

    .line 69
    if-nez v6, :cond_3

    .line 71
    goto/16 :goto_5

    .line 73
    :cond_3
    :goto_0
    iget-object v6, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzf:Landroid/widget/TextView;

    .line 75
    invoke-virtual {v1}, Ljava/lang/Double;->toString()Ljava/lang/String;

    .line 78
    move-result-object v7

    .line 79
    invoke-static {v6, v7, p2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzj(Landroid/view/View;Ljava/lang/CharSequence;Z)V

    .line 82
    iget-object v7, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzg:Landroid/view/View;

    .line 84
    instance-of v8, v7, Lcom/google/android/libraries/places/widget/internal/placedetails/RatingStarsView;

    .line 86
    if-eqz v8, :cond_4

    .line 88
    move-object v8, v7

    .line 89
    check-cast v8, Lcom/google/android/libraries/places/widget/internal/placedetails/RatingStarsView;

    .line 91
    invoke-virtual {v8}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 94
    move-result-object v9

    .line 95
    invoke-virtual {v6}, Landroid/widget/TextView;->getLineHeight()I

    .line 98
    move-result v6

    .line 99
    iput v6, v9, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 101
    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    .line 104
    move-result-wide v9

    .line 105
    invoke-virtual {v8, v9, v10}, Lcom/google/android/libraries/places/widget/internal/placedetails/RatingStarsView;->zza(D)V

    .line 108
    goto :goto_1

    .line 109
    :cond_4
    invoke-virtual {v7}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 112
    move-result-object v8

    .line 113
    invoke-virtual {v6}, Landroid/widget/TextView;->getLineHeight()I

    .line 116
    move-result v9

    .line 117
    iput v9, v8, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 119
    invoke-virtual {v7}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 122
    move-result-object v8

    .line 123
    invoke-virtual {v6}, Landroid/widget/TextView;->getLineHeight()I

    .line 126
    move-result v6

    .line 127
    iput v6, v8, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 129
    :goto_1
    invoke-virtual {v1}, Ljava/lang/Double;->toString()Ljava/lang/String;

    .line 132
    move-result-object v6

    .line 133
    invoke-static {v7, v6, p2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzj(Landroid/view/View;Ljava/lang/CharSequence;Z)V

    .line 136
    const-wide/high16 v6, 0x3ff0000000000000L    # 1.0

    .line 138
    invoke-static {v1, v6, v7}, Lkotlin/jvm/internal/Intrinsics;->c(Ljava/lang/Double;D)Z

    .line 141
    move-result v6

    .line 142
    if-eqz v6, :cond_5

    .line 144
    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    .line 147
    move-result-wide v6

    .line 148
    double-to-int v6, v6

    .line 149
    goto :goto_2

    .line 150
    :cond_5
    const/4 v6, 0x5

    .line 151
    :goto_2
    iget-object v7, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzh:Landroid/widget/LinearLayout;

    .line 153
    iget-object v8, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzb:Landroid/content/Context;

    .line 155
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 158
    move-result-object v9

    .line 159
    sget v10, Lcom/google/android/libraries/places/R$plurals;->place_details_ratings_content_description:I

    .line 161
    invoke-virtual {v1}, Ljava/lang/Double;->toString()Ljava/lang/String;

    .line 164
    move-result-object v1

    .line 165
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 168
    move-result-object v1

    .line 169
    invoke-virtual {v9, v10, v6, v1}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 172
    move-result-object v1

    .line 173
    invoke-virtual {v7, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 176
    new-instance v1, Landroid/text/SpannableString;

    .line 178
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/model/Place;->getUserRatingCount()Ljava/lang/Integer;

    .line 181
    move-result-object v6

    .line 182
    if-eqz v6, :cond_6

    .line 184
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 187
    move-result-object v7

    .line 188
    invoke-static {v7}, Ljava/text/NumberFormat;->getNumberInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    .line 191
    move-result-object v7

    .line 192
    invoke-virtual {v7, v6}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 195
    move-result-object v6

    .line 196
    sget v7, Lcom/google/android/libraries/places/R$string;->place_details_review_count:I

    .line 198
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 201
    move-result-object v6

    .line 202
    invoke-virtual {v8, v7, v6}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 205
    move-result-object v6

    .line 206
    const-string v7, "getString(...)"

    .line 208
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 211
    goto :goto_3

    .line 212
    :cond_6
    move-object v6, v4

    .line 213
    :goto_3
    invoke-direct {v1, v6}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 216
    new-instance v6, Lcom/google/android/libraries/places/widget/internal/placedetails/zzac;

    .line 218
    move-object/from16 v7, p7

    .line 220
    invoke-direct {v6, p0, p1, v7}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzac;-><init>(Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;Lcom/google/android/libraries/places/api/model/Place;Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;)V

    .line 223
    invoke-virtual {v1}, Landroid/text/SpannableString;->length()I

    .line 226
    move-result v7

    .line 227
    add-int/lit8 v7, v7, -0x1

    .line 229
    const/16 v9, 0x21

    .line 231
    invoke-virtual {v1, v6, v2, v7, v9}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 234
    iget-object v6, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzi:Landroid/widget/TextView;

    .line 236
    invoke-static {v6, v1, p2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzj(Landroid/view/View;Ljava/lang/CharSequence;Z)V

    .line 239
    new-instance p2, Landroid/text/method/LinkMovementMethod;

    .line 241
    invoke-direct {p2}, Landroid/text/method/LinkMovementMethod;-><init>()V

    .line 244
    invoke-virtual {v6, p2}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 247
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 250
    move-result-object p2

    .line 251
    sget v1, Lcom/google/android/libraries/places/R$plurals;->place_details_review_count_a11y_label:I

    .line 253
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/model/Place;->getUserRatingCount()Ljava/lang/Integer;

    .line 256
    move-result-object v7

    .line 257
    if-eqz v7, :cond_7

    .line 259
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 262
    move-result v7

    .line 263
    goto :goto_4

    .line 264
    :cond_7
    move v7, v3

    .line 265
    :goto_4
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/model/Place;->getUserRatingCount()Ljava/lang/Integer;

    .line 268
    move-result-object v8

    .line 269
    filled-new-array {v8}, [Ljava/lang/Object;

    .line 272
    move-result-object v8

    .line 273
    invoke-virtual {p2, v1, v7, v8}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 276
    move-result-object p2

    .line 277
    invoke-virtual {v6, p2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 280
    goto :goto_6

    .line 281
    :cond_8
    :goto_5
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzf:Landroid/widget/TextView;

    .line 283
    iget-object v6, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzb:Landroid/content/Context;

    .line 285
    sget v7, Lcom/google/android/libraries/places/R$string;->place_details_no_reviews:I

    .line 287
    invoke-virtual {v6, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 290
    move-result-object v7

    .line 291
    invoke-static {v1, v7, p2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzj(Landroid/view/View;Ljava/lang/CharSequence;Z)V

    .line 294
    iget-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzg:Landroid/view/View;

    .line 296
    invoke-virtual {p2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 299
    iget-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzi:Landroid/widget/TextView;

    .line 301
    invoke-virtual {p2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 304
    iget-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzh:Landroid/widget/LinearLayout;

    .line 306
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 309
    move-result-object v1

    .line 310
    sget v6, Lcom/google/android/libraries/places/R$string;->place_details_no_reviews:I

    .line 312
    invoke-virtual {v1, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 315
    move-result-object v1

    .line 316
    invoke-virtual {p2, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 319
    :goto_6
    iget-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzj:Landroid/widget/TextView;

    .line 321
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/model/Place;->getPrimaryTypeDisplayName()Ljava/lang/String;

    .line 324
    move-result-object v1

    .line 325
    invoke-static {p2, v1, p3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzj(Landroid/view/View;Ljava/lang/CharSequence;Z)V

    .line 328
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzk:Landroid/widget/TextView;

    .line 330
    iget-object v6, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzb:Landroid/content/Context;

    .line 332
    const-string v7, "context"

    .line 334
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 337
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/model/Place;->zza()Lcom/google/android/libraries/places/api/model/zzga;

    .line 340
    move-result-object v7

    .line 341
    if-eqz v7, :cond_9

    .line 343
    invoke-virtual {v7}, Lcom/google/android/libraries/places/api/model/zzga;->zza()Lcom/google/android/libraries/places/api/model/Money;

    .line 346
    move-result-object v7

    .line 347
    goto :goto_7

    .line 348
    :cond_9
    move-object v7, v4

    .line 349
    :goto_7
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/model/Place;->zza()Lcom/google/android/libraries/places/api/model/zzga;

    .line 352
    move-result-object v8

    .line 353
    if-eqz v8, :cond_a

    .line 355
    invoke-virtual {v8}, Lcom/google/android/libraries/places/api/model/zzga;->zzb()Lcom/google/android/libraries/places/api/model/Money;

    .line 358
    move-result-object v8

    .line 359
    goto :goto_8

    .line 360
    :cond_a
    move-object v8, v4

    .line 361
    :goto_8
    if-eqz v7, :cond_b

    .line 363
    invoke-virtual {v7}, Lcom/google/android/libraries/places/api/model/Money;->getCurrencyCode()Ljava/lang/String;

    .line 366
    move-result-object v9

    .line 367
    if-nez v9, :cond_d

    .line 369
    :cond_b
    if-eqz v8, :cond_c

    .line 371
    invoke-virtual {v8}, Lcom/google/android/libraries/places/api/model/Money;->getCurrencyCode()Ljava/lang/String;

    .line 374
    move-result-object v9

    .line 375
    goto :goto_9

    .line 376
    :cond_c
    move-object v9, v4

    .line 377
    :cond_d
    :goto_9
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/model/Place;->zza()Lcom/google/android/libraries/places/api/model/zzga;

    .line 380
    move-result-object v10

    .line 381
    if-eqz v10, :cond_e

    .line 383
    if-eqz v9, :cond_e

    .line 385
    if-nez v7, :cond_f

    .line 387
    :cond_e
    move-object v7, v4

    .line 388
    goto :goto_a

    .line 389
    :cond_f
    invoke-static {v9}, Ljava/util/Currency;->getInstance(Ljava/lang/String;)Ljava/util/Currency;

    .line 392
    move-result-object v9

    .line 393
    const-string v10, "getInstance(...)"

    .line 395
    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 398
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 401
    move-result-object v10

    .line 402
    invoke-virtual {v9, v10}, Ljava/util/Currency;->getSymbol(Ljava/util/Locale;)Ljava/lang/String;

    .line 405
    move-result-object v9

    .line 406
    const-string v10, "getSymbol(...)"

    .line 408
    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 411
    if-eqz v8, :cond_10

    .line 413
    sget v10, Lcom/google/android/libraries/places/R$string;->place_details_price_range:I

    .line 415
    invoke-virtual {v7}, Lcom/google/android/libraries/places/api/model/Money;->getUnits()Ljava/lang/Long;

    .line 418
    move-result-object v7

    .line 419
    invoke-virtual {v8}, Lcom/google/android/libraries/places/api/model/Money;->getUnits()Ljava/lang/Long;

    .line 422
    move-result-object v8

    .line 423
    filled-new-array {v9, v7, v8}, [Ljava/lang/Object;

    .line 426
    move-result-object v7

    .line 427
    invoke-virtual {v6, v10, v7}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 430
    move-result-object v7

    .line 431
    goto :goto_a

    .line 432
    :cond_10
    sget v8, Lcom/google/android/libraries/places/R$string;->place_details_price_range_no_upper_bound:I

    .line 434
    invoke-virtual {v7}, Lcom/google/android/libraries/places/api/model/Money;->getUnits()Ljava/lang/Long;

    .line 437
    move-result-object v7

    .line 438
    filled-new-array {v9, v7}, [Ljava/lang/Object;

    .line 441
    move-result-object v7

    .line 442
    invoke-virtual {v6, v8, v7}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 445
    move-result-object v7

    .line 446
    :goto_a
    if-nez v7, :cond_19

    .line 448
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/model/Place;->getPriceLevel()Ljava/lang/Integer;

    .line 451
    move-result-object v7

    .line 452
    if-nez v7, :cond_11

    .line 454
    goto :goto_b

    .line 455
    :cond_11
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 458
    move-result v8

    .line 459
    if-ne v8, v2, :cond_12

    .line 461
    sget v2, Lcom/google/android/libraries/places/R$string;->place_details_price_level_1:I

    .line 463
    invoke-virtual {v6, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 466
    move-result-object v7

    .line 467
    goto :goto_e

    .line 468
    :cond_12
    :goto_b
    if-nez v7, :cond_13

    .line 470
    goto :goto_c

    .line 471
    :cond_13
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 474
    move-result v2

    .line 475
    const/4 v8, 0x2

    .line 476
    if-ne v2, v8, :cond_14

    .line 478
    sget v2, Lcom/google/android/libraries/places/R$string;->place_details_price_level_2:I

    .line 480
    invoke-virtual {v6, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 483
    move-result-object v7

    .line 484
    goto :goto_e

    .line 485
    :cond_14
    :goto_c
    if-nez v7, :cond_15

    .line 487
    goto :goto_d

    .line 488
    :cond_15
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 491
    move-result v2

    .line 492
    const/4 v8, 0x3

    .line 493
    if-ne v2, v8, :cond_16

    .line 495
    sget v2, Lcom/google/android/libraries/places/R$string;->place_details_price_level_3:I

    .line 497
    invoke-virtual {v6, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 500
    move-result-object v7

    .line 501
    goto :goto_e

    .line 502
    :cond_16
    :goto_d
    if-nez v7, :cond_18

    .line 504
    :cond_17
    move-object v7, v4

    .line 505
    goto :goto_e

    .line 506
    :cond_18
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 509
    move-result v2

    .line 510
    const/4 v7, 0x4

    .line 511
    if-ne v2, v7, :cond_17

    .line 513
    sget v2, Lcom/google/android/libraries/places/R$string;->place_details_price_level_4:I

    .line 515
    invoke-virtual {v6, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 518
    move-result-object v7

    .line 519
    :cond_19
    :goto_e
    invoke-static {v1, v7, p4}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzj(Landroid/view/View;Ljava/lang/CharSequence;Z)V

    .line 522
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/model/Place;->getAccessibilityOptions()Lcom/google/android/libraries/places/api/model/AccessibilityOptions;

    .line 525
    move-result-object v2

    .line 526
    if-eqz v2, :cond_1a

    .line 528
    invoke-virtual {v2}, Lcom/google/android/libraries/places/api/model/AccessibilityOptions;->getWheelchairAccessibleEntrance()Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 531
    move-result-object v2

    .line 532
    goto :goto_f

    .line 533
    :cond_1a
    move-object v2, v4

    .line 534
    :goto_f
    sget-object v7, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;->TRUE:Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 536
    if-ne v2, v7, :cond_1c

    .line 538
    if-eqz p5, :cond_1c

    .line 540
    iget-object v2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzl:Landroid/widget/ImageView;

    .line 542
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 545
    iget-object v7, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzm:Landroid/widget/TextView;

    .line 547
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 550
    move-result-object v8

    .line 551
    invoke-virtual {v7}, Landroid/widget/TextView;->getLineHeight()I

    .line 554
    move-result v9

    .line 555
    iput v9, v8, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 557
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 560
    move-result-object v2

    .line 561
    invoke-virtual {v7}, Landroid/widget/TextView;->getLineHeight()I

    .line 564
    move-result v8

    .line 565
    iput v8, v2, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 567
    invoke-virtual {p2}, Landroid/view/View;->getVisibility()I

    .line 570
    move-result v2

    .line 571
    if-ne v2, v5, :cond_1b

    .line 573
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 576
    move-result v2

    .line 577
    if-ne v2, v5, :cond_1b

    .line 579
    invoke-virtual {v7, v3}, Landroid/view/View;->setVisibility(I)V

    .line 582
    goto :goto_10

    .line 583
    :cond_1b
    invoke-virtual {v7, v5}, Landroid/view/View;->setVisibility(I)V

    .line 586
    goto :goto_10

    .line 587
    :cond_1c
    iget-object v2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzl:Landroid/widget/ImageView;

    .line 589
    invoke-virtual {v2, v5}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 592
    iget-object v2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzm:Landroid/widget/TextView;

    .line 594
    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 597
    :goto_10
    iget-object v2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzp:Landroid/widget/TextView;

    .line 599
    invoke-static {p1, v6}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;->zzc(Lcom/google/android/libraries/places/api/model/Place;Landroid/content/Context;)Ljava/lang/String;

    .line 602
    move-result-object v7

    .line 603
    invoke-static {v2, v7, v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzj(Landroid/view/View;Ljava/lang/CharSequence;Z)V

    .line 606
    iget v7, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzc:I

    .line 608
    invoke-static {p1, v6, v7}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;->zza(Lcom/google/android/libraries/places/api/model/Place;Landroid/content/Context;I)I

    .line 611
    move-result v7

    .line 612
    invoke-virtual {v2, v7}, Landroid/widget/TextView;->setTextColor(I)V

    .line 615
    iget-object v7, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzr:Landroid/widget/TextView;

    .line 617
    iget-object v8, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzd:Lcom/google/android/libraries/places/internal/zzed;

    .line 619
    if-eqz v8, :cond_1d

    .line 621
    invoke-interface {v8}, Lcom/google/android/libraries/places/internal/zzed;->zza()Ljava/time/Instant;

    .line 624
    move-result-object v4

    .line 625
    :cond_1d
    invoke-static {p1, v4, v6}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzag;->zzb(Lcom/google/android/libraries/places/api/model/Place;Ljava/time/Instant;Landroid/content/Context;)Ljava/lang/String;

    .line 628
    move-result-object p1

    .line 629
    invoke-static {v7, p1, v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzj(Landroid/view/View;Ljava/lang/CharSequence;Z)V

    .line 632
    invoke-virtual {p2}, Landroid/view/View;->getVisibility()I

    .line 635
    move-result p1

    .line 636
    if-nez p1, :cond_20

    .line 638
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 641
    move-result p1

    .line 642
    if-nez p1, :cond_1e

    .line 644
    goto :goto_11

    .line 645
    :cond_1e
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzl:Landroid/widget/ImageView;

    .line 647
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 650
    move-result p1

    .line 651
    if-eqz p1, :cond_1f

    .line 653
    goto :goto_12

    .line 654
    :cond_1f
    :goto_11
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzn:Landroid/widget/TextView;

    .line 656
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 659
    goto :goto_13

    .line 660
    :cond_20
    :goto_12
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzn:Landroid/widget/TextView;

    .line 662
    invoke-virtual {p1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 665
    :goto_13
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 668
    move-result p1

    .line 669
    if-nez p1, :cond_21

    .line 671
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzl:Landroid/widget/ImageView;

    .line 673
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 676
    move-result p1

    .line 677
    if-nez p1, :cond_21

    .line 679
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzo:Landroid/widget/TextView;

    .line 681
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 684
    goto :goto_14

    .line 685
    :cond_21
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzo:Landroid/widget/TextView;

    .line 687
    invoke-virtual {p1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 690
    :goto_14
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 693
    move-result p1

    .line 694
    if-nez p1, :cond_22

    .line 696
    invoke-virtual {v7}, Landroid/view/View;->getVisibility()I

    .line 699
    move-result p1

    .line 700
    if-nez p1, :cond_22

    .line 702
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzq:Landroid/widget/TextView;

    .line 704
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 707
    return-void

    .line 708
    :cond_22
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzq:Landroid/widget/TextView;

    .line 710
    invoke-virtual {p1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 713
    return-void
.end method

.method public final zzb(Lcom/google/android/libraries/places/api/model/Place;Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;)V
    .locals 2
    .param p1    # Lcom/google/android/libraries/places/api/model/Place;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "place"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzs:Landroid/view/View;

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    new-instance v1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzaa;

    .line 14
    invoke-direct {v1, p0, p1, p2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzaa;-><init>(Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;Lcom/google/android/libraries/places/api/model/Place;Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;)V

    .line 17
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 20
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zza:Landroid/view/View;

    .line 22
    iget-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzb:Landroid/content/Context;

    .line 24
    const/16 v1, 0x30

    .line 26
    invoke-static {v0, p1, p2, v1, v1}, Lcom/google/android/libraries/places/internal/zzol;->zza(Landroid/view/View;Landroid/view/View;Landroid/content/Context;II)V

    .line 29
    return-void
.end method

.method public final zzc()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzf:Landroid/widget/TextView;

    .line 3
    const/16 v1, 0x8

    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 8
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzg:Landroid/view/View;

    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 13
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzi:Landroid/widget/TextView;

    .line 15
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 18
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzj:Landroid/widget/TextView;

    .line 20
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 23
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzk:Landroid/widget/TextView;

    .line 25
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 28
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzl:Landroid/widget/ImageView;

    .line 30
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 33
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzm:Landroid/widget/TextView;

    .line 35
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 38
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzn:Landroid/widget/TextView;

    .line 40
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 43
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzo:Landroid/widget/TextView;

    .line 45
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 48
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzp:Landroid/widget/TextView;

    .line 50
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 53
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzq:Landroid/widget/TextView;

    .line 55
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 58
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzr:Landroid/widget/TextView;

    .line 60
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 63
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzs:Landroid/view/View;

    .line 65
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 68
    return-void
.end method
