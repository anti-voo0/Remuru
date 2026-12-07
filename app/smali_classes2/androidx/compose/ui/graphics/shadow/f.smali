.class public final Landroidx/compose/ui/graphics/shadow/f;
.super Landroidx/compose/ui/graphics/shadow/o;
.source "DropShadowPainter.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDropShadowPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DropShadowPainter.kt\nandroidx/compose/ui/graphics/shadow/DropShadowRenderer\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 8 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n*L\n1#1,314:1\n33#2:315\n33#2:323\n53#3,3:316\n53#3,3:324\n53#3,3:331\n60#3:335\n70#3:338\n60#3:341\n70#3:344\n60#3:347\n70#3:350\n1#4:319\n120#5,3:320\n124#5,3:327\n30#6:330\n57#7:334\n61#7:337\n57#7:340\n61#7:343\n23#8:336\n23#8:339\n23#8:342\n23#8:345\n23#8:348\n23#8:351\n48#9:346\n53#9:349\n*S KotlinDebug\n*F\n+ 1 DropShadowPainter.kt\nandroidx/compose/ui/graphics/shadow/DropShadowRenderer\n*L\n165#1:315\n200#1:323\n165#1:316,3\n200#1:324,3\n208#1:331,3\n224#1:335\n225#1:338\n284#1:341\n285#1:344\n299#1:347\n300#1:350\n197#1:320,3\n197#1:327,3\n208#1:330\n224#1:334\n225#1:337\n284#1:340\n285#1:343\n224#1:336\n225#1:339\n284#1:342\n285#1:345\n299#1:348\n300#1:351\n299#1:346\n300#1:349\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001f\u0010\u000c\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ/\u0010\u0015\u001a\u00020\u00082\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J/\u0010\u001a\u001a\u00020\u00082\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ-\u0010\u001e\u001a\u00020\u001d*\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJQ\u0010%\u001a\u00020\u001d*\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010 \u001a\u00020\u00122\u0008\u0010\"\u001a\u0004\u0018\u00010!2\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010$\u001a\u00020#H\u0014\u00a2\u0006\u0004\u0008%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\'\u0010(\u001a\u0004\u0008\'\u0010)R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010+R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00080\u00101\u00a8\u00063"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/shadow/f;",
        "Landroidx/compose/ui/graphics/shadow/o;",
        "Landroidx/compose/ui/graphics/shadow/l;",
        "shadow",
        "Landroidx/compose/ui/graphics/y3;",
        "outline",
        "<init>",
        "(Landroidx/compose/ui/graphics/shadow/l;Landroidx/compose/ui/graphics/y3;)V",
        "Landroidx/compose/ui/graphics/l3;",
        "shadowBitmap",
        "Landroidx/compose/ui/graphics/x1;",
        "brush",
        "k",
        "(Landroidx/compose/ui/graphics/l3;Landroidx/compose/ui/graphics/x1;)Landroidx/compose/ui/graphics/x1;",
        "Lo0/n;",
        "size",
        "Landroidx/compose/ui/graphics/d4;",
        "path",
        "",
        "radius",
        "spread",
        "h",
        "(JLandroidx/compose/ui/graphics/d4;FF)Landroidx/compose/ui/graphics/l3;",
        "shadowRadius",
        "Lo0/a;",
        "cornerRadius",
        "i",
        "(JFFJ)Landroidx/compose/ui/graphics/l3;",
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
        "j",
        "Landroidx/compose/ui/graphics/shadow/l;",
        "()Landroidx/compose/ui/graphics/shadow/l;",
        "Landroidx/compose/ui/graphics/a4;",
        "Landroidx/compose/ui/graphics/a4;",
        "paint",
        "l",
        "Landroidx/compose/ui/graphics/l3;",
        "Landroidx/compose/ui/graphics/x2;",
        "m",
        "Landroidx/compose/ui/graphics/x2;",
        "compositeShader",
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
        "SMAP\nDropShadowPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DropShadowPainter.kt\nandroidx/compose/ui/graphics/shadow/DropShadowRenderer\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 8 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n*L\n1#1,314:1\n33#2:315\n33#2:323\n53#3,3:316\n53#3,3:324\n53#3,3:331\n60#3:335\n70#3:338\n60#3:341\n70#3:344\n60#3:347\n70#3:350\n1#4:319\n120#5,3:320\n124#5,3:327\n30#6:330\n57#7:334\n61#7:337\n57#7:340\n61#7:343\n23#8:336\n23#8:339\n23#8:342\n23#8:345\n23#8:348\n23#8:351\n48#9:346\n53#9:349\n*S KotlinDebug\n*F\n+ 1 DropShadowPainter.kt\nandroidx/compose/ui/graphics/shadow/DropShadowRenderer\n*L\n165#1:315\n200#1:323\n165#1:316,3\n200#1:324,3\n208#1:331,3\n224#1:335\n225#1:338\n284#1:341\n285#1:344\n299#1:347\n300#1:350\n197#1:320,3\n197#1:327,3\n208#1:330\n224#1:334\n225#1:337\n284#1:340\n285#1:343\n224#1:336\n225#1:339\n284#1:342\n285#1:345\n299#1:348\n300#1:351\n299#1:346\n300#1:349\n*E\n"
    }
