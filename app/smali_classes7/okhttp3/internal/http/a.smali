.class public final Lokhttp3/internal/http/a;
.super Ljava/lang/Object;
.source "BridgeInterceptor.kt"

# interfaces
.implements Lokhttp3/w;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBridgeInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BridgeInterceptor.kt\nokhttp3/internal/http/BridgeInterceptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,117:1\n1864#2,3:118\n*S KotlinDebug\n*F\n+ 1 BridgeInterceptor.kt\nokhttp3/internal/http/BridgeInterceptor\n*L\n111#1:118,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Lokhttp3/internal/http/a;",
        "Lokhttp3/w;",
        "Lokhttp3/n;",
        "cookieJar",
        "<init>",
        "(Lokhttp3/n;)V",
        "",
        "Lokhttp3/m;",
        "cookies",
        "",
        "b",
        "(Ljava/util/List;)Ljava/lang/String;",
        "Lokhttp3/w$a;",
        "chain",
        "Lokhttp3/f0;",
        "a",
        "(Lokhttp3/w$a;)Lokhttp3/f0;",
        "Lokhttp3/n;",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nBridgeInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BridgeInterceptor.kt\nokhttp3/internal/http/BridgeInterceptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,117:1\n1864#2,3:118\n*S KotlinDebug\n*F\n+ 1 BridgeInterceptor.kt\nokhttp3/internal/http/BridgeInterceptor\n*L\n111#1:118,3\n*E\n"
    }
.end annotation


# instance fields
.field private final b:Lokhttp3/n;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lokhttp3/n;)V
    .locals 1
    .param p1    # Lokhttp3/n;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "cookieJar"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Lokhttp3/internal/http/a;->b:Lokhttp3/n;

    .line 11
    return-void
.end method

.method private final b(Ljava/util/List;)Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lokhttp3/m;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    check-cast p1, Ljava/lang/Iterable;

    .line 8
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 11
    move-result-object p1

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_2

    .line 19
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    move-result-object v2

    .line 23
    add-int/lit8 v3, v1, 0x1

    .line 25
    if-ltz v1, :cond_1

    .line 27
    check-cast v2, Lokhttp3/m;

    .line 29
    if-lez v1, :cond_0

    .line 31
    const-string v1, "; "

    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    :cond_0
    invoke-virtual {v2}, Lokhttp3/m;->s()Ljava/lang/String;

    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    const/16 v1, 0x3d

    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {v2}, Lokhttp3/m;->z()Ljava/lang/String;

    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    move v1, v3

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-static {}, Lkotlin/collections/CollectionsKt;->b0()V

    .line 60
    const/4 p1, 0x0

    .line 61
    throw p1

    .line 62
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    move-result-object p1

    .line 66
    const-string v0, "StringBuilder().apply(builderAction).toString()"

    .line 68
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    return-object p1
.end method


