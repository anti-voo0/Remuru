.class public final Landroidx/compose/ui/node/h0;
.super Landroidx/compose/ui/node/m1;
.source "LayoutModifierNodeCoordinator.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/node/h0$a;,
        Landroidx/compose/ui/node/h0$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLayoutModifierNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinator\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n*L\n1#1,319:1\n115#2:320\n115#2:322\n247#3:321\n247#3:323\n1#4:324\n345#5,2:325\n*S KotlinDebug\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinator\n*L\n77#1:320\n47#1:322\n77#1:321\n47#1:323\n157#1:325,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0001\u0018\u0000 R2\u00020\u0001:\u0002STB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0014J\'\u0010\u001f\u001a\u00020\u00082\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0014\u00a2\u0006\u0004\u0008\u001f\u0010 J:\u0010%\u001a\u00020\u00082\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0019\u0010$\u001a\u0015\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u0008\u0018\u00010!\u00a2\u0006\u0002\u0008#H\u0014\u00a2\u0006\u0004\u0008%\u0010&J\u0017\u0010)\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\'H\u0016\u00a2\u0006\u0004\u0008)\u0010*J!\u0010.\u001a\u00020\u00082\u0006\u0010,\u001a\u00020+2\u0008\u0010-\u001a\u0004\u0018\u00010\u001dH\u0016\u00a2\u0006\u0004\u0008.\u0010/R*\u00107\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00048\u0006@@X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00081\u00102\u001a\u0004\u00083\u00104\"\u0004\u00085\u00106R$\u0010>\u001a\u0004\u0018\u00010\u000c8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u00088\u00109\u001a\u0004\u0008:\u0010;\"\u0004\u0008<\u0010=R.\u0010F\u001a\u0004\u0018\u00010?2\u0008\u00100\u001a\u0004\u0018\u00010?8\u0016@TX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008@\u0010A\u001a\u0004\u0008B\u0010C\"\u0004\u0008D\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008H\u0010IR\u0014\u0010N\u001a\u00020K8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008L\u0010MR\u0011\u0010Q\u001a\u00020\u00018F\u00a2\u0006\u0006\u001a\u0004\u0008O\u0010P\u00a8\u0006U"
    }
    d2 = {
        "Landroidx/compose/ui/node/h0;",
        "Landroidx/compose/ui/node/m1;",
        "Landroidx/compose/ui/node/l0;",
        "layoutNode",
        "Landroidx/compose/ui/node/g0;",
        "measureNode",
        "<init>",
        "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/g0;)V",
        "",
        "wa",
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
        "Y0",
        "width",
        "K0",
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
        "value",
        "H2",
        "Landroidx/compose/ui/node/g0;",
        "la",
        "()Landroidx/compose/ui/node/g0;",
        "za",
        "(Landroidx/compose/ui/node/g0;)V",
        "layoutModifierNode",
        "I2",
        "Landroidx/compose/ui/unit/c;",
        "na",
        "()Landroidx/compose/ui/unit/c;",
        "Aa",
        "(Landroidx/compose/ui/unit/c;)V",
        "lookaheadConstraints",
        "Landroidx/compose/ui/node/v0;",
        "J2",
        "Landroidx/compose/ui/node/v0;",
        "g6",
        "()Landroidx/compose/ui/node/v0;",
        "T8",
        "(Landroidx/compose/ui/node/v0;)V",
        "lookaheadDelegate",
        "Landroidx/compose/ui/layout/i;",
        "K2",
        "Landroidx/compose/ui/layout/i;",
        "approachMeasureScope",
        "Landroidx/compose/ui/g0$d;",
        "q6",
        "()Landroidx/compose/ui/g0$d;",
        "tail",
        "sa",
        "()Landroidx/compose/ui/node/m1;",
        "wrappedNonNull",
        "L2",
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
        "SMAP\nLayoutModifierNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinator\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n*L\n1#1,319:1\n115#2:320\n115#2:322\n247#3:321\n247#3:323\n1#4:324\n345#5,2:325\n*S KotlinDebug\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinator\n*L\n77#1:320\n47#1:322\n77#1:321\n47#1:323\n157#1:325,2\n*E\n"
    }
.end annotation


# static fields
.field public static final L2:Landroidx/compose/ui/node/h0$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final M2:I

