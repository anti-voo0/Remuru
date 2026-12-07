.class public final synthetic Landroidx/compose/material/vk;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Ljava/util/ArrayList;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/util/ArrayList;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/vk;->a:Ljava/util/ArrayList;

    .line 6
    iput p2, p0, Landroidx/compose/material/vk;->b:I

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/vk;->a:Ljava/util/ArrayList;

    .line 3
    iget v1, p0, Landroidx/compose/material/vk;->b:I

    .line 5
    check-cast p1, Landroidx/compose/ui/layout/t2$a;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/material/uk$b;->f(Ljava/util/ArrayList;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
