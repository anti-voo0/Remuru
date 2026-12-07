.class public Landroidx/window/layout/adapter/extensions/g;
.super Landroidx/window/layout/adapter/extensions/f;
.source "ExtensionWindowBackendApi9.kt"


# annotations
.annotation build Landroidx/window/c;
    version = 0x9
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0011\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Landroidx/window/layout/adapter/extensions/g;",
        "Landroidx/window/layout/adapter/extensions/f;",
        "Landroidx/window/extensions/layout/WindowLayoutComponent;",
        "component",
        "Landroidx/window/core/e;",
        "adapter",
        "<init>",
        "(Landroidx/window/extensions/layout/WindowLayoutComponent;Landroidx/window/core/e;)V",
        "Landroid/content/Context;",
        "context",
        "Landroidx/window/layout/v;",
        "b",
        "(Landroid/content/Context;)Landroidx/window/layout/v;",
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
.method public constructor <init>(Landroidx/window/extensions/layout/WindowLayoutComponent;Landroidx/window/core/e;)V
    .locals 1
    .param p1    # Landroidx/window/extensions/layout/WindowLayoutComponent;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/core/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "component"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "adapter"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {p0, p1, p2}, Landroidx/window/layout/adapter/extensions/f;-><init>(Landroidx/window/extensions/layout/WindowLayoutComponent;Landroidx/window/core/e;)V

    .line 14
    return-void
.end method


# virtual methods
.method public b(Landroid/content/Context;)Landroidx/window/layout/v;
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
    sget-object v0, Landroidx/window/layout/adapter/extensions/h;->a:Landroidx/window/layout/adapter/extensions/h;

    .line 8
    invoke-virtual {p0}, Landroidx/window/layout/adapter/extensions/d;->i()Landroidx/window/extensions/layout/WindowLayoutComponent;

    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v1, p1}, Landroidx/window/extensions/layout/WindowLayoutComponent;->getCurrentWindowLayoutInfo(Landroid/content/Context;)Landroidx/window/extensions/layout/WindowLayoutInfo;

    .line 15
    move-result-object v1

    .line 16
    const-string v2, "getCurrentWindowLayoutInfo(...)"

    .line 18
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    invoke-virtual {v0, p1, v1}, Landroidx/window/layout/adapter/extensions/h;->b(Landroid/content/Context;Landroidx/window/extensions/layout/WindowLayoutInfo;)Landroidx/window/layout/v;

    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method
