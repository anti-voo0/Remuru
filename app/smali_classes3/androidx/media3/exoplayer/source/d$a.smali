.class final Landroidx/media3/exoplayer/source/d$a;
.super Ljava/lang/Object;
.source "ClippingMediaPeriod.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/q1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation


# instance fields
.field public final a:Landroidx/media3/exoplayer/source/q1;

.field private b:Z

.field final synthetic c:Landroidx/media3/exoplayer/source/d;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/source/d;Landroidx/media3/exoplayer/source/q1;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/d$a;->c:Landroidx/media3/exoplayer/source/d;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/source/d$a;->a:Landroidx/media3/exoplayer/source/q1;

    .line 8
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/d$a;->b:Z

    .line 4
    return-void
.end method

.method public b()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/d$a;->a:Landroidx/media3/exoplayer/source/q1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q1;->b()V

    .line 6
    return-void
.end method

.method public isReady()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/d$a;->c:Landroidx/media3/exoplayer/source/d;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/d;->w()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/source/d$a;->a:Landroidx/media3/exoplayer/source/q1;

    .line 11
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q1;->isReady()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public o(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    move/from16 v3, p3

    .line 9
    iget-object v4, v0, Landroidx/media3/exoplayer/source/d$a;->c:Landroidx/media3/exoplayer/source/d;

    .line 11
    invoke-virtual {v4}, Landroidx/media3/exoplayer/source/d;->w()Z

    .line 14
    move-result v4

    .line 15
    const/4 v5, -0x3

    .line 16
    if-eqz v4, :cond_0

    .line 18
    return v5

    .line 19
    :cond_0
    iget-object v4, v0, Landroidx/media3/exoplayer/source/d$a;->c:Landroidx/media3/exoplayer/source/d;

    .line 21
    invoke-static {v4}, Landroidx/media3/exoplayer/source/d;->b(Landroidx/media3/exoplayer/source/d;)Z

    .line 24
    move-result v4

    .line 25
    const/4 v6, -0x5

    .line 26
    if-eqz v4, :cond_2

    .line 28
    iget-object v4, v0, Landroidx/media3/exoplayer/source/d$a;->a:Landroidx/media3/exoplayer/source/q1;

    .line 30
    invoke-interface {v4, v1, v2, v3}, Landroidx/media3/exoplayer/source/q1;->o(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I

    .line 33
    move-result v2

    .line 34
    if-ne v2, v6, :cond_1

    .line 36
    iget-object v2, v0, Landroidx/media3/exoplayer/source/d$a;->c:Landroidx/media3/exoplayer/source/d;

    .line 38
    iget-wide v3, v2, Landroidx/media3/exoplayer/source/d;->g:J

    .line 40
    iget-wide v7, v2, Landroidx/media3/exoplayer/source/d;->h:J

    .line 42
    invoke-static {v1, v3, v4, v7, v8}, Landroidx/media3/exoplayer/source/d;->n(Landroidx/media3/exoplayer/s3;JJ)V

    .line 45
    return v6

    .line 46
    :cond_1
    return v2

    .line 47
    :cond_2
    iget-boolean v4, v0, Landroidx/media3/exoplayer/source/d$a;->b:Z

    .line 49
    const/4 v7, 0x4

    .line 50
    const/4 v8, -0x4

    .line 51
    if-eqz v4, :cond_3

    .line 53
    invoke-virtual {v2, v7}, Landroidx/media3/decoder/a;->o(I)V

    .line 56
    return v8

    .line 57
    :cond_3
    iget-object v4, v0, Landroidx/media3/exoplayer/source/d$a;->c:Landroidx/media3/exoplayer/source/d;

    .line 59
    invoke-virtual {v4}, Landroidx/media3/exoplayer/source/d;->d()J

    .line 62
    move-result-wide v9

    .line 63
    iget-object v4, v0, Landroidx/media3/exoplayer/source/d$a;->a:Landroidx/media3/exoplayer/source/q1;

    .line 65
    invoke-interface {v4, v1, v2, v3}, Landroidx/media3/exoplayer/source/q1;->o(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I

    .line 68
    move-result v3

    .line 69
    iget-object v4, v0, Landroidx/media3/exoplayer/source/d$a;->c:Landroidx/media3/exoplayer/source/d;

    .line 71
    invoke-static {v4}, Landroidx/media3/exoplayer/source/d;->o(Landroidx/media3/exoplayer/source/d;)J

    .line 74
    move-result-wide v11

    .line 75
    const-wide v13, -0x7fffffffffffffffL    # -4.9E-324

    .line 80
    cmp-long v4, v11, v13

    .line 82
    if-eqz v4, :cond_4

    .line 84
    if-eq v3, v5, :cond_4

    .line 86
    iget-object v4, v0, Landroidx/media3/exoplayer/source/d$a;->c:Landroidx/media3/exoplayer/source/d;

    .line 88
    invoke-static {v4, v13, v14}, Landroidx/media3/exoplayer/source/d;->q(Landroidx/media3/exoplayer/source/d;J)J

    .line 91
    :cond_4
    if-ne v3, v6, :cond_5

    .line 93
    iget-object v2, v0, Landroidx/media3/exoplayer/source/d$a;->c:Landroidx/media3/exoplayer/source/d;

    .line 95
    iget-wide v3, v2, Landroidx/media3/exoplayer/source/d;->g:J

    .line 97
    iget-wide v7, v2, Landroidx/media3/exoplayer/source/d;->h:J

    .line 99
    invoke-static {v1, v3, v4, v7, v8}, Landroidx/media3/exoplayer/source/d;->n(Landroidx/media3/exoplayer/s3;JJ)V

    .line 102
    return v6

    .line 103
    :cond_5
    iget-object v1, v0, Landroidx/media3/exoplayer/source/d$a;->c:Landroidx/media3/exoplayer/source/d;

    .line 105
    iget-wide v11, v1, Landroidx/media3/exoplayer/source/d;->h:J

    .line 107
    const-wide/high16 v13, -0x8000000000000000L

    .line 109
    cmp-long v1, v11, v13

    .line 111
    if-eqz v1, :cond_8

    .line 113
    move v1, v8

    .line 114
    move-wide v15, v9

    .line 115
    if-ne v3, v8, :cond_6

    .line 117
    iget-wide v8, v2, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 119
    cmp-long v4, v8, v11

    .line 121
    if-gez v4, :cond_7

    .line 123
    :cond_6
    if-ne v3, v5, :cond_8

    .line 125
    cmp-long v4, v15, v13

    .line 127
    if-nez v4, :cond_8

    .line 129
    iget-boolean v4, v2, Landroidx/media3/decoder/DecoderInputBuffer;->e:Z

    .line 131
    if-nez v4, :cond_8

    .line 133
    :cond_7
    invoke-virtual {v2}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 136
    invoke-virtual {v2, v7}, Landroidx/media3/decoder/a;->o(I)V

    .line 139
    const/4 v2, 0x1

    .line 140
    iput-boolean v2, v0, Landroidx/media3/exoplayer/source/d$a;->b:Z

    .line 142
    return v1

    .line 143
    :cond_8
    return v3
.end method

.method public r(J)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/d$a;->c:Landroidx/media3/exoplayer/source/d;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/d;->w()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 p1, -0x3

    .line 10
    return p1

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/d$a;->a:Landroidx/media3/exoplayer/source/q1;

    .line 13
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/source/q1;->r(J)I

    .line 16
    move-result p1

    .line 17
    return p1
.end method
