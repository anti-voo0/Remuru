.class final Landroidx/media3/exoplayer/analytics/y1$a;
.super Ljava/lang/Object;
.source "DefaultPlaybackSessionManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/analytics/y1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation


# instance fields
.field private final a:Ljava/lang/String;

.field private b:I

.field private c:J

.field private d:Landroidx/media3/exoplayer/source/s0$b;

.field private e:Z

.field private f:Z

.field final synthetic g:Landroidx/media3/exoplayer/analytics/y1;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/analytics/y1;Ljava/lang/String;ILandroidx/media3/exoplayer/source/s0$b;)V
    .locals 0
    .param p3    # I
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x0,
            0x0,
            0x0
        }
        names = {
            null,
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/y1$a;->g:Landroidx/media3/exoplayer/analytics/y1;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/analytics/y1$a;->a:Ljava/lang/String;

    .line 8
    iput p3, p0, Landroidx/media3/exoplayer/analytics/y1$a;->b:I

    .line 10
    if-nez p4, :cond_0

    .line 12
    const-wide/16 p1, -0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-wide p1, p4, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 17
    :goto_0
    iput-wide p1, p0, Landroidx/media3/exoplayer/analytics/y1$a;->c:J

    .line 19
    if-eqz p4, :cond_1

    .line 21
    invoke-virtual {p4}, Landroidx/media3/exoplayer/source/s0$b;->c()Z

    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 27
    iput-object p4, p0, Landroidx/media3/exoplayer/analytics/y1$a;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 29
    :cond_1
    return-void
.end method

.method static synthetic a(Landroidx/media3/exoplayer/analytics/y1$a;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/analytics/y1$a;->a:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method static synthetic b(Landroidx/media3/exoplayer/analytics/y1$a;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/analytics/y1$a;->c:J

    .line 3
    return-wide v0
.end method

.method static synthetic c(Landroidx/media3/exoplayer/analytics/y1$a;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/exoplayer/analytics/y1$a;->b:I

    .line 3
    return p0
.end method

.method static synthetic d(Landroidx/media3/exoplayer/analytics/y1$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/analytics/y1$a;->e:Z

    .line 3
    return p0
.end method

.method static synthetic e(Landroidx/media3/exoplayer/analytics/y1$a;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/analytics/y1$a;->e:Z

    .line 3
    return p1
.end method

.method static synthetic f(Landroidx/media3/exoplayer/analytics/y1$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/analytics/y1$a;->f:Z

    .line 3
    return p0
.end method

.method static synthetic g(Landroidx/media3/exoplayer/analytics/y1$a;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/analytics/y1$a;->f:Z

    .line 3
    return p1
.end method

.method static synthetic h(Landroidx/media3/exoplayer/analytics/y1$a;)Landroidx/media3/exoplayer/source/s0$b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/analytics/y1$a;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 3
    return-object p0
.end method

.method private l(Landroidx/media3/common/o4;Landroidx/media3/common/o4;I)I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/o4;->y()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-lt p3, v0, :cond_1

    .line 8
    invoke-virtual {p2}, Landroidx/media3/common/o4;->y()I

    .line 11
    move-result p1

    .line 12
    if-ge p3, p1, :cond_0

    .line 14
    return p3

    .line 15
    :cond_0
    return v1

    .line 16
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/y1$a;->g:Landroidx/media3/exoplayer/analytics/y1;

    .line 18
    invoke-static {v0}, Landroidx/media3/exoplayer/analytics/y1;->k(Landroidx/media3/exoplayer/analytics/y1;)Landroidx/media3/common/o4$d;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p1, p3, v0}, Landroidx/media3/common/o4;->w(ILandroidx/media3/common/o4$d;)Landroidx/media3/common/o4$d;

    .line 25
    iget-object p3, p0, Landroidx/media3/exoplayer/analytics/y1$a;->g:Landroidx/media3/exoplayer/analytics/y1;

    .line 27
    invoke-static {p3}, Landroidx/media3/exoplayer/analytics/y1;->k(Landroidx/media3/exoplayer/analytics/y1;)Landroidx/media3/common/o4$d;

    .line 30
    move-result-object p3

    .line 31
    iget p3, p3, Landroidx/media3/common/o4$d;->n:I

    .line 33
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/y1$a;->g:Landroidx/media3/exoplayer/analytics/y1;

    .line 35
    invoke-static {v0}, Landroidx/media3/exoplayer/analytics/y1;->k(Landroidx/media3/exoplayer/analytics/y1;)Landroidx/media3/common/o4$d;

    .line 38
    move-result-object v0

    .line 39
    iget v0, v0, Landroidx/media3/common/o4$d;->o:I

    .line 41
    if-gt p3, v0, :cond_3

    .line 43
    invoke-virtual {p1, p3}, Landroidx/media3/common/o4;->v(I)Ljava/lang/Object;

    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p2, v0}, Landroidx/media3/common/o4;->i(Ljava/lang/Object;)I

    .line 50
    move-result v0

    .line 51
    if-eq v0, v1, :cond_2

    .line 53
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/y1$a;->g:Landroidx/media3/exoplayer/analytics/y1;

    .line 55
    invoke-static {p1}, Landroidx/media3/exoplayer/analytics/y1;->l(Landroidx/media3/exoplayer/analytics/y1;)Landroidx/media3/common/o4$b;

    .line 58
    move-result-object p1

    .line 59
    const/4 p3, 0x0

    .line 60
    invoke-virtual {p2, v0, p1, p3}, Landroidx/media3/common/o4;->n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;

    .line 63
    move-result-object p1

    .line 64
    iget p1, p1, Landroidx/media3/common/o4$b;->c:I

    .line 66
    return p1

    .line 67
    :cond_2
    add-int/lit8 p3, p3, 0x1

    .line 69
    goto :goto_0

    .line 70
    :cond_3
    return v1
.end method


# virtual methods
.method public i(ILandroidx/media3/exoplayer/source/s0$b;)Z
    .locals 6
    .param p2    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p2, :cond_4

    .line 5
    iget-wide v2, p2, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 7
    const-wide/16 v4, -0x1

    .line 9
    cmp-long v4, v2, v4

    .line 11
    if-nez v4, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/y1$a;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 16
    if-nez p1, :cond_2

    .line 18
    invoke-virtual {p2}, Landroidx/media3/exoplayer/source/s0$b;->c()Z

    .line 21
    move-result p1

    .line 22
    if-nez p1, :cond_1

    .line 24
    iget-wide p1, p2, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 26
    iget-wide v2, p0, Landroidx/media3/exoplayer/analytics/y1$a;->c:J

    .line 28
    cmp-long p1, p1, v2

    .line 30
    if-nez p1, :cond_1

    .line 32
    return v1

    .line 33
    :cond_1
    return v0

    .line 34
    :cond_2
    iget-wide v4, p1, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 36
    cmp-long v2, v2, v4

    .line 38
    if-nez v2, :cond_3

    .line 40
    iget v2, p2, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 42
    iget v3, p1, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 44
    if-ne v2, v3, :cond_3

    .line 46
    iget p2, p2, Landroidx/media3/exoplayer/source/s0$b;->c:I

    .line 48
    iget p1, p1, Landroidx/media3/exoplayer/source/s0$b;->c:I

    .line 50
    if-ne p2, p1, :cond_3

    .line 52
    return v1

    .line 53
    :cond_3
    return v0

    .line 54
    :cond_4
    :goto_0
    iget p2, p0, Landroidx/media3/exoplayer/analytics/y1$a;->b:I

    .line 56
    if-ne p1, p2, :cond_5

    .line 58
    return v1

    .line 59
    :cond_5
    return v0
.end method

.method public j(Landroidx/media3/exoplayer/analytics/b$b;)Z
    .locals 9

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/analytics/b$b;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-nez v0, :cond_1

    .line 7
    iget v0, p0, Landroidx/media3/exoplayer/analytics/y1$a;->b:I

    .line 9
    iget p1, p1, Landroidx/media3/exoplayer/analytics/b$b;->c:I

    .line 11
    if-eq v0, p1, :cond_0

    .line 13
    return v1

    .line 14
    :cond_0
    return v2

    .line 15
    :cond_1
    iget-wide v3, p0, Landroidx/media3/exoplayer/analytics/y1$a;->c:J

    .line 17
    const-wide/16 v5, -0x1

    .line 19
    cmp-long v5, v3, v5

    .line 21
    if-nez v5, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    iget-wide v5, v0, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 26
    cmp-long v3, v5, v3

    .line 28
    if-lez v3, :cond_3

    .line 30
    return v1

    .line 31
    :cond_3
    iget-object v3, p0, Landroidx/media3/exoplayer/analytics/y1$a;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 33
    if-nez v3, :cond_4

    .line 35
    return v2

    .line 36
    :cond_4
    iget-object v3, p1, Landroidx/media3/exoplayer/analytics/b$b;->b:Landroidx/media3/common/o4;

    .line 38
    iget-object v0, v0, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 40
    invoke-virtual {v3, v0}, Landroidx/media3/common/o4;->i(Ljava/lang/Object;)I

    .line 43
    move-result v0

    .line 44
    iget-object v3, p1, Landroidx/media3/exoplayer/analytics/b$b;->b:Landroidx/media3/common/o4;

    .line 46
    iget-object v4, p0, Landroidx/media3/exoplayer/analytics/y1$a;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 48
    iget-object v4, v4, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 50
    invoke-virtual {v3, v4}, Landroidx/media3/common/o4;->i(Ljava/lang/Object;)I

    .line 53
    move-result v3

    .line 54
    iget-object v4, p1, Landroidx/media3/exoplayer/analytics/b$b;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 56
    iget-wide v5, v4, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 58
    iget-object v7, p0, Landroidx/media3/exoplayer/analytics/y1$a;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 60
    iget-wide v7, v7, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 62
    cmp-long v5, v5, v7

    .line 64
    if-ltz v5, :cond_c

    .line 66
    if-ge v0, v3, :cond_5

    .line 68
    goto :goto_2

    .line 69
    :cond_5
    if-le v0, v3, :cond_6

    .line 71
    return v1

    .line 72
    :cond_6
    invoke-virtual {v4}, Landroidx/media3/exoplayer/source/s0$b;->c()Z

    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_9

    .line 78
    iget-object p1, p1, Landroidx/media3/exoplayer/analytics/b$b;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 80
    iget v0, p1, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 82
    iget p1, p1, Landroidx/media3/exoplayer/source/s0$b;->c:I

    .line 84
    iget-object v3, p0, Landroidx/media3/exoplayer/analytics/y1$a;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 86
    iget v4, v3, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 88
    if-gt v0, v4, :cond_8

    .line 90
    if-ne v0, v4, :cond_7

    .line 92
    iget v0, v3, Landroidx/media3/exoplayer/source/s0$b;->c:I

    .line 94
    if-le p1, v0, :cond_7

    .line 96
    goto :goto_0

    .line 97
    :cond_7
    return v2

    .line 98
    :cond_8
    :goto_0
    return v1

    .line 99
    :cond_9
    iget-object p1, p1, Landroidx/media3/exoplayer/analytics/b$b;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 101
    iget p1, p1, Landroidx/media3/exoplayer/source/s0$b;->e:I

    .line 103
    const/4 v0, -0x1

    .line 104
    if-eq p1, v0, :cond_b

    .line 106
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/y1$a;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 108
    iget v0, v0, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 110
    if-le p1, v0, :cond_a

    .line 112
    goto :goto_1

    .line 113
    :cond_a
    return v2

    .line 114
    :cond_b
    :goto_1
    return v1

    .line 115
    :cond_c
    :goto_2
    return v2
.end method

.method public k(ILandroidx/media3/exoplayer/source/s0$b;)V
    .locals 4
    .param p2    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/analytics/y1$a;->c:J

    .line 3
    const-wide/16 v2, -0x1

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget v0, p0, Landroidx/media3/exoplayer/analytics/y1$a;->b:I

    .line 11
    if-ne p1, v0, :cond_0

    .line 13
    if-eqz p2, :cond_0

    .line 15
    iget-wide v0, p2, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 17
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/y1$a;->g:Landroidx/media3/exoplayer/analytics/y1;

    .line 19
    invoke-static {p1}, Landroidx/media3/exoplayer/analytics/y1;->j(Landroidx/media3/exoplayer/analytics/y1;)J

    .line 22
    move-result-wide v2

    .line 23
    cmp-long p1, v0, v2

    .line 25
    if-ltz p1, :cond_0

    .line 27
    iget-wide p1, p2, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 29
    iput-wide p1, p0, Landroidx/media3/exoplayer/analytics/y1$a;->c:J

    .line 31
    :cond_0
    return-void
.end method

.method public m(Landroidx/media3/common/o4;Landroidx/media3/common/o4;)Z
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/y1$a;->b:I

    .line 3
    invoke-direct {p0, p1, p2, v0}, Landroidx/media3/exoplayer/analytics/y1$a;->l(Landroidx/media3/common/o4;Landroidx/media3/common/o4;I)I

    .line 6
    move-result p1

    .line 7
    iput p1, p0, Landroidx/media3/exoplayer/analytics/y1$a;->b:I

    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v1, -0x1

    .line 11
    if-ne p1, v1, :cond_0

    .line 13
    return v0

    .line 14
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/analytics/y1$a;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 16
    const/4 v2, 0x1

    .line 17
    if-nez p1, :cond_1

    .line 19
    return v2

    .line 20
    :cond_1
    iget-object p1, p1, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 22
    invoke-virtual {p2, p1}, Landroidx/media3/common/o4;->i(Ljava/lang/Object;)I

    .line 25
    move-result p1

    .line 26
    if-eq p1, v1, :cond_2

    .line 28
    return v2

    .line 29
    :cond_2
    return v0
.end method
