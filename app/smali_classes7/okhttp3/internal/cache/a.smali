.class public final Lokhttp3/internal/cache/a;
.super Ljava/lang/Object;
.source "CacheInterceptor.kt"

# interfaces
.implements Lokhttp3/w;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lokhttp3/internal/cache/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u000eB\u0011\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J!\u0010\n\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00082\u0006\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "Lokhttp3/internal/cache/a;",
        "Lokhttp3/w;",
        "Lokhttp3/c;",
        "cache",
        "<init>",
        "(Lokhttp3/c;)V",
        "Lokhttp3/internal/cache/b;",
        "cacheRequest",
        "Lokhttp3/f0;",
        "response",
        "b",
        "(Lokhttp3/internal/cache/b;Lokhttp3/f0;)Lokhttp3/f0;",
        "Lokhttp3/w$a;",
        "chain",
        "a",
        "(Lokhttp3/w$a;)Lokhttp3/f0;",
        "Lokhttp3/c;",
        "c",
        "()Lokhttp3/c;",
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


# static fields
.field public static final c:Lokhttp3/internal/cache/a$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final b:Lokhttp3/c;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lokhttp3/internal/cache/a$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lokhttp3/internal/cache/a;->c:Lokhttp3/internal/cache/a$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Lokhttp3/c;)V
    .locals 0
    .param p1    # Lokhttp3/c;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lokhttp3/internal/cache/a;->b:Lokhttp3/c;

    .line 6
    return-void
.end method

.method private final b(Lokhttp3/internal/cache/b;Lokhttp3/f0;)Lokhttp3/f0;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    return-object p2

    .line 4
    :cond_0
    invoke-interface {p1}, Lokhttp3/internal/cache/b;->a()Lokio/a1;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p2}, Lokhttp3/f0;->t()Lokhttp3/g0;

    .line 11
    move-result-object v1

    .line 12
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 15
    invoke-virtual {v1}, Lokhttp3/g0;->source()Lokio/n;

    .line 18
    move-result-object v1

    .line 19
    invoke-static {v0}, Lokio/m0;->d(Lokio/a1;)Lokio/m;

    .line 22
    move-result-object v0

    .line 23
    new-instance v2, Lokhttp3/internal/cache/a$b;

    .line 25
    invoke-direct {v2, v1, p1, v0}, Lokhttp3/internal/cache/a$b;-><init>(Lokio/n;Lokhttp3/internal/cache/b;Lokio/m;)V

    .line 28
    const-string p1, "Content-Type"

    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-virtual {p2, p1, v0}, Lokhttp3/f0;->D(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p2}, Lokhttp3/f0;->t()Lokhttp3/g0;

    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lokhttp3/g0;->g()J

    .line 42
    move-result-wide v0

    .line 43
    new-instance v3, Lokhttp3/f0$a;

    .line 45
    invoke-direct {v3, p2}, Lokhttp3/f0$a;-><init>(Lokhttp3/f0;)V

    .line 48
    new-instance p2, Lokhttp3/internal/http/h;

    .line 50
    invoke-static {v2}, Lokio/m0;->e(Lokio/c1;)Lokio/n;

    .line 53
    move-result-object v2

    .line 54
    invoke-direct {p2, p1, v0, v1, v2}, Lokhttp3/internal/http/h;-><init>(Ljava/lang/String;JLokio/n;)V

    .line 57
    invoke-virtual {v3, p2}, Lokhttp3/f0$a;->b(Lokhttp3/g0;)Lokhttp3/f0$a;

    .line 60
    invoke-virtual {v3}, Lokhttp3/f0$a;->c()Lokhttp3/f0;

    .line 63
    move-result-object p1

    .line 64
    return-object p1
.end method


