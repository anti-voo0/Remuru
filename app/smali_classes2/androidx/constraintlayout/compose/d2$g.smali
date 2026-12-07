.class final Landroidx/constraintlayout/compose/d2$g;
.super Lkotlin/jvm/internal/Lambda;
.source "MotionLayout.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/d2;->f(Landroidx/constraintlayout/compose/i2;Ljava/lang/String;Landroidx/compose/animation/core/n;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/e5;Landroidx/compose/ui/node/h2;Landroidx/constraintlayout/compose/c1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function0<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "",
        "d",
        "()V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Lkotlinx/coroutines/channels/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/constraintlayout/compose/a0;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:Landroidx/constraintlayout/compose/a0;


# direct methods
.method constructor <init>(Lkotlinx/coroutines/channels/p;Landroidx/constraintlayout/compose/a0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/constraintlayout/compose/a0;",
            ">;",
            "Landroidx/constraintlayout/compose/a0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/d2$g;->b:Lkotlinx/coroutines/channels/p;

    .line 3
    iput-object p2, p0, Landroidx/constraintlayout/compose/d2$g;->c:Landroidx/constraintlayout/compose/a0;

    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/d2$g;->b:Lkotlinx/coroutines/channels/p;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/compose/d2$g;->c:Landroidx/constraintlayout/compose/a0;

    .line 5
    invoke-interface {v0, v1}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/d2$g;->d()V

    .line 4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object v0
.end method
