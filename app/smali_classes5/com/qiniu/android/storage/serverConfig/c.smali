.class public Lcom/qiniu/android/storage/serverConfig/c;
.super Ljava/lang/Object;
.source "ServerConfigMonitor.java"


# static fields
.field private static final c:Ljava/lang/String;

.field private static final d:Lcom/qiniu/android/storage/serverConfig/c;


# instance fields
.field private a:Z

.field private final b:Lcom/qiniu/android/storage/serverConfig/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "ServerConfig"

    sput-object v0, Lcom/qiniu/android/storage/serverConfig/c;->c:Ljava/lang/String;

    .line 1
    new-instance v0, Lcom/qiniu/android/storage/serverConfig/c;

    .line 3
    invoke-direct {v0}, Lcom/qiniu/android/storage/serverConfig/c;-><init>()V

    .line 6
    sput-object v0, Lcom/qiniu/android/storage/serverConfig/c;->d:Lcom/qiniu/android/storage/serverConfig/c;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/qiniu/android/storage/serverConfig/c;->a:Z

    .line 7
    new-instance v0, Lcom/qiniu/android/storage/serverConfig/b;

    .line 9
    invoke-direct {v0}, Lcom/qiniu/android/storage/serverConfig/b;-><init>()V

    .line 12
    iput-object v0, p0, Lcom/qiniu/android/storage/serverConfig/c;->b:Lcom/qiniu/android/storage/serverConfig/b;

    .line 14
    return-void
.end method

.method static bridge synthetic a(Lcom/qiniu/android/storage/serverConfig/c;)Lcom/qiniu/android/storage/serverConfig/b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/qiniu/android/storage/serverConfig/c;->b:Lcom/qiniu/android/storage/serverConfig/b;

    .line 3
    return-object p0
.end method

