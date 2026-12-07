.class public final synthetic Landroidx/compose/foundation/text/n7;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/s5;

.field public final synthetic b:Landroidx/compose/foundation/text/selection/s4;

.field public final synthetic c:Landroidx/compose/ui/text/input/y0;

.field public final synthetic d:Z

.field public final synthetic e:Z

.field public final synthetic f:Landroidx/compose/ui/text/input/m0;

.field public final synthetic g:Landroidx/compose/foundation/text/q9;

.field public final synthetic h:Lkotlin/jvm/functions/Function1;

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/s5;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/y0;ZZLandroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/q9;Lkotlin/jvm/functions/Function1;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/n7;->a:Landroidx/compose/foundation/text/s5;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/n7;->b:Landroidx/compose/foundation/text/selection/s4;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/n7;->c:Landroidx/compose/ui/text/input/y0;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/foundation/text/n7;->d:Z

    .line 12
    iput-boolean p5, p0, Landroidx/compose/foundation/text/n7;->e:Z

    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/text/n7;->f:Landroidx/compose/ui/text/input/m0;

    .line 16
    iput-object p7, p0, Landroidx/compose/foundation/text/n7;->g:Landroidx/compose/foundation/text/q9;

    .line 18
    iput-object p8, p0, Landroidx/compose/foundation/text/n7;->h:Lkotlin/jvm/functions/Function1;

    .line 20
    iput p9, p0, Landroidx/compose/foundation/text/n7;->i:I

    .line 22
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/n7;->a:Landroidx/compose/foundation/text/s5;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/n7;->b:Landroidx/compose/foundation/text/selection/s4;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/n7;->c:Landroidx/compose/ui/text/input/y0;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/foundation/text/n7;->d:Z

    .line 9
    iget-boolean v4, p0, Landroidx/compose/foundation/text/n7;->e:Z

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/text/n7;->f:Landroidx/compose/ui/text/input/m0;

    .line 13
    iget-object v6, p0, Landroidx/compose/foundation/text/n7;->g:Landroidx/compose/foundation/text/q9;

    .line 15
    iget-object v7, p0, Landroidx/compose/foundation/text/n7;->h:Lkotlin/jvm/functions/Function1;

    .line 17
    iget v8, p0, Landroidx/compose/foundation/text/n7;->i:I

    .line 19
    move-object v9, p1

    .line 20
    check-cast v9, Landroidx/compose/ui/g0;

    .line 22
    move-object v10, p2

    .line 23
    check-cast v10, Landroidx/compose/runtime/h0;

    .line 25
    check-cast p3, Ljava/lang/Integer;

    .line 27
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 30
    move-result v11

    .line 31
    invoke-static/range {v0 .. v11}, Landroidx/compose/foundation/text/p7;->a(Landroidx/compose/foundation/text/s5;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/y0;ZZLandroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/q9;Lkotlin/jvm/functions/Function1;ILandroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method
