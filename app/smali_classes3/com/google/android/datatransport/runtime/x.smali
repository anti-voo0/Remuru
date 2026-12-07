.class public Lcom/google/android/datatransport/runtime/x;
.super Ljava/lang/Object;
.source "TransportRuntime.java"

# interfaces
.implements Lcom/google/android/datatransport/runtime/w;


# annotations
.annotation runtime Lwb/f;
.end annotation


# static fields
.field private static volatile e:Lcom/google/android/datatransport/runtime/y;


# instance fields
.field private final a:Lcom/google/android/datatransport/runtime/time/a;

.field private final b:Lcom/google/android/datatransport/runtime/time/a;

.field private final c:Lcom/google/android/datatransport/runtime/scheduling/e;

.field private final d:Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method constructor <init>(Lcom/google/android/datatransport/runtime/time/a;Lcom/google/android/datatransport/runtime/time/a;Lcom/google/android/datatransport/runtime/scheduling/e;Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/w;)V
    .locals 0
    .param p1    # Lcom/google/android/datatransport/runtime/time/a;
        .annotation build Lcom/google/android/datatransport/runtime/time/h;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/datatransport/runtime/time/a;
        .annotation build Lcom/google/android/datatransport/runtime/time/b;
        .end annotation
    .end param
    .annotation runtime Lwb/a;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/datatransport/runtime/x;->a:Lcom/google/android/datatransport/runtime/time/a;

    .line 6
    iput-object p2, p0, Lcom/google/android/datatransport/runtime/x;->b:Lcom/google/android/datatransport/runtime/time/a;

    .line 8
    iput-object p3, p0, Lcom/google/android/datatransport/runtime/x;->c:Lcom/google/android/datatransport/runtime/scheduling/e;

    .line 10
    iput-object p4, p0, Lcom/google/android/datatransport/runtime/x;->d:Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;

    .line 12
    invoke-virtual {p5}, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/w;->c()V

    .line 15
    return-void
.end method

