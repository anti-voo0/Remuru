.class public final synthetic Landroidx/compose/material/rb;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function2;

.field public final synthetic b:Lkotlin/jvm/functions/Function0;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:Lkotlin/jvm/functions/Function2;

.field public final synthetic e:Landroidx/compose/foundation/interaction/j;

.field public final synthetic f:Landroidx/compose/ui/graphics/j5;

.field public final synthetic g:J

.field public final synthetic h:J

.field public final synthetic i:Landroidx/compose/material/jb;

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/material/jb;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/rb;->a:Lkotlin/jvm/functions/Function2;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/rb;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/rb;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/rb;->d:Lkotlin/jvm/functions/Function2;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/rb;->e:Landroidx/compose/foundation/interaction/j;

    .line 14
    iput-object p6, p0, Landroidx/compose/material/rb;->f:Landroidx/compose/ui/graphics/j5;

    .line 16
    iput-wide p7, p0, Landroidx/compose/material/rb;->g:J

    .line 18
    iput-wide p9, p0, Landroidx/compose/material/rb;->h:J

    .line 20
    iput-object p11, p0, Landroidx/compose/material/rb;->i:Landroidx/compose/material/jb;

    .line 22
    iput p12, p0, Landroidx/compose/material/rb;->j:I

    .line 24
    iput p13, p0, Landroidx/compose/material/rb;->k:I

    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/material/rb;->a:Lkotlin/jvm/functions/Function2;

    .line 5
    iget-object v2, v0, Landroidx/compose/material/rb;->b:Lkotlin/jvm/functions/Function0;

    .line 7
    iget-object v3, v0, Landroidx/compose/material/rb;->c:Landroidx/compose/ui/g0;

    .line 9
    iget-object v4, v0, Landroidx/compose/material/rb;->d:Lkotlin/jvm/functions/Function2;

    .line 11
    iget-object v5, v0, Landroidx/compose/material/rb;->e:Landroidx/compose/foundation/interaction/j;

    .line 13
    iget-object v6, v0, Landroidx/compose/material/rb;->f:Landroidx/compose/ui/graphics/j5;

    .line 15
    iget-wide v7, v0, Landroidx/compose/material/rb;->g:J

    .line 17
    iget-wide v9, v0, Landroidx/compose/material/rb;->h:J

    .line 19
    iget-object v11, v0, Landroidx/compose/material/rb;->i:Landroidx/compose/material/jb;

    .line 21
    iget v12, v0, Landroidx/compose/material/rb;->j:I

    .line 23
    iget v13, v0, Landroidx/compose/material/rb;->k:I

    .line 25
    move-object/from16 v14, p1

    .line 27
    check-cast v14, Landroidx/compose/runtime/h0;

    .line 29
    move-object/from16 v15, p2

    .line 31
    check-cast v15, Ljava/lang/Integer;

    .line 33
    invoke-virtual {v15}, Ljava/lang/Integer;->intValue()I

    .line 36
    move-result v15

    .line 37
    invoke-static/range {v1 .. v15}, Landroidx/compose/material/tb;->b(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/material/jb;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 40
    move-result-object v1

    .line 41
    return-object v1
.end method
