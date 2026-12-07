.class public final Landroidx/media3/exoplayer/source/chunk/d$c;
.super Ljava/lang/Object;
.source "BundledChunkExtractor.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/chunk/g$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/chunk/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field private a:Landroidx/media3/extractor/text/q$a;

.field private b:Z

.field private c:I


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
    iput-object v0, p0, Landroidx/media3/exoplayer/source/chunk/d$c;->a:Landroidx/media3/extractor/text/q$a;

    .line 11
    const/4 v0, 0x3

    .line 12
    iput v0, p0, Landroidx/media3/exoplayer/source/chunk/d$c;->c:I

    .line 14
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/extractor/text/q$a;)Landroidx/media3/exoplayer/source/chunk/g$a;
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
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/chunk/d$c;->a:Landroidx/media3/extractor/text/q$a;

    .line 6
    return-object p0
.end method

.method public b(I)Landroidx/media3/exoplayer/source/chunk/g$a;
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
    iput p1, p0, Landroidx/media3/exoplayer/source/chunk/d$c;->c:I

    .line 3
    return-object p0
.end method

.method public c(Z)Landroidx/media3/exoplayer/source/chunk/g$a;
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
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/chunk/d$c;->b:Z

    .line 3
    return-object p0
.end method

.method public d(Landroidx/media3/common/m0;)Landroidx/media3/common/m0;
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/d$c;->b:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/d$c;->a:Landroidx/media3/extractor/text/q$a;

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
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/d$c;->a:Landroidx/media3/extractor/text/q$a;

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
    .locals 7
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
    iget-object p6, p2, Landroidx/media3/common/m0;->o:Ljava/lang/String;

    .line 3
    invoke-static {p6}, Landroidx/media3/common/h1;->v(Ljava/lang/String;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget-boolean p3, p0, Landroidx/media3/exoplayer/source/chunk/d$c;->b:Z

    .line 11
    if-nez p3, :cond_0

    .line 13
    const/4 p1, 0x0

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p3, Landroidx/media3/extractor/text/m;

    .line 17
    iget-object p4, p0, Landroidx/media3/exoplayer/source/chunk/d$c;->a:Landroidx/media3/extractor/text/q$a;

    .line 19
    invoke-interface {p4, p2}, Landroidx/media3/extractor/text/q$a;->c(Landroidx/media3/common/m0;)Landroidx/media3/extractor/text/q;

    .line 22
    move-result-object p4

    .line 23
    invoke-direct {p3, p4, p2}, Landroidx/media3/extractor/text/m;-><init>(Landroidx/media3/extractor/text/q;Landroidx/media3/common/m0;)V

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    invoke-static {p6}, Landroidx/media3/common/h1;->u(Ljava/lang/String;)Z

    .line 30
    move-result v0

    .line 31
    const/4 v1, 0x1

    .line 32
    if-eqz v0, :cond_3

    .line 34
    iget-boolean p3, p0, Landroidx/media3/exoplayer/source/chunk/d$c;->b:Z

    .line 36
    if-nez p3, :cond_2

    .line 38
    const/4 v1, 0x3

    .line 39
    :cond_2
    new-instance p3, Landroidx/media3/extractor/mkv/f;

    .line 41
    iget-object p4, p0, Landroidx/media3/exoplayer/source/chunk/d$c;->a:Landroidx/media3/extractor/text/q$a;

    .line 43
    invoke-direct {p3, p4, v1}, Landroidx/media3/extractor/mkv/f;-><init>(Landroidx/media3/extractor/text/q$a;I)V

    .line 46
    goto :goto_1

    .line 47
    :cond_3
    const-string v0, "image/jpeg"

    .line 49
    invoke-static {p6, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_4

    .line 55
    new-instance p3, Landroidx/media3/extractor/jpeg/a;

    .line 57
    invoke-direct {p3, v1}, Landroidx/media3/extractor/jpeg/a;-><init>(I)V

    .line 60
    goto :goto_1

    .line 61
    :cond_4
    const-string v0, "image/png"

    .line 63
    invoke-static {p6, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    move-result p6

    .line 67
    if-eqz p6, :cond_5

    .line 69
    new-instance p3, Landroidx/media3/extractor/png/a;

    .line 71
    invoke-direct {p3}, Landroidx/media3/extractor/png/a;-><init>()V

    .line 74
    goto :goto_1

    .line 75
    :cond_5
    if-eqz p3, :cond_6

    .line 77
    const/4 p3, 0x4

    .line 78
    goto :goto_0

    .line 79
    :cond_6
    const/4 p3, 0x0

    .line 80
    :goto_0
    iget-boolean p6, p0, Landroidx/media3/exoplayer/source/chunk/d$c;->b:Z

    .line 82
    if-nez p6, :cond_7

    .line 84
    or-int/lit8 p3, p3, 0x20

    .line 86
    :cond_7
    iget p6, p0, Landroidx/media3/exoplayer/source/chunk/d$c;->c:I

    .line 88
    invoke-static {p6}, Landroidx/media3/extractor/mp4/i;->l(I)I

    .line 91
    move-result p6

    .line 92
    or-int v2, p3, p6

    .line 94
    new-instance v0, Landroidx/media3/extractor/mp4/i;

    .line 96
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/d$c;->a:Landroidx/media3/extractor/text/q$a;

    .line 98
    const/4 v3, 0x0

    .line 99
    const/4 v4, 0x0

    .line 100
    move-object v5, p4

    .line 101
    move-object v6, p5

    .line 102
    invoke-direct/range {v0 .. v6}, Landroidx/media3/extractor/mp4/i;-><init>(Landroidx/media3/extractor/text/q$a;ILandroidx/media3/common/util/c1;Landroidx/media3/extractor/mp4/y;Ljava/util/List;Landroidx/media3/extractor/a1;)V

    .line 105
    move-object p3, v0

    .line 106
    :goto_1
    new-instance p4, Landroidx/media3/exoplayer/source/chunk/d;

    .line 108
    invoke-direct {p4, p3, p1, p2}, Landroidx/media3/exoplayer/source/chunk/d;-><init>(Landroidx/media3/extractor/s;ILandroidx/media3/common/m0;)V

    .line 111
    return-object p4
.end method

.method public f(Z)Landroidx/media3/exoplayer/source/chunk/d$c;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/chunk/d$c;->b:Z

    .line 3
    return-object p0
.end method

.method public g(I)Landroidx/media3/exoplayer/source/chunk/d$c;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/source/chunk/d$c;->c:I

    .line 3
    return-object p0
.end method

.method public h(Landroidx/media3/extractor/text/q$a;)Landroidx/media3/exoplayer/source/chunk/d$c;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/chunk/d$c;->a:Landroidx/media3/extractor/text/q$a;

    .line 6
    return-object p0
.end method
