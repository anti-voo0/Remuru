.class public final Landroidx/compose/material3/si;
.super Landroidx/compose/ui/node/m;
.source "TextField.kt"

# interfaces
.implements Landroidx/compose/ui/node/h;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextField.kt\nandroidx/compose/material3/IndicatorLineNode\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1663:1\n61#2:1664\n57#2:1667\n61#2:1670\n70#3:1665\n60#3:1668\n70#3:1671\n22#4:1666\n22#4:1669\n22#4:1672\n*S KotlinDebug\n*F\n+ 1 TextField.kt\nandroidx/compose/material3/IndicatorLineNode\n*L\n1644#1:1664\n1645#1:1667\n1646#1:1670\n1644#1:1665\n1645#1:1668\n1646#1:1671\n1644#1:1666\n1645#1:1669\n1646#1:1672\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000e\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0082@\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015JI\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u00082\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0015R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u0016\u0010\u0005\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001aR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR\u0016\u0010\r\u001a\u00020\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001fR\u0016\u0010\u000e\u001a\u00020\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008 \u0010\u001fR\u0016\u0010\"\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008!\u0010\u001aR\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(R$\u0010/\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,\u0018\u00010*8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008-\u0010.R(\u00105\u001a\u0004\u0018\u00010\n2\u0008\u00100\u001a\u0004\u0018\u00010\n8\u0002@BX\u0082\u000e\u00a2\u0006\u000c\n\u0004\u00081\u00102\"\u0004\u00083\u00104R \u00108\u001a\u000e\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u0002060*8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00087\u0010.R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R\u0014\u0010\t\u001a\u00020\u00088BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008=\u0010>R\u0014\u0010A\u001a\u00020\n8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008?\u0010@R\u0014\u0010D\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008B\u0010C\u00a8\u0006E"
    }
    d2 = {
        "Landroidx/compose/material3/si;",
        "Landroidx/compose/ui/node/m;",
        "Landroidx/compose/ui/node/h;",
        "",
        "enabled",
        "isError",
        "Landroidx/compose/foundation/interaction/h;",
        "interactionSource",
        "Landroidx/compose/material3/j40;",
        "colors",
        "Landroidx/compose/ui/graphics/j5;",
        "textFieldShape",
        "Landroidx/compose/ui/unit/i;",
        "focusedIndicatorWidth",
        "unfocusedIndicatorWidth",
        "<init>",
        "(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;FFLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "",
        "Jc",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Hc",
        "()V",
        "Kc",
        "(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;FF)V",
        "Pb",
        "s",
        "Z",
        "t",
        "u",
        "Landroidx/compose/foundation/interaction/h;",
        "v",
        "F",
        "w",
        "x",
        "focused",
        "Lkotlinx/coroutines/m2;",
        "y",
        "Lkotlinx/coroutines/m2;",
        "trackFocusStateJob",
        "z",
        "Landroidx/compose/material3/j40;",
        "_colors",
        "Landroidx/compose/animation/core/c;",
        "Landroidx/compose/ui/graphics/h2;",
        "Landroidx/compose/animation/core/u;",
        "A",
        "Landroidx/compose/animation/core/c;",
        "colorAnimatable",
        "value",
        "B",
        "Landroidx/compose/ui/graphics/j5;",
        "Ic",
        "(Landroidx/compose/ui/graphics/j5;)V",
        "_shape",
        "Landroidx/compose/animation/core/r;",
        "C",
        "widthAnimatable",
        "Landroidx/compose/ui/draw/i;",
        "D",
        "Landroidx/compose/ui/draw/i;",
        "drawWithCacheModifierNode",
        "Gc",
        "()Landroidx/compose/material3/j40;",
        "w4",
        "()Landroidx/compose/ui/graphics/j5;",
        "shape",
        "Ib",
        "()Z",
        "shouldAutoInvalidate",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextField.kt\nandroidx/compose/material3/IndicatorLineNode\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1663:1\n61#2:1664\n57#2:1667\n61#2:1670\n70#3:1665\n60#3:1668\n70#3:1671\n22#4:1666\n22#4:1669\n22#4:1672\n*S KotlinDebug\n*F\n+ 1 TextField.kt\nandroidx/compose/material3/IndicatorLineNode\n*L\n1644#1:1664\n1645#1:1667\n1646#1:1670\n1644#1:1665\n1645#1:1668\n1646#1:1671\n1644#1:1666\n1645#1:1669\n1646#1:1672\n*E\n"
    }
