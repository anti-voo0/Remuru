.class Landroidx/media3/exoplayer/l5;
.super Ljava/lang/Object;
.source "RendererHolder.java"


# static fields
.field private static final g:Ljava/lang/String;

.field static final h:I = 0x0

.field static final i:I = 0x1

.field static final j:I = 0x2

.field static final k:I = 0x3

.field static final l:I = 0x4

.field static final m:I = 0x1

.field static final n:I = 0x2


# instance fields
.field private final a:Landroidx/media3/exoplayer/h5;

.field private final b:I

.field private final c:Landroidx/media3/exoplayer/h5;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private d:I

.field private e:Z

.field private f:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "RendererHolder"

    sput-object v0, Landroidx/media3/exoplayer/l5;->g:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroidx/media3/exoplayer/h5;Landroidx/media3/exoplayer/h5;I)V
    .locals 0
    .param p2    # Landroidx/media3/exoplayer/h5;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 6
    iput p3, p0, Landroidx/media3/exoplayer/l5;->b:I

    .line 8
    iput-object p2, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 10
    const/4 p1, 0x0

    .line 11
    iput p1, p0, Landroidx/media3/exoplayer/l5;->d:I

    .line 13
    iput-boolean p1, p0, Landroidx/media3/exoplayer/l5;->e:Z

    .line 15
    iput-boolean p1, p0, Landroidx/media3/exoplayer/l5;->f:Z

    .line 17
    return-void
.end method

.method private A()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/l5;->d:I

    .line 3
    const/4 v1, 0x3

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

