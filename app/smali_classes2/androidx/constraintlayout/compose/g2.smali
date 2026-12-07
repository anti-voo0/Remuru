.class public final Landroidx/constraintlayout/compose/g2;
.super Landroidx/constraintlayout/compose/s1;
.source "MotionMeasurer.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation build Landroidx/constraintlayout/compose/s0;
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMotionMeasurer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionMeasurer.kt\nandroidx/constraintlayout/compose/MotionMeasurer\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,581:1\n33#2,6:582\n33#2,6:588\n33#2,6:594\n33#2,6:600\n33#2,4:606\n38#2:617\n128#3,7:610\n1#4:618\n169#5:619\n*S KotlinDebug\n*F\n+ 1 MotionMeasurer.kt\nandroidx/constraintlayout/compose/MotionMeasurer\n*L\n63#1:582,6\n69#1:588,6\n224#1:594,6\n289#1:600,6\n330#1:606,4\n330#1:617\n337#1:610,7\n48#1:619\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0015\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u000e\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J8\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J,\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0017\u0010\u0018Jb\u0010\"\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00082\u0006\u0010\u001c\u001a\u00020\u00082\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0016H\u0002\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\"\u0010#J;\u0010,\u001a\u00020\u000f2\n\u0010&\u001a\u00060$j\u0002`%2\u0006\u0010(\u001a\u00020\'2\u0006\u0010*\u001a\u00020)2\u0006\u0010 \u001a\u00020)2\u0006\u0010+\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008,\u0010-J;\u00105\u001a\u00020\u000f*\u00020.2\u0006\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u00020\u001f2\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u00020\u00162\u0006\u00104\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u00085\u00106JF\u0010<\u001a\u00020\u000f*\u00020.2\u0006\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u00020\u001f2\u0006\u00102\u001a\u0002012\u0006\u00107\u001a\u0002012\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:H\u0002\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008<\u0010=J.\u0010?\u001a\u00020\u000f*\u00020.2\u0006\u0010>\u001a\u0002012\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:H\u0002\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008?\u0010@J|\u0010F\u001a\u00020E2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00082\u0006\u0010\u001c\u001a\u00020\u00082\u0006\u0010\u001e\u001a\u00020\u001d2\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020B0A2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010D\u001a\u00020\u00122\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008F\u0010GJ\u0019\u0010H\u001a\u00020\u000f2\n\u0010&\u001a\u00060$j\u0002`%\u00a2\u0006\u0004\u0008H\u0010IJ\u000f\u0010J\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008J\u0010KJ/\u0010N\u001a\u00020\u000f*\u00020.2\u0008\u0008\u0002\u0010L\u001a\u00020\u00162\u0008\u0008\u0002\u0010M\u001a\u00020\u00162\u0008\u0008\u0002\u00104\u001a\u00020\u0016\u00a2\u0006\u0004\u0008N\u0010OJ+\u0010S\u001a\u00020:2\u0006\u0010Q\u001a\u00020P2\u0006\u0010R\u001a\u00020P2\u0006\u0010 \u001a\u00020\u001f\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008S\u0010TJ%\u0010U\u001a\u00020\u001f2\u0006\u0010Q\u001a\u00020P2\u0006\u0010R\u001a\u00020P2\u0006\u0010 \u001a\u00020\u001f\u00a2\u0006\u0004\u0008U\u0010VJ\r\u0010W\u001a\u00020\u000f\u00a2\u0006\u0004\u0008W\u0010KJ5\u0010Z\u001a\u00020\u000f2\u0006\u0010X\u001a\u00020\u00082\u0006\u0010Y\u001a\u00020\u00082\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f\u00a2\u0006\u0004\u0008Z\u0010[R\u0014\u0010^\u001a\u00020\u00168\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008\\\u0010]R\u0016\u0010`\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008_\u0010HR\u0017\u0010\u001e\u001a\u00020a8\u0006\u00a2\u0006\u000c\n\u0004\u0008b\u0010c\u001a\u0004\u0008d\u0010eR\u001e\u0010h\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0006\n\u0004\u0008f\u0010g\u0082\u0002\u000b\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008!\u00a8\u0006i"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/g2;",
        "Landroidx/constraintlayout/compose/s1;",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "<init>",
        "(Landroidx/compose/ui/unit/e;)V",
        "",
        "optimizationLevel",
        "Landroidx/constraintlayout/compose/a0;",
        "constraintSet",
        "",
        "Landroidx/compose/ui/layout/e1;",
        "measurables",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "",
        "K",
        "(ILandroidx/constraintlayout/compose/a0;Ljava/util/List;J)V",
        "Landroidx/constraintlayout/compose/o;",
        "source",
        "Landroidx/constraintlayout/compose/s2;",
        "invalidateOnConstraintsCallback",
        "",
        "L",
        "(JLandroidx/constraintlayout/compose/o;Landroidx/constraintlayout/compose/s2;)Z",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "constraintSetStart",
        "constraintSetEnd",
        "Landroidx/constraintlayout/compose/f3;",
        "transition",
        "",
        "progress",
        "remeasure",
        "N",
        "(JLandroidx/compose/ui/unit/x;Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/f3;Ljava/util/List;IFZ)V",
        "Ljava/lang/StringBuilder;",
        "Lkotlin/text/StringBuilder;",
        "json",
        "",
        "location",
        "",
        "types",
        "count",
        "E",
        "(Ljava/lang/StringBuilder;[F[I[II)V",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "parentWidth",
        "parentHeight",
        "Landroidx/constraintlayout/core/state/v;",
        "startFrame",
        "drawPath",
        "drawKeyPositions",
        "D",
        "(Landroidx/compose/ui/graphics/drawscope/f;FFLandroidx/constraintlayout/core/state/v;ZZ)V",
        "endFrame",
        "Landroidx/compose/ui/graphics/e4;",
        "pathEffect",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "C",
        "(Landroidx/compose/ui/graphics/drawscope/f;FFLandroidx/constraintlayout/core/state/v;Landroidx/constraintlayout/core/state/v;Landroidx/compose/ui/graphics/e4;J)V",
        "frame",
        "B",
        "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/constraintlayout/core/state/v;Landroidx/compose/ui/graphics/e4;J)V",
        "",
        "Landroidx/compose/ui/layout/t2;",
        "placeableMap",
        "compositionSource",
        "Landroidx/compose/ui/unit/v;",
        "M",
        "(JLandroidx/compose/ui/unit/x;Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/f3;Ljava/util/List;Ljava/util/Map;IFLandroidx/constraintlayout/compose/o;Landroidx/constraintlayout/compose/s2;)J",
        "F",
        "(Ljava/lang/StringBuilder;)V",
        "f",
        "()V",
        "drawBounds",
        "drawPaths",
        "z",
        "(Landroidx/compose/ui/graphics/drawscope/f;ZZZ)V",
        "",
        "id",
        "name",
        "G",
        "(Ljava/lang/String;Ljava/lang/String;F)J",
        "H",
        "(Ljava/lang/String;Ljava/lang/String;F)F",
        "y",
        "start",
        "end",
        "J",
        "(Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/a0;Landroidx/compose/ui/unit/x;Landroidx/constraintlayout/compose/f3;F)V",
        "l",
        "Z",
        "DEBUG",
        "m",
        "lastProgressInInterpolation",
        "Landroidx/constraintlayout/core/state/t;",
        "n",
        "Landroidx/constraintlayout/core/state/t;",
        "I",
        "()Landroidx/constraintlayout/core/state/t;",
        "o",
        "Landroidx/compose/ui/unit/c;",
        "oldConstraints",
        "constraintlayout-compose_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nMotionMeasurer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionMeasurer.kt\nandroidx/constraintlayout/compose/MotionMeasurer\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,581:1\n33#2,6:582\n33#2,6:588\n33#2,6:594\n33#2,6:600\n33#2,4:606\n38#2:617\n128#3,7:610\n1#4:618\n169#5:619\n*S KotlinDebug\n*F\n+ 1 MotionMeasurer.kt\nandroidx/constraintlayout/compose/MotionMeasurer\n*L\n63#1:582,6\n69#1:588,6\n224#1:594,6\n289#1:600,6\n330#1:606,4\n330#1:617\n337#1:610,7\n48#1:619\n*E\n"
    }
.end annotation


