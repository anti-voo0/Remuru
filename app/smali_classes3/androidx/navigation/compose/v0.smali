.class public final synthetic Landroidx/navigation/compose/v0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/navigation/t2;

.field public final synthetic b:Lkotlin/reflect/KClass;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:Landroidx/compose/ui/e;

.field public final synthetic e:Lkotlin/reflect/KClass;

.field public final synthetic f:Ljava/util/Map;

.field public final synthetic g:Lkotlin/jvm/functions/Function1;

.field public final synthetic h:Lkotlin/jvm/functions/Function1;

.field public final synthetic i:Lkotlin/jvm/functions/Function1;

.field public final synthetic j:Lkotlin/jvm/functions/Function1;

.field public final synthetic k:Lkotlin/jvm/functions/Function1;

.field public final synthetic l:Lkotlin/jvm/functions/Function1;

.field public final synthetic m:I

.field public final synthetic n:I

.field public final synthetic o:I


# direct methods
.method public synthetic constructor <init>(Landroidx/navigation/t2;Lkotlin/reflect/KClass;Landroidx/compose/ui/g0;Landroidx/compose/ui/e;Lkotlin/reflect/KClass;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;III)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigation/compose/v0;->a:Landroidx/navigation/t2;

    .line 6
    iput-object p2, p0, Landroidx/navigation/compose/v0;->b:Lkotlin/reflect/KClass;

    .line 8
    iput-object p3, p0, Landroidx/navigation/compose/v0;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-object p4, p0, Landroidx/navigation/compose/v0;->d:Landroidx/compose/ui/e;

    .line 12
    iput-object p5, p0, Landroidx/navigation/compose/v0;->e:Lkotlin/reflect/KClass;

    .line 14
    iput-object p6, p0, Landroidx/navigation/compose/v0;->f:Ljava/util/Map;

    .line 16
    iput-object p7, p0, Landroidx/navigation/compose/v0;->g:Lkotlin/jvm/functions/Function1;

    .line 18
    iput-object p8, p0, Landroidx/navigation/compose/v0;->h:Lkotlin/jvm/functions/Function1;

    .line 20
    iput-object p9, p0, Landroidx/navigation/compose/v0;->i:Lkotlin/jvm/functions/Function1;

    .line 22
    iput-object p10, p0, Landroidx/navigation/compose/v0;->j:Lkotlin/jvm/functions/Function1;

    .line 24
    iput-object p11, p0, Landroidx/navigation/compose/v0;->k:Lkotlin/jvm/functions/Function1;

    .line 26
    iput-object p12, p0, Landroidx/navigation/compose/v0;->l:Lkotlin/jvm/functions/Function1;

    .line 28
    iput p13, p0, Landroidx/navigation/compose/v0;->m:I

    .line 30
    iput p14, p0, Landroidx/navigation/compose/v0;->n:I

    .line 32
    iput p15, p0, Landroidx/navigation/compose/v0;->o:I

    .line 34
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/navigation/compose/v0;->a:Landroidx/navigation/t2;

    .line 5
    iget-object v2, v0, Landroidx/navigation/compose/v0;->b:Lkotlin/reflect/KClass;

    .line 7
    iget-object v3, v0, Landroidx/navigation/compose/v0;->c:Landroidx/compose/ui/g0;

    .line 9
    iget-object v4, v0, Landroidx/navigation/compose/v0;->d:Landroidx/compose/ui/e;

    .line 11
    iget-object v5, v0, Landroidx/navigation/compose/v0;->e:Lkotlin/reflect/KClass;

    .line 13
    iget-object v6, v0, Landroidx/navigation/compose/v0;->f:Ljava/util/Map;

    .line 15
    iget-object v7, v0, Landroidx/navigation/compose/v0;->g:Lkotlin/jvm/functions/Function1;

    .line 17
    iget-object v8, v0, Landroidx/navigation/compose/v0;->h:Lkotlin/jvm/functions/Function1;

    .line 19
    iget-object v9, v0, Landroidx/navigation/compose/v0;->i:Lkotlin/jvm/functions/Function1;

    .line 21
    iget-object v10, v0, Landroidx/navigation/compose/v0;->j:Lkotlin/jvm/functions/Function1;

    .line 23
    iget-object v11, v0, Landroidx/navigation/compose/v0;->k:Lkotlin/jvm/functions/Function1;

    .line 25
    iget-object v12, v0, Landroidx/navigation/compose/v0;->l:Lkotlin/jvm/functions/Function1;

    .line 27
    iget v13, v0, Landroidx/navigation/compose/v0;->m:I

    .line 29
    iget v14, v0, Landroidx/navigation/compose/v0;->n:I

    .line 31
    iget v15, v0, Landroidx/navigation/compose/v0;->o:I

    .line 33
    move-object/from16 v16, p1

    .line 35
    check-cast v16, Landroidx/compose/runtime/h0;

    .line 37
    move-object/from16 v17, p2

    .line 39
    check-cast v17, Ljava/lang/Integer;

    .line 41
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Integer;->intValue()I

    .line 44
    move-result v17

    .line 45
    invoke-static/range {v1 .. v17}, Landroidx/navigation/compose/e1;->h(Landroidx/navigation/t2;Lkotlin/reflect/KClass;Landroidx/compose/ui/g0;Landroidx/compose/ui/e;Lkotlin/reflect/KClass;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 48
    move-result-object v1

    .line 49
    return-object v1
.end method
