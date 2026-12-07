.class public final synthetic Landroidx/compose/material/s5;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function2;

.field public final synthetic b:Z

.field public final synthetic c:Lkotlin/jvm/functions/Function2;

.field public final synthetic d:Lkotlin/jvm/functions/Function2;

.field public final synthetic e:Lkotlin/jvm/functions/Function3;

.field public final synthetic f:Landroidx/compose/material/ki;

.field public final synthetic g:Z

.field public final synthetic h:Landroidx/compose/runtime/d9;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/ki;ZLandroidx/compose/runtime/d9;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/s5;->a:Lkotlin/jvm/functions/Function2;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material/s5;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/material/s5;->c:Lkotlin/jvm/functions/Function2;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/s5;->d:Lkotlin/jvm/functions/Function2;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/s5;->e:Lkotlin/jvm/functions/Function3;

    .line 14
    iput-object p6, p0, Landroidx/compose/material/s5;->f:Landroidx/compose/material/ki;

    .line 16
    iput-boolean p7, p0, Landroidx/compose/material/s5;->g:Z

    .line 18
    iput-object p8, p0, Landroidx/compose/material/s5;->h:Landroidx/compose/runtime/d9;

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/s5;->a:Lkotlin/jvm/functions/Function2;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material/s5;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/compose/material/s5;->c:Lkotlin/jvm/functions/Function2;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/s5;->d:Lkotlin/jvm/functions/Function2;

    .line 9
    iget-object v4, p0, Landroidx/compose/material/s5;->e:Lkotlin/jvm/functions/Function3;

    .line 11
    iget-object v5, p0, Landroidx/compose/material/s5;->f:Landroidx/compose/material/ki;

    .line 13
    iget-boolean v6, p0, Landroidx/compose/material/s5;->g:Z

    .line 15
    iget-object v7, p0, Landroidx/compose/material/s5;->h:Landroidx/compose/runtime/d9;

    .line 17
    move-object v8, p1

    .line 18
    check-cast v8, Landroidx/compose/runtime/h0;

    .line 20
    check-cast p2, Ljava/lang/Integer;

    .line 22
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 25
    move-result v9

    .line 26
    invoke-static/range {v0 .. v9}, Landroidx/compose/material/z5;->e(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/ki;ZLandroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
