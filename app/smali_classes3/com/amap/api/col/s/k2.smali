.class public final Lcom/amap/api/col/s/k2;
.super Ljava/lang/Object;
.source "Utils.java"


# direct methods
.method public static a(Ljava/lang/ref/WeakReference;)Lcom/amap/api/col/s/e2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "Lcom/amap/api/col/s/e2;",
            ">;)",
            "Lcom/amap/api/col/s/e2;"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    :cond_0
    new-instance p0, Ljava/lang/ref/WeakReference;

    .line 11
    new-instance v0, Lcom/amap/api/col/s/e2;

    .line 13
    invoke-direct {v0}, Lcom/amap/api/col/s/e2;-><init>()V

    .line 16
    invoke-direct {p0, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 19
    :cond_1
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Lcom/amap/api/col/s/e2;

    .line 25
    return-object p0
.end method

.method public static b(Landroid/content/Context;Lcom/amap/api/col/s/t0;)Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    :try_start_0
    invoke-static {p0}, Lcom/amap/api/col/s/o0;->G(Landroid/content/Context;)Ljava/lang/String;

    .line 9
    move-result-object v1

    .line 10
    const-string v2, "\"sim\":\""

    .line 12
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    const-string v1, "\",\"sdkversion\":\""

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    invoke-virtual {p1}, Lcom/amap/api/col/s/t0;->f()Ljava/lang/String;

    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    const-string v1, "\",\"product\":\""

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    invoke-virtual {p1}, Lcom/amap/api/col/s/t0;->d()Ljava/lang/String;

    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    const-string v1, "\",\"ed\":\""

    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    invoke-virtual {p1}, Lcom/amap/api/col/s/t0;->g()Ljava/lang/String;

    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    const-string p1, "\",\"nt\":\""

    .line 56
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    invoke-static {p0}, Lcom/amap/api/col/s/o0;->B(Landroid/content/Context;)I

    .line 62
    move-result p1

    .line 63
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 66
    const-string p1, "\",\"np\":\""

    .line 68
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    invoke-static {p0}, Lcom/amap/api/col/s/o0;->x(Landroid/content/Context;)Ljava/lang/String;

    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    const-string p1, "\",\"mnc\":\""

    .line 80
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    invoke-static {p0}, Lcom/amap/api/col/s/o0;->A(Landroid/content/Context;)Ljava/lang/String;

    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    const-string p1, "\",\"ant\":\""

    .line 92
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    invoke-static {p0}, Lcom/amap/api/col/s/o0;->D(Landroid/content/Context;)I

    .line 98
    move-result p0

    .line 99
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 102
    const-string p0, "\""

    .line 104
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 107
    goto :goto_0

    .line 108
    :catchall_0
    move-exception p0

    .line 109
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 112
    :goto_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    move-result-object p0

    .line 116
    return-object p0
.end method

.method public static c(Landroid/content/Context;Lcom/amap/api/col/s/e2;Ljava/lang/String;IILjava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p2}, Lcom/amap/api/col/s/g1;->i(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    iput-object p0, p1, Lcom/amap/api/col/s/e2;->a:Ljava/lang/String;

    .line 7
    iput p3, p1, Lcom/amap/api/col/s/e2;->d:I

    .line 9
    int-to-long p2, p4

    .line 10
    iput-wide p2, p1, Lcom/amap/api/col/s/e2;->b:J

    .line 12
    iput-object p5, p1, Lcom/amap/api/col/s/e2;->c:Ljava/lang/String;

    .line 14
    return-void
.end method

.method static d(Lcom/amap/api/col/s/s1;Ljava/lang/String;)[B
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [B

    .line 4
    const/4 v1, 0x0

    .line 5
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/amap/api/col/s/s1;->a(Ljava/lang/String;)Lcom/amap/api/col/s/s1$e;

    .line 8
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_5

    .line 9
    if-eqz p0, :cond_2

    .line 11
    :try_start_1
    invoke-virtual {p0}, Lcom/amap/api/col/s/s1$e;->a()Ljava/io/InputStream;

    .line 14
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 15
    if-nez v1, :cond_1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    :try_start_2
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 27
    :cond_0
    :goto_0
    :try_start_3
    invoke-virtual {p0}, Lcom/amap/api/col/s/s1$e;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 30
    goto :goto_3

    .line 31
    :catchall_1
    move-exception p0

    .line 32
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 35
    goto :goto_3

    .line 36
    :cond_1
    :try_start_4
    invoke-virtual {v1}, Ljava/io/InputStream;->available()I

    .line 39
    move-result p1

    .line 40
    new-array v0, p1, [B

    .line 42
    invoke-virtual {v1, v0}, Ljava/io/InputStream;->read([B)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 45
    :try_start_5
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 48
    goto :goto_1

    .line 49
    :catchall_2
    move-exception p1

    .line 50
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 53
    :goto_1
    :try_start_6
    invoke-virtual {p0}, Lcom/amap/api/col/s/s1$e;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 56
    goto :goto_2

    .line 57
    :catchall_3
    move-exception p0

    .line 58
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 61
    :goto_2
    return-object v0

    .line 62
    :catchall_4
    move-exception p1

    .line 63
    goto :goto_4

    .line 64
    :cond_2
    if-eqz p0, :cond_3

    .line 66
    :try_start_7
    invoke-virtual {p0}, Lcom/amap/api/col/s/s1$e;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 69
    :cond_3
    :goto_3
    return-object v0

    .line 70
    :catchall_5
    move-exception p1

    .line 71
    move-object p0, v1

    .line 72
    :goto_4
    :try_start_8
    const-string v2, "sui"

    .line 74
    const-string v3, "rdS"

    .line 76
    invoke-static {p1, v2, v3}, Lcom/amap/api/col/s/i1;->o(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_8

    .line 79
    if-eqz v1, :cond_4

    .line 81
    :try_start_9
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 84
    goto :goto_5

    .line 85
    :catchall_6
    move-exception p1

    .line 86
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 89
    :cond_4
    :goto_5
    if-eqz p0, :cond_5

    .line 91
    :try_start_a
    invoke-virtual {p0}, Lcom/amap/api/col/s/s1$e;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_7

    .line 94
    goto :goto_6

    .line 95
    :catchall_7
    move-exception p0

    .line 96
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 99
    :cond_5
    :goto_6
    return-object v0

    .line 100
    :catchall_8
    move-exception p1

    .line 101
    if-eqz v1, :cond_6

    .line 103
    :try_start_b
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_9

    .line 106
    goto :goto_7

    .line 107
    :catchall_9
    move-exception v0

    .line 108
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 111
    :cond_6
    :goto_7
    if-eqz p0, :cond_7

    .line 113
    :try_start_c
    invoke-virtual {p0}, Lcom/amap/api/col/s/s1$e;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_a

    .line 116
    goto :goto_8

    .line 117
    :catchall_a
    move-exception p0

    .line 118
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 121
    :cond_7
    :goto_8
    throw p1
.end method
