.class public final synthetic Landroidx/compose/material3/bl;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Lkotlin/jvm/functions/Function0;

.field public final synthetic c:Z

.field public final synthetic d:Z

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(JLkotlin/jvm/functions/Function0;ZZI)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/material3/bl;->a:J

    .line 6
    iput-object p3, p0, Landroidx/compose/material3/bl;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    iput-boolean p4, p0, Landroidx/compose/material3/bl;->c:Z

    .line 10
    iput-boolean p5, p0, Landroidx/compose/material3/bl;->d:Z

    .line 12
    iput p6, p0, Landroidx/compose/material3/bl;->e:I

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/bl;->a:J

    .line 3
    iget-object v2, p0, Landroidx/compose/material3/bl;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    iget-boolean v3, p0, Landroidx/compose/material3/bl;->c:Z

    .line 7
    iget-boolean v4, p0, Landroidx/compose/material3/bl;->d:Z

    .line 9
    iget v5, p0, Landroidx/compose/material3/bl;->e:I

    .line 11
    move-object v6, p1

    .line 12
    check-cast v6, Landroidx/compose/runtime/h0;

    .line 14
    check-cast p2, Ljava/lang/Integer;

    .line 16
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 19
    move-result v7

    .line 20
    invoke-static/range {v0 .. v7}, Landroidx/compose/material3/el;->n(JLkotlin/jvm/functions/Function0;ZZILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method
