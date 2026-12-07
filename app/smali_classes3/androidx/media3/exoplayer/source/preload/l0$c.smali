.class public final Landroidx/media3/exoplayer/source/preload/l0$c;
.super Ljava/lang/Object;
.source "PreCacheHelper.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/preload/l0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field private final a:Landroidx/media3/datasource/cache/Cache;

.field private final b:Landroid/os/Looper;

.field private final c:Landroidx/media3/datasource/o$a;

.field private final d:Landroidx/media3/exoplayer/m5;

.field private e:Landroidx/media3/common/t4;

.field private f:Ljava/util/concurrent/Executor;

.field private g:Landroidx/media3/exoplayer/source/preload/l0$d;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/media3/datasource/cache/Cache;Landroid/os/Looper;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->a:Landroidx/media3/datasource/cache/Cache;

    .line 3
    iput-object p3, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->b:Landroid/os/Looper;

    .line 4
    new-instance p2, Landroidx/media3/datasource/w$a;

    invoke-direct {p2, p1}, Landroidx/media3/datasource/w$a;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->c:Landroidx/media3/datasource/o$a;

    .line 5
    sget-object p2, Landroidx/media3/common/t4;->J:Landroidx/media3/common/t4;

    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->e:Landroidx/media3/common/t4;

    .line 6
    new-instance p2, Landroidx/media3/exoplayer/m;

    invoke-direct {p2, p1}, Landroidx/media3/exoplayer/m;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->d:Landroidx/media3/exoplayer/m5;

    .line 7
    new-instance p1, Landroidx/media3/exoplayer/dash/offline/b;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->f:Ljava/util/concurrent/Executor;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/datasource/cache/Cache;Landroidx/media3/datasource/o$a;Landroid/os/Looper;)V
    .locals 0

    .prologue
    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->a:Landroidx/media3/datasource/cache/Cache;

    .line 17
    iput-object p4, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->b:Landroid/os/Looper;

    .line 18
    iput-object p3, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->c:Landroidx/media3/datasource/o$a;

    .line 19
    sget-object p2, Landroidx/media3/common/t4;->J:Landroidx/media3/common/t4;

    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->e:Landroidx/media3/common/t4;

    .line 20
    new-instance p2, Landroidx/media3/exoplayer/m;

    invoke-direct {p2, p1}, Landroidx/media3/exoplayer/m;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->d:Landroidx/media3/exoplayer/m5;

    .line 21
    new-instance p1, Landroidx/media3/exoplayer/dash/offline/b;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->f:Ljava/util/concurrent/Executor;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/datasource/cache/Cache;Landroidx/media3/exoplayer/m5;Landroid/os/Looper;)V
    .locals 0

    .prologue
    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->a:Landroidx/media3/datasource/cache/Cache;

    .line 10
    iput-object p4, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->b:Landroid/os/Looper;

    .line 11
    new-instance p2, Landroidx/media3/datasource/w$a;

    invoke-direct {p2, p1}, Landroidx/media3/datasource/w$a;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->c:Landroidx/media3/datasource/o$a;

    .line 12
    sget-object p1, Landroidx/media3/common/t4;->J:Landroidx/media3/common/t4;

    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->e:Landroidx/media3/common/t4;

    .line 13
    iput-object p3, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->d:Landroidx/media3/exoplayer/m5;

    .line 14
    new-instance p1, Landroidx/media3/exoplayer/dash/offline/b;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->f:Ljava/util/concurrent/Executor;

    return-void
.end method

.method public constructor <init>(Landroidx/media3/datasource/cache/Cache;Landroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/m5;Landroid/os/Looper;)V
    .locals 0

    .prologue
    .line 22
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 23
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->a:Landroidx/media3/datasource/cache/Cache;

    .line 24
    iput-object p4, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->b:Landroid/os/Looper;

    .line 25
    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->c:Landroidx/media3/datasource/o$a;

    .line 26
    sget-object p1, Landroidx/media3/common/t4;->J:Landroidx/media3/common/t4;

    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->e:Landroidx/media3/common/t4;

    .line 27
    iput-object p3, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->d:Landroidx/media3/exoplayer/m5;

    .line 28
    new-instance p1, Landroidx/media3/exoplayer/dash/offline/b;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->f:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/preload/l0;
    .locals 9

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/datasource/cache/a$d;

    .line 3
    invoke-direct {v0}, Landroidx/media3/datasource/cache/a$d;-><init>()V

    .line 6
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->c:Landroidx/media3/datasource/o$a;

    .line 8
    invoke-virtual {v0, v1}, Landroidx/media3/datasource/cache/a$d;->p(Landroidx/media3/datasource/o$a;)Landroidx/media3/datasource/cache/a$d;

    .line 11
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->a:Landroidx/media3/datasource/cache/Cache;

    .line 13
    invoke-virtual {v0, v1}, Landroidx/media3/datasource/cache/a$d;->j(Landroidx/media3/datasource/cache/Cache;)Landroidx/media3/datasource/cache/a$d;

    .line 16
    new-instance v5, Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 18
    invoke-direct {v5}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;-><init>()V

    .line 21
    invoke-virtual {v5, v0}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->c(Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 24
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->d:Landroidx/media3/exoplayer/m5;

    .line 26
    invoke-virtual {v5, v1}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->g(Landroidx/media3/exoplayer/m5;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 29
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->e:Landroidx/media3/common/t4;

    .line 31
    invoke-virtual {v5, v1}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->h(Landroidx/media3/common/t4;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 34
    new-instance v6, Landroidx/media3/exoplayer/offline/b;

    .line 36
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->f:Ljava/util/concurrent/Executor;

    .line 38
    invoke-direct {v6, v0, v1}, Landroidx/media3/exoplayer/offline/b;-><init>(Landroidx/media3/datasource/cache/a$d;Ljava/util/concurrent/Executor;)V

    .line 41
    new-instance v2, Landroidx/media3/exoplayer/source/preload/l0;

    .line 43
    iget-object v7, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->b:Landroid/os/Looper;

    .line 45
    iget-object v8, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->g:Landroidx/media3/exoplayer/source/preload/l0$d;

    .line 47
    const/4 v4, 0x0

    .line 48
    move-object v3, p1

    .line 49
    invoke-direct/range {v2 .. v8}, Landroidx/media3/exoplayer/source/preload/l0;-><init>(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0$a;Landroidx/media3/exoplayer/offline/DownloadHelper$d;Landroidx/media3/exoplayer/offline/v;Landroid/os/Looper;Landroidx/media3/exoplayer/source/preload/l0$d;)V

    .line 52
    return-object v2
.end method

.method public b(Ljava/util/concurrent/Executor;)Landroidx/media3/exoplayer/source/preload/l0$c;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->f:Ljava/util/concurrent/Executor;

    .line 3
    return-object p0
.end method

.method public c(Landroidx/media3/exoplayer/source/preload/l0$d;)Landroidx/media3/exoplayer/source/preload/l0$c;
    .locals 0
    .param p1    # Landroidx/media3/exoplayer/source/preload/l0$d;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->g:Landroidx/media3/exoplayer/source/preload/l0$d;

    .line 3
    return-object p0
.end method

.method public d(Landroidx/media3/common/t4;)Landroidx/media3/exoplayer/source/preload/l0$c;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0$c;->e:Landroidx/media3/common/t4;

    .line 3
    return-object p0
.end method
