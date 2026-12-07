.class final Lcom/squareup/okhttp/internal/framed/i$c;
.super Ljava/lang/Object;
.source "Http2.java"

# interfaces
.implements Lcom/squareup/okhttp/internal/framed/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/squareup/okhttp/internal/framed/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "c"
.end annotation


# instance fields
.field private final a:Lokio/n;

.field private final b:Lcom/squareup/okhttp/internal/framed/i$a;

.field private final c:Z

.field final d:Lcom/squareup/okhttp/internal/framed/h$a;


# direct methods
.method constructor <init>(Lokio/n;IZ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 6
    iput-boolean p3, p0, Lcom/squareup/okhttp/internal/framed/i$c;->c:Z

    .line 8
    new-instance p3, Lcom/squareup/okhttp/internal/framed/i$a;

    .line 10
    invoke-direct {p3, p1}, Lcom/squareup/okhttp/internal/framed/i$a;-><init>(Lokio/n;)V

    .line 13
    iput-object p3, p0, Lcom/squareup/okhttp/internal/framed/i$c;->b:Lcom/squareup/okhttp/internal/framed/i$a;

    .line 15
    new-instance p1, Lcom/squareup/okhttp/internal/framed/h$a;

    .line 17
    invoke-direct {p1, p2, p3}, Lcom/squareup/okhttp/internal/framed/h$a;-><init>(ILokio/c1;)V

    .line 20
    iput-object p1, p0, Lcom/squareup/okhttp/internal/framed/i$c;->d:Lcom/squareup/okhttp/internal/framed/h$a;

    .line 22
    return-void
.end method

.method private a(Lcom/squareup/okhttp/internal/framed/b$a;IBI)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p3, 0x1

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move v0, v1

    .line 9
    :goto_0
    and-int/lit8 v2, p3, 0x20

    .line 11
    if-nez v2, :cond_2

    .line 13
    and-int/lit8 v2, p3, 0x8

    .line 15
    if-eqz v2, :cond_1

    .line 17
    iget-object v1, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 19
    invoke-interface {v1}, Lokio/n;->readByte()B

    .line 22
    move-result v1

    .line 23
    and-int/lit16 v1, v1, 0xff

    .line 25
    int-to-short v1, v1

    .line 26
    :cond_1
    invoke-static {p2, p3, v1}, Lcom/squareup/okhttp/internal/framed/i;->g(IBS)I

    .line 29
    move-result p2

    .line 30
    iget-object p3, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 32
    invoke-interface {p1, v0, p4, p3, p2}, Lcom/squareup/okhttp/internal/framed/b$a;->E(ZILokio/n;I)V

    .line 35
    iget-object p1, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 37
    int-to-long p2, v1

    .line 38
    invoke-interface {p1, p2, p3}, Lokio/n;->skip(J)V

    .line 41
    return-void

    .line 42
    :cond_2
    const-string p1, "PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA"

    .line 44
    new-array p2, v1, [Ljava/lang/Object;

    .line 46
    invoke-static {p1, p2}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 49
    const/4 p1, 0x0

    .line 50
    throw p1
.end method

.method private b(Lcom/squareup/okhttp/internal/framed/b$a;IBI)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 p3, 0x0

    .line 2
    const/16 v0, 0x8

    .line 4
    if-lt p2, v0, :cond_3

    .line 6
    if-nez p4, :cond_2

    .line 8
    iget-object p4, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 10
    invoke-interface {p4}, Lokio/n;->readInt()I

    .line 13
    move-result p4

    .line 14
    iget-object v1, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 16
    invoke-interface {v1}, Lokio/n;->readInt()I

    .line 19
    move-result v1

    .line 20
    sub-int/2addr p2, v0

    .line 21
    invoke-static {v1}, Lcom/squareup/okhttp/internal/framed/a;->a(I)Lcom/squareup/okhttp/internal/framed/a;

    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_1

    .line 27
    sget-object p3, Lokio/o;->f:Lokio/o;

    .line 29
    if-lez p2, :cond_0

    .line 31
    iget-object p3, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 33
    int-to-long v1, p2

    .line 34
    invoke-interface {p3, v1, v2}, Lokio/n;->C1(J)Lokio/o;

    .line 37
    move-result-object p3

    .line 38
    :cond_0
    invoke-interface {p1, p4, v0, p3}, Lcom/squareup/okhttp/internal/framed/b$a;->J(ILcom/squareup/okhttp/internal/framed/a;Lokio/o;)V

    .line 41
    return-void

    .line 42
    :cond_1
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    move-result-object p1

    .line 46
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 49
    move-result-object p1

    .line 50
    const-string p2, "TYPE_GOAWAY unexpected error code: %d"

    .line 52
    invoke-static {p2, p1}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 55
    throw p3

    .line 56
    :cond_2
    const/4 p1, 0x0

    .line 57
    new-array p1, p1, [Ljava/lang/Object;

    .line 59
    const-string p2, "TYPE_GOAWAY streamId != 0"

    .line 61
    invoke-static {p2, p1}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 64
    throw p3

    .line 65
    :cond_3
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    move-result-object p1

    .line 69
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 72
    move-result-object p1

    .line 73
    const-string p2, "TYPE_GOAWAY length < 8: %s"

    .line 75
    invoke-static {p2, p1}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 78
    throw p3
.end method

.method private c(ISBI)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ISBI)",
            "Ljava/util/List<",
            "Lcom/squareup/okhttp/internal/framed/f;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/squareup/okhttp/internal/framed/i$c;->b:Lcom/squareup/okhttp/internal/framed/i$a;

    .line 3
    iput p1, v0, Lcom/squareup/okhttp/internal/framed/i$a;->e:I

    .line 5
    iput p1, v0, Lcom/squareup/okhttp/internal/framed/i$a;->b:I

    .line 7
    iput-short p2, v0, Lcom/squareup/okhttp/internal/framed/i$a;->f:S

    .line 9
    iput-byte p3, v0, Lcom/squareup/okhttp/internal/framed/i$a;->c:B

    .line 11
    iput p4, v0, Lcom/squareup/okhttp/internal/framed/i$a;->d:I

    .line 13
    iget-object p1, p0, Lcom/squareup/okhttp/internal/framed/i$c;->d:Lcom/squareup/okhttp/internal/framed/h$a;

    .line 15
    invoke-virtual {p1}, Lcom/squareup/okhttp/internal/framed/h$a;->m()V

    .line 18
    iget-object p1, p0, Lcom/squareup/okhttp/internal/framed/i$c;->d:Lcom/squareup/okhttp/internal/framed/h$a;

    .line 20
    invoke-virtual {p1}, Lcom/squareup/okhttp/internal/framed/h$a;->e()Ljava/util/List;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method private d(Lcom/squareup/okhttp/internal/framed/b$a;IBI)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p4, :cond_3

    .line 4
    and-int/lit8 v1, p3, 0x1

    .line 6
    if-eqz v1, :cond_0

    .line 8
    const/4 v1, 0x1

    .line 9
    move v4, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v4, v0

    .line 12
    :goto_0
    and-int/lit8 v1, p3, 0x8

    .line 14
    if-eqz v1, :cond_1

    .line 16
    iget-object v0, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 18
    invoke-interface {v0}, Lokio/n;->readByte()B

    .line 21
    move-result v0

    .line 22
    and-int/lit16 v0, v0, 0xff

    .line 24
    int-to-short v0, v0

    .line 25
    :cond_1
    and-int/lit8 v1, p3, 0x20

    .line 27
    if-eqz v1, :cond_2

    .line 29
    invoke-direct {p0, p1, p4}, Lcom/squareup/okhttp/internal/framed/i$c;->f(Lcom/squareup/okhttp/internal/framed/b$a;I)V

    .line 32
    add-int/lit8 p2, p2, -0x5

    .line 34
    :cond_2
    invoke-static {p2, p3, v0}, Lcom/squareup/okhttp/internal/framed/i;->g(IBS)I

    .line 37
    move-result p2

    .line 38
    invoke-direct {p0, p2, v0, p3, p4}, Lcom/squareup/okhttp/internal/framed/i$c;->c(ISBI)Ljava/util/List;

    .line 41
    move-result-object v7

    .line 42
    const/4 v6, -0x1

    .line 43
    sget-object v8, Lcom/squareup/okhttp/internal/framed/g;->HTTP_20_HEADERS:Lcom/squareup/okhttp/internal/framed/g;

    .line 45
    const/4 v3, 0x0

    .line 46
    move-object v2, p1

    .line 47
    move v5, p4

    .line 48
    invoke-interface/range {v2 .. v8}, Lcom/squareup/okhttp/internal/framed/b$a;->G(ZZIILjava/util/List;Lcom/squareup/okhttp/internal/framed/g;)V

    .line 51
    return-void

    .line 52
    :cond_3
    const-string p1, "PROTOCOL_ERROR: TYPE_HEADERS streamId == 0"

    .line 54
    new-array p2, v0, [Ljava/lang/Object;

    .line 56
    invoke-static {p1, p2}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 59
    const/4 p1, 0x0

    .line 60
    throw p1
.end method

.method private e(Lcom/squareup/okhttp/internal/framed/b$a;IBI)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    const/4 v1, 0x0

    .line 4
    if-ne p2, v0, :cond_2

    .line 6
    const/4 p2, 0x0

    .line 7
    if-nez p4, :cond_1

    .line 9
    iget-object p4, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 11
    invoke-interface {p4}, Lokio/n;->readInt()I

    .line 14
    move-result p4

    .line 15
    iget-object v0, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 17
    invoke-interface {v0}, Lokio/n;->readInt()I

    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x1

    .line 22
    and-int/2addr p3, v1

    .line 23
    if-eqz p3, :cond_0

    .line 25
    move p2, v1

    .line 26
    :cond_0
    invoke-interface {p1, p2, p4, v0}, Lcom/squareup/okhttp/internal/framed/b$a;->l(ZII)V

    .line 29
    return-void

    .line 30
    :cond_1
    const-string p1, "TYPE_PING streamId != 0"

    .line 32
    new-array p2, p2, [Ljava/lang/Object;

    .line 34
    invoke-static {p1, p2}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 37
    throw v1

    .line 38
    :cond_2
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    move-result-object p1

    .line 42
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 45
    move-result-object p1

    .line 46
    const-string p2, "TYPE_PING length != 8: %s"

    .line 48
    invoke-static {p2, p1}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 51
    throw v1
.end method

.method private f(Lcom/squareup/okhttp/internal/framed/b$a;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p2, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 3
    invoke-interface {p2}, Lokio/n;->readInt()I

    .line 6
    iget-object p2, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 8
    invoke-interface {p2}, Lokio/n;->readByte()B

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    return-void
.end method

.method private g(Lcom/squareup/okhttp/internal/framed/b$a;IBI)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 p3, 0x5

    .line 2
    const/4 v0, 0x0

    .line 3
    if-ne p2, p3, :cond_1

    .line 5
    if-eqz p4, :cond_0

    .line 7
    invoke-direct {p0, p1, p4}, Lcom/squareup/okhttp/internal/framed/i$c;->f(Lcom/squareup/okhttp/internal/framed/b$a;I)V

    .line 10
    return-void

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    new-array p1, p1, [Ljava/lang/Object;

    .line 14
    const-string p2, "TYPE_PRIORITY streamId == 0"

    .line 16
    invoke-static {p2, p1}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 19
    throw v0

    .line 20
    :cond_1
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    move-result-object p1

    .line 24
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 27
    move-result-object p1

    .line 28
    const-string p2, "TYPE_PRIORITY length: %d != 5"

    .line 30
    invoke-static {p2, p1}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 33
    throw v0
.end method

.method private h(Lcom/squareup/okhttp/internal/framed/b$a;IBI)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p4, :cond_1

    .line 4
    and-int/lit8 v1, p3, 0x8

    .line 6
    if-eqz v1, :cond_0

    .line 8
    iget-object v0, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 10
    invoke-interface {v0}, Lokio/n;->readByte()B

    .line 13
    move-result v0

    .line 14
    and-int/lit16 v0, v0, 0xff

    .line 16
    int-to-short v0, v0

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 19
    invoke-interface {v1}, Lokio/n;->readInt()I

    .line 22
    move-result v1

    .line 23
    const v2, 0x7fffffff

    .line 26
    and-int/2addr v1, v2

    .line 27
    add-int/lit8 p2, p2, -0x4

    .line 29
    invoke-static {p2, p3, v0}, Lcom/squareup/okhttp/internal/framed/i;->g(IBS)I

    .line 32
    move-result p2

    .line 33
    invoke-direct {p0, p2, v0, p3, p4}, Lcom/squareup/okhttp/internal/framed/i$c;->c(ISBI)Ljava/util/List;

    .line 36
    move-result-object p2

    .line 37
    invoke-interface {p1, p4, v1, p2}, Lcom/squareup/okhttp/internal/framed/b$a;->j(IILjava/util/List;)V

    .line 40
    return-void

    .line 41
    :cond_1
    const-string p1, "PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0"

    .line 43
    new-array p2, v0, [Ljava/lang/Object;

    .line 45
    invoke-static {p1, p2}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 48
    const/4 p1, 0x0

    .line 49
    throw p1
.end method

.method private i(Lcom/squareup/okhttp/internal/framed/b$a;IBI)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 p3, 0x4

    .line 2
    const/4 v0, 0x0

    .line 3
    if-ne p2, p3, :cond_2

    .line 5
    if-eqz p4, :cond_1

    .line 7
    iget-object p2, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 9
    invoke-interface {p2}, Lokio/n;->readInt()I

    .line 12
    move-result p2

    .line 13
    invoke-static {p2}, Lcom/squareup/okhttp/internal/framed/a;->a(I)Lcom/squareup/okhttp/internal/framed/a;

    .line 16
    move-result-object p3

    .line 17
    if-eqz p3, :cond_0

    .line 19
    invoke-interface {p1, p4, p3}, Lcom/squareup/okhttp/internal/framed/b$a;->B(ILcom/squareup/okhttp/internal/framed/a;)V

    .line 22
    return-void

    .line 23
    :cond_0
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    move-result-object p1

    .line 27
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 30
    move-result-object p1

    .line 31
    const-string p2, "TYPE_RST_STREAM unexpected error code: %d"

    .line 33
    invoke-static {p2, p1}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 36
    throw v0

    .line 37
    :cond_1
    const/4 p1, 0x0

    .line 38
    new-array p1, p1, [Ljava/lang/Object;

    .line 40
    const-string p2, "TYPE_RST_STREAM streamId == 0"

    .line 42
    invoke-static {p2, p1}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 45
    throw v0

    .line 46
    :cond_2
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    move-result-object p1

    .line 50
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 53
    move-result-object p1

    .line 54
    const-string p2, "TYPE_RST_STREAM length: %d != 4"

    .line 56
    invoke-static {p2, p1}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 59
    throw v0
.end method

.method private k(Lcom/squareup/okhttp/internal/framed/b$a;IBI)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    if-nez p4, :cond_9

    .line 5
    const/4 p4, 0x1

    .line 6
    and-int/2addr p3, p4

    .line 7
    if-eqz p3, :cond_1

    .line 9
    if-nez p2, :cond_0

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    return-void

    .line 15
    :cond_0
    const-string p1, "FRAME_SIZE_ERROR ack frame should be empty!"

    .line 17
    new-array p2, v1, [Ljava/lang/Object;

    .line 19
    invoke-static {p1, p2}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 22
    throw v0

    .line 23
    :cond_1
    rem-int/lit8 p3, p2, 0x6

    .line 25
    if-nez p3, :cond_8

    .line 27
    new-instance p3, Lcom/squareup/okhttp/internal/framed/n;

    .line 29
    invoke-direct {p3}, Lcom/squareup/okhttp/internal/framed/n;-><init>()V

    .line 32
    move v2, v1

    .line 33
    :goto_0
    if-ge v2, p2, :cond_6

    .line 35
    iget-object v3, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 37
    invoke-interface {v3}, Lokio/n;->readShort()S

    .line 40
    move-result v3

    .line 41
    iget-object v4, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 43
    invoke-interface {v4}, Lokio/n;->readInt()I

    .line 46
    move-result v4

    .line 47
    packed-switch v3, :pswitch_data_0

    .line 50
    invoke-static {v3}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    .line 53
    move-result-object p1

    .line 54
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 57
    move-result-object p1

    .line 58
    const-string p2, "PROTOCOL_ERROR invalid settings id: %s"

    .line 60
    invoke-static {p2, p1}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 63
    throw v0

    .line 64
    :pswitch_0
    const/16 v5, 0x4000

    .line 66
    if-lt v4, v5, :cond_2

    .line 68
    const v5, 0xffffff

    .line 71
    if-gt v4, v5, :cond_2

    .line 73
    goto :goto_1

    .line 74
    :cond_2
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    move-result-object p1

    .line 78
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 81
    move-result-object p1

    .line 82
    const-string p2, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s"

    .line 84
    invoke-static {p2, p1}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 87
    throw v0

    .line 88
    :pswitch_1
    if-ltz v4, :cond_3

    .line 90
    const/4 v3, 0x7

    .line 91
    goto :goto_1

    .line 92
    :cond_3
    const-string p1, "PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1"

    .line 94
    new-array p2, v1, [Ljava/lang/Object;

    .line 96
    invoke-static {p1, p2}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 99
    throw v0

    .line 100
    :pswitch_2
    const/4 v3, 0x4

    .line 101
    goto :goto_1

    .line 102
    :pswitch_3
    if-eqz v4, :cond_5

    .line 104
    if-ne v4, p4, :cond_4

    .line 106
    goto :goto_1

    .line 107
    :cond_4
    const-string p1, "PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1"

    .line 109
    new-array p2, v1, [Ljava/lang/Object;

    .line 111
    invoke-static {p1, p2}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 114
    throw v0

    .line 115
    :cond_5
    :goto_1
    :pswitch_4
    invoke-virtual {p3, v3, v1, v4}, Lcom/squareup/okhttp/internal/framed/n;->u(III)Lcom/squareup/okhttp/internal/framed/n;

    .line 118
    add-int/lit8 v2, v2, 0x6

    .line 120
    goto :goto_0

    .line 121
    :cond_6
    invoke-interface {p1, v1, p3}, Lcom/squareup/okhttp/internal/framed/b$a;->I(ZLcom/squareup/okhttp/internal/framed/n;)V

    .line 124
    invoke-virtual {p3}, Lcom/squareup/okhttp/internal/framed/n;->i()I

    .line 127
    move-result p1

    .line 128
    if-ltz p1, :cond_7

    .line 130
    iget-object p1, p0, Lcom/squareup/okhttp/internal/framed/i$c;->d:Lcom/squareup/okhttp/internal/framed/h$a;

    .line 132
    invoke-virtual {p3}, Lcom/squareup/okhttp/internal/framed/n;->i()I

    .line 135
    move-result p2

    .line 136
    invoke-virtual {p1, p2}, Lcom/squareup/okhttp/internal/framed/h$a;->g(I)V

    .line 139
    :cond_7
    return-void

    .line 140
    :cond_8
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    move-result-object p1

    .line 144
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 147
    move-result-object p1

    .line 148
    const-string p2, "TYPE_SETTINGS length %% 6 != 0: %s"

    .line 150
    invoke-static {p2, p1}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 153
    throw v0

    .line 154
    :cond_9
    const-string p1, "TYPE_SETTINGS streamId != 0"

    .line 156
    new-array p2, v1, [Ljava/lang/Object;

    .line 158
    invoke-static {p1, p2}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 161
    throw v0

    .line 47
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_4
    .end packed-switch
.end method

.method private o(Lcom/squareup/okhttp/internal/framed/b$a;IBI)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 p3, 0x4

    .line 2
    const/4 v0, 0x0

    .line 3
    if-ne p2, p3, :cond_1

    .line 5
    iget-object p2, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 7
    invoke-interface {p2}, Lokio/n;->readInt()I

    .line 10
    move-result p2

    .line 11
    int-to-long p2, p2

    .line 12
    const-wide/32 v1, 0x7fffffff

    .line 15
    and-long/2addr p2, v1

    .line 16
    const-wide/16 v1, 0x0

    .line 18
    cmp-long v1, p2, v1

    .line 20
    if-eqz v1, :cond_0

    .line 22
    invoke-interface {p1, p4, p2, p3}, Lcom/squareup/okhttp/internal/framed/b$a;->q(IJ)V

    .line 25
    return-void

    .line 26
    :cond_0
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 29
    move-result-object p1

    .line 30
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 33
    move-result-object p1

    .line 34
    const-string p2, "windowSizeIncrement was 0"

    .line 36
    invoke-static {p2, p1}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 39
    throw v0

    .line 40
    :cond_1
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    move-result-object p1

    .line 44
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 47
    move-result-object p1

    .line 48
    const-string p2, "TYPE_WINDOW_UPDATE length !=4: %s"

    .line 50
    invoke-static {p2, p1}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 53
    throw v0
.end method


# virtual methods
.method public X0(Lcom/squareup/okhttp/internal/framed/b$a;)Z
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 3
    const-wide/16 v1, 0x9

    .line 5
    invoke-interface {v0, v1, v2}, Lokio/n;->M3(J)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    iget-object v0, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 10
    invoke-static {v0}, Lcom/squareup/okhttp/internal/framed/i;->f(Lokio/n;)I

    .line 13
    move-result v0

    .line 14
    if-ltz v0, :cond_1

    .line 16
    const/16 v1, 0x4000

    .line 18
    if-gt v0, v1, :cond_1

    .line 20
    iget-object v1, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 22
    invoke-interface {v1}, Lokio/n;->readByte()B

    .line 25
    move-result v1

    .line 26
    and-int/lit16 v1, v1, 0xff

    .line 28
    int-to-byte v1, v1

    .line 29
    iget-object v2, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 31
    invoke-interface {v2}, Lokio/n;->readByte()B

    .line 34
    move-result v2

    .line 35
    and-int/lit16 v2, v2, 0xff

    .line 37
    int-to-byte v2, v2

    .line 38
    iget-object v3, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 40
    invoke-interface {v3}, Lokio/n;->readInt()I

    .line 43
    move-result v3

    .line 44
    const v4, 0x7fffffff

    .line 47
    and-int/2addr v3, v4

    .line 48
    invoke-static {}, Lcom/squareup/okhttp/internal/framed/i;->d()Ljava/util/logging/Logger;

    .line 51
    move-result-object v4

    .line 52
    sget-object v5, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 54
    invoke-virtual {v4, v5}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    .line 57
    move-result v4

    .line 58
    const/4 v5, 0x1

    .line 59
    if-eqz v4, :cond_0

    .line 61
    invoke-static {}, Lcom/squareup/okhttp/internal/framed/i;->d()Ljava/util/logging/Logger;

    .line 64
    move-result-object v4

    .line 65
    invoke-static {v5, v3, v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/i$b;->b(ZIIBB)Ljava/lang/String;

    .line 68
    move-result-object v6

    .line 69
    invoke-virtual {v4, v6}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 72
    :cond_0
    packed-switch v1, :pswitch_data_0

    .line 75
    iget-object p1, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 77
    int-to-long v0, v0

    .line 78
    invoke-interface {p1, v0, v1}, Lokio/n;->skip(J)V

    .line 81
    goto :goto_0

    .line 82
    :pswitch_0
    invoke-direct {p0, p1, v0, v2, v3}, Lcom/squareup/okhttp/internal/framed/i$c;->o(Lcom/squareup/okhttp/internal/framed/b$a;IBI)V

    .line 85
    goto :goto_0

    .line 86
    :pswitch_1
    invoke-direct {p0, p1, v0, v2, v3}, Lcom/squareup/okhttp/internal/framed/i$c;->b(Lcom/squareup/okhttp/internal/framed/b$a;IBI)V

    .line 89
    goto :goto_0

    .line 90
    :pswitch_2
    invoke-direct {p0, p1, v0, v2, v3}, Lcom/squareup/okhttp/internal/framed/i$c;->e(Lcom/squareup/okhttp/internal/framed/b$a;IBI)V

    .line 93
    goto :goto_0

    .line 94
    :pswitch_3
    invoke-direct {p0, p1, v0, v2, v3}, Lcom/squareup/okhttp/internal/framed/i$c;->h(Lcom/squareup/okhttp/internal/framed/b$a;IBI)V

    .line 97
    goto :goto_0

    .line 98
    :pswitch_4
    invoke-direct {p0, p1, v0, v2, v3}, Lcom/squareup/okhttp/internal/framed/i$c;->k(Lcom/squareup/okhttp/internal/framed/b$a;IBI)V

    .line 101
    goto :goto_0

    .line 102
    :pswitch_5
    invoke-direct {p0, p1, v0, v2, v3}, Lcom/squareup/okhttp/internal/framed/i$c;->i(Lcom/squareup/okhttp/internal/framed/b$a;IBI)V

    .line 105
    goto :goto_0

    .line 106
    :pswitch_6
    invoke-direct {p0, p1, v0, v2, v3}, Lcom/squareup/okhttp/internal/framed/i$c;->g(Lcom/squareup/okhttp/internal/framed/b$a;IBI)V

    .line 109
    goto :goto_0

    .line 110
    :pswitch_7
    invoke-direct {p0, p1, v0, v2, v3}, Lcom/squareup/okhttp/internal/framed/i$c;->d(Lcom/squareup/okhttp/internal/framed/b$a;IBI)V

    .line 113
    goto :goto_0

    .line 114
    :pswitch_8
    invoke-direct {p0, p1, v0, v2, v3}, Lcom/squareup/okhttp/internal/framed/i$c;->a(Lcom/squareup/okhttp/internal/framed/b$a;IBI)V

    .line 117
    :goto_0
    return v5

    .line 118
    :cond_1
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    move-result-object p1

    .line 122
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 125
    move-result-object p1

    .line 126
    const-string v0, "FRAME_SIZE_ERROR: %s"

    .line 128
    invoke-static {v0, p1}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 131
    const/4 p1, 0x0

    .line 132
    throw p1

    .line 133
    :catch_0
    const/4 p1, 0x0

    .line 134
    return p1

    .line 72
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 3
    invoke-interface {v0}, Lokio/c1;->close()V

    .line 6
    return-void
.end method

.method public e1()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/squareup/okhttp/internal/framed/i$c;->c:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/squareup/okhttp/internal/framed/i$c;->a:Lokio/n;

    .line 8
    invoke-static {}, Lcom/squareup/okhttp/internal/framed/i;->c()Lokio/o;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Lokio/o;->s()I

    .line 15
    move-result v1

    .line 16
    int-to-long v1, v1

    .line 17
    invoke-interface {v0, v1, v2}, Lokio/n;->C1(J)Lokio/o;

    .line 20
    move-result-object v0

    .line 21
    invoke-static {}, Lcom/squareup/okhttp/internal/framed/i;->d()Ljava/util/logging/Logger;

    .line 24
    move-result-object v1

    .line 25
    sget-object v2, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 27
    invoke-virtual {v1, v2}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 33
    invoke-static {}, Lcom/squareup/okhttp/internal/framed/i;->d()Ljava/util/logging/Logger;

    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0}, Lokio/o;->u()Ljava/lang/String;

    .line 40
    move-result-object v2

    .line 41
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 44
    move-result-object v2

    .line 45
    const-string v3, "<< CONNECTION %s"

    .line 47
    invoke-static {v3, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v1, v2}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 54
    :cond_1
    invoke-static {}, Lcom/squareup/okhttp/internal/framed/i;->c()Lokio/o;

    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v1, v0}, Lokio/o;->equals(Ljava/lang/Object;)Z

    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_2

    .line 64
    :goto_0
    return-void

    .line 65
    :cond_2
    invoke-virtual {v0}, Lokio/o;->s0()Ljava/lang/String;

    .line 68
    move-result-object v0

    .line 69
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 72
    move-result-object v0

    .line 73
    const-string v1, "Expected a connection header but was %s"

    .line 75
    invoke-static {v1, v0}, Lcom/squareup/okhttp/internal/framed/i;->e(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 78
    const/4 v0, 0x0

    .line 79
    throw v0
.end method
