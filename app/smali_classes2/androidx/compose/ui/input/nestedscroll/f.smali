.class public final Landroidx/compose/ui/input/nestedscroll/f;
.super Ljava/lang/Object;
.source "NestedScrollNode.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a\u001f\u0010\t\u001a\u0004\u0018\u00018\u0000\"\u0008\u0008\u0000\u0010\u0008*\u00020\u0007*\u00028\u0000H\u0002\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/compose/ui/input/nestedscroll/a;",
        "connection",
        "Landroidx/compose/ui/input/nestedscroll/b;",
        "dispatcher",
        "Landroidx/compose/ui/node/j;",
        "c",
        "(Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/ui/input/nestedscroll/b;)Landroidx/compose/ui/node/j;",
        "Landroidx/compose/ui/node/r2;",
        "T",
        "b",
        "(Landroidx/compose/ui/node/r2;)Landroidx/compose/ui/node/r2;",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final synthetic a(Landroidx/compose/ui/node/r2;)Landroidx/compose/ui/node/r2;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/input/nestedscroll/f;->b(Landroidx/compose/ui/node/r2;)Landroidx/compose/ui/node/r2;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b(Landroidx/compose/ui/node/r2;)Landroidx/compose/ui/node/r2;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Landroidx/compose/ui/node/r2;",
            ">(TT;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/ui/input/nestedscroll/f$a;

    .line 8
    invoke-direct {v1, v0}, Landroidx/compose/ui/input/nestedscroll/f$a;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;)V

    .line 11
    invoke-static {p0, v1}, Landroidx/compose/ui/node/s2;->d(Landroidx/compose/ui/node/r2;Lkotlin/jvm/functions/Function1;)V

    .line 14
    iget-object p0, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 16
    check-cast p0, Landroidx/compose/ui/node/r2;

    .line 18
    return-object p0
.end method

.method public static final c(Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/ui/input/nestedscroll/b;)Landroidx/compose/ui/node/j;
    .locals 1
    .param p0    # Landroidx/compose/ui/input/nestedscroll/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/input/nestedscroll/b;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/input/nestedscroll/e;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/ui/input/nestedscroll/e;-><init>(Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/ui/input/nestedscroll/b;)V

    .line 6
    return-object v0
.end method
