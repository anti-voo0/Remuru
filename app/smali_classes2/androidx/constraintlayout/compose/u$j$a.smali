.class public final Landroidx/constraintlayout/compose/u$j$a;
.super Lkotlin/jvm/internal/Lambda;
.source "ConstraintLayout.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/u$j;->d(Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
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
.field final synthetic b:Landroidx/constraintlayout/compose/w;

.field final synthetic c:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/constraintlayout/compose/a0;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/constraintlayout/compose/a0;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Lkotlinx/coroutines/channels/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/constraintlayout/compose/a0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/constraintlayout/compose/w;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;Lkotlinx/coroutines/channels/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/constraintlayout/compose/w;",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/constraintlayout/compose/a0;",
            ">;",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/constraintlayout/compose/a0;",
            ">;",
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/constraintlayout/compose/a0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/u$j$a;->b:Landroidx/constraintlayout/compose/w;

    .line 3
    iput-object p2, p0, Landroidx/constraintlayout/compose/u$j$a;->c:Landroidx/compose/runtime/e5;

    .line 5
    iput-object p3, p0, Landroidx/constraintlayout/compose/u$j$a;->d:Landroidx/compose/runtime/e5;

    .line 7
    iput-object p4, p0, Landroidx/constraintlayout/compose/u$j$a;->e:Lkotlinx/coroutines/channels/p;

    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 13
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/compose/q2;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/compose/u$j$a;->b:Landroidx/constraintlayout/compose/w;

    .line 5
    invoke-virtual {v1}, Landroidx/constraintlayout/compose/t;->V()Landroidx/constraintlayout/core/parser/h;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroidx/constraintlayout/core/parser/h;->C0()Landroidx/constraintlayout/core/parser/h;

    .line 12
    move-result-object v1

    .line 13
    invoke-direct {v0, v1}, Landroidx/constraintlayout/compose/q2;-><init>(Landroidx/constraintlayout/core/parser/h;)V

    .line 16
    iget-object v1, p0, Landroidx/constraintlayout/compose/u$j$a;->c:Landroidx/compose/runtime/e5;

    .line 18
    invoke-interface {v1}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 21
    move-result-object v1

    .line 22
    if-eqz v1, :cond_1

    .line 24
    iget-object v1, p0, Landroidx/constraintlayout/compose/u$j$a;->d:Landroidx/compose/runtime/e5;

    .line 26
    invoke-interface {v1}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 29
    move-result-object v1

    .line 30
    if-nez v1, :cond_0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object v1, p0, Landroidx/constraintlayout/compose/u$j$a;->e:Lkotlinx/coroutines/channels/p;

    .line 35
    invoke-interface {v1, v0}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    return-void

    .line 39
    :cond_1
    :goto_0
    iget-object v1, p0, Landroidx/constraintlayout/compose/u$j$a;->c:Landroidx/compose/runtime/e5;

    .line 41
    invoke-interface {v1, v0}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 44
    iget-object v0, p0, Landroidx/constraintlayout/compose/u$j$a;->d:Landroidx/compose/runtime/e5;

    .line 46
    iget-object v1, p0, Landroidx/constraintlayout/compose/u$j$a;->c:Landroidx/compose/runtime/e5;

    .line 48
    invoke-interface {v1}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 51
    move-result-object v1

    .line 52
    invoke-interface {v0, v1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 55
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/u$j$a;->d()V

    .line 4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object v0
.end method
