.class public final Lokhttp3/internal/connection/d;
.super Ljava/lang/Object;
.source "ExchangeFinder.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ?\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u000c2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J7\u0010\u0017\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u000c2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\u0008!\u0010\"J\u0015\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#\u00a2\u0006\u0004\u0008&\u0010\'J\r\u0010$\u001a\u00020\u0011\u00a2\u0006\u0004\u0008$\u0010(J\u0015\u0010+\u001a\u00020\u00112\u0006\u0010*\u001a\u00020)\u00a2\u0006\u0004\u0008+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010-R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010.\u001a\u0004\u0008/\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u00101R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u00102R\u0018\u00105\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008$\u00104R\u0018\u00108\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001a\u00107R\u0016\u0010:\u001a\u00020\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u00109R\u0016\u0010;\u001a\u00020\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008&\u00109R\u0016\u0010=\u001a\u00020\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008<\u00109R\u0018\u0010@\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008>\u0010?\u00a8\u0006A"
    }
    d2 = {
        "Lokhttp3/internal/connection/d;",
        "",
        "Lokhttp3/internal/connection/g;",
        "connectionPool",
        "Lokhttp3/a;",
        "address",
        "Lokhttp3/internal/connection/e;",
        "call",
        "Lokhttp3/r;",
        "eventListener",
        "<init>",
        "(Lokhttp3/internal/connection/g;Lokhttp3/a;Lokhttp3/internal/connection/e;Lokhttp3/r;)V",
        "",
        "connectTimeout",
        "readTimeout",
        "writeTimeout",
        "pingIntervalMillis",
        "",
        "connectionRetryEnabled",
        "doExtensiveHealthChecks",
        "Lokhttp3/internal/connection/f;",
        "c",
        "(IIIIZZ)Lokhttp3/internal/connection/f;",
        "b",
        "(IIIIZ)Lokhttp3/internal/connection/f;",
        "Lokhttp3/h0;",
        "f",
        "()Lokhttp3/h0;",
        "Lokhttp3/b0;",
        "client",
        "Lokhttp3/internal/http/g;",
        "chain",
        "Lokhttp3/internal/http/d;",
        "a",
        "(Lokhttp3/b0;Lokhttp3/internal/http/g;)Lokhttp3/internal/http/d;",
        "Ljava/io/IOException;",
        "e",
        "",
        "h",
        "(Ljava/io/IOException;)V",
        "()Z",
        "Lokhttp3/v;",
        "url",
        "g",
        "(Lokhttp3/v;)Z",
        "Lokhttp3/internal/connection/g;",
        "Lokhttp3/a;",
        "d",
        "()Lokhttp3/a;",
        "Lokhttp3/internal/connection/e;",
        "Lokhttp3/r;",
        "Lokhttp3/internal/connection/i$b;",
        "Lokhttp3/internal/connection/i$b;",
        "routeSelection",
        "Lokhttp3/internal/connection/i;",
        "Lokhttp3/internal/connection/i;",
        "routeSelector",
        "I",
        "refusedStreamCount",
        "connectionShutdownCount",
        "i",
        "otherFailureCount",
        "j",
        "Lokhttp3/h0;",
        "nextRouteToTry",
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
.field private final a:Lokhttp3/internal/connection/g;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lokhttp3/a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Lokhttp3/internal/connection/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Lokhttp3/r;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Lokhttp3/internal/connection/i$b;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private f:Lokhttp3/internal/connection/i;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private g:I

.field private h:I

.field private i:I

.field private j:Lokhttp3/h0;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lokhttp3/internal/connection/g;Lokhttp3/a;Lokhttp3/internal/connection/e;Lokhttp3/r;)V
    .locals 1
    .param p1    # Lokhttp3/internal/connection/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lokhttp3/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lokhttp3/internal/connection/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lokhttp3/r;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "connectionPool"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "address"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "call"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "eventListener"

    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    iput-object p1, p0, Lokhttp3/internal/connection/d;->a:Lokhttp3/internal/connection/g;

    .line 26
    iput-object p2, p0, Lokhttp3/internal/connection/d;->b:Lokhttp3/a;

    .line 28
    iput-object p3, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 30
    iput-object p4, p0, Lokhttp3/internal/connection/d;->d:Lokhttp3/r;

    .line 32
    return-void
.end method

