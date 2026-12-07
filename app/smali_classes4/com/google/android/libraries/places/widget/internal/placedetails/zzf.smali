.class public final Lcom/google/android/libraries/places/widget/internal/placedetails/zzf;
.super Landroidx/fragment/app/Fragment;
.source "com.google.android.libraries.places:places@@5.0.0"


# static fields
.field static final synthetic zza:[Lkotlin/reflect/KProperty;


# instance fields
.field private zzb:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

.field private zzc:Landroidx/recyclerview/widget/RecyclerView;

.field private final zzd:Lkotlin/properties/ReadWriteProperty;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    const-class v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzf;

    .line 3
    const-string v1, "themeResId"

    .line 5
    const-string v2, "getThemeResId()I"

    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-static {v0, v1, v2, v3}, Landroidx/constraintlayout/compose/f;->a(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)Lkotlin/reflect/KMutableProperty1;

    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    new-array v1, v1, [Lkotlin/reflect/KProperty;

    .line 15
    aput-object v0, v1, v3

    .line 17
    sput-object v1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzf;->zza:[Lkotlin/reflect/KProperty;

    .line 19
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 4
    sget-object v0, Lkotlin/properties/Delegates;->a:Lkotlin/properties/Delegates;

    .line 6
    invoke-virtual {v0}, Lkotlin/properties/Delegates;->a()Lkotlin/properties/ReadWriteProperty;

    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzf;->zzd:Lkotlin/properties/ReadWriteProperty;

    .line 12
    return-void
.end method

.method public static final synthetic zza(Lcom/google/android/libraries/places/widget/internal/placedetails/zzf;Lcom/google/android/libraries/places/api/model/Place;)V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "requireContext(...)"

    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-static {p1, v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzm;->zza(Lcom/google/android/libraries/places/api/model/Place;Landroid/content/Context;)Ljava/util/List;

    .line 13
    move-result-object p1

    .line 14
    new-instance v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzl;

    .line 16
    invoke-direct {v0, p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzl;-><init>(Ljava/util/List;)V

    .line 19
    new-instance p1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 24
    move-result-object v2

    .line 25
    const/4 v3, 0x2

    .line 26
    invoke-direct {p1, v2, v3}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 29
    new-instance v2, Lcom/google/android/libraries/places/widget/internal/placedetails/zze;

    .line 31
    invoke-direct {v2, v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zze;-><init>(Lcom/google/android/libraries/places/widget/internal/placedetails/zzl;)V

    .line 34
    invoke-virtual {p1, v2}, Landroidx/recyclerview/widget/GridLayoutManager;->R3(Landroidx/recyclerview/widget/GridLayoutManager$b;)V

    .line 37
    iget-object v2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzf;->zzc:Landroidx/recyclerview/widget/RecyclerView;

    .line 39
    const/4 v3, 0x0

    .line 40
    const-string v4, "recyclerView"

    .line 42
    if-eqz v2, :cond_3

    .line 44
    invoke-virtual {v2, p1}, Landroidx/recyclerview/widget/RecyclerView;->p2(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    .line 47
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzf;->zzc:Landroidx/recyclerview/widget/RecyclerView;

    .line 49
    if-eqz p1, :cond_2

    .line 51
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->f2(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 54
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzf;->zzc:Landroidx/recyclerview/widget/RecyclerView;

    .line 56
    if-eqz p1, :cond_1

    .line 58
    new-instance v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzb;

    .line 60
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 63
    move-result-object v2

    .line 64
    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzf;->zzc()I

    .line 70
    move-result v1

    .line 71
    invoke-direct {v0, v2, v1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzb;-><init>(Landroid/content/Context;I)V

    .line 74
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->q(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 77
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzf;->zzc:Landroidx/recyclerview/widget/RecyclerView;

    .line 79
    if-eqz p1, :cond_0

    .line 81
    new-instance v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zza;

    .line 83
    invoke-direct {v0, p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zza;-><init>(Lcom/google/android/libraries/places/widget/internal/placedetails/zzf;)V

    .line 86
    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 89
    return-void

    .line 90
    :cond_0
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 93
    throw v3

    .line 94
    :cond_1
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 97
    throw v3

    .line 98
    :cond_2
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 101
    throw v3

    .line 102
    :cond_3
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 105
    throw v3
.end method

.method static synthetic zzb(Lcom/google/android/libraries/places/widget/internal/placedetails/zzf;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzf;->zzb:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 3
    if-eqz p0, :cond_0

    .line 5
    invoke-virtual {p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zzh()V

    .line 8
    return-void

    .line 9
    :cond_0
    const-string p0, "viewModel"

    .line 11
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 14
    const/4 p0, 0x0

    .line 15
    throw p0
.end method

.method private final zzc()I
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzf;->zza:[Lkotlin/reflect/KProperty;

    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 6
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzf;->zzd:Lkotlin/properties/ReadWriteProperty;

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
    iput-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzf;->zzb:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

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
    const-string v0, "arg-theme-res-id"

    .line 12
    invoke-virtual {p3, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 15
    move-result p3

    .line 16
    sget-object v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzf;->zza:[Lkotlin/reflect/KProperty;

    .line 18
    const/4 v1, 0x0

    .line 19
    aget-object v0, v0, v1

    .line 21
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    move-result-object p3

    .line 25
    iget-object v2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzf;->zzd:Lkotlin/properties/ReadWriteProperty;

    .line 27
    invoke-interface {v2, p0, v0, p3}, Lkotlin/properties/ReadWriteProperty;->b(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V

    .line 30
    new-instance p3, Landroid/view/ContextThemeWrapper;

    .line 32
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 35
    move-result-object v0

    .line 36
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzf;->zzc()I

    .line 39
    move-result v2

    .line 40
    invoke-direct {p3, v0, v2}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 43
    invoke-virtual {p1, p3}, Landroid/view/LayoutInflater;->cloneInContext(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 46
    move-result-object p1

    .line 47
    sget p3, Lcom/google/android/libraries/places/R$layout;->place_details_about_fragment:I

    .line 49
    invoke-virtual {p1, p3, p2, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 52
    move-result-object p1

    .line 53
    const-string p2, "inflate(...)"

    .line 55
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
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
    sget p2, Lcom/google/android/libraries/places/R$id;->features_list:I

    .line 11
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 17
    iput-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzf;->zzc:Landroidx/recyclerview/widget/RecyclerView;

    .line 19
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzf;->zzb:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 21
    if-eqz p1, :cond_0

    .line 23
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zza()Landroidx/lifecycle/v0;

    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/o0;

    .line 30
    move-result-object p2

    .line 31
    new-instance v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzc;

    .line 33
    invoke-direct {v0, p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzc;-><init>(Ljava/lang/Object;)V

    .line 36
    new-instance v1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzd;

    .line 38
    invoke-direct {v1, v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzd;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 41
    invoke-virtual {p1, p2, v1}, Landroidx/lifecycle/v0;->k(Landroidx/lifecycle/o0;Landroidx/lifecycle/c1;)V

    .line 44
    return-void

    .line 45
    :cond_0
    const-string p1, "viewModel"

    .line 47
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 50
    const/4 p1, 0x0

    .line 51
    throw p1
.end method
