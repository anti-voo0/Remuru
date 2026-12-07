.class public final Landroidx/compose/foundation/gestures/b3;
.super Ljava/lang/Object;
.source "IndirectPointerInputDragCycleDetector.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nIndirectPointerInputDragCycleDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IndirectPointerInputDragCycleDetector.kt\nandroidx/compose/foundation/gestures/IndirectPointerInputDragCycleDetectorKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,779:1\n65#2:780\n69#2:783\n65#2:794\n69#2:797\n65#2:808\n69#2:811\n60#3:781\n70#3:784\n53#3,3:787\n53#3,3:791\n60#3:795\n70#3:798\n53#3,3:801\n53#3,3:805\n60#3:809\n70#3:812\n53#3,3:815\n53#3,3:819\n23#4:782\n23#4:785\n23#4:796\n23#4:799\n23#4:810\n23#4:813\n30#5:786\n30#5:790\n30#5:800\n30#5:804\n30#5:814\n30#5:818\n*S KotlinDebug\n*F\n+ 1 IndirectPointerInputDragCycleDetector.kt\nandroidx/compose/foundation/gestures/IndirectPointerInputDragCycleDetectorKt\n*L\n630#1:780\n631#1:783\n649#1:794\n650#1:797\n668#1:808\n669#1:811\n630#1:781\n631#1:784\n636#1:787,3\n638#1:791,3\n649#1:795\n650#1:798\n655#1:801,3\n657#1:805,3\n668#1:809\n669#1:812\n674#1:815,3\n676#1:819,3\n630#1:782\n631#1:785\n649#1:796\n650#1:799\n668#1:810\n669#1:813\n636#1:786\n638#1:790\n655#1:800\n657#1:804\n674#1:814\n676#1:818\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0006\u001a\'\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a\'\u0010\u0008\u001a\u00020\u0005*\u00020\u00002\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a\u0013\u0010\u000c\u001a\u00020\t*\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\u000b\u001a\u0013\u0010\r\u001a\u00020\t*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000b\u001a1\u0010\u000f\u001a\u00020\u0005*\u00020\u00002\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0008\u0008\u0002\u0010\u000e\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001a\'\u0010\u0011\u001a\u00020\u0005*\u00020\u00002\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0007\u001a\'\u0010\u0012\u001a\u00020\u0005*\u00020\u00052\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u001a\'\u0010\u0014\u001a\u00020\u0005*\u00020\u00002\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0007\u001a?\u0010\u001b\u001a\u00020\u001a*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00002\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\"\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001f\"\u0014\u0010\"\u001a\u00020\u001d8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008!\u0010\u001f\u00a8\u0006#"
    }
    d2 = {
        "Ls0/f;",
        "Landroidx/compose/foundation/gestures/u3;",
        "orientation",
        "Ls0/d;",
        "primaryDirectionalMotionAxis",
        "Lo0/g;",
        "j",
        "(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;)J",
        "k",
        "",
        "i",
        "(Ls0/f;)Z",
        "g",
        "h",
        "ignoreConsumed",
        "l",
        "(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;Z)J",
        "n",
        "o",
        "(JLandroidx/compose/foundation/gestures/u3;Ls0/d;)J",
        "p",
        "Lt0/h;",
        "event",
        "Landroidx/compose/foundation/gestures/e3;",
        "smoother",
        "nodeOffset",
        "",
        "f",
        "(Lt0/h;Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;Landroidx/compose/foundation/gestures/e3;J)V",
        "",
        "a",
        "I",
        "SmoothingFactor",
        "b",
        "PixelSensibility",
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
        "SMAP\nIndirectPointerInputDragCycleDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IndirectPointerInputDragCycleDetector.kt\nandroidx/compose/foundation/gestures/IndirectPointerInputDragCycleDetectorKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,779:1\n65#2:780\n69#2:783\n65#2:794\n69#2:797\n65#2:808\n69#2:811\n60#3:781\n70#3:784\n53#3,3:787\n53#3,3:791\n60#3:795\n70#3:798\n53#3,3:801\n53#3,3:805\n60#3:809\n70#3:812\n53#3,3:815\n53#3,3:819\n23#4:782\n23#4:785\n23#4:796\n23#4:799\n23#4:810\n23#4:813\n30#5:786\n30#5:790\n30#5:800\n30#5:804\n30#5:814\n30#5:818\n*S KotlinDebug\n*F\n+ 1 IndirectPointerInputDragCycleDetector.kt\nandroidx/compose/foundation/gestures/IndirectPointerInputDragCycleDetectorKt\n*L\n630#1:780\n631#1:783\n649#1:794\n650#1:797\n668#1:808\n669#1:811\n630#1:781\n631#1:784\n636#1:787,3\n638#1:791,3\n649#1:795\n650#1:798\n655#1:801,3\n657#1:805,3\n668#1:809\n669#1:812\n674#1:815,3\n676#1:819,3\n630#1:782\n631#1:785\n649#1:796\n650#1:799\n668#1:810\n669#1:813\n636#1:786\n638#1:790\n655#1:800\n657#1:804\n674#1:814\n676#1:818\n*E\n"
    }
