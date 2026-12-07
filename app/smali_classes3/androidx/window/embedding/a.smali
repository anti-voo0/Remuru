.class public final Landroidx/window/embedding/a;
.super Ljava/lang/Object;
.source "ActivityEmbeddingController.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/window/embedding/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000  2\u00020\u0001:\u0001\"B\u0011\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000bH\u0001\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00152\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0013H\u0007\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0015H\u0007\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u001d\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008 \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#\u00a8\u0006$"
    }
    d2 = {
        "Landroidx/window/embedding/a;",
        "",
        "Landroidx/window/embedding/j0;",
        "backend",
        "<init>",
        "(Landroidx/window/embedding/j0;)V",
        "Landroid/app/Activity;",
        "activity",
        "",
        "g",
        "(Landroid/app/Activity;)Z",
        "Landroidx/window/embedding/h;",
        "d",
        "(Landroid/app/Activity;)Landroidx/window/embedding/h;",
        "Landroid/os/Bundle;",
        "options",
        "activityStack",
        "i",
        "(Landroid/os/Bundle;Landroidx/window/embedding/h;)Landroid/os/Bundle;",
        "",
        "activityStacks",
        "",
        "c",
        "(Ljava/util/Set;)V",
        "Landroidx/window/embedding/r0;",
        "embeddingConfiguration",
        "h",
        "(Landroidx/window/embedding/r0;)V",
        "f",
        "()V",
        "Lkotlinx/coroutines/flow/i;",
        "Landroidx/window/embedding/m;",
        "b",
        "(Landroid/app/Activity;)Lkotlinx/coroutines/flow/i;",
        "a",
        "Landroidx/window/embedding/j0;",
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


# static fields
.field public static final b:Landroidx/window/embedding/a$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Landroidx/window/embedding/j0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/a$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/window/embedding/a;->b:Landroidx/window/embedding/a$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroidx/window/embedding/j0;)V
    .locals 1
    .param p1    # Landroidx/window/embedding/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "backend"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Landroidx/window/embedding/a;->a:Landroidx/window/embedding/j0;

    .line 11
    return-void
.end method

.method public static final synthetic a(Landroidx/window/embedding/a;)Landroidx/window/embedding/j0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/window/embedding/a;->a:Landroidx/window/embedding/j0;

    .line 3
    return-object p0
.end method

.method public static final e(Landroid/content/Context;)Landroidx/window/embedding/a;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/window/embedding/a;->b:Landroidx/window/embedding/a$a;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/window/embedding/a$a;->a(Landroid/content/Context;)Landroidx/window/embedding/a;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public final b(Landroid/app/Activity;)Lkotlinx/coroutines/flow/i;
    .locals 2
    .param p1    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x6
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            ")",
            "Lkotlinx/coroutines/flow/i<",
            "Landroidx/window/embedding/m;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "activity"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/window/embedding/a$b;

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Landroidx/window/embedding/a$b;-><init>(Landroidx/window/embedding/a;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)V

    .line 12
    invoke-static {v0}, Lkotlinx/coroutines/flow/k;->r(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/i;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final c(Ljava/util/Set;)V
    .locals 1
    .param p1    # Ljava/util/Set;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x5
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Landroidx/window/embedding/h;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "activityStacks"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/window/embedding/a;->a:Landroidx/window/embedding/j0;

    .line 8
    invoke-interface {v0, p1}, Landroidx/window/embedding/j0;->d(Ljava/util/Set;)V

    .line 11
    return-void
.end method

.method public final d(Landroid/app/Activity;)Landroidx/window/embedding/h;
    .locals 1
    .param p1    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "activity"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/window/embedding/a;->a:Landroidx/window/embedding/j0;

    .line 8
    invoke-interface {v0, p1}, Landroidx/window/embedding/j0;->z(Landroid/app/Activity;)Landroidx/window/embedding/h;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final f()V
    .locals 1
    .annotation build Landroidx/window/c;
        version = 0x3
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/a;->a:Landroidx/window/embedding/j0;

    .line 3
    invoke-interface {v0}, Landroidx/window/embedding/j0;->g()V

    .line 6
    return-void
.end method

.method public final g(Landroid/app/Activity;)Z
    .locals 1
    .param p1    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "activity"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/window/embedding/a;->a:Landroidx/window/embedding/j0;

    .line 8
    invoke-interface {v0, p1}, Landroidx/window/embedding/j0;->m(Landroid/app/Activity;)Z

    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public final h(Landroidx/window/embedding/r0;)V
    .locals 1
    .param p1    # Landroidx/window/embedding/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x5
    .end annotation

    .prologue
    .line 1
    const-string v0, "embeddingConfiguration"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/window/embedding/a;->a:Landroidx/window/embedding/j0;

    .line 8
    invoke-interface {v0, p1}, Landroidx/window/embedding/j0;->l(Landroidx/window/embedding/r0;)V

    .line 11
    return-void
.end method

.method public final i(Landroid/os/Bundle;Landroidx/window/embedding/h;)Landroid/os/Bundle;
    .locals 1
    .param p1    # Landroid/os/Bundle;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/embedding/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x5
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "options"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "activityStack"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Landroidx/window/embedding/a;->a:Landroidx/window/embedding/j0;

    .line 13
    invoke-interface {v0, p1, p2}, Landroidx/window/embedding/j0;->j(Landroid/os/Bundle;Landroidx/window/embedding/h;)Landroid/os/Bundle;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
