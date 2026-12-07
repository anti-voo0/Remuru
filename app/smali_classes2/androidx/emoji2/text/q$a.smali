.class Landroidx/emoji2/text/q$a;
.super Ljava/lang/Object;
.source "MetadataRepo.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/emoji2/text/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "a"
.end annotation


# instance fields
.field private final a:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroidx/emoji2/text/q$a;",
            ">;"
        }
    .end annotation
.end field

.field private b:Landroidx/emoji2/text/s;


# direct methods
.method private constructor <init>()V
    .locals 1

    .prologue
    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, v0}, Landroidx/emoji2/text/q$a;-><init>(I)V

    return-void
.end method

.method constructor <init>(I)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0, p1}, Landroid/util/SparseArray;-><init>(I)V

    iput-object v0, p0, Landroidx/emoji2/text/q$a;->a:Landroid/util/SparseArray;

    return-void
.end method


# virtual methods
.method a(I)Landroidx/emoji2/text/q$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/q$a;->a:Landroid/util/SparseArray;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    return-object p1

    .line 7
    :cond_0
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Landroidx/emoji2/text/q$a;

    .line 13
    return-object p1
.end method

.method final b()Landroidx/emoji2/text/s;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/q$a;->b:Landroidx/emoji2/text/s;

    .line 3
    return-object v0
.end method

.method c(Landroidx/emoji2/text/s;II)V
    .locals 3
    .param p1    # Landroidx/emoji2/text/s;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroidx/emoji2/text/s;->b(I)I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Landroidx/emoji2/text/q$a;->a(I)Landroidx/emoji2/text/q$a;

    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    new-instance v0, Landroidx/emoji2/text/q$a;

    .line 13
    invoke-direct {v0}, Landroidx/emoji2/text/q$a;-><init>()V

    .line 16
    iget-object v1, p0, Landroidx/emoji2/text/q$a;->a:Landroid/util/SparseArray;

    .line 18
    invoke-virtual {p1, p2}, Landroidx/emoji2/text/s;->b(I)I

    .line 21
    move-result v2

    .line 22
    invoke-virtual {v1, v2, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 25
    :cond_0
    if-le p3, p2, :cond_1

    .line 27
    add-int/lit8 p2, p2, 0x1

    .line 29
    invoke-virtual {v0, p1, p2, p3}, Landroidx/emoji2/text/q$a;->c(Landroidx/emoji2/text/s;II)V

    .line 32
    return-void

    .line 33
    :cond_1
    iput-object p1, v0, Landroidx/emoji2/text/q$a;->b:Landroidx/emoji2/text/s;

    .line 35
    return-void
.end method