.method static bridge synthetic b(Lcom/qiniu/android/storage/serverConfig/c;Lcom/qiniu/android/storage/serverConfig/a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/qiniu/android/storage/serverConfig/c;->g(Lcom/qiniu/android/storage/serverConfig/a;)V

    .line 4
    return-void
.end method

.method static bridge synthetic c(Lcom/qiniu/android/storage/serverConfig/c;Lcom/qiniu/android/storage/serverConfig/e;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/qiniu/android/storage/serverConfig/c;->h(Lcom/qiniu/android/storage/serverConfig/e;)V

    .line 4
    return-void
.end method

.method static bridge synthetic d(Lcom/qiniu/android/storage/serverConfig/c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/qiniu/android/storage/serverConfig/c;->i()V

    .line 4
    return-void
.end method

.method static bridge synthetic e()Lcom/qiniu/android/storage/serverConfig/c;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/qiniu/android/storage/serverConfig/c;->d:Lcom/qiniu/android/storage/serverConfig/c;

    .line 3
    return-object v0
.end method

.method public static declared-synchronized f()V
    .locals 6

    .prologue
    .line 1
    const-class v0, Lcom/qiniu/android/storage/serverConfig/c;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {}, Lcom/qiniu/android/transaction/a;->f()Lcom/qiniu/android/transaction/a;

    .line 7
    move-result-object v1

    .line 8
    const-string v2, "ServerConfig"

    .line 10
    invoke-virtual {v1, v2}, Lcom/qiniu/android/transaction/a;->m(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 17
    move-result v3

    .line 18
    const/4 v4, 0x0

    .line 19
    :goto_0
    if-ge v4, v3, :cond_0

    .line 21
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 24
    move-result-object v5

    .line 25
    add-int/lit8 v4, v4, 0x1

    .line 27
    check-cast v5, Lcom/qiniu/android/transaction/a$b;

    .line 29
    invoke-virtual {v1, v5}, Lcom/qiniu/android/transaction/a;->k(Lcom/qiniu/android/transaction/a$b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception v1

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    monitor-exit v0

    .line 36
    return-void

    .line 37
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    throw v1
.end method

.method private g(Lcom/qiniu/android/storage/serverConfig/a;)V
    .locals 8

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    goto/16 :goto_1

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/qiniu/android/storage/serverConfig/c;->b:Lcom/qiniu/android/storage/serverConfig/b;

    .line 7
    invoke-virtual {v0}, Lcom/qiniu/android/storage/serverConfig/b;->a()Lcom/qiniu/android/storage/serverConfig/a;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1}, Lcom/qiniu/android/storage/serverConfig/a;->e()Lcom/qiniu/android/storage/serverConfig/a$e;

    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v0, :cond_1

    .line 18
    invoke-virtual {v0}, Lcom/qiniu/android/storage/serverConfig/a;->e()Lcom/qiniu/android/storage/serverConfig/a$e;

    .line 21
    move-result-object v3

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    move-object v3, v2

    .line 24
    :goto_0
    if-eqz v1, :cond_2

    .line 26
    if-eqz v3, :cond_2

    .line 28
    invoke-virtual {v1}, Lcom/qiniu/android/storage/serverConfig/a$e;->b()J

    .line 31
    move-result-wide v4

    .line 32
    invoke-virtual {v3}, Lcom/qiniu/android/storage/serverConfig/a$e;->b()J

    .line 35
    move-result-wide v6

    .line 36
    cmp-long v3, v4, v6

    .line 38
    if-lez v3, :cond_2

    .line 40
    invoke-virtual {v1}, Lcom/qiniu/android/storage/serverConfig/a$e;->a()Z

    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_2

    .line 46
    invoke-static {}, Lcom/qiniu/android/common/a;->i()V

    .line 49
    :cond_2
    invoke-virtual {p1}, Lcom/qiniu/android/storage/serverConfig/a;->c()Lcom/qiniu/android/storage/serverConfig/a$b;

    .line 52
    move-result-object v1

    .line 53
    if-eqz v1, :cond_b

    .line 55
    invoke-virtual {v1}, Lcom/qiniu/android/storage/serverConfig/a$b;->d()Ljava/lang/Boolean;

    .line 58
    move-result-object v3

    .line 59
    if-eqz v3, :cond_3

    .line 61
    invoke-static {}, Lcom/qiniu/android/storage/g;->d()Lcom/qiniu/android/storage/g;

    .line 64
    move-result-object v3

    .line 65
    invoke-virtual {v1}, Lcom/qiniu/android/storage/serverConfig/a$b;->d()Ljava/lang/Boolean;

    .line 68
    move-result-object v4

    .line 69
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 72
    move-result v4

    .line 73
    iput-boolean v4, v3, Lcom/qiniu/android/storage/g;->a:Z

    .line 75
    :cond_3
    if-eqz v0, :cond_4

    .line 77
    invoke-virtual {v0}, Lcom/qiniu/android/storage/serverConfig/a;->c()Lcom/qiniu/android/storage/serverConfig/a$b;

    .line 80
    move-result-object v2

    .line 81
    :cond_4
    if-eqz v2, :cond_5

    .line 83
    invoke-virtual {v1}, Lcom/qiniu/android/storage/serverConfig/a$b;->b()J

    .line 86
    move-result-wide v3

    .line 87
    invoke-virtual {v2}, Lcom/qiniu/android/storage/serverConfig/a$b;->b()J

    .line 90
    move-result-wide v5

    .line 91
    cmp-long v0, v3, v5

    .line 93
    if-lez v0, :cond_5

    .line 95
    invoke-virtual {v1}, Lcom/qiniu/android/storage/serverConfig/a$b;->a()Z

    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_5

    .line 101
    :try_start_0
    invoke-static {}, Lcom/qiniu/android/http/dns/g;->o()Lcom/qiniu/android/http/dns/g;

    .line 104
    move-result-object v0

    .line 105
    invoke-virtual {v0}, Lcom/qiniu/android/http/dns/g;->f()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 108
    :catch_0
    :cond_5
    invoke-virtual {v1}, Lcom/qiniu/android/storage/serverConfig/a$b;->e()Lcom/qiniu/android/storage/serverConfig/a$f;

    .line 111
    move-result-object v0

    .line 112
    if-eqz v0, :cond_8

    .line 114
    invoke-virtual {v0}, Lcom/qiniu/android/storage/serverConfig/a$f;->a()Ljava/lang/Boolean;

    .line 117
    move-result-object v2

    .line 118
    if-eqz v2, :cond_6

    .line 120
    invoke-static {}, Lcom/qiniu/android/storage/g;->d()Lcom/qiniu/android/storage/g;

    .line 123
    move-result-object v2

    .line 124
    invoke-virtual {v0}, Lcom/qiniu/android/storage/serverConfig/a$f;->a()Ljava/lang/Boolean;

    .line 127
    move-result-object v3

    .line 128
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 131
    move-result v3

    .line 132
    iput-boolean v3, v2, Lcom/qiniu/android/storage/g;->h:Z

    .line 134
    :cond_6
    invoke-virtual {v0}, Lcom/qiniu/android/storage/serverConfig/a$f;->b()Lcom/qiniu/android/storage/serverConfig/a$c;

    .line 137
    move-result-object v2

    .line 138
    if-eqz v2, :cond_7

    .line 140
    invoke-virtual {v2}, Lcom/qiniu/android/storage/serverConfig/a$c;->a()Z

    .line 143
    move-result v3

    .line 144
    if-eqz v3, :cond_7

    .line 146
    invoke-virtual {v2}, Lcom/qiniu/android/storage/serverConfig/a$c;->b()[Ljava/lang/String;

    .line 149
    move-result-object v2

    .line 150
    sput-object v2, Lcom/qiniu/android/storage/g;->u:[Ljava/lang/String;

    .line 152
    :cond_7
    invoke-virtual {v0}, Lcom/qiniu/android/storage/serverConfig/a$f;->c()Lcom/qiniu/android/storage/serverConfig/a$c;

    .line 155
    move-result-object v0

    .line 156
    if-eqz v0, :cond_8

    .line 158
    invoke-virtual {v0}, Lcom/qiniu/android/storage/serverConfig/a$c;->a()Z

    .line 161
    move-result v2

    .line 162
    if-eqz v2, :cond_8

    .line 164
    invoke-virtual {v0}, Lcom/qiniu/android/storage/serverConfig/a$c;->b()[Ljava/lang/String;

    .line 167
    move-result-object v0

    .line 168
    sput-object v0, Lcom/qiniu/android/storage/g;->v:[Ljava/lang/String;

    .line 170
    :cond_8
    invoke-virtual {v1}, Lcom/qiniu/android/storage/serverConfig/a$b;->c()Lcom/qiniu/android/storage/serverConfig/a$d;

    .line 173
    move-result-object v0

    .line 174
    if-eqz v0, :cond_b

    .line 176
    invoke-virtual {v0}, Lcom/qiniu/android/storage/serverConfig/a$d;->a()Ljava/lang/Boolean;

    .line 179
    move-result-object v1

    .line 180
    if-eqz v1, :cond_9

    .line 182
    invoke-static {}, Lcom/qiniu/android/storage/g;->d()Lcom/qiniu/android/storage/g;

    .line 185
    move-result-object v1

    .line 186
    invoke-virtual {v0}, Lcom/qiniu/android/storage/serverConfig/a$d;->a()Ljava/lang/Boolean;

    .line 189
    move-result-object v2

    .line 190
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 193
    move-result v2

    .line 194
    iput-boolean v2, v1, Lcom/qiniu/android/storage/g;->k:Z

    .line 196
    :cond_9
    invoke-virtual {v0}, Lcom/qiniu/android/storage/serverConfig/a$d;->b()Lcom/qiniu/android/storage/serverConfig/a$c;

    .line 199
    move-result-object v1

    .line 200
    if-eqz v1, :cond_a

    .line 202
    invoke-virtual {v1}, Lcom/qiniu/android/storage/serverConfig/a$c;->a()Z

    .line 205
    move-result v2

    .line 206
    if-eqz v2, :cond_a

    .line 208
    invoke-virtual {v1}, Lcom/qiniu/android/storage/serverConfig/a$c;->b()[Ljava/lang/String;

    .line 211
    move-result-object v1

    .line 212
    sput-object v1, Lcom/qiniu/android/storage/g;->w:[Ljava/lang/String;

    .line 214
    :cond_a
    invoke-virtual {v0}, Lcom/qiniu/android/storage/serverConfig/a$d;->c()Lcom/qiniu/android/storage/serverConfig/a$c;

    .line 217
    move-result-object v0

    .line 218
    if-eqz v0, :cond_b

    .line 220
    invoke-virtual {v0}, Lcom/qiniu/android/storage/serverConfig/a$c;->a()Z

    .line 223
    move-result v1

    .line 224
    if-eqz v1, :cond_b

    .line 226
    invoke-virtual {v0}, Lcom/qiniu/android/storage/serverConfig/a$c;->b()[Ljava/lang/String;

    .line 229
    move-result-object v0

    .line 230
    sput-object v0, Lcom/qiniu/android/storage/g;->x:[Ljava/lang/String;

    .line 232
    :cond_b
    invoke-virtual {p1}, Lcom/qiniu/android/storage/serverConfig/a;->b()Lcom/qiniu/android/storage/serverConfig/a$a;

    .line 235
    move-result-object p1

    .line 236
    if-eqz p1, :cond_e

    .line 238
    invoke-virtual {p1}, Lcom/qiniu/android/storage/serverConfig/a$a;->a()Ljava/lang/Boolean;

    .line 241
    move-result-object v0

    .line 242
    if-eqz v0, :cond_c

    .line 244
    invoke-static {}, Lcom/qiniu/android/storage/g;->d()Lcom/qiniu/android/storage/g;

    .line 247
    move-result-object v0

    .line 248
    invoke-virtual {p1}, Lcom/qiniu/android/storage/serverConfig/a$a;->a()Ljava/lang/Boolean;

    .line 251
    move-result-object v1

    .line 252
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 255
    move-result v1

    .line 256
    iput-boolean v1, v0, Lcom/qiniu/android/storage/g;->r:Z

    .line 258
    :cond_c
    invoke-virtual {p1}, Lcom/qiniu/android/storage/serverConfig/a$a;->c()Ljava/lang/Integer;

    .line 261
    move-result-object v0

    .line 262
    if-eqz v0, :cond_d

    .line 264
    invoke-static {}, Lcom/qiniu/android/storage/g;->d()Lcom/qiniu/android/storage/g;

    .line 267
    move-result-object v0

    .line 268
    invoke-virtual {p1}, Lcom/qiniu/android/storage/serverConfig/a$a;->c()Ljava/lang/Integer;

    .line 271
    move-result-object v1

    .line 272
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 275
    move-result v1

    .line 276
    iput v1, v0, Lcom/qiniu/android/storage/g;->q:I

    .line 278
    :cond_d
    invoke-virtual {p1}, Lcom/qiniu/android/storage/serverConfig/a$a;->d()[Ljava/lang/String;

    .line 281
    move-result-object v0

    .line 282
    invoke-virtual {p1}, Lcom/qiniu/android/storage/serverConfig/a$a;->b()Ljava/lang/Boolean;

    .line 285
    move-result-object p1

    .line 286
    if-eqz p1, :cond_e

    .line 288
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 291
    move-result p1

    .line 292
    if-eqz p1, :cond_e

    .line 294
    if-eqz v0, :cond_e

    .line 296
    array-length p1, v0

    .line 297
    if-lez p1, :cond_e

    .line 299
    sput-object v0, Lcom/qiniu/android/storage/g;->y:[Ljava/lang/String;

    .line 301
    :cond_e
    :goto_1
    return-void
.end method

.method private h(Lcom/qiniu/android/storage/serverConfig/e;)V
    .locals 2

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p1}, Lcom/qiniu/android/storage/serverConfig/e;->d()Ljava/lang/Boolean;

    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_1

    .line 10
    invoke-static {}, Lcom/qiniu/android/storage/g;->d()Lcom/qiniu/android/storage/g;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p1}, Lcom/qiniu/android/storage/serverConfig/e;->d()Ljava/lang/Boolean;

    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    move-result v1

    .line 22
    iput-boolean v1, v0, Lcom/qiniu/android/storage/g;->r:Z

    .line 24
    :cond_1
    invoke-virtual {p1}, Lcom/qiniu/android/storage/serverConfig/e;->b()Ljava/lang/Boolean;

    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_2

    .line 30
    invoke-static {}, Lcom/qiniu/android/storage/g;->d()Lcom/qiniu/android/storage/g;

    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p1}, Lcom/qiniu/android/storage/serverConfig/e;->b()Ljava/lang/Boolean;

    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 41
    move-result p1

    .line 42
    iput-boolean p1, v0, Lcom/qiniu/android/storage/g;->s:Z

    .line 44
    :cond_2
    :goto_0
    return-void
.end method

.method private i()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/qiniu/android/storage/serverConfig/c;->a:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/qiniu/android/storage/serverConfig/c;->b:Lcom/qiniu/android/storage/serverConfig/b;

    .line 8
    invoke-virtual {v0}, Lcom/qiniu/android/storage/serverConfig/b;->a()Lcom/qiniu/android/storage/serverConfig/a;

    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_2

    .line 14
    invoke-virtual {v0}, Lcom/qiniu/android/storage/serverConfig/a;->f()Z

    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-direct {p0, v0}, Lcom/qiniu/android/storage/serverConfig/c;->g(Lcom/qiniu/android/storage/serverConfig/a;)V

    .line 24
    goto :goto_1

    .line 25
    :cond_2
    :goto_0
    new-instance v0, Lcom/qiniu/android/storage/serverConfig/c$b;

    .line 27
    invoke-direct {v0, p0}, Lcom/qiniu/android/storage/serverConfig/c$b;-><init>(Lcom/qiniu/android/storage/serverConfig/c;)V

    .line 30
    invoke-static {v0}, Lcom/qiniu/android/storage/serverConfig/d;->g(Lcom/qiniu/android/storage/serverConfig/d$c;)V

    .line 33
    :goto_1
    iget-object v0, p0, Lcom/qiniu/android/storage/serverConfig/c;->b:Lcom/qiniu/android/storage/serverConfig/b;

    .line 35
    invoke-virtual {v0}, Lcom/qiniu/android/storage/serverConfig/b;->b()Lcom/qiniu/android/storage/serverConfig/e;

    .line 38
    move-result-object v0

    .line 39
    if-eqz v0, :cond_4

    .line 41
    invoke-virtual {v0}, Lcom/qiniu/android/storage/serverConfig/e;->e()Z

    .line 44
    move-result v1

    .line 45
    if-nez v1, :cond_3

    .line 47
    goto :goto_2

    .line 48
    :cond_3
    invoke-direct {p0, v0}, Lcom/qiniu/android/storage/serverConfig/c;->h(Lcom/qiniu/android/storage/serverConfig/e;)V

    .line 51
    return-void

    .line 52
    :cond_4
    :goto_2
    new-instance v0, Lcom/qiniu/android/storage/serverConfig/c$c;

    .line 54
    invoke-direct {v0, p0}, Lcom/qiniu/android/storage/serverConfig/c$c;-><init>(Lcom/qiniu/android/storage/serverConfig/c;)V

    .line 57
    invoke-static {v0}, Lcom/qiniu/android/storage/serverConfig/d;->h(Lcom/qiniu/android/storage/serverConfig/d$d;)V

    .line 60
    return-void
.end method

.method public static j()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/qiniu/android/storage/serverConfig/c;->d:Lcom/qiniu/android/storage/serverConfig/c;

    .line 3
    iget-object v0, v0, Lcom/qiniu/android/storage/serverConfig/c;->b:Lcom/qiniu/android/storage/serverConfig/b;

    .line 5
    invoke-virtual {v0}, Lcom/qiniu/android/storage/serverConfig/b;->c()V

    .line 8
    return-void
.end method

.method public static k(Z)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/qiniu/android/storage/serverConfig/c;->d:Lcom/qiniu/android/storage/serverConfig/c;

    .line 3
    iput-boolean p0, v0, Lcom/qiniu/android/storage/serverConfig/c;->a:Z

    .line 5
    return-void
.end method

.method public static l([Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/qiniu/android/storage/serverConfig/d;->i([Ljava/lang/String;)V

    .line 4
    return-void
.end method

.method public static m(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/qiniu/android/storage/serverConfig/d;->j(Ljava/lang/String;)V

    .line 4
    return-void
.end method

.method public static declared-synchronized n()V
    .locals 7

    .prologue
    .line 1
    const-class v0, Lcom/qiniu/android/storage/serverConfig/c;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/qiniu/android/storage/serverConfig/c;->d:Lcom/qiniu/android/storage/serverConfig/c;

    .line 6
    iget-boolean v1, v1, Lcom/qiniu/android/storage/serverConfig/c;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    if-nez v1, :cond_0

    .line 10
    monitor-exit v0

    .line 11
    return-void

    .line 12
    :cond_0
    :try_start_1
    invoke-static {}, Lcom/qiniu/android/transaction/a;->f()Lcom/qiniu/android/transaction/a;

    .line 15
    move-result-object v1

    .line 16
    const-string v2, "ServerConfig"

    .line 18
    invoke-virtual {v1, v2}, Lcom/qiniu/android/transaction/a;->e(Ljava/lang/String;)Z

    .line 21
    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    if-eqz v2, :cond_1

    .line 24
    monitor-exit v0

    .line 25
    return-void

    .line 26
    :cond_1
    :try_start_2
    new-instance v2, Ljava/util/Random;

    .line 28
    invoke-direct {v2}, Ljava/util/Random;-><init>()V

    .line 31
    const/16 v3, 0xf0

    .line 33
    invoke-virtual {v2, v3}, Ljava/util/Random;->nextInt(I)I

    .line 36
    move-result v2

    .line 37
    add-int/lit8 v2, v2, 0x78

    .line 39
    new-instance v3, Lcom/qiniu/android/transaction/a$b;

    .line 41
    const-string v4, "ServerConfig"

    .line 43
    new-instance v5, Lcom/qiniu/android/storage/serverConfig/c$a;

    .line 45
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 48
    const/4 v6, 0x0

    .line 49
    invoke-direct {v3, v4, v6, v2, v5}, Lcom/qiniu/android/transaction/a$b;-><init>(Ljava/lang/String;IILjava/lang/Runnable;)V

    .line 52
    invoke-virtual {v1, v3}, Lcom/qiniu/android/transaction/a;->b(Lcom/qiniu/android/transaction/a$b;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 55
    monitor-exit v0

    .line 56
    return-void

    .line 57
    :catchall_0
    move-exception v1

    .line 58
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 59
    throw v1
.end method
