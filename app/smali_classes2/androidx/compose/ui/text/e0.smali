.class public final synthetic Landroidx/compose/ui/text/e0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:[F

.field public final synthetic c:Lkotlin/jvm/internal/Ref$IntRef;

.field public final synthetic d:Lkotlin/jvm/internal/Ref$FloatRef;


# direct methods
.method public synthetic constructor <init>(J[FLkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$FloatRef;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/ui/text/e0;->a:J

    .line 6
    iput-object p3, p0, Landroidx/compose/ui/text/e0;->b:[F

    .line 8
    iput-object p4, p0, Landroidx/compose/ui/text/e0;->c:Lkotlin/jvm/internal/Ref$IntRef;

    .line 10
    iput-object p5, p0, Landroidx/compose/ui/text/e0;->d:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/text/e0;->a:J

    .line 3
    iget-object v2, p0, Landroidx/compose/ui/text/e0;->b:[F

    .line 5
    iget-object v3, p0, Landroidx/compose/ui/text/e0;->c:Lkotlin/jvm/internal/Ref$IntRef;

    .line 7
    iget-object v4, p0, Landroidx/compose/ui/text/e0;->d:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 9
    move-object v5, p1

    .line 10
    check-cast v5, Landroidx/compose/ui/text/p0;

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/text/g0;->b(J[FLkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/ui/text/p0;)Lkotlin/Unit;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
