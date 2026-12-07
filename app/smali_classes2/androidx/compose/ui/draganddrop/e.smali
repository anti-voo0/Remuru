.class public interface abstract Landroidx/compose/ui/draganddrop/e;
.super Ljava/lang/Object;
.source "DragAndDropNode.kt"

# interfaces
.implements Landroidx/compose/ui/node/j;
.implements Landroidx/compose/ui/draganddrop/j;


# annotations
.annotation runtime Lkotlin/Deprecated;
    message = "This interface is deprecated in favor to DragAndDropSourceModifierNode and DragAndDropTargetModifierNode"
    replaceWith = .subannotation Lkotlin/ReplaceWith;
        expression = "DragAndDropSourceModifierNode"
        imports = {}
    .end subannotation
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0008g\u0018\u00002\u00020\u00012\u00020\u0002J8\u0010\u000c\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\t0\u0007\u00a2\u0006\u0002\u0008\nH\'\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH&\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u0013\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/draganddrop/e;",
        "Landroidx/compose/ui/node/j;",
        "Landroidx/compose/ui/draganddrop/j;",
        "Landroidx/compose/ui/draganddrop/l;",
        "transferData",
        "Lo0/n;",
        "decorationSize",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "drawDragDecoration",
        "j9",
        "(Landroidx/compose/ui/draganddrop/l;JLkotlin/jvm/functions/Function1;)V",
        "Landroidx/compose/ui/draganddrop/c;",
        "startEvent",
        "",
        "G8",
        "(Landroidx/compose/ui/draganddrop/c;)Z",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# virtual methods
.method public abstract G8(Landroidx/compose/ui/draganddrop/c;)Z
    .param p1    # Landroidx/compose/ui/draganddrop/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract j9(Landroidx/compose/ui/draganddrop/l;JLkotlin/jvm/functions/Function1;)V
    .param p1    # Landroidx/compose/ui/draganddrop/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/draganddrop/l;",
            "J",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/drawscope/f;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Use DragAndDropSourceModifierNode.requestDragAndDropTransfer instead"
    .end annotation
.end method
