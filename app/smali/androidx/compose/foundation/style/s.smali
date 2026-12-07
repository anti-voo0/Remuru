.class public final Landroidx/compose/foundation/style/s;
.super Ljava/lang/Object;
.source "StyleModifier.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nStyleModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleModifier.kt\nandroidx/compose/foundation/style/StyleModifierKt\n+ 2 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 4 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,994:1\n27#2:995\n23#2:999\n23#2:1009\n105#3:996\n48#4:997\n53#4:1000\n48#4:1007\n53#4:1010\n60#5:998\n70#5:1001\n53#5,3:1003\n60#5:1008\n70#5:1011\n53#5,3:1013\n33#6:1002\n33#6:1012\n1#7:1006\n*S KotlinDebug\n*F\n+ 1 StyleModifier.kt\nandroidx/compose/foundation/style/StyleModifierKt\n*L\n937#1:995\n948#1:999\n993#1:1009\n943#1:996\n948#1:997\n948#1:1000\n993#1:1007\n993#1:1010\n948#1:998\n948#1:1001\n948#1:1003,3\n993#1:1008\n993#1:1011\n993#1:1013,3\n948#1:1002\n993#1:1012\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0010\u000e\n\u0002\u0008\n\u001a\'\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a1\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u0008\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00030\u0007\"\u00020\u0003H\u0007\u00a2\u0006\u0004\u0008\t\u0010\n\u001a\u001d\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001a\u001c\u0010\u000f\u001a\u00020\r*\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0082\u0008\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001a\u001c\u0010\u0013\u001a\u00020\u0011*\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0082\u0008\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u001a \u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0082\u0008\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u001a\u001c\u0010\u001a\u001a\u00020\u0019*\u00020\u00192\u0006\u0010\u0016\u001a\u00020\rH\u0082\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001a\u0013\u0010\u001d\u001a\u00020\u0011*\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001e\u001a/\u0010&\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\r2\u0006\u0010%\u001a\u00020$H\u0002\u00a2\u0006\u0004\u0008&\u0010\'\u001a\u001f\u0010)\u001a\u00020!2\u0006\u0010(\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008)\u0010*\u001a\u001b\u0010+\u001a\u00020\u0019*\u00020\u00192\u0006\u0010\u0016\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008+\u0010\u001b\"\u0014\u0010/\u001a\u00020,8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008-\u0010.\"\u0014\u00100\u001a\u00020,8\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010.\"\u0019\u00103\u001a\u00020$*\u00020\r8\u00c2\u0002X\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u00081\u00102\"\u0019\u00105\u001a\u00020$*\u00020\r8\u00c2\u0002X\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u00084\u00102\u00a8\u00066"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/foundation/style/c0;",
        "styleState",
        "Landroidx/compose/foundation/style/k;",
        "style",
        "k",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/style/c0;Landroidx/compose/foundation/style/k;)Landroidx/compose/ui/g0;",
        "",
        "styles",
        "l",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/style/c0;[Landroidx/compose/foundation/style/k;)Landroidx/compose/ui/g0;",
        "j",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/style/c0;)Landroidx/compose/ui/g0;",
        "",
        "abs",
        "b",
        "(FF)F",
        "",
        "fallback",
        "n",
        "(FI)I",
        "max",
        "value",
        "c",
        "(II)I",
        "Lo0/a;",
        "h",
        "(JF)J",
        "Landroidx/compose/foundation/text/modifiers/u;",
        "o",
        "(I)I",
        "Landroidx/compose/ui/graphics/d4;",
        "targetPath",
        "Lo0/l;",
        "roundedRect",
        "strokeWidth",
        "",
        "fillArea",
        "e",
        "(Landroidx/compose/ui/graphics/d4;Lo0/l;FZ)Landroidx/compose/ui/graphics/d4;",
        "widthPx",
        "d",
        "(FLo0/l;)Lo0/l;",
        "i",
        "",
        "a",
        "Ljava/lang/String;",
        "StyleableWithNoStyles",
        "OuterNodeKey",
        "f",
        "(F)Z",
        "isSpecified",
        "g",
        "isUnspecified",
        "foundation"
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
        "SMAP\nStyleModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleModifier.kt\nandroidx/compose/foundation/style/StyleModifierKt\n+ 2 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 4 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,994:1\n27#2:995\n23#2:999\n23#2:1009\n105#3:996\n48#4:997\n53#4:1000\n48#4:1007\n53#4:1010\n60#5:998\n70#5:1001\n53#5,3:1003\n60#5:1008\n70#5:1011\n53#5,3:1013\n33#6:1002\n33#6:1012\n1#7:1006\n*S KotlinDebug\n*F\n+ 1 StyleModifier.kt\nandroidx/compose/foundation/style/StyleModifierKt\n*L\n937#1:995\n948#1:999\n993#1:1009\n943#1:996\n948#1:997\n948#1:1000\n993#1:1007\n993#1:1010\n948#1:998\n948#1:1001\n948#1:1003,3\n993#1:1008\n993#1:1011\n993#1:1013,3\n948#1:1002\n993#1:1012\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "The styleable() modifier must provide one or more \'style\' parameter values. Calling it with no style parameter values has no effect."

    sput-object v0, Landroidx/compose/foundation/style/s;->a:Ljava/lang/String;

    const-string v0, "StyleOuterNode"

    sput-object v0, Landroidx/compose/foundation/style/s;->b:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic a(I)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/style/s;->o(I)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final b(FF)F
    .locals 1

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return p0

    .line 8
    :cond_0
    add-float/2addr p0, p1

    .line 9
    return p0
