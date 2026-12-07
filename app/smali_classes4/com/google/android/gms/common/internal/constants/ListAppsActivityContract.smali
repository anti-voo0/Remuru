.class public interface abstract Lcom/google/android/gms/common/internal/constants/ListAppsActivityContract;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-basement@@18.3.0"


# annotations
.annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
.end annotation


# static fields
.field public static final ACTION_APPS:Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
    .end annotation
.end field

.field public static final EXTRA_PRESELECTED_FILTER:Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
    .end annotation
.end field

.field public static final PRESELECTED_FILTER_FITNESS_APPS:I = 0x2
    .annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "com.google.android.gms.extras.PRESELECTED_FILTER"

    sput-object v0, Lcom/google/android/gms/common/internal/constants/ListAppsActivityContract;->EXTRA_PRESELECTED_FILTER:Ljava/lang/String;

    const-string v0, "com.google.android.gms.plus.action.MANAGE_APPS"

    sput-object v0, Lcom/google/android/gms/common/internal/constants/ListAppsActivityContract;->ACTION_APPS:Ljava/lang/String;

    return-void
.end method