.field private static final N2:Landroidx/compose/ui/graphics/a4;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private H2:Landroidx/compose/ui/node/g0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private I2:Landroidx/compose/ui/unit/c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private J2:Landroidx/compose/ui/node/v0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private K2:Landroidx/compose/ui/layout/i;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/node/h0$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/node/h0;->L2:Landroidx/compose/ui/node/h0$a;

    .line 8
    new-instance v0, Landroidx/compose/ui/graphics/t0;

    .line 10
    invoke-direct {v0}, Landroidx/compose/ui/graphics/t0;-><init>()V

    .line 13
    sget-object v1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 15
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->b()J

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
    sput-object v0, Landroidx/compose/ui/node/h0;->N2:Landroidx/compose/ui/graphics/a4;

    .line 44
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/g0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/node/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/m1;-><init>(Landroidx/compose/ui/node/l0;)V

    .line 4
    iput-object p2, p0, Landroidx/compose/ui/node/h0;->H2:Landroidx/compose/ui/node/g0;

    .line 6
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->t0()Landroidx/compose/ui/node/l0;

    .line 9
    move-result-object p1

    .line 10
    const/4 v0, 0x0

    .line 11
    if-eqz p1, :cond_0

    .line 13
    new-instance p1, Landroidx/compose/ui/node/h0$b;

    .line 15
    invoke-direct {p1, p0}, Landroidx/compose/ui/node/h0$b;-><init>(Landroidx/compose/ui/node/h0;)V

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object p1, v0

    .line 20
    :goto_0
    iput-object p1, p0, Landroidx/compose/ui/node/h0;->J2:Landroidx/compose/ui/node/v0;

    .line 22
    invoke-interface {p2}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 29
    move-result p1

    .line 30
    and-int/lit16 p1, p1, 0x200

    .line 32
    if-eqz p1, :cond_1

    .line 34
    new-instance v0, Landroidx/compose/ui/layout/i;

    .line 36
    check-cast p2, Landroidx/compose/ui/layout/f;

    .line 38
    invoke-direct {v0, p0, p2}, Landroidx/compose/ui/layout/i;-><init>(Landroidx/compose/ui/node/h0;Landroidx/compose/ui/layout/f;)V

    .line 41
    :cond_1
    iput-object v0, p0, Landroidx/compose/ui/node/h0;->K2:Landroidx/compose/ui/layout/i;

    .line 43
    return-void
.end method

.method public static final synthetic ga(Landroidx/compose/ui/node/h0;)Landroidx/compose/ui/layout/i;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/node/h0;->K2:Landroidx/compose/ui/layout/i;

    .line 3
    return-object p0
.end method

.method public static final synthetic ja()Landroidx/compose/ui/graphics/a4;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/node/h0;->N2:Landroidx/compose/ui/graphics/a4;

    .line 3
    return-object v0
.end method

