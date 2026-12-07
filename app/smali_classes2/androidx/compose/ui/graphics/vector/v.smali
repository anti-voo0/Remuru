.class public final Landroidx/compose/ui/graphics/vector/v;
.super Ljava/lang/Object;
.source "VectorPainter.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nVectorPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainterKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 9 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 10 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,469:1\n75#2:470\n75#2:495\n1047#3,6:471\n1047#3,6:477\n1047#3,6:483\n1047#3,6:489\n1047#3,3:499\n1050#3,3:503\n53#4,3:496\n53#4,3:527\n60#4:531\n70#4:534\n53#4,3:537\n1#5:502\n167#6,6:506\n249#6,14:512\n33#7:526\n33#7:536\n57#8:530\n61#8:533\n23#9:532\n23#9:535\n635#10:540\n*S KotlinDebug\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainterKt\n*L\n131#1:470\n171#1:495\n135#1:471,6\n136#1:477,6\n147#1:483,6\n159#1:489,6\n173#1:499,3\n173#1:503,3\n172#1:496,3\n312#1:527,3\n320#1:531\n321#1:534\n319#1:537,3\n257#1:506,6\n257#1:512,14\n312#1:526\n319#1:536\n320#1:530\n321#1:533\n320#1:532\n321#1:535\n329#1:540\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u001a\u0093\u0001\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2@\u0010\u0011\u001a<\u0012\u0013\u0012\u00110\u0003\u00a2\u0006\u000c\u0008\r\u0012\u0008\u0008\u0007\u0012\u0004\u0008\u0008(\u0004\u0012\u0013\u0012\u00110\u0003\u00a2\u0006\u000c\u0008\r\u0012\u0008\u0008\u0007\u0012\u0004\u0008\u0008(\u0005\u0012\u0004\u0012\u00020\u000e0\u000c\u00a2\u0006\u0002\u0008\u000f\u00a2\u0006\u0002\u0008\u0010H\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u001a\u009d\u0001\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u00152@\u0010\u0011\u001a<\u0012\u0013\u0012\u00110\u0003\u00a2\u0006\u000c\u0008\r\u0012\u0008\u0008\u0007\u0012\u0004\u0008\u0008(\u0004\u0012\u0013\u0012\u00110\u0003\u00a2\u0006\u000c\u0008\r\u0012\u0008\u0008\u0007\u0012\u0004\u0008\u0008(\u0005\u0012\u0004\u0012\u00020\u000e0\u000c\u00a2\u0006\u0002\u0008\u000f\u00a2\u0006\u0002\u0008\u0010H\u0007\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u001a\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019H\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u001a-\u0010!\u001a\u00020\u000e*\u00020\u001d2\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u000e0\u001e\u00a2\u0006\u0002\u0008\u001fH\u0082\u0008\u00a2\u0006\u0004\u0008!\u0010\"\u001a#\u0010%\u001a\u00020$*\u00020#2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008%\u0010&\u001a\'\u0010(\u001a\u00020$2\u0006\u0010\'\u001a\u00020$2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008(\u0010)\u001a!\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008+\u0010,\u001aA\u0010/\u001a\u00020\u0012*\u00020\u00122\u0006\u0010\'\u001a\u00020$2\u0006\u0010-\u001a\u00020$2\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0010.\u001a\u0004\u0018\u00010*2\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u0015H\u0000\u00a2\u0006\u0004\u0008/\u00100\u001a\'\u00105\u001a\u00020\u00122\u0006\u00101\u001a\u00020#2\u0006\u00102\u001a\u00020\u00192\u0006\u00104\u001a\u000203H\u0000\u00a2\u0006\u0004\u00085\u00106\u001a\u001b\u00109\u001a\u000203*\u0002032\u0006\u00108\u001a\u000207H\u0000\u00a2\u0006\u0004\u00089\u0010:\u001a-\u0010?\u001a\u00020\u000e2\u0006\u0010;\u001a\u0002072\u0014\u0008\u0002\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020=0<H\u0007\u00a2\u0006\u0004\u0008?\u0010@\"\u0014\u0010B\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008?\u0010A\u00a8\u0006C"
    }
    d2 = {
        "Landroidx/compose/ui/unit/i;",
        "defaultWidth",
        "defaultHeight",
        "",
        "viewportWidth",
        "viewportHeight",
        "",
        "name",
        "Landroidx/compose/ui/graphics/h2;",
        "tintColor",
        "Landroidx/compose/ui/graphics/n1;",
        "tintBlendMode",
        "Lkotlin/Function2;",
        "Lkotlin/ParameterName;",
        "",
        "Landroidx/compose/runtime/q;",
        "Landroidx/compose/ui/graphics/vector/o;",
        "content",
        "Landroidx/compose/ui/graphics/vector/u;",
        "k",
        "(FFFFLjava/lang/String;JILkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)Landroidx/compose/ui/graphics/vector/u;",
        "",
        "autoMirror",
        "l",
        "(FFFFLjava/lang/String;JIZLkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)Landroidx/compose/ui/graphics/vector/u;",
        "Landroidx/compose/ui/graphics/vector/d;",
        "image",
        "j",
        "(Landroidx/compose/ui/graphics/vector/d;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/vector/u;",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "Lkotlin/Function1;",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "g",
        "(Landroidx/compose/ui/graphics/drawscope/f;Lkotlin/jvm/functions/Function1;)V",
        "Landroidx/compose/ui/unit/e;",
        "Lo0/n;",
        "h",
        "(Landroidx/compose/ui/unit/e;FF)J",
        "defaultSize",
        "i",
        "(JFF)J",
        "Landroidx/compose/ui/graphics/i2;",
        "d",
        "(JI)Landroidx/compose/ui/graphics/i2;",
        "viewportSize",
        "intrinsicColorFilter",
        "b",
        "(Landroidx/compose/ui/graphics/vector/u;JJLjava/lang/String;Landroidx/compose/ui/graphics/i2;Z)Landroidx/compose/ui/graphics/vector/u;",
        "density",
        "imageVector",
        "Landroidx/compose/ui/graphics/vector/c;",
        "root",
        "f",
        "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/graphics/vector/d;Landroidx/compose/ui/graphics/vector/c;)Landroidx/compose/ui/graphics/vector/u;",
        "Landroidx/compose/ui/graphics/vector/r;",
        "currentGroup",
        "e",
        "(Landroidx/compose/ui/graphics/vector/c;Landroidx/compose/ui/graphics/vector/r;)Landroidx/compose/ui/graphics/vector/c;",
        "group",
        "",
        "Landroidx/compose/ui/graphics/vector/q;",
        "configs",
        "a",
        "(Landroidx/compose/ui/graphics/vector/r;Ljava/util/Map;Landroidx/compose/runtime/h0;II)V",
        "Ljava/lang/String;",
        "RootGroupName",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nVectorPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainterKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 9 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 10 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,469:1\n75#2:470\n75#2:495\n1047#3,6:471\n1047#3,6:477\n1047#3,6:483\n1047#3,6:489\n1047#3,3:499\n1050#3,3:503\n53#4,3:496\n53#4,3:527\n60#4:531\n70#4:534\n53#4,3:537\n1#5:502\n167#6,6:506\n249#6,14:512\n33#7:526\n33#7:536\n57#8:530\n61#8:533\n23#9:532\n23#9:535\n635#10:540\n*S KotlinDebug\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainterKt\n*L\n131#1:470\n171#1:495\n135#1:471,6\n136#1:477,6\n147#1:483,6\n159#1:489,6\n173#1:499,3\n173#1:503,3\n172#1:496,3\n312#1:527,3\n320#1:531\n321#1:534\n319#1:537,3\n257#1:506,6\n257#1:512,14\n312#1:526\n319#1:536\n320#1:530\n321#1:533\n320#1:532\n321#1:535\n329#1:540\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "VectorRootGroup"

    sput-object v0, Landroidx/compose/ui/graphics/vector/v;->a:Ljava/lang/String;

    return-void
.end method

.method public static final a(Landroidx/compose/ui/graphics/vector/r;Ljava/util/Map;Landroidx/compose/runtime/h0;II)V
    .locals 23
    .param p0    # Landroidx/compose/ui/graphics/vector/r;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/util/Map;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x487c
        key = -0x1a9827a1
        startOffset = 0x3e1d
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.graphics.vector.VectorComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/graphics/vector/r;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Landroidx/compose/ui/graphics/vector/q;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p3

    .line 5
    move/from16 v2, p4

    .line 7
    const v3, -0x1a9827a1

    .line 10
    move-object/from16 v4, p2

    .line 12
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v14

    .line 16
    and-int/lit8 v4, v1, 0x6

    .line 18
    if-nez v4, :cond_1

    .line 20
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 23
    move-result v4

    .line 24
    if-eqz v4, :cond_0

    .line 26
    const/4 v4, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v4, 0x2

    .line 29
    :goto_0
    or-int/2addr v4, v1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v4, v1

    .line 32
    :goto_1
    and-int/lit8 v5, v2, 0x2

    .line 34
    if-eqz v5, :cond_3

    .line 36
    or-int/lit8 v4, v4, 0x30

    .line 38
    :cond_2
    move-object/from16 v6, p1

    .line 40
    goto :goto_3

    .line 41
    :cond_3
    and-int/lit8 v6, v1, 0x30

    .line 43
    if-nez v6, :cond_2

    .line 45
    move-object/from16 v6, p1

    .line 47
    invoke-interface {v14, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 50
    move-result v7

    .line 51
    if-eqz v7, :cond_4

    .line 53
    const/16 v7, 0x20

    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v7, 0x10

    .line 58
    :goto_2
    or-int/2addr v4, v7

    .line 59
    :goto_3
    and-int/lit8 v7, v4, 0x13

    .line 61
    const/16 v8, 0x12

    .line 63
    if-eq v7, v8, :cond_5

    .line 65
    const/4 v7, 0x1

    .line 66
    goto :goto_4

    .line 67
    :cond_5
    const/4 v7, 0x0

    .line 68
    :goto_4
    and-int/lit8 v8, v4, 0x1

    .line 70
    invoke-interface {v14, v7, v8}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 73
    move-result v7

    .line 74
    if-eqz v7, :cond_e

    .line 76
    if-eqz v5, :cond_6

    .line 78
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 81
    move-result-object v5

    .line 82
    goto :goto_5

    .line 83
    :cond_6
    move-object v5, v6

    .line 84
    :goto_5
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 87
    move-result v6

    .line 88
    if-eqz v6, :cond_7

    .line 90
    const/4 v6, -0x1

    .line 91
    const-string v7, "androidx.compose.ui.graphics.vector.RenderVectorGroup (VectorPainter.kt:423)"

    .line 93
    invoke-static {v3, v4, v6, v7}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 96
    :cond_7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    new-instance v3, Landroidx/compose/ui/graphics/vector/r$a;

    .line 101
    invoke-direct {v3, v0}, Landroidx/compose/ui/graphics/vector/r$a;-><init>(Landroidx/compose/ui/graphics/vector/r;)V

    .line 104
    :goto_6
    invoke-virtual {v3}, Landroidx/compose/ui/graphics/vector/r$a;->hasNext()Z

    .line 107
    move-result v4

    .line 108
    if-eqz v4, :cond_c

    .line 110
    invoke-virtual {v3}, Landroidx/compose/ui/graphics/vector/r$a;->b()Landroidx/compose/ui/graphics/vector/t;

    .line 113
    move-result-object v4

    .line 114
    instance-of v6, v4, Landroidx/compose/ui/graphics/vector/w;

    .line 116
    if-eqz v6, :cond_9

    .line 118
    const v6, 0x2f97786b

    .line 121
    invoke-interface {v14, v6}, Landroidx/compose/runtime/h0;->N(I)V

    .line 124
    check-cast v4, Landroidx/compose/ui/graphics/vector/w;

    .line 126
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/vector/w;->e()Ljava/lang/String;

    .line 129
    move-result-object v6

    .line 130
    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    move-result-object v6

    .line 134
    check-cast v6, Landroidx/compose/ui/graphics/vector/q;

    .line 136
    if-nez v6, :cond_8

    .line 138
    new-instance v6, Landroidx/compose/ui/graphics/vector/v$c;

    .line 140
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 143
    :cond_8
    sget-object v7, Landroidx/compose/ui/graphics/vector/x$c;->b:Landroidx/compose/ui/graphics/vector/x$c;

    .line 145
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/vector/w;->i()Ljava/util/List;

    .line 148
    move-result-object v8

    .line 149
    invoke-interface {v6, v7, v8}, Landroidx/compose/ui/graphics/vector/q;->b(Landroidx/compose/ui/graphics/vector/x;Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    move-result-object v7

    .line 153
    check-cast v7, Ljava/util/List;

    .line 155
    move-object v8, v5

    .line 156
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/vector/w;->j()I

    .line 159
    move-result v5

    .line 160
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/vector/w;->e()Ljava/lang/String;

    .line 163
    move-result-object v10

    .line 164
    sget-object v11, Landroidx/compose/ui/graphics/vector/x$a;->b:Landroidx/compose/ui/graphics/vector/x$a;

    .line 166
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/vector/w;->b()Landroidx/compose/ui/graphics/x1;

    .line 169
    move-result-object v12

    .line 170
    invoke-interface {v6, v11, v12}, Landroidx/compose/ui/graphics/vector/q;->b(Landroidx/compose/ui/graphics/vector/x;Ljava/lang/Object;)Ljava/lang/Object;

    .line 173
    move-result-object v11

    .line 174
    check-cast v11, Landroidx/compose/ui/graphics/x1;

    .line 176
    sget-object v12, Landroidx/compose/ui/graphics/vector/x$b;->b:Landroidx/compose/ui/graphics/vector/x$b;

    .line 178
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/vector/w;->c()F

    .line 181
    move-result v13

    .line 182
    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 185
    move-result-object v13

    .line 186
    invoke-interface {v6, v12, v13}, Landroidx/compose/ui/graphics/vector/q;->b(Landroidx/compose/ui/graphics/vector/x;Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    move-result-object v12

    .line 190
    check-cast v12, Ljava/lang/Number;

    .line 192
    invoke-virtual {v12}, Ljava/lang/Number;->floatValue()F

    .line 195
    move-result v12

    .line 196
    sget-object v13, Landroidx/compose/ui/graphics/vector/x$i;->b:Landroidx/compose/ui/graphics/vector/x$i;

    .line 198
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/vector/w;->l()Landroidx/compose/ui/graphics/x1;

    .line 201
    move-result-object v15

    .line 202
    invoke-interface {v6, v13, v15}, Landroidx/compose/ui/graphics/vector/q;->b(Landroidx/compose/ui/graphics/vector/x;Ljava/lang/Object;)Ljava/lang/Object;

    .line 205
    move-result-object v13

    .line 206
    check-cast v13, Landroidx/compose/ui/graphics/x1;

    .line 208
    sget-object v15, Landroidx/compose/ui/graphics/vector/x$j;->b:Landroidx/compose/ui/graphics/vector/x$j;

    .line 210
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/vector/w;->m()F

    .line 213
    move-result v16

    .line 214
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 217
    move-result-object v9

    .line 218
    invoke-interface {v6, v15, v9}, Landroidx/compose/ui/graphics/vector/q;->b(Landroidx/compose/ui/graphics/vector/x;Ljava/lang/Object;)Ljava/lang/Object;

    .line 221
    move-result-object v9

    .line 222
    check-cast v9, Ljava/lang/Number;

    .line 224
    invoke-virtual {v9}, Ljava/lang/Number;->floatValue()F

    .line 227
    move-result v9

    .line 228
    sget-object v15, Landroidx/compose/ui/graphics/vector/x$k;->b:Landroidx/compose/ui/graphics/vector/x$k;

    .line 230
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/vector/w;->s()F

    .line 233
    move-result v16

    .line 234
    move-object/from16 p1, v3

    .line 236
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 239
    move-result-object v3

    .line 240
    invoke-interface {v6, v15, v3}, Landroidx/compose/ui/graphics/vector/q;->b(Landroidx/compose/ui/graphics/vector/x;Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    move-result-object v3

    .line 244
    check-cast v3, Ljava/lang/Number;

    .line 246
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 249
    move-result v3

    .line 250
    move-object v15, v8

    .line 251
    move v8, v12

    .line 252
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/vector/w;->n()I

    .line 255
    move-result v12

    .line 256
    move-object/from16 v16, v10

    .line 258
    move v10, v9

    .line 259
    move-object v9, v13

    .line 260
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/vector/w;->o()I

    .line 263
    move-result v13

    .line 264
    move-object/from16 v18, v14

    .line 266
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/vector/w;->q()F

    .line 269
    move-result v14

    .line 270
    move/from16 v17, v3

    .line 272
    sget-object v3, Landroidx/compose/ui/graphics/vector/x$p;->b:Landroidx/compose/ui/graphics/vector/x$p;

    .line 274
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/vector/w;->x()F

    .line 277
    move-result v19

    .line 278
    move-object/from16 v20, v4

    .line 280
    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 283
    move-result-object v4

    .line 284
    invoke-interface {v6, v3, v4}, Landroidx/compose/ui/graphics/vector/q;->b(Landroidx/compose/ui/graphics/vector/x;Ljava/lang/Object;)Ljava/lang/Object;

    .line 287
    move-result-object v3

    .line 288
    check-cast v3, Ljava/lang/Number;

    .line 290
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 293
    move-result v3

    .line 294
    sget-object v4, Landroidx/compose/ui/graphics/vector/x$n;->b:Landroidx/compose/ui/graphics/vector/x$n;

    .line 296
    invoke-virtual/range {v20 .. v20}, Landroidx/compose/ui/graphics/vector/w;->t()F

    .line 299
    move-result v19

    .line 300
    move/from16 v21, v3

    .line 302
    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 305
    move-result-object v3

    .line 306
    invoke-interface {v6, v4, v3}, Landroidx/compose/ui/graphics/vector/q;->b(Landroidx/compose/ui/graphics/vector/x;Ljava/lang/Object;)Ljava/lang/Object;

    .line 309
    move-result-object v3

    .line 310
    check-cast v3, Ljava/lang/Number;

    .line 312
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 315
    move-result v3

    .line 316
    sget-object v4, Landroidx/compose/ui/graphics/vector/x$o;->b:Landroidx/compose/ui/graphics/vector/x$o;

    .line 318
    invoke-virtual/range {v20 .. v20}, Landroidx/compose/ui/graphics/vector/w;->w()F

    .line 321
    move-result v19

    .line 322
    move/from16 v20, v3

    .line 324
    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 327
    move-result-object v3

    .line 328
    invoke-interface {v6, v4, v3}, Landroidx/compose/ui/graphics/vector/q;->b(Landroidx/compose/ui/graphics/vector/x;Ljava/lang/Object;)Ljava/lang/Object;

    .line 331
    move-result-object v3

    .line 332
    check-cast v3, Ljava/lang/Number;

    .line 334
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 337
    move-result v3

    .line 338
    move-object v6, v15

    .line 339
    move/from16 v15, v21

    .line 341
    const/16 v21, 0x0

    .line 343
    const/16 v19, 0x0

    .line 345
    move-object v4, v6

    .line 346
    move-object/from16 v6, v16

    .line 348
    move/from16 v16, v20

    .line 350
    const/16 v20, 0x0

    .line 352
    move/from16 v22, v17

    .line 354
    move/from16 v17, v3

    .line 356
    move-object v3, v4

    .line 357
    move-object v4, v7

    .line 358
    move-object v7, v11

    .line 359
    move/from16 v11, v22

    .line 361
    invoke-static/range {v4 .. v21}, Landroidx/compose/ui/graphics/vector/p;->b(Ljava/util/List;ILjava/lang/String;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/x1;FFIIFFFFLandroidx/compose/runtime/h0;III)V

    .line 364
    move-object/from16 v14, v18

    .line 366
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 369
    move-object v5, v3

    .line 370
    move-object/from16 v3, p1

    .line 372
    goto/16 :goto_6

    .line 374
    :cond_9
    move-object/from16 p1, v3

    .line 376
    move-object v3, v5

    .line 377
    instance-of v5, v4, Landroidx/compose/ui/graphics/vector/r;

    .line 379
    if-eqz v5, :cond_b

    .line 381
    const v5, 0x2fad0e0c

    .line 384
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->N(I)V

    .line 387
    move-object v5, v4

    .line 388
    check-cast v5, Landroidx/compose/ui/graphics/vector/r;

    .line 390
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/vector/r;->i()Ljava/lang/String;

    .line 393
    move-result-object v6

    .line 394
    invoke-interface {v3, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 397
    move-result-object v6

    .line 398
    check-cast v6, Landroidx/compose/ui/graphics/vector/q;

    .line 400
    if-nez v6, :cond_a

    .line 402
    new-instance v6, Landroidx/compose/ui/graphics/vector/v$d;

    .line 404
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 407
    :cond_a
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/vector/r;->i()Ljava/lang/String;

    .line 410
    move-result-object v7

    .line 411
    sget-object v8, Landroidx/compose/ui/graphics/vector/x$f;->b:Landroidx/compose/ui/graphics/vector/x$f;

    .line 413
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/vector/r;->m()F

    .line 416
    move-result v9

    .line 417
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 420
    move-result-object v9

    .line 421
    invoke-interface {v6, v8, v9}, Landroidx/compose/ui/graphics/vector/q;->b(Landroidx/compose/ui/graphics/vector/x;Ljava/lang/Object;)Ljava/lang/Object;

    .line 424
    move-result-object v8

    .line 425
    check-cast v8, Ljava/lang/Number;

    .line 427
    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    .line 430
    move-result v8

    .line 431
    sget-object v9, Landroidx/compose/ui/graphics/vector/x$g;->b:Landroidx/compose/ui/graphics/vector/x$g;

    .line 433
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/vector/r;->n()F

    .line 436
    move-result v10

    .line 437
    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 440
    move-result-object v10

    .line 441
    invoke-interface {v6, v9, v10}, Landroidx/compose/ui/graphics/vector/q;->b(Landroidx/compose/ui/graphics/vector/x;Ljava/lang/Object;)Ljava/lang/Object;

    .line 444
    move-result-object v9

    .line 445
    check-cast v9, Ljava/lang/Number;

    .line 447
    invoke-virtual {v9}, Ljava/lang/Number;->floatValue()F

    .line 450
    move-result v9

    .line 451
    sget-object v10, Landroidx/compose/ui/graphics/vector/x$h;->b:Landroidx/compose/ui/graphics/vector/x$h;

    .line 453
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/vector/r;->o()F

    .line 456
    move-result v11

    .line 457
    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 460
    move-result-object v11

    .line 461
    invoke-interface {v6, v10, v11}, Landroidx/compose/ui/graphics/vector/q;->b(Landroidx/compose/ui/graphics/vector/x;Ljava/lang/Object;)Ljava/lang/Object;

    .line 464
    move-result-object v10

    .line 465
    check-cast v10, Ljava/lang/Number;

    .line 467
    invoke-virtual {v10}, Ljava/lang/Number;->floatValue()F

    .line 470
    move-result v10

    .line 471
    sget-object v11, Landroidx/compose/ui/graphics/vector/x$l;->b:Landroidx/compose/ui/graphics/vector/x$l;

    .line 473
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/vector/r;->s()F

    .line 476
    move-result v12

    .line 477
    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 480
    move-result-object v12

    .line 481
    invoke-interface {v6, v11, v12}, Landroidx/compose/ui/graphics/vector/q;->b(Landroidx/compose/ui/graphics/vector/x;Ljava/lang/Object;)Ljava/lang/Object;

    .line 484
    move-result-object v11

    .line 485
    check-cast v11, Ljava/lang/Number;

    .line 487
    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    .line 490
    move-result v11

    .line 491
    sget-object v12, Landroidx/compose/ui/graphics/vector/x$m;->b:Landroidx/compose/ui/graphics/vector/x$m;

    .line 493
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/vector/r;->t()F

    .line 496
    move-result v13

    .line 497
    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 500
    move-result-object v13

    .line 501
    invoke-interface {v6, v12, v13}, Landroidx/compose/ui/graphics/vector/q;->b(Landroidx/compose/ui/graphics/vector/x;Ljava/lang/Object;)Ljava/lang/Object;

    .line 504
    move-result-object v12

    .line 505
    check-cast v12, Ljava/lang/Number;

    .line 507
    invoke-virtual {v12}, Ljava/lang/Number;->floatValue()F

    .line 510
    move-result v12

    .line 511
    sget-object v13, Landroidx/compose/ui/graphics/vector/x$d;->b:Landroidx/compose/ui/graphics/vector/x$d;

    .line 513
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/vector/r;->j()F

    .line 516
    move-result v15

    .line 517
    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 520
    move-result-object v15

    .line 521
    invoke-interface {v6, v13, v15}, Landroidx/compose/ui/graphics/vector/q;->b(Landroidx/compose/ui/graphics/vector/x;Ljava/lang/Object;)Ljava/lang/Object;

    .line 524
    move-result-object v13

    .line 525
    check-cast v13, Ljava/lang/Number;

    .line 527
    invoke-virtual {v13}, Ljava/lang/Number;->floatValue()F

    .line 530
    move-result v13

    .line 531
    sget-object v15, Landroidx/compose/ui/graphics/vector/x$e;->b:Landroidx/compose/ui/graphics/vector/x$e;

    .line 533
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/vector/r;->l()F

    .line 536
    move-result v16

    .line 537
    move-object/from16 v17, v5

    .line 539
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 542
    move-result-object v5

    .line 543
    invoke-interface {v6, v15, v5}, Landroidx/compose/ui/graphics/vector/q;->b(Landroidx/compose/ui/graphics/vector/x;Ljava/lang/Object;)Ljava/lang/Object;

    .line 546
    move-result-object v5

    .line 547
    check-cast v5, Ljava/lang/Number;

    .line 549
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 552
    move-result v5

    .line 553
    sget-object v15, Landroidx/compose/ui/graphics/vector/x$c;->b:Landroidx/compose/ui/graphics/vector/x$c;

    .line 555
    move/from16 v16, v5

    .line 557
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/ui/graphics/vector/r;->e()Ljava/util/List;

    .line 560
    move-result-object v5

    .line 561
    invoke-interface {v6, v15, v5}, Landroidx/compose/ui/graphics/vector/q;->b(Landroidx/compose/ui/graphics/vector/x;Ljava/lang/Object;)Ljava/lang/Object;

    .line 564
    move-result-object v5

    .line 565
    check-cast v5, Ljava/util/List;

    .line 567
    new-instance v6, Landroidx/compose/ui/graphics/vector/v$a;

    .line 569
    invoke-direct {v6, v4, v3}, Landroidx/compose/ui/graphics/vector/v$a;-><init>(Landroidx/compose/ui/graphics/vector/t;Ljava/util/Map;)V

    .line 572
    const/16 v4, 0x36

    .line 574
    const v15, 0x566df4ae

    .line 577
    move-object/from16 v17, v3

    .line 579
    const/4 v3, 0x1

    .line 580
    invoke-static {v15, v3, v6, v14, v4}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 583
    move-result-object v4

    .line 584
    const/high16 v15, 0x30000000

    .line 586
    move v6, v13

    .line 587
    move-object v13, v4

    .line 588
    move-object v4, v7

    .line 589
    move/from16 v7, v16

    .line 591
    const/16 v16, 0x0

    .line 593
    move/from16 v22, v12

    .line 595
    move-object v12, v5

    .line 596
    move v5, v8

    .line 597
    move v8, v9

    .line 598
    move v9, v10

    .line 599
    move v10, v11

    .line 600
    move/from16 v11, v22

    .line 602
    invoke-static/range {v4 .. v16}, Landroidx/compose/ui/graphics/vector/p;->a(Ljava/lang/String;FFFFFFFLjava/util/List;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 605
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 608
    :goto_7
    move-object/from16 v3, p1

    .line 610
    move-object/from16 v5, v17

    .line 612
    goto/16 :goto_6

    .line 614
    :cond_b
    move-object/from16 v17, v3

    .line 616
    const/4 v3, 0x1

    .line 617
    const v4, 0x2fbc6863

    .line 620
    invoke-interface {v14, v4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 623
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 626
    goto :goto_7

    .line 627
    :cond_c
    move-object/from16 v17, v5

    .line 629
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 632
    move-result v3

    .line 633
    if-eqz v3, :cond_d

    .line 635
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 638
    :cond_d
    move-object/from16 v6, v17

    .line 640
    goto :goto_8

    .line 641
    :cond_e
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->E()V

    .line 644
    :goto_8
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 647
    move-result-object v3

    .line 648
    if-eqz v3, :cond_f

    .line 650
    new-instance v4, Landroidx/compose/ui/graphics/vector/v$b;

    .line 652
    invoke-direct {v4, v0, v6, v1, v2}, Landroidx/compose/ui/graphics/vector/v$b;-><init>(Landroidx/compose/ui/graphics/vector/r;Ljava/util/Map;II)V

    .line 655
    check-cast v3, Landroidx/compose/runtime/m6;

    .line 657
    invoke-virtual {v3, v4}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 660
    :cond_f
    return-void
.end method

.method public static final b(Landroidx/compose/ui/graphics/vector/u;JJLjava/lang/String;Landroidx/compose/ui/graphics/i2;Z)Landroidx/compose/ui/graphics/vector/u;
    .locals 0
    .param p0    # Landroidx/compose/ui/graphics/vector/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/graphics/vector/u;->D(J)V

    .line 4
    invoke-virtual {p0, p7}, Landroidx/compose/ui/graphics/vector/u;->y(Z)V

    .line 7
    invoke-virtual {p0, p6}, Landroidx/compose/ui/graphics/vector/u;->B(Landroidx/compose/ui/graphics/i2;)V

    .line 10
    invoke-virtual {p0, p3, p4}, Landroidx/compose/ui/graphics/vector/u;->E(J)V

    .line 13
    invoke-virtual {p0, p5}, Landroidx/compose/ui/graphics/vector/u;->C(Ljava/lang/String;)V

    .line 16
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/ui/graphics/vector/u;JJLjava/lang/String;Landroidx/compose/ui/graphics/i2;ZILjava/lang/Object;)Landroidx/compose/ui/graphics/vector/u;
    .locals 8

    .prologue
    .line 1
    and-int/lit8 v0, p8, 0x4

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const-string p5, "VectorRootGroup"

    .line 7
    :cond_0
    move-object v5, p5

    .line 8
    and-int/lit8 p5, p8, 0x10

    .line 10
    if-eqz p5, :cond_1

    .line 12
    const/4 p5, 0x0

    .line 13
    move v7, p5

    .line 14
    :goto_0
    move-object v0, p0

    .line 15
    move-wide v1, p1

    .line 16
    move-wide v3, p3

    .line 17
    move-object v6, p6

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move v7, p7

    .line 20
    goto :goto_0

    .line 21
    :goto_1
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/graphics/vector/v;->b(Landroidx/compose/ui/graphics/vector/u;JJLjava/lang/String;Landroidx/compose/ui/graphics/i2;Z)Landroidx/compose/ui/graphics/vector/u;

    .line 24
    return-object p0
.end method

.method private static final d(JI)Landroidx/compose/ui/graphics/i2;
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x10

    .line 3
    cmp-long v0, p0, v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object v0, Landroidx/compose/ui/graphics/i2;->b:Landroidx/compose/ui/graphics/i2$a;

    .line 9
    invoke-virtual {v0, p0, p1, p2}, Landroidx/compose/ui/graphics/i2$a;->c(JI)Landroidx/compose/ui/graphics/i2;

    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public static final e(Landroidx/compose/ui/graphics/vector/c;Landroidx/compose/ui/graphics/vector/r;)Landroidx/compose/ui/graphics/vector/c;
    .locals 5
    .param p0    # Landroidx/compose/ui/graphics/vector/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/graphics/vector/r;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/vector/r;->q()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_2

    .line 8
    invoke-virtual {p1, v1}, Landroidx/compose/ui/graphics/vector/r;->c(I)Landroidx/compose/ui/graphics/vector/t;

    .line 11
    move-result-object v2

    .line 12
    instance-of v3, v2, Landroidx/compose/ui/graphics/vector/w;

    .line 14
    if-eqz v3, :cond_0

    .line 16
    new-instance v3, Landroidx/compose/ui/graphics/vector/g;

    .line 18
    invoke-direct {v3}, Landroidx/compose/ui/graphics/vector/g;-><init>()V

    .line 21
    check-cast v2, Landroidx/compose/ui/graphics/vector/w;

    .line 23
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/w;->i()Ljava/util/List;

    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {v3, v4}, Landroidx/compose/ui/graphics/vector/g;->x(Ljava/util/List;)V

    .line 30
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/w;->j()I

    .line 33
    move-result v4

    .line 34
    invoke-virtual {v3, v4}, Landroidx/compose/ui/graphics/vector/g;->y(I)V

    .line 37
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/w;->e()Ljava/lang/String;

    .line 40
    move-result-object v4

    .line 41
    invoke-virtual {v3, v4}, Landroidx/compose/ui/graphics/vector/g;->w(Ljava/lang/String;)V

    .line 44
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/w;->b()Landroidx/compose/ui/graphics/x1;

    .line 47
    move-result-object v4

    .line 48
    invoke-virtual {v3, v4}, Landroidx/compose/ui/graphics/vector/g;->u(Landroidx/compose/ui/graphics/x1;)V

    .line 51
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/w;->c()F

    .line 54
    move-result v4

    .line 55
    invoke-virtual {v3, v4}, Landroidx/compose/ui/graphics/vector/g;->v(F)V

    .line 58
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/w;->l()Landroidx/compose/ui/graphics/x1;

    .line 61
    move-result-object v4

    .line 62
    invoke-virtual {v3, v4}, Landroidx/compose/ui/graphics/vector/g;->z(Landroidx/compose/ui/graphics/x1;)V

    .line 65
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/w;->m()F

    .line 68
    move-result v4

    .line 69
    invoke-virtual {v3, v4}, Landroidx/compose/ui/graphics/vector/g;->A(F)V

    .line 72
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/w;->s()F

    .line 75
    move-result v4

    .line 76
    invoke-virtual {v3, v4}, Landroidx/compose/ui/graphics/vector/g;->E(F)V

    .line 79
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/w;->n()I

    .line 82
    move-result v4

    .line 83
    invoke-virtual {v3, v4}, Landroidx/compose/ui/graphics/vector/g;->B(I)V

    .line 86
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/w;->o()I

    .line 89
    move-result v4

    .line 90
    invoke-virtual {v3, v4}, Landroidx/compose/ui/graphics/vector/g;->C(I)V

    .line 93
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/w;->q()F

    .line 96
    move-result v4

    .line 97
    invoke-virtual {v3, v4}, Landroidx/compose/ui/graphics/vector/g;->D(F)V

    .line 100
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/w;->x()F

    .line 103
    move-result v4

    .line 104
    invoke-virtual {v3, v4}, Landroidx/compose/ui/graphics/vector/g;->H(F)V

    .line 107
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/w;->t()F

    .line 110
    move-result v4

    .line 111
    invoke-virtual {v3, v4}, Landroidx/compose/ui/graphics/vector/g;->F(F)V

    .line 114
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/w;->w()F

    .line 117
    move-result v2

    .line 118
    invoke-virtual {v3, v2}, Landroidx/compose/ui/graphics/vector/g;->G(F)V

    .line 121
    invoke-virtual {p0, v1, v3}, Landroidx/compose/ui/graphics/vector/c;->r(ILandroidx/compose/ui/graphics/vector/l;)V

    .line 124
    goto :goto_1

    .line 125
    :cond_0
    instance-of v3, v2, Landroidx/compose/ui/graphics/vector/r;

    .line 127
    if-eqz v3, :cond_1

    .line 129
    new-instance v3, Landroidx/compose/ui/graphics/vector/c;

    .line 131
    invoke-direct {v3}, Landroidx/compose/ui/graphics/vector/c;-><init>()V

    .line 134
    check-cast v2, Landroidx/compose/ui/graphics/vector/r;

    .line 136
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/r;->i()Ljava/lang/String;

    .line 139
    move-result-object v4

    .line 140
    invoke-virtual {v3, v4}, Landroidx/compose/ui/graphics/vector/c;->A(Ljava/lang/String;)V

    .line 143
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/r;->m()F

    .line 146
    move-result v4

    .line 147
    invoke-virtual {v3, v4}, Landroidx/compose/ui/graphics/vector/c;->D(F)V

    .line 150
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/r;->n()F

    .line 153
    move-result v4

    .line 154
    invoke-virtual {v3, v4}, Landroidx/compose/ui/graphics/vector/c;->E(F)V

    .line 157
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/r;->o()F

    .line 160
    move-result v4

    .line 161
    invoke-virtual {v3, v4}, Landroidx/compose/ui/graphics/vector/c;->F(F)V

    .line 164
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/r;->s()F

    .line 167
    move-result v4

    .line 168
    invoke-virtual {v3, v4}, Landroidx/compose/ui/graphics/vector/c;->G(F)V

    .line 171
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/r;->t()F

    .line 174
    move-result v4

    .line 175
    invoke-virtual {v3, v4}, Landroidx/compose/ui/graphics/vector/c;->H(F)V

    .line 178
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/r;->j()F

    .line 181
    move-result v4

    .line 182
    invoke-virtual {v3, v4}, Landroidx/compose/ui/graphics/vector/c;->B(F)V

    .line 185
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/r;->l()F

    .line 188
    move-result v4

    .line 189
    invoke-virtual {v3, v4}, Landroidx/compose/ui/graphics/vector/c;->C(F)V

    .line 192
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/r;->e()Ljava/util/List;

    .line 195
    move-result-object v4

    .line 196
    invoke-virtual {v3, v4}, Landroidx/compose/ui/graphics/vector/c;->z(Ljava/util/List;)V

    .line 199
    invoke-static {v3, v2}, Landroidx/compose/ui/graphics/vector/v;->e(Landroidx/compose/ui/graphics/vector/c;Landroidx/compose/ui/graphics/vector/r;)Landroidx/compose/ui/graphics/vector/c;

    .line 202
    invoke-virtual {p0, v1, v3}, Landroidx/compose/ui/graphics/vector/c;->r(ILandroidx/compose/ui/graphics/vector/l;)V

    .line 205
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 207
    goto/16 :goto_0

    .line 209
    :cond_2
    return-object p0
.end method

.method public static final f(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/graphics/vector/d;Landroidx/compose/ui/graphics/vector/c;)Landroidx/compose/ui/graphics/vector/u;
    .locals 10
    .param p0    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/graphics/vector/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/vector/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/vector/d;->f()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/vector/d;->e()F

    .line 8
    move-result v1

    .line 9
    invoke-static {p0, v0, v1}, Landroidx/compose/ui/graphics/vector/v;->h(Landroidx/compose/ui/unit/e;FF)J

    .line 12
    move-result-wide v3

    .line 13
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/vector/d;->m()F

    .line 16
    move-result p0

    .line 17
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/vector/d;->l()F

    .line 20
    move-result v0

    .line 21
    invoke-static {v3, v4, p0, v0}, Landroidx/compose/ui/graphics/vector/v;->i(JFF)J

    .line 24
    move-result-wide v5

    .line 25
    new-instance v2, Landroidx/compose/ui/graphics/vector/u;

    .line 27
    invoke-direct {v2, p2}, Landroidx/compose/ui/graphics/vector/u;-><init>(Landroidx/compose/ui/graphics/vector/c;)V

    .line 30
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/vector/d;->h()Ljava/lang/String;

    .line 33
    move-result-object v7

    .line 34
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/vector/d;->k()J

    .line 37
    move-result-wide v0

    .line 38
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/vector/d;->j()I

    .line 41
    move-result p0

    .line 42
    invoke-static {v0, v1, p0}, Landroidx/compose/ui/graphics/vector/v;->d(JI)Landroidx/compose/ui/graphics/i2;

    .line 45
    move-result-object v8

    .line 46
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/vector/d;->d()Z

    .line 49
    move-result v9

    .line 50
    invoke-static/range {v2 .. v9}, Landroidx/compose/ui/graphics/vector/v;->b(Landroidx/compose/ui/graphics/vector/u;JJLjava/lang/String;Landroidx/compose/ui/graphics/i2;Z)Landroidx/compose/ui/graphics/vector/u;

    .line 53
    return-object v2
.end method

.method private static final g(Landroidx/compose/ui/graphics/drawscope/f;Lkotlin/jvm/functions/Function1;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/graphics/drawscope/f;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/drawscope/f;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->d0()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 8
    move-result-object v2

    .line 9
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 12
    move-result-wide v3

    .line 13
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 16
    move-result-object v5

    .line 17
    invoke-interface {v5}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 20
    :try_start_0
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 23
    move-result-object v5

    .line 24
    const/high16 v6, -0x40800000    # -1.0f

    .line 26
    const/high16 v7, 0x3f800000    # 1.0f

    .line 28
    invoke-interface {v5, v6, v7, v0, v1}, Landroidx/compose/ui/graphics/drawscope/j;->g(FFJ)V

    .line 31
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    invoke-static {v2, v3, v4}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 37
    return-void

    .line 38
    :catchall_0
    move-exception p0

    .line 39
    invoke-static {v2, v3, v4}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 42
    throw p0
.end method

.method private static final h(Landroidx/compose/ui/unit/e;FF)J
    .locals 4

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 4
    move-result p1

    .line 5
    invoke-interface {p0, p2}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 8
    move-result p0

    .line 9
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 12
    move-result p1

    .line 13
    int-to-long p1, p1

    .line 14
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 17
    move-result p0

    .line 18
    int-to-long v0, p0

    .line 19
    const/16 p0, 0x20

    .line 21
    shl-long p0, p1, p0

    .line 23
    const-wide v2, 0xffffffffL

    .line 28
    and-long/2addr v0, v2

    .line 29
    or-long/2addr p0, v0

    .line 30
    return-wide p0
.end method

.method private static final i(JFF)J
    .locals 4

    .prologue
    .line 1
    invoke-static {p2}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x20

    .line 7
    if-eqz v0, :cond_0

    .line 9
    shr-long v2, p0, v1

    .line 11
    long-to-int p2, v2

    .line 12
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 15
    move-result p2

    .line 16
    :cond_0
    invoke-static {p3}, Ljava/lang/Float;->isNaN(F)Z

    .line 19
    move-result v0

    .line 20
    const-wide v2, 0xffffffffL

    .line 25
    if-eqz v0, :cond_1

    .line 27
    and-long/2addr p0, v2

    .line 28
    long-to-int p0, p0

    .line 29
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 32
    move-result p3

    .line 33
    :cond_1
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 36
    move-result p0

    .line 37
    int-to-long p0, p0

    .line 38
    invoke-static {p3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 41
    move-result p2

    .line 42
    int-to-long p2, p2

    .line 43
    shl-long/2addr p0, v1

    .line 44
    and-long/2addr p2, v2

    .line 45
    or-long/2addr p0, p2

    .line 46
    return-wide p0
.end method

.method public static final j(Landroidx/compose/ui/graphics/vector/d;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/vector/u;
    .locals 6
    .param p0    # Landroidx/compose/ui/graphics/vector/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1e1c
        key = 0x544566b0
        startOffset = 0x1cac
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.ui.graphics.vector.rememberVectorPainter (VectorPainter.kt:169)"

    .line 9
    const v1, 0x544566b0

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p2, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 19
    move-result-object p2

    .line 20
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 23
    move-result-object p2

    .line 24
    check-cast p2, Landroidx/compose/ui/unit/e;

    .line 26
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/vector/d;->g()I

    .line 29
    move-result v0

    .line 30
    int-to-float v0, v0

    .line 31
    invoke-interface {p2}, Landroidx/compose/ui/unit/e;->a()F

    .line 34
    move-result v1

    .line 35
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 38
    move-result v0

    .line 39
    int-to-long v2, v0

    .line 40
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 43
    move-result v0

    .line 44
    int-to-long v0, v0

    .line 45
    const/16 v4, 0x20

    .line 47
    shl-long/2addr v2, v4

    .line 48
    const-wide v4, 0xffffffffL

    .line 53
    and-long/2addr v0, v4

    .line 54
    or-long/2addr v0, v2

    .line 55
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 58
    move-result v0

    .line 59
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 62
    move-result-object v1

    .line 63
    if-nez v0, :cond_1

    .line 65
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 67
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 70
    move-result-object v0

    .line 71
    if-ne v1, v0, :cond_2

    .line 73
    :cond_1
    new-instance v0, Landroidx/compose/ui/graphics/vector/c;

    .line 75
    invoke-direct {v0}, Landroidx/compose/ui/graphics/vector/c;-><init>()V

    .line 78
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/vector/d;->i()Landroidx/compose/ui/graphics/vector/r;

    .line 81
    move-result-object v1

    .line 82
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/vector/v;->e(Landroidx/compose/ui/graphics/vector/c;Landroidx/compose/ui/graphics/vector/r;)Landroidx/compose/ui/graphics/vector/c;

    .line 85
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    invoke-static {p2, p0, v0}, Landroidx/compose/ui/graphics/vector/v;->f(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/graphics/vector/d;Landroidx/compose/ui/graphics/vector/c;)Landroidx/compose/ui/graphics/vector/u;

    .line 90
    move-result-object v1

    .line 91
    invoke-interface {p1, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 94
    :cond_2
    check-cast v1, Landroidx/compose/ui/graphics/vector/u;

    .line 96
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 99
    move-result p0

    .line 100
    if-eqz p0, :cond_3

    .line 102
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 105
    :cond_3
    return-object v1
.end method

.method public static final k(FFFFLjava/lang/String;JILkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)Landroidx/compose/ui/graphics/vector/u;
    .locals 16
    .param p4    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xfae
        key = 0x18841a99
        startOffset = 0xd54
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/s;
        index = -0x1
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FFFF",
            "Ljava/lang/String;",
            "JI",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Ljava/lang/Float;",
            "-",
            "Ljava/lang/Float;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)",
            "Landroidx/compose/ui/graphics/vector/u;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Replace rememberVectorPainter graphicsLayer that consumes the auto mirror flag"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "rememberVectorPainter(defaultWidth, defaultHeight, viewportWidth, viewportHeight, name, tintColor, tintBlendMode, false, content)"
            imports = {
                "androidx.compose.ui.graphics.vector"
            }
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move/from16 v0, p10

    .line 3
    and-int/lit8 v1, p11, 0x4

    .line 5
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 7
    if-eqz v1, :cond_0

    .line 9
    move v5, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move/from16 v5, p2

    .line 13
    :goto_0
    and-int/lit8 v1, p11, 0x8

    .line 15
    if-eqz v1, :cond_1

    .line 17
    move v6, v2

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move/from16 v6, p3

    .line 21
    :goto_1
    and-int/lit8 v1, p11, 0x10

    .line 23
    if-eqz v1, :cond_2

    .line 25
    const-string v1, "VectorRootGroup"

    .line 27
    move-object v7, v1

    .line 28
    goto :goto_2

    .line 29
    :cond_2
    move-object/from16 v7, p4

    .line 31
    :goto_2
    and-int/lit8 v1, p11, 0x20

    .line 33
    if-eqz v1, :cond_3

    .line 35
    sget-object v1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 37
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 43
    move-result-wide v1

    .line 44
    move-wide v8, v1

    .line 45
    goto :goto_3

    .line 46
    :cond_3
    move-wide/from16 v8, p5

    .line 48
    :goto_3
    and-int/lit8 v1, p11, 0x40

    .line 50
    if-eqz v1, :cond_4

    .line 52
    sget-object v1, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 54
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->z()I

    .line 60
    move-result v1

    .line 61
    move v10, v1

    .line 62
    goto :goto_4

    .line 63
    :cond_4
    move/from16 v10, p7

    .line 65
    :goto_4
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 68
    move-result v1

    .line 69
    if-eqz v1, :cond_5

    .line 71
    const/4 v1, -0x1

    .line 72
    const-string v2, "androidx.compose.ui.graphics.vector.rememberVectorPainter (VectorPainter.kt:85)"

    .line 74
    const v3, 0x18841a99

    .line 77
    invoke-static {v3, v0, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 80
    :cond_5
    and-int/lit8 v1, v0, 0xe

    .line 82
    const/high16 v2, 0xc00000

    .line 84
    or-int/2addr v1, v2

    .line 85
    and-int/lit8 v2, v0, 0x70

    .line 87
    or-int/2addr v1, v2

    .line 88
    and-int/lit16 v2, v0, 0x380

    .line 90
    or-int/2addr v1, v2

    .line 91
    and-int/lit16 v2, v0, 0x1c00

    .line 93
    or-int/2addr v1, v2

    .line 94
    const v2, 0xe000

    .line 97
    and-int/2addr v2, v0

    .line 98
    or-int/2addr v1, v2

    .line 99
    const/high16 v2, 0x70000

    .line 101
    and-int/2addr v2, v0

    .line 102
    or-int/2addr v1, v2

    .line 103
    const/high16 v2, 0x380000

    .line 105
    and-int/2addr v2, v0

    .line 106
    or-int/2addr v1, v2

    .line 107
    shl-int/lit8 v0, v0, 0x3

    .line 109
    const/high16 v2, 0xe000000

    .line 111
    and-int/2addr v0, v2

    .line 112
    or-int v14, v1, v0

    .line 114
    const/4 v15, 0x0

    .line 115
    const/4 v11, 0x0

    .line 116
    move/from16 v3, p0

    .line 118
    move/from16 v4, p1

    .line 120
    move-object/from16 v12, p8

    .line 122
    move-object/from16 v13, p9

    .line 124
    invoke-static/range {v3 .. v15}, Landroidx/compose/ui/graphics/vector/v;->l(FFFFLjava/lang/String;JIZLkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)Landroidx/compose/ui/graphics/vector/u;

    .line 127
    move-result-object v0

    .line 128
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 131
    move-result v1

    .line 132
    if-eqz v1, :cond_6

    .line 134
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 137
    :cond_6
    return-object v0
.end method

.method public static final l(FFFFLjava/lang/String;JIZLkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)Landroidx/compose/ui/graphics/vector/u;
    .locals 17
    .param p4    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1ba3
        key = 0x647a49f5
        startOffset = 0x148c
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/s;
        index = -0x1
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FFFF",
            "Ljava/lang/String;",
            "JIZ",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Ljava/lang/Float;",
            "-",
            "Ljava/lang/Float;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)",
            "Landroidx/compose/ui/graphics/vector/u;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p9

    .line 3
    move-object/from16 v1, p10

    .line 5
    move/from16 v2, p11

    .line 7
    move/from16 v3, p12

    .line 9
    and-int/lit8 v4, v3, 0x4

    .line 11
    const/high16 v5, 0x7fc00000    # Float.NaN

    .line 13
    if-eqz v4, :cond_0

    .line 15
    move v4, v5

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move/from16 v4, p2

    .line 19
    :goto_0
    and-int/lit8 v6, v3, 0x8

    .line 21
    if-eqz v6, :cond_1

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move/from16 v5, p3

    .line 26
    :goto_1
    and-int/lit8 v6, v3, 0x10

    .line 28
    if-eqz v6, :cond_2

    .line 30
    const-string v6, "VectorRootGroup"

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    move-object/from16 v6, p4

    .line 35
    :goto_2
    and-int/lit8 v7, v3, 0x20

    .line 37
    if-eqz v7, :cond_3

    .line 39
    sget-object v7, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 41
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 47
    move-result-wide v7

    .line 48
    goto :goto_3

    .line 49
    :cond_3
    move-wide/from16 v7, p5

    .line 51
    :goto_3
    and-int/lit8 v9, v3, 0x40

    .line 53
    if-eqz v9, :cond_4

    .line 55
    sget-object v9, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 57
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->z()I

    .line 63
    move-result v9

    .line 64
    goto :goto_4

    .line 65
    :cond_4
    move/from16 v9, p7

    .line 67
    :goto_4
    and-int/lit16 v3, v3, 0x80

    .line 69
    if-eqz v3, :cond_5

    .line 71
    const/4 v3, 0x0

    .line 72
    goto :goto_5

    .line 73
    :cond_5
    move/from16 v3, p8

    .line 75
    :goto_5
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 78
    move-result v11

    .line 79
    if-eqz v11, :cond_6

    .line 81
    const-string v11, "androidx.compose.ui.graphics.vector.rememberVectorPainter (VectorPainter.kt:129)"

    .line 83
    const v12, 0x647a49f5

    .line 86
    const/4 v13, -0x1

    .line 87
    invoke-static {v12, v2, v13, v11}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 90
    :cond_6
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 93
    move-result-object v11

    .line 94
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 97
    move-result-object v11

    .line 98
    check-cast v11, Landroidx/compose/ui/unit/e;

    .line 100
    move/from16 v12, p0

    .line 102
    move/from16 v13, p1

    .line 104
    invoke-static {v11, v12, v13}, Landroidx/compose/ui/graphics/vector/v;->h(Landroidx/compose/ui/unit/e;FF)J

    .line 107
    move-result-wide v11

    .line 108
    invoke-static {v11, v12, v4, v5}, Landroidx/compose/ui/graphics/vector/v;->i(JFF)J

    .line 111
    move-result-wide v13

    .line 112
    const/high16 v15, 0x70000

    .line 114
    and-int/2addr v15, v2

    .line 115
    const/high16 v16, 0x30000

    .line 117
    xor-int v15, v15, v16

    .line 119
    const/high16 v10, 0x20000

    .line 121
    move/from16 p7, v3

    .line 123
    if-le v15, v10, :cond_7

    .line 125
    invoke-interface {v1, v7, v8}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 128
    move-result v15

    .line 129
    if-nez v15, :cond_8

    .line 131
    :cond_7
    and-int v15, v2, v16

    .line 133
    if-ne v15, v10, :cond_9

    .line 135
    :cond_8
    const/4 v10, 0x1

    .line 136
    goto :goto_6

    .line 137
    :cond_9
    const/4 v10, 0x0

    .line 138
    :goto_6
    const/high16 v15, 0x380000

    .line 140
    and-int/2addr v15, v2

    .line 141
    const/high16 v16, 0x180000

    .line 143
    xor-int v15, v15, v16

    .line 145
    const/high16 v3, 0x100000

    .line 147
    if-le v15, v3, :cond_a

    .line 149
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 152
    move-result v15

    .line 153
    if-nez v15, :cond_b

    .line 155
    :cond_a
    and-int v15, v2, v16

    .line 157
    if-ne v15, v3, :cond_c

    .line 159
    :cond_b
    const/4 v3, 0x1

    .line 160
    goto :goto_7

    .line 161
    :cond_c
    const/4 v3, 0x0

    .line 162
    :goto_7
    or-int/2addr v3, v10

    .line 163
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 166
    move-result-object v10

    .line 167
    if-nez v3, :cond_d

    .line 169
    sget-object v3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 171
    invoke-virtual {v3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 174
    move-result-object v3

    .line 175
    if-ne v10, v3, :cond_e

    .line 177
    :cond_d
    invoke-static {v7, v8, v9}, Landroidx/compose/ui/graphics/vector/v;->d(JI)Landroidx/compose/ui/graphics/i2;

    .line 180
    move-result-object v10

    .line 181
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 184
    :cond_e
    check-cast v10, Landroidx/compose/ui/graphics/i2;

    .line 186
    const v3, 0x2f100717

    .line 189
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 192
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 195
    move-result-object v3

    .line 196
    sget-object v7, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 198
    invoke-virtual {v7}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 201
    move-result-object v8

    .line 202
    if-ne v3, v8, :cond_f

    .line 204
    new-instance v3, Landroidx/compose/ui/graphics/vector/u;

    .line 206
    const/4 v8, 0x0

    .line 207
    const/4 v9, 0x1

    .line 208
    invoke-direct {v3, v8, v9, v8}, Landroidx/compose/ui/graphics/vector/u;-><init>(Landroidx/compose/ui/graphics/vector/c;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 211
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 214
    :cond_f
    check-cast v3, Landroidx/compose/ui/graphics/vector/u;

    .line 216
    move-object/from16 p0, v3

    .line 218
    move-object/from16 p5, v6

    .line 220
    move-object/from16 p6, v10

    .line 222
    move-wide/from16 p1, v11

    .line 224
    move-wide/from16 p3, v13

    .line 226
    invoke-static/range {p0 .. p7}, Landroidx/compose/ui/graphics/vector/v;->b(Landroidx/compose/ui/graphics/vector/u;JJLjava/lang/String;Landroidx/compose/ui/graphics/i2;Z)Landroidx/compose/ui/graphics/vector/u;

    .line 229
    move-object/from16 v6, p0

    .line 231
    move-wide/from16 v8, p3

    .line 233
    const/4 v3, 0x0

    .line 234
    invoke-static {v1, v3}, Landroidx/compose/runtime/a0;->y(Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/m0;

    .line 237
    move-result-object v10

    .line 238
    and-int/lit16 v3, v2, 0x380

    .line 240
    xor-int/lit16 v3, v3, 0x180

    .line 242
    const/16 v11, 0x100

    .line 244
    if-le v3, v11, :cond_10

    .line 246
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 249
    move-result v3

    .line 250
    if-nez v3, :cond_11

    .line 252
    :cond_10
    and-int/lit16 v3, v2, 0x180

    .line 254
    if-ne v3, v11, :cond_12

    .line 256
    :cond_11
    const/4 v3, 0x1

    .line 257
    goto :goto_8

    .line 258
    :cond_12
    const/4 v3, 0x0

    .line 259
    :goto_8
    and-int/lit16 v4, v2, 0x1c00

    .line 261
    xor-int/lit16 v4, v4, 0xc00

    .line 263
    const/16 v11, 0x800

    .line 265
    if-le v4, v11, :cond_13

    .line 267
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 270
    move-result v4

    .line 271
    if-nez v4, :cond_14

    .line 273
    :cond_13
    and-int/lit16 v4, v2, 0xc00

    .line 275
    if-ne v4, v11, :cond_15

    .line 277
    :cond_14
    const/4 v4, 0x1

    .line 278
    goto :goto_9

    .line 279
    :cond_15
    const/4 v4, 0x0

    .line 280
    :goto_9
    or-int/2addr v3, v4

    .line 281
    const/high16 v4, 0xe000000

    .line 283
    and-int/2addr v4, v2

    .line 284
    const/high16 v5, 0x6000000

    .line 286
    xor-int/2addr v4, v5

    .line 287
    const/high16 v11, 0x4000000

    .line 289
    if-le v4, v11, :cond_16

    .line 291
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 294
    move-result v4

    .line 295
    if-nez v4, :cond_17

    .line 297
    :cond_16
    and-int/2addr v2, v5

    .line 298
    if-ne v2, v11, :cond_18

    .line 300
    :cond_17
    const/4 v2, 0x1

    .line 301
    goto :goto_a

    .line 302
    :cond_18
    const/4 v2, 0x0

    .line 303
    :goto_a
    or-int/2addr v2, v3

    .line 304
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 307
    move-result-object v3

    .line 308
    if-nez v2, :cond_19

    .line 310
    invoke-virtual {v7}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 313
    move-result-object v2

    .line 314
    if-ne v3, v2, :cond_1c

    .line 316
    :cond_19
    invoke-virtual {v6}, Landroidx/compose/ui/graphics/vector/u;->p()Landroidx/compose/runtime/l0;

    .line 319
    move-result-object v2

    .line 320
    if-eqz v2, :cond_1b

    .line 322
    invoke-interface {v2}, Landroidx/compose/runtime/l0;->isDisposed()Z

    .line 325
    move-result v3

    .line 326
    if-eqz v3, :cond_1a

    .line 328
    goto :goto_b

    .line 329
    :cond_1a
    move-object v3, v2

    .line 330
    goto :goto_c

    .line 331
    :cond_1b
    :goto_b
    new-instance v2, Landroidx/compose/ui/graphics/vector/m;

    .line 333
    invoke-virtual {v6}, Landroidx/compose/ui/graphics/vector/u;->v()Landroidx/compose/ui/graphics/vector/n;

    .line 336
    move-result-object v3

    .line 337
    invoke-virtual {v3}, Landroidx/compose/ui/graphics/vector/n;->n()Landroidx/compose/ui/graphics/vector/c;

    .line 340
    move-result-object v3

    .line 341
    invoke-direct {v2, v3}, Landroidx/compose/runtime/a;-><init>(Ljava/lang/Object;)V

    .line 344
    new-instance v3, Landroidx/compose/runtime/p0;

    .line 346
    invoke-direct {v3, v10, v2}, Landroidx/compose/runtime/p0;-><init>(Landroidx/compose/runtime/m0;Landroidx/compose/runtime/h;)V

    .line 349
    :goto_c
    new-instance v2, Landroidx/compose/ui/graphics/vector/v$f;

    .line 351
    invoke-direct {v2, v0, v8, v9}, Landroidx/compose/ui/graphics/vector/v$f;-><init>(Lkotlin/jvm/functions/Function4;J)V

    .line 354
    new-instance v0, Landroidx/compose/runtime/internal/z;

    .line 356
    const v4, 0x684557be

    .line 359
    const/4 v9, 0x1

    .line 360
    invoke-direct {v0, v4, v9, v2}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 363
    invoke-interface {v3, v0}, Landroidx/compose/runtime/l0;->c(Lkotlin/jvm/functions/Function2;)V

    .line 366
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 369
    :cond_1c
    check-cast v3, Landroidx/compose/runtime/l0;

    .line 371
    invoke-virtual {v6, v3}, Landroidx/compose/ui/graphics/vector/u;->z(Landroidx/compose/runtime/l0;)V

    .line 374
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 377
    move-result v0

    .line 378
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 381
    move-result-object v2

    .line 382
    if-nez v0, :cond_1d

    .line 384
    invoke-virtual {v7}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 387
    move-result-object v0

    .line 388
    if-ne v2, v0, :cond_1e

    .line 390
    :cond_1d
    new-instance v2, Landroidx/compose/ui/graphics/vector/v$e;

    .line 392
    invoke-direct {v2, v3}, Landroidx/compose/ui/graphics/vector/v$e;-><init>(Landroidx/compose/runtime/l0;)V

    .line 395
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 398
    :cond_1e
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 400
    const/4 v3, 0x0

    .line 401
    invoke-static {v6, v2, v1, v3}, Landroidx/compose/runtime/y1;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 404
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->J()V

    .line 407
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 410
    move-result v0

    .line 411
    if-eqz v0, :cond_1f

    .line 413
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 416
    :cond_1f
    return-object v6
.end method
