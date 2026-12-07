.class public final synthetic Landroidx/compose/material3/rl;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function0;

.field public final synthetic b:J

.field public final synthetic c:Landroidx/compose/material3/nl;

.field public final synthetic d:Landroidx/compose/animation/core/c;

.field public final synthetic e:Lkotlin/jvm/functions/Function2;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function0;JLandroidx/compose/material3/nl;Landroidx/compose/animation/core/c;Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/rl;->a:Lkotlin/jvm/functions/Function0;

    .line 6
    iput-wide p2, p0, Landroidx/compose/material3/rl;->b:J

    .line 8
    iput-object p4, p0, Landroidx/compose/material3/rl;->c:Landroidx/compose/material3/nl;

    .line 10
    iput-object p5, p0, Landroidx/compose/material3/rl;->d:Landroidx/compose/animation/core/c;

    .line 12
    iput-object p6, p0, Landroidx/compose/material3/rl;->e:Lkotlin/jvm/functions/Function2;

    .line 14
    iput p7, p0, Landroidx/compose/material3/rl;->f:I

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/rl;->a:Lkotlin/jvm/functions/Function0;

    .line 3
    iget-wide v1, p0, Landroidx/compose/material3/rl;->b:J

    .line 5
    iget-object v3, p0, Landroidx/compose/material3/rl;->c:Landroidx/compose/material3/nl;

    .line 7
    iget-object v4, p0, Landroidx/compose/material3/rl;->d:Landroidx/compose/animation/core/c;

    .line 9
    iget-object v5, p0, Landroidx/compose/material3/rl;->e:Lkotlin/jvm/functions/Function2;

    .line 11
    iget v6, p0, Landroidx/compose/material3/rl;->f:I

    .line 13
    move-object v7, p1

    .line 14
    check-cast v7, Landroidx/compose/runtime/h0;

    .line 16
    check-cast p2, Ljava/lang/Integer;

    .line 18
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 21
    move-result v8

    .line 22
    invoke-static/range {v0 .. v8}, Landroidx/compose/material3/tl;->d(Lkotlin/jvm/functions/Function0;JLandroidx/compose/material3/nl;Landroidx/compose/animation/core/c;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method
