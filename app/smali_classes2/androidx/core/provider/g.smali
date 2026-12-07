.class Landroidx/core/provider/g;
.super Ljava/lang/Object;
.source "FontRequestWorker.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/provider/g$e;
    }
.end annotation


# static fields
.field static final a:Landroidx/collection/k1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/k1<",
            "Ljava/lang/String;",
            "Landroid/graphics/Typeface;",
            ">;"
        }
    .end annotation
.end field

.field private static final b:Ljava/util/concurrent/ExecutorService;

.field static final c:Ljava/lang/Object;

.field static final d:Landroidx/collection/o3;
    .annotation build Landroidx/annotation/b0;
        value = "LOCK"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/o3<",
            "Ljava/lang/String;",
            "Ljava/util/ArrayList<",
            "Landroidx/core/util/e<",
            "Landroidx/core/provider/g$e;",
            ">;>;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/collection/k1;

    .line 3
    const/16 v1, 0x10

    .line 5
    invoke-direct {v0, v1}, Landroidx/collection/k1;-><init>(I)V

    .line 8
    sput-object v0, Landroidx/core/provider/g;->a:Landroidx/collection/k1;

    .line 10
    const/16 v0, 0xa

    .line 12
    const/16 v1, 0x2710

    .line 14
    const-string v2, "fonts-androidx"

    .line 16
    invoke-static {v2, v0, v1}, Landroidx/core/provider/i;->a(Ljava/lang/String;II)Ljava/util/concurrent/ThreadPoolExecutor;

    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Landroidx/core/provider/g;->b:Ljava/util/concurrent/ExecutorService;

    .line 22
    new-instance v0, Ljava/lang/Object;

    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 27
    sput-object v0, Landroidx/core/provider/g;->c:Ljava/lang/Object;

    .line 29
    new-instance v0, Landroidx/collection/o3;

    .line 31
    invoke-direct {v0}, Landroidx/collection/o3;-><init>()V

    .line 34
    sput-object v0, Landroidx/core/provider/g;->d:Landroidx/collection/o3;

    .line 36
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private static a(Ljava/util/List;I)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/core/provider/f;",
            ">;I)",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_1

    .line 13
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Landroidx/core/provider/f;

    .line 19
    invoke-virtual {v2}, Landroidx/core/provider/f;->d()Ljava/lang/String;

    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    const-string v2, "-"

    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 37
    move-result v2

    .line 38
    add-int/lit8 v2, v2, -0x1

    .line 40
    if-ge v1, v2, :cond_0

    .line 42
    const-string v2, ";"

    .line 44
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    move-result-object p0

    .line 54
    return-object p0
.end method

