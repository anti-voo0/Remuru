.class public final Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;
.super Landroidx/recyclerview/widget/RecyclerView$h;
.source "com.google.android.libraries.places:places@@5.0.0"


# static fields
.field public static final synthetic zza:I

.field private static final zzf:Lkotlin/Lazy;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final zzb:Ljava/util/List;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzc:Lkotlinx/coroutines/r0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzd:I

.field private final zze:Lkotlin/jvm/functions/Function0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final zzg:Lcom/google/android/libraries/places/internal/zzpi;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcd;->zza:Lcom/google/android/libraries/places/widget/internal/placedetails/zzcd;

    .line 3
    invoke-static {v0}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zzf:Lkotlin/Lazy;

    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/util/List;Lcom/google/android/libraries/places/internal/zzpi;Lkotlinx/coroutines/r0;ILkotlin/jvm/functions/Function0;)V
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/libraries/places/internal/zzpi;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "reviews"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "scope"

    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "onReviewContentUpdated"

    .line 13
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$h;-><init>()V

    .line 19
    iput-object p1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zzb:Ljava/util/List;

    .line 21
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zzg:Lcom/google/android/libraries/places/internal/zzpi;

    .line 23
    iput-object p3, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zzc:Lkotlinx/coroutines/r0;

    .line 25
    iput p4, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zzd:I

    .line 27
    iput-object p5, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zze:Lkotlin/jvm/functions/Function0;

    .line 29
    return-void
.end method

