.class public final synthetic Landroidx/compose/foundation/style/y;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public final synthetic b:Landroidx/compose/foundation/style/z;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/foundation/style/z;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/style/y;->a:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/style/y;->b:Landroidx/compose/foundation/style/z;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/y;->a:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/style/y;->b:Landroidx/compose/foundation/style/z;

    .line 5
    check-cast p1, Landroidx/compose/ui/node/r2;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/foundation/style/z;->rc(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/foundation/style/z;Landroidx/compose/ui/node/r2;)Z

    .line 10
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 12
    return-object p1
.end method
