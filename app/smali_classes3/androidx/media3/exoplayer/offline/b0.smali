.class public abstract Landroidx/media3/exoplayer/offline/b0;
.super Ljava/lang/Object;
.source "SegmentDownloader.java"

# interfaces
.implements Landroidx/media3/exoplayer/offline/u;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/offline/b0$d;,
        Landroidx/media3/exoplayer/offline/b0$c;,
        Landroidx/media3/exoplayer/offline/b0$e;,
        Landroidx/media3/exoplayer/offline/b0$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<M::",
        "Landroidx/media3/exoplayer/offline/w<",
        "TM;>;>",
        "Ljava/lang/Object;",
        "Landroidx/media3/exoplayer/offline/u;"
    }
.end annotation


# static fields
.field public static final n:J = 0x4e20L

.field private static final o:I = 0x20000


# instance fields
.field public final a:J

.field public final b:J

.field private final c:Landroidx/media3/datasource/v;

.field private final d:Landroidx/media3/exoplayer/upstream/p$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/exoplayer/upstream/p$a<",
            "TM;>;"
        }
    .end annotation
.end field

.field private final e:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/media3/common/StreamKey;",
            ">;"
        }
    .end annotation
.end field

.field private final f:Landroidx/media3/datasource/cache/a$d;

.field private final g:Landroidx/media3/datasource/cache/Cache;

.field private final h:Landroidx/media3/datasource/cache/f;

.field private final i:Landroidx/media3/common/PriorityTaskManager;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final j:Ljava/util/concurrent/Executor;

.field private final k:J

.field private final l:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/media3/common/util/u0<",
            "**>;>;"
        }
    .end annotation
.end field

.field private volatile m:Z


