.class public Lcom/google/firebase/concurrent/ExecutorsRegistrar;
.super Ljava/lang/Object;
.source "ExecutorsRegistrar.java"

# interfaces
.implements Lcom/google/firebase/components/ComponentRegistrar;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "ThreadPoolCreation"
    }
.end annotation


# static fields
.field static final a:Lcom/google/firebase/components/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/firebase/components/t<",
            "Ljava/util/concurrent/ScheduledExecutorService;",
            ">;"
        }
    .end annotation
.end field

.field static final b:Lcom/google/firebase/components/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/firebase/components/t<",
            "Ljava/util/concurrent/ScheduledExecutorService;",
            ">;"
        }
    .end annotation
.end field

.field static final c:Lcom/google/firebase/components/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/firebase/components/t<",
            "Ljava/util/concurrent/ScheduledExecutorService;",
            ">;"
        }
    .end annotation
.end field

.field static final d:Lcom/google/firebase/components/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/firebase/components/t<",
            "Ljava/util/concurrent/ScheduledExecutorService;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/firebase/components/t;

    .line 3
    new-instance v1, Lcom/google/firebase/concurrent/q;

    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 8
    invoke-direct {v0, v1}, Lcom/google/firebase/components/t;-><init>(Lr6/b;)V

    .line 11
    sput-object v0, Lcom/google/firebase/concurrent/ExecutorsRegistrar;->a:Lcom/google/firebase/components/t;

    .line 13
    new-instance v0, Lcom/google/firebase/components/t;

    .line 15
    new-instance v1, Lcom/google/firebase/concurrent/r;

    .line 17
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 20
    invoke-direct {v0, v1}, Lcom/google/firebase/components/t;-><init>(Lr6/b;)V

    .line 23
    sput-object v0, Lcom/google/firebase/concurrent/ExecutorsRegistrar;->b:Lcom/google/firebase/components/t;

    .line 25
    new-instance v0, Lcom/google/firebase/components/t;

    .line 27
    new-instance v1, Lcom/google/firebase/concurrent/s;

    .line 29
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 32
    invoke-direct {v0, v1}, Lcom/google/firebase/components/t;-><init>(Lr6/b;)V

    .line 35
    sput-object v0, Lcom/google/firebase/concurrent/ExecutorsRegistrar;->c:Lcom/google/firebase/components/t;

    .line 37
    new-instance v0, Lcom/google/firebase/components/t;

    .line 39
    new-instance v1, Lcom/google/firebase/concurrent/t;

    .line 41
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 44
    invoke-direct {v0, v1}, Lcom/google/firebase/components/t;-><init>(Lr6/b;)V

    .line 47
    sput-object v0, Lcom/google/firebase/concurrent/ExecutorsRegistrar;->d:Lcom/google/firebase/components/t;

    .line 49
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/google/firebase/components/d;)Ljava/util/concurrent/ScheduledExecutorService;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lcom/google/firebase/concurrent/ExecutorsRegistrar;->b:Lcom/google/firebase/components/t;

    .line 3
    invoke-virtual {p0}, Lcom/google/firebase/components/t;->get()Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/concurrent/ScheduledExecutorService;

    .line 9
    return-object p0
.end method