.end annotation


# static fields
.field public static final E:I = 0x8


# instance fields
.field private A:Landroidx/compose/animation/core/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/c<",
            "Landroidx/compose/ui/graphics/h2;",
            "Landroidx/compose/animation/core/u;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private B:Landroidx/compose/ui/graphics/j5;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final C:Landroidx/compose/animation/core/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/c<",
            "Landroidx/compose/ui/unit/i;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final D:Landroidx/compose/ui/draw/i;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private s:Z

.field private t:Z

.field private u:Landroidx/compose/foundation/interaction/h;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private v:F

.field private w:F

.field private x:Z

.field private y:Lkotlinx/coroutines/m2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private z:Landroidx/compose/material3/j40;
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

.method private constructor <init>(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;FF)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/node/m;-><init>()V

    .line 3
    iput-boolean p1, p0, Landroidx/compose/material3/si;->s:Z

    .line 4
    iput-boolean p2, p0, Landroidx/compose/material3/si;->t:Z

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/si;->u:Landroidx/compose/foundation/interaction/h;

    .line 6
    iput p6, p0, Landroidx/compose/material3/si;->v:F

    .line 7
    iput p7, p0, Landroidx/compose/material3/si;->w:F

    .line 8
    iput-object p4, p0, Landroidx/compose/material3/si;->z:Landroidx/compose/material3/j40;

    .line 9
    iput-object p5, p0, Landroidx/compose/material3/si;->B:Landroidx/compose/ui/graphics/j5;

    move p2, p1

    .line 10
    new-instance p1, Landroidx/compose/animation/core/c;

    .line 11
    iget-boolean p3, p0, Landroidx/compose/material3/si;->x:Z

    if-eqz p3, :cond_0

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    move p6, p7

    .line 12
    :goto_0
    invoke-static {p6}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    move-result-object p2

    .line 13
    sget-object p3, Landroidx/compose/ui/unit/i;->b:Landroidx/compose/ui/unit/i$a;

    invoke-static {p3}, Landroidx/compose/animation/core/v4;->L(Landroidx/compose/ui/unit/i$a;)Landroidx/compose/animation/core/b4;

    move-result-object p3

    const/16 p6, 0xc

    const/4 p7, 0x0

    const/4 p4, 0x0

    const/4 p5, 0x0

    .line 14
    invoke-direct/range {p1 .. p7}, Landroidx/compose/animation/core/c;-><init>(Ljava/lang/Object;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p1, p0, Landroidx/compose/material3/si;->C:Landroidx/compose/animation/core/c;

    .line 15
    new-instance p1, Landroidx/compose/material3/qi;

    invoke-direct {p1, p0}, Landroidx/compose/material3/qi;-><init>(Landroidx/compose/material3/si;)V

    invoke-static {p1}, Landroidx/compose/ui/draw/q;->a(Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/draw/i;

    move-result-object p1

    .line 16
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    check-cast p1, Landroidx/compose/ui/draw/i;

    iput-object p1, p0, Landroidx/compose/material3/si;->D:Landroidx/compose/ui/draw/i;

    return-void
.end method

.method public synthetic constructor <init>(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;FFLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p7}, Landroidx/compose/material3/si;-><init>(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;FF)V

    return-void
.end method

.method public static final synthetic Ac(Landroidx/compose/material3/si;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/material3/si;->Hc()V

    .line 4
    return-void
.end method

.method public static final synthetic Bc(Landroidx/compose/material3/si;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/compose/material3/si;->t:Z

    .line 3
    return p0
.end method

.method public static final synthetic Cc(Landroidx/compose/material3/si;Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/material3/si;->x:Z

    .line 3
    return-void
.end method

.method public static final synthetic Dc(Landroidx/compose/material3/si;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/material3/si;->Jc(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final Ec(Landroidx/compose/material3/si;Landroidx/compose/ui/draw/k;)Landroidx/compose/ui/draw/r;
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/si;->C:Landroidx/compose/animation/core/c;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/unit/i;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/unit/i;->u()F

    .line 12
    move-result v0

    .line 13
    invoke-virtual {p1}, Landroidx/compose/ui/draw/k;->a()F

    .line 16
    move-result v1

    .line 17
    mul-float/2addr v1, v0

    .line 18
    invoke-static {}, Landroidx/compose/ui/graphics/c1;->a()Landroidx/compose/ui/graphics/d4;

    .line 21
    move-result-object v0

    .line 22
    invoke-direct {p0}, Landroidx/compose/material3/si;->w4()Landroidx/compose/ui/graphics/j5;

    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {p1}, Landroidx/compose/ui/draw/k;->e()J

    .line 29
    move-result-wide v3

    .line 30
    invoke-virtual {p1}, Landroidx/compose/ui/draw/k;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 33
    move-result-object v5

    .line 34
    invoke-interface {v2, v3, v4, v5, p1}, Landroidx/compose/ui/graphics/j5;->a(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;

    .line 37
    move-result-object v2

    .line 38
    invoke-static {v0, v2}, Landroidx/compose/ui/graphics/z3;->a(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/y3;)V

    .line 41
    invoke-static {}, Landroidx/compose/ui/graphics/c1;->a()Landroidx/compose/ui/graphics/d4;

    .line 44
    move-result-object v2

    .line 45
    new-instance v3, Lo0/j;

    .line 47
    invoke-virtual {p1}, Landroidx/compose/ui/draw/k;->e()J

    .line 50
    move-result-wide v4

    .line 51
    const-wide v6, 0xffffffffL

    .line 56
    and-long/2addr v4, v6

    .line 57
    long-to-int v4, v4

    .line 58
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 61
    move-result v4

    .line 62
    sub-float/2addr v4, v1

    .line 63
    invoke-virtual {p1}, Landroidx/compose/ui/draw/k;->e()J

    .line 66
    move-result-wide v8

    .line 67
    const/16 v1, 0x20

    .line 69
    shr-long/2addr v8, v1

    .line 70
    long-to-int v1, v8

    .line 71
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 74
    move-result v1

    .line 75
    invoke-virtual {p1}, Landroidx/compose/ui/draw/k;->e()J

    .line 78
    move-result-wide v8

    .line 79
    and-long v5, v8, v6

    .line 81
    long-to-int v5, v5

    .line 82
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 85
    move-result v5

    .line 86
    const/4 v6, 0x0

    .line 87
    invoke-direct {v3, v6, v4, v1, v5}, Lo0/j;-><init>(FFFF)V

    .line 90
    const/4 v1, 0x2

    .line 91
    const/4 v4, 0x0

    .line 92
    invoke-static {v2, v3, v4, v1, v4}, Landroidx/compose/ui/graphics/d4;->s(Landroidx/compose/ui/graphics/d4;Lo0/j;Landroidx/compose/ui/graphics/d4$c;ILjava/lang/Object;)V

    .line 95
    invoke-interface {v2, v0}, Landroidx/compose/ui/graphics/d4;->r(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;

    .line 98
    move-result-object v0

    .line 99
    new-instance v1, Landroidx/compose/material3/ri;

    .line 101
    invoke-direct {v1, v0, p0}, Landroidx/compose/material3/ri;-><init>(Landroidx/compose/ui/graphics/d4;Landroidx/compose/material3/si;)V

    .line 104
    invoke-virtual {p1, v1}, Landroidx/compose/ui/draw/k;->O(Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/draw/r;

    .line 107
    move-result-object p0

    .line 108
    return-object p0
.end method

.method private static final Fc(Landroidx/compose/ui/graphics/d4;Landroidx/compose/material3/si;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;
    .locals 9

    .prologue
    .line 1
    invoke-interface {p2}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 4
    new-instance v2, Landroidx/compose/ui/graphics/l5;

    .line 6
    iget-object p1, p1, Landroidx/compose/material3/si;->A:Landroidx/compose/animation/core/c;

    .line 8
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 11
    invoke-virtual {p1}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroidx/compose/ui/graphics/h2;

    .line 17
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 20
    move-result-wide v0

    .line 21
    const/4 p1, 0x0

    .line 22
    invoke-direct {v2, v0, v1, p1}, Landroidx/compose/ui/graphics/l5;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 25
    const/4 v5, 0x0

    .line 26
    const/4 v6, 0x0

    .line 27
    const/4 v3, 0x0

    .line 28
    const/4 v4, 0x0

    .line 29
    const/16 v7, 0x3c

    .line 31
    const/4 v8, 0x0

    .line 32
    move-object v1, p0

    .line 33
    move-object v0, p2

    .line 34
    invoke-static/range {v0 .. v8}, Landroidx/compose/ui/graphics/drawscope/f;->Q4(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    return-object p0
.end method

.method private final Gc()Landroidx/compose/material3/j40;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/si;->z:Landroidx/compose/material3/j40;

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object v0, Landroidx/compose/material3/n40;->a:Landroidx/compose/material3/n40;

    .line 7
    invoke-static {}, Landroidx/compose/material3/r6;->p()Landroidx/compose/runtime/g6;

    .line 10
    move-result-object v1

    .line 11
    invoke-static {p0, v1}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Landroidx/compose/material3/o6;

    .line 17
    invoke-static {}, Landroidx/compose/foundation/text/selection/x5;->c()Landroidx/compose/runtime/g6;

    .line 20
    move-result-object v2

    .line 21
    invoke-static {p0, v2}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Landroidx/compose/foundation/text/selection/v5;

    .line 27
    invoke-virtual {v0, v1, v2}, Landroidx/compose/material3/n40;->q(Landroidx/compose/material3/o6;Landroidx/compose/foundation/text/selection/v5;)Landroidx/compose/material3/j40;

    .line 30
    move-result-object v0

    .line 31
    :cond_0
    return-object v0
.end method

.method private final Hc()V
    .locals 13

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 4
    move-result-object v0

    .line 5
    new-instance v3, Landroidx/compose/material3/si$a;

    .line 7
    const/4 v6, 0x0

    .line 8
    invoke-direct {v3, p0, v6}, Landroidx/compose/material3/si$a;-><init>(Landroidx/compose/material3/si;Lkotlin/coroutines/Continuation;)V

    .line 11
    const/4 v4, 0x3

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 18
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 21
    move-result-object v7

    .line 22
    new-instance v10, Landroidx/compose/material3/si$b;

    .line 24
    invoke-direct {v10, p0, v6}, Landroidx/compose/material3/si$b;-><init>(Landroidx/compose/material3/si;Lkotlin/coroutines/Continuation;)V

    .line 27
    const/4 v11, 0x3

    .line 28
    const/4 v12, 0x0

    .line 29
    const/4 v8, 0x0

    .line 30
    const/4 v9, 0x0

    .line 31
    invoke-static/range {v7 .. v12}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 34
    return-void
.end method

.method private final Ic(Landroidx/compose/ui/graphics/j5;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/si;->B:Landroidx/compose/ui/graphics/j5;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iput-object p1, p0, Landroidx/compose/material3/si;->B:Landroidx/compose/ui/graphics/j5;

    .line 11
    iget-object p1, p0, Landroidx/compose/material3/si;->D:Landroidx/compose/ui/draw/i;

    .line 13
    invoke-interface {p1}, Landroidx/compose/ui/draw/i;->d9()V

    .line 16
    :cond_0
    return-void
.end method

.method private final Jc(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/compose/material3/si;->x:Z

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    iget-object v1, p0, Landroidx/compose/material3/si;->u:Landroidx/compose/foundation/interaction/h;

    .line 11
    invoke-interface {v1}, Landroidx/compose/foundation/interaction/h;->c()Lkotlinx/coroutines/flow/i;

    .line 14
    move-result-object v1

    .line 15
    new-instance v2, Landroidx/compose/material3/si$d;

    .line 17
    invoke-direct {v2, v0, p0}, Landroidx/compose/material3/si$d;-><init>(Ljava/util/List;Landroidx/compose/material3/si;)V

    .line 20
    invoke-interface {v1, v2, p1}, Lkotlinx/coroutines/flow/i;->collect(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 23
    move-result-object p1

    .line 24
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 26
    if-ne p1, v0, :cond_0

    .line 28
    return-object p1

    .line 29
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    return-object p1
.end method

.method public static synthetic rc(Landroidx/compose/material3/si;Landroidx/compose/ui/draw/k;)Landroidx/compose/ui/draw/r;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/si;->Ec(Landroidx/compose/material3/si;Landroidx/compose/ui/draw/k;)Landroidx/compose/ui/draw/r;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic sc(Landroidx/compose/ui/graphics/d4;Landroidx/compose/material3/si;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/si;->Fc(Landroidx/compose/ui/graphics/d4;Landroidx/compose/material3/si;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic tc(Landroidx/compose/material3/si;)Landroidx/compose/animation/core/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/material3/si;->A:Landroidx/compose/animation/core/c;

    .line 3
    return-object p0
.end method

.method public static final synthetic uc(Landroidx/compose/material3/si;)Landroidx/compose/material3/j40;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/material3/si;->Gc()Landroidx/compose/material3/j40;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic vc(Landroidx/compose/material3/si;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/compose/material3/si;->s:Z

    .line 3
    return p0
.end method

.method private final w4()Landroidx/compose/ui/graphics/j5;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/si;->B:Landroidx/compose/ui/graphics/j5;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-static {}, Landroidx/compose/material3/dx;->h()Landroidx/compose/runtime/g6;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {p0, v0}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroidx/compose/material3/bx;

    .line 15
    sget-object v1, Lc0/v0;->a:Lc0/v0;

    .line 17
    invoke-virtual {v1}, Lc0/v0;->e()Lc0/j2;

    .line 20
    move-result-object v1

    .line 21
    invoke-static {v0, v1}, Landroidx/compose/material3/dx;->g(Landroidx/compose/material3/bx;Lc0/j2;)Landroidx/compose/ui/graphics/j5;

    .line 24
    move-result-object v0

    .line 25
    :cond_0
    return-object v0
.end method

.method public static final synthetic wc(Landroidx/compose/material3/si;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/compose/material3/si;->x:Z

    .line 3
    return p0
.end method

.method public static final synthetic xc(Landroidx/compose/material3/si;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/compose/material3/si;->v:F

    .line 3
    return p0
.end method

.method public static final synthetic yc(Landroidx/compose/material3/si;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/compose/material3/si;->w:F

    .line 3
    return p0
.end method

.method public static final synthetic zc(Landroidx/compose/material3/si;)Landroidx/compose/animation/core/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/material3/si;->C:Landroidx/compose/animation/core/c;

    .line 3
    return-object p0
.end method


# virtual methods
.method public Ib()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final Kc(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;FF)V
    .locals 8
    .param p3    # Landroidx/compose/foundation/interaction/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/material3/j40;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/si;->s:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, p1, :cond_0

    .line 6
    iput-boolean p1, p0, Landroidx/compose/material3/si;->s:Z

    .line 8
    move p1, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    iget-boolean v0, p0, Landroidx/compose/material3/si;->t:Z

    .line 13
    if-eq v0, p2, :cond_1

    .line 15
    iput-boolean p2, p0, Landroidx/compose/material3/si;->t:Z

    .line 17
    move p1, v1

    .line 18
    :cond_1
    iget-object p2, p0, Landroidx/compose/material3/si;->u:Landroidx/compose/foundation/interaction/h;

    .line 20
    if-eq p2, p3, :cond_3

    .line 22
    iput-object p3, p0, Landroidx/compose/material3/si;->u:Landroidx/compose/foundation/interaction/h;

    .line 24
    iget-object p2, p0, Landroidx/compose/material3/si;->y:Lkotlinx/coroutines/m2;

    .line 26
    const/4 p3, 0x0

    .line 27
    if-eqz p2, :cond_2

    .line 29
    invoke-static {p2, p3, v1, p3}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 32
    :cond_2
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 35
    move-result-object v2

    .line 36
    new-instance v5, Landroidx/compose/material3/si$e;

    .line 38
    invoke-direct {v5, p0, p3}, Landroidx/compose/material3/si$e;-><init>(Landroidx/compose/material3/si;Lkotlin/coroutines/Continuation;)V

    .line 41
    const/4 v6, 0x3

    .line 42
    const/4 v7, 0x0

    .line 43
    const/4 v3, 0x0

    .line 44
    const/4 v4, 0x0

    .line 45
    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 48
    move-result-object p2

    .line 49
    iput-object p2, p0, Landroidx/compose/material3/si;->y:Lkotlinx/coroutines/m2;

    .line 51
    :cond_3
    iget-object p2, p0, Landroidx/compose/material3/si;->z:Landroidx/compose/material3/j40;

    .line 53
    invoke-static {p2, p4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    move-result p2

    .line 57
    if-nez p2, :cond_4

    .line 59
    iput-object p4, p0, Landroidx/compose/material3/si;->z:Landroidx/compose/material3/j40;

    .line 61
    move p1, v1

    .line 62
    :cond_4
    iget-object p2, p0, Landroidx/compose/material3/si;->B:Landroidx/compose/ui/graphics/j5;

    .line 64
    invoke-static {p2, p5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    move-result p2

    .line 68
    if-nez p2, :cond_5

    .line 70
    invoke-direct {p0, p5}, Landroidx/compose/material3/si;->Ic(Landroidx/compose/ui/graphics/j5;)V

    .line 73
    move p1, v1

    .line 74
    :cond_5
    iget p2, p0, Landroidx/compose/material3/si;->v:F

    .line 76
    invoke-static {p2, p6}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 79
    move-result p2

    .line 80
    if-nez p2, :cond_6

    .line 82
    iput p6, p0, Landroidx/compose/material3/si;->v:F

    .line 84
    move p1, v1

    .line 85
    :cond_6
    iget p2, p0, Landroidx/compose/material3/si;->w:F

    .line 87
    invoke-static {p2, p7}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 90
    move-result p2

    .line 91
    if-nez p2, :cond_7

    .line 93
    iput p7, p0, Landroidx/compose/material3/si;->w:F

    .line 95
    goto :goto_1

    .line 96
    :cond_7
    move v1, p1

    .line 97
    :goto_1
    if-eqz v1, :cond_8

    .line 99
    invoke-direct {p0}, Landroidx/compose/material3/si;->Hc()V

    .line 102
    :cond_8
    return-void
.end method

.method public Pb()V
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 4
    move-result-object v0

    .line 5
    new-instance v3, Landroidx/compose/material3/si$c;

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v3, p0, v1}, Landroidx/compose/material3/si$c;-><init>(Landroidx/compose/material3/si;Lkotlin/coroutines/Continuation;)V

    .line 11
    const/4 v4, 0x3

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Landroidx/compose/material3/si;->y:Lkotlinx/coroutines/m2;

    .line 20
    iget-object v0, p0, Landroidx/compose/material3/si;->A:Landroidx/compose/animation/core/c;

    .line 22
    if-nez v0, :cond_0

    .line 24
    invoke-direct {p0}, Landroidx/compose/material3/si;->Gc()Landroidx/compose/material3/j40;

    .line 27
    move-result-object v0

    .line 28
    iget-boolean v1, p0, Landroidx/compose/material3/si;->s:Z

    .line 30
    iget-boolean v2, p0, Landroidx/compose/material3/si;->t:Z

    .line 32
    iget-boolean v3, p0, Landroidx/compose/material3/si;->x:Z

    .line 34
    invoke-virtual {v0, v1, v2, v3}, Landroidx/compose/material3/j40;->X(ZZZ)J

    .line 37
    move-result-wide v0

    .line 38
    new-instance v2, Landroidx/compose/animation/core/c;

    .line 40
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 43
    move-result-object v3

    .line 44
    sget-object v4, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 46
    invoke-static {v4}, Landroidx/compose/animation/c0;->a(Landroidx/compose/ui/graphics/h2$a;)Lkotlin/jvm/functions/Function1;

    .line 49
    move-result-object v4

    .line 50
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->E(J)Landroidx/compose/ui/graphics/colorspace/c;

    .line 53
    move-result-object v0

    .line 54
    invoke-interface {v4, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    move-result-object v0

    .line 58
    move-object v4, v0

    .line 59
    check-cast v4, Landroidx/compose/animation/core/b4;

    .line 61
    const/16 v7, 0xc

    .line 63
    const/4 v8, 0x0

    .line 64
    const/4 v5, 0x0

    .line 65
    const/4 v6, 0x0

    .line 66
    invoke-direct/range {v2 .. v8}, Landroidx/compose/animation/core/c;-><init>(Ljava/lang/Object;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 69
    iput-object v2, p0, Landroidx/compose/material3/si;->A:Landroidx/compose/animation/core/c;

    .line 71
    :cond_0
    return-void
.end method
