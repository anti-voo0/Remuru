.class public final Landroidx/constraintlayout/compose/g3;
.super Ljava/lang/Object;
.source "Transition.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/constraintlayout/compose/TransitionKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0001\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "",
        "content",
        "Landroidx/constraintlayout/compose/d3;",
        "a",
        "(Ljava/lang/String;)Landroidx/constraintlayout/compose/d3;",
        "constraintlayout-compose_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/constraintlayout/compose/TransitionKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Ljava/lang/String;)Landroidx/constraintlayout/compose/d3;
    .locals 1
    .param p0    # Ljava/lang/String;
        .annotation build Lorg/intellij/lang/annotations/d;
            value = "json5"
        .end annotation

        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ComposableNaming"
        }
    .end annotation

    .annotation build Landroidx/constraintlayout/compose/s0;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-static {p0}, Landroidx/constraintlayout/core/parser/i;->d(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/h;

    .line 4
    move-result-object p0
    :try_end_0
    .catch Landroidx/constraintlayout/core/parser/CLParsingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    goto :goto_0

    .line 6
    :catch_0
    move-exception p0

    .line 7
    invoke-virtual {p0}, Landroidx/constraintlayout/core/parser/CLParsingException;->toString()Ljava/lang/String;

    .line 10
    const/4 p0, 0x0

    .line 11
    :goto_0
    if-eqz p0, :cond_0

    .line 13
    new-instance v0, Landroidx/constraintlayout/compose/f3;

    .line 15
    invoke-direct {v0, p0}, Landroidx/constraintlayout/compose/f3;-><init>(Landroidx/constraintlayout/core/parser/h;)V

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    sget-object p0, Landroidx/constraintlayout/compose/f3;->b:Landroidx/constraintlayout/compose/f3$a;

    .line 21
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Landroidx/constraintlayout/compose/f3;->c()Landroidx/constraintlayout/compose/f3;

    .line 27
    move-result-object v0

    .line 28
    :goto_1
    return-object v0
.end method
