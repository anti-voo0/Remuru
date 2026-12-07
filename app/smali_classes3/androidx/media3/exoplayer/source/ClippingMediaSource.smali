.class public final Landroidx/media3/exoplayer/source/ClippingMediaSource;
.super Landroidx/media3/exoplayer/source/g2;
.source "ClippingMediaSource.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/ClippingMediaSource$b;,
        Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;,
        Landroidx/media3/exoplayer/source/ClippingMediaSource$c;
    }
.end annotation


# instance fields
.field private final m:J

.field private final n:J

.field private final o:Z

.field private final p:Z

.field private final q:Z

.field private final r:Z

.field private final s:Z

.field private final t:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/media3/exoplayer/source/d;",
            ">;"
        }
    .end annotation
.end field

.field private final u:Landroidx/media3/common/o4$d;

.field private v:Landroidx/media3/exoplayer/source/ClippingMediaSource$c;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private w:Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private x:J

.field private y:J


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/source/ClippingMediaSource$b;)V
    .locals 2

    .prologue
    .line 14
    invoke-static {p1}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->a(Landroidx/media3/exoplayer/source/ClippingMediaSource$b;)Landroidx/media3/exoplayer/source/s0;

    move-result-object v0

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/g2;-><init>(Landroidx/media3/exoplayer/source/s0;)V

    .line 15
    invoke-static {p1}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->b(Landroidx/media3/exoplayer/source/ClippingMediaSource$b;)J

    move-result-wide v0

    iput-wide v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->m:J

    .line 16
    invoke-static {p1}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->c(Landroidx/media3/exoplayer/source/ClippingMediaSource$b;)J

    move-result-wide v0

    iput-wide v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->n:J

    .line 17
    invoke-static {p1}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->d(Landroidx/media3/exoplayer/source/ClippingMediaSource$b;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->o:Z

    .line 18
    invoke-static {p1}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->e(Landroidx/media3/exoplayer/source/ClippingMediaSource$b;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->p:Z

    .line 19
    invoke-static {p1}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->f(Landroidx/media3/exoplayer/source/ClippingMediaSource$b;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->q:Z

    .line 20
    invoke-static {p1}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->g(Landroidx/media3/exoplayer/source/ClippingMediaSource$b;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->r:Z

    .line 21
    invoke-static {p1}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->h(Landroidx/media3/exoplayer/source/ClippingMediaSource$b;)Z

    move-result p1

    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->s:Z

    .line 22
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->t:Ljava/util/ArrayList;

    .line 23
    new-instance p1, Landroidx/media3/common/o4$d;

    invoke-direct {p1}, Landroidx/media3/common/o4$d;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->u:Landroidx/media3/common/o4$d;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/source/ClippingMediaSource$b;Landroidx/media3/exoplayer/source/ClippingMediaSource$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/ClippingMediaSource;-><init>(Landroidx/media3/exoplayer/source/ClippingMediaSource$b;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/exoplayer/source/s0;J)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 6
    new-instance v0, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;

    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;-><init>(Landroidx/media3/exoplayer/source/s0;)V

    invoke-virtual {v0, p2, p3}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->o(J)Landroidx/media3/exoplayer/source/ClippingMediaSource$b;

    const/4 p1, 0x1

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->p(Z)Landroidx/media3/exoplayer/source/ClippingMediaSource$b;

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/ClippingMediaSource;-><init>(Landroidx/media3/exoplayer/source/ClippingMediaSource$b;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/exoplayer/source/s0;JJ)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 2
    new-instance v0, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;

    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;-><init>(Landroidx/media3/exoplayer/source/s0;)V

    .line 3
    invoke-virtual {v0, p2, p3}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->r(J)Landroidx/media3/exoplayer/source/ClippingMediaSource$b;

    .line 4
    invoke-virtual {v0, p4, p5}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->o(J)Landroidx/media3/exoplayer/source/ClippingMediaSource$b;

    .line 5
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/ClippingMediaSource;-><init>(Landroidx/media3/exoplayer/source/ClippingMediaSource$b;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/exoplayer/source/s0;JJZZZ)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 7
    new-instance v0, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;

    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;-><init>(Landroidx/media3/exoplayer/source/s0;)V

    .line 8
    invoke-virtual {v0, p2, p3}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->r(J)Landroidx/media3/exoplayer/source/ClippingMediaSource$b;

    .line 9
    invoke-virtual {v0, p4, p5}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->o(J)Landroidx/media3/exoplayer/source/ClippingMediaSource$b;

    .line 10
    invoke-virtual {v0, p6}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->m(Z)Landroidx/media3/exoplayer/source/ClippingMediaSource$b;

    .line 11
    invoke-virtual {v0, p7}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->j(Z)Landroidx/media3/exoplayer/source/ClippingMediaSource$b;

    .line 12
    invoke-virtual {v0, p8}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->p(Z)Landroidx/media3/exoplayer/source/ClippingMediaSource$b;

    .line 13
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/ClippingMediaSource;-><init>(Landroidx/media3/exoplayer/source/ClippingMediaSource$b;)V

    return-void
.end method

.method private R0(Landroidx/media3/common/o4;)V
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->u:Landroidx/media3/common/o4$d;

    .line 3
    const/4 v1, 0x0

    .line 4
    move-object v3, p1

    .line 5
    invoke-virtual {p1, v1, v0}, Landroidx/media3/common/o4;->w(ILandroidx/media3/common/o4$d;)Landroidx/media3/common/o4$d;

    .line 8
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->u:Landroidx/media3/common/o4$d;

    .line 10
    iget-wide v4, v0, Landroidx/media3/common/o4$d;->p:J

    .line 12
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->v:Landroidx/media3/exoplayer/source/ClippingMediaSource$c;

    .line 14
    const-wide/high16 v6, -0x8000000000000000L

    .line 16
    if-eqz v0, :cond_2

    .line 18
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->t:Ljava/util/ArrayList;

    .line 20
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_2

    .line 26
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->p:Z

    .line 28
    if-eqz v0, :cond_0

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    iget-wide v8, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->x:J

    .line 33
    sub-long/2addr v8, v4

    .line 34
    iget-wide v10, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->n:J

    .line 36
    cmp-long v0, v10, v6

    .line 38
    if-nez v0, :cond_1

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    iget-wide v6, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->y:J

    .line 43
    sub-long/2addr v6, v4

    .line 44
    :goto_0
    move-wide v4, v8

    .line 45
    goto :goto_5

    .line 46
    :cond_2
    :goto_1
    iget-wide v8, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->m:J

    .line 48
    iget-wide v10, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->n:J

    .line 50
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->q:Z

    .line 52
    if-eqz v0, :cond_3

    .line 54
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->u:Landroidx/media3/common/o4$d;

    .line 56
    iget-wide v12, v0, Landroidx/media3/common/o4$d;->l:J

    .line 58
    add-long/2addr v8, v12

    .line 59
    add-long/2addr v12, v10

    .line 60
    goto :goto_2

    .line 61
    :cond_3
    move-wide v12, v10

    .line 62
    :goto_2
    add-long v1, v4, v8

    .line 64
    iput-wide v1, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->x:J

    .line 66
    cmp-long v0, v10, v6

    .line 68
    if-nez v0, :cond_4

    .line 70
    goto :goto_3

    .line 71
    :cond_4
    add-long v6, v4, v12

    .line 73
    :goto_3
    iput-wide v6, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->y:J

    .line 75
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->t:Ljava/util/ArrayList;

    .line 77
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 80
    move-result v0

    .line 81
    const/4 v1, 0x0

    .line 82
    :goto_4
    if-ge v1, v0, :cond_5

    .line 84
    iget-object v2, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->t:Ljava/util/ArrayList;

    .line 86
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 89
    move-result-object v2

    .line 90
    check-cast v2, Landroidx/media3/exoplayer/source/d;

    .line 92
    iget-wide v4, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->x:J

    .line 94
    iget-wide v6, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->y:J

    .line 96
    invoke-virtual {v2, v4, v5, v6, v7}, Landroidx/media3/exoplayer/source/d;->B(JJ)V

    .line 99
    add-int/lit8 v1, v1, 0x1

    .line 101
    goto :goto_4

    .line 102
    :cond_5
    move-wide v6, v12

    .line 103
    goto :goto_0

    .line 104
    :goto_5
    :try_start_0
    new-instance v2, Landroidx/media3/exoplayer/source/ClippingMediaSource$c;

    .line 106
    iget-boolean v8, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->r:Z

    .line 108
    invoke-direct/range {v2 .. v8}, Landroidx/media3/exoplayer/source/ClippingMediaSource$c;-><init>(Landroidx/media3/common/o4;JJZ)V

    .line 111
    iput-object v2, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->v:Landroidx/media3/exoplayer/source/ClippingMediaSource$c;
    :try_end_0
    .catch Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 113
    invoke-virtual {p0, v2}, Landroidx/media3/exoplayer/source/a;->p0(Landroidx/media3/common/o4;)V

    .line 116
    return-void

    .line 117
    :catch_0
    move-exception v0

    .line 118
    iput-object v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->w:Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;

    .line 120
    const/4 v1, 0x0

    .line 121
    :goto_6
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->t:Ljava/util/ArrayList;

    .line 123
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 126
    move-result v0

    .line 127
    if-ge v1, v0, :cond_6

    .line 129
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->t:Ljava/util/ArrayList;

    .line 131
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 134
    move-result-object v0

    .line 135
    check-cast v0, Landroidx/media3/exoplayer/source/d;

    .line 137
    iget-object v2, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->w:Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;

    .line 139
    invoke-virtual {v0, v2}, Landroidx/media3/exoplayer/source/d;->z(Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;)V

    .line 142
    add-int/lit8 v1, v1, 0x1

    .line 144
    goto :goto_6

    .line 145
    :cond_6
    return-void
.end method


# virtual methods
.method public D(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)Landroidx/media3/exoplayer/source/r0;
    .locals 8

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/d;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/g2;->k:Landroidx/media3/exoplayer/source/s0;

    .line 5
    invoke-interface {v1, p1, p2, p3, p4}, Landroidx/media3/exoplayer/source/s0;->D(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)Landroidx/media3/exoplayer/source/r0;

    .line 8
    move-result-object v1

    .line 9
    iget-boolean v2, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->o:Z

    .line 11
    iget-wide v3, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->x:J

    .line 13
    iget-wide v5, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->y:J

    .line 15
    iget-boolean v7, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->s:Z

    .line 17
    invoke-direct/range {v0 .. v7}, Landroidx/media3/exoplayer/source/d;-><init>(Landroidx/media3/exoplayer/source/r0;ZJJZ)V

    .line 20
    iget-object p1, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->t:Ljava/util/ArrayList;

    .line 22
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 25
    return-object v0
.end method

.method protected M0(Landroidx/media3/common/o4;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->w:Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/ClippingMediaSource;->R0(Landroidx/media3/common/o4;)V

    .line 9
    return-void
.end method

.method public R(Landroidx/media3/common/z0;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/g2;->k:Landroidx/media3/exoplayer/source/s0;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/s0;->b()Landroidx/media3/common/z0;

    .line 6
    move-result-object v0

    .line 7
    iget-object v0, v0, Landroidx/media3/common/z0;->f:Landroidx/media3/common/z0$d;

    .line 9
    iget-object v1, p1, Landroidx/media3/common/z0;->f:Landroidx/media3/common/z0$d;

    .line 11
    invoke-virtual {v0, v1}, Landroidx/media3/common/z0$d;->equals(Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/media3/exoplayer/source/g2;->k:Landroidx/media3/exoplayer/source/s0;

    .line 19
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0;->R(Landroidx/media3/common/z0;)Z

    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 25
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    return p1
.end method

.method protected q0()V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/media3/exoplayer/source/f;->q0()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->w:Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;

    .line 7
    iput-object v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->v:Landroidx/media3/exoplayer/source/ClippingMediaSource$c;

    .line 9
    return-void
.end method

.method public r(Landroidx/media3/exoplayer/source/r0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->t:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 10
    iget-object v0, p0, Landroidx/media3/exoplayer/source/g2;->k:Landroidx/media3/exoplayer/source/s0;

    .line 12
    check-cast p1, Landroidx/media3/exoplayer/source/d;

    .line 14
    iget-object p1, p1, Landroidx/media3/exoplayer/source/d;->a:Landroidx/media3/exoplayer/source/r0;

    .line 16
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0;->r(Landroidx/media3/exoplayer/source/r0;)V

    .line 19
    iget-object p1, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->t:Ljava/util/ArrayList;

    .line 21
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 27
    iget-boolean p1, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->p:Z

    .line 29
    if-nez p1, :cond_0

    .line 31
    iget-object p1, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->v:Landroidx/media3/exoplayer/source/ClippingMediaSource$c;

    .line 33
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    iget-object p1, p1, Landroidx/media3/exoplayer/source/a0;->e:Landroidx/media3/common/o4;

    .line 38
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/ClippingMediaSource;->R0(Landroidx/media3/common/o4;)V

    .line 41
    :cond_0
    return-void
.end method

.method public v()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ClippingMediaSource;->w:Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-super {p0}, Landroidx/media3/exoplayer/source/f;->v()V

    .line 8
    return-void

    .line 9
    :cond_0
    throw v0
.end method