.method private final wa()V
    .locals 8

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
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->U7()V

    .line 11
    invoke-virtual {p0}, Landroidx/compose/ui/node/h0;->sa()Landroidx/compose/ui/node/m1;

    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Landroidx/compose/ui/node/h0;->K2:Landroidx/compose/ui/layout/i;

    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v1, :cond_4

    .line 20
    invoke-virtual {v1}, Landroidx/compose/ui/layout/i;->t0()Landroidx/compose/ui/layout/f;

    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {p0}, Landroidx/compose/ui/node/u0;->F2()Landroidx/compose/ui/layout/t2$a;

    .line 27
    move-result-object v4

    .line 28
    iget-object v5, p0, Landroidx/compose/ui/node/h0;->J2:Landroidx/compose/ui/node/v0;

    .line 30
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 33
    invoke-virtual {v5}, Landroidx/compose/ui/node/v0;->n4()Landroidx/compose/ui/layout/z0;

    .line 36
    move-result-object v5

    .line 37
    invoke-interface {v3, v4, v5}, Landroidx/compose/ui/layout/f;->ub(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/j0;)Z

    .line 40
    move-result v3

    .line 41
    if-nez v3, :cond_3

    .line 43
    invoke-virtual {v1}, Landroidx/compose/ui/layout/i;->r0()Z

    .line 46
    move-result v1

    .line 47
    if-nez v1, :cond_3

    .line 49
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->u1()J

    .line 52
    move-result-wide v3

    .line 53
    iget-object v1, p0, Landroidx/compose/ui/node/h0;->J2:Landroidx/compose/ui/node/v0;

    .line 55
    const/4 v5, 0x0

    .line 56
    if-eqz v1, :cond_1

    .line 58
    invoke-virtual {v1}, Landroidx/compose/ui/node/v0;->p4()J

    .line 61
    move-result-wide v6

    .line 62
    invoke-static {v6, v7}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 65
    move-result-object v1

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    move-object v1, v5

    .line 68
    :goto_0
    invoke-static {v3, v4, v1}, Landroidx/compose/ui/unit/v;->g(JLjava/lang/Object;)Z

    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_3

    .line 74
    invoke-virtual {v0}, Landroidx/compose/ui/layout/t2;->u1()J

    .line 77
    move-result-wide v3

    .line 78
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 81
    move-result-object v1

    .line 82
    if-eqz v1, :cond_2

    .line 84
    invoke-virtual {v1}, Landroidx/compose/ui/node/v0;->p4()J

    .line 87
    move-result-wide v5

    .line 88
    invoke-static {v5, v6}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 91
    move-result-object v5

    .line 92
    :cond_2
    invoke-static {v3, v4, v5}, Landroidx/compose/ui/unit/v;->g(JLjava/lang/Object;)Z

    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_3

    .line 98
    const/4 v1, 0x1

    .line 99
    goto :goto_1

    .line 100
    :cond_3
    move v1, v2

    .line 101
    :goto_1
    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/m1;->G8(Z)V

    .line 104
    :cond_4
    invoke-virtual {p0}, Landroidx/compose/ui/node/u0;->n3()Z

    .line 107
    move-result v1

    .line 108
    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/u0;->L3(Z)V

    .line 111
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->z2()Landroidx/compose/ui/layout/g1;

    .line 114
    move-result-object v1

    .line 115
    invoke-interface {v1}, Landroidx/compose/ui/layout/g1;->y()V

    .line 118
    invoke-virtual {v0, v2}, Landroidx/compose/ui/node/u0;->L3(Z)V

    .line 121
    invoke-virtual {v0, v2}, Landroidx/compose/ui/node/m1;->G8(Z)V

    .line 124
    return-void
.end method


# virtual methods
.method public final Aa(Landroidx/compose/ui/unit/c;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/unit/c;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/h0;->I2:Landroidx/compose/ui/unit/c;

    .line 3
    return-void
.end method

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
    invoke-direct {p0}, Landroidx/compose/ui/node/h0;->wa()V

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
    invoke-direct {p0}, Landroidx/compose/ui/node/h0;->wa()V

    .line 7
    return-void
.end method

.method public K0(I)I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/h0;->K2:Landroidx/compose/ui/layout/i;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/layout/i;->t0()Landroidx/compose/ui/layout/f;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Landroidx/compose/ui/node/h0;->sa()Landroidx/compose/ui/node/m1;

    .line 12
    move-result-object v2

    .line 13
    invoke-interface {v1, v0, v2, p1}, Landroidx/compose/ui/layout/f;->F4(Landroidx/compose/ui/layout/c;Landroidx/compose/ui/layout/a0;I)I

    .line 16
    move-result p1

    .line 17
    return p1

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/h0;->H2:Landroidx/compose/ui/node/g0;

    .line 20
    invoke-virtual {p0}, Landroidx/compose/ui/node/h0;->sa()Landroidx/compose/ui/node/m1;

    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v0, p0, v1, p1}, Landroidx/compose/ui/node/g0;->q0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I

    .line 27
    move-result p1

    .line 28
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
    iget-object v0, p0, Landroidx/compose/ui/node/h0;->J2:Landroidx/compose/ui/node/v0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/v0;->a4(Landroidx/compose/ui/layout/a;)I

    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/ui/node/i0;->a(Landroidx/compose/ui/node/u0;Landroidx/compose/ui/layout/a;)I

    .line 13
    move-result p1

    .line 14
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
    iput-object p1, p0, Landroidx/compose/ui/node/h0;->J2:Landroidx/compose/ui/node/v0;

    .line 3
    return-void
.end method

