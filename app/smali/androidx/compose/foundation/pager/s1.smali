.class public final Landroidx/compose/foundation/pager/s1;
.super Ljava/lang/Object;
.source "PagerState.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPagerState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1069:1\n972#1,4:1081\n972#1,4:1089\n972#1,4:1093\n972#1,4:1097\n1047#2,6:1070\n1#3:1076\n54#4:1077\n59#4:1079\n54#4:1085\n59#4:1087\n85#5:1078\n90#5:1080\n85#5:1086\n90#5:1088\n118#6:1101\n*S KotlinDebug\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt\n*L\n1003#1:1081,4\n1049#1:1089,4\n1060#1:1093,4\n1065#1:1097,4\n95#1:1070,6\n983#1:1077\n983#1:1079\n1013#1:1085\n1013#1:1087\n983#1:1078\n983#1:1080\n1013#1:1086\n1013#1:1088\n927#1:1101\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000k\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0008\n*\u00011\u001a1\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0003\u0010\u0003\u001a\u00020\u00022\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u0004H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a/\u0010\u000b\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00002\u0008\u0008\u0003\u0010\n\u001a\u00020\u00022\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u0004\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001a\u0014\u0010\u000e\u001a\u00020\r*\u00020\u0006H\u0080@\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u001a\u0014\u0010\u0010\u001a\u00020\r*\u00020\u0006H\u0080@\u00a2\u0006\u0004\u0008\u0010\u0010\u000f\u001a\u001e\u0010\u0013\u001a\u00020\r2\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u0004H\u0082\u0008\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u001a\u001b\u0010\u0017\u001a\u00020\u0016*\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u001a\u001b\u0010\u001a\u001a\u00020\u0016*\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001aQ\u0010%\u001a\u00020\r*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00022\u000c\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u00020\u001f2\u001d\u0010$\u001a\u0019\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r0!\u00a2\u0006\u0002\u0008#H\u0082@\u00a2\u0006\u0004\u0008%\u0010&\"\u001a\u0010,\u001a\u00020\'8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008(\u0010)\u001a\u0004\u0008*\u0010+\"\u0014\u0010/\u001a\u00020\u00008\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008-\u0010.\"\u0014\u00100\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010.\"\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u00103\"\u001a\u00109\u001a\u00020\u00198\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00085\u00106\u001a\u0004\u00087\u00108\u00a8\u0006:"
    }
    d2 = {
        "",
        "initialPage",
        "",
        "initialPageOffsetFraction",
        "Lkotlin/Function0;",
        "pageCount",
        "Landroidx/compose/foundation/pager/o1;",
        "q",
        "(IFLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/pager/o1;",
        "currentPage",
        "currentPageOffsetFraction",
        "c",
        "(IFLkotlin/jvm/functions/Function0;)Landroidx/compose/foundation/pager/o1;",
        "",
        "j",
        "(Landroidx/compose/foundation/pager/o1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "k",
        "",
        "generateMsg",
        "n",
        "(Lkotlin/jvm/functions/Function0;)V",
        "Landroidx/compose/foundation/pager/l0;",
        "",
        "l",
        "(Landroidx/compose/foundation/pager/l0;I)J",
        "Landroidx/compose/foundation/pager/z0;",
        "m",
        "(Landroidx/compose/foundation/pager/z0;I)J",
        "Landroidx/compose/foundation/lazy/layout/x1;",
        "targetPage",
        "targetPageOffsetToSnappedPosition",
        "Landroidx/compose/animation/core/n;",
        "animationSpec",
        "Lkotlin/Function2;",
        "Landroidx/compose/foundation/gestures/d4;",
        "Lkotlin/ExtensionFunctionType;",
        "updateTargetPage",
        "h",
        "(Landroidx/compose/foundation/lazy/layout/x1;IFLandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/ui/unit/i;",
        "a",
        "F",
        "o",
        "()F",
        "DefaultPositionThreshold",
        "b",
        "I",
        "MaxPagesForAnimateScroll",
        "PagesToPrefetch",
        "androidx/compose/foundation/pager/s1$b",
        "d",
        "Landroidx/compose/foundation/pager/s1$b;",
        "UnitDensity",
        "e",
        "Landroidx/compose/foundation/pager/z0;",
        "p",
        "()Landroidx/compose/foundation/pager/z0;",
        "EmptyLayoutInfo",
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
        "SMAP\nPagerState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1069:1\n972#1,4:1081\n972#1,4:1089\n972#1,4:1093\n972#1,4:1097\n1047#2,6:1070\n1#3:1076\n54#4:1077\n59#4:1079\n54#4:1085\n59#4:1087\n85#5:1078\n90#5:1080\n85#5:1086\n90#5:1088\n118#6:1101\n*S KotlinDebug\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt\n*L\n1003#1:1081,4\n1049#1:1089,4\n1060#1:1093,4\n1065#1:1097,4\n95#1:1070,6\n983#1:1077\n983#1:1079\n1013#1:1085\n1013#1:1087\n983#1:1078\n983#1:1080\n1013#1:1086\n1013#1:1088\n927#1:1101\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F

.field private static final b:I = 0x3

.field public static final c:I = 0x1

.field private static final d:Landroidx/compose/foundation/pager/s1$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:Landroidx/compose/foundation/pager/z0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 27

    .prologue
    .line 1
    const/16 v0, 0x38

    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Landroidx/compose/foundation/pager/s1;->a:F

    .line 6
    new-instance v22, Landroidx/compose/foundation/pager/s1$b;

    .line 8
    invoke-direct/range {v22 .. v22}, Landroidx/compose/foundation/pager/s1$b;-><init>()V

    .line 11
    sput-object v22, Landroidx/compose/foundation/pager/s1;->d:Landroidx/compose/foundation/pager/s1$b;

    .line 13
    sget-object v2, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 15
    sget-object v6, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 17
    sget-object v16, Landroidx/compose/foundation/gestures/snapping/o$c;->a:Landroidx/compose/foundation/gestures/snapping/o$c;

    .line 19
    new-instance v17, Landroidx/compose/foundation/pager/s1$a;

    .line 21
    invoke-direct/range {v17 .. v17}, Landroidx/compose/foundation/pager/s1$a;-><init>()V

    .line 24
    sget-object v0, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 26
    invoke-static {v0}, Lkotlinx/coroutines/s0;->a(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/r0;

    .line 29
    move-result-object v21

    .line 30
    const/16 v11, 0xf

    .line 32
    const/4 v12, 0x0

    .line 33
    const/4 v7, 0x0

    .line 34
    const/4 v8, 0x0

    .line 35
    const/4 v9, 0x0

    .line 36
    const/4 v10, 0x0

    .line 37
    invoke-static/range {v7 .. v12}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    .line 40
    move-result-wide v23

    .line 41
    new-instance v1, Landroidx/compose/foundation/pager/z0;

    .line 43
    const/high16 v25, 0x60000

    .line 45
    const/16 v26, 0x0

    .line 47
    const/4 v3, 0x0

    .line 48
    const/4 v4, 0x0

    .line 49
    const/4 v5, 0x0

    .line 50
    const/4 v11, 0x0

    .line 51
    const/4 v13, 0x0

    .line 52
    const/4 v14, 0x0

    .line 53
    const/4 v15, 0x0

    .line 54
    const/16 v18, 0x0

    .line 56
    const/16 v19, 0x0

    .line 58
    const/16 v20, 0x0

    .line 60
    invoke-direct/range {v1 .. v26}, Landroidx/compose/foundation/pager/z0;-><init>(Ljava/util/List;IIILandroidx/compose/foundation/gestures/u3;IIZILandroidx/compose/foundation/pager/n;Landroidx/compose/foundation/pager/n;FIZLandroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/ui/layout/g1;ZLjava/util/List;Ljava/util/List;Lkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;JILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 63
    sput-object v1, Landroidx/compose/foundation/pager/s1;->e:Landroidx/compose/foundation/pager/z0;

    .line 65
    return-void
.end method

.method public static a(IFLkotlin/jvm/functions/Function0;)Landroidx/compose/foundation/pager/e;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/pager/e;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/compose/foundation/pager/e;-><init>(IFLkotlin/jvm/functions/Function0;)V

    .line 6
    return-object v0
.end method

.method public static synthetic b(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/lazy/layout/x1;FF)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/pager/s1;->i(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/lazy/layout/x1;FF)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final c(IFLkotlin/jvm/functions/Function0;)Landroidx/compose/foundation/pager/o1;
    .locals 1
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = -0.5
            to = 0.5
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IF",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroidx/compose/foundation/pager/o1;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/pager/e;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/compose/foundation/pager/e;-><init>(IFLkotlin/jvm/functions/Function0;)V

    .line 6
    return-object v0
.end method

.method public static d(IFLkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/foundation/pager/o1;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const/4 p0, 0x0

    .line 6
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 8
    if-eqz p3, :cond_1

    .line 10
    const/4 p1, 0x0

    .line 11
    :cond_1
    new-instance p3, Landroidx/compose/foundation/pager/e;

    .line 13
    invoke-direct {p3, p0, p1, p2}, Landroidx/compose/foundation/pager/e;-><init>(IFLkotlin/jvm/functions/Function0;)V

    .line 16
    return-object p3
.end method

.method public static final synthetic e(Landroidx/compose/foundation/lazy/layout/x1;IFLandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/pager/s1;->h(Landroidx/compose/foundation/lazy/layout/x1;IFLandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic f(Landroidx/compose/foundation/pager/z0;I)J
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/pager/s1;->m(Landroidx/compose/foundation/pager/z0;I)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static final synthetic g()Landroidx/compose/foundation/pager/s1$b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/pager/s1;->d:Landroidx/compose/foundation/pager/s1$b;

    .line 3
    return-object v0
.end method

.method private static final h(Landroidx/compose/foundation/lazy/layout/x1;IFLandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/lazy/layout/x1;",
            "IF",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/foundation/gestures/d4;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/Integer;

    .line 3
    invoke-direct {v0, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 6
    invoke-interface {p4, p0, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/layout/x1;->c()I

    .line 12
    move-result p4

    .line 13
    const/4 v0, 0x1

    .line 14
    const/4 v1, 0x0

    .line 15
    if-le p1, p4, :cond_0

    .line 17
    move p4, v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move p4, v1

    .line 20
    :goto_0
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/layout/x1;->d()I

    .line 23
    move-result v2

    .line 24
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/layout/x1;->c()I

    .line 27
    move-result v3

    .line 28
    sub-int/2addr v2, v3

    .line 29
    add-int/2addr v2, v0

    .line 30
    if-eqz p4, :cond_1

    .line 32
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/layout/x1;->d()I

    .line 35
    move-result v0

    .line 36
    if-gt p1, v0, :cond_2

    .line 38
    :cond_1
    if-nez p4, :cond_6

    .line 40
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/layout/x1;->c()I

    .line 43
    move-result v0

    .line 44
    if-ge p1, v0, :cond_6

    .line 46
    :cond_2
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/layout/x1;->c()I

    .line 49
    move-result v0

    .line 50
    sub-int v0, p1, v0

    .line 52
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 55
    move-result v0

    .line 56
    const/4 v3, 0x3

    .line 57
    if-lt v0, v3, :cond_6

    .line 59
    if-eqz p4, :cond_3

    .line 61
    sub-int p4, p1, v2

    .line 63
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/layout/x1;->c()I

    .line 66
    move-result v0

    .line 67
    if-ge p4, v0, :cond_5

    .line 69
    move p4, v0

    .line 70
    goto :goto_1

    .line 71
    :cond_3
    add-int/2addr v2, p1

    .line 72
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/layout/x1;->c()I

    .line 75
    move-result p4

    .line 76
    if-le v2, p4, :cond_4

    .line 78
    goto :goto_1

    .line 79
    :cond_4
    move p4, v2

    .line 80
    :cond_5
    :goto_1
    invoke-interface {p0, p4, v1}, Landroidx/compose/foundation/lazy/layout/x1;->e(II)V

    .line 83
    :cond_6
    const/4 p4, 0x2

    .line 84
    const/4 v0, 0x0

    .line 85
    invoke-static {p0, p1, v1, p4, v0}, Landroidx/compose/foundation/lazy/layout/x1;->b(Landroidx/compose/foundation/lazy/layout/x1;IIILjava/lang/Object;)I

    .line 88
    move-result p1

    .line 89
    int-to-float p1, p1

    .line 90
    add-float v1, p1, p2

    .line 92
    new-instance p1, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 94
    invoke-direct {p1}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 97
    new-instance v4, Landroidx/compose/foundation/pager/r1;

    .line 99
    invoke-direct {v4, p1, p0}, Landroidx/compose/foundation/pager/r1;-><init>(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/lazy/layout/x1;)V

    .line 102
    const/4 v6, 0x4

    .line 103
    const/4 v7, 0x0

    .line 104
    const/4 v0, 0x0

    .line 105
    const/4 v2, 0x0

    .line 106
    move-object v3, p3

    .line 107
    move-object v5, p5

    .line 108
    invoke-static/range {v0 .. v7}, Landroidx/compose/animation/core/h3;->o(FFFLandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 111
    move-result-object p0

    .line 112
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 114
    if-ne p0, p1, :cond_7

    .line 116
    return-object p0

    .line 117
    :cond_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 119
    return-object p0
.end method

.method private static final i(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/lazy/layout/x1;FF)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    iget p3, p0, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 3
    sub-float/2addr p2, p3

    .line 4
    invoke-interface {p1, p2}, Landroidx/compose/foundation/gestures/d4;->f(F)F

    .line 7
    move-result p1

    .line 8
    iget p2, p0, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 10
    add-float/2addr p2, p1

    .line 11
    iput p2, p0, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    return-object p0
.end method

.method public static final j(Landroidx/compose/foundation/pager/o1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .param p0    # Landroidx/compose/foundation/pager/o1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/pager/o1;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->L()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, 0x1

    .line 7
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->d0()I

    .line 10
    move-result v1

    .line 11
    if-ge v0, v1, :cond_1

    .line 13
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->L()I

    .line 16
    move-result v0

    .line 17
    add-int/lit8 v2, v0, 0x1

    .line 19
    const/4 v6, 0x6

    .line 20
    const/4 v7, 0x0

    .line 21
    const/4 v3, 0x0

    .line 22
    const/4 v4, 0x0

    .line 23
    move-object v1, p0

    .line 24
    move-object v5, p1

    .line 25
    invoke-static/range {v1 .. v7}, Landroidx/compose/foundation/pager/o1;->y(Landroidx/compose/foundation/pager/o1;IFLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 28
    move-result-object p0

    .line 29
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 31
    if-ne p0, p1, :cond_0

    .line 33
    return-object p0

    .line 34
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    return-object p0

    .line 37
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    return-object p0
.end method

.method public static final k(Landroidx/compose/foundation/pager/o1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .param p0    # Landroidx/compose/foundation/pager/o1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/pager/o1;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->L()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 7
    if-ltz v0, :cond_1

    .line 9
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->L()I

    .line 12
    move-result v0

    .line 13
    add-int/lit8 v2, v0, -0x1

    .line 15
    const/4 v6, 0x6

    .line 16
    const/4 v7, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    move-object v1, p0

    .line 20
    move-object v5, p1

    .line 21
    invoke-static/range {v1 .. v7}, Landroidx/compose/foundation/pager/o1;->y(Landroidx/compose/foundation/pager/o1;IFLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 24
    move-result-object p0

    .line 25
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 27
    if-ne p0, p1, :cond_0

    .line 29
    return-object p0

    .line 30
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    return-object p0

    .line 33
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    return-object p0
.end method

.method public static final l(Landroidx/compose/foundation/pager/l0;I)J
    .locals 11
    .param p0    # Landroidx/compose/foundation/pager/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/foundation/pager/l0;->Y()I

    .line 4
    move-result v0

    .line 5
    invoke-interface {p0}, Landroidx/compose/foundation/pager/l0;->U()I

    .line 8
    move-result v1

    .line 9
    add-int/2addr v1, v0

    .line 10
    int-to-long v2, p1

    .line 11
    int-to-long v0, v1

    .line 12
    mul-long/2addr v2, v0

    .line 13
    invoke-interface {p0}, Landroidx/compose/foundation/pager/l0;->g()I

    .line 16
    move-result v0

    .line 17
    int-to-long v0, v0

    .line 18
    add-long/2addr v2, v0

    .line 19
    invoke-interface {p0}, Landroidx/compose/foundation/pager/l0;->c()I

    .line 22
    move-result v0

    .line 23
    int-to-long v0, v0

    .line 24
    add-long/2addr v2, v0

    .line 25
    invoke-interface {p0}, Landroidx/compose/foundation/pager/l0;->Y()I

    .line 28
    move-result v0

    .line 29
    int-to-long v0, v0

    .line 30
    sub-long/2addr v2, v0

    .line 31
    invoke-interface {p0}, Landroidx/compose/foundation/pager/l0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 34
    move-result-object v0

    .line 35
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 37
    if-ne v0, v1, :cond_0

    .line 39
    invoke-interface {p0}, Landroidx/compose/foundation/pager/l0;->b()J

    .line 42
    move-result-wide v0

    .line 43
    const/16 v4, 0x20

    .line 45
    shr-long/2addr v0, v4

    .line 46
    :goto_0
    long-to-int v0, v0

    .line 47
    move v5, v0

    .line 48
    goto :goto_1

    .line 49
    :cond_0
    invoke-interface {p0}, Landroidx/compose/foundation/pager/l0;->b()J

    .line 52
    move-result-wide v0

    .line 53
    const-wide v4, 0xffffffffL

    .line 58
    and-long/2addr v0, v4

    .line 59
    goto :goto_0

    .line 60
    :goto_1
    invoke-interface {p0}, Landroidx/compose/foundation/pager/l0;->V()Landroidx/compose/foundation/gestures/snapping/o;

    .line 63
    move-result-object v4

    .line 64
    invoke-interface {p0}, Landroidx/compose/foundation/pager/l0;->U()I

    .line 67
    move-result v6

    .line 68
    add-int/lit8 v9, p1, -0x1

    .line 70
    invoke-interface {p0}, Landroidx/compose/foundation/pager/l0;->g()I

    .line 73
    move-result v7

    .line 74
    invoke-interface {p0}, Landroidx/compose/foundation/pager/l0;->c()I

    .line 77
    move-result v8

    .line 78
    move v10, p1

    .line 79
    invoke-interface/range {v4 .. v10}, Landroidx/compose/foundation/gestures/snapping/o;->a(IIIIII)I

    .line 82
    move-result p0

    .line 83
    const/4 p1, 0x0

    .line 84
    invoke-static {p0, p1, v5}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 87
    move-result p0

    .line 88
    sub-int/2addr v5, p0

    .line 89
    int-to-long p0, v5

    .line 90
    sub-long/2addr v2, p0

    .line 91
    const-wide/16 p0, 0x0

    .line 93
    cmp-long v0, v2, p0

    .line 95
    if-gez v0, :cond_1

    .line 97
    return-wide p0

    .line 98
    :cond_1
    return-wide v2
.end method

.method private static final m(Landroidx/compose/foundation/pager/z0;I)J
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/z0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/z0;->b()J

    .line 12
    move-result-wide v0

    .line 13
    const/16 v2, 0x20

    .line 15
    shr-long/2addr v0, v2

    .line 16
    :goto_0
    long-to-int v0, v0

    .line 17
    move v2, v0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/z0;->b()J

    .line 22
    move-result-wide v0

    .line 23
    const-wide v2, 0xffffffffL

    .line 28
    and-long/2addr v0, v2

    .line 29
    goto :goto_0

    .line 30
    :goto_1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/z0;->V()Landroidx/compose/foundation/gestures/snapping/o;

    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/z0;->U()I

    .line 37
    move-result v3

    .line 38
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/z0;->g()I

    .line 41
    move-result v4

    .line 42
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/z0;->c()I

    .line 45
    move-result v5

    .line 46
    const/4 v6, 0x0

    .line 47
    move v7, p1

    .line 48
    invoke-interface/range {v1 .. v7}, Landroidx/compose/foundation/gestures/snapping/o;->a(IIIIII)I

    .line 51
    move-result p0

    .line 52
    const/4 p1, 0x0

    .line 53
    invoke-static {p0, p1, v2}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 56
    move-result p0

    .line 57
    int-to-long p0, p0

    .line 58
    return-wide p0
.end method

.method private static final n(Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final o()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/pager/s1;->a:F

    .line 3
    return v0
.end method

.method public static final p()Landroidx/compose/foundation/pager/z0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/pager/s1;->e:Landroidx/compose/foundation/pager/z0;

    .line 3
    return-object v0
.end method

.method public static final q(IFLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/pager/o1;
    .locals 6
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = -0.5
            to = 0.5
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x11a2
        key = -0x482adcfd
        startOffset = 0x1029
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IF",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Integer;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)",
            "Landroidx/compose/foundation/pager/o1;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p5, 0x1

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    move p0, v1

    .line 7
    :cond_0
    and-int/lit8 p5, p5, 0x2

    .line 9
    if-eqz p5, :cond_1

    .line 11
    const/4 p1, 0x0

    .line 12
    :cond_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 15
    move-result p5

    .line 16
    if-eqz p5, :cond_2

    .line 18
    const-string p5, "androidx.compose.foundation.pager.rememberPagerState (PagerState.kt:93)"

    .line 20
    const v0, -0x482adcfd

    .line 23
    const/4 v2, -0x1

    .line 24
    invoke-static {v0, p4, v2, p5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 27
    :cond_2
    new-array p5, v1, [Ljava/lang/Object;

    .line 29
    sget-object v0, Landroidx/compose/foundation/pager/e;->R:Landroidx/compose/foundation/pager/e$a;

    .line 31
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    invoke-static {}, Landroidx/compose/foundation/pager/e;->g1()Landroidx/compose/runtime/saveable/d0;

    .line 37
    move-result-object v0

    .line 38
    and-int/lit8 v2, p4, 0xe

    .line 40
    xor-int/lit8 v2, v2, 0x6

    .line 42
    const/4 v3, 0x1

    .line 43
    const/4 v4, 0x4

    .line 44
    if-le v2, v4, :cond_3

    .line 46
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 49
    move-result v2

    .line 50
    if-nez v2, :cond_4

    .line 52
    :cond_3
    and-int/lit8 v2, p4, 0x6

    .line 54
    if-ne v2, v4, :cond_5

    .line 56
    :cond_4
    move v2, v3

    .line 57
    goto :goto_0

    .line 58
    :cond_5
    move v2, v1

    .line 59
    :goto_0
    and-int/lit8 v4, p4, 0x70

    .line 61
    xor-int/lit8 v4, v4, 0x30

    .line 63
    const/16 v5, 0x20

    .line 65
    if-le v4, v5, :cond_6

    .line 67
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 70
    move-result v4

    .line 71
    if-nez v4, :cond_7

    .line 73
    :cond_6
    and-int/lit8 v4, p4, 0x30

    .line 75
    if-ne v4, v5, :cond_8

    .line 77
    :cond_7
    move v4, v3

    .line 78
    goto :goto_1

    .line 79
    :cond_8
    move v4, v1

    .line 80
    :goto_1
    or-int/2addr v2, v4

    .line 81
    and-int/lit16 v4, p4, 0x380

    .line 83
    xor-int/lit16 v4, v4, 0x180

    .line 85
    const/16 v5, 0x100

    .line 87
    if-le v4, v5, :cond_9

    .line 89
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 92
    move-result v4

    .line 93
    if-nez v4, :cond_b

    .line 95
    :cond_9
    and-int/lit16 p4, p4, 0x180

    .line 97
    if-ne p4, v5, :cond_a

    .line 99
    goto :goto_2

    .line 100
    :cond_a
    move v3, v1

    .line 101
    :cond_b
    :goto_2
    or-int p4, v2, v3

    .line 103
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 106
    move-result-object v2

    .line 107
    if-nez p4, :cond_c

    .line 109
    sget-object p4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 111
    invoke-virtual {p4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 114
    move-result-object p4

    .line 115
    if-ne v2, p4, :cond_d

    .line 117
    :cond_c
    new-instance v2, Landroidx/compose/foundation/pager/q1;

    .line 119
    invoke-direct {v2, p0, p1, p2}, Landroidx/compose/foundation/pager/q1;-><init>(IFLkotlin/jvm/functions/Function0;)V

    .line 122
    invoke-interface {p3, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 125
    :cond_d
    check-cast v2, Lkotlin/jvm/functions/Function0;

    .line 127
    invoke-static {p5, v0, v2, p3, v1}, Landroidx/compose/runtime/saveable/j;->l([Ljava/lang/Object;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;

    .line 130
    move-result-object p0

    .line 131
    check-cast p0, Landroidx/compose/foundation/pager/e;

    .line 133
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/e;->h1()Landroidx/compose/runtime/e5;

    .line 136
    move-result-object p1

    .line 137
    invoke-interface {p1, p2}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 140
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 143
    move-result p1

    .line 144
    if-eqz p1, :cond_e

    .line 146
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 149
    :cond_e
    return-object p0
.end method

.method private static final r(IFLkotlin/jvm/functions/Function0;)Landroidx/compose/foundation/pager/e;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/pager/e;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/compose/foundation/pager/e;-><init>(IFLkotlin/jvm/functions/Function0;)V

    .line 6
    return-object v0
.end method
