.class public final Landroidx/compose/foundation/gestures/k$a;
.super Ljava/lang/Object;
.source "AnchoredDraggable.kt"

# interfaces
.implements Landroidx/compose/foundation/gestures/snapping/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/k;->h(Landroidx/compose/foundation/gestures/y;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Landroidx/compose/foundation/gestures/snapping/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0007*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "androidx/compose/foundation/gestures/k$a",
        "Landroidx/compose/foundation/gestures/snapping/n;",
        "",
        "velocity",
        "decayOffset",
        "b",
        "(FF)F",
        "a",
        "(F)F",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/foundation/gestures/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic b:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/y;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/k$a;->a:Landroidx/compose/foundation/gestures/y;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/k$a;->b:Lkotlin/jvm/functions/Function1;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/gestures/k$a;->c:Lkotlin/jvm/functions/Function0;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public a(F)F
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/k$a;->a:Landroidx/compose/foundation/gestures/y;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/y;->P()F

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/gestures/k$a;->a:Landroidx/compose/foundation/gestures/y;

    .line 9
    invoke-virtual {v1}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Landroidx/compose/foundation/gestures/k$a;->b:Lkotlin/jvm/functions/Function1;

    .line 15
    iget-object v3, p0, Landroidx/compose/foundation/gestures/k$a;->c:Lkotlin/jvm/functions/Function0;

    .line 17
    invoke-static {v1, v0, p1, v2, v3}, Landroidx/compose/foundation/gestures/k;->s(Landroidx/compose/foundation/gestures/p2;FFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 20
    move-result-object p1

    .line 21
    iget-object v1, p0, Landroidx/compose/foundation/gestures/k$a;->a:Landroidx/compose/foundation/gestures/y;

    .line 23
    invoke-virtual {v1}, Landroidx/compose/foundation/gestures/y;->u()Lkotlin/jvm/functions/Function1;

    .line 26
    move-result-object v1

    .line 27
    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Ljava/lang/Boolean;

    .line 33
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_0

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget-object p1, p0, Landroidx/compose/foundation/gestures/k$a;->a:Landroidx/compose/foundation/gestures/y;

    .line 42
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/y;->E()Ljava/lang/Object;

    .line 45
    move-result-object p1

    .line 46
    :goto_0
    iget-object v1, p0, Landroidx/compose/foundation/gestures/k$a;->a:Landroidx/compose/foundation/gestures/y;

    .line 48
    invoke-virtual {v1}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 51
    move-result-object v1

    .line 52
    invoke-interface {v1, p1}, Landroidx/compose/foundation/gestures/p2;->c(Ljava/lang/Object;)F

    .line 55
    move-result p1

    .line 56
    sub-float/2addr p1, v0

    .line 57
    return p1
.end method

.method public b(FF)F
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method
