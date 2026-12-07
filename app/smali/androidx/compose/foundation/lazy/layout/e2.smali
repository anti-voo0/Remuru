.class public final synthetic Landroidx/compose/foundation/lazy/layout/e2;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/lazy/layout/j2;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/lazy/layout/j2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/e2;->a:Landroidx/compose/foundation/lazy/layout/j2;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/e2;->a:Landroidx/compose/foundation/lazy/layout/j2;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/foundation/lazy/layout/j2;->kc(Landroidx/compose/foundation/lazy/layout/j2;Ljava/lang/Object;)I

    .line 6
    move-result p1

    .line 7
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
