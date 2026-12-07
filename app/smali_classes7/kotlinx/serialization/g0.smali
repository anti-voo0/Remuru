.class public final synthetic Lkotlinx/serialization/g0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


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
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlin/reflect/KClass;

    .line 3
    check-cast p2, Ljava/util/List;

    .line 5
    invoke-static {p1, p2}, Lkotlinx/serialization/j0;->d(Lkotlin/reflect/KClass;Ljava/util/List;)Lkotlinx/serialization/j;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
