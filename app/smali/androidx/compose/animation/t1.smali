.class public final Landroidx/compose/animation/t1;
.super Landroidx/compose/ui/g0$d;
.source "SharedContentNode.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f;
.implements Landroidx/compose/ui/node/t;
.implements Landroidx/compose/ui/modifier/j;
.implements Landroidx/compose/ui/node/s1;
.implements Landroidx/compose/animation/x;
.implements Landroidx/compose/ui/node/h;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSharedContentNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedContentNode.kt\nandroidx/compose/animation/SharedBoundsNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffset\n+ 4 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachineKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 9 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,565:1\n1#2:566\n61#3,3:567\n33#4,4:570\n33#4,4:598\n33#4,4:602\n33#4,4:606\n71#5:574\n65#5:575\n73#5:578\n69#5:579\n60#6:576\n70#6:580\n80#6:583\n80#6:585\n85#6:588\n90#6:591\n85#6:594\n90#6:597\n22#7:577\n26#7:581\n30#8:582\n30#8:584\n61#9:586\n54#9:587\n63#9:589\n59#9:590\n61#9:592\n54#9:593\n63#9:595\n59#9:596\n127#10:610\n*S KotlinDebug\n*F\n+ 1 SharedContentNode.kt\nandroidx/compose/animation/SharedBoundsNode\n*L\n249#1:567,3\n338#1:570,4\n421#1:598,4\n433#1:602,4\n474#1:606,4\n348#1:574\n348#1:575\n348#1:578\n348#1:579\n348#1:576\n348#1:580\n358#1:583\n361#1:585\n353#1:588\n353#1:591\n413#1:594\n413#1:597\n348#1:577\n349#1:581\n358#1:582\n361#1:584\n353#1:586\n353#1:587\n353#1:589\n353#1:590\n413#1:592\n413#1:593\n413#1:595\n413#1:596\n494#1:610\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00d6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0016\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J#\u0010\u0017\u001a\u00020\u000f*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001b\u0010\u001b\u001a\u00020\u001a*\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ-\u0010#\u001a\u00020\u000f*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0008\u0010 \u001a\u0004\u0018\u00010\u00152\u0006\u0010\"\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010\'\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%H\u0002\u00a2\u0006\u0004\u0008\'\u0010(J\u0019\u0010*\u001a\u0004\u0018\u00010\u00152\u0006\u0010)\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008*\u0010+J\u000f\u0010,\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008,\u0010\u0011J\u000f\u0010-\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008-\u0010\u0011J\u000f\u0010.\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008.\u0010\u0011J#\u00103\u001a\u00020\u001a*\u00020\u00192\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0016\u00a2\u0006\u0004\u00083\u00104J+\u00107\u001a\u00020\u000f*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u00106\u001a\u0002052\u0006\u0010\u0016\u001a\u00020\u0015H\u0000\u00a2\u0006\u0004\u00087\u00108J\u0017\u0010<\u001a\u00020;2\u0006\u0010:\u001a\u000209H\u0016\u00a2\u0006\u0004\u0008<\u0010=J#\u0010?\u001a\u00020\u001a*\u00020>2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0016\u00a2\u0006\u0004\u0008?\u0010@J\u0013\u0010A\u001a\u00020\u000f*\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008A\u0010BJ\u000f\u0010C\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008C\u0010\u0011R\u0018\u0010F\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008D\u0010ER\u0016\u0010I\u001a\u00020;8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008G\u0010HR*\u0010P\u001a\u00020\u00082\u0006\u0010J\u001a\u00020\u00088\u0006@@X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008K\u0010L\u001a\u0004\u0008M\u0010N\"\u0004\u0008O\u0010\u000bR(\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0008\u0010J\u001a\u0004\u0018\u00010\u001e8\u0002@BX\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008Q\u0010R\"\u0004\u0008S\u0010TR\u001a\u0010Z\u001a\u00020U8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008V\u0010W\u001a\u0004\u0008X\u0010YR\u0018\u0010^\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\\\u0010]R\u0018\u0010b\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008`\u0010aR\u0018\u0010e\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008c\u0010dR\u0018\u0010i\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008g\u0010hR\u0018\u0010m\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008k\u0010lR\u0014\u0010o\u001a\u00020\u000c8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008n\u0010\u000eR\u0014\u0010q\u001a\u00020\u000c8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008p\u0010\u000eR\u0014\u0010u\u001a\u00020r8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008s\u0010tR\u0014\u0010y\u001a\u00020v8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008w\u0010xR\u0016\u0010|\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008z\u0010{\u00a8\u0006}"
    }
    d2 = {
        "Landroidx/compose/animation/t1;",
        "Landroidx/compose/ui/layout/f;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/node/t;",
        "Landroidx/compose/ui/modifier/j;",
        "Landroidx/compose/ui/node/s1;",
        "Landroidx/compose/animation/x;",
        "Landroidx/compose/ui/node/h;",
        "Landroidx/compose/animation/x1;",
        "state",
        "<init>",
        "(Landroidx/compose/animation/x1;)V",
        "Landroidx/compose/ui/layout/j0;",
        "zc",
        "()Landroidx/compose/ui/layout/j0;",
        "",
        "Cc",
        "()V",
        "Landroidx/compose/ui/layout/t2$a;",
        "Landroidx/compose/ui/layout/t2;",
        "placeable",
        "Lo0/j;",
        "currentBounds",
        "pc",
        "(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;Lo0/j;)V",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/g1;",
        "oc",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;)Landroidx/compose/ui/layout/g1;",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "Landroidx/compose/ui/graphics/layer/c;",
        "layer",
        "bounds",
        "Landroidx/compose/animation/e1;",
        "visualDebugConfig",
        "tc",
        "(Landroidx/compose/ui/graphics/drawscope/c;Landroidx/compose/ui/graphics/layer/c;Lo0/j;Landroidx/compose/animation/e1;)V",
        "Landroidx/compose/ui/text/font/y$b;",
        "fontFamilyResolver",
        "Dc",
        "(Landroidx/compose/ui/text/font/y$b;)V",
        "targetBoundsBeforeDisposed",
        "F2",
        "(Lo0/j;)Lo0/j;",
        "Pb",
        "Qb",
        "Rb",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "i",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "Landroidx/compose/animation/x2;",
        "targetData",
        "qc",
        "(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;Landroidx/compose/animation/x2;Lo0/j;)V",
        "Landroidx/compose/ui/unit/v;",
        "lookaheadSize",
        "",
        "T8",
        "(J)Z",
        "Landroidx/compose/ui/layout/h;",
        "b3",
        "(Landroidx/compose/ui/layout/h;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "S",
        "(Landroidx/compose/ui/graphics/drawscope/c;)V",
        "X7",
        "p",
        "Lo0/j;",
        "boundsBeforeDetached",
        "q",
        "Z",
        "isPlaced",
        "value",
        "r",
        "Landroidx/compose/animation/x1;",
        "yc",
        "()Landroidx/compose/animation/x1;",
        "Bc",
        "sharedElementEntry",
        "s",
        "Landroidx/compose/ui/graphics/layer/c;",
        "Ac",
        "(Landroidx/compose/ui/graphics/layer/c;)V",
        "Landroidx/compose/ui/modifier/i;",
        "t",
        "Landroidx/compose/ui/modifier/i;",
        "V1",
        "()Landroidx/compose/ui/modifier/i;",
        "providedValues",
        "Landroidx/compose/ui/text/o4;",
        "u",
        "Landroidx/compose/ui/text/o4;",
        "textMeasurer",
        "Landroidx/compose/animation/g1;",
        "v",
        "Landroidx/compose/animation/g1;",
        "lookaheadAnimationVisualDebugHelper",
        "w",
        "Landroidx/compose/ui/text/font/y$b;",
        "currentResolver",
        "Landroidx/compose/ui/unit/e;",
        "x",
        "Landroidx/compose/ui/unit/e;",
        "currentDensity",
        "Landroidx/compose/ui/unit/x;",
        "y",
        "Landroidx/compose/ui/unit/x;",
        "currentLayoutDirection",
        "uc",
        "approachCoordinates",
        "wc",
        "rootCoords",
        "Landroidx/compose/animation/t;",
        "vc",
        "()Landroidx/compose/animation/t;",
        "boundsAnimation",
        "Landroidx/compose/animation/w1;",
        "xc",
        "()Landroidx/compose/animation/w1;",
        "sharedElement",
        "ga",
        "()Lo0/j;",
        "lastBoundsInSharedTransitionScope",
        "animation"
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
        "SMAP\nSharedContentNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedContentNode.kt\nandroidx/compose/animation/SharedBoundsNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffset\n+ 4 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachineKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 9 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,565:1\n1#2:566\n61#3,3:567\n33#4,4:570\n33#4,4:598\n33#4,4:602\n33#4,4:606\n71#5:574\n65#5:575\n73#5:578\n69#5:579\n60#6:576\n70#6:580\n80#6:583\n80#6:585\n85#6:588\n90#6:591\n85#6:594\n90#6:597\n22#7:577\n26#7:581\n30#8:582\n30#8:584\n61#9:586\n54#9:587\n63#9:589\n59#9:590\n61#9:592\n54#9:593\n63#9:595\n59#9:596\n127#10:610\n*S KotlinDebug\n*F\n+ 1 SharedContentNode.kt\nandroidx/compose/animation/SharedBoundsNode\n*L\n249#1:567,3\n338#1:570,4\n421#1:598,4\n433#1:602,4\n474#1:606,4\n348#1:574\n348#1:575\n348#1:578\n348#1:579\n348#1:576\n348#1:580\n358#1:583\n361#1:585\n353#1:588\n353#1:591\n413#1:594\n413#1:597\n348#1:577\n349#1:581\n358#1:582\n361#1:584\n353#1:586\n353#1:587\n353#1:589\n353#1:590\n413#1:592\n413#1:593\n413#1:595\n413#1:596\n494#1:610\n*E\n"
    }