.method public static synthetic b()Ljava/util/concurrent/ScheduledExecutorService;
    .locals 2

    .prologue
    .line 1
    const-string v0, "Firebase Scheduler"

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/google/firebase/concurrent/ExecutorsRegistrar;->j(Ljava/lang/String;I)Ljava/util/concurrent/ThreadFactory;

    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newSingleThreadScheduledExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ScheduledExecutorService;

    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public static c()Ljava/util/concurrent/ScheduledExecutorService;
    .locals 5

    .prologue
    .line 1
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Runtime;->availableProcessors()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x2

    .line 10
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 13
    move-result v0

    .line 14
    invoke-static {}, Lcom/google/firebase/concurrent/ExecutorsRegistrar;->l()Landroid/os/StrictMode$ThreadPolicy;

    .line 17
    move-result-object v1

    .line 18
    new-instance v2, Lcom/google/firebase/concurrent/b;

    .line 20
    const-string v3, "Firebase Lite"

    .line 22
    const/4 v4, 0x0

    .line 23
    invoke-direct {v2, v3, v4, v1}, Lcom/google/firebase/concurrent/b;-><init>(Ljava/lang/String;ILandroid/os/StrictMode$ThreadPolicy;)V

    .line 26
    invoke-static {v0, v2}, Ljava/util/concurrent/Executors;->newFixedThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Lcom/google/firebase/concurrent/ExecutorsRegistrar;->m(Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/ScheduledExecutorService;

    .line 33
    move-result-object v0

    .line 34
    return-object v0
.end method

.method public static synthetic d(Lcom/google/firebase/components/d;)Ljava/util/concurrent/Executor;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lcom/google/firebase/concurrent/n0;->INSTANCE:Lcom/google/firebase/concurrent/n0;

    .line 3
    return-object p0
.end method

.method public static synthetic e(Lcom/google/firebase/components/d;)Ljava/util/concurrent/ScheduledExecutorService;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lcom/google/firebase/concurrent/ExecutorsRegistrar;->c:Lcom/google/firebase/components/t;

    .line 3
    invoke-virtual {p0}, Lcom/google/firebase/components/t;->get()Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/concurrent/ScheduledExecutorService;

    .line 9
    return-object p0
.end method

.method public static f()Ljava/util/concurrent/ScheduledExecutorService;
    .locals 4

    .prologue
    .line 1
    invoke-static {}, Lcom/google/firebase/concurrent/ExecutorsRegistrar;->i()Landroid/os/StrictMode$ThreadPolicy;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/google/firebase/concurrent/b;

    .line 7
    const-string v2, "Firebase Background"

    .line 9
    const/16 v3, 0xa

    .line 11
    invoke-direct {v1, v2, v3, v0}, Lcom/google/firebase/concurrent/b;-><init>(Ljava/lang/String;ILandroid/os/StrictMode$ThreadPolicy;)V

    .line 14
    const/4 v0, 0x4

    .line 15
    invoke-static {v0, v1}, Ljava/util/concurrent/Executors;->newFixedThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0}, Lcom/google/firebase/concurrent/ExecutorsRegistrar;->m(Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/ScheduledExecutorService;

    .line 22
    move-result-object v0

    .line 23
    return-object v0
.end method

.method public static synthetic g(Lcom/google/firebase/components/d;)Ljava/util/concurrent/ScheduledExecutorService;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lcom/google/firebase/concurrent/ExecutorsRegistrar;->a:Lcom/google/firebase/components/t;

    .line 3
    invoke-virtual {p0}, Lcom/google/firebase/components/t;->get()Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/concurrent/ScheduledExecutorService;

    .line 9
    return-object p0
.end method

.method public static synthetic h()Ljava/util/concurrent/ScheduledExecutorService;
    .locals 2

    .prologue
    .line 1
    const-string v0, "Firebase Blocking"

    .line 3
    const/16 v1, 0xb

    .line 5
    invoke-static {v0, v1}, Lcom/google/firebase/concurrent/ExecutorsRegistrar;->j(Ljava/lang/String;I)Ljava/util/concurrent/ThreadFactory;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newCachedThreadPool(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lcom/google/firebase/concurrent/ExecutorsRegistrar;->m(Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/ScheduledExecutorService;

    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method private static i()Landroid/os/StrictMode$ThreadPolicy;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroid/os/StrictMode$ThreadPolicy$Builder;

    .line 3
    invoke-direct {v0}, Landroid/os/StrictMode$ThreadPolicy$Builder;-><init>()V

    .line 6
    invoke-virtual {v0}, Landroid/os/StrictMode$ThreadPolicy$Builder;->detectNetwork()Landroid/os/StrictMode$ThreadPolicy$Builder;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroid/os/StrictMode$ThreadPolicy$Builder;->detectResourceMismatches()Landroid/os/StrictMode$ThreadPolicy$Builder;

    .line 13
    invoke-virtual {v0}, Landroid/os/StrictMode$ThreadPolicy$Builder;->detectUnbufferedIo()Landroid/os/StrictMode$ThreadPolicy$Builder;

    .line 16
    invoke-virtual {v0}, Landroid/os/StrictMode$ThreadPolicy$Builder;->penaltyLog()Landroid/os/StrictMode$ThreadPolicy$Builder;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroid/os/StrictMode$ThreadPolicy$Builder;->build()Landroid/os/StrictMode$ThreadPolicy;

    .line 23
    move-result-object v0

    .line 24
    return-object v0
.end method

.method private static j(Ljava/lang/String;I)Ljava/util/concurrent/ThreadFactory;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/firebase/concurrent/b;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, Lcom/google/firebase/concurrent/b;-><init>(Ljava/lang/String;ILandroid/os/StrictMode$ThreadPolicy;)V

    .line 7
    return-object v0
.end method

.method private static k(Ljava/lang/String;ILandroid/os/StrictMode$ThreadPolicy;)Ljava/util/concurrent/ThreadFactory;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/firebase/concurrent/b;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/google/firebase/concurrent/b;-><init>(Ljava/lang/String;ILandroid/os/StrictMode$ThreadPolicy;)V

    .line 6
    return-object v0
.end method

.method private static l()Landroid/os/StrictMode$ThreadPolicy;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroid/os/StrictMode$ThreadPolicy$Builder;

    .line 3
    invoke-direct {v0}, Landroid/os/StrictMode$ThreadPolicy$Builder;-><init>()V

    .line 6
    invoke-virtual {v0}, Landroid/os/StrictMode$ThreadPolicy$Builder;->detectAll()Landroid/os/StrictMode$ThreadPolicy$Builder;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroid/os/StrictMode$ThreadPolicy$Builder;->penaltyLog()Landroid/os/StrictMode$ThreadPolicy$Builder;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Landroid/os/StrictMode$ThreadPolicy$Builder;->build()Landroid/os/StrictMode$ThreadPolicy;

    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method private static m(Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/ScheduledExecutorService;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/firebase/concurrent/o;

    .line 3
    sget-object v1, Lcom/google/firebase/concurrent/ExecutorsRegistrar;->d:Lcom/google/firebase/components/t;

    .line 5
    invoke-virtual {v1}, Lcom/google/firebase/components/t;->get()Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Ljava/util/concurrent/ScheduledExecutorService;

    .line 11
    invoke-direct {v0, p0, v1}, Lcom/google/firebase/concurrent/o;-><init>(Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ScheduledExecutorService;)V

    .line 14
    return-object v0
.end method


# virtual methods
.method public getComponents()Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/google/firebase/components/c<",
            "*>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/firebase/components/a0;

    .line 3
    const-class v1, Le6/a;

    .line 5
    const-class v2, Ljava/util/concurrent/ScheduledExecutorService;

    .line 7
    invoke-direct {v0, v1, v2}, Lcom/google/firebase/components/a0;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 10
    new-instance v3, Lcom/google/firebase/components/a0;

    .line 12
    const-class v4, Ljava/util/concurrent/ExecutorService;

    .line 14
    invoke-direct {v3, v1, v4}, Lcom/google/firebase/components/a0;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 17
    new-instance v5, Lcom/google/firebase/components/a0;

    .line 19
    const-class v6, Ljava/util/concurrent/Executor;

    .line 21
    invoke-direct {v5, v1, v6}, Lcom/google/firebase/components/a0;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 24
    filled-new-array {v3, v5}, [Lcom/google/firebase/components/a0;

    .line 27
    move-result-object v1

    .line 28
    invoke-static {v0, v1}, Lcom/google/firebase/components/c;->g(Lcom/google/firebase/components/a0;[Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/c$b;

    .line 31
    move-result-object v0

    .line 32
    new-instance v1, Lcom/google/firebase/concurrent/u;

    .line 34
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 37
    invoke-virtual {v0, v1}, Lcom/google/firebase/components/c$b;->f(Lcom/google/firebase/components/g;)Lcom/google/firebase/components/c$b;

    .line 40
    invoke-virtual {v0}, Lcom/google/firebase/components/c$b;->d()Lcom/google/firebase/components/c;

    .line 43
    move-result-object v0

    .line 44
    new-instance v1, Lcom/google/firebase/components/a0;

    .line 46
    const-class v3, Le6/b;

    .line 48
    invoke-direct {v1, v3, v2}, Lcom/google/firebase/components/a0;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 51
    new-instance v5, Lcom/google/firebase/components/a0;

    .line 53
    invoke-direct {v5, v3, v4}, Lcom/google/firebase/components/a0;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 56
    new-instance v7, Lcom/google/firebase/components/a0;

    .line 58
    invoke-direct {v7, v3, v6}, Lcom/google/firebase/components/a0;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 61
    filled-new-array {v5, v7}, [Lcom/google/firebase/components/a0;

    .line 64
    move-result-object v3

    .line 65
    invoke-static {v1, v3}, Lcom/google/firebase/components/c;->g(Lcom/google/firebase/components/a0;[Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/c$b;

    .line 68
    move-result-object v1

    .line 69
    new-instance v3, Lcom/google/firebase/concurrent/v;

    .line 71
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 74
    invoke-virtual {v1, v3}, Lcom/google/firebase/components/c$b;->f(Lcom/google/firebase/components/g;)Lcom/google/firebase/components/c$b;

    .line 77
    invoke-virtual {v1}, Lcom/google/firebase/components/c$b;->d()Lcom/google/firebase/components/c;

    .line 80
    move-result-object v1

    .line 81
    new-instance v3, Lcom/google/firebase/components/a0;

    .line 83
    const-class v5, Le6/c;

    .line 85
    invoke-direct {v3, v5, v2}, Lcom/google/firebase/components/a0;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 88
    new-instance v2, Lcom/google/firebase/components/a0;

    .line 90
    invoke-direct {v2, v5, v4}, Lcom/google/firebase/components/a0;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 93
    new-instance v4, Lcom/google/firebase/components/a0;

    .line 95
    invoke-direct {v4, v5, v6}, Lcom/google/firebase/components/a0;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 98
    filled-new-array {v2, v4}, [Lcom/google/firebase/components/a0;

    .line 101
    move-result-object v2

    .line 102
    invoke-static {v3, v2}, Lcom/google/firebase/components/c;->g(Lcom/google/firebase/components/a0;[Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/c$b;

    .line 105
    move-result-object v2

    .line 106
    new-instance v3, Lcom/google/firebase/concurrent/w;

    .line 108
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 111
    invoke-virtual {v2, v3}, Lcom/google/firebase/components/c$b;->f(Lcom/google/firebase/components/g;)Lcom/google/firebase/components/c$b;

    .line 114
    invoke-virtual {v2}, Lcom/google/firebase/components/c$b;->d()Lcom/google/firebase/components/c;

    .line 117
    move-result-object v2

    .line 118
    new-instance v3, Lcom/google/firebase/components/a0;

    .line 120
    const-class v4, Le6/d;

    .line 122
    invoke-direct {v3, v4, v6}, Lcom/google/firebase/components/a0;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 125
    invoke-static {v3}, Lcom/google/firebase/components/c;->f(Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/c$b;

    .line 128
    move-result-object v3

    .line 129
    new-instance v4, Lcom/google/firebase/concurrent/x;

    .line 131
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 134
    invoke-virtual {v3, v4}, Lcom/google/firebase/components/c$b;->f(Lcom/google/firebase/components/g;)Lcom/google/firebase/components/c$b;

    .line 137
    invoke-virtual {v3}, Lcom/google/firebase/components/c$b;->d()Lcom/google/firebase/components/c;

    .line 140
    move-result-object v3

    .line 141
    filled-new-array {v0, v1, v2, v3}, [Lcom/google/firebase/components/c;

    .line 144
    move-result-object v0

    .line 145
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 148
    move-result-object v0

    .line 149
    return-object v0
.end method
