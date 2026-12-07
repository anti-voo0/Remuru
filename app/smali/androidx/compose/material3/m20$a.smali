.class public final Landroidx/compose/material3/m20$a;
.super Ljava/lang/Object;
.source "SwipeToDismissBox.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/material3/m20;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003JZ\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u000f2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042!\u0010\u000c\u001a\u001d\u0012\u0013\u0012\u00110\u0008\u00a2\u0006\u000c\u0008\t\u0012\u0008\u0008\n\u0012\u0004\u0008\u0008(\u000b\u0012\u0004\u0012\u00020\u00080\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J<\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u000f2!\u0010\u000c\u001a\u001d\u0012\u0013\u0012\u00110\u0008\u00a2\u0006\u000c\u0008\t\u0012\u0008\u0008\n\u0012\u0004\u0008\u0008(\u000b\u0012\u0004\u0012\u00020\u00080\u0004\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "Landroidx/compose/material3/m20$a;",
        "",
        "<init>",
        "()V",
        "Lkotlin/Function1;",
        "Landroidx/compose/material3/n20;",
        "",
        "confirmValueChange",
        "",
        "Lkotlin/ParameterName;",
        "name",
        "totalDistance",
        "positionalThreshold",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/runtime/saveable/d0;",
        "Landroidx/compose/material3/m20;",
        "f",
        "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/unit/e;)Landroidx/compose/runtime/saveable/d0;",
        "e",
        "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/n20;)Landroidx/compose/material3/m20;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/m20;

    .line 3
    invoke-direct {v0, p3, p0, p1, p2}, Landroidx/compose/material3/m20;-><init>(Landroidx/compose/material3/n20;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 6
    return-object v0
.end method

.method public static b(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material3/m20;)Landroidx/compose/material3/n20;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/material3/m20;->g()Landroidx/compose/material3/n20;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static c(Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/n20;)Landroidx/compose/material3/m20;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/m20;

    .line 3
    invoke-direct {v0, p1, p0}, Landroidx/compose/material3/m20;-><init>(Landroidx/compose/material3/n20;Lkotlin/jvm/functions/Function1;)V

    .line 6
    return-object v0
.end method

.method public static d(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material3/m20;)Landroidx/compose/material3/n20;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/material3/m20;->g()Landroidx/compose/material3/n20;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material3/m20;)Landroidx/compose/material3/n20;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/material3/m20;->g()Landroidx/compose/material3/n20;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final h(Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/n20;)Landroidx/compose/material3/m20;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/m20;

    .line 3
    invoke-direct {v0, p3, p0, p1, p2}, Landroidx/compose/material3/m20;-><init>(Landroidx/compose/material3/n20;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 6
    return-object v0
.end method

.method private static final i(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material3/m20;)Landroidx/compose/material3/n20;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/material3/m20;->g()Landroidx/compose/material3/n20;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final j(Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/n20;)Landroidx/compose/material3/m20;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/m20;

    .line 3
    invoke-direct {v0, p1, p0}, Landroidx/compose/material3/m20;-><init>(Landroidx/compose/material3/n20;Lkotlin/jvm/functions/Function1;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public final e(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;
    .locals 2
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;)",
            "Landroidx/compose/runtime/saveable/d0<",
            "Landroidx/compose/material3/m20;",
            "Landroidx/compose/material3/n20;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/i20;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/material3/j20;

    .line 8
    invoke-direct {v1, p1}, Landroidx/compose/material3/j20;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/runtime/saveable/g0;->e(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final f(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/unit/e;)Landroidx/compose/runtime/saveable/d0;
    .locals 2
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/material3/n20;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/ui/unit/e;",
            ")",
            "Landroidx/compose/runtime/saveable/d0<",
            "Landroidx/compose/material3/m20;",
            "Landroidx/compose/material3/n20;",
            ">;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->WARNING:Lkotlin/DeprecationLevel;
        message = "confirmValueChange is deprecated without replacement. Rather than relying on a callback to veto state changes, the anchor set should not include disallowed anchors. See androidx.compose.foundation.samples.AnchoredDraggableDynamicAnchorsSample for an example of using dynamic anchors over confirmValueChange."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "Saver(positionalThreshold, density)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/k20;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/material3/l20;

    .line 8
    invoke-direct {v1, p3, p1, p2}, Landroidx/compose/material3/l20;-><init>(Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/runtime/saveable/g0;->e(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
