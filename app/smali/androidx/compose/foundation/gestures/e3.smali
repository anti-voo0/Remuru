.class public final Landroidx/compose/foundation/gestures/e3;
.super Ljava/lang/Object;
.source "IndirectPointerInputDragCycleDetector.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/gestures/e3$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nIndirectPointerInputDragCycleDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IndirectPointerInputDragCycleDetector.kt\nandroidx/compose/foundation/gestures/IndirectPointerInputEventSmoother\n+ 2 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 7 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,779:1\n1516#2:780\n65#3:781\n69#3:784\n65#3:797\n69#3:800\n60#4:782\n70#4:785\n53#4,3:788\n60#4:798\n70#4:801\n23#5:783\n23#5:786\n23#5:799\n23#5:802\n30#6:787\n287#7,6:791\n*S KotlinDebug\n*F\n+ 1 IndirectPointerInputDragCycleDetector.kt\nandroidx/compose/foundation/gestures/IndirectPointerInputEventSmoother\n*L\n702#1:780\n706#1:781\n707#1:784\n729#1:797\n730#1:800\n706#1:782\n707#1:785\n733#1:788,3\n729#1:798\n730#1:801\n706#1:783\n707#1:786\n729#1:799\n730#1:802\n733#1:787\n726#1:791,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u0000 \u00072\u00020\u0001:\u0001\nB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0016\u0010\u000c\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000bR\u001c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u00040\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0011"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/e3;",
        "",
        "<init>",
        "()V",
        "Ls0/f;",
        "change",
        "Lo0/g;",
        "c",
        "(Ls0/f;)J",
        "",
        "a",
        "I",
        "eventRotatingIndex",
        "Landroidx/collection/n2;",
        "b",
        "Landroidx/collection/n2;",
        "eventRotatingArray",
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
        "SMAP\nIndirectPointerInputDragCycleDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IndirectPointerInputDragCycleDetector.kt\nandroidx/compose/foundation/gestures/IndirectPointerInputEventSmoother\n+ 2 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 7 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,779:1\n1516#2:780\n65#3:781\n69#3:784\n65#3:797\n69#3:800\n60#4:782\n70#4:785\n53#4,3:788\n60#4:798\n70#4:801\n23#5:783\n23#5:786\n23#5:799\n23#5:802\n30#6:787\n287#7,6:791\n*S KotlinDebug\n*F\n+ 1 IndirectPointerInputDragCycleDetector.kt\nandroidx/compose/foundation/gestures/IndirectPointerInputEventSmoother\n*L\n702#1:780\n706#1:781\n707#1:784\n729#1:797\n730#1:800\n706#1:782\n707#1:785\n733#1:788,3\n729#1:798\n730#1:801\n706#1:783\n707#1:786\n729#1:799\n730#1:802\n733#1:787\n726#1:791,6\n*E\n"
    }
.end annotation


# static fields
.field public static final c:Landroidx/compose/foundation/gestures/e3$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final d:I = 0x8

.field private static final e:I = 0x3


# instance fields
.field private a:I

.field private b:Landroidx/collection/n2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/n2<",
            "Ls0/f;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/e3$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/gestures/e3;->c:Landroidx/compose/foundation/gestures/e3$a;

    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/collection/n2;

    .line 6
    const/4 v1, 0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-direct {v0, v3, v1, v2}, Landroidx/collection/n2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    iput-object v0, p0, Landroidx/compose/foundation/gestures/e3;->b:Landroidx/collection/n2;

    .line 14
    return-void
.end method

