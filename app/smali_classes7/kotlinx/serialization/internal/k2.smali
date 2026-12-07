.class public final synthetic Lkotlinx/serialization/internal/k2;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lkotlinx/serialization/internal/l2;


# direct methods
.method public synthetic constructor <init>(Lkotlinx/serialization/internal/l2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lkotlinx/serialization/internal/k2;->a:Lkotlinx/serialization/internal/l2;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/serialization/internal/k2;->a:Lkotlinx/serialization/internal/l2;

    .line 3
    invoke-static {v0}, Lkotlinx/serialization/internal/l2;->k(Lkotlinx/serialization/internal/l2;)I

    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
