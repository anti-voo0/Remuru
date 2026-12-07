.class public final Landroidx/compose/material3/ir$a;
.super Ljava/lang/Object;
.source "AppBar.kt"

# interfaces
.implements Landroidx/compose/ui/input/nestedscroll/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/ir;-><init>(Landroidx/compose/material3/ga0;Lkotlin/jvm/functions/Function0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/PinnedScrollBehavior$nestedScrollConnection$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,3517:1\n69#2:3518\n70#3:3519\n22#4:3520\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/PinnedScrollBehavior$nestedScrollConnection$1\n*L\n3271#1:3518\n3271#1:3519\n3271#1:3520\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\'\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J \u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\tH\u0096@\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "androidx/compose/material3/ir$a",
        "Landroidx/compose/ui/input/nestedscroll/a;",
        "Lo0/g;",
        "consumed",
        "available",
        "Landroidx/compose/ui/input/nestedscroll/g;",
        "source",
        "L2",
        "(JJI)J",
        "Landroidx/compose/ui/unit/d0;",
        "M0",
        "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/PinnedScrollBehavior$nestedScrollConnection$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,3517:1\n69#2:3518\n70#3:3519\n22#4:3520\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/PinnedScrollBehavior$nestedScrollConnection$1\n*L\n3271#1:3518\n3271#1:3519\n3271#1:3520\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/ir;


# direct methods
.method constructor <init>(Landroidx/compose/material3/ir;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/ir$a;->a:Landroidx/compose/material3/ir;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public L2(JJI)J
    .locals 2

    .prologue
    .line 1
    iget-object p3, p0, Landroidx/compose/material3/ir$a;->a:Landroidx/compose/material3/ir;

    .line 3
    invoke-virtual {p3}, Landroidx/compose/material3/ir;->g()Lkotlin/jvm/functions/Function0;

    .line 6
    move-result-object p3

    .line 7
    invoke-interface {p3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 10
    move-result-object p3

    .line 11
    check-cast p3, Ljava/lang/Boolean;

    .line 13
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    move-result p3

    .line 17
    if-nez p3, :cond_0

    .line 19
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 21
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Lo0/g;->c()J

    .line 27
    move-result-wide p1

    .line 28
    return-wide p1

    .line 29
    :cond_0
    iget-object p3, p0, Landroidx/compose/material3/ir$a;->a:Landroidx/compose/material3/ir;

    .line 31
    invoke-virtual {p3}, Landroidx/compose/material3/ir;->getState()Landroidx/compose/material3/ga0;

    .line 34
    move-result-object p3

    .line 35
    invoke-virtual {p3}, Landroidx/compose/material3/ga0;->g()F

    .line 38
    move-result p4

    .line 39
    const-wide v0, 0xffffffffL

    .line 44
    and-long/2addr p1, v0

    .line 45
    long-to-int p1, p1

    .line 46
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 49
    move-result p1

    .line 50
    add-float/2addr p1, p4

    .line 51
    invoke-virtual {p3, p1}, Landroidx/compose/material3/ga0;->k(F)V

    .line 54
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 56
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    invoke-static {}, Lo0/g;->c()J

    .line 62
    move-result-wide p1

    .line 63
    return-wide p1
.end method

.method public M0(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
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

    .prologue
    .line 1
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/d0;->n(J)F

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    cmpl-float v0, v0, v1

    .line 8
    if-lez v0, :cond_0

    .line 10
    iget-object v0, p0, Landroidx/compose/material3/ir$a;->a:Landroidx/compose/material3/ir;

    .line 12
    invoke-virtual {v0}, Landroidx/compose/material3/ir;->getState()Landroidx/compose/material3/ga0;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0, v1}, Landroidx/compose/material3/ga0;->k(F)V

    .line 19
    :cond_0
    invoke-static/range {p0 .. p5}, Landroidx/compose/ui/input/nestedscroll/a;->A6(Landroidx/compose/ui/input/nestedscroll/a;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method
