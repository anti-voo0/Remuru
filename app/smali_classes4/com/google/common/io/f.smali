.class public abstract Lcom/google/common/io/f;
.super Ljava/lang/Object;
.source "ByteSource.java"


# annotations
.annotation build Lcom/google/common/annotations/c;
.end annotation

.annotation build Lcom/google/common/annotations/d;
.end annotation

.annotation runtime Lcom/google/common/io/r;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/common/io/f$a;,
        Lcom/google/common/io/f$e;,
        Lcom/google/common/io/f$c;,
        Lcom/google/common/io/f$b;,
        Lcom/google/common/io/f$d;
    }
.end annotation


# direct methods
.method protected constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static b(Ljava/lang/Iterable;)Lcom/google/common/io/f;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "sources"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/google/common/io/f;",
            ">;)",
            "Lcom/google/common/io/f;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/io/f$c;

    .line 3
    invoke-direct {v0, p0}, Lcom/google/common/io/f$c;-><init>(Ljava/lang/Iterable;)V

    .line 6
    return-object v0
.end method

.method public static c(Ljava/util/Iterator;)Lcom/google/common/io/f;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "sources"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Iterator<",
            "+",
            "Lcom/google/common/io/f;",
            ">;)",
            "Lcom/google/common/io/f;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/common/collect/k6;->B(Ljava/util/Iterator;)Lcom/google/common/collect/k6;

    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Lcom/google/common/io/f$c;

    .line 7
    invoke-direct {v0, p0}, Lcom/google/common/io/f$c;-><init>(Ljava/lang/Iterable;)V

    .line 10
    return-object v0
.end method

