.class public Landroidx/media3/extractor/c0;
.super Ljava/lang/Object;
.source "ForwardingExtractor.java"

# interfaces
.implements Landroidx/media3/extractor/s;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final d:Landroidx/media3/extractor/s;


# direct methods
.method public constructor <init>(Landroidx/media3/extractor/s;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/c0;->d:Landroidx/media3/extractor/s;

    .line 6
    return-void
.end method


# virtual methods
.method public a(JJ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/c0;->d:Landroidx/media3/extractor/s;

    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/media3/extractor/s;->a(JJ)V

    .line 6
    return-void
.end method

.method public b()Landroidx/media3/extractor/s;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/c0;->d:Landroidx/media3/extractor/s;

    .line 3
    invoke-interface {v0}, Landroidx/media3/extractor/s;->b()Landroidx/media3/extractor/s;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public c()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/media3/extractor/w0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/c0;->d:Landroidx/media3/extractor/s;

    .line 3
    invoke-interface {v0}, Landroidx/media3/extractor/s;->c()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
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
    iget-object v0, p0, Landroidx/media3/extractor/c0;->d:Landroidx/media3/extractor/s;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/extractor/s;->d(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public e(Landroidx/media3/extractor/t;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/c0;->d:Landroidx/media3/extractor/s;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/extractor/s;->e(Landroidx/media3/extractor/t;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public f(Landroidx/media3/extractor/u;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/c0;->d:Landroidx/media3/extractor/s;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/extractor/s;->f(Landroidx/media3/extractor/u;)V

    .line 6
    return-void
.end method

.method public release()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/c0;->d:Landroidx/media3/extractor/s;

    .line 3
    invoke-interface {v0}, Landroidx/media3/extractor/s;->release()V

    .line 6
    return-void
.end method
