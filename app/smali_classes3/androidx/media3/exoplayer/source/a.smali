.class public abstract Landroidx/media3/exoplayer/source/a;
.super Ljava/lang/Object;
.source "BaseMediaSource.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/s0;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/media3/exoplayer/source/s0$c;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Landroidx/media3/exoplayer/source/s0$c;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Landroidx/media3/exoplayer/source/a1$a;

.field private final d:Landroidx/media3/exoplayer/drm/q$a;

.field private e:Landroid/os/Looper;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private f:Landroidx/media3/common/o4;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private g:Landroidx/media3/exoplayer/analytics/j4;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    iput-object v0, p0, Landroidx/media3/exoplayer/source/a;->a:Ljava/util/ArrayList;

    .line 12
    new-instance v0, Ljava/util/HashSet;

    .line 14
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(I)V

    .line 17
    iput-object v0, p0, Landroidx/media3/exoplayer/source/a;->b:Ljava/util/HashSet;

    .line 19
    new-instance v0, Landroidx/media3/exoplayer/source/a1$a;

    .line 21
    invoke-direct {v0}, Landroidx/media3/exoplayer/source/a1$a;-><init>()V

    .line 24
    iput-object v0, p0, Landroidx/media3/exoplayer/source/a;->c:Landroidx/media3/exoplayer/source/a1$a;

    .line 26
    new-instance v0, Landroidx/media3/exoplayer/drm/q$a;

    .line 28
    invoke-direct {v0}, Landroidx/media3/exoplayer/drm/q$a;-><init>()V

    .line 31
    iput-object v0, p0, Landroidx/media3/exoplayer/source/a;->d:Landroidx/media3/exoplayer/drm/q$a;

    .line 33
    return-void
.end method


# virtual methods
.method public final F(Landroidx/media3/exoplayer/drm/q;)V
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->d:Landroidx/media3/exoplayer/drm/q$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/drm/q$a;->n(Landroidx/media3/exoplayer/drm/q;)V

    .line 6
    return-void
.end method

