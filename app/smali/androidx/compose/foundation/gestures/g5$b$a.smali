.class public final Landroidx/compose/foundation/gestures/g5$b$a;
.super Ljava/lang/Object;
.source "Scrollable.kt"

# interfaces
.implements Landroidx/compose/foundation/gestures/d4;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/g5$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "androidx/compose/foundation/gestures/g5$b$a",
        "Landroidx/compose/foundation/gestures/d4;",
        "",
        "pixels",
        "f",
        "(F)F",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/foundation/gestures/g5;

.field final synthetic b:Landroidx/compose/foundation/gestures/m3;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/m3;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/g5$b$a;->a:Landroidx/compose/foundation/gestures/g5;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/g5$b$a;->b:Landroidx/compose/foundation/gestures/m3;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public f(F)F
    .locals 4

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    cmpg-float v0, v0, v1

    .line 8
    if-nez v0, :cond_0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/gestures/g5$b$a;->a:Landroidx/compose/foundation/gestures/g5;

    .line 13
    invoke-static {v0}, Landroidx/compose/foundation/gestures/g5;->m(Landroidx/compose/foundation/gestures/g5;)Lkotlin/jvm/functions/Function0;

    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/lang/Boolean;

    .line 23
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 29
    :goto_0
    iget-object v0, p0, Landroidx/compose/foundation/gestures/g5$b$a;->a:Landroidx/compose/foundation/gestures/g5;

    .line 31
    iget-object v1, p0, Landroidx/compose/foundation/gestures/g5$b$a;->b:Landroidx/compose/foundation/gestures/m3;

    .line 33
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/gestures/g5;->J(F)J

    .line 36
    move-result-wide v2

    .line 37
    invoke-virtual {v0, v2, v3}, Landroidx/compose/foundation/gestures/g5;->A(J)J

    .line 40
    move-result-wide v2

    .line 41
    sget-object p1, Landroidx/compose/ui/input/nestedscroll/g;->b:Landroidx/compose/ui/input/nestedscroll/g$a;

    .line 43
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {}, Landroidx/compose/ui/input/nestedscroll/g;->d()I

    .line 49
    move-result p1

    .line 50
    invoke-interface {v1, v2, v3, p1}, Landroidx/compose/foundation/gestures/m3;->a(JI)J

    .line 53
    move-result-wide v1

    .line 54
    invoke-virtual {v0, v1, v2}, Landroidx/compose/foundation/gestures/g5;->I(J)F

    .line 57
    move-result p1

    .line 58
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/gestures/g5;->z(F)F

    .line 61
    move-result p1

    .line 62
    return p1

    .line 63
    :cond_1
    new-instance p1, Landroidx/compose/foundation/gestures/FlingCancellationException;

    .line 65
    invoke-direct {p1}, Landroidx/compose/foundation/gestures/FlingCancellationException;-><init>()V

    .line 68
    throw p1
.end method
