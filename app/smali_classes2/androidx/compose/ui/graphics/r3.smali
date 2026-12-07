.class public final Landroidx/compose/ui/graphics/r3;
.super Ljava/lang/Object;
.source "IntervalTree.kt"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/graphics/r3$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nIntervalTree.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntervalTree.kt\nandroidx/compose/ui/graphics/IntervalTree\n*L\n1#1,381:1\n153#1,16:382\n153#1,16:398\n153#1,16:414\n*S KotlinDebug\n*F\n+ 1 IntervalTree.kt\nandroidx/compose/ui/graphics/IntervalTree\n*L\n111#1:382,16\n138#1:398,16\n146#1:414,16\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010!\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010(\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u00020\u0002:\u00011B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J!\u0010\u0008\u001a\u00020\u00072\u0010\u0010\u0006\u001a\u000c0\u0005R\u0008\u0012\u0004\u0012\u00028\u00000\u0000H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ!\u0010\u000b\u001a\u00020\u00072\u0010\u0010\n\u001a\u000c0\u0005R\u0008\u0012\u0004\u0012\u00028\u00000\u0000H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\tJ!\u0010\u000c\u001a\u00020\u00072\u0010\u0010\n\u001a\u000c0\u0005R\u0008\u0012\u0004\u0012\u00028\u00000\u0000H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\tJ!\u0010\r\u001a\u00020\u00072\u0010\u0010\n\u001a\u000c0\u0005R\u0008\u0012\u0004\u0012\u00028\u00000\u0000H\u0002\u00a2\u0006\u0004\u0008\r\u0010\tJ\r\u0010\u000e\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\u0004J!\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00122\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J%\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00122\u0006\u0010\u0015\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J=\u0010\u001b\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00120\u00192\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000f2\u0014\u0008\u0002\u0010\u001a\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00120\u0019\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJA\u0010\u001d\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00120\u00192\u0006\u0010\u0015\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u00102\u0014\u0008\u0002\u0010\u001a\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00120\u0019\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ8\u0010!\u001a\u00020\u00072\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000f2\u0018\u0010 \u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0012\u0012\u0004\u0012\u00020\u00070\u001fH\u0080\u0008\u00a2\u0006\u0004\u0008!\u0010\"J<\u0010#\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u00102\u0018\u0010 \u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0012\u0012\u0004\u0012\u00020\u00070\u001fH\u0080\u0008\u00a2\u0006\u0004\u0008#\u0010$J\u0018\u0010\'\u001a\u00020&2\u0006\u0010%\u001a\u00020\u0010H\u0086\u0002\u00a2\u0006\u0004\u0008\'\u0010(J\u001e\u0010)\u001a\u00020&2\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000fH\u0086\u0002\u00a2\u0006\u0004\u0008)\u0010*J\u001c\u0010,\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00120+H\u0086\u0002\u00a2\u0006\u0004\u0008,\u0010-J\u001e\u0010.\u001a\u00020\u00072\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0012H\u0086\u0002\u00a2\u0006\u0004\u0008.\u0010/J\'\u00101\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00102\u0008\u00100\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\u0004\u00081\u00102R\u001e\u00104\u001a\u000c0\u0005R\u0008\u0012\u0004\u0012\u00028\u00000\u00008\u0000X\u0081\u0004\u00a2\u0006\u0006\n\u0004\u00081\u00103R \u00105\u001a\u000c0\u0005R\u0008\u0012\u0004\u0012\u00028\u00000\u00008\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000e\u00103R8\u00109\u001a&\u0012\u000e\u0012\u000c0\u0005R\u0008\u0012\u0004\u0012\u00028\u00000\u000006j\u0012\u0012\u000e\u0012\u000c0\u0005R\u0008\u0012\u0004\u0012\u00028\u00000\u0000`78\u0000X\u0081\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u00108\u00a8\u0006:"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/r3;",
        "T",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/graphics/r3$a;",
        "target",
        "",
        "q",
        "(Landroidx/compose/ui/graphics/r3$a;)V",
        "node",
        "r",
        "s",
        "t",
        "b",
        "Lkotlin/ranges/ClosedFloatingPointRange;",
        "",
        "interval",
        "Landroidx/compose/ui/graphics/q3;",
        "f",
        "(Lkotlin/ranges/ClosedFloatingPointRange;)Landroidx/compose/ui/graphics/q3;",
        "start",
        "end",
        "e",
        "(FF)Landroidx/compose/ui/graphics/q3;",
        "",
        "results",
        "i",
        "(Lkotlin/ranges/ClosedFloatingPointRange;Ljava/util/List;)Ljava/util/List;",
        "h",
        "(FFLjava/util/List;)Ljava/util/List;",
        "Lkotlin/Function1;",
        "block",
        "m",
        "(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function1;)V",
        "l",
        "(FFLkotlin/jvm/functions/Function1;)V",
        "value",
        "",
        "c",
        "(F)Z",
        "d",
        "(Lkotlin/ranges/ClosedFloatingPointRange;)Z",
        "",
        "o",
        "()Ljava/util/Iterator;",
        "p",
        "(Landroidx/compose/ui/graphics/q3;)V",
        "data",
        "a",
        "(FFLjava/lang/Object;)V",
        "Landroidx/compose/ui/graphics/r3$a;",
        "terminator",
        "root",
        "Ljava/util/ArrayList;",
        "Lkotlin/collections/ArrayList;",
        "Ljava/util/ArrayList;",
        "stack",
        "ui-graphics"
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
        "SMAP\nIntervalTree.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntervalTree.kt\nandroidx/compose/ui/graphics/IntervalTree\n*L\n1#1,381:1\n153#1,16:382\n153#1,16:398\n153#1,16:414\n*S KotlinDebug\n*F\n+ 1 IntervalTree.kt\nandroidx/compose/ui/graphics/IntervalTree\n*L\n111#1:382,16\n138#1:398,16\n146#1:414,16\n*E\n"
    }
