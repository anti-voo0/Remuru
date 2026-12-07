.class final Lcom/bumptech/glide/load/engine/executor/a$b;
.super Ljava/lang/Object;
.source "GlideExecutor.java"

# interfaces
.implements Ljava/util/concurrent/ThreadFactory;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/bumptech/glide/load/engine/executor/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# static fields
.field private static final e:I = 0x9


# instance fields
.field private final a:Ljava/lang/String;

.field final b:Lcom/bumptech/glide/load/engine/executor/a$c;

.field final c:Z

.field private d:I


# direct methods
.method constructor <init>(Ljava/lang/String;Lcom/bumptech/glide/load/engine/executor/a$c;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/bumptech/glide/load/engine/executor/a$b;->a:Ljava/lang/String;

    .line 6
    iput-object p2, p0, Lcom/bumptech/glide/load/engine/executor/a$b;->b:Lcom/bumptech/glide/load/engine/executor/a$c;

    .line 8
    iput-boolean p3, p0, Lcom/bumptech/glide/load/engine/executor/a$b;->c:Z

    .line 10
    return-void
.end method


# virtual methods
.method public declared-synchronized newThread(Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 3
    .param p1    # Ljava/lang/Runnable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "glide-"

    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    new-instance v1, Lcom/bumptech/glide/load/engine/executor/a$b$a;

    .line 6
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/executor/a$b;->a:Ljava/lang/String;

    .line 13
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    const-string v0, "-thread-"

    .line 18
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    iget v0, p0, Lcom/bumptech/glide/load/engine/executor/a$b;->d:I

    .line 23
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    move-result-object v0

    .line 30
    invoke-direct {v1, p0, p1, v0}, Lcom/bumptech/glide/load/engine/executor/a$b$a;-><init>(Lcom/bumptech/glide/load/engine/executor/a$b;Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 33
    iget p1, p0, Lcom/bumptech/glide/load/engine/executor/a$b;->d:I

    .line 35
    add-int/lit8 p1, p1, 0x1

    .line 37
    iput p1, p0, Lcom/bumptech/glide/load/engine/executor/a$b;->d:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    monitor-exit p0

    .line 40
    return-object v1

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    throw p1
.end method
