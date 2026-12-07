.class public Landroidx/media3/exoplayer/source/chunk/r$b;
.super Ljava/lang/Object;
.source "MediaParserChunkExtractor.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/chunk/g$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/chunk/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field private a:Landroidx/media3/extractor/text/q$a;

.field private b:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/media3/extractor/text/g;

    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/media3/exoplayer/source/chunk/r$b;->a:Landroidx/media3/extractor/text/q$a;

    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Landroidx/media3/extractor/text/q$a;)Landroidx/media3/exoplayer/source/chunk/g$a;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/chunk/r$b;->g(Landroidx/media3/extractor/text/q$a;)Landroidx/media3/exoplayer/source/chunk/r$b;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic c(Z)Landroidx/media3/exoplayer/source/chunk/g$a;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/chunk/r$b;->f(Z)Landroidx/media3/exoplayer/source/chunk/r$b;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public d(Landroidx/media3/common/m0;)Landroidx/media3/common/m0;
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/r$b;->b:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/r$b;->a:Landroidx/media3/extractor/text/q$a;

    .line 7
    invoke-interface {v0, p1}, Landroidx/media3/extractor/text/q$a;->a(Landroidx/media3/common/m0;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 13
    invoke-virtual {p1}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 16
    move-result-object v0

    .line 17
    const-string v1, "application/x-media3-cues"

    .line 19
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 22
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/r$b;->a:Landroidx/media3/extractor/text/q$a;

    .line 24
    invoke-interface {v1, p1}, Landroidx/media3/extractor/text/q$a;->b(Landroidx/media3/common/m0;)I

    .line 27
    move-result v1

    .line 28
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->Z(I)Landroidx/media3/common/m0$b;

    .line 31
    new-instance v1, Ljava/lang/StringBuilder;

    .line 33
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    iget-object v2, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 38
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    iget-object v2, p1, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 43
    if-eqz v2, :cond_0

    .line 45
    new-instance v2, Ljava/lang/StringBuilder;

    .line 47
    const-string v3, " "

    .line 49
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 52
    iget-object p1, p1, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 54
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    move-result-object p1

    .line 61
    goto :goto_0

    .line 62
    :cond_0
    const-string p1, ""

    .line 64
    :goto_0
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {v0, p1}, Landroidx/media3/common/m0$b;->V(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 74
    const-wide v1, 0x7fffffffffffffffL

    .line 79
    invoke-virtual {v0, v1, v2}, Landroidx/media3/common/m0$b;->E0(J)Landroidx/media3/common/m0$b;

    .line 82
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 85
    move-result-object p1

    .line 86
    :cond_1
    return-object p1
.end method

.method public e(ILandroidx/media3/common/m0;ZLjava/util/List;Landroidx/media3/extractor/a1;Landroidx/media3/exoplayer/analytics/j4;)Landroidx/media3/exoplayer/source/chunk/g;
    .locals 0
    .param p5    # Landroidx/media3/extractor/a1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/media3/common/m0;",
            "Z",
            "Ljava/util/List<",
            "Landroidx/media3/common/m0;",
            ">;",
            "Landroidx/media3/extractor/a1;",
            "Landroidx/media3/exoplayer/analytics/j4;",
            ")",
            "Landroidx/media3/exoplayer/source/chunk/g;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p3, p2, Landroidx/media3/common/m0;->o:Ljava/lang/String;

    .line 3
    invoke-static {p3}, Landroidx/media3/common/h1;->v(Ljava/lang/String;)Z

    .line 6
    move-result p3

    .line 7
    if-nez p3, :cond_0

    .line 9
    new-instance p3, Landroidx/media3/exoplayer/source/chunk/r;

    .line 11
    invoke-direct {p3, p1, p2, p4, p6}, Landroidx/media3/exoplayer/source/chunk/r;-><init>(ILandroidx/media3/common/m0;Ljava/util/List;Landroidx/media3/exoplayer/analytics/j4;)V

    .line 14
    return-object p3

    .line 15
    :cond_0
    iget-boolean p3, p0, Landroidx/media3/exoplayer/source/chunk/r$b;->b:Z

    .line 17
    if-nez p3, :cond_1

    .line 19
    const/4 p1, 0x0

    .line 20
    return-object p1

    .line 21
    :cond_1
    new-instance p3, Landroidx/media3/exoplayer/source/chunk/d;

    .line 23
    new-instance p4, Landroidx/media3/extractor/text/m;

    .line 25
    iget-object p5, p0, Landroidx/media3/exoplayer/source/chunk/r$b;->a:Landroidx/media3/extractor/text/q$a;

    .line 27
    invoke-interface {p5, p2}, Landroidx/media3/extractor/text/q$a;->c(Landroidx/media3/common/m0;)Landroidx/media3/extractor/text/q;

    .line 30
    move-result-object p5

    .line 31
    invoke-direct {p4, p5, p2}, Landroidx/media3/extractor/text/m;-><init>(Landroidx/media3/extractor/text/q;Landroidx/media3/common/m0;)V

    .line 34
    invoke-direct {p3, p4, p1, p2}, Landroidx/media3/exoplayer/source/chunk/d;-><init>(Landroidx/media3/extractor/s;ILandroidx/media3/common/m0;)V

    .line 37
    return-object p3
.end method

.method public f(Z)Landroidx/media3/exoplayer/source/chunk/r$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/chunk/r$b;->b:Z

    .line 3
    return-object p0
.end method

.method public g(Landroidx/media3/extractor/text/q$a;)Landroidx/media3/exoplayer/source/chunk/r$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/chunk/r$b;->a:Landroidx/media3/extractor/text/q$a;

    .line 6
    return-object p0
.end method
