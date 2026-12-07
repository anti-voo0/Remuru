.class public final Landroidx/compose/foundation/content/internal/h;
.super Ljava/lang/Object;
.source "ReceiveContentDragAndDropNode.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroidx/compose/foundation/content/internal/c;",
        "receiveContentConfiguration",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/draganddrop/c;",
        "",
        "dragAndDropRequestPermission",
        "Landroidx/compose/ui/draganddrop/k;",
        "b",
        "(Landroidx/compose/foundation/content/internal/c;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/draganddrop/k;",
        "Lv/h;",
        "d",
        "(Landroidx/compose/ui/draganddrop/c;)Lv/h;",
        "foundation"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static synthetic a(Landroidx/compose/ui/draganddrop/c;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static final b(Landroidx/compose/foundation/content/internal/c;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/draganddrop/k;
    .locals 2
    .param p0    # Landroidx/compose/foundation/content/internal/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/content/internal/c;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/draganddrop/c;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/ui/draganddrop/k;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/content/internal/g;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/foundation/content/internal/h$a;

    .line 8
    invoke-direct {v1, p0, p1}, Landroidx/compose/foundation/content/internal/h$a;-><init>(Landroidx/compose/foundation/content/internal/c;Lkotlin/jvm/functions/Function1;)V

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/draganddrop/g;->d(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/draganddrop/j;)Landroidx/compose/ui/draganddrop/k;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private static final c(Landroidx/compose/ui/draganddrop/c;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static final d(Landroidx/compose/ui/draganddrop/c;)Lv/h;
    .locals 7
    .param p0    # Landroidx/compose/ui/draganddrop/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/draganddrop/c;->a()Landroid/view/DragEvent;

    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Lv/h;

    .line 7
    invoke-virtual {p0}, Landroid/view/DragEvent;->getClipData()Landroid/content/ClipData;

    .line 10
    move-result-object v1

    .line 11
    move-object v2, v1

    .line 12
    new-instance v1, Landroidx/compose/ui/platform/f1;

    .line 14
    invoke-direct {v1, v2}, Landroidx/compose/ui/platform/f1;-><init>(Landroid/content/ClipData;)V

    .line 17
    invoke-virtual {p0}, Landroid/view/DragEvent;->getClipDescription()Landroid/content/ClipDescription;

    .line 20
    move-result-object p0

    .line 21
    new-instance v2, Landroidx/compose/ui/platform/g1;

    .line 23
    invoke-direct {v2, p0}, Landroidx/compose/ui/platform/g1;-><init>(Landroid/content/ClipDescription;)V

    .line 26
    sget-object p0, Lv/h$a;->b:Lv/h$a$a;

    .line 28
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    invoke-static {}, Lv/h$a;->b()I

    .line 34
    move-result v3

    .line 35
    const/16 v5, 0x8

    .line 37
    const/4 v6, 0x0

    .line 38
    const/4 v4, 0x0

    .line 39
    invoke-direct/range {v0 .. v6}, Lv/h;-><init>(Landroidx/compose/ui/platform/f1;Landroidx/compose/ui/platform/g1;ILv/b;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 42
    return-object v0
.end method
