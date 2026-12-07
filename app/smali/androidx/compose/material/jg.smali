.class public final synthetic Landroidx/compose/material/jg;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:I

.field public final synthetic c:J

.field public final synthetic d:Landroidx/compose/runtime/d9;

.field public final synthetic e:Landroidx/compose/runtime/d9;

.field public final synthetic f:Landroidx/compose/runtime/d9;

.field public final synthetic g:Landroidx/compose/runtime/d9;


# direct methods
.method public synthetic constructor <init>(JIJLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/material/jg;->a:J

    .line 6
    iput p3, p0, Landroidx/compose/material/jg;->b:I

    .line 8
    iput-wide p4, p0, Landroidx/compose/material/jg;->c:J

    .line 10
    iput-object p6, p0, Landroidx/compose/material/jg;->d:Landroidx/compose/runtime/d9;

    .line 12
    iput-object p7, p0, Landroidx/compose/material/jg;->e:Landroidx/compose/runtime/d9;

    .line 14
    iput-object p8, p0, Landroidx/compose/material/jg;->f:Landroidx/compose/runtime/d9;

    .line 16
    iput-object p9, p0, Landroidx/compose/material/jg;->g:Landroidx/compose/runtime/d9;

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material/jg;->a:J

    .line 3
    iget v2, p0, Landroidx/compose/material/jg;->b:I

    .line 5
    iget-wide v3, p0, Landroidx/compose/material/jg;->c:J

    .line 7
    iget-object v5, p0, Landroidx/compose/material/jg;->d:Landroidx/compose/runtime/d9;

    .line 9
    iget-object v6, p0, Landroidx/compose/material/jg;->e:Landroidx/compose/runtime/d9;

    .line 11
    iget-object v7, p0, Landroidx/compose/material/jg;->f:Landroidx/compose/runtime/d9;

    .line 13
    iget-object v8, p0, Landroidx/compose/material/jg;->g:Landroidx/compose/runtime/d9;

    .line 15
    move-object v9, p1

    .line 16
    check-cast v9, Landroidx/compose/ui/graphics/drawscope/f;

    .line 18
    invoke-static/range {v0 .. v9}, Landroidx/compose/material/xg;->n(JIJLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method
