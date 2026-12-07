.class public final synthetic Lkotlin/collections/unsigned/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"


# direct methods
.method public static a(IILkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lkotlin/UInt;->h(I)I

    .line 4
    invoke-static {p1}, Lkotlin/UInt;->b(I)Lkotlin/UInt;

    .line 7
    move-result-object p0

    .line 8
    invoke-interface {p2, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method
