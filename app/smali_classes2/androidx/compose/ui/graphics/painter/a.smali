.class public final Landroidx/compose/ui/graphics/painter/a;
.super Landroidx/compose/ui/graphics/painter/e;
.source "BitmapPainter.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBitmapPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapPainter.kt\nandroidx/compose/ui/graphics/painter/BitmapPainter\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,155:1\n30#2:156\n30#2:172\n80#3:157\n60#3:159\n70#3:166\n80#3:173\n85#3:175\n90#3:177\n85#3:179\n90#3:181\n57#4:158\n61#4:165\n23#5,5:160\n23#5,5:167\n54#6:174\n59#6:176\n54#6:178\n59#6:180\n*S KotlinDebug\n*F\n+ 1 BitmapPainter.kt\nandroidx/compose/ui/graphics/painter/BitmapPainter\n*L\n70#1:156\n94#1:172\n70#1:157\n95#1:159\n96#1:166\n94#1:173\n123#1:175\n124#1:177\n125#1:179\n126#1:181\n95#1:158\n96#1:165\n95#1:160,5\n96#1:167,5\n123#1:174\n124#1:176\n125#1:178\n126#1:180\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\u000cH\u0014\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0014\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00122\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u00122\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0096\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016\u00a2\u0006\u0004\u0008!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u0010&R\"\u0010.\u001a\u00020(8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008)\u0010*\u001a\u0004\u0008+\u0010\u001f\"\u0004\u0008,\u0010-R\u0014\u0010/\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010&R\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u00100R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008,\u00101R\u0014\u00104\u001a\u0002028VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008%\u00103\u00a8\u00065"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/painter/a;",
        "Landroidx/compose/ui/graphics/painter/e;",
        "Landroidx/compose/ui/graphics/l3;",
        "image",
        "Landroidx/compose/ui/unit/r;",
        "srcOffset",
        "Landroidx/compose/ui/unit/v;",
        "srcSize",
        "<init>",
        "(Landroidx/compose/ui/graphics/l3;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "o",
        "(JJ)J",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "",
        "l",
        "(Landroidx/compose/ui/graphics/drawscope/f;)V",
        "",
        "alpha",
        "",
        "a",
        "(F)Z",
        "Landroidx/compose/ui/graphics/i2;",
        "colorFilter",
        "b",
        "(Landroidx/compose/ui/graphics/i2;)Z",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "",
        "toString",
        "()Ljava/lang/String;",
        "h",
        "Landroidx/compose/ui/graphics/l3;",
        "i",
        "J",
        "j",
        "Landroidx/compose/ui/graphics/c3;",
        "k",
        "I",
        "m",
        "n",
        "(I)V",
        "filterQuality",
        "size",
        "F",
        "Landroidx/compose/ui/graphics/i2;",
        "Lo0/n;",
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
        "SMAP\nBitmapPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapPainter.kt\nandroidx/compose/ui/graphics/painter/BitmapPainter\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,155:1\n30#2:156\n30#2:172\n80#3:157\n60#3:159\n70#3:166\n80#3:173\n85#3:175\n90#3:177\n85#3:179\n90#3:181\n57#4:158\n61#4:165\n23#5,5:160\n23#5,5:167\n54#6:174\n59#6:176\n54#6:178\n59#6:180\n*S KotlinDebug\n*F\n+ 1 BitmapPainter.kt\nandroidx/compose/ui/graphics/painter/BitmapPainter\n*L\n70#1:156\n94#1:172\n70#1:157\n95#1:159\n96#1:166\n94#1:173\n123#1:175\n124#1:177\n125#1:179\n126#1:181\n95#1:158\n96#1:165\n95#1:160,5\n96#1:167,5\n123#1:174\n124#1:176\n125#1:178\n126#1:180\n*E\n"
    }
.end annotation


# static fields
.field public static final o:I = 0x8


# instance fields
.field private final h:Landroidx/compose/ui/graphics/l3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:J

.field private final j:J

.field private k:I

.field private final l:J

.field private m:F

.field private n:Landroidx/compose/ui/graphics/i2;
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

