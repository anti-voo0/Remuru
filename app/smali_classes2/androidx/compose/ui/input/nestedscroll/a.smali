.class public interface abstract Landroidx/compose/ui/input/nestedscroll/a;
.super Ljava/lang/Object;
.source "NestedScrollModifier.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/input/nestedscroll/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008f\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\'\u0010\t\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0018\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0004\u0008\u000c\u0010\rJ \u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0008\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u0010\u00c0\u0006\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/input/nestedscroll/a;",
        "",
        "Lo0/g;",
        "available",
        "Landroidx/compose/ui/input/nestedscroll/g;",
        "source",
        "ja",
        "(JI)J",
        "consumed",
        "L2",
        "(JJI)J",
        "Landroidx/compose/ui/unit/d0;",
        "k5",
        "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "M0",
        "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static A6(Landroidx/compose/ui/input/nestedscroll/a;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/nestedscroll/a;",
            "JJ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/ui/unit/d0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object p0, Landroidx/compose/ui/unit/d0;->b:Landroidx/compose/ui/unit/d0$a;

    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/unit/d0;->a()J

    .line 9
    move-result-wide p0

    .line 10
    invoke-static {p0, p1}, Landroidx/compose/ui/unit/d0;->b(J)Landroidx/compose/ui/unit/d0;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static Aa(Landroidx/compose/ui/input/nestedscroll/a;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/nestedscroll/a;",
            "J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/ui/unit/d0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object p0, Landroidx/compose/ui/unit/d0;->b:Landroidx/compose/ui/unit/d0$a;

    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/unit/d0;->a()J

    .line 9
    move-result-wide p0

    .line 10
    invoke-static {p0, p1}, Landroidx/compose/ui/unit/d0;->b(J)Landroidx/compose/ui/unit/d0;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static synthetic U7(Landroidx/compose/ui/input/nestedscroll/a;JI)J
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/compose/ui/input/nestedscroll/a;->ja(JI)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static b4(Landroidx/compose/ui/input/nestedscroll/a;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-static/range {p0 .. p5}, Landroidx/compose/ui/input/nestedscroll/a;->A6(Landroidx/compose/ui/input/nestedscroll/a;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public static ob(Landroidx/compose/ui/input/nestedscroll/a;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/ui/input/nestedscroll/a;->Aa(Landroidx/compose/ui/input/nestedscroll/a;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public static synthetic v5(Landroidx/compose/ui/input/nestedscroll/a;JJI)J
    .locals 0

    .prologue
    .line 1
    invoke-super/range {p0 .. p5}, Landroidx/compose/ui/input/nestedscroll/a;->L2(JJI)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method


# virtual methods
.method public L2(JJI)J
    .locals 0

    .prologue
    .line 1
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Lo0/g;->c()J

    .line 9
    move-result-wide p1

    .line 10
    return-wide p1
.end method

.method public M0(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .param p5    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/ui/unit/d0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/ui/input/nestedscroll/a;->A6(Landroidx/compose/ui/input/nestedscroll/a;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public ja(JI)J
    .locals 0

    .prologue
    .line 1
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Lo0/g;->c()J

    .line 9
    move-result-wide p1

    .line 10
    return-wide p1
.end method

.method public k5(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/ui/unit/d0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/ui/input/nestedscroll/a;->Aa(Landroidx/compose/ui/input/nestedscroll/a;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
