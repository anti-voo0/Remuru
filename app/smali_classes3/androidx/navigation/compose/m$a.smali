.class final Landroidx/navigation/compose/m$a;
.super Ljava/lang/Object;
.source "DialogHost.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/navigation/compose/m;->f(Landroidx/navigation/compose/n;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDialogHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogHost.kt\nandroidx/navigation/compose/DialogHostKt$DialogHost$1$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,137:1\n1225#2,6:138\n64#3,5:144\n*S KotlinDebug\n*F\n+ 1 DialogHost.kt\nandroidx/navigation/compose/DialogHostKt$DialogHost$1$2\n*L\n56#1:138,6\n58#1:144,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nDialogHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogHost.kt\nandroidx/navigation/compose/DialogHostKt$DialogHost$1$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,137:1\n1225#2,6:138\n64#3,5:144\n*S KotlinDebug\n*F\n+ 1 DialogHost.kt\nandroidx/navigation/compose/DialogHostKt$DialogHost$1$2\n*L\n56#1:138,6\n58#1:144,5\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/navigation/p0;

.field final synthetic b:Landroidx/navigation/compose/n;

.field final synthetic c:Landroidx/compose/runtime/saveable/n;

.field final synthetic d:Landroidx/compose/runtime/snapshots/SnapshotStateList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/snapshots/SnapshotStateList<",
            "Landroidx/navigation/p0;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Landroidx/navigation/compose/n$b;


# direct methods
.method constructor <init>(Landroidx/navigation/p0;Landroidx/navigation/compose/n;Landroidx/compose/runtime/saveable/n;Landroidx/compose/runtime/snapshots/SnapshotStateList;Landroidx/navigation/compose/n$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/navigation/p0;",
            "Landroidx/navigation/compose/n;",
            "Landroidx/compose/runtime/saveable/n;",
            "Landroidx/compose/runtime/snapshots/SnapshotStateList<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/navigation/compose/n$b;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/navigation/compose/m$a;->a:Landroidx/navigation/p0;

    .line 3
    iput-object p2, p0, Landroidx/navigation/compose/m$a;->b:Landroidx/navigation/compose/n;

    .line 5
    iput-object p3, p0, Landroidx/navigation/compose/m$a;->c:Landroidx/compose/runtime/saveable/n;

    .line 7
    iput-object p4, p0, Landroidx/navigation/compose/m$a;->d:Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 9
    iput-object p5, p0, Landroidx/navigation/compose/m$a;->e:Landroidx/navigation/compose/n$b;

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    return-void
.end method

.method public static synthetic d(Landroidx/compose/runtime/snapshots/SnapshotStateList;Landroidx/navigation/p0;Landroidx/navigation/compose/n;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/navigation/compose/m$a;->h(Landroidx/compose/runtime/snapshots/SnapshotStateList;Landroidx/navigation/p0;Landroidx/navigation/compose/n;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final h(Landroidx/compose/runtime/snapshots/SnapshotStateList;Landroidx/navigation/p0;Landroidx/navigation/compose/n;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/runtime/snapshots/SnapshotStateList;->add(Ljava/lang/Object;)Z

    .line 4
    new-instance p3, Landroidx/navigation/compose/m$a$b;

    .line 6
    invoke-direct {p3, p2, p1, p0}, Landroidx/navigation/compose/m$a$b;-><init>(Landroidx/navigation/compose/n;Landroidx/navigation/p0;Landroidx/compose/runtime/snapshots/SnapshotStateList;)V

    .line 9
    return-object p3
.end method


# virtual methods
.method public final e(Landroidx/compose/runtime/h0;I)V
    .locals 5
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p2, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_1

    .line 6
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->n()Z

    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 16
    return-void

    .line 17
    :cond_1
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_2

    .line 23
    const-string v0, "androidx.navigation.compose.DialogHost.<anonymous>.<anonymous> (DialogHost.kt:55)"

    .line 25
    const v1, 0x43541ebc

    .line 28
    const/4 v2, -0x1

    .line 29
    invoke-static {v1, p2, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 32
    :cond_2
    iget-object p2, p0, Landroidx/navigation/compose/m$a;->a:Landroidx/navigation/p0;

    .line 34
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 37
    move-result v0

    .line 38
    iget-object v1, p0, Landroidx/navigation/compose/m$a;->b:Landroidx/navigation/compose/n;

    .line 40
    invoke-interface {p1, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 43
    move-result v1

    .line 44
    or-int/2addr v0, v1

    .line 45
    iget-object v1, p0, Landroidx/navigation/compose/m$a;->d:Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 47
    iget-object v2, p0, Landroidx/navigation/compose/m$a;->a:Landroidx/navigation/p0;

    .line 49
    iget-object v3, p0, Landroidx/navigation/compose/m$a;->b:Landroidx/navigation/compose/n;

    .line 51
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 54
    move-result-object v4

    .line 55
    if-nez v0, :cond_3

    .line 57
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 59
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 62
    move-result-object v0

    .line 63
    if-ne v4, v0, :cond_4

    .line 65
    :cond_3
    new-instance v4, Landroidx/navigation/compose/l;

    .line 67
    invoke-direct {v4, v1, v2, v3}, Landroidx/navigation/compose/l;-><init>(Landroidx/compose/runtime/snapshots/SnapshotStateList;Landroidx/navigation/p0;Landroidx/navigation/compose/n;)V

    .line 70
    invoke-interface {p1, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 73
    :cond_4
    check-cast v4, Lkotlin/jvm/functions/Function1;

    .line 75
    const/4 v0, 0x0

    .line 76
    invoke-static {p2, v4, p1, v0}, Landroidx/compose/runtime/y1;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 79
    iget-object p2, p0, Landroidx/navigation/compose/m$a;->a:Landroidx/navigation/p0;

    .line 81
    iget-object v0, p0, Landroidx/navigation/compose/m$a;->c:Landroidx/compose/runtime/saveable/n;

    .line 83
    new-instance v1, Landroidx/navigation/compose/m$a$a;

    .line 85
    iget-object v2, p0, Landroidx/navigation/compose/m$a;->e:Landroidx/navigation/compose/n$b;

    .line 87
    invoke-direct {v1, v2, p2}, Landroidx/navigation/compose/m$a$a;-><init>(Landroidx/navigation/compose/n$b;Landroidx/navigation/p0;)V

    .line 90
    const v2, -0x1da93fb4

    .line 93
    const/4 v3, 0x1

    .line 94
    const/16 v4, 0x36

    .line 96
    invoke-static {v2, v3, v1, p1, v4}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 99
    move-result-object v1

    .line 100
    const/16 v2, 0x180

    .line 102
    invoke-static {p2, v0, v1, p1, v2}, Landroidx/navigation/compose/s;->d(Landroidx/navigation/p0;Landroidx/compose/runtime/saveable/n;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 105
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 108
    move-result p1

    .line 109
    if-eqz p1, :cond_5

    .line 111
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 114
    :cond_5
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, p2}, Landroidx/navigation/compose/m$a;->e(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
