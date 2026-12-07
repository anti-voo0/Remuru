.class final Lcom/loc/ca$a;
.super Lcom/loc/cu;
.source "OfflineLocManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/loc/ca;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "a"
.end annotation


# instance fields
.field private a:I

.field private b:Landroid/content/Context;

.field private c:Lcom/loc/bz;


# direct methods
.method constructor <init>(Landroid/content/Context;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/loc/cu;-><init>()V

    iput-object p1, p0, Lcom/loc/ca$a;->b:Landroid/content/Context;

    iput p2, p0, Lcom/loc/ca$a;->a:I

    return-void
.end method

.method constructor <init>(Landroid/content/Context;Lcom/loc/bz;)V
    .locals 1

    .prologue
    .line 2
    const/4 v0, 0x1

    invoke-direct {p0, p1, v0}, Lcom/loc/ca$a;-><init>(Landroid/content/Context;I)V

    iput-object p2, p0, Lcom/loc/ca$a;->c:Lcom/loc/bz;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 25

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    iget v0, v1, Lcom/loc/ca$a;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v0, v2, :cond_1

    .line 8
    :try_start_0
    const-class v2, Lcom/loc/ca;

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
    invoke-static {}, Lcom/loc/ca;->a()Ljava/lang/ref/WeakReference;

    .line 22
    move-result-object v3

    .line 23
    invoke-static {v3}, Lcom/loc/cd;->a(Ljava/lang/ref/WeakReference;)Lcom/loc/bx;

    .line 26
    move-result-object v5

    .line 27
    iget-object v4, v1, Lcom/loc/ca$a;->b:Landroid/content/Context;

    .line 29
    sget-object v6, Lcom/loc/au;->i:Ljava/lang/String;

    .line 31
    sget v7, Lcom/loc/ca;->a:I

    .line 33
    const-string v9, "6"

    .line 35
    const/high16 v8, 0x200000

    .line 37
    invoke-static/range {v4 .. v9}, Lcom/loc/cd;->a(Landroid/content/Context;Lcom/loc/bx;Ljava/lang/String;IILjava/lang/String;)V

    .line 40
    iget-object v3, v5, Lcom/loc/bx;->e:Lcom/loc/bi;

    .line 42
    if-nez v3, :cond_0

    .line 44
    new-instance v3, Lcom/loc/bh;

    .line 46
    new-instance v4, Lcom/loc/bj;

    .line 48
    new-instance v6, Lcom/loc/bk;

    .line 50
    new-instance v7, Lcom/loc/bj;

    .line 52
    invoke-direct {v7}, Lcom/loc/bj;-><init>()V

    .line 55
    invoke-direct {v6, v7}, Lcom/loc/bk;-><init>(Lcom/loc/bi;)V

    .line 58
    invoke-direct {v4, v6}, Lcom/loc/bj;-><init>(Lcom/loc/bi;)V

    .line 61
    invoke-direct {v3, v4}, Lcom/loc/bh;-><init>(Lcom/loc/bi;)V

    .line 64
    iput-object v3, v5, Lcom/loc/bx;->e:Lcom/loc/bi;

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
    iget-object v3, v1, Lcom/loc/ca$a;->c:Lcom/loc/bz;

    .line 71
    invoke-virtual {v3}, Lcom/loc/bz;->a()[B

    .line 74
    move-result-object v3

    .line 75
    invoke-static {v0, v3, v5}, Lcom/loc/by;->a(Ljava/lang/String;[BLcom/loc/bx;)V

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
    invoke-static {v0, v2, v3}, Lcom/loc/aw;->b(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 90
    return-void

    .line 91
    :cond_1
    const/4 v2, 0x2

    .line 92
    if-ne v0, v2, :cond_4

    .line 94
    :try_start_3
    invoke-static {}, Lcom/loc/ca;->a()Ljava/lang/ref/WeakReference;

    .line 97
    move-result-object v0

    .line 98
    invoke-static {v0}, Lcom/loc/cd;->a(Ljava/lang/ref/WeakReference;)Lcom/loc/bx;

    .line 101
    move-result-object v3

    .line 102
    iget-object v2, v1, Lcom/loc/ca$a;->b:Landroid/content/Context;

    .line 104
    sget-object v4, Lcom/loc/au;->i:Ljava/lang/String;

    .line 106
    sget v5, Lcom/loc/ca;->a:I

    .line 108
    const-string v7, "6"

    .line 110
    const/high16 v6, 0x200000

    .line 112
    invoke-static/range {v2 .. v7}, Lcom/loc/cd;->a(Landroid/content/Context;Lcom/loc/bx;Ljava/lang/String;IILjava/lang/String;)V

    .line 115
    const v0, 0xdbba00

    .line 118
    iput v0, v3, Lcom/loc/bx;->h:I

    .line 120
    iget-object v0, v3, Lcom/loc/bx;->g:Lcom/loc/ck;

    .line 122
    if-nez v0, :cond_2

    .line 124
    new-instance v7, Lcom/loc/bh;

    .line 126
    new-instance v0, Lcom/loc/bj;

    .line 128
    new-instance v2, Lcom/loc/bk;

    .line 130
    invoke-direct {v2}, Lcom/loc/bk;-><init>()V

    .line 133
    invoke-direct {v0, v2}, Lcom/loc/bj;-><init>(Lcom/loc/bi;)V

    .line 136
    invoke-direct {v7, v0}, Lcom/loc/bh;-><init>(Lcom/loc/bi;)V

    .line 139
    new-instance v0, Lcom/loc/ch;

    .line 141
    new-instance v4, Lcom/loc/cg;

    .line 143
    iget-object v5, v1, Lcom/loc/ca$a;->b:Landroid/content/Context;

    .line 145
    new-instance v6, Lcom/loc/cl;

    .line 147
    invoke-direct {v6}, Lcom/loc/cl;-><init>()V

    .line 150
    new-instance v8, Ljava/lang/String;

    .line 152
    invoke-static {}, Lcom/loc/ah;->a()[B

    .line 155
    move-result-object v2

    .line 156
    invoke-direct {v8, v2}, Ljava/lang/String;-><init>([B)V

    .line 159
    iget-object v2, v1, Lcom/loc/ca$a;->b:Landroid/content/Context;

    .line 161
    invoke-static {v2}, Lcom/loc/m;->f(Landroid/content/Context;)Ljava/lang/String;

    .line 164
    move-result-object v9

    .line 165
    invoke-static {}, Lcom/loc/p;->k()Ljava/lang/String;

    .line 168
    move-result-object v10

    .line 169
    invoke-static {}, Lcom/loc/p;->h()Ljava/lang/String;

    .line 172
    move-result-object v11

    .line 173
    iget-object v2, v1, Lcom/loc/ca$a;->b:Landroid/content/Context;

    .line 175
    invoke-static {v2}, Lcom/loc/p;->f(Landroid/content/Context;)Ljava/lang/String;

    .line 178
    move-result-object v12

    .line 179
    invoke-static {}, Lcom/loc/p;->a()Ljava/lang/String;

    .line 182
    move-result-object v13

    .line 183
    sget-object v14, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 185
    sget-object v15, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 187
    invoke-static {}, Lcom/loc/p;->n()Ljava/lang/String;

    .line 190
    move-result-object v16

    .line 191
    iget-object v2, v1, Lcom/loc/ca$a;->b:Landroid/content/Context;

    .line 193
    invoke-static {v2}, Lcom/loc/m;->c(Landroid/content/Context;)Ljava/lang/String;

    .line 196
    move-result-object v17

    .line 197
    sget-object v18, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 199
    iget-object v2, v1, Lcom/loc/ca$a;->b:Landroid/content/Context;

    .line 201
    invoke-static {v2}, Lcom/loc/m;->d(Landroid/content/Context;)Ljava/lang/String;

    .line 204
    move-result-object v19

    .line 205
    iget-object v2, v1, Lcom/loc/ca$a;->b:Landroid/content/Context;

    .line 207
    invoke-static {v2}, Lcom/loc/m;->b(Landroid/content/Context;)Ljava/lang/String;

    .line 210
    move-result-object v20

    .line 211
    iget-object v2, v1, Lcom/loc/ca$a;->b:Landroid/content/Context;

    .line 213
    invoke-static {v2}, Lcom/loc/p;->e(Landroid/content/Context;)Ljava/lang/String;

    .line 216
    move-result-object v21

    .line 217
    iget-object v2, v1, Lcom/loc/ca$a;->b:Landroid/content/Context;

    .line 219
    invoke-static {v2}, Lcom/loc/p;->a(Landroid/content/Context;)Ljava/lang/String;

    .line 222
    move-result-object v22

    .line 223
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 225
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 228
    move-result-object v23

    .line 229
    iget-object v2, v1, Lcom/loc/ca$a;->b:Landroid/content/Context;

    .line 231
    invoke-static {v2}, Lcom/loc/ad;->a(Landroid/content/Context;)Lcom/loc/ad;

    .line 234
    move-result-object v2

    .line 235
    invoke-virtual {v2}, Lcom/loc/ad;->a()Ljava/lang/String;

    .line 238
    move-result-object v24

    .line 239
    filled-new-array/range {v9 .. v24}, [Ljava/lang/Object;

    .line 242
    move-result-object v9

    .line 243
    invoke-direct/range {v4 .. v9}, Lcom/loc/cg;-><init>(Landroid/content/Context;Lcom/loc/ck;Lcom/loc/bi;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 246
    invoke-direct {v0, v4}, Lcom/loc/ch;-><init>(Lcom/loc/ck;)V

    .line 249
    iput-object v0, v3, Lcom/loc/bx;->g:Lcom/loc/ck;

    .line 251
    goto :goto_2

    .line 252
    :catchall_2
    move-exception v0

    .line 253
    goto :goto_3

    .line 254
    :cond_2
    :goto_2
    iget-object v0, v3, Lcom/loc/bx;->i:Ljava/lang/String;

    .line 256
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 259
    move-result v0

    .line 260
    if-eqz v0, :cond_3

    .line 262
    const-string v0, "fKey"

    .line 264
    iput-object v0, v3, Lcom/loc/bx;->i:Ljava/lang/String;

    .line 266
    :cond_3
    new-instance v0, Lcom/loc/cp;

    .line 268
    iget-object v5, v1, Lcom/loc/ca$a;->b:Landroid/content/Context;

    .line 270
    iget v2, v3, Lcom/loc/bx;->h:I

    .line 272
    iget-object v11, v3, Lcom/loc/bx;->i:Ljava/lang/String;

    .line 274
    new-instance v4, Lcom/loc/cn;

    .line 276
    sget-boolean v6, Lcom/loc/ca;->b:Z

    .line 278
    invoke-static {}, Lcom/loc/ca;->b()I

    .line 281
    move-result v7

    .line 282
    mul-int/lit16 v7, v7, 0x400

    .line 284
    sget v8, Lcom/loc/ca;->c:I

    .line 286
    mul-int/lit16 v8, v8, 0x400

    .line 288
    const-string v9, "offLocKey"

    .line 290
    sget v10, Lcom/loc/ca;->d:I

    .line 292
    mul-int/lit16 v10, v10, 0x400

    .line 294
    invoke-direct/range {v4 .. v10}, Lcom/loc/cn;-><init>(Landroid/content/Context;ZIILjava/lang/String;I)V

    .line 297
    invoke-direct {v0, v5, v2, v11, v4}, Lcom/loc/cp;-><init>(Landroid/content/Context;ILjava/lang/String;Lcom/loc/cq;)V

    .line 300
    iput-object v0, v3, Lcom/loc/bx;->f:Lcom/loc/cq;

    .line 302
    invoke-static {v3}, Lcom/loc/by;->a(Lcom/loc/bx;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 305
    return-void

    .line 306
    :goto_3
    const-string v2, "ofm"

    .line 308
    const-string v3, "uold"

    .line 310
    invoke-static {v0, v2, v3}, Lcom/loc/aw;->b(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 313
    :cond_4
    return-void
.end method
