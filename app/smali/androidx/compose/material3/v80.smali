.class public final Landroidx/compose/material3/v80;
.super Ljava/lang/Object;
.source "Tooltip.kt"


# annotations
.annotation build Landroidx/compose/material3/af;
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1654:1\n1#2:1655\n75#3:1656\n75#3:1663\n75#3:1670\n75#3:1677\n1282#4,6:1657\n1282#4,6:1664\n1282#4,6:1671\n1282#4,6:1678\n113#5:1684\n113#5:1685\n113#5:1686\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults\n*L\n710#1:1656\n749#1:1663\n802#1:1670\n852#1:1677\n711#1:1657,6\n750#1:1664,6\n803#1:1671,6\n853#1:1678,6\n638#1:1684\n641#1:1685\n644#1:1686\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u001a\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000eJ7\u0010\u0014\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u000fH\u0007\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0019\u0010\u0019\u001a\u00020\u00182\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u0016H\u0007\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00182\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u0016H\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\u00182\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u0016H\u0007\u00a2\u0006\u0004\u0008\u001c\u0010\u001aJ!\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001d2\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u0016H\u0007\u00a2\u0006\u0004\u0008\u001f\u0010 R\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010!\u001a\u0004\u0008\"\u0010#R\u0017\u0010(\u001a\u00020\u00168\u0006\u00a2\u0006\u000c\n\u0004\u0008$\u0010%\u001a\u0004\u0008&\u0010\'R\u0017\u0010*\u001a\u00020\u00168\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010%\u001a\u0004\u0008)\u0010\'R\u001a\u0010-\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008+\u0010,\u001a\u0004\u0008+\u0010\u0006R\u0011\u00100\u001a\u00020\t8G\u00a2\u0006\u0006\u001a\u0004\u0008.\u0010/R\u0011\u00103\u001a\u00020\u000f8G\u00a2\u0006\u0006\u001a\u0004\u00081\u00102R\u0011\u00105\u001a\u00020\u000f8G\u00a2\u0006\u0006\u001a\u0004\u00084\u00102R\u0011\u00107\u001a\u00020\t8G\u00a2\u0006\u0006\u001a\u0004\u00086\u0010/R\u0018\u0010;\u001a\u00020\u000c*\u0002088@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u00089\u0010:\u00a8\u0006<"
    }
    d2 = {
        "Landroidx/compose/material3/v80;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/material3/qc;",
        "a",
        "()Landroidx/compose/material3/qc;",
        "Landroidx/compose/ui/unit/m;",
        "caretSize",
        "Landroidx/compose/ui/graphics/j5;",
        "b",
        "(J)Landroidx/compose/ui/graphics/j5;",
        "Landroidx/compose/material3/dt;",
        "q",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/dt;",
        "Landroidx/compose/ui/graphics/h2;",
        "containerColor",
        "contentColor",
        "titleContentColor",
        "actionContentColor",
        "r",
        "(JJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/dt;",
        "Landroidx/compose/ui/unit/i;",
        "spacingBetweenTooltipAndAnchor",
        "Landroidx/compose/ui/window/v;",
        "m",
        "(FLandroidx/compose/runtime/h0;II)Landroidx/compose/ui/window/v;",
        "n",
        "p",
        "Landroidx/compose/material3/t80;",
        "positioning",
        "o",
        "(IFLandroidx/compose/runtime/h0;II)Landroidx/compose/ui/window/v;",
        "J",
        "d",
        "()J",
        "c",
        "F",
        "j",
        "()F",
        "plainTooltipMaxWidth",
        "l",
        "richTooltipMaxWidth",
        "e",
        "Landroidx/compose/material3/qc;",
        "DefaultCaretShape",
        "h",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;",
        "plainTooltipContainerShape",
        "g",
        "(Landroidx/compose/runtime/h0;I)J",
        "plainTooltipContainerColor",
        "i",
        "plainTooltipContentColor",
        "k",
        "richTooltipContainerShape",
        "Landroidx/compose/material3/o6;",
        "f",
        "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/dt;",
        "defaultRichTooltipColors",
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
        "SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1654:1\n1#2:1655\n75#3:1656\n75#3:1663\n75#3:1670\n75#3:1677\n1282#4,6:1657\n1282#4,6:1664\n1282#4,6:1671\n1282#4,6:1678\n113#5:1684\n113#5:1685\n113#5:1686\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults\n*L\n710#1:1656\n749#1:1663\n802#1:1670\n852#1:1677\n711#1:1657,6\n750#1:1664,6\n803#1:1671,6\n853#1:1678,6\n638#1:1684\n641#1:1685\n644#1:1686\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material3/v80;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:J

.field private static final c:F

.field private static final d:F

.field private static final e:Landroidx/compose/material3/qc;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final f:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/v80;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 8
    const/16 v0, 0x10

    .line 10
    int-to-float v0, v0

    .line 11
    const/16 v1, 0x8

    .line 13
    int-to-float v1, v1

    .line 14
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/j;->b(FF)J

    .line 17
    move-result-wide v0

    .line 18
    sput-wide v0, Landroidx/compose/material3/v80;->b:J

    .line 20
    const/16 v2, 0xc8

    .line 22
    int-to-float v2, v2

    .line 23
    sput v2, Landroidx/compose/material3/v80;->c:F

    .line 25
    const/16 v2, 0x140

    .line 27
    int-to-float v2, v2

    .line 28
    sput v2, Landroidx/compose/material3/v80;->d:F

    .line 30
    new-instance v2, Landroidx/compose/material3/qc;

    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-direct {v2, v0, v1, v3}, Landroidx/compose/material3/qc;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 36
    sput-object v2, Landroidx/compose/material3/v80;->e:Landroidx/compose/material3/qc;

    .line 38
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic c(Landroidx/compose/material3/v80;JILjava/lang/Object;)Landroidx/compose/ui/graphics/j5;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    sget-wide p1, Landroidx/compose/material3/v80;->b:J

    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/v80;->b(J)Landroidx/compose/ui/graphics/j5;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public final a()Landroidx/compose/material3/qc;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/v80;->e:Landroidx/compose/material3/qc;

    .line 3
    return-object v0
.end method

.method public final b(J)Landroidx/compose/ui/graphics/j5;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/qc;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, p2, v1}, Landroidx/compose/material3/qc;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 7
    return-object v0
