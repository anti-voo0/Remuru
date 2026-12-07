.class public final Landroidx/compose/ui/layout/v$a;
.super Ljava/lang/Object;
.source "Ruler.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/layout/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00052\u0012\u0010\u0006\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J!\u0010\t\u001a\u00020\u00052\u0012\u0010\u0006\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005\u00a2\u0006\u0004\u0008\t\u0010\u0008J;\u0010\u0012\u001a\u00020\u00052,\u0010\u0011\u001a(\u0012\u0004\u0012\u00020\u000b\u0012\u0013\u0012\u00110\u000c\u00a2\u0006\u000c\u0008\r\u0012\u0008\u0008\u000e\u0012\u0004\u0008\u0008(\u000f\u0012\u0004\u0012\u00020\u000c0\n\u00a2\u0006\u0002\u0008\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Landroidx/compose/ui/layout/v$a;",
        "",
        "<init>",
        "()V",
        "",
        "Landroidx/compose/ui/layout/v;",
        "rulers",
        "b",
        "([Landroidx/compose/ui/layout/v;)Landroidx/compose/ui/layout/v;",
        "c",
        "Lkotlin/Function2;",
        "Landroidx/compose/ui/layout/t2$a;",
        "",
        "Lkotlin/ParameterName;",
        "name",
        "defaultValue",
        "Lkotlin/ExtensionFunctionType;",
        "calculation",
        "a",
        "(Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/v;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/v;
    .locals 2
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/layout/t2$a;",
            "-",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;)",
            "Landroidx/compose/ui/layout/v;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/layout/v;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, v1}, Landroidx/compose/ui/layout/d3;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 7
    return-object v0
.end method

.method public final varargs b([Landroidx/compose/ui/layout/v;)Landroidx/compose/ui/layout/v;
    .locals 2
    .param p1    # [Landroidx/compose/ui/layout/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/layout/v;

    .line 3
    new-instance v1, Landroidx/compose/ui/layout/v$a$a;

    .line 5
    invoke-direct {v1, p1}, Landroidx/compose/ui/layout/v$a$a;-><init>([Landroidx/compose/ui/layout/v;)V

    .line 8
    const/4 p1, 0x0

    .line 9
    invoke-direct {v0, v1, p1}, Landroidx/compose/ui/layout/d3;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    return-object v0
.end method

.method public final varargs c([Landroidx/compose/ui/layout/v;)Landroidx/compose/ui/layout/v;
    .locals 2
    .param p1    # [Landroidx/compose/ui/layout/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/layout/v;

    .line 3
    new-instance v1, Landroidx/compose/ui/layout/v$a$b;

    .line 5
    invoke-direct {v1, p1}, Landroidx/compose/ui/layout/v$a$b;-><init>([Landroidx/compose/ui/layout/v;)V

    .line 8
    const/4 p1, 0x0

    .line 9
    invoke-direct {v0, v1, p1}, Landroidx/compose/ui/layout/d3;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    return-object v0
.end method
