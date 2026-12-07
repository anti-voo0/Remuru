.class public final synthetic Landroidx/compose/material/cn;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lkotlin/jvm/functions/Function0;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:Z

.field public final synthetic e:Landroidx/compose/foundation/interaction/j;

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:Lkotlin/jvm/functions/Function3;

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;JJLkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material/cn;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material/cn;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/cn;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material/cn;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/material/cn;->e:Landroidx/compose/foundation/interaction/j;

    .line 14
    iput-wide p6, p0, Landroidx/compose/material/cn;->f:J

    .line 16
    iput-wide p8, p0, Landroidx/compose/material/cn;->g:J

    .line 18
    iput-object p10, p0, Landroidx/compose/material/cn;->h:Lkotlin/jvm/functions/Function3;

    .line 20
    iput p11, p0, Landroidx/compose/material/cn;->i:I

    .line 22
    iput p12, p0, Landroidx/compose/material/cn;->j:I

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material/cn;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material/cn;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/cn;->c:Landroidx/compose/ui/g0;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/material/cn;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/material/cn;->e:Landroidx/compose/foundation/interaction/j;

    .line 11
    iget-wide v5, p0, Landroidx/compose/material/cn;->f:J

    .line 13
    iget-wide v7, p0, Landroidx/compose/material/cn;->g:J

    .line 15
    iget-object v9, p0, Landroidx/compose/material/cn;->h:Lkotlin/jvm/functions/Function3;

    .line 17
    iget v10, p0, Landroidx/compose/material/cn;->i:I

    .line 19
    iget v11, p0, Landroidx/compose/material/cn;->j:I

    .line 21
    move-object v12, p1

    .line 22
    check-cast v12, Landroidx/compose/runtime/h0;

    .line 24
    move-object/from16 p1, p2

    .line 26
    check-cast p1, Ljava/lang/Integer;

    .line 28
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 31
    move-result v13

    .line 32
    invoke-static/range {v0 .. v13}, Landroidx/compose/material/en;->f(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;JJLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method
