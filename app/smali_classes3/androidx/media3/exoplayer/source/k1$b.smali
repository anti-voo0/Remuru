.class public final Landroidx/media3/exoplayer/source/k1$b;
.super Ljava/lang/Object;
.source "ProgressiveMediaSource.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/b1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/k1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final c:Landroidx/media3/datasource/o$a;

.field private d:Landroidx/media3/exoplayer/source/e1$a;

.field private e:Landroidx/media3/exoplayer/drm/t;

.field private f:Landroidx/media3/exoplayer/upstream/m;

.field private g:I

.field private h:Lcom/google/common/base/s0;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/exoplayer/util/c;",
            ">;"
        }
    .end annotation
.end field

.field private i:I

.field private j:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private k:Z


# direct methods
.method public constructor <init>(Landroidx/media3/datasource/o$a;)V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/n;

    invoke-direct {v0}, Landroidx/media3/extractor/n;-><init>()V

    invoke-direct {p0, p1, v0}, Landroidx/media3/exoplayer/source/k1$b;-><init>(Landroidx/media3/datasource/o$a;Landroidx/media3/extractor/x;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/source/e1$a;)V
    .locals 6

    .prologue
    .line 3
    new-instance v3, Landroidx/media3/exoplayer/drm/j;

    invoke-direct {v3}, Landroidx/media3/exoplayer/drm/j;-><init>()V

    new-instance v4, Landroidx/media3/exoplayer/upstream/l;

    const/4 v0, -0x1

    .line 4
    invoke-direct {v4, v0}, Landroidx/media3/exoplayer/upstream/l;-><init>(I)V

    const/high16 v5, 0x100000

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    .line 5
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/source/k1$b;-><init>(Landroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/source/e1$a;Landroidx/media3/exoplayer/drm/t;Landroidx/media3/exoplayer/upstream/m;I)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/source/e1$a;Landroidx/media3/exoplayer/drm/t;Landroidx/media3/exoplayer/upstream/m;I)V
    .locals 0

    .prologue
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, Landroidx/media3/exoplayer/source/k1$b;->c:Landroidx/media3/datasource/o$a;

    .line 8
    iput-object p2, p0, Landroidx/media3/exoplayer/source/k1$b;->d:Landroidx/media3/exoplayer/source/e1$a;

    .line 9
    iput-object p3, p0, Landroidx/media3/exoplayer/source/k1$b;->e:Landroidx/media3/exoplayer/drm/t;

    .line 10
    iput-object p4, p0, Landroidx/media3/exoplayer/source/k1$b;->f:Landroidx/media3/exoplayer/upstream/m;

    .line 11
    iput p5, p0, Landroidx/media3/exoplayer/source/k1$b;->g:I

    return-void
.end method

.method public constructor <init>(Landroidx/media3/datasource/o$a;Landroidx/media3/extractor/x;)V
    .locals 1

    .prologue
    .line 2
    new-instance v0, Landroidx/media3/exoplayer/source/l1;

    invoke-direct {v0, p2}, Landroidx/media3/exoplayer/source/l1;-><init>(Landroidx/media3/extractor/x;)V

    invoke-direct {p0, p1, v0}, Landroidx/media3/exoplayer/source/k1$b;-><init>(Landroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/source/e1$a;)V

    return-void
.end method

.method public static synthetic j(Landroidx/media3/extractor/x;Landroidx/media3/exoplayer/analytics/j4;)Landroidx/media3/exoplayer/source/e1;
    .locals 0

    .prologue
    .line 1
    new-instance p1, Landroidx/media3/exoplayer/source/c;

    .line 3
    invoke-direct {p1, p0}, Landroidx/media3/exoplayer/source/c;-><init>(Landroidx/media3/extractor/x;)V

    .line 6
    return-object p1
.end method

.method public static synthetic k(Lcom/google/common/base/s0;Landroidx/media3/common/util/r;)Landroidx/media3/exoplayer/util/c;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/util/concurrent/Executor;

    .line 7
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/util/c;->Q3(Ljava/util/concurrent/Executor;Landroidx/media3/common/util/r;)Landroidx/media3/exoplayer/util/c;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public bridge synthetic d(Landroidx/media3/exoplayer/drm/t;)Landroidx/media3/exoplayer/source/s0$a;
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
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/k1$b;->p(Landroidx/media3/exoplayer/drm/t;)Landroidx/media3/exoplayer/source/k1$b;

    .line 4
    return-object p0
.end method

