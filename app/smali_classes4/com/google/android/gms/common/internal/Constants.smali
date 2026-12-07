.class public final Lcom/google/android/gms/common/internal/Constants;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-basement@@18.3.0"


# annotations
.annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
.end annotation


# static fields
.field public static final ACTION_LOAD_IMAGE:Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
    .end annotation
.end field

.field public static final EXTRA_PRIORITY:Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
    .end annotation
.end field

.field public static final EXTRA_RESULT_RECEIVER:Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
    .end annotation
.end field

.field public static final EXTRA_URI:Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
    .end annotation
.end field

.field public static final KEY_GMS_ERROR_CODE:Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
    .end annotation
.end field

.field public static final KEY_NETWORK_TO_USE:Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "gms_error_code"

    sput-object v0, Lcom/google/android/gms/common/internal/Constants;->KEY_GMS_ERROR_CODE:Ljava/lang/String;

    const-string v0, "com.google.android.gms.common.images.LOAD_IMAGE"

    sput-object v0, Lcom/google/android/gms/common/internal/Constants;->ACTION_LOAD_IMAGE:Ljava/lang/String;

    const-string v0, "com.google.android.gms.extras.priority"

    sput-object v0, Lcom/google/android/gms/common/internal/Constants;->EXTRA_PRIORITY:Ljava/lang/String;

    const-string v0, "com.google.android.gms.extras.resultReceiver"

    sput-object v0, Lcom/google/android/gms/common/internal/Constants;->EXTRA_RESULT_RECEIVER:Ljava/lang/String;

    const-string v0, "networkToUse"

    sput-object v0, Lcom/google/android/gms/common/internal/Constants;->KEY_NETWORK_TO_USE:Ljava/lang/String;

    const-string v0, "com.google.android.gms.extras.uri"

    sput-object v0, Lcom/google/android/gms/common/internal/Constants;->EXTRA_URI:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method
