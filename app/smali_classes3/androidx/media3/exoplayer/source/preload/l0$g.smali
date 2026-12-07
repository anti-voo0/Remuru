.class Landroidx/media3/exoplayer/source/preload/l0$g;
.super Ljava/lang/Thread;
.source "PreCacheHelper.java"

# interfaces
.implements Landroidx/media3/exoplayer/offline/u$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/preload/l0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "g"
.end annotation


# instance fields
.field private final a:Landroidx/media3/exoplayer/offline/u;

.field private final b:Z

.field private final c:I

.field private d:Landroidx/media3/exoplayer/source/preload/l0$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private volatile e:Z

.field private volatile f:Ljava/io/IOException;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private volatile g:J

.field private volatile h:J

.field private volatile i:F


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/offline/u;ZILandroidx/media3/exoplayer/source/preload/l0$b;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->a:Landroidx/media3/exoplayer/offline/u;

    .line 4
    iput-boolean p2, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->b:Z

    .line 5
    iput p3, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->c:I

    .line 6
    iput-object p4, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->d:Landroidx/media3/exoplayer/source/preload/l0$b;

    const-wide/16 p1, -0x1

    .line 7
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->g:J

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/offline/u;ZILandroidx/media3/exoplayer/source/preload/l0$b;Landroidx/media3/exoplayer/source/preload/l0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/source/preload/l0$g;-><init>(Landroidx/media3/exoplayer/offline/u;ZILandroidx/media3/exoplayer/source/preload/l0$b;)V

    return-void
.end method

.method static synthetic b(Landroidx/media3/exoplayer/source/preload/l0$g;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->g:J

    .line 3
    return-wide v0
.end method

.method static synthetic c(Landroidx/media3/exoplayer/source/preload/l0$g;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->h:J

    .line 3
    return-wide v0
.end method

.method static synthetic d(Landroidx/media3/exoplayer/source/preload/l0$g;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->i:F

    .line 3
    return p0
.end method

.method static synthetic e(Landroidx/media3/exoplayer/source/preload/l0$g;)Ljava/io/IOException;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->f:Ljava/io/IOException;

    .line 3
    return-object p0
.end method

.method static synthetic f(Landroidx/media3/exoplayer/source/preload/l0$g;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->b:Z

    .line 3
    return p0
.end method

.method private static h(I)I
    .locals 1

    .prologue
    .line 1
    add-int/lit8 p0, p0, -0x1

    .line 3
    mul-int/lit16 p0, p0, 0x3e8

    .line 5
    const/16 v0, 0x1388

    .line 7
    invoke-static {p0, v0}, Ljava/lang/Math;->min(II)I

    .line 10
    move-result p0

    .line 11
    return p0
.end method


# virtual methods
.method public a(JJF)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->g:J

    .line 3
    iput-wide p3, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->h:J

    .line 5
    iput p5, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->i:F

    .line 7
    iget-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->d:Landroidx/media3/exoplayer/source/preload/l0$b;

    .line 9
    if-eqz p1, :cond_0

    .line 11
    invoke-virtual {p1, p0}, Landroidx/media3/exoplayer/source/preload/l0$b;->n(Landroidx/media3/exoplayer/source/preload/l0$g;)V

    .line 14
    :cond_0
    return-void
.end method

.method public g()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->d:Landroidx/media3/exoplayer/source/preload/l0$b;

    .line 4
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->e:Z

    .line 6
    if-nez v0, :cond_0

    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->e:Z

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->a:Landroidx/media3/exoplayer/offline/u;

    .line 13
    invoke-interface {v0}, Landroidx/media3/exoplayer/offline/u;->cancel()V

    .line 16
    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V

    .line 19
    :cond_0
    return-void
.end method

.method public run()V
    .locals 7

    .prologue
    .line 1
    :try_start_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->b:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->a:Landroidx/media3/exoplayer/offline/u;

    .line 7
    invoke-interface {v0}, Landroidx/media3/exoplayer/offline/u;->remove()V

    .line 10
    goto :goto_2

    .line 11
    :catch_0
    move-exception v0

    .line 12
    goto :goto_1

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    const-wide/16 v1, -0x1

    .line 16
    move v3, v0

    .line 17
    :cond_1
    :goto_0
    iget-boolean v4, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->e:Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    if-nez v4, :cond_4

    .line 21
    :try_start_1
    iget-object v4, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->a:Landroidx/media3/exoplayer/offline/u;

    .line 23
    invoke-interface {v4, p0}, Landroidx/media3/exoplayer/offline/u;->a(Landroidx/media3/exoplayer/offline/u$a;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_3

    .line 26
    goto :goto_2

    .line 27
    :catch_1
    move-exception v4

    .line 28
    :try_start_2
    iget-boolean v5, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->e:Z

    .line 30
    if-nez v5, :cond_1

    .line 32
    iget-wide v5, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->h:J

    .line 34
    cmp-long v5, v5, v1

    .line 36
    if-eqz v5, :cond_2

    .line 38
    iget-wide v1, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->h:J

    .line 40
    move v3, v0

    .line 41
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 43
    iget v5, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->c:I

    .line 45
    if-gt v3, v5, :cond_3

    .line 47
    invoke-static {v3}, Landroidx/media3/exoplayer/source/preload/l0$g;->h(I)I

    .line 50
    move-result v4

    .line 51
    int-to-long v4, v4

    .line 52
    invoke-static {v4, v5}, Ljava/lang/Thread;->sleep(J)V

    .line 55
    goto :goto_0

    .line 56
    :cond_3
    throw v4
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 57
    :goto_1
    iput-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->f:Ljava/io/IOException;

    .line 59
    goto :goto_2

    .line 60
    :catch_2
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 67
    :catch_3
    :cond_4
    :goto_2
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$g;->d:Landroidx/media3/exoplayer/source/preload/l0$b;

    .line 69
    if-eqz v0, :cond_5

    .line 71
    invoke-virtual {v0, p0}, Landroidx/media3/exoplayer/source/preload/l0$b;->o(Landroidx/media3/exoplayer/source/preload/l0$g;)V

    .line 74
    :cond_5
    return-void
.end method
