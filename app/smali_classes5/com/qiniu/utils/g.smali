.class public Lcom/qiniu/utils/g;
.super Lorg/apache/http/entity/AbstractHttpEntity;
.source "MultipartEntity.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/qiniu/utils/g$b;
    }
.end annotation


# instance fields
.field private a:Ljava/lang/String;

.field private c:J

.field private d:J

.field private e:Lcom/qiniu/utils/e;

.field private f:Ljava/lang/StringBuffer;

.field private g:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/qiniu/utils/g$b;",
            ">;"
        }
    .end annotation
.end field

.field private h:Ljava/lang/String;

.field i:Ljava/util/concurrent/ExecutorService;


# direct methods
.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Lorg/apache/http/entity/AbstractHttpEntity;-><init>()V

    .line 4
    const-wide/16 v0, -0x1

    .line 6
    iput-wide v0, p0, Lcom/qiniu/utils/g;->c:J

    .line 8
    const-wide/16 v0, 0x0

    .line 10
    iput-wide v0, p0, Lcom/qiniu/utils/g;->d:J

    .line 12
    new-instance v0, Ljava/lang/StringBuffer;

    .line 14
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 17
    iput-object v0, p0, Lcom/qiniu/utils/g;->f:Ljava/lang/StringBuffer;

    .line 19
    new-instance v0, Ljava/util/ArrayList;

    .line 21
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 24
    iput-object v0, p0, Lcom/qiniu/utils/g;->g:Ljava/util/ArrayList;

    .line 26
    const-string v0, "--%s\r\nContent-Disposition: form-data;name=\"%s\";filename=\"%s\"\r\nContent-Type: %s\r\n\r\n"

    .line 28
    iput-object v0, p0, Lcom/qiniu/utils/g;->h:Ljava/lang/String;

    .line 30
    const/4 v0, 0x1

    .line 31
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, Lcom/qiniu/utils/g;->i:Ljava/util/concurrent/ExecutorService;

    .line 37
    const/16 v0, 0x20

    .line 39
    invoke-static {v0}, Lcom/qiniu/utils/g;->i(I)Ljava/lang/String;

    .line 42
    move-result-object v0

    .line 43
    iput-object v0, p0, Lcom/qiniu/utils/g;->a:Ljava/lang/String;

    .line 45
    new-instance v0, Lorg/apache/http/message/BasicHeader;

    .line 47
    new-instance v1, Ljava/lang/StringBuilder;

    .line 49
    const-string v2, "multipart/form-data; boundary="

    .line 51
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 54
    iget-object v2, p0, Lcom/qiniu/utils/g;->a:Ljava/lang/String;

    .line 56
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    move-result-object v1

    .line 63
    const-string v2, "Content-Type"

    .line 65
    invoke-direct {v0, v2, v1}, Lorg/apache/http/message/BasicHeader;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 68
    iput-object v0, p0, Lorg/apache/http/entity/AbstractHttpEntity;->contentType:Lorg/apache/http/Header;

    .line 70
    return-void
.end method

