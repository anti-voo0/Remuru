.class public final synthetic Lkotlin/collections/unsigned/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"


# direct methods
.method public static a(JJLkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lkotlin/ULong;->h(J)J

    .line 4
    invoke-static {p2, p3}, Lkotlin/ULong;->b(J)Lkotlin/ULong;

    .line 7
    move-result-object p0

    .line 8
    invoke-interface {p4, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method
