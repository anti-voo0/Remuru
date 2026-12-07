.class public final Landroidx/compose/foundation/gestures/z0$a;
.super Ljava/lang/Object;
.source "TransformableState.kt"

# interfaces
.implements Landroidx/compose/animation/core/a5;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/z0;->a(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/w4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/compose/animation/core/a5<",
        "TV;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTransformableState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformableState.kt\nandroidx/compose/foundation/gestures/DelegatingAnimationSpec$vectorize$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,704:1\n65#2:705\n69#2:708\n60#3:706\n70#3:709\n53#3,3:711\n53#3,3:715\n23#4:707\n30#5:710\n30#5:714\n*S KotlinDebug\n*F\n+ 1 TransformableState.kt\nandroidx/compose/foundation/gestures/DelegatingAnimationSpec$vectorize$1\n*L\n542#1:705\n542#1:708\n542#1:706\n542#1:709\n542#1:711,3\n553#1:715,3\n542#1:707\n542#1:710\n553#1:714\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010\t\n\u0002\u0008\u0007*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00028\u00000\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0013\u0010\t\u001a\u00020\u0003*\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\t\u0010\u0005J\'\u0010\r\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J/\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J/\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0017\u00a8\u0006\u0019"
    }
    d2 = {
        "androidx/compose/foundation/gestures/z0$a",
        "Landroidx/compose/animation/core/a5;",
        "Landroidx/compose/foundation/gestures/d0;",
        "Landroidx/compose/animation/core/r;",
        "q",
        "(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/r;",
        "Landroidx/compose/animation/core/s;",
        "o",
        "(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/s;",
        "n",
        "zoom",
        "offset",
        "rotation",
        "p",
        "(Landroidx/compose/animation/core/r;Landroidx/compose/animation/core/s;Landroidx/compose/animation/core/r;)Landroidx/compose/animation/core/v;",
        "initialValue",
        "targetValue",
        "initialVelocity",
        "",
        "c",
        "(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)J",
        "playTimeNanos",
        "g",
        "(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;",
        "i",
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
        "SMAP\nTransformableState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformableState.kt\nandroidx/compose/foundation/gestures/DelegatingAnimationSpec$vectorize$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,704:1\n65#2:705\n69#2:708\n60#3:706\n70#3:709\n53#3,3:711\n53#3,3:715\n23#4:707\n30#5:710\n30#5:714\n*S KotlinDebug\n*F\n+ 1 TransformableState.kt\nandroidx/compose/foundation/gestures/DelegatingAnimationSpec$vectorize$1\n*L\n542#1:705\n542#1:708\n542#1:706\n542#1:709\n542#1:711,3\n553#1:715,3\n542#1:707\n542#1:710\n553#1:714\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/animation/core/b4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/b4<",
            "Landroidx/compose/foundation/gestures/d0;",
            "TV;>;"
        }
    .end annotation
.end field

.field final synthetic b:Landroidx/compose/animation/core/w4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/w4<",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:Landroidx/compose/animation/core/w4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/w4<",
            "Landroidx/compose/animation/core/s;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Landroidx/compose/animation/core/w4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/w4<",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/animation/core/b4;Landroidx/compose/animation/core/w4;Landroidx/compose/animation/core/w4;Landroidx/compose/animation/core/w4;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/b4<",
            "Landroidx/compose/foundation/gestures/d0;",
            "TV;>;",
            "Landroidx/compose/animation/core/w4<",
            "Landroidx/compose/animation/core/r;",
            ">;",
            "Landroidx/compose/animation/core/w4<",
            "Landroidx/compose/animation/core/s;",
            ">;",
            "Landroidx/compose/animation/core/w4<",
            "Landroidx/compose/animation/core/r;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/z0$a;->a:Landroidx/compose/animation/core/b4;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/z0$a;->b:Landroidx/compose/animation/core/w4;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/gestures/z0$a;->c:Landroidx/compose/animation/core/w4;

    .line 7
    iput-object p4, p0, Landroidx/compose/foundation/gestures/z0$a;->d:Landroidx/compose/animation/core/w4;

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    return-void
.end method

