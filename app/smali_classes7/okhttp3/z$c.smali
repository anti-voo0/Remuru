.class final Lokhttp3/z$c;
.super Ljava/lang/Object;
.source "MultipartReader.kt"

# interfaces
.implements Lokio/c1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lokhttp3/z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMultipartReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultipartReader.kt\nokhttp3/MultipartReader$PartSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Timeout.kt\nokio/Timeout\n*L\n1#1,210:1\n1#2:211\n268#3,26:212\n*S KotlinDebug\n*F\n+ 1 MultipartReader.kt\nokhttp3/MultipartReader$PartSource\n*L\n159#1:212,26\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0013"
    }
    d2 = {
        "Lokhttp3/z$c;",
        "Lokio/c1;",
        "<init>",
        "(Lokhttp3/z;)V",
        "",
        "close",
        "()V",
        "Lokio/l;",
        "sink",
        "",
        "byteCount",
        "D4",
        "(Lokio/l;J)J",
        "Lokio/f1;",
        "I",
        "()Lokio/f1;",
        "a",
        "Lokio/f1;",
        "timeout",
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
        "SMAP\nMultipartReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultipartReader.kt\nokhttp3/MultipartReader$PartSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Timeout.kt\nokio/Timeout\n*L\n1#1,210:1\n1#2:211\n268#3,26:212\n*S KotlinDebug\n*F\n+ 1 MultipartReader.kt\nokhttp3/MultipartReader$PartSource\n*L\n159#1:212,26\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Lokio/f1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field final synthetic b:Lokhttp3/z;


# direct methods
.method public constructor <init>(Lokhttp3/z;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lokhttp3/z$c;->b:Lokhttp3/z;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance p1, Lokio/f1;

    .line 8
    invoke-direct {p1}, Lokio/f1;-><init>()V

    .line 11
    iput-object p1, p0, Lokhttp3/z$c;->a:Lokio/f1;

    .line 13
    return-void
.end method


# virtual methods
.method public D4(Lokio/l;J)J
    .locals 18
    .param p1    # Lokio/l;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p1

    .line 5
    move-wide/from16 v2, p2

    .line 7
    const-string v4, "sink"

    .line 9
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    const-wide/16 v4, 0x0

    .line 14
    cmp-long v6, v2, v4

    .line 16
    if-ltz v6, :cond_a

    .line 18
    iget-object v6, v1, Lokhttp3/z$c;->b:Lokhttp3/z;

    .line 20
    invoke-static {v6}, Lokhttp3/z;->c(Lokhttp3/z;)Lokhttp3/z$c;

    .line 23
    move-result-object v6

    .line 24
    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    move-result v6

    .line 28
    if-eqz v6, :cond_9

    .line 30
    iget-object v6, v1, Lokhttp3/z$c;->b:Lokhttp3/z;

    .line 32
    invoke-static {v6}, Lokhttp3/z;->d(Lokhttp3/z;)Lokio/n;

    .line 35
    move-result-object v6

    .line 36
    invoke-interface {v6}, Lokio/c1;->I()Lokio/f1;

    .line 39
    move-result-object v6

    .line 40
    iget-object v7, v1, Lokhttp3/z$c;->a:Lokio/f1;

    .line 42
    iget-object v8, v1, Lokhttp3/z$c;->b:Lokhttp3/z;

    .line 44
    invoke-virtual {v6}, Lokio/f1;->l()J

    .line 47
    move-result-wide v9

    .line 48
    sget-object v11, Lokio/f1;->e:Lokio/f1$b;

    .line 50
    invoke-virtual {v7}, Lokio/f1;->l()J

    .line 53
    move-result-wide v12

    .line 54
    invoke-virtual {v6}, Lokio/f1;->l()J

    .line 57
    move-result-wide v14

    .line 58
    invoke-virtual {v11, v12, v13, v14, v15}, Lokio/f1$b;->a(JJ)J

    .line 61
    move-result-wide v11

    .line 62
    sget-object v13, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 64
    invoke-virtual {v6, v11, v12, v13}, Lokio/f1;->k(JLjava/util/concurrent/TimeUnit;)Lokio/f1;

    .line 67
    invoke-virtual {v6}, Lokio/f1;->h()Z

    .line 70
    move-result v11

    .line 71
    if-eqz v11, :cond_4

    .line 73
    invoke-virtual {v6}, Lokio/f1;->f()J

    .line 76
    move-result-wide v11

    .line 77
    invoke-virtual {v7}, Lokio/f1;->h()Z

    .line 80
    move-result v16

    .line 81
    if-eqz v16, :cond_0

    .line 83
    move-wide/from16 v16, v4

    .line 85
    invoke-virtual {v6}, Lokio/f1;->f()J

    .line 88
    move-result-wide v4

    .line 89
    invoke-virtual {v7}, Lokio/f1;->f()J

    .line 92
    move-result-wide v14

    .line 93
    invoke-static {v4, v5, v14, v15}, Ljava/lang/Math;->min(JJ)J

    .line 96
    move-result-wide v4

    .line 97
    invoke-virtual {v6, v4, v5}, Lokio/f1;->g(J)Lokio/f1;

    .line 100
    goto :goto_0

    .line 101
    :cond_0
    move-wide/from16 v16, v4

    .line 103
    :goto_0
    :try_start_0
    invoke-static {v8, v2, v3}, Lokhttp3/z;->a(Lokhttp3/z;J)J

    .line 106
    move-result-wide v2

    .line 107
    cmp-long v4, v2, v16

    .line 109
    if-nez v4, :cond_1

    .line 111
    const-wide/16 v14, -0x1

    .line 113
    goto :goto_1

    .line 114
    :cond_1
    invoke-static {v8}, Lokhttp3/z;->d(Lokhttp3/z;)Lokio/n;

    .line 117
    move-result-object v4

    .line 118
    invoke-interface {v4, v0, v2, v3}, Lokio/c1;->D4(Lokio/l;J)J

    .line 121
    move-result-wide v14
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 122
    :goto_1
    invoke-virtual {v6, v9, v10, v13}, Lokio/f1;->k(JLjava/util/concurrent/TimeUnit;)Lokio/f1;

    .line 125
    invoke-virtual {v7}, Lokio/f1;->h()Z

    .line 128
    move-result v0

    .line 129
    if-eqz v0, :cond_2

    .line 131
    invoke-virtual {v6, v11, v12}, Lokio/f1;->g(J)Lokio/f1;

    .line 134
    :cond_2
    return-wide v14

    .line 135
    :catchall_0
    move-exception v0

    .line 136
    sget-object v2, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 138
    invoke-virtual {v6, v9, v10, v2}, Lokio/f1;->k(JLjava/util/concurrent/TimeUnit;)Lokio/f1;

    .line 141
    invoke-virtual {v7}, Lokio/f1;->h()Z

    .line 144
    move-result v2

    .line 145
    if-eqz v2, :cond_3

    .line 147
    invoke-virtual {v6, v11, v12}, Lokio/f1;->g(J)Lokio/f1;

    .line 150
    :cond_3
    throw v0

    .line 151
    :cond_4
    move-wide/from16 v16, v4

    .line 153
    invoke-virtual {v7}, Lokio/f1;->h()Z

    .line 156
    move-result v4

    .line 157
    if-eqz v4, :cond_5

    .line 159
    invoke-virtual {v7}, Lokio/f1;->f()J

    .line 162
    move-result-wide v4

    .line 163
    invoke-virtual {v6, v4, v5}, Lokio/f1;->g(J)Lokio/f1;

    .line 166
    :cond_5
    :try_start_1
    invoke-static {v8, v2, v3}, Lokhttp3/z;->a(Lokhttp3/z;J)J

    .line 169
    move-result-wide v2

    .line 170
    cmp-long v4, v2, v16

    .line 172
    if-nez v4, :cond_6

    .line 174
    const-wide/16 v14, -0x1

    .line 176
    goto :goto_2

    .line 177
    :cond_6
    invoke-static {v8}, Lokhttp3/z;->d(Lokhttp3/z;)Lokio/n;

    .line 180
    move-result-object v4

    .line 181
    invoke-interface {v4, v0, v2, v3}, Lokio/c1;->D4(Lokio/l;J)J

    .line 184
    move-result-wide v14
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 185
    :goto_2
    invoke-virtual {v6, v9, v10, v13}, Lokio/f1;->k(JLjava/util/concurrent/TimeUnit;)Lokio/f1;

    .line 188
    invoke-virtual {v7}, Lokio/f1;->h()Z

    .line 191
    move-result v0

    .line 192
    if-eqz v0, :cond_7

    .line 194
    invoke-virtual {v6}, Lokio/f1;->c()Lokio/f1;

    .line 197
    :cond_7
    return-wide v14

    .line 198
    :catchall_1
    move-exception v0

    .line 199
    sget-object v2, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 201
    invoke-virtual {v6, v9, v10, v2}, Lokio/f1;->k(JLjava/util/concurrent/TimeUnit;)Lokio/f1;

    .line 204
    invoke-virtual {v7}, Lokio/f1;->h()Z

    .line 207
    move-result v2

    .line 208
    if-eqz v2, :cond_8

    .line 210
    invoke-virtual {v6}, Lokio/f1;->c()Lokio/f1;

    .line 213
    :cond_8
    throw v0

    .line 214
    :cond_9
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 216
    const-string v2, "closed"

    .line 218
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 221
    throw v0

    .line 222
    :cond_a
    const-string v0, "byteCount < 0: "

    .line 224
    invoke-static {v0, v2, v3}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 227
    move-result-object v0

    .line 228
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 230
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 233
    move-result-object v0

    .line 234
    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 237
    throw v2
.end method

.method public I()Lokio/f1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/z$c;->a:Lokio/f1;

    .line 3
    return-object v0
.end method

.method public close()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/z$c;->b:Lokhttp3/z;

    .line 3
    invoke-static {v0}, Lokhttp3/z;->c(Lokhttp3/z;)Lokhttp3/z$c;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0, p0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Lokhttp3/z$c;->b:Lokhttp3/z;

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static {v0, v1}, Lokhttp3/z;->e(Lokhttp3/z;Lokhttp3/z$c;)V

    .line 19
    :cond_0
    return-void
.end method
