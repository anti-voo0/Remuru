.class public final Lcom/google/android/libraries/places/widget/PlaceAutocomplete;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/libraries/places/widget/PlaceAutocomplete$IntentBuilder;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u00c7\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0012\u0010\u0008\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J+\u0010\u000c\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u001b\u0008\u0002\u0010\u000f\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/google/android/libraries/places/widget/PlaceAutocomplete;",
        "",
        "<init>",
        "()V",
        "getPredictionFromIntent",
        "Lcom/google/android/libraries/places/api/model/AutocompletePrediction;",
        "intent",
        "Landroid/content/Intent;",
        "getSessionTokenFromIntent",
        "Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;",
        "getResultStatusFromIntent",
        "Lcom/google/android/gms/common/api/Status;",
        "createIntent",
        "context",
        "Landroid/content/Context;",
        "actions",
        "Lkotlin/Function1;",
        "Lcom/google/android/libraries/places/widget/PlaceAutocomplete$IntentBuilder;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "IntentBuilder",
        "java.com.google.android.libraries.places.widget_place_autocomplete_3p"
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
.field public static final INSTANCE:Lcom/google/android/libraries/places/widget/PlaceAutocomplete;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/widget/PlaceAutocomplete;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/widget/PlaceAutocomplete;-><init>()V

    .line 6
    sput-object v0, Lcom/google/android/libraries/places/widget/PlaceAutocomplete;->INSTANCE:Lcom/google/android/libraries/places/widget/PlaceAutocomplete;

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

.method public static synthetic createIntent$default(Lcom/google/android/libraries/places/widget/PlaceAutocomplete;Landroid/content/Context;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroid/content/Intent;
    .locals 0
    .param p0    # Lcom/google/android/libraries/places/widget/PlaceAutocomplete;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p4    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/google/android/libraries/places/widget/PlaceAutocomplete;->createIntent(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)Landroid/content/Intent;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final getPredictionFromIntent(Landroid/content/Intent;)Lcom/google/android/libraries/places/api/model/AutocompletePrediction;
    .locals 1
    .param p0    # Landroid/content/Intent;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/RecentlyNullable;
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .prologue
    .line 1
    const-string v0, "intent"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "places/selected_prediction"

    .line 8
    invoke-virtual {p0, v0}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lcom/google/android/libraries/places/api/model/AutocompletePrediction;

    .line 14
    return-object p0
.end method

.method public static final getResultStatusFromIntent(Landroid/content/Intent;)Lcom/google/android/gms/common/api/Status;
    .locals 1
    .param p0    # Landroid/content/Intent;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/RecentlyNullable;
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .prologue
    .line 1
    const-string v0, "intent"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {p0}, Lcom/google/android/libraries/places/internal/zznp;->zzc(Landroid/content/Intent;)Lcom/google/android/gms/common/api/Status;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final getSessionTokenFromIntent(Landroid/content/Intent;)Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;
    .locals 1
    .param p0    # Landroid/content/Intent;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/RecentlyNullable;
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .prologue
    .line 1
    const-string v0, "intent"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "places/session_token"

    .line 8
    invoke-virtual {p0, v0}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;

    .line 14
    return-object p0
.end method


# virtual methods
.method public final createIntent(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)Landroid/content/Intent;
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/google/android/libraries/places/widget/PlaceAutocomplete$IntentBuilder;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroid/content/Intent;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Lcom/google/android/libraries/places/widget/PlaceAutocomplete$IntentBuilder;

    .line 8
    invoke-direct {v0}, Lcom/google/android/libraries/places/widget/PlaceAutocomplete$IntentBuilder;-><init>()V

    .line 11
    if-eqz p2, :cond_0

    .line 13
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/widget/PlaceAutocomplete$IntentBuilder;->build(Landroid/content/Context;)Landroid/content/Intent;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
