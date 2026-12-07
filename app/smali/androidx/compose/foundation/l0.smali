.class public final synthetic Landroidx/compose/foundation/l0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/window/v;

.field public final synthetic b:Lkotlin/jvm/functions/Function2;

.field public final synthetic c:Landroidx/compose/foundation/u0;

.field public final synthetic d:Landroidx/compose/ui/g0;

.field public final synthetic e:Z

.field public final synthetic f:Z

.field public final synthetic g:Z

.field public final synthetic h:Lkotlin/jvm/functions/Function2;

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/u0;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function2;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/l0;->a:Landroidx/compose/ui/window/v;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/l0;->b:Lkotlin/jvm/functions/Function2;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/l0;->c:Landroidx/compose/foundation/u0;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/l0;->d:Landroidx/compose/ui/g0;

    .line 12
    iput-boolean p5, p0, Landroidx/compose/foundation/l0;->e:Z

    .line 14
    iput-boolean p6, p0, Landroidx/compose/foundation/l0;->f:Z

    .line 16
    iput-boolean p7, p0, Landroidx/compose/foundation/l0;->g:Z

    .line 18
    iput-object p8, p0, Landroidx/compose/foundation/l0;->h:Lkotlin/jvm/functions/Function2;

    .line 20
    iput p9, p0, Landroidx/compose/foundation/l0;->i:I

    .line 22
    iput p10, p0, Landroidx/compose/foundation/l0;->j:I

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/l0;->a:Landroidx/compose/ui/window/v;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/l0;->b:Lkotlin/jvm/functions/Function2;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/l0;->c:Landroidx/compose/foundation/u0;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/l0;->d:Landroidx/compose/ui/g0;

    .line 9
    iget-boolean v4, p0, Landroidx/compose/foundation/l0;->e:Z

    .line 11
    iget-boolean v5, p0, Landroidx/compose/foundation/l0;->f:Z

    .line 13
    iget-boolean v6, p0, Landroidx/compose/foundation/l0;->g:Z

    .line 15
    iget-object v7, p0, Landroidx/compose/foundation/l0;->h:Lkotlin/jvm/functions/Function2;

    .line 17
    iget v8, p0, Landroidx/compose/foundation/l0;->i:I

    .line 19
    iget v9, p0, Landroidx/compose/foundation/l0;->j:I

    .line 21
    move-object v10, p1

    .line 22
    check-cast v10, Landroidx/compose/runtime/h0;

    .line 24
    check-cast p2, Ljava/lang/Integer;

    .line 26
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 29
    move-result v11

    .line 30
    invoke-static/range {v0 .. v11}, Landroidx/compose/foundation/t0;->k(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/u0;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method