.end annotation


# static fields
.field public static final z:I = 0x8


# instance fields
.field private p:Lo0/j;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private q:Z

.field private r:Landroidx/compose/animation/x1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private s:Landroidx/compose/ui/graphics/layer/c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final t:Landroidx/compose/ui/modifier/i;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private u:Landroidx/compose/ui/text/o4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private v:Landroidx/compose/animation/g1;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private w:Landroidx/compose/ui/text/font/y$b;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private x:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private y:Landroidx/compose/ui/unit/x;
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

.method public constructor <init>(Landroidx/compose/animation/x1;)V
    .locals 2
    .param p1    # Landroidx/compose/animation/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 6
    invoke-virtual {p1}, Landroidx/compose/animation/x1;->g()Landroidx/compose/ui/graphics/layer/c;

    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Landroidx/compose/animation/t1;->s:Landroidx/compose/ui/graphics/layer/c;

    .line 12
    invoke-static {}, Landroidx/compose/animation/v1;->a()Landroidx/compose/ui/modifier/p;

    .line 15
    move-result-object v0

    .line 16
    new-instance v1, Lkotlin/Pair;

    .line 18
    invoke-direct {v1, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 21
    invoke-static {v1}, Landroidx/compose/ui/modifier/k;->d(Lkotlin/Pair;)Landroidx/compose/ui/modifier/i;

    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Landroidx/compose/animation/t1;->t:Landroidx/compose/ui/modifier/i;

    .line 27
    return-void
.end method

.method private final Ac(Landroidx/compose/ui/graphics/layer/c;)V
    .locals 2

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    iget-object v0, p0, Landroidx/compose/animation/t1;->s:Landroidx/compose/ui/graphics/layer/c;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1}, Landroidx/compose/ui/node/z1;->q0()Landroidx/compose/ui/graphics/f3;

    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v1, v0}, Landroidx/compose/ui/graphics/f3;->c(Landroidx/compose/ui/graphics/layer/c;)V

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 21
    invoke-virtual {v0, p1}, Landroidx/compose/animation/x1;->A(Landroidx/compose/ui/graphics/layer/c;)V

    .line 24
    :cond_1
    :goto_0
    iput-object p1, p0, Landroidx/compose/animation/t1;->s:Landroidx/compose/ui/graphics/layer/c;

    .line 26
    return-void
.end method

