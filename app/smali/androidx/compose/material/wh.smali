.class public final synthetic Landroidx/compose/material/wh;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:I

.field public final synthetic c:Lkotlin/jvm/functions/Function2;

.field public final synthetic d:Lkotlin/jvm/functions/Function3;

.field public final synthetic e:Lkotlin/jvm/functions/Function2;

.field public final synthetic f:Landroidx/compose/material/ne;

.field public final synthetic g:Lkotlin/jvm/functions/Function2;

.field public final synthetic h:Lkotlin/jvm/functions/Function3;

.field public final synthetic i:Landroidx/compose/material/bi;


# direct methods
.method public synthetic constructor <init>(ZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/ne;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/bi;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material/wh;->a:Z

    .line 6
    iput p2, p0, Landroidx/compose/material/wh;->b:I

    .line 8
    iput-object p3, p0, Landroidx/compose/material/wh;->c:Lkotlin/jvm/functions/Function2;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/wh;->d:Lkotlin/jvm/functions/Function3;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/wh;->e:Lkotlin/jvm/functions/Function2;

    .line 14
    iput-object p6, p0, Landroidx/compose/material/wh;->f:Landroidx/compose/material/ne;

    .line 16
    iput-object p7, p0, Landroidx/compose/material/wh;->g:Lkotlin/jvm/functions/Function2;

    .line 18
    iput-object p8, p0, Landroidx/compose/material/wh;->h:Lkotlin/jvm/functions/Function3;

    .line 20
    iput-object p9, p0, Landroidx/compose/material/wh;->i:Landroidx/compose/material/bi;

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material/wh;->a:Z

    .line 3
    iget v1, p0, Landroidx/compose/material/wh;->b:I

    .line 5
    iget-object v2, p0, Landroidx/compose/material/wh;->c:Lkotlin/jvm/functions/Function2;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/wh;->d:Lkotlin/jvm/functions/Function3;

    .line 9
    iget-object v4, p0, Landroidx/compose/material/wh;->e:Lkotlin/jvm/functions/Function2;

    .line 11
    iget-object v5, p0, Landroidx/compose/material/wh;->f:Landroidx/compose/material/ne;

    .line 13
    iget-object v6, p0, Landroidx/compose/material/wh;->g:Lkotlin/jvm/functions/Function2;

    .line 15
    iget-object v7, p0, Landroidx/compose/material/wh;->h:Lkotlin/jvm/functions/Function3;

    .line 17
    iget-object v8, p0, Landroidx/compose/material/wh;->i:Landroidx/compose/material/bi;

    .line 19
    move-object v9, p1

    .line 20
    check-cast v9, Landroidx/compose/runtime/h0;

    .line 22
    check-cast p2, Ljava/lang/Integer;

    .line 24
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 27
    move-result v10

    .line 28
    invoke-static/range {v0 .. v10}, Landroidx/compose/material/zh;->l(ZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/ne;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/bi;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method
