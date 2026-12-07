.class public final synthetic Landroidx/compose/material3/carousel/g;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/carousel/h;

.field public final synthetic b:Landroidx/compose/ui/graphics/j5;

.field public final synthetic c:Landroidx/compose/ui/unit/e;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/carousel/h;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/unit/e;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/carousel/g;->a:Landroidx/compose/material3/carousel/h;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/carousel/g;->b:Landroidx/compose/ui/graphics/j5;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/carousel/g;->c:Landroidx/compose/ui/unit/e;

    .line 10
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/carousel/g;->a:Landroidx/compose/material3/carousel/h;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/carousel/g;->b:Landroidx/compose/ui/graphics/j5;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/carousel/g;->c:Landroidx/compose/ui/unit/e;

    .line 7
    move-object v3, p1

    .line 8
    check-cast v3, Landroidx/compose/ui/graphics/d4;

    .line 10
    move-object v4, p2

    .line 11
    check-cast v4, Lo0/n;

    .line 13
    move-object v5, p3

    .line 14
    check-cast v5, Landroidx/compose/ui/unit/x;

    .line 16
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/carousel/h;->e(Landroidx/compose/material3/carousel/h;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/graphics/d4;Lo0/n;Landroidx/compose/ui/unit/x;)Lkotlin/Unit;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
