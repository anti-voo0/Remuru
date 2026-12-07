.class Landroidx/fragment/app/b1;
.super Ljava/lang/Object;
.source "FragmentViewLifecycleOwner.java"

# interfaces
.implements Landroidx/lifecycle/a0;
.implements Landroidx/savedstate/m;
.implements Landroidx/lifecycle/o2;


# instance fields
.field private final a:Landroidx/fragment/app/Fragment;

.field private final b:Landroidx/lifecycle/n2;

.field private final c:Ljava/lang/Runnable;

.field private d:Landroidx/lifecycle/k2$c;

.field private e:Landroidx/lifecycle/q0;

.field private f:Landroidx/savedstate/l;


# direct methods
.method constructor <init>(Landroidx/fragment/app/Fragment;Landroidx/lifecycle/n2;Ljava/lang/Runnable;)V
    .locals 1
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/lifecycle/n2;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Ljava/lang/Runnable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Landroidx/fragment/app/b1;->e:Landroidx/lifecycle/q0;

    .line 7
    iput-object v0, p0, Landroidx/fragment/app/b1;->f:Landroidx/savedstate/l;

    .line 9
    iput-object p1, p0, Landroidx/fragment/app/b1;->a:Landroidx/fragment/app/Fragment;

    .line 11
    iput-object p2, p0, Landroidx/fragment/app/b1;->b:Landroidx/lifecycle/n2;

    .line 13
    iput-object p3, p0, Landroidx/fragment/app/b1;->c:Ljava/lang/Runnable;

    .line 15
    return-void
.end method


