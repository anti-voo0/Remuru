.class public final synthetic Lcoil3/compose/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lcoil3/compose/internal/a;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:Lkotlin/jvm/functions/Function1;

.field public final synthetic e:Lkotlin/jvm/functions/Function1;

.field public final synthetic f:Landroidx/compose/ui/e;

.field public final synthetic g:Landroidx/compose/ui/layout/n;

.field public final synthetic h:F

.field public final synthetic i:Landroidx/compose/ui/graphics/i2;

.field public final synthetic j:I

.field public final synthetic k:Z

.field public final synthetic l:I

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(Lcoil3/compose/internal/a;Ljava/lang/String;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;IZII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcoil3/compose/b;->a:Lcoil3/compose/internal/a;

    .line 6
    iput-object p2, p0, Lcoil3/compose/b;->b:Ljava/lang/String;

    .line 8
    iput-object p3, p0, Lcoil3/compose/b;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-object p4, p0, Lcoil3/compose/b;->d:Lkotlin/jvm/functions/Function1;

    .line 12
    iput-object p5, p0, Lcoil3/compose/b;->e:Lkotlin/jvm/functions/Function1;

    .line 14
    iput-object p6, p0, Lcoil3/compose/b;->f:Landroidx/compose/ui/e;

    .line 16
    iput-object p7, p0, Lcoil3/compose/b;->g:Landroidx/compose/ui/layout/n;

    .line 18
    iput p8, p0, Lcoil3/compose/b;->h:F

    .line 20
    iput-object p9, p0, Lcoil3/compose/b;->i:Landroidx/compose/ui/graphics/i2;

    .line 22
    iput p10, p0, Lcoil3/compose/b;->j:I

    .line 24
    iput-boolean p11, p0, Lcoil3/compose/b;->k:Z

    .line 26
    iput p12, p0, Lcoil3/compose/b;->l:I

    .line 28
    iput p13, p0, Lcoil3/compose/b;->m:I

    .line 30
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Lcoil3/compose/b;->a:Lcoil3/compose/internal/a;

    .line 5
    iget-object v2, v0, Lcoil3/compose/b;->b:Ljava/lang/String;

    .line 7
    iget-object v3, v0, Lcoil3/compose/b;->c:Landroidx/compose/ui/g0;

    .line 9
    iget-object v4, v0, Lcoil3/compose/b;->d:Lkotlin/jvm/functions/Function1;

    .line 11
    iget-object v5, v0, Lcoil3/compose/b;->e:Lkotlin/jvm/functions/Function1;

    .line 13
    iget-object v6, v0, Lcoil3/compose/b;->f:Landroidx/compose/ui/e;

    .line 15
    iget-object v7, v0, Lcoil3/compose/b;->g:Landroidx/compose/ui/layout/n;

    .line 17
    iget v8, v0, Lcoil3/compose/b;->h:F

    .line 19
    iget-object v9, v0, Lcoil3/compose/b;->i:Landroidx/compose/ui/graphics/i2;

    .line 21
    iget v10, v0, Lcoil3/compose/b;->j:I

    .line 23
    iget-boolean v11, v0, Lcoil3/compose/b;->k:Z

    .line 25
    iget v12, v0, Lcoil3/compose/b;->l:I

    .line 27
    iget v13, v0, Lcoil3/compose/b;->m:I

    .line 29
    move-object/from16 v14, p1

    .line 31
    check-cast v14, Landroidx/compose/runtime/h0;

    .line 33
    move-object/from16 v15, p2

    .line 35
    check-cast v15, Ljava/lang/Integer;

    .line 37
    invoke-virtual {v15}, Ljava/lang/Integer;->intValue()I

    .line 40
    move-result v15

    .line 41
    invoke-static/range {v1 .. v15}, Lcoil3/compose/d;->b(Lcoil3/compose/internal/a;Ljava/lang/String;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;IZIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 44
    move-result-object v1

    .line 45
    return-object v1
.end method
