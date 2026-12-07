.class public final Landroidx/compose/ui/node/y;
.super Landroidx/compose/ui/node/m1;
.source "InnerNodeCoordinator.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/node/y$a;,
        Landroidx/compose/ui/node/y$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nInnerNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InnerNodeCoordinator.kt\nandroidx/compose/ui/node/InnerNodeCoordinator\n+ 2 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n+ 3 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 7 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult\n*L\n1#1,260:1\n345#2,2:261\n213#3:263\n424#4,8:264\n424#4,8:273\n209#4,7:284\n1#5:272\n139#6:281\n238#7,2:282\n240#7,2:291\n*S KotlinDebug\n*F\n+ 1 InnerNodeCoordinator.kt\nandroidx/compose/ui/node/InnerNodeCoordinator\n*L\n122#1:261,2\n125#1:263\n125#1:264,8\n177#1:273,8\n215#1:284,7\n203#1:281\n211#1:282,2\n211#1:291,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0001\u0018\u0000 I2\u00020\u0001:\u0002JKB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\u0008J\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0012J\'\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0014\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ:\u0010#\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0019\u0010\"\u001a\u0015\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001f\u00a2\u0006\u0002\u0008!H\u0014\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010\'\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%H\u0016\u00a2\u0006\u0004\u0008\'\u0010(J!\u0010,\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)2\u0008\u0010+\u001a\u0004\u0018\u00010\u001bH\u0016\u00a2\u0006\u0004\u0008,\u0010-J7\u00108\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u000206H\u0016\u00a2\u0006\u0004\u00088\u00109R\u001a\u0010?\u001a\u00020:8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008;\u0010<\u001a\u0004\u0008=\u0010>R.\u0010H\u001a\u0004\u0018\u00010@2\u0008\u0010A\u001a\u0004\u0018\u00010@8\u0016@TX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008B\u0010C\u001a\u0004\u0008D\u0010E\"\u0004\u0008F\u0010G\u00a8\u0006L"
    }
    d2 = {
        "Landroidx/compose/ui/node/y;",
        "Landroidx/compose/ui/node/m1;",
        "Landroidx/compose/ui/node/l0;",
        "layoutNode",
        "<init>",
        "(Landroidx/compose/ui/node/l0;)V",
        "",
        "la",
        "()V",
        "c5",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/t2;",
        "Z0",
        "(J)Landroidx/compose/ui/layout/t2;",
        "",
        "height",
        "U0",
        "(I)I",
        "width",
        "K0",
        "Y0",
        "r0",
        "Landroidx/compose/ui/unit/r;",
        "position",
        "",
        "zIndex",
        "Landroidx/compose/ui/graphics/layer/c;",
        "layer",
        "B1",
        "(JFLandroidx/compose/ui/graphics/layer/c;)V",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/graphics/j3;",
        "Lkotlin/ExtensionFunctionType;",
        "layerBlock",
        "C1",
        "(JFLkotlin/jvm/functions/Function1;)V",
        "Landroidx/compose/ui/layout/a;",
        "alignmentLine",
        "R1",
        "(Landroidx/compose/ui/layout/a;)I",
        "Landroidx/compose/ui/graphics/z1;",
        "canvas",
        "graphicsLayer",
        "j8",
        "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V",
        "Landroidx/compose/ui/node/m1$f;",
        "hitTestSource",
        "Lo0/g;",
        "pointerPosition",
        "Landroidx/compose/ui/node/w;",
        "hitTestResult",
        "Landroidx/compose/ui/input/pointer/t0;",
        "pointerType",
        "",
        "isInLayer",
        "e7",
        "(Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZ)V",
        "Landroidx/compose/ui/node/o2;",
        "H2",
        "Landroidx/compose/ui/node/o2;",
        "ja",
        "()Landroidx/compose/ui/node/o2;",
        "tail",
        "Landroidx/compose/ui/node/v0;",
        "value",
        "I2",
        "Landroidx/compose/ui/node/v0;",
        "g6",
        "()Landroidx/compose/ui/node/v0;",
        "T8",
        "(Landroidx/compose/ui/node/v0;)V",
        "lookaheadDelegate",
        "J2",
        "b",
        "a",
        "ui"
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
        "SMAP\nInnerNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InnerNodeCoordinator.kt\nandroidx/compose/ui/node/InnerNodeCoordinator\n+ 2 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n+ 3 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 7 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult\n*L\n1#1,260:1\n345#2,2:261\n213#3:263\n424#4,8:264\n424#4,8:273\n209#4,7:284\n1#5:272\n139#6:281\n238#7,2:282\n240#7,2:291\n*S KotlinDebug\n*F\n+ 1 InnerNodeCoordinator.kt\nandroidx/compose/ui/node/InnerNodeCoordinator\n*L\n122#1:261,2\n125#1:263\n125#1:264,8\n177#1:273,8\n215#1:284,7\n203#1:281\n211#1:282,2\n211#1:291,2\n*E\n"
    }
