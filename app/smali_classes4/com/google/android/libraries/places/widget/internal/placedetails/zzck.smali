.class public final Lcom/google/android/libraries/places/widget/internal/placedetails/zzck;
.super Landroidx/viewpager2/adapter/a;
.source "com.google.android.libraries.places:places@@5.0.0"


# instance fields
.field private final zza:Z

.field private final zzb:Lcom/google/android/libraries/places/api/model/Place;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzc:I

.field private final zzd:Ljava/util/List;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/d0;Landroid/content/Context;ZZLcom/google/android/libraries/places/api/model/Place;I)V
    .locals 1
    .param p1    # Landroidx/fragment/app/FragmentManager;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/lifecycle/d0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Lcom/google/android/libraries/places/api/model/Place;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "fragmentManager"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "lifecycle"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "context"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "place"

    .line 18
    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    invoke-direct {p0, p1, p2}, Landroidx/viewpager2/adapter/a;-><init>(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/d0;)V

    .line 24
    iput-boolean p5, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzck;->zza:Z

    .line 26
    iput-object p6, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzck;->zzb:Lcom/google/android/libraries/places/api/model/Place;

    .line 28
    iput p7, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzck;->zzc:I

    .line 30
    invoke-static {}, Lkotlin/collections/CollectionsKt;->j()Ljava/util/List;

    .line 33
    move-result-object p1

    .line 34
    invoke-static {p6, p3, p5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcj;->zzk(Lcom/google/android/libraries/places/api/model/Place;Landroid/content/Context;Z)Z

    .line 37
    move-result p2

    .line 38
    if-eqz p2, :cond_0

    .line 40
    const/4 p2, 0x1

    .line 41
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    move-result-object p2

    .line 45
    move-object p3, p1

    .line 46
    check-cast p3, Lkotlin/collections/builders/ListBuilder;

    .line 48
    invoke-virtual {p3, p2}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 51
    :cond_0
    invoke-virtual {p6}, Lcom/google/android/libraries/places/api/model/Place;->getReviews()Ljava/util/List;

    .line 54
    move-result-object p2

    .line 55
    check-cast p2, Ljava/util/Collection;

    .line 57
    if-eqz p2, :cond_1

    .line 59
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 62
    move-result p2

    .line 63
    if-nez p2, :cond_1

    .line 65
    const/4 p2, 0x2

    .line 66
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    move-result-object p2

    .line 70
    move-object p3, p1

    .line 71
    check-cast p3, Lkotlin/collections/builders/ListBuilder;

    .line 73
    invoke-virtual {p3, p2}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 76
    :cond_1
    if-nez p4, :cond_2

    .line 78
    goto :goto_0

    .line 79
    :cond_2
    invoke-static {p6}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcj;->zza(Lcom/google/android/libraries/places/api/model/Place;)Z

    .line 82
    move-result p2

    .line 83
    if-nez p2, :cond_3

    .line 85
    invoke-static {p6}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcj;->zzb(Lcom/google/android/libraries/places/api/model/Place;)Z

    .line 88
    move-result p2

    .line 89
    if-nez p2, :cond_3

    .line 91
    invoke-static {p6}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcj;->zzc(Lcom/google/android/libraries/places/api/model/Place;)Z

    .line 94
    move-result p2

    .line 95
    if-nez p2, :cond_3

    .line 97
    invoke-static {p6}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcj;->zzd(Lcom/google/android/libraries/places/api/model/Place;)Z

    .line 100
    move-result p2

    .line 101
    if-nez p2, :cond_3

    .line 103
    invoke-static {p6}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcj;->zze(Lcom/google/android/libraries/places/api/model/Place;)Z

    .line 106
    move-result p2

    .line 107
    if-nez p2, :cond_3

    .line 109
    invoke-static {p6}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcj;->zzf(Lcom/google/android/libraries/places/api/model/Place;)Z

    .line 112
    move-result p2

    .line 113
    if-nez p2, :cond_3

    .line 115
    invoke-static {p6}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcj;->zzg(Lcom/google/android/libraries/places/api/model/Place;)Z

    .line 118
    move-result p2

    .line 119
    if-nez p2, :cond_3

    .line 121
    invoke-static {p6}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcj;->zzh(Lcom/google/android/libraries/places/api/model/Place;)Z

    .line 124
    move-result p2

    .line 125
    if-nez p2, :cond_3

    .line 127
    invoke-static {p6}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcj;->zzi(Lcom/google/android/libraries/places/api/model/Place;)Z

    .line 130
    move-result p2

    .line 131
    if-nez p2, :cond_3

    .line 133
    invoke-static {p6}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcj;->zzj(Lcom/google/android/libraries/places/api/model/Place;)Z

    .line 136
    move-result p2

    .line 137
    if-eqz p2, :cond_4

    .line 139
    :cond_3
    const/4 p2, 0x3

    .line 140
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    move-result-object p2

    .line 144
    move-object p3, p1

    .line 145
    check-cast p3, Lkotlin/collections/builders/ListBuilder;

    .line 147
    invoke-virtual {p3, p2}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 150
    :cond_4
    :goto_0
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->b(Ljava/util/List;)Ljava/util/List;

    .line 153
    move-result-object p1

    .line 154
    iput-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzck;->zzd:Ljava/util/List;

    .line 156
    return-void
.end method


# virtual methods
.method public final createFragment(I)Landroidx/fragment/app/Fragment;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzck;->getItemViewType(I)I

    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x1

    .line 6
    const-string v1, "arg-theme-res-id"

    .line 8
    if-eq p1, v0, :cond_2

    .line 10
    const/4 v0, 0x2

    .line 11
    if-eq p1, v0, :cond_1

    .line 13
    const/4 v0, 0x3

    .line 14
    if-ne p1, v0, :cond_0

    .line 16
    iget p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzck;->zzc:I

    .line 18
    new-instance v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzf;

    .line 20
    invoke-direct {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzf;-><init>()V

    .line 23
    new-instance v2, Landroid/os/Bundle;

    .line 25
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 28
    invoke-virtual {v2, v1, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 31
    invoke-virtual {v0, v2}, Landroidx/fragment/app/Fragment;->setArguments(Landroid/os/Bundle;)V

    .line 34
    return-object v0

    .line 35
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 37
    const-string v0, "Invalid tab type."

    .line 39
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    throw p1

    .line 43
    :cond_1
    iget p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzck;->zzc:I

    .line 45
    new-instance v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzby;

    .line 47
    invoke-direct {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzby;-><init>()V

    .line 50
    new-instance v2, Landroid/os/Bundle;

    .line 52
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 55
    invoke-virtual {v2, v1, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 58
    invoke-virtual {v0, v2}, Landroidx/fragment/app/Fragment;->setArguments(Landroid/os/Bundle;)V

    .line 61
    return-object v0

    .line 62
    :cond_2
    iget p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzck;->zzc:I

    .line 64
    iget-boolean v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzck;->zza:Z

    .line 66
    new-instance v2, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;

    .line 68
    invoke-direct {v2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzao;-><init>()V

    .line 71
    new-instance v3, Landroid/os/Bundle;

    .line 73
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 76
    invoke-virtual {v3, v1, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 79
    const-string p1, "arg-opening-hours-requested"

    .line 81
    invoke-virtual {v3, p1, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 84
    invoke-virtual {v2, v3}, Landroidx/fragment/app/Fragment;->setArguments(Landroid/os/Bundle;)V

    .line 87
    return-object v2
.end method

.method public final getItemCount()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzck;->zzd:Ljava/util/List;

    .line 3
    check-cast v0, Ljava/util/Collection;

    .line 5
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final getItemViewType(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzck;->zzd:Ljava/util/List;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/Number;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 12
    move-result p1

    .line 13
    return p1
.end method
