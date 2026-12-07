.class public final Lu/f;
.super Ljava/lang/Object;
.source "BorderLogic.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBorderLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BorderLogic.kt\nandroidx/compose/foundation/border/BorderLogic\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 6 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 10 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 11 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 12 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n*L\n1#1,337:1\n123#1:390\n123#1:398\n123#1:440\n123#1:441\n65#2:338\n69#2:341\n60#3:339\n70#3:342\n80#3:357\n60#3:363\n70#3:366\n53#3,3:400\n53#3,3:404\n60#3:408\n53#3,3:421\n53#3,3:425\n53#3,3:433\n53#3,3:437\n53#3,3:443\n53#3,3:453\n23#4:340\n23#4:364\n23#4:409\n120#5,7:343\n120#5,3:359\n167#5,6:367\n249#5,14:373\n124#5,3:387\n120#5,7:391\n209#5:410\n249#5,9:411\n259#5,4:428\n57#6,6:350\n57#6,6:446\n30#7:356\n1#8:358\n57#9:362\n61#9:365\n30#10:399\n30#10:420\n30#10:432\n30#10:442\n33#11:403\n33#11:424\n33#11:436\n33#11:452\n48#12:407\n*S KotlinDebug\n*F\n+ 1 BorderLogic.kt\nandroidx/compose/foundation/border/BorderLogic\n*L\n149#1:390\n199#1:398\n258#1:440\n276#1:441\n119#1:338\n119#1:341\n119#1:339\n119#1:342\n146#1:357\n173#1:363\n173#1:366\n210#1:400,3\n211#1:404,3\n215#1:408\n229#1:421,3\n230#1:425,3\n243#1:433,3\n245#1:437,3\n286#1:443,3\n292#1:453,3\n119#1:340\n173#1:364\n215#1:409\n119#1:343,7\n160#1:359,3\n173#1:367,6\n173#1:373,14\n160#1:387,3\n156#1:391,7\n220#1:410\n220#1:411,9\n220#1:428,4\n146#1:350,6\n292#1:446,6\n146#1:356\n173#1:362\n173#1:365\n210#1:399\n229#1:420\n243#1:432\n286#1:442\n211#1:403\n230#1:424\n245#1:436\n292#1:452\n215#1:407\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0013\u0008\u0001\u0018\u00002\u00020\u0001B\t\u0008\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082\u0008\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J>\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e\u00a2\u0006\u0002\u0008\u00112\u0006\u0010\u0008\u001a\u00020\u00072\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J0\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e\u00a2\u0006\u0002\u0008\u00112\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J0\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e\u00a2\u0006\u0002\u0008\u00112\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJM\u0010\"\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u000f2\u000c\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\u0008\u001a\u00020\u00072\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\u001f2\u0008\u0008\u0002\u0010!\u001a\u00020 H\u0000\u00a2\u0006\u0004\u0008\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008$\u0010%R\u001e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008-\u0010.R)\u00102\u001a\u0015\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e\u00a2\u0006\u0002\u0008\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00080\u00101\u00a8\u00063"
    }
    d2 = {
        "Lu/f;",
        "",
        "<init>",
        "()V",
        "",
        "q",
        "()F",
        "Landroidx/compose/ui/graphics/x1;",
        "brush",
        "Lkotlin/Function0;",
        "Landroidx/compose/ui/graphics/layer/c;",
        "graphicsLayerProvider",
        "Landroidx/compose/ui/graphics/y3$a;",
        "outline",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "f",
        "(Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/y3$a;)Lkotlin/jvm/functions/Function1;",
        "Landroidx/compose/ui/graphics/d4;",
        "p",
        "()Landroidx/compose/ui/graphics/d4;",
        "Landroidx/compose/ui/graphics/y3$c;",
        "k",
        "(Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/y3$c;)Lkotlin/jvm/functions/Function1;",
        "Landroidx/compose/ui/graphics/y3$b;",
        "i",
        "(Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/y3$b;)Lkotlin/jvm/functions/Function1;",
        "drawScope",
        "width",
        "Landroidx/compose/ui/graphics/y3;",
        "Lo0/g;",
        "offset",
        "n",
        "(Landroidx/compose/ui/graphics/drawscope/f;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/y3;J)V",
        "a",
        "Landroidx/compose/ui/graphics/d4;",
        "borderPath",
        "b",
        "Lkotlin/jvm/functions/Function0;",
        "borderWidth",
        "c",
        "Landroidx/compose/ui/graphics/x1;",
        "lastBrush",
        "d",
        "Landroidx/compose/ui/graphics/y3;",
        "lastOutline",
        "e",
        "Lkotlin/jvm/functions/Function1;",
        "drawBorder",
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
        "SMAP\nBorderLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BorderLogic.kt\nandroidx/compose/foundation/border/BorderLogic\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 6 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 10 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 11 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 12 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n*L\n1#1,337:1\n123#1:390\n123#1:398\n123#1:440\n123#1:441\n65#2:338\n69#2:341\n60#3:339\n70#3:342\n80#3:357\n60#3:363\n70#3:366\n53#3,3:400\n53#3,3:404\n60#3:408\n53#3,3:421\n53#3,3:425\n53#3,3:433\n53#3,3:437\n53#3,3:443\n53#3,3:453\n23#4:340\n23#4:364\n23#4:409\n120#5,7:343\n120#5,3:359\n167#5,6:367\n249#5,14:373\n124#5,3:387\n120#5,7:391\n209#5:410\n249#5,9:411\n259#5,4:428\n57#6,6:350\n57#6,6:446\n30#7:356\n1#8:358\n57#9:362\n61#9:365\n30#10:399\n30#10:420\n30#10:432\n30#10:442\n33#11:403\n33#11:424\n33#11:436\n33#11:452\n48#12:407\n*S KotlinDebug\n*F\n+ 1 BorderLogic.kt\nandroidx/compose/foundation/border/BorderLogic\n*L\n149#1:390\n199#1:398\n258#1:440\n276#1:441\n119#1:338\n119#1:341\n119#1:339\n119#1:342\n146#1:357\n173#1:363\n173#1:366\n210#1:400,3\n211#1:404,3\n215#1:408\n229#1:421,3\n230#1:425,3\n243#1:433,3\n245#1:437,3\n286#1:443,3\n292#1:453,3\n119#1:340\n173#1:364\n215#1:409\n119#1:343,7\n160#1:359,3\n173#1:367,6\n173#1:373,14\n160#1:387,3\n156#1:391,7\n220#1:410\n220#1:411,9\n220#1:428,4\n146#1:350,6\n292#1:446,6\n146#1:356\n173#1:362\n173#1:365\n210#1:399\n229#1:420\n243#1:432\n286#1:442\n211#1:403\n230#1:424\n245#1:436\n292#1:452\n215#1:407\n*E\n"
    }
