.class public final Landroidx/lifecycle/b0;
.super Ljava/lang/Object;
.source "LegacySavedStateHandleController.android.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/lifecycle/b0$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0007\u0008\u00c0\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J3\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u00082\u0008\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00088\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u0016\u00a8\u0006\u0018"
    }
    d2 = {
        "Landroidx/lifecycle/b0;",
        "",
        "<init>",
        "()V",
        "Landroidx/savedstate/j;",
        "registry",
        "Landroidx/lifecycle/d0;",
        "lifecycle",
        "",
        "key",
        "Landroid/os/Bundle;",
        "defaultArgs",
        "Landroidx/lifecycle/o1;",
        "b",
        "(Landroidx/savedstate/j;Landroidx/lifecycle/d0;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/lifecycle/o1;",
        "Landroidx/lifecycle/g2;",
        "viewModel",
        "",
        "a",
        "(Landroidx/lifecycle/g2;Landroidx/savedstate/j;Landroidx/lifecycle/d0;)V",
        "c",
        "(Landroidx/savedstate/j;Landroidx/lifecycle/d0;)V",
        "Ljava/lang/String;",
        "TAG_SAVED_STATE_HANDLE_CONTROLLER",
        "lifecycle-viewmodel-savedstate_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Landroidx/lifecycle/b0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "androidx.lifecycle.savedstate.vm.tag"

    sput-object v0, Landroidx/lifecycle/b0;->b:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/lifecycle/b0;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/lifecycle/b0;->a:Landroidx/lifecycle/b0;

    .line 8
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

.method public static final a(Landroidx/lifecycle/g2;Landroidx/savedstate/j;Landroidx/lifecycle/d0;)V
    .locals 1
    .param p0    # Landroidx/lifecycle/g2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/savedstate/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/lifecycle/d0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .prologue
    .line 1
    const-string v0, "viewModel"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "registry"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "lifecycle"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "androidx.lifecycle.savedstate.vm.tag"

    .line 18
    invoke-virtual {p0, v0}, Landroidx/lifecycle/g2;->getCloseable(Ljava/lang/String;)Ljava/lang/AutoCloseable;

    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Landroidx/lifecycle/o1;

    .line 24
    if-eqz p0, :cond_0

    .line 26
    invoke-virtual {p0}, Landroidx/lifecycle/o1;->c()Z

    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_0

    .line 32
    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/o1;->a(Landroidx/savedstate/j;Landroidx/lifecycle/d0;)V

    .line 35
    sget-object p0, Landroidx/lifecycle/b0;->a:Landroidx/lifecycle/b0;

    .line 37
    invoke-direct {p0, p1, p2}, Landroidx/lifecycle/b0;->c(Landroidx/savedstate/j;Landroidx/lifecycle/d0;)V

    .line 40
    :cond_0
    return-void
.end method

.method public static final b(Landroidx/savedstate/j;Landroidx/lifecycle/d0;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/lifecycle/o1;
    .locals 2
    .param p0    # Landroidx/savedstate/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/lifecycle/d0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "registry"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "lifecycle"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 14
    invoke-virtual {p0, p2}, Landroidx/savedstate/j;->a(Ljava/lang/String;)Landroid/os/Bundle;

    .line 17
    move-result-object v0

    .line 18
    sget-object v1, Landroidx/lifecycle/m1;->c:Landroidx/lifecycle/m1$a;

    .line 20
    invoke-virtual {v1, v0, p3}, Landroidx/lifecycle/m1$a;->a(Landroid/os/Bundle;Landroid/os/Bundle;)Landroidx/lifecycle/m1;

    .line 23
    move-result-object p3

    .line 24
    new-instance v0, Landroidx/lifecycle/o1;

    .line 26
    invoke-direct {v0, p2, p3}, Landroidx/lifecycle/o1;-><init>(Ljava/lang/String;Landroidx/lifecycle/m1;)V

    .line 29
    invoke-virtual {v0, p0, p1}, Landroidx/lifecycle/o1;->a(Landroidx/savedstate/j;Landroidx/lifecycle/d0;)V

    .line 32
    sget-object p2, Landroidx/lifecycle/b0;->a:Landroidx/lifecycle/b0;

    .line 34
    invoke-direct {p2, p0, p1}, Landroidx/lifecycle/b0;->c(Landroidx/savedstate/j;Landroidx/lifecycle/d0;)V

    .line 37
    return-object v0
.end method

.method private final c(Landroidx/savedstate/j;Landroidx/lifecycle/d0;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/lifecycle/d0;->d()Landroidx/lifecycle/d0$b;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/lifecycle/d0$b;->INITIALIZED:Landroidx/lifecycle/d0$b;

    .line 7
    if-eq v0, v1, :cond_1

    .line 9
    sget-object v1, Landroidx/lifecycle/d0$b;->STARTED:Landroidx/lifecycle/d0$b;

    .line 11
    invoke-virtual {v0, v1}, Landroidx/lifecycle/d0$b;->c(Landroidx/lifecycle/d0$b;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v0, Landroidx/lifecycle/b0$b;

    .line 20
    invoke-direct {v0, p2, p1}, Landroidx/lifecycle/b0$b;-><init>(Landroidx/lifecycle/d0;Landroidx/savedstate/j;)V

    .line 23
    invoke-virtual {p2, v0}, Landroidx/lifecycle/d0;->c(Landroidx/lifecycle/n0;)V

    .line 26
    return-void

    .line 27
    :cond_1
    :goto_0
    const-class p2, Landroidx/lifecycle/b0$a;

    .line 29
    invoke-virtual {p1, p2}, Landroidx/savedstate/j;->e(Ljava/lang/Class;)V

    .line 32
    return-void
.end method
