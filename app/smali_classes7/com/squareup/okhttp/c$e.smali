.class final Lcom/squareup/okhttp/c$e;
.super Ljava/lang/Object;
.source "Cache.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/squareup/okhttp/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "e"
.end annotation


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Lcom/squareup/okhttp/r;

.field private final c:Ljava/lang/String;

.field private final d:Lcom/squareup/okhttp/x;

.field private final e:I

.field private final f:Ljava/lang/String;

.field private final g:Lcom/squareup/okhttp/r;

.field private final h:Lcom/squareup/okhttp/q;


# direct methods
.method public constructor <init>(Lcom/squareup/okhttp/a0;)V
    .locals 1

    .prologue
    .line 39
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 40
    invoke-virtual {p1}, Lcom/squareup/okhttp/a0;->B()Lcom/squareup/okhttp/y;

    move-result-object v0

    invoke-virtual {v0}, Lcom/squareup/okhttp/y;->r()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/squareup/okhttp/c$e;->a:Ljava/lang/String;

    .line 41
    invoke-static {p1}, Lcom/squareup/okhttp/internal/http/k;->p(Lcom/squareup/okhttp/a0;)Lcom/squareup/okhttp/r;

    move-result-object v0

    iput-object v0, p0, Lcom/squareup/okhttp/c$e;->b:Lcom/squareup/okhttp/r;

    .line 42
    invoke-virtual {p1}, Lcom/squareup/okhttp/a0;->B()Lcom/squareup/okhttp/y;

    move-result-object v0

    invoke-virtual {v0}, Lcom/squareup/okhttp/y;->m()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/squareup/okhttp/c$e;->c:Ljava/lang/String;

    .line 43
    invoke-virtual {p1}, Lcom/squareup/okhttp/a0;->A()Lcom/squareup/okhttp/x;

    move-result-object v0

    iput-object v0, p0, Lcom/squareup/okhttp/c$e;->d:Lcom/squareup/okhttp/x;

    .line 44
    invoke-virtual {p1}, Lcom/squareup/okhttp/a0;->o()I

    move-result v0

    iput v0, p0, Lcom/squareup/okhttp/c$e;->e:I

    .line 45
    invoke-virtual {p1}, Lcom/squareup/okhttp/a0;->w()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/squareup/okhttp/c$e;->f:Ljava/lang/String;

    .line 46
    invoke-virtual {p1}, Lcom/squareup/okhttp/a0;->s()Lcom/squareup/okhttp/r;

    move-result-object v0

    iput-object v0, p0, Lcom/squareup/okhttp/c$e;->g:Lcom/squareup/okhttp/r;

    .line 47
    invoke-virtual {p1}, Lcom/squareup/okhttp/a0;->p()Lcom/squareup/okhttp/q;

    move-result-object p1

    iput-object p1, p0, Lcom/squareup/okhttp/c$e;->h:Lcom/squareup/okhttp/q;

    return-void
.end method

