.class public abstract Landroidx/compose/runtime/e3;
.super Ljava/lang/Object;
.source "Composer.kt"

# interfaces
.implements Landroidx/compose/runtime/h0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0015\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008!\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H \u00a2\u0006\u0004\u0008\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H \u00a2\u0006\u0004\u0008\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H \u00a2\u0006\u0004\u0008\u0007\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0008H \u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H \u00a2\u0006\u0004\u0008\u000b\u0010\u0003J\u000f\u0010\u000c\u001a\u00020\u0004H \u00a2\u0006\u0004\u0008\u000c\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H \u00a2\u0006\u0004\u0008\r\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u000eH \u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u00020\u00132\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011H \u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u0016H \u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u00042\u000c\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u001aH \u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ@\u0010%\u001a\u00020\u00042\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00110\u001e2\u0011\u0010\"\u001a\r\u0012\u0004\u0012\u00020\u00040\u001a\u00a2\u0006\u0002\u0008!2\u0008\u0010$\u001a\u0004\u0018\u00010#H \u00a2\u0006\u0004\u0008%\u0010&J-\u0010\'\u001a\u00020\u00082\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00110\u001e2\u0008\u0010$\u001a\u0004\u0018\u00010#H \u00a2\u0006\u0004\u0008\'\u0010(J!\u0010+\u001a\u00020\u00082\u0006\u0010)\u001a\u00020\u001f2\u0008\u0010*\u001a\u0004\u0018\u00010\u0011H \u00a2\u0006\u0004\u0008+\u0010,J#\u0010-\u001a\u00020\u00042\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00110\u001eH \u00a2\u0006\u0004\u0008-\u0010.J\u000f\u0010/\u001a\u00020\u000eH!\u00a2\u0006\u0004\u0008/\u0010\u0010R\u0014\u00101\u001a\u00020\u00088 X\u00a0\u0004\u00a2\u0006\u0006\u001a\u0004\u00080\u0010\nR\u0014\u00103\u001a\u00020\u00088 X\u00a0\u0004\u00a2\u0006\u0006\u001a\u0004\u00082\u0010\nR\u0014\u00105\u001a\u00020\u00088 X\u00a0\u0004\u00a2\u0006\u0006\u001a\u0004\u00084\u0010\nR\u0016\u00108\u001a\u0004\u0018\u00010\u001f8 X\u00a0\u0004\u00a2\u0006\u0006\u001a\u0004\u00086\u00107R\u0016\u0010<\u001a\u0004\u0018\u0001098 X\u00a0\u0004\u00a2\u0006\u0006\u001a\u0004\u0008:\u0010;R\u0016\u0010@\u001a\u0004\u0018\u00010=8 X\u00a0\u0004\u00a2\u0006\u0006\u001a\u0004\u0008>\u0010?R\u0014\u0010B\u001a\u00020\u00088 X\u00a0\u0004\u00a2\u0006\u0006\u001a\u0004\u0008A\u0010\n\u00a8\u0006C"
    }
    d2 = {
        "Landroidx/compose/runtime/e3;",
        "Landroidx/compose/runtime/h0;",
        "<init>",
        "()V",
        "",
        "S0",
        "e",
        "a",
        "",
        "f",
        "()Z",
        "d",
        "c",
        "V0",
        "",
        "R0",
        "()I",
        "",
        "value",
        "Landroidx/compose/runtime/tooling/a;",
        "Q0",
        "(Ljava/lang/Object;)Landroidx/compose/runtime/tooling/a;",
        "",
        "Landroidx/compose/runtime/tooling/d;",
        "N0",
        "()Ljava/util/List;",
        "Lkotlin/Function0;",
        "block",
        "O0",
        "(Lkotlin/jvm/functions/Function0;)V",
        "Landroidx/compose/runtime/collection/i;",
        "Landroidx/compose/runtime/m6;",
        "invalidationsRequested",
        "Landroidx/compose/runtime/q;",
        "content",
        "Landroidx/compose/runtime/p7;",
        "shouldPause",
        "b",
        "(Landroidx/collection/r2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/p7;)V",
        "P0",
        "(Landroidx/collection/r2;Landroidx/compose/runtime/p7;)Z",
        "scope",
        "instance",
        "T0",
        "(Landroidx/compose/runtime/m6;Ljava/lang/Object;)Z",
        "U0",
        "(Landroidx/collection/r2;)V",
        "M0",
        "g",
        "areChildrenComposing",
        "L0",
        "isComposing",
        "J0",
        "hasPendingChanges",
        "h",
        "()Landroidx/compose/runtime/m6;",
        "currentRecomposeScope",
        "Landroidx/compose/runtime/tooling/n;",
        "I0",
        "()Landroidx/compose/runtime/tooling/n;",
        "errorContext",
        "Landroidx/compose/runtime/o;",
        "H0",
        "()Landroidx/compose/runtime/o;",
        "deferredChanges",
        "K0",
        "sourceMarkersEnabled",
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


# static fields
.field public static final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public abstract H0()Landroidx/compose/runtime/o;
    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract I0()Landroidx/compose/runtime/tooling/n;
    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract J0()Z
.end method

.method public abstract K0()Z
.end method

.method public abstract L0()Z
.end method

.method public abstract M0()I
    .annotation build Lqd/p;
    .end annotation
.end method

.method public abstract N0()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/runtime/tooling/d;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract O0(Lkotlin/jvm/functions/Function0;)V
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract P0(Landroidx/collection/r2;Landroidx/compose/runtime/p7;)Z
    .param p1    # Landroidx/collection/r2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/p7;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;",
            "Landroidx/compose/runtime/p7;",
            ")Z"
        }
    .end annotation
.end method

.method public abstract Q0(Ljava/lang/Object;)Landroidx/compose/runtime/tooling/a;
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract R0()I
.end method

.method public abstract S0()V
.end method

.method public abstract T0(Landroidx/compose/runtime/m6;Ljava/lang/Object;)Z
    .param p1    # Landroidx/compose/runtime/m6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public abstract U0(Landroidx/collection/r2;)V
    .param p1    # Landroidx/collection/r2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract V0()V
.end method

.method public abstract a()V
.end method

.method public abstract b(Landroidx/collection/r2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/p7;)V
    .param p1    # Landroidx/collection/r2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/p7;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/p7;",
            ")V"
        }
    .end annotation
.end method

.method public abstract c()V
.end method

.method public abstract d()V
.end method

.method public abstract e()V
.end method

.method public abstract f()Z
.end method

.method public abstract g()Z
.end method

.method public abstract h()Landroidx/compose/runtime/m6;
    .annotation build Lqd/m;
    .end annotation
.end method
