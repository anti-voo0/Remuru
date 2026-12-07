.class public final synthetic Landroidx/compose/foundation/layout/q0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:[Landroidx/compose/ui/layout/t2;

.field public final synthetic b:Landroidx/compose/foundation/layout/r0;

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:Landroidx/compose/ui/layout/h1;

.field public final synthetic f:[I


# direct methods
.method public synthetic constructor <init>([Landroidx/compose/ui/layout/t2;Landroidx/compose/foundation/layout/r0;IILandroidx/compose/ui/layout/h1;[I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/q0;->a:[Landroidx/compose/ui/layout/t2;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/layout/q0;->b:Landroidx/compose/foundation/layout/r0;

    .line 8
    iput p3, p0, Landroidx/compose/foundation/layout/q0;->c:I

    .line 10
    iput p4, p0, Landroidx/compose/foundation/layout/q0;->d:I

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/layout/q0;->e:Landroidx/compose/ui/layout/h1;

    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/layout/q0;->f:[I

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/q0;->a:[Landroidx/compose/ui/layout/t2;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/layout/q0;->b:Landroidx/compose/foundation/layout/r0;

    .line 5
    iget v2, p0, Landroidx/compose/foundation/layout/q0;->c:I

    .line 7
    iget v3, p0, Landroidx/compose/foundation/layout/q0;->d:I

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/layout/q0;->e:Landroidx/compose/ui/layout/h1;

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/layout/q0;->f:[I

    .line 13
    move-object v6, p1

    .line 14
    check-cast v6, Landroidx/compose/ui/layout/t2$a;

    .line 16
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/layout/r0;->w([Landroidx/compose/ui/layout/t2;Landroidx/compose/foundation/layout/r0;IILandroidx/compose/ui/layout/h1;[ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
