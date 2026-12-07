.class public abstract Lcom/qiniu/android/dns/dns/c;
.super Ljava/lang/Object;
.source "DnsResolver.java"

# interfaces
.implements Lcom/qiniu/android/dns/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/qiniu/android/dns/dns/c$c;,
        Lcom/qiniu/android/dns/dns/c$d;
    }
.end annotation


# static fields
.field private static f:Ljava/util/concurrent/ScheduledExecutorService;

.field private static g:Ljava/util/concurrent/ExecutorService;


# instance fields
.field private final b:I

.field private final c:[Ljava/lang/String;

.field private final d:Ljava/util/concurrent/ExecutorService;

.field protected final e:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadScheduledExecutor()Ljava/util/concurrent/ScheduledExecutorService;

    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lcom/qiniu/android/dns/dns/c;->f:Ljava/util/concurrent/ScheduledExecutorService;

    .line 7
    const/4 v0, 0x4

    .line 8
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Lcom/qiniu/android/dns/dns/c;->g:Ljava/util/concurrent/ExecutorService;

    .line 14
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .prologue
    const/4 v0, 0x1

    const/16 v1, 0xa

    .line 1
    invoke-direct {p0, p1, v0, v1}, Lcom/qiniu/android/dns/dns/c;-><init>(Ljava/lang/String;II)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 1

    .prologue
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0, p2}, Lcom/qiniu/android/dns/dns/c;-><init>(Ljava/lang/String;II)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 3

    .prologue
    const/4 v0, 0x0

    if-nez p1, :cond_0

    move-object v1, v0

    goto :goto_0

    :cond_0
    const/4 v1, 0x1

    .line 3
    new-array v1, v1, [Ljava/lang/String;

    const/4 v2, 0x0

    aput-object p1, v1, v2

    :goto_0
    invoke-direct {p0, v1, p2, p3, v0}, Lcom/qiniu/android/dns/dns/c;-><init>([Ljava/lang/String;IILjava/util/concurrent/ExecutorService;)V

    return-void
.end method

.method public constructor <init>([Ljava/lang/String;II)V
    .locals 0

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput p2, p0, Lcom/qiniu/android/dns/dns/c;->b:I

    if-lez p3, :cond_0

    goto :goto_0

    :cond_0
    const/16 p3, 0xa

    .line 6
    :goto_0
    iput p3, p0, Lcom/qiniu/android/dns/dns/c;->e:I

    .line 7
    iput-object p1, p0, Lcom/qiniu/android/dns/dns/c;->c:[Ljava/lang/String;

    const/4 p1, 0x0

    .line 8
    iput-object p1, p0, Lcom/qiniu/android/dns/dns/c;->d:Ljava/util/concurrent/ExecutorService;

    return-void
.end method

.method public constructor <init>([Ljava/lang/String;IILjava/util/concurrent/ExecutorService;)V
    .locals 2

    .prologue
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_0

    .line 10
    array-length v0, p1

    const/4 v1, 0x1

    if-le v0, v1, :cond_0

    if-nez p4, :cond_0

    .line 11
    sget-object p4, Lcom/qiniu/android/dns/dns/c;->g:Ljava/util/concurrent/ExecutorService;

    .line 12
    :cond_0
    iput p2, p0, Lcom/qiniu/android/dns/dns/c;->b:I

    if-lez p3, :cond_1

    goto :goto_0

    :cond_1
    const/16 p3, 0xa

    .line 13
    :goto_0
    iput p3, p0, Lcom/qiniu/android/dns/dns/c;->e:I

    .line 14
    iput-object p1, p0, Lcom/qiniu/android/dns/dns/c;->c:[Ljava/lang/String;

    .line 15
    iput-object p4, p0, Lcom/qiniu/android/dns/dns/c;->d:Ljava/util/concurrent/ExecutorService;

    return-void
.end method

.method static synthetic b(Lcom/qiniu/android/dns/dns/c;)[Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/qiniu/android/dns/dns/c;->c:[Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method private c(Ljava/lang/String;)Lcom/qiniu/android/dns/dns/d;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/qiniu/android/dns/dns/c;->b:I

    .line 3
    invoke-direct {p0, p1, v0}, Lcom/qiniu/android/dns/dns/c;->e(Ljava/lang/String;I)Lcom/qiniu/android/dns/dns/d;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method private e(Ljava/lang/String;I)Lcom/qiniu/android/dns/dns/d;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/dns/dns/c;->c:[Ljava/lang/String;

    .line 3
    if-eqz v0, :cond_8

    .line 5
    array-length v0, v0

    .line 6
    if-eqz v0, :cond_8

    .line 8
    if-eqz p1, :cond_7

    .line 10
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_7

    .line 16
    new-instance v3, Lcom/qiniu/android/dns/dns/c$c;

    .line 18
    invoke-direct {v3}, Lcom/qiniu/android/dns/dns/c$c;-><init>()V

    .line 21
    iget-object v0, p0, Lcom/qiniu/android/dns/dns/c;->c:[Ljava/lang/String;

    .line 23
    array-length v1, v0

    .line 24
    const/4 v2, 0x1

    .line 25
    const/4 v4, 0x0

    .line 26
    if-eq v1, v2, :cond_0

    .line 28
    iget-object v1, p0, Lcom/qiniu/android/dns/dns/c;->d:Ljava/util/concurrent/ExecutorService;

    .line 30
    if-nez v1, :cond_1

    .line 32
    :cond_0
    move-object v2, p0

    .line 33
    move-object v5, p1

    .line 34
    move v6, p2

    .line 35
    goto :goto_4

    .line 36
    :cond_1
    new-instance v7, Lcom/qiniu/android/dns/dns/c$d;

    .line 38
    invoke-direct {v7}, Lcom/qiniu/android/dns/dns/c$d;-><init>()V

    .line 41
    sget-object v0, Lcom/qiniu/android/dns/dns/c;->f:Ljava/util/concurrent/ScheduledExecutorService;

    .line 43
    new-instance v1, Lcom/qiniu/android/dns/dns/c$a;

    .line 45
    invoke-direct {v1, p0, v7, p1}, Lcom/qiniu/android/dns/dns/c$a;-><init>(Lcom/qiniu/android/dns/dns/c;Lcom/qiniu/android/dns/dns/c$d;Ljava/lang/String;)V

    .line 48
    iget v2, p0, Lcom/qiniu/android/dns/dns/c;->e:I

    .line 50
    int-to-long v5, v2

    .line 51
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 53
    invoke-interface {v0, v1, v5, v6, v2}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/util/concurrent/Callable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 56
    new-instance v0, Ljava/util/ArrayList;

    .line 58
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 61
    iget-object v8, p0, Lcom/qiniu/android/dns/dns/c;->c:[Ljava/lang/String;

    .line 63
    array-length v9, v8

    .line 64
    move v10, v4

    .line 65
    :goto_0
    if-ge v10, v9, :cond_2

    .line 67
    aget-object v4, v8, v10

    .line 69
    iget-object v11, p0, Lcom/qiniu/android/dns/dns/c;->d:Ljava/util/concurrent/ExecutorService;

    .line 71
    new-instance v1, Lcom/qiniu/android/dns/dns/c$b;

    .line 73
    move-object v2, p0

    .line 74
    move-object v5, p1

    .line 75
    move v6, p2

    .line 76
    invoke-direct/range {v1 .. v7}, Lcom/qiniu/android/dns/dns/c$b;-><init>(Lcom/qiniu/android/dns/dns/c;Lcom/qiniu/android/dns/dns/c$c;Ljava/lang/String;Ljava/lang/String;ILcom/qiniu/android/dns/dns/c$d;)V

    .line 79
    invoke-interface {v11, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 86
    add-int/lit8 v10, v10, 0x1

    .line 88
    move-object p1, v5

    .line 89
    goto :goto_0

    .line 90
    :cond_2
    move-object v2, p0

    .line 91
    monitor-enter v7

    .line 92
    :try_start_0
    invoke-virtual {v7}, Ljava/lang/Object;->wait()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    goto :goto_1

    .line 96
    :catchall_0
    move-exception v0

    .line 97
    move-object p1, v0

    .line 98
    goto :goto_3

    .line 99
    :catch_0
    move-exception v0

    .line 100
    move-object p1, v0

    .line 101
    :try_start_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 104
    :goto_1
    monitor-exit v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 105
    invoke-virtual {v3}, Lcom/qiniu/android/dns/dns/c$c;->b()V

    .line 108
    iget-object p1, v7, Lcom/qiniu/android/dns/dns/c$d;->b:Ljava/io/IOException;

    .line 110
    if-eqz p1, :cond_4

    .line 112
    iget-object p2, v7, Lcom/qiniu/android/dns/dns/c$d;->a:Lcom/qiniu/android/dns/dns/d;

    .line 114
    if-eqz p2, :cond_3

    .line 116
    goto :goto_2

    .line 117
    :cond_3
    throw p1

    .line 118
    :cond_4
    :goto_2
    iget-object p1, v7, Lcom/qiniu/android/dns/dns/c$d;->a:Lcom/qiniu/android/dns/dns/d;

    .line 120
    return-object p1

    .line 121
    :goto_3
    :try_start_2
    monitor-exit v7
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 122
    throw p1

    .line 123
    :goto_4
    array-length p1, v0

    .line 124
    const/4 p2, 0x0

    .line 125
    :goto_5
    if-ge v4, p1, :cond_6

    .line 127
    aget-object p2, v0, v4

    .line 129
    invoke-virtual {p0, v3, p2, v5, v6}, Lcom/qiniu/android/dns/dns/c;->d(Lcom/qiniu/android/dns/dns/c$c;Ljava/lang/String;Ljava/lang/String;I)Lcom/qiniu/android/dns/dns/d;

    .line 132
    move-result-object p2

    .line 133
    if-eqz p2, :cond_5

    .line 135
    return-object p2

    .line 136
    :cond_5
    add-int/lit8 v4, v4, 0x1

    .line 138
    goto :goto_5

    .line 139
    :cond_6
    return-object p2

    .line 140
    :cond_7
    move-object v2, p0

    .line 141
    new-instance p1, Ljava/io/IOException;

    .line 143
    const-string p2, "host can not empty"

    .line 145
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 148
    throw p1

    .line 149
    :cond_8
    move-object v2, p0

    .line 150
    new-instance p1, Ljava/io/IOException;

    .line 152
    const-string p2, "server can not empty"

    .line 154
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 157
    throw p1
.end method


# virtual methods
.method public a(Lcom/qiniu/android/dns/b;Lcom/qiniu/android/dns/e;)[Lcom/qiniu/android/dns/f;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p1, Lcom/qiniu/android/dns/b;->a:Ljava/lang/String;

    .line 3
    iget p2, p0, Lcom/qiniu/android/dns/dns/c;->b:I

    .line 5
    invoke-direct {p0, p1, p2}, Lcom/qiniu/android/dns/dns/c;->e(Ljava/lang/String;I)Lcom/qiniu/android/dns/dns/d;

    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_5

    .line 11
    invoke-virtual {p1}, Lcom/qiniu/android/dns/dns/d;->g()Ljava/util/List;

    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_4

    .line 17
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 20
    move-result p2

    .line 21
    if-nez p2, :cond_0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    new-instance p2, Ljava/util/ArrayList;

    .line 26
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 29
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 32
    move-result-object p1

    .line 33
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_3

    .line 39
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lcom/qiniu/android/dns/f;

    .line 45
    invoke-virtual {v0}, Lcom/qiniu/android/dns/f;->a()Z

    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_2

    .line 51
    invoke-virtual {v0}, Lcom/qiniu/android/dns/f;->c()Z

    .line 54
    move-result v1

    .line 55
    if-nez v1, :cond_2

    .line 57
    invoke-virtual {v0}, Lcom/qiniu/android/dns/f;->b()Z

    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_1

    .line 63
    :cond_2
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 66
    goto :goto_0

    .line 67
    :cond_3
    const/4 p1, 0x0

    .line 68
    new-array p1, p1, [Lcom/qiniu/android/dns/f;

    .line 70
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 73
    move-result-object p1

    .line 74
    check-cast p1, [Lcom/qiniu/android/dns/f;

    .line 76
    return-object p1

    .line 77
    :cond_4
    :goto_1
    const/4 p1, 0x0

    .line 78
    return-object p1

    .line 79
    :cond_5
    new-instance p1, Ljava/io/IOException;

    .line 81
    const-string p2, "response is null"

    .line 83
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 86
    throw p1
.end method

.method abstract d(Lcom/qiniu/android/dns/dns/c$c;Ljava/lang/String;Ljava/lang/String;I)Lcom/qiniu/android/dns/dns/d;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method
