.class public final Landroidx/compose/ui/graphics/shadow/i;
.super Landroidx/compose/ui/graphics/shadow/o;
.source "InnerShadowPainter.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nInnerShadowPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InnerShadowPainter.kt\nandroidx/compose/ui/graphics/shadow/InnerShadowRenderer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n*L\n1#1,387:1\n1#2:388\n57#3:389\n61#3:392\n57#3:401\n61#3:404\n57#3:407\n61#3:410\n60#4:390\n70#4:393\n53#4,3:398\n60#4:402\n70#4:405\n60#4:408\n70#4:411\n60#4:414\n70#4:417\n23#5:391\n23#5:394\n23#5:403\n23#5:406\n23#5:409\n23#5:412\n23#5:415\n23#5:418\n57#6:395\n62#6:396\n30#7:397\n48#8:413\n53#8:416\n*S KotlinDebug\n*F\n+ 1 InnerShadowPainter.kt\nandroidx/compose/ui/graphics/shadow/InnerShadowRenderer\n*L\n235#1:389\n236#1:392\n348#1:401\n349#1:404\n356#1:407\n357#1:410\n235#1:390\n236#1:393\n295#1:398,3\n348#1:402\n349#1:405\n356#1:408\n357#1:411\n364#1:414\n365#1:417\n235#1:391\n236#1:394\n348#1:403\n349#1:406\n356#1:409\n357#1:412\n364#1:415\n365#1:418\n244#1:395\n245#1:396\n295#1:397\n364#1:413\n365#1:416\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J?\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ?\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J-\u0010#\u001a\u00020\"*\u00020!2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014\u00a2\u0006\u0004\u0008#\u0010$JQ\u0010*\u001a\u00020\"*\u00020!2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010%\u001a\u00020\u00162\u0008\u0010\'\u001a\u0004\u0018\u00010&2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010)\u001a\u00020(H\u0014\u00a2\u0006\u0004\u0008*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010,R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010.R\u0018\u0010\u000c\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00080\u00101R\u0018\u00104\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00082\u00103R\u0018\u00107\u001a\u0004\u0018\u00010\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00085\u00106\u00a8\u00068"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/shadow/i;",
        "Landroidx/compose/ui/graphics/shadow/o;",
        "Landroidx/compose/ui/graphics/shadow/l;",
        "shadow",
        "Landroidx/compose/ui/graphics/y3;",
        "outline",
        "<init>",
        "(Landroidx/compose/ui/graphics/shadow/l;Landroidx/compose/ui/graphics/y3;)V",
        "Landroidx/compose/ui/graphics/v3;",
        "k",
        "()[F",
        "Landroidx/compose/ui/graphics/f5;",
        "shadowMask",
        "Landroidx/compose/ui/graphics/x1;",
        "brush",
        "Landroidx/compose/ui/graphics/x2;",
        "j",
        "(Landroidx/compose/ui/graphics/f5;Landroidx/compose/ui/graphics/x1;)Landroidx/compose/ui/graphics/x2;",
        "Lo0/n;",
        "size",
        "Landroidx/compose/ui/graphics/d4;",
        "path",
        "",
        "radius",
        "spread",
        "offsetX",
        "offsetY",
        "h",
        "(JLandroidx/compose/ui/graphics/d4;FFFF)Landroidx/compose/ui/graphics/f5;",
        "Lo0/a;",
        "cornerRadius",
        "i",
        "(JFFFFJ)Landroidx/compose/ui/graphics/f5;",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "",
        "a",
        "(Landroidx/compose/ui/graphics/drawscope/f;JJLandroidx/compose/ui/graphics/d4;)V",
        "alpha",
        "Landroidx/compose/ui/graphics/i2;",
        "colorFilter",
        "Landroidx/compose/ui/graphics/n1;",
        "blendMode",
        "f",
        "(Landroidx/compose/ui/graphics/drawscope/f;JJLandroidx/compose/ui/graphics/d4;FLandroidx/compose/ui/graphics/i2;Landroidx/compose/ui/graphics/x1;I)V",
        "Landroidx/compose/ui/graphics/shadow/l;",
        "Landroidx/compose/ui/graphics/a4;",
        "Landroidx/compose/ui/graphics/a4;",
        "paint",
        "l",
        "Landroidx/compose/ui/graphics/f5;",
        "m",
        "Landroidx/compose/ui/graphics/x2;",
        "compositeShader",
        "n",
        "[F",
        "matrix",
        "ui-graphics"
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
        "SMAP\nInnerShadowPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InnerShadowPainter.kt\nandroidx/compose/ui/graphics/shadow/InnerShadowRenderer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n*L\n1#1,387:1\n1#2:388\n57#3:389\n61#3:392\n57#3:401\n61#3:404\n57#3:407\n61#3:410\n60#4:390\n70#4:393\n53#4,3:398\n60#4:402\n70#4:405\n60#4:408\n70#4:411\n60#4:414\n70#4:417\n23#5:391\n23#5:394\n23#5:403\n23#5:406\n23#5:409\n23#5:412\n23#5:415\n23#5:418\n57#6:395\n62#6:396\n30#7:397\n48#8:413\n53#8:416\n*S KotlinDebug\n*F\n+ 1 InnerShadowPainter.kt\nandroidx/compose/ui/graphics/shadow/InnerShadowRenderer\n*L\n235#1:389\n236#1:392\n348#1:401\n349#1:404\n356#1:407\n357#1:410\n235#1:390\n236#1:393\n295#1:398,3\n348#1:402\n349#1:405\n356#1:408\n357#1:411\n364#1:414\n365#1:417\n235#1:391\n236#1:394\n348#1:403\n349#1:406\n356#1:409\n357#1:412\n364#1:415\n365#1:418\n244#1:395\n245#1:396\n295#1:397\n364#1:413\n365#1:416\n*E\n"
    }