.method private final b(IIIIZ)Lokhttp3/internal/connection/f;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 3
    invoke-virtual {v0}, Lokhttp3/internal/connection/e;->g1()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_d

    .line 9
    iget-object v0, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 11
    invoke-virtual {v0}, Lokhttp3/internal/connection/e;->k()Lokhttp3/internal/connection/f;

    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v1, :cond_5

    .line 18
    monitor-enter v1

    .line 19
    :try_start_0
    invoke-virtual {v1}, Lokhttp3/internal/connection/f;->u()Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 25
    invoke-virtual {v1}, Lokhttp3/internal/connection/f;->a()Lokhttp3/h0;

    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lokhttp3/h0;->d()Lokhttp3/a;

    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Lokhttp3/a;->w()Lokhttp3/v;

    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p0, v0}, Lokhttp3/internal/connection/d;->g(Lokhttp3/v;)Z

    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_0

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move-object v0, v2

    .line 45
    goto :goto_1

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    move-object p1, v0

    .line 48
    goto :goto_2

    .line 49
    :cond_1
    :goto_0
    iget-object v0, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 51
    invoke-virtual {v0}, Lokhttp3/internal/connection/e;->v()Ljava/net/Socket;

    .line 54
    move-result-object v0

    .line 55
    :goto_1
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    monitor-exit v1

    .line 58
    iget-object v3, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 60
    invoke-virtual {v3}, Lokhttp3/internal/connection/e;->k()Lokhttp3/internal/connection/f;

    .line 63
    move-result-object v3

    .line 64
    if-eqz v3, :cond_3

    .line 66
    if-nez v0, :cond_2

    .line 68
    return-object v1

    .line 69
    :cond_2
    const-string p1, "Check failed."

    .line 71
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 73
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 76
    throw p2

    .line 77
    :cond_3
    if-eqz v0, :cond_4

    .line 79
    invoke-static {v0}, Lgc/f;->q(Ljava/net/Socket;)V

    .line 82
    :cond_4
    iget-object v0, p0, Lokhttp3/internal/connection/d;->d:Lokhttp3/r;

    .line 84
    iget-object v3, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 86
    invoke-virtual {v0, v3, v1}, Lokhttp3/r;->l(Lokhttp3/e;Lokhttp3/j;)V

    .line 89
    goto :goto_3

    .line 90
    :goto_2
    monitor-exit v1

    .line 91
    throw p1

    .line 92
    :cond_5
    :goto_3
    const/4 v0, 0x0

    .line 93
    iput v0, p0, Lokhttp3/internal/connection/d;->g:I

    .line 95
    iput v0, p0, Lokhttp3/internal/connection/d;->h:I

    .line 97
    iput v0, p0, Lokhttp3/internal/connection/d;->i:I

    .line 99
    iget-object v1, p0, Lokhttp3/internal/connection/d;->a:Lokhttp3/internal/connection/g;

    .line 101
    iget-object v3, p0, Lokhttp3/internal/connection/d;->b:Lokhttp3/a;

    .line 103
    iget-object v4, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 105
    invoke-virtual {v1, v3, v4, v2, v0}, Lokhttp3/internal/connection/g;->a(Lokhttp3/a;Lokhttp3/internal/connection/e;Ljava/util/List;Z)Z

    .line 108
    move-result v1

    .line 109
    if-eqz v1, :cond_6

    .line 111
    iget-object p1, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 113
    invoke-virtual {p1}, Lokhttp3/internal/connection/e;->k()Lokhttp3/internal/connection/f;

    .line 116
    move-result-object p1

    .line 117
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 120
    iget-object p2, p0, Lokhttp3/internal/connection/d;->d:Lokhttp3/r;

    .line 122
    iget-object p3, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 124
    invoke-virtual {p2, p3, p1}, Lokhttp3/r;->k(Lokhttp3/e;Lokhttp3/j;)V

    .line 127
    return-object p1

    .line 128
    :cond_6
    iget-object v1, p0, Lokhttp3/internal/connection/d;->j:Lokhttp3/h0;

    .line 130
    if-eqz v1, :cond_7

    .line 132
    iput-object v2, p0, Lokhttp3/internal/connection/d;->j:Lokhttp3/h0;

    .line 134
    :goto_4
    move-object v3, v2

    .line 135
    goto :goto_5

    .line 136
    :cond_7
    iget-object v1, p0, Lokhttp3/internal/connection/d;->e:Lokhttp3/internal/connection/i$b;

    .line 138
    if-eqz v1, :cond_8

    .line 140
    invoke-virtual {v1}, Lokhttp3/internal/connection/i$b;->b()Z

    .line 143
    move-result v1

    .line 144
    if-eqz v1, :cond_8

    .line 146
    iget-object v0, p0, Lokhttp3/internal/connection/d;->e:Lokhttp3/internal/connection/i$b;

    .line 148
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 151
    invoke-virtual {v0}, Lokhttp3/internal/connection/i$b;->c()Lokhttp3/h0;

    .line 154
    move-result-object v1

    .line 155
    goto :goto_4

    .line 156
    :cond_8
    iget-object v1, p0, Lokhttp3/internal/connection/d;->f:Lokhttp3/internal/connection/i;

    .line 158
    if-nez v1, :cond_9

    .line 160
    new-instance v1, Lokhttp3/internal/connection/i;

    .line 162
    iget-object v3, p0, Lokhttp3/internal/connection/d;->b:Lokhttp3/a;

    .line 164
    iget-object v4, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 166
    invoke-virtual {v4}, Lokhttp3/internal/connection/e;->j()Lokhttp3/b0;

    .line 169
    move-result-object v4

    .line 170
    invoke-virtual {v4}, Lokhttp3/b0;->W()Lokhttp3/internal/connection/h;

    .line 173
    move-result-object v4

    .line 174
    iget-object v5, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 176
    iget-object v6, p0, Lokhttp3/internal/connection/d;->d:Lokhttp3/r;

    .line 178
    invoke-direct {v1, v3, v4, v5, v6}, Lokhttp3/internal/connection/i;-><init>(Lokhttp3/a;Lokhttp3/internal/connection/h;Lokhttp3/e;Lokhttp3/r;)V

    .line 181
    iput-object v1, p0, Lokhttp3/internal/connection/d;->f:Lokhttp3/internal/connection/i;

    .line 183
    :cond_9
    invoke-virtual {v1}, Lokhttp3/internal/connection/i;->c()Lokhttp3/internal/connection/i$b;

    .line 186
    move-result-object v1

    .line 187
    iput-object v1, p0, Lokhttp3/internal/connection/d;->e:Lokhttp3/internal/connection/i$b;

    .line 189
    invoke-virtual {v1}, Lokhttp3/internal/connection/i$b;->a()Ljava/util/List;

    .line 192
    move-result-object v3

    .line 193
    iget-object v4, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 195
    invoke-virtual {v4}, Lokhttp3/internal/connection/e;->g1()Z

    .line 198
    move-result v4

    .line 199
    if-nez v4, :cond_c

    .line 201
    iget-object v4, p0, Lokhttp3/internal/connection/d;->a:Lokhttp3/internal/connection/g;

    .line 203
    iget-object v5, p0, Lokhttp3/internal/connection/d;->b:Lokhttp3/a;

    .line 205
    iget-object v6, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 207
    invoke-virtual {v4, v5, v6, v3, v0}, Lokhttp3/internal/connection/g;->a(Lokhttp3/a;Lokhttp3/internal/connection/e;Ljava/util/List;Z)Z

    .line 210
    move-result v0

    .line 211
    if-eqz v0, :cond_a

    .line 213
    iget-object p1, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 215
    invoke-virtual {p1}, Lokhttp3/internal/connection/e;->k()Lokhttp3/internal/connection/f;

    .line 218
    move-result-object p1

    .line 219
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 222
    iget-object p2, p0, Lokhttp3/internal/connection/d;->d:Lokhttp3/r;

    .line 224
    iget-object p3, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 226
    invoke-virtual {p2, p3, p1}, Lokhttp3/r;->k(Lokhttp3/e;Lokhttp3/j;)V

    .line 229
    return-object p1

    .line 230
    :cond_a
    invoke-virtual {v1}, Lokhttp3/internal/connection/i$b;->c()Lokhttp3/h0;

    .line 233
    move-result-object v1

    .line 234
    :goto_5
    new-instance v4, Lokhttp3/internal/connection/f;

    .line 236
    iget-object v0, p0, Lokhttp3/internal/connection/d;->a:Lokhttp3/internal/connection/g;

    .line 238
    invoke-direct {v4, v0, v1}, Lokhttp3/internal/connection/f;-><init>(Lokhttp3/internal/connection/g;Lokhttp3/h0;)V

    .line 241
    iget-object v0, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 243
    invoke-virtual {v0, v4}, Lokhttp3/internal/connection/e;->x(Lokhttp3/internal/connection/f;)V

    .line 246
    :try_start_1
    iget-object v10, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 248
    iget-object v11, p0, Lokhttp3/internal/connection/d;->d:Lokhttp3/r;

    .line 250
    move v5, p1

    .line 251
    move v6, p2

    .line 252
    move v7, p3

    .line 253
    move/from16 v8, p4

    .line 255
    move/from16 v9, p5

    .line 257
    invoke-virtual/range {v4 .. v11}, Lokhttp3/internal/connection/f;->j(IIIIZLokhttp3/e;Lokhttp3/r;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 260
    iget-object p1, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 262
    invoke-virtual {p1, v2}, Lokhttp3/internal/connection/e;->x(Lokhttp3/internal/connection/f;)V

    .line 265
    iget-object p1, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 267
    invoke-virtual {p1}, Lokhttp3/internal/connection/e;->j()Lokhttp3/b0;

    .line 270
    move-result-object p1

    .line 271
    invoke-virtual {p1}, Lokhttp3/b0;->W()Lokhttp3/internal/connection/h;

    .line 274
    move-result-object p1

    .line 275
    invoke-virtual {v4}, Lokhttp3/internal/connection/f;->a()Lokhttp3/h0;

    .line 278
    move-result-object p2

    .line 279
    invoke-virtual {p1, p2}, Lokhttp3/internal/connection/h;->a(Lokhttp3/h0;)V

    .line 282
    iget-object p1, p0, Lokhttp3/internal/connection/d;->a:Lokhttp3/internal/connection/g;

    .line 284
    iget-object p2, p0, Lokhttp3/internal/connection/d;->b:Lokhttp3/a;

    .line 286
    iget-object p3, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 288
    const/4 v0, 0x1

    .line 289
    invoke-virtual {p1, p2, p3, v3, v0}, Lokhttp3/internal/connection/g;->a(Lokhttp3/a;Lokhttp3/internal/connection/e;Ljava/util/List;Z)Z

    .line 292
    move-result p1

    .line 293
    if-eqz p1, :cond_b

    .line 295
    iget-object p1, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 297
    invoke-virtual {p1}, Lokhttp3/internal/connection/e;->k()Lokhttp3/internal/connection/f;

    .line 300
    move-result-object p1

    .line 301
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 304
    iput-object v1, p0, Lokhttp3/internal/connection/d;->j:Lokhttp3/h0;

    .line 306
    invoke-virtual {v4}, Lokhttp3/internal/connection/f;->c()Ljava/net/Socket;

    .line 309
    move-result-object p2

    .line 310
    invoke-static {p2}, Lgc/f;->q(Ljava/net/Socket;)V

    .line 313
    iget-object p2, p0, Lokhttp3/internal/connection/d;->d:Lokhttp3/r;

    .line 315
    iget-object p3, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 317
    invoke-virtual {p2, p3, p1}, Lokhttp3/r;->k(Lokhttp3/e;Lokhttp3/j;)V

    .line 320
    return-object p1

    .line 321
    :cond_b
    monitor-enter v4

    .line 322
    :try_start_2
    iget-object p1, p0, Lokhttp3/internal/connection/d;->a:Lokhttp3/internal/connection/g;

    .line 324
    invoke-virtual {p1, v4}, Lokhttp3/internal/connection/g;->h(Lokhttp3/internal/connection/f;)V

    .line 327
    iget-object p1, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 329
    invoke-virtual {p1, v4}, Lokhttp3/internal/connection/e;->c(Lokhttp3/internal/connection/f;)V

    .line 332
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 334
    monitor-exit v4

    .line 335
    iget-object p1, p0, Lokhttp3/internal/connection/d;->d:Lokhttp3/r;

    .line 337
    iget-object p2, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 339
    invoke-virtual {p1, p2, v4}, Lokhttp3/r;->k(Lokhttp3/e;Lokhttp3/j;)V

    .line 342
    return-object v4

    .line 343
    :catchall_1
    move-exception v0

    .line 344
    move-object p1, v0

    .line 345
    monitor-exit v4

    .line 346
    throw p1

    .line 347
    :catchall_2
    move-exception v0

    .line 348
    move-object p1, v0

    .line 349
    iget-object p2, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 351
    invoke-virtual {p2, v2}, Lokhttp3/internal/connection/e;->x(Lokhttp3/internal/connection/f;)V

    .line 354
    throw p1

    .line 355
    :cond_c
    new-instance p1, Ljava/io/IOException;

    .line 357
    const-string p2, "Canceled"

    .line 359
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 362
    throw p1

    .line 363
    :cond_d
    new-instance p1, Ljava/io/IOException;

    .line 365
    const-string p2, "Canceled"

    .line 367
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 370
    throw p1
.end method

.method private final c(IIIIZZ)Lokhttp3/internal/connection/f;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    :goto_0
    invoke-direct/range {p0 .. p5}, Lokhttp3/internal/connection/d;->b(IIIIZ)Lokhttp3/internal/connection/f;

    .line 4
    move-result-object v0

    .line 5
    move v1, p5

    .line 6
    move p5, p4

    .line 7
    move p4, p3

    .line 8
    move p3, p2

    .line 9
    move p2, p1

    .line 10
    move-object p1, p0

    .line 11
    invoke-virtual {v0, p6}, Lokhttp3/internal/connection/f;->y(Z)Z

    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 17
    return-object v0

    .line 18
    :cond_0
    invoke-virtual {v0}, Lokhttp3/internal/connection/f;->D()V

    .line 21
    iget-object v0, p1, Lokhttp3/internal/connection/d;->j:Lokhttp3/h0;

    .line 23
    if-nez v0, :cond_3

    .line 25
    iget-object v0, p1, Lokhttp3/internal/connection/d;->e:Lokhttp3/internal/connection/i$b;

    .line 27
    const/4 v2, 0x1

    .line 28
    if-eqz v0, :cond_1

    .line 30
    invoke-virtual {v0}, Lokhttp3/internal/connection/i$b;->b()Z

    .line 33
    move-result v0

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v0, v2

    .line 36
    :goto_1
    if-nez v0, :cond_3

    .line 38
    iget-object v0, p1, Lokhttp3/internal/connection/d;->f:Lokhttp3/internal/connection/i;

    .line 40
    if-eqz v0, :cond_2

    .line 42
    invoke-virtual {v0}, Lokhttp3/internal/connection/i;->a()Z

    .line 45
    move-result v2

    .line 46
    :cond_2
    if-eqz v2, :cond_4

    .line 48
    :cond_3
    move p1, p2

    .line 49
    move p2, p3

    .line 50
    move p3, p4

    .line 51
    move p4, p5

    .line 52
    move p5, v1

    .line 53
    goto :goto_0

    .line 54
    :cond_4
    new-instance p2, Ljava/io/IOException;

    .line 56
    const-string p3, "exhausted all routes"

    .line 58
    invoke-direct {p2, p3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 61
    throw p2
.end method

.method private final f()Lokhttp3/h0;
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Lokhttp3/internal/connection/d;->g:I

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-gt v0, v2, :cond_4

    .line 7
    iget v0, p0, Lokhttp3/internal/connection/d;->h:I

    .line 9
    if-gt v0, v2, :cond_4

    .line 11
    iget v0, p0, Lokhttp3/internal/connection/d;->i:I

    .line 13
    if-lez v0, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Lokhttp3/internal/connection/d;->c:Lokhttp3/internal/connection/e;

    .line 18
    invoke-virtual {v0}, Lokhttp3/internal/connection/e;->k()Lokhttp3/internal/connection/f;

    .line 21
    move-result-object v0

    .line 22
    if-nez v0, :cond_1

    .line 24
    return-object v1

    .line 25
    :cond_1
    monitor-enter v0

    .line 26
    :try_start_0
    invoke-virtual {v0}, Lokhttp3/internal/connection/f;->v()I

    .line 29
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    if-eqz v2, :cond_2

    .line 32
    monitor-exit v0

    .line 33
    return-object v1

    .line 34
    :cond_2
    :try_start_1
    invoke-virtual {v0}, Lokhttp3/internal/connection/f;->a()Lokhttp3/h0;

    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2}, Lokhttp3/h0;->d()Lokhttp3/a;

    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v2}, Lokhttp3/a;->w()Lokhttp3/v;

    .line 45
    move-result-object v2

    .line 46
    iget-object v3, p0, Lokhttp3/internal/connection/d;->b:Lokhttp3/a;

    .line 48
    invoke-virtual {v3}, Lokhttp3/a;->w()Lokhttp3/v;

    .line 51
    move-result-object v3

    .line 52
    invoke-static {v2, v3}, Lgc/f;->l(Lokhttp3/v;Lokhttp3/v;)Z

    .line 55
    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 56
    if-nez v2, :cond_3

    .line 58
    monitor-exit v0

    .line 59
    return-object v1

    .line 60
    :cond_3
    :try_start_2
    invoke-virtual {v0}, Lokhttp3/internal/connection/f;->a()Lokhttp3/h0;

    .line 63
    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 64
    monitor-exit v0

    .line 65
    return-object v1

    .line 66
    :catchall_0
    move-exception v1

    .line 67
    monitor-exit v0

    .line 68
    throw v1

    .line 69
    :cond_4
    :goto_0
    return-object v1