.end annotation


# static fields
.field public static final n:I = 0x8


# instance fields
.field private final j:Landroidx/compose/ui/graphics/shadow/l;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Landroidx/compose/ui/graphics/a4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private l:Landroidx/compose/ui/graphics/l3;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private m:Landroidx/compose/ui/graphics/x2;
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
    iput-object p1, p0, Landroidx/compose/ui/graphics/shadow/f;->j:Landroidx/compose/ui/graphics/shadow/l;

    .line 6
    new-instance p1, Landroidx/compose/ui/graphics/t0;

    .line 8
    invoke-direct {p1}, Landroidx/compose/ui/graphics/t0;-><init>()V

    .line 11
    iput-object p1, p0, Landroidx/compose/ui/graphics/shadow/f;->k:Landroidx/compose/ui/graphics/a4;

    .line 13
    return-void
.end method

.method private final h(JLandroidx/compose/ui/graphics/d4;FF)Landroidx/compose/ui/graphics/l3;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p3

    .line 5
    move/from16 v2, p4

    .line 7
    const/4 v3, 0x2

    .line 8
    int-to-float v3, v3

    .line 9
    mul-float v4, v2, v3

    .line 11
    mul-float v3, v3, p5

    .line 13
    add-float/2addr v3, v4

    .line 14
    const/16 v4, 0x20

    .line 16
    shr-long v4, p1, v4

    .line 18
    long-to-int v4, v4

    .line 19
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 22
    move-result v4

    .line 23
    add-float/2addr v4, v3

    .line 24
    const-wide v5, 0xffffffffL

    .line 29
    and-long v5, p1, v5

    .line 31
    long-to-int v5, v5

    .line 32
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 35
    move-result v5

    .line 36
    add-float/2addr v5, v3

    .line 37
    float-to-double v3, v4

    .line 38
    invoke-static {v3, v4}, Ljava/lang/Math;->ceil(D)D

    .line 41
    move-result-wide v3

    .line 42
    double-to-float v3, v3

    .line 43
    float-to-int v6, v3

    .line 44
    float-to-double v3, v5

    .line 45
    invoke-static {v3, v4}, Ljava/lang/Math;->ceil(D)D

    .line 48
    move-result-wide v3

    .line 49
    double-to-float v3, v3

    .line 50
    float-to-int v7, v3

    .line 51
    sget-object v3, Landroidx/compose/ui/graphics/m3;->b:Landroidx/compose/ui/graphics/m3$a;

    .line 53
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    invoke-static {}, Landroidx/compose/ui/graphics/m3;->a()I

    .line 59
    move-result v8

    .line 60
    const/16 v11, 0x18

    .line 62
    const/4 v12, 0x0

    .line 63
    const/4 v9, 0x0

    .line 64
    const/4 v10, 0x0

    .line 65
    invoke-static/range {v6 .. v12}, Landroidx/compose/ui/graphics/n3;->b(IIIZLandroidx/compose/ui/graphics/colorspace/c;ILjava/lang/Object;)Landroidx/compose/ui/graphics/l3;

    .line 68
    move-result-object v3

    .line 69
    invoke-static {v3}, Landroidx/compose/ui/graphics/h0;->a(Landroidx/compose/ui/graphics/l3;)Landroidx/compose/ui/graphics/z1;

    .line 72
    move-result-object v4

    .line 73
    const/4 v5, 0x0

    .line 74
    cmpl-float v6, p5, v5

    .line 76
    const/4 v7, 0x0

    .line 77
    if-lez v6, :cond_2

    .line 79
    add-float v6, v2, p5

    .line 81
    check-cast v4, Landroidx/compose/ui/graphics/g0;

    .line 83
    invoke-virtual {v4, v6, v6}, Landroidx/compose/ui/graphics/g0;->c(FF)V

    .line 86
    iget-object v8, v0, Landroidx/compose/ui/graphics/shadow/f;->k:Landroidx/compose/ui/graphics/a4;

    .line 88
    cmpl-float v5, v2, v5

    .line 90
    if-lez v5, :cond_0

    .line 92
    invoke-static {v2}, Landroidx/compose/ui/graphics/shadow/d;->a(F)Landroid/graphics/BlurMaskFilter;

    .line 95
    move-result-object v6

    .line 96
    move-object v12, v6

    .line 97
    goto :goto_0

    .line 98
    :cond_0
    move-object v12, v7

    .line 99
    :goto_0
    const/16 v14, 0xb

    .line 101
    const/4 v15, 0x0

    .line 102
    const-wide/16 v9, 0x0

    .line 104
    const/4 v11, 0x0

    .line 105
    const/4 v13, 0x0

    .line 106
    invoke-static/range {v8 .. v15}, Landroidx/compose/ui/graphics/shadow/c;->b(Landroidx/compose/ui/graphics/a4;JILandroid/graphics/BlurMaskFilter;IILjava/lang/Object;)Landroidx/compose/ui/graphics/a4;

    .line 109
    invoke-virtual {v4, v1, v8}, Landroidx/compose/ui/graphics/g0;->K(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/a4;)V

    .line 112
    iget-object v9, v0, Landroidx/compose/ui/graphics/shadow/f;->k:Landroidx/compose/ui/graphics/a4;

    .line 114
    sget-object v6, Landroidx/compose/ui/graphics/c4;->b:Landroidx/compose/ui/graphics/c4$a;

    .line 116
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    invoke-static {}, Landroidx/compose/ui/graphics/c4;->b()I

    .line 122
    move-result v14

    .line 123
    if-lez v5, :cond_1

    .line 125
    invoke-static {v2}, Landroidx/compose/ui/graphics/shadow/d;->a(F)Landroid/graphics/BlurMaskFilter;

    .line 128
    move-result-object v7

    .line 129
    :cond_1
    move-object v13, v7

    .line 130
    const/4 v15, 0x3

    .line 131
    const/16 v16, 0x0

    .line 133
    const-wide/16 v10, 0x0

    .line 135
    const/4 v12, 0x0

    .line 136
    invoke-static/range {v9 .. v16}, Landroidx/compose/ui/graphics/shadow/c;->b(Landroidx/compose/ui/graphics/a4;JILandroid/graphics/BlurMaskFilter;IILjava/lang/Object;)Landroidx/compose/ui/graphics/a4;

    .line 139
    const/high16 v2, 0x40000000    # 2.0f

    .line 141
    mul-float v2, v2, p5

    .line 143
    invoke-interface {v9, v2}, Landroidx/compose/ui/graphics/a4;->setStrokeWidth(F)V

    .line 146
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 148
    invoke-virtual {v4, v1, v9}, Landroidx/compose/ui/graphics/g0;->K(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/a4;)V

    .line 151
    return-object v3

    .line 152
    :cond_2
    iget-object v10, v0, Landroidx/compose/ui/graphics/shadow/f;->k:Landroidx/compose/ui/graphics/a4;

    .line 154
    cmpl-float v5, v2, v5

    .line 156
    if-lez v5, :cond_3

    .line 158
    invoke-static {v2}, Landroidx/compose/ui/graphics/shadow/d;->a(F)Landroid/graphics/BlurMaskFilter;

    .line 161
    move-result-object v7

    .line 162
    :cond_3
    move-object v14, v7

    .line 163
    const/16 v16, 0xb

    .line 165
    const/16 v17, 0x0

    .line 167
    const-wide/16 v11, 0x0

    .line 169
    const/4 v13, 0x0

    .line 170
    const/4 v15, 0x0

    .line 171
    invoke-static/range {v10 .. v17}, Landroidx/compose/ui/graphics/shadow/c;->b(Landroidx/compose/ui/graphics/a4;JILandroid/graphics/BlurMaskFilter;IILjava/lang/Object;)Landroidx/compose/ui/graphics/a4;

    .line 174
    check-cast v4, Landroidx/compose/ui/graphics/g0;

    .line 176
    invoke-virtual {v4, v2, v2}, Landroidx/compose/ui/graphics/g0;->c(FF)V

    .line 179
    iget-object v2, v0, Landroidx/compose/ui/graphics/shadow/f;->k:Landroidx/compose/ui/graphics/a4;

    .line 181
    invoke-virtual {v4, v1, v2}, Landroidx/compose/ui/graphics/g0;->K(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/a4;)V

    .line 184
    return-object v3
