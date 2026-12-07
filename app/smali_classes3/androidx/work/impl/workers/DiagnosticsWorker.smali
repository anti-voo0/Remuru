.class public final Landroidx/work/impl/workers/DiagnosticsWorker;
.super Landroidx/work/Worker;
.source "DiagnosticsWorker.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/work/impl/workers/DiagnosticsWorker;",
        "Landroidx/work/Worker;",
        "Landroid/content/Context;",
        "context",
        "Landroidx/work/WorkerParameters;",
        "parameters",
        "<init>",
        "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V",
        "Landroidx/work/c0$a;",
        "w",
        "()Landroidx/work/c0$a;",
        "work-runtime_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/work/WorkerParameters;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "parameters"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {p0, p1, p2}, Landroidx/work/Worker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    .line 14
    return-void
.end method


# virtual methods
.method public w()Landroidx/work/c0$a;
    .locals 9
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/c0;->b()Landroid/content/Context;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroidx/work/impl/c1;->O(Landroid/content/Context;)Landroidx/work/impl/c1;

    .line 8
    move-result-object v0

    .line 9
    const-string v1, "getInstance(applicationContext)"

    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    invoke-virtual {v0}, Landroidx/work/impl/c1;->U()Landroidx/work/impl/WorkDatabase;

    .line 17
    move-result-object v1

    .line 18
    const-string v2, "workManager.workDatabase"

    .line 20
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->y0()Landroidx/work/impl/model/y;

    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->w0()Landroidx/work/impl/model/r;

    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->z0()Landroidx/work/impl/model/f0;

    .line 34
    move-result-object v4

    .line 35
    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->v0()Landroidx/work/impl/model/m;

    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0}, Landroidx/work/impl/c1;->o()Landroidx/work/c;

    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Landroidx/work/c;->a()Landroidx/work/b;

    .line 46
    move-result-object v0

    .line 47
    invoke-interface {v0}, Landroidx/work/b;->currentTimeMillis()J

    .line 50
    move-result-wide v5

    .line 51
    sget-object v0, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 53
    const-wide/16 v7, 0x1

    .line 55
    invoke-virtual {v0, v7, v8}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 58
    move-result-wide v7

    .line 59
    sub-long/2addr v5, v7

    .line 60
    invoke-interface {v2, v5, v6}, Landroidx/work/impl/model/y;->D(J)Ljava/util/List;

    .line 63
    move-result-object v0

    .line 64
    invoke-interface {v2}, Landroidx/work/impl/model/y;->O()Ljava/util/List;

    .line 67
    move-result-object v5

    .line 68
    const/16 v6, 0xc8

    .line 70
    invoke-interface {v2, v6}, Landroidx/work/impl/model/y;->o(I)Ljava/util/List;

    .line 73
    move-result-object v2

    .line 74
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 77
    move-result v6

    .line 78
    if-nez v6, :cond_0

    .line 80
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 83
    move-result-object v6

    .line 84
    invoke-static {}, Landroidx/work/impl/workers/b;->a()Ljava/lang/String;

    .line 87
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 93
    move-result-object v6

    .line 94
    invoke-static {}, Landroidx/work/impl/workers/b;->a()Ljava/lang/String;

    .line 97
    invoke-static {v3, v4, v1, v0}, Landroidx/work/impl/workers/b;->b(Landroidx/work/impl/model/r;Landroidx/work/impl/model/f0;Landroidx/work/impl/model/m;Ljava/util/List;)Ljava/lang/String;

    .line 100
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    :cond_0
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 106
    move-result v0

    .line 107
    if-nez v0, :cond_1

    .line 109
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 112
    move-result-object v0

    .line 113
    invoke-static {}, Landroidx/work/impl/workers/b;->a()Ljava/lang/String;

    .line 116
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 122
    move-result-object v0

    .line 123
    invoke-static {}, Landroidx/work/impl/workers/b;->a()Ljava/lang/String;

    .line 126
    invoke-static {v3, v4, v1, v5}, Landroidx/work/impl/workers/b;->b(Landroidx/work/impl/model/r;Landroidx/work/impl/model/f0;Landroidx/work/impl/model/m;Ljava/util/List;)Ljava/lang/String;

    .line 129
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    :cond_1
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 135
    move-result v0

    .line 136
    if-nez v0, :cond_2

    .line 138
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 141
    move-result-object v0

    .line 142
    invoke-static {}, Landroidx/work/impl/workers/b;->a()Ljava/lang/String;

    .line 145
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 148
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 151
    move-result-object v0

    .line 152
    invoke-static {}, Landroidx/work/impl/workers/b;->a()Ljava/lang/String;

    .line 155
    invoke-static {v3, v4, v1, v2}, Landroidx/work/impl/workers/b;->b(Landroidx/work/impl/model/r;Landroidx/work/impl/model/f0;Landroidx/work/impl/model/m;Ljava/util/List;)Ljava/lang/String;

    .line 158
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 161
    :cond_2
    new-instance v0, Landroidx/work/c0$a$c;

    .line 163
    invoke-direct {v0}, Landroidx/work/c0$a$c;-><init>()V

    .line 166
    return-object v0
.end method
