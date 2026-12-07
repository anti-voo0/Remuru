.class public final Landroidx/window/layout/util/w;
.super Ljava/lang/Object;
.source "WindowMetricsCompatHelper.kt"

# interfaces
.implements Landroidx/window/layout/util/u;


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x22
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00082\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0010\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroidx/window/layout/util/w;",
        "Landroidx/window/layout/util/u;",
        "<init>",
        "()V",
        "Landroid/view/WindowMetrics;",
        "windowMetrics",
        "",
        "density",
        "Landroidx/window/layout/w;",
        "a",
        "(Landroid/view/WindowMetrics;F)Landroidx/window/layout/w;",
        "Landroid/content/Context;",
        "context",
        "Landroidx/window/layout/util/l;",
        "densityCompatHelper",
        "b",
        "(Landroid/content/Context;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;",
        "Landroid/app/Activity;",
        "activity",
        "c",
        "(Landroid/app/Activity;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;",
        "d",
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
.field public static final b:Landroidx/window/layout/util/w;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/window/layout/util/w;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/window/layout/util/w;->b:Landroidx/window/layout/util/w;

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


# virtual methods
.method public a(Landroid/view/WindowMetrics;F)Landroidx/window/layout/w;
    .locals 2
    .param p1    # Landroid/view/WindowMetrics;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string p2, "windowMetrics"

    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance p2, Landroidx/window/layout/w;

    .line 8
    invoke-virtual {p1}, Landroid/view/WindowMetrics;->getBounds()Landroid/graphics/Rect;

    .line 11
    move-result-object v0

    .line 12
    const-string v1, "getBounds(...)"

    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    invoke-virtual {p1}, Landroid/view/WindowMetrics;->getDensity()F

    .line 20
    move-result p1

    .line 21
    invoke-direct {p2, v0, p1}, Landroidx/window/layout/w;-><init>(Landroid/graphics/Rect;F)V

    .line 24
    return-object p2
.end method

.method public b(Landroid/content/Context;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/layout/util/l;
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
    const-string v0, "densityCompatHelper"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->isUiContext()Z

    .line 14
    move-result p2

    .line 15
    const-class v0, Landroid/view/WindowManager;

    .line 17
    if-eqz p2, :cond_0

    .line 19
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Landroid/view/WindowManager;

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Landroid/view/WindowManager;

    .line 36
    :goto_0
    new-instance p2, Landroidx/window/layout/w;

    .line 38
    invoke-interface {p1}, Landroid/view/WindowManager;->getCurrentWindowMetrics()Landroid/view/WindowMetrics;

    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Landroid/view/WindowMetrics;->getBounds()Landroid/graphics/Rect;

    .line 45
    move-result-object v0

    .line 46
    const-string v1, "getBounds(...)"

    .line 48
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    invoke-interface {p1}, Landroid/view/WindowManager;->getCurrentWindowMetrics()Landroid/view/WindowMetrics;

    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p1}, Landroid/view/WindowMetrics;->getDensity()F

    .line 58
    move-result p1

    .line 59
    invoke-direct {p2, v0, p1}, Landroidx/window/layout/w;-><init>(Landroid/graphics/Rect;F)V

    .line 62
    return-object p2
.end method

.method public c(Landroid/app/Activity;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;
    .locals 1
    .param p1    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/layout/util/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "activity"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "densityCompatHelper"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    sget-object v0, Landroidx/window/layout/util/v;->b:Landroidx/window/layout/util/v;

    .line 13
    invoke-virtual {v0, p1, p2}, Landroidx/window/layout/util/v;->c(Landroid/app/Activity;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public d(Landroid/content/Context;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/layout/util/l;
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
    const-string v0, "densityCompatHelper"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    sget-object v0, Landroidx/window/layout/util/v;->b:Landroidx/window/layout/util/v;

    .line 13
    invoke-virtual {v0, p1, p2}, Landroidx/window/layout/util/v;->d(Landroid/content/Context;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
