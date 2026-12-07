.class Landroidx/customview/widget/b$c;
.super Ljava/lang/Object;
.source "FocusStrategy.java"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/customview/widget/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private final a:Landroid/graphics/Rect;

.field private final b:Landroid/graphics/Rect;

.field private final c:Z

.field private final d:Landroidx/customview/widget/b$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/customview/widget/b$a<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(ZLandroidx/customview/widget/b$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Landroidx/customview/widget/b$a<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroid/graphics/Rect;

    .line 6
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/customview/widget/b$c;->a:Landroid/graphics/Rect;

    .line 11
    new-instance v0, Landroid/graphics/Rect;

    .line 13
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 16
    iput-object v0, p0, Landroidx/customview/widget/b$c;->b:Landroid/graphics/Rect;

    .line 18
    iput-boolean p1, p0, Landroidx/customview/widget/b$c;->c:Z

    .line 20
    iput-object p2, p0, Landroidx/customview/widget/b$c;->d:Landroidx/customview/widget/b$a;

    .line 22
    return-void
.end method


# virtual methods
.method public compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)I"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/customview/widget/b$c;->a:Landroid/graphics/Rect;

    .line 3
    iget-object v1, p0, Landroidx/customview/widget/b$c;->b:Landroid/graphics/Rect;

    .line 5
    iget-object v2, p0, Landroidx/customview/widget/b$c;->d:Landroidx/customview/widget/b$a;

    .line 7
    invoke-interface {v2, p1, v0}, Landroidx/customview/widget/b$a;->a(Ljava/lang/Object;Landroid/graphics/Rect;)V

    .line 10
    iget-object p1, p0, Landroidx/customview/widget/b$c;->d:Landroidx/customview/widget/b$a;

    .line 12
    invoke-interface {p1, p2, v1}, Landroidx/customview/widget/b$a;->a(Ljava/lang/Object;Landroid/graphics/Rect;)V

    .line 15
    iget p1, v0, Landroid/graphics/Rect;->top:I

    .line 17
    iget p2, v1, Landroid/graphics/Rect;->top:I

    .line 19
    if-ge p1, p2, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    if-le p1, p2, :cond_1

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    iget p1, v0, Landroid/graphics/Rect;->left:I

    .line 27
    iget p2, v1, Landroid/graphics/Rect;->left:I

    .line 29
    if-ge p1, p2, :cond_2

    .line 31
    iget-boolean p1, p0, Landroidx/customview/widget/b$c;->c:Z

    .line 33
    if-eqz p1, :cond_7

    .line 35
    goto :goto_1

    .line 36
    :cond_2
    if-le p1, p2, :cond_3

    .line 38
    iget-boolean p1, p0, Landroidx/customview/widget/b$c;->c:Z

    .line 40
    if-eqz p1, :cond_8

    .line 42
    goto :goto_0

    .line 43
    :cond_3
    iget p1, v0, Landroid/graphics/Rect;->bottom:I

    .line 45
    iget p2, v1, Landroid/graphics/Rect;->bottom:I

    .line 47
    if-ge p1, p2, :cond_4

    .line 49
    goto :goto_0

    .line 50
    :cond_4
    if-le p1, p2, :cond_5

    .line 52
    goto :goto_1

    .line 53
    :cond_5
    iget p1, v0, Landroid/graphics/Rect;->right:I

    .line 55
    iget p2, v1, Landroid/graphics/Rect;->right:I

    .line 57
    if-ge p1, p2, :cond_6

    .line 59
    iget-boolean p1, p0, Landroidx/customview/widget/b$c;->c:Z

    .line 61
    if-eqz p1, :cond_7

    .line 63
    goto :goto_1

    .line 64
    :cond_6
    if-le p1, p2, :cond_9

    .line 66
    iget-boolean p1, p0, Landroidx/customview/widget/b$c;->c:Z

    .line 68
    if-eqz p1, :cond_8

    .line 70
    :cond_7
    :goto_0
    const/4 p1, -0x1

    .line 71
    return p1

    .line 72
    :cond_8
    :goto_1
    const/4 p1, 0x1

    .line 73
    return p1

    .line 74
    :cond_9
    const/4 p1, 0x0

    .line 75
    return p1
.end method
