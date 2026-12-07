.class public Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;
.super Ljava/lang/Object;
.source "Uploader.java"


# static fields
.field private static final j:Ljava/lang/String;

.field private static final k:Ljava/lang/String;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Lcom/google/android/datatransport/runtime/backends/e;

.field private final c:Lcom/google/android/datatransport/runtime/scheduling/persistence/d;

.field private final d:Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/y;

.field private final e:Ljava/util/concurrent/Executor;

.field private final f:Li5/a;

.field private final g:Lcom/google/android/datatransport/runtime/time/a;

.field private final h:Lcom/google/android/datatransport/runtime/time/a;

.field private final i:Lcom/google/android/datatransport/runtime/scheduling/persistence/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "Uploader"

    sput-object v0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->j:Ljava/lang/String;

    const-string v0, "GDT_CLIENT_METRICS"

    sput-object v0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->k:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/google/android/datatransport/runtime/backends/e;Lcom/google/android/datatransport/runtime/scheduling/persistence/d;Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/y;Ljava/util/concurrent/Executor;Li5/a;Lcom/google/android/datatransport/runtime/time/a;Lcom/google/android/datatransport/runtime/time/a;Lcom/google/android/datatransport/runtime/scheduling/persistence/c;)V
    .locals 0
    .param p7    # Lcom/google/android/datatransport/runtime/time/a;
        .annotation build Lcom/google/android/datatransport/runtime/time/h;
        .end annotation
    .end param
    .param p8    # Lcom/google/android/datatransport/runtime/time/a;
        .annotation build Lcom/google/android/datatransport/runtime/time/b;
        .end annotation
    .end param
    .annotation runtime Lwb/a;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->a:Landroid/content/Context;

    .line 6
    iput-object p2, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->b:Lcom/google/android/datatransport/runtime/backends/e;

    .line 8
    iput-object p3, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->c:Lcom/google/android/datatransport/runtime/scheduling/persistence/d;

    .line 10
    iput-object p4, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->d:Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/y;

    .line 12
    iput-object p5, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->e:Ljava/util/concurrent/Executor;

    .line 14
    iput-object p6, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->f:Li5/a;

    .line 16
    iput-object p7, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->g:Lcom/google/android/datatransport/runtime/time/a;

    .line 18
    iput-object p8, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->h:Lcom/google/android/datatransport/runtime/time/a;

    .line 20
    iput-object p9, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->i:Lcom/google/android/datatransport/runtime/scheduling/persistence/c;

    .line 22
    return-void
.end method

.method public static synthetic a(Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;Lcom/google/android/datatransport/runtime/s;)Ljava/lang/Iterable;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->c:Lcom/google/android/datatransport/runtime/scheduling/persistence/d;

    .line 3
    invoke-interface {p0, p1}, Lcom/google/android/datatransport/runtime/scheduling/persistence/d;->Y3(Lcom/google/android/datatransport/runtime/s;)Ljava/lang/Iterable;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static synthetic b(Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;Ljava/lang/Iterable;Lcom/google/android/datatransport/runtime/s;J)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->c:Lcom/google/android/datatransport/runtime/scheduling/persistence/d;

    .line 3
    invoke-interface {v0, p1}, Lcom/google/android/datatransport/runtime/scheduling/persistence/d;->H3(Ljava/lang/Iterable;)V

    .line 6
    iget-object p1, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->c:Lcom/google/android/datatransport/runtime/scheduling/persistence/d;

    .line 8
    iget-object p0, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->g:Lcom/google/android/datatransport/runtime/time/a;

    .line 10
    invoke-interface {p0}, Lcom/google/android/datatransport/runtime/time/a;->a()J

    .line 13
    move-result-wide v0

    .line 14
    add-long/2addr v0, p3

    .line 15
    invoke-interface {p1, p2, v0, v1}, Lcom/google/android/datatransport/runtime/scheduling/persistence/d;->I0(Lcom/google/android/datatransport/runtime/s;J)V

    .line 18
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method