.method public static synthetic a(Ls0/f;)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/gestures/e3;->e(Ls0/f;)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b(Ls0/f;)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/gestures/e3;->f(Ls0/f;)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final d(Landroidx/collection/z2;Lkotlin/jvm/functions/Function1;)F
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/collection/z2<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/Float;",
            ">;)F"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/collection/z2;->a:[Ljava/lang/Object;

    .line 3
    iget v1, p0, Landroidx/collection/z2;->b:I

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    :goto_0
    if-ge v3, v1, :cond_0

    .line 9
    aget-object v4, v0, v3

    .line 11
    invoke-interface {p1, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object v4

    .line 15
    check-cast v4, Ljava/lang/Number;

    .line 17
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 20
    move-result v4

    .line 21
    add-float/2addr v2, v4

    .line 22
    add-int/lit8 v3, v3, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget p0, p0, Landroidx/collection/z2;->b:I

    .line 27
    int-to-float p0, p0

    .line 28
    div-float/2addr v2, p0

    .line 29
    return v2
.end method

.method private static final e(Ls0/f;)F
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ls0/f;->c()J

    .line 4
    move-result-wide v0

    .line 5
    const/16 p0, 0x20

    .line 7
    shr-long/2addr v0, p0

    .line 8
    long-to-int p0, v0

    .line 9
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method private static final f(Ls0/f;)F
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Ls0/f;->c()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0xffffffffL

    .line 10
    and-long/2addr v0, v2

    .line 11
    long-to-int p0, v0

    .line 12
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 15
    move-result p0

    .line 16
    return p0
.end method


# virtual methods
.method public final c(Ls0/f;)J
    .locals 8
    .param p1    # Ls0/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Ls0/f;->c()J

    .line 4
    move-result-wide v0

    .line 5
    const/16 v2, 0x20

    .line 7
    shr-long/2addr v0, v2

    .line 8
    long-to-int v0, v0

    .line 9
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 12
    move-result v0

    .line 13
    invoke-virtual {p1}, Ls0/f;->c()J

    .line 16
    move-result-wide v3

    .line 17
    const-wide v5, 0xffffffffL

    .line 22
    and-long/2addr v3, v5

    .line 23
    long-to-int v1, v3

    .line 24
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 27
    move-result v1

    .line 28
    invoke-static {p1}, Landroidx/compose/foundation/gestures/b3;->h(Ls0/f;)Z

    .line 31
    move-result v3

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v3, :cond_0

    .line 35
    iput v4, p0, Landroidx/compose/foundation/gestures/e3;->a:I

    .line 37
    iget-object v3, p0, Landroidx/compose/foundation/gestures/e3;->b:Landroidx/collection/n2;

    .line 39
    invoke-virtual {v3}, Landroidx/collection/n2;->l0()V

    .line 42
    :cond_0
    invoke-static {p1}, Landroidx/compose/foundation/gestures/b3;->b(Ls0/f;)Z

    .line 45
    move-result v3

    .line 46
    if-nez v3, :cond_3

    .line 48
    invoke-static {p1}, Landroidx/compose/foundation/gestures/b3;->h(Ls0/f;)Z

    .line 51
    move-result v3

    .line 52
    if-nez v3, :cond_3

    .line 54
    iget-object v0, p0, Landroidx/compose/foundation/gestures/e3;->b:Landroidx/collection/n2;

    .line 56
    iget v1, v0, Landroidx/collection/z2;->b:I

    .line 58
    const/4 v3, 0x3

    .line 59
    if-ne v1, v3, :cond_1

    .line 61
    iget v1, p0, Landroidx/compose/foundation/gestures/e3;->a:I

    .line 63
    add-int/lit8 v7, v1, 0x1

    .line 65
    iput v7, p0, Landroidx/compose/foundation/gestures/e3;->a:I

    .line 67
    invoke-virtual {v0, v1, p1}, Landroidx/collection/n2;->S0(ILjava/lang/Object;)Ljava/lang/Object;

    .line 70
    goto :goto_0

    .line 71
    :cond_1
    invoke-virtual {v0, p1}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 74
    :goto_0
    iget p1, p0, Landroidx/compose/foundation/gestures/e3;->a:I

    .line 76
    if-ne p1, v3, :cond_2

    .line 78
    iput v4, p0, Landroidx/compose/foundation/gestures/e3;->a:I

    .line 80
    :cond_2
    iget-object p1, p0, Landroidx/compose/foundation/gestures/e3;->b:Landroidx/collection/n2;

    .line 82
    new-instance v0, Landroidx/compose/foundation/gestures/c3;

    .line 84
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 87
    invoke-static {p1, v0}, Landroidx/compose/foundation/gestures/e3;->d(Landroidx/collection/z2;Lkotlin/jvm/functions/Function1;)F

    .line 90
    move-result v0

    .line 91
    iget-object p1, p0, Landroidx/compose/foundation/gestures/e3;->b:Landroidx/collection/n2;

    .line 93
    new-instance v1, Landroidx/compose/foundation/gestures/d3;

    .line 95
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 98
    invoke-static {p1, v1}, Landroidx/compose/foundation/gestures/e3;->d(Landroidx/collection/z2;Lkotlin/jvm/functions/Function1;)F

    .line 101
    move-result v1

    .line 102
    :cond_3
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 105
    move-result p1

    .line 106
    int-to-long v3, p1

    .line 107
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 110
    move-result p1

    .line 111
    int-to-long v0, p1

    .line 112
    shl-long v2, v3, v2

    .line 114
    and-long/2addr v0, v5

    .line 115
    or-long/2addr v0, v2

    .line 116
    return-wide v0
.end method
