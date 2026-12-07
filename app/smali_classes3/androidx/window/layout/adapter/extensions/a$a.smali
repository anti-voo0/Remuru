.class public final Landroidx/window/layout/adapter/extensions/a$a;
.super Ljava/lang/Object;
.source "ExtensionWindowBackend.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/window/layout/adapter/extensions/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/window/layout/adapter/extensions/a$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/window/extensions/layout/WindowLayoutComponent;",
        "component",
        "Landroidx/window/core/e;",
        "adapter",
        "Lh4/a;",
        "a",
        "(Landroidx/window/extensions/layout/WindowLayoutComponent;Landroidx/window/core/e;)Lh4/a;",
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


# virtual methods
.method public final a(Landroidx/window/extensions/layout/WindowLayoutComponent;Landroidx/window/core/e;)Lh4/a;
    .locals 2
    .param p1    # Landroidx/window/extensions/layout/WindowLayoutComponent;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/core/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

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
    sget-object v0, Landroidx/window/core/h;->a:Landroidx/window/core/h;

    .line 13
    invoke-virtual {v0}, Landroidx/window/core/h;->a()I

    .line 16
    move-result v0

    .line 17
    const/16 v1, 0x9

    .line 19
    if-lt v0, v1, :cond_0

    .line 21
    new-instance v0, Landroidx/window/layout/adapter/extensions/g;

    .line 23
    invoke-direct {v0, p1, p2}, Landroidx/window/layout/adapter/extensions/g;-><init>(Landroidx/window/extensions/layout/WindowLayoutComponent;Landroidx/window/core/e;)V

    .line 26
    return-object v0

    .line 27
    :cond_0
    const/4 v1, 0x6

    .line 28
    if-lt v0, v1, :cond_1

    .line 30
    new-instance v0, Landroidx/window/layout/adapter/extensions/f;

    .line 32
    invoke-direct {v0, p1, p2}, Landroidx/window/layout/adapter/extensions/f;-><init>(Landroidx/window/extensions/layout/WindowLayoutComponent;Landroidx/window/core/e;)V

    .line 35
    return-object v0

    .line 36
    :cond_1
    const/4 v1, 0x2

    .line 37
    if-lt v0, v1, :cond_2

    .line 39
    new-instance v0, Landroidx/window/layout/adapter/extensions/e;

    .line 41
    invoke-direct {v0, p1, p2}, Landroidx/window/layout/adapter/extensions/e;-><init>(Landroidx/window/extensions/layout/WindowLayoutComponent;Landroidx/window/core/e;)V

    .line 44
    return-object v0

    .line 45
    :cond_2
    const/4 v1, 0x1

    .line 46
    if-ne v0, v1, :cond_3

    .line 48
    new-instance v0, Landroidx/window/layout/adapter/extensions/d;

    .line 50
    invoke-direct {v0, p1, p2}, Landroidx/window/layout/adapter/extensions/d;-><init>(Landroidx/window/extensions/layout/WindowLayoutComponent;Landroidx/window/core/e;)V

    .line 53
    return-object v0

    .line 54
    :cond_3
    new-instance p1, Landroidx/window/layout/adapter/extensions/c;

    .line 56
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 59
    return-object p1
.end method