.method public static synthetic c(Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->i:Lcom/google/android/datatransport/runtime/scheduling/persistence/c;

    .line 3
    invoke-interface {p0}, Lcom/google/android/datatransport/runtime/scheduling/persistence/c;->a()V

    .line 6
    const/4 p0, 0x0

    .line 7
    return-object p0
.end method

.method public static synthetic d(Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;Lcom/google/android/datatransport/runtime/s;)Ljava/lang/Boolean;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->c:Lcom/google/android/datatransport/runtime/scheduling/persistence/d;

    .line 3
    invoke-interface {p0, p1}, Lcom/google/android/datatransport/runtime/scheduling/persistence/d;->E3(Lcom/google/android/datatransport/runtime/s;)Z

    .line 6
    move-result p0

    .line 7
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static synthetic e(Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;Ljava/lang/Iterable;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->c:Lcom/google/android/datatransport/runtime/scheduling/persistence/d;

    .line 3
    invoke-interface {p0, p1}, Lcom/google/android/datatransport/runtime/scheduling/persistence/d;->H2(Ljava/lang/Iterable;)V

    .line 6
    const/4 p0, 0x0

    .line 7
    return-object p0
.end method

.method public static synthetic f(Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;Lcom/google/android/datatransport/runtime/s;I)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->d:Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/y;

    .line 3
    add-int/lit8 p2, p2, 0x1

    .line 5
    invoke-interface {p0, p1, p2}, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/y;->b(Lcom/google/android/datatransport/runtime/s;I)V

    .line 8
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method public static synthetic g(Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;Lcom/google/android/datatransport/runtime/s;J)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->c:Lcom/google/android/datatransport/runtime/scheduling/persistence/d;

    .line 3
    iget-object p0, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->g:Lcom/google/android/datatransport/runtime/time/a;

    .line 5
    invoke-interface {p0}, Lcom/google/android/datatransport/runtime/time/a;->a()J

    .line 8
    move-result-wide v1

    .line 9
    add-long/2addr v1, p2

    .line 10
    invoke-interface {v0, p1, v1, v2}, Lcom/google/android/datatransport/runtime/scheduling/persistence/d;->I0(Lcom/google/android/datatransport/runtime/s;J)V

    .line 13
    const/4 p0, 0x0

    .line 14
    return-object p0
.end method

.method public static synthetic h(Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;Ljava/util/Map;)Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 7
    move-result-object p1

    .line 8
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 11
    move-result-object p1

    .line 12
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 18
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/util/Map$Entry;

    .line 24
    iget-object v1, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->i:Lcom/google/android/datatransport/runtime/scheduling/persistence/c;

    .line 26
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Ljava/lang/Integer;

    .line 32
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 35
    move-result v2

    .line 36
    int-to-long v2, v2

    .line 37
    sget-object v4, Lcom/google/android/datatransport/runtime/firebase/transport/c$b;->INVALID_PAYLOD:Lcom/google/android/datatransport/runtime/firebase/transport/c$b;

    .line 39
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Ljava/lang/String;

    .line 45
    invoke-interface {v1, v2, v3, v4, v0}, Lcom/google/android/datatransport/runtime/scheduling/persistence/c;->c(JLcom/google/android/datatransport/runtime/firebase/transport/c$b;Ljava/lang/String;)V

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/4 p0, 0x0

    .line 50
    return-object p0
.end method

.method public static synthetic i(Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;Lcom/google/android/datatransport/runtime/s;ILjava/lang/Runnable;)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->f:Li5/a;

    .line 6
    iget-object v1, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->c:Lcom/google/android/datatransport/runtime/scheduling/persistence/d;

    .line 8
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    new-instance v2, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/h;

    .line 13
    invoke-direct {v2, v1}, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/h;-><init>(Lcom/google/android/datatransport/runtime/scheduling/persistence/d;)V

    .line 16
    invoke-interface {v0, v2}, Li5/a;->d(Li5/a$a;)Ljava/lang/Object;

    .line 19
    invoke-virtual {p0}, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->k()Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 25
    iget-object v0, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->f:Li5/a;

    .line 27
    new-instance v1, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/j;

    .line 29
    invoke-direct {v1, p0, p1, p2}, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/j;-><init>(Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;Lcom/google/android/datatransport/runtime/s;I)V

    .line 32
    invoke-interface {v0, v1}, Li5/a;->d(Li5/a$a;)Ljava/lang/Object;

    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception p0

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->l(Lcom/google/android/datatransport/runtime/s;I)Lcom/google/android/datatransport/runtime/backends/h;
    :try_end_0
    .catch Lcom/google/android/datatransport/runtime/synchronization/SynchronizationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    :goto_0
    invoke-interface {p3}, Ljava/lang/Runnable;->run()V

    .line 44
    return-void

    .line 45
    :catch_0
    :try_start_1
    iget-object p0, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->d:Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/y;

    .line 47
    add-int/lit8 p2, p2, 0x1

    .line 49
    invoke-interface {p0, p1, p2}, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/y;->b(Lcom/google/android/datatransport/runtime/s;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 52
    invoke-interface {p3}, Ljava/lang/Runnable;->run()V

    .line 55
    return-void

    .line 56
    :goto_1
    invoke-interface {p3}, Ljava/lang/Runnable;->run()V

    .line 59
    throw p0
.end method


# virtual methods
.method public j(Lcom/google/android/datatransport/runtime/backends/n;)Lcom/google/android/datatransport/runtime/k;
    .locals 4
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->f:Li5/a;

    .line 3
    iget-object v1, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->i:Lcom/google/android/datatransport/runtime/scheduling/persistence/c;

    .line 5
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    new-instance v2, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/l;

    .line 10
    invoke-direct {v2, v1}, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/l;-><init>(Lcom/google/android/datatransport/runtime/scheduling/persistence/c;)V

    .line 13
    invoke-interface {v0, v2}, Li5/a;->d(Li5/a$a;)Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/google/android/datatransport/runtime/firebase/transport/a;

    .line 19
    invoke-static {}, Lcom/google/android/datatransport/runtime/k;->a()Lcom/google/android/datatransport/runtime/k$a;

    .line 22
    move-result-object v1

    .line 23
    iget-object v2, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->g:Lcom/google/android/datatransport/runtime/time/a;

    .line 25
    invoke-interface {v2}, Lcom/google/android/datatransport/runtime/time/a;->a()J

    .line 28
    move-result-wide v2

    .line 29
    invoke-virtual {v1, v2, v3}, Lcom/google/android/datatransport/runtime/k$a;->i(J)Lcom/google/android/datatransport/runtime/k$a;

    .line 32
    iget-object v2, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->h:Lcom/google/android/datatransport/runtime/time/a;

    .line 34
    invoke-interface {v2}, Lcom/google/android/datatransport/runtime/time/a;->a()J

    .line 37
    move-result-wide v2

    .line 38
    invoke-virtual {v1, v2, v3}, Lcom/google/android/datatransport/runtime/k$a;->o(J)Lcom/google/android/datatransport/runtime/k$a;

    .line 41
    const-string v2, "GDT_CLIENT_METRICS"

    .line 43
    invoke-virtual {v1, v2}, Lcom/google/android/datatransport/runtime/k$a;->n(Ljava/lang/String;)Lcom/google/android/datatransport/runtime/k$a;

    .line 46
    new-instance v2, Lcom/google/android/datatransport/runtime/j;

    .line 48
    const-string v3, "proto"

    .line 50
    invoke-static {v3}, Lcom/google/android/datatransport/e;->b(Ljava/lang/String;)Lcom/google/android/datatransport/e;

    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    invoke-static {v0}, Lcom/google/android/datatransport/runtime/o;->b(Ljava/lang/Object;)[B

    .line 60
    move-result-object v0

    .line 61
    invoke-direct {v2, v3, v0}, Lcom/google/android/datatransport/runtime/j;-><init>(Lcom/google/android/datatransport/e;[B)V

    .line 64
    invoke-virtual {v1, v2}, Lcom/google/android/datatransport/runtime/k$a;->h(Lcom/google/android/datatransport/runtime/j;)Lcom/google/android/datatransport/runtime/k$a;

    .line 67
    invoke-virtual {v1}, Lcom/google/android/datatransport/runtime/k$a;->d()Lcom/google/android/datatransport/runtime/k;

    .line 70
    move-result-object v0

    .line 71
    invoke-interface {p1, v0}, Lcom/google/android/datatransport/runtime/backends/n;->a(Lcom/google/android/datatransport/runtime/k;)Lcom/google/android/datatransport/runtime/k;

    .line 74
    move-result-object p1

    .line 75
    return-object p1
.end method

.method k()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->a:Landroid/content/Context;

    .line 3
    const-string v1, "connectivity"

    .line 5
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 11
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->isConnected()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 23
    const/4 v0, 0x1

    .line 24
    return v0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    return v0
.end method

.method public l(Lcom/google/android/datatransport/runtime/s;I)Lcom/google/android/datatransport/runtime/backends/h;
    .locals 11
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->b:Lcom/google/android/datatransport/runtime/backends/e;

    .line 3
    invoke-virtual {p1}, Lcom/google/android/datatransport/runtime/s;->b()Ljava/lang/String;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Lcom/google/android/datatransport/runtime/backends/e;->get(Ljava/lang/String;)Lcom/google/android/datatransport/runtime/backends/n;

    .line 10
    move-result-object v0

    .line 11
    const-wide/16 v1, 0x0

    .line 13
    invoke-static {v1, v2}, Lcom/google/android/datatransport/runtime/backends/h;->e(J)Lcom/google/android/datatransport/runtime/backends/h;

    .line 16
    move-result-object v3

    .line 17
    move-wide v8, v1

    .line 18
    :goto_0
    iget-object v1, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->f:Li5/a;

    .line 20
    new-instance v2, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/m;

    .line 22
    invoke-direct {v2, p0, p1}, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/m;-><init>(Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;Lcom/google/android/datatransport/runtime/s;)V

    .line 25
    invoke-interface {v1, v2}, Li5/a;->d(Li5/a$a;)Ljava/lang/Object;

    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Ljava/lang/Boolean;

    .line 31
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_a

    .line 37
    iget-object v1, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->f:Li5/a;

    .line 39
    new-instance v2, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/n;

    .line 41
    invoke-direct {v2, p0, p1}, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/n;-><init>(Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;Lcom/google/android/datatransport/runtime/s;)V

    .line 44
    invoke-interface {v1, v2}, Li5/a;->d(Li5/a$a;)Ljava/lang/Object;

    .line 47
    move-result-object v1

    .line 48
    move-object v6, v1

    .line 49
    check-cast v6, Ljava/lang/Iterable;

    .line 51
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 54
    move-result-object v1

    .line 55
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 58
    move-result v1

    .line 59
    if-nez v1, :cond_0

    .line 61
    return-object v3

    .line 62
    :cond_0
    if-nez v0, :cond_1

    .line 64
    const-string v1, "Uploader"

    .line 66
    const-string v2, "Unknown backend for %s, deleting event batch for it..."

    .line 68
    invoke-static {v1, v2, p1}, Lg5/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 71
    invoke-static {}, Lcom/google/android/datatransport/runtime/backends/h;->a()Lcom/google/android/datatransport/runtime/backends/h;

    .line 74
    move-result-object v1

    .line 75
    :goto_1
    move-object v3, v1

    .line 76
    goto :goto_3

    .line 77
    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    .line 79
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 82
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 85
    move-result-object v2

    .line 86
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 89
    move-result v3

    .line 90
    if-eqz v3, :cond_2

    .line 92
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 95
    move-result-object v3

    .line 96
    check-cast v3, Lcom/google/android/datatransport/runtime/scheduling/persistence/k;

    .line 98
    invoke-virtual {v3}, Lcom/google/android/datatransport/runtime/scheduling/persistence/k;->b()Lcom/google/android/datatransport/runtime/k;

    .line 101
    move-result-object v3

    .line 102
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 105
    goto :goto_2

    .line 106
    :cond_2
    invoke-virtual {p1}, Lcom/google/android/datatransport/runtime/s;->e()Z

    .line 109
    move-result v2

    .line 110
    if-eqz v2, :cond_3

    .line 112
    invoke-virtual {p0, v0}, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->j(Lcom/google/android/datatransport/runtime/backends/n;)Lcom/google/android/datatransport/runtime/k;

    .line 115
    move-result-object v2

    .line 116
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 119
    :cond_3
    invoke-static {}, Lcom/google/android/datatransport/runtime/backends/g;->a()Lcom/google/android/datatransport/runtime/backends/g$a;

    .line 122
    move-result-object v2

    .line 123
    invoke-virtual {v2, v1}, Lcom/google/android/datatransport/runtime/backends/g$a;->b(Ljava/lang/Iterable;)Lcom/google/android/datatransport/runtime/backends/g$a;

    .line 126
    invoke-virtual {p1}, Lcom/google/android/datatransport/runtime/s;->c()[B

    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {v2, v1}, Lcom/google/android/datatransport/runtime/backends/g$a;->c([B)Lcom/google/android/datatransport/runtime/backends/g$a;

    .line 133
    invoke-virtual {v2}, Lcom/google/android/datatransport/runtime/backends/g$a;->a()Lcom/google/android/datatransport/runtime/backends/g;

    .line 136
    move-result-object v1

    .line 137
    invoke-interface {v0, v1}, Lcom/google/android/datatransport/runtime/backends/n;->b(Lcom/google/android/datatransport/runtime/backends/g;)Lcom/google/android/datatransport/runtime/backends/h;

    .line 140
    move-result-object v1

    .line 141
    goto :goto_1

    .line 142
    :goto_3
    invoke-virtual {v3}, Lcom/google/android/datatransport/runtime/backends/h;->c()Lcom/google/android/datatransport/runtime/backends/h$a;

    .line 145
    move-result-object v1

    .line 146
    sget-object v2, Lcom/google/android/datatransport/runtime/backends/h$a;->TRANSIENT_ERROR:Lcom/google/android/datatransport/runtime/backends/h$a;

    .line 148
    const/4 v10, 0x1

    .line 149
    if-ne v1, v2, :cond_4

    .line 151
    iget-object v0, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->f:Li5/a;

    .line 153
    new-instance v4, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/o;

    .line 155
    move-object v5, p0

    .line 156
    move-object v7, p1

    .line 157
    invoke-direct/range {v4 .. v9}, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/o;-><init>(Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;Ljava/lang/Iterable;Lcom/google/android/datatransport/runtime/s;J)V

    .line 160
    invoke-interface {v0, v4}, Li5/a;->d(Li5/a$a;)Ljava/lang/Object;

    .line 163
    iget-object p1, v5, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->d:Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/y;

    .line 165
    add-int/2addr p2, v10

    .line 166
    invoke-interface {p1, v7, p2, v10}, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/y;->a(Lcom/google/android/datatransport/runtime/s;IZ)V

    .line 169
    return-object v3

    .line 170
    :cond_4
    move-object v5, p0

    .line 171
    move-object v7, p1

    .line 172
    iget-object p1, v5, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->f:Li5/a;

    .line 174
    new-instance v1, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/p;

    .line 176
    invoke-direct {v1, p0, v6}, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/p;-><init>(Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;Ljava/lang/Iterable;)V

    .line 179
    invoke-interface {p1, v1}, Li5/a;->d(Li5/a$a;)Ljava/lang/Object;

    .line 182
    invoke-virtual {v3}, Lcom/google/android/datatransport/runtime/backends/h;->c()Lcom/google/android/datatransport/runtime/backends/h$a;

    .line 185
    move-result-object p1

    .line 186
    sget-object v1, Lcom/google/android/datatransport/runtime/backends/h$a;->OK:Lcom/google/android/datatransport/runtime/backends/h$a;

    .line 188
    if-ne p1, v1, :cond_6

    .line 190
    invoke-virtual {v3}, Lcom/google/android/datatransport/runtime/backends/h;->b()J

    .line 193
    move-result-wide v1

    .line 194
    invoke-static {v8, v9, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 197
    move-result-wide v1

    .line 198
    invoke-virtual {v7}, Lcom/google/android/datatransport/runtime/s;->e()Z

    .line 201
    move-result p1

    .line 202
    if-eqz p1, :cond_5

    .line 204
    iget-object p1, v5, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->f:Li5/a;

    .line 206
    new-instance v4, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/q;

    .line 208
    invoke-direct {v4, p0}, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/q;-><init>(Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;)V

    .line 211
    invoke-interface {p1, v4}, Li5/a;->d(Li5/a$a;)Ljava/lang/Object;

    .line 214
    :cond_5
    move-wide v8, v1

    .line 215
    goto :goto_5

    .line 216
    :cond_6
    invoke-virtual {v3}, Lcom/google/android/datatransport/runtime/backends/h;->c()Lcom/google/android/datatransport/runtime/backends/h$a;

    .line 219
    move-result-object p1

    .line 220
    sget-object v1, Lcom/google/android/datatransport/runtime/backends/h$a;->INVALID_PAYLOAD:Lcom/google/android/datatransport/runtime/backends/h$a;

    .line 222
    if-ne p1, v1, :cond_9

    .line 224
    new-instance p1, Ljava/util/HashMap;

    .line 226
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 229
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 232
    move-result-object v1

    .line 233
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 236
    move-result v2

    .line 237
    if-eqz v2, :cond_8

    .line 239
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 242
    move-result-object v2

    .line 243
    check-cast v2, Lcom/google/android/datatransport/runtime/scheduling/persistence/k;

    .line 245
    invoke-virtual {v2}, Lcom/google/android/datatransport/runtime/scheduling/persistence/k;->b()Lcom/google/android/datatransport/runtime/k;

    .line 248
    move-result-object v2

    .line 249
    invoke-virtual {v2}, Lcom/google/android/datatransport/runtime/k;->p()Ljava/lang/String;

    .line 252
    move-result-object v2

    .line 253
    invoke-virtual {p1, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 256
    move-result v4

    .line 257
    if-nez v4, :cond_7

    .line 259
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 262
    move-result-object v4

    .line 263
    invoke-virtual {p1, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 266
    goto :goto_4

    .line 267
    :cond_7
    invoke-virtual {p1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 270
    move-result-object v4

    .line 271
    check-cast v4, Ljava/lang/Integer;

    .line 273
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 276
    move-result v4

    .line 277
    add-int/2addr v4, v10

    .line 278
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 281
    move-result-object v4

    .line 282
    invoke-virtual {p1, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 285
    goto :goto_4

    .line 286
    :cond_8
    iget-object v1, v5, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->f:Li5/a;

    .line 288
    new-instance v2, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/r;

    .line 290
    invoke-direct {v2, p0, p1}, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/r;-><init>(Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;Ljava/util/Map;)V

    .line 293
    invoke-interface {v1, v2}, Li5/a;->d(Li5/a$a;)Ljava/lang/Object;

    .line 296
    :cond_9
    :goto_5
    move-object p1, v7

    .line 297
    goto/16 :goto_0

    .line 299
    :cond_a
    move-object v5, p0

    .line 300
    move-object v7, p1

    .line 301
    iget-object p1, v5, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->f:Li5/a;

    .line 303
    new-instance p2, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/i;

    .line 305
    invoke-direct {p2, p0, v7, v8, v9}, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/i;-><init>(Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;Lcom/google/android/datatransport/runtime/s;J)V

    .line 308
    invoke-interface {p1, p2}, Li5/a;->d(Li5/a$a;)Ljava/lang/Object;

    .line 311
    return-object v3
.end method

.method public m(Lcom/google/android/datatransport/runtime/s;ILjava/lang/Runnable;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;->e:Ljava/util/concurrent/Executor;

    .line 3
    new-instance v1, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/k;

    .line 5
    invoke-direct {v1, p0, p1, p2, p3}, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/k;-><init>(Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;Lcom/google/android/datatransport/runtime/s;ILjava/lang/Runnable;)V

    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 11
    return-void
.end method