.end annotation


# static fields
.field private static final a:I = 0x3

.field private static final b:I = 0x2


# direct methods
.method public static final synthetic a(Lt0/h;Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;Landroidx/compose/foundation/gestures/e3;J)V
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/foundation/gestures/b3;->f(Lt0/h;Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;Landroidx/compose/foundation/gestures/e3;J)V

    .line 4
    return-void
.end method

.method public static final synthetic b(Ls0/f;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/gestures/b3;->i(Ls0/f;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final c(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;)J
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, p2, v0}, Landroidx/compose/foundation/gestures/b3;->l(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;Z)J

    .line 5
    move-result-wide p0

    .line 6
    return-wide p0
.end method

.method public static final d(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;)J
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, p1, p2, v0}, Landroidx/compose/foundation/gestures/b3;->l(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;Z)J

    .line 5
    move-result-wide p0

    .line 6
    return-wide p0
.end method

.method public static final synthetic e(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;)J
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/gestures/b3;->n(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method private static final f(Lt0/h;Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;Landroidx/compose/foundation/gestures/e3;J)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p4, p1}, Landroidx/compose/foundation/gestures/e3;->c(Ls0/f;)J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1, p2, p3}, Landroidx/compose/foundation/gestures/b3;->o(JLandroidx/compose/foundation/gestures/u3;Ls0/d;)J

    .line 8
    move-result-wide p2

    .line 9
    invoke-virtual {p1}, Ls0/f;->i()J

    .line 12
    move-result-wide v0

    .line 13
    invoke-static {p2, p3, p5, p6}, Lo0/g;->w(JJ)J

    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, v0, v1, p1, p2}, Lt0/h;->a(JJ)V

    .line 20
    return-void
.end method

.method private static final g(Ls0/f;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ls0/f;->j()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Ls0/f;->g()Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    invoke-virtual {p0}, Ls0/f;->d()Z

    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 19
    const/4 p0, 0x1

    .line 20
    return p0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return p0
.end method

.method public static final h(Ls0/f;)Z
    .locals 1
    .param p0    # Ls0/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Ls0/f;->g()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Ls0/f;->d()Z

    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method private static final i(Ls0/f;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ls0/f;->g()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Ls0/f;->d()Z

    .line 10
    move-result p0

    .line 11
    if-nez p0, :cond_0

    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method private static final j(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;)J
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, p2, v0}, Landroidx/compose/foundation/gestures/b3;->l(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;Z)J

    .line 5
    move-result-wide p0

    .line 6
    return-wide p0
.end method

.method private static final k(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;)J
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, p1, p2, v0}, Landroidx/compose/foundation/gestures/b3;->l(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;Z)J

    .line 5
    move-result-wide p0

    .line 6
    return-wide p0
.end method

