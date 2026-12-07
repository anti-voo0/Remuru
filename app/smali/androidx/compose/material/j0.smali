.class public final synthetic Landroidx/compose/material/j0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lkotlin/jvm/functions/Function0;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:J

.field public final synthetic e:Landroidx/compose/ui/window/w;

.field public final synthetic f:Lkotlin/jvm/functions/Function3;

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;JLandroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material/j0;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material/j0;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/j0;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-wide p4, p0, Landroidx/compose/material/j0;->d:J

    .line 12
    iput-object p6, p0, Landroidx/compose/material/j0;->e:Landroidx/compose/ui/window/w;

    .line 14
    iput-object p7, p0, Landroidx/compose/material/j0;->f:Lkotlin/jvm/functions/Function3;

    .line 16
    iput p8, p0, Landroidx/compose/material/j0;->g:I

    .line 18
    iput p9, p0, Landroidx/compose/material/j0;->h:I

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material/j0;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material/j0;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/j0;->c:Landroidx/compose/ui/g0;

    .line 7
    iget-wide v3, p0, Landroidx/compose/material/j0;->d:J

    .line 9
    iget-object v5, p0, Landroidx/compose/material/j0;->e:Landroidx/compose/ui/window/w;

    .line 11
    iget-object v6, p0, Landroidx/compose/material/j0;->f:Lkotlin/jvm/functions/Function3;

    .line 13
    iget v7, p0, Landroidx/compose/material/j0;->g:I

    .line 15
    iget v8, p0, Landroidx/compose/material/j0;->h:I

    .line 17
    move-object v9, p1

    .line 18
    check-cast v9, Landroidx/compose/runtime/h0;

    .line 20
    check-cast p2, Ljava/lang/Integer;

    .line 22
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 25
    move-result v10

    .line 26
    invoke-static/range {v0 .. v10}, Landroidx/compose/material/k0;->e(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;JLandroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
