.class public final Landroidx/media3/exoplayer/source/f0;
.super Landroidx/media3/exoplayer/source/g2;
.source "MaskingMediaSource.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/f0$a;,
        Landroidx/media3/exoplayer/source/f0$b;
    }
.end annotation


# instance fields
.field private final m:Z

.field private final n:Landroidx/media3/common/o4$d;

.field private final o:Landroidx/media3/common/o4$b;

.field private p:Landroidx/media3/exoplayer/source/f0$a;

.field private q:Landroidx/media3/exoplayer/source/e0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private r:Z

.field private s:Z

.field private t:Z


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/source/s0;Z)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/g2;-><init>(Landroidx/media3/exoplayer/source/s0;)V

    .line 4
    const/4 v0, 0x1

    .line 5
    if-eqz p2, :cond_0

    .line 7
    invoke-interface {p1}, Landroidx/media3/exoplayer/source/s0;->Q()Z

    .line 10
    move-result p2

    .line 11
    if-eqz p2, :cond_0

    .line 13
    move p2, v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p2, 0x0

    .line 16
    :goto_0
    iput-boolean p2, p0, Landroidx/media3/exoplayer/source/f0;->m:Z

    .line 18
    new-instance p2, Landroidx/media3/common/o4$d;

    .line 20
    invoke-direct {p2}, Landroidx/media3/common/o4$d;-><init>()V

    .line 23
    iput-object p2, p0, Landroidx/media3/exoplayer/source/f0;->n:Landroidx/media3/common/o4$d;

    .line 25
    new-instance p2, Landroidx/media3/common/o4$b;

    .line 27
    invoke-direct {p2}, Landroidx/media3/common/o4$b;-><init>()V

    .line 30
    iput-object p2, p0, Landroidx/media3/exoplayer/source/f0;->o:Landroidx/media3/common/o4$b;

    .line 32
    invoke-interface {p1}, Landroidx/media3/exoplayer/source/s0;->x()Landroidx/media3/common/o4;

    .line 35
    move-result-object p2

    .line 36
    if-eqz p2, :cond_1

    .line 38
    const/4 p1, 0x0

    .line 39
    invoke-static {p2, p1, p1}, Landroidx/media3/exoplayer/source/f0$a;->G(Landroidx/media3/common/o4;Ljava/lang/Object;Ljava/lang/Object;)Landroidx/media3/exoplayer/source/f0$a;

    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, Landroidx/media3/exoplayer/source/f0;->p:Landroidx/media3/exoplayer/source/f0$a;

    .line 45
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/f0;->t:Z

    .line 47
    return-void

    .line 48
    :cond_1
    invoke-interface {p1}, Landroidx/media3/exoplayer/source/s0;->b()Landroidx/media3/common/z0;

    .line 51
    move-result-object p1

    .line 52
    invoke-static {p1}, Landroidx/media3/exoplayer/source/f0$a;->F(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/f0$a;

    .line 55
    move-result-object p1

    .line 56
    iput-object p1, p0, Landroidx/media3/exoplayer/source/f0;->p:Landroidx/media3/exoplayer/source/f0$a;

    .line 58
    return-void
.end method

.method private S0(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/f0;->p:Landroidx/media3/exoplayer/source/f0$a;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/source/f0$a;->D(Landroidx/media3/exoplayer/source/f0$a;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/source/f0;->p:Landroidx/media3/exoplayer/source/f0$a;

    .line 11
    invoke-static {v0}, Landroidx/media3/exoplayer/source/f0$a;->D(Landroidx/media3/exoplayer/source/f0$a;)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    sget-object p1, Landroidx/media3/exoplayer/source/f0$a;->h:Ljava/lang/Object;

    .line 23
    :cond_0
    return-object p1
.end method

.method private T0(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/f0;->p:Landroidx/media3/exoplayer/source/f0$a;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/source/f0$a;->D(Landroidx/media3/exoplayer/source/f0$a;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    sget-object v0, Landroidx/media3/exoplayer/source/f0$a;->h:Ljava/lang/Object;

    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-object p1, p0, Landroidx/media3/exoplayer/source/f0;->p:Landroidx/media3/exoplayer/source/f0$a;

    .line 19
    invoke-static {p1}, Landroidx/media3/exoplayer/source/f0$a;->D(Landroidx/media3/exoplayer/source/f0$a;)Ljava/lang/Object;

    .line 22
    move-result-object p1

    .line 23
    :cond_0
    return-object p1
.end method

.method private V0(J)Z
    .locals 5
    .annotation runtime Lxc/m;
        value = {
            "unpreparedMaskingMediaPeriod"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/f0;->q:Landroidx/media3/exoplayer/source/e0;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/f0;->p:Landroidx/media3/exoplayer/source/f0$a;

    .line 5
    iget-object v2, v0, Landroidx/media3/exoplayer/source/e0;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 7
    iget-object v2, v2, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 9
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/source/f0$a;->i(Ljava/lang/Object;)I

    .line 12
    move-result v1

    .line 13
    const/4 v2, -0x1

    .line 14
    const/4 v3, 0x0

    .line 15
    if-ne v1, v2, :cond_0

    .line 17
    return v3

    .line 18
    :cond_0
    iget-object v2, p0, Landroidx/media3/exoplayer/source/f0;->p:Landroidx/media3/exoplayer/source/f0$a;

    .line 20
    iget-object v4, p0, Landroidx/media3/exoplayer/source/f0;->o:Landroidx/media3/common/o4$b;

    .line 22
    invoke-virtual {v2, v1, v4, v3}, Landroidx/media3/exoplayer/source/f0$a;->n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;

    .line 25
    iget-wide v1, v4, Landroidx/media3/common/o4$b;->d:J

    .line 27
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 32
    cmp-long v3, v1, v3

    .line 34
    if-eqz v3, :cond_1

    .line 36
    cmp-long v3, p1, v1

    .line 38
    if-ltz v3, :cond_1

    .line 40
    const-wide/16 p1, 0x1

    .line 42
    sub-long/2addr v1, p1

    .line 43
    const-wide/16 p1, 0x0

    .line 45
    invoke-static {p1, p2, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 48
    move-result-wide p1

    .line 49
    :cond_1
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/source/e0;->t(J)V

    .line 52
    const/4 p1, 0x1

    .line 53
    return p1
.end method


# virtual methods
.method public bridge synthetic D(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)Landroidx/media3/exoplayer/source/r0;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/source/f0;->R0(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)Landroidx/media3/exoplayer/source/e0;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method protected G0(Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/s0$b;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 3
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/f0;->S0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/source/s0$b;->a(Ljava/lang/Object;)Landroidx/media3/exoplayer/source/s0$b;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public M(Landroidx/media3/common/z0;)V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/f0;->t:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/source/f0;->p:Landroidx/media3/exoplayer/source/f0$a;

    .line 7
    iget-object v1, v0, Landroidx/media3/exoplayer/source/a0;->e:Landroidx/media3/common/o4;

    .line 9
    invoke-static {v1, p1}, Landroidx/media3/exoplayer/source/b2;->D(Landroidx/media3/common/o4;Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/b2;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/source/f0$a;->E(Landroidx/media3/common/o4;)Landroidx/media3/exoplayer/source/f0$a;

    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Landroidx/media3/exoplayer/source/f0;->p:Landroidx/media3/exoplayer/source/f0$a;

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {p1}, Landroidx/media3/exoplayer/source/f0$a;->F(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/f0$a;

    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Landroidx/media3/exoplayer/source/f0;->p:Landroidx/media3/exoplayer/source/f0$a;

    .line 26
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/g2;->k:Landroidx/media3/exoplayer/source/s0;

    .line 28
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0;->M(Landroidx/media3/common/z0;)V

    .line 31
    return-void
.end method

.method protected M0(Landroidx/media3/common/o4;)V
    .locals 14

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/f0;->s:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/source/f0;->p:Landroidx/media3/exoplayer/source/f0$a;

    .line 7
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/f0$a;->E(Landroidx/media3/common/o4;)Landroidx/media3/exoplayer/source/f0$a;

    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Landroidx/media3/exoplayer/source/f0;->p:Landroidx/media3/exoplayer/source/f0$a;

    .line 13
    iget-object p1, p0, Landroidx/media3/exoplayer/source/f0;->q:Landroidx/media3/exoplayer/source/e0;

    .line 15
    if-eqz p1, :cond_5

    .line 17
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/e0;->n()J

    .line 20
    move-result-wide v0

    .line 21
    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/source/f0;->V0(J)Z

    .line 24
    goto/16 :goto_3

    .line 26
    :cond_0
    invoke-virtual {p1}, Landroidx/media3/common/o4;->z()Z

    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_2

    .line 32
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/f0;->t:Z

    .line 34
    if-eqz v0, :cond_1

    .line 36
    iget-object v0, p0, Landroidx/media3/exoplayer/source/f0;->p:Landroidx/media3/exoplayer/source/f0$a;

    .line 38
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/f0$a;->E(Landroidx/media3/common/o4;)Landroidx/media3/exoplayer/source/f0$a;

    .line 41
    move-result-object p1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    sget-object v0, Landroidx/media3/common/o4$d;->q:Ljava/lang/Object;

    .line 45
    sget-object v1, Landroidx/media3/exoplayer/source/f0$a;->h:Ljava/lang/Object;

    .line 47
    invoke-static {p1, v0, v1}, Landroidx/media3/exoplayer/source/f0$a;->G(Landroidx/media3/common/o4;Ljava/lang/Object;Ljava/lang/Object;)Landroidx/media3/exoplayer/source/f0$a;

    .line 50
    move-result-object p1

    .line 51
    :goto_0
    iput-object p1, p0, Landroidx/media3/exoplayer/source/f0;->p:Landroidx/media3/exoplayer/source/f0$a;

    .line 53
    goto/16 :goto_3

    .line 55
    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/source/f0;->n:Landroidx/media3/common/o4$d;

    .line 57
    const/4 v1, 0x0

    .line 58
    invoke-virtual {p1, v1, v0}, Landroidx/media3/common/o4;->w(ILandroidx/media3/common/o4$d;)Landroidx/media3/common/o4$d;

    .line 61
    iget-object v0, p0, Landroidx/media3/exoplayer/source/f0;->n:Landroidx/media3/common/o4$d;

    .line 63
    iget-wide v2, v0, Landroidx/media3/common/o4$d;->l:J

    .line 65
    iget-object v0, v0, Landroidx/media3/common/o4$d;->a:Ljava/lang/Object;

    .line 67
    iget-object v4, p0, Landroidx/media3/exoplayer/source/f0;->q:Landroidx/media3/exoplayer/source/e0;

    .line 69
    if-eqz v4, :cond_3

    .line 71
    invoke-virtual {v4}, Landroidx/media3/exoplayer/source/e0;->o()J

    .line 74
    move-result-wide v4

    .line 75
    iget-object v6, p0, Landroidx/media3/exoplayer/source/f0;->p:Landroidx/media3/exoplayer/source/f0$a;

    .line 77
    iget-object v7, p0, Landroidx/media3/exoplayer/source/f0;->q:Landroidx/media3/exoplayer/source/e0;

    .line 79
    iget-object v7, v7, Landroidx/media3/exoplayer/source/e0;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 81
    iget-object v7, v7, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 83
    iget-object v8, p0, Landroidx/media3/exoplayer/source/f0;->o:Landroidx/media3/common/o4$b;

    .line 85
    invoke-virtual {v6, v7, v8}, Landroidx/media3/exoplayer/source/a0;->o(Ljava/lang/Object;Landroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 88
    iget-object v6, p0, Landroidx/media3/exoplayer/source/f0;->o:Landroidx/media3/common/o4$b;

    .line 90
    iget-wide v6, v6, Landroidx/media3/common/o4$b;->e:J

    .line 92
    add-long/2addr v6, v4

    .line 93
    iget-object v4, p0, Landroidx/media3/exoplayer/source/f0;->p:Landroidx/media3/exoplayer/source/f0$a;

    .line 95
    iget-object v5, p0, Landroidx/media3/exoplayer/source/f0;->n:Landroidx/media3/common/o4$d;

    .line 97
    const-wide/16 v8, 0x0

    .line 99
    invoke-virtual {v4, v1, v5, v8, v9}, Landroidx/media3/exoplayer/source/f0$a;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 102
    iget-wide v4, v5, Landroidx/media3/common/o4$d;->l:J

    .line 104
    cmp-long v1, v6, v4

    .line 106
    if-eqz v1, :cond_3

    .line 108
    move-wide v12, v6

    .line 109
    goto :goto_1

    .line 110
    :cond_3
    move-wide v12, v2

    .line 111
    :goto_1
    iget-object v9, p0, Landroidx/media3/exoplayer/source/f0;->n:Landroidx/media3/common/o4$d;

    .line 113
    iget-object v10, p0, Landroidx/media3/exoplayer/source/f0;->o:Landroidx/media3/common/o4$b;

    .line 115
    const/4 v11, 0x0

    .line 116
    move-object v8, p1

    .line 117
    invoke-virtual/range {v8 .. v13}, Landroidx/media3/common/o4;->s(Landroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;IJ)Landroid/util/Pair;

    .line 120
    move-result-object p1

    .line 121
    iget-object v1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 123
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 125
    check-cast p1, Ljava/lang/Long;

    .line 127
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 130
    move-result-wide v2

    .line 131
    iget-boolean p1, p0, Landroidx/media3/exoplayer/source/f0;->t:Z

    .line 133
    if-eqz p1, :cond_4

    .line 135
    iget-object p1, p0, Landroidx/media3/exoplayer/source/f0;->p:Landroidx/media3/exoplayer/source/f0$a;

    .line 137
    invoke-virtual {p1, v8}, Landroidx/media3/exoplayer/source/f0$a;->E(Landroidx/media3/common/o4;)Landroidx/media3/exoplayer/source/f0$a;

    .line 140
    move-result-object p1

    .line 141
    goto :goto_2

    .line 142
    :cond_4
    invoke-static {v8, v0, v1}, Landroidx/media3/exoplayer/source/f0$a;->G(Landroidx/media3/common/o4;Ljava/lang/Object;Ljava/lang/Object;)Landroidx/media3/exoplayer/source/f0$a;

    .line 145
    move-result-object p1

    .line 146
    :goto_2
    iput-object p1, p0, Landroidx/media3/exoplayer/source/f0;->p:Landroidx/media3/exoplayer/source/f0$a;

    .line 148
    iget-object p1, p0, Landroidx/media3/exoplayer/source/f0;->q:Landroidx/media3/exoplayer/source/e0;

    .line 150
    if-eqz p1, :cond_5

    .line 152
    invoke-direct {p0, v2, v3}, Landroidx/media3/exoplayer/source/f0;->V0(J)Z

    .line 155
    move-result v0

    .line 156
    if-eqz v0, :cond_5

    .line 158
    iget-object p1, p1, Landroidx/media3/exoplayer/source/e0;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 160
    iget-object v0, p1, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 162
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/f0;->T0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    move-result-object v0

    .line 166
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/source/s0$b;->a(Ljava/lang/Object;)Landroidx/media3/exoplayer/source/s0$b;

    .line 169
    move-result-object p1

    .line 170
    goto :goto_4

    .line 171
    :cond_5
    :goto_3
    const/4 p1, 0x0

    .line 172
    :goto_4
    const/4 v0, 0x1

    .line 173
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/f0;->t:Z

    .line 175
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/f0;->s:Z

    .line 177
    iget-object v0, p0, Landroidx/media3/exoplayer/source/f0;->p:Landroidx/media3/exoplayer/source/f0$a;

    .line 179
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/source/a;->p0(Landroidx/media3/common/o4;)V

    .line 182
    if-eqz p1, :cond_6

    .line 184
    iget-object v0, p0, Landroidx/media3/exoplayer/source/f0;->q:Landroidx/media3/exoplayer/source/e0;

    .line 186
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 189
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/e0;->b(Landroidx/media3/exoplayer/source/s0$b;)V

    .line 192
    :cond_6
    return-void
.end method

.method public P0()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/f0;->m:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/f0;->r:Z

    .line 8
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/g2;->O0()V

    .line 11
    :cond_0
    return-void
.end method

.method public R(Landroidx/media3/common/z0;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/g2;->k:Landroidx/media3/exoplayer/source/s0;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0;->R(Landroidx/media3/common/z0;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public R0(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)Landroidx/media3/exoplayer/source/e0;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/e0;

    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/source/e0;-><init>(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)V

    .line 6
    iget-object p2, p0, Landroidx/media3/exoplayer/source/g2;->k:Landroidx/media3/exoplayer/source/s0;

    .line 8
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/source/e0;->y(Landroidx/media3/exoplayer/source/s0;)V

    .line 11
    iget-boolean p2, p0, Landroidx/media3/exoplayer/source/f0;->s:Z

    .line 13
    if-eqz p2, :cond_0

    .line 15
    iget-object p2, p1, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 17
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/source/f0;->T0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    move-result-object p2

    .line 21
    invoke-virtual {p1, p2}, Landroidx/media3/exoplayer/source/s0$b;->a(Ljava/lang/Object;)Landroidx/media3/exoplayer/source/s0$b;

    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/e0;->b(Landroidx/media3/exoplayer/source/s0$b;)V

    .line 28
    return-object v0

    .line 29
    :cond_0
    iput-object v0, p0, Landroidx/media3/exoplayer/source/f0;->q:Landroidx/media3/exoplayer/source/e0;

    .line 31
    iget-boolean p1, p0, Landroidx/media3/exoplayer/source/f0;->r:Z

    .line 33
    if-nez p1, :cond_1

    .line 35
    const/4 p1, 0x1

    .line 36
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/f0;->r:Z

    .line 38
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/g2;->O0()V

    .line 41
    :cond_1
    return-object v0
.end method

.method public U0()Landroidx/media3/common/o4;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/f0;->p:Landroidx/media3/exoplayer/source/f0$a;

    .line 3
    return-object v0
.end method

.method public q0()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/f0;->s:Z

    .line 4
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/f0;->r:Z

    .line 6
    invoke-super {p0}, Landroidx/media3/exoplayer/source/f;->q0()V

    .line 9
    return-void
.end method

.method public r(Landroidx/media3/exoplayer/source/r0;)V
    .locals 1

    .prologue
    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Landroidx/media3/exoplayer/source/e0;

    .line 4
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/e0;->w()V

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/source/f0;->q:Landroidx/media3/exoplayer/source/e0;

    .line 9
    if-ne p1, v0, :cond_0

    .line 11
    const/4 p1, 0x0

    .line 12
    iput-object p1, p0, Landroidx/media3/exoplayer/source/f0;->q:Landroidx/media3/exoplayer/source/e0;

    .line 14
    :cond_0
    return-void
.end method
