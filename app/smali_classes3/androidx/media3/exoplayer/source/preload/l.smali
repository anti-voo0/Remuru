.class public abstract Landroidx/media3/exoplayer/source/preload/l;
.super Ljava/lang/Object;
.source "BasePreloadManager.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/preload/l$c;,
        Landroidx/media3/exoplayer/source/preload/l$b;,
        Landroidx/media3/exoplayer/source/preload/l$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "PreloadStatusT:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private final a:Ljava/lang/Object;

.field protected final b:Landroidx/media3/exoplayer/source/preload/g1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/exoplayer/source/preload/g1<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final c:Landroidx/media3/exoplayer/source/preload/h1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/exoplayer/source/preload/h1<",
            "TT;TPreloadStatusT;>;"
        }
    .end annotation
.end field

.field private final d:Landroidx/media3/exoplayer/source/s0$a;

.field private final e:Landroidx/media3/common/util/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/common/util/b0<",
            "Landroidx/media3/exoplayer/source/preload/v0;",
            ">;"
        }
    .end annotation
.end field

.field private final f:Landroidx/media3/exoplayer/source/preload/l$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/exoplayer/source/preload/l<",
            "TT;TPreloadStatusT;>.c;"
        }
    .end annotation
.end field

.field private final g:Landroid/os/Handler;

.field private final h:Ljava/util/List;
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/source/preload/l<",
            "TT;TPreloadStatusT;>.b;>;"
        }
    .end annotation
.end field

.field private i:I
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation
.end field

.field private j:I
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation
.end field

.field private k:Ljava/lang/Object;
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TPreloadStatusT;"
        }
    .end annotation
.end field


