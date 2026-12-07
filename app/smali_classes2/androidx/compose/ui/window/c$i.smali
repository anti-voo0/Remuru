.class final Landroidx/compose/ui/window/c$i;
.super Ljava/lang/Object;
.source "AndroidPopup.android.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/window/c;->a(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n\u00a2\u0006\u0004\u0008\u0006\u0010\u0007"
    }
    d2 = {
        "Landroidx/compose/ui/layout/h1;",
        "",
        "Landroidx/compose/ui/layout/e1;",
        "<unused var>",
        "Landroidx/compose/ui/unit/c;",
        "Landroidx/compose/ui/layout/g1;",
        "a",
        "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/ui/window/PopupLayout;

.field final synthetic b:Landroidx/compose/ui/unit/x;


# direct methods
.method constructor <init>(Landroidx/compose/ui/window/PopupLayout;Landroidx/compose/ui/unit/x;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/window/c$i;->a:Landroidx/compose/ui/window/PopupLayout;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/window/c$i;->b:Landroidx/compose/ui/unit/x;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/h1;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/e1;",
            ">;J)",
            "Landroidx/compose/ui/layout/g1;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p2, p0, Landroidx/compose/ui/window/c$i;->a:Landroidx/compose/ui/window/PopupLayout;

    .line 3
    iget-object p3, p0, Landroidx/compose/ui/window/c$i;->b:Landroidx/compose/ui/unit/x;

    .line 5
    invoke-virtual {p2, p3}, Landroidx/compose/ui/window/PopupLayout;->c0(Landroidx/compose/ui/unit/x;)V

    .line 8
    sget-object v4, Landroidx/compose/ui/window/c$i$a;->b:Landroidx/compose/ui/window/c$i$a;

    .line 10
    const/4 v5, 0x4

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    move-object v0, p1

    .line 16
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
