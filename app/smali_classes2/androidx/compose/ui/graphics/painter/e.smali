.class public abstract Landroidx/compose/ui/graphics/painter/e;
.super Ljava/lang/Object;
.source "Painter.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Painter.kt\nandroidx/compose/ui/graphics/painter/Painter\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 7 Canvas.kt\nandroidx/compose/ui/graphics/CanvasKt\n*L\n1#1,198:1\n57#2:199\n61#2:202\n57#2:208\n61#2:211\n57#2:213\n61#2:216\n60#3:200\n70#3:203\n60#3:209\n70#3:212\n60#3:214\n70#3:217\n53#3,3:219\n23#4:201\n23#4:204\n23#4:210\n23#4:215\n68#5,3:205\n233#5:222\n72#5,3:230\n33#6:218\n95#7,7:223\n*S KotlinDebug\n*F\n+ 1 Painter.kt\nandroidx/compose/ui/graphics/painter/Painter\n*L\n181#1:199\n182#1:202\n184#1:208\n184#1:211\n186#1:213\n186#1:216\n181#1:200\n182#1:203\n184#1:209\n184#1:212\n186#1:214\n186#1:217\n186#1:219,3\n181#1:201\n182#1:204\n184#1:210\n186#1:215\n178#1:205,3\n188#1:222\n178#1:230,3\n186#1:218\n189#1:223,7\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\t*\u00020\u0014H$\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u000cH\u0014\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00172\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007H\u0014\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0010H\u0014\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ/\u0010!\u001a\u00020\t*\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008!\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010#R\u0016\u0010&\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010%R\u0018\u0010\u0008\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\'R\u0016\u0010\r\u001a\u00020\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010(R\u0016\u0010\u001c\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\n\u0010)R%\u0010-\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0*\u00a2\u0006\u0002\u0008+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010,R\u0014\u00100\u001a\u00020\u001f8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008.\u0010/\u00a8\u00061"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/painter/e;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/graphics/a4;",
        "k",
        "()Landroidx/compose/ui/graphics/a4;",
        "Landroidx/compose/ui/graphics/i2;",
        "colorFilter",
        "",
        "e",
        "(Landroidx/compose/ui/graphics/i2;)V",
        "",
        "alpha",
        "d",
        "(F)V",
        "Landroidx/compose/ui/unit/x;",
        "rtl",
        "f",
        "(Landroidx/compose/ui/unit/x;)V",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "l",
        "(Landroidx/compose/ui/graphics/drawscope/f;)V",
        "",
        "a",
        "(F)Z",
        "b",
        "(Landroidx/compose/ui/graphics/i2;)Z",
        "layoutDirection",
        "c",
        "(Landroidx/compose/ui/unit/x;)Z",
        "Lo0/n;",
        "size",
        "g",
        "(Landroidx/compose/ui/graphics/drawscope/f;JFLandroidx/compose/ui/graphics/i2;)V",
        "Landroidx/compose/ui/graphics/a4;",
        "layerPaint",
        "Z",
        "useLayer",
        "Landroidx/compose/ui/graphics/i2;",
        "F",
        "Landroidx/compose/ui/unit/x;",
        "Lkotlin/Function1;",
        "Lkotlin/ExtensionFunctionType;",
        "Lkotlin/jvm/functions/Function1;",
        "drawLambda",
        "i",
        "()J",
        "intrinsicSize",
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
        "SMAP\nPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Painter.kt\nandroidx/compose/ui/graphics/painter/Painter\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 7 Canvas.kt\nandroidx/compose/ui/graphics/CanvasKt\n*L\n1#1,198:1\n57#2:199\n61#2:202\n57#2:208\n61#2:211\n57#2:213\n61#2:216\n60#3:200\n70#3:203\n60#3:209\n70#3:212\n60#3:214\n70#3:217\n53#3,3:219\n23#4:201\n23#4:204\n23#4:210\n23#4:215\n68#5,3:205\n233#5:222\n72#5,3:230\n33#6:218\n95#7,7:223\n*S KotlinDebug\n*F\n+ 1 Painter.kt\nandroidx/compose/ui/graphics/painter/Painter\n*L\n181#1:199\n182#1:202\n184#1:208\n184#1:211\n186#1:213\n186#1:216\n181#1:200\n182#1:203\n184#1:209\n184#1:212\n186#1:214\n186#1:217\n186#1:219,3\n181#1:201\n182#1:204\n184#1:210\n186#1:215\n178#1:205,3\n188#1:222\n178#1:230,3\n186#1:218\n189#1:223,7\n*E\n"
    }