.method private b(Lcom/google/android/datatransport/runtime/r;)Lcom/google/android/datatransport/runtime/k;
    .locals 4

    .prologue
    .line 1
    invoke-static {}, Lcom/google/android/datatransport/runtime/k;->a()Lcom/google/android/datatransport/runtime/k$a;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/google/android/datatransport/runtime/x;->a:Lcom/google/android/datatransport/runtime/time/a;

    .line 7
    invoke-interface {v1}, Lcom/google/android/datatransport/runtime/time/a;->a()J

    .line 10
    move-result-wide v1

    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/google/android/datatransport/runtime/k$a;->i(J)Lcom/google/android/datatransport/runtime/k$a;

    .line 14
    iget-object v1, p0, Lcom/google/android/datatransport/runtime/x;->b:Lcom/google/android/datatransport/runtime/time/a;

    .line 16
    invoke-interface {v1}, Lcom/google/android/datatransport/runtime/time/a;->a()J

    .line 19
    move-result-wide v1

    .line 20
    invoke-virtual {v0, v1, v2}, Lcom/google/android/datatransport/runtime/k$a;->o(J)Lcom/google/android/datatransport/runtime/k$a;

    .line 23
    invoke-virtual {p1}, Lcom/google/android/datatransport/runtime/r;->g()Ljava/lang/String;

    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Lcom/google/android/datatransport/runtime/k$a;->n(Ljava/lang/String;)Lcom/google/android/datatransport/runtime/k$a;

    .line 30
    new-instance v1, Lcom/google/android/datatransport/runtime/j;

    .line 32
    invoke-virtual {p1}, Lcom/google/android/datatransport/runtime/r;->b()Lcom/google/android/datatransport/e;

    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {p1}, Lcom/google/android/datatransport/runtime/r;->d()[B

    .line 39
    move-result-object v3

    .line 40
    invoke-direct {v1, v2, v3}, Lcom/google/android/datatransport/runtime/j;-><init>(Lcom/google/android/datatransport/e;[B)V

    .line 43
    invoke-virtual {v0, v1}, Lcom/google/android/datatransport/runtime/k$a;->h(Lcom/google/android/datatransport/runtime/j;)Lcom/google/android/datatransport/runtime/k$a;

    .line 46
    invoke-virtual {p1}, Lcom/google/android/datatransport/runtime/r;->c()Lcom/google/android/datatransport/f;

    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1}, Lcom/google/android/datatransport/f;->a()Ljava/lang/Integer;

    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v0, v1}, Lcom/google/android/datatransport/runtime/k$a;->g(Ljava/lang/Integer;)Lcom/google/android/datatransport/runtime/k$a;

    .line 57
    invoke-virtual {p1}, Lcom/google/android/datatransport/runtime/r;->c()Lcom/google/android/datatransport/f;

    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v1}, Lcom/google/android/datatransport/f;->e()Lcom/google/android/datatransport/i;

    .line 64
    move-result-object v1

    .line 65
    if-eqz v1, :cond_0

    .line 67
    invoke-virtual {p1}, Lcom/google/android/datatransport/runtime/r;->c()Lcom/google/android/datatransport/f;

    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v1}, Lcom/google/android/datatransport/f;->e()Lcom/google/android/datatransport/i;

    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v1}, Lcom/google/android/datatransport/i;->a()Ljava/lang/Integer;

    .line 78
    move-result-object v1

    .line 79
    if-eqz v1, :cond_0

    .line 81
    invoke-virtual {p1}, Lcom/google/android/datatransport/runtime/r;->c()Lcom/google/android/datatransport/f;

    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v1}, Lcom/google/android/datatransport/f;->e()Lcom/google/android/datatransport/i;

    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v1}, Lcom/google/android/datatransport/i;->a()Ljava/lang/Integer;

    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {v0, v1}, Lcom/google/android/datatransport/runtime/k$a;->l(Ljava/lang/Integer;)Lcom/google/android/datatransport/runtime/k$a;

    .line 96
    :cond_0
    invoke-virtual {p1}, Lcom/google/android/datatransport/runtime/r;->c()Lcom/google/android/datatransport/f;

    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {v1}, Lcom/google/android/datatransport/f;->b()Lcom/google/android/datatransport/g;

    .line 103
    move-result-object v1

    .line 104
    if-eqz v1, :cond_3

    .line 106
    invoke-virtual {p1}, Lcom/google/android/datatransport/runtime/r;->c()Lcom/google/android/datatransport/f;

    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p1}, Lcom/google/android/datatransport/f;->b()Lcom/google/android/datatransport/g;

    .line 113
    move-result-object p1

    .line 114
    invoke-virtual {p1}, Lcom/google/android/datatransport/g;->d()Ljava/lang/String;

    .line 117
    move-result-object v1

    .line 118
    if-eqz v1, :cond_1

    .line 120
    invoke-virtual {p1}, Lcom/google/android/datatransport/g;->d()Ljava/lang/String;

    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {v0, v1}, Lcom/google/android/datatransport/runtime/k$a;->m(Ljava/lang/String;)Lcom/google/android/datatransport/runtime/k$a;

    .line 127
    :cond_1
    invoke-virtual {p1}, Lcom/google/android/datatransport/g;->b()[B

    .line 130
    move-result-object v1

    .line 131
    if-eqz v1, :cond_2

    .line 133
    invoke-virtual {p1}, Lcom/google/android/datatransport/g;->b()[B

    .line 136
    move-result-object v1

    .line 137
    invoke-virtual {v0, v1}, Lcom/google/android/datatransport/runtime/k$a;->j([B)Lcom/google/android/datatransport/runtime/k$a;

    .line 140
    :cond_2
    invoke-virtual {p1}, Lcom/google/android/datatransport/g;->c()[B

    .line 143
    move-result-object v1

    .line 144
    if-eqz v1, :cond_3

    .line 146
    invoke-virtual {p1}, Lcom/google/android/datatransport/g;->c()[B

    .line 149
    move-result-object p1

    .line 150
    invoke-virtual {v0, p1}, Lcom/google/android/datatransport/runtime/k$a;->k([B)Lcom/google/android/datatransport/runtime/k$a;

    .line 153
    :cond_3
    invoke-virtual {v0}, Lcom/google/android/datatransport/runtime/k$a;->d()Lcom/google/android/datatransport/runtime/k;

    .line 156
    move-result-object p1

    .line 157
    return-object p1
.end method

.method public static c()Lcom/google/android/datatransport/runtime/x;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/datatransport/runtime/x;->e:Lcom/google/android/datatransport/runtime/y;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Lcom/google/android/datatransport/runtime/y;->b()Lcom/google/android/datatransport/runtime/x;

    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 12
    const-string v1, "Not initialized!"

    .line 14
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    throw v0
.end method

.method private static d(Lcom/google/android/datatransport/runtime/h;)Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/datatransport/runtime/h;",
            ")",
            "Ljava/util/Set<",
            "Lcom/google/android/datatransport/e;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p0, Lcom/google/android/datatransport/runtime/i;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lcom/google/android/datatransport/runtime/i;

    .line 7
    invoke-interface {p0}, Lcom/google/android/datatransport/runtime/i;->a()Ljava/util/Set;

    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    const-string p0, "proto"

    .line 18
    invoke-static {p0}, Lcom/google/android/datatransport/e;->b(Ljava/lang/String;)Lcom/google/android/datatransport/e;

    .line 21
    move-result-object p0

    .line 22
    invoke-static {p0}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static f(Landroid/content/Context;)V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/datatransport/runtime/x;->e:Lcom/google/android/datatransport/runtime/y;

    .line 3
    if-nez v0, :cond_1

    .line 5
    const-class v0, Lcom/google/android/datatransport/runtime/x;

    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/google/android/datatransport/runtime/x;->e:Lcom/google/android/datatransport/runtime/y;

    .line 10
    if-nez v1, :cond_0

    .line 12
    new-instance v1, Lcom/google/android/datatransport/runtime/g$b;

    .line 14
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 17
    invoke-virtual {v1, p0}, Lcom/google/android/datatransport/runtime/g$b;->a(Landroid/content/Context;)Lcom/google/android/datatransport/runtime/y$a;

    .line 20
    invoke-virtual {v1}, Lcom/google/android/datatransport/runtime/g$b;->build()Lcom/google/android/datatransport/runtime/y;

    .line 23
    move-result-object p0

    .line 24
    sput-object p0, Lcom/google/android/datatransport/runtime/x;->e:Lcom/google/android/datatransport/runtime/y;

    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p0

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    :goto_0
    monitor-exit v0

    .line 30
    return-void

    .line 31
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    throw p0

    .line 33
    :cond_1
    return-void
.end method

.method static i(Lcom/google/android/datatransport/runtime/y;Ljava/util/concurrent/Callable;)V
    .locals 2
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->TESTS:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/datatransport/runtime/y;",
            "Ljava/util/concurrent/Callable<",
            "Ljava/lang/Void;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lcom/google/android/datatransport/runtime/x;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/google/android/datatransport/runtime/x;->e:Lcom/google/android/datatransport/runtime/y;

    .line 6
    sput-object p0, Lcom/google/android/datatransport/runtime/x;->e:Lcom/google/android/datatransport/runtime/y;

    .line 8
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 9
    :try_start_1
    invoke-interface {p1}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 12
    const-class p0, Lcom/google/android/datatransport/runtime/x;

    .line 14
    monitor-enter p0

    .line 15
    :try_start_2
    sput-object v1, Lcom/google/android/datatransport/runtime/x;->e:Lcom/google/android/datatransport/runtime/y;

    .line 17
    monitor-exit p0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 21
    throw p1

    .line 22
    :catchall_1
    move-exception p0

    .line 23
    const-class p1, Lcom/google/android/datatransport/runtime/x;

    .line 25
    monitor-enter p1

    .line 26
    :try_start_3
    sput-object v1, Lcom/google/android/datatransport/runtime/x;->e:Lcom/google/android/datatransport/runtime/y;

    .line 28
    monitor-exit p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 29
    throw p0

    .line 30
    :catchall_2
    move-exception p0

    .line 31
    :try_start_4
    monitor-exit p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 32
    throw p0

    .line 33
    :catchall_3
    move-exception p0

    .line 34
    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 35
    throw p0
.end method


# virtual methods
.method public a(Lcom/google/android/datatransport/runtime/r;Lcom/google/android/datatransport/n;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/datatransport/runtime/x;->c:Lcom/google/android/datatransport/runtime/scheduling/e;

    .line 3
    invoke-virtual {p1}, Lcom/google/android/datatransport/runtime/r;->f()Lcom/google/android/datatransport/runtime/s;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1}, Lcom/google/android/datatransport/runtime/r;->c()Lcom/google/android/datatransport/f;

    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v2}, Lcom/google/android/datatransport/f;->d()Lcom/google/android/datatransport/h;

    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v1, v2}, Lcom/google/android/datatransport/runtime/s;->f(Lcom/google/android/datatransport/h;)Lcom/google/android/datatransport/runtime/s;

    .line 18
    move-result-object v1

    .line 19
    invoke-direct {p0, p1}, Lcom/google/android/datatransport/runtime/x;->b(Lcom/google/android/datatransport/runtime/r;)Lcom/google/android/datatransport/runtime/k;

    .line 22
    move-result-object p1

    .line 23
    invoke-interface {v0, v1, p1, p2}, Lcom/google/android/datatransport/runtime/scheduling/e;->a(Lcom/google/android/datatransport/runtime/s;Lcom/google/android/datatransport/runtime/k;Lcom/google/android/datatransport/n;)V

    .line 26
    return-void
.end method

.method public e()Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/datatransport/runtime/x;->d:Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;

    .line 3
    return-object v0
.end method

.method public g(Lcom/google/android/datatransport/runtime/h;)Lcom/google/android/datatransport/m;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/datatransport/runtime/t;

    .line 3
    invoke-static {p1}, Lcom/google/android/datatransport/runtime/x;->d(Lcom/google/android/datatransport/runtime/h;)Ljava/util/Set;

    .line 6
    move-result-object v1

    .line 7
    invoke-static {}, Lcom/google/android/datatransport/runtime/s;->a()Lcom/google/android/datatransport/runtime/s$a;

    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    const-string v3, "cct"

    .line 16
    invoke-virtual {v2, v3}, Lcom/google/android/datatransport/runtime/s$a;->b(Ljava/lang/String;)Lcom/google/android/datatransport/runtime/s$a;

    .line 19
    invoke-interface {p1}, Lcom/google/android/datatransport/runtime/h;->getExtras()[B

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {v2, p1}, Lcom/google/android/datatransport/runtime/s$a;->c([B)Lcom/google/android/datatransport/runtime/s$a;

    .line 26
    invoke-virtual {v2}, Lcom/google/android/datatransport/runtime/s$a;->a()Lcom/google/android/datatransport/runtime/s;

    .line 29
    move-result-object p1

    .line 30
    invoke-direct {v0, v1, p1, p0}, Lcom/google/android/datatransport/runtime/t;-><init>(Ljava/util/Set;Lcom/google/android/datatransport/runtime/s;Lcom/google/android/datatransport/runtime/w;)V

    .line 33
    return-object v0
.end method

.method public h(Ljava/lang/String;)Lcom/google/android/datatransport/m;
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/datatransport/runtime/t;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v1}, Lcom/google/android/datatransport/runtime/x;->d(Lcom/google/android/datatransport/runtime/h;)Ljava/util/Set;

    .line 7
    move-result-object v1

    .line 8
    invoke-static {}, Lcom/google/android/datatransport/runtime/s;->a()Lcom/google/android/datatransport/runtime/s$a;

    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v2, p1}, Lcom/google/android/datatransport/runtime/s$a;->b(Ljava/lang/String;)Lcom/google/android/datatransport/runtime/s$a;

    .line 15
    invoke-virtual {v2}, Lcom/google/android/datatransport/runtime/s$a;->a()Lcom/google/android/datatransport/runtime/s;

    .line 18
    move-result-object p1

    .line 19
    invoke-direct {v0, v1, p1, p0}, Lcom/google/android/datatransport/runtime/t;-><init>(Ljava/util/Set;Lcom/google/android/datatransport/runtime/s;Lcom/google/android/datatransport/runtime/w;)V

    .line 22
    return-object v0
.end method
