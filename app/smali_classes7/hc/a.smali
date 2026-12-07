.class public final Lhc/a;
.super Ljava/lang/Object;
.source "JavaNetAuthenticator.kt"

# interfaces
.implements Lokhttp3/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lhc/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n*\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ#\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Lhc/a;",
        "Lokhttp3/b;",
        "Lokhttp3/q;",
        "defaultDns",
        "<init>",
        "(Lokhttp3/q;)V",
        "Ljava/net/Proxy;",
        "Lokhttp3/v;",
        "url",
        "dns",
        "Ljava/net/InetAddress;",
        "b",
        "(Ljava/net/Proxy;Lokhttp3/v;Lokhttp3/q;)Ljava/net/InetAddress;",
        "Lokhttp3/h0;",
        "route",
        "Lokhttp3/f0;",
        "response",
        "Lokhttp3/d0;",
        "a",
        "(Lokhttp3/h0;Lokhttp3/f0;)Lokhttp3/d0;",
        "d",
        "Lokhttp3/q;",
        "okhttp"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final d:Lokhttp3/q;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 1
    invoke-direct {p0, v0, v1, v0}, Lhc/a;-><init>(Lokhttp3/q;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lokhttp3/q;)V
    .locals 1
    .param p1    # Lokhttp3/q;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const-string v0, "defaultDns"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhc/a;->d:Lokhttp3/q;

    return-void
.end method