# virtual methods
.method public a(Lokhttp3/w$a;)Lokhttp3/f0;
    .locals 12
    .param p1    # Lokhttp3/w$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "chain"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-interface {p1}, Lokhttp3/w$a;->z()Lokhttp3/d0;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    new-instance v1, Lokhttp3/d0$a;

    .line 15
    invoke-direct {v1, v0}, Lokhttp3/d0$a;-><init>(Lokhttp3/d0;)V

    .line 18
    invoke-virtual {v0}, Lokhttp3/d0;->f()Lokhttp3/e0;

    .line 21
    move-result-object v2

    .line 22
    const-wide/16 v3, -0x1

    .line 24
    const-string v5, "Content-Type"

    .line 26
    const-string v6, "Content-Length"

    .line 28
    if-eqz v2, :cond_2

    .line 30
    invoke-virtual {v2}, Lokhttp3/e0;->b()Lokhttp3/x;

    .line 33
    move-result-object v7

    .line 34
    if-eqz v7, :cond_0

    .line 36
    invoke-virtual {v7}, Lokhttp3/x;->toString()Ljava/lang/String;

    .line 39
    move-result-object v7

    .line 40
    invoke-virtual {v1, v5, v7}, Lokhttp3/d0$a;->n(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    .line 43
    :cond_0
    invoke-virtual {v2}, Lokhttp3/e0;->a()J

    .line 46
    move-result-wide v7

    .line 47
    cmp-long v2, v7, v3

    .line 49
    const-string v9, "Transfer-Encoding"

    .line 51
    if-eqz v2, :cond_1

    .line 53
    invoke-static {v7, v8}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v1, v6, v2}, Lokhttp3/d0$a;->n(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    .line 60
    invoke-virtual {v1, v9}, Lokhttp3/d0$a;->t(Ljava/lang/String;)Lokhttp3/d0$a;

    .line 63
    goto :goto_0

    .line 64
    :cond_1
    const-string v2, "chunked"

    .line 66
    invoke-virtual {v1, v9, v2}, Lokhttp3/d0$a;->n(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    .line 69
    invoke-virtual {v1, v6}, Lokhttp3/d0$a;->t(Ljava/lang/String;)Lokhttp3/d0$a;

    .line 72
    :cond_2
    :goto_0
    const-string v2, "Host"

    .line 74
    invoke-virtual {v0, v2}, Lokhttp3/d0;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 77
    move-result-object v7

    .line 78
    const/4 v8, 0x0

    .line 79
    const/4 v9, 0x1

    .line 80
    const/4 v10, 0x0

    .line 81
    if-nez v7, :cond_3

    .line 83
    invoke-virtual {v0}, Lokhttp3/d0;->q()Lokhttp3/v;

    .line 86
    move-result-object v7

    .line 87
    invoke-static {v7, v8, v9, v10}, Lgc/f;->g0(Lokhttp3/v;ZILjava/lang/Object;)Ljava/lang/String;

    .line 90
    move-result-object v7

    .line 91
    invoke-virtual {v1, v2, v7}, Lokhttp3/d0$a;->n(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    .line 94
    :cond_3
    const-string v2, "Connection"

    .line 96
    invoke-virtual {v0, v2}, Lokhttp3/d0;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 99
    move-result-object v7

    .line 100
    if-nez v7, :cond_4

    .line 102
    const-string v7, "Keep-Alive"

    .line 104
    invoke-virtual {v1, v2, v7}, Lokhttp3/d0$a;->n(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    .line 107
    :cond_4
    const-string v2, "Accept-Encoding"

    .line 109
    invoke-virtual {v0, v2}, Lokhttp3/d0;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 112
    move-result-object v7

    .line 113
    const-string v11, "gzip"

    .line 115
    if-nez v7, :cond_5

    .line 117
    const-string v7, "Range"

    .line 119
    invoke-virtual {v0, v7}, Lokhttp3/d0;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 122
    move-result-object v7

    .line 123
    if-nez v7, :cond_5

    .line 125
    invoke-virtual {v1, v2, v11}, Lokhttp3/d0$a;->n(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    .line 128
    move v8, v9

    .line 129
    :cond_5
    iget-object v2, p0, Lokhttp3/internal/http/a;->b:Lokhttp3/n;

    .line 131
    invoke-virtual {v0}, Lokhttp3/d0;->q()Lokhttp3/v;

    .line 134
    move-result-object v7

    .line 135
    invoke-interface {v2, v7}, Lokhttp3/n;->a(Lokhttp3/v;)Ljava/util/List;

    .line 138
    move-result-object v2

    .line 139
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 142
    const-string v2, "User-Agent"

    .line 144
    invoke-virtual {v0, v2}, Lokhttp3/d0;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 147
    move-result-object v7

    .line 148
    if-nez v7, :cond_6

    .line 150
    const-string v7, "okhttp/4.12.0"

    .line 152
    invoke-virtual {v1, v2, v7}, Lokhttp3/d0$a;->n(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    .line 155
    :cond_6
    invoke-virtual {v1}, Lokhttp3/d0$a;->b()Lokhttp3/d0;

    .line 158
    move-result-object v1

    .line 159
    invoke-interface {p1, v1}, Lokhttp3/w$a;->c(Lokhttp3/d0;)Lokhttp3/f0;

    .line 162
    move-result-object p1

    .line 163
    iget-object v1, p0, Lokhttp3/internal/http/a;->b:Lokhttp3/n;

    .line 165
    invoke-virtual {v0}, Lokhttp3/d0;->q()Lokhttp3/v;

    .line 168
    move-result-object v2

    .line 169
    invoke-virtual {p1}, Lokhttp3/f0;->L()Lokhttp3/u;

    .line 172
    move-result-object v7

    .line 173
    invoke-static {v1, v2, v7}, Lokhttp3/internal/http/e;->g(Lokhttp3/n;Lokhttp3/v;Lokhttp3/u;)V

    .line 176
    new-instance v1, Lokhttp3/f0$a;

    .line 178
    invoke-direct {v1, p1}, Lokhttp3/f0$a;-><init>(Lokhttp3/f0;)V

    .line 181
    invoke-virtual {v1, v0}, Lokhttp3/f0$a;->E(Lokhttp3/d0;)Lokhttp3/f0$a;

    .line 184
    if-eqz v8, :cond_7

    .line 186
    const-string v0, "Content-Encoding"

    .line 188
    invoke-virtual {p1, v0, v10}, Lokhttp3/f0;->D(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 191
    move-result-object v2

    .line 192
    invoke-static {v11, v2, v9}, Lkotlin/text/StringsKt;->c2(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 195
    move-result v2

    .line 196
    if-eqz v2, :cond_7

    .line 198
    invoke-static {p1}, Lokhttp3/internal/http/e;->c(Lokhttp3/f0;)Z

    .line 201
    move-result v2

    .line 202
    if-eqz v2, :cond_7

    .line 204
    invoke-virtual {p1}, Lokhttp3/f0;->t()Lokhttp3/g0;

    .line 207
    move-result-object v2

    .line 208
    if-eqz v2, :cond_7

    .line 210
    new-instance v7, Lokio/b0;

    .line 212
    invoke-virtual {v2}, Lokhttp3/g0;->source()Lokio/n;

    .line 215
    move-result-object v2

    .line 216
    invoke-direct {v7, v2}, Lokio/b0;-><init>(Lokio/c1;)V

    .line 219
    invoke-virtual {p1}, Lokhttp3/f0;->L()Lokhttp3/u;

    .line 222
    move-result-object v2

    .line 223
    invoke-virtual {v2}, Lokhttp3/u;->m()Lokhttp3/u$a;

    .line 226
    move-result-object v2

    .line 227
    invoke-virtual {v2, v0}, Lokhttp3/u$a;->l(Ljava/lang/String;)Lokhttp3/u$a;

    .line 230
    invoke-virtual {v2, v6}, Lokhttp3/u$a;->l(Ljava/lang/String;)Lokhttp3/u$a;

    .line 233
    invoke-virtual {v2}, Lokhttp3/u$a;->i()Lokhttp3/u;

    .line 236
    move-result-object v0

    .line 237
    invoke-virtual {v1, v0}, Lokhttp3/f0$a;->w(Lokhttp3/u;)Lokhttp3/f0$a;

    .line 240
    invoke-virtual {p1, v5, v10}, Lokhttp3/f0;->D(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 243
    move-result-object p1

    .line 244
    new-instance v0, Lokhttp3/internal/http/h;

    .line 246
    invoke-static {v7}, Lokio/m0;->e(Lokio/c1;)Lokio/n;

    .line 249
    move-result-object v2

    .line 250
    invoke-direct {v0, p1, v3, v4, v2}, Lokhttp3/internal/http/h;-><init>(Ljava/lang/String;JLokio/n;)V

    .line 253
    invoke-virtual {v1, v0}, Lokhttp3/f0$a;->b(Lokhttp3/g0;)Lokhttp3/f0$a;

    .line 256
    :cond_7
    invoke-virtual {v1}, Lokhttp3/f0$a;->c()Lokhttp3/f0;

    .line 259
    move-result-object p1

    .line 260
    return-object p1
.end method