.method public U0(I)I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/h0;->K2:Landroidx/compose/ui/layout/i;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/layout/i;->t0()Landroidx/compose/ui/layout/f;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Landroidx/compose/ui/node/h0;->sa()Landroidx/compose/ui/node/m1;

    .line 12
    move-result-object v2

    .line 13
    invoke-interface {v1, v0, v2, p1}, Landroidx/compose/ui/layout/f;->q8(Landroidx/compose/ui/layout/c;Landroidx/compose/ui/layout/a0;I)I

    .line 16
    move-result p1

    .line 17
    return p1

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/h0;->H2:Landroidx/compose/ui/node/g0;

    .line 20
    invoke-virtual {p0}, Landroidx/compose/ui/node/h0;->sa()Landroidx/compose/ui/node/m1;

    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v0, p0, v1, p1}, Landroidx/compose/ui/node/g0;->Y(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I

    .line 27
    move-result p1

    .line 28
    return p1
.end method

.method public Y0(I)I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/h0;->K2:Landroidx/compose/ui/layout/i;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/layout/i;->t0()Landroidx/compose/ui/layout/f;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Landroidx/compose/ui/node/h0;->sa()Landroidx/compose/ui/node/m1;

    .line 12
    move-result-object v2

    .line 13
    invoke-interface {v1, v0, v2, p1}, Landroidx/compose/ui/layout/f;->a4(Landroidx/compose/ui/layout/c;Landroidx/compose/ui/layout/a0;I)I

    .line 16
    move-result p1

    .line 17
    return p1

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/h0;->H2:Landroidx/compose/ui/node/g0;

    .line 20
    invoke-virtual {p0}, Landroidx/compose/ui/node/h0;->sa()Landroidx/compose/ui/node/m1;

    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v0, p0, v1, p1}, Landroidx/compose/ui/node/g0;->b0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I

    .line 27
    move-result p1

    .line 28
    return p1
.end method