.method public synthetic constructor <init>(Lokhttp3/q;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 3
    sget-object p1, Lokhttp3/q;->b:Lokhttp3/q;

    :cond_0
    invoke-direct {p0, p1}, Lhc/a;-><init>(Lokhttp3/q;)V

    return-void
.end method

.method private final b(Ljava/net/Proxy;Lokhttp3/v;Lokhttp3/q;)Ljava/net/InetAddress;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    sget-object v1, Lhc/a$a;->a:[I

    .line 11
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 14
    move-result v0

    .line 15
    aget v0, v1, v0

    .line 17
    :goto_0
    const/4 v1, 0x1

    .line 18
    if-ne v0, v1, :cond_1

    .line 20
    invoke-virtual {p2}, Lokhttp3/v;->F()Ljava/lang/String;

    .line 23
    move-result-object p1

    .line 24
    invoke-interface {p3, p1}, Lokhttp3/q;->lookup(Ljava/lang/String;)Ljava/util/List;

    .line 27
    move-result-object p1

    .line 28
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Ljava/net/InetAddress;

    .line 34
    return-object p1

    .line 35
    :cond_1
    invoke-virtual {p1}, Ljava/net/Proxy;->address()Ljava/net/SocketAddress;

    .line 38
    move-result-object p1

    .line 39
    const-string p2, "null cannot be cast to non-null type java.net.InetSocketAddress"

    .line 41
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    check-cast p1, Ljava/net/InetSocketAddress;

    .line 46
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 49
    move-result-object p1

    .line 50
    const-string p2, "address() as InetSocketAddress).address"

    .line 52
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    return-object p1
.end method


# virtual methods
.method public a(Lokhttp3/h0;Lokhttp3/f0;)Lokhttp3/d0;
    .locals 18
    .param p1    # Lokhttp3/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lokhttp3/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const-string v1, "response"

    .line 5
    move-object/from16 v2, p2

    .line 7
    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-virtual {v2}, Lokhttp3/f0;->x()Ljava/util/List;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v2}, Lokhttp3/f0;->a0()Lokhttp3/d0;

    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {v3}, Lokhttp3/d0;->q()Lokhttp3/v;

    .line 21
    move-result-object v4

    .line 22
    invoke-virtual {v2}, Lokhttp3/f0;->y()I

    .line 25
    move-result v2

    .line 26
    const/16 v5, 0x197

    .line 28
    const/4 v6, 0x1

    .line 29
    if-ne v2, v5, :cond_0

    .line 31
    move v2, v6

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v2, 0x0

    .line 34
    :goto_0
    if-eqz p1, :cond_1

    .line 36
    invoke-virtual/range {p1 .. p1}, Lokhttp3/h0;->e()Ljava/net/Proxy;

    .line 39
    move-result-object v5

    .line 40
    if-nez v5, :cond_2

    .line 42
    :cond_1
    sget-object v5, Ljava/net/Proxy;->NO_PROXY:Ljava/net/Proxy;

    .line 44
    :cond_2
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 47
    move-result-object v1

    .line 48
    :cond_3
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    move-result v7

    .line 52
    if-eqz v7, :cond_9

    .line 54
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    move-result-object v7

    .line 58
    check-cast v7, Lokhttp3/h;

    .line 60
    invoke-virtual {v7}, Lokhttp3/h;->h()Ljava/lang/String;

    .line 63
    move-result-object v8

    .line 64
    const-string v9, "Basic"

    .line 66
    invoke-static {v9, v8, v6}, Lkotlin/text/StringsKt;->c2(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 69
    move-result v8

    .line 70
    if-nez v8, :cond_4

    .line 72
    goto :goto_1

    .line 73
    :cond_4
    if-eqz p1, :cond_5

    .line 75
    invoke-virtual/range {p1 .. p1}, Lokhttp3/h0;->d()Lokhttp3/a;

    .line 78
    move-result-object v8

    .line 79
    if-eqz v8, :cond_5

    .line 81
    invoke-virtual {v8}, Lokhttp3/a;->n()Lokhttp3/q;

    .line 84
    move-result-object v8

    .line 85
    if-nez v8, :cond_6

    .line 87
    :cond_5
    iget-object v8, v0, Lhc/a;->d:Lokhttp3/q;

    .line 89
    :cond_6
    if-eqz v2, :cond_7

    .line 91
    invoke-virtual {v5}, Ljava/net/Proxy;->address()Ljava/net/SocketAddress;

    .line 94
    move-result-object v9

    .line 95
    const-string v10, "null cannot be cast to non-null type java.net.InetSocketAddress"

    .line 97
    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    check-cast v9, Ljava/net/InetSocketAddress;

    .line 102
    invoke-virtual {v9}, Ljava/net/InetSocketAddress;->getHostName()Ljava/lang/String;

    .line 105
    move-result-object v10

    .line 106
    invoke-direct {v0, v5, v4, v8}, Lhc/a;->b(Ljava/net/Proxy;Lokhttp3/v;Lokhttp3/q;)Ljava/net/InetAddress;

    .line 109
    move-result-object v11

    .line 110
    invoke-virtual {v9}, Ljava/net/InetSocketAddress;->getPort()I

    .line 113
    move-result v12

    .line 114
    invoke-virtual {v4}, Lokhttp3/v;->X()Ljava/lang/String;

    .line 117
    move-result-object v13

    .line 118
    invoke-virtual {v7}, Lokhttp3/h;->g()Ljava/lang/String;

    .line 121
    move-result-object v14

    .line 122
    invoke-virtual {v7}, Lokhttp3/h;->h()Ljava/lang/String;

    .line 125
    move-result-object v15

    .line 126
    invoke-virtual {v4}, Lokhttp3/v;->a0()Ljava/net/URL;

    .line 129
    move-result-object v16

    .line 130
    sget-object v17, Ljava/net/Authenticator$RequestorType;->PROXY:Ljava/net/Authenticator$RequestorType;

    .line 132
    invoke-static/range {v10 .. v17}, Ljava/net/Authenticator;->requestPasswordAuthentication(Ljava/lang/String;Ljava/net/InetAddress;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/net/URL;Ljava/net/Authenticator$RequestorType;)Ljava/net/PasswordAuthentication;

    .line 135
    move-result-object v8

    .line 136
    goto :goto_2

    .line 137
    :cond_7
    invoke-virtual {v4}, Lokhttp3/v;->F()Ljava/lang/String;

    .line 140
    move-result-object v9

    .line 141
    const-string v10, "proxy"

    .line 143
    invoke-static {v5, v10}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    invoke-direct {v0, v5, v4, v8}, Lhc/a;->b(Ljava/net/Proxy;Lokhttp3/v;Lokhttp3/q;)Ljava/net/InetAddress;

    .line 149
    move-result-object v10

    .line 150
    invoke-virtual {v4}, Lokhttp3/v;->N()I

    .line 153
    move-result v11

    .line 154
    invoke-virtual {v4}, Lokhttp3/v;->X()Ljava/lang/String;

    .line 157
    move-result-object v12

    .line 158
    invoke-virtual {v7}, Lokhttp3/h;->g()Ljava/lang/String;

    .line 161
    move-result-object v13

    .line 162
    invoke-virtual {v7}, Lokhttp3/h;->h()Ljava/lang/String;

    .line 165
    move-result-object v14

    .line 166
    invoke-virtual {v4}, Lokhttp3/v;->a0()Ljava/net/URL;

    .line 169
    move-result-object v15

    .line 170
    sget-object v16, Ljava/net/Authenticator$RequestorType;->SERVER:Ljava/net/Authenticator$RequestorType;

    .line 172
    invoke-static/range {v9 .. v16}, Ljava/net/Authenticator;->requestPasswordAuthentication(Ljava/lang/String;Ljava/net/InetAddress;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/net/URL;Ljava/net/Authenticator$RequestorType;)Ljava/net/PasswordAuthentication;

    .line 175
    move-result-object v8

    .line 176
    :goto_2
    if-eqz v8, :cond_3

    .line 178
    if-eqz v2, :cond_8

    .line 180
    const-string v1, "Proxy-Authorization"

    .line 182
    goto :goto_3

    .line 183
    :cond_8
    const-string v1, "Authorization"

    .line 185
    :goto_3
    invoke-virtual {v8}, Ljava/net/PasswordAuthentication;->getUserName()Ljava/lang/String;

    .line 188
    move-result-object v2

    .line 189
    const-string v4, "auth.userName"

    .line 191
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 194
    invoke-virtual {v8}, Ljava/net/PasswordAuthentication;->getPassword()[C

    .line 197
    move-result-object v4

    .line 198
    const-string v5, "auth.password"

    .line 200
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 203
    new-instance v5, Ljava/lang/String;

    .line 205
    invoke-direct {v5, v4}, Ljava/lang/String;-><init>([C)V

    .line 208
    invoke-virtual {v7}, Lokhttp3/h;->f()Ljava/nio/charset/Charset;

    .line 211
    move-result-object v4

    .line 212
    invoke-static {v2, v5, v4}, Lokhttp3/o;->b(Ljava/lang/String;Ljava/lang/String;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 215
    move-result-object v2

    .line 216
    new-instance v4, Lokhttp3/d0$a;

    .line 218
    invoke-direct {v4, v3}, Lokhttp3/d0$a;-><init>(Lokhttp3/d0;)V

    .line 221
    invoke-virtual {v4, v1, v2}, Lokhttp3/d0$a;->n(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    .line 224
    invoke-virtual {v4}, Lokhttp3/d0$a;->b()Lokhttp3/d0;

    .line 227
    move-result-object v1

    .line 228
    return-object v1

    .line 229
    :cond_9
    const/4 v1, 0x0

    .line 230
    return-object v1
.end method
