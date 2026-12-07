.class public final synthetic Lm0/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlinx/serialization/j;

.field public final synthetic b:Landroidx/savedstate/serialization/h;


# direct methods
.method public synthetic constructor <init>(Lkotlinx/serialization/j;Landroidx/savedstate/serialization/h;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lm0/a;->a:Lkotlinx/serialization/j;

    .line 6
    iput-object p2, p0, Lm0/a;->b:Landroidx/savedstate/serialization/h;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lm0/a;->a:Lkotlinx/serialization/j;

    .line 3
    iget-object v1, p0, Lm0/a;->b:Landroidx/savedstate/serialization/h;

    .line 5
    check-cast p1, Landroidx/compose/runtime/saveable/h0;

    .line 7
    check-cast v0, Lkotlinx/serialization/b0;

    .line 9
    invoke-static {v0, p2, v1}, Landroidx/savedstate/serialization/n;->c(Lkotlinx/serialization/b0;Ljava/lang/Object;Landroidx/savedstate/serialization/h;)Landroid/os/Bundle;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
