.class public final Landroidx/window/layout/util/x;
.super Ljava/lang/Object;
.source "WindowMetricsCompatHelper.kt"

# interfaces
.implements Landroidx/window/layout/util/u;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c0\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00082\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0010\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroidx/window/layout/util/x;",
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
.field public static final b:Landroidx/window/layout/util/x;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/window/layout/util/x;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/window/layout/util/x;->b:Landroidx/window/layout/util/x;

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
    .locals 0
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
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 8
    const-string p2, "translateWindowMetrics not available before API30"

    .line 10
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 13
    throw p1
.end method

.method public b(Landroid/content/Context;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;
    .locals 4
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
    sget-object v0, Landroidx/window/layout/util/k;->a:Landroidx/window/layout/util/k;

    .line 13
    invoke-virtual {v0, p1}, Landroidx/window/layout/util/k;->a(Landroid/content/Context;)Landroid/content/Context;

    .line 16
    move-result-object v0

    .line 17
    instance-of v1, v0, Landroid/app/Activity;

    .line 19
    if-eqz v1, :cond_0

    .line 21
    check-cast v0, Landroid/app/Activity;

    .line 23
    invoke-virtual {p0, v0, p2}, Landroidx/window/layout/util/x;->c(Landroid/app/Activity;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;

    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :cond_0
    instance-of v1, v0, Landroid/inputmethodservice/InputMethodService;

    .line 30
    if-nez v1, :cond_2

    .line 32
    instance-of v0, v0, Landroid/app/Application;

    .line 34
    if-eqz v0, :cond_1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 39
    const-string p2, "Must provide a UiContext or Application Context"

    .line 41
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 44
    throw p1

    .line 45
    :cond_2
    :goto_0
    const-string v0, "window"

    .line 47
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 50
    move-result-object v0

    .line 51
    const-string v1, "null cannot be cast to non-null type android.view.WindowManager"

    .line 53
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    check-cast v0, Landroid/view/WindowManager;

    .line 58
    sget-object v1, Landroidx/window/layout/util/t;->a:Landroidx/window/layout/util/t;

    .line 60
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 63
    move-result-object v0

    .line 64
    const-string v2, "getDefaultDisplay(...)"

    .line 66
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    invoke-virtual {v1, v0}, Landroidx/window/layout/util/t;->a(Landroid/view/Display;)Landroid/graphics/Point;

    .line 72
    move-result-object v0

    .line 73
    new-instance v1, Landroid/graphics/Rect;

    .line 75
    iget v2, v0, Landroid/graphics/Point;->x:I

    .line 77
    iget v0, v0, Landroid/graphics/Point;->y:I

    .line 79
    const/4 v3, 0x0

    .line 80
    invoke-direct {v1, v3, v3, v2, v0}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 83
    new-instance v0, Landroidx/window/layout/w;

    .line 85
    invoke-interface {p2, p1}, Landroidx/window/layout/util/l;->a(Landroid/content/Context;)F

    .line 88
    move-result p1

    .line 89
    invoke-direct {v0, v1, p1}, Landroidx/window/layout/w;-><init>(Landroid/graphics/Rect;F)V

    .line 92
    return-object v0
.end method

.method public c(Landroid/app/Activity;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;
    .locals 3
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
    new-instance v0, Landroidx/window/layout/w;

    .line 13
    new-instance v1, Landroidx/window/core/c;

    .line 15
    sget-object v2, Landroidx/window/layout/util/b;->a:Landroidx/window/layout/util/b$a;

    .line 17
    invoke-virtual {v2}, Landroidx/window/layout/util/b$a;->a()Landroidx/window/layout/util/b;

    .line 20
    move-result-object v2

    .line 21
    invoke-interface {v2, p1}, Landroidx/window/layout/util/b;->a(Landroid/app/Activity;)Landroid/graphics/Rect;

    .line 24
    move-result-object v2

    .line 25
    invoke-direct {v1, v2}, Landroidx/window/core/c;-><init>(Landroid/graphics/Rect;)V

    .line 28
    invoke-interface {p2, p1}, Landroidx/window/layout/util/l;->a(Landroid/content/Context;)F

    .line 31
    move-result p1

    .line 32
    invoke-direct {v0, v1, p1}, Landroidx/window/layout/w;-><init>(Landroidx/window/core/c;F)V

    .line 35
    return-object v0
.end method

.method public d(Landroid/content/Context;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;
    .locals 3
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
    new-instance v0, Landroidx/window/layout/w;

    .line 13
    new-instance v1, Landroidx/window/core/c;

    .line 15
    sget-object v2, Landroidx/window/layout/util/b;->a:Landroidx/window/layout/util/b$a;

    .line 17
    invoke-virtual {v2}, Landroidx/window/layout/util/b$a;->a()Landroidx/window/layout/util/b;

    .line 20
    move-result-object v2

    .line 21
    invoke-interface {v2, p1}, Landroidx/window/layout/util/b;->b(Landroid/content/Context;)Landroid/graphics/Rect;

    .line 24
    move-result-object v2

    .line 25
    invoke-direct {v1, v2}, Landroidx/window/core/c;-><init>(Landroid/graphics/Rect;)V

    .line 28
    invoke-interface {p2, p1}, Landroidx/window/layout/util/l;->a(Landroid/content/Context;)F

    .line 31
    move-result p1

    .line 32
    invoke-direct {v0, v1, p1}, Landroidx/window/layout/w;-><init>(Landroidx/window/core/c;F)V

    .line 35
    return-object v0
.end method
