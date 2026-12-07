.class final Landroidx/media3/exoplayer/v2$g;
.super Ljava/lang/Object;
.source "ExoPlayerImpl.java"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x22
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/v2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "g"
.end annotation


# instance fields
.field private final a:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Ljava/util/function/IntConsumer;

.field final synthetic c:Landroidx/media3/exoplayer/v2;


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/v2;Landroid/content/Context;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 2
    iput-object p1, p0, Landroidx/media3/exoplayer/v2$g;->c:Landroidx/media3/exoplayer/v2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Landroidx/media3/exoplayer/v2$g;->a:Ljava/lang/ref/WeakReference;

    .line 4
    new-instance v0, Landroidx/media3/exoplayer/j3;

    invoke-direct {v0, p0}, Landroidx/media3/exoplayer/j3;-><init>(Landroidx/media3/exoplayer/v2$g;)V

    iput-object v0, p0, Landroidx/media3/exoplayer/v2$g;->b:Ljava/util/function/IntConsumer;

    .line 5
    invoke-static {p1}, Landroidx/media3/exoplayer/v2;->d4(Landroidx/media3/exoplayer/v2;)Landroidx/media3/common/util/k;

    move-result-object v1

    invoke-static {p1}, Landroidx/media3/exoplayer/v2;->c4(Landroidx/media3/exoplayer/v2;)Landroid/os/Looper;

    move-result-object p1

    const/4 v2, 0x0

    invoke-interface {v1, p1, v2}, Landroidx/media3/common/util/k;->c(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroidx/media3/common/util/x;

    move-result-object p1

    .line 6
    new-instance v1, Landroidx/media3/exoplayer/k3;

    invoke-direct {v1, p1}, Landroidx/media3/exoplayer/k3;-><init>(Landroidx/media3/common/util/x;)V

    invoke-static {p2, v1, v0}, Landroidx/media3/exoplayer/h3;->a(Landroid/content/Context;Ljava/util/concurrent/Executor;Ljava/util/function/IntConsumer;)V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/v2;Landroid/content/Context;Landroidx/media3/exoplayer/v2$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/v2$g;-><init>(Landroidx/media3/exoplayer/v2;Landroid/content/Context;)V

    return-void
.end method

.method public static synthetic a(Landroidx/media3/exoplayer/v2$g;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/v2$g;->c(I)V

    .line 4
    return-void
.end method

.method static synthetic b(Landroidx/media3/exoplayer/v2$g;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/v2$g;->d()V

    .line 4
    return-void
.end method

.method private c(I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$g;->c:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->e4(Landroidx/media3/exoplayer/v2;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$g;->c:Landroidx/media3/exoplayer/v2;

    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    move-result-object p1

    .line 16
    const/4 v1, 0x1

    .line 17
    const/16 v2, 0x13

    .line 19
    invoke-static {v0, v1, v2, p1}, Landroidx/media3/exoplayer/v2;->f4(Landroidx/media3/exoplayer/v2;IILjava/lang/Object;)V

    .line 22
    return-void
.end method

.method private d()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$g;->a:Ljava/lang/ref/WeakReference;

    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/content/Context;

    .line 9
    if-nez v0, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/v2$g;->b:Ljava/util/function/IntConsumer;

    .line 14
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/i3;->a(Landroid/content/Context;Ljava/util/function/IntConsumer;)V

    .line 17
    return-void
.end method
