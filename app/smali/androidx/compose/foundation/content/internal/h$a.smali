.class public final Landroidx/compose/foundation/content/internal/h$a;
.super Ljava/lang/Object;
.source "ReceiveContentDragAndDropNode.android.kt"

# interfaces
.implements Landroidx/compose/ui/draganddrop/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/content/internal/h;->b(Landroidx/compose/foundation/content/internal/c;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/draganddrop/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0006J\u0017\u0010\u0008\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\t\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "androidx/compose/foundation/content/internal/h$a",
        "Landroidx/compose/ui/draganddrop/j;",
        "Landroidx/compose/ui/draganddrop/c;",
        "event",
        "",
        "F0",
        "(Landroidx/compose/ui/draganddrop/c;)V",
        "g6",
        "Y7",
        "w1",
        "",
        "m3",
        "(Landroidx/compose/ui/draganddrop/c;)Z",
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
.field final synthetic a:Landroidx/compose/foundation/content/internal/c;

.field final synthetic b:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/draganddrop/c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/foundation/content/internal/c;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/content/internal/c;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/draganddrop/c;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/content/internal/h$a;->a:Landroidx/compose/foundation/content/internal/c;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/content/internal/h$a;->b:Lkotlin/jvm/functions/Function1;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public F0(Landroidx/compose/ui/draganddrop/c;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/foundation/content/internal/h$a;->a:Landroidx/compose/foundation/content/internal/c;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/foundation/content/internal/c;->a()Lv/e;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Lv/e;->b()V

    .line 10
    return-void
.end method

.method public Y7(Landroidx/compose/ui/draganddrop/c;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/foundation/content/internal/h$a;->a:Landroidx/compose/foundation/content/internal/c;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/foundation/content/internal/c;->a()Lv/e;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Lv/e;->a()V

    .line 10
    return-void
.end method

.method public g6(Landroidx/compose/ui/draganddrop/c;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/foundation/content/internal/h$a;->a:Landroidx/compose/foundation/content/internal/c;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/foundation/content/internal/c;->a()Lv/e;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Lv/e;->d()V

    .line 10
    return-void
.end method

.method public m3(Landroidx/compose/ui/draganddrop/c;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/content/internal/h$a;->b:Lkotlin/jvm/functions/Function1;

    .line 3
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-static {p1}, Landroidx/compose/foundation/content/internal/h;->d(Landroidx/compose/ui/draganddrop/c;)Lv/h;

    .line 9
    move-result-object p1

    .line 10
    iget-object v0, p0, Landroidx/compose/foundation/content/internal/h$a;->a:Landroidx/compose/foundation/content/internal/c;

    .line 12
    invoke-virtual {v0}, Landroidx/compose/foundation/content/internal/c;->a()Lv/e;

    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0, p1}, Lv/e;->c(Lv/h;)Lv/h;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 23
    move-result p1

    .line 24
    xor-int/lit8 p1, p1, 0x1

    .line 26
    return p1
.end method

.method public w1(Landroidx/compose/ui/draganddrop/c;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/foundation/content/internal/h$a;->a:Landroidx/compose/foundation/content/internal/c;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/foundation/content/internal/c;->a()Lv/e;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Lv/e;->e()V

    .line 10
    return-void
.end method
