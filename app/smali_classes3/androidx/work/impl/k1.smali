.class public final Landroidx/work/impl/k1;
.super Ljava/lang/Object;
.source "WorkerWrapper.kt"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/work/impl/k1$a;,
        Landroidx/work/impl/k1$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nWorkerWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,607:1\n29#2:608\n29#2:609\n27#2:610\n32#2:611\n19#2:612\n19#2:613\n24#2:614\n24#2:615\n24#2:616\n24#2:617\n19#2:618\n*S KotlinDebug\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper\n*L\n206#1:608\n240#1:609\n315#1:610\n318#1:611\n354#1:612\n367#1:613\n374#1:614\n381#1:615\n384#1:616\n477#1:617\n151#1:618\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b4\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010 \n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001:\u0002(.B\u0011\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0082@\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000b2\u0008\u0010\n\u001a\u0004\u0018\u00010\tH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u0011J\u000f\u0010\u001b\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u0014J\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\rJ\u001d\u0010\u001f\u001a\u00020\u00152\u000c\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u001dH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0013\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\u000b0!\u00a2\u0006\u0004\u0008\"\u0010#J\u0017\u0010$\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000eH\u0007\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010&\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007\u00a2\u0006\u0004\u0008&\u0010\rR\u0017\u0010,\u001a\u00020\'8\u0006\u00a2\u0006\u000c\n\u0004\u0008(\u0010)\u001a\u0004\u0008*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008.\u0010/R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00081\u00102R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u00105R\u0016\u0010:\u001a\u0004\u0018\u0001078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008D\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008H\u0010IR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008L\u0010MR\u0014\u0010Q\u001a\u00020O8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010PR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008S\u0010TR\u001a\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008*\u0010VR\u0014\u0010W\u001a\u00020\u00158\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u00102R\u0014\u0010Z\u001a\u00020X8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008$\u0010YR\u0011\u0010]\u001a\u00020[8F\u00a2\u0006\u0006\u001a\u0004\u0008S\u0010\\\u00a8\u0006^"
    }
    d2 = {
        "Landroidx/work/impl/k1;",
        "",
        "Landroidx/work/impl/k1$a;",
        "builder",
        "<init>",
        "(Landroidx/work/impl/k1$a;)V",
        "Landroidx/work/impl/k1$b;",
        "v",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/work/c0$a;",
        "result",
        "",
        "r",
        "(Landroidx/work/c0$a;)Z",
        "",
        "stopReason",
        "u",
        "(I)Z",
        "n",
        "z",
        "()Z",
        "",
        "workSpecId",
        "",
        "p",
        "(Ljava/lang/String;)V",
        "s",
        "t",
        "y",
        "",
        "tags",
        "k",
        "(Ljava/util/List;)Ljava/lang/String;",
        "Lcom/google/common/util/concurrent/t1;",
        "q",
        "()Lcom/google/common/util/concurrent/t1;",
        "o",
        "(I)V",
        "x",
        "Landroidx/work/impl/model/x;",
        "a",
        "Landroidx/work/impl/model/x;",
        "m",
        "()Landroidx/work/impl/model/x;",
        "workSpec",
        "Landroid/content/Context;",
        "b",
        "Landroid/content/Context;",
        "appContext",
        "c",
        "Ljava/lang/String;",
        "Landroidx/work/WorkerParameters$a;",
        "d",
        "Landroidx/work/WorkerParameters$a;",
        "runtimeExtras",
        "Landroidx/work/c0;",
        "e",
        "Landroidx/work/c0;",
        "builderWorker",
        "Landroidx/work/impl/utils/taskexecutor/b;",
        "f",
        "Landroidx/work/impl/utils/taskexecutor/b;",
        "workTaskExecutor",
        "Landroidx/work/c;",
        "g",
        "Landroidx/work/c;",
        "configuration",
        "Landroidx/work/b;",
        "h",
        "Landroidx/work/b;",
        "clock",
        "Landroidx/work/impl/foreground/a;",
        "i",
        "Landroidx/work/impl/foreground/a;",
        "foregroundProcessor",
        "Landroidx/work/impl/WorkDatabase;",
        "j",
        "Landroidx/work/impl/WorkDatabase;",
        "workDatabase",
        "Landroidx/work/impl/model/y;",
        "Landroidx/work/impl/model/y;",
        "workSpecDao",
        "Landroidx/work/impl/model/b;",
        "l",
        "Landroidx/work/impl/model/b;",
        "dependencyDao",
        "Ljava/util/List;",
        "workDescription",
        "Lkotlinx/coroutines/a0;",
        "Lkotlinx/coroutines/a0;",
        "workerJob",
        "Landroidx/work/impl/model/p;",
        "()Landroidx/work/impl/model/p;",
        "workGenerationalId",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nWorkerWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,607:1\n29#2:608\n29#2:609\n27#2:610\n32#2:611\n19#2:612\n19#2:613\n24#2:614\n24#2:615\n24#2:616\n24#2:617\n19#2:618\n*S KotlinDebug\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper\n*L\n206#1:608\n240#1:609\n315#1:610\n318#1:611\n354#1:612\n367#1:613\n374#1:614\n381#1:615\n384#1:616\n477#1:617\n151#1:618\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroidx/work/impl/model/x;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroid/content/Context;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/work/WorkerParameters$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/work/c0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final f:Landroidx/work/impl/utils/taskexecutor/b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/work/c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Landroidx/work/b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Landroidx/work/impl/foreground/a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Landroidx/work/impl/WorkDatabase;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Landroidx/work/impl/model/y;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:Landroidx/work/impl/model/b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final m:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final n:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final o:Lkotlinx/coroutines/a0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/work/impl/k1$a;)V
    .locals 2
    .param p1    # Landroidx/work/impl/k1$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "builder"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    invoke-virtual {p1}, Landroidx/work/impl/k1$a;->h()Landroidx/work/impl/model/x;

    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 15
    invoke-virtual {p1}, Landroidx/work/impl/k1$a;->b()Landroid/content/Context;

    .line 18
    move-result-object v1

    .line 19
    iput-object v1, p0, Landroidx/work/impl/k1;->b:Landroid/content/Context;

    .line 21
    iget-object v0, v0, Landroidx/work/impl/model/x;->a:Ljava/lang/String;

    .line 23
    iput-object v0, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 25
    invoke-virtual {p1}, Landroidx/work/impl/k1$a;->e()Landroidx/work/WorkerParameters$a;

    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Landroidx/work/impl/k1;->d:Landroidx/work/WorkerParameters$a;

    .line 31
    invoke-virtual {p1}, Landroidx/work/impl/k1$a;->j()Landroidx/work/c0;

    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, Landroidx/work/impl/k1;->e:Landroidx/work/c0;

    .line 37
    invoke-virtual {p1}, Landroidx/work/impl/k1$a;->i()Landroidx/work/impl/utils/taskexecutor/b;

    .line 40
    move-result-object v0

    .line 41
    iput-object v0, p0, Landroidx/work/impl/k1;->f:Landroidx/work/impl/utils/taskexecutor/b;

    .line 43
    invoke-virtual {p1}, Landroidx/work/impl/k1$a;->c()Landroidx/work/c;

    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Landroidx/work/impl/k1;->g:Landroidx/work/c;

    .line 49
    invoke-virtual {v0}, Landroidx/work/c;->a()Landroidx/work/b;

    .line 52
    move-result-object v0

    .line 53
    iput-object v0, p0, Landroidx/work/impl/k1;->h:Landroidx/work/b;

    .line 55
    invoke-virtual {p1}, Landroidx/work/impl/k1$a;->d()Landroidx/work/impl/foreground/a;

    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Landroidx/work/impl/k1;->i:Landroidx/work/impl/foreground/a;

    .line 61
    invoke-virtual {p1}, Landroidx/work/impl/k1$a;->g()Landroidx/work/impl/WorkDatabase;

    .line 64
    move-result-object v0

    .line 65
    iput-object v0, p0, Landroidx/work/impl/k1;->j:Landroidx/work/impl/WorkDatabase;

    .line 67
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->y0()Landroidx/work/impl/model/y;

    .line 70
    move-result-object v1

    .line 71
    iput-object v1, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 73
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->s0()Landroidx/work/impl/model/b;

    .line 76
    move-result-object v0

    .line 77
    iput-object v0, p0, Landroidx/work/impl/k1;->l:Landroidx/work/impl/model/b;

    .line 79
    invoke-virtual {p1}, Landroidx/work/impl/k1$a;->f()Ljava/util/List;

    .line 82
    move-result-object p1

    .line 83
    iput-object p1, p0, Landroidx/work/impl/k1;->m:Ljava/util/List;

    .line 85
    invoke-direct {p0, p1}, Landroidx/work/impl/k1;->k(Ljava/util/List;)Ljava/lang/String;

    .line 88
    move-result-object p1

    .line 89
    iput-object p1, p0, Landroidx/work/impl/k1;->n:Ljava/lang/String;

    .line 91
    const/4 p1, 0x0

    .line 92
    const/4 v0, 0x1

    .line 93
    invoke-static {p1, v0, p1}, Lkotlinx/coroutines/o2;->c(Lkotlinx/coroutines/m2;ILjava/lang/Object;)Lkotlinx/coroutines/a0;

    .line 96
    move-result-object p1

    .line 97
    iput-object p1, p0, Landroidx/work/impl/k1;->o:Lkotlinx/coroutines/a0;

    .line 99
    return-void
.end method

.method private static final A(Landroidx/work/impl/k1;)Ljava/lang/Boolean;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 3
    iget-object v1, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 5
    invoke-interface {v0, v1}, Landroidx/work/impl/model/y;->j(Ljava/lang/String;)Landroidx/work/z0$c;

    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Landroidx/work/z0$c;->ENQUEUED:Landroidx/work/z0$c;

    .line 11
    if-ne v0, v1, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 15
    sget-object v1, Landroidx/work/z0$c;->RUNNING:Landroidx/work/z0$c;

    .line 17
    iget-object v2, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 19
    invoke-interface {v0, v1, v2}, Landroidx/work/impl/model/y;->q(Landroidx/work/z0$c;Ljava/lang/String;)I

    .line 22
    iget-object v0, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 24
    iget-object v1, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 26
    invoke-interface {v0, v1}, Landroidx/work/impl/model/y;->R(Ljava/lang/String;)I

    .line 29
    iget-object v0, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 31
    iget-object p0, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 33
    const/16 v1, -0x100

    .line 35
    invoke-interface {v0, p0, v1}, Landroidx/work/impl/model/y;->a(Ljava/lang/String;I)V

    .line 38
    const/4 p0, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 p0, 0x0

    .line 41
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 44
    move-result-object p0

    .line 45
    return-object p0
.end method

.method public static synthetic a(Landroidx/work/impl/k1;)Ljava/lang/Boolean;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/work/impl/k1;->A(Landroidx/work/impl/k1;)Ljava/lang/Boolean;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/work/impl/k1;)Ljava/lang/Boolean;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/work/impl/k1;->w(Landroidx/work/impl/k1;)Ljava/lang/Boolean;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c(Landroidx/work/impl/k1;)Landroid/content/Context;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/work/impl/k1;->b:Landroid/content/Context;

    .line 3
    return-object p0