.end method

.method private final i(JFFJ)Landroidx/compose/ui/graphics/l3;
    .locals 22

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    int-to-float v0, v0

    .line 3
    mul-float v1, p3, v0

    .line 5
    mul-float v0, v0, p4

    .line 7
    add-float/2addr v0, v1

    .line 8
    const/16 v1, 0x20

    .line 10
    shr-long v2, p1, v1

    .line 12
    long-to-int v2, v2

    .line 13
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 16
    move-result v2

    .line 17
    add-float/2addr v2, v0

    .line 18
    const-wide v3, 0xffffffffL

    .line 23
    and-long v5, p1, v3

    .line 25
    long-to-int v5, v5

    .line 26
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 29
    move-result v5

    .line 30
    add-float/2addr v5, v0

    .line 31
    float-to-double v6, v2

    .line 32
    invoke-static {v6, v7}, Ljava/lang/Math;->ceil(D)D

    .line 35
    move-result-wide v6

    .line 36
    double-to-float v0, v6

    .line 37
    float-to-int v6, v0

    .line 38
    float-to-double v7, v5

    .line 39
    invoke-static {v7, v8}, Ljava/lang/Math;->ceil(D)D

    .line 42
    move-result-wide v7

    .line 43
    double-to-float v0, v7

    .line 44
    float-to-int v7, v0

    .line 45
    sget-object v0, Landroidx/compose/ui/graphics/m3;->b:Landroidx/compose/ui/graphics/m3$a;

    .line 47
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    invoke-static {}, Landroidx/compose/ui/graphics/m3;->a()I

    .line 53
    move-result v8

    .line 54
    const/16 v11, 0x18

    .line 56
    const/4 v12, 0x0

    .line 57
    const/4 v9, 0x0

    .line 58
    const/4 v10, 0x0

    .line 59
    invoke-static/range {v6 .. v12}, Landroidx/compose/ui/graphics/n3;->b(IIIZLandroidx/compose/ui/graphics/colorspace/c;ILjava/lang/Object;)Landroidx/compose/ui/graphics/l3;

    .line 62
    move-result-object v0

    .line 63
    invoke-static {v0}, Landroidx/compose/ui/graphics/h0;->a(Landroidx/compose/ui/graphics/l3;)Landroidx/compose/ui/graphics/z1;

    .line 66
    move-result-object v6

    .line 67
    sub-float v10, v2, p3

    .line 69
    sub-float v11, v5, p3

    .line 71
    shr-long v1, p5, v1

    .line 73
    long-to-int v1, v1

    .line 74
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 77
    move-result v12

    .line 78
    and-long v1, p5, v3

    .line 80
    long-to-int v1, v1

    .line 81
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 84
    move-result v13

    .line 85
    move-object/from16 v1, p0

    .line 87
    iget-object v14, v1, Landroidx/compose/ui/graphics/shadow/f;->k:Landroidx/compose/ui/graphics/a4;

    .line 89
    const/4 v2, 0x0

    .line 90
    cmpl-float v2, p3, v2

    .line 92
    if-lez v2, :cond_0

    .line 94
    invoke-static/range {p3 .. p3}, Landroidx/compose/ui/graphics/shadow/d;->a(F)Landroid/graphics/BlurMaskFilter;

    .line 97
    move-result-object v2

    .line 98
    :goto_0
    move-object/from16 v18, v2

    .line 100
    goto :goto_1

    .line 101
    :cond_0
    const/4 v2, 0x0

    .line 102
    goto :goto_0

    .line 103
    :goto_1
    const/16 v20, 0xb

    .line 105
    const/16 v21, 0x0

    .line 107
    const-wide/16 v15, 0x0

    .line 109
    const/16 v17, 0x0

    .line 111
    const/16 v19, 0x0

    .line 113
    invoke-static/range {v14 .. v21}, Landroidx/compose/ui/graphics/shadow/c;->b(Landroidx/compose/ui/graphics/a4;JILandroid/graphics/BlurMaskFilter;IILjava/lang/Object;)Landroidx/compose/ui/graphics/a4;

    .line 116
    move-object v7, v6

    .line 117
    check-cast v7, Landroidx/compose/ui/graphics/g0;

    .line 119
    move/from16 v9, p3

    .line 121
    move/from16 v8, p3

    .line 123
    invoke-virtual/range {v7 .. v14}, Landroidx/compose/ui/graphics/g0;->P(FFFFFFLandroidx/compose/ui/graphics/a4;)V

    .line 126
    return-object v0
