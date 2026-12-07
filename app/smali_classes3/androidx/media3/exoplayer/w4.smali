.class public final Landroidx/media3/exoplayer/w4;
.super Ljava/lang/Object;
.source "MetadataRetriever.java"

# interfaces
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/w4$b;
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final b:I = 0x5


# instance fields
.field private final a:Landroidx/media3/exoplayer/a5;


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/a5;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/w4;->a:Landroidx/media3/exoplayer/a5;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/a5;Landroidx/media3/exoplayer/w4$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/w4;-><init>(Landroidx/media3/exoplayer/a5;)V

    return-void
.end method

.method public static b(Landroid/content/Context;Landroidx/media3/common/z0;)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroidx/media3/common/z0;",
            ")",
            "Lcom/google/common/util/concurrent/t1<",
            "Landroidx/media3/exoplayer/source/f2;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/util/k;->a:Landroidx/media3/common/util/k;

    .line 3
    invoke-static {p0, p1, v0}, Landroidx/media3/exoplayer/w4;->c(Landroid/content/Context;Landroidx/media3/common/z0;Landroidx/media3/common/util/k;)Lcom/google/common/util/concurrent/t1;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method static c(Landroid/content/Context;Landroidx/media3/common/z0;Landroidx/media3/common/util/k;)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroidx/media3/common/z0;",
            "Landroidx/media3/common/util/k;",
            ")",
            "Lcom/google/common/util/concurrent/t1<",
            "Landroidx/media3/exoplayer/source/f2;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/w4$b;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/media3/exoplayer/w4$b;-><init>(Landroid/content/Context;Landroidx/media3/common/z0;)V

    .line 6
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/w4$b;->b(Landroidx/media3/common/util/k;)Landroidx/media3/exoplayer/w4$b;

    .line 9
    invoke-virtual {v0}, Landroidx/media3/exoplayer/w4$b;->a()Landroidx/media3/exoplayer/w4;

    .line 12
    move-result-object p0

    .line 13
    :try_start_0
    iget-object p1, p0, Landroidx/media3/exoplayer/w4;->a:Landroidx/media3/exoplayer/a5;

    .line 15
    invoke-virtual {p1}, Landroidx/media3/exoplayer/a5;->f()Lcom/google/common/util/concurrent/t1;

    .line 18
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    invoke-virtual {p0}, Landroidx/media3/exoplayer/w4;->close()V

    .line 22
    return-object p1

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    :try_start_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/w4;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 27
    goto :goto_0

    .line 28
    :catchall_1
    move-exception p0

    .line 29
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 32
    :goto_0
    throw p1
.end method

.method public static d(Landroidx/media3/exoplayer/source/s0$a;Landroidx/media3/common/z0;)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/s0$a;",
            "Landroidx/media3/common/z0;",
            ")",
            "Lcom/google/common/util/concurrent/t1<",
            "Landroidx/media3/exoplayer/source/f2;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/util/k;->a:Landroidx/media3/common/util/k;

    .line 3
    invoke-static {p0, p1, v0}, Landroidx/media3/exoplayer/w4;->e(Landroidx/media3/exoplayer/source/s0$a;Landroidx/media3/common/z0;Landroidx/media3/common/util/k;)Lcom/google/common/util/concurrent/t1;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static e(Landroidx/media3/exoplayer/source/s0$a;Landroidx/media3/common/z0;Landroidx/media3/common/util/k;)Lcom/google/common/util/concurrent/t1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/s0$a;",
            "Landroidx/media3/common/z0;",
            "Landroidx/media3/common/util/k;",
            ")",
            "Lcom/google/common/util/concurrent/t1<",
            "Landroidx/media3/exoplayer/source/f2;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/w4$b;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, p1}, Landroidx/media3/exoplayer/w4$b;-><init>(Landroid/content/Context;Landroidx/media3/common/z0;)V

    .line 7
    invoke-virtual {v0, p0}, Landroidx/media3/exoplayer/w4$b;->c(Landroidx/media3/exoplayer/source/s0$a;)Landroidx/media3/exoplayer/w4$b;

    .line 10
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/w4$b;->b(Landroidx/media3/common/util/k;)Landroidx/media3/exoplayer/w4$b;

    .line 13
    invoke-virtual {v0}, Landroidx/media3/exoplayer/w4$b;->a()Landroidx/media3/exoplayer/w4;

    .line 16
    move-result-object p0

    .line 17
    :try_start_0
    iget-object p1, p0, Landroidx/media3/exoplayer/w4;->a:Landroidx/media3/exoplayer/a5;

    .line 19
    invoke-virtual {p1}, Landroidx/media3/exoplayer/a5;->f()Lcom/google/common/util/concurrent/t1;

    .line 22
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    invoke-virtual {p0}, Landroidx/media3/exoplayer/w4;->close()V

    .line 26
    return-object p1

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    :try_start_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/w4;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 31
    goto :goto_0

    .line 32
    :catchall_1
    move-exception p0

    .line 33
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 36
    :goto_0
    throw p1
.end method

.method public static h(I)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-lt p0, v0, :cond_0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 9
    sget-object v0, Landroidx/media3/exoplayer/a5$f;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 11
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 14
    return-void
.end method


# virtual methods
.method public a()Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/t1<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/w4;->a:Landroidx/media3/exoplayer/a5;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/a5;->d()Lcom/google/common/util/concurrent/t1;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public close()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/w4;->a:Landroidx/media3/exoplayer/a5;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/a5;->close()V

    .line 6
    return-void
.end method

.method public f()Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/t1<",
            "Landroidx/media3/common/o4;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/w4;->a:Landroidx/media3/exoplayer/a5;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/a5;->e()Lcom/google/common/util/concurrent/t1;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public g()Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/t1<",
            "Landroidx/media3/exoplayer/source/f2;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/w4;->a:Landroidx/media3/exoplayer/a5;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/a5;->f()Lcom/google/common/util/concurrent/t1;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
