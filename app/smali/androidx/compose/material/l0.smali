.class public final Landroidx/compose/material/l0;
.super Ljava/lang/Object;
.source "AppBar.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material/AppBarDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,736:1\n113#2:737\n113#2:738\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material/AppBarDefaults\n*L\n431#1:737\n434#1:738\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008R\u0017\u0010\u000c\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u0006\u001a\u0004\u0008\u000b\u0010\u0008R\u0017\u0010\u0010\u001a\u00020\r8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u000e\u001a\u0004\u0008\n\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\u00118G\u00a2\u0006\u0006\u001a\u0004\u0008\u0012\u0010\u0013R\u0011\u0010\u0015\u001a\u00020\u00118G\u00a2\u0006\u0006\u001a\u0004\u0008\u0005\u0010\u0013\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroidx/compose/material/l0;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/unit/i;",
        "b",
        "F",
        "d",
        "()F",
        "TopAppBarElevation",
        "c",
        "a",
        "BottomAppBarElevation",
        "Landroidx/compose/foundation/layout/g8;",
        "Landroidx/compose/foundation/layout/g8;",
        "()Landroidx/compose/foundation/layout/g8;",
        "ContentPadding",
        "Landroidx/compose/foundation/layout/qa;",
        "e",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;",
        "topAppBarWindowInsets",
        "bottomAppBarWindowInsets",
        "material"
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
        "SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material/AppBarDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,736:1\n113#2:737\n113#2:738\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material/AppBarDefaults\n*L\n431#1:737\n434#1:738\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material/l0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:F

.field private static final c:F

.field private static final d:Landroidx/compose/foundation/layout/g8;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final e:I


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/l0;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material/l0;->a:Landroidx/compose/material/l0;

    .line 8
    const/4 v0, 0x4

    .line 9
    int-to-float v0, v0

    .line 10
    sput v0, Landroidx/compose/material/l0;->b:F

    .line 12
    const/16 v0, 0x8

    .line 14
    int-to-float v0, v0

    .line 15
    sput v0, Landroidx/compose/material/l0;->c:F

    .line 17
    invoke-static {}, Landroidx/compose/material/y0;->F()F

    .line 20
    move-result v1

    .line 21
    invoke-static {}, Landroidx/compose/material/y0;->F()F

    .line 24
    move-result v3

    .line 25
    const/16 v5, 0xa

    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v2, 0x0

    .line 29
    const/4 v4, 0x0

    .line 30
    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/layout/d8;->j(FFFFILjava/lang/Object;)Landroidx/compose/foundation/layout/g8;

    .line 33
    move-result-object v0

    .line 34
    sput-object v0, Landroidx/compose/material/l0;->d:Landroidx/compose/foundation/layout/g8;

    .line 36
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
.method public final a()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material/l0;->c:F

    .line 3
    return v0
.end method

.method public final b(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x4ee2
        key = 0x579beedf
        startOffset = 0x4e23
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getBottomAppBarWindowInsets"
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
    const-string v1, "androidx.compose.material.AppBarDefaults.<get-bottomAppBarWindowInsets> (AppBar.kt:450)"

    .line 10
    const v2, 0x579beedf

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Landroidx/compose/foundation/layout/qa;->a:Landroidx/compose/foundation/layout/qa$a;

    .line 18
    const/4 v0, 0x6

    .line 19
    invoke-static {p2, p1, v0}, Landroidx/compose/material/sm;->a(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;

    .line 22
    move-result-object p1

    .line 23
    sget-object p2, Landroidx/compose/foundation/layout/cc;->b:Landroidx/compose/foundation/layout/cc$a;

    .line 25
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {}, Landroidx/compose/foundation/layout/cc;->g()I

    .line 31
    move-result v0

    .line 32
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    invoke-static {}, Landroidx/compose/foundation/layout/cc;->e()I

    .line 38
    move-result p2

    .line 39
    or-int/2addr p2, v0

    .line 40
    invoke-static {p1, p2}, Landroidx/compose/foundation/layout/ya;->k(Landroidx/compose/foundation/layout/qa;I)Landroidx/compose/foundation/layout/qa;

    .line 43
    move-result-object p1

    .line 44
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 47
    move-result p2

    .line 48
    if-eqz p2, :cond_1

    .line 50
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 53
    :cond_1
    return-object p1
.end method

.method public final c()Landroidx/compose/foundation/layout/g8;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/l0;->d:Landroidx/compose/foundation/layout/g8;

    .line 3
    return-object v0
.end method

.method public final d()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material/l0;->b:F

    .line 3
    return v0
.end method

.method public final e(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x4d9d
        key = -0x19763379
        startOffset = 0x4cf2
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getTopAppBarWindowInsets"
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
    const-string v1, "androidx.compose.material.AppBarDefaults.<get-topAppBarWindowInsets> (AppBar.kt:443)"

    .line 10
    const v2, -0x19763379

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Landroidx/compose/foundation/layout/qa;->a:Landroidx/compose/foundation/layout/qa$a;

    .line 18
    const/4 v0, 0x6

    .line 19
    invoke-static {p2, p1, v0}, Landroidx/compose/material/sm;->a(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;

    .line 22
    move-result-object p1

    .line 23
    sget-object p2, Landroidx/compose/foundation/layout/cc;->b:Landroidx/compose/foundation/layout/cc$a;

    .line 25
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {}, Landroidx/compose/foundation/layout/cc;->g()I

    .line 31
    move-result v0

    .line 32
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    invoke-static {}, Landroidx/compose/foundation/layout/cc;->k()I

    .line 38
    move-result p2

    .line 39
    or-int/2addr p2, v0

    .line 40
    invoke-static {p1, p2}, Landroidx/compose/foundation/layout/ya;->k(Landroidx/compose/foundation/layout/qa;I)Landroidx/compose/foundation/layout/qa;

    .line 43
    move-result-object p1

    .line 44
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 47
    move-result p2

    .line 48
    if-eqz p2, :cond_1

    .line 50
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 53
    :cond_1
    return-object p1
.end method
