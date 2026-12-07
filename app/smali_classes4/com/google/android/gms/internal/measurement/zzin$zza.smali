.class public Lcom/google/android/gms/internal/measurement/zzin$zza;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-measurement-impl@@22.1.0"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/gms/internal/measurement/zzin;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "zza"
.end annotation


# static fields
.field private static volatile zza:Lcom/google/common/base/e0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/base/e0<",
            "Lcom/google/android/gms/internal/measurement/zzil;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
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

.method public static zza(Landroid/content/Context;)Lcom/google/common/base/e0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lcom/google/common/base/e0<",
            "Lcom/google/android/gms/internal/measurement/zzil;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/zzin$zza;->zza:Lcom/google/common/base/e0;

    .line 3
    if-nez v0, :cond_4

    .line 5
    const-class v1, Lcom/google/android/gms/internal/measurement/zzin$zza;

    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    sget-object v0, Lcom/google/android/gms/internal/measurement/zzin$zza;->zza:Lcom/google/common/base/e0;

    .line 10
    if-nez v0, :cond_3

    .line 12
    new-instance v0, Lcom/google/android/gms/internal/measurement/zzin;

    .line 14
    invoke-direct {v0}, Lcom/google/android/gms/internal/measurement/zzin;-><init>()V

    .line 17
    sget-object v0, Landroid/os/Build;->TYPE:Ljava/lang/String;

    .line 19
    sget-object v2, Landroid/os/Build;->TAGS:Ljava/lang/String;

    .line 21
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/measurement/zzio;->zza(Ljava/lang/String;Ljava/lang/String;)Z

    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_0

    .line 27
    invoke-static {}, Lcom/google/common/base/e0;->a()Lcom/google/common/base/e0;

    .line 30
    move-result-object p0

    .line 31
    :goto_0
    move-object v0, p0

    .line 32
    goto :goto_2

    .line 33
    :catchall_0
    move-exception p0

    .line 34
    goto :goto_3

    .line 35
    :cond_0
    invoke-static {}, Lcom/google/android/gms/internal/measurement/zzia;->zza()Z

    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 41
    invoke-virtual {p0}, Landroid/content/Context;->isDeviceProtectedStorage()Z

    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_1

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    invoke-virtual {p0}, Landroid/content/Context;->createDeviceProtectedStorageContext()Landroid/content/Context;

    .line 51
    move-result-object p0

    .line 52
    :cond_2
    :goto_1
    invoke-static {p0}, Lcom/google/android/gms/internal/measurement/zzin;->zza(Landroid/content/Context;)Lcom/google/common/base/e0;

    .line 55
    move-result-object p0

    .line 56
    goto :goto_0

    .line 57
    :goto_2
    sput-object v0, Lcom/google/android/gms/internal/measurement/zzin$zza;->zza:Lcom/google/common/base/e0;

    .line 59
    :cond_3
    monitor-exit v1

    .line 60
    return-object v0

    .line 61
    :goto_3
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    throw p0

    .line 63
    :cond_4
    return-object v0
.end method
