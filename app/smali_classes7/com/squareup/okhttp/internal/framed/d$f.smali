.class Lcom/squareup/okhttp/internal/framed/d$f;
.super Lcom/squareup/okhttp/internal/f;
.source "FramedConnection.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/squareup/okhttp/internal/framed/d;->a0(ILokio/n;IZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:I

.field final synthetic c:Lokio/l;

.field final synthetic d:I

.field final synthetic e:Z

.field final synthetic f:Lcom/squareup/okhttp/internal/framed/d;


# direct methods
.method varargs constructor <init>(Lcom/squareup/okhttp/internal/framed/d;Ljava/lang/String;[Ljava/lang/Object;ILokio/l;IZ)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/squareup/okhttp/internal/framed/d$f;->f:Lcom/squareup/okhttp/internal/framed/d;

    .line 3
    iput p4, p0, Lcom/squareup/okhttp/internal/framed/d$f;->b:I

    .line 5
    iput-object p5, p0, Lcom/squareup/okhttp/internal/framed/d$f;->c:Lokio/l;

    .line 7
    iput p6, p0, Lcom/squareup/okhttp/internal/framed/d$f;->d:I

    .line 9
    iput-boolean p7, p0, Lcom/squareup/okhttp/internal/framed/d$f;->e:Z

    .line 11
    invoke-direct {p0, p2, p3}, Lcom/squareup/okhttp/internal/f;-><init>(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 14
    return-void
.end method


# virtual methods
.method public a()V
    .locals 5

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/squareup/okhttp/internal/framed/d$f;->f:Lcom/squareup/okhttp/internal/framed/d;

    .line 3
    invoke-static {v0}, Lcom/squareup/okhttp/internal/framed/d;->A(Lcom/squareup/okhttp/internal/framed/d;)Lcom/squareup/okhttp/internal/framed/m;

    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Lcom/squareup/okhttp/internal/framed/d$f;->b:I

    .line 9
    iget-object v2, p0, Lcom/squareup/okhttp/internal/framed/d$f;->c:Lokio/l;

    .line 11
    iget v3, p0, Lcom/squareup/okhttp/internal/framed/d$f;->d:I

    .line 13
    iget-boolean v4, p0, Lcom/squareup/okhttp/internal/framed/d$f;->e:Z

    .line 15
    invoke-interface {v0, v1, v2, v3, v4}, Lcom/squareup/okhttp/internal/framed/m;->c(ILokio/n;IZ)Z

    .line 18
    iget-object v0, p0, Lcom/squareup/okhttp/internal/framed/d$f;->f:Lcom/squareup/okhttp/internal/framed/d;

    .line 20
    iget-object v0, v0, Lcom/squareup/okhttp/internal/framed/d;->u:Lcom/squareup/okhttp/internal/framed/c;

    .line 22
    iget v1, p0, Lcom/squareup/okhttp/internal/framed/d$f;->b:I

    .line 24
    sget-object v2, Lcom/squareup/okhttp/internal/framed/a;->CANCEL:Lcom/squareup/okhttp/internal/framed/a;

    .line 26
    invoke-interface {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/c;->B(ILcom/squareup/okhttp/internal/framed/a;)V

    .line 29
    iget-object v0, p0, Lcom/squareup/okhttp/internal/framed/d$f;->f:Lcom/squareup/okhttp/internal/framed/d;

    .line 31
    monitor-enter v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    :try_start_1
    iget-object v1, p0, Lcom/squareup/okhttp/internal/framed/d$f;->f:Lcom/squareup/okhttp/internal/framed/d;

    .line 34
    invoke-static {v1}, Lcom/squareup/okhttp/internal/framed/d;->C(Lcom/squareup/okhttp/internal/framed/d;)Ljava/util/Set;

    .line 37
    move-result-object v1

    .line 38
    iget v2, p0, Lcom/squareup/okhttp/internal/framed/d$f;->b:I

    .line 40
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    move-result-object v2

    .line 44
    invoke-interface {v1, v2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 47
    monitor-exit v0

    .line 48
    return-void

    .line 49
    :catchall_0
    move-exception v1

    .line 50
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    :try_start_2
    throw v1
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 52
    :catch_0
    return-void
.end method
