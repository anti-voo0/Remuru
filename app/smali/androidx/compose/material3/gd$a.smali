.class final Landroidx/compose/material3/gd$a;
.super Ljava/lang/Object;
.source "Ripple.kt"

# interfaces
.implements Landroidx/compose/ui/graphics/o2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/gd;->uc()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRipple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.kt\nandroidx/compose/material3/DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,316:1\n635#2:317\n635#2:318\n*S KotlinDebug\n*F\n+ 1 Ripple.kt\nandroidx/compose/material3/DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1\n*L\n273#1:317\n279#1:318\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nRipple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.kt\nandroidx/compose/material3/DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,316:1\n635#2:317\n635#2:318\n*S KotlinDebug\n*F\n+ 1 Ripple.kt\nandroidx/compose/material3/DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1\n*L\n273#1:317\n279#1:318\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/gd;


# direct methods
.method constructor <init>(Landroidx/compose/material3/gd;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/gd$a;->a:Landroidx/compose/material3/gd;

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
    iget-object v0, p0, Landroidx/compose/material3/gd$a;->a:Landroidx/compose/material3/gd;

    .line 3
    invoke-static {v0}, Landroidx/compose/material3/gd;->tc(Landroidx/compose/material3/gd;)Landroidx/compose/ui/graphics/o2;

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
    iget-object v0, p0, Landroidx/compose/material3/gd$a;->a:Landroidx/compose/material3/gd;

    .line 20
    invoke-static {}, Landroidx/compose/material3/ht;->c()Landroidx/compose/runtime/g6;

    .line 23
    move-result-object v1

    .line 24
    invoke-static {v0, v1}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroidx/compose/material3/et;

    .line 30
    if-eqz v0, :cond_1

    .line 32
    invoke-virtual {v0}, Landroidx/compose/material3/et;->a()J

    .line 35
    move-result-wide v4

    .line 36
    cmp-long v1, v4, v2

    .line 38
    if-eqz v1, :cond_1

    .line 40
    invoke-virtual {v0}, Landroidx/compose/material3/et;->a()J

    .line 43
    move-result-wide v0

    .line 44
    return-wide v0

    .line 45
    :cond_1
    iget-object v0, p0, Landroidx/compose/material3/gd$a;->a:Landroidx/compose/material3/gd;

    .line 47
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 50
    move-result-object v1

    .line 51
    invoke-static {v0, v1}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Landroidx/compose/ui/graphics/h2;

    .line 57
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 60
    move-result-wide v0

    .line 61
    return-wide v0
.end method
