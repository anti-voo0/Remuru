.class public final synthetic Landroidx/compose/material3/bz;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/jy;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/jy;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/bz;->a:Landroidx/compose/material3/jy;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material3/bz;->b:Z

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/bz;->a:Landroidx/compose/material3/jy;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material3/bz;->b:Z

    .line 5
    check-cast p1, Landroidx/compose/ui/graphics/drawscope/f;

    .line 7
    check-cast p2, Lo0/g;

    .line 9
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/material3/jz;->g(Landroidx/compose/material3/jy;ZLandroidx/compose/ui/graphics/drawscope/f;Lo0/g;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
