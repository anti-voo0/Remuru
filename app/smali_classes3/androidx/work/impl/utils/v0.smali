.class public Landroidx/work/impl/utils/v0;
.super Ljava/lang/Object;
.source "WorkProgressUpdater.java"

# interfaces
.implements Landroidx/work/r0;


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation


# static fields
.field static final c:Ljava/lang/String;


# instance fields
.field final a:Landroidx/work/impl/WorkDatabase;

.field final b:Landroidx/work/impl/utils/taskexecutor/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, "WorkProgressUpdater"

    .line 3
    invoke-static {v0}, Landroidx/work/d0;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/work/impl/utils/v0;->c:Ljava/lang/String;

    .line 9
    return-void
.end method

.method public constructor <init>(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;)V
    .locals 0
    .param p1    # Landroidx/work/impl/WorkDatabase;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/work/impl/utils/taskexecutor/b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "workDatabase",
            "taskExecutor"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/work/impl/utils/v0;->a:Landroidx/work/impl/WorkDatabase;

    .line 6
    iput-object p2, p0, Landroidx/work/impl/utils/v0;->b:Landroidx/work/impl/utils/taskexecutor/b;

    .line 8
    return-void
.end method

.method public static synthetic b(Landroidx/work/impl/utils/v0;Ljava/util/UUID;Landroidx/work/g;)Ljava/lang/Void;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 7
    move-result-object v0

    .line 8
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 15
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    iget-object p1, p0, Landroidx/work/impl/utils/v0;->a:Landroidx/work/impl/WorkDatabase;

    .line 23
    invoke-virtual {p1}, Landroidx/room/u1;->j()V

    .line 26
    :try_start_0
    iget-object p1, p0, Landroidx/work/impl/utils/v0;->a:Landroidx/work/impl/WorkDatabase;

    .line 28
    invoke-virtual {p1}, Landroidx/work/impl/WorkDatabase;->y0()Landroidx/work/impl/model/y;

    .line 31
    move-result-object p1

    .line 32
    invoke-interface {p1, v0}, Landroidx/work/impl/model/y;->G(Ljava/lang/String;)Landroidx/work/impl/model/x;

    .line 35
    move-result-object p1

    .line 36
    if-eqz p1, :cond_1

    .line 38
    iget-object p1, p1, Landroidx/work/impl/model/x;->b:Landroidx/work/z0$c;

    .line 40
    sget-object v1, Landroidx/work/z0$c;->RUNNING:Landroidx/work/z0$c;

    .line 42
    if-ne p1, v1, :cond_0

    .line 44
    new-instance p1, Landroidx/work/impl/model/t;

    .line 46
    invoke-direct {p1, v0, p2}, Landroidx/work/impl/model/t;-><init>(Ljava/lang/String;Landroidx/work/g;)V

    .line 49
    iget-object p2, p0, Landroidx/work/impl/utils/v0;->a:Landroidx/work/impl/WorkDatabase;

    .line 51
    invoke-virtual {p2}, Landroidx/work/impl/WorkDatabase;->x0()Landroidx/work/impl/model/u;

    .line 54
    move-result-object p2

    .line 55
    invoke-interface {p2, p1}, Landroidx/work/impl/model/u;->l(Landroidx/work/impl/model/t;)V

    .line 58
    goto :goto_0

    .line 59
    :catchall_0
    move-exception p1

    .line 60
    goto :goto_1

    .line 61
    :cond_0
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    :goto_0
    iget-object p1, p0, Landroidx/work/impl/utils/v0;->a:Landroidx/work/impl/WorkDatabase;

    .line 70
    invoke-virtual {p1}, Landroidx/room/u1;->n0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    iget-object p0, p0, Landroidx/work/impl/utils/v0;->a:Landroidx/work/impl/WorkDatabase;

    .line 75
    invoke-virtual {p0}, Landroidx/room/u1;->t()V

    .line 78
    const/4 p0, 0x0

    .line 79
    return-object p0

    .line 80
    :cond_1
    :try_start_1
    const-string p1, "Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result."

    .line 82
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 84
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 87
    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 88
    :goto_1
    :try_start_2
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 91
    move-result-object p2

    .line 92
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 96
    :catchall_1
    move-exception p1

    .line 97
    iget-object p0, p0, Landroidx/work/impl/utils/v0;->a:Landroidx/work/impl/WorkDatabase;

    .line 99
    invoke-virtual {p0}, Landroidx/room/u1;->t()V

    .line 102
    throw p1
.end method


# virtual methods
.method public a(Landroid/content/Context;Ljava/util/UUID;Landroidx/work/g;)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/UUID;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroidx/work/g;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10,
            0x10
        }
        names = {
            "context",
            "id",
            "data"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/UUID;",
            "Landroidx/work/g;",
            ")",
            "Lcom/google/common/util/concurrent/t1<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/work/impl/utils/v0;->b:Landroidx/work/impl/utils/taskexecutor/b;

    .line 3
    invoke-interface {p1}, Landroidx/work/impl/utils/taskexecutor/b;->d()Landroidx/work/impl/utils/taskexecutor/a;

    .line 6
    move-result-object p1

    .line 7
    new-instance v0, Landroidx/work/impl/utils/u0;

    .line 9
    invoke-direct {v0, p0, p2, p3}, Landroidx/work/impl/utils/u0;-><init>(Landroidx/work/impl/utils/v0;Ljava/util/UUID;Landroidx/work/g;)V

    .line 12
    const-string p2, "updateProgress"

    .line 14
    invoke-static {p1, p2, v0}, Landroidx/work/a0;->f(Ljava/util/concurrent/Executor;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lcom/google/common/util/concurrent/t1;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
