.class Landroidx/core/provider/a;
.super Ljava/lang/Object;
.source "CallbackWrapper.java"


# instance fields
.field private final a:Landroidx/core/provider/h$d;

.field private final b:Ljava/util/concurrent/Executor;


# direct methods
.method constructor <init>(Landroidx/core/provider/h$d;)V
    .locals 2

    .prologue
    .line 4
    invoke-static {}, Landroidx/core/provider/b;->a()Landroid/os/Handler;

    move-result-object v0

    .line 5
    new-instance v1, Landroidx/core/provider/i$b;

    invoke-direct {v1, v0}, Landroidx/core/provider/i$b;-><init>(Landroid/os/Handler;)V

    .line 6
    invoke-direct {p0, p1, v1}, Landroidx/core/provider/a;-><init>(Landroidx/core/provider/h$d;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method constructor <init>(Landroidx/core/provider/h$d;Ljava/util/concurrent/Executor;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/core/provider/a;->a:Landroidx/core/provider/h$d;

    .line 3
    iput-object p2, p0, Landroidx/core/provider/a;->b:Ljava/util/concurrent/Executor;

    return-void
.end method

.method private a(I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/provider/a;->a:Landroidx/core/provider/h$d;

    .line 3
    iget-object v1, p0, Landroidx/core/provider/a;->b:Ljava/util/concurrent/Executor;

    .line 5
    new-instance v2, Landroidx/core/provider/a$b;

    .line 7
    invoke-direct {v2, p0, v0, p1}, Landroidx/core/provider/a$b;-><init>(Landroidx/core/provider/a;Landroidx/core/provider/h$d;I)V

    .line 10
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 13
    return-void
.end method

.method private c(Landroid/graphics/Typeface;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/provider/a;->a:Landroidx/core/provider/h$d;

    .line 3
    iget-object v1, p0, Landroidx/core/provider/a;->b:Ljava/util/concurrent/Executor;

    .line 5
    new-instance v2, Landroidx/core/provider/a$a;

    .line 7
    invoke-direct {v2, p0, v0, p1}, Landroidx/core/provider/a$a;-><init>(Landroidx/core/provider/a;Landroidx/core/provider/h$d;Landroid/graphics/Typeface;)V

    .line 10
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 13
    return-void
.end method


# virtual methods
.method b(Landroidx/core/provider/g$e;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/core/provider/g$e;->a()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object p1, p1, Landroidx/core/provider/g$e;->a:Landroid/graphics/Typeface;

    .line 9
    invoke-direct {p0, p1}, Landroidx/core/provider/a;->c(Landroid/graphics/Typeface;)V

    .line 12
    return-void

    .line 13
    :cond_0
    iget p1, p1, Landroidx/core/provider/g$e;->b:I

    .line 15
    invoke-direct {p0, p1}, Landroidx/core/provider/a;->a(I)V

    .line 18
    return-void
.end method
