.class public final Landroidx/compose/material/ripple/i;
.super Landroidx/compose/material/ripple/k;
.source "Ripple.android.kt"


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRipple.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.android.kt\nandroidx/compose/material/ripple/PlatformRipple\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,362:1\n75#2:363\n1047#3,6:364\n*S KotlinDebug\n*F\n+ 1 Ripple.android.kt\nandroidx/compose/material/ripple/PlatformRipple\n*L\n86#1:363\n87#1:364,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Deprecated;
    message = "Replaced by the new RippleNode implementation"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJC\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u000c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u0006H\u0017\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/compose/material/ripple/i;",
        "Landroidx/compose/material/ripple/k;",
        "",
        "bounded",
        "Landroidx/compose/ui/unit/i;",
        "radius",
        "Landroidx/compose/runtime/d9;",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "<init>",
        "(ZFLandroidx/compose/runtime/d9;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/foundation/interaction/h;",
        "interactionSource",
        "Landroidx/compose/material/ripple/l;",
        "rippleAlpha",
        "Landroidx/compose/material/ripple/s;",
        "c",
        "(Landroidx/compose/foundation/interaction/h;ZFLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)Landroidx/compose/material/ripple/s;",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nRipple.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.android.kt\nandroidx/compose/material/ripple/PlatformRipple\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,362:1\n75#2:363\n1047#3,6:364\n*S KotlinDebug\n*F\n+ 1 Ripple.android.kt\nandroidx/compose/material/ripple/PlatformRipple\n*L\n86#1:363\n87#1:364,6\n*E\n"
    }
.end annotation


# static fields
.field public static final e:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(ZFLandroidx/compose/runtime/d9;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZF",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;)V"
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, p3, v0}, Landroidx/compose/material/ripple/k;-><init>(ZFLandroidx/compose/runtime/d9;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(ZFLandroidx/compose/runtime/d9;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    const/4 p4, 0x0

    .line 2
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/material/ripple/k;-><init>(ZFLandroidx/compose/runtime/d9;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method


# virtual methods
.method public c(Landroidx/compose/foundation/interaction/h;ZFLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)Landroidx/compose/material/ripple/s;
    .locals 8
    .param p1    # Landroidx/compose/foundation/interaction/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/runtime/d9;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/runtime/d9;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xe4c
        key = 0x13be9e37
        startOffset = 0xc8b
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/interaction/h;",
            "ZF",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/material/ripple/l;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/material/ripple/s;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const v0, 0x13be9e37

    .line 4
    invoke-interface {p6, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 v1, -0x1

    .line 14
    const-string v2, "androidx.compose.material.ripple.PlatformRipple.rememberUpdatedRippleInstance (Ripple.android.kt:84)"

    .line 16
    invoke-static {v0, p7, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->i()Landroidx/compose/runtime/g6;

    .line 22
    move-result-object v0

    .line 23
    invoke-interface {p6, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Landroid/view/View;

    .line 29
    invoke-static {v0}, Landroidx/compose/material/ripple/y;->b(Landroid/view/View;)Landroid/view/ViewGroup;

    .line 32
    move-result-object v6

    .line 33
    and-int/lit8 v0, p7, 0xe

    .line 35
    xor-int/lit8 v0, v0, 0x6

    .line 37
    const/4 v1, 0x0

    .line 38
    const/4 v2, 0x1

    .line 39
    const/4 v3, 0x4

    .line 40
    if-le v0, v3, :cond_1

    .line 42
    invoke-interface {p6, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 45
    move-result p1

    .line 46
    if-nez p1, :cond_2

    .line 48
    :cond_1
    and-int/lit8 p1, p7, 0x6

    .line 50
    if-ne p1, v3, :cond_3

    .line 52
    :cond_2
    move p1, v2

    .line 53
    goto :goto_0

    .line 54
    :cond_3
    move p1, v1

    .line 55
    :goto_0
    const/high16 v0, 0x70000

    .line 57
    and-int/2addr v0, p7

    .line 58
    const/high16 v3, 0x30000

    .line 60
    xor-int/2addr v0, v3

    .line 61
    const/high16 v4, 0x20000

    .line 63
    if-le v0, v4, :cond_4

    .line 65
    invoke-interface {p6, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_5

    .line 71
    :cond_4
    and-int/2addr p7, v3

    .line 72
    if-ne p7, v4, :cond_6

    .line 74
    :cond_5
    move v1, v2

    .line 75
    :cond_6
    or-int/2addr p1, v1

    .line 76
    invoke-interface {p6, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 79
    move-result p7

    .line 80
    or-int/2addr p1, p7

    .line 81
    invoke-interface {p6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 84
    move-result-object p7

    .line 85
    if-nez p1, :cond_7

    .line 87
    sget-object p1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 89
    invoke-virtual {p1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 92
    move-result-object p1

    .line 93
    if-ne p7, p1, :cond_8

    .line 95
    :cond_7
    new-instance v1, Landroidx/compose/material/ripple/b;

    .line 97
    const/4 v7, 0x0

    .line 98
    move v2, p2

    .line 99
    move v3, p3

    .line 100
    move-object v4, p4

    .line 101
    move-object v5, p5

    .line 102
    invoke-direct/range {v1 .. v7}, Landroidx/compose/material/ripple/b;-><init>(ZFLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroid/view/ViewGroup;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 105
    invoke-interface {p6, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 108
    move-object p7, v1

    .line 109
    :cond_8
    check-cast p7, Landroidx/compose/material/ripple/b;

    .line 111
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 114
    move-result p1

    .line 115
    if-eqz p1, :cond_9

    .line 117
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 120
    :cond_9
    invoke-interface {p6}, Landroidx/compose/runtime/h0;->J()V

    .line 123
    return-object p7
.end method