.end annotation


# static fields
.field public static final d:I = 0x8


# instance fields
.field public final a:Landroidx/compose/ui/graphics/r3$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/ui/graphics/r3<",
            "TT;>.a;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public b:Landroidx/compose/ui/graphics/r3$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/ui/graphics/r3<",
            "TT;>.a;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public final c:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/compose/ui/graphics/r3<",
            "TT;>.a;>;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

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

.method public constructor <init>()V
    .locals 6

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/compose/ui/graphics/r3$a;

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x1

    .line 8
    const v2, 0x7f7fffff    # Float.MAX_VALUE

    .line 11
    const/4 v3, 0x1

    .line 12
    move-object v1, p0

    .line 13
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/graphics/r3$a;-><init>(Landroidx/compose/ui/graphics/r3;FFLjava/lang/Object;I)V

    .line 16
    iput-object v0, v1, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 18
    iput-object v0, v1, Landroidx/compose/ui/graphics/r3;->b:Landroidx/compose/ui/graphics/r3$a;

    .line 20
    new-instance v0, Ljava/util/ArrayList;

    .line 22
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 25
    iput-object v0, v1, Landroidx/compose/ui/graphics/r3;->c:Ljava/util/ArrayList;

    .line 27
    return-void
.end method

.method public static synthetic g(Landroidx/compose/ui/graphics/r3;FFILjava/lang/Object;)Landroidx/compose/ui/graphics/q3;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    move p2, p1

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/graphics/r3;->e(FF)Landroidx/compose/ui/graphics/q3;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static synthetic j(Landroidx/compose/ui/graphics/r3;FFLjava/util/List;ILjava/lang/Object;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 3
    if-eqz p5, :cond_0

    .line 5
    move p2, p1

    .line 6
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 8
    if-eqz p4, :cond_1

    .line 10
    new-instance p3, Ljava/util/ArrayList;

    .line 12
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 15
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/ui/graphics/r3;->h(FFLjava/util/List;)Ljava/util/List;

    .line 18
    return-object p3
.end method

.method public static synthetic k(Landroidx/compose/ui/graphics/r3;Lkotlin/ranges/ClosedFloatingPointRange;Ljava/util/List;ILjava/lang/Object;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    new-instance p2, Ljava/util/ArrayList;

    .line 7
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 10
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/graphics/r3;->i(Lkotlin/ranges/ClosedFloatingPointRange;Ljava/util/List;)Ljava/util/List;

    .line 13
    return-object p2
.end method

.method public static synthetic n(Landroidx/compose/ui/graphics/r3;FFLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 2

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 3
    if-eqz p4, :cond_0

    .line 5
    move p2, p1

    .line 6
    :cond_0
    iget-object p4, p0, Landroidx/compose/ui/graphics/r3;->b:Landroidx/compose/ui/graphics/r3$a;

    .line 8
    iget-object p5, p0, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 10
    if-eq p4, p5, :cond_5

    .line 12
    iget-object p5, p0, Landroidx/compose/ui/graphics/r3;->c:Ljava/util/ArrayList;

    .line 14
    invoke-virtual {p5, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 17
    :cond_1
    :goto_0
    invoke-virtual {p5}, Ljava/util/ArrayList;->size()I

    .line 20
    move-result p4

    .line 21
    if-lez p4, :cond_4

    .line 23
    invoke-virtual {p5}, Ljava/util/ArrayList;->size()I

    .line 26
    move-result p4

    .line 27
    add-int/lit8 p4, p4, -0x1

    .line 29
    invoke-virtual {p5, p4}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 32
    move-result-object p4

    .line 33
    check-cast p4, Landroidx/compose/ui/graphics/r3$a;

    .line 35
    invoke-virtual {p4, p1, p2}, Landroidx/compose/ui/graphics/q3;->e(FF)Z

    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 41
    invoke-interface {p3, p4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    :cond_2
    invoke-virtual {p4}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 47
    move-result-object v0

    .line 48
    iget-object v1, p0, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 50
    if-eq v0, v1, :cond_3

    .line 52
    invoke-virtual {p4}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->i()F

    .line 59
    move-result v0

    .line 60
    cmpl-float v0, v0, p1

    .line 62
    if-ltz v0, :cond_3

    .line 64
    invoke-virtual {p4}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {p5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 71
    :cond_3
    invoke-virtual {p4}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 74
    move-result-object v0

    .line 75
    iget-object v1, p0, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 77
    if-eq v0, v1, :cond_1

    .line 79
    invoke-virtual {p4}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->j()F

    .line 86
    move-result v0

    .line 87
    cmpg-float v0, v0, p2

    .line 89
    if-gtz v0, :cond_1

    .line 91
    invoke-virtual {p4}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 94
    move-result-object p4

    .line 95
    invoke-virtual {p5, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 98
    goto :goto_0

    .line 99
    :cond_4
    invoke-virtual {p5}, Ljava/util/ArrayList;->clear()V

    .line 102
    :cond_5
    return-void
.end method

.method private final q(Landroidx/compose/ui/graphics/r3$a;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/graphics/r3<",
            "TT;>.a;)V"
        }
    .end annotation

    .prologue
    .line 1
    :goto_0
    iget-object v0, p0, Landroidx/compose/ui/graphics/r3;->b:Landroidx/compose/ui/graphics/r3$a;

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq p1, v0, :cond_5

    .line 6
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->k()Landroidx/compose/ui/graphics/r3$a;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->g()I

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_5

    .line 16
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->k()Landroidx/compose/ui/graphics/r3$a;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->k()Landroidx/compose/ui/graphics/r3$a;

    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->k()Landroidx/compose/ui/graphics/r3$a;

    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 31
    move-result-object v3

    .line 32
    const/4 v4, 0x0

    .line 33
    if-ne v2, v3, :cond_2

    .line 35
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/r3$a;->g()I

    .line 42
    move-result v3

    .line 43
    if-nez v3, :cond_0

    .line 45
    invoke-virtual {v2, v1}, Landroidx/compose/ui/graphics/r3$a;->o(I)V

    .line 48
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->k()Landroidx/compose/ui/graphics/r3$a;

    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1, v1}, Landroidx/compose/ui/graphics/r3$a;->o(I)V

    .line 55
    invoke-virtual {v0, v4}, Landroidx/compose/ui/graphics/r3$a;->o(I)V

    .line 58
    goto :goto_1

    .line 59
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->k()Landroidx/compose/ui/graphics/r3$a;

    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 66
    move-result-object v2

    .line 67
    if-ne p1, v2, :cond_1

    .line 69
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->k()Landroidx/compose/ui/graphics/r3$a;

    .line 72
    move-result-object p1

    .line 73
    invoke-direct {p0, p1}, Landroidx/compose/ui/graphics/r3;->r(Landroidx/compose/ui/graphics/r3$a;)V

    .line 76
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->k()Landroidx/compose/ui/graphics/r3$a;

    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {v2, v1}, Landroidx/compose/ui/graphics/r3$a;->o(I)V

    .line 83
    invoke-virtual {v0, v4}, Landroidx/compose/ui/graphics/r3$a;->o(I)V

    .line 86
    invoke-direct {p0, v0}, Landroidx/compose/ui/graphics/r3;->s(Landroidx/compose/ui/graphics/r3$a;)V

    .line 89
    goto :goto_0

    .line 90
    :cond_2
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/r3$a;->g()I

    .line 97
    move-result v3

    .line 98
    if-nez v3, :cond_3

    .line 100
    invoke-virtual {v2, v1}, Landroidx/compose/ui/graphics/r3$a;->o(I)V

    .line 103
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->k()Landroidx/compose/ui/graphics/r3$a;

    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p1, v1}, Landroidx/compose/ui/graphics/r3$a;->o(I)V

    .line 110
    invoke-virtual {v0, v4}, Landroidx/compose/ui/graphics/r3$a;->o(I)V

    .line 113
    :goto_1
    move-object p1, v0

    .line 114
    goto :goto_0

    .line 115
    :cond_3
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->k()Landroidx/compose/ui/graphics/r3$a;

    .line 118
    move-result-object v2

    .line 119
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 122
    move-result-object v2

    .line 123
    if-ne p1, v2, :cond_4

    .line 125
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->k()Landroidx/compose/ui/graphics/r3$a;

    .line 128
    move-result-object p1

    .line 129
    invoke-direct {p0, p1}, Landroidx/compose/ui/graphics/r3;->s(Landroidx/compose/ui/graphics/r3$a;)V

    .line 132
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->k()Landroidx/compose/ui/graphics/r3$a;

    .line 135
    move-result-object v2

    .line 136
    invoke-virtual {v2, v1}, Landroidx/compose/ui/graphics/r3$a;->o(I)V

    .line 139
    invoke-virtual {v0, v4}, Landroidx/compose/ui/graphics/r3$a;->o(I)V

    .line 142
    invoke-direct {p0, v0}, Landroidx/compose/ui/graphics/r3;->r(Landroidx/compose/ui/graphics/r3$a;)V

    .line 145
    goto/16 :goto_0

    .line 147
    :cond_5
    iget-object p1, p0, Landroidx/compose/ui/graphics/r3;->b:Landroidx/compose/ui/graphics/r3$a;

    .line 149
    invoke-virtual {p1, v1}, Landroidx/compose/ui/graphics/r3$a;->o(I)V

    .line 152
    return-void
.end method

.method private final r(Landroidx/compose/ui/graphics/r3$a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/graphics/r3<",
            "TT;>.a;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p1, v1}, Landroidx/compose/ui/graphics/r3$a;->t(Landroidx/compose/ui/graphics/r3$a;)V

    .line 12
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 15
    move-result-object v1

    .line 16
    iget-object v2, p0, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 18
    if-eq v1, v2, :cond_0

    .line 20
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1, p1}, Landroidx/compose/ui/graphics/r3$a;->s(Landroidx/compose/ui/graphics/r3$a;)V

    .line 27
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->k()Landroidx/compose/ui/graphics/r3$a;

    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Landroidx/compose/ui/graphics/r3$a;->s(Landroidx/compose/ui/graphics/r3$a;)V

    .line 34
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->k()Landroidx/compose/ui/graphics/r3$a;

    .line 37
    move-result-object v1

    .line 38
    iget-object v2, p0, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 40
    if-ne v1, v2, :cond_1

    .line 42
    iput-object v0, p0, Landroidx/compose/ui/graphics/r3;->b:Landroidx/compose/ui/graphics/r3$a;

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->k()Landroidx/compose/ui/graphics/r3$a;

    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 52
    move-result-object v1

    .line 53
    if-ne v1, p1, :cond_2

    .line 55
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->k()Landroidx/compose/ui/graphics/r3$a;

    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v1, v0}, Landroidx/compose/ui/graphics/r3$a;->p(Landroidx/compose/ui/graphics/r3$a;)V

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->k()Landroidx/compose/ui/graphics/r3$a;

    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v1, v0}, Landroidx/compose/ui/graphics/r3$a;->t(Landroidx/compose/ui/graphics/r3$a;)V

    .line 70
    :goto_0
    invoke-virtual {v0, p1}, Landroidx/compose/ui/graphics/r3$a;->p(Landroidx/compose/ui/graphics/r3$a;)V

    .line 73
    invoke-virtual {p1, v0}, Landroidx/compose/ui/graphics/r3$a;->s(Landroidx/compose/ui/graphics/r3$a;)V

    .line 76
    invoke-direct {p0, p1}, Landroidx/compose/ui/graphics/r3;->t(Landroidx/compose/ui/graphics/r3$a;)V

    .line 79
    return-void
.end method

.method private final s(Landroidx/compose/ui/graphics/r3$a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/graphics/r3<",
            "TT;>.a;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p1, v1}, Landroidx/compose/ui/graphics/r3$a;->p(Landroidx/compose/ui/graphics/r3$a;)V

    .line 12
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 15
    move-result-object v1

    .line 16
    iget-object v2, p0, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 18
    if-eq v1, v2, :cond_0

    .line 20
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1, p1}, Landroidx/compose/ui/graphics/r3$a;->s(Landroidx/compose/ui/graphics/r3$a;)V

    .line 27
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->k()Landroidx/compose/ui/graphics/r3$a;

    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Landroidx/compose/ui/graphics/r3$a;->s(Landroidx/compose/ui/graphics/r3$a;)V

    .line 34
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->k()Landroidx/compose/ui/graphics/r3$a;

    .line 37
    move-result-object v1

    .line 38
    iget-object v2, p0, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 40
    if-ne v1, v2, :cond_1

    .line 42
    iput-object v0, p0, Landroidx/compose/ui/graphics/r3;->b:Landroidx/compose/ui/graphics/r3$a;

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->k()Landroidx/compose/ui/graphics/r3$a;

    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 52
    move-result-object v1

    .line 53
    if-ne v1, p1, :cond_2

    .line 55
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->k()Landroidx/compose/ui/graphics/r3$a;

    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v1, v0}, Landroidx/compose/ui/graphics/r3$a;->t(Landroidx/compose/ui/graphics/r3$a;)V

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->k()Landroidx/compose/ui/graphics/r3$a;

    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v1, v0}, Landroidx/compose/ui/graphics/r3$a;->p(Landroidx/compose/ui/graphics/r3$a;)V

    .line 70
    :goto_0
    invoke-virtual {v0, p1}, Landroidx/compose/ui/graphics/r3$a;->t(Landroidx/compose/ui/graphics/r3$a;)V

    .line 73
    invoke-virtual {p1, v0}, Landroidx/compose/ui/graphics/r3$a;->s(Landroidx/compose/ui/graphics/r3$a;)V

    .line 76
    invoke-direct {p0, p1}, Landroidx/compose/ui/graphics/r3;->t(Landroidx/compose/ui/graphics/r3$a;)V

    .line 79
    return-void
.end method

.method private final t(Landroidx/compose/ui/graphics/r3$a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/graphics/r3<",
            "TT;>.a;)V"
        }
    .end annotation

    .prologue
    .line 1
    :goto_0
    iget-object v0, p0, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 3
    if-eq p1, v0, :cond_0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/q3;->d()F

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/r3$a;->j()F

    .line 16
    move-result v1

    .line 17
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/r3$a;->j()F

    .line 24
    move-result v2

    .line 25
    invoke-static {v1, v2}, Ljava/lang/Math;->min(FF)F

    .line 28
    move-result v1

    .line 29
    invoke-static {v0, v1}, Ljava/lang/Math;->min(FF)F

    .line 32
    move-result v0

    .line 33
    invoke-virtual {p1, v0}, Landroidx/compose/ui/graphics/r3$a;->r(F)V

    .line 36
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/q3;->c()F

    .line 39
    move-result v0

    .line 40
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/r3$a;->i()F

    .line 47
    move-result v1

    .line 48
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/r3$a;->i()F

    .line 55
    move-result v2

    .line 56
    invoke-static {v1, v2}, Ljava/lang/Math;->max(FF)F

    .line 59
    move-result v1

    .line 60
    invoke-static {v0, v1}, Ljava/lang/Math;->max(FF)F

    .line 63
    move-result v0

    .line 64
    invoke-virtual {p1, v0}, Landroidx/compose/ui/graphics/r3$a;->q(F)V

    .line 67
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->k()Landroidx/compose/ui/graphics/r3$a;

    .line 70
    move-result-object p1

    .line 71
    goto :goto_0

    .line 72
    :cond_0
    return-void
.end method


# virtual methods
.method public final a(FFLjava/lang/Object;)V
    .locals 7
    .param p3    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FFTT;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/r3$a;

    .line 3
    const/4 v5, 0x0

    .line 4
    move-object v1, p0

    .line 5
    move v2, p1

    .line 6
    move v3, p2

    .line 7
    move-object v4, p3

    .line 8
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/graphics/r3$a;-><init>(Landroidx/compose/ui/graphics/r3;FFLjava/lang/Object;I)V

    .line 11
    iget-object p1, v1, Landroidx/compose/ui/graphics/r3;->b:Landroidx/compose/ui/graphics/r3$a;

    .line 13
    iget-object p2, v1, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 15
    :goto_0
    iget-object p3, v1, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 17
    if-eq p1, p3, :cond_1

    .line 19
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/q3;->d()F

    .line 22
    move-result p2

    .line 23
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/q3;->d()F

    .line 26
    move-result p3

    .line 27
    cmpg-float p2, p2, p3

    .line 29
    if-gtz p2, :cond_0

    .line 31
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 34
    move-result-object p2

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 39
    move-result-object p2

    .line 40
    :goto_1
    move-object v6, p2

    .line 41
    move-object p2, p1

    .line 42
    move-object p1, v6

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-virtual {v0, p2}, Landroidx/compose/ui/graphics/r3$a;->s(Landroidx/compose/ui/graphics/r3$a;)V

    .line 47
    iget-object p1, v1, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 49
    if-ne p2, p1, :cond_2

    .line 51
    iput-object v0, v1, Landroidx/compose/ui/graphics/r3;->b:Landroidx/compose/ui/graphics/r3$a;

    .line 53
    goto :goto_2

    .line 54
    :cond_2
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/q3;->d()F

    .line 57
    move-result p1

    .line 58
    invoke-virtual {p2}, Landroidx/compose/ui/graphics/q3;->d()F

    .line 61
    move-result p3

    .line 62
    cmpg-float p1, p1, p3

    .line 64
    if-gtz p1, :cond_3

    .line 66
    invoke-virtual {p2, v0}, Landroidx/compose/ui/graphics/r3$a;->p(Landroidx/compose/ui/graphics/r3$a;)V

    .line 69
    goto :goto_2

    .line 70
    :cond_3
    invoke-virtual {p2, v0}, Landroidx/compose/ui/graphics/r3$a;->t(Landroidx/compose/ui/graphics/r3$a;)V

    .line 73
    :goto_2
    invoke-direct {p0, v0}, Landroidx/compose/ui/graphics/r3;->t(Landroidx/compose/ui/graphics/r3$a;)V

    .line 76
    invoke-direct {p0, v0}, Landroidx/compose/ui/graphics/r3;->q(Landroidx/compose/ui/graphics/r3$a;)V

    .line 79
    return-void
.end method

.method public final b()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 3
    iput-object v0, p0, Landroidx/compose/ui/graphics/r3;->b:Landroidx/compose/ui/graphics/r3$a;

    .line 5
    return-void
.end method

.method public final c(F)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1, p1}, Landroidx/compose/ui/graphics/r3;->e(FF)Landroidx/compose/ui/graphics/q3;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {}, Landroidx/compose/ui/graphics/s3;->a()Landroidx/compose/ui/graphics/q3;

    .line 8
    move-result-object v0

    .line 9
    if-eq p1, v0, :cond_0

    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method public final d(Lkotlin/ranges/ClosedFloatingPointRange;)Z
    .locals 1
    .param p1    # Lkotlin/ranges/ClosedFloatingPointRange;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/ranges/ClosedFloatingPointRange<",
            "Ljava/lang/Float;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Number;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result v0

    .line 11
    invoke-interface {p1}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/lang/Number;

    .line 17
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 20
    move-result p1

    .line 21
    invoke-virtual {p0, v0, p1}, Landroidx/compose/ui/graphics/r3;->e(FF)Landroidx/compose/ui/graphics/q3;

    .line 24
    move-result-object p1

    .line 25
    invoke-static {}, Landroidx/compose/ui/graphics/s3;->a()Landroidx/compose/ui/graphics/q3;

    .line 28
    move-result-object v0

    .line 29
    if-eq p1, v0, :cond_0

    .line 31
    const/4 p1, 0x1

    .line 32
    return p1

    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    return p1