.method public final I(Landroidx/media3/exoplayer/source/s0$c;Landroidx/media3/datasource/m1;Landroidx/media3/exoplayer/analytics/j4;)V
    .locals 2
    .param p2    # Landroidx/media3/datasource/m1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/source/a;->e:Landroid/os/Looper;

    .line 7
    if-eqz v1, :cond_1

    .line 9
    if-ne v1, v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 15
    :goto_1
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 18
    iput-object p3, p0, Landroidx/media3/exoplayer/source/a;->g:Landroidx/media3/exoplayer/analytics/j4;

    .line 20
    iget-object p3, p0, Landroidx/media3/exoplayer/source/a;->f:Landroidx/media3/common/o4;

    .line 22
    iget-object v1, p0, Landroidx/media3/exoplayer/source/a;->a:Ljava/util/ArrayList;

    .line 24
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    iget-object v1, p0, Landroidx/media3/exoplayer/source/a;->e:Landroid/os/Looper;

    .line 29
    if-nez v1, :cond_2

    .line 31
    iput-object v0, p0, Landroidx/media3/exoplayer/source/a;->e:Landroid/os/Looper;

    .line 33
    iget-object p3, p0, Landroidx/media3/exoplayer/source/a;->b:Ljava/util/HashSet;

    .line 35
    invoke-virtual {p3, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 38
    invoke-virtual {p0, p2}, Landroidx/media3/exoplayer/source/a;->o0(Landroidx/media3/datasource/m1;)V

    .line 41
    return-void

    .line 42
    :cond_2
    if-eqz p3, :cond_3

    .line 44
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/a;->L(Landroidx/media3/exoplayer/source/s0$c;)V

    .line 47
    invoke-interface {p1, p0, p3}, Landroidx/media3/exoplayer/source/s0$c;->G(Landroidx/media3/exoplayer/source/s0;Landroidx/media3/common/o4;)V

    .line 50
    :cond_3
    return-void
.end method

.method public final L(Landroidx/media3/exoplayer/source/s0$c;)V
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->e:Landroid/os/Looper;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->b:Ljava/util/HashSet;

    .line 8
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    .line 11
    move-result v0

    .line 12
    iget-object v1, p0, Landroidx/media3/exoplayer/source/a;->b:Ljava/util/HashSet;

    .line 14
    invoke-virtual {v1, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 17
    if-eqz v0, :cond_0

    .line 19
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/a;->e0()V

    .line 22
    :cond_0
    return-void
.end method

.method public final P(Landroidx/media3/exoplayer/source/s0$c;)V
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->b:Ljava/util/HashSet;

    .line 3
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/media3/exoplayer/source/a;->b:Ljava/util/HashSet;

    .line 9
    invoke-virtual {v1, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 12
    if-nez v0, :cond_0

    .line 14
    iget-object p1, p0, Landroidx/media3/exoplayer/source/a;->b:Ljava/util/HashSet;

    .line 16
    invoke-virtual {p1}, Ljava/util/HashSet;->isEmpty()Z

    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 22
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/a;->d0()V

    .line 25
    :cond_0
    return-void
.end method

.method protected final S(ILandroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/drm/q$a;
    .locals 1
    .param p2    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->d:Landroidx/media3/exoplayer/drm/q$a;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/drm/q$a;->o(ILandroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/drm/q$a;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method protected final U(Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/drm/q$a;
    .locals 2
    .param p1    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->d:Landroidx/media3/exoplayer/drm/q$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1, p1}, Landroidx/media3/exoplayer/drm/q$a;->o(ILandroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/drm/q$a;

    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method protected final X(ILandroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/a1$a;
    .locals 1
    .param p2    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->c:Landroidx/media3/exoplayer/source/a1$a;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/source/a1$a;->D(ILandroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/a1$a;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method protected final Y(ILandroidx/media3/exoplayer/source/s0$b;J)Landroidx/media3/exoplayer/source/a1$a;
    .locals 0
    .param p2    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object p3, p0, Landroidx/media3/exoplayer/source/a;->c:Landroidx/media3/exoplayer/source/a1$a;

    .line 3
    invoke-virtual {p3, p1, p2}, Landroidx/media3/exoplayer/source/a1$a;->D(ILandroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/a1$a;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final a(Landroid/os/Handler;Landroidx/media3/exoplayer/source/a1;)V
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->c:Landroidx/media3/exoplayer/source/a1$a;

    .line 9
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/source/a1$a;->h(Landroid/os/Handler;Landroidx/media3/exoplayer/source/a1;)V

    .line 12
    return-void
.end method

.method protected final a0(Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/a1$a;
    .locals 2
    .param p1    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->c:Landroidx/media3/exoplayer/source/a1$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1, p1}, Landroidx/media3/exoplayer/source/a1$a;->D(ILandroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/a1$a;

    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method protected final b0(Landroidx/media3/exoplayer/source/s0$b;J)Landroidx/media3/exoplayer/source/a1$a;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iget-object p2, p0, Landroidx/media3/exoplayer/source/a;->c:Landroidx/media3/exoplayer/source/a1$a;

    .line 6
    const/4 p3, 0x0

    .line 7
    invoke-virtual {p2, p3, p1}, Landroidx/media3/exoplayer/source/a1$a;->D(ILandroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/a1$a;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method protected d0()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public final e(Landroid/os/Handler;Landroidx/media3/exoplayer/drm/q;)V
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->d:Landroidx/media3/exoplayer/drm/q$a;

    .line 9
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/drm/q$a;->g(Landroid/os/Handler;Landroidx/media3/exoplayer/drm/q;)V

    .line 12
    return-void
.end method

.method protected e0()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected final f0()Landroidx/media3/exoplayer/analytics/j4;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->g:Landroidx/media3/exoplayer/analytics/j4;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    return-object v0
.end method

.method protected final g0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->b:Ljava/util/HashSet;

    .line 3
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    xor-int/lit8 v0, v0, 0x1

    .line 9
    return v0
.end method

.method protected final l0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->a:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    xor-int/lit8 v0, v0, 0x1

    .line 9
    return v0
.end method

.method protected abstract o0(Landroidx/media3/datasource/m1;)V
    .param p1    # Landroidx/media3/datasource/m1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
.end method

.method protected final p0(Landroidx/media3/common/o4;)V
    .locals 4

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/a;->f:Landroidx/media3/common/o4;

    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->a:Ljava/util/ArrayList;

    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v1, :cond_0

    .line 12
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v3

    .line 16
    add-int/lit8 v2, v2, 0x1

    .line 18
    check-cast v3, Landroidx/media3/exoplayer/source/s0$c;

    .line 20
    invoke-interface {v3, p0, p1}, Landroidx/media3/exoplayer/source/s0$c;->G(Landroidx/media3/exoplayer/source/s0;Landroidx/media3/common/o4;)V

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method protected abstract q0()V
.end method

.method protected final r0(Landroidx/media3/exoplayer/analytics/j4;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/a;->g:Landroidx/media3/exoplayer/analytics/j4;

    .line 3
    return-void
.end method

.method public final s(Landroidx/media3/exoplayer/source/s0$c;)V
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->a:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->a:Ljava/util/ArrayList;

    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    const/4 p1, 0x0

    .line 15
    iput-object p1, p0, Landroidx/media3/exoplayer/source/a;->e:Landroid/os/Looper;

    .line 17
    iput-object p1, p0, Landroidx/media3/exoplayer/source/a;->f:Landroidx/media3/common/o4;

    .line 19
    iput-object p1, p0, Landroidx/media3/exoplayer/source/a;->g:Landroidx/media3/exoplayer/analytics/j4;

    .line 21
    iget-object p1, p0, Landroidx/media3/exoplayer/source/a;->b:Ljava/util/HashSet;

    .line 23
    invoke-virtual {p1}, Ljava/util/HashSet;->clear()V

    .line 26
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/a;->q0()V

    .line 29
    return-void

    .line 30
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/a;->P(Landroidx/media3/exoplayer/source/s0$c;)V

    .line 33
    return-void
.end method

.method public final z(Landroidx/media3/exoplayer/source/a1;)V
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->c:Landroidx/media3/exoplayer/source/a1$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/a1$a;->A(Landroidx/media3/exoplayer/source/a1;)V

    .line 6
    return-void
.end method
