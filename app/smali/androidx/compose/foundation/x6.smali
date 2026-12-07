.class final Landroidx/compose/foundation/x6;
.super Landroidx/compose/ui/node/m;
.source "AndroidOverscroll.android.kt"

# interfaces
.implements Landroidx/compose/ui/node/t;


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1f
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/StretchOverscrollNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,1078:1\n1#2:1079\n69#3:1080\n65#3:1083\n69#3:1086\n65#3:1089\n70#4:1081\n60#4:1084\n70#4:1087\n60#4:1090\n23#5:1082\n23#5:1085\n23#5:1088\n23#5:1091\n293#6,27:1092\n120#6,7:1119\n321#6,10:1126\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/StretchOverscrollNode\n*L\n277#1:1080\n294#1:1083\n311#1:1086\n329#1:1089\n277#1:1081\n294#1:1084\n311#1:1087\n329#1:1090\n277#1:1082\n294#1:1085\n311#1:1088\n329#1:1091\n347#1:1092,27\n348#1:1119,7\n347#1:1126,10\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u0014J\'\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0013\u0010\"\u001a\u00020!*\u00020 H\u0016\u00a2\u0006\u0004\u0008\"\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008$\u0010%R\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010\'R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008)\u0010*R\u0014\u0010.\u001a\u00020(8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008,\u0010-\u00a8\u0006/"
    }
    d2 = {
        "Landroidx/compose/foundation/x6;",
        "Landroidx/compose/ui/node/m;",
        "Landroidx/compose/ui/node/t;",
        "Landroidx/compose/ui/node/j;",
        "pointerInputNode",
        "Landroidx/compose/foundation/f;",
        "overscrollEffect",
        "Landroidx/compose/foundation/q2;",
        "edgeEffectWrapper",
        "<init>",
        "(Landroidx/compose/ui/node/j;Landroidx/compose/foundation/f;Landroidx/compose/foundation/q2;)V",
        "",
        "yc",
        "()Z",
        "xc",
        "Landroid/widget/EdgeEffect;",
        "left",
        "Landroid/graphics/Canvas;",
        "canvas",
        "sc",
        "(Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z",
        "top",
        "uc",
        "right",
        "tc",
        "bottom",
        "rc",
        "",
        "rotationDegrees",
        "edgeEffect",
        "vc",
        "(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "",
        "S",
        "(Landroidx/compose/ui/graphics/drawscope/c;)V",
        "s",
        "Landroidx/compose/foundation/f;",
        "t",
        "Landroidx/compose/foundation/q2;",
        "Landroid/graphics/RenderNode;",
        "u",
        "Landroid/graphics/RenderNode;",
        "_renderNode",
        "wc",
        "()Landroid/graphics/RenderNode;",
        "renderNode",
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
        "SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/StretchOverscrollNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,1078:1\n1#2:1079\n69#3:1080\n65#3:1083\n69#3:1086\n65#3:1089\n70#4:1081\n60#4:1084\n70#4:1087\n60#4:1090\n23#5:1082\n23#5:1085\n23#5:1088\n23#5:1091\n293#6,27:1092\n120#6,7:1119\n321#6,10:1126\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/StretchOverscrollNode\n*L\n277#1:1080\n294#1:1083\n311#1:1086\n329#1:1089\n277#1:1081\n294#1:1084\n311#1:1087\n329#1:1090\n277#1:1082\n294#1:1085\n311#1:1088\n329#1:1091\n347#1:1092,27\n348#1:1119,7\n347#1:1126,10\n*E\n"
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

.field private u:Landroid/graphics/RenderNode;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/ui/node/j;Landroidx/compose/foundation/f;Landroidx/compose/foundation/q2;)V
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

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/m;-><init>()V

    .line 4
    iput-object p2, p0, Landroidx/compose/foundation/x6;->s:Landroidx/compose/foundation/f;

    .line 6
    iput-object p3, p0, Landroidx/compose/foundation/x6;->t:Landroidx/compose/foundation/q2;

    .line 8
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 11
    return-void
.end method