.end method


# virtual methods
.method public final a(Lokhttp3/b0;Lokhttp3/internal/http/g;)Lokhttp3/internal/http/d;
    .locals 8
    .param p1    # Lokhttp3/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lokhttp3/internal/http/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "client"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "chain"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    :try_start_0
    invoke-virtual {p2}, Lokhttp3/internal/http/g;->k()I

    .line 14
    move-result v2

    .line 15
    invoke-virtual {p2}, Lokhttp3/internal/http/g;->m()I

    .line 18
    move-result v3

    .line 19
    invoke-virtual {p2}, Lokhttp3/internal/http/g;->o()I

    .line 22
    move-result v4

    .line 23
    invoke-virtual {p1}, Lokhttp3/b0;->c0()I

    .line 26
    move-result v5

    .line 27
    invoke-virtual {p1}, Lokhttp3/b0;->i0()Z

    .line 30
    move-result v6

    .line 31
    invoke-virtual {p2}, Lokhttp3/internal/http/g;->n()Lokhttp3/d0;

    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Lokhttp3/d0;->m()Ljava/lang/String;

    .line 38
    move-result-object v0

    .line 39
    const-string v1, "GET"

    .line 41
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    move-result v0
    :try_end_0
    .catch Lokhttp3/internal/connection/RouteException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2

    .line 45
    xor-int/lit8 v7, v0, 0x1

    .line 47
    move-object v1, p0

    .line 48
    :try_start_1
    invoke-direct/range {v1 .. v7}, Lokhttp3/internal/connection/d;->c(IIIIZZ)Lokhttp3/internal/connection/f;

    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0, p1, p2}, Lokhttp3/internal/connection/f;->A(Lokhttp3/b0;Lokhttp3/internal/http/g;)Lokhttp3/internal/http/d;

    .line 55
    move-result-object p1
    :try_end_1
    .catch Lokhttp3/internal/connection/RouteException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 56
    return-object p1

    .line 57
    :catch_0
    move-exception v0

    .line 58
    :goto_0
    move-object p1, v0

    .line 59
    goto :goto_2

    .line 60
    :catch_1
    move-exception v0

    .line 61
    :goto_1
    move-object p1, v0

    .line 62
    goto :goto_3

    .line 63
    :catch_2
    move-exception v0

    .line 64
    move-object v1, p0

    .line 65
    goto :goto_0

    .line 66
    :catch_3
    move-exception v0

    .line 67
    move-object v1, p0

    .line 68
    goto :goto_1

    .line 69
    :goto_2
    invoke-virtual {p0, p1}, Lokhttp3/internal/connection/d;->h(Ljava/io/IOException;)V

    .line 72
    new-instance p2, Lokhttp3/internal/connection/RouteException;

    .line 74
    invoke-direct {p2, p1}, Lokhttp3/internal/connection/RouteException;-><init>(Ljava/io/IOException;)V

    .line 77
    throw p2

    .line 78
    :goto_3
    invoke-virtual {p1}, Lokhttp3/internal/connection/RouteException;->c()Ljava/io/IOException;

    .line 81
    move-result-object p2

    .line 82
    invoke-virtual {p0, p2}, Lokhttp3/internal/connection/d;->h(Ljava/io/IOException;)V

    .line 85
    throw p1
