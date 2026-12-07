.class final Landroidx/compose/ui/node/x0$d;
.super Lkotlin/jvm/internal/Lambda;
.source "LookaheadPassDelegate.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/node/x0;-><init>(Landroidx/compose/ui/node/q0;)V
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
    value = "SMAP\nLookaheadPassDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadPassDelegate.kt\nandroidx/compose/ui/node/LookaheadPassDelegate$layoutModifierBlock$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,874:1\n1#2:875\n*E\n"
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
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nLookaheadPassDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadPassDelegate.kt\nandroidx/compose/ui/node/LookaheadPassDelegate$layoutModifierBlock$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,874:1\n1#2:875\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/node/x0;


# direct methods
.method constructor <init>(Landroidx/compose/ui/node/x0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/x0$d;->b:Landroidx/compose/ui/node/x0;

    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0$d;->b:Landroidx/compose/ui/node/x0;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/node/x0;->R1(Landroidx/compose/ui/node/x0;)Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroidx/compose/ui/node/r0;->a(Landroidx/compose/ui/node/l0;)Z

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_0

    .line 14
    iget-object v0, p0, Landroidx/compose/ui/node/x0$d;->b:Landroidx/compose/ui/node/x0;

    .line 16
    invoke-static {v0}, Landroidx/compose/ui/node/x0;->S1(Landroidx/compose/ui/node/x0;)Landroidx/compose/ui/node/q0;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->h()Z

    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 26
    iget-object v0, p0, Landroidx/compose/ui/node/x0$d;->b:Landroidx/compose/ui/node/x0;

    .line 28
    invoke-static {v0}, Landroidx/compose/ui/node/x0;->V1(Landroidx/compose/ui/node/x0;)Landroidx/compose/ui/node/m1;

    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->y6()Landroidx/compose/ui/node/m1;

    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_1

    .line 38
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 41
    move-result-object v0

    .line 42
    if-eqz v0, :cond_1

    .line 44
    invoke-virtual {v0}, Landroidx/compose/ui/node/u0;->F2()Landroidx/compose/ui/layout/t2$a;

    .line 47
    move-result-object v1

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/x0$d;->b:Landroidx/compose/ui/node/x0;

    .line 51
    invoke-static {v0}, Landroidx/compose/ui/node/x0;->V1(Landroidx/compose/ui/node/x0;)Landroidx/compose/ui/node/m1;

    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->y6()Landroidx/compose/ui/node/m1;

    .line 58
    move-result-object v0

    .line 59
    if-eqz v0, :cond_1

    .line 61
    invoke-virtual {v0}, Landroidx/compose/ui/node/u0;->F2()Landroidx/compose/ui/layout/t2$a;

    .line 64
    move-result-object v1

    .line 65
    :cond_1
    :goto_0
    if-nez v1, :cond_2

    .line 67
    iget-object v0, p0, Landroidx/compose/ui/node/x0$d;->b:Landroidx/compose/ui/node/x0;

    .line 69
    invoke-static {v0}, Landroidx/compose/ui/node/x0;->R1(Landroidx/compose/ui/node/x0;)Landroidx/compose/ui/node/l0;

    .line 72
    move-result-object v0

    .line 73
    invoke-static {v0}, Landroidx/compose/ui/node/p0;->c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;

    .line 76
    move-result-object v0

    .line 77
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->k0()Landroidx/compose/ui/layout/t2$a;

    .line 80
    move-result-object v1

    .line 81
    :cond_2
    move-object v2, v1

    .line 82
    iget-object v0, p0, Landroidx/compose/ui/node/x0$d;->b:Landroidx/compose/ui/node/x0;

    .line 84
    invoke-static {v0}, Landroidx/compose/ui/node/x0;->V1(Landroidx/compose/ui/node/x0;)Landroidx/compose/ui/node/m1;

    .line 87
    move-result-object v1

    .line 88
    invoke-virtual {v1}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 91
    move-result-object v3

    .line 92
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 95
    invoke-static {v0}, Landroidx/compose/ui/node/x0;->P1(Landroidx/compose/ui/node/x0;)J

    .line 98
    move-result-wide v4

    .line 99
    const/4 v8, 0x0

    .line 100
    const/4 v6, 0x0

    .line 101
    const/4 v7, 0x2

    .line 102
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/t2$a;->T(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;JFILjava/lang/Object;)V

    .line 105
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/x0$d;->d()V

    .line 4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object v0
.end method
