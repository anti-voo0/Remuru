.class public interface abstract annotation Lcom/google/android/gms/stats/CodePackage;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-stats@@17.0.1"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
.end annotation

.annotation build Lcom/google/android/gms/common/internal/ShowFirstParty;
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->SOURCE:Ljava/lang/annotation/RetentionPolicy;
.end annotation


# static fields
.field public static final COMMON:Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
    .end annotation
.end field

.field public static final DRIVE:Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
    .end annotation
.end field

.field public static final FITNESS:Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
    .end annotation
.end field

.field public static final GCM:Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
    .end annotation
.end field

.field public static final ICING:Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
    .end annotation
.end field

.field public static final LOCATION:Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
    .end annotation
.end field

.field public static final LOCATION_SHARING:Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
    .end annotation
.end field

.field public static final OTA:Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
    .end annotation
.end field

.field public static final REMINDERS:Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
    .end annotation
.end field

.field public static final SECURITY:Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "GCM"

    sput-object v0, Lcom/google/android/gms/stats/CodePackage;->GCM:Ljava/lang/String;

    const-string v0, "LOCATION"

    sput-object v0, Lcom/google/android/gms/stats/CodePackage;->LOCATION:Ljava/lang/String;

    const-string v0, "FITNESS"

    sput-object v0, Lcom/google/android/gms/stats/CodePackage;->FITNESS:Ljava/lang/String;

    const-string v0, "LOCATION_SHARING"

    sput-object v0, Lcom/google/android/gms/stats/CodePackage;->LOCATION_SHARING:Ljava/lang/String;

    const-string v0, "REMINDERS"

    sput-object v0, Lcom/google/android/gms/stats/CodePackage;->REMINDERS:Ljava/lang/String;

    const-string v0, "SECURITY"

    sput-object v0, Lcom/google/android/gms/stats/CodePackage;->SECURITY:Ljava/lang/String;

    const-string v0, "COMMON"

    sput-object v0, Lcom/google/android/gms/stats/CodePackage;->COMMON:Ljava/lang/String;

    const-string v0, "ICING"

    sput-object v0, Lcom/google/android/gms/stats/CodePackage;->ICING:Ljava/lang/String;

    const-string v0, "OTA"

    sput-object v0, Lcom/google/android/gms/stats/CodePackage;->OTA:Ljava/lang/String;

    const-string v0, "DRIVE"

    sput-object v0, Lcom/google/android/gms/stats/CodePackage;->DRIVE:Ljava/lang/String;

    return-void
.end method