.method private final n(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/r;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/jvm/internal/FloatCompanionObject;->a:Lkotlin/jvm/internal/FloatCompanionObject;

    .line 3
    invoke-static {v0}, Landroidx/compose/animation/core/v4;->P(Lkotlin/jvm/internal/FloatCompanionObject;)Landroidx/compose/animation/core/b4;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/animation/core/b4;->a()Lkotlin/jvm/functions/Function1;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/d0;->f()F

    .line 14
    move-result p1

    .line 15
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 18
    move-result-object p1

    .line 19
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Landroidx/compose/animation/core/r;

    .line 25
    return-object p1
.end method

.method private final o(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/s;
    .locals 8

    .prologue
    .line 1
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 3
    invoke-static {v0}, Landroidx/compose/animation/core/v4;->R(Lo0/g$a;)Landroidx/compose/animation/core/b4;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/animation/core/b4;->a()Lkotlin/jvm/functions/Function1;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/d0;->g()J

    .line 14
    move-result-wide v1

    .line 15
    const/16 v3, 0x20

    .line 17
    shr-long/2addr v1, v3

    .line 18
    long-to-int v1, v1

    .line 19
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 22
    move-result v1

    .line 23
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/d0;->g()J

    .line 26
    move-result-wide v4

    .line 27
    const-wide v6, 0xffffffffL

    .line 32
    and-long/2addr v4, v6

    .line 33
    long-to-int p1, v4

    .line 34
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 37
    move-result p1

    .line 38
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 41
    move-result v1

    .line 42
    int-to-long v1, v1

    .line 43
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 46
    move-result p1

    .line 47
    int-to-long v4, p1

    .line 48
    shl-long/2addr v1, v3

    .line 49
    and-long v3, v4, v6

    .line 51
    or-long/2addr v1, v3

    .line 52
    invoke-static {v1, v2}, Lo0/g;->d(J)Lo0/g;

    .line 55
    move-result-object p1

    .line 56
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Landroidx/compose/animation/core/s;

    .line 62
    return-object p1
.end method

.method private final p(Landroidx/compose/animation/core/r;Landroidx/compose/animation/core/s;Landroidx/compose/animation/core/r;)Landroidx/compose/animation/core/v;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/r;",
            "Landroidx/compose/animation/core/s;",
            "Landroidx/compose/animation/core/r;",
            ")TV;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/z0$a;->a:Landroidx/compose/animation/core/b4;

    .line 3
    invoke-interface {v0}, Landroidx/compose/animation/core/b4;->a()Lkotlin/jvm/functions/Function1;

    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroidx/compose/foundation/gestures/d0;

    .line 9
    invoke-virtual {p1}, Landroidx/compose/animation/core/r;->f()F

    .line 12
    move-result v2

    .line 13
    invoke-virtual {p2}, Landroidx/compose/animation/core/s;->f()F

    .line 16
    move-result p1

    .line 17
    invoke-virtual {p2}, Landroidx/compose/animation/core/s;->g()F

    .line 20
    move-result p2

    .line 21
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 24
    move-result p1

    .line 25
    int-to-long v3, p1

    .line 26
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 29
    move-result p1

    .line 30
    int-to-long p1, p1

    .line 31
    const/16 v5, 0x20

    .line 33
    shl-long/2addr v3, v5

    .line 34
    const-wide v5, 0xffffffffL

    .line 39
    and-long/2addr p1, v5

    .line 40
    or-long/2addr v3, p1

    .line 41
    invoke-virtual {p3}, Landroidx/compose/animation/core/r;->f()F

    .line 44
    move-result v5

    .line 45
    const/4 v6, 0x0

    .line 46
    invoke-direct/range {v1 .. v6}, Landroidx/compose/foundation/gestures/d0;-><init>(FJFLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 49
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    move-result-object p1

    .line 53
    check-cast p1, Landroidx/compose/animation/core/v;

    .line 55
    return-object p1
.end method

.method private final q(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/r;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/jvm/internal/FloatCompanionObject;->a:Lkotlin/jvm/internal/FloatCompanionObject;

    .line 3
    invoke-static {v0}, Landroidx/compose/animation/core/v4;->P(Lkotlin/jvm/internal/FloatCompanionObject;)Landroidx/compose/animation/core/b4;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/animation/core/b4;->a()Lkotlin/jvm/functions/Function1;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/d0;->h()F

    .line 14
    move-result p1

    .line 15
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 18
    move-result-object p1

    .line 19
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Landroidx/compose/animation/core/r;

    .line 25
    return-object p1
.end method


# virtual methods
.method public c(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)J
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;TV;TV;)J"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/z0$a;->a:Landroidx/compose/animation/core/b4;

    .line 3
    invoke-interface {v0}, Landroidx/compose/animation/core/b4;->b()Lkotlin/jvm/functions/Function1;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Landroidx/compose/foundation/gestures/d0;

    .line 13
    iget-object v0, p0, Landroidx/compose/foundation/gestures/z0$a;->a:Landroidx/compose/animation/core/b4;

    .line 15
    invoke-interface {v0}, Landroidx/compose/animation/core/b4;->b()Lkotlin/jvm/functions/Function1;

    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    move-result-object p2

    .line 23
    check-cast p2, Landroidx/compose/foundation/gestures/d0;

    .line 25
    iget-object v0, p0, Landroidx/compose/foundation/gestures/z0$a;->a:Landroidx/compose/animation/core/b4;

    .line 27
    invoke-interface {v0}, Landroidx/compose/animation/core/b4;->b()Lkotlin/jvm/functions/Function1;

    .line 30
    move-result-object v0

    .line 31
    invoke-interface {v0, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    move-result-object p3

    .line 35
    check-cast p3, Landroidx/compose/foundation/gestures/d0;

    .line 37
    iget-object v0, p0, Landroidx/compose/foundation/gestures/z0$a;->b:Landroidx/compose/animation/core/w4;

    .line 39
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/z0$a;->q(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/r;

    .line 42
    move-result-object v1

    .line 43
    invoke-direct {p0, p2}, Landroidx/compose/foundation/gestures/z0$a;->q(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/r;

    .line 46
    move-result-object v2

    .line 47
    invoke-direct {p0, p3}, Landroidx/compose/foundation/gestures/z0$a;->q(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/r;

    .line 50
    move-result-object v3

    .line 51
    invoke-interface {v0, v1, v2, v3}, Landroidx/compose/animation/core/w4;->c(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)J

    .line 54
    move-result-wide v0

    .line 55
    iget-object v2, p0, Landroidx/compose/foundation/gestures/z0$a;->c:Landroidx/compose/animation/core/w4;

    .line 57
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/z0$a;->o(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/s;

    .line 60
    move-result-object v3

    .line 61
    invoke-direct {p0, p2}, Landroidx/compose/foundation/gestures/z0$a;->o(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/s;

    .line 64
    move-result-object v4

    .line 65
    invoke-direct {p0, p3}, Landroidx/compose/foundation/gestures/z0$a;->o(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/s;

    .line 68
    move-result-object v5

    .line 69
    invoke-interface {v2, v3, v4, v5}, Landroidx/compose/animation/core/w4;->c(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)J

    .line 72
    move-result-wide v2

    .line 73
    iget-object v4, p0, Landroidx/compose/foundation/gestures/z0$a;->d:Landroidx/compose/animation/core/w4;

    .line 75
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/z0$a;->n(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/r;

    .line 78
    move-result-object p1

    .line 79
    invoke-direct {p0, p2}, Landroidx/compose/foundation/gestures/z0$a;->n(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/r;

    .line 82
    move-result-object p2

    .line 83
    invoke-direct {p0, p3}, Landroidx/compose/foundation/gestures/z0$a;->n(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/r;

    .line 86
    move-result-object p3

    .line 87
    invoke-interface {v4, p1, p2, p3}, Landroidx/compose/animation/core/w4;->c(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)J

    .line 90
    move-result-wide p1

    .line 91
    invoke-static {v2, v3, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 94
    move-result-wide p1

    .line 95
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 98
    move-result-wide p1

    .line 99
    return-wide p1
.end method

.method public g(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTV;TV;TV;)TV;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/z0$a;->a:Landroidx/compose/animation/core/b4;

    .line 3
    invoke-interface {v0}, Landroidx/compose/animation/core/b4;->b()Lkotlin/jvm/functions/Function1;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-result-object p3

    .line 11
    check-cast p3, Landroidx/compose/foundation/gestures/d0;

    .line 13
    iget-object v0, p0, Landroidx/compose/foundation/gestures/z0$a;->a:Landroidx/compose/animation/core/b4;

    .line 15
    invoke-interface {v0}, Landroidx/compose/animation/core/b4;->b()Lkotlin/jvm/functions/Function1;

    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0, p4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    move-result-object p4

    .line 23
    check-cast p4, Landroidx/compose/foundation/gestures/d0;

    .line 25
    iget-object v0, p0, Landroidx/compose/foundation/gestures/z0$a;->a:Landroidx/compose/animation/core/b4;

    .line 27
    invoke-interface {v0}, Landroidx/compose/animation/core/b4;->b()Lkotlin/jvm/functions/Function1;

    .line 30
    move-result-object v0

    .line 31
    invoke-interface {v0, p5}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    move-result-object p5

    .line 35
    check-cast p5, Landroidx/compose/foundation/gestures/d0;

    .line 37
    iget-object v0, p0, Landroidx/compose/foundation/gestures/z0$a;->b:Landroidx/compose/animation/core/w4;

    .line 39
    invoke-direct {p0, p3}, Landroidx/compose/foundation/gestures/z0$a;->q(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/r;

    .line 42
    move-result-object v3

    .line 43
    invoke-direct {p0, p4}, Landroidx/compose/foundation/gestures/z0$a;->q(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/r;

    .line 46
    move-result-object v4

    .line 47
    invoke-direct {p0, p5}, Landroidx/compose/foundation/gestures/z0$a;->q(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/r;

    .line 50
    move-result-object v5

    .line 51
    move-wide v1, p1

    .line 52
    invoke-interface/range {v0 .. v5}, Landroidx/compose/animation/core/w4;->g(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;

    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Landroidx/compose/animation/core/r;

    .line 58
    iget-object v0, p0, Landroidx/compose/foundation/gestures/z0$a;->c:Landroidx/compose/animation/core/w4;

    .line 60
    invoke-direct {p0, p3}, Landroidx/compose/foundation/gestures/z0$a;->o(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/s;

    .line 63
    move-result-object v3

    .line 64
    invoke-direct {p0, p4}, Landroidx/compose/foundation/gestures/z0$a;->o(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/s;

    .line 67
    move-result-object v4

    .line 68
    invoke-direct {p0, p5}, Landroidx/compose/foundation/gestures/z0$a;->o(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/s;

    .line 71
    move-result-object v5

    .line 72
    invoke-interface/range {v0 .. v5}, Landroidx/compose/animation/core/w4;->g(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;

    .line 75
    move-result-object p2

    .line 76
    check-cast p2, Landroidx/compose/animation/core/s;

    .line 78
    iget-object v0, p0, Landroidx/compose/foundation/gestures/z0$a;->d:Landroidx/compose/animation/core/w4;

    .line 80
    invoke-direct {p0, p3}, Landroidx/compose/foundation/gestures/z0$a;->n(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/r;

    .line 83
    move-result-object v3

    .line 84
    invoke-direct {p0, p4}, Landroidx/compose/foundation/gestures/z0$a;->n(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/r;

    .line 87
    move-result-object v4

    .line 88
    invoke-direct {p0, p5}, Landroidx/compose/foundation/gestures/z0$a;->n(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/r;

    .line 91
    move-result-object v5

    .line 92
    invoke-interface/range {v0 .. v5}, Landroidx/compose/animation/core/w4;->g(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;

    .line 95
    move-result-object p3

    .line 96
    check-cast p3, Landroidx/compose/animation/core/r;

    .line 98
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/z0$a;->p(Landroidx/compose/animation/core/r;Landroidx/compose/animation/core/s;Landroidx/compose/animation/core/r;)Landroidx/compose/animation/core/v;

    .line 101
    move-result-object p1

    .line 102
    return-object p1
.end method

.method public i(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTV;TV;TV;)TV;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/z0$a;->a:Landroidx/compose/animation/core/b4;

    .line 3
    invoke-interface {v0}, Landroidx/compose/animation/core/b4;->b()Lkotlin/jvm/functions/Function1;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-result-object p3

    .line 11
    check-cast p3, Landroidx/compose/foundation/gestures/d0;

    .line 13
    iget-object v0, p0, Landroidx/compose/foundation/gestures/z0$a;->a:Landroidx/compose/animation/core/b4;

    .line 15
    invoke-interface {v0}, Landroidx/compose/animation/core/b4;->b()Lkotlin/jvm/functions/Function1;

    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0, p4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    move-result-object p4

    .line 23
    check-cast p4, Landroidx/compose/foundation/gestures/d0;

    .line 25
    iget-object v0, p0, Landroidx/compose/foundation/gestures/z0$a;->a:Landroidx/compose/animation/core/b4;

    .line 27
    invoke-interface {v0}, Landroidx/compose/animation/core/b4;->b()Lkotlin/jvm/functions/Function1;

    .line 30
    move-result-object v0

    .line 31
    invoke-interface {v0, p5}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    move-result-object p5

    .line 35
    check-cast p5, Landroidx/compose/foundation/gestures/d0;

    .line 37
    iget-object v0, p0, Landroidx/compose/foundation/gestures/z0$a;->b:Landroidx/compose/animation/core/w4;

    .line 39
    invoke-direct {p0, p3}, Landroidx/compose/foundation/gestures/z0$a;->q(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/r;

    .line 42
    move-result-object v3

    .line 43
    invoke-direct {p0, p4}, Landroidx/compose/foundation/gestures/z0$a;->q(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/r;

    .line 46
    move-result-object v4

    .line 47
    invoke-direct {p0, p5}, Landroidx/compose/foundation/gestures/z0$a;->q(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/r;

    .line 50
    move-result-object v5

    .line 51
    move-wide v1, p1

    .line 52
    invoke-interface/range {v0 .. v5}, Landroidx/compose/animation/core/w4;->i(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;

    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Landroidx/compose/animation/core/r;

    .line 58
    iget-object v0, p0, Landroidx/compose/foundation/gestures/z0$a;->c:Landroidx/compose/animation/core/w4;

    .line 60
    invoke-direct {p0, p3}, Landroidx/compose/foundation/gestures/z0$a;->o(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/s;

    .line 63
    move-result-object v3

    .line 64
    invoke-direct {p0, p4}, Landroidx/compose/foundation/gestures/z0$a;->o(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/s;

    .line 67
    move-result-object v4

    .line 68
    invoke-direct {p0, p5}, Landroidx/compose/foundation/gestures/z0$a;->o(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/s;

    .line 71
    move-result-object v5

    .line 72
    invoke-interface/range {v0 .. v5}, Landroidx/compose/animation/core/w4;->i(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;

    .line 75
    move-result-object p2

    .line 76
    check-cast p2, Landroidx/compose/animation/core/s;

    .line 78
    iget-object v0, p0, Landroidx/compose/foundation/gestures/z0$a;->d:Landroidx/compose/animation/core/w4;

    .line 80
    invoke-direct {p0, p3}, Landroidx/compose/foundation/gestures/z0$a;->n(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/r;

    .line 83
    move-result-object v3

    .line 84
    invoke-direct {p0, p4}, Landroidx/compose/foundation/gestures/z0$a;->n(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/r;

    .line 87
    move-result-object v4

    .line 88
    invoke-direct {p0, p5}, Landroidx/compose/foundation/gestures/z0$a;->n(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/r;

    .line 91
    move-result-object v5

    .line 92
    invoke-interface/range {v0 .. v5}, Landroidx/compose/animation/core/w4;->i(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;

    .line 95
    move-result-object p3

    .line 96
    check-cast p3, Landroidx/compose/animation/core/r;

    .line 98
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/z0$a;->p(Landroidx/compose/animation/core/r;Landroidx/compose/animation/core/s;Landroidx/compose/animation/core/r;)Landroidx/compose/animation/core/v;

    .line 101
    move-result-object p1

    .line 102
    return-object p1
.end method
