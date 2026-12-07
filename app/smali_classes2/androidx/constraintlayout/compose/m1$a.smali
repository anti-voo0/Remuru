.class final Landroidx/constraintlayout/compose/m1$a;
.super Lkotlin/jvm/internal/Lambda;
.source "LateMotionLayout.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/m1;->a(Landroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;Landroidx/compose/animation/core/n;Lkotlinx/coroutines/channels/p;Landroidx/compose/runtime/d9;Landroidx/compose/ui/node/h2;ILkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/semantics/k0;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/semantics/k0;",
        "",
        "d",
        "(Landroidx/compose/ui/semantics/k0;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/constraintlayout/compose/g2;


# direct methods
.method constructor <init>(Landroidx/constraintlayout/compose/g2;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/m1$a;->b:Landroidx/constraintlayout/compose/g2;

    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/semantics/k0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/m1$a;->b:Landroidx/constraintlayout/compose/g2;

    .line 3
    invoke-static {p1, v0}, Landroidx/constraintlayout/compose/c3;->m(Landroidx/compose/ui/semantics/k0;Landroidx/constraintlayout/compose/l0;)V

    .line 6
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/semantics/k0;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/compose/m1$a;->d(Landroidx/compose/ui/semantics/k0;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
