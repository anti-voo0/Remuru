.class final Landroidx/media3/exoplayer/source/o$c;
.super Ljava/lang/Object;
.source "DefaultMediaSourceFactory.java"

# interfaces
.implements Landroidx/media3/extractor/s;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation


# instance fields
.field private final d:Landroidx/media3/common/m0;


# direct methods
.method public constructor <init>(Landroidx/media3/common/m0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/o$c;->d:Landroidx/media3/common/m0;

    .line 6
    return-void
.end method


# virtual methods
.method public a(JJ)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public d(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const p2, 0x7fffffff

    .line 4
    invoke-interface {p1, p2}, Landroidx/media3/extractor/t;->c(I)I

    .line 7
    move-result p1

    .line 8
    const/4 p2, -0x1

    .line 9
    if-ne p1, p2, :cond_0

    .line 11
    return p2

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return p1
.end method

.method public e(Landroidx/media3/extractor/t;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public f(Landroidx/media3/extractor/u;)V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x3

    .line 3
    invoke-interface {p1, v0, v1}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroidx/media3/extractor/s0$b;

    .line 9
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    invoke-direct {v1, v2, v3}, Landroidx/media3/extractor/s0$b;-><init>(J)V

    .line 17
    invoke-interface {p1, v1}, Landroidx/media3/extractor/u;->t(Landroidx/media3/extractor/s0;)V

    .line 20
    invoke-interface {p1}, Landroidx/media3/extractor/u;->o()V

    .line 23
    iget-object p1, p0, Landroidx/media3/exoplayer/source/o$c;->d:Landroidx/media3/common/m0;

    .line 25
    invoke-virtual {p1}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 28
    move-result-object p1

    .line 29
    const-string v1, "text/x-unknown"

    .line 31
    invoke-virtual {p1, v1}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 34
    iget-object v1, p0, Landroidx/media3/exoplayer/source/o$c;->d:Landroidx/media3/common/m0;

    .line 36
    iget-object v1, v1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 38
    invoke-virtual {p1, v1}, Landroidx/media3/common/m0$b;->V(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 41
    invoke-virtual {p1}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 44
    move-result-object p1

    .line 45
    invoke-interface {v0, p1}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 48
    return-void
.end method

.method public release()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