.end annotation


# static fields
.field public static final f:I = 0x8


# instance fields
.field private a:Landroidx/compose/ui/graphics/d4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private b:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:Landroidx/compose/ui/graphics/x1;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private d:Landroidx/compose/ui/graphics/y3;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private e:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/drawscope/f;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0
    .annotation build Ld0/d;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic a(Lu/f;Lo0/l;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Lu/f;->m(Lu/f;Lo0/l;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lu/f;Lo0/j;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Lu/f;->j(Lu/f;Lo0/j;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lo0/j;Landroidx/compose/ui/graphics/y3$a;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Lu/f;->h(Lo0/j;Landroidx/compose/ui/graphics/y3$a;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Lu/f;FLandroidx/compose/ui/graphics/y3$a;Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function0;Lo0/j;JLandroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Lu/f;->g(Lu/f;FLandroidx/compose/ui/graphics/y3$a;Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function0;Lo0/j;JLandroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Lu/f;Lo0/l;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Lu/f;->l(Lu/f;Lo0/l;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final f(Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/y3$a;)Lkotlin/jvm/functions/Function1;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/graphics/x1;",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/graphics/layer/c;",
            ">;",
            "Landroidx/compose/ui/graphics/y3$a;",
            ")",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/graphics/drawscope/f;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p3}, Landroidx/compose/ui/graphics/y3$a;->b()Landroidx/compose/ui/graphics/d4;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/graphics/d4;->getBounds()Lo0/j;

    .line 8
    move-result-object v7

    .line 9
    invoke-virtual {v7}, Lo0/j;->w()F

    .line 12
    move-result v3

    .line 13
    invoke-direct {p0}, Lu/f;->p()Landroidx/compose/ui/graphics/d4;

    .line 16
    move-result-object v10

    .line 17
    invoke-interface {v10}, Landroidx/compose/ui/graphics/d4;->reset()V

    .line 20
    const/4 v0, 0x0

    .line 21
    const/4 v1, 0x2

    .line 22
    invoke-static {v10, v7, v0, v1, v0}, Landroidx/compose/ui/graphics/d4;->s(Landroidx/compose/ui/graphics/d4;Lo0/j;Landroidx/compose/ui/graphics/d4$c;ILjava/lang/Object;)V

    .line 25
    invoke-virtual {p3}, Landroidx/compose/ui/graphics/y3$a;->b()Landroidx/compose/ui/graphics/d4;

    .line 28
    move-result-object v0

    .line 29
    sget-object v1, Landroidx/compose/ui/graphics/m4;->b:Landroidx/compose/ui/graphics/m4$a;

    .line 31
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    invoke-static {}, Landroidx/compose/ui/graphics/m4;->a()I

    .line 37
    move-result v1

    .line 38
    invoke-interface {v10, v10, v0, v1}, Landroidx/compose/ui/graphics/d4;->V(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;I)Z

    .line 41
    invoke-virtual {v7}, Lo0/j;->x()F

    .line 44
    move-result v0

    .line 45
    invoke-virtual {v7}, Lo0/j;->t()F

    .line 48
    move-result v1

    .line 49
    sub-float/2addr v0, v1

    .line 50
    float-to-double v0, v0

    .line 51
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 54
    move-result-wide v0

    .line 55
    double-to-float v0, v0

    .line 56
    float-to-int v0, v0

    .line 57
    invoke-virtual {v7}, Lo0/j;->j()F

    .line 60
    move-result v1

    .line 61
    invoke-virtual {v7}, Lo0/j;->B()F

    .line 64
    move-result v2

    .line 65
    sub-float/2addr v1, v2

    .line 66
    float-to-double v1, v1

    .line 67
    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D

    .line 70
    move-result-wide v1

    .line 71
    double-to-float v1, v1

    .line 72
    float-to-int v1, v1

    .line 73
    int-to-long v4, v0

    .line 74
    const/16 v0, 0x20

    .line 76
    shl-long/2addr v4, v0

    .line 77
    int-to-long v0, v1

    .line 78
    const-wide v8, 0xffffffffL

    .line 83
    and-long/2addr v0, v8

    .line 84
    or-long v8, v4, v0

    .line 86
    new-instance v1, Lu/e;

    .line 88
    move-object v2, p0

    .line 89
    move-object v5, p1

    .line 90
    move-object v6, p2

    .line 91
    move-object v4, p3

    .line 92
    invoke-direct/range {v1 .. v10}, Lu/e;-><init>(Lu/f;FLandroidx/compose/ui/graphics/y3$a;Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function0;Lo0/j;JLandroidx/compose/ui/graphics/d4;)V

    .line 95
    return-object v1
.end method

.method private static final g(Lu/f;FLandroidx/compose/ui/graphics/y3$a;Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function0;Lo0/j;JLandroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 10

    .prologue
    .line 1
    iget-object p0, p0, Lu/f;->b:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 6
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Ljava/lang/Number;

    .line 12
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 15
    move-result p0

    .line 16
    const/4 v0, 0x0

    .line 17
    cmpg-float v1, p0, v0

    .line 19
    if-gez v1, :cond_0

    .line 21
    move v6, v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v6, p0

    .line 24
    :goto_0
    const/4 p0, 0x2

    .line 25
    int-to-float p0, p0

    .line 26
    mul-float/2addr p0, v6

    .line 27
    cmpl-float p0, p0, p1

    .line 29
    if-lez p0, :cond_1

    .line 31
    invoke-virtual {p2}, Landroidx/compose/ui/graphics/y3$a;->b()Landroidx/compose/ui/graphics/d4;

    .line 34
    move-result-object v2

    .line 35
    const/4 v6, 0x0

    .line 36
    const/4 v7, 0x0

    .line 37
    const/4 v4, 0x0

    .line 38
    const/4 v5, 0x0

    .line 39
    const/16 v8, 0x3c

    .line 41
    const/4 v9, 0x0

    .line 42
    move-object v3, p3

    .line 43
    move-object/from16 v1, p9

    .line 45
    invoke-static/range {v1 .. v9}, Landroidx/compose/ui/graphics/drawscope/f;->Q4(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    move-object/from16 v1, p9

    .line 51
    invoke-interface {p4}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 54
    move-result-object p0

    .line 55
    check-cast p0, Landroidx/compose/ui/graphics/layer/c;

    .line 57
    sget-object p1, Landroidx/compose/ui/graphics/layer/b;->b:Landroidx/compose/ui/graphics/layer/b$a;

    .line 59
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    invoke-static {}, Landroidx/compose/ui/graphics/layer/b;->c()I

    .line 65
    move-result p1

    .line 66
    invoke-virtual {p0, p1}, Landroidx/compose/ui/graphics/layer/c;->b0(I)V

    .line 69
    invoke-virtual {p5}, Lo0/j;->t()F

    .line 72
    move-result p1

    .line 73
    invoke-virtual {p5}, Lo0/j;->B()F

    .line 76
    move-result p4

    .line 77
    invoke-interface {v1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 80
    move-result-object v0

    .line 81
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 84
    move-result-object v0

    .line 85
    invoke-interface {v0, p1, p4}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 88
    :try_start_0
    new-instance v2, Lu/a;

    .line 90
    move-object v4, p2

    .line 91
    move-object v5, p3

    .line 92
    move-object v3, p5

    .line 93
    move-object/from16 v7, p8

    .line 95
    invoke-direct/range {v2 .. v7}, Lu/a;-><init>(Lo0/j;Landroidx/compose/ui/graphics/y3$a;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/d4;)V

    .line 98
    move-wide/from16 p2, p6

    .line 100
    invoke-interface {v1, p0, p2, p3, v2}, Landroidx/compose/ui/graphics/drawscope/f;->M4(Landroidx/compose/ui/graphics/layer/c;JLkotlin/jvm/functions/Function1;)V

    .line 103
    invoke-static {v1, p0}, Landroidx/compose/ui/graphics/layer/e;->a(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/layer/c;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 106
    invoke-interface {v1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 109
    move-result-object p0

    .line 110
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 113
    move-result-object p0

    .line 114
    neg-float p1, p1

    .line 115
    neg-float p2, p4

    .line 116
    invoke-interface {p0, p1, p2}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 119
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 121
    return-object p0

    .line 122
    :catchall_0
    move-exception v0

    .line 123
    move-object p0, v0

    .line 124
    invoke-interface {v1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 127
    move-result-object p2

    .line 128
    invoke-interface {p2}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 131
    move-result-object p2

    .line 132
    neg-float p1, p1

    .line 133
    neg-float p3, p4

    .line 134
    invoke-interface {p2, p1, p3}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 137
    throw p0
.end method

.method private static final h(Lo0/j;Landroidx/compose/ui/graphics/y3$a;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 21

    .prologue
    .line 1
    invoke-virtual/range {p0 .. p0}, Lo0/j;->t()F

    .line 4
    move-result v0

    .line 5
    neg-float v1, v0

    .line 6
    invoke-virtual/range {p0 .. p0}, Lo0/j;->B()F

    .line 9
    move-result v0

    .line 10
    neg-float v2, v0

    .line 11
    invoke-interface/range {p5 .. p5}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0, v1, v2}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 22
    :try_start_0
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/graphics/y3$a;->b()Landroidx/compose/ui/graphics/d4;

    .line 25
    move-result-object v4

    .line 26
    new-instance v5, Landroidx/compose/ui/graphics/drawscope/n;

    .line 28
    const/4 v0, 0x2

    .line 29
    int-to-float v0, v0

    .line 30
    mul-float v6, p3, v0

    .line 32
    const/4 v9, 0x0

    .line 33
    const/4 v10, 0x0

    .line 34
    const/16 v11, 0x1e

    .line 36
    const/4 v12, 0x0

    .line 37
    const/4 v7, 0x0

    .line 38
    const/4 v8, 0x0

    .line 39
    invoke-direct/range {v5 .. v12}, Landroidx/compose/ui/graphics/drawscope/n;-><init>(FFIILandroidx/compose/ui/graphics/e4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 42
    const/4 v8, 0x0

    .line 43
    const/4 v9, 0x0

    .line 44
    const/16 v10, 0x34

    .line 46
    const/4 v11, 0x0

    .line 47
    const/4 v6, 0x0

    .line 48
    move-object/from16 v3, p5

    .line 50
    move-object v7, v5

    .line 51
    move-object/from16 v5, p2

    .line 53
    invoke-static/range {v3 .. v11}, Landroidx/compose/ui/graphics/drawscope/f;->Q4(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 56
    invoke-interface/range {p5 .. p5}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 59
    move-result-wide v3

    .line 60
    const/16 v0, 0x20

    .line 62
    shr-long/2addr v3, v0

    .line 63
    long-to-int v3, v3

    .line 64
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 67
    move-result v3

    .line 68
    const/4 v4, 0x1

    .line 69
    int-to-float v4, v4

    .line 70
    add-float/2addr v3, v4

    .line 71
    invoke-interface/range {p5 .. p5}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 74
    move-result-wide v5

    .line 75
    shr-long/2addr v5, v0

    .line 76
    long-to-int v0, v5

    .line 77
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 80
    move-result v0

    .line 81
    div-float/2addr v3, v0

    .line 82
    invoke-interface/range {p5 .. p5}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 85
    move-result-wide v5

    .line 86
    const-wide v7, 0xffffffffL

    .line 91
    and-long/2addr v5, v7

    .line 92
    long-to-int v0, v5

    .line 93
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 96
    move-result v0

    .line 97
    add-float/2addr v0, v4

    .line 98
    invoke-interface/range {p5 .. p5}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 101
    move-result-wide v4

    .line 102
    and-long/2addr v4, v7

    .line 103
    long-to-int v4, v4

    .line 104
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 107
    move-result v4

    .line 108
    div-float/2addr v0, v4

    .line 109
    invoke-interface/range {p5 .. p5}, Landroidx/compose/ui/graphics/drawscope/f;->d0()J

    .line 112
    move-result-wide v4

    .line 113
    invoke-interface/range {p5 .. p5}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 116
    move-result-object v6

    .line 117
    invoke-interface {v6}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 120
    move-result-wide v7

    .line 121
    invoke-interface {v6}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 124
    move-result-object v9

    .line 125
    invoke-interface {v9}, Landroidx/compose/ui/graphics/z1;->I()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 128
    :try_start_1
    invoke-interface {v6}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 131
    move-result-object v9

    .line 132
    invoke-interface {v9, v3, v0, v4, v5}, Landroidx/compose/ui/graphics/drawscope/j;->g(FFJ)V

    .line 135
    sget-object v0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 137
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->a()I

    .line 143
    move-result v18

    .line 144
    const/16 v16, 0x0

    .line 146
    const/16 v17, 0x0

    .line 148
    const/16 v19, 0x1c

    .line 150
    const/16 v20, 0x0

    .line 152
    const/4 v15, 0x0

    .line 153
    move-object/from16 v14, p2

    .line 155
    move-object/from16 v13, p4

    .line 157
    move-object/from16 v12, p5

    .line 159
    invoke-static/range {v12 .. v20}, Landroidx/compose/ui/graphics/drawscope/f;->Q4(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 162
    :try_start_2
    invoke-interface {v6}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 165
    move-result-object v0

    .line 166
    invoke-interface {v0}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 169
    invoke-interface {v6, v7, v8}, Landroidx/compose/ui/graphics/drawscope/d;->h(J)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 172
    invoke-interface/range {p5 .. p5}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 175
    move-result-object v0

    .line 176
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 179
    move-result-object v0

    .line 180
    neg-float v1, v1

    .line 181
    neg-float v2, v2

    .line 182
    invoke-interface {v0, v1, v2}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 185
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 187
    return-object v0

    .line 188
    :catchall_0
    move-exception v0

    .line 189
    goto :goto_0

    .line 190
    :catchall_1
    move-exception v0

    .line 191
    :try_start_3
    invoke-interface {v6}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 194
    move-result-object v3

    .line 195
    invoke-interface {v3}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 198
    invoke-interface {v6, v7, v8}, Landroidx/compose/ui/graphics/drawscope/d;->h(J)V

    .line 201
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 202
    :goto_0
    invoke-interface/range {p5 .. p5}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 205
    move-result-object v3

    .line 206
    invoke-interface {v3}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 209
    move-result-object v3

    .line 210
    neg-float v1, v1

    .line 211
    neg-float v2, v2

    .line 212
    invoke-interface {v3, v1, v2}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 215
    throw v0
.end method

.method private final i(Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/y3$b;)Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/graphics/x1;",
            "Landroidx/compose/ui/graphics/y3$b;",
            ")",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/graphics/drawscope/f;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/ui/graphics/y3$b;->b()Lo0/j;

    .line 4
    move-result-object p2

    .line 5
    new-instance v0, Lu/d;

    .line 7
    invoke-direct {v0, p0, p2, p1}, Lu/d;-><init>(Lu/f;Lo0/j;Landroidx/compose/ui/graphics/x1;)V

    .line 10
    return-object v0
.end method

.method private static final j(Lu/f;Lo0/j;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v0, v0, Lu/f;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 8
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/Number;

    .line 14
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x0

    .line 19
    cmpg-float v2, v0, v1

    .line 21
    if-gez v2, :cond_0

    .line 23
    move v4, v1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v4, v0

    .line 26
    :goto_0
    const/4 v0, 0x2

    .line 27
    int-to-float v0, v0

    .line 28
    mul-float v1, v4, v0

    .line 30
    invoke-virtual/range {p1 .. p1}, Lo0/j;->w()F

    .line 33
    move-result v2

    .line 34
    cmpl-float v1, v1, v2

    .line 36
    if-lez v1, :cond_1

    .line 38
    const/4 v1, 0x1

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/4 v1, 0x0

    .line 41
    :goto_1
    const-wide v2, 0xffffffffL

    .line 46
    const/16 v5, 0x20

    .line 48
    if-eqz v1, :cond_2

    .line 50
    invoke-virtual/range {p1 .. p1}, Lo0/j;->E()J

    .line 53
    move-result-wide v6

    .line 54
    :goto_2
    move-wide v11, v6

    .line 55
    goto :goto_3

    .line 56
    :cond_2
    invoke-virtual/range {p1 .. p1}, Lo0/j;->t()F

    .line 59
    move-result v6

    .line 60
    div-float v0, v4, v0

    .line 62
    add-float/2addr v6, v0

    .line 63
    invoke-virtual/range {p1 .. p1}, Lo0/j;->B()F

    .line 66
    move-result v7

    .line 67
    add-float/2addr v7, v0

    .line 68
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 71
    move-result v0

    .line 72
    int-to-long v8, v0

    .line 73
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 76
    move-result v0

    .line 77
    int-to-long v6, v0

    .line 78
    shl-long/2addr v8, v5

    .line 79
    and-long/2addr v6, v2

    .line 80
    or-long/2addr v6, v8

    .line 81
    goto :goto_2

    .line 82
    :goto_3
    if-eqz v1, :cond_3

    .line 84
    invoke-virtual/range {p1 .. p1}, Lo0/j;->z()J

    .line 87
    move-result-wide v2

    .line 88
    :goto_4
    move-wide v13, v2

    .line 89
    goto :goto_5

    .line 90
    :cond_3
    invoke-virtual/range {p1 .. p1}, Lo0/j;->x()F

    .line 93
    move-result v0

    .line 94
    invoke-virtual/range {p1 .. p1}, Lo0/j;->t()F

    .line 97
    move-result v6

    .line 98
    sub-float/2addr v0, v6

    .line 99
    sub-float/2addr v0, v4

    .line 100
    invoke-virtual/range {p1 .. p1}, Lo0/j;->j()F

    .line 103
    move-result v6

    .line 104
    invoke-virtual/range {p1 .. p1}, Lo0/j;->B()F

    .line 107
    move-result v7

    .line 108
    sub-float/2addr v6, v7

    .line 109
    sub-float/2addr v6, v4

    .line 110
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 113
    move-result v0

    .line 114
    int-to-long v7, v0

    .line 115
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 118
    move-result v0

    .line 119
    int-to-long v9, v0

    .line 120
    shl-long v5, v7, v5

    .line 122
    and-long/2addr v2, v9

    .line 123
    or-long/2addr v2, v5

    .line 124
    goto :goto_4

    .line 125
    :goto_5
    if-eqz v1, :cond_4

    .line 127
    sget-object v0, Landroidx/compose/ui/graphics/drawscope/m;->b:Landroidx/compose/ui/graphics/drawscope/m;

    .line 129
    move-object v15, v0

    .line 130
    goto :goto_6

    .line 131
    :cond_4
    new-instance v3, Landroidx/compose/ui/graphics/drawscope/n;

    .line 133
    const/16 v9, 0x1e

    .line 135
    const/4 v10, 0x0

    .line 136
    const/4 v5, 0x0

    .line 137
    const/4 v6, 0x0

    .line 138
    const/4 v7, 0x0

    .line 139
    const/4 v8, 0x0

    .line 140
    invoke-direct/range {v3 .. v10}, Landroidx/compose/ui/graphics/drawscope/n;-><init>(FFIILandroidx/compose/ui/graphics/e4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 143
    move-object v15, v3

    .line 144
    :goto_6
    const/16 v18, 0x68

    .line 146
    const/16 v19, 0x0

    .line 148
    move-wide v10, v11

    .line 149
    move-wide v12, v13

    .line 150
    const/4 v14, 0x0

    .line 151
    const/16 v16, 0x0

    .line 153
    const/16 v17, 0x0

    .line 155
    move-object/from16 v9, p2

    .line 157
    move-object/from16 v8, p3

    .line 159
    invoke-static/range {v8 .. v19}, Landroidx/compose/ui/graphics/drawscope/f;->d4(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/x1;JJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 162
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 164
    return-object v0
.end method

.method private final k(Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/y3$c;)Lkotlin/jvm/functions/Function1;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/graphics/x1;",
            "Landroidx/compose/ui/graphics/y3$c;",
            ")",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/graphics/drawscope/f;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/ui/graphics/y3$c;->b()Lo0/l;

    .line 4
    move-result-object v2

    .line 5
    invoke-static {v2}, Lo0/m;->q(Lo0/l;)Z

    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_0

    .line 11
    new-instance p2, Lu/b;

    .line 13
    invoke-direct {p2, p0, v2, p1}, Lu/b;-><init>(Lu/f;Lo0/l;Landroidx/compose/ui/graphics/x1;)V

    .line 16
    return-object p2

    .line 17
    :cond_0
    invoke-direct {p0}, Lu/f;->p()Landroidx/compose/ui/graphics/d4;

    .line 20
    move-result-object v5

    .line 21
    new-instance v3, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 23
    invoke-direct {v3}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 26
    const/high16 p2, 0x7fc00000    # Float.NaN

    .line 28
    iput p2, v3, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 30
    new-instance v4, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 32
    invoke-direct {v4}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 35
    new-instance v0, Lu/c;

    .line 37
    move-object v1, p0

    .line 38
    move-object v6, p1

    .line 39
    invoke-direct/range {v0 .. v6}, Lu/c;-><init>(Lu/f;Lo0/l;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;)V

    .line 42
    return-object v0
.end method

.method private static final l(Lu/f;Lo0/l;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 27

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v0, v0, Lu/f;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 8
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/Number;

    .line 14
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x0

    .line 19
    cmpg-float v2, v0, v1

    .line 21
    if-gez v2, :cond_0

    .line 23
    move v4, v1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v4, v0

    .line 26
    :goto_0
    const/4 v0, 0x2

    .line 27
    int-to-float v0, v0

    .line 28
    div-float v1, v4, v0

    .line 30
    mul-float/2addr v0, v4

    .line 31
    invoke-static/range {p1 .. p1}, Lo0/m;->j(Lo0/l;)F

    .line 34
    move-result v2

    .line 35
    cmpl-float v0, v0, v2

    .line 37
    if-lez v0, :cond_1

    .line 39
    const/4 v0, 0x1

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const/4 v0, 0x0

    .line 42
    :goto_1
    invoke-virtual/range {p1 .. p1}, Lo0/l;->t()J

    .line 45
    move-result-wide v11

    .line 46
    new-instance v3, Landroidx/compose/ui/graphics/drawscope/n;

    .line 48
    const/4 v7, 0x0

    .line 49
    const/4 v8, 0x0

    .line 50
    const/4 v5, 0x0

    .line 51
    const/4 v6, 0x0

    .line 52
    const/16 v9, 0x1e

    .line 54
    const/4 v10, 0x0

    .line 55
    invoke-direct/range {v3 .. v10}, Landroidx/compose/ui/graphics/drawscope/n;-><init>(FFIILandroidx/compose/ui/graphics/e4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 58
    const-wide v5, 0xffffffffL

    .line 63
    const/16 v2, 0x20

    .line 65
    if-eqz v0, :cond_2

    .line 67
    invoke-virtual/range {p1 .. p1}, Lo0/l;->q()F

    .line 70
    move-result v0

    .line 71
    invoke-virtual/range {p1 .. p1}, Lo0/l;->s()F

    .line 74
    move-result v1

    .line 75
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 78
    move-result v0

    .line 79
    int-to-long v3, v0

    .line 80
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 83
    move-result v0

    .line 84
    int-to-long v0, v0

    .line 85
    shl-long/2addr v3, v2

    .line 86
    and-long/2addr v0, v5

    .line 87
    or-long v7, v3, v0

    .line 89
    invoke-virtual/range {p1 .. p1}, Lo0/l;->v()F

    .line 92
    move-result v0

    .line 93
    invoke-virtual/range {p1 .. p1}, Lo0/l;->p()F

    .line 96
    move-result v1

    .line 97
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 100
    move-result v0

    .line 101
    int-to-long v3, v0

    .line 102
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 105
    move-result v0

    .line 106
    int-to-long v0, v0

    .line 107
    shl-long v2, v3, v2

    .line 109
    and-long/2addr v0, v5

    .line 110
    or-long v9, v2, v0

    .line 112
    const/4 v15, 0x0

    .line 113
    const/16 v16, 0x0

    .line 115
    const/4 v13, 0x0

    .line 116
    const/4 v14, 0x0

    .line 117
    const/16 v17, 0xf0

    .line 119
    const/16 v18, 0x0

    .line 121
    move-object/from16 v6, p2

    .line 123
    move-object/from16 v5, p3

    .line 125
    invoke-static/range {v5 .. v18}, Landroidx/compose/ui/graphics/drawscope/f;->lb(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/x1;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 128
    goto/16 :goto_2

    .line 130
    :cond_2
    shr-long v7, v11, v2

    .line 132
    long-to-int v0, v7

    .line 133
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 136
    move-result v0

    .line 137
    cmpg-float v0, v0, v1

    .line 139
    if-gez v0, :cond_3

    .line 141
    invoke-virtual/range {p1 .. p1}, Lo0/l;->q()F

    .line 144
    move-result v0

    .line 145
    add-float v14, v0, v4

    .line 147
    invoke-virtual/range {p1 .. p1}, Lo0/l;->s()F

    .line 150
    move-result v0

    .line 151
    add-float v15, v0, v4

    .line 153
    invoke-virtual/range {p1 .. p1}, Lo0/l;->r()F

    .line 156
    move-result v0

    .line 157
    sub-float v16, v0, v4

    .line 159
    invoke-virtual/range {p1 .. p1}, Lo0/l;->m()F

    .line 162
    move-result v0

    .line 163
    sub-float v17, v0, v4

    .line 165
    sget-object v0, Landroidx/compose/ui/graphics/g2;->b:Landroidx/compose/ui/graphics/g2$a;

    .line 167
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 170
    invoke-static {}, Landroidx/compose/ui/graphics/g2;->a()I

    .line 173
    move-result v18

    .line 174
    invoke-interface/range {p3 .. p3}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 177
    move-result-object v1

    .line 178
    invoke-interface {v1}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 181
    move-result-wide v3

    .line 182
    invoke-interface {v1}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 185
    move-result-object v0

    .line 186
    invoke-interface {v0}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 189
    :try_start_0
    invoke-interface {v1}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 192
    move-result-object v13

    .line 193
    invoke-interface/range {v13 .. v18}, Landroidx/compose/ui/graphics/drawscope/j;->b(FFFFI)V

    .line 196
    invoke-virtual/range {p1 .. p1}, Lo0/l;->q()F

    .line 199
    move-result v0

    .line 200
    invoke-virtual/range {p1 .. p1}, Lo0/l;->s()F

    .line 203
    move-result v7

    .line 204
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 207
    move-result v0

    .line 208
    int-to-long v8, v0

    .line 209
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 212
    move-result v0

    .line 213
    int-to-long v13, v0

    .line 214
    shl-long v7, v8, v2

    .line 216
    and-long v9, v13, v5

    .line 218
    or-long/2addr v7, v9

    .line 219
    invoke-virtual/range {p1 .. p1}, Lo0/l;->v()F

    .line 222
    move-result v0

    .line 223
    invoke-virtual/range {p1 .. p1}, Lo0/l;->p()F

    .line 226
    move-result v9

    .line 227
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 230
    move-result v0

    .line 231
    int-to-long v13, v0

    .line 232
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 235
    move-result v0

    .line 236
    int-to-long v9, v0

    .line 237
    shl-long/2addr v13, v2

    .line 238
    and-long/2addr v5, v9

    .line 239
    or-long v9, v13, v5

    .line 241
    const/4 v15, 0x0

    .line 242
    const/16 v16, 0x0

    .line 244
    const/16 v17, 0xf0

    .line 246
    const/16 v18, 0x0

    .line 248
    const/4 v13, 0x0

    .line 249
    const/4 v14, 0x0

    .line 250
    move-object/from16 v6, p2

    .line 252
    move-object/from16 v5, p3

    .line 254
    invoke-static/range {v5 .. v18}, Landroidx/compose/ui/graphics/drawscope/f;->lb(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/x1;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 257
    invoke-static {v1, v3, v4}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 260
    goto :goto_2

    .line 261
    :catchall_0
    move-exception v0

    .line 262
    invoke-static {v1, v3, v4}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 265
    throw v0

    .line 266
    :cond_3
    invoke-virtual/range {p1 .. p1}, Lo0/l;->q()F

    .line 269
    move-result v0

    .line 270
    add-float/2addr v0, v1

    .line 271
    invoke-virtual/range {p1 .. p1}, Lo0/l;->s()F

    .line 274
    move-result v7

    .line 275
    add-float/2addr v7, v1

    .line 276
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 279
    move-result v0

    .line 280
    int-to-long v8, v0

    .line 281
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 284
    move-result v0

    .line 285
    int-to-long v13, v0

    .line 286
    shl-long v7, v8, v2

    .line 288
    and-long v9, v13, v5

    .line 290
    or-long v15, v7, v9

    .line 292
    invoke-virtual/range {p1 .. p1}, Lo0/l;->v()F

    .line 295
    move-result v0

    .line 296
    sub-float/2addr v0, v4

    .line 297
    invoke-virtual/range {p1 .. p1}, Lo0/l;->p()F

    .line 300
    move-result v7

    .line 301
    sub-float/2addr v7, v4

    .line 302
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 305
    move-result v0

    .line 306
    int-to-long v8, v0

    .line 307
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 310
    move-result v0

    .line 311
    int-to-long v13, v0

    .line 312
    shl-long v7, v8, v2

    .line 314
    and-long v4, v13, v5

    .line 316
    or-long v17, v7, v4

    .line 318
    invoke-static {v11, v12, v1}, Lu/g;->b(JF)J

    .line 321
    move-result-wide v19

    .line 322
    const/16 v23, 0x0

    .line 324
    const/16 v24, 0x0

    .line 326
    const/16 v21, 0x0

    .line 328
    const/16 v25, 0xd0

    .line 330
    const/16 v26, 0x0

    .line 332
    move-object/from16 v14, p2

    .line 334
    move-object/from16 v13, p3

    .line 336
    move-object/from16 v22, v3

    .line 338
    invoke-static/range {v13 .. v26}, Landroidx/compose/ui/graphics/drawscope/f;->lb(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/x1;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 341
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 343
    return-object v0
.end method

.method private static final m(Lu/f;Lo0/l;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 9

    .prologue
    .line 1
    iget-object p0, p0, Lu/f;->b:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 6
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Ljava/lang/Number;

    .line 12
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 15
    move-result p0

    .line 16
    const/4 v0, 0x0

    .line 17
    cmpg-float v1, p0, v0

    .line 19
    if-gez v1, :cond_0

    .line 21
    move p0, v0

    .line 22
    :cond_0
    const/4 v0, 0x2

    .line 23
    int-to-float v0, v0

    .line 24
    mul-float/2addr v0, p0

    .line 25
    invoke-static {p1}, Lo0/m;->j(Lo0/l;)F

    .line 28
    move-result v1

    .line 29
    cmpl-float v0, v0, v1

    .line 31
    if-lez v0, :cond_1

    .line 33
    const/4 v0, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v0, 0x0

    .line 36
    :goto_0
    iget v1, p2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 38
    cmpg-float v1, v1, p0

    .line 40
    if-nez v1, :cond_2

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    invoke-static {p4, p1, p0, v0}, Lu/g;->a(Landroidx/compose/ui/graphics/d4;Lo0/l;FZ)Landroidx/compose/ui/graphics/d4;

    .line 46
    iput-object p4, p3, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 48
    iput p0, p2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 50
    :goto_1
    iget-object p0, p3, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 52
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 55
    move-object v1, p0

    .line 56
    check-cast v1, Landroidx/compose/ui/graphics/d4;

    .line 58
    const/16 v7, 0x3c

    .line 60
    const/4 v8, 0x0

    .line 61
    const/4 v3, 0x0

    .line 62
    const/4 v4, 0x0

    .line 63
    const/4 v5, 0x0

    .line 64
    const/4 v6, 0x0

    .line 65
    move-object v2, p5

    .line 66
    move-object v0, p6

    .line 67
    invoke-static/range {v0 .. v8}, Landroidx/compose/ui/graphics/drawscope/f;->Q4(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 70
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 72
    return-object p0
.end method

.method public static o(Lu/f;Landroidx/compose/ui/graphics/drawscope/f;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/y3;JILjava/lang/Object;)V
    .locals 10

    .prologue
    .line 1
    and-int/lit8 v0, p8, 0x20

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Lo0/g;->c()J

    .line 13
    move-result-wide v0

    .line 14
    move-wide v8, v0

    .line 15
    :goto_0
    move-object v2, p0

    .line 16
    move-object v3, p1

    .line 17
    move-object v4, p2

    .line 18
    move-object v5, p3

    .line 19
    move-object v6, p4

    .line 20
    move-object v7, p5

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    move-wide/from16 v8, p6

    .line 24
    goto :goto_0

    .line 25
    :goto_1
    invoke-virtual/range {v2 .. v9}, Lu/f;->n(Landroidx/compose/ui/graphics/drawscope/f;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/y3;J)V

    .line 28
    return-void
.end method

.method private final p()Landroidx/compose/ui/graphics/d4;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lu/f;->a:Landroidx/compose/ui/graphics/d4;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-static {}, Landroidx/compose/ui/graphics/c1;->a()Landroidx/compose/ui/graphics/d4;

    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lu/f;->a:Landroidx/compose/ui/graphics/d4;

    .line 11
    :cond_0
    return-object v0
.end method

.method private final q()F
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lu/f;->b:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 6
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ljava/lang/Number;

    .line 12
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    cmpg-float v2, v0, v1

    .line 19
    if-gez v2, :cond_0

    .line 21
    return v1

    .line 22
    :cond_0
    return v0
.end method


# virtual methods
.method public final n(Landroidx/compose/ui/graphics/drawscope/f;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/y3;J)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/drawscope/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/graphics/y3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/graphics/drawscope/f;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/ui/graphics/x1;",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/graphics/layer/c;",
            ">;",
            "Landroidx/compose/ui/graphics/y3;",
            "J)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p2, p0, Lu/f;->b:Lkotlin/jvm/functions/Function0;

    .line 3
    iget-object p2, p0, Lu/f;->c:Landroidx/compose/ui/graphics/x1;

    .line 5
    invoke-static {p3, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_0

    .line 11
    iget-object p2, p0, Lu/f;->d:Landroidx/compose/ui/graphics/y3;

    .line 13
    invoke-static {p5, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    move-result p2

    .line 17
    if-eqz p2, :cond_0

    .line 19
    iget-object p2, p0, Lu/f;->e:Lkotlin/jvm/functions/Function1;

    .line 21
    if-nez p2, :cond_3

    .line 23
    :cond_0
    iput-object p3, p0, Lu/f;->c:Landroidx/compose/ui/graphics/x1;

    .line 25
    iput-object p5, p0, Lu/f;->d:Landroidx/compose/ui/graphics/y3;

    .line 27
    instance-of p2, p5, Landroidx/compose/ui/graphics/y3$a;

    .line 29
    if-eqz p2, :cond_1

    .line 31
    check-cast p5, Landroidx/compose/ui/graphics/y3$a;

    .line 33
    invoke-direct {p0, p3, p4, p5}, Lu/f;->f(Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/y3$a;)Lkotlin/jvm/functions/Function1;

    .line 36
    move-result-object p2

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    instance-of p2, p5, Landroidx/compose/ui/graphics/y3$c;

    .line 40
    if-eqz p2, :cond_2

    .line 42
    check-cast p5, Landroidx/compose/ui/graphics/y3$c;

    .line 44
    invoke-direct {p0, p3, p5}, Lu/f;->k(Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/y3$c;)Lkotlin/jvm/functions/Function1;

    .line 47
    move-result-object p2

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    instance-of p2, p5, Landroidx/compose/ui/graphics/y3$b;

    .line 51
    if-eqz p2, :cond_5

    .line 53
    check-cast p5, Landroidx/compose/ui/graphics/y3$b;

    .line 55
    invoke-direct {p0, p3, p5}, Lu/f;->i(Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/y3$b;)Lkotlin/jvm/functions/Function1;

    .line 58
    move-result-object p2

    .line 59
    :goto_0
    iput-object p2, p0, Lu/f;->e:Lkotlin/jvm/functions/Function1;

    .line 61
    :cond_3
    sget-object p2, Lo0/g;->b:Lo0/g$a;

    .line 63
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    invoke-static {}, Lo0/g;->c()J

    .line 69
    move-result-wide p2

    .line 70
    invoke-static {p6, p7, p2, p3}, Lo0/g;->l(JJ)Z

    .line 73
    move-result p2

    .line 74
    if-eqz p2, :cond_4

    .line 76
    iget-object p2, p0, Lu/f;->e:Lkotlin/jvm/functions/Function1;

    .line 78
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 81
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    return-void

    .line 85
    :cond_4
    const/16 p2, 0x20

    .line 87
    shr-long p2, p6, p2

    .line 89
    long-to-int p2, p2

    .line 90
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 93
    move-result p2

    .line 94
    const-wide p3, 0xffffffffL

    .line 99
    and-long/2addr p3, p6

    .line 100
    long-to-int p3, p3

    .line 101
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 104
    move-result p3

    .line 105
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 108
    move-result-object p4

    .line 109
    invoke-interface {p4}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 112
    move-result-object p4

    .line 113
    invoke-interface {p4, p2, p3}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 116
    :try_start_0
    iget-object p4, p0, Lu/f;->e:Lkotlin/jvm/functions/Function1;

    .line 118
    invoke-static {p4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 121
    invoke-interface {p4, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 124
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 127
    move-result-object p1

    .line 128
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 131
    move-result-object p1

    .line 132
    neg-float p2, p2

    .line 133
    neg-float p3, p3

    .line 134
    invoke-interface {p1, p2, p3}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 137
    return-void

    .line 138
    :catchall_0
    move-exception p4

    .line 139
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 142
    move-result-object p1

    .line 143
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 146
    move-result-object p1

    .line 147
    neg-float p2, p2

    .line 148
    neg-float p3, p3

    .line 149
    invoke-interface {p1, p2, p3}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 152
    throw p4

    .line 153
    :cond_5
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 155
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 158
    throw p1
.end method
