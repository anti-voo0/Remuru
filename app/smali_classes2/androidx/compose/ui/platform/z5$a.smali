.class final Landroidx/compose/ui/platform/z5$a;
.super Lkotlin/jvm/internal/Lambda;
.source "Wrapper.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/z5;->c(Lkotlin/jvm/functions/Function2;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/platform/l1;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroidx/compose/ui/platform/l1;",
        "composeViewContext",
        "",
        "e",
        "(Landroidx/compose/ui/platform/l1;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/platform/z5;

.field final synthetic c:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/ui/platform/z5;Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/platform/z5;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/z5$a;->b:Landroidx/compose/ui/platform/z5;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/platform/z5$a;->c:Lkotlin/jvm/functions/Function2;

    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method

.method public static synthetic d(Landroidx/compose/ui/platform/z5;Landroidx/lifecycle/d0;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/platform/z5$a;->h(Landroidx/compose/ui/platform/z5;Landroidx/lifecycle/d0;)V

    .line 4
    return-void
.end method

.method private static final h(Landroidx/compose/ui/platform/z5;Landroidx/lifecycle/d0;)V
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/platform/z5;->g(Landroidx/compose/ui/platform/z5;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-static {p0, p1}, Landroidx/compose/ui/platform/z5;->h(Landroidx/compose/ui/platform/z5;Landroidx/lifecycle/d0;)V

    .line 10
    invoke-virtual {p1, p0}, Landroidx/lifecycle/d0;->c(Landroidx/lifecycle/n0;)V

    .line 13
    :cond_0
    return-void
.end method


# virtual methods
.method public final e(Landroidx/compose/ui/platform/l1;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/z5$a;->b:Landroidx/compose/ui/platform/z5;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/z5;->g(Landroidx/compose/ui/platform/z5;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/platform/l1;->p()Landroidx/lifecycle/o0;

    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Landroidx/lifecycle/o0;->getLifecycle()Landroidx/lifecycle/d0;

    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Landroidx/compose/ui/platform/z5$a;->b:Landroidx/compose/ui/platform/z5;

    .line 19
    iget-object v2, p0, Landroidx/compose/ui/platform/z5$a;->c:Lkotlin/jvm/functions/Function2;

    .line 21
    invoke-static {v1, v2}, Landroidx/compose/ui/platform/z5;->l(Landroidx/compose/ui/platform/z5;Lkotlin/jvm/functions/Function2;)V

    .line 24
    iget-object v1, p0, Landroidx/compose/ui/platform/z5$a;->b:Landroidx/compose/ui/platform/z5;

    .line 26
    invoke-static {v1}, Landroidx/compose/ui/platform/z5;->d(Landroidx/compose/ui/platform/z5;)Landroidx/lifecycle/d0;

    .line 29
    move-result-object v1

    .line 30
    if-nez v1, :cond_1

    .line 32
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {p1}, Landroidx/compose/ui/platform/l1;->v()Landroid/view/View;

    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v2}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v2}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 47
    move-result-object v2

    .line 48
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_0

    .line 54
    invoke-virtual {p1}, Landroidx/compose/ui/platform/l1;->v()Landroid/view/View;

    .line 57
    move-result-object p1

    .line 58
    iget-object v1, p0, Landroidx/compose/ui/platform/z5$a;->b:Landroidx/compose/ui/platform/z5;

    .line 60
    new-instance v2, Landroidx/compose/ui/platform/y5;

    .line 62
    invoke-direct {v2, v1, v0}, Landroidx/compose/ui/platform/y5;-><init>(Landroidx/compose/ui/platform/z5;Landroidx/lifecycle/d0;)V

    .line 65
    invoke-virtual {p1, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 68
    return-void

    .line 69
    :cond_0
    iget-object p1, p0, Landroidx/compose/ui/platform/z5$a;->b:Landroidx/compose/ui/platform/z5;

    .line 71
    invoke-static {p1, v0}, Landroidx/compose/ui/platform/z5;->h(Landroidx/compose/ui/platform/z5;Landroidx/lifecycle/d0;)V

    .line 74
    iget-object p1, p0, Landroidx/compose/ui/platform/z5$a;->b:Landroidx/compose/ui/platform/z5;

    .line 76
    invoke-virtual {v0, p1}, Landroidx/lifecycle/d0;->c(Landroidx/lifecycle/n0;)V

    .line 79
    return-void

    .line 80
    :cond_1
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->d()Landroidx/lifecycle/d0$b;

    .line 83
    move-result-object v0

    .line 84
    sget-object v1, Landroidx/lifecycle/d0$b;->CREATED:Landroidx/lifecycle/d0$b;

    .line 86
    invoke-virtual {v0, v1}, Landroidx/lifecycle/d0$b;->c(Landroidx/lifecycle/d0$b;)Z

    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_2

    .line 92
    iget-object v0, p0, Landroidx/compose/ui/platform/z5$a;->b:Landroidx/compose/ui/platform/z5;

    .line 94
    invoke-virtual {v0}, Landroidx/compose/ui/platform/z5;->m()Landroidx/compose/runtime/l0;

    .line 97
    move-result-object v0

    .line 98
    new-instance v1, Landroidx/compose/ui/platform/z5$a$a;

    .line 100
    iget-object v2, p0, Landroidx/compose/ui/platform/z5$a;->b:Landroidx/compose/ui/platform/z5;

    .line 102
    iget-object v3, p0, Landroidx/compose/ui/platform/z5$a;->c:Lkotlin/jvm/functions/Function2;

    .line 104
    invoke-direct {v1, v2, p1, v3}, Landroidx/compose/ui/platform/z5$a$a;-><init>(Landroidx/compose/ui/platform/z5;Landroidx/compose/ui/platform/l1;Lkotlin/jvm/functions/Function2;)V

    .line 107
    new-instance p1, Landroidx/compose/runtime/internal/z;

    .line 109
    const v2, -0x66c1ecc8

    .line 112
    const/4 v3, 0x1

    .line 113
    invoke-direct {p1, v2, v3, v1}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 116
    invoke-interface {v0, p1}, Landroidx/compose/runtime/l0;->c(Lkotlin/jvm/functions/Function2;)V

    .line 119
    :cond_2
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/platform/l1;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/z5$a;->e(Landroidx/compose/ui/platform/l1;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
