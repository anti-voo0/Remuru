.class public final synthetic Landroidx/compose/material/bo;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Z

.field public final synthetic c:Landroidx/compose/foundation/interaction/h;

.field public final synthetic d:Landroidx/compose/material/zn;


# direct methods
.method public synthetic constructor <init>(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material/zn;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material/bo;->a:Z

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material/bo;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/material/bo;->c:Landroidx/compose/foundation/interaction/h;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/bo;->d:Landroidx/compose/material/zn;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material/bo;->a:Z

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material/bo;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/compose/material/bo;->c:Landroidx/compose/foundation/interaction/h;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/bo;->d:Landroidx/compose/material/zn;

    .line 9
    move-object v4, p1

    .line 10
    check-cast v4, Landroidx/compose/runtime/h0;

    .line 12
    check-cast p2, Ljava/lang/Integer;

    .line 14
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 17
    move-result v5

    .line 18
    invoke-static/range {v0 .. v5}, Landroidx/compose/material/ko;->e(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material/zn;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method
