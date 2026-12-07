.class public final Landroidx/compose/foundation/gestures/q4;
.super Ljava/lang/Object;
.source "Scrollable.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/gestures/q4$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008\u00c7\u0002\u0018\u00002\u00020\u0001:\u0001\u0005B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\tJ%\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/q4;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/foundation/gestures/y2;",
        "a",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/y2;",
        "Landroidx/compose/foundation/f5;",
        "b",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/f5;",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "Landroidx/compose/foundation/gestures/u3;",
        "orientation",
        "",
        "reverseScrolling",
        "c",
        "(Landroidx/compose/ui/unit/x;Landroidx/compose/foundation/gestures/u3;Z)Z",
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
.field public static final a:Landroidx/compose/foundation/gestures/q4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/q4;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/gestures/q4;->a:Landroidx/compose/foundation/gestures/q4;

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


# virtual methods
.method public final a(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/y2;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x6582
        key = 0x4206c4aa
        startOffset = 0x6537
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
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.foundation.gestures.ScrollableDefaults.flingBehavior (Scrollable.kt:622)"

    .line 10
    const v2, 0x4206c4aa

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    const/4 p2, 0x0

    .line 17
    invoke-static {p1, p2}, Landroidx/compose/foundation/gestures/e5;->b(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/y2;

    .line 20
    move-result-object p1

    .line 21
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 24
    move-result p2

    .line 25
    if-eqz p2, :cond_1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 30
    :cond_1
    return-object p1
.end method

.method public final b(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/f5;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x686c
        key = 0x6bdf63e4
        startOffset = 0x67f2
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "This API has been replaced with rememberOverscrollEffect, which queries theme provided OverscrollFactory values instead of the \'platform default\' without customization."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "rememberOverscrollEffect()"
            imports = {
                "androidx.compose.foundation.rememberOverscrollEffect"
            }
        .end subannotation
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
    const-string v1, "androidx.compose.foundation.gestures.ScrollableDefaults.overscrollEffect (Scrollable.kt:639)"

    .line 10
    const v2, 0x6bdf63e4

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    const/4 p2, 0x0

    .line 17
    invoke-static {p1, p2}, Landroidx/compose/foundation/v;->f(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/f5;

    .line 20
    move-result-object p1

    .line 21
    if-nez p1, :cond_1

    .line 23
    sget-object p1, Landroidx/compose/foundation/gestures/q4$a;->a:Landroidx/compose/foundation/gestures/q4$a;

    .line 25
    :cond_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 28
    move-result p2

    .line 29
    if-eqz p2, :cond_2

    .line 31
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 34
    :cond_2
    return-object p1
.end method

.method public final c(Landroidx/compose/ui/unit/x;Landroidx/compose/foundation/gestures/u3;Z)Z
    .locals 2
    .param p1    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    xor-int/lit8 v0, p3, 0x1

    .line 3
    sget-object v1, Landroidx/compose/ui/unit/x;->Rtl:Landroidx/compose/ui/unit/x;

    .line 5
    if-ne p1, v1, :cond_0

    .line 7
    sget-object p1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 9
    if-eq p2, p1, :cond_0

    .line 11
    return p3

    .line 12
    :cond_0
    return v0
.end method
