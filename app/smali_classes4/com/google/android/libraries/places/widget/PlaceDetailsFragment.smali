.class public final Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;
.super Landroidx/fragment/app/Fragment;
.source "com.google.android.libraries.places:places@@5.0.0"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Companion;,
        Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0008\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\r\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u0000 \u008a\u00012\u00020\u0001:\u0006\u0088\u0001\u0089\u0001\u008a\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0012\u0010>\u001a\u00020?2\u0008\u0010@\u001a\u0004\u0018\u00010AH\u0016J$\u0010B\u001a\u00020\u00052\u0006\u0010C\u001a\u00020D2\u0008\u0010E\u001a\u0004\u0018\u00010F2\u0008\u0010@\u001a\u0004\u0018\u00010AH\u0016J\u001a\u0010G\u001a\u00020?2\u0006\u0010H\u001a\u00020\u00052\u0008\u0010@\u001a\u0004\u0018\u00010AH\u0016J\u0010\u0010I\u001a\u00020?2\u0006\u0010J\u001a\u00020\u0005H\u0002J\u0010\u0010K\u001a\u00020?2\u0006\u0010L\u001a\u00020MH\u0002J\u0010\u0010N\u001a\u00020?2\u0006\u0010O\u001a\u00020AH\u0016J\u0008\u0010P\u001a\u00020=H\u0002J\u0008\u0010Q\u001a\u00020=H\u0002J\u0008\u0010R\u001a\u00020?H\u0002J\u0008\u0010S\u001a\u00020?H\u0002J\u0010\u0010T\u001a\u00020?2\u0006\u0010U\u001a\u00020VH\u0007J\u0010\u0010W\u001a\u00020?2\u0006\u0010X\u001a\u00020VH\u0007J\u0010\u0010Y\u001a\u00020?2\u0006\u0010Z\u001a\u00020[H\u0007J\u0010\u0010\\\u001a\u00020?2\u0006\u0010]\u001a\u000202H\u0007J\u0008\u0010^\u001a\u00020_H\u0002J\u0008\u0010`\u001a\u00020?H\u0002J\u0008\u0010a\u001a\u00020?H\u0002J\u0010\u0010d\u001a\u00020?2\u0006\u0010e\u001a\u000204H\u0002J\u0010\u0010f\u001a\u00020?2\u0006\u0010g\u001a\u00020hH\u0002J\u0008\u0010i\u001a\u00020=H\u0002J\u0008\u0010j\u001a\u00020?H\u0002J\u0014\u0010k\u001a\u00020?2\n\u0010l\u001a\u00060mj\u0002`nH\u0002J\"\u0010o\u001a\u00020?2\u0006\u0010H\u001a\u00020\u00052\u0008\u0010p\u001a\u0004\u0018\u00010q2\u0006\u0010r\u001a\u00020=H\u0002J1\u0010s\u001a\u00020?2\u0006\u0010t\u001a\u00020u2\u0006\u0010v\u001a\u00020\u00072\u0012\u0010w\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00050x\"\u00020\u0005H\u0002\u00a2\u0006\u0002\u0010yJ\u0018\u0010z\u001a\u00020?2\u0006\u0010v\u001a\u00020\u00072\u0006\u0010{\u001a\u00020=H\u0002J\u0010\u0010|\u001a\u00020?2\u0006\u0010v\u001a\u00020\u0007H\u0002J\u000e\u0010}\u001a\u0008\u0012\u0004\u0012\u00020.0)H\u0002J\u0010\u0010~\u001a\u00020?2\u0006\u0010g\u001a\u00020hH\u0002J\u0008\u0010\u007f\u001a\u00020?H\u0002J\u0011\u0010\u0080\u0001\u001a\u00020?2\u0006\u0010H\u001a\u00020\u0005H\u0002J\u000e\u0010\u0081\u0001\u001a\u00030\u0082\u0001*\u00020\'H\u0002J\u000e\u0010\u0083\u0001\u001a\u00030\u0084\u0001*\u00020*H\u0002J\u0013\u0010\u0085\u0001\u001a\u00020?2\u0008\u0010\u0086\u0001\u001a\u00030\u0087\u0001H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000c\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\'X\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010(\u001a\u0008\u0012\u0004\u0012\u00020*0)X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010-\u001a\u0008\u0012\u0004\u0012\u00020.0)X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e\u00a2\u0006\u0002\n\u0000R+\u00105\u001a\u0002042\u0006\u00103\u001a\u0002048B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008:\u0010;\u001a\u0004\u00086\u00107\"\u0004\u00088\u00109R\u000e\u0010<\u001a\u00020=X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020cX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u008b\u0001"
    }
    d2 = {
        "Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;",
        "Landroidx/fragment/app/Fragment;",
        "<init>",
        "()V",
        "collageLayout",
        "Landroid/view/View;",
        "image",
        "Landroid/widget/ImageView;",
        "image2",
        "image3",
        "displayName",
        "Landroid/widget/TextView;",
        "summary",
        "genAiContent",
        "genAiSummary",
        "genAiDisclosure",
        "genAiMenu",
        "Landroid/widget/ImageButton;",
        "summaryAndTabsDivider",
        "tabLayout",
        "Lcom/google/android/material/tabs/TabLayout;",
        "tabsAndTabContentDivider",
        "viewPager",
        "Landroidx/viewpager2/widget/ViewPager2;",
        "pagerAdapter",
        "Lcom/google/android/libraries/places/widget/internal/placedetails/TabsPagerAdapter;",
        "loadingProgressBar",
        "Landroid/widget/ProgressBar;",
        "loadingFailedMessage",
        "metadataViewController",
        "Lcom/google/android/libraries/places/widget/internal/placedetails/MetadataViewController;",
        "attributionImage",
        "legalDisclosuresIcon",
        "numberOfPhotosChipLabel",
        "numberOfPhotosChip",
        "loadFailureUi",
        "image2CardView",
        "image3CardView",
        "orientation",
        "Lcom/google/android/libraries/places/widget/model/Orientation;",
        "content",
        "",
        "Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;",
        "analyticsReporter",
        "Lcom/google/android/libraries/places/widget/internal/placedetails/AnalyticsReporter;",
        "fieldsToLoad",
        "Lcom/google/android/libraries/places/api/model/Place$Field;",
        "viewModel",
        "Lcom/google/android/libraries/places/widget/internal/placedetails/PlaceDetailsViewModel;",
        "_placeLoadListener",
        "Lcom/google/android/libraries/places/widget/PlaceLoadListener;",
        "<set-?>",
        "",
        "themeResId",
        "getThemeResId",
        "()I",
        "setThemeResId",
        "(I)V",
        "themeResId$delegate",
        "Lkotlin/properties/ReadWriteProperty;",
        "showLegalDisclosuresDialog",
        "",
        "onCreate",
        "",
        "savedInstanceState",
        "Landroid/os/Bundle;",
        "onCreateView",
        "inflater",
        "Landroid/view/LayoutInflater;",
        "container",
        "Landroid/view/ViewGroup;",
        "onViewCreated",
        "view",
        "showPopupMenu",
        "anchorView",
        "openUriInBrowser",
        "uri",
        "Landroid/net/Uri;",
        "onSaveInstanceState",
        "outState",
        "isRatingPresented",
        "isReviewsPresented",
        "openLegalDisclosuresDialog",
        "updateNumberOfPhotosChipLabel",
        "loadWithPlaceId",
        "placeId",
        "",
        "loadWithResourceName",
        "resourceName",
        "loadWithCoordinates",
        "coordinates",
        "Lcom/google/android/gms/maps/model/LatLng;",
        "setPlaceLoadListener",
        "listener",
        "createRequestConfigs",
        "Lcom/google/android/libraries/places/widget/internal/placedetails/PlaceDetailsViewModel$RequestConfiguration;",
        "showLoadingState",
        "updateImageButton",
        "onClickListener",
        "Landroid/view/View$OnClickListener;",
        "startPhotoPager",
        "index",
        "updateUi",
        "place",
        "Lcom/google/android/libraries/places/api/model/Place;",
        "showGenerativeSummaryIfAvailable",
        "hideAllContent",
        "onPlaceLoadFailed",
        "e",
        "Ljava/lang/Exception;",
        "Lkotlin/Exception;",
        "setContent",
        "text",
        "",
        "contentSelected",
        "updateImage",
        "placeImage",
        "Lcom/google/android/libraries/places/widget/internal/placedetails/PlaceImage;",
        "imageView",
        "wrapperViews",
        "",
        "(Lcom/google/android/libraries/places/widget/internal/placedetails/PlaceImage;Landroid/widget/ImageView;[Landroid/view/View;)V",
        "configureImportanceForAccessibility",
        "isImportant",
        "handleFailureForViewTarget",
        "contentToPlaceFields",
        "setUpTabs",
        "onTabsContentUpdated",
        "updatePagerViewHeight",
        "toAnalyticsOrientation",
        "Lcom/google/common/logging/location/PlacesProto$PlaceDetailsWidgetProto$PlaceDetailsWidgetOrientation;",
        "toAnalyticsContent",
        "Lcom/google/common/logging/location/PlacesProto$PlaceDetailsWidgetProto$PlaceDetailsWidgetContent;",
        "setTestComponent",
        "component",
        "Lcom/google/android/libraries/places/widget/internal/inject/PlacesWidgetComponent;",
        "Content",
        "ParcelableContentList",
        "Companion",
        "java.com.google.android.libraries.places.widget_place_details_3p"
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
.field public static final ALL_CONTENT:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;",
            ">;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final Companion:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Companion;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final STANDARD_CONTENT:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;",
            ">;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final zzJ:Landroid/net/Uri;
    .annotation build Lqd/l;
    .end annotation
.end field

.field static final synthetic zza:[Lkotlin/reflect/KProperty;


# instance fields
.field private zzA:Lcom/google/android/libraries/places/widget/model/Orientation;

.field private zzB:Ljava/util/List;

.field private zzC:Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;

.field private zzD:Ljava/util/List;

.field private zzE:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

.field private zzF:Lcom/google/android/libraries/places/widget/PlaceLoadListener;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final zzG:Lkotlin/properties/ReadWriteProperty;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private zzH:Z

.field private final zzI:Landroid/view/View$OnClickListener;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private zzb:Landroid/view/View;

.field private zzc:Landroid/widget/ImageView;

.field private zzd:Landroid/widget/ImageView;

.field private zze:Landroid/widget/ImageView;

.field private zzf:Landroid/widget/TextView;

.field private zzg:Landroid/widget/TextView;

.field private zzh:Landroid/view/View;

.field private zzi:Landroid/widget/TextView;

.field private zzj:Landroid/widget/TextView;

.field private zzk:Landroid/widget/ImageButton;

.field private zzl:Landroid/view/View;

.field private zzm:Lcom/google/android/material/tabs/TabLayout;

.field private zzn:Landroid/view/View;

.field private zzo:Landroidx/viewpager2/widget/ViewPager2;

.field private zzp:Lcom/google/android/libraries/places/widget/internal/placedetails/zzck;

.field private zzq:Landroid/widget/ProgressBar;

.field private zzr:Landroid/widget/TextView;

.field private zzs:Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;

.field private zzt:Landroid/widget/ImageView;

.field private zzu:Landroid/widget/ImageView;

.field private zzv:Landroid/widget/TextView;

.field private zzw:Landroid/view/View;

.field private zzx:Landroid/view/View;

.field private zzy:Landroid/view/View;

.field private zzz:Landroid/view/View;


# direct methods
.method static constructor <clinit>()V
    .locals 14

    .prologue
    .line 1
    const-class v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;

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
    sput-object v1, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zza:[Lkotlin/reflect/KProperty;

    .line 19
    new-instance v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Companion;

    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-direct {v0, v1}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 25
    sput-object v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->Companion:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Companion;

    .line 27
    const-string v0, "https://support.google.com/local-listings/answer/9851099"

    .line 29
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 32
    move-result-object v0

    .line 33
    sput-object v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzJ:Landroid/net/Uri;

    .line 35
    sget-object v1, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->MEDIA:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 37
    sget-object v2, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->ADDRESS:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 39
    sget-object v3, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->RATING:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 41
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->TYPE:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 43
    sget-object v5, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->PRICE:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 45
    sget-object v6, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->ACCESSIBLE_ENTRANCE_ICON:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 47
    sget-object v7, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->SUMMARY:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 49
    sget-object v8, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->OPENING_HOURS:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 51
    sget-object v9, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->WEBSITE:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 53
    sget-object v10, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->PHONE_NUMBER:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 55
    sget-object v11, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->TYPE_SPECIFIC_HIGHLIGHTS:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 57
    sget-object v12, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->REVIEWS:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 59
    sget-object v13, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->FEATURES:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 61
    filled-new-array/range {v1 .. v13}, [Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 64
    move-result-object v0

    .line 65
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 68
    move-result-object v0

    .line 69
    sput-object v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->STANDARD_CONTENT:Ljava/util/List;

    .line 71
    invoke-static {}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->getEntries()Lkotlin/enums/EnumEntries;

    .line 74
    move-result-object v0

    .line 75
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->a6(Ljava/lang/Iterable;)Ljava/util/List;

    .line 78
    move-result-object v0

    .line 79
    sput-object v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->ALL_CONTENT:Ljava/util/List;

    .line 81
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
    iput-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzG:Lkotlin/properties/ReadWriteProperty;

    .line 12
    new-instance v0, Lcom/google/android/libraries/places/widget/zzad;

    .line 14
    invoke-direct {v0, p0}, Lcom/google/android/libraries/places/widget/zzad;-><init>(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;)V

    .line 17
    iput-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzI:Landroid/view/View$OnClickListener;

    .line 19
    return-void
.end method

.method public static final newInstance(Ljava/util/List;)Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;
    .locals 1
    .param p0    # Ljava/util/List;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;",
            ">;)",
            "Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->Companion:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Companion;

    invoke-virtual {v0, p0}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Companion;->newInstance(Ljava/util/List;)Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;

    move-result-object p0

    return-object p0
.end method

.method public static final newInstance(Ljava/util/List;Lcom/google/android/libraries/places/widget/model/Orientation;)Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;
    .locals 1
    .param p0    # Ljava/util/List;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p1    # Lcom/google/android/libraries/places/widget/model/Orientation;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;",
            ">;",
            "Lcom/google/android/libraries/places/widget/model/Orientation;",
            ")",
            "Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 2
    sget-object v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->Companion:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Companion;

    invoke-virtual {v0, p0, p1}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Companion;->newInstance(Ljava/util/List;Lcom/google/android/libraries/places/widget/model/Orientation;)Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;

    move-result-object p0

    return-object p0
.end method

.method public static final newInstance(Ljava/util/List;Lcom/google/android/libraries/places/widget/model/Orientation;I)Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;
    .locals 1
    .param p0    # Ljava/util/List;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p1    # Lcom/google/android/libraries/places/widget/model/Orientation;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;",
            ">;",
            "Lcom/google/android/libraries/places/widget/model/Orientation;",
            "I)",
            "Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 3
    sget-object v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->Companion:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Companion;

    invoke-virtual {v0, p0, p1, p2}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Companion;->newInstance(Ljava/util/List;Lcom/google/android/libraries/places/widget/model/Orientation;I)Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;

    move-result-object p0

    return-object p0
.end method

.method private final varargs zzA(Lcom/google/android/libraries/places/widget/internal/placedetails/zzbq;Landroid/widget/ImageView;[Landroid/view/View;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireView()Landroid/view/View;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/google/android/libraries/places/widget/zzab;

    .line 7
    invoke-direct {v1, p0, p1, p2, p3}, Lcom/google/android/libraries/places/widget/zzab;-><init>(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;Lcom/google/android/libraries/places/widget/internal/placedetails/zzbq;Landroid/widget/ImageView;[Landroid/view/View;)V

    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 13
    return-void
.end method

.method private final zzB(Landroid/widget/ImageView;Z)V
    .locals 1

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    const/4 p2, 0x1

    .line 4
    invoke-virtual {p1, p2}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 10
    move-result-object p2

    .line 11
    sget v0, Lcom/google/android/libraries/places/R$string;->place_details_image_content_description:I

    .line 13
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p1, p2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 20
    return-void

    .line 21
    :cond_0
    const/4 p2, 0x4

    .line 22
    invoke-virtual {p1, p2}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 25
    const/4 p2, 0x0

    .line 26
    invoke-virtual {p1, p2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 29
    return-void
.end method

.method private final zzC()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzo:Landroidx/viewpager2/widget/ViewPager2;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 6
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->h()I

    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getChildFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 13
    move-result-object v2

    .line 14
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 21
    move-result v3

    .line 22
    new-instance v4, Ljava/lang/StringBuilder;

    .line 24
    add-int/lit8 v3, v3, 0x1

    .line 26
    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 29
    const-string v3, "f"

    .line 31
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v2, v3}, Landroidx/fragment/app/FragmentManager;->w0(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    .line 44
    move-result-object v2

    .line 45
    if-eqz v2, :cond_0

    .line 47
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 50
    move-result-object v1

    .line 51
    :cond_0
    if-eqz v1, :cond_1

    .line 53
    new-instance v0, Lcom/google/android/libraries/places/widget/zzt;

    .line 55
    invoke-direct {v0, v1, p0}, Lcom/google/android/libraries/places/widget/zzt;-><init>(Landroid/view/View;Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;)V

    .line 58
    invoke-virtual {v1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 61
    return-void

    .line 62
    :cond_1
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 69
    move-result v0

    .line 70
    new-instance v1, Ljava/lang/StringBuilder;

    .line 72
    add-int/lit8 v0, v0, 0x22

    .line 74
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 77
    return-void

    .line 78
    :cond_2
    const-string v0, "viewPager"

    .line 80
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 83
    throw v1
.end method

.method public static final synthetic zza(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;Lcom/google/android/libraries/places/api/model/Place;)V
    .locals 22
    .param p0    # Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p1    # Lcom/google/android/libraries/places/api/model/Place;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzq:Landroid/widget/ProgressBar;

    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_27

    .line 8
    const/16 v3, 0x8

    .line 10
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 13
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzf:Landroid/widget/TextView;

    .line 15
    if-eqz v1, :cond_26

    .line 17
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/libraries/places/api/model/Place;->getDisplayName()Ljava/lang/String;

    .line 20
    move-result-object v4

    .line 21
    const/4 v5, 0x1

    .line 22
    invoke-direct {v0, v1, v4, v5}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzz(Landroid/view/View;Ljava/lang/CharSequence;Z)V

    .line 25
    iget-object v6, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzs:Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;

    .line 27
    const-string v1, "metadataViewController"

    .line 29
    if-eqz v6, :cond_25

    .line 31
    iget-object v4, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 33
    const-string v5, "content"

    .line 35
    if-eqz v4, :cond_24

    .line 37
    sget-object v7, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->RATING:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 39
    invoke-interface {v4, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 42
    move-result v8

    .line 43
    iget-object v4, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 45
    if-eqz v4, :cond_23

    .line 47
    sget-object v7, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->TYPE:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 49
    invoke-interface {v4, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 52
    move-result v9

    .line 53
    iget-object v4, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 55
    if-eqz v4, :cond_22

    .line 57
    sget-object v7, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->PRICE:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 59
    invoke-interface {v4, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 62
    move-result v10

    .line 63
    iget-object v4, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 65
    if-eqz v4, :cond_21

    .line 67
    sget-object v7, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->ACCESSIBLE_ENTRANCE_ICON:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 69
    invoke-interface {v4, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 72
    move-result v11

    .line 73
    iget-object v4, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 75
    if-eqz v4, :cond_20

    .line 77
    sget-object v7, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->OPEN_NOW_STATUS:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 79
    invoke-interface {v4, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 82
    move-result v12

    .line 83
    iget-object v13, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzC:Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;

    .line 85
    const-string v4, "analyticsReporter"

    .line 87
    if-eqz v13, :cond_1f

    .line 89
    move-object/from16 v7, p1

    .line 91
    invoke-virtual/range {v6 .. v13}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zza(Lcom/google/android/libraries/places/api/model/Place;ZZZZZLcom/google/android/libraries/places/widget/internal/placedetails/zzo;)V

    .line 94
    iget-object v6, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzs:Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;

    .line 96
    if-eqz v6, :cond_1e

    .line 98
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzC:Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;

    .line 100
    if-eqz v1, :cond_1d

    .line 102
    move-object/from16 v7, p1

    .line 104
    invoke-virtual {v6, v7, v1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzb(Lcom/google/android/libraries/places/api/model/Place;Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;)V

    .line 107
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 109
    if-eqz v1, :cond_1c

    .line 111
    sget-object v6, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->GENERATIVE_SUMMARY:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 113
    invoke-interface {v1, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 116
    move-result v1

    .line 117
    const-string v6, "genAiContent"

    .line 119
    const-string v8, "summary"

    .line 121
    const/4 v9, 0x0

    .line 122
    if-eqz v1, :cond_2

    .line 124
    invoke-direct {v0}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzx()Z

    .line 127
    move-result v1

    .line 128
    if-eqz v1, :cond_2

    .line 130
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzg:Landroid/widget/TextView;

    .line 132
    if-eqz v1, :cond_1

    .line 134
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 137
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzh:Landroid/view/View;

    .line 139
    if-eqz v1, :cond_0

    .line 141
    invoke-virtual {v1, v9}, Landroid/view/View;->setVisibility(I)V

    .line 144
    goto :goto_0

    .line 145
    :cond_0
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 148
    throw v2

    .line 149
    :cond_1
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 152
    throw v2

    .line 153
    :cond_2
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzg:Landroid/widget/TextView;

    .line 155
    if-eqz v1, :cond_1b

    .line 157
    invoke-virtual {v7}, Lcom/google/android/libraries/places/api/model/Place;->getEditorialSummary()Ljava/lang/String;

    .line 160
    move-result-object v8

    .line 161
    iget-object v10, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 163
    if-eqz v10, :cond_1a

    .line 165
    sget-object v11, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->SUMMARY:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 167
    invoke-interface {v10, v11}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 170
    move-result v10

    .line 171
    invoke-direct {v0, v1, v8, v10}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzz(Landroid/view/View;Ljava/lang/CharSequence;Z)V

    .line 174
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzh:Landroid/view/View;

    .line 176
    if-eqz v1, :cond_19

    .line 178
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 181
    :goto_0
    new-instance v14, Lcom/google/android/libraries/places/widget/internal/placedetails/zzck;

    .line 183
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getChildFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 186
    move-result-object v15

    .line 187
    const-string v1, "getChildFragmentManager(...)"

    .line 189
    invoke-static {v15, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 192
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getLifecycle()Landroidx/lifecycle/d0;

    .line 195
    move-result-object v1

    .line 196
    const-string v6, "<get-lifecycle>(...)"

    .line 198
    invoke-static {v1, v6}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 201
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 204
    move-result-object v6

    .line 205
    const-string v8, "requireContext(...)"

    .line 207
    invoke-static {v6, v8}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 210
    iget-object v10, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 212
    if-eqz v10, :cond_18

    .line 214
    sget-object v11, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->FEATURES:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 216
    invoke-interface {v10, v11}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 219
    move-result v18

    .line 220
    iget-object v10, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 222
    if-eqz v10, :cond_17

    .line 224
    sget-object v5, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->OPENING_HOURS:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 226
    invoke-interface {v10, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 229
    move-result v19

    .line 230
    invoke-direct {v0}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzr()I

    .line 233
    move-result v21

    .line 234
    move-object/from16 v16, v1

    .line 236
    move-object/from16 v17, v6

    .line 238
    move-object/from16 v20, v7

    .line 240
    invoke-direct/range {v14 .. v21}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzck;-><init>(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/d0;Landroid/content/Context;ZZLcom/google/android/libraries/places/api/model/Place;I)V

    .line 243
    iput-object v14, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzp:Lcom/google/android/libraries/places/widget/internal/placedetails/zzck;

    .line 245
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzo:Landroidx/viewpager2/widget/ViewPager2;

    .line 247
    const-string v5, "viewPager"

    .line 249
    if-eqz v1, :cond_16

    .line 251
    invoke-virtual {v1, v14}, Landroidx/viewpager2/widget/ViewPager2;->z(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 254
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzo:Landroidx/viewpager2/widget/ViewPager2;

    .line 256
    if-eqz v1, :cond_15

    .line 258
    new-instance v6, Lcom/google/android/libraries/places/widget/zzah;

    .line 260
    invoke-direct {v6, v0}, Lcom/google/android/libraries/places/widget/zzah;-><init>(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;)V

    .line 263
    invoke-virtual {v1, v6}, Landroidx/viewpager2/widget/ViewPager2;->u(Landroidx/viewpager2/widget/ViewPager2$j;)V

    .line 266
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzp:Lcom/google/android/libraries/places/widget/internal/placedetails/zzck;

    .line 268
    if-eqz v1, :cond_14

    .line 270
    invoke-virtual {v1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzck;->getItemCount()I

    .line 273
    move-result v1

    .line 274
    const/4 v6, 0x2

    .line 275
    const-string v7, "tabsAndTabContentDivider"

    .line 277
    const-string v10, "tabLayout"

    .line 279
    if-ge v1, v6, :cond_5

    .line 281
    iget-object v6, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzm:Lcom/google/android/material/tabs/TabLayout;

    .line 283
    if-eqz v6, :cond_4

    .line 285
    invoke-virtual {v6, v3}, Landroid/view/View;->setVisibility(I)V

    .line 288
    iget-object v6, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzn:Landroid/view/View;

    .line 290
    if-eqz v6, :cond_3

    .line 292
    invoke-virtual {v6, v3}, Landroid/view/View;->setVisibility(I)V

    .line 295
    goto :goto_1

    .line 296
    :cond_3
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 299
    throw v2

    .line 300
    :cond_4
    invoke-static {v10}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 303
    throw v2

    .line 304
    :cond_5
    iget-object v6, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzm:Lcom/google/android/material/tabs/TabLayout;

    .line 306
    if-eqz v6, :cond_13

    .line 308
    invoke-virtual {v6, v9}, Landroid/view/View;->setVisibility(I)V

    .line 311
    iget-object v6, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzn:Landroid/view/View;

    .line 313
    if-eqz v6, :cond_12

    .line 315
    invoke-virtual {v6, v9}, Landroid/view/View;->setVisibility(I)V

    .line 318
    :goto_1
    const-string v6, "summaryAndTabsDivider"

    .line 320
    if-nez v1, :cond_8

    .line 322
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzo:Landroidx/viewpager2/widget/ViewPager2;

    .line 324
    if-eqz v1, :cond_7

    .line 326
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 329
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzl:Landroid/view/View;

    .line 331
    if-eqz v1, :cond_6

    .line 333
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 336
    goto :goto_2

    .line 337
    :cond_6
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 340
    throw v2

    .line 341
    :cond_7
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 344
    throw v2

    .line 345
    :cond_8
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzo:Landroidx/viewpager2/widget/ViewPager2;

    .line 347
    if-eqz v1, :cond_11

    .line 349
    invoke-virtual {v1, v9}, Landroid/view/View;->setVisibility(I)V

    .line 352
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzl:Landroid/view/View;

    .line 354
    if-eqz v1, :cond_10

    .line 356
    invoke-virtual {v1, v9}, Landroid/view/View;->setVisibility(I)V

    .line 359
    :goto_2
    new-instance v1, Lcom/google/android/material/tabs/d;

    .line 361
    iget-object v3, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzm:Lcom/google/android/material/tabs/TabLayout;

    .line 363
    if-eqz v3, :cond_f

    .line 365
    iget-object v6, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzo:Landroidx/viewpager2/widget/ViewPager2;

    .line 367
    if-eqz v6, :cond_e

    .line 369
    new-instance v5, Lcom/google/android/libraries/places/widget/zzac;

    .line 371
    invoke-direct {v5, v0}, Lcom/google/android/libraries/places/widget/zzac;-><init>(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;)V

    .line 374
    invoke-direct {v1, v3, v6, v5}, Lcom/google/android/material/tabs/d;-><init>(Lcom/google/android/material/tabs/TabLayout;Landroidx/viewpager2/widget/ViewPager2;Lcom/google/android/material/tabs/d$b;)V

    .line 377
    invoke-virtual {v1}, Lcom/google/android/material/tabs/d;->a()V

    .line 380
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzc:Landroid/widget/ImageView;

    .line 382
    if-eqz v1, :cond_d

    .line 384
    iget-object v3, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzI:Landroid/view/View$OnClickListener;

    .line 386
    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 389
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzd:Landroid/widget/ImageView;

    .line 391
    if-eqz v1, :cond_c

    .line 393
    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 396
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zze:Landroid/widget/ImageView;

    .line 398
    if-eqz v1, :cond_b

    .line 400
    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 403
    invoke-static {}, Lcom/google/android/libraries/places/api/model/Place;->builder()Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 406
    move-result-object v1

    .line 407
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/libraries/places/api/model/Place;->getId()Ljava/lang/String;

    .line 410
    move-result-object v3

    .line 411
    invoke-virtual {v1, v3}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setId(Ljava/lang/String;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 414
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/libraries/places/api/model/Place;->getViewport()Lcom/google/android/gms/maps/model/LatLngBounds;

    .line 417
    move-result-object v3

    .line 418
    invoke-virtual {v1, v3}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setViewport(Lcom/google/android/gms/maps/model/LatLngBounds;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 421
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/libraries/places/api/model/Place;->getLocation()Lcom/google/android/gms/maps/model/LatLng;

    .line 424
    move-result-object v3

    .line 425
    invoke-virtual {v1, v3}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setLocation(Lcom/google/android/gms/maps/model/LatLng;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 428
    invoke-virtual {v1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->build()Lcom/google/android/libraries/places/api/model/Place;

    .line 431
    move-result-object v1

    .line 432
    iget-object v3, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzF:Lcom/google/android/libraries/places/widget/PlaceLoadListener;

    .line 434
    if-eqz v3, :cond_9

    .line 436
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 439
    invoke-interface {v3, v1}, Lcom/google/android/libraries/places/widget/PlaceLoadListener;->onSuccess(Lcom/google/android/libraries/places/api/model/Place;)V

    .line 442
    :cond_9
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzC:Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;

    .line 444
    if-eqz v1, :cond_a

    .line 446
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 449
    move-result-object v0

    .line 450
    invoke-static {v0, v8}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 453
    invoke-virtual {v1, v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;->zzc(Landroid/content/Context;)V

    .line 456
    return-void

    .line 457
    :cond_a
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 460
    throw v2

    .line 461
    :cond_b
    const-string v0, "image3"

    .line 463
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 466
    throw v2

    .line 467
    :cond_c
    const-string v0, "image2"

    .line 469
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 472
    throw v2

    .line 473
    :cond_d
    const-string v0, "image"

    .line 475
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 478
    throw v2

    .line 479
    :cond_e
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 482
    throw v2

    .line 483
    :cond_f
    invoke-static {v10}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 486
    throw v2

    .line 487
    :cond_10
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 490
    throw v2

    .line 491
    :cond_11
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 494
    throw v2

    .line 495
    :cond_12
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 498
    throw v2

    .line 499
    :cond_13
    invoke-static {v10}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 502
    throw v2

    .line 503
    :cond_14
    const-string v0, "pagerAdapter"

    .line 505
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 508
    throw v2

    .line 509
    :cond_15
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 512
    throw v2

    .line 513
    :cond_16
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 516
    throw v2

    .line 517
    :cond_17
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 520
    throw v2

    .line 521
    :cond_18
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 524
    throw v2

    .line 525
    :cond_19
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 528
    throw v2

    .line 529
    :cond_1a
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 532
    throw v2

    .line 533
    :cond_1b
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 536
    throw v2

    .line 537
    :cond_1c
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 540
    throw v2

    .line 541
    :cond_1d
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 544
    throw v2

    .line 545
    :cond_1e
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 548
    throw v2

    .line 549
    :cond_1f
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 552
    throw v2

    .line 553
    :cond_20
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 556
    throw v2

    .line 557
    :cond_21
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 560
    throw v2

    .line 561
    :cond_22
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 564
    throw v2

    .line 565
    :cond_23
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 568
    throw v2

    .line 569
    :cond_24
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 572
    throw v2

    .line 573
    :cond_25
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 576
    throw v2

    .line 577
    :cond_26
    const-string v0, "displayName"

    .line 579
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 582
    throw v2

    .line 583
    :cond_27
    const-string v0, "loadingProgressBar"

    .line 585
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 588
    throw v2
.end method

.method public static final synthetic zzb(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;Ljava/lang/Exception;)V
    .locals 3
    .param p0    # Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Exception;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzq:Landroid/widget/ProgressBar;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_4

    .line 6
    const/16 v2, 0x8

    .line 8
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 11
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzb:Landroid/view/View;

    .line 13
    if-eqz v0, :cond_3

    .line 15
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 18
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzr:Landroid/widget/TextView;

    .line 20
    if-eqz v0, :cond_2

    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 26
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzF:Lcom/google/android/libraries/places/widget/PlaceLoadListener;

    .line 28
    if-eqz v0, :cond_0

    .line 30
    invoke-interface {v0, p1}, Lcom/google/android/libraries/places/widget/PlaceLoadListener;->onFailure(Ljava/lang/Exception;)V

    .line 33
    :cond_0
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzC:Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;

    .line 35
    if-eqz p1, :cond_1

    .line 37
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 40
    move-result-object p0

    .line 41
    const-string v0, "requireContext(...)"

    .line 43
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    invoke-virtual {p1, p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;->zzd(Landroid/content/Context;)V

    .line 49
    return-void

    .line 50
    :cond_1
    const-string p0, "analyticsReporter"

    .line 52
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 55
    throw v1

    .line 56
    :cond_2
    const-string p0, "loadingFailedMessage"

    .line 58
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 61
    throw v1

    .line 62
    :cond_3
    const-string p0, "collageLayout"

    .line 64
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 67
    throw v1

    .line 68
    :cond_4
    const-string p0, "loadingProgressBar"

    .line 70
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 73
    throw v1
.end method

.method public static final synthetic zzc(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;)V
    .locals 0
    .param p0    # Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzC()V

    .line 4
    return-void
.end method

.method public static final synthetic zzd(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;)Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzE:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 3
    return-object p0
.end method

.method public static final synthetic zze(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;Landroid/widget/ImageView;)V
    .locals 3
    .param p0    # Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p1    # Landroid/widget/ImageView;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzc:Landroid/widget/ImageView;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_8

    .line 6
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 12
    iget-object p0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzx:Landroid/view/View;

    .line 14
    if-eqz p0, :cond_0

    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 20
    return-void

    .line 21
    :cond_0
    const-string p0, "loadFailureUi"

    .line 23
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 26
    throw v1

    .line 27
    :cond_1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzd:Landroid/widget/ImageView;

    .line 29
    if-eqz v0, :cond_7

    .line 31
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    move-result v0

    .line 35
    const/16 v2, 0x8

    .line 37
    if-eqz v0, :cond_3

    .line 39
    iget-object p0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzy:Landroid/view/View;

    .line 41
    if-eqz p0, :cond_2

    .line 43
    invoke-virtual {p0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 46
    return-void

    .line 47
    :cond_2
    const-string p0, "image2CardView"

    .line 49
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 52
    throw v1

    .line 53
    :cond_3
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zze:Landroid/widget/ImageView;

    .line 55
    if-eqz v0, :cond_6

    .line 57
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_5

    .line 63
    iget-object p0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzz:Landroid/view/View;

    .line 65
    if-eqz p0, :cond_4

    .line 67
    invoke-virtual {p0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 70
    return-void

    .line 71
    :cond_4
    const-string p0, "image3CardView"

    .line 73
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 76
    throw v1

    .line 77
    :cond_5
    return-void

    .line 78
    :cond_6
    const-string p0, "image3"

    .line 80
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 83
    throw v1

    .line 84
    :cond_7
    const-string p0, "image2"

    .line 86
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 89
    throw v1

    .line 90
    :cond_8
    const-string p0, "image"

    .line 92
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 95
    throw v1
.end method

.method static synthetic zzf(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;Landroid/view/View;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzc:Landroid/widget/ImageView;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_5

    .line 6
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    const/4 p1, 0x0

    .line 13
    invoke-direct {p0, p1}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzw(I)V

    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzd:Landroid/widget/ImageView;

    .line 19
    if-eqz v0, :cond_4

    .line 21
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 27
    const/4 p1, 0x1

    .line 28
    invoke-direct {p0, p1}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzw(I)V

    .line 31
    return-void

    .line 32
    :cond_1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zze:Landroid/widget/ImageView;

    .line 34
    if-eqz v0, :cond_3

    .line 36
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_2

    .line 42
    const/4 p1, 0x2

    .line 43
    invoke-direct {p0, p1}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzw(I)V

    .line 46
    :cond_2
    return-void

    .line 47
    :cond_3
    const-string p0, "image3"

    .line 49
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 52
    throw v1

    .line 53
    :cond_4
    const-string p0, "image2"

    .line 55
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 58
    throw v1

    .line 59
    :cond_5
    const-string p0, "image"

    .line 61
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 64
    throw v1
.end method

.method static synthetic zzg(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzt()V

    .line 4
    return-void
.end method

.method static synthetic zzh(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;Lkotlin/Unit;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzC()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method static synthetic zzi(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;Lcom/google/android/libraries/places/widget/internal/placedetails/zzbq;)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzE:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_8

    .line 6
    invoke-virtual {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zza()Landroidx/lifecycle/v0;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroidx/lifecycle/v0;->f()Ljava/lang/Object;

    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/google/android/libraries/places/api/model/Place;

    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v0, :cond_0

    .line 19
    invoke-virtual {v0}, Lcom/google/android/libraries/places/api/model/Place;->getPhotoMetadatas()Ljava/util/List;

    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 28
    move-result v0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v0, v2

    .line 31
    :goto_0
    const-string v3, "numberOfPhotosChip"

    .line 33
    if-nez v0, :cond_2

    .line 35
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzw:Landroid/view/View;

    .line 37
    if-eqz v0, :cond_1

    .line 39
    const/16 v2, 0x8

    .line 41
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 48
    throw v1

    .line 49
    :cond_2
    iget-object v4, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzv:Landroid/widget/TextView;

    .line 51
    if-eqz v4, :cond_7

    .line 53
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 56
    move-result-object v5

    .line 57
    sget v6, Lcom/google/android/libraries/places/R$plurals;->place_details_photo_count:I

    .line 59
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 62
    move-result-object v7

    .line 63
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 66
    move-result-object v7

    .line 67
    invoke-virtual {v5, v6, v0, v7}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v4, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 74
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzw:Landroid/view/View;

    .line 76
    if-eqz v0, :cond_6

    .line 78
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 81
    :goto_1
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 84
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzc:Landroid/widget/ImageView;

    .line 86
    const-string v2, "image"

    .line 88
    if-eqz v0, :cond_5

    .line 90
    iget-object v3, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzb:Landroid/view/View;

    .line 92
    if-eqz v3, :cond_4

    .line 94
    if-eqz v0, :cond_3

    .line 96
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 99
    move-result-object v1

    .line 100
    const-string v2, "null cannot be cast to non-null type android.view.View"

    .line 102
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 105
    check-cast v1, Landroid/view/View;

    .line 107
    filled-new-array {v3, v1}, [Landroid/view/View;

    .line 110
    move-result-object v1

    .line 111
    invoke-direct {p0, p1, v0, v1}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzA(Lcom/google/android/libraries/places/widget/internal/placedetails/zzbq;Landroid/widget/ImageView;[Landroid/view/View;)V

    .line 114
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 116
    return-object p0

    .line 117
    :cond_3
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 120
    throw v1

    .line 121
    :cond_4
    const-string p0, "collageLayout"

    .line 123
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 126
    throw v1

    .line 127
    :cond_5
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 130
    throw v1

    .line 131
    :cond_6
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 134
    throw v1

    .line 135
    :cond_7
    const-string p0, "numberOfPhotosChipLabel"

    .line 137
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 140
    throw v1

    .line 141
    :cond_8
    const-string p0, "viewModel"

    .line 143
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 146
    throw v1
.end method

.method static synthetic zzj(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;Lcom/google/android/libraries/places/widget/internal/placedetails/zzbq;)Lkotlin/Unit;
    .locals 3

    .prologue
    .line 1
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 4
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzd:Landroid/widget/ImageView;

    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget-object v2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzy:Landroid/view/View;

    .line 11
    if-eqz v2, :cond_0

    .line 13
    filled-new-array {v2}, [Landroid/view/View;

    .line 16
    move-result-object v1

    .line 17
    invoke-direct {p0, p1, v0, v1}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzA(Lcom/google/android/libraries/places/widget/internal/placedetails/zzbq;Landroid/widget/ImageView;[Landroid/view/View;)V

    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0

    .line 23
    :cond_0
    const-string p0, "image2CardView"

    .line 25
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 28
    throw v1

    .line 29
    :cond_1
    const-string p0, "image2"

    .line 31
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 34
    throw v1
.end method

.method static synthetic zzk(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;Lcom/google/android/libraries/places/widget/internal/placedetails/zzbq;)Lkotlin/Unit;
    .locals 3

    .prologue
    .line 1
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 4
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zze:Landroid/widget/ImageView;

    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget-object v2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzz:Landroid/view/View;

    .line 11
    if-eqz v2, :cond_0

    .line 13
    filled-new-array {v2}, [Landroid/view/View;

    .line 16
    move-result-object v1

    .line 17
    invoke-direct {p0, p1, v0, v1}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzA(Lcom/google/android/libraries/places/widget/internal/placedetails/zzbq;Landroid/widget/ImageView;[Landroid/view/View;)V

    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0

    .line 23
    :cond_0
    const-string p0, "image3CardView"

    .line 25
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 28
    throw v1

    .line 29
    :cond_1
    const-string p0, "image3"

    .line 31
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 34
    throw v1
.end method

.method static synthetic zzl(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;Landroid/view/View;)V
    .locals 4

    .prologue
    .line 1
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 4
    new-instance v0, Landroid/widget/PopupMenu;

    .line 6
    new-instance v1, Landroid/view/ContextThemeWrapper;

    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 11
    move-result-object v2

    .line 12
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzr()I

    .line 15
    move-result v3

    .line 16
    invoke-direct {v1, v2, v3}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 19
    invoke-direct {v0, v1, p1}, Landroid/widget/PopupMenu;-><init>(Landroid/content/Context;Landroid/view/View;)V

    .line 22
    invoke-virtual {v0}, Landroid/widget/PopupMenu;->getMenuInflater()Landroid/view/MenuInflater;

    .line 25
    move-result-object p1

    .line 26
    sget v1, Lcom/google/android/libraries/places/R$menu;->gen_ai_options_menu:I

    .line 28
    invoke-virtual {v0}, Landroid/widget/PopupMenu;->getMenu()Landroid/view/Menu;

    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {p1, v1, v2}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    .line 35
    new-instance p1, Lcom/google/android/libraries/places/widget/zzz;

    .line 37
    invoke-direct {p1, p0}, Lcom/google/android/libraries/places/widget/zzz;-><init>(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;)V

    .line 40
    invoke-virtual {v0, p1}, Landroid/widget/PopupMenu;->setOnMenuItemClickListener(Landroid/widget/PopupMenu$OnMenuItemClickListener;)V

    .line 43
    invoke-virtual {v0}, Landroid/widget/PopupMenu;->show()V

    .line 46
    return-void
.end method

.method static synthetic zzm(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;Landroid/view/MenuItem;)Z
    .locals 2

    .prologue
    .line 1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 4
    move-result p1

    .line 5
    sget v0, Lcom/google/android/libraries/places/R$id;->about_ai_summary:I

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne p1, v0, :cond_0

    .line 10
    sget-object p1, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzJ:Landroid/net/Uri;

    .line 12
    invoke-direct {p0, p1}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzs(Landroid/net/Uri;)V

    .line 15
    return v1

    .line 16
    :cond_0
    sget v0, Lcom/google/android/libraries/places/R$id;->report_gen_ai_summary:I

    .line 18
    if-ne p1, v0, :cond_3

    .line 20
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzE:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 22
    if-eqz p1, :cond_2

    .line 24
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zza()Landroidx/lifecycle/v0;

    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Landroidx/lifecycle/v0;->f()Ljava/lang/Object;

    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lcom/google/android/libraries/places/api/model/Place;

    .line 34
    if-eqz p1, :cond_1

    .line 36
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/model/Place;->getGenerativeSummary()Lcom/google/android/libraries/places/api/model/GenerativeSummary;

    .line 39
    move-result-object p1

    .line 40
    if-eqz p1, :cond_1

    .line 42
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/model/GenerativeSummary;->getFlagContentUri()Landroid/net/Uri;

    .line 45
    move-result-object p1

    .line 46
    if-eqz p1, :cond_1

    .line 48
    invoke-direct {p0, p1}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzs(Landroid/net/Uri;)V

    .line 51
    :cond_1
    return v1

    .line 52
    :cond_2
    const-string p0, "viewModel"

    .line 54
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 57
    const/4 p0, 0x0

    .line 58
    throw p0

    .line 59
    :cond_3
    const/4 p0, 0x0

    .line 60
    return p0
.end method

.method static synthetic zzn(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;Landroid/content/DialogInterface;)V
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzH:Z

    .line 4
    return-void
.end method

.method static synthetic zzo(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;Lcom/google/android/libraries/places/widget/internal/placedetails/zzbq;Landroid/widget/ImageView;[Landroid/view/View;)V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_a

    .line 6
    sget-object v2, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->MEDIA:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 8
    invoke-interface {v0, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_9

    .line 14
    instance-of v0, p1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbm;

    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v0, :cond_1

    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-direct {p0, p2, v0}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB(Landroid/widget/ImageView;Z)V

    .line 23
    array-length v0, p3

    .line 24
    move v3, v2

    .line 25
    :goto_0
    if-ge v3, v0, :cond_0

    .line 27
    aget-object v4, p3, v3

    .line 29
    invoke-virtual {v4, v2}, Landroid/view/View;->setVisibility(I)V

    .line 32
    add-int/lit8 v3, v3, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/p0;->a(Landroidx/lifecycle/o0;)Landroidx/lifecycle/g0;

    .line 38
    move-result-object v4

    .line 39
    new-instance v7, Lcom/google/android/libraries/places/widget/zzaj;

    .line 41
    invoke-direct {v7, p0, p1, p2, v1}, Lcom/google/android/libraries/places/widget/zzaj;-><init>(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;Lcom/google/android/libraries/places/widget/internal/placedetails/zzbq;Landroid/widget/ImageView;Lkotlin/coroutines/Continuation;)V

    .line 44
    const/4 v8, 0x3

    .line 45
    const/4 v9, 0x0

    .line 46
    const/4 v5, 0x0

    .line 47
    const/4 v6, 0x0

    .line 48
    invoke-static/range {v4 .. v9}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 51
    return-void

    .line 52
    :cond_1
    instance-of v0, p1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbn;

    .line 54
    if-eqz v0, :cond_3

    .line 56
    array-length p1, p3

    .line 57
    move v0, v2

    .line 58
    :goto_1
    if-ge v0, p1, :cond_2

    .line 60
    aget-object v1, p3, v0

    .line 62
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 65
    add-int/lit8 v0, v0, 0x1

    .line 67
    goto :goto_1

    .line 68
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 71
    move-result-object p1

    .line 72
    sget p3, Lcom/google/android/libraries/places/R$drawable;->place_details_image_loading_background:I

    .line 74
    new-instance v0, Landroid/view/ContextThemeWrapper;

    .line 76
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 79
    move-result-object v1

    .line 80
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzr()I

    .line 83
    move-result p0

    .line 84
    invoke-direct {v0, v1, p0}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 87
    invoke-virtual {v0}, Landroid/view/ContextThemeWrapper;->getTheme()Landroid/content/res/Resources$Theme;

    .line 90
    move-result-object p0

    .line 91
    invoke-virtual {p1, p3, p0}, Landroid/content/res/Resources;->getDrawable(ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    .line 94
    move-result-object p0

    .line 95
    invoke-virtual {p2, p0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 98
    return-void

    .line 99
    :cond_3
    instance-of v0, p1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbo;

    .line 101
    if-eqz v0, :cond_4

    .line 103
    array-length p0, p3

    .line 104
    :goto_2
    if-ge v2, p0, :cond_9

    .line 106
    aget-object p1, p3, v2

    .line 108
    const/16 p2, 0x8

    .line 110
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 113
    add-int/lit8 v2, v2, 0x1

    .line 115
    goto :goto_2

    .line 116
    :cond_4
    instance-of p3, p1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbp;

    .line 118
    if-nez p3, :cond_6

    .line 120
    instance-of p1, p1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbl;

    .line 122
    if-eqz p1, :cond_5

    .line 124
    goto :goto_3

    .line 125
    :cond_5
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 127
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 130
    throw p0

    .line 131
    :cond_6
    :goto_3
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzA:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 133
    if-eqz p1, :cond_8

    .line 135
    sget-object p3, Lcom/google/android/libraries/places/widget/model/Orientation;->HORIZONTAL:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 137
    if-ne p1, p3, :cond_7

    .line 139
    sget p1, Lcom/google/android/libraries/places/R$drawable;->place_details_placeholder_horizontal:I

    .line 141
    goto :goto_4

    .line 142
    :cond_7
    sget p1, Lcom/google/android/libraries/places/R$drawable;->place_details_placeholder_vertical:I

    .line 144
    :goto_4
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 147
    move-result-object p3

    .line 148
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 151
    move-result-object v0

    .line 152
    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 155
    move-result-object v0

    .line 156
    invoke-virtual {p3, p1, v0}, Landroid/content/res/Resources;->getDrawable(ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    .line 159
    move-result-object p1

    .line 160
    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 163
    invoke-direct {p0, p2, v2}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB(Landroid/widget/ImageView;Z)V

    .line 166
    return-void

    .line 167
    :cond_8
    const-string p0, "orientation"

    .line 169
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 172
    throw v1

    .line 173
    :cond_9
    return-void

    .line 174
    :cond_a
    const-string p0, "content"

    .line 176
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 179
    throw v1
.end method

.method static synthetic zzp(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;Lcom/google/android/material/tabs/TabLayout$i;I)V
    .locals 2

    .prologue
    .line 1
    const-string v0, "tab"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzp:Lcom/google/android/libraries/places/widget/internal/placedetails/zzck;

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_3

    .line 11
    invoke-virtual {v0, p2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzck;->getItemViewType(I)I

    .line 14
    move-result p2

    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p2, v0, :cond_2

    .line 18
    const/4 v0, 0x2

    .line 19
    if-eq p2, v0, :cond_1

    .line 21
    const/4 v0, 0x3

    .line 22
    if-eq p2, v0, :cond_0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    sget p2, Lcom/google/android/libraries/places/R$string;->place_details_about_tab_name:I

    .line 27
    invoke-virtual {p0, p2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 30
    move-result-object v1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    sget p2, Lcom/google/android/libraries/places/R$string;->place_details_reviews_tab_name:I

    .line 34
    invoke-virtual {p0, p2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 37
    move-result-object v1

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    sget p2, Lcom/google/android/libraries/places/R$string;->place_details_overview_tab_name:I

    .line 41
    invoke-virtual {p0, p2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 44
    move-result-object v1

    .line 45
    :goto_0
    invoke-virtual {p1, v1}, Lcom/google/android/material/tabs/TabLayout$i;->D(Ljava/lang/CharSequence;)Lcom/google/android/material/tabs/TabLayout$i;

    .line 48
    return-void

    .line 49
    :cond_3
    const-string p0, "pagerAdapter"

    .line 51
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 54
    throw v1
.end method

.method static synthetic zzq(Landroid/view/View;Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 4
    move-result v0

    .line 5
    const/high16 v1, 0x40000000    # 2.0f

    .line 7
    invoke-static {v0, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {v1, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 15
    move-result v1

    .line 16
    invoke-virtual {p0, v0, v1}, Landroid/view/View;->measure(II)V

    .line 19
    iget-object v0, p1, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzo:Landroidx/viewpager2/widget/ViewPager2;

    .line 21
    const/4 v1, 0x0

    .line 22
    const-string v2, "viewPager"

    .line 24
    if-eqz v0, :cond_3

    .line 26
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 29
    move-result-object v0

    .line 30
    iget v0, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 32
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 35
    move-result v3

    .line 36
    if-eq v0, v3, :cond_2

    .line 38
    iget-object v0, p1, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzo:Landroidx/viewpager2/widget/ViewPager2;

    .line 40
    if-eqz v0, :cond_1

    .line 42
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 49
    move-result p0

    .line 50
    iput p0, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 52
    iget-object p0, p1, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzo:Landroidx/viewpager2/widget/ViewPager2;

    .line 54
    if-eqz p0, :cond_0

    .line 56
    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 59
    return-void

    .line 60
    :cond_0
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 63
    throw v1

    .line 64
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 67
    throw v1

    .line 68
    :cond_2
    return-void

    .line 69
    :cond_3
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 72
    throw v1
.end method

.method private final zzr()I
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zza:[Lkotlin/reflect/KProperty;

    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 6
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzG:Lkotlin/properties/ReadWriteProperty;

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

.method private final zzs(Landroid/net/Uri;)V
    .locals 2

    .prologue
    .line 1
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    .line 3
    const-string v1, "android.intent.action.VIEW"

    .line 5
    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireActivity()Landroidx/fragment/app/FragmentActivity;

    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    return-void

    .line 16
    :catch_0
    new-instance p1, Lcom/google/android/libraries/places/internal/zzph;

    .line 18
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 21
    move-result-object v0

    .line 22
    const-string v1, "requireContext(...)"

    .line 24
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzr()I

    .line 30
    move-result v1

    .line 31
    invoke-direct {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzph;-><init>(Landroid/content/Context;I)V

    .line 34
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 37
    return-void
.end method

.method private final zzt()V
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzH:Z

    .line 4
    sget-object v0, Lcom/google/android/libraries/places/internal/zzpe;->zzd:Lcom/google/android/libraries/places/internal/zzpe;

    .line 6
    filled-new-array {v0}, [Lcom/google/android/libraries/places/internal/zzpe;

    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->U([Ljava/lang/Object;)Ljava/util/List;

    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 16
    const-string v2, "content"

    .line 18
    const/4 v3, 0x0

    .line 19
    if-eqz v1, :cond_d

    .line 21
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->REVIEWS:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 23
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 26
    move-result v1

    .line 27
    const-string v4, "viewModel"

    .line 29
    if-eqz v1, :cond_3

    .line 31
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzE:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 33
    if-eqz v1, :cond_2

    .line 35
    invoke-virtual {v1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zza()Landroidx/lifecycle/v0;

    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1}, Landroidx/lifecycle/v0;->f()Ljava/lang/Object;

    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place;

    .line 45
    if-eqz v1, :cond_0

    .line 47
    invoke-virtual {v1}, Lcom/google/android/libraries/places/api/model/Place;->getReviews()Ljava/util/List;

    .line 50
    move-result-object v1

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    move-object v1, v3

    .line 53
    :goto_0
    check-cast v1, Ljava/util/Collection;

    .line 55
    if-eqz v1, :cond_3

    .line 57
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_1

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    sget-object v1, Lcom/google/android/libraries/places/internal/zzpe;->zza:Lcom/google/android/libraries/places/internal/zzpe;

    .line 66
    move-object v2, v0

    .line 67
    check-cast v2, Ljava/util/ArrayList;

    .line 69
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 72
    sget-object v1, Lcom/google/android/libraries/places/internal/zzpe;->zzc:Lcom/google/android/libraries/places/internal/zzpe;

    .line 74
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 77
    goto/16 :goto_5

    .line 79
    :cond_2
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 82
    throw v3

    .line 83
    :cond_3
    :goto_1
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 85
    if-eqz v1, :cond_c

    .line 87
    sget-object v2, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->RATING:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 89
    invoke-interface {v1, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 92
    move-result v1

    .line 93
    if-eqz v1, :cond_b

    .line 95
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzE:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 97
    if-eqz v1, :cond_a

    .line 99
    invoke-virtual {v1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zza()Landroidx/lifecycle/v0;

    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {v1}, Landroidx/lifecycle/v0;->f()Ljava/lang/Object;

    .line 106
    move-result-object v1

    .line 107
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place;

    .line 109
    if-eqz v1, :cond_4

    .line 111
    invoke-virtual {v1}, Lcom/google/android/libraries/places/api/model/Place;->getRating()Ljava/lang/Double;

    .line 114
    move-result-object v1

    .line 115
    goto :goto_2

    .line 116
    :cond_4
    move-object v1, v3

    .line 117
    :goto_2
    if-eqz v1, :cond_b

    .line 119
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzE:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 121
    if-eqz v1, :cond_9

    .line 123
    invoke-virtual {v1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zza()Landroidx/lifecycle/v0;

    .line 126
    move-result-object v1

    .line 127
    invoke-virtual {v1}, Landroidx/lifecycle/v0;->f()Ljava/lang/Object;

    .line 130
    move-result-object v1

    .line 131
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place;

    .line 133
    if-eqz v1, :cond_5

    .line 135
    invoke-virtual {v1}, Lcom/google/android/libraries/places/api/model/Place;->getUserRatingCount()Ljava/lang/Integer;

    .line 138
    move-result-object v1

    .line 139
    goto :goto_3

    .line 140
    :cond_5
    move-object v1, v3

    .line 141
    :goto_3
    if-eqz v1, :cond_b

    .line 143
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzE:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 145
    if-eqz v1, :cond_8

    .line 147
    invoke-virtual {v1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zza()Landroidx/lifecycle/v0;

    .line 150
    move-result-object v1

    .line 151
    invoke-virtual {v1}, Landroidx/lifecycle/v0;->f()Ljava/lang/Object;

    .line 154
    move-result-object v1

    .line 155
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place;

    .line 157
    if-eqz v1, :cond_7

    .line 159
    invoke-virtual {v1}, Lcom/google/android/libraries/places/api/model/Place;->getUserRatingCount()Ljava/lang/Integer;

    .line 162
    move-result-object v1

    .line 163
    if-nez v1, :cond_6

    .line 165
    goto :goto_4

    .line 166
    :cond_6
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 169
    move-result v1

    .line 170
    if-eqz v1, :cond_b

    .line 172
    :cond_7
    :goto_4
    sget-object v1, Lcom/google/android/libraries/places/internal/zzpe;->zza:Lcom/google/android/libraries/places/internal/zzpe;

    .line 174
    move-object v2, v0

    .line 175
    check-cast v2, Ljava/util/ArrayList;

    .line 177
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 180
    goto :goto_5

    .line 181
    :cond_8
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 184
    throw v3

    .line 185
    :cond_9
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 188
    throw v3

    .line 189
    :cond_a
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 192
    throw v3

    .line 193
    :cond_b
    :goto_5
    new-instance v1, Lcom/google/android/libraries/places/internal/zzpf;

    .line 195
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 198
    move-result-object v2

    .line 199
    const-string v3, "requireContext(...)"

    .line 201
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 204
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzr()I

    .line 207
    move-result v3

    .line 208
    invoke-direct {v1, v2, v3, v0}, Lcom/google/android/libraries/places/internal/zzpf;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 211
    new-instance v0, Lcom/google/android/libraries/places/widget/zzaa;

    .line 213
    invoke-direct {v0, p0}, Lcom/google/android/libraries/places/widget/zzaa;-><init>(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;)V

    .line 216
    invoke-virtual {v1, v0}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 219
    invoke-virtual {v1}, Landroid/app/Dialog;->show()V

    .line 222
    return-void

    .line 223
    :cond_c
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 226
    throw v3

    .line 227
    :cond_d
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 230
    throw v3
.end method

.method private final zzu()Lcom/google/android/libraries/places/widget/internal/placedetails/zzbd;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 6
    sget-object v2, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->MEDIA:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 8
    invoke-interface {v0, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 11
    move-result v0

    .line 12
    iget-object v2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzD:Ljava/util/List;

    .line 14
    if-eqz v2, :cond_0

    .line 16
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 19
    move-result-object v1

    .line 20
    const-string v3, "requireContext(...)"

    .line 22
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    invoke-static {v0, v2, v1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbc;->zza(ZLjava/util/List;Landroid/content/Context;)Lcom/google/android/libraries/places/widget/internal/placedetails/zzbd;

    .line 28
    move-result-object v0

    .line 29
    return-object v0

    .line 30
    :cond_0
    const-string v0, "fieldsToLoad"

    .line 32
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 35
    throw v1

    .line 36
    :cond_1
    const-string v0, "content"

    .line 38
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 41
    throw v1
.end method

.method private final zzv()V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzy()V

    .line 4
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzq:Landroid/widget/ProgressBar;

    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_3

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 13
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 15
    if-eqz v0, :cond_2

    .line 17
    sget-object v3, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->MEDIA:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 19
    invoke-interface {v0, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzb:Landroid/view/View;

    .line 27
    if-eqz v0, :cond_0

    .line 29
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 32
    return-void

    .line 33
    :cond_0
    const-string v0, "collageLayout"

    .line 35
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 38
    throw v1

    .line 39
    :cond_1
    return-void

    .line 40
    :cond_2
    const-string v0, "content"

    .line 42
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 45
    throw v1

    .line 46
    :cond_3
    const-string v0, "loadingProgressBar"

    .line 48
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 51
    throw v1
.end method

.method private final zzw(I)V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzE:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 6
    invoke-virtual {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zzj()Ljava/util/ArrayList;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireActivity()Landroidx/fragment/app/FragmentActivity;

    .line 20
    move-result-object v2

    .line 21
    sget-object v3, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;->Companion:Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity$Companion;

    .line 23
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 26
    move-result-object v3

    .line 27
    const-string v4, "requireContext(...)"

    .line 29
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    new-instance v5, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzo;

    .line 34
    invoke-direct {v5, v0}, Lcom/google/android/libraries/places/widget/internal/photoviewer/zzo;-><init>(Ljava/util/List;)V

    .line 37
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzr()I

    .line 40
    move-result v0

    .line 41
    iget-object v6, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzC:Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;

    .line 43
    const-string v7, "analyticsReporter"

    .line 45
    if-eqz v6, :cond_2

    .line 47
    new-instance v8, Landroid/content/Intent;

    .line 49
    const-class v9, Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;

    .line 51
    invoke-direct {v8, v3, v9}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 54
    const-string v3, "extra-photo-page-data-list"

    .line 56
    invoke-virtual {v8, v3, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 59
    const-string v3, "extra-start-index"

    .line 61
    invoke-virtual {v8, v3, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 64
    const-string p1, "extra-theme-res-id"

    .line 66
    invoke-virtual {v8, p1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 69
    const-string p1, "extra-analytics-reporter"

    .line 71
    invoke-virtual {v8, p1, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 74
    invoke-virtual {v2, v8}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 77
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzC:Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;

    .line 79
    if-eqz p1, :cond_1

    .line 81
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 84
    move-result-object v0

    .line 85
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    invoke-virtual {p1, v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;->zzg(Landroid/content/Context;)V

    .line 91
    return-void

    .line 92
    :cond_1
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 95
    throw v1

    .line 96
    :cond_2
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 99
    throw v1

    .line 100
    :cond_3
    const-string p1, "viewModel"

    .line 102
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 105
    throw v1
.end method

.method private final zzx()Z
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzE:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_6

    .line 6
    invoke-virtual {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zza()Landroidx/lifecycle/v0;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroidx/lifecycle/v0;->f()Ljava/lang/Object;

    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/google/android/libraries/places/api/model/Place;

    .line 16
    if-eqz v0, :cond_5

    .line 18
    invoke-virtual {v0}, Lcom/google/android/libraries/places/api/model/Place;->getGenerativeSummary()Lcom/google/android/libraries/places/api/model/GenerativeSummary;

    .line 21
    move-result-object v0

    .line 22
    if-nez v0, :cond_0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {v0}, Lcom/google/android/libraries/places/api/model/GenerativeSummary;->getOverview()Ljava/lang/String;

    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v0}, Lcom/google/android/libraries/places/api/model/GenerativeSummary;->getDisclosureText()Ljava/lang/String;

    .line 32
    move-result-object v0

    .line 33
    if-eqz v2, :cond_5

    .line 35
    invoke-static {v2}, Lkotlin/text/StringsKt;->O3(Ljava/lang/CharSequence;)Z

    .line 38
    move-result v3

    .line 39
    if-nez v3, :cond_5

    .line 41
    if-eqz v0, :cond_5

    .line 43
    invoke-static {v0}, Lkotlin/text/StringsKt;->O3(Ljava/lang/CharSequence;)Z

    .line 46
    move-result v3

    .line 47
    if-nez v3, :cond_5

    .line 49
    iget-object v3, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzi:Landroid/widget/TextView;

    .line 51
    if-eqz v3, :cond_4

    .line 53
    iget-object v4, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 55
    const-string v5, "content"

    .line 57
    if-eqz v4, :cond_3

    .line 59
    sget-object v6, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->GENERATIVE_SUMMARY:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 61
    invoke-interface {v4, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 64
    move-result v4

    .line 65
    invoke-direct {p0, v3, v2, v4}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzz(Landroid/view/View;Ljava/lang/CharSequence;Z)V

    .line 68
    iget-object v2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzj:Landroid/widget/TextView;

    .line 70
    if-eqz v2, :cond_2

    .line 72
    iget-object v3, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 74
    if-eqz v3, :cond_1

    .line 76
    invoke-interface {v3, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 79
    move-result v1

    .line 80
    invoke-direct {p0, v2, v0, v1}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzz(Landroid/view/View;Ljava/lang/CharSequence;Z)V

    .line 83
    const/4 v0, 0x1

    .line 84
    return v0

    .line 85
    :cond_1
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 88
    throw v1

    .line 89
    :cond_2
    const-string v0, "genAiDisclosure"

    .line 91
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 94
    throw v1

    .line 95
    :cond_3
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 98
    throw v1

    .line 99
    :cond_4
    const-string v0, "genAiSummary"

    .line 101
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 104
    throw v1

    .line 105
    :cond_5
    :goto_0
    const/4 v0, 0x0

    .line 106
    return v0

    .line 107
    :cond_6
    const-string v0, "viewModel"

    .line 109
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 112
    throw v1
.end method

.method private final zzy()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzf:Landroid/widget/TextView;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_8

    .line 6
    const/16 v2, 0x8

    .line 8
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 11
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzs:Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;

    .line 13
    if-eqz v0, :cond_7

    .line 15
    invoke-virtual {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;->zzc()V

    .line 18
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzg:Landroid/widget/TextView;

    .line 20
    if-eqz v0, :cond_6

    .line 22
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 25
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzl:Landroid/view/View;

    .line 27
    if-eqz v0, :cond_5

    .line 29
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 32
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzm:Lcom/google/android/material/tabs/TabLayout;

    .line 34
    if-eqz v0, :cond_4

    .line 36
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 39
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzn:Landroid/view/View;

    .line 41
    if-eqz v0, :cond_3

    .line 43
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 46
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzo:Landroidx/viewpager2/widget/ViewPager2;

    .line 48
    if-eqz v0, :cond_2

    .line 50
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 53
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzq:Landroid/widget/ProgressBar;

    .line 55
    if-eqz v0, :cond_1

    .line 57
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 60
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzr:Landroid/widget/TextView;

    .line 62
    if-eqz v0, :cond_0

    .line 64
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 67
    return-void

    .line 68
    :cond_0
    const-string v0, "loadingFailedMessage"

    .line 70
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 73
    throw v1

    .line 74
    :cond_1
    const-string v0, "loadingProgressBar"

    .line 76
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 79
    throw v1

    .line 80
    :cond_2
    const-string v0, "viewPager"

    .line 82
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 85
    throw v1

    .line 86
    :cond_3
    const-string v0, "tabsAndTabContentDivider"

    .line 88
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 91
    throw v1

    .line 92
    :cond_4
    const-string v0, "tabLayout"

    .line 94
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 97
    throw v1

    .line 98
    :cond_5
    const-string v0, "summaryAndTabsDivider"

    .line 100
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 103
    throw v1

    .line 104
    :cond_6
    const-string v0, "summary"

    .line 106
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 109
    throw v1

    .line 110
    :cond_7
    const-string v0, "metadataViewController"

    .line 112
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 115
    throw v1

    .line 116
    :cond_8
    const-string v0, "displayName"

    .line 118
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 121
    throw v1
.end method

.method private final zzz(Landroid/view/View;Ljava/lang/CharSequence;Z)V
    .locals 0

    .prologue
    .line 1
    if-eqz p3, :cond_2

    .line 3
    if-eqz p2, :cond_2

    .line 5
    invoke-static {p2}, Lkotlin/text/StringsKt;->O3(Ljava/lang/CharSequence;)Z

    .line 8
    move-result p3

    .line 9
    if-eqz p3, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    instance-of p3, p1, Landroid/widget/TextView;

    .line 14
    if-eqz p3, :cond_1

    .line 16
    move-object p3, p1

    .line 17
    check-cast p3, Landroid/widget/TextView;

    .line 19
    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 22
    :cond_1
    const/4 p2, 0x0

    .line 23
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 26
    return-void

    .line 27
    :cond_2
    :goto_0
    const/16 p2, 0x8

    .line 29
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 32
    return-void
.end method


# virtual methods
.method public final loadWithCoordinates(Lcom/google/android/gms/maps/model/LatLng;)V
    .locals 2
    .param p1    # Lcom/google/android/gms/maps/model/LatLng;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "coordinates"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzv()V

    .line 9
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzE:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzu()Lcom/google/android/libraries/places/widget/internal/placedetails/zzbd;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, p1, v1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zzg(Lcom/google/android/gms/maps/model/LatLng;Lcom/google/android/libraries/places/widget/internal/placedetails/zzbd;)V

    .line 20
    return-void

    .line 21
    :cond_0
    const-string p1, "viewModel"

    .line 23
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 26
    const/4 p1, 0x0

    .line 27
    throw p1
.end method

.method public final loadWithPlaceId(Ljava/lang/String;)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "placeId"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzv()V

    .line 9
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzE:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzu()Lcom/google/android/libraries/places/widget/internal/placedetails/zzbd;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, p1, v1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zzf(Ljava/lang/String;Lcom/google/android/libraries/places/widget/internal/placedetails/zzbd;)V

    .line 20
    return-void

    .line 21
    :cond_0
    const-string p1, "viewModel"

    .line 23
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 26
    const/4 p1, 0x0

    .line 27
    throw p1
.end method

.method public final loadWithResourceName(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "resourceName"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "place/"

    .line 8
    invoke-static {p1, v0}, Lkotlin/text/StringsKt;->x4(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->loadWithPlaceId(Ljava/lang/String;)V

    .line 15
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
    new-instance p1, Landroidx/lifecycle/k2;

    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireActivity()Landroidx/fragment/app/FragmentActivity;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 13
    move-result-object v0

    .line 14
    const-string v1, "getApplication(...)"

    .line 16
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    invoke-static {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzau;->zza(Landroid/app/Application;)Landroidx/lifecycle/k2$c;

    .line 22
    move-result-object v0

    .line 23
    invoke-direct {p1, p0, v0}, Landroidx/lifecycle/k2;-><init>(Landroidx/lifecycle/o2;Landroidx/lifecycle/k2$c;)V

    .line 26
    const-class v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 28
    invoke-virtual {p1, v0}, Landroidx/lifecycle/k2;->c(Ljava/lang/Class;)Landroidx/lifecycle/g2;

    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 34
    iput-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzE:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 36
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 5
    .param p1    # Landroid/view/LayoutInflater;
        .annotation build Landroidx/annotation/RecentlyNonNull;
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
    const-string v0, "requireArguments(...)"

    .line 12
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    const-string v1, "arg-content"

    .line 17
    const-class v2, Lcom/google/android/libraries/places/widget/zzr;

    .line 19
    invoke-static {p3, v1, v2}, Lcom/google/android/libraries/places/internal/zzoq;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Landroid/os/Parcelable;

    .line 22
    move-result-object p3

    .line 23
    check-cast p3, Lcom/google/android/libraries/places/widget/zzr;

    .line 25
    invoke-virtual {p3}, Lcom/google/android/libraries/places/widget/zzr;->zza()Ljava/util/List;

    .line 28
    move-result-object p3

    .line 29
    iput-object p3, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 31
    new-instance p3, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;

    .line 33
    invoke-direct {p3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;-><init>()V

    .line 36
    invoke-virtual {p3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zzn()V

    .line 39
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 41
    const-string v2, "content"

    .line 43
    const/4 v3, 0x0

    .line 44
    if-eqz v1, :cond_20

    .line 46
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->MEDIA:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 48
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_0

    .line 54
    invoke-virtual {p3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zza()V

    .line 57
    :cond_0
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 59
    if-eqz v1, :cond_1f

    .line 61
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->ADDRESS:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 63
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_1

    .line 69
    invoke-virtual {p3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zzb()V

    .line 72
    :cond_1
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 74
    if-eqz v1, :cond_1e

    .line 76
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->RATING:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 78
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 81
    move-result v1

    .line 82
    if-eqz v1, :cond_2

    .line 84
    invoke-virtual {p3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zzc()V

    .line 87
    :cond_2
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 89
    if-eqz v1, :cond_1d

    .line 91
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->PRICE:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 93
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 96
    move-result v1

    .line 97
    if-eqz v1, :cond_3

    .line 99
    invoke-virtual {p3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zzd()V

    .line 102
    :cond_3
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 104
    if-eqz v1, :cond_1c

    .line 106
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->TYPE:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 108
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 111
    move-result v1

    .line 112
    if-eqz v1, :cond_4

    .line 114
    invoke-virtual {p3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zze()V

    .line 117
    :cond_4
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 119
    if-eqz v1, :cond_1b

    .line 121
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->ACCESSIBLE_ENTRANCE_ICON:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 123
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 126
    move-result v1

    .line 127
    if-eqz v1, :cond_5

    .line 129
    invoke-virtual {p3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zzf()V

    .line 132
    :cond_5
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 134
    if-eqz v1, :cond_1a

    .line 136
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->OPEN_NOW_STATUS:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 138
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 141
    move-result v1

    .line 142
    if-eqz v1, :cond_6

    .line 144
    invoke-virtual {p3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zzg()V

    .line 147
    :cond_6
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 149
    if-eqz v1, :cond_19

    .line 151
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->SUMMARY:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 153
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 156
    move-result v1

    .line 157
    if-eqz v1, :cond_7

    .line 159
    invoke-virtual {p3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zzh()V

    .line 162
    :cond_7
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 164
    if-eqz v1, :cond_18

    .line 166
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->OPENING_HOURS:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 168
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 171
    move-result v1

    .line 172
    if-eqz v1, :cond_8

    .line 174
    invoke-virtual {p3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zzg()V

    .line 177
    :cond_8
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 179
    if-eqz v1, :cond_17

    .line 181
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->WEBSITE:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 183
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 186
    move-result v1

    .line 187
    if-eqz v1, :cond_9

    .line 189
    invoke-virtual {p3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zzi()V

    .line 192
    :cond_9
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 194
    if-eqz v1, :cond_16

    .line 196
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->PHONE_NUMBER:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 198
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 201
    move-result v1

    .line 202
    if-eqz v1, :cond_a

    .line 204
    invoke-virtual {p3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zzj()V

    .line 207
    :cond_a
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 209
    if-eqz v1, :cond_15

    .line 211
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->TYPE_SPECIFIC_HIGHLIGHTS:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 213
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 216
    move-result v1

    .line 217
    if-eqz v1, :cond_b

    .line 219
    invoke-virtual {p3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zzk()V

    .line 222
    :cond_b
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 224
    if-eqz v1, :cond_14

    .line 226
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->REVIEWS:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 228
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 231
    move-result v1

    .line 232
    if-eqz v1, :cond_c

    .line 234
    invoke-virtual {p3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zzl()V

    .line 237
    :cond_c
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 239
    if-eqz v1, :cond_13

    .line 241
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->PLUS_CODE:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 243
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 246
    move-result v1

    .line 247
    if-eqz v1, :cond_d

    .line 249
    invoke-virtual {p3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zzm()V

    .line 252
    :cond_d
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 254
    if-eqz v1, :cond_12

    .line 256
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->FEATURES:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 258
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 261
    move-result v1

    .line 262
    if-eqz v1, :cond_e

    .line 264
    invoke-virtual {p3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zzo()V

    .line 267
    :cond_e
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 269
    if-eqz v1, :cond_11

    .line 271
    sget-object v2, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->GENERATIVE_SUMMARY:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 273
    invoke-interface {v1, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 276
    move-result v1

    .line 277
    if-eqz v1, :cond_f

    .line 279
    invoke-virtual {p3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zzp()V

    .line 282
    :cond_f
    invoke-virtual {p3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zzq()Ljava/util/List;

    .line 285
    move-result-object p3

    .line 286
    iput-object p3, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzD:Ljava/util/List;

    .line 288
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireArguments()Landroid/os/Bundle;

    .line 291
    move-result-object p3

    .line 292
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 295
    const-string v0, "arg-orientation"

    .line 297
    const-class v1, Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 299
    invoke-static {p3, v0, v1}, Lcom/google/android/libraries/places/internal/zzoq;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Landroid/os/Parcelable;

    .line 302
    move-result-object p3

    .line 303
    check-cast p3, Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 305
    iput-object p3, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzA:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 307
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireArguments()Landroid/os/Bundle;

    .line 310
    move-result-object p3

    .line 311
    const-string v0, "arg-theme-res-id"

    .line 313
    invoke-virtual {p3, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 316
    move-result p3

    .line 317
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzG:Lkotlin/properties/ReadWriteProperty;

    .line 319
    sget-object v1, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zza:[Lkotlin/reflect/KProperty;

    .line 321
    const/4 v2, 0x0

    .line 322
    aget-object v1, v1, v2

    .line 324
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 327
    move-result-object p3

    .line 328
    invoke-interface {v0, p0, v1, p3}, Lkotlin/properties/ReadWriteProperty;->b(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V

    .line 331
    new-instance p3, Landroid/view/ContextThemeWrapper;

    .line 333
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 336
    move-result-object v0

    .line 337
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzr()I

    .line 340
    move-result v1

    .line 341
    invoke-direct {p3, v0, v1}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 344
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzA:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 346
    if-eqz v0, :cond_10

    .line 348
    sget-object v0, Lcom/google/android/libraries/places/widget/model/Orientation;->HORIZONTAL:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 350
    invoke-virtual {p1, p3}, Landroid/view/LayoutInflater;->cloneInContext(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 353
    move-result-object p1

    .line 354
    sget p3, Lcom/google/android/libraries/places/R$layout;->place_details_vertical_fragment:I

    .line 356
    invoke-virtual {p1, p3, p2, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 359
    move-result-object p1

    .line 360
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 363
    return-object p1

    .line 364
    :cond_10
    const-string p1, "orientation"

    .line 366
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 369
    throw v3

    .line 370
    :cond_11
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 373
    throw v3

    .line 374
    :cond_12
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 377
    throw v3

    .line 378
    :cond_13
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 381
    throw v3

    .line 382
    :cond_14
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 385
    throw v3

    .line 386
    :cond_15
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 389
    throw v3

    .line 390
    :cond_16
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 393
    throw v3

    .line 394
    :cond_17
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 397
    throw v3

    .line 398
    :cond_18
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 401
    throw v3

    .line 402
    :cond_19
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 405
    throw v3

    .line 406
    :cond_1a
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 409
    throw v3

    .line 410
    :cond_1b
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 413
    throw v3

    .line 414
    :cond_1c
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 417
    throw v3

    .line 418
    :cond_1d
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 421
    throw v3

    .line 422
    :cond_1e
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 425
    throw v3

    .line 426
    :cond_1f
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 429
    throw v3

    .line 430
    :cond_20
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 433
    throw v3
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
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
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 9
    const-string v0, "arg-show-legal-disclosures"

    .line 11
    iget-boolean v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzH:Z

    .line 13
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 16
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 9
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/RecentlyNonNull;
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
    if-eqz p2, :cond_0

    .line 11
    const-string v0, "arg-show-legal-disclosures"

    .line 13
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 16
    move-result p2

    .line 17
    iput-boolean p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzH:Z

    .line 19
    if-eqz p2, :cond_0

    .line 21
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzt()V

    .line 24
    :cond_0
    sget p2, Lcom/google/android/libraries/places/R$id;->place_collage_card:I

    .line 26
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    move-result-object p2

    .line 30
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzb:Landroid/view/View;

    .line 32
    sget p2, Lcom/google/android/libraries/places/R$id;->place_image:I

    .line 34
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 37
    move-result-object p2

    .line 38
    check-cast p2, Landroid/widget/ImageView;

    .line 40
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzc:Landroid/widget/ImageView;

    .line 42
    sget p2, Lcom/google/android/libraries/places/R$id;->place_image2:I

    .line 44
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 47
    move-result-object p2

    .line 48
    check-cast p2, Landroid/widget/ImageView;

    .line 50
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzd:Landroid/widget/ImageView;

    .line 52
    sget p2, Lcom/google/android/libraries/places/R$id;->place_image3:I

    .line 54
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 57
    move-result-object p2

    .line 58
    check-cast p2, Landroid/widget/ImageView;

    .line 60
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zze:Landroid/widget/ImageView;

    .line 62
    sget p2, Lcom/google/android/libraries/places/R$id;->place_name:I

    .line 64
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    move-result-object p2

    .line 68
    check-cast p2, Landroid/widget/TextView;

    .line 70
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzf:Landroid/widget/TextView;

    .line 72
    sget p2, Lcom/google/android/libraries/places/R$id;->place_summary:I

    .line 74
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 77
    move-result-object p2

    .line 78
    check-cast p2, Landroid/widget/TextView;

    .line 80
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzg:Landroid/widget/TextView;

    .line 82
    sget p2, Lcom/google/android/libraries/places/R$id;->gen_ai_summary_container:I

    .line 84
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 87
    move-result-object p2

    .line 88
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzh:Landroid/view/View;

    .line 90
    sget p2, Lcom/google/android/libraries/places/R$id;->gen_ai_summary:I

    .line 92
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 95
    move-result-object p2

    .line 96
    check-cast p2, Landroid/widget/TextView;

    .line 98
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzi:Landroid/widget/TextView;

    .line 100
    sget p2, Lcom/google/android/libraries/places/R$id;->gen_ai_disclosure:I

    .line 102
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 105
    move-result-object p2

    .line 106
    check-cast p2, Landroid/widget/TextView;

    .line 108
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzj:Landroid/widget/TextView;

    .line 110
    sget p2, Lcom/google/android/libraries/places/R$id;->gen_ai_options_button:I

    .line 112
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 115
    move-result-object p2

    .line 116
    check-cast p2, Landroid/widget/ImageButton;

    .line 118
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzk:Landroid/widget/ImageButton;

    .line 120
    sget p2, Lcom/google/android/libraries/places/R$id;->summary_and_tabs_divider:I

    .line 122
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 125
    move-result-object p2

    .line 126
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzl:Landroid/view/View;

    .line 128
    sget p2, Lcom/google/android/libraries/places/R$id;->tabs_view_pager:I

    .line 130
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 133
    move-result-object p2

    .line 134
    check-cast p2, Landroidx/viewpager2/widget/ViewPager2;

    .line 136
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzo:Landroidx/viewpager2/widget/ViewPager2;

    .line 138
    sget p2, Lcom/google/android/libraries/places/R$id;->tabs_and_tab_content_divider:I

    .line 140
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 143
    move-result-object p2

    .line 144
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzn:Landroid/view/View;

    .line 146
    sget p2, Lcom/google/android/libraries/places/R$id;->tab_layout:I

    .line 148
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 151
    move-result-object p2

    .line 152
    check-cast p2, Lcom/google/android/material/tabs/TabLayout;

    .line 154
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzm:Lcom/google/android/material/tabs/TabLayout;

    .line 156
    const/4 v0, 0x0

    .line 157
    if-eqz p2, :cond_13

    .line 159
    const/4 v1, 0x0

    .line 160
    invoke-virtual {p2, v1}, Lcom/google/android/material/tabs/TabLayout;->w0(I)V

    .line 163
    sget p2, Lcom/google/android/libraries/places/R$id;->loading_indicator:I

    .line 165
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 168
    move-result-object p2

    .line 169
    check-cast p2, Landroid/widget/ProgressBar;

    .line 171
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzq:Landroid/widget/ProgressBar;

    .line 173
    sget p2, Lcom/google/android/libraries/places/R$id;->loading_failed_message:I

    .line 175
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 178
    move-result-object p2

    .line 179
    check-cast p2, Landroid/widget/TextView;

    .line 181
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzr:Landroid/widget/TextView;

    .line 183
    sget p2, Lcom/google/android/libraries/places/R$id;->google_maps_attribution:I

    .line 185
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 188
    move-result-object p2

    .line 189
    check-cast p2, Landroid/widget/ImageView;

    .line 191
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzt:Landroid/widget/ImageView;

    .line 193
    sget p2, Lcom/google/android/libraries/places/R$id;->legal_disclosures_icon:I

    .line 195
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 198
    move-result-object p2

    .line 199
    check-cast p2, Landroid/widget/ImageView;

    .line 201
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzu:Landroid/widget/ImageView;

    .line 203
    sget p2, Lcom/google/android/libraries/places/R$id;->place_image_card_number_of_photos_text:I

    .line 205
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 208
    move-result-object p2

    .line 209
    check-cast p2, Landroid/widget/TextView;

    .line 211
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzv:Landroid/widget/TextView;

    .line 213
    sget p2, Lcom/google/android/libraries/places/R$id;->place_image_card_number_of_photos:I

    .line 215
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 218
    move-result-object p2

    .line 219
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzw:Landroid/view/View;

    .line 221
    sget p2, Lcom/google/android/libraries/places/R$id;->place_collage_error:I

    .line 223
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 226
    move-result-object p2

    .line 227
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzx:Landroid/view/View;

    .line 229
    sget p2, Lcom/google/android/libraries/places/R$id;->place_image_card2:I

    .line 231
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 234
    move-result-object p2

    .line 235
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzy:Landroid/view/View;

    .line 237
    sget p2, Lcom/google/android/libraries/places/R$id;->place_image_card3:I

    .line 239
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 242
    move-result-object p2

    .line 243
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzz:Landroid/view/View;

    .line 245
    new-instance v2, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;

    .line 247
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 250
    move-result-object v4

    .line 251
    const-string p2, "requireContext(...)"

    .line 253
    invoke-static {v4, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 256
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzr()I

    .line 259
    move-result v5

    .line 260
    iget-object v3, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzE:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 262
    const-string v8, "viewModel"

    .line 264
    if-eqz v3, :cond_12

    .line 266
    invoke-virtual {v3}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zze()Lcom/google/android/libraries/places/internal/zzpp;

    .line 269
    move-result-object v3

    .line 270
    if-eqz v3, :cond_1

    .line 272
    invoke-interface {v3}, Lcom/google/android/libraries/places/internal/zzpp;->zzb()Lcom/google/android/libraries/places/internal/zzed;

    .line 275
    move-result-object v3

    .line 276
    move-object v6, v3

    .line 277
    goto :goto_0

    .line 278
    :cond_1
    move-object v6, v0

    .line 279
    :goto_0
    sget-object v7, Lcom/google/android/libraries/places/widget/internal/placedetails/zzab;->zzb:Lcom/google/android/libraries/places/widget/internal/placedetails/zzab;

    .line 281
    move-object v3, p1

    .line 282
    invoke-direct/range {v2 .. v7}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;-><init>(Landroid/view/View;Landroid/content/Context;ILcom/google/android/libraries/places/internal/zzed;Lcom/google/android/libraries/places/widget/internal/placedetails/zzab;)V

    .line 285
    iput-object v2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzs:Lcom/google/android/libraries/places/widget/internal/placedetails/zzad;

    .line 287
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzy()V

    .line 290
    sget-object p1, Lcom/google/android/libraries/places/internal/zzop;->zza:Lcom/google/android/libraries/places/internal/zzop;

    .line 292
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 295
    move-result-object p1

    .line 296
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 299
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzr()I

    .line 302
    move-result v2

    .line 303
    invoke-static {p1, v2}, Lcom/google/android/libraries/places/internal/zzoo;->zza(Landroid/content/Context;I)I

    .line 306
    move-result p1

    .line 307
    iget-object v2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzt:Landroid/widget/ImageView;

    .line 309
    if-eqz v2, :cond_11

    .line 311
    invoke-virtual {v2, p1}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 314
    iget-object v2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzu:Landroid/widget/ImageView;

    .line 316
    const-string v3, "legalDisclosuresIcon"

    .line 318
    if-eqz v2, :cond_10

    .line 320
    invoke-virtual {v2, p1}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 323
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzu:Landroid/widget/ImageView;

    .line 325
    if-eqz p1, :cond_f

    .line 327
    new-instance v2, Lcom/google/android/libraries/places/widget/zzs;

    .line 329
    invoke-direct {v2, p0}, Lcom/google/android/libraries/places/widget/zzs;-><init>(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;)V

    .line 332
    invoke-virtual {p1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 335
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzE:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 337
    if-eqz p1, :cond_e

    .line 339
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zza()Landroidx/lifecycle/v0;

    .line 342
    move-result-object p1

    .line 343
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/o0;

    .line 346
    move-result-object v2

    .line 347
    new-instance v3, Lcom/google/android/libraries/places/widget/zzae;

    .line 349
    invoke-direct {v3, p0}, Lcom/google/android/libraries/places/widget/zzae;-><init>(Ljava/lang/Object;)V

    .line 352
    new-instance v4, Lcom/google/android/libraries/places/widget/zzag;

    .line 354
    invoke-direct {v4, v3}, Lcom/google/android/libraries/places/widget/zzag;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 357
    invoke-virtual {p1, v2, v4}, Landroidx/lifecycle/v0;->k(Landroidx/lifecycle/o0;Landroidx/lifecycle/c1;)V

    .line 360
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzE:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 362
    if-eqz p1, :cond_d

    .line 364
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zzb()Landroidx/lifecycle/v0;

    .line 367
    move-result-object p1

    .line 368
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/o0;

    .line 371
    move-result-object v2

    .line 372
    new-instance v3, Lcom/google/android/libraries/places/widget/zzaf;

    .line 374
    invoke-direct {v3, p0}, Lcom/google/android/libraries/places/widget/zzaf;-><init>(Ljava/lang/Object;)V

    .line 377
    new-instance v4, Lcom/google/android/libraries/places/widget/zzag;

    .line 379
    invoke-direct {v4, v3}, Lcom/google/android/libraries/places/widget/zzag;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 382
    invoke-virtual {p1, v2, v4}, Landroidx/lifecycle/v0;->k(Landroidx/lifecycle/o0;Landroidx/lifecycle/c1;)V

    .line 385
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzE:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 387
    if-eqz p1, :cond_c

    .line 389
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zzd()Landroidx/lifecycle/b1;

    .line 392
    move-result-object p1

    .line 393
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/o0;

    .line 396
    move-result-object v2

    .line 397
    new-instance v3, Lcom/google/android/libraries/places/widget/zzu;

    .line 399
    invoke-direct {v3, p0}, Lcom/google/android/libraries/places/widget/zzu;-><init>(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;)V

    .line 402
    new-instance v4, Lcom/google/android/libraries/places/widget/zzag;

    .line 404
    invoke-direct {v4, v3}, Lcom/google/android/libraries/places/widget/zzag;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 407
    invoke-virtual {p1, v2, v4}, Landroidx/lifecycle/v0;->k(Landroidx/lifecycle/o0;Landroidx/lifecycle/c1;)V

    .line 410
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzE:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 412
    if-eqz p1, :cond_b

    .line 414
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zzc()Ljava/util/List;

    .line 417
    move-result-object p1

    .line 418
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 421
    move-result-object p1

    .line 422
    check-cast p1, Landroidx/lifecycle/v0;

    .line 424
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/o0;

    .line 427
    move-result-object v1

    .line 428
    new-instance v2, Lcom/google/android/libraries/places/widget/zzv;

    .line 430
    invoke-direct {v2, p0}, Lcom/google/android/libraries/places/widget/zzv;-><init>(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;)V

    .line 433
    new-instance v3, Lcom/google/android/libraries/places/widget/zzag;

    .line 435
    invoke-direct {v3, v2}, Lcom/google/android/libraries/places/widget/zzag;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 438
    invoke-virtual {p1, v1, v3}, Landroidx/lifecycle/v0;->k(Landroidx/lifecycle/o0;Landroidx/lifecycle/c1;)V

    .line 441
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzE:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 443
    if-eqz p1, :cond_a

    .line 445
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zzc()Ljava/util/List;

    .line 448
    move-result-object p1

    .line 449
    const/4 v1, 0x1

    .line 450
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 453
    move-result-object p1

    .line 454
    check-cast p1, Landroidx/lifecycle/v0;

    .line 456
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/o0;

    .line 459
    move-result-object v1

    .line 460
    new-instance v2, Lcom/google/android/libraries/places/widget/zzw;

    .line 462
    invoke-direct {v2, p0}, Lcom/google/android/libraries/places/widget/zzw;-><init>(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;)V

    .line 465
    new-instance v3, Lcom/google/android/libraries/places/widget/zzag;

    .line 467
    invoke-direct {v3, v2}, Lcom/google/android/libraries/places/widget/zzag;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 470
    invoke-virtual {p1, v1, v3}, Landroidx/lifecycle/v0;->k(Landroidx/lifecycle/o0;Landroidx/lifecycle/c1;)V

    .line 473
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzE:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 475
    if-eqz p1, :cond_9

    .line 477
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zzc()Ljava/util/List;

    .line 480
    move-result-object p1

    .line 481
    const/4 v1, 0x2

    .line 482
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 485
    move-result-object p1

    .line 486
    check-cast p1, Landroidx/lifecycle/v0;

    .line 488
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/o0;

    .line 491
    move-result-object v1

    .line 492
    new-instance v2, Lcom/google/android/libraries/places/widget/zzx;

    .line 494
    invoke-direct {v2, p0}, Lcom/google/android/libraries/places/widget/zzx;-><init>(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;)V

    .line 497
    new-instance v3, Lcom/google/android/libraries/places/widget/zzag;

    .line 499
    invoke-direct {v3, v2}, Lcom/google/android/libraries/places/widget/zzag;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 502
    invoke-virtual {p1, v1, v3}, Landroidx/lifecycle/v0;->k(Landroidx/lifecycle/o0;Landroidx/lifecycle/c1;)V

    .line 505
    sget-object p1, Lcom/google/android/libraries/places/internal/zzamh;->zzc:Lcom/google/android/libraries/places/internal/zzamh;

    .line 507
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzA:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 509
    if-eqz v1, :cond_8

    .line 511
    sget-object v2, Lcom/google/android/libraries/places/widget/model/Orientation;->VERTICAL:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 513
    if-ne v1, v2, :cond_2

    .line 515
    sget-object v1, Lcom/google/android/libraries/places/internal/zzamf;->zzb:Lcom/google/android/libraries/places/internal/zzamf;

    .line 517
    goto :goto_1

    .line 518
    :cond_2
    sget-object v1, Lcom/google/android/libraries/places/internal/zzamf;->zzc:Lcom/google/android/libraries/places/internal/zzamf;

    .line 520
    :goto_1
    iget-object v2, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzB:Ljava/util/List;

    .line 522
    if-eqz v2, :cond_7

    .line 524
    check-cast v2, Ljava/lang/Iterable;

    .line 526
    new-instance v3, Ljava/util/ArrayList;

    .line 528
    const/16 v4, 0xa

    .line 530
    invoke-static {v2, v4}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 533
    move-result v4

    .line 534
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 537
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 540
    move-result-object v2

    .line 541
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 544
    move-result v4

    .line 545
    if-eqz v4, :cond_3

    .line 547
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 550
    move-result-object v4

    .line 551
    check-cast v4, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 553
    sget-object v5, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;->MEDIA:Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;

    .line 555
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 558
    move-result v4

    .line 559
    packed-switch v4, :pswitch_data_0

    .line 562
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 564
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 567
    throw p1

    .line 568
    :pswitch_0
    sget-object v4, Lcom/google/android/libraries/places/internal/zzamc;->zzs:Lcom/google/android/libraries/places/internal/zzamc;

    .line 570
    goto :goto_3

    .line 571
    :pswitch_1
    sget-object v4, Lcom/google/android/libraries/places/internal/zzamc;->zzr:Lcom/google/android/libraries/places/internal/zzamc;

    .line 573
    goto :goto_3

    .line 574
    :pswitch_2
    sget-object v4, Lcom/google/android/libraries/places/internal/zzamc;->zzq:Lcom/google/android/libraries/places/internal/zzamc;

    .line 576
    goto :goto_3

    .line 577
    :pswitch_3
    sget-object v4, Lcom/google/android/libraries/places/internal/zzamc;->zzp:Lcom/google/android/libraries/places/internal/zzamc;

    .line 579
    goto :goto_3

    .line 580
    :pswitch_4
    sget-object v4, Lcom/google/android/libraries/places/internal/zzamc;->zzo:Lcom/google/android/libraries/places/internal/zzamc;

    .line 582
    goto :goto_3

    .line 583
    :pswitch_5
    sget-object v4, Lcom/google/android/libraries/places/internal/zzamc;->zzn:Lcom/google/android/libraries/places/internal/zzamc;

    .line 585
    goto :goto_3

    .line 586
    :pswitch_6
    sget-object v4, Lcom/google/android/libraries/places/internal/zzamc;->zzm:Lcom/google/android/libraries/places/internal/zzamc;

    .line 588
    goto :goto_3

    .line 589
    :pswitch_7
    sget-object v4, Lcom/google/android/libraries/places/internal/zzamc;->zzl:Lcom/google/android/libraries/places/internal/zzamc;

    .line 591
    goto :goto_3

    .line 592
    :pswitch_8
    sget-object v4, Lcom/google/android/libraries/places/internal/zzamc;->zzk:Lcom/google/android/libraries/places/internal/zzamc;

    .line 594
    goto :goto_3

    .line 595
    :pswitch_9
    sget-object v4, Lcom/google/android/libraries/places/internal/zzamc;->zzj:Lcom/google/android/libraries/places/internal/zzamc;

    .line 597
    goto :goto_3

    .line 598
    :pswitch_a
    sget-object v4, Lcom/google/android/libraries/places/internal/zzamc;->zzg:Lcom/google/android/libraries/places/internal/zzamc;

    .line 600
    goto :goto_3

    .line 601
    :pswitch_b
    sget-object v4, Lcom/google/android/libraries/places/internal/zzamc;->zze:Lcom/google/android/libraries/places/internal/zzamc;

    .line 603
    goto :goto_3

    .line 604
    :pswitch_c
    sget-object v4, Lcom/google/android/libraries/places/internal/zzamc;->zzf:Lcom/google/android/libraries/places/internal/zzamc;

    .line 606
    goto :goto_3

    .line 607
    :pswitch_d
    sget-object v4, Lcom/google/android/libraries/places/internal/zzamc;->zzd:Lcom/google/android/libraries/places/internal/zzamc;

    .line 609
    goto :goto_3

    .line 610
    :pswitch_e
    sget-object v4, Lcom/google/android/libraries/places/internal/zzamc;->zzc:Lcom/google/android/libraries/places/internal/zzamc;

    .line 612
    goto :goto_3

    .line 613
    :pswitch_f
    sget-object v4, Lcom/google/android/libraries/places/internal/zzamc;->zzb:Lcom/google/android/libraries/places/internal/zzamc;

    .line 615
    :goto_3
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 618
    goto :goto_2

    .line 619
    :cond_3
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzr()I

    .line 622
    move-result v2

    .line 623
    new-instance v4, Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;

    .line 625
    invoke-direct {v4, p1, v1, v3, v2}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;-><init>(Lcom/google/android/libraries/places/internal/zzamh;Lcom/google/android/libraries/places/internal/zzamf;Ljava/util/List;I)V

    .line 628
    iput-object v4, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzC:Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;

    .line 630
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzE:Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;

    .line 632
    if-eqz p1, :cond_6

    .line 634
    invoke-virtual {p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbj;->zzi()Lcom/google/android/libraries/places/internal/zzpq;

    .line 637
    move-result-object p1

    .line 638
    invoke-virtual {v4, p1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;->zza(Lcom/google/android/libraries/places/internal/zzpq;)V

    .line 641
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzC:Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;

    .line 643
    if-eqz p1, :cond_5

    .line 645
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 648
    move-result-object v1

    .line 649
    invoke-static {v1, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 652
    invoke-virtual {p1, v1}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzo;->zzb(Landroid/content/Context;)V

    .line 655
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzk:Landroid/widget/ImageButton;

    .line 657
    if-eqz p1, :cond_4

    .line 659
    new-instance p2, Lcom/google/android/libraries/places/widget/zzy;

    .line 661
    invoke-direct {p2, p0}, Lcom/google/android/libraries/places/widget/zzy;-><init>(Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;)V

    .line 664
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 667
    return-void

    .line 668
    :cond_4
    const-string p1, "genAiMenu"

    .line 670
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 673
    throw v0

    .line 674
    :cond_5
    const-string p1, "analyticsReporter"

    .line 676
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 679
    throw v0

    .line 680
    :cond_6
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 683
    throw v0

    .line 684
    :cond_7
    const-string p1, "content"

    .line 686
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 689
    throw v0

    .line 690
    :cond_8
    const-string p1, "orientation"

    .line 692
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 695
    throw v0

    .line 696
    :cond_9
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 699
    throw v0

    .line 700
    :cond_a
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 703
    throw v0

    .line 704
    :cond_b
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 707
    throw v0

    .line 708
    :cond_c
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 711
    throw v0

    .line 712
    :cond_d
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 715
    throw v0

    .line 716
    :cond_e
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 719
    throw v0

    .line 720
    :cond_f
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 723
    throw v0

    .line 724
    :cond_10
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 727
    throw v0

    .line 728
    :cond_11
    const-string p1, "attributionImage"

    .line 730
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 733
    throw v0

    .line 734
    :cond_12
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 737
    throw v0

    .line 738
    :cond_13
    const-string p1, "tabLayout"

    .line 740
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 743
    throw v0

    .line 559
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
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

.method public final setPlaceLoadListener(Lcom/google/android/libraries/places/widget/PlaceLoadListener;)V
    .locals 1
    .param p1    # Lcom/google/android/libraries/places/widget/PlaceLoadListener;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "listener"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;->zzF:Lcom/google/android/libraries/places/widget/PlaceLoadListener;

    .line 8
    return-void
.end method
