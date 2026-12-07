.class public final synthetic Landroidx/compose/foundation/a6;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/foundation/a6;->a:I

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/a6;->a:I

    .line 3
    new-instance v1, Landroidx/compose/foundation/m6;

    .line 5
    invoke-direct {v1, v0}, Landroidx/compose/foundation/m6;-><init>(I)V

    .line 8
    return-object v1
.end method
