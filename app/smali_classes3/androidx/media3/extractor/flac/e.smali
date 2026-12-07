.class public final Landroidx/media3/extractor/flac/e;
.super Ljava/lang/Object;
.source "FlacExtractor.java"

# interfaces
.implements Landroidx/media3/extractor/s;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/flac/e$a;
    }
.end annotation


# static fields
.field private static final A:I = -0x1

.field public static final r:Landroidx/media3/extractor/x;

.field public static final s:I = 0x1

.field private static final t:I = 0x0

.field private static final u:I = 0x1

.field private static final v:I = 0x2

.field private static final w:I = 0x3

.field private static final x:I = 0x4

.field private static final y:I = 0x5

.field private static final z:I = 0x8000


# instance fields
.field private final d:[B

.field private final e:Landroidx/media3/common/util/s0;

.field private final f:Z

.field private final g:Landroidx/media3/extractor/y$a;

.field private h:Landroidx/media3/extractor/u;

.field private i:Landroidx/media3/extractor/a1;

.field private j:I

.field private k:Landroidx/media3/common/g1;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private l:Landroidx/media3/extractor/b0;

.field private m:I

.field private n:I

.field private o:Landroidx/media3/extractor/flac/b;

.field private p:I

.field private q:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/flac/d;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/media3/extractor/flac/e;->r:Landroidx/media3/extractor/x;

    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Landroidx/media3/extractor/flac/e;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 3

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x2a

    .line 3
    new-array v0, v0, [B

    iput-object v0, p0, Landroidx/media3/extractor/flac/e;->d:[B

    .line 4
    new-instance v0, Landroidx/media3/common/util/s0;

    const v1, 0x8000

    new-array v1, v1, [B

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Landroidx/media3/common/util/s0;-><init>([BI)V

    iput-object v0, p0, Landroidx/media3/extractor/flac/e;->e:Landroidx/media3/common/util/s0;

    const/4 v0, 0x1

    and-int/2addr p1, v0

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    move v0, v2

    .line 5
    :goto_0
    iput-boolean v0, p0, Landroidx/media3/extractor/flac/e;->f:Z

    .line 6
    new-instance p1, Landroidx/media3/extractor/y$a;

    .line 7
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p1, p0, Landroidx/media3/extractor/flac/e;->g:Landroidx/media3/extractor/y$a;

    .line 9
    iput v2, p0, Landroidx/media3/extractor/flac/e;->j:I

    return-void
.end method

.method public static g()[Landroidx/media3/extractor/s;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-instance v1, Landroidx/media3/extractor/flac/e;

    .line 4
    invoke-direct {v1, v0}, Landroidx/media3/extractor/flac/e;-><init>(I)V

    .line 7
    const/4 v2, 0x1

    .line 8
    new-array v2, v2, [Landroidx/media3/extractor/s;

    .line 10
    aput-object v1, v2, v0

    .line 12
    return-object v2
.end method

.method private h(Landroidx/media3/common/util/s0;Z)J
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/flac/e;->l:Landroidx/media3/extractor/b0;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->g()I

    .line 9
    move-result v0

    .line 10
    :goto_0
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->j()I

    .line 13
    move-result v1

    .line 14
    add-int/lit8 v1, v1, -0x10

    .line 16
    if-gt v0, v1, :cond_1

    .line 18
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 21
    iget-object v1, p0, Landroidx/media3/extractor/flac/e;->l:Landroidx/media3/extractor/b0;

    .line 23
    iget v2, p0, Landroidx/media3/extractor/flac/e;->n:I

    .line 25
    iget-object v3, p0, Landroidx/media3/extractor/flac/e;->g:Landroidx/media3/extractor/y$a;

    .line 27
    invoke-static {p1, v1, v2, v3}, Landroidx/media3/extractor/y;->d(Landroidx/media3/common/util/s0;Landroidx/media3/extractor/b0;ILandroidx/media3/extractor/y$a;)Z

    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_0

    .line 33
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 36
    iget-object p1, p0, Landroidx/media3/extractor/flac/e;->g:Landroidx/media3/extractor/y$a;

    .line 38
    iget-wide p1, p1, Landroidx/media3/extractor/y$a;->a:J

    .line 40
    return-wide p1

    .line 41
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    if-eqz p2, :cond_5

    .line 46
    :goto_1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->j()I

    .line 49
    move-result p2

    .line 50
    iget v1, p0, Landroidx/media3/extractor/flac/e;->m:I

    .line 52
    sub-int/2addr p2, v1

    .line 53
    if-gt v0, p2, :cond_4

    .line 55
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 58
    const/4 p2, 0x0

    .line 59
    :try_start_0
    iget-object v1, p0, Landroidx/media3/extractor/flac/e;->l:Landroidx/media3/extractor/b0;

    .line 61
    iget v2, p0, Landroidx/media3/extractor/flac/e;->n:I

    .line 63
    iget-object v3, p0, Landroidx/media3/extractor/flac/e;->g:Landroidx/media3/extractor/y$a;

    .line 65
    invoke-static {p1, v1, v2, v3}, Landroidx/media3/extractor/y;->d(Landroidx/media3/common/util/s0;Landroidx/media3/extractor/b0;ILandroidx/media3/extractor/y$a;)Z

    .line 68
    move-result v1
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 69
    goto :goto_2

    .line 70
    :catch_0
    move v1, p2

    .line 71
    :goto_2
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->g()I

    .line 74
    move-result v2

    .line 75
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->j()I

    .line 78
    move-result v3

    .line 79
    if-le v2, v3, :cond_2

    .line 81
    goto :goto_3

    .line 82
    :cond_2
    move p2, v1

    .line 83
    :goto_3
    if-eqz p2, :cond_3

    .line 85
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 88
    iget-object p1, p0, Landroidx/media3/extractor/flac/e;->g:Landroidx/media3/extractor/y$a;

    .line 90
    iget-wide p1, p1, Landroidx/media3/extractor/y$a;->a:J

    .line 92
    return-wide p1

    .line 93
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 95
    goto :goto_1

    .line 96
    :cond_4
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->j()I

    .line 99
    move-result p2

    .line 100
    invoke-virtual {p1, p2}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 103
    goto :goto_4

    .line 104
    :cond_5
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 107
    :goto_4
    const-wide/16 p1, -0x1

    .line 109
    return-wide p1
.end method

.method private i(Landroidx/media3/extractor/t;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/extractor/z;->b(Landroidx/media3/extractor/t;)I

    .line 4
    move-result v0

    .line 5
    iput v0, p0, Landroidx/media3/extractor/flac/e;->n:I

    .line 7
    iget-object v0, p0, Landroidx/media3/extractor/flac/e;->h:Landroidx/media3/extractor/u;

    .line 9
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    check-cast v0, Landroidx/media3/extractor/u;

    .line 14
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 17
    move-result-wide v1

    .line 18
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getLength()J

    .line 21
    move-result-wide v3

    .line 22
    invoke-direct {p0, v1, v2, v3, v4}, Landroidx/media3/extractor/flac/e;->j(JJ)Landroidx/media3/extractor/s0;

    .line 25
    move-result-object p1

    .line 26
    invoke-interface {v0, p1}, Landroidx/media3/extractor/u;->t(Landroidx/media3/extractor/s0;)V

    .line 29
    const/4 p1, 0x5

    .line 30
    iput p1, p0, Landroidx/media3/extractor/flac/e;->j:I

    .line 32
    return-void
.end method

.method private j(JJ)Landroidx/media3/extractor/s0;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/flac/e;->l:Landroidx/media3/extractor/b0;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object v2, p0, Landroidx/media3/extractor/flac/e;->l:Landroidx/media3/extractor/b0;

    .line 8
    iget-object v0, v2, Landroidx/media3/extractor/b0;->k:Landroidx/media3/extractor/b0$a;

    .line 10
    if-eqz v0, :cond_0

    .line 12
    iget-object v0, v0, Landroidx/media3/extractor/b0$a;->a:[J

    .line 14
    array-length v0, v0

    .line 15
    if-lez v0, :cond_0

    .line 17
    new-instance p3, Landroidx/media3/extractor/a0;

    .line 19
    invoke-direct {p3, v2, p1, p2}, Landroidx/media3/extractor/a0;-><init>(Landroidx/media3/extractor/b0;J)V

    .line 22
    return-object p3

    .line 23
    :cond_0
    const-wide/16 v0, -0x1

    .line 25
    cmp-long v0, p3, v0

    .line 27
    if-eqz v0, :cond_1

    .line 29
    iget-wide v0, v2, Landroidx/media3/extractor/b0;->j:J

    .line 31
    const-wide/16 v3, 0x0

    .line 33
    cmp-long v0, v0, v3

    .line 35
    if-lez v0, :cond_1

    .line 37
    new-instance v1, Landroidx/media3/extractor/flac/b;

    .line 39
    iget v3, p0, Landroidx/media3/extractor/flac/e;->n:I

    .line 41
    move-wide v4, p1

    .line 42
    move-wide v6, p3

    .line 43
    invoke-direct/range {v1 .. v7}, Landroidx/media3/extractor/flac/b;-><init>(Landroidx/media3/extractor/b0;IJJ)V

    .line 46
    iput-object v1, p0, Landroidx/media3/extractor/flac/e;->o:Landroidx/media3/extractor/flac/b;

    .line 48
    invoke-virtual {v1}, Landroidx/media3/extractor/e;->b()Landroidx/media3/extractor/s0;

    .line 51
    move-result-object p1

    .line 52
    return-object p1

    .line 53
    :cond_1
    new-instance p1, Landroidx/media3/extractor/s0$b;

    .line 55
    invoke-virtual {v2}, Landroidx/media3/extractor/b0;->h()J

    .line 58
    move-result-wide p2

    .line 59
    invoke-direct {p1, p2, p3}, Landroidx/media3/extractor/s0$b;-><init>(J)V

    .line 62
    return-object p1
.end method

.method private k(Landroidx/media3/extractor/t;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/flac/e;->d:[B

    .line 3
    const/4 v1, 0x0

    .line 4
    array-length v2, v0

    .line 5
    invoke-interface {p1, v0, v1, v2}, Landroidx/media3/extractor/t;->j([BII)V

    .line 8
    invoke-interface {p1}, Landroidx/media3/extractor/t;->o()V

    .line 11
    const/4 p1, 0x2

    .line 12
    iput p1, p0, Landroidx/media3/extractor/flac/e;->j:I

    .line 14
    return-void
.end method

.method private l()V
    .locals 11

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/flac/e;->q:J

    .line 3
    const-wide/32 v2, 0xf4240

    .line 6
    mul-long/2addr v0, v2

    .line 7
    iget-object v2, p0, Landroidx/media3/extractor/flac/e;->l:Landroidx/media3/extractor/b0;

    .line 9
    invoke-static {v2}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    iget v2, v2, Landroidx/media3/extractor/b0;->e:I

    .line 14
    int-to-long v2, v2

    .line 15
    div-long v5, v0, v2

    .line 17
    iget-object v4, p0, Landroidx/media3/extractor/flac/e;->i:Landroidx/media3/extractor/a1;

    .line 19
    iget v8, p0, Landroidx/media3/extractor/flac/e;->p:I

    .line 21
    const/4 v9, 0x0

    .line 22
    const/4 v10, 0x0

    .line 23
    const/4 v7, 0x1

    .line 24
    invoke-interface/range {v4 .. v10}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 27
    return-void
.end method

.method private m(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/flac/e;->i:Landroidx/media3/extractor/a1;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object v0, p0, Landroidx/media3/extractor/flac/e;->l:Landroidx/media3/extractor/b0;

    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    iget-object v0, p0, Landroidx/media3/extractor/flac/e;->o:Landroidx/media3/extractor/flac/b;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-virtual {v0}, Landroidx/media3/extractor/e;->d()Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    iget-object v0, p0, Landroidx/media3/extractor/flac/e;->o:Landroidx/media3/extractor/flac/b;

    .line 23
    invoke-virtual {v0, p1, p2}, Landroidx/media3/extractor/e;->c(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I

    .line 26
    move-result p1

    .line 27
    return p1

    .line 28
    :cond_0
    iget-wide v0, p0, Landroidx/media3/extractor/flac/e;->q:J

    .line 30
    const-wide/16 v2, -0x1

    .line 32
    cmp-long p2, v0, v2

    .line 34
    const/4 v0, 0x0

    .line 35
    if-nez p2, :cond_1

    .line 37
    iget-object p2, p0, Landroidx/media3/extractor/flac/e;->l:Landroidx/media3/extractor/b0;

    .line 39
    invoke-static {p1, p2}, Landroidx/media3/extractor/y;->j(Landroidx/media3/extractor/t;Landroidx/media3/extractor/b0;)J

    .line 42
    move-result-wide p1

    .line 43
    iput-wide p1, p0, Landroidx/media3/extractor/flac/e;->q:J

    .line 45
    return v0

    .line 46
    :cond_1
    iget-object p2, p0, Landroidx/media3/extractor/flac/e;->e:Landroidx/media3/common/util/s0;

    .line 48
    invoke-virtual {p2}, Landroidx/media3/common/util/s0;->j()I

    .line 51
    move-result p2

    .line 52
    const v1, 0x8000

    .line 55
    if-ge p2, v1, :cond_4

    .line 57
    iget-object v4, p0, Landroidx/media3/extractor/flac/e;->e:Landroidx/media3/common/util/s0;

    .line 59
    invoke-virtual {v4}, Landroidx/media3/common/util/s0;->f()[B

    .line 62
    move-result-object v4

    .line 63
    sub-int/2addr v1, p2

    .line 64
    invoke-interface {p1, v4, p2, v1}, Landroidx/media3/extractor/t;->read([BII)I

    .line 67
    move-result p1

    .line 68
    const/4 v1, -0x1

    .line 69
    if-ne p1, v1, :cond_2

    .line 71
    const/4 v4, 0x1

    .line 72
    goto :goto_0

    .line 73
    :cond_2
    move v4, v0

    .line 74
    :goto_0
    if-nez v4, :cond_3

    .line 76
    iget-object v1, p0, Landroidx/media3/extractor/flac/e;->e:Landroidx/media3/common/util/s0;

    .line 78
    add-int/2addr p2, p1

    .line 79
    invoke-virtual {v1, p2}, Landroidx/media3/common/util/s0;->i0(I)V

    .line 82
    goto :goto_1

    .line 83
    :cond_3
    iget-object p1, p0, Landroidx/media3/extractor/flac/e;->e:Landroidx/media3/common/util/s0;

    .line 85
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 88
    move-result p1

    .line 89
    if-nez p1, :cond_5

    .line 91
    invoke-direct {p0}, Landroidx/media3/extractor/flac/e;->l()V

    .line 94
    return v1

    .line 95
    :cond_4
    move v4, v0

    .line 96
    :cond_5
    :goto_1
    iget-object p1, p0, Landroidx/media3/extractor/flac/e;->e:Landroidx/media3/common/util/s0;

    .line 98
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->g()I

    .line 101
    move-result p1

    .line 102
    iget p2, p0, Landroidx/media3/extractor/flac/e;->p:I

    .line 104
    iget v1, p0, Landroidx/media3/extractor/flac/e;->m:I

    .line 106
    if-ge p2, v1, :cond_6

    .line 108
    iget-object v5, p0, Landroidx/media3/extractor/flac/e;->e:Landroidx/media3/common/util/s0;

    .line 110
    sub-int/2addr v1, p2

    .line 111
    invoke-virtual {v5}, Landroidx/media3/common/util/s0;->a()I

    .line 114
    move-result p2

    .line 115
    invoke-static {v1, p2}, Ljava/lang/Math;->min(II)I

    .line 118
    move-result p2

    .line 119
    invoke-virtual {v5, p2}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 122
    :cond_6
    iget-object p2, p0, Landroidx/media3/extractor/flac/e;->e:Landroidx/media3/common/util/s0;

    .line 124
    invoke-direct {p0, p2, v4}, Landroidx/media3/extractor/flac/e;->h(Landroidx/media3/common/util/s0;Z)J

    .line 127
    move-result-wide v4

    .line 128
    iget-object p2, p0, Landroidx/media3/extractor/flac/e;->e:Landroidx/media3/common/util/s0;

    .line 130
    invoke-virtual {p2}, Landroidx/media3/common/util/s0;->g()I

    .line 133
    move-result p2

    .line 134
    sub-int/2addr p2, p1

    .line 135
    iget-object v1, p0, Landroidx/media3/extractor/flac/e;->e:Landroidx/media3/common/util/s0;

    .line 137
    invoke-virtual {v1, p1}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 140
    iget-object p1, p0, Landroidx/media3/extractor/flac/e;->i:Landroidx/media3/extractor/a1;

    .line 142
    iget-object v1, p0, Landroidx/media3/extractor/flac/e;->e:Landroidx/media3/common/util/s0;

    .line 144
    invoke-interface {p1, v1, p2}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 147
    iget p1, p0, Landroidx/media3/extractor/flac/e;->p:I

    .line 149
    add-int/2addr p1, p2

    .line 150
    iput p1, p0, Landroidx/media3/extractor/flac/e;->p:I

    .line 152
    cmp-long p1, v4, v2

    .line 154
    if-eqz p1, :cond_7

    .line 156
    invoke-direct {p0}, Landroidx/media3/extractor/flac/e;->l()V

    .line 159
    iput v0, p0, Landroidx/media3/extractor/flac/e;->p:I

    .line 161
    iput-wide v4, p0, Landroidx/media3/extractor/flac/e;->q:J

    .line 163
    :cond_7
    iget-object p1, p0, Landroidx/media3/extractor/flac/e;->e:Landroidx/media3/common/util/s0;

    .line 165
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->f()[B

    .line 168
    move-result-object p1

    .line 169
    array-length p1, p1

    .line 170
    iget-object p2, p0, Landroidx/media3/extractor/flac/e;->e:Landroidx/media3/common/util/s0;

    .line 172
    invoke-virtual {p2}, Landroidx/media3/common/util/s0;->j()I

    .line 175
    move-result p2

    .line 176
    sub-int/2addr p1, p2

    .line 177
    iget-object p2, p0, Landroidx/media3/extractor/flac/e;->e:Landroidx/media3/common/util/s0;

    .line 179
    invoke-virtual {p2}, Landroidx/media3/common/util/s0;->a()I

    .line 182
    move-result p2

    .line 183
    const/16 v1, 0x10

    .line 185
    if-ge p2, v1, :cond_8

    .line 187
    if-ge p1, v1, :cond_8

    .line 189
    iget-object p1, p0, Landroidx/media3/extractor/flac/e;->e:Landroidx/media3/common/util/s0;

    .line 191
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 194
    move-result p1

    .line 195
    iget-object p2, p0, Landroidx/media3/extractor/flac/e;->e:Landroidx/media3/common/util/s0;

    .line 197
    invoke-virtual {p2}, Landroidx/media3/common/util/s0;->f()[B

    .line 200
    move-result-object p2

    .line 201
    iget-object v1, p0, Landroidx/media3/extractor/flac/e;->e:Landroidx/media3/common/util/s0;

    .line 203
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->g()I

    .line 206
    move-result v1

    .line 207
    iget-object v2, p0, Landroidx/media3/extractor/flac/e;->e:Landroidx/media3/common/util/s0;

    .line 209
    invoke-virtual {v2}, Landroidx/media3/common/util/s0;->f()[B

    .line 212
    move-result-object v2

    .line 213
    invoke-static {p2, v1, v2, v0, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 216
    iget-object p2, p0, Landroidx/media3/extractor/flac/e;->e:Landroidx/media3/common/util/s0;

    .line 218
    invoke-virtual {p2, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 221
    iget-object p2, p0, Landroidx/media3/extractor/flac/e;->e:Landroidx/media3/common/util/s0;

    .line 223
    invoke-virtual {p2, p1}, Landroidx/media3/common/util/s0;->i0(I)V

    .line 226
    :cond_8
    return v0
.end method

.method private n(Landroidx/media3/extractor/t;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/flac/e;->f:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    xor-int/2addr v0, v1

    .line 5
    invoke-static {p1, v0}, Landroidx/media3/extractor/z;->d(Landroidx/media3/extractor/t;Z)Landroidx/media3/common/g1;

    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Landroidx/media3/extractor/flac/e;->k:Landroidx/media3/common/g1;

    .line 11
    iput v1, p0, Landroidx/media3/extractor/flac/e;->j:I

    .line 13
    return-void
.end method

.method private o(Landroidx/media3/extractor/t;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/z$a;

    .line 3
    iget-object v1, p0, Landroidx/media3/extractor/flac/e;->l:Landroidx/media3/extractor/b0;

    .line 5
    invoke-direct {v0, v1}, Landroidx/media3/extractor/z$a;-><init>(Landroidx/media3/extractor/b0;)V

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    if-nez v1, :cond_0

    .line 11
    invoke-static {p1, v0}, Landroidx/media3/extractor/z;->e(Landroidx/media3/extractor/t;Landroidx/media3/extractor/z$a;)Z

    .line 14
    move-result v1

    .line 15
    iget-object v2, v0, Landroidx/media3/extractor/z$a;->a:Landroidx/media3/extractor/b0;

    .line 17
    invoke-static {v2}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    iput-object v2, p0, Landroidx/media3/extractor/flac/e;->l:Landroidx/media3/extractor/b0;

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object p1, p0, Landroidx/media3/extractor/flac/e;->l:Landroidx/media3/extractor/b0;

    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    iget-object p1, p0, Landroidx/media3/extractor/flac/e;->l:Landroidx/media3/extractor/b0;

    .line 30
    iget p1, p1, Landroidx/media3/extractor/b0;->c:I

    .line 32
    const/4 v0, 0x6

    .line 33
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 36
    move-result p1

    .line 37
    iput p1, p0, Landroidx/media3/extractor/flac/e;->m:I

    .line 39
    iget-object p1, p0, Landroidx/media3/extractor/flac/e;->l:Landroidx/media3/extractor/b0;

    .line 41
    iget-object v0, p0, Landroidx/media3/extractor/flac/e;->d:[B

    .line 43
    iget-object v1, p0, Landroidx/media3/extractor/flac/e;->k:Landroidx/media3/common/g1;

    .line 45
    invoke-virtual {p1, v0, v1}, Landroidx/media3/extractor/b0;->i([BLandroidx/media3/common/g1;)Landroidx/media3/common/m0;

    .line 48
    move-result-object p1

    .line 49
    iget-object v0, p0, Landroidx/media3/extractor/flac/e;->i:Landroidx/media3/extractor/a1;

    .line 51
    invoke-virtual {p1}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 54
    move-result-object p1

    .line 55
    const-string v1, "audio/flac"

    .line 57
    invoke-virtual {p1, v1}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 60
    invoke-virtual {p1}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 63
    move-result-object p1

    .line 64
    invoke-interface {v0, p1}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 67
    iget-object p1, p0, Landroidx/media3/extractor/flac/e;->i:Landroidx/media3/extractor/a1;

    .line 69
    iget-object v0, p0, Landroidx/media3/extractor/flac/e;->l:Landroidx/media3/extractor/b0;

    .line 71
    invoke-virtual {v0}, Landroidx/media3/extractor/b0;->h()J

    .line 74
    move-result-wide v0

    .line 75
    invoke-interface {p1, v0, v1}, Landroidx/media3/extractor/a1;->c(J)V

    .line 78
    const/4 p1, 0x4

    .line 79
    iput p1, p0, Landroidx/media3/extractor/flac/e;->j:I

    .line 81
    return-void
.end method

.method private p(Landroidx/media3/extractor/t;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/extractor/z;->i(Landroidx/media3/extractor/t;)V

    .line 4
    const/4 p1, 0x3

    .line 5
    iput p1, p0, Landroidx/media3/extractor/flac/e;->j:I

    .line 7
    return-void
.end method


# virtual methods
.method public a(JJ)V
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long p1, p1, v0

    .line 5
    const/4 p2, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 8
    iput p2, p0, Landroidx/media3/extractor/flac/e;->j:I

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p1, p0, Landroidx/media3/extractor/flac/e;->o:Landroidx/media3/extractor/flac/b;

    .line 13
    if-eqz p1, :cond_1

    .line 15
    invoke-virtual {p1, p3, p4}, Landroidx/media3/extractor/e;->h(J)V

    .line 18
    :cond_1
    :goto_0
    cmp-long p1, p3, v0

    .line 20
    if-nez p1, :cond_2

    .line 22
    goto :goto_1

    .line 23
    :cond_2
    const-wide/16 v0, -0x1

    .line 25
    :goto_1
    iput-wide v0, p0, Landroidx/media3/extractor/flac/e;->q:J

    .line 27
    iput p2, p0, Landroidx/media3/extractor/flac/e;->p:I

    .line 29
    iget-object p1, p0, Landroidx/media3/extractor/flac/e;->e:Landroidx/media3/common/util/s0;

    .line 31
    invoke-virtual {p1, p2}, Landroidx/media3/common/util/s0;->f0(I)V

    .line 34
    return-void
.end method

.method public d(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/flac/e;->j:I

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_5

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq v0, v2, :cond_4

    .line 9
    const/4 v2, 0x2

    .line 10
    if-eq v0, v2, :cond_3

    .line 12
    const/4 v2, 0x3

    .line 13
    if-eq v0, v2, :cond_2

    .line 15
    const/4 v2, 0x4

    .line 16
    if-eq v0, v2, :cond_1

    .line 18
    const/4 v1, 0x5

    .line 19
    if-ne v0, v1, :cond_0

    .line 21
    invoke-direct {p0, p1, p2}, Landroidx/media3/extractor/flac/e;->m(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I

    .line 24
    move-result p1

    .line 25
    return p1

    .line 26
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 28
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 31
    throw p1

    .line 32
    :cond_1
    invoke-direct {p0, p1}, Landroidx/media3/extractor/flac/e;->i(Landroidx/media3/extractor/t;)V

    .line 35
    return v1

    .line 36
    :cond_2
    invoke-direct {p0, p1}, Landroidx/media3/extractor/flac/e;->o(Landroidx/media3/extractor/t;)V

    .line 39
    return v1

    .line 40
    :cond_3
    invoke-direct {p0, p1}, Landroidx/media3/extractor/flac/e;->p(Landroidx/media3/extractor/t;)V

    .line 43
    return v1

    .line 44
    :cond_4
    invoke-direct {p0, p1}, Landroidx/media3/extractor/flac/e;->k(Landroidx/media3/extractor/t;)V

    .line 47
    return v1

    .line 48
    :cond_5
    invoke-direct {p0, p1}, Landroidx/media3/extractor/flac/e;->n(Landroidx/media3/extractor/t;)V

    .line 51
    return v1
.end method

.method public e(Landroidx/media3/extractor/t;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p1, v0}, Landroidx/media3/extractor/z;->c(Landroidx/media3/extractor/t;Z)Landroidx/media3/common/g1;

    .line 5
    invoke-static {p1}, Landroidx/media3/extractor/z;->a(Landroidx/media3/extractor/t;)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public f(Landroidx/media3/extractor/u;)V
    .locals 2

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/extractor/flac/e;->h:Landroidx/media3/extractor/u;

    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    invoke-interface {p1, v0, v1}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Landroidx/media3/extractor/flac/e;->i:Landroidx/media3/extractor/a1;

    .line 11
    invoke-interface {p1}, Landroidx/media3/extractor/u;->o()V

    .line 14
    return-void
.end method

.method public release()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
