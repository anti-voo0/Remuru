.class public final Landroidx/activity/result/e;
.super Ljava/lang/Object;
.source "ActivityResultCaller.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a`\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\n0\u000c\"\u0004\u0008\u0000\u0010\u0000\"\u0004\u0008\u0001\u0010\u0001*\u00020\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0017\u0010\u000b\u001a\u0013\u0012\t\u0012\u00078\u0001\u00a2\u0006\u0002\u0008\t\u0012\u0004\u0012\u00020\n0\u0008\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001aX\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\n0\u000c\"\u0004\u0008\u0000\u0010\u0000\"\u0004\u0008\u0001\u0010\u0001*\u00020\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0005\u001a\u00028\u00002\u0017\u0010\u000b\u001a\u0013\u0012\t\u0012\u00078\u0001\u00a2\u0006\u0002\u0008\t\u0012\u0004\u0012\u00020\n0\u0008\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "I",
        "O",
        "Landroidx/activity/result/b;",
        "Lb/a;",
        "contract",
        "input",
        "Landroidx/activity/result/m;",
        "registry",
        "Lkotlin/Function1;",
        "Lkotlin/jvm/JvmSuppressWildcards;",
        "",
        "callback",
        "Landroidx/activity/result/i;",
        "c",
        "(Landroidx/activity/result/b;Lb/a;Ljava/lang/Object;Landroidx/activity/result/m;Lkotlin/jvm/functions/Function1;)Landroidx/activity/result/i;",
        "d",
        "(Landroidx/activity/result/b;Lb/a;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Landroidx/activity/result/i;",
        "activity"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static a(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    return-void
.end method

.method public static b(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    return-void
.end method

.method public static final c(Landroidx/activity/result/b;Lb/a;Ljava/lang/Object;Landroidx/activity/result/m;Lkotlin/jvm/functions/Function1;)Landroidx/activity/result/i;
    .locals 1
    .param p0    # Landroidx/activity/result/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lb/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/activity/result/m;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<I:",
            "Ljava/lang/Object;",
            "O:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/activity/result/b;",
            "Lb/a<",
            "TI;TO;>;TI;",
            "Landroidx/activity/result/m;",
            "Lkotlin/jvm/functions/Function1<",
            "TO;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/activity/result/i<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "contract"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "registry"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "callback"

    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    new-instance v0, Landroidx/activity/result/c;

    .line 23
    invoke-direct {v0, p4}, Landroidx/activity/result/c;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 26
    invoke-interface {p0, p1, p3, v0}, Landroidx/activity/result/b;->registerForActivityResult(Lb/a;Landroidx/activity/result/m;Landroidx/activity/result/a;)Landroidx/activity/result/i;

    .line 29
    move-result-object p0

    .line 30
    new-instance p3, Landroidx/activity/result/g;

    .line 32
    invoke-direct {p3, p0, p1, p2}, Landroidx/activity/result/g;-><init>(Landroidx/activity/result/i;Lb/a;Ljava/lang/Object;)V

    .line 35
    return-object p3
.end method

.method public static final d(Landroidx/activity/result/b;Lb/a;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Landroidx/activity/result/i;
    .locals 1
    .param p0    # Landroidx/activity/result/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lb/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<I:",
            "Ljava/lang/Object;",
            "O:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/activity/result/b;",
            "Lb/a<",
            "TI;TO;>;TI;",
            "Lkotlin/jvm/functions/Function1<",
            "TO;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/activity/result/i<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "contract"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "callback"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v0, Landroidx/activity/result/d;

    .line 18
    invoke-direct {v0, p3}, Landroidx/activity/result/d;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 21
    invoke-interface {p0, p1, v0}, Landroidx/activity/result/b;->registerForActivityResult(Lb/a;Landroidx/activity/result/a;)Landroidx/activity/result/i;

    .line 24
    move-result-object p0

    .line 25
    new-instance p3, Landroidx/activity/result/g;

    .line 27
    invoke-direct {p3, p0, p1, p2}, Landroidx/activity/result/g;-><init>(Landroidx/activity/result/i;Lb/a;Ljava/lang/Object;)V

    .line 30
    return-object p3
.end method

.method private static final e(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    return-void
.end method

.method private static final f(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    return-void
.end method
