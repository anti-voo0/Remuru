.class public final Lcom/google/android/libraries/places/internal/zzpz;
.super Landroidx/recyclerview/widget/RecyclerView$h;
.source "com.google.android.libraries.places:places@@5.0.0"


# instance fields
.field private final zza:Lkotlinx/coroutines/r0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzb:Lcom/google/android/libraries/places/widget/model/Orientation;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzc:I

.field private final zzd:I

.field private final zze:Z

.field private final zzf:Z

.field private final zzg:Ljava/util/List;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzh:Lcom/google/android/libraries/places/internal/zzpp;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final zzi:Ljava/util/List;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzj:Lkotlin/jvm/functions/Function1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private zzk:Ljava/util/List;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlinx/coroutines/r0;Lcom/google/android/libraries/places/widget/model/Orientation;IIZZLjava/util/List;Lcom/google/android/libraries/places/internal/zzpp;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .param p1    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/libraries/places/widget/model/Orientation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param
    .param p7    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Lcom/google/android/libraries/places/internal/zzpp;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "lifecycleScope"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "placeDetailsFragmentOrientation"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "places"

    .line 13
    invoke-static {p7, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "requestedContent"

    .line 18
    invoke-static {p9, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    const-string v0, "onItemClick"

    .line 23
    invoke-static {p10, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$h;-><init>()V

    .line 29
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzpz;->zza:Lkotlinx/coroutines/r0;

    .line 31
    iput-object p2, p0, Lcom/google/android/libraries/places/internal/zzpz;->zzb:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 33
    iput p3, p0, Lcom/google/android/libraries/places/internal/zzpz;->zzc:I

    .line 35
    iput p4, p0, Lcom/google/android/libraries/places/internal/zzpz;->zzd:I

    .line 37
    iput-boolean p5, p0, Lcom/google/android/libraries/places/internal/zzpz;->zze:Z

    .line 39
    iput-boolean p6, p0, Lcom/google/android/libraries/places/internal/zzpz;->zzf:Z

    .line 41
    iput-object p7, p0, Lcom/google/android/libraries/places/internal/zzpz;->zzg:Ljava/util/List;

    .line 43
    iput-object p8, p0, Lcom/google/android/libraries/places/internal/zzpz;->zzh:Lcom/google/android/libraries/places/internal/zzpp;

    .line 45
    iput-object p9, p0, Lcom/google/android/libraries/places/internal/zzpz;->zzi:Ljava/util/List;

    .line 47
    iput-object p10, p0, Lcom/google/android/libraries/places/internal/zzpz;->zzj:Lkotlin/jvm/functions/Function1;

    .line 49
    sget-object p1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 51
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzpz;->zzk:Ljava/util/List;

    .line 53
    return-void
.end method

.method public static final synthetic zzd(Lcom/google/android/libraries/places/internal/zzpz;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Lcom/google/android/libraries/places/internal/zzpz;->zze:Z

    .line 3
    return p0
.end method

.method public static final synthetic zze(Lcom/google/android/libraries/places/internal/zzpz;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/libraries/places/internal/zzpz;->zzd:I

    .line 3
    return p0
.end method

.method public static final synthetic zzf(Lcom/google/android/libraries/places/internal/zzpz;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/libraries/places/internal/zzpz;->zzc:I

    .line 3
    return p0
.end method

.method public static final synthetic zzg(Lcom/google/android/libraries/places/internal/zzpz;)Lkotlin/jvm/functions/Function1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/libraries/places/internal/zzpz;->zzj:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object p0
.end method

.method static zzh(Lcom/google/android/libraries/places/internal/zzpz;Lcom/google/android/libraries/places/internal/zzpy;Ljava/lang/String;ILcom/google/android/libraries/places/widget/internal/placedetails/zzas;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzpz;->zzb:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 3
    sget-object v1, Lcom/google/android/libraries/places/widget/model/Orientation;->VERTICAL:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eq v0, v1, :cond_0

    .line 9
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 14
    move-result v0

    .line 15
    int-to-float v0, v0

    .line 16
    iget-object v1, p1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 18
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 29
    move-result-object v1

    .line 30
    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    .line 32
    div-float/2addr v0, v1

    .line 33
    float-to-int v0, v0

    .line 34
    const/16 v1, 0x15e

    .line 36
    if-le v0, v1, :cond_1

    .line 38
    :cond_0
    move v0, v3

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    move v0, v2

    .line 41
    :goto_0
    if-nez p2, :cond_4

    .line 43
    iget-object p2, p0, Lcom/google/android/libraries/places/internal/zzpz;->zzk:Ljava/util/List;

    .line 45
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 48
    move-result p2

    .line 49
    if-le p2, p3, :cond_3

    .line 51
    iget-object p1, p0, Lcom/google/android/libraries/places/internal/zzpz;->zzk:Ljava/util/List;

    .line 53
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbq;

    .line 59
    iget-object p2, p0, Lcom/google/android/libraries/places/internal/zzpz;->zzk:Ljava/util/List;

    .line 61
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 64
    move-result p2

    .line 65
    if-lez p2, :cond_2

    .line 67
    iget-object p0, p0, Lcom/google/android/libraries/places/internal/zzpz;->zzi:Ljava/util/List;

    .line 69
    sget-object p2, Lcom/google/android/libraries/places/internal/zzpt;->zza:Lcom/google/android/libraries/places/internal/zzpt;

    .line 71
    invoke-interface {p0, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 74
    move-result p0

    .line 75
    if-eqz p0, :cond_2

    .line 77
    move v2, v3

    .line 78
    :cond_2
    invoke-virtual {p4, p1, v0, v2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzas;->zzc(Lcom/google/android/libraries/places/widget/internal/placedetails/zzbq;ZZ)V

    .line 81
    return-void

    .line 82
    :cond_3
    if-eqz v0, :cond_6

    .line 84
    iget-object p0, p0, Lcom/google/android/libraries/places/internal/zzpz;->zzi:Ljava/util/List;

    .line 86
    sget-object p2, Lcom/google/android/libraries/places/internal/zzpt;->zza:Lcom/google/android/libraries/places/internal/zzpt;

    .line 88
    invoke-interface {p0, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 91
    move-result p0

    .line 92
    if-eqz p0, :cond_6

    .line 94
    iget-object p0, p1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 96
    sget p2, Lcom/google/android/libraries/places/R$id;->place_image:I

    .line 98
    invoke-virtual {p0, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 101
    move-result-object p0

    .line 102
    check-cast p0, Landroid/widget/ImageView;

    .line 104
    invoke-virtual {p0, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 107
    iget-object p0, p1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 109
    sget p1, Lcom/google/android/libraries/places/R$id;->place_image_container:I

    .line 111
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 114
    move-result-object p0

    .line 115
    invoke-virtual {p0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 118
    sget-object p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbn;->zza:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbn;

    .line 120
    invoke-virtual {p4, p0, v3, v3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzas;->zzc(Lcom/google/android/libraries/places/widget/internal/placedetails/zzbq;ZZ)V

    .line 123
    return-void

    .line 124
    :cond_4
    const-string p1, "place-image"

    .line 126
    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 129
    move-result p1

    .line 130
    if-eqz p1, :cond_6

    .line 132
    iget-object p1, p0, Lcom/google/android/libraries/places/internal/zzpz;->zzk:Ljava/util/List;

    .line 134
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 137
    move-result-object p1

    .line 138
    check-cast p1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbq;

    .line 140
    iget-object p0, p0, Lcom/google/android/libraries/places/internal/zzpz;->zzk:Ljava/util/List;

    .line 142
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 145
    move-result p0

    .line 146
    if-lez p0, :cond_5

    .line 148
    move v2, v3

    .line 149
    :cond_5
    invoke-virtual {p4, p1, v0, v2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzas;->zzc(Lcom/google/android/libraries/places/widget/internal/placedetails/zzbq;ZZ)V

    .line 152
    :cond_6
    return-void
.end method


# virtual methods
.method public final getItemCount()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzpz;->zzg:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final bridge synthetic onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$e0;I)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lcom/google/android/libraries/places/internal/zzpy;

    invoke-virtual {p0, p1, p2}, Lcom/google/android/libraries/places/internal/zzpz;->zza(Lcom/google/android/libraries/places/internal/zzpy;I)V

    return-void
.end method

.method public final bridge synthetic onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$e0;ILjava/util/List;)V
    .locals 0

    .prologue
    .line 2
    check-cast p1, Lcom/google/android/libraries/places/internal/zzpy;

    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/libraries/places/internal/zzpz;->zzb(Lcom/google/android/libraries/places/internal/zzpy;ILjava/util/List;)V

    return-void
.end method

.method public final bridge synthetic onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$e0;
    .locals 2

    .prologue
    .line 1
    const-string p2, "parent"

    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object p2, p0, Lcom/google/android/libraries/places/internal/zzpz;->zzb:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 8
    sget-object v0, Lcom/google/android/libraries/places/widget/model/Orientation;->HORIZONTAL:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 10
    const/4 v1, 0x0

    .line 11
    if-ne p2, v0, :cond_0

    .line 13
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 16
    move-result-object p2

    .line 17
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 20
    move-result-object p2

    .line 21
    sget v0, Lcom/google/android/libraries/places/R$layout;->place_details_compact_horizontal_fragment:I

    .line 23
    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 26
    move-result-object p1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 31
    move-result-object p2

    .line 32
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 35
    move-result-object p2

    .line 36
    sget v0, Lcom/google/android/libraries/places/R$layout;->place_details_compact_vertical_fragment:I

    .line 38
    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 41
    move-result-object p1

    .line 42
    :goto_0
    new-instance p2, Lcom/google/android/libraries/places/internal/zzpy;

    .line 44
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 47
    invoke-direct {p2, p0, p1}, Lcom/google/android/libraries/places/internal/zzpy;-><init>(Lcom/google/android/libraries/places/internal/zzpz;Landroid/view/View;)V

    .line 50
    return-object p2
.end method

.method public final zza(Lcom/google/android/libraries/places/internal/zzpy;I)V
    .locals 1
    .param p1    # Lcom/google/android/libraries/places/internal/zzpy;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "holder"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 8
    invoke-virtual {p0, p1, p2, v0}, Lcom/google/android/libraries/places/internal/zzpz;->zzb(Lcom/google/android/libraries/places/internal/zzpy;ILjava/util/List;)V

    .line 11
    return-void
.end method

.method public final zzb(Lcom/google/android/libraries/places/internal/zzpy;ILjava/util/List;)V
    .locals 21
    .param p1    # Lcom/google/android/libraries/places/internal/zzpy;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v2, p1

    .line 5
    move/from16 v4, p2

    .line 7
    const-string v0, "holder"

    .line 9
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    const-string v0, "payloads"

    .line 14
    move-object/from16 v3, p3

    .line 16
    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    new-instance v5, Lcom/google/android/libraries/places/widget/internal/placedetails/zzas;

    .line 21
    iget-object v6, v2, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 23
    const-string v0, "itemView"

    .line 25
    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    iget-object v7, v1, Lcom/google/android/libraries/places/internal/zzpz;->zzh:Lcom/google/android/libraries/places/internal/zzpp;

    .line 30
    iget-object v8, v1, Lcom/google/android/libraries/places/internal/zzpz;->zza:Lkotlinx/coroutines/r0;

    .line 32
    iget v12, v1, Lcom/google/android/libraries/places/internal/zzpz;->zzc:I

    .line 34
    iget-object v10, v1, Lcom/google/android/libraries/places/internal/zzpz;->zzb:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 36
    move v9, v12

    .line 37
    invoke-direct/range {v5 .. v10}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzas;-><init>(Landroid/view/View;Lcom/google/android/libraries/places/internal/zzpp;Lkotlinx/coroutines/r0;ILcom/google/android/libraries/places/widget/model/Orientation;)V

    .line 40
    move-object v6, v10

    .line 41
    new-instance v13, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;

    .line 43
    iget-object v10, v2, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 45
    invoke-static {v10, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    iget-object v0, v2, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 50
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 53
    move-result-object v11

    .line 54
    const-string v0, "getContext(...)"

    .line 56
    invoke-static {v11, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    const/4 v0, 0x0

    .line 60
    if-eqz v7, :cond_0

    .line 62
    invoke-interface {v7}, Lcom/google/android/libraries/places/internal/zzpp;->zzb()Lcom/google/android/libraries/places/internal/zzed;

    .line 65
    move-result-object v7

    .line 66
    goto :goto_0

    .line 67
    :cond_0
    move-object v7, v0

    .line 68
    :goto_0
    sget-object v14, Lcom/google/android/libraries/places/widget/internal/placedetails/zzab;->zzc:Lcom/google/android/libraries/places/widget/internal/placedetails/zzab;

    .line 70
    move-object v9, v13

    .line 71
    move-object v13, v7

    .line 72
    invoke-direct/range {v9 .. v14}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;-><init>(Landroid/view/View;Landroid/content/Context;ILcom/google/android/libraries/places/internal/zzed;Lcom/google/android/libraries/places/widget/internal/placedetails/zzab;)V

    .line 75
    move-object v13, v9

    .line 76
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 79
    move-result-object v3

    .line 80
    instance-of v7, v3, Ljava/lang/String;

    .line 82
    if-eqz v7, :cond_1

    .line 84
    check-cast v3, Ljava/lang/String;

    .line 86
    goto :goto_1

    .line 87
    :cond_1
    move-object v3, v0

    .line 88
    :goto_1
    if-nez v3, :cond_4

    .line 90
    sget-object v7, Lcom/google/android/libraries/places/widget/model/Orientation;->HORIZONTAL:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 92
    if-ne v6, v7, :cond_2

    .line 94
    invoke-virtual {v2}, Lcom/google/android/libraries/places/internal/zzpy;->zza()V

    .line 97
    goto :goto_2

    .line 98
    :cond_2
    invoke-virtual {v2}, Lcom/google/android/libraries/places/internal/zzpy;->zzb()V

    .line 101
    :goto_2
    iget-object v6, v2, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 103
    sget v7, Lcom/google/android/libraries/places/R$id;->loading_indicator:I

    .line 105
    invoke-virtual {v6, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 108
    move-result-object v6

    .line 109
    const/16 v7, 0x8

    .line 111
    invoke-virtual {v6, v7}, Landroid/view/View;->setVisibility(I)V

    .line 114
    iget-object v6, v2, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 116
    sget v8, Lcom/google/android/libraries/places/R$id;->loading_failed_message:I

    .line 118
    invoke-virtual {v6, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 121
    move-result-object v6

    .line 122
    invoke-virtual {v6, v7}, Landroid/view/View;->setVisibility(I)V

    .line 125
    invoke-virtual {v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzas;->zza()V

    .line 128
    new-instance v6, Landroid/util/TypedValue;

    .line 130
    invoke-direct {v6}, Landroid/util/TypedValue;-><init>()V

    .line 133
    iget-object v7, v2, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 135
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 138
    move-result-object v7

    .line 139
    invoke-virtual {v7}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 142
    move-result-object v7

    .line 143
    sget v8, Lcom/google/android/libraries/places/R$attr;->placesTextAppearanceTitleMedium:I

    .line 145
    const/4 v9, 0x1

    .line 146
    invoke-virtual {v7, v8, v6, v9}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 149
    move-result v7

    .line 150
    if-eqz v7, :cond_3

    .line 152
    iget v6, v6, Landroid/util/TypedValue;->resourceId:I

    .line 154
    iget-object v7, v2, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 156
    sget v8, Lcom/google/android/libraries/places/R$id;->place_name:I

    .line 158
    invoke-virtual {v7, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 161
    move-result-object v7

    .line 162
    check-cast v7, Landroid/widget/TextView;

    .line 164
    invoke-virtual {v7, v6}, Landroid/widget/TextView;->setTextAppearance(I)V

    .line 167
    :cond_3
    iget-object v6, v1, Lcom/google/android/libraries/places/internal/zzpz;->zzg:Ljava/util/List;

    .line 169
    invoke-interface {v6, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 172
    move-result-object v7

    .line 173
    check-cast v7, Lcom/google/android/libraries/places/api/model/Place;

    .line 175
    iget-boolean v8, v1, Lcom/google/android/libraries/places/internal/zzpz;->zzf:Z

    .line 177
    iget-object v9, v1, Lcom/google/android/libraries/places/internal/zzpz;->zzi:Ljava/util/List;

    .line 179
    sget-object v10, Lcom/google/android/libraries/places/internal/zzpt;->zzb:Lcom/google/android/libraries/places/internal/zzpt;

    .line 181
    invoke-interface {v9, v10}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 184
    move-result v10

    .line 185
    invoke-virtual {v5, v7, v8, v10}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzas;->zzb(Lcom/google/android/libraries/places/api/model/Place;ZZ)V

    .line 188
    invoke-interface {v6, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 191
    move-result-object v7

    .line 192
    move-object v14, v7

    .line 193
    check-cast v14, Lcom/google/android/libraries/places/api/model/Place;

    .line 195
    sget-object v7, Lcom/google/android/libraries/places/internal/zzpt;->zzc:Lcom/google/android/libraries/places/internal/zzpt;

    .line 197
    invoke-interface {v9, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 200
    move-result v15

    .line 201
    sget-object v7, Lcom/google/android/libraries/places/internal/zzpt;->zze:Lcom/google/android/libraries/places/internal/zzpt;

    .line 203
    invoke-interface {v9, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 206
    move-result v16

    .line 207
    sget-object v7, Lcom/google/android/libraries/places/internal/zzpt;->zzd:Lcom/google/android/libraries/places/internal/zzpt;

    .line 209
    invoke-interface {v9, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 212
    move-result v17

    .line 213
    sget-object v7, Lcom/google/android/libraries/places/internal/zzpt;->zzf:Lcom/google/android/libraries/places/internal/zzpt;

    .line 215
    invoke-interface {v9, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 218
    move-result v18

    .line 219
    sget-object v7, Lcom/google/android/libraries/places/internal/zzpt;->zzg:Lcom/google/android/libraries/places/internal/zzpt;

    .line 221
    invoke-interface {v9, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 224
    move-result v19

    .line 225
    const/16 v20, 0x0

    .line 227
    invoke-virtual/range {v13 .. v20}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zza(Lcom/google/android/libraries/places/api/model/Place;ZZZZZLcom/google/android/libraries/places/widget/internal/placedetails/zzo;)V

    .line 230
    invoke-interface {v6, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 233
    move-result-object v6

    .line 234
    check-cast v6, Lcom/google/android/libraries/places/api/model/Place;

    .line 236
    invoke-virtual {v13, v6, v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzb(Lcom/google/android/libraries/places/api/model/Place;Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;)V

    .line 239
    :cond_4
    iget-object v6, v2, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 241
    new-instance v0, Lcom/google/android/libraries/places/internal/zzpu;

    .line 243
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzpu;-><init>(Lcom/google/android/libraries/places/internal/zzpz;Lcom/google/android/libraries/places/internal/zzpy;Ljava/lang/String;ILcom/google/android/libraries/places/widget/internal/placedetails/zzas;)V

    .line 246
    invoke-virtual {v6, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 249
    return-void
.end method

.method public final zzc(Ljava/util/List;)V
    .locals 2
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "placeImages"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzpz;->zzk:Ljava/util/List;

    .line 8
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzpz;->getItemCount()I

    .line 11
    move-result p1

    .line 12
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-ge v0, p1, :cond_0

    .line 15
    const-string v1, "place-image"

    .line 17
    invoke-virtual {p0, v0, v1}, Landroidx/recyclerview/widget/RecyclerView$h;->notifyItemChanged(ILjava/lang/Object;)V

    .line 20
    add-int/lit8 v0, v0, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method
