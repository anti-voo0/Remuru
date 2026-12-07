.class public final synthetic Landroidx/compose/material3/ya0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Landroidx/compose/runtime/d9;


# direct methods
.method public synthetic constructor <init>(JLandroidx/compose/runtime/d9;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/material3/ya0;->a:J

    .line 6
    iput-object p3, p0, Landroidx/compose/material3/ya0;->b:Landroidx/compose/runtime/d9;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/ya0;->a:J

    .line 3
    iget-object v2, p0, Landroidx/compose/material3/ya0;->b:Landroidx/compose/runtime/d9;

    .line 5
    check-cast p1, Landroidx/compose/ui/graphics/drawscope/f;

    .line 7
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/material3/jb0;->k(JLandroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
