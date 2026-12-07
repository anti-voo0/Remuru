.class public final Landroidx/compose/foundation/text/selection/o2;
.super Ljava/lang/Object;
.source "SelectionMagnifier.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSelectionMagnifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,104:1\n1047#2,6:105\n1047#2,6:111\n1047#2,6:117\n1047#2,6:134\n273#3:123\n30#3:129\n30#3:141\n65#4:124\n69#4:127\n60#5:125\n70#5:128\n53#5,3:130\n53#5,3:142\n23#6:126\n85#7:133\n85#7:140\n*S KotlinDebug\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt\n*L\n75#1:105,6\n76#1:111,6\n80#1:117,6\n66#1:134,6\n43#1:123\n49#1:129\n53#1:141\n44#1:124\n44#1:127\n44#1:125\n44#1:128\n49#1:130,3\n53#1:142,3\n44#1:126\n65#1:133\n75#1:140\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u001aJ\u0010\t\u001a\u00020\u0000*\u00020\u00002\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00012\'\u0010\u0008\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00020\u0001\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\u0007\u0012\u0004\u0012\u00020\u00000\u0004H\u0000\u00a2\u0006\u0004\u0008\t\u0010\n\u001a#\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u000c2\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0001H\u0003\u00a2\u0006\u0004\u0008\r\u0010\u000e\"\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011\"&\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u00138\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\"\u001a\u0010\u001d\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u001c\" \u0010#\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u001e8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008!\u0010\"\u00a8\u0006%\u00b2\u0006\u000c\u0010\u0007\u001a\u00020\u00028\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010$\u001a\u00020\u00028\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "Lkotlin/Function0;",
        "Lo0/g;",
        "magnifierCenter",
        "Lkotlin/Function1;",
        "Lkotlin/ParameterName;",
        "name",
        "animatedCenter",
        "platformMagnifier",
        "h",
        "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;",
        "targetCalculation",
        "Landroidx/compose/runtime/d9;",
        "o",
        "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;",
        "Landroidx/compose/animation/core/s;",
        "a",
        "Landroidx/compose/animation/core/s;",
        "UnspecifiedAnimationVector2D",
        "Landroidx/compose/animation/core/b4;",
        "b",
        "Landroidx/compose/animation/core/b4;",
        "n",
        "()Landroidx/compose/animation/core/b4;",
        "UnspecifiedSafeOffsetVectorConverter",
        "c",
        "J",
        "m",
        "()J",
        "OffsetDisplacementThreshold",
        "Landroidx/compose/animation/core/s2;",
        "d",
        "Landroidx/compose/animation/core/s2;",
        "l",
        "()Landroidx/compose/animation/core/s2;",
        "MagnifierSpringSpec",
        "targetValue",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSelectionMagnifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,104:1\n1047#2,6:105\n1047#2,6:111\n1047#2,6:117\n1047#2,6:134\n273#3:123\n30#3:129\n30#3:141\n65#4:124\n69#4:127\n60#5:125\n70#5:128\n53#5,3:130\n53#5,3:142\n23#6:126\n85#7:133\n85#7:140\n*S KotlinDebug\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt\n*L\n75#1:105,6\n76#1:111,6\n80#1:117,6\n66#1:134,6\n43#1:123\n49#1:129\n53#1:141\n44#1:124\n44#1:127\n44#1:125\n44#1:128\n49#1:130,3\n53#1:142,3\n44#1:126\n65#1:133\n75#1:140\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/compose/animation/core/s;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Landroidx/compose/animation/core/b4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/b4<",
            "Lo0/g;",
            "Landroidx/compose/animation/core/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:J

