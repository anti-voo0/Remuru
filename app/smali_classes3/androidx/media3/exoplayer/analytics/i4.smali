.class public final Landroidx/media3/exoplayer/analytics/i4;
.super Ljava/lang/Object;
.source "PlaybackStatsListener.java"

# interfaces
.implements Landroidx/media3/exoplayer/analytics/b;
.implements Landroidx/media3/exoplayer/analytics/g4$a;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/analytics/i4$a;,
        Landroidx/media3/exoplayer/analytics/i4$b;
    }
.end annotation


# instance fields
.field private A0:J

.field private B0:J

.field private C0:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private D0:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private E0:Landroidx/media3/common/b5;

.field private final o0:Landroidx/media3/exoplayer/analytics/g4;

.field private final p0:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/media3/exoplayer/analytics/i4$b;",
            ">;"
        }
    .end annotation
.end field

.field private final q0:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/media3/exoplayer/analytics/b$b;",
            ">;"
        }
    .end annotation
.end field

.field private final r0:Landroidx/media3/exoplayer/analytics/i4$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final s0:Z

.field private final t0:Landroidx/media3/common/o4$b;

.field private u0:Landroidx/media3/exoplayer/analytics/h4;

.field private v0:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private w0:J

.field private x0:I

.field private y0:I

.field private z0:Ljava/lang/Exception;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZLandroidx/media3/exoplayer/analytics/i4$a;)V
    .locals 0
    .param p2    # Landroidx/media3/exoplayer/analytics/i4$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p2, p0, Landroidx/media3/exoplayer/analytics/i4;->r0:Landroidx/media3/exoplayer/analytics/i4$a;

    .line 6
    iput-boolean p1, p0, Landroidx/media3/exoplayer/analytics/i4;->s0:Z

    .line 8
    new-instance p1, Landroidx/media3/exoplayer/analytics/y1;

    .line 10
    invoke-direct {p1}, Landroidx/media3/exoplayer/analytics/y1;-><init>()V

    .line 13
    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/i4;->o0:Landroidx/media3/exoplayer/analytics/g4;

    .line 15
    new-instance p2, Ljava/util/HashMap;

    .line 17
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 20
    iput-object p2, p0, Landroidx/media3/exoplayer/analytics/i4;->p0:Ljava/util/Map;

    .line 22
    new-instance p2, Ljava/util/HashMap;

    .line 24
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 27
    iput-object p2, p0, Landroidx/media3/exoplayer/analytics/i4;->q0:Ljava/util/Map;

    .line 29
    sget-object p2, Landroidx/media3/exoplayer/analytics/h4;->e0:Landroidx/media3/exoplayer/analytics/h4;

    .line 31
    iput-object p2, p0, Landroidx/media3/exoplayer/analytics/i4;->u0:Landroidx/media3/exoplayer/analytics/h4;

    .line 33
    new-instance p2, Landroidx/media3/common/o4$b;

    .line 35
    invoke-direct {p2}, Landroidx/media3/common/o4$b;-><init>()V

    .line 38
    iput-object p2, p0, Landroidx/media3/exoplayer/analytics/i4;->t0:Landroidx/media3/common/o4$b;

    .line 40
    sget-object p2, Landroidx/media3/common/b5;->h:Landroidx/media3/common/b5;

    .line 42
    iput-object p2, p0, Landroidx/media3/exoplayer/analytics/i4;->E0:Landroidx/media3/common/b5;

    .line 44
    invoke-virtual {p1, p0}, Landroidx/media3/exoplayer/analytics/y1;->b(Landroidx/media3/exoplayer/analytics/g4$a;)V

    .line 47
    return-void
.end method

