.class public Landroidx/window/layout/adapter/extensions/f;
.super Landroidx/window/layout/adapter/extensions/e;
.source "ExtensionWindowBackendApi6.kt"


# annotations
.annotation build Landroidx/window/c;
    version = 0x6
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0011\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u001a\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00088VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\u000b\u00a8\u0006\r"
    }
    d2 = {
        "Landroidx/window/layout/adapter/extensions/f;",
        "Landroidx/window/layout/adapter/extensions/e;",
        "Landroidx/window/extensions/layout/WindowLayoutComponent;",
        "component",
        "Landroidx/window/core/e;",
        "adapter",
        "<init>",
        "(Landroidx/window/extensions/layout/WindowLayoutComponent;Landroidx/window/core/e;)V",
        "",
        "Landroidx/window/layout/m;",
        "c",
        "()Ljava/util/List;",
        "supportedPostures",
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
    invoke-direct {p0, p1, p2}, Landroidx/window/layout/adapter/extensions/e;-><init>(Landroidx/window/extensions/layout/WindowLayoutComponent;Landroidx/window/core/e;)V

    .line 14
    return-void
.end method


# virtual methods
.method public c()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/window/layout/m;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/window/layout/adapter/extensions/h;->a:Landroidx/window/layout/adapter/extensions/h;

    .line 3
    invoke-virtual {p0}, Landroidx/window/layout/adapter/extensions/d;->i()Landroidx/window/extensions/layout/WindowLayoutComponent;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, Landroidx/window/extensions/layout/WindowLayoutComponent;->getSupportedWindowFeatures()Landroidx/window/extensions/layout/SupportedWindowFeatures;

    .line 10
    move-result-object v1

    .line 11
    const-string v2, "getSupportedWindowFeatures(...)"

    .line 13
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-virtual {v0, v1}, Landroidx/window/layout/adapter/extensions/h;->d(Landroidx/window/extensions/layout/SupportedWindowFeatures;)Ljava/util/List;

    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method
