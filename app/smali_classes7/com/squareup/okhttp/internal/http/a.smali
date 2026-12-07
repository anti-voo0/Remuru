.class public final Lcom/squareup/okhttp/internal/http/a;
.super Ljava/lang/Object;
.source "AuthenticatorAdapter.java"

# interfaces
.implements Lcom/squareup/okhttp/b;


# static fields
.field public static final a:Lcom/squareup/okhttp/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/squareup/okhttp/internal/http/a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lcom/squareup/okhttp/internal/http/a;->a:Lcom/squareup/okhttp/b;

    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private c(Ljava/net/Proxy;Lcom/squareup/okhttp/s;)Ljava/net/InetAddress;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Ljava/net/Proxy$Type;->DIRECT:Ljava/net/Proxy$Type;

    .line 9
    if-eq v0, v1, :cond_0

    .line 11
    invoke-virtual {p1}, Ljava/net/Proxy;->address()Ljava/net/SocketAddress;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/net/InetSocketAddress;

    .line 17
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_0
    invoke-virtual {p2}, Lcom/squareup/okhttp/s;->u()Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    invoke-static {p1}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method


# virtual methods
.method public a(Ljava/net/Proxy;Lcom/squareup/okhttp/a0;)Lcom/squareup/okhttp/y;
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual/range {p2 .. p2}, Lcom/squareup/okhttp/a0;->n()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual/range {p2 .. p2}, Lcom/squareup/okhttp/a0;->B()Lcom/squareup/okhttp/y;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/squareup/okhttp/y;->k()Lcom/squareup/okhttp/s;

    .line 12
    move-result-object v2

    .line 13
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 16
    move-result v3

    .line 17
    const/4 v4, 0x0

    .line 18
    :goto_0
    if-ge v4, v3, :cond_2

    .line 20
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object v5

    .line 24
    check-cast v5, Lcom/squareup/okhttp/h;

    .line 26
    invoke-virtual {v5}, Lcom/squareup/okhttp/h;->b()Ljava/lang/String;

    .line 29
    move-result-object v6

    .line 30
    const-string v7, "Basic"

    .line 32
    invoke-virtual {v7, v6}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 35
    move-result v6

    .line 36
    if-nez v6, :cond_0

    .line 38
    move-object/from16 v15, p0

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    invoke-virtual/range {p1 .. p1}, Ljava/net/Proxy;->address()Ljava/net/SocketAddress;

    .line 44
    move-result-object v6

    .line 45
    check-cast v6, Ljava/net/InetSocketAddress;

    .line 47
    invoke-virtual {v6}, Ljava/net/InetSocketAddress;->getHostName()Ljava/lang/String;

    .line 50
    move-result-object v7

    .line 51
    move-object/from16 v15, p0

    .line 53
    move-object/from16 v8, p1

    .line 55
    invoke-direct {v15, v8, v2}, Lcom/squareup/okhttp/internal/http/a;->c(Ljava/net/Proxy;Lcom/squareup/okhttp/s;)Ljava/net/InetAddress;

    .line 58
    move-result-object v9

    .line 59
    invoke-virtual {v6}, Ljava/net/InetSocketAddress;->getPort()I

    .line 62
    move-result v6

    .line 63
    invoke-virtual {v2}, Lcom/squareup/okhttp/s;->R()Ljava/lang/String;

    .line 66
    move-result-object v10

    .line 67
    invoke-virtual {v5}, Lcom/squareup/okhttp/h;->a()Ljava/lang/String;

    .line 70
    move-result-object v11

    .line 71
    invoke-virtual {v5}, Lcom/squareup/okhttp/h;->b()Ljava/lang/String;

    .line 74
    move-result-object v12

    .line 75
    invoke-virtual {v2}, Lcom/squareup/okhttp/s;->T()Ljava/net/URL;

    .line 78
    move-result-object v13

    .line 79
    sget-object v14, Ljava/net/Authenticator$RequestorType;->PROXY:Ljava/net/Authenticator$RequestorType;

    .line 81
    move-object v8, v9

    .line 82
    move v9, v6

    .line 83
    invoke-static/range {v7 .. v14}, Ljava/net/Authenticator;->requestPasswordAuthentication(Ljava/lang/String;Ljava/net/InetAddress;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/net/URL;Ljava/net/Authenticator$RequestorType;)Ljava/net/PasswordAuthentication;

    .line 86
    move-result-object v5

    .line 87
    if-nez v5, :cond_1

    .line 89
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 91
    goto :goto_0

    .line 92
    :cond_1
    invoke-virtual {v5}, Ljava/net/PasswordAuthentication;->getUserName()Ljava/lang/String;

    .line 95
    move-result-object v0

    .line 96
    new-instance v2, Ljava/lang/String;

    .line 98
    invoke-virtual {v5}, Ljava/net/PasswordAuthentication;->getPassword()[C

    .line 101
    move-result-object v3

    .line 102
    invoke-direct {v2, v3}, Ljava/lang/String;-><init>([C)V

    .line 105
    invoke-static {v0, v2}, Lcom/squareup/okhttp/m;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 108
    move-result-object v0

    .line 109
    invoke-virtual {v1}, Lcom/squareup/okhttp/y;->n()Lcom/squareup/okhttp/y$b;

    .line 112
    move-result-object v1

    .line 113
    const-string v2, "Proxy-Authorization"

    .line 115
    invoke-virtual {v1, v2, v0}, Lcom/squareup/okhttp/y$b;->m(Ljava/lang/String;Ljava/lang/String;)Lcom/squareup/okhttp/y$b;

    .line 118
    invoke-virtual {v1}, Lcom/squareup/okhttp/y$b;->g()Lcom/squareup/okhttp/y;

    .line 121
    move-result-object v0

    .line 122
    return-object v0

    .line 123
    :cond_2
    move-object/from16 v15, p0

    .line 125
    const/4 v0, 0x0

    .line 126
    return-object v0
.end method

.method public b(Ljava/net/Proxy;Lcom/squareup/okhttp/a0;)Lcom/squareup/okhttp/y;
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual/range {p2 .. p2}, Lcom/squareup/okhttp/a0;->n()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual/range {p2 .. p2}, Lcom/squareup/okhttp/a0;->B()Lcom/squareup/okhttp/y;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/squareup/okhttp/y;->k()Lcom/squareup/okhttp/s;

    .line 12
    move-result-object v2

    .line 13
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 16
    move-result v3

    .line 17
    const/4 v4, 0x0

    .line 18
    :goto_0
    if-ge v4, v3, :cond_2

    .line 20
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object v5

    .line 24
    check-cast v5, Lcom/squareup/okhttp/h;

    .line 26
    invoke-virtual {v5}, Lcom/squareup/okhttp/h;->b()Ljava/lang/String;

    .line 29
    move-result-object v6

    .line 30
    const-string v7, "Basic"

    .line 32
    invoke-virtual {v7, v6}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 35
    move-result v6

    .line 36
    if-nez v6, :cond_0

    .line 38
    move-object/from16 v6, p0

    .line 40
    move-object/from16 v15, p1

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    invoke-virtual {v2}, Lcom/squareup/okhttp/s;->u()Ljava/lang/String;

    .line 46
    move-result-object v7

    .line 47
    move-object/from16 v6, p0

    .line 49
    move-object/from16 v15, p1

    .line 51
    invoke-direct {v6, v15, v2}, Lcom/squareup/okhttp/internal/http/a;->c(Ljava/net/Proxy;Lcom/squareup/okhttp/s;)Ljava/net/InetAddress;

    .line 54
    move-result-object v8

    .line 55
    invoke-virtual {v2}, Lcom/squareup/okhttp/s;->H()I

    .line 58
    move-result v9

    .line 59
    invoke-virtual {v2}, Lcom/squareup/okhttp/s;->R()Ljava/lang/String;

    .line 62
    move-result-object v10

    .line 63
    invoke-virtual {v5}, Lcom/squareup/okhttp/h;->a()Ljava/lang/String;

    .line 66
    move-result-object v11

    .line 67
    invoke-virtual {v5}, Lcom/squareup/okhttp/h;->b()Ljava/lang/String;

    .line 70
    move-result-object v12

    .line 71
    invoke-virtual {v2}, Lcom/squareup/okhttp/s;->T()Ljava/net/URL;

    .line 74
    move-result-object v13

    .line 75
    sget-object v14, Ljava/net/Authenticator$RequestorType;->SERVER:Ljava/net/Authenticator$RequestorType;

    .line 77
    invoke-static/range {v7 .. v14}, Ljava/net/Authenticator;->requestPasswordAuthentication(Ljava/lang/String;Ljava/net/InetAddress;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/net/URL;Ljava/net/Authenticator$RequestorType;)Ljava/net/PasswordAuthentication;

    .line 80
    move-result-object v5

    .line 81
    if-nez v5, :cond_1

    .line 83
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 85
    goto :goto_0

    .line 86
    :cond_1
    invoke-virtual {v5}, Ljava/net/PasswordAuthentication;->getUserName()Ljava/lang/String;

    .line 89
    move-result-object v0

    .line 90
    new-instance v2, Ljava/lang/String;

    .line 92
    invoke-virtual {v5}, Ljava/net/PasswordAuthentication;->getPassword()[C

    .line 95
    move-result-object v3

    .line 96
    invoke-direct {v2, v3}, Ljava/lang/String;-><init>([C)V

    .line 99
    invoke-static {v0, v2}, Lcom/squareup/okhttp/m;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {v1}, Lcom/squareup/okhttp/y;->n()Lcom/squareup/okhttp/y$b;

    .line 106
    move-result-object v1

    .line 107
    const-string v2, "Authorization"

    .line 109
    invoke-virtual {v1, v2, v0}, Lcom/squareup/okhttp/y$b;->m(Ljava/lang/String;Ljava/lang/String;)Lcom/squareup/okhttp/y$b;

    .line 112
    invoke-virtual {v1}, Lcom/squareup/okhttp/y$b;->g()Lcom/squareup/okhttp/y;

    .line 115
    move-result-object v0

    .line 116
    return-object v0

    .line 117
    :cond_2
    move-object/from16 v6, p0

    .line 119
    const/4 v0, 0x0

    .line 120
    return-object v0
.end method
