.class public final synthetic Landroidx/compose/material/jo;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Z

.field public final synthetic c:Landroidx/compose/foundation/interaction/h;

.field public final synthetic d:Landroidx/compose/material/zn;

.field public final synthetic e:F

.field public final synthetic f:F


# direct methods
.method public synthetic constructor <init>(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material/zn;FF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material/jo;->a:Z

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material/jo;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/material/jo;->c:Landroidx/compose/foundation/interaction/h;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/jo;->d:Landroidx/compose/material/zn;

    .line 12
    iput p5, p0, Landroidx/compose/material/jo;->e:F

    .line 14
    iput p6, p0, Landroidx/compose/material/jo;->f:F

    .line 16
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material/jo;->a:Z

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material/jo;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/compose/material/jo;->c:Landroidx/compose/foundation/interaction/h;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/jo;->d:Landroidx/compose/material/zn;

    .line 9
    iget v4, p0, Landroidx/compose/material/jo;->e:F

    .line 11
    iget v5, p0, Landroidx/compose/material/jo;->f:F

    .line 13
    move-object v6, p1

    .line 14
    check-cast v6, Landroidx/compose/ui/g0;

    .line 16
    move-object v7, p2

    .line 17
    check-cast v7, Landroidx/compose/runtime/h0;

    .line 19
    check-cast p3, Ljava/lang/Integer;

    .line 21
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 24
    move-result v8

    .line 25
    invoke-static/range {v0 .. v8}, Landroidx/compose/material/ko;->b(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material/zn;FFLandroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method
