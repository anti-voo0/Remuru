.class public Lcom/qiniu/resumableio/d;
.super Ljava/lang/Object;
.source "ResumableIO.java"


# static fields
.field private static c:I

.field static d:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Lcom/qiniu/utils/d;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field a:Lcom/qiniu/resumableio/c;

.field private b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 6
    sput-object v0, Lcom/qiniu/resumableio/d;->d:Ljava/util/HashMap;

    .line 8
    return-void
.end method

.method public constructor <init>(Lcom/qiniu/resumableio/c;)V
    .locals 1

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/high16 v0, 0x400000

    .line 5
    iput v0, p0, Lcom/qiniu/resumableio/d;->b:I

    .line 6
    iput-object p1, p0, Lcom/qiniu/resumableio/d;->a:Lcom/qiniu/resumableio/c;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/high16 v0, 0x400000

    .line 2
    iput v0, p0, Lcom/qiniu/resumableio/d;->b:I

    .line 3
    new-instance v0, Lcom/qiniu/resumableio/c;

    invoke-static {}, Lcom/qiniu/auth/b;->h()Lorg/apache/http/client/HttpClient;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Lcom/qiniu/resumableio/c;-><init>(Lorg/apache/http/client/HttpClient;Ljava/lang/String;)V

    iput-object v0, p0, Lcom/qiniu/resumableio/d;->a:Lcom/qiniu/resumableio/c;

    return-void
.end method