.method public Z0(J)Landroidx/compose/ui/layout/t2;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->q5()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    iget-object p1, p0, Landroidx/compose/ui/node/h0;->I2:Landroidx/compose/ui/unit/c;

    .line 9
    if-eqz p1, :cond_0

    .line 11
    invoke-virtual {p1}, Landroidx/compose/ui/unit/c;->x()J

    .line 14
    move-result-wide p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 18
    const-string p2, "Lookahead constraints cannot be null in approach pass."

    .line 20
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    throw p1

    .line 24
    :cond_1
    :goto_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/layout/t2;->J1(J)V

    .line 27
    iget-object v0, p0, Landroidx/compose/ui/node/h0;->K2:Landroidx/compose/ui/layout/i;

    .line 29
    if-eqz v0, :cond_7

    .line 31
    invoke-virtual {v0}, Landroidx/compose/ui/layout/i;->t0()Landroidx/compose/ui/layout/f;

    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0}, Landroidx/compose/ui/layout/i;->i3()J

    .line 38
    move-result-wide v2

    .line 39
    invoke-interface {v1, v2, v3}, Landroidx/compose/ui/layout/f;->T8(J)Z

    .line 42
    move-result v2

    .line 43
    const/4 v3, 0x1

    .line 44
    const/4 v4, 0x0

    .line 45
    if-nez v2, :cond_3

    .line 47
    iget-object v2, p0, Landroidx/compose/ui/node/h0;->I2:Landroidx/compose/ui/unit/c;

    .line 49
    invoke-static {p1, p2, v2}, Landroidx/compose/ui/unit/c;->f(JLjava/lang/Object;)Z

    .line 52
    move-result v2

    .line 53
    if-nez v2, :cond_2

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    move v2, v4

    .line 57
    goto :goto_2

    .line 58
    :cond_3
    :goto_1
    move v2, v3

    .line 59
    :goto_2
    invoke-virtual {v0, v2}, Landroidx/compose/ui/layout/i;->x0(Z)V

    .line 62
    invoke-virtual {v0}, Landroidx/compose/ui/layout/i;->r0()Z

    .line 65
    move-result v2

    .line 66
    if-nez v2, :cond_4

    .line 68
    invoke-virtual {p0}, Landroidx/compose/ui/node/h0;->sa()Landroidx/compose/ui/node/m1;

    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v2, v3}, Landroidx/compose/ui/node/m1;->B8(Z)V

    .line 75
    :cond_4
    invoke-virtual {p0}, Landroidx/compose/ui/node/h0;->sa()Landroidx/compose/ui/node/m1;

    .line 78
    move-result-object v2

    .line 79
    invoke-interface {v1, v0, v2, p1, p2}, Landroidx/compose/ui/layout/f;->b3(Landroidx/compose/ui/layout/h;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;

    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p0}, Landroidx/compose/ui/node/h0;->sa()Landroidx/compose/ui/node/m1;

    .line 86
    move-result-object p2

    .line 87
    invoke-virtual {p2, v4}, Landroidx/compose/ui/node/m1;->B8(Z)V

    .line 90
    invoke-interface {p1}, Landroidx/compose/ui/layout/g1;->getWidth()I

    .line 93
    move-result p2

    .line 94
    iget-object v1, p0, Landroidx/compose/ui/node/h0;->J2:Landroidx/compose/ui/node/v0;

    .line 96
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 99
    invoke-virtual {v1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 102
    move-result v1

    .line 103
    if-ne p2, v1, :cond_5

    .line 105
    invoke-interface {p1}, Landroidx/compose/ui/layout/g1;->getHeight()I

    .line 108
    move-result p2

    .line 109
    iget-object v1, p0, Landroidx/compose/ui/node/h0;->J2:Landroidx/compose/ui/node/v0;

    .line 111
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 114
    invoke-virtual {v1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 117
    move-result v1

    .line 118
    if-ne p2, v1, :cond_5

    .line 120
    goto :goto_3

    .line 121
    :cond_5
    move v3, v4

    .line 122
    :goto_3
    invoke-virtual {v0}, Landroidx/compose/ui/layout/i;->r0()Z

    .line 125
    move-result p2

    .line 126
    if-nez p2, :cond_8

    .line 128
    invoke-virtual {p0}, Landroidx/compose/ui/node/h0;->sa()Landroidx/compose/ui/node/m1;

    .line 131
    move-result-object p2

    .line 132
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->u1()J

    .line 135
    move-result-wide v0

    .line 136
    invoke-virtual {p0}, Landroidx/compose/ui/node/h0;->sa()Landroidx/compose/ui/node/m1;

    .line 139
    move-result-object p2

    .line 140
    invoke-virtual {p2}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 143
    move-result-object p2

    .line 144
    if-eqz p2, :cond_6

    .line 146
    invoke-virtual {p2}, Landroidx/compose/ui/node/v0;->p4()J

    .line 149
    move-result-wide v4

    .line 150
    invoke-static {v4, v5}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 153
    move-result-object p2

    .line 154
    goto :goto_4

    .line 155
    :cond_6
    const/4 p2, 0x0

    .line 156
    :goto_4
    invoke-static {v0, v1, p2}, Landroidx/compose/ui/unit/v;->g(JLjava/lang/Object;)Z

    .line 159
    move-result p2

    .line 160
    if-eqz p2, :cond_8

    .line 162
    if-nez v3, :cond_8

    .line 164
    new-instance p2, Landroidx/compose/ui/node/h0$c;

    .line 166
    invoke-direct {p2, p1, p0}, Landroidx/compose/ui/node/h0$c;-><init>(Landroidx/compose/ui/layout/g1;Landroidx/compose/ui/node/h0;)V

    .line 169
    move-object p1, p2

    .line 170
    goto :goto_5

    .line 171
    :cond_7
    iget-object v0, p0, Landroidx/compose/ui/node/h0;->H2:Landroidx/compose/ui/node/g0;

    .line 173
    invoke-virtual {p0}, Landroidx/compose/ui/node/h0;->sa()Landroidx/compose/ui/node/m1;

    .line 176
    move-result-object v1

    .line 177
    invoke-interface {v0, p0, v1, p1, p2}, Landroidx/compose/ui/node/g0;->i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;

    .line 180
    move-result-object p1

    .line 181
    :cond_8
    :goto_5
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/m1;->U8(Landroidx/compose/ui/layout/g1;)V

    .line 184
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->Q7()V

    .line 187
    return-object p0
.end method

.method public c5()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/h0;->J2:Landroidx/compose/ui/node/v0;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/ui/node/h0$b;

    .line 7
    invoke-direct {v0, p0}, Landroidx/compose/ui/node/h0$b;-><init>(Landroidx/compose/ui/node/h0;)V

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/node/h0;->J2:Landroidx/compose/ui/node/v0;

    .line 12
    :cond_0
    return-void
.end method

.method public g6()Landroidx/compose/ui/node/v0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/h0;->J2:Landroidx/compose/ui/node/v0;

    .line 3
    return-object v0
.end method

.method public j8(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V
    .locals 4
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
    invoke-virtual {p0}, Landroidx/compose/ui/node/h0;->sa()Landroidx/compose/ui/node/m1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/node/m1;->N4(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V

    .line 8
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 11
    move-result-object p2

    .line 12
    invoke-static {p2}, Landroidx/compose/ui/node/p0;->c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;

    .line 15
    move-result-object p2

    .line 16
    invoke-interface {p2}, Landroidx/compose/ui/node/z1;->V()Z

    .line 19
    move-result p2

    .line 20
    if-eqz p2, :cond_1

    .line 22
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->v6()Landroidx/compose/ui/node/m1;

    .line 25
    move-result-object p2

    .line 26
    if-eqz p2, :cond_1

    .line 28
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->u1()J

    .line 31
    move-result-wide v0

    .line 32
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->u1()J

    .line 35
    move-result-wide v2

    .line 36
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/unit/v;->h(JJ)Z

    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_0

    .line 42
    invoke-virtual {p2}, Landroidx/compose/ui/node/m1;->L2()J

    .line 45
    move-result-wide v0

    .line 46
    sget-object p2, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 48
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 54
    move-result-wide v2

    .line 55
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 58
    move-result p2

    .line 59
    if-nez p2, :cond_1

    .line 61
    :cond_0
    sget-object p2, Landroidx/compose/ui/node/h0;->N2:Landroidx/compose/ui/graphics/a4;

    .line 63
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/node/m1;->Z4(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/a4;)V

    .line 66
    :cond_1
    return-void
.end method

.method public final la()Landroidx/compose/ui/node/g0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/h0;->H2:Landroidx/compose/ui/node/g0;

    .line 3
    return-object v0
.end method

.method public final na()Landroidx/compose/ui/unit/c;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/h0;->I2:Landroidx/compose/ui/unit/c;

    .line 3
    return-object v0
.end method

.method public q6()Landroidx/compose/ui/g0$d;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/h0;->H2:Landroidx/compose/ui/node/g0;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public r0(I)I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/h0;->K2:Landroidx/compose/ui/layout/i;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/layout/i;->t0()Landroidx/compose/ui/layout/f;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Landroidx/compose/ui/node/h0;->sa()Landroidx/compose/ui/node/m1;

    .line 12
    move-result-object v2

    .line 13
    invoke-interface {v1, v0, v2, p1}, Landroidx/compose/ui/layout/f;->e4(Landroidx/compose/ui/layout/c;Landroidx/compose/ui/layout/a0;I)I

    .line 16
    move-result p1

    .line 17
    return p1

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/h0;->H2:Landroidx/compose/ui/node/g0;

    .line 20
    invoke-virtual {p0}, Landroidx/compose/ui/node/h0;->sa()Landroidx/compose/ui/node/m1;

    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v0, p0, v1, p1}, Landroidx/compose/ui/node/g0;->j0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I

    .line 27
    move-result p1

    .line 28
    return p1
.end method

.method public final sa()Landroidx/compose/ui/node/m1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->v6()Landroidx/compose/ui/node/m1;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 8
    return-object v0
.end method

.method public final za(Landroidx/compose/ui/node/g0;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/node/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/h0;->H2:Landroidx/compose/ui/node/g0;

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 9
    invoke-interface {p1}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 16
    move-result v0

    .line 17
    and-int/lit16 v0, v0, 0x200

    .line 19
    if-eqz v0, :cond_1

    .line 21
    move-object v0, p1

    .line 22
    check-cast v0, Landroidx/compose/ui/layout/f;

    .line 24
    iget-object v1, p0, Landroidx/compose/ui/node/h0;->K2:Landroidx/compose/ui/layout/i;

    .line 26
    if-eqz v1, :cond_0

    .line 28
    invoke-virtual {v1, v0}, Landroidx/compose/ui/layout/i;->y0(Landroidx/compose/ui/layout/f;)V

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance v1, Landroidx/compose/ui/layout/i;

    .line 34
    invoke-direct {v1, p0, v0}, Landroidx/compose/ui/layout/i;-><init>(Landroidx/compose/ui/node/h0;Landroidx/compose/ui/layout/f;)V

    .line 37
    :goto_0
    iput-object v1, p0, Landroidx/compose/ui/node/h0;->K2:Landroidx/compose/ui/layout/i;

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/4 v0, 0x0

    .line 41
    iput-object v0, p0, Landroidx/compose/ui/node/h0;->K2:Landroidx/compose/ui/layout/i;

    .line 43
    :cond_2
    :goto_1
    iput-object p1, p0, Landroidx/compose/ui/node/h0;->H2:Landroidx/compose/ui/node/g0;

    .line 45
    return-void
.end method