# virtual methods
.method a(Landroidx/lifecycle/d0$a;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/d0$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b1;->e:Landroidx/lifecycle/q0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/lifecycle/q0;->o(Landroidx/lifecycle/d0$a;)V

    .line 6
    return-void
.end method

.method b()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b1;->e:Landroidx/lifecycle/q0;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/lifecycle/q0;

    .line 7
    invoke-direct {v0, p0}, Landroidx/lifecycle/q0;-><init>(Landroidx/lifecycle/o0;)V

    .line 10
    iput-object v0, p0, Landroidx/fragment/app/b1;->e:Landroidx/lifecycle/q0;

    .line 12
    sget-object v0, Landroidx/savedstate/l;->c:Landroidx/savedstate/l$a;

    .line 14
    invoke-virtual {v0, p0}, Landroidx/savedstate/l$a;->b(Landroidx/savedstate/m;)Landroidx/savedstate/l;

    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Landroidx/fragment/app/b1;->f:Landroidx/savedstate/l;

    .line 20
    invoke-virtual {v0}, Landroidx/savedstate/l;->c()V

    .line 23
    iget-object v0, p0, Landroidx/fragment/app/b1;->c:Ljava/lang/Runnable;

    .line 25
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 28
    :cond_0
    return-void
.end method

.method c()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b1;->e:Landroidx/lifecycle/q0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method d(Landroid/os/Bundle;)V
    .locals 1
    .param p1    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b1;->f:Landroidx/savedstate/l;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/savedstate/l;->d(Landroid/os/Bundle;)V

    .line 6
    return-void
.end method

.method e(Landroid/os/Bundle;)V
    .locals 1
    .param p1    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b1;->f:Landroidx/savedstate/l;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/savedstate/l;->e(Landroid/os/Bundle;)V

    .line 6
    return-void
.end method

.method f(Landroidx/lifecycle/d0$b;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/d0$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b1;->e:Landroidx/lifecycle/q0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/lifecycle/q0;->v(Landroidx/lifecycle/d0$b;)V

    .line 6
    return-void
.end method

.method public getDefaultViewModelCreationExtras()Lx2/a;
    .locals 3
    .annotation build Landroidx/annotation/i;
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b1;->a:Landroidx/fragment/app/Fragment;

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 10
    move-result-object v0

    .line 11
    :goto_0
    instance-of v1, v0, Landroid/content/ContextWrapper;

    .line 13
    if-eqz v1, :cond_1

    .line 15
    instance-of v1, v0, Landroid/app/Application;

    .line 17
    if-eqz v1, :cond_0

    .line 19
    check-cast v0, Landroid/app/Application;

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    check-cast v0, Landroid/content/ContextWrapper;

    .line 24
    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 27
    move-result-object v0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v0, 0x0

    .line 30
    :goto_1
    new-instance v1, Lx2/f;

    .line 32
    invoke-direct {v1}, Lx2/f;-><init>()V

    .line 35
    if-eqz v0, :cond_2

    .line 37
    sget-object v2, Landroidx/lifecycle/k2$a;->h:Lx2/a$c;

    .line 39
    invoke-virtual {v1, v2, v0}, Lx2/f;->c(Lx2/a$c;Ljava/lang/Object;)V

    .line 42
    :cond_2
    sget-object v0, Landroidx/lifecycle/p1;->c:Lx2/a$c;

    .line 44
    iget-object v2, p0, Landroidx/fragment/app/b1;->a:Landroidx/fragment/app/Fragment;

    .line 46
    invoke-virtual {v1, v0, v2}, Lx2/f;->c(Lx2/a$c;Ljava/lang/Object;)V

    .line 49
    sget-object v0, Landroidx/lifecycle/p1;->d:Lx2/a$c;

    .line 51
    invoke-virtual {v1, v0, p0}, Lx2/f;->c(Lx2/a$c;Ljava/lang/Object;)V

    .line 54
    iget-object v0, p0, Landroidx/fragment/app/b1;->a:Landroidx/fragment/app/Fragment;

    .line 56
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 59
    move-result-object v0

    .line 60
    if-eqz v0, :cond_3

    .line 62
    sget-object v0, Landroidx/lifecycle/p1;->e:Lx2/a$c;

    .line 64
    iget-object v2, p0, Landroidx/fragment/app/b1;->a:Landroidx/fragment/app/Fragment;

    .line 66
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v1, v0, v2}, Lx2/f;->c(Lx2/a$c;Ljava/lang/Object;)V

    .line 73
    :cond_3
    return-object v1
.end method

.method public getDefaultViewModelProviderFactory()Landroidx/lifecycle/k2$c;
    .locals 4
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b1;->a:Landroidx/fragment/app/Fragment;

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/k2$c;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/fragment/app/b1;->a:Landroidx/fragment/app/Fragment;

    .line 9
    iget-object v1, v1, Landroidx/fragment/app/Fragment;->mDefaultFactory:Landroidx/lifecycle/k2$c;

    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 17
    iput-object v0, p0, Landroidx/fragment/app/b1;->d:Landroidx/lifecycle/k2$c;

    .line 19
    return-object v0

    .line 20
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/b1;->d:Landroidx/lifecycle/k2$c;

    .line 22
    if-nez v0, :cond_3

    .line 24
    iget-object v0, p0, Landroidx/fragment/app/b1;->a:Landroidx/fragment/app/Fragment;

    .line 26
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 33
    move-result-object v0

    .line 34
    :goto_0
    instance-of v1, v0, Landroid/content/ContextWrapper;

    .line 36
    if-eqz v1, :cond_2

    .line 38
    instance-of v1, v0, Landroid/app/Application;

    .line 40
    if-eqz v1, :cond_1

    .line 42
    check-cast v0, Landroid/app/Application;

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    check-cast v0, Landroid/content/ContextWrapper;

    .line 47
    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 50
    move-result-object v0

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const/4 v0, 0x0

    .line 53
    :goto_1
    new-instance v1, Landroidx/lifecycle/u1;

    .line 55
    iget-object v2, p0, Landroidx/fragment/app/b1;->a:Landroidx/fragment/app/Fragment;

    .line 57
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 60
    move-result-object v3

    .line 61
    invoke-direct {v1, v0, v2, v3}, Landroidx/lifecycle/u1;-><init>(Landroid/app/Application;Landroidx/savedstate/m;Landroid/os/Bundle;)V

    .line 64
    iput-object v1, p0, Landroidx/fragment/app/b1;->d:Landroidx/lifecycle/k2$c;

    .line 66
    :cond_3
    iget-object v0, p0, Landroidx/fragment/app/b1;->d:Landroidx/lifecycle/k2$c;

    .line 68
    return-object v0
.end method

.method public getLifecycle()Landroidx/lifecycle/d0;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/b1;->b()V

    .line 4
    iget-object v0, p0, Landroidx/fragment/app/b1;->e:Landroidx/lifecycle/q0;

    .line 6
    return-object v0
.end method

.method public getSavedStateRegistry()Landroidx/savedstate/j;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/b1;->b()V

    .line 4
    iget-object v0, p0, Landroidx/fragment/app/b1;->f:Landroidx/savedstate/l;

    .line 6
    invoke-virtual {v0}, Landroidx/savedstate/l;->b()Landroidx/savedstate/j;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public getViewModelStore()Landroidx/lifecycle/n2;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/b1;->b()V

    .line 4
    iget-object v0, p0, Landroidx/fragment/app/b1;->b:Landroidx/lifecycle/n2;

    .line 6
    return-object v0
.end method
