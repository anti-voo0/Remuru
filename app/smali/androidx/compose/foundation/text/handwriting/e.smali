.class public final Landroidx/compose/foundation/text/handwriting/e;
.super Ljava/lang/Object;
.source "HandwritingDetector.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "Lkotlin/Function0;",
        "",
        "callback",
        "a",
        "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;",
        "foundation"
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
.method public static final a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;
    .locals 3
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/foundation/text/handwriting/m;->a()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {}, Landroidx/compose/foundation/text/k9;->a()Landroidx/compose/ui/input/pointer/a0;

    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {}, Landroidx/compose/foundation/text/handwriting/k;->a()Landroidx/compose/ui/node/s;

    .line 15
    move-result-object v2

    .line 16
    invoke-static {p0, v0, v1, v2}, Landroidx/compose/ui/input/pointer/b0;->c(Landroidx/compose/ui/g0;Landroidx/compose/ui/input/pointer/a0;ZLandroidx/compose/ui/node/s;)Landroidx/compose/ui/g0;

    .line 19
    move-result-object p0

    .line 20
    new-instance v0, Landroidx/compose/foundation/text/handwriting/a;

    .line 22
    invoke-direct {v0, p1}, Landroidx/compose/foundation/text/handwriting/a;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 25
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 28
    move-result-object p0

    .line 29
    :cond_0
    return-object p0
.end method
