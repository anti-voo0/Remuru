.class public final Lcom/google/android/libraries/places/internal/zzxe;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# annotations
.annotation build Lub/b;
.end annotation


# instance fields
.field private final zza:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzxe;

    .line 3
    const-string v1, ""

    .line 5
    invoke-direct {v0, v1}, Lcom/google/android/libraries/places/internal/zzxe;-><init>(Ljava/lang/String;)V

    .line 8
    new-instance v0, Lcom/google/android/libraries/places/internal/zzxe;

    .line 10
    const-string v1, "<br>"

    .line 12
    invoke-direct {v0, v1}, Lcom/google/android/libraries/places/internal/zzxe;-><init>(Ljava/lang/String;)V

    .line 15
    new-instance v0, Lcom/google/android/libraries/places/internal/zzxe;

    .line 17
    const-string v1, "<!DOCTYPE html>"

    .line 19
    invoke-direct {v0, v1}, Lcom/google/android/libraries/places/internal/zzxe;-><init>(Ljava/lang/String;)V

    .line 22
    return-void
.end method

.method constructor <init>(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzxe;->zza:Ljava/lang/String;

    .line 9
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation runtime Ltb/h;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/android/libraries/places/internal/zzxe;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    check-cast p1, Lcom/google/android/libraries/places/internal/zzxe;

    .line 9
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzxe;->zza:Ljava/lang/String;

    .line 11
    iget-object p1, p1, Lcom/google/android/libraries/places/internal/zzxe;->zza:Ljava/lang/String;

    .line 13
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public final hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzxe;->zza:Ljava/lang/String;

    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 6
    move-result v0

    .line 7
    const v1, 0x33b02fa9

    .line 10
    xor-int/2addr v0, v1

    .line 11
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzxe;->zza:Ljava/lang/String;

    .line 5
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 8
    move-result v2

    .line 9
    add-int/lit8 v2, v2, 0xa

    .line 11
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 14
    const-string v2, "SafeHtml{"

    .line 16
    const-string v3, "}"

    .line 18
    invoke-static {v0, v2, v1, v3}, Landroidx/fragment/app/v0;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public final zza()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzxe;->zza:Ljava/lang/String;

    .line 3
    return-object v0
.end method
