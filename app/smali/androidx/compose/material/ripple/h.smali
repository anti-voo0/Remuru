.class final Landroidx/compose/material/ripple/h;
.super Ljava/lang/Object;
.source "RippleTheme.kt"

# interfaces
.implements Landroidx/compose/material/ripple/v;


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c3\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0017\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "Landroidx/compose/material/ripple/h;",
        "Landroidx/compose/material/ripple/v;",
        "<init>",
        "()V",
        "Landroidx/compose/ui/graphics/h2;",
        "a",
        "(Landroidx/compose/runtime/h0;I)J",
        "Landroidx/compose/material/ripple/l;",
        "b",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/ripple/l;",
        "material-ripple"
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
.field public static final b:Landroidx/compose/material/ripple/h;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/ripple/h;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material/ripple/h;->b:Landroidx/compose/material/ripple/h;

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
.method public a(Landroidx/compose/runtime/h0;I)J
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2669
        key = 0x79b8960e
        startOffset = 0x2616
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Super method is deprecated"
    .end annotation

    .prologue
    .line 1
    const v0, 0x79b8960e

    .line 4
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 v1, -0x1

    .line 14
    const-string v2, "androidx.compose.material.ripple.DebugRippleTheme.defaultColor (RippleTheme.kt:237)"

    .line 16
    invoke-static {v0, p2, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    sget-object p2, Landroidx/compose/material/ripple/v;->a:Landroidx/compose/material/ripple/v$a;

    .line 21
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 23
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    .line 29
    move-result-wide v0

    .line 30
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/j2;->r(J)F

    .line 36
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 39
    move-result p2

    .line 40
    if-eqz p2, :cond_1

    .line 42
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 45
    :cond_1
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 48
    return-wide v0
.end method

.method public b(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/ripple/l;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x271d
        key = -0x61250617
        startOffset = 0x26b6
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Super method is deprecated"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const v0, -0x61250617

    .line 4
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 v1, -0x1

    .line 14
    const-string v2, "androidx.compose.material.ripple.DebugRippleTheme.rippleAlpha (RippleTheme.kt:242)"

    .line 16
    invoke-static {v0, p2, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    sget-object p2, Landroidx/compose/material/ripple/v;->a:Landroidx/compose/material/ripple/v$a;

    .line 21
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 23
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    .line 29
    move-result-wide v0

    .line 30
    const/4 v2, 0x1

    .line 31
    invoke-virtual {p2, v0, v1, v2}, Landroidx/compose/material/ripple/v$a;->a(JZ)Landroidx/compose/material/ripple/l;

    .line 34
    move-result-object p2

    .line 35
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_1

    .line 41
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 44
    :cond_1
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 47
    return-object p2
.end method