.end method

.method public final d()Lokhttp3/a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/connection/d;->b:Lokhttp3/a;

    .line 3
    return-object v0
.end method

.method public final e()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lokhttp3/internal/connection/d;->g:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget v0, p0, Lokhttp3/internal/connection/d;->h:I

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget v0, p0, Lokhttp3/internal/connection/d;->i:I

    .line 11
    if-nez v0, :cond_0

    .line 13
    const/4 v0, 0x0

    .line 14
    return v0

    .line 15
    :cond_0
    iget-object v0, p0, Lokhttp3/internal/connection/d;->j:Lokhttp3/h0;

    .line 17
    const/4 v1, 0x1

    .line 18
    if-eqz v0, :cond_1

    .line 20
    return v1

    .line 21
    :cond_1
    invoke-direct {p0}, Lokhttp3/internal/connection/d;->f()Lokhttp3/h0;

    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_2

    .line 27
    iput-object v0, p0, Lokhttp3/internal/connection/d;->j:Lokhttp3/h0;

    .line 29
    return v1

    .line 30
    :cond_2
    iget-object v0, p0, Lokhttp3/internal/connection/d;->e:Lokhttp3/internal/connection/i$b;

    .line 32
    if-eqz v0, :cond_3

    .line 34
    invoke-virtual {v0}, Lokhttp3/internal/connection/i$b;->b()Z

    .line 37
    move-result v0

    .line 38
    if-ne v0, v1, :cond_3

    .line 40
    return v1

    .line 41
    :cond_3
    iget-object v0, p0, Lokhttp3/internal/connection/d;->f:Lokhttp3/internal/connection/i;

    .line 43
    if-nez v0, :cond_4

    .line 45
    return v1

    .line 46
    :cond_4
    invoke-virtual {v0}, Lokhttp3/internal/connection/i;->a()Z

    .line 49
    move-result v0

    .line 50
    return v0
