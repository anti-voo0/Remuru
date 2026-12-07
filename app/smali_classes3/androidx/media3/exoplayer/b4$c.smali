.class final Landroidx/media3/exoplayer/b4$c;
.super Landroidx/media3/exoplayer/source/p1;
.source "MediaExtractorCompatInternal.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/b4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "c"
.end annotation


# instance fields
.field public final O:I

.field public P:J

.field private Q:I

.field private R:I

.field final synthetic S:Landroidx/media3/exoplayer/b4;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/b4;Landroidx/media3/exoplayer/upstream/b;I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x0,
            0x0
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/b4$c;->S:Landroidx/media3/exoplayer/b4;

    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p2, p1, p1}, Landroidx/media3/exoplayer/source/p1;-><init>(Landroidx/media3/exoplayer/upstream/b;Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/drm/q$a;)V

    .line 7
    iput p3, p0, Landroidx/media3/exoplayer/b4$c;->O:I

    .line 9
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    iput-wide p1, p0, Landroidx/media3/exoplayer/b4$c;->P:J

    .line 16
    const/4 p1, -0x1

    .line 17
    iput p1, p0, Landroidx/media3/exoplayer/b4$c;->Q:I

    .line 19
    iput p1, p0, Landroidx/media3/exoplayer/b4$c;->R:I

    .line 21
    return-void
.end method

.method private n0(JI)V
    .locals 3

    .prologue
    .line 1
    const/high16 v0, 0x40000000    # 2.0f

    .line 3
    and-int/2addr v0, p3

    .line 4
    const/4 v1, 0x0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, 0x2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v1

    .line 10
    :goto_0
    const/4 v2, 0x1

    .line 11
    and-int/2addr p3, v2

    .line 12
    if-eqz p3, :cond_1

    .line 14
    move v1, v2

    .line 15
    :cond_1
    or-int p3, v0, v1

    .line 17
    iget v0, p0, Landroidx/media3/exoplayer/b4$c;->R:I

    .line 19
    const/4 v1, -0x1

    .line 20
    if-eq v0, v1, :cond_2

    .line 22
    iget-object v0, p0, Landroidx/media3/exoplayer/b4$c;->S:Landroidx/media3/exoplayer/b4;

    .line 24
    invoke-static {v0}, Landroidx/media3/exoplayer/b4;->g(Landroidx/media3/exoplayer/b4;)Landroidx/media3/exoplayer/b4$e;

    .line 27
    move-result-object v0

    .line 28
    iget v1, p0, Landroidx/media3/exoplayer/b4$c;->R:I

    .line 30
    invoke-virtual {v0, p1, p2, p3, v1}, Landroidx/media3/exoplayer/b4$e;->a(JII)V

    .line 33
    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/b4$c;->S:Landroidx/media3/exoplayer/b4;

    .line 35
    invoke-static {v0}, Landroidx/media3/exoplayer/b4;->g(Landroidx/media3/exoplayer/b4;)Landroidx/media3/exoplayer/b4$e;

    .line 38
    move-result-object v0

    .line 39
    iget v1, p0, Landroidx/media3/exoplayer/b4$c;->Q:I

    .line 41
    invoke-virtual {v0, p1, p2, p3, v1}, Landroidx/media3/exoplayer/b4$e;->a(JII)V

    .line 44
    return-void
.end method


# virtual methods
.method public B(Landroidx/media3/common/m0;)Landroidx/media3/common/m0;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/p1;->K()Landroidx/media3/common/m0;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/b4$c;->S:Landroidx/media3/exoplayer/b4;

    .line 9
    invoke-static {v0, p0, p1}, Landroidx/media3/exoplayer/b4;->f(Landroidx/media3/exoplayer/b4;Landroidx/media3/exoplayer/b4$c;Landroidx/media3/common/m0;)V

    .line 12
    :cond_0
    invoke-super {p0, p1}, Landroidx/media3/exoplayer/source/p1;->B(Landroidx/media3/common/m0;)Landroidx/media3/common/m0;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public c(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/b4$c;->P:J

    .line 3
    return-void
.end method

.method public g(JIIILandroidx/media3/extractor/a1$a;)V
    .locals 9
    .param p6    # Landroidx/media3/extractor/a1$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const v0, -0x20000001

    .line 4
    and-int v4, p3, v0

    .line 6
    iget p3, p0, Landroidx/media3/exoplayer/b4$c;->Q:I

    .line 8
    const/4 v0, -0x1

    .line 9
    const/4 v8, 0x1

    .line 10
    if-eq p3, v0, :cond_0

    .line 12
    move p3, v8

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p3, 0x0

    .line 15
    :goto_0
    invoke-static {p3}, Lcom/google/common/base/j0;->g0(Z)V

    .line 18
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/p1;->L()I

    .line 21
    move-result p3

    .line 22
    move-object v1, p0

    .line 23
    move-wide v2, p1

    .line 24
    move v5, p4

    .line 25
    move v6, p5

    .line 26
    move-object v7, p6

    .line 27
    invoke-super/range {v1 .. v7}, Landroidx/media3/exoplayer/source/p1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 30
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/p1;->L()I

    .line 33
    move-result p1

    .line 34
    add-int/2addr p3, v8

    .line 35
    if-ne p1, p3, :cond_1

    .line 37
    invoke-direct {p0, v2, v3, v4}, Landroidx/media3/exoplayer/b4$c;->n0(JI)V

    .line 40
    :cond_1
    return-void
.end method

.method public o0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/b4$c;->R:I

    .line 3
    return-void
.end method

.method public p0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/b4$c;->Q:I

    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/b4$c;->O:I

    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Landroidx/media3/exoplayer/b4$c;->Q:I

    .line 9
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object v1

    .line 13
    iget v2, p0, Landroidx/media3/exoplayer/b4$c;->R:I

    .line 15
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    move-result-object v2

    .line 19
    filled-new-array {v0, v1, v2}, [Ljava/lang/Object;

    .line 22
    move-result-object v0

    .line 23
    const-string v1, "trackId: %s, mainTrackIndex: %s, compatibilityTrackIndex: %s"

    .line 25
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method
