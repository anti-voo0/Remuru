.class public Landroidx/work/impl/background/greedy/b;
.super Ljava/lang/Object;
.source "GreedyScheduler.java"

# interfaces
.implements Landroidx/work/impl/v;
.implements Landroidx/work/impl/constraints/f;
.implements Landroidx/work/impl/f;


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/work/impl/background/greedy/b$b;
    }
.end annotation


# static fields
.field private static final o:Ljava/lang/String;

.field private static final p:I = 0x5


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/work/impl/model/p;",
            "Lkotlinx/coroutines/m2;",
            ">;"
        }
    .end annotation
.end field

.field private c:Landroidx/work/impl/background/greedy/a;

.field private d:Z

.field private final e:Ljava/lang/Object;

.field private final f:Landroidx/work/impl/a0;

.field private final g:Landroidx/work/impl/t;

.field private final h:Landroidx/work/impl/x0;

.field private final i:Landroidx/work/c;

.field private final j:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/work/impl/model/p;",
            "Landroidx/work/impl/background/greedy/b$b;",
            ">;"
        }
    .end annotation
.end field

.field k:Ljava/lang/Boolean;

.field private final l:Landroidx/work/impl/constraints/i;

.field private final m:Landroidx/work/impl/utils/taskexecutor/b;

.field private final n:Landroidx/work/impl/background/greedy/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, "GreedyScheduler"

    .line 3
    invoke-static {v0}, Landroidx/work/d0;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/work/impl/background/greedy/b;->o:Ljava/lang/String;

    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/c;Landroidx/work/impl/constraints/trackers/n;Landroidx/work/impl/t;Landroidx/work/impl/x0;Landroidx/work/impl/utils/taskexecutor/b;)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/work/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroidx/work/impl/constraints/trackers/n;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Landroidx/work/impl/t;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p5    # Landroidx/work/impl/x0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p6    # Landroidx/work/impl/utils/taskexecutor/b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "context",
            "configuration",
            "trackers",
            "processor",
            "workLauncher",
            "taskExecutor"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/work/impl/background/greedy/b;->b:Ljava/util/Map;

    .line 11
    new-instance v0, Ljava/lang/Object;

    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 16
    iput-object v0, p0, Landroidx/work/impl/background/greedy/b;->e:Ljava/lang/Object;

    .line 18
    invoke-static {}, Landroidx/work/impl/a0;->create()Landroidx/work/impl/a0;

    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Landroidx/work/impl/background/greedy/b;->f:Landroidx/work/impl/a0;

    .line 24
    new-instance v0, Ljava/util/HashMap;

    .line 26
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 29
    iput-object v0, p0, Landroidx/work/impl/background/greedy/b;->j:Ljava/util/Map;

    .line 31
    iput-object p1, p0, Landroidx/work/impl/background/greedy/b;->a:Landroid/content/Context;

    .line 33
    invoke-virtual {p2}, Landroidx/work/c;->k()Landroidx/work/t0;

    .line 36
    move-result-object p1

    .line 37
    new-instance v0, Landroidx/work/impl/background/greedy/a;

    .line 39
    invoke-virtual {p2}, Landroidx/work/c;->a()Landroidx/work/b;

    .line 42
    move-result-object v1

    .line 43
    invoke-direct {v0, p0, p1, v1}, Landroidx/work/impl/background/greedy/a;-><init>(Landroidx/work/impl/v;Landroidx/work/t0;Landroidx/work/b;)V

    .line 46
    iput-object v0, p0, Landroidx/work/impl/background/greedy/b;->c:Landroidx/work/impl/background/greedy/a;

    .line 48
    new-instance v0, Landroidx/work/impl/background/greedy/d;

    .line 50
    invoke-direct {v0, p1, p5}, Landroidx/work/impl/background/greedy/d;-><init>(Landroidx/work/t0;Landroidx/work/impl/x0;)V

    .line 53
    iput-object v0, p0, Landroidx/work/impl/background/greedy/b;->n:Landroidx/work/impl/background/greedy/d;

    .line 55
    iput-object p6, p0, Landroidx/work/impl/background/greedy/b;->m:Landroidx/work/impl/utils/taskexecutor/b;

    .line 57
    new-instance p1, Landroidx/work/impl/constraints/i;

    .line 59
    invoke-direct {p1, p3}, Landroidx/work/impl/constraints/i;-><init>(Landroidx/work/impl/constraints/trackers/n;)V

    .line 62
    iput-object p1, p0, Landroidx/work/impl/background/greedy/b;->l:Landroidx/work/impl/constraints/i;

    .line 64
    iput-object p2, p0, Landroidx/work/impl/background/greedy/b;->i:Landroidx/work/c;

    .line 66
    iput-object p4, p0, Landroidx/work/impl/background/greedy/b;->g:Landroidx/work/impl/t;

    .line 68
    iput-object p5, p0, Landroidx/work/impl/background/greedy/b;->h:Landroidx/work/impl/x0;

    .line 70
    return-void