.method public static varargs d([Lcom/google/common/io/f;)Lcom/google/common/io/f;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "sources"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/common/collect/k6;->E([Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Lcom/google/common/io/f$c;

    .line 7
    invoke-direct {v0, p0}, Lcom/google/common/io/f$c;-><init>(Ljava/lang/Iterable;)V

    .line 10
    return-object v0
.end method

.method private h(Ljava/io/InputStream;)J
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "in"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    move-wide v2, v0

    .line 4
    :goto_0
    const-wide/32 v4, 0x7fffffff

    .line 7
    invoke-static {p1, v4, v5}, Lcom/google/common/io/h;->t(Ljava/io/InputStream;J)J

    .line 10
    move-result-wide v4

    .line 11
    cmp-long v6, v4, v0

    .line 13
    if-lez v6, :cond_0

    .line 15
    add-long/2addr v2, v4

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return-wide v2
.end method

.method public static i()Lcom/google/common/io/f;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/common/io/f$d;->d:Lcom/google/common/io/f$d;

    .line 3
    return-object v0
.end method

.method public static s([B)Lcom/google/common/io/f;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "b"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/io/f$b;

    .line 3
    invoke-direct {v0, p0}, Lcom/google/common/io/f$b;-><init>([B)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public a(Ljava/nio/charset/Charset;)Lcom/google/common/io/k;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "charset"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/io/f$a;

    .line 3
    invoke-direct {v0, p0, p1}, Lcom/google/common/io/f$a;-><init>(Lcom/google/common/io/f;Ljava/nio/charset/Charset;)V

    .line 6
    return-object v0
.end method

.method public e(Lcom/google/common/io/f;)Z
    .locals 8
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "other"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-static {}, Lcom/google/common/io/h;->d()[B

    .line 7
    move-result-object v0

    .line 8
    const/16 v1, 0x2000

    .line 10
    new-array v2, v1, [B

    .line 12
    invoke-static {}, Lcom/google/common/io/o;->b()Lcom/google/common/io/o;

    .line 15
    move-result-object v3

    .line 16
    :try_start_0
    invoke-virtual {p0}, Lcom/google/common/io/f;->m()Ljava/io/InputStream;

    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {v3, v4}, Lcom/google/common/io/o;->c(Ljava/io/Closeable;)Ljava/io/Closeable;

    .line 23
    invoke-virtual {p1}, Lcom/google/common/io/f;->m()Ljava/io/InputStream;

    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v3, p1}, Lcom/google/common/io/o;->c(Ljava/io/Closeable;)Ljava/io/Closeable;

    .line 30
    :cond_0
    const/4 v5, 0x0

    .line 31
    invoke-static {v4, v0, v5, v1}, Lcom/google/common/io/h;->n(Ljava/io/InputStream;[BII)I

    .line 34
    move-result v6

    .line 35
    invoke-static {p1, v2, v5, v1}, Lcom/google/common/io/h;->n(Ljava/io/InputStream;[BII)I

    .line 38
    move-result v7

    .line 39
    if-ne v6, v7, :cond_2

    .line 41
    invoke-static {v0, v2}, Ljava/util/Arrays;->equals([B[B)Z

    .line 44
    move-result v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    if-nez v7, :cond_1

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    if-eq v6, v1, :cond_0

    .line 50
    invoke-virtual {v3}, Lcom/google/common/io/o;->close()V

    .line 53
    const/4 p1, 0x1

    .line 54
    return p1

    .line 55
    :catchall_0
    move-exception p1

    .line 56
    goto :goto_1

    .line 57
    :cond_2
    :goto_0
    invoke-virtual {v3}, Lcom/google/common/io/o;->close()V

    .line 60
    return v5

    .line 61
    :goto_1
    :try_start_1
    invoke-virtual {v3, p1}, Lcom/google/common/io/o;->d(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 64
    const/4 p1, 0x0

    .line 65
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 66
    :catchall_1
    move-exception p1

    .line 67
    invoke-virtual {v3}, Lcom/google/common/io/o;->close()V

    .line 70
    throw p1
.end method

.method public f(Lcom/google/common/io/e;)J
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "sink"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-static {}, Lcom/google/common/io/o;->b()Lcom/google/common/io/o;

    .line 7
    move-result-object v0

    .line 8
    :try_start_0
    invoke-virtual {p0}, Lcom/google/common/io/f;->m()Ljava/io/InputStream;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Lcom/google/common/io/o;->c(Ljava/io/Closeable;)Ljava/io/Closeable;

    .line 15
    invoke-virtual {p1}, Lcom/google/common/io/e;->c()Ljava/io/OutputStream;

    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {v0, p1}, Lcom/google/common/io/o;->c(Ljava/io/Closeable;)Ljava/io/Closeable;

    .line 22
    invoke-static {v1, p1}, Lcom/google/common/io/h;->b(Ljava/io/InputStream;Ljava/io/OutputStream;)J

    .line 25
    move-result-wide v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    invoke-virtual {v0}, Lcom/google/common/io/o;->close()V

    .line 29
    return-wide v1

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    :try_start_1
    invoke-virtual {v0, p1}, Lcom/google/common/io/o;->d(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 34
    const/4 p1, 0x0

    .line 35
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 36
    :catchall_1
    move-exception p1

    .line 37
    invoke-virtual {v0}, Lcom/google/common/io/o;->close()V

    .line 40
    throw p1
.end method

.method public g(Ljava/io/OutputStream;)J
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "output"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-static {}, Lcom/google/common/io/o;->b()Lcom/google/common/io/o;

    .line 7
    move-result-object v0

    .line 8
    :try_start_0
    invoke-virtual {p0}, Lcom/google/common/io/f;->m()Ljava/io/InputStream;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Lcom/google/common/io/o;->c(Ljava/io/Closeable;)Ljava/io/Closeable;

    .line 15
    invoke-static {v1, p1}, Lcom/google/common/io/h;->b(Ljava/io/InputStream;Ljava/io/OutputStream;)J

    .line 18
    move-result-wide v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    invoke-virtual {v0}, Lcom/google/common/io/o;->close()V

    .line 22
    return-wide v1

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    :try_start_1
    invoke-virtual {v0, p1}, Lcom/google/common/io/o;->d(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 27
    const/4 p1, 0x0

    .line 28
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 29
    :catchall_1
    move-exception p1

    .line 30
    invoke-virtual {v0}, Lcom/google/common/io/o;->close()V

    .line 33
    throw p1
.end method

.method public j(Lcom/google/common/hash/q;)Lcom/google/common/hash/p;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "hashFunction"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/google/common/hash/q;->i()Lcom/google/common/hash/r;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lcom/google/common/hash/o;->a(Lcom/google/common/hash/i0;)Ljava/io/OutputStream;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Lcom/google/common/io/f;->g(Ljava/io/OutputStream;)J

    .line 12
    invoke-interface {p1}, Lcom/google/common/hash/r;->n()Lcom/google/common/hash/p;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public k()Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/common/io/f;->q()Lcom/google/common/base/e0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/google/common/base/e0;->e()Z

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x1

    .line 11
    if-eqz v1, :cond_1

    .line 13
    invoke-virtual {v0}, Lcom/google/common/base/e0;->d()Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/lang/Long;

    .line 19
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 22
    move-result-wide v0

    .line 23
    const-wide/16 v4, 0x0

    .line 25
    cmp-long v0, v0, v4

    .line 27
    if-nez v0, :cond_0

    .line 29
    return v3

    .line 30
    :cond_0
    return v2

    .line 31
    :cond_1
    invoke-static {}, Lcom/google/common/io/o;->b()Lcom/google/common/io/o;

    .line 34
    move-result-object v0

    .line 35
    :try_start_0
    invoke-virtual {p0}, Lcom/google/common/io/f;->m()Ljava/io/InputStream;

    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Lcom/google/common/io/o;->c(Ljava/io/Closeable;)Ljava/io/Closeable;

    .line 42
    invoke-virtual {v1}, Ljava/io/InputStream;->read()I

    .line 45
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    const/4 v4, -0x1

    .line 47
    if-ne v1, v4, :cond_2

    .line 49
    move v2, v3

    .line 50
    :cond_2
    invoke-virtual {v0}, Lcom/google/common/io/o;->close()V

    .line 53
    return v2

    .line 54
    :catchall_0
    move-exception v1

    .line 55
    :try_start_1
    invoke-virtual {v0, v1}, Lcom/google/common/io/o;->d(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 58
    const/4 v1, 0x0

    .line 59
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 60
    :catchall_1
    move-exception v1

    .line 61
    invoke-virtual {v0}, Lcom/google/common/io/o;->close()V

    .line 64
    throw v1
.end method

.method public l()Ljava/io/InputStream;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/common/io/f;->m()Ljava/io/InputStream;

    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Ljava/io/BufferedInputStream;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    check-cast v0, Ljava/io/BufferedInputStream;

    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v1, Ljava/io/BufferedInputStream;

    .line 14
    invoke-direct {v1, v0}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    .line 17
    return-object v1
.end method

.method public abstract m()Ljava/io/InputStream;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public n(Lcom/google/common/io/d;)Ljava/lang/Object;
    .locals 2
    .annotation runtime Lcom/google/common/io/f0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "processor"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/common/io/d<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-static {}, Lcom/google/common/io/o;->b()Lcom/google/common/io/o;

    .line 7
    move-result-object v0

    .line 8
    :try_start_0
    invoke-virtual {p0}, Lcom/google/common/io/f;->m()Ljava/io/InputStream;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Lcom/google/common/io/o;->c(Ljava/io/Closeable;)Ljava/io/Closeable;

    .line 15
    invoke-static {v1, p1}, Lcom/google/common/io/h;->o(Ljava/io/InputStream;Lcom/google/common/io/d;)Ljava/lang/Object;

    .line 18
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    invoke-virtual {v0}, Lcom/google/common/io/o;->close()V

    .line 22
    return-object p1

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    :try_start_1
    invoke-virtual {v0, p1}, Lcom/google/common/io/o;->d(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 27
    const/4 p1, 0x0

    .line 28
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 29
    :catchall_1
    move-exception p1

    .line 30
    invoke-virtual {v0}, Lcom/google/common/io/o;->close()V

    .line 33
    throw p1
.end method

.method public o()[B
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/common/io/o;->b()Lcom/google/common/io/o;

    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    invoke-virtual {p0}, Lcom/google/common/io/f;->m()Ljava/io/InputStream;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Lcom/google/common/io/o;->c(Ljava/io/Closeable;)Ljava/io/Closeable;

    .line 12
    invoke-virtual {p0}, Lcom/google/common/io/f;->q()Lcom/google/common/base/e0;

    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2}, Lcom/google/common/base/e0;->e()Z

    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_0

    .line 22
    invoke-virtual {v2}, Lcom/google/common/base/e0;->d()Ljava/lang/Object;

    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Ljava/lang/Long;

    .line 28
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 31
    move-result-wide v2

    .line 32
    invoke-static {v1, v2, v3}, Lcom/google/common/io/h;->v(Ljava/io/InputStream;J)[B

    .line 35
    move-result-object v1

    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception v1

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    invoke-static {v1}, Lcom/google/common/io/h;->u(Ljava/io/InputStream;)[B

    .line 42
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    :goto_0
    invoke-virtual {v0}, Lcom/google/common/io/o;->close()V

    .line 46
    return-object v1

    .line 47
    :goto_1
    :try_start_1
    invoke-virtual {v0, v1}, Lcom/google/common/io/o;->d(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 50
    const/4 v1, 0x0

    .line 51
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 52
    :catchall_1
    move-exception v1

    .line 53
    invoke-virtual {v0}, Lcom/google/common/io/o;->close()V

    .line 56
    throw v1
.end method

.method public p()J
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/common/io/f;->q()Lcom/google/common/base/e0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/google/common/base/e0;->e()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-virtual {v0}, Lcom/google/common/base/e0;->d()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/Long;

    .line 17
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 20
    move-result-wide v0

    .line 21
    return-wide v0

    .line 22
    :cond_0
    invoke-static {}, Lcom/google/common/io/o;->b()Lcom/google/common/io/o;

    .line 25
    move-result-object v0

    .line 26
    :try_start_0
    invoke-virtual {p0}, Lcom/google/common/io/f;->m()Ljava/io/InputStream;

    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Lcom/google/common/io/o;->c(Ljava/io/Closeable;)Ljava/io/Closeable;

    .line 33
    invoke-direct {p0, v1}, Lcom/google/common/io/f;->h(Ljava/io/InputStream;)J

    .line 36
    move-result-wide v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    invoke-virtual {v0}, Lcom/google/common/io/o;->close()V

    .line 40
    return-wide v1

    .line 41
    :catchall_0
    move-exception v1

    .line 42
    invoke-virtual {v0}, Lcom/google/common/io/o;->close()V

    .line 45
    throw v1

    .line 46
    :catch_0
    invoke-virtual {v0}, Lcom/google/common/io/o;->close()V

    .line 49
    invoke-static {}, Lcom/google/common/io/o;->b()Lcom/google/common/io/o;

    .line 52
    move-result-object v0

    .line 53
    :try_start_1
    invoke-virtual {p0}, Lcom/google/common/io/f;->m()Ljava/io/InputStream;

    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v0, v1}, Lcom/google/common/io/o;->c(Ljava/io/Closeable;)Ljava/io/Closeable;

    .line 60
    invoke-static {v1}, Lcom/google/common/io/h;->e(Ljava/io/InputStream;)J

    .line 63
    move-result-wide v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 64
    invoke-virtual {v0}, Lcom/google/common/io/o;->close()V

    .line 67
    return-wide v1

    .line 68
    :catchall_1
    move-exception v1

    .line 69
    :try_start_2
    invoke-virtual {v0, v1}, Lcom/google/common/io/o;->d(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 72
    const/4 v1, 0x0

    .line 73
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 74
    :catchall_2
    move-exception v1

    .line 75
    invoke-virtual {v0}, Lcom/google/common/io/o;->close()V

    .line 78
    throw v1
.end method

.method public q()Lcom/google/common/base/e0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/base/e0<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/common/base/e0;->a()Lcom/google/common/base/e0;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public r(JJ)Lcom/google/common/io/f;
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "offset",
            "length"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/io/f$e;

    .line 3
    move-object v1, p0

    .line 4
    move-wide v2, p1

    .line 5
    move-wide v4, p3

    .line 6
    invoke-direct/range {v0 .. v5}, Lcom/google/common/io/f$e;-><init>(Lcom/google/common/io/f;JJ)V

    .line 9
    return-object v0
.end method
