.class public final synthetic Landroidx/compose/material/x5;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/d9;

.field public final synthetic b:Lkotlin/jvm/functions/Function2;

.field public final synthetic c:Landroidx/compose/material/n5;

.field public final synthetic d:Z

.field public final synthetic e:Lkotlin/jvm/functions/Function3;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/d9;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/n5;ZLkotlin/jvm/functions/Function3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/x5;->a:Landroidx/compose/runtime/d9;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/x5;->b:Lkotlin/jvm/functions/Function2;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/x5;->c:Landroidx/compose/material/n5;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material/x5;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/material/x5;->e:Lkotlin/jvm/functions/Function3;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/x5;->a:Landroidx/compose/runtime/d9;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/x5;->b:Lkotlin/jvm/functions/Function2;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/x5;->c:Landroidx/compose/material/n5;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/material/x5;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/material/x5;->e:Lkotlin/jvm/functions/Function3;

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/runtime/h0;

    .line 14
    check-cast p2, Ljava/lang/Integer;

    .line 16
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 19
    move-result v6

    .line 20
    invoke-static/range {v0 .. v6}, Landroidx/compose/material/z5;->g(Landroidx/compose/runtime/d9;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/n5;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method
