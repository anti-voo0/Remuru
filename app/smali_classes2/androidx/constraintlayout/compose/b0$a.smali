.class final Landroidx/constraintlayout/compose/b0$a;
.super Lkotlin/jvm/internal/Lambda;
.source "ConstraintLayout.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/b0;->a(Landroidx/constraintlayout/compose/x2;Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function0<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nConstraintLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintSetForInlineDsl$applyTo$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2303:1\n33#2,4:2304\n38#2:2309\n1#3:2308\n*S KotlinDebug\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintSetForInlineDsl$applyTo$1\n*L\n521#1:2304,4\n521#1:2309\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "",
        "d",
        "()V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nConstraintLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintSetForInlineDsl$applyTo$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2303:1\n33#2,4:2304\n38#2:2309\n1#3:2308\n*S KotlinDebug\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintSetForInlineDsl$applyTo$1\n*L\n521#1:2304,4\n521#1:2309\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/layout/e1;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:Landroidx/constraintlayout/compose/b0;

.field final synthetic d:Landroidx/constraintlayout/compose/x2;


# direct methods
.method constructor <init>(Ljava/util/List;Landroidx/constraintlayout/compose/b0;Landroidx/constraintlayout/compose/x2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/e1;",
            ">;",
            "Landroidx/constraintlayout/compose/b0;",
            "Landroidx/constraintlayout/compose/x2;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/b0$a;->b:Ljava/util/List;

    .line 3
    iput-object p2, p0, Landroidx/constraintlayout/compose/b0$a;->c:Landroidx/constraintlayout/compose/b0;

    .line 5
    iput-object p3, p0, Landroidx/constraintlayout/compose/b0$a;->d:Landroidx/constraintlayout/compose/x2;

    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 11
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/b0$a;->b:Ljava/util/List;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/compose/b0$a;->c:Landroidx/constraintlayout/compose/b0;

    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    if-ge v3, v2, :cond_2

    .line 12
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v4

    .line 16
    check-cast v4, Landroidx/compose/ui/layout/e1;

    .line 18
    invoke-interface {v4}, Landroidx/compose/ui/layout/a0;->i()Ljava/lang/Object;

    .line 21
    move-result-object v4

    .line 22
    instance-of v5, v4, Landroidx/constraintlayout/compose/v;

    .line 24
    if-eqz v5, :cond_0

    .line 26
    check-cast v4, Landroidx/constraintlayout/compose/v;

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    const/4 v4, 0x0

    .line 30
    :goto_1
    if-eqz v4, :cond_1

    .line 32
    invoke-virtual {v4}, Landroidx/constraintlayout/compose/v;->b()Landroidx/constraintlayout/compose/q;

    .line 35
    move-result-object v5

    .line 36
    invoke-virtual {v1}, Landroidx/constraintlayout/compose/b0;->h()Landroidx/constraintlayout/compose/w;

    .line 39
    move-result-object v6

    .line 40
    invoke-virtual {v6, v5}, Landroidx/constraintlayout/compose/t;->b(Landroidx/constraintlayout/compose/p1;)Landroidx/constraintlayout/core/parser/h;

    .line 43
    move-result-object v6

    .line 44
    new-instance v7, Landroidx/constraintlayout/compose/p;

    .line 46
    invoke-virtual {v5}, Landroidx/constraintlayout/compose/q;->c()Ljava/lang/Object;

    .line 49
    move-result-object v5

    .line 50
    invoke-direct {v7, v5, v6}, Landroidx/constraintlayout/compose/p;-><init>(Ljava/lang/Object;Landroidx/constraintlayout/core/parser/h;)V

    .line 53
    invoke-virtual {v4}, Landroidx/constraintlayout/compose/v;->a()Lkotlin/jvm/functions/Function1;

    .line 56
    move-result-object v5

    .line 57
    invoke-interface {v5, v7}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    :cond_1
    invoke-static {v1}, Landroidx/constraintlayout/compose/b0;->c(Landroidx/constraintlayout/compose/b0;)Ljava/util/List;

    .line 63
    move-result-object v5

    .line 64
    invoke-interface {v5, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 67
    add-int/lit8 v3, v3, 0x1

    .line 69
    goto :goto_0

    .line 70
    :cond_2
    iget-object v0, p0, Landroidx/constraintlayout/compose/b0$a;->c:Landroidx/constraintlayout/compose/b0;

    .line 72
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/b0;->h()Landroidx/constraintlayout/compose/w;

    .line 75
    move-result-object v0

    .line 76
    iget-object v1, p0, Landroidx/constraintlayout/compose/b0$a;->d:Landroidx/constraintlayout/compose/x2;

    .line 78
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/compose/t;->a(Landroidx/constraintlayout/compose/x2;)V

    .line 81
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/b0$a;->d()V

    .line 4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object v0
.end method