.method public e()[I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    filled-new-array {v0}, [I

    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public bridge synthetic f(Landroidx/media3/exoplayer/upstream/m;)Landroidx/media3/exoplayer/source/s0$a;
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
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/k1$b;->q(Landroidx/media3/exoplayer/upstream/m;)Landroidx/media3/exoplayer/source/k1$b;

    .line 4
    return-object p0
.end method

.method public bridge synthetic h(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/s0;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/k1$b;->l(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/k1;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public i(Lcom/google/common/base/s0;)Landroidx/media3/exoplayer/source/s0$a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/exoplayer/util/c;",
            ">;)",
            "Landroidx/media3/exoplayer/source/s0$a;"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/k1$b;->h:Lcom/google/common/base/s0;

    .line 3
    return-object p0
.end method

.method public l(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/k1;
    .locals 13

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    new-instance v1, Landroidx/media3/exoplayer/source/k1;

    .line 8
    iget-object v3, p0, Landroidx/media3/exoplayer/source/k1$b;->c:Landroidx/media3/datasource/o$a;

    .line 10
    iget-object v4, p0, Landroidx/media3/exoplayer/source/k1$b;->d:Landroidx/media3/exoplayer/source/e1$a;

    .line 12
    iget-object v0, p0, Landroidx/media3/exoplayer/source/k1$b;->e:Landroidx/media3/exoplayer/drm/t;

    .line 14
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/drm/t;->a(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/drm/r;

    .line 17
    move-result-object v5

    .line 18
    iget-object v6, p0, Landroidx/media3/exoplayer/source/k1$b;->f:Landroidx/media3/exoplayer/upstream/m;

    .line 20
    iget v7, p0, Landroidx/media3/exoplayer/source/k1$b;->g:I

    .line 22
    iget-boolean v8, p0, Landroidx/media3/exoplayer/source/k1$b;->k:Z

    .line 24
    iget v9, p0, Landroidx/media3/exoplayer/source/k1$b;->i:I

    .line 26
    iget-object v10, p0, Landroidx/media3/exoplayer/source/k1$b;->j:Landroidx/media3/common/m0;

    .line 28
    iget-object v11, p0, Landroidx/media3/exoplayer/source/k1$b;->h:Lcom/google/common/base/s0;

    .line 30
    const/4 v12, 0x0

    .line 31
    move-object v2, p1

    .line 32
    invoke-direct/range {v1 .. v12}, Landroidx/media3/exoplayer/source/k1;-><init>(Landroidx/media3/common/z0;Landroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/source/e1$a;Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/upstream/m;IZILandroidx/media3/common/m0;Lcom/google/common/base/s0;Landroidx/media3/exoplayer/source/k1$a;)V

    .line 35
    return-object v1
.end method

.method m(ILandroidx/media3/common/m0;)Landroidx/media3/exoplayer/source/k1$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/source/k1$b;->i:I

    .line 3
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/source/k1$b;->j:Landroidx/media3/common/m0;

    .line 8
    return-object p0
.end method

.method public n(I)Landroidx/media3/exoplayer/source/k1$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/source/k1$b;->g:I

    .line 3
    return-object p0
.end method

.method public o(Lcom/google/common/base/s0;Landroidx/media3/common/util/r;)Landroidx/media3/exoplayer/source/k1$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ljava/util/concurrent/Executor;",
            ">(",
            "Lcom/google/common/base/s0<",
            "TT;>;",
            "Landroidx/media3/common/util/r<",
            "TT;>;)",
            "Landroidx/media3/exoplayer/source/k1$b;"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/m1;

    .line 3
    invoke-direct {v0, p1, p2}, Landroidx/media3/exoplayer/source/m1;-><init>(Lcom/google/common/base/s0;Landroidx/media3/common/util/r;)V

    .line 6
    iput-object v0, p0, Landroidx/media3/exoplayer/source/k1$b;->h:Lcom/google/common/base/s0;

    .line 8
    return-object p0
.end method

.method public p(Landroidx/media3/exoplayer/drm/t;)Landroidx/media3/exoplayer/source/k1$b;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const-string v0, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."

    .line 3
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    check-cast p1, Landroidx/media3/exoplayer/drm/t;

    .line 8
    iput-object p1, p0, Landroidx/media3/exoplayer/source/k1$b;->e:Landroidx/media3/exoplayer/drm/t;

    .line 10
    return-object p0
.end method

.method public q(Landroidx/media3/exoplayer/upstream/m;)Landroidx/media3/exoplayer/source/k1$b;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const-string v0, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior."

    .line 3
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    check-cast p1, Landroidx/media3/exoplayer/upstream/m;

    .line 8
    iput-object p1, p0, Landroidx/media3/exoplayer/source/k1$b;->f:Landroidx/media3/exoplayer/upstream/m;

    .line 10
    return-object p0
.end method

.method public r(Z)Landroidx/media3/exoplayer/source/k1$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/k1$b;->k:Z

    .line 3
    return-object p0
.end method