.method private constructor <init>(Landroidx/compose/ui/graphics/l3;JJ)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/graphics/painter/e;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/ui/graphics/painter/a;->h:Landroidx/compose/ui/graphics/l3;

    .line 4
    iput-wide p2, p0, Landroidx/compose/ui/graphics/painter/a;->i:J

    .line 5
    iput-wide p4, p0, Landroidx/compose/ui/graphics/painter/a;->j:J

    .line 6
    sget-object p1, Landroidx/compose/ui/graphics/c3;->b:Landroidx/compose/ui/graphics/c3$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    invoke-static {}, Landroidx/compose/ui/graphics/c3;->b()I

    move-result p1

    .line 8
    iput p1, p0, Landroidx/compose/ui/graphics/painter/a;->k:I

    .line 9
    invoke-direct {p0, p2, p3, p4, p5}, Landroidx/compose/ui/graphics/painter/a;->o(JJ)J

    iput-wide p4, p0, Landroidx/compose/ui/graphics/painter/a;->l:J

    const/high16 p1, 0x3f800000    # 1.0f

    .line 10
    iput p1, p0, Landroidx/compose/ui/graphics/painter/a;->m:F

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/graphics/l3;JJILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 6

    .prologue
    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_0

    .line 11
    sget-object p2, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    move-result-wide p2

    :cond_0
    move-wide v2, p2

    and-int/lit8 p2, p6, 0x4

    if-eqz p2, :cond_1

    .line 13
    invoke-interface {p1}, Landroidx/compose/ui/graphics/l3;->getWidth()I

    move-result p2

    invoke-interface {p1}, Landroidx/compose/ui/graphics/l3;->getHeight()I

    move-result p3

    int-to-long p4, p2

    const/16 p2, 0x20

    shl-long/2addr p4, p2

    int-to-long p2, p3

    const-wide p6, 0xffffffffL

    and-long/2addr p2, p6

    or-long/2addr p4, p2

    :cond_1
    move-object v0, p0

    move-object v1, p1

    move-wide v4, p4

    .line 14
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/graphics/painter/a;-><init>(Landroidx/compose/ui/graphics/l3;JJ)V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/graphics/l3;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Landroidx/compose/ui/graphics/painter/a;-><init>(Landroidx/compose/ui/graphics/l3;JJ)V

    return-void
.end method

.method private final o(JJ)J
    .locals 3

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    shr-long v1, p1, v0

    .line 5
    long-to-int v1, v1

    .line 6
    if-ltz v1, :cond_0

    .line 8
    const-wide v1, 0xffffffffL

    .line 13
    and-long/2addr p1, v1

    .line 14
    long-to-int p1, p1

    .line 15
    if-ltz p1, :cond_0

    .line 17
    shr-long p1, p3, v0

    .line 19
    long-to-int p1, p1

    .line 20
    if-ltz p1, :cond_0

    .line 22
    and-long v0, p3, v1

    .line 24
    long-to-int p2, v0

    .line 25
    if-ltz p2, :cond_0

    .line 27
    iget-object v0, p0, Landroidx/compose/ui/graphics/painter/a;->h:Landroidx/compose/ui/graphics/l3;

    .line 29
    invoke-interface {v0}, Landroidx/compose/ui/graphics/l3;->getWidth()I

    .line 32
    move-result v0

    .line 33
    if-gt p1, v0, :cond_0

    .line 35
    iget-object p1, p0, Landroidx/compose/ui/graphics/painter/a;->h:Landroidx/compose/ui/graphics/l3;

    .line 37
    invoke-interface {p1}, Landroidx/compose/ui/graphics/l3;->getHeight()I

    .line 40
    move-result p1

    .line 41
    if-gt p2, p1, :cond_0

    .line 43
    return-wide p3

    .line 44
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 46
    const-string p2, "Failed requirement."

    .line 48
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 51
    throw p1
.end method


# virtual methods
.method protected a(F)Z
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/painter/a;->m:F

    .line 3
    const/4 p1, 0x1

    .line 4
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
    iput-object p1, p0, Landroidx/compose/ui/graphics/painter/a;->n:Landroidx/compose/ui/graphics/i2;

    .line 3
    const/4 p1, 0x1

    .line 4
    return p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/compose/ui/graphics/painter/a;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    iget-object v1, p0, Landroidx/compose/ui/graphics/painter/a;->h:Landroidx/compose/ui/graphics/l3;

    .line 13
    check-cast p1, Landroidx/compose/ui/graphics/painter/a;

    .line 15
    iget-object v3, p1, Landroidx/compose/ui/graphics/painter/a;->h:Landroidx/compose/ui/graphics/l3;

    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    iget-wide v3, p0, Landroidx/compose/ui/graphics/painter/a;->i:J

    .line 26
    iget-wide v5, p1, Landroidx/compose/ui/graphics/painter/a;->i:J

    .line 28
    invoke-static {v3, v4, v5, v6}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 34
    return v2

    .line 35
    :cond_3
    iget-wide v3, p0, Landroidx/compose/ui/graphics/painter/a;->j:J

    .line 37
    iget-wide v5, p1, Landroidx/compose/ui/graphics/painter/a;->j:J

    .line 39
    invoke-static {v3, v4, v5, v6}, Landroidx/compose/ui/unit/v;->h(JJ)Z

    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_4

    .line 45
    return v2

    .line 46
    :cond_4
    iget v1, p0, Landroidx/compose/ui/graphics/painter/a;->k:I

    .line 48
    iget p1, p1, Landroidx/compose/ui/graphics/painter/a;->k:I

    .line 50
    if-ne v1, p1, :cond_5

    .line 52
    return v0

    .line 53
    :cond_5
    return v2
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/painter/a;->h:Landroidx/compose/ui/graphics/l3;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-wide v2, p0, Landroidx/compose/ui/graphics/painter/a;->i:J

    .line 12
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 15
    move-result v0

    .line 16
    iget-wide v2, p0, Landroidx/compose/ui/graphics/painter/a;->j:J

    .line 18
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 21
    move-result v0

    .line 22
    iget v1, p0, Landroidx/compose/ui/graphics/painter/a;->k:I

    .line 24
    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    .line 27
    move-result v1

    .line 28
    add-int/2addr v1, v0

    .line 29
    return v1
