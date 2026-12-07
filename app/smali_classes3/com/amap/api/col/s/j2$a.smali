.class final Lcom/amap/api/col/s/j2$a;
.super Ljava/lang/Object;
.source "StatisticsManager.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/amap/api/col/s/j2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "a"
.end annotation


# static fields
.field static e:I = 0x1

.field static f:I = 0x2

.field static g:I = 0x3


# instance fields
.field private a:Landroid/content/Context;

.field private b:Lcom/amap/api/col/s/i2;

.field private c:I

.field private d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/amap/api/col/s/i2;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method constructor <init>(Landroid/content/Context;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/amap/api/col/s/j2$a;->a:Landroid/content/Context;

    .line 3
    iput p2, p0, Lcom/amap/api/col/s/j2$a;->c:I

    return-void
.end method

.method constructor <init>(Landroid/content/Context;ILcom/amap/api/col/s/i2;)V
    .locals 0

    .prologue
    .line 6
    invoke-direct {p0, p1, p2}, Lcom/amap/api/col/s/j2$a;-><init>(Landroid/content/Context;I)V

    .line 7
    iput-object p3, p0, Lcom/amap/api/col/s/j2$a;->b:Lcom/amap/api/col/s/i2;

    return-void
.end method

.method constructor <init>(Landroid/content/Context;ILjava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "I",
            "Ljava/util/List<",
            "Lcom/amap/api/col/s/i2;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 4
    invoke-direct {p0, p1, p2}, Lcom/amap/api/col/s/j2$a;-><init>(Landroid/content/Context;I)V

    .line 5
    iput-object p3, p0, Lcom/amap/api/col/s/j2$a;->d:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 13

    .prologue
    .line 1
    iget v0, p0, Lcom/amap/api/col/s/j2$a;->c:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_3

    .line 6
    :try_start_0
    iget-object v0, p0, Lcom/amap/api/col/s/j2$a;->a:Landroid/content/Context;

    .line 8
    if-eqz v0, :cond_f

    .line 10
    iget-object v0, p0, Lcom/amap/api/col/s/j2$a;->b:Lcom/amap/api/col/s/i2;

    .line 12
    if-nez v0, :cond_0

    .line 14
    goto/16 :goto_b

    .line 16
    :cond_0
    const-class v1, Lcom/amap/api/col/s/j2;

    .line 18
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 19
    :try_start_1
    iget-object v0, p0, Lcom/amap/api/col/s/j2$a;->a:Landroid/content/Context;

    .line 21
    if-eqz v0, :cond_2

    .line 23
    iget-object v2, p0, Lcom/amap/api/col/s/j2$a;->b:Lcom/amap/api/col/s/i2;

    .line 25
    if-nez v2, :cond_1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-virtual {v2}, Lcom/amap/api/col/s/i2;->b()[B

    .line 31
    move-result-object v2

    .line 32
    invoke-static {v0, v2}, Lcom/amap/api/col/s/j2;->c(Landroid/content/Context;[B)V

    .line 35
    monitor-exit v1

    .line 36
    return-void

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    :goto_0
    monitor-exit v1

    .line 40
    return-void

    .line 41
    :goto_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    :try_start_2
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 43
    :catchall_1
    move-exception v0

    .line 44
    const-string v1, "stm"

    .line 46
    const-string v2, "as"

    .line 48
    invoke-static {v0, v1, v2}, Lcom/amap/api/col/s/i1;->o(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    return-void

    .line 52
    :cond_3
    const/4 v1, 0x2

    .line 53
    if-ne v0, v1, :cond_a

    .line 55
    :try_start_3
    const-class v1, Lcom/amap/api/col/s/j2;

    .line 57
    monitor-enter v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_9

    .line 58
    :try_start_4
    iget-object v0, p0, Lcom/amap/api/col/s/j2$a;->d:Ljava/util/List;

    .line 60
    if-eqz v0, :cond_9

    .line 62
    iget-object v0, p0, Lcom/amap/api/col/s/j2$a;->a:Landroid/content/Context;

    .line 64
    if-nez v0, :cond_4

    .line 66
    goto :goto_7

    .line 67
    :cond_4
    const/4 v0, 0x0

    .line 68
    new-array v2, v0, [B
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 70
    const/4 v3, 0x0

    .line 71
    :try_start_5
    new-instance v4, Ljava/io/ByteArrayOutputStream;

    .line 73
    invoke-direct {v4}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 76
    :try_start_6
    iget-object v0, p0, Lcom/amap/api/col/s/j2$a;->d:Ljava/util/List;

    .line 78
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 81
    move-result-object v0

    .line 82
    :cond_5
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 85
    move-result v3

    .line 86
    if-eqz v3, :cond_6

    .line 88
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 91
    move-result-object v3

    .line 92
    check-cast v3, Lcom/amap/api/col/s/i2;

    .line 94
    if-eqz v3, :cond_5

    .line 96
    invoke-virtual {v3}, Lcom/amap/api/col/s/i2;->b()[B

    .line 99
    move-result-object v3

    .line 100
    invoke-virtual {v4, v3}, Ljava/io/OutputStream;->write([B)V

    .line 103
    goto :goto_2

    .line 104
    :catchall_2
    move-exception v0

    .line 105
    move-object v3, v4

    .line 106
    goto :goto_4

    .line 107
    :cond_6
    invoke-virtual {v4}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 110
    move-result-object v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 111
    :try_start_7
    invoke-virtual {v4}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 114
    goto :goto_5

    .line 115
    :catchall_3
    move-exception v0

    .line 116
    :goto_3
    :try_start_8
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 119
    goto :goto_5

    .line 120
    :catchall_4
    move-exception v0

    .line 121
    goto :goto_8

    .line 122
    :catchall_5
    move-exception v0

    .line 123
    :goto_4
    :try_start_9
    const-string v4, "stm"

    .line 125
    const-string v5, "aStB"

    .line 127
    invoke-static {v0, v4, v5}, Lcom/amap/api/col/s/i1;->o(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    .line 130
    if-eqz v3, :cond_7

    .line 132
    :try_start_a
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_6

    .line 135
    goto :goto_5

    .line 136
    :catchall_6
    move-exception v0

    .line 137
    goto :goto_3

    .line 138
    :cond_7
    :goto_5
    :try_start_b
    iget-object v0, p0, Lcom/amap/api/col/s/j2$a;->a:Landroid/content/Context;

    .line 140
    invoke-static {v0, v2}, Lcom/amap/api/col/s/j2;->c(Landroid/content/Context;[B)V

    .line 143
    monitor-exit v1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 144
    goto/16 :goto_b

    .line 146
    :catchall_7
    move-exception v0

    .line 147
    move-object v2, v0

    .line 148
    if-eqz v3, :cond_8

    .line 150
    :try_start_c
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_8

    .line 153
    goto :goto_6

    .line 154
    :catchall_8
    move-exception v0

    .line 155
    :try_start_d
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 158
    :cond_8
    :goto_6
    throw v2

    .line 159
    :cond_9
    :goto_7
    monitor-exit v1

    .line 160
    return-void

    .line 161
    :goto_8
    monitor-exit v1
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_4

    .line 162
    :try_start_e
    throw v0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_9

    .line 163
    :catchall_9
    move-exception v0

    .line 164
    const-string v1, "stm"

    .line 166
    const-string v2, "apb"

    .line 168
    invoke-static {v0, v1, v2}, Lcom/amap/api/col/s/i1;->o(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 171
    return-void

    .line 172
    :cond_a
    const/4 v1, 0x3

    .line 173
    if-ne v0, v1, :cond_f

    .line 175
    :try_start_f
    iget-object v0, p0, Lcom/amap/api/col/s/j2$a;->a:Landroid/content/Context;

    .line 177
    if-nez v0, :cond_b

    .line 179
    goto/16 :goto_b

    .line 181
    :cond_b
    invoke-static {}, Lcom/amap/api/col/s/j2;->a()Ljava/lang/ref/WeakReference;

    .line 184
    move-result-object v0

    .line 185
    invoke-static {v0}, Lcom/amap/api/col/s/k2;->a(Ljava/lang/ref/WeakReference;)Lcom/amap/api/col/s/e2;

    .line 188
    move-result-object v2

    .line 189
    iget-object v1, p0, Lcom/amap/api/col/s/j2$a;->a:Landroid/content/Context;

    .line 191
    sget-object v3, Lcom/amap/api/col/s/g1;->h:Ljava/lang/String;

    .line 193
    const-string v6, "2"

    .line 195
    const/16 v4, 0x3e8

    .line 197
    const v5, 0x4b000

    .line 200
    invoke-static/range {v1 .. v6}, Lcom/amap/api/col/s/k2;->c(Landroid/content/Context;Lcom/amap/api/col/s/e2;Ljava/lang/String;IILjava/lang/String;)V

    .line 203
    iget-object v0, v2, Lcom/amap/api/col/s/e2;->g:Lcom/amap/api/col/s/r2;

    .line 205
    if-nez v0, :cond_c

    .line 207
    new-instance v0, Lcom/amap/api/col/s/l2;

    .line 209
    new-instance v1, Lcom/amap/api/col/s/p2;

    .line 211
    iget-object v3, p0, Lcom/amap/api/col/s/j2$a;->a:Landroid/content/Context;

    .line 213
    new-instance v4, Lcom/amap/api/col/s/m2;

    .line 215
    new-instance v5, Lcom/amap/api/col/s/q2;

    .line 217
    new-instance v6, Lcom/amap/api/col/s/s2;

    .line 219
    invoke-direct {v6}, Lcom/amap/api/col/s/r2;-><init>()V

    .line 222
    invoke-direct {v5, v6}, Lcom/amap/api/col/s/r2;-><init>(Lcom/amap/api/col/s/r2;)V

    .line 225
    invoke-direct {v4, v5}, Lcom/amap/api/col/s/m2;-><init>(Lcom/amap/api/col/s/r2;)V

    .line 228
    invoke-direct {v1, v3, v4}, Lcom/amap/api/col/s/p2;-><init>(Landroid/content/Context;Lcom/amap/api/col/s/r2;)V

    .line 231
    invoke-direct {v0, v1}, Lcom/amap/api/col/s/l2;-><init>(Lcom/amap/api/col/s/r2;)V

    .line 234
    iput-object v0, v2, Lcom/amap/api/col/s/e2;->g:Lcom/amap/api/col/s/r2;

    .line 236
    goto :goto_9

    .line 237
    :catchall_a
    move-exception v0

    .line 238
    goto :goto_a

    .line 239
    :cond_c
    :goto_9
    const v0, 0x36ee80

    .line 242
    iput v0, v2, Lcom/amap/api/col/s/e2;->h:I

    .line 244
    iget-object v0, v2, Lcom/amap/api/col/s/e2;->i:Ljava/lang/String;

    .line 246
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 249
    move-result v0

    .line 250
    if-eqz v0, :cond_d

    .line 252
    const-string v0, "cKey"

    .line 254
    iput-object v0, v2, Lcom/amap/api/col/s/e2;->i:Ljava/lang/String;

    .line 256
    :cond_d
    iget-object v0, v2, Lcom/amap/api/col/s/e2;->f:Lcom/amap/api/col/s/x2;

    .line 258
    if-nez v0, :cond_e

    .line 260
    new-instance v0, Lcom/amap/api/col/s/w2;

    .line 262
    iget-object v4, p0, Lcom/amap/api/col/s/j2$a;->a:Landroid/content/Context;

    .line 264
    iget v1, v2, Lcom/amap/api/col/s/e2;->h:I

    .line 266
    iget-object v10, v2, Lcom/amap/api/col/s/e2;->i:Ljava/lang/String;

    .line 268
    new-instance v11, Lcom/amap/api/col/s/t2;

    .line 270
    iget-object v12, v2, Lcom/amap/api/col/s/e2;->a:Ljava/lang/String;

    .line 272
    new-instance v3, Lcom/amap/api/col/s/u2;

    .line 274
    sget-boolean v5, Lcom/amap/api/col/s/j2;->a:Z

    .line 276
    invoke-static {}, Lcom/amap/api/col/s/j2;->f()I

    .line 279
    move-result v6

    .line 280
    mul-int/lit16 v6, v6, 0x400

    .line 282
    sget v7, Lcom/amap/api/col/s/j2;->b:I

    .line 284
    mul-int/lit16 v7, v7, 0x400

    .line 286
    const-string v8, "staticUpdate"

    .line 288
    invoke-static {}, Lcom/amap/api/col/s/j2;->g()I

    .line 291
    move-result v9

    .line 292
    mul-int/lit16 v9, v9, 0x400

    .line 294
    invoke-direct/range {v3 .. v9}, Lcom/amap/api/col/s/u2;-><init>(Landroid/content/Context;ZIILjava/lang/String;I)V

    .line 297
    invoke-direct {v11, v12, v3}, Lcom/amap/api/col/s/t2;-><init>(Ljava/lang/String;Lcom/amap/api/col/s/x2;)V

    .line 300
    invoke-direct {v0, v4, v1, v10, v11}, Lcom/amap/api/col/s/w2;-><init>(Landroid/content/Context;ILjava/lang/String;Lcom/amap/api/col/s/x2;)V

    .line 303
    iput-object v0, v2, Lcom/amap/api/col/s/e2;->f:Lcom/amap/api/col/s/x2;

    .line 305
    :cond_e
    invoke-static {v2}, Lcom/amap/api/col/s/f2;->a(Lcom/amap/api/col/s/e2;)I
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_a

    .line 308
    return-void

    .line 309
    :goto_a
    const-string v1, "stm"

    .line 311
    const-string v2, "usd"

    .line 313
    invoke-static {v0, v1, v2}, Lcom/amap/api/col/s/i1;->o(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 316
    :cond_f
    :goto_b
    return-void
.end method
