.class public final Landroidx/compose/runtime/u3$c;
.super Ljava/lang/Object;
.source "LinkComposer.kt"

# interfaces
.implements Landroidx/compose/runtime/o1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/runtime/u3;-><init>(Landroidx/compose/runtime/h;Landroidx/compose/runtime/m0;Ljava/util/Set;Landroidx/compose/runtime/composer/linkbuffer/r;Landroidx/compose/runtime/o;Landroidx/compose/runtime/o;Landroidx/compose/runtime/b1;Landroidx/compose/runtime/p0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\u0008\u00030\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\u0008\u00030\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0006\u00a8\u0006\u0008"
    }
    d2 = {
        "androidx/compose/runtime/u3$c",
        "Landroidx/compose/runtime/o1;",
        "Landroidx/compose/runtime/n1;",
        "derivedState",
        "",
        "b",
        "(Landroidx/compose/runtime/n1;)V",
        "a",
        "runtime"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/runtime/u3;


# direct methods
.method constructor <init>(Landroidx/compose/runtime/u3;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/u3$c;->a:Landroidx/compose/runtime/u3;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/runtime/n1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/n1<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/runtime/u3$c;->a:Landroidx/compose/runtime/u3;

    .line 3
    invoke-static {p1}, Landroidx/compose/runtime/u3;->d1(Landroidx/compose/runtime/u3;)I

    .line 6
    move-result p1

    .line 7
    iget-object v0, p0, Landroidx/compose/runtime/u3$c;->a:Landroidx/compose/runtime/u3;

    .line 9
    add-int/lit8 p1, p1, -0x1

    .line 11
    invoke-static {v0, p1}, Landroidx/compose/runtime/u3;->f1(Landroidx/compose/runtime/u3;I)V

    .line 14
    return-void
.end method

.method public b(Landroidx/compose/runtime/n1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/n1<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/runtime/u3$c;->a:Landroidx/compose/runtime/u3;

    .line 3
    invoke-static {p1}, Landroidx/compose/runtime/u3;->d1(Landroidx/compose/runtime/u3;)I

    .line 6
    move-result p1

    .line 7
    iget-object v0, p0, Landroidx/compose/runtime/u3$c;->a:Landroidx/compose/runtime/u3;

    .line 9
    add-int/lit8 p1, p1, 0x1

    .line 11
    invoke-static {v0, p1}, Landroidx/compose/runtime/u3;->f1(Landroidx/compose/runtime/u3;I)V

    .line 14
    return-void
.end method
