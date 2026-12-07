.class public Landroidx/core/view/q0;
.super Ljava/lang/Object;
.source "MenuHostHelper.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/view/q0$a;
    }
.end annotation


# instance fields
.field private final a:Ljava/lang/Runnable;

.field private final b:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Landroidx/core/view/t0;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/core/view/t0;",
            "Landroidx/core/view/q0$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Runnable;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/core/view/q0;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 16
    iput-object v0, p0, Landroidx/core/view/q0;->c:Ljava/util/Map;

    .line 18
    iput-object p1, p0, Landroidx/core/view/q0;->a:Ljava/lang/Runnable;

    .line 20
    return-void
.end method

.method public static a(Landroidx/core/view/q0;Landroidx/lifecycle/d0$b;Landroidx/core/view/t0;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-static {p1}, Landroidx/lifecycle/d0$a;->g(Landroidx/lifecycle/d0$b;)Landroidx/lifecycle/d0$a;

    .line 7
    move-result-object p3

    .line 8
    if-ne p4, p3, :cond_0

    .line 10
    invoke-virtual {p0, p2}, Landroidx/core/view/q0;->c(Landroidx/core/view/t0;)V

    .line 13
    return-void

    .line 14
    :cond_0
    sget-object p3, Landroidx/lifecycle/d0$a;->ON_DESTROY:Landroidx/lifecycle/d0$a;

    .line 16
    if-ne p4, p3, :cond_1

    .line 18
    invoke-virtual {p0, p2}, Landroidx/core/view/q0;->j(Landroidx/core/view/t0;)V

    .line 21
    return-void

    .line 22
    :cond_1
    sget-object p3, Landroidx/lifecycle/d0$a;->Companion:Landroidx/lifecycle/d0$a$a;

    .line 24
    invoke-virtual {p3, p1}, Landroidx/lifecycle/d0$a$a;->a(Landroidx/lifecycle/d0$b;)Landroidx/lifecycle/d0$a;

    .line 27
    move-result-object p1

    .line 28
    if-ne p4, p1, :cond_2

    .line 30
    iget-object p1, p0, Landroidx/core/view/q0;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 32
    invoke-virtual {p1, p2}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 35
    iget-object p0, p0, Landroidx/core/view/q0;->a:Ljava/lang/Runnable;

    .line 37
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 40
    :cond_2
    return-void
.end method

.method public static synthetic b(Landroidx/core/view/q0;Landroidx/core/view/t0;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    sget-object p2, Landroidx/lifecycle/d0$a;->ON_DESTROY:Landroidx/lifecycle/d0$a;

    .line 6
    if-ne p3, p2, :cond_0

    .line 8
    invoke-virtual {p0, p1}, Landroidx/core/view/q0;->j(Landroidx/core/view/t0;)V

    .line 11
    :cond_0
    return-void
.end method


# virtual methods
.method public c(Landroidx/core/view/t0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/q0;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    iget-object p1, p0, Landroidx/core/view/q0;->a:Ljava/lang/Runnable;

    .line 8
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 11
    return-void
.end method

.method public d(Landroidx/core/view/t0;Landroidx/lifecycle/o0;)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/core/view/q0;->c(Landroidx/core/view/t0;)V

    .line 4
    invoke-interface {p2}, Landroidx/lifecycle/o0;->getLifecycle()Landroidx/lifecycle/d0;

    .line 7
    move-result-object p2

    .line 8
    iget-object v0, p0, Landroidx/core/view/q0;->c:Ljava/util/Map;

    .line 10
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroidx/core/view/q0$a;

    .line 16
    if-eqz v0, :cond_0

    .line 18
    invoke-virtual {v0}, Landroidx/core/view/q0$a;->a()V

    .line 21
    :cond_0
    new-instance v0, Landroidx/core/view/p0;

    .line 23
    invoke-direct {v0, p0, p1}, Landroidx/core/view/p0;-><init>(Landroidx/core/view/q0;Landroidx/core/view/t0;)V

    .line 26
    iget-object v1, p0, Landroidx/core/view/q0;->c:Ljava/util/Map;

    .line 28
    new-instance v2, Landroidx/core/view/q0$a;

    .line 30
    invoke-direct {v2, p2, v0}, Landroidx/core/view/q0$a;-><init>(Landroidx/lifecycle/d0;Landroidx/lifecycle/j0;)V

    .line 33
    invoke-interface {v1, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    return-void
.end method

.method public e(Landroidx/core/view/t0;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$b;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "LambdaLast"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p2}, Landroidx/lifecycle/o0;->getLifecycle()Landroidx/lifecycle/d0;

    .line 4
    move-result-object p2

    .line 5
    iget-object v0, p0, Landroidx/core/view/q0;->c:Ljava/util/Map;

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroidx/core/view/q0$a;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-virtual {v0}, Landroidx/core/view/q0$a;->a()V

    .line 18
    :cond_0
    new-instance v0, Landroidx/core/view/o0;

    .line 20
    invoke-direct {v0, p0, p3, p1}, Landroidx/core/view/o0;-><init>(Landroidx/core/view/q0;Landroidx/lifecycle/d0$b;Landroidx/core/view/t0;)V

    .line 23
    iget-object p3, p0, Landroidx/core/view/q0;->c:Ljava/util/Map;

    .line 25
    new-instance v1, Landroidx/core/view/q0$a;

    .line 27
    invoke-direct {v1, p2, v0}, Landroidx/core/view/q0$a;-><init>(Landroidx/lifecycle/d0;Landroidx/lifecycle/j0;)V

    .line 30
    invoke-interface {p3, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    return-void
.end method

.method public f(Landroid/view/Menu;Landroid/view/MenuInflater;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/q0;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroidx/core/view/t0;

    .line 19
    invoke-interface {v1, p1, p2}, Landroidx/core/view/t0;->a(Landroid/view/Menu;Landroid/view/MenuInflater;)V

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public g(Landroid/view/Menu;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/q0;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroidx/core/view/t0;

    .line 19
    invoke-interface {v1, p1}, Landroidx/core/view/t0;->b(Landroid/view/Menu;)V

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public h(Landroid/view/MenuItem;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/q0;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroidx/core/view/t0;

    .line 19
    invoke-interface {v1, p1}, Landroidx/core/view/t0;->d(Landroid/view/MenuItem;)Z

    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 25
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_1
    const/4 p1, 0x0

    .line 28
    return p1
.end method

.method public i(Landroid/view/Menu;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/q0;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroidx/core/view/t0;

    .line 19
    invoke-interface {v1, p1}, Landroidx/core/view/t0;->c(Landroid/view/Menu;)V

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public j(Landroidx/core/view/t0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/q0;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 6
    iget-object v0, p0, Landroidx/core/view/q0;->c:Ljava/util/Map;

    .line 8
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Landroidx/core/view/q0$a;

    .line 14
    if-eqz p1, :cond_0

    .line 16
    invoke-virtual {p1}, Landroidx/core/view/q0$a;->a()V

    .line 19
    :cond_0
    iget-object p1, p0, Landroidx/core/view/q0;->a:Ljava/lang/Runnable;

    .line 21
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 24
    return-void
.end method
