.class Lcom/qiniu/android/http/request/b$c;
.super Ljava/lang/Object;
.source "HttpSingleRequest.java"

# interfaces
.implements Lcom/qiniu/android/http/request/c$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/qiniu/android/http/request/b;->q(Lcom/qiniu/android/http/request/f;Lcom/qiniu/android/http/request/e;ZLi8/c;Li8/b;Lcom/qiniu/android/http/request/b$d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/qiniu/android/http/request/e;

.field final synthetic b:Li8/a;

.field final synthetic c:Lcom/qiniu/android/http/request/b$d;

.field final synthetic d:Li8/c;

.field final synthetic e:Lcom/qiniu/android/http/request/f;

.field final synthetic f:Z

.field final synthetic g:Li8/b;

.field final synthetic h:Lcom/qiniu/android/http/request/b;


# direct methods
.method constructor <init>(Lcom/qiniu/android/http/request/b;Lcom/qiniu/android/http/request/e;Li8/a;Lcom/qiniu/android/http/request/b$d;Li8/c;Lcom/qiniu/android/http/request/f;ZLi8/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/qiniu/android/http/request/b$c;->h:Lcom/qiniu/android/http/request/b;

    .line 3
    iput-object p2, p0, Lcom/qiniu/android/http/request/b$c;->a:Lcom/qiniu/android/http/request/e;

    .line 5
    iput-object p3, p0, Lcom/qiniu/android/http/request/b$c;->b:Li8/a;

    .line 7
    iput-object p4, p0, Lcom/qiniu/android/http/request/b$c;->c:Lcom/qiniu/android/http/request/b$d;

    .line 9
    iput-object p5, p0, Lcom/qiniu/android/http/request/b$c;->d:Li8/c;

    .line 11
    iput-object p6, p0, Lcom/qiniu/android/http/request/b$c;->e:Lcom/qiniu/android/http/request/f;

    .line 13
    iput-boolean p7, p0, Lcom/qiniu/android/http/request/b$c;->f:Z

    .line 15
    iput-object p8, p0, Lcom/qiniu/android/http/request/b$c;->g:Li8/b;

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    return-void
.end method


# virtual methods
.method public a(Lcom/qiniu/android/http/e;Lcom/qiniu/android/http/metrics/c;Lorg/json/JSONObject;)V
    .locals 10

    .prologue
    .line 1
    iget-object v1, p0, Lcom/qiniu/android/http/request/b$c;->h:Lcom/qiniu/android/http/request/b;

    .line 3
    iget-object v2, p0, Lcom/qiniu/android/http/request/b$c;->a:Lcom/qiniu/android/http/request/e;

    .line 5
    invoke-static {v1, v2, p1}, Lcom/qiniu/android/http/request/b;->m(Lcom/qiniu/android/http/request/b;Lcom/qiniu/android/http/request/e;Lcom/qiniu/android/http/e;)V

    .line 8
    if-eqz p2, :cond_0

    .line 10
    iget-object v1, p0, Lcom/qiniu/android/http/request/b$c;->h:Lcom/qiniu/android/http/request/b;

    .line 12
    invoke-static {v1}, Lcom/qiniu/android/http/request/b;->e(Lcom/qiniu/android/http/request/b;)Ljava/util/ArrayList;

    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 19
    :cond_0
    iget-object v1, p0, Lcom/qiniu/android/http/request/b$c;->b:Li8/a;

    .line 21
    invoke-interface {v1}, Li8/a;->a()Z

    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 27
    invoke-static {}, Lcom/qiniu/android/http/e;->b()Lcom/qiniu/android/http/e;

    .line 30
    move-result-object v3

    .line 31
    iget-object v0, p0, Lcom/qiniu/android/http/request/b$c;->h:Lcom/qiniu/android/http/request/b;

    .line 33
    iget-object v1, p0, Lcom/qiniu/android/http/request/b$c;->a:Lcom/qiniu/android/http/request/e;

    .line 35
    invoke-static {v0, v3, v1, p2}, Lcom/qiniu/android/http/request/b;->j(Lcom/qiniu/android/http/request/b;Lcom/qiniu/android/http/e;Lcom/qiniu/android/http/request/e;Lcom/qiniu/android/http/metrics/c;)V

    .line 38
    iget-object v1, p0, Lcom/qiniu/android/http/request/b$c;->h:Lcom/qiniu/android/http/request/b;

    .line 40
    iget-object v2, p0, Lcom/qiniu/android/http/request/b$c;->a:Lcom/qiniu/android/http/request/e;

    .line 42
    iget-object v4, v3, Lcom/qiniu/android/http/e;->l:Lorg/json/JSONObject;

    .line 44
    iget-object v6, p0, Lcom/qiniu/android/http/request/b$c;->c:Lcom/qiniu/android/http/request/b$d;

    .line 46
    move-object v5, p2

    .line 47
    invoke-static/range {v1 .. v6}, Lcom/qiniu/android/http/request/b;->i(Lcom/qiniu/android/http/request/b;Lcom/qiniu/android/http/request/e;Lcom/qiniu/android/http/e;Lorg/json/JSONObject;Lcom/qiniu/android/http/metrics/c;Lcom/qiniu/android/http/request/b$d;)V

    .line 50
    return-void

    .line 51
    :cond_1
    if-eqz p1, :cond_2

    .line 53
    invoke-virtual {p1}, Lcom/qiniu/android/http/e;->c()Lcom/qiniu/android/http/e;

    .line 56
    move-result-object v0

    .line 57
    move-object v1, v0

    .line 58
    goto :goto_0

    .line 59
    :cond_2
    move-object v1, p1

    .line 60
    :goto_0
    iget-object v0, p0, Lcom/qiniu/android/http/request/b$c;->a:Lcom/qiniu/android/http/request/e;

    .line 62
    invoke-virtual {v0}, Lcom/qiniu/android/http/request/e;->g()Ljava/lang/String;

    .line 65
    move-result-object v0

    .line 66
    invoke-static {v0}, Lcom/qiniu/android/http/dns/h;->a(Ljava/lang/String;)Z

    .line 69
    move-result v0

    .line 70
    const/4 v2, 0x0

    .line 71
    const/4 v3, 0x1

    .line 72
    if-nez v0, :cond_4

    .line 74
    iget-object v0, p0, Lcom/qiniu/android/http/request/b$c;->a:Lcom/qiniu/android/http/request/e;

    .line 76
    invoke-virtual {v0}, Lcom/qiniu/android/http/request/e;->g()Ljava/lang/String;

    .line 79
    move-result-object v0

    .line 80
    invoke-static {v0}, Lcom/qiniu/android/http/dns/h;->c(Ljava/lang/String;)Z

    .line 83
    move-result v0

    .line 84
    if-nez v0, :cond_4

    .line 86
    iget-object v0, p0, Lcom/qiniu/android/http/request/b$c;->a:Lcom/qiniu/android/http/request/e;

    .line 88
    invoke-virtual {v0}, Lcom/qiniu/android/http/request/e;->g()Ljava/lang/String;

    .line 91
    move-result-object v0

    .line 92
    invoke-static {v0}, Lcom/qiniu/android/http/dns/h;->b(Ljava/lang/String;)Z

    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_3

    .line 98
    goto :goto_1

    .line 99
    :cond_3
    move v4, v2

    .line 100
    goto :goto_2

    .line 101
    :cond_4
    :goto_1
    move v4, v3

    .line 102
    :goto_2
    if-eqz v1, :cond_5

    .line 104
    invoke-virtual {v1}, Lcom/qiniu/android/http/e;->r()Z

    .line 107
    move-result v0

    .line 108
    if-eqz v0, :cond_5

    .line 110
    if-nez v4, :cond_5

    .line 112
    move v2, v3

    .line 113
    :cond_5
    if-eqz v2, :cond_6

    .line 115
    if-eqz p2, :cond_6

    .line 117
    const-string v0, "forsure"

    .line 119
    invoke-virtual {p2, v0}, Lcom/qiniu/android/http/metrics/c;->V(Ljava/lang/String;)V

    .line 122
    :try_start_0
    invoke-static {}, Lcom/qiniu/android/http/dns/g;->o()Lcom/qiniu/android/http/dns/g;

    .line 125
    move-result-object v0

    .line 126
    iget-object v6, p0, Lcom/qiniu/android/http/request/b$c;->a:Lcom/qiniu/android/http/request/e;

    .line 128
    invoke-virtual {v6}, Lcom/qiniu/android/http/request/e;->a()Ljava/lang/String;

    .line 131
    move-result-object v6

    .line 132
    invoke-virtual {v0, v6}, Lcom/qiniu/android/http/dns/g;->v(Ljava/lang/String;)Ljava/lang/String;

    .line 135
    move-result-object v0

    .line 136
    invoke-virtual {p2, v0}, Lcom/qiniu/android/http/metrics/c;->k0(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 139
    goto :goto_3

    .line 140
    :catch_0
    move-exception v0

    .line 141
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 144
    move-result-object v0

    .line 145
    invoke-virtual {p2, v0}, Lcom/qiniu/android/http/metrics/c;->j0(Ljava/lang/String;)V

    .line 148
    :cond_6
    :goto_3
    if-nez v2, :cond_a

    .line 150
    iget-object v0, p0, Lcom/qiniu/android/http/request/b$c;->h:Lcom/qiniu/android/http/request/b;

    .line 152
    invoke-static {v0, v1}, Lcom/qiniu/android/http/request/b;->l(Lcom/qiniu/android/http/request/b;Lcom/qiniu/android/http/e;)Z

    .line 155
    move-result v0

    .line 156
    if-eqz v0, :cond_a

    .line 158
    invoke-static {}, Lcom/qiniu/android/http/connectCheck/a;->b()Lcom/qiniu/android/http/metrics/c;

    .line 161
    move-result-object v0

    .line 162
    if-eqz p2, :cond_7

    .line 164
    invoke-virtual {p2, v0}, Lcom/qiniu/android/http/metrics/c;->M(Lcom/qiniu/android/http/metrics/c;)V

    .line 167
    :cond_7
    invoke-static {v0}, Lcom/qiniu/android/http/connectCheck/a;->f(Lcom/qiniu/android/http/metrics/c;)Z

    .line 170
    move-result v0

    .line 171
    if-nez v0, :cond_9

    .line 173
    if-nez v1, :cond_8

    .line 175
    const-string v0, ""

    .line 177
    goto :goto_4

    .line 178
    :cond_8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 180
    const-string v2, "check origin statusCode:"

    .line 182
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 185
    iget v2, v1, Lcom/qiniu/android/http/e;->a:I

    .line 187
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 190
    const-string v2, " error:"

    .line 192
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    iget-object v1, v1, Lcom/qiniu/android/http/e;->g:Ljava/lang/String;

    .line 197
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 203
    move-result-object v0

    .line 204
    :goto_4
    const/16 v1, -0x3f1

    .line 206
    invoke-static {v1, v0}, Lcom/qiniu/android/http/e;->i(ILjava/lang/String;)Lcom/qiniu/android/http/e;

    .line 209
    move-result-object v1

    .line 210
    goto :goto_5

    .line 211
    :cond_9
    if-eqz p2, :cond_a

    .line 213
    if-nez v4, :cond_a

    .line 215
    const-string v0, "maybe"

    .line 217
    invoke-virtual {p2, v0}, Lcom/qiniu/android/http/metrics/c;->V(Ljava/lang/String;)V

    .line 220
    :try_start_1
    invoke-static {}, Lcom/qiniu/android/http/dns/g;->o()Lcom/qiniu/android/http/dns/g;

    .line 223
    move-result-object v0

    .line 224
    iget-object v2, p0, Lcom/qiniu/android/http/request/b$c;->a:Lcom/qiniu/android/http/request/e;

    .line 226
    invoke-virtual {v2}, Lcom/qiniu/android/http/request/e;->a()Ljava/lang/String;

    .line 229
    move-result-object v2

    .line 230
    invoke-virtual {v0, v2}, Lcom/qiniu/android/http/dns/g;->v(Ljava/lang/String;)Ljava/lang/String;

    .line 233
    move-result-object v0

    .line 234
    invoke-virtual {p2, v0}, Lcom/qiniu/android/http/metrics/c;->k0(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 237
    goto :goto_5

    .line 238
    :catch_1
    move-exception v0

    .line 239
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 242
    move-result-object v0

    .line 243
    invoke-virtual {p2, v0}, Lcom/qiniu/android/http/metrics/c;->j0(Ljava/lang/String;)V

    .line 246
    :cond_a
    :goto_5
    iget-object v0, p0, Lcom/qiniu/android/http/request/b$c;->h:Lcom/qiniu/android/http/request/b;

    .line 248
    iget-object v2, p0, Lcom/qiniu/android/http/request/b$c;->a:Lcom/qiniu/android/http/request/e;

    .line 250
    invoke-static {v0, v1, v2, p2}, Lcom/qiniu/android/http/request/b;->j(Lcom/qiniu/android/http/request/b;Lcom/qiniu/android/http/e;Lcom/qiniu/android/http/request/e;Lcom/qiniu/android/http/metrics/c;)V

    .line 253
    new-instance v0, Ljava/lang/StringBuilder;

    .line 255
    const-string v2, "key:"

    .line 257
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 260
    iget-object v2, p0, Lcom/qiniu/android/http/request/b$c;->h:Lcom/qiniu/android/http/request/b;

    .line 262
    invoke-static {v2}, Lcom/qiniu/android/http/request/b;->d(Lcom/qiniu/android/http/request/b;)Lcom/qiniu/android/http/request/h;

    .line 265
    move-result-object v2

    .line 266
    iget-object v2, v2, Lcom/qiniu/android/http/request/h;->c:Ljava/lang/String;

    .line 268
    invoke-static {v2}, Lcom/qiniu/android/utils/w;->k(Ljava/lang/Object;)Ljava/lang/String;

    .line 271
    move-result-object v2

    .line 272
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    const-string v2, " response:"

    .line 277
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 280
    invoke-static {v1}, Lcom/qiniu/android/utils/w;->k(Ljava/lang/Object;)Ljava/lang/String;

    .line 283
    move-result-object v2

    .line 284
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 290
    move-result-object v0

    .line 291
    invoke-static {v0}, Lcom/qiniu/android/utils/q;->k(Ljava/lang/String;)I

    .line 294
    iget-object v0, p0, Lcom/qiniu/android/http/request/b$c;->d:Li8/c;

    .line 296
    if-eqz v0, :cond_b

    .line 298
    invoke-interface {v0, v1, p3}, Li8/c;->a(Lcom/qiniu/android/http/e;Lorg/json/JSONObject;)Z

    .line 301
    move-result v0

    .line 302
    if-eqz v0, :cond_b

    .line 304
    iget-object v0, p0, Lcom/qiniu/android/http/request/b$c;->h:Lcom/qiniu/android/http/request/b;

    .line 306
    invoke-static {v0}, Lcom/qiniu/android/http/request/b;->c(Lcom/qiniu/android/http/request/b;)I

    .line 309
    move-result v0

    .line 310
    iget-object v2, p0, Lcom/qiniu/android/http/request/b$c;->h:Lcom/qiniu/android/http/request/b;

    .line 312
    invoke-static {v2}, Lcom/qiniu/android/http/request/b;->b(Lcom/qiniu/android/http/request/b;)Lcom/qiniu/android/storage/c;

    .line 315
    move-result-object v2

    .line 316
    iget v2, v2, Lcom/qiniu/android/storage/c;->d:I

    .line 318
    if-ge v0, v2, :cond_b

    .line 320
    if-eqz v1, :cond_b

    .line 322
    invoke-virtual {v1}, Lcom/qiniu/android/http/e;->d()Z

    .line 325
    move-result v0

    .line 326
    if-eqz v0, :cond_b

    .line 328
    iget-object v0, p0, Lcom/qiniu/android/http/request/b$c;->h:Lcom/qiniu/android/http/request/b;

    .line 330
    invoke-static {v0}, Lcom/qiniu/android/http/request/b;->c(Lcom/qiniu/android/http/request/b;)I

    .line 333
    move-result v1

    .line 334
    add-int/2addr v1, v3

    .line 335
    invoke-static {v0, v1}, Lcom/qiniu/android/http/request/b;->h(Lcom/qiniu/android/http/request/b;I)V

    .line 338
    :try_start_2
    iget-object v0, p0, Lcom/qiniu/android/http/request/b$c;->h:Lcom/qiniu/android/http/request/b;

    .line 340
    invoke-static {v0}, Lcom/qiniu/android/http/request/b;->b(Lcom/qiniu/android/http/request/b;)Lcom/qiniu/android/storage/c;

    .line 343
    move-result-object v0

    .line 344
    iget v0, v0, Lcom/qiniu/android/storage/c;->e:I

    .line 346
    int-to-long v1, v0

    .line 347
    invoke-static {v1, v2}, Ljava/lang/Thread;->sleep(J)V
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_2

    .line 350
    :catch_2
    iget-object v3, p0, Lcom/qiniu/android/http/request/b$c;->h:Lcom/qiniu/android/http/request/b;

    .line 352
    iget-object v4, p0, Lcom/qiniu/android/http/request/b$c;->e:Lcom/qiniu/android/http/request/f;

    .line 354
    iget-object v5, p0, Lcom/qiniu/android/http/request/b$c;->a:Lcom/qiniu/android/http/request/e;

    .line 356
    iget-boolean v6, p0, Lcom/qiniu/android/http/request/b$c;->f:Z

    .line 358
    iget-object v7, p0, Lcom/qiniu/android/http/request/b$c;->d:Li8/c;

    .line 360
    iget-object v8, p0, Lcom/qiniu/android/http/request/b$c;->g:Li8/b;

    .line 362
    iget-object v9, p0, Lcom/qiniu/android/http/request/b$c;->c:Lcom/qiniu/android/http/request/b$d;

    .line 364
    invoke-static/range {v3 .. v9}, Lcom/qiniu/android/http/request/b;->k(Lcom/qiniu/android/http/request/b;Lcom/qiniu/android/http/request/f;Lcom/qiniu/android/http/request/e;ZLi8/c;Li8/b;Lcom/qiniu/android/http/request/b$d;)V

    .line 367
    goto :goto_6

    .line 368
    :cond_b
    move-object v3, v1

    .line 369
    iget-object v1, p0, Lcom/qiniu/android/http/request/b$c;->h:Lcom/qiniu/android/http/request/b;

    .line 371
    iget-object v2, p0, Lcom/qiniu/android/http/request/b$c;->a:Lcom/qiniu/android/http/request/e;

    .line 373
    iget-object v6, p0, Lcom/qiniu/android/http/request/b$c;->c:Lcom/qiniu/android/http/request/b$d;

    .line 375
    move-object v5, p2

    .line 376
    move-object v4, p3

    .line 377
    invoke-static/range {v1 .. v6}, Lcom/qiniu/android/http/request/b;->i(Lcom/qiniu/android/http/request/b;Lcom/qiniu/android/http/request/e;Lcom/qiniu/android/http/e;Lorg/json/JSONObject;Lcom/qiniu/android/http/metrics/c;Lcom/qiniu/android/http/request/b$d;)V

    .line 380
    :goto_6
    return-void
.end method