.method public constructor <init>(Lokio/c1;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    :try_start_0
    invoke-static {p1}, Lokio/m0;->e(Lokio/c1;)Lokio/n;

    move-result-object v0

    .line 3
    move-object v1, v0

    check-cast v1, Lokio/w0;

    const-wide v2, 0x7fffffffffffffffL

    .line 4
    invoke-virtual {v1, v2, v3}, Lokio/w0;->a3(J)Ljava/lang/String;

    move-result-object v1

    .line 5
    iput-object v1, p0, Lcom/squareup/okhttp/c$e;->a:Ljava/lang/String;

    .line 6
    move-object v1, v0

    check-cast v1, Lokio/w0;

    .line 7
    invoke-virtual {v1, v2, v3}, Lokio/w0;->a3(J)Ljava/lang/String;

    move-result-object v1

    .line 8
    iput-object v1, p0, Lcom/squareup/okhttp/c$e;->c:Ljava/lang/String;

    .line 9
    new-instance v1, Lcom/squareup/okhttp/r$b;

    invoke-direct {v1}, Lcom/squareup/okhttp/r$b;-><init>()V

    .line 10
    invoke-static {v0}, Lcom/squareup/okhttp/c;->d(Lokio/n;)I

    move-result v4

    const/4 v5, 0x0

    move v6, v5

    :goto_0
    if-ge v6, v4, :cond_0

    .line 11
    move-object v7, v0

    check-cast v7, Lokio/w0;

    .line 12
    invoke-virtual {v7, v2, v3}, Lokio/w0;->a3(J)Ljava/lang/String;

    move-result-object v7

    .line 13
    invoke-virtual {v1, v7}, Lcom/squareup/okhttp/r$b;->d(Ljava/lang/String;)Lcom/squareup/okhttp/r$b;

    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_3

    .line 14
    :cond_0
    invoke-virtual {v1}, Lcom/squareup/okhttp/r$b;->f()Lcom/squareup/okhttp/r;

    move-result-object v1

    iput-object v1, p0, Lcom/squareup/okhttp/c$e;->b:Lcom/squareup/okhttp/r;

    .line 15
    move-object v1, v0

    check-cast v1, Lokio/w0;

    .line 16
    invoke-virtual {v1, v2, v3}, Lokio/w0;->a3(J)Ljava/lang/String;

    move-result-object v1

    .line 17
    invoke-static {v1}, Lcom/squareup/okhttp/internal/http/p;->b(Ljava/lang/String;)Lcom/squareup/okhttp/internal/http/p;

    move-result-object v1

    .line 18
    iget-object v4, v1, Lcom/squareup/okhttp/internal/http/p;->a:Lcom/squareup/okhttp/x;

    iput-object v4, p0, Lcom/squareup/okhttp/c$e;->d:Lcom/squareup/okhttp/x;

    .line 19
    iget v4, v1, Lcom/squareup/okhttp/internal/http/p;->b:I

    iput v4, p0, Lcom/squareup/okhttp/c$e;->e:I

    .line 20
    iget-object v1, v1, Lcom/squareup/okhttp/internal/http/p;->c:Ljava/lang/String;

    iput-object v1, p0, Lcom/squareup/okhttp/c$e;->f:Ljava/lang/String;

    .line 21
    new-instance v1, Lcom/squareup/okhttp/r$b;

    invoke-direct {v1}, Lcom/squareup/okhttp/r$b;-><init>()V

    .line 22
    invoke-static {v0}, Lcom/squareup/okhttp/c;->d(Lokio/n;)I

    move-result v4

    :goto_1
    if-ge v5, v4, :cond_1

    .line 23
    move-object v6, v0

    check-cast v6, Lokio/w0;

    .line 24
    invoke-virtual {v6, v2, v3}, Lokio/w0;->a3(J)Ljava/lang/String;

    move-result-object v6

    .line 25
    invoke-virtual {v1, v6}, Lcom/squareup/okhttp/r$b;->d(Ljava/lang/String;)Lcom/squareup/okhttp/r$b;

    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    .line 26
    :cond_1
    invoke-virtual {v1}, Lcom/squareup/okhttp/r$b;->f()Lcom/squareup/okhttp/r;

    move-result-object v1

    iput-object v1, p0, Lcom/squareup/okhttp/c$e;->g:Lcom/squareup/okhttp/r;

    .line 27
    invoke-direct {p0}, Lcom/squareup/okhttp/c$e;->a()Z

    move-result v1

    if-eqz v1, :cond_3

    .line 28
    move-object v1, v0

    check-cast v1, Lokio/w0;

    .line 29
    invoke-virtual {v1, v2, v3}, Lokio/w0;->a3(J)Ljava/lang/String;

    move-result-object v1

    .line 30
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v4

    if-gtz v4, :cond_2

    .line 31
    move-object v1, v0

    check-cast v1, Lokio/w0;

    .line 32
    invoke-virtual {v1, v2, v3}, Lokio/w0;->a3(J)Ljava/lang/String;

    move-result-object v1

    .line 33
    invoke-direct {p0, v0}, Lcom/squareup/okhttp/c$e;->c(Lokio/n;)Ljava/util/List;

    move-result-object v2

    .line 34
    invoke-direct {p0, v0}, Lcom/squareup/okhttp/c$e;->c(Lokio/n;)Ljava/util/List;

    move-result-object v0

    .line 35
    invoke-static {v1, v2, v0}, Lcom/squareup/okhttp/q;->b(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/squareup/okhttp/q;

    move-result-object v0

    iput-object v0, p0, Lcom/squareup/okhttp/c$e;->h:Lcom/squareup/okhttp/q;

    goto :goto_2

    .line 36
    :cond_2
    new-instance v0, Ljava/io/IOException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "expected \"\" but was \""

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\""

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    const/4 v0, 0x0

    .line 37
    iput-object v0, p0, Lcom/squareup/okhttp/c$e;->h:Lcom/squareup/okhttp/q;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    :goto_2
    invoke-interface {p1}, Lokio/c1;->close()V

    return-void

    :goto_3
    invoke-interface {p1}, Lokio/c1;->close()V

    throw v0
.end method

.method private a()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/squareup/okhttp/c$e;->a:Ljava/lang/String;

    .line 3
    const-string v1, "https://"

    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method private c(Lokio/n;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokio/n;",
            ")",
            "Ljava/util/List<",
            "Ljava/security/cert/Certificate;",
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
    invoke-static {p1}, Lcom/squareup/okhttp/c;->d(Lokio/n;)I

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 10
    return-object p1

    .line 11
    :cond_0
    :try_start_0
    const-string v1, "X.509"

    .line 13
    invoke-static {v1}, Ljava/security/cert/CertificateFactory;->getInstance(Ljava/lang/String;)Ljava/security/cert/CertificateFactory;

    .line 16
    move-result-object v1

    .line 17
    new-instance v2, Ljava/util/ArrayList;

    .line 19
    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 22
    const/4 v3, 0x0

    .line 23
    :goto_0
    if-ge v3, v0, :cond_1

    .line 25
    invoke-interface {p1}, Lokio/n;->v3()Ljava/lang/String;

    .line 28
    move-result-object v4

    .line 29
    new-instance v5, Lokio/l;

    .line 31
    invoke-direct {v5}, Lokio/l;-><init>()V

    .line 34
    invoke-static {v4}, Lokio/o;->i(Ljava/lang/String;)Lokio/o;

    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {v5, v4}, Lokio/l;->k0(Lokio/o;)Lokio/l;

    .line 41
    invoke-virtual {v5}, Lokio/l;->r0()Ljava/io/InputStream;

    .line 44
    move-result-object v4

    .line 45
    invoke-virtual {v1, v4}, Ljava/security/cert/CertificateFactory;->generateCertificate(Ljava/io/InputStream;)Ljava/security/cert/Certificate;

    .line 48
    move-result-object v4

    .line 49
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/security/cert/CertificateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    add-int/lit8 v3, v3, 0x1

    .line 54
    goto :goto_0

    .line 55
    :catch_0
    move-exception p1

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    return-object v2

    .line 58
    :goto_1
    new-instance v0, Ljava/io/IOException;

    .line 60
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 63
    move-result-object p1

    .line 64
    invoke-direct {v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 67
    throw v0
.end method

.method private e(Lokio/m;Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokio/m;",
            "Ljava/util/List<",
            "Ljava/security/cert/Certificate;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    int-to-long v0, v0

    .line 6
    invoke-interface {p1, v0, v1}, Lokio/m;->s1(J)Lokio/m;

    .line 9
    const/16 v0, 0xa

    .line 11
    invoke-interface {p1, v0}, Lokio/m;->writeByte(I)Lokio/m;

    .line 14
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x0

    .line 19
    :goto_0
    if-ge v2, v1, :cond_0

    .line 21
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    move-result-object v3

    .line 25
    check-cast v3, Ljava/security/cert/Certificate;

    .line 27
    invoke-virtual {v3}, Ljava/security/cert/Certificate;->getEncoded()[B

    .line 30
    move-result-object v3

    .line 31
    invoke-static {v3}, Lokio/o;->P([B)Lokio/o;

    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v3}, Lokio/o;->d()Ljava/lang/String;

    .line 38
    move-result-object v3

    .line 39
    invoke-interface {p1, v3}, Lokio/m;->i3(Ljava/lang/String;)Lokio/m;

    .line 42
    invoke-interface {p1, v0}, Lokio/m;->writeByte(I)Lokio/m;
    :try_end_0
    .catch Ljava/security/cert/CertificateEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    add-int/lit8 v2, v2, 0x1

    .line 47
    goto :goto_0

    .line 48
    :catch_0
    move-exception p1

    .line 49
    goto :goto_1

    .line 50
    :cond_0
    return-void

    .line 51
    :goto_1
    new-instance p2, Ljava/io/IOException;

    .line 53
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 56
    move-result-object p1

    .line 57
    invoke-direct {p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 60
    throw p2
.end method


# virtual methods
.method public b(Lcom/squareup/okhttp/y;Lcom/squareup/okhttp/a0;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/squareup/okhttp/c$e;->a:Ljava/lang/String;

    .line 3
    invoke-virtual {p1}, Lcom/squareup/okhttp/y;->r()Ljava/lang/String;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Lcom/squareup/okhttp/c$e;->c:Ljava/lang/String;

    .line 15
    invoke-virtual {p1}, Lcom/squareup/okhttp/y;->m()Ljava/lang/String;

    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    iget-object v0, p0, Lcom/squareup/okhttp/c$e;->b:Lcom/squareup/okhttp/r;

    .line 27
    invoke-static {p2, v0, p1}, Lcom/squareup/okhttp/internal/http/k;->q(Lcom/squareup/okhttp/a0;Lcom/squareup/okhttp/r;Lcom/squareup/okhttp/y;)Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_0

    .line 33
    const/4 p1, 0x1

    .line 34
    return p1

    .line 35
    :cond_0
    const/4 p1, 0x0

    .line 36
    return p1
.end method

.method public d(Lcom/squareup/okhttp/y;Lcom/squareup/okhttp/internal/b$g;)Lcom/squareup/okhttp/a0;
    .locals 4

    .prologue
    .line 1
    iget-object p1, p0, Lcom/squareup/okhttp/c$e;->g:Lcom/squareup/okhttp/r;

    .line 3
    const-string v0, "Content-Type"

    .line 5
    invoke-virtual {p1, v0}, Lcom/squareup/okhttp/r;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    move-result-object p1

    .line 9
    iget-object v0, p0, Lcom/squareup/okhttp/c$e;->g:Lcom/squareup/okhttp/r;

    .line 11
    const-string v1, "Content-Length"

    .line 13
    invoke-virtual {v0, v1}, Lcom/squareup/okhttp/r;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Lcom/squareup/okhttp/y$b;

    .line 19
    invoke-direct {v1}, Lcom/squareup/okhttp/y$b;-><init>()V

    .line 22
    iget-object v2, p0, Lcom/squareup/okhttp/c$e;->a:Ljava/lang/String;

    .line 24
    invoke-virtual {v1, v2}, Lcom/squareup/okhttp/y$b;->v(Ljava/lang/String;)Lcom/squareup/okhttp/y$b;

    .line 27
    move-result-object v1

    .line 28
    iget-object v2, p0, Lcom/squareup/okhttp/c$e;->c:Ljava/lang/String;

    .line 30
    const/4 v3, 0x0

    .line 31
    invoke-virtual {v1, v2, v3}, Lcom/squareup/okhttp/y$b;->o(Ljava/lang/String;Lcom/squareup/okhttp/z;)Lcom/squareup/okhttp/y$b;

    .line 34
    move-result-object v1

    .line 35
    iget-object v2, p0, Lcom/squareup/okhttp/c$e;->b:Lcom/squareup/okhttp/r;

    .line 37
    invoke-virtual {v1, v2}, Lcom/squareup/okhttp/y$b;->n(Lcom/squareup/okhttp/r;)Lcom/squareup/okhttp/y$b;

    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1}, Lcom/squareup/okhttp/y$b;->g()Lcom/squareup/okhttp/y;

    .line 44
    move-result-object v1

    .line 45
    new-instance v2, Lcom/squareup/okhttp/a0$b;

    .line 47
    invoke-direct {v2}, Lcom/squareup/okhttp/a0$b;-><init>()V

    .line 50
    invoke-virtual {v2, v1}, Lcom/squareup/okhttp/a0$b;->z(Lcom/squareup/okhttp/y;)Lcom/squareup/okhttp/a0$b;

    .line 53
    iget-object v1, p0, Lcom/squareup/okhttp/c$e;->d:Lcom/squareup/okhttp/x;

    .line 55
    invoke-virtual {v2, v1}, Lcom/squareup/okhttp/a0$b;->x(Lcom/squareup/okhttp/x;)Lcom/squareup/okhttp/a0$b;

    .line 58
    iget v1, p0, Lcom/squareup/okhttp/c$e;->e:I

    .line 60
    invoke-virtual {v2, v1}, Lcom/squareup/okhttp/a0$b;->q(I)Lcom/squareup/okhttp/a0$b;

    .line 63
    iget-object v1, p0, Lcom/squareup/okhttp/c$e;->f:Ljava/lang/String;

    .line 65
    invoke-virtual {v2, v1}, Lcom/squareup/okhttp/a0$b;->u(Ljava/lang/String;)Lcom/squareup/okhttp/a0$b;

    .line 68
    iget-object v1, p0, Lcom/squareup/okhttp/c$e;->g:Lcom/squareup/okhttp/r;

    .line 70
    invoke-virtual {v2, v1}, Lcom/squareup/okhttp/a0$b;->t(Lcom/squareup/okhttp/r;)Lcom/squareup/okhttp/a0$b;

    .line 73
    new-instance v1, Lcom/squareup/okhttp/c$d;

    .line 75
    invoke-direct {v1, p2, p1, v0}, Lcom/squareup/okhttp/c$d;-><init>(Lcom/squareup/okhttp/internal/b$g;Ljava/lang/String;Ljava/lang/String;)V

    .line 78
    invoke-virtual {v2, v1}, Lcom/squareup/okhttp/a0$b;->l(Lcom/squareup/okhttp/b0;)Lcom/squareup/okhttp/a0$b;

    .line 81
    iget-object p1, p0, Lcom/squareup/okhttp/c$e;->h:Lcom/squareup/okhttp/q;

    .line 83
    invoke-virtual {v2, p1}, Lcom/squareup/okhttp/a0$b;->r(Lcom/squareup/okhttp/q;)Lcom/squareup/okhttp/a0$b;

    .line 86
    invoke-virtual {v2}, Lcom/squareup/okhttp/a0$b;->m()Lcom/squareup/okhttp/a0;

    .line 89
    move-result-object p1

    .line 90
    return-object p1
.end method

.method public f(Lcom/squareup/okhttp/internal/b$e;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Lcom/squareup/okhttp/internal/b$e;->g(I)Lokio/a1;

    .line 5
    move-result-object p1

    .line 6
    invoke-static {p1}, Lokio/m0;->d(Lokio/a1;)Lokio/m;

    .line 9
    move-result-object p1

    .line 10
    iget-object v1, p0, Lcom/squareup/okhttp/c$e;->a:Ljava/lang/String;

    .line 12
    move-object v2, p1

    .line 13
    check-cast v2, Lokio/v0;

    .line 15
    invoke-virtual {v2, v1}, Lokio/v0;->i3(Ljava/lang/String;)Lokio/m;

    .line 18
    const/16 v1, 0xa

    .line 20
    invoke-virtual {v2, v1}, Lokio/v0;->writeByte(I)Lokio/m;

    .line 23
    iget-object v3, p0, Lcom/squareup/okhttp/c$e;->c:Ljava/lang/String;

    .line 25
    invoke-virtual {v2, v3}, Lokio/v0;->i3(Ljava/lang/String;)Lokio/m;

    .line 28
    invoke-virtual {v2, v1}, Lokio/v0;->writeByte(I)Lokio/m;

    .line 31
    iget-object v3, p0, Lcom/squareup/okhttp/c$e;->b:Lcom/squareup/okhttp/r;

    .line 33
    invoke-virtual {v3}, Lcom/squareup/okhttp/r;->i()I

    .line 36
    move-result v3

    .line 37
    int-to-long v3, v3

    .line 38
    invoke-virtual {v2, v3, v4}, Lokio/v0;->s1(J)Lokio/m;

    .line 41
    invoke-virtual {v2, v1}, Lokio/v0;->writeByte(I)Lokio/m;

    .line 44
    iget-object v3, p0, Lcom/squareup/okhttp/c$e;->b:Lcom/squareup/okhttp/r;

    .line 46
    invoke-virtual {v3}, Lcom/squareup/okhttp/r;->i()I

    .line 49
    move-result v3

    .line 50
    move v4, v0

    .line 51
    :goto_0
    const-string v5, ": "

    .line 53
    if-ge v4, v3, :cond_0

    .line 55
    iget-object v6, p0, Lcom/squareup/okhttp/c$e;->b:Lcom/squareup/okhttp/r;

    .line 57
    invoke-virtual {v6, v4}, Lcom/squareup/okhttp/r;->d(I)Ljava/lang/String;

    .line 60
    move-result-object v6

    .line 61
    invoke-virtual {v2, v6}, Lokio/v0;->i3(Ljava/lang/String;)Lokio/m;

    .line 64
    invoke-virtual {v2, v5}, Lokio/v0;->i3(Ljava/lang/String;)Lokio/m;

    .line 67
    iget-object v5, p0, Lcom/squareup/okhttp/c$e;->b:Lcom/squareup/okhttp/r;

    .line 69
    invoke-virtual {v5, v4}, Lcom/squareup/okhttp/r;->k(I)Ljava/lang/String;

    .line 72
    move-result-object v5

    .line 73
    invoke-virtual {v2, v5}, Lokio/v0;->i3(Ljava/lang/String;)Lokio/m;

    .line 76
    invoke-virtual {v2, v1}, Lokio/v0;->writeByte(I)Lokio/m;

    .line 79
    add-int/lit8 v4, v4, 0x1

    .line 81
    goto :goto_0

    .line 82
    :cond_0
    new-instance v3, Lcom/squareup/okhttp/internal/http/p;

    .line 84
    iget-object v4, p0, Lcom/squareup/okhttp/c$e;->d:Lcom/squareup/okhttp/x;

    .line 86
    iget v6, p0, Lcom/squareup/okhttp/c$e;->e:I

    .line 88
    iget-object v7, p0, Lcom/squareup/okhttp/c$e;->f:Ljava/lang/String;

    .line 90
    invoke-direct {v3, v4, v6, v7}, Lcom/squareup/okhttp/internal/http/p;-><init>(Lcom/squareup/okhttp/x;ILjava/lang/String;)V

    .line 93
    invoke-virtual {v3}, Lcom/squareup/okhttp/internal/http/p;->toString()Ljava/lang/String;

    .line 96
    move-result-object v3

    .line 97
    invoke-virtual {v2, v3}, Lokio/v0;->i3(Ljava/lang/String;)Lokio/m;

    .line 100
    invoke-virtual {v2, v1}, Lokio/v0;->writeByte(I)Lokio/m;

    .line 103
    iget-object v3, p0, Lcom/squareup/okhttp/c$e;->g:Lcom/squareup/okhttp/r;

    .line 105
    invoke-virtual {v3}, Lcom/squareup/okhttp/r;->i()I

    .line 108
    move-result v3

    .line 109
    int-to-long v3, v3

    .line 110
    invoke-virtual {v2, v3, v4}, Lokio/v0;->s1(J)Lokio/m;

    .line 113
    invoke-virtual {v2, v1}, Lokio/v0;->writeByte(I)Lokio/m;

    .line 116
    iget-object v3, p0, Lcom/squareup/okhttp/c$e;->g:Lcom/squareup/okhttp/r;

    .line 118
    invoke-virtual {v3}, Lcom/squareup/okhttp/r;->i()I

    .line 121
    move-result v3

    .line 122
    :goto_1
    if-ge v0, v3, :cond_1

    .line 124
    iget-object v4, p0, Lcom/squareup/okhttp/c$e;->g:Lcom/squareup/okhttp/r;

    .line 126
    invoke-virtual {v4, v0}, Lcom/squareup/okhttp/r;->d(I)Ljava/lang/String;

    .line 129
    move-result-object v4

    .line 130
    invoke-virtual {v2, v4}, Lokio/v0;->i3(Ljava/lang/String;)Lokio/m;

    .line 133
    invoke-virtual {v2, v5}, Lokio/v0;->i3(Ljava/lang/String;)Lokio/m;

    .line 136
    iget-object v4, p0, Lcom/squareup/okhttp/c$e;->g:Lcom/squareup/okhttp/r;

    .line 138
    invoke-virtual {v4, v0}, Lcom/squareup/okhttp/r;->k(I)Ljava/lang/String;

    .line 141
    move-result-object v4

    .line 142
    invoke-virtual {v2, v4}, Lokio/v0;->i3(Ljava/lang/String;)Lokio/m;

    .line 145
    invoke-virtual {v2, v1}, Lokio/v0;->writeByte(I)Lokio/m;

    .line 148
    add-int/lit8 v0, v0, 0x1

    .line 150
    goto :goto_1

    .line 151
    :cond_1
    invoke-direct {p0}, Lcom/squareup/okhttp/c$e;->a()Z

    .line 154
    move-result v0

    .line 155
    if-eqz v0, :cond_2

    .line 157
    invoke-virtual {v2, v1}, Lokio/v0;->writeByte(I)Lokio/m;

    .line 160
    iget-object v0, p0, Lcom/squareup/okhttp/c$e;->h:Lcom/squareup/okhttp/q;

    .line 162
    invoke-virtual {v0}, Lcom/squareup/okhttp/q;->a()Ljava/lang/String;

    .line 165
    move-result-object v0

    .line 166
    invoke-virtual {v2, v0}, Lokio/v0;->i3(Ljava/lang/String;)Lokio/m;

    .line 169
    invoke-virtual {v2, v1}, Lokio/v0;->writeByte(I)Lokio/m;

    .line 172
    iget-object v0, p0, Lcom/squareup/okhttp/c$e;->h:Lcom/squareup/okhttp/q;

    .line 174
    invoke-virtual {v0}, Lcom/squareup/okhttp/q;->f()Ljava/util/List;

    .line 177
    move-result-object v0

    .line 178
    invoke-direct {p0, p1, v0}, Lcom/squareup/okhttp/c$e;->e(Lokio/m;Ljava/util/List;)V

    .line 181
    iget-object v0, p0, Lcom/squareup/okhttp/c$e;->h:Lcom/squareup/okhttp/q;

    .line 183
    invoke-virtual {v0}, Lcom/squareup/okhttp/q;->d()Ljava/util/List;

    .line 186
    move-result-object v0

    .line 187
    invoke-direct {p0, p1, v0}, Lcom/squareup/okhttp/c$e;->e(Lokio/m;Ljava/util/List;)V

    .line 190
    :cond_2
    invoke-virtual {v2}, Lokio/v0;->close()V

    .line 193
    return-void
.end method