.end annotation


# static fields
.field public static final J2:Landroidx/compose/ui/node/y$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final K2:I

.field private static final L2:Landroidx/compose/ui/graphics/a4;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final H2:Landroidx/compose/ui/node/o2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private I2:Landroidx/compose/ui/node/v0;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/node/y$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/node/y;->J2:Landroidx/compose/ui/node/y$a;

    .line 8
    new-instance v0, Landroidx/compose/ui/graphics/t0;

    .line 10
    invoke-direct {v0}, Landroidx/compose/ui/graphics/t0;-><init>()V

    .line 13
    sget-object v1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 15
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->i()J

    .line 21
    move-result-wide v1

    .line 22
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/graphics/t0;->R(J)V

    .line 25
    const/high16 v1, 0x3f800000    # 1.0f

    .line 27
    invoke-virtual {v0, v1}, Landroidx/compose/ui/graphics/t0;->setStrokeWidth(F)V

    .line 30
    sget-object v1, Landroidx/compose/ui/graphics/c4;->b:Landroidx/compose/ui/graphics/c4$a;

    .line 32
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    invoke-static {}, Landroidx/compose/ui/graphics/c4;->b()I

    .line 38
    move-result v1

    .line 39
    invoke-virtual {v0, v1}, Landroidx/compose/ui/graphics/t0;->q(I)V

    .line 42
    sput-object v0, Landroidx/compose/ui/node/y;->L2:Landroidx/compose/ui/graphics/a4;

    .line 44
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/node/l0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/m1;-><init>(Landroidx/compose/ui/node/l0;)V

    .line 4
    new-instance v0, Landroidx/compose/ui/node/o2;

    .line 6
    invoke-direct {v0}, Landroidx/compose/ui/node/o2;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/compose/ui/node/y;->H2:Landroidx/compose/ui/node/o2;

    .line 11
    invoke-virtual {v0, p0}, Landroidx/compose/ui/g0$d;->fc(Landroidx/compose/ui/node/m1;)V

    .line 14
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->t0()Landroidx/compose/ui/node/l0;

    .line 17
    move-result-object p1

    .line 18
    if-eqz p1, :cond_0

    .line 20
    new-instance p1, Landroidx/compose/ui/node/y$b;

    .line 22
    invoke-direct {p1, p0}, Landroidx/compose/ui/node/y$b;-><init>(Landroidx/compose/ui/node/y;)V

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    :goto_0
    iput-object p1, p0, Landroidx/compose/ui/node/y;->I2:Landroidx/compose/ui/node/v0;

    .line 29
    return-void
.end method

.method public static final synthetic ga()Landroidx/compose/ui/graphics/a4;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/node/y;->L2:Landroidx/compose/ui/graphics/a4;

    .line 3
    return-object v0
.end method

.method private final la()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/u0;->p3()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->v0()Landroidx/compose/ui/node/b1;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Landroidx/compose/ui/node/b1;->s4()V

    .line 19
    return-void
.end method


# virtual methods
.method protected B1(JFLandroidx/compose/ui/graphics/layer/c;)V
    .locals 0
    .param p4    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/compose/ui/node/m1;->B1(JFLandroidx/compose/ui/graphics/layer/c;)V

    .line 4
    invoke-direct {p0}, Landroidx/compose/ui/node/y;->la()V

    .line 7
    return-void
.end method

