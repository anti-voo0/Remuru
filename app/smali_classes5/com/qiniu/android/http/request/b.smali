.class Lcom/qiniu/android/http/request/b;
.super Ljava/lang/Object;
.source "HttpSingleRequest.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/qiniu/android/http/request/b$d;
    }
.end annotation


# instance fields
.field private a:I

.field private final b:Lcom/qiniu/android/storage/c;

.field private final c:Lcom/qiniu/android/storage/a0;

.field private final d:Lcom/qiniu/android/storage/t;

.field private final e:Lcom/qiniu/android/http/request/h;

.field private final f:Lcom/qiniu/android/http/request/i;

.field private g:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/qiniu/android/http/metrics/c;",
            ">;"
        }
    .end annotation
.end field

.field private h:Lcom/qiniu/android/http/request/c;


# direct methods
.method constructor <init>(Lcom/qiniu/android/storage/c;Lcom/qiniu/android/storage/a0;Lcom/qiniu/android/storage/t;Lcom/qiniu/android/http/request/h;Lcom/qiniu/android/http/request/i;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/qiniu/android/http/request/b;->b:Lcom/qiniu/android/storage/c;

    .line 6
    iput-object p2, p0, Lcom/qiniu/android/http/request/b;->c:Lcom/qiniu/android/storage/a0;

    .line 8
    iput-object p3, p0, Lcom/qiniu/android/http/request/b;->d:Lcom/qiniu/android/storage/t;

    .line 10
    iput-object p4, p0, Lcom/qiniu/android/http/request/b;->e:Lcom/qiniu/android/http/request/h;

    .line 12
    iput-object p5, p0, Lcom/qiniu/android/http/request/b;->f:Lcom/qiniu/android/http/request/i;

    .line 14
    const/4 p1, 0x0

    .line 15
    iput p1, p0, Lcom/qiniu/android/http/request/b;->a:I

    .line 17
    return-void
.end method

.method static bridge synthetic a(Lcom/qiniu/android/http/request/b;)Lcom/qiniu/android/http/request/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/qiniu/android/http/request/b;->h:Lcom/qiniu/android/http/request/c;

    .line 3
    return-object p0
.end method

.method static bridge synthetic b(Lcom/qiniu/android/http/request/b;)Lcom/qiniu/android/storage/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/qiniu/android/http/request/b;->b:Lcom/qiniu/android/storage/c;

    .line 3
    return-object p0
.end method

.method static bridge synthetic c(Lcom/qiniu/android/http/request/b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/qiniu/android/http/request/b;->a:I

    .line 3
    return p0
.end method

.method static bridge synthetic d(Lcom/qiniu/android/http/request/b;)Lcom/qiniu/android/http/request/h;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/qiniu/android/http/request/b;->e:Lcom/qiniu/android/http/request/h;

    .line 3
    return-object p0
.end method

.method static bridge synthetic e(Lcom/qiniu/android/http/request/b;)Ljava/util/ArrayList;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/qiniu/android/http/request/b;->g:Ljava/util/ArrayList;

    .line 3
    return-object p0
.end method

.method static bridge synthetic f(Lcom/qiniu/android/http/request/b;)Lcom/qiniu/android/http/request/i;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/qiniu/android/http/request/b;->f:Lcom/qiniu/android/http/request/i;

    .line 3
    return-object p0
.end method

.method static bridge synthetic g(Lcom/qiniu/android/http/request/b;)Lcom/qiniu/android/storage/a0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/qiniu/android/http/request/b;->c:Lcom/qiniu/android/storage/a0;

    .line 3
    return-object p0
.end method

.method static bridge synthetic h(Lcom/qiniu/android/http/request/b;I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/qiniu/android/http/request/b;->a:I

    .line 3
    return-void
.end method

.method static bridge synthetic i(Lcom/qiniu/android/http/request/b;Lcom/qiniu/android/http/request/e;Lcom/qiniu/android/http/e;Lorg/json/JSONObject;Lcom/qiniu/android/http/metrics/c;Lcom/qiniu/android/http/request/b$d;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/qiniu/android/http/request/b;->n(Lcom/qiniu/android/http/request/e;Lcom/qiniu/android/http/e;Lorg/json/JSONObject;Lcom/qiniu/android/http/metrics/c;Lcom/qiniu/android/http/request/b$d;)V

    .line 4
    return-void
.end method

.method static bridge synthetic j(Lcom/qiniu/android/http/request/b;Lcom/qiniu/android/http/e;Lcom/qiniu/android/http/request/e;Lcom/qiniu/android/http/metrics/c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/qiniu/android/http/request/b;->o(Lcom/qiniu/android/http/e;Lcom/qiniu/android/http/request/e;Lcom/qiniu/android/http/metrics/c;)V

    .line 4
    return-void
.end method

.method static bridge synthetic k(Lcom/qiniu/android/http/request/b;Lcom/qiniu/android/http/request/f;Lcom/qiniu/android/http/request/e;ZLi8/c;Li8/b;Lcom/qiniu/android/http/request/b$d;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/qiniu/android/http/request/b;->q(Lcom/qiniu/android/http/request/f;Lcom/qiniu/android/http/request/e;ZLi8/c;Li8/b;Lcom/qiniu/android/http/request/b$d;)V

    .line 4
    return-void
.end method

.method static bridge synthetic l(Lcom/qiniu/android/http/request/b;Lcom/qiniu/android/http/e;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/qiniu/android/http/request/b;->r(Lcom/qiniu/android/http/e;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static bridge synthetic m(Lcom/qiniu/android/http/request/b;Lcom/qiniu/android/http/request/e;Lcom/qiniu/android/http/e;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/qiniu/android/http/request/b;->t(Lcom/qiniu/android/http/request/e;Lcom/qiniu/android/http/e;)V

    .line 4
    return-void
.end method

.method private declared-synchronized n(Lcom/qiniu/android/http/request/e;Lcom/qiniu/android/http/e;Lorg/json/JSONObject;Lcom/qiniu/android/http/metrics/c;Lcom/qiniu/android/http/request/b$d;)V
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/qiniu/android/http/request/b;->h:Lcom/qiniu/android/http/request/c;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    if-nez v0, :cond_0

    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :try_start_1
    iput-object v0, p0, Lcom/qiniu/android/http/request/b;->h:Lcom/qiniu/android/http/request/c;

    .line 11
    invoke-direct {p0, p2, p1, p4}, Lcom/qiniu/android/http/request/b;->s(Lcom/qiniu/android/http/e;Lcom/qiniu/android/http/request/e;Lcom/qiniu/android/http/metrics/c;)V

    .line 14
    if-eqz p5, :cond_1

    .line 16
    iget-object p1, p0, Lcom/qiniu/android/http/request/b;->g:Ljava/util/ArrayList;

    .line 18
    invoke-interface {p5, p2, p1, p3}, Lcom/qiniu/android/http/request/b$d;->a(Lcom/qiniu/android/http/e;Ljava/util/ArrayList;Lorg/json/JSONObject;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    :goto_0
    monitor-exit p0

    .line 25
    return-void

    .line 26
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 27
    throw p1
.end method

.method private o(Lcom/qiniu/android/http/e;Lcom/qiniu/android/http/request/e;Lcom/qiniu/android/http/metrics/c;)V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/http/request/b;->d:Lcom/qiniu/android/storage/t;

    .line 3
    if-eqz v0, :cond_a

    .line 5
    invoke-virtual {v0}, Lcom/qiniu/android/storage/t;->f()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_a

    .line 11
    iget-object v0, p0, Lcom/qiniu/android/http/request/b;->e:Lcom/qiniu/android/http/request/h;

    .line 13
    if-eqz v0, :cond_a

    .line 15
    invoke-virtual {v0}, Lcom/qiniu/android/http/request/h;->a()Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_a

    .line 21
    if-nez p3, :cond_0

    .line 23
    goto/16 :goto_5

    .line 25
    :cond_0
    invoke-static {}, Lcom/qiniu/android/utils/z;->c()J

    .line 28
    move-result-wide v0

    .line 29
    new-instance v2, Lcom/qiniu/android/collect/b;

    .line 31
    invoke-direct {v2}, Lcom/qiniu/android/collect/b;-><init>()V

    .line 34
    const-string v3, "request"

    .line 36
    const-string v4, "log_type"

    .line 38
    invoke-virtual {v2, v3, v4}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/a;->b()Ljava/util/Date;

    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3}, Ljava/util/Date;->getTime()J

    .line 48
    move-result-wide v3

    .line 49
    const-wide/16 v5, 0x3e8

    .line 51
    div-long/2addr v3, v5

    .line 52
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 55
    move-result-object v3

    .line 56
    const-string v4, "up_time"

    .line 58
    invoke-virtual {v2, v3, v4}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    invoke-static {p1}, Lcom/qiniu/android/collect/b;->d(Lcom/qiniu/android/http/e;)Ljava/lang/String;

    .line 64
    move-result-object v3

    .line 65
    const-string v4, "status_code"

    .line 67
    invoke-virtual {v2, v3, v4}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    const/4 v3, 0x0

    .line 71
    if-eqz p1, :cond_1

    .line 73
    iget-object v4, p1, Lcom/qiniu/android/http/e;->d:Ljava/lang/String;

    .line 75
    goto :goto_0

    .line 76
    :cond_1
    move-object v4, v3

    .line 77
    :goto_0
    const-string v7, "req_id"

    .line 79
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->x()Lcom/qiniu/android/http/request/f;

    .line 85
    move-result-object v4

    .line 86
    if-eqz v4, :cond_2

    .line 88
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->x()Lcom/qiniu/android/http/request/f;

    .line 91
    move-result-object v4

    .line 92
    invoke-virtual {v4}, Lcom/qiniu/android/http/request/f;->b()Ljava/lang/String;

    .line 95
    move-result-object v4

    .line 96
    goto :goto_1

    .line 97
    :cond_2
    move-object v4, v3

    .line 98
    :goto_1
    const-string v7, "host"

    .line 100
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->v()Ljava/lang/String;

    .line 106
    move-result-object v4

    .line 107
    const-string v7, "remote_ip"

    .line 109
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 112
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->w()Ljava/lang/Integer;

    .line 115
    move-result-object v4

    .line 116
    const-string v7, "port"

    .line 118
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 121
    iget-object v4, p0, Lcom/qiniu/android/http/request/b;->e:Lcom/qiniu/android/http/request/h;

    .line 123
    iget-object v4, v4, Lcom/qiniu/android/http/request/h;->b:Ljava/lang/String;

    .line 125
    const-string v7, "target_bucket"

    .line 127
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 130
    iget-object v4, p0, Lcom/qiniu/android/http/request/b;->e:Lcom/qiniu/android/http/request/h;

    .line 132
    iget-object v4, v4, Lcom/qiniu/android/http/request/h;->c:Ljava/lang/String;

    .line 134
    const-string v7, "target_key"

    .line 136
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 139
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/a;->d()J

    .line 142
    move-result-wide v7

    .line 143
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 146
    move-result-object v4

    .line 147
    const-string v7, "total_elapsed_time"

    .line 149
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 152
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->o0()J

    .line 155
    move-result-wide v7

    .line 156
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 159
    move-result-object v4

    .line 160
    const-string v7, "dns_elapsed_time"

    .line 162
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 165
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->n0()J

    .line 168
    move-result-wide v7

    .line 169
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 172
    move-result-object v4

    .line 173
    const-string v7, "connect_elapsed_time"

    .line 175
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 178
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->r0()J

    .line 181
    move-result-wide v7

    .line 182
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 185
    move-result-object v4

    .line 186
    const-string v7, "tls_connect_elapsed_time"

    .line 188
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 191
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->p0()J

    .line 194
    move-result-wide v7

    .line 195
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 198
    move-result-object v4

    .line 199
    const-string v7, "request_elapsed_time"

    .line 201
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 204
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->s0()J

    .line 207
    move-result-wide v7

    .line 208
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 211
    move-result-object v4

    .line 212
    const-string v7, "wait_elapsed_time"

    .line 214
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 217
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->s0()J

    .line 220
    move-result-wide v7

    .line 221
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 224
    move-result-object v4

    .line 225
    const-string v7, "response_elapsed_time"

    .line 227
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 230
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->q0()J

    .line 233
    move-result-wide v8

    .line 234
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 237
    move-result-object v4

    .line 238
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 241
    iget-object v4, p0, Lcom/qiniu/android/http/request/b;->e:Lcom/qiniu/android/http/request/h;

    .line 243
    iget-object v4, v4, Lcom/qiniu/android/http/request/h;->d:Ljava/lang/Long;

    .line 245
    const-string v7, "file_offset"

    .line 247
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 250
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->f()Ljava/lang/Long;

    .line 253
    move-result-object v4

    .line 254
    const-string v7, "bytes_sent"

    .line 256
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 259
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->m0()J

    .line 262
    move-result-wide v7

    .line 263
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 266
    move-result-object v4

    .line 267
    const-string v7, "bytes_total"

    .line 269
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 272
    invoke-static {}, Lcom/qiniu/android/utils/z;->h()Ljava/lang/Integer;

    .line 275
    move-result-object v4

    .line 276
    const-string v7, "pid"

    .line 278
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 281
    invoke-static {}, Lcom/qiniu/android/utils/z;->j()Ljava/lang/Long;

    .line 284
    move-result-object v4

    .line 285
    const-string v7, "tid"

    .line 287
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 290
    iget-object v4, p0, Lcom/qiniu/android/http/request/b;->e:Lcom/qiniu/android/http/request/h;

    .line 292
    iget-object v4, v4, Lcom/qiniu/android/http/request/h;->e:Ljava/lang/String;

    .line 294
    const-string v7, "target_region_id"

    .line 296
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 299
    iget-object v4, p0, Lcom/qiniu/android/http/request/b;->e:Lcom/qiniu/android/http/request/h;

    .line 301
    iget-object v4, v4, Lcom/qiniu/android/http/request/h;->f:Ljava/lang/String;

    .line 303
    const-string v7, "current_region_id"

    .line 305
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 308
    invoke-static {p1}, Lcom/qiniu/android/collect/b;->c(Lcom/qiniu/android/http/e;)Ljava/lang/String;

    .line 311
    move-result-object v4

    .line 312
    const-string v7, "error_type"

    .line 314
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 317
    if-eqz p1, :cond_4

    .line 319
    if-eqz v4, :cond_4

    .line 321
    iget-object v4, p1, Lcom/qiniu/android/http/e;->g:Ljava/lang/String;

    .line 323
    if-eqz v4, :cond_3

    .line 325
    goto :goto_2

    .line 326
    :cond_3
    iget-object v4, p1, Lcom/qiniu/android/http/e;->c:Ljava/lang/String;

    .line 328
    goto :goto_2

    .line 329
    :cond_4
    move-object v4, v3

    .line 330
    :goto_2
    const-string v7, "error_description"

    .line 332
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 335
    iget-object v4, p0, Lcom/qiniu/android/http/request/b;->e:Lcom/qiniu/android/http/request/h;

    .line 337
    iget-object v4, v4, Lcom/qiniu/android/http/request/h;->a:Ljava/lang/String;

    .line 339
    const-string v7, "up_type"

    .line 341
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 344
    invoke-static {}, Lcom/qiniu/android/utils/z;->t()Ljava/lang/String;

    .line 347
    move-result-object v4

    .line 348
    const-string v7, "os_name"

    .line 350
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 353
    invoke-static {}, Lcom/qiniu/android/utils/z;->u()Ljava/lang/String;

    .line 356
    move-result-object v4

    .line 357
    const-string v7, "os_version"

    .line 359
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 362
    const-string v4, "Android"

    .line 364
    const-string v7, "sdk_name"

    .line 366
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 369
    const-string v4, "8.8.0"

    .line 371
    const-string v7, "sdk_version"

    .line 373
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 376
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 379
    move-result-object v4

    .line 380
    const-string v7, "client_time"

    .line 382
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 385
    invoke-static {}, Lcom/qiniu/android/utils/z;->g()Ljava/lang/String;

    .line 388
    move-result-object v4

    .line 389
    const-string v7, "network_type"

    .line 391
    invoke-virtual {v2, v4, v7}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 394
    const-string v4, "signal_strength"

    .line 396
    invoke-virtual {v2, v3, v4}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 399
    invoke-virtual {p2}, Lcom/qiniu/android/http/request/e;->g()Ljava/lang/String;

    .line 402
    move-result-object v3

    .line 403
    const-string v4, "prefetched_dns_source"

    .line 405
    invoke-virtual {v2, v3, v4}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 408
    invoke-virtual {p2}, Lcom/qiniu/android/http/request/e;->e()Ljava/lang/Long;

    .line 411
    move-result-object v3

    .line 412
    if-eqz v3, :cond_5

    .line 414
    div-long/2addr v0, v5

    .line 415
    invoke-virtual {p2}, Lcom/qiniu/android/http/request/e;->e()Ljava/lang/Long;

    .line 418
    move-result-object p2

    .line 419
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 422
    move-result-wide v3

    .line 423
    sub-long/2addr v0, v3

    .line 424
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 427
    move-result-object p2

    .line 428
    const-string v0, "prefetched_before"

    .line 430
    invoke-virtual {v2, p2, v0}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 433
    :cond_5
    invoke-static {}, Lcom/qiniu/android/http/dns/g;->o()Lcom/qiniu/android/http/dns/g;

    .line 436
    move-result-object p2

    .line 437
    iget-object p2, p2, Lcom/qiniu/android/http/dns/g;->h:Ljava/lang/String;

    .line 439
    const-string v0, "prefetched_error_message"

    .line 441
    invoke-virtual {v2, p2, v0}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 444
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->g()Ljava/lang/String;

    .line 447
    move-result-object p2

    .line 448
    const-string v0, "http_client"

    .line 450
    invoke-virtual {v2, p2, v0}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 453
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->h()Ljava/lang/String;

    .line 456
    move-result-object p2

    .line 457
    const-string v0, "http_client_version"

    .line 459
    invoke-virtual {v2, p2, v0}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 462
    invoke-static {}, Lcom/qiniu/android/storage/g;->d()Lcom/qiniu/android/storage/g;

    .line 465
    move-result-object p2

    .line 466
    iget-boolean p2, p2, Lcom/qiniu/android/storage/g;->r:Z

    .line 468
    const-string v0, "network_measuring"

    .line 470
    if-nez p2, :cond_6

    .line 472
    const-string p2, "disable"

    .line 474
    invoke-virtual {v2, p2, v0}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 477
    goto :goto_4

    .line 478
    :cond_6
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->i()Lcom/qiniu/android/http/metrics/c;

    .line 481
    move-result-object p2

    .line 482
    if-eqz p2, :cond_8

    .line 484
    sget-object p2, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 486
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->i()Lcom/qiniu/android/http/metrics/c;

    .line 489
    move-result-object v1

    .line 490
    invoke-virtual {v1}, Lcom/qiniu/android/http/metrics/a;->d()J

    .line 493
    move-result-wide v3

    .line 494
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 497
    move-result-object v1

    .line 498
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 501
    move-result-object v1

    .line 502
    const-string v3, "%d"

    .line 504
    invoke-static {p2, v3, v1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 507
    move-result-object v1

    .line 508
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->i()Lcom/qiniu/android/http/metrics/c;

    .line 511
    move-result-object v4

    .line 512
    invoke-virtual {v4}, Lcom/qiniu/android/http/metrics/c;->A()Lcom/qiniu/android/http/e;

    .line 515
    move-result-object v4

    .line 516
    if-eqz v4, :cond_7

    .line 518
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->i()Lcom/qiniu/android/http/metrics/c;

    .line 521
    move-result-object v4

    .line 522
    invoke-virtual {v4}, Lcom/qiniu/android/http/metrics/c;->A()Lcom/qiniu/android/http/e;

    .line 525
    move-result-object v4

    .line 526
    iget v4, v4, Lcom/qiniu/android/http/e;->a:I

    .line 528
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 531
    move-result-object v4

    .line 532
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 535
    move-result-object v4

    .line 536
    invoke-static {p2, v3, v4}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 539
    move-result-object p2

    .line 540
    goto :goto_3

    .line 541
    :cond_7
    const-string p2, ""

    .line 543
    :goto_3
    const-string v3, "duration:%s status_code:%s"

    .line 545
    filled-new-array {v1, p2}, [Ljava/lang/Object;

    .line 548
    move-result-object p2

    .line 549
    invoke-static {v3, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 552
    move-result-object p2

    .line 553
    invoke-virtual {v2, p2, v0}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 556
    :cond_8
    :goto_4
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->r()Ljava/lang/String;

    .line 559
    move-result-object p2

    .line 560
    const-string v0, "hijacking"

    .line 562
    invoke-virtual {v2, p2, v0}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 565
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->G()Ljava/lang/String;

    .line 568
    move-result-object p2

    .line 569
    const-string v0, "dns_source"

    .line 571
    invoke-virtual {v2, p2, v0}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 574
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->F()Ljava/lang/String;

    .line 577
    move-result-object p2

    .line 578
    const-string v0, "dns_error_message"

    .line 580
    invoke-virtual {v2, p2, v0}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 583
    invoke-virtual {p1}, Lcom/qiniu/android/http/e;->s()Z

    .line 586
    move-result p1

    .line 587
    if-eqz p1, :cond_9

    .line 589
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->J()Ljava/lang/Long;

    .line 592
    move-result-object p1

    .line 593
    const-string p2, "perceptive_speed"

    .line 595
    invoke-virtual {v2, p1, p2}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 598
    :cond_9
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->s()Ljava/lang/String;

    .line 601
    move-result-object p1

    .line 602
    const-string p2, "http_version"

    .line 604
    invoke-virtual {v2, p1, p2}, Lcom/qiniu/android/collect/b;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 607
    invoke-static {}, Lcom/qiniu/android/collect/c;->o()Lcom/qiniu/android/collect/c;

    .line 610
    move-result-object p1

    .line 611
    iget-object p2, p0, Lcom/qiniu/android/http/request/b;->d:Lcom/qiniu/android/storage/t;

    .line 613
    iget-object p2, p2, Lcom/qiniu/android/storage/t;->a:Ljava/lang/String;

    .line 615
    invoke-virtual {p1, v2, p2}, Lcom/qiniu/android/collect/c;->q(Lcom/qiniu/android/collect/b;Ljava/lang/String;)V

    .line 618
    :cond_a
    :goto_5
    return-void
.end method

.method private q(Lcom/qiniu/android/http/request/f;Lcom/qiniu/android/http/request/e;ZLi8/c;Li8/b;Lcom/qiniu/android/http/request/b$d;)V
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/http/request/b;->b:Lcom/qiniu/android/storage/c;

    .line 3
    iget-object v0, v0, Lcom/qiniu/android/storage/c;->s:Lcom/qiniu/android/http/request/c;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {v0}, Lcom/qiniu/android/http/request/c;->b()Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    const-string v1, "qn-curl"

    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 19
    if-eqz p2, :cond_1

    .line 21
    invoke-virtual {p2}, Lcom/qiniu/android/http/request/e;->i()Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 27
    :cond_0
    iget-object v0, p0, Lcom/qiniu/android/http/request/b;->b:Lcom/qiniu/android/storage/c;

    .line 29
    iget-object v0, v0, Lcom/qiniu/android/storage/c;->s:Lcom/qiniu/android/http/request/c;

    .line 31
    iput-object v0, p0, Lcom/qiniu/android/http/request/b;->h:Lcom/qiniu/android/http/request/c;

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    new-instance v0, Lcom/qiniu/android/http/request/httpclient/d;

    .line 36
    invoke-direct {v0}, Lcom/qiniu/android/http/request/httpclient/d;-><init>()V

    .line 39
    iput-object v0, p0, Lcom/qiniu/android/http/request/b;->h:Lcom/qiniu/android/http/request/c;

    .line 41
    :goto_0
    new-instance v4, Lcom/qiniu/android/http/request/b$a;

    .line 43
    invoke-direct {v4, p0}, Lcom/qiniu/android/http/request/b$a;-><init>(Lcom/qiniu/android/http/request/b;)V

    .line 46
    new-instance v0, Ljava/lang/StringBuilder;

    .line 48
    const-string v1, "key:"

    .line 50
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 53
    iget-object v1, p0, Lcom/qiniu/android/http/request/b;->e:Lcom/qiniu/android/http/request/h;

    .line 55
    iget-object v1, v1, Lcom/qiniu/android/http/request/h;->c:Ljava/lang/String;

    .line 57
    invoke-static {v1}, Lcom/qiniu/android/utils/w;->k(Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    const-string v1, " retry:"

    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    iget v1, p0, Lcom/qiniu/android/http/request/b;->a:I

    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 74
    const-string v1, " url:"

    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    iget-object v1, p1, Lcom/qiniu/android/http/request/f;->a:Ljava/lang/String;

    .line 81
    invoke-static {v1}, Lcom/qiniu/android/utils/w;->k(Ljava/lang/Object;)Ljava/lang/String;

    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    const-string v1, " ip:"

    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    invoke-virtual {p2}, Lcom/qiniu/android/http/request/e;->d()Ljava/lang/String;

    .line 96
    move-result-object v1

    .line 97
    invoke-static {v1}, Lcom/qiniu/android/utils/w;->k(Ljava/lang/Object;)Ljava/lang/String;

    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    move-result-object v0

    .line 108
    invoke-static {v0}, Lcom/qiniu/android/utils/q;->k(Ljava/lang/String;)I

    .line 111
    iget-object v0, p0, Lcom/qiniu/android/http/request/b;->h:Lcom/qiniu/android/http/request/c;

    .line 113
    new-instance v10, Lcom/qiniu/android/http/request/c$b;

    .line 115
    iget-object v1, p0, Lcom/qiniu/android/http/request/b;->b:Lcom/qiniu/android/storage/c;

    .line 117
    iget-object v1, v1, Lcom/qiniu/android/storage/c;->q:Lcom/qiniu/android/http/d;

    .line 119
    invoke-direct {v10, p2, p3, v1}, Lcom/qiniu/android/http/request/c$b;-><init>(Lcom/qiniu/android/http/request/e;ZLcom/qiniu/android/http/d;)V

    .line 122
    new-instance v11, Lcom/qiniu/android/http/request/b$b;

    .line 124
    move-object/from16 v9, p5

    .line 126
    invoke-direct {v11, p0, v4, v9}, Lcom/qiniu/android/http/request/b$b;-><init>(Lcom/qiniu/android/http/request/b;Li8/a;Li8/b;)V

    .line 129
    new-instance v1, Lcom/qiniu/android/http/request/b$c;

    .line 131
    move-object v2, p0

    .line 132
    move-object v7, p1

    .line 133
    move-object v3, p2

    .line 134
    move v8, p3

    .line 135
    move-object/from16 v6, p4

    .line 137
    move-object/from16 v5, p6

    .line 139
    invoke-direct/range {v1 .. v9}, Lcom/qiniu/android/http/request/b$c;-><init>(Lcom/qiniu/android/http/request/b;Lcom/qiniu/android/http/request/e;Li8/a;Lcom/qiniu/android/http/request/b$d;Li8/c;Lcom/qiniu/android/http/request/f;ZLi8/b;)V

    .line 142
    invoke-virtual {v0, p1, v10, v11, v1}, Lcom/qiniu/android/http/request/c;->c(Lcom/qiniu/android/http/request/f;Lcom/qiniu/android/http/request/c$b;Lcom/qiniu/android/http/request/c$c;Lcom/qiniu/android/http/request/c$a;)V

    .line 145
    return-void
.end method

.method private r(Lcom/qiniu/android/http/e;)Z
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/qiniu/android/storage/g;->d()Lcom/qiniu/android/storage/g;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/qiniu/android/storage/g;->a()[Ljava/lang/String;

    .line 8
    move-result-object v1

    .line 9
    iget-boolean v0, v0, Lcom/qiniu/android/storage/g;->r:Z

    .line 11
    if-nez v0, :cond_0

    .line 13
    if-eqz v1, :cond_3

    .line 15
    :cond_0
    array-length v0, v1

    .line 16
    if-nez v0, :cond_1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    if-eqz p1, :cond_3

    .line 21
    iget v0, p1, Lcom/qiniu/android/http/e;->a:I

    .line 23
    const/4 v1, -0x1

    .line 24
    if-eq v0, v1, :cond_2

    .line 26
    const/16 v1, -0x3e9

    .line 28
    if-eq v0, v1, :cond_2

    .line 30
    const/16 v1, -0x3eb

    .line 32
    if-eq v0, v1, :cond_2

    .line 34
    const/16 v1, -0x3ec

    .line 36
    if-eq v0, v1, :cond_2

    .line 38
    const/16 v1, -0x3ed

    .line 40
    if-eq v0, v1, :cond_2

    .line 42
    const/16 v1, -0x3f1

    .line 44
    if-eq v0, v1, :cond_2

    .line 46
    invoke-virtual {p1}, Lcom/qiniu/android/http/e;->w()Z

    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_3

    .line 52
    :cond_2
    const/4 p1, 0x1

    .line 53
    return p1

    .line 54
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 55
    return p1
.end method

.method private s(Lcom/qiniu/android/http/e;Lcom/qiniu/android/http/request/e;Lcom/qiniu/android/http/metrics/c;)V
    .locals 8

    .prologue
    .line 1
    if-nez p3, :cond_0

    .line 3
    goto/16 :goto_2

    .line 5
    :cond_0
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/c;->f()Ljava/lang/Long;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 12
    move-result-wide v0

    .line 13
    invoke-virtual {p3}, Lcom/qiniu/android/http/metrics/a;->d()J

    .line 16
    move-result-wide v2

    .line 17
    const-wide/16 v4, 0x0

    .line 19
    cmp-long p1, v2, v4

    .line 21
    if-lez p1, :cond_b

    .line 23
    const-wide/16 v6, 0x400

    .line 25
    cmp-long p1, v0, v6

    .line 27
    if-gez p1, :cond_1

    .line 29
    goto/16 :goto_2

    .line 31
    :cond_1
    const-wide/16 v6, 0x2000

    .line 33
    cmp-long p1, v0, v6

    .line 35
    if-gtz p1, :cond_2

    .line 37
    long-to-float p1, v2

    .line 38
    float-to-double v2, p1

    .line 39
    const-wide v6, 0x3fb47ae147ae147bL    # 0.08

    .line 44
    :goto_0
    mul-double/2addr v2, v6

    .line 45
    double-to-long v2, v2

    .line 46
    goto/16 :goto_1

    .line 48
    :cond_2
    const-wide/16 v6, 0x4000

    .line 50
    cmp-long p1, v0, v6

    .line 52
    if-gtz p1, :cond_3

    .line 54
    long-to-float p1, v2

    .line 55
    float-to-double v2, p1

    .line 56
    const-wide v6, 0x3fc3333333333333L    # 0.15

    .line 61
    goto :goto_0

    .line 62
    :cond_3
    const-wide/32 v6, 0x8000

    .line 65
    cmp-long p1, v0, v6

    .line 67
    if-gtz p1, :cond_4

    .line 69
    long-to-float p1, v2

    .line 70
    float-to-double v2, p1

    .line 71
    const-wide v6, 0x3fcc28f5c28f5c29L    # 0.22

    .line 76
    goto :goto_0

    .line 77
    :cond_4
    const-wide/32 v6, 0x10000

    .line 80
    cmp-long p1, v0, v6

    .line 82
    if-gtz p1, :cond_5

    .line 84
    long-to-float p1, v2

    .line 85
    float-to-double v2, p1

    .line 86
    const-wide v6, 0x3fd3333333333333L    # 0.3

    .line 91
    goto :goto_0

    .line 92
    :cond_5
    const-wide/32 v6, 0x20000

    .line 95
    cmp-long p1, v0, v6

    .line 97
    if-gtz p1, :cond_6

    .line 99
    long-to-float p1, v2

    .line 100
    float-to-double v2, p1

    .line 101
    const-wide v6, 0x3fdccccccccccccdL    # 0.45

    .line 106
    goto :goto_0

    .line 107
    :cond_6
    const-wide/32 v6, 0x40000

    .line 110
    cmp-long p1, v0, v6

    .line 112
    if-gtz p1, :cond_7

    .line 114
    long-to-float p1, v2

    .line 115
    float-to-double v2, p1

    .line 116
    const-wide v6, 0x3fe851eb851eb852L    # 0.76

    .line 121
    goto :goto_0

    .line 122
    :cond_7
    const-wide/32 v6, 0x80000

    .line 125
    cmp-long p1, v0, v6

    .line 127
    if-gtz p1, :cond_8

    .line 129
    long-to-float p1, v2

    .line 130
    float-to-double v2, p1

    .line 131
    const-wide v6, 0x3fec28f5c28f5c29L    # 0.88

    .line 136
    goto :goto_0

    .line 137
    :cond_8
    const-wide/32 v6, 0x100000

    .line 140
    cmp-long p1, v0, v6

    .line 142
    if-gtz p1, :cond_9

    .line 144
    long-to-float p1, v2

    .line 145
    float-to-double v2, p1

    .line 146
    const-wide v6, 0x3fee666666666666L    # 0.95

    .line 151
    goto :goto_0

    .line 152
    :cond_9
    :goto_1
    cmp-long p1, v2, v4

    .line 154
    if-gtz p1, :cond_a

    .line 156
    const-wide/16 v2, 0xa

    .line 158
    :cond_a
    div-long/2addr v0, v2

    .line 159
    long-to-int p1, v0

    .line 160
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 163
    invoke-virtual {p2}, Lcom/qiniu/android/http/request/e;->b()Ljava/lang/String;

    .line 166
    move-result-object p3

    .line 167
    invoke-virtual {p2}, Lcom/qiniu/android/http/request/e;->a()Ljava/lang/String;

    .line 170
    move-result-object v0

    .line 171
    invoke-virtual {p2}, Lcom/qiniu/android/http/request/e;->d()Ljava/lang/String;

    .line 174
    move-result-object p2

    .line 175
    invoke-static {p3, v0, p2}, Lcom/qiniu/android/http/networkStatus/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 178
    move-result-object p2

    .line 179
    invoke-static {}, Lcom/qiniu/android/http/networkStatus/a;->a()Lcom/qiniu/android/http/networkStatus/a;

    .line 182
    move-result-object p3

    .line 183
    invoke-virtual {p3, p2, p1}, Lcom/qiniu/android/http/networkStatus/a;->e(Ljava/lang/String;I)V

    .line 186
    :cond_b
    :goto_2
    return-void
.end method

.method private t(Lcom/qiniu/android/http/request/e;Lcom/qiniu/android/http/e;)V
    .locals 10

    .prologue
    .line 1
    if-eqz p2, :cond_5

    .line 3
    iget-object v0, p2, Lcom/qiniu/android/http/e;->k:Ljava/util/Map;

    .line 5
    if-eqz v0, :cond_5

    .line 7
    if-eqz p1, :cond_5

    .line 9
    invoke-virtual {p1}, Lcom/qiniu/android/http/request/e;->a()Ljava/lang/String;

    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    goto/16 :goto_2

    .line 17
    :cond_0
    iget-object p2, p2, Lcom/qiniu/android/http/e;->k:Ljava/util/Map;

    .line 19
    const-string v0, "x-alt-svc"

    .line 21
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    move-result-object p2

    .line 25
    check-cast p2, Ljava/lang/String;

    .line 27
    if-nez p2, :cond_1

    .line 29
    goto/16 :goto_2

    .line 31
    :cond_1
    invoke-virtual {p1}, Lcom/qiniu/android/http/request/e;->a()Ljava/lang/String;

    .line 34
    move-result-object p1

    .line 35
    const-string v0, ";"

    .line 37
    invoke-virtual {p2, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 40
    move-result-object p2

    .line 41
    array-length v0, p2

    .line 42
    const/4 v1, 0x0

    .line 43
    const/4 v2, 0x0

    .line 44
    move v3, v1

    .line 45
    move v4, v3

    .line 46
    :goto_0
    if-ge v3, v0, :cond_4

    .line 48
    aget-object v5, p2, v3

    .line 50
    const-string v6, " "

    .line 52
    const-string v7, ""

    .line 54
    invoke-virtual {v5, v6, v7}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 57
    move-result-object v5

    .line 58
    const-string v6, "\""

    .line 60
    invoke-virtual {v5, v6, v7}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 63
    move-result-object v5

    .line 64
    const-string v6, "ip="

    .line 66
    invoke-virtual {v5, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 69
    move-result v6

    .line 70
    const/4 v7, 0x1

    .line 71
    const/4 v8, 0x2

    .line 72
    const-string v9, "="

    .line 74
    if-eqz v6, :cond_2

    .line 76
    invoke-virtual {v5, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 79
    move-result-object v5

    .line 80
    array-length v6, v5

    .line 81
    if-ne v6, v8, :cond_3

    .line 83
    aget-object v6, v5, v1

    .line 85
    const-string v8, "ip"

    .line 87
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    move-result v6

    .line 91
    if-eqz v6, :cond_3

    .line 93
    aget-object v2, v5, v7

    .line 95
    goto :goto_1

    .line 96
    :cond_2
    const-string v6, "ma="

    .line 98
    invoke-virtual {v5, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 101
    move-result v6

    .line 102
    if-eqz v6, :cond_3

    .line 104
    invoke-virtual {v5, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 107
    move-result-object v5

    .line 108
    array-length v6, v5

    .line 109
    if-ne v6, v8, :cond_3

    .line 111
    aget-object v6, v5, v1

    .line 113
    const-string v8, "ma"

    .line 115
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    move-result v6

    .line 119
    if-eqz v6, :cond_3

    .line 121
    aget-object v4, v5, v7

    .line 123
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 126
    move-result v4

    .line 127
    :cond_3
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 129
    goto :goto_0

    .line 130
    :cond_4
    if-eqz p1, :cond_5

    .line 132
    if-eqz v2, :cond_5

    .line 134
    if-lez v4, :cond_5

    .line 136
    invoke-static {}, Lcom/qiniu/android/http/serverRegion/a;->b()Lcom/qiniu/android/http/serverRegion/a;

    .line 139
    move-result-object p2

    .line 140
    invoke-virtual {p2, p1, v2, v4}, Lcom/qiniu/android/http/serverRegion/a;->a(Ljava/lang/String;Ljava/lang/String;I)Z

    .line 143
    :cond_5
    :goto_2
    return-void
.end method


# virtual methods
.method p(Lcom/qiniu/android/http/request/f;Lcom/qiniu/android/http/request/e;ZLi8/c;Li8/b;Lcom/qiniu/android/http/request/b$d;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/qiniu/android/http/request/b;->a:I

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    iput-object v0, p0, Lcom/qiniu/android/http/request/b;->g:Ljava/util/ArrayList;

    .line 11
    invoke-direct/range {p0 .. p6}, Lcom/qiniu/android/http/request/b;->q(Lcom/qiniu/android/http/request/f;Lcom/qiniu/android/http/request/e;ZLi8/c;Li8/b;Lcom/qiniu/android/http/request/b$d;)V

    .line 14
    return-void
.end method
