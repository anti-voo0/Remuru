.class public final Landroidx/compose/foundation/i1;
.super Landroidx/compose/ui/node/m;
.source "Border.kt"

# interfaces
.implements Landroidx/compose/ui/node/k2;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderModifierNode\n+ 2 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Border.kt\nandroidx/compose/foundation/BorderCache\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n+ 11 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 13 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 14 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n*L\n1#1,480:1\n57#2,6:481\n30#3:487\n80#4:488\n60#4:501\n70#4:505\n85#4:511\n90#4:513\n60#4:541\n70#4:544\n53#4,3:580\n60#4:584\n70#4:587\n53#4,3:589\n60#4:600\n60#4:603\n70#4:606\n377#5,11:489\n388#5:503\n389#5,4:506\n393#5,2:514\n391#5,6:516\n399#5,3:523\n404#5,2:535\n406#5:568\n407#5,2:577\n57#6:500\n61#6:504\n57#6:540\n61#6:543\n57#6:583\n61#6:586\n57#6:602\n61#6:605\n23#7:502\n23#7:542\n23#7:585\n23#7:601\n23#7:604\n23#7:607\n54#8:510\n59#8:512\n1#9:522\n536#10,9:526\n545#10,8:569\n120#11,3:537\n167#11,6:545\n249#11,14:551\n124#11,3:565\n120#11,7:592\n209#11:608\n249#11,14:609\n30#12:579\n33#13:588\n48#14:599\n*S KotlinDebug\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderModifierNode\n*L\n248#1:481,6\n248#1:487\n248#1:488\n255#1:501\n255#1:505\n255#1:511\n255#1:513\n270#1:541\n270#1:544\n177#1:580,3\n178#1:584\n178#1:587\n178#1:589,3\n311#1:600\n319#1:603\n320#1:606\n255#1:489,11\n255#1:503\n255#1:506,4\n255#1:514,2\n255#1:516,6\n255#1:523,3\n255#1:535,2\n255#1:568\n255#1:577,2\n255#1:500\n255#1:504\n270#1:540\n270#1:543\n178#1:583\n178#1:586\n319#1:602\n320#1:605\n255#1:502\n270#1:542\n178#1:585\n311#1:601\n319#1:604\n320#1:607\n255#1:510\n255#1:512\n255#1:522\n255#1:526,9\n255#1:569,8\n258#1:537,3\n270#1:545,6\n270#1:551,14\n258#1:565,3\n284#1:592,7\n316#1:608\n316#1:609,14\n177#1:579\n178#1:588\n311#1:599\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0018\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ3\u0010\u0014\u001a\u00020\u0013*\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015JC\u0010\u001b\u001a\u00020\u0013*\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0013\u0010\u001f\u001a\u00020\u001e*\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 R\u001a\u0010%\u001a\u00020\u000f8\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008!\u0010\"\u001a\u0004\u0008#\u0010$R\u001a\u0010(\u001a\u00020\u000f8\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008&\u0010\"\u001a\u0004\u0008\'\u0010$R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008*\u0010+R*\u00104\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00038\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008.\u0010/\u001a\u0004\u00080\u00101\"\u0004\u00082\u00103R*\u0010\u000c\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00058\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00085\u00106\u001a\u0004\u00087\u00108\"\u0004\u00089\u0010:R*\u0010A\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00078\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008;\u0010<\u001a\u0004\u0008=\u0010>\"\u0004\u0008?\u0010@R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008C\u0010D\u00a8\u0006F"
    }
    d2 = {
        "Landroidx/compose/foundation/i1;",
        "Landroidx/compose/ui/node/m;",
        "Landroidx/compose/ui/node/k2;",
        "Landroidx/compose/ui/unit/i;",
        "widthParameter",
        "Landroidx/compose/ui/graphics/x1;",
        "brushParameter",
        "Landroidx/compose/ui/graphics/j5;",
        "shapeParameter",
        "<init>",
        "(FLandroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/ui/draw/k;",
        "brush",
        "Landroidx/compose/ui/graphics/y3$a;",
        "outline",
        "",
        "fillArea",
        "",
        "strokeWidth",
        "Landroidx/compose/ui/draw/r;",
        "wc",
        "(Landroidx/compose/ui/draw/k;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/y3$a;ZF)Landroidx/compose/ui/draw/r;",
        "Landroidx/compose/ui/graphics/y3$c;",
        "Lo0/g;",
        "topLeft",
        "Lo0/n;",
        "borderSize",
        "zc",
        "(Landroidx/compose/ui/draw/k;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/y3$c;JJZF)Landroidx/compose/ui/draw/r;",
        "Landroidx/compose/ui/semantics/k0;",
        "",
        "w0",
        "(Landroidx/compose/ui/semantics/k0;)V",
        "s",
        "Z",
        "Ib",
        "()Z",
        "shouldAutoInvalidate",
        "t",
        "q6",
        "isImportantForBounds",
        "Landroidx/compose/foundation/z0;",
        "u",
        "Landroidx/compose/foundation/z0;",
        "borderCache",
        "value",
        "v",
        "F",
        "Dc",
        "()F",
        "Ec",
        "(F)V",
        "width",
        "w",
        "Landroidx/compose/ui/graphics/x1;",
        "u0",
        "()Landroidx/compose/ui/graphics/x1;",
        "g9",
        "(Landroidx/compose/ui/graphics/x1;)V",
        "x",
        "Landroidx/compose/ui/graphics/j5;",
        "w4",
        "()Landroidx/compose/ui/graphics/j5;",
        "Y4",
        "(Landroidx/compose/ui/graphics/j5;)V",
        "shape",
        "Landroidx/compose/ui/draw/i;",
        "y",
        "Landroidx/compose/ui/draw/i;",
        "drawWithCacheModifierNode",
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
        "SMAP\nBorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderModifierNode\n+ 2 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Border.kt\nandroidx/compose/foundation/BorderCache\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n+ 11 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 13 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 14 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n*L\n1#1,480:1\n57#2,6:481\n30#3:487\n80#4:488\n60#4:501\n70#4:505\n85#4:511\n90#4:513\n60#4:541\n70#4:544\n53#4,3:580\n60#4:584\n70#4:587\n53#4,3:589\n60#4:600\n60#4:603\n70#4:606\n377#5,11:489\n388#5:503\n389#5,4:506\n393#5,2:514\n391#5,6:516\n399#5,3:523\n404#5,2:535\n406#5:568\n407#5,2:577\n57#6:500\n61#6:504\n57#6:540\n61#6:543\n57#6:583\n61#6:586\n57#6:602\n61#6:605\n23#7:502\n23#7:542\n23#7:585\n23#7:601\n23#7:604\n23#7:607\n54#8:510\n59#8:512\n1#9:522\n536#10,9:526\n545#10,8:569\n120#11,3:537\n167#11,6:545\n249#11,14:551\n124#11,3:565\n120#11,7:592\n209#11:608\n249#11,14:609\n30#12:579\n33#13:588\n48#14:599\n*S KotlinDebug\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderModifierNode\n*L\n248#1:481,6\n248#1:487\n248#1:488\n255#1:501\n255#1:505\n255#1:511\n255#1:513\n270#1:541\n270#1:544\n177#1:580,3\n178#1:584\n178#1:587\n178#1:589,3\n311#1:600\n319#1:603\n320#1:606\n255#1:489,11\n255#1:503\n255#1:506,4\n255#1:514,2\n255#1:516,6\n255#1:523,3\n255#1:535,2\n255#1:568\n255#1:577,2\n255#1:500\n255#1:504\n270#1:540\n270#1:543\n178#1:583\n178#1:586\n319#1:602\n320#1:605\n255#1:502\n270#1:542\n178#1:585\n311#1:601\n319#1:604\n320#1:607\n255#1:510\n255#1:512\n255#1:522\n255#1:526,9\n255#1:569,8\n258#1:537,3\n270#1:545,6\n270#1:551,14\n258#1:565,3\n284#1:592,7\n316#1:608\n316#1:609,14\n177#1:579\n178#1:588\n311#1:599\n*E\n"
    }
