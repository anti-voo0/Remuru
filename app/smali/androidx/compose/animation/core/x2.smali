.class public final synthetic Landroidx/compose/animation/core/x2;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Landroidx/compose/animation/core/g;

.field public final synthetic d:Landroidx/compose/animation/core/v;

.field public final synthetic e:Landroidx/compose/animation/core/p;

.field public final synthetic f:F

.field public final synthetic g:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/lang/Object;Landroidx/compose/animation/core/g;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/p;FLkotlin/jvm/functions/Function1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/animation/core/x2;->a:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 6
    iput-object p2, p0, Landroidx/compose/animation/core/x2;->b:Ljava/lang/Object;

    .line 8
    iput-object p3, p0, Landroidx/compose/animation/core/x2;->c:Landroidx/compose/animation/core/g;

    .line 10
    iput-object p4, p0, Landroidx/compose/animation/core/x2;->d:Landroidx/compose/animation/core/v;

    .line 12
    iput-object p5, p0, Landroidx/compose/animation/core/x2;->e:Landroidx/compose/animation/core/p;

    .line 14
    iput p6, p0, Landroidx/compose/animation/core/x2;->f:F

    .line 16
    iput-object p7, p0, Landroidx/compose/animation/core/x2;->g:Lkotlin/jvm/functions/Function1;

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/x2;->a:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3
    iget-object v1, p0, Landroidx/compose/animation/core/x2;->b:Ljava/lang/Object;

    .line 5
    iget-object v2, p0, Landroidx/compose/animation/core/x2;->c:Landroidx/compose/animation/core/g;

    .line 7
    iget-object v3, p0, Landroidx/compose/animation/core/x2;->d:Landroidx/compose/animation/core/v;

    .line 9
    iget-object v4, p0, Landroidx/compose/animation/core/x2;->e:Landroidx/compose/animation/core/p;

    .line 11
    iget v5, p0, Landroidx/compose/animation/core/x2;->f:F

    .line 13
    iget-object v6, p0, Landroidx/compose/animation/core/x2;->g:Lkotlin/jvm/functions/Function1;

    .line 15
    check-cast p1, Ljava/lang/Long;

    .line 17
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 20
    move-result-wide v7

    .line 21
    invoke-static/range {v0 .. v8}, Landroidx/compose/animation/core/h3;->g(Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/lang/Object;Landroidx/compose/animation/core/g;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/p;FLkotlin/jvm/functions/Function1;J)Lkotlin/Unit;

    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method
