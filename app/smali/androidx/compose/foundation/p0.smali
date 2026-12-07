.class public final synthetic Landroidx/compose/foundation/p0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/window/v;

.field public final synthetic b:Landroidx/compose/foundation/u0;

.field public final synthetic c:Lkotlinx/coroutines/r0;

.field public final synthetic d:Z

.field public final synthetic e:Lkotlin/jvm/functions/Function2;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/window/v;Landroidx/compose/foundation/u0;Lkotlinx/coroutines/r0;ZLkotlin/jvm/functions/Function2;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/p0;->a:Landroidx/compose/ui/window/v;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/p0;->b:Landroidx/compose/foundation/u0;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/p0;->c:Lkotlinx/coroutines/r0;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/foundation/p0;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/p0;->e:Lkotlin/jvm/functions/Function2;

    .line 14
    iput p6, p0, Landroidx/compose/foundation/p0;->f:I

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/p0;->a:Landroidx/compose/ui/window/v;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/p0;->b:Landroidx/compose/foundation/u0;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/p0;->c:Lkotlinx/coroutines/r0;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/foundation/p0;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/p0;->e:Lkotlin/jvm/functions/Function2;

    .line 11
    iget v5, p0, Landroidx/compose/foundation/p0;->f:I

    .line 13
    move-object v6, p1

    .line 14
    check-cast v6, Landroidx/compose/runtime/h0;

    .line 16
    check-cast p2, Ljava/lang/Integer;

    .line 18
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 21
    move-result v7

    .line 22
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/t0;->e(Landroidx/compose/ui/window/v;Landroidx/compose/foundation/u0;Lkotlinx/coroutines/r0;ZLkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method
