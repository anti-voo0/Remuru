.class final Landroidx/compose/foundation/text/contextmenu/internal/k$a;
.super Ljava/lang/Object;
.source "AndroidTextContextMenuToolbarProvider.android.kt"

# interfaces
.implements Landroidx/compose/foundation/text/contextmenu/internal/v0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/foundation/text/contextmenu/internal/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidTextContextMenuToolbarProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider$TextActionModeCallbackImpl\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,514:1\n35#2,5:515\n1#3:520\n*S KotlinDebug\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider$TextActionModeCallbackImpl\n*L\n284#1:515,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u000b\u0008\u0002\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0008\u0010\n\u001a\u0004\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010 R\u001a\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"R\u001c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\"R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010$R\u0018\u0010\'\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008%\u0010&\u00a8\u0006("
    }
    d2 = {
        "Landroidx/compose/foundation/text/contextmenu/internal/k$a;",
        "Landroidx/compose/foundation/text/contextmenu/internal/v0;",
        "La0/h;",
        "session",
        "Lkotlin/Function0;",
        "La0/d;",
        "dataBuilder",
        "Lo0/j;",
        "positioner",
        "Landroid/view/View;",
        "view",
        "<init>",
        "(La0/h;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroid/view/View;)V",
        "Landroid/view/Menu;",
        "menu",
        "",
        "c",
        "(Landroid/view/Menu;)Z",
        "Landroid/view/ActionMode;",
        "mode",
        "a",
        "(Landroid/view/ActionMode;Landroid/view/View;)Lo0/j;",
        "onCreateActionMode",
        "(Landroid/view/ActionMode;Landroid/view/Menu;)Z",
        "onPrepareActionMode",
        "Landroid/view/MenuItem;",
        "item",
        "onActionItemClicked",
        "(Landroid/view/ActionMode;Landroid/view/MenuItem;)Z",
        "",
        "onDestroyActionMode",
        "(Landroid/view/ActionMode;)V",
        "La0/h;",
        "b",
        "Lkotlin/jvm/functions/Function0;",
        "d",
        "Landroid/view/View;",
        "e",
        "La0/d;",
        "previousData",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAndroidTextContextMenuToolbarProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider$TextActionModeCallbackImpl\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,514:1\n35#2,5:515\n1#3:520\n*S KotlinDebug\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider$TextActionModeCallbackImpl\n*L\n284#1:515,5\n*E\n"
    }
.end annotation


# instance fields
.field private final a:La0/h;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "La0/d;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lo0/j;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroid/view/View;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:La0/d;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(La0/h;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroid/view/View;)V
    .locals 0
    .param p1    # La0/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La0/h;",
            "Lkotlin/jvm/functions/Function0<",
            "La0/d;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lo0/j;",
            ">;",
            "Landroid/view/View;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$a;->a:La0/h;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$a;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$a;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$a;->d:Landroid/view/View;

    .line 12
    return-void
.end method

