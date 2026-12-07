.class public final synthetic Lkotlinx/serialization/modules/i;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlinx/serialization/j;


# direct methods
.method public synthetic constructor <init>(Lkotlinx/serialization/j;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lkotlinx/serialization/modules/i;->a:Lkotlinx/serialization/j;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/serialization/modules/i;->a:Lkotlinx/serialization/j;

    .line 3
    check-cast p1, Ljava/util/List;

    .line 5
    const-string v1, "it"

    .line 7
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    return-object v0
.end method
