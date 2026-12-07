.class public final Landroidx/compose/ui/draganddrop/g;
.super Ljava/lang/Object;
.source "DragAndDropNode.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDragAndDropNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNodeKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,493:1\n71#2:494\n65#2:495\n73#2:498\n69#2:499\n65#2:505\n69#2:508\n60#3:496\n70#3:500\n85#3:502\n90#3:504\n60#3:506\n70#3:509\n23#4:497\n23#4:507\n54#5:501\n59#5:503\n*S KotlinDebug\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNodeKt\n*L\n460#1:494\n460#1:495\n460#1:498\n460#1:499\n467#1:505\n467#1:508\n460#1:496\n460#1:500\n464#1:502\n465#1:504\n467#1:506\n467#1:509\n460#1:497\n467#1:507\n464#1:501\n465#1:503\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0001\u0010\u0002\u001a:\u0010\u000c\u001a\u00020\u00002!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0004\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\u0007\u0012\u0004\u0012\u00020\u00080\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a,\u0010\u0015\u001a\u00020\u00142\u001d\u0010\u0013\u001a\u0019\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000e\u00a2\u0006\u0002\u0008\u0012\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u001a8\u0010\u0018\u001a\u00020\u00172!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0004\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\u0007\u0012\u0004\u0012\u00020\u00080\u00032\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\u001a\u001b\u0010\u001a\u001a\u00020\u0011*\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001a\u001b\u0010\u001e\u001a\u00020\u0008*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001a1\u0010$\u001a\u00020\u0011\"\u0008\u0008\u0000\u0010!*\u00020 *\u00028\u00002\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\"0\u0003H\u0002\u00a2\u0006\u0004\u0008$\u0010%\u001a6\u0010\'\u001a\u0004\u0018\u00018\u0000\"\u0008\u0008\u0000\u0010!*\u00020 *\u00028\u00002\u0014\u0008\u0004\u0010&\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00080\u0003H\u0082\u0008\u00a2\u0006\u0004\u0008\'\u0010(\u00a8\u0006)"
    }
    d2 = {
        "Landroidx/compose/ui/draganddrop/e;",
        "a",
        "()Landroidx/compose/ui/draganddrop/e;",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/draganddrop/c;",
        "Lkotlin/ParameterName;",
        "name",
        "event",
        "",
        "shouldStartDragAndDrop",
        "Landroidx/compose/ui/draganddrop/j;",
        "target",
        "b",
        "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/draganddrop/j;)Landroidx/compose/ui/draganddrop/e;",
        "Lkotlin/Function2;",
        "Landroidx/compose/ui/draganddrop/i;",
        "Lo0/g;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "onStartTransfer",
        "Landroidx/compose/ui/draganddrop/h;",
        "c",
        "(Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/draganddrop/h;",
        "Landroidx/compose/ui/draganddrop/k;",
        "d",
        "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/draganddrop/j;)Landroidx/compose/ui/draganddrop/k;",
        "i",
        "(Landroidx/compose/ui/draganddrop/j;Landroidx/compose/ui/draganddrop/c;)V",
        "Landroidx/compose/ui/draganddrop/f;",
        "positionInRoot",
        "h",
        "(Landroidx/compose/ui/draganddrop/f;J)Z",
        "Landroidx/compose/ui/node/r2;",
        "T",
        "Landroidx/compose/ui/node/r2$a$a;",
        "block",
        "k",
        "(Landroidx/compose/ui/node/r2;Lkotlin/jvm/functions/Function1;)V",
        "predicate",
        "j",
        "(Landroidx/compose/ui/node/r2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/r2;",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nDragAndDropNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNodeKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,493:1\n71#2:494\n65#2:495\n73#2:498\n69#2:499\n65#2:505\n69#2:508\n60#3:496\n70#3:500\n85#3:502\n90#3:504\n60#3:506\n70#3:509\n23#4:497\n23#4:507\n54#5:501\n59#5:503\n*S KotlinDebug\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNodeKt\n*L\n460#1:494\n460#1:495\n460#1:498\n460#1:499\n467#1:505\n467#1:508\n460#1:496\n460#1:500\n464#1:502\n465#1:504\n467#1:506\n467#1:509\n460#1:497\n467#1:507\n464#1:501\n465#1:503\n*E\n"
    }
.end annotation


# direct methods
.method public static final a()Landroidx/compose/ui/draganddrop/e;
    .locals 3
    .annotation runtime Lkotlin/Deprecated;
        message = "Use DragAndDropSourceModifierNode instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "DragAndDropSourceModifierNode"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/draganddrop/f;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    invoke-direct {v0, v1, v1, v2, v1}, Landroidx/compose/ui/draganddrop/f;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    return-object v0
.end method

.method public static final b(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/draganddrop/j;)Landroidx/compose/ui/draganddrop/e;
    .locals 2
    .param p0    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/draganddrop/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/draganddrop/c;",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/ui/draganddrop/j;",
            ")",
            "Landroidx/compose/ui/draganddrop/e;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Use DragAndDropTargetModifierNode instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "DragAndDropTargetModifierNode"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/draganddrop/f;

    .line 3
    new-instance v1, Landroidx/compose/ui/draganddrop/g$a;

    .line 5
    invoke-direct {v1, p0, p1}, Landroidx/compose/ui/draganddrop/g$a;-><init>(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/draganddrop/j;)V

    .line 8
    const/4 p0, 0x1

    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {v0, p1, v1, p0, p1}, Landroidx/compose/ui/draganddrop/f;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 13
    return-object v0
.end method

