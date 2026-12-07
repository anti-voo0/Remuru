.class public final Landroidx/compose/runtime/h0$a;
.super Ljava/lang/Object;
.source "Composer.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/runtime/h0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0008\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\u00020\u00018\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "Landroidx/compose/runtime/h0$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/runtime/f1;",
        "tracer",
        "",
        "d",
        "(Landroidx/compose/runtime/f1;)V",
        "Landroidx/compose/runtime/tooling/f;",
        "mode",
        "c",
        "(I)V",
        "",
        "enabled",
        "b",
        "(Z)V",
        "Ljava/lang/Object;",
        "a",
        "()Ljava/lang/Object;",
        "Empty",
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
.field static final synthetic a:Landroidx/compose/runtime/h0$a;

.field private static final b:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/h0$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/runtime/h0$a;->a:Landroidx/compose/runtime/h0$a;

    .line 8
    new-instance v0, Landroidx/compose/runtime/h0$a$a;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    sput-object v0, Landroidx/compose/runtime/h0$a;->b:Ljava/lang/Object;

    .line 15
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
.method public final a()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/h0$a;->b:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public final b(Z)V
    .locals 0
    .annotation build Landroidx/compose/runtime/a2;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Use setDiagnosticStackTraceMode instead"
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    sget-object p1, Landroidx/compose/runtime/tooling/f;->b:Landroidx/compose/runtime/tooling/f$a;

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Landroidx/compose/runtime/tooling/f;->c()I

    .line 11
    move-result p1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget-object p1, Landroidx/compose/runtime/tooling/f;->b:Landroidx/compose/runtime/tooling/f$a;

    .line 15
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Landroidx/compose/runtime/tooling/f;->b()I

    .line 21
    move-result p1

    .line 22
    :goto_0
    invoke-static {p1}, Landroidx/compose/runtime/j0;->L(I)V

    .line 25
    return-void
.end method

.method public final c(I)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/runtime/j0;->L(I)V

    .line 4
    return-void
.end method

.method public final d(Landroidx/compose/runtime/f1;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/f1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/d3;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/runtime/j0;->b(Landroidx/compose/runtime/f1;)V

    .line 4
    return-void
.end method
