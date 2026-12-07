.class final Landroidx/compose/ui/input/pointer/p0$b$a;
.super Lkotlin/jvm/internal/Lambda;
.source "PointerInteropFilter.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/input/pointer/p0$b;->k(Landroidx/compose/ui/input/pointer/s;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroid/view/MotionEvent;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroid/view/MotionEvent;",
        "motionEvent",
        "",
        "d",
        "(Landroid/view/MotionEvent;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/input/pointer/p0$b;

.field final synthetic c:Landroidx/compose/ui/input/pointer/p0;


# direct methods
.method constructor <init>(Landroidx/compose/ui/input/pointer/p0$b;Landroidx/compose/ui/input/pointer/p0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/input/pointer/p0$b$a;->b:Landroidx/compose/ui/input/pointer/p0$b;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/input/pointer/p0$b$a;->c:Landroidx/compose/ui/input/pointer/p0;

    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method


# virtual methods
.method public final d(Landroid/view/MotionEvent;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/p0$b$a;->b:Landroidx/compose/ui/input/pointer/p0$b;

    .line 9
    iget-object v1, p0, Landroidx/compose/ui/input/pointer/p0$b$a;->c:Landroidx/compose/ui/input/pointer/p0;

    .line 11
    invoke-virtual {v1}, Landroidx/compose/ui/input/pointer/p0;->b()Lkotlin/jvm/functions/Function1;

    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Ljava/lang/Boolean;

    .line 21
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 27
    sget-object p1, Landroidx/compose/ui/input/pointer/p0$a;->Dispatching:Landroidx/compose/ui/input/pointer/p0$a;

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    sget-object p1, Landroidx/compose/ui/input/pointer/p0$a;->NotDispatching:Landroidx/compose/ui/input/pointer/p0$a;

    .line 32
    :goto_0
    invoke-static {v0, p1}, Landroidx/compose/ui/input/pointer/p0$b;->j(Landroidx/compose/ui/input/pointer/p0$b;Landroidx/compose/ui/input/pointer/p0$a;)V

    .line 35
    return-void

    .line 36
    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/p0$b$a;->c:Landroidx/compose/ui/input/pointer/p0;

    .line 38
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/p0;->b()Lkotlin/jvm/functions/Function1;

    .line 41
    move-result-object v0

    .line 42
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroid/view/MotionEvent;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/input/pointer/p0$b$a;->d(Landroid/view/MotionEvent;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