.method private F0(Landroidx/media3/exoplayer/analytics/b$c;Ljava/lang/String;)Landroid/util/Pair;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/analytics/b$c;",
            "Ljava/lang/String;",
            ")",
            "Landroid/util/Pair<",
            "Landroidx/media3/exoplayer/analytics/b$b;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    move v5, v4

    .line 10
    :goto_0
    invoke-virtual {v1}, Landroidx/media3/exoplayer/analytics/b$c;->e()I

    .line 13
    move-result v6

    .line 14
    if-ge v4, v6, :cond_3

    .line 16
    invoke-virtual {v1, v4}, Landroidx/media3/exoplayer/analytics/b$c;->c(I)I

    .line 19
    move-result v6

    .line 20
    invoke-virtual {v1, v6}, Landroidx/media3/exoplayer/analytics/b$c;->d(I)Landroidx/media3/exoplayer/analytics/b$b;

    .line 23
    move-result-object v6

    .line 24
    iget-object v7, v0, Landroidx/media3/exoplayer/analytics/i4;->o0:Landroidx/media3/exoplayer/analytics/g4;

    .line 26
    invoke-interface {v7, v6, v2}, Landroidx/media3/exoplayer/analytics/g4;->f(Landroidx/media3/exoplayer/analytics/b$b;Ljava/lang/String;)Z

    .line 29
    move-result v7

    .line 30
    if-eqz v3, :cond_1

    .line 32
    if-eqz v7, :cond_0

    .line 34
    if-eqz v5, :cond_1

    .line 36
    :cond_0
    if-ne v7, v5, :cond_2

    .line 38
    iget-wide v8, v6, Landroidx/media3/exoplayer/analytics/b$b;->a:J

    .line 40
    iget-wide v10, v3, Landroidx/media3/exoplayer/analytics/b$b;->a:J

    .line 42
    cmp-long v8, v8, v10

    .line 44
    if-lez v8, :cond_2

    .line 46
    :cond_1
    move-object v3, v6

    .line 47
    move v5, v7

    .line 48
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 50
    goto :goto_0

    .line 51
    :cond_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    if-nez v5, :cond_5

    .line 56
    iget-object v1, v3, Landroidx/media3/exoplayer/analytics/b$b;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 58
    if-eqz v1, :cond_5

    .line 60
    invoke-virtual {v1}, Landroidx/media3/exoplayer/source/s0$b;->c()Z

    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_5

    .line 66
    iget-object v1, v3, Landroidx/media3/exoplayer/analytics/b$b;->b:Landroidx/media3/common/o4;

    .line 68
    iget-object v4, v3, Landroidx/media3/exoplayer/analytics/b$b;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 70
    iget-object v4, v4, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 72
    iget-object v5, v0, Landroidx/media3/exoplayer/analytics/i4;->t0:Landroidx/media3/common/o4$b;

    .line 74
    invoke-virtual {v1, v4, v5}, Landroidx/media3/common/o4;->o(Ljava/lang/Object;Landroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 77
    move-result-object v1

    .line 78
    iget-object v4, v3, Landroidx/media3/exoplayer/analytics/b$b;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 80
    iget v4, v4, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 82
    invoke-virtual {v1, v4}, Landroidx/media3/common/o4$b;->h(I)J

    .line 85
    move-result-wide v4

    .line 86
    const-wide/high16 v6, -0x8000000000000000L

    .line 88
    cmp-long v1, v4, v6

    .line 90
    if-nez v1, :cond_4

    .line 92
    iget-object v1, v0, Landroidx/media3/exoplayer/analytics/i4;->t0:Landroidx/media3/common/o4$b;

    .line 94
    iget-wide v4, v1, Landroidx/media3/common/o4$b;->d:J

    .line 96
    :cond_4
    iget-object v1, v0, Landroidx/media3/exoplayer/analytics/i4;->t0:Landroidx/media3/common/o4$b;

    .line 98
    iget-wide v6, v1, Landroidx/media3/common/o4$b;->e:J

    .line 100
    add-long/2addr v4, v6

    .line 101
    new-instance v6, Landroidx/media3/exoplayer/analytics/b$b;

    .line 103
    iget-wide v7, v3, Landroidx/media3/exoplayer/analytics/b$b;->a:J

    .line 105
    iget-object v9, v3, Landroidx/media3/exoplayer/analytics/b$b;->b:Landroidx/media3/common/o4;

    .line 107
    iget v10, v3, Landroidx/media3/exoplayer/analytics/b$b;->c:I

    .line 109
    new-instance v11, Landroidx/media3/exoplayer/source/s0$b;

    .line 111
    iget-object v1, v3, Landroidx/media3/exoplayer/analytics/b$b;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 113
    iget-object v12, v1, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 115
    iget-wide v13, v1, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 117
    iget v1, v1, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 119
    invoke-direct {v11, v12, v13, v14, v1}, Landroidx/media3/exoplayer/source/s0$b;-><init>(Ljava/lang/Object;JI)V

    .line 122
    invoke-static {v4, v5}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 125
    move-result-wide v12

    .line 126
    iget-object v14, v3, Landroidx/media3/exoplayer/analytics/b$b;->b:Landroidx/media3/common/o4;

    .line 128
    iget v15, v3, Landroidx/media3/exoplayer/analytics/b$b;->g:I

    .line 130
    iget-object v1, v3, Landroidx/media3/exoplayer/analytics/b$b;->h:Landroidx/media3/exoplayer/source/s0$b;

    .line 132
    iget-wide v4, v3, Landroidx/media3/exoplayer/analytics/b$b;->i:J

    .line 134
    move-wide/from16 v17, v4

    .line 136
    iget-wide v3, v3, Landroidx/media3/exoplayer/analytics/b$b;->j:J

    .line 138
    move-object/from16 v16, v1

    .line 140
    move-wide/from16 v19, v3

    .line 142
    invoke-direct/range {v6 .. v20}, Landroidx/media3/exoplayer/analytics/b$b;-><init>(JLandroidx/media3/common/o4;ILandroidx/media3/exoplayer/source/s0$b;JLandroidx/media3/common/o4;ILandroidx/media3/exoplayer/source/s0$b;JJ)V

    .line 145
    iget-object v1, v0, Landroidx/media3/exoplayer/analytics/i4;->o0:Landroidx/media3/exoplayer/analytics/g4;

    .line 147
    invoke-interface {v1, v6, v2}, Landroidx/media3/exoplayer/analytics/g4;->f(Landroidx/media3/exoplayer/analytics/b$b;Ljava/lang/String;)Z

    .line 150
    move-result v5

    .line 151
    move-object v3, v6

    .line 152
    :cond_5
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 155
    move-result-object v1

    .line 156
    invoke-static {v3, v1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 159
    move-result-object v1

    .line 160
    return-object v1
.end method

.method private I0(Landroidx/media3/exoplayer/analytics/b$c;Ljava/lang/String;I)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1, p3}, Landroidx/media3/exoplayer/analytics/b$c;->a(I)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/i4;->o0:Landroidx/media3/exoplayer/analytics/g4;

    .line 9
    invoke-virtual {p1, p3}, Landroidx/media3/exoplayer/analytics/b$c;->d(I)Landroidx/media3/exoplayer/analytics/b$b;

    .line 12
    move-result-object p1

    .line 13
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/analytics/g4;->f(Landroidx/media3/exoplayer/analytics/b$b;Ljava/lang/String;)Z

    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 19
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    return p1
.end method

.method private J0(Landroidx/media3/exoplayer/analytics/b$c;)V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p1}, Landroidx/media3/exoplayer/analytics/b$c;->e()I

    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_2

    .line 8
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/analytics/b$c;->c(I)I

    .line 11
    move-result v1

    .line 12
    invoke-virtual {p1, v1}, Landroidx/media3/exoplayer/analytics/b$c;->d(I)Landroidx/media3/exoplayer/analytics/b$b;

    .line 15
    move-result-object v2

    .line 16
    if-nez v1, :cond_0

    .line 18
    iget-object v1, p0, Landroidx/media3/exoplayer/analytics/i4;->o0:Landroidx/media3/exoplayer/analytics/g4;

    .line 20
    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/analytics/g4;->g(Landroidx/media3/exoplayer/analytics/b$b;)V

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    const/16 v3, 0xb

    .line 26
    if-ne v1, v3, :cond_1

    .line 28
    iget-object v1, p0, Landroidx/media3/exoplayer/analytics/i4;->o0:Landroidx/media3/exoplayer/analytics/g4;

    .line 30
    iget v3, p0, Landroidx/media3/exoplayer/analytics/i4;->x0:I

    .line 32
    invoke-interface {v1, v2, v3}, Landroidx/media3/exoplayer/analytics/g4;->c(Landroidx/media3/exoplayer/analytics/b$b;I)V

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    iget-object v1, p0, Landroidx/media3/exoplayer/analytics/i4;->o0:Landroidx/media3/exoplayer/analytics/g4;

    .line 38
    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/analytics/g4;->a(Landroidx/media3/exoplayer/analytics/b$b;)V

    .line 41
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    return-void
.end method


