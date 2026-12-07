.class final Lcom/google/android/datatransport/cct/internal/m;
.super Lcom/google/android/datatransport/cct/internal/w;
.source "AutoValue_NetworkConnectionInfo.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/datatransport/cct/internal/m$b;
    }
.end annotation


# instance fields
.field private final a:Lcom/google/android/datatransport/cct/internal/w$c;

.field private final b:Lcom/google/android/datatransport/cct/internal/w$b;


# direct methods
.method private constructor <init>(Lcom/google/android/datatransport/cct/internal/w$c;Lcom/google/android/datatransport/cct/internal/w$b;)V
    .locals 0
    .param p1    # Lcom/google/android/datatransport/cct/internal/w$c;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/datatransport/cct/internal/w$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Lcom/google/android/datatransport/cct/internal/w;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/google/android/datatransport/cct/internal/m;->a:Lcom/google/android/datatransport/cct/internal/w$c;

    .line 4
    iput-object p2, p0, Lcom/google/android/datatransport/cct/internal/m;->b:Lcom/google/android/datatransport/cct/internal/w$b;

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/android/datatransport/cct/internal/w$c;Lcom/google/android/datatransport/cct/internal/w$b;Lcom/google/android/datatransport/cct/internal/m$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/google/android/datatransport/cct/internal/m;-><init>(Lcom/google/android/datatransport/cct/internal/w$c;Lcom/google/android/datatransport/cct/internal/w$b;)V

    return-void
.end method


# virtual methods
.method public b()Lcom/google/android/datatransport/cct/internal/w$b;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/datatransport/cct/internal/m;->b:Lcom/google/android/datatransport/cct/internal/w$b;

    .line 3
    return-object v0
.end method

.method public c()Lcom/google/android/datatransport/cct/internal/w$c;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/datatransport/cct/internal/m;->a:Lcom/google/android/datatransport/cct/internal/w$c;

    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2

    .prologue
    .line 1
    if-ne p1, p0, :cond_0

    .line 3
    goto :goto_1

    .line 4
    :cond_0
    instance-of v0, p1, Lcom/google/android/datatransport/cct/internal/w;

    .line 6
    if-eqz v0, :cond_3

    .line 8
    check-cast p1, Lcom/google/android/datatransport/cct/internal/w;

    .line 10
    iget-object v0, p0, Lcom/google/android/datatransport/cct/internal/m;->a:Lcom/google/android/datatransport/cct/internal/w$c;

    .line 12
    if-nez v0, :cond_1

    .line 14
    invoke-virtual {p1}, Lcom/google/android/datatransport/cct/internal/w;->c()Lcom/google/android/datatransport/cct/internal/w$c;

    .line 17
    move-result-object v0

    .line 18
    if-nez v0, :cond_3

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-virtual {p1}, Lcom/google/android/datatransport/cct/internal/w;->c()Lcom/google/android/datatransport/cct/internal/w$c;

    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_3

    .line 31
    :goto_0
    iget-object v0, p0, Lcom/google/android/datatransport/cct/internal/m;->b:Lcom/google/android/datatransport/cct/internal/w$b;

    .line 33
    if-nez v0, :cond_2

    .line 35
    invoke-virtual {p1}, Lcom/google/android/datatransport/cct/internal/w;->b()Lcom/google/android/datatransport/cct/internal/w$b;

    .line 38
    move-result-object p1

    .line 39
    if-nez p1, :cond_3

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    invoke-virtual {p1}, Lcom/google/android/datatransport/cct/internal/w;->b()Lcom/google/android/datatransport/cct/internal/w$b;

    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_3

    .line 52
    :goto_1
    const/4 p1, 0x1

    .line 53
    return p1

    .line 54
    :cond_3
    const/4 p1, 0x0

    .line 55
    return p1
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/datatransport/cct/internal/m;->a:Lcom/google/android/datatransport/cct/internal/w$c;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    move v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 11
    move-result v0

    .line 12
    :goto_0
    const v2, 0xf4243

    .line 15
    xor-int/2addr v0, v2

    .line 16
    mul-int/2addr v0, v2

    .line 17
    iget-object v2, p0, Lcom/google/android/datatransport/cct/internal/m;->b:Lcom/google/android/datatransport/cct/internal/w$b;

    .line 19
    if-nez v2, :cond_1

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 25
    move-result v1

    .line 26
    :goto_1
    xor-int/2addr v0, v1

    .line 27
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "NetworkConnectionInfo{networkType="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Lcom/google/android/datatransport/cct/internal/m;->a:Lcom/google/android/datatransport/cct/internal/w$c;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", mobileSubtype="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Lcom/google/android/datatransport/cct/internal/m;->b:Lcom/google/android/datatransport/cct/internal/w$b;

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, "}"

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    move-result-object v0

    .line 32
    return-object v0
.end method
