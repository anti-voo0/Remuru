.class public final synthetic Lkotlinx/serialization/t;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlinx/serialization/v;


# direct methods
.method public synthetic constructor <init>(Lkotlinx/serialization/v;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lkotlinx/serialization/t;->a:Lkotlinx/serialization/v;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/serialization/t;->a:Lkotlinx/serialization/v;

    .line 3
    check-cast p1, Lkotlinx/serialization/descriptors/a;

    .line 5
    invoke-static {v0, p1}, Lkotlinx/serialization/v;->k(Lkotlinx/serialization/v;Lkotlinx/serialization/descriptors/a;)Lkotlin/Unit;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
