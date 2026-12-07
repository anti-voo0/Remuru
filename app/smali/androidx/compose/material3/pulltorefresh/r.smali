.class public final Landroidx/compose/material3/pulltorefresh/r;
.super Landroidx/compose/ui/node/m;
.source "PullToRefresh.kt"

# interfaces
.implements Landroidx/compose/ui/input/nestedscroll/a;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPullToRefresh.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshModifierNode\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,755:1\n81#2:756\n114#2,2:757\n81#2:759\n114#2,2:760\n1#3:762\n69#4:763\n69#4:766\n70#5:764\n70#5:767\n53#5,3:770\n22#6:765\n22#6:768\n30#7:769\n*S KotlinDebug\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshModifierNode\n*L\n246#1:756\n246#1:757,2\n247#1:759\n247#1:760,2\n269#1:763\n316#1:766\n269#1:764\n316#1:767\n322#1:770,3\n269#1:765\n316#1:768\n322#1:769\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u001d\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0010\u0008\n\u0002\u0008\u0008\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006H\u0082@\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006H\u0082@\u00a2\u0006\u0004\u0008\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008 \u0010!J\'\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008#\u0010$J\u0018\u0010&\u001a\u00020%2\u0006\u0010\u0010\u001a\u00020%H\u0096@\u00a2\u0006\u0004\u0008&\u0010\'J\r\u0010(\u001a\u00020\u0006\u00a2\u0006\u0004\u0008(\u0010\u001dR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008)\u0010*\u001a\u0004\u0008+\u0010,\"\u0004\u0008-\u0010.R(\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008/\u00100\u001a\u0004\u00081\u00102\"\u0004\u00083\u00104R\"\u0010\u0008\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00085\u0010*\u001a\u0004\u00086\u0010,\"\u0004\u00087\u0010.R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00088\u00109\u001a\u0004\u0008:\u0010;\"\u0004\u0008<\u0010=R\"\u0010\u000c\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008>\u0010?\u001a\u0004\u0008@\u0010\u0018\"\u0004\u0008A\u0010BR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008D\u0010ER+\u0010L\u001a\u00020\u00132\u0006\u0010G\u001a\u00020\u00138B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008H\u0010I\u001a\u0004\u0008J\u0010\u0018\"\u0004\u0008K\u0010BR+\u0010P\u001a\u00020\u00132\u0006\u0010G\u001a\u00020\u00138B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008M\u0010I\u001a\u0004\u0008N\u0010\u0018\"\u0004\u0008O\u0010BR\u0014\u0010R\u001a\u00020\u00138BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008Q\u0010\u0018R\u0014\u0010V\u001a\u00020S8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008T\u0010UR\u0014\u0010X\u001a\u00020\u00138BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008W\u0010\u0018R\u0014\u0010Z\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008Y\u0010,\u00a8\u0006["
    }
    d2 = {
        "Landroidx/compose/material3/pulltorefresh/r;",
        "Landroidx/compose/ui/node/m;",
        "Landroidx/compose/ui/input/nestedscroll/a;",
        "",
        "isRefreshing",
        "Lkotlin/Function0;",
        "",
        "onRefresh",
        "enabled",
        "Landroidx/compose/material3/pulltorefresh/s;",
        "state",
        "Landroidx/compose/ui/unit/i;",
        "threshold",
        "<init>",
        "(ZLkotlin/jvm/functions/Function0;ZLandroidx/compose/material3/pulltorefresh/s;FLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Lo0/g;",
        "available",
        "zc",
        "(J)J",
        "",
        "velocity",
        "Kc",
        "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "yc",
        "()F",
        "xc",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "wc",
        "Pb",
        "()V",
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
        "Sc",
        "s",
        "Z",
        "Jc",
        "()Z",
        "Oc",
        "(Z)V",
        "t",
        "Lkotlin/jvm/functions/Function0;",
        "Dc",
        "()Lkotlin/jvm/functions/Function0;",
        "Nc",
        "(Lkotlin/jvm/functions/Function0;)V",
        "u",
        "Cc",
        "Mc",
        "v",
        "Landroidx/compose/material3/pulltorefresh/s;",
        "Fc",
        "()Landroidx/compose/material3/pulltorefresh/s;",
        "Pc",
        "(Landroidx/compose/material3/pulltorefresh/s;)V",
        "w",
        "F",
        "Gc",
        "Qc",
        "(F)V",
        "Landroidx/compose/ui/node/j;",
        "x",
        "Landroidx/compose/ui/node/j;",
        "nestedScrollNode",
        "<set-?>",
        "y",
        "Landroidx/compose/runtime/b5;",
        "Ic",
        "Rc",
        "verticalOffset",
        "z",
        "Bc",
        "Lc",
        "distancePulled",
        "Ac",
        "adjustedDistancePulled",
        "",
        "Hc",
        "()I",
        "thresholdPx",
        "Ec",
        "progress",
        "Ib",
        "shouldAutoInvalidate",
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
        "SMAP\nPullToRefresh.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshModifierNode\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,755:1\n81#2:756\n114#2,2:757\n81#2:759\n114#2,2:760\n1#3:762\n69#4:763\n69#4:766\n70#5:764\n70#5:767\n53#5,3:770\n22#6:765\n22#6:768\n30#7:769\n*S KotlinDebug\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshModifierNode\n*L\n246#1:756\n246#1:757,2\n247#1:759\n247#1:760,2\n269#1:763\n316#1:766\n269#1:764\n316#1:767\n322#1:770,3\n269#1:765\n316#1:768\n322#1:769\n*E\n"
    }
