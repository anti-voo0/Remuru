.class public Lcom/android/volley/toolbox/y;
.super Ljava/io/ByteArrayOutputStream;
.source "PoolingByteArrayOutputStream.java"

# interfaces
.implements Ljava/lang/AutoCloseable;


# static fields
.field private static final b:I = 0x100


# instance fields
.field private final a:Lcom/android/volley/toolbox/h;


# direct methods
.method public constructor <init>(Lcom/android/volley/toolbox/h;)V
    .locals 1

    .prologue
    const/16 v0, 0x100

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/android/volley/toolbox/y;-><init>(Lcom/android/volley/toolbox/h;I)V

    return-void
.end method

.method public constructor <init>(Lcom/android/volley/toolbox/h;I)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/android/volley/toolbox/y;->a:Lcom/android/volley/toolbox/h;

    const/16 v0, 0x100

    .line 4
    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    move-result p2

    invoke-virtual {p1, p2}, Lcom/android/volley/toolbox/h;->a(I)[B

    move-result-object p1

    iput-object p1, p0, Ljava/io/ByteArrayOutputStream;->buf:[B

    return-void
.end method

.method private a(I)V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Ljava/io/ByteArrayOutputStream;->count:I

    .line 3
    add-int/2addr v0, p1

    .line 4
    iget-object p1, p0, Ljava/io/ByteArrayOutputStream;->buf:[B

    .line 6
    array-length p1, p1

    .line 7
    if-gt v0, p1, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/android/volley/toolbox/y;->a:Lcom/android/volley/toolbox/h;

    .line 12
    mul-int/lit8 v0, v0, 0x2

    .line 14
    invoke-virtual {p1, v0}, Lcom/android/volley/toolbox/h;->a(I)[B

    .line 17
    move-result-object p1

    .line 18
    iget-object v0, p0, Ljava/io/ByteArrayOutputStream;->buf:[B

    .line 20
    iget v1, p0, Ljava/io/ByteArrayOutputStream;->count:I

    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-static {v0, v2, p1, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 26
    iget-object v0, p0, Lcom/android/volley/toolbox/y;->a:Lcom/android/volley/toolbox/h;

    .line 28
    iget-object v1, p0, Ljava/io/ByteArrayOutputStream;->buf:[B

    .line 30
    invoke-virtual {v0, v1}, Lcom/android/volley/toolbox/h;->b([B)V

    .line 33
    iput-object p1, p0, Ljava/io/ByteArrayOutputStream;->buf:[B

    .line 35
    return-void
.end method


# virtual methods
.method public close()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/android/volley/toolbox/y;->a:Lcom/android/volley/toolbox/h;

    .line 3
    iget-object v1, p0, Ljava/io/ByteArrayOutputStream;->buf:[B

    .line 5
    invoke-virtual {v0, v1}, Lcom/android/volley/toolbox/h;->b([B)V

    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Ljava/io/ByteArrayOutputStream;->buf:[B

    .line 11
    invoke-super {p0}, Ljava/io/ByteArrayOutputStream;->close()V

    .line 14
    return-void
.end method

.method public finalize()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/android/volley/toolbox/y;->a:Lcom/android/volley/toolbox/h;

    .line 3
    iget-object v1, p0, Ljava/io/ByteArrayOutputStream;->buf:[B

    .line 5
    invoke-virtual {v0, v1}, Lcom/android/volley/toolbox/h;->b([B)V

    .line 8
    return-void
.end method

.method public declared-synchronized write(I)V
    .locals 1

    .prologue
    monitor-enter p0

    const/4 v0, 0x1

    .line 4
    :try_start_0
    invoke-direct {p0, v0}, Lcom/android/volley/toolbox/y;->a(I)V

    .line 5
    invoke-super {p0, p1}, Ljava/io/ByteArrayOutputStream;->write(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public declared-synchronized write([BII)V
    .locals 0

    .prologue
    monitor-enter p0

    .line 1
    :try_start_0
    invoke-direct {p0, p3}, Lcom/android/volley/toolbox/y;->a(I)V

    .line 2
    invoke-super {p0, p1, p2, p3}, Ljava/io/ByteArrayOutputStream;->write([BII)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
