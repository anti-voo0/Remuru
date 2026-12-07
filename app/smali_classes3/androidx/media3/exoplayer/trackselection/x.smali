.class public Landroidx/media3/exoplayer/trackselection/x;
.super Ljava/lang/Object;
.source "ForwardingTrackSelection.java"

# interfaces
.implements Landroidx/media3/exoplayer/trackselection/v;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final c:Landroidx/media3/exoplayer/trackselection/v;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/trackselection/v;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 6
    return-void
.end method


# virtual methods
.method public a()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/trackselection/v;->a()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public b(IJ)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/trackselection/v;->b(IJ)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public c()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/trackselection/v;->c()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public d(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/trackselection/b0;->d(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public e()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/trackselection/v;->e()V

    .line 6
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-ne p0, p1, :cond_0

    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    instance-of v0, p1, Landroidx/media3/exoplayer/trackselection/x;

    .line 7
    if-nez v0, :cond_1

    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_1
    check-cast p1, Landroidx/media3/exoplayer/trackselection/x;

    .line 13
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 15
    iget-object p1, p1, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public f(IJ)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/trackselection/v;->f(IJ)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public g()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/trackselection/v;->g()V

    .line 6
    return-void
.end method

.method public getType()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/trackselection/b0;->getType()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public h(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/trackselection/b0;->h(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public i()Landroidx/media3/common/q4;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/trackselection/b0;->i()Landroidx/media3/common/q4;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public j(JLandroidx/media3/exoplayer/source/chunk/f;Ljava/util/List;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/media3/exoplayer/source/chunk/f;",
            "Ljava/util/List<",
            "+",
            "Landroidx/media3/exoplayer/source/chunk/n;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/trackselection/v;->j(JLandroidx/media3/exoplayer/source/chunk/f;Ljava/util/List;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public k()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/trackselection/v;->k()V

    .line 6
    return-void
.end method

.method public l(JLjava/util/List;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/List<",
            "+",
            "Landroidx/media3/exoplayer/source/chunk/n;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/trackselection/v;->l(JLjava/util/List;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public length()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/trackselection/b0;->length()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public m()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/trackselection/v;->m()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public n()Landroidx/media3/common/m0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/trackselection/v;->n()Landroidx/media3/common/m0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public o()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/trackselection/v;->o()V

    .line 6
    return-void
.end method

.method public p(Landroidx/media3/common/m0;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/trackselection/b0;->p(Landroidx/media3/common/m0;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public q(I)Landroidx/media3/common/m0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/trackselection/b0;->q(I)Landroidx/media3/common/m0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public r(JJJLjava/util/List;[Landroidx/media3/exoplayer/source/chunk/o;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJ",
            "Ljava/util/List<",
            "+",
            "Landroidx/media3/exoplayer/source/chunk/n;",
            ">;[",
            "Landroidx/media3/exoplayer/source/chunk/o;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    move-wide v1, p1

    .line 4
    move-wide v3, p3

    .line 5
    move-wide v5, p5

    .line 6
    move-object/from16 v7, p7

    .line 8
    move-object/from16 v8, p8

    .line 10
    invoke-interface/range {v0 .. v8}, Landroidx/media3/exoplayer/trackselection/v;->r(JJJLjava/util/List;[Landroidx/media3/exoplayer/source/chunk/o;)V

    .line 13
    return-void
.end method

.method public s(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/trackselection/v;->s(F)V

    .line 6
    return-void
.end method

.method public t()Ljava/lang/Object;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/trackselection/v;->t()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public u(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/trackselection/v;->u(Z)V

    .line 6
    return-void
.end method

.method public v()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/trackselection/v;->v()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public w()Landroidx/media3/exoplayer/trackselection/v;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/x;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    return-object v0
.end method