.method static synthetic zzb(Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;Lcom/google/android/libraries/places/api/model/Review;Landroid/view/View;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzi()Landroid/widget/TextView;

    .line 4
    move-result-object p3

    .line 5
    const/16 v0, 0x8

    .line 7
    invoke-virtual {p3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 10
    invoke-virtual {p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzj()Landroid/widget/TextView;

    .line 13
    move-result-object p3

    .line 14
    invoke-virtual {p3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 17
    invoke-virtual {p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzk()Landroid/widget/TextView;

    .line 20
    move-result-object p3

    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-virtual {p3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 25
    invoke-virtual {p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzf()Landroid/widget/TextView;

    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/Review;->getOriginalText()Ljava/lang/String;

    .line 32
    move-result-object p2

    .line 33
    if-nez p2, :cond_0

    .line 35
    const-string p2, ""

    .line 37
    :cond_0
    invoke-static {p0, p2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zzi(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 40
    iget-object p0, p1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zze:Lkotlin/jvm/functions/Function0;

    .line 42
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 45
    return-void
.end method

.method static synthetic zzc(Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;Lcom/google/android/libraries/places/api/model/Review;Landroid/view/View;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzi()Landroid/widget/TextView;

    .line 4
    move-result-object p3

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 9
    invoke-virtual {p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzj()Landroid/widget/TextView;

    .line 12
    move-result-object p3

    .line 13
    invoke-virtual {p3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 16
    invoke-virtual {p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzk()Landroid/widget/TextView;

    .line 19
    move-result-object p3

    .line 20
    const/16 v0, 0x8

    .line 22
    invoke-virtual {p3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 25
    invoke-virtual {p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzf()Landroid/widget/TextView;

    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/Review;->getText()Ljava/lang/String;

    .line 32
    move-result-object p2

    .line 33
    if-nez p2, :cond_0

    .line 35
    const-string p2, ""

    .line 37
    :cond_0
    invoke-static {p0, p2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zzi(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 40
    iget-object p0, p1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zze:Lkotlin/jvm/functions/Function0;

    .line 42
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 45
    return-void
.end method

.method static synthetic zzd(Landroid/content/Context;Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;Lcom/google/android/libraries/places/api/model/Review;Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zzh(Landroid/content/Context;Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;Lcom/google/android/libraries/places/api/model/Review;Landroid/view/View;)V

    .line 4
    return-void
.end method

.method static synthetic zze(Landroid/content/Context;Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;Lcom/google/android/libraries/places/api/model/Review;Landroid/view/MenuItem;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zzg(Landroid/content/Context;Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;Lcom/google/android/libraries/places/api/model/Review;Landroid/view/MenuItem;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic zzf(Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;)Lcom/google/android/libraries/places/internal/zzpi;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zzg:Lcom/google/android/libraries/places/internal/zzpi;

    .line 3
    return-object p0
.end method

.method private static final zzg(Landroid/content/Context;Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;Lcom/google/android/libraries/places/api/model/Review;Landroid/view/MenuItem;)Z
    .locals 1

    .prologue
    .line 1
    invoke-interface {p3}, Landroid/view/MenuItem;->getItemId()I

    .line 4
    move-result p3

    .line 5
    sget v0, Lcom/google/android/libraries/places/R$id;->report_review_menu_option:I

    .line 7
    if-ne p3, v0, :cond_0

    .line 9
    new-instance p3, Landroid/content/Intent;

    .line 11
    const-string v0, "android.intent.action.VIEW"

    .line 13
    invoke-direct {p3, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 16
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/Review;->getFlagContentUri()Landroid/net/Uri;

    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p3, p2}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 23
    const/4 p2, 0x1

    .line 24
    :try_start_0
    invoke-virtual {p0, p3}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    return p2

    .line 28
    :catch_0
    new-instance p3, Lcom/google/android/libraries/places/internal/zzph;

    .line 30
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 33
    iget p1, p1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zzd:I

    .line 35
    invoke-direct {p3, p0, p1}, Lcom/google/android/libraries/places/internal/zzph;-><init>(Landroid/content/Context;I)V

    .line 38
    invoke-virtual {p3}, Landroid/app/Dialog;->show()V

    .line 41
    return p2

    .line 42
    :cond_0
    const/4 p0, 0x0

    .line 43
    return p0
.end method

.method private static final zzh(Landroid/content/Context;Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;Lcom/google/android/libraries/places/api/model/Review;Landroid/view/View;)V
    .locals 1

    .prologue
    .line 1
    new-instance p3, Landroid/content/Intent;

    .line 3
    const-string v0, "android.intent.action.VIEW"

    .line 5
    invoke-direct {p3, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/Review;->getAuthorAttribution()Lcom/google/android/libraries/places/api/model/AuthorAttribution;

    .line 11
    move-result-object p2

    .line 12
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/AuthorAttribution;->getUri()Ljava/lang/String;

    .line 15
    move-result-object p2

    .line 16
    if-eqz p2, :cond_0

    .line 18
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 21
    move-result-object p2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p2, 0x0

    .line 24
    :goto_0
    invoke-virtual {p3, p2}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 27
    :try_start_0
    invoke-virtual {p0, p3}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    return-void

    .line 31
    :catch_0
    new-instance p2, Lcom/google/android/libraries/places/internal/zzph;

    .line 33
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 36
    iget p1, p1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zzd:I

    .line 38
    invoke-direct {p2, p0, p1}, Lcom/google/android/libraries/places/internal/zzph;-><init>(Landroid/content/Context;I)V

    .line 41
    invoke-virtual {p2}, Landroid/app/Dialog;->show()V

    .line 44
    return-void
.end method

.method private static final zzi(Landroid/view/View;Ljava/lang/CharSequence;)V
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
.method public final getItemCount()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zzb:Ljava/util/List;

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
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;

    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zza(Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;I)V

    .line 6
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
    sget v0, Lcom/google/android/libraries/places/R$layout;->place_details_reviews_item:I

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 20
    move-result-object p1

    .line 21
    new-instance p2, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;

    .line 23
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 26
    invoke-direct {p2, p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;-><init>(Landroid/view/View;)V

    .line 29
    return-object p2
.end method

.method public final zza(Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;I)V
    .locals 13
    .param p1    # Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "viewHolder"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zzb:Ljava/util/List;

    .line 8
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object p2

    .line 12
    check-cast p2, Lcom/google/android/libraries/places/api/model/Review;

    .line 14
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/Review;->getAuthorAttribution()Lcom/google/android/libraries/places/api/model/AuthorAttribution;

    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Lcom/google/android/libraries/places/api/model/AuthorAttribution;->getPhotoUri()Ljava/lang/String;

    .line 27
    move-result-object v4

    .line 28
    sget v1, Lcom/google/android/libraries/places/R$drawable;->review_author_image_placeholder:I

    .line 30
    invoke-virtual {v0, v1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 33
    move-result-object v6

    .line 34
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzb()Landroid/widget/ImageView;

    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1, v6}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 41
    if-eqz v4, :cond_0

    .line 43
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zzc:Lkotlinx/coroutines/r0;

    .line 45
    new-instance v2, Lcom/google/android/libraries/places/widget/internal/placedetails/zzch;

    .line 47
    const/4 v7, 0x0

    .line 48
    move-object v3, p0

    .line 49
    move-object v5, p1

    .line 50
    invoke-direct/range {v2 .. v7}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzch;-><init>(Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;Ljava/lang/String;Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;Landroid/graphics/drawable/Drawable;Lkotlin/coroutines/Continuation;)V

    .line 53
    const/4 v11, 0x3

    .line 54
    const/4 v12, 0x0

    .line 55
    const/4 v8, 0x0

    .line 56
    const/4 v9, 0x0

    .line 57
    move-object v7, v1

    .line 58
    move-object v10, v2

    .line 59
    invoke-static/range {v7 .. v12}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 62
    goto :goto_0

    .line 63
    :cond_0
    move-object v3, p0

    .line 64
    move-object v5, p1

    .line 65
    :goto_0
    invoke-virtual {v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzc()Landroid/widget/TextView;

    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/Review;->getAuthorAttribution()Lcom/google/android/libraries/places/api/model/AuthorAttribution;

    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v1}, Lcom/google/android/libraries/places/api/model/AuthorAttribution;->getName()Ljava/lang/String;

    .line 76
    move-result-object v1

    .line 77
    invoke-static {p1, v1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zzi(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 80
    invoke-virtual {v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzd()Landroid/widget/TextView;

    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/Review;->getRelativePublishTimeDescription()Ljava/lang/String;

    .line 87
    move-result-object v1

    .line 88
    invoke-static {p1, v1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zzi(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 91
    invoke-virtual {v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zze()Lcom/google/android/libraries/places/widget/internal/placedetails/RatingStarsView;

    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/Review;->getRating()Ljava/lang/Double;

    .line 98
    move-result-object v1

    .line 99
    const-string v2, "getRating(...)"

    .line 101
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    invoke-virtual {v1}, Ljava/lang/Number;->doubleValue()D

    .line 107
    move-result-wide v1

    .line 108
    invoke-virtual {p1, v1, v2}, Lcom/google/android/libraries/places/widget/internal/placedetails/RatingStarsView;->zza(D)V

    .line 111
    invoke-virtual {v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzf()Landroid/widget/TextView;

    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/Review;->getText()Ljava/lang/String;

    .line 118
    move-result-object v1

    .line 119
    if-nez v1, :cond_1

    .line 121
    const-string v1, ""

    .line 123
    :cond_1
    invoke-static {p1, v1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zzi(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 126
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/Review;->getTextLanguageCode()Ljava/lang/String;

    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/Review;->getOriginalTextLanguageCode()Ljava/lang/String;

    .line 133
    move-result-object v1

    .line 134
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 137
    move-result p1

    .line 138
    const/16 v1, 0x8

    .line 140
    if-nez p1, :cond_3

    .line 142
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/Review;->getTextLanguageCode()Ljava/lang/String;

    .line 145
    move-result-object p1

    .line 146
    if-eqz p1, :cond_3

    .line 148
    invoke-static {p1}, Lkotlin/text/StringsKt;->O3(Ljava/lang/CharSequence;)Z

    .line 151
    move-result p1

    .line 152
    if-eqz p1, :cond_2

    .line 154
    goto :goto_1

    .line 155
    :cond_2
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/Review;->getOriginalTextLanguageCode()Ljava/lang/String;

    .line 158
    move-result-object p1

    .line 159
    if-eqz p1, :cond_3

    .line 161
    invoke-static {p1}, Lkotlin/text/StringsKt;->O3(Ljava/lang/CharSequence;)Z

    .line 164
    move-result p1

    .line 165
    if-nez p1, :cond_3

    .line 167
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/Review;->getOriginalTextLanguageCode()Ljava/lang/String;

    .line 170
    move-result-object p1

    .line 171
    const-string v2, "null cannot be cast to non-null type kotlin.String"

    .line 173
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 176
    invoke-static {p1}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    .line 179
    move-result-object p1

    .line 180
    invoke-virtual {p1}, Ljava/util/Locale;->getDisplayName()Ljava/lang/String;

    .line 183
    move-result-object p1

    .line 184
    const-string v2, "getDisplayName(...)"

    .line 186
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 189
    sget v2, Lcom/google/android/libraries/places/R$string;->place_details_see_original:I

    .line 191
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 194
    move-result-object p1

    .line 195
    invoke-virtual {v0, v2, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 198
    move-result-object p1

    .line 199
    const-string v2, "getString(...)"

    .line 201
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 204
    invoke-virtual {v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzj()Landroid/widget/TextView;

    .line 207
    move-result-object v2

    .line 208
    invoke-static {v2, p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zzi(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 211
    invoke-virtual {v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzj()Landroid/widget/TextView;

    .line 214
    move-result-object p1

    .line 215
    new-instance v2, Lcom/google/android/libraries/places/widget/internal/placedetails/zzce;

    .line 217
    invoke-direct {v2, v5, p0, p2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzce;-><init>(Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;Lcom/google/android/libraries/places/api/model/Review;)V

    .line 220
    invoke-virtual {p1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 223
    invoke-virtual {v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzk()Landroid/widget/TextView;

    .line 226
    move-result-object p1

    .line 227
    new-instance v2, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbz;

    .line 229
    invoke-direct {v2, v5, p0, p2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbz;-><init>(Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;Lcom/google/android/libraries/places/api/model/Review;)V

    .line 232
    invoke-virtual {p1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 235
    invoke-virtual {v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzl()Landroid/view/View;

    .line 238
    move-result-object p1

    .line 239
    const/4 v2, 0x0

    .line 240
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 243
    invoke-virtual {v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzi()Landroid/widget/TextView;

    .line 246
    move-result-object p1

    .line 247
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 250
    invoke-virtual {v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzk()Landroid/widget/TextView;

    .line 253
    move-result-object p1

    .line 254
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 257
    goto :goto_2

    .line 258
    :cond_3
    :goto_1
    invoke-virtual {v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzl()Landroid/view/View;

    .line 261
    move-result-object p1

    .line 262
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 265
    invoke-virtual {v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzi()Landroid/widget/TextView;

    .line 268
    move-result-object p1

    .line 269
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 272
    invoke-virtual {v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzj()Landroid/widget/TextView;

    .line 275
    move-result-object p1

    .line 276
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 279
    invoke-virtual {v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzk()Landroid/widget/TextView;

    .line 282
    move-result-object p1

    .line 283
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 286
    :goto_2
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/Review;->getVisitDate()Lcom/google/android/libraries/places/api/model/LocalDate;

    .line 289
    move-result-object p1

    .line 290
    if-eqz p1, :cond_4

    .line 292
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 295
    move-result-object v1

    .line 296
    const-string v2, "getInstance(...)"

    .line 298
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 301
    invoke-virtual {v1}, Ljava/util/Calendar;->clear()V

    .line 304
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/model/LocalDate;->getYear()I

    .line 307
    move-result v2

    .line 308
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/model/LocalDate;->getMonth()I

    .line 311
    move-result v4

    .line 312
    add-int/lit8 v4, v4, -0x1

    .line 314
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/model/LocalDate;->getDay()I

    .line 317
    move-result p1

    .line 318
    invoke-virtual {v1, v2, v4, p1}, Ljava/util/Calendar;->set(III)V

    .line 321
    sget p1, Lcom/google/android/libraries/places/R$string;->place_details_visited_text:I

    .line 323
    sget-object v2, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zzf:Lkotlin/Lazy;

    .line 325
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 328
    move-result-object v2

    .line 329
    check-cast v2, Ljava/text/SimpleDateFormat;

    .line 331
    invoke-virtual {v1}, Ljava/util/Calendar;->getTime()Ljava/util/Date;

    .line 334
    move-result-object v1

    .line 335
    invoke-virtual {v2, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 338
    move-result-object v1

    .line 339
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 342
    move-result-object v1

    .line 343
    invoke-virtual {v0, p1, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 346
    move-result-object p1

    .line 347
    goto :goto_3

    .line 348
    :cond_4
    const/4 p1, 0x0

    .line 349
    :goto_3
    invoke-virtual {v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzg()Landroid/widget/TextView;

    .line 352
    move-result-object v1

    .line 353
    invoke-static {v1, p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;->zzi(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 356
    invoke-virtual {v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zzh()Landroid/widget/ImageView;

    .line 359
    move-result-object p1

    .line 360
    new-instance v1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzca;

    .line 362
    invoke-direct {v1, v0, p0, p2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzca;-><init>(Landroid/content/Context;Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;Lcom/google/android/libraries/places/api/model/Review;)V

    .line 365
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 368
    invoke-virtual {v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zza()Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 371
    move-result-object p1

    .line 372
    new-instance v1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcb;

    .line 374
    invoke-direct {v1, v0, p0, p2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcb;-><init>(Landroid/content/Context;Lcom/google/android/libraries/places/widget/internal/placedetails/zzci;Lcom/google/android/libraries/places/api/model/Review;)V

    .line 377
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 380
    invoke-virtual {v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zza()Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 383
    move-result-object p1

    .line 384
    iget-object v1, v5, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 386
    const-string v2, "itemView"

    .line 388
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 391
    const/16 v2, 0x30

    .line 393
    invoke-static {p1, v1, v0, v2, v2}, Lcom/google/android/libraries/places/internal/zzol;->zza(Landroid/view/View;Landroid/view/View;Landroid/content/Context;II)V

    .line 396
    invoke-virtual {v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zza()Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 399
    move-result-object p1

    .line 400
    sget v1, Lcom/google/android/libraries/places/R$string;->place_details_view_review_author_content_description:I

    .line 402
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/Review;->getAuthorAttribution()Lcom/google/android/libraries/places/api/model/AuthorAttribution;

    .line 405
    move-result-object p2

    .line 406
    invoke-virtual {p2}, Lcom/google/android/libraries/places/api/model/AuthorAttribution;->getName()Ljava/lang/String;

    .line 409
    move-result-object p2

    .line 410
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 413
    move-result-object p2

    .line 414
    invoke-virtual {v0, v1, p2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 417
    move-result-object p2

    .line 418
    invoke-virtual {p1, p2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 421
    invoke-virtual {v5}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzcf;->zza()Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 424
    move-result-object p1

    .line 425
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzol;->zzb(Landroid/view/View;)V

    .line 428
    return-void
.end method
