.class public final synthetic Landroidx/compose/foundation/text/modifiers/n0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public final synthetic b:I

.field public final synthetic c:Landroidx/compose/ui/text/v4;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$ObjectRef;ILandroidx/compose/ui/text/v4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/n0;->a:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 6
    iput p2, p0, Landroidx/compose/foundation/text/modifiers/n0;->b:I

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/modifiers/n0;->c:Landroidx/compose/ui/text/v4;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/n0;->a:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/modifiers/n0;->b:I

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/n0;->c:Landroidx/compose/ui/text/v4;

    .line 7
    check-cast p1, Landroidx/compose/ui/node/r2;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/foundation/text/modifiers/o0;->a(Lkotlin/jvm/internal/Ref$ObjectRef;ILandroidx/compose/ui/text/v4;Landroidx/compose/ui/node/r2;)Z

    .line 12
    move-result p1

    .line 13
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
