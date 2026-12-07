.class public final Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/widget/internal/photoviewer/zze;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u0000 H2\u00020\u00012\u00020\u0002:\u0003IJHB\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0019\u0010\u0008\u001a\u00020\u00072\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0014\u00a2\u0006\u0004\u0008\u000b\u0010\tJ\u000f\u0010\u000c\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0007H\u0014\u00a2\u0006\u0004\u0008\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0004J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u0014J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u0014J\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u0014J\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u001f\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\"\u0010!J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008#\u0010\u0014J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u001fH\u0002\u00a2\u0006\u0004\u0008%\u0010&J%\u0010+\u001a\u00020\u00072\u000c\u0010)\u001a\u0008\u0012\u0004\u0012\u00020(0\'2\u0006\u0010*\u001a\u00020\u001fH\u0002\u00a2\u0006\u0004\u0008+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u00081\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u00084\u00105R\u001c\u00106\u001a\u0008\u0012\u0004\u0012\u00020(0\'8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u00086\u00107R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u00089\u0010:R\u0016\u0010;\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R\u0016\u0010=\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008=\u0010<R+\u0010D\u001a\u00020\u001f2\u0006\u0010>\u001a\u00020\u001f8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008?\u0010@\u001a\u0004\u0008A\u0010B\"\u0004\u0008C\u0010&R\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008F\u0010G\u00a8\u0006K"
    }
    d2 = {
        "Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;",
        "Landroidx/appcompat/app/AppCompatActivity;",
        "Lcom/google/android/libraries/places/widget/internal/photoviewer/PhotoViewerFragment$PhotoNavigationListener;",
        "<init>",
        "()V",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "",
        "onCreate",
        "(Landroid/os/Bundle;)V",
        "outState",
        "onSaveInstanceState",
        "onGoToPreviousImage",
        "onGoToNextImage",
        "onDestroy",
        "finish",
        "openUserProfile",
        "Landroid/view/View;",
        "anchorView",
        "showPopupMenu",
        "(Landroid/view/View;)V",
        "",
        "uri",
        "openUriInBrowser",
        "(Ljava/lang/String;)V",
        "view",
        "adjustBottomMarginForEdgeToEdge",
        "adjustStartMargin",
        "adjustEndMargin",
        "Landroidx/core/graphics/m;",
        "insets",
        "",
        "getStartInset",
        "(Landroidx/core/graphics/m;Landroid/view/View;)I",
        "getEndInset",
        "adjustIndicatorMargins",
        "selectedItem",
        "updateUI",
        "(I)V",
        "",
        "Lcom/google/android/libraries/places/widget/internal/photoviewer/PhotoPageData;",
        "photoPageDataList",
        "initialIndex",
        "hookupThePhotos",
        "(Ljava/util/List;I)V",
        "Landroidx/viewpager2/widget/ViewPager2;",
        "viewPager",
        "Landroidx/viewpager2/widget/ViewPager2;",
        "Landroid/widget/ImageView;",
        "userProfileImageView",
        "Landroid/widget/ImageView;",
        "Landroid/widget/TextView;",
        "userName",
        "Landroid/widget/TextView;",
        "pageDataList",
        "Ljava/util/List;",
        "Lcom/google/android/libraries/places/widget/internal/placedetails/AnalyticsReporter;",
        "analyticsReporter",
        "Lcom/google/android/libraries/places/widget/internal/placedetails/AnalyticsReporter;",
        "numberOfPhotosShownInGallery",
        "I",
        "previousPhotoIndex",
        "<set-?>",
        "themeResId$delegate",
        "Lkotlin/properties/ReadWriteProperty;",
        "getThemeResId",
        "()I",
        "setThemeResId",
        "themeResId",
        "Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity$ThemeDimensionHelper;",
        "themeDimensionHelper",
        "Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity$ThemeDimensionHelper;",
        "Companion",
        "ParcelablePhotoPageDataList",
        "ThemeDimensionHelper",
        "java.com.google.android.libraries.places.widget.internal.photoviewer_ui_3p"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity$Companion;
    .annotation build Lqd/l;
    .end annotation
.end field

.field static final synthetic zza:[Lkotlin/reflect/KProperty;


# instance fields
.field private zzb:Landroidx/viewpager2/widget/ViewPager2;

.field private zzc:Landroid/widget/ImageView;

.field private zzd:Landroid/widget/TextView;

.field private zze:Ljava/util/List;

.field private zzf:Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;

.field private zzg:I

.field private zzh:I

.field private final zzi:Lkotlin/properties/ReadWriteProperty;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private zzj:Lcom/google/android/libraries/places/widget/internal/photoviewer/zzx;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    const-class v0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;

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
    sput-object v1, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zza:[Lkotlin/reflect/KProperty;

    .line 19
    new-instance v0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity$Companion;

    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-direct {v0, v1}, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 25
    sput-object v0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->Companion:Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity$Companion;

    .line 27
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzh:I

    .line 7
    sget-object v0, Lkotlin/properties/Delegates;->a:Lkotlin/properties/Delegates;

    .line 9
    invoke-virtual {v0}, Lkotlin/properties/Delegates;->a()Lkotlin/properties/ReadWriteProperty;

    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzi:Lkotlin/properties/ReadWriteProperty;

    .line 15
    return-void
.end method

.method public static final synthetic access$getNumberOfPhotosShownInGallery$p(Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;)I
    .locals 0
    .param p0    # Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzg:I

    .line 3
    return p0
.end method

.method public static final synthetic access$getPreviousPhotoIndex$p(Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;)I
    .locals 0
    .param p0    # Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzh:I

    .line 3
    return p0
.end method

.method public static final synthetic access$setNumberOfPhotosShownInGallery$p(Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;I)V
    .locals 0
    .param p0    # Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzg:I

    .line 3
    return-void
.end method

.method public static final synthetic access$setPreviousPhotoIndex$p(Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;I)V
    .locals 0
    .param p0    # Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzh:I

    .line 3
    return-void
.end method

.method public static final synthetic access$updateUI(Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;I)V
    .locals 0
    .param p0    # Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzj(I)V

    .line 4
    return-void
.end method

.method static synthetic zza(Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzf:Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    invoke-virtual {p1, p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;->zzh(Landroid/content/Context;)V

    .line 8
    invoke-virtual {p0}, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->finish()V

    .line 11
    return-void

    .line 12
    :cond_0
    const-string p0, "analyticsReporter"

    .line 14
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 17
    const/4 p0, 0x0

    .line 18
    throw p0
.end method

.method static synthetic zzb(Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzh()V

    .line 4
    return-void
.end method

.method static synthetic zzc(Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;Landroid/view/MenuItem;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzk(Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;Landroid/view/MenuItem;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic zzd(Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;FLandroid/view/View;Landroidx/core/view/o3;)Landroidx/core/view/o3;
    .locals 1

    .prologue
    .line 1
    const-string p0, "v"

    .line 3
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string p0, "insets"

    .line 8
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const/16 p0, 0x207

    .line 13
    invoke-virtual {p3, p0}, Landroidx/core/view/o3;->f(I)Landroidx/core/graphics/m;

    .line 16
    move-result-object p0

    .line 17
    const-string v0, "getInsets(...)"

    .line 19
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_0

    .line 28
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 30
    invoke-static {p0, p2}, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzm(Landroidx/core/graphics/m;Landroid/view/View;)I

    .line 33
    move-result p0

    .line 34
    float-to-int p1, p1

    .line 35
    add-int/2addr p0, p1

    .line 36
    invoke-virtual {v0, p0}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 39
    invoke-virtual {p2, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 42
    return-object p3

    .line 43
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 45
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"

    .line 47
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 50
    throw p0
.end method

.method static synthetic zze(Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;FLandroid/view/View;Landroidx/core/view/o3;)Landroidx/core/view/o3;
    .locals 1

    .prologue
    .line 1
    const-string p0, "v"

    .line 3
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string p0, "insets"

    .line 8
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const/16 p0, 0x207

    .line 13
    invoke-virtual {p3, p0}, Landroidx/core/view/o3;->f(I)Landroidx/core/graphics/m;

    .line 16
    move-result-object p0

    .line 17
    const-string v0, "getInsets(...)"

    .line 19
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_0

    .line 28
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 30
    invoke-static {p0, p2}, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzl(Landroidx/core/graphics/m;Landroid/view/View;)I

    .line 33
    move-result p0

    .line 34
    float-to-int p1, p1

    .line 35
    add-int/2addr p0, p1

    .line 36
    invoke-virtual {v0, p0}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    .line 39
    invoke-virtual {p2, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 42
    return-object p3

    .line 43
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 45
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"

    .line 47
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 50
    throw p0
.end method

.method static synthetic zzf(Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;FLandroid/view/View;Landroidx/core/view/o3;)Landroidx/core/view/o3;
    .locals 2

    .prologue
    .line 1
    const-string p0, "v"

    .line 3
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string p0, "insets"

    .line 8
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const/16 p0, 0x207

    .line 13
    invoke-virtual {p3, p0}, Landroidx/core/view/o3;->f(I)Landroidx/core/graphics/m;

    .line 16
    move-result-object p0

    .line 17
    const-string v0, "getInsets(...)"

    .line 19
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_0

    .line 28
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 30
    iget v1, p0, Landroidx/core/graphics/m;->b:I

    .line 32
    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 34
    invoke-static {p0, p2}, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzm(Landroidx/core/graphics/m;Landroid/view/View;)I

    .line 37
    move-result v1

    .line 38
    float-to-int p1, p1

    .line 39
    add-int/2addr v1, p1

    .line 40
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 43
    invoke-static {p0, p2}, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzl(Landroidx/core/graphics/m;Landroid/view/View;)I

    .line 46
    move-result p0

    .line 47
    add-int/2addr p0, p1

    .line 48
    invoke-virtual {v0, p0}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    .line 51
    invoke-virtual {p2, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 54
    return-object p3

    .line 55
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 57
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"

    .line 59
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 62
    throw p0
.end method

.method private final zzg()I
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zza:[Lkotlin/reflect/KProperty;

    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 6
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzi:Lkotlin/properties/ReadWriteProperty;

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

.method private final zzh()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zze:Ljava/util/List;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 6
    iget-object v2, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzb:Landroidx/viewpager2/widget/ViewPager2;

    .line 8
    if-eqz v2, :cond_1

    .line 10
    invoke-virtual {v2}, Landroidx/viewpager2/widget/ViewPager2;->h()I

    .line 13
    move-result v1

    .line 14
    invoke-static {v0, v1}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzd;

    .line 20
    if-eqz v0, :cond_0

    .line 22
    invoke-virtual {v0}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzd;->zzf()Ljava/lang/String;

    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_0

    .line 28
    invoke-direct {p0, v0}, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzi(Ljava/lang/String;)V

    .line 31
    :cond_0
    return-void

    .line 32
    :cond_1
    const-string v0, "viewPager"

    .line 34
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 37
    throw v1

    .line 38
    :cond_2
    const-string v0, "pageDataList"

    .line 40
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 43
    throw v1
.end method

.method private final zzi(Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 3
    const-string v1, "android.intent.action.VIEW"

    .line 5
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 8
    move-result-object p1

    .line 9
    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 12
    :try_start_0
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    return-void

    .line 16
    :catch_0
    new-instance p1, Lcom/google/android/libraries/places/internal/zzph;

    .line 18
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzg()I

    .line 21
    move-result v0

    .line 22
    invoke-direct {p1, p0, v0}, Lcom/google/android/libraries/places/internal/zzph;-><init>(Landroid/content/Context;I)V

    .line 25
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 28
    return-void
.end method

.method private final zzj(I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zze:Ljava/util/List;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 6
    invoke-static {v0, p1}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzd;

    .line 12
    if-eqz p1, :cond_2

    .line 14
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzd:Landroid/widget/TextView;

    .line 16
    if-eqz v0, :cond_1

    .line 18
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzd;->zzd()Ljava/lang/String;

    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 25
    invoke-static {p0}, Lcom/bumptech/glide/b;->G(Landroidx/fragment/app/FragmentActivity;)Lcom/bumptech/glide/k;

    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzd;->zze()Ljava/lang/String;

    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v0, p1}, Lcom/bumptech/glide/k;->D(Ljava/lang/String;)Lcom/bumptech/glide/j;

    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Lcom/bumptech/glide/request/a;->m()Lcom/bumptech/glide/request/a;

    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Lcom/bumptech/glide/j;

    .line 43
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzc:Landroid/widget/ImageView;

    .line 45
    if-eqz v0, :cond_0

    .line 47
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/j;->n1(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/r;

    .line 50
    return-void

    .line 51
    :cond_0
    const-string p1, "userProfileImageView"

    .line 53
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 56
    throw v1

    .line 57
    :cond_1
    const-string p1, "userName"

    .line 59
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 62
    throw v1

    .line 63
    :cond_2
    return-void

    .line 64
    :cond_3
    const-string p1, "pageDataList"

    .line 66
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 69
    throw v1
.end method

.method private static final zzk(Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;Landroid/view/MenuItem;)Z
    .locals 3

    .prologue
    .line 1
    const-string v0, "menuItem"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 9
    move-result p1

    .line 10
    sget v0, Lcom/google/android/libraries/places/R$id;->report_a_photo:I

    .line 12
    if-ne p1, v0, :cond_4

    .line 14
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zze:Ljava/util/List;

    .line 16
    const/4 v0, 0x0

    .line 17
    if-eqz p1, :cond_3

    .line 19
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzb:Landroidx/viewpager2/widget/ViewPager2;

    .line 21
    if-eqz v1, :cond_2

    .line 23
    invoke-virtual {v1}, Landroidx/viewpager2/widget/ViewPager2;->h()I

    .line 26
    move-result v1

    .line 27
    invoke-static {p1, v1}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzd;

    .line 33
    const/4 v1, 0x1

    .line 34
    if-eqz p1, :cond_1

    .line 36
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzd;->zzc()Ljava/lang/String;

    .line 39
    move-result-object p1

    .line 40
    if-eqz p1, :cond_1

    .line 42
    iget-object v2, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzf:Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;

    .line 44
    if-eqz v2, :cond_0

    .line 46
    invoke-virtual {v2, p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;->zzi(Landroid/content/Context;)V

    .line 49
    invoke-direct {p0, p1}, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzi(Ljava/lang/String;)V

    .line 52
    return v1

    .line 53
    :cond_0
    const-string p0, "analyticsReporter"

    .line 55
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 58
    throw v0

    .line 59
    :cond_1
    return v1

    .line 60
    :cond_2
    const-string p0, "viewPager"

    .line 62
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 65
    throw v0

    .line 66
    :cond_3
    const-string p0, "pageDataList"

    .line 68
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 71
    throw v0

    .line 72
    :cond_4
    const/4 p0, 0x0

    .line 73
    return p0
.end method

.method private static final zzl(Landroidx/core/graphics/m;Landroid/view/View;)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutDirection()I

    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x1

    .line 6
    if-ne p1, v0, :cond_0

    .line 8
    iget p0, p0, Landroidx/core/graphics/m;->a:I

    .line 10
    return p0

    .line 11
    :cond_0
    iget p0, p0, Landroidx/core/graphics/m;->c:I

    .line 13
    return p0
.end method

.method private static final zzm(Landroidx/core/graphics/m;Landroid/view/View;)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutDirection()I

    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x1

    .line 6
    if-ne p1, v0, :cond_0

    .line 8
    iget p0, p0, Landroidx/core/graphics/m;->c:I

    .line 10
    return p0

    .line 11
    :cond_0
    iget p0, p0, Landroidx/core/graphics/m;->a:I

    .line 13
    return p0
.end method


# virtual methods
.method public finish()V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Landroid/app/Activity;->finish()V

    .line 4
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzf:Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    iget v1, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzg:I

    .line 10
    invoke-virtual {v0, p0, v1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;->zzj(Landroid/content/Context;I)V

    .line 13
    return-void

    .line 14
    :cond_0
    const-string v0, "analyticsReporter"

    .line 16
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 19
    const/4 v0, 0x0

    .line 20
    throw v0
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 8
    .param p1    # Landroid/os/Bundle;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 4
    const-string v1, "extra-number-of-photos-shown-in-gallery"

    .line 6
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 9
    move-result v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v1, v0

    .line 12
    :goto_0
    iput v1, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzg:I

    .line 14
    const/4 v1, -0x1

    .line 15
    if-eqz p1, :cond_1

    .line 17
    const-string v2, "extra-previous-photo-index"

    .line 19
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 22
    move-result v2

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v2, v1

    .line 25
    :goto_1
    iput v2, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzh:I

    .line 27
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 34
    move-result-object v2

    .line 35
    if-eqz v2, :cond_14

    .line 37
    iget-object v3, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzi:Lkotlin/properties/ReadWriteProperty;

    .line 39
    const-string v4, "extra-theme-res-id"

    .line 41
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 44
    move-result v2

    .line 45
    sget-object v4, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zza:[Lkotlin/reflect/KProperty;

    .line 47
    aget-object v4, v4, v0

    .line 49
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    move-result-object v2

    .line 53
    invoke-interface {v3, p0, v4, v2}, Lkotlin/properties/ReadWriteProperty;->b(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V

    .line 56
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzg()I

    .line 59
    move-result v2

    .line 60
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->setTheme(I)V

    .line 63
    invoke-super {p0, p1}, Landroidx/fragment/app/FragmentActivity;->onCreate(Landroid/os/Bundle;)V

    .line 66
    sget p1, Lcom/google/android/libraries/places/R$layout;->places_lightbox_activity:I

    .line 68
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 71
    new-instance p1, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzx;

    .line 73
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzg()I

    .line 76
    move-result v2

    .line 77
    invoke-direct {p1, p0, v2}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzx;-><init>(Landroid/content/Context;I)V

    .line 80
    iput-object p1, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzj:Lcom/google/android/libraries/places/widget/internal/photoviewer/zzx;

    .line 82
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->getSupportActionBar()Landroidx/appcompat/app/ActionBar;

    .line 85
    move-result-object p1

    .line 86
    if-eqz p1, :cond_2

    .line 88
    invoke-virtual {p1}, Landroidx/appcompat/app/ActionBar;->C()V

    .line 91
    :cond_2
    const/4 p1, 0x3

    .line 92
    const/4 v2, 0x0

    .line 93
    invoke-static {p0, v2, v2, p1, v2}, Landroidx/activity/j0;->d(Landroidx/activity/ComponentActivity;Landroidx/activity/u1;Landroidx/activity/u1;ILjava/lang/Object;)V

    .line 96
    sget p1, Lcom/google/android/libraries/places/R$id;->photo_pager:I

    .line 98
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 101
    move-result-object p1

    .line 102
    check-cast p1, Landroidx/viewpager2/widget/ViewPager2;

    .line 104
    iput-object p1, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzb:Landroidx/viewpager2/widget/ViewPager2;

    .line 106
    sget p1, Lcom/google/android/libraries/places/R$id;->profile_image:I

    .line 108
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 111
    move-result-object p1

    .line 112
    check-cast p1, Landroid/widget/ImageView;

    .line 114
    iput-object p1, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzc:Landroid/widget/ImageView;

    .line 116
    sget p1, Lcom/google/android/libraries/places/R$id;->user_name:I

    .line 118
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 121
    move-result-object p1

    .line 122
    check-cast p1, Landroid/widget/TextView;

    .line 124
    iput-object p1, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzd:Landroid/widget/TextView;

    .line 126
    sget p1, Lcom/google/android/libraries/places/R$id;->selection_indicator:I

    .line 128
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 131
    move-result-object p1

    .line 132
    check-cast p1, Lcom/google/android/libraries/places/widget/internal/photoviewer/PageSelectionIndicator;

    .line 134
    sget v3, Lcom/google/android/libraries/places/R$id;->close_button:I

    .line 136
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 139
    move-result-object v3

    .line 140
    sget v4, Lcom/google/android/libraries/places/R$id;->more_button:I

    .line 142
    invoke-virtual {p0, v4}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 145
    move-result-object v4

    .line 146
    sget v5, Lcom/google/android/libraries/places/R$id;->user_profile_container:I

    .line 148
    invoke-virtual {p0, v5}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 151
    move-result-object v5

    .line 152
    new-instance v6, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzw;

    .line 154
    invoke-direct {v6, p0}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzw;-><init>(Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;)V

    .line 157
    invoke-virtual {v3, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 160
    new-instance v6, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzp;

    .line 162
    invoke-direct {v6, p0}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzp;-><init>(Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;)V

    .line 165
    invoke-virtual {v4, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 168
    new-instance v4, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzq;

    .line 170
    invoke-direct {v4, p0}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzq;-><init>(Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;)V

    .line 173
    invoke-virtual {v5, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 176
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 179
    iget-object v4, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzj:Lcom/google/android/libraries/places/widget/internal/photoviewer/zzx;

    .line 181
    const-string v6, "themeDimensionHelper"

    .line 183
    if-eqz v4, :cond_13

    .line 185
    invoke-virtual {v4}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzx;->zza()F

    .line 188
    move-result v4

    .line 189
    new-instance v7, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzv;

    .line 191
    invoke-direct {v7, p0, v4}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzv;-><init>(Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;F)V

    .line 194
    invoke-static {p1, v7}, Landroidx/core/view/y1;->l2(Landroid/view/View;Landroidx/core/view/d1;)V

    .line 197
    iget-object v4, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzj:Lcom/google/android/libraries/places/widget/internal/photoviewer/zzx;

    .line 199
    if-eqz v4, :cond_12

    .line 201
    invoke-virtual {v4}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzx;->zza()F

    .line 204
    move-result v4

    .line 205
    new-instance v7, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzu;

    .line 207
    invoke-direct {v7, p0, v4}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzu;-><init>(Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;F)V

    .line 210
    invoke-static {v3, v7}, Landroidx/core/view/y1;->l2(Landroid/view/View;Landroidx/core/view/d1;)V

    .line 213
    iget-object v3, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzj:Lcom/google/android/libraries/places/widget/internal/photoviewer/zzx;

    .line 215
    if-eqz v3, :cond_11

    .line 217
    invoke-virtual {v3}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzx;->zza()F

    .line 220
    move-result v3

    .line 221
    new-instance v4, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzt;

    .line 223
    invoke-direct {v4, p0, v3}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzt;-><init>(Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;F)V

    .line 226
    invoke-static {v5, v4}, Landroidx/core/view/y1;->l2(Landroid/view/View;Landroidx/core/view/d1;)V

    .line 229
    sget v3, Lcom/google/android/libraries/places/R$id;->google_maps_logo:I

    .line 231
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 234
    move-result-object v3

    .line 235
    const-string v4, "findViewById(...)"

    .line 237
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 240
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzg()I

    .line 243
    move-result v4

    .line 244
    sget-object v5, Lcom/google/android/libraries/places/R$styleable;->PlacesMaterialThemeAttrs:[I

    .line 246
    const-string v7, "PlacesMaterialThemeAttrs"

    .line 248
    invoke-static {v5, v7}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 251
    invoke-virtual {p0, v4, v5}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 254
    move-result-object v4

    .line 255
    iget-object v5, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzj:Lcom/google/android/libraries/places/widget/internal/photoviewer/zzx;

    .line 257
    if-eqz v5, :cond_10

    .line 259
    invoke-virtual {v5}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzx;->zzb()F

    .line 262
    move-result v5

    .line 263
    new-instance v6, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzs;

    .line 265
    invoke-direct {v6, v3, v5}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzs;-><init>(Landroid/view/View;F)V

    .line 268
    invoke-static {v3, v6}, Landroidx/core/view/y1;->l2(Landroid/view/View;Landroidx/core/view/d1;)V

    .line 271
    invoke-virtual {v4}, Landroid/content/res/TypedArray;->recycle()V

    .line 274
    iget-object v3, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzb:Landroidx/viewpager2/widget/ViewPager2;

    .line 276
    const-string v4, "viewPager"

    .line 278
    if-eqz v3, :cond_f

    .line 280
    const/4 v5, 0x4

    .line 281
    invoke-virtual {v3, v5}, Landroidx/viewpager2/widget/ViewPager2;->D(I)V

    .line 284
    iget-object v3, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzb:Landroidx/viewpager2/widget/ViewPager2;

    .line 286
    if-eqz v3, :cond_e

    .line 288
    new-instance v5, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzy;

    .line 290
    invoke-direct {v5, p0}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzy;-><init>(Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;)V

    .line 293
    invoke-virtual {v3, v5}, Landroidx/viewpager2/widget/ViewPager2;->u(Landroidx/viewpager2/widget/ViewPager2$j;)V

    .line 296
    iget-object v3, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzb:Landroidx/viewpager2/widget/ViewPager2;

    .line 298
    if-eqz v3, :cond_d

    .line 300
    new-instance v5, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzm;

    .line 302
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 305
    move-result-object v6

    .line 306
    const-string v7, "getSupportFragmentManager(...)"

    .line 308
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 311
    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->getLifecycle()Landroidx/lifecycle/d0;

    .line 314
    move-result-object v7

    .line 315
    invoke-direct {v5, v6, v7}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzm;-><init>(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/d0;)V

    .line 318
    invoke-virtual {v3, v5}, Landroidx/viewpager2/widget/ViewPager2;->z(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 321
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 324
    move-result-object v3

    .line 325
    invoke-virtual {v3}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 328
    move-result-object v3

    .line 329
    if-eqz v3, :cond_c

    .line 331
    const-string v5, "extra-start-index"

    .line 333
    invoke-virtual {v3, v5, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 336
    move-result v5

    .line 337
    const-string v6, "extra-analytics-reporter"

    .line 339
    const-class v7, Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;

    .line 341
    invoke-static {v3, v6, v7}, Lcom/google/android/libraries/places/internal/zzoq;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Landroid/os/Parcelable;

    .line 344
    move-result-object v6

    .line 345
    check-cast v6, Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;

    .line 347
    iput-object v6, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzf:Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;

    .line 349
    iget v6, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzh:I

    .line 351
    if-eq v6, v1, :cond_3

    .line 353
    move v5, v6

    .line 354
    :cond_3
    const-string v1, "extra-photo-page-data-list"

    .line 356
    const-class v6, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzo;

    .line 358
    invoke-static {v3, v1, v6}, Lcom/google/android/libraries/places/internal/zzoq;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Landroid/os/Parcelable;

    .line 361
    move-result-object v1

    .line 362
    check-cast v1, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzo;

    .line 364
    invoke-virtual {v1}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzo;->zza()Ljava/util/List;

    .line 367
    move-result-object v1

    .line 368
    iput-object v1, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zze:Ljava/util/List;

    .line 370
    if-eqz v1, :cond_b

    .line 372
    sget v3, Lcom/google/android/libraries/places/R$id;->photo_pager:I

    .line 374
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 377
    move-result-object v3

    .line 378
    check-cast v3, Landroidx/viewpager2/widget/ViewPager2;

    .line 380
    if-eqz v3, :cond_5

    .line 382
    invoke-virtual {v3}, Landroidx/viewpager2/widget/ViewPager2;->g()Landroidx/recyclerview/widget/RecyclerView$h;

    .line 385
    move-result-object v3

    .line 386
    if-eqz v3, :cond_5

    .line 388
    instance-of v6, v3, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzm;

    .line 390
    if-eqz v6, :cond_5

    .line 392
    check-cast v3, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzm;

    .line 394
    invoke-virtual {v3, v1}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzm;->zza(Ljava/util/List;)V

    .line 397
    invoke-virtual {v3}, Landroidx/recyclerview/widget/RecyclerView$h;->notifyDataSetChanged()V

    .line 400
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzb:Landroidx/viewpager2/widget/ViewPager2;

    .line 402
    if-eqz v1, :cond_4

    .line 404
    invoke-virtual {v1, v5, v0}, Landroidx/viewpager2/widget/ViewPager2;->B(IZ)V

    .line 407
    invoke-direct {p0, v5}, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzj(I)V

    .line 410
    goto :goto_2

    .line 411
    :cond_4
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 414
    throw v2

    .line 415
    :cond_5
    :goto_2
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzb:Landroidx/viewpager2/widget/ViewPager2;

    .line 417
    if-eqz v1, :cond_a

    .line 419
    iget-object v3, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzf:Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;

    .line 421
    if-eqz v3, :cond_9

    .line 423
    invoke-virtual {v1}, Landroidx/viewpager2/widget/ViewPager2;->g()Landroidx/recyclerview/widget/RecyclerView$h;

    .line 426
    move-result-object v4

    .line 427
    if-eqz v4, :cond_6

    .line 429
    invoke-virtual {v4}, Landroidx/recyclerview/widget/RecyclerView$h;->getItemCount()I

    .line 432
    move-result v2

    .line 433
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 436
    move-result-object v2

    .line 437
    :cond_6
    if-nez v2, :cond_7

    .line 439
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 442
    move-result-object v0

    .line 443
    const-string v1, "getContext(...)"

    .line 445
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 448
    invoke-virtual {v3, v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;->zzk(Landroid/content/Context;)V

    .line 451
    goto :goto_4

    .line 452
    :cond_7
    invoke-virtual {p1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 455
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 458
    move-result v2

    .line 459
    move v3, v0

    .line 460
    :goto_3
    if-ge v3, v2, :cond_8

    .line 462
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 465
    move-result-object v4

    .line 466
    invoke-static {v4}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 469
    move-result-object v4

    .line 470
    sget v6, Lcom/google/android/libraries/places/R$layout;->page_indicator:I

    .line 472
    invoke-virtual {v4, v6, p1, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 475
    move-result-object v4

    .line 476
    const-string v6, "null cannot be cast to non-null type android.view.View"

    .line 478
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 481
    invoke-virtual {p1, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 484
    add-int/lit8 v3, v3, 0x1

    .line 486
    goto :goto_3

    .line 487
    :cond_8
    new-instance v0, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzb;

    .line 489
    invoke-direct {v0, p1}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzb;-><init>(Lcom/google/android/libraries/places/widget/internal/photoviewer/PageSelectionIndicator;)V

    .line 492
    invoke-virtual {v1, v0}, Landroidx/viewpager2/widget/ViewPager2;->u(Landroidx/viewpager2/widget/ViewPager2$j;)V

    .line 495
    :goto_4
    invoke-virtual {p1, v5}, Lcom/google/android/libraries/places/widget/internal/photoviewer/PageSelectionIndicator;->zza(I)V

    .line 498
    return-void

    .line 499
    :cond_9
    const-string p1, "analyticsReporter"

    .line 501
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 504
    throw v2

    .line 505
    :cond_a
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 508
    throw v2

    .line 509
    :cond_b
    const-string p1, "pageDataList"

    .line 511
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 514
    throw v2

    .line 515
    :cond_c
    return-void

    .line 516
    :cond_d
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 519
    throw v2

    .line 520
    :cond_e
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 523
    throw v2

    .line 524
    :cond_f
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 527
    throw v2

    .line 528
    :cond_10
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 531
    throw v2

    .line 532
    :cond_11
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 535
    throw v2

    .line 536
    :cond_12
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 539
    throw v2

    .line 540
    :cond_13
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 543
    throw v2

    .line 544
    :cond_14
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 546
    const-string v0, "Required value was null."

    .line 548
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 551
    throw p1
.end method

.method protected onDestroy()V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->onDestroy()V

    .line 4
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzb:Landroidx/viewpager2/widget/ViewPager2;

    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {v0, v1}, Landroidx/viewpager2/widget/ViewPager2;->z(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 12
    return-void

    .line 13
    :cond_0
    const-string v0, "viewPager"

    .line 15
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 18
    throw v1
.end method

.method public onGoToNextImage()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzb:Landroidx/viewpager2/widget/ViewPager2;

    .line 3
    const-string v1, "viewPager"

    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v0, :cond_2

    .line 8
    iget-object v3, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zze:Ljava/util/List;

    .line 10
    if-eqz v3, :cond_1

    .line 12
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 15
    move-result v3

    .line 16
    add-int/lit8 v3, v3, -0x1

    .line 18
    iget-object v4, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzb:Landroidx/viewpager2/widget/ViewPager2;

    .line 20
    if-eqz v4, :cond_0

    .line 22
    invoke-virtual {v4}, Landroidx/viewpager2/widget/ViewPager2;->h()I

    .line 25
    move-result v1

    .line 26
    add-int/lit8 v1, v1, 0x1

    .line 28
    invoke-static {v3, v1}, Ljava/lang/Math;->min(II)I

    .line 31
    move-result v1

    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-virtual {v0, v1, v2}, Landroidx/viewpager2/widget/ViewPager2;->B(IZ)V

    .line 36
    return-void

    .line 37
    :cond_0
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 40
    throw v2

    .line 41
    :cond_1
    const-string v0, "pageDataList"

    .line 43
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 46
    throw v2

    .line 47
    :cond_2
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 50
    throw v2
.end method

.method public onGoToPreviousImage()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzb:Landroidx/viewpager2/widget/ViewPager2;

    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "viewPager"

    .line 6
    if-eqz v0, :cond_1

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->h()I

    .line 13
    move-result v1

    .line 14
    add-int/lit8 v1, v1, -0x1

    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 20
    move-result v1

    .line 21
    invoke-virtual {v0, v1, v2}, Landroidx/viewpager2/widget/ViewPager2;->B(IZ)V

    .line 24
    return-void

    .line 25
    :cond_0
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 28
    throw v1

    .line 29
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 32
    throw v1
.end method

.method protected onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2
    .param p1    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "outState"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 9
    const-string v0, "extra-number-of-photos-shown-in-gallery"

    .line 11
    iget v1, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzg:I

    .line 13
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 16
    const-string v0, "extra-previous-photo-index"

    .line 18
    iget v1, p0, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->zzh:I

    .line 20
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 23
    return-void
.end method
