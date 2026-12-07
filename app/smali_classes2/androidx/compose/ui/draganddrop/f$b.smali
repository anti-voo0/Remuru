.class final Landroidx/compose/ui/draganddrop/f$b;
.super Lkotlin/jvm/internal/Lambda;
.source "DragAndDropNode.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/draganddrop/f;->G8(Landroidx/compose/ui/draganddrop/c;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/draganddrop/f;",
        "Landroidx/compose/ui/node/r2$a$a;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDragAndDropNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode$acceptDragAndDropTransfer$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,493:1\n57#2,4:494\n*S KotlinDebug\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode$acceptDragAndDropTransfer$1\n*L\n337#1:494,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroidx/compose/ui/draganddrop/f;",
        "currentNode",
        "Landroidx/compose/ui/node/r2$a$a;",
        "d",
        "(Landroidx/compose/ui/draganddrop/f;)Landroidx/compose/ui/node/r2$a$a;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nDragAndDropNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode$acceptDragAndDropTransfer$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,493:1\n57#2,4:494\n*S KotlinDebug\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode$acceptDragAndDropTransfer$1\n*L\n337#1:494,4\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/draganddrop/c;

.field final synthetic c:Landroidx/compose/ui/draganddrop/f;

.field final synthetic d:Lkotlin/jvm/internal/Ref$BooleanRef;


# direct methods
.method constructor <init>(Landroidx/compose/ui/draganddrop/c;Landroidx/compose/ui/draganddrop/f;Lkotlin/jvm/internal/Ref$BooleanRef;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/draganddrop/f$b;->b:Landroidx/compose/ui/draganddrop/c;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/draganddrop/f$b;->c:Landroidx/compose/ui/draganddrop/f;

    .line 5
    iput-object p3, p0, Landroidx/compose/ui/draganddrop/f$b;->d:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 11
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/draganddrop/f;)Landroidx/compose/ui/node/r2$a$a;
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    sget-object p1, Landroidx/compose/ui/node/r2$a$a;->SkipSubtreeAndContinueTraversal:Landroidx/compose/ui/node/r2$a$a;

    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-static {p1}, Landroidx/compose/ui/draganddrop/f;->jc(Landroidx/compose/ui/draganddrop/f;)Landroidx/compose/ui/draganddrop/j;

    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const-string v0, "DragAndDropTarget self reference must be null at the start of a drag and drop session"

    .line 19
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 22
    :goto_0
    invoke-static {p1}, Landroidx/compose/ui/draganddrop/f;->hc(Landroidx/compose/ui/draganddrop/f;)Lkotlin/jvm/functions/Function1;

    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_2

    .line 28
    iget-object v1, p0, Landroidx/compose/ui/draganddrop/f$b;->b:Landroidx/compose/ui/draganddrop/c;

    .line 30
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Landroidx/compose/ui/draganddrop/j;

    .line 36
    goto :goto_1

    .line 37
    :cond_2
    const/4 v0, 0x0

    .line 38
    :goto_1
    invoke-static {p1, v0}, Landroidx/compose/ui/draganddrop/f;->lc(Landroidx/compose/ui/draganddrop/f;Landroidx/compose/ui/draganddrop/j;)V

    .line 41
    invoke-static {p1}, Landroidx/compose/ui/draganddrop/f;->jc(Landroidx/compose/ui/draganddrop/f;)Landroidx/compose/ui/draganddrop/j;

    .line 44
    move-result-object v0

    .line 45
    const/4 v1, 0x0

    .line 46
    const/4 v2, 0x1

    .line 47
    if-eqz v0, :cond_3

    .line 49
    move v0, v2

    .line 50
    goto :goto_2

    .line 51
    :cond_3
    move v0, v1

    .line 52
    :goto_2
    if-eqz v0, :cond_4

    .line 54
    iget-object v3, p0, Landroidx/compose/ui/draganddrop/f$b;->c:Landroidx/compose/ui/draganddrop/f;

    .line 56
    invoke-static {v3}, Landroidx/compose/ui/draganddrop/f;->gc(Landroidx/compose/ui/draganddrop/f;)Landroidx/compose/ui/draganddrop/d;

    .line 59
    move-result-object v3

    .line 60
    check-cast v3, Landroidx/compose/ui/draganddrop/a;

    .line 62
    invoke-virtual {v3, p1}, Landroidx/compose/ui/draganddrop/a;->m0(Landroidx/compose/ui/draganddrop/j;)V

    .line 65
    :cond_4
    iget-object p1, p0, Landroidx/compose/ui/draganddrop/f$b;->d:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 67
    iget-boolean v3, p1, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 69
    if-nez v3, :cond_5

    .line 71
    if-eqz v0, :cond_6

    .line 73
    :cond_5
    move v1, v2

    .line 74
    :cond_6
    iput-boolean v1, p1, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 76
    sget-object p1, Landroidx/compose/ui/node/r2$a$a;->ContinueTraversal:Landroidx/compose/ui/node/r2$a$a;

    .line 78
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/draganddrop/f;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/draganddrop/f$b;->d(Landroidx/compose/ui/draganddrop/f;)Landroidx/compose/ui/node/r2$a$a;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
