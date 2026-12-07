.class final Landroidx/media3/exoplayer/audio/g0;
.super Ljava/lang/Object;
.source "AudioTimestampPoller.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/audio/g0$a;
    }
.end annotation


# static fields
.field private static final j:I = 0x0

.field private static final k:I = 0x1

.field private static final l:I = 0x2

.field private static final m:I = 0x3

.field private static final n:I = 0x4

.field private static final o:I = 0x2710

.field private static final p:I = 0x989680

.field private static final q:I = 0x7a120

.field private static final r:I = 0x7a120

.field private static final s:J = 0x3e8L

.field private static final t:I = 0x1e8480

.field private static final u:J = 0x4c4b40L


# instance fields
.field private final a:Landroidx/media3/exoplayer/audio/g0$a;

.field private final b:I

.field private final c:Landroidx/media3/exoplayer/audio/f1$a;

.field private d:I

.field private e:J

.field private f:J

.field private g:J

.field private h:J

.field private i:J


# direct methods
.method public constructor <init>(Landroid/media/AudioTrack;Landroidx/media3/exoplayer/audio/f1$a;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/media3/exoplayer/audio/g0$a;

    .line 6
    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/audio/g0$a;-><init>(Landroid/media/AudioTrack;)V

    .line 9
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/g0;->a:Landroidx/media3/exoplayer/audio/g0$a;

    .line 11
    invoke-virtual {p1}, Landroid/media/AudioTrack;->getSampleRate()I

    .line 14
    move-result p1

    .line 15
    iput p1, p0, Landroidx/media3/exoplayer/audio/g0;->b:I

    .line 17
    iput-object p2, p0, Landroidx/media3/exoplayer/audio/g0;->c:Landroidx/media3/exoplayer/audio/f1$a;

    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/g0;->k(I)V

    .line 23
    return-void
.end method

.method private a(JFJ)V
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/g0;->a:Landroidx/media3/exoplayer/audio/g0$a;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/g0$a;->c()J

    .line 6
    move-result-wide v4

    .line 7
    invoke-direct/range {p0 .. p3}, Landroidx/media3/exoplayer/audio/g0;->b(JF)J

    .line 10
    move-result-wide v0

    .line 11
    sub-long v2, v4, p1

    .line 13
    invoke-static {v2, v3}, Ljava/lang/Math;->abs(J)J

    .line 16
    move-result-wide v2

    .line 17
    const-wide/32 v6, 0x4c4b40

    .line 20
    cmp-long p3, v2, v6

    .line 22
    const/4 v10, 0x4

    .line 23
    if-lez p3, :cond_0

    .line 25
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/g0;->c:Landroidx/media3/exoplayer/audio/f1$a;

    .line 27
    iget-object p3, p0, Landroidx/media3/exoplayer/audio/g0;->a:Landroidx/media3/exoplayer/audio/g0$a;

    .line 29
    invoke-virtual {p3}, Landroidx/media3/exoplayer/audio/g0$a;->b()J

    .line 32
    move-result-wide v2

    .line 33
    move-wide v6, p1

    .line 34
    move-wide v8, p4

    .line 35
    invoke-interface/range {v1 .. v9}, Landroidx/media3/exoplayer/audio/f1$a;->c(JJJJ)V

    .line 38
    invoke-direct {p0, v10}, Landroidx/media3/exoplayer/audio/g0;->k(I)V

    .line 41
    return-void

    .line 42
    :cond_0
    sub-long/2addr v0, p4

    .line 43
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(J)J

    .line 46
    move-result-wide v0

    .line 47
    cmp-long p3, v0, v6

    .line 49
    if-lez p3, :cond_1

    .line 51
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/g0;->c:Landroidx/media3/exoplayer/audio/f1$a;

    .line 53
    iget-object p3, p0, Landroidx/media3/exoplayer/audio/g0;->a:Landroidx/media3/exoplayer/audio/g0$a;

    .line 55
    invoke-virtual {p3}, Landroidx/media3/exoplayer/audio/g0$a;->b()J

    .line 58
    move-result-wide v2

    .line 59
    move-wide v6, p1

    .line 60
    move-wide v8, p4

    .line 61
    invoke-interface/range {v1 .. v9}, Landroidx/media3/exoplayer/audio/f1$a;->b(JJJJ)V

    .line 64
    invoke-direct {p0, v10}, Landroidx/media3/exoplayer/audio/g0;->k(I)V

    .line 67
    return-void

    .line 68
    :cond_1
    iget p1, p0, Landroidx/media3/exoplayer/audio/g0;->d:I

    .line 70
    if-ne p1, v10, :cond_2

    .line 72
    const/4 p1, 0x0

    .line 73
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/g0;->k(I)V

    .line 76
    :cond_2
    return-void
.end method

.method private b(JF)J
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/g0;->a:Landroidx/media3/exoplayer/audio/g0$a;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/g0$a;->b()J

    .line 6
    move-result-wide v2

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/g0;->a:Landroidx/media3/exoplayer/audio/g0$a;

    .line 9
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/g0$a;->c()J

    .line 12
    move-result-wide v4

    .line 13
    move-object v1, p0

    .line 14
    move-wide v6, p1

    .line 15
    move v8, p3

    .line 16
    invoke-direct/range {v1 .. v8}, Landroidx/media3/exoplayer/audio/g0;->c(JJJF)J

    .line 19
    move-result-wide p1

    .line 20
    return-wide p1
.end method

.method private c(JJJF)J
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/audio/g0;->b:I

    .line 3
    invoke-static {p1, p2, v0}, Landroidx/media3/common/util/r1;->k2(JI)J

    .line 6
    move-result-wide p1

    .line 7
    sub-long/2addr p5, p3

    .line 8
    invoke-static {p5, p6, p7}, Landroidx/media3/common/util/r1;->F0(JF)J

    .line 11
    move-result-wide p3

    .line 12
    add-long/2addr p3, p1

    .line 13
    return-wide p3
.end method

.method private g(JF)Z
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/g0;->a:Landroidx/media3/exoplayer/audio/g0$a;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/g0$a;->b()J

    .line 6
    move-result-wide v0

    .line 7
    iget-wide v3, p0, Landroidx/media3/exoplayer/audio/g0;->h:J

    .line 9
    cmp-long v0, v0, v3

    .line 11
    const/4 v1, 0x0

    .line 12
    if-gtz v0, :cond_0

    .line 14
    return v1

    .line 15
    :cond_0
    iget-wide v5, p0, Landroidx/media3/exoplayer/audio/g0;->i:J

    .line 17
    move-object v2, p0

    .line 18
    move-wide v7, p1

    .line 19
    move v9, p3

    .line 20
    invoke-direct/range {v2 .. v9}, Landroidx/media3/exoplayer/audio/g0;->c(JJJF)J

    .line 23
    move-result-wide p1

    .line 24
    invoke-direct {p0, v7, v8, v9}, Landroidx/media3/exoplayer/audio/g0;->b(JF)J

    .line 27
    move-result-wide v2

    .line 28
    sub-long/2addr v2, p1

    .line 29
    invoke-static {v2, v3}, Ljava/lang/Math;->abs(J)J

    .line 32
    move-result-wide p1

    .line 33
    const-wide/16 v2, 0x3e8

    .line 35
    cmp-long p1, p1, v2

    .line 37
    if-gez p1, :cond_1

    .line 39
    const/4 p1, 0x1

    .line 40
    return p1

    .line 41
    :cond_1
    return v1
.end method

.method private k(I)V
    .locals 6

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/audio/g0;->d:I

    .line 3
    const-wide/16 v0, 0x2710

    .line 5
    if-eqz p1, :cond_3

    .line 7
    const/4 v2, 0x1

    .line 8
    if-eq p1, v2, :cond_2

    .line 10
    const/4 v0, 0x2

    .line 11
    if-eq p1, v0, :cond_1

    .line 13
    const/4 v0, 0x3

    .line 14
    if-eq p1, v0, :cond_1

    .line 16
    const/4 v0, 0x4

    .line 17
    if-ne p1, v0, :cond_0

    .line 19
    const-wide/32 v0, 0x7a120

    .line 22
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/g0;->f:J

    .line 24
    return-void

    .line 25
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 27
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 30
    throw p1

    .line 31
    :cond_1
    const-wide/32 v0, 0x989680

    .line 34
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/g0;->f:J

    .line 36
    return-void

    .line 37
    :cond_2
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/g0;->f:J

    .line 39
    return-void

    .line 40
    :cond_3
    const-wide/16 v2, 0x0

    .line 42
    iput-wide v2, p0, Landroidx/media3/exoplayer/audio/g0;->g:J

    .line 44
    const-wide/16 v2, -0x1

    .line 46
    iput-wide v2, p0, Landroidx/media3/exoplayer/audio/g0;->h:J

    .line 48
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 53
    iput-wide v2, p0, Landroidx/media3/exoplayer/audio/g0;->i:J

    .line 55
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 58
    move-result-wide v2

    .line 59
    const-wide/16 v4, 0x3e8

    .line 61
    div-long/2addr v2, v4

    .line 62
    iput-wide v2, p0, Landroidx/media3/exoplayer/audio/g0;->e:J

    .line 64
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/g0;->f:J

    .line 66
    return-void
.end method


# virtual methods
.method public d()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/g0;->a:Landroidx/media3/exoplayer/audio/g0$a;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/g0$a;->a()V

    .line 6
    return-void
.end method

.method public e(JF)J
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/audio/g0;->b(JF)J

    .line 4
    move-result-wide p1

    .line 5
    return-wide p1
.end method

.method public f()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/audio/g0;->d:I

    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public h()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/audio/g0;->d:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0

    .line 11
    :cond_1
    :goto_0
    return v1
.end method

.method public i(JFJZ)V
    .locals 4

    .prologue
    .line 1
    if-nez p6, :cond_0

    .line 3
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/g0;->g:J

    .line 5
    sub-long v0, p1, v0

    .line 7
    iget-wide v2, p0, Landroidx/media3/exoplayer/audio/g0;->f:J

    .line 9
    cmp-long p6, v0, v2

    .line 11
    if-gez p6, :cond_0

    .line 13
    move-object p1, p0

    .line 14
    goto/16 :goto_0

    .line 16
    :cond_0
    iput-wide p1, p0, Landroidx/media3/exoplayer/audio/g0;->g:J

    .line 18
    iget-object p6, p0, Landroidx/media3/exoplayer/audio/g0;->a:Landroidx/media3/exoplayer/audio/g0$a;

    .line 20
    invoke-virtual {p6}, Landroidx/media3/exoplayer/audio/g0$a;->d()Z

    .line 23
    move-result p6

    .line 24
    if-eqz p6, :cond_1

    .line 26
    invoke-direct/range {p0 .. p5}, Landroidx/media3/exoplayer/audio/g0;->a(JFJ)V

    .line 29
    :cond_1
    move p4, p3

    .line 30
    move-wide p2, p1

    .line 31
    move-object p1, p0

    .line 32
    iget p5, p1, Landroidx/media3/exoplayer/audio/g0;->d:I

    .line 34
    const/4 v0, 0x1

    .line 35
    const/4 v1, 0x3

    .line 36
    if-eqz p5, :cond_9

    .line 38
    const/4 v2, 0x2

    .line 39
    const/4 v3, 0x0

    .line 40
    if-eq p5, v0, :cond_5

    .line 42
    if-eq p5, v2, :cond_4

    .line 44
    if-eq p5, v1, :cond_3

    .line 46
    const/4 p2, 0x4

    .line 47
    if-ne p5, p2, :cond_2

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 52
    invoke-direct {p2}, Ljava/lang/IllegalStateException;-><init>()V

    .line 55
    throw p2

    .line 56
    :cond_3
    if-eqz p6, :cond_b

    .line 58
    invoke-direct {p0, v3}, Landroidx/media3/exoplayer/audio/g0;->k(I)V

    .line 61
    return-void

    .line 62
    :cond_4
    if-nez p6, :cond_b

    .line 64
    invoke-direct {p0, v3}, Landroidx/media3/exoplayer/audio/g0;->k(I)V

    .line 67
    return-void

    .line 68
    :cond_5
    if-eqz p6, :cond_8

    .line 70
    invoke-direct {p0, p2, p3, p4}, Landroidx/media3/exoplayer/audio/g0;->g(JF)Z

    .line 73
    move-result p4

    .line 74
    if-eqz p4, :cond_6

    .line 76
    invoke-direct {p0, v2}, Landroidx/media3/exoplayer/audio/g0;->k(I)V

    .line 79
    return-void

    .line 80
    :cond_6
    iget-wide p4, p1, Landroidx/media3/exoplayer/audio/g0;->e:J

    .line 82
    sub-long/2addr p2, p4

    .line 83
    const-wide/32 p4, 0x1e8480

    .line 86
    cmp-long p2, p2, p4

    .line 88
    if-lez p2, :cond_7

    .line 90
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/audio/g0;->k(I)V

    .line 93
    return-void

    .line 94
    :cond_7
    iget-object p2, p1, Landroidx/media3/exoplayer/audio/g0;->a:Landroidx/media3/exoplayer/audio/g0$a;

    .line 96
    invoke-virtual {p2}, Landroidx/media3/exoplayer/audio/g0$a;->b()J

    .line 99
    move-result-wide p2

    .line 100
    iput-wide p2, p1, Landroidx/media3/exoplayer/audio/g0;->h:J

    .line 102
    iget-object p2, p1, Landroidx/media3/exoplayer/audio/g0;->a:Landroidx/media3/exoplayer/audio/g0$a;

    .line 104
    invoke-virtual {p2}, Landroidx/media3/exoplayer/audio/g0$a;->c()J

    .line 107
    move-result-wide p2

    .line 108
    iput-wide p2, p1, Landroidx/media3/exoplayer/audio/g0;->i:J

    .line 110
    return-void

    .line 111
    :cond_8
    invoke-direct {p0, v3}, Landroidx/media3/exoplayer/audio/g0;->k(I)V

    .line 114
    return-void

    .line 115
    :cond_9
    if-eqz p6, :cond_a

    .line 117
    iget-object p2, p1, Landroidx/media3/exoplayer/audio/g0;->a:Landroidx/media3/exoplayer/audio/g0$a;

    .line 119
    invoke-virtual {p2}, Landroidx/media3/exoplayer/audio/g0$a;->c()J

    .line 122
    move-result-wide p2

    .line 123
    iget-wide p4, p1, Landroidx/media3/exoplayer/audio/g0;->e:J

    .line 125
    cmp-long p2, p2, p4

    .line 127
    if-ltz p2, :cond_b

    .line 129
    iget-object p2, p1, Landroidx/media3/exoplayer/audio/g0;->a:Landroidx/media3/exoplayer/audio/g0$a;

    .line 131
    invoke-virtual {p2}, Landroidx/media3/exoplayer/audio/g0$a;->b()J

    .line 134
    move-result-wide p2

    .line 135
    iput-wide p2, p1, Landroidx/media3/exoplayer/audio/g0;->h:J

    .line 137
    iget-object p2, p1, Landroidx/media3/exoplayer/audio/g0;->a:Landroidx/media3/exoplayer/audio/g0$a;

    .line 139
    invoke-virtual {p2}, Landroidx/media3/exoplayer/audio/g0$a;->c()J

    .line 142
    move-result-wide p2

    .line 143
    iput-wide p2, p1, Landroidx/media3/exoplayer/audio/g0;->i:J

    .line 145
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/audio/g0;->k(I)V

    .line 148
    return-void

    .line 149
    :cond_a
    iget-wide p4, p1, Landroidx/media3/exoplayer/audio/g0;->e:J

    .line 151
    sub-long/2addr p2, p4

    .line 152
    const-wide/32 p4, 0x7a120

    .line 155
    cmp-long p2, p2, p4

    .line 157
    if-lez p2, :cond_b

    .line 159
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/audio/g0;->k(I)V

    .line 162
    :cond_b
    :goto_0
    return-void
.end method

.method public j()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/audio/g0;->k(I)V

    .line 5
    return-void
.end method
