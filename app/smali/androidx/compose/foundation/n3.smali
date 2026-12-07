.class final Landroidx/compose/foundation/n3;
.super Landroidx/compose/ui/node/m;
.source "AndroidOverscroll.android.kt"

# interfaces
.implements Landroidx/compose/ui/node/t;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/GlowOverscrollNode\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n*L\n1#1,1078:1\n61#2:1079\n57#2:1090\n57#2:1097\n61#2:1100\n70#3:1080\n53#3,3:1083\n53#3,3:1087\n60#3:1091\n53#3,3:1094\n60#3:1098\n70#3:1101\n53#3,3:1103\n60#3:1107\n70#3:1110\n23#4:1081\n23#4:1092\n23#4:1099\n23#4:1108\n30#5:1082\n30#5:1086\n30#5:1093\n30#5:1102\n65#6:1106\n69#6:1109\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/GlowOverscrollNode\n*L\n460#1:1079\n483#1:1090\n499#1:1097\n499#1:1100\n460#1:1080\n460#1:1083,3\n470#1:1087,3\n483#1:1091\n485#1:1094,3\n499#1:1098\n499#1:1101\n499#1:1103,3\n516#1:1107\n516#1:1110\n460#1:1081\n483#1:1092\n499#1:1099\n516#1:1108\n460#1:1082\n470#1:1086\n485#1:1093\n499#1:1102\n516#1:1106\n516#1:1109\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\t\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ#\u0010\u0013\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J#\u0010\u0016\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0014J#\u0010\u0018\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0014J#\u0010\u001a\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u0014J/\u0010 \u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u0013\u0010$\u001a\u00020#*\u00020\"H\u0016\u00a2\u0006\u0004\u0008$\u0010%R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010\'R\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008(\u0010)R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008*\u0010+\u00a8\u0006,"
    }
    d2 = {
        "Landroidx/compose/foundation/n3;",
        "Landroidx/compose/ui/node/m;",
        "Landroidx/compose/ui/node/t;",
        "Landroidx/compose/ui/node/j;",
        "pointerInputNode",
        "Landroidx/compose/foundation/f;",
        "overscrollEffect",
        "Landroidx/compose/foundation/q2;",
        "edgeEffectWrapper",
        "Landroidx/compose/foundation/layout/g8;",
        "glowDrawPadding",
        "<init>",
        "(Landroidx/compose/ui/node/j;Landroidx/compose/foundation/f;Landroidx/compose/foundation/q2;Landroidx/compose/foundation/layout/g8;)V",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "Landroid/widget/EdgeEffect;",
        "left",
        "Landroid/graphics/Canvas;",
        "canvas",
        "",
        "sc",
        "(Landroidx/compose/ui/graphics/drawscope/f;Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z",
        "top",
        "uc",
        "right",
        "tc",
        "bottom",
        "rc",
        "",
        "rotationDegrees",
        "Lo0/g;",
        "offset",
        "edgeEffect",
        "vc",
        "(FJLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "",
        "S",
        "(Landroidx/compose/ui/graphics/drawscope/c;)V",
        "s",
        "Landroidx/compose/foundation/f;",
        "t",
        "Landroidx/compose/foundation/q2;",
        "u",
        "Landroidx/compose/foundation/layout/g8;",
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
        "SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/GlowOverscrollNode\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n*L\n1#1,1078:1\n61#2:1079\n57#2:1090\n57#2:1097\n61#2:1100\n70#3:1080\n53#3,3:1083\n53#3,3:1087\n60#3:1091\n53#3,3:1094\n60#3:1098\n70#3:1101\n53#3,3:1103\n60#3:1107\n70#3:1110\n23#4:1081\n23#4:1092\n23#4:1099\n23#4:1108\n30#5:1082\n30#5:1086\n30#5:1093\n30#5:1102\n65#6:1106\n69#6:1109\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/GlowOverscrollNode\n*L\n460#1:1079\n483#1:1090\n499#1:1097\n499#1:1100\n460#1:1080\n460#1:1083,3\n470#1:1087,3\n483#1:1091\n485#1:1094,3\n499#1:1098\n499#1:1101\n499#1:1103,3\n516#1:1107\n516#1:1110\n460#1:1081\n483#1:1092\n499#1:1099\n516#1:1108\n460#1:1082\n470#1:1086\n485#1:1093\n499#1:1102\n516#1:1106\n516#1:1109\n*E\n"
    }
