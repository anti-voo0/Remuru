.class public final Landroidx/compose/ui/draganddrop/a;
.super Ljava/lang/Object;
.source "AndroidDragAndDropManager.android.kt"

# interfaces
.implements Landroid/view/View$OnDragListener;
.implements Landroidx/compose/ui/draganddrop/d;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidDragAndDropManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDragAndDropManager.android.kt\nandroidx/compose/ui/draganddrop/AndroidDragAndDropManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,121:1\n1#2:122\n1869#3,2:123\n*S KotlinDebug\n*F\n+ 1 AndroidDragAndDropManager.android.kt\nandroidx/compose/ui/draganddrop/AndroidDragAndDropManager\n*L\n86#1:123,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002Be\u0012\\\u0010\u0010\u001aX\u0012\u0013\u0012\u00110\u0004\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\u0007\u0012\u0013\u0012\u00110\u0008\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\t\u0012$\u0012\"\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000c0\n\u00a2\u0006\u0002\u0008\r\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\u000e\u0012\u0004\u0012\u00020\u000f0\u0003\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u000c2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000c2\u0006\u0010 \u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u0017\u0010#\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008#\u0010$Rj\u0010\u0010\u001aX\u0012\u0013\u0012\u00110\u0004\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\u0007\u0012\u0013\u0012\u00110\u0008\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\t\u0012$\u0012\"\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000c0\n\u00a2\u0006\u0002\u0008\r\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\u000e\u0012\u0004\u0012\u00020\u000f0\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010&R\u0014\u0010)\u001a\u00020\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(R\u001a\u0010-\u001a\u0008\u0012\u0004\u0012\u00020\u001f0*8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010,R\u001a\u00102\u001a\u00020.8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008/\u00100\u001a\u0004\u0008\'\u00101R\u0014\u00105\u001a\u00020\u000f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00083\u00104\u00a8\u00066"
    }
    d2 = {
        "Landroidx/compose/ui/draganddrop/a;",
        "Landroid/view/View$OnDragListener;",
        "Landroidx/compose/ui/draganddrop/d;",
        "Lkotlin/Function3;",
        "Landroidx/compose/ui/draganddrop/l;",
        "Lkotlin/ParameterName;",
        "name",
        "transferData",
        "Lo0/n;",
        "decorationSize",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "drawDragDecoration",
        "",
        "startDrag",
        "<init>",
        "(Lkotlin/jvm/functions/Function3;)V",
        "Landroidx/compose/ui/draganddrop/f;",
        "node",
        "Lo0/g;",
        "offset",
        "n0",
        "(Landroidx/compose/ui/draganddrop/f;J)V",
        "Landroid/view/View;",
        "view",
        "Landroid/view/DragEvent;",
        "event",
        "onDrag",
        "(Landroid/view/View;Landroid/view/DragEvent;)Z",
        "Landroidx/compose/ui/draganddrop/j;",
        "target",
        "m0",
        "(Landroidx/compose/ui/draganddrop/j;)V",
        "o0",
        "(Landroidx/compose/ui/draganddrop/j;)Z",
        "a",
        "Lkotlin/jvm/functions/Function3;",
        "b",
        "Landroidx/compose/ui/draganddrop/f;",
        "rootDragAndDropNode",
        "Landroidx/collection/d;",
        "c",
        "Landroidx/collection/d;",
        "interestedTargets",
        "Landroidx/compose/ui/g0;",
        "d",
        "Landroidx/compose/ui/g0;",
        "()Landroidx/compose/ui/g0;",
        "modifier",
        "l0",
        "()Z",
        "isRequestDragAndDropTransferRequired",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAndroidDragAndDropManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDragAndDropManager.android.kt\nandroidx/compose/ui/draganddrop/AndroidDragAndDropManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,121:1\n1#2:122\n1869#3,2:123\n*S KotlinDebug\n*F\n+ 1 AndroidDragAndDropManager.android.kt\nandroidx/compose/ui/draganddrop/AndroidDragAndDropManager\n*L\n86#1:123,2\n*E\n"
    }
.end annotation


# static fields
.field public static final e:I = 0x8


# instance fields
.field private final a:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/ui/draganddrop/l;",
            "Lo0/n;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/drawscope/f;",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/ui/draganddrop/f;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/collection/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/d<",
            "Landroidx/compose/ui/draganddrop/j;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/ui/g0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function3;)V
    .locals 3
    .param p1    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/ui/draganddrop/l;",
            "-",
            "Lo0/n;",
            "-",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/drawscope/f;",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/draganddrop/a;->a:Lkotlin/jvm/functions/Function3;

    .line 6
    new-instance p1, Landroidx/compose/ui/draganddrop/f;

    .line 8
    const/4 v0, 0x3

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {p1, v1, v1, v0, v1}, Landroidx/compose/ui/draganddrop/f;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 13
    iput-object p1, p0, Landroidx/compose/ui/draganddrop/a;->b:Landroidx/compose/ui/draganddrop/f;

    .line 15
    new-instance p1, Landroidx/collection/d;

    .line 17
    const/4 v0, 0x0

    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-direct {p1, v0, v2, v1}, Landroidx/collection/d;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 22
    iput-object p1, p0, Landroidx/compose/ui/draganddrop/a;->c:Landroidx/collection/d;

    .line 24
    new-instance p1, Landroidx/compose/ui/draganddrop/a$a;

    .line 26
    invoke-direct {p1, p0}, Landroidx/compose/ui/draganddrop/a$a;-><init>(Landroidx/compose/ui/draganddrop/a;)V

    .line 29
    iput-object p1, p0, Landroidx/compose/ui/draganddrop/a;->d:Landroidx/compose/ui/g0;

    .line 31
    return-void
.end method