.method private static final l(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;Z)J
    .locals 2

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/gestures/b3;->p(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;)J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/gestures/b3;->n(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;)J

    .line 8
    move-result-wide p1

    .line 9
    invoke-static {p1, p2, v0, v1}, Lo0/g;->v(JJ)J

    .line 12
    move-result-wide p1

    .line 13
    if-nez p3, :cond_0

    .line 15
    invoke-virtual {p0}, Ls0/f;->j()Z

    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 21
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 23
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Lo0/g;->c()J

    .line 29
    move-result-wide p0

    .line 30
    return-wide p0

    .line 31
    :cond_0
    return-wide p1
.end method

.method static synthetic m(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;ZILjava/lang/Object;)J
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/b3;->l(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;Z)J

    .line 9
    move-result-wide p0

    .line 10
    return-wide p0
.end method

.method private static final n(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;)J
    .locals 6

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    invoke-virtual {p0}, Ls0/f;->c()J

    .line 6
    move-result-wide p0

    .line 7
    return-wide p0

    .line 8
    :cond_0
    sget-object v0, Ls0/d;->b:Ls0/d$a;

    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    invoke-static {}, Ls0/d;->b()I

    .line 16
    move-result v1

    .line 17
    const-wide v2, 0xffffffffL

    .line 22
    const/16 v4, 0x20

    .line 24
    if-nez p2, :cond_1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-virtual {p2}, Ls0/d;->j()I

    .line 30
    move-result v5

    .line 31
    if-ne v5, v1, :cond_2

    .line 33
    invoke-virtual {p0}, Ls0/f;->c()J

    .line 36
    move-result-wide v0

    .line 37
    shr-long/2addr v0, v4

    .line 38
    long-to-int p0, v0

    .line 39
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 42
    move-result p0

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    invoke-static {}, Ls0/d;->c()I

    .line 50
    move-result v0

    .line 51
    if-nez p2, :cond_3

    .line 53
    goto :goto_3

    .line 54
    :cond_3
    invoke-virtual {p2}, Ls0/d;->j()I

    .line 57
    move-result p2

    .line 58
    if-ne p2, v0, :cond_5

    .line 60
    invoke-virtual {p0}, Ls0/f;->c()J

    .line 63
    move-result-wide v0

    .line 64
    and-long/2addr v0, v2

    .line 65
    long-to-int p0, v0

    .line 66
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 69
    move-result p0

    .line 70
    :goto_1
    sget-object p2, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 72
    const/4 v0, 0x0

    .line 73
    if-ne p1, p2, :cond_4

    .line 75
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 78
    move-result p0

    .line 79
    int-to-long p0, p0

    .line 80
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 83
    move-result p2

    .line 84
    int-to-long v0, p2

    .line 85
    shl-long/2addr p0, v4

    .line 86
    :goto_2
    and-long/2addr v0, v2

    .line 87
    or-long/2addr p0, v0

    .line 88
    return-wide p0

    .line 89
    :cond_4
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 92
    move-result p1

    .line 93
    int-to-long p1, p1

    .line 94
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 97
    move-result p0

    .line 98
    int-to-long v0, p0

    .line 99
    shl-long p0, p1, v4

    .line 101
    goto :goto_2

    .line 102
    :cond_5
    :goto_3
    invoke-virtual {p0}, Ls0/f;->c()J

    .line 105
    move-result-wide p0

    .line 106
    return-wide p0
.end method

