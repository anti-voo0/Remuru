.class final Landroidx/compose/foundation/text/input/internal/u1;
.super Ljava/lang/Object;
.source "EditorInfo.android.kt"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x22
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\u00c3\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/u1;",
        "",
        "<init>",
        "()V",
        "Landroid/view/inputmethod/EditorInfo;",
        "editorInfo",
        "",
        "a",
        "(Landroid/view/inputmethod/EditorInfo;)V",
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


# static fields
.field public static final a:Landroidx/compose/foundation/text/input/internal/u1;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/u1;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/text/input/internal/u1;->a:Landroidx/compose/foundation/text/input/internal/u1;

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


# virtual methods
.method public final a(Landroid/view/inputmethod/EditorInfo;)V
    .locals 7
    .param p1    # Landroid/view/inputmethod/EditorInfo;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/foundation/text/input/internal/l1;->a()Ljava/lang/Class;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroidx/compose/foundation/text/input/internal/p1;->a()Ljava/lang/Class;

    .line 8
    move-result-object v1

    .line 9
    invoke-static {}, Landroidx/compose/foundation/text/input/internal/m1;->a()Ljava/lang/Class;

    .line 12
    move-result-object v2

    .line 13
    invoke-static {}, Landroidx/compose/foundation/text/input/internal/n1;->a()Ljava/lang/Class;

    .line 16
    move-result-object v3

    .line 17
    invoke-static {}, Landroidx/compose/foundation/text/input/internal/q1;->a()Ljava/lang/Class;

    .line 20
    move-result-object v4

    .line 21
    invoke-static {}, Landroidx/compose/foundation/text/input/internal/r1;->a()Ljava/lang/Class;

    .line 24
    move-result-object v5

    .line 25
    invoke-static {}, Landroidx/compose/foundation/text/input/internal/s1;->a()Ljava/lang/Class;

    .line 28
    move-result-object v6

    .line 29
    filled-new-array/range {v0 .. v6}, [Ljava/lang/Class;

    .line 32
    move-result-object v0

    .line 33
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 36
    move-result-object v0

    .line 37
    invoke-static {p1, v0}, Landroidx/compose/foundation/text/input/internal/t1;->a(Landroid/view/inputmethod/EditorInfo;Ljava/util/List;)V

    .line 40
    invoke-static {}, Landroidx/compose/foundation/text/input/internal/l1;->a()Ljava/lang/Class;

    .line 43
    move-result-object v0

    .line 44
    invoke-static {}, Landroidx/compose/foundation/text/input/internal/p1;->a()Ljava/lang/Class;

    .line 47
    move-result-object v1

    .line 48
    invoke-static {}, Landroidx/compose/foundation/text/input/internal/m1;->a()Ljava/lang/Class;

    .line 51
    move-result-object v2

    .line 52
    invoke-static {}, Landroidx/compose/foundation/text/input/internal/n1;->a()Ljava/lang/Class;

    .line 55
    move-result-object v3

    .line 56
    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/Class;

    .line 59
    move-result-object v0

    .line 60
    invoke-static {v0}, Lkotlin/collections/SetsKt;->u([Ljava/lang/Object;)Ljava/util/Set;

    .line 63
    move-result-object v0

    .line 64
    invoke-static {p1, v0}, Landroidx/compose/foundation/text/input/internal/o1;->a(Landroid/view/inputmethod/EditorInfo;Ljava/util/Set;)V

    .line 67
    return-void
.end method
