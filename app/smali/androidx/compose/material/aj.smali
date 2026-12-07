.class public final synthetic Landroidx/compose/material/aj;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Landroidx/compose/foundation/gestures/x2;

.field public final synthetic c:Landroidx/compose/foundation/interaction/j;

.field public final synthetic d:F

.field public final synthetic e:Z

.field public final synthetic f:Landroidx/compose/runtime/e5;

.field public final synthetic g:Landroidx/compose/runtime/d9;

.field public final synthetic h:Landroidx/compose/runtime/d9;


# direct methods
.method public synthetic constructor <init>(ZLandroidx/compose/foundation/gestures/x2;Landroidx/compose/foundation/interaction/j;FZLandroidx/compose/runtime/e5;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material/aj;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material/aj;->b:Landroidx/compose/foundation/gestures/x2;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/aj;->c:Landroidx/compose/foundation/interaction/j;

    .line 10
    iput p4, p0, Landroidx/compose/material/aj;->d:F

    .line 12
    iput-boolean p5, p0, Landroidx/compose/material/aj;->e:Z

    .line 14
    iput-object p6, p0, Landroidx/compose/material/aj;->f:Landroidx/compose/runtime/e5;

    .line 16
    iput-object p7, p0, Landroidx/compose/material/aj;->g:Landroidx/compose/runtime/d9;

    .line 18
    iput-object p8, p0, Landroidx/compose/material/aj;->h:Landroidx/compose/runtime/d9;

    .line 20
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material/aj;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material/aj;->b:Landroidx/compose/foundation/gestures/x2;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/aj;->c:Landroidx/compose/foundation/interaction/j;

    .line 7
    iget v3, p0, Landroidx/compose/material/aj;->d:F

    .line 9
    iget-boolean v4, p0, Landroidx/compose/material/aj;->e:Z

    .line 11
    iget-object v5, p0, Landroidx/compose/material/aj;->f:Landroidx/compose/runtime/e5;

    .line 13
    iget-object v6, p0, Landroidx/compose/material/aj;->g:Landroidx/compose/runtime/d9;

    .line 15
    iget-object v7, p0, Landroidx/compose/material/aj;->h:Landroidx/compose/runtime/d9;

    .line 17
    move-object v8, p1

    .line 18
    check-cast v8, Landroidx/compose/ui/g0;

    .line 20
    move-object v9, p2

    .line 21
    check-cast v9, Landroidx/compose/runtime/h0;

    .line 23
    check-cast p3, Ljava/lang/Integer;

    .line 25
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 28
    move-result v10

    .line 29
    invoke-static/range {v0 .. v10}, Landroidx/compose/material/oj;->c(ZLandroidx/compose/foundation/gestures/x2;Landroidx/compose/foundation/interaction/j;FZLandroidx/compose/runtime/e5;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method