.method public static final c(Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/draganddrop/h;
    .locals 3
    .param p0    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/draganddrop/i;",
            "-",
            "Lo0/g;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/ui/draganddrop/h;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/draganddrop/f;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    invoke-direct {v0, p0, v1, v2, v1}, Landroidx/compose/ui/draganddrop/f;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    return-object v0
.end method

.method public static final d(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/draganddrop/j;)Landroidx/compose/ui/draganddrop/k;
    .locals 2
    .param p0    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/draganddrop/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/draganddrop/c;",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/ui/draganddrop/j;",
            ")",
            "Landroidx/compose/ui/draganddrop/k;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/draganddrop/f;

    .line 3
    new-instance v1, Landroidx/compose/ui/draganddrop/g$b;

    .line 5
    invoke-direct {v1, p0, p1}, Landroidx/compose/ui/draganddrop/g$b;-><init>(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/draganddrop/j;)V

    .line 8
    const/4 p0, 0x1

    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {v0, p1, v1, p0, p1}, Landroidx/compose/ui/draganddrop/f;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 13
    return-object v0
.end method

.method public static final synthetic e(Landroidx/compose/ui/draganddrop/f;J)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/draganddrop/g;->h(Landroidx/compose/ui/draganddrop/f;J)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic f(Landroidx/compose/ui/draganddrop/j;Landroidx/compose/ui/draganddrop/c;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/draganddrop/g;->i(Landroidx/compose/ui/draganddrop/j;Landroidx/compose/ui/draganddrop/c;)V

    .line 4
    return-void
.end method

.method public static final synthetic g(Landroidx/compose/ui/node/r2;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/draganddrop/g;->k(Landroidx/compose/ui/node/r2;Lkotlin/jvm/functions/Function1;)V

    .line 4
    return-void
.end method

.method private static final h(Landroidx/compose/ui/draganddrop/f;J)Z
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 12
    return v1

    .line 13
    :cond_0
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->X()Landroidx/compose/ui/layout/j0;

    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroidx/compose/ui/node/m1;

    .line 23
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->z()Z

    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_1

    .line 29
    return v1

    .line 30
    :cond_1
    invoke-static {v0}, Landroidx/compose/ui/layout/k0;->h(Landroidx/compose/ui/layout/j0;)J

    .line 33
    move-result-wide v2

    .line 34
    const/16 v0, 0x20

    .line 36
    shr-long v4, v2, v0

    .line 38
    long-to-int v4, v4

    .line 39
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 42
    move-result v4

    .line 43
    const-wide v5, 0xffffffffL

    .line 48
    and-long/2addr v2, v5

    .line 49
    long-to-int v2, v2

    .line 50
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 53
    move-result v2

    .line 54
    invoke-virtual {p0}, Landroidx/compose/ui/draganddrop/f;->nc()J

    .line 57
    move-result-wide v7

    .line 58
    shr-long/2addr v7, v0

    .line 59
    long-to-int v3, v7

    .line 60
    int-to-float v3, v3

    .line 61
    add-float/2addr v3, v4

    .line 62
    invoke-virtual {p0}, Landroidx/compose/ui/draganddrop/f;->nc()J

    .line 65
    move-result-wide v7

    .line 66
    and-long/2addr v7, v5

    .line 67
    long-to-int p0, v7

    .line 68
    int-to-float p0, p0

    .line 69
    add-float/2addr p0, v2

    .line 70
    shr-long v7, p1, v0

    .line 72
    long-to-int v0, v7

    .line 73
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 76
    move-result v0

    .line 77
    cmpg-float v4, v4, v0

    .line 79
    if-gtz v4, :cond_2

    .line 81
    cmpg-float v0, v0, v3

    .line 83
    if-gtz v0, :cond_2

    .line 85
    and-long/2addr p1, v5

    .line 86
    long-to-int p1, p1

    .line 87
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 90
    move-result p1

    .line 91
    cmpg-float p2, v2, p1

    .line 93
    if-gtz p2, :cond_2

    .line 95
    cmpg-float p0, p1, p0

    .line 97
    if-gtz p0, :cond_2

    .line 99
    const/4 p0, 0x1

    .line 100
    return p0

    .line 101
    :cond_2
    return v1
.end method

.method private static final i(Landroidx/compose/ui/draganddrop/j;Landroidx/compose/ui/draganddrop/c;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/ui/draganddrop/j;->Y7(Landroidx/compose/ui/draganddrop/c;)V

    .line 4
    invoke-interface {p0, p1}, Landroidx/compose/ui/draganddrop/j;->u6(Landroidx/compose/ui/draganddrop/c;)V

    .line 7
    return-void
.end method

.method private static final j(Landroidx/compose/ui/node/r2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/r2;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Landroidx/compose/ui/node/r2;",
            ">(TT;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    new-instance v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 15
    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 18
    new-instance v1, Landroidx/compose/ui/draganddrop/g$c;

    .line 20
    invoke-direct {v1, p1, v0}, Landroidx/compose/ui/draganddrop/g$c;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/Ref$ObjectRef;)V

    .line 23
    invoke-static {p0, v1}, Landroidx/compose/ui/node/s2;->h(Landroidx/compose/ui/node/r2;Lkotlin/jvm/functions/Function1;)V

    .line 26
    iget-object p0, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 28
    check-cast p0, Landroidx/compose/ui/node/r2;

    .line 30
    return-object p0
.end method

.method private static final k(Landroidx/compose/ui/node/r2;Lkotlin/jvm/functions/Function1;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Landroidx/compose/ui/node/r2;",
            ">(TT;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;+",
            "Landroidx/compose/ui/node/r2$a$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/node/r2$a$a;->ContinueTraversal:Landroidx/compose/ui/node/r2$a$a;

    .line 7
    if-eq v0, v1, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/ui/node/s2;->h(Landroidx/compose/ui/node/r2;Lkotlin/jvm/functions/Function1;)V

    .line 13
    return-void
.end method