.method private final Cc()V
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/animation/v1;->a()Landroidx/compose/ui/modifier/p;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 7
    invoke-interface {p0, v0, v1}, Landroidx/compose/ui/modifier/j;->P9(Landroidx/compose/ui/modifier/c;Ljava/lang/Object;)V

    .line 10
    iget-object v0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 12
    invoke-static {}, Landroidx/compose/animation/v1;->a()Landroidx/compose/ui/modifier/p;

    .line 15
    move-result-object v1

    .line 16
    invoke-interface {p0, v1}, Landroidx/compose/ui/modifier/j;->L(Landroidx/compose/ui/modifier/c;)Ljava/lang/Object;

    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Landroidx/compose/animation/x1;

    .line 22
    invoke-virtual {v0, v1}, Landroidx/compose/animation/x1;->C(Landroidx/compose/animation/x1;)V

    .line 25
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 28
    move-result-object v0

    .line 29
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->q0()Landroidx/compose/ui/graphics/f3;

    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v0}, Landroidx/compose/ui/graphics/f3;->b()Landroidx/compose/ui/graphics/layer/c;

    .line 36
    move-result-object v0

    .line 37
    invoke-direct {p0, v0}, Landroidx/compose/animation/t1;->Ac(Landroidx/compose/ui/graphics/layer/c;)V

    .line 40
    const/4 v0, 0x0

    .line 41
    iput-boolean v0, p0, Landroidx/compose/animation/t1;->q:Z

    .line 43
    iget-object v0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 45
    invoke-virtual {v0, p0}, Landroidx/compose/animation/x1;->y(Landroidx/compose/animation/x;)V

    .line 48
    return-void
.end method

