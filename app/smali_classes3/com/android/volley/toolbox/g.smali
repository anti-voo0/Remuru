.class public Lcom/android/volley/toolbox/g;
.super Ljava/lang/Object;
.source "BasicNetwork.java"

# interfaces
.implements Lcom/android/volley/j;


# static fields
.field private static final d:I = 0x1000


# instance fields
.field protected final a:Lcom/android/volley/toolbox/o;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private final b:Lcom/android/volley/toolbox/e;

.field protected final c:Lcom/android/volley/toolbox/h;


# direct methods
.method public constructor <init>(Lcom/android/volley/toolbox/e;)V
    .locals 2

    .prologue
    .line 6
    new-instance v0, Lcom/android/volley/toolbox/h;

    const/16 v1, 0x1000

    invoke-direct {v0, v1}, Lcom/android/volley/toolbox/h;-><init>(I)V

    invoke-direct {p0, p1, v0}, Lcom/android/volley/toolbox/g;-><init>(Lcom/android/volley/toolbox/e;Lcom/android/volley/toolbox/h;)V

    return-void
.end method

.method public constructor <init>(Lcom/android/volley/toolbox/e;Lcom/android/volley/toolbox/h;)V
    .locals 0

    .prologue
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p1, p0, Lcom/android/volley/toolbox/g;->b:Lcom/android/volley/toolbox/e;

    .line 9
    iput-object p1, p0, Lcom/android/volley/toolbox/g;->a:Lcom/android/volley/toolbox/o;

    .line 10
    iput-object p2, p0, Lcom/android/volley/toolbox/g;->c:Lcom/android/volley/toolbox/h;

    return-void
.end method

.method public constructor <init>(Lcom/android/volley/toolbox/o;)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/android/volley/toolbox/h;

    const/16 v1, 0x1000

    invoke-direct {v0, v1}, Lcom/android/volley/toolbox/h;-><init>(I)V

    invoke-direct {p0, p1, v0}, Lcom/android/volley/toolbox/g;-><init>(Lcom/android/volley/toolbox/o;Lcom/android/volley/toolbox/h;)V

    return-void
.end method