.end method

.method private f()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/background/greedy/b;->a:Landroid/content/Context;

    .line 3
    iget-object v1, p0, Landroidx/work/impl/background/greedy/b;->i:Landroidx/work/c;

    .line 5
    invoke-static {v0, v1}, Landroidx/work/impl/utils/i0;->b(Landroid/content/Context;Landroidx/work/c;)Z

    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Landroidx/work/impl/background/greedy/b;->k:Ljava/lang/Boolean;

    .line 15
    return-void
.end method

.method private g()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/work/impl/background/greedy/b;->d:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/work/impl/background/greedy/b;->g:Landroidx/work/impl/t;

    .line 7
    invoke-virtual {v0, p0}, Landroidx/work/impl/t;->e(Landroidx/work/impl/f;)V

    .line 10
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Landroidx/work/impl/background/greedy/b;->d:Z

    .line 13
    :cond_0
    return-void
.end method

.method private h(Landroidx/work/impl/model/p;)V
    .locals 2
    .param p1    # Landroidx/work/impl/model/p;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "id"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/background/greedy/b;->e:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/work/impl/background/greedy/b;->b:Ljava/util/Map;

    .line 6
    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Lkotlinx/coroutines/m2;

    .line 12
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    if-eqz v1, :cond_0

    .line 15
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 18
    move-result-object v0

    .line 19
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    const/4 p1, 0x0

    .line 26
    invoke-interface {v1, p1}, Lkotlinx/coroutines/m2;->d(Ljava/util/concurrent/CancellationException;)V

    .line 29
    :cond_0
    return-void

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    throw p1
.end method

