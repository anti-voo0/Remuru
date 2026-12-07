.class public final Landroidx/compose/foundation/gestures/i5$c;
.super Ljava/lang/Object;
.source "Scrollable2D.kt"

# interfaces
.implements Landroidx/compose/foundation/gestures/m3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/i5;-><init>(Landroidx/compose/foundation/gestures/l4;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;Landroidx/compose/ui/input/nestedscroll/b;Lkotlin/jvm/functions/Function0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nScrollable2D.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable2D.kt\nandroidx/compose/foundation/gestures/ScrollingLogic2D$nestedScrollScope$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,528:1\n1#2:529\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001f\u0010\u0008\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\u0007\u00a8\u0006\t"
    }
    d2 = {
        "androidx/compose/foundation/gestures/i5$c",
        "Landroidx/compose/foundation/gestures/m3;",
        "Lo0/g;",
        "offset",
        "Landroidx/compose/ui/input/nestedscroll/g;",
        "source",
        "b",
        "(JI)J",
        "a",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nScrollable2D.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable2D.kt\nandroidx/compose/foundation/gestures/ScrollingLogic2D$nestedScrollScope$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,528:1\n1#2:529\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/foundation/gestures/i5;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/i5;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/i5$c;->a:Landroidx/compose/foundation/gestures/i5;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a(JI)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/i5$c;->a:Landroidx/compose/foundation/gestures/i5;

    .line 3
    invoke-static {v0, p3}, Landroidx/compose/foundation/gestures/i5;->q(Landroidx/compose/foundation/gestures/i5;I)V

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/gestures/i5$c;->a:Landroidx/compose/foundation/gestures/i5;

    .line 8
    invoke-static {v0}, Landroidx/compose/foundation/gestures/i5;->m(Landroidx/compose/foundation/gestures/i5;)Landroidx/compose/foundation/f5;

    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    iget-object p3, p0, Landroidx/compose/foundation/gestures/i5$c;->a:Landroidx/compose/foundation/gestures/i5;

    .line 16
    invoke-virtual {p3, p1, p2}, Landroidx/compose/foundation/gestures/i5;->E(J)Z

    .line 19
    iget-object p3, p0, Landroidx/compose/foundation/gestures/i5$c;->a:Landroidx/compose/foundation/gestures/i5;

    .line 21
    invoke-static {p3}, Landroidx/compose/foundation/gestures/i5;->i(Landroidx/compose/foundation/gestures/i5;)I

    .line 24
    move-result p3

    .line 25
    iget-object v1, p0, Landroidx/compose/foundation/gestures/i5$c;->a:Landroidx/compose/foundation/gestures/i5;

    .line 27
    invoke-static {v1}, Landroidx/compose/foundation/gestures/i5;->n(Landroidx/compose/foundation/gestures/i5;)Lkotlin/jvm/functions/Function1;

    .line 30
    move-result-object v1

    .line 31
    invoke-interface {v0, p1, p2, p3, v1}, Landroidx/compose/foundation/f5;->C(JILkotlin/jvm/functions/Function1;)J

    .line 34
    move-result-wide p1

    .line 35
    return-wide p1

    .line 36
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/gestures/i5$c;->a:Landroidx/compose/foundation/gestures/i5;

    .line 38
    invoke-static {v0}, Landroidx/compose/foundation/gestures/i5;->l(Landroidx/compose/foundation/gestures/i5;)Landroidx/compose/foundation/gestures/x3;

    .line 41
    move-result-object v0

    .line 42
    iget-object v1, p0, Landroidx/compose/foundation/gestures/i5$c;->a:Landroidx/compose/foundation/gestures/i5;

    .line 44
    invoke-static {v1, v0, p1, p2, p3}, Landroidx/compose/foundation/gestures/i5;->p(Landroidx/compose/foundation/gestures/i5;Landroidx/compose/foundation/gestures/x3;JI)J

    .line 47
    move-result-wide p1

    .line 48
    return-wide p1
.end method

.method public b(JI)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/i5$c;->a:Landroidx/compose/foundation/gestures/i5;

    .line 3
    invoke-static {v0}, Landroidx/compose/foundation/gestures/i5;->l(Landroidx/compose/foundation/gestures/i5;)Landroidx/compose/foundation/gestures/x3;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/gestures/i5$c;->a:Landroidx/compose/foundation/gestures/i5;

    .line 9
    invoke-static {v1, v0, p1, p2, p3}, Landroidx/compose/foundation/gestures/i5;->p(Landroidx/compose/foundation/gestures/i5;Landroidx/compose/foundation/gestures/x3;JI)J

    .line 12
    move-result-wide p1

    .line 13
    return-wide p1
.end method
