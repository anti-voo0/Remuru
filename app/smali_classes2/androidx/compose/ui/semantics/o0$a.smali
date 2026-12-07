.class final Landroidx/compose/ui/semantics/o0$a;
.super Lkotlin/jvm/internal/Lambda;
.source "SemanticsSort.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/semantics/o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/ui/semantics/z;",
        "Landroidx/compose/ui/semantics/z;",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Landroidx/compose/ui/semantics/z;",
        "a",
        "b",
        "",
        "d",
        "(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/semantics/z;)Ljava/lang/Integer;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# static fields
.field public static final b:Landroidx/compose/ui/semantics/o0$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/semantics/o0$a;

    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    sput-object v0, Landroidx/compose/ui/semantics/o0$a;->b:Landroidx/compose/ui/semantics/o0$a;

    .line 9
    return-void
.end method

.method constructor <init>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/semantics/z;)Ljava/lang/Integer;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/f0;->T()Landroidx/compose/ui/semantics/j0;

    .line 10
    move-result-object v1

    .line 11
    sget-object v2, Landroidx/compose/ui/semantics/o0$a$a;->b:Landroidx/compose/ui/semantics/o0$a$a;

    .line 13
    invoke-virtual {p1, v1, v2}, Landroidx/compose/ui/semantics/s;->n(Landroidx/compose/ui/semantics/j0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Ljava/lang/Number;

    .line 19
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 22
    move-result p1

    .line 23
    invoke-virtual {p2}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 26
    move-result-object p2

    .line 27
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/f0;->T()Landroidx/compose/ui/semantics/j0;

    .line 30
    move-result-object v0

    .line 31
    sget-object v1, Landroidx/compose/ui/semantics/o0$a$b;->b:Landroidx/compose/ui/semantics/o0$a$b;

    .line 33
    invoke-virtual {p2, v0, v1}, Landroidx/compose/ui/semantics/s;->n(Landroidx/compose/ui/semantics/j0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 36
    move-result-object p2

    .line 37
    check-cast p2, Ljava/lang/Number;

    .line 39
    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    .line 42
    move-result p2

    .line 43
    invoke-static {p1, p2}, Ljava/lang/Float;->compare(FF)I

    .line 46
    move-result p1

    .line 47
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    move-result-object p1

    .line 51
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/semantics/z;

    .line 3
    check-cast p2, Landroidx/compose/ui/semantics/z;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/semantics/o0$a;->d(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/semantics/z;)Ljava/lang/Integer;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
