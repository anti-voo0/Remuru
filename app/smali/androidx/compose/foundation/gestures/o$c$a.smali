.class public final Landroidx/compose/foundation/gestures/o$c$a;
.super Ljava/lang/Object;
.source "AnchoredDraggable.kt"

# interfaces
.implements Landroidx/compose/foundation/gestures/d4;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/o$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "androidx/compose/foundation/gestures/o$c$a",
        "Landroidx/compose/foundation/gestures/d4;",
        "",
        "pixels",
        "f",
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
.field final synthetic a:Landroidx/compose/foundation/gestures/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/gestures/o<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic b:Landroidx/compose/foundation/gestures/a;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/o;Landroidx/compose/foundation/gestures/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/o<",
            "TT;>;",
            "Landroidx/compose/foundation/gestures/a;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/o$c$a;->a:Landroidx/compose/foundation/gestures/o;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/o$c$a;->b:Landroidx/compose/foundation/gestures/a;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public f(F)F
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/o$c$a;->a:Landroidx/compose/foundation/gestures/o;

    .line 3
    invoke-static {v0}, Landroidx/compose/foundation/gestures/o;->rd(Landroidx/compose/foundation/gestures/o;)Landroidx/compose/foundation/gestures/y;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/gestures/y;->M(F)F

    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Landroidx/compose/foundation/gestures/o$c$a;->a:Landroidx/compose/foundation/gestures/o;

    .line 13
    invoke-static {v0}, Landroidx/compose/foundation/gestures/o;->rd(Landroidx/compose/foundation/gestures/o;)Landroidx/compose/foundation/gestures/y;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/y;->A()F

    .line 20
    move-result v0

    .line 21
    sub-float v0, p1, v0

    .line 23
    iget-object v1, p0, Landroidx/compose/foundation/gestures/o$c$a;->b:Landroidx/compose/foundation/gestures/a;

    .line 25
    const/4 v2, 0x2

    .line 26
    const/4 v3, 0x0

    .line 27
    const/4 v4, 0x0

    .line 28
    invoke-static {v1, p1, v4, v2, v3}, Landroidx/compose/foundation/gestures/a;->b(Landroidx/compose/foundation/gestures/a;FFILjava/lang/Object;)V

    .line 31
    return v0
.end method