.end annotation


# instance fields
.field private final s:Landroidx/compose/foundation/f;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final t:Landroidx/compose/foundation/q2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final u:Landroidx/compose/foundation/layout/g8;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/ui/node/j;Landroidx/compose/foundation/f;Landroidx/compose/foundation/q2;Landroidx/compose/foundation/layout/g8;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/node/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/q2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/layout/g8;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/m;-><init>()V

    .line 4
    iput-object p2, p0, Landroidx/compose/foundation/n3;->s:Landroidx/compose/foundation/f;

    .line 6
    iput-object p3, p0, Landroidx/compose/foundation/n3;->t:Landroidx/compose/foundation/q2;

    .line 8
    iput-object p4, p0, Landroidx/compose/foundation/n3;->u:Landroidx/compose/foundation/layout/g8;

    .line 10
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 13
    return-void
.end method

.method private final rc(Landroidx/compose/ui/graphics/drawscope/f;Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/n3;->u:Landroidx/compose/foundation/layout/g8;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/layout/g8;->a()F

    .line 6
    move-result v0

    .line 7
    invoke-interface {p1, v0}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 10
    move-result v0

    .line 11
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 14
    move-result-wide v1

    .line 15
    const/16 v3, 0x20

    .line 17
    shr-long/2addr v1, v3

    .line 18
    long-to-int v1, v1

    .line 19
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 22
    move-result v1

    .line 23
    neg-float v1, v1

    .line 24
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 27
    move-result-wide v4

    .line 28
    const-wide v6, 0xffffffffL

    .line 33
    and-long/2addr v4, v6

    .line 34
    long-to-int p1, v4

    .line 35
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 38
    move-result p1

    .line 39
    neg-float p1, p1

    .line 40
    add-float/2addr p1, v0

    .line 41
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 44
    move-result v0

    .line 45
    int-to-long v0, v0

    .line 46
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 49
    move-result p1

    .line 50
    int-to-long v4, p1

    .line 51
    shl-long/2addr v0, v3

    .line 52
    and-long v2, v4, v6

    .line 54
    or-long v6, v0, v2

    .line 56
    const/high16 v5, 0x43340000    # 180.0f

    .line 58
    move-object v4, p0

    .line 59
    move-object v8, p2

    .line 60
    move-object v9, p3

    .line 61
    invoke-direct/range {v4 .. v9}, Landroidx/compose/foundation/n3;->vc(FJLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 64
    move-result p1

    .line 65
    return p1
.end method

.method private final sc(Landroidx/compose/ui/graphics/drawscope/f;Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z
    .locals 10

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0xffffffffL

    .line 10
    and-long/2addr v0, v2

    .line 11
    long-to-int v0, v0

    .line 12
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 15
    move-result v0

    .line 16
    neg-float v0, v0

    .line 17
    iget-object v1, p0, Landroidx/compose/foundation/n3;->u:Landroidx/compose/foundation/layout/g8;

    .line 19
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 22
    move-result-object v4

    .line 23
    invoke-interface {v1, v4}, Landroidx/compose/foundation/layout/g8;->b(Landroidx/compose/ui/unit/x;)F

    .line 26
    move-result v1

    .line 27
    invoke-interface {p1, v1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 30
    move-result p1

    .line 31
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 34
    move-result v0

    .line 35
    int-to-long v0, v0

    .line 36
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 39
    move-result p1

    .line 40
    int-to-long v4, p1

    .line 41
    const/16 p1, 0x20

    .line 43
    shl-long/2addr v0, p1

    .line 44
    and-long/2addr v2, v4

    .line 45
    or-long v6, v0, v2

    .line 47
    const/high16 v5, 0x43870000    # 270.0f

    .line 49
    move-object v4, p0

    .line 50
    move-object v8, p2

    .line 51
    move-object v9, p3

    .line 52
    invoke-direct/range {v4 .. v9}, Landroidx/compose/foundation/n3;->vc(FJLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 55
    move-result p1

    .line 56
    return p1
.end method

.method private final tc(Landroidx/compose/ui/graphics/drawscope/f;Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z
    .locals 10

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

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
    invoke-static {v0}, Lkotlin/math/MathKt;->L0(F)I

    .line 16
    move-result v0

    .line 17
    iget-object v1, p0, Landroidx/compose/foundation/n3;->u:Landroidx/compose/foundation/layout/g8;

    .line 19
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 22
    move-result-object v3

    .line 23
    invoke-interface {v1, v3}, Landroidx/compose/foundation/layout/g8;->c(Landroidx/compose/ui/unit/x;)F

    .line 26
    move-result v1

    .line 27
    int-to-float v0, v0

    .line 28
    neg-float v0, v0

    .line 29
    invoke-interface {p1, v1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 32
    move-result p1

    .line 33
    add-float/2addr p1, v0

    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 38
    move-result v0

    .line 39
    int-to-long v0, v0

    .line 40
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 43
    move-result p1

    .line 44
    int-to-long v3, p1

    .line 45
    shl-long/2addr v0, v2

    .line 46
    const-wide v5, 0xffffffffL

    .line 51
    and-long v2, v3, v5

    .line 53
    or-long v6, v0, v2

    .line 55
    const/high16 v5, 0x42b40000    # 90.0f

    .line 57
    move-object v4, p0

    .line 58
    move-object v8, p2

    .line 59
    move-object v9, p3

    .line 60
    invoke-direct/range {v4 .. v9}, Landroidx/compose/foundation/n3;->vc(FJLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 63
    move-result p1

    .line 64
    return p1
.end method

.method private final uc(Landroidx/compose/ui/graphics/drawscope/f;Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/n3;->u:Landroidx/compose/foundation/layout/g8;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/layout/g8;->d()F

    .line 6
    move-result v0

    .line 7
    invoke-interface {p1, v0}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 10
    move-result p1

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 15
    move-result v0

    .line 16
    int-to-long v0, v0

    .line 17
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 20
    move-result p1

    .line 21
    int-to-long v2, p1

    .line 22
    const/16 p1, 0x20

    .line 24
    shl-long/2addr v0, p1

    .line 25
    const-wide v4, 0xffffffffL

    .line 30
    and-long/2addr v2, v4

    .line 31
    or-long v6, v0, v2

    .line 33
    const/4 v5, 0x0

    .line 34
    move-object v4, p0

    .line 35
    move-object v8, p2

    .line 36
    move-object v9, p3

    .line 37
    invoke-direct/range {v4 .. v9}, Landroidx/compose/foundation/n3;->vc(FJLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 40
    move-result p1

    .line 41
    return p1
.end method

.method private final vc(FJLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p5}, Landroid/graphics/Canvas;->save()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p5, p1}, Landroid/graphics/Canvas;->rotate(F)V

    .line 8
    const/16 p1, 0x20

    .line 10
    shr-long v1, p2, p1

    .line 12
    long-to-int p1, v1

    .line 13
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 16
    move-result p1

    .line 17
    const-wide v1, 0xffffffffL

    .line 22
    and-long/2addr p2, v1

    .line 23
    long-to-int p2, p2

    .line 24
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 27
    move-result p2

    .line 28
    invoke-virtual {p5, p1, p2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 31
    invoke-virtual {p4, p5}, Landroid/widget/EdgeEffect;->draw(Landroid/graphics/Canvas;)Z

    .line 34
    move-result p1

    .line 35
    invoke-virtual {p5, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 38
    return p1
.end method


# virtual methods
.method public S(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 6
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/n3;->s:Landroidx/compose/foundation/f;

    .line 3
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 6
    move-result-wide v1

    .line 7
    invoke-virtual {v0, v1, v2}, Landroidx/compose/foundation/f;->p(J)V

    .line 10
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 13
    move-result-wide v0

    .line 14
    invoke-static {v0, v1}, Lo0/n;->v(J)Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 20
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 23
    return-void

    .line 24
    :cond_0
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 27
    iget-object v0, p0, Landroidx/compose/foundation/n3;->s:Landroidx/compose/foundation/f;

    .line 29
    invoke-virtual {v0}, Landroidx/compose/foundation/f;->h()Landroidx/compose/runtime/e5;

    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 36
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 39
    move-result-object v0

    .line 40
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 43
    move-result-object v0

    .line 44
    invoke-static {v0}, Landroidx/compose/ui/graphics/h0;->e(Landroidx/compose/ui/graphics/z1;)Landroid/graphics/Canvas;

    .line 47
    move-result-object v0

    .line 48
    iget-object v1, p0, Landroidx/compose/foundation/n3;->t:Landroidx/compose/foundation/q2;

    .line 50
    invoke-virtual {v1}, Landroidx/compose/foundation/q2;->t()Z

    .line 53
    move-result v2

    .line 54
    const/4 v3, 0x0

    .line 55
    if-eqz v2, :cond_1

    .line 57
    invoke-virtual {v1}, Landroidx/compose/foundation/q2;->j()Landroid/widget/EdgeEffect;

    .line 60
    move-result-object v2

    .line 61
    invoke-direct {p0, p1, v2, v0}, Landroidx/compose/foundation/n3;->sc(Landroidx/compose/ui/graphics/drawscope/f;Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 64
    move-result v2

    .line 65
    goto :goto_0

    .line 66
    :cond_1
    move v2, v3

    .line 67
    :goto_0
    invoke-virtual {v1}, Landroidx/compose/foundation/q2;->A()Z

    .line 70
    move-result v4

    .line 71
    const/4 v5, 0x1

    .line 72
    if-eqz v4, :cond_4

    .line 74
    invoke-virtual {v1}, Landroidx/compose/foundation/q2;->n()Landroid/widget/EdgeEffect;

    .line 77
    move-result-object v4

    .line 78
    invoke-direct {p0, p1, v4, v0}, Landroidx/compose/foundation/n3;->uc(Landroidx/compose/ui/graphics/drawscope/f;Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 81
    move-result v4

    .line 82
    if-nez v4, :cond_3

    .line 84
    if-eqz v2, :cond_2

    .line 86
    goto :goto_1

    .line 87
    :cond_2
    move v2, v3

    .line 88
    goto :goto_2

    .line 89
    :cond_3
    :goto_1
    move v2, v5

    .line 90
    :cond_4
    :goto_2
    invoke-virtual {v1}, Landroidx/compose/foundation/q2;->w()Z

    .line 93
    move-result v4

    .line 94
    if-eqz v4, :cond_7

    .line 96
    invoke-virtual {v1}, Landroidx/compose/foundation/q2;->l()Landroid/widget/EdgeEffect;

    .line 99
    move-result-object v4

    .line 100
    invoke-direct {p0, p1, v4, v0}, Landroidx/compose/foundation/n3;->tc(Landroidx/compose/ui/graphics/drawscope/f;Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 103
    move-result v4

    .line 104
    if-nez v4, :cond_6

    .line 106
    if-eqz v2, :cond_5

    .line 108
    goto :goto_3

    .line 109
    :cond_5
    move v2, v3

    .line 110
    goto :goto_4

    .line 111
    :cond_6
    :goto_3
    move v2, v5

    .line 112
    :cond_7
    :goto_4
    invoke-virtual {v1}, Landroidx/compose/foundation/q2;->q()Z

    .line 115
    move-result v4

    .line 116
    if-eqz v4, :cond_a

    .line 118
    invoke-virtual {v1}, Landroidx/compose/foundation/q2;->h()Landroid/widget/EdgeEffect;

    .line 121
    move-result-object v1

    .line 122
    invoke-direct {p0, p1, v1, v0}, Landroidx/compose/foundation/n3;->rc(Landroidx/compose/ui/graphics/drawscope/f;Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 125
    move-result p1

    .line 126
    if-nez p1, :cond_8

    .line 128
    if-eqz v2, :cond_9

    .line 130
    :cond_8
    move v3, v5

    .line 131
    :cond_9
    move v2, v3

    .line 132
    :cond_a
    if-eqz v2, :cond_b

    .line 134
    iget-object p1, p0, Landroidx/compose/foundation/n3;->s:Landroidx/compose/foundation/f;

    .line 136
    invoke-virtual {p1}, Landroidx/compose/foundation/f;->i()V

    .line 139
    :cond_b
    return-void
.end method
