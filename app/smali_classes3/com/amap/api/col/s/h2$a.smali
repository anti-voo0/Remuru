.class final Lcom/amap/api/col/s/h2$a;
.super Ljava/lang/Object;
.source "OfflineLocManager.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/amap/api/col/s/h2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "a"
.end annotation


# instance fields
.field private a:I

.field private b:Landroid/content/Context;

.field private c:Lcom/amap/api/col/s/g2;


# direct methods
.method constructor <init>(Landroid/content/Context;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/amap/api/col/s/h2$a;->b:Landroid/content/Context;

    .line 6
    const/4 p1, 0x2

    .line 7
    iput p1, p0, Lcom/amap/api/col/s/h2$a;->a:I

    .line 9
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 21

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    iget v0, v1, Lcom/amap/api/col/s/h2$a;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v0, v2, :cond_1

    .line 8
    :try_start_0
    const-class v2, Lcom/amap/api/col/s/h2;

    .line 10
    monitor-enter v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 11
    :try_start_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 14
    move-result-wide v3

    .line 15
    invoke-static {v3, v4}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 18
    move-result-object v0

    .line 19
    invoke-static {}, Lcom/amap/api/col/s/h2;->a()Ljava/lang/ref/WeakReference;

    .line 22
    move-result-object v3

    .line 23
    invoke-static {v3}, Lcom/amap/api/col/s/k2;->a(Ljava/lang/ref/WeakReference;)Lcom/amap/api/col/s/e2;

    .line 26
    move-result-object v5

    .line 27
    iget-object v4, v1, Lcom/amap/api/col/s/h2$a;->b:Landroid/content/Context;

    .line 29
    sget-object v6, Lcom/amap/api/col/s/g1;->i:Ljava/lang/String;

    .line 31
    sget v7, Lcom/amap/api/col/s/h2;->a:I

    .line 33
    const-string v9, "6"

    .line 35
    const/high16 v8, 0x200000

    .line 37
    invoke-static/range {v4 .. v9}, Lcom/amap/api/col/s/k2;->c(Landroid/content/Context;Lcom/amap/api/col/s/e2;Ljava/lang/String;IILjava/lang/String;)V

    .line 40
    iget-object v3, v5, Lcom/amap/api/col/s/e2;->e:Lcom/amap/api/col/s/p1;

    .line 42
    if-nez v3, :cond_0

    .line 44
    new-instance v3, Lcom/amap/api/col/s/o1;

    .line 46
    new-instance v4, Lcom/amap/api/col/s/q1;

    .line 48
    new-instance v6, Lcom/amap/api/col/s/r1;

    .line 50
    new-instance v7, Lcom/amap/api/col/s/q1;

    .line 52
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 55
    invoke-direct {v6, v7}, Lcom/amap/api/col/s/p1;-><init>(Lcom/amap/api/col/s/p1;)V

    .line 58
    invoke-direct {v4, v6}, Lcom/amap/api/col/s/p1;-><init>(Lcom/amap/api/col/s/p1;)V

    .line 61
    invoke-direct {v3, v4}, Lcom/amap/api/col/s/p1;-><init>(Lcom/amap/api/col/s/p1;)V

    .line 64
    iput-object v3, v5, Lcom/amap/api/col/s/e2;->e:Lcom/amap/api/col/s/p1;

    .line 66
    goto :goto_0

    .line 67
    :catchall_0
    move-exception v0

    .line 68
    goto :goto_1

    .line 69
    :cond_0
    :goto_0
    iget-object v3, v1, Lcom/amap/api/col/s/h2$a;->c:Lcom/amap/api/col/s/g2;

    .line 71
    invoke-virtual {v3}, Lcom/amap/api/col/s/g2;->b()[B

    .line 74
    move-result-object v3

    .line 75
    invoke-static {v0, v3, v5}, Lcom/amap/api/col/s/f2;->c(Ljava/lang/String;[BLcom/amap/api/col/s/e2;)V

    .line 78
    monitor-exit v2

    .line 79
    return-void

    .line 80
    :goto_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 81
    :try_start_2
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 82
    :catchall_1
    move-exception v0

    .line 83
    const-string v2, "ofm"

    .line 85
    const-string v3, "aple"

    .line 87
    invoke-static {v0, v2, v3}, Lcom/amap/api/col/s/i1;->o(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 90
    return-void

    .line 91
    :cond_1
    const/4 v2, 0x2

    .line 92
    if-ne v0, v2, :cond_4

    .line 94
    :try_start_3
    invoke-static {}, Lcom/amap/api/col/s/h2;->a()Ljava/lang/ref/WeakReference;

    .line 97
    move-result-object v0

    .line 98
    invoke-static {v0}, Lcom/amap/api/col/s/k2;->a(Ljava/lang/ref/WeakReference;)Lcom/amap/api/col/s/e2;

    .line 101
    move-result-object v3

    .line 102
    iget-object v2, v1, Lcom/amap/api/col/s/h2$a;->b:Landroid/content/Context;

    .line 104
    sget-object v4, Lcom/amap/api/col/s/g1;->i:Ljava/lang/String;

    .line 106
    sget v5, Lcom/amap/api/col/s/h2;->a:I

    .line 108
    const-string v7, "6"

    .line 110
    const/high16 v6, 0x200000

    .line 112
    invoke-static/range {v2 .. v7}, Lcom/amap/api/col/s/k2;->c(Landroid/content/Context;Lcom/amap/api/col/s/e2;Ljava/lang/String;IILjava/lang/String;)V

    .line 115
    const v0, 0xdbba00

    .line 118
    iput v0, v3, Lcom/amap/api/col/s/e2;->h:I

    .line 120
    iget-object v0, v3, Lcom/amap/api/col/s/e2;->g:Lcom/amap/api/col/s/r2;

    .line 122
    if-nez v0, :cond_2

    .line 124
    new-instance v7, Lcom/amap/api/col/s/o1;

    .line 126
    new-instance v0, Lcom/amap/api/col/s/q1;

    .line 128
    new-instance v2, Lcom/amap/api/col/s/r1;

    .line 130
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 133
    invoke-direct {v0, v2}, Lcom/amap/api/col/s/p1;-><init>(Lcom/amap/api/col/s/p1;)V

    .line 136
    invoke-direct {v7, v0}, Lcom/amap/api/col/s/p1;-><init>(Lcom/amap/api/col/s/p1;)V

    .line 139
    new-instance v0, Lcom/amap/api/col/s/o2;

    .line 141
    new-instance v4, Lcom/amap/api/col/s/n2;

    .line 143
    iget-object v5, v1, Lcom/amap/api/col/s/h2$a;->b:Landroid/content/Context;

    .line 145
    new-instance v6, Lcom/amap/api/col/s/s2;

    .line 147
    invoke-direct {v6}, Lcom/amap/api/col/s/r2;-><init>()V

    .line 150
    new-instance v8, Ljava/lang/String;

    .line 152
    const/16 v2, 0xa

    .line 154
    invoke-static {v2}, Lcom/amap/api/col/s/e1;->c(I)[B

    .line 157
    move-result-object v2

    .line 158
    invoke-direct {v8, v2}, Ljava/lang/String;-><init>([B)V

    .line 161
    iget-object v2, v1, Lcom/amap/api/col/s/h2$a;->b:Landroid/content/Context;

    .line 163
    invoke-static {v2}, Lcom/amap/api/col/s/k0;->i(Landroid/content/Context;)Ljava/lang/String;

    .line 166
    move-result-object v9

    .line 167
    iget-object v2, v1, Lcom/amap/api/col/s/h2$a;->b:Landroid/content/Context;

    .line 169
    invoke-static {v2}, Lcom/amap/api/col/s/o0;->V(Landroid/content/Context;)Ljava/lang/String;

    .line 172
    move-result-object v10

    .line 173
    iget-object v2, v1, Lcom/amap/api/col/s/h2$a;->b:Landroid/content/Context;

    .line 175
    invoke-static {v2}, Lcom/amap/api/col/s/o0;->O(Landroid/content/Context;)Ljava/lang/String;

    .line 178
    move-result-object v11

    .line 179
    iget-object v2, v1, Lcom/amap/api/col/s/h2$a;->b:Landroid/content/Context;

    .line 181
    invoke-static {v2}, Lcom/amap/api/col/s/o0;->J(Landroid/content/Context;)Ljava/lang/String;

    .line 184
    move-result-object v12

    .line 185
    invoke-static {}, Lcom/amap/api/col/s/o0;->o()Ljava/lang/String;

    .line 188
    move-result-object v13

    .line 189
    sget-object v14, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 191
    sget-object v15, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 193
    iget-object v2, v1, Lcom/amap/api/col/s/h2$a;->b:Landroid/content/Context;

    .line 195
    invoke-static {v2}, Lcom/amap/api/col/s/o0;->X(Landroid/content/Context;)Ljava/lang/String;

    .line 198
    move-result-object v16

    .line 199
    iget-object v2, v1, Lcom/amap/api/col/s/h2$a;->b:Landroid/content/Context;

    .line 201
    invoke-static {v2}, Lcom/amap/api/col/s/k0;->f(Landroid/content/Context;)Ljava/lang/String;

    .line 204
    move-result-object v17

    .line 205
    sget-object v18, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 207
    iget-object v2, v1, Lcom/amap/api/col/s/h2$a;->b:Landroid/content/Context;

    .line 209
    invoke-static {v2}, Lcom/amap/api/col/s/k0;->g(Landroid/content/Context;)Ljava/lang/String;

    .line 212
    move-result-object v19

    .line 213
    iget-object v2, v1, Lcom/amap/api/col/s/h2$a;->b:Landroid/content/Context;

    .line 215
    invoke-static {v2}, Lcom/amap/api/col/s/k0;->d(Landroid/content/Context;)Ljava/lang/String;

    .line 218
    move-result-object v20

    .line 219
    filled-new-array/range {v9 .. v20}, [Ljava/lang/Object;

    .line 222
    move-result-object v9

    .line 223
    invoke-direct/range {v4 .. v9}, Lcom/amap/api/col/s/n2;-><init>(Landroid/content/Context;Lcom/amap/api/col/s/r2;Lcom/amap/api/col/s/p1;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 226
    invoke-direct {v0, v4}, Lcom/amap/api/col/s/o2;-><init>(Lcom/amap/api/col/s/r2;)V

    .line 229
    iput-object v0, v3, Lcom/amap/api/col/s/e2;->g:Lcom/amap/api/col/s/r2;

    .line 231
    goto :goto_2

    .line 232
    :catchall_2
    move-exception v0

    .line 233
    goto :goto_3

    .line 234
    :cond_2
    :goto_2
    iget-object v0, v3, Lcom/amap/api/col/s/e2;->i:Ljava/lang/String;

    .line 236
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 239
    move-result v0

    .line 240
    if-eqz v0, :cond_3

    .line 242
    const-string v0, "fKey"

    .line 244
    iput-object v0, v3, Lcom/amap/api/col/s/e2;->i:Ljava/lang/String;

    .line 246
    :cond_3
    new-instance v0, Lcom/amap/api/col/s/w2;

    .line 248
    iget-object v5, v1, Lcom/amap/api/col/s/h2$a;->b:Landroid/content/Context;

    .line 250
    iget v2, v3, Lcom/amap/api/col/s/e2;->h:I

    .line 252
    iget-object v11, v3, Lcom/amap/api/col/s/e2;->i:Ljava/lang/String;

    .line 254
    new-instance v4, Lcom/amap/api/col/s/u2;

    .line 256
    sget-boolean v6, Lcom/amap/api/col/s/h2;->b:Z

    .line 258
    invoke-static {}, Lcom/amap/api/col/s/h2;->c()I

    .line 261
    move-result v7

    .line 262
    mul-int/lit16 v7, v7, 0x400

    .line 264
    sget v8, Lcom/amap/api/col/s/h2;->d:I

    .line 266
    mul-int/lit16 v8, v8, 0x400

    .line 268
    const-string v9, "offLocKey"

    .line 270
    sget v10, Lcom/amap/api/col/s/h2;->f:I

    .line 272
    mul-int/lit16 v10, v10, 0x400

    .line 274
    invoke-direct/range {v4 .. v10}, Lcom/amap/api/col/s/u2;-><init>(Landroid/content/Context;ZIILjava/lang/String;I)V

    .line 277
    invoke-direct {v0, v5, v2, v11, v4}, Lcom/amap/api/col/s/w2;-><init>(Landroid/content/Context;ILjava/lang/String;Lcom/amap/api/col/s/x2;)V

    .line 280
    iput-object v0, v3, Lcom/amap/api/col/s/e2;->f:Lcom/amap/api/col/s/x2;

    .line 282
    invoke-static {v3}, Lcom/amap/api/col/s/f2;->a(Lcom/amap/api/col/s/e2;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 285
    return-void

    .line 286
    :goto_3
    const-string v2, "ofm"

    .line 288
    const-string v3, "uold"

    .line 290
    invoke-static {v0, v2, v3}, Lcom/amap/api/col/s/i1;->o(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 293
    :cond_4
    return-void
.end method
