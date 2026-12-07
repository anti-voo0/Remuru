.class public final Landroidx/compose/foundation/text/handwriting/k;
.super Ljava/lang/Object;
.source "StylusHandwriting.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nStylusHandwriting.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StylusHandwriting.kt\nandroidx/compose/foundation/text/handwriting/StylusHandwritingKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,226:1\n118#2:227\n118#2:228\n*S KotlinDebug\n*F\n+ 1 StylusHandwriting.kt\nandroidx/compose/foundation/text/handwriting/StylusHandwritingKt\n*L\n217#1:227\n218#1:228\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a1\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\"\u001a\u0010\u000e\u001a\u00020\t8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\r\"\u001a\u0010\u0010\u001a\u00020\t8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u000b\u001a\u0004\u0008\u000f\u0010\r\"\u001a\u0010\u0014\u001a\u00020\u00118\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\u0012\u001a\u0004\u0008\n\u0010\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "",
        "enabled",
        "showHoverIcon",
        "Lkotlin/Function0;",
        "",
        "onHandwritingSlopExceeded",
        "d",
        "(Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/unit/i;",
        "a",
        "F",
        "c",
        "()F",
        "HandwritingBoundsVerticalOffset",
        "b",
        "HandwritingBoundsHorizontalOffset",
        "Landroidx/compose/ui/node/s;",
        "Landroidx/compose/ui/node/s;",
        "()Landroidx/compose/ui/node/s;",
        "HandwritingBoundsExpansion",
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
        "SMAP\nStylusHandwriting.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StylusHandwriting.kt\nandroidx/compose/foundation/text/handwriting/StylusHandwritingKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,226:1\n118#2:227\n118#2:228\n*S KotlinDebug\n*F\n+ 1 StylusHandwriting.kt\nandroidx/compose/foundation/text/handwriting/StylusHandwritingKt\n*L\n217#1:227\n218#1:228\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F

.field private static final b:F

.field private static final c:Landroidx/compose/ui/node/s;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x28

    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Landroidx/compose/foundation/text/handwriting/k;->a:F

    .line 6
    const/16 v1, 0xa

    .line 8
    int-to-float v1, v1

    .line 9
    sput v1, Landroidx/compose/foundation/text/handwriting/k;->b:F

    .line 11
    invoke-static {v1, v0, v1, v0}, Landroidx/compose/ui/node/q2;->a(FFFF)Landroidx/compose/ui/node/s;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Landroidx/compose/foundation/text/handwriting/k;->c:Landroidx/compose/ui/node/s;

    .line 17
    return-void
.end method

.method public static final a()Landroidx/compose/ui/node/s;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/handwriting/k;->c:Landroidx/compose/ui/node/s;

    .line 3
    return-object v0
.end method

.method public static final b()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/text/handwriting/k;->b:F

    .line 3
    return v0
.end method

.method public static final c()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/text/handwriting/k;->a:F

    .line 3
    return v0
.end method

.method public static final d(Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;
    .locals 1
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "ZZ",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    invoke-static {}, Landroidx/compose/foundation/text/handwriting/m;->a()Z

    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_1

    .line 9
    if-eqz p2, :cond_0

    .line 11
    invoke-static {}, Landroidx/compose/foundation/text/k9;->a()Landroidx/compose/ui/input/pointer/a0;

    .line 14
    move-result-object p1

    .line 15
    const/4 p2, 0x0

    .line 16
    sget-object v0, Landroidx/compose/foundation/text/handwriting/k;->c:Landroidx/compose/ui/node/s;

    .line 18
    invoke-static {p0, p1, p2, v0}, Landroidx/compose/ui/input/pointer/b0;->c(Landroidx/compose/ui/g0;Landroidx/compose/ui/input/pointer/a0;ZLandroidx/compose/ui/node/s;)Landroidx/compose/ui/g0;

    .line 21
    move-result-object p0

    .line 22
    :cond_0
    new-instance p1, Landroidx/compose/foundation/text/handwriting/j;

    .line 24
    invoke-direct {p1, p3}, Landroidx/compose/foundation/text/handwriting/j;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 27
    invoke-interface {p0, p1}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 30
    move-result-object p0

    .line 31
    :cond_1
    return-object p0
.end method
