.class final Landroidx/media3/exoplayer/analytics/i4$b;
.super Ljava/lang/Object;
.source "PlaybackStatsListener.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/analytics/i4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field private A:J

.field private B:J

.field private C:J

.field private D:J

.field private E:J

.field private F:I

.field private G:I

.field private H:I

.field private I:J

.field private J:Z

.field private K:Z

.field private L:Z

.field private M:Z

.field private N:Z

.field private O:J

.field private P:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private Q:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private R:J

.field private S:J

.field private T:F

.field private final a:Z

.field private final b:[J

.field private final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/analytics/h4$c;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "[J>;"
        }
    .end annotation
.end field

.field private final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/analytics/h4$b;",
            ">;"
        }
    .end annotation
.end field

.field private final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/analytics/h4$b;",
            ">;"
        }
    .end annotation
.end field

.field private final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/analytics/h4$a;",
            ">;"
        }
    .end annotation
.end field

.field private final h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/analytics/h4$a;",
            ">;"
        }
    .end annotation
.end field

.field private final i:Z

.field private j:J

.field private k:Z

.field private l:Z

.field private m:Z

.field private n:I

.field private o:I

.field private p:I

.field private q:I

.field private r:J

.field private s:I

.field private t:J

.field private u:J

.field private v:J

.field private w:J

.field private x:J

.field private y:J

.field private z:J


