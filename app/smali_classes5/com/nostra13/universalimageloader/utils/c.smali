.class public final Lcom/nostra13/universalimageloader/utils/c;
.super Ljava/lang/Object;
.source "IoUtils.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/nostra13/universalimageloader/utils/c$a;
    }
.end annotation


# static fields
.field public static final a:I = 0x8000

.field public static final b:I = 0x7d000

.field public static final c:I = 0x4b


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(Ljava/io/Closeable;)V
    .locals 0

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    :try_start_0
    invoke-interface {p0}, Ljava/io/Closeable;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    :catch_0
    :cond_0
    return-void
.end method

.method public static b(Ljava/io/InputStream;Ljava/io/OutputStream;Lcom/nostra13/universalimageloader/utils/c$a;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0x8000

    .line 4
    invoke-static {p0, p1, p2, v0}, Lcom/nostra13/universalimageloader/utils/c;->c(Ljava/io/InputStream;Ljava/io/OutputStream;Lcom/nostra13/universalimageloader/utils/c$a;I)Z

    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public static c(Ljava/io/InputStream;Ljava/io/OutputStream;Lcom/nostra13/universalimageloader/utils/c$a;I)Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/io/InputStream;->available()I

    .line 4
    move-result v0

    .line 5
    if-gtz v0, :cond_0

    .line 7
    const v0, 0x7d000

    .line 10
    :cond_0
    new-array v1, p3, [B

    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-static {p2, v2, v0}, Lcom/nostra13/universalimageloader/utils/c;->e(Lcom/nostra13/universalimageloader/utils/c$a;II)Z

    .line 16
    move-result v3

    .line 17
    if-eqz v3, :cond_1

    .line 19
    return v2

    .line 20
    :cond_1
    move v3, v2

    .line 21
    :cond_2
    invoke-virtual {p0, v1, v2, p3}, Ljava/io/InputStream;->read([BII)I

    .line 24
    move-result v4

    .line 25
    const/4 v5, -0x1

    .line 26
    if-eq v4, v5, :cond_3

    .line 28
    invoke-virtual {p1, v1, v2, v4}, Ljava/io/OutputStream;->write([BII)V

    .line 31
    add-int/2addr v3, v4

    .line 32
    invoke-static {p2, v3, v0}, Lcom/nostra13/universalimageloader/utils/c;->e(Lcom/nostra13/universalimageloader/utils/c$a;II)Z

    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_2

    .line 38
    return v2

    .line 39
    :cond_3
    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V

    .line 42
    const/4 p0, 0x1

    .line 43
    return p0
.end method

.method public static d(Ljava/io/InputStream;)V
    .locals 4

    .prologue
    .line 1
    const v0, 0x8000

    .line 4
    new-array v1, v0, [B

    .line 6
    :goto_0
    const/4 v2, 0x0

    .line 7
    :try_start_0
    invoke-virtual {p0, v1, v2, v0}, Ljava/io/InputStream;->read([BII)I

    .line 10
    move-result v2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    const/4 v3, -0x1

    .line 12
    if-eq v2, v3, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-static {p0}, Lcom/nostra13/universalimageloader/utils/c;->a(Ljava/io/Closeable;)V

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    invoke-static {p0}, Lcom/nostra13/universalimageloader/utils/c;->a(Ljava/io/Closeable;)V

    .line 23
    throw v0

    .line 24
    :catch_0
    invoke-static {p0}, Lcom/nostra13/universalimageloader/utils/c;->a(Ljava/io/Closeable;)V

    .line 27
    return-void
.end method

.method private static e(Lcom/nostra13/universalimageloader/utils/c$a;II)Z
    .locals 0

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    invoke-interface {p0, p1, p2}, Lcom/nostra13/universalimageloader/utils/c$a;->a(II)Z

    .line 6
    move-result p0

    .line 7
    if-nez p0, :cond_0

    .line 9
    mul-int/lit8 p1, p1, 0x64

    .line 11
    div-int/2addr p1, p2

    .line 12
    const/16 p0, 0x4b

    .line 14
    if-ge p1, p0, :cond_0

    .line 16
    const/4 p0, 0x1

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method
