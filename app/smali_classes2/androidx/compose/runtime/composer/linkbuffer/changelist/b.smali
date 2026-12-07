.class public final Landroidx/compose/runtime/composer/linkbuffer/changelist/b;
.super Ljava/lang/Object;
.source "ChangeList.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Landroidx/compose/runtime/o;",
        "Landroidx/compose/runtime/composer/linkbuffer/changelist/a;",
        "a",
        "(Landroidx/compose/runtime/o;)Landroidx/compose/runtime/composer/linkbuffer/changelist/a;",
        "runtime"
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
.method public static final a(Landroidx/compose/runtime/o;)Landroidx/compose/runtime/composer/linkbuffer/changelist/a;
    .locals 1
    .param p0    # Landroidx/compose/runtime/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    :goto_0
    if-eqz p0, :cond_1

    .line 11
    return-object p0

    .line 12
    :cond_1
    const-string p0, "Inconsistent composition"

    .line 14
    invoke-static {p0}, Landroidx/compose/runtime/o0;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 17
    move-result-object p0

    .line 18
    throw p0
.end method