.end method

.method public static final synthetic d(Landroidx/work/impl/k1;)Landroidx/work/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/work/impl/k1;->g:Landroidx/work/c;

    .line 3
    return-object p0
.end method

.method public static final synthetic e(Landroidx/work/impl/k1;)Landroidx/work/impl/WorkDatabase;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/work/impl/k1;->j:Landroidx/work/impl/WorkDatabase;

    .line 3
    return-object p0
.end method

.method public static final synthetic f(Landroidx/work/impl/k1;)Landroidx/work/impl/utils/taskexecutor/b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/work/impl/k1;->f:Landroidx/work/impl/utils/taskexecutor/b;

    .line 3
    return-object p0
.end method

.method public static final synthetic g(Landroidx/work/impl/k1;)Lkotlinx/coroutines/a0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/work/impl/k1;->o:Lkotlinx/coroutines/a0;

    .line 3
    return-object p0
.end method

.method public static final synthetic h(Landroidx/work/impl/k1;Landroidx/work/c0$a;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/work/impl/k1;->r(Landroidx/work/c0$a;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic i(Landroidx/work/impl/k1;I)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/work/impl/k1;->u(I)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic j(Landroidx/work/impl/k1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/work/impl/k1;->v(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final k(Ljava/util/List;)Ljava/lang/String;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "Work [ id="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", tags={ "

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    move-object v2, p1

    .line 19
    check-cast v2, Ljava/lang/Iterable;

    .line 21
    const/16 v9, 0x3e

    .line 23
    const/4 v10, 0x0

    .line 24
    const-string v3, ","

    .line 26
    const/4 v4, 0x0

    .line 27
    const/4 v5, 0x0

    .line 28
    const/4 v6, 0x0

    .line 29
    const/4 v7, 0x0

    .line 30
    const/4 v8, 0x0

    .line 31
    invoke-static/range {v2 .. v10}, Lkotlin/collections/CollectionsKt;->r3(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 34
    move-result-object p1

    .line 35
    const-string v1, " } ]"

    .line 37
    invoke-static {v0, p1, v1}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    move-result-object p1

    .line 41
    return-object p1
.end method

.method private final n(Landroidx/work/c0$a;)Z
    .locals 2

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/work/c0$a$c;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 6
    invoke-static {}, Landroidx/work/impl/m1;->a()Ljava/lang/String;

    .line 9
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    iget-object v0, p0, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 18
    invoke-virtual {v0}, Landroidx/work/impl/model/x;->L()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 24
    invoke-direct {p0}, Landroidx/work/impl/k1;->t()Z

    .line 27
    return v1

    .line 28
    :cond_0
    invoke-direct {p0, p1}, Landroidx/work/impl/k1;->y(Landroidx/work/c0$a;)Z

    .line 31
    return v1

    .line 32
    :cond_1
    instance-of v0, p1, Landroidx/work/c0$a$b;

    .line 34
    if-eqz v0, :cond_2

    .line 36
    invoke-static {}, Landroidx/work/impl/m1;->a()Ljava/lang/String;

    .line 39
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    const/16 p1, -0x100

    .line 48
    invoke-direct {p0, p1}, Landroidx/work/impl/k1;->s(I)Z

    .line 51
    const/4 p1, 0x1

    .line 52
    return p1

    .line 53
    :cond_2
    invoke-static {}, Landroidx/work/impl/m1;->a()Ljava/lang/String;

    .line 56
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    iget-object v0, p0, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 65
    invoke-virtual {v0}, Landroidx/work/impl/model/x;->L()Z

    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_3

    .line 71
    invoke-direct {p0}, Landroidx/work/impl/k1;->t()Z

    .line 74
    return v1

    .line 75
    :cond_3
    if-nez p1, :cond_4

    .line 77
    new-instance p1, Landroidx/work/c0$a$a;

    .line 79
    invoke-direct {p1}, Landroidx/work/c0$a$a;-><init>()V

    .line 82
    :cond_4
    invoke-virtual {p0, p1}, Landroidx/work/impl/k1;->x(Landroidx/work/c0$a;)Z

    .line 85
    return v1
.end method

.method private final p(Ljava/lang/String;)V
    .locals 4

    .prologue
    .line 1
    filled-new-array {p1}, [Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->U([Ljava/lang/Object;)Ljava/util/List;

    .line 8
    move-result-object p1

    .line 9
    :goto_0
    move-object v0, p1

    .line 10
    check-cast v0, Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_1

    .line 18
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->Q0(Ljava/util/List;)Ljava/lang/Object;

    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Ljava/lang/String;

    .line 24
    iget-object v2, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 26
    invoke-interface {v2, v1}, Landroidx/work/impl/model/y;->j(Ljava/lang/String;)Landroidx/work/z0$c;

    .line 29
    move-result-object v2

    .line 30
    sget-object v3, Landroidx/work/z0$c;->CANCELLED:Landroidx/work/z0$c;

    .line 32
    if-eq v2, v3, :cond_0

    .line 34
    iget-object v2, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 36
    sget-object v3, Landroidx/work/z0$c;->FAILED:Landroidx/work/z0$c;

    .line 38
    invoke-interface {v2, v3, v1}, Landroidx/work/impl/model/y;->q(Landroidx/work/z0$c;Ljava/lang/String;)I

    .line 41
    :cond_0
    iget-object v2, p0, Landroidx/work/impl/k1;->l:Landroidx/work/impl/model/b;

    .line 43
    invoke-interface {v2, v1}, Landroidx/work/impl/model/b;->b(Ljava/lang/String;)Ljava/util/List;

    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    return-void
.end method

.method private final r(Landroidx/work/c0$a;)Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 3
    iget-object v1, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 5
    invoke-interface {v0, v1}, Landroidx/work/impl/model/y;->j(Ljava/lang/String;)Landroidx/work/z0$c;

    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Landroidx/work/impl/k1;->j:Landroidx/work/impl/WorkDatabase;

    .line 11
    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->x0()Landroidx/work/impl/model/u;

    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 17
    invoke-interface {v1, v2}, Landroidx/work/impl/model/u;->b(Ljava/lang/String;)V

    .line 20
    if-nez v0, :cond_0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    sget-object v1, Landroidx/work/z0$c;->RUNNING:Landroidx/work/z0$c;

    .line 25
    if-ne v0, v1, :cond_1

    .line 27
    invoke-direct {p0, p1}, Landroidx/work/impl/k1;->n(Landroidx/work/c0$a;)Z

    .line 30
    move-result p1

    .line 31
    return p1

    .line 32
    :cond_1
    invoke-virtual {v0}, Landroidx/work/z0$c;->b()Z

    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_2

    .line 38
    const/16 p1, -0x200

    .line 40
    invoke-direct {p0, p1}, Landroidx/work/impl/k1;->s(I)Z

    .line 43
    const/4 p1, 0x1

    .line 44
    return p1

    .line 45
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 46
    return p1
.end method

.method private final s(I)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 3
    sget-object v1, Landroidx/work/z0$c;->ENQUEUED:Landroidx/work/z0$c;

    .line 5
    iget-object v2, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 7
    invoke-interface {v0, v1, v2}, Landroidx/work/impl/model/y;->q(Landroidx/work/z0$c;Ljava/lang/String;)I

    .line 10
    iget-object v0, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 12
    iget-object v1, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 14
    iget-object v2, p0, Landroidx/work/impl/k1;->h:Landroidx/work/b;

    .line 16
    invoke-interface {v2}, Landroidx/work/b;->currentTimeMillis()J

    .line 19
    move-result-wide v2

    .line 20
    invoke-interface {v0, v1, v2, v3}, Landroidx/work/impl/model/y;->t(Ljava/lang/String;J)V

    .line 23
    iget-object v0, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 25
    iget-object v1, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 27
    iget-object v2, p0, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 29
    invoke-virtual {v2}, Landroidx/work/impl/model/x;->F()I

    .line 32
    move-result v2

    .line 33
    invoke-interface {v0, v1, v2}, Landroidx/work/impl/model/y;->A(Ljava/lang/String;I)V

    .line 36
    iget-object v0, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 38
    iget-object v1, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 40
    const-wide/16 v2, -0x1

    .line 42
    invoke-interface {v0, v1, v2, v3}, Landroidx/work/impl/model/y;->J(Ljava/lang/String;J)I

    .line 45
    iget-object v0, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 47
    iget-object v1, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 49
    invoke-interface {v0, v1, p1}, Landroidx/work/impl/model/y;->a(Ljava/lang/String;I)V

    .line 52
    const/4 p1, 0x1

    .line 53
    return p1
.end method

.method private final t()Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 3
    iget-object v1, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 5
    iget-object v2, p0, Landroidx/work/impl/k1;->h:Landroidx/work/b;

    .line 7
    invoke-interface {v2}, Landroidx/work/b;->currentTimeMillis()J

    .line 10
    move-result-wide v2

    .line 11
    invoke-interface {v0, v1, v2, v3}, Landroidx/work/impl/model/y;->t(Ljava/lang/String;J)V

    .line 14
    iget-object v0, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 16
    sget-object v1, Landroidx/work/z0$c;->ENQUEUED:Landroidx/work/z0$c;

    .line 18
    iget-object v2, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 20
    invoke-interface {v0, v1, v2}, Landroidx/work/impl/model/y;->q(Landroidx/work/z0$c;Ljava/lang/String;)I

    .line 23
    iget-object v0, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 25
    iget-object v1, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 27
    invoke-interface {v0, v1}, Landroidx/work/impl/model/y;->x(Ljava/lang/String;)I

    .line 30
    iget-object v0, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 32
    iget-object v1, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 34
    iget-object v2, p0, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 36
    invoke-virtual {v2}, Landroidx/work/impl/model/x;->F()I

    .line 39
    move-result v2

    .line 40
    invoke-interface {v0, v1, v2}, Landroidx/work/impl/model/y;->A(Ljava/lang/String;I)V

    .line 43
    iget-object v0, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 45
    iget-object v1, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 47
    invoke-interface {v0, v1}, Landroidx/work/impl/model/y;->C(Ljava/lang/String;)V

    .line 50
    iget-object v0, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 52
    iget-object v1, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 54
    const-wide/16 v2, -0x1

    .line 56
    invoke-interface {v0, v1, v2, v3}, Landroidx/work/impl/model/y;->J(Ljava/lang/String;J)I

    .line 59
    const/4 v0, 0x0

    .line 60
    return v0
.end method

.method private final u(I)Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 3
    iget-object v1, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 5
    invoke-interface {v0, v1}, Landroidx/work/impl/model/y;->j(Ljava/lang/String;)Landroidx/work/z0$c;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {v0}, Landroidx/work/z0$c;->b()Z

    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 17
    invoke-static {}, Landroidx/work/impl/m1;->a()Ljava/lang/String;

    .line 20
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 27
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    iget-object v0, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 32
    sget-object v1, Landroidx/work/z0$c;->ENQUEUED:Landroidx/work/z0$c;

    .line 34
    iget-object v2, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 36
    invoke-interface {v0, v1, v2}, Landroidx/work/impl/model/y;->q(Landroidx/work/z0$c;Ljava/lang/String;)I

    .line 39
    iget-object v0, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 41
    iget-object v1, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 43
    invoke-interface {v0, v1, p1}, Landroidx/work/impl/model/y;->a(Ljava/lang/String;I)V

    .line 46
    iget-object p1, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 48
    iget-object v0, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 50
    const-wide/16 v1, -0x1

    .line 52
    invoke-interface {p1, v0, v1, v2}, Landroidx/work/impl/model/y;->J(Ljava/lang/String;J)I

    .line 55
    const/4 p1, 0x1

    .line 56
    return p1

    .line 57
    :cond_0
    invoke-static {}, Landroidx/work/impl/m1;->a()Ljava/lang/String;

    .line 60
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 63
    move-result-object p1

    .line 64
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 67
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    const/4 p1, 0x0

    .line 71
    return p1
.end method

.method private final v(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/work/impl/k1$b;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p1

    .line 5
    instance-of v2, v0, Landroidx/work/impl/k1$d;

    .line 7
    if-eqz v2, :cond_0

    .line 9
    move-object v2, v0

    .line 10
    check-cast v2, Landroidx/work/impl/k1$d;

    .line 12
    iget v3, v2, Landroidx/work/impl/k1$d;->e:I

    .line 14
    const/high16 v4, -0x80000000

    .line 16
    and-int v5, v3, v4

    .line 18
    if-eqz v5, :cond_0

    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Landroidx/work/impl/k1$d;->e:I

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Landroidx/work/impl/k1$d;

    .line 26
    invoke-direct {v2, v1, v0}, Landroidx/work/impl/k1$d;-><init>(Landroidx/work/impl/k1;Lkotlin/coroutines/Continuation;)V

    .line 29
    :goto_0
    iget-object v0, v2, Landroidx/work/impl/k1$d;->c:Ljava/lang/Object;

    .line 31
    sget-object v3, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 33
    iget v4, v2, Landroidx/work/impl/k1$d;->e:I

    .line 35
    const/4 v5, 0x1

    .line 36
    const/4 v6, 0x0

    .line 37
    if-eqz v4, :cond_2

    .line 39
    if-ne v4, v5, :cond_1

    .line 41
    iget-object v3, v2, Landroidx/work/impl/k1$d;->b:Ljava/lang/Object;

    .line 43
    check-cast v3, Landroidx/work/WorkerParameters;

    .line 45
    iget-object v2, v2, Landroidx/work/impl/k1$d;->a:Ljava/lang/Object;

    .line 47
    check-cast v2, Landroidx/work/impl/k1;

    .line 49
    :try_start_0
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    goto/16 :goto_4

    .line 54
    :catchall_0
    move-exception v0

    .line 55
    goto/16 :goto_5

    .line 57
    :catch_0
    move-exception v0

    .line 58
    goto/16 :goto_6

    .line 60
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 62
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 64
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 67
    throw v0

    .line 68
    :cond_2
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 71
    iget-object v0, v1, Landroidx/work/impl/k1;->g:Landroidx/work/c;

    .line 73
    invoke-virtual {v0}, Landroidx/work/c;->n()Landroidx/work/w0;

    .line 76
    move-result-object v0

    .line 77
    invoke-interface {v0}, Landroidx/work/w0;->isEnabled()Z

    .line 80
    move-result v0

    .line 81
    iget-object v4, v1, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 83
    invoke-virtual {v4}, Landroidx/work/impl/model/x;->I()Ljava/lang/String;

    .line 86
    move-result-object v4

    .line 87
    if-eqz v0, :cond_3

    .line 89
    if-eqz v4, :cond_3

    .line 91
    iget-object v7, v1, Landroidx/work/impl/k1;->g:Landroidx/work/c;

    .line 93
    invoke-virtual {v7}, Landroidx/work/c;->n()Landroidx/work/w0;

    .line 96
    move-result-object v7

    .line 97
    iget-object v8, v1, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 99
    invoke-virtual {v8}, Landroidx/work/impl/model/x;->hashCode()I

    .line 102
    move-result v8

    .line 103
    invoke-interface {v7, v4, v8}, Landroidx/work/w0;->c(Ljava/lang/String;I)V

    .line 106
    :cond_3
    iget-object v7, v1, Landroidx/work/impl/k1;->j:Landroidx/work/impl/WorkDatabase;

    .line 108
    new-instance v8, Landroidx/work/impl/i1;

    .line 110
    invoke-direct {v8, v1}, Landroidx/work/impl/i1;-><init>(Landroidx/work/impl/k1;)V

    .line 113
    invoke-virtual {v7, v8}, Landroidx/room/u1;->h0(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 116
    move-result-object v7

    .line 117
    check-cast v7, Ljava/lang/Boolean;

    .line 119
    const-string v8, "shouldExit"

    .line 121
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 124
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 127
    move-result v7

    .line 128
    const/4 v8, 0x0

    .line 129
    if-eqz v7, :cond_4

    .line 131
    new-instance v0, Landroidx/work/impl/k1$b$c;

    .line 133
    invoke-direct {v0, v8, v5, v6}, Landroidx/work/impl/k1$b$c;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 136
    return-object v0

    .line 137
    :cond_4
    iget-object v7, v1, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 139
    invoke-virtual {v7}, Landroidx/work/impl/model/x;->L()Z

    .line 142
    move-result v7

    .line 143
    if-eqz v7, :cond_5

    .line 145
    iget-object v7, v1, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 147
    iget-object v7, v7, Landroidx/work/impl/model/x;->e:Landroidx/work/g;

    .line 149
    :goto_1
    move-object v11, v7

    .line 150
    goto :goto_2

    .line 151
    :cond_5
    iget-object v7, v1, Landroidx/work/impl/k1;->g:Landroidx/work/c;

    .line 153
    invoke-virtual {v7}, Landroidx/work/c;->f()Landroidx/work/t;

    .line 156
    move-result-object v7

    .line 157
    iget-object v9, v1, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 159
    iget-object v9, v9, Landroidx/work/impl/model/x;->d:Ljava/lang/String;

    .line 161
    invoke-virtual {v7, v9}, Landroidx/work/t;->b(Ljava/lang/String;)Landroidx/work/s;

    .line 164
    move-result-object v7

    .line 165
    if-nez v7, :cond_6

    .line 167
    invoke-static {}, Landroidx/work/impl/m1;->a()Ljava/lang/String;

    .line 170
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 173
    move-result-object v0

    .line 174
    iget-object v2, v1, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 176
    iget-object v2, v2, Landroidx/work/impl/model/x;->d:Ljava/lang/String;

    .line 178
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 181
    new-instance v0, Landroidx/work/impl/k1$b$a;

    .line 183
    invoke-direct {v0, v6, v5, v6}, Landroidx/work/impl/k1$b$a;-><init>(Landroidx/work/c0$a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 186
    return-object v0

    .line 187
    :cond_6
    iget-object v9, v1, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 189
    iget-object v9, v9, Landroidx/work/impl/model/x;->e:Landroidx/work/g;

    .line 191
    invoke-static {v9}, Lkotlin/collections/CollectionsKt;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 194
    move-result-object v9

    .line 195
    check-cast v9, Ljava/util/Collection;

    .line 197
    iget-object v10, v1, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 199
    iget-object v11, v1, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 201
    invoke-interface {v10, v11}, Landroidx/work/impl/model/y;->m(Ljava/lang/String;)Ljava/util/List;

    .line 204
    move-result-object v10

    .line 205
    invoke-static {v9, v10}, Lkotlin/collections/CollectionsKt;->I4(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 208
    move-result-object v9

    .line 209
    invoke-virtual {v7, v9}, Landroidx/work/s;->a(Ljava/util/List;)Landroidx/work/g;

    .line 212
    move-result-object v7

    .line 213
    goto :goto_1

    .line 214
    :goto_2
    new-instance v9, Landroidx/work/WorkerParameters;

    .line 216
    iget-object v7, v1, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 218
    invoke-static {v7}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 221
    move-result-object v10

    .line 222
    iget-object v7, v1, Landroidx/work/impl/k1;->m:Ljava/util/List;

    .line 224
    move-object v12, v7

    .line 225
    check-cast v12, Ljava/util/Collection;

    .line 227
    iget-object v13, v1, Landroidx/work/impl/k1;->d:Landroidx/work/WorkerParameters$a;

    .line 229
    iget-object v7, v1, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 231
    iget v14, v7, Landroidx/work/impl/model/x;->k:I

    .line 233
    invoke-virtual {v7}, Landroidx/work/impl/model/x;->D()I

    .line 236
    move-result v15

    .line 237
    iget-object v7, v1, Landroidx/work/impl/k1;->g:Landroidx/work/c;

    .line 239
    invoke-virtual {v7}, Landroidx/work/c;->d()Ljava/util/concurrent/Executor;

    .line 242
    move-result-object v16

    .line 243
    iget-object v7, v1, Landroidx/work/impl/k1;->g:Landroidx/work/c;

    .line 245
    invoke-virtual {v7}, Landroidx/work/c;->o()Lkotlin/coroutines/CoroutineContext;

    .line 248
    move-result-object v17

    .line 249
    iget-object v7, v1, Landroidx/work/impl/k1;->f:Landroidx/work/impl/utils/taskexecutor/b;

    .line 251
    iget-object v8, v1, Landroidx/work/impl/k1;->g:Landroidx/work/c;

    .line 253
    invoke-virtual {v8}, Landroidx/work/c;->q()Landroidx/work/e1;

    .line 256
    move-result-object v19

    .line 257
    new-instance v8, Landroidx/work/impl/utils/v0;

    .line 259
    iget-object v5, v1, Landroidx/work/impl/k1;->j:Landroidx/work/impl/WorkDatabase;

    .line 261
    iget-object v6, v1, Landroidx/work/impl/k1;->f:Landroidx/work/impl/utils/taskexecutor/b;

    .line 263
    invoke-direct {v8, v5, v6}, Landroidx/work/impl/utils/v0;-><init>(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;)V

    .line 266
    new-instance v5, Landroidx/work/impl/utils/t0;

    .line 268
    iget-object v6, v1, Landroidx/work/impl/k1;->j:Landroidx/work/impl/WorkDatabase;

    .line 270
    move-object/from16 v18, v7

    .line 272
    iget-object v7, v1, Landroidx/work/impl/k1;->i:Landroidx/work/impl/foreground/a;

    .line 274
    move-object/from16 v20, v8

    .line 276
    iget-object v8, v1, Landroidx/work/impl/k1;->f:Landroidx/work/impl/utils/taskexecutor/b;

    .line 278
    invoke-direct {v5, v6, v7, v8}, Landroidx/work/impl/utils/t0;-><init>(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/foreground/a;Landroidx/work/impl/utils/taskexecutor/b;)V

    .line 281
    move-object/from16 v21, v5

    .line 283
    invoke-direct/range {v9 .. v21}, Landroidx/work/WorkerParameters;-><init>(Ljava/util/UUID;Landroidx/work/g;Ljava/util/Collection;Landroidx/work/WorkerParameters$a;IILjava/util/concurrent/Executor;Lkotlin/coroutines/CoroutineContext;Landroidx/work/impl/utils/taskexecutor/b;Landroidx/work/e1;Landroidx/work/r0;Landroidx/work/r;)V

    .line 286
    iget-object v5, v1, Landroidx/work/impl/k1;->e:Landroidx/work/c0;

    .line 288
    if-nez v5, :cond_8

    .line 290
    :try_start_1
    iget-object v5, v1, Landroidx/work/impl/k1;->g:Landroidx/work/c;

    .line 292
    invoke-virtual {v5}, Landroidx/work/c;->q()Landroidx/work/e1;

    .line 295
    move-result-object v5

    .line 296
    iget-object v6, v1, Landroidx/work/impl/k1;->b:Landroid/content/Context;

    .line 298
    iget-object v7, v1, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 300
    iget-object v7, v7, Landroidx/work/impl/model/x;->c:Ljava/lang/String;

    .line 302
    invoke-virtual {v5, v6, v7, v9}, Landroidx/work/e1;->b(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)Landroidx/work/c0;

    .line 305
    move-result-object v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 306
    goto :goto_3

    .line 307
    :catchall_1
    move-exception v0

    .line 308
    invoke-static {}, Landroidx/work/impl/m1;->a()Ljava/lang/String;

    .line 311
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 314
    move-result-object v2

    .line 315
    iget-object v3, v1, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 317
    iget-object v3, v3, Landroidx/work/impl/model/x;->c:Ljava/lang/String;

    .line 319
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 322
    iget-object v2, v1, Landroidx/work/impl/k1;->g:Landroidx/work/c;

    .line 324
    invoke-virtual {v2}, Landroidx/work/c;->r()Landroidx/core/util/e;

    .line 327
    move-result-object v2

    .line 328
    if-eqz v2, :cond_7

    .line 330
    new-instance v3, Landroidx/work/d1;

    .line 332
    iget-object v4, v1, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 334
    iget-object v4, v4, Landroidx/work/impl/model/x;->c:Ljava/lang/String;

    .line 336
    invoke-direct {v3, v4, v9, v0}, Landroidx/work/d1;-><init>(Ljava/lang/String;Landroidx/work/WorkerParameters;Ljava/lang/Throwable;)V

    .line 339
    invoke-static {}, Landroidx/work/impl/m1;->a()Ljava/lang/String;

    .line 342
    move-result-object v0

    .line 343
    invoke-static {v2, v3, v0}, Landroidx/work/impl/utils/x0;->a(Landroidx/core/util/e;Landroidx/work/d1;Ljava/lang/String;)V

    .line 346
    :cond_7
    new-instance v0, Landroidx/work/impl/k1$b$a;

    .line 348
    const/4 v2, 0x1

    .line 349
    const/4 v3, 0x0

    .line 350
    invoke-direct {v0, v3, v2, v3}, Landroidx/work/impl/k1$b$a;-><init>(Landroidx/work/c0$a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 353
    return-object v0

    .line 354
    :cond_8
    :goto_3
    invoke-virtual {v5}, Landroidx/work/c0;->t()V

    .line 357
    invoke-interface {v2}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 360
    move-result-object v6

    .line 361
    sget-object v7, Lkotlinx/coroutines/m2;->Z1:Lkotlinx/coroutines/m2$b;

    .line 363
    invoke-interface {v6, v7}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 366
    move-result-object v6

    .line 367
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 370
    check-cast v6, Lkotlinx/coroutines/m2;

    .line 372
    new-instance v7, Landroidx/work/impl/k1$e;

    .line 374
    invoke-direct {v7, v5, v0, v4, v1}, Landroidx/work/impl/k1$e;-><init>(Landroidx/work/c0;ZLjava/lang/String;Landroidx/work/impl/k1;)V

    .line 377
    invoke-interface {v6, v7}, Lkotlinx/coroutines/m2;->A(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/m1;

    .line 380
    invoke-direct {v1}, Landroidx/work/impl/k1;->z()Z

    .line 383
    move-result v0

    .line 384
    if-nez v0, :cond_9

    .line 386
    new-instance v0, Landroidx/work/impl/k1$b$c;

    .line 388
    const/4 v4, 0x1

    .line 389
    const/4 v7, 0x0

    .line 390
    const/4 v8, 0x0

    .line 391
    invoke-direct {v0, v8, v4, v7}, Landroidx/work/impl/k1$b$c;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 394
    return-object v0

    .line 395
    :cond_9
    const/4 v4, 0x1

    .line 396
    const/4 v7, 0x0

    .line 397
    const/4 v8, 0x0

    .line 398
    invoke-interface {v6}, Lkotlinx/coroutines/m2;->isCancelled()Z

    .line 401
    move-result v0

    .line 402
    if-eqz v0, :cond_a

    .line 404
    new-instance v0, Landroidx/work/impl/k1$b$c;

    .line 406
    invoke-direct {v0, v8, v4, v7}, Landroidx/work/impl/k1$b$c;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 409
    return-object v0

    .line 410
    :cond_a
    invoke-virtual {v9}, Landroidx/work/WorkerParameters;->b()Landroidx/work/r;

    .line 413
    move-result-object v0

    .line 414
    const-string v4, "params.foregroundUpdater"

    .line 416
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 419
    iget-object v4, v1, Landroidx/work/impl/k1;->f:Landroidx/work/impl/utils/taskexecutor/b;

    .line 421
    invoke-interface {v4}, Landroidx/work/impl/utils/taskexecutor/b;->c()Ljava/util/concurrent/Executor;

    .line 424
    move-result-object v4

    .line 425
    const-string v6, "workTaskExecutor.getMainThreadExecutor()"

    .line 427
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 430
    invoke-static {v4}, Lkotlinx/coroutines/z1;->c(Ljava/util/concurrent/Executor;)Lkotlinx/coroutines/m0;

    .line 433
    move-result-object v4

    .line 434
    :try_start_2
    new-instance v6, Landroidx/work/impl/k1$f;

    .line 436
    const/4 v7, 0x0

    .line 437
    invoke-direct {v6, v1, v5, v0, v7}, Landroidx/work/impl/k1$f;-><init>(Landroidx/work/impl/k1;Landroidx/work/c0;Landroidx/work/r;Lkotlin/coroutines/Continuation;)V

    .line 440
    iput-object v1, v2, Landroidx/work/impl/k1$d;->a:Ljava/lang/Object;

    .line 442
    iput-object v9, v2, Landroidx/work/impl/k1$d;->b:Ljava/lang/Object;

    .line 444
    const/4 v5, 0x1

    .line 445
    iput v5, v2, Landroidx/work/impl/k1$d;->e:I

    .line 447
    invoke-static {v4, v6, v2}, Lkotlinx/coroutines/i;->h(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 450
    move-result-object v0
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 451
    if-ne v0, v3, :cond_b

    .line 453
    return-object v3

    .line 454
    :cond_b
    move-object v2, v1

    .line 455
    move-object v3, v9

    .line 456
    :goto_4
    :try_start_3
    check-cast v0, Landroidx/work/c0$a;

    .line 458
    new-instance v4, Landroidx/work/impl/k1$b$b;

    .line 460
    const-string v5, "result"

    .line 462
    invoke-static {v0, v5}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 465
    invoke-direct {v4, v0}, Landroidx/work/impl/k1$b$b;-><init>(Landroidx/work/c0$a;)V
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 468
    return-object v4

    .line 469
    :catchall_2
    move-exception v0

    .line 470
    move-object v2, v1

    .line 471
    move-object v3, v9

    .line 472
    goto :goto_5

    .line 473
    :catch_1
    move-exception v0

    .line 474
    move-object v2, v1

    .line 475
    goto :goto_6

    .line 476
    :goto_5
    invoke-static {}, Landroidx/work/impl/m1;->a()Ljava/lang/String;

    .line 479
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 482
    move-result-object v4

    .line 483
    iget-object v5, v2, Landroidx/work/impl/k1;->n:Ljava/lang/String;

    .line 485
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 488
    iget-object v4, v2, Landroidx/work/impl/k1;->g:Landroidx/work/c;

    .line 490
    invoke-virtual {v4}, Landroidx/work/c;->p()Landroidx/core/util/e;

    .line 493
    move-result-object v4

    .line 494
    if-eqz v4, :cond_c

    .line 496
    new-instance v5, Landroidx/work/d1;

    .line 498
    iget-object v2, v2, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 500
    iget-object v2, v2, Landroidx/work/impl/model/x;->c:Ljava/lang/String;

    .line 502
    invoke-direct {v5, v2, v3, v0}, Landroidx/work/d1;-><init>(Ljava/lang/String;Landroidx/work/WorkerParameters;Ljava/lang/Throwable;)V

    .line 505
    invoke-static {}, Landroidx/work/impl/m1;->a()Ljava/lang/String;

    .line 508
    move-result-object v0

    .line 509
    invoke-static {v4, v5, v0}, Landroidx/work/impl/utils/x0;->a(Landroidx/core/util/e;Landroidx/work/d1;Ljava/lang/String;)V

    .line 512
    :cond_c
    new-instance v0, Landroidx/work/impl/k1$b$a;

    .line 514
    const/4 v2, 0x1

    .line 515
    const/4 v7, 0x0

    .line 516
    invoke-direct {v0, v7, v2, v7}, Landroidx/work/impl/k1$b$a;-><init>(Landroidx/work/c0$a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 519
    return-object v0

    .line 520
    :goto_6
    invoke-static {}, Landroidx/work/impl/m1;->a()Ljava/lang/String;

    .line 523
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 526
    move-result-object v3

    .line 527
    iget-object v2, v2, Landroidx/work/impl/k1;->n:Ljava/lang/String;

    .line 529
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 532
    throw v0
.end method

.method private static final w(Landroidx/work/impl/k1;)Ljava/lang/Boolean;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 3
    iget-object v1, v0, Landroidx/work/impl/model/x;->b:Landroidx/work/z0$c;

    .line 5
    sget-object v2, Landroidx/work/z0$c;->ENQUEUED:Landroidx/work/z0$c;

    .line 7
    if-eq v1, v2, :cond_0

    .line 9
    invoke-static {}, Landroidx/work/impl/m1;->a()Ljava/lang/String;

    .line 12
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 15
    move-result-object v0

    .line 16
    iget-object p0, p0, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 18
    iget-object p0, p0, Landroidx/work/impl/model/x;->c:Ljava/lang/String;

    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 25
    return-object p0

    .line 26
    :cond_0
    invoke-virtual {v0}, Landroidx/work/impl/model/x;->L()Z

    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_1

    .line 32
    iget-object v0, p0, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 34
    invoke-virtual {v0}, Landroidx/work/impl/model/x;->K()Z

    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_2

    .line 40
    :cond_1
    iget-object v0, p0, Landroidx/work/impl/k1;->h:Landroidx/work/b;

    .line 42
    invoke-interface {v0}, Landroidx/work/b;->currentTimeMillis()J

    .line 45
    move-result-wide v0

    .line 46
    iget-object v2, p0, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 48
    invoke-virtual {v2}, Landroidx/work/impl/model/x;->c()J

    .line 51
    move-result-wide v2

    .line 52
    cmp-long v0, v0, v2

    .line 54
    if-gez v0, :cond_2

    .line 56
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 59
    move-result-object v0

    .line 60
    invoke-static {}, Landroidx/work/impl/m1;->a()Ljava/lang/String;

    .line 63
    iget-object p0, p0, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 65
    iget-object p0, p0, Landroidx/work/impl/model/x;->c:Ljava/lang/String;

    .line 67
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 72
    return-object p0

    .line 73
    :cond_2
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 75
    return-object p0
.end method

.method private final y(Landroidx/work/c0$a;)Z
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 3
    sget-object v1, Landroidx/work/z0$c;->SUCCEEDED:Landroidx/work/z0$c;

    .line 5
    iget-object v2, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 7
    invoke-interface {v0, v1, v2}, Landroidx/work/impl/model/y;->q(Landroidx/work/z0$c;Ljava/lang/String;)I

    .line 10
    const-string v0, "null cannot be cast to non-null type androidx.work.ListenableWorker.Result.Success"

    .line 12
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    check-cast p1, Landroidx/work/c0$a$c;

    .line 17
    invoke-virtual {p1}, Landroidx/work/c0$a$c;->c()Landroidx/work/g;

    .line 20
    move-result-object p1

    .line 21
    const-string v0, "success.outputData"

    .line 23
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    iget-object v0, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 28
    iget-object v1, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 30
    invoke-interface {v0, v1, p1}, Landroidx/work/impl/model/y;->N(Ljava/lang/String;Landroidx/work/g;)V

    .line 33
    iget-object p1, p0, Landroidx/work/impl/k1;->h:Landroidx/work/b;

    .line 35
    invoke-interface {p1}, Landroidx/work/b;->currentTimeMillis()J

    .line 38
    move-result-wide v0

    .line 39
    iget-object p1, p0, Landroidx/work/impl/k1;->l:Landroidx/work/impl/model/b;

    .line 41
    iget-object v2, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 43
    invoke-interface {p1, v2}, Landroidx/work/impl/model/b;->b(Ljava/lang/String;)Ljava/util/List;

    .line 46
    move-result-object p1

    .line 47
    check-cast p1, Ljava/util/ArrayList;

    .line 49
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 52
    move-result v2

    .line 53
    const/4 v3, 0x0

    .line 54
    move v4, v3

    .line 55
    :cond_0
    :goto_0
    if-ge v4, v2, :cond_1

    .line 57
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 60
    move-result-object v5

    .line 61
    add-int/lit8 v4, v4, 0x1

    .line 63
    check-cast v5, Ljava/lang/String;

    .line 65
    iget-object v6, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 67
    invoke-interface {v6, v5}, Landroidx/work/impl/model/y;->j(Ljava/lang/String;)Landroidx/work/z0$c;

    .line 70
    move-result-object v6

    .line 71
    sget-object v7, Landroidx/work/z0$c;->BLOCKED:Landroidx/work/z0$c;

    .line 73
    if-ne v6, v7, :cond_0

    .line 75
    iget-object v6, p0, Landroidx/work/impl/k1;->l:Landroidx/work/impl/model/b;

    .line 77
    invoke-interface {v6, v5}, Landroidx/work/impl/model/b;->c(Ljava/lang/String;)Z

    .line 80
    move-result v6

    .line 81
    if-eqz v6, :cond_0

    .line 83
    invoke-static {}, Landroidx/work/impl/m1;->a()Ljava/lang/String;

    .line 86
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 89
    move-result-object v6

    .line 90
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    iget-object v6, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 95
    sget-object v7, Landroidx/work/z0$c;->ENQUEUED:Landroidx/work/z0$c;

    .line 97
    invoke-interface {v6, v7, v5}, Landroidx/work/impl/model/y;->q(Landroidx/work/z0$c;Ljava/lang/String;)I

    .line 100
    iget-object v6, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 102
    invoke-interface {v6, v5, v0, v1}, Landroidx/work/impl/model/y;->t(Ljava/lang/String;J)V

    .line 105
    goto :goto_0

    .line 106
    :cond_1
    return v3
.end method

.method private final z()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/k1;->j:Landroidx/work/impl/WorkDatabase;

    .line 3
    new-instance v1, Landroidx/work/impl/j1;

    .line 5
    invoke-direct {v1, p0}, Landroidx/work/impl/j1;-><init>(Landroidx/work/impl/k1;)V

    .line 8
    invoke-virtual {v0, v1}, Landroidx/room/u1;->h0(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    const-string v1, "workDatabase.runInTransa\u2026e\n            }\n        )"

    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    check-cast v0, Ljava/lang/Boolean;

    .line 19
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 22
    move-result v0

    .line 23
    return v0
.end method


# virtual methods
.method public final l()Landroidx/work/impl/model/p;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 3
    invoke-static {v0}, Landroidx/work/impl/model/d0;->a(Landroidx/work/impl/model/x;)Landroidx/work/impl/model/p;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final m()Landroidx/work/impl/model/x;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 3
    return-object v0
.end method

.method public final o(I)V
    .locals 2
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/k1;->o:Lkotlinx/coroutines/a0;

    .line 3
    new-instance v1, Landroidx/work/impl/WorkerStoppedException;

    .line 5
    invoke-direct {v1, p1}, Landroidx/work/impl/WorkerStoppedException;-><init>(I)V

    .line 8
    invoke-interface {v0, v1}, Lkotlinx/coroutines/m2;->d(Ljava/util/concurrent/CancellationException;)V

    .line 11
    return-void
.end method

.method public final q()Lcom/google/common/util/concurrent/t1;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/t1<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/k1;->f:Landroidx/work/impl/utils/taskexecutor/b;

    .line 3
    invoke-interface {v0}, Landroidx/work/impl/utils/taskexecutor/b;->a()Lkotlinx/coroutines/m0;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-static {v1, v2, v1}, Lkotlinx/coroutines/o2;->c(Lkotlinx/coroutines/m2;ILjava/lang/Object;)Lkotlinx/coroutines/a0;

    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0, v2}, Lkotlin/coroutines/AbstractCoroutineContextElement;->P(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 16
    move-result-object v0

    .line 17
    new-instance v2, Landroidx/work/impl/k1$c;

    .line 19
    invoke-direct {v2, p0, v1}, Landroidx/work/impl/k1$c;-><init>(Landroidx/work/impl/k1;Lkotlin/coroutines/Continuation;)V

    .line 22
    const/4 v3, 0x2

    .line 23
    invoke-static {v0, v1, v2, v3, v1}, Landroidx/work/a0;->k(Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lcom/google/common/util/concurrent/t1;

    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method public final x(Landroidx/work/c0$a;)Z
    .locals 3
    .param p1    # Landroidx/work/c0$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    const-string v0, "result"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 8
    invoke-direct {p0, v0}, Landroidx/work/impl/k1;->p(Ljava/lang/String;)V

    .line 11
    check-cast p1, Landroidx/work/c0$a$a;

    .line 13
    invoke-virtual {p1}, Landroidx/work/c0$a$a;->c()Landroidx/work/g;

    .line 16
    move-result-object p1

    .line 17
    const-string v0, "failure.outputData"

    .line 19
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    iget-object v0, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 24
    iget-object v1, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 26
    iget-object v2, p0, Landroidx/work/impl/k1;->a:Landroidx/work/impl/model/x;

    .line 28
    invoke-virtual {v2}, Landroidx/work/impl/model/x;->F()I

    .line 31
    move-result v2

    .line 32
    invoke-interface {v0, v1, v2}, Landroidx/work/impl/model/y;->A(Ljava/lang/String;I)V

    .line 35
    iget-object v0, p0, Landroidx/work/impl/k1;->k:Landroidx/work/impl/model/y;

    .line 37
    iget-object v1, p0, Landroidx/work/impl/k1;->c:Ljava/lang/String;

    .line 39
    invoke-interface {v0, v1, p1}, Landroidx/work/impl/model/y;->N(Ljava/lang/String;Landroidx/work/g;)V

    .line 42
    const/4 p1, 0x0

    .line 43
    return p1
.end method
