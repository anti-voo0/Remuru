.class public Landroidx/media3/exoplayer/source/p1;
.super Ljava/lang/Object;
.source "SampleQueue.java"

# interfaces
.implements Landroidx/media3/extractor/a1;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/p1$b;,
        Landroidx/media3/exoplayer/source/p1$c;,
        Landroidx/media3/exoplayer/source/p1$d;
    }
.end annotation


# static fields
.field static final M:I = 0x3e8
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field private static final N:Ljava/lang/String;


# instance fields
.field private A:I

.field private B:Z

.field private C:Z

.field private D:Z

.field private E:Z

.field private F:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private G:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private H:J

.field private I:Z

.field private J:Z

.field private K:J

.field private L:Z

.field private final d:Landroidx/media3/exoplayer/source/n1;

.field private final e:Landroidx/media3/exoplayer/source/p1$b;

.field private final f:Landroidx/media3/exoplayer/source/z1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/exoplayer/source/z1<",
            "Landroidx/media3/exoplayer/source/p1$c;",
            ">;"
        }
    .end annotation
.end field

.field private final g:Landroidx/media3/exoplayer/drm/r;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final h:Landroidx/media3/exoplayer/drm/q$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private i:Landroidx/media3/exoplayer/source/p1$d;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private j:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private k:Landroidx/media3/exoplayer/drm/DrmSession;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private l:I

