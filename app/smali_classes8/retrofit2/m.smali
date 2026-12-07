.class final Lretrofit2/m;
.super Ljava/lang/Object;
.source "OkHttpCall.java"

# interfaces
.implements Lretrofit2/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lretrofit2/m$b;,
        Lretrofit2/m$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lretrofit2/b<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private final a:Lretrofit2/r;

.field private final b:[Ljava/lang/Object;

.field private final c:Lokhttp3/e$a;

.field private final d:Lretrofit2/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lretrofit2/f<",
            "Lokhttp3/g0;",
            "TT;>;"
        }
    .end annotation
.end field

.field private volatile e:Z

.field private f:Lokhttp3/e;
    .annotation runtime Ltb/h;
    .end annotation

    .annotation build Lub/a;
        value = "this"
    .end annotation
.end field

.field private g:Ljava/lang/Throwable;
    .annotation runtime Ltb/h;
    .end annotation

    .annotation build Lub/a;
        value = "this"
    .end annotation
.end field

.field private h:Z
    .annotation build Lub/a;
        value = "this"
    .end annotation
.end field


# direct methods
.method constructor <init>(Lretrofit2/r;[Ljava/lang/Object;Lokhttp3/e$a;Lretrofit2/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lretrofit2/r;",
            "[",
            "Ljava/lang/Object;",
            "Lokhttp3/e$a;",
            "Lretrofit2/f<",
            "Lokhttp3/g0;",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lretrofit2/m;->a:Lretrofit2/r;

    .line 6
    iput-object p2, p0, Lretrofit2/m;->b:[Ljava/lang/Object;

    .line 8
    iput-object p3, p0, Lretrofit2/m;->c:Lokhttp3/e$a;

    .line 10
    iput-object p4, p0, Lretrofit2/m;->d:Lretrofit2/f;

    .line 12
    return-void
.end method

.method private b()Lokhttp3/e;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lretrofit2/m;->c:Lokhttp3/e$a;

    .line 3
    iget-object v1, p0, Lretrofit2/m;->a:Lretrofit2/r;

    .line 5
    iget-object v2, p0, Lretrofit2/m;->b:[Ljava/lang/Object;

    .line 7
    invoke-virtual {v1, v2}, Lretrofit2/r;->a([Ljava/lang/Object;)Lokhttp3/d0;

    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v0, v1}, Lokhttp3/e$a;->a(Lokhttp3/d0;)Lokhttp3/e;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method


# virtual methods
.method public F()Lretrofit2/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lretrofit2/s<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lretrofit2/m;->h:Z

    .line 4
    if-nez v0, :cond_5

    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lretrofit2/m;->h:Z

    .line 9
    iget-object v0, p0, Lretrofit2/m;->g:Ljava/lang/Throwable;

    .line 11
    if-eqz v0, :cond_2

    .line 13
    instance-of v1, v0, Ljava/io/IOException;

    .line 15
    if-nez v1, :cond_1

    .line 17
    instance-of v1, v0, Ljava/lang/RuntimeException;

    .line 19
    if-eqz v1, :cond_0

    .line 21
    check-cast v0, Ljava/lang/RuntimeException;

    .line 23
    throw v0

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    goto :goto_2

    .line 26
    :cond_0
    check-cast v0, Ljava/lang/Error;

    .line 28
    throw v0

    .line 29
    :cond_1
    check-cast v0, Ljava/io/IOException;

    .line 31
    throw v0

    .line 32
    :cond_2
    iget-object v0, p0, Lretrofit2/m;->f:Lokhttp3/e;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    if-nez v0, :cond_3

    .line 36
    :try_start_1
    invoke-direct {p0}, Lretrofit2/m;->b()Lokhttp3/e;

    .line 39
    move-result-object v0

    .line 40
    iput-object v0, p0, Lretrofit2/m;->f:Lokhttp3/e;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Error; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    goto :goto_1

    .line 43
    :catch_0
    move-exception v0

    .line 44
    goto :goto_0

    .line 45
    :catch_1
    move-exception v0

    .line 46
    goto :goto_0

    .line 47
    :catch_2
    move-exception v0

    .line 48
    :goto_0
    :try_start_2
    invoke-static {v0}, Lretrofit2/x;->s(Ljava/lang/Throwable;)V

    .line 51
    iput-object v0, p0, Lretrofit2/m;->g:Ljava/lang/Throwable;

    .line 53
    throw v0

    .line 54
    :cond_3
    :goto_1
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 55
    iget-boolean v1, p0, Lretrofit2/m;->e:Z

    .line 57
    if-eqz v1, :cond_4

    .line 59
    invoke-interface {v0}, Lokhttp3/e;->cancel()V

    .line 62
    :cond_4
    invoke-interface {v0}, Lokhttp3/e;->F()Lokhttp3/f0;

    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {p0, v0}, Lretrofit2/m;->c(Lokhttp3/f0;)Lretrofit2/s;

    .line 69
    move-result-object v0

    .line 70
    return-object v0

    .line 71
    :cond_5
    :try_start_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 73
    const-string v1, "Already executed."

    .line 75
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 78
    throw v0

    .line 79
    :goto_2
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 80
    throw v0
.end method

.method public V2(Lretrofit2/d;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lretrofit2/d<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "callback == null"

    .line 3
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    monitor-enter p0

    .line 7
    :try_start_0
    iget-boolean v0, p0, Lretrofit2/m;->h:Z

    .line 9
    if-nez v0, :cond_3

    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lretrofit2/m;->h:Z

    .line 14
    iget-object v0, p0, Lretrofit2/m;->f:Lokhttp3/e;

    .line 16
    iget-object v1, p0, Lretrofit2/m;->g:Ljava/lang/Throwable;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 18
    if-nez v0, :cond_0

    .line 20
    if-nez v1, :cond_0

    .line 22
    :try_start_1
    invoke-direct {p0}, Lretrofit2/m;->b()Lokhttp3/e;

    .line 25
    move-result-object v2

    .line 26
    iput-object v2, p0, Lretrofit2/m;->f:Lokhttp3/e;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    move-object v0, v2

    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception v1

    .line 31
    :try_start_2
    invoke-static {v1}, Lretrofit2/x;->s(Ljava/lang/Throwable;)V

    .line 34
    iput-object v1, p0, Lretrofit2/m;->g:Ljava/lang/Throwable;

    .line 36
    goto :goto_0

    .line 37
    :catchall_1
    move-exception p1

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    :goto_0
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 40
    if-eqz v1, :cond_1

    .line 42
    invoke-interface {p1, p0, v1}, Lretrofit2/d;->a(Lretrofit2/b;Ljava/lang/Throwable;)V

    .line 45
    return-void

    .line 46
    :cond_1
    iget-boolean v1, p0, Lretrofit2/m;->e:Z

    .line 48
    if-eqz v1, :cond_2

    .line 50
    invoke-interface {v0}, Lokhttp3/e;->cancel()V

    .line 53
    :cond_2
    new-instance v1, Lretrofit2/m$a;

    .line 55
    invoke-direct {v1, p0, p1}, Lretrofit2/m$a;-><init>(Lretrofit2/m;Lretrofit2/d;)V

    .line 58
    invoke-interface {v0, v1}, Lokhttp3/e;->j7(Lokhttp3/f;)V

    .line 61
    return-void

    .line 62
    :cond_3
    :try_start_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 64
    const-string v0, "Already executed."

    .line 66
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 69
    throw p1

    .line 70
    :goto_1
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 71
    throw p1
.end method

.method public a()Lretrofit2/m;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lretrofit2/m<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lretrofit2/m;

    .line 3
    iget-object v1, p0, Lretrofit2/m;->a:Lretrofit2/r;

    .line 5
    iget-object v2, p0, Lretrofit2/m;->b:[Ljava/lang/Object;

    .line 7
    iget-object v3, p0, Lretrofit2/m;->c:Lokhttp3/e$a;

    .line 9
    iget-object v4, p0, Lretrofit2/m;->d:Lretrofit2/f;

    .line 11
    invoke-direct {v0, v1, v2, v3, v4}, Lretrofit2/m;-><init>(Lretrofit2/r;[Ljava/lang/Object;Lokhttp3/e$a;Lretrofit2/f;)V

    .line 14
    return-object v0
.end method

.method c(Lokhttp3/f0;)Lretrofit2/s;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/f0;",
            ")",
            "Lretrofit2/s<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lokhttp3/f0;->t()Lokhttp3/g0;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lokhttp3/f0$a;

    .line 7
    invoke-direct {v1, p1}, Lokhttp3/f0$a;-><init>(Lokhttp3/f0;)V

    .line 10
    new-instance p1, Lretrofit2/m$c;

    .line 12
    invoke-virtual {v0}, Lokhttp3/g0;->h()Lokhttp3/x;

    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v0}, Lokhttp3/g0;->g()J

    .line 19
    move-result-wide v3

    .line 20
    invoke-direct {p1, v2, v3, v4}, Lretrofit2/m$c;-><init>(Lokhttp3/x;J)V

    .line 23
    invoke-virtual {v1, p1}, Lokhttp3/f0$a;->b(Lokhttp3/g0;)Lokhttp3/f0$a;

    .line 26
    invoke-virtual {v1}, Lokhttp3/f0$a;->c()Lokhttp3/f0;

    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Lokhttp3/f0;->y()I

    .line 33
    move-result v1

    .line 34
    const/16 v2, 0xc8

    .line 36
    if-lt v1, v2, :cond_4

    .line 38
    const/16 v2, 0x12c

    .line 40
    if-lt v1, v2, :cond_0

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    const/16 v2, 0xcc

    .line 45
    if-eq v1, v2, :cond_3

    .line 47
    const/16 v2, 0xcd

    .line 49
    if-ne v1, v2, :cond_1

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    new-instance v1, Lretrofit2/m$b;

    .line 54
    invoke-direct {v1, v0}, Lretrofit2/m$b;-><init>(Lokhttp3/g0;)V

    .line 57
    :try_start_0
    iget-object v0, p0, Lretrofit2/m;->d:Lretrofit2/f;

    .line 59
    invoke-interface {v0, v1}, Lretrofit2/f;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    move-result-object v0

    .line 63
    invoke-static {v0, p1}, Lretrofit2/s;->m(Ljava/lang/Object;Lokhttp3/f0;)Lretrofit2/s;

    .line 66
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    return-object p1

    .line 68
    :catch_0
    move-exception p1

    .line 69
    iget-object v0, v1, Lretrofit2/m$b;->e:Ljava/io/IOException;

    .line 71
    if-nez v0, :cond_2

    .line 73
    throw p1

    .line 74
    :cond_2
    throw v0

    .line 75
    :cond_3
    :goto_0
    invoke-virtual {v0}, Lokhttp3/g0;->close()V

    .line 78
    const/4 v0, 0x0

    .line 79
    invoke-static {v0, p1}, Lretrofit2/s;->m(Ljava/lang/Object;Lokhttp3/f0;)Lretrofit2/s;

    .line 82
    move-result-object p1

    .line 83
    return-object p1

    .line 84
    :cond_4
    :goto_1
    :try_start_1
    invoke-static {v0}, Lretrofit2/x;->a(Lokhttp3/g0;)Lokhttp3/g0;

    .line 87
    move-result-object v1

    .line 88
    invoke-static {v1, p1}, Lretrofit2/s;->d(Lokhttp3/g0;Lokhttp3/f0;)Lretrofit2/s;

    .line 91
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 92
    invoke-virtual {v0}, Lokhttp3/g0;->close()V

    .line 95
    return-object p1

    .line 96
    :catchall_0
    move-exception p1

    .line 97
    invoke-virtual {v0}, Lokhttp3/g0;->close()V

    .line 100
    throw p1
.end method

.method public cancel()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lretrofit2/m;->e:Z

    .line 4
    monitor-enter p0

    .line 5
    :try_start_0
    iget-object v0, p0, Lretrofit2/m;->f:Lokhttp3/e;

    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-interface {v0}, Lokhttp3/e;->cancel()V

    .line 13
    :cond_0
    return-void

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    throw v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lretrofit2/m;->a()Lretrofit2/m;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic clone()Lretrofit2/b;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lretrofit2/m;->a()Lretrofit2/m;

    move-result-object v0

    return-object v0
.end method

.method public g1()Z
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lretrofit2/m;->e:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    monitor-enter p0

    .line 8
    :try_start_0
    iget-object v0, p0, Lretrofit2/m;->f:Lokhttp3/e;

    .line 10
    if-eqz v0, :cond_1

    .line 12
    invoke-interface {v0}, Lokhttp3/e;->g1()Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    const/4 v1, 0x0

    .line 22
    :goto_0
    monitor-exit p0

    .line 23
    return v1

    .line 24
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v0
.end method

.method public declared-synchronized y1()Z
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lretrofit2/m;->h:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw v0
.end method

.method public declared-synchronized z()Lokhttp3/d0;
    .locals 3

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lretrofit2/m;->f:Lokhttp3/e;

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-interface {v0}, Lokhttp3/e;->z()Lokhttp3/d0;

    .line 9
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    monitor-exit p0

    .line 11
    return-object v0

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    goto :goto_2

    .line 14
    :cond_0
    :try_start_1
    iget-object v0, p0, Lretrofit2/m;->g:Ljava/lang/Throwable;

    .line 16
    if-eqz v0, :cond_3

    .line 18
    instance-of v1, v0, Ljava/io/IOException;

    .line 20
    if-nez v1, :cond_2

    .line 22
    instance-of v1, v0, Ljava/lang/RuntimeException;

    .line 24
    if-eqz v1, :cond_1

    .line 26
    check-cast v0, Ljava/lang/RuntimeException;

    .line 28
    throw v0

    .line 29
    :cond_1
    check-cast v0, Ljava/lang/Error;

    .line 31
    throw v0

    .line 32
    :cond_2
    new-instance v0, Ljava/lang/RuntimeException;

    .line 34
    const-string v1, "Unable to create request."

    .line 36
    iget-object v2, p0, Lretrofit2/m;->g:Ljava/lang/Throwable;

    .line 38
    invoke-direct {v0, v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 41
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    :cond_3
    :try_start_2
    invoke-direct {p0}, Lretrofit2/m;->b()Lokhttp3/e;

    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lretrofit2/m;->f:Lokhttp3/e;

    .line 48
    check-cast v0, Lokhttp3/internal/connection/e;

    .line 50
    invoke-virtual {v0}, Lokhttp3/internal/connection/e;->z()Lokhttp3/d0;

    .line 53
    move-result-object v0
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/Error; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 54
    monitor-exit p0

    .line 55
    return-object v0

    .line 56
    :catch_0
    move-exception v0

    .line 57
    goto :goto_0

    .line 58
    :catch_1
    move-exception v0

    .line 59
    goto :goto_1

    .line 60
    :catch_2
    move-exception v0

    .line 61
    goto :goto_1

    .line 62
    :goto_0
    :try_start_3
    iput-object v0, p0, Lretrofit2/m;->g:Ljava/lang/Throwable;

    .line 64
    new-instance v1, Ljava/lang/RuntimeException;

    .line 66
    const-string v2, "Unable to create request."

    .line 68
    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 71
    throw v1

    .line 72
    :goto_1
    invoke-static {v0}, Lretrofit2/x;->s(Ljava/lang/Throwable;)V

    .line 75
    iput-object v0, p0, Lretrofit2/m;->g:Ljava/lang/Throwable;

    .line 77
    throw v0

    .line 78
    :goto_2
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 79
    throw v0
.end method
