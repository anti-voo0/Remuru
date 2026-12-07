.class public final Lcom/google/android/libraries/places/internal/zzbmf;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# annotations
.annotation build Lub/b;
.end annotation


# instance fields
.field private final zza:Lcom/google/android/libraries/places/internal/zzbmd;

.field private final zzb:Ljava/lang/String;

.field private final zzc:Ljava/lang/String;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private final zzd:Lcom/google/android/libraries/places/internal/zzbmc;

.field private final zze:Lcom/google/android/libraries/places/internal/zzbmc;

.field private final zzf:Z


# direct methods
.method constructor <init>(Lcom/google/android/libraries/places/internal/zzbmd;Ljava/lang/String;Lcom/google/android/libraries/places/internal/zzbmc;Lcom/google/android/libraries/places/internal/zzbmc;Ljava/lang/Object;ZZZ[B)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance p5, Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 6
    const/4 p6, 0x2

    .line 7
    invoke-direct {p5, p6}, Ljava/util/concurrent/atomic/AtomicReferenceArray;-><init>(I)V

    .line 10
    const-string p5, "type"

    .line 12
    invoke-static {p1, p5}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbmf;->zza:Lcom/google/android/libraries/places/internal/zzbmd;

    .line 17
    const-string p1, "fullMethodName"

    .line 19
    invoke-static {p2, p1}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    iput-object p2, p0, Lcom/google/android/libraries/places/internal/zzbmf;->zzb:Ljava/lang/String;

    .line 24
    const/16 p1, 0x2f

    .line 26
    invoke-virtual {p2, p1}, Ljava/lang/String;->lastIndexOf(I)I

    .line 29
    move-result p1

    .line 30
    const/4 p5, -0x1

    .line 31
    if-ne p1, p5, :cond_0

    .line 33
    const/4 p1, 0x0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 p5, 0x0

    .line 36
    invoke-virtual {p2, p5, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 39
    move-result-object p1

    .line 40
    :goto_0
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbmf;->zzc:Ljava/lang/String;

    .line 42
    const-string p1, "requestMarshaller"

    .line 44
    invoke-static {p3, p1}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    check-cast p3, Lcom/google/android/libraries/places/internal/zzbmc;

    .line 49
    iput-object p3, p0, Lcom/google/android/libraries/places/internal/zzbmf;->zzd:Lcom/google/android/libraries/places/internal/zzbmc;

    .line 51
    const-string p1, "responseMarshaller"

    .line 53
    invoke-static {p4, p1}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    check-cast p4, Lcom/google/android/libraries/places/internal/zzbmc;

    .line 58
    iput-object p4, p0, Lcom/google/android/libraries/places/internal/zzbmf;->zze:Lcom/google/android/libraries/places/internal/zzbmc;

    .line 60
    iput-boolean p8, p0, Lcom/google/android/libraries/places/internal/zzbmf;->zzf:Z

    .line 62
    return-void
.end method

.method public static zzh(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    const-string v0, "fullServiceName"

    .line 3
    invoke-static {p0, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    const-string v0, "methodName"

    .line 8
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 14
    move-result v0

    .line 15
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 18
    move-result v1

    .line 19
    new-instance v2, Ljava/lang/StringBuilder;

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 23
    add-int/2addr v0, v1

    .line 24
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 27
    const-string v0, "/"

    .line 29
    invoke-static {v2, p0, v0, p1}, Landroidx/fragment/app/v0;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public static zzi(Lcom/google/android/libraries/places/internal/zzbmc;Lcom/google/android/libraries/places/internal/zzbmc;)Lcom/google/android/libraries/places/internal/zzbmb;
    .locals 0

    .prologue
    .line 1
    new-instance p0, Lcom/google/android/libraries/places/internal/zzbmb;

    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lcom/google/android/libraries/places/internal/zzbmb;-><init>([B)V

    .line 7
    invoke-virtual {p0, p1}, Lcom/google/android/libraries/places/internal/zzbmb;->zza(Lcom/google/android/libraries/places/internal/zzbmc;)Lcom/google/android/libraries/places/internal/zzbmb;

    .line 10
    invoke-virtual {p0, p1}, Lcom/google/android/libraries/places/internal/zzbmb;->zzb(Lcom/google/android/libraries/places/internal/zzbmc;)Lcom/google/android/libraries/places/internal/zzbmb;

    .line 13
    return-object p0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/common/base/b0;->c(Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "fullMethodName"

    .line 7
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbmf;->zzb:Ljava/lang/String;

    .line 9
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 12
    const-string v1, "type"

    .line 14
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbmf;->zza:Lcom/google/android/libraries/places/internal/zzbmd;

    .line 16
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 19
    const-string v1, "idempotent"

    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->g(Ljava/lang/String;Z)Lcom/google/common/base/b0$b;

    .line 25
    const-string v1, "safe"

    .line 27
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->g(Ljava/lang/String;Z)Lcom/google/common/base/b0$b;

    .line 30
    const-string v1, "sampledToLocalTracing"

    .line 32
    iget-boolean v2, p0, Lcom/google/android/libraries/places/internal/zzbmf;->zzf:Z

    .line 34
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->g(Ljava/lang/String;Z)Lcom/google/common/base/b0$b;

    .line 37
    const-string v1, "requestMarshaller"

    .line 39
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbmf;->zzd:Lcom/google/android/libraries/places/internal/zzbmc;

    .line 41
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 44
    const-string v1, "responseMarshaller"

    .line 46
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbmf;->zze:Lcom/google/android/libraries/places/internal/zzbmc;

    .line 48
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 51
    const-string v1, "schemaDescriptor"

    .line 53
    const/4 v2, 0x0

    .line 54
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 57
    invoke-virtual {v0}, Lcom/google/common/base/b0$b;->v()Lcom/google/common/base/b0$b;

    .line 60
    invoke-virtual {v0}, Lcom/google/common/base/b0$b;->toString()Ljava/lang/String;

    .line 63
    move-result-object v0

    .line 64
    return-object v0
.end method

.method public final zza()Lcom/google/android/libraries/places/internal/zzbmd;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbmf;->zza:Lcom/google/android/libraries/places/internal/zzbmd;

    .line 3
    return-object v0
.end method

.method public final zzb()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbmf;->zzb:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final zzc()Ljava/lang/String;
    .locals 1
    .annotation runtime Ltb/h;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbmf;->zzc:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final zzd(Ljava/io/InputStream;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbmf;->zze:Lcom/google/android/libraries/places/internal/zzbmc;

    .line 3
    invoke-interface {v0, p1}, Lcom/google/android/libraries/places/internal/zzbmc;->zzb(Ljava/io/InputStream;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final zze(Ljava/lang/Object;)Ljava/io/InputStream;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbmf;->zzd:Lcom/google/android/libraries/places/internal/zzbmc;

    .line 3
    invoke-interface {v0, p1}, Lcom/google/android/libraries/places/internal/zzbmc;->zza(Ljava/lang/Object;)Ljava/io/InputStream;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final zzf()Lcom/google/android/libraries/places/internal/zzbmc;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbmf;->zzd:Lcom/google/android/libraries/places/internal/zzbmc;

    .line 3
    return-object v0
.end method

.method public final zzg()Lcom/google/android/libraries/places/internal/zzbmc;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbmf;->zze:Lcom/google/android/libraries/places/internal/zzbmc;

    .line 3
    return-object v0
.end method