# virtual methods
.method public B0(Landroidx/media3/exoplayer/analytics/b$b;Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/analytics/i4$b;

    .line 3
    iget-boolean v1, p0, Landroidx/media3/exoplayer/analytics/i4;->s0:Z

    .line 5
    invoke-direct {v0, v1, p1}, Landroidx/media3/exoplayer/analytics/i4$b;-><init>(ZLandroidx/media3/exoplayer/analytics/b$b;)V

    .line 8
    iget-object v1, p0, Landroidx/media3/exoplayer/analytics/i4;->p0:Ljava/util/Map;

    .line 10
    invoke-interface {v1, p2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/i4;->q0:Ljava/util/Map;

    .line 15
    invoke-interface {v0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    return-void
.end method

.method public C(Landroidx/media3/exoplayer/analytics/b$b;IJ)V
    .locals 0

    .prologue
    .line 1
    iput p2, p0, Landroidx/media3/exoplayer/analytics/i4;->y0:I

    .line 3
    return-void
.end method

.method public D0(Landroidx/media3/exoplayer/analytics/b$b;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/i4;->p0:Ljava/util/Map;

    .line 3
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/media3/exoplayer/analytics/i4$b;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-virtual {p1}, Landroidx/media3/exoplayer/analytics/i4$b;->o()V

    .line 15
    return-void
.end method

.method public G(Landroidx/media3/exoplayer/analytics/b$b;Ljava/lang/String;Z)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/i4;->p0:Ljava/util/Map;

    .line 3
    invoke-interface {v0, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/media3/exoplayer/analytics/i4$b;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    iget-object v1, p0, Landroidx/media3/exoplayer/analytics/i4;->q0:Ljava/util/Map;

    .line 14
    invoke-interface {v1, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Landroidx/media3/exoplayer/analytics/b$b;

    .line 20
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    iget-object v2, p0, Landroidx/media3/exoplayer/analytics/i4;->v0:Ljava/lang/String;

    .line 25
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    move-result p2

    .line 29
    if-eqz p2, :cond_0

    .line 31
    iget-wide v2, p0, Landroidx/media3/exoplayer/analytics/i4;->w0:J

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 39
    :goto_0
    invoke-virtual {v0, p1, p3, v2, v3}, Landroidx/media3/exoplayer/analytics/i4$b;->n(Landroidx/media3/exoplayer/analytics/b$b;ZJ)V

    .line 42
    const/4 p1, 0x1

    .line 43
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/analytics/i4$b;->a(Z)Landroidx/media3/exoplayer/analytics/h4;

    .line 46
    move-result-object p1

    .line 47
    iget-object p2, p0, Landroidx/media3/exoplayer/analytics/i4;->u0:Landroidx/media3/exoplayer/analytics/h4;

    .line 49
    filled-new-array {p2, p1}, [Landroidx/media3/exoplayer/analytics/h4;

    .line 52
    move-result-object p2

    .line 53
    invoke-static {p2}, Landroidx/media3/exoplayer/analytics/h4;->W([Landroidx/media3/exoplayer/analytics/h4;)Landroidx/media3/exoplayer/analytics/h4;

    .line 56
    move-result-object p2

    .line 57
    iput-object p2, p0, Landroidx/media3/exoplayer/analytics/i4;->u0:Landroidx/media3/exoplayer/analytics/h4;

    .line 59
    iget-object p2, p0, Landroidx/media3/exoplayer/analytics/i4;->r0:Landroidx/media3/exoplayer/analytics/i4$a;

    .line 61
    if-eqz p2, :cond_1

    .line 63
    invoke-interface {p2, v1, p1}, Landroidx/media3/exoplayer/analytics/i4$a;->a(Landroidx/media3/exoplayer/analytics/b$b;Landroidx/media3/exoplayer/analytics/h4;)V

    .line 66
    :cond_1
    return-void
.end method

.method public G0()Landroidx/media3/exoplayer/analytics/h4;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/i4;->p0:Ljava/util/Map;

    .line 3
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    add-int/2addr v0, v1

    .line 9
    new-array v0, v0, [Landroidx/media3/exoplayer/analytics/h4;

    .line 11
    iget-object v2, p0, Landroidx/media3/exoplayer/analytics/i4;->u0:Landroidx/media3/exoplayer/analytics/h4;

    .line 13
    const/4 v3, 0x0

    .line 14
    aput-object v2, v0, v3

    .line 16
    iget-object v2, p0, Landroidx/media3/exoplayer/analytics/i4;->p0:Ljava/util/Map;

    .line 18
    invoke-interface {v2}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 21
    move-result-object v2

    .line 22
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 25
    move-result-object v2

    .line 26
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_0

    .line 32
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    move-result-object v4

    .line 36
    check-cast v4, Landroidx/media3/exoplayer/analytics/i4$b;

    .line 38
    add-int/lit8 v5, v1, 0x1

    .line 40
    invoke-virtual {v4, v3}, Landroidx/media3/exoplayer/analytics/i4$b;->a(Z)Landroidx/media3/exoplayer/analytics/h4;

    .line 43
    move-result-object v4

    .line 44
    aput-object v4, v0, v1

    .line 46
    move v1, v5

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    invoke-static {v0}, Landroidx/media3/exoplayer/analytics/h4;->W([Landroidx/media3/exoplayer/analytics/h4;)Landroidx/media3/exoplayer/analytics/h4;

    .line 51
    move-result-object v0

    .line 52
    return-object v0
.end method

.method public H(Landroidx/media3/exoplayer/analytics/b$b;Landroidx/media3/common/b5;)V
    .locals 0

    .prologue
    .line 1
    iput-object p2, p0, Landroidx/media3/exoplayer/analytics/i4;->E0:Landroidx/media3/common/b5;

    .line 3
    return-void
.end method

.method public H0()Landroidx/media3/exoplayer/analytics/h4;
    .locals 3
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/i4;->o0:Landroidx/media3/exoplayer/analytics/g4;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/analytics/g4;->d()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 10
    move-object v0, v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v2, p0, Landroidx/media3/exoplayer/analytics/i4;->p0:Ljava/util/Map;

    .line 14
    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Landroidx/media3/exoplayer/analytics/i4$b;

    .line 20
    :goto_0
    if-nez v0, :cond_1

    .line 22
    return-object v1

    .line 23
    :cond_1
    const/4 v1, 0x0

    .line 24
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/analytics/i4$b;->a(Z)Landroidx/media3/exoplayer/analytics/h4;

    .line 27
    move-result-object v0

    .line 28
    return-object v0
.end method

.method public K(Landroidx/media3/exoplayer/analytics/b$b;Landroidx/media3/exoplayer/source/g0;)V
    .locals 1

    .prologue
    .line 1
    iget p1, p2, Landroidx/media3/exoplayer/source/g0;->b:I

    .line 3
    const/4 v0, 0x2

    .line 4
    if-eq p1, v0, :cond_2

    .line 6
    if-nez p1, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    if-ne p1, v0, :cond_1

    .line 12
    iget-object p1, p2, Landroidx/media3/exoplayer/source/g0;->c:Landroidx/media3/common/m0;

    .line 14
    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/i4;->D0:Landroidx/media3/common/m0;

    .line 16
    :cond_1
    return-void

    .line 17
    :cond_2
    :goto_0
    iget-object p1, p2, Landroidx/media3/exoplayer/source/g0;->c:Landroidx/media3/common/m0;

    .line 19
    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/i4;->C0:Landroidx/media3/common/m0;

    .line 21
    return-void
.end method

.method public L(Landroidx/media3/common/m1;Landroidx/media3/exoplayer/analytics/b$c;)V
    .locals 27

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p2

    .line 5
    invoke-virtual {v1}, Landroidx/media3/exoplayer/analytics/b$c;->e()I

    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 11
    goto/16 :goto_c

    .line 13
    :cond_0
    invoke-direct {v0, v1}, Landroidx/media3/exoplayer/analytics/i4;->J0(Landroidx/media3/exoplayer/analytics/b$c;)V

    .line 16
    iget-object v2, v0, Landroidx/media3/exoplayer/analytics/i4;->p0:Ljava/util/Map;

    .line 18
    invoke-interface {v2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 21
    move-result-object v2

    .line 22
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 25
    move-result-object v2

    .line 26
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_c

    .line 32
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    move-result-object v3

    .line 36
    check-cast v3, Ljava/lang/String;

    .line 38
    invoke-direct {v0, v1, v3}, Landroidx/media3/exoplayer/analytics/i4;->F0(Landroidx/media3/exoplayer/analytics/b$c;Ljava/lang/String;)Landroid/util/Pair;

    .line 41
    move-result-object v5

    .line 42
    iget-object v6, v0, Landroidx/media3/exoplayer/analytics/i4;->p0:Ljava/util/Map;

    .line 44
    invoke-interface {v6, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    move-result-object v6

    .line 48
    move-object v7, v6

    .line 49
    check-cast v7, Landroidx/media3/exoplayer/analytics/i4$b;

    .line 51
    const/16 v6, 0xb

    .line 53
    invoke-direct {v0, v1, v3, v6}, Landroidx/media3/exoplayer/analytics/i4;->I0(Landroidx/media3/exoplayer/analytics/b$c;Ljava/lang/String;I)Z

    .line 56
    move-result v13

    .line 57
    const/16 v6, 0x3fa

    .line 59
    invoke-direct {v0, v1, v3, v6}, Landroidx/media3/exoplayer/analytics/i4;->I0(Landroidx/media3/exoplayer/analytics/b$c;Ljava/lang/String;I)Z

    .line 62
    move-result v6

    .line 63
    const/16 v8, 0x3f3

    .line 65
    invoke-direct {v0, v1, v3, v8}, Landroidx/media3/exoplayer/analytics/i4;->I0(Landroidx/media3/exoplayer/analytics/b$c;Ljava/lang/String;I)Z

    .line 68
    move-result v15

    .line 69
    const/16 v8, 0x3e8

    .line 71
    invoke-direct {v0, v1, v3, v8}, Landroidx/media3/exoplayer/analytics/i4;->I0(Landroidx/media3/exoplayer/analytics/b$c;Ljava/lang/String;I)Z

    .line 74
    move-result v16

    .line 75
    const/16 v8, 0xa

    .line 77
    invoke-direct {v0, v1, v3, v8}, Landroidx/media3/exoplayer/analytics/i4;->I0(Landroidx/media3/exoplayer/analytics/b$c;Ljava/lang/String;I)Z

    .line 80
    move-result v8

    .line 81
    const/16 v9, 0x3eb

    .line 83
    invoke-direct {v0, v1, v3, v9}, Landroidx/media3/exoplayer/analytics/i4;->I0(Landroidx/media3/exoplayer/analytics/b$c;Ljava/lang/String;I)Z

    .line 86
    move-result v9

    .line 87
    if-nez v9, :cond_2

    .line 89
    const/16 v9, 0x400

    .line 91
    invoke-direct {v0, v1, v3, v9}, Landroidx/media3/exoplayer/analytics/i4;->I0(Landroidx/media3/exoplayer/analytics/b$c;Ljava/lang/String;I)Z

    .line 94
    move-result v9

    .line 95
    if-eqz v9, :cond_1

    .line 97
    goto :goto_1

    .line 98
    :cond_1
    const/4 v9, 0x0

    .line 99
    goto :goto_2

    .line 100
    :cond_2
    :goto_1
    const/4 v9, 0x1

    .line 101
    :goto_2
    const/16 v11, 0x3ee

    .line 103
    invoke-direct {v0, v1, v3, v11}, Landroidx/media3/exoplayer/analytics/i4;->I0(Landroidx/media3/exoplayer/analytics/b$c;Ljava/lang/String;I)Z

    .line 106
    move-result v11

    .line 107
    const/16 v12, 0x3ec

    .line 109
    invoke-direct {v0, v1, v3, v12}, Landroidx/media3/exoplayer/analytics/i4;->I0(Landroidx/media3/exoplayer/analytics/b$c;Ljava/lang/String;I)Z

    .line 112
    move-result v12

    .line 113
    const/16 v14, 0x19

    .line 115
    invoke-direct {v0, v1, v3, v14}, Landroidx/media3/exoplayer/analytics/i4;->I0(Landroidx/media3/exoplayer/analytics/b$c;Ljava/lang/String;I)Z

    .line 118
    move-result v14

    .line 119
    iget-object v10, v5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 121
    check-cast v10, Landroidx/media3/exoplayer/analytics/b$b;

    .line 123
    iget-object v5, v5, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 125
    check-cast v5, Ljava/lang/Boolean;

    .line 127
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 130
    move-result v5

    .line 131
    iget-object v4, v0, Landroidx/media3/exoplayer/analytics/i4;->v0:Ljava/lang/String;

    .line 133
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    move-result v3

    .line 137
    if-eqz v3, :cond_3

    .line 139
    iget-wide v3, v0, Landroidx/media3/exoplayer/analytics/i4;->w0:J

    .line 141
    goto :goto_3

    .line 142
    :cond_3
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 147
    :goto_3
    if-eqz v6, :cond_4

    .line 149
    iget v6, v0, Landroidx/media3/exoplayer/analytics/i4;->y0:I

    .line 151
    move/from16 v17, v6

    .line 153
    goto :goto_4

    .line 154
    :cond_4
    const/16 v17, 0x0

    .line 156
    :goto_4
    if-eqz v8, :cond_5

    .line 158
    invoke-interface/range {p1 .. p1}, Landroidx/media3/common/m1;->e()Landroidx/media3/common/PlaybackException;

    .line 161
    move-result-object v6

    .line 162
    goto :goto_5

    .line 163
    :cond_5
    const/4 v6, 0x0

    .line 164
    :goto_5
    if-eqz v9, :cond_6

    .line 166
    iget-object v8, v0, Landroidx/media3/exoplayer/analytics/i4;->z0:Ljava/lang/Exception;

    .line 168
    goto :goto_6

    .line 169
    :cond_6
    const/4 v8, 0x0

    .line 170
    :goto_6
    const-wide/16 v19, 0x0

    .line 172
    move-object/from16 v26, v2

    .line 174
    move-wide/from16 v21, v3

    .line 176
    if-eqz v11, :cond_7

    .line 178
    iget-wide v2, v0, Landroidx/media3/exoplayer/analytics/i4;->A0:J

    .line 180
    goto :goto_7

    .line 181
    :cond_7
    move-wide/from16 v2, v19

    .line 183
    :goto_7
    move-wide/from16 v23, v2

    .line 185
    if-eqz v11, :cond_8

    .line 187
    iget-wide v2, v0, Landroidx/media3/exoplayer/analytics/i4;->B0:J

    .line 189
    move-wide/from16 v19, v2

    .line 191
    :cond_8
    if-eqz v12, :cond_9

    .line 193
    iget-object v2, v0, Landroidx/media3/exoplayer/analytics/i4;->C0:Landroidx/media3/common/m0;

    .line 195
    goto :goto_8

    .line 196
    :cond_9
    const/4 v2, 0x0

    .line 197
    :goto_8
    if-eqz v12, :cond_a

    .line 199
    iget-object v3, v0, Landroidx/media3/exoplayer/analytics/i4;->D0:Landroidx/media3/common/m0;

    .line 201
    goto :goto_9

    .line 202
    :cond_a
    const/4 v3, 0x0

    .line 203
    :goto_9
    if-eqz v14, :cond_b

    .line 205
    iget-object v4, v0, Landroidx/media3/exoplayer/analytics/i4;->E0:Landroidx/media3/common/b5;

    .line 207
    move-object/from16 v25, v4

    .line 209
    :goto_a
    move-object/from16 v18, v8

    .line 211
    move-object v9, v10

    .line 212
    move/from16 v14, v17

    .line 214
    move-wide/from16 v11, v21

    .line 216
    move-object/from16 v8, p1

    .line 218
    move v10, v5

    .line 219
    move-object/from16 v17, v6

    .line 221
    move-wide/from16 v21, v19

    .line 223
    move-wide/from16 v19, v23

    .line 225
    move-object/from16 v23, v2

    .line 227
    move-object/from16 v24, v3

    .line 229
    goto :goto_b

    .line 230
    :cond_b
    const/16 v25, 0x0

    .line 232
    goto :goto_a

    .line 233
    :goto_b
    invoke-virtual/range {v7 .. v25}, Landroidx/media3/exoplayer/analytics/i4$b;->m(Landroidx/media3/common/m1;Landroidx/media3/exoplayer/analytics/b$b;ZJZIZZLandroidx/media3/common/PlaybackException;Ljava/lang/Exception;JJLandroidx/media3/common/m0;Landroidx/media3/common/m0;Landroidx/media3/common/b5;)V

    .line 236
    move-object/from16 v2, v26

    .line 238
    goto/16 :goto_0

    .line 240
    :cond_c
    const/4 v2, 0x0

    .line 241
    iput-object v2, v0, Landroidx/media3/exoplayer/analytics/i4;->C0:Landroidx/media3/common/m0;

    .line 243
    iput-object v2, v0, Landroidx/media3/exoplayer/analytics/i4;->D0:Landroidx/media3/common/m0;

    .line 245
    iput-object v2, v0, Landroidx/media3/exoplayer/analytics/i4;->v0:Ljava/lang/String;

    .line 247
    const/16 v2, 0x404

    .line 249
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/analytics/b$c;->a(I)Z

    .line 252
    move-result v3

    .line 253
    if-eqz v3, :cond_d

    .line 255
    iget-object v3, v0, Landroidx/media3/exoplayer/analytics/i4;->o0:Landroidx/media3/exoplayer/analytics/g4;

    .line 257
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/analytics/b$c;->d(I)Landroidx/media3/exoplayer/analytics/b$b;

    .line 260
    move-result-object v1

    .line 261
    invoke-interface {v3, v1}, Landroidx/media3/exoplayer/analytics/g4;->h(Landroidx/media3/exoplayer/analytics/b$b;)V

    .line 264
    :cond_d
    :goto_c
    return-void
.end method

.method public a(Landroidx/media3/exoplayer/analytics/b$b;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/i4;->p0:Ljava/util/Map;

    .line 3
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/media3/exoplayer/analytics/i4$b;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-virtual {p1}, Landroidx/media3/exoplayer/analytics/i4$b;->p()V

    .line 15
    return-void
.end method

.method public d0(Landroidx/media3/exoplayer/analytics/b$b;Landroidx/media3/common/m1$k;Landroidx/media3/common/m1$k;I)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/i4;->v0:Ljava/lang/String;

    .line 3
    if-nez p1, :cond_0

    .line 5
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/i4;->o0:Landroidx/media3/exoplayer/analytics/g4;

    .line 7
    invoke-interface {p1}, Landroidx/media3/exoplayer/analytics/g4;->d()Ljava/lang/String;

    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/i4;->v0:Ljava/lang/String;

    .line 13
    iget-wide p1, p2, Landroidx/media3/common/m1$k;->g:J

    .line 15
    iput-wide p1, p0, Landroidx/media3/exoplayer/analytics/i4;->w0:J

    .line 17
    :cond_0
    iput p4, p0, Landroidx/media3/exoplayer/analytics/i4;->x0:I

    .line 19
    return-void
.end method

.method public f(Landroidx/media3/exoplayer/analytics/b$b;IJJ)V
    .locals 0

    .prologue
    .line 1
    int-to-long p1, p2

    .line 2
    iput-wide p1, p0, Landroidx/media3/exoplayer/analytics/i4;->A0:J

    .line 4
    iput-wide p3, p0, Landroidx/media3/exoplayer/analytics/i4;->B0:J

    .line 6
    return-void
.end method

.method public h0(Landroidx/media3/exoplayer/analytics/b$b;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;Ljava/io/IOException;Z)V
    .locals 0

    .prologue
    .line 1
    iput-object p4, p0, Landroidx/media3/exoplayer/analytics/i4;->z0:Ljava/lang/Exception;

    .line 3
    return-void
.end method

.method public k(Landroidx/media3/exoplayer/analytics/b$b;Ljava/lang/Exception;)V
    .locals 0

    .prologue
    .line 1
    iput-object p2, p0, Landroidx/media3/exoplayer/analytics/i4;->z0:Ljava/lang/Exception;

    .line 3
    return-void
.end method
