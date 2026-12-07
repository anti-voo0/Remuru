.class public Landroidx/media3/extractor/metadata/mp4/a;
.super Ljava/lang/Object;
.source "MotionPhotoMetadata.java"

# interfaces
.implements Landroidx/media3/common/g1$a;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field public final a:J

.field public final b:J

.field public final c:J

.field public final d:J

.field public final e:J


# direct methods
.method public constructor <init>(JJJJJ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/media3/extractor/metadata/mp4/a;->a:J

    .line 6
    iput-wide p3, p0, Landroidx/media3/extractor/metadata/mp4/a;->b:J

    .line 8
    iput-wide p5, p0, Landroidx/media3/extractor/metadata/mp4/a;->c:J

    .line 10
    iput-wide p7, p0, Landroidx/media3/extractor/metadata/mp4/a;->d:J

    .line 12
    iput-wide p9, p0, Landroidx/media3/extractor/metadata/mp4/a;->e:J

    .line 14
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 6
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_2

    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    move-result-object v3

    .line 16
    if-eq v2, v3, :cond_1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    check-cast p1, Landroidx/media3/extractor/metadata/mp4/a;

    .line 21
    iget-wide v2, p0, Landroidx/media3/extractor/metadata/mp4/a;->a:J

    .line 23
    iget-wide v4, p1, Landroidx/media3/extractor/metadata/mp4/a;->a:J

    .line 25
    cmp-long v2, v2, v4

    .line 27
    if-nez v2, :cond_2

    .line 29
    iget-wide v2, p0, Landroidx/media3/extractor/metadata/mp4/a;->b:J

    .line 31
    iget-wide v4, p1, Landroidx/media3/extractor/metadata/mp4/a;->b:J

    .line 33
    cmp-long v2, v2, v4

    .line 35
    if-nez v2, :cond_2

    .line 37
    iget-wide v2, p0, Landroidx/media3/extractor/metadata/mp4/a;->c:J

    .line 39
    iget-wide v4, p1, Landroidx/media3/extractor/metadata/mp4/a;->c:J

    .line 41
    cmp-long v2, v2, v4

    .line 43
    if-nez v2, :cond_2

    .line 45
    iget-wide v2, p0, Landroidx/media3/extractor/metadata/mp4/a;->d:J

    .line 47
    iget-wide v4, p1, Landroidx/media3/extractor/metadata/mp4/a;->d:J

    .line 49
    cmp-long v2, v2, v4

    .line 51
    if-nez v2, :cond_2

    .line 53
    iget-wide v2, p0, Landroidx/media3/extractor/metadata/mp4/a;->e:J

    .line 55
    iget-wide v4, p1, Landroidx/media3/extractor/metadata/mp4/a;->e:J

    .line 57
    cmp-long p1, v2, v4

    .line 59
    if-nez p1, :cond_2

    .line 61
    return v0

    .line 62
    :cond_2
    :goto_0
    return v1
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/metadata/mp4/a;->a:J

    .line 3
    invoke-static {v0, v1}, Lcom/google/common/primitives/n;->l(J)I

    .line 6
    move-result v0

    .line 7
    add-int/lit16 v0, v0, 0x20f

    .line 9
    mul-int/lit8 v0, v0, 0x1f

    .line 11
    iget-wide v1, p0, Landroidx/media3/extractor/metadata/mp4/a;->b:J

    .line 13
    invoke-static {v1, v2}, Lcom/google/common/primitives/n;->l(J)I

    .line 16
    move-result v1

    .line 17
    add-int/2addr v1, v0

    .line 18
    mul-int/lit8 v1, v1, 0x1f

    .line 20
    iget-wide v2, p0, Landroidx/media3/extractor/metadata/mp4/a;->c:J

    .line 22
    invoke-static {v2, v3}, Lcom/google/common/primitives/n;->l(J)I

    .line 25
    move-result v0

    .line 26
    add-int/2addr v0, v1

    .line 27
    mul-int/lit8 v0, v0, 0x1f

    .line 29
    iget-wide v1, p0, Landroidx/media3/extractor/metadata/mp4/a;->d:J

    .line 31
    invoke-static {v1, v2}, Lcom/google/common/primitives/n;->l(J)I

    .line 34
    move-result v1

    .line 35
    add-int/2addr v1, v0

    .line 36
    mul-int/lit8 v1, v1, 0x1f

    .line 38
    iget-wide v2, p0, Landroidx/media3/extractor/metadata/mp4/a;->e:J

    .line 40
    invoke-static {v2, v3}, Lcom/google/common/primitives/n;->l(J)I

    .line 43
    move-result v0

    .line 44
    add-int/2addr v0, v1

    .line 45
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "Motion photo metadata: photoStartPosition="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-wide v1, p0, Landroidx/media3/extractor/metadata/mp4/a;->a:J

    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", photoSize="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-wide v1, p0, Landroidx/media3/extractor/metadata/mp4/a;->b:J

    .line 20
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", photoPresentationTimestampUs="

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget-wide v1, p0, Landroidx/media3/extractor/metadata/mp4/a;->c:J

    .line 30
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 33
    const-string v1, ", videoStartPosition="

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    iget-wide v1, p0, Landroidx/media3/extractor/metadata/mp4/a;->d:J

    .line 40
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 43
    const-string v1, ", videoSize="

    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    iget-wide v1, p0, Landroidx/media3/extractor/metadata/mp4/a;->e:J

    .line 50
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 53
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    move-result-object v0

    .line 57
    return-object v0
.end method
