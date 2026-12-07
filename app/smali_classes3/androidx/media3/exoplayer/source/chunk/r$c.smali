.class Landroidx/media3/exoplayer/source/chunk/r$c;
.super Ljava/lang/Object;
.source "MediaParserChunkExtractor.java"

# interfaces
.implements Landroidx/media3/extractor/u;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/chunk/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "c"
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/exoplayer/source/chunk/r;


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/source/chunk/r;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/chunk/r$c;->a:Landroidx/media3/exoplayer/source/chunk/r;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/source/chunk/r;Landroidx/media3/exoplayer/source/chunk/r$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/chunk/r$c;-><init>(Landroidx/media3/exoplayer/source/chunk/r;)V

    return-void
.end method


# virtual methods
.method public b(II)Landroidx/media3/extractor/a1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/r$c;->a:Landroidx/media3/exoplayer/source/chunk/r;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/source/chunk/r;->b(Landroidx/media3/exoplayer/source/chunk/r;)Landroidx/media3/exoplayer/source/chunk/g$b;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/r$c;->a:Landroidx/media3/exoplayer/source/chunk/r;

    .line 11
    invoke-static {v0}, Landroidx/media3/exoplayer/source/chunk/r;->b(Landroidx/media3/exoplayer/source/chunk/r;)Landroidx/media3/exoplayer/source/chunk/g$b;

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/source/chunk/g$b;->b(II)Landroidx/media3/extractor/a1;

    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/r$c;->a:Landroidx/media3/exoplayer/source/chunk/r;

    .line 22
    invoke-static {p1}, Landroidx/media3/exoplayer/source/chunk/r;->f(Landroidx/media3/exoplayer/source/chunk/r;)Landroidx/media3/extractor/o;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public o()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/r$c;->a:Landroidx/media3/exoplayer/source/chunk/r;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/source/chunk/r;->h(Landroidx/media3/exoplayer/source/chunk/r;)Landroidx/media3/exoplayer/source/mediaparser/o;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Landroidx/media3/exoplayer/source/mediaparser/o;->h()[Landroidx/media3/common/m0;

    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/source/chunk/r;->g(Landroidx/media3/exoplayer/source/chunk/r;[Landroidx/media3/common/m0;)[Landroidx/media3/common/m0;

    .line 14
    return-void
.end method

.method public t(Landroidx/media3/extractor/s0;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
