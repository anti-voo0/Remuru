.class public final synthetic Landroidx/compose/foundation/text/input/internal/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/text/input/y0;

.field public final synthetic b:Landroidx/compose/foundation/text/input/internal/c;

.field public final synthetic c:Landroidx/compose/ui/text/input/u;

.field public final synthetic d:Lkotlin/jvm/functions/Function1;

.field public final synthetic e:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/input/internal/c;Landroidx/compose/ui/text/input/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/a;->a:Landroidx/compose/ui/text/input/y0;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/a;->b:Landroidx/compose/foundation/text/input/internal/c;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/a;->c:Landroidx/compose/ui/text/input/u;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/text/input/internal/a;->d:Lkotlin/jvm/functions/Function1;

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/text/input/internal/a;->e:Lkotlin/jvm/functions/Function1;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/a;->a:Landroidx/compose/ui/text/input/y0;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/a;->b:Landroidx/compose/foundation/text/input/internal/c;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/a;->c:Landroidx/compose/ui/text/input/u;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/a;->d:Lkotlin/jvm/functions/Function1;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/text/input/internal/a;->e:Lkotlin/jvm/functions/Function1;

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/foundation/text/input/internal/i4;

    .line 14
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/text/input/internal/c;->m(Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/input/internal/c;Landroidx/compose/ui/text/input/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/internal/i4;)Lkotlin/Unit;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
