.class Landroidx/media3/exoplayer/source/j1$b;
.super Landroidx/media3/extractor/h0;
.source "ProgressiveMediaPeriod.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/j1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/j1$b$a;
    }
.end annotation


# instance fields
.field private final e:Landroidx/media3/exoplayer/source/p1;

.field private final f:Landroidx/media3/extractor/o;

.field private final g:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Landroidx/media3/exoplayer/source/j1$b$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/media3/exoplayer/source/p1;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/extractor/h0;-><init>(Landroidx/media3/extractor/a1;)V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/j1$b;->e:Landroidx/media3/exoplayer/source/p1;

    .line 6
    new-instance p1, Landroidx/media3/extractor/o;

    .line 8
    invoke-direct {p1}, Landroidx/media3/extractor/o;-><init>()V

    .line 11
    iput-object p1, p0, Landroidx/media3/exoplayer/source/j1$b;->f:Landroidx/media3/extractor/o;

    .line 13
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 15
    sget-object v0, Landroidx/media3/exoplayer/source/j1$b$a;->PASS_THROUGH:Landroidx/media3/exoplayer/source/j1$b$a;

    .line 17
    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 20
    iput-object p1, p0, Landroidx/media3/exoplayer/source/j1$b;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 22
    return-void
.end method

.method private h()Landroidx/media3/extractor/a1;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1$b;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Landroidx/media3/exoplayer/source/j1$b$a;->DISCARDING:Landroidx/media3/exoplayer/source/j1$b$a;

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1$b;->f:Landroidx/media3/extractor/o;

    .line 13
    return-object v0

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1$b;->e:Landroidx/media3/exoplayer/source/p1;

    .line 16
    return-object v0
.end method


# virtual methods
.method public a(Landroidx/media3/common/util/s0;II)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1$b;->h()Landroidx/media3/extractor/a1;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/extractor/a1;->a(Landroidx/media3/common/util/s0;II)V

    .line 8
    return-void
.end method

.method public b(Landroidx/media3/common/util/s0;I)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1$b;->h()Landroidx/media3/extractor/a1;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1, p2}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 8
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
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1$b;->h()Landroidx/media3/extractor/a1;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/media3/extractor/a1;->d(Landroidx/media3/common/b0;IZI)I

    .line 8
    move-result p1

    .line 9
    return p1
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
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1$b;->h()Landroidx/media3/extractor/a1;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/extractor/a1;->f(Landroidx/media3/common/b0;IZ)I

    .line 8
    move-result p1

    .line 9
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
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1$b;->h()Landroidx/media3/extractor/a1;

    .line 4
    move-result-object v0

    .line 5
    move-wide v1, p1

    .line 6
    move v3, p3

    .line 7
    move v4, p4

    .line 8
    move v5, p5

    .line 9
    move-object v6, p6

    .line 10
    invoke-interface/range {v0 .. v6}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 13
    iget-object p1, p0, Landroidx/media3/exoplayer/source/j1$b;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 15
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 18
    move-result-object p1

    .line 19
    sget-object p2, Landroidx/media3/exoplayer/source/j1$b$a;->DISCARD_AFTER_NEXT_SAMPLE_METADATA:Landroidx/media3/exoplayer/source/j1$b$a;

    .line 21
    if-ne p1, p2, :cond_0

    .line 23
    iget-object p1, p0, Landroidx/media3/exoplayer/source/j1$b;->e:Landroidx/media3/exoplayer/source/p1;

    .line 25
    const/4 p2, 0x0

    .line 26
    invoke-virtual {p1, p2}, Landroidx/media3/exoplayer/source/p1;->b0(Z)V

    .line 29
    iget-object p1, p0, Landroidx/media3/exoplayer/source/j1$b;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 31
    sget-object p2, Landroidx/media3/exoplayer/source/j1$b$a;->DISCARDING:Landroidx/media3/exoplayer/source/j1$b$a;

    .line 33
    invoke-virtual {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 36
    :cond_0
    return-void
.end method

.method i()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1$b;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Landroidx/media3/exoplayer/source/j1$b$a;->PASS_THROUGH:Landroidx/media3/exoplayer/source/j1$b$a;

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method j(Z)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1$b;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    sget-object v1, Landroidx/media3/exoplayer/source/j1$b$a;->PASS_THROUGH:Landroidx/media3/exoplayer/source/j1$b$a;

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object v1, Landroidx/media3/exoplayer/source/j1$b$a;->DISCARD_AFTER_NEXT_SAMPLE_METADATA:Landroidx/media3/exoplayer/source/j1$b$a;

    .line 10
    :goto_0
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 13
    if-nez p1, :cond_1

    .line 15
    iget-object p1, p0, Landroidx/media3/exoplayer/source/j1$b;->e:Landroidx/media3/exoplayer/source/p1;

    .line 17
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/p1;->u()V

    .line 20
    :cond_1
    return-void
.end method
