.class final Lcom/google/android/datatransport/cct/internal/l;
.super Lcom/google/android/datatransport/cct/internal/v;
.source "AutoValue_LogResponse.java"


# instance fields
.field private final b:J


# direct methods
.method constructor <init>(J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/datatransport/cct/internal/v;-><init>()V

    .line 4
    iput-wide p1, p0, Lcom/google/android/datatransport/cct/internal/l;->b:J

    .line 6
    return-void
.end method


# virtual methods
.method public c()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/datatransport/cct/internal/l;->b:J

    .line 3
    return-wide v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .prologue
    .line 1
    if-ne p1, p0, :cond_0

    .line 3
    goto :goto_0

    .line 4
    :cond_0
    instance-of v0, p1, Lcom/google/android/datatransport/cct/internal/v;

    .line 6
    if-eqz v0, :cond_1

    .line 8
    check-cast p1, Lcom/google/android/datatransport/cct/internal/v;

    .line 10
    iget-wide v0, p0, Lcom/google/android/datatransport/cct/internal/l;->b:J

    .line 12
    invoke-virtual {p1}, Lcom/google/android/datatransport/cct/internal/v;->c()J

    .line 15
    move-result-wide v2

    .line 16
    cmp-long p1, v0, v2

    .line 18
    if-nez p1, :cond_1

    .line 20
    :goto_0
    const/4 p1, 0x1

    .line 21
    return p1

    .line 22
    :cond_1
    const/4 p1, 0x0

    .line 23
    return p1
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/datatransport/cct/internal/l;->b:J

    .line 3
    const/16 v2, 0x20

    .line 5
    ushr-long v2, v0, v2

    .line 7
    xor-long/2addr v0, v2

    .line 8
    long-to-int v0, v0

    .line 9
    const v1, 0xf4243

    .line 12
    xor-int/2addr v0, v1

    .line 13
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "LogResponse{nextRequestWaitMillis="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-wide v1, p0, Lcom/google/android/datatransport/cct/internal/l;->b:J

    .line 10
    const-string v3, "}"

    .line 12
    invoke-static {v0, v1, v2, v3}, Landroid/support/v4/media/session/b;->a(Ljava/lang/StringBuilder;JLjava/lang/String;)Ljava/lang/String;

    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method