.field private m:[J

.field private n:[J

.field private o:[I

.field private p:[I

.field private q:[J

.field private r:[Landroidx/media3/extractor/a1$a;

.field private s:I

.field private t:I

.field private u:I

.field private v:I

.field private w:J

.field private x:J

.field private y:J

.field private z:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "SampleQueue"

    sput-object v0, Landroidx/media3/exoplayer/source/p1;->N:Ljava/lang/String;

    return-void
.end method

.method protected constructor <init>(Landroidx/media3/exoplayer/upstream/b;Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/drm/q$a;)V
    .locals 0
    .param p2    # Landroidx/media3/exoplayer/drm/r;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroidx/media3/exoplayer/drm/q$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p2, p0, Landroidx/media3/exoplayer/source/p1;->g:Landroidx/media3/exoplayer/drm/r;

    .line 6
    iput-object p3, p0, Landroidx/media3/exoplayer/source/p1;->h:Landroidx/media3/exoplayer/drm/q$a;

    .line 8
    new-instance p2, Landroidx/media3/exoplayer/source/n1;

    .line 10
    invoke-direct {p2, p1}, Landroidx/media3/exoplayer/source/n1;-><init>(Landroidx/media3/exoplayer/upstream/b;)V

    .line 13
    iput-object p2, p0, Landroidx/media3/exoplayer/source/p1;->d:Landroidx/media3/exoplayer/source/n1;

    .line 15
    new-instance p1, Landroidx/media3/exoplayer/source/p1$b;

    .line 17
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 20
    iput-object p1, p0, Landroidx/media3/exoplayer/source/p1;->e:Landroidx/media3/exoplayer/source/p1$b;

    .line 22
    const/16 p1, 0x3e8

    .line 24
    iput p1, p0, Landroidx/media3/exoplayer/source/p1;->l:I

    .line 26
    new-array p2, p1, [J

    .line 28
    iput-object p2, p0, Landroidx/media3/exoplayer/source/p1;->m:[J

    .line 30
    new-array p2, p1, [J

    .line 32
    iput-object p2, p0, Landroidx/media3/exoplayer/source/p1;->n:[J

    .line 34
    new-array p2, p1, [J

    .line 36
    iput-object p2, p0, Landroidx/media3/exoplayer/source/p1;->q:[J

    .line 38
    new-array p2, p1, [I

    .line 40
    iput-object p2, p0, Landroidx/media3/exoplayer/source/p1;->p:[I

    .line 42
    new-array p2, p1, [I

    .line 44
    iput-object p2, p0, Landroidx/media3/exoplayer/source/p1;->o:[I

    .line 46
    new-array p1, p1, [Landroidx/media3/extractor/a1$a;

    .line 48
    iput-object p1, p0, Landroidx/media3/exoplayer/source/p1;->r:[Landroidx/media3/extractor/a1$a;

    .line 50
    new-instance p1, Landroidx/media3/exoplayer/source/z1;

    .line 52
    new-instance p2, Landroidx/media3/exoplayer/source/o1;

    .line 54
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 57
    invoke-direct {p1, p2}, Landroidx/media3/exoplayer/source/z1;-><init>(Landroidx/media3/common/util/r;)V

    .line 60
    iput-object p1, p0, Landroidx/media3/exoplayer/source/p1;->f:Landroidx/media3/exoplayer/source/z1;

    .line 62
    const-wide/high16 p1, -0x8000000000000000L

    .line 64
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/p1;->w:J

    .line 66
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/p1;->y:J

    .line 68
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/p1;->z:J

    .line 70
    const/4 p3, 0x1

    .line 71
    iput-boolean p3, p0, Landroidx/media3/exoplayer/source/p1;->D:Z

    .line 73
    iput-boolean p3, p0, Landroidx/media3/exoplayer/source/p1;->C:Z

    .line 75
    iput-boolean p3, p0, Landroidx/media3/exoplayer/source/p1;->I:Z

    .line 77
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/p1;->x:J

    .line 79
    const/4 p1, -0x1

    .line 80
    iput p1, p0, Landroidx/media3/exoplayer/source/p1;->A:I

    .line 82
    return-void
.end method

.method private A(IIJZ)I
    .locals 6

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    if-ge v2, p2, :cond_4

    .line 6
    iget-object v3, p0, Landroidx/media3/exoplayer/source/p1;->q:[J

    .line 8
    aget-wide v4, v3, p1

    .line 10
    cmp-long v3, v4, p3

    .line 12
    if-gtz v3, :cond_4

    .line 14
    if-eqz p5, :cond_0

    .line 16
    iget-object v3, p0, Landroidx/media3/exoplayer/source/p1;->p:[I

    .line 18
    aget v3, v3, p1

    .line 20
    and-int/lit8 v3, v3, 0x1

    .line 22
    if-eqz v3, :cond_2

    .line 24
    :cond_0
    cmp-long v0, v4, p3

    .line 26
    if-nez v0, :cond_1

    .line 28
    return v2

    .line 29
    :cond_1
    move v0, v2

    .line 30
    :cond_2
    add-int/lit8 p1, p1, 0x1

    .line 32
    iget v3, p0, Landroidx/media3/exoplayer/source/p1;->l:I

    .line 34
    if-ne p1, v3, :cond_3

    .line 36
    move p1, v1

    .line 37
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_4
    return v0
.end method

.method private G(I)J
    .locals 7

    .prologue
    .line 1
    const-wide/high16 v0, -0x8000000000000000L

    .line 3
    if-nez p1, :cond_0

    .line 5
    return-wide v0

    .line 6
    :cond_0
    add-int/lit8 v2, p1, -0x1

    .line 8
    invoke-direct {p0, v2}, Landroidx/media3/exoplayer/source/p1;->I(I)I

    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    if-ge v3, p1, :cond_3

    .line 15
    iget-object v4, p0, Landroidx/media3/exoplayer/source/p1;->q:[J

    .line 17
    aget-wide v5, v4, v2

    .line 19
    invoke-static {v0, v1, v5, v6}, Ljava/lang/Math;->max(JJ)J

    .line 22
    move-result-wide v0

    .line 23
    iget-object v4, p0, Landroidx/media3/exoplayer/source/p1;->p:[I

    .line 25
    aget v4, v4, v2

    .line 27
    and-int/lit8 v4, v4, 0x1

    .line 29
    if-eqz v4, :cond_1

    .line 31
    return-wide v0

    .line 32
    :cond_1
    add-int/lit8 v2, v2, -0x1

    .line 34
    const/4 v4, -0x1

    .line 35
    if-ne v2, v4, :cond_2

    .line 37
    iget v2, p0, Landroidx/media3/exoplayer/source/p1;->l:I

    .line 39
    add-int/lit8 v2, v2, -0x1

    .line 41
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_3
    return-wide v0
.end method

.method private I(I)I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->u:I

    .line 3
    add-int/2addr v0, p1

    .line 4
    iget p1, p0, Landroidx/media3/exoplayer/source/p1;->l:I

    .line 6
    if-ge v0, p1, :cond_0

    .line 8
    return v0

    .line 9
    :cond_0
    sub-int/2addr v0, p1

    .line 10
    return v0
.end method

.method private M()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->v:I

    .line 3
    iget v1, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method private R(I)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->k:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-interface {v0}, Landroidx/media3/exoplayer/drm/DrmSession;->getState()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x4

    .line 10
    if-eq v0, v1, :cond_1

    .line 12
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->p:[I

    .line 14
    aget p1, v0, p1

    .line 16
    const/high16 v0, 0x40000000    # 2.0f

    .line 18
    and-int/2addr p1, v0

    .line 19
    if-nez p1, :cond_0

    .line 21
    iget-object p1, p0, Landroidx/media3/exoplayer/source/p1;->k:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 23
    invoke-interface {p1}, Landroidx/media3/exoplayer/drm/DrmSession;->a()Z

    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p1, 0x0

    .line 31
    return p1

    .line 32
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 33
    return p1
.end method

.method private T(Landroidx/media3/common/m0;Landroidx/media3/exoplayer/s3;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->j:Landroidx/media3/common/m0;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v1, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-nez v0, :cond_1

    .line 10
    const/4 v0, 0x0

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    iget-object v0, v0, Landroidx/media3/common/m0;->t:Landroidx/media3/common/DrmInitData;

    .line 14
    :goto_1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/p1;->j:Landroidx/media3/common/m0;

    .line 16
    iget-object v2, p1, Landroidx/media3/common/m0;->t:Landroidx/media3/common/DrmInitData;

    .line 18
    iget-object v3, p0, Landroidx/media3/exoplayer/source/p1;->g:Landroidx/media3/exoplayer/drm/r;

    .line 20
    if-eqz v3, :cond_2

    .line 22
    invoke-interface {v3, p1}, Landroidx/media3/exoplayer/drm/r;->a(Landroidx/media3/common/m0;)I

    .line 25
    move-result v3

    .line 26
    invoke-virtual {p1, v3}, Landroidx/media3/common/m0;->c(I)Landroidx/media3/common/m0;

    .line 29
    move-result-object v3

    .line 30
    goto :goto_2

    .line 31
    :cond_2
    move-object v3, p1

    .line 32
    :goto_2
    iput-object v3, p2, Landroidx/media3/exoplayer/s3;->b:Landroidx/media3/common/m0;

    .line 34
    iget-object v3, p0, Landroidx/media3/exoplayer/source/p1;->k:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 36
    iput-object v3, p2, Landroidx/media3/exoplayer/s3;->a:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 38
    iget-object v3, p0, Landroidx/media3/exoplayer/source/p1;->g:Landroidx/media3/exoplayer/drm/r;

    .line 40
    if-nez v3, :cond_3

    .line 42
    goto :goto_3

    .line 43
    :cond_3
    if-nez v1, :cond_4

    .line 45
    invoke-static {v0, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_4

    .line 51
    goto :goto_3

    .line 52
    :cond_4
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->k:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 54
    iget-object v1, p0, Landroidx/media3/exoplayer/source/p1;->g:Landroidx/media3/exoplayer/drm/r;

    .line 56
    iget-object v2, p0, Landroidx/media3/exoplayer/source/p1;->h:Landroidx/media3/exoplayer/drm/q$a;

    .line 58
    invoke-interface {v1, v2, p1}, Landroidx/media3/exoplayer/drm/r;->c(Landroidx/media3/exoplayer/drm/q$a;Landroidx/media3/common/m0;)Landroidx/media3/exoplayer/drm/DrmSession;

    .line 61
    move-result-object p1

    .line 62
    iput-object p1, p0, Landroidx/media3/exoplayer/source/p1;->k:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 64
    iput-object p1, p2, Landroidx/media3/exoplayer/s3;->a:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 66
    if-eqz v0, :cond_5

    .line 68
    iget-object p1, p0, Landroidx/media3/exoplayer/source/p1;->h:Landroidx/media3/exoplayer/drm/q$a;

    .line 70
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/drm/DrmSession;->e(Landroidx/media3/exoplayer/drm/q$a;)V

    .line 73
    :cond_5
    :goto_3
    return-void
.end method

.method private declared-synchronized U(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;ZZLandroidx/media3/exoplayer/source/p1$b;)I
    .locals 7

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    iput-boolean v0, p2, Landroidx/media3/decoder/DecoderInputBuffer;->e:Z

    .line 5
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/p1;->H()I

    .line 8
    move-result v1

    .line 9
    iget v2, p0, Landroidx/media3/exoplayer/source/p1;->A:I

    .line 11
    const/4 v3, -0x1

    .line 12
    const/4 v4, 0x1

    .line 13
    if-eq v2, v3, :cond_0

    .line 15
    if-lt v1, v2, :cond_0

    .line 17
    move v0, v4

    .line 18
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/p1;->M()Z

    .line 21
    move-result v2

    .line 22
    const/4 v3, -0x5

    .line 23
    const/4 v5, -0x4

    .line 24
    const/4 v6, -0x3

    .line 25
    if-eqz v2, :cond_7

    .line 27
    if-eqz v0, :cond_1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->f:Landroidx/media3/exoplayer/source/z1;

    .line 32
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/source/z1;->f(I)Ljava/lang/Object;

    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroidx/media3/exoplayer/source/p1$c;

    .line 38
    iget-object v0, v0, Landroidx/media3/exoplayer/source/p1$c;->a:Landroidx/media3/common/m0;

    .line 40
    if-nez p3, :cond_6

    .line 42
    iget-object p3, p0, Landroidx/media3/exoplayer/source/p1;->j:Landroidx/media3/common/m0;

    .line 44
    if-eq v0, p3, :cond_2

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    iget p1, p0, Landroidx/media3/exoplayer/source/p1;->v:I

    .line 49
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/p1;->I(I)I

    .line 52
    move-result p1

    .line 53
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/p1;->R(I)Z

    .line 56
    move-result p3

    .line 57
    if-nez p3, :cond_3

    .line 59
    iput-boolean v4, p2, Landroidx/media3/decoder/DecoderInputBuffer;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    monitor-exit p0

    .line 62
    return v6

    .line 63
    :catchall_0
    move-exception p1

    .line 64
    goto :goto_3

    .line 65
    :cond_3
    :try_start_1
    iget-object p3, p0, Landroidx/media3/exoplayer/source/p1;->p:[I

    .line 67
    aget p3, p3, p1

    .line 69
    invoke-virtual {p2, p3}, Landroidx/media3/decoder/a;->o(I)V

    .line 72
    iget p3, p0, Landroidx/media3/exoplayer/source/p1;->v:I

    .line 74
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 76
    sub-int/2addr v0, v4

    .line 77
    if-ne p3, v0, :cond_5

    .line 79
    if-nez p4, :cond_4

    .line 81
    iget-boolean p3, p0, Landroidx/media3/exoplayer/source/p1;->B:Z

    .line 83
    if-eqz p3, :cond_5

    .line 85
    :cond_4
    const/high16 p3, 0x20000000

    .line 87
    invoke-virtual {p2, p3}, Landroidx/media3/decoder/a;->e(I)V

    .line 90
    :cond_5
    iget-object p3, p0, Landroidx/media3/exoplayer/source/p1;->q:[J

    .line 92
    aget-wide v0, p3, p1

    .line 94
    iput-wide v0, p2, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 96
    iget-object p2, p0, Landroidx/media3/exoplayer/source/p1;->o:[I

    .line 98
    aget p2, p2, p1

    .line 100
    iput p2, p5, Landroidx/media3/exoplayer/source/p1$b;->a:I

    .line 102
    iget-object p2, p0, Landroidx/media3/exoplayer/source/p1;->n:[J

    .line 104
    aget-wide p3, p2, p1

    .line 106
    iput-wide p3, p5, Landroidx/media3/exoplayer/source/p1$b;->b:J

    .line 108
    iget-object p2, p0, Landroidx/media3/exoplayer/source/p1;->r:[Landroidx/media3/extractor/a1$a;

    .line 110
    aget-object p1, p2, p1

    .line 112
    iput-object p1, p5, Landroidx/media3/exoplayer/source/p1$b;->c:Landroidx/media3/extractor/a1$a;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 114
    monitor-exit p0

    .line 115
    return v5

    .line 116
    :cond_6
    :goto_0
    :try_start_2
    invoke-direct {p0, v0, p1}, Landroidx/media3/exoplayer/source/p1;->T(Landroidx/media3/common/m0;Landroidx/media3/exoplayer/s3;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 119
    monitor-exit p0

    .line 120
    return v3

    .line 121
    :cond_7
    :goto_1
    if-nez p4, :cond_b

    .line 123
    :try_start_3
    iget-boolean p4, p0, Landroidx/media3/exoplayer/source/p1;->B:Z

    .line 125
    if-nez p4, :cond_b

    .line 127
    if-eqz v0, :cond_8

    .line 129
    goto :goto_2

    .line 130
    :cond_8
    iget-object p2, p0, Landroidx/media3/exoplayer/source/p1;->G:Landroidx/media3/common/m0;

    .line 132
    if-eqz p2, :cond_a

    .line 134
    if-nez p3, :cond_9

    .line 136
    iget-object p3, p0, Landroidx/media3/exoplayer/source/p1;->j:Landroidx/media3/common/m0;

    .line 138
    if-eq p2, p3, :cond_a

    .line 140
    :cond_9
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 143
    invoke-direct {p0, p2, p1}, Landroidx/media3/exoplayer/source/p1;->T(Landroidx/media3/common/m0;Landroidx/media3/exoplayer/s3;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 146
    monitor-exit p0

    .line 147
    return v3

    .line 148
    :cond_a
    monitor-exit p0

    .line 149
    return v6

    .line 150
    :cond_b
    :goto_2
    const/4 p1, 0x4

    .line 151
    :try_start_4
    invoke-virtual {p2, p1}, Landroidx/media3/decoder/a;->o(I)V

    .line 154
    const-wide/high16 p3, -0x8000000000000000L

    .line 156
    iput-wide p3, p2, Landroidx/media3/decoder/DecoderInputBuffer;->f:J
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 158
    monitor-exit p0

    .line 159
    return v5

    .line 160
    :goto_3
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 161
    throw p1
.end method

.method private Z()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->k:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/source/p1;->h:Landroidx/media3/exoplayer/drm/q$a;

    .line 7
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/drm/DrmSession;->e(Landroidx/media3/exoplayer/drm/q$a;)V

    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Landroidx/media3/exoplayer/source/p1;->k:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 13
    iput-object v0, p0, Landroidx/media3/exoplayer/source/p1;->j:Landroidx/media3/common/m0;

    .line 15
    :cond_0
    return-void
.end method

.method private declared-synchronized c0()V
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    iput v0, p0, Landroidx/media3/exoplayer/source/p1;->v:I

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->d:Landroidx/media3/exoplayer/source/n1;

    .line 7
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/n1;->o()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    monitor-exit p0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    throw v0
.end method

.method public static synthetic h(Landroidx/media3/exoplayer/source/p1$c;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/p1$c;->b:Landroidx/media3/exoplayer/drm/r$b;

    .line 3
    invoke-interface {p0}, Landroidx/media3/exoplayer/drm/r$b;->release()V

    .line 6
    return-void
.end method

.method private declared-synchronized i(J)Z
    .locals 5

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x1

    .line 6
    if-nez v0, :cond_1

    .line 8
    iget-wide v3, p0, Landroidx/media3/exoplayer/source/p1;->y:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    cmp-long p1, p1, v3

    .line 12
    if-lez p1, :cond_0

    .line 14
    move v1, v2

    .line 15
    :cond_0
    monitor-exit p0

    .line 16
    return v1

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    :try_start_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/p1;->F()J

    .line 22
    move-result-wide v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    cmp-long v0, v3, p1

    .line 25
    if-ltz v0, :cond_2

    .line 27
    monitor-exit p0

    .line 28
    return v1

    .line 29
    :cond_2
    :try_start_2
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/source/p1;->l(J)I

    .line 32
    move-result p1

    .line 33
    iget p2, p0, Landroidx/media3/exoplayer/source/p1;->t:I

    .line 35
    add-int/2addr p2, p1

    .line 36
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/source/p1;->x(I)J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 39
    monitor-exit p0

    .line 40
    return v2

    .line 41
    :goto_0
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 42
    throw p1
.end method

.method private declared-synchronized i0(Landroidx/media3/common/m0;)Z
    .locals 3

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/p1;->D:Z

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/source/p1;->G:Landroidx/media3/common/m0;

    .line 7
    invoke-static {p1, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    if-eqz v1, :cond_0

    .line 13
    monitor-exit p0

    .line 14
    return v0

    .line 15
    :cond_0
    :try_start_1
    iget-object v1, p0, Landroidx/media3/exoplayer/source/p1;->f:Landroidx/media3/exoplayer/source/z1;

    .line 17
    invoke-virtual {v1}, Landroidx/media3/exoplayer/source/z1;->h()Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_1

    .line 23
    iget-object v1, p0, Landroidx/media3/exoplayer/source/p1;->f:Landroidx/media3/exoplayer/source/z1;

    .line 25
    invoke-virtual {v1}, Landroidx/media3/exoplayer/source/z1;->g()Ljava/lang/Object;

    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Landroidx/media3/exoplayer/source/p1$c;

    .line 31
    iget-object v1, v1, Landroidx/media3/exoplayer/source/p1$c;->a:Landroidx/media3/common/m0;

    .line 33
    invoke-virtual {v1, p1}, Landroidx/media3/common/m0;->equals(Ljava/lang/Object;)Z

    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_1

    .line 39
    iget-object p1, p0, Landroidx/media3/exoplayer/source/p1;->f:Landroidx/media3/exoplayer/source/z1;

    .line 41
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/z1;->g()Ljava/lang/Object;

    .line 44
    move-result-object p1

    .line 45
    check-cast p1, Landroidx/media3/exoplayer/source/p1$c;

    .line 47
    iget-object p1, p1, Landroidx/media3/exoplayer/source/p1$c;->a:Landroidx/media3/common/m0;

    .line 49
    iput-object p1, p0, Landroidx/media3/exoplayer/source/p1;->G:Landroidx/media3/common/m0;

    .line 51
    goto :goto_0

    .line 52
    :catchall_0
    move-exception p1

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/p1;->G:Landroidx/media3/common/m0;

    .line 56
    :goto_0
    iget-boolean p1, p0, Landroidx/media3/exoplayer/source/p1;->I:Z

    .line 58
    iget-object v1, p0, Landroidx/media3/exoplayer/source/p1;->G:Landroidx/media3/common/m0;

    .line 60
    iget-object v2, v1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 62
    iget-object v1, v1, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 64
    invoke-static {v2, v1}, Landroidx/media3/exoplayer/source/p1;->j(Ljava/lang/String;Ljava/lang/String;)Z

    .line 67
    move-result v1

    .line 68
    and-int/2addr p1, v1

    .line 69
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/p1;->I:Z

    .line 71
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/p1;->J:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 73
    monitor-exit p0

    .line 74
    const/4 p1, 0x1

    .line 75
    return p1

    .line 76
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 77
    throw p1
.end method

.method private static j(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/common/h1;->n(Ljava/lang/String;)I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    invoke-static {p0, p1}, Landroidx/media3/common/h1;->a(Ljava/lang/String;Ljava/lang/String;)Z

    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_0

    .line 14
    return v1

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method private declared-synchronized k(JIJILandroidx/media3/extractor/a1$a;)V
    .locals 8
    .param p7    # Landroidx/media3/extractor/a1$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 4
    const/4 v1, 0x1

    .line 5
    const/4 v2, 0x0

    .line 6
    if-lez v0, :cond_1

    .line 8
    sub-int/2addr v0, v1

    .line 9
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/p1;->I(I)I

    .line 12
    move-result v0

    .line 13
    iget-object v3, p0, Landroidx/media3/exoplayer/source/p1;->n:[J

    .line 15
    aget-wide v4, v3, v0

    .line 17
    iget-object v3, p0, Landroidx/media3/exoplayer/source/p1;->o:[I

    .line 19
    aget v0, v3, v0

    .line 21
    int-to-long v6, v0

    .line 22
    add-long/2addr v4, v6

    .line 23
    cmp-long v0, v4, p4

    .line 25
    if-gtz v0, :cond_0

    .line 27
    move v0, v1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v0, v2

    .line 30
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 33
    goto :goto_1

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    goto/16 :goto_4

    .line 37
    :cond_1
    :goto_1
    const/high16 v0, 0x20000000

    .line 39
    and-int/2addr v0, p3

    .line 40
    if-eqz v0, :cond_2

    .line 42
    move v0, v1

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    move v0, v2

    .line 45
    :goto_2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/p1;->B:Z

    .line 47
    iget-wide v3, p0, Landroidx/media3/exoplayer/source/p1;->z:J

    .line 49
    invoke-static {v3, v4, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 52
    move-result-wide v3

    .line 53
    iput-wide v3, p0, Landroidx/media3/exoplayer/source/p1;->z:J

    .line 55
    iget-wide v3, p0, Landroidx/media3/exoplayer/source/p1;->x:J

    .line 57
    const-wide/high16 v5, -0x8000000000000000L

    .line 59
    cmp-long v0, v3, v5

    .line 61
    if-eqz v0, :cond_3

    .line 63
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->A:I

    .line 65
    const/4 v5, -0x1

    .line 66
    if-ne v0, v5, :cond_3

    .line 68
    cmp-long v0, p1, v3

    .line 70
    if-ltz v0, :cond_3

    .line 72
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->t:I

    .line 74
    iget v3, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 76
    add-int/2addr v0, v3

    .line 77
    iput v0, p0, Landroidx/media3/exoplayer/source/p1;->A:I

    .line 79
    :cond_3
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 81
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/p1;->I(I)I

    .line 84
    move-result v0

    .line 85
    iget-object v3, p0, Landroidx/media3/exoplayer/source/p1;->q:[J

    .line 87
    aput-wide p1, v3, v0

    .line 89
    iget-object p1, p0, Landroidx/media3/exoplayer/source/p1;->n:[J

    .line 91
    aput-wide p4, p1, v0

    .line 93
    iget-object p1, p0, Landroidx/media3/exoplayer/source/p1;->o:[I

    .line 95
    aput p6, p1, v0

    .line 97
    iget-object p1, p0, Landroidx/media3/exoplayer/source/p1;->p:[I

    .line 99
    aput p3, p1, v0

    .line 101
    iget-object p1, p0, Landroidx/media3/exoplayer/source/p1;->r:[Landroidx/media3/extractor/a1$a;

    .line 103
    aput-object p7, p1, v0

    .line 105
    iget-object p1, p0, Landroidx/media3/exoplayer/source/p1;->m:[J

    .line 107
    iget-wide p2, p0, Landroidx/media3/exoplayer/source/p1;->H:J

    .line 109
    aput-wide p2, p1, v0

    .line 111
    iget-object p1, p0, Landroidx/media3/exoplayer/source/p1;->f:Landroidx/media3/exoplayer/source/z1;

    .line 113
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/z1;->h()Z

    .line 116
    move-result p1

    .line 117
    if-nez p1, :cond_4

    .line 119
    iget-object p1, p0, Landroidx/media3/exoplayer/source/p1;->f:Landroidx/media3/exoplayer/source/z1;

    .line 121
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/z1;->g()Ljava/lang/Object;

    .line 124
    move-result-object p1

    .line 125
    check-cast p1, Landroidx/media3/exoplayer/source/p1$c;

    .line 127
    iget-object p1, p1, Landroidx/media3/exoplayer/source/p1$c;->a:Landroidx/media3/common/m0;

    .line 129
    iget-object p2, p0, Landroidx/media3/exoplayer/source/p1;->G:Landroidx/media3/common/m0;

    .line 131
    invoke-virtual {p1, p2}, Landroidx/media3/common/m0;->equals(Ljava/lang/Object;)Z

    .line 134
    move-result p1

    .line 135
    if-nez p1, :cond_6

    .line 137
    :cond_4
    iget-object p1, p0, Landroidx/media3/exoplayer/source/p1;->G:Landroidx/media3/common/m0;

    .line 139
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    iget-object p2, p0, Landroidx/media3/exoplayer/source/p1;->g:Landroidx/media3/exoplayer/drm/r;

    .line 144
    if-eqz p2, :cond_5

    .line 146
    iget-object p3, p0, Landroidx/media3/exoplayer/source/p1;->h:Landroidx/media3/exoplayer/drm/q$a;

    .line 148
    invoke-interface {p2, p3, p1}, Landroidx/media3/exoplayer/drm/r;->d(Landroidx/media3/exoplayer/drm/q$a;Landroidx/media3/common/m0;)Landroidx/media3/exoplayer/drm/r$b;

    .line 151
    move-result-object p2

    .line 152
    goto :goto_3

    .line 153
    :cond_5
    sget-object p2, Landroidx/media3/exoplayer/drm/r$b;->a:Landroidx/media3/exoplayer/drm/r$b;

    .line 155
    :goto_3
    iget-object p3, p0, Landroidx/media3/exoplayer/source/p1;->f:Landroidx/media3/exoplayer/source/z1;

    .line 157
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/p1;->L()I

    .line 160
    move-result p4

    .line 161
    new-instance p5, Landroidx/media3/exoplayer/source/p1$c;

    .line 163
    const/4 p6, 0x0

    .line 164
    invoke-direct {p5, p1, p2, p6}, Landroidx/media3/exoplayer/source/p1$c;-><init>(Landroidx/media3/common/m0;Landroidx/media3/exoplayer/drm/r$b;Landroidx/media3/exoplayer/source/p1$a;)V

    .line 167
    invoke-virtual {p3, p4, p5}, Landroidx/media3/exoplayer/source/z1;->b(ILjava/lang/Object;)V

    .line 170
    :cond_6
    iget p1, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 172
    add-int/2addr p1, v1

    .line 173
    iput p1, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 175
    iget p2, p0, Landroidx/media3/exoplayer/source/p1;->l:I

    .line 177
    if-ne p1, p2, :cond_7

    .line 179
    add-int/lit16 p1, p2, 0x3e8

    .line 181
    new-array p3, p1, [J

    .line 183
    new-array p4, p1, [J

    .line 185
    new-array p5, p1, [J

    .line 187
    new-array p6, p1, [I

    .line 189
    new-array p7, p1, [I

    .line 191
    new-array v0, p1, [Landroidx/media3/extractor/a1$a;

    .line 193
    iget v1, p0, Landroidx/media3/exoplayer/source/p1;->u:I

    .line 195
    sub-int/2addr p2, v1

    .line 196
    iget-object v3, p0, Landroidx/media3/exoplayer/source/p1;->n:[J

    .line 198
    invoke-static {v3, v1, p4, v2, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 201
    iget-object v1, p0, Landroidx/media3/exoplayer/source/p1;->q:[J

    .line 203
    iget v3, p0, Landroidx/media3/exoplayer/source/p1;->u:I

    .line 205
    invoke-static {v1, v3, p5, v2, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 208
    iget-object v1, p0, Landroidx/media3/exoplayer/source/p1;->p:[I

    .line 210
    iget v3, p0, Landroidx/media3/exoplayer/source/p1;->u:I

    .line 212
    invoke-static {v1, v3, p6, v2, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 215
    iget-object v1, p0, Landroidx/media3/exoplayer/source/p1;->o:[I

    .line 217
    iget v3, p0, Landroidx/media3/exoplayer/source/p1;->u:I

    .line 219
    invoke-static {v1, v3, p7, v2, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 222
    iget-object v1, p0, Landroidx/media3/exoplayer/source/p1;->r:[Landroidx/media3/extractor/a1$a;

    .line 224
    iget v3, p0, Landroidx/media3/exoplayer/source/p1;->u:I

    .line 226
    invoke-static {v1, v3, v0, v2, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 229
    iget-object v1, p0, Landroidx/media3/exoplayer/source/p1;->m:[J

    .line 231
    iget v3, p0, Landroidx/media3/exoplayer/source/p1;->u:I

    .line 233
    invoke-static {v1, v3, p3, v2, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 236
    iget v1, p0, Landroidx/media3/exoplayer/source/p1;->u:I

    .line 238
    iget-object v3, p0, Landroidx/media3/exoplayer/source/p1;->n:[J

    .line 240
    invoke-static {v3, v2, p4, p2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 243
    iget-object v3, p0, Landroidx/media3/exoplayer/source/p1;->q:[J

    .line 245
    invoke-static {v3, v2, p5, p2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 248
    iget-object v3, p0, Landroidx/media3/exoplayer/source/p1;->p:[I

    .line 250
    invoke-static {v3, v2, p6, p2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 253
    iget-object v3, p0, Landroidx/media3/exoplayer/source/p1;->o:[I

    .line 255
    invoke-static {v3, v2, p7, p2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 258
    iget-object v3, p0, Landroidx/media3/exoplayer/source/p1;->r:[Landroidx/media3/extractor/a1$a;

    .line 260
    invoke-static {v3, v2, v0, p2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 263
    iget-object v3, p0, Landroidx/media3/exoplayer/source/p1;->m:[J

    .line 265
    invoke-static {v3, v2, p3, p2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 268
    iput-object p4, p0, Landroidx/media3/exoplayer/source/p1;->n:[J

    .line 270
    iput-object p5, p0, Landroidx/media3/exoplayer/source/p1;->q:[J

    .line 272
    iput-object p6, p0, Landroidx/media3/exoplayer/source/p1;->p:[I

    .line 274
    iput-object p7, p0, Landroidx/media3/exoplayer/source/p1;->o:[I

    .line 276
    iput-object v0, p0, Landroidx/media3/exoplayer/source/p1;->r:[Landroidx/media3/extractor/a1$a;

    .line 278
    iput-object p3, p0, Landroidx/media3/exoplayer/source/p1;->m:[J

    .line 280
    iput v2, p0, Landroidx/media3/exoplayer/source/p1;->u:I

    .line 282
    iput p1, p0, Landroidx/media3/exoplayer/source/p1;->l:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 284
    :cond_7
    monitor-exit p0

    .line 285
    return-void

    .line 286
    :goto_4
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 287
    throw p1
.end method

.method private l(J)I
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 3
    add-int/lit8 v1, v0, -0x1

    .line 5
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/source/p1;->I(I)I

    .line 8
    move-result v1

    .line 9
    :cond_0
    :goto_0
    iget v2, p0, Landroidx/media3/exoplayer/source/p1;->v:I

    .line 11
    if-le v0, v2, :cond_1

    .line 13
    iget-object v2, p0, Landroidx/media3/exoplayer/source/p1;->q:[J

    .line 15
    aget-wide v3, v2, v1

    .line 17
    cmp-long v2, v3, p1

    .line 19
    if-ltz v2, :cond_1

    .line 21
    add-int/lit8 v0, v0, -0x1

    .line 23
    add-int/lit8 v1, v1, -0x1

    .line 25
    const/4 v2, -0x1

    .line 26
    if-ne v1, v2, :cond_0

    .line 28
    iget v1, p0, Landroidx/media3/exoplayer/source/p1;->l:I

    .line 30
    add-int/lit8 v1, v1, -0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    return v0
.end method

.method public static m(Landroidx/media3/exoplayer/upstream/b;Landroid/os/Looper;Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/drm/q$a;)Landroidx/media3/exoplayer/source/p1;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/analytics/j4;->c:Landroidx/media3/exoplayer/analytics/j4;

    .line 3
    invoke-interface {p2, p1, v0}, Landroidx/media3/exoplayer/drm/r;->b(Landroid/os/Looper;Landroidx/media3/exoplayer/analytics/j4;)V

    .line 6
    new-instance p1, Landroidx/media3/exoplayer/source/p1;

    .line 8
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-direct {p1, p0, p2, p3}, Landroidx/media3/exoplayer/source/p1;-><init>(Landroidx/media3/exoplayer/upstream/b;Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/drm/q$a;)V

    .line 14
    return-object p1
.end method

.method public static n(Landroidx/media3/exoplayer/upstream/b;Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/drm/q$a;)Landroidx/media3/exoplayer/source/p1;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/p1;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-direct {v0, p0, p1, p2}, Landroidx/media3/exoplayer/source/p1;-><init>(Landroidx/media3/exoplayer/upstream/b;Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/drm/q$a;)V

    .line 12
    return-object v0
.end method

.method public static o(Landroidx/media3/exoplayer/upstream/b;)Landroidx/media3/exoplayer/source/p1;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/p1;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1, v1}, Landroidx/media3/exoplayer/source/p1;-><init>(Landroidx/media3/exoplayer/upstream/b;Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/drm/q$a;)V

    .line 7
    return-object v0
.end method

.method private declared-synchronized p(JZZ)J
    .locals 10

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 4
    const-wide/16 v1, -0x1

    .line 6
    if-eqz v0, :cond_0

    .line 8
    iget-object v3, p0, Landroidx/media3/exoplayer/source/p1;->q:[J

    .line 10
    iget v5, p0, Landroidx/media3/exoplayer/source/p1;->u:I

    .line 12
    aget-wide v6, v3, v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 14
    cmp-long v3, p1, v6

    .line 16
    if-gez v3, :cond_1

    .line 18
    :cond_0
    move-object v4, p0

    .line 19
    goto :goto_2

    .line 20
    :cond_1
    if-eqz p4, :cond_2

    .line 22
    :try_start_1
    iget p4, p0, Landroidx/media3/exoplayer/source/p1;->v:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    if-eq p4, v0, :cond_2

    .line 26
    add-int/lit8 v0, p4, 0x1

    .line 28
    :cond_2
    move-object v4, p0

    .line 29
    move-wide v7, p1

    .line 30
    move v9, p3

    .line 31
    move v6, v0

    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception v0

    .line 34
    move-object p1, v0

    .line 35
    move-object v4, p0

    .line 36
    goto :goto_3

    .line 37
    :goto_0
    :try_start_2
    invoke-direct/range {v4 .. v9}, Landroidx/media3/exoplayer/source/p1;->A(IIJZ)I

    .line 40
    move-result p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 41
    const/4 p2, -0x1

    .line 42
    if-ne p1, p2, :cond_3

    .line 44
    monitor-exit p0

    .line 45
    return-wide v1

    .line 46
    :cond_3
    :try_start_3
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/p1;->s(I)J

    .line 49
    move-result-wide p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 50
    monitor-exit p0

    .line 51
    return-wide p1

    .line 52
    :catchall_1
    move-exception v0

    .line 53
    :goto_1
    move-object p1, v0

    .line 54
    goto :goto_3

    .line 55
    :catchall_2
    move-exception v0

    .line 56
    move-object v4, p0

    .line 57
    goto :goto_1

    .line 58
    :goto_2
    monitor-exit p0

    .line 59
    return-wide v1

    .line 60
    :goto_3
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 61
    throw p1
.end method

.method private declared-synchronized q()J
    .locals 2

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->s:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    if-nez v0, :cond_0

    .line 6
    monitor-exit p0

    .line 7
    const-wide/16 v0, -0x1

    .line 9
    return-wide v0

    .line 10
    :cond_0
    :try_start_1
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/p1;->s(I)J

    .line 13
    move-result-wide v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    monitor-exit p0

    .line 15
    return-wide v0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 18
    throw v0
.end method

.method private s(I)J
    .locals 5
    .annotation build Landroidx/annotation/b0;
        value = "this"
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/p1;->y:J

    .line 3
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/p1;->G(I)J

    .line 6
    move-result-wide v2

    .line 7
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 10
    move-result-wide v0

    .line 11
    iput-wide v0, p0, Landroidx/media3/exoplayer/source/p1;->y:J

    .line 13
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 15
    sub-int/2addr v0, p1

    .line 16
    iput v0, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 18
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->t:I

    .line 20
    add-int/2addr v0, p1

    .line 21
    iput v0, p0, Landroidx/media3/exoplayer/source/p1;->t:I

    .line 23
    iget v1, p0, Landroidx/media3/exoplayer/source/p1;->u:I

    .line 25
    add-int/2addr v1, p1

    .line 26
    iput v1, p0, Landroidx/media3/exoplayer/source/p1;->u:I

    .line 28
    iget v2, p0, Landroidx/media3/exoplayer/source/p1;->l:I

    .line 30
    if-lt v1, v2, :cond_0

    .line 32
    sub-int/2addr v1, v2

    .line 33
    iput v1, p0, Landroidx/media3/exoplayer/source/p1;->u:I

    .line 35
    :cond_0
    iget v1, p0, Landroidx/media3/exoplayer/source/p1;->v:I

    .line 37
    sub-int/2addr v1, p1

    .line 38
    iput v1, p0, Landroidx/media3/exoplayer/source/p1;->v:I

    .line 40
    if-gez v1, :cond_1

    .line 42
    const/4 p1, 0x0

    .line 43
    iput p1, p0, Landroidx/media3/exoplayer/source/p1;->v:I

    .line 45
    :cond_1
    iget-object p1, p0, Landroidx/media3/exoplayer/source/p1;->f:Landroidx/media3/exoplayer/source/z1;

    .line 47
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/source/z1;->e(I)V

    .line 50
    iget p1, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 52
    if-nez p1, :cond_3

    .line 54
    iget p1, p0, Landroidx/media3/exoplayer/source/p1;->u:I

    .line 56
    if-nez p1, :cond_2

    .line 58
    iget p1, p0, Landroidx/media3/exoplayer/source/p1;->l:I

    .line 60
    :cond_2
    add-int/lit8 p1, p1, -0x1

    .line 62
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->n:[J

    .line 64
    aget-wide v1, v0, p1

    .line 66
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->o:[I

    .line 68
    aget p1, v0, p1

    .line 70
    int-to-long v3, p1

    .line 71
    add-long/2addr v1, v3

    .line 72
    return-wide v1

    .line 73
    :cond_3
    iget-object p1, p0, Landroidx/media3/exoplayer/source/p1;->n:[J

    .line 75
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->u:I

    .line 77
    aget-wide v0, p1, v0

    .line 79
    return-wide v0
.end method

.method private x(I)J
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/p1;->L()I

    .line 4
    move-result v0

    .line 5
    sub-int/2addr v0, p1

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x1

    .line 8
    if-ltz v0, :cond_0

    .line 10
    iget v3, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 12
    iget v4, p0, Landroidx/media3/exoplayer/source/p1;->v:I

    .line 14
    sub-int/2addr v3, v4

    .line 15
    if-gt v0, v3, :cond_0

    .line 17
    move v3, v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v3, v1

    .line 20
    :goto_0
    invoke-static {v3}, Lcom/google/common/base/j0;->d(Z)V

    .line 23
    iget v3, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 25
    sub-int/2addr v3, v0

    .line 26
    iput v3, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 28
    iget-wide v4, p0, Landroidx/media3/exoplayer/source/p1;->y:J

    .line 30
    invoke-direct {p0, v3}, Landroidx/media3/exoplayer/source/p1;->G(I)J

    .line 33
    move-result-wide v6

    .line 34
    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 37
    move-result-wide v3

    .line 38
    iput-wide v3, p0, Landroidx/media3/exoplayer/source/p1;->z:J

    .line 40
    if-nez v0, :cond_1

    .line 42
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/p1;->B:Z

    .line 44
    if-eqz v0, :cond_1

    .line 46
    move v1, v2

    .line 47
    :cond_1
    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/p1;->B:Z

    .line 49
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->A:I

    .line 51
    const/4 v1, -0x1

    .line 52
    if-eq v0, v1, :cond_2

    .line 54
    if-ge p1, v0, :cond_2

    .line 56
    iput v1, p0, Landroidx/media3/exoplayer/source/p1;->A:I

    .line 58
    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->f:Landroidx/media3/exoplayer/source/z1;

    .line 60
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/z1;->d(I)V

    .line 63
    iget p1, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 65
    if-eqz p1, :cond_3

    .line 67
    sub-int/2addr p1, v2

    .line 68
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/p1;->I(I)I

    .line 71
    move-result p1

    .line 72
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->n:[J

    .line 74
    aget-wide v1, v0, p1

    .line 76
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->o:[I

    .line 78
    aget p1, v0, p1

    .line 80
    int-to-long v3, p1

    .line 81
    add-long/2addr v1, v3

    .line 82
    return-wide v1

    .line 83
    :cond_3
    const-wide/16 v0, 0x0

    .line 85
    return-wide v0
.end method

.method private z(IIJZ)I
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    if-ge v1, p2, :cond_2

    .line 5
    iget-object v2, p0, Landroidx/media3/exoplayer/source/p1;->q:[J

    .line 7
    aget-wide v3, v2, p1

    .line 9
    cmp-long v2, v3, p3

    .line 11
    if-ltz v2, :cond_0

    .line 13
    return v1

    .line 14
    :cond_0
    add-int/lit8 p1, p1, 0x1

    .line 16
    iget v2, p0, Landroidx/media3/exoplayer/source/p1;->l:I

    .line 18
    if-ne p1, v2, :cond_1

    .line 20
    move p1, v0

    .line 21
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_2
    if-eqz p5, :cond_3

    .line 26
    return p2

    .line 27
    :cond_3
    const/4 p1, -0x1

    .line 28
    return p1
.end method


# virtual methods
.method protected B(Landroidx/media3/common/m0;)Landroidx/media3/common/m0;
    .locals 5
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/p1;->K:J

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-wide v0, p1, Landroidx/media3/common/m0;->u:J

    .line 11
    const-wide v2, 0x7fffffffffffffffL

    .line 16
    cmp-long v0, v0, v2

    .line 18
    if-eqz v0, :cond_0

    .line 20
    invoke-virtual {p1}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 23
    move-result-object v0

    .line 24
    iget-wide v1, p1, Landroidx/media3/common/m0;->u:J

    .line 26
    iget-wide v3, p0, Landroidx/media3/exoplayer/source/p1;->K:J

    .line 28
    add-long/2addr v1, v3

    .line 29
    invoke-virtual {v0, v1, v2}, Landroidx/media3/common/m0$b;->E0(J)Landroidx/media3/common/m0$b;

    .line 32
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 35
    move-result-object p1

    .line 36
    :cond_0
    return-object p1
.end method

.method public final C()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->t:I

    .line 3
    return v0
.end method

.method public final declared-synchronized D()J
    .locals 3

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 4
    if-nez v0, :cond_0

    .line 6
    const-wide/high16 v0, -0x8000000000000000L

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->q:[J

    .line 11
    iget v1, p0, Landroidx/media3/exoplayer/source/p1;->u:I

    .line 13
    aget-wide v1, v0, v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    move-wide v0, v1

    .line 16
    :goto_0
    monitor-exit p0

    .line 17
    return-wide v0

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 20
    throw v0
.end method

.method public final declared-synchronized E()J
    .locals 2

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/p1;->z:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-wide v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw v0
.end method

.method public final declared-synchronized F()J
    .locals 4

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/p1;->y:J

    .line 4
    iget v2, p0, Landroidx/media3/exoplayer/source/p1;->v:I

    .line 6
    invoke-direct {p0, v2}, Landroidx/media3/exoplayer/source/p1;->G(I)J

    .line 9
    move-result-wide v2

    .line 10
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 13
    move-result-wide v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    monitor-exit p0

    .line 15
    return-wide v0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    throw v0
.end method

.method public final H()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->t:I

    .line 3
    iget v1, p0, Landroidx/media3/exoplayer/source/p1;->v:I

    .line 5
    add-int/2addr v0, v1

    .line 6
    return v0
.end method

.method public final declared-synchronized J(JZ)I
    .locals 8

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->v:I

    .line 4
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/p1;->I(I)I

    .line 7
    move-result v2

    .line 8
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/p1;->M()Z

    .line 11
    move-result v0

    .line 12
    const/4 v7, 0x0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->q:[J

    .line 17
    aget-wide v3, v0, v2

    .line 19
    cmp-long v0, p1, v3

    .line 21
    if-gez v0, :cond_1

    .line 23
    :cond_0
    move-object v1, p0

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/p1;->z:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 27
    cmp-long v0, p1, v0

    .line 29
    if-lez v0, :cond_2

    .line 31
    if-eqz p3, :cond_2

    .line 33
    :try_start_1
    iget p1, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 35
    iget p2, p0, Landroidx/media3/exoplayer/source/p1;->v:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    sub-int/2addr p1, p2

    .line 38
    monitor-exit p0

    .line 39
    return p1

    .line 40
    :catchall_0
    move-exception v0

    .line 41
    move-object p1, v0

    .line 42
    move-object v1, p0

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    :try_start_2
    iget p3, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 46
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->v:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 48
    sub-int v3, p3, v0

    .line 50
    const/4 v6, 0x1

    .line 51
    move-object v1, p0

    .line 52
    move-wide v4, p1

    .line 53
    :try_start_3
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/source/p1;->A(IIJZ)I

    .line 56
    move-result p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 57
    const/4 p2, -0x1

    .line 58
    if-ne p1, p2, :cond_3

    .line 60
    monitor-exit p0

    .line 61
    return v7

    .line 62
    :cond_3
    monitor-exit p0

    .line 63
    return p1

    .line 64
    :catchall_1
    move-exception v0

    .line 65
    :goto_0
    move-object p1, v0

    .line 66
    goto :goto_2

    .line 67
    :catchall_2
    move-exception v0

    .line 68
    move-object v1, p0

    .line 69
    goto :goto_0

    .line 70
    :goto_1
    monitor-exit p0

    .line 71
    return v7

    .line 72
    :goto_2
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 73
    throw p1
.end method

.method public final declared-synchronized K()Landroidx/media3/common/m0;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/p1;->D:Z

    .line 4
    if-eqz v0, :cond_0

    .line 6
    const/4 v0, 0x0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->G:Landroidx/media3/common/m0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    :goto_0
    monitor-exit p0

    .line 11
    return-object v0

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    throw v0
.end method

.method public final L()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->t:I

    .line 3
    iget v1, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 5
    add-int/2addr v0, v1

    .line 6
    return v0
.end method

.method public final declared-synchronized N()Z
    .locals 2

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->A:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    const/4 v1, -0x1

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    monitor-exit p0

    .line 11
    return v0

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    throw v0
.end method

.method protected final O()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/p1;->E:Z

    .line 4
    return-void
.end method

.method public final declared-synchronized P()Z
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/p1;->B:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw v0
.end method

.method public declared-synchronized Q(Z)Z
    .locals 4
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/p1;->H()I

    .line 5
    move-result v0

    .line 6
    iget v1, p0, Landroidx/media3/exoplayer/source/p1;->A:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    const/4 v2, -0x1

    .line 9
    const/4 v3, 0x1

    .line 10
    if-eq v1, v2, :cond_0

    .line 12
    if-lt v0, v1, :cond_0

    .line 14
    monitor-exit p0

    .line 15
    return v3

    .line 16
    :cond_0
    :try_start_1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/p1;->M()Z

    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_3

    .line 22
    if-nez p1, :cond_2

    .line 24
    iget-boolean p1, p0, Landroidx/media3/exoplayer/source/p1;->B:Z

    .line 26
    if-nez p1, :cond_2

    .line 28
    iget-object p1, p0, Landroidx/media3/exoplayer/source/p1;->G:Landroidx/media3/common/m0;

    .line 30
    if-eqz p1, :cond_1

    .line 32
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->j:Landroidx/media3/common/m0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    if-eq p1, v0, :cond_1

    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/4 v3, 0x0

    .line 40
    :cond_2
    :goto_0
    monitor-exit p0

    .line 41
    return v3

    .line 42
    :cond_3
    :try_start_2
    iget-object p1, p0, Landroidx/media3/exoplayer/source/p1;->f:Landroidx/media3/exoplayer/source/z1;

    .line 44
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/source/z1;->f(I)Ljava/lang/Object;

    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Landroidx/media3/exoplayer/source/p1$c;

    .line 50
    iget-object p1, p1, Landroidx/media3/exoplayer/source/p1$c;->a:Landroidx/media3/common/m0;

    .line 52
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->j:Landroidx/media3/common/m0;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 54
    if-eq p1, v0, :cond_4

    .line 56
    monitor-exit p0

    .line 57
    return v3

    .line 58
    :cond_4
    :try_start_3
    iget p1, p0, Landroidx/media3/exoplayer/source/p1;->v:I

    .line 60
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/p1;->I(I)I

    .line 63
    move-result p1

    .line 64
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/p1;->R(I)Z

    .line 67
    move-result p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 68
    monitor-exit p0

    .line 69
    return p1

    .line 70
    :goto_1
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 71
    throw p1
.end method

.method public S()V
    .locals 2
    .annotation build Landroidx/annotation/i;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->k:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-interface {v0}, Landroidx/media3/exoplayer/drm/DrmSession;->getState()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->k:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 15
    invoke-interface {v0}, Landroidx/media3/exoplayer/drm/DrmSession;->getError()Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;

    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    throw v0

    .line 23
    :cond_1
    :goto_0
    return-void
.end method

.method public final declared-synchronized V()J
    .locals 2

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->v:I

    .line 4
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/p1;->I(I)I

    .line 7
    move-result v0

    .line 8
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/p1;->M()Z

    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 14
    iget-object v1, p0, Landroidx/media3/exoplayer/source/p1;->m:[J

    .line 16
    aget-wide v0, v1, v0

    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/p1;->H:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    :goto_0
    monitor-exit p0

    .line 24
    return-wide v0

    .line 25
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    throw v0
.end method

.method public W()V
    .locals 0
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/p1;->u()V

    .line 4
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/p1;->Z()V

    .line 7
    return-void
.end method

.method public X(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;IZ)I
    .locals 9
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p3, 0x2

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 7
    move v6, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v6, v1

    .line 10
    :goto_0
    iget-object v8, p0, Landroidx/media3/exoplayer/source/p1;->e:Landroidx/media3/exoplayer/source/p1$b;

    .line 12
    move-object v3, p0

    .line 13
    move-object v4, p1

    .line 14
    move-object v5, p2

    .line 15
    move v7, p4

    .line 16
    invoke-direct/range {v3 .. v8}, Landroidx/media3/exoplayer/source/p1;->U(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;ZZLandroidx/media3/exoplayer/source/p1$b;)I

    .line 19
    move-result p1

    .line 20
    const/4 p2, -0x4

    .line 21
    if-ne p1, p2, :cond_4

    .line 23
    invoke-virtual {v5}, Landroidx/media3/decoder/a;->j()Z

    .line 26
    move-result p2

    .line 27
    if-nez p2, :cond_4

    .line 29
    and-int/lit8 p2, p3, 0x1

    .line 31
    if-eqz p2, :cond_1

    .line 33
    move v1, v2

    .line 34
    :cond_1
    and-int/lit8 p2, p3, 0x4

    .line 36
    if-nez p2, :cond_3

    .line 38
    if-eqz v1, :cond_2

    .line 40
    iget-object p2, v3, Landroidx/media3/exoplayer/source/p1;->d:Landroidx/media3/exoplayer/source/n1;

    .line 42
    iget-object p3, v3, Landroidx/media3/exoplayer/source/p1;->e:Landroidx/media3/exoplayer/source/p1$b;

    .line 44
    invoke-virtual {p2, v5, p3}, Landroidx/media3/exoplayer/source/n1;->f(Landroidx/media3/decoder/DecoderInputBuffer;Landroidx/media3/exoplayer/source/p1$b;)V

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    iget-object p2, v3, Landroidx/media3/exoplayer/source/p1;->d:Landroidx/media3/exoplayer/source/n1;

    .line 50
    iget-object p3, v3, Landroidx/media3/exoplayer/source/p1;->e:Landroidx/media3/exoplayer/source/p1$b;

    .line 52
    invoke-virtual {p2, v5, p3}, Landroidx/media3/exoplayer/source/n1;->m(Landroidx/media3/decoder/DecoderInputBuffer;Landroidx/media3/exoplayer/source/p1$b;)V

    .line 55
    :cond_3
    :goto_1
    if-nez v1, :cond_4

    .line 57
    iget p2, v3, Landroidx/media3/exoplayer/source/p1;->v:I

    .line 59
    add-int/2addr p2, v2

    .line 60
    iput p2, v3, Landroidx/media3/exoplayer/source/p1;->v:I

    .line 62
    :cond_4
    return p1
.end method

.method public Y()V
    .locals 1
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/source/p1;->b0(Z)V

    .line 5
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/p1;->Z()V

    .line 8
    return-void
.end method

.method public final a(Landroidx/media3/common/util/s0;II)V
    .locals 0

    .prologue
    .line 1
    iget-object p3, p0, Landroidx/media3/exoplayer/source/p1;->d:Landroidx/media3/exoplayer/source/n1;

    .line 3
    invoke-virtual {p3, p1, p2}, Landroidx/media3/exoplayer/source/n1;->q(Landroidx/media3/common/util/s0;I)V

    .line 6
    return-void
.end method

.method public final a0()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/source/p1;->b0(Z)V

    .line 5
    return-void
.end method

.method public b0(Z)V
    .locals 4
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->d:Landroidx/media3/exoplayer/source/n1;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/n1;->n()V

    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 9
    iput v0, p0, Landroidx/media3/exoplayer/source/p1;->t:I

    .line 11
    iput v0, p0, Landroidx/media3/exoplayer/source/p1;->u:I

    .line 13
    iput v0, p0, Landroidx/media3/exoplayer/source/p1;->v:I

    .line 15
    const/4 v1, -0x1

    .line 16
    iput v1, p0, Landroidx/media3/exoplayer/source/p1;->A:I

    .line 18
    const/4 v1, 0x1

    .line 19
    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/p1;->C:Z

    .line 21
    const-wide/high16 v2, -0x8000000000000000L

    .line 23
    iput-wide v2, p0, Landroidx/media3/exoplayer/source/p1;->w:J

    .line 25
    iput-wide v2, p0, Landroidx/media3/exoplayer/source/p1;->y:J

    .line 27
    iput-wide v2, p0, Landroidx/media3/exoplayer/source/p1;->z:J

    .line 29
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/p1;->B:Z

    .line 31
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->f:Landroidx/media3/exoplayer/source/z1;

    .line 33
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/z1;->c()V

    .line 36
    if-eqz p1, :cond_0

    .line 38
    const/4 p1, 0x0

    .line 39
    iput-object p1, p0, Landroidx/media3/exoplayer/source/p1;->F:Landroidx/media3/common/m0;

    .line 41
    iput-object p1, p0, Landroidx/media3/exoplayer/source/p1;->G:Landroidx/media3/common/m0;

    .line 43
    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/p1;->D:Z

    .line 45
    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/p1;->I:Z

    .line 47
    :cond_0
    return-void
.end method

.method public final d(Landroidx/media3/common/b0;IZI)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p4, p0, Landroidx/media3/exoplayer/source/p1;->d:Landroidx/media3/exoplayer/source/n1;

    .line 3
    invoke-virtual {p4, p1, p2, p3}, Landroidx/media3/exoplayer/source/n1;->p(Landroidx/media3/common/b0;IZ)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final declared-synchronized d0(I)Z
    .locals 4

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/p1;->c0()V

    .line 5
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->t:I

    .line 7
    const/4 v1, 0x0

    .line 8
    if-lt p1, v0, :cond_2

    .line 10
    iget v2, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 12
    add-int/2addr v2, v0

    .line 13
    if-le p1, v2, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget v2, p0, Landroidx/media3/exoplayer/source/p1;->A:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    const/4 v3, -0x1

    .line 19
    if-eq v2, v3, :cond_1

    .line 21
    if-lt p1, v2, :cond_1

    .line 23
    monitor-exit p0

    .line 24
    return v1

    .line 25
    :cond_1
    const-wide/high16 v1, -0x8000000000000000L

    .line 27
    :try_start_1
    iput-wide v1, p0, Landroidx/media3/exoplayer/source/p1;->w:J

    .line 29
    sub-int/2addr p1, v0

    .line 30
    iput p1, p0, Landroidx/media3/exoplayer/source/p1;->v:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    monitor-exit p0

    .line 33
    const/4 p1, 0x1

    .line 34
    return p1

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    goto :goto_1

    .line 37
    :cond_2
    :goto_0
    monitor-exit p0

    .line 38
    return v1

    .line 39
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 40
    throw p1
.end method

.method public final e(Landroidx/media3/common/m0;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/p1;->B(Landroidx/media3/common/m0;)Landroidx/media3/common/m0;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/p1;->E:Z

    .line 8
    iput-object p1, p0, Landroidx/media3/exoplayer/source/p1;->F:Landroidx/media3/common/m0;

    .line 10
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/p1;->i0(Landroidx/media3/common/m0;)Z

    .line 13
    move-result p1

    .line 14
    iget-object v1, p0, Landroidx/media3/exoplayer/source/p1;->i:Landroidx/media3/exoplayer/source/p1$d;

    .line 16
    if-eqz v1, :cond_0

    .line 18
    if-eqz p1, :cond_0

    .line 20
    invoke-interface {v1, v0}, Landroidx/media3/exoplayer/source/p1$d;->r(Landroidx/media3/common/m0;)V

    .line 23
    :cond_0
    return-void
.end method

.method public final declared-synchronized e0(JZ)Z
    .locals 8

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/p1;->c0()V

    .line 5
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->v:I

    .line 7
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/p1;->I(I)I

    .line 10
    move-result v2

    .line 11
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/p1;->x:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 13
    const-wide/high16 v3, -0x8000000000000000L

    .line 15
    cmp-long v3, v0, v3

    .line 17
    if-eqz v3, :cond_0

    .line 19
    :try_start_1
    iget-wide v3, p0, Landroidx/media3/exoplayer/source/p1;->z:J

    .line 21
    invoke-static {v3, v4, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 24
    move-result-wide v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    move-object p1, v0

    .line 28
    move-object v1, p0

    .line 29
    goto :goto_4

    .line 30
    :cond_0
    :try_start_2
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/p1;->z:J

    .line 32
    :goto_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/p1;->M()Z

    .line 35
    move-result v3

    .line 36
    const/4 v7, 0x0

    .line 37
    if-eqz v3, :cond_1

    .line 39
    iget-object v3, p0, Landroidx/media3/exoplayer/source/p1;->q:[J

    .line 41
    aget-wide v4, v3, v2

    .line 43
    cmp-long v3, p1, v4

    .line 45
    if-ltz v3, :cond_1

    .line 47
    cmp-long v0, p1, v0

    .line 49
    if-lez v0, :cond_2

    .line 51
    if-nez p3, :cond_2

    .line 53
    :cond_1
    move-object v1, p0

    .line 54
    goto :goto_3

    .line 55
    :cond_2
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/p1;->I:Z

    .line 57
    if-eqz v0, :cond_3

    .line 59
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 61
    iget v1, p0, Landroidx/media3/exoplayer/source/p1;->v:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 63
    sub-int v3, v0, v1

    .line 65
    move-object v1, p0

    .line 66
    move-wide v4, p1

    .line 67
    move v6, p3

    .line 68
    :try_start_3
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/source/p1;->z(IIJZ)I

    .line 71
    move-result p1

    .line 72
    goto :goto_2

    .line 73
    :catchall_1
    move-exception v0

    .line 74
    :goto_1
    move-object p1, v0

    .line 75
    goto :goto_4

    .line 76
    :catchall_2
    move-exception v0

    .line 77
    move-object v1, p0

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    move-object v1, p0

    .line 80
    move-wide v4, p1

    .line 81
    iget p1, v1, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 83
    iget p2, v1, Landroidx/media3/exoplayer/source/p1;->v:I

    .line 85
    sub-int v3, p1, p2

    .line 87
    const/4 v6, 0x1

    .line 88
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/source/p1;->A(IIJZ)I

    .line 91
    move-result p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 92
    :goto_2
    const/4 p2, -0x1

    .line 93
    if-ne p1, p2, :cond_4

    .line 95
    monitor-exit p0

    .line 96
    return v7

    .line 97
    :cond_4
    :try_start_4
    iput-wide v4, v1, Landroidx/media3/exoplayer/source/p1;->w:J

    .line 99
    iget p2, v1, Landroidx/media3/exoplayer/source/p1;->v:I

    .line 101
    add-int/2addr p2, p1

    .line 102
    iput p2, v1, Landroidx/media3/exoplayer/source/p1;->v:I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 104
    monitor-exit p0

    .line 105
    const/4 p1, 0x1

    .line 106
    return p1

    .line 107
    :goto_3
    monitor-exit p0

    .line 108
    return v7

    .line 109
    :goto_4
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 110
    throw p1
.end method

.method public final declared-synchronized f0(J)V
    .locals 8

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/p1;->x:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 4
    cmp-long v0, p1, v0

    .line 6
    if-nez v0, :cond_0

    .line 8
    monitor-exit p0

    .line 9
    return-void

    .line 10
    :cond_0
    const-wide/high16 v0, -0x8000000000000000L

    .line 12
    cmp-long v0, p1, v0

    .line 14
    const/4 v1, -0x1

    .line 15
    if-nez v0, :cond_1

    .line 17
    :try_start_1
    iput v1, p0, Landroidx/media3/exoplayer/source/p1;->A:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    monitor-exit p0

    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    move-object p1, v0

    .line 23
    move-object v2, p0

    .line 24
    goto :goto_3

    .line 25
    :cond_1
    :try_start_2
    iget-wide v2, p0, Landroidx/media3/exoplayer/source/p1;->z:J

    .line 27
    cmp-long v0, p1, v2

    .line 29
    if-gtz v0, :cond_2

    .line 31
    iget v3, p0, Landroidx/media3/exoplayer/source/p1;->u:I

    .line 33
    iget v4, p0, Landroidx/media3/exoplayer/source/p1;->s:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 35
    const/4 v7, 0x0

    .line 36
    move-object v2, p0

    .line 37
    move-wide v5, p1

    .line 38
    :try_start_3
    invoke-direct/range {v2 .. v7}, Landroidx/media3/exoplayer/source/p1;->z(IIJZ)I

    .line 41
    move-result p1

    .line 42
    goto :goto_1

    .line 43
    :catchall_1
    move-exception v0

    .line 44
    :goto_0
    move-object p1, v0

    .line 45
    goto :goto_3

    .line 46
    :catchall_2
    move-exception v0

    .line 47
    move-object v2, p0

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    move-object v2, p0

    .line 50
    move-wide v5, p1

    .line 51
    move p1, v1

    .line 52
    :goto_1
    if-ne p1, v1, :cond_3

    .line 54
    goto :goto_2

    .line 55
    :cond_3
    iget p2, v2, Landroidx/media3/exoplayer/source/p1;->t:I

    .line 57
    add-int v1, p2, p1

    .line 59
    :goto_2
    iput v1, v2, Landroidx/media3/exoplayer/source/p1;->A:I

    .line 61
    iput-wide v5, v2, Landroidx/media3/exoplayer/source/p1;->x:J
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 63
    monitor-exit p0

    .line 64
    return-void

    .line 65
    :goto_3
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 66
    throw p1
.end method

.method public g(JIIILandroidx/media3/extractor/a1$a;)V
    .locals 11
    .param p6    # Landroidx/media3/extractor/a1$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/p1;->E:Z

    .line 3
    if-eqz v1, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/source/p1;->F:Landroidx/media3/common/m0;

    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/source/p1;->e(Landroidx/media3/common/m0;)V

    .line 13
    :cond_0
    and-int/lit8 v1, p3, 0x1

    .line 15
    const/4 v2, 0x1

    .line 16
    const/4 v3, 0x0

    .line 17
    if-eqz v1, :cond_1

    .line 19
    move v4, v2

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    move v4, v3

    .line 22
    :goto_0
    iget-boolean v5, p0, Landroidx/media3/exoplayer/source/p1;->C:Z

    .line 24
    if-eqz v5, :cond_3

    .line 26
    if-nez v4, :cond_2

    .line 28
    goto :goto_2

    .line 29
    :cond_2
    iput-boolean v3, p0, Landroidx/media3/exoplayer/source/p1;->C:Z

    .line 31
    :cond_3
    iget-wide v5, p0, Landroidx/media3/exoplayer/source/p1;->K:J

    .line 33
    add-long/2addr v5, p1

    .line 34
    iget-boolean v7, p0, Landroidx/media3/exoplayer/source/p1;->I:Z

    .line 36
    if-eqz v7, :cond_6

    .line 38
    iget-wide v7, p0, Landroidx/media3/exoplayer/source/p1;->w:J

    .line 40
    cmp-long v7, v5, v7

    .line 42
    if-gez v7, :cond_4

    .line 44
    goto :goto_2

    .line 45
    :cond_4
    if-nez v1, :cond_6

    .line 47
    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/p1;->J:Z

    .line 49
    if-nez v1, :cond_5

    .line 51
    new-instance v1, Ljava/lang/StringBuilder;

    .line 53
    const-string v7, "Overriding unexpected non-sync sample for format: "

    .line 55
    invoke-direct {v1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 58
    iget-object v7, p0, Landroidx/media3/exoplayer/source/p1;->G:Landroidx/media3/common/m0;

    .line 60
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 63
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    move-result-object v1

    .line 67
    const-string v7, "SampleQueue"

    .line 69
    invoke-static {v7, v1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    iput-boolean v2, p0, Landroidx/media3/exoplayer/source/p1;->J:Z

    .line 74
    :cond_5
    or-int/lit8 v1, p3, 0x1

    .line 76
    goto :goto_1

    .line 77
    :cond_6
    move v1, p3

    .line 78
    :goto_1
    iget-boolean v2, p0, Landroidx/media3/exoplayer/source/p1;->L:Z

    .line 80
    if-eqz v2, :cond_9

    .line 82
    if-eqz v4, :cond_8

    .line 84
    invoke-direct {p0, v5, v6}, Landroidx/media3/exoplayer/source/p1;->i(J)Z

    .line 87
    move-result v2

    .line 88
    if-nez v2, :cond_7

    .line 90
    goto :goto_2

    .line 91
    :cond_7
    iput-boolean v3, p0, Landroidx/media3/exoplayer/source/p1;->L:Z

    .line 93
    goto :goto_3

    .line 94
    :cond_8
    :goto_2
    return-void

    .line 95
    :cond_9
    :goto_3
    iget-object v2, p0, Landroidx/media3/exoplayer/source/p1;->d:Landroidx/media3/exoplayer/source/n1;

    .line 97
    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/n1;->e()J

    .line 100
    move-result-wide v2

    .line 101
    int-to-long v7, p4

    .line 102
    sub-long/2addr v2, v7

    .line 103
    move/from16 v7, p5

    .line 105
    int-to-long v7, v7

    .line 106
    sub-long/2addr v2, v7

    .line 107
    move-wide v9, v2

    .line 108
    move v3, v1

    .line 109
    move-wide v1, v5

    .line 110
    move-wide v4, v9

    .line 111
    move-object v0, p0

    .line 112
    move v6, p4

    .line 113
    move-object/from16 v7, p6

    .line 115
    invoke-direct/range {v0 .. v7}, Landroidx/media3/exoplayer/source/p1;->k(JIJILandroidx/media3/extractor/a1$a;)V

    .line 118
    return-void
.end method

.method public final g0(J)V
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/p1;->K:J

    .line 3
    cmp-long v0, v0, p1

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/p1;->K:J

    .line 9
    const/4 p1, 0x1

    .line 10
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/p1;->E:Z

    .line 12
    :cond_0
    return-void
.end method

.method public final h0(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/p1;->w:J

    .line 3
    return-void
.end method

.method public final j0(Landroidx/media3/exoplayer/source/p1$d;)V
    .locals 0
    .param p1    # Landroidx/media3/exoplayer/source/p1$d;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/p1;->i:Landroidx/media3/exoplayer/source/p1$d;

    .line 3
    return-void
.end method

.method public final declared-synchronized k0(I)V
    .locals 2

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    if-ltz p1, :cond_0

    .line 4
    :try_start_0
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->v:I

    .line 6
    add-int/2addr v0, p1

    .line 7
    iget v1, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 9
    if-gt v0, v1, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 19
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->v:I

    .line 21
    add-int/2addr v0, p1

    .line 22
    iput v0, p0, Landroidx/media3/exoplayer/source/p1;->v:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    monitor-exit p0

    .line 25
    return-void

    .line 26
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public final l0(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/p1;->H:J

    .line 3
    return-void
.end method

.method public final m0()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/p1;->L:Z

    .line 4
    return-void
.end method

.method public declared-synchronized r()J
    .locals 2

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->v:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    if-nez v0, :cond_0

    .line 6
    monitor-exit p0

    .line 7
    const-wide/16 v0, -0x1

    .line 9
    return-wide v0

    .line 10
    :cond_0
    :try_start_1
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/p1;->s(I)J

    .line 13
    move-result-wide v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    monitor-exit p0

    .line 15
    return-wide v0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 18
    throw v0
.end method

.method public final t(JZZ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->d:Landroidx/media3/exoplayer/source/n1;

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/source/p1;->p(JZZ)J

    .line 6
    move-result-wide p1

    .line 7
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/source/n1;->b(J)V

    .line 10
    return-void
.end method

.method public final u()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->d:Landroidx/media3/exoplayer/source/n1;

    .line 3
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/p1;->q()J

    .line 6
    move-result-wide v1

    .line 7
    invoke-virtual {v0, v1, v2}, Landroidx/media3/exoplayer/source/n1;->b(J)V

    .line 10
    return-void
.end method

.method public final v()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->d:Landroidx/media3/exoplayer/source/n1;

    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/p1;->r()J

    .line 6
    move-result-wide v1

    .line 7
    invoke-virtual {v0, v1, v2}, Landroidx/media3/exoplayer/source/n1;->b(J)V

    .line 10
    return-void
.end method

.method public final w(J)V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/source/p1;->s:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/p1;->F()J

    .line 9
    move-result-wide v0

    .line 10
    cmp-long v0, p1, v0

    .line 12
    if-lez v0, :cond_1

    .line 14
    const/4 v0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 v0, 0x0

    .line 17
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 20
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/source/p1;->l(J)I

    .line 23
    move-result p1

    .line 24
    iget p2, p0, Landroidx/media3/exoplayer/source/p1;->t:I

    .line 26
    add-int/2addr p2, p1

    .line 27
    invoke-virtual {p0, p2}, Landroidx/media3/exoplayer/source/p1;->y(I)V

    .line 30
    return-void
.end method

.method public final y(I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p1;->d:Landroidx/media3/exoplayer/source/n1;

    .line 3
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/p1;->x(I)J

    .line 6
    move-result-wide v1

    .line 7
    invoke-virtual {v0, v1, v2}, Landroidx/media3/exoplayer/source/n1;->c(J)V

    .line 10
    return-void
.end method
