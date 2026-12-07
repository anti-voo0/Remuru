.class final Landroidx/media3/exoplayer/source/ClippingMediaSource$c;
.super Landroidx/media3/exoplayer/source/a0;
.source "ClippingMediaSource.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/ClippingMediaSource;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation


# instance fields
.field private final f:J

.field private final g:J

.field private final h:J

.field private final i:Z


# direct methods
.method public constructor <init>(Landroidx/media3/common/o4;JJZ)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/a0;-><init>(Landroidx/media3/common/o4;)V

    .line 4
    const-wide/high16 v0, -0x8000000000000000L

    .line 6
    cmp-long v0, p4, v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    cmp-long v1, p4, p2

    .line 12
    if-ltz v1, :cond_1

    .line 14
    :cond_0
    move-wide v1, p4

    .line 15
    move-wide p3, p2

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    new-instance p1, Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;

    .line 19
    move-wide p5, p4

    .line 20
    move-wide p3, p2

    .line 21
    const/4 p2, 0x2

    .line 22
    invoke-direct/range {p1 .. p6}, Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;-><init>(IJJ)V

    .line 25
    throw p1

    .line 26
    :goto_0
    invoke-virtual {p1}, Landroidx/media3/common/o4;->p()I

    .line 29
    move-result p2

    .line 30
    const/4 p5, 0x0

    .line 31
    const/4 v3, 0x1

    .line 32
    if-ne p2, v3, :cond_a

    .line 34
    new-instance p2, Landroidx/media3/common/o4$d;

    .line 36
    invoke-direct {p2}, Landroidx/media3/common/o4$d;-><init>()V

    .line 39
    const-wide/16 v4, 0x0

    .line 41
    invoke-virtual {p1, p5, p2, v4, v5}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 44
    move-result-object p1

    .line 45
    invoke-static {v4, v5, p3, p4}, Ljava/lang/Math;->max(JJ)J

    .line 48
    move-result-wide p2

    .line 49
    if-nez p6, :cond_3

    .line 51
    iget-boolean p4, p1, Landroidx/media3/common/o4$d;->k:Z

    .line 53
    if-nez p4, :cond_3

    .line 55
    cmp-long p4, p2, v4

    .line 57
    if-eqz p4, :cond_3

    .line 59
    iget-boolean p4, p1, Landroidx/media3/common/o4$d;->h:Z

    .line 61
    if-eqz p4, :cond_2

    .line 63
    goto :goto_1

    .line 64
    :cond_2
    new-instance p1, Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;

    .line 66
    invoke-direct {p1, v3}, Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;-><init>(I)V

    .line 69
    throw p1

    .line 70
    :cond_3
    :goto_1
    if-nez v0, :cond_4

    .line 72
    iget-wide v0, p1, Landroidx/media3/common/o4$d;->m:J

    .line 74
    goto :goto_2

    .line 75
    :cond_4
    invoke-static {v4, v5, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 78
    move-result-wide v0

    .line 79
    :goto_2
    iget-wide v4, p1, Landroidx/media3/common/o4$d;->m:J

    .line 81
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 86
    cmp-long p4, v4, v6

    .line 88
    if-eqz p4, :cond_6

    .line 90
    cmp-long p4, v0, v4

    .line 92
    if-lez p4, :cond_5

    .line 94
    move-wide v0, v4

    .line 95
    :cond_5
    cmp-long p4, p2, v0

    .line 97
    if-lez p4, :cond_6

    .line 99
    move-wide p2, v0

    .line 100
    :cond_6
    iput-wide p2, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource$c;->f:J

    .line 102
    iput-wide v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource$c;->g:J

    .line 104
    cmp-long p4, v0, v6

    .line 106
    if-nez p4, :cond_7

    .line 108
    move-wide p2, v6

    .line 109
    goto :goto_3

    .line 110
    :cond_7
    sub-long p2, v0, p2

    .line 112
    :goto_3
    iput-wide p2, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource$c;->h:J

    .line 114
    iget-boolean p1, p1, Landroidx/media3/common/o4$d;->i:Z

    .line 116
    if-eqz p1, :cond_9

    .line 118
    if-eqz p4, :cond_8

    .line 120
    cmp-long p1, v4, v6

    .line 122
    if-eqz p1, :cond_9

    .line 124
    cmp-long p1, v0, v4

    .line 126
    if-nez p1, :cond_9

    .line 128
    :cond_8
    move p5, v3

    .line 129
    :cond_9
    iput-boolean p5, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource$c;->i:Z

    .line 131
    return-void

    .line 132
    :cond_a
    new-instance p1, Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;

    .line 134
    invoke-direct {p1, p5}, Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;-><init>(I)V

    .line 137
    throw p1
.end method


# virtual methods
.method public n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;
    .locals 12

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/source/a0;->e:Landroidx/media3/common/o4;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0, p2, p3}, Landroidx/media3/common/o4;->n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;

    .line 7
    iget-wide v0, p2, Landroidx/media3/common/o4$b;->e:J

    .line 9
    iget-wide v2, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource$c;->f:J

    .line 11
    sub-long v10, v0, v2

    .line 13
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource$c;->h:J

    .line 15
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 20
    cmp-long p1, v0, v2

    .line 22
    if-nez p1, :cond_0

    .line 24
    :goto_0
    move-wide v8, v2

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    sub-long v2, v0, v10

    .line 28
    goto :goto_0

    .line 29
    :goto_1
    iget-object v5, p2, Landroidx/media3/common/o4$b;->a:Ljava/lang/Object;

    .line 31
    iget-object v6, p2, Landroidx/media3/common/o4$b;->b:Ljava/lang/Object;

    .line 33
    const/4 v7, 0x0

    .line 34
    move-object v4, p2

    .line 35
    invoke-virtual/range {v4 .. v11}, Landroidx/media3/common/o4$b;->w(Ljava/lang/Object;Ljava/lang/Object;IJJ)Landroidx/media3/common/o4$b;

    .line 38
    return-object v4