.method private C(Landroidx/media3/exoplayer/h5;Landroidx/media3/exoplayer/source/q1;Landroidx/media3/exoplayer/i;JZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/exoplayer/l5;->z(Landroidx/media3/exoplayer/h5;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-interface {p1}, Landroidx/media3/exoplayer/h5;->g()Landroidx/media3/exoplayer/source/q1;

    .line 10
    move-result-object v0

    .line 11
    if-eq p2, v0, :cond_0

    .line 13
    invoke-direct {p0, p1, p3}, Landroidx/media3/exoplayer/l5;->d(Landroidx/media3/exoplayer/h5;Landroidx/media3/exoplayer/i;)V

    .line 16
    return-void

    .line 17
    :cond_0
    if-eqz p6, :cond_1

    .line 19
    const/4 p2, 0x1

    .line 20
    invoke-interface {p1, p4, p5, p2}, Landroidx/media3/exoplayer/h5;->v(JZ)V

    .line 23
    :cond_1
    return-void
.end method

.method private E(Z)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 4
    iget-boolean p1, p0, Landroidx/media3/exoplayer/l5;->e:Z

    .line 6
    if-eqz p1, :cond_1

    .line 8
    iget-object p1, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 10
    invoke-interface {p1}, Landroidx/media3/exoplayer/h5;->reset()V

    .line 13
    iput-boolean v0, p0, Landroidx/media3/exoplayer/l5;->e:Z

    .line 15
    return-void

    .line 16
    :cond_0
    iget-boolean p1, p0, Landroidx/media3/exoplayer/l5;->f:Z

    .line 18
    if-eqz p1, :cond_1

    .line 20
    iget-object p1, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 22
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    invoke-interface {p1}, Landroidx/media3/exoplayer/h5;->reset()V

    .line 28
    iput-boolean v0, p0, Landroidx/media3/exoplayer/l5;->f:Z

    .line 30
    :cond_1
    return-void
.end method

.method private K(Landroidx/media3/exoplayer/h5;Landroidx/media3/exoplayer/d4;Landroidx/media3/exoplayer/trackselection/f0;Landroidx/media3/exoplayer/i;)I
    .locals 8
    .param p1    # Landroidx/media3/exoplayer/h5;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_8

    .line 4
    invoke-interface {p1}, Landroidx/media3/exoplayer/h5;->getState()I

    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_8

    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 12
    if-ne p1, v1, :cond_0

    .line 14
    invoke-direct {p0}, Landroidx/media3/exoplayer/l5;->w()Z

    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_8

    .line 20
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 22
    if-ne p1, v1, :cond_1

    .line 24
    invoke-direct {p0}, Landroidx/media3/exoplayer/l5;->A()Z

    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    invoke-interface {p1}, Landroidx/media3/exoplayer/h5;->g()Landroidx/media3/exoplayer/source/q1;

    .line 34
    move-result-object v1

    .line 35
    iget-object v2, p2, Landroidx/media3/exoplayer/d4;->c:[Landroidx/media3/exoplayer/source/q1;

    .line 37
    iget v3, p0, Landroidx/media3/exoplayer/l5;->b:I

    .line 39
    aget-object v2, v2, v3

    .line 41
    const/4 v4, 0x0

    .line 42
    if-eq v1, v2, :cond_2

    .line 44
    move v1, v0

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    move v1, v4

    .line 47
    :goto_0
    invoke-virtual {p3, v3}, Landroidx/media3/exoplayer/trackselection/f0;->c(I)Z

    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_3

    .line 53
    if-nez v1, :cond_3

    .line 55
    goto :goto_1

    .line 56
    :cond_3
    invoke-interface {p1}, Landroidx/media3/exoplayer/h5;->s()Z

    .line 59
    move-result v1

    .line 60
    if-nez v1, :cond_4

    .line 62
    iget-object p3, p3, Landroidx/media3/exoplayer/trackselection/f0;->c:[Landroidx/media3/exoplayer/trackselection/v;

    .line 64
    iget p4, p0, Landroidx/media3/exoplayer/l5;->b:I

    .line 66
    aget-object p3, p3, p4

    .line 68
    invoke-static {p3}, Landroidx/media3/exoplayer/l5;->i(Landroidx/media3/exoplayer/trackselection/v;)[Landroidx/media3/common/m0;

    .line 71
    move-result-object v1

    .line 72
    iget-object p3, p2, Landroidx/media3/exoplayer/d4;->c:[Landroidx/media3/exoplayer/source/q1;

    .line 74
    iget p4, p0, Landroidx/media3/exoplayer/l5;->b:I

    .line 76
    aget-object v2, p3, p4

    .line 78
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    invoke-virtual {p2}, Landroidx/media3/exoplayer/d4;->n()J

    .line 84
    move-result-wide v3

    .line 85
    invoke-virtual {p2}, Landroidx/media3/exoplayer/d4;->m()J

    .line 88
    move-result-wide v5

    .line 89
    iget-object p2, p2, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 91
    iget-object v7, p2, Landroidx/media3/exoplayer/e4;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 93
    move-object v0, p1

    .line 94
    invoke-interface/range {v0 .. v7}, Landroidx/media3/exoplayer/h5;->p([Landroidx/media3/common/m0;Landroidx/media3/exoplayer/source/q1;JJLandroidx/media3/exoplayer/source/s0$b;)V

    .line 97
    const/4 p1, 0x3

    .line 98
    return p1

    .line 99
    :cond_4
    invoke-interface {p1}, Landroidx/media3/exoplayer/h5;->b()Z

    .line 102
    move-result p2

    .line 103
    if-eqz p2, :cond_7

    .line 105
    invoke-direct {p0, p1, p4}, Landroidx/media3/exoplayer/l5;->d(Landroidx/media3/exoplayer/h5;Landroidx/media3/exoplayer/i;)V

    .line 108
    if-eqz v2, :cond_5

    .line 110
    invoke-virtual {p0}, Landroidx/media3/exoplayer/l5;->u()Z

    .line 113
    move-result p2

    .line 114
    if-eqz p2, :cond_8

    .line 116
    :cond_5
    iget-object p2, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 118
    if-ne p1, p2, :cond_6

    .line 120
    move v4, v0

    .line 121
    :cond_6
    invoke-direct {p0, v4}, Landroidx/media3/exoplayer/l5;->E(Z)V

    .line 124
    return v0

    .line 125
    :cond_7
    return v4

    .line 126
    :cond_8
    :goto_1
    return v0
.end method

.method private P(Landroidx/media3/exoplayer/h5;J)V
    .locals 1

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/media3/exoplayer/h5;->G()V

    .line 4
    instance-of v0, p1, Landroidx/media3/exoplayer/text/i;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Landroidx/media3/exoplayer/text/i;

    .line 10
    invoke-virtual {p1, p2, p3}, Landroidx/media3/exoplayer/text/i;->L0(J)V

    .line 13
    :cond_0
    return-void
.end method

.method private b0(Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x11

    .line 3
    if-eqz p1, :cond_0

    .line 5
    iget-object p1, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 12
    invoke-interface {p1, v0, v1}, Landroidx/media3/exoplayer/e5$b;->o(ILjava/lang/Object;)V

    .line 15
    return-void

    .line 16
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 18
    iget-object v1, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 20
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-interface {p1, v0, v1}, Landroidx/media3/exoplayer/e5$b;->o(ILjava/lang/Object;)V

    .line 26
    return-void
.end method

.method private d(Landroidx/media3/exoplayer/h5;Landroidx/media3/exoplayer/i;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    if-eq v0, p1, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 7
    if-ne v0, p1, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 13
    :goto_1
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 16
    invoke-static {p1}, Landroidx/media3/exoplayer/l5;->z(Landroidx/media3/exoplayer/h5;)Z

    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_2

    .line 22
    return-void

    .line 23
    :cond_2
    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/i;->a(Landroidx/media3/exoplayer/h5;)V

    .line 26
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/l5;->g(Landroidx/media3/exoplayer/h5;)V

    .line 29
    invoke-interface {p1}, Landroidx/media3/exoplayer/h5;->e()V

    .line 32
    return-void
.end method

.method private g(Landroidx/media3/exoplayer/h5;)V
    .locals 2

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/media3/exoplayer/h5;->getState()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    invoke-interface {p1}, Landroidx/media3/exoplayer/h5;->stop()V

    .line 11
    :cond_0
    return-void
.end method

.method private static i(Landroidx/media3/exoplayer/trackselection/v;)[Landroidx/media3/common/m0;
    .locals 4
    .param p0    # Landroidx/media3/exoplayer/trackselection/v;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_0

    .line 4
    invoke-interface {p0}, Landroidx/media3/exoplayer/trackselection/b0;->length()I

    .line 7
    move-result v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v1, v0

    .line 10
    :goto_0
    new-array v2, v1, [Landroidx/media3/common/m0;

    .line 12
    :goto_1
    if-ge v0, v1, :cond_1

    .line 14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-interface {p0, v0}, Landroidx/media3/exoplayer/trackselection/b0;->q(I)Landroidx/media3/common/m0;

    .line 20
    move-result-object v3

    .line 21
    aput-object v3, v2, v0

    .line 23
    add-int/lit8 v0, v0, 0x1

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    return-object v2
.end method

.method private l(Landroidx/media3/exoplayer/d4;)Landroidx/media3/exoplayer/h5;
    .locals 4
    .param p1    # Landroidx/media3/exoplayer/d4;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_2

    .line 4
    iget-object v1, p1, Landroidx/media3/exoplayer/d4;->c:[Landroidx/media3/exoplayer/source/q1;

    .line 6
    iget v2, p0, Landroidx/media3/exoplayer/l5;->b:I

    .line 8
    aget-object v1, v1, v2

    .line 10
    if-nez v1, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 15
    invoke-interface {v1}, Landroidx/media3/exoplayer/h5;->g()Landroidx/media3/exoplayer/source/q1;

    .line 18
    move-result-object v1

    .line 19
    iget-object v2, p1, Landroidx/media3/exoplayer/d4;->c:[Landroidx/media3/exoplayer/source/q1;

    .line 21
    iget v3, p0, Landroidx/media3/exoplayer/l5;->b:I

    .line 23
    aget-object v2, v2, v3

    .line 25
    if-ne v1, v2, :cond_1

    .line 27
    iget-object p1, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 29
    return-object p1

    .line 30
    :cond_1
    iget-object v1, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 32
    if-eqz v1, :cond_2

    .line 34
    invoke-interface {v1}, Landroidx/media3/exoplayer/h5;->g()Landroidx/media3/exoplayer/source/q1;

    .line 37
    move-result-object v1

    .line 38
    iget-object p1, p1, Landroidx/media3/exoplayer/d4;->c:[Landroidx/media3/exoplayer/source/q1;

    .line 40
    iget v2, p0, Landroidx/media3/exoplayer/l5;->b:I

    .line 42
    aget-object p1, p1, v2

    .line 44
    if-ne v1, p1, :cond_2

    .line 46
    iget-object p1, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 48
    return-object p1

    .line 49
    :cond_2
    :goto_0
    return-object v0
.end method

.method private p(Landroidx/media3/exoplayer/d4;Landroidx/media3/exoplayer/h5;)Z
    .locals 3
    .param p2    # Landroidx/media3/exoplayer/h5;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p2, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    iget-object v1, p1, Landroidx/media3/exoplayer/d4;->c:[Landroidx/media3/exoplayer/source/q1;

    .line 7
    iget v2, p0, Landroidx/media3/exoplayer/l5;->b:I

    .line 9
    aget-object v1, v1, v2

    .line 11
    invoke-interface {p2}, Landroidx/media3/exoplayer/h5;->g()Landroidx/media3/exoplayer/source/q1;

    .line 14
    move-result-object v2

    .line 15
    if-eqz v2, :cond_3

    .line 17
    invoke-interface {p2}, Landroidx/media3/exoplayer/h5;->g()Landroidx/media3/exoplayer/source/q1;

    .line 20
    move-result-object v2

    .line 21
    if-ne v2, v1, :cond_1

    .line 23
    if-eqz v1, :cond_3

    .line 25
    invoke-interface {p2}, Landroidx/media3/exoplayer/h5;->i()Z

    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_3

    .line 31
    invoke-direct {p0, p2, p1}, Landroidx/media3/exoplayer/l5;->q(Landroidx/media3/exoplayer/h5;Landroidx/media3/exoplayer/d4;)Z

    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_3

    .line 37
    :cond_1
    invoke-virtual {p1}, Landroidx/media3/exoplayer/d4;->k()Landroidx/media3/exoplayer/d4;

    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_2

    .line 43
    iget-object p1, p1, Landroidx/media3/exoplayer/d4;->c:[Landroidx/media3/exoplayer/source/q1;

    .line 45
    iget v1, p0, Landroidx/media3/exoplayer/l5;->b:I

    .line 47
    aget-object p1, p1, v1

    .line 49
    invoke-interface {p2}, Landroidx/media3/exoplayer/h5;->g()Landroidx/media3/exoplayer/source/q1;

    .line 52
    move-result-object p2

    .line 53
    if-ne p1, p2, :cond_2

    .line 55
    return v0

    .line 56
    :cond_2
    const/4 p1, 0x0

    .line 57
    return p1

    .line 58
    :cond_3
    return v0
.end method

.method private q(Landroidx/media3/exoplayer/h5;Landroidx/media3/exoplayer/d4;)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/media3/exoplayer/d4;->k()Landroidx/media3/exoplayer/d4;

    .line 4
    move-result-object v0

    .line 5
    iget-object p2, p2, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 7
    iget-boolean p2, p2, Landroidx/media3/exoplayer/e4;->h:Z

    .line 9
    if-eqz p2, :cond_1

    .line 11
    if-eqz v0, :cond_1

    .line 13
    iget-boolean p2, v0, Landroidx/media3/exoplayer/d4;->f:Z

    .line 15
    if-eqz p2, :cond_1

    .line 17
    instance-of p2, p1, Landroidx/media3/exoplayer/text/i;

    .line 19
    if-nez p2, :cond_0

    .line 21
    instance-of p2, p1, Landroidx/media3/exoplayer/metadata/c;

    .line 23
    if-nez p2, :cond_0

    .line 25
    invoke-interface {p1}, Landroidx/media3/exoplayer/h5;->y()J

    .line 28
    move-result-wide p1

    .line 29
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d4;->n()J

    .line 32
    move-result-wide v0

    .line 33
    cmp-long p1, p1, v0

    .line 35
    if-ltz p1, :cond_1

    .line 37
    :cond_0
    const/4 p1, 0x1

    .line 38
    return p1

    .line 39
    :cond_1
    const/4 p1, 0x0

    .line 40
    return p1
.end method

.method private w()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/l5;->d:I

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_1

    .line 6
    const/4 v1, 0x4

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0

    .line 12
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 13
    return v0
.end method

.method private static z(Landroidx/media3/exoplayer/h5;)Z
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/exoplayer/h5;->getState()I

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method


# virtual methods
.method public B(Landroidx/media3/exoplayer/source/q1;Landroidx/media3/exoplayer/i;JZ)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v1, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    move-object v0, p0

    .line 4
    move-object v2, p1

    .line 5
    move-object v3, p2

    .line 6
    move-wide v4, p3

    .line 7
    move v6, p5

    .line 8
    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/l5;->C(Landroidx/media3/exoplayer/h5;Landroidx/media3/exoplayer/source/q1;Landroidx/media3/exoplayer/i;JZ)V

    .line 11
    iget-object p1, v0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 13
    if-eqz p1, :cond_0

    .line 15
    move v8, v6

    .line 16
    move-wide v6, v4

    .line 17
    move-object v4, v2

    .line 18
    move-object v5, v3

    .line 19
    move-object v3, p1

    .line 20
    move-object v2, v0

    .line 21
    invoke-direct/range {v2 .. v8}, Landroidx/media3/exoplayer/l5;->C(Landroidx/media3/exoplayer/h5;Landroidx/media3/exoplayer/source/q1;Landroidx/media3/exoplayer/i;JZ)V

    .line 24
    :cond_0
    return-void
.end method

.method public D()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/l5;->d:I

    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x4

    .line 6
    if-eq v0, v1, :cond_2

    .line 8
    if-ne v0, v3, :cond_0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x2

    .line 12
    if-ne v0, v1, :cond_1

    .line 14
    iput v2, p0, Landroidx/media3/exoplayer/l5;->d:I

    .line 16
    :cond_1
    return-void

    .line 17
    :cond_2
    :goto_0
    const/4 v1, 0x1

    .line 18
    if-ne v0, v3, :cond_3

    .line 20
    move v0, v1

    .line 21
    goto :goto_1

    .line 22
    :cond_3
    move v0, v2

    .line 23
    :goto_1
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/l5;->b0(Z)V

    .line 26
    iget v0, p0, Landroidx/media3/exoplayer/l5;->d:I

    .line 28
    if-ne v0, v3, :cond_4

    .line 30
    goto :goto_2

    .line 31
    :cond_4
    move v2, v1

    .line 32
    :goto_2
    iput v2, p0, Landroidx/media3/exoplayer/l5;->d:I

    .line 34
    return-void
.end method

.method public F(Landroidx/media3/exoplayer/trackselection/f0;Landroidx/media3/exoplayer/trackselection/f0;J)V
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/l5;->b:I

    .line 3
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/trackselection/f0;->c(I)Z

    .line 6
    move-result v0

    .line 7
    iget v1, p0, Landroidx/media3/exoplayer/l5;->b:I

    .line 9
    invoke-virtual {p2, v1}, Landroidx/media3/exoplayer/trackselection/f0;->c(I)Z

    .line 12
    move-result v1

    .line 13
    iget-object v2, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 15
    if-eqz v2, :cond_1

    .line 17
    iget v2, p0, Landroidx/media3/exoplayer/l5;->d:I

    .line 19
    const/4 v3, 0x3

    .line 20
    if-eq v2, v3, :cond_1

    .line 22
    if-nez v2, :cond_0

    .line 24
    iget-object v2, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 26
    invoke-static {v2}, Landroidx/media3/exoplayer/l5;->z(Landroidx/media3/exoplayer/h5;)Z

    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object v2, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 35
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 41
    :goto_1
    if-eqz v0, :cond_4

    .line 43
    invoke-interface {v2}, Landroidx/media3/exoplayer/h5;->s()Z

    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_4

    .line 49
    invoke-virtual {p0}, Landroidx/media3/exoplayer/l5;->m()I

    .line 52
    move-result v0

    .line 53
    const/4 v3, -0x2

    .line 54
    if-ne v0, v3, :cond_2

    .line 56
    const/4 v0, 0x1

    .line 57
    goto :goto_2

    .line 58
    :cond_2
    const/4 v0, 0x0

    .line 59
    :goto_2
    iget-object p1, p1, Landroidx/media3/exoplayer/trackselection/f0;->b:[Landroidx/media3/exoplayer/k5;

    .line 61
    iget v3, p0, Landroidx/media3/exoplayer/l5;->b:I

    .line 63
    aget-object p1, p1, v3

    .line 65
    iget-object p2, p2, Landroidx/media3/exoplayer/trackselection/f0;->b:[Landroidx/media3/exoplayer/k5;

    .line 67
    aget-object p2, p2, v3

    .line 69
    if-eqz v1, :cond_3

    .line 71
    invoke-static {p2, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_3

    .line 77
    if-nez v0, :cond_3

    .line 79
    invoke-virtual {p0}, Landroidx/media3/exoplayer/l5;->u()Z

    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_4

    .line 85
    :cond_3
    invoke-direct {p0, v2, p3, p4}, Landroidx/media3/exoplayer/l5;->P(Landroidx/media3/exoplayer/h5;J)V

    .line 88
    :cond_4
    return-void
.end method

.method public G(Landroidx/media3/exoplayer/d4;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/l5;->l(Landroidx/media3/exoplayer/d4;)Landroidx/media3/exoplayer/h5;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-interface {p1}, Landroidx/media3/exoplayer/h5;->K()V

    .line 11
    return-void
.end method

.method public H()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->release()V

    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Landroidx/media3/exoplayer/l5;->e:Z

    .line 9
    iget-object v1, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-interface {v1}, Landroidx/media3/exoplayer/h5;->release()V

    .line 16
    iput-boolean v0, p0, Landroidx/media3/exoplayer/l5;->f:Z

    .line 18
    :cond_0
    return-void
.end method

.method public I(JJ)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/l5;->z(Landroidx/media3/exoplayer/h5;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 11
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/h5;->f(JJ)V

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 16
    if-eqz v0, :cond_1

    .line 18
    invoke-static {v0}, Landroidx/media3/exoplayer/l5;->z(Landroidx/media3/exoplayer/h5;)Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 26
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/h5;->f(JJ)V

    .line 29
    :cond_1
    return-void
.end method

.method public J(Landroidx/media3/exoplayer/d4;Landroidx/media3/exoplayer/trackselection/f0;Landroidx/media3/exoplayer/i;)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-direct {p0, v0, p1, p2, p3}, Landroidx/media3/exoplayer/l5;->K(Landroidx/media3/exoplayer/h5;Landroidx/media3/exoplayer/d4;Landroidx/media3/exoplayer/trackselection/f0;Landroidx/media3/exoplayer/i;)I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 9
    invoke-direct {p0, v1, p1, p2, p3}, Landroidx/media3/exoplayer/l5;->K(Landroidx/media3/exoplayer/h5;Landroidx/media3/exoplayer/d4;Landroidx/media3/exoplayer/trackselection/f0;Landroidx/media3/exoplayer/i;)I

    .line 12
    move-result p1

    .line 13
    const/4 p2, 0x1

    .line 14
    if-ne v0, p2, :cond_0

    .line 16
    return p1

    .line 17
    :cond_0
    return v0
.end method

.method public L()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/l5;->z(Landroidx/media3/exoplayer/h5;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/l5;->E(Z)V

    .line 13
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 15
    if-eqz v0, :cond_1

    .line 17
    invoke-static {v0}, Landroidx/media3/exoplayer/l5;->z(Landroidx/media3/exoplayer/h5;)Z

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/l5;->E(Z)V

    .line 27
    :cond_1
    return-void
.end method

.method public M(Landroidx/media3/exoplayer/d4;JZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/l5;->l(Landroidx/media3/exoplayer/d4;)Landroidx/media3/exoplayer/h5;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-interface {p1, p2, p3, p4}, Landroidx/media3/exoplayer/h5;->v(JZ)V

    .line 10
    :cond_0
    return-void
.end method

.method public N(J)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/l5;->z(Landroidx/media3/exoplayer/h5;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget v0, p0, Landroidx/media3/exoplayer/l5;->d:I

    .line 11
    const/4 v1, 0x4

    .line 12
    if-eq v0, v1, :cond_0

    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq v0, v1, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 19
    invoke-direct {p0, v0, p1, p2}, Landroidx/media3/exoplayer/l5;->P(Landroidx/media3/exoplayer/h5;J)V

    .line 22
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 24
    if-eqz v0, :cond_1

    .line 26
    invoke-static {v0}, Landroidx/media3/exoplayer/l5;->z(Landroidx/media3/exoplayer/h5;)Z

    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 32
    iget v0, p0, Landroidx/media3/exoplayer/l5;->d:I

    .line 34
    const/4 v1, 0x3

    .line 35
    if-eq v0, v1, :cond_1

    .line 37
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 39
    invoke-direct {p0, v0, p1, p2}, Landroidx/media3/exoplayer/l5;->P(Landroidx/media3/exoplayer/h5;J)V

    .line 42
    :cond_1
    return-void
.end method

.method public O(Landroidx/media3/exoplayer/d4;J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/l5;->l(Landroidx/media3/exoplayer/d4;)Landroidx/media3/exoplayer/h5;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/l5;->P(Landroidx/media3/exoplayer/h5;J)V

    .line 11
    return-void
.end method

.method public Q(Landroidx/media3/exoplayer/image/d;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/l5;->m()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x4

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 11
    const/16 v1, 0x17

    .line 13
    invoke-interface {v0, v1, p1}, Landroidx/media3/exoplayer/e5$b;->o(ILjava/lang/Object;)V

    .line 16
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 18
    if-eqz v0, :cond_1

    .line 20
    invoke-interface {v0, v1, p1}, Landroidx/media3/exoplayer/e5$b;->o(ILjava/lang/Object;)V

    .line 23
    :cond_1
    :goto_0
    return-void
.end method

.method public R(FF)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/h5;->R(FF)V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/h5;->R(FF)V

    .line 13
    :cond_0
    return-void
.end method

.method public S(Landroidx/media3/exoplayer/n5;)V
    .locals 2
    .param p1    # Landroidx/media3/exoplayer/n5;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    const/16 v1, 0x12

    .line 5
    invoke-interface {v0, v1, p1}, Landroidx/media3/exoplayer/e5$b;->o(ILjava/lang/Object;)V

    .line 8
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-interface {v0, v1, p1}, Landroidx/media3/exoplayer/e5$b;->o(ILjava/lang/Object;)V

    .line 15
    :cond_0
    return-void
.end method

.method public T(Landroidx/media3/common/o4;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/h5;->O(Landroidx/media3/common/o4;)V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/h5;->O(Landroidx/media3/common/o4;)V

    .line 13
    :cond_0
    return-void
.end method

.method public U(Landroidx/media3/exoplayer/video/u;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/l5;->m()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 11
    const/4 v1, 0x7

    .line 12
    invoke-interface {v0, v1, p1}, Landroidx/media3/exoplayer/e5$b;->o(ILjava/lang/Object;)V

    .line 15
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 17
    if-eqz v0, :cond_1

    .line 19
    invoke-interface {v0, v1, p1}, Landroidx/media3/exoplayer/e5$b;->o(ILjava/lang/Object;)V

    .line 22
    :cond_1
    :goto_0
    return-void
.end method

.method public V(Ljava/lang/Object;)V
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/l5;->m()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    return-void

    .line 9
    :cond_0
    iget v0, p0, Landroidx/media3/exoplayer/l5;->d:I

    .line 11
    const/4 v1, 0x4

    .line 12
    const/4 v2, 0x1

    .line 13
    if-eq v0, v1, :cond_2

    .line 15
    if-ne v0, v2, :cond_1

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 20
    invoke-interface {v0, v2, p1}, Landroidx/media3/exoplayer/e5$b;->o(ILjava/lang/Object;)V

    .line 23
    return-void

    .line 24
    :cond_2
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-interface {v0, v2, p1}, Landroidx/media3/exoplayer/e5$b;->o(ILjava/lang/Object;)V

    .line 32
    return-void
.end method

.method public W(F)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/l5;->m()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 11
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x2

    .line 16
    invoke-interface {v0, v2, v1}, Landroidx/media3/exoplayer/e5$b;->o(ILjava/lang/Object;)V

    .line 19
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 21
    if-eqz v0, :cond_1

    .line 23
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 26
    move-result-object p1

    .line 27
    invoke-interface {v0, v2, p1}, Landroidx/media3/exoplayer/e5$b;->o(ILjava/lang/Object;)V

    .line 30
    :cond_1
    :goto_0
    return-void
.end method

.method public X()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->getState()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    iget v0, p0, Landroidx/media3/exoplayer/l5;->d:I

    .line 12
    const/4 v2, 0x4

    .line 13
    if-eq v0, v2, :cond_0

    .line 15
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 17
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->start()V

    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 23
    if-eqz v0, :cond_1

    .line 25
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->getState()I

    .line 28
    move-result v0

    .line 29
    if-ne v0, v1, :cond_1

    .line 31
    iget v0, p0, Landroidx/media3/exoplayer/l5;->d:I

    .line 33
    const/4 v1, 0x3

    .line 34
    if-eq v0, v1, :cond_1

    .line 36
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 38
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->start()V

    .line 41
    :cond_1
    return-void
.end method

.method public Y()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/l5;->u()Z

    .line 4
    move-result v0

    .line 5
    xor-int/lit8 v0, v0, 0x1

    .line 7
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 10
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 12
    invoke-static {v0}, Landroidx/media3/exoplayer/l5;->z(Landroidx/media3/exoplayer/h5;)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 18
    const/4 v0, 0x3

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 22
    if-eqz v0, :cond_1

    .line 24
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->getState()I

    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 30
    const/4 v0, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v0, 0x2

    .line 33
    :goto_0
    iput v0, p0, Landroidx/media3/exoplayer/l5;->d:I

    .line 35
    return-void
.end method

.method public Z()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/l5;->z(Landroidx/media3/exoplayer/h5;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 11
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/l5;->g(Landroidx/media3/exoplayer/h5;)V

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 16
    if-eqz v0, :cond_1

    .line 18
    invoke-static {v0}, Landroidx/media3/exoplayer/l5;->z(Landroidx/media3/exoplayer/h5;)Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 26
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/l5;->g(Landroidx/media3/exoplayer/h5;)V

    .line 29
    :cond_1
    return-void
.end method

.method public a(Landroidx/media3/exoplayer/d4;)Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/l5;->l(Landroidx/media3/exoplayer/d4;)Landroidx/media3/exoplayer/h5;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_1

    .line 7
    invoke-interface {p1}, Landroidx/media3/exoplayer/h5;->i()Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 13
    invoke-interface {p1}, Landroidx/media3/exoplayer/h5;->isReady()Z

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 19
    invoke-interface {p1}, Landroidx/media3/exoplayer/h5;->b()Z

    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    return p1

    .line 28
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 29
    return p1
.end method

.method public a0(Landroidx/media3/exoplayer/d4;J)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/l5;->l(Landroidx/media3/exoplayer/d4;)Landroidx/media3/exoplayer/h5;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-interface {p1, p2, p3}, Landroidx/media3/exoplayer/h5;->L(J)Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    return p1
.end method

.method public b(Landroidx/media3/exoplayer/i;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-direct {p0, v0, p1}, Landroidx/media3/exoplayer/l5;->d(Landroidx/media3/exoplayer/h5;Landroidx/media3/exoplayer/i;)V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-static {v0}, Landroidx/media3/exoplayer/l5;->z(Landroidx/media3/exoplayer/h5;)Z

    .line 14
    move-result v0

    .line 15
    const/4 v2, 0x1

    .line 16
    if-eqz v0, :cond_0

    .line 18
    iget v0, p0, Landroidx/media3/exoplayer/l5;->d:I

    .line 20
    const/4 v3, 0x3

    .line 21
    if-eq v0, v3, :cond_0

    .line 23
    move v0, v2

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v0, v1

    .line 26
    :goto_0
    iget-object v3, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 28
    invoke-direct {p0, v3, p1}, Landroidx/media3/exoplayer/l5;->d(Landroidx/media3/exoplayer/h5;Landroidx/media3/exoplayer/i;)V

    .line 31
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/l5;->E(Z)V

    .line 34
    if-eqz v0, :cond_1

    .line 36
    invoke-direct {p0, v2}, Landroidx/media3/exoplayer/l5;->b0(Z)V

    .line 39
    :cond_1
    iput v1, p0, Landroidx/media3/exoplayer/l5;->d:I

    .line 41
    return-void
.end method

.method public c(Landroidx/media3/exoplayer/i;)V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/l5;->u()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, Landroidx/media3/exoplayer/l5;->d:I

    .line 10
    const/4 v1, 0x1

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x4

    .line 13
    if-eq v0, v3, :cond_2

    .line 15
    const/4 v4, 0x2

    .line 16
    if-ne v0, v4, :cond_1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    move v4, v2

    .line 20
    goto :goto_1

    .line 21
    :cond_2
    :goto_0
    move v4, v1

    .line 22
    :goto_1
    if-ne v0, v3, :cond_3

    .line 24
    goto :goto_2

    .line 25
    :cond_3
    move v1, v2

    .line 26
    :goto_2
    const-string v0, "RendererHolder"

    .line 28
    if-eqz v4, :cond_4

    .line 30
    :try_start_0
    iget-object v2, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 32
    goto :goto_3

    .line 33
    :catch_0
    move-exception p1

    .line 34
    goto :goto_4

    .line 35
    :cond_4
    iget-object v2, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 37
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    :goto_3
    invoke-direct {p0, v2, p1}, Landroidx/media3/exoplayer/l5;->d(Landroidx/media3/exoplayer/h5;Landroidx/media3/exoplayer/i;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    goto :goto_5

    .line 44
    :goto_4
    const-string v2, "Disable prewarming failed."

    .line 46
    invoke-static {v0, v2, p1}, Landroidx/media3/common/util/c0;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 49
    :goto_5
    :try_start_1
    invoke-direct {p0, v4}, Landroidx/media3/exoplayer/l5;->E(Z)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    .line 52
    goto :goto_6

    .line 53
    :catch_1
    move-exception p1

    .line 54
    const-string v2, "Reset prewarming failed."

    .line 56
    invoke-static {v0, v2, p1}, Landroidx/media3/common/util/c0;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 59
    :goto_6
    iput v1, p0, Landroidx/media3/exoplayer/l5;->d:I

    .line 61
    return-void
.end method

.method public e(Landroidx/media3/exoplayer/k5;Landroidx/media3/exoplayer/trackselection/v;Landroidx/media3/exoplayer/source/q1;JZZJJLandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/i;)V
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p13

    .line 3
    invoke-static/range {p2 .. p2}, Landroidx/media3/exoplayer/l5;->i(Landroidx/media3/exoplayer/trackselection/v;)[Landroidx/media3/common/m0;

    .line 6
    move-result-object v3

    .line 7
    iget v1, p0, Landroidx/media3/exoplayer/l5;->d:I

    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v1, :cond_1

    .line 12
    const/4 v4, 0x2

    .line 13
    if-eq v1, v4, :cond_1

    .line 15
    const/4 v4, 0x4

    .line 16
    if-ne v1, v4, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iput-boolean v2, p0, Landroidx/media3/exoplayer/l5;->f:Z

    .line 21
    iget-object v1, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 23
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    move-object v2, p1

    .line 27
    move-object/from16 v4, p3

    .line 29
    move-wide/from16 v5, p4

    .line 31
    move/from16 v7, p6

    .line 33
    move/from16 v8, p7

    .line 35
    move-wide/from16 v9, p8

    .line 37
    move-wide/from16 v11, p10

    .line 39
    move-object/from16 v13, p12

    .line 41
    invoke-interface/range {v1 .. v13}, Landroidx/media3/exoplayer/h5;->k(Landroidx/media3/exoplayer/k5;[Landroidx/media3/common/m0;Landroidx/media3/exoplayer/source/q1;JZZJJLandroidx/media3/exoplayer/source/s0$b;)V

    .line 44
    iget-object p1, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 46
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/i;->b(Landroidx/media3/exoplayer/h5;)V

    .line 49
    return-void

    .line 50
    :cond_1
    :goto_0
    iput-boolean v2, p0, Landroidx/media3/exoplayer/l5;->e:Z

    .line 52
    iget-object v1, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 54
    move-object v2, p1

    .line 55
    move-object/from16 v4, p3

    .line 57
    move-wide/from16 v5, p4

    .line 59
    move/from16 v7, p6

    .line 61
    move/from16 v8, p7

    .line 63
    move-wide/from16 v9, p8

    .line 65
    move-wide/from16 v11, p10

    .line 67
    move-object/from16 v13, p12

    .line 69
    invoke-interface/range {v1 .. v13}, Landroidx/media3/exoplayer/h5;->k(Landroidx/media3/exoplayer/k5;[Landroidx/media3/common/m0;Landroidx/media3/exoplayer/source/q1;JZZJJLandroidx/media3/exoplayer/source/s0$b;)V

    .line 72
    iget-object p1, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 74
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/i;->b(Landroidx/media3/exoplayer/h5;)V

    .line 77
    return-void
.end method

.method public f()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/l5;->z(Landroidx/media3/exoplayer/h5;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 11
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->F()V

    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 17
    if-eqz v0, :cond_1

    .line 19
    invoke-static {v0}, Landroidx/media3/exoplayer/l5;->z(Landroidx/media3/exoplayer/h5;)Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 27
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->F()V

    .line 30
    :cond_1
    return-void
.end method

.method public h()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/l5;->z(Landroidx/media3/exoplayer/h5;)Z

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-static {v1}, Landroidx/media3/exoplayer/l5;->z(Landroidx/media3/exoplayer/h5;)Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    const/4 v1, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v1, 0x0

    .line 20
    :goto_0
    add-int/2addr v0, v1

    .line 21
    return v0
.end method

.method public j(JJ)J
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/l5;->z(Landroidx/media3/exoplayer/h5;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 11
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/h5;->N(JJ)J

    .line 14
    move-result-wide v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const-wide v0, 0x7fffffffffffffffL

    .line 21
    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 23
    if-eqz v2, :cond_1

    .line 25
    invoke-static {v2}, Landroidx/media3/exoplayer/l5;->z(Landroidx/media3/exoplayer/h5;)Z

    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_1

    .line 31
    iget-object v2, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 33
    invoke-interface {v2, p1, p2, p3, p4}, Landroidx/media3/exoplayer/h5;->N(JJ)J

    .line 36
    move-result-wide p1

    .line 37
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->min(JJ)J

    .line 40
    move-result-wide p1

    .line 41
    return-wide p1

    .line 42
    :cond_1
    return-wide v0
.end method

.method public k(Landroidx/media3/exoplayer/d4;)J
    .locals 2
    .param p1    # Landroidx/media3/exoplayer/d4;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/l5;->l(Landroidx/media3/exoplayer/d4;)Landroidx/media3/exoplayer/h5;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    check-cast p1, Landroidx/media3/exoplayer/h5;

    .line 10
    invoke-interface {p1}, Landroidx/media3/exoplayer/h5;->y()J

    .line 13
    move-result-wide v0

    .line 14
    return-wide v0
.end method

.method public m()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->h()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public n(ILjava/lang/Object;Landroidx/media3/exoplayer/d4;)V
    .locals 0
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p3}, Landroidx/media3/exoplayer/l5;->l(Landroidx/media3/exoplayer/d4;)Landroidx/media3/exoplayer/h5;

    .line 4
    move-result-object p3

    .line 5
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-interface {p3, p1, p2}, Landroidx/media3/exoplayer/e5$b;->o(ILjava/lang/Object;)V

    .line 11
    return-void
.end method

.method public o(Landroidx/media3/exoplayer/d4;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-direct {p0, p1, v0}, Landroidx/media3/exoplayer/l5;->p(Landroidx/media3/exoplayer/d4;Landroidx/media3/exoplayer/h5;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 11
    invoke-direct {p0, p1, v0}, Landroidx/media3/exoplayer/l5;->p(Landroidx/media3/exoplayer/d4;Landroidx/media3/exoplayer/h5;)Z

    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 17
    const/4 p1, 0x1

    .line 18
    return p1

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return p1
.end method

.method public r(Landroidx/media3/exoplayer/d4;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/l5;->l(Landroidx/media3/exoplayer/d4;)Landroidx/media3/exoplayer/h5;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-interface {p1}, Landroidx/media3/exoplayer/h5;->i()Z

    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public s()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public t()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/l5;->z(Landroidx/media3/exoplayer/h5;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 11
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->b()Z

    .line 14
    move-result v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x1

    .line 17
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 19
    if-eqz v1, :cond_1

    .line 21
    invoke-static {v1}, Landroidx/media3/exoplayer/l5;->z(Landroidx/media3/exoplayer/h5;)Z

    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 27
    iget-object v1, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 29
    invoke-interface {v1}, Landroidx/media3/exoplayer/h5;->b()Z

    .line 32
    move-result v1

    .line 33
    and-int/2addr v0, v1

    .line 34
    :cond_1
    return v0
.end method

.method public u()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/l5;->w()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    invoke-direct {p0}, Landroidx/media3/exoplayer/l5;->A()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    return v0
.end method

.method public v(Landroidx/media3/exoplayer/d4;)Z
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/l5;->w()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/l5;->l(Landroidx/media3/exoplayer/d4;)Landroidx/media3/exoplayer/h5;

    .line 12
    move-result-object v0

    .line 13
    iget-object v3, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 15
    if-ne v0, v3, :cond_0

    .line 17
    move v0, v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v0, v1

    .line 20
    :goto_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/l5;->A()Z

    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_1

    .line 26
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/l5;->l(Landroidx/media3/exoplayer/d4;)Landroidx/media3/exoplayer/h5;

    .line 29
    move-result-object p1

    .line 30
    iget-object v3, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 32
    if-ne p1, v3, :cond_1

    .line 34
    move p1, v2

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move p1, v1

    .line 37
    :goto_1
    if-nez v0, :cond_3

    .line 39
    if-eqz p1, :cond_2

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    return v1

    .line 43
    :cond_3
    :goto_2
    return v2
.end method

.method public x(Landroidx/media3/exoplayer/d4;)Z
    .locals 0
    .param p1    # Landroidx/media3/exoplayer/d4;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/l5;->l(Landroidx/media3/exoplayer/d4;)Landroidx/media3/exoplayer/h5;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    return p1
.end method

.method public y()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/l5;->d:I

    .line 3
    if-eqz v0, :cond_2

    .line 5
    const/4 v1, 0x2

    .line 6
    if-eq v0, v1, :cond_2

    .line 8
    const/4 v1, 0x4

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->c:Landroidx/media3/exoplayer/h5;

    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->getState()I

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    const/4 v0, 0x1

    .line 24
    return v0

    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    return v0

    .line 27
    :cond_2
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/l5;->a:Landroidx/media3/exoplayer/h5;

    .line 29
    invoke-static {v0}, Landroidx/media3/exoplayer/l5;->z(Landroidx/media3/exoplayer/h5;)Z

    .line 32
    move-result v0

    .line 33
    return v0
.end method
