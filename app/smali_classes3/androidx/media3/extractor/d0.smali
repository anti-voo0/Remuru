.class public Landroidx/media3/extractor/d0;
.super Ljava/lang/Object;
.source "ForwardingExtractorInput.java"

# interfaces
.implements Landroidx/media3/extractor/t;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final b:Landroidx/media3/extractor/t;


# direct methods
.method public constructor <init>(Landroidx/media3/extractor/t;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/d0;->b:Landroidx/media3/extractor/t;

    .line 6
    return-void
.end method


# virtual methods
.method public c(I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/d0;->b:Landroidx/media3/extractor/t;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/extractor/t;->c(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public d(IZ)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/d0;->b:Landroidx/media3/extractor/t;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/extractor/t;->d(IZ)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public e([BIIZ)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/d0;->b:Landroidx/media3/extractor/t;

    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/media3/extractor/t;->e([BIIZ)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public g(JLjava/lang/Throwable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Throwable;",
            ">(JTE;)V^TE;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/d0;->b:Landroidx/media3/extractor/t;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/extractor/t;->g(JLjava/lang/Throwable;)V

    .line 6
    return-void
.end method

.method public getLength()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/d0;->b:Landroidx/media3/extractor/t;

    .line 3
    invoke-interface {v0}, Landroidx/media3/extractor/t;->getLength()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getPosition()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/d0;->b:Landroidx/media3/extractor/t;

    .line 3
    invoke-interface {v0}, Landroidx/media3/extractor/t;->getPosition()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public h([BII)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/d0;->b:Landroidx/media3/extractor/t;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/extractor/t;->h([BII)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public j([BII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/d0;->b:Landroidx/media3/extractor/t;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/extractor/t;->j([BII)V

    .line 6
    return-void
.end method

.method public n([BIIZ)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/d0;->b:Landroidx/media3/extractor/t;

    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/media3/extractor/t;->n([BIIZ)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public o()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/d0;->b:Landroidx/media3/extractor/t;

    .line 3
    invoke-interface {v0}, Landroidx/media3/extractor/t;->o()V

    .line 6
    return-void
.end method

.method public p()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/d0;->b:Landroidx/media3/extractor/t;

    .line 3
    invoke-interface {v0}, Landroidx/media3/extractor/t;->p()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public q(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/d0;->b:Landroidx/media3/extractor/t;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/extractor/t;->q(I)V

    .line 6
    return-void
.end method

.method public r(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/d0;->b:Landroidx/media3/extractor/t;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/extractor/t;->r(I)V

    .line 6
    return-void
.end method

.method public read([BII)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/d0;->b:Landroidx/media3/extractor/t;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/extractor/t;->read([BII)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public readFully([BII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/d0;->b:Landroidx/media3/extractor/t;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/extractor/t;->readFully([BII)V

    .line 6
    return-void
.end method

.method public s(IZ)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/d0;->b:Landroidx/media3/extractor/t;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/extractor/t;->s(IZ)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method
