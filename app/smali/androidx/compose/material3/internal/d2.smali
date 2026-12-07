.class public final Landroidx/compose/material3/internal/d2;
.super Ljava/lang/Object;
.source "DraggableAnchors.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u001ay\u0010\u0010\u001a\u00020\u0001\"\u0004\u0008\u0000\u0010\u0000*\u00020\u00012\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u00042H\u0010\u000f\u001aD\u0012\u0013\u0012\u00110\u0007\u00a2\u0006\u000c\u0008\u0008\u0012\u0008\u0008\t\u0012\u0004\u0008\u0008(\n\u0012\u0013\u0012\u00110\u000b\u00a2\u0006\u000c\u0008\u0008\u0012\u0008\u0008\t\u0012\u0004\u0008\u0008(\u000c\u0012\u0016\u0012\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0004\u0012\u00028\u00000\r0\u0006H\u0001\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\"\u0014\u0010\u0014\u001a\u00020\u00128\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "T",
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/foundation/gestures/y;",
        "state",
        "Landroidx/compose/foundation/gestures/u3;",
        "orientation",
        "Lkotlin/Function2;",
        "Landroidx/compose/ui/unit/v;",
        "Lkotlin/ParameterName;",
        "name",
        "size",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Lkotlin/Pair;",
        "Landroidx/compose/foundation/gestures/p2;",
        "anchors",
        "a",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;",
        "",
        "Ljava/lang/String;",
        "ConfirmValueChangeDeprecated",
        "material3"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "confirmValueChange is deprecated without replacement. Rather than relying on a callback to veto state changes, the anchor set should not include disallowed anchors. See androidx.compose.foundation.samples.AnchoredDraggableDynamicAnchorsSample for an example of using dynamic anchors over confirmValueChange."

    sput-object v0, Landroidx/compose/material3/internal/d2;->a:Ljava/lang/String;

    return-void
.end method

.method public static final a(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;
    .locals 1
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/gestures/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;",
            "Landroidx/compose/foundation/gestures/u3;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/unit/v;",
            "-",
            "Landroidx/compose/ui/unit/c;",
            "+",
            "Lkotlin/Pair<",
            "+",
            "Landroidx/compose/foundation/gestures/p2<",
            "TT;>;+TT;>;>;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/internal/c2;

    .line 3
    invoke-direct {v0, p1, p3, p2}, Landroidx/compose/material3/internal/c2;-><init>(Landroidx/compose/foundation/gestures/y;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/gestures/u3;)V

    .line 6
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method
