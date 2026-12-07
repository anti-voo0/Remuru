.class public final Landroidx/compose/material3/nv$h;
.super Ljava/lang/Object;
.source "SearchBar.kt"

# interfaces
.implements Landroidx/compose/ui/window/v;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/nv;->M(Landroidx/compose/material3/xv;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/tt;FFLandroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "androidx/compose/material3/nv$h",
        "Landroidx/compose/ui/window/v;",
        "Landroidx/compose/ui/unit/t;",
        "anchorBounds",
        "Landroidx/compose/ui/unit/v;",
        "windowSize",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "popupContentSize",
        "Landroidx/compose/ui/unit/r;",
        "a",
        "(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J",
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


# instance fields
.field final synthetic a:Landroidx/compose/material3/xv;


# direct methods
.method constructor <init>(Landroidx/compose/material3/xv;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/nv$h;->a:Landroidx/compose/material3/xv;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/material3/nv$h;->a:Landroidx/compose/material3/xv;

    .line 3
    invoke-static {p1}, Landroidx/compose/material3/nv;->C0(Landroidx/compose/material3/xv;)Landroidx/compose/ui/unit/t;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->E()J

    .line 10
    move-result-wide p1

    .line 11
    return-wide p1
.end method