# static fields
.field public static final p:I = 0x8


# instance fields
.field private final l:Z

.field private m:F

.field private final n:Landroidx/constraintlayout/core/state/t;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private o:Landroidx/compose/ui/unit/c;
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

.method public constructor <init>(Landroidx/compose/ui/unit/e;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/compose/s1;-><init>(Landroidx/compose/ui/unit/e;)V

    .line 4
    new-instance v0, Landroidx/constraintlayout/core/state/t;

    .line 6
    new-instance v1, Landroidx/constraintlayout/compose/f2;

    .line 8
    invoke-direct {v1, p1}, Landroidx/constraintlayout/compose/f2;-><init>(Landroidx/compose/ui/unit/e;)V

    .line 11
    invoke-direct {v0, v1}, Landroidx/constraintlayout/core/state/t;-><init>(Landroidx/constraintlayout/core/state/d;)V

    .line 14
    iput-object v0, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 16
    return-void
.end method

.method public static synthetic A(Landroidx/constraintlayout/compose/g2;Landroidx/compose/ui/graphics/drawscope/f;ZZZILjava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x1

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p6, :cond_0

    .line 6
    move p2, v0

    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x2

    .line 9
    if-eqz p6, :cond_1

    .line 11
    move p3, v0

    .line 12
    :cond_1
    and-int/lit8 p5, p5, 0x4

    .line 14
    if-eqz p5, :cond_2

    .line 16
    move p4, v0

    .line 17
    :cond_2
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/constraintlayout/compose/g2;->z(Landroidx/compose/ui/graphics/drawscope/f;ZZZ)V

    .line 20
    return-void
.end method

.method private final B(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/constraintlayout/core/state/v;Landroidx/compose/ui/graphics/e4;J)V
    .locals 38

    .prologue
    .line 1
    move-object/from16 v0, p2

    .line 3
    const/4 v1, 0x7

    .line 4
    const/4 v2, 0x6

    .line 5
    const/4 v3, 0x5

    .line 6
    const/4 v4, 0x4

    .line 7
    const/4 v5, 0x3

    .line 8
    const/4 v6, 0x2

    .line 9
    const/4 v7, 0x1

    .line 10
    const/4 v8, 0x0

    .line 11
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/v;->q()Z

    .line 14
    move-result v9

    .line 15
    if-eqz v9, :cond_0

    .line 17
    new-instance v10, Landroidx/compose/ui/graphics/drawscope/n;

    .line 19
    const/4 v13, 0x0

    .line 20
    const/4 v14, 0x0

    .line 21
    const/high16 v11, 0x40400000    # 3.0f

    .line 23
    const/4 v12, 0x0

    .line 24
    const/16 v16, 0xe

    .line 26
    const/16 v17, 0x0

    .line 28
    move-object/from16 v15, p3

    .line 30
    invoke-direct/range {v10 .. v17}, Landroidx/compose/ui/graphics/drawscope/n;-><init>(FFIILandroidx/compose/ui/graphics/e4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 33
    iget v1, v0, Landroidx/constraintlayout/core/state/v;->b:I

    .line 35
    int-to-float v1, v1

    .line 36
    iget v2, v0, Landroidx/constraintlayout/core/state/v;->c:I

    .line 38
    int-to-float v2, v2

    .line 39
    invoke-static {v1, v2}, Lo0/h;->a(FF)J

    .line 42
    move-result-wide v13

    .line 43
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/v;->H()I

    .line 46
    move-result v1

    .line 47
    int-to-float v1, v1

    .line 48
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/v;->n()I

    .line 51
    move-result v0

    .line 52
    int-to-float v0, v0

    .line 53
    invoke-static {v1, v0}, Lo0/o;->a(FF)J

    .line 56
    move-result-wide v15

    .line 57
    const/16 v19, 0x0

    .line 59
    const/16 v20, 0x0

    .line 61
    const/16 v17, 0x0

    .line 63
    const/16 v21, 0x68

    .line 65
    const/16 v22, 0x0

    .line 67
    move-wide/from16 v11, p4

    .line 69
    move-object/from16 v18, v10

    .line 71
    move-object/from16 v10, p1

    .line 73
    invoke-static/range {v10 .. v22}, Landroidx/compose/ui/graphics/drawscope/f;->e5(Landroidx/compose/ui/graphics/drawscope/f;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 76
    return-void

    .line 77
    :cond_0
    new-instance v9, Landroid/graphics/Matrix;

    .line 79
    invoke-direct {v9}, Landroid/graphics/Matrix;-><init>()V

    .line 82
    iget v10, v0, Landroidx/constraintlayout/core/state/v;->j:F

    .line 84
    invoke-static {v10}, Ljava/lang/Float;->isNaN(F)Z

    .line 87
    move-result v10

    .line 88
    if-nez v10, :cond_1

    .line 90
    iget v10, v0, Landroidx/constraintlayout/core/state/v;->j:F

    .line 92
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/v;->e()F

    .line 95
    move-result v11

    .line 96
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/v;->f()F

    .line 99
    move-result v12

    .line 100
    invoke-virtual {v9, v10, v11, v12}, Landroid/graphics/Matrix;->preRotate(FFF)Z

    .line 103
    :cond_1
    iget v10, v0, Landroidx/constraintlayout/core/state/v;->n:F

    .line 105
    invoke-static {v10}, Ljava/lang/Float;->isNaN(F)Z

    .line 108
    move-result v10

    .line 109
    const/high16 v11, 0x3f800000    # 1.0f

    .line 111
    if-eqz v10, :cond_2

    .line 113
    move v10, v11

    .line 114
    goto :goto_0

    .line 115
    :cond_2
    iget v10, v0, Landroidx/constraintlayout/core/state/v;->n:F

    .line 117
    :goto_0
    iget v12, v0, Landroidx/constraintlayout/core/state/v;->o:F

    .line 119
    invoke-static {v12}, Ljava/lang/Float;->isNaN(F)Z

    .line 122
    move-result v12

    .line 123
    if-eqz v12, :cond_3

    .line 125
    goto :goto_1

    .line 126
    :cond_3
    iget v11, v0, Landroidx/constraintlayout/core/state/v;->o:F

    .line 128
    :goto_1
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/v;->e()F

    .line 131
    move-result v12

    .line 132
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/v;->f()F

    .line 135
    move-result v13

    .line 136
    invoke-virtual {v9, v10, v11, v12, v13}, Landroid/graphics/Matrix;->preScale(FFFF)Z

    .line 139
    iget v10, v0, Landroidx/constraintlayout/core/state/v;->b:I

    .line 141
    int-to-float v10, v10

    .line 142
    iget v11, v0, Landroidx/constraintlayout/core/state/v;->c:I

    .line 144
    int-to-float v11, v11

    .line 145
    iget v12, v0, Landroidx/constraintlayout/core/state/v;->d:I

    .line 147
    int-to-float v12, v12

    .line 148
    iget v0, v0, Landroidx/constraintlayout/core/state/v;->e:I

    .line 150
    int-to-float v0, v0

    .line 151
    const/16 v13, 0x8

    .line 153
    new-array v13, v13, [F

    .line 155
    aput v10, v13, v8

    .line 157
    aput v11, v13, v7

    .line 159
    aput v12, v13, v6

    .line 161
    aput v11, v13, v5

    .line 163
    aput v12, v13, v4

    .line 165
    aput v0, v13, v3

    .line 167
    aput v10, v13, v2

    .line 169
    aput v0, v13, v1

    .line 171
    invoke-virtual {v9, v13}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 174
    aget v0, v13, v8

    .line 176
    aget v9, v13, v7

    .line 178
    invoke-static {v0, v9}, Lo0/h;->a(FF)J

    .line 181
    move-result-wide v26

    .line 182
    aget v0, v13, v6

    .line 184
    aget v9, v13, v5

    .line 186
    invoke-static {v0, v9}, Lo0/h;->a(FF)J

    .line 189
    move-result-wide v28

    .line 190
    const/16 v34, 0x0

    .line 192
    const/16 v35, 0x0

    .line 194
    const/high16 v30, 0x40400000    # 3.0f

    .line 196
    const/16 v31, 0x0

    .line 198
    const/16 v33, 0x0

    .line 200
    const/16 v36, 0x1d0

    .line 202
    const/16 v37, 0x0

    .line 204
    move-object/from16 v23, p1

    .line 206
    move-object/from16 v32, p3

    .line 208
    move-wide/from16 v24, p4

    .line 210
    invoke-static/range {v23 .. v37}, Landroidx/compose/ui/graphics/drawscope/f;->Y2(Landroidx/compose/ui/graphics/drawscope/f;JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 213
    aget v0, v13, v6

    .line 215
    aget v5, v13, v5

    .line 217
    invoke-static {v0, v5}, Lo0/h;->a(FF)J

    .line 220
    move-result-wide v26

    .line 221
    aget v0, v13, v4

    .line 223
    aget v5, v13, v3

    .line 225
    invoke-static {v0, v5}, Lo0/h;->a(FF)J

    .line 228
    move-result-wide v28

    .line 229
    invoke-static/range {v23 .. v37}, Landroidx/compose/ui/graphics/drawscope/f;->Y2(Landroidx/compose/ui/graphics/drawscope/f;JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 232
    aget v0, v13, v4

    .line 234
    aget v3, v13, v3

    .line 236
    invoke-static {v0, v3}, Lo0/h;->a(FF)J

    .line 239
    move-result-wide v26

    .line 240
    aget v0, v13, v2

    .line 242
    aget v3, v13, v1

    .line 244
    invoke-static {v0, v3}, Lo0/h;->a(FF)J

    .line 247
    move-result-wide v28

    .line 248
    invoke-static/range {v23 .. v37}, Landroidx/compose/ui/graphics/drawscope/f;->Y2(Landroidx/compose/ui/graphics/drawscope/f;JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 251
    aget v0, v13, v2

    .line 253
    aget v1, v13, v1

    .line 255
    invoke-static {v0, v1}, Lo0/h;->a(FF)J

    .line 258
    move-result-wide v26

    .line 259
    aget v0, v13, v8

    .line 261
    aget v1, v13, v7

    .line 263
    invoke-static {v0, v1}, Lo0/h;->a(FF)J

    .line 266
    move-result-wide v28

    .line 267
    invoke-static/range {v23 .. v37}, Landroidx/compose/ui/graphics/drawscope/f;->Y2(Landroidx/compose/ui/graphics/drawscope/f;JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 270
    return-void
.end method

.method private final C(Landroidx/compose/ui/graphics/drawscope/f;FFLandroidx/constraintlayout/core/state/v;Landroidx/constraintlayout/core/state/v;Landroidx/compose/ui/graphics/e4;J)V
    .locals 24

    .prologue
    .line 1
    move/from16 v6, p2

    .line 3
    move/from16 v7, p3

    .line 5
    move-object/from16 v0, p0

    .line 7
    move-object/from16 v1, p1

    .line 9
    move-object/from16 v2, p4

    .line 11
    move-object/from16 v3, p6

    .line 13
    move-wide/from16 v4, p7

    .line 15
    invoke-direct/range {v0 .. v5}, Landroidx/constraintlayout/compose/g2;->B(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/constraintlayout/core/state/v;Landroidx/compose/ui/graphics/e4;J)V

    .line 18
    move-object v8, v2

    .line 19
    move-object/from16 v2, p5

    .line 21
    invoke-direct/range {v0 .. v5}, Landroidx/constraintlayout/compose/g2;->B(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/constraintlayout/core/state/v;Landroidx/compose/ui/graphics/e4;J)V

    .line 24
    iget-object v1, v0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 26
    invoke-virtual {v1, v8}, Landroidx/constraintlayout/core/state/t;->O(Landroidx/constraintlayout/core/state/v;)I

    .line 29
    move-result v1

    .line 30
    new-instance v9, Landroidx/constraintlayout/compose/h2;

    .line 32
    const/high16 v2, 0x41b80000    # 23.0f

    .line 34
    invoke-direct {v9, v2}, Landroidx/constraintlayout/compose/h2;-><init>(F)V

    .line 37
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 40
    move-result-object v2

    .line 41
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 44
    move-result-object v2

    .line 45
    invoke-static {v2}, Landroidx/compose/ui/graphics/h0;->e(Landroidx/compose/ui/graphics/z1;)Landroid/graphics/Canvas;

    .line 48
    move-result-object v10

    .line 49
    iget-object v2, v0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 51
    iget-object v3, v8, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 53
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 55
    invoke-virtual {v2, v3}, Landroidx/constraintlayout/core/state/t;->N(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/c;

    .line 58
    move-result-object v11

    .line 59
    float-to-int v14, v6

    .line 60
    float-to-int v15, v7

    .line 61
    const/16 v12, 0x3e8

    .line 63
    const/4 v13, 0x1

    .line 64
    invoke-virtual/range {v9 .. v15}, Landroidx/constraintlayout/compose/h2;->b(Landroid/graphics/Canvas;Landroidx/constraintlayout/core/motion/c;IIII)V

    .line 67
    if-eqz v1, :cond_0

    .line 69
    new-array v2, v1, [F

    .line 71
    new-array v3, v1, [F

    .line 73
    new-array v4, v1, [F

    .line 75
    iget-object v5, v0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 77
    invoke-virtual {v5, v8, v2, v3, v4}, Landroidx/constraintlayout/core/state/t;->A(Landroidx/constraintlayout/core/state/v;[F[F[F)V

    .line 80
    const/4 v5, 0x1

    .line 81
    sub-int/2addr v1, v5

    .line 82
    if-ltz v1, :cond_0

    .line 84
    const/4 v9, 0x0

    .line 85
    :goto_0
    aget v10, v4, v9

    .line 87
    const/high16 v11, 0x42c80000    # 100.0f

    .line 89
    div-float/2addr v10, v11

    .line 90
    int-to-float v11, v5

    .line 91
    sub-float/2addr v11, v10

    .line 92
    invoke-virtual {v8}, Landroidx/constraintlayout/core/state/v;->H()I

    .line 95
    move-result v12

    .line 96
    int-to-float v12, v12

    .line 97
    mul-float/2addr v12, v11

    .line 98
    invoke-virtual/range {p5 .. p5}, Landroidx/constraintlayout/core/state/v;->H()I

    .line 101
    move-result v13

    .line 102
    int-to-float v13, v13

    .line 103
    mul-float/2addr v13, v10

    .line 104
    add-float/2addr v13, v12

    .line 105
    invoke-virtual {v8}, Landroidx/constraintlayout/core/state/v;->n()I

    .line 108
    move-result v12

    .line 109
    int-to-float v12, v12

    .line 110
    mul-float/2addr v11, v12

    .line 111
    invoke-virtual/range {p5 .. p5}, Landroidx/constraintlayout/core/state/v;->n()I

    .line 114
    move-result v12

    .line 115
    int-to-float v12, v12

    .line 116
    mul-float/2addr v10, v12

    .line 117
    add-float/2addr v10, v11

    .line 118
    aget v11, v2, v9

    .line 120
    mul-float/2addr v11, v6

    .line 121
    const/high16 v12, 0x40000000    # 2.0f

    .line 123
    div-float/2addr v13, v12

    .line 124
    add-float/2addr v13, v11

    .line 125
    aget v11, v3, v9

    .line 127
    mul-float/2addr v11, v7

    .line 128
    div-float/2addr v10, v12

    .line 129
    add-float/2addr v10, v11

    .line 130
    invoke-static {}, Landroidx/compose/ui/graphics/c1;->a()Landroidx/compose/ui/graphics/d4;

    .line 133
    move-result-object v11

    .line 134
    const/high16 v12, 0x41a00000    # 20.0f

    .line 136
    sub-float v14, v13, v12

    .line 138
    move-object v15, v11

    .line 139
    check-cast v15, Landroidx/compose/ui/graphics/v0;

    .line 141
    invoke-virtual {v15, v14, v10}, Landroidx/compose/ui/graphics/v0;->E(FF)V

    .line 144
    add-float v14, v10, v12

    .line 146
    invoke-virtual {v15, v13, v14}, Landroidx/compose/ui/graphics/v0;->I(FF)V

    .line 149
    add-float v14, v13, v12

    .line 151
    invoke-virtual {v15, v14, v10}, Landroidx/compose/ui/graphics/v0;->I(FF)V

    .line 154
    sub-float/2addr v10, v12

    .line 155
    invoke-virtual {v15, v13, v10}, Landroidx/compose/ui/graphics/v0;->I(FF)V

    .line 158
    invoke-virtual {v15}, Landroidx/compose/ui/graphics/v0;->close()V

    .line 161
    new-instance v14, Landroidx/compose/ui/graphics/drawscope/n;

    .line 163
    const/16 v22, 0x1e

    .line 165
    const/16 v23, 0x0

    .line 167
    const/high16 v17, 0x40400000    # 3.0f

    .line 169
    const/16 v18, 0x0

    .line 171
    const/16 v19, 0x0

    .line 173
    const/16 v20, 0x0

    .line 175
    const/16 v21, 0x0

    .line 177
    move-object/from16 v16, v14

    .line 179
    invoke-direct/range {v16 .. v23}, Landroidx/compose/ui/graphics/drawscope/n;-><init>(FFIILandroidx/compose/ui/graphics/e4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 182
    const/16 v17, 0x30

    .line 184
    const/16 v18, 0x0

    .line 186
    const/high16 v13, 0x3f800000    # 1.0f

    .line 188
    const/4 v15, 0x0

    .line 189
    const/16 v16, 0x0

    .line 191
    move v5, v9

    .line 192
    move-object v10, v11

    .line 193
    move-object/from16 v9, p1

    .line 195
    move-wide/from16 v11, p7

    .line 197
    invoke-static/range {v9 .. v18}, Landroidx/compose/ui/graphics/drawscope/f;->m2(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 200
    if-eq v5, v1, :cond_0

    .line 202
    add-int/lit8 v9, v5, 0x1

    .line 204
    const/4 v5, 0x1

    .line 205
    goto :goto_0

    .line 206
    :cond_0
    return-void
.end method

.method private final D(Landroidx/compose/ui/graphics/drawscope/f;FFLandroidx/constraintlayout/core/state/v;ZZ)V
    .locals 8

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/compose/h2;

    .line 3
    const/high16 v1, 0x41b80000    # 23.0f

    .line 5
    invoke-direct {v0, v1}, Landroidx/constraintlayout/compose/h2;-><init>(F)V

    .line 8
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 11
    move-result-object p1

    .line 12
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 15
    move-result-object p1

    .line 16
    invoke-static {p1}, Landroidx/compose/ui/graphics/h0;->e(Landroidx/compose/ui/graphics/z1;)Landroid/graphics/Canvas;

    .line 19
    move-result-object v1

    .line 20
    iget-object p1, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 22
    iget-object p4, p4, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 24
    iget-object p4, p4, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 26
    invoke-virtual {p1, p4}, Landroidx/constraintlayout/core/state/t;->N(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/c;

    .line 29
    move-result-object v2

    .line 30
    float-to-int v4, p2

    .line 31
    float-to-int v5, p3

    .line 32
    const/16 v3, 0x3e8

    .line 34
    move v6, p5

    .line 35
    move v7, p6

    .line 36
    invoke-virtual/range {v0 .. v7}, Landroidx/constraintlayout/compose/h2;->a(Landroid/graphics/Canvas;Landroidx/constraintlayout/core/motion/c;IIIZZ)V

    .line 39
    return-void
.end method

.method private final E(Ljava/lang/StringBuilder;[F[I[II)V
    .locals 6

    .prologue
    .line 1
    if-nez p5, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    const-string v0, "keyTypes : ["

    .line 6
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    const/4 v0, 0x0

    .line 10
    move v1, v0

    .line 11
    :goto_0
    const/16 v2, 0x2c

    .line 13
    const-string v3, " "

    .line 15
    if-ge v1, p5, :cond_1

    .line 17
    aget v4, p3, v1

    .line 19
    new-instance v5, Ljava/lang/StringBuilder;

    .line 21
    invoke-direct {v5, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 30
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    add-int/lit8 v1, v1, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const-string p3, "],\n"

    .line 42
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    const-string p3, "keyPos : ["

    .line 47
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    mul-int/lit8 p3, p5, 0x2

    .line 52
    move v1, v0

    .line 53
    :goto_1
    if-ge v1, p3, :cond_2

    .line 55
    aget v4, p2, v1

    .line 57
    new-instance v5, Ljava/lang/StringBuilder;

    .line 59
    invoke-direct {v5, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 65
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 68
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    move-result-object v4

    .line 72
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    add-int/lit8 v1, v1, 0x1

    .line 77
    goto :goto_1

    .line 78
    :cond_2
    const-string p2, "],\n "

    .line 80
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    const-string p3, "keyFrames : ["

    .line 85
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    :goto_2
    if-ge v0, p5, :cond_3

    .line 90
    aget p3, p4, v0

    .line 92
    new-instance v1, Ljava/lang/StringBuilder;

    .line 94
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 97
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 100
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 103
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    move-result-object p3

    .line 107
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    add-int/lit8 v0, v0, 0x1

    .line 112
    goto :goto_2

    .line 113
    :cond_3
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    return-void
.end method

.method private final K(ILandroidx/constraintlayout/compose/a0;Ljava/util/List;J)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/constraintlayout/compose/a0;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/e1;",
            ">;J)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->o()Landroidx/constraintlayout/compose/x2;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/k;->D()V

    .line 8
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->o()Landroidx/constraintlayout/compose/x2;

    .line 11
    move-result-object v0

    .line 12
    invoke-interface {p2, v0, p3}, Landroidx/constraintlayout/compose/a0;->a(Landroidx/constraintlayout/compose/x2;Ljava/util/List;)V

    .line 15
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->o()Landroidx/constraintlayout/compose/x2;

    .line 18
    move-result-object p2

    .line 19
    invoke-static {p2, p3}, Landroidx/constraintlayout/compose/u;->w(Landroidx/constraintlayout/compose/x2;Ljava/util/List;)V

    .line 22
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->o()Landroidx/constraintlayout/compose/x2;

    .line 25
    move-result-object p2

    .line 26
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 29
    move-result-object p3

    .line 30
    invoke-virtual {p2, p3}, Landroidx/constraintlayout/core/state/k;->a(Landroidx/constraintlayout/core/widgets/f;)V

    .line 33
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p2}, Landroidx/constraintlayout/core/widgets/o;->m2()Ljava/util/ArrayList;

    .line 40
    move-result-object p2

    .line 41
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 44
    move-result p3

    .line 45
    const/4 v0, 0x0

    .line 46
    move v1, v0

    .line 47
    :goto_0
    if-ge v1, p3, :cond_0

    .line 49
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Landroidx/constraintlayout/core/widgets/e;

    .line 55
    const/4 v3, 0x1

    .line 56
    invoke-virtual {v2, v3}, Landroidx/constraintlayout/core/widgets/e;->g1(Z)V

    .line 59
    add-int/lit8 v1, v1, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_0
    invoke-virtual {p0, p4, p5}, Landroidx/constraintlayout/compose/s1;->e(J)V

    .line 65
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 68
    move-result-object p2

    .line 69
    invoke-virtual {p2}, Landroidx/constraintlayout/core/widgets/f;->b3()V

    .line 72
    iget-boolean p2, p0, Landroidx/constraintlayout/compose/g2;->l:Z

    .line 74
    if-eqz p2, :cond_4

    .line 76
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 79
    move-result-object p2

    .line 80
    const-string p3, "ConstraintLayout"

    .line 82
    invoke-virtual {p2, p3}, Landroidx/constraintlayout/core/widgets/e;->k1(Ljava/lang/String;)V

    .line 85
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 88
    move-result-object p2

    .line 89
    invoke-virtual {p2}, Landroidx/constraintlayout/core/widgets/o;->m2()Ljava/util/ArrayList;

    .line 92
    move-result-object p2

    .line 93
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 96
    move-result p3

    .line 97
    :goto_1
    if-ge v0, p3, :cond_4

    .line 99
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 102
    move-result-object p4

    .line 103
    check-cast p4, Landroidx/constraintlayout/core/widgets/e;

    .line 105
    invoke-virtual {p4}, Landroidx/constraintlayout/core/widgets/e;->w()Ljava/lang/Object;

    .line 108
    move-result-object p5

    .line 109
    instance-of v1, p5, Landroidx/compose/ui/layout/e1;

    .line 111
    if-eqz v1, :cond_1

    .line 113
    check-cast p5, Landroidx/compose/ui/layout/e1;

    .line 115
    goto :goto_2

    .line 116
    :cond_1
    const/4 p5, 0x0

    .line 117
    :goto_2
    if-eqz p5, :cond_2

    .line 119
    invoke-static {p5}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 122
    move-result-object p5

    .line 123
    if-eqz p5, :cond_2

    .line 125
    invoke-virtual {p5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 128
    move-result-object p5

    .line 129
    if-nez p5, :cond_3

    .line 131
    :cond_2
    const-string p5, "NOTAG"

    .line 133
    :cond_3
    invoke-virtual {p4, p5}, Landroidx/constraintlayout/core/widgets/e;->k1(Ljava/lang/String;)V

    .line 136
    add-int/lit8 v0, v0, 0x1

    .line 138
    goto :goto_1

    .line 139
    :cond_4
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 142
    move-result-object p2

    .line 143
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/core/widgets/f;->W2(I)V

    .line 146
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 149
    move-result-object v0

    .line 150
    const/4 v6, 0x0

    .line 151
    const/4 v7, 0x0

    .line 152
    const/4 v1, 0x0

    .line 153
    const/4 v2, 0x0

    .line 154
    const/4 v3, 0x0

    .line 155
    const/4 v4, 0x0

    .line 156
    const/4 v5, 0x0

    .line 157
    const/4 v8, 0x0

    .line 158
    const/4 v9, 0x0

    .line 159
    invoke-virtual/range {v0 .. v9}, Landroidx/constraintlayout/core/widgets/f;->R2(IIIIIIIII)J

    .line 162
    return-void
.end method

.method private final L(JLandroidx/constraintlayout/compose/o;Landroidx/constraintlayout/compose/s2;)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/t;->Y()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-nez v0, :cond_6

    .line 10
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->i()Ljava/util/Map;

    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/compose/g2;->o:Landroidx/compose/ui/unit/c;

    .line 23
    if-eqz v0, :cond_1

    .line 25
    if-eqz p4, :cond_1

    .line 27
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 30
    invoke-virtual {v0}, Landroidx/compose/ui/unit/c;->x()J

    .line 33
    move-result-wide v2

    .line 34
    invoke-interface {p4, v2, v3, p1, p2}, Landroidx/constraintlayout/compose/s2;->a(JJ)Z

    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_4

    .line 40
    return v1

    .line 41
    :cond_1
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->l(J)Z

    .line 44
    move-result p4

    .line 45
    if-eqz p4, :cond_2

    .line 47
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->o()Landroidx/constraintlayout/compose/x2;

    .line 50
    move-result-object p4

    .line 51
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 54
    move-result v0

    .line 55
    invoke-virtual {p4, v0}, Landroidx/constraintlayout/core/state/k;->E(I)Z

    .line 58
    move-result p4

    .line 59
    if-eqz p4, :cond_3

    .line 61
    :cond_2
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->n(J)Z

    .line 64
    move-result p4

    .line 65
    if-eqz p4, :cond_4

    .line 67
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->o()Landroidx/constraintlayout/compose/x2;

    .line 70
    move-result-object p4

    .line 71
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 74
    move-result p1

    .line 75
    invoke-virtual {p4, p1}, Landroidx/constraintlayout/core/state/k;->F(I)Z

    .line 78
    move-result p1

    .line 79
    if-nez p1, :cond_4

    .line 81
    :cond_3
    return v1

    .line 82
    :cond_4
    sget-object p1, Landroidx/constraintlayout/compose/o;->Content:Landroidx/constraintlayout/compose/o;

    .line 84
    if-ne p3, p1, :cond_5

    .line 86
    return v1

    .line 87
    :cond_5
    const/4 p1, 0x0

    .line 88
    return p1

    .line 89
    :cond_6
    :goto_0
    return v1
.end method

.method private final N(JLandroidx/compose/ui/unit/x;Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/f3;Ljava/util/List;IFZ)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/compose/ui/unit/x;",
            "Landroidx/constraintlayout/compose/a0;",
            "Landroidx/constraintlayout/compose/a0;",
            "Landroidx/constraintlayout/compose/f3;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/e1;",
            ">;IFZ)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v6, p6

    .line 3
    move/from16 v7, p9

    .line 5
    iput v7, p0, Landroidx/constraintlayout/compose/g2;->m:F

    .line 7
    const/4 v8, 0x0

    .line 8
    if-eqz p10, :cond_3

    .line 10
    iget-object v1, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 12
    invoke-virtual {v1}, Landroidx/constraintlayout/core/state/t;->w()V

    .line 15
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->t()V

    .line 18
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->o()Landroidx/constraintlayout/compose/x2;

    .line 21
    move-result-object v1

    .line 22
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->n(J)Z

    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 28
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 31
    move-result v2

    .line 32
    invoke-static {v2}, Landroidx/constraintlayout/core/state/e;->k(I)Landroidx/constraintlayout/core/state/e;

    .line 35
    move-result-object v2

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-static {}, Landroidx/constraintlayout/core/state/e;->s()Landroidx/constraintlayout/core/state/e;

    .line 40
    move-result-object v2

    .line 41
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 44
    move-result v3

    .line 45
    invoke-virtual {v2, v3}, Landroidx/constraintlayout/core/state/e;->z(I)Landroidx/constraintlayout/core/state/e;

    .line 48
    :goto_0
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/state/k;->L(Landroidx/constraintlayout/core/state/e;)Landroidx/constraintlayout/core/state/k;

    .line 51
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->o()Landroidx/constraintlayout/compose/x2;

    .line 54
    move-result-object v1

    .line 55
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->l(J)Z

    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_1

    .line 61
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 64
    move-result v2

    .line 65
    invoke-static {v2}, Landroidx/constraintlayout/core/state/e;->k(I)Landroidx/constraintlayout/core/state/e;

    .line 68
    move-result-object v2

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    invoke-static {}, Landroidx/constraintlayout/core/state/e;->s()Landroidx/constraintlayout/core/state/e;

    .line 73
    move-result-object v2

    .line 74
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 77
    move-result v3

    .line 78
    invoke-virtual {v2, v3}, Landroidx/constraintlayout/core/state/e;->z(I)Landroidx/constraintlayout/core/state/e;

    .line 81
    :goto_1
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/state/k;->H(Landroidx/constraintlayout/core/state/e;)Landroidx/constraintlayout/core/state/k;

    .line 84
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->o()Landroidx/constraintlayout/compose/x2;

    .line 87
    move-result-object v1

    .line 88
    invoke-virtual {v1, p1, p2}, Landroidx/constraintlayout/compose/x2;->Y(J)V

    .line 91
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->o()Landroidx/constraintlayout/compose/x2;

    .line 94
    move-result-object v1

    .line 95
    sget-object v2, Landroidx/compose/ui/unit/x;->Rtl:Landroidx/compose/ui/unit/x;

    .line 97
    const/4 v9, 0x1

    .line 98
    if-ne p3, v2, :cond_2

    .line 100
    move v2, v9

    .line 101
    goto :goto_2

    .line 102
    :cond_2
    move v2, v8

    .line 103
    :goto_2
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/state/k;->J(Z)V

    .line 106
    move-object v0, p0

    .line 107
    move-wide v4, p1

    .line 108
    move-object v2, p4

    .line 109
    move-object/from16 v3, p7

    .line 111
    move/from16 v1, p8

    .line 113
    invoke-direct/range {v0 .. v5}, Landroidx/constraintlayout/compose/g2;->K(ILandroidx/constraintlayout/compose/a0;Ljava/util/List;J)V

    .line 116
    iget-object v1, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 118
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 121
    move-result-object v2

    .line 122
    invoke-virtual {v1, v2, v8}, Landroidx/constraintlayout/core/state/t;->e0(Landroidx/constraintlayout/core/widgets/f;I)V

    .line 125
    move-object v2, p5

    .line 126
    move/from16 v1, p8

    .line 128
    invoke-direct/range {v0 .. v5}, Landroidx/constraintlayout/compose/g2;->K(ILandroidx/constraintlayout/compose/a0;Ljava/util/List;J)V

    .line 131
    iget-object v1, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 133
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 136
    move-result-object v2

    .line 137
    invoke-virtual {v1, v2, v9}, Landroidx/constraintlayout/core/state/t;->e0(Landroidx/constraintlayout/core/widgets/f;I)V

    .line 140
    if-eqz v6, :cond_4

    .line 142
    iget-object v1, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 144
    invoke-virtual {v6, v1}, Landroidx/constraintlayout/compose/f3;->e(Landroidx/constraintlayout/core/state/t;)V

    .line 147
    goto :goto_3

    .line 148
    :cond_3
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->o()Landroidx/constraintlayout/compose/x2;

    .line 151
    move-result-object v1

    .line 152
    move-object/from16 v3, p7

    .line 154
    invoke-static {v1, v3}, Landroidx/constraintlayout/compose/u;->w(Landroidx/constraintlayout/compose/x2;Ljava/util/List;)V

    .line 157
    :cond_4
    :goto_3
    iget-object v1, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 159
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 162
    move-result-object v2

    .line 163
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 166
    move-result v2

    .line 167
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 170
    move-result-object v3

    .line 171
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 174
    move-result v3

    .line 175
    invoke-virtual {v1, v2, v3, v7}, Landroidx/constraintlayout/core/state/t;->X(IIF)V

    .line 178
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 181
    move-result-object v1

    .line 182
    iget-object v2, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 184
    invoke-virtual {v2}, Landroidx/constraintlayout/core/state/t;->J()I

    .line 187
    move-result v2

    .line 188
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/widgets/e;->d2(I)V

    .line 191
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 194
    move-result-object v1

    .line 195
    iget-object v2, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 197
    invoke-virtual {v2}, Landroidx/constraintlayout/core/state/t;->I()I

    .line 200
    move-result v2

    .line 201
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/widgets/e;->z1(I)V

    .line 204
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 207
    move-result-object v1

    .line 208
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/o;->m2()Ljava/util/ArrayList;

    .line 211
    move-result-object v1

    .line 212
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 215
    move-result v2

    .line 216
    :goto_4
    const/4 v3, 0x0

    .line 217
    if-ge v8, v2, :cond_8

    .line 219
    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 222
    move-result-object v4

    .line 223
    check-cast v4, Landroidx/constraintlayout/core/widgets/e;

    .line 225
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/e;->w()Ljava/lang/Object;

    .line 228
    move-result-object v5

    .line 229
    instance-of v6, v5, Landroidx/compose/ui/layout/e1;

    .line 231
    if-eqz v6, :cond_5

    .line 233
    move-object v3, v5

    .line 234
    check-cast v3, Landroidx/compose/ui/layout/e1;

    .line 236
    :cond_5
    if-nez v3, :cond_6

    .line 238
    goto :goto_5

    .line 239
    :cond_6
    iget-object v5, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 241
    invoke-virtual {v5, v4}, Landroidx/constraintlayout/core/state/t;->G(Landroidx/constraintlayout/core/widgets/e;)Landroidx/constraintlayout/core/state/v;

    .line 244
    move-result-object v4

    .line 245
    if-nez v4, :cond_7

    .line 247
    goto :goto_5

    .line 248
    :cond_7
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->m()Ljava/util/Map;

    .line 251
    move-result-object v5

    .line 252
    sget-object v6, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 254
    invoke-virtual {v4}, Landroidx/constraintlayout/core/state/v;->H()I

    .line 257
    move-result v7

    .line 258
    invoke-virtual {v4}, Landroidx/constraintlayout/core/state/v;->n()I

    .line 261
    move-result v9

    .line 262
    invoke-virtual {v6, v7, v9}, Landroidx/compose/ui/unit/c$a;->c(II)J

    .line 265
    move-result-wide v6

    .line 266
    invoke-interface {v3, v6, v7}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 269
    move-result-object v6

    .line 270
    invoke-interface {v5, v3, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 273
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->i()Ljava/util/Map;

    .line 276
    move-result-object v5

    .line 277
    invoke-static {v3}, Landroidx/constraintlayout/compose/t1;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/String;

    .line 280
    move-result-object v3

    .line 281
    invoke-interface {v5, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 284
    :goto_5
    add-int/lit8 v8, v8, 0x1

    .line 286
    goto :goto_4

    .line 287
    :cond_8
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->l()Landroidx/constraintlayout/compose/o1;

    .line 290
    move-result-object v1

    .line 291
    if-eqz v1, :cond_9

    .line 293
    invoke-interface {v1}, Landroidx/constraintlayout/compose/o1;->t()Landroidx/constraintlayout/compose/n1;

    .line 296
    move-result-object v3

    .line 297
    :cond_9
    sget-object v1, Landroidx/constraintlayout/compose/n1;->BOUNDS:Landroidx/constraintlayout/compose/n1;

    .line 299
    if-ne v3, v1, :cond_a

    .line 301
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/g2;->f()V

    .line 304
    :cond_a
    return-void
.end method

.method private static final O(Landroidx/compose/ui/unit/e;F)F
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static x(Landroidx/compose/ui/unit/e;F)F
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public final F(Ljava/lang/StringBuilder;)V
    .locals 3
    .param p1    # Ljava/lang/StringBuilder;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "  root: {"

    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    const-string v0, "interpolated: { left:  0,"

    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    const-string v0, "  top:  0,"

    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    const-string v1, "  right:   "

    .line 20
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 30
    move-result v1

    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    const-string v1, " ,"

    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    new-instance v0, Ljava/lang/StringBuilder;

    .line 48
    const-string v2, "  bottom:  "

    .line 50
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 53
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 60
    move-result v2

    .line 61
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    const-string v0, " } }"

    .line 76
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    return-void
.end method

.method public final G(Ljava/lang/String;Ljava/lang/String;F)J
    .locals 3
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/state/t;->x(Ljava/lang/String;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 17
    move-result-wide p1

    .line 18
    return-wide p1

    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 21
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 28
    move-result v1

    .line 29
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 36
    move-result v2

    .line 37
    invoke-virtual {v0, v1, v2, p3}, Landroidx/constraintlayout/core/state/t;->X(IIF)V

    .line 40
    iget-object p3, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 42
    invoke-virtual {p3, p1}, Landroidx/constraintlayout/core/state/t;->H(Ljava/lang/String;)Landroidx/constraintlayout/core/state/v;

    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/state/v;->g(Ljava/lang/String;)Z

    .line 49
    move-result p3

    .line 50
    if-nez p3, :cond_1

    .line 52
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 54
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 60
    move-result-wide p1

    .line 61
    return-wide p1

    .line 62
    :cond_1
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/state/v;->j(Ljava/lang/String;)I

    .line 65
    move-result p1

    .line 66
    invoke-static {p1}, Landroidx/compose/ui/graphics/j2;->b(I)J

    .line 69
    move-result-wide p1

    .line 70
    return-wide p1
.end method

.method public final H(Ljava/lang/String;Ljava/lang/String;F)F
    .locals 3
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/state/t;->x(Ljava/lang/String;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 11
    return p1

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 14
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 21
    move-result v1

    .line 22
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 29
    move-result v2

    .line 30
    invoke-virtual {v0, v1, v2, p3}, Landroidx/constraintlayout/core/state/t;->X(IIF)V

    .line 33
    iget-object p3, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 35
    invoke-virtual {p3, p1}, Landroidx/constraintlayout/core/state/t;->H(Ljava/lang/String;)Landroidx/constraintlayout/core/state/v;

    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/state/v;->k(Ljava/lang/String;)F

    .line 42
    move-result p1

    .line 43
    return p1
.end method

.method public final I()Landroidx/constraintlayout/core/state/t;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 3
    return-object v0
.end method

.method public final J(Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/a0;Landroidx/compose/ui/unit/x;Landroidx/constraintlayout/compose/f3;F)V
    .locals 4
    .param p1    # Landroidx/constraintlayout/compose/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/constraintlayout/compose/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/constraintlayout/compose/f3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/g2;->y()V

    .line 4
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->o()Landroidx/constraintlayout/compose/x2;

    .line 7
    move-result-object v0

    .line 8
    sget-object v1, Landroidx/compose/ui/unit/x;->Rtl:Landroidx/compose/ui/unit/x;

    .line 10
    const/4 v2, 0x1

    .line 11
    const/4 v3, 0x0

    .line 12
    if-ne p3, v1, :cond_0

    .line 14
    move p3, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move p3, v3

    .line 17
    :goto_0
    invoke-virtual {v0, p3}, Landroidx/constraintlayout/core/state/k;->J(Z)V

    .line 20
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->o()Landroidx/constraintlayout/compose/x2;

    .line 23
    move-result-object p3

    .line 24
    sget-object v0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 26
    invoke-interface {p1, p3, v0}, Landroidx/constraintlayout/compose/a0;->a(Landroidx/constraintlayout/compose/x2;Ljava/util/List;)V

    .line 29
    iget-object p3, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 31
    invoke-interface {p1, p3, v3}, Landroidx/constraintlayout/compose/a0;->s(Landroidx/constraintlayout/core/state/t;I)V

    .line 34
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->o()Landroidx/constraintlayout/compose/x2;

    .line 37
    move-result-object p3

    .line 38
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {p3, v1}, Landroidx/constraintlayout/core/state/k;->a(Landroidx/constraintlayout/core/widgets/f;)V

    .line 45
    iget-object p3, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 47
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {p3, v1, v3}, Landroidx/constraintlayout/core/state/t;->e0(Landroidx/constraintlayout/core/widgets/f;I)V

    .line 54
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->o()Landroidx/constraintlayout/compose/x2;

    .line 57
    move-result-object p3

    .line 58
    invoke-interface {p1, p3, v0}, Landroidx/constraintlayout/compose/a0;->a(Landroidx/constraintlayout/compose/x2;Ljava/util/List;)V

    .line 61
    iget-object p1, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 63
    invoke-interface {p2, p1, v2}, Landroidx/constraintlayout/compose/a0;->s(Landroidx/constraintlayout/core/state/t;I)V

    .line 66
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->o()Landroidx/constraintlayout/compose/x2;

    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 73
    move-result-object p2

    .line 74
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/state/k;->a(Landroidx/constraintlayout/core/widgets/f;)V

    .line 77
    iget-object p1, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 79
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 82
    move-result-object p2

    .line 83
    invoke-virtual {p1, p2, v2}, Landroidx/constraintlayout/core/state/t;->e0(Landroidx/constraintlayout/core/widgets/f;I)V

    .line 86
    iget-object p1, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 88
    invoke-virtual {p1, v3, v3, p5}, Landroidx/constraintlayout/core/state/t;->X(IIF)V

    .line 91
    iget-object p1, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 93
    invoke-virtual {p4, p1}, Landroidx/constraintlayout/compose/f3;->d(Landroidx/constraintlayout/core/state/t;)V

    .line 96
    return-void
.end method

.method public final M(JLandroidx/compose/ui/unit/x;Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/f3;Ljava/util/List;Ljava/util/Map;IFLandroidx/constraintlayout/compose/o;Landroidx/constraintlayout/compose/s2;)J
    .locals 0
    .param p3    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/constraintlayout/compose/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/constraintlayout/compose/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/constraintlayout/compose/f3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p11    # Landroidx/constraintlayout/compose/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p12    # Landroidx/constraintlayout/compose/s2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/compose/ui/unit/x;",
            "Landroidx/constraintlayout/compose/a0;",
            "Landroidx/constraintlayout/compose/a0;",
            "Landroidx/constraintlayout/compose/f3;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/e1;",
            ">;",
            "Ljava/util/Map<",
            "Landroidx/compose/ui/layout/e1;",
            "Landroidx/compose/ui/layout/t2;",
            ">;IF",
            "Landroidx/constraintlayout/compose/o;",
            "Landroidx/constraintlayout/compose/s2;",
            ")J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p8}, Landroidx/constraintlayout/compose/s1;->w(Ljava/util/Map;)V

    .line 4
    invoke-direct {p0, p1, p2, p11, p12}, Landroidx/constraintlayout/compose/g2;->L(JLandroidx/constraintlayout/compose/o;Landroidx/constraintlayout/compose/s2;)Z

    .line 7
    move-result p11

    .line 8
    iget p8, p0, Landroidx/constraintlayout/compose/g2;->m:F

    .line 10
    cmpg-float p8, p8, p10

    .line 12
    if-nez p8, :cond_1

    .line 14
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->l()Landroidx/constraintlayout/compose/o1;

    .line 17
    move-result-object p8

    .line 18
    const/high16 p12, -0x80000000

    .line 20
    if-eqz p8, :cond_0

    .line 22
    invoke-interface {p8}, Landroidx/constraintlayout/compose/o1;->z()I

    .line 25
    move-result p8

    .line 26
    if-ne p8, p12, :cond_0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->l()Landroidx/constraintlayout/compose/o1;

    .line 32
    move-result-object p8

    .line 33
    if-eqz p8, :cond_1

    .line 35
    invoke-interface {p8}, Landroidx/constraintlayout/compose/o1;->q()I

    .line 38
    move-result p8

    .line 39
    if-ne p8, p12, :cond_1

    .line 41
    :goto_0
    if-eqz p11, :cond_2

    .line 43
    :cond_1
    move-object p8, p7

    .line 44
    move-object p7, p6

    .line 45
    move-object p6, p5

    .line 46
    move-object p5, p4

    .line 47
    move-object p4, p3

    .line 48
    move-wide p2, p1

    .line 49
    move-object p1, p0

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    move-wide p2, p1

    .line 52
    move-object p1, p0

    .line 53
    goto :goto_2

    .line 54
    :goto_1
    invoke-direct/range {p1 .. p11}, Landroidx/constraintlayout/compose/g2;->N(JLandroidx/compose/ui/unit/x;Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/f3;Ljava/util/List;IFZ)V

    .line 57
    :goto_2
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/c;->a(J)Landroidx/compose/ui/unit/c;

    .line 60
    move-result-object p2

    .line 61
    iput-object p2, p1, Landroidx/constraintlayout/compose/g2;->o:Landroidx/compose/ui/unit/c;

    .line 63
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 66
    move-result-object p2

    .line 67
    invoke-virtual {p2}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 70
    move-result p2

    .line 71
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 74
    move-result-object p3

    .line 75
    invoke-virtual {p3}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 78
    move-result p3

    .line 79
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/w;->a(II)J

    .line 82
    move-result-wide p2

    .line 83
    return-wide p2
.end method

.method public f()V
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    const-string v2, "{ "

    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/compose/g2;->F(Ljava/lang/StringBuilder;)V

    .line 16
    const/16 v2, 0x32

    .line 18
    new-array v3, v2, [I

    .line 20
    new-array v4, v2, [I

    .line 22
    const/16 v2, 0x64

    .line 24
    new-array v2, v2, [F

    .line 26
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 29
    move-result-object v5

    .line 30
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/o;->m2()Ljava/util/ArrayList;

    .line 33
    move-result-object v6

    .line 34
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 37
    move-result v7

    .line 38
    const/4 v9, 0x0

    .line 39
    :goto_0
    if-ge v9, v7, :cond_1

    .line 41
    invoke-interface {v6, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 44
    move-result-object v5

    .line 45
    check-cast v5, Landroidx/constraintlayout/core/widgets/e;

    .line 47
    iget-object v10, v0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 49
    iget-object v11, v5, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 51
    invoke-virtual {v10, v11}, Landroidx/constraintlayout/core/state/t;->R(Ljava/lang/String;)Landroidx/constraintlayout/core/state/v;

    .line 54
    move-result-object v10

    .line 55
    iget-object v11, v0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 57
    iget-object v12, v5, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 59
    invoke-virtual {v11, v12}, Landroidx/constraintlayout/core/state/t;->F(Ljava/lang/String;)Landroidx/constraintlayout/core/state/v;

    .line 62
    move-result-object v11

    .line 63
    iget-object v12, v0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 65
    iget-object v13, v5, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 67
    invoke-virtual {v12, v13}, Landroidx/constraintlayout/core/state/t;->H(Ljava/lang/String;)Landroidx/constraintlayout/core/state/v;

    .line 70
    move-result-object v12

    .line 71
    iget-object v13, v0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 73
    iget-object v14, v5, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 75
    invoke-virtual {v13, v14}, Landroidx/constraintlayout/core/state/t;->P(Ljava/lang/String;)[F

    .line 78
    move-result-object v13

    .line 79
    iget-object v14, v0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 81
    iget-object v15, v5, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 83
    invoke-virtual {v14, v15, v2, v3, v4}, Landroidx/constraintlayout/core/state/t;->M(Ljava/lang/String;[F[I[I)I

    .line 86
    move-result v14

    .line 87
    new-instance v15, Ljava/lang/StringBuilder;

    .line 89
    const-string v8, " "

    .line 91
    invoke-direct {v15, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 94
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 96
    invoke-virtual {v15, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    const-string v5, ": {"

    .line 101
    invoke-virtual {v15, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    move-result-object v5

    .line 108
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    const-string v5, " interpolated : "

    .line 113
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    const/4 v5, 0x1

    .line 117
    invoke-virtual {v12, v1, v5}, Landroidx/constraintlayout/core/state/v;->v(Ljava/lang/StringBuilder;Z)Ljava/lang/StringBuilder;

    .line 120
    const-string v5, ", start : "

    .line 122
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    invoke-virtual {v10, v1}, Landroidx/constraintlayout/core/state/v;->u(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 128
    const-string v5, ", end : "

    .line 130
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    invoke-virtual {v11, v1}, Landroidx/constraintlayout/core/state/v;->u(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 136
    move v5, v14

    .line 137
    invoke-direct/range {v0 .. v5}, Landroidx/constraintlayout/compose/g2;->E(Ljava/lang/StringBuilder;[F[I[II)V

    .line 140
    const-string v0, " path : ["

    .line 142
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    array-length v0, v13

    .line 146
    const/4 v5, 0x0

    .line 147
    :goto_1
    if-ge v5, v0, :cond_0

    .line 149
    aget v10, v13, v5

    .line 151
    new-instance v11, Ljava/lang/StringBuilder;

    .line 153
    invoke-direct {v11, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 156
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 159
    const-string v10, " ,"

    .line 161
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 167
    move-result-object v10

    .line 168
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    add-int/lit8 v5, v5, 0x1

    .line 173
    goto :goto_1

    .line 174
    :cond_0
    const-string v0, " ] "

    .line 176
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    const-string v0, "}, "

    .line 181
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    add-int/lit8 v9, v9, 0x1

    .line 186
    move-object/from16 v0, p0

    .line 188
    goto/16 :goto_0

    .line 190
    :cond_1
    const-string v0, " }"

    .line 192
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    invoke-virtual/range {p0 .. p0}, Landroidx/constraintlayout/compose/s1;->l()Landroidx/constraintlayout/compose/o1;

    .line 198
    move-result-object v0

    .line 199
    if-eqz v0, :cond_2

    .line 201
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 204
    move-result-object v1

    .line 205
    invoke-interface {v0, v1}, Landroidx/constraintlayout/compose/o1;->e(Ljava/lang/String;)V

    .line 208
    :cond_2
    return-void
.end method

.method public final y()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/t;->w()V

    .line 6
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->i()Ljava/util/Map;

    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 13
    return-void
.end method

.method public final z(Landroidx/compose/ui/graphics/drawscope/f;ZZZ)V
    .locals 13
    .param p1    # Landroidx/compose/ui/graphics/drawscope/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/e4;->a:Landroidx/compose/ui/graphics/e4$a;

    .line 3
    const/4 v2, 0x2

    .line 4
    new-array v2, v2, [F

    .line 6
    fill-array-data v2, :array_0

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {v2, v0}, Landroidx/compose/ui/graphics/x0;->c([FF)Landroidx/compose/ui/graphics/e4;

    .line 16
    move-result-object v4

    .line 17
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->n()Landroidx/constraintlayout/core/widgets/f;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/o;->m2()Ljava/util/ArrayList;

    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 28
    move-result v8

    .line 29
    const/4 v2, 0x0

    .line 30
    move v9, v2

    .line 31
    :goto_0
    if-ge v9, v8, :cond_1

    .line 33
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Landroidx/constraintlayout/core/widgets/e;

    .line 39
    iget-object v3, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 41
    invoke-virtual {v3, v2}, Landroidx/constraintlayout/core/state/t;->Q(Landroidx/constraintlayout/core/widgets/e;)Landroidx/constraintlayout/core/state/v;

    .line 44
    move-result-object v3

    .line 45
    iget-object v5, p0, Landroidx/constraintlayout/compose/g2;->n:Landroidx/constraintlayout/core/state/t;

    .line 47
    invoke-virtual {v5, v2}, Landroidx/constraintlayout/core/state/t;->E(Landroidx/constraintlayout/core/widgets/e;)Landroidx/constraintlayout/core/state/v;

    .line 50
    move-result-object v7

    .line 51
    if-eqz p2, :cond_0

    .line 53
    sget-object v2, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 55
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->b()J

    .line 61
    move-result-wide v5

    .line 62
    move-object v1, p0

    .line 63
    move-object v2, p1

    .line 64
    invoke-direct/range {v1 .. v6}, Landroidx/constraintlayout/compose/g2;->B(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/constraintlayout/core/state/v;Landroidx/compose/ui/graphics/e4;J)V

    .line 67
    move-object v10, v3

    .line 68
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->b()J

    .line 71
    move-result-wide v5

    .line 72
    move-object v1, p0

    .line 73
    move-object v2, p1

    .line 74
    move-object v3, v7

    .line 75
    invoke-direct/range {v1 .. v6}, Landroidx/constraintlayout/compose/g2;->B(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/constraintlayout/core/state/v;Landroidx/compose/ui/graphics/e4;J)V

    .line 78
    move-object v7, v3

    .line 79
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 82
    move-result-object v1

    .line 83
    invoke-interface {v1}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 86
    move-result-object v1

    .line 87
    const/high16 v2, 0x40000000    # 2.0f

    .line 89
    invoke-interface {v1, v2, v2}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 92
    const/high16 v11, -0x40000000    # -2.0f

    .line 94
    :try_start_0
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->l()J

    .line 97
    move-result-wide v5

    .line 98
    move-object v1, p0

    .line 99
    move-object v2, p1

    .line 100
    move-object v3, v10

    .line 101
    invoke-direct/range {v1 .. v6}, Landroidx/constraintlayout/compose/g2;->B(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/constraintlayout/core/state/v;Landroidx/compose/ui/graphics/e4;J)V

    .line 104
    move-object v10, v3

    .line 105
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->l()J

    .line 108
    move-result-wide v5

    .line 109
    move-object v1, p0

    .line 110
    move-object v2, p1

    .line 111
    move-object v3, v7

    .line 112
    invoke-direct/range {v1 .. v6}, Landroidx/constraintlayout/compose/g2;->B(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/constraintlayout/core/state/v;Landroidx/compose/ui/graphics/e4;J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 115
    move-object v12, v4

    .line 116
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 119
    move-result-object v1

    .line 120
    invoke-interface {v1}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 123
    move-result-object v1

    .line 124
    invoke-interface {v1, v11, v11}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 127
    goto :goto_1

    .line 128
    :catchall_0
    move-exception v0

    .line 129
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 132
    move-result-object v1

    .line 133
    invoke-interface {v1}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 136
    move-result-object v1

    .line 137
    invoke-interface {v1, v11, v11}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 140
    throw v0

    .line 141
    :cond_0
    move-object v10, v3

    .line 142
    move-object v12, v4

    .line 143
    :goto_1
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 146
    move-result-wide v1

    .line 147
    invoke-static {v1, v2}, Lo0/n;->t(J)F

    .line 150
    move-result v3

    .line 151
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 154
    move-result-wide v1

    .line 155
    invoke-static {v1, v2}, Lo0/n;->m(J)F

    .line 158
    move-result v4

    .line 159
    move-object v1, p0

    .line 160
    move-object v2, p1

    .line 161
    move/from16 v6, p3

    .line 163
    move/from16 v7, p4

    .line 165
    move-object v5, v10

    .line 166
    invoke-direct/range {v1 .. v7}, Landroidx/constraintlayout/compose/g2;->D(Landroidx/compose/ui/graphics/drawscope/f;FFLandroidx/constraintlayout/core/state/v;ZZ)V

    .line 169
    add-int/lit8 v9, v9, 0x1

    .line 171
    move-object v4, v12

    .line 172
    goto/16 :goto_0

    .line 174
    :cond_1
    return-void

    .line 6
    :array_0
    .array-data 4
        0x41200000    # 10.0f
        0x41200000    # 10.0f
    .end array-data
.end method
