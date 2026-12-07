.class public final Landroidx/compose/runtime/composer/linkbuffer/z;
.super Ljava/lang/Object;
.source "SlotTableEditor.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSlotTableEditor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTableEditor.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableEditorKt\n+ 2 GroupFlags.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupFlagsKt\n*L\n1#1,825:1\n178#2:826\n*S KotlinDebug\n*F\n+ 1 SlotTableEditor.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableEditorKt\n*L\n788#1:826\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0005\u001a/\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b*\u00020\u00002\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\tH\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/linkbuffer/w;",
        "Le0/e;",
        "rememberManager",
        "",
        "g",
        "(Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;)V",
        "e",
        "",
        "child",
        "",
        "group",
        "",
        "Landroidx/compose/runtime/tooling/d;",
        "c",
        "(Landroidx/compose/runtime/composer/linkbuffer/w;Ljava/lang/Object;I)Ljava/util/List;",
        "runtime"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSlotTableEditor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTableEditor.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableEditorKt\n+ 2 GroupFlags.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupFlagsKt\n*L\n1#1,825:1\n178#2:826\n*S KotlinDebug\n*F\n+ 1 SlotTableEditor.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableEditorKt\n*L\n788#1:826\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;IILjava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/runtime/composer/linkbuffer/z;->f(Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;IILjava/lang/Object;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b(Le0/e;IILjava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/runtime/composer/linkbuffer/z;->h(Le0/e;IILjava/lang/Object;)Z

    .line 4
    const/4 p0, 0x0

    .line 5
    return p0
.end method

.method public static final c(Landroidx/compose/runtime/composer/linkbuffer/w;Ljava/lang/Object;I)Ljava/util/List;
    .locals 2
    .param p0    # Landroidx/compose/runtime/composer/linkbuffer/w;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/composer/linkbuffer/w;",
            "Ljava/lang/Object;",
            "I)",
            "Ljava/util/List<",
            "Landroidx/compose/runtime/tooling/d;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/w;->x()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/w;->y()Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/w;->s()Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Landroidx/compose/runtime/composer/linkbuffer/e;

    .line 23
    invoke-direct {v1, p0}, Landroidx/compose/runtime/composer/linkbuffer/e;-><init>(Landroidx/compose/runtime/composer/linkbuffer/w;)V

    .line 26
    invoke-static {v0, p2, p1, v1}, Landroidx/compose/runtime/composer/linkbuffer/s;->h(Landroidx/compose/runtime/composer/linkbuffer/t;ILjava/lang/Object;Landroidx/compose/runtime/tooling/b;)Ljava/util/List;

    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_0
    sget-object p0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 33
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/runtime/composer/linkbuffer/w;Ljava/lang/Object;IILjava/lang/Object;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 8
    if-eqz p3, :cond_1

    .line 10
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/w;->m()I

    .line 13
    move-result p2

    .line 14
    :cond_1
    invoke-static {p0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/z;->c(Landroidx/compose/runtime/composer/linkbuffer/w;Ljava/lang/Object;I)Ljava/util/List;

    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static final e(Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;)V
    .locals 2
    .param p0    # Landroidx/compose/runtime/composer/linkbuffer/w;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Le0/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/w;->m()I

    .line 4
    move-result v0

    .line 5
    new-instance v1, Landroidx/compose/runtime/composer/linkbuffer/x;

    .line 7
    invoke-direct {v1, p0, p1}, Landroidx/compose/runtime/composer/linkbuffer/x;-><init>(Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;)V

    .line 10
    invoke-virtual {p0, v0, v1}, Landroidx/compose/runtime/composer/linkbuffer/w;->f0(ILandroidx/compose/runtime/composer/linkbuffer/w$a;)V

    .line 13
    return-void
.end method

.method private static final f(Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;IILjava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    instance-of v0, p4, Landroidx/compose/runtime/c0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p0, p2}, Landroidx/compose/runtime/composer/linkbuffer/w;->i(I)I

    .line 8
    if-nez p3, :cond_2

    .line 10
    check-cast p4, Landroidx/compose/runtime/c0;

    .line 12
    invoke-interface {p1, p4}, Le0/e;->b(Landroidx/compose/runtime/c0;)V

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    instance-of p0, p4, Landroidx/compose/runtime/m7;

    .line 18
    if-nez p0, :cond_2

    .line 20
    instance-of p0, p4, Landroidx/compose/runtime/g7;

    .line 22
    const/4 p2, 0x1

    .line 23
    if-eqz p0, :cond_1

    .line 25
    check-cast p4, Landroidx/compose/runtime/g7;

    .line 27
    invoke-interface {p1, p4}, Le0/e;->d(Landroidx/compose/runtime/g7;)V

    .line 30
    return p2

    .line 31
    :cond_1
    instance-of p0, p4, Landroidx/compose/runtime/m6;

    .line 33
    if-eqz p0, :cond_2

    .line 35
    check-cast p4, Landroidx/compose/runtime/m6;

    .line 37
    invoke-virtual {p4}, Landroidx/compose/runtime/m6;->E()V

    .line 40
    return p2

    .line 41
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 42
    return p0
.end method

.method public static final g(Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;)V
    .locals 2
    .param p0    # Landroidx/compose/runtime/composer/linkbuffer/w;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Le0/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/w;->m()I

    .line 4
    move-result v0

    .line 5
    new-instance v1, Landroidx/compose/runtime/composer/linkbuffer/y;

    .line 7
    invoke-direct {v1, p1}, Landroidx/compose/runtime/composer/linkbuffer/y;-><init>(Le0/e;)V

    .line 10
    invoke-virtual {p0, v0, v1}, Landroidx/compose/runtime/composer/linkbuffer/w;->f0(ILandroidx/compose/runtime/composer/linkbuffer/w$a;)V

    .line 13
    const/4 p1, 0x1

    .line 14
    const/4 v0, 0x0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static {p0, v1, p1, v0}, Landroidx/compose/runtime/composer/linkbuffer/w;->R(Landroidx/compose/runtime/composer/linkbuffer/w;ZILjava/lang/Object;)V

    .line 19
    return-void
.end method

.method private static final h(Le0/e;IILjava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    instance-of p1, p3, Landroidx/compose/runtime/c0;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    move-object p1, p3

    .line 6
    check-cast p1, Landroidx/compose/runtime/c0;

    .line 8
    invoke-interface {p0, p1}, Le0/e;->f(Landroidx/compose/runtime/c0;)V

    .line 11
    :cond_0
    instance-of p1, p3, Landroidx/compose/runtime/g7;

    .line 13
    if-eqz p1, :cond_1

    .line 15
    move-object p1, p3

    .line 16
    check-cast p1, Landroidx/compose/runtime/g7;

    .line 18
    invoke-interface {p0, p1}, Le0/e;->d(Landroidx/compose/runtime/g7;)V

    .line 21
    :cond_1
    instance-of p0, p3, Landroidx/compose/runtime/m6;

    .line 23
    if-eqz p0, :cond_2

    .line 25
    check-cast p3, Landroidx/compose/runtime/m6;

    .line 27
    invoke-virtual {p3}, Landroidx/compose/runtime/m6;->E()V

    .line 30
    :cond_2
    const/4 p0, 0x0

    .line 31
    return p0
.end method
