.class public final synthetic Landroidx/compose/foundation/text/input/internal/t5;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Landroidx/compose/foundation/text/input/internal/j6;


# direct methods
.method public synthetic constructor <init>(ZLandroidx/compose/foundation/text/input/internal/j6;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/foundation/text/input/internal/t5;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/t5;->b:Landroidx/compose/foundation/text/input/internal/j6;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/t5;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/t5;->b:Landroidx/compose/foundation/text/input/internal/j6;

    .line 5
    check-cast p1, Landroidx/compose/ui/autofill/b0;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/foundation/text/input/internal/j6;->Oc(ZLandroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/autofill/b0;)Z

    .line 10
    move-result p1

    .line 11
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