.end annotation


# static fields
.field public static final o:I = 0x8


# instance fields
.field private final j:Landroidx/compose/ui/graphics/shadow/l;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Landroidx/compose/ui/graphics/a4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private l:Landroidx/compose/ui/graphics/f5;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private m:Landroidx/compose/ui/graphics/x2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private n:[F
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

.method public constructor <init>(Landroidx/compose/ui/graphics/shadow/l;Landroidx/compose/ui/graphics/y3;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/shadow/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/y3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p2}, Landroidx/compose/ui/graphics/shadow/o;-><init>(Landroidx/compose/ui/graphics/y3;)V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/graphics/shadow/i;->j:Landroidx/compose/ui/graphics/shadow/l;

    .line 6
    new-instance p1, Landroidx/compose/ui/graphics/t0;

    .line 8
    invoke-direct {p1}, Landroidx/compose/ui/graphics/t0;-><init>()V

    .line 11
    iput-object p1, p0, Landroidx/compose/ui/graphics/shadow/i;->k:Landroidx/compose/ui/graphics/a4;

    .line 13
    return-void
.end method

.method private final h(JLandroidx/compose/ui/graphics/d4;FFFF)Landroidx/compose/ui/graphics/f5;
    .locals 29

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p3

    .line 5
    move/from16 v2, p4

    .line 7
    const/16 v3, 0x20

    .line 9
    shr-long v4, p1, v3

    .line 11
    long-to-int v4, v4

    .line 12
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 15
    move-result v4

    .line 16
    float-to-double v4, v4

    .line 17
    invoke-static {v4, v5}, Ljava/lang/Math;->ceil(D)D

    .line 20
    move-result-wide v4

    .line 21
    double-to-float v4, v4

    .line 22
    float-to-int v4, v4

    .line 23
    const-wide v5, 0xffffffffL

    .line 28
    and-long v7, p1, v5

    .line 30
    long-to-int v7, v7

    .line 31
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 34
    move-result v7

    .line 35
    float-to-double v7, v7

    .line 36
    invoke-static {v7, v8}, Ljava/lang/Math;->ceil(D)D

    .line 39
    move-result-wide v7

    .line 40
    double-to-float v7, v7

    .line 41
    float-to-int v7, v7

    .line 42
    const/4 v8, 0x0

    .line 43
    cmpl-float v9, p5, v8

    .line 45
    const/4 v10, 0x0

    .line 46
    if-lez v9, :cond_0

    .line 48
    invoke-interface {v1}, Landroidx/compose/ui/graphics/d4;->getBounds()Lo0/j;

    .line 51
    move-result-object v9

    .line 52
    invoke-virtual {v9}, Lo0/j;->x()F

    .line 55
    move-result v11

    .line 56
    invoke-virtual {v9}, Lo0/j;->t()F

    .line 59
    move-result v12

    .line 60
    sub-float/2addr v11, v12

    .line 61
    invoke-virtual {v9}, Lo0/j;->j()F

    .line 64
    move-result v12

    .line 65
    invoke-virtual {v9}, Lo0/j;->B()F

    .line 68
    move-result v9

    .line 69
    sub-float/2addr v12, v9

    .line 70
    float-to-double v13, v11

    .line 71
    invoke-static {v13, v14}, Ljava/lang/Math;->ceil(D)D

    .line 74
    move-result-wide v13

    .line 75
    double-to-float v9, v13

    .line 76
    float-to-int v13, v9

    .line 77
    float-to-double v14, v12

    .line 78
    invoke-static {v14, v15}, Ljava/lang/Math;->ceil(D)D

    .line 81
    move-result-wide v14

    .line 82
    double-to-float v9, v14

    .line 83
    float-to-int v14, v9

    .line 84
    sget-object v9, Landroidx/compose/ui/graphics/m3;->b:Landroidx/compose/ui/graphics/m3$a;

    .line 86
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    invoke-static {}, Landroidx/compose/ui/graphics/m3;->a()I

    .line 92
    move-result v15

    .line 93
    const/16 v16, 0x0

    .line 95
    const/16 v17, 0x0

    .line 97
    const/16 v18, 0x18

    .line 99
    const/16 v19, 0x0

    .line 101
    invoke-static/range {v13 .. v19}, Landroidx/compose/ui/graphics/n3;->b(IIIZLandroidx/compose/ui/graphics/colorspace/c;ILjava/lang/Object;)Landroidx/compose/ui/graphics/l3;

    .line 104
    move-result-object v9

    .line 105
    invoke-static {v9}, Landroidx/compose/ui/graphics/h0;->a(Landroidx/compose/ui/graphics/l3;)Landroidx/compose/ui/graphics/z1;

    .line 108
    move-result-object v13

    .line 109
    iget-object v14, v0, Landroidx/compose/ui/graphics/shadow/i;->k:Landroidx/compose/ui/graphics/a4;

    .line 111
    move-object v15, v13

    .line 112
    check-cast v15, Landroidx/compose/ui/graphics/g0;

    .line 114
    invoke-virtual {v15, v1, v14}, Landroidx/compose/ui/graphics/g0;->K(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/a4;)V

    .line 117
    move-object v14, v15

    .line 118
    const/4 v15, 0x0

    .line 119
    const/16 v18, 0x0

    .line 121
    move-object/from16 v16, v14

    .line 123
    const/4 v14, 0x0

    .line 124
    const/16 v19, 0x10

    .line 126
    const/16 v20, 0x0

    .line 128
    move-object/from16 v17, v16

    .line 130
    move/from16 v16, v11

    .line 132
    move-object/from16 v11, v17

    .line 134
    move/from16 v17, v12

    .line 136
    invoke-static/range {v13 .. v20}, Landroidx/compose/ui/graphics/z1;->C(Landroidx/compose/ui/graphics/z1;FFFFIILjava/lang/Object;)V

    .line 139
    iget-object v12, v0, Landroidx/compose/ui/graphics/shadow/i;->k:Landroidx/compose/ui/graphics/a4;

    .line 141
    sget-object v13, Landroidx/compose/ui/graphics/c4;->b:Landroidx/compose/ui/graphics/c4$a;

    .line 143
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    invoke-static {}, Landroidx/compose/ui/graphics/c4;->b()I

    .line 149
    move-result v26

    .line 150
    sget-object v13, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 152
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->a()I

    .line 158
    move-result v24

    .line 159
    const-wide/16 v22, 0x0

    .line 161
    const/16 v25, 0x0

    .line 163
    const/16 v27, 0x5

    .line 165
    const/16 v28, 0x0

    .line 167
    move-object/from16 v21, v12

    .line 169
    invoke-static/range {v21 .. v28}, Landroidx/compose/ui/graphics/shadow/c;->b(Landroidx/compose/ui/graphics/a4;JILandroid/graphics/BlurMaskFilter;IILjava/lang/Object;)Landroidx/compose/ui/graphics/a4;

    .line 172
    const/high16 v13, 0x40000000    # 2.0f

    .line 174
    mul-float v13, v13, p5

    .line 176
    invoke-interface {v12, v13}, Landroidx/compose/ui/graphics/a4;->setStrokeWidth(F)V

    .line 179
    sget-object v13, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 181
    invoke-virtual {v11, v1, v12}, Landroidx/compose/ui/graphics/g0;->K(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/a4;)V

    .line 184
    goto :goto_0

    .line 185
    :cond_0
    move-object v9, v10

    .line 186
    :goto_0
    float-to-double v11, v2

    .line 187
    invoke-static {v11, v12}, Ljava/lang/Math;->ceil(D)D

    .line 190
    move-result-wide v11

    .line 191
    double-to-float v11, v11

    .line 192
    float-to-int v11, v11

    .line 193
    mul-int/lit8 v11, v11, 0x2

    .line 195
    add-int v12, v4, v11

    .line 197
    add-int v13, v7, v11

    .line 199
    sget-object v4, Landroidx/compose/ui/graphics/m3;->b:Landroidx/compose/ui/graphics/m3$a;

    .line 201
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 204
    invoke-static {}, Landroidx/compose/ui/graphics/m3;->a()I

    .line 207
    move-result v14

    .line 208
    const/4 v15, 0x0

    .line 209
    const/16 v16, 0x0

    .line 211
    const/16 v17, 0x18

    .line 213
    const/16 v18, 0x0

    .line 215
    invoke-static/range {v12 .. v18}, Landroidx/compose/ui/graphics/n3;->b(IIIZLandroidx/compose/ui/graphics/colorspace/c;ILjava/lang/Object;)Landroidx/compose/ui/graphics/l3;

    .line 218
    move-result-object v4

    .line 219
    invoke-static {v4}, Landroidx/compose/ui/graphics/h0;->a(Landroidx/compose/ui/graphics/l3;)Landroidx/compose/ui/graphics/z1;

    .line 222
    move-result-object v7

    .line 223
    const/4 v11, 0x6

    .line 224
    const/4 v12, 0x0

    .line 225
    if-eqz v9, :cond_2

    .line 227
    move-object v1, v4

    .line 228
    check-cast v1, Landroidx/compose/ui/graphics/q0;

    .line 230
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/q0;->getWidth()I

    .line 233
    move-result v13

    .line 234
    int-to-float v13, v13

    .line 235
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/q0;->getHeight()I

    .line 238
    move-result v1

    .line 239
    int-to-float v1, v1

    .line 240
    iget-object v14, v0, Landroidx/compose/ui/graphics/shadow/i;->k:Landroidx/compose/ui/graphics/a4;

    .line 242
    const/16 v18, 0x0

    .line 244
    const/16 v19, 0x0

    .line 246
    const-wide/16 v15, 0x0

    .line 248
    const/16 v17, 0x0

    .line 250
    const/16 v20, 0xf

    .line 252
    const/16 v21, 0x0

    .line 254
    invoke-static/range {v14 .. v21}, Landroidx/compose/ui/graphics/shadow/c;->b(Landroidx/compose/ui/graphics/a4;JILandroid/graphics/BlurMaskFilter;IILjava/lang/Object;)Landroidx/compose/ui/graphics/a4;

    .line 257
    check-cast v7, Landroidx/compose/ui/graphics/g0;

    .line 259
    const/4 v15, 0x0

    .line 260
    const/16 v16, 0x0

    .line 262
    move/from16 v18, v1

    .line 264
    move/from16 v17, v13

    .line 266
    move-object/from16 v19, v14

    .line 268
    move-object v14, v7

    .line 269
    invoke-virtual/range {v14 .. v19}, Landroidx/compose/ui/graphics/g0;->t(FFFFLandroidx/compose/ui/graphics/a4;)V

    .line 272
    invoke-static/range {p6 .. p6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 275
    move-result v1

    .line 276
    move-wide v15, v5

    .line 277
    int-to-long v5, v1

    .line 278
    invoke-static/range {p7 .. p7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 281
    move-result v1

    .line 282
    move v13, v3

    .line 283
    move-object/from16 p1, v4

    .line 285
    int-to-long v3, v1

    .line 286
    shl-long/2addr v5, v13

    .line 287
    and-long/2addr v3, v15

    .line 288
    or-long/2addr v3, v5

    .line 289
    iget-object v15, v0, Landroidx/compose/ui/graphics/shadow/i;->k:Landroidx/compose/ui/graphics/a4;

    .line 291
    cmpl-float v1, v2, v8

    .line 293
    if-lez v1, :cond_1

    .line 295
    invoke-static {v2}, Landroidx/compose/ui/graphics/shadow/d;->a(F)Landroid/graphics/BlurMaskFilter;

    .line 298
    move-result-object v1

    .line 299
    move-object/from16 v19, v1

    .line 301
    goto :goto_1

    .line 302
    :cond_1
    move-object/from16 v19, v10

    .line 304
    :goto_1
    sget-object v1, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 306
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 309
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->C()I

    .line 312
    move-result v18

    .line 313
    const-wide/16 v16, 0x0

    .line 315
    const/16 v20, 0x0

    .line 317
    const/16 v21, 0x9

    .line 319
    const/16 v22, 0x0

    .line 321
    invoke-static/range {v15 .. v22}, Landroidx/compose/ui/graphics/shadow/c;->b(Landroidx/compose/ui/graphics/a4;JILandroid/graphics/BlurMaskFilter;IILjava/lang/Object;)Landroidx/compose/ui/graphics/a4;

    .line 324
    invoke-virtual {v14, v9, v3, v4, v15}, Landroidx/compose/ui/graphics/g0;->w(Landroidx/compose/ui/graphics/l3;JLandroidx/compose/ui/graphics/a4;)V

    .line 327
    move-object/from16 v3, p1

    .line 329
    invoke-static {v3, v12, v12, v11, v10}, Landroidx/compose/ui/graphics/g5;->c(Landroidx/compose/ui/graphics/l3;IIILjava/lang/Object;)Landroid/graphics/Shader;

    .line 332
    move-result-object v1

    .line 333
    invoke-static {v1}, Landroidx/compose/ui/graphics/y1;->a(Landroid/graphics/Shader;)Landroidx/compose/ui/graphics/f5;

    .line 336
    move-result-object v1

    .line 337
    return-object v1

    .line 338
    :cond_2
    move-object v3, v4

    .line 339
    check-cast v7, Landroidx/compose/ui/graphics/g0;

    .line 341
    invoke-virtual {v7}, Landroidx/compose/ui/graphics/g0;->I()V

    .line 344
    move/from16 v4, p6

    .line 346
    move/from16 v5, p7

    .line 348
    invoke-virtual {v7, v4, v5}, Landroidx/compose/ui/graphics/g0;->c(FF)V

    .line 351
    iget-object v13, v0, Landroidx/compose/ui/graphics/shadow/i;->k:Landroidx/compose/ui/graphics/a4;

    .line 353
    cmpl-float v4, v2, v8

    .line 355
    if-lez v4, :cond_3

    .line 357
    invoke-static {v2}, Landroidx/compose/ui/graphics/shadow/d;->a(F)Landroid/graphics/BlurMaskFilter;

    .line 360
    move-result-object v2

    .line 361
    move-object/from16 v17, v2

    .line 363
    goto :goto_2

    .line 364
    :cond_3
    move-object/from16 v17, v10

    .line 366
    :goto_2
    const/16 v16, 0x0

    .line 368
    const/16 v18, 0x0

    .line 370
    const-wide/16 v14, 0x0

    .line 372
    const/16 v19, 0xb

    .line 374
    const/16 v20, 0x0

    .line 376
    invoke-static/range {v13 .. v20}, Landroidx/compose/ui/graphics/shadow/c;->b(Landroidx/compose/ui/graphics/a4;JILandroid/graphics/BlurMaskFilter;IILjava/lang/Object;)Landroidx/compose/ui/graphics/a4;

    .line 379
    invoke-virtual {v7, v1, v13}, Landroidx/compose/ui/graphics/g0;->K(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/a4;)V

    .line 382
    invoke-virtual {v7}, Landroidx/compose/ui/graphics/g0;->x()V

    .line 385
    move-object v4, v3

    .line 386
    check-cast v4, Landroidx/compose/ui/graphics/q0;

    .line 388
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/q0;->getWidth()I

    .line 391
    move-result v1

    .line 392
    int-to-float v1, v1

    .line 393
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/q0;->getHeight()I

    .line 396
    move-result v2

    .line 397
    int-to-float v2, v2

    .line 398
    iget-object v13, v0, Landroidx/compose/ui/graphics/shadow/i;->k:Landroidx/compose/ui/graphics/a4;

    .line 400
    sget-object v4, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 402
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 405
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->C()I

    .line 408
    move-result v16

    .line 409
    const/16 v17, 0x0

    .line 411
    const/16 v18, 0x0

    .line 413
    const-wide/16 v14, 0x0

    .line 415
    const/16 v19, 0xd

    .line 417
    const/16 v20, 0x0

    .line 419
    invoke-static/range {v13 .. v20}, Landroidx/compose/ui/graphics/shadow/c;->b(Landroidx/compose/ui/graphics/a4;JILandroid/graphics/BlurMaskFilter;IILjava/lang/Object;)Landroidx/compose/ui/graphics/a4;

    .line 422
    const/4 v4, 0x0

    .line 423
    const/4 v5, 0x0

    .line 424
    move/from16 p4, v1

    .line 426
    move/from16 p5, v2

    .line 428
    move/from16 p2, v4

    .line 430
    move/from16 p3, v5

    .line 432
    move-object/from16 p1, v7

    .line 434
    move-object/from16 p6, v13

    .line 436
    invoke-virtual/range {p1 .. p6}, Landroidx/compose/ui/graphics/g0;->t(FFFFLandroidx/compose/ui/graphics/a4;)V

    .line 439
    invoke-static {v3, v12, v12, v11, v10}, Landroidx/compose/ui/graphics/g5;->c(Landroidx/compose/ui/graphics/l3;IIILjava/lang/Object;)Landroid/graphics/Shader;

    .line 442
    move-result-object v1

    .line 443
    invoke-static {v1}, Landroidx/compose/ui/graphics/y1;->a(Landroid/graphics/Shader;)Landroidx/compose/ui/graphics/f5;

    .line 446
    move-result-object v1

    .line 447
    return-object v1
.end method

.method private final i(JFFFFJ)Landroidx/compose/ui/graphics/f5;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const/16 v1, 0x20

    .line 5
    shr-long v2, p1, v1

    .line 7
    long-to-int v2, v2

    .line 8
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 11
    move-result v3

    .line 12
    float-to-double v3, v3

    .line 13
    invoke-static {v3, v4}, Ljava/lang/Math;->ceil(D)D

    .line 16
    move-result-wide v3

    .line 17
    double-to-float v3, v3

    .line 18
    float-to-int v4, v3

    .line 19
    const-wide v11, 0xffffffffL

    .line 24
    and-long v5, p1, v11

    .line 26
    long-to-int v3, v5

    .line 27
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 30
    move-result v5

    .line 31
    float-to-double v5, v5

    .line 32
    invoke-static {v5, v6}, Ljava/lang/Math;->ceil(D)D

    .line 35
    move-result-wide v5

    .line 36
    double-to-float v5, v5

    .line 37
    float-to-int v5, v5

    .line 38
    sget-object v6, Landroidx/compose/ui/graphics/m3;->b:Landroidx/compose/ui/graphics/m3$a;

    .line 40
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    invoke-static {}, Landroidx/compose/ui/graphics/m3;->a()I

    .line 46
    move-result v6

    .line 47
    const/16 v9, 0x18

    .line 49
    const/4 v10, 0x0

    .line 50
    const/4 v7, 0x0

    .line 51
    const/4 v8, 0x0

    .line 52
    invoke-static/range {v4 .. v10}, Landroidx/compose/ui/graphics/n3;->b(IIIZLandroidx/compose/ui/graphics/colorspace/c;ILjava/lang/Object;)Landroidx/compose/ui/graphics/l3;

    .line 55
    move-result-object v4

    .line 56
    invoke-static {v4}, Landroidx/compose/ui/graphics/h0;->a(Landroidx/compose/ui/graphics/l3;)Landroidx/compose/ui/graphics/z1;

    .line 59
    move-result-object v5

    .line 60
    add-float v6, p5, p4

    .line 62
    add-float v7, p6, p4

    .line 64
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 67
    move-result v2

    .line 68
    add-float v2, v2, p5

    .line 70
    sub-float v2, v2, p4

    .line 72
    invoke-static {v6, v2}, Ljava/lang/Math;->max(FF)F

    .line 75
    move-result v2

    .line 76
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 79
    move-result v3

    .line 80
    add-float v3, v3, p6

    .line 82
    sub-float v3, v3, p4

    .line 84
    invoke-static {v7, v3}, Ljava/lang/Math;->max(FF)F

    .line 87
    move-result v3

    .line 88
    shr-long v8, p7, v1

    .line 90
    long-to-int v1, v8

    .line 91
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 94
    move-result v1

    .line 95
    and-long v8, p7, v11

    .line 97
    long-to-int v8, v8

    .line 98
    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 101
    move-result v8

    .line 102
    iget-object v9, v0, Landroidx/compose/ui/graphics/shadow/i;->k:Landroidx/compose/ui/graphics/a4;

    .line 104
    const/4 v10, 0x0

    .line 105
    cmpl-float v10, p3, v10

    .line 107
    const/4 v11, 0x0

    .line 108
    if-lez v10, :cond_0

    .line 110
    invoke-static/range {p3 .. p3}, Landroidx/compose/ui/graphics/shadow/d;->a(F)Landroid/graphics/BlurMaskFilter;

    .line 113
    move-result-object v10

    .line 114
    goto :goto_0

    .line 115
    :cond_0
    move-object v10, v11

    .line 116
    :goto_0
    const/16 v12, 0xb

    .line 118
    const/4 v13, 0x0

    .line 119
    const-wide/16 v14, 0x0

    .line 121
    const/16 v16, 0x0

    .line 123
    const/16 v17, 0x0

    .line 125
    move-object/from16 p1, v9

    .line 127
    move-object/from16 p5, v10

    .line 129
    move/from16 p7, v12

    .line 131
    move-object/from16 p8, v13

    .line 133
    move-wide/from16 p2, v14

    .line 135
    move/from16 p4, v16

    .line 137
    move/from16 p6, v17

    .line 139
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/shadow/c;->b(Landroidx/compose/ui/graphics/a4;JILandroid/graphics/BlurMaskFilter;IILjava/lang/Object;)Landroidx/compose/ui/graphics/a4;

    .line 142
    check-cast v5, Landroidx/compose/ui/graphics/g0;

    .line 144
    move/from16 p6, v1

    .line 146
    move/from16 p4, v2

    .line 148
    move/from16 p5, v3

    .line 150
    move-object/from16 p1, v5

    .line 152
    move/from16 p2, v6

    .line 154
    move/from16 p3, v7

    .line 156
    move/from16 p7, v8

    .line 158
    move-object/from16 p8, v9

    .line 160
    invoke-virtual/range {p1 .. p8}, Landroidx/compose/ui/graphics/g0;->P(FFFFFFLandroidx/compose/ui/graphics/a4;)V

    .line 163
    move-object v1, v4

    .line 164
    check-cast v1, Landroidx/compose/ui/graphics/q0;

    .line 166
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/q0;->getWidth()I

    .line 169
    move-result v2

    .line 170
    int-to-float v2, v2

    .line 171
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/q0;->getHeight()I

    .line 174
    move-result v1

    .line 175
    int-to-float v1, v1

    .line 176
    iget-object v3, v0, Landroidx/compose/ui/graphics/shadow/i;->k:Landroidx/compose/ui/graphics/a4;

    .line 178
    sget-object v6, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 180
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 183
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->C()I

    .line 186
    move-result v6

    .line 187
    const/16 v7, 0xd

    .line 189
    const/4 v8, 0x0

    .line 190
    const-wide/16 v9, 0x0

    .line 192
    const/4 v12, 0x0

    .line 193
    const/4 v13, 0x0

    .line 194
    move-object/from16 p1, v3

    .line 196
    move/from16 p4, v6

    .line 198
    move/from16 p7, v7

    .line 200
    move-object/from16 p8, v8

    .line 202
    move-wide/from16 p2, v9

    .line 204
    move-object/from16 p5, v12

    .line 206
    move/from16 p6, v13

    .line 208
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/shadow/c;->b(Landroidx/compose/ui/graphics/a4;JILandroid/graphics/BlurMaskFilter;IILjava/lang/Object;)Landroidx/compose/ui/graphics/a4;

    .line 211
    const/4 v6, 0x0

    .line 212
    const/4 v7, 0x0

    .line 213
    move/from16 p5, v1

    .line 215
    move/from16 p4, v2

    .line 217
    move-object/from16 p6, v3

    .line 219
    move-object/from16 p1, v5

    .line 221
    move/from16 p2, v6

    .line 223
    move/from16 p3, v7

    .line 225
    invoke-virtual/range {p1 .. p6}, Landroidx/compose/ui/graphics/g0;->t(FFFFLandroidx/compose/ui/graphics/a4;)V

    .line 228
    const/4 v1, 0x6

    .line 229
    const/4 v2, 0x0

    .line 230
    invoke-static {v4, v2, v2, v1, v11}, Landroidx/compose/ui/graphics/g5;->c(Landroidx/compose/ui/graphics/l3;IIILjava/lang/Object;)Landroid/graphics/Shader;

    .line 233
    move-result-object v1

    .line 234
    invoke-static {v1}, Landroidx/compose/ui/graphics/y1;->a(Landroid/graphics/Shader;)Landroidx/compose/ui/graphics/f5;

    .line 237
    move-result-object v1

    .line 238
    return-object v1
.end method

.method private final j(Landroidx/compose/ui/graphics/f5;Landroidx/compose/ui/graphics/x1;)Landroidx/compose/ui/graphics/x2;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/shadow/i;->m:Landroidx/compose/ui/graphics/x2;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/x2;->j()Landroidx/compose/ui/graphics/f5;

    .line 8
    move-result-object v1

    .line 9
    invoke-static {v1, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-object v0

    .line 17
    :cond_1
    :goto_0
    new-instance v0, Landroidx/compose/ui/graphics/x2;

    .line 19
    invoke-static {p1}, Landroidx/compose/ui/graphics/y1;->f(Landroidx/compose/ui/graphics/x1;)Landroidx/compose/ui/graphics/f5;

    .line 22
    move-result-object p1

    .line 23
    invoke-static {p2}, Landroidx/compose/ui/graphics/y1;->f(Landroidx/compose/ui/graphics/x1;)Landroidx/compose/ui/graphics/f5;

    .line 26
    move-result-object p2

    .line 27
    sget-object v1, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->z()I

    .line 35
    move-result v1

    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-direct {v0, p1, p2, v1, v2}, Landroidx/compose/ui/graphics/x2;-><init>(Landroidx/compose/ui/graphics/f5;Landroidx/compose/ui/graphics/f5;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 40
    iput-object v0, p0, Landroidx/compose/ui/graphics/shadow/i;->m:Landroidx/compose/ui/graphics/x2;

    .line 42
    return-object v0
.end method

.method private final k()[F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/shadow/i;->n:[F

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-static {v1, v0, v1}, Landroidx/compose/ui/graphics/v3;->c([FILkotlin/jvm/internal/DefaultConstructorMarker;)[F

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Landroidx/compose/ui/graphics/shadow/i;->n:[F

    .line 13
    :cond_0
    return-object v0
.end method


# virtual methods
.method protected a(Landroidx/compose/ui/graphics/drawscope/f;JJLandroidx/compose/ui/graphics/d4;)V
    .locals 9
    .param p1    # Landroidx/compose/ui/graphics/drawscope/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v2, p0, Landroidx/compose/ui/graphics/shadow/i;->j:Landroidx/compose/ui/graphics/shadow/l;

    .line 3
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/shadow/l;->g()F

    .line 6
    move-result v2

    .line 7
    invoke-interface {p1, v2}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 10
    move-result v3

    .line 11
    iget-object v2, p0, Landroidx/compose/ui/graphics/shadow/i;->j:Landroidx/compose/ui/graphics/shadow/l;

    .line 13
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/shadow/l;->h()F

    .line 16
    move-result v2

    .line 17
    invoke-interface {p1, v2}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 20
    move-result v4

    .line 21
    iget-object v2, p0, Landroidx/compose/ui/graphics/shadow/i;->j:Landroidx/compose/ui/graphics/shadow/l;

    .line 23
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/shadow/l;->f()J

    .line 26
    move-result-wide v5

    .line 27
    invoke-static {v5, v6}, Landroidx/compose/ui/unit/k;->j(J)F

    .line 30
    move-result v2

    .line 31
    invoke-interface {p1, v2}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 34
    move-result v5

    .line 35
    iget-object v2, p0, Landroidx/compose/ui/graphics/shadow/i;->j:Landroidx/compose/ui/graphics/shadow/l;

    .line 37
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/shadow/l;->f()J

    .line 40
    move-result-wide v6

    .line 41
    invoke-static {v6, v7}, Landroidx/compose/ui/unit/k;->l(J)F

    .line 44
    move-result v2

    .line 45
    invoke-interface {p1, v2}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 48
    move-result v6

    .line 49
    if-eqz p6, :cond_0

    .line 51
    move-object v0, p0

    .line 52
    move-wide v1, p2

    .line 53
    move v7, v6

    .line 54
    move v6, v5

    .line 55
    move v5, v4

    .line 56
    move v4, v3

    .line 57
    move-object v3, p6

    .line 58
    invoke-direct/range {v0 .. v7}, Landroidx/compose/ui/graphics/shadow/i;->h(JLandroidx/compose/ui/graphics/d4;FFFF)Landroidx/compose/ui/graphics/f5;

    .line 61
    move-result-object v1

    .line 62
    goto :goto_0

    .line 63
    :cond_0
    move-object v0, p0

    .line 64
    move-wide v1, p2

    .line 65
    move-wide v7, p4

    .line 66
    invoke-direct/range {v0 .. v8}, Landroidx/compose/ui/graphics/shadow/i;->i(JFFFFJ)Landroidx/compose/ui/graphics/f5;

    .line 69
    move-result-object v1

    .line 70
    :goto_0
    iput-object v1, p0, Landroidx/compose/ui/graphics/shadow/i;->l:Landroidx/compose/ui/graphics/f5;

    .line 72
    return-void
.end method

.method protected f(Landroidx/compose/ui/graphics/drawscope/f;JJLandroidx/compose/ui/graphics/d4;FLandroidx/compose/ui/graphics/i2;Landroidx/compose/ui/graphics/x1;I)V
    .locals 16
    .param p1    # Landroidx/compose/ui/graphics/drawscope/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/ui/graphics/shadow/i;->l:Landroidx/compose/ui/graphics/f5;

    .line 5
    if-eqz v1, :cond_3

    .line 7
    iget-object v2, v0, Landroidx/compose/ui/graphics/shadow/i;->j:Landroidx/compose/ui/graphics/shadow/l;

    .line 9
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/shadow/l;->d()Landroidx/compose/ui/graphics/x1;

    .line 12
    move-result-object v2

    .line 13
    instance-of v2, v2, Landroidx/compose/ui/graphics/f5;

    .line 15
    if-eqz v2, :cond_0

    .line 17
    iget-object v2, v0, Landroidx/compose/ui/graphics/shadow/i;->j:Landroidx/compose/ui/graphics/shadow/l;

    .line 19
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/shadow/l;->d()Landroidx/compose/ui/graphics/x1;

    .line 22
    move-result-object v2

    .line 23
    invoke-direct {v0, v1, v2}, Landroidx/compose/ui/graphics/shadow/i;->j(Landroidx/compose/ui/graphics/f5;Landroidx/compose/ui/graphics/x1;)Landroidx/compose/ui/graphics/x2;

    .line 26
    move-result-object v1

    .line 27
    :cond_0
    move-object v3, v1

    .line 28
    if-eqz p6, :cond_1

    .line 30
    const/16 v9, 0x8

    .line 32
    const/4 v10, 0x0

    .line 33
    const/4 v6, 0x0

    .line 34
    move-object/from16 v2, p1

    .line 36
    move/from16 v5, p7

    .line 38
    move-object/from16 v7, p8

    .line 40
    move/from16 v8, p10

    .line 42
    move-object v4, v3

    .line 43
    move-object/from16 v3, p6

    .line 45
    invoke-static/range {v2 .. v10}, Landroidx/compose/ui/graphics/drawscope/f;->Q4(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 48
    return-void

    .line 49
    :cond_1
    sget-object v1, Lo0/a;->b:Lo0/a$a;

    .line 51
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    invoke-static {}, Lo0/a;->a()J

    .line 57
    move-result-wide v1

    .line 58
    move-wide/from16 v8, p4

    .line 60
    invoke-static {v8, v9, v1, v2}, Lo0/a;->j(JJ)Z

    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_2

    .line 66
    const/16 v12, 0x16

    .line 68
    const/4 v13, 0x0

    .line 69
    const-wide/16 v4, 0x0

    .line 71
    const-wide/16 v6, 0x0

    .line 73
    const/4 v9, 0x0

    .line 74
    move-object/from16 v2, p1

    .line 76
    move/from16 v8, p7

    .line 78
    move-object/from16 v10, p8

    .line 80
    move/from16 v11, p10

    .line 82
    invoke-static/range {v2 .. v13}, Landroidx/compose/ui/graphics/drawscope/f;->d4(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/x1;JJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 85
    return-void

    .line 86
    :cond_2
    iget-object v1, v0, Landroidx/compose/ui/graphics/shadow/i;->j:Landroidx/compose/ui/graphics/shadow/l;

    .line 88
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/shadow/l;->c()I

    .line 91
    move-result v13

    .line 92
    const/16 v14, 0x26

    .line 94
    const/4 v15, 0x0

    .line 95
    const-wide/16 v4, 0x0

    .line 97
    const-wide/16 v6, 0x0

    .line 99
    const/4 v11, 0x0

    .line 100
    move-object/from16 v2, p1

    .line 102
    move/from16 v10, p7

    .line 104
    move-object/from16 v12, p8

    .line 106
    invoke-static/range {v2 .. v15}, Landroidx/compose/ui/graphics/drawscope/f;->lb(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/x1;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 109
    :cond_3
    return-void
.end method