.end method

.method public final e(FF)Landroidx/compose/ui/graphics/q3;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FF)",
            "Landroidx/compose/ui/graphics/q3<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/r3;->b:Landroidx/compose/ui/graphics/r3$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 5
    if-eq v0, v1, :cond_4

    .line 7
    if-eq v0, v1, :cond_4

    .line 9
    iget-object v1, p0, Landroidx/compose/ui/graphics/r3;->c:Ljava/util/ArrayList;

    .line 11
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    :cond_0
    :goto_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 17
    move-result v0

    .line 18
    if-lez v0, :cond_3

    .line 20
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 23
    move-result v0

    .line 24
    add-int/lit8 v0, v0, -0x1

    .line 26
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroidx/compose/ui/graphics/r3$a;

    .line 32
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/graphics/q3;->e(FF)Z

    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_1

    .line 38
    return-object v0

    .line 39
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 42
    move-result-object v2

    .line 43
    iget-object v3, p0, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 45
    if-eq v2, v3, :cond_2

    .line 47
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/r3$a;->i()F

    .line 54
    move-result v2

    .line 55
    cmpl-float v2, v2, p1

    .line 57
    if-ltz v2, :cond_2

    .line 59
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 66
    :cond_2
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 69
    move-result-object v2

    .line 70
    iget-object v3, p0, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 72
    if-eq v2, v3, :cond_0

    .line 74
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/r3$a;->j()F

    .line 81
    move-result v2

    .line 82
    cmpg-float v2, v2, p2

    .line 84
    if-gtz v2, :cond_0

    .line 86
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 93
    goto :goto_0

    .line 94
    :cond_3
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 97
    :cond_4
    invoke-static {}, Landroidx/compose/ui/graphics/s3;->a()Landroidx/compose/ui/graphics/q3;

    .line 100
    move-result-object p1

    .line 101
    const-string p2, "null cannot be cast to non-null type androidx.compose.ui.graphics.Interval<T of androidx.compose.ui.graphics.IntervalTree>"

    .line 103
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    return-object p1
.end method