.end annotation


# static fields
.field public static final z:I = 0x8


# instance fields
.field private final s:Z

.field private final t:Z

.field private u:Landroidx/compose/foundation/z0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private v:F

.field private w:Landroidx/compose/ui/graphics/x1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private x:Landroidx/compose/ui/graphics/j5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final y:Landroidx/compose/ui/draw/i;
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

.method private constructor <init>(FLandroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/j5;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/node/m;-><init>()V

    .line 3
    iput p1, p0, Landroidx/compose/foundation/i1;->v:F

    .line 4
    iput-object p2, p0, Landroidx/compose/foundation/i1;->w:Landroidx/compose/ui/graphics/x1;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/i1;->x:Landroidx/compose/ui/graphics/j5;

    .line 6
    new-instance p1, Landroidx/compose/foundation/h1;

    invoke-direct {p1, p0}, Landroidx/compose/foundation/h1;-><init>(Landroidx/compose/foundation/i1;)V

    invoke-static {p1}, Landroidx/compose/ui/draw/q;->a(Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/draw/i;

    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    check-cast p1, Landroidx/compose/ui/draw/i;

    iput-object p1, p0, Landroidx/compose/foundation/i1;->y:Landroidx/compose/ui/draw/i;

    return-void
.end method

.method public synthetic constructor <init>(FLandroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/i1;-><init>(FLandroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/j5;)V

    return-void
.end method

.method private static final Ac(ZLandroidx/compose/ui/graphics/x1;JFFJJLandroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;
    .locals 28

    .prologue
    .line 1
    invoke-interface/range {p11 .. p11}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 4
    if-eqz p0, :cond_0

    .line 6
    const/4 v10, 0x0

    .line 7
    const/4 v11, 0x0

    .line 8
    const-wide/16 v2, 0x0

    .line 10
    const-wide/16 v4, 0x0

    .line 12
    const/4 v8, 0x0

    .line 13
    const/4 v9, 0x0

    .line 14
    const/16 v12, 0xf6

    .line 16
    const/4 v13, 0x0

    .line 17
    move-object/from16 v1, p1

    .line 19
    move-wide/from16 v6, p2

    .line 21
    move-object/from16 v0, p11

    .line 23
    invoke-static/range {v0 .. v13}, Landroidx/compose/ui/graphics/drawscope/f;->lb(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/x1;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 26
    goto/16 :goto_0

    .line 28
    :cond_0
    const/16 v0, 0x20

    .line 30
    shr-long v1, p2, v0

    .line 32
    long-to-int v1, v1

    .line 33
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 36
    move-result v1

    .line 37
    cmpg-float v1, v1, p4

    .line 39
    if-gez v1, :cond_1

    .line 41
    invoke-interface/range {p11 .. p11}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 44
    move-result-wide v1

    .line 45
    shr-long v0, v1, v0

    .line 47
    long-to-int v0, v0

    .line 48
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 51
    move-result v0

    .line 52
    sub-float v4, v0, p5

    .line 54
    invoke-interface/range {p11 .. p11}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 57
    move-result-wide v0

    .line 58
    const-wide v2, 0xffffffffL

    .line 63
    and-long/2addr v0, v2

    .line 64
    long-to-int v0, v0

    .line 65
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 68
    move-result v0

    .line 69
    sub-float v5, v0, p5

    .line 71
    sget-object v0, Landroidx/compose/ui/graphics/g2;->b:Landroidx/compose/ui/graphics/g2$a;

    .line 73
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    invoke-static {}, Landroidx/compose/ui/graphics/g2;->a()I

    .line 79
    move-result v6

    .line 80
    invoke-interface/range {p11 .. p11}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 83
    move-result-object v7

    .line 84
    invoke-interface {v7}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 87
    move-result-wide v8

    .line 88
    invoke-interface {v7}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 91
    move-result-object v0

    .line 92
    invoke-interface {v0}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 95
    :try_start_0
    invoke-interface {v7}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 98
    move-result-object v1

    .line 99
    move/from16 v3, p5

    .line 101
    move/from16 v2, p5

    .line 103
    invoke-interface/range {v1 .. v6}, Landroidx/compose/ui/graphics/drawscope/j;->b(FFFFI)V

    .line 106
    const/16 v24, 0x0

    .line 108
    const/16 v25, 0x0

    .line 110
    const/16 v26, 0xf6

    .line 112
    const/16 v27, 0x0

    .line 114
    const-wide/16 v16, 0x0

    .line 116
    const-wide/16 v18, 0x0

    .line 118
    const/16 v22, 0x0

    .line 120
    const/16 v23, 0x0

    .line 122
    move-object/from16 v15, p1

    .line 124
    move-wide/from16 v20, p2

    .line 126
    move-object/from16 v14, p11

    .line 128
    invoke-static/range {v14 .. v27}, Landroidx/compose/ui/graphics/drawscope/f;->lb(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/x1;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 131
    invoke-static {v7, v8, v9}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 134
    goto :goto_0

    .line 135
    :catchall_0
    move-exception v0

    .line 136
    invoke-static {v7, v8, v9}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 139
    throw v0

    .line 140
    :cond_1
    invoke-static/range {p2 .. p4}, Landroidx/compose/foundation/c1;->f(JF)J

    .line 143
    move-result-wide v20

    .line 144
    const/16 v24, 0x0

    .line 146
    const/16 v25, 0x0

    .line 148
    const/16 v22, 0x0

    .line 150
    const/16 v26, 0xd0

    .line 152
    const/16 v27, 0x0

    .line 154
    move-object/from16 v15, p1

    .line 156
    move-wide/from16 v16, p6

    .line 158
    move-wide/from16 v18, p8

    .line 160
    move-object/from16 v23, p10

    .line 162
    move-object/from16 v14, p11

    .line 164
    invoke-static/range {v14 .. v27}, Landroidx/compose/ui/graphics/drawscope/f;->lb(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/x1;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 167
    :goto_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 169
    return-object v0
.end method

.method private static final Bc(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;
    .locals 9

    .prologue
    .line 1
    invoke-interface {p2}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 4
    const/16 v7, 0x3c

    .line 6
    const/4 v8, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v6, 0x0

    .line 11
    move-object v1, p0

    .line 12
    move-object v2, p1

    .line 13
    move-object v0, p2

    .line 14
    invoke-static/range {v0 .. v8}, Landroidx/compose/ui/graphics/drawscope/f;->Q4(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    return-object p0
.end method

.method private static final Cc(Landroidx/compose/foundation/i1;Landroidx/compose/ui/draw/k;)Landroidx/compose/ui/draw/r;
    .locals 14

    .prologue
    .line 1
    iget v1, p0, Landroidx/compose/foundation/i1;->v:F

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/draw/k;->a()F

    .line 6
    move-result v2

    .line 7
    mul-float/2addr v2, v1

    .line 8
    const/4 v1, 0x0

    .line 9
    cmpl-float v2, v2, v1

    .line 11
    if-ltz v2, :cond_5

    .line 13
    invoke-virtual {p1}, Landroidx/compose/ui/draw/k;->e()J

    .line 16
    move-result-wide v2

    .line 17
    invoke-static {v2, v3}, Lo0/n;->q(J)F

    .line 20
    move-result v2

    .line 21
    cmpl-float v1, v2, v1

    .line 23
    if-lez v1, :cond_5

    .line 25
    iget v1, p0, Landroidx/compose/foundation/i1;->v:F

    .line 27
    sget-object v2, Landroidx/compose/ui/unit/i;->b:Landroidx/compose/ui/unit/i$a;

    .line 29
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-static {}, Landroidx/compose/ui/unit/i;->a()F

    .line 35
    move-result v2

    .line 36
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_0

    .line 42
    const/high16 v1, 0x3f800000    # 1.0f

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    iget v1, p0, Landroidx/compose/foundation/i1;->v:F

    .line 47
    invoke-virtual {p1}, Landroidx/compose/ui/draw/k;->a()F

    .line 50
    move-result v2

    .line 51
    mul-float/2addr v2, v1

    .line 52
    float-to-double v1, v2

    .line 53
    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D

    .line 56
    move-result-wide v1

    .line 57
    double-to-float v1, v1

    .line 58
    :goto_0
    invoke-virtual {p1}, Landroidx/compose/ui/draw/k;->e()J

    .line 61
    move-result-wide v2

    .line 62
    invoke-static {v2, v3}, Lo0/n;->q(J)F

    .line 65
    move-result v2

    .line 66
    const/4 v3, 0x2

    .line 67
    int-to-float v3, v3

    .line 68
    div-float/2addr v2, v3

    .line 69
    float-to-double v4, v2

    .line 70
    invoke-static {v4, v5}, Ljava/lang/Math;->ceil(D)D

    .line 73
    move-result-wide v4

    .line 74
    double-to-float v2, v4

    .line 75
    invoke-static {v1, v2}, Ljava/lang/Math;->min(FF)F

    .line 78
    move-result v5

    .line 79
    div-float v1, v5, v3

    .line 81
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 84
    move-result v2

    .line 85
    int-to-long v6, v2

    .line 86
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 89
    move-result v1

    .line 90
    int-to-long v1, v1

    .line 91
    const/16 v4, 0x20

    .line 93
    shl-long/2addr v6, v4

    .line 94
    const-wide v8, 0xffffffffL

    .line 99
    and-long/2addr v1, v8

    .line 100
    or-long/2addr v6, v1

    .line 101
    invoke-virtual {p1}, Landroidx/compose/ui/draw/k;->e()J

    .line 104
    move-result-wide v1

    .line 105
    shr-long/2addr v1, v4

    .line 106
    long-to-int v1, v1

    .line 107
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 110
    move-result v1

    .line 111
    sub-float/2addr v1, v5

    .line 112
    invoke-virtual {p1}, Landroidx/compose/ui/draw/k;->e()J

    .line 115
    move-result-wide v10

    .line 116
    and-long/2addr v10, v8

    .line 117
    long-to-int v2, v10

    .line 118
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 121
    move-result v2

    .line 122
    sub-float/2addr v2, v5

    .line 123
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 126
    move-result v1

    .line 127
    int-to-long v10, v1

    .line 128
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 131
    move-result v1

    .line 132
    int-to-long v1, v1

    .line 133
    shl-long/2addr v10, v4

    .line 134
    and-long/2addr v1, v8

    .line 135
    or-long v8, v10, v1

    .line 137
    mul-float/2addr v3, v5

    .line 138
    invoke-virtual {p1}, Landroidx/compose/ui/draw/k;->e()J

    .line 141
    move-result-wide v1

    .line 142
    invoke-static {v1, v2}, Lo0/n;->q(J)F

    .line 145
    move-result v1

    .line 146
    cmpl-float v1, v3, v1

    .line 148
    if-lez v1, :cond_1

    .line 150
    const/4 v1, 0x1

    .line 151
    :goto_1
    move v4, v1

    .line 152
    goto :goto_2

    .line 153
    :cond_1
    const/4 v1, 0x0

    .line 154
    goto :goto_1

    .line 155
    :goto_2
    iget-object v1, p0, Landroidx/compose/foundation/i1;->x:Landroidx/compose/ui/graphics/j5;

    .line 157
    invoke-virtual {p1}, Landroidx/compose/ui/draw/k;->e()J

    .line 160
    move-result-wide v2

    .line 161
    invoke-virtual {p1}, Landroidx/compose/ui/draw/k;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 164
    move-result-object v10

    .line 165
    invoke-interface {v1, v2, v3, v10, p1}, Landroidx/compose/ui/graphics/j5;->a(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;

    .line 168
    move-result-object v1

    .line 169
    instance-of v2, v1, Landroidx/compose/ui/graphics/y3$a;

    .line 171
    if-eqz v2, :cond_2

    .line 173
    iget-object v2, p0, Landroidx/compose/foundation/i1;->w:Landroidx/compose/ui/graphics/x1;

    .line 175
    move-object v3, v1

    .line 176
    check-cast v3, Landroidx/compose/ui/graphics/y3$a;

    .line 178
    move-object v0, p0

    .line 179
    move-object v1, p1

    .line 180
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/i1;->wc(Landroidx/compose/ui/draw/k;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/y3$a;ZF)Landroidx/compose/ui/draw/r;

    .line 183
    move-result-object v0

    .line 184
    return-object v0

    .line 185
    :cond_2
    instance-of v2, v1, Landroidx/compose/ui/graphics/y3$c;

    .line 187
    if-eqz v2, :cond_3

    .line 189
    iget-object v2, p0, Landroidx/compose/foundation/i1;->w:Landroidx/compose/ui/graphics/x1;

    .line 191
    move-object v3, v1

    .line 192
    check-cast v3, Landroidx/compose/ui/graphics/y3$c;

    .line 194
    move-object v0, p0

    .line 195
    move-object v1, p1

    .line 196
    move-wide v12, v8

    .line 197
    move v8, v4

    .line 198
    move v9, v5

    .line 199
    move-wide v4, v6

    .line 200
    move-wide v6, v12

    .line 201
    invoke-direct/range {v0 .. v9}, Landroidx/compose/foundation/i1;->zc(Landroidx/compose/ui/draw/k;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/y3$c;JJZF)Landroidx/compose/ui/draw/r;

    .line 204
    move-result-object v0

    .line 205
    return-object v0

    .line 206
    :cond_3
    instance-of v1, v1, Landroidx/compose/ui/graphics/y3$b;

    .line 208
    if-eqz v1, :cond_4

    .line 210
    iget-object v0, p0, Landroidx/compose/foundation/i1;->w:Landroidx/compose/ui/graphics/x1;

    .line 212
    move v10, v4

    .line 213
    move v11, v5

    .line 214
    move-object v4, p1

    .line 215
    move-object v5, v0

    .line 216
    invoke-static/range {v4 .. v11}, Landroidx/compose/foundation/c1;->e(Landroidx/compose/ui/draw/k;Landroidx/compose/ui/graphics/x1;JJZF)Landroidx/compose/ui/draw/r;

    .line 219
    move-result-object v0

    .line 220
    return-object v0

    .line 221
    :cond_4
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 223
    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 226
    throw v0

    .line 227
    :cond_5
    invoke-static {p1}, Landroidx/compose/foundation/c1;->d(Landroidx/compose/ui/draw/k;)Landroidx/compose/ui/draw/r;

    .line 230
    move-result-object v0

    .line 231
    return-object v0
.end method

.method public static synthetic rc(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/i1;->Bc(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic sc(Landroidx/compose/foundation/i1;Landroidx/compose/ui/draw/k;)Landroidx/compose/ui/draw/r;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/i1;->Cc(Landroidx/compose/foundation/i1;Landroidx/compose/ui/draw/k;)Landroidx/compose/ui/draw/r;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic tc(Lo0/j;Lkotlin/jvm/internal/Ref$ObjectRef;JLandroidx/compose/ui/graphics/i2;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/i1;->yc(Lo0/j;Lkotlin/jvm/internal/Ref$ObjectRef;JLandroidx/compose/ui/graphics/i2;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic uc(ZLandroidx/compose/ui/graphics/x1;JFFJJLandroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/foundation/i1;->Ac(ZLandroidx/compose/ui/graphics/x1;JFFJJLandroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic vc(Landroidx/compose/ui/graphics/y3$a;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/i1;->xc(Landroidx/compose/ui/graphics/y3$a;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final wc(Landroidx/compose/ui/draw/k;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/y3$a;ZF)Landroidx/compose/ui/draw/r;
    .locals 46

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p1

    .line 5
    move-object/from16 v4, p2

    .line 7
    if-eqz p4, :cond_0

    .line 9
    new-instance v2, Landroidx/compose/foundation/f1;

    .line 11
    move-object/from16 v3, p3

    .line 13
    invoke-direct {v2, v3, v4}, Landroidx/compose/foundation/f1;-><init>(Landroidx/compose/ui/graphics/y3$a;Landroidx/compose/ui/graphics/x1;)V

    .line 16
    invoke-virtual {v0, v2}, Landroidx/compose/ui/draw/k;->O(Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/draw/r;

    .line 19
    move-result-object v0

    .line 20
    return-object v0

    .line 21
    :cond_0
    move-object/from16 v3, p3

    .line 23
    instance-of v2, v4, Landroidx/compose/ui/graphics/l5;

    .line 25
    const/4 v5, 0x0

    .line 26
    if-eqz v2, :cond_1

    .line 28
    sget-object v2, Landroidx/compose/ui/graphics/m3;->b:Landroidx/compose/ui/graphics/m3$a;

    .line 30
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Landroidx/compose/ui/graphics/m3;->a()I

    .line 36
    move-result v2

    .line 37
    sget-object v6, Landroidx/compose/ui/graphics/i2;->b:Landroidx/compose/ui/graphics/i2$a;

    .line 39
    move-object v7, v4

    .line 40
    check-cast v7, Landroidx/compose/ui/graphics/l5;

    .line 42
    invoke-virtual {v7}, Landroidx/compose/ui/graphics/l5;->d()J

    .line 45
    move-result-wide v8

    .line 46
    const/4 v12, 0x0

    .line 47
    const/4 v13, 0x0

    .line 48
    const/high16 v10, 0x3f800000    # 1.0f

    .line 50
    const/4 v11, 0x0

    .line 51
    const/16 v14, 0xe

    .line 53
    const/4 v15, 0x0

    .line 54
    invoke-static/range {v8 .. v15}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 57
    move-result-wide v7

    .line 58
    const/4 v11, 0x0

    .line 59
    const/4 v9, 0x0

    .line 60
    const/4 v10, 0x2

    .line 61
    invoke-static/range {v6 .. v11}, Landroidx/compose/ui/graphics/i2$a;->d(Landroidx/compose/ui/graphics/i2$a;JIILjava/lang/Object;)Landroidx/compose/ui/graphics/i2;

    .line 64
    move-result-object v6

    .line 65
    move-object v14, v6

    .line 66
    :goto_0
    move v8, v2

    .line 67
    goto :goto_1

    .line 68
    :cond_1
    sget-object v2, Landroidx/compose/ui/graphics/m3;->b:Landroidx/compose/ui/graphics/m3$a;

    .line 70
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    invoke-static {}, Landroidx/compose/ui/graphics/m3;->b()I

    .line 76
    move-result v2

    .line 77
    move-object v14, v5

    .line 78
    goto :goto_0

    .line 79
    :goto_1
    invoke-virtual {v3}, Landroidx/compose/ui/graphics/y3$a;->b()Landroidx/compose/ui/graphics/d4;

    .line 82
    move-result-object v2

    .line 83
    invoke-interface {v2}, Landroidx/compose/ui/graphics/d4;->getBounds()Lo0/j;

    .line 86
    move-result-object v13

    .line 87
    iget-object v2, v1, Landroidx/compose/foundation/i1;->u:Landroidx/compose/foundation/z0;

    .line 89
    if-nez v2, :cond_2

    .line 91
    new-instance v15, Landroidx/compose/foundation/z0;

    .line 93
    const/16 v18, 0x0

    .line 95
    const/16 v19, 0x0

    .line 97
    const/16 v16, 0x0

    .line 99
    const/16 v17, 0x0

    .line 101
    const/16 v20, 0xf

    .line 103
    const/16 v21, 0x0

    .line 105
    invoke-direct/range {v15 .. v21}, Landroidx/compose/foundation/z0;-><init>(Landroidx/compose/ui/graphics/l3;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/drawscope/a;Landroidx/compose/ui/graphics/d4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 108
    iput-object v15, v1, Landroidx/compose/foundation/i1;->u:Landroidx/compose/foundation/z0;

    .line 110
    :cond_2
    iget-object v2, v1, Landroidx/compose/foundation/i1;->u:Landroidx/compose/foundation/z0;

    .line 112
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 115
    invoke-virtual {v2}, Landroidx/compose/foundation/z0;->n()Landroidx/compose/ui/graphics/d4;

    .line 118
    move-result-object v15

    .line 119
    invoke-interface {v15}, Landroidx/compose/ui/graphics/d4;->reset()V

    .line 122
    const/4 v2, 0x2

    .line 123
    invoke-static {v15, v13, v5, v2, v5}, Landroidx/compose/ui/graphics/d4;->s(Landroidx/compose/ui/graphics/d4;Lo0/j;Landroidx/compose/ui/graphics/d4$c;ILjava/lang/Object;)V

    .line 126
    invoke-virtual {v3}, Landroidx/compose/ui/graphics/y3$a;->b()Landroidx/compose/ui/graphics/d4;

    .line 129
    move-result-object v6

    .line 130
    sget-object v7, Landroidx/compose/ui/graphics/m4;->b:Landroidx/compose/ui/graphics/m4$a;

    .line 132
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 135
    invoke-static {}, Landroidx/compose/ui/graphics/m4;->a()I

    .line 138
    move-result v7

    .line 139
    invoke-interface {v15, v15, v6, v7}, Landroidx/compose/ui/graphics/d4;->V(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;I)Z

    .line 142
    new-instance v11, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 144
    invoke-direct {v11}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 147
    invoke-virtual {v13}, Lo0/j;->x()F

    .line 150
    move-result v6

    .line 151
    invoke-virtual {v13}, Lo0/j;->t()F

    .line 154
    move-result v7

    .line 155
    sub-float/2addr v6, v7

    .line 156
    float-to-double v6, v6

    .line 157
    invoke-static {v6, v7}, Ljava/lang/Math;->ceil(D)D

    .line 160
    move-result-wide v6

    .line 161
    double-to-float v6, v6

    .line 162
    float-to-int v6, v6

    .line 163
    invoke-virtual {v13}, Lo0/j;->j()F

    .line 166
    move-result v7

    .line 167
    invoke-virtual {v13}, Lo0/j;->B()F

    .line 170
    move-result v9

    .line 171
    sub-float/2addr v7, v9

    .line 172
    float-to-double v9, v7

    .line 173
    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    .line 176
    move-result-wide v9

    .line 177
    double-to-float v7, v9

    .line 178
    float-to-int v7, v7

    .line 179
    int-to-long v9, v6

    .line 180
    const/16 v16, 0x20

    .line 182
    shl-long v9, v9, v16

    .line 184
    int-to-long v6, v7

    .line 185
    const-wide v17, 0xffffffffL

    .line 190
    and-long v6, v6, v17

    .line 192
    or-long v19, v9, v6

    .line 194
    iget-object v6, v1, Landroidx/compose/foundation/i1;->u:Landroidx/compose/foundation/z0;

    .line 196
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 199
    invoke-static {v6}, Landroidx/compose/foundation/z0;->c(Landroidx/compose/foundation/z0;)Landroidx/compose/ui/graphics/l3;

    .line 202
    move-result-object v7

    .line 203
    invoke-static {v6}, Landroidx/compose/foundation/z0;->a(Landroidx/compose/foundation/z0;)Landroidx/compose/ui/graphics/z1;

    .line 206
    move-result-object v9

    .line 207
    if-eqz v7, :cond_3

    .line 209
    invoke-interface {v7}, Landroidx/compose/ui/graphics/l3;->d()I

    .line 212
    move-result v10

    .line 213
    invoke-static {v10}, Landroidx/compose/ui/graphics/m3;->f(I)Landroidx/compose/ui/graphics/m3;

    .line 216
    move-result-object v10

    .line 217
    goto :goto_2

    .line 218
    :cond_3
    move-object v10, v5

    .line 219
    :goto_2
    sget-object v12, Landroidx/compose/ui/graphics/m3;->b:Landroidx/compose/ui/graphics/m3$a;

    .line 221
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 224
    invoke-static {}, Landroidx/compose/ui/graphics/m3;->b()I

    .line 227
    move-result v12

    .line 228
    if-nez v10, :cond_4

    .line 230
    goto :goto_3

    .line 231
    :cond_4
    invoke-virtual {v10}, Landroidx/compose/ui/graphics/m3;->m()I

    .line 234
    move-result v10

    .line 235
    if-ne v10, v12, :cond_5

    .line 237
    goto :goto_5

    .line 238
    :cond_5
    :goto_3
    if-eqz v7, :cond_6

    .line 240
    invoke-interface {v7}, Landroidx/compose/ui/graphics/l3;->d()I

    .line 243
    move-result v10

    .line 244
    invoke-static {v10}, Landroidx/compose/ui/graphics/m3;->f(I)Landroidx/compose/ui/graphics/m3;

    .line 247
    move-result-object v10

    .line 248
    goto :goto_4

    .line 249
    :cond_6
    const/4 v10, 0x0

    .line 250
    :goto_4
    invoke-static {v8, v10}, Landroidx/compose/ui/graphics/m3;->h(ILjava/lang/Object;)Z

    .line 253
    move-result v10

    .line 254
    if-eqz v10, :cond_7

    .line 256
    :goto_5
    const/4 v10, 0x1

    .line 257
    goto :goto_6

    .line 258
    :cond_7
    const/4 v10, 0x0

    .line 259
    :goto_6
    if-eqz v7, :cond_9

    .line 261
    if-eqz v9, :cond_9

    .line 263
    invoke-virtual {v0}, Landroidx/compose/ui/draw/k;->e()J

    .line 266
    move-result-wide v21

    .line 267
    move-object v12, v6

    .line 268
    shr-long v5, v21, v16

    .line 270
    long-to-int v5, v5

    .line 271
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 274
    move-result v5

    .line 275
    invoke-interface {v7}, Landroidx/compose/ui/graphics/l3;->getWidth()I

    .line 278
    move-result v6

    .line 279
    int-to-float v6, v6

    .line 280
    cmpl-float v5, v5, v6

    .line 282
    if-gtz v5, :cond_a

    .line 284
    invoke-virtual {v0}, Landroidx/compose/ui/draw/k;->e()J

    .line 287
    move-result-wide v5

    .line 288
    and-long v5, v5, v17

    .line 290
    long-to-int v5, v5

    .line 291
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 294
    move-result v5

    .line 295
    invoke-interface {v7}, Landroidx/compose/ui/graphics/l3;->getHeight()I

    .line 298
    move-result v6

    .line 299
    int-to-float v6, v6

    .line 300
    cmpl-float v5, v5, v6

    .line 302
    if-gtz v5, :cond_a

    .line 304
    if-nez v10, :cond_8

    .line 306
    goto :goto_8

    .line 307
    :cond_8
    move-object v5, v11

    .line 308
    move-object v2, v12

    .line 309
    :goto_7
    move-object v11, v7

    .line 310
    move-object v12, v9

    .line 311
    goto :goto_9

    .line 312
    :cond_9
    move-object v12, v6

    .line 313
    :cond_a
    :goto_8
    shr-long v5, v19, v16

    .line 315
    long-to-int v6, v5

    .line 316
    and-long v9, v19, v17

    .line 318
    long-to-int v7, v9

    .line 319
    const/4 v9, 0x0

    .line 320
    const/4 v10, 0x0

    .line 321
    move-object v5, v11

    .line 322
    const/16 v11, 0x18

    .line 324
    move-object/from16 v21, v12

    .line 326
    const/4 v12, 0x0

    .line 327
    move-object/from16 v2, v21

    .line 329
    invoke-static/range {v6 .. v12}, Landroidx/compose/ui/graphics/n3;->b(IIIZLandroidx/compose/ui/graphics/colorspace/c;ILjava/lang/Object;)Landroidx/compose/ui/graphics/l3;

    .line 332
    move-result-object v7

    .line 333
    invoke-static {v2, v7}, Landroidx/compose/foundation/z0;->f(Landroidx/compose/foundation/z0;Landroidx/compose/ui/graphics/l3;)V

    .line 336
    invoke-static {v7}, Landroidx/compose/ui/graphics/h0;->a(Landroidx/compose/ui/graphics/l3;)Landroidx/compose/ui/graphics/z1;

    .line 339
    move-result-object v9

    .line 340
    invoke-static {v2, v9}, Landroidx/compose/foundation/z0;->d(Landroidx/compose/foundation/z0;Landroidx/compose/ui/graphics/z1;)V

    .line 343
    goto :goto_7

    .line 344
    :goto_9
    invoke-static {v2}, Landroidx/compose/foundation/z0;->b(Landroidx/compose/foundation/z0;)Landroidx/compose/ui/graphics/drawscope/a;

    .line 347
    move-result-object v6

    .line 348
    if-nez v6, :cond_b

    .line 350
    new-instance v6, Landroidx/compose/ui/graphics/drawscope/a;

    .line 352
    invoke-direct {v6}, Landroidx/compose/ui/graphics/drawscope/a;-><init>()V

    .line 355
    invoke-static {v2, v6}, Landroidx/compose/foundation/z0;->e(Landroidx/compose/foundation/z0;Landroidx/compose/ui/graphics/drawscope/a;)V

    .line 358
    :cond_b
    move-object v2, v6

    .line 359
    invoke-static/range {v19 .. v20}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 362
    move-result-wide v6

    .line 363
    invoke-virtual {v0}, Landroidx/compose/ui/draw/k;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 366
    move-result-object v8

    .line 367
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/drawscope/a;->S()Landroidx/compose/ui/graphics/drawscope/a$a;

    .line 370
    move-result-object v9

    .line 371
    invoke-virtual {v9}, Landroidx/compose/ui/graphics/drawscope/a$a;->a()Landroidx/compose/ui/unit/e;

    .line 374
    move-result-object v10

    .line 375
    move-object/from16 v35, v5

    .line 377
    invoke-virtual {v9}, Landroidx/compose/ui/graphics/drawscope/a$a;->b()Landroidx/compose/ui/unit/x;

    .line 380
    move-result-object v5

    .line 381
    move-object/from16 v36, v5

    .line 383
    invoke-virtual {v9}, Landroidx/compose/ui/graphics/drawscope/a$a;->c()Landroidx/compose/ui/graphics/z1;

    .line 386
    move-result-object v5

    .line 387
    move-object/from16 v37, v10

    .line 389
    invoke-virtual {v9}, Landroidx/compose/ui/graphics/drawscope/a$a;->d()J

    .line 392
    move-result-wide v9

    .line 393
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/drawscope/a;->S()Landroidx/compose/ui/graphics/drawscope/a$a;

    .line 396
    move-result-object v1

    .line 397
    invoke-virtual {v1, v0}, Landroidx/compose/ui/graphics/drawscope/a$a;->l(Landroidx/compose/ui/unit/e;)V

    .line 400
    invoke-virtual {v1, v8}, Landroidx/compose/ui/graphics/drawscope/a$a;->m(Landroidx/compose/ui/unit/x;)V

    .line 403
    invoke-virtual {v1, v12}, Landroidx/compose/ui/graphics/drawscope/a$a;->k(Landroidx/compose/ui/graphics/z1;)V

    .line 406
    invoke-virtual {v1, v6, v7}, Landroidx/compose/ui/graphics/drawscope/a$a;->n(J)V

    .line 409
    invoke-interface {v12}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 412
    sget-object v1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 414
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 417
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    .line 420
    move-result-wide v23

    .line 421
    sget-object v1, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 423
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 426
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->a()I

    .line 429
    move-result v32

    .line 430
    const/16 v30, 0x0

    .line 432
    const/16 v31, 0x0

    .line 434
    const-wide/16 v25, 0x0

    .line 436
    const/16 v29, 0x0

    .line 438
    const/16 v33, 0x3a

    .line 440
    const/16 v34, 0x0

    .line 442
    move-object/from16 v22, v2

    .line 444
    move-wide/from16 v27, v6

    .line 446
    invoke-static/range {v22 .. v34}, Landroidx/compose/ui/graphics/drawscope/f;->e5(Landroidx/compose/ui/graphics/drawscope/f;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 449
    invoke-virtual {v13}, Lo0/j;->t()F

    .line 452
    move-result v1

    .line 453
    neg-float v1, v1

    .line 454
    invoke-virtual {v13}, Lo0/j;->B()F

    .line 457
    move-result v6

    .line 458
    neg-float v6, v6

    .line 459
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 462
    move-result-object v7

    .line 463
    invoke-interface {v7}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 466
    move-result-object v7

    .line 467
    invoke-interface {v7, v1, v6}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 470
    :try_start_0
    invoke-virtual {v3}, Landroidx/compose/ui/graphics/y3$a;->b()Landroidx/compose/ui/graphics/d4;

    .line 473
    move-result-object v3

    .line 474
    new-instance v22, Landroidx/compose/ui/graphics/drawscope/n;

    .line 476
    const/4 v7, 0x2

    .line 477
    int-to-float v7, v7

    .line 478
    mul-float v23, p5, v7

    .line 480
    const/16 v26, 0x0

    .line 482
    const/16 v27, 0x0

    .line 484
    const/16 v28, 0x1e

    .line 486
    const/16 v29, 0x0

    .line 488
    const/16 v24, 0x0

    .line 490
    const/16 v25, 0x0

    .line 492
    invoke-direct/range {v22 .. v29}, Landroidx/compose/ui/graphics/drawscope/n;-><init>(FFIILandroidx/compose/ui/graphics/e4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_5

    .line 495
    const/4 v7, 0x0

    .line 496
    const/4 v8, 0x0

    .line 497
    move-wide/from16 v23, v9

    .line 499
    const/16 v9, 0x34

    .line 501
    const/4 v10, 0x0

    .line 502
    move-object/from16 v21, v5

    .line 504
    const/4 v5, 0x0

    .line 505
    move/from16 v43, v6

    .line 507
    move-object/from16 v25, v12

    .line 509
    move-object/from16 p4, v13

    .line 511
    move-object/from16 v40, v21

    .line 513
    move-object/from16 v6, v22

    .line 515
    move-wide/from16 v41, v23

    .line 517
    move-object/from16 v12, v35

    .line 519
    move-object/from16 v39, v36

    .line 521
    move-object/from16 v38, v37

    .line 523
    const/4 v13, 0x1

    .line 524
    :try_start_1
    invoke-static/range {v2 .. v10}, Landroidx/compose/ui/graphics/drawscope/f;->Q4(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 527
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 530
    move-result-wide v3

    .line 531
    shr-long v3, v3, v16

    .line 533
    long-to-int v3, v3

    .line 534
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 537
    move-result v3

    .line 538
    int-to-float v4, v13

    .line 539
    add-float/2addr v3, v4

    .line 540
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 543
    move-result-wide v5

    .line 544
    shr-long v5, v5, v16

    .line 546
    long-to-int v5, v5

    .line 547
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 550
    move-result v5

    .line 551
    div-float/2addr v3, v5

    .line 552
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 555
    move-result-wide v5

    .line 556
    and-long v5, v5, v17

    .line 558
    long-to-int v5, v5

    .line 559
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 562
    move-result v5

    .line 563
    add-float/2addr v5, v4

    .line 564
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 567
    move-result-wide v6

    .line 568
    and-long v6, v6, v17

    .line 570
    long-to-int v4, v6

    .line 571
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 574
    move-result v4

    .line 575
    div-float/2addr v5, v4

    .line 576
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/f;->d0()J

    .line 579
    move-result-wide v6

    .line 580
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 583
    move-result-object v13

    .line 584
    invoke-interface {v13}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 587
    move-result-wide v8

    .line 588
    invoke-interface {v13}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 591
    move-result-object v4

    .line 592
    invoke-interface {v4}, Landroidx/compose/ui/graphics/z1;->I()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 595
    :try_start_2
    invoke-interface {v13}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 598
    move-result-object v4

    .line 599
    invoke-interface {v4, v3, v5, v6, v7}, Landroidx/compose/ui/graphics/drawscope/j;->g(FFJ)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 602
    move-wide v3, v8

    .line 603
    :try_start_3
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->a()I

    .line 606
    move-result v8
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 607
    const/4 v6, 0x0

    .line 608
    const/4 v7, 0x0

    .line 609
    const/16 v9, 0x1c

    .line 611
    const/4 v10, 0x0

    .line 612
    const/4 v5, 0x0

    .line 613
    move-object/from16 v16, v14

    .line 615
    move-wide/from16 v44, v3

    .line 617
    move-object/from16 v4, p2

    .line 619
    move-object v3, v15

    .line 620
    move-wide/from16 v14, v44

    .line 622
    :try_start_4
    invoke-static/range {v2 .. v10}, Landroidx/compose/ui/graphics/drawscope/f;->Q4(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 625
    :try_start_5
    invoke-interface {v13}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 628
    move-result-object v3

    .line 629
    invoke-interface {v3}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 632
    invoke-interface {v13, v14, v15}, Landroidx/compose/ui/graphics/drawscope/d;->h(J)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 635
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 638
    move-result-object v3

    .line 639
    invoke-interface {v3}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 642
    move-result-object v3

    .line 643
    neg-float v1, v1

    .line 644
    move/from16 v4, v43

    .line 646
    neg-float v4, v4

    .line 647
    invoke-interface {v3, v1, v4}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 650
    invoke-interface/range {v25 .. v25}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 653
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/drawscope/a;->S()Landroidx/compose/ui/graphics/drawscope/a$a;

    .line 656
    move-result-object v1

    .line 657
    move-object/from16 v2, v38

    .line 659
    invoke-virtual {v1, v2}, Landroidx/compose/ui/graphics/drawscope/a$a;->l(Landroidx/compose/ui/unit/e;)V

    .line 662
    move-object/from16 v2, v39

    .line 664
    invoke-virtual {v1, v2}, Landroidx/compose/ui/graphics/drawscope/a$a;->m(Landroidx/compose/ui/unit/x;)V

    .line 667
    move-object/from16 v2, v40

    .line 669
    invoke-virtual {v1, v2}, Landroidx/compose/ui/graphics/drawscope/a$a;->k(Landroidx/compose/ui/graphics/z1;)V

    .line 672
    move-wide/from16 v2, v41

    .line 674
    invoke-virtual {v1, v2, v3}, Landroidx/compose/ui/graphics/drawscope/a$a;->n(J)V

    .line 677
    invoke-interface {v11}, Landroidx/compose/ui/graphics/l3;->b()V

    .line 680
    iput-object v11, v12, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 682
    new-instance v9, Landroidx/compose/foundation/g1;

    .line 684
    move-object/from16 v10, p4

    .line 686
    move-object v11, v12

    .line 687
    move-object/from16 v14, v16

    .line 689
    move-wide/from16 v12, v19

    .line 691
    invoke-direct/range {v9 .. v14}, Landroidx/compose/foundation/g1;-><init>(Lo0/j;Lkotlin/jvm/internal/Ref$ObjectRef;JLandroidx/compose/ui/graphics/i2;)V

    .line 694
    invoke-virtual {v0, v9}, Landroidx/compose/ui/draw/k;->O(Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/draw/r;

    .line 697
    move-result-object v0

    .line 698
    return-object v0

    .line 699
    :catchall_0
    move-exception v0

    .line 700
    move/from16 v4, v43

    .line 702
    goto :goto_c

    .line 703
    :catchall_1
    move-exception v0

    .line 704
    :goto_a
    move/from16 v4, v43

    .line 706
    goto :goto_b

    .line 707
    :catchall_2
    move-exception v0

    .line 708
    move-wide v14, v3

    .line 709
    goto :goto_a

    .line 710
    :catchall_3
    move-exception v0

    .line 711
    move-wide v14, v8

    .line 712
    goto :goto_a

    .line 713
    :goto_b
    :try_start_6
    invoke-interface {v13}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 716
    move-result-object v3

    .line 717
    invoke-interface {v3}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 720
    invoke-interface {v13, v14, v15}, Landroidx/compose/ui/graphics/drawscope/d;->h(J)V

    .line 723
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 724
    :catchall_4
    move-exception v0

    .line 725
    goto :goto_c

    .line 726
    :catchall_5
    move-exception v0

    .line 727
    move v4, v6

    .line 728
    :goto_c
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 731
    move-result-object v2

    .line 732
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 735
    move-result-object v2

    .line 736
    neg-float v1, v1

    .line 737
    neg-float v3, v4

    .line 738
    invoke-interface {v2, v1, v3}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 741
    throw v0
.end method

.method private static final xc(Landroidx/compose/ui/graphics/y3$a;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;
    .locals 9

    .prologue
    .line 1
    invoke-interface {p2}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 4
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/y3$a;->b()Landroidx/compose/ui/graphics/d4;

    .line 7
    move-result-object v1

    .line 8
    const/16 v7, 0x3c

    .line 10
    const/4 v8, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x0

    .line 15
    move-object v2, p1

    .line 16
    move-object v0, p2

    .line 17
    invoke-static/range {v0 .. v8}, Landroidx/compose/ui/graphics/drawscope/f;->Q4(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0
.end method

.method private static final yc(Lo0/j;Lkotlin/jvm/internal/Ref$ObjectRef;JLandroidx/compose/ui/graphics/i2;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;
    .locals 20

    .prologue
    .line 1
    invoke-interface/range {p5 .. p5}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 4
    invoke-virtual/range {p0 .. p0}, Lo0/j;->t()F

    .line 7
    move-result v1

    .line 8
    invoke-virtual/range {p0 .. p0}, Lo0/j;->B()F

    .line 11
    move-result v2

    .line 12
    invoke-interface/range {p5 .. p5}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0, v1, v2}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 23
    move-object/from16 v0, p1

    .line 25
    :try_start_0
    iget-object v0, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 27
    move-object v4, v0

    .line 28
    check-cast v4, Landroidx/compose/ui/graphics/l3;

    .line 30
    const/16 v16, 0x0

    .line 32
    const/16 v17, 0x0

    .line 34
    const/16 v18, 0x37a

    .line 36
    const/16 v19, 0x0

    .line 38
    const-wide/16 v5, 0x0

    .line 40
    const-wide/16 v9, 0x0

    .line 42
    const-wide/16 v11, 0x0

    .line 44
    const/4 v13, 0x0

    .line 45
    const/4 v14, 0x0

    .line 46
    move-wide/from16 v7, p2

    .line 48
    move-object/from16 v15, p4

    .line 50
    move-object/from16 v3, p5

    .line 52
    invoke-static/range {v3 .. v19}, Landroidx/compose/ui/graphics/drawscope/f;->J0(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IIILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    invoke-interface/range {p5 .. p5}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 58
    move-result-object v0

    .line 59
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 62
    move-result-object v0

    .line 63
    neg-float v1, v1

    .line 64
    neg-float v2, v2

    .line 65
    invoke-interface {v0, v1, v2}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 68
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    return-object v0

    .line 71
    :catchall_0
    move-exception v0

    .line 72
    invoke-interface/range {p5 .. p5}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 75
    move-result-object v3

    .line 76
    invoke-interface {v3}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 79
    move-result-object v3

    .line 80
    neg-float v1, v1

    .line 81
    neg-float v2, v2

    .line 82
    invoke-interface {v3, v1, v2}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 85
    throw v0
.end method

.method private final zc(Landroidx/compose/ui/draw/k;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/y3$c;JJZF)Landroidx/compose/ui/draw/r;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    invoke-virtual/range {p3 .. p3}, Landroidx/compose/ui/graphics/y3$c;->b()Lo0/l;

    .line 8
    move-result-object v2

    .line 9
    invoke-static {v2}, Lo0/m;->q(Lo0/l;)Z

    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 15
    invoke-virtual/range {p3 .. p3}, Landroidx/compose/ui/graphics/y3$c;->b()Lo0/l;

    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2}, Lo0/l;->t()J

    .line 22
    move-result-wide v10

    .line 23
    const/4 v2, 0x2

    .line 24
    int-to-float v2, v2

    .line 25
    div-float v12, p9, v2

    .line 27
    new-instance v13, Landroidx/compose/ui/graphics/drawscope/n;

    .line 29
    const/16 v8, 0x1e

    .line 31
    const/4 v9, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    const/4 v6, 0x0

    .line 35
    const/4 v7, 0x0

    .line 36
    move/from16 v3, p9

    .line 38
    move-object v2, v13

    .line 39
    invoke-direct/range {v2 .. v9}, Landroidx/compose/ui/graphics/drawscope/n;-><init>(FFIILandroidx/compose/ui/graphics/e4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 42
    new-instance v2, Landroidx/compose/foundation/d1;

    .line 44
    move-object/from16 v4, p2

    .line 46
    move/from16 v3, p8

    .line 48
    move/from16 v8, p9

    .line 50
    move-wide v5, v10

    .line 51
    move v7, v12

    .line 52
    move-wide/from16 v9, p4

    .line 54
    move-wide/from16 v11, p6

    .line 56
    invoke-direct/range {v2 .. v13}, Landroidx/compose/foundation/d1;-><init>(ZLandroidx/compose/ui/graphics/x1;JFFJJLandroidx/compose/ui/graphics/drawscope/n;)V

    .line 59
    invoke-virtual {v1, v2}, Landroidx/compose/ui/draw/k;->O(Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/draw/r;

    .line 62
    move-result-object v1

    .line 63
    return-object v1

    .line 64
    :cond_0
    move/from16 v8, p9

    .line 66
    iget-object v2, v0, Landroidx/compose/foundation/i1;->u:Landroidx/compose/foundation/z0;

    .line 68
    if-nez v2, :cond_1

    .line 70
    new-instance v9, Landroidx/compose/foundation/z0;

    .line 72
    const/16 v14, 0xf

    .line 74
    const/4 v15, 0x0

    .line 75
    const/4 v10, 0x0

    .line 76
    const/4 v11, 0x0

    .line 77
    const/4 v12, 0x0

    .line 78
    const/4 v13, 0x0

    .line 79
    invoke-direct/range {v9 .. v15}, Landroidx/compose/foundation/z0;-><init>(Landroidx/compose/ui/graphics/l3;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/drawscope/a;Landroidx/compose/ui/graphics/d4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 82
    iput-object v9, v0, Landroidx/compose/foundation/i1;->u:Landroidx/compose/foundation/z0;

    .line 84
    :cond_1
    iget-object v2, v0, Landroidx/compose/foundation/i1;->u:Landroidx/compose/foundation/z0;

    .line 86
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 89
    invoke-virtual {v2}, Landroidx/compose/foundation/z0;->n()Landroidx/compose/ui/graphics/d4;

    .line 92
    move-result-object v2

    .line 93
    invoke-virtual/range {p3 .. p3}, Landroidx/compose/ui/graphics/y3$c;->b()Lo0/l;

    .line 96
    move-result-object v3

    .line 97
    move/from16 v4, p8

    .line 99
    invoke-static {v2, v3, v8, v4}, Landroidx/compose/foundation/c1;->c(Landroidx/compose/ui/graphics/d4;Lo0/l;FZ)Landroidx/compose/ui/graphics/d4;

    .line 102
    new-instance v3, Landroidx/compose/foundation/e1;

    .line 104
    move-object/from16 v4, p2

    .line 106
    invoke-direct {v3, v2, v4}, Landroidx/compose/foundation/e1;-><init>(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;)V

    .line 109
    invoke-virtual {v1, v3}, Landroidx/compose/ui/draw/k;->O(Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/draw/r;

    .line 112
    move-result-object v1

    .line 113
    return-object v1
.end method


# virtual methods
.method public final Dc()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/i1;->v:F

    .line 3
    return v0
.end method

.method public final Ec(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/i1;->v:F

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iput p1, p0, Landroidx/compose/foundation/i1;->v:F

    .line 11
    iget-object p1, p0, Landroidx/compose/foundation/i1;->y:Landroidx/compose/ui/draw/i;

    .line 13
    invoke-interface {p1}, Landroidx/compose/ui/draw/i;->d9()V

    .line 16
    :cond_0
    return-void
.end method

.method public Ib()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/i1;->s:Z

    .line 3
    return v0
.end method

.method public final Y4(Landroidx/compose/ui/graphics/j5;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/i1;->x:Landroidx/compose/ui/graphics/j5;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iput-object p1, p0, Landroidx/compose/foundation/i1;->x:Landroidx/compose/ui/graphics/j5;

    .line 11
    iget-object p1, p0, Landroidx/compose/foundation/i1;->y:Landroidx/compose/ui/draw/i;

    .line 13
    invoke-interface {p1}, Landroidx/compose/ui/draw/i;->d9()V

    .line 16
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->i1()V

    .line 23
    :cond_0
    return-void
.end method

.method public final g9(Landroidx/compose/ui/graphics/x1;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/i1;->w:Landroidx/compose/ui/graphics/x1;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iput-object p1, p0, Landroidx/compose/foundation/i1;->w:Landroidx/compose/ui/graphics/x1;

    .line 11
    iget-object p1, p0, Landroidx/compose/foundation/i1;->y:Landroidx/compose/ui/draw/i;

    .line 13
    invoke-interface {p1}, Landroidx/compose/ui/draw/i;->d9()V

    .line 16
    :cond_0
    return-void
.end method

.method public q6()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/i1;->t:Z

    .line 3
    return v0
.end method

.method public final u0()Landroidx/compose/ui/graphics/x1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/i1;->w:Landroidx/compose/ui/graphics/x1;

    .line 3
    return-object v0
.end method

.method public w0(Landroidx/compose/ui/semantics/k0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/i1;->x:Landroidx/compose/ui/graphics/j5;

    .line 3
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->Z1(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/graphics/j5;)V

    .line 6
    return-void
.end method

.method public final w4()Landroidx/compose/ui/graphics/j5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/i1;->x:Landroidx/compose/ui/graphics/j5;

    .line 3
    return-object v0
.end method