.method private final rc(Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z
    .locals 1

    .prologue
    .line 1
    const/high16 v0, 0x43340000    # 180.0f

    .line 3
    invoke-direct {p0, v0, p1, p2}, Landroidx/compose/foundation/x6;->vc(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method private final sc(Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z
    .locals 1

    .prologue
    .line 1
    const/high16 v0, 0x43870000    # 270.0f

    .line 3
    invoke-direct {p0, v0, p1, p2}, Landroidx/compose/foundation/x6;->vc(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method private final tc(Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z
    .locals 1

    .prologue
    .line 1
    const/high16 v0, 0x42b40000    # 90.0f

    .line 3
    invoke-direct {p0, v0, p1, p2}, Landroidx/compose/foundation/x6;->vc(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method private final uc(Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0, p1, p2}, Landroidx/compose/foundation/x6;->vc(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method private final vc(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, p1, v0

    .line 4
    if-nez v0, :cond_0

    .line 6
    invoke-virtual {p2, p3}, Landroid/widget/EdgeEffect;->draw(Landroid/graphics/Canvas;)Z

    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :cond_0
    invoke-virtual {p3}, Landroid/graphics/Canvas;->save()I

    .line 14
    move-result v0

    .line 15
    invoke-virtual {p3, p1}, Landroid/graphics/Canvas;->rotate(F)V

    .line 18
    invoke-virtual {p2, p3}, Landroid/widget/EdgeEffect;->draw(Landroid/graphics/Canvas;)Z

    .line 21
    move-result p1

    .line 22
    invoke-virtual {p3, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 25
    return p1
.end method

.method private final wc()Landroid/graphics/RenderNode;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/x6;->u:Landroid/graphics/RenderNode;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const-string v0, "AndroidEdgeEffectOverscrollEffect"

    .line 7
    invoke-static {v0}, Landroidx/compose/foundation/w6;->a(Ljava/lang/String;)Landroid/graphics/RenderNode;

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Landroidx/compose/foundation/x6;->u:Landroid/graphics/RenderNode;

    .line 13
    :cond_0
    return-object v0
.end method

.method private final xc()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/x6;->t:Landroidx/compose/foundation/q2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/q2;->t()Z

    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_1

    .line 9
    invoke-virtual {v0}, Landroidx/compose/foundation/q2;->u()Z

    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_1

    .line 15
    invoke-virtual {v0}, Landroidx/compose/foundation/q2;->w()Z

    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_1

    .line 21
    invoke-virtual {v0}, Landroidx/compose/foundation/q2;->x()Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    return v0

    .line 30
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 31
    return v0
.end method

.method private final yc()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/x6;->t:Landroidx/compose/foundation/q2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/q2;->A()Z

    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_1

    .line 9
    invoke-virtual {v0}, Landroidx/compose/foundation/q2;->B()Z

    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_1

    .line 15
    invoke-virtual {v0}, Landroidx/compose/foundation/q2;->q()Z

    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_1

    .line 21
    invoke-virtual {v0}, Landroidx/compose/foundation/q2;->r()Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    return v0

    .line 30
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 31
    return v0
.end method


# virtual methods
.method public S(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 19
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v2, p1

    .line 5
    iget-object v0, v1, Landroidx/compose/foundation/x6;->s:Landroidx/compose/foundation/f;

    .line 7
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 10
    move-result-wide v3

    .line 11
    invoke-virtual {v0, v3, v4}, Landroidx/compose/foundation/f;->p(J)V

    .line 14
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0}, Landroidx/compose/ui/graphics/h0;->e(Landroidx/compose/ui/graphics/z1;)Landroid/graphics/Canvas;

    .line 25
    move-result-object v0

    .line 26
    iget-object v3, v1, Landroidx/compose/foundation/x6;->s:Landroidx/compose/foundation/f;

    .line 28
    invoke-virtual {v3}, Landroidx/compose/foundation/f;->h()Landroidx/compose/runtime/e5;

    .line 31
    move-result-object v3

    .line 32
    invoke-interface {v3}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 35
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 38
    move-result-wide v3

    .line 39
    invoke-static {v3, v4}, Lo0/n;->v(J)Z

    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_0

    .line 45
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 48
    return-void

    .line 49
    :cond_0
    invoke-virtual {v0}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    .line 52
    move-result v3

    .line 53
    if-nez v3, :cond_1

    .line 55
    iget-object v0, v1, Landroidx/compose/foundation/x6;->t:Landroidx/compose/foundation/q2;

    .line 57
    invoke-virtual {v0}, Landroidx/compose/foundation/q2;->f()V

    .line 60
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 63
    return-void

    .line 64
    :cond_1
    invoke-static {}, Landroidx/compose/foundation/d2;->b()F

    .line 67
    move-result v3

    .line 68
    invoke-interface {v2, v3}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 71
    move-result v3

    .line 72
    iget-object v4, v1, Landroidx/compose/foundation/x6;->t:Landroidx/compose/foundation/q2;

    .line 74
    invoke-direct {v1}, Landroidx/compose/foundation/x6;->yc()Z

    .line 77
    move-result v5

    .line 78
    invoke-direct {v1}, Landroidx/compose/foundation/x6;->xc()Z

    .line 81
    move-result v6

    .line 82
    const/4 v7, 0x0

    .line 83
    if-eqz v5, :cond_2

    .line 85
    if-eqz v6, :cond_2

    .line 87
    invoke-direct {v1}, Landroidx/compose/foundation/x6;->wc()Landroid/graphics/RenderNode;

    .line 90
    move-result-object v8

    .line 91
    invoke-virtual {v0}, Landroid/graphics/Canvas;->getWidth()I

    .line 94
    move-result v9

    .line 95
    invoke-virtual {v0}, Landroid/graphics/Canvas;->getHeight()I

    .line 98
    move-result v10

    .line 99
    invoke-static {v8, v7, v7, v9, v10}, Landroidx/compose/foundation/s6;->a(Landroid/graphics/RenderNode;IIII)Z

    .line 102
    goto :goto_0

    .line 103
    :cond_2
    if-eqz v5, :cond_3

    .line 105
    invoke-direct {v1}, Landroidx/compose/foundation/x6;->wc()Landroid/graphics/RenderNode;

    .line 108
    move-result-object v8

    .line 109
    invoke-virtual {v0}, Landroid/graphics/Canvas;->getWidth()I

    .line 112
    move-result v9

    .line 113
    invoke-static {v3}, Lkotlin/math/MathKt;->L0(F)I

    .line 116
    move-result v10

    .line 117
    mul-int/lit8 v10, v10, 0x2

    .line 119
    add-int/2addr v10, v9

    .line 120
    invoke-virtual {v0}, Landroid/graphics/Canvas;->getHeight()I

    .line 123
    move-result v9

    .line 124
    invoke-static {v8, v7, v7, v10, v9}, Landroidx/compose/foundation/s6;->a(Landroid/graphics/RenderNode;IIII)Z

    .line 127
    goto :goto_0

    .line 128
    :cond_3
    if-eqz v6, :cond_17

    .line 130
    invoke-direct {v1}, Landroidx/compose/foundation/x6;->wc()Landroid/graphics/RenderNode;

    .line 133
    move-result-object v8

    .line 134
    invoke-virtual {v0}, Landroid/graphics/Canvas;->getWidth()I

    .line 137
    move-result v9

    .line 138
    invoke-virtual {v0}, Landroid/graphics/Canvas;->getHeight()I

    .line 141
    move-result v10

    .line 142
    invoke-static {v3}, Lkotlin/math/MathKt;->L0(F)I

    .line 145
    move-result v11

    .line 146
    mul-int/lit8 v11, v11, 0x2

    .line 148
    add-int/2addr v11, v10

    .line 149
    invoke-static {v8, v7, v7, v9, v11}, Landroidx/compose/foundation/s6;->a(Landroid/graphics/RenderNode;IIII)Z

    .line 152
    :goto_0
    invoke-direct {v1}, Landroidx/compose/foundation/x6;->wc()Landroid/graphics/RenderNode;

    .line 155
    move-result-object v8

    .line 156
    invoke-static {v8}, Landroidx/compose/foundation/t6;->a(Landroid/graphics/RenderNode;)Landroid/graphics/RecordingCanvas;

    .line 159
    move-result-object v8

    .line 160
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->u()Z

    .line 163
    move-result v9

    .line 164
    if-eqz v9, :cond_4

    .line 166
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->k()Landroid/widget/EdgeEffect;

    .line 169
    move-result-object v9

    .line 170
    invoke-direct {v1, v9, v8}, Landroidx/compose/foundation/x6;->tc(Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 173
    invoke-virtual {v9}, Landroid/widget/EdgeEffect;->finish()V

    .line 176
    :cond_4
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->t()Z

    .line 179
    move-result v9

    .line 180
    const-wide v10, 0xffffffffL

    .line 185
    const/4 v12, 0x1

    .line 186
    if-eqz v9, :cond_6

    .line 188
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->j()Landroid/widget/EdgeEffect;

    .line 191
    move-result-object v9

    .line 192
    const/high16 v13, 0x43870000    # 270.0f

    .line 194
    invoke-direct {v1, v13, v9, v8}, Landroidx/compose/foundation/x6;->vc(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 197
    move-result v13

    .line 198
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->v()Z

    .line 201
    move-result v14

    .line 202
    if-eqz v14, :cond_5

    .line 204
    iget-object v14, v1, Landroidx/compose/foundation/x6;->s:Landroidx/compose/foundation/f;

    .line 206
    invoke-virtual {v14}, Landroidx/compose/foundation/f;->e()J

    .line 209
    move-result-wide v14

    .line 210
    and-long/2addr v14, v10

    .line 211
    long-to-int v14, v14

    .line 212
    invoke-static {v14}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 215
    move-result v14

    .line 216
    sget-object v15, Landroidx/compose/foundation/o2;->a:Landroidx/compose/foundation/o2;

    .line 218
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->k()Landroid/widget/EdgeEffect;

    .line 221
    move-result-object v7

    .line 222
    invoke-virtual {v15, v9}, Landroidx/compose/foundation/o2;->c(Landroid/widget/EdgeEffect;)F

    .line 225
    move-result v9

    .line 226
    move-wide/from16 v17, v10

    .line 228
    int-to-float v10, v12

    .line 229
    sub-float/2addr v10, v14

    .line 230
    invoke-virtual {v15, v7, v9, v10}, Landroidx/compose/foundation/o2;->e(Landroid/widget/EdgeEffect;FF)F

    .line 233
    goto :goto_1

    .line 234
    :cond_5
    move-wide/from16 v17, v10

    .line 236
    goto :goto_1

    .line 237
    :cond_6
    move-wide/from16 v17, v10

    .line 239
    const/4 v13, 0x0

    .line 240
    :goto_1
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->B()Z

    .line 243
    move-result v7

    .line 244
    if-eqz v7, :cond_7

    .line 246
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->o()Landroid/widget/EdgeEffect;

    .line 249
    move-result-object v7

    .line 250
    invoke-direct {v1, v7, v8}, Landroidx/compose/foundation/x6;->rc(Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 253
    invoke-virtual {v7}, Landroid/widget/EdgeEffect;->finish()V

    .line 256
    :cond_7
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->A()Z

    .line 259
    move-result v7

    .line 260
    const/16 v9, 0x20

    .line 262
    const/4 v10, 0x0

    .line 263
    if-eqz v7, :cond_a

    .line 265
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->n()Landroid/widget/EdgeEffect;

    .line 268
    move-result-object v7

    .line 269
    invoke-direct {v1, v10, v7, v8}, Landroidx/compose/foundation/x6;->vc(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 272
    move-result v11

    .line 273
    if-nez v11, :cond_9

    .line 275
    if-eqz v13, :cond_8

    .line 277
    goto :goto_2

    .line 278
    :cond_8
    const/4 v13, 0x0

    .line 279
    goto :goto_3

    .line 280
    :cond_9
    :goto_2
    move v13, v12

    .line 281
    :goto_3
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->C()Z

    .line 284
    move-result v11

    .line 285
    if-eqz v11, :cond_a

    .line 287
    iget-object v11, v1, Landroidx/compose/foundation/x6;->s:Landroidx/compose/foundation/f;

    .line 289
    invoke-virtual {v11}, Landroidx/compose/foundation/f;->e()J

    .line 292
    move-result-wide v14

    .line 293
    shr-long/2addr v14, v9

    .line 294
    long-to-int v11, v14

    .line 295
    invoke-static {v11}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 298
    move-result v11

    .line 299
    sget-object v14, Landroidx/compose/foundation/o2;->a:Landroidx/compose/foundation/o2;

    .line 301
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->o()Landroid/widget/EdgeEffect;

    .line 304
    move-result-object v15

    .line 305
    invoke-virtual {v14, v7}, Landroidx/compose/foundation/o2;->c(Landroid/widget/EdgeEffect;)F

    .line 308
    move-result v7

    .line 309
    invoke-virtual {v14, v15, v7, v11}, Landroidx/compose/foundation/o2;->e(Landroid/widget/EdgeEffect;FF)F

    .line 312
    :cond_a
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->x()Z

    .line 315
    move-result v7

    .line 316
    if-eqz v7, :cond_b

    .line 318
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->m()Landroid/widget/EdgeEffect;

    .line 321
    move-result-object v7

    .line 322
    invoke-direct {v1, v7, v8}, Landroidx/compose/foundation/x6;->sc(Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 325
    invoke-virtual {v7}, Landroid/widget/EdgeEffect;->finish()V

    .line 328
    :cond_b
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->w()Z

    .line 331
    move-result v7

    .line 332
    if-eqz v7, :cond_e

    .line 334
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->l()Landroid/widget/EdgeEffect;

    .line 337
    move-result-object v7

    .line 338
    const/high16 v11, 0x42b40000    # 90.0f

    .line 340
    invoke-direct {v1, v11, v7, v8}, Landroidx/compose/foundation/x6;->vc(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 343
    move-result v11

    .line 344
    if-nez v11, :cond_d

    .line 346
    if-eqz v13, :cond_c

    .line 348
    goto :goto_4

    .line 349
    :cond_c
    const/4 v13, 0x0

    .line 350
    goto :goto_5

    .line 351
    :cond_d
    :goto_4
    move v13, v12

    .line 352
    :goto_5
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->y()Z

    .line 355
    move-result v11

    .line 356
    if-eqz v11, :cond_e

    .line 358
    iget-object v11, v1, Landroidx/compose/foundation/x6;->s:Landroidx/compose/foundation/f;

    .line 360
    invoke-virtual {v11}, Landroidx/compose/foundation/f;->e()J

    .line 363
    move-result-wide v14

    .line 364
    and-long v14, v14, v17

    .line 366
    long-to-int v11, v14

    .line 367
    invoke-static {v11}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 370
    move-result v11

    .line 371
    sget-object v14, Landroidx/compose/foundation/o2;->a:Landroidx/compose/foundation/o2;

    .line 373
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->m()Landroid/widget/EdgeEffect;

    .line 376
    move-result-object v15

    .line 377
    invoke-virtual {v14, v7}, Landroidx/compose/foundation/o2;->c(Landroid/widget/EdgeEffect;)F

    .line 380
    move-result v7

    .line 381
    invoke-virtual {v14, v15, v7, v11}, Landroidx/compose/foundation/o2;->e(Landroid/widget/EdgeEffect;FF)F

    .line 384
    :cond_e
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->r()Z

    .line 387
    move-result v7

    .line 388
    if-eqz v7, :cond_f

    .line 390
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->i()Landroid/widget/EdgeEffect;

    .line 393
    move-result-object v7

    .line 394
    invoke-direct {v1, v7, v8}, Landroidx/compose/foundation/x6;->uc(Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 397
    invoke-virtual {v7}, Landroid/widget/EdgeEffect;->finish()V

    .line 400
    :cond_f
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->q()Z

    .line 403
    move-result v7

    .line 404
    if-eqz v7, :cond_13

    .line 406
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->h()Landroid/widget/EdgeEffect;

    .line 409
    move-result-object v7

    .line 410
    const/high16 v11, 0x43340000    # 180.0f

    .line 412
    invoke-direct {v1, v11, v7, v8}, Landroidx/compose/foundation/x6;->vc(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 415
    move-result v11

    .line 416
    if-nez v11, :cond_11

    .line 418
    if-eqz v13, :cond_10

    .line 420
    goto :goto_6

    .line 421
    :cond_10
    const/16 v16, 0x0

    .line 423
    goto :goto_7

    .line 424
    :cond_11
    :goto_6
    move/from16 v16, v12

    .line 426
    :goto_7
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->s()Z

    .line 429
    move-result v11

    .line 430
    if-eqz v11, :cond_12

    .line 432
    iget-object v11, v1, Landroidx/compose/foundation/x6;->s:Landroidx/compose/foundation/f;

    .line 434
    invoke-virtual {v11}, Landroidx/compose/foundation/f;->e()J

    .line 437
    move-result-wide v13

    .line 438
    shr-long/2addr v13, v9

    .line 439
    long-to-int v9, v13

    .line 440
    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 443
    move-result v9

    .line 444
    sget-object v11, Landroidx/compose/foundation/o2;->a:Landroidx/compose/foundation/o2;

    .line 446
    invoke-virtual {v4}, Landroidx/compose/foundation/q2;->i()Landroid/widget/EdgeEffect;

    .line 449
    move-result-object v4

    .line 450
    invoke-virtual {v11, v7}, Landroidx/compose/foundation/o2;->c(Landroid/widget/EdgeEffect;)F

    .line 453
    move-result v7

    .line 454
    int-to-float v12, v12

    .line 455
    sub-float/2addr v12, v9

    .line 456
    invoke-virtual {v11, v4, v7, v12}, Landroidx/compose/foundation/o2;->e(Landroid/widget/EdgeEffect;FF)F

    .line 459
    :cond_12
    move/from16 v13, v16

    .line 461
    :cond_13
    if-eqz v13, :cond_14

    .line 463
    iget-object v4, v1, Landroidx/compose/foundation/x6;->s:Landroidx/compose/foundation/f;

    .line 465
    invoke-virtual {v4}, Landroidx/compose/foundation/f;->i()V

    .line 468
    :cond_14
    if-eqz v6, :cond_15

    .line 470
    move v4, v10

    .line 471
    goto :goto_8

    .line 472
    :cond_15
    move v4, v3

    .line 473
    :goto_8
    if-eqz v5, :cond_16

    .line 475
    move v3, v10

    .line 476
    :cond_16
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/f;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 479
    move-result-object v5

    .line 480
    invoke-static {v8}, Landroidx/compose/ui/graphics/h0;->b(Landroid/graphics/Canvas;)Landroidx/compose/ui/graphics/z1;

    .line 483
    move-result-object v6

    .line 484
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 487
    move-result-wide v7

    .line 488
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 491
    move-result-object v9

    .line 492
    invoke-interface {v9}, Landroidx/compose/ui/graphics/drawscope/d;->a()Landroidx/compose/ui/unit/e;

    .line 495
    move-result-object v9

    .line 496
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 499
    move-result-object v10

    .line 500
    invoke-interface {v10}, Landroidx/compose/ui/graphics/drawscope/d;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 503
    move-result-object v10

    .line 504
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 507
    move-result-object v11

    .line 508
    invoke-interface {v11}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 511
    move-result-object v11

    .line 512
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 515
    move-result-object v12

    .line 516
    invoke-interface {v12}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 519
    move-result-wide v12

    .line 520
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 523
    move-result-object v14

    .line 524
    invoke-interface {v14}, Landroidx/compose/ui/graphics/drawscope/d;->i()Landroidx/compose/ui/graphics/layer/c;

    .line 527
    move-result-object v14

    .line 528
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 531
    move-result-object v15

    .line 532
    invoke-interface {v15, v2}, Landroidx/compose/ui/graphics/drawscope/d;->f(Landroidx/compose/ui/unit/e;)V

    .line 535
    invoke-interface {v15, v5}, Landroidx/compose/ui/graphics/drawscope/d;->d(Landroidx/compose/ui/unit/x;)V

    .line 538
    invoke-interface {v15, v6}, Landroidx/compose/ui/graphics/drawscope/d;->l(Landroidx/compose/ui/graphics/z1;)V

    .line 541
    invoke-interface {v15, v7, v8}, Landroidx/compose/ui/graphics/drawscope/d;->h(J)V

    .line 544
    const/4 v5, 0x0

    .line 545
    invoke-interface {v15, v5}, Landroidx/compose/ui/graphics/drawscope/d;->k(Landroidx/compose/ui/graphics/layer/c;)V

    .line 548
    check-cast v6, Landroidx/compose/ui/graphics/g0;

    .line 550
    invoke-virtual {v6}, Landroidx/compose/ui/graphics/g0;->I()V

    .line 553
    :try_start_0
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 556
    move-result-object v5

    .line 557
    invoke-interface {v5}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 560
    move-result-object v5

    .line 561
    invoke-interface {v5, v4, v3}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 564
    :try_start_1
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 567
    :try_start_2
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 570
    move-result-object v5

    .line 571
    invoke-interface {v5}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 574
    move-result-object v5

    .line 575
    neg-float v4, v4

    .line 576
    neg-float v3, v3

    .line 577
    invoke-interface {v5, v4, v3}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 580
    invoke-virtual {v6}, Landroidx/compose/ui/graphics/g0;->x()V

    .line 583
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 586
    move-result-object v2

    .line 587
    invoke-interface {v2, v9}, Landroidx/compose/ui/graphics/drawscope/d;->f(Landroidx/compose/ui/unit/e;)V

    .line 590
    invoke-interface {v2, v10}, Landroidx/compose/ui/graphics/drawscope/d;->d(Landroidx/compose/ui/unit/x;)V

    .line 593
    invoke-interface {v2, v11}, Landroidx/compose/ui/graphics/drawscope/d;->l(Landroidx/compose/ui/graphics/z1;)V

    .line 596
    invoke-interface {v2, v12, v13}, Landroidx/compose/ui/graphics/drawscope/d;->h(J)V

    .line 599
    invoke-interface {v2, v14}, Landroidx/compose/ui/graphics/drawscope/d;->k(Landroidx/compose/ui/graphics/layer/c;)V

    .line 602
    invoke-direct {v1}, Landroidx/compose/foundation/x6;->wc()Landroid/graphics/RenderNode;

    .line 605
    move-result-object v2

    .line 606
    invoke-static {v2}, Landroidx/compose/foundation/u6;->a(Landroid/graphics/RenderNode;)V

    .line 609
    invoke-virtual {v0}, Landroid/graphics/Canvas;->save()I

    .line 612
    move-result v2

    .line 613
    invoke-virtual {v0, v4, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 616
    invoke-direct {v1}, Landroidx/compose/foundation/x6;->wc()Landroid/graphics/RenderNode;

    .line 619
    move-result-object v3

    .line 620
    invoke-static {v0, v3}, Landroidx/compose/foundation/v6;->a(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 623
    invoke-virtual {v0, v2}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 626
    return-void

    .line 627
    :catchall_0
    move-exception v0

    .line 628
    goto :goto_9

    .line 629
    :catchall_1
    move-exception v0

    .line 630
    :try_start_3
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 633
    move-result-object v5

    .line 634
    invoke-interface {v5}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 637
    move-result-object v5

    .line 638
    neg-float v4, v4

    .line 639
    neg-float v3, v3

    .line 640
    invoke-interface {v5, v4, v3}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 643
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 644
    :goto_9
    invoke-virtual {v6}, Landroidx/compose/ui/graphics/g0;->x()V

    .line 647
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 650
    move-result-object v2

    .line 651
    invoke-interface {v2, v9}, Landroidx/compose/ui/graphics/drawscope/d;->f(Landroidx/compose/ui/unit/e;)V

    .line 654
    invoke-interface {v2, v10}, Landroidx/compose/ui/graphics/drawscope/d;->d(Landroidx/compose/ui/unit/x;)V

    .line 657
    invoke-interface {v2, v11}, Landroidx/compose/ui/graphics/drawscope/d;->l(Landroidx/compose/ui/graphics/z1;)V

    .line 660
    invoke-interface {v2, v12, v13}, Landroidx/compose/ui/graphics/drawscope/d;->h(J)V

    .line 663
    invoke-interface {v2, v14}, Landroidx/compose/ui/graphics/drawscope/d;->k(Landroidx/compose/ui/graphics/layer/c;)V

    .line 666
    throw v0

    .line 667
    :cond_17
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 670
    return-void
.end method
