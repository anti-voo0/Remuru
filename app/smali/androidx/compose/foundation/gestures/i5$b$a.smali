.class public final Landroidx/compose/foundation/gestures/i5$b$a;
.super Ljava/lang/Object;
.source "Scrollable2D.kt"

# interfaces
.implements Landroidx/compose/foundation/gestures/d4;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/i5$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
        "androidx/compose/foundation/gestures/i5$b$a",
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
.field final synthetic a:Landroidx/compose/foundation/gestures/i5;

.field final synthetic b:Landroidx/compose/foundation/gestures/m3;

.field final synthetic c:J


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/i5;Landroidx/compose/foundation/gestures/m3;J)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/i5$b$a;->a:Landroidx/compose/foundation/gestures/i5;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/i5$b$a;->b:Landroidx/compose/foundation/gestures/m3;

    .line 5
    iput-wide p3, p0, Landroidx/compose/foundation/gestures/i5$b$a;->c:J

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public f(F)F
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/gestures/i5$b$a;->c:J

    .line 3
    invoke-static {p1, v0, v1}, Landroidx/compose/foundation/gestures/i5;->e(FJ)J

    .line 6
    move-result-wide v0

    .line 7
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Lo0/g;->c()J

    .line 15
    move-result-wide v2

    .line 16
    invoke-static {v0, v1, v2, v3}, Lo0/g;->l(JJ)Z

    .line 19
    move-result p1

    .line 20
    if-nez p1, :cond_1

    .line 22
    iget-object p1, p0, Landroidx/compose/foundation/gestures/i5$b$a;->a:Landroidx/compose/foundation/gestures/i5;

    .line 24
    invoke-static {p1}, Landroidx/compose/foundation/gestures/i5;->o(Landroidx/compose/foundation/gestures/i5;)Lkotlin/jvm/functions/Function0;

    .line 27
    move-result-object p1

    .line 28
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Ljava/lang/Boolean;

    .line 34
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_0

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    new-instance p1, Landroidx/compose/foundation/gestures/FlingCancellationException;

    .line 43
    invoke-direct {p1}, Landroidx/compose/foundation/gestures/FlingCancellationException;-><init>()V

    .line 46
    throw p1

    .line 47
    :cond_1
    :goto_0
    iget-object p1, p0, Landroidx/compose/foundation/gestures/i5$b$a;->b:Landroidx/compose/foundation/gestures/m3;

    .line 49
    sget-object v2, Landroidx/compose/ui/input/nestedscroll/g;->b:Landroidx/compose/ui/input/nestedscroll/g$a;

    .line 51
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    invoke-static {}, Landroidx/compose/ui/input/nestedscroll/g;->d()I

    .line 57
    move-result v2

    .line 58
    invoke-interface {p1, v0, v1, v2}, Landroidx/compose/foundation/gestures/m3;->a(JI)J

    .line 61
    move-result-wide v0

    .line 62
    invoke-static {v0, v1}, Landroidx/compose/foundation/gestures/i5;->g(J)F

    .line 65
    move-result p1

    .line 66
    return p1
.end method
