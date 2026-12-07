.class public final synthetic Landroidx/compose/material3/lr;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(JI)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/material3/lr;->a:J

    .line 6
    iput p3, p0, Landroidx/compose/material3/lr;->b:I

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/lr;->a:J

    .line 3
    iget v2, p0, Landroidx/compose/material3/lr;->b:I

    .line 5
    check-cast p1, Landroidx/compose/ui/graphics/drawscope/f;

    .line 7
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/material3/ps;->e(JILandroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
