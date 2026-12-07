.class public final Landroidx/compose/material/ripple/x;
.super Ljava/lang/Object;
.source "RippleTheme.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000e\n\u0002\u0008\u0004\"&\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00008\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0002\u0010\u0003\u0012\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0004\u0010\u0005\"\u0014\u0010\u000c\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000b\"\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000b\"\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u000b\"\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "Landroidx/compose/runtime/g6;",
        "Landroidx/compose/material/ripple/v;",
        "a",
        "Landroidx/compose/runtime/g6;",
        "f",
        "()Landroidx/compose/runtime/g6;",
        "g",
        "()V",
        "LocalRippleTheme",
        "Landroidx/compose/material/ripple/l;",
        "b",
        "Landroidx/compose/material/ripple/l;",
        "LightThemeHighContrastRippleAlpha",
        "c",
        "LightThemeLowContrastRippleAlpha",
        "d",
        "DarkThemeRippleAlpha",
        "",
        "e",
        "Ljava/lang/String;",
        "RippleThemeDeprecationMessage",
        "material-ripple"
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
            "Landroidx/compose/material/ripple/v;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Landroidx/compose/material/ripple/l;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:Landroidx/compose/material/ripple/l;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:Landroidx/compose/material/ripple/l;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .prologue
    const-string v0, "RippleTheme and LocalRippleTheme have been deprecated - they are not compatible with the new ripple implementation using the new Indication APIs that provide notable performance improvements. For a migration guide and background information, please visit developer.android.com"

    sput-object v0, Landroidx/compose/material/ripple/x;->e:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/compose/material/ripple/w;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/runtime/e9;

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, v0, v2}, Landroidx/compose/runtime/r0;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    sput-object v1, Landroidx/compose/material/ripple/x;->a:Landroidx/compose/runtime/g6;

    .line 14
    new-instance v0, Landroidx/compose/material/ripple/l;

    .line 16
    const v1, 0x3e23d70a    # 0.16f

    .line 19
    const v2, 0x3e75c28f    # 0.24f

    .line 22
    const v3, 0x3da3d70a    # 0.08f

    .line 25
    invoke-direct {v0, v1, v2, v3, v2}, Landroidx/compose/material/ripple/l;-><init>(FFFF)V

    .line 28
    sput-object v0, Landroidx/compose/material/ripple/x;->b:Landroidx/compose/material/ripple/l;

    .line 30
    new-instance v0, Landroidx/compose/material/ripple/l;

    .line 32
    const v1, 0x3df5c28f    # 0.12f

    .line 35
    const v2, 0x3d23d70a    # 0.04f

    .line 38
    invoke-direct {v0, v3, v1, v2, v1}, Landroidx/compose/material/ripple/l;-><init>(FFFF)V

    .line 41
    sput-object v0, Landroidx/compose/material/ripple/x;->c:Landroidx/compose/material/ripple/l;

    .line 43
    new-instance v0, Landroidx/compose/material/ripple/l;

    .line 45
    const v4, 0x3dcccccd    # 0.1f

    .line 48
    invoke-direct {v0, v3, v1, v2, v4}, Landroidx/compose/material/ripple/l;-><init>(FFFF)V

    .line 51
    sput-object v0, Landroidx/compose/material/ripple/x;->d:Landroidx/compose/material/ripple/l;

    .line 53
    return-void
.end method

.method public static a()Landroidx/compose/material/ripple/v;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/ripple/h;->b:Landroidx/compose/material/ripple/h;

    .line 3
    return-object v0
.end method

.method private static final b()Landroidx/compose/material/ripple/v;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/ripple/h;->b:Landroidx/compose/material/ripple/h;

    .line 3
    return-object v0
.end method

.method public static final synthetic c()Landroidx/compose/material/ripple/l;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/ripple/x;->d:Landroidx/compose/material/ripple/l;

    .line 3
    return-object v0
.end method

.method public static final synthetic d()Landroidx/compose/material/ripple/l;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/ripple/x;->b:Landroidx/compose/material/ripple/l;

    .line 3
    return-object v0
.end method

.method public static final synthetic e()Landroidx/compose/material/ripple/l;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/ripple/x;->c:Landroidx/compose/material/ripple/l;

    .line 3
    return-object v0
.end method

.method public static final f()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/material/ripple/v;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/ripple/x;->a:Landroidx/compose/runtime/g6;

    .line 3
    return-object v0
.end method

.method public static synthetic g()V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "RippleTheme and LocalRippleTheme have been deprecated - they are not compatible with the new ripple implementation using the new Indication APIs that provide notable performance improvements. For a migration guide and background information, please visit developer.android.com"
    .end annotation

    .prologue
    .line 1
    return-void
.end method
