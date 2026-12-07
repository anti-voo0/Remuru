.class final Landroidx/media3/extractor/text/u;
.super Ljava/lang/Object;
.source "SubtitleTranscodingTrackOutput.java"

# interfaces
.implements Landroidx/media3/extractor/a1;


# static fields
.field private static final n:Ljava/lang/String;


# instance fields
.field private final d:Landroidx/media3/extractor/a1;

.field private final e:Landroidx/media3/extractor/text/q$a;

.field private final f:Landroidx/media3/extractor/text/c;

.field private final g:Landroidx/media3/common/util/s0;

.field private h:I

.field private i:I

.field private j:[B

.field private k:Landroidx/media3/extractor/text/q;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private l:Landroidx/media3/common/m0;

.field private m:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "SubtitleTranscodingTO"

    sput-object v0, Landroidx/media3/extractor/text/u;->n:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroidx/media3/extractor/a1;Landroidx/media3/extractor/text/q$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/text/u;->d:Landroidx/media3/extractor/a1;

    .line 6
    iput-object p2, p0, Landroidx/media3/extractor/text/u;->e:Landroidx/media3/extractor/text/q$a;

    .line 8
    new-instance p1, Landroidx/media3/extractor/text/c;

    .line 10
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 13
    iput-object p1, p0, Landroidx/media3/extractor/text/u;->f:Landroidx/media3/extractor/text/c;

    .line 15
    const/4 p1, 0x0

    .line 16
    iput p1, p0, Landroidx/media3/extractor/text/u;->h:I

    .line 18
    iput p1, p0, Landroidx/media3/extractor/text/u;->i:I

    .line 20
    sget-object p1, Landroidx/media3/common/util/r1;->f:[B

    .line 22
    iput-object p1, p0, Landroidx/media3/extractor/text/u;->j:[B

    .line 24
    new-instance p1, Landroidx/media3/common/util/s0;

    .line 26
    invoke-direct {p1}, Landroidx/media3/common/util/s0;-><init>()V

    .line 29
    iput-object p1, p0, Landroidx/media3/extractor/text/u;->g:Landroidx/media3/common/util/s0;

    .line 31
    return-void
.end method

.method public static synthetic h(Landroidx/media3/extractor/text/u;JILandroidx/media3/extractor/text/d;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p4, p1, p2, p3}, Landroidx/media3/extractor/text/u;->j(Landroidx/media3/extractor/text/d;JI)V

    .line 4
    return-void
.end method

.method private i(I)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/u;->j:[B

    .line 3
    array-length v0, v0

    .line 4
    iget v1, p0, Landroidx/media3/extractor/text/u;->i:I

    .line 6
    sub-int/2addr v0, v1

    .line 7
    if-lt v0, p1, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iget v0, p0, Landroidx/media3/extractor/text/u;->h:I

    .line 12
    sub-int/2addr v1, v0

    .line 13
    mul-int/lit8 v0, v1, 0x2

    .line 15
    add-int/2addr p1, v1

    .line 16
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 19
    move-result p1

    .line 20
    iget-object v0, p0, Landroidx/media3/extractor/text/u;->j:[B

    .line 22
    array-length v2, v0

    .line 23
    if-gt p1, v2, :cond_1

    .line 25
    move-object p1, v0

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    new-array p1, p1, [B

    .line 29
    :goto_0
    iget v2, p0, Landroidx/media3/extractor/text/u;->h:I

    .line 31
    const/4 v3, 0x0

    .line 32
    invoke-static {v0, v2, p1, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 35
    iput v3, p0, Landroidx/media3/extractor/text/u;->h:I

    .line 37
    iput v1, p0, Landroidx/media3/extractor/text/u;->i:I

    .line 39
    iput-object p1, p0, Landroidx/media3/extractor/text/u;->j:[B

    .line 41
    return-void
.end method

.method private j(Landroidx/media3/extractor/text/d;JI)V
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/u;->l:Landroidx/media3/common/m0;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object v0, p0, Landroidx/media3/extractor/text/u;->f:Landroidx/media3/extractor/text/c;

    .line 8
    iget-object v1, p1, Landroidx/media3/extractor/text/d;->a:Lcom/google/common/collect/k6;

    .line 10
    iget-wide v2, p1, Landroidx/media3/extractor/text/d;->c:J

    .line 12
    invoke-virtual {v0, v1, v2, v3}, Landroidx/media3/extractor/text/c;->a(Ljava/util/List;J)[B

    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Landroidx/media3/extractor/text/u;->g:Landroidx/media3/common/util/s0;

    .line 18
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    array-length v2, v0

    .line 22
    invoke-virtual {v1, v0, v2}, Landroidx/media3/common/util/s0;->h0([BI)V

    .line 25
    iget-object v1, p0, Landroidx/media3/extractor/text/u;->d:Landroidx/media3/extractor/a1;

    .line 27
    iget-object v2, p0, Landroidx/media3/extractor/text/u;->g:Landroidx/media3/common/util/s0;

    .line 29
    array-length v3, v0

    .line 30
    invoke-interface {v1, v2, v3}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 33
    iget-wide v1, p1, Landroidx/media3/extractor/text/d;->b:J

    .line 35
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 40
    cmp-long p1, v1, v3

    .line 42
    const/4 v3, 0x1

    .line 43
    const-wide v4, 0x7fffffffffffffffL

    .line 48
    if-nez p1, :cond_1

    .line 50
    iget-object p1, p0, Landroidx/media3/extractor/text/u;->l:Landroidx/media3/common/m0;

    .line 52
    iget-wide v1, p1, Landroidx/media3/common/m0;->u:J

    .line 54
    cmp-long p1, v1, v4

    .line 56
    if-nez p1, :cond_0

    .line 58
    move p1, v3

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    const/4 p1, 0x0

    .line 61
    :goto_0
    invoke-static {p1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 64
    :goto_1
    move-wide v5, p2

    .line 65
    goto :goto_2

    .line 66
    :cond_1
    iget-object p1, p0, Landroidx/media3/extractor/text/u;->l:Landroidx/media3/common/m0;

    .line 68
    iget-wide v6, p1, Landroidx/media3/common/m0;->u:J

    .line 70
    cmp-long p1, v6, v4

    .line 72
    if-nez p1, :cond_2

    .line 74
    add-long/2addr p2, v1

    .line 75
    goto :goto_1

    .line 76
    :cond_2
    add-long p2, v1, v6

    .line 78
    goto :goto_1

    .line 79
    :goto_2
    iget-object v4, p0, Landroidx/media3/extractor/text/u;->d:Landroidx/media3/extractor/a1;

    .line 81
    or-int/lit8 v7, p4, 0x1

    .line 83
    array-length v8, v0

    .line 84
    const/4 v9, 0x0

    .line 85
    const/4 v10, 0x0

    .line 86
    invoke-interface/range {v4 .. v10}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 89
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/common/util/s0;II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/u;->k:Landroidx/media3/extractor/text/q;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/extractor/text/u;->d:Landroidx/media3/extractor/a1;

    .line 7
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/extractor/a1;->a(Landroidx/media3/common/util/s0;II)V

    .line 10
    return-void

    .line 11
    :cond_0
    invoke-direct {p0, p2}, Landroidx/media3/extractor/text/u;->i(I)V

    .line 14
    iget-object p3, p0, Landroidx/media3/extractor/text/u;->j:[B

    .line 16
    iget v0, p0, Landroidx/media3/extractor/text/u;->i:I

    .line 18
    invoke-virtual {p1, p3, v0, p2}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 21
    iget p1, p0, Landroidx/media3/extractor/text/u;->i:I

    .line 23
    add-int/2addr p1, p2

    .line 24
    iput p1, p0, Landroidx/media3/extractor/text/u;->i:I

    .line 26
    return-void
.end method

.method public d(Landroidx/media3/common/b0;IZI)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/u;->k:Landroidx/media3/extractor/text/q;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/extractor/text/u;->d:Landroidx/media3/extractor/a1;

    .line 7
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/media3/extractor/a1;->d(Landroidx/media3/common/b0;IZI)I

    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    invoke-direct {p0, p2}, Landroidx/media3/extractor/text/u;->i(I)V

    .line 15
    iget-object p4, p0, Landroidx/media3/extractor/text/u;->j:[B

    .line 17
    iget v0, p0, Landroidx/media3/extractor/text/u;->i:I

    .line 19
    invoke-interface {p1, p4, v0, p2}, Landroidx/media3/common/b0;->read([BII)I

    .line 22
    move-result p1

    .line 23
    const/4 p2, -0x1

    .line 24
    if-ne p1, p2, :cond_2

    .line 26
    if-eqz p3, :cond_1

    .line 28
    return p2

    .line 29
    :cond_1
    new-instance p1, Ljava/io/EOFException;

    .line 31
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 34
    throw p1

    .line 35
    :cond_2
    iget p2, p0, Landroidx/media3/extractor/text/u;->i:I

    .line 37
    add-int/2addr p2, p1

    .line 38
    iput p2, p0, Landroidx/media3/extractor/text/u;->i:I

    .line 40
    return p1
.end method

.method public e(Landroidx/media3/common/m0;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object v0, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 8
    invoke-static {v0}, Landroidx/media3/common/h1;->n(Ljava/lang/String;)I

    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x3

    .line 13
    if-ne v0, v1, :cond_0

    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 21
    iget-object v0, p0, Landroidx/media3/extractor/text/u;->l:Landroidx/media3/common/m0;

    .line 23
    invoke-virtual {p1, v0}, Landroidx/media3/common/m0;->equals(Ljava/lang/Object;)Z

    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_2

    .line 29
    iput-object p1, p0, Landroidx/media3/extractor/text/u;->l:Landroidx/media3/common/m0;

    .line 31
    iget-object v0, p0, Landroidx/media3/extractor/text/u;->e:Landroidx/media3/extractor/text/q$a;

    .line 33
    invoke-interface {v0, p1}, Landroidx/media3/extractor/text/q$a;->a(Landroidx/media3/common/m0;)Z

    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_1

    .line 39
    iget-object v0, p0, Landroidx/media3/extractor/text/u;->e:Landroidx/media3/extractor/text/q$a;

    .line 41
    invoke-interface {v0, p1}, Landroidx/media3/extractor/text/q$a;->c(Landroidx/media3/common/m0;)Landroidx/media3/extractor/text/q;

    .line 44
    move-result-object v0

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    const/4 v0, 0x0

    .line 47
    :goto_1
    iput-object v0, p0, Landroidx/media3/extractor/text/u;->k:Landroidx/media3/extractor/text/q;

    .line 49
    :cond_2
    iget-object v0, p0, Landroidx/media3/extractor/text/u;->k:Landroidx/media3/extractor/text/q;

    .line 51
    if-nez v0, :cond_3

    .line 53
    iget-object v0, p0, Landroidx/media3/extractor/text/u;->d:Landroidx/media3/extractor/a1;

    .line 55
    invoke-interface {v0, p1}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 58
    return-void

    .line 59
    :cond_3
    iget-object v0, p0, Landroidx/media3/extractor/text/u;->d:Landroidx/media3/extractor/a1;

    .line 61
    invoke-virtual {p1}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 64
    move-result-object v1

    .line 65
    const-string v2, "application/x-media3-cues"

    .line 67
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 70
    iget-object v2, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 72
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->V(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 75
    const-wide v2, 0x7fffffffffffffffL

    .line 80
    invoke-virtual {v1, v2, v3}, Landroidx/media3/common/m0$b;->E0(J)Landroidx/media3/common/m0$b;

    .line 83
    iget-object v2, p0, Landroidx/media3/extractor/text/u;->e:Landroidx/media3/extractor/text/q$a;

    .line 85
    invoke-interface {v2, p1}, Landroidx/media3/extractor/text/q$a;->b(Landroidx/media3/common/m0;)I

    .line 88
    move-result p1

    .line 89
    invoke-virtual {v1, p1}, Landroidx/media3/common/m0$b;->Z(I)Landroidx/media3/common/m0$b;

    .line 92
    invoke-virtual {v1}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 95
    move-result-object p1

    .line 96
    invoke-interface {v0, p1}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 99
    return-void
.end method

.method public g(JIIILandroidx/media3/extractor/a1$a;)V
    .locals 8
    .param p6    # Landroidx/media3/extractor/a1$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/u;->k:Landroidx/media3/extractor/text/q;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/media3/extractor/text/u;->d:Landroidx/media3/extractor/a1;

    .line 7
    move-wide v2, p1

    .line 8
    move v4, p3

    .line 9
    move v5, p4

    .line 10
    move v6, p5

    .line 11
    move-object v7, p6

    .line 12
    invoke-interface/range {v1 .. v7}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 15
    return-void

    .line 16
    :cond_0
    move-wide v2, p1

    .line 17
    move v4, p3

    .line 18
    move v6, p5

    .line 19
    move-object v7, p6

    .line 20
    const/4 v1, 0x0

    .line 21
    if-nez v7, :cond_1

    .line 23
    const/4 p1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    move p1, v1

    .line 26
    :goto_0
    const-string p2, "DRM on subtitles is not supported"

    .line 28
    invoke-static {p1, p2}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 31
    iget p1, p0, Landroidx/media3/extractor/text/u;->i:I

    .line 33
    sub-int/2addr p1, v6

    .line 34
    sub-int p3, p1, p4

    .line 36
    :try_start_0
    iget-object p1, p0, Landroidx/media3/extractor/text/u;->k:Landroidx/media3/extractor/text/q;

    .line 38
    iget-object p2, p0, Landroidx/media3/extractor/text/u;->j:[B

    .line 40
    invoke-static {}, Landroidx/media3/extractor/text/q$b;->b()Landroidx/media3/extractor/text/q$b;

    .line 43
    move-result-object p5

    .line 44
    new-instance p6, Landroidx/media3/extractor/text/t;

    .line 46
    invoke-direct {p6, p0, v2, v3, v4}, Landroidx/media3/extractor/text/t;-><init>(Landroidx/media3/extractor/text/u;JI)V

    .line 49
    invoke-interface/range {p1 .. p6}, Landroidx/media3/extractor/text/q;->a([BIILandroidx/media3/extractor/text/q$b;Landroidx/media3/common/util/r;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    goto :goto_1

    .line 53
    :catch_0
    move-exception v0

    .line 54
    move-object p1, v0

    .line 55
    iget-boolean p2, p0, Landroidx/media3/extractor/text/u;->m:Z

    .line 57
    if-eqz p2, :cond_3

    .line 59
    const-string p2, "SubtitleTranscodingTO"

    .line 61
    const-string p5, "Parsing subtitles failed, ignoring sample."

    .line 63
    invoke-static {p2, p5, p1}, Landroidx/media3/common/util/c0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 66
    :goto_1
    add-int/2addr p3, p4

    .line 67
    iput p3, p0, Landroidx/media3/extractor/text/u;->h:I

    .line 69
    iget p1, p0, Landroidx/media3/extractor/text/u;->i:I

    .line 71
    if-ne p3, p1, :cond_2

    .line 73
    iput v1, p0, Landroidx/media3/extractor/text/u;->h:I

    .line 75
    iput v1, p0, Landroidx/media3/extractor/text/u;->i:I

    .line 77
    :cond_2
    return-void

    .line 78
    :cond_3
    throw p1
.end method

.method public k()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/u;->k:Landroidx/media3/extractor/text/q;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/media3/extractor/text/q;->reset()V

    .line 8
    :cond_0
    return-void
.end method

.method public l(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/extractor/text/u;->m:Z

    .line 3
    return-void
.end method