# direct methods
.method public constructor <init>(ZLandroidx/media3/exoplayer/analytics/b$b;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->a:Z

    .line 6
    const/16 v0, 0x10

    .line 8
    new-array v0, v0, [J

    .line 10
    iput-object v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->b:[J

    .line 12
    if-eqz p1, :cond_0

    .line 14
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 22
    :goto_0
    iput-object v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->c:Ljava/util/List;

    .line 24
    if-eqz p1, :cond_1

    .line 26
    new-instance v0, Ljava/util/ArrayList;

    .line 28
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 34
    :goto_1
    iput-object v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->d:Ljava/util/List;

    .line 36
    if-eqz p1, :cond_2

    .line 38
    new-instance v0, Ljava/util/ArrayList;

    .line 40
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 46
    :goto_2
    iput-object v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->e:Ljava/util/List;

    .line 48
    if-eqz p1, :cond_3

    .line 50
    new-instance v0, Ljava/util/ArrayList;

    .line 52
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 55
    goto :goto_3

    .line 56
    :cond_3
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 58
    :goto_3
    iput-object v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->f:Ljava/util/List;

    .line 60
    if-eqz p1, :cond_4

    .line 62
    new-instance v0, Ljava/util/ArrayList;

    .line 64
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 67
    goto :goto_4

    .line 68
    :cond_4
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 70
    :goto_4
    iput-object v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->g:Ljava/util/List;

    .line 72
    if-eqz p1, :cond_5

    .line 74
    new-instance p1, Ljava/util/ArrayList;

    .line 76
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 79
    goto :goto_5

    .line 80
    :cond_5
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 82
    :goto_5
    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->h:Ljava/util/List;

    .line 84
    const/4 p1, 0x0

    .line 85
    iput p1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->H:I

    .line 87
    iget-wide v0, p2, Landroidx/media3/exoplayer/analytics/b$b;->a:J

    .line 89
    iput-wide v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->I:J

    .line 91
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 96
    iput-wide v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->j:J

    .line 98
    iput-wide v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->r:J

    .line 100
    iget-object p2, p2, Landroidx/media3/exoplayer/analytics/b$b;->d:Landroidx/media3/exoplayer/source/s0$b;

    .line 102
    if-eqz p2, :cond_6

    .line 104
    invoke-virtual {p2}, Landroidx/media3/exoplayer/source/s0$b;->c()Z

    .line 107
    move-result p2

    .line 108
    if-eqz p2, :cond_6

    .line 110
    const/4 p1, 0x1

    .line 111
    :cond_6
    iput-boolean p1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->i:Z

    .line 113
    const-wide/16 p1, -0x1

    .line 115
    iput-wide p1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->u:J

    .line 117
    iput-wide p1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->t:J

    .line 119
    const/4 p1, -0x1

    .line 120
    iput p1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->s:I

    .line 122
    const/high16 p1, 0x3f800000    # 1.0f

    .line 124
    iput p1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->T:F

    .line 126
    return-void
.end method

.method private b(J)[J
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->d:Ljava/util/List;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroidx/appcompat/view/menu/d;->a(Ljava/util/List;I)Ljava/lang/Object;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, [J

    .line 10
    const/4 v2, 0x0

    .line 11
    aget-wide v3, v0, v2

    .line 13
    aget-wide v5, v0, v1

    .line 15
    sub-long v3, p1, v3

    .line 17
    long-to-float v0, v3

    .line 18
    iget v3, p0, Landroidx/media3/exoplayer/analytics/i4$b;->T:F

    .line 20
    mul-float/2addr v0, v3

    .line 21
    float-to-long v3, v0

    .line 22
    add-long/2addr v5, v3

    .line 23
    const/4 v0, 0x2

    .line 24
    new-array v0, v0, [J

    .line 26
    aput-wide p1, v0, v2

    .line 28
    aput-wide v5, v0, v1

    .line 30
    return-object v0
.end method

.method private static c(II)Z
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/16 v1, 0xe

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v3, 0x1

    .line 6
    if-eq p0, v3, :cond_0

    .line 8
    if-eq p0, v2, :cond_0

    .line 10
    if-eq p0, v1, :cond_0

    .line 12
    return v0

    .line 13
    :cond_0
    if-eq p1, v3, :cond_1

    .line 15
    if-eq p1, v2, :cond_1

    .line 17
    if-eq p1, v1, :cond_1

    .line 19
    const/4 p0, 0x3

    .line 20
    if-eq p1, p0, :cond_1

    .line 22
    const/4 p0, 0x4

    .line 23
    if-eq p1, p0, :cond_1

    .line 25
    const/16 p0, 0x9

    .line 27
    if-eq p1, p0, :cond_1

    .line 29
    const/16 p0, 0xb

    .line 31
    if-eq p1, p0, :cond_1

    .line 33
    return v3

    .line 34
    :cond_1
    return v0
.end method

.method private static d(I)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    if-eq p0, v0, :cond_1

    .line 4
    const/4 v0, 0x7

    .line 5
    if-ne p0, v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0

    .line 10
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 11
    return p0
.end method

.method private static e(I)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    if-eq p0, v0, :cond_1

    .line 4
    const/4 v0, 0x4

    .line 5
    if-eq p0, v0, :cond_1

    .line 7
    const/16 v0, 0x9

    .line 9
    if-ne p0, v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 15
    return p0
.end method

.method private static f(I)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x6

    .line 2
    if-eq p0, v0, :cond_1

    .line 4
    const/4 v0, 0x7

    .line 5
    if-eq p0, v0, :cond_1

    .line 7
    const/16 v0, 0xa

    .line 9
    if-ne p0, v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 15
    return p0
.end method

.method private g(J)V
    .locals 7

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->H:I

    .line 3
    const/4 v1, 0x3

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->Q:Landroidx/media3/common/m0;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    iget v0, v0, Landroidx/media3/common/m0;->j:I

    .line 12
    const/4 v1, -0x1

    .line 13
    if-eq v0, v1, :cond_0

    .line 15
    iget-wide v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->S:J

    .line 17
    sub-long v1, p1, v1

    .line 19
    long-to-float v1, v1

    .line 20
    iget v2, p0, Landroidx/media3/exoplayer/analytics/i4$b;->T:F

    .line 22
    mul-float/2addr v1, v2

    .line 23
    float-to-long v1, v1

    .line 24
    iget-wide v3, p0, Landroidx/media3/exoplayer/analytics/i4$b;->z:J

    .line 26
    add-long/2addr v3, v1

    .line 27
    iput-wide v3, p0, Landroidx/media3/exoplayer/analytics/i4$b;->z:J

    .line 29
    iget-wide v3, p0, Landroidx/media3/exoplayer/analytics/i4$b;->A:J

    .line 31
    int-to-long v5, v0

    .line 32
    mul-long/2addr v1, v5

    .line 33
    add-long/2addr v1, v3

    .line 34
    iput-wide v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->A:J

    .line 36
    :cond_0
    iput-wide p1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->S:J

    .line 38
    return-void
.end method

.method private h(J)V
    .locals 9

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->H:I

    .line 3
    const/4 v1, 0x3

    .line 4
    if-ne v0, v1, :cond_1

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->P:Landroidx/media3/common/m0;

    .line 8
    if-eqz v0, :cond_1

    .line 10
    iget-wide v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->R:J

    .line 12
    sub-long v1, p1, v1

    .line 14
    long-to-float v1, v1

    .line 15
    iget v2, p0, Landroidx/media3/exoplayer/analytics/i4$b;->T:F

    .line 17
    mul-float/2addr v1, v2

    .line 18
    float-to-long v1, v1

    .line 19
    iget v3, v0, Landroidx/media3/common/m0;->x:I

    .line 21
    const/4 v4, -0x1

    .line 22
    if-eq v3, v4, :cond_0

    .line 24
    iget-wide v5, p0, Landroidx/media3/exoplayer/analytics/i4$b;->v:J

    .line 26
    add-long/2addr v5, v1

    .line 27
    iput-wide v5, p0, Landroidx/media3/exoplayer/analytics/i4$b;->v:J

    .line 29
    iget-wide v5, p0, Landroidx/media3/exoplayer/analytics/i4$b;->w:J

    .line 31
    int-to-long v7, v3

    .line 32
    mul-long/2addr v7, v1

    .line 33
    add-long/2addr v7, v5

    .line 34
    iput-wide v7, p0, Landroidx/media3/exoplayer/analytics/i4$b;->w:J

    .line 36
    :cond_0
    iget v0, v0, Landroidx/media3/common/m0;->j:I

    .line 38
    if-eq v0, v4, :cond_1

    .line 40
    iget-wide v3, p0, Landroidx/media3/exoplayer/analytics/i4$b;->x:J

    .line 42
    add-long/2addr v3, v1

    .line 43
    iput-wide v3, p0, Landroidx/media3/exoplayer/analytics/i4$b;->x:J

    .line 45
    iget-wide v3, p0, Landroidx/media3/exoplayer/analytics/i4$b;->y:J

    .line 47
    int-to-long v5, v0

    .line 48
    mul-long/2addr v1, v5

    .line 49
    add-long/2addr v1, v3

    .line 50
    iput-wide v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->y:J

    .line 52
    :cond_1
    iput-wide p1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->R:J

    .line 54
    return-void
.end method

.method private i(Landroidx/media3/exoplayer/analytics/b$b;Landroidx/media3/common/m0;)V
    .locals 4
    .param p2    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->Q:Landroidx/media3/common/m0;

    .line 3
    invoke-static {v0, p2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-wide v0, p1, Landroidx/media3/exoplayer/analytics/b$b;->a:J

    .line 12
    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/analytics/i4$b;->g(J)V

    .line 15
    if-eqz p2, :cond_1

    .line 17
    iget-wide v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->u:J

    .line 19
    const-wide/16 v2, -0x1

    .line 21
    cmp-long v0, v0, v2

    .line 23
    if-nez v0, :cond_1

    .line 25
    iget v0, p2, Landroidx/media3/common/m0;->j:I

    .line 27
    const/4 v1, -0x1

    .line 28
    if-eq v0, v1, :cond_1

    .line 30
    int-to-long v0, v0

    .line 31
    iput-wide v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->u:J

    .line 33
    :cond_1
    iput-object p2, p0, Landroidx/media3/exoplayer/analytics/i4$b;->Q:Landroidx/media3/common/m0;

    .line 35
    iget-boolean v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->a:Z

    .line 37
    if-eqz v0, :cond_2

    .line 39
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->f:Ljava/util/List;

    .line 41
    new-instance v1, Landroidx/media3/exoplayer/analytics/h4$b;

    .line 43
    invoke-direct {v1, p1, p2}, Landroidx/media3/exoplayer/analytics/h4$b;-><init>(Landroidx/media3/exoplayer/analytics/b$b;Landroidx/media3/common/m0;)V

    .line 46
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 49
    :cond_2
    :goto_0
    return-void
.end method

.method private j(J)V
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->H:I

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/analytics/i4$b;->f(I)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget-wide v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->O:J

    .line 11
    sub-long/2addr p1, v0

    .line 12
    iget-wide v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->r:J

    .line 14
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 19
    cmp-long v2, v0, v2

    .line 21
    if-eqz v2, :cond_0

    .line 23
    cmp-long v0, p1, v0

    .line 25
    if-lez v0, :cond_1

    .line 27
    :cond_0
    iput-wide p1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->r:J

    .line 29
    :cond_1
    return-void
.end method

.method private k(JJ)V
    .locals 9

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x1

    .line 4
    iget-boolean v3, p0, Landroidx/media3/exoplayer/analytics/i4$b;->a:Z

    .line 6
    if-nez v3, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget v3, p0, Landroidx/media3/exoplayer/analytics/i4$b;->H:I

    .line 11
    const/4 v4, 0x3

    .line 12
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 17
    if-eq v3, v4, :cond_2

    .line 19
    cmp-long v3, p3, v5

    .line 21
    if-nez v3, :cond_1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object v3, p0, Landroidx/media3/exoplayer/analytics/i4$b;->d:Ljava/util/List;

    .line 26
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 29
    move-result v3

    .line 30
    if-nez v3, :cond_2

    .line 32
    iget-object v3, p0, Landroidx/media3/exoplayer/analytics/i4$b;->d:Ljava/util/List;

    .line 34
    invoke-static {v3, v2}, Landroidx/appcompat/view/menu/d;->a(Ljava/util/List;I)Ljava/lang/Object;

    .line 37
    move-result-object v3

    .line 38
    check-cast v3, [J

    .line 40
    aget-wide v7, v3, v2

    .line 42
    cmp-long v3, v7, p3

    .line 44
    if-eqz v3, :cond_2

    .line 46
    iget-object v3, p0, Landroidx/media3/exoplayer/analytics/i4$b;->d:Ljava/util/List;

    .line 48
    new-array v4, v1, [J

    .line 50
    aput-wide p1, v4, v0

    .line 52
    aput-wide v7, v4, v2

    .line 54
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 57
    :cond_2
    cmp-long v3, p3, v5

    .line 59
    if-eqz v3, :cond_3

    .line 61
    iget-object v3, p0, Landroidx/media3/exoplayer/analytics/i4$b;->d:Ljava/util/List;

    .line 63
    new-array v1, v1, [J

    .line 65
    aput-wide p1, v1, v0

    .line 67
    aput-wide p3, v1, v2

    .line 69
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 72
    return-void

    .line 73
    :cond_3
    iget-object p3, p0, Landroidx/media3/exoplayer/analytics/i4$b;->d:Ljava/util/List;

    .line 75
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 78
    move-result p3

    .line 79
    if-nez p3, :cond_4

    .line 81
    iget-object p3, p0, Landroidx/media3/exoplayer/analytics/i4$b;->d:Ljava/util/List;

    .line 83
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/analytics/i4$b;->b(J)[J

    .line 86
    move-result-object p1

    .line 87
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 90
    :cond_4
    :goto_0
    return-void
.end method

.method private l(Landroidx/media3/exoplayer/analytics/b$b;Landroidx/media3/common/m0;)V
    .locals 6
    .param p2    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->P:Landroidx/media3/common/m0;

    .line 3
    invoke-static {v0, p2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-wide v0, p1, Landroidx/media3/exoplayer/analytics/b$b;->a:J

    .line 12
    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/analytics/i4$b;->h(J)V

    .line 15
    if-eqz p2, :cond_2

    .line 17
    iget v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->s:I

    .line 19
    const/4 v1, -0x1

    .line 20
    if-ne v0, v1, :cond_1

    .line 22
    iget v0, p2, Landroidx/media3/common/m0;->x:I

    .line 24
    if-eq v0, v1, :cond_1

    .line 26
    iput v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->s:I

    .line 28
    :cond_1
    iget-wide v2, p0, Landroidx/media3/exoplayer/analytics/i4$b;->t:J

    .line 30
    const-wide/16 v4, -0x1

    .line 32
    cmp-long v0, v2, v4

    .line 34
    if-nez v0, :cond_2

    .line 36
    iget v0, p2, Landroidx/media3/common/m0;->j:I

    .line 38
    if-eq v0, v1, :cond_2

    .line 40
    int-to-long v0, v0

    .line 41
    iput-wide v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->t:J

    .line 43
    :cond_2
    iput-object p2, p0, Landroidx/media3/exoplayer/analytics/i4$b;->P:Landroidx/media3/common/m0;

    .line 45
    iget-boolean v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->a:Z

    .line 47
    if-eqz v0, :cond_3

    .line 49
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->e:Ljava/util/List;

    .line 51
    new-instance v1, Landroidx/media3/exoplayer/analytics/h4$b;

    .line 53
    invoke-direct {v1, p1, p2}, Landroidx/media3/exoplayer/analytics/h4$b;-><init>(Landroidx/media3/exoplayer/analytics/b$b;Landroidx/media3/common/m0;)V

    .line 56
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 59
    :cond_3
    :goto_0
    return-void
.end method

.method private q(Landroidx/media3/common/m1;)I
    .locals 5

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/media3/common/m1;->getPlaybackState()I

    .line 4
    move-result v0

    .line 5
    iget-boolean v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->J:Z

    .line 7
    if-eqz v1, :cond_0

    .line 9
    iget-boolean v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->K:Z

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 p1, 0x5

    .line 14
    return p1

    .line 15
    :cond_0
    iget-boolean v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->M:Z

    .line 17
    if-eqz v1, :cond_1

    .line 19
    const/16 p1, 0xd

    .line 21
    return p1

    .line 22
    :cond_1
    iget-boolean v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->K:Z

    .line 24
    if-nez v1, :cond_2

    .line 26
    iget-boolean p1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->N:Z

    .line 28
    return p1

    .line 29
    :cond_2
    iget-boolean v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->L:Z

    .line 31
    const/16 v2, 0xe

    .line 33
    if-eqz v1, :cond_3

    .line 35
    return v2

    .line 36
    :cond_3
    const/4 v1, 0x4

    .line 37
    if-ne v0, v1, :cond_4

    .line 39
    const/16 p1, 0xb

    .line 41
    return p1

    .line 42
    :cond_4
    const/4 v3, 0x1

    .line 43
    const/4 v4, 0x2

    .line 44
    if-ne v0, v4, :cond_9

    .line 46
    iget v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->H:I

    .line 48
    if-eqz v0, :cond_8

    .line 50
    if-eq v0, v3, :cond_8

    .line 52
    if-eq v0, v4, :cond_8

    .line 54
    if-ne v0, v2, :cond_5

    .line 56
    goto :goto_0

    .line 57
    :cond_5
    invoke-interface {p1}, Landroidx/media3/common/m1;->p0()Z

    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_6

    .line 63
    const/4 p1, 0x7

    .line 64
    return p1

    .line 65
    :cond_6
    invoke-interface {p1}, Landroidx/media3/common/m1;->M1()I

    .line 68
    move-result p1

    .line 69
    if-eqz p1, :cond_7

    .line 71
    const/16 p1, 0xa

    .line 73
    return p1

    .line 74
    :cond_7
    const/4 p1, 0x6

    .line 75
    return p1

    .line 76
    :cond_8
    :goto_0
    return v4

    .line 77
    :cond_9
    const/4 v2, 0x3

    .line 78
    if-ne v0, v2, :cond_c

    .line 80
    invoke-interface {p1}, Landroidx/media3/common/m1;->p0()Z

    .line 83
    move-result v0

    .line 84
    if-nez v0, :cond_a

    .line 86
    return v1

    .line 87
    :cond_a
    invoke-interface {p1}, Landroidx/media3/common/m1;->M1()I

    .line 90
    move-result p1

    .line 91
    if-eqz p1, :cond_b

    .line 93
    const/16 p1, 0x9

    .line 95
    return p1

    .line 96
    :cond_b
    return v2

    .line 97
    :cond_c
    if-ne v0, v3, :cond_d

    .line 99
    iget p1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->H:I

    .line 101
    if-eqz p1, :cond_d

    .line 103
    const/16 p1, 0xc

    .line 105
    return p1

    .line 106
    :cond_d
    iget p1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->H:I

    .line 108
    return p1
.end method

.method private r(ILandroidx/media3/exoplayer/analytics/b$b;)V
    .locals 10

    .prologue
    .line 1
    iget-wide v0, p2, Landroidx/media3/exoplayer/analytics/b$b;->a:J

    .line 3
    iget-wide v2, p0, Landroidx/media3/exoplayer/analytics/i4$b;->I:J

    .line 5
    cmp-long v0, v0, v2

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x1

    .line 9
    if-ltz v0, :cond_0

    .line 11
    move v0, v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v1

    .line 14
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 17
    iget-wide v3, p2, Landroidx/media3/exoplayer/analytics/b$b;->a:J

    .line 19
    iget-wide v5, p0, Landroidx/media3/exoplayer/analytics/i4$b;->I:J

    .line 21
    sub-long v5, v3, v5

    .line 23
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->b:[J

    .line 25
    iget v7, p0, Landroidx/media3/exoplayer/analytics/i4$b;->H:I

    .line 27
    aget-wide v8, v0, v7

    .line 29
    add-long/2addr v8, v5

    .line 30
    aput-wide v8, v0, v7

    .line 32
    iget-wide v5, p0, Landroidx/media3/exoplayer/analytics/i4$b;->j:J

    .line 34
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 39
    cmp-long v0, v5, v8

    .line 41
    if-nez v0, :cond_1

    .line 43
    iput-wide v3, p0, Landroidx/media3/exoplayer/analytics/i4$b;->j:J

    .line 45
    :cond_1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->m:Z

    .line 47
    invoke-static {v7, p1}, Landroidx/media3/exoplayer/analytics/i4$b;->c(II)Z

    .line 50
    move-result v3

    .line 51
    or-int/2addr v0, v3

    .line 52
    iput-boolean v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->m:Z

    .line 54
    iget-boolean v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->k:Z

    .line 56
    invoke-static {p1}, Landroidx/media3/exoplayer/analytics/i4$b;->e(I)Z

    .line 59
    move-result v3

    .line 60
    or-int/2addr v0, v3

    .line 61
    iput-boolean v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->k:Z

    .line 63
    iget-boolean v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->l:Z

    .line 65
    const/16 v3, 0xb

    .line 67
    if-ne p1, v3, :cond_2

    .line 69
    move v1, v2

    .line 70
    :cond_2
    or-int/2addr v0, v1

    .line 71
    iput-boolean v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->l:Z

    .line 73
    iget v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->H:I

    .line 75
    invoke-static {v0}, Landroidx/media3/exoplayer/analytics/i4$b;->d(I)Z

    .line 78
    move-result v0

    .line 79
    if-nez v0, :cond_3

    .line 81
    invoke-static {p1}, Landroidx/media3/exoplayer/analytics/i4$b;->d(I)Z

    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_3

    .line 87
    iget v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->n:I

    .line 89
    add-int/2addr v0, v2

    .line 90
    iput v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->n:I

    .line 92
    :cond_3
    const/4 v0, 0x5

    .line 93
    if-ne p1, v0, :cond_4

    .line 95
    iget v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->p:I

    .line 97
    add-int/2addr v0, v2

    .line 98
    iput v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->p:I

    .line 100
    :cond_4
    iget v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->H:I

    .line 102
    invoke-static {v0}, Landroidx/media3/exoplayer/analytics/i4$b;->f(I)Z

    .line 105
    move-result v0

    .line 106
    if-nez v0, :cond_5

    .line 108
    invoke-static {p1}, Landroidx/media3/exoplayer/analytics/i4$b;->f(I)Z

    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_5

    .line 114
    iget v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->q:I

    .line 116
    add-int/2addr v0, v2

    .line 117
    iput v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->q:I

    .line 119
    iget-wide v0, p2, Landroidx/media3/exoplayer/analytics/b$b;->a:J

    .line 121
    iput-wide v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->O:J

    .line 123
    :cond_5
    iget v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->H:I

    .line 125
    invoke-static {v0}, Landroidx/media3/exoplayer/analytics/i4$b;->f(I)Z

    .line 128
    move-result v0

    .line 129
    if-eqz v0, :cond_6

    .line 131
    iget v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->H:I

    .line 133
    const/4 v1, 0x7

    .line 134
    if-eq v0, v1, :cond_6

    .line 136
    if-ne p1, v1, :cond_6

    .line 138
    iget v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->o:I

    .line 140
    add-int/2addr v0, v2

    .line 141
    iput v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->o:I

    .line 143
    :cond_6
    iget-wide v0, p2, Landroidx/media3/exoplayer/analytics/b$b;->a:J

    .line 145
    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/analytics/i4$b;->j(J)V

    .line 148
    iput p1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->H:I

    .line 150
    iget-wide v0, p2, Landroidx/media3/exoplayer/analytics/b$b;->a:J

    .line 152
    iput-wide v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->I:J

    .line 154
    iget-boolean v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->a:Z

    .line 156
    if-eqz v0, :cond_7

    .line 158
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->c:Ljava/util/List;

    .line 160
    new-instance v1, Landroidx/media3/exoplayer/analytics/h4$c;

    .line 162
    invoke-direct {v1, p2, p1}, Landroidx/media3/exoplayer/analytics/h4$c;-><init>(Landroidx/media3/exoplayer/analytics/b$b;I)V

    .line 165
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 168
    :cond_7
    return-void
.end method


# virtual methods
.method public a(Z)Landroidx/media3/exoplayer/analytics/h4;
    .locals 63

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/media3/exoplayer/analytics/i4$b;->b:[J

    .line 5
    iget-object v2, v0, Landroidx/media3/exoplayer/analytics/i4$b;->d:Ljava/util/List;

    .line 7
    const-wide/16 v3, 0x0

    .line 9
    if-nez p1, :cond_1

    .line 11
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 14
    move-result-wide v1

    .line 15
    iget-object v5, v0, Landroidx/media3/exoplayer/analytics/i4$b;->b:[J

    .line 17
    const/16 v6, 0x10

    .line 19
    invoke-static {v5, v6}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 22
    move-result-object v5

    .line 23
    iget-wide v6, v0, Landroidx/media3/exoplayer/analytics/i4$b;->I:J

    .line 25
    sub-long v6, v1, v6

    .line 27
    invoke-static {v3, v4, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 30
    move-result-wide v6

    .line 31
    iget v8, v0, Landroidx/media3/exoplayer/analytics/i4$b;->H:I

    .line 33
    aget-wide v9, v5, v8

    .line 35
    add-long/2addr v9, v6

    .line 36
    aput-wide v9, v5, v8

    .line 38
    invoke-direct {v0, v1, v2}, Landroidx/media3/exoplayer/analytics/i4$b;->j(J)V

    .line 41
    invoke-direct {v0, v1, v2}, Landroidx/media3/exoplayer/analytics/i4$b;->h(J)V

    .line 44
    invoke-direct {v0, v1, v2}, Landroidx/media3/exoplayer/analytics/i4$b;->g(J)V

    .line 47
    new-instance v6, Ljava/util/ArrayList;

    .line 49
    iget-object v7, v0, Landroidx/media3/exoplayer/analytics/i4$b;->d:Ljava/util/List;

    .line 51
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 54
    iget-boolean v7, v0, Landroidx/media3/exoplayer/analytics/i4$b;->a:Z

    .line 56
    if-eqz v7, :cond_0

    .line 58
    iget v7, v0, Landroidx/media3/exoplayer/analytics/i4$b;->H:I

    .line 60
    const/4 v8, 0x3

    .line 61
    if-ne v7, v8, :cond_0

    .line 63
    invoke-direct {v0, v1, v2}, Landroidx/media3/exoplayer/analytics/i4$b;->b(J)[J

    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 70
    :cond_0
    move-object v9, v5

    .line 71
    move-object v11, v6

    .line 72
    goto :goto_0

    .line 73
    :cond_1
    move-object v9, v1

    .line 74
    move-object v11, v2

    .line 75
    :goto_0
    iget-boolean v1, v0, Landroidx/media3/exoplayer/analytics/i4$b;->m:Z

    .line 77
    const/4 v5, 0x1

    .line 78
    if-nez v1, :cond_3

    .line 80
    iget-boolean v1, v0, Landroidx/media3/exoplayer/analytics/i4$b;->k:Z

    .line 82
    if-nez v1, :cond_2

    .line 84
    goto :goto_1

    .line 85
    :cond_2
    const/4 v1, 0x0

    .line 86
    goto :goto_2

    .line 87
    :cond_3
    :goto_1
    move v1, v5

    .line 88
    :goto_2
    if-eqz v1, :cond_4

    .line 90
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 95
    :goto_3
    move-wide/from16 v18, v6

    .line 97
    goto :goto_4

    .line 98
    :cond_4
    const/4 v6, 0x2

    .line 99
    aget-wide v6, v9, v6

    .line 101
    goto :goto_3

    .line 102
    :goto_4
    aget-wide v6, v9, v5

    .line 104
    cmp-long v3, v6, v3

    .line 106
    if-lez v3, :cond_5

    .line 108
    move/from16 v17, v5

    .line 110
    goto :goto_5

    .line 111
    :cond_5
    const/16 v17, 0x0

    .line 113
    :goto_5
    if-eqz p1, :cond_6

    .line 115
    iget-object v3, v0, Landroidx/media3/exoplayer/analytics/i4$b;->e:Ljava/util/List;

    .line 117
    :goto_6
    move-object/from16 v28, v3

    .line 119
    goto :goto_7

    .line 120
    :cond_6
    new-instance v3, Ljava/util/ArrayList;

    .line 122
    iget-object v4, v0, Landroidx/media3/exoplayer/analytics/i4$b;->e:Ljava/util/List;

    .line 124
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 127
    goto :goto_6

    .line 128
    :goto_7
    if-eqz p1, :cond_7

    .line 130
    iget-object v3, v0, Landroidx/media3/exoplayer/analytics/i4$b;->f:Ljava/util/List;

    .line 132
    :goto_8
    move-object/from16 v29, v3

    .line 134
    goto :goto_9

    .line 135
    :cond_7
    new-instance v3, Ljava/util/ArrayList;

    .line 137
    iget-object v4, v0, Landroidx/media3/exoplayer/analytics/i4$b;->f:Ljava/util/List;

    .line 139
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 142
    goto :goto_8

    .line 143
    :goto_9
    new-instance v7, Landroidx/media3/exoplayer/analytics/h4;

    .line 145
    if-eqz p1, :cond_8

    .line 147
    iget-object v3, v0, Landroidx/media3/exoplayer/analytics/i4$b;->c:Ljava/util/List;

    .line 149
    :goto_a
    move-object v10, v3

    .line 150
    goto :goto_b

    .line 151
    :cond_8
    new-instance v3, Ljava/util/ArrayList;

    .line 153
    iget-object v4, v0, Landroidx/media3/exoplayer/analytics/i4$b;->c:Ljava/util/List;

    .line 155
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 158
    goto :goto_a

    .line 159
    :goto_b
    iget-wide v12, v0, Landroidx/media3/exoplayer/analytics/i4$b;->j:J

    .line 161
    iget-boolean v14, v0, Landroidx/media3/exoplayer/analytics/i4$b;->K:Z

    .line 163
    iget-boolean v3, v0, Landroidx/media3/exoplayer/analytics/i4$b;->k:Z

    .line 165
    xor-int/lit8 v15, v3, 0x1

    .line 167
    iget-boolean v3, v0, Landroidx/media3/exoplayer/analytics/i4$b;->l:Z

    .line 169
    xor-int/lit8 v20, v1, 0x1

    .line 171
    iget v1, v0, Landroidx/media3/exoplayer/analytics/i4$b;->n:I

    .line 173
    iget v4, v0, Landroidx/media3/exoplayer/analytics/i4$b;->o:I

    .line 175
    iget v6, v0, Landroidx/media3/exoplayer/analytics/i4$b;->p:I

    .line 177
    iget v8, v0, Landroidx/media3/exoplayer/analytics/i4$b;->q:I

    .line 179
    move/from16 v21, v3

    .line 181
    iget-wide v2, v0, Landroidx/media3/exoplayer/analytics/i4$b;->r:J

    .line 183
    iget-boolean v5, v0, Landroidx/media3/exoplayer/analytics/i4$b;->i:Z

    .line 185
    move/from16 v23, v1

    .line 187
    move-wide/from16 v25, v2

    .line 189
    iget-wide v1, v0, Landroidx/media3/exoplayer/analytics/i4$b;->v:J

    .line 191
    move-wide/from16 v30, v1

    .line 193
    iget-wide v1, v0, Landroidx/media3/exoplayer/analytics/i4$b;->w:J

    .line 195
    move-wide/from16 v32, v1

    .line 197
    iget-wide v1, v0, Landroidx/media3/exoplayer/analytics/i4$b;->x:J

    .line 199
    move-wide/from16 v34, v1

    .line 201
    iget-wide v1, v0, Landroidx/media3/exoplayer/analytics/i4$b;->y:J

    .line 203
    move-wide/from16 v36, v1

    .line 205
    iget-wide v1, v0, Landroidx/media3/exoplayer/analytics/i4$b;->z:J

    .line 207
    move-wide/from16 v38, v1

    .line 209
    iget-wide v1, v0, Landroidx/media3/exoplayer/analytics/i4$b;->A:J

    .line 211
    iget v3, v0, Landroidx/media3/exoplayer/analytics/i4$b;->s:I

    .line 213
    move-wide/from16 v40, v1

    .line 215
    const/4 v1, -0x1

    .line 216
    if-ne v3, v1, :cond_9

    .line 218
    const/16 v42, 0x0

    .line 220
    goto :goto_c

    .line 221
    :cond_9
    const/16 v42, 0x1

    .line 223
    :goto_c
    iget-wide v1, v0, Landroidx/media3/exoplayer/analytics/i4$b;->t:J

    .line 225
    const-wide/16 v43, -0x1

    .line 227
    cmp-long v24, v1, v43

    .line 229
    move-wide/from16 v44, v43

    .line 231
    if-nez v24, :cond_a

    .line 233
    const/16 v43, 0x0

    .line 235
    :goto_d
    move-wide/from16 v46, v1

    .line 237
    goto :goto_e

    .line 238
    :cond_a
    const/16 v43, 0x1

    .line 240
    goto :goto_d

    .line 241
    :goto_e
    iget-wide v1, v0, Landroidx/media3/exoplayer/analytics/i4$b;->u:J

    .line 243
    cmp-long v24, v1, v44

    .line 245
    move-wide/from16 v45, v46

    .line 247
    if-nez v24, :cond_b

    .line 249
    const/16 v47, 0x0

    .line 251
    :goto_f
    move-wide/from16 v48, v1

    .line 253
    goto :goto_10

    .line 254
    :cond_b
    const/16 v47, 0x1

    .line 256
    goto :goto_f

    .line 257
    :goto_10
    iget-wide v1, v0, Landroidx/media3/exoplayer/analytics/i4$b;->B:J

    .line 259
    move-wide/from16 v50, v1

    .line 261
    iget-wide v1, v0, Landroidx/media3/exoplayer/analytics/i4$b;->C:J

    .line 263
    move-wide/from16 v52, v1

    .line 265
    iget-wide v1, v0, Landroidx/media3/exoplayer/analytics/i4$b;->D:J

    .line 267
    move-wide/from16 v54, v1

    .line 269
    iget-wide v1, v0, Landroidx/media3/exoplayer/analytics/i4$b;->E:J

    .line 271
    move-wide/from16 v56, v1

    .line 273
    iget v1, v0, Landroidx/media3/exoplayer/analytics/i4$b;->F:I

    .line 275
    if-lez v1, :cond_c

    .line 277
    const/16 v58, 0x1

    .line 279
    goto :goto_11

    .line 280
    :cond_c
    const/16 v58, 0x0

    .line 282
    :goto_11
    iget v2, v0, Landroidx/media3/exoplayer/analytics/i4$b;->G:I

    .line 284
    move/from16 v59, v1

    .line 286
    iget-object v1, v0, Landroidx/media3/exoplayer/analytics/i4$b;->g:Ljava/util/List;

    .line 288
    move-object/from16 v61, v1

    .line 290
    iget-object v1, v0, Landroidx/media3/exoplayer/analytics/i4$b;->h:Ljava/util/List;

    .line 292
    move/from16 v24, v8

    .line 294
    const/4 v8, 0x1

    .line 295
    move-object/from16 v62, v1

    .line 297
    move/from16 v60, v2

    .line 299
    move/from16 v44, v3

    .line 301
    move/from16 v22, v4

    .line 303
    move/from16 v27, v5

    .line 305
    move/from16 v16, v21

    .line 307
    move/from16 v21, v23

    .line 309
    move/from16 v23, v6

    .line 311
    invoke-direct/range {v7 .. v62}, Landroidx/media3/exoplayer/analytics/h4;-><init>(I[JLjava/util/List;Ljava/util/List;JIIIIJIIIIIJILjava/util/List;Ljava/util/List;JJJJJJIIIJIJJJJJIIILjava/util/List;Ljava/util/List;)V

    .line 314
    return-object v7
.end method

.method public m(Landroidx/media3/common/m1;Landroidx/media3/exoplayer/analytics/b$b;ZJZIZZLandroidx/media3/common/PlaybackException;Ljava/lang/Exception;JJLandroidx/media3/common/m0;Landroidx/media3/common/m0;Landroidx/media3/common/b5;)V
    .locals 14
    .param p10    # Landroidx/media3/common/PlaybackException;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p11    # Ljava/lang/Exception;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p16    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p17    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p18    # Landroidx/media3/common/b5;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p2

    .line 3
    move-wide/from16 v1, p4

    .line 5
    move-object/from16 v3, p10

    .line 7
    move-object/from16 v4, p11

    .line 9
    move-object/from16 v5, p16

    .line 11
    move-object/from16 v6, p17

    .line 13
    move-object/from16 v7, p18

    .line 15
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 20
    cmp-long v10, v1, v8

    .line 22
    const/4 v11, 0x1

    .line 23
    if-eqz v10, :cond_0

    .line 25
    iget-wide v12, v0, Landroidx/media3/exoplayer/analytics/b$b;->a:J

    .line 27
    invoke-direct {p0, v12, v13, v1, v2}, Landroidx/media3/exoplayer/analytics/i4$b;->k(JJ)V

    .line 30
    iput-boolean v11, p0, Landroidx/media3/exoplayer/analytics/i4$b;->J:Z

    .line 32
    :cond_0
    invoke-interface {p1}, Landroidx/media3/common/m1;->getPlaybackState()I

    .line 35
    move-result v1

    .line 36
    const/4 v2, 0x2

    .line 37
    const/4 v10, 0x0

    .line 38
    if-eq v1, v2, :cond_1

    .line 40
    iput-boolean v10, p0, Landroidx/media3/exoplayer/analytics/i4$b;->J:Z

    .line 42
    :cond_1
    invoke-interface {p1}, Landroidx/media3/common/m1;->getPlaybackState()I

    .line 45
    move-result v1

    .line 46
    if-eq v1, v11, :cond_2

    .line 48
    const/4 v12, 0x4

    .line 49
    if-eq v1, v12, :cond_2

    .line 51
    if-eqz p6, :cond_3

    .line 53
    :cond_2
    iput-boolean v10, p0, Landroidx/media3/exoplayer/analytics/i4$b;->L:Z

    .line 55
    :cond_3
    if-eqz v3, :cond_4

    .line 57
    iput-boolean v11, p0, Landroidx/media3/exoplayer/analytics/i4$b;->M:Z

    .line 59
    iget v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->F:I

    .line 61
    add-int/2addr v1, v11

    .line 62
    iput v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->F:I

    .line 64
    iget-boolean v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->a:Z

    .line 66
    if-eqz v1, :cond_5

    .line 68
    iget-object v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->g:Ljava/util/List;

    .line 70
    new-instance v10, Landroidx/media3/exoplayer/analytics/h4$a;

    .line 72
    invoke-direct {v10, v0, v3}, Landroidx/media3/exoplayer/analytics/h4$a;-><init>(Landroidx/media3/exoplayer/analytics/b$b;Ljava/lang/Exception;)V

    .line 75
    invoke-interface {v1, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 78
    goto :goto_0

    .line 79
    :cond_4
    invoke-interface {p1}, Landroidx/media3/common/m1;->e()Landroidx/media3/common/PlaybackException;

    .line 82
    move-result-object v1

    .line 83
    if-nez v1, :cond_5

    .line 85
    iput-boolean v10, p0, Landroidx/media3/exoplayer/analytics/i4$b;->M:Z

    .line 87
    :cond_5
    :goto_0
    iget-boolean v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->K:Z

    .line 89
    if-eqz v1, :cond_7

    .line 91
    iget-boolean v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->L:Z

    .line 93
    if-nez v1, :cond_7

    .line 95
    invoke-interface {p1}, Landroidx/media3/common/m1;->W()Landroidx/media3/common/x4;

    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v1, v2}, Landroidx/media3/common/x4;->e(I)Z

    .line 102
    move-result v2

    .line 103
    const/4 v3, 0x0

    .line 104
    if-nez v2, :cond_6

    .line 106
    invoke-direct {p0, v0, v3}, Landroidx/media3/exoplayer/analytics/i4$b;->l(Landroidx/media3/exoplayer/analytics/b$b;Landroidx/media3/common/m0;)V

    .line 109
    :cond_6
    invoke-virtual {v1, v11}, Landroidx/media3/common/x4;->e(I)Z

    .line 112
    move-result v1

    .line 113
    if-nez v1, :cond_7

    .line 115
    invoke-direct {p0, v0, v3}, Landroidx/media3/exoplayer/analytics/i4$b;->i(Landroidx/media3/exoplayer/analytics/b$b;Landroidx/media3/common/m0;)V

    .line 118
    :cond_7
    if-eqz v5, :cond_8

    .line 120
    invoke-direct {p0, v0, v5}, Landroidx/media3/exoplayer/analytics/i4$b;->l(Landroidx/media3/exoplayer/analytics/b$b;Landroidx/media3/common/m0;)V

    .line 123
    :cond_8
    if-eqz v6, :cond_9

    .line 125
    invoke-direct {p0, v0, v6}, Landroidx/media3/exoplayer/analytics/i4$b;->i(Landroidx/media3/exoplayer/analytics/b$b;Landroidx/media3/common/m0;)V

    .line 128
    :cond_9
    iget-object v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->P:Landroidx/media3/common/m0;

    .line 130
    if-eqz v1, :cond_a

    .line 132
    iget v2, v1, Landroidx/media3/common/m0;->x:I

    .line 134
    const/4 v3, -0x1

    .line 135
    if-ne v2, v3, :cond_a

    .line 137
    if-eqz v7, :cond_a

    .line 139
    invoke-virtual {v1}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 142
    move-result-object v1

    .line 143
    iget v2, v7, Landroidx/media3/common/b5;->a:I

    .line 145
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->H0(I)Landroidx/media3/common/m0$b;

    .line 148
    iget v2, v7, Landroidx/media3/common/b5;->b:I

    .line 150
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->i0(I)Landroidx/media3/common/m0$b;

    .line 153
    invoke-virtual {v1}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 156
    move-result-object v1

    .line 157
    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/analytics/i4$b;->l(Landroidx/media3/exoplayer/analytics/b$b;Landroidx/media3/common/m0;)V

    .line 160
    :cond_a
    if-eqz p9, :cond_b

    .line 162
    iput-boolean v11, p0, Landroidx/media3/exoplayer/analytics/i4$b;->N:Z

    .line 164
    :cond_b
    if-eqz p8, :cond_c

    .line 166
    iget-wide v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->E:J

    .line 168
    const-wide/16 v5, 0x1

    .line 170
    add-long/2addr v1, v5

    .line 171
    iput-wide v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->E:J

    .line 173
    :cond_c
    iget-wide v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->D:J

    .line 175
    move/from16 v3, p7

    .line 177
    int-to-long v5, v3

    .line 178
    add-long/2addr v1, v5

    .line 179
    iput-wide v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->D:J

    .line 181
    iget-wide v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->B:J

    .line 183
    add-long v1, v1, p12

    .line 185
    iput-wide v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->B:J

    .line 187
    iget-wide v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->C:J

    .line 189
    add-long v1, v1, p14

    .line 191
    iput-wide v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->C:J

    .line 193
    if-eqz v4, :cond_d

    .line 195
    iget v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->G:I

    .line 197
    add-int/2addr v1, v11

    .line 198
    iput v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->G:I

    .line 200
    iget-boolean v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->a:Z

    .line 202
    if-eqz v1, :cond_d

    .line 204
    iget-object v1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->h:Ljava/util/List;

    .line 206
    new-instance v2, Landroidx/media3/exoplayer/analytics/h4$a;

    .line 208
    invoke-direct {v2, v0, v4}, Landroidx/media3/exoplayer/analytics/h4$a;-><init>(Landroidx/media3/exoplayer/analytics/b$b;Ljava/lang/Exception;)V

    .line 211
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 214
    :cond_d
    invoke-direct/range {p0 .. p1}, Landroidx/media3/exoplayer/analytics/i4$b;->q(Landroidx/media3/common/m1;)I

    .line 217
    move-result v1

    .line 218
    invoke-interface {p1}, Landroidx/media3/common/m1;->d()Landroidx/media3/common/l1;

    .line 221
    move-result-object p1

    .line 222
    iget p1, p1, Landroidx/media3/common/l1;->a:F

    .line 224
    iget v2, p0, Landroidx/media3/exoplayer/analytics/i4$b;->H:I

    .line 226
    if-ne v2, v1, :cond_e

    .line 228
    iget v2, p0, Landroidx/media3/exoplayer/analytics/i4$b;->T:F

    .line 230
    cmpl-float v2, v2, p1

    .line 232
    if-eqz v2, :cond_10

    .line 234
    :cond_e
    iget-wide v2, v0, Landroidx/media3/exoplayer/analytics/b$b;->a:J

    .line 236
    if-eqz p3, :cond_f

    .line 238
    iget-wide v8, v0, Landroidx/media3/exoplayer/analytics/b$b;->e:J

    .line 240
    :cond_f
    invoke-direct {p0, v2, v3, v8, v9}, Landroidx/media3/exoplayer/analytics/i4$b;->k(JJ)V

    .line 243
    iget-wide v2, v0, Landroidx/media3/exoplayer/analytics/b$b;->a:J

    .line 245
    invoke-direct {p0, v2, v3}, Landroidx/media3/exoplayer/analytics/i4$b;->h(J)V

    .line 248
    iget-wide v2, v0, Landroidx/media3/exoplayer/analytics/b$b;->a:J

    .line 250
    invoke-direct {p0, v2, v3}, Landroidx/media3/exoplayer/analytics/i4$b;->g(J)V

    .line 253
    :cond_10
    iput p1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->T:F

    .line 255
    iget p1, p0, Landroidx/media3/exoplayer/analytics/i4$b;->H:I

    .line 257
    if-eq p1, v1, :cond_11

    .line 259
    invoke-direct {p0, v1, v0}, Landroidx/media3/exoplayer/analytics/i4$b;->r(ILandroidx/media3/exoplayer/analytics/b$b;)V

    .line 262
    :cond_11
    return-void
.end method

.method public n(Landroidx/media3/exoplayer/analytics/b$b;ZJ)V
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->H:I

    .line 3
    const/16 v1, 0xb

    .line 5
    if-eq v0, v1, :cond_1

    .line 7
    if-eqz p2, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/16 v1, 0xf

    .line 12
    :cond_1
    :goto_0
    iget-wide v2, p1, Landroidx/media3/exoplayer/analytics/b$b;->a:J

    .line 14
    invoke-direct {p0, v2, v3, p3, p4}, Landroidx/media3/exoplayer/analytics/i4$b;->k(JJ)V

    .line 17
    iget-wide p2, p1, Landroidx/media3/exoplayer/analytics/b$b;->a:J

    .line 19
    invoke-direct {p0, p2, p3}, Landroidx/media3/exoplayer/analytics/i4$b;->h(J)V

    .line 22
    iget-wide p2, p1, Landroidx/media3/exoplayer/analytics/b$b;->a:J

    .line 24
    invoke-direct {p0, p2, p3}, Landroidx/media3/exoplayer/analytics/i4$b;->g(J)V

    .line 27
    invoke-direct {p0, v1, p1}, Landroidx/media3/exoplayer/analytics/i4$b;->r(ILandroidx/media3/exoplayer/analytics/b$b;)V

    .line 30
    return-void
.end method

.method public o()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->K:Z

    .line 4
    return-void
.end method

.method public p()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->L:Z

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Landroidx/media3/exoplayer/analytics/i4$b;->J:Z

    .line 7
    return-void
.end method