.end annotation


# static fields
.field public static final A:I = 0x8


# instance fields
.field private s:Z

.field private t:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private u:Z

.field private v:Landroidx/compose/material3/pulltorefresh/s;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private w:F

.field private x:Landroidx/compose/ui/node/j;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final y:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final z:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(ZLkotlin/jvm/functions/Function0;ZLandroidx/compose/material3/pulltorefresh/s;F)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;Z",
            "Landroidx/compose/material3/pulltorefresh/s;",
            "F)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/node/m;-><init>()V

    .line 3
    iput-boolean p1, p0, Landroidx/compose/material3/pulltorefresh/r;->s:Z

    .line 4
    iput-object p2, p0, Landroidx/compose/material3/pulltorefresh/r;->t:Lkotlin/jvm/functions/Function0;

    .line 5
    iput-boolean p3, p0, Landroidx/compose/material3/pulltorefresh/r;->u:Z

    .line 6
    iput-object p4, p0, Landroidx/compose/material3/pulltorefresh/r;->v:Landroidx/compose/material3/pulltorefresh/s;

    .line 7
    iput p5, p0, Landroidx/compose/material3/pulltorefresh/r;->w:F

    .line 8
    new-instance p1, Landroidx/compose/ui/input/nestedscroll/e;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, Landroidx/compose/ui/input/nestedscroll/e;-><init>(Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/ui/input/nestedscroll/b;)V

    .line 9
    iput-object p1, p0, Landroidx/compose/material3/pulltorefresh/r;->x:Landroidx/compose/ui/node/j;

    const/4 p1, 0x0

    .line 10
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/material3/pulltorefresh/r;->y:Landroidx/compose/runtime/b5;

    .line 11
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/pulltorefresh/r;->z:Landroidx/compose/runtime/b5;

    return-void
.end method

