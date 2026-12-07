.class public final synthetic Landroidx/compose/runtime/retain/m;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/retain/y;

.field public final synthetic b:Landroidx/compose/runtime/retain/z;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/retain/y;Landroidx/compose/runtime/retain/z;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/retain/m;->a:Landroidx/compose/runtime/retain/y;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/retain/m;->b:Landroidx/compose/runtime/retain/z;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/retain/m;->a:Landroidx/compose/runtime/retain/y;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/retain/m;->b:Landroidx/compose/runtime/retain/z;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/retain/y;->d(Landroidx/compose/runtime/retain/z;)V

    .line 8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object v0
.end method