.method public constructor <init>(Lcom/android/volley/toolbox/o;Lcom/android/volley/toolbox/h;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/android/volley/toolbox/g;->a:Lcom/android/volley/toolbox/o;

    .line 4
    new-instance v0, Lcom/android/volley/toolbox/a;

    invoke-direct {v0, p1}, Lcom/android/volley/toolbox/a;-><init>(Lcom/android/volley/toolbox/o;)V

    iput-object v0, p0, Lcom/android/volley/toolbox/g;->b:Lcom/android/volley/toolbox/e;

    .line 5
    iput-object p2, p0, Lcom/android/volley/toolbox/g;->c:Lcom/android/volley/toolbox/h;

    return-void
.end method

.method protected static b([Lcom/android/volley/i;)Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/android/volley/i;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/TreeMap;

    .line 3
    sget-object v1, Ljava/lang/String;->CASE_INSENSITIVE_ORDER:Ljava/util/Comparator;

    .line 5
    invoke-direct {v0, v1}, Ljava/util/TreeMap;-><init>(Ljava/util/Comparator;)V

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    array-length v2, p0

    .line 10
    if-ge v1, v2, :cond_0

    .line 12
    aget-object v2, p0, v1

    .line 14
    invoke-virtual {v2}, Lcom/android/volley/i;->a()Ljava/lang/String;

    .line 17
    move-result-object v2

    .line 18
    aget-object v3, p0, v1

    .line 20
    invoke-virtual {v3}, Lcom/android/volley/i;->b()Ljava/lang/String;

    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v0, v2, v3}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    add-int/lit8 v1, v1, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-object v0
.end method


# virtual methods
.method public a(Lcom/android/volley/n;)Lcom/android/volley/l;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/volley/n<",
            "*>;)",
            "Lcom/android/volley/l;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/android/volley/VolleyError;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 4
    move-result-wide v3

    .line 5
    :goto_0
    const/4 v1, 0x0

    .line 6
    :try_start_0
    invoke-virtual {p1}, Lcom/android/volley/n;->getCacheEntry()Lcom/android/volley/e$a;

    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0}, Lcom/android/volley/toolbox/m;->c(Lcom/android/volley/e$a;)Ljava/util/Map;

    .line 13
    move-result-object v0

    .line 14
    iget-object v2, p0, Lcom/android/volley/toolbox/g;->b:Lcom/android/volley/toolbox/e;

    .line 16
    invoke-virtual {v2, p1, v0}, Lcom/android/volley/toolbox/e;->b(Lcom/android/volley/n;Ljava/util/Map;)Lcom/android/volley/toolbox/n;

    .line 19
    move-result-object v2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2

    .line 20
    :try_start_1
    invoke-virtual {v2}, Lcom/android/volley/toolbox/n;->e()I

    .line 23
    move-result v6

    .line 24
    invoke-virtual {v2}, Lcom/android/volley/toolbox/n;->d()Ljava/util/List;

    .line 27
    move-result-object v11

    .line 28
    const/16 v0, 0x130

    .line 30
    if-ne v6, v0, :cond_0

    .line 32
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 35
    move-result-wide v5

    .line 36
    sub-long/2addr v5, v3

    .line 37
    invoke-static {p1, v5, v6, v11}, Lcom/android/volley/toolbox/v;->b(Lcom/android/volley/n;JLjava/util/List;)Lcom/android/volley/l;

    .line 40
    move-result-object p1

    .line 41
    return-object p1

    .line 42
    :catch_0
    move-exception v0

    .line 43
    move-object v6, v1

    .line 44
    move-object v5, v2

    .line 45
    move-object v1, p1

    .line 46
    :goto_1
    move-object v2, v0

    .line 47
    goto :goto_4

    .line 48
    :cond_0
    invoke-virtual {v2}, Lcom/android/volley/toolbox/n;->a()Ljava/io/InputStream;

    .line 51
    move-result-object v0

    .line 52
    if-eqz v0, :cond_1

    .line 54
    invoke-virtual {v2}, Lcom/android/volley/toolbox/n;->c()I

    .line 57
    move-result v5

    .line 58
    iget-object v7, p0, Lcom/android/volley/toolbox/g;->c:Lcom/android/volley/toolbox/h;

    .line 60
    invoke-static {v0, v5, v7}, Lcom/android/volley/toolbox/v;->c(Ljava/io/InputStream;ILcom/android/volley/toolbox/h;)[B

    .line 63
    move-result-object v0

    .line 64
    :goto_2
    move-object v7, v0

    .line 65
    goto :goto_3

    .line 66
    :cond_1
    const/4 v0, 0x0

    .line 67
    new-array v0, v0, [B
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 69
    goto :goto_2

    .line 70
    :goto_3
    :try_start_2
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 73
    move-result-wide v0

    .line 74
    sub-long/2addr v0, v3

    .line 75
    invoke-static {v0, v1, p1, v7, v6}, Lcom/android/volley/toolbox/v;->d(JLcom/android/volley/n;[BI)V

    .line 78
    const/16 v0, 0xc8

    .line 80
    if-lt v6, v0, :cond_2

    .line 82
    const/16 v0, 0x12b

    .line 84
    if-gt v6, v0, :cond_2

    .line 86
    new-instance v5, Lcom/android/volley/l;

    .line 88
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 91
    move-result-wide v0

    .line 92
    sub-long v9, v0, v3

    .line 94
    const/4 v8, 0x0

    .line 95
    invoke-direct/range {v5 .. v11}, Lcom/android/volley/l;-><init>(I[BZJLjava/util/List;)V

    .line 98
    return-object v5

    .line 99
    :catch_1
    move-exception v0

    .line 100
    move-object v1, p1

    .line 101
    move-object v5, v2

    .line 102
    move-object v6, v7

    .line 103
    goto :goto_1

    .line 104
    :cond_2
    new-instance v0, Ljava/io/IOException;

    .line 106
    invoke-direct {v0}, Ljava/io/IOException;-><init>()V

    .line 109
    throw v0
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 110
    :catch_2
    move-exception v0

    .line 111
    move-object v2, v0

    .line 112
    move-object v5, v1

    .line 113
    move-object v6, v5

    .line 114
    move-object v1, p1

    .line 115
    :goto_4
    invoke-static/range {v1 .. v6}, Lcom/android/volley/toolbox/v;->e(Lcom/android/volley/n;Ljava/io/IOException;JLcom/android/volley/toolbox/n;[B)Lcom/android/volley/toolbox/v$b;

    .line 118
    move-result-object p1

    .line 119
    invoke-static {v1, p1}, Lcom/android/volley/toolbox/v;->a(Lcom/android/volley/n;Lcom/android/volley/toolbox/v$b;)V

    .line 122
    move-object p1, v1

    .line 123
    goto :goto_0
.end method