.end method

.method public final d()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Landroidx/compose/material3/v80;->b:J

    .line 3
    return-wide v0
.end method

.method public final e()Landroidx/compose/material3/qc;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/v80;->e:Landroidx/compose/material3/qc;

    .line 3
    return-object v0
.end method

.method public final f(Landroidx/compose/material3/o6;)Landroidx/compose/material3/dt;
    .locals 11
    .param p1    # Landroidx/compose/material3/o6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/material3/o6;->P()Landroidx/compose/material3/dt;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    new-instance v1, Landroidx/compose/material3/dt;

    .line 9
    sget-object v0, Lc0/e2;->a:Lc0/e2;

    .line 11
    invoke-virtual {v0}, Lc0/e2;->f()Lc0/u;

    .line 14
    move-result-object v2

    .line 15
    invoke-static {p1, v2}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 18
    move-result-wide v2

    .line 19
    invoke-virtual {v0}, Lc0/e2;->k()Lc0/u;

    .line 22
    move-result-object v4

    .line 23
    invoke-static {p1, v4}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 26
    move-result-wide v4

    .line 27
    invoke-virtual {v0}, Lc0/e2;->i()Lc0/u;

    .line 30
    move-result-object v6

    .line 31
    invoke-static {p1, v6}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 34
    move-result-wide v6

    .line 35
    invoke-virtual {v0}, Lc0/e2;->c()Lc0/u;

    .line 38
    move-result-object v0

    .line 39
    invoke-static {p1, v0}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 42
    move-result-wide v8

    .line 43
    const/4 v10, 0x0

    .line 44
    invoke-direct/range {v1 .. v10}, Landroidx/compose/material3/dt;-><init>(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 47
    invoke-virtual {p1, v1}, Landroidx/compose/material3/o6;->H1(Landroidx/compose/material3/dt;)V

    .line 50
    return-object v1

    .line 51
    :cond_0
    return-object v0
.end method

.method public final g(Landroidx/compose/runtime/h0;I)J
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getPlainTooltipContainerColor"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContainerColor> (Tooltip.kt:626)"

    .line 10
    const v2, 0x61f0517

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Lc0/a2;->a:Lc0/a2;

    .line 18
    invoke-virtual {p2}, Lc0/a2;->a()Lc0/u;

    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x6

    .line 23
    invoke-static {p2, p1, v0}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 26
    move-result-wide p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-wide p1
.end method

.method public final h(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getPlainTooltipContainerShape"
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
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContainerShape> (Tooltip.kt:622)"

    .line 10
    const v2, 0x2f46215

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Lc0/a2;->a:Lc0/a2;

    .line 18
    invoke-virtual {p2}, Lc0/a2;->b()Lc0/j2;

    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x6

    .line 23
    invoke-static {p2, p1, v0}, Landroidx/compose/material3/dx;->i(Lc0/j2;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p1
.end method

.method public final i(Landroidx/compose/runtime/h0;I)J
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getPlainTooltipContentColor"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContentColor> (Tooltip.kt:630)"

    .line 10
    const v2, -0x76311829

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Lc0/a2;->a:Lc0/a2;

    .line 18
    invoke-virtual {p2}, Lc0/a2;->c()Lc0/u;

    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x6

    .line 23
    invoke-static {p2, p1, v0}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 26
    move-result-wide p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-wide p1
.end method

.method public final j()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/v80;->c:F

    .line 3
    return v0
.end method

.method public final k(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getRichTooltipContainerShape"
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
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.TooltipDefaults.<get-richTooltipContainerShape> (Tooltip.kt:634)"

    .line 10
    const v2, 0x43df5517

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Lc0/e2;->a:Lc0/e2;

    .line 18
    invoke-virtual {p2}, Lc0/e2;->h()Lc0/j2;

    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x6

    .line 23
    invoke-static {p2, p1, v0}, Landroidx/compose/material3/dx;->i(Lc0/j2;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p1
.end method

.method public final l()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/v80;->d:F

    .line 3
    return v0
.end method

.method public final m(FLandroidx/compose/runtime/h0;II)Landroidx/compose/ui/window/v;
    .locals 2
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->WARNING:Lkotlin/DeprecationLevel;
        message = "Deprecated in favor of rememberTooltipPositionProvider API."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "rememberTooltipPositionProvider(spacingBetweenTooltipAndAnchor)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    invoke-static {}, Landroidx/compose/material3/i90;->M()F

    .line 8
    move-result p1

    .line 9
    :cond_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 12
    move-result p4

    .line 13
    if-eqz p4, :cond_1

    .line 15
    const-string p4, "androidx.compose.material3.TooltipDefaults.rememberPlainTooltipPositionProvider (Tooltip.kt:707)"

    .line 17
    const v0, 0x3e752e1d

    .line 20
    const/4 v1, -0x1

    .line 21
    invoke-static {v0, p3, v1, p4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 24
    :cond_1
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 27
    move-result-object p3

    .line 28
    invoke-interface {p2, p3}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 31
    move-result-object p3

    .line 32
    check-cast p3, Landroidx/compose/ui/unit/e;

    .line 34
    invoke-interface {p3, p1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 37
    move-result p1

    .line 38
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 41
    move-result p3

    .line 42
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 45
    move-result-object p4

    .line 46
    if-nez p3, :cond_2

    .line 48
    sget-object p3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 50
    invoke-virtual {p3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 53
    move-result-object p3

    .line 54
    if-ne p4, p3, :cond_3

    .line 56
    :cond_2
    new-instance p4, Landroidx/compose/material3/v80$a;

    .line 58
    invoke-direct {p4, p1}, Landroidx/compose/material3/v80$a;-><init>(I)V

    .line 61
    invoke-interface {p2, p4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 64
    :cond_3
    check-cast p4, Landroidx/compose/material3/v80$a;

    .line 66
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 69
    move-result p1

    .line 70
    if-eqz p1, :cond_4

    .line 72
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 75
    :cond_4
    return-object p4
.end method

.method public final n(FLandroidx/compose/runtime/h0;II)Landroidx/compose/ui/window/v;
    .locals 2
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->WARNING:Lkotlin/DeprecationLevel;
        message = "Deprecated in favor of rememberTooltipPositionProvider API."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "rememberTooltipPositionProvider(spacingBetweenTooltipAndAnchor)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    invoke-static {}, Landroidx/compose/material3/i90;->M()F

    .line 8
    move-result p1

    .line 9
    :cond_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 12
    move-result p4

    .line 13
    if-eqz p4, :cond_1

    .line 15
    const-string p4, "androidx.compose.material3.TooltipDefaults.rememberRichTooltipPositionProvider (Tooltip.kt:746)"

    .line 17
    const v0, -0x5bb8540b

    .line 20
    const/4 v1, -0x1

    .line 21
    invoke-static {v0, p3, v1, p4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 24
    :cond_1
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 27
    move-result-object p3

    .line 28
    invoke-interface {p2, p3}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 31
    move-result-object p3

    .line 32
    check-cast p3, Landroidx/compose/ui/unit/e;

    .line 34
    invoke-interface {p3, p1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 37
    move-result p1

    .line 38
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 41
    move-result p3

    .line 42
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 45
    move-result-object p4

    .line 46
    if-nez p3, :cond_2

    .line 48
    sget-object p3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 50
    invoke-virtual {p3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 53
    move-result-object p3

    .line 54
    if-ne p4, p3, :cond_3

    .line 56
    :cond_2
    new-instance p4, Landroidx/compose/material3/v80$b;

    .line 58
    invoke-direct {p4, p1}, Landroidx/compose/material3/v80$b;-><init>(I)V

    .line 61
    invoke-interface {p2, p4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 64
    :cond_3
    check-cast p4, Landroidx/compose/material3/v80$b;

    .line 66
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 69
    move-result p1

    .line 70
    if-eqz p1, :cond_4

    .line 72
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 75
    :cond_4
    return-object p4
.end method

.method public final o(IFLandroidx/compose/runtime/h0;II)Landroidx/compose/ui/window/v;
    .locals 2
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p5, p5, 0x2

    .line 3
    if-eqz p5, :cond_0

    .line 5
    invoke-static {}, Landroidx/compose/material3/i90;->M()F

    .line 8
    move-result p2

    .line 9
    :cond_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 12
    move-result p5

    .line 13
    if-eqz p5, :cond_1

    .line 15
    const-string p5, "androidx.compose.material3.TooltipDefaults.rememberTooltipPositionProvider (Tooltip.kt:849)"

    .line 17
    const v0, -0x22338c3a

    .line 20
    const/4 v1, -0x1

    .line 21
    invoke-static {v0, p4, v1, p5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 24
    :cond_1
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 27
    move-result-object p5

    .line 28
    invoke-interface {p3, p5}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 31
    move-result-object p5

    .line 32
    check-cast p5, Landroidx/compose/ui/unit/e;

    .line 34
    invoke-interface {p5, p2}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 37
    move-result p2

    .line 38
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 41
    move-result p5

    .line 42
    and-int/lit8 v0, p4, 0xe

    .line 44
    xor-int/lit8 v0, v0, 0x6

    .line 46
    const/4 v1, 0x4

    .line 47
    if-le v0, v1, :cond_2

    .line 49
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 52
    move-result v0

    .line 53
    if-nez v0, :cond_3

    .line 55
    :cond_2
    and-int/lit8 p4, p4, 0x6

    .line 57
    if-ne p4, v1, :cond_4

    .line 59
    :cond_3
    const/4 p4, 0x1

    .line 60
    goto :goto_0

    .line 61
    :cond_4
    const/4 p4, 0x0

    .line 62
    :goto_0
    or-int/2addr p4, p5

    .line 63
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 66
    move-result-object p5

    .line 67
    if-nez p4, :cond_5

    .line 69
    sget-object p4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 71
    invoke-virtual {p4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 74
    move-result-object p4

    .line 75
    if-ne p5, p4, :cond_6

    .line 77
    :cond_5
    new-instance p5, Landroidx/compose/material3/k90;

    .line 79
    const/4 p4, 0x0

    .line 80
    invoke-direct {p5, p1, p2, p4}, Landroidx/compose/material3/k90;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 83
    invoke-interface {p3, p5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 86
    :cond_6
    check-cast p5, Landroidx/compose/material3/k90;

    .line 88
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 91
    move-result p1

    .line 92
    if-eqz p1, :cond_7

    .line 94
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 97
    :cond_7
    return-object p5
.end method

.method public final p(FLandroidx/compose/runtime/h0;II)Landroidx/compose/ui/window/v;
    .locals 2
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->WARNING:Lkotlin/DeprecationLevel;
        message = "Deprecated in favor of rememberTooltipPositionProvider API that takes a preferred positioning. Please use rememberTooltipPositionProvider with TooltipAnchorPosition.Above if this same behavior is desired."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "rememberTooltipPositionProvider(TooltipAnchorPosition.ABOVE, spacingBetweenTooltipAndAnchor)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    invoke-static {}, Landroidx/compose/material3/i90;->M()F

    .line 8
    move-result p1

    .line 9
    :cond_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 12
    move-result p4

    .line 13
    if-eqz p4, :cond_1

    .line 15
    const-string p4, "androidx.compose.material3.TooltipDefaults.rememberTooltipPositionProvider (Tooltip.kt:799)"

    .line 17
    const v0, -0x6032120f

    .line 20
    const/4 v1, -0x1

    .line 21
    invoke-static {v0, p3, v1, p4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 24
    :cond_1
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 27
    move-result-object p3

    .line 28
    invoke-interface {p2, p3}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 31
    move-result-object p3

    .line 32
    check-cast p3, Landroidx/compose/ui/unit/e;

    .line 34
    invoke-interface {p3, p1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 37
    move-result p1

    .line 38
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 41
    move-result p3

    .line 42
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 45
    move-result-object p4

    .line 46
    if-nez p3, :cond_2

    .line 48
    sget-object p3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 50
    invoke-virtual {p3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 53
    move-result-object p3

    .line 54
    if-ne p4, p3, :cond_3

    .line 56
    :cond_2
    new-instance p4, Landroidx/compose/material3/v80$c;

    .line 58
    invoke-direct {p4, p1}, Landroidx/compose/material3/v80$c;-><init>(I)V

    .line 61
    invoke-interface {p2, p4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 64
    :cond_3
    check-cast p4, Landroidx/compose/material3/v80$c;

    .line 66
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 69
    move-result p1

    .line 70
    if-eqz p1, :cond_4

    .line 72
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 75
    :cond_4
    return-object p4
.end method

.method public final q(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/dt;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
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
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.TooltipDefaults.richTooltipColors (Tooltip.kt:660)"

    .line 10
    const v2, -0x60b284cd

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 18
    const/4 v0, 0x6

    .line 19
    invoke-virtual {p2, p1, v0}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1}, Landroidx/compose/material3/v80;->f(Landroidx/compose/material3/o6;)Landroidx/compose/material3/dt;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p1
.end method

.method public final r(JJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/dt;
    .locals 4
    .param p9    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p11, 0x1

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 13
    move-result-wide p1

    .line 14
    :cond_0
    and-int/lit8 v0, p11, 0x2

    .line 16
    if-eqz v0, :cond_1

    .line 18
    sget-object p3, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 20
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 26
    move-result-wide p3

    .line 27
    :cond_1
    and-int/lit8 v0, p11, 0x4

    .line 29
    if-eqz v0, :cond_2

    .line 31
    sget-object p5, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 33
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 39
    move-result-wide p5

    .line 40
    :cond_2
    and-int/lit8 p11, p11, 0x8

    .line 42
    if-eqz p11, :cond_3

    .line 44
    sget-object p7, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 46
    invoke-virtual {p7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 52
    move-result-wide p7

    .line 53
    :cond_3
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 56
    move-result p11

    .line 57
    if-eqz p11, :cond_4

    .line 59
    const/4 p11, -0x1

    .line 60
    const-string v0, "androidx.compose.material3.TooltipDefaults.richTooltipColors (Tooltip.kt:673)"

    .line 62
    const v1, 0x595222c9

    .line 65
    invoke-static {v1, p10, p11, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 68
    :cond_4
    sget-object p10, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 70
    const/4 p11, 0x6

    .line 71
    invoke-virtual {p10, p9, p11}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 74
    move-result-object p9

    .line 75
    invoke-virtual {p0, p9}, Landroidx/compose/material3/v80;->f(Landroidx/compose/material3/o6;)Landroidx/compose/material3/dt;

    .line 78
    move-result-object p9

    .line 79
    move-wide p10, p7

    .line 80
    move-wide v2, p3

    .line 81
    move-object p3, p9

    .line 82
    move-wide p8, p5

    .line 83
    move-wide p4, p1

    .line 84
    move-wide p6, v2

    .line 85
    invoke-virtual/range {p3 .. p11}, Landroidx/compose/material3/dt;->a(JJJJ)Landroidx/compose/material3/dt;

    .line 88
    move-result-object p1

    .line 89
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 92
    move-result p2

    .line 93
    if-eqz p2, :cond_5

    .line 95
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 98
    :cond_5
    return-object p1
.end method