.method static synthetic a(Lcom/qiniu/resumableio/d;Ljava/lang/Integer;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/qiniu/resumableio/d;->l(Ljava/lang/Integer;)V

    .line 4
    return-void
.end method

.method public static b(Ljava/lang/String;)Lcom/qiniu/resumableio/d;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/qiniu/resumableio/d;

    .line 3
    new-instance v1, Lcom/qiniu/resumableio/c;

    .line 5
    invoke-static {}, Lcom/qiniu/auth/b;->h()Lorg/apache/http/client/HttpClient;

    .line 8
    move-result-object v2

    .line 9
    invoke-direct {v1, v2, p0}, Lcom/qiniu/resumableio/c;-><init>(Lorg/apache/http/client/HttpClient;Ljava/lang/String;)V

    .line 12
    invoke-direct {v0, v1}, Lcom/qiniu/resumableio/d;-><init>(Lcom/qiniu/resumableio/c;)V

    .line 15
    return-object v0
.end method

.method private declared-synchronized c(Lcom/qiniu/utils/d;)Ljava/lang/Integer;
    .locals 2

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcom/qiniu/resumableio/d;->d:Ljava/util/HashMap;

    .line 4
    sget v1, Lcom/qiniu/resumableio/d;->c:I

    .line 6
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    sget p1, Lcom/qiniu/resumableio/d;->c:I

    .line 15
    add-int/lit8 v0, p1, 0x1

    .line 17
    sput v0, Lcom/qiniu/resumableio/d;->c:I

    .line 19
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    monitor-exit p0

    .line 24
    return-object p1

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public static e(Ljava/lang/String;Ljava/lang/String;Lcom/qiniu/utils/f;Lcom/qiniu/resumableio/a;Lcom/qiniu/auth/d;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/qiniu/resumableio/d;->b(Ljava/lang/String;)Lcom/qiniu/resumableio/d;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/qiniu/resumableio/d;->d(Ljava/lang/String;Lcom/qiniu/utils/f;Lcom/qiniu/resumableio/a;Lcom/qiniu/auth/d;)I

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method private f(Ljava/lang/String;Lcom/qiniu/utils/f;Lcom/qiniu/resumableio/a;Lcom/qiniu/auth/d;)I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/qiniu/resumableio/d$a;

    .line 3
    invoke-direct {v0, p0, p2, p4}, Lcom/qiniu/resumableio/d$a;-><init>(Lcom/qiniu/resumableio/d;Lcom/qiniu/utils/f;Lcom/qiniu/auth/d;)V

    .line 6
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/qiniu/resumableio/d;->d(Ljava/lang/String;Lcom/qiniu/utils/f;Lcom/qiniu/resumableio/a;Lcom/qiniu/auth/d;)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public static g(Ljava/lang/String;Ljava/lang/String;Lcom/qiniu/utils/f;Lcom/qiniu/resumableio/a;Lcom/qiniu/auth/d;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/qiniu/resumableio/d;->b(Ljava/lang/String;)Lcom/qiniu/resumableio/d;

    .line 4
    invoke-static {p0, p1, p2, p3, p4}, Lcom/qiniu/resumableio/d;->g(Ljava/lang/String;Ljava/lang/String;Lcom/qiniu/utils/f;Lcom/qiniu/resumableio/a;Lcom/qiniu/auth/d;)I

    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public static i(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Lcom/qiniu/resumableio/a;Lcom/qiniu/auth/d;)I
    .locals 1

    .prologue
    .line 1
    invoke-static {p1}, Lcom/qiniu/resumableio/d;->b(Ljava/lang/String;)Lcom/qiniu/resumableio/d;

    .line 4
    move-result-object p1

    .line 5
    move-object v0, p1

    .line 6
    move-object p1, p0

    .line 7
    move-object p0, v0

    .line 8
    invoke-virtual/range {p0 .. p5}, Lcom/qiniu/resumableio/d;->h(Landroid/content/Context;Ljava/lang/String;Landroid/net/Uri;Lcom/qiniu/resumableio/a;Lcom/qiniu/auth/d;)I

    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public static k(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;Lcom/qiniu/resumableio/a;Lcom/qiniu/auth/d;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/qiniu/resumableio/d;->b(Ljava/lang/String;)Lcom/qiniu/resumableio/d;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/qiniu/resumableio/d;->j(Ljava/lang/String;Ljava/io/File;Lcom/qiniu/resumableio/a;Lcom/qiniu/auth/d;)I

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method private declared-synchronized l(Ljava/lang/Integer;)V
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcom/qiniu/resumableio/d;->d:Ljava/util/HashMap;

    .line 4
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    monitor-exit p0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 11
    throw p1
.end method

.method public static declared-synchronized m(I)V
    .locals 3

    .prologue
    .line 1
    const-class v0, Lcom/qiniu/resumableio/d;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/qiniu/resumableio/d;->d:Ljava/util/HashMap;

    .line 6
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Lcom/qiniu/utils/d;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    if-nez v1, :cond_0

    .line 18
    monitor-exit v0

    .line 19
    return-void

    .line 20
    :cond_0
    const/4 v2, 0x1

    .line 21
    :try_start_1
    invoke-interface {v1, v2}, Lcom/qiniu/utils/d;->cancel(Z)Z

    .line 24
    sget-object v1, Lcom/qiniu/resumableio/d;->d:Ljava/util/HashMap;

    .line 26
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {v1, p0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    monitor-exit v0

    .line 34
    return-void

    .line 35
    :catchall_0
    move-exception p0

    .line 36
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 37
    throw p0
.end method


# virtual methods
.method public d(Ljava/lang/String;Lcom/qiniu/utils/f;Lcom/qiniu/resumableio/a;Lcom/qiniu/auth/d;)I
    .locals 19

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v2, p3

    .line 5
    const/4 v15, 0x0

    .line 6
    const/4 v6, 0x1

    .line 7
    invoke-virtual/range {p2 .. p2}, Lcom/qiniu/utils/f;->h()J

    .line 10
    move-result-wide v3

    .line 11
    iget v0, v1, Lcom/qiniu/resumableio/d;->b:I

    .line 13
    int-to-long v7, v0

    .line 14
    add-long/2addr v3, v7

    .line 15
    const-wide/16 v9, 0x1

    .line 17
    sub-long/2addr v3, v9

    .line 18
    div-long/2addr v3, v7

    .line 19
    long-to-int v10, v3

    .line 20
    iget-object v0, v2, Lcom/qiniu/resumableio/a;->b:[Lcom/qiniu/resumableio/b;

    .line 22
    if-nez v0, :cond_0

    .line 24
    new-array v0, v10, [Lcom/qiniu/resumableio/b;

    .line 26
    iput-object v0, v2, Lcom/qiniu/resumableio/a;->b:[Lcom/qiniu/resumableio/b;

    .line 28
    :cond_0
    invoke-virtual/range {p2 .. p2}, Lcom/qiniu/utils/f;->h()J

    .line 31
    move-result-wide v3

    .line 32
    iput-wide v3, v2, Lcom/qiniu/resumableio/a;->e:J

    .line 34
    new-array v9, v6, [I

    .line 36
    aput v15, v9, v15

    .line 38
    new-array v11, v10, [J

    .line 40
    const/4 v0, 0x2

    .line 41
    new-array v0, v0, [I

    .line 43
    aput v6, v0, v6

    .line 45
    aput v10, v0, v15

    .line 47
    const-class v3, Lcom/qiniu/utils/d;

    .line 49
    invoke-static {v3, v0}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 52
    move-result-object v0

    .line 53
    move-object v12, v0

    .line 54
    check-cast v12, [[Lcom/qiniu/utils/d;

    .line 56
    new-array v3, v6, [Z

    .line 58
    aput-boolean v15, v3, v15

    .line 60
    new-instance v0, Lcom/qiniu/resumableio/d$b;

    .line 62
    move-object/from16 v4, p4

    .line 64
    move-object v5, v2

    .line 65
    move-object v2, v12

    .line 66
    invoke-direct/range {v0 .. v5}, Lcom/qiniu/resumableio/d$b;-><init>(Lcom/qiniu/resumableio/d;[[Lcom/qiniu/utils/d;[ZLcom/qiniu/auth/d;Lcom/qiniu/resumableio/a;)V

    .line 69
    move-object v2, v5

    .line 70
    invoke-direct {v1, v0}, Lcom/qiniu/resumableio/d;->c(Lcom/qiniu/utils/d;)Ljava/lang/Integer;

    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 77
    move-result v4

    .line 78
    move v0, v15

    .line 79
    :goto_0
    if-ge v0, v10, :cond_4

    .line 81
    iget-object v5, v2, Lcom/qiniu/resumableio/a;->b:[Lcom/qiniu/resumableio/b;

    .line 83
    aget-object v7, v5, v0

    .line 85
    if-eqz v7, :cond_1

    .line 87
    iget v8, v7, Lcom/qiniu/resumableio/b;->e:I

    .line 89
    int-to-long v13, v8

    .line 90
    aput-wide v13, v11, v0

    .line 92
    iget v8, v1, Lcom/qiniu/resumableio/d;->b:I

    .line 94
    move/from16 v16, v6

    .line 96
    move-object/from16 v17, v7

    .line 98
    int-to-long v6, v8

    .line 99
    cmp-long v6, v13, v6

    .line 101
    if-nez v6, :cond_2

    .line 103
    aget v5, v9, v15

    .line 105
    add-int/lit8 v5, v5, 0x1

    .line 107
    aput v5, v9, v15

    .line 109
    move v13, v0

    .line 110
    move-object v8, v3

    .line 111
    move v7, v4

    .line 112
    move/from16 v18, v16

    .line 114
    goto :goto_1

    .line 115
    :cond_1
    move/from16 v16, v6

    .line 117
    move-object/from16 v17, v7

    .line 119
    :cond_2
    if-nez v17, :cond_3

    .line 121
    new-instance v6, Lcom/qiniu/resumableio/b;

    .line 123
    invoke-direct {v6}, Lcom/qiniu/resumableio/b;-><init>()V

    .line 126
    aput-object v6, v5, v0

    .line 128
    :cond_3
    iget v6, v1, Lcom/qiniu/resumableio/d;->b:I

    .line 130
    mul-int/2addr v6, v0

    .line 131
    int-to-long v13, v6

    .line 132
    iget-object v6, v1, Lcom/qiniu/resumableio/d;->a:Lcom/qiniu/resumableio/c;

    .line 134
    aget-object v17, v5, v0

    .line 136
    move v2, v0

    .line 137
    new-instance v0, Lcom/qiniu/resumableio/d$c;

    .line 139
    move-object/from16 v5, p1

    .line 141
    move-object/from16 v7, p4

    .line 143
    move-object v8, v3

    .line 144
    move/from16 v18, v16

    .line 146
    move-object/from16 v3, p3

    .line 148
    move-object/from16 v16, v6

    .line 150
    move-object/from16 v6, p2

    .line 152
    invoke-direct/range {v0 .. v14}, Lcom/qiniu/resumableio/d$c;-><init>(Lcom/qiniu/resumableio/d;ILcom/qiniu/resumableio/a;ILjava/lang/String;Lcom/qiniu/utils/f;Lcom/qiniu/auth/d;[Z[II[J[[Lcom/qiniu/utils/d;J)V

    .line 155
    move v7, v4

    .line 156
    move-object v1, v6

    .line 157
    move-wide v4, v13

    .line 158
    move-object v6, v0

    .line 159
    move v13, v2

    .line 160
    move-object v2, v3

    .line 161
    move-object/from16 v0, v16

    .line 163
    move-object/from16 v3, v17

    .line 165
    invoke-virtual/range {v0 .. v6}, Lcom/qiniu/resumableio/c;->p(Lcom/qiniu/utils/f;Lcom/qiniu/resumableio/a;Lcom/qiniu/resumableio/b;JLcom/qiniu/auth/d;)[Lcom/qiniu/utils/d;

    .line 168
    move-result-object v0

    .line 169
    aput-object v0, v12, v13

    .line 171
    :goto_1
    add-int/lit8 v0, v13, 0x1

    .line 173
    move-object/from16 v1, p0

    .line 175
    move-object/from16 v2, p3

    .line 177
    move v4, v7

    .line 178
    move-object v3, v8

    .line 179
    move/from16 v6, v18

    .line 181
    goto :goto_0

    .line 182
    :cond_4
    move v7, v4

    .line 183
    return v7
.end method

.method public h(Landroid/content/Context;Ljava/lang/String;Landroid/net/Uri;Lcom/qiniu/resumableio/a;Lcom/qiniu/auth/d;)I
    .locals 1

    .prologue
    .line 1
    invoke-static {p1, p3}, Lcom/qiniu/utils/c;->b(Landroid/content/Context;Landroid/net/Uri;)Ljava/io/File;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    invoke-virtual {p3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1}, Lcom/qiniu/utils/QiniuException;->b(Ljava/lang/String;)Lcom/qiniu/utils/QiniuException;

    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p5, p1}, Lcom/qiniu/auth/a;->b(Lcom/qiniu/utils/QiniuException;)V

    .line 22
    const/4 p1, -0x1

    .line 23
    return p1

    .line 24
    :cond_0
    invoke-static {p1}, Lcom/qiniu/utils/f;->e(Ljava/io/File;)Lcom/qiniu/utils/f;

    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p0, p2, p1, p4, p5}, Lcom/qiniu/resumableio/d;->f(Ljava/lang/String;Lcom/qiniu/utils/f;Lcom/qiniu/resumableio/a;Lcom/qiniu/auth/d;)I

    .line 31
    move-result p1

    .line 32
    return p1
.end method

.method public j(Ljava/lang/String;Ljava/io/File;Lcom/qiniu/resumableio/a;Lcom/qiniu/auth/d;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p2}, Lcom/qiniu/utils/f;->e(Ljava/io/File;)Lcom/qiniu/utils/f;

    .line 4
    move-result-object p2

    .line 5
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/qiniu/resumableio/d;->f(Ljava/lang/String;Lcom/qiniu/utils/f;Lcom/qiniu/resumableio/a;Lcom/qiniu/auth/d;)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method
