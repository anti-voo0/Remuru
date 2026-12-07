.class public final synthetic Landroidx/compose/foundation/lazy/layout/b3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/Ref$ObjectRef;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$ObjectRef;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/b3;->a:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/b3;->a:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3
    check-cast p1, Landroidx/compose/ui/node/r2;

    .line 5
    invoke-static {v0, p1}, Landroidx/compose/foundation/lazy/layout/d3$a;->e(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/ui/node/r2;)Landroidx/compose/ui/node/r2$a$a;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
