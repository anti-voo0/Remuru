.class public final synthetic Landroidx/compose/runtime/tooling/m;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/tooling/n;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/tooling/n;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/tooling/m;->a:Landroidx/compose/runtime/tooling/n;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/tooling/m;->b:Ljava/lang/Object;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/tooling/m;->a:Landroidx/compose/runtime/tooling/n;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/tooling/m;->b:Ljava/lang/Object;

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/runtime/tooling/n;->m(Landroidx/compose/runtime/tooling/n;Ljava/lang/Object;)Landroidx/compose/runtime/tooling/a;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
