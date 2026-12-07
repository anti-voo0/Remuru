.class public final Landroidx/window/embedding/v0$b;
.super Ljava/lang/Object;
.source "ExtensionEmbeddingBackend.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/window/embedding/v0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0019\u0010\u0010\u001a\u00020\u000f2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001b"
    }
    d2 = {
        "Landroidx/window/embedding/v0$b;",
        "",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "applicationContext",
        "Landroidx/window/embedding/s0;",
        "b",
        "(Landroid/content/Context;)Landroidx/window/embedding/s0;",
        "context",
        "Landroidx/window/embedding/j0;",
        "a",
        "(Landroid/content/Context;)Landroidx/window/embedding/j0;",
        "",
        "extensionVersion",
        "",
        "c",
        "(Ljava/lang/Integer;)Z",
        "Landroidx/window/embedding/v0;",
        "globalInstance",
        "Landroidx/window/embedding/v0;",
        "Ljava/util/concurrent/locks/ReentrantLock;",
        "globalLock",
        "Ljava/util/concurrent/locks/ReentrantLock;",
        "",
        "TAG",
        "Ljava/lang/String;",
        "window_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final b(Landroid/content/Context;)Landroidx/window/embedding/s0;
    .locals 11

    .prologue
    .line 1
    sget-object v0, Landroidx/window/h;->b:Landroidx/window/h$a;

    .line 3
    invoke-virtual {v0}, Landroidx/window/h$a;->a()Landroidx/window/h;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/window/h;->c()I

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    :try_start_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {p0, v2}, Landroidx/window/embedding/v0$b;->c(Ljava/lang/Integer;)Z

    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_2

    .line 22
    sget-object v2, Landroidx/window/embedding/q0;->i:Landroidx/window/embedding/q0$a;

    .line 24
    invoke-virtual {v2}, Landroidx/window/embedding/q0$a;->e()Z

    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_2

    .line 30
    const-class v3, Landroidx/window/embedding/j0;

    .line 32
    invoke-virtual {v3}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 35
    move-result-object v3

    .line 36
    if-eqz v3, :cond_2

    .line 38
    invoke-virtual {v2}, Landroidx/window/embedding/q0$a;->b()Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;

    .line 41
    move-result-object v5

    .line 42
    new-instance v6, Landroidx/window/embedding/x;

    .line 44
    new-instance v2, Landroidx/window/core/k;

    .line 46
    invoke-direct {v2, v3}, Landroidx/window/core/k;-><init>(Ljava/lang/ClassLoader;)V

    .line 49
    invoke-direct {v6, v2}, Landroidx/window/embedding/x;-><init>(Landroidx/window/core/k;)V

    .line 52
    new-instance v4, Landroidx/window/embedding/q0;

    .line 54
    new-instance v7, Landroidx/window/core/e;

    .line 56
    invoke-direct {v7, v3}, Landroidx/window/core/e;-><init>(Ljava/lang/ClassLoader;)V

    .line 59
    const/16 v2, 0x8

    .line 61
    if-lt v0, v2, :cond_0

    .line 63
    new-instance v2, Landroidx/window/embedding/h1;

    .line 65
    invoke-direct {v2, v5, v6}, Landroidx/window/embedding/h1;-><init>(Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;Landroidx/window/embedding/x;)V

    .line 68
    move-object v9, v2

    .line 69
    goto :goto_0

    .line 70
    :catchall_0
    move-exception v0

    .line 71
    move-object p1, v0

    .line 72
    goto :goto_3

    .line 73
    :cond_0
    move-object v9, v1

    .line 74
    :goto_0
    const/4 v2, 0x6

    .line 75
    if-lt v0, v2, :cond_1

    .line 77
    new-instance v0, Landroidx/window/embedding/k;

    .line 79
    invoke-direct {v0, v5}, Landroidx/window/embedding/k;-><init>(Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;)V

    .line 82
    move-object v10, v0

    .line 83
    :goto_1
    move-object v8, p1

    .line 84
    goto :goto_2

    .line 85
    :cond_1
    move-object v10, v1

    .line 86
    goto :goto_1

    .line 87
    :goto_2
    invoke-direct/range {v4 .. v10}, Landroidx/window/embedding/q0;-><init>(Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;Landroidx/window/embedding/x;Landroidx/window/core/e;Landroid/content/Context;Landroidx/window/embedding/h1;Landroidx/window/embedding/k;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    return-object v4

    .line 91
    :goto_3
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 94
    :cond_2
    return-object v1
.end method


# virtual methods
.method public final a(Landroid/content/Context;)Landroidx/window/embedding/j0;
    .locals 3
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {}, Landroidx/window/embedding/v0;->D()Landroidx/window/embedding/v0;

    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_1

    .line 12
    invoke-static {}, Landroidx/window/embedding/v0;->E()Ljava/util/concurrent/locks/ReentrantLock;

    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 19
    :try_start_0
    invoke-static {}, Landroidx/window/embedding/v0;->D()Landroidx/window/embedding/v0;

    .line 22
    move-result-object v1

    .line 23
    if-nez v1, :cond_0

    .line 25
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 28
    move-result-object p1

    .line 29
    sget-object v1, Landroidx/window/embedding/v0;->h:Landroidx/window/embedding/v0$b;

    .line 31
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 34
    invoke-direct {v1, p1}, Landroidx/window/embedding/v0$b;->b(Landroid/content/Context;)Landroidx/window/embedding/s0;

    .line 37
    move-result-object v1

    .line 38
    new-instance v2, Landroidx/window/embedding/v0;

    .line 40
    invoke-direct {v2, p1, v1}, Landroidx/window/embedding/v0;-><init>(Landroid/content/Context;Landroidx/window/embedding/s0;)V

    .line 43
    invoke-static {v2}, Landroidx/window/embedding/v0;->F(Landroidx/window/embedding/v0;)V

    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception p1

    .line 48
    goto :goto_1

    .line 49
    :cond_0
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 54
    goto :goto_2

    .line 55
    :goto_1
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 58
    throw p1

    .line 59
    :cond_1
    :goto_2
    invoke-static {}, Landroidx/window/embedding/v0;->D()Landroidx/window/embedding/v0;

    .line 62
    move-result-object p1

    .line 63
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 66
    return-object p1
.end method

.method public final c(Ljava/lang/Integer;)Z
    .locals 2
    .param p1    # Ljava/lang/Integer;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 8
    move-result p1

    .line 9
    const/4 v1, 0x1

    .line 10
    if-lt p1, v1, :cond_1

    .line 12
    return v1

    .line 13
    :cond_1
    return v0
.end method
