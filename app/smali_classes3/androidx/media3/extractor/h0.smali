.class public Landroidx/media3/extractor/h0;
.super Ljava/lang/Object;
.source "ForwardingTrackOutput.java"

# interfaces
.implements Landroidx/media3/extractor/a1;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final d:Landroidx/media3/extractor/a1;


# direct methods
.method public constructor <init>(Landroidx/media3/extractor/a1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/h0;->d:Landroidx/media3/extractor/a1;

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/common/util/s0;II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/h0;->d:Landroidx/media3/extractor/a1;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/extractor/a1;->a(Landroidx/media3/common/util/s0;II)V

    .line 6
    return-void
.end method

.method public b(Landroidx/media3/common/util/s0;I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/h0;->d:Landroidx/media3/extractor/a1;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 6
    return-void
.end method

.method public c(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/h0;->d:Landroidx/media3/extractor/a1;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/extractor/a1;->c(J)V

    .line 6
    return-void
.end method

.method public d(Landroidx/media3/common/b0;IZI)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/h0;->d:Landroidx/media3/extractor/a1;

    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/media3/extractor/a1;->d(Landroidx/media3/common/b0;IZI)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public e(Landroidx/media3/common/m0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/h0;->d:Landroidx/media3/extractor/a1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 6
    return-void
.end method

.method public f(Landroidx/media3/common/b0;IZ)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/h0;->d:Landroidx/media3/extractor/a1;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/extractor/a1;->f(Landroidx/media3/common/b0;IZ)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public g(JIIILandroidx/media3/extractor/a1$a;)V
    .locals 7
    .param p6    # Landroidx/media3/extractor/a1$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/h0;->d:Landroidx/media3/extractor/a1;

    .line 3
    move-wide v1, p1

    .line 4
    move v3, p3

    .line 5
    move v4, p4

    .line 6
    move v5, p5

    .line 7
    move-object v6, p6

    .line 8
    invoke-interface/range {v0 .. v6}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 11
    return-void
.end method
