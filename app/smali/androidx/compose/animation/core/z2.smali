.class public final synthetic Landroidx/compose/animation/core/z2;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public final synthetic b:F

.field public final synthetic c:Landroidx/compose/animation/core/g;

.field public final synthetic d:Landroidx/compose/animation/core/p;

.field public final synthetic e:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$ObjectRef;FLandroidx/compose/animation/core/g;Landroidx/compose/animation/core/p;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/animation/core/z2;->a:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 6
    iput p2, p0, Landroidx/compose/animation/core/z2;->b:F

    .line 8
    iput-object p3, p0, Landroidx/compose/animation/core/z2;->c:Landroidx/compose/animation/core/g;

    .line 10
    iput-object p4, p0, Landroidx/compose/animation/core/z2;->d:Landroidx/compose/animation/core/p;

    .line 12
    iput-object p5, p0, Landroidx/compose/animation/core/z2;->e:Lkotlin/jvm/functions/Function1;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/z2;->a:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3
    iget v1, p0, Landroidx/compose/animation/core/z2;->b:F

    .line 5
    iget-object v2, p0, Landroidx/compose/animation/core/z2;->c:Landroidx/compose/animation/core/g;

    .line 7
    iget-object v3, p0, Landroidx/compose/animation/core/z2;->d:Landroidx/compose/animation/core/p;

    .line 9
    iget-object v4, p0, Landroidx/compose/animation/core/z2;->e:Lkotlin/jvm/functions/Function1;

    .line 11
    check-cast p1, Ljava/lang/Long;

    .line 13
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 16
    move-result-wide v5

    .line 17
    invoke-static/range {v0 .. v6}, Landroidx/compose/animation/core/h3;->a(Lkotlin/jvm/internal/Ref$ObjectRef;FLandroidx/compose/animation/core/g;Landroidx/compose/animation/core/p;Lkotlin/jvm/functions/Function1;J)Lkotlin/Unit;

    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method