.method private static final o(JLandroidx/compose/foundation/gestures/u3;Ls0/d;)J
    .locals 6

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    return-wide p0

    .line 4
    :cond_0
    sget-object v0, Ls0/d;->b:Ls0/d$a;

    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-static {}, Ls0/d;->b()I

    .line 12
    move-result v1

    .line 13
    const-wide v2, 0xffffffffL

    .line 18
    const/16 v4, 0x20

    .line 20
    if-nez p3, :cond_1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    invoke-virtual {p3}, Ls0/d;->j()I

    .line 26
    move-result v5

    .line 27
    if-ne v5, v1, :cond_2

    .line 29
    shr-long/2addr p0, v4

    .line 30
    long-to-int p0, p0

    .line 31
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 34
    move-result p0

    .line 35
    goto :goto_1

    .line 36
    :cond_2
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    invoke-static {}, Ls0/d;->c()I

    .line 42
    move-result v0

    .line 43
    if-nez p3, :cond_3

    .line 45
    return-wide p0

    .line 46
    :cond_3
    invoke-virtual {p3}, Ls0/d;->j()I

    .line 49
    move-result p3

    .line 50
    if-ne p3, v0, :cond_5

    .line 52
    and-long/2addr p0, v2

    .line 53
    long-to-int p0, p0

    .line 54
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 57
    move-result p0

    .line 58
    :goto_1
    sget-object p1, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 60
    const/4 p3, 0x0

    .line 61
    if-ne p2, p1, :cond_4

    .line 63
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 66
    move-result p0

    .line 67
    int-to-long p0, p0

    .line 68
    invoke-static {p3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 71
    move-result p2

    .line 72
    int-to-long p2, p2

    .line 73
    shl-long/2addr p0, v4

    .line 74
    and-long/2addr p2, v2

    .line 75
    :goto_2
    or-long/2addr p0, p2

    .line 76
    return-wide p0

    .line 77
    :cond_4
    invoke-static {p3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 80
    move-result p1

    .line 81
    int-to-long p1, p1

    .line 82
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 85
    move-result p0

    .line 86
    int-to-long v0, p0

    .line 87
    shl-long p0, p1, v4

    .line 89
    and-long p2, v0, v2

    .line 91
    goto :goto_2

    .line 92
    :cond_5
    return-wide p0
.end method

.method private static final p(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;)J
    .locals 6

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    invoke-virtual {p0}, Ls0/f;->f()J

    .line 6
    move-result-wide p0

    .line 7
    return-wide p0

    .line 8
    :cond_0
    sget-object v0, Ls0/d;->b:Ls0/d$a;

    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    invoke-static {}, Ls0/d;->b()I

    .line 16
    move-result v1

    .line 17
    const-wide v2, 0xffffffffL

    .line 22
    const/16 v4, 0x20

    .line 24
    if-nez p2, :cond_1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-virtual {p2}, Ls0/d;->j()I

    .line 30
    move-result v5

    .line 31
    if-ne v5, v1, :cond_2

    .line 33
    invoke-virtual {p0}, Ls0/f;->f()J

    .line 36
    move-result-wide v0

    .line 37
    shr-long/2addr v0, v4

    .line 38
    long-to-int p0, v0

    .line 39
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 42
    move-result p0

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    invoke-static {}, Ls0/d;->c()I

    .line 50
    move-result v0

    .line 51
    if-nez p2, :cond_3

    .line 53
    goto :goto_3

    .line 54
    :cond_3
    invoke-virtual {p2}, Ls0/d;->j()I

    .line 57
    move-result p2

    .line 58
    if-ne p2, v0, :cond_5

    .line 60
    invoke-virtual {p0}, Ls0/f;->f()J

    .line 63
    move-result-wide v0

    .line 64
    and-long/2addr v0, v2

    .line 65
    long-to-int p0, v0

    .line 66
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 69
    move-result p0

    .line 70
    :goto_1
    sget-object p2, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 72
    const/4 v0, 0x0

    .line 73
    if-ne p1, p2, :cond_4

    .line 75
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 78
    move-result p0

    .line 79
    int-to-long p0, p0

    .line 80
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 83
    move-result p2

    .line 84
    int-to-long v0, p2

    .line 85
    shl-long/2addr p0, v4

    .line 86
    :goto_2
    and-long/2addr v0, v2

    .line 87
    or-long/2addr p0, v0

    .line 88
    return-wide p0

    .line 89
    :cond_4
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 92
    move-result p1

    .line 93
    int-to-long p1, p1

    .line 94
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 97
    move-result p0

    .line 98
    int-to-long v0, p0

    .line 99
    shl-long p0, p1, v4

    .line 101
    goto :goto_2

    .line 102
    :cond_5
    :goto_3
    invoke-virtual {p0}, Ls0/f;->f()J

    .line 105
    move-result-wide p0

    .line 106
    return-wide p0
.end method
