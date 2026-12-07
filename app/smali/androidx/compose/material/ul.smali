.class public final synthetic Landroidx/compose/material/ul;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Ljava/util/Map;

.field public final synthetic b:Landroidx/compose/material/em;

.field public final synthetic c:Landroidx/compose/material/fh;

.field public final synthetic d:Lkotlin/jvm/functions/Function2;

.field public final synthetic e:F

.field public final synthetic f:Landroidx/compose/foundation/gestures/u3;

.field public final synthetic g:Z

.field public final synthetic h:Landroidx/compose/foundation/interaction/j;

.field public final synthetic i:Z


# direct methods
.method public synthetic constructor <init>(Ljava/util/Map;Landroidx/compose/material/em;Landroidx/compose/material/fh;Lkotlin/jvm/functions/Function2;FLandroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/ul;->a:Ljava/util/Map;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/ul;->b:Landroidx/compose/material/em;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/ul;->c:Landroidx/compose/material/fh;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/ul;->d:Lkotlin/jvm/functions/Function2;

    .line 12
    iput p5, p0, Landroidx/compose/material/ul;->e:F

    .line 14
    iput-object p6, p0, Landroidx/compose/material/ul;->f:Landroidx/compose/foundation/gestures/u3;

    .line 16
    iput-boolean p7, p0, Landroidx/compose/material/ul;->g:Z

    .line 18
    iput-object p8, p0, Landroidx/compose/material/ul;->h:Landroidx/compose/foundation/interaction/j;

    .line 20
    iput-boolean p9, p0, Landroidx/compose/material/ul;->i:Z

    .line 22
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/ul;->a:Ljava/util/Map;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/ul;->b:Landroidx/compose/material/em;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/ul;->c:Landroidx/compose/material/fh;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/ul;->d:Lkotlin/jvm/functions/Function2;

    .line 9
    iget v4, p0, Landroidx/compose/material/ul;->e:F

    .line 11
    iget-object v5, p0, Landroidx/compose/material/ul;->f:Landroidx/compose/foundation/gestures/u3;

    .line 13
    iget-boolean v6, p0, Landroidx/compose/material/ul;->g:Z

    .line 15
    iget-object v7, p0, Landroidx/compose/material/ul;->h:Landroidx/compose/foundation/interaction/j;

    .line 17
    iget-boolean v8, p0, Landroidx/compose/material/ul;->i:Z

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
    invoke-static/range {v0 .. v11}, Landroidx/compose/material/xl;->e(Ljava/util/Map;Landroidx/compose/material/em;Landroidx/compose/material/fh;Lkotlin/jvm/functions/Function2;FLandroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;ZLandroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method