.field private static final d:Landroidx/compose/animation/core/s2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/s2<",
            "Lo0/g;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/core/s;

    .line 3
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 5
    invoke-direct {v0, v1, v1}, Landroidx/compose/animation/core/s;-><init>(FF)V

    .line 8
    sput-object v0, Landroidx/compose/foundation/text/selection/o2;->a:Landroidx/compose/animation/core/s;

    .line 10
    new-instance v0, Landroidx/compose/foundation/text/selection/k2;

    .line 12
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 15
    new-instance v1, Landroidx/compose/foundation/text/selection/l2;

    .line 17
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 20
    invoke-static {v0, v1}, Landroidx/compose/animation/core/v4;->K(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/core/b4;

    .line 23
    move-result-object v0

    .line 24
    sput-object v0, Landroidx/compose/foundation/text/selection/o2;->b:Landroidx/compose/animation/core/b4;

    .line 26
    const v0, 0x3c23d70a    # 0.01f

    .line 29
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 32
    move-result v1

    .line 33
    int-to-long v1, v1

    .line 34
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 37
    move-result v0

    .line 38
    int-to-long v3, v0

    .line 39
    const/16 v0, 0x20

    .line 41
    shl-long v0, v1, v0

    .line 43
    const-wide v5, 0xffffffffL

    .line 48
    and-long v2, v3, v5

    .line 50
    or-long/2addr v0, v2

    .line 51
    sput-wide v0, Landroidx/compose/foundation/text/selection/o2;->c:J

    .line 53
    new-instance v2, Landroidx/compose/animation/core/s2;

    .line 55
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    .line 58
    move-result-object v5

    .line 59
    const/4 v6, 0x3

    .line 60
    const/4 v7, 0x0

    .line 61
    const/4 v3, 0x0

    .line 62
    const/4 v4, 0x0

    .line 63
    invoke-direct/range {v2 .. v7}, Landroidx/compose/animation/core/s2;-><init>(FFLjava/lang/Object;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 66
    sput-object v2, Landroidx/compose/foundation/text/selection/o2;->d:Landroidx/compose/animation/core/s2;

    .line 68
    return-void
.end method

.method public static synthetic a(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/selection/o2;->i(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lo0/g;)Landroidx/compose/animation/core/s;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/selection/o2;->e(Lo0/g;)Landroidx/compose/animation/core/s;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/runtime/d9;)Lo0/g;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/selection/o2;->k(Landroidx/compose/runtime/d9;)Lo0/g;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/animation/core/s;)Lo0/g;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/selection/o2;->f(Landroidx/compose/animation/core/s;)Lo0/g;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final e(Lo0/g;)Landroidx/compose/animation/core/s;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Lo0/g;->B()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0x7fffffff7fffffffL

    .line 10
    and-long/2addr v0, v2

    .line 11
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 16
    cmp-long v0, v0, v2

    .line 18
    if-eqz v0, :cond_0

    .line 20
    new-instance v0, Landroidx/compose/animation/core/s;

    .line 22
    invoke-virtual {p0}, Lo0/g;->B()J

    .line 25
    move-result-wide v1

    .line 26
    const/16 v3, 0x20

    .line 28
    shr-long/2addr v1, v3

    .line 29
    long-to-int v1, v1

    .line 30
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 33
    move-result v1

    .line 34
    invoke-virtual {p0}, Lo0/g;->B()J

    .line 37
    move-result-wide v2

    .line 38
    const-wide v4, 0xffffffffL

    .line 43
    and-long/2addr v2, v4

    .line 44
    long-to-int p0, v2

    .line 45
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 48
    move-result p0

    .line 49
    invoke-direct {v0, v1, p0}, Landroidx/compose/animation/core/s;-><init>(FF)V

    .line 52
    return-object v0

    .line 53
    :cond_0
    sget-object p0, Landroidx/compose/foundation/text/selection/o2;->a:Landroidx/compose/animation/core/s;

    .line 55
    return-object p0
.end method

.method private static final f(Landroidx/compose/animation/core/s;)Lo0/g;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/core/s;->f()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/animation/core/s;->g()F

    .line 8
    move-result p0

    .line 9
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 12
    move-result v0

    .line 13
    int-to-long v0, v0

    .line 14
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 17
    move-result p0

    .line 18
    int-to-long v2, p0

    .line 19
    const/16 p0, 0x20

    .line 21
    shl-long/2addr v0, p0

    .line 22
    const-wide v4, 0xffffffffL

    .line 27
    and-long/2addr v2, v4

    .line 28
    or-long/2addr v0, v2

    .line 29
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public static final synthetic g(Landroidx/compose/runtime/d9;)J
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/selection/o2;->p(Landroidx/compose/runtime/d9;)J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public static final h(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;
    .locals 1
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function0<",
            "Lo0/g;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lkotlin/jvm/functions/Function0<",
            "Lo0/g;",
            ">;+",
            "Landroidx/compose/ui/g0;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/selection/m2;

    .line 3
    invoke-direct {v0, p1, p2}, Landroidx/compose/foundation/text/selection/m2;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V

    .line 6
    const/4 p1, 0x1

    .line 7
    const/4 p2, 0x0

    .line 8
    invoke-static {p0, p2, v0, p1, p2}, Landroidx/compose/ui/n;->k(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method private static final i(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
    .locals 2
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xa6b
        key = 0x2d4acc1b
        startOffset = 0x9ce
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    const p2, 0x2d4acc1b

    .line 4
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const/4 v0, -0x1

    .line 14
    const-string v1, "androidx.compose.foundation.text.selection.animatedSelectionMagnifier.<anonymous> (SelectionMagnifier.kt:64)"

    .line 16
    invoke-static {p2, p4, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    const/4 p2, 0x0

    .line 20
    invoke-static {p0, p3, p2}, Landroidx/compose/foundation/text/selection/o2;->o(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 23
    move-result-object p0

    .line 24
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 27
    move-result p2

    .line 28
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 31
    move-result-object p4

    .line 32
    if-nez p2, :cond_1

    .line 34
    sget-object p2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 36
    invoke-virtual {p2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 39
    move-result-object p2

    .line 40
    if-ne p4, p2, :cond_2

    .line 42
    :cond_1
    new-instance p4, Landroidx/compose/foundation/text/selection/j2;

    .line 44
    invoke-direct {p4, p0}, Landroidx/compose/foundation/text/selection/j2;-><init>(Landroidx/compose/runtime/d9;)V

    .line 47
    invoke-interface {p3, p4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 50
    :cond_2
    check-cast p4, Lkotlin/jvm/functions/Function0;

    .line 52
    invoke-interface {p1, p4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    move-result-object p0

    .line 56
    check-cast p0, Landroidx/compose/ui/g0;

    .line 58
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 61
    move-result p1

    .line 62
    if-eqz p1, :cond_3

    .line 64
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 67
    :cond_3
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->J()V

    .line 70
    return-object p0
.end method

.method private static final j(Landroidx/compose/runtime/d9;)J
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Lo0/g;",
            ">;)J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lo0/g;

    .line 7
    invoke-virtual {p0}, Lo0/g;->B()J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method private static final k(Landroidx/compose/runtime/d9;)Lo0/g;
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/selection/o2;->j(Landroidx/compose/runtime/d9;)J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static final l()Landroidx/compose/animation/core/s2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/s2<",
            "Lo0/g;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/selection/o2;->d:Landroidx/compose/animation/core/s2;

    .line 3
    return-object v0
.end method

.method public static final m()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Landroidx/compose/foundation/text/selection/o2;->c:J

    .line 3
    return-wide v0
.end method

.method public static final n()Landroidx/compose/animation/core/b4;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/b4<",
            "Lo0/g;",
            "Landroidx/compose/animation/core/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/selection/o2;->b:Landroidx/compose/animation/core/b4;

    .line 3
    return-object v0
.end method

.method private static final o(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;
    .locals 9
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1173
        key = -0x5ec259b1
        startOffset = 0xb4b
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lo0/g;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/runtime/d9<",
            "Lo0/g;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.foundation.text.selection.rememberAnimatedMagnifierPosition (SelectionMagnifier.kt:73)"

    .line 9
    const v1, -0x5ec259b1

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p2, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 19
    move-result-object p2

    .line 20
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 22
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 25
    move-result-object v1

    .line 26
    if-ne p2, v1, :cond_1

    .line 28
    invoke-static {p0}, Landroidx/compose/runtime/t8;->e(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    .line 31
    move-result-object p2

    .line 32
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 35
    :cond_1
    check-cast p2, Landroidx/compose/runtime/d9;

    .line 37
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 44
    move-result-object v1

    .line 45
    if-ne p0, v1, :cond_2

    .line 47
    new-instance v2, Landroidx/compose/animation/core/c;

    .line 49
    invoke-static {p2}, Landroidx/compose/foundation/text/selection/o2;->p(Landroidx/compose/runtime/d9;)J

    .line 52
    move-result-wide v3

    .line 53
    invoke-static {v3, v4}, Lo0/g;->d(J)Lo0/g;

    .line 56
    move-result-object v3

    .line 57
    sget-object v4, Landroidx/compose/foundation/text/selection/o2;->b:Landroidx/compose/animation/core/b4;

    .line 59
    sget-wide v5, Landroidx/compose/foundation/text/selection/o2;->c:J

    .line 61
    invoke-static {v5, v6}, Lo0/g;->d(J)Lo0/g;

    .line 64
    move-result-object v5

    .line 65
    const/4 v8, 0x0

    .line 66
    const/4 v6, 0x0

    .line 67
    const/16 v7, 0x8

    .line 69
    invoke-direct/range {v2 .. v8}, Landroidx/compose/animation/core/c;-><init>(Ljava/lang/Object;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 72
    invoke-interface {p1, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 75
    move-object p0, v2

    .line 76
    :cond_2
    check-cast p0, Landroidx/compose/animation/core/c;

    .line 78
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 80
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 83
    move-result v2

    .line 84
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 87
    move-result-object v3

    .line 88
    if-nez v2, :cond_3

    .line 90
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 93
    move-result-object v0

    .line 94
    if-ne v3, v0, :cond_4

    .line 96
    :cond_3
    new-instance v3, Landroidx/compose/foundation/text/selection/o2$a;

    .line 98
    const/4 v0, 0x0

    .line 99
    invoke-direct {v3, p2, p0, v0}, Landroidx/compose/foundation/text/selection/o2$a;-><init>(Landroidx/compose/runtime/d9;Landroidx/compose/animation/core/c;Lkotlin/coroutines/Continuation;)V

    .line 102
    invoke-interface {p1, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 105
    :cond_4
    check-cast v3, Lkotlin/jvm/functions/Function2;

    .line 107
    const/4 p2, 0x6

    .line 108
    invoke-static {v1, v3, p1, p2}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 111
    invoke-virtual {p0}, Landroidx/compose/animation/core/c;->j()Landroidx/compose/runtime/d9;

    .line 114
    move-result-object p0

    .line 115
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 118
    move-result p1

    .line 119
    if-eqz p1, :cond_5

    .line 121
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 124
    :cond_5
    return-object p0
.end method

.method private static final p(Landroidx/compose/runtime/d9;)J
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Lo0/g;",
            ">;)J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lo0/g;

    .line 7
    invoke-virtual {p0}, Lo0/g;->B()J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method
