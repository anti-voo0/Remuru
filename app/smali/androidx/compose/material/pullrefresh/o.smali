.class final Landroidx/compose/material/pullrefresh/o;
.super Ljava/lang/Object;
.source "PullRefresh.kt"

# interfaces
.implements Landroidx/compose/ui/input/nestedscroll/a;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPullRefresh.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullRefresh.kt\nandroidx/compose/material/pullrefresh/PullRefreshNestedScrollConnection\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,101:1\n69#2:102\n69#2:105\n69#2:112\n69#2:115\n70#3:103\n70#3:106\n53#3,3:109\n70#3:113\n70#3:116\n53#3,3:119\n22#4:104\n22#4:107\n22#4:114\n22#4:117\n30#5:108\n30#5:118\n*S KotlinDebug\n*F\n+ 1 PullRefresh.kt\nandroidx/compose/material/pullrefresh/PullRefreshNestedScrollConnection\n*L\n80#1:102\n81#1:105\n92#1:112\n93#1:115\n80#1:103\n81#1:106\n81#1:109,3\n92#1:113\n93#1:116\n93#1:119,3\n80#1:104\n81#1:107\n92#1:114\n93#1:117\n81#1:108\n93#1:118\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0002\u0018\u00002\u00020\u0001Be\u0012!\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0003\u00a2\u0006\u000c\u0008\u0004\u0012\u0008\u0008\u0005\u0012\u0004\u0008\u0008(\u0006\u0012\u0004\u0012\u00020\u00030\u0002\u00121\u0010\u000c\u001a-\u0008\u0001\u0012\u0013\u0012\u00110\u0003\u00a2\u0006\u000c\u0008\u0004\u0012\u0008\u0008\u0005\u0012\u0004\u0008\u0008(\t\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00030\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0008\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\'\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u001aH\u0096@\u00a2\u0006\u0004\u0008\u001b\u0010\u001cR/\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0003\u00a2\u0006\u000c\u0008\u0004\u0012\u0008\u0008\u0005\u0012\u0004\u0008\u0008(\u0006\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001eR?\u0010\u000c\u001a-\u0008\u0001\u0012\u0013\u0012\u00110\u0003\u00a2\u0006\u000c\u0008\u0004\u0012\u0008\u0008\u0005\u0012\u0004\u0008\u0008(\t\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00030\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"\u00a8\u0006#"
    }
    d2 = {
        "Landroidx/compose/material/pullrefresh/o;",
        "Landroidx/compose/ui/input/nestedscroll/a;",
        "Lkotlin/Function1;",
        "",
        "Lkotlin/ParameterName;",
        "name",
        "pullDelta",
        "onPull",
        "Lkotlin/Function2;",
        "flingVelocity",
        "Lkotlin/coroutines/Continuation;",
        "",
        "onRelease",
        "",
        "enabled",
        "<init>",
        "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Z)V",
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
        "a",
        "Lkotlin/jvm/functions/Function1;",
        "b",
        "Lkotlin/jvm/functions/Function2;",
        "c",
        "Z",
        "material"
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
        "SMAP\nPullRefresh.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullRefresh.kt\nandroidx/compose/material/pullrefresh/PullRefreshNestedScrollConnection\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,101:1\n69#2:102\n69#2:105\n69#2:112\n69#2:115\n70#3:103\n70#3:106\n53#3,3:109\n70#3:113\n70#3:116\n53#3,3:119\n22#4:104\n22#4:107\n22#4:114\n22#4:117\n30#5:108\n30#5:118\n*S KotlinDebug\n*F\n+ 1 PullRefresh.kt\nandroidx/compose/material/pullrefresh/PullRefreshNestedScrollConnection\n*L\n80#1:102\n81#1:105\n92#1:112\n93#1:115\n80#1:103\n81#1:106\n81#1:109,3\n92#1:113\n93#1:116\n93#1:119,3\n80#1:104\n81#1:107\n92#1:114\n93#1:117\n81#1:108\n93#1:118\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Ljava/lang/Float;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Float;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Z


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Z)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Float;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Float;",
            ">;+",
            "Ljava/lang/Object;",
            ">;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/pullrefresh/o;->a:Lkotlin/jvm/functions/Function1;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/pullrefresh/o;->b:Lkotlin/jvm/functions/Function2;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material/pullrefresh/o;->c:Z

    .line 10
    return-void
.end method


