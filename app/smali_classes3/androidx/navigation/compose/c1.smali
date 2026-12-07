.class public final synthetic Landroidx/navigation/compose/c1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/navigation/compose/e;

.field public final synthetic b:Lkotlin/jvm/functions/Function1;

.field public final synthetic c:Lkotlin/jvm/functions/Function1;

.field public final synthetic d:Landroidx/compose/runtime/e5;


# direct methods
.method public synthetic constructor <init>(Landroidx/navigation/compose/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/e5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigation/compose/c1;->a:Landroidx/navigation/compose/e;

    .line 6
    iput-object p2, p0, Landroidx/navigation/compose/c1;->b:Lkotlin/jvm/functions/Function1;

    .line 8
    iput-object p3, p0, Landroidx/navigation/compose/c1;->c:Lkotlin/jvm/functions/Function1;

    .line 10
    iput-object p4, p0, Landroidx/navigation/compose/c1;->d:Landroidx/compose/runtime/e5;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/compose/c1;->a:Landroidx/navigation/compose/e;

    .line 3
    iget-object v1, p0, Landroidx/navigation/compose/c1;->b:Lkotlin/jvm/functions/Function1;

    .line 5
    iget-object v2, p0, Landroidx/navigation/compose/c1;->c:Lkotlin/jvm/functions/Function1;

    .line 7
    iget-object v3, p0, Landroidx/navigation/compose/c1;->d:Landroidx/compose/runtime/e5;

    .line 9
    check-cast p1, Landroidx/compose/animation/m;

    .line 11
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/navigation/compose/e1;->C(Landroidx/navigation/compose/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/e5;Landroidx/compose/animation/m;)Landroidx/compose/animation/n0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
