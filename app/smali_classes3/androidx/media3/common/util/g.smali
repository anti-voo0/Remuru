.class public final Landroidx/media3/common/util/g;
.super Ljava/lang/Object;
.source "BackgroundThreadStateHandler.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/util/g$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private final a:Landroidx/media3/common/util/x;

.field private final b:Landroidx/media3/common/util/x;

.field private final c:Landroidx/media3/common/util/g$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/common/util/g$a<",
            "TT;>;"
        }
    .end annotation
.end field

.field private d:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field private e:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field private f:I


# direct methods
.method public constructor <init>(Ljava/lang/Object;Landroid/os/Looper;Landroid/os/Looper;Landroidx/media3/common/util/k;Landroidx/media3/common/util/g$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Landroid/os/Looper;",
            "Landroid/os/Looper;",
            "Landroidx/media3/common/util/k;",
            "Landroidx/media3/common/util/g$a<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-interface {p4, p2, v0}, Landroidx/media3/common/util/k;->c(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroidx/media3/common/util/x;

    .line 8
    move-result-object p2

    .line 9
    iput-object p2, p0, Landroidx/media3/common/util/g;->a:Landroidx/media3/common/util/x;

    .line 11
    invoke-interface {p4, p3, v0}, Landroidx/media3/common/util/k;->c(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroidx/media3/common/util/x;

    .line 14
    move-result-object p2

    .line 15
    iput-object p2, p0, Landroidx/media3/common/util/g;->b:Landroidx/media3/common/util/x;

    .line 17
    iput-object p1, p0, Landroidx/media3/common/util/g;->d:Ljava/lang/Object;

    .line 19
    iput-object p1, p0, Landroidx/media3/common/util/g;->e:Ljava/lang/Object;

    .line 21
    iput-object p5, p0, Landroidx/media3/common/util/g;->c:Landroidx/media3/common/util/g$a;

    .line 23
    return-void
.end method

.method public static synthetic a(Landroidx/media3/common/util/g;Lcom/google/common/base/t;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/g;->e:Ljava/lang/Object;

    .line 3
    invoke-interface {p1, v0}, Lcom/google/common/base/t;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, Landroidx/media3/common/util/g;->e:Ljava/lang/Object;

    .line 9
    new-instance v0, Landroidx/media3/common/util/f;

    .line 11
    invoke-direct {v0, p0, p1}, Landroidx/media3/common/util/f;-><init>(Landroidx/media3/common/util/g;Ljava/lang/Object;)V

    .line 14
    invoke-direct {p0, v0}, Landroidx/media3/common/util/g;->f(Ljava/lang/Runnable;)V

    .line 17
    return-void
.end method

.method public static synthetic b(Landroidx/media3/common/util/g;Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/util/g;->f:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-direct {p0, p1}, Landroidx/media3/common/util/g;->i(Ljava/lang/Object;)V

    .line 8
    :cond_0
    return-void
.end method

.method public static synthetic c(Landroidx/media3/common/util/g;Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/util/g;->f:I

    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 5
    iput v0, p0, Landroidx/media3/common/util/g;->f:I

    .line 7
    if-nez v0, :cond_0

    .line 9
    invoke-direct {p0, p1}, Landroidx/media3/common/util/g;->i(Ljava/lang/Object;)V

    .line 12
    :cond_0
    return-void
.end method

.method private f(Ljava/lang/Runnable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/g;->b:Landroidx/media3/common/util/x;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/util/x;->k()Landroid/os/Looper;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->isAlive()Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    return-void

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/media3/common/util/g;->b:Landroidx/media3/common/util/x;

    .line 20
    invoke-interface {v0, p1}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 23
    return-void
.end method

.method private i(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/g;->d:Ljava/lang/Object;

    .line 3
    iput-object p1, p0, Landroidx/media3/common/util/g;->d:Ljava/lang/Object;

    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 11
    iget-object v1, p0, Landroidx/media3/common/util/g;->c:Landroidx/media3/common/util/g$a;

    .line 13
    invoke-interface {v1, v0, p1}, Landroidx/media3/common/util/g$a;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 16
    :cond_0
    return-void
.end method


# virtual methods
.method public d()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/common/util/g;->b:Landroidx/media3/common/util/x;

    .line 7
    invoke-interface {v1}, Landroidx/media3/common/util/x;->k()Landroid/os/Looper;

    .line 10
    move-result-object v1

    .line 11
    if-ne v0, v1, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/media3/common/util/g;->d:Ljava/lang/Object;

    .line 15
    return-object v0

    .line 16
    :cond_0
    iget-object v1, p0, Landroidx/media3/common/util/g;->a:Landroidx/media3/common/util/x;

    .line 18
    invoke-interface {v1}, Landroidx/media3/common/util/x;->k()Landroid/os/Looper;

    .line 21
    move-result-object v1

    .line 22
    if-ne v0, v1, :cond_1

    .line 24
    const/4 v0, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 30
    iget-object v0, p0, Landroidx/media3/common/util/g;->e:Ljava/lang/Object;

    .line 32
    return-object v0
.end method

.method public e(Ljava/lang/Runnable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/g;->a:Landroidx/media3/common/util/x;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/util/x;->k()Landroid/os/Looper;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->isAlive()Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    return-void

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/media3/common/util/g;->a:Landroidx/media3/common/util/x;

    .line 20
    invoke-interface {v0, p1}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 23
    return-void
.end method

.method public g(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/util/g;->e:Ljava/lang/Object;

    .line 3
    new-instance v0, Landroidx/media3/common/util/e;

    .line 5
    invoke-direct {v0, p0, p1}, Landroidx/media3/common/util/e;-><init>(Landroidx/media3/common/util/g;Ljava/lang/Object;)V

    .line 8
    invoke-direct {p0, v0}, Landroidx/media3/common/util/g;->f(Ljava/lang/Runnable;)V

    .line 11
    return-void
.end method

.method public h(Lcom/google/common/base/t;Lcom/google/common/base/t;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/base/t<",
            "TT;TT;>;",
            "Lcom/google/common/base/t<",
            "TT;TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/common/util/g;->b:Landroidx/media3/common/util/x;

    .line 7
    invoke-interface {v1}, Landroidx/media3/common/util/x;->k()Landroid/os/Looper;

    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x1

    .line 12
    if-ne v0, v1, :cond_0

    .line 14
    move v0, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 20
    iget v0, p0, Landroidx/media3/common/util/g;->f:I

    .line 22
    add-int/2addr v0, v2

    .line 23
    iput v0, p0, Landroidx/media3/common/util/g;->f:I

    .line 25
    new-instance v0, Landroidx/media3/common/util/d;

    .line 27
    invoke-direct {v0, p0, p2}, Landroidx/media3/common/util/d;-><init>(Landroidx/media3/common/util/g;Lcom/google/common/base/t;)V

    .line 30
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/g;->e(Ljava/lang/Runnable;)V

    .line 33
    iget-object p2, p0, Landroidx/media3/common/util/g;->d:Ljava/lang/Object;

    .line 35
    invoke-interface {p1, p2}, Lcom/google/common/base/t;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    move-result-object p1

    .line 39
    invoke-direct {p0, p1}, Landroidx/media3/common/util/g;->i(Ljava/lang/Object;)V

    .line 42
    return-void
.end method