.method public synthetic constructor <init>(ZLkotlin/jvm/functions/Function0;ZLandroidx/compose/material3/pulltorefresh/s;FLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Landroidx/compose/material3/pulltorefresh/r;-><init>(ZLkotlin/jvm/functions/Function0;ZLandroidx/compose/material3/pulltorefresh/s;F)V

    return-void
.end method

.method private final Ac()F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/pulltorefresh/r;->z:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    const/high16 v1, 0x3f000000    # 0.5f

    .line 9
    mul-float/2addr v0, v1

    .line 10
    return v0
.end method

.method private final Bc()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/pulltorefresh/r;->z:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private final Ec()F
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/material3/pulltorefresh/r;->Ac()F

    .line 4
    move-result v0

    .line 5
    invoke-direct {p0}, Landroidx/compose/material3/pulltorefresh/r;->Hc()I

    .line 8
    move-result v1

    .line 9
    int-to-float v1, v1

    .line 10
    div-float/2addr v0, v1

    .line 11
    return v0
.end method

.method private final Hc()I
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 8
    move-result-object v0

    .line 9
    iget v1, p0, Landroidx/compose/material3/pulltorefresh/r;->w:F

    .line 11
    invoke-interface {v0, v1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method private final Ic()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/pulltorefresh/r;->y:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private final Kc(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Float;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/compose/material3/pulltorefresh/r$f;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/compose/material3/pulltorefresh/r$f;

    .line 8
    iget v1, v0, Landroidx/compose/material3/pulltorefresh/r$f;->d:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/material3/pulltorefresh/r$f;->d:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/material3/pulltorefresh/r$f;

    .line 22
    invoke-direct {v0, p0, p2}, Landroidx/compose/material3/pulltorefresh/r$f;-><init>(Landroidx/compose/material3/pulltorefresh/r;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Landroidx/compose/material3/pulltorefresh/r$f;->b:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/material3/pulltorefresh/r$f;->d:I

    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_2

    .line 35
    if-ne v2, v3, :cond_1

    .line 37
    iget p1, v0, Landroidx/compose/material3/pulltorefresh/r$f;->a:F

    .line 39
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 42
    goto :goto_3

    .line 43
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 45
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    throw p1

    .line 51
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 54
    iget-boolean p2, p0, Landroidx/compose/material3/pulltorefresh/r;->s:Z

    .line 56
    if-eqz p2, :cond_3

    .line 58
    new-instance p1, Ljava/lang/Float;

    .line 60
    invoke-direct {p1, v4}, Ljava/lang/Float;-><init>(F)V

    .line 63
    return-object p1

    .line 64
    :cond_3
    invoke-direct {p0}, Landroidx/compose/material3/pulltorefresh/r;->Ac()F

    .line 67
    move-result p2

    .line 68
    invoke-direct {p0}, Landroidx/compose/material3/pulltorefresh/r;->Hc()I

    .line 71
    move-result v2

    .line 72
    int-to-float v2, v2

    .line 73
    cmpl-float p2, p2, v2

    .line 75
    if-lez p2, :cond_4

    .line 77
    iget-object p2, p0, Landroidx/compose/material3/pulltorefresh/r;->t:Lkotlin/jvm/functions/Function0;

    .line 79
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 82
    :cond_4
    iget-object p2, p0, Landroidx/compose/material3/pulltorefresh/r;->z:Landroidx/compose/runtime/b5;

    .line 84
    invoke-interface {p2}, Landroidx/compose/runtime/d2;->d()F

    .line 87
    move-result p2

    .line 88
    cmpg-float p2, p2, v4

    .line 90
    if-nez p2, :cond_5

    .line 92
    :goto_1
    move p1, v4

    .line 93
    goto :goto_2

    .line 94
    :cond_5
    cmpg-float p2, p1, v4

    .line 96
    if-gez p2, :cond_6

    .line 98
    goto :goto_1

    .line 99
    :cond_6
    :goto_2
    iput p1, v0, Landroidx/compose/material3/pulltorefresh/r$f;->a:F

    .line 101
    iput v3, v0, Landroidx/compose/material3/pulltorefresh/r$f;->d:I

    .line 103
    invoke-direct {p0, v0}, Landroidx/compose/material3/pulltorefresh/r;->wc(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 106
    move-result-object p2

    .line 107
    if-ne p2, v1, :cond_7

    .line 109
    return-object v1

    .line 110
    :cond_7
    :goto_3
    invoke-direct {p0, v4}, Landroidx/compose/material3/pulltorefresh/r;->Lc(F)V

    .line 113
    new-instance p2, Ljava/lang/Float;

    .line 115
    invoke-direct {p2, p1}, Ljava/lang/Float;-><init>(F)V

    .line 118
    return-object p2
.end method

.method private final Lc(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/pulltorefresh/r;->z:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method private final Rc(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/pulltorefresh/r;->y:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method public static final synthetic rc(Landroidx/compose/material3/pulltorefresh/r;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/material3/pulltorefresh/r;->wc(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic sc(Landroidx/compose/material3/pulltorefresh/r;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/material3/pulltorefresh/r;->xc(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic tc(Landroidx/compose/material3/pulltorefresh/r;)I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/material3/pulltorefresh/r;->Hc()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final uc(Landroidx/compose/material3/pulltorefresh/r;)F
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/material3/pulltorefresh/r;->y:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {p0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static final synthetic vc(Landroidx/compose/material3/pulltorefresh/r;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/material3/pulltorefresh/r;->Kc(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final wc(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/material3/pulltorefresh/r$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/compose/material3/pulltorefresh/r$a;

    .line 8
    iget v1, v0, Landroidx/compose/material3/pulltorefresh/r$a;->c:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/material3/pulltorefresh/r$a;->c:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/material3/pulltorefresh/r$a;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/compose/material3/pulltorefresh/r$a;-><init>(Landroidx/compose/material3/pulltorefresh/r;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/compose/material3/pulltorefresh/r$a;->a:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/material3/pulltorefresh/r$a;->c:I

    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_2

    .line 35
    if-ne v2, v3, :cond_1

    .line 37
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    goto :goto_1

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    goto :goto_2

    .line 43
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 45
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    throw p1

    .line 51
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 54
    :try_start_1
    iget-object p1, p0, Landroidx/compose/material3/pulltorefresh/r;->v:Landroidx/compose/material3/pulltorefresh/s;

    .line 56
    iput v3, v0, Landroidx/compose/material3/pulltorefresh/r$a;->c:I

    .line 58
    invoke-interface {p1, v0}, Landroidx/compose/material3/pulltorefresh/s;->c(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 61
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 62
    if-ne p1, v1, :cond_3

    .line 64
    return-object v1

    .line 65
    :cond_3
    :goto_1
    invoke-direct {p0, v4}, Landroidx/compose/material3/pulltorefresh/r;->Lc(F)V

    .line 68
    invoke-direct {p0, v4}, Landroidx/compose/material3/pulltorefresh/r;->Rc(F)V

    .line 71
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 73
    return-object p1

    .line 74
    :goto_2
    invoke-direct {p0, v4}, Landroidx/compose/material3/pulltorefresh/r;->Lc(F)V

    .line 77
    invoke-direct {p0, v4}, Landroidx/compose/material3/pulltorefresh/r;->Rc(F)V

    .line 80
    throw p1
.end method

.method private final xc(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/material3/pulltorefresh/r$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/compose/material3/pulltorefresh/r$b;

    .line 8
    iget v1, v0, Landroidx/compose/material3/pulltorefresh/r$b;->c:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/material3/pulltorefresh/r$b;->c:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/material3/pulltorefresh/r$b;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/compose/material3/pulltorefresh/r$b;-><init>(Landroidx/compose/material3/pulltorefresh/r;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/compose/material3/pulltorefresh/r$b;->a:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/material3/pulltorefresh/r$b;->c:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    goto :goto_1

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    goto :goto_2

    .line 42
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 44
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    throw p1

    .line 50
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 53
    :try_start_1
    iget-object p1, p0, Landroidx/compose/material3/pulltorefresh/r;->v:Landroidx/compose/material3/pulltorefresh/s;

    .line 55
    iput v3, v0, Landroidx/compose/material3/pulltorefresh/r$b;->c:I

    .line 57
    invoke-interface {p1, v0}, Landroidx/compose/material3/pulltorefresh/s;->e(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 60
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 61
    if-ne p1, v1, :cond_3

    .line 63
    return-object v1

    .line 64
    :cond_3
    :goto_1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_4

    .line 70
    invoke-direct {p0}, Landroidx/compose/material3/pulltorefresh/r;->Hc()I

    .line 73
    move-result p1

    .line 74
    int-to-float p1, p1

    .line 75
    invoke-direct {p0, p1}, Landroidx/compose/material3/pulltorefresh/r;->Lc(F)V

    .line 78
    invoke-direct {p0}, Landroidx/compose/material3/pulltorefresh/r;->Hc()I

    .line 81
    move-result p1

    .line 82
    int-to-float p1, p1

    .line 83
    invoke-direct {p0, p1}, Landroidx/compose/material3/pulltorefresh/r;->Rc(F)V

    .line 86
    :cond_4
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 88
    return-object p1

    .line 89
    :goto_2
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 92
    move-result v0

    .line 93
    if-eqz v0, :cond_5

    .line 95
    invoke-direct {p0}, Landroidx/compose/material3/pulltorefresh/r;->Hc()I

    .line 98
    move-result v0

    .line 99
    int-to-float v0, v0

    .line 100
    invoke-direct {p0, v0}, Landroidx/compose/material3/pulltorefresh/r;->Lc(F)V

    .line 103
    invoke-direct {p0}, Landroidx/compose/material3/pulltorefresh/r;->Hc()I

    .line 106
    move-result v0

    .line 107
    int-to-float v0, v0

    .line 108
    invoke-direct {p0, v0}, Landroidx/compose/material3/pulltorefresh/r;->Rc(F)V

    .line 111
    :cond_5
    throw p1
.end method

.method private final yc()F
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/material3/pulltorefresh/r;->Ac()F

    .line 4
    move-result v0

    .line 5
    invoke-direct {p0}, Landroidx/compose/material3/pulltorefresh/r;->Hc()I

    .line 8
    move-result v1

    .line 9
    int-to-float v1, v1

    .line 10
    cmpg-float v0, v0, v1

    .line 12
    if-gtz v0, :cond_0

    .line 14
    invoke-direct {p0}, Landroidx/compose/material3/pulltorefresh/r;->Ac()F

    .line 17
    move-result v0

    .line 18
    return v0

    .line 19
    :cond_0
    invoke-direct {p0}, Landroidx/compose/material3/pulltorefresh/r;->Ec()F

    .line 22
    move-result v0

    .line 23
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 26
    move-result v0

    .line 27
    const/high16 v1, 0x3f800000    # 1.0f

    .line 29
    sub-float/2addr v0, v1

    .line 30
    const/4 v1, 0x0

    .line 31
    const/high16 v2, 0x40000000    # 2.0f

    .line 33
    invoke-static {v0, v1, v2}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 36
    move-result v0

    .line 37
    float-to-double v1, v0

    .line 38
    const/4 v3, 0x2

    .line 39
    int-to-double v3, v3

    .line 40
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->pow(DD)D

    .line 43
    move-result-wide v1

    .line 44
    double-to-float v1, v1

    .line 45
    const/4 v2, 0x4

    .line 46
    int-to-float v2, v2

    .line 47
    div-float/2addr v1, v2

    .line 48
    sub-float/2addr v0, v1

    .line 49
    invoke-direct {p0}, Landroidx/compose/material3/pulltorefresh/r;->Hc()I

    .line 52
    move-result v1

    .line 53
    int-to-float v1, v1

    .line 54
    mul-float/2addr v1, v0

    .line 55
    invoke-direct {p0}, Landroidx/compose/material3/pulltorefresh/r;->Hc()I

    .line 58
    move-result v0

    .line 59
    int-to-float v0, v0

    .line 60
    add-float/2addr v0, v1

    .line 61
    return v0
.end method

.method private final zc(J)J
    .locals 5

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/pulltorefresh/r;->s:Z

    .line 3
    const-wide v1, 0xffffffffL

    .line 8
    const/4 v3, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    move p2, v3

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, Landroidx/compose/material3/pulltorefresh/r;->z:Landroidx/compose/runtime/b5;

    .line 15
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 18
    move-result v0

    .line 19
    and-long/2addr p1, v1

    .line 20
    long-to-int p1, p1

    .line 21
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 24
    move-result p1

    .line 25
    add-float/2addr p1, v0

    .line 26
    cmpg-float p2, p1, v3

    .line 28
    if-gez p2, :cond_1

    .line 30
    move p1, v3

    .line 31
    :cond_1
    iget-object p2, p0, Landroidx/compose/material3/pulltorefresh/r;->z:Landroidx/compose/runtime/b5;

    .line 33
    invoke-interface {p2}, Landroidx/compose/runtime/d2;->d()F

    .line 36
    move-result p2

    .line 37
    sub-float p2, p1, p2

    .line 39
    invoke-direct {p0, p1}, Landroidx/compose/material3/pulltorefresh/r;->Lc(F)V

    .line 42
    invoke-direct {p0}, Landroidx/compose/material3/pulltorefresh/r;->yc()F

    .line 45
    move-result p1

    .line 46
    invoke-direct {p0, p1}, Landroidx/compose/material3/pulltorefresh/r;->Rc(F)V

    .line 49
    :goto_0
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 52
    move-result p1

    .line 53
    int-to-long v3, p1

    .line 54
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 57
    move-result p1

    .line 58
    int-to-long p1, p1

    .line 59
    const/16 v0, 0x20

    .line 61
    shl-long/2addr v3, v0

    .line 62
    and-long/2addr p1, v1

    .line 63
    or-long/2addr p1, v3

    .line 64
    return-wide p1
.end method


# virtual methods
.method public final Cc()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/pulltorefresh/r;->u:Z

    .line 3
    return v0
.end method

.method public final Dc()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/pulltorefresh/r;->t:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final Fc()Landroidx/compose/material3/pulltorefresh/s;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/pulltorefresh/r;->v:Landroidx/compose/material3/pulltorefresh/s;

    .line 3
    return-object v0
.end method

.method public final Gc()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/pulltorefresh/r;->w:F

    .line 3
    return v0
.end method

.method public Ib()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final Jc()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/pulltorefresh/r;->s:Z

    .line 3
    return v0
.end method

.method public L2(JJI)J
    .locals 6

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/material3/pulltorefresh/r;->v:Landroidx/compose/material3/pulltorefresh/s;

    .line 3
    invoke-interface {p1}, Landroidx/compose/material3/pulltorefresh/s;->b()Z

    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Lo0/g;->c()J

    .line 17
    move-result-wide p1

    .line 18
    return-wide p1

    .line 19
    :cond_0
    iget-boolean p1, p0, Landroidx/compose/material3/pulltorefresh/r;->u:Z

    .line 21
    if-nez p1, :cond_1

    .line 23
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {}, Lo0/g;->c()J

    .line 31
    move-result-wide p1

    .line 32
    return-wide p1

    .line 33
    :cond_1
    sget-object p1, Landroidx/compose/ui/input/nestedscroll/g;->b:Landroidx/compose/ui/input/nestedscroll/g$a;

    .line 35
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-static {}, Landroidx/compose/ui/input/nestedscroll/g;->e()I

    .line 41
    move-result p1

    .line 42
    if-ne p5, p1, :cond_2

    .line 44
    invoke-direct {p0, p3, p4}, Landroidx/compose/material3/pulltorefresh/r;->zc(J)J

    .line 47
    move-result-wide p1

    .line 48
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 51
    move-result-object v0

    .line 52
    new-instance v3, Landroidx/compose/material3/pulltorefresh/r$d;

    .line 54
    const/4 p3, 0x0

    .line 55
    invoke-direct {v3, p0, p3}, Landroidx/compose/material3/pulltorefresh/r$d;-><init>(Landroidx/compose/material3/pulltorefresh/r;Lkotlin/coroutines/Continuation;)V

    .line 58
    const/4 v4, 0x3

    .line 59
    const/4 v5, 0x0

    .line 60
    const/4 v1, 0x0

    .line 61
    const/4 v2, 0x0

    .line 62
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 65
    return-wide p1

    .line 66
    :cond_2
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 68
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    invoke-static {}, Lo0/g;->c()J

    .line 74
    move-result-wide p1

    .line 75
    return-wide p1
.end method

.method public final Mc(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/material3/pulltorefresh/r;->u:Z

    .line 3
    return-void
.end method

.method public final Nc(Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/pulltorefresh/r;->t:Lkotlin/jvm/functions/Function0;

    .line 3
    return-void
.end method

.method public final Oc(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/material3/pulltorefresh/r;->s:Z

    .line 3
    return-void
.end method

.method public Pb()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/pulltorefresh/r;->x:Landroidx/compose/ui/node/j;

    .line 3
    invoke-virtual {p0, v0}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 6
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 9
    move-result-object v1

    .line 10
    new-instance v4, Landroidx/compose/material3/pulltorefresh/r$c;

    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-direct {v4, p0, v0}, Landroidx/compose/material3/pulltorefresh/r$c;-><init>(Landroidx/compose/material3/pulltorefresh/r;Lkotlin/coroutines/Continuation;)V

    .line 16
    const/4 v5, 0x3

    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 23
    iget-boolean v0, p0, Landroidx/compose/material3/pulltorefresh/r;->s:Z

    .line 25
    if-eqz v0, :cond_0

    .line 27
    invoke-direct {p0}, Landroidx/compose/material3/pulltorefresh/r;->Hc()I

    .line 30
    move-result v0

    .line 31
    int-to-float v0, v0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v0, 0x0

    .line 34
    :goto_0
    invoke-direct {p0, v0}, Landroidx/compose/material3/pulltorefresh/r;->Rc(F)V

    .line 37
    return-void
.end method

.method public final Pc(Landroidx/compose/material3/pulltorefresh/s;)V
    .locals 0
    .param p1    # Landroidx/compose/material3/pulltorefresh/s;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/pulltorefresh/r;->v:Landroidx/compose/material3/pulltorefresh/s;

    .line 3
    return-void
.end method

.method public final Qc(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/material3/pulltorefresh/r;->w:F

    .line 3
    return-void
.end method

.method public final Sc()V
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 4
    move-result-object v0

    .line 5
    new-instance v3, Landroidx/compose/material3/pulltorefresh/r$g;

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v3, p0, v1}, Landroidx/compose/material3/pulltorefresh/r$g;-><init>(Landroidx/compose/material3/pulltorefresh/r;Lkotlin/coroutines/Continuation;)V

    .line 11
    const/4 v4, 0x3

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 17
    return-void
.end method

.method public ja(JI)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/pulltorefresh/r;->v:Landroidx/compose/material3/pulltorefresh/s;

    .line 3
    invoke-interface {v0}, Landroidx/compose/material3/pulltorefresh/s;->b()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Lo0/g;->c()J

    .line 17
    move-result-wide p1

    .line 18
    return-wide p1

    .line 19
    :cond_0
    iget-boolean v0, p0, Landroidx/compose/material3/pulltorefresh/r;->u:Z

    .line 21
    if-nez v0, :cond_1

    .line 23
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {}, Lo0/g;->c()J

    .line 31
    move-result-wide p1

    .line 32
    return-wide p1

    .line 33
    :cond_1
    sget-object v0, Landroidx/compose/ui/input/nestedscroll/g;->b:Landroidx/compose/ui/input/nestedscroll/g$a;

    .line 35
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-static {}, Landroidx/compose/ui/input/nestedscroll/g;->e()I

    .line 41
    move-result v0

    .line 42
    if-ne p3, v0, :cond_2

    .line 44
    const-wide v0, 0xffffffffL

    .line 49
    and-long/2addr v0, p1

    .line 50
    long-to-int p3, v0

    .line 51
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 54
    move-result p3

    .line 55
    const/4 v0, 0x0

    .line 56
    cmpg-float p3, p3, v0

    .line 58
    if-gez p3, :cond_2

    .line 60
    invoke-direct {p0, p1, p2}, Landroidx/compose/material3/pulltorefresh/r;->zc(J)J

    .line 63
    move-result-wide p1

    .line 64
    return-wide p1

    .line 65
    :cond_2
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 67
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    invoke-static {}, Lo0/g;->c()J

    .line 73
    move-result-wide p1

    .line 74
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
    instance-of v0, p3, Landroidx/compose/material3/pulltorefresh/r$e;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/compose/material3/pulltorefresh/r$e;

    .line 8
    iget v1, v0, Landroidx/compose/material3/pulltorefresh/r$e;->d:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/material3/pulltorefresh/r$e;->d:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/material3/pulltorefresh/r$e;

    .line 22
    invoke-direct {v0, p0, p3}, Landroidx/compose/material3/pulltorefresh/r$e;-><init>(Landroidx/compose/material3/pulltorefresh/r;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/compose/material3/pulltorefresh/r$e;->b:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/material3/pulltorefresh/r$e;->d:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget p1, v0, Landroidx/compose/material3/pulltorefresh/r$e;->a:F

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
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->n(J)F

    .line 56
    move-result p1

    .line 57
    const/4 p2, 0x0

    .line 58
    iput p2, v0, Landroidx/compose/material3/pulltorefresh/r$e;->a:F

    .line 60
    iput v3, v0, Landroidx/compose/material3/pulltorefresh/r$e;->d:I

    .line 62
    invoke-direct {p0, p1, v0}, Landroidx/compose/material3/pulltorefresh/r;->Kc(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 65
    move-result-object p3

    .line 66
    if-ne p3, v1, :cond_3

    .line 68
    return-object v1

    .line 69
    :cond_3
    move p1, p2

    .line 70
    :goto_1
    check-cast p3, Ljava/lang/Number;

    .line 72
    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    .line 75
    move-result p2

    .line 76
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/e0;->a(FF)J

    .line 79
    move-result-wide p1

    .line 80
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->b(J)Landroidx/compose/ui/unit/d0;

    .line 83
    move-result-object p1

    .line 84
    return-object p1
.end method
