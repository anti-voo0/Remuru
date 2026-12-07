.class public final Lcom/google/android/libraries/places/internal/zzato;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# static fields
.field private static final zza:Lcom/google/android/libraries/places/internal/zzato;


# instance fields
.field private final zzb:Lcom/google/android/libraries/places/internal/zzatm;

.field private final zzc:Lcom/google/common/util/concurrent/t1;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzato;

    .line 3
    sget-object v1, Lcom/google/android/libraries/places/internal/zzatm;->zza:Lcom/google/android/libraries/places/internal/zzatm;

    .line 5
    const/4 v4, 0x0

    .line 6
    const/4 v5, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzato;-><init>(Lcom/google/android/libraries/places/internal/zzatm;Lcom/google/android/libraries/places/internal/zzatn;Lcom/google/android/libraries/places/internal/zzatj;Lcom/google/common/util/concurrent/t1;Lcom/google/android/libraries/places/internal/zzbio;)V

    .line 12
    sput-object v0, Lcom/google/android/libraries/places/internal/zzato;->zza:Lcom/google/android/libraries/places/internal/zzato;

    .line 14
    new-instance v1, Lcom/google/android/libraries/places/internal/zzato;

    .line 16
    sget-object v2, Lcom/google/android/libraries/places/internal/zzatm;->zze:Lcom/google/android/libraries/places/internal/zzatm;

    .line 18
    const/4 v6, 0x0

    .line 19
    invoke-direct/range {v1 .. v6}, Lcom/google/android/libraries/places/internal/zzato;-><init>(Lcom/google/android/libraries/places/internal/zzatm;Lcom/google/android/libraries/places/internal/zzatn;Lcom/google/android/libraries/places/internal/zzatj;Lcom/google/common/util/concurrent/t1;Lcom/google/android/libraries/places/internal/zzbio;)V

    .line 22
    return-void
.end method

.method private constructor <init>(Lcom/google/android/libraries/places/internal/zzatm;Lcom/google/android/libraries/places/internal/zzatn;Lcom/google/android/libraries/places/internal/zzatj;Lcom/google/common/util/concurrent/t1;Lcom/google/android/libraries/places/internal/zzbio;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzato;->zzb:Lcom/google/android/libraries/places/internal/zzatm;

    .line 9
    iput-object p4, p0, Lcom/google/android/libraries/places/internal/zzato;->zzc:Lcom/google/common/util/concurrent/t1;

    .line 11
    return-void
.end method

.method public static zza()Lcom/google/android/libraries/places/internal/zzato;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzato;->zza:Lcom/google/android/libraries/places/internal/zzato;

    .line 3
    return-object v0
.end method

.method public static zzb(Lcom/google/common/util/concurrent/t1;)Lcom/google/android/libraries/places/internal/zzato;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance v0, Lcom/google/android/libraries/places/internal/zzato;

    .line 6
    sget-object v1, Lcom/google/android/libraries/places/internal/zzatm;->zzd:Lcom/google/android/libraries/places/internal/zzatm;

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    move-object v4, p0

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzato;-><init>(Lcom/google/android/libraries/places/internal/zzatm;Lcom/google/android/libraries/places/internal/zzatn;Lcom/google/android/libraries/places/internal/zzatj;Lcom/google/common/util/concurrent/t1;Lcom/google/android/libraries/places/internal/zzbio;)V

    .line 15
    return-object v0
.end method


# virtual methods
.method public final zzc()Lcom/google/android/libraries/places/internal/zzatm;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzato;->zzb:Lcom/google/android/libraries/places/internal/zzatm;

    .line 3
    return-object v0
.end method

.method public final zzd()Lcom/google/common/util/concurrent/t1;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzato;->zzb:Lcom/google/android/libraries/places/internal/zzatm;

    .line 3
    sget-object v1, Lcom/google/android/libraries/places/internal/zzatm;->zzd:Lcom/google/android/libraries/places/internal/zzatm;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 13
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzato;->zzc:Lcom/google/common/util/concurrent/t1;

    .line 15
    return-object v0
.end method
