.class public final Lcom/google/android/libraries/places/internal/zzbrw;
.super Lcom/google/android/libraries/places/internal/zzbmr;
.source "com.google.android.libraries.places:places@@5.0.0"


# static fields
.field private static final zza:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/google/android/libraries/places/internal/zzbrw;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbkt;->zza(Ljava/lang/ClassLoader;)Z

    .line 10
    move-result v0

    .line 11
    sput-boolean v0, Lcom/google/android/libraries/places/internal/zzbrw;->zza:Z

    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzbmr;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final zza(Ljava/net/URI;Lcom/google/android/libraries/places/internal/zzbmj;)Lcom/google/android/libraries/places/internal/zzbmq;
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/net/URI;->getScheme()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "dns"

    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {p1}, Ljava/net/URI;->getPath()Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    const-string v1, "targetPath"

    .line 19
    invoke-static {v0, v1}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    const-string v1, "/"

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 27
    move-result v1

    .line 28
    const-string v2, "the path component (%s) of the target (%s) must start with \'/\'"

    .line 30
    invoke-static {v1, v2, v0, p1}, Lcom/google/common/base/j0;->y(ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 33
    const/4 v1, 0x1

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 37
    move-result-object v4

    .line 38
    new-instance v2, Lcom/google/android/libraries/places/internal/zzbrv;

    .line 40
    invoke-virtual {p1}, Ljava/net/URI;->getAuthority()Ljava/lang/String;

    .line 43
    move-result-object v3

    .line 44
    sget-object v6, Lcom/google/android/libraries/places/internal/zzbsq;->zzm:Lcom/google/android/libraries/places/internal/zzbzo;

    .line 46
    invoke-static {}, Lcom/google/common/base/q0;->e()Lcom/google/common/base/q0;

    .line 49
    move-result-object v7

    .line 50
    sget-boolean v8, Lcom/google/android/libraries/places/internal/zzbrw;->zza:Z

    .line 52
    move-object v5, p2

    .line 53
    invoke-direct/range {v2 .. v8}, Lcom/google/android/libraries/places/internal/zzbrv;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/google/android/libraries/places/internal/zzbmj;Lcom/google/android/libraries/places/internal/zzbzo;Lcom/google/common/base/q0;Z)V

    .line 56
    return-object v2

    .line 57
    :cond_0
    const/4 p1, 0x0

    .line 58
    return-object p1
.end method

.method public final zzb()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "dns"

    .line 3
    return-object v0
.end method

.method protected final zzc()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final zzd()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x5

    .line 2
    return v0
.end method

.method public final zze()Ljava/util/Collection;
    .locals 1

    .prologue
    .line 1
    const-class v0, Ljava/net/InetSocketAddress;

    .line 3
    invoke-static {v0}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
