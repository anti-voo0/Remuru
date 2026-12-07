.class final Landroidx/media3/exoplayer/dash/l;
.super Ljava/lang/Object;
.source "EventSampleStream.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/q1;


# instance fields
.field private final a:Landroidx/media3/common/m0;

.field private final b:Landroidx/media3/extractor/metadata/emsg/c;

.field private c:[J

.field private d:Z

.field private e:Landroidx/media3/exoplayer/dash/manifest/f;

.field private f:Z

.field private g:I

.field private h:J


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/dash/manifest/f;Landroidx/media3/common/m0;Z)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p2, p0, Landroidx/media3/exoplayer/dash/l;->a:Landroidx/media3/common/m0;

    .line 6
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/l;->e:Landroidx/media3/exoplayer/dash/manifest/f;

    .line 8
    new-instance p2, Landroidx/media3/extractor/metadata/emsg/c;

    .line 10
    invoke-direct {p2}, Landroidx/media3/extractor/metadata/emsg/c;-><init>()V

    .line 13
    iput-object p2, p0, Landroidx/media3/exoplayer/dash/l;->b:Landroidx/media3/extractor/metadata/emsg/c;

    .line 15
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 20
    iput-wide v0, p0, Landroidx/media3/exoplayer/dash/l;->h:J

    .line 22
    iget-object p2, p1, Landroidx/media3/exoplayer/dash/manifest/f;->b:[J

    .line 24
    iput-object p2, p0, Landroidx/media3/exoplayer/dash/l;->c:[J

    .line 26
    invoke-virtual {p0, p1, p3}, Landroidx/media3/exoplayer/dash/l;->d(Landroidx/media3/exoplayer/dash/manifest/f;Z)V

    .line 29
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/l;->e:Landroidx/media3/exoplayer/dash/manifest/f;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/dash/manifest/f;->a()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public b()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public c(J)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/l;->c:[J

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {v0, p1, p2, v1, v2}, Landroidx/media3/common/util/r1;->j([JJZZ)I

    .line 8
    move-result v0

    .line 9
    iput v0, p0, Landroidx/media3/exoplayer/dash/l;->g:I

    .line 11
    iget-boolean v1, p0, Landroidx/media3/exoplayer/dash/l;->d:Z

    .line 13
    if-eqz v1, :cond_0

    .line 15
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/l;->c:[J

    .line 17
    array-length v1, v1

    .line 18
    if-ne v0, v1, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 26
    :goto_0
    iput-wide p1, p0, Landroidx/media3/exoplayer/dash/l;->h:J

    .line 28
    return-void
.end method

.method public d(Landroidx/media3/exoplayer/dash/manifest/f;Z)V
    .locals 8

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/dash/l;->g:I

    .line 3
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    if-nez v0, :cond_0

    .line 10
    move-wide v4, v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v3, p0, Landroidx/media3/exoplayer/dash/l;->c:[J

    .line 14
    add-int/lit8 v0, v0, -0x1

    .line 16
    aget-wide v4, v3, v0

    .line 18
    :goto_0
    iput-boolean p2, p0, Landroidx/media3/exoplayer/dash/l;->d:Z

    .line 20
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/l;->e:Landroidx/media3/exoplayer/dash/manifest/f;

    .line 22
    iget-object p1, p1, Landroidx/media3/exoplayer/dash/manifest/f;->b:[J

    .line 24
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/l;->c:[J

    .line 26
    iget-wide v6, p0, Landroidx/media3/exoplayer/dash/l;->h:J

    .line 28
    cmp-long p2, v6, v1

    .line 30
    if-eqz p2, :cond_1

    .line 32
    invoke-virtual {p0, v6, v7}, Landroidx/media3/exoplayer/dash/l;->c(J)V

    .line 35
    return-void

    .line 36
    :cond_1
    cmp-long p2, v4, v1

    .line 38
    if-eqz p2, :cond_2

    .line 40
    const/4 p2, 0x0

    .line 41
    invoke-static {p1, v4, v5, p2, p2}, Landroidx/media3/common/util/r1;->j([JJZZ)I

    .line 44
    move-result p1

    .line 45
    iput p1, p0, Landroidx/media3/exoplayer/dash/l;->g:I

    .line 47
    :cond_2
    return-void
.end method

.method public isReady()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public o(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/dash/l;->g:I

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/l;->c:[J

    .line 5
    array-length v1, v1

    .line 6
    const/4 v2, 0x1

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    move v1, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    const/4 v3, -0x4

    .line 13
    const/4 v4, 0x4

    .line 14
    if-eqz v1, :cond_1

    .line 16
    iget-boolean v5, p0, Landroidx/media3/exoplayer/dash/l;->d:Z

    .line 18
    if-nez v5, :cond_1

    .line 20
    invoke-virtual {p2, v4}, Landroidx/media3/decoder/a;->o(I)V

    .line 23
    return v3

    .line 24
    :cond_1
    and-int/lit8 v5, p3, 0x2

    .line 26
    if-nez v5, :cond_6

    .line 28
    iget-boolean v5, p0, Landroidx/media3/exoplayer/dash/l;->f:Z

    .line 30
    if-nez v5, :cond_2

    .line 32
    goto :goto_1

    .line 33
    :cond_2
    if-eqz v1, :cond_3

    .line 35
    const/4 p1, -0x3

    .line 36
    return p1

    .line 37
    :cond_3
    and-int/lit8 p1, p3, 0x1

    .line 39
    if-nez p1, :cond_4

    .line 41
    add-int/lit8 p1, v0, 0x1

    .line 43
    iput p1, p0, Landroidx/media3/exoplayer/dash/l;->g:I

    .line 45
    :cond_4
    and-int/lit8 p1, p3, 0x4

    .line 47
    if-nez p1, :cond_5

    .line 49
    iget-object p1, p0, Landroidx/media3/exoplayer/dash/l;->b:Landroidx/media3/extractor/metadata/emsg/c;

    .line 51
    iget-object p3, p0, Landroidx/media3/exoplayer/dash/l;->e:Landroidx/media3/exoplayer/dash/manifest/f;

    .line 53
    iget-object p3, p3, Landroidx/media3/exoplayer/dash/manifest/f;->a:[Landroidx/media3/extractor/metadata/emsg/a;

    .line 55
    aget-object p3, p3, v0

    .line 57
    invoke-virtual {p1, p3}, Landroidx/media3/extractor/metadata/emsg/c;->a(Landroidx/media3/extractor/metadata/emsg/a;)[B

    .line 60
    move-result-object p1

    .line 61
    array-length p3, p1

    .line 62
    invoke-virtual {p2, p3}, Landroidx/media3/decoder/DecoderInputBuffer;->q(I)V

    .line 65
    iget-object p3, p2, Landroidx/media3/decoder/DecoderInputBuffer;->d:Ljava/nio/ByteBuffer;

    .line 67
    invoke-virtual {p3, p1}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 70
    :cond_5
    iget-object p1, p0, Landroidx/media3/exoplayer/dash/l;->c:[J

    .line 72
    aget-wide v0, p1, v0

    .line 74
    iput-wide v0, p2, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 76
    invoke-virtual {p2, v2}, Landroidx/media3/decoder/a;->o(I)V

    .line 79
    return v3

    .line 80
    :cond_6
    :goto_1
    iget-object p2, p0, Landroidx/media3/exoplayer/dash/l;->a:Landroidx/media3/common/m0;

    .line 82
    iput-object p2, p1, Landroidx/media3/exoplayer/s3;->b:Landroidx/media3/common/m0;

    .line 84
    iput-boolean v2, p0, Landroidx/media3/exoplayer/dash/l;->f:Z

    .line 86
    const/4 p1, -0x5

    .line 87
    return p1
.end method

.method public r(J)I
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/dash/l;->g:I

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/l;->c:[J

    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-static {v1, p1, p2, v2, v3}, Landroidx/media3/common/util/r1;->j([JJZZ)I

    .line 10
    move-result p1

    .line 11
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 14
    move-result p1

    .line 15
    iget p2, p0, Landroidx/media3/exoplayer/dash/l;->g:I

    .line 17
    sub-int p2, p1, p2

    .line 19
    iput p1, p0, Landroidx/media3/exoplayer/dash/l;->g:I

    .line 21
    return p2
.end method
