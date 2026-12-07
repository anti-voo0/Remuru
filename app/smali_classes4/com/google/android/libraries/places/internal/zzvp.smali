.class public final Lcom/google/android/libraries/places/internal/zzvp;
.super Lcom/google/android/libraries/places/internal/zzvj;
.source "com.google.android.libraries.places:places@@5.0.0"


# static fields
.field private static final zza:Z

.field private static final zzb:Z

.field private static final zzc:Lcom/google/android/libraries/places/internal/zzvi;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzvp$zza;->zza()Z

    .line 4
    move-result v0

    .line 5
    sput-boolean v0, Lcom/google/android/libraries/places/internal/zzvp;->zza:Z

    .line 7
    sget-object v0, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eqz v0, :cond_1

    .line 12
    const-string v2, "robolectric"

    .line 14
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v1, 0x0

    .line 22
    :cond_1
    :goto_0
    sput-boolean v1, Lcom/google/android/libraries/places/internal/zzvp;->zzb:Z

    .line 24
    new-instance v0, Lcom/google/android/libraries/places/internal/zzvp$1;

    .line 26
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzvp$1;-><init>()V

    .line 29
    sput-object v0, Lcom/google/android/libraries/places/internal/zzvp;->zzc:Lcom/google/android/libraries/places/internal/zzvi;

    .line 31
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzvj;-><init>()V

    .line 4
    return-void
.end method

.method static zzp()Z
    .locals 3

    .prologue
    .line 1
    :try_start_0
    const-string v0, "dalvik.system.VMStack"

    .line 3
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getStackClass2"

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 13
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzvp;->zzq()Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    const-class v1, Lcom/google/android/libraries/places/internal/zzvp$zza;

    .line 19
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    return v0

    .line 28
    :catchall_0
    const/4 v0, 0x0

    .line 29
    return v0
.end method

.method static zzq()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    :try_start_0
    invoke-static {}, Ldalvik/system/VMStack;->getStackClass2()Ljava/lang/Class;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 8
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    return-object v0

    .line 10
    :catchall_0
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method

.method static zzr()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Ldalvik/system/VMStack;->getStackClass2()Ljava/lang/Class;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method static synthetic zzs()Z
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Lcom/google/android/libraries/places/internal/zzvp;->zza:Z

    .line 3
    return v0
.end method

.method static synthetic zzt()Z
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Lcom/google/android/libraries/places/internal/zzvp;->zzb:Z

    .line 3
    return v0
.end method


# virtual methods
.method protected zzc()Lcom/google/android/libraries/places/internal/zzvi;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzvp;->zzc:Lcom/google/android/libraries/places/internal/zzvi;

    .line 3
    return-object v0
.end method

.method protected zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzul;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzvu;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzul;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method protected zzg()Lcom/google/android/libraries/places/internal/zzvz;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzvv;->zza()Lcom/google/android/libraries/places/internal/zzvv;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method protected zzn()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "platform: Android"

    .line 3
    return-object v0
.end method
