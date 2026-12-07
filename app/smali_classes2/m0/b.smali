.class public final synthetic Lm0/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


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
    iput-object p1, p0, Lm0/b;->a:Lkotlinx/serialization/j;

    .line 6
    iput-object p2, p0, Lm0/b;->b:Landroidx/savedstate/serialization/h;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lm0/b;->a:Lkotlinx/serialization/j;

    .line 3
    iget-object v1, p0, Lm0/b;->b:Landroidx/savedstate/serialization/h;

    .line 5
    check-cast p1, Landroid/os/Bundle;

    .line 7
    check-cast v0, Lkotlinx/serialization/e;

    .line 9
    invoke-static {v0, p1, v1}, Landroidx/savedstate/serialization/k;->c(Lkotlinx/serialization/e;Landroid/os/Bundle;Landroidx/savedstate/serialization/h;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
