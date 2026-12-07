.class public final synthetic Landroidx/compose/material/bk;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Landroidx/compose/material/tj;

.field public final synthetic b:Landroidx/compose/material/tj;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Landroidx/compose/material/gb;

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material/tj;Landroidx/compose/material/tj;Ljava/util/List;Landroidx/compose/material/gb;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/bk;->a:Landroidx/compose/material/tj;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/bk;->b:Landroidx/compose/material/tj;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/bk;->c:Ljava/util/List;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/bk;->d:Landroidx/compose/material/gb;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/bk;->e:Ljava/lang/String;

    .line 14
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/bk;->a:Landroidx/compose/material/tj;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/bk;->b:Landroidx/compose/material/tj;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/bk;->c:Ljava/util/List;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/bk;->d:Landroidx/compose/material/gb;

    .line 9
    iget-object v4, p0, Landroidx/compose/material/bk;->e:Ljava/lang/String;

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Lkotlin/jvm/functions/Function2;

    .line 14
    move-object v6, p2

    .line 15
    check-cast v6, Landroidx/compose/runtime/h0;

    .line 17
    check-cast p3, Ljava/lang/Integer;

    .line 19
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 22
    move-result v7

    .line 23
    invoke-static/range {v0 .. v7}, Landroidx/compose/material/fk;->i(Landroidx/compose/material/tj;Landroidx/compose/material/tj;Ljava/util/List;Landroidx/compose/material/gb;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method
