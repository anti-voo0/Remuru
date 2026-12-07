.class final Landroidx/compose/ui/focus/e1;
.super Ljava/lang/Object;
.source "OneDimensionalFocusSearch.kt"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Landroidx/compose/ui/focus/z0;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nOneDimensionalFocusSearch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/FocusableChildrenComparator\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,273:1\n44#2:274\n472#2:275\n472#2:276\n1107#3:277\n1085#3,2:278\n*S KotlinDebug\n*F\n+ 1 OneDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/FocusableChildrenComparator\n*L\n252#1:274\n256#1:275\n257#1:276\n264#1:277\n264#1:278,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u00c2\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\u0008\u0012\u0004\u0012\u00020\u0002`\u0003B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/compose/ui/focus/e1;",
        "Ljava/util/Comparator;",
        "Landroidx/compose/ui/focus/z0;",
        "Lkotlin/Comparator;",
        "<init>",
        "()V",
        "Landroidx/compose/ui/node/l0;",
        "layoutNode",
        "Landroidx/compose/runtime/collection/d;",
        "d",
        "(Landroidx/compose/ui/node/l0;)Landroidx/compose/runtime/collection/d;",
        "a",
        "b",
        "",
        "(Landroidx/compose/ui/focus/z0;Landroidx/compose/ui/focus/z0;)I",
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
        "SMAP\nOneDimensionalFocusSearch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/FocusableChildrenComparator\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,273:1\n44#2:274\n472#2:275\n472#2:276\n1107#3:277\n1085#3,2:278\n*S KotlinDebug\n*F\n+ 1 OneDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/FocusableChildrenComparator\n*L\n252#1:274\n256#1:275\n257#1:276\n264#1:277\n264#1:278,2\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/ui/focus/e1;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/focus/e1;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/focus/e1;->a:Landroidx/compose/ui/focus/e1;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private final d(Landroidx/compose/ui/node/l0;)Landroidx/compose/runtime/collection/d;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/node/l0;",
            ")",
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/ui/node/l0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/collection/d;

    .line 3
    const/16 v1, 0x10

    .line 5
    new-array v1, v1, [Landroidx/compose/ui/node/l0;

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v0, v1, v2}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 11
    :goto_0
    if-eqz p1, :cond_0

    .line 13
    invoke-virtual {v0, v2, p1}, Landroidx/compose/runtime/collection/d;->add(ILjava/lang/Object;)V

    .line 16
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 19
    move-result-object p1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    return-object v0
.end method


# virtual methods
.method public a(Landroidx/compose/ui/focus/z0;Landroidx/compose/ui/focus/z0;)I
    .locals 4
    .param p1    # Landroidx/compose/ui/focus/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/focus/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/focus/c1;->g(Landroidx/compose/ui/focus/z0;)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v0, :cond_4

    .line 9
    invoke-static {p2}, Landroidx/compose/ui/focus/c1;->g(Landroidx/compose/ui/focus/z0;)Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    invoke-static {p1}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 19
    move-result-object p1

    .line 20
    invoke-static {p2}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 23
    move-result-object p2

    .line 24
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 30
    return v1

    .line 31
    :cond_1
    invoke-direct {p0, p1}, Landroidx/compose/ui/focus/e1;->d(Landroidx/compose/ui/node/l0;)Landroidx/compose/runtime/collection/d;

    .line 34
    move-result-object p1

    .line 35
    invoke-direct {p0, p2}, Landroidx/compose/ui/focus/e1;->d(Landroidx/compose/ui/node/l0;)Landroidx/compose/runtime/collection/d;

    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {p1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 42
    move-result v0

    .line 43
    sub-int/2addr v0, v2

    .line 44
    invoke-virtual {p2}, Landroidx/compose/runtime/collection/d;->J()I

    .line 47
    move-result v3

    .line 48
    sub-int/2addr v3, v2

    .line 49
    invoke-static {v0, v3}, Ljava/lang/Math;->min(II)I

    .line 52
    move-result v0

    .line 53
    if-ltz v0, :cond_3

    .line 55
    :goto_0
    iget-object v2, p1, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 57
    aget-object v2, v2, v1

    .line 59
    iget-object v3, p2, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 61
    aget-object v3, v3, v1

    .line 63
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    move-result v2

    .line 67
    if-nez v2, :cond_2

    .line 69
    iget-object p1, p1, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 71
    aget-object p1, p1, v1

    .line 73
    check-cast p1, Landroidx/compose/ui/node/l0;

    .line 75
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->M0()I

    .line 78
    move-result p1

    .line 79
    iget-object p2, p2, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 81
    aget-object p2, p2, v1

    .line 83
    check-cast p2, Landroidx/compose/ui/node/l0;

    .line 85
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->M0()I

    .line 88
    move-result p2

    .line 89
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->t(II)I

    .line 92
    move-result p1

    .line 93
    return p1

    .line 94
    :cond_2
    if-eq v1, v0, :cond_3

    .line 96
    add-int/lit8 v1, v1, 0x1

    .line 98
    goto :goto_0

    .line 99
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 101
    const-string p2, "Could not find a common ancestor between the two FocusModifiers."

    .line 103
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 106
    throw p1

    .line 107
    :cond_4
    :goto_1
    invoke-static {p1}, Landroidx/compose/ui/focus/c1;->g(Landroidx/compose/ui/focus/z0;)Z

    .line 110
    move-result p1

    .line 111
    if-eqz p1, :cond_5

    .line 113
    const/4 p1, -0x1

    .line 114
    return p1

    .line 115
    :cond_5
    invoke-static {p2}, Landroidx/compose/ui/focus/c1;->g(Landroidx/compose/ui/focus/z0;)Z

    .line 118
    move-result p1

    .line 119
    if-eqz p1, :cond_6

    .line 121
    return v2

    .line 122
    :cond_6
    return v1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/focus/z0;

    .line 3
    check-cast p2, Landroidx/compose/ui/focus/z0;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/focus/e1;->a(Landroidx/compose/ui/focus/z0;Landroidx/compose/ui/focus/z0;)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method