# virtual methods
.method public a(Lokhttp3/w$a;)Lokhttp3/f0;
    .locals 8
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
    invoke-interface {p1}, Lokhttp3/w$a;->call()Lokhttp3/e;

    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lokhttp3/internal/cache/a;->b:Lokhttp3/c;

    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v1, :cond_0

    .line 15
    invoke-interface {p1}, Lokhttp3/w$a;->z()Lokhttp3/d0;

    .line 18
    move-result-object v3

    .line 19
    invoke-virtual {v1, v3}, Lokhttp3/c;->f(Lokhttp3/d0;)Lokhttp3/f0;

    .line 22
    move-result-object v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object v1, v2

    .line 25
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 28
    move-result-wide v3

    .line 29
    new-instance v5, Lokhttp3/internal/cache/c$b;

    .line 31
    invoke-interface {p1}, Lokhttp3/w$a;->z()Lokhttp3/d0;

    .line 34
    move-result-object v6

    .line 35
    invoke-direct {v5, v3, v4, v6, v1}, Lokhttp3/internal/cache/c$b;-><init>(JLokhttp3/d0;Lokhttp3/f0;)V

    .line 38
    invoke-virtual {v5}, Lokhttp3/internal/cache/c$b;->b()Lokhttp3/internal/cache/c;

    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v3}, Lokhttp3/internal/cache/c;->b()Lokhttp3/d0;

    .line 45
    move-result-object v4

    .line 46
    invoke-virtual {v3}, Lokhttp3/internal/cache/c;->a()Lokhttp3/f0;

    .line 49
    move-result-object v5

    .line 50
    iget-object v6, p0, Lokhttp3/internal/cache/a;->b:Lokhttp3/c;

    .line 52
    if-eqz v6, :cond_1

    .line 54
    invoke-virtual {v6, v3}, Lokhttp3/c;->C(Lokhttp3/internal/cache/c;)V

    .line 57
    :cond_1
    if-eqz v0, :cond_2

    .line 59
    move-object v2, v0

    .line 60
    check-cast v2, Lokhttp3/internal/connection/e;

    .line 62
    :cond_2
    if-eqz v2, :cond_3

    .line 64
    invoke-virtual {v2}, Lokhttp3/internal/connection/e;->m()Lokhttp3/r;

    .line 67
    move-result-object v2

    .line 68
    if-nez v2, :cond_4

    .line 70
    :cond_3
    sget-object v2, Lokhttp3/r;->b:Lokhttp3/r;

    .line 72
    :cond_4
    if-eqz v1, :cond_5

    .line 74
    if-nez v5, :cond_5

    .line 76
    invoke-virtual {v1}, Lokhttp3/f0;->t()Lokhttp3/g0;

    .line 79
    move-result-object v3

    .line 80
    if-eqz v3, :cond_5

    .line 82
    invoke-static {v3}, Lgc/f;->o(Ljava/io/Closeable;)V

    .line 85
    :cond_5
    if-nez v4, :cond_6

    .line 87
    if-nez v5, :cond_6

    .line 89
    new-instance v1, Lokhttp3/f0$a;

    .line 91
    invoke-direct {v1}, Lokhttp3/f0$a;-><init>()V

    .line 94
    invoke-interface {p1}, Lokhttp3/w$a;->z()Lokhttp3/d0;

    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {v1, p1}, Lokhttp3/f0$a;->E(Lokhttp3/d0;)Lokhttp3/f0$a;

    .line 101
    sget-object p1, Lokhttp3/c0;->HTTP_1_1:Lokhttp3/c0;

    .line 103
    invoke-virtual {v1, p1}, Lokhttp3/f0$a;->B(Lokhttp3/c0;)Lokhttp3/f0$a;

    .line 106
    const/16 p1, 0x1f8

    .line 108
    invoke-virtual {v1, p1}, Lokhttp3/f0$a;->g(I)Lokhttp3/f0$a;

    .line 111
    const-string p1, "Unsatisfiable Request (only-if-cached)"

    .line 113
    invoke-virtual {v1, p1}, Lokhttp3/f0$a;->y(Ljava/lang/String;)Lokhttp3/f0$a;

    .line 116
    sget-object p1, Lgc/f;->c:Lokhttp3/g0;

    .line 118
    invoke-virtual {v1, p1}, Lokhttp3/f0$a;->b(Lokhttp3/g0;)Lokhttp3/f0$a;

    .line 121
    const-wide/16 v3, -0x1

    .line 123
    invoke-virtual {v1, v3, v4}, Lokhttp3/f0$a;->F(J)Lokhttp3/f0$a;

    .line 126
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 129
    move-result-wide v3

    .line 130
    invoke-virtual {v1, v3, v4}, Lokhttp3/f0$a;->C(J)Lokhttp3/f0$a;

    .line 133
    invoke-virtual {v1}, Lokhttp3/f0$a;->c()Lokhttp3/f0;

    .line 136
    move-result-object p1

    .line 137
    invoke-virtual {v2, v0, p1}, Lokhttp3/r;->A(Lokhttp3/e;Lokhttp3/f0;)V

    .line 140
    return-object p1

    .line 141
    :cond_6
    if-nez v4, :cond_7

    .line 143
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 146
    new-instance p1, Lokhttp3/f0$a;

    .line 148
    invoke-direct {p1, v5}, Lokhttp3/f0$a;-><init>(Lokhttp3/f0;)V

    .line 151
    sget-object v1, Lokhttp3/internal/cache/a;->c:Lokhttp3/internal/cache/a$a;

    .line 153
    invoke-static {v1, v5}, Lokhttp3/internal/cache/a$a;->b(Lokhttp3/internal/cache/a$a;Lokhttp3/f0;)Lokhttp3/f0;

    .line 156
    move-result-object v1

    .line 157
    invoke-virtual {p1, v1}, Lokhttp3/f0$a;->d(Lokhttp3/f0;)Lokhttp3/f0$a;

    .line 160
    invoke-virtual {p1}, Lokhttp3/f0$a;->c()Lokhttp3/f0;

    .line 163
    move-result-object p1

    .line 164
    invoke-virtual {v2, v0, p1}, Lokhttp3/r;->b(Lokhttp3/e;Lokhttp3/f0;)V

    .line 167
    return-object p1

    .line 168
    :cond_7
    if-eqz v5, :cond_8

    .line 170
    invoke-virtual {v2, v0, v5}, Lokhttp3/r;->a(Lokhttp3/e;Lokhttp3/f0;)V

    .line 173
    goto :goto_1

    .line 174
    :cond_8
    iget-object v3, p0, Lokhttp3/internal/cache/a;->b:Lokhttp3/c;

    .line 176
    if-eqz v3, :cond_9

    .line 178
    invoke-virtual {v2, v0}, Lokhttp3/r;->c(Lokhttp3/e;)V

    .line 181
    :cond_9
    :goto_1
    :try_start_0
    invoke-interface {p1, v4}, Lokhttp3/w$a;->c(Lokhttp3/d0;)Lokhttp3/f0;

    .line 184
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 185
    if-eqz v5, :cond_b

    .line 187
    invoke-virtual {p1}, Lokhttp3/f0;->y()I

    .line 190
    move-result v1

    .line 191
    const/16 v3, 0x130

    .line 193
    if-ne v1, v3, :cond_a

    .line 195
    new-instance v1, Lokhttp3/f0$a;

    .line 197
    invoke-direct {v1, v5}, Lokhttp3/f0$a;-><init>(Lokhttp3/f0;)V

    .line 200
    sget-object v3, Lokhttp3/internal/cache/a;->c:Lokhttp3/internal/cache/a$a;

    .line 202
    invoke-virtual {v5}, Lokhttp3/f0;->L()Lokhttp3/u;

    .line 205
    move-result-object v4

    .line 206
    invoke-virtual {p1}, Lokhttp3/f0;->L()Lokhttp3/u;

    .line 209
    move-result-object v6

    .line 210
    invoke-static {v3, v4, v6}, Lokhttp3/internal/cache/a$a;->a(Lokhttp3/internal/cache/a$a;Lokhttp3/u;Lokhttp3/u;)Lokhttp3/u;

    .line 213
    move-result-object v4

    .line 214
    invoke-virtual {v1, v4}, Lokhttp3/f0$a;->w(Lokhttp3/u;)Lokhttp3/f0$a;

    .line 217
    invoke-virtual {p1}, Lokhttp3/f0;->b0()J

    .line 220
    move-result-wide v6

    .line 221
    invoke-virtual {v1, v6, v7}, Lokhttp3/f0$a;->F(J)Lokhttp3/f0$a;

    .line 224
    invoke-virtual {p1}, Lokhttp3/f0;->Z()J

    .line 227
    move-result-wide v6

    .line 228
    invoke-virtual {v1, v6, v7}, Lokhttp3/f0$a;->C(J)Lokhttp3/f0$a;

    .line 231
    invoke-static {v3, v5}, Lokhttp3/internal/cache/a$a;->b(Lokhttp3/internal/cache/a$a;Lokhttp3/f0;)Lokhttp3/f0;

    .line 234
    move-result-object v4

    .line 235
    invoke-virtual {v1, v4}, Lokhttp3/f0$a;->d(Lokhttp3/f0;)Lokhttp3/f0$a;

    .line 238
    invoke-static {v3, p1}, Lokhttp3/internal/cache/a$a;->b(Lokhttp3/internal/cache/a$a;Lokhttp3/f0;)Lokhttp3/f0;

    .line 241
    move-result-object v3

    .line 242
    invoke-virtual {v1, v3}, Lokhttp3/f0$a;->z(Lokhttp3/f0;)Lokhttp3/f0$a;

    .line 245
    invoke-virtual {v1}, Lokhttp3/f0$a;->c()Lokhttp3/f0;

    .line 248
    move-result-object v1

    .line 249
    invoke-virtual {p1}, Lokhttp3/f0;->t()Lokhttp3/g0;

    .line 252
    move-result-object p1

    .line 253
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 256
    invoke-virtual {p1}, Lokhttp3/g0;->close()V

    .line 259
    iget-object p1, p0, Lokhttp3/internal/cache/a;->b:Lokhttp3/c;

    .line 261
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 264
    invoke-virtual {p1}, Lokhttp3/c;->A()V

    .line 267
    iget-object p1, p0, Lokhttp3/internal/cache/a;->b:Lokhttp3/c;

    .line 269
    invoke-virtual {p1, v5, v1}, Lokhttp3/c;->D(Lokhttp3/f0;Lokhttp3/f0;)V

    .line 272
    invoke-virtual {v2, v0, v1}, Lokhttp3/r;->b(Lokhttp3/e;Lokhttp3/f0;)V

    .line 275
    return-object v1

    .line 276
    :cond_a
    invoke-virtual {v5}, Lokhttp3/f0;->t()Lokhttp3/g0;

    .line 279
    move-result-object v1

    .line 280
    if-eqz v1, :cond_b

    .line 282
    invoke-static {v1}, Lgc/f;->o(Ljava/io/Closeable;)V

    .line 285
    :cond_b
    new-instance v1, Lokhttp3/f0$a;

    .line 287
    invoke-direct {v1, p1}, Lokhttp3/f0$a;-><init>(Lokhttp3/f0;)V

    .line 290
    sget-object v3, Lokhttp3/internal/cache/a;->c:Lokhttp3/internal/cache/a$a;

    .line 292
    invoke-static {v3, v5}, Lokhttp3/internal/cache/a$a;->b(Lokhttp3/internal/cache/a$a;Lokhttp3/f0;)Lokhttp3/f0;

    .line 295
    move-result-object v6

    .line 296
    invoke-virtual {v1, v6}, Lokhttp3/f0$a;->d(Lokhttp3/f0;)Lokhttp3/f0$a;

    .line 299
    invoke-static {v3, p1}, Lokhttp3/internal/cache/a$a;->b(Lokhttp3/internal/cache/a$a;Lokhttp3/f0;)Lokhttp3/f0;

    .line 302
    move-result-object p1

    .line 303
    invoke-virtual {v1, p1}, Lokhttp3/f0$a;->z(Lokhttp3/f0;)Lokhttp3/f0$a;

    .line 306
    invoke-virtual {v1}, Lokhttp3/f0$a;->c()Lokhttp3/f0;

    .line 309
    move-result-object p1

    .line 310
    iget-object v1, p0, Lokhttp3/internal/cache/a;->b:Lokhttp3/c;

    .line 312
    if-eqz v1, :cond_e

    .line 314
    invoke-static {p1}, Lokhttp3/internal/http/e;->c(Lokhttp3/f0;)Z

    .line 317
    move-result v1

    .line 318
    if-eqz v1, :cond_d

    .line 320
    sget-object v1, Lokhttp3/internal/cache/c;->c:Lokhttp3/internal/cache/c$a;

    .line 322
    invoke-virtual {v1, p1, v4}, Lokhttp3/internal/cache/c$a;->a(Lokhttp3/f0;Lokhttp3/d0;)Z

    .line 325
    move-result v1

    .line 326
    if-eqz v1, :cond_d

    .line 328
    iget-object v1, p0, Lokhttp3/internal/cache/a;->b:Lokhttp3/c;

    .line 330
    invoke-virtual {v1, p1}, Lokhttp3/c;->u(Lokhttp3/f0;)Lokhttp3/internal/cache/b;

    .line 333
    move-result-object v1

    .line 334
    invoke-direct {p0, v1, p1}, Lokhttp3/internal/cache/a;->b(Lokhttp3/internal/cache/b;Lokhttp3/f0;)Lokhttp3/f0;

    .line 337
    move-result-object p1

    .line 338
    if-eqz v5, :cond_c

    .line 340
    invoke-virtual {v2, v0}, Lokhttp3/r;->c(Lokhttp3/e;)V

    .line 343
    :cond_c
    return-object p1

    .line 344
    :cond_d
    sget-object v0, Lokhttp3/internal/http/f;->a:Lokhttp3/internal/http/f;

    .line 346
    invoke-virtual {v4}, Lokhttp3/d0;->m()Ljava/lang/String;

    .line 349
    move-result-object v1

    .line 350
    invoke-virtual {v0, v1}, Lokhttp3/internal/http/f;->a(Ljava/lang/String;)Z

    .line 353
    move-result v0

    .line 354
    if-eqz v0, :cond_e

    .line 356
    :try_start_1
    iget-object v0, p0, Lokhttp3/internal/cache/a;->b:Lokhttp3/c;

    .line 358
    invoke-virtual {v0, v4}, Lokhttp3/c;->v(Lokhttp3/d0;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 361
    :catch_0
    :cond_e
    return-object p1

    .line 362
    :catchall_0
    move-exception p1

    .line 363
    if-eqz v1, :cond_f

    .line 365
    invoke-virtual {v1}, Lokhttp3/f0;->t()Lokhttp3/g0;

    .line 368
    move-result-object v0

    .line 369
    if-eqz v0, :cond_f

    .line 371
    invoke-static {v0}, Lgc/f;->o(Ljava/io/Closeable;)V

    .line 374
    :cond_f
    throw p1
.end method

.method public final c()Lokhttp3/c;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/cache/a;->b:Lokhttp3/c;

    .line 3
    return-object v0
.end method
