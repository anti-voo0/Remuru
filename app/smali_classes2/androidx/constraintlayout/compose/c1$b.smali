.class final Landroidx/constraintlayout/compose/c1$b;
.super Ljava/lang/Object;
.source "MotionLayout.kt"

# interfaces
.implements Landroidx/constraintlayout/compose/s2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/c1;-><init>(Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMotionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/InvalidationStrategy$shouldInvalidate$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1651:1\n1#2:1652\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Landroidx/compose/ui/unit/c;",
        "old",
        "new",
        "",
        "a",
        "(JJ)Z"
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
        "SMAP\nMotionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/InvalidationStrategy$shouldInvalidate$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1651:1\n1#2:1652\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/constraintlayout/compose/c1;


# direct methods
.method constructor <init>(Landroidx/constraintlayout/compose/c1;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/c1$b;->a:Landroidx/constraintlayout/compose/c1;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final a(JJ)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/c1$b;->a:Landroidx/constraintlayout/compose/c1;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/c1;->c()Lkotlin/jvm/functions/Function3;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/constraintlayout/compose/c1$b;->a:Landroidx/constraintlayout/compose/c1;

    .line 9
    invoke-static {v1}, Landroidx/constraintlayout/compose/c1;->b(Landroidx/constraintlayout/compose/c1;)Landroidx/constraintlayout/compose/d1;

    .line 12
    move-result-object v1

    .line 13
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->a(J)Landroidx/compose/ui/unit/c;

    .line 16
    move-result-object p1

    .line 17
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->a(J)Landroidx/compose/ui/unit/c;

    .line 20
    move-result-object p2

    .line 21
    invoke-interface {v0, v1, p1, p2}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Ljava/lang/Boolean;

    .line 27
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 30
    move-result p1

    .line 31
    return p1
.end method
