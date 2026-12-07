.class public final Lcom/bumptech/glide/load/engine/executor/a$a;
.super Ljava/lang/Object;
.source "GlideExecutor.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/bumptech/glide/load/engine/executor/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final g:J


# instance fields
.field private final a:Z

.field private b:I

.field private c:I

.field private d:Lcom/bumptech/glide/load/engine/executor/a$c;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private e:Ljava/lang/String;

.field private f:J


# direct methods
.method constructor <init>(Z)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object v0, Lcom/bumptech/glide/load/engine/executor/a$c;->d:Lcom/bumptech/glide/load/engine/executor/a$c;

    .line 6
    iput-object v0, p0, Lcom/bumptech/glide/load/engine/executor/a$a;->d:Lcom/bumptech/glide/load/engine/executor/a$c;

    .line 8
    iput-boolean p1, p0, Lcom/bumptech/glide/load/engine/executor/a$a;->a:Z

    .line 10
    return-void
.end method


# virtual methods
.method public a()Lcom/bumptech/glide/load/engine/executor/a;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/executor/a$a;->e:Ljava/lang/String;

    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    new-instance v1, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 11
    iget v2, p0, Lcom/bumptech/glide/load/engine/executor/a$a;->b:I

    .line 13
    iget v3, p0, Lcom/bumptech/glide/load/engine/executor/a$a;->c:I

    .line 15
    iget-wide v4, p0, Lcom/bumptech/glide/load/engine/executor/a$a;->f:J

    .line 17
    sget-object v6, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 19
    new-instance v7, Ljava/util/concurrent/PriorityBlockingQueue;

    .line 21
    invoke-direct {v7}, Ljava/util/concurrent/PriorityBlockingQueue;-><init>()V

    .line 24
    new-instance v8, Lcom/bumptech/glide/load/engine/executor/a$b;

    .line 26
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/executor/a$a;->e:Ljava/lang/String;

    .line 28
    iget-object v9, p0, Lcom/bumptech/glide/load/engine/executor/a$a;->d:Lcom/bumptech/glide/load/engine/executor/a$c;

    .line 30
    iget-boolean v10, p0, Lcom/bumptech/glide/load/engine/executor/a$a;->a:Z

    .line 32
    invoke-direct {v8, v0, v9, v10}, Lcom/bumptech/glide/load/engine/executor/a$b;-><init>(Ljava/lang/String;Lcom/bumptech/glide/load/engine/executor/a$c;Z)V

    .line 35
    invoke-direct/range {v1 .. v8}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 38
    iget-wide v2, p0, Lcom/bumptech/glide/load/engine/executor/a$a;->f:J

    .line 40
    const-wide/16 v4, 0x0

    .line 42
    cmp-long v0, v2, v4

    .line 44
    if-eqz v0, :cond_0

    .line 46
    const/4 v0, 0x1

    .line 47
    invoke-virtual {v1, v0}, Ljava/util/concurrent/ThreadPoolExecutor;->allowCoreThreadTimeOut(Z)V

    .line 50
    :cond_0
    new-instance v0, Lcom/bumptech/glide/load/engine/executor/a;

    .line 52
    invoke-direct {v0, v1}, Lcom/bumptech/glide/load/engine/executor/a;-><init>(Ljava/util/concurrent/ExecutorService;)V

    .line 55
    return-object v0

    .line 56
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 58
    new-instance v1, Ljava/lang/StringBuilder;

    .line 60
    const-string v2, "Name must be non-null and non-empty, but given: "

    .line 62
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 65
    iget-object v2, p0, Lcom/bumptech/glide/load/engine/executor/a$a;->e:Ljava/lang/String;

    .line 67
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    move-result-object v1

    .line 74
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 77
    throw v0
.end method

.method public b(Ljava/lang/String;)Lcom/bumptech/glide/load/engine/executor/a$a;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/load/engine/executor/a$a;->e:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public c(I)Lcom/bumptech/glide/load/engine/executor/a$a;
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x1L
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/bumptech/glide/load/engine/executor/a$a;->b:I

    .line 3
    iput p1, p0, Lcom/bumptech/glide/load/engine/executor/a$a;->c:I

    .line 5
    return-object p0
.end method

.method public d(J)Lcom/bumptech/glide/load/engine/executor/a$a;
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Lcom/bumptech/glide/load/engine/executor/a$a;->f:J

    .line 3
    return-object p0
.end method

.method public e(Lcom/bumptech/glide/load/engine/executor/a$c;)Lcom/bumptech/glide/load/engine/executor/a$a;
    .locals 0
    .param p1    # Lcom/bumptech/glide/load/engine/executor/a$c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/load/engine/executor/a$a;->d:Lcom/bumptech/glide/load/engine/executor/a$c;

    .line 3
    return-object p0
.end method
