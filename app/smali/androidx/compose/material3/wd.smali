.class public final synthetic Landroidx/compose/material3/wd;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:Landroidx/compose/material3/zd;

.field public final synthetic c:Landroidx/compose/material3/pd;

.field public final synthetic d:Landroidx/compose/material3/yd;

.field public final synthetic e:Landroidx/compose/foundation/interaction/j;

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;Landroidx/compose/material3/zd;Landroidx/compose/material3/pd;Landroidx/compose/material3/yd;Landroidx/compose/foundation/interaction/j;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/wd;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/wd;->b:Landroidx/compose/material3/zd;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/wd;->c:Landroidx/compose/material3/pd;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/wd;->d:Landroidx/compose/material3/yd;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/wd;->e:Landroidx/compose/foundation/interaction/j;

    .line 14
    iput p6, p0, Landroidx/compose/material3/wd;->f:I

    .line 16
    iput p7, p0, Landroidx/compose/material3/wd;->g:I

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/wd;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/wd;->b:Landroidx/compose/material3/zd;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/wd;->c:Landroidx/compose/material3/pd;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/wd;->d:Landroidx/compose/material3/yd;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/wd;->e:Landroidx/compose/foundation/interaction/j;

    .line 11
    iget v5, p0, Landroidx/compose/material3/wd;->f:I

    .line 13
    iget v6, p0, Landroidx/compose/material3/wd;->g:I

    .line 15
    move-object v7, p1

    .line 16
    check-cast v7, Landroidx/compose/runtime/h0;

    .line 18
    check-cast p2, Ljava/lang/Integer;

    .line 20
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 23
    move-result v8

    .line 24
    invoke-static/range {v0 .. v8}, Landroidx/compose/material3/xd;->g(Landroidx/compose/ui/g0;Landroidx/compose/material3/zd;Landroidx/compose/material3/pd;Landroidx/compose/material3/yd;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method