# direct methods
.method protected constructor <init>(Landroidx/media3/exoplayer/source/preload/g1;Landroidx/media3/exoplayer/source/preload/h1;Landroidx/media3/exoplayer/source/s0$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/preload/g1<",
            "TT;>;",
            "Landroidx/media3/exoplayer/source/preload/h1<",
            "TT;TPreloadStatusT;>;",
            "Landroidx/media3/exoplayer/source/s0$a;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->a:Ljava/lang/Object;

    .line 11
    invoke-static {}, Landroidx/media3/common/util/r1;->L()Landroid/os/Handler;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->g:Landroid/os/Handler;

    .line 17
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l;->b:Landroidx/media3/exoplayer/source/preload/g1;

    .line 19
    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/l;->c:Landroidx/media3/exoplayer/source/preload/h1;

    .line 21
    iput-object p3, p0, Landroidx/media3/exoplayer/source/preload/l;->d:Landroidx/media3/exoplayer/source/s0$a;

    .line 23
    new-instance p2, Landroidx/media3/common/util/b0;

    .line 25
    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 28
    move-result-object p3

    .line 29
    invoke-direct {p2, p3}, Landroidx/media3/common/util/b0;-><init>(Landroid/os/Looper;)V

    .line 32
    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/l;->e:Landroidx/media3/common/util/b0;

    .line 34
    new-instance p2, Landroidx/media3/exoplayer/source/preload/l$c;

    .line 36
    invoke-direct {p2, p0}, Landroidx/media3/exoplayer/source/preload/l$c;-><init>(Landroidx/media3/exoplayer/source/preload/l;)V

    .line 39
    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/l;->f:Landroidx/media3/exoplayer/source/preload/l$c;

    .line 41
    new-instance p2, Landroidx/media3/exoplayer/source/preload/c;

    .line 43
    invoke-direct {p2, p0}, Landroidx/media3/exoplayer/source/preload/c;-><init>(Landroidx/media3/exoplayer/source/preload/l;)V

    .line 46
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/source/preload/g1;->T0(Landroidx/media3/exoplayer/source/preload/g1$a;)V

    .line 49
    new-instance p1, Ljava/util/ArrayList;

    .line 51
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 54
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l;->h:Ljava/util/List;

    .line 56
    return-void
.end method

.method private A()Z
    .locals 3
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->h:Ljava/util/List;

    .line 3
    iget v1, p0, Landroidx/media3/exoplayer/source/preload/l;->i:I

    .line 5
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroidx/media3/exoplayer/source/preload/l$b;

    .line 11
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/preload/l$b;->c()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    const/4 v0, 0x0

    .line 18
    return v0

    .line 19
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l;->c:Landroidx/media3/exoplayer/source/preload/h1;

    .line 21
    iget-object v2, v0, Landroidx/media3/exoplayer/source/preload/l$b;->b:Ljava/lang/Object;

    .line 23
    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/source/preload/h1;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    move-result-object v1

    .line 27
    iput-object v1, p0, Landroidx/media3/exoplayer/source/preload/l;->k:Ljava/lang/Object;

    .line 29
    invoke-virtual {p0, v0, v1}, Landroidx/media3/exoplayer/source/preload/l;->I(Landroidx/media3/exoplayer/source/preload/l$b;Ljava/lang/Object;)V

    .line 32
    const/4 v0, 0x1

    .line 33
    return v0
.end method

.method private S()V
    .locals 2
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->h:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->h:Ljava/util/List;

    .line 8
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l;->f:Landroidx/media3/exoplayer/source/preload/l$c;

    .line 10
    invoke-virtual {v1}, Landroidx/media3/exoplayer/source/preload/l$c;->i()Ljava/util/Collection;

    .line 13
    move-result-object v1

    .line 14
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 17
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->h:Ljava/util/List;

    .line 19
    invoke-static {v0}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 22
    const/4 v0, 0x0

    .line 23
    iput v0, p0, Landroidx/media3/exoplayer/source/preload/l;->i:I

    .line 25
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->h:Ljava/util/List;

    .line 27
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 30
    move-result v0

    .line 31
    add-int/lit8 v0, v0, -0x1

    .line 33
    iput v0, p0, Landroidx/media3/exoplayer/source/preload/l;->j:I

    .line 35
    return-void
.end method

.method private U()V
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l;->g:Landroid/os/Handler;

    .line 7
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 10
    move-result-object v1

    .line 11
    if-ne v0, v1, :cond_0

    .line 13
    return-void

    .line 14
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 16
    const-string v1, "Preload manager is accessed on the wrong thread."

    .line 18
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    throw v0
.end method

.method public static synthetic a(Landroidx/media3/exoplayer/source/preload/l;Landroidx/media3/exoplayer/source/s0;Lcom/google/common/base/k0;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/preload/l;->w(Landroidx/media3/exoplayer/source/s0;)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-interface {p2, p1}, Lcom/google/common/base/k0;->apply(Ljava/lang/Object;)Z

    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_1

    .line 14
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/l;->z()V

    .line 17
    :cond_1
    :goto_0
    return-void
.end method

.method public static synthetic b(Landroidx/media3/exoplayer/source/preload/PreloadException;Landroidx/media3/exoplayer/source/preload/v0;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    return-void
.end method

.method public static c(Landroidx/media3/exoplayer/source/preload/l;Landroidx/media3/common/z0;Lcom/google/common/base/k0;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/preload/l;->v(Landroidx/media3/common/z0;)Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l;->f:Landroidx/media3/exoplayer/source/preload/l$c;

    .line 10
    invoke-virtual {v1, p1}, Landroidx/media3/exoplayer/source/preload/l$c;->c(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/preload/l$b;

    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-interface {p2, v0}, Lcom/google/common/base/k0;->apply(Ljava/lang/Object;)Z

    .line 20
    move-result p2

    .line 21
    if-eqz p2, :cond_1

    .line 23
    iget-object p2, p0, Landroidx/media3/exoplayer/source/preload/l;->e:Landroidx/media3/common/util/b0;

    .line 25
    new-instance v0, Landroidx/media3/exoplayer/source/preload/i;

    .line 27
    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/source/preload/i;-><init>(Landroidx/media3/exoplayer/source/preload/l$b;)V

    .line 30
    const/4 p1, -0x1

    .line 31
    invoke-virtual {p2, p1, v0}, Landroidx/media3/common/util/b0;->p(ILandroidx/media3/common/util/b0$a;)V

    .line 34
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/l;->z()V

    .line 37
    :cond_1
    :goto_0
    return-void
.end method

.method public static synthetic d(Landroidx/media3/exoplayer/source/preload/l$b;Landroidx/media3/exoplayer/source/preload/v0;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/l$b;->a:Landroidx/media3/common/z0;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    return-void
.end method

.method public static e(Landroidx/media3/exoplayer/source/preload/l;Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/preload/l;->v(Landroidx/media3/common/z0;)Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->f:Landroidx/media3/exoplayer/source/preload/l$c;

    .line 10
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/preload/l$c;->c(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/preload/l$b;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l;->f:Landroidx/media3/exoplayer/source/preload/l$c;

    .line 19
    invoke-virtual {v1, p1}, Landroidx/media3/exoplayer/source/preload/l$c;->f(Landroidx/media3/common/z0;)Z

    .line 22
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/source/preload/l$b;->e(Landroidx/media3/exoplayer/source/s0;)V

    .line 25
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/l;->f:Landroidx/media3/exoplayer/source/preload/l$c;

    .line 27
    invoke-virtual {p0, p1, p2, v0}, Landroidx/media3/exoplayer/source/preload/l$c;->e(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0;Landroidx/media3/exoplayer/source/preload/l$b;)V

    .line 30
    return-void
.end method

.method public static synthetic f(Landroidx/media3/exoplayer/source/preload/l$b;Landroidx/media3/exoplayer/source/preload/v0;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/l$b;->a:Landroidx/media3/common/z0;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    return-void
.end method

.method public static synthetic g(Landroidx/media3/exoplayer/source/preload/PreloadException;Landroidx/media3/exoplayer/source/preload/v0;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    return-void
.end method

.method public static h(Landroidx/media3/exoplayer/source/preload/l;Landroidx/media3/exoplayer/source/s0;Lcom/google/common/base/k0;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/preload/l;->w(Landroidx/media3/exoplayer/source/s0;)Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l;->f:Landroidx/media3/exoplayer/source/preload/l$c;

    .line 10
    invoke-virtual {v1, p1}, Landroidx/media3/exoplayer/source/preload/l$c;->d(Landroidx/media3/exoplayer/source/s0;)Landroidx/media3/exoplayer/source/preload/l$b;

    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-interface {p2, v0}, Lcom/google/common/base/k0;->apply(Ljava/lang/Object;)Z

    .line 20
    move-result p2

    .line 21
    if-eqz p2, :cond_1

    .line 23
    iget-object p2, p0, Landroidx/media3/exoplayer/source/preload/l;->e:Landroidx/media3/common/util/b0;

    .line 25
    new-instance v0, Landroidx/media3/exoplayer/source/preload/h;

    .line 27
    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/source/preload/h;-><init>(Landroidx/media3/exoplayer/source/preload/l$b;)V

    .line 30
    const/4 p1, -0x1

    .line 31
    invoke-virtual {p2, p1, v0}, Landroidx/media3/common/util/b0;->p(ILandroidx/media3/common/util/b0$a;)V

    .line 34
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/l;->z()V

    .line 37
    :cond_1
    :goto_0
    return-void
.end method

.method public static i(Landroidx/media3/exoplayer/source/preload/l;Landroidx/media3/common/z0;Lcom/google/common/base/k0;Landroidx/media3/exoplayer/source/preload/PreloadException;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/preload/l;->v(Landroidx/media3/common/z0;)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-interface {p2, p1}, Lcom/google/common/base/k0;->apply(Ljava/lang/Object;)Z

    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_1

    .line 14
    iget-object p1, p0, Landroidx/media3/exoplayer/source/preload/l;->e:Landroidx/media3/common/util/b0;

    .line 16
    new-instance p2, Landroidx/media3/exoplayer/source/preload/g;

    .line 18
    invoke-direct {p2, p3}, Landroidx/media3/exoplayer/source/preload/g;-><init>(Landroidx/media3/exoplayer/source/preload/PreloadException;)V

    .line 21
    const/4 p3, -0x1

    .line 22
    invoke-virtual {p1, p3, p2}, Landroidx/media3/common/util/b0;->p(ILandroidx/media3/common/util/b0$a;)V

    .line 25
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/l;->z()V

    .line 28
    :cond_1
    :goto_0
    return-void
.end method

.method public static j(Landroidx/media3/exoplayer/source/preload/l;Landroidx/media3/exoplayer/source/s0;Lcom/google/common/base/k0;Landroidx/media3/exoplayer/source/preload/PreloadException;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/preload/l;->w(Landroidx/media3/exoplayer/source/s0;)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-interface {p2, p1}, Lcom/google/common/base/k0;->apply(Ljava/lang/Object;)Z

    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_1

    .line 14
    iget-object p1, p0, Landroidx/media3/exoplayer/source/preload/l;->e:Landroidx/media3/common/util/b0;

    .line 16
    new-instance p2, Landroidx/media3/exoplayer/source/preload/f;

    .line 18
    invoke-direct {p2, p3}, Landroidx/media3/exoplayer/source/preload/f;-><init>(Landroidx/media3/exoplayer/source/preload/PreloadException;)V

    .line 21
    const/4 p3, -0x1

    .line 22
    invoke-virtual {p1, p3, p2}, Landroidx/media3/common/util/b0;->p(ILandroidx/media3/common/util/b0$a;)V

    .line 25
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/l;->z()V

    .line 28
    :cond_1
    :goto_0
    return-void
.end method

.method private r()Landroidx/media3/exoplayer/source/preload/l$b;
    .locals 2
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/media3/exoplayer/source/preload/l<",
            "TT;TPreloadStatusT;>.b;"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/source/preload/l;->i:I

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l;->h:Ljava/util/List;

    .line 5
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 8
    move-result v1

    .line 9
    if-lt v0, v1, :cond_0

    .line 11
    const/4 v0, 0x0

    .line 12
    return-object v0

    .line 13
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->h:Ljava/util/List;

    .line 15
    iget v1, p0, Landroidx/media3/exoplayer/source/preload/l;->i:I

    .line 17
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroidx/media3/exoplayer/source/preload/l$b;

    .line 23
    return-object v0
.end method

.method private y(Landroidx/media3/exoplayer/source/preload/l$b;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/preload/l<",
            "TT;TPreloadStatusT;>.b;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->a:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/l;->r()Landroidx/media3/exoplayer/source/preload/l$b;

    .line 7
    move-result-object v1

    .line 8
    if-ne p1, v1, :cond_0

    .line 10
    const/4 p1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    monitor-exit v0

    .line 14
    return p1

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw p1
.end method

.method private z()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->a:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :cond_0
    :try_start_0
    iget v1, p0, Landroidx/media3/exoplayer/source/preload/l;->i:I

    .line 6
    add-int/lit8 v1, v1, 0x1

    .line 8
    iput v1, p0, Landroidx/media3/exoplayer/source/preload/l;->i:I

    .line 10
    iget-object v2, p0, Landroidx/media3/exoplayer/source/preload/l;->h:Ljava/util/List;

    .line 12
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 15
    move-result v2

    .line 16
    if-ge v1, v2, :cond_1

    .line 18
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/l;->A()Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    :goto_0
    monitor-exit v0

    .line 28
    return-void

    .line 29
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    throw v1
.end method


# virtual methods
.method protected final B(Landroidx/media3/common/z0;Lcom/google/common/base/k0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/z0;",
            "Lcom/google/common/base/k0<",
            "TPreloadStatusT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->g:Landroid/os/Handler;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/source/preload/k;

    .line 5
    invoke-direct {v1, p0, p1, p2}, Landroidx/media3/exoplayer/source/preload/k;-><init>(Landroidx/media3/exoplayer/source/preload/l;Landroidx/media3/common/z0;Lcom/google/common/base/k0;)V

    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    return-void
.end method

.method protected final C(Landroidx/media3/exoplayer/source/s0;Lcom/google/common/base/k0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/s0;",
            "Lcom/google/common/base/k0<",
            "TPreloadStatusT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->g:Landroid/os/Handler;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/source/preload/b;

    .line 5
    invoke-direct {v1, p0, p1, p2}, Landroidx/media3/exoplayer/source/preload/b;-><init>(Landroidx/media3/exoplayer/source/preload/l;Landroidx/media3/exoplayer/source/s0;Lcom/google/common/base/k0;)V

    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    return-void
.end method

.method protected final D(Landroidx/media3/exoplayer/source/preload/PreloadException;Landroidx/media3/common/z0;Lcom/google/common/base/k0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/preload/PreloadException;",
            "Landroidx/media3/common/z0;",
            "Lcom/google/common/base/k0<",
            "TPreloadStatusT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->g:Landroid/os/Handler;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/source/preload/d;

    .line 5
    invoke-direct {v1, p0, p2, p3, p1}, Landroidx/media3/exoplayer/source/preload/d;-><init>(Landroidx/media3/exoplayer/source/preload/l;Landroidx/media3/common/z0;Lcom/google/common/base/k0;Landroidx/media3/exoplayer/source/preload/PreloadException;)V

    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    return-void
.end method

.method protected final E(Landroidx/media3/exoplayer/source/preload/PreloadException;Landroidx/media3/exoplayer/source/s0;Lcom/google/common/base/k0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/preload/PreloadException;",
            "Landroidx/media3/exoplayer/source/s0;",
            "Lcom/google/common/base/k0<",
            "TPreloadStatusT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->g:Landroid/os/Handler;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/source/preload/j;

    .line 5
    invoke-direct {v1, p0, p2, p3, p1}, Landroidx/media3/exoplayer/source/preload/j;-><init>(Landroidx/media3/exoplayer/source/preload/l;Landroidx/media3/exoplayer/source/s0;Lcom/google/common/base/k0;Landroidx/media3/exoplayer/source/preload/PreloadException;)V

    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    return-void
.end method

.method protected final F(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->g:Landroid/os/Handler;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/source/preload/e;

    .line 5
    invoke-direct {v1, p0, p1, p2}, Landroidx/media3/exoplayer/source/preload/e;-><init>(Landroidx/media3/exoplayer/source/preload/l;Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0;)V

    .line 8
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->a2(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    .line 11
    return-void
.end method

.method protected final G(Landroidx/media3/exoplayer/source/s0;Lcom/google/common/base/k0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/s0;",
            "Lcom/google/common/base/k0<",
            "TPreloadStatusT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->g:Landroid/os/Handler;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/source/preload/a;

    .line 5
    invoke-direct {v1, p0, p1, p2}, Landroidx/media3/exoplayer/source/preload/a;-><init>(Landroidx/media3/exoplayer/source/preload/l;Landroidx/media3/exoplayer/source/s0;Lcom/google/common/base/k0;)V

    .line 8
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->a2(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    .line 11
    return-void
.end method

.method protected final H()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->a:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Landroidx/media3/exoplayer/source/preload/l;->j:I

    .line 6
    add-int/lit8 v1, v1, -0x1

    .line 8
    iput v1, p0, Landroidx/media3/exoplayer/source/preload/l;->j:I

    .line 10
    monitor-exit v0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    throw v1
.end method

.method protected abstract I(Landroidx/media3/exoplayer/source/preload/l$b;Ljava/lang/Object;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/preload/l<",
            "TT;TPreloadStatusT;>.b;TPreloadStatusT;)V"
        }
    .end annotation
.end method

.method public final J()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/preload/l;->R()V

    .line 4
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/preload/l;->K()V

    .line 7
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/preload/l;->p()V

    .line 10
    return-void
.end method

.method protected K()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected L(Landroidx/media3/exoplayer/source/preload/l$b;)V
    .locals 0
    .annotation build Landroidx/annotation/i;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/preload/l<",
            "TT;TPreloadStatusT;>.b;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/preload/l$b;->d()V

    .line 4
    return-void
.end method

.method public final M(Landroidx/media3/common/z0;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->f:Landroidx/media3/exoplayer/source/preload/l$c;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/preload/l$c;->c(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/preload/l$b;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/source/preload/l;->L(Landroidx/media3/exoplayer/source/preload/l$b;)V

    .line 12
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l;->f:Landroidx/media3/exoplayer/source/preload/l$c;

    .line 14
    invoke-virtual {v1, p1}, Landroidx/media3/exoplayer/source/preload/l$c;->f(Landroidx/media3/common/z0;)Z

    .line 17
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/preload/l;->y(Landroidx/media3/exoplayer/source/preload/l$b;)Z

    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 23
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/l;->z()V

    .line 26
    :cond_0
    const/4 p1, 0x1

    .line 27
    return p1

    .line 28
    :cond_1
    const/4 p1, 0x0

    .line 29
    return p1
.end method

.method public final N(Landroidx/media3/exoplayer/source/s0;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->f:Landroidx/media3/exoplayer/source/preload/l$c;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/preload/l$c;->d(Landroidx/media3/exoplayer/source/s0;)Landroidx/media3/exoplayer/source/preload/l$b;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/source/preload/l;->L(Landroidx/media3/exoplayer/source/preload/l$b;)V

    .line 12
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l;->f:Landroidx/media3/exoplayer/source/preload/l$c;

    .line 14
    invoke-virtual {v1, p1}, Landroidx/media3/exoplayer/source/preload/l$c;->g(Landroidx/media3/exoplayer/source/s0;)Z

    .line 17
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/preload/l;->y(Landroidx/media3/exoplayer/source/preload/l$b;)Z

    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 23
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/l;->z()V

    .line 26
    :cond_0
    const/4 p1, 0x1

    .line 27
    return p1

    .line 28
    :cond_1
    const/4 p1, 0x0

    .line 29
    return p1
.end method

.method public O(Landroidx/media3/exoplayer/source/preload/v0;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/l;->U()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->e:Landroidx/media3/common/util/b0;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/common/util/b0;->o(Ljava/lang/Object;)V

    .line 9
    return-void
.end method

.method public final P(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/z0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    move-result-object p1

    .line 5
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/media3/common/z0;

    .line 17
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l;->f:Landroidx/media3/exoplayer/source/preload/l$c;

    .line 19
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/source/preload/l$c;->c(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/preload/l$b;

    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_0

    .line 25
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/source/preload/l;->L(Landroidx/media3/exoplayer/source/preload/l$b;)V

    .line 28
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l;->f:Landroidx/media3/exoplayer/source/preload/l$c;

    .line 30
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/source/preload/l$c;->f(Landroidx/media3/common/z0;)Z

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget-object p1, p0, Landroidx/media3/exoplayer/source/preload/l;->a:Ljava/lang/Object;

    .line 36
    monitor-enter p1

    .line 37
    :try_start_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/l;->r()Landroidx/media3/exoplayer/source/preload/l$b;

    .line 40
    move-result-object v0

    .line 41
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    if-eqz v0, :cond_2

    .line 44
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/preload/l$b;->c()Z

    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_2

    .line 50
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/l;->z()V

    .line 53
    :cond_2
    return-void

    .line 54
    :catchall_0
    move-exception v0

    .line 55
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 56
    throw v0
.end method

.method public final Q(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/source/s0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    move-result-object p1

    .line 5
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/media3/exoplayer/source/s0;

    .line 17
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l;->f:Landroidx/media3/exoplayer/source/preload/l$c;

    .line 19
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/source/preload/l$c;->d(Landroidx/media3/exoplayer/source/s0;)Landroidx/media3/exoplayer/source/preload/l$b;

    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_0

    .line 25
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/source/preload/l;->L(Landroidx/media3/exoplayer/source/preload/l$b;)V

    .line 28
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l;->f:Landroidx/media3/exoplayer/source/preload/l$c;

    .line 30
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/source/preload/l$c;->g(Landroidx/media3/exoplayer/source/s0;)Z

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget-object p1, p0, Landroidx/media3/exoplayer/source/preload/l;->a:Ljava/lang/Object;

    .line 36
    monitor-enter p1

    .line 37
    :try_start_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/l;->r()Landroidx/media3/exoplayer/source/preload/l$b;

    .line 40
    move-result-object v0

    .line 41
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    if-eqz v0, :cond_2

    .line 44
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/preload/l$b;->c()Z

    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_2

    .line 50
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/l;->z()V

    .line 53
    :cond_2
    return-void

    .line 54
    :catchall_0
    move-exception v0

    .line 55
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 56
    throw v0
.end method

.method public final R()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->f:Landroidx/media3/exoplayer/source/preload/l$c;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/preload/l$c;->i()Ljava/util/Collection;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroidx/media3/exoplayer/source/preload/l$b;

    .line 23
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/source/preload/l;->L(Landroidx/media3/exoplayer/source/preload/l$b;)V

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->f:Landroidx/media3/exoplayer/source/preload/l$c;

    .line 29
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/preload/l$c;->a()V

    .line 32
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->a:Ljava/lang/Object;

    .line 34
    monitor-enter v0

    .line 35
    :try_start_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/l;->S()V

    .line 38
    const/4 v1, 0x0

    .line 39
    iput-object v1, p0, Landroidx/media3/exoplayer/source/preload/l;->k:Ljava/lang/Object;

    .line 41
    monitor-exit v0

    .line 42
    return-void

    .line 43
    :catchall_0
    move-exception v1

    .line 44
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    throw v1
.end method

.method protected T()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final k(Landroidx/media3/common/z0;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/z0;",
            "TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->d:Landroidx/media3/exoplayer/source/s0$a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0$a;->h(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/s0;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/source/preload/l;->l(Landroidx/media3/exoplayer/source/s0;Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final l(Landroidx/media3/exoplayer/source/s0;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/s0;",
            "TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/media3/exoplayer/source/s0;->b()Landroidx/media3/common/z0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0, p1, p2}, Landroidx/media3/exoplayer/source/preload/l;->q(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0;Ljava/lang/Object;)Landroidx/media3/exoplayer/source/preload/l$b;

    .line 8
    move-result-object p1

    .line 9
    iget-object p2, p0, Landroidx/media3/exoplayer/source/preload/l;->f:Landroidx/media3/exoplayer/source/preload/l$c;

    .line 11
    iget-object v0, p1, Landroidx/media3/exoplayer/source/preload/l$b;->a:Landroidx/media3/common/z0;

    .line 13
    move-object v1, p1

    .line 14
    check-cast v1, Landroidx/media3/exoplayer/source/preload/p$f;

    .line 16
    invoke-virtual {v1}, Landroidx/media3/exoplayer/source/preload/p$f;->f()Landroidx/media3/exoplayer/source/preload/c1;

    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {p2, v0, v1, p1}, Landroidx/media3/exoplayer/source/preload/l$c;->e(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0;Landroidx/media3/exoplayer/source/preload/l$b;)V

    .line 23
    return-void
.end method

.method public m(Landroidx/media3/exoplayer/source/preload/v0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->e:Landroidx/media3/common/util/b0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/common/util/b0;->c(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final n(Ljava/util/List;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/z0;",
            ">;",
            "Ljava/util/List<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-ne v0, v1, :cond_0

    .line 12
    const/4 v0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v0, v2

    .line 15
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 18
    :goto_1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 21
    move-result v0

    .line 22
    if-ge v2, v0, :cond_1

    .line 24
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroidx/media3/common/z0;

    .line 30
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {p0, v0, v1}, Landroidx/media3/exoplayer/source/preload/l;->k(Landroidx/media3/common/z0;Ljava/lang/Object;)V

    .line 37
    add-int/lit8 v2, v2, 0x1

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/preload/l;->x()V

    .line 43
    return-void
.end method

.method public final o(Ljava/util/List;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/source/s0;",
            ">;",
            "Ljava/util/List<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-ne v0, v1, :cond_0

    .line 12
    const/4 v0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v0, v2

    .line 15
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 18
    :goto_1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 21
    move-result v0

    .line 22
    if-ge v2, v0, :cond_1

    .line 24
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroidx/media3/exoplayer/source/s0;

    .line 30
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {p0, v0, v1}, Landroidx/media3/exoplayer/source/preload/l;->l(Landroidx/media3/exoplayer/source/s0;Ljava/lang/Object;)V

    .line 37
    add-int/lit8 v2, v2, 0x1

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/preload/l;->x()V

    .line 43
    return-void
.end method

.method public p()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/l;->U()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->e:Landroidx/media3/common/util/b0;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/common/util/b0;->d()V

    .line 9
    return-void
.end method

.method protected abstract q(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0;Ljava/lang/Object;)Landroidx/media3/exoplayer/source/preload/l$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/z0;",
            "Landroidx/media3/exoplayer/source/s0;",
            "TT;)",
            "Landroidx/media3/exoplayer/source/preload/l<",
            "TT;TPreloadStatusT;>.b;"
        }
    .end annotation
.end method

.method public final s(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/s0;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->f:Landroidx/media3/exoplayer/source/preload/l$c;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/preload/l$c;->b(Landroidx/media3/common/z0;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 p1, 0x0

    .line 10
    return-object p1

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->f:Landroidx/media3/exoplayer/source/preload/l$c;

    .line 13
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/preload/l$c;->c(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/preload/l$b;

    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/preload/l$b;->b()Landroidx/media3/exoplayer/source/s0;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method protected t()Landroidx/media3/exoplayer/source/preload/l$b;
    .locals 3
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/media3/exoplayer/source/preload/l<",
            "TT;TPreloadStatusT;>.b;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->a:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Landroidx/media3/exoplayer/source/preload/l;->i:I

    .line 6
    iget v2, p0, Landroidx/media3/exoplayer/source/preload/l;->j:I

    .line 8
    if-lt v1, v2, :cond_0

    .line 10
    const/4 v1, 0x0

    .line 11
    monitor-exit v0

    .line 12
    return-object v1

    .line 13
    :catchall_0
    move-exception v1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l;->h:Ljava/util/List;

    .line 17
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroidx/media3/exoplayer/source/preload/l$b;

    .line 23
    monitor-exit v0

    .line 24
    return-object v1

    .line 25
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    throw v1
.end method

.method public final u()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->f:Landroidx/media3/exoplayer/source/preload/l$c;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/preload/l$c;->h()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method protected final v(Landroidx/media3/common/z0;)Ljava/lang/Object;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/z0;",
            ")TPreloadStatusT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->a:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/l;->r()Landroidx/media3/exoplayer/source/preload/l$b;

    .line 7
    move-result-object v1

    .line 8
    if-eqz v1, :cond_1

    .line 10
    iget-object v1, v1, Landroidx/media3/exoplayer/source/preload/l$b;->a:Landroidx/media3/common/z0;

    .line 12
    invoke-virtual {p1, v1}, Landroidx/media3/common/z0;->equals(Ljava/lang/Object;)Z

    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/source/preload/l;->k:Ljava/lang/Object;

    .line 21
    monitor-exit v0

    .line 22
    return-object p1

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 26
    monitor-exit v0

    .line 27
    return-object p1

    .line 28
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    throw p1
.end method

.method protected final w(Landroidx/media3/exoplayer/source/s0;)Ljava/lang/Object;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/s0;",
            ")TPreloadStatusT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->a:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/l;->r()Landroidx/media3/exoplayer/source/preload/l$b;

    .line 7
    move-result-object v1

    .line 8
    if-eqz v1, :cond_1

    .line 10
    invoke-virtual {v1}, Landroidx/media3/exoplayer/source/preload/l$b;->b()Landroidx/media3/exoplayer/source/s0;

    .line 13
    move-result-object v1

    .line 14
    if-eq p1, v1, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/source/preload/l;->k:Ljava/lang/Object;

    .line 19
    monitor-exit v0

    .line 20
    return-object p1

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 24
    monitor-exit v0

    .line 25
    return-object p1

    .line 26
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    throw p1
.end method

.method public final x()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->a:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/l;->S()V

    .line 7
    :goto_0
    iget v1, p0, Landroidx/media3/exoplayer/source/preload/l;->i:I

    .line 9
    iget-object v2, p0, Landroidx/media3/exoplayer/source/preload/l;->h:Ljava/util/List;

    .line 11
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 14
    move-result v2

    .line 15
    if-ge v1, v2, :cond_0

    .line 17
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/l;->A()Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_0

    .line 23
    iget v1, p0, Landroidx/media3/exoplayer/source/preload/l;->i:I

    .line 25
    add-int/lit8 v1, v1, 0x1

    .line 27
    iput v1, p0, Landroidx/media3/exoplayer/source/preload/l;->i:I

    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception v1

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    monitor-exit v0

    .line 33
    return-void

    .line 34
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    throw v1
.end method
