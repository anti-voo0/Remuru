.class public final Landroidx/compose/animation/d2$a;
.super Ljava/lang/Object;
.source "SharedTransitionScope.kt"

# interfaces
.implements Landroidx/compose/animation/b2$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/animation/d2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J1\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "androidx/compose/animation/d2$a",
        "Landroidx/compose/animation/b2$a;",
        "Landroidx/compose/animation/b2$e;",
        "sharedContentState",
        "Lo0/j;",
        "bounds",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/graphics/d4;",
        "a",
        "(Landroidx/compose/animation/b2$e;Lo0/j;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/d4;",
        "animation"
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
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/animation/b2$e;Lo0/j;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/d4;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/animation/b2$e;->f()Landroidx/compose/animation/b2$e;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-virtual {p1}, Landroidx/compose/animation/b2$e;->a()Landroidx/compose/ui/graphics/d4;

    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return-object p1
.end method