.end method

.method private final k(Landroidx/compose/ui/graphics/l3;Landroidx/compose/ui/graphics/x1;)Landroidx/compose/ui/graphics/x1;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/shadow/f;->m:Landroidx/compose/ui/graphics/x2;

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
    sget-object v0, Landroidx/compose/ui/graphics/x1;->c:Landroidx/compose/ui/graphics/x1$a;

    .line 19
    const/4 v1, 0x6

    .line 20
    const/4 v2, 0x0

    .line 21
    const/4 v3, 0x0

    .line 22
    invoke-static {p1, v3, v3, v1, v2}, Landroidx/compose/ui/graphics/g5;->c(Landroidx/compose/ui/graphics/l3;IIILjava/lang/Object;)Landroid/graphics/Shader;

    .line 25
    move-result-object v1

    .line 26
    invoke-static {v1}, Landroidx/compose/ui/graphics/y1;->a(Landroid/graphics/Shader;)Landroidx/compose/ui/graphics/f5;

    .line 29
    move-result-object v1

    .line 30
    instance-of v2, p2, Landroidx/compose/ui/graphics/f5;

    .line 32
    if-eqz v2, :cond_2

    .line 34
    check-cast p2, Landroidx/compose/ui/graphics/f5;

    .line 36
    invoke-interface {p1}, Landroidx/compose/ui/graphics/l3;->getWidth()I

    .line 39
    move-result v2

    .line 40
    int-to-float v2, v2

    .line 41
    invoke-interface {p1}, Landroidx/compose/ui/graphics/l3;->getHeight()I

    .line 44
    move-result p1

    .line 45
    int-to-float p1, p1

    .line 46
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 49
    move-result v2

    .line 50
    int-to-long v2, v2

    .line 51
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 54
    move-result p1

    .line 55
    int-to-long v4, p1

    .line 56
    const/16 p1, 0x20

    .line 58
    shl-long/2addr v2, p1

    .line 59
    const-wide v6, 0xffffffffL

    .line 64
    and-long/2addr v4, v6

    .line 65
    or-long/2addr v2, v4

    .line 66
    invoke-virtual {p2, v2, v3}, Landroidx/compose/ui/graphics/f5;->d(J)Landroid/graphics/Shader;

    .line 69
    move-result-object p1

    .line 70
    invoke-static {p1}, Landroidx/compose/ui/graphics/y1;->a(Landroid/graphics/Shader;)Landroidx/compose/ui/graphics/f5;

    .line 73
    move-result-object p2

    .line 74
    :cond_2
    sget-object p1, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 76
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->z()I

    .line 82
    move-result p1

    .line 83
    invoke-virtual {v0, v1, p2, p1}, Landroidx/compose/ui/graphics/x1$a;->a(Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/x1;I)Landroidx/compose/ui/graphics/x1;

    .line 86
    move-result-object p1

    .line 87
    check-cast p1, Landroidx/compose/ui/graphics/x2;

    .line 89
    iput-object p1, p0, Landroidx/compose/ui/graphics/shadow/f;->m:Landroidx/compose/ui/graphics/x2;

    .line 91
    return-object p1