.method private final Dc(Landroidx/compose/ui/text/font/y$b;)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t1;->u:Landroidx/compose/ui/text/o4;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/compose/animation/t1;->w:Landroidx/compose/ui/text/font/y$b;

    .line 7
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    :goto_0
    new-instance v1, Landroidx/compose/ui/text/o4;

    .line 17
    iget-object v3, p0, Landroidx/compose/animation/t1;->x:Landroidx/compose/ui/unit/e;

    .line 19
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 22
    iget-object v4, p0, Landroidx/compose/animation/t1;->y:Landroidx/compose/ui/unit/x;

    .line 24
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 27
    const/16 v6, 0x8

    .line 29
    const/4 v7, 0x0

    .line 30
    const/4 v5, 0x0

    .line 31
    move-object v2, p1

    .line 32
    invoke-direct/range {v1 .. v7}, Landroidx/compose/ui/text/o4;-><init>(Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 35
    iput-object v1, p0, Landroidx/compose/animation/t1;->u:Landroidx/compose/ui/text/o4;

    .line 37
    iput-object v2, p0, Landroidx/compose/animation/t1;->w:Landroidx/compose/ui/text/font/y$b;

    .line 39
    return-void
.end method

.method public static synthetic gc(Lo0/j;Lo0/j;)Landroidx/compose/animation/core/z0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/animation/t1;->rc(Lo0/j;Lo0/j;)Landroidx/compose/animation/core/z0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic hc(Lo0/j;Lo0/j;)Landroidx/compose/animation/core/z0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/animation/t1;->sc(Lo0/j;Lo0/j;)Landroidx/compose/animation/core/z0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic ic(Landroidx/compose/animation/t1;Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;Lo0/j;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/animation/t1;->pc(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;Lo0/j;)V

    .line 4
    return-void
.end method

.method public static final synthetic jc(Landroidx/compose/animation/t1;)Landroidx/compose/animation/g1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/animation/t1;->v:Landroidx/compose/animation/g1;

    .line 3
    return-object p0
.end method

.method public static final kc(Landroidx/compose/animation/t1;)Landroidx/compose/animation/w1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final synthetic lc(Landroidx/compose/animation/t1;)Landroidx/compose/ui/text/o4;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/animation/t1;->u:Landroidx/compose/ui/text/o4;

    .line 3
    return-object p0
.end method

.method public static final synthetic mc(Landroidx/compose/animation/t1;Lo0/j;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/t1;->p:Lo0/j;

    .line 3
    return-void
.end method

.method public static final synthetic nc(Landroidx/compose/animation/t1;Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/animation/t1;->q:Z

    .line 3
    return-void
.end method

.method private final oc(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;)Landroidx/compose/ui/layout/g1;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 5
    invoke-virtual {v1}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroidx/compose/animation/w1;->m()Landroidx/compose/animation/g2$a;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroidx/compose/animation/g2$a;->d()Z

    .line 16
    move-result v1

    .line 17
    const-wide v2, 0xffffffffL

    .line 22
    const/16 v4, 0x20

    .line 24
    if-eqz v1, :cond_0

    .line 26
    iget-object v1, v0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 28
    invoke-virtual {v1}, Landroidx/compose/animation/x1;->i()Landroidx/compose/animation/b2$b;

    .line 31
    move-result-object v1

    .line 32
    invoke-direct {v0}, Landroidx/compose/animation/t1;->zc()Landroidx/compose/ui/layout/j0;

    .line 35
    move-result-object v5

    .line 36
    invoke-interface {v5}, Landroidx/compose/ui/layout/j0;->b()J

    .line 39
    move-result-wide v5

    .line 40
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 43
    move-result v7

    .line 44
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 47
    move-result v8

    .line 48
    int-to-long v9, v7

    .line 49
    shl-long/2addr v9, v4

    .line 50
    int-to-long v7, v8

    .line 51
    and-long/2addr v7, v2

    .line 52
    or-long/2addr v7, v9

    .line 53
    invoke-interface {v1, v5, v6, v7, v8}, Landroidx/compose/animation/b2$b;->a(JJ)J

    .line 56
    move-result-wide v5

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 61
    move-result v1

    .line 62
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 65
    move-result v5

    .line 66
    int-to-long v6, v1

    .line 67
    shl-long/2addr v6, v4

    .line 68
    int-to-long v8, v5

    .line 69
    and-long/2addr v8, v2

    .line 70
    or-long v5, v6, v8

    .line 72
    :goto_0
    shr-long v7, v5, v4

    .line 74
    long-to-int v10, v7

    .line 75
    and-long v1, v5, v2

    .line 77
    long-to-int v11, v1

    .line 78
    new-instance v13, Landroidx/compose/animation/t1$a;

    .line 80
    move-object/from16 v1, p2

    .line 82
    invoke-direct {v13, v0, v1}, Landroidx/compose/animation/t1$a;-><init>(Landroidx/compose/animation/t1;Landroidx/compose/ui/layout/t2;)V

    .line 85
    const/4 v15, 0x0

    .line 86
    const/4 v12, 0x0

    .line 87
    const/4 v14, 0x4

    .line 88
    move-object/from16 v9, p1

    .line 90
    invoke-static/range {v9 .. v15}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 93
    move-result-object v1

    .line 94
    return-object v1
.end method

.method private final pc(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;Lo0/j;)V
    .locals 19

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 5
    invoke-virtual {v1}, Landroidx/compose/animation/x1;->d()Landroidx/compose/animation/t;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroidx/compose/animation/t;->h()Z

    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_1

    .line 15
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/layout/t2$a;->X()Landroidx/compose/ui/layout/j0;

    .line 18
    move-result-object v1

    .line 19
    if-eqz v1, :cond_0

    .line 21
    invoke-direct {v0}, Landroidx/compose/animation/t1;->wc()Landroidx/compose/ui/layout/j0;

    .line 24
    move-result-object v2

    .line 25
    sget-object v3, Lo0/g;->b:Lo0/g$a;

    .line 27
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Lo0/g;->c()J

    .line 33
    move-result-wide v3

    .line 34
    invoke-interface {v2, v1, v3, v4}, Landroidx/compose/ui/layout/j0;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 37
    move-result-wide v1

    .line 38
    invoke-virtual/range {p3 .. p3}, Lo0/j;->E()J

    .line 41
    move-result-wide v3

    .line 42
    invoke-static {v3, v4, v1, v2}, Lo0/g;->v(JJ)J

    .line 45
    move-result-wide v1

    .line 46
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/s;->g(J)J

    .line 49
    move-result-wide v1

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    sget-object v1, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 53
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 59
    move-result-wide v1

    .line 60
    :goto_0
    const/16 v3, 0x20

    .line 62
    shr-long v3, v1, v3

    .line 64
    long-to-int v7, v3

    .line 65
    const-wide v3, 0xffffffffL

    .line 70
    and-long/2addr v1, v3

    .line 71
    long-to-int v8, v1

    .line 72
    const/4 v10, 0x4

    .line 73
    const/4 v11, 0x0

    .line 74
    const/4 v9, 0x0

    .line 75
    move-object/from16 v5, p1

    .line 77
    move-object/from16 v6, p2

    .line 79
    invoke-static/range {v5 .. v11}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 82
    return-void

    .line 83
    :cond_1
    const/16 v17, 0x4

    .line 85
    const/16 v18, 0x0

    .line 87
    const/4 v14, 0x0

    .line 88
    const/4 v15, 0x0

    .line 89
    const/16 v16, 0x0

    .line 91
    move-object/from16 v12, p1

    .line 93
    move-object/from16 v13, p2

    .line 95
    invoke-static/range {v12 .. v18}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 98
    return-void
.end method

.method private static final rc(Lo0/j;Lo0/j;)Landroidx/compose/animation/core/z0;
    .locals 2

    .prologue
    .line 1
    sget-object p0, Lo0/j;->e:Lo0/j$a;

    .line 3
    invoke-static {p0}, Landroidx/compose/animation/core/l5;->h(Lo0/j$a;)Lo0/j;

    .line 6
    move-result-object p0

    .line 7
    const/4 p1, 0x3

    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {v1, v1, p0, p1, v0}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method private static final sc(Lo0/j;Lo0/j;)Landroidx/compose/animation/core/z0;
    .locals 2

    .prologue
    .line 1
    sget-object p0, Lo0/j;->e:Lo0/j$a;

    .line 3
    invoke-static {p0}, Landroidx/compose/animation/core/l5;->h(Lo0/j$a;)Lo0/j;

    .line 6
    move-result-object p0

    .line 7
    const/4 p1, 0x3

    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {v1, v1, p0, p1, v0}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method private final tc(Landroidx/compose/ui/graphics/drawscope/c;Landroidx/compose/ui/graphics/layer/c;Lo0/j;Landroidx/compose/animation/e1;)V
    .locals 16

    .prologue
    .line 1
    move-object/from16 v2, p0

    .line 3
    iget-object v0, v2, Landroidx/compose/animation/t1;->v:Landroidx/compose/animation/g1;

    .line 5
    if-nez v0, :cond_0

    .line 7
    new-instance v0, Landroidx/compose/animation/g1;

    .line 9
    invoke-direct {v0}, Landroidx/compose/animation/g1;-><init>()V

    .line 12
    iput-object v0, v2, Landroidx/compose/animation/t1;->v:Landroidx/compose/animation/g1;

    .line 14
    :cond_0
    iget-object v0, v2, Landroidx/compose/animation/t1;->x:Landroidx/compose/ui/unit/e;

    .line 16
    if-nez v0, :cond_1

    .line 18
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 21
    move-result-object v0

    .line 22
    invoke-static {v2, v0}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Landroidx/compose/ui/unit/e;

    .line 28
    iput-object v0, v2, Landroidx/compose/animation/t1;->x:Landroidx/compose/ui/unit/e;

    .line 30
    invoke-static {}, Landroidx/compose/ui/platform/o1;->u()Landroidx/compose/runtime/g6;

    .line 33
    move-result-object v0

    .line 34
    invoke-static {v2, v0}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Landroidx/compose/ui/unit/x;

    .line 40
    iput-object v0, v2, Landroidx/compose/animation/t1;->y:Landroidx/compose/ui/unit/x;

    .line 42
    :cond_1
    invoke-static {}, Landroidx/compose/animation/d0;->a()Landroidx/compose/runtime/g6;

    .line 45
    move-result-object v0

    .line 46
    invoke-static {v2, v0}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Landroidx/compose/ui/graphics/h2;

    .line 52
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 55
    move-result-wide v7

    .line 56
    const-wide/high16 v0, 0x4004000000000000L    # 2.5

    .line 58
    double-to-float v0, v0

    .line 59
    move-object/from16 v1, p1

    .line 61
    invoke-interface {v1, v0}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 64
    move-result v4

    .line 65
    iget-object v0, v2, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 67
    invoke-virtual {v0}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->m()Landroidx/compose/animation/g2$a;

    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v0}, Landroidx/compose/animation/g2$a;->e()Landroidx/compose/animation/x2;

    .line 78
    move-result-object v5

    .line 79
    invoke-static {}, Landroidx/compose/ui/platform/o1;->o()Landroidx/compose/runtime/g6;

    .line 82
    move-result-object v0

    .line 83
    invoke-static {v2, v0}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 86
    move-result-object v0

    .line 87
    check-cast v0, Landroidx/compose/ui/text/font/y$b;

    .line 89
    invoke-direct {v2, v0}, Landroidx/compose/animation/t1;->Dc(Landroidx/compose/ui/text/font/y$b;)V

    .line 92
    new-instance v13, Landroidx/compose/animation/t1$c;

    .line 94
    move-object/from16 v6, p3

    .line 96
    move-object/from16 v3, p4

    .line 98
    move-object v0, v13

    .line 99
    invoke-direct/range {v0 .. v8}, Landroidx/compose/animation/t1$c;-><init>(Landroidx/compose/ui/graphics/drawscope/c;Landroidx/compose/animation/t1;Landroidx/compose/animation/e1;FLandroidx/compose/animation/x2;Lo0/j;J)V

    .line 102
    const/4 v15, 0x0

    .line 103
    const-wide/16 v11, 0x0

    .line 105
    const/4 v14, 0x1

    .line 106
    move-object/from16 v9, p1

    .line 108
    move-object/from16 v10, p2

    .line 110
    invoke-static/range {v9 .. v15}, Landroidx/compose/ui/graphics/drawscope/f;->G5(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/layer/c;JLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 113
    return-void
.end method

.method private final uc()Landroidx/compose/ui/layout/j0;
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->x(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/layout/j0;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private final vc()Landroidx/compose/animation/t;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/x1;->d()Landroidx/compose/animation/t;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private final wc()Landroidx/compose/ui/layout/j0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->l()Landroidx/compose/animation/c2;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/compose/animation/c2;->n()Landroidx/compose/ui/layout/j0;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method private final xc()Landroidx/compose/animation/w1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private final zc()Landroidx/compose/ui/layout/j0;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->l()Landroidx/compose/animation/c2;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {p0}, Landroidx/compose/ui/node/k;->x(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/layout/j0;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Landroidx/compose/animation/c2;->O(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/layout/j0;

    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method


# virtual methods
.method public final Bc(Landroidx/compose/animation/x1;)V
    .locals 2
    .param p1    # Landroidx/compose/animation/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, v1}, Landroidx/compose/animation/x1;->v(Z)V

    .line 15
    iput-object p1, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 17
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 20
    move-result v0

    .line 21
    invoke-virtual {p1, v0}, Landroidx/compose/animation/x1;->v(Z)V

    .line 24
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_0

    .line 30
    invoke-direct {p0}, Landroidx/compose/animation/t1;->Cc()V

    .line 33
    :cond_0
    return-void
.end method

.method public F2(Lo0/j;)Lo0/j;
    .locals 1
    .param p1    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/animation/x1;->c(Lo0/j;)Lo0/j;

    .line 6
    const/4 p1, 0x0

    .line 7
    return-object p1
.end method

.method public Pb()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->k()Lkotlin/jvm/functions/Function0;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {p0, v0}, Landroidx/compose/ui/node/t1;->a(Landroidx/compose/ui/g0$d;Lkotlin/jvm/functions/Function0;)V

    .line 14
    invoke-direct {p0}, Landroidx/compose/animation/t1;->Cc()V

    .line 17
    iget-object v0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-virtual {v0, v1}, Landroidx/compose/animation/x1;->v(Z)V

    .line 23
    return-void
.end method

.method public Qb()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->l()Landroidx/compose/animation/c2;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/compose/animation/c2;->l()Landroidx/compose/ui/layout/j0;

    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_1

    .line 18
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 24
    iget-boolean v2, p0, Landroidx/compose/animation/t1;->q:Z

    .line 26
    if-eqz v2, :cond_0

    .line 28
    invoke-static {p0}, Landroidx/compose/ui/node/k;->x(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/layout/j0;

    .line 31
    move-result-object v2

    .line 32
    invoke-static {v2}, Landroidx/compose/ui/layout/k0;->h(Landroidx/compose/ui/layout/j0;)J

    .line 35
    move-result-wide v2

    .line 36
    invoke-static {v0}, Landroidx/compose/ui/layout/k0;->h(Landroidx/compose/ui/layout/j0;)J

    .line 39
    move-result-wide v4

    .line 40
    invoke-static {v2, v3, v4, v5}, Lo0/g;->v(JJ)J

    .line 43
    move-result-wide v2

    .line 44
    invoke-static {p0}, Landroidx/compose/ui/node/k;->x(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/layout/j0;

    .line 47
    move-result-object v0

    .line 48
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->b()J

    .line 51
    move-result-wide v4

    .line 52
    invoke-static {v4, v5}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 55
    move-result-wide v4

    .line 56
    invoke-static {v2, v3, v4, v5}, Lo0/k;->c(JJ)Lo0/j;

    .line 59
    move-result-object v0

    .line 60
    goto :goto_0

    .line 61
    :cond_0
    move-object v0, v1

    .line 62
    :goto_0
    iput-object v0, p0, Landroidx/compose/animation/t1;->p:Lo0/j;

    .line 64
    :cond_1
    invoke-direct {p0, v1}, Landroidx/compose/animation/t1;->Ac(Landroidx/compose/ui/graphics/layer/c;)V

    .line 67
    iget-object v0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 69
    invoke-virtual {v0, v1}, Landroidx/compose/animation/x1;->C(Landroidx/compose/animation/x1;)V

    .line 72
    iget-object v0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 74
    invoke-virtual {v0, v1}, Landroidx/compose/animation/x1;->y(Landroidx/compose/animation/x;)V

    .line 77
    iget-object v0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 79
    const/4 v1, 0x0

    .line 80
    invoke-virtual {v0, v1}, Landroidx/compose/animation/x1;->v(Z)V

    .line 83
    iput-boolean v1, p0, Landroidx/compose/animation/t1;->q:Z

    .line 85
    return-void
.end method

.method public Rb()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/compose/animation/t1;->p:Lo0/j;

    .line 4
    iget-object v0, p0, Landroidx/compose/animation/t1;->s:Landroidx/compose/ui/graphics/layer/c;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v1}, Landroidx/compose/ui/node/z1;->q0()Landroidx/compose/ui/graphics/f3;

    .line 15
    move-result-object v1

    .line 16
    invoke-interface {v1, v0}, Landroidx/compose/ui/graphics/f3;->c(Landroidx/compose/ui/graphics/layer/c;)V

    .line 19
    :cond_0
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->q0()Landroidx/compose/ui/graphics/f3;

    .line 26
    move-result-object v0

    .line 27
    invoke-interface {v0}, Landroidx/compose/ui/graphics/f3;->b()Landroidx/compose/ui/graphics/layer/c;

    .line 30
    move-result-object v0

    .line 31
    invoke-direct {p0, v0}, Landroidx/compose/animation/t1;->Ac(Landroidx/compose/ui/graphics/layer/c;)V

    .line 34
    return-void
.end method

.method public S(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 10
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->m()Landroidx/compose/animation/g2$a;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Landroidx/compose/animation/g2$a;->c()Lo0/j;

    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 17
    invoke-virtual {v2}, Landroidx/compose/animation/x1;->o()Z

    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_0

    .line 23
    if-eqz v1, :cond_0

    .line 25
    iget-object v3, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 27
    invoke-virtual {v3}, Landroidx/compose/animation/x1;->h()Landroidx/compose/animation/b2$a;

    .line 30
    move-result-object v3

    .line 31
    iget-object v4, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 33
    invoke-virtual {v4}, Landroidx/compose/animation/x1;->s()Landroidx/compose/animation/b2$e;

    .line 36
    move-result-object v4

    .line 37
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 40
    move-result-object v5

    .line 41
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 44
    move-result-object v6

    .line 45
    invoke-virtual {v6}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 48
    move-result-object v6

    .line 49
    invoke-interface {v3, v4, v1, v5, v6}, Landroidx/compose/animation/b2$a;->a(Landroidx/compose/animation/b2$e;Lo0/j;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/d4;

    .line 52
    move-result-object v3

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    const/4 v3, 0x0

    .line 55
    :goto_0
    invoke-virtual {v2, v3}, Landroidx/compose/animation/x1;->z(Landroidx/compose/ui/graphics/d4;)V

    .line 58
    iget-object v2, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 60
    invoke-virtual {v2}, Landroidx/compose/animation/x1;->g()Landroidx/compose/ui/graphics/layer/c;

    .line 63
    move-result-object v4

    .line 64
    if-eqz v4, :cond_2

    .line 66
    new-instance v7, Landroidx/compose/animation/t1$b;

    .line 68
    invoke-direct {v7, p1, v1, v0}, Landroidx/compose/animation/t1$b;-><init>(Landroidx/compose/ui/graphics/drawscope/c;Lo0/j;Landroidx/compose/animation/w1;)V

    .line 71
    const/4 v8, 0x1

    .line 72
    const/4 v9, 0x0

    .line 73
    const-wide/16 v5, 0x0

    .line 75
    move-object v3, p1

    .line 76
    invoke-static/range {v3 .. v9}, Landroidx/compose/ui/graphics/drawscope/f;->G5(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/layer/c;JLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 79
    iget-object p1, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 81
    invoke-virtual {p1}, Landroidx/compose/animation/x1;->p()Z

    .line 84
    move-result p1

    .line 85
    if-eqz p1, :cond_1

    .line 87
    invoke-static {v3, v4}, Landroidx/compose/ui/graphics/layer/e;->a(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/layer/c;)V

    .line 90
    :cond_1
    return-void

    .line 91
    :cond_2
    new-instance p1, Ljava/lang/StringBuilder;

    .line 93
    const-string v1, "Error: Layer is null when accessed for shared bounds/element : "

    .line 95
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 98
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->i()Ljava/lang/Object;

    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 105
    const-string v0, ",target: "

    .line 107
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    iget-object v0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 112
    invoke-virtual {v0}, Landroidx/compose/animation/x1;->d()Landroidx/compose/animation/t;

    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {v0}, Landroidx/compose/animation/t;->h()Z

    .line 119
    move-result v0

    .line 120
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 123
    const-string v0, ", is attached: "

    .line 125
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 131
    move-result v0

    .line 132
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 135
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 138
    move-result-object p1

    .line 139
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 141
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 144
    move-result-object p1

    .line 145
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 148
    throw v0
.end method

.method public T8(J)Z
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/animation/x1;->u()Z

    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    iget-object p1, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 11
    invoke-virtual {p1}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Landroidx/compose/animation/w1;->h()Z

    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 21
    iget-object p1, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 23
    invoke-virtual {p1}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Landroidx/compose/animation/w1;->l()Landroidx/compose/animation/c2;

    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Landroidx/compose/animation/c2;->o()Z

    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_0

    .line 37
    const/4 p1, 0x1

    .line 38
    return p1

    .line 39
    :cond_0
    const/4 p1, 0x0

    .line 40
    return p1
.end method

.method public V1()Landroidx/compose/ui/modifier/i;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t1;->t:Landroidx/compose/ui/modifier/i;

    .line 3
    return-object v0
.end method

.method public X7()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->y()V

    .line 10
    iget-object v0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 12
    invoke-virtual {v0}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->k()Lkotlin/jvm/functions/Function0;

    .line 19
    move-result-object v0

    .line 20
    invoke-static {p0, v0}, Landroidx/compose/ui/node/t1;->a(Landroidx/compose/ui/g0$d;Lkotlin/jvm/functions/Function0;)V

    .line 23
    return-void
.end method

.method public b3(Landroidx/compose/ui/layout/h;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 3
    .param p1    # Landroidx/compose/ui/layout/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/x1;->d()Landroidx/compose/animation/t;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/animation/t;->k()Lo0/j;

    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 15
    invoke-virtual {v0}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->w()Lo0/j;

    .line 22
    move-result-object v0

    .line 23
    :cond_0
    if-eqz v0, :cond_4

    .line 25
    invoke-virtual {v0}, Lo0/j;->z()J

    .line 28
    move-result-wide p3

    .line 29
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/w;->d(J)J

    .line 32
    move-result-wide p3

    .line 33
    const/16 v0, 0x20

    .line 35
    shr-long v0, p3, v0

    .line 37
    long-to-int v0, v0

    .line 38
    const-wide v1, 0xffffffffL

    .line 43
    and-long/2addr p3, v1

    .line 44
    long-to-int p3, p3

    .line 45
    const p4, 0x7fffffff

    .line 48
    if-eq v0, p4, :cond_3

    .line 50
    if-eq p3, p4, :cond_3

    .line 52
    sget-object p4, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 54
    const/4 v1, 0x0

    .line 55
    if-gez v0, :cond_1

    .line 57
    move v0, v1

    .line 58
    :cond_1
    if-gez p3, :cond_2

    .line 60
    move p3, v1

    .line 61
    :cond_2
    invoke-virtual {p4, v0, p3}, Landroidx/compose/ui/unit/c$a;->c(II)J

    .line 64
    move-result-wide p3

    .line 65
    goto :goto_0

    .line 66
    :cond_3
    new-instance p1, Ljava/lang/StringBuilder;

    .line 68
    const-string p2, "Error: Infinite width/height is invalid. animated bounds: "

    .line 70
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 73
    iget-object p2, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 75
    invoke-virtual {p2}, Landroidx/compose/animation/x1;->d()Landroidx/compose/animation/t;

    .line 78
    move-result-object p2

    .line 79
    invoke-virtual {p2}, Landroidx/compose/animation/t;->k()Lo0/j;

    .line 82
    move-result-object p2

    .line 83
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 86
    const-string p2, ", current bounds: "

    .line 88
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    iget-object p2, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 93
    invoke-virtual {p2}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 96
    move-result-object p2

    .line 97
    invoke-virtual {p2}, Landroidx/compose/animation/w1;->m()Landroidx/compose/animation/g2$a;

    .line 100
    move-result-object p2

    .line 101
    invoke-virtual {p2}, Landroidx/compose/animation/g2$a;->c()Lo0/j;

    .line 104
    move-result-object p2

    .line 105
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 108
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    move-result-object p1

    .line 112
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 114
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 117
    move-result-object p1

    .line 118
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 121
    throw p2

    .line 122
    :cond_4
    :goto_0
    invoke-interface {p2, p3, p4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 125
    move-result-object p2

    .line 126
    invoke-direct {p0, p1, p2}, Landroidx/compose/animation/t1;->oc(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;)Landroidx/compose/ui/layout/g1;

    .line 129
    move-result-object p1

    .line 130
    return-object p1
.end method

.method public ga()Lo0/j;
    .locals 8
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 v0, 0x0

    .line 8
    return-object v0

    .line 9
    :cond_0
    iget-boolean v0, p0, Landroidx/compose/animation/t1;->q:Z

    .line 11
    if-nez v0, :cond_1

    .line 13
    iget-object v0, p0, Landroidx/compose/animation/t1;->p:Lo0/j;

    .line 15
    return-object v0

    .line 16
    :cond_1
    invoke-direct {p0}, Landroidx/compose/animation/t1;->wc()Landroidx/compose/ui/layout/j0;

    .line 19
    move-result-object v1

    .line 20
    invoke-static {p0}, Landroidx/compose/ui/node/k;->x(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/layout/j0;

    .line 23
    move-result-object v2

    .line 24
    const-wide/16 v3, 0x0

    .line 26
    const/4 v5, 0x0

    .line 27
    const/4 v6, 0x6

    .line 28
    const/4 v7, 0x0

    .line 29
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/j0;->F0(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;JZILjava/lang/Object;)J

    .line 32
    move-result-wide v0

    .line 33
    invoke-static {p0}, Landroidx/compose/ui/node/k;->x(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/layout/j0;

    .line 36
    move-result-object v2

    .line 37
    invoke-interface {v2}, Landroidx/compose/ui/layout/j0;->b()J

    .line 40
    move-result-wide v2

    .line 41
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 44
    move-result-wide v2

    .line 45
    invoke-static {v0, v1, v2, v3}, Lo0/k;->c(JJ)Lo0/j;

    .line 48
    move-result-object v0

    .line 49
    return-object v0
.end method

.method public i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 7
    .param p1    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p2, p3, p4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 12
    move-result v2

    .line 13
    new-instance v4, Landroidx/compose/animation/t1$d;

    .line 15
    invoke-direct {v4, p2, p0}, Landroidx/compose/animation/t1$d;-><init>(Landroidx/compose/ui/layout/t2;Landroidx/compose/animation/t1;)V

    .line 18
    const/4 v6, 0x0

    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v5, 0x4

    .line 21
    move-object v0, p1

    .line 22
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public final qc(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;Landroidx/compose/animation/x2;Lo0/j;)V
    .locals 16
    .param p1    # Landroidx/compose/ui/layout/t2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/x2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/layout/t2$a;->X()Landroidx/compose/ui/layout/j0;

    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v6, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v7, 0x4

    .line 13
    const/4 v8, 0x0

    .line 14
    move-object/from16 v2, p1

    .line 16
    move-object/from16 v3, p2

    .line 18
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 21
    return-void

    .line 22
    :cond_0
    iget-object v2, v0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 24
    invoke-virtual {v2}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v2}, Landroidx/compose/animation/w1;->m()Landroidx/compose/animation/g2$a;

    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v2}, Landroidx/compose/animation/g2$a;->b()Z

    .line 35
    move-result v2

    .line 36
    invoke-direct {v0}, Landroidx/compose/animation/t1;->wc()Landroidx/compose/ui/layout/j0;

    .line 39
    move-result-object v3

    .line 40
    sget-object v4, Lo0/g;->b:Lo0/g$a;

    .line 42
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    invoke-static {}, Lo0/g;->c()J

    .line 48
    move-result-wide v4

    .line 49
    invoke-interface {v3, v1, v4, v5}, Landroidx/compose/ui/layout/j0;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 52
    move-result-wide v3

    .line 53
    invoke-static/range {p3 .. p3}, Landroidx/compose/animation/h2;->d(Landroidx/compose/animation/x2;)Lo0/j;

    .line 56
    if-nez v2, :cond_1

    .line 58
    iget-object v5, v0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 60
    invoke-virtual {v5}, Landroidx/compose/animation/x1;->d()Landroidx/compose/animation/t;

    .line 63
    move-result-object v5

    .line 64
    invoke-static/range {p3 .. p3}, Landroidx/compose/animation/h2;->d(Landroidx/compose/animation/x2;)Lo0/j;

    .line 67
    move-result-object v6

    .line 68
    new-instance v7, Landroidx/compose/animation/s1;

    .line 70
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 73
    move-object/from16 v9, p4

    .line 75
    invoke-virtual {v5, v9, v6, v7}, Landroidx/compose/animation/t;->a(Lo0/j;Lo0/j;Landroidx/compose/animation/y;)V

    .line 78
    goto :goto_0

    .line 79
    :cond_1
    move-object/from16 v9, p4

    .line 81
    iget-object v5, v0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 83
    invoke-virtual {v5}, Landroidx/compose/animation/x1;->d()Landroidx/compose/animation/t;

    .line 86
    move-result-object v8

    .line 87
    invoke-static/range {p3 .. p3}, Landroidx/compose/animation/h2;->d(Landroidx/compose/animation/x2;)Lo0/j;

    .line 90
    move-result-object v10

    .line 91
    const/4 v13, 0x0

    .line 92
    const/4 v11, 0x0

    .line 93
    const/4 v12, 0x4

    .line 94
    invoke-static/range {v8 .. v13}, Landroidx/compose/animation/t;->b(Landroidx/compose/animation/t;Lo0/j;Lo0/j;Landroidx/compose/animation/y;ILjava/lang/Object;)V

    .line 97
    :goto_0
    iget-object v5, v0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 99
    invoke-virtual {v5}, Landroidx/compose/animation/x1;->d()Landroidx/compose/animation/t;

    .line 102
    move-result-object v5

    .line 103
    invoke-virtual {v5}, Landroidx/compose/animation/t;->k()Lo0/j;

    .line 106
    move-result-object v5

    .line 107
    if-eqz v5, :cond_2

    .line 109
    move-object/from16 v6, p3

    .line 111
    invoke-static {v6, v5}, Landroidx/compose/animation/h2;->c(Landroidx/compose/animation/x2;Lo0/j;)J

    .line 114
    move-result-wide v6

    .line 115
    invoke-static {v6, v7}, Lo0/g;->d(J)Lo0/g;

    .line 118
    move-result-object v6

    .line 119
    goto :goto_1

    .line 120
    :cond_2
    const/4 v6, 0x0

    .line 121
    :goto_1
    iget-object v7, v0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 123
    invoke-virtual {v7}, Landroidx/compose/animation/x1;->d()Landroidx/compose/animation/t;

    .line 126
    move-result-object v7

    .line 127
    invoke-virtual {v7}, Landroidx/compose/animation/t;->h()Z

    .line 130
    move-result v7

    .line 131
    if-nez v7, :cond_5

    .line 133
    if-nez v2, :cond_3

    .line 135
    goto :goto_2

    .line 136
    :cond_3
    if-eqz v6, :cond_4

    .line 138
    invoke-virtual {v6}, Lo0/g;->B()J

    .line 141
    move-result-wide v1

    .line 142
    goto :goto_5

    .line 143
    :cond_4
    invoke-virtual/range {p4 .. p4}, Lo0/j;->E()J

    .line 146
    move-result-wide v1

    .line 147
    goto :goto_5

    .line 148
    :cond_5
    :goto_2
    if-eqz v6, :cond_6

    .line 150
    invoke-virtual {v6}, Lo0/g;->B()J

    .line 153
    move-result-wide v7

    .line 154
    goto :goto_3

    .line 155
    :cond_6
    move-wide v7, v3

    .line 156
    :goto_3
    if-nez v6, :cond_7

    .line 158
    invoke-interface {v1}, Landroidx/compose/ui/layout/j0;->b()J

    .line 161
    move-result-wide v1

    .line 162
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 165
    move-result-wide v1

    .line 166
    invoke-static {v3, v4, v1, v2}, Lo0/k;->c(JJ)Lo0/j;

    .line 169
    move-result-object v1

    .line 170
    goto :goto_4

    .line 171
    :cond_7
    invoke-virtual {v6}, Lo0/g;->B()J

    .line 174
    move-result-wide v1

    .line 175
    invoke-virtual {v5}, Lo0/j;->z()J

    .line 178
    move-result-wide v5

    .line 179
    invoke-static {v1, v2, v5, v6}, Lo0/k;->c(JJ)Lo0/j;

    .line 182
    move-result-object v1

    .line 183
    :goto_4
    iget-object v2, v0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 185
    invoke-virtual {v2}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 188
    move-result-object v2

    .line 189
    invoke-virtual {v2}, Landroidx/compose/animation/w1;->m()Landroidx/compose/animation/g2$a;

    .line 192
    move-result-object v2

    .line 193
    invoke-virtual {v2, v1}, Landroidx/compose/animation/g2$a;->i(Lo0/j;)V

    .line 196
    move-wide v1, v7

    .line 197
    :goto_5
    invoke-static {v1, v2, v3, v4}, Lo0/g;->v(JJ)J

    .line 200
    move-result-wide v1

    .line 201
    const/16 v3, 0x20

    .line 203
    shr-long v3, v1, v3

    .line 205
    long-to-int v3, v3

    .line 206
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 209
    move-result v3

    .line 210
    const-wide v4, 0xffffffffL

    .line 215
    and-long/2addr v1, v4

    .line 216
    long-to-int v1, v1

    .line 217
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 220
    move-result v1

    .line 221
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 224
    move-result v11

    .line 225
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 228
    move-result v12

    .line 229
    const/4 v15, 0x0

    .line 230
    const/4 v13, 0x0

    .line 231
    const/4 v14, 0x4

    .line 232
    move-object/from16 v9, p1

    .line 234
    move-object/from16 v10, p2

    .line 236
    invoke-static/range {v9 .. v15}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 239
    return-void
.end method

.method public final yc()Landroidx/compose/animation/x1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t1;->r:Landroidx/compose/animation/x1;

    .line 3
    return-object v0
.end method
