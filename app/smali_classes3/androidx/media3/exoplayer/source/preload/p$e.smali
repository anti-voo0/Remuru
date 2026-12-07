.class final Landroidx/media3/exoplayer/source/preload/p$e;
.super Ljava/lang/Object;
.source "DefaultPreloadManager.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/preload/c1$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/preload/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "e"
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/exoplayer/source/preload/p;


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/source/preload/p;)V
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
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/p$e;->a:Landroidx/media3/exoplayer/source/preload/p;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/source/preload/p;Landroidx/media3/exoplayer/source/preload/p$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/preload/p$e;-><init>(Landroidx/media3/exoplayer/source/preload/p;)V

    return-void
.end method

.method public static synthetic h(Landroidx/media3/exoplayer/source/preload/p$g;)Z
    .locals 1

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/exoplayer/source/preload/p$g;->a:I

    .line 3
    const/4 v0, 0x1

    .line 4
    if-le p0, v0, :cond_0

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public static synthetic i(Landroidx/media3/exoplayer/source/preload/p$g;Landroidx/media3/exoplayer/source/preload/p$g;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1, p0}, Landroidx/media3/exoplayer/source/preload/p$g;->equals(Ljava/lang/Object;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic j(Landroidx/media3/exoplayer/source/preload/p$g;Landroidx/media3/exoplayer/source/preload/p$g;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1, p0}, Landroidx/media3/exoplayer/source/preload/p$g;->equals(Ljava/lang/Object;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic k(Landroidx/media3/exoplayer/source/preload/p$g;Landroidx/media3/exoplayer/source/preload/p$g;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1, p0}, Landroidx/media3/exoplayer/source/preload/p$g;->equals(Ljava/lang/Object;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic l(JLandroidx/media3/exoplayer/source/preload/p$g;)Z
    .locals 4

    .prologue
    .line 1
    iget v0, p2, Landroidx/media3/exoplayer/source/preload/p$g;->a:I

    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    iget-wide v0, p2, Landroidx/media3/exoplayer/source/preload/p$g;->c:J

    .line 8
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 13
    cmp-long p2, v0, v2

    .line 15
    if-eqz p2, :cond_0

    .line 17
    invoke-static {p0, p1}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 20
    move-result-wide p0

    .line 21
    cmp-long p0, v0, p0

    .line 23
    if-lez p0, :cond_0

    .line 25
    const/4 p0, 0x1

    .line 26
    return p0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    return p0
.end method

.method public static synthetic m(Landroidx/media3/exoplayer/source/preload/p$g;Landroidx/media3/exoplayer/source/preload/p$g;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1, p0}, Landroidx/media3/exoplayer/source/preload/p$g;->equals(Ljava/lang/Object;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic n(Landroidx/media3/exoplayer/source/preload/p$g;)Z
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/exoplayer/source/preload/p$g;->a:I

    .line 3
    if-lez p0, :cond_0

    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method private o(Landroidx/media3/exoplayer/source/preload/c1;Lcom/google/common/base/k0;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/preload/c1;",
            "Lcom/google/common/base/k0<",
            "Landroidx/media3/exoplayer/source/preload/p$g;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/p$e;->a:Landroidx/media3/exoplayer/source/preload/p;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/preload/l;->w(Landroidx/media3/exoplayer/source/s0;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/media3/exoplayer/source/preload/p$g;

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/p$g;->b(Landroidx/media3/exoplayer/source/preload/p$g;)Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 17
    invoke-interface {p2, v0}, Lcom/google/common/base/k0;->apply(Ljava/lang/Object;)Z

    .line 20
    move-result p2

    .line 21
    if-eqz p2, :cond_0

    .line 23
    const/4 p1, 0x1

    .line 24
    return p1

    .line 25
    :cond_0
    iget-object p2, p0, Landroidx/media3/exoplayer/source/preload/p$e;->a:Landroidx/media3/exoplayer/source/preload/p;

    .line 27
    new-instance v1, Landroidx/media3/exoplayer/source/preload/g0;

    .line 29
    invoke-direct {v1, v0}, Landroidx/media3/exoplayer/source/preload/g0;-><init>(Landroidx/media3/exoplayer/source/preload/p$g;)V

    .line 32
    invoke-virtual {p2, p1, v1}, Landroidx/media3/exoplayer/source/preload/l;->C(Landroidx/media3/exoplayer/source/s0;Lcom/google/common/base/k0;)V

    .line 35
    :cond_1
    const/4 p1, 0x0

    .line 36
    return p1
.end method


# virtual methods
.method public a(Landroidx/media3/exoplayer/source/preload/c1;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/p$e;->a:Landroidx/media3/exoplayer/source/preload/p;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/preload/l;->w(Landroidx/media3/exoplayer/source/s0;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/media3/exoplayer/source/preload/p$g;

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/p$g;->b(Landroidx/media3/exoplayer/source/preload/p$g;)Z

    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/p$e;->a:Landroidx/media3/exoplayer/source/preload/p;

    .line 20
    new-instance v2, Landroidx/media3/exoplayer/source/preload/f0;

    .line 22
    invoke-direct {v2, v0}, Landroidx/media3/exoplayer/source/preload/f0;-><init>(Landroidx/media3/exoplayer/source/preload/p$g;)V

    .line 25
    invoke-virtual {v1, p1, v2}, Landroidx/media3/exoplayer/source/preload/l;->C(Landroidx/media3/exoplayer/source/s0;Lcom/google/common/base/k0;)V

    .line 28
    :cond_1
    :goto_0
    return-void
.end method

.method public b(Landroidx/media3/exoplayer/source/preload/c1;)Z
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/preload/c0;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-direct {p0, p1, v0}, Landroidx/media3/exoplayer/source/preload/p$e;->o(Landroidx/media3/exoplayer/source/preload/c1;Lcom/google/common/base/k0;)Z

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public c(Landroidx/media3/exoplayer/source/preload/c1;)Z
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/source/preload/p$e;->a:Landroidx/media3/exoplayer/source/preload/p;

    .line 3
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/preload/l;->t()Landroidx/media3/exoplayer/source/preload/l$b;

    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/preload/l$b;->b()Landroidx/media3/exoplayer/source/s0;

    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Landroidx/media3/exoplayer/source/preload/c1;

    .line 15
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/preload/c1;->j1()V

    .line 18
    iget-object p1, p0, Landroidx/media3/exoplayer/source/preload/p$e;->a:Landroidx/media3/exoplayer/source/preload/p;

    .line 20
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/preload/l;->H()V

    .line 23
    const/4 p1, 0x1

    .line 24
    return p1

    .line 25
    :cond_0
    const/4 p1, 0x0

    .line 26
    return p1
.end method

.method public d(Landroidx/media3/exoplayer/source/preload/PreloadException;Landroidx/media3/exoplayer/source/preload/c1;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/p$e;->a:Landroidx/media3/exoplayer/source/preload/p;

    .line 3
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/source/preload/l;->w(Landroidx/media3/exoplayer/source/s0;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/media3/exoplayer/source/preload/p$g;

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/p$g;->b(Landroidx/media3/exoplayer/source/preload/p$g;)Z

    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/p$e;->a:Landroidx/media3/exoplayer/source/preload/p;

    .line 20
    new-instance v2, Landroidx/media3/exoplayer/source/preload/e0;

    .line 22
    invoke-direct {v2, v0}, Landroidx/media3/exoplayer/source/preload/e0;-><init>(Landroidx/media3/exoplayer/source/preload/p$g;)V

    .line 25
    invoke-virtual {v1, p1, p2, v2}, Landroidx/media3/exoplayer/source/preload/l;->E(Landroidx/media3/exoplayer/source/preload/PreloadException;Landroidx/media3/exoplayer/source/s0;Lcom/google/common/base/k0;)V

    .line 28
    :cond_1
    :goto_0
    return-void
.end method

.method public e(Landroidx/media3/exoplayer/source/preload/c1;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/p$e;->a:Landroidx/media3/exoplayer/source/preload/p;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/preload/l;->w(Landroidx/media3/exoplayer/source/s0;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/media3/exoplayer/source/preload/p$g;

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/p$g;->b(Landroidx/media3/exoplayer/source/preload/p$g;)Z

    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/p$e;->a:Landroidx/media3/exoplayer/source/preload/p;

    .line 20
    new-instance v2, Landroidx/media3/exoplayer/source/preload/b0;

    .line 22
    invoke-direct {v2, v0}, Landroidx/media3/exoplayer/source/preload/b0;-><init>(Landroidx/media3/exoplayer/source/preload/p$g;)V

    .line 25
    invoke-virtual {v1, p1, v2}, Landroidx/media3/exoplayer/source/preload/l;->G(Landroidx/media3/exoplayer/source/s0;Lcom/google/common/base/k0;)V

    .line 28
    :cond_1
    :goto_0
    return-void
.end method

.method public f(Landroidx/media3/exoplayer/source/preload/c1;J)Z
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/preload/d0;

    .line 3
    invoke-direct {v0, p2, p3}, Landroidx/media3/exoplayer/source/preload/d0;-><init>(J)V

    .line 6
    invoke-direct {p0, p1, v0}, Landroidx/media3/exoplayer/source/preload/p$e;->o(Landroidx/media3/exoplayer/source/preload/c1;Lcom/google/common/base/k0;)Z

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public g(Landroidx/media3/exoplayer/source/preload/c1;)Z
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/preload/a0;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-direct {p0, p1, v0}, Landroidx/media3/exoplayer/source/preload/p$e;->o(Landroidx/media3/exoplayer/source/preload/c1;Lcom/google/common/base/k0;)Z

    .line 9
    move-result p1

    .line 10
    return p1
.end method
