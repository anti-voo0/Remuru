.class public Lcom/google/crypto/tink/shaded/protobuf/x1;
.super Ljava/lang/Object;
.source "LazyFieldLite.java"


# instance fields
.field private a:Lcom/google/crypto/tink/shaded/protobuf/u;

.field private b:Lcom/google/crypto/tink/shaded/protobuf/u0;

.field protected volatile c:Lcom/google/crypto/tink/shaded/protobuf/o2;

.field private volatile d:Lcom/google/crypto/tink/shaded/protobuf/u;


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/u;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "extensionRegistry",
            "bytes"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-static {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/x1;->a(Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/u;)V

    .line 3
    iput-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->b:Lcom/google/crypto/tink/shaded/protobuf/u0;

    .line 4
    iput-object p2, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->a:Lcom/google/crypto/tink/shaded/protobuf/u;

    return-void
.end method

.method private static a(Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/u;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "extensionRegistry",
            "bytes"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_1

    .line 3
    if-eqz p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 8
    const-string p1, "found null ByteString"

    .line 10
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 13
    throw p0

    .line 14
    :cond_1
    new-instance p0, Ljava/lang/NullPointerException;

    .line 16
    const-string p1, "found null ExtensionRegistry"

    .line 18
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 21
    throw p0
.end method

.method public static e(Lcom/google/crypto/tink/shaded/protobuf/o2;)Lcom/google/crypto/tink/shaded/protobuf/x1;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/crypto/tink/shaded/protobuf/x1;

    .line 3
    invoke-direct {v0}, Lcom/google/crypto/tink/shaded/protobuf/x1;-><init>()V

    .line 6
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/shaded/protobuf/x1;->m(Lcom/google/crypto/tink/shaded/protobuf/o2;)Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 9
    return-object v0
.end method

.method private static j(Lcom/google/crypto/tink/shaded/protobuf/o2;Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/shaded/protobuf/o2;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "value",
            "otherBytes",
            "extensionRegistry"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-interface {p0}, Lcom/google/crypto/tink/shaded/protobuf/o2;->u1()Lcom/google/crypto/tink/shaded/protobuf/o2$a;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/o2$a;->v5(Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/shaded/protobuf/o2$a;

    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/o2$a;->build()Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 12
    move-result-object p0
    :try_end_0
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    :catch_0
    return-object p0
.end method


# virtual methods
.method public b()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->a:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 4
    iput-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 6
    iput-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->d:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 8
    return-void
.end method

.method public c()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->d:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 3
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/u;->f:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 5
    if-eq v0, v1, :cond_1

    .line 7
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 9
    if-nez v0, :cond_0

    .line 11
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->a:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 13
    if-eqz v0, :cond_1

    .line 15
    if-ne v0, v1, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    return v0

    .line 20
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 21
    return v0
.end method

.method protected d(Lcom/google/crypto/tink/shaded/protobuf/o2;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "defaultInstance"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_1

    .line 6
    :cond_0
    monitor-enter p0

    .line 7
    :try_start_0
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 9
    if-eqz v0, :cond_1

    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    goto :goto_2

    .line 15
    :cond_1
    :try_start_1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->a:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 17
    if-eqz v0, :cond_2

    .line 19
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/o2;->p2()Lcom/google/crypto/tink/shaded/protobuf/f3;

    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->a:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 25
    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->b:Lcom/google/crypto/tink/shaded/protobuf/u0;

    .line 27
    invoke-interface {v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/f3;->n(Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;

    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 33
    iput-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 35
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->a:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 37
    iput-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->d:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    iput-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 42
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/u;->f:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 44
    iput-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->d:Lcom/google/crypto/tink/shaded/protobuf/u;
    :try_end_1
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    goto :goto_0

    .line 47
    :catch_0
    :try_start_2
    iput-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 49
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/u;->f:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 51
    iput-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->d:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 53
    :goto_0
    monitor-exit p0

    .line 54
    :goto_1
    return-void

    .line 55
    :goto_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 56
    throw p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "o"
        }
    .end annotation

    .prologue
    .line 1
    if-ne p0, p1, :cond_0

    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/x1;

    .line 7
    if-nez v0, :cond_1

    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_1
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/x1;

    .line 13
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 15
    iget-object v1, p1, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 17
    if-nez v0, :cond_2

    .line 19
    if-nez v1, :cond_2

    .line 21
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/x1;->n()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/x1;->n()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/u;->equals(Ljava/lang/Object;)Z

    .line 32
    move-result p1

    .line 33
    return p1

    .line 34
    :cond_2
    if-eqz v0, :cond_3

    .line 36
    if-eqz v1, :cond_3

    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 41
    move-result p1

    .line 42
    return p1

    .line 43
    :cond_3
    if-eqz v0, :cond_4

    .line 45
    invoke-interface {v0}, Lcom/google/crypto/tink/shaded/protobuf/p2;->U0()Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {p1, v1}, Lcom/google/crypto/tink/shaded/protobuf/x1;->g(Lcom/google/crypto/tink/shaded/protobuf/o2;)Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 56
    move-result p1

    .line 57
    return p1

    .line 58
    :cond_4
    invoke-interface {v1}, Lcom/google/crypto/tink/shaded/protobuf/p2;->U0()Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/x1;->g(Lcom/google/crypto/tink/shaded/protobuf/o2;)Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 69
    move-result p1

    .line 70
    return p1
.end method

.method public f()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->d:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->d:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 7
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/u;->size()I

    .line 10
    move-result v0

    .line 11
    return v0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->a:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 14
    if-eqz v0, :cond_1

    .line 16
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/u;->size()I

    .line 19
    move-result v0

    .line 20
    return v0

    .line 21
    :cond_1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 23
    if-eqz v0, :cond_2

    .line 25
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 27
    invoke-interface {v0}, Lcom/google/crypto/tink/shaded/protobuf/o2;->F1()I

    .line 30
    move-result v0

    .line 31
    return v0

    .line 32
    :cond_2
    const/4 v0, 0x0

    .line 33
    return v0
.end method

.method public g(Lcom/google/crypto/tink/shaded/protobuf/o2;)Lcom/google/crypto/tink/shaded/protobuf/o2;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "defaultInstance"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/x1;->d(Lcom/google/crypto/tink/shaded/protobuf/o2;)V

    .line 4
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 6
    return-object p1
.end method

.method public h(Lcom/google/crypto/tink/shaded/protobuf/x1;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "other"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/x1;->c()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/x1;->c()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 14
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/x1;->k(Lcom/google/crypto/tink/shaded/protobuf/x1;)V

    .line 17
    return-void

    .line 18
    :cond_1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->b:Lcom/google/crypto/tink/shaded/protobuf/u0;

    .line 20
    if-nez v0, :cond_2

    .line 22
    iget-object v0, p1, Lcom/google/crypto/tink/shaded/protobuf/x1;->b:Lcom/google/crypto/tink/shaded/protobuf/u0;

    .line 24
    iput-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->b:Lcom/google/crypto/tink/shaded/protobuf/u0;

    .line 26
    :cond_2
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->a:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 28
    if-eqz v0, :cond_3

    .line 30
    iget-object v1, p1, Lcom/google/crypto/tink/shaded/protobuf/x1;->a:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 32
    if-eqz v1, :cond_3

    .line 34
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/u;->m(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->a:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 40
    return-void

    .line 41
    :cond_3
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 43
    if-nez v0, :cond_4

    .line 45
    iget-object v0, p1, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 47
    if-eqz v0, :cond_4

    .line 49
    iget-object p1, p1, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 51
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->a:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 53
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->b:Lcom/google/crypto/tink/shaded/protobuf/u0;

    .line 55
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/x1;->j(Lcom/google/crypto/tink/shaded/protobuf/o2;Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/x1;->m(Lcom/google/crypto/tink/shaded/protobuf/o2;)Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 62
    return-void

    .line 63
    :cond_4
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 65
    if-eqz v0, :cond_5

    .line 67
    iget-object v0, p1, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 69
    if-nez v0, :cond_5

    .line 71
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 73
    iget-object v1, p1, Lcom/google/crypto/tink/shaded/protobuf/x1;->a:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 75
    iget-object p1, p1, Lcom/google/crypto/tink/shaded/protobuf/x1;->b:Lcom/google/crypto/tink/shaded/protobuf/u0;

    .line 77
    invoke-static {v0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/x1;->j(Lcom/google/crypto/tink/shaded/protobuf/o2;Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/x1;->m(Lcom/google/crypto/tink/shaded/protobuf/o2;)Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 84
    return-void

    .line 85
    :cond_5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 87
    invoke-interface {v0}, Lcom/google/crypto/tink/shaded/protobuf/o2;->u1()Lcom/google/crypto/tink/shaded/protobuf/o2$a;

    .line 90
    move-result-object v0

    .line 91
    iget-object p1, p1, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 93
    invoke-interface {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/o2$a;->Z7(Lcom/google/crypto/tink/shaded/protobuf/o2;)Lcom/google/crypto/tink/shaded/protobuf/o2$a;

    .line 96
    move-result-object p1

    .line 97
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/o2$a;->build()Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 100
    move-result-object p1

    .line 101
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/x1;->m(Lcom/google/crypto/tink/shaded/protobuf/o2;)Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 104
    return-void
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public i(Lcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "input",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/x1;->c()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->y()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/x1;->l(Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->b:Lcom/google/crypto/tink/shaded/protobuf/u0;

    .line 17
    if-nez v0, :cond_1

    .line 19
    iput-object p2, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->b:Lcom/google/crypto/tink/shaded/protobuf/u0;

    .line 21
    :cond_1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->a:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 23
    if-eqz v0, :cond_2

    .line 25
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/z;->y()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/u;->m(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 32
    move-result-object p1

    .line 33
    iget-object p2, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->b:Lcom/google/crypto/tink/shaded/protobuf/u0;

    .line 35
    invoke-virtual {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/x1;->l(Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 38
    return-void

    .line 39
    :cond_2
    :try_start_0
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 41
    invoke-interface {v0}, Lcom/google/crypto/tink/shaded/protobuf/o2;->u1()Lcom/google/crypto/tink/shaded/protobuf/o2$a;

    .line 44
    move-result-object v0

    .line 45
    invoke-interface {v0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/o2$a;->r7(Lcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/shaded/protobuf/o2$a;

    .line 48
    move-result-object p1

    .line 49
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/o2$a;->build()Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/x1;->m(Lcom/google/crypto/tink/shaded/protobuf/o2;)Lcom/google/crypto/tink/shaded/protobuf/o2;
    :try_end_0
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0

    .line 56
    :catch_0
    return-void
.end method

.method public k(Lcom/google/crypto/tink/shaded/protobuf/x1;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "other"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Lcom/google/crypto/tink/shaded/protobuf/x1;->a:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 3
    iput-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->a:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 5
    iget-object v0, p1, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 7
    iput-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 9
    iget-object v0, p1, Lcom/google/crypto/tink/shaded/protobuf/x1;->d:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 11
    iput-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->d:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 13
    iget-object p1, p1, Lcom/google/crypto/tink/shaded/protobuf/x1;->b:Lcom/google/crypto/tink/shaded/protobuf/u0;

    .line 15
    if-eqz p1, :cond_0

    .line 17
    iput-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->b:Lcom/google/crypto/tink/shaded/protobuf/u0;

    .line 19
    :cond_0
    return-void
.end method

.method public l(Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "bytes",
            "extensionRegistry"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/x1;->a(Lcom/google/crypto/tink/shaded/protobuf/u0;Lcom/google/crypto/tink/shaded/protobuf/u;)V

    .line 4
    iput-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->a:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 6
    iput-object p2, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->b:Lcom/google/crypto/tink/shaded/protobuf/u0;

    .line 8
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 11
    iput-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->d:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 13
    return-void
.end method

.method public m(Lcom/google/crypto/tink/shaded/protobuf/o2;)Lcom/google/crypto/tink/shaded/protobuf/o2;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->a:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 6
    iput-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->d:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 8
    iput-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 10
    return-object v0
.end method

.method public n()Lcom/google/crypto/tink/shaded/protobuf/u;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->d:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->d:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->a:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 10
    if-eqz v0, :cond_1

    .line 12
    return-object v0

    .line 13
    :cond_1
    monitor-enter p0

    .line 14
    :try_start_0
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->d:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 16
    if-eqz v0, :cond_2

    .line 18
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->d:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 20
    monitor-exit p0

    .line 21
    return-object v0

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    goto :goto_1

    .line 24
    :cond_2
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 26
    if-nez v0, :cond_3

    .line 28
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/u;->f:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 30
    iput-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->d:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 32
    goto :goto_0

    .line 33
    :cond_3
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 35
    invoke-interface {v0}, Lcom/google/crypto/tink/shaded/protobuf/o2;->z1()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->d:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 41
    :goto_0
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->d:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 43
    monitor-exit p0

    .line 44
    return-object v0

    .line 45
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    throw v0
.end method

.method o(Lcom/google/crypto/tink/shaded/protobuf/y4;I)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "writer",
            "fieldNumber"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->d:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->d:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 7
    invoke-interface {p1, p2, v0}, Lcom/google/crypto/tink/shaded/protobuf/y4;->S(ILcom/google/crypto/tink/shaded/protobuf/u;)V

    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->a:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 13
    if-eqz v0, :cond_1

    .line 15
    invoke-interface {p1, p2, v0}, Lcom/google/crypto/tink/shaded/protobuf/y4;->S(ILcom/google/crypto/tink/shaded/protobuf/u;)V

    .line 18
    return-void

    .line 19
    :cond_1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 21
    if-eqz v0, :cond_2

    .line 23
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/x1;->c:Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 25
    invoke-interface {p1, p2, v0}, Lcom/google/crypto/tink/shaded/protobuf/y4;->E(ILjava/lang/Object;)V

    .line 28
    return-void

    .line 29
    :cond_2
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/u;->f:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 31
    invoke-interface {p1, p2, v0}, Lcom/google/crypto/tink/shaded/protobuf/y4;->S(ILcom/google/crypto/tink/shaded/protobuf/u;)V

    .line 34
    return-void
.end method