# virtual methods
.method public L2(JJI)J
    .locals 2

    .prologue
    .line 1
    iget-boolean p1, p0, Landroidx/compose/material/pullrefresh/o;->c:Z

    .line 3
    if-nez p1, :cond_0

    .line 5
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Lo0/g;->c()J

    .line 13
    move-result-wide p1

    .line 14
    return-wide p1

    .line 15
    :cond_0
    sget-object p1, Landroidx/compose/ui/input/nestedscroll/g;->b:Landroidx/compose/ui/input/nestedscroll/g$a;

    .line 17
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {}, Landroidx/compose/ui/input/nestedscroll/g;->e()I

    .line 23
    move-result p1

    .line 24
    if-ne p5, p1, :cond_1

    .line 26
    const-wide p1, 0xffffffffL

    .line 31
    and-long/2addr p3, p1

    .line 32
    long-to-int p3, p3

    .line 33
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 36
    move-result p4

    .line 37
    const/4 p5, 0x0

    .line 38
    cmpl-float p4, p4, p5

    .line 40
    if-lez p4, :cond_1

    .line 42
    iget-object p4, p0, Landroidx/compose/material/pullrefresh/o;->a:Lkotlin/jvm/functions/Function1;

    .line 44
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 47
    move-result p3

    .line 48
    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 51
    move-result-object p3

    .line 52
    invoke-interface {p4, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    move-result-object p3

    .line 56
    check-cast p3, Ljava/lang/Number;

    .line 58
    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    .line 61
    move-result p3

    .line 62
    invoke-static {p5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 65
    move-result p4

    .line 66
    int-to-long p4, p4

    .line 67
    invoke-static {p3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 70
    move-result p3

    .line 71
    int-to-long v0, p3

    .line 72
    const/16 p3, 0x20

    .line 74
    shl-long p3, p4, p3

    .line 76
    and-long/2addr p1, v0

    .line 77
    or-long/2addr p1, p3

    .line 78
    return-wide p1

    .line 79
    :cond_1
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 81
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    invoke-static {}, Lo0/g;->c()J

    .line 87
    move-result-wide p1

    .line 88
    return-wide p1
.end method

.method public ja(JI)J
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material/pullrefresh/o;->c:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Lo0/g;->c()J

    .line 13
    move-result-wide p1

    .line 14
    return-wide p1

    .line 15
    :cond_0
    sget-object v0, Landroidx/compose/ui/input/nestedscroll/g;->b:Landroidx/compose/ui/input/nestedscroll/g$a;

    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {}, Landroidx/compose/ui/input/nestedscroll/g;->e()I

    .line 23
    move-result v0

    .line 24
    if-ne p3, v0, :cond_1

    .line 26
    const-wide v0, 0xffffffffL

    .line 31
    and-long/2addr p1, v0

    .line 32
    long-to-int p1, p1

    .line 33
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 36
    move-result p2

    .line 37
    const/4 p3, 0x0

    .line 38
    cmpg-float p2, p2, p3

    .line 40
    if-gez p2, :cond_1

    .line 42
    iget-object p2, p0, Landroidx/compose/material/pullrefresh/o;->a:Lkotlin/jvm/functions/Function1;

    .line 44
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 47
    move-result p1

    .line 48
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 51
    move-result-object p1

    .line 52
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Ljava/lang/Number;

    .line 58
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 61
    move-result p1

    .line 62
    invoke-static {p3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 65
    move-result p2

    .line 66
    int-to-long p2, p2

    .line 67
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 70
    move-result p1

    .line 71
    int-to-long v2, p1

    .line 72
    const/16 p1, 0x20

    .line 74
    shl-long p1, p2, p1

    .line 76
    and-long/2addr v0, v2

    .line 77
    or-long/2addr p1, v0

    .line 78
    return-wide p1

    .line 79
    :cond_1
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 81
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    invoke-static {}, Lo0/g;->c()J

    .line 87
    move-result-wide p1

    .line 88
    return-wide p1
.end method

.method public k5(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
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
    instance-of v0, p3, Landroidx/compose/material/pullrefresh/o$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/compose/material/pullrefresh/o$a;

    .line 8
    iget v1, v0, Landroidx/compose/material/pullrefresh/o$a;->d:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/material/pullrefresh/o$a;->d:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/material/pullrefresh/o$a;

    .line 22
    invoke-direct {v0, p0, p3}, Landroidx/compose/material/pullrefresh/o$a;-><init>(Landroidx/compose/material/pullrefresh/o;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/compose/material/pullrefresh/o$a;->b:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/material/pullrefresh/o$a;->d:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget p1, v0, Landroidx/compose/material/pullrefresh/o$a;->a:F

    .line 38
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 44
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    throw p1

    .line 50
    :cond_2
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 53
    iget-object p3, p0, Landroidx/compose/material/pullrefresh/o;->b:Lkotlin/jvm/functions/Function2;

    .line 55
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->n(J)F

    .line 58
    move-result p1

    .line 59
    new-instance p2, Ljava/lang/Float;

    .line 61
    invoke-direct {p2, p1}, Ljava/lang/Float;-><init>(F)V

    .line 64
    const/4 p1, 0x0

    .line 65
    iput p1, v0, Landroidx/compose/material/pullrefresh/o$a;->a:F

    .line 67
    iput v3, v0, Landroidx/compose/material/pullrefresh/o$a;->d:I

    .line 69
    invoke-interface {p3, p2, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    move-result-object p3

    .line 73
    if-ne p3, v1, :cond_3

    .line 75
    return-object v1

    .line 76
    :cond_3
    :goto_1
    check-cast p3, Ljava/lang/Number;

    .line 78
    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    .line 81
    move-result p2

    .line 82
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/e0;->a(FF)J

    .line 85
    move-result-wide p1

    .line 86
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->b(J)Landroidx/compose/ui/unit/d0;

    .line 89
    move-result-object p1

    .line 90
    return-object p1
.end method