.method private static b(Landroidx/core/provider/h$b;)I
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/core/provider/h$b;->e()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_1

    .line 8
    invoke-virtual {p0}, Landroidx/core/provider/h$b;->e()I

    .line 11
    move-result p0

    .line 12
    if-eq p0, v1, :cond_0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    const/4 p0, -0x2

    .line 16
    return p0

    .line 17
    :cond_1
    invoke-virtual {p0}, Landroidx/core/provider/h$b;->c()[Landroidx/core/provider/h$c;

    .line 20
    move-result-object p0

    .line 21
    if-eqz p0, :cond_5

    .line 23
    array-length v0, p0

    .line 24
    if-nez v0, :cond_2

    .line 26
    goto :goto_2

    .line 27
    :cond_2
    array-length v0, p0

    .line 28
    const/4 v1, 0x0

    .line 29
    move v2, v1

    .line 30
    :goto_0
    if-ge v2, v0, :cond_5

    .line 32
    aget-object v3, p0, v2

    .line 34
    invoke-virtual {v3}, Landroidx/core/provider/h$c;->b()I

    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_4

    .line 40
    if-gez v3, :cond_3

    .line 42
    :goto_1
    const/4 p0, -0x3

    .line 43
    return p0

    .line 44
    :cond_3
    return v3

    .line 45
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 47
    goto :goto_0

    .line 48
    :cond_5
    :goto_2
    return v1
.end method

.method static c(Ljava/lang/String;Landroid/content/Context;Ljava/util/List;I)Landroidx/core/provider/g$e;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Landroidx/core/provider/f;",
            ">;I)",
            "Landroidx/core/provider/g$e;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "getFontSync"

    .line 3
    invoke-static {v0}, Landroidx/tracing/b;->c(Ljava/lang/String;)V

    .line 6
    :try_start_0
    sget-object v0, Landroidx/core/provider/g;->a:Landroidx/collection/k1;

    .line 8
    invoke-virtual {v0, p0}, Landroidx/collection/k1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Landroid/graphics/Typeface;

    .line 14
    if-eqz v1, :cond_0

    .line 16
    new-instance p0, Landroidx/core/provider/g$e;

    .line 18
    invoke-direct {p0, v1}, Landroidx/core/provider/g$e;-><init>(Landroid/graphics/Typeface;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 24
    return-object p0

    .line 25
    :cond_0
    const/4 v1, 0x0

    .line 26
    :try_start_1
    invoke-static {p1, p2, v1}, Landroidx/core/provider/e;->f(Landroid/content/Context;Ljava/util/List;Landroid/os/CancellationSignal;)Landroidx/core/provider/h$b;

    .line 29
    move-result-object p2
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 30
    :try_start_2
    invoke-static {p2}, Landroidx/core/provider/g;->b(Landroidx/core/provider/h$b;)I

    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 36
    new-instance p0, Landroidx/core/provider/g$e;

    .line 38
    invoke-direct {p0, v2}, Landroidx/core/provider/g$e;-><init>(I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 41
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 44
    return-object p0

    .line 45
    :cond_1
    :try_start_3
    invoke-virtual {p2}, Landroidx/core/provider/h$b;->f()Z

    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_2

    .line 51
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 53
    const/16 v3, 0x1d

    .line 55
    if-lt v2, v3, :cond_2

    .line 57
    invoke-virtual {p2}, Landroidx/core/provider/h$b;->d()Ljava/util/List;

    .line 60
    move-result-object p2

    .line 61
    invoke-static {p1, v1, p2, p3}, Landroidx/core/graphics/a0;->e(Landroid/content/Context;Landroid/os/CancellationSignal;Ljava/util/List;I)Landroid/graphics/Typeface;

    .line 64
    move-result-object p1

    .line 65
    goto :goto_0

    .line 66
    :cond_2
    invoke-virtual {p2}, Landroidx/core/provider/h$b;->c()[Landroidx/core/provider/h$c;

    .line 69
    move-result-object p2

    .line 70
    invoke-static {p1, v1, p2, p3}, Landroidx/core/graphics/a0;->d(Landroid/content/Context;Landroid/os/CancellationSignal;[Landroidx/core/provider/h$c;I)Landroid/graphics/Typeface;

    .line 73
    move-result-object p1

    .line 74
    :goto_0
    if-eqz p1, :cond_3

    .line 76
    invoke-virtual {v0, p0, p1}, Landroidx/collection/k1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    new-instance p0, Landroidx/core/provider/g$e;

    .line 81
    invoke-direct {p0, p1}, Landroidx/core/provider/g$e;-><init>(Landroid/graphics/Typeface;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 84
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 87
    return-object p0

    .line 88
    :cond_3
    :try_start_4
    new-instance p0, Landroidx/core/provider/g$e;

    .line 90
    const/4 p1, -0x3

    .line 91
    invoke-direct {p0, p1}, Landroidx/core/provider/g$e;-><init>(I)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 94
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 97
    return-object p0

    .line 98
    :catch_0
    :try_start_5
    new-instance p0, Landroidx/core/provider/g$e;

    .line 100
    const/4 p1, -0x1

    .line 101
    invoke-direct {p0, p1}, Landroidx/core/provider/g$e;-><init>(I)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 104
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 107
    return-object p0

    .line 108
    :catchall_0
    move-exception p0

    .line 109
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 112
    throw p0
.end method

.method static d(Landroid/content/Context;Ljava/util/List;ILjava/util/concurrent/Executor;Landroidx/core/provider/a;)Landroid/graphics/Typeface;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Landroidx/core/provider/f;",
            ">;I",
            "Ljava/util/concurrent/Executor;",
            "Landroidx/core/provider/a;",
            ")",
            "Landroid/graphics/Typeface;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/core/provider/g;->a(Ljava/util/List;I)Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/core/provider/g;->a:Landroidx/collection/k1;

    .line 7
    invoke-virtual {v1, v0}, Landroidx/collection/k1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Landroid/graphics/Typeface;

    .line 13
    if-eqz v1, :cond_0

    .line 15
    new-instance p0, Landroidx/core/provider/g$e;

    .line 17
    invoke-direct {p0, v1}, Landroidx/core/provider/g$e;-><init>(Landroid/graphics/Typeface;)V

    .line 20
    invoke-virtual {p4, p0}, Landroidx/core/provider/a;->b(Landroidx/core/provider/g$e;)V

    .line 23
    return-object v1

    .line 24
    :cond_0
    new-instance v1, Landroidx/core/provider/g$b;

    .line 26
    invoke-direct {v1, p4}, Landroidx/core/provider/g$b;-><init>(Landroidx/core/provider/a;)V

    .line 29
    sget-object p4, Landroidx/core/provider/g;->c:Ljava/lang/Object;

    .line 31
    monitor-enter p4

    .line 32
    :try_start_0
    sget-object v2, Landroidx/core/provider/g;->d:Landroidx/collection/o3;

    .line 34
    invoke-virtual {v2, v0}, Landroidx/collection/o3;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    move-result-object v3

    .line 38
    check-cast v3, Ljava/util/ArrayList;

    .line 40
    const/4 v4, 0x0

    .line 41
    if-eqz v3, :cond_1

    .line 43
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    monitor-exit p4

    .line 47
    return-object v4

    .line 48
    :catchall_0
    move-exception p0

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    new-instance v3, Ljava/util/ArrayList;

    .line 52
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 55
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    invoke-virtual {v2, v0, v3}, Landroidx/collection/o3;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    monitor-exit p4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    new-instance p4, Landroidx/core/provider/g$c;

    .line 64
    invoke-direct {p4, v0, p0, p1, p2}, Landroidx/core/provider/g$c;-><init>(Ljava/lang/String;Landroid/content/Context;Ljava/util/List;I)V

    .line 67
    if-nez p3, :cond_2

    .line 69
    sget-object p3, Landroidx/core/provider/g;->b:Ljava/util/concurrent/ExecutorService;

    .line 71
    :cond_2
    new-instance p0, Landroidx/core/provider/g$d;

    .line 73
    invoke-direct {p0, v0}, Landroidx/core/provider/g$d;-><init>(Ljava/lang/String;)V

    .line 76
    invoke-static {p3, p4, p0}, Landroidx/core/provider/i;->c(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Callable;Landroidx/core/util/e;)V

    .line 79
    return-object v4

    .line 80
    :goto_0
    :try_start_1
    monitor-exit p4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 81
    throw p0
.end method

.method static e(Landroid/content/Context;Landroidx/core/provider/f;Landroidx/core/provider/a;II)Landroid/graphics/Typeface;
    .locals 2

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/camera/core/a1;->a(Ljava/lang/Object;)Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p3}, Landroidx/core/provider/g;->a(Ljava/util/List;I)Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Landroidx/core/provider/g;->a:Landroidx/collection/k1;

    .line 11
    invoke-virtual {v1, v0}, Landroidx/collection/k1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Landroid/graphics/Typeface;

    .line 17
    if-eqz v1, :cond_0

    .line 19
    new-instance p0, Landroidx/core/provider/g$e;

    .line 21
    invoke-direct {p0, v1}, Landroidx/core/provider/g$e;-><init>(Landroid/graphics/Typeface;)V

    .line 24
    invoke-virtual {p2, p0}, Landroidx/core/provider/a;->b(Landroidx/core/provider/g$e;)V

    .line 27
    return-object v1

    .line 28
    :cond_0
    const/4 v1, -0x1

    .line 29
    if-ne p4, v1, :cond_1

    .line 31
    invoke-static {p1}, Landroidx/camera/core/a1;->a(Ljava/lang/Object;)Ljava/util/List;

    .line 34
    move-result-object p1

    .line 35
    invoke-static {v0, p0, p1, p3}, Landroidx/core/provider/g;->c(Ljava/lang/String;Landroid/content/Context;Ljava/util/List;I)Landroidx/core/provider/g$e;

    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p2, p0}, Landroidx/core/provider/a;->b(Landroidx/core/provider/g$e;)V

    .line 42
    iget-object p0, p0, Landroidx/core/provider/g$e;->a:Landroid/graphics/Typeface;

    .line 44
    return-object p0

    .line 45
    :cond_1
    new-instance v1, Landroidx/core/provider/g$a;

    .line 47
    invoke-direct {v1, v0, p0, p1, p3}, Landroidx/core/provider/g$a;-><init>(Ljava/lang/String;Landroid/content/Context;Landroidx/core/provider/f;I)V

    .line 50
    :try_start_0
    sget-object p0, Landroidx/core/provider/g;->b:Ljava/util/concurrent/ExecutorService;

    .line 52
    invoke-static {p0, v1, p4}, Landroidx/core/provider/i;->d(Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/Callable;I)Ljava/lang/Object;

    .line 55
    move-result-object p0

    .line 56
    check-cast p0, Landroidx/core/provider/g$e;

    .line 58
    invoke-virtual {p2, p0}, Landroidx/core/provider/a;->b(Landroidx/core/provider/g$e;)V

    .line 61
    iget-object p0, p0, Landroidx/core/provider/g$e;->a:Landroid/graphics/Typeface;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    return-object p0

    .line 64
    :catch_0
    new-instance p0, Landroidx/core/provider/g$e;

    .line 66
    const/4 p1, -0x3

    .line 67
    invoke-direct {p0, p1}, Landroidx/core/provider/g$e;-><init>(I)V

    .line 70
    invoke-virtual {p2, p0}, Landroidx/core/provider/a;->b(Landroidx/core/provider/g$e;)V

    .line 73
    const/4 p0, 0x0

    .line 74
    return-object p0
.end method

.method static f()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/core/provider/g;->a:Landroidx/collection/k1;

    .line 3
    invoke-virtual {v0}, Landroidx/collection/k1;->evictAll()V

    .line 6
    return-void
.end method