.method private j(Landroidx/work/impl/model/x;)J
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "workSpec"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/background/greedy/b;->e:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {p1}, Landroidx/work/impl/model/d0;->a(Landroidx/work/impl/model/x;)Landroidx/work/impl/model/p;

    .line 7
    move-result-object v1

    .line 8
    iget-object v2, p0, Landroidx/work/impl/background/greedy/b;->j:Ljava/util/Map;

    .line 10
    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    move-result-object v2

    .line 14
    check-cast v2, Landroidx/work/impl/background/greedy/b$b;

    .line 16
    if-nez v2, :cond_0

    .line 18
    new-instance v2, Landroidx/work/impl/background/greedy/b$b;

    .line 20
    iget v3, p1, Landroidx/work/impl/model/x;->k:I

    .line 22
    iget-object v4, p0, Landroidx/work/impl/background/greedy/b;->i:Landroidx/work/c;

    .line 24
    invoke-virtual {v4}, Landroidx/work/c;->a()Landroidx/work/b;

    .line 27
    move-result-object v4

    .line 28
    invoke-interface {v4}, Landroidx/work/b;->currentTimeMillis()J

    .line 31
    move-result-wide v4

    .line 32
    const/4 v6, 0x0

    .line 33
    invoke-direct {v2, v3, v4, v5, v6}, Landroidx/work/impl/background/greedy/b$b;-><init>(IJLandroidx/work/impl/background/greedy/b$a;)V

    .line 36
    iget-object v3, p0, Landroidx/work/impl/background/greedy/b;->j:Ljava/util/Map;

    .line 38
    invoke-interface {v3, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception p1

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    :goto_0
    iget-wide v3, v2, Landroidx/work/impl/background/greedy/b$b;->b:J

    .line 46
    iget p1, p1, Landroidx/work/impl/model/x;->k:I

    .line 48
    iget v1, v2, Landroidx/work/impl/background/greedy/b$b;->a:I

    .line 50
    sub-int/2addr p1, v1

    .line 51
    add-int/lit8 p1, p1, -0x5

    .line 53
    const/4 v1, 0x0

    .line 54
    invoke-static {p1, v1}, Ljava/lang/Math;->max(II)I

    .line 57
    move-result p1

    .line 58
    int-to-long v1, p1

    .line 59
    const-wide/16 v5, 0x7530

    .line 61
    mul-long/2addr v1, v5

    .line 62
    add-long/2addr v1, v3

    .line 63
    monitor-exit v0

    .line 64
    return-wide v1

    .line 65
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    throw p1
.end method


# virtual methods
.method public a()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public b(Ljava/lang/String;)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "workSpecId"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/background/greedy/b;->k:Ljava/lang/Boolean;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-direct {p0}, Landroidx/work/impl/background/greedy/b;->f()V

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/work/impl/background/greedy/b;->k:Ljava/lang/Boolean;

    .line 10
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 16
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    return-void

    .line 24
    :cond_1
    invoke-direct {p0}, Landroidx/work/impl/background/greedy/b;->g()V

    .line 27
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    iget-object v0, p0, Landroidx/work/impl/background/greedy/b;->c:Landroidx/work/impl/background/greedy/a;

    .line 36
    if-eqz v0, :cond_2

    .line 38
    invoke-virtual {v0, p1}, Landroidx/work/impl/background/greedy/a;->b(Ljava/lang/String;)V

    .line 41
    :cond_2
    iget-object v0, p0, Landroidx/work/impl/background/greedy/b;->f:Landroidx/work/impl/a0;

    .line 43
    invoke-interface {v0, p1}, Landroidx/work/impl/a0;->remove(Ljava/lang/String;)Ljava/util/List;

    .line 46
    move-result-object p1

    .line 47
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 50
    move-result-object p1

    .line 51
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_3

    .line 57
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Landroidx/work/impl/z;

    .line 63
    iget-object v1, p0, Landroidx/work/impl/background/greedy/b;->n:Landroidx/work/impl/background/greedy/d;

    .line 65
    invoke-virtual {v1, v0}, Landroidx/work/impl/background/greedy/d;->b(Landroidx/work/impl/z;)V

    .line 68
    iget-object v1, p0, Landroidx/work/impl/background/greedy/b;->h:Landroidx/work/impl/x0;

    .line 70
    invoke-interface {v1, v0}, Landroidx/work/impl/x0;->e(Landroidx/work/impl/z;)V

    .line 73
    goto :goto_0

    .line 74
    :cond_3
    return-void
.end method

.method public varargs c([Landroidx/work/impl/model/x;)V
    .locals 11
    .param p1    # [Landroidx/work/impl/model/x;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "workSpecs"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/background/greedy/b;->k:Ljava/lang/Boolean;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-direct {p0}, Landroidx/work/impl/background/greedy/b;->f()V

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/work/impl/background/greedy/b;->k:Ljava/lang/Boolean;

    .line 10
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 16
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    return-void

    .line 24
    :cond_1
    invoke-direct {p0}, Landroidx/work/impl/background/greedy/b;->g()V

    .line 27
    new-instance v0, Ljava/util/HashSet;

    .line 29
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 32
    new-instance v1, Ljava/util/HashSet;

    .line 34
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 37
    array-length v2, p1

    .line 38
    const/4 v3, 0x0

    .line 39
    :goto_0
    if-ge v3, v2, :cond_8

    .line 41
    aget-object v4, p1, v3

    .line 43
    invoke-static {v4}, Landroidx/work/impl/model/d0;->a(Landroidx/work/impl/model/x;)Landroidx/work/impl/model/p;

    .line 46
    move-result-object v5

    .line 47
    iget-object v6, p0, Landroidx/work/impl/background/greedy/b;->f:Landroidx/work/impl/a0;

    .line 49
    invoke-interface {v6, v5}, Landroidx/work/impl/a0;->b(Landroidx/work/impl/model/p;)Z

    .line 52
    move-result v5

    .line 53
    if-eqz v5, :cond_2

    .line 55
    goto/16 :goto_1

    .line 57
    :cond_2
    invoke-direct {p0, v4}, Landroidx/work/impl/background/greedy/b;->j(Landroidx/work/impl/model/x;)J

    .line 60
    move-result-wide v5

    .line 61
    invoke-virtual {v4}, Landroidx/work/impl/model/x;->c()J

    .line 64
    move-result-wide v7

    .line 65
    invoke-static {v7, v8, v5, v6}, Ljava/lang/Math;->max(JJ)J

    .line 68
    move-result-wide v5

    .line 69
    iget-object v7, p0, Landroidx/work/impl/background/greedy/b;->i:Landroidx/work/c;

    .line 71
    invoke-virtual {v7}, Landroidx/work/c;->a()Landroidx/work/b;

    .line 74
    move-result-object v7

    .line 75
    invoke-interface {v7}, Landroidx/work/b;->currentTimeMillis()J

    .line 78
    move-result-wide v7

    .line 79
    iget-object v9, v4, Landroidx/work/impl/model/x;->b:Landroidx/work/z0$c;

    .line 81
    sget-object v10, Landroidx/work/z0$c;->ENQUEUED:Landroidx/work/z0$c;

    .line 83
    if-ne v9, v10, :cond_7

    .line 85
    cmp-long v7, v7, v5

    .line 87
    if-gez v7, :cond_3

    .line 89
    iget-object v7, p0, Landroidx/work/impl/background/greedy/b;->c:Landroidx/work/impl/background/greedy/a;

    .line 91
    if-eqz v7, :cond_7

    .line 93
    invoke-virtual {v7, v4, v5, v6}, Landroidx/work/impl/background/greedy/a;->a(Landroidx/work/impl/model/x;J)V

    .line 96
    goto :goto_1

    .line 97
    :cond_3
    invoke-virtual {v4}, Landroidx/work/impl/model/x;->J()Z

    .line 100
    move-result v5

    .line 101
    if-eqz v5, :cond_6

    .line 103
    iget-object v5, v4, Landroidx/work/impl/model/x;->j:Landroidx/work/e;

    .line 105
    invoke-virtual {v5}, Landroidx/work/e;->j()Z

    .line 108
    move-result v6

    .line 109
    if-eqz v6, :cond_4

    .line 111
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 114
    move-result-object v5

    .line 115
    invoke-virtual {v4}, Landroidx/work/impl/model/x;->toString()Ljava/lang/String;

    .line 118
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    goto :goto_1

    .line 122
    :cond_4
    invoke-virtual {v5}, Landroidx/work/e;->g()Z

    .line 125
    move-result v5

    .line 126
    if-eqz v5, :cond_5

    .line 128
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 131
    move-result-object v5

    .line 132
    invoke-virtual {v4}, Landroidx/work/impl/model/x;->toString()Ljava/lang/String;

    .line 135
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 138
    goto :goto_1

    .line 139
    :cond_5
    invoke-virtual {v0, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 142
    iget-object v4, v4, Landroidx/work/impl/model/x;->a:Ljava/lang/String;

    .line 144
    invoke-virtual {v1, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 147
    goto :goto_1

    .line 148
    :cond_6
    iget-object v5, p0, Landroidx/work/impl/background/greedy/b;->f:Landroidx/work/impl/a0;

    .line 150
    invoke-static {v4}, Landroidx/work/impl/model/d0;->a(Landroidx/work/impl/model/x;)Landroidx/work/impl/model/p;

    .line 153
    move-result-object v6

    .line 154
    invoke-interface {v5, v6}, Landroidx/work/impl/a0;->b(Landroidx/work/impl/model/p;)Z

    .line 157
    move-result v5

    .line 158
    if-nez v5, :cond_7

    .line 160
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 163
    move-result-object v5

    .line 164
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    iget-object v5, p0, Landroidx/work/impl/background/greedy/b;->f:Landroidx/work/impl/a0;

    .line 169
    invoke-interface {v5, v4}, Landroidx/work/impl/a0;->d(Landroidx/work/impl/model/x;)Landroidx/work/impl/z;

    .line 172
    move-result-object v4

    .line 173
    iget-object v5, p0, Landroidx/work/impl/background/greedy/b;->n:Landroidx/work/impl/background/greedy/d;

    .line 175
    invoke-virtual {v5, v4}, Landroidx/work/impl/background/greedy/d;->c(Landroidx/work/impl/z;)V

    .line 178
    iget-object v5, p0, Landroidx/work/impl/background/greedy/b;->h:Landroidx/work/impl/x0;

    .line 180
    invoke-interface {v5, v4}, Landroidx/work/impl/x0;->b(Landroidx/work/impl/z;)V

    .line 183
    :cond_7
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 185
    goto/16 :goto_0

    .line 187
    :cond_8
    iget-object p1, p0, Landroidx/work/impl/background/greedy/b;->e:Ljava/lang/Object;

    .line 189
    monitor-enter p1

    .line 190
    :try_start_0
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    .line 193
    move-result v2

    .line 194
    if-nez v2, :cond_a

    .line 196
    const-string v2, ","

    .line 198
    invoke-static {v2, v1}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 201
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 204
    move-result-object v1

    .line 205
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 208
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 211
    move-result-object v0

    .line 212
    :cond_9
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 215
    move-result v1

    .line 216
    if-eqz v1, :cond_a

    .line 218
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 221
    move-result-object v1

    .line 222
    check-cast v1, Landroidx/work/impl/model/x;

    .line 224
    invoke-static {v1}, Landroidx/work/impl/model/d0;->a(Landroidx/work/impl/model/x;)Landroidx/work/impl/model/p;

    .line 227
    move-result-object v2

    .line 228
    iget-object v3, p0, Landroidx/work/impl/background/greedy/b;->b:Ljava/util/Map;

    .line 230
    invoke-interface {v3, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 233
    move-result v3

    .line 234
    if-nez v3, :cond_9

    .line 236
    iget-object v3, p0, Landroidx/work/impl/background/greedy/b;->l:Landroidx/work/impl/constraints/i;

    .line 238
    iget-object v4, p0, Landroidx/work/impl/background/greedy/b;->m:Landroidx/work/impl/utils/taskexecutor/b;

    .line 240
    invoke-interface {v4}, Landroidx/work/impl/utils/taskexecutor/b;->a()Lkotlinx/coroutines/m0;

    .line 243
    move-result-object v4

    .line 244
    invoke-static {v3, v1, v4, p0}, Landroidx/work/impl/constraints/j;->c(Landroidx/work/impl/constraints/i;Landroidx/work/impl/model/x;Lkotlinx/coroutines/m0;Landroidx/work/impl/constraints/f;)Lkotlinx/coroutines/m2;

    .line 247
    move-result-object v1

    .line 248
    iget-object v3, p0, Landroidx/work/impl/background/greedy/b;->b:Ljava/util/Map;

    .line 250
    invoke-interface {v3, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 253
    goto :goto_2

    .line 254
    :catchall_0
    move-exception v0

    .line 255
    goto :goto_3

    .line 256
    :cond_a
    monitor-exit p1

    .line 257
    return-void

    .line 258
    :goto_3
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 259
    throw v0
.end method

.method public d(Landroidx/work/impl/model/p;Z)V
    .locals 2
    .param p1    # Landroidx/work/impl/model/p;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "id",
            "needsReschedule"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/background/greedy/b;->f:Landroidx/work/impl/a0;

    .line 3
    invoke-interface {v0, p1}, Landroidx/work/impl/a0;->c(Landroidx/work/impl/model/p;)Landroidx/work/impl/z;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v1, p0, Landroidx/work/impl/background/greedy/b;->n:Landroidx/work/impl/background/greedy/d;

    .line 11
    invoke-virtual {v1, v0}, Landroidx/work/impl/background/greedy/d;->b(Landroidx/work/impl/z;)V

    .line 14
    :cond_0
    invoke-direct {p0, p1}, Landroidx/work/impl/background/greedy/b;->h(Landroidx/work/impl/model/p;)V

    .line 17
    if-nez p2, :cond_1

    .line 19
    iget-object p2, p0, Landroidx/work/impl/background/greedy/b;->e:Ljava/lang/Object;

    .line 21
    monitor-enter p2

    .line 22
    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/background/greedy/b;->j:Ljava/util/Map;

    .line 24
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    monitor-exit p2

    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    throw p1

    .line 32
    :cond_1
    return-void
.end method

.method public e(Landroidx/work/impl/model/x;Landroidx/work/impl/constraints/b;)V
    .locals 1
    .param p1    # Landroidx/work/impl/model/x;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/work/impl/constraints/b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "workSpec",
            "state"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/work/impl/model/d0;->a(Landroidx/work/impl/model/x;)Landroidx/work/impl/model/p;

    .line 4
    move-result-object p1

    .line 5
    instance-of v0, p2, Landroidx/work/impl/constraints/b$a;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object p2, p0, Landroidx/work/impl/background/greedy/b;->f:Landroidx/work/impl/a0;

    .line 11
    invoke-interface {p2, p1}, Landroidx/work/impl/a0;->b(Landroidx/work/impl/model/p;)Z

    .line 14
    move-result p2

    .line 15
    if-nez p2, :cond_1

    .line 17
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 20
    move-result-object p2

    .line 21
    invoke-virtual {p1}, Landroidx/work/impl/model/p;->toString()Ljava/lang/String;

    .line 24
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    iget-object p2, p0, Landroidx/work/impl/background/greedy/b;->f:Landroidx/work/impl/a0;

    .line 29
    invoke-interface {p2, p1}, Landroidx/work/impl/a0;->e(Landroidx/work/impl/model/p;)Landroidx/work/impl/z;

    .line 32
    move-result-object p1

    .line 33
    iget-object p2, p0, Landroidx/work/impl/background/greedy/b;->n:Landroidx/work/impl/background/greedy/d;

    .line 35
    invoke-virtual {p2, p1}, Landroidx/work/impl/background/greedy/d;->c(Landroidx/work/impl/z;)V

    .line 38
    iget-object p2, p0, Landroidx/work/impl/background/greedy/b;->h:Landroidx/work/impl/x0;

    .line 40
    invoke-interface {p2, p1}, Landroidx/work/impl/x0;->b(Landroidx/work/impl/z;)V

    .line 43
    return-void

    .line 44
    :cond_0
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p1}, Landroidx/work/impl/model/p;->toString()Ljava/lang/String;

    .line 51
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    iget-object v0, p0, Landroidx/work/impl/background/greedy/b;->f:Landroidx/work/impl/a0;

    .line 56
    invoke-interface {v0, p1}, Landroidx/work/impl/a0;->c(Landroidx/work/impl/model/p;)Landroidx/work/impl/z;

    .line 59
    move-result-object p1

    .line 60
    if-eqz p1, :cond_1

    .line 62
    iget-object v0, p0, Landroidx/work/impl/background/greedy/b;->n:Landroidx/work/impl/background/greedy/d;

    .line 64
    invoke-virtual {v0, p1}, Landroidx/work/impl/background/greedy/d;->b(Landroidx/work/impl/z;)V

    .line 67
    check-cast p2, Landroidx/work/impl/constraints/b$b;

    .line 69
    invoke-virtual {p2}, Landroidx/work/impl/constraints/b$b;->d()I

    .line 72
    move-result p2

    .line 73
    iget-object v0, p0, Landroidx/work/impl/background/greedy/b;->h:Landroidx/work/impl/x0;

    .line 75
    invoke-interface {v0, p1, p2}, Landroidx/work/impl/x0;->a(Landroidx/work/impl/z;I)V

    .line 78
    :cond_1
    return-void
.end method

.method public i(Landroidx/work/impl/background/greedy/a;)V
    .locals 0
    .param p1    # Landroidx/work/impl/background/greedy/a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "delayedWorkTracker"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/work/impl/background/greedy/b;->c:Landroidx/work/impl/background/greedy/a;

    .line 3
    return-void
.end method
