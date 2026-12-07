.class public final Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;
.super Landroidx/fragment/app/Fragment;
.source "com.google.android.libraries.places:places@@5.0.0"


# static fields
.field public static final synthetic zzb:I


# instance fields
.field public zza:Lcom/google/android/libraries/places/widget/internal/photoviewer/zze;

.field private zzc:Landroid/widget/ImageView;

.field private zzd:Landroid/widget/ImageView;

.field private zze:Lcom/google/android/libraries/places/widget/internal/photoviewer/zzd;

.field private zzf:Landroid/widget/FrameLayout;

.field private zzg:Lcom/google/android/libraries/places/internal/zzpp;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private zzh:Landroid/view/View;

.field private zzi:Landroid/view/View;


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 4
    return-void
.end method

.method public static final synthetic zzc(Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;)Lcom/google/android/libraries/places/widget/internal/photoviewer/zzd;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zze:Lcom/google/android/libraries/places/widget/internal/photoviewer/zzd;

    .line 3
    return-object p0
.end method

.method public static final synthetic zzd(Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzc:Landroid/widget/ImageView;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 6
    const/16 v2, 0x8

    .line 8
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 11
    iget-object p0, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzf:Landroid/widget/FrameLayout;

    .line 13
    if-eqz p0, :cond_0

    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 19
    return-void

    .line 20
    :cond_0
    const-string p0, "loadingFailedUi"

    .line 22
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 25
    throw v1

    .line 26
    :cond_1
    const-string p0, "image"

    .line 28
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 31
    throw v1
.end method

.method public static final synthetic zze(Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;)Landroid/widget/ImageView;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzc:Landroid/widget/ImageView;

    .line 3
    return-object p0
.end method

.method static synthetic zzf(Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-direct {p0, p1}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzi(Z)V

    .line 5
    invoke-virtual {p0}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzb()Lcom/google/android/libraries/places/widget/internal/photoviewer/zze;

    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zze;->onGoToPreviousImage()V

    .line 12
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzj()V

    .line 15
    return-void
.end method

.method static synthetic zzg(Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-direct {p0, p1}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzi(Z)V

    .line 5
    invoke-virtual {p0}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzb()Lcom/google/android/libraries/places/widget/internal/photoviewer/zze;

    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zze;->onGoToNextImage()V

    .line 12
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzj()V

    .line 15
    return-void
.end method

.method static synthetic zzh(Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzi(Z)V

    .line 5
    return-void
.end method

.method private final zzi(Z)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzh:Landroid/view/View;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 6
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 9
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzi:Landroid/view/View;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 16
    return-void

    .line 17
    :cond_0
    const-string p1, "nextImageButton"

    .line 19
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 22
    throw v1

    .line 23
    :cond_1
    const-string p1, "previousImageButton"

    .line 25
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 28
    throw v1
.end method

.method private final zzj()V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance v1, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzh;

    .line 9
    invoke-direct {v1, p0}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzh;-><init>(Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;)V

    .line 12
    const-wide/16 v2, 0x12c

    .line 14
    invoke-virtual {v0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 17
    :cond_0
    return-void
.end method


# virtual methods
.method public final onAttach(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onAttach(Landroid/content/Context;)V

    .line 9
    instance-of v0, p1, Lcom/google/android/libraries/places/widget/internal/photoviewer/zze;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    check-cast p1, Lcom/google/android/libraries/places/widget/internal/photoviewer/zze;

    .line 15
    iput-object p1, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zza:Lcom/google/android/libraries/places/widget/internal/photoviewer/zze;

    .line 17
    :cond_0
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2
    .param p1    # Landroid/os/Bundle;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireArguments()Landroid/os/Bundle;

    .line 7
    move-result-object p1

    .line 8
    const-string v0, "requireArguments(...)"

    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    const-string v0, "page_data"

    .line 15
    const-class v1, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzd;

    .line 17
    invoke-static {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzoq;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Landroid/os/Parcelable;

    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzd;

    .line 23
    iput-object p1, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zze:Lcom/google/android/libraries/places/widget/internal/photoviewer/zzd;

    .line 25
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzg:Lcom/google/android/libraries/places/internal/zzpp;

    .line 27
    if-nez p1, :cond_0

    .line 29
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzpn;->zza()Lcom/google/android/libraries/places/internal/zzpo;

    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 36
    move-result-object v0

    .line 37
    invoke-interface {p1, v0}, Lcom/google/android/libraries/places/internal/zzpo;->zzc(Landroid/content/Context;)Lcom/google/android/libraries/places/internal/zzpo;

    .line 40
    sget-object v0, Lcom/google/android/libraries/places/internal/zzmu;->zzd:Lcom/google/android/libraries/places/internal/zzmu;

    .line 42
    invoke-interface {p1, v0}, Lcom/google/android/libraries/places/internal/zzpo;->zzb(Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/libraries/places/internal/zzpo;

    .line 45
    invoke-interface {p1}, Lcom/google/android/libraries/places/internal/zzpo;->zza()Lcom/google/android/libraries/places/internal/zzpp;

    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzg:Lcom/google/android/libraries/places/internal/zzpp;

    .line 51
    :cond_0
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1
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
    sget p3, Lcom/google/android/libraries/places/R$layout;->photo_viewer_fragment:I

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 12
    move-result-object p1

    .line 13
    sget p2, Lcom/google/android/libraries/places/R$id;->blurred_background_image:I

    .line 15
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 18
    move-result-object p2

    .line 19
    check-cast p2, Landroid/widget/ImageView;

    .line 21
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzd:Landroid/widget/ImageView;

    .line 23
    sget p2, Lcom/google/android/libraries/places/R$id;->photo_viewer_image:I

    .line 25
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    move-result-object p2

    .line 29
    check-cast p2, Landroid/widget/ImageView;

    .line 31
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzc:Landroid/widget/ImageView;

    .line 33
    sget p2, Lcom/google/android/libraries/places/R$id;->profile_image:I

    .line 35
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 38
    move-result-object p2

    .line 39
    check-cast p2, Landroid/widget/ImageView;

    .line 41
    sget p2, Lcom/google/android/libraries/places/R$id;->loading_failed_ui:I

    .line 43
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 46
    move-result-object p2

    .line 47
    check-cast p2, Landroid/widget/FrameLayout;

    .line 49
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzf:Landroid/widget/FrameLayout;

    .line 51
    sget p2, Lcom/google/android/libraries/places/R$id;->previous_image_button:I

    .line 53
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 56
    move-result-object p2

    .line 57
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzh:Landroid/view/View;

    .line 59
    sget p2, Lcom/google/android/libraries/places/R$id;->next_image_button:I

    .line 61
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 64
    move-result-object p2

    .line 65
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzi:Landroid/view/View;

    .line 67
    iget-object p2, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzh:Landroid/view/View;

    .line 69
    const/4 p3, 0x0

    .line 70
    if-eqz p2, :cond_1

    .line 72
    new-instance v0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzi;

    .line 74
    invoke-direct {v0, p0}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzi;-><init>(Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;)V

    .line 77
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 80
    iget-object p2, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzi:Landroid/view/View;

    .line 82
    if-eqz p2, :cond_0

    .line 84
    new-instance p3, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzf;

    .line 86
    invoke-direct {p3, p0}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzf;-><init>(Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;)V

    .line 89
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 92
    return-object p1

    .line 93
    :cond_0
    const-string p1, "nextImageButton"

    .line 95
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 98
    throw p3

    .line 99
    :cond_1
    const-string p1, "previousImageButton"

    .line 101
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 104
    throw p3
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 5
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
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzh:Landroid/view/View;

    .line 11
    const/4 p2, 0x0

    .line 12
    if-eqz p1, :cond_5

    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireArguments()Landroid/os/Bundle;

    .line 17
    move-result-object v0

    .line 18
    const-string v1, "has_previous"

    .line 20
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 23
    move-result v0

    .line 24
    const/4 v1, 0x0

    .line 25
    const/16 v2, 0x8

    .line 27
    const/4 v3, 0x1

    .line 28
    if-eq v3, v0, :cond_0

    .line 30
    move v0, v2

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move v0, v1

    .line 33
    :goto_0
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 36
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzi:Landroid/view/View;

    .line 38
    if-eqz p1, :cond_4

    .line 40
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireArguments()Landroid/os/Bundle;

    .line 43
    move-result-object v0

    .line 44
    const-string v4, "has_next"

    .line 46
    invoke-virtual {v0, v4}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 49
    move-result v0

    .line 50
    if-eq v3, v0, :cond_1

    .line 52
    move v1, v2

    .line 53
    :cond_1
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 56
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 59
    move-result-object p1

    .line 60
    invoke-static {p1}, Lcom/bumptech/glide/b;->D(Landroid/content/Context;)Lcom/bumptech/glide/k;

    .line 63
    move-result-object p1

    .line 64
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zze:Lcom/google/android/libraries/places/widget/internal/photoviewer/zzd;

    .line 66
    if-eqz v0, :cond_3

    .line 68
    invoke-virtual {v0}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzd;->zzb()Ljava/lang/String;

    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/k;->D(Ljava/lang/String;)Lcom/bumptech/glide/j;

    .line 75
    move-result-object p1

    .line 76
    new-instance v0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zza;

    .line 78
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 81
    move-result-object v1

    .line 82
    const-string v2, "requireContext(...)"

    .line 84
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    const/high16 v2, 0x41c80000    # 25.0f

    .line 89
    const/high16 v3, 0x3e000000    # 0.125f

    .line 91
    invoke-direct {v0, v1, v2, v3}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zza;-><init>(Landroid/content/Context;FF)V

    .line 94
    invoke-static {v0}, Lcom/bumptech/glide/request/h;->V0(Lcom/bumptech/glide/load/m;)Lcom/bumptech/glide/request/h;

    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/j;->X0(Lcom/bumptech/glide/request/a;)Lcom/bumptech/glide/j;

    .line 101
    move-result-object p1

    .line 102
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzd:Landroid/widget/ImageView;

    .line 104
    if-eqz v0, :cond_2

    .line 106
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/j;->n1(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/r;

    .line 109
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireView()Landroid/view/View;

    .line 112
    move-result-object p1

    .line 113
    new-instance p2, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzg;

    .line 115
    invoke-direct {p2, p0}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzg;-><init>(Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;)V

    .line 118
    invoke-virtual {p1, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 121
    return-void

    .line 122
    :cond_2
    const-string p1, "blurredBackground"

    .line 124
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 127
    throw p2

    .line 128
    :cond_3
    const-string p1, "pageData"

    .line 130
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 133
    throw p2

    .line 134
    :cond_4
    const-string p1, "nextImageButton"

    .line 136
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 139
    throw p2

    .line 140
    :cond_5
    const-string p1, "previousImageButton"

    .line 142
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 145
    throw p2
.end method

.method public final zza()Lcom/google/android/libraries/places/internal/zzpp;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zzg:Lcom/google/android/libraries/places/internal/zzpp;

    .line 3
    return-object v0
.end method

.method public final zzb()Lcom/google/android/libraries/places/widget/internal/photoviewer/zze;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzl;->zza:Lcom/google/android/libraries/places/widget/internal/photoviewer/zze;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "photoNavigationListener"

    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    throw v0
.end method
