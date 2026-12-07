.class public final Landroidx/compose/foundation/text/contextmenu/modifier/v;
.super Landroidx/compose/foundation/text/contextmenu/modifier/u;
.source "TextContextMenuToolbarHandlerModifier.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0003\u00a8\u0006\u0007"
    }
    d2 = {
        "Landroidx/compose/foundation/text/contextmenu/modifier/v;",
        "Landroidx/compose/foundation/text/contextmenu/modifier/u;",
        "<init>",
        "()V",
        "",
        "g",
        "c",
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
.field public static final d:I = 0x8


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/contextmenu/modifier/u;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public c()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/contextmenu/modifier/u;->a()Landroidx/compose/foundation/text/contextmenu/modifier/s;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/contextmenu/modifier/s;->yc()V

    .line 10
    :cond_0
    return-void
.end method

.method public g()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/contextmenu/modifier/u;->d()Landroidx/compose/foundation/text/contextmenu/modifier/s;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/contextmenu/modifier/s;->Dc()V

    .line 10
    :cond_0
    return-void
.end method
