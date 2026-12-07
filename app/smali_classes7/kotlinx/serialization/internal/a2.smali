.class public final synthetic Lkotlinx/serialization/internal/a2;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlinx/serialization/j;

.field public final synthetic b:Lkotlinx/serialization/j;


# direct methods
.method public synthetic constructor <init>(Lkotlinx/serialization/j;Lkotlinx/serialization/j;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lkotlinx/serialization/internal/a2;->a:Lkotlinx/serialization/j;

    .line 6
    iput-object p2, p0, Lkotlinx/serialization/internal/a2;->b:Lkotlinx/serialization/j;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/serialization/internal/a2;->a:Lkotlinx/serialization/j;

    .line 3
    iget-object v1, p0, Lkotlinx/serialization/internal/a2;->b:Lkotlinx/serialization/j;

    .line 5
    check-cast p1, Lkotlinx/serialization/descriptors/a;

    .line 7
    invoke-static {v0, v1, p1}, Lkotlinx/serialization/internal/b2;->k(Lkotlinx/serialization/j;Lkotlinx/serialization/j;Lkotlinx/serialization/descriptors/a;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
