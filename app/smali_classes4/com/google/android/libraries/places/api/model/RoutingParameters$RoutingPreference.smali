.class public final enum Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;
.super Ljava/lang/Enum;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Landroid/os/Parcelable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/libraries/places/api/model/RoutingParameters;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "RoutingPreference"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;",
        ">;",
        "Landroid/os/Parcelable;"
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;",
            ">;"
        }
    .end annotation
.end field

.field public static final enum ROUTING_PREFERENCE_UNSPECIFIED:Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field public static final enum TRAFFIC_AWARE:Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field public static final enum TRAFFIC_AWARE_OPTIMAL:Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field public static final enum TRAFFIC_UNAWARE:Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field private static final synthetic zza:[Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;

    .line 3
    const-string v1, "ROUTING_PREFERENCE_UNSPECIFIED"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;->ROUTING_PREFERENCE_UNSPECIFIED:Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;

    .line 11
    new-instance v1, Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;

    .line 13
    const-string v2, "TRAFFIC_UNAWARE"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v1, Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;->TRAFFIC_UNAWARE:Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;

    .line 21
    new-instance v2, Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;

    .line 23
    const-string v3, "TRAFFIC_AWARE"

    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v2, Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;->TRAFFIC_AWARE:Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;

    .line 31
    new-instance v3, Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;

    .line 33
    const-string v4, "TRAFFIC_AWARE_OPTIMAL"

    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v3, Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;->TRAFFIC_AWARE_OPTIMAL:Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;

    .line 41
    filled-new-array {v0, v1, v2, v3}, [Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;

    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;->zza:[Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;

    .line 47
    new-instance v0, Lcom/google/android/libraries/places/api/model/zzgc;

    .line 49
    invoke-direct {v0}, Lcom/google/android/libraries/places/api/model/zzgc;-><init>()V

    .line 52
    sput-object v0, Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 54
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;
    .locals 1
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation

    .prologue
    .line 1
    const-class v0, Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;
    .locals 1
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;->zza:[Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;

    .line 3
    invoke-virtual {v0}, [Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/android/libraries/places/api/model/RoutingParameters$RoutingPreference;

    .line 9
    return-object v0
.end method


# virtual methods
.method public describeContents()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 0
    .param p1    # Landroid/os/Parcel;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 8
    return-void
.end method
