.class final Landroidx/compose/material/t7$a;
.super Ljava/lang/Object;
.source "Ripple.kt"

# interfaces
.implements Landroidx/compose/ui/graphics/o2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/t7;->uc()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRipple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,397:1\n635#2:398\n635#2:399\n*S KotlinDebug\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1\n*L\n304#1:398\n310#1:399\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nRipple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,397:1\n635#2:398\n635#2:399\n*S KotlinDebug\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1\n*L\n304#1:398\n310#1:399\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material/t7;


# direct methods
.method constructor <init>(Landroidx/compose/material/t7;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material/t7$a;->a:Landroidx/compose/material/t7;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/t7$a;->a:Landroidx/compose/material/t7;

    .line 3
    invoke-static {v0}, Landroidx/compose/material/t7;->tc(Landroidx/compose/material/t7;)Landroidx/compose/ui/graphics/o2;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/ui/graphics/o2;->a()J

    .line 10
    move-result-wide v0

    .line 11
    const-wide/16 v2, 0x10

    .line 13
    cmp-long v4, v0, v2

    .line 15
    if-eqz v4, :cond_0

    .line 17
    return-wide v0

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/compose/material/t7$a;->a:Landroidx/compose/material/t7;

    .line 20
    invoke-static {}, Landroidx/compose/material/jh;->f()Landroidx/compose/runtime/g6;

    .line 23
    move-result-object v1

    .line 24
    invoke-static {v0, v1}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroidx/compose/material/gh;

    .line 30
    if-eqz v0, :cond_1

    .line 32
    invoke-virtual {v0}, Landroidx/compose/material/gh;->a()J

    .line 35
    move-result-wide v4

    .line 36
    cmp-long v1, v4, v2

    .line 38
    if-eqz v1, :cond_1

    .line 40
    invoke-virtual {v0}, Landroidx/compose/material/gh;->a()J

    .line 43
    move-result-wide v0

    .line 44
    return-wide v0

    .line 45
    :cond_1
    sget-object v0, Landroidx/compose/material/hh;->a:Landroidx/compose/material/hh;

    .line 47
    iget-object v1, p0, Landroidx/compose/material/t7$a;->a:Landroidx/compose/material/t7;

    .line 49
    invoke-static {}, Landroidx/compose/material/d7;->a()Landroidx/compose/runtime/g6;

    .line 52
    move-result-object v2

    .line 53
    invoke-static {v1, v2}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 56
    move-result-object v1

    .line 57
    check-cast v1, Landroidx/compose/ui/graphics/h2;

    .line 59
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 62
    move-result-wide v1

    .line 63
    iget-object v3, p0, Landroidx/compose/material/t7$a;->a:Landroidx/compose/material/t7;

    .line 65
    invoke-static {}, Landroidx/compose/material/c6;->g()Landroidx/compose/runtime/g6;

    .line 68
    move-result-object v4

    .line 69
    invoke-static {v3, v4}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 72
    move-result-object v3

    .line 73
    check-cast v3, Landroidx/compose/material/a6;

    .line 75
    invoke-virtual {v3}, Landroidx/compose/material/a6;->o()Z

    .line 78
    move-result v3

    .line 79
    invoke-virtual {v0, v1, v2, v3}, Landroidx/compose/material/hh;->b(JZ)J

    .line 82
    move-result-wide v0

    .line 83
    return-wide v0
.end method