.end method


# virtual methods
.method protected a(Landroidx/compose/ui/graphics/drawscope/f;JJLandroidx/compose/ui/graphics/d4;)V
    .locals 8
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
    iget-object v0, p0, Landroidx/compose/ui/graphics/shadow/f;->j:Landroidx/compose/ui/graphics/shadow/l;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/shadow/l;->g()F

    .line 6
    move-result v0

    .line 7
    invoke-interface {p1, v0}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 10
    move-result v4

    .line 11
    iget-object v0, p0, Landroidx/compose/ui/graphics/shadow/f;->j:Landroidx/compose/ui/graphics/shadow/l;

    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/shadow/l;->h()F

    .line 16
    move-result v0

    .line 17
    invoke-interface {p1, v0}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 20
    move-result v5

    .line 21
    if-eqz p6, :cond_0

    .line 23
    move-object v1, p0

    .line 24
    move-wide v2, p2

    .line 25
    move v6, v5

    .line 26
    move v5, v4

    .line 27
    move-object v4, p6

    .line 28
    invoke-direct/range {v1 .. v6}, Landroidx/compose/ui/graphics/shadow/f;->h(JLandroidx/compose/ui/graphics/d4;FF)Landroidx/compose/ui/graphics/l3;

    .line 31
    move-result-object p1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move-object v1, p0

    .line 34
    move-wide v2, p2

    .line 35
    move-wide v6, p4

    .line 36
    invoke-direct/range {v1 .. v7}, Landroidx/compose/ui/graphics/shadow/f;->i(JFFJ)Landroidx/compose/ui/graphics/l3;

    .line 39
    move-result-object p1

    .line 40
    :goto_0
    iput-object p1, v1, Landroidx/compose/ui/graphics/shadow/f;->l:Landroidx/compose/ui/graphics/l3;

    .line 42
    return-void
