.class final Lcom/google/android/libraries/places/internal/zzbww;
.super Lcom/google/android/libraries/places/internal/zzblj;
.source "com.google.android.libraries.places:places@@5.0.0"


# instance fields
.field private final zza:Lcom/google/android/libraries/places/internal/zzble;


# direct methods
.method constructor <init>(Lcom/google/android/libraries/places/internal/zzble;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzblj;-><init>()V

    .line 4
    const-string v0, "result"

    .line 6
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbww;->zza:Lcom/google/android/libraries/places/internal/zzble;

    .line 11
    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    const-class v0, Lcom/google/android/libraries/places/internal/zzbww;

    .line 3
    invoke-static {v0}, Lcom/google/common/base/b0;->b(Ljava/lang/Class;)Lcom/google/common/base/b0$b;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "result"

    .line 9
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbww;->zza:Lcom/google/android/libraries/places/internal/zzble;

    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 14
    invoke-virtual {v0}, Lcom/google/common/base/b0$b;->toString()Ljava/lang/String;

    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public final zza(Lcom/google/android/libraries/places/internal/zzblf;)Lcom/google/android/libraries/places/internal/zzble;
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/libraries/places/internal/zzbww;->zza:Lcom/google/android/libraries/places/internal/zzble;

    .line 3
    return-object p1
.end method
