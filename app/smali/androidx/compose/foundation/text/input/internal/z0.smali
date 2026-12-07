.class public final Landroidx/compose/foundation/text/input/internal/z0;
.super Ljava/lang/Object;
.source "LegacyCursorAnchorInfoBuilder.android.kt"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x22
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\'\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/z0;",
        "",
        "<init>",
        "()V",
        "Landroid/view/inputmethod/CursorAnchorInfo$Builder;",
        "builder",
        "Landroidx/compose/ui/text/m4;",
        "textLayoutResult",
        "Lo0/j;",
        "innerTextFieldBounds",
        "a",
        "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Landroidx/compose/ui/text/m4;Lo0/j;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Landroidx/compose/foundation/text/input/internal/z0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/z0;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/text/input/internal/z0;->a:Landroidx/compose/foundation/text/input/internal/z0;

    .line 8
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

.method public static final a(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Landroidx/compose/ui/text/m4;Lo0/j;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;
    .locals 5
    .param p0    # Landroid/view/inputmethod/CursorAnchorInfo$Builder;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/text/m4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Lo0/j;->L()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->o()I

    .line 10
    move-result v0

    .line 11
    add-int/lit8 v0, v0, -0x1

    .line 13
    const/4 v1, 0x0

    .line 14
    if-gez v0, :cond_0

    .line 16
    move v0, v1

    .line 17
    :cond_0
    invoke-virtual {p2}, Lo0/j;->B()F

    .line 20
    move-result v2

    .line 21
    invoke-virtual {p1, v2}, Landroidx/compose/ui/text/m4;->s(F)I

    .line 24
    move-result v2

    .line 25
    invoke-static {v2, v1, v0}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 28
    move-result v2

    .line 29
    invoke-virtual {p2}, Lo0/j;->j()F

    .line 32
    move-result p2

    .line 33
    invoke-virtual {p1, p2}, Landroidx/compose/ui/text/m4;->s(F)I

    .line 36
    move-result p2

    .line 37
    invoke-static {p2, v1, v0}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 40
    move-result p2

    .line 41
    if-gt v2, p2, :cond_1

    .line 43
    :goto_0
    invoke-virtual {p1, v2}, Landroidx/compose/ui/text/m4;->t(I)F

    .line 46
    move-result v0

    .line 47
    invoke-virtual {p1, v2}, Landroidx/compose/ui/text/m4;->w(I)F

    .line 50
    move-result v1

    .line 51
    invoke-virtual {p1, v2}, Landroidx/compose/ui/text/m4;->u(I)F

    .line 54
    move-result v3

    .line 55
    invoke-virtual {p1, v2}, Landroidx/compose/ui/text/m4;->n(I)F

    .line 58
    move-result v4

    .line 59
    invoke-static {p0, v0, v1, v3, v4}, Landroidx/compose/foundation/text/input/internal/y0;->a(Landroid/view/inputmethod/CursorAnchorInfo$Builder;FFFF)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 62
    if-eq v2, p2, :cond_1

    .line 64
    add-int/lit8 v2, v2, 0x1

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    return-object p0
.end method
