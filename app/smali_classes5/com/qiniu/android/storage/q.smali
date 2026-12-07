.class Lcom/qiniu/android/storage/q;
.super Ljava/lang/Object;
.source "UpProgress.java"


# instance fields
.field private a:J

.field private b:J

.field private final c:Lcom/qiniu/android/storage/s;


# direct methods
.method constructor <init>(Lcom/qiniu/android/storage/s;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-wide/16 v0, -0x1

    .line 6
    iput-wide v0, p0, Lcom/qiniu/android/storage/q;->a:J

    .line 8
    const-wide/16 v0, 0x0

    .line 10
    iput-wide v0, p0, Lcom/qiniu/android/storage/q;->b:J

    .line 12
    iput-object p1, p0, Lcom/qiniu/android/storage/q;->c:Lcom/qiniu/android/storage/s;

    .line 14
    return-void
.end method

.method static bridge synthetic a(Lcom/qiniu/android/storage/q;)Lcom/qiniu/android/storage/s;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/qiniu/android/storage/q;->c:Lcom/qiniu/android/storage/s;

    .line 3
    return-object p0
.end method

.method private b(Ljava/lang/String;JJ)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/storage/q;->c:Lcom/qiniu/android/storage/s;

    .line 3
    if-nez v0, :cond_0

    .line 5
    move-object v2, p0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    instance-of v0, v0, Lcom/qiniu/android/storage/r;

    .line 9
    if-eqz v0, :cond_1

    .line 11
    new-instance v1, Lcom/qiniu/android/storage/q$a;

    .line 13
    move-object v2, p0

    .line 14
    move-object v3, p1

    .line 15
    move-wide v4, p2

    .line 16
    move-wide v6, p4

    .line 17
    invoke-direct/range {v1 .. v7}, Lcom/qiniu/android/storage/q$a;-><init>(Lcom/qiniu/android/storage/q;Ljava/lang/String;JJ)V

    .line 20
    invoke-static {v1}, Lcom/qiniu/android/utils/b;->g(Ljava/lang/Runnable;)V

    .line 23
    return-void

    .line 24
    :cond_1
    move-object v2, p0

    .line 25
    move-object v3, p1

    .line 26
    move-wide v4, p2

    .line 27
    move-wide v6, p4

    .line 28
    const-wide/16 p1, 0x0

    .line 30
    cmp-long p1, v6, p1

    .line 32
    if-gtz p1, :cond_2

    .line 34
    :goto_0
    return-void

    .line 35
    :cond_2
    long-to-double p1, v4

    .line 36
    long-to-double p3, v6

    .line 37
    div-double/2addr p1, p3

    .line 38
    new-instance p3, Lcom/qiniu/android/storage/q$b;

    .line 40
    invoke-direct {p3, p0, v3, p1, p2}, Lcom/qiniu/android/storage/q$b;-><init>(Lcom/qiniu/android/storage/q;Ljava/lang/String;D)V

    .line 43
    invoke-static {p3}, Lcom/qiniu/android/utils/b;->g(Ljava/lang/Runnable;)V

    .line 46
    return-void
.end method


# virtual methods
.method public c(Ljava/lang/String;J)V
    .locals 6

    .prologue
    .line 1
    move-wide v4, p2

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move-wide v2, p2

    .line 5
    invoke-direct/range {v0 .. v5}, Lcom/qiniu/android/storage/q;->b(Ljava/lang/String;JJ)V

    .line 8
    return-void
.end method

.method public d(Ljava/lang/String;JJ)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/storage/q;->c:Lcom/qiniu/android/storage/s;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const-wide/16 v0, 0x0

    .line 7
    cmp-long v2, p2, v0

    .line 9
    if-ltz v2, :cond_0

    .line 11
    cmp-long v2, p4, v0

    .line 13
    if-lez v2, :cond_1

    .line 15
    cmp-long v3, p2, p4

    .line 17
    if-lez v3, :cond_1

    .line 19
    :cond_0
    :goto_0
    move-object p1, p0

    .line 20
    goto :goto_5

    .line 21
    :cond_1
    if-lez v2, :cond_3

    .line 23
    monitor-enter p0

    .line 24
    :try_start_0
    iget-wide v2, p0, Lcom/qiniu/android/storage/q;->a:J

    .line 26
    cmp-long v0, v2, v0

    .line 28
    if-gez v0, :cond_2

    .line 30
    long-to-double v0, p4

    .line 31
    const-wide v2, 0x3fee666666666666L    # 0.95

    .line 36
    mul-double/2addr v0, v2

    .line 37
    double-to-long v0, v0

    .line 38
    iput-wide v0, p0, Lcom/qiniu/android/storage/q;->a:J

    .line 40
    goto :goto_1

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    move-object p1, v0

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    iget-wide v0, p0, Lcom/qiniu/android/storage/q;->a:J

    .line 47
    cmp-long v0, p2, v0

    .line 49
    if-lez v0, :cond_3

    .line 51
    goto :goto_0

    .line 52
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 53
    throw p1

    .line 54
    :cond_3
    monitor-enter p0

    .line 55
    :try_start_2
    iget-wide v0, p0, Lcom/qiniu/android/storage/q;->b:J

    .line 57
    cmp-long v0, p2, v0

    .line 59
    if-lez v0, :cond_4

    .line 61
    iput-wide p2, p0, Lcom/qiniu/android/storage/q;->b:J

    .line 63
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 64
    invoke-direct/range {p0 .. p5}, Lcom/qiniu/android/storage/q;->b(Ljava/lang/String;JJ)V

    .line 67
    move-object p1, p0

    .line 68
    return-void

    .line 69
    :catchall_1
    move-exception v0

    .line 70
    move-object p1, p0

    .line 71
    :goto_3
    move-object p2, v0

    .line 72
    goto :goto_4

    .line 73
    :cond_4
    move-object p1, p0

    .line 74
    :try_start_3
    monitor-exit p0

    .line 75
    return-void

    .line 76
    :catchall_2
    move-exception v0

    .line 77
    goto :goto_3

    .line 78
    :goto_4
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 79
    throw p2

    .line 80
    :goto_5
    return-void
.end method
