.class public final Landroidx/media3/extractor/r;
.super Ljava/lang/Object;
.source "DummyTrackOutput.java"

# interfaces
.implements Landroidx/media3/extractor/a1;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field private final d:Landroidx/media3/extractor/o;


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/media3/extractor/o;

    .line 6
    invoke-direct {v0}, Landroidx/media3/extractor/o;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/media3/extractor/r;->d:Landroidx/media3/extractor/o;

    .line 11
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/common/util/s0;II)V
    .locals 0

    .prologue
    .line 1
    iget-object p3, p0, Landroidx/media3/extractor/r;->d:Landroidx/media3/extractor/o;

    .line 3
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-virtual {p1, p2}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 9
    return-void
.end method

.method public b(Landroidx/media3/common/util/s0;I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/r;->d:Landroidx/media3/extractor/o;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, p1, p2, v1}, Landroidx/media3/extractor/o;->a(Landroidx/media3/common/util/s0;II)V

    .line 7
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
    iget-object v0, p0, Landroidx/media3/extractor/r;->d:Landroidx/media3/extractor/o;

    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/media3/extractor/o;->d(Landroidx/media3/common/b0;IZI)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public e(Landroidx/media3/common/m0;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/extractor/r;->d:Landroidx/media3/extractor/o;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    return-void
.end method

.method public f(Landroidx/media3/common/b0;IZ)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/r;->d:Landroidx/media3/extractor/o;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, p1, p2, p3, v1}, Landroidx/media3/extractor/o;->d(Landroidx/media3/common/b0;IZI)I

    .line 7
    move-result p1

    .line 8
    return p1
.end method

.method public g(JIIILandroidx/media3/extractor/a1$a;)V
    .locals 0
    .param p6    # Landroidx/media3/extractor/a1$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/extractor/r;->d:Landroidx/media3/extractor/o;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    return-void
.end method
