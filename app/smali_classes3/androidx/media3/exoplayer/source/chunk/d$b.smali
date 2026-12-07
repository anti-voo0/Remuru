.class final Landroidx/media3/exoplayer/source/chunk/d$b;
.super Ljava/lang/Object;
.source "BundledChunkExtractor.java"

# interfaces
.implements Landroidx/media3/extractor/a1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/chunk/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field private final d:I

.field private final e:I

.field private final f:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final g:Landroidx/media3/extractor/o;

.field private final h:Landroidx/media3/exoplayer/source/chunk/d$d;

.field public i:Landroidx/media3/common/m0;

.field private j:Landroidx/media3/extractor/a1;

.field private k:J


# direct methods
.method private constructor <init>(IILandroidx/media3/common/m0;Landroidx/media3/exoplayer/source/chunk/d$d;)V
    .locals 0
    .param p3    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Landroidx/media3/exoplayer/source/chunk/d$b;->d:I

    .line 4
    iput p2, p0, Landroidx/media3/exoplayer/source/chunk/d$b;->e:I

    .line 5
    iput-object p3, p0, Landroidx/media3/exoplayer/source/chunk/d$b;->f:Landroidx/media3/common/m0;

    .line 6
    new-instance p1, Landroidx/media3/extractor/o;

    invoke-direct {p1}, Landroidx/media3/extractor/o;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/chunk/d$b;->g:Landroidx/media3/extractor/o;

    .line 7
    iput-object p4, p0, Landroidx/media3/exoplayer/source/chunk/d$b;->h:Landroidx/media3/exoplayer/source/chunk/d$d;

    return-void
.end method

.method synthetic constructor <init>(IILandroidx/media3/common/m0;Landroidx/media3/exoplayer/source/chunk/d$d;Landroidx/media3/exoplayer/source/chunk/d$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/source/chunk/d$b;-><init>(IILandroidx/media3/common/m0;Landroidx/media3/exoplayer/source/chunk/d$d;)V

    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/common/util/s0;II)V
    .locals 0

    .prologue
    .line 1
    iget-object p3, p0, Landroidx/media3/exoplayer/source/chunk/d$b;->j:Landroidx/media3/extractor/a1;

    .line 3
    invoke-static {p3}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    check-cast p3, Landroidx/media3/extractor/a1;

    .line 8
    invoke-interface {p3, p1, p2}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 11
    return-void
.end method

.method public d(Landroidx/media3/common/b0;IZI)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p4, p0, Landroidx/media3/exoplayer/source/chunk/d$b;->j:Landroidx/media3/extractor/a1;

    .line 3
    invoke-static {p4}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    check-cast p4, Landroidx/media3/extractor/a1;

    .line 8
    invoke-interface {p4, p1, p2, p3}, Landroidx/media3/extractor/a1;->f(Landroidx/media3/common/b0;IZ)I

    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public e(Landroidx/media3/common/m0;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/d$b;->h:Landroidx/media3/exoplayer/source/chunk/d$d;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/d$b;->f:Landroidx/media3/common/m0;

    .line 5
    invoke-interface {v0, p1, v1}, Landroidx/media3/exoplayer/source/chunk/d$d;->a(Landroidx/media3/common/m0;Landroidx/media3/common/m0;)Landroidx/media3/common/m0;

    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Landroidx/media3/exoplayer/source/chunk/d$b;->i:Landroidx/media3/common/m0;

    .line 11
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/d$b;->j:Landroidx/media3/extractor/a1;

    .line 13
    invoke-static {p1}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    check-cast p1, Landroidx/media3/extractor/a1;

    .line 18
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/d$b;->i:Landroidx/media3/common/m0;

    .line 20
    invoke-interface {p1, v0}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 23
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
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/chunk/d$b;->k:J

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v2, v0, v2

    .line 10
    if-eqz v2, :cond_0

    .line 12
    cmp-long v0, p1, v0

    .line 14
    if-ltz v0, :cond_0

    .line 16
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/d$b;->g:Landroidx/media3/extractor/o;

    .line 18
    iput-object v0, p0, Landroidx/media3/exoplayer/source/chunk/d$b;->j:Landroidx/media3/extractor/a1;

    .line 20
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/d$b;->j:Landroidx/media3/extractor/a1;

    .line 22
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    move-object v1, v0

    .line 26
    check-cast v1, Landroidx/media3/extractor/a1;

    .line 28
    move-wide v2, p1

    .line 29
    move v4, p3

    .line 30
    move v5, p4

    .line 31
    move v6, p5

    .line 32
    move-object v7, p6

    .line 33
    invoke-interface/range {v1 .. v7}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 36
    return-void
.end method

.method public h(Landroidx/media3/exoplayer/source/chunk/g$b;J)V
    .locals 0
    .param p1    # Landroidx/media3/exoplayer/source/chunk/g$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/d$b;->g:Landroidx/media3/extractor/o;

    .line 5
    iput-object p1, p0, Landroidx/media3/exoplayer/source/chunk/d$b;->j:Landroidx/media3/extractor/a1;

    .line 7
    return-void

    .line 8
    :cond_0
    iput-wide p2, p0, Landroidx/media3/exoplayer/source/chunk/d$b;->k:J

    .line 10
    iget p2, p0, Landroidx/media3/exoplayer/source/chunk/d$b;->d:I

    .line 12
    iget p3, p0, Landroidx/media3/exoplayer/source/chunk/d$b;->e:I

    .line 14
    invoke-interface {p1, p2, p3}, Landroidx/media3/exoplayer/source/chunk/g$b;->b(II)Landroidx/media3/extractor/a1;

    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Landroidx/media3/exoplayer/source/chunk/d$b;->j:Landroidx/media3/extractor/a1;

    .line 20
    iget-object p2, p0, Landroidx/media3/exoplayer/source/chunk/d$b;->i:Landroidx/media3/common/m0;

    .line 22
    if-eqz p2, :cond_1

    .line 24
    invoke-interface {p1, p2}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 27
    :cond_1
    return-void
.end method