.method public static final synthetic a(Landroidx/compose/ui/draganddrop/a;)Landroidx/compose/ui/draganddrop/f;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/draganddrop/a;->b:Landroidx/compose/ui/draganddrop/f;

    .line 3
    return-object p0
.end method

.method public static final synthetic c(Landroidx/compose/ui/draganddrop/a;)Lkotlin/jvm/functions/Function3;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/draganddrop/a;->a:Lkotlin/jvm/functions/Function3;

    .line 3
    return-object p0
.end method


# virtual methods
.method public b()Landroidx/compose/ui/g0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draganddrop/a;->d:Landroidx/compose/ui/g0;

    .line 3
    return-object v0
.end method

.method public l0()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public m0(Landroidx/compose/ui/draganddrop/j;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/draganddrop/j;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draganddrop/a;->c:Landroidx/collection/d;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/d;->add(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method public n0(Landroidx/compose/ui/draganddrop/f;J)V
    .locals 3
    .param p1    # Landroidx/compose/ui/draganddrop/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$BooleanRef;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/ui/draganddrop/a$c;

    .line 8
    invoke-direct {v1, v0, p0}, Landroidx/compose/ui/draganddrop/a$c;-><init>(Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/compose/ui/draganddrop/a;)V

    .line 11
    new-instance v2, Landroidx/compose/ui/draganddrop/a$b;

    .line 13
    invoke-direct {v2, v0}, Landroidx/compose/ui/draganddrop/a$b;-><init>(Lkotlin/jvm/internal/Ref$BooleanRef;)V

    .line 16
    invoke-virtual {p1, v1, p2, p3, v2}, Landroidx/compose/ui/draganddrop/f;->qc(Landroidx/compose/ui/draganddrop/i;JLkotlin/jvm/functions/Function0;)V

    .line 19
    return-void
.end method

.method public o0(Landroidx/compose/ui/draganddrop/j;)Z
    .locals 1
    .param p1    # Landroidx/compose/ui/draganddrop/j;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draganddrop/a;->c:Landroidx/collection/d;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/d;->contains(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public onDrag(Landroid/view/View;Landroid/view/DragEvent;)Z
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/view/DragEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance p1, Landroidx/compose/ui/draganddrop/c;

    .line 3
    invoke-direct {p1, p2}, Landroidx/compose/ui/draganddrop/c;-><init>(Landroid/view/DragEvent;)V

    .line 6
    invoke-virtual {p2}, Landroid/view/DragEvent;->getAction()I

    .line 9
    move-result p2

    .line 10
    const/4 v0, 0x0

    .line 11
    packed-switch p2, :pswitch_data_0

    .line 14
    return v0

    .line 15
    :pswitch_0
    iget-object p2, p0, Landroidx/compose/ui/draganddrop/a;->b:Landroidx/compose/ui/draganddrop/f;

    .line 17
    invoke-virtual {p2, p1}, Landroidx/compose/ui/draganddrop/f;->w1(Landroidx/compose/ui/draganddrop/c;)V

    .line 20
    return v0

    .line 21
    :pswitch_1
    iget-object p2, p0, Landroidx/compose/ui/draganddrop/a;->b:Landroidx/compose/ui/draganddrop/f;

    .line 23
    invoke-virtual {p2, p1}, Landroidx/compose/ui/draganddrop/f;->Y7(Landroidx/compose/ui/draganddrop/c;)V

    .line 26
    return v0

    .line 27
    :pswitch_2
    iget-object p2, p0, Landroidx/compose/ui/draganddrop/a;->b:Landroidx/compose/ui/draganddrop/f;

    .line 29
    invoke-virtual {p2, p1}, Landroidx/compose/ui/draganddrop/f;->g6(Landroidx/compose/ui/draganddrop/c;)V

    .line 32
    iget-object p1, p0, Landroidx/compose/ui/draganddrop/a;->c:Landroidx/collection/d;

    .line 34
    invoke-virtual {p1}, Landroidx/collection/d;->clear()V

    .line 37
    return v0

    .line 38
    :pswitch_3
    iget-object p2, p0, Landroidx/compose/ui/draganddrop/a;->b:Landroidx/compose/ui/draganddrop/f;

    .line 40
    invoke-virtual {p2, p1}, Landroidx/compose/ui/draganddrop/f;->m3(Landroidx/compose/ui/draganddrop/c;)Z

    .line 43
    move-result p1

    .line 44
    return p1

    .line 45
    :pswitch_4
    iget-object p2, p0, Landroidx/compose/ui/draganddrop/a;->b:Landroidx/compose/ui/draganddrop/f;

    .line 47
    invoke-virtual {p2, p1}, Landroidx/compose/ui/draganddrop/f;->u6(Landroidx/compose/ui/draganddrop/c;)V

    .line 50
    return v0

    .line 51
    :pswitch_5
    iget-object p2, p0, Landroidx/compose/ui/draganddrop/a;->b:Landroidx/compose/ui/draganddrop/f;

    .line 53
    invoke-virtual {p2, p1}, Landroidx/compose/ui/draganddrop/f;->G8(Landroidx/compose/ui/draganddrop/c;)Z

    .line 56
    move-result p2

    .line 57
    iget-object v0, p0, Landroidx/compose/ui/draganddrop/a;->c:Landroidx/collection/d;

    .line 59
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 62
    move-result-object v0

    .line 63
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_0

    .line 69
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 72
    move-result-object v1

    .line 73
    check-cast v1, Landroidx/compose/ui/draganddrop/j;

    .line 75
    invoke-interface {v1, p1}, Landroidx/compose/ui/draganddrop/j;->F0(Landroidx/compose/ui/draganddrop/c;)V

    .line 78
    goto :goto_0

    .line 79
    :cond_0
    return p2

    .line 11
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
