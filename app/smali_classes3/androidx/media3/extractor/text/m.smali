.class public Landroidx/media3/extractor/text/m;
.super Ljava/lang/Object;
.source "SubtitleExtractor.java"

# interfaces
.implements Landroidx/media3/extractor/s;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/text/m$b;
    }
.end annotation


# static fields
.field public static final o:I = 0x0

.field private static final p:I = 0x0

.field private static final q:I = 0x1

.field private static final r:I = 0x2

.field private static final s:I = 0x3

.field private static final t:I = 0x4

.field private static final u:I = 0x5

.field private static final v:I = 0x400


# instance fields
.field private final d:Landroidx/media3/extractor/text/q;

.field private final e:Landroidx/media3/extractor/text/c;

.field private final f:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/extractor/text/m$b;",
            ">;"
        }
    .end annotation
.end field

.field private final h:Landroidx/media3/common/util/s0;

.field private i:[B

.field private j:Landroidx/media3/extractor/a1;

.field private k:I

.field private l:I

.field private m:[J

.field private n:J


# direct methods
.method public constructor <init>(Landroidx/media3/extractor/text/q;Landroidx/media3/common/m0;)V
    .locals 2
    .param p2    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/text/m;->d:Landroidx/media3/extractor/text/q;

    .line 6
    new-instance v0, Landroidx/media3/extractor/text/c;

    .line 8
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    iput-object v0, p0, Landroidx/media3/extractor/text/m;->e:Landroidx/media3/extractor/text/c;

    .line 13
    sget-object v0, Landroidx/media3/common/util/r1;->f:[B

    .line 15
    iput-object v0, p0, Landroidx/media3/extractor/text/m;->i:[B

    .line 17
    new-instance v0, Landroidx/media3/common/util/s0;

    .line 19
    invoke-direct {v0}, Landroidx/media3/common/util/s0;-><init>()V

    .line 22
    iput-object v0, p0, Landroidx/media3/extractor/text/m;->h:Landroidx/media3/common/util/s0;

    .line 24
    if-eqz p2, :cond_0

    .line 26
    invoke-virtual {p2}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 29
    move-result-object v0

    .line 30
    const-string v1, "application/x-media3-cues"

    .line 32
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 35
    iget-object p2, p2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 37
    invoke-virtual {v0, p2}, Landroidx/media3/common/m0$b;->V(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 40
    invoke-interface {p1}, Landroidx/media3/extractor/text/q;->b()I

    .line 43
    move-result p1

    .line 44
    invoke-virtual {v0, p1}, Landroidx/media3/common/m0$b;->Z(I)Landroidx/media3/common/m0$b;

    .line 47
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 50
    move-result-object p1

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const/4 p1, 0x0

    .line 53
    :goto_0
    iput-object p1, p0, Landroidx/media3/extractor/text/m;->f:Landroidx/media3/common/m0;

    .line 55
    new-instance p1, Ljava/util/ArrayList;

    .line 57
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 60
    iput-object p1, p0, Landroidx/media3/extractor/text/m;->g:Ljava/util/List;

    .line 62
    const/4 p1, 0x0

    .line 63
    iput p1, p0, Landroidx/media3/extractor/text/m;->l:I

    .line 65
    sget-object p1, Landroidx/media3/common/util/r1;->g:[J

    .line 67
    iput-object p1, p0, Landroidx/media3/extractor/text/m;->m:[J

    .line 69
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 74
    iput-wide p1, p0, Landroidx/media3/extractor/text/m;->n:J

    .line 76
    return-void
.end method

.method public static synthetic g(Landroidx/media3/extractor/text/m;Landroidx/media3/extractor/text/d;)V
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance v0, Landroidx/media3/extractor/text/m$b;

    .line 6
    iget-wide v1, p1, Landroidx/media3/extractor/text/d;->b:J

    .line 8
    iget-object v3, p0, Landroidx/media3/extractor/text/m;->e:Landroidx/media3/extractor/text/c;

    .line 10
    iget-object v4, p1, Landroidx/media3/extractor/text/d;->a:Lcom/google/common/collect/k6;

    .line 12
    iget-wide v5, p1, Landroidx/media3/extractor/text/d;->c:J

    .line 14
    invoke-virtual {v3, v4, v5, v6}, Landroidx/media3/extractor/text/c;->a(Ljava/util/List;J)[B

    .line 17
    move-result-object v3

    .line 18
    const/4 v4, 0x0

    .line 19
    invoke-direct {v0, v1, v2, v3, v4}, Landroidx/media3/extractor/text/m$b;-><init>(J[BLandroidx/media3/extractor/text/m$a;)V

    .line 22
    iget-object v1, p0, Landroidx/media3/extractor/text/m;->g:Ljava/util/List;

    .line 24
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 27
    iget-wide v1, p0, Landroidx/media3/extractor/text/m;->n:J

    .line 29
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 34
    cmp-long v3, v1, v3

    .line 36
    if-eqz v3, :cond_1

    .line 38
    iget-wide v3, p1, Landroidx/media3/extractor/text/d;->d:J

    .line 40
    cmp-long p1, v3, v1

    .line 42
    if-ltz p1, :cond_0

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    return-void

    .line 46
    :cond_1
    :goto_0
    invoke-direct {p0, v0}, Landroidx/media3/extractor/text/m;->l(Landroidx/media3/extractor/text/m$b;)V

    .line 49
    return-void
.end method

.method private h()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-wide v0, p0, Landroidx/media3/extractor/text/m;->n:J

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v2, v0, v2

    .line 10
    if-eqz v2, :cond_0

    .line 12
    invoke-static {v0, v1}, Landroidx/media3/extractor/text/q$b;->c(J)Landroidx/media3/extractor/text/q$b;

    .line 15
    move-result-object v0

    .line 16
    :goto_0
    move-object v5, v0

    .line 17
    goto :goto_1

    .line 18
    :catch_0
    move-exception v0

    .line 19
    goto :goto_3

    .line 20
    :cond_0
    invoke-static {}, Landroidx/media3/extractor/text/q$b;->b()Landroidx/media3/extractor/text/q$b;

    .line 23
    move-result-object v0

    .line 24
    goto :goto_0

    .line 25
    :goto_1
    iget-object v1, p0, Landroidx/media3/extractor/text/m;->d:Landroidx/media3/extractor/text/q;

    .line 27
    iget-object v2, p0, Landroidx/media3/extractor/text/m;->i:[B

    .line 29
    iget v4, p0, Landroidx/media3/extractor/text/m;->k:I

    .line 31
    new-instance v6, Landroidx/media3/extractor/text/l;

    .line 33
    invoke-direct {v6, p0}, Landroidx/media3/extractor/text/l;-><init>(Landroidx/media3/extractor/text/m;)V

    .line 36
    const/4 v3, 0x0

    .line 37
    invoke-interface/range {v1 .. v6}, Landroidx/media3/extractor/text/q;->a([BIILandroidx/media3/extractor/text/q$b;Landroidx/media3/common/util/r;)V

    .line 40
    iget-object v0, p0, Landroidx/media3/extractor/text/m;->g:Ljava/util/List;

    .line 42
    invoke-static {v0}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 45
    iget-object v0, p0, Landroidx/media3/extractor/text/m;->g:Ljava/util/List;

    .line 47
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 50
    move-result v0

    .line 51
    new-array v0, v0, [J

    .line 53
    iput-object v0, p0, Landroidx/media3/extractor/text/m;->m:[J

    .line 55
    const/4 v0, 0x0

    .line 56
    :goto_2
    iget-object v1, p0, Landroidx/media3/extractor/text/m;->g:Ljava/util/List;

    .line 58
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 61
    move-result v1

    .line 62
    if-ge v0, v1, :cond_1

    .line 64
    iget-object v1, p0, Landroidx/media3/extractor/text/m;->m:[J

    .line 66
    iget-object v2, p0, Landroidx/media3/extractor/text/m;->g:Ljava/util/List;

    .line 68
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 71
    move-result-object v2

    .line 72
    check-cast v2, Landroidx/media3/extractor/text/m$b;

    .line 74
    invoke-static {v2}, Landroidx/media3/extractor/text/m$b;->a(Landroidx/media3/extractor/text/m$b;)J

    .line 77
    move-result-wide v2

    .line 78
    aput-wide v2, v1, v0

    .line 80
    add-int/lit8 v0, v0, 0x1

    .line 82
    goto :goto_2

    .line 83
    :cond_1
    sget-object v0, Landroidx/media3/common/util/r1;->f:[B

    .line 85
    iput-object v0, p0, Landroidx/media3/extractor/text/m;->i:[B
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 87
    return-void

    .line 88
    :goto_3
    const-string v1, "SubtitleParser failed."

    .line 90
    invoke-static {v1, v0}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 93
    move-result-object v0

    .line 94
    throw v0
.end method

.method private i(Landroidx/media3/extractor/t;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/m;->i:[B

    .line 3
    array-length v1, v0

    .line 4
    iget v2, p0, Landroidx/media3/extractor/text/m;->k:I

    .line 6
    if-ne v1, v2, :cond_0

    .line 8
    array-length v1, v0

    .line 9
    add-int/lit16 v1, v1, 0x400

    .line 11
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Landroidx/media3/extractor/text/m;->i:[B

    .line 17
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/text/m;->i:[B

    .line 19
    iget v1, p0, Landroidx/media3/extractor/text/m;->k:I

    .line 21
    array-length v2, v0

    .line 22
    sub-int/2addr v2, v1

    .line 23
    invoke-interface {p1, v0, v1, v2}, Landroidx/media3/extractor/t;->read([BII)I

    .line 26
    move-result v0

    .line 27
    const/4 v1, -0x1

    .line 28
    if-eq v0, v1, :cond_1

    .line 30
    iget v2, p0, Landroidx/media3/extractor/text/m;->k:I

    .line 32
    add-int/2addr v2, v0

    .line 33
    iput v2, p0, Landroidx/media3/extractor/text/m;->k:I

    .line 35
    :cond_1
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getLength()J

    .line 38
    move-result-wide v2

    .line 39
    const-wide/16 v4, -0x1

    .line 41
    cmp-long p1, v2, v4

    .line 43
    if-eqz p1, :cond_2

    .line 45
    iget p1, p0, Landroidx/media3/extractor/text/m;->k:I

    .line 47
    int-to-long v4, p1

    .line 48
    cmp-long p1, v4, v2

    .line 50
    if-eqz p1, :cond_3

    .line 52
    :cond_2
    if-ne v0, v1, :cond_4

    .line 54
    :cond_3
    const/4 p1, 0x1

    .line 55
    return p1

    .line 56
    :cond_4
    const/4 p1, 0x0

    .line 57
    return p1
.end method

.method private j(Landroidx/media3/extractor/t;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getLength()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, -0x1

    .line 7
    cmp-long v0, v0, v2

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getLength()J

    .line 14
    move-result-wide v0

    .line 15
    invoke-static {v0, v1}, Lcom/google/common/primitives/l;->e(J)I

    .line 18
    move-result v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/16 v0, 0x400

    .line 22
    :goto_0
    invoke-interface {p1, v0}, Landroidx/media3/extractor/t;->c(I)I

    .line 25
    move-result p1

    .line 26
    const/4 v0, -0x1

    .line 27
    if-ne p1, v0, :cond_1

    .line 29
    const/4 p1, 0x1

    .line 30
    return p1

    .line 31
    :cond_1
    const/4 p1, 0x0

    .line 32
    return p1
.end method

.method private k()V
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/text/m;->n:J

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v2, v0, v2

    .line 10
    if-nez v2, :cond_0

    .line 12
    const/4 v0, 0x0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v2, p0, Landroidx/media3/extractor/text/m;->m:[J

    .line 16
    const/4 v3, 0x1

    .line 17
    invoke-static {v2, v0, v1, v3, v3}, Landroidx/media3/common/util/r1;->n([JJZZ)I

    .line 20
    move-result v0

    .line 21
    :goto_0
    iget-object v1, p0, Landroidx/media3/extractor/text/m;->g:Ljava/util/List;

    .line 23
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 26
    move-result v1

    .line 27
    if-ge v0, v1, :cond_1

    .line 29
    iget-object v1, p0, Landroidx/media3/extractor/text/m;->g:Ljava/util/List;

    .line 31
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Landroidx/media3/extractor/text/m$b;

    .line 37
    invoke-direct {p0, v1}, Landroidx/media3/extractor/text/m;->l(Landroidx/media3/extractor/text/m$b;)V

    .line 40
    add-int/lit8 v0, v0, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    return-void
.end method

.method private l(Landroidx/media3/extractor/text/m$b;)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/m;->j:Landroidx/media3/extractor/a1;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {p1}, Landroidx/media3/extractor/text/m$b;->b(Landroidx/media3/extractor/text/m$b;)[B

    .line 9
    move-result-object v0

    .line 10
    array-length v5, v0

    .line 11
    iget-object v0, p0, Landroidx/media3/extractor/text/m;->h:Landroidx/media3/common/util/s0;

    .line 13
    invoke-static {p1}, Landroidx/media3/extractor/text/m$b;->b(Landroidx/media3/extractor/text/m$b;)[B

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    array-length v2, v1

    .line 21
    invoke-virtual {v0, v1, v2}, Landroidx/media3/common/util/s0;->h0([BI)V

    .line 24
    iget-object v0, p0, Landroidx/media3/extractor/text/m;->j:Landroidx/media3/extractor/a1;

    .line 26
    iget-object v1, p0, Landroidx/media3/extractor/text/m;->h:Landroidx/media3/common/util/s0;

    .line 28
    invoke-interface {v0, v1, v5}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 31
    iget-object v1, p0, Landroidx/media3/extractor/text/m;->j:Landroidx/media3/extractor/a1;

    .line 33
    invoke-static {p1}, Landroidx/media3/extractor/text/m$b;->a(Landroidx/media3/extractor/text/m$b;)J

    .line 36
    move-result-wide v2

    .line 37
    const/4 v6, 0x0

    .line 38
    const/4 v7, 0x0

    .line 39
    const/4 v4, 0x1

    .line 40
    invoke-interface/range {v1 .. v7}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 43
    return-void
.end method


# virtual methods
.method public a(JJ)V
    .locals 1

    .prologue
    .line 1
    iget p1, p0, Landroidx/media3/extractor/text/m;->l:I

    .line 3
    const/4 p2, 0x1

    .line 4
    if-eqz p1, :cond_0

    .line 6
    const/4 v0, 0x5

    .line 7
    if-eq p1, v0, :cond_0

    .line 9
    move p1, p2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    :goto_0
    invoke-static {p1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 15
    iput-wide p3, p0, Landroidx/media3/extractor/text/m;->n:J

    .line 17
    iget p1, p0, Landroidx/media3/extractor/text/m;->l:I

    .line 19
    const/4 p3, 0x2

    .line 20
    if-ne p1, p3, :cond_1

    .line 22
    iput p2, p0, Landroidx/media3/extractor/text/m;->l:I

    .line 24
    :cond_1
    iget p1, p0, Landroidx/media3/extractor/text/m;->l:I

    .line 26
    const/4 p2, 0x4

    .line 27
    if-ne p1, p2, :cond_2

    .line 29
    const/4 p1, 0x3

    .line 30
    iput p1, p0, Landroidx/media3/extractor/text/m;->l:I

    .line 32
    :cond_2
    return-void
.end method

.method public d(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget p2, p0, Landroidx/media3/extractor/text/m;->l:I

    .line 3
    const/4 v0, 0x1

    .line 4
    const/4 v1, 0x0

    .line 5
    if-eqz p2, :cond_0

    .line 7
    const/4 v2, 0x5

    .line 8
    if-eq p2, v2, :cond_0

    .line 10
    move p2, v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move p2, v1

    .line 13
    :goto_0
    invoke-static {p2}, Lcom/google/common/base/j0;->g0(Z)V

    .line 16
    iget p2, p0, Landroidx/media3/extractor/text/m;->l:I

    .line 18
    const/4 v2, 0x2

    .line 19
    if-ne p2, v0, :cond_3

    .line 21
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getLength()J

    .line 24
    move-result-wide v3

    .line 25
    const-wide/16 v5, -0x1

    .line 27
    cmp-long p2, v3, v5

    .line 29
    if-eqz p2, :cond_1

    .line 31
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getLength()J

    .line 34
    move-result-wide v3

    .line 35
    invoke-static {v3, v4}, Lcom/google/common/primitives/l;->e(J)I

    .line 38
    move-result p2

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/16 p2, 0x400

    .line 42
    :goto_1
    iget-object v0, p0, Landroidx/media3/extractor/text/m;->i:[B

    .line 44
    array-length v0, v0

    .line 45
    if-le p2, v0, :cond_2

    .line 47
    new-array p2, p2, [B

    .line 49
    iput-object p2, p0, Landroidx/media3/extractor/text/m;->i:[B

    .line 51
    :cond_2
    iput v1, p0, Landroidx/media3/extractor/text/m;->k:I

    .line 53
    iput v2, p0, Landroidx/media3/extractor/text/m;->l:I

    .line 55
    :cond_3
    iget p2, p0, Landroidx/media3/extractor/text/m;->l:I

    .line 57
    const/4 v0, 0x4

    .line 58
    if-ne p2, v2, :cond_4

    .line 60
    invoke-direct {p0, p1}, Landroidx/media3/extractor/text/m;->i(Landroidx/media3/extractor/t;)Z

    .line 63
    move-result p2

    .line 64
    if-eqz p2, :cond_4

    .line 66
    invoke-direct {p0}, Landroidx/media3/extractor/text/m;->h()V

    .line 69
    iput v0, p0, Landroidx/media3/extractor/text/m;->l:I

    .line 71
    :cond_4
    iget p2, p0, Landroidx/media3/extractor/text/m;->l:I

    .line 73
    const/4 v2, 0x3

    .line 74
    if-ne p2, v2, :cond_5

    .line 76
    invoke-direct {p0, p1}, Landroidx/media3/extractor/text/m;->j(Landroidx/media3/extractor/t;)Z

    .line 79
    move-result p1

    .line 80
    if-eqz p1, :cond_5

    .line 82
    invoke-direct {p0}, Landroidx/media3/extractor/text/m;->k()V

    .line 85
    iput v0, p0, Landroidx/media3/extractor/text/m;->l:I

    .line 87
    :cond_5
    iget p1, p0, Landroidx/media3/extractor/text/m;->l:I

    .line 89
    if-ne p1, v0, :cond_6

    .line 91
    const/4 p1, -0x1

    .line 92
    return p1

    .line 93
    :cond_6
    return v1
.end method

.method public e(Landroidx/media3/extractor/t;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public f(Landroidx/media3/extractor/u;)V
    .locals 7

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/text/m;->l:I

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-nez v0, :cond_0

    .line 7
    move v0, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v1

    .line 10
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 13
    const/4 v0, 0x3

    .line 14
    invoke-interface {p1, v1, v0}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Landroidx/media3/extractor/text/m;->j:Landroidx/media3/extractor/a1;

    .line 20
    iget-object v3, p0, Landroidx/media3/extractor/text/m;->f:Landroidx/media3/common/m0;

    .line 22
    if-eqz v3, :cond_1

    .line 24
    invoke-interface {v0, v3}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 27
    invoke-interface {p1}, Landroidx/media3/extractor/u;->o()V

    .line 30
    new-instance v0, Landroidx/media3/extractor/n0;

    .line 32
    const-wide/16 v3, 0x0

    .line 34
    new-array v5, v2, [J

    .line 36
    aput-wide v3, v5, v1

    .line 38
    new-array v6, v2, [J

    .line 40
    aput-wide v3, v6, v1

    .line 42
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 47
    invoke-direct {v0, v5, v6, v3, v4}, Landroidx/media3/extractor/n0;-><init>([J[JJ)V

    .line 50
    invoke-interface {p1, v0}, Landroidx/media3/extractor/u;->t(Landroidx/media3/extractor/s0;)V

    .line 53
    :cond_1
    iput v2, p0, Landroidx/media3/extractor/text/m;->l:I

    .line 55
    return-void
.end method

.method public release()V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/text/m;->l:I

    .line 3
    const/4 v1, 0x5

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    return-void

    .line 7
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/text/m;->d:Landroidx/media3/extractor/text/q;

    .line 9
    invoke-interface {v0}, Landroidx/media3/extractor/text/q;->reset()V

    .line 12
    iput v1, p0, Landroidx/media3/extractor/text/m;->l:I

    .line 14
    return-void
.end method