.method public static synthetic b(La0/b;Landroidx/compose/foundation/text/contextmenu/internal/k$a;Landroid/view/MenuItem;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/contextmenu/internal/k$a;->d(La0/b;Landroidx/compose/foundation/text/contextmenu/internal/k$a;Landroid/view/MenuItem;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method private final c(Landroid/view/Menu;)Z
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$a;->b:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, La0/d;

    .line 9
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$a;->e:La0/d;

    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v1, :cond_0

    .line 18
    return v2

    .line 19
    :cond_0
    invoke-interface {p1}, Landroid/view/Menu;->clear()V

    .line 22
    invoke-virtual {v0}, La0/d;->b()Ljava/util/List;

    .line 25
    move-result-object v0

    .line 26
    move-object v1, v0

    .line 27
    check-cast v1, Ljava/util/Collection;

    .line 29
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 32
    move-result v1

    .line 33
    const/4 v3, 0x1

    .line 34
    move v6, v3

    .line 35
    move v10, v6

    .line 36
    :goto_0
    if-ge v2, v1, :cond_9

    .line 38
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    move-result-object v4

    .line 42
    check-cast v4, La0/b;

    .line 44
    instance-of v5, v4, La0/e;

    .line 46
    if-eqz v5, :cond_6

    .line 48
    add-int/lit8 v5, v6, 0x1

    .line 50
    invoke-virtual {v4}, La0/b;->a()Ljava/lang/Object;

    .line 53
    move-result-object v7

    .line 54
    sget-object v8, La0/f;->a:La0/f;

    .line 56
    invoke-virtual {v8}, La0/f;->c()Ljava/lang/Object;

    .line 59
    move-result-object v9

    .line 60
    invoke-static {v7, v9}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 63
    move-result v9

    .line 64
    if-eqz v9, :cond_1

    .line 66
    const v7, 0x1020020

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    invoke-virtual {v8}, La0/f;->b()Ljava/lang/Object;

    .line 73
    move-result-object v9

    .line 74
    invoke-static {v7, v9}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 77
    move-result v9

    .line 78
    if-eqz v9, :cond_2

    .line 80
    const v7, 0x1020021

    .line 83
    goto :goto_1

    .line 84
    :cond_2
    invoke-virtual {v8}, La0/f;->d()Ljava/lang/Object;

    .line 87
    move-result-object v9

    .line 88
    invoke-static {v7, v9}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    move-result v9

    .line 92
    if-eqz v9, :cond_3

    .line 94
    const v7, 0x1020022

    .line 97
    goto :goto_1

    .line 98
    :cond_3
    invoke-virtual {v8}, La0/f;->e()Ljava/lang/Object;

    .line 101
    move-result-object v9

    .line 102
    invoke-static {v7, v9}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 105
    move-result v9

    .line 106
    if-eqz v9, :cond_4

    .line 108
    const v7, 0x102001f

    .line 111
    goto :goto_1

    .line 112
    :cond_4
    invoke-virtual {v8}, La0/f;->a()Ljava/lang/Object;

    .line 115
    move-result-object v8

    .line 116
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 119
    move-result v7

    .line 120
    if-eqz v7, :cond_5

    .line 122
    const v7, 0x1020043

    .line 125
    goto :goto_1

    .line 126
    :cond_5
    move v7, v6

    .line 127
    :goto_1
    move-object v8, v4

    .line 128
    check-cast v8, La0/e;

    .line 130
    invoke-virtual {v8}, La0/e;->b()Ljava/lang/String;

    .line 133
    move-result-object v8

    .line 134
    invoke-interface {p1, v10, v7, v6, v8}, Landroid/view/Menu;->add(IIILjava/lang/CharSequence;)Landroid/view/MenuItem;

    .line 137
    move-result-object v6

    .line 138
    const/4 v7, 0x2

    .line 139
    invoke-interface {v6, v7}, Landroid/view/MenuItem;->setShowAsAction(I)V

    .line 142
    new-instance v7, Landroidx/compose/foundation/text/contextmenu/internal/j;

    .line 144
    invoke-direct {v7, v4, p0}, Landroidx/compose/foundation/text/contextmenu/internal/j;-><init>(La0/b;Landroidx/compose/foundation/text/contextmenu/internal/k$a;)V

    .line 147
    invoke-interface {v6, v7}, Landroid/view/MenuItem;->setOnMenuItemClickListener(Landroid/view/MenuItem$OnMenuItemClickListener;)Landroid/view/MenuItem;

    .line 150
    move v6, v5

    .line 151
    goto :goto_2

    .line 152
    :cond_6
    instance-of v5, v4, La0/i;

    .line 154
    if-eqz v5, :cond_7

    .line 156
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 158
    const/16 v7, 0x1c

    .line 160
    if-lt v5, v7, :cond_8

    .line 162
    add-int/lit8 v11, v6, 0x1

    .line 164
    move-object v5, v4

    .line 165
    sget-object v4, Landroidx/compose/foundation/text/contextmenu/internal/q1;->a:Landroidx/compose/foundation/text/contextmenu/internal/q1;

    .line 167
    iget-object v7, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$a;->d:Landroid/view/View;

    .line 169
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 172
    move-result-object v7

    .line 173
    check-cast v5, La0/i;

    .line 175
    invoke-virtual {v5}, La0/i;->c()Landroid/view/textclassifier/TextClassification;

    .line 178
    move-result-object v8

    .line 179
    invoke-virtual {v5}, La0/i;->b()I

    .line 182
    move-result v9

    .line 183
    move-object v5, p1

    .line 184
    invoke-virtual/range {v4 .. v9}, Landroidx/compose/foundation/text/contextmenu/internal/q1;->e(Landroid/view/Menu;ILandroid/content/Context;Landroid/view/textclassifier/TextClassification;I)V

    .line 187
    move v6, v11

    .line 188
    goto :goto_2

    .line 189
    :cond_7
    move-object v5, v4

    .line 190
    nop

    .line 191
    instance-of v4, v5, La0/g;

    .line 193
    if-eqz v4, :cond_8

    .line 195
    add-int/lit8 v10, v10, 0x1

    .line 197
    :cond_8
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 199
    goto/16 :goto_0

    .line 201
    :cond_9
    return v3
.end method

.method private static final d(La0/b;Landroidx/compose/foundation/text/contextmenu/internal/k$a;Landroid/view/MenuItem;)Z
    .locals 0

    .prologue
    .line 1
    check-cast p0, La0/e;

    .line 3
    invoke-virtual {p0}, La0/e;->d()Lkotlin/jvm/functions/Function1;

    .line 6
    move-result-object p0

    .line 7
    iget-object p1, p1, Landroidx/compose/foundation/text/contextmenu/internal/k$a;->a:La0/h;

    .line 9
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    const/4 p0, 0x1

    .line 13
    return p0
.end method


# virtual methods
.method public a(Landroid/view/ActionMode;Landroid/view/View;)Lo0/j;
    .locals 0
    .param p1    # Landroid/view/ActionMode;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$a;->c:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lo0/j;

    .line 9
    return-object p1
.end method

.method public onActionItemClicked(Landroid/view/ActionMode;Landroid/view/MenuItem;)Z
    .locals 0
    .param p1    # Landroid/view/ActionMode;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/view/MenuItem;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public onCreateActionMode(Landroid/view/ActionMode;Landroid/view/Menu;)Z
    .locals 0
    .param p1    # Landroid/view/ActionMode;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/view/Menu;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p2}, Landroidx/compose/foundation/text/contextmenu/internal/k$a;->c(Landroid/view/Menu;)Z

    .line 4
    invoke-interface {p2}, Landroid/view/Menu;->size()I

    .line 7
    move-result p1

    .line 8
    if-lez p1, :cond_0

    .line 10
    const/4 p1, 0x1

    .line 11
    return p1

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return p1
.end method

.method public onDestroyActionMode(Landroid/view/ActionMode;)V
    .locals 0
    .param p1    # Landroid/view/ActionMode;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$a;->a:La0/h;

    .line 3
    invoke-interface {p1}, La0/h;->close()V

    .line 6
    return-void
.end method

.method public onPrepareActionMode(Landroid/view/ActionMode;Landroid/view/Menu;)Z
    .locals 0
    .param p1    # Landroid/view/ActionMode;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/view/Menu;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p2}, Landroidx/compose/foundation/text/contextmenu/internal/k$a;->c(Landroid/view/Menu;)Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method
