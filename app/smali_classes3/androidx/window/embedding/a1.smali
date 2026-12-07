.class public final Landroidx/window/embedding/a1;
.super Ljava/lang/Object;
.source "OverlayController.kt"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/window/embedding/a1$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u001eB\u0011\u0008\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0001\u00a2\u0006\u0004\u0008\n\u0010\u000bJ#\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u000cH\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000eH\u0007\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0016\u001a\u00020\u0015H\u0007\u00a2\u0006\u0004\u0008\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001f\u00a8\u0006 "
    }
    d2 = {
        "Landroidx/window/embedding/a1;",
        "",
        "Landroidx/window/embedding/j0;",
        "backend",
        "<init>",
        "(Landroidx/window/embedding/j0;)V",
        "Landroid/os/Bundle;",
        "options",
        "Landroidx/window/embedding/i1;",
        "overlayCreateParams",
        "f",
        "(Landroid/os/Bundle;Landroidx/window/embedding/i1;)Landroid/os/Bundle;",
        "Lkotlin/Function1;",
        "Landroidx/window/embedding/z0;",
        "Landroidx/window/embedding/y0;",
        "calculator",
        "",
        "e",
        "(Lkotlin/jvm/functions/Function1;)V",
        "b",
        "()V",
        "",
        "overlayTag",
        "overlayAttributes",
        "g",
        "(Ljava/lang/String;Landroidx/window/embedding/y0;)V",
        "Lkotlinx/coroutines/flow/i;",
        "Landroidx/window/embedding/j1;",
        "d",
        "(Ljava/lang/String;)Lkotlinx/coroutines/flow/i;",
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
.field public static final b:Landroidx/window/embedding/a1$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final c:I = 0x8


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
    new-instance v0, Landroidx/window/embedding/a1$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/window/embedding/a1;->b:Landroidx/window/embedding/a1$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroidx/window/embedding/j0;)V
    .locals 1
    .param p1    # Landroidx/window/embedding/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    const-string v0, "backend"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Landroidx/window/embedding/a1;->a:Landroidx/window/embedding/j0;

    .line 11
    return-void
.end method

.method public static final synthetic a(Landroidx/window/embedding/a1;)Landroidx/window/embedding/j0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/window/embedding/a1;->a:Landroidx/window/embedding/j0;

    .line 3
    return-object p0
.end method

.method public static final c(Landroid/content/Context;)Landroidx/window/embedding/a1;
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
    sget-object v0, Landroidx/window/embedding/a1;->b:Landroidx/window/embedding/a1$a;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/window/embedding/a1$a;->a(Landroid/content/Context;)Landroidx/window/embedding/a1;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public final b()V
    .locals 1
    .annotation build Landroidx/window/c;
        version = 0x8
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/a1;->a:Landroidx/window/embedding/j0;

    .line 3
    invoke-interface {v0}, Landroidx/window/embedding/j0;->o()V

    .line 6
    return-void
.end method

.method public final d(Ljava/lang/String;)Lkotlinx/coroutines/flow/i;
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x8
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lkotlinx/coroutines/flow/i<",
            "Landroidx/window/embedding/j1;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "overlayTag"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/window/embedding/a1$b;

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Landroidx/window/embedding/a1$b;-><init>(Landroidx/window/embedding/a1;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 12
    invoke-static {v0}, Lkotlinx/coroutines/flow/k;->r(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/i;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final e(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x8
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/window/embedding/z0;",
            "Landroidx/window/embedding/y0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "calculator"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/window/embedding/a1;->a:Landroidx/window/embedding/j0;

    .line 8
    invoke-interface {v0, p1}, Landroidx/window/embedding/j0;->b(Lkotlin/jvm/functions/Function1;)V

    .line 11
    return-void
.end method

.method public final f(Landroid/os/Bundle;Landroidx/window/embedding/i1;)Landroid/os/Bundle;
    .locals 1
    .param p1    # Landroid/os/Bundle;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/embedding/i1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x8
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "options"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "overlayCreateParams"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Landroidx/window/embedding/a1;->a:Landroidx/window/embedding/j0;

    .line 13
    invoke-interface {v0, p1, p2}, Landroidx/window/embedding/j0;->n(Landroid/os/Bundle;Landroidx/window/embedding/i1;)Landroid/os/Bundle;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final g(Ljava/lang/String;Landroidx/window/embedding/y0;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/embedding/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x8
    .end annotation

    .prologue
    .line 1
    const-string v0, "overlayTag"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "overlayAttributes"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Landroidx/window/embedding/a1;->a:Landroidx/window/embedding/j0;

    .line 13
    invoke-interface {v0, p1, p2}, Landroidx/window/embedding/j0;->a(Ljava/lang/String;Landroidx/window/embedding/y0;)V

    .line 16
    return-void
.end method
