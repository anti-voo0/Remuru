.class public final synthetic Landroidx/compose/material3/pulltorefresh/n;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/internal/o2;

.field public final synthetic b:J

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/internal/o2;JI)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/pulltorefresh/n;->a:Landroidx/compose/material3/internal/o2;

    .line 6
    iput-wide p2, p0, Landroidx/compose/material3/pulltorefresh/n;->b:J

    .line 8
    iput p4, p0, Landroidx/compose/material3/pulltorefresh/n;->c:I

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/pulltorefresh/n;->a:Landroidx/compose/material3/internal/o2;

    .line 3
    iget-wide v1, p0, Landroidx/compose/material3/pulltorefresh/n;->b:J

    .line 5
    iget v3, p0, Landroidx/compose/material3/pulltorefresh/n;->c:I

    .line 7
    move-object v4, p1

    .line 8
    check-cast v4, Landroidx/compose/runtime/h0;

    .line 10
    check-cast p2, Ljava/lang/Integer;

    .line 12
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 15
    move-result v5

    .line 16
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/pulltorefresh/q;->d(Landroidx/compose/material3/internal/o2;JILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
