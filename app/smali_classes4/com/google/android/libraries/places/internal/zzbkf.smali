.class public final Lcom/google/android/libraries/places/internal/zzbkf;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# instance fields
.field private zza:Ljava/lang/String;

.field private zzb:Lcom/google/android/libraries/places/internal/zzbkg;

.field private zzc:Ljava/lang/Long;

.field private zzd:Lcom/google/android/libraries/places/internal/zzbkv;


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbkf;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbkf;->zza:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public final zzb(J)Lcom/google/android/libraries/places/internal/zzbkf;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbkf;->zzc:Ljava/lang/Long;

    .line 7
    return-object p0
.end method

.method public final zzc(Lcom/google/android/libraries/places/internal/zzbkg;)Lcom/google/android/libraries/places/internal/zzbkf;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbkf;->zzb:Lcom/google/android/libraries/places/internal/zzbkg;

    .line 3
    return-object p0
.end method

.method public final zzd(Lcom/google/android/libraries/places/internal/zzbkv;)Lcom/google/android/libraries/places/internal/zzbkf;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbkf;->zzd:Lcom/google/android/libraries/places/internal/zzbkv;

    .line 3
    return-object p0
.end method

.method public final zze()Lcom/google/android/libraries/places/internal/zzbkh;
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbkf;->zza:Ljava/lang/String;

    .line 3
    const-string v1, "description"

    .line 5
    invoke-static {v0, v1}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbkf;->zzb:Lcom/google/android/libraries/places/internal/zzbkg;

    .line 10
    const-string v1, "severity"

    .line 12
    invoke-static {v0, v1}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbkf;->zzc:Ljava/lang/Long;

    .line 17
    const-string v1, "timestampNanos"

    .line 19
    invoke-static {v0, v1}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    new-instance v2, Lcom/google/android/libraries/places/internal/zzbkh;

    .line 24
    iget-object v3, p0, Lcom/google/android/libraries/places/internal/zzbkf;->zza:Ljava/lang/String;

    .line 26
    iget-object v4, p0, Lcom/google/android/libraries/places/internal/zzbkf;->zzb:Lcom/google/android/libraries/places/internal/zzbkg;

    .line 28
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbkf;->zzc:Ljava/lang/Long;

    .line 30
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 33
    move-result-wide v5

    .line 34
    iget-object v8, p0, Lcom/google/android/libraries/places/internal/zzbkf;->zzd:Lcom/google/android/libraries/places/internal/zzbkv;

    .line 36
    const/4 v9, 0x0

    .line 37
    const/4 v7, 0x0

    .line 38
    invoke-direct/range {v2 .. v9}, Lcom/google/android/libraries/places/internal/zzbkh;-><init>(Ljava/lang/String;Lcom/google/android/libraries/places/internal/zzbkg;JLcom/google/android/libraries/places/internal/zzbkv;Lcom/google/android/libraries/places/internal/zzbkv;[B)V

    .line 41
    return-object v2
.end method
