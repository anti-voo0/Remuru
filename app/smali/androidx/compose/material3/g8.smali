.class public final synthetic Landroidx/compose/material3/g8;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:J

.field public final synthetic c:Lkotlin/jvm/functions/Function1;

.field public final synthetic d:Landroidx/compose/material3/xw;

.field public final synthetic e:Landroidx/compose/material3/internal/h1;

.field public final synthetic f:Lkotlin/ranges/IntRange;

.field public final synthetic g:Landroidx/compose/material3/u7;

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;JLkotlin/jvm/functions/Function1;Landroidx/compose/material3/xw;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/u7;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/g8;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-wide p2, p0, Landroidx/compose/material3/g8;->b:J

    .line 8
    iput-object p4, p0, Landroidx/compose/material3/g8;->c:Lkotlin/jvm/functions/Function1;

    .line 10
    iput-object p5, p0, Landroidx/compose/material3/g8;->d:Landroidx/compose/material3/xw;

    .line 12
    iput-object p6, p0, Landroidx/compose/material3/g8;->e:Landroidx/compose/material3/internal/h1;

    .line 14
    iput-object p7, p0, Landroidx/compose/material3/g8;->f:Lkotlin/ranges/IntRange;

    .line 16
    iput-object p8, p0, Landroidx/compose/material3/g8;->g:Landroidx/compose/material3/u7;

    .line 18
    iput p9, p0, Landroidx/compose/material3/g8;->h:I

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/g8;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-wide v1, p0, Landroidx/compose/material3/g8;->b:J

    .line 5
    iget-object v3, p0, Landroidx/compose/material3/g8;->c:Lkotlin/jvm/functions/Function1;

    .line 7
    iget-object v4, p0, Landroidx/compose/material3/g8;->d:Landroidx/compose/material3/xw;

    .line 9
    iget-object v5, p0, Landroidx/compose/material3/g8;->e:Landroidx/compose/material3/internal/h1;

    .line 11
    iget-object v6, p0, Landroidx/compose/material3/g8;->f:Lkotlin/ranges/IntRange;

    .line 13
    iget-object v7, p0, Landroidx/compose/material3/g8;->g:Landroidx/compose/material3/u7;

    .line 15
    iget v8, p0, Landroidx/compose/material3/g8;->h:I

    .line 17
    move-object v9, p1

    .line 18
    check-cast v9, Landroidx/compose/runtime/h0;

    .line 20
    check-cast p2, Ljava/lang/Integer;

    .line 22
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 25
    move-result v10

    .line 26
    invoke-static/range {v0 .. v10}, Landroidx/compose/material3/l9;->z(Landroidx/compose/ui/g0;JLkotlin/jvm/functions/Function1;Landroidx/compose/material3/xw;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/u7;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
