.class public final Lcom/google/android/libraries/places/widget/PlaceSearchFragment;
.super Landroidx/fragment/app/Fragment;
.source "com.google.android.libraries.places:places@@5.0.0"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Companion;,
        Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00d4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u0000 o2\u00020\u0001:\u0003mnoB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0012\u00108\u001a\u0002092\u0008\u0010:\u001a\u0004\u0018\u00010;H\u0016J$\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\u0008\u0010@\u001a\u0004\u0018\u00010A2\u0008\u0010:\u001a\u0004\u0018\u00010;H\u0016J\u001a\u0010B\u001a\u0002092\u0006\u0010C\u001a\u00020=2\u0008\u0010:\u001a\u0004\u0018\u00010;H\u0016J\u0010\u0010D\u001a\u0002092\u0006\u0010E\u001a\u00020;H\u0016J\u0010\u0010F\u001a\u0002092\u0006\u0010G\u001a\u00020HH\u0007J\u0010\u0010I\u001a\u0002092\u0006\u0010G\u001a\u00020JH\u0007J\u0008\u0010K\u001a\u000209H\u0007J\u0010\u0010L\u001a\u0002092\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0008\u0010M\u001a\u000209H\u0002J\u0008\u0010N\u001a\u00020\u0015H\u0002J\u0008\u0010O\u001a\u000209H\u0002J\u0008\u0010P\u001a\u000209H\u0002J\u0016\u0010Q\u001a\u0002092\u000c\u0010R\u001a\u0008\u0012\u0004\u0012\u00020S0\u0019H\u0002J\"\u0010T\u001a\u0002092\u000e\u0010R\u001a\n\u0012\u0004\u0012\u00020S\u0018\u00010\u00192\u0008\u0010U\u001a\u0004\u0018\u00010VH\u0002J\u0008\u0010W\u001a\u000209H\u0002J\u0018\u0010X\u001a\u0002092\u000e\u0010R\u001a\n\u0012\u0004\u0012\u00020S\u0018\u00010\u0019H\u0002J\u0016\u0010Y\u001a\u0002092\u000c\u0010R\u001a\u0008\u0012\u0004\u0012\u00020S0\u0019H\u0002J\u0008\u0010Z\u001a\u00020\u0017H\u0002J\u0008\u00104\u001a\u00020\u001cH\u0002J\u0012\u0010[\u001a\u0002092\u0008\u0010U\u001a\u0004\u0018\u00010VH\u0002J\u0010\u0010\\\u001a\u00020S2\u0006\u0010]\u001a\u00020SH\u0002J\u0010\u0010^\u001a\u0002092\u0006\u0010_\u001a\u00020`H\u0007J\u000e\u0010a\u001a\u0008\u0012\u0004\u0012\u00020b0\u0019H\u0002J\u000e\u0010c\u001a\u0008\u0012\u0004\u0012\u00020d0\u0019H\u0002J\u000c\u0010e\u001a\u00020f*\u00020\u0017H\u0002J\u000c\u0010g\u001a\u00020h*\u00020\u001aH\u0002J\u000c\u0010i\u001a\u00020j*\u000203H\u0002J\u000c\u0010k\u001a\u00020l*\u00020-H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000c\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082.\u00a2\u0006\u0002\n\u0000R+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\"\u0010#\u001a\u0004\u0008\u001e\u0010\u001f\"\u0004\u0008 \u0010!R\u001a\u0010$\u001a\u00020\u0015X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008%\u0010&\"\u0004\u0008\'\u0010(R\u001a\u0010)\u001a\u00020\u0015X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008*\u0010&\"\u0004\u0008+\u0010(R\u001a\u0010,\u001a\u00020-X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008.\u0010/\"\u0004\u00080\u00101R\u001a\u00102\u001a\u000203X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u00084\u00105\"\u0004\u00086\u00107\u00a8\u0006p"
    }
    d2 = {
        "Lcom/google/android/libraries/places/widget/PlaceSearchFragment;",
        "Landroidx/fragment/app/Fragment;",
        "<init>",
        "()V",
        "viewModel",
        "Lcom/google/android/libraries/places/widget/internal/placesearch/PlaceSearchViewModel;",
        "recyclerView",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "layoutManager",
        "Landroidx/recyclerview/widget/LinearLayoutManager;",
        "fragmentAdapter",
        "Lcom/google/android/libraries/places/widget/internal/placesearch/PlaceListAdapter;",
        "loadingProgressBar",
        "Landroid/widget/ProgressBar;",
        "analyticsReporter",
        "Lcom/google/android/libraries/places/widget/internal/placesearch/AnalyticsReporter;",
        "listener",
        "Lcom/google/android/libraries/places/widget/PlaceSearchFragmentListener;",
        "scrollState",
        "Landroid/os/Parcelable;",
        "showLegalDisclosuresDialog",
        "",
        "orientation",
        "Lcom/google/android/libraries/places/widget/model/Orientation;",
        "content",
        "",
        "Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;",
        "<set-?>",
        "",
        "themeResId",
        "getThemeResId",
        "()I",
        "setThemeResId",
        "(I)V",
        "themeResId$delegate",
        "Lkotlin/properties/ReadWriteProperty;",
        "selectable",
        "getSelectable",
        "()Z",
        "setSelectable",
        "(Z)V",
        "preferTruncation",
        "getPreferTruncation",
        "setPreferTruncation",
        "attributionPosition",
        "Lcom/google/android/libraries/places/widget/model/AttributionPosition;",
        "getAttributionPosition",
        "()Lcom/google/android/libraries/places/widget/model/AttributionPosition;",
        "setAttributionPosition",
        "(Lcom/google/android/libraries/places/widget/model/AttributionPosition;)V",
        "mediaSize",
        "Lcom/google/android/libraries/places/widget/model/MediaSize;",
        "getMediaSize",
        "()Lcom/google/android/libraries/places/widget/model/MediaSize;",
        "setMediaSize",
        "(Lcom/google/android/libraries/places/widget/model/MediaSize;)V",
        "onCreate",
        "",
        "savedInstanceState",
        "Landroid/os/Bundle;",
        "onCreateView",
        "Landroid/view/View;",
        "inflater",
        "Landroid/view/LayoutInflater;",
        "container",
        "Landroid/view/ViewGroup;",
        "onViewCreated",
        "view",
        "onSaveInstanceState",
        "outState",
        "configureFromSearchByTextRequest",
        "request",
        "Lcom/google/android/libraries/places/api/net/SearchByTextRequest;",
        "configureFromSearchNearbyRequest",
        "Lcom/google/android/libraries/places/api/net/SearchNearbyRequest;",
        "unregisterListener",
        "registerListener",
        "openLegalDisclosuresDialog",
        "isRatingPresented",
        "updateAttributionAndDisclosureIcon",
        "showLoadingProgressBar",
        "onLoadPlaces",
        "places",
        "Lcom/google/android/libraries/places/api/model/Place;",
        "updateUi",
        "message",
        "",
        "updateAttributionPosition",
        "updateHorizontalGap",
        "updateRecyclerView",
        "getPlaceDetailsFragmentOrientation",
        "showText",
        "getReturnedPlace",
        "place",
        "setTestComponent",
        "component",
        "Lcom/google/android/libraries/places/widget/internal/inject/PlacesWidgetComponent;",
        "contentToPlaceFields",
        "Lcom/google/android/libraries/places/api/model/Place$Field;",
        "getPlaceListAdapterContent",
        "Lcom/google/android/libraries/places/widget/internal/placesearch/PlaceListAdapter$Content;",
        "toAnalyticsOrientation",
        "Lcom/google/common/logging/location/PlacesProto$PlaceSearchWidgetProto$PlaceSearchWidgetOrientation;",
        "toAnalyticsContent",
        "Lcom/google/common/logging/location/PlacesProto$PlaceSearchWidgetProto$PlaceSearchWidgetContent;",
        "toAnalyticsMediaSize",
        "Lcom/google/common/logging/location/PlacesProto$PlaceSearchWidgetProto$MediaSize;",
        "toAnalyticsAttributionPosition",
        "Lcom/google/common/logging/location/PlacesProto$PlaceWidgetAttributionPosition;",
        "ParcelableContentList",
        "Content",
        "Companion",
        "java.com.google.android.libraries.places.widget_place_search_3p"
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
            "Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;",
            ">;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final Companion:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Companion;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final STANDARD_CONTENT:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;",
            ">;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field static final synthetic zza:[Lkotlin/reflect/KProperty;


# instance fields
.field private zzb:Lcom/google/android/libraries/places/internal/zzqn;

.field private zzc:Landroidx/recyclerview/widget/RecyclerView;

.field private zzd:Landroidx/recyclerview/widget/LinearLayoutManager;

.field private zze:Lcom/google/android/libraries/places/internal/zzpz;

.field private zzf:Landroid/widget/ProgressBar;

.field private zzg:Lcom/google/android/libraries/places/internal/zzps;

.field private zzh:Lcom/google/android/libraries/places/widget/PlaceSearchFragmentListener;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private zzi:Landroid/os/Parcelable;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private zzj:Z

.field private zzk:Lcom/google/android/libraries/places/widget/model/Orientation;

.field private zzl:Ljava/util/List;

.field private final zzm:Lkotlin/properties/ReadWriteProperty;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private zzn:Z

.field private zzo:Z

.field private zzp:Lcom/google/android/libraries/places/widget/model/AttributionPosition;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private zzq:Lcom/google/android/libraries/places/widget/model/MediaSize;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .prologue
    .line 1
    const-class v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;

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
    sput-object v1, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zza:[Lkotlin/reflect/KProperty;

    .line 19
    new-instance v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Companion;

    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-direct {v0, v1}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 25
    sput-object v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->Companion:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Companion;

    .line 27
    sget-object v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;->MEDIA:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 29
    sget-object v1, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;->RATING:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 31
    sget-object v2, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;->TYPE:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 33
    sget-object v3, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;->PRICE:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 35
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;->ACCESSIBLE_ENTRANCE_ICON:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 37
    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->STANDARD_CONTENT:Ljava/util/List;

    .line 47
    invoke-static {}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;->getEntries()Lkotlin/enums/EnumEntries;

    .line 50
    move-result-object v0

    .line 51
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->a6(Ljava/lang/Iterable;)Ljava/util/List;

    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->ALL_CONTENT:Ljava/util/List;

    .line 57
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
    iput-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzm:Lkotlin/properties/ReadWriteProperty;

    .line 12
    sget-object v0, Lcom/google/android/libraries/places/widget/model/AttributionPosition;->TOP:Lcom/google/android/libraries/places/widget/model/AttributionPosition;

    .line 14
    iput-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzp:Lcom/google/android/libraries/places/widget/model/AttributionPosition;

    .line 16
    sget-object v0, Lcom/google/android/libraries/places/widget/model/MediaSize;->SMALL:Lcom/google/android/libraries/places/widget/model/MediaSize;

    .line 18
    iput-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzq:Lcom/google/android/libraries/places/widget/model/MediaSize;

    .line 20
    return-void
.end method

.method public static final newInstance(Ljava/util/List;)Lcom/google/android/libraries/places/widget/PlaceSearchFragment;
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
            "Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;",
            ">;)",
            "Lcom/google/android/libraries/places/widget/PlaceSearchFragment;"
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
    sget-object v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->Companion:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Companion;

    invoke-virtual {v0, p0}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Companion;->newInstance(Ljava/util/List;)Lcom/google/android/libraries/places/widget/PlaceSearchFragment;

    move-result-object p0

    return-object p0
.end method

.method public static final newInstance(Ljava/util/List;Lcom/google/android/libraries/places/widget/model/Orientation;)Lcom/google/android/libraries/places/widget/PlaceSearchFragment;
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
            "Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;",
            ">;",
            "Lcom/google/android/libraries/places/widget/model/Orientation;",
            ")",
            "Lcom/google/android/libraries/places/widget/PlaceSearchFragment;"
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
    sget-object v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->Companion:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Companion;

    invoke-virtual {v0, p0, p1}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Companion;->newInstance(Ljava/util/List;Lcom/google/android/libraries/places/widget/model/Orientation;)Lcom/google/android/libraries/places/widget/PlaceSearchFragment;

    move-result-object p0

    return-object p0
.end method

.method public static final newInstance(Ljava/util/List;Lcom/google/android/libraries/places/widget/model/Orientation;I)Lcom/google/android/libraries/places/widget/PlaceSearchFragment;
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
            "Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;",
            ">;",
            "Lcom/google/android/libraries/places/widget/model/Orientation;",
            "I)",
            "Lcom/google/android/libraries/places/widget/PlaceSearchFragment;"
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
    sget-object v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->Companion:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Companion;

    invoke-virtual {v0, p0, p1, p2}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Companion;->newInstance(Ljava/util/List;Lcom/google/android/libraries/places/widget/model/Orientation;I)Lcom/google/android/libraries/places/widget/PlaceSearchFragment;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic zzb(Lcom/google/android/libraries/places/widget/PlaceSearchFragment;)I
    .locals 0
    .param p0    # Lcom/google/android/libraries/places/widget/PlaceSearchFragment;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzl()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic zzc(Lcom/google/android/libraries/places/widget/PlaceSearchFragment;)Lcom/google/android/libraries/places/widget/model/Orientation;
    .locals 0
    .param p0    # Lcom/google/android/libraries/places/widget/PlaceSearchFragment;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzk:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 3
    return-object p0
.end method

.method static synthetic zzd(Lcom/google/android/libraries/places/widget/PlaceSearchFragment;Ljava/util/List;)Lkotlin/Unit;
    .locals 19

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v8, p1

    .line 5
    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    .line 8
    move-result v1

    .line 9
    const/4 v12, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 12
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 15
    move-result-object v1

    .line 16
    sget v2, Lcom/google/android/libraries/places/R$string;->place_search_no_places_to_display:I

    .line 18
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    move-result-object v1

    .line 22
    invoke-direct {v0, v12, v1}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzp(Ljava/util/List;Ljava/lang/String;)V

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-direct {v0, v8, v12}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzp(Ljava/util/List;Ljava/lang/String;)V

    .line 29
    :goto_0
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzk:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 31
    const-string v13, "orientation"

    .line 33
    if-eqz v1, :cond_22

    .line 35
    sget-object v2, Lcom/google/android/libraries/places/widget/model/Orientation;->VERTICAL:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 37
    const/4 v3, 0x1

    .line 38
    const/4 v4, 0x0

    .line 39
    if-ne v1, v2, :cond_1

    .line 41
    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 43
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 46
    move-result-object v5

    .line 47
    invoke-direct {v1, v5, v3, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;IZ)V

    .line 50
    iput-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzd:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 55
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 58
    move-result-object v5

    .line 59
    invoke-direct {v1, v5, v4, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;IZ)V

    .line 62
    iput-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzd:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 64
    :goto_1
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzc:Landroidx/recyclerview/widget/RecyclerView;

    .line 66
    const-string v14, "recyclerView"

    .line 68
    if-eqz v1, :cond_21

    .line 70
    iget-object v4, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzd:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 72
    const-string v15, "layoutManager"

    .line 74
    if-eqz v4, :cond_20

    .line 76
    invoke-virtual {v1, v4}, Landroidx/recyclerview/widget/RecyclerView;->p2(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    .line 79
    new-instance v1, Lcom/google/android/libraries/places/internal/zzpz;

    .line 81
    move-object v4, v2

    .line 82
    invoke-static {v0}, Landroidx/lifecycle/p0;->a(Landroidx/lifecycle/o0;)Landroidx/lifecycle/g0;

    .line 85
    move-result-object v2

    .line 86
    iget-object v5, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzk:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 88
    if-eqz v5, :cond_1f

    .line 90
    sget-object v6, Lcom/google/android/libraries/places/widget/model/Orientation;->HORIZONTAL:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 92
    if-ne v5, v6, :cond_2

    .line 94
    goto :goto_2

    .line 95
    :cond_2
    move-object v4, v6

    .line 96
    :goto_2
    invoke-direct {v0}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzl()I

    .line 99
    move-result v5

    .line 100
    iget-object v7, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzq:Lcom/google/android/libraries/places/widget/model/MediaSize;

    .line 102
    sget-object v9, Lcom/google/android/libraries/places/widget/model/MediaSize;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 104
    sget-object v9, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;->MEDIA:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 106
    sget-object v10, Lcom/google/android/libraries/places/widget/model/AttributionPosition;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 108
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 111
    move-result v7

    .line 112
    if-eq v7, v3, :cond_4

    .line 114
    const/4 v3, 0x2

    .line 115
    if-eq v7, v3, :cond_3

    .line 117
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 120
    move-result-object v3

    .line 121
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 124
    move-result-object v3

    .line 125
    sget v7, Lcom/google/android/libraries/places/R$dimen;->place_search_image_size_small:I

    .line 127
    invoke-virtual {v3, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 130
    move-result v3

    .line 131
    :goto_3
    move-object v7, v6

    .line 132
    goto :goto_4

    .line 133
    :cond_3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 136
    move-result-object v3

    .line 137
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 140
    move-result-object v3

    .line 141
    sget v7, Lcom/google/android/libraries/places/R$dimen;->place_search_image_size_large:I

    .line 143
    invoke-virtual {v3, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 146
    move-result v3

    .line 147
    goto :goto_3

    .line 148
    :cond_4
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 151
    move-result-object v3

    .line 152
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 155
    move-result-object v3

    .line 156
    sget v7, Lcom/google/android/libraries/places/R$dimen;->place_search_image_size_medium:I

    .line 158
    invoke-virtual {v3, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 161
    move-result v3

    .line 162
    goto :goto_3

    .line 163
    :goto_4
    iget-boolean v6, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzn:Z

    .line 165
    move-object v10, v7

    .line 166
    iget-boolean v7, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzo:Z

    .line 168
    iget-object v11, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzb:Lcom/google/android/libraries/places/internal/zzqn;

    .line 170
    if-eqz v11, :cond_1e

    .line 172
    invoke-virtual {v11}, Lcom/google/android/libraries/places/internal/zzqn;->zze()Lcom/google/android/libraries/places/internal/zzpp;

    .line 175
    move-result-object v11

    .line 176
    move-object/from16 v16, v10

    .line 178
    new-instance v10, Ljava/util/ArrayList;

    .line 180
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 183
    move-object/from16 v17, v12

    .line 185
    iget-object v12, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzl:Ljava/util/List;

    .line 187
    const-string v18, "content"

    .line 189
    if-eqz v12, :cond_1d

    .line 191
    invoke-interface {v12, v9}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 194
    move-result v9

    .line 195
    if-eqz v9, :cond_5

    .line 197
    sget-object v9, Lcom/google/android/libraries/places/internal/zzpt;->zza:Lcom/google/android/libraries/places/internal/zzpt;

    .line 199
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 202
    :cond_5
    iget-object v9, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzl:Ljava/util/List;

    .line 204
    if-eqz v9, :cond_1c

    .line 206
    sget-object v12, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;->ADDRESS:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 208
    invoke-interface {v9, v12}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 211
    move-result v9

    .line 212
    if-eqz v9, :cond_6

    .line 214
    sget-object v9, Lcom/google/android/libraries/places/internal/zzpt;->zzb:Lcom/google/android/libraries/places/internal/zzpt;

    .line 216
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 219
    :cond_6
    iget-object v9, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzl:Ljava/util/List;

    .line 221
    if-eqz v9, :cond_1b

    .line 223
    sget-object v12, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;->RATING:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 225
    invoke-interface {v9, v12}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 228
    move-result v9

    .line 229
    if-eqz v9, :cond_7

    .line 231
    sget-object v9, Lcom/google/android/libraries/places/internal/zzpt;->zzc:Lcom/google/android/libraries/places/internal/zzpt;

    .line 233
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 236
    :cond_7
    iget-object v9, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzl:Ljava/util/List;

    .line 238
    if-eqz v9, :cond_1a

    .line 240
    sget-object v12, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;->PRICE:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 242
    invoke-interface {v9, v12}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 245
    move-result v9

    .line 246
    if-eqz v9, :cond_8

    .line 248
    sget-object v9, Lcom/google/android/libraries/places/internal/zzpt;->zzd:Lcom/google/android/libraries/places/internal/zzpt;

    .line 250
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 253
    :cond_8
    iget-object v9, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzl:Ljava/util/List;

    .line 255
    if-eqz v9, :cond_19

    .line 257
    sget-object v12, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;->TYPE:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 259
    invoke-interface {v9, v12}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 262
    move-result v9

    .line 263
    if-eqz v9, :cond_9

    .line 265
    sget-object v9, Lcom/google/android/libraries/places/internal/zzpt;->zze:Lcom/google/android/libraries/places/internal/zzpt;

    .line 267
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 270
    :cond_9
    iget-object v9, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzl:Ljava/util/List;

    .line 272
    if-eqz v9, :cond_18

    .line 274
    sget-object v12, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;->ACCESSIBLE_ENTRANCE_ICON:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 276
    invoke-interface {v9, v12}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 279
    move-result v9

    .line 280
    if-eqz v9, :cond_a

    .line 282
    sget-object v9, Lcom/google/android/libraries/places/internal/zzpt;->zzf:Lcom/google/android/libraries/places/internal/zzpt;

    .line 284
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 287
    :cond_a
    iget-object v9, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzl:Ljava/util/List;

    .line 289
    if-eqz v9, :cond_17

    .line 291
    sget-object v12, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;->OPEN_NOW_STATUS:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 293
    invoke-interface {v9, v12}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 296
    move-result v9

    .line 297
    if-eqz v9, :cond_b

    .line 299
    sget-object v9, Lcom/google/android/libraries/places/internal/zzpt;->zzg:Lcom/google/android/libraries/places/internal/zzpt;

    .line 301
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 304
    :cond_b
    move-object v9, v11

    .line 305
    new-instance v11, Lcom/google/android/libraries/places/widget/zzar;

    .line 307
    invoke-direct {v11, v0, v8}, Lcom/google/android/libraries/places/widget/zzar;-><init>(Lcom/google/android/libraries/places/widget/PlaceSearchFragment;Ljava/util/List;)V

    .line 310
    move v12, v5

    .line 311
    move v5, v3

    .line 312
    move-object v3, v4

    .line 313
    move v4, v12

    .line 314
    move-object/from16 v12, v16

    .line 316
    invoke-direct/range {v1 .. v11}, Lcom/google/android/libraries/places/internal/zzpz;-><init>(Lkotlinx/coroutines/r0;Lcom/google/android/libraries/places/widget/model/Orientation;IIZZLjava/util/List;Lcom/google/android/libraries/places/internal/zzpp;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V

    .line 319
    iput-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zze:Lcom/google/android/libraries/places/internal/zzpz;

    .line 321
    iget-object v2, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzc:Landroidx/recyclerview/widget/RecyclerView;

    .line 323
    if-eqz v2, :cond_16

    .line 325
    invoke-virtual {v2, v1}, Landroidx/recyclerview/widget/RecyclerView;->f2(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 328
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzc:Landroidx/recyclerview/widget/RecyclerView;

    .line 330
    if-eqz v1, :cond_15

    .line 332
    const/16 v2, 0xa

    .line 334
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView;->n2(I)V

    .line 337
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzk:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 339
    if-eqz v1, :cond_14

    .line 341
    if-ne v1, v12, :cond_d

    .line 343
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzc:Landroidx/recyclerview/widget/RecyclerView;

    .line 345
    if-eqz v1, :cond_c

    .line 347
    new-instance v2, Lcom/google/android/libraries/places/widget/zzav;

    .line 349
    invoke-direct {v2, v0}, Lcom/google/android/libraries/places/widget/zzav;-><init>(Lcom/google/android/libraries/places/widget/PlaceSearchFragment;)V

    .line 352
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView;->q(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 355
    goto :goto_5

    .line 356
    :cond_c
    invoke-static {v14}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 359
    throw v17

    .line 360
    :cond_d
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->requireView()Landroid/view/View;

    .line 363
    move-result-object v1

    .line 364
    sget v2, Lcom/google/android/libraries/places/R$attr;->placesColorOutlineDecorative:I

    .line 366
    invoke-static {v1, v2}, Lcom/google/android/material/color/u;->d(Landroid/view/View;I)I

    .line 369
    move-result v1

    .line 370
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 373
    move-result-object v2

    .line 374
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 377
    move-result-object v2

    .line 378
    sget v3, Lcom/google/android/libraries/places/R$dimen;->place_widget_border_width:I

    .line 380
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 383
    move-result v2

    .line 384
    new-instance v3, Landroid/graphics/drawable/GradientDrawable;

    .line 386
    invoke-direct {v3}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 389
    filled-new-array {v1, v1}, [I

    .line 392
    move-result-object v1

    .line 393
    invoke-virtual {v3, v1}, Landroid/graphics/drawable/GradientDrawable;->setColors([I)V

    .line 396
    invoke-virtual {v3, v2, v2}, Landroid/graphics/drawable/GradientDrawable;->setSize(II)V

    .line 399
    new-instance v1, Landroidx/recyclerview/widget/l;

    .line 401
    iget-object v2, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzc:Landroidx/recyclerview/widget/RecyclerView;

    .line 403
    if-eqz v2, :cond_13

    .line 405
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 408
    move-result-object v2

    .line 409
    iget-object v4, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzd:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 411
    if-eqz v4, :cond_12

    .line 413
    invoke-virtual {v4}, Landroidx/recyclerview/widget/LinearLayoutManager;->Q2()I

    .line 416
    move-result v4

    .line 417
    invoke-direct {v1, v2, v4}, Landroidx/recyclerview/widget/l;-><init>(Landroid/content/Context;I)V

    .line 420
    invoke-virtual {v1, v3}, Landroidx/recyclerview/widget/l;->i(Landroid/graphics/drawable/Drawable;)V

    .line 423
    iget-object v2, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzc:Landroidx/recyclerview/widget/RecyclerView;

    .line 425
    if-eqz v2, :cond_11

    .line 427
    invoke-virtual {v2, v1}, Landroidx/recyclerview/widget/RecyclerView;->q(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 430
    :goto_5
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzc:Landroidx/recyclerview/widget/RecyclerView;

    .line 432
    if-eqz v1, :cond_10

    .line 434
    new-instance v2, Lcom/google/android/libraries/places/widget/zzas;

    .line 436
    invoke-direct {v2, v0}, Lcom/google/android/libraries/places/widget/zzas;-><init>(Lcom/google/android/libraries/places/widget/PlaceSearchFragment;)V

    .line 439
    invoke-virtual {v1, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 442
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzc:Landroidx/recyclerview/widget/RecyclerView;

    .line 444
    if-eqz v1, :cond_f

    .line 446
    new-instance v2, Lcom/google/android/libraries/places/widget/zzaw;

    .line 448
    invoke-direct {v2, v0}, Lcom/google/android/libraries/places/widget/zzaw;-><init>(Lcom/google/android/libraries/places/widget/PlaceSearchFragment;)V

    .line 451
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView;->u(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 454
    iget-object v1, v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzf:Landroid/widget/ProgressBar;

    .line 456
    if-eqz v1, :cond_e

    .line 458
    const/16 v2, 0x8

    .line 460
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 463
    invoke-direct/range {p0 .. p1}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzo(Ljava/util/List;)V

    .line 466
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 468
    return-object v0

    .line 469
    :cond_e
    const-string v0, "loadingProgressBar"

    .line 471
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 474
    throw v17

    .line 475
    :cond_f
    invoke-static {v14}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 478
    throw v17

    .line 479
    :cond_10
    invoke-static {v14}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 482
    throw v17

    .line 483
    :cond_11
    invoke-static {v14}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 486
    throw v17

    .line 487
    :cond_12
    invoke-static {v15}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 490
    throw v17

    .line 491
    :cond_13
    invoke-static {v14}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 494
    throw v17

    .line 495
    :cond_14
    invoke-static {v13}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 498
    throw v17

    .line 499
    :cond_15
    invoke-static {v14}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 502
    throw v17

    .line 503
    :cond_16
    invoke-static {v14}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 506
    throw v17

    .line 507
    :cond_17
    invoke-static/range {v18 .. v18}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 510
    throw v17

    .line 511
    :cond_18
    invoke-static/range {v18 .. v18}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 514
    throw v17

    .line 515
    :cond_19
    invoke-static/range {v18 .. v18}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 518
    throw v17

    .line 519
    :cond_1a
    invoke-static/range {v18 .. v18}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 522
    throw v17

    .line 523
    :cond_1b
    invoke-static/range {v18 .. v18}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 526
    throw v17

    .line 527
    :cond_1c
    invoke-static/range {v18 .. v18}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 530
    throw v17

    .line 531
    :cond_1d
    invoke-static/range {v18 .. v18}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 534
    throw v17

    .line 535
    :cond_1e
    move-object/from16 v17, v12

    .line 537
    const-string v0, "viewModel"

    .line 539
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 542
    throw v17

    .line 543
    :cond_1f
    move-object/from16 v17, v12

    .line 545
    invoke-static {v13}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 548
    throw v17

    .line 549
    :cond_20
    move-object/from16 v17, v12

    .line 551
    invoke-static {v15}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 554
    throw v17

    .line 555
    :cond_21
    move-object/from16 v17, v12

    .line 557
    invoke-static {v14}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 560
    throw v17

    .line 561
    :cond_22
    move-object/from16 v17, v12

    .line 563
    invoke-static {v13}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 566
    throw v17
.end method

.method static synthetic zze(Lcom/google/android/libraries/places/widget/PlaceSearchFragment;Ljava/util/List;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zze:Lcom/google/android/libraries/places/internal/zzpz;

    .line 3
    if-eqz p0, :cond_0

    .line 5
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 8
    invoke-virtual {p0, p1}, Lcom/google/android/libraries/places/internal/zzpz;->zzc(Ljava/util/List;)V

    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    return-object p0

    .line 14
    :cond_0
    const-string p0, "fragmentAdapter"

    .line 16
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 19
    const/4 p0, 0x0

    .line 20
    throw p0
.end method

.method static synthetic zzf(Lcom/google/android/libraries/places/widget/PlaceSearchFragment;Ljava/lang/Exception;)Lkotlin/Unit;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzf:Landroid/widget/ProgressBar;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 6
    const/16 v2, 0x8

    .line 8
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 14
    move-result-object v0

    .line 15
    sget v2, Lcom/google/android/libraries/places/R$string;->place_search_loading_failed:I

    .line 17
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 20
    move-result-object v0

    .line 21
    invoke-direct {p0, v1, v0}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzp(Ljava/util/List;Ljava/lang/String;)V

    .line 24
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzh:Lcom/google/android/libraries/places/widget/PlaceSearchFragmentListener;

    .line 26
    if-eqz v0, :cond_0

    .line 28
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 31
    invoke-interface {v0, p1}, Lcom/google/android/libraries/places/widget/PlaceSearchFragmentListener;->onRequestError(Ljava/lang/Exception;)V

    .line 34
    :cond_0
    iget-object p0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzg:Lcom/google/android/libraries/places/internal/zzps;

    .line 36
    if-eqz p0, :cond_1

    .line 38
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzps;->zzf()V

    .line 41
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    return-object p0

    .line 44
    :cond_1
    const-string p0, "analyticsReporter"

    .line 46
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 49
    throw v1

    .line 50
    :cond_2
    const-string p0, "loadingProgressBar"

    .line 52
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 55
    throw v1
.end method

.method static synthetic zzg(Lcom/google/android/libraries/places/widget/PlaceSearchFragment;Landroid/content/DialogInterface;)V
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzj:Z

    .line 4
    return-void
.end method

.method static synthetic zzh(Lcom/google/android/libraries/places/widget/PlaceSearchFragment;Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzm()V

    .line 4
    return-void
.end method

.method static synthetic zzi(Lcom/google/android/libraries/places/widget/PlaceSearchFragment;Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzm()V

    .line 4
    return-void
.end method

.method static synthetic zzj(Lcom/google/android/libraries/places/widget/PlaceSearchFragment;Ljava/util/List;I)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzh:Lcom/google/android/libraries/places/widget/PlaceSearchFragmentListener;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lcom/google/android/libraries/places/api/model/Place;

    .line 11
    invoke-static {p1}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzr(Lcom/google/android/libraries/places/api/model/Place;)Lcom/google/android/libraries/places/api/model/Place;

    .line 14
    move-result-object p1

    .line 15
    invoke-interface {v0, p1}, Lcom/google/android/libraries/places/widget/PlaceSearchFragmentListener;->onPlaceSelected(Lcom/google/android/libraries/places/api/model/Place;)V

    .line 18
    :cond_0
    iget-object p0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzg:Lcom/google/android/libraries/places/internal/zzps;

    .line 20
    if-eqz p0, :cond_1

    .line 22
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzps;->zze()V

    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    return-object p0

    .line 28
    :cond_1
    const-string p0, "analyticsReporter"

    .line 30
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 33
    const/4 p0, 0x0

    .line 34
    throw p0
.end method

.method static synthetic zzk(Lcom/google/android/libraries/places/widget/PlaceSearchFragment;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzi:Landroid/os/Parcelable;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object p0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzc:Landroidx/recyclerview/widget/RecyclerView;

    .line 7
    if-eqz p0, :cond_0

    .line 9
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->M0()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_1

    .line 15
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->x1(Landroid/os/Parcelable;)V

    .line 18
    return-void

    .line 19
    :cond_0
    const-string p0, "recyclerView"

    .line 21
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 24
    const/4 p0, 0x0

    .line 25
    throw p0

    .line 26
    :cond_1
    return-void
.end method

.method private final zzl()I
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zza:[Lkotlin/reflect/KProperty;

    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 6
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzm:Lkotlin/properties/ReadWriteProperty;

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

.method private final zzm()V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzj:Z

    .line 4
    sget-object v0, Lcom/google/android/libraries/places/internal/zzpe;->zzb:Lcom/google/android/libraries/places/internal/zzpe;

    .line 6
    filled-new-array {v0}, [Lcom/google/android/libraries/places/internal/zzpe;

    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->U([Ljava/lang/Object;)Ljava/util/List;

    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzl:Ljava/util/List;

    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v1, :cond_5

    .line 19
    sget-object v3, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;->RATING:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 21
    invoke-interface {v1, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_4

    .line 27
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzb:Lcom/google/android/libraries/places/internal/zzqn;

    .line 29
    if-eqz v1, :cond_3

    .line 31
    invoke-virtual {v1}, Lcom/google/android/libraries/places/internal/zzqn;->zza()Landroidx/lifecycle/v0;

    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Landroidx/lifecycle/v0;->f()Ljava/lang/Object;

    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Ljava/util/List;

    .line 41
    if-eqz v1, :cond_4

    .line 43
    check-cast v1, Ljava/lang/Iterable;

    .line 45
    instance-of v2, v1, Ljava/util/Collection;

    .line 47
    if-eqz v2, :cond_0

    .line 49
    move-object v2, v1

    .line 50
    check-cast v2, Ljava/util/Collection;

    .line 52
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 55
    move-result v2

    .line 56
    if-nez v2, :cond_4

    .line 58
    :cond_0
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 61
    move-result-object v1

    .line 62
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_4

    .line 68
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 71
    move-result-object v2

    .line 72
    check-cast v2, Lcom/google/android/libraries/places/api/model/Place;

    .line 74
    invoke-virtual {v2}, Lcom/google/android/libraries/places/api/model/Place;->getRating()Ljava/lang/Double;

    .line 77
    move-result-object v3

    .line 78
    if-eqz v3, :cond_1

    .line 80
    invoke-virtual {v2}, Lcom/google/android/libraries/places/api/model/Place;->getUserRatingCount()Ljava/lang/Integer;

    .line 83
    move-result-object v3

    .line 84
    if-eqz v3, :cond_1

    .line 86
    invoke-virtual {v2}, Lcom/google/android/libraries/places/api/model/Place;->getUserRatingCount()Ljava/lang/Integer;

    .line 89
    move-result-object v2

    .line 90
    if-nez v2, :cond_2

    .line 92
    goto :goto_0

    .line 93
    :cond_2
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 96
    move-result v2

    .line 97
    if-eqz v2, :cond_1

    .line 99
    :goto_0
    sget-object v1, Lcom/google/android/libraries/places/internal/zzpe;->zza:Lcom/google/android/libraries/places/internal/zzpe;

    .line 101
    move-object v2, v0

    .line 102
    check-cast v2, Ljava/util/ArrayList;

    .line 104
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 107
    goto :goto_1

    .line 108
    :cond_3
    const-string v0, "viewModel"

    .line 110
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 113
    throw v2

    .line 114
    :cond_4
    :goto_1
    new-instance v1, Lcom/google/android/libraries/places/internal/zzpf;

    .line 116
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 119
    move-result-object v2

    .line 120
    const-string v3, "requireContext(...)"

    .line 122
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 125
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzl()I

    .line 128
    move-result v3

    .line 129
    invoke-direct {v1, v2, v3, v0}, Lcom/google/android/libraries/places/internal/zzpf;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 132
    new-instance v0, Lcom/google/android/libraries/places/widget/zzao;

    .line 134
    invoke-direct {v0, p0}, Lcom/google/android/libraries/places/widget/zzao;-><init>(Lcom/google/android/libraries/places/widget/PlaceSearchFragment;)V

    .line 137
    invoke-virtual {v1, v0}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 140
    invoke-virtual {v1}, Landroid/app/Dialog;->show()V

    .line 143
    return-void

    .line 144
    :cond_5
    const-string v0, "content"

    .line 146
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 149
    throw v2
.end method

.method private final zzn()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0, v0}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzp(Ljava/util/List;Ljava/lang/String;)V

    .line 5
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzf:Landroid/widget/ProgressBar;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 13
    return-void

    .line 14
    :cond_0
    const-string v1, "loadingProgressBar"

    .line 16
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 19
    throw v0
.end method

.method private final zzo(Ljava/util/List;)V
    .locals 2

    .prologue
    .line 1
    check-cast p1, Ljava/lang/Iterable;

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    const/16 v1, 0xa

    .line 7
    invoke-static {p1, v1}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 10
    move-result v1

    .line 11
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    move-result-object p1

    .line 18
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 24
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place;

    .line 30
    invoke-static {v1}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzr(Lcom/google/android/libraries/places/api/model/Place;)Lcom/google/android/libraries/places/api/model/Place;

    .line 33
    move-result-object v1

    .line 34
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzh:Lcom/google/android/libraries/places/widget/PlaceSearchFragmentListener;

    .line 40
    if-eqz p1, :cond_1

    .line 42
    invoke-interface {p1, v0}, Lcom/google/android/libraries/places/widget/PlaceSearchFragmentListener;->onLoad(Ljava/util/List;)V

    .line 45
    :cond_1
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzg:Lcom/google/android/libraries/places/internal/zzps;

    .line 47
    if-eqz p1, :cond_2

    .line 49
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzps;->zzd()V

    .line 52
    return-void

    .line 53
    :cond_2
    const-string p1, "analyticsReporter"

    .line 55
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 58
    const/4 p1, 0x0

    .line 59
    throw p1
.end method

.method private final zzp(Ljava/util/List;Ljava/lang/String;)V
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireView()Landroid/view/View;

    .line 4
    move-result-object v0

    .line 5
    sget v1, Lcom/google/android/libraries/places/R$id;->place_search_attribution_container_top:I

    .line 7
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/widget/LinearLayout;

    .line 13
    const/4 v1, 0x0

    .line 14
    const/16 v2, 0x8

    .line 16
    if-eqz v0, :cond_1

    .line 18
    iget-object v3, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzp:Lcom/google/android/libraries/places/widget/model/AttributionPosition;

    .line 20
    sget-object v4, Lcom/google/android/libraries/places/widget/model/AttributionPosition;->TOP:Lcom/google/android/libraries/places/widget/model/AttributionPosition;

    .line 22
    if-ne v3, v4, :cond_0

    .line 24
    move v3, v1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v3, v2

    .line 27
    :goto_0
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 30
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireView()Landroid/view/View;

    .line 33
    move-result-object v0

    .line 34
    sget v3, Lcom/google/android/libraries/places/R$id;->place_search_attribution_container_bottom:I

    .line 36
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Landroid/widget/LinearLayout;

    .line 42
    if-eqz v0, :cond_3

    .line 44
    iget-object v3, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzp:Lcom/google/android/libraries/places/widget/model/AttributionPosition;

    .line 46
    sget-object v4, Lcom/google/android/libraries/places/widget/model/AttributionPosition;->BOTTOM:Lcom/google/android/libraries/places/widget/model/AttributionPosition;

    .line 48
    if-ne v3, v4, :cond_2

    .line 50
    move v3, v1

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    move v3, v2

    .line 53
    :goto_1
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 56
    :cond_3
    if-eqz p1, :cond_8

    .line 58
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 61
    move-result p1

    .line 62
    if-nez p1, :cond_4

    .line 64
    goto :goto_4

    .line 65
    :cond_4
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireView()Landroid/view/View;

    .line 68
    move-result-object p1

    .line 69
    sget v0, Lcom/google/android/libraries/places/R$id;->place_search_horizontal_top_gap:I

    .line 71
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 74
    move-result-object p1

    .line 75
    if-eqz p1, :cond_6

    .line 77
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzp:Lcom/google/android/libraries/places/widget/model/AttributionPosition;

    .line 79
    sget-object v3, Lcom/google/android/libraries/places/widget/model/AttributionPosition;->BOTTOM:Lcom/google/android/libraries/places/widget/model/AttributionPosition;

    .line 81
    if-ne v0, v3, :cond_5

    .line 83
    move v0, v1

    .line 84
    goto :goto_2

    .line 85
    :cond_5
    move v0, v2

    .line 86
    :goto_2
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 89
    :cond_6
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireView()Landroid/view/View;

    .line 92
    move-result-object p1

    .line 93
    sget v0, Lcom/google/android/libraries/places/R$id;->place_search_horizontal_bottom_gap:I

    .line 95
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 98
    move-result-object p1

    .line 99
    if-eqz p1, :cond_a

    .line 101
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzp:Lcom/google/android/libraries/places/widget/model/AttributionPosition;

    .line 103
    sget-object v3, Lcom/google/android/libraries/places/widget/model/AttributionPosition;->TOP:Lcom/google/android/libraries/places/widget/model/AttributionPosition;

    .line 105
    if-ne v0, v3, :cond_7

    .line 107
    move v0, v1

    .line 108
    goto :goto_3

    .line 109
    :cond_7
    move v0, v2

    .line 110
    :goto_3
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 113
    goto :goto_5

    .line 114
    :cond_8
    :goto_4
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireView()Landroid/view/View;

    .line 117
    move-result-object p1

    .line 118
    sget v0, Lcom/google/android/libraries/places/R$id;->place_search_horizontal_top_gap:I

    .line 120
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 123
    move-result-object p1

    .line 124
    if-eqz p1, :cond_9

    .line 126
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 129
    :cond_9
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireView()Landroid/view/View;

    .line 132
    move-result-object p1

    .line 133
    sget v0, Lcom/google/android/libraries/places/R$id;->place_search_horizontal_bottom_gap:I

    .line 135
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 138
    move-result-object p1

    .line 139
    if-eqz p1, :cond_a

    .line 141
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 144
    :cond_a
    :goto_5
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireView()Landroid/view/View;

    .line 147
    move-result-object p1

    .line 148
    sget v0, Lcom/google/android/libraries/places/R$id;->place_search_text_top:I

    .line 150
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 153
    move-result-object p1

    .line 154
    check-cast p1, Landroid/widget/TextView;

    .line 156
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireView()Landroid/view/View;

    .line 159
    move-result-object v0

    .line 160
    sget v3, Lcom/google/android/libraries/places/R$id;->place_search_text_bottom:I

    .line 162
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 165
    move-result-object v0

    .line 166
    check-cast v0, Landroid/widget/TextView;

    .line 168
    const/4 v3, 0x0

    .line 169
    if-nez p2, :cond_c

    .line 171
    if-eqz p1, :cond_b

    .line 173
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 176
    :cond_b
    if-eqz v0, :cond_12

    .line 178
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 181
    goto :goto_8

    .line 182
    :cond_c
    iget-object v4, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzp:Lcom/google/android/libraries/places/widget/model/AttributionPosition;

    .line 184
    sget-object v5, Lcom/google/android/libraries/places/widget/model/AttributionPosition;->TOP:Lcom/google/android/libraries/places/widget/model/AttributionPosition;

    .line 186
    if-ne v4, v5, :cond_f

    .line 188
    if-eqz p1, :cond_d

    .line 190
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 193
    goto :goto_6

    .line 194
    :cond_d
    move-object p1, v3

    .line 195
    :goto_6
    if-eqz p1, :cond_e

    .line 197
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 200
    :cond_e
    if-eqz v0, :cond_12

    .line 202
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 205
    goto :goto_8

    .line 206
    :cond_f
    if-eqz v0, :cond_10

    .line 208
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 211
    goto :goto_7

    .line 212
    :cond_10
    move-object v0, v3

    .line 213
    :goto_7
    if-eqz v0, :cond_11

    .line 215
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 218
    :cond_11
    if-eqz p1, :cond_12

    .line 220
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 223
    :cond_12
    :goto_8
    sget-object p1, Lcom/google/android/libraries/places/internal/zzop;->zza:Lcom/google/android/libraries/places/internal/zzop;

    .line 225
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 228
    move-result-object p1

    .line 229
    const-string p2, "requireContext(...)"

    .line 231
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 234
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzl()I

    .line 237
    move-result p2

    .line 238
    invoke-static {p1, p2}, Lcom/google/android/libraries/places/internal/zzoo;->zza(Landroid/content/Context;I)I

    .line 241
    move-result p1

    .line 242
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireView()Landroid/view/View;

    .line 245
    move-result-object p2

    .line 246
    sget v0, Lcom/google/android/libraries/places/R$id;->place_search_attribution_container_top:I

    .line 248
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 251
    move-result-object p2

    .line 252
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireView()Landroid/view/View;

    .line 255
    move-result-object v0

    .line 256
    sget v1, Lcom/google/android/libraries/places/R$id;->place_search_attribution_container_bottom:I

    .line 258
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 261
    move-result-object v0

    .line 262
    if-eqz p2, :cond_13

    .line 264
    sget v1, Lcom/google/android/libraries/places/R$id;->place_search_google_maps_attribution_image:I

    .line 266
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 269
    move-result-object v1

    .line 270
    check-cast v1, Landroid/widget/ImageView;

    .line 272
    goto :goto_9

    .line 273
    :cond_13
    move-object v1, v3

    .line 274
    :goto_9
    if-eqz v1, :cond_14

    .line 276
    invoke-virtual {v1, p1}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 279
    :cond_14
    if-eqz v0, :cond_15

    .line 281
    sget v1, Lcom/google/android/libraries/places/R$id;->place_search_google_maps_attribution_image:I

    .line 283
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 286
    move-result-object v1

    .line 287
    check-cast v1, Landroid/widget/ImageView;

    .line 289
    goto :goto_a

    .line 290
    :cond_15
    move-object v1, v3

    .line 291
    :goto_a
    if-eqz v1, :cond_16

    .line 293
    invoke-virtual {v1, p1}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 296
    :cond_16
    if-eqz p2, :cond_17

    .line 298
    sget v1, Lcom/google/android/libraries/places/R$id;->place_search_disclosure_icon_image:I

    .line 300
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 303
    move-result-object v1

    .line 304
    check-cast v1, Landroid/widget/ImageView;

    .line 306
    goto :goto_b

    .line 307
    :cond_17
    move-object v1, v3

    .line 308
    :goto_b
    if-eqz v1, :cond_18

    .line 310
    invoke-virtual {v1, p1}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 313
    :cond_18
    if-eqz v0, :cond_19

    .line 315
    sget v1, Lcom/google/android/libraries/places/R$id;->place_search_disclosure_icon_image:I

    .line 317
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 320
    move-result-object v1

    .line 321
    check-cast v1, Landroid/widget/ImageView;

    .line 323
    goto :goto_c

    .line 324
    :cond_19
    move-object v1, v3

    .line 325
    :goto_c
    if-eqz v1, :cond_1a

    .line 327
    invoke-virtual {v1, p1}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 330
    :cond_1a
    if-eqz p2, :cond_1b

    .line 332
    sget p1, Lcom/google/android/libraries/places/R$id;->place_search_disclosure_icon:I

    .line 334
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 337
    move-result-object p1

    .line 338
    goto :goto_d

    .line 339
    :cond_1b
    move-object p1, v3

    .line 340
    :goto_d
    if-eqz v0, :cond_1c

    .line 342
    sget p2, Lcom/google/android/libraries/places/R$id;->place_search_disclosure_icon:I

    .line 344
    invoke-virtual {v0, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 347
    move-result-object v3

    .line 348
    :cond_1c
    if-eqz p1, :cond_1d

    .line 350
    new-instance p2, Lcom/google/android/libraries/places/widget/zzap;

    .line 352
    invoke-direct {p2, p0}, Lcom/google/android/libraries/places/widget/zzap;-><init>(Lcom/google/android/libraries/places/widget/PlaceSearchFragment;)V

    .line 355
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 358
    :cond_1d
    if-eqz p1, :cond_1e

    .line 360
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzol;->zzb(Landroid/view/View;)V

    .line 363
    :cond_1e
    if-eqz v3, :cond_1f

    .line 365
    new-instance p1, Lcom/google/android/libraries/places/widget/zzaq;

    .line 367
    invoke-direct {p1, p0}, Lcom/google/android/libraries/places/widget/zzaq;-><init>(Lcom/google/android/libraries/places/widget/PlaceSearchFragment;)V

    .line 370
    invoke-virtual {v3, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 373
    :cond_1f
    if-eqz v3, :cond_20

    .line 375
    invoke-static {v3}, Lcom/google/android/libraries/places/internal/zzol;->zzb(Landroid/view/View;)V

    .line 378
    :cond_20
    return-void
.end method

.method private final zzq()Ljava/util/List;
    .locals 5

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;-><init>()V

    .line 6
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzl:Ljava/util/List;

    .line 8
    const/4 v2, 0x0

    .line 9
    const-string v3, "content"

    .line 11
    if-eqz v1, :cond_d

    .line 13
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;->MEDIA:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 15
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 21
    invoke-virtual {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zza()V

    .line 24
    :cond_0
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzl:Ljava/util/List;

    .line 26
    if-eqz v1, :cond_c

    .line 28
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;->ADDRESS:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 30
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_1

    .line 36
    invoke-virtual {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zzb()V

    .line 39
    :cond_1
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzl:Ljava/util/List;

    .line 41
    if-eqz v1, :cond_b

    .line 43
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;->RATING:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 45
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_2

    .line 51
    invoke-virtual {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zzc()V

    .line 54
    :cond_2
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzl:Ljava/util/List;

    .line 56
    if-eqz v1, :cond_a

    .line 58
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;->PRICE:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 60
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_3

    .line 66
    invoke-virtual {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zzd()V

    .line 69
    :cond_3
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzl:Ljava/util/List;

    .line 71
    if-eqz v1, :cond_9

    .line 73
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;->TYPE:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 75
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_4

    .line 81
    invoke-virtual {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zze()V

    .line 84
    :cond_4
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzl:Ljava/util/List;

    .line 86
    if-eqz v1, :cond_8

    .line 88
    sget-object v4, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;->ACCESSIBLE_ENTRANCE_ICON:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 90
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_5

    .line 96
    invoke-virtual {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zzf()V

    .line 99
    :cond_5
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzl:Ljava/util/List;

    .line 101
    if-eqz v1, :cond_7

    .line 103
    sget-object v2, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;->OPEN_NOW_STATUS:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 105
    invoke-interface {v1, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 108
    move-result v1

    .line 109
    if-eqz v1, :cond_6

    .line 111
    invoke-virtual {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zzg()V

    .line 114
    :cond_6
    invoke-virtual {v0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzbk;->zzq()Ljava/util/List;

    .line 117
    move-result-object v0

    .line 118
    return-object v0

    .line 119
    :cond_7
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 122
    throw v2

    .line 123
    :cond_8
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 126
    throw v2

    .line 127
    :cond_9
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 130
    throw v2

    .line 131
    :cond_a
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 134
    throw v2

    .line 135
    :cond_b
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 138
    throw v2

    .line 139
    :cond_c
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 142
    throw v2

    .line 143
    :cond_d
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 146
    throw v2
.end method

.method private static final zzr(Lcom/google/android/libraries/places/api/model/Place;)Lcom/google/android/libraries/places/api/model/Place;
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/google/android/libraries/places/api/model/Place;->builder()Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Place;->getId()Ljava/lang/String;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setId(Ljava/lang/String;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 12
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Place;->getLocation()Lcom/google/android/gms/maps/model/LatLng;

    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setLocation(Lcom/google/android/gms/maps/model/LatLng;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 19
    invoke-virtual {p0}, Lcom/google/android/libraries/places/api/model/Place;->getViewport()Lcom/google/android/gms/maps/model/LatLngBounds;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {v0, p0}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setViewport(Lcom/google/android/gms/maps/model/LatLngBounds;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 26
    invoke-virtual {v0}, Lcom/google/android/libraries/places/api/model/Place$Builder;->build()Lcom/google/android/libraries/places/api/model/Place;

    .line 29
    move-result-object p0

    .line 30
    const-string v0, "build(...)"

    .line 32
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    return-object p0
.end method


# virtual methods
.method public final configureFromSearchByTextRequest(Lcom/google/android/libraries/places/api/net/SearchByTextRequest;)V
    .locals 3
    .param p1    # Lcom/google/android/libraries/places/api/net/SearchByTextRequest;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "request"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzn()V

    .line 9
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzb:Lcom/google/android/libraries/places/internal/zzqn;

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 14
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzq()Ljava/util/List;

    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v0, p1, v2}, Lcom/google/android/libraries/places/internal/zzqn;->zzf(Lcom/google/android/libraries/places/api/net/SearchByTextRequest;Ljava/util/List;)V

    .line 21
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzg:Lcom/google/android/libraries/places/internal/zzps;

    .line 23
    if-eqz p1, :cond_0

    .line 25
    sget-object v0, Lcom/google/android/libraries/places/internal/zzanc;->zzb:Lcom/google/android/libraries/places/internal/zzanc;

    .line 27
    invoke-virtual {p1, v0}, Lcom/google/android/libraries/places/internal/zzps;->zzb(Lcom/google/android/libraries/places/internal/zzanc;)V

    .line 30
    return-void

    .line 31
    :cond_0
    const-string p1, "analyticsReporter"

    .line 33
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 36
    throw v1

    .line 37
    :cond_1
    const-string p1, "viewModel"

    .line 39
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 42
    throw v1
.end method

.method public final configureFromSearchNearbyRequest(Lcom/google/android/libraries/places/api/net/SearchNearbyRequest;)V
    .locals 3
    .param p1    # Lcom/google/android/libraries/places/api/net/SearchNearbyRequest;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "request"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzn()V

    .line 9
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzb:Lcom/google/android/libraries/places/internal/zzqn;

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 14
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzq()Ljava/util/List;

    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v0, p1, v2}, Lcom/google/android/libraries/places/internal/zzqn;->zzg(Lcom/google/android/libraries/places/api/net/SearchNearbyRequest;Ljava/util/List;)V

    .line 21
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzg:Lcom/google/android/libraries/places/internal/zzps;

    .line 23
    if-eqz p1, :cond_0

    .line 25
    sget-object v0, Lcom/google/android/libraries/places/internal/zzanc;->zzc:Lcom/google/android/libraries/places/internal/zzanc;

    .line 27
    invoke-virtual {p1, v0}, Lcom/google/android/libraries/places/internal/zzps;->zzb(Lcom/google/android/libraries/places/internal/zzanc;)V

    .line 30
    return-void

    .line 31
    :cond_0
    const-string p1, "analyticsReporter"

    .line 33
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 36
    throw v1

    .line 37
    :cond_1
    const-string p1, "viewModel"

    .line 39
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 42
    throw v1
.end method

.method public final getPreferTruncation()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzo:Z

    .line 3
    return v0
.end method

.method public final getSelectable()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzn:Z

    .line 3
    return v0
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
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzqb;->zza(Landroid/app/Application;)Landroidx/lifecycle/k2$c;

    .line 22
    move-result-object v0

    .line 23
    invoke-direct {p1, p0, v0}, Landroidx/lifecycle/k2;-><init>(Landroidx/lifecycle/o2;Landroidx/lifecycle/k2$c;)V

    .line 26
    const-class v0, Lcom/google/android/libraries/places/internal/zzqn;

    .line 28
    invoke-virtual {p1, v0}, Landroidx/lifecycle/k2;->c(Ljava/lang/Class;)Landroidx/lifecycle/g2;

    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lcom/google/android/libraries/places/internal/zzqn;

    .line 34
    iput-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzb:Lcom/google/android/libraries/places/internal/zzqn;

    .line 36
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 4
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
    const-string v1, "arg-orientation"

    .line 17
    const-class v2, Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 19
    invoke-static {p3, v1, v2}, Lcom/google/android/libraries/places/internal/zzoq;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Landroid/os/Parcelable;

    .line 22
    move-result-object p3

    .line 23
    check-cast p3, Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 25
    iput-object p3, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzk:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 27
    if-eqz p3, :cond_1

    .line 29
    sget-object v1, Lcom/google/android/libraries/places/widget/model/Orientation;->VERTICAL:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 31
    if-ne p3, v1, :cond_0

    .line 33
    sget p3, Lcom/google/android/libraries/places/R$layout;->place_search_vertical_fragment:I

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    sget p3, Lcom/google/android/libraries/places/R$layout;->place_search_horizontal_fragment:I

    .line 38
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireArguments()Landroid/os/Bundle;

    .line 41
    move-result-object v1

    .line 42
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    const-string v0, "arg-content"

    .line 47
    const-class v2, Lcom/google/android/libraries/places/widget/zzal;

    .line 49
    invoke-static {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzoq;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Landroid/os/Parcelable;

    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Lcom/google/android/libraries/places/widget/zzal;

    .line 55
    invoke-virtual {v0}, Lcom/google/android/libraries/places/widget/zzal;->zza()Ljava/util/List;

    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzl:Ljava/util/List;

    .line 61
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireArguments()Landroid/os/Bundle;

    .line 64
    move-result-object v0

    .line 65
    const-string v1, "arg-theme-res-id"

    .line 67
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 70
    move-result v0

    .line 71
    iget-object v1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzm:Lkotlin/properties/ReadWriteProperty;

    .line 73
    sget-object v2, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zza:[Lkotlin/reflect/KProperty;

    .line 75
    const/4 v3, 0x0

    .line 76
    aget-object v2, v2, v3

    .line 78
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 81
    move-result-object v0

    .line 82
    invoke-interface {v1, p0, v2, v0}, Lkotlin/properties/ReadWriteProperty;->b(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V

    .line 85
    new-instance v0, Landroid/view/ContextThemeWrapper;

    .line 87
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 90
    move-result-object v1

    .line 91
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzl()I

    .line 94
    move-result v2

    .line 95
    invoke-direct {v0, v1, v2}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 98
    invoke-virtual {p1, v0}, Landroid/view/LayoutInflater;->cloneInContext(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {p1, p3, p2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 105
    move-result-object p1

    .line 106
    const-string p2, "inflate(...)"

    .line 108
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    return-object p1

    .line 112
    :cond_1
    const-string p1, "orientation"

    .line 114
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 117
    const/4 p1, 0x0

    .line 118
    throw p1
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
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzq:Lcom/google/android/libraries/places/widget/model/MediaSize;

    .line 11
    const-string v1, "arg-media-size"

    .line 13
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 16
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzp:Lcom/google/android/libraries/places/widget/model/AttributionPosition;

    .line 18
    const-string v1, "arg-attribution-position"

    .line 20
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 23
    const-string v0, "arg-selectable"

    .line 25
    iget-boolean v1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzn:Z

    .line 27
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 30
    const-string v0, "arg-prefer-truncation"

    .line 32
    iget-boolean v1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzo:Z

    .line 34
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 37
    const-string v0, "arg-show-legal-disclosures"

    .line 39
    iget-boolean v1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzj:Z

    .line 41
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 44
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzc:Landroidx/recyclerview/widget/RecyclerView;

    .line 46
    const/4 v1, 0x0

    .line 47
    if-eqz v0, :cond_2

    .line 49
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->M0()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 52
    move-result-object v0

    .line 53
    if-eqz v0, :cond_0

    .line 55
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->y1()Landroid/os/Parcelable;

    .line 58
    move-result-object v1

    .line 59
    :cond_0
    if-eqz v1, :cond_1

    .line 61
    const-string v0, "arg-scroll-state"

    .line 63
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 66
    :cond_1
    return-void

    .line 67
    :cond_2
    const-string p1, "recyclerView"

    .line 69
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 72
    throw v1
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
    if-eqz p2, :cond_1

    .line 11
    const-string v0, "arg-prefer-truncation"

    .line 13
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 16
    move-result v0

    .line 17
    iput-boolean v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzo:Z

    .line 19
    const-string v0, "arg-selectable"

    .line 21
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 24
    move-result v0

    .line 25
    iput-boolean v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzn:Z

    .line 27
    const-string v0, "arg-media-size"

    .line 29
    const-class v1, Lcom/google/android/libraries/places/widget/model/MediaSize;

    .line 31
    invoke-static {p2, v0, v1}, Lcom/google/android/libraries/places/internal/zzoq;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Landroid/os/Parcelable;

    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lcom/google/android/libraries/places/widget/model/MediaSize;

    .line 37
    iput-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzq:Lcom/google/android/libraries/places/widget/model/MediaSize;

    .line 39
    const-string v0, "arg-attribution-position"

    .line 41
    const-class v1, Lcom/google/android/libraries/places/widget/model/AttributionPosition;

    .line 43
    invoke-static {p2, v0, v1}, Lcom/google/android/libraries/places/internal/zzoq;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Landroid/os/Parcelable;

    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Lcom/google/android/libraries/places/widget/model/AttributionPosition;

    .line 49
    iput-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzp:Lcom/google/android/libraries/places/widget/model/AttributionPosition;

    .line 51
    const-string v0, "arg-scroll-state"

    .line 53
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_0

    .line 59
    const-class v1, Landroid/os/Parcelable;

    .line 61
    invoke-static {p2, v0, v1}, Lcom/google/android/libraries/places/internal/zzoq;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Landroid/os/Parcelable;

    .line 64
    move-result-object v0

    .line 65
    iput-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzi:Landroid/os/Parcelable;

    .line 67
    :cond_0
    const-string v0, "arg-show-legal-disclosures"

    .line 69
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 72
    move-result p2

    .line 73
    iput-boolean p2, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzj:Z

    .line 75
    if-eqz p2, :cond_1

    .line 77
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzm()V

    .line 80
    :cond_1
    sget p2, Lcom/google/android/libraries/places/R$id;->loading_indicator:I

    .line 82
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 85
    move-result-object p2

    .line 86
    check-cast p2, Landroid/widget/ProgressBar;

    .line 88
    iput-object p2, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzf:Landroid/widget/ProgressBar;

    .line 90
    sget p2, Lcom/google/android/libraries/places/R$id;->place_search_list_recycler_view:I

    .line 92
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 95
    move-result-object p1

    .line 96
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 98
    iput-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzc:Landroidx/recyclerview/widget/RecyclerView;

    .line 100
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzk:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 102
    const/4 p2, 0x0

    .line 103
    if-eqz p1, :cond_10

    .line 105
    sget-object v0, Lcom/google/android/libraries/places/widget/model/Orientation;->VERTICAL:Lcom/google/android/libraries/places/widget/model/Orientation;

    .line 107
    if-ne p1, v0, :cond_2

    .line 109
    sget-object p1, Lcom/google/android/libraries/places/internal/zzana;->zzb:Lcom/google/android/libraries/places/internal/zzana;

    .line 111
    :goto_0
    move-object v1, p1

    .line 112
    goto :goto_1

    .line 113
    :cond_2
    sget-object p1, Lcom/google/android/libraries/places/internal/zzana;->zzc:Lcom/google/android/libraries/places/internal/zzana;

    .line 115
    goto :goto_0

    .line 116
    :goto_1
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzl:Ljava/util/List;

    .line 118
    if-eqz p1, :cond_f

    .line 120
    check-cast p1, Ljava/lang/Iterable;

    .line 122
    new-instance v2, Ljava/util/ArrayList;

    .line 124
    const/16 v0, 0xa

    .line 126
    invoke-static {p1, v0}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 129
    move-result v0

    .line 130
    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 133
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 136
    move-result-object p1

    .line 137
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 140
    move-result v0

    .line 141
    if-eqz v0, :cond_3

    .line 143
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 146
    move-result-object v0

    .line 147
    check-cast v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 149
    sget-object v3, Lcom/google/android/libraries/places/widget/model/MediaSize;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 151
    sget-object v3, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;->MEDIA:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 153
    sget-object v3, Lcom/google/android/libraries/places/widget/model/AttributionPosition;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 155
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 158
    move-result v0

    .line 159
    packed-switch v0, :pswitch_data_0

    .line 162
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 164
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 167
    throw p1

    .line 168
    :pswitch_0
    sget-object v0, Lcom/google/android/libraries/places/internal/zzamx;->zzh:Lcom/google/android/libraries/places/internal/zzamx;

    .line 170
    goto :goto_3

    .line 171
    :pswitch_1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzamx;->zzg:Lcom/google/android/libraries/places/internal/zzamx;

    .line 173
    goto :goto_3

    .line 174
    :pswitch_2
    sget-object v0, Lcom/google/android/libraries/places/internal/zzamx;->zze:Lcom/google/android/libraries/places/internal/zzamx;

    .line 176
    goto :goto_3

    .line 177
    :pswitch_3
    sget-object v0, Lcom/google/android/libraries/places/internal/zzamx;->zzf:Lcom/google/android/libraries/places/internal/zzamx;

    .line 179
    goto :goto_3

    .line 180
    :pswitch_4
    sget-object v0, Lcom/google/android/libraries/places/internal/zzamx;->zzd:Lcom/google/android/libraries/places/internal/zzamx;

    .line 182
    goto :goto_3

    .line 183
    :pswitch_5
    sget-object v0, Lcom/google/android/libraries/places/internal/zzamx;->zzc:Lcom/google/android/libraries/places/internal/zzamx;

    .line 185
    goto :goto_3

    .line 186
    :pswitch_6
    sget-object v0, Lcom/google/android/libraries/places/internal/zzamx;->zzb:Lcom/google/android/libraries/places/internal/zzamx;

    .line 188
    :goto_3
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 191
    goto :goto_2

    .line 192
    :cond_3
    iget-boolean v3, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzn:Z

    .line 194
    iget-boolean v4, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzo:Z

    .line 196
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzq:Lcom/google/android/libraries/places/widget/model/MediaSize;

    .line 198
    sget-object v0, Lcom/google/android/libraries/places/widget/model/MediaSize;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 200
    sget-object v0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;->MEDIA:Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;

    .line 202
    sget-object v0, Lcom/google/android/libraries/places/widget/model/AttributionPosition;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 204
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 207
    move-result p1

    .line 208
    const/4 v0, 0x1

    .line 209
    if-eqz p1, :cond_6

    .line 211
    if-eq p1, v0, :cond_5

    .line 213
    const/4 v5, 0x2

    .line 214
    if-ne p1, v5, :cond_4

    .line 216
    sget-object p1, Lcom/google/android/libraries/places/internal/zzamv;->zzd:Lcom/google/android/libraries/places/internal/zzamv;

    .line 218
    :goto_4
    move-object v5, p1

    .line 219
    goto :goto_5

    .line 220
    :cond_4
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 222
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 225
    throw p1

    .line 226
    :cond_5
    sget-object p1, Lcom/google/android/libraries/places/internal/zzamv;->zzc:Lcom/google/android/libraries/places/internal/zzamv;

    .line 228
    goto :goto_4

    .line 229
    :cond_6
    sget-object p1, Lcom/google/android/libraries/places/internal/zzamv;->zzb:Lcom/google/android/libraries/places/internal/zzamv;

    .line 231
    goto :goto_4

    .line 232
    :goto_5
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzp:Lcom/google/android/libraries/places/widget/model/AttributionPosition;

    .line 234
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 237
    move-result p1

    .line 238
    if-eqz p1, :cond_8

    .line 240
    if-ne p1, v0, :cond_7

    .line 242
    sget-object p1, Lcom/google/android/libraries/places/internal/zzanf;->zzc:Lcom/google/android/libraries/places/internal/zzanf;

    .line 244
    :goto_6
    move-object v6, p1

    .line 245
    goto :goto_7

    .line 246
    :cond_7
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 248
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 251
    throw p1

    .line 252
    :cond_8
    sget-object p1, Lcom/google/android/libraries/places/internal/zzanf;->zzb:Lcom/google/android/libraries/places/internal/zzanf;

    .line 254
    goto :goto_6

    .line 255
    :goto_7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 258
    move-result-object v7

    .line 259
    const-string p1, "requireContext(...)"

    .line 261
    invoke-static {v7, p1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 264
    invoke-direct {p0}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzl()I

    .line 267
    move-result v8

    .line 268
    new-instance v0, Lcom/google/android/libraries/places/internal/zzps;

    .line 270
    invoke-direct/range {v0 .. v8}, Lcom/google/android/libraries/places/internal/zzps;-><init>(Lcom/google/android/libraries/places/internal/zzana;Ljava/util/List;ZZLcom/google/android/libraries/places/internal/zzamv;Lcom/google/android/libraries/places/internal/zzanf;Landroid/content/Context;I)V

    .line 273
    iput-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzg:Lcom/google/android/libraries/places/internal/zzps;

    .line 275
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzb:Lcom/google/android/libraries/places/internal/zzqn;

    .line 277
    const-string v1, "viewModel"

    .line 279
    if-eqz p1, :cond_e

    .line 281
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzqn;->zze()Lcom/google/android/libraries/places/internal/zzpp;

    .line 284
    move-result-object p1

    .line 285
    if-eqz p1, :cond_9

    .line 287
    invoke-interface {p1}, Lcom/google/android/libraries/places/internal/zzpp;->zzd()Lcom/google/android/libraries/places/internal/zzpq;

    .line 290
    move-result-object p1

    .line 291
    goto :goto_8

    .line 292
    :cond_9
    move-object p1, p2

    .line 293
    :goto_8
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/internal/zzps;->zza(Lcom/google/android/libraries/places/internal/zzpq;)V

    .line 296
    const-string p1, ""

    .line 298
    invoke-direct {p0, p2, p1}, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzp(Ljava/util/List;Ljava/lang/String;)V

    .line 301
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzb:Lcom/google/android/libraries/places/internal/zzqn;

    .line 303
    if-eqz p1, :cond_d

    .line 305
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzqn;->zza()Landroidx/lifecycle/v0;

    .line 308
    move-result-object p1

    .line 309
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/o0;

    .line 312
    move-result-object v0

    .line 313
    new-instance v2, Lcom/google/android/libraries/places/widget/zzat;

    .line 315
    invoke-direct {v2, p0}, Lcom/google/android/libraries/places/widget/zzat;-><init>(Lcom/google/android/libraries/places/widget/PlaceSearchFragment;)V

    .line 318
    new-instance v3, Lcom/google/android/libraries/places/widget/zzau;

    .line 320
    invoke-direct {v3, v2}, Lcom/google/android/libraries/places/widget/zzau;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 323
    invoke-virtual {p1, v0, v3}, Landroidx/lifecycle/v0;->k(Landroidx/lifecycle/o0;Landroidx/lifecycle/c1;)V

    .line 326
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzb:Lcom/google/android/libraries/places/internal/zzqn;

    .line 328
    if-eqz p1, :cond_c

    .line 330
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzqn;->zzc()Landroidx/lifecycle/v0;

    .line 333
    move-result-object p1

    .line 334
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/o0;

    .line 337
    move-result-object v0

    .line 338
    new-instance v2, Lcom/google/android/libraries/places/widget/zzam;

    .line 340
    invoke-direct {v2, p0}, Lcom/google/android/libraries/places/widget/zzam;-><init>(Lcom/google/android/libraries/places/widget/PlaceSearchFragment;)V

    .line 343
    new-instance v3, Lcom/google/android/libraries/places/widget/zzau;

    .line 345
    invoke-direct {v3, v2}, Lcom/google/android/libraries/places/widget/zzau;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 348
    invoke-virtual {p1, v0, v3}, Landroidx/lifecycle/v0;->k(Landroidx/lifecycle/o0;Landroidx/lifecycle/c1;)V

    .line 351
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzb:Lcom/google/android/libraries/places/internal/zzqn;

    .line 353
    if-eqz p1, :cond_b

    .line 355
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzqn;->zzb()Landroidx/lifecycle/v0;

    .line 358
    move-result-object p1

    .line 359
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/o0;

    .line 362
    move-result-object v0

    .line 363
    new-instance v1, Lcom/google/android/libraries/places/widget/zzan;

    .line 365
    invoke-direct {v1, p0}, Lcom/google/android/libraries/places/widget/zzan;-><init>(Lcom/google/android/libraries/places/widget/PlaceSearchFragment;)V

    .line 368
    new-instance v2, Lcom/google/android/libraries/places/widget/zzau;

    .line 370
    invoke-direct {v2, v1}, Lcom/google/android/libraries/places/widget/zzau;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 373
    invoke-virtual {p1, v0, v2}, Landroidx/lifecycle/v0;->k(Landroidx/lifecycle/o0;Landroidx/lifecycle/c1;)V

    .line 376
    iget-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzg:Lcom/google/android/libraries/places/internal/zzps;

    .line 378
    if-eqz p1, :cond_a

    .line 380
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzps;->zzc()V

    .line 383
    return-void

    .line 384
    :cond_a
    const-string p1, "analyticsReporter"

    .line 386
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 389
    throw p2

    .line 390
    :cond_b
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 393
    throw p2

    .line 394
    :cond_c
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 397
    throw p2

    .line 398
    :cond_d
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 401
    throw p2

    .line 402
    :cond_e
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 405
    throw p2

    .line 406
    :cond_f
    const-string p1, "content"

    .line 408
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 411
    throw p2

    .line 412
    :cond_10
    const-string p1, "orientation"

    .line 414
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 417
    throw p2

    .line 159
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final registerListener(Lcom/google/android/libraries/places/widget/PlaceSearchFragmentListener;)V
    .locals 1
    .param p1    # Lcom/google/android/libraries/places/widget/PlaceSearchFragmentListener;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "listener"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzh:Lcom/google/android/libraries/places/widget/PlaceSearchFragmentListener;

    .line 8
    return-void
.end method

.method public final setAttributionPosition(Lcom/google/android/libraries/places/widget/model/AttributionPosition;)V
    .locals 1
    .param p1    # Lcom/google/android/libraries/places/widget/model/AttributionPosition;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzp:Lcom/google/android/libraries/places/widget/model/AttributionPosition;

    .line 8
    return-void
.end method

.method public final setMediaSize(Lcom/google/android/libraries/places/widget/model/MediaSize;)V
    .locals 1
    .param p1    # Lcom/google/android/libraries/places/widget/model/MediaSize;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzq:Lcom/google/android/libraries/places/widget/model/MediaSize;

    .line 8
    return-void
.end method

.method public final setPreferTruncation(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzo:Z

    .line 3
    return-void
.end method

.method public final setSelectable(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzn:Z

    .line 3
    return-void
.end method

.method public final unregisterListener()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzh:Lcom/google/android/libraries/places/widget/PlaceSearchFragmentListener;

    .line 4
    return-void
.end method

.method public final zza()Lcom/google/android/libraries/places/widget/model/AttributionPosition;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/widget/PlaceSearchFragment;->zzp:Lcom/google/android/libraries/places/widget/model/AttributionPosition;

    .line 3
    return-object v0
.end method
