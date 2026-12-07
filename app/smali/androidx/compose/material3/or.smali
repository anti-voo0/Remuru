.class public final synthetic Landroidx/compose/material3/or;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:F

.field public final synthetic c:Lkotlin/jvm/functions/Function0;

.field public final synthetic d:J

.field public final synthetic e:J

.field public final synthetic f:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(IFLkotlin/jvm/functions/Function0;JJLkotlin/jvm/functions/Function1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material3/or;->a:I

    .line 6
    iput p2, p0, Landroidx/compose/material3/or;->b:F

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/or;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    iput-wide p4, p0, Landroidx/compose/material3/or;->d:J

    .line 12
    iput-wide p6, p0, Landroidx/compose/material3/or;->e:J

    .line 14
    iput-object p8, p0, Landroidx/compose/material3/or;->f:Lkotlin/jvm/functions/Function1;

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/or;->a:I

    .line 3
    iget v1, p0, Landroidx/compose/material3/or;->b:F

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/or;->c:Lkotlin/jvm/functions/Function0;

    .line 7
    iget-wide v3, p0, Landroidx/compose/material3/or;->d:J

    .line 9
    iget-wide v5, p0, Landroidx/compose/material3/or;->e:J

    .line 11
    iget-object v7, p0, Landroidx/compose/material3/or;->f:Lkotlin/jvm/functions/Function1;

    .line 13
    move-object v8, p1

    .line 14
    check-cast v8, Landroidx/compose/ui/graphics/drawscope/f;

    .line 16
    invoke-static/range {v0 .. v8}, Landroidx/compose/material3/ps;->s(IFLkotlin/jvm/functions/Function0;JJLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