# direct methods
.method protected constructor <init>(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/upstream/p$a;Landroidx/media3/datasource/cache/a$d;Ljava/util/concurrent/Executor;J)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/z0;",
            "Landroidx/media3/exoplayer/upstream/p$a<",
            "TM;>;",
            "Landroidx/media3/datasource/cache/a$d;",
            "Ljava/util/concurrent/Executor;",
            "J)V"
        }
    .end annotation

    .prologue
    const-wide/16 v7, 0x0

    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-wide/from16 v5, p5

    .line 1
    invoke-direct/range {v0 .. v10}, Landroidx/media3/exoplayer/offline/b0;-><init>(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/upstream/p$a;Landroidx/media3/datasource/cache/a$d;Ljava/util/concurrent/Executor;JJJ)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/upstream/p$a;Landroidx/media3/datasource/cache/a$d;Ljava/util/concurrent/Executor;JJJ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/z0;",
            "Landroidx/media3/exoplayer/upstream/p$a<",
            "TM;>;",
            "Landroidx/media3/datasource/cache/a$d;",
            "Ljava/util/concurrent/Executor;",
            "JJJ)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iget-object v0, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    iget-object v0, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    iget-object v0, v0, Landroidx/media3/common/z0$h;->a:Landroid/net/Uri;

    invoke-static {v0}, Landroidx/media3/exoplayer/offline/b0;->g(Landroid/net/Uri;)Landroidx/media3/datasource/v;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/offline/b0;->c:Landroidx/media3/datasource/v;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/offline/b0;->d:Landroidx/media3/exoplayer/upstream/p$a;

    .line 7
    new-instance p2, Ljava/util/ArrayList;

    iget-object p1, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    iget-object p1, p1, Landroidx/media3/common/z0$h;->e:Ljava/util/List;

    invoke-direct {p2, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object p2, p0, Landroidx/media3/exoplayer/offline/b0;->e:Ljava/util/ArrayList;

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/offline/b0;->f:Landroidx/media3/datasource/cache/a$d;

    .line 9
    iput-object p4, p0, Landroidx/media3/exoplayer/offline/b0;->j:Ljava/util/concurrent/Executor;

    .line 10
    iput-wide p7, p0, Landroidx/media3/exoplayer/offline/b0;->a:J

    .line 11
    iput-wide p9, p0, Landroidx/media3/exoplayer/offline/b0;->b:J

    .line 12
    invoke-virtual {p3}, Landroidx/media3/datasource/cache/a$d;->g()Landroidx/media3/datasource/cache/Cache;

    move-result-object p1

    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    iput-object p1, p0, Landroidx/media3/exoplayer/offline/b0;->g:Landroidx/media3/datasource/cache/Cache;

    .line 15
    invoke-virtual {p3}, Landroidx/media3/datasource/cache/a$d;->h()Landroidx/media3/datasource/cache/f;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/offline/b0;->h:Landroidx/media3/datasource/cache/f;

    .line 16
    invoke-virtual {p3}, Landroidx/media3/datasource/cache/a$d;->i()Landroidx/media3/common/PriorityTaskManager;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/offline/b0;->i:Landroidx/media3/common/PriorityTaskManager;

    .line 17
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/offline/b0;->l:Ljava/util/ArrayList;

    .line 18
    invoke-static {p5, p6}, Landroidx/media3/common/util/r1;->N1(J)J

    move-result-wide p1

    iput-wide p1, p0, Landroidx/media3/exoplayer/offline/b0;->k:J

    return-void
.end method

.method public static synthetic b(Landroidx/media3/exoplayer/offline/b0;Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;)Landroidx/media3/common/util/u0;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance v0, Landroidx/media3/exoplayer/offline/b0$a;

    .line 6
    invoke-direct {v0, p0, p1, p2}, Landroidx/media3/exoplayer/offline/b0$a;-><init>(Landroidx/media3/exoplayer/offline/b0;Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;)V

    .line 9
    return-object v0
.end method

.method static synthetic c(Landroidx/media3/exoplayer/offline/b0;)Landroidx/media3/exoplayer/upstream/p$a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/offline/b0;->d:Landroidx/media3/exoplayer/upstream/p$a;

    .line 3
    return-object p0
.end method

.method private d(Landroidx/media3/common/util/u0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/media3/common/util/u0<",
            "TT;*>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/b0;->l:Ljava/util/ArrayList;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Landroidx/media3/exoplayer/offline/b0;->m:Z

    .line 6
    if-nez v1, :cond_0

    .line 8
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/b0;->l:Ljava/util/ArrayList;

    .line 10
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    monitor-exit v0

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance p1, Ljava/lang/InterruptedException;

    .line 19
    invoke-direct {p1}, Ljava/lang/InterruptedException;-><init>()V

    .line 22
    throw p1

    .line 23
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    throw p1
.end method

.method private static e(Landroidx/media3/datasource/v;Landroidx/media3/datasource/v;)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/v;->a:Landroid/net/Uri;

    .line 3
    iget-object v1, p1, Landroidx/media3/datasource/v;->a:Landroid/net/Uri;

    .line 5
    invoke-virtual {v0, v1}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-wide v0, p0, Landroidx/media3/datasource/v;->h:J

    .line 13
    const-wide/16 v2, -0x1

    .line 15
    cmp-long v2, v0, v2

    .line 17
    if-eqz v2, :cond_0

    .line 19
    iget-wide v2, p0, Landroidx/media3/datasource/v;->g:J

    .line 21
    add-long/2addr v2, v0

    .line 22
    iget-wide v0, p1, Landroidx/media3/datasource/v;->g:J

    .line 24
    cmp-long v0, v2, v0

    .line 26
    if-nez v0, :cond_0

    .line 28
    iget-object v0, p0, Landroidx/media3/datasource/v;->i:Ljava/lang/String;

    .line 30
    iget-object v1, p1, Landroidx/media3/datasource/v;->i:Ljava/lang/String;

    .line 32
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_0

    .line 38
    iget v0, p0, Landroidx/media3/datasource/v;->j:I

    .line 40
    iget v1, p1, Landroidx/media3/datasource/v;->j:I

    .line 42
    if-ne v0, v1, :cond_0

    .line 44
    iget v0, p0, Landroidx/media3/datasource/v;->c:I

    .line 46
    iget v1, p1, Landroidx/media3/datasource/v;->c:I

    .line 48
    if-ne v0, v1, :cond_0

    .line 50
    iget-object p0, p0, Landroidx/media3/datasource/v;->e:Ljava/util/Map;

    .line 52
    iget-object p1, p1, Landroidx/media3/datasource/v;->e:Ljava/util/Map;

    .line 54
    invoke-interface {p0, p1}, Ljava/util/Map;->equals(Ljava/lang/Object;)Z

    .line 57
    move-result p0

    .line 58
    if-eqz p0, :cond_0

    .line 60
    const/4 p0, 0x1

    .line 61
    return p0

    .line 62
    :cond_0
    const/4 p0, 0x0

    .line 63
    return p0
.end method

.method protected static g(Landroid/net/Uri;)Landroidx/media3/datasource/v;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/datasource/v$b;

    .line 3
    invoke-direct {v0}, Landroidx/media3/datasource/v$b;-><init>()V

    .line 6
    invoke-virtual {v0, p0}, Landroidx/media3/datasource/v$b;->j(Landroid/net/Uri;)Landroidx/media3/datasource/v$b;

    .line 9
    const/4 p0, 0x1

    .line 10
    invoke-virtual {v0, p0}, Landroidx/media3/datasource/v$b;->c(I)Landroidx/media3/datasource/v$b;

    .line 13
    invoke-virtual {v0}, Landroidx/media3/datasource/v$b;->a()Landroidx/media3/datasource/v;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method private static j(Ljava/util/List;Landroidx/media3/datasource/cache/f;J)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/offline/b0$d;",
            ">;",
            "Landroidx/media3/datasource/cache/f;",
            "J)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 6
    const/4 v1, 0x0

    .line 7
    move v2, v1

    .line 8
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 11
    move-result v3

    .line 12
    if-ge v1, v3, :cond_4

    .line 14
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Landroidx/media3/exoplayer/offline/b0$d;

    .line 20
    iget-object v4, v3, Landroidx/media3/exoplayer/offline/b0$d;->b:Landroidx/media3/datasource/v;

    .line 22
    invoke-interface {p1, v4}, Landroidx/media3/datasource/cache/f;->b(Landroidx/media3/datasource/v;)Ljava/lang/String;

    .line 25
    move-result-object v4

    .line 26
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    move-result-object v5

    .line 30
    check-cast v5, Ljava/lang/Integer;

    .line 32
    if-nez v5, :cond_0

    .line 34
    const/4 v6, 0x0

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 39
    move-result v6

    .line 40
    invoke-interface {p0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 43
    move-result-object v6

    .line 44
    check-cast v6, Landroidx/media3/exoplayer/offline/b0$d;

    .line 46
    :goto_1
    if-eqz v6, :cond_3

    .line 48
    iget-wide v7, v3, Landroidx/media3/exoplayer/offline/b0$d;->a:J

    .line 50
    iget-wide v9, v6, Landroidx/media3/exoplayer/offline/b0$d;->a:J

    .line 52
    add-long/2addr v9, p2

    .line 53
    cmp-long v7, v7, v9

    .line 55
    if-gtz v7, :cond_3

    .line 57
    iget-object v7, v6, Landroidx/media3/exoplayer/offline/b0$d;->b:Landroidx/media3/datasource/v;

    .line 59
    iget-object v8, v3, Landroidx/media3/exoplayer/offline/b0$d;->b:Landroidx/media3/datasource/v;

    .line 61
    invoke-static {v7, v8}, Landroidx/media3/exoplayer/offline/b0;->e(Landroidx/media3/datasource/v;Landroidx/media3/datasource/v;)Z

    .line 64
    move-result v7

    .line 65
    if-nez v7, :cond_1

    .line 67
    goto :goto_3

    .line 68
    :cond_1
    iget-object v3, v3, Landroidx/media3/exoplayer/offline/b0$d;->b:Landroidx/media3/datasource/v;

    .line 70
    iget-wide v3, v3, Landroidx/media3/datasource/v;->h:J

    .line 72
    const-wide/16 v7, -0x1

    .line 74
    cmp-long v9, v3, v7

    .line 76
    if-nez v9, :cond_2

    .line 78
    goto :goto_2

    .line 79
    :cond_2
    iget-object v7, v6, Landroidx/media3/exoplayer/offline/b0$d;->b:Landroidx/media3/datasource/v;

    .line 81
    iget-wide v7, v7, Landroidx/media3/datasource/v;->h:J

    .line 83
    add-long/2addr v7, v3

    .line 84
    :goto_2
    iget-object v3, v6, Landroidx/media3/exoplayer/offline/b0$d;->b:Landroidx/media3/datasource/v;

    .line 86
    const-wide/16 v9, 0x0

    .line 88
    invoke-virtual {v3, v9, v10, v7, v8}, Landroidx/media3/datasource/v;->f(JJ)Landroidx/media3/datasource/v;

    .line 91
    move-result-object v3

    .line 92
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 98
    move-result v4

    .line 99
    new-instance v5, Landroidx/media3/exoplayer/offline/b0$d;

    .line 101
    iget-wide v6, v6, Landroidx/media3/exoplayer/offline/b0$d;->a:J

    .line 103
    invoke-direct {v5, v6, v7, v3}, Landroidx/media3/exoplayer/offline/b0$d;-><init>(JLandroidx/media3/datasource/v;)V

    .line 106
    invoke-interface {p0, v4, v5}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 109
    goto :goto_4

    .line 110
    :cond_3
    :goto_3
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 113
    move-result-object v5

    .line 114
    invoke-virtual {v0, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    invoke-interface {p0, v2, v3}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 120
    add-int/lit8 v2, v2, 0x1

    .line 122
    :goto_4
    add-int/lit8 v1, v1, 0x1

    .line 124
    goto :goto_0

    .line 125
    :cond_4
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 128
    move-result p1

    .line 129
    invoke-static {p0, v2, p1}, Landroidx/media3/common/util/r1;->h2(Ljava/util/List;II)V

    .line 132
    return-void
.end method

.method private k(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/b0;->l:Ljava/util/ArrayList;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/b0;->l:Ljava/util/ArrayList;

    .line 6
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 9
    monitor-exit v0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    throw p1
.end method

.method private l(Landroidx/media3/common/util/u0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/util/u0<",
            "**>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/b0;->l:Ljava/util/ArrayList;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/b0;->l:Ljava/util/ArrayList;

    .line 6
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 9
    monitor-exit v0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    throw p1
.end method


# virtual methods
.method public final a(Landroidx/media3/exoplayer/offline/u$a;)V
    .locals 25
    .param p1    # Landroidx/media3/exoplayer/offline/u$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    new-instance v2, Ljava/util/ArrayDeque;

    .line 5
    invoke-direct {v2}, Ljava/util/ArrayDeque;-><init>()V

    .line 8
    new-instance v3, Ljava/util/ArrayDeque;

    .line 10
    invoke-direct {v3}, Ljava/util/ArrayDeque;-><init>()V

    .line 13
    iget-object v0, v1, Landroidx/media3/exoplayer/offline/b0;->i:Landroidx/media3/common/PriorityTaskManager;

    .line 15
    const/16 v4, -0xfa0

    .line 17
    if-eqz v0, :cond_0

    .line 19
    invoke-virtual {v0, v4}, Landroidx/media3/common/PriorityTaskManager;->a(I)V

    .line 22
    :cond_0
    const/4 v5, 0x1

    .line 23
    const/4 v6, 0x0

    .line 24
    :try_start_0
    iget-object v0, v1, Landroidx/media3/exoplayer/offline/b0;->f:Landroidx/media3/datasource/cache/a$d;

    .line 26
    invoke-virtual {v0}, Landroidx/media3/datasource/cache/a$d;->d()Landroidx/media3/datasource/cache/a;

    .line 29
    move-result-object v0

    .line 30
    iget-object v7, v1, Landroidx/media3/exoplayer/offline/b0;->c:Landroidx/media3/datasource/v;

    .line 32
    invoke-virtual {v1, v0, v7, v6}, Landroidx/media3/exoplayer/offline/b0;->h(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;Z)Landroidx/media3/exoplayer/offline/w;

    .line 35
    move-result-object v7

    .line 36
    iget-object v8, v1, Landroidx/media3/exoplayer/offline/b0;->e:Ljava/util/ArrayList;

    .line 38
    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    .line 41
    move-result v8

    .line 42
    if-nez v8, :cond_1

    .line 44
    iget-object v8, v1, Landroidx/media3/exoplayer/offline/b0;->e:Ljava/util/ArrayList;

    .line 46
    invoke-interface {v7, v8}, Landroidx/media3/exoplayer/offline/w;->a(Ljava/util/List;)Ljava/lang/Object;

    .line 49
    move-result-object v7

    .line 50
    check-cast v7, Landroidx/media3/exoplayer/offline/w;

    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    move-exception v0

    .line 54
    goto/16 :goto_b

    .line 56
    :cond_1
    :goto_0
    invoke-virtual {v1, v0, v7, v6}, Landroidx/media3/exoplayer/offline/b0;->i(Landroidx/media3/datasource/o;Landroidx/media3/exoplayer/offline/w;Z)Ljava/util/List;

    .line 59
    move-result-object v0

    .line 60
    invoke-static {v0}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 63
    iget-object v7, v1, Landroidx/media3/exoplayer/offline/b0;->h:Landroidx/media3/datasource/cache/f;

    .line 65
    iget-wide v8, v1, Landroidx/media3/exoplayer/offline/b0;->k:J

    .line 67
    invoke-static {v0, v7, v8, v9}, Landroidx/media3/exoplayer/offline/b0;->j(Ljava/util/List;Landroidx/media3/datasource/cache/f;J)V

    .line 70
    move-object v7, v0

    .line 71
    check-cast v7, Ljava/util/ArrayList;

    .line 73
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 76
    move-result v12

    .line 77
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 80
    move-result v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 81
    sub-int/2addr v8, v5

    .line 82
    const-wide/16 v9, 0x0

    .line 84
    move v15, v6

    .line 85
    move-wide v13, v9

    .line 86
    move-wide v10, v13

    .line 87
    :goto_1
    if-ltz v8, :cond_7

    .line 89
    :try_start_1
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 92
    move-result-object v9

    .line 93
    check-cast v9, Landroidx/media3/exoplayer/offline/b0$d;

    .line 95
    iget-object v9, v9, Landroidx/media3/exoplayer/offline/b0$d;->b:Landroidx/media3/datasource/v;

    .line 97
    iget-object v6, v1, Landroidx/media3/exoplayer/offline/b0;->h:Landroidx/media3/datasource/cache/f;

    .line 99
    invoke-interface {v6, v9}, Landroidx/media3/datasource/cache/f;->b(Landroidx/media3/datasource/v;)Ljava/lang/String;

    .line 102
    move-result-object v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 103
    move/from16 v22, v5

    .line 105
    :try_start_2
    iget-wide v4, v9, Landroidx/media3/datasource/v;->h:J

    .line 107
    const-wide/16 v23, -0x1

    .line 109
    cmp-long v16, v4, v23

    .line 111
    if-nez v16, :cond_2

    .line 113
    move-wide/from16 v16, v4

    .line 115
    iget-object v4, v1, Landroidx/media3/exoplayer/offline/b0;->g:Landroidx/media3/datasource/cache/Cache;

    .line 117
    invoke-interface {v4, v6}, Landroidx/media3/datasource/cache/Cache;->b(Ljava/lang/String;)Landroidx/media3/datasource/cache/l;

    .line 120
    move-result-object v4

    .line 121
    invoke-static {v4}, Landroidx/media3/datasource/cache/l;->e(Landroidx/media3/datasource/cache/l;)J

    .line 124
    move-result-wide v4

    .line 125
    cmp-long v18, v4, v23

    .line 127
    if-eqz v18, :cond_3

    .line 129
    move-wide/from16 v18, v4

    .line 131
    iget-wide v4, v9, Landroidx/media3/datasource/v;->g:J

    .line 133
    sub-long v4, v18, v4

    .line 135
    move-wide/from16 v20, v4

    .line 137
    goto :goto_2

    .line 138
    :cond_2
    move-wide/from16 v16, v4

    .line 140
    :cond_3
    move-wide/from16 v20, v16

    .line 142
    :goto_2
    iget-object v4, v1, Landroidx/media3/exoplayer/offline/b0;->g:Landroidx/media3/datasource/cache/Cache;

    .line 144
    move-object/from16 v16, v4

    .line 146
    iget-wide v4, v9, Landroidx/media3/datasource/v;->g:J

    .line 148
    move-wide/from16 v18, v4

    .line 150
    move-object/from16 v17, v6

    .line 152
    invoke-interface/range {v16 .. v21}, Landroidx/media3/datasource/cache/Cache;->j(Ljava/lang/String;JJ)J

    .line 155
    move-result-wide v4

    .line 156
    add-long/2addr v13, v4

    .line 157
    cmp-long v6, v20, v23

    .line 159
    if-eqz v6, :cond_5

    .line 161
    cmp-long v4, v20, v4

    .line 163
    if-nez v4, :cond_4

    .line 165
    add-int/lit8 v15, v15, 0x1

    .line 167
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 170
    :cond_4
    cmp-long v4, v10, v23

    .line 172
    if-eqz v4, :cond_6

    .line 174
    add-long v10, v10, v20

    .line 176
    goto :goto_3

    .line 177
    :cond_5
    move-wide/from16 v10, v23

    .line 179
    :cond_6
    :goto_3
    add-int/lit8 v8, v8, -0x1

    .line 181
    move/from16 v5, v22

    .line 183
    const/16 v4, -0xfa0

    .line 185
    const/4 v6, 0x0

    .line 186
    goto :goto_1

    .line 187
    :catchall_1
    move-exception v0

    .line 188
    move/from16 v22, v5

    .line 190
    goto/16 :goto_b

    .line 192
    :cond_7
    move/from16 v22, v5

    .line 194
    if-eqz p1, :cond_8

    .line 196
    new-instance v8, Landroidx/media3/exoplayer/offline/b0$c;

    .line 198
    move-object/from16 v9, p1

    .line 200
    invoke-direct/range {v8 .. v15}, Landroidx/media3/exoplayer/offline/b0$c;-><init>(Landroidx/media3/exoplayer/offline/u$a;JIJI)V

    .line 203
    goto :goto_4

    .line 204
    :cond_8
    const/4 v8, 0x0

    .line 205
    :goto_4
    invoke-virtual {v2, v0}, Ljava/util/ArrayDeque;->addAll(Ljava/util/Collection;)Z

    .line 208
    :goto_5
    iget-boolean v0, v1, Landroidx/media3/exoplayer/offline/b0;->m:Z

    .line 210
    if-nez v0, :cond_10

    .line 212
    invoke-virtual {v2}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 215
    move-result v0

    .line 216
    if-nez v0, :cond_10

    .line 218
    iget-object v0, v1, Landroidx/media3/exoplayer/offline/b0;->i:Landroidx/media3/common/PriorityTaskManager;

    .line 220
    if-eqz v0, :cond_9

    .line 222
    const/16 v4, -0xfa0

    .line 224
    invoke-virtual {v0, v4}, Landroidx/media3/common/PriorityTaskManager;->b(I)V

    .line 227
    :cond_9
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 230
    move-result v0

    .line 231
    if-nez v0, :cond_a

    .line 233
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    .line 236
    move-result-object v0

    .line 237
    check-cast v0, Landroidx/media3/exoplayer/offline/b0$e;

    .line 239
    iget-object v4, v0, Landroidx/media3/exoplayer/offline/b0$e;->i:Landroidx/media3/datasource/cache/a;

    .line 241
    iget-object v0, v0, Landroidx/media3/exoplayer/offline/b0$e;->k:[B

    .line 243
    goto :goto_6

    .line 244
    :cond_a
    iget-object v0, v1, Landroidx/media3/exoplayer/offline/b0;->f:Landroidx/media3/datasource/cache/a$d;

    .line 246
    invoke-virtual {v0}, Landroidx/media3/datasource/cache/a$d;->d()Landroidx/media3/datasource/cache/a;

    .line 249
    move-result-object v4

    .line 250
    const/high16 v0, 0x20000

    .line 252
    new-array v0, v0, [B

    .line 254
    :goto_6
    invoke-virtual {v2}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    .line 257
    move-result-object v5

    .line 258
    check-cast v5, Landroidx/media3/exoplayer/offline/b0$d;

    .line 260
    new-instance v6, Landroidx/media3/exoplayer/offline/b0$e;

    .line 262
    invoke-direct {v6, v5, v4, v8, v0}, Landroidx/media3/exoplayer/offline/b0$e;-><init>(Landroidx/media3/exoplayer/offline/b0$d;Landroidx/media3/datasource/cache/a;Landroidx/media3/exoplayer/offline/b0$c;[B)V

    .line 265
    invoke-direct {v1, v6}, Landroidx/media3/exoplayer/offline/b0;->d(Landroidx/media3/common/util/u0;)V

    .line 268
    iget-object v0, v1, Landroidx/media3/exoplayer/offline/b0;->j:Ljava/util/concurrent/Executor;

    .line 270
    invoke-interface {v0, v6}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 273
    iget-object v0, v1, Landroidx/media3/exoplayer/offline/b0;->l:Ljava/util/ArrayList;

    .line 275
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 278
    move-result v0

    .line 279
    add-int/lit8 v0, v0, -0x1

    .line 281
    move v4, v0

    .line 282
    :goto_7
    if-ltz v4, :cond_f

    .line 284
    iget-object v0, v1, Landroidx/media3/exoplayer/offline/b0;->l:Ljava/util/ArrayList;

    .line 286
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 289
    move-result-object v0

    .line 290
    move-object v5, v0

    .line 291
    check-cast v5, Landroidx/media3/exoplayer/offline/b0$e;

    .line 293
    invoke-virtual {v2}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 296
    move-result v0

    .line 297
    if-nez v0, :cond_b

    .line 299
    invoke-virtual {v5}, Landroidx/media3/common/util/u0;->isDone()Z

    .line 302
    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 303
    if-eqz v0, :cond_c

    .line 305
    :cond_b
    :try_start_3
    invoke-virtual {v5}, Landroidx/media3/common/util/u0;->get()Ljava/lang/Object;

    .line 308
    invoke-direct {v1, v4}, Landroidx/media3/exoplayer/offline/b0;->k(I)V

    .line 311
    invoke-virtual {v3, v5}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 314
    goto :goto_8

    .line 315
    :catch_0
    move-exception v0

    .line 316
    :try_start_4
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 319
    move-result-object v0

    .line 320
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 323
    instance-of v7, v0, Landroidx/media3/common/PriorityTaskManager$PriorityTooLowException;

    .line 325
    if-eqz v7, :cond_d

    .line 327
    iget-object v0, v5, Landroidx/media3/exoplayer/offline/b0$e;->h:Landroidx/media3/exoplayer/offline/b0$d;

    .line 329
    invoke-virtual {v2, v0}, Ljava/util/ArrayDeque;->addFirst(Ljava/lang/Object;)V

    .line 332
    invoke-direct {v1, v4}, Landroidx/media3/exoplayer/offline/b0;->k(I)V

    .line 335
    invoke-virtual {v3, v5}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 338
    :cond_c
    :goto_8
    add-int/lit8 v4, v4, -0x1

    .line 340
    goto :goto_7

    .line 341
    :cond_d
    instance-of v2, v0, Ljava/io/IOException;

    .line 343
    if-eqz v2, :cond_e

    .line 345
    check-cast v0, Ljava/io/IOException;

    .line 347
    throw v0

    .line 348
    :cond_e
    throw v0

    .line 349
    :cond_f
    invoke-virtual {v6}, Landroidx/media3/common/util/u0;->b()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 352
    goto/16 :goto_5

    .line 354
    :cond_10
    const/4 v6, 0x0

    .line 355
    :goto_9
    iget-object v0, v1, Landroidx/media3/exoplayer/offline/b0;->l:Ljava/util/ArrayList;

    .line 357
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 360
    move-result v0

    .line 361
    if-ge v6, v0, :cond_11

    .line 363
    iget-object v0, v1, Landroidx/media3/exoplayer/offline/b0;->l:Ljava/util/ArrayList;

    .line 365
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 368
    move-result-object v0

    .line 369
    check-cast v0, Landroidx/media3/common/util/u0;

    .line 371
    move/from16 v2, v22

    .line 373
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/u0;->cancel(Z)Z

    .line 376
    add-int/lit8 v6, v6, 0x1

    .line 378
    goto :goto_9

    .line 379
    :cond_11
    move/from16 v2, v22

    .line 381
    iget-object v0, v1, Landroidx/media3/exoplayer/offline/b0;->l:Ljava/util/ArrayList;

    .line 383
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 386
    move-result v0

    .line 387
    sub-int/2addr v0, v2

    .line 388
    :goto_a
    if-ltz v0, :cond_12

    .line 390
    iget-object v2, v1, Landroidx/media3/exoplayer/offline/b0;->l:Ljava/util/ArrayList;

    .line 392
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 395
    move-result-object v2

    .line 396
    check-cast v2, Landroidx/media3/common/util/u0;

    .line 398
    invoke-virtual {v2}, Landroidx/media3/common/util/u0;->a()V

    .line 401
    invoke-direct {v1, v0}, Landroidx/media3/exoplayer/offline/b0;->k(I)V

    .line 404
    add-int/lit8 v0, v0, -0x1

    .line 406
    goto :goto_a

    .line 407
    :cond_12
    iget-object v0, v1, Landroidx/media3/exoplayer/offline/b0;->i:Landroidx/media3/common/PriorityTaskManager;

    .line 409
    if-eqz v0, :cond_13

    .line 411
    const/16 v4, -0xfa0

    .line 413
    invoke-virtual {v0, v4}, Landroidx/media3/common/PriorityTaskManager;->e(I)V

    .line 416
    :cond_13
    return-void

    .line 417
    :goto_b
    const/4 v6, 0x0

    .line 418
    :goto_c
    iget-object v2, v1, Landroidx/media3/exoplayer/offline/b0;->l:Ljava/util/ArrayList;

    .line 420
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 423
    move-result v2

    .line 424
    if-ge v6, v2, :cond_14

    .line 426
    iget-object v2, v1, Landroidx/media3/exoplayer/offline/b0;->l:Ljava/util/ArrayList;

    .line 428
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 431
    move-result-object v2

    .line 432
    check-cast v2, Landroidx/media3/common/util/u0;

    .line 434
    const/4 v3, 0x1

    .line 435
    invoke-virtual {v2, v3}, Landroidx/media3/common/util/u0;->cancel(Z)Z

    .line 438
    add-int/lit8 v6, v6, 0x1

    .line 440
    goto :goto_c

    .line 441
    :cond_14
    const/4 v3, 0x1

    .line 442
    iget-object v2, v1, Landroidx/media3/exoplayer/offline/b0;->l:Ljava/util/ArrayList;

    .line 444
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 447
    move-result v2

    .line 448
    sub-int/2addr v2, v3

    .line 449
    :goto_d
    if-ltz v2, :cond_15

    .line 451
    iget-object v3, v1, Landroidx/media3/exoplayer/offline/b0;->l:Ljava/util/ArrayList;

    .line 453
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 456
    move-result-object v3

    .line 457
    check-cast v3, Landroidx/media3/common/util/u0;

    .line 459
    invoke-virtual {v3}, Landroidx/media3/common/util/u0;->a()V

    .line 462
    invoke-direct {v1, v2}, Landroidx/media3/exoplayer/offline/b0;->k(I)V

    .line 465
    add-int/lit8 v2, v2, -0x1

    .line 467
    goto :goto_d

    .line 468
    :cond_15
    iget-object v2, v1, Landroidx/media3/exoplayer/offline/b0;->i:Landroidx/media3/common/PriorityTaskManager;

    .line 470
    if-eqz v2, :cond_16

    .line 472
    const/16 v4, -0xfa0

    .line 474
    invoke-virtual {v2, v4}, Landroidx/media3/common/PriorityTaskManager;->e(I)V

    .line 477
    :cond_16
    throw v0
.end method

.method public cancel()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/b0;->l:Ljava/util/ArrayList;

    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x1

    .line 5
    :try_start_0
    iput-boolean v1, p0, Landroidx/media3/exoplayer/offline/b0;->m:Z

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    iget-object v3, p0, Landroidx/media3/exoplayer/offline/b0;->l:Ljava/util/ArrayList;

    .line 10
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 13
    move-result v3

    .line 14
    if-ge v2, v3, :cond_0

    .line 16
    iget-object v3, p0, Landroidx/media3/exoplayer/offline/b0;->l:Ljava/util/ArrayList;

    .line 18
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v3

    .line 22
    check-cast v3, Landroidx/media3/common/util/u0;

    .line 24
    invoke-virtual {v3, v1}, Landroidx/media3/common/util/u0;->cancel(Z)Z

    .line 27
    add-int/lit8 v2, v2, 0x1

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

.method protected final f(Lcom/google/common/base/s0;Z)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/common/util/u0<",
            "TT;*>;>;Z)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_1

    .line 4
    invoke-interface {p1}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroidx/media3/common/util/u0;

    .line 10
    invoke-virtual {p1}, Landroidx/media3/common/util/u0;->run()V

    .line 13
    :try_start_0
    invoke-virtual {p1}, Landroidx/media3/common/util/u0;->get()Ljava/lang/Object;

    .line 16
    move-result-object p1
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    return-object p1

    .line 18
    :catch_0
    move-exception p1

    .line 19
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    instance-of v1, p2, Ljava/io/IOException;

    .line 28
    if-eqz v1, :cond_0

    .line 30
    check-cast p2, Ljava/io/IOException;

    .line 32
    throw p2

    .line 33
    :cond_0
    invoke-static {p1}, Landroidx/media3/common/util/r1;->x2(Ljava/lang/Throwable;)V

    .line 36
    throw v0

    .line 37
    :cond_1
    :goto_0
    iget-boolean p2, p0, Landroidx/media3/exoplayer/offline/b0;->m:Z

    .line 39
    if-nez p2, :cond_5

    .line 41
    iget-object p2, p0, Landroidx/media3/exoplayer/offline/b0;->i:Landroidx/media3/common/PriorityTaskManager;

    .line 43
    if-eqz p2, :cond_2

    .line 45
    const/16 v1, -0xfa0

    .line 47
    invoke-virtual {p2, v1}, Landroidx/media3/common/PriorityTaskManager;->b(I)V

    .line 50
    :cond_2
    invoke-interface {p1}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    .line 53
    move-result-object p2

    .line 54
    check-cast p2, Landroidx/media3/common/util/u0;

    .line 56
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/offline/b0;->d(Landroidx/media3/common/util/u0;)V

    .line 59
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/b0;->j:Ljava/util/concurrent/Executor;

    .line 61
    invoke-interface {v1, p2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 64
    :try_start_1
    invoke-virtual {p2}, Landroidx/media3/common/util/u0;->get()Ljava/lang/Object;

    .line 67
    move-result-object p1
    :try_end_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    invoke-virtual {p2}, Landroidx/media3/common/util/u0;->a()V

    .line 71
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/offline/b0;->l(Landroidx/media3/common/util/u0;)V

    .line 74
    return-object p1

    .line 75
    :catchall_0
    move-exception p1

    .line 76
    goto :goto_1

    .line 77
    :catch_1
    move-exception v1

    .line 78
    :try_start_2
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 81
    move-result-object v2

    .line 82
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    instance-of v3, v2, Landroidx/media3/common/PriorityTaskManager$PriorityTooLowException;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 87
    if-eqz v3, :cond_3

    .line 89
    invoke-virtual {p2}, Landroidx/media3/common/util/u0;->a()V

    .line 92
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/offline/b0;->l(Landroidx/media3/common/util/u0;)V

    .line 95
    goto :goto_0

    .line 96
    :cond_3
    :try_start_3
    instance-of p1, v2, Ljava/io/IOException;

    .line 98
    if-eqz p1, :cond_4

    .line 100
    check-cast v2, Ljava/io/IOException;

    .line 102
    throw v2

    .line 103
    :cond_4
    invoke-static {v1}, Landroidx/media3/common/util/r1;->x2(Ljava/lang/Throwable;)V

    .line 106
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 107
    :goto_1
    invoke-virtual {p2}, Landroidx/media3/common/util/u0;->a()V

    .line 110
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/offline/b0;->l(Landroidx/media3/common/util/u0;)V

    .line 113
    throw p1

    .line 114
    :cond_5
    new-instance p1, Ljava/lang/InterruptedException;

    .line 116
    invoke-direct {p1}, Ljava/lang/InterruptedException;-><init>()V

    .line 119
    throw p1
.end method

.method protected final h(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;Z)Landroidx/media3/exoplayer/offline/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/datasource/o;",
            "Landroidx/media3/datasource/v;",
            "Z)TM;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/offline/a0;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/media3/exoplayer/offline/a0;-><init>(Landroidx/media3/exoplayer/offline/b0;Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;)V

    .line 6
    invoke-virtual {p0, v0, p3}, Landroidx/media3/exoplayer/offline/b0;->f(Lcom/google/common/base/s0;Z)Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Landroidx/media3/exoplayer/offline/w;

    .line 12
    return-object p1
.end method

.method protected abstract i(Landroidx/media3/datasource/o;Landroidx/media3/exoplayer/offline/w;Z)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/datasource/o;",
            "TM;Z)",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/offline/b0$d;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/InterruptedException;
        }
    .end annotation
.end method

.method public final remove()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/b0;->f:Landroidx/media3/datasource/cache/a$d;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/datasource/cache/a$d;->e()Landroidx/media3/datasource/cache/a;

    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/b0;->c:Landroidx/media3/datasource/v;

    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-virtual {p0, v0, v1, v2}, Landroidx/media3/exoplayer/offline/b0;->h(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;Z)Landroidx/media3/exoplayer/offline/w;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {p0, v0, v1, v2}, Landroidx/media3/exoplayer/offline/b0;->i(Landroidx/media3/datasource/o;Landroidx/media3/exoplayer/offline/w;Z)Ljava/util/List;

    .line 17
    move-result-object v0

    .line 18
    const/4 v1, 0x0

    .line 19
    :goto_0
    move-object v2, v0

    .line 20
    check-cast v2, Ljava/util/ArrayList;

    .line 22
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 25
    move-result v3

    .line 26
    if-ge v1, v3, :cond_0

    .line 28
    iget-object v3, p0, Landroidx/media3/exoplayer/offline/b0;->g:Landroidx/media3/datasource/cache/Cache;

    .line 30
    iget-object v4, p0, Landroidx/media3/exoplayer/offline/b0;->h:Landroidx/media3/datasource/cache/f;

    .line 32
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Landroidx/media3/exoplayer/offline/b0$d;

    .line 38
    iget-object v2, v2, Landroidx/media3/exoplayer/offline/b0$d;->b:Landroidx/media3/datasource/v;

    .line 40
    invoke-interface {v4, v2}, Landroidx/media3/datasource/cache/f;->b(Landroidx/media3/datasource/v;)Ljava/lang/String;

    .line 43
    move-result-object v2

    .line 44
    invoke-interface {v3, v2}, Landroidx/media3/datasource/cache/Cache;->g(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    add-int/lit8 v1, v1, 0x1

    .line 49
    goto :goto_0

    .line 50
    :catchall_0
    move-exception v0

    .line 51
    goto :goto_3

    .line 52
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/b0;->g:Landroidx/media3/datasource/cache/Cache;

    .line 54
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/b0;->h:Landroidx/media3/datasource/cache/f;

    .line 56
    iget-object v2, p0, Landroidx/media3/exoplayer/offline/b0;->c:Landroidx/media3/datasource/v;

    .line 58
    invoke-interface {v1, v2}, Landroidx/media3/datasource/cache/f;->b(Landroidx/media3/datasource/v;)Ljava/lang/String;

    .line 61
    move-result-object v1

    .line 62
    invoke-interface {v0, v1}, Landroidx/media3/datasource/cache/Cache;->g(Ljava/lang/String;)V

    .line 65
    return-void

    .line 66
    :catch_0
    :goto_1
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/b0;->g:Landroidx/media3/datasource/cache/Cache;

    .line 68
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/b0;->h:Landroidx/media3/datasource/cache/f;

    .line 70
    iget-object v2, p0, Landroidx/media3/exoplayer/offline/b0;->c:Landroidx/media3/datasource/v;

    .line 72
    invoke-interface {v1, v2}, Landroidx/media3/datasource/cache/f;->b(Landroidx/media3/datasource/v;)Ljava/lang/String;

    .line 75
    move-result-object v1

    .line 76
    invoke-interface {v0, v1}, Landroidx/media3/datasource/cache/Cache;->g(Ljava/lang/String;)V

    .line 79
    goto :goto_2

    .line 80
    :catch_1
    :try_start_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 87
    goto :goto_1

    .line 88
    :goto_2
    return-void

    .line 89
    :goto_3
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/b0;->g:Landroidx/media3/datasource/cache/Cache;

    .line 91
    iget-object v2, p0, Landroidx/media3/exoplayer/offline/b0;->h:Landroidx/media3/datasource/cache/f;

    .line 93
    iget-object v3, p0, Landroidx/media3/exoplayer/offline/b0;->c:Landroidx/media3/datasource/v;

    .line 95
    invoke-interface {v2, v3}, Landroidx/media3/datasource/cache/f;->b(Landroidx/media3/datasource/v;)Ljava/lang/String;

    .line 98
    move-result-object v2

    .line 99
    invoke-interface {v1, v2}, Landroidx/media3/datasource/cache/Cache;->g(Ljava/lang/String;)V

    .line 102
    throw v0
.end method
