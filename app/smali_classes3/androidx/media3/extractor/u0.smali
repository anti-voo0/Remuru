.class public final Landroidx/media3/extractor/u0;
.super Ljava/lang/Object;
.source "SingleSampleExtractor.java"

# interfaces
.implements Landroidx/media3/extractor/s;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field private static final k:I = 0x1

.field private static final l:I = 0x2

.field public static final m:I = 0x400

.field private static final n:I = 0x400


# instance fields
.field private final d:I

.field private final e:I

.field private final f:Ljava/lang/String;

.field private g:I

.field private h:I

.field private i:Landroidx/media3/extractor/u;

.field private j:Landroidx/media3/extractor/a1;


# direct methods
.method public constructor <init>(IILjava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/media3/extractor/u0;->d:I

    .line 6
    iput p2, p0, Landroidx/media3/extractor/u0;->e:I

    .line 8
    iput-object p3, p0, Landroidx/media3/extractor/u0;->f:Ljava/lang/String;

    .line 10
    return-void
.end method

.method private g(Ljava/lang/String;)V
    .locals 3
    .annotation runtime Lxc/m;
        value = {
            "this.extractorOutput"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/u0;->i:Landroidx/media3/extractor/u;

    .line 3
    const/16 v1, 0x400

    .line 5
    const/4 v2, 0x4

    .line 6
    invoke-interface {v0, v1, v2}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Landroidx/media3/extractor/u0;->j:Landroidx/media3/extractor/a1;

    .line 12
    new-instance v1, Landroidx/media3/common/m0$b;

    .line 14
    invoke-direct {v1}, Landroidx/media3/common/m0$b;-><init>()V

    .line 17
    invoke-virtual {v1, p1}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 20
    invoke-virtual {v1, p1}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 23
    invoke-virtual {v1}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 26
    move-result-object p1

    .line 27
    invoke-interface {v0, p1}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 30
    iget-object p1, p0, Landroidx/media3/extractor/u0;->i:Landroidx/media3/extractor/u;

    .line 32
    invoke-interface {p1}, Landroidx/media3/extractor/u;->o()V

    .line 35
    iget-object p1, p0, Landroidx/media3/extractor/u0;->i:Landroidx/media3/extractor/u;

    .line 37
    new-instance v0, Landroidx/media3/extractor/v0;

    .line 39
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 44
    invoke-direct {v0, v1, v2}, Landroidx/media3/extractor/v0;-><init>(J)V

    .line 47
    invoke-interface {p1, v0}, Landroidx/media3/extractor/u;->t(Landroidx/media3/extractor/s0;)V

    .line 50
    const/4 p1, 0x1

    .line 51
    iput p1, p0, Landroidx/media3/extractor/u0;->h:I

    .line 53
    return-void
.end method

.method private h(Landroidx/media3/extractor/t;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/u0;->j:Landroidx/media3/extractor/a1;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    const/16 v1, 0x400

    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-interface {v0, p1, v1, v2}, Landroidx/media3/extractor/a1;->f(Landroidx/media3/common/b0;IZ)I

    .line 12
    move-result p1

    .line 13
    const/4 v0, -0x1

    .line 14
    if-ne p1, v0, :cond_0

    .line 16
    const/4 p1, 0x2

    .line 17
    iput p1, p0, Landroidx/media3/extractor/u0;->h:I

    .line 19
    iget-object v0, p0, Landroidx/media3/extractor/u0;->j:Landroidx/media3/extractor/a1;

    .line 21
    iget v4, p0, Landroidx/media3/extractor/u0;->g:I

    .line 23
    const-wide/16 v1, 0x0

    .line 25
    const/4 v3, 0x1

    .line 26
    const/4 v5, 0x0

    .line 27
    const/4 v6, 0x0

    .line 28
    invoke-interface/range {v0 .. v6}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 31
    const/4 p1, 0x0

    .line 32
    iput p1, p0, Landroidx/media3/extractor/u0;->g:I

    .line 34
    return-void

    .line 35
    :cond_0
    iget v0, p0, Landroidx/media3/extractor/u0;->g:I

    .line 37
    add-int/2addr v0, p1

    .line 38
    iput v0, p0, Landroidx/media3/extractor/u0;->g:I

    .line 40
    return-void
.end method


# virtual methods
.method public a(JJ)V
    .locals 0

    .prologue
    .line 1
    const-wide/16 p3, 0x0

    .line 3
    cmp-long p1, p1, p3

    .line 5
    const/4 p2, 0x1

    .line 6
    if-eqz p1, :cond_1

    .line 8
    iget p1, p0, Landroidx/media3/extractor/u0;->h:I

    .line 10
    if-ne p1, p2, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    return-void

    .line 14
    :cond_1
    :goto_0
    iput p2, p0, Landroidx/media3/extractor/u0;->h:I

    .line 16
    const/4 p1, 0x0

    .line 17
    iput p1, p0, Landroidx/media3/extractor/u0;->g:I

    .line 19
    return-void
.end method

.method public d(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget p2, p0, Landroidx/media3/extractor/u0;->h:I

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p2, v0, :cond_1

    .line 6
    const/4 p1, 0x2

    .line 7
    if-ne p2, p1, :cond_0

    .line 9
    const/4 p1, -0x1

    .line 10
    return p1

    .line 11
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 13
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 16
    throw p1

    .line 17
    :cond_1
    invoke-direct {p0, p1}, Landroidx/media3/extractor/u0;->h(Landroidx/media3/extractor/t;)V

    .line 20
    const/4 p1, 0x0

    .line 21
    return p1
.end method

.method public e(Landroidx/media3/extractor/t;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/u0;->d:I

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, -0x1

    .line 6
    if-eq v0, v3, :cond_0

    .line 8
    iget v0, p0, Landroidx/media3/extractor/u0;->e:I

    .line 10
    if-eq v0, v3, :cond_0

    .line 12
    move v0, v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v0, v2

    .line 15
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 18
    new-instance v0, Landroidx/media3/common/util/s0;

    .line 20
    iget v3, p0, Landroidx/media3/extractor/u0;->e:I

    .line 22
    invoke-direct {v0, v3}, Landroidx/media3/common/util/s0;-><init>(I)V

    .line 25
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 28
    move-result-object v3

    .line 29
    iget v4, p0, Landroidx/media3/extractor/u0;->e:I

    .line 31
    invoke-interface {p1, v3, v2, v4}, Landroidx/media3/extractor/t;->j([BII)V

    .line 34
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->c0()I

    .line 37
    move-result p1

    .line 38
    iget v0, p0, Landroidx/media3/extractor/u0;->d:I

    .line 40
    if-ne p1, v0, :cond_1

    .line 42
    return v1

    .line 43
    :cond_1
    return v2
.end method

.method public f(Landroidx/media3/extractor/u;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/extractor/u0;->i:Landroidx/media3/extractor/u;

    .line 3
    iget-object p1, p0, Landroidx/media3/extractor/u0;->f:Ljava/lang/String;

    .line 5
    invoke-direct {p0, p1}, Landroidx/media3/extractor/u0;->g(Ljava/lang/String;)V

    .line 8
    return-void
.end method

.method public release()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