.method public final f(Lkotlin/ranges/ClosedFloatingPointRange;)Landroidx/compose/ui/graphics/q3;
    .locals 1
    .param p1    # Lkotlin/ranges/ClosedFloatingPointRange;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/ranges/ClosedFloatingPointRange<",
            "Ljava/lang/Float;",
            ">;)",
            "Landroidx/compose/ui/graphics/q3<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Number;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result v0

    .line 11
    invoke-interface {p1}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/lang/Number;

    .line 17
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 20
    move-result p1

    .line 21
    invoke-virtual {p0, v0, p1}, Landroidx/compose/ui/graphics/r3;->e(FF)Landroidx/compose/ui/graphics/q3;

    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public final h(FFLjava/util/List;)Ljava/util/List;
    .locals 4
    .param p3    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FF",
            "Ljava/util/List<",
            "Landroidx/compose/ui/graphics/q3<",
            "TT;>;>;)",
            "Ljava/util/List<",
            "Landroidx/compose/ui/graphics/q3<",
            "TT;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/r3;->b:Landroidx/compose/ui/graphics/r3$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 5
    if-eq v0, v1, :cond_4

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/graphics/r3;->c:Ljava/util/ArrayList;

    .line 9
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 12
    :cond_0
    :goto_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 15
    move-result v0

    .line 16
    if-lez v0, :cond_3

    .line 18
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 21
    move-result v0

    .line 22
    add-int/lit8 v0, v0, -0x1

    .line 24
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroidx/compose/ui/graphics/r3$a;

    .line 30
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/graphics/q3;->e(FF)Z

    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 36
    invoke-interface {p3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 39
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 42
    move-result-object v2

    .line 43
    iget-object v3, p0, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 45
    if-eq v2, v3, :cond_2

    .line 47
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/r3$a;->i()F

    .line 54
    move-result v2

    .line 55
    cmpl-float v2, v2, p1

    .line 57
    if-ltz v2, :cond_2

    .line 59
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 66
    :cond_2
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 69
    move-result-object v2

    .line 70
    iget-object v3, p0, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 72
    if-eq v2, v3, :cond_0

    .line 74
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/r3$a;->j()F

    .line 81
    move-result v2

    .line 82
    cmpg-float v2, v2, p2

    .line 84
    if-gtz v2, :cond_0

    .line 86
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 93
    goto :goto_0

    .line 94
    :cond_3
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 97
    :cond_4
    return-object p3
.end method

.method public final i(Lkotlin/ranges/ClosedFloatingPointRange;Ljava/util/List;)Ljava/util/List;
    .locals 1
    .param p1    # Lkotlin/ranges/ClosedFloatingPointRange;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/ranges/ClosedFloatingPointRange<",
            "Ljava/lang/Float;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/graphics/q3<",
            "TT;>;>;)",
            "Ljava/util/List<",
            "Landroidx/compose/ui/graphics/q3<",
            "TT;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Number;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result v0

    .line 11
    invoke-interface {p1}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/lang/Number;

    .line 17
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 20
    move-result p1

    .line 21
    invoke-virtual {p0, v0, p1, p2}, Landroidx/compose/ui/graphics/r3;->h(FFLjava/util/List;)Ljava/util/List;

    .line 24
    return-object p2
.end method

.method public final l(FFLkotlin/jvm/functions/Function1;)V
    .locals 4
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FF",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/q3<",
            "TT;>;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/r3;->b:Landroidx/compose/ui/graphics/r3$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 5
    if-eq v0, v1, :cond_4

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/graphics/r3;->c:Ljava/util/ArrayList;

    .line 9
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 12
    :cond_0
    :goto_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 15
    move-result v0

    .line 16
    if-lez v0, :cond_3

    .line 18
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 21
    move-result v0

    .line 22
    add-int/lit8 v0, v0, -0x1

    .line 24
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroidx/compose/ui/graphics/r3$a;

    .line 30
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/graphics/q3;->e(FF)Z

    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 36
    invoke-interface {p3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 42
    move-result-object v2

    .line 43
    iget-object v3, p0, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 45
    if-eq v2, v3, :cond_2

    .line 47
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/r3$a;->i()F

    .line 54
    move-result v2

    .line 55
    cmpl-float v2, v2, p1

    .line 57
    if-ltz v2, :cond_2

    .line 59
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 66
    :cond_2
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 69
    move-result-object v2

    .line 70
    iget-object v3, p0, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 72
    if-eq v2, v3, :cond_0

    .line 74
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/r3$a;->j()F

    .line 81
    move-result v2

    .line 82
    cmpg-float v2, v2, p2

    .line 84
    if-gtz v2, :cond_0

    .line 86
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 93
    goto :goto_0

    .line 94
    :cond_3
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 97
    :cond_4
    return-void
.end method

.method public final m(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function1;)V
    .locals 5
    .param p1    # Lkotlin/ranges/ClosedFloatingPointRange;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/ranges/ClosedFloatingPointRange<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/q3<",
            "TT;>;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Number;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result v0

    .line 11
    invoke-interface {p1}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/lang/Number;

    .line 17
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 20
    move-result p1

    .line 21
    iget-object v1, p0, Landroidx/compose/ui/graphics/r3;->b:Landroidx/compose/ui/graphics/r3$a;

    .line 23
    iget-object v2, p0, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 25
    if-eq v1, v2, :cond_4

    .line 27
    iget-object v2, p0, Landroidx/compose/ui/graphics/r3;->c:Ljava/util/ArrayList;

    .line 29
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 32
    :cond_0
    :goto_0
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 35
    move-result v1

    .line 36
    if-lez v1, :cond_3

    .line 38
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 41
    move-result v1

    .line 42
    add-int/lit8 v1, v1, -0x1

    .line 44
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Landroidx/compose/ui/graphics/r3$a;

    .line 50
    invoke-virtual {v1, v0, p1}, Landroidx/compose/ui/graphics/q3;->e(FF)Z

    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_1

    .line 56
    invoke-interface {p2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    :cond_1
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 62
    move-result-object v3

    .line 63
    iget-object v4, p0, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 65
    if-eq v3, v4, :cond_2

    .line 67
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 70
    move-result-object v3

    .line 71
    invoke-virtual {v3}, Landroidx/compose/ui/graphics/r3$a;->i()F

    .line 74
    move-result v3

    .line 75
    cmpl-float v3, v3, v0

    .line 77
    if-ltz v3, :cond_2

    .line 79
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/r3$a;->h()Landroidx/compose/ui/graphics/r3$a;

    .line 82
    move-result-object v3

    .line 83
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 86
    :cond_2
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 89
    move-result-object v3

    .line 90
    iget-object v4, p0, Landroidx/compose/ui/graphics/r3;->a:Landroidx/compose/ui/graphics/r3$a;

    .line 92
    if-eq v3, v4, :cond_0

    .line 94
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 97
    move-result-object v3

    .line 98
    invoke-virtual {v3}, Landroidx/compose/ui/graphics/r3$a;->j()F

    .line 101
    move-result v3

    .line 102
    cmpg-float v3, v3, p1

    .line 104
    if-gtz v3, :cond_0

    .line 106
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/r3$a;->l()Landroidx/compose/ui/graphics/r3$a;

    .line 109
    move-result-object v1

    .line 110
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 113
    goto :goto_0

    .line 114
    :cond_3
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 117
    :cond_4
    return-void
.end method

.method public final o()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Landroidx/compose/ui/graphics/q3<",
            "TT;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/r3$b;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/ui/graphics/r3$b;-><init>(Landroidx/compose/ui/graphics/r3;)V

    .line 6
    return-object v0
.end method

.method public final p(Landroidx/compose/ui/graphics/q3;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/graphics/q3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/graphics/q3<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/q3;->d()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/q3;->c()F

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/q3;->b()Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, v0, v1, p1}, Landroidx/compose/ui/graphics/r3;->a(FFLjava/lang/Object;)V

    .line 16
    return-void
.end method
