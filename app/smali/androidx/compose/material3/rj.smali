.class public final synthetic Landroidx/compose/material3/rj;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/o6;

.field public final synthetic b:Landroidx/compose/material3/im;

.field public final synthetic c:Landroidx/compose/material3/bx;

.field public final synthetic d:Landroidx/compose/material3/ka0;

.field public final synthetic e:Lkotlin/jvm/functions/Function2;

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/o6;Landroidx/compose/material3/im;Landroidx/compose/material3/bx;Landroidx/compose/material3/ka0;Lkotlin/jvm/functions/Function2;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/rj;->a:Landroidx/compose/material3/o6;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/rj;->b:Landroidx/compose/material3/im;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/rj;->c:Landroidx/compose/material3/bx;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/rj;->d:Landroidx/compose/material3/ka0;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/rj;->e:Lkotlin/jvm/functions/Function2;

    .line 14
    iput p6, p0, Landroidx/compose/material3/rj;->f:I

    .line 16
    iput p7, p0, Landroidx/compose/material3/rj;->g:I

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/rj;->a:Landroidx/compose/material3/o6;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/rj;->b:Landroidx/compose/material3/im;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/rj;->c:Landroidx/compose/material3/bx;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/rj;->d:Landroidx/compose/material3/ka0;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/rj;->e:Lkotlin/jvm/functions/Function2;

    .line 11
    iget v5, p0, Landroidx/compose/material3/rj;->f:I

    .line 13
    iget v6, p0, Landroidx/compose/material3/rj;->g:I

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
    invoke-static/range {v0 .. v8}, Landroidx/compose/material3/wj;->a(Landroidx/compose/material3/o6;Landroidx/compose/material3/im;Landroidx/compose/material3/bx;Landroidx/compose/material3/ka0;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method
