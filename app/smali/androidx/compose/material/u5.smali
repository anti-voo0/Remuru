.class public final synthetic Landroidx/compose/material/u5;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function2;

.field public final synthetic b:Landroidx/compose/material/n5;

.field public final synthetic c:Z

.field public final synthetic d:Lkotlin/jvm/functions/Function3;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function2;Landroidx/compose/material/n5;ZLkotlin/jvm/functions/Function3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/u5;->a:Lkotlin/jvm/functions/Function2;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/u5;->b:Landroidx/compose/material/n5;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material/u5;->c:Z

    .line 10
    iput-object p4, p0, Landroidx/compose/material/u5;->d:Lkotlin/jvm/functions/Function3;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/u5;->a:Lkotlin/jvm/functions/Function2;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/u5;->b:Landroidx/compose/material/n5;

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material/u5;->c:Z

    .line 7
    iget-object v3, p0, Landroidx/compose/material/u5;->d:Lkotlin/jvm/functions/Function3;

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
    invoke-static/range {v0 .. v5}, Landroidx/compose/material/z5;->b(Lkotlin/jvm/functions/Function2;Landroidx/compose/material/n5;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method