.end method

.method public x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;
    .locals 4

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/source/a0;->e:Landroidx/media3/common/o4;

    .line 3
    const/4 p3, 0x0

    .line 4
    const-wide/16 v0, 0x0

    .line 6
    invoke-virtual {p1, p3, p2, v0, v1}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 9
    iget-wide p3, p2, Landroidx/media3/common/o4$d;->p:J

    .line 11
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource$c;->f:J

    .line 13
    add-long/2addr p3, v0

    .line 14
    iput-wide p3, p2, Landroidx/media3/common/o4$d;->p:J

    .line 16
    iget-wide p3, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource$c;->h:J

    .line 18
    iput-wide p3, p2, Landroidx/media3/common/o4$d;->m:J

    .line 20
    iget-boolean p1, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource$c;->i:Z

    .line 22
    iput-boolean p1, p2, Landroidx/media3/common/o4$d;->i:Z

    .line 24
    iget-wide p3, p2, Landroidx/media3/common/o4$d;->l:J

    .line 26
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 31
    cmp-long p1, p3, v2

    .line 33
    if-eqz p1, :cond_1

    .line 35
    invoke-static {p3, p4, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 38
    move-result-wide p3

    .line 39
    iput-wide p3, p2, Landroidx/media3/common/o4$d;->l:J

    .line 41
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource$c;->g:J

    .line 43
    cmp-long p1, v0, v2

    .line 45
    if-nez p1, :cond_0

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    invoke-static {p3, p4, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 51
    move-result-wide p3

    .line 52
    :goto_0
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource$c;->f:J

    .line 54
    sub-long/2addr p3, v0

    .line 55
    iput-wide p3, p2, Landroidx/media3/common/o4$d;->l:J

    .line 57
    :cond_1
    iget-wide p3, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource$c;->f:J

    .line 59
    invoke-static {p3, p4}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 62
    move-result-wide p3

    .line 63
    iget-wide v0, p2, Landroidx/media3/common/o4$d;->e:J

    .line 65
    cmp-long p1, v0, v2

    .line 67
    if-eqz p1, :cond_2

    .line 69
    add-long/2addr v0, p3

    .line 70
    iput-wide v0, p2, Landroidx/media3/common/o4$d;->e:J

    .line 72
    :cond_2
    iget-wide v0, p2, Landroidx/media3/common/o4$d;->f:J

    .line 74
    cmp-long p1, v0, v2

    .line 76
    if-eqz p1, :cond_3

    .line 78
    add-long/2addr v0, p3

    .line 79
    iput-wide v0, p2, Landroidx/media3/common/o4$d;->f:J

    .line 81
    :cond_3
    return-object p2
.end method