.end method

.method protected f(Landroidx/compose/ui/graphics/drawscope/f;JJLandroidx/compose/ui/graphics/d4;FLandroidx/compose/ui/graphics/i2;Landroidx/compose/ui/graphics/x1;I)V
    .locals 14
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
    move-object v1, p1

    .line 2
    move-object/from16 v0, p9

    .line 4
    iget-object v2, p0, Landroidx/compose/ui/graphics/shadow/f;->l:Landroidx/compose/ui/graphics/l3;

    .line 6
    if-eqz v2, :cond_1

    .line 8
    iget-object v3, p0, Landroidx/compose/ui/graphics/shadow/f;->j:Landroidx/compose/ui/graphics/shadow/l;

    .line 10
    invoke-virtual {v3}, Landroidx/compose/ui/graphics/shadow/l;->g()F

    .line 13
    move-result v3

    .line 14
    invoke-interface {p1, v3}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 17
    move-result v3

    .line 18
    iget-object v4, p0, Landroidx/compose/ui/graphics/shadow/f;->j:Landroidx/compose/ui/graphics/shadow/l;

    .line 20
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/shadow/l;->h()F

    .line 23
    move-result v4

    .line 24
    invoke-interface {p1, v4}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 27
    move-result v4

    .line 28
    add-float/2addr v4, v3

    .line 29
    neg-float v13, v4

    .line 30
    const-wide v3, 0xffffffffL

    .line 35
    const/16 v5, 0x20

    .line 37
    if-eqz v0, :cond_0

    .line 39
    if-nez p8, :cond_0

    .line 41
    invoke-direct {p0, v2, v0}, Landroidx/compose/ui/graphics/shadow/f;->k(Landroidx/compose/ui/graphics/l3;Landroidx/compose/ui/graphics/x1;)Landroidx/compose/ui/graphics/x1;

    .line 44
    move-result-object v0

    .line 45
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 48
    move-result-object v6

    .line 49
    invoke-interface {v6}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 52
    move-result-object v6

    .line 53
    invoke-interface {v6, v13, v13}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 56
    :try_start_0
    invoke-interface {v2}, Landroidx/compose/ui/graphics/l3;->getWidth()I

    .line 59
    move-result v6

    .line 60
    int-to-float v6, v6

    .line 61
    invoke-interface {v2}, Landroidx/compose/ui/graphics/l3;->getHeight()I

    .line 64
    move-result v2

    .line 65
    int-to-float v2, v2

    .line 66
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 69
    move-result v6

    .line 70
    int-to-long v6, v6

    .line 71
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 74
    move-result v2

    .line 75
    int-to-long v8, v2

    .line 76
    shl-long v5, v6, v5

    .line 78
    and-long v2, v8, v3

    .line 80
    or-long/2addr v5, v2

    .line 81
    const/4 v8, 0x0

    .line 82
    const/4 v9, 0x0

    .line 83
    const/16 v11, 0x32

    .line 85
    const/4 v12, 0x0

    .line 86
    const-wide/16 v3, 0x0

    .line 88
    move/from16 v7, p7

    .line 90
    move/from16 v10, p10

    .line 92
    move-object v2, v0

    .line 93
    invoke-static/range {v1 .. v12}, Landroidx/compose/ui/graphics/drawscope/f;->d4(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/x1;JJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 96
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 99
    move-result-object v0

    .line 100
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 103
    move-result-object v0

    .line 104
    neg-float v1, v13

    .line 105
    invoke-interface {v0, v1, v1}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 108
    return-void

    .line 109
    :catchall_0
    move-exception v0

    .line 110
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 113
    move-result-object v1

    .line 114
    invoke-interface {v1}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 117
    move-result-object v1

    .line 118
    neg-float v2, v13

    .line 119
    invoke-interface {v1, v2, v2}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 122
    throw v0

    .line 123
    :cond_0
    invoke-static {v13}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 126
    move-result v0

    .line 127
    int-to-long v6, v0

    .line 128
    invoke-static {v13}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 131
    move-result v0

    .line 132
    int-to-long v8, v0

    .line 133
    shl-long v5, v6, v5

    .line 135
    and-long/2addr v3, v8

    .line 136
    or-long/2addr v3, v5

    .line 137
    const/4 v10, 0x0

    .line 138
    const/4 v6, 0x0

    .line 139
    const/16 v9, 0x8

    .line 141
    move-object v1, p1

    .line 142
    move/from16 v5, p7

    .line 144
    move-object/from16 v7, p8

    .line 146
    move/from16 v8, p10

    .line 148
    invoke-static/range {v1 .. v10}, Landroidx/compose/ui/graphics/drawscope/f;->B3(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/l3;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 151
    :cond_1
    return-void
.end method

.method public final j()Landroidx/compose/ui/graphics/shadow/l;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/shadow/f;->j:Landroidx/compose/ui/graphics/shadow/l;

    .line 3
    return-object v0
.end method
