.class public final Landroidx/compose/foundation/text/m;
.super Ljava/lang/Object;
.source "AutofillHighlight.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u001a\'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0000\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\"\u001d\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\n\u0010\u000b\"&\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00078\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\r\u0010\t\u0012\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u000e\u0010\u000b\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/x1;",
        "brush",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "defaultColor",
        "f",
        "(Landroidx/compose/ui/graphics/x1;JJ)Landroidx/compose/ui/graphics/x1;",
        "Landroidx/compose/runtime/g6;",
        "a",
        "Landroidx/compose/runtime/g6;",
        "c",
        "()Landroidx/compose/runtime/g6;",
        "LocalAutofillHighlightBrush",
        "b",
        "d",
        "e",
        "()V",
        "LocalAutofillHighlightColor",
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


# static fields
.field private static final a:Landroidx/compose/runtime/g6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/ui/graphics/x1;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Landroidx/compose/runtime/g6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/l;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-static {v1, v0, v2, v1}, Landroidx/compose/runtime/y0;->l(Landroidx/compose/runtime/r8;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/runtime/g6;

    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Landroidx/compose/foundation/text/m;->a:Landroidx/compose/runtime/g6;

    .line 14
    sget-object v0, Landroidx/compose/foundation/text/m$a;->a:Landroidx/compose/foundation/text/m$a;

    .line 16
    invoke-static {v1, v0, v2, v1}, Landroidx/compose/runtime/y0;->l(Landroidx/compose/runtime/r8;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/runtime/g6;

    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Landroidx/compose/foundation/text/m;->b:Landroidx/compose/runtime/g6;

    .line 22
    return-void
.end method

.method public static synthetic a()Landroidx/compose/ui/graphics/x1;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/foundation/text/m;->b()Landroidx/compose/ui/graphics/x1;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final b()Landroidx/compose/ui/graphics/x1;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/l5;

    .line 3
    const v1, 0x4dffeb3b    # 5.3670077E8f

    .line 6
    invoke-static {v1}, Landroidx/compose/ui/graphics/j2;->b(I)J

    .line 9
    move-result-wide v1

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-direct {v0, v1, v2, v3}, Landroidx/compose/ui/graphics/l5;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 14
    return-object v0
.end method

.method public static final c()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/ui/graphics/x1;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/m;->a:Landroidx/compose/runtime/g6;

    .line 3
    return-object v0
.end method

.method public static final d()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/m;->b:Landroidx/compose/runtime/g6;

    .line 3
    return-object v0
.end method

.method public static synthetic e()V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->WARNING:Lkotlin/DeprecationLevel;
        message = "Use LocalAutofillHighlightBrush instead. To provide a solid color, use SolidColor(yourColor)."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "LocalAutofillHighlightBrush"
            imports = {
                "androidx.compose.foundation.text.LocalAutofillHighlightBrush"
            }
        .end subannotation
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final f(Landroidx/compose/ui/graphics/x1;JJ)Landroidx/compose/ui/graphics/x1;
    .locals 0
    .param p0    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2, p3, p4}, Landroidx/compose/ui/graphics/h2;->y(JJ)Z

    .line 4
    move-result p3

    .line 5
    if-nez p3, :cond_0

    .line 7
    new-instance p0, Landroidx/compose/ui/graphics/l5;

    .line 9
    const/4 p3, 0x0

    .line 10
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/ui/graphics/l5;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 13
    :cond_0
    return-object p0
.end method