.end method

.method private static final c(II)I
    .locals 1

    .prologue
    .line 1
    const v0, 0x7fffffff

    .line 4
    if-ne p0, v0, :cond_0

    .line 6
    return p0

    .line 7
    :cond_0
    add-int/2addr p0, p1

    .line 8
    if-gez p0, :cond_1

    .line 10
    const/4 p0, 0x0

    .line 11
    :cond_1
    return p0
.end method

.method private static final d(FLo0/l;)Lo0/l;
    .locals 14

    .prologue
    .line 1
    invoke-virtual {p1}, Lo0/l;->v()F

    .line 4
    move-result v0

    .line 5
    sub-float v3, v0, p0

    .line 7
    invoke-virtual {p1}, Lo0/l;->p()F

    .line 10
    move-result v0

    .line 11
    sub-float v4, v0, p0

    .line 13
    invoke-virtual {p1}, Lo0/l;->t()J

    .line 16
    move-result-wide v5

    .line 17
    invoke-static {v5, v6, p0}, Landroidx/compose/foundation/style/s;->i(JF)J

    .line 20
    move-result-wide v5

    .line 21
    invoke-virtual {p1}, Lo0/l;->u()J

    .line 24
    move-result-wide v7

    .line 25
    invoke-static {v7, v8, p0}, Landroidx/compose/foundation/style/s;->i(JF)J

    .line 28
    move-result-wide v7

    .line 29
    invoke-virtual {p1}, Lo0/l;->n()J

    .line 32
    move-result-wide v9

    .line 33
    invoke-static {v9, v10, p0}, Landroidx/compose/foundation/style/s;->i(JF)J

    .line 36
    move-result-wide v11

    .line 37
    invoke-virtual {p1}, Lo0/l;->o()J

    .line 40
    move-result-wide v9

    .line 41
    invoke-static {v9, v10, p0}, Landroidx/compose/foundation/style/s;->i(JF)J

    .line 44
    move-result-wide v9

    .line 45
    new-instance v0, Lo0/l;

    .line 47
    const/4 v13, 0x0

    .line 48
    move v2, p0

    .line 49
    move v1, p0

    .line 50
    invoke-direct/range {v0 .. v13}, Lo0/l;-><init>(FFFFJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 53
    return-object v0
.end method

.method private static final e(Landroidx/compose/ui/graphics/d4;Lo0/l;FZ)Landroidx/compose/ui/graphics/d4;
    .locals 2

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/graphics/d4;->reset()V

    .line 4
    const/4 v0, 0x0

    .line 5
    const/4 v1, 0x2

    .line 6
    invoke-static {p0, p1, v0, v1, v0}, Landroidx/compose/ui/graphics/d4;->A(Landroidx/compose/ui/graphics/d4;Lo0/l;Landroidx/compose/ui/graphics/d4$c;ILjava/lang/Object;)V

    .line 9
    if-nez p3, :cond_0

    .line 11
    invoke-static {}, Landroidx/compose/ui/graphics/c1;->a()Landroidx/compose/ui/graphics/d4;

    .line 14
    move-result-object p3

    .line 15
    invoke-static {p2, p1}, Landroidx/compose/foundation/style/s;->d(FLo0/l;)Lo0/l;

    .line 18
    move-result-object p1

    .line 19
    invoke-static {p3, p1, v0, v1, v0}, Landroidx/compose/ui/graphics/d4;->A(Landroidx/compose/ui/graphics/d4;Lo0/l;Landroidx/compose/ui/graphics/d4$c;ILjava/lang/Object;)V

    .line 22
    sget-object p1, Landroidx/compose/ui/graphics/m4;->b:Landroidx/compose/ui/graphics/m4$a;

    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    invoke-static {}, Landroidx/compose/ui/graphics/m4;->a()I

    .line 30
    move-result p1

    .line 31
    invoke-interface {p0, p0, p3, p1}, Landroidx/compose/ui/graphics/d4;->V(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;I)Z

    .line 34
    :cond_0
    return-object p0
.end method

.method private static final f(F)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    move-result p0

    .line 5
    xor-int/lit8 p0, p0, 0x1

    .line 7
    return p0
.end method

.method private static final g(F)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final h(JF)J
    .locals 5

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    shr-long v1, p0, v0

    .line 5
    long-to-int v1, v1

    .line 6
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 9
    move-result v1

    .line 10
    sub-float/2addr v1, p2

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-static {v2, v1}, Ljava/lang/Math;->max(FF)F

    .line 15
    move-result v1

    .line 16
    const-wide v3, 0xffffffffL

    .line 21
    and-long/2addr p0, v3

    .line 22
    long-to-int p0, p0

    .line 23
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 26
    move-result p0

    .line 27
    sub-float/2addr p0, p2

    .line 28
    invoke-static {v2, p0}, Ljava/lang/Math;->max(FF)F

    .line 31
    move-result p0

    .line 32
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 35
    move-result p1

    .line 36
    int-to-long p1, p1

    .line 37
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 40
    move-result p0

    .line 41
    int-to-long v1, p0

    .line 42
    shl-long p0, p1, v0

    .line 44
    and-long v0, v1, v3

    .line 46
    or-long/2addr p0, v0

    .line 47
    return-wide p0
.end method

.method private static final i(JF)J
    .locals 5

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    shr-long v1, p0, v0

    .line 5
    long-to-int v1, v1

    .line 6
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 9
    move-result v1

    .line 10
    sub-float/2addr v1, p2

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-static {v2, v1}, Ljava/lang/Math;->max(FF)F

    .line 15
    move-result v1

    .line 16
    const-wide v3, 0xffffffffL

    .line 21
    and-long/2addr p0, v3

    .line 22
    long-to-int p0, p0

    .line 23
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 26
    move-result p0

    .line 27
    sub-float/2addr p0, p2

    .line 28
    invoke-static {v2, p0}, Ljava/lang/Math;->max(FF)F

    .line 31
    move-result p0

    .line 32
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 35
    move-result p1

    .line 36
    int-to-long p1, p1

    .line 37
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 40
    move-result p0

    .line 41
    int-to-long v1, p0

    .line 42
    shl-long p0, p1, v0

    .line 44
    and-long v0, v1, v3

    .line 46
    or-long/2addr p0, v0

    .line 47
    return-wide p0
.end method

.method public static final j(Landroidx/compose/ui/g0;Landroidx/compose/foundation/style/c0;)Landroidx/compose/ui/g0;
    .locals 0
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/style/c0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/foundation/style/c;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "The styleable() modifier must provide one or more \'style\' parameter values. Calling it with no style parameter values has no effect."
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 3
    const-string p1, "The styleable() modifier must provide one or more \'style\' parameter values. Calling it with no style parameter values has no effect."

    .line 5
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p0
.end method

.method public static final k(Landroidx/compose/ui/g0;Landroidx/compose/foundation/style/c0;Landroidx/compose/foundation/style/k;)Landroidx/compose/ui/g0;
    .locals 1
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/style/c0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/style/k;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/foundation/style/c;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/style/k;->a:Landroidx/compose/foundation/style/k$a;

    .line 3
    if-ne p2, v0, :cond_0

    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, Landroidx/compose/foundation/style/n;

    .line 8
    invoke-direct {v0, p1, p2}, Landroidx/compose/foundation/style/n;-><init>(Landroidx/compose/foundation/style/c0;Landroidx/compose/foundation/style/k;)V

    .line 11
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 14
    move-result-object p0

    .line 15
    sget-object p1, Landroidx/compose/foundation/style/o;->c:Landroidx/compose/foundation/style/o;

    .line 17
    invoke-interface {p0, p1}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static final varargs l(Landroidx/compose/ui/g0;Landroidx/compose/foundation/style/c0;[Landroidx/compose/foundation/style/k;)Landroidx/compose/ui/g0;
    .locals 1
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/style/c0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # [Landroidx/compose/foundation/style/k;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/foundation/style/c;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    array-length v0, p2

    .line 2
    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 5
    move-result-object p2

    .line 6
    check-cast p2, [Landroidx/compose/foundation/style/k;

    .line 8
    invoke-static {p2}, Landroidx/compose/foundation/style/r;->c([Landroidx/compose/foundation/style/k;)Landroidx/compose/foundation/style/k;

    .line 11
    move-result-object p2

    .line 12
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/style/s;->k(Landroidx/compose/ui/g0;Landroidx/compose/foundation/style/c0;Landroidx/compose/foundation/style/k;)Landroidx/compose/ui/g0;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static synthetic m(Landroidx/compose/ui/g0;Landroidx/compose/foundation/style/c0;Landroidx/compose/foundation/style/k;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/style/s;->k(Landroidx/compose/ui/g0;Landroidx/compose/foundation/style/c0;Landroidx/compose/foundation/style/k;)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final n(FI)I
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return p1

    .line 8
    :cond_0
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method private static final o(I)I
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/modifiers/u;->b:Landroidx/compose/foundation/text/modifiers/u$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/foundation/text/modifiers/u;->c()I

    .line 9
    move-result v1

    .line 10
    if-ne p0, v1, :cond_0

    .line 12
    const/16 p0, 0x20

    .line 14
    return p0

    .line 15
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Landroidx/compose/foundation/text/modifiers/u;->b()I

    .line 21
    move-result v0

    .line 22
    if-ne p0, v0, :cond_1

    .line 24
    const/16 p0, 0x40

    .line 26
    return p0

    .line 27
    :cond_1
    const/16 p0, 0x60

    .line 29
    return p0
.end method
