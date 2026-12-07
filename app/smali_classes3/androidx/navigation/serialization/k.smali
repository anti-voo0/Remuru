.class public final synthetic Landroidx/navigation/serialization/k;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lkotlinx/serialization/j;


# direct methods
.method public synthetic constructor <init>(Lkotlinx/serialization/j;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigation/serialization/k;->a:Lkotlinx/serialization/j;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/serialization/k;->a:Lkotlinx/serialization/j;

    .line 3
    invoke-static {v0}, Landroidx/navigation/serialization/p;->e(Lkotlinx/serialization/j;)Lkotlin/Unit;

    .line 6
    const/4 v0, 0x0

    .line 7
    throw v0
.end method
