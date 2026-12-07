.class final Lcom/loc/cc$a;
.super Lcom/loc/cu;
.source "StatisticsManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/loc/cc;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "a"
.end annotation


# static fields
.field static a:I = 0x1

.field static b:I = 0x2

.field static c:I = 0x3


# instance fields
.field private d:Landroid/content/Context;

.field private f:Lcom/loc/cb;

.field private g:I

.field private h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/loc/cb;",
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
    invoke-direct {p0}, Lcom/loc/cu;-><init>()V

    iput-object p1, p0, Lcom/loc/cc$a;->d:Landroid/content/Context;

    iput p2, p0, Lcom/loc/cc$a;->g:I

    return-void
.end method

.method constructor <init>(Landroid/content/Context;ILcom/loc/cb;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1, p2}, Lcom/loc/cc$a;-><init>(Landroid/content/Context;I)V

    iput-object p3, p0, Lcom/loc/cc$a;->f:Lcom/loc/cb;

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
            "Lcom/loc/cb;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 3
    invoke-direct {p0, p1, p2}, Lcom/loc/cc$a;-><init>(Landroid/content/Context;I)V

    iput-object p3, p0, Lcom/loc/cc$a;->h:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 13

    .prologue
    .line 1
    iget v0, p0, Lcom/loc/cc$a;->g:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_3

    .line 6
    :try_start_0
    iget-object v0, p0, Lcom/loc/cc$a;->d:Landroid/content/Context;

    .line 8
    if-eqz v0, :cond_f

    .line 10
    iget-object v0, p0, Lcom/loc/cc$a;->f:Lcom/loc/cb;

    .line 12
    if-nez v0, :cond_0

    .line 14
    goto/16 :goto_b

    .line 16
    :cond_0
    const-class v1, Lcom/loc/cc;

    .line 18
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 19
    :try_start_1
    iget-object v0, p0, Lcom/loc/cc$a;->d:Landroid/content/Context;

    .line 21
    if-eqz v0, :cond_2

    .line 23
    iget-object v2, p0, Lcom/loc/cc$a;->f:Lcom/loc/cb;

    .line 25
    if-nez v2, :cond_1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-virtual {v2}, Lcom/loc/cb;->a()[B

    .line 31
    move-result-object v2

    .line 32
    invoke-static {v0, v2}, Lcom/loc/cc;->a(Landroid/content/Context;[B)V

    .line 35
    :cond_2
    :goto_0
    monitor-exit v1

    .line 36
    return-void

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    :try_start_2
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 40
    :catchall_1
    move-exception v0

    .line 41
    const-string v1, "stm"

    .line 43
    const-string v2, "as"

    .line 45
    :goto_1
    invoke-static {v0, v1, v2}, Lcom/loc/aw;->b(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    return-void

    .line 49
    :cond_3
    const/4 v1, 0x2

    .line 50
    if-ne v0, v1, :cond_a

    .line 52
    :try_start_3
    const-class v1, Lcom/loc/cc;

    .line 54
    monitor-enter v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_9

    .line 55
    :try_start_4
    iget-object v0, p0, Lcom/loc/cc$a;->h:Ljava/util/List;

    .line 57
    if-eqz v0, :cond_9

    .line 59
    iget-object v0, p0, Lcom/loc/cc$a;->d:Landroid/content/Context;

    .line 61
    if-nez v0, :cond_4

    .line 63
    goto :goto_7

    .line 64
    :cond_4
    const/4 v0, 0x0

    .line 65
    new-array v2, v0, [B
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 67
    const/4 v3, 0x0

    .line 68
    :try_start_5
    new-instance v4, Ljava/io/ByteArrayOutputStream;

    .line 70
    invoke-direct {v4}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 73
    :try_start_6
    iget-object v0, p0, Lcom/loc/cc$a;->h:Ljava/util/List;

    .line 75
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 78
    move-result-object v0

    .line 79
    :cond_5
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    move-result v3

    .line 83
    if-eqz v3, :cond_6

    .line 85
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    move-result-object v3

    .line 89
    check-cast v3, Lcom/loc/cb;

    .line 91
    if-eqz v3, :cond_5

    .line 93
    invoke-virtual {v3}, Lcom/loc/cb;->a()[B

    .line 96
    move-result-object v3

    .line 97
    invoke-virtual {v4, v3}, Ljava/io/OutputStream;->write([B)V

    .line 100
    goto :goto_2

    .line 101
    :catchall_2
    move-exception v0

    .line 102
    move-object v3, v4

    .line 103
    goto :goto_4

    .line 104
    :cond_6
    invoke-virtual {v4}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 107
    move-result-object v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 108
    :try_start_7
    invoke-virtual {v4}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 111
    goto :goto_5

    .line 112
    :catchall_3
    move-exception v0

    .line 113
    :goto_3
    :try_start_8
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 116
    goto :goto_5

    .line 117
    :catchall_4
    move-exception v0

    .line 118
    goto :goto_8

    .line 119
    :catchall_5
    move-exception v0

    .line 120
    :goto_4
    :try_start_9
    const-string v4, "stm"

    .line 122
    const-string v5, "aStB"

    .line 124
    invoke-static {v0, v4, v5}, Lcom/loc/aw;->b(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    .line 127
    if-eqz v3, :cond_7

    .line 129
    :try_start_a
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_6

    .line 132
    goto :goto_5

    .line 133
    :catchall_6
    move-exception v0

    .line 134
    goto :goto_3

    .line 135
    :cond_7
    :goto_5
    :try_start_b
    iget-object v0, p0, Lcom/loc/cc$a;->d:Landroid/content/Context;

    .line 137
    invoke-static {v0, v2}, Lcom/loc/cc;->a(Landroid/content/Context;[B)V

    .line 140
    monitor-exit v1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 141
    goto/16 :goto_b

    .line 143
    :catchall_7
    move-exception v0

    .line 144
    move-object v2, v0

    .line 145
    if-eqz v3, :cond_8

    .line 147
    :try_start_c
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_8

    .line 150
    goto :goto_6

    .line 151
    :catchall_8
    move-exception v0

    .line 152
    :try_start_d
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 155
    :cond_8
    :goto_6
    throw v2

    .line 156
    :cond_9
    :goto_7
    monitor-exit v1

    .line 157
    return-void

    .line 158
    :goto_8
    monitor-exit v1
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_4

    .line 159
    :try_start_e
    throw v0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_9

    .line 160
    :catchall_9
    move-exception v0

    .line 161
    const-string v1, "stm"

    .line 163
    const-string v2, "apb"

    .line 165
    goto :goto_1

    .line 166
    :cond_a
    const/4 v1, 0x3

    .line 167
    if-ne v0, v1, :cond_f

    .line 169
    :try_start_f
    iget-object v0, p0, Lcom/loc/cc$a;->d:Landroid/content/Context;

    .line 171
    if-nez v0, :cond_b

    .line 173
    goto/16 :goto_b

    .line 175
    :cond_b
    invoke-static {}, Lcom/loc/cc;->a()Ljava/lang/ref/WeakReference;

    .line 178
    move-result-object v0

    .line 179
    invoke-static {v0}, Lcom/loc/cd;->a(Ljava/lang/ref/WeakReference;)Lcom/loc/bx;

    .line 182
    move-result-object v2

    .line 183
    iget-object v1, p0, Lcom/loc/cc$a;->d:Landroid/content/Context;

    .line 185
    sget-object v3, Lcom/loc/au;->h:Ljava/lang/String;

    .line 187
    const-string v6, "2"

    .line 189
    const/16 v4, 0x3e8

    .line 191
    const v5, 0x4b000

    .line 194
    invoke-static/range {v1 .. v6}, Lcom/loc/cd;->a(Landroid/content/Context;Lcom/loc/bx;Ljava/lang/String;IILjava/lang/String;)V

    .line 197
    iget-object v0, v2, Lcom/loc/bx;->g:Lcom/loc/ck;

    .line 199
    if-nez v0, :cond_c

    .line 201
    new-instance v0, Lcom/loc/ce;

    .line 203
    new-instance v1, Lcom/loc/ci;

    .line 205
    iget-object v3, p0, Lcom/loc/cc$a;->d:Landroid/content/Context;

    .line 207
    new-instance v4, Lcom/loc/cf;

    .line 209
    new-instance v5, Lcom/loc/cj;

    .line 211
    new-instance v6, Lcom/loc/cl;

    .line 213
    invoke-direct {v6}, Lcom/loc/cl;-><init>()V

    .line 216
    invoke-direct {v5, v6}, Lcom/loc/cj;-><init>(Lcom/loc/ck;)V

    .line 219
    invoke-direct {v4, v5}, Lcom/loc/cf;-><init>(Lcom/loc/ck;)V

    .line 222
    invoke-direct {v1, v3, v4}, Lcom/loc/ci;-><init>(Landroid/content/Context;Lcom/loc/ck;)V

    .line 225
    invoke-direct {v0, v1}, Lcom/loc/ce;-><init>(Lcom/loc/ck;)V

    .line 228
    iput-object v0, v2, Lcom/loc/bx;->g:Lcom/loc/ck;

    .line 230
    goto :goto_9

    .line 231
    :catchall_a
    move-exception v0

    .line 232
    goto :goto_a

    .line 233
    :cond_c
    :goto_9
    const v0, 0x36ee80

    .line 236
    iput v0, v2, Lcom/loc/bx;->h:I

    .line 238
    iget-object v0, v2, Lcom/loc/bx;->i:Ljava/lang/String;

    .line 240
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 243
    move-result v0

    .line 244
    if-eqz v0, :cond_d

    .line 246
    const-string v0, "cKey"

    .line 248
    iput-object v0, v2, Lcom/loc/bx;->i:Ljava/lang/String;

    .line 250
    :cond_d
    iget-object v0, v2, Lcom/loc/bx;->f:Lcom/loc/cq;

    .line 252
    if-nez v0, :cond_e

    .line 254
    new-instance v0, Lcom/loc/cp;

    .line 256
    iget-object v4, p0, Lcom/loc/cc$a;->d:Landroid/content/Context;

    .line 258
    iget v1, v2, Lcom/loc/bx;->h:I

    .line 260
    iget-object v10, v2, Lcom/loc/bx;->i:Ljava/lang/String;

    .line 262
    new-instance v11, Lcom/loc/cm;

    .line 264
    iget-object v12, v2, Lcom/loc/bx;->a:Ljava/lang/String;

    .line 266
    new-instance v3, Lcom/loc/cn;

    .line 268
    sget-boolean v5, Lcom/loc/cc;->a:Z

    .line 270
    invoke-static {}, Lcom/loc/cc;->b()I

    .line 273
    move-result v6

    .line 274
    mul-int/lit16 v6, v6, 0x400

    .line 276
    sget v7, Lcom/loc/cc;->b:I

    .line 278
    mul-int/lit16 v7, v7, 0x400

    .line 280
    const-string v8, "staticUpdate"

    .line 282
    invoke-static {}, Lcom/loc/cc;->c()I

    .line 285
    move-result v9

    .line 286
    mul-int/lit16 v9, v9, 0x400

    .line 288
    invoke-direct/range {v3 .. v9}, Lcom/loc/cn;-><init>(Landroid/content/Context;ZIILjava/lang/String;I)V

    .line 291
    invoke-direct {v11, v12, v3}, Lcom/loc/cm;-><init>(Ljava/lang/String;Lcom/loc/cq;)V

    .line 294
    invoke-direct {v0, v4, v1, v10, v11}, Lcom/loc/cp;-><init>(Landroid/content/Context;ILjava/lang/String;Lcom/loc/cq;)V

    .line 297
    iput-object v0, v2, Lcom/loc/bx;->f:Lcom/loc/cq;

    .line 299
    :cond_e
    invoke-static {v2}, Lcom/loc/by;->a(Lcom/loc/bx;)I
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_a

    .line 302
    return-void

    .line 303
    :goto_a
    const-string v1, "stm"

    .line 305
    const-string v2, "usd"

    .line 307
    invoke-static {v0, v1, v2}, Lcom/loc/aw;->b(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 310
    :cond_f
    :goto_b
    return-void
.end method