.method static synthetic a(Lcom/qiniu/utils/g;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/qiniu/utils/g;->h:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method static synthetic b(Lcom/qiniu/utils/g;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/qiniu/utils/g;->a:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method static synthetic c(Lcom/qiniu/utils/g;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/qiniu/utils/g;->d:J

    .line 3
    return-wide v0
.end method

.method static synthetic d(Lcom/qiniu/utils/g;J)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/qiniu/utils/g;->d:J

    .line 3
    add-long/2addr v0, p1

    .line 4
    iput-wide v0, p0, Lcom/qiniu/utils/g;->d:J

    .line 6
    return-wide v0
.end method

.method static synthetic e(Lcom/qiniu/utils/g;)Lcom/qiniu/utils/e;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/qiniu/utils/g;->e:Lcom/qiniu/utils/e;

    .line 3
    return-object p0
.end method

.method static synthetic f(Lcom/qiniu/utils/g;ILjava/io/OutputStream;[B)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Ljava/util/concurrent/ExecutionException;,
            Ljava/util/concurrent/TimeoutException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/qiniu/utils/g;->k(ILjava/io/OutputStream;[B)V

    .line 4
    return-void
.end method

.method private static i(I)Ljava/lang/String;
    .locals 5

    .prologue
    .line 1
    new-instance v0, Ljava/util/Random;

    .line 3
    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, p0, :cond_0

    .line 14
    const/16 v3, 0x24

    .line 16
    invoke-virtual {v0, v3}, Ljava/util/Random;->nextInt(I)I

    .line 19
    move-result v3

    .line 20
    const-string v4, "abcdefghijklmnopqrstuvwxyz0123456789"

    .line 22
    invoke-virtual {v4, v3}, Ljava/lang/String;->charAt(I)C

    .line 25
    move-result v3

    .line 26
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 29
    add-int/lit8 v2, v2, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method private k(ILjava/io/OutputStream;[B)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Ljava/util/concurrent/ExecutionException;,
            Ljava/util/concurrent/TimeoutException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/qiniu/utils/g$a;

    .line 3
    invoke-direct {v0, p0, p2, p3}, Lcom/qiniu/utils/g$a;-><init>(Lcom/qiniu/utils/g;Ljava/io/OutputStream;[B)V

    .line 6
    iget-object p2, p0, Lcom/qiniu/utils/g;->i:Ljava/util/concurrent/ExecutorService;

    .line 8
    invoke-interface {p2, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 11
    move-result-object p2

    .line 12
    int-to-long v0, p1

    .line 13
    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 15
    invoke-interface {p2, v0, v1, p1}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 18
    return-void
.end method


# virtual methods
.method public g(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/utils/g;->f:Ljava/lang/StringBuffer;

    .line 3
    iget-object v1, p0, Lcom/qiniu/utils/g;->a:Ljava/lang/String;

    .line 5
    filled-new-array {v1, p1, p2}, [Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    const-string p2, "--%s\r\nContent-Disposition: form-data; name=\"%s\"\r\n\r\n%s\r\n"

    .line 11
    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 18
    return-void
.end method

.method public getContent()Ljava/io/InputStream;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public getContentLength()J
    .locals 7

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/qiniu/utils/g;->c:J

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    cmp-long v2, v0, v2

    .line 7
    if-lez v2, :cond_0

    .line 9
    return-wide v0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/qiniu/utils/g;->f:Ljava/lang/StringBuffer;

    .line 12
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Ljava/lang/String;->getBytes()[B

    .line 19
    move-result-object v0

    .line 20
    array-length v0, v0

    .line 21
    int-to-long v0, v0

    .line 22
    iget-object v2, p0, Lcom/qiniu/utils/g;->g:Ljava/util/ArrayList;

    .line 24
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 27
    move-result v3

    .line 28
    const/4 v4, 0x0

    .line 29
    :goto_0
    if-ge v4, v3, :cond_1

    .line 31
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 34
    move-result-object v5

    .line 35
    add-int/lit8 v4, v4, 0x1

    .line 37
    check-cast v5, Lcom/qiniu/utils/g$b;

    .line 39
    invoke-virtual {v5}, Lcom/qiniu/utils/g$b;->a()J

    .line 42
    move-result-wide v5

    .line 43
    add-long/2addr v0, v5

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iget-object v2, p0, Lcom/qiniu/utils/g;->a:Ljava/lang/String;

    .line 47
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 50
    move-result v2

    .line 51
    add-int/lit8 v2, v2, 0x6

    .line 53
    int-to-long v2, v2

    .line 54
    add-long/2addr v0, v2

    .line 55
    iput-wide v0, p0, Lcom/qiniu/utils/g;->c:J

    .line 57
    return-wide v0
.end method

.method public h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/qiniu/utils/f;)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/utils/g;->g:Ljava/util/ArrayList;

    .line 3
    new-instance v1, Lcom/qiniu/utils/g$b;

    .line 5
    move-object v2, p0

    .line 6
    move-object v3, p1

    .line 7
    move-object v4, p2

    .line 8
    move-object v5, p3

    .line 9
    move-object v6, p4

    .line 10
    invoke-direct/range {v1 .. v6}, Lcom/qiniu/utils/g$b;-><init>(Lcom/qiniu/utils/g;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/qiniu/utils/f;)V

    .line 13
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 16
    return-void
.end method

.method public isRepeatable()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public isStreaming()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public j(Lcom/qiniu/utils/e;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/qiniu/utils/g;->e:Lcom/qiniu/utils/e;

    .line 3
    return-void
.end method

.method public writeTo(Ljava/io/OutputStream;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    iput-wide v0, p0, Lcom/qiniu/utils/g;->d:J

    .line 5
    iget-object v0, p0, Lcom/qiniu/utils/g;->f:Ljava/lang/StringBuffer;

    .line 7
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/String;->getBytes()[B

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p1, v0}, Ljava/io/OutputStream;->write([B)V

    .line 18
    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V

    .line 21
    iget-wide v0, p0, Lcom/qiniu/utils/g;->d:J

    .line 23
    iget-object v2, p0, Lcom/qiniu/utils/g;->f:Ljava/lang/StringBuffer;

    .line 25
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, Ljava/lang/String;->getBytes()[B

    .line 32
    move-result-object v2

    .line 33
    array-length v2, v2

    .line 34
    int-to-long v2, v2

    .line 35
    add-long/2addr v0, v2

    .line 36
    iput-wide v0, p0, Lcom/qiniu/utils/g;->d:J

    .line 38
    iget-object v2, p0, Lcom/qiniu/utils/g;->e:Lcom/qiniu/utils/e;

    .line 40
    if-eqz v2, :cond_0

    .line 42
    invoke-virtual {p0}, Lcom/qiniu/utils/g;->getContentLength()J

    .line 45
    move-result-wide v3

    .line 46
    invoke-interface {v2, v0, v1, v3, v4}, Lcom/qiniu/utils/e;->a(JJ)V

    .line 49
    :cond_0
    iget-object v0, p0, Lcom/qiniu/utils/g;->g:Ljava/util/ArrayList;

    .line 51
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 54
    move-result v1

    .line 55
    const/4 v2, 0x0

    .line 56
    :goto_0
    if-ge v2, v1, :cond_1

    .line 58
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 61
    move-result-object v3

    .line 62
    add-int/lit8 v2, v2, 0x1

    .line 64
    check-cast v3, Lcom/qiniu/utils/g$b;

    .line 66
    invoke-virtual {v3, p1}, Lcom/qiniu/utils/g$b;->b(Ljava/io/OutputStream;)V

    .line 69
    goto :goto_0

    .line 70
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 72
    const-string v1, "--"

    .line 74
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 77
    iget-object v1, p0, Lcom/qiniu/utils/g;->a:Ljava/lang/String;

    .line 79
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    const-string v1, "--\r\n"

    .line 84
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {v0}, Ljava/lang/String;->getBytes()[B

    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {p1, v0}, Ljava/io/OutputStream;->write([B)V

    .line 98
    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V

    .line 101
    iget-wide v1, p0, Lcom/qiniu/utils/g;->d:J

    .line 103
    array-length v0, v0

    .line 104
    int-to-long v3, v0

    .line 105
    add-long/2addr v1, v3

    .line 106
    iput-wide v1, p0, Lcom/qiniu/utils/g;->d:J

    .line 108
    iget-object v0, p0, Lcom/qiniu/utils/g;->e:Lcom/qiniu/utils/e;

    .line 110
    if-eqz v0, :cond_2

    .line 112
    invoke-virtual {p0}, Lcom/qiniu/utils/g;->getContentLength()J

    .line 115
    move-result-wide v3

    .line 116
    invoke-interface {v0, v1, v2, v3, v4}, Lcom/qiniu/utils/e;->a(JJ)V

    .line 119
    :cond_2
    invoke-virtual {p1}, Ljava/io/OutputStream;->close()V

    .line 122
    return-void
.end method
