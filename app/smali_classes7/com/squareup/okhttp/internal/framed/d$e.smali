.class Lcom/squareup/okhttp/internal/framed/d$e;
.super Lcom/squareup/okhttp/internal/f;
.source "FramedConnection.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/squareup/okhttp/internal/framed/d;->b0(ILjava/util/List;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:I

.field final synthetic c:Ljava/util/List;

.field final synthetic d:Z

.field final synthetic e:Lcom/squareup/okhttp/internal/framed/d;


# direct methods
.method varargs constructor <init>(Lcom/squareup/okhttp/internal/framed/d;Ljava/lang/String;[Ljava/lang/Object;ILjava/util/List;Z)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/squareup/okhttp/internal/framed/d$e;->e:Lcom/squareup/okhttp/internal/framed/d;

    .line 3
    iput p4, p0, Lcom/squareup/okhttp/internal/framed/d$e;->b:I

    .line 5
    iput-object p5, p0, Lcom/squareup/okhttp/internal/framed/d$e;->c:Ljava/util/List;

    .line 7
    iput-boolean p6, p0, Lcom/squareup/okhttp/internal/framed/d$e;->d:Z

    .line 9
    invoke-direct {p0, p2, p3}, Lcom/squareup/okhttp/internal/f;-><init>(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 12
    return-void
.end method


# virtual methods
.method public a()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/squareup/okhttp/internal/framed/d$e;->e:Lcom/squareup/okhttp/internal/framed/d;

    .line 3
    invoke-static {v0}, Lcom/squareup/okhttp/internal/framed/d;->A(Lcom/squareup/okhttp/internal/framed/d;)Lcom/squareup/okhttp/internal/framed/m;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    :try_start_0
    iget-object v0, p0, Lcom/squareup/okhttp/internal/framed/d$e;->e:Lcom/squareup/okhttp/internal/framed/d;

    .line 12
    iget-object v0, v0, Lcom/squareup/okhttp/internal/framed/d;->u:Lcom/squareup/okhttp/internal/framed/c;

    .line 14
    iget v1, p0, Lcom/squareup/okhttp/internal/framed/d$e;->b:I

    .line 16
    sget-object v2, Lcom/squareup/okhttp/internal/framed/a;->CANCEL:Lcom/squareup/okhttp/internal/framed/a;

    .line 18
    invoke-interface {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/c;->B(ILcom/squareup/okhttp/internal/framed/a;)V

    .line 21
    iget-object v0, p0, Lcom/squareup/okhttp/internal/framed/d$e;->e:Lcom/squareup/okhttp/internal/framed/d;

    .line 23
    monitor-enter v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    :try_start_1
    iget-object v1, p0, Lcom/squareup/okhttp/internal/framed/d$e;->e:Lcom/squareup/okhttp/internal/framed/d;

    .line 26
    invoke-static {v1}, Lcom/squareup/okhttp/internal/framed/d;->C(Lcom/squareup/okhttp/internal/framed/d;)Ljava/util/Set;

    .line 29
    move-result-object v1

    .line 30
    iget v2, p0, Lcom/squareup/okhttp/internal/framed/d$e;->b:I

    .line 32
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    move-result-object v2

    .line 36
    invoke-interface {v1, v2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 39
    monitor-exit v0

    .line 40
    return-void

    .line 41
    :catchall_0
    move-exception v1

    .line 42
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    :try_start_2
    throw v1
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 44
    :catch_0
    return-void
.end method