.end annotation


# static fields
.field public static final g:I = 0x8


# instance fields
.field private a:Landroidx/compose/ui/graphics/a4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private b:Z

.field private c:Landroidx/compose/ui/graphics/i2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private d:F

.field private e:Landroidx/compose/ui/unit/x;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/graphics/drawscope/f;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/high16 v0, 0x3f800000    # 1.0f

    .line 6
    iput v0, p0, Landroidx/compose/ui/graphics/painter/e;->d:F

    .line 8
    sget-object v0, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/graphics/painter/e;->e:Landroidx/compose/ui/unit/x;

    .line 12
    new-instance v0, Landroidx/compose/ui/graphics/painter/e$a;

    .line 14
    invoke-direct {v0, p0}, Landroidx/compose/ui/graphics/painter/e$a;-><init>(Landroidx/compose/ui/graphics/painter/e;)V

    .line 17
    iput-object v0, p0, Landroidx/compose/ui/graphics/painter/e;->f:Lkotlin/jvm/functions/Function1;

    .line 19
    return-void
.end method

.method private final d(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/painter/e;->d:F

    .line 3
    cmpg-float v0, v0, p1

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/ui/graphics/painter/e;->a(F)Z

    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_3

    .line 14
    const/high16 v0, 0x3f800000    # 1.0f

    .line 16
    cmpg-float v0, p1, v0

    .line 18
    if-nez v0, :cond_2

    .line 20
    iget-object v0, p0, Landroidx/compose/ui/graphics/painter/e;->a:Landroidx/compose/ui/graphics/a4;

    .line 22
    if-eqz v0, :cond_1

    .line 24
    invoke-interface {v0, p1}, Landroidx/compose/ui/graphics/a4;->setAlpha(F)V

    .line 27
    :cond_1
    const/4 v0, 0x0

    .line 28
    iput-boolean v0, p0, Landroidx/compose/ui/graphics/painter/e;->b:Z

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-direct {p0}, Landroidx/compose/ui/graphics/painter/e;->k()Landroidx/compose/ui/graphics/a4;

    .line 34
    move-result-object v0

    .line 35
    invoke-interface {v0, p1}, Landroidx/compose/ui/graphics/a4;->setAlpha(F)V

    .line 38
    const/4 v0, 0x1

    .line 39
    iput-boolean v0, p0, Landroidx/compose/ui/graphics/painter/e;->b:Z

    .line 41
    :cond_3
    :goto_0
    iput p1, p0, Landroidx/compose/ui/graphics/painter/e;->d:F

    .line 43
    return-void
.end method

.method private final e(Landroidx/compose/ui/graphics/i2;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/painter/e;->c:Landroidx/compose/ui/graphics/i2;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_3

    .line 9
    invoke-virtual {p0, p1}, Landroidx/compose/ui/graphics/painter/e;->b(Landroidx/compose/ui/graphics/i2;)Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_2

    .line 15
    if-nez p1, :cond_1

    .line 17
    iget-object v0, p0, Landroidx/compose/ui/graphics/painter/e;->a:Landroidx/compose/ui/graphics/a4;

    .line 19
    if-eqz v0, :cond_0

    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-interface {v0, v1}, Landroidx/compose/ui/graphics/a4;->k(Landroidx/compose/ui/graphics/i2;)V

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    iput-boolean v0, p0, Landroidx/compose/ui/graphics/painter/e;->b:Z

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-direct {p0}, Landroidx/compose/ui/graphics/painter/e;->k()Landroidx/compose/ui/graphics/a4;

    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v0, p1}, Landroidx/compose/ui/graphics/a4;->k(Landroidx/compose/ui/graphics/i2;)V

    .line 36
    const/4 v0, 0x1

    .line 37
    iput-boolean v0, p0, Landroidx/compose/ui/graphics/painter/e;->b:Z

    .line 39
    :cond_2
    :goto_0
    iput-object p1, p0, Landroidx/compose/ui/graphics/painter/e;->c:Landroidx/compose/ui/graphics/i2;

    .line 41
    :cond_3
    return-void
.end method

.method private final f(Landroidx/compose/ui/unit/x;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/painter/e;->e:Landroidx/compose/ui/unit/x;

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/compose/ui/graphics/painter/e;->c(Landroidx/compose/ui/unit/x;)Z

    .line 8
    iput-object p1, p0, Landroidx/compose/ui/graphics/painter/e;->e:Landroidx/compose/ui/unit/x;

    .line 10
    :cond_0
    return-void
.end method

.method public static synthetic h(Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/graphics/drawscope/f;JFLandroidx/compose/ui/graphics/i2;ILjava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    if-nez p7, :cond_2

    .line 3
    and-int/lit8 p7, p6, 0x2

    .line 5
    if-eqz p7, :cond_0

    .line 7
    const/high16 p4, 0x3f800000    # 1.0f

    .line 9
    :cond_0
    move v4, p4

    .line 10
    and-int/lit8 p4, p6, 0x4

    .line 12
    if-eqz p4, :cond_1

    .line 14
    const/4 p5, 0x0

    .line 15
    :cond_1
    move-object v0, p0

    .line 16
    move-object v1, p1

    .line 17
    move-wide v2, p2

    .line 18
    move-object v5, p5

    .line 19
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/ui/graphics/painter/e;->g(Landroidx/compose/ui/graphics/drawscope/f;JFLandroidx/compose/ui/graphics/i2;)V

    .line 22
    return-void

    .line 23
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 25
    const-string p1, "Super calls with default arguments not supported in this target, function: draw-x_KDEd0"

    .line 27
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 30
    throw p0
.end method

.method private final k()Landroidx/compose/ui/graphics/a4;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/painter/e;->a:Landroidx/compose/ui/graphics/a4;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/ui/graphics/t0;

    .line 7
    invoke-direct {v0}, Landroidx/compose/ui/graphics/t0;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/graphics/painter/e;->a:Landroidx/compose/ui/graphics/a4;

    .line 12
    :cond_0
    return-object v0
.end method


# virtual methods
.method protected a(F)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method protected b(Landroidx/compose/ui/graphics/i2;)Z
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method protected c(Landroidx/compose/ui/unit/x;)Z
    .locals 0
    .param p1    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final g(Landroidx/compose/ui/graphics/drawscope/f;JFLandroidx/compose/ui/graphics/i2;)V
    .locals 10
    .param p1    # Landroidx/compose/ui/graphics/drawscope/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p4}, Landroidx/compose/ui/graphics/painter/e;->d(F)V

    .line 4
    invoke-direct {p0, p5}, Landroidx/compose/ui/graphics/painter/e;->e(Landroidx/compose/ui/graphics/i2;)V

    .line 7
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 10
    move-result-object p5

    .line 11
    invoke-direct {p0, p5}, Landroidx/compose/ui/graphics/painter/e;->f(Landroidx/compose/ui/unit/x;)V

    .line 14
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 17
    move-result-wide v0

    .line 18
    const/16 p5, 0x20

    .line 20
    shr-long/2addr v0, p5

    .line 21
    long-to-int v0, v0

    .line 22
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 25
    move-result v0

    .line 26
    shr-long v1, p2, p5

    .line 28
    long-to-int v1, v1

    .line 29
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 32
    move-result v2

    .line 33
    sub-float/2addr v0, v2

    .line 34
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 37
    move-result-wide v2

    .line 38
    const-wide v4, 0xffffffffL

    .line 43
    and-long/2addr v2, v4

    .line 44
    long-to-int v2, v2

    .line 45
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 48
    move-result v2

    .line 49
    and-long/2addr p2, v4

    .line 50
    long-to-int p2, p2

    .line 51
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 54
    move-result p3

    .line 55
    sub-float/2addr v2, p3

    .line 56
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 59
    move-result-object p3

    .line 60
    invoke-interface {p3}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 63
    move-result-object p3

    .line 64
    const/4 v3, 0x0

    .line 65
    invoke-interface {p3, v3, v3, v0, v2}, Landroidx/compose/ui/graphics/drawscope/j;->i(FFFF)V

    .line 68
    cmpl-float p3, p4, v3

    .line 70
    const/high16 p4, -0x80000000

    .line 72
    if-lez p3, :cond_1

    .line 74
    :try_start_0
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 77
    move-result p3

    .line 78
    cmpl-float p3, p3, v3

    .line 80
    if-lez p3, :cond_1

    .line 82
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 85
    move-result p3

    .line 86
    cmpl-float p3, p3, v3

    .line 88
    if-lez p3, :cond_1

    .line 90
    iget-boolean p3, p0, Landroidx/compose/ui/graphics/painter/e;->b:Z

    .line 92
    if-eqz p3, :cond_0

    .line 94
    sget-object p3, Lo0/g;->b:Lo0/g$a;

    .line 96
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    invoke-static {}, Lo0/g;->c()J

    .line 102
    move-result-wide v6

    .line 103
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 106
    move-result p3

    .line 107
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 110
    move-result p2

    .line 111
    invoke-static {p3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 114
    move-result p3

    .line 115
    int-to-long v8, p3

    .line 116
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 119
    move-result p2

    .line 120
    int-to-long p2, p2

    .line 121
    shl-long/2addr v8, p5

    .line 122
    and-long/2addr p2, v4

    .line 123
    or-long/2addr p2, v8

    .line 124
    invoke-static {v6, v7, p2, p3}, Lo0/k;->c(JJ)Lo0/j;

    .line 127
    move-result-object p2

    .line 128
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 131
    move-result-object p3

    .line 132
    invoke-interface {p3}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 135
    move-result-object p3

    .line 136
    invoke-direct {p0}, Landroidx/compose/ui/graphics/painter/e;->k()Landroidx/compose/ui/graphics/a4;

    .line 139
    move-result-object p5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 140
    :try_start_1
    invoke-interface {p3, p2, p5}, Landroidx/compose/ui/graphics/z1;->L(Lo0/j;Landroidx/compose/ui/graphics/a4;)V

    .line 143
    invoke-virtual {p0, p1}, Landroidx/compose/ui/graphics/painter/e;->l(Landroidx/compose/ui/graphics/drawscope/f;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 146
    :try_start_2
    invoke-interface {p3}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 149
    goto :goto_1

    .line 150
    :catchall_0
    move-exception p2

    .line 151
    goto :goto_0

    .line 152
    :catchall_1
    move-exception p2

    .line 153
    invoke-interface {p3}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 156
    throw p2

    .line 157
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/ui/graphics/painter/e;->l(Landroidx/compose/ui/graphics/drawscope/f;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 160
    goto :goto_1

    .line 161
    :goto_0
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 164
    move-result-object p1

    .line 165
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 168
    move-result-object p1

    .line 169
    neg-float p3, v0

    .line 170
    neg-float p5, v2

    .line 171
    invoke-interface {p1, p4, p4, p3, p5}, Landroidx/compose/ui/graphics/drawscope/j;->i(FFFF)V

    .line 174
    throw p2

    .line 175
    :cond_1
    :goto_1
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 178
    move-result-object p1

    .line 179
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 182
    move-result-object p1

    .line 183
    neg-float p2, v0

    .line 184
    neg-float p3, v2

    .line 185
    invoke-interface {p1, p4, p4, p2, p3}, Landroidx/compose/ui/graphics/drawscope/j;->i(FFFF)V

    .line 188
    return-void
.end method

.method public abstract i()J
.end method

.method protected abstract l(Landroidx/compose/ui/graphics/drawscope/f;)V
    .param p1    # Landroidx/compose/ui/graphics/drawscope/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method