.end method

.method public final g(Lokhttp3/v;)Z
    .locals 3
    .param p1    # Lokhttp3/v;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "url"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lokhttp3/internal/connection/d;->b:Lokhttp3/a;

    .line 8
    invoke-virtual {v0}, Lokhttp3/a;->w()Lokhttp3/v;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p1}, Lokhttp3/v;->N()I

    .line 15
    move-result v1

    .line 16
    invoke-virtual {v0}, Lokhttp3/v;->N()I

    .line 19
    move-result v2

    .line 20
    if-ne v1, v2, :cond_0

    .line 22
    invoke-virtual {p1}, Lokhttp3/v;->F()Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {v0}, Lokhttp3/v;->F()Ljava/lang/String;

    .line 29
    move-result-object v0

    .line 30
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_0

    .line 36
    const/4 p1, 0x1

    .line 37
    return p1

    .line 38
    :cond_0
    const/4 p1, 0x0

    .line 39
    return p1
.end method

.method public final h(Ljava/io/IOException;)V
    .locals 2
    .param p1    # Ljava/io/IOException;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "e"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Lokhttp3/internal/connection/d;->j:Lokhttp3/h0;

    .line 9
    instance-of v0, p1, Lokhttp3/internal/http2/StreamResetException;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    move-object v0, p1

    .line 14
    check-cast v0, Lokhttp3/internal/http2/StreamResetException;

    .line 16
    iget-object v0, v0, Lokhttp3/internal/http2/StreamResetException;->a:Lokhttp3/internal/http2/a;

    .line 18
    sget-object v1, Lokhttp3/internal/http2/a;->REFUSED_STREAM:Lokhttp3/internal/http2/a;

    .line 20
    if-ne v0, v1, :cond_0

    .line 22
    iget p1, p0, Lokhttp3/internal/connection/d;->g:I

    .line 24
    add-int/lit8 p1, p1, 0x1

    .line 26
    iput p1, p0, Lokhttp3/internal/connection/d;->g:I

    .line 28
    return-void

    .line 29
    :cond_0
    instance-of p1, p1, Lokhttp3/internal/http2/ConnectionShutdownException;

    .line 31
    if-eqz p1, :cond_1

    .line 33
    iget p1, p0, Lokhttp3/internal/connection/d;->h:I

    .line 35
    add-int/lit8 p1, p1, 0x1

    .line 37
    iput p1, p0, Lokhttp3/internal/connection/d;->h:I

    .line 39
    return-void

    .line 40
    :cond_1
    iget p1, p0, Lokhttp3/internal/connection/d;->i:I

    .line 42
    add-int/lit8 p1, p1, 0x1

    .line 44
    iput p1, p0, Lokhttp3/internal/connection/d;->i:I

    .line 46
    return-void
.end method