.method protected C1(JFLkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JF",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/compose/ui/node/m1;->C1(JFLkotlin/jvm/functions/Function1;)V

    .line 4
    invoke-direct {p0}, Landroidx/compose/ui/node/y;->la()V

    .line 7
    return-void
.end method

.method public K0(I)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/l0;->B1(I)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public R1(Landroidx/compose/ui/layout/a;)I
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/y;->I2:Landroidx/compose/ui/node/v0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/u0;->R1(Landroidx/compose/ui/layout/a;)I

    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->l2()Landroidx/compose/ui/node/b;

    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroidx/compose/ui/node/b1;

    .line 16
    invoke-virtual {v0}, Landroidx/compose/ui/node/b1;->O()Ljava/util/Map;

    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Ljava/lang/Integer;

    .line 26
    if-eqz p1, :cond_1

    .line 28
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 31
    move-result p1

    .line 32
    return p1

    .line 33
    :cond_1
    const/high16 p1, -0x80000000

    .line 35
    return p1
.end method

.method protected T8(Landroidx/compose/ui/node/v0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/node/v0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/y;->I2:Landroidx/compose/ui/node/v0;

    .line 3
    return-void
.end method

.method public U0(I)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/l0;->C1(I)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public Y0(I)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/l0;->y1(I)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public Z0(J)Landroidx/compose/ui/layout/t2;
    .locals 5
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->q5()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object p1, p0, Landroidx/compose/ui/node/y;->I2:Landroidx/compose/ui/node/v0;

    .line 9
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 12
    invoke-virtual {p1}, Landroidx/compose/ui/node/v0;->e4()J

    .line 15
    move-result-wide p1

    .line 16
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/layout/t2;->J1(J)V

    .line 19
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->T0()Landroidx/compose/runtime/collection/d;

    .line 26
    move-result-object v0

    .line 27
    iget-object v1, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 29
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 32
    move-result v0

    .line 33
    const/4 v2, 0x0

    .line 34
    :goto_0
    if-ge v2, v0, :cond_1

    .line 36
    aget-object v3, v1, v2

    .line 38
    check-cast v3, Landroidx/compose/ui/node/l0;

    .line 40
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->v0()Landroidx/compose/ui/node/b1;

    .line 43
    move-result-object v3

    .line 44
    sget-object v4, Landroidx/compose/ui/node/l0$g;->NotUsed:Landroidx/compose/ui/node/l0$g;

    .line 46
    invoke-virtual {v3, v4}, Landroidx/compose/ui/node/b1;->Z4(Landroidx/compose/ui/node/l0$g;)V

    .line 49
    add-int/lit8 v2, v2, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->s()Landroidx/compose/ui/layout/f1;

    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->V()Ljava/util/List;

    .line 67
    move-result-object v1

    .line 68
    invoke-interface {v0, p0, v1, p1, p2}, Landroidx/compose/ui/layout/f1;->a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;

    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/m1;->U8(Landroidx/compose/ui/layout/g1;)V

    .line 75
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->Q7()V

    .line 78
    return-object p0
.end method

.method public c5()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/y;->I2:Landroidx/compose/ui/node/v0;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/ui/node/y$b;

    .line 7
    invoke-direct {v0, p0}, Landroidx/compose/ui/node/y$b;-><init>(Landroidx/compose/ui/node/y;)V

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/node/y;->I2:Landroidx/compose/ui/node/v0;

    .line 12
    :cond_0
    return-void
.end method

.method public e7(Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZ)V
    .locals 10
    .param p1    # Landroidx/compose/ui/node/m1$f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/node/w;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v1

    .line 5
    invoke-interface {p1, v1}, Landroidx/compose/ui/node/m1$f;->e(Landroidx/compose/ui/node/l0;)Z

    .line 8
    move-result v1

    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x0

    .line 11
    if-eqz v1, :cond_1

    .line 13
    invoke-virtual {p0, p2, p3}, Landroidx/compose/ui/node/m1;->da(J)Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    move v6, p5

    .line 20
    move/from16 v5, p6

    .line 22
    :goto_0
    move v1, v4

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    sget-object v1, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    .line 26
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->d()I

    .line 32
    move-result v1

    .line 33
    move v6, p5

    .line 34
    if-ne v6, v1, :cond_2

    .line 36
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->j6()J

    .line 39
    move-result-wide v7

    .line 40
    invoke-virtual {p0, p2, p3, v7, v8}, Landroidx/compose/ui/node/m1;->L4(JJ)F

    .line 43
    move-result v1

    .line 44
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 47
    move-result v1

    .line 48
    const v7, 0x7fffffff

    .line 51
    and-int/2addr v1, v7

    .line 52
    const/high16 v7, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 54
    if-ge v1, v7, :cond_2

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    move v6, p5

    .line 58
    :cond_2
    move v1, v5

    .line 59
    move/from16 v5, p6

    .line 61
    :goto_1
    if-eqz v1, :cond_8

    .line 63
    invoke-static {p4}, Landroidx/compose/ui/node/w;->e(Landroidx/compose/ui/node/w;)I

    .line 66
    move-result v7

    .line 67
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->R0()Landroidx/compose/runtime/collection/d;

    .line 74
    move-result-object v1

    .line 75
    iget-object v8, v1, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 77
    invoke-virtual {v1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 80
    move-result v1

    .line 81
    sub-int/2addr v1, v4

    .line 82
    move v9, v1

    .line 83
    :goto_2
    if-ltz v9, :cond_7

    .line 85
    aget-object v1, v8, v9

    .line 87
    check-cast v1, Landroidx/compose/ui/node/l0;

    .line 89
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 92
    move-result v4

    .line 93
    if-eqz v4, :cond_5

    .line 95
    move v0, v6

    .line 96
    move v6, v5

    .line 97
    move v5, v0

    .line 98
    move-object v0, p1

    .line 99
    move-wide v2, p2

    .line 100
    move-object v4, p4

    .line 101
    invoke-interface/range {v0 .. v6}, Landroidx/compose/ui/node/m1$f;->d(Landroidx/compose/ui/node/l0;JLandroidx/compose/ui/node/w;IZ)V

    .line 104
    invoke-virtual {p4}, Landroidx/compose/ui/node/w;->z()Z

    .line 107
    move-result v2

    .line 108
    sget-boolean v3, Landroidx/compose/ui/l;->m:Z

    .line 110
    if-eqz v3, :cond_3

    .line 112
    if-eqz v2, :cond_6

    .line 114
    invoke-interface {p1, p4, v1}, Landroidx/compose/ui/node/m1$f;->c(Landroidx/compose/ui/node/w;Landroidx/compose/ui/node/l0;)Z

    .line 117
    move-result v1

    .line 118
    if-eqz v1, :cond_7

    .line 120
    goto :goto_3

    .line 121
    :cond_3
    if-nez v2, :cond_4

    .line 123
    goto :goto_3

    .line 124
    :cond_4
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->H0()Landroidx/compose/ui/node/m1;

    .line 127
    move-result-object v1

    .line 128
    invoke-virtual {v1}, Landroidx/compose/ui/node/m1;->j9()Z

    .line 131
    move-result v1

    .line 132
    if-eqz v1, :cond_7

    .line 134
    invoke-virtual {p4}, Landroidx/compose/ui/node/w;->b()V

    .line 137
    goto :goto_3

    .line 138
    :cond_5
    move v6, v5

    .line 139
    :cond_6
    :goto_3
    add-int/lit8 v9, v9, -0x1

    .line 141
    move v5, v6

    .line 142
    move v6, p5

    .line 143
    goto :goto_2

    .line 144
    :cond_7
    invoke-static {p4, v7}, Landroidx/compose/ui/node/w;->l(Landroidx/compose/ui/node/w;I)V

    .line 147
    :cond_8
    return-void
.end method

.method public g6()Landroidx/compose/ui/node/v0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/y;->I2:Landroidx/compose/ui/node/v0;

    .line 3
    return-object v0
.end method

.method public j8(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V
    .locals 6
    .param p1    # Landroidx/compose/ui/graphics/z1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroidx/compose/ui/node/p0;->c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->R0()Landroidx/compose/runtime/collection/d;

    .line 16
    move-result-object v1

    .line 17
    iget-object v2, v1, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 19
    invoke-virtual {v1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 22
    move-result v1

    .line 23
    const/4 v3, 0x0

    .line 24
    :goto_0
    if-ge v3, v1, :cond_1

    .line 26
    aget-object v4, v2, v3

    .line 28
    check-cast v4, Landroidx/compose/ui/node/l0;

    .line 30
    invoke-virtual {v4}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 33
    move-result v5

    .line 34
    if-eqz v5, :cond_0

    .line 36
    invoke-virtual {v4, p1, p2}, Landroidx/compose/ui/node/l0;->J(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V

    .line 39
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->V()Z

    .line 45
    move-result p2

    .line 46
    if-eqz p2, :cond_2

    .line 48
    sget-object p2, Landroidx/compose/ui/node/y;->L2:Landroidx/compose/ui/graphics/a4;

    .line 50
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/node/m1;->Z4(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/a4;)V

    .line 53
    :cond_2
    return-void
.end method

.method public ja()Landroidx/compose/ui/node/o2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/y;->H2:Landroidx/compose/ui/node/o2;

    .line 3
    return-object v0
.end method

.method public q6()Landroidx/compose/ui/g0$d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/y;->H2:Landroidx/compose/ui/node/o2;

    .line 3
    return-object v0
.end method

.method public r0(I)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/l0;->x1(I)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method