.end method

.method public i()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/painter/a;->l:J

    .line 3
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method protected l(Landroidx/compose/ui/graphics/drawscope/f;)V
    .locals 18
    .param p1    # Landroidx/compose/ui/graphics/drawscope/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v2, v0, Landroidx/compose/ui/graphics/painter/a;->h:Landroidx/compose/ui/graphics/l3;

    .line 5
    iget-wide v3, v0, Landroidx/compose/ui/graphics/painter/a;->i:J

    .line 7
    iget-wide v5, v0, Landroidx/compose/ui/graphics/painter/a;->j:J

    .line 9
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 12
    move-result-wide v7

    .line 13
    const/16 v1, 0x20

    .line 15
    shr-long/2addr v7, v1

    .line 16
    long-to-int v7, v7

    .line 17
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 20
    move-result v7

    .line 21
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    .line 24
    move-result v7

    .line 25
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 28
    move-result-wide v8

    .line 29
    const-wide v10, 0xffffffffL

    .line 34
    and-long/2addr v8, v10

    .line 35
    long-to-int v8, v8

    .line 36
    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 39
    move-result v8

    .line 40
    invoke-static {v8}, Ljava/lang/Math;->round(F)I

    .line 43
    move-result v8

    .line 44
    int-to-long v12, v7

    .line 45
    shl-long/2addr v12, v1

    .line 46
    int-to-long v7, v8

    .line 47
    and-long/2addr v7, v10

    .line 48
    or-long v9, v12, v7

    .line 50
    iget v11, v0, Landroidx/compose/ui/graphics/painter/a;->m:F

    .line 52
    iget-object v13, v0, Landroidx/compose/ui/graphics/painter/a;->n:Landroidx/compose/ui/graphics/i2;

    .line 54
    iget v15, v0, Landroidx/compose/ui/graphics/painter/a;->k:I

    .line 56
    const/16 v16, 0x148

    .line 58
    const/16 v17, 0x0

    .line 60
    const-wide/16 v7, 0x0

    .line 62
    const/4 v12, 0x0

    .line 63
    const/4 v14, 0x0

    .line 64
    move-object/from16 v1, p1

    .line 66
    invoke-static/range {v1 .. v17}, Landroidx/compose/ui/graphics/drawscope/f;->J0(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IIILjava/lang/Object;)V

    .line 69
    return-void
.end method

.method public final m()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/painter/a;->k:I

    .line 3
    return v0
.end method

.method public final n(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/painter/a;->k:I

    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "BitmapPainter(image="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/compose/ui/graphics/painter/a;->h:Landroidx/compose/ui/graphics/l3;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", srcOffset="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-wide v1, p0, Landroidx/compose/ui/graphics/painter/a;->i:J

    .line 20
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/r;->v(J)Ljava/lang/String;

    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    const-string v1, ", srcSize="

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    iget-wide v1, p0, Landroidx/compose/ui/graphics/painter/a;->j:J

    .line 34
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/v;->p(J)Ljava/lang/String;

    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    const-string v1, ", filterQuality="

    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    iget v1, p0, Landroidx/compose/ui/graphics/painter/a;->k:I

    .line 48
    invoke-static {v1}, Landroidx/compose/ui/graphics/c3;->k(I)Ljava/lang/String;

    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    const/16 v1, 0x29

    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 60
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    move-result-object v0

    .line 64
    return-object v0
.end method
