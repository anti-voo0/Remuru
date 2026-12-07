.class Lcom/squareup/okhttp/internal/http/h$b;
.super Ljava/lang/Object;
.source "HttpEngine.java"

# interfaces
.implements Lokio/c1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/squareup/okhttp/internal/http/h;->d(Lcom/squareup/okhttp/internal/http/b;Lcom/squareup/okhttp/a0;)Lcom/squareup/okhttp/a0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field a:Z

.field final synthetic b:Lokio/n;

.field final synthetic c:Lcom/squareup/okhttp/internal/http/b;

.field final synthetic d:Lokio/m;

.field final synthetic e:Lcom/squareup/okhttp/internal/http/h;


# direct methods
.method constructor <init>(Lcom/squareup/okhttp/internal/http/h;Lokio/n;Lcom/squareup/okhttp/internal/http/b;Lokio/m;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/squareup/okhttp/internal/http/h$b;->e:Lcom/squareup/okhttp/internal/http/h;

    .line 3
    iput-object p2, p0, Lcom/squareup/okhttp/internal/http/h$b;->b:Lokio/n;

    .line 5
    iput-object p3, p0, Lcom/squareup/okhttp/internal/http/h$b;->c:Lcom/squareup/okhttp/internal/http/b;

    .line 7
    iput-object p4, p0, Lcom/squareup/okhttp/internal/http/h$b;->d:Lokio/m;

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    return-void
.end method


# virtual methods
.method public D4(Lokio/l;J)J
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v1, 0x1

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/squareup/okhttp/internal/http/h$b;->b:Lokio/n;

    .line 4
    invoke-interface {v0, p1, p2, p3}, Lokio/c1;->D4(Lokio/l;J)J

    .line 7
    move-result-wide v6
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    const-wide/16 p2, -0x1

    .line 10
    cmp-long v0, v6, p2

    .line 12
    if-nez v0, :cond_1

    .line 14
    iget-boolean p1, p0, Lcom/squareup/okhttp/internal/http/h$b;->a:Z

    .line 16
    if-nez p1, :cond_0

    .line 18
    iput-boolean v1, p0, Lcom/squareup/okhttp/internal/http/h$b;->a:Z

    .line 20
    iget-object p1, p0, Lcom/squareup/okhttp/internal/http/h$b;->d:Lokio/m;

    .line 22
    invoke-interface {p1}, Lokio/a1;->close()V

    .line 25
    :cond_0
    return-wide p2

    .line 26
    :cond_1
    iget-object p2, p0, Lcom/squareup/okhttp/internal/http/h$b;->d:Lokio/m;

    .line 28
    invoke-interface {p2}, Lokio/m;->buffer()Lokio/l;

    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {p1}, Lokio/l;->size()J

    .line 35
    move-result-wide p2

    .line 36
    sub-long v4, p2, v6

    .line 38
    move-object v2, p1

    .line 39
    invoke-virtual/range {v2 .. v7}, Lokio/l;->o(Lokio/l;JJ)Lokio/l;

    .line 42
    iget-object p1, p0, Lcom/squareup/okhttp/internal/http/h$b;->d:Lokio/m;

    .line 44
    invoke-interface {p1}, Lokio/m;->W2()Lokio/m;

    .line 47
    return-wide v6

    .line 48
    :catch_0
    move-exception v0

    .line 49
    move-object p1, v0

    .line 50
    iget-boolean p2, p0, Lcom/squareup/okhttp/internal/http/h$b;->a:Z

    .line 52
    if-nez p2, :cond_2

    .line 54
    iput-boolean v1, p0, Lcom/squareup/okhttp/internal/http/h$b;->a:Z

    .line 56
    iget-object p2, p0, Lcom/squareup/okhttp/internal/http/h$b;->c:Lcom/squareup/okhttp/internal/http/b;

    .line 58
    invoke-interface {p2}, Lcom/squareup/okhttp/internal/http/b;->abort()V

    .line 61
    :cond_2
    throw p1
.end method

.method public I()Lokio/f1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/squareup/okhttp/internal/http/h$b;->b:Lokio/n;

    .line 3
    invoke-interface {v0}, Lokio/c1;->I()Lokio/f1;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public close()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/squareup/okhttp/internal/http/h$b;->a:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/16 v0, 0x64

    .line 7
    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 9
    invoke-static {p0, v0, v1}, Lcom/squareup/okhttp/internal/j;->h(Lokio/c1;ILjava/util/concurrent/TimeUnit;)Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Lcom/squareup/okhttp/internal/http/h$b;->a:Z

    .line 18
    iget-object v0, p0, Lcom/squareup/okhttp/internal/http/h$b;->c:Lcom/squareup/okhttp/internal/http/b;

    .line 20
    invoke-interface {v0}, Lcom/squareup/okhttp/internal/http/b;->abort()V

    .line 23
    :cond_0
    iget-object v0, p0, Lcom/squareup/okhttp/internal/http/h$b;->b:Lokio/n;

    .line 25
    invoke-interface {v0}, Lokio/c1;->close()V

    .line 28
    return-void
.end method
