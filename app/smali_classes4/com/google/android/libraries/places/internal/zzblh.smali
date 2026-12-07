.class public final Lcom/google/android/libraries/places/internal/zzblh;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# instance fields
.field private final zza:Ljava/util/List;

.field private final zzb:Lcom/google/android/libraries/places/internal/zzbik;

.field private final zzc:Ljava/lang/Object;
    .annotation runtime Ltb/h;
    .end annotation
.end field


# direct methods
.method synthetic constructor <init>(Ljava/util/List;Lcom/google/android/libraries/places/internal/zzbik;Ljava/lang/Object;[B)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance p4, Ljava/util/ArrayList;

    .line 6
    const-string v0, "addresses"

    .line 8
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    check-cast p1, Ljava/util/Collection;

    .line 13
    invoke-direct {p4, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 16
    invoke-static {p4}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzblh;->zza:Ljava/util/List;

    .line 22
    const-string p1, "attributes"

    .line 24
    invoke-static {p2, p1}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    iput-object p2, p0, Lcom/google/android/libraries/places/internal/zzblh;->zzb:Lcom/google/android/libraries/places/internal/zzbik;

    .line 29
    iput-object p3, p0, Lcom/google/android/libraries/places/internal/zzblh;->zzc:Ljava/lang/Object;

    .line 31
    return-void
.end method

.method public static zza()Lcom/google/android/libraries/places/internal/zzblg;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzblg;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzblg;-><init>()V

    .line 6
    return-object v0
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/android/libraries/places/internal/zzblh;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Lcom/google/android/libraries/places/internal/zzblh;

    .line 9
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzblh;->zza:Ljava/util/List;

    .line 11
    iget-object v2, p1, Lcom/google/android/libraries/places/internal/zzblh;->zza:Ljava/util/List;

    .line 13
    invoke-static {v0, v2}, Lcom/google/common/base/d0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 19
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzblh;->zzb:Lcom/google/android/libraries/places/internal/zzbik;

    .line 21
    iget-object v2, p1, Lcom/google/android/libraries/places/internal/zzblh;->zzb:Lcom/google/android/libraries/places/internal/zzbik;

    .line 23
    invoke-static {v0, v2}, Lcom/google/common/base/d0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 29
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzblh;->zzc:Ljava/lang/Object;

    .line 31
    iget-object p1, p1, Lcom/google/android/libraries/places/internal/zzblh;->zzc:Ljava/lang/Object;

    .line 33
    invoke-static {v0, p1}, Lcom/google/common/base/d0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_1

    .line 39
    const/4 p1, 0x1

    .line 40
    return p1

    .line 41
    :cond_1
    return v1
.end method

.method public final hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzblh;->zza:Ljava/util/List;

    .line 3
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzblh;->zzb:Lcom/google/android/libraries/places/internal/zzbik;

    .line 5
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzblh;->zzc:Ljava/lang/Object;

    .line 7
    filled-new-array {v0, v1, v2}, [Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/common/base/b0;->c(Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "addresses"

    .line 7
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzblh;->zza:Ljava/util/List;

    .line 9
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 12
    const-string v1, "attributes"

    .line 14
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzblh;->zzb:Lcom/google/android/libraries/places/internal/zzbik;

    .line 16
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 19
    const-string v1, "loadBalancingPolicyConfig"

    .line 21
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzblh;->zzc:Ljava/lang/Object;

    .line 23
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 26
    invoke-virtual {v0}, Lcom/google/common/base/b0$b;->toString()Ljava/lang/String;

    .line 29
    move-result-object v0

    .line 30
    return-object v0
.end method

.method public final zzb()Lcom/google/android/libraries/places/internal/zzblg;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzblg;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzblg;-><init>()V

    .line 6
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzblh;->zza:Ljava/util/List;

    .line 8
    invoke-virtual {v0, v1}, Lcom/google/android/libraries/places/internal/zzblg;->zza(Ljava/util/List;)Lcom/google/android/libraries/places/internal/zzblg;

    .line 11
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzblh;->zzb:Lcom/google/android/libraries/places/internal/zzbik;

    .line 13
    invoke-virtual {v0, v1}, Lcom/google/android/libraries/places/internal/zzblg;->zzb(Lcom/google/android/libraries/places/internal/zzbik;)Lcom/google/android/libraries/places/internal/zzblg;

    .line 16
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzblh;->zzc:Ljava/lang/Object;

    .line 18
    invoke-virtual {v0, v1}, Lcom/google/android/libraries/places/internal/zzblg;->zzc(Ljava/lang/Object;)Lcom/google/android/libraries/places/internal/zzblg;

    .line 21
    return-object v0
.end method

.method public final zzc()Ljava/util/List;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzblh;->zza:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final zzd()Lcom/google/android/libraries/places/internal/zzbik;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzblh;->zzb:Lcom/google/android/libraries/places/internal/zzbik;

    .line 3
    return-object v0
.end method

.method public final zze()Ljava/lang/Object;
    .locals 1
    .annotation runtime Ltb/h;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzblh;->zzc:Ljava/lang/Object;

    .line 3
    return-object v0
.end method
