.class public final Landroidx/media3/exoplayer/a5$e;
.super Ljava/lang/Object;
.source "MetadataRetrieverInternal.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/a5;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/a5$e$c;,
        Landroidx/media3/exoplayer/a5$e$b;,
        Landroidx/media3/exoplayer/a5$e$a;
    }
.end annotation


# static fields
.field private static final g:I = 0x1

.field private static final h:I = 0x2

.field private static final i:I = 0x3

.field private static final j:I = 0x4

.field private static final k:Landroidx/media3/exoplayer/a5$f;


# instance fields
.field private final a:Landroidx/media3/exoplayer/source/s0$a;

.field private final b:Landroidx/media3/common/z0;

.field private final c:Landroidx/media3/common/util/x;

.field private final d:Landroidx/media3/exoplayer/a5$e$c;

.field private final e:Landroidx/media3/exoplayer/a5$e$b;

.field private f:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/a5$f;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Landroidx/media3/exoplayer/a5$f;-><init>(Landroidx/media3/exoplayer/a5$a;)V

    .line 7
    sput-object v0, Landroidx/media3/exoplayer/a5$e;->k:Landroidx/media3/exoplayer/a5$f;

    .line 9
    return-void
.end method

.method public constructor <init>(Landroidx/media3/exoplayer/source/s0$a;Landroidx/media3/common/z0;Landroidx/media3/common/util/k;Landroidx/media3/exoplayer/a5$e$c;Landroidx/media3/exoplayer/a5$e$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/a5$e;->a:Landroidx/media3/exoplayer/source/s0$a;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/a5$e;->b:Landroidx/media3/common/z0;

    .line 8
    iput-object p4, p0, Landroidx/media3/exoplayer/a5$e;->d:Landroidx/media3/exoplayer/a5$e$c;

    .line 10
    iput-object p5, p0, Landroidx/media3/exoplayer/a5$e;->e:Landroidx/media3/exoplayer/a5$e$b;

    .line 12
    sget-object p1, Landroidx/media3/exoplayer/a5$e;->k:Landroidx/media3/exoplayer/a5$f;

    .line 14
    invoke-virtual {p1}, Landroidx/media3/exoplayer/a5$f;->a()Landroid/os/Looper;

    .line 17
    move-result-object p1

    .line 18
    new-instance p2, Landroidx/media3/exoplayer/a5$e$a;

    .line 20
    invoke-direct {p2, p0}, Landroidx/media3/exoplayer/a5$e$a;-><init>(Landroidx/media3/exoplayer/a5$e;)V

    .line 23
    invoke-interface {p3, p1, p2}, Landroidx/media3/common/util/k;->c(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroidx/media3/common/util/x;

    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Landroidx/media3/exoplayer/a5$e;->c:Landroidx/media3/common/util/x;

    .line 29
    return-void
.end method

.method static synthetic a(Landroidx/media3/exoplayer/a5$e;)Landroidx/media3/exoplayer/source/s0$a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/a5$e;->a:Landroidx/media3/exoplayer/source/s0$a;

    .line 3
    return-object p0
.end method

.method static synthetic b(Landroidx/media3/exoplayer/a5$e;)Landroidx/media3/common/util/x;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/a5$e;->c:Landroidx/media3/common/util/x;

    .line 3
    return-object p0
.end method

.method static synthetic c(Landroidx/media3/exoplayer/a5$e;)Landroidx/media3/exoplayer/a5$e$b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/a5$e;->e:Landroidx/media3/exoplayer/a5$e$b;

    .line 3
    return-object p0
.end method

.method static synthetic d()Landroidx/media3/exoplayer/a5$f;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/a5$e;->k:Landroidx/media3/exoplayer/a5$f;

    .line 3
    return-object v0
.end method

.method static synthetic e(Landroidx/media3/exoplayer/a5$e;)Landroidx/media3/exoplayer/a5$e$c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/a5$e;->d:Landroidx/media3/exoplayer/a5$e$c;

    .line 3
    return-object p0
.end method


# virtual methods
.method public f()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/a5$e;->k:Landroidx/media3/exoplayer/a5$f;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/media3/exoplayer/a5$f;->d(Landroidx/media3/exoplayer/a5$e;)V

    .line 6
    return-void
.end method

.method public declared-synchronized g()V
    .locals 2

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/a5$e;->f:Z

    .line 4
    if-nez v0, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Landroidx/media3/exoplayer/a5$e;->f:Z

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/a5$e;->c:Landroidx/media3/common/util/x;

    .line 11
    const/4 v1, 0x4

    .line 12
    invoke-interface {v0, v1}, Landroidx/media3/common/util/x;->c(I)Landroidx/media3/common/util/x$a;

    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Landroidx/media3/common/util/x$a;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit p0

    .line 23
    return-void

    .line 24
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    throw v0
.end method

.method public h()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/a5$e;->c:Landroidx/media3/common/util/x;

    .line 3
    const/4 v1, 0x1

    .line 4
    iget-object v2, p0, Landroidx/media3/exoplayer/a5$e;->b:Landroidx/media3/common/z0;

    .line 6
    invoke-interface {v0, v1, v2}, Landroidx/media3/common/util/x;->e(ILjava/lang/Object;)Landroidx/media3/common/util/x$a;

    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Landroidx/media3/common/util/x$a;->a()V

    .line 13
    return-void
.end method
