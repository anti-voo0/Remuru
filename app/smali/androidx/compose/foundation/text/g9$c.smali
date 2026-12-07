.class public final Landroidx/compose/foundation/text/g9$c;
.super Ljava/lang/Object;
.source "TextLinkScope.kt"

# interfaces
.implements Landroidx/compose/ui/graphics/j5;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/g9;->L(Landroidx/compose/ui/text/f$e;)Landroidx/compose/ui/graphics/j5;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\'\u0010\t\u001a\u00020\u00082\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "androidx/compose/foundation/text/g9$c",
        "Landroidx/compose/ui/graphics/j5;",
        "Lo0/n;",
        "size",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/graphics/y3;",
        "a",
        "(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;",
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


# instance fields
.field final synthetic b:Landroidx/compose/ui/graphics/d4;


# direct methods
.method constructor <init>(Landroidx/compose/ui/graphics/d4;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/g9$c;->b:Landroidx/compose/ui/graphics/d4;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;
    .locals 0

    .prologue
    .line 1
    new-instance p1, Landroidx/compose/ui/graphics/y3$a;

    .line 3
    iget-object p2, p0, Landroidx/compose/foundation/text/g9$c;->b:Landroidx/compose/ui/graphics/d4;

    .line 5
    invoke-direct {p1, p2}, Landroidx/compose/ui/graphics/y3$a;-><init>(Landroidx/compose/ui/graphics/d4;)V

    .line 8
    return-object p1
.end method
