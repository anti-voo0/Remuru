.class public final synthetic Landroidx/compose/material3/ua0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lkotlin/jvm/functions/Function0;

.field public final synthetic c:Lkotlin/jvm/functions/Function2;

.field public final synthetic d:Lkotlin/jvm/functions/Function2;

.field public final synthetic e:Z

.field public final synthetic f:Landroidx/compose/ui/g0;

.field public final synthetic g:Z

.field public final synthetic h:I

.field public final synthetic i:Landroidx/compose/material3/xo;

.field public final synthetic j:Landroidx/compose/foundation/interaction/j;

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/g0;ZILandroidx/compose/material3/xo;Landroidx/compose/foundation/interaction/j;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material3/ua0;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/ua0;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/ua0;->c:Lkotlin/jvm/functions/Function2;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/ua0;->d:Lkotlin/jvm/functions/Function2;

    .line 12
    iput-boolean p5, p0, Landroidx/compose/material3/ua0;->e:Z

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/ua0;->f:Landroidx/compose/ui/g0;

    .line 16
    iput-boolean p7, p0, Landroidx/compose/material3/ua0;->g:Z

    .line 18
    iput p8, p0, Landroidx/compose/material3/ua0;->h:I

    .line 20
    iput-object p9, p0, Landroidx/compose/material3/ua0;->i:Landroidx/compose/material3/xo;

    .line 22
    iput-object p10, p0, Landroidx/compose/material3/ua0;->j:Landroidx/compose/foundation/interaction/j;

    .line 24
    iput p11, p0, Landroidx/compose/material3/ua0;->k:I

    .line 26
    iput p12, p0, Landroidx/compose/material3/ua0;->l:I

    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/ua0;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/ua0;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/ua0;->c:Lkotlin/jvm/functions/Function2;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/ua0;->d:Lkotlin/jvm/functions/Function2;

    .line 9
    iget-boolean v4, p0, Landroidx/compose/material3/ua0;->e:Z

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/ua0;->f:Landroidx/compose/ui/g0;

    .line 13
    iget-boolean v6, p0, Landroidx/compose/material3/ua0;->g:Z

    .line 15
    iget v7, p0, Landroidx/compose/material3/ua0;->h:I

    .line 17
    iget-object v8, p0, Landroidx/compose/material3/ua0;->i:Landroidx/compose/material3/xo;

    .line 19
    iget-object v9, p0, Landroidx/compose/material3/ua0;->j:Landroidx/compose/foundation/interaction/j;

    .line 21
    iget v10, p0, Landroidx/compose/material3/ua0;->k:I

    .line 23
    iget v11, p0, Landroidx/compose/material3/ua0;->l:I

    .line 25
    move-object v12, p1

    .line 26
    check-cast v12, Landroidx/compose/runtime/h0;

    .line 28
    move-object/from16 p1, p2

    .line 30
    check-cast p1, Ljava/lang/Integer;

    .line 32
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 35
    move-result v13

    .line 36
    invoke-static/range {v0 .. v13}, Landroidx/compose/material3/jb0;->n(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/g0;ZILandroidx/compose/material3/xo;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 39
    move-result-object p1

    .line 40
    return-object p1
.end method
