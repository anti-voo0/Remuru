.class public final synthetic Lkotlinx/serialization/d0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlin/reflect/KClass;

    .line 3
    invoke-static {p1}, Lkotlinx/serialization/j0;->a(Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
